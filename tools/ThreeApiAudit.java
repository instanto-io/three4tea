/*
 * Copyright 2026 Carl Stainton
 *
 * SPDX-License-Identifier: Apache-2.0
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/**
 * Lists the bindings' members that a three.js release does not have.
 *
 * <pre>{@code
 * java tools/ThreeApiAudit.java <three.js directory> [bindings source root] [exceptions file]
 * }</pre>
 *
 * <p>The three.js directory is the WebJar's {@code META-INF/resources/webjars/three/<version>}
 * folder, unpacked from {@code org.webjars.npm:three}; the tool reads its {@code src} and {@code
 * examples/jsm} folders. The bindings source root defaults to {@code
 * three4g-teavm/src/main/java/org/treblereel/gwt/three4g}, and the exceptions file to {@code
 * tools/audit-exceptions.json}.
 *
 * <p>The tool prints, by class, each member declared in the bindings that three.js does not define,
 * leaving out the known exceptions. It exits with status 1 if it prints anything, or if an
 * exception is no longer reported, so that the exceptions file stays accurate.
 *
 * <p>It reads three.js by pattern, not by parsing JavaScript, so it can miss members defined in
 * unusual ways. Record those in the exceptions file with the reason.
 */
public final class ThreeApiAudit {

  private static final String NOT_IN_THREE = "(class not in three.js)";

  private static final Pattern CLASS =
      Pattern.compile("\\n(?:export )?class (\\w+)(?: extends (\\w+))?\\s*\\{");
  private static final Pattern OBJECT = Pattern.compile("\\n(?:export )?const (\\w+) = \\{");
  private static final Pattern METHOD =
      Pattern.compile("\\n\\s+(?:static |async |get |set )?(\\w+)\\s*\\(");
  private static final Pattern THIS_FIELD = Pattern.compile("this\\.(\\w+)\\s*=[^=]");
  private static final Pattern PROTOTYPE_FIELD =
      Pattern.compile("(?:this|\\w+)\\.prototype\\.(\\w+)\\s*=[^=]");
  private static final Pattern DEFINED_FIELD =
      Pattern.compile("Object\\.defineProperty\\(\\s*this\\s*,\\s*'(\\w+)'");
  private static final Pattern CLASS_FIELD = Pattern.compile("\\n\\s+(?:static )?(\\w+)\\s*=[^=]");
  private static final Pattern DEFINE_PROPERTIES =
      Pattern.compile("Object\\.defineProperties\\(\\s*this\\s*,\\s*\\{(.*?)\\n\\s*\\}\\s*\\)",
          Pattern.DOTALL);
  private static final Pattern OBJECT_KEY = Pattern.compile("[{,\\n]\\s*(\\w+)\\s*:");

  private static final Pattern NAME_ATTRIBUTE = Pattern.compile("name\\s*=\\s*\"(\\w+)\"");
  private static final Pattern NESTED_TYPE = Pattern.compile("\\n\\s+(?:public )?static class ");
  private static final Pattern DECLARATION =
      Pattern.compile(
          "((?:\\s*@\\w+(?:\\([^)]*\\))?)*)\\s*\\n\\s+public "
              + "(?!static class|class|interface|enum)(?:static )?(?:final )?(?:native )?"
              + "(?:<[^>]+> )?([\\w<>\\[\\],.? ]+?) (\\w+)\\s*[(;=]");
  private static final Pattern BEAN_NAME = Pattern.compile("^(get|set|is)([A-Z]\\w*)");
  private static final Pattern EXCEPTION_ENTRY =
      Pattern.compile("\"(\\w+)\"\\s*:\\s*\\{(.*?)\\}", Pattern.DOTALL);
  private static final Pattern QUOTED_KEY = Pattern.compile("\"([^\"]+)\"\\s*:");

  private record JsClass(String parent, Set<String> members) {}

  private ThreeApiAudit() {}

