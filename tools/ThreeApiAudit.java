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
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Lists the bindings' members that a three.js release does not have.
 *
 * <pre>{@code
 * java tools/ThreeApiAudit.java <three.js src directory> [bindings source root]
 * }</pre>
 *
 * <p>The three.js sources come from its WebJar, for example the {@code src/} directory unpacked
 * from {@code org.webjars.npm:three}. The bindings source root defaults to {@code
 * three4g-teavm/src/main/java/org/treblereel/gwt/three4g}. The tool prints, by class, the members
 * declared here that three.js does not define.
 *
 * <p>It reads three.js loosely, so check each entry against the sources before changing it: objects
 * such as Cache and MathUtils are reported as missing classes, and so are internal types.
 */
public final class ThreeApiAudit {

  private static final Pattern CLASS =
      Pattern.compile("\\nclass (\\w+)(?: extends (\\w+))?\\s*\\{");
  private static final Pattern METHOD =
      Pattern.compile("\n\\t(?:static |async |get |set )?(\\w+)\\s*\\(");
  private static final Pattern THIS_FIELD = Pattern.compile("this\\.(\\w+)\\s*=");
  private static final Pattern STATIC_FIELD = Pattern.compile("\n\\t(?:static )?(\\w+)\\s*=");
  private static final Pattern DEFINE_PROPERTIES =
      Pattern.compile(
          "Object\\.defineProperties\\(\\s*this\\s*,\\s*\\{(.*?)\\n\\t\\t\\}\\s*\\)",
          Pattern.DOTALL);
  private static final Pattern DEFINED_PROPERTY = Pattern.compile("\n\\t\\t\\t(\\w+)\\s*:");

  private static final Pattern NATIVE_CLASS_NAME = Pattern.compile("name\\s*=\\s*\"(\\w+)\"");
  private static final Pattern DECLARATION =
      Pattern.compile(
          "((?:\\s*@\\w+(?:\\([^)]*\\))?)*)\\s*\\n\\s+public "
              + "(?!static class|class|interface|enum)(?:static )?(?:final )?(?:native )?"
              + "(?:<[^>]+> )?([\\w<>\\[\\],.? ]+?) (\\w+)\\s*(\\(|;|=)");
  private static final Pattern JS_PROPERTY_NAME =
      Pattern.compile("name\\s*=\\s*\"(\\w+)\"");
  private static final Pattern BEAN_NAME =
      Pattern.compile("^(get|set|is)([A-Z]\\w*)");

  private record JsClass(String parent, Set<String> members) {}

  private ThreeApiAudit() {}

  public static void main(String[] args) throws IOException {
    if (args.length == 0) {
      System.err.println(
          "usage: java tools/ThreeApiAudit.java <three.js src directory> [bindings source root]");
      System.exit(2);
    }
    Path threeSources = Path.of(args[0]);
    Path bindings =
        Path.of(
            args.length > 1
                ? args[1]
                : "three4g-teavm/src/main/java/org/treblereel/gwt/three4g");

    Map<String, JsClass> classes = readThreeClasses(threeSources);
    Map<String, List<String>> missing = audit(bindings, classes);

    TreeMap<String, List<String>> sorted = new TreeMap<>(missing);
    System.out.print(toJson(sorted));
  }

  private static Map<String, JsClass> readThreeClasses(Path root) throws IOException {
    Map<String, JsClass> classes = new LinkedHashMap<>();
    try (Stream<Path> paths = Files.walk(root)) {
      for (Path path : paths.filter(Files::isRegularFile).collect(Collectors.toList())) {
        String normalized = path.toString().replace('\\', '/');
        if (normalized.contains("/nodes")
            || normalized.contains("/renderers/webgpu")
            || normalized.contains("/renderers/common")
            || !normalized.endsWith(".js")) {
          continue;
        }
        String source = Files.readString(path);
        Matcher matcher = CLASS.matcher(source);
        while (matcher.find()) {
          String name = matcher.group(1);
          String parent = matcher.group(2);
          int start = matcher.end();
          int depth = 1;
          int index = start;
          while (index < source.length() && depth > 0) {
            char c = source.charAt(index);
            if (c == '{') {
              depth++;
            } else if (c == '}') {
              depth--;
            }
            index++;
          }
          String body = source.substring(start, Math.min(index, source.length()));
          classes.put(name, new JsClass(parent, membersOf(name, body, source)));
        }
      }
    }
    return classes;
  }

