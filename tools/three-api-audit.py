# Copyright 2026 Carl Stainton
# SPDX-License-Identifier: Apache-2.0
"""Lists the bindings' members that a three.js release does not have.

Usage: python3 three-api-audit.py <three.js src directory> <bindings source root>

The three.js sources come from its WebJar, for example the src/ directory unpacked from
org.webjars.npm:three. The bindings source root is three4g-teavm/src/main/java/org/treblereel/
gwt/three4g. It prints, by class, the members declared here that three.js does not define.
It reads three.js loosely, so check each entry against the sources before changing it:
objects such as Cache and MathUtils are reported as missing classes, and so are internal types.
"""
import os,re,sys,json
src=sys.argv[1]; jroot=sys.argv[2]
classes={}
for root,_,files in os.walk(src):
    if '/nodes' in root or '/renderers/webgpu' in root or '/renderers/common' in root: continue
    for f in files:
        if not f.endswith('.js'): continue
        t=open(os.path.join(root,f)).read()
        for m in re.finditer(r'\nclass (\w+)(?: extends (\w+))?\s*\{',t):
            name,ext=m.group(1),m.group(2)
            start=m.end(); depth=1; i=start
            while i<len(t) and depth>0:
                if t[i]=='{':depth+=1
                elif t[i]=='}':depth-=1
                i+=1
            body=t[start:i]
            mem=set(re.findall(r'\n\t(?:static |async |get |set )?(\w+)\s*\(',body))
            mem|=set(re.findall(r'this\.(\w+)\s*=',body))
            mem|=set(re.findall(r'\n\t(?:static )?(\w+)\s*=',body))
            for dp in re.findall(r'Object\.defineProperties\(\s*this\s*,\s*\{(.*?)\n\t\t\}\s*\)',body,re.S):
                mem|=set(re.findall(r'\n\t\t\t(\w+)\s*:',dp))
            mem|=set(re.findall(rf'\b{name}\.prototype\.(\w+)\s*=',t))
            mem|=set(re.findall(rf'\b{name}\.(\w+)\s*=',t))
            classes[name]={'ext':ext,'mem':mem}
def allmem(n,seen=None):
    seen=seen or set(); c=classes.get(n)
    if not c or n in seen: return set()
    seen.add(n); return c['mem']|allmem(c['ext'],seen)
out={}
for root,_,files in os.walk(jroot):
    for f in files:
        if not f.endswith('.java'): continue
        t=open(os.path.join(root,f)).read()
        if 'isNative = true' not in t or 'namespace = "THREE"' not in t: continue
        head=t.split(' class ')[0]
        m=re.search(r'name\s*=\s*"(\w+)"',head)
        cls=m.group(1) if m else f[:-5]
        if cls not in classes: out[cls]=['(class not in r181)']; continue
        # walk declarations with their preceding annotations
        decls=re.findall(r'((?:\s*@\w+(?:\([^)]*\))?)*)\s*\n\s+public (?!static class|class|interface|enum)(?:static )?(?:final )?(?:native )?(?:<[^>]+> )?([\w<>\[\],.? ]+?) (\w+)\s*(\(|;|=)',t)
        miss=[]
        for ann,typ,name,kind in decls:
            if name==cls or 'JsOverlay' in ann: continue
            prop=name
            if 'JsProperty' in ann:
                pm=re.search(r'name\s*=\s*"(\w+)"',ann)
                if pm: prop=pm.group(1)
                else:
                    mm=re.match(r'(get|set|is)([A-Z]\w*)',name)
                    if mm: prop=mm.group(2)[0].lower()+mm.group(2)[1:]
            elif kind=='(':
                pass
            if prop not in allmem(cls): miss.append(prop if prop==name else f'{name}->{prop}')
        if miss: out[cls]=sorted(set(miss))
print(json.dumps(out,indent=0))