  public static void main(String[] args) throws IOException {
    if (args.length == 0) {
      System.err.println(
          "usage: java tools/ThreeApiAudit.java <three.js directory> [bindings source root]"
              + " [exceptions file]");
      System.exit(2);
    }
    Path three = Path.of(args[0]);
    Path bindings =
        Path.of(args.length > 1 ? args[1] : "three4g-teavm/src/main/java/org/treblereel/gwt/three4g");
    Path exceptionsFile = Path.of(args.length > 2 ? args[2] : "tools/audit-exceptions.json");

    Map<String, JsClass> classes = readThree(three);
    Map<String, Set<String>> missing = audit(bindings, classes);
    Map<String, Set<String>> exceptions =
        Files.exists(exceptionsFile) ? readExceptions(Files.readString(exceptionsFile)) : Map.of();

    Map<String, Set<String>> unexpected = subtract(missing, exceptions);
    Map<String, Set<String>> stale = subtract(exceptions, missing);
    System.out.print(toJson(unexpected));
    if (!stale.isEmpty()) {
      System.err.println("Exceptions no longer reported; remove them from " + exceptionsFile + ":");
      System.err.print(toJson(stale));
    }
    if (!unexpected.isEmpty() || !stale.isEmpty()) {
      System.exit(1);
    }
  }

  // --- Reading three.js -----------------------------------------------------------------------

  private static Map<String, JsClass> readThree(Path three) throws IOException {
    List<Path> roots = new ArrayList<>();
    for (Path candidate : List.of(three.resolve("src"), three.resolve("examples/jsm"))) {
      if (Files.isDirectory(candidate)) {
        roots.add(candidate);
      }
    }
    if (roots.isEmpty()) {
      roots.add(three);
    }
    Map<String, JsClass> classes = new LinkedHashMap<>();
    for (Path root : roots) {
      for (Path file : javaScriptFiles(root)) {
        readFile(Files.readString(file), classes);
      }
    }
    JsClass object3D = classes.get("Object3D");
    if (object3D == null || !object3D.members().contains("position")) {
      throw new IllegalStateException(
          "Object3D was not read with its members; the three.js source format may have changed");
    }
    return classes;
  }

  private static List<Path> javaScriptFiles(Path root) throws IOException {
    try (Stream<Path> paths = Files.walk(root)) {
      return paths
          .filter(Files::isRegularFile)
          .filter(path -> path.toString().endsWith(".js"))
          .filter(path -> !skipped(path.toString().replace('\\', '/')))
          .sorted()
          .toList();
    }
  }

  /** Node materials and the WebGPU renderer are not bound. */
  private static boolean skipped(String path) {
    return path.contains("/nodes/")
        || path.contains("/renderers/webgpu/")
        || path.contains("/renderers/common/");
  }

  private static void readFile(String source, Map<String, JsClass> classes) {
    Matcher matcher = CLASS.matcher(source);
    while (matcher.find()) {
      String name = matcher.group(1);
      String body = source.substring(matcher.end(), blockEnd(source, matcher.end()));
      // The core sources are read first, so they win over an addon class of the same name.
      classes.putIfAbsent(name, new JsClass(matcher.group(2), membersOf(name, body, source)));
    }
    Matcher object = OBJECT.matcher(source);
    while (object.find()) {
      String name = object.group(1);
      String body = source.substring(object.end() - 1, blockEnd(source, object.end()));
      Set<String> members = new TreeSet<>();
      addMatches(members, OBJECT_KEY, body);
      addMatches(members, METHOD, body);
      classes.putIfAbsent(name, new JsClass(null, members));
    }
  }

  private static Set<String> membersOf(String name, String body, String source) {
    Set<String> members = new TreeSet<>();
    addMatches(members, METHOD, body);
    addMatches(members, THIS_FIELD, body);
    addMatches(members, PROTOTYPE_FIELD, body);
    addMatches(members, DEFINED_FIELD, body);
    addMatches(members, CLASS_FIELD, body);
    Matcher properties = DEFINE_PROPERTIES.matcher(body);
    while (properties.find()) {
      addMatches(members, OBJECT_KEY, properties.group(1));
    }
    String prefix = "\\b" + Pattern.quote(name) + "\\.";
    Matcher statics = Pattern.compile(prefix + "(?:prototype\\.)?(\\w+)\\s*=[^=]").matcher(source);
    while (statics.find()) {
      members.add(statics.group(1));
    }
    return members;
  }