  private static Set<String> membersOf(String name, String body, String source) {
    Set<String> members = new TreeSet<>();
    addMatches(members, METHOD, body, 1);
    addMatches(members, THIS_FIELD, body, 1);
    addMatches(members, STATIC_FIELD, body, 1);

    Matcher properties = DEFINE_PROPERTIES.matcher(body);
    while (properties.find()) {
      addMatches(members, DEFINED_PROPERTY, properties.group(1), 1);
    }

    addMatches(
        members,
        Pattern.compile("\\b" + Pattern.quote(name) + "\\.prototype\\.(\\w+)\\s*="),
        source,
        1);
    addMatches(
        members, Pattern.compile("\\b" + Pattern.quote(name) + "\\.(\\w+)\\s*="), source, 1);
    return members;
  }

  private static void addMatches(
      Set<String> target, Pattern pattern, String text, int group) {
    Matcher matcher = pattern.matcher(text);
    while (matcher.find()) {
      target.add(matcher.group(group));
    }
  }

  private static Map<String, List<String>> audit(Path root, Map<String, JsClass> classes)
      throws IOException {
    Map<String, List<String>> missing = new LinkedHashMap<>();
    List<Path> sources;
    try (Stream<Path> paths = Files.walk(root)) {
      sources =
          paths
              .filter(Files::isRegularFile)
              .filter(path -> path.toString().endsWith(".java"))
              .sorted()
              .collect(Collectors.toList());
    }

    for (Path path : sources) {
      String source = Files.readString(path);
      if (!source.contains("isNative = true") || !source.contains("namespace = \"THREE\"")) {
        continue;
      }

      int classIndex = source.indexOf(" class ");
      String head = classIndex >= 0 ? source.substring(0, classIndex) : source;
      Matcher className = NATIVE_CLASS_NAME.matcher(head);
      String cls =
          className.find()
              ? className.group(1)
              : path.getFileName().toString().replaceFirst("\\.java$", "");

      JsClass jsClass = classes.get(cls);
      if (jsClass == null) {
        missing.put(cls, List.of("(class not in three.js)"));
        continue;
      }

      Set<String> available = allMembers(cls, classes, new TreeSet<>());
      Set<String> absent = new TreeSet<>();
      Matcher declarations = DECLARATION.matcher(source);
      while (declarations.find()) {
        String annotations = declarations.group(1);
        String name = declarations.group(3);
        String kind = declarations.group(4);
        if (name.equals(cls) || annotations.contains("JsOverlay")) {
          continue;
        }

        String property = name;
        if (annotations.contains("JsProperty")) {
          Matcher explicit = JS_PROPERTY_NAME.matcher(annotations);
          if (explicit.find()) {
            property = explicit.group(1);
          } else {
            Matcher bean = BEAN_NAME.matcher(name);
            if (bean.find()) {
              property =
                  bean.group(2).substring(0, 1).toLowerCase(Locale.ROOT)
                      + bean.group(2).substring(1);
            }
          }
        } else if (kind.equals("(")) {
          // A method keeps its declared name.
        }

        if (!available.contains(property)) {
          absent.add(property.equals(name) ? property : name + "->" + property);
        }
      }
      if (!absent.isEmpty()) {
        missing.put(cls, new ArrayList<>(absent));
      }
    }
    return missing;
  }

  private static Set<String> allMembers(
      String name, Map<String, JsClass> classes, Set<String> seen) {
    JsClass jsClass = classes.get(name);
    if (jsClass == null || seen.contains(name)) {
      return new TreeSet<>();
    }
    seen.add(name);
    Set<String> members = new TreeSet<>(jsClass.members());
    members.addAll(allMembers(jsClass.parent(), classes, seen));
    return members;
  }

  private static String toJson(Map<String, List<String>> values) {
    StringBuilder json = new StringBuilder("{\n");
    int classIndex = 0;
    for (Map.Entry<String, List<String>> entry : values.entrySet()) {
      if (classIndex++ > 0) {
        json.append(",\n");
      }
      json.append("  \"").append(escape(entry.getKey())).append("\": [\n");
      for (int i = 0; i < entry.getValue().size(); i++) {
        if (i > 0) {
          json.append(",\n");
        }
        json.append("    \"").append(escape(entry.getValue().get(i))).append('"');
      }
      json.append("\n  ]");
    }
    return json.append("\n}\n").toString();
  }

  private static String escape(String value) {
    return value.replace("\\", "\\\\").replace("\"", "\\\"");
  }
}