  /**
   * Returns the index just after the brace that closes the block starting at {@code start}. Braces
   * inside strings, template literals and comments are ignored.
   */
  static int blockEnd(String source, int start) {
    int depth = 1;
    int index = start;
    while (index < source.length() && depth > 0) {
      char c = source.charAt(index);
      if (c == '"' || c == '\'' || c == '`') {
        index = skipString(source, index, c);
        continue;
      }
      if (source.startsWith("//", index)) {
        index = lineEnd(source, index);
        continue;
      }
      if (source.startsWith("/*", index)) {
        index = commentEnd(source, index);
        continue;
      }
      if (c == '{') {
        depth++;
      } else if (c == '}') {
        depth--;
      }
      index++;
    }
    return Math.min(index, source.length());
  }

  private static int skipString(String source, int open, char quote) {
    int index = open + 1;
    while (index < source.length() && source.charAt(index) != quote) {
      index += source.charAt(index) == '\\' ? 2 : 1;
    }
    return index + 1;
  }

  private static int lineEnd(String source, int index) {
    int end = source.indexOf('\n', index);
    return end < 0 ? source.length() : end;
  }

  private static int commentEnd(String source, int index) {
    int end = source.indexOf("*/", index + 2);
    return end < 0 ? source.length() : end + 2;
  }

  private static void addMatches(Set<String> target, Pattern pattern, String text) {
    Matcher matcher = pattern.matcher(text);
    while (matcher.find()) {
      target.add(matcher.group(1));
    }
  }

  // --- Reading the bindings -------------------------------------------------------------------

  private static Map<String, Set<String>> audit(Path root, Map<String, JsClass> classes)
      throws IOException {
    Map<String, Set<String>> missing = new TreeMap<>();
    for (Path path : javaFiles(root)) {
      String source = Files.readString(path);
      if (!source.contains("isNative = true") || !source.contains("namespace = \"THREE\"")) {
        continue;
      }
      String cls = jsClassName(source, path);
      JsClass jsClass = classes.get(cls);
      if (jsClass == null) {
        missing.put(cls, new TreeSet<>(Set.of(NOT_IN_THREE)));
        continue;
      }
      Set<String> absent = absentMembers(cls, topLevelBody(source), allMembers(cls, classes));
      if (!absent.isEmpty()) {
        missing.put(cls, absent);
      }
    }
    return missing;
  }

  private static List<Path> javaFiles(Path root) throws IOException {
    try (Stream<Path> paths = Files.walk(root)) {
      return paths
          .filter(Files::isRegularFile)
          .filter(path -> path.toString().endsWith(".java"))
          .sorted()
          .toList();
    }
  }

  private static String jsClassName(String source, Path path) {
    int classIndex = source.indexOf(" class ");
    String head = classIndex >= 0 ? source.substring(0, classIndex) : source;
    Matcher name = NAME_ATTRIBUTE.matcher(head);
    return name.find() ? name.group(1) : path.getFileName().toString().replaceFirst("\\.java$", "");
  }

  /** Removes nested types, whose members belong to them rather than to the file's class. */
  private static String topLevelBody(String source) {
    StringBuilder top = new StringBuilder(source);
    Matcher nested = NESTED_TYPE.matcher(source);
    int removed = 0;
    while (nested.find()) {
      int open = source.indexOf('{', nested.end());
      int close = blockEnd(source, open + 1);
      top.delete(nested.start() - removed, close - removed);
      removed += close - nested.start();
    }
    return top.toString();
  }

  private static Set<String> absentMembers(String cls, String source, Set<String> available) {
    Set<String> absent = new TreeSet<>();
    Matcher declarations = DECLARATION.matcher(source);
    while (declarations.find()) {
      String annotations = declarations.group(1);
      String name = declarations.group(3);
      if (name.equals(cls) || annotations.contains("JsOverlay")) {
        continue;
      }
      String jsName = jsName(annotations, name);
      if (!available.contains(jsName)) {
        absent.add(jsName.equals(name) ? jsName : name + "->" + jsName);
      }
    }
    return absent;
  }

  /**
   * The JavaScript name of a member: a {@code @JsProperty}'s explicit or bean name, a {@code
   * @JsMethod}'s explicit name, or else the Java name.
   */
  private static String jsName(String annotations, String name) {
    if (annotations.contains("JsProperty")) {
      return propertyName(annotations, name);
    }
    if (annotations.contains("JsMethod")) {
      Matcher explicit = NAME_ATTRIBUTE.matcher(annotations);
      if (explicit.find()) {
        return explicit.group(1);
      }
    }
    return name;
  }

  /** The JavaScript name of a {@code @JsProperty}: its explicit name, or the bean name. */
  private static String propertyName(String annotations, String name) {
    Matcher explicit = NAME_ATTRIBUTE.matcher(annotations);
    if (explicit.find()) {
      return explicit.group(1);
    }
    Matcher bean = BEAN_NAME.matcher(name);
    if (!bean.find()) {
      return name;
    }
    String rest = bean.group(2);
    return rest.substring(0, 1).toLowerCase(Locale.ROOT) + rest.substring(1);
  }

  private static Set<String> allMembers(String name, Map<String, JsClass> classes) {
    Set<String> members = new TreeSet<>();
    Set<String> seen = new TreeSet<>();
    String current = name;
    while (current != null && seen.add(current)) {
      JsClass jsClass = classes.get(current);
      if (jsClass == null) {
        break;
      }
      members.addAll(jsClass.members());
      current = jsClass.parent();
    }
    return members;
  }

  // --- Exceptions and output ------------------------------------------------------------------

  /**
   * Reads {@code {"Class": {"member": "reason", ...}, ...}}. Only this shape is supported: the
   * reasons are for people and are not read.
   */
  static Map<String, Set<String>> readExceptions(String json) {
    Map<String, Set<String>> exceptions = new TreeMap<>();
    Matcher entry = EXCEPTION_ENTRY.matcher(json);
    while (entry.find()) {
      Set<String> members = new TreeSet<>();
      Matcher key = QUOTED_KEY.matcher(entry.group(2));
      while (key.find()) {
        members.add(key.group(1));
      }
      exceptions.put(entry.group(1), members);
    }
    return exceptions;
  }

  private static Map<String, Set<String>> subtract(
      Map<String, Set<String>> from, Map<String, Set<String>> remove) {
    Map<String, Set<String>> result = new TreeMap<>();
    for (Map.Entry<String, Set<String>> entry : from.entrySet()) {
      Set<String> left = new TreeSet<>(entry.getValue());
      left.removeAll(remove.getOrDefault(entry.getKey(), Set.of()));
      if (!left.isEmpty()) {
        result.put(entry.getKey(), left);
      }
    }
    return result;
  }

  private static String toJson(Map<String, Set<String>> values) {
    if (values.isEmpty()) {
      return "{}\n";
    }
    StringBuilder json = new StringBuilder("{\n");
    String separator = "";
    for (Map.Entry<String, Set<String>> entry : values.entrySet()) {
      json.append(separator).append("  \"").append(escape(entry.getKey())).append("\": [");
      String inner = "";
      for (String member : entry.getValue()) {
        json.append(inner).append("\n    \"").append(escape(member)).append('"');
        inner = ",";
      }
      json.append("\n  ]");
      separator = ",\n";
    }
    return json.append("\n}\n").toString();
  }

  private static String escape(String value) {
    return value.replace("\\", "\\\\").replace("\"", "\\\"");
  }
}
