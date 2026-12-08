"use strict";
(function(module) {
    if (typeof define === 'function' && define.amd) {
        define(['exports'], function(exports)  {
            module(exports);
        });
    } else if (typeof exports === 'object' && exports !== null && typeof exports.nodeName !== 'string') {
        module(exports);
    } else {
        module(typeof self !== 'undefined' ? self : this);
}
}(function($rt_exports) {
let $rt_seed = 2463534242,
$rt_nextId = () => {
    let x = $rt_seed;
    x ^= x << 13;
    x ^= x >>> 17;
    x ^= x << 5;
    $rt_seed = x;
    return x;
},
$rt_wrapFunction0 = f => function() {
    return f(this);
},
$rt_wrapFunction1 = f => function(p1) {
    return f(this, p1);
},
$rt_wrapFunction2 = f => function(p1, p2) {
    return f(this, p1, p2);
},
$rt_wrapFunction3 = f => function(p1, p2, p3) {
    return f(this, p1, p2, p3);
},
$rt_mainStarter = f => (args, callback) => {
    $rt_checkAlive();
    if (!args) {
        args = [];
    }
    let javaArgs = $rt_createArray($rt_objcls(), args.length);
    for (let i = 0;i < args.length;++i) {
        javaArgs.data[i] = $rt_str(args[i]);
    }
    $rt_startThread(() => {
        f.call(null, javaArgs);
    }, callback);
},
$rt_eraseClinit = target => target.$clinit = () => {
},
$dbg_class = obj => {
    let cls = obj.constructor;
    let arrayDegree = 0;
    while (cls[$rt_meta] && cls[$rt_meta].item) {
        ++arrayDegree;
        cls = cls[$rt_meta].item;
    }
    let clsName = "";
    if (cls[$rt_meta].primitiveKind !== 0) {
        clsName = cls[$rt_meta].name;
    } else {
        clsName = cls[$rt_meta] ? cls[$rt_meta].name || "a/" + cls.name : "@" + cls.name;
    }
    while (arrayDegree-- > 0) {
        clsName += "[]";
    }
    return clsName;
},
$rt_classWithoutFields = superclass => {
    if (superclass === 0) {
        return function() {
        };
    }
    if (superclass === void 0) {
        superclass = $rt_objcls();
    }
    return function() {
        superclass.call(this);
    };
},
$rt_meta = Symbol("teavm_meta"),
$rt_cls = cls => {
    if (cls[$rt_meta].classObject === null) {
        cls[$rt_meta].classObject = jl_Class_createClass(cls);
    }
    return cls[$rt_meta].classObject;
},
$rt_objcls = () => jl_Object,
$rt_apply = (instance, method, args) => instance[method].apply(instance, args),
$rt_exportInstanceMethod = f => function() {
    $rt_checkAlive();
    return f.apply(null, [this].concat(Array.prototype.slice.call(arguments)));
},
$rt_newClassMetadata = source => {
    return Object.assign({ name: null, binaryName: null, parent: null, superinterfaces: [], modifiers: 0, primitiveKind: 0, itemType: null, arrayType: null, enclosingClass: null, declaringClass: null, simpleName: null, clinit: () => {
    }, constructor: null, enumConstants: () => null, resolvedEnumConstants: null, reflection: null, classObject: null, assignableCache: null, valueToObject: o => o, objectToValue: o => o }, source || {  });
},
$rt_createPrimitiveCls = (name, binaryName, kind, config) => {
    let cls = () => {
    };
    let meta = $rt_newClassMetadata({ name: name, binaryName: binaryName, modifiers: 1 | 1 << 4, primitiveKind: kind });
    cls[$rt_meta] = meta;
    if (typeof config === 'function') {
        config(meta);
    }
    return cls;
},
$rt_booleancls = $rt_createPrimitiveCls("boolean", "Z", 1, meta => {
    {
        meta.valueToObject = o => jl_Boolean_valueOf(o);
    }
    {
        meta.objectToValue = o => jl_Boolean_booleanValue(o);
    }
}),
$rt_bytecls = $rt_createPrimitiveCls("byte", "B", 2, meta => {
    {
        meta.valueToObject = o => jl_Byte_valueOf(o);
    }
}),
$rt_shortcls = $rt_createPrimitiveCls("short", "S", 3, meta => {
    {
        meta.valueToObject = o => jl_Short_valueOf(o);
    }
}),
$rt_charcls = $rt_createPrimitiveCls("char", "C", 4, meta => {
}),
$rt_intcls = $rt_createPrimitiveCls("int", "I", 5, meta => {
    {
        meta.valueToObject = o => jl_Integer_valueOf(o);
    }
}),
$rt_longcls = $rt_createPrimitiveCls("long", "J", 6, meta => {
}),
$rt_floatcls = $rt_createPrimitiveCls("float", "F", 7, meta => {
    {
        meta.valueToObject = o => jl_Float_valueOf(o);
    }
}),
$rt_doublecls = $rt_createPrimitiveCls("double", "D", 8, meta => {
    {
        meta.valueToObject = o => jl_Double_valueOf(o);
    }
    {
        meta.objectToValue = o => jl_Double_doubleValue(o);
    }
}),
$rt_voidcls = $rt_createPrimitiveCls("void", "V", 9, meta => {
    meta.valueToObject = () => null;
}),
$rt_numberConversionBuffer = new ArrayBuffer(16),
$rt_numberConversionDoubleArray = new Float64Array($rt_numberConversionBuffer),
$rt_numberConversionIntArray = new Int32Array($rt_numberConversionBuffer),
$rt_numberConversionLongArray = new BigInt64Array($rt_numberConversionBuffer),
$rt_doubleToRawLongBits = n => {
    $rt_numberConversionDoubleArray[0] = n;
    return $rt_numberConversionLongArray[0];
},
$rt_doubleToInt = n => Math.abs(n) < 2147483648 ? n | 0 : $rt_saturateToInt(n),
$rt_saturateToInt = n => n !== n ? 0 : n > 0 ? 2147483647 :  -2147483648,
$rt_compare = (a, b) => a === b ? 0 : a < b ?  -1 : 1,
$rt_compare_less = (a, b) => a === b ? 0 : a > b ? 1 :  -1,
$rt_imul = Math.imul || function(a, b) {
    let ah = a >>> 16 & 0xFFFF;
    let al = a & 0xFFFF;
    let bh = b >>> 16 & 0xFFFF;
    let bl = b & 0xFFFF;
    return al * bl + (ah * bl + al * bh << 16 >>> 0) | 0;
},
$rt_udiv = (a, b) => (a >>> 0) / (b >>> 0) >>> 0,
$rt_umod = (a, b) => (a >>> 0) % (b >>> 0) >>> 0,
$rt_ucmp = (a, b) => {
    a >>>= 0;
    b >>>= 0;
    return a < b ?  -1 : a > b ? 1 : 0;
},
Long_create = (lo, hi) => {
    $rt_numberConversionIntArray[0] = lo;
    $rt_numberConversionIntArray[1] = hi;
    return $rt_numberConversionLongArray[0];
},
Long_fromInt = val => BigInt(val | 0),
Long_hi = val => {
    $rt_numberConversionLongArray[0] = val;
    return $rt_numberConversionIntArray[1];
},
Long_lo = val => {
    $rt_numberConversionLongArray[0] = val;
    return $rt_numberConversionIntArray[0];
},
Long_asIntN = BigInt.asIntN,
Long_asUintN = BigInt.asUintN,
Long_ucompare = (a, b) => {
    a = BigInt.asUintN(64, a);
    b = BigInt.asUintN(64, b);
    return a < b ?  -1 : a > b ? 1 : 0;
},
Long_pows = function() {
    let result = [];
    let pow = 1n;
    for (let i = 0;i < 64;++i) {
        result.push(BigInt.asIntN(64, pow));
        pow <<= 1n;
    }
    return result;
}(),
Long_shl = (a, b) => BigInt.asIntN(64, a * Long_pows[b & 63]),
Long_shru = (a, b) => {
    b &= 63;
    $rt_numberConversionLongArray[0] = a;
    let lo = $rt_numberConversionIntArray[0];
    let hi = $rt_numberConversionIntArray[1];
    if (b >= 32) {
        lo = hi >>> b - 32;
        hi = 0;
    } else if (b > 0) {
        lo = lo >>> b | hi << 32 - b;
        hi = hi >>> b;
    }
    return Long_create(lo, hi);
},
$rt_createArray = (cls, sz) => {
    let data = new Array(sz);
    data.fill(null);
    return new ($rt_arraycls(cls))(data);
};
let $rt_createLongArrayFromData = data => {
    let buffer = new BigInt64Array(data.length);
    buffer.set(data);
    return new $rt_longArrayCls(buffer);
},
$rt_createCharArray = sz => new $rt_charArrayCls(new Uint16Array(sz)),
$rt_createShortArrayFromData = data => {
    let buffer = new Int16Array(data.length);
    buffer.set(data);
    return new $rt_shortArrayCls(buffer);
},
$rt_createDoubleArray = sz => new $rt_doubleArrayCls(new Float64Array(sz)),
$rt_createDoubleArrayFromData = data => {
    let buffer = new Float64Array(data.length);
    buffer.set(data);
    return new $rt_doubleArrayCls(buffer);
},
$rt_arraycls = cls => {
    let result = cls[$rt_meta].arrayType;
    if (result === null) {
        function JavaArray(data) {
            ($rt_objcls()).call(this);
            this.data = data;
        }
        JavaArray.prototype = Object.create(($rt_objcls()).prototype);
        JavaArray.prototype.type = cls;
        JavaArray.prototype.constructor = JavaArray;
        JavaArray.prototype.toString = function() {
            let str = "[";
            for (let i = 0;i < this.data.length;++i) {
                if (i > 0) {
                    str += ", ";
                }
                str += this.data[i].toString();
            }
            str += "]";
            return str;
        };
        JavaArray.prototype.$clone = function() {
            let dataCopy;
            if ('slice' in this.data) {
                dataCopy = this.data.slice();
            } else {
                dataCopy = new this.data.constructor(this.data.length);
                for (let i = 0;i < dataCopy.length;++i) {
                    dataCopy[i] = this.data[i];
                }
            }
            return new ($rt_arraycls(this.type))(dataCopy);
        };
        let name = "[" + cls[$rt_meta].binaryName;
        JavaArray[$rt_meta] = $rt_newClassMetadata({ name: name, binaryName: name, parent: $rt_objcls(), itemType: cls });
        result = JavaArray;
        cls[$rt_meta].arrayType = JavaArray;
    }
    return result;
};
function $rt_arrayLength(array) {
    return array.data.length;
}
let $rt_stringPool_instance,
$rt_stringPool = strings => {
    $rt_stringClassInit();
    $rt_stringPool_instance = new Array(strings.length);
    for (let i = 0;i < strings.length;++i) {
        $rt_stringPool_instance[i] = $rt_intern($rt_str(strings[i]));
    }
},
$rt_s = index => $rt_stringPool_instance[index],
$rt_charArrayToString = (array, offset, count) => {
    let result = "";
    let limit = offset + count;
    if (count <= 16) {
        for (let i = offset;i < limit;i = i + 1 | 0) {
            result += String.fromCharCode(array[i]);
        }
    } else {
        for (let i = offset;i < limit;i = i + 1024 | 0) {
            let next = Math.min(limit, i + 1024 | 0);
            result += String.fromCharCode.apply(null, array.subarray(i, next));
        }
    }
    return result;
},
$rt_str = str => str === null ? null : jl_String__init_4(str),
$rt_ustr = str => str === null ? null : str.$nativeString,
$rt_stringClassInit = () => jl_String_$callClinit(),
$rt_intern;
{
    $rt_intern = str => str;
}
let $rt_isInstance = (obj, cls) => obj instanceof $rt_objcls() && !!obj.constructor[$rt_meta] && $rt_isAssignable(obj.constructor, cls),
$rt_isAssignable = (from, to) => {
    if (to === $rt_objcls()) {
        return from[$rt_meta].primitiveKind === 0;
    }
    if (from === to) {
        return true;
    }
    let map = from[$rt_meta].assignableCache;
    if (map === null) {
        map = new Map();
        from[$rt_meta].assignableCache = map;
    }
    let cachedResult = map.get(to);
    if (typeof cachedResult !== 'undefined') {
        return cachedResult;
    }
    if (to[$rt_meta].itemType !== null) {
        let result = from[$rt_meta].itemType !== null && $rt_isAssignable(from[$rt_meta].itemType, to[$rt_meta].itemType);
        map.set(to, result);
        return result;
    }
    let parent = from[$rt_meta].parent;
    if (parent !== null && parent !== from) {
        if ($rt_isAssignable(parent, to)) {
            map.set(to, true);
            return true;
        }
    }
    let superinterfaces = from[$rt_meta].superinterfaces;
    for (let i = 0;i < superinterfaces.length;i = i + 1 | 0) {
        if ($rt_isAssignable(superinterfaces[i], to)) {
            map.set(to, true);
            return true;
        }
    }
    map.set(to, false);
    return false;
},
$rt_throw = ex => {
    throw $rt_exception(ex);
},
$rt_javaExceptionProp = Symbol("javaException"),
$rt_exception = ex => {
    if (!ex.$jsException) {
        $rt_fillNativeException(ex);
    }
    return ex.$jsException;
},
$rt_fillNativeException = ex => {
    let javaCause = $rt_throwableCause(ex);
    let jsCause = javaCause !== null ? javaCause.$jsException : void 0;
    let cause = typeof jsCause === "object" ? { cause: jsCause } : void 0;
    let err = new JavaError("Java exception thrown", cause);
    if (typeof Error.captureStackTrace === "function") {
        Error.captureStackTrace(err);
    }
    err[$rt_javaExceptionProp] = ex;
    ex.$jsException = err;
    $rt_fillStack(err, ex);
},
$rt_fillStack = (err, ex) => {
    if (typeof $rt_decodeStack === "function" && err.stack) {
        let stack = $rt_decodeStack(err.stack);
        let javaStack = $rt_createArray($rt_stecls(), stack.length);
        let elem;
        let noStack = false;
        for (let i = 0;i < stack.length;++i) {
            let element = stack[i];
            elem = $rt_createStackElement($rt_str(element.className), $rt_str(element.methodName), $rt_str(element.fileName), element.lineNumber);
            if (elem == null) {
                noStack = true;
                break;
            }
            javaStack.data[i] = elem;
        }
        if (!noStack) {
            $rt_setStack(ex, javaStack);
        }
    }
},
JavaError;
if (typeof Reflect === 'object') {
    let defaultMessage = Symbol("defaultMessage");
    JavaError = function JavaError(message, cause) {
        let self = Reflect.construct(Error, [void 0, cause], JavaError);
        Object.setPrototypeOf(self, JavaError.prototype);
        self[defaultMessage] = message;
        return self;
    }
    ;
    JavaError.prototype = Object.create(Error.prototype, { constructor: { configurable: true, writable: true, value: JavaError }, message: { get() {
        if ($rt_exitCode !== null) {
            return this[defaultMessage];
        }
        try {
            let javaException = this[$rt_javaExceptionProp];
            if (typeof javaException === 'object') {
                let javaMessage = $rt_throwableMessage(javaException);
                if (typeof javaMessage === "object") {
                    return javaMessage !== null ? javaMessage.toString() : null;
                }
            }
            return this[defaultMessage];
        } catch (e){
            return "Exception occurred trying to extract Java exception message: " + e;
        }
    } } });
} else {
    JavaError = Error;
}
let $rt_javaException = e => e instanceof Error && typeof e[$rt_javaExceptionProp] === 'object' ? e[$rt_javaExceptionProp] : null,
$rt_throwableMessage = t => jl_Throwable_getMessage(t),
$rt_throwableCause = t => jl_Throwable_getCause(t),
$rt_stecls = () => $rt_objcls(),
$rt_createStackElement = (className, methodName, fileName, lineNumber) => {
    {
        return null;
    }
},
$rt_setStack = (e, stack) => {
},
$rt_exitCode = null,
$rt_ExitError = (() => {
    let message = code => "TeaVM module was terminated with exit code " + code;
    let ExitError;
    if (typeof Reflect === 'object') {
        ExitError = function ExitError(exitCode) {
            let self = Reflect.construct(Error, [message(exitCode)], ExitError);
            Object.setPrototypeOf(self, ExitError.prototype);
            self.exitCode = exitCode;
            return self;
        };
        ExitError.prototype = Object.create(Error.prototype, { constructor: { configurable: true, writable: true, value: ExitError }, name: { configurable: true, writable: true, value: "TeaVMExitError" } });
    } else {
        ExitError = function ExitError(exitCode) {
            let self = new Error(message(exitCode));
            self.name = "TeaVMExitError";
            self.exitCode = exitCode;
            return self;
        };
    }
    return ExitError;
})(),
$rt_checkAlive = () => {
    if ($rt_exitCode !== null) {
        throw new $rt_ExitError($rt_exitCode);
    }
},
$rt_packageData = null,
$rt_packages = data => {
    let i = 0;
    let packages = new Array(data.length);
    for (let j = 0;j < data.length;++j) {
        let prefixIndex = data[i++];
        let prefix = prefixIndex >= 0 ? packages[prefixIndex] : "";
        packages[j] = prefix + data[i++] + ".";
    }
    $rt_packageData = packages;
},
$rt_allClasses = [],
$rt_metadata = data => {
    let packages = $rt_packageData;
    let i = 0;
    while (i < data.length) {
        let cls = data[i++];
        $rt_allClasses.push(cls);
        let m = $rt_newClassMetadata();
        cls[$rt_meta] = m;
        let className = data[i++];
        m.name = className !== 0 ? className : null;
        if (m.name !== null) {
            let packageIndex = data[i++];
            if (packageIndex >= 0) {
                m.name = packages[packageIndex] + m.name;
            }
        }
        m.binaryName = "L" + m.name + ";";
        let superclass = data[i++];
        m.parent = superclass !== 0 ? superclass : null;
        m.superinterfaces = data[i++];
        if (m.parent) {
            cls.prototype = Object.create(m.parent.prototype);
        } else {
            cls.prototype = {  };
        }
        cls.prototype.constructor = cls;
        m.modifiers = data[i++];
        m.primitiveKind = 0;
        if ((m.modifiers & 1 << 9) !== 0) {
            m.parent = null;
        }
        let innerClassInfo = data[i++];
        if (innerClassInfo !== 0) {
            let enclosingClass = innerClassInfo[0];
            m.enclosingClass = enclosingClass !== 0 ? enclosingClass : null;
            let declaringClass = innerClassInfo[1];
            m.declaringClass = declaringClass !== 0 ? declaringClass : null;
            let simpleName = innerClassInfo[2];
            m.simpleName = simpleName !== 0 ? simpleName : null;
        }
        let clinit = data[i++];
        m.clinit = clinit !== 0 ? (() => {
            m.clinit = () => {
            };
            clinit();
        }) : (() => {
        });
        let virtualMethods = data[i++];
        if (virtualMethods !== 0) {
            for (let j = 0;j < virtualMethods.length;j += 2) {
                let name = virtualMethods[j];
                let func = virtualMethods[j + 1];
                if (typeof name === 'string') {
                    name = [name];
                }
                for (let k = 0;k < name.length;++k) {
                    cls.prototype[name[k]] = func;
                }
            }
        }
    }
},
$rt_startThread = (runner, callback) => {
    let result;
    try {
        result = runner();
    } catch (e){
        result = e;
    }
    if (typeof callback !== 'undefined') {
        callback(result);
    } else if (result instanceof Error) {
        throw result;
    }
};
function jl_Object() {
    this.$id$ = 0;
}
let jl_Object__init_ = $this => {
    return;
},
jl_Object__init_0 = () => {
    let var_0 = new jl_Object();
    jl_Object__init_(var_0);
    return var_0;
},
jl_Object_getClass = $this => {
    return $rt_cls(jl_Object_getObjectClassInfo($this));
},
jl_Object_getObjectClassInfo = var$1 => {
    return var$1.constructor;
},
jl_Object_toString = $this => {
    let var$1, var$2, var$3;
    var$1 = jl_Class_getName(jl_Object_getClass($this));
    var$2 = jl_Integer_toHexString(jl_Object_identity($this));
    var$3 = jl_StringBuilder__init_();
    jl_StringBuilder_append(jl_StringBuilder_append0(jl_StringBuilder_append(var$3, var$1), 64), var$2);
    return jl_StringBuilder_toString(var$3);
},
jl_Object_identity = $this => {
    let $platformThis;
    $platformThis = $this;
    if (!$platformThis.$id$)
        $platformThis.$id$ = $rt_nextId();
    return $this.$id$;
},
ji_Serializable = $rt_classWithoutFields(0),
jl_Comparable = $rt_classWithoutFields(0),
jl_CharSequence = $rt_classWithoutFields(0),
jl_String = $rt_classWithoutFields(),
jl_String_EMPTY_CHARS = null,
jl_String_EMPTY = null,
jl_String_CASE_INSENSITIVE_ORDER = null,
jl_String_$callClinit = () => {
    jl_String_$callClinit = $rt_eraseClinit(jl_String);
    jl_String__clinit_();
},
jl_String__init_ = $this => {
    jl_String_$callClinit();
    jl_Object__init_($this);
    $this.$nativeString = "";
},
jl_String__init_6 = () => {
    let var_0 = new jl_String();
    jl_String__init_(var_0);
    return var_0;
},
jl_String__init_0 = ($this, $characters) => {
    let var$2;
    jl_String_$callClinit();
    var$2 = $characters.data;
    jl_Object__init_($this);
    $this.$nativeString = $rt_charArrayToString($characters.data, 0, var$2.length);
},
jl_String__init_3 = var_0 => {
    let var_1 = new jl_String();
    jl_String__init_0(var_1, var_0);
    return var_1;
},
jl_String__init_1 = (var$0, var$1) => {
    var$0.$nativeString = var$1;
},
jl_String__init_4 = var_0 => {
    let var_1 = new jl_String();
    jl_String__init_1(var_1, var_0);
    return var_1;
},
jl_String__init_2 = (var$0, var$1, $offset, $count) => {
    let var$4;
    jl_String_$callClinit();
    var$4 = var$1.data;
    jl_Object__init_(var$0);
    ju_Objects_checkFromIndexSize($offset, $count, var$4.length);
    var$0.$nativeString = $rt_charArrayToString(var$1.data, $offset, $count);
},
jl_String__init_5 = (var_0, var_1, var_2) => {
    let var_3 = new jl_String();
    jl_String__init_2(var_3, var_0, var_1, var_2);
    return var_3;
},
jl_String_charAt = ($this, $index) => {
    if ($index >= 0 && $index < $this.$nativeString.length)
        return $this.$nativeString.charCodeAt($index);
    $rt_throw(jl_StringIndexOutOfBoundsException__init_0());
},
jl_String_length = $this => {
    return $this.$nativeString.length;
},
jl_String_isEmpty = $this => {
    return !$this.$nativeString.length ? 1 : 0;
},
jl_String_endsWith = ($this, $suffix) => {
    let $j, $i, var$4, var$5;
    if ($this !== $suffix) {
        if (jl_String_length($suffix) <= jl_String_length($this)) {
            $j = 0;
            $i = jl_String_length($this) - jl_String_length($suffix) | 0;
            while ($i < jl_String_length($this)) {
                var$4 = $this.$nativeString.charCodeAt($i);
                var$5 = $j + 1 | 0;
                if (var$4 != $suffix.$nativeString.charCodeAt($j))
                    return 0;
                $i = $i + 1 | 0;
                $j = var$5;
            }
            return 1;
        }
        return 0;
    }
    return 1;
},
jl_String_toString = $this => {
    return $this;
},
jl_String_valueOf = $obj => {
    jl_String_$callClinit();
    return $obj !== null ? $obj.$toString() : $rt_s(0);
},
jl_String_equals = ($this, $other) => {
    let $str;
    if ($this !== $other) {
        if ($other instanceof jl_String) {
            $str = $other;
            return $this.$nativeString === $str.$nativeString ? 1 : 0;
        }
        return 0;
    }
    return 1;
},
jl_String__clinit_ = () => {
    jl_String_EMPTY_CHARS = $rt_createCharArray(0);
    jl_String_EMPTY = jl_String__init_6();
    jl_String_CASE_INSENSITIVE_ORDER = jl_String$_clinit_$lambda$_123_0__init_0();
},
jlr_AnnotatedElement = $rt_classWithoutFields(0),
jlr_GenericDeclaration = $rt_classWithoutFields(0),
jlr_Type = $rt_classWithoutFields(0);
function jl_Class() {
    let a = this; jl_Object.call(a);
    a.$flags = 0;
    a.$classInfo = null;
    a.$name = null;
}
let jl_Class__init_0 = ($this, $classInfo) => {
    jl_Object__init_($this);
    $this.$classInfo = $classInfo;
},
jl_Class__init_ = var_0 => {
    let var_1 = new jl_Class();
    jl_Class__init_0(var_1, var_0);
    return var_1;
},
jl_Class_createClass = $classInfo => {
    return jl_Class__init_($classInfo);
},
jl_Class_getClassInfo = $this => {
    return $this.$classInfo;
},
jl_Class_getName = $this => {
    let $metadataName, $result, $itemType, $itemName, var$5;
    if (!($this.$flags & 1)) {
        $this.$flags = $this.$flags | 1;
        $metadataName = $this.$classInfo[$rt_meta].name;
        $result = $metadataName !== null ? $rt_str($metadataName) : null;
        if ($result === null) {
            $itemType = $this.$classInfo[$rt_meta].itemType;
            if ($itemType !== null) {
                $itemName = jl_Class_getName($rt_cls($itemType));
                if ($itemName !== null) {
                    if ($itemType[$rt_meta].itemType === null) {
                        var$5 = jl_StringBuilder__init_();
                        jl_StringBuilder_append0(jl_StringBuilder_append(jl_StringBuilder_append(var$5, $rt_s(1)), $itemName), 59);
                        $result = jl_StringBuilder_toString(var$5);
                    } else {
                        var$5 = jl_StringBuilder__init_();
                        jl_StringBuilder_append(jl_StringBuilder_append0(var$5, 91), $itemName);
                        $result = jl_StringBuilder_toString(var$5);
                    }
                }
            }
        }
        $this.$name = $result;
    }
    return $this.$name;
},
jl_Class_getComponentType = $this => {
    let $itemTypeInfo;
    $itemTypeInfo = $this.$classInfo[$rt_meta].itemType;
    return $itemTypeInfo !== null ? $rt_cls($itemTypeInfo) : null;
},
jl_Number = $rt_classWithoutFields(),
jl_Number__init_ = $this => {
    jl_Object__init_($this);
};
function jl_Integer() {
    jl_Number.call(this);
    this.$value2 = 0;
}
let jl_Integer_TYPE = null,
jl_Integer_integerCache = null,
jl_Integer_$callClinit = () => {
    jl_Integer_$callClinit = $rt_eraseClinit(jl_Integer);
    jl_Integer__clinit_();
},
jl_Integer__init_ = ($this, $value) => {
    jl_Integer_$callClinit();
    jl_Number__init_($this);
    $this.$value2 = $value;
},
jl_Integer__init_0 = var_0 => {
    let var_1 = new jl_Integer();
    jl_Integer__init_(var_1, var_0);
    return var_1;
},
jl_Integer_toHexString = $i => {
    jl_Integer_$callClinit();
    return otci_IntegerUtil_toUnsignedLogRadixString($i, 4);
},
jl_Integer_valueOf = $i => {
    jl_Integer_$callClinit();
    if ($i >= (-128) && $i <= 127) {
        jl_Integer_ensureIntegerCache();
        return jl_Integer_integerCache.data[$i + 128 | 0];
    }
    return jl_Integer__init_0($i);
},
jl_Integer_ensureIntegerCache = () => {
    let $j;
    jl_Integer_$callClinit();
    a: {
        if (jl_Integer_integerCache === null) {
            jl_Integer_integerCache = $rt_createArray(jl_Integer, 256);
            $j = 0;
            while (true) {
                if ($j >= jl_Integer_integerCache.data.length)
                    break a;
                jl_Integer_integerCache.data[$j] = jl_Integer__init_0($j - 128 | 0);
                $j = $j + 1 | 0;
            }
        }
    }
},
jl_Integer_doubleValue = $this => {
    return $this.$value2;
},
jl_Integer_numberOfLeadingZeros = $i => {
    let $n, var$3, var$4;
    jl_Integer_$callClinit();
    if ($i) {
        $n = 0;
        var$3 = $i >>> 16 | 0;
        if (!var$3)
            var$3 = $i;
        else
            $n = 16;
        var$4 = var$3 >>> 8 | 0;
        if (var$4)
            $n = $n | 8;
        else
            var$4 = var$3;
        var$3 = var$4 >>> 4 | 0;
        if (var$3)
            $n = $n | 4;
        else
            var$3 = var$4;
        var$4 = var$3 >>> 2 | 0;
        if (var$4)
            $n = $n | 2;
        else
            var$4 = var$3;
        if (var$4 >>> 1 | 0)
            $n = $n | 1;
        return (32 - $n | 0) - 1 | 0;
    }
    return 32;
},
jl_Integer__clinit_ = () => {
    jl_Integer_TYPE = $rt_cls($rt_intcls);
};
function jl_AbstractStringBuilder() {
    let a = this; jl_Object.call(a);
    a.$buffer = null;
    a.$length0 = 0;
}
let jl_AbstractStringBuilder__init_ = $this => {
    jl_AbstractStringBuilder__init_0($this, 16);
},
jl_AbstractStringBuilder__init_2 = () => {
    let var_0 = new jl_AbstractStringBuilder();
    jl_AbstractStringBuilder__init_(var_0);
    return var_0;
},
jl_AbstractStringBuilder__init_0 = ($this, $capacity) => {
    jl_Object__init_($this);
    $this.$buffer = $rt_createCharArray($capacity);
},
jl_AbstractStringBuilder__init_1 = var_0 => {
    let var_1 = new jl_AbstractStringBuilder();
    jl_AbstractStringBuilder__init_0(var_1, var_0);
    return var_1;
},
jl_AbstractStringBuilder_append0 = ($this, $obj) => {
    return $this.$insert($this.$length0, $obj);
},
jl_AbstractStringBuilder_insert = ($this, $index, $string) => {
    let $i, var$4, var$5;
    if ($index >= 0 && $index <= $this.$length0) {
        a: {
            if ($string !== null) {
                if (!jl_String_isEmpty($string))
                    break a;
                return $this;
            }
            $string = $rt_s(0);
        }
        $this.$ensureCapacity($this.$length0 + jl_String_length($string) | 0);
        $i = $this.$length0 - 1 | 0;
        while ($i >= $index) {
            $this.$buffer.data[$i + jl_String_length($string) | 0] = $this.$buffer.data[$i];
            $i = $i + (-1) | 0;
        }
        $this.$length0 = $this.$length0 + jl_String_length($string) | 0;
        $i = 0;
        while ($i < jl_String_length($string)) {
            var$4 = $this.$buffer.data;
            var$5 = $index + 1 | 0;
            var$4[$index] = jl_String_charAt($string, $i);
            $i = $i + 1 | 0;
            $index = var$5;
        }
        return $this;
    }
    $rt_throw(jl_StringIndexOutOfBoundsException__init_0());
},
jl_AbstractStringBuilder_append = ($this, $value) => {
    return $this.$append$package($value, 10);
},
jl_AbstractStringBuilder_append3 = ($this, $value, $radix) => {
    return $this.$insert$package($this.$length0, $value, $radix);
},
jl_AbstractStringBuilder_insert3 = ($this, $target, $value, $radix) => {
    let $positive, var$5, var$6, $pos, $sz, $posLimit, var$10, var$11;
    $positive = 1;
    if ($value < 0) {
        $positive = 0;
        $value =  -$value | 0;
    }
    a: {
        if ($rt_ucmp($value, $radix) < 0) {
            if (!$positive) {
                jl_AbstractStringBuilder_insertSpace($this, $target, $target + 2 | 0);
                var$5 = $this.$buffer.data;
                var$6 = $target + 1 | 0;
                var$5[$target] = 45;
                $target = var$6;
            } else
                jl_AbstractStringBuilder_insertSpace($this, $target, $target + 1 | 0);
            $this.$buffer.data[$target] = jl_Character_forDigit($value, $radix);
        } else {
            $pos = 1;
            $sz = 1;
            $posLimit = $rt_udiv((-1), $radix);
            b: {
                while (true) {
                    var$10 = $rt_imul($pos, $radix);
                    if ($rt_ucmp(var$10, $value) > 0) {
                        var$10 = $pos;
                        break b;
                    }
                    $sz = $sz + 1 | 0;
                    if ($rt_ucmp(var$10, $posLimit) > 0)
                        break;
                    $pos = var$10;
                }
            }
            if (!$positive)
                $sz = $sz + 1 | 0;
            jl_AbstractStringBuilder_insertSpace($this, $target, $target + $sz | 0);
            if (!$positive) {
                var$5 = $this.$buffer.data;
                var$11 = $target + 1 | 0;
                var$5[$target] = 45;
            } else
                var$11 = $target;
            while (true) {
                if (!var$10)
                    break a;
                var$5 = $this.$buffer.data;
                var$6 = var$11 + 1 | 0;
                var$5[var$11] = jl_Character_forDigit($rt_udiv($value, var$10), $radix);
                $value = $rt_umod($value, var$10);
                var$10 = $rt_udiv(var$10, $radix);
                var$11 = var$6;
            }
        }
    }
    return $this;
},
jl_AbstractStringBuilder_append1 = ($this, $value) => {
    return $this.$insert0($this.$length0, $value);
},
jl_AbstractStringBuilder_insert2 = ($this, $target, $value) => {
    let var$3, $number, $mantissa, $exp, $negative, $intPart, $sz, $mantissaHi, $mantissaLo, $digits, $zeros, $leadingZeros, $leadingZero, var$16, $pos, $lowPart, var$19, var$20, $i, $intDigit, var$23;
    var$3 = $rt_compare_less($value, 0.0);
    if (var$3) {
        if (!(isNaN($value) ? 1 : 0)) {
            if (!jl_Double_isInfinite($value)) {
                jl_AbstractStringBuilder$Constants_$callClinit();
                $number = jl_AbstractStringBuilder$Constants_doubleAnalysisResult;
                otcit_DoubleAnalyzer_analyze($value, $number);
                $mantissa = $number.$mantissa;
                $exp = $number.$exponent;
                $negative = $number.$sign;
                $intPart = 1;
                $sz = 1;
                if ($negative)
                    $sz = 2;
                $mantissaHi = Long_lo(Long_asIntN(64, $mantissa / 1000000000n));
                $mantissaLo = Long_lo(Long_asIntN(64, $mantissa - Long_asIntN(64, Long_fromInt($mantissaHi) * 1000000000n)));
                $digits = 18;
                $zeros = !$mantissaLo ? 9 + jl_AbstractStringBuilder_trailingDecimalZeros($mantissaHi) | 0 : jl_AbstractStringBuilder_trailingDecimalZeros($mantissaLo);
                if ($zeros > 0)
                    $digits = $digits - $zeros | 0;
                $leadingZeros = 0;
                $leadingZero = 0;
                if ($exp < 7 && $exp >= (-3)) {
                    if ($exp < 0) {
                        $intPart = 0;
                        $leadingZeros = ( -$exp | 0) - 1 | 0;
                        $leadingZero = 1;
                        $sz = $sz + 1 | 0;
                        $exp = 0;
                    } else {
                        $intPart = $exp + 1 | 0;
                        $digits = jl_Math_max($digits, $intPart + 1 | 0);
                        $exp = 0;
                    }
                }
                if ($exp) {
                    $sz = $sz + 2 | 0;
                    if (!($exp > (-10) && $exp < 10))
                        $sz = $sz + 1 | 0;
                    if (!($exp > (-100) && $exp < 100))
                        $sz = $sz + 1 | 0;
                    if ($exp < 0)
                        $sz = $sz + 1 | 0;
                }
                if ($exp && $digits == $intPart)
                    $digits = $digits + 1 | 0;
                var$3 = $sz + ($digits + $leadingZeros | 0) | 0;
                jl_AbstractStringBuilder_insertSpace($this, $target, $target + var$3 | 0);
                if ($negative) {
                    var$16 = $this.$buffer.data;
                    var$3 = $target + 1 | 0;
                    var$16[$target] = 45;
                } else
                    var$3 = $target;
                $pos = 100000000;
                $lowPart = 0;
                if ($leadingZero) {
                    var$16 = $this.$buffer.data;
                    var$19 = var$3 + 1 | 0;
                    var$16[var$3] = 48;
                    var$16 = $this.$buffer.data;
                    var$3 = var$19 + 1 | 0;
                    var$16[var$19] = 46;
                    while (true) {
                        var$20 = $leadingZeros + (-1) | 0;
                        if ($leadingZeros <= 0)
                            break;
                        var$16 = $this.$buffer.data;
                        var$19 = var$3 + 1 | 0;
                        var$16[var$3] = 48;
                        $leadingZeros = var$20;
                        var$3 = var$19;
                    }
                }
                $i = 0;
                while ($i < $digits) {
                    if ($pos > 0) {
                        $intDigit = $mantissaHi / $pos | 0;
                        $mantissaHi = $mantissaHi % $pos | 0;
                        $pos = $pos / 10 | 0;
                        if (!$pos && !$lowPart) {
                            $lowPart = 1;
                            $pos = 100000000;
                            $mantissaHi = $mantissaLo;
                        }
                    } else
                        $intDigit = 0;
                    var$16 = $this.$buffer.data;
                    var$19 = var$3 + 1 | 0;
                    var$16[var$3] = (48 + $intDigit | 0) & 65535;
                    $intPart = $intPart + (-1) | 0;
                    if (!$intPart) {
                        var$16 = $this.$buffer.data;
                        var$3 = var$19 + 1 | 0;
                        var$16[var$19] = 46;
                    } else
                        var$3 = var$19;
                    $i = $i + 1 | 0;
                }
                if ($exp) {
                    var$16 = $this.$buffer.data;
                    var$19 = var$3 + 1 | 0;
                    var$16[var$3] = 69;
                    if ($exp < 0) {
                        $exp =  -$exp | 0;
                        var$16 = $this.$buffer.data;
                        var$3 = var$19 + 1 | 0;
                        var$16[var$19] = 45;
                    } else
                        var$3 = var$19;
                    if ($exp < 100) {
                        if ($exp >= 10) {
                            var$16 = $this.$buffer.data;
                            var$19 = var$3 + 1 | 0;
                            var$16[var$3] = (48 + ($exp / 10 | 0) | 0) & 65535;
                        } else
                            var$19 = var$3;
                    } else {
                        var$16 = $this.$buffer.data;
                        var$23 = var$3 + 1 | 0;
                        var$16[var$3] = (48 + ($exp / 100 | 0) | 0) & 65535;
                        $exp = $exp % 100 | 0;
                        var$16 = $this.$buffer.data;
                        var$19 = var$23 + 1 | 0;
                        var$16[var$23] = (48 + ($exp / 10 | 0) | 0) & 65535;
                    }
                    $this.$buffer.data[var$19] = (48 + ($exp % 10 | 0) | 0) & 65535;
                }
                return $this;
            }
            if (var$3 <= 0) {
                jl_AbstractStringBuilder_insertSpace($this, $target, $target + 9 | 0);
                var$16 = $this.$buffer.data;
                var$3 = $target + 1 | 0;
                var$16[$target] = 45;
            } else {
                jl_AbstractStringBuilder_insertSpace($this, $target, $target + 8 | 0);
                var$3 = $target;
            }
            var$16 = $this.$buffer.data;
            var$19 = var$3 + 1 | 0;
            var$16[var$3] = 73;
            var$16 = $this.$buffer.data;
            var$3 = var$19 + 1 | 0;
            var$16[var$19] = 110;
            var$16 = $this.$buffer.data;
            var$19 = var$3 + 1 | 0;
            var$16[var$3] = 102;
            var$16 = $this.$buffer.data;
            var$3 = var$19 + 1 | 0;
            var$16[var$19] = 105;
            var$16 = $this.$buffer.data;
            var$19 = var$3 + 1 | 0;
            var$16[var$3] = 110;
            var$16 = $this.$buffer.data;
            var$3 = var$19 + 1 | 0;
            var$16[var$19] = 105;
            var$16 = $this.$buffer.data;
            var$19 = var$3 + 1 | 0;
            var$16[var$3] = 116;
            $this.$buffer.data[var$19] = 121;
            return $this;
        }
        jl_AbstractStringBuilder_insertSpace($this, $target, $target + 3 | 0);
        var$16 = $this.$buffer.data;
        var$3 = $target + 1 | 0;
        var$16[$target] = 78;
        var$16 = $this.$buffer.data;
        var$19 = var$3 + 1 | 0;
        var$16[var$3] = 97;
        $this.$buffer.data[var$19] = 78;
        return $this;
    }
    if (1.0 / $value !== Infinity) {
        jl_AbstractStringBuilder_insertSpace($this, $target, $target + 4 | 0);
        var$16 = $this.$buffer.data;
        var$3 = $target + 1 | 0;
        var$16[$target] = 45;
        var$16 = $this.$buffer.data;
        var$19 = var$3 + 1 | 0;
        var$16[var$3] = 48;
        var$16 = $this.$buffer.data;
        var$3 = var$19 + 1 | 0;
        var$16[var$19] = 46;
        $this.$buffer.data[var$3] = 48;
        return $this;
    }
    jl_AbstractStringBuilder_insertSpace($this, $target, $target + 3 | 0);
    var$16 = $this.$buffer.data;
    var$3 = $target + 1 | 0;
    var$16[$target] = 48;
    var$16 = $this.$buffer.data;
    var$19 = var$3 + 1 | 0;
    var$16[var$3] = 46;
    $this.$buffer.data[var$19] = 48;
    return $this;
},
jl_AbstractStringBuilder_trailingDecimalZeros = $n => {
    let $result, $zeros, var$4, var$5;
    if ($n % 1000000000 | 0) {
        $result = 0;
        $zeros = 1;
        if (!($n % 100000000 | 0)) {
            $result = 8;
            $zeros = 100000000;
        }
        var$4 = $zeros * 10000 | 0;
        if (!($n % var$4 | 0))
            $result = $result | 4;
        else
            var$4 = $zeros;
        var$5 = var$4 * 100 | 0;
        if (!($n % var$5 | 0))
            $result = $result | 2;
        else
            var$5 = var$4;
        if (!($n % (var$5 * 10 | 0) | 0))
            $result = $result | 1;
        return $result;
    }
    return 9;
},
jl_AbstractStringBuilder_append2 = ($this, $c) => {
    return $this.$insert1($this.$length0, $c);
},
jl_AbstractStringBuilder_insert1 = ($this, $index, $c) => {
    jl_AbstractStringBuilder_insertSpace($this, $index, $index + 1 | 0);
    $this.$buffer.data[$index] = $c;
    return $this;
},
jl_AbstractStringBuilder_insert0 = ($this, $index, $obj) => {
    return $this.$insert2($index, $obj !== null ? $obj.$toString() : $rt_s(0));
},
jl_AbstractStringBuilder_ensureCapacity = ($this, $capacity) => {
    let $newLength;
    if ($this.$buffer.data.length < $capacity) {
        $newLength = $this.$buffer.data.length < 1073741823 ? jl_Math_max($capacity, jl_Math_max($this.$buffer.data.length * 2 | 0, 5)) : 2147483647;
        $this.$buffer = ju_Arrays_copyOf0($this.$buffer, $newLength);
        return;
    }
},
jl_AbstractStringBuilder_toString = $this => {
    return jl_String__init_5($this.$buffer, 0, $this.$length0);
},
jl_AbstractStringBuilder_insertSpace = ($this, $start, $end) => {
    let $sz, $i;
    $sz = $this.$length0 - $start | 0;
    $this.$ensureCapacity(($this.$length0 + $end | 0) - $start | 0);
    $i = $sz - 1 | 0;
    while ($i >= 0) {
        $this.$buffer.data[$end + $i | 0] = $this.$buffer.data[$start + $i | 0];
        $i = $i + (-1) | 0;
    }
    $this.$length0 = $this.$length0 + ($end - $start | 0) | 0;
},
jl_Appendable = $rt_classWithoutFields(0),
jl_StringBuilder = $rt_classWithoutFields(jl_AbstractStringBuilder),
jl_StringBuilder__init_0 = $this => {
    jl_AbstractStringBuilder__init_($this);
},
jl_StringBuilder__init_ = () => {
    let var_0 = new jl_StringBuilder();
    jl_StringBuilder__init_0(var_0);
    return var_0;
},
jl_StringBuilder_append = ($this, $obj) => {
    jl_AbstractStringBuilder_append0($this, $obj);
    return $this;
},
jl_StringBuilder_append1 = ($this, $value) => {
    jl_AbstractStringBuilder_append($this, $value);
    return $this;
},
jl_StringBuilder_append2 = ($this, $value) => {
    jl_AbstractStringBuilder_append1($this, $value);
    return $this;
},
jl_StringBuilder_append0 = ($this, $c) => {
    jl_AbstractStringBuilder_append2($this, $c);
    return $this;
},
jl_StringBuilder_insert1 = ($this, $target, $value) => {
    jl_AbstractStringBuilder_insert2($this, $target, $value);
    return $this;
},
jl_StringBuilder_insert3 = ($this, $index, $obj) => {
    jl_AbstractStringBuilder_insert0($this, $index, $obj);
    return $this;
},
jl_StringBuilder_insert5 = ($this, $index, $c) => {
    jl_AbstractStringBuilder_insert1($this, $index, $c);
    return $this;
},
jl_StringBuilder_insert4 = ($this, $index, $string) => {
    jl_AbstractStringBuilder_insert($this, $index, $string);
    return $this;
},
jl_StringBuilder_toString = $this => {
    return jl_AbstractStringBuilder_toString($this);
},
jl_StringBuilder_ensureCapacity = ($this, var$1) => {
    jl_AbstractStringBuilder_ensureCapacity($this, var$1);
},
jl_StringBuilder_insert2 = ($this, var$1, var$2) => {
    return $this.$insert3(var$1, var$2);
},
jl_StringBuilder_insert = ($this, var$1, var$2) => {
    return $this.$insert4(var$1, var$2);
},
jl_StringBuilder_insert0 = ($this, var$1, var$2) => {
    return $this.$insert5(var$1, var$2);
},
jl_StringBuilder_insert6 = ($this, var$1, var$2) => {
    return $this.$insert6(var$1, var$2);
};
function jl_Throwable() {
    let a = this; jl_Object.call(a);
    a.$message = null;
    a.$cause = null;
    a.$suppressionEnabled = 0;
    a.$writableStackTrace = 0;
    a.$suppressed = null;
}
let jl_Throwable__init_0 = $this => {
    $this.$suppressed = $rt_createArray(jl_Throwable, 0);
    jl_Throwable_initNativeException($this);
    $this.$suppressionEnabled = 1;
    $this.$writableStackTrace = 1;
    $this.$fillInStackTrace();
},
jl_Throwable__init_1 = () => {
    let var_0 = new jl_Throwable();
    jl_Throwable__init_0(var_0);
    return var_0;
},
jl_Throwable__init_ = ($this, $message) => {
    $this.$suppressed = $rt_createArray(jl_Throwable, 0);
    jl_Throwable_initNativeException($this);
    $this.$suppressionEnabled = 1;
    $this.$writableStackTrace = 1;
    $this.$fillInStackTrace();
    $this.$message = $message;
},
jl_Throwable__init_2 = var_0 => {
    let var_1 = new jl_Throwable();
    jl_Throwable__init_(var_1, var_0);
    return var_1;
},
jl_Throwable_fillInStackTrace = $this => {
    return $this;
},
jl_Throwable_initNativeException = $this => {
    $rt_fillNativeException($this);
},
jl_Throwable_getMessage = $this => {
    return $this.$message;
},
jl_Throwable_getCause = $this => {
    return $this.$cause !== $this ? $this.$cause : null;
},
jl_Exception = $rt_classWithoutFields(jl_Throwable),
jl_Exception__init_0 = $this => {
    jl_Throwable__init_0($this);
},
jl_Exception__init_1 = () => {
    let var_0 = new jl_Exception();
    jl_Exception__init_0(var_0);
    return var_0;
},
jl_Exception__init_ = ($this, $message) => {
    jl_Throwable__init_($this, $message);
},
jl_Exception__init_2 = var_0 => {
    let var_1 = new jl_Exception();
    jl_Exception__init_(var_1, var_0);
    return var_1;
},
jl_RuntimeException = $rt_classWithoutFields(jl_Exception),
jl_RuntimeException__init_ = $this => {
    jl_Exception__init_0($this);
},
jl_RuntimeException__init_1 = () => {
    let var_0 = new jl_RuntimeException();
    jl_RuntimeException__init_(var_0);
    return var_0;
},
jl_RuntimeException__init_0 = ($this, $message) => {
    jl_Exception__init_($this, $message);
},
jl_RuntimeException__init_2 = var_0 => {
    let var_1 = new jl_RuntimeException();
    jl_RuntimeException__init_0(var_1, var_0);
    return var_1;
},
otrr_ReflectionInfo = $rt_classWithoutFields(),
otrr_ClassInfo = $rt_classWithoutFields(otrr_ReflectionInfo),
otrr_ClassInfo_newArrayInstance = (var$0, var$1) => {
    switch (var$0.primitiveKind) {
        default: return $rt_createArray(var$0, var$1);
    }
},
otr_StringInfo = $rt_classWithoutFields(otrr_ReflectionInfo),
iitd_GltfDemo = $rt_classWithoutFields(),
iitd_GltfDemo_$callClinit = () => {
    iitd_GltfDemo_$callClinit = $rt_eraseClinit(iitd_GltfDemo);
    iitd_GltfDemo__clinit_();
},
iitd_GltfDemo_main = var$1 => {
    let var$2, var$3, var$4, var$5;
    iitd_GltfDemo_$callClinit();
    ed_DomGlobal_$callClinit();
    var$2 = ed_DomGlobal_document.getElementById("status");
    var$3 = ju_List_of($rt_s(2), $rt_s(3));
    var$4 = iitd_GltfDemo$main$lambda$_1_0__init_0(var$2);
    var$5 = iitd_GltfDemo$main$lambda$_1_1__init_0(var$2);
    otgt_ThreeResources_whenReady($rt_s(4), var$3, var$4, var$5);
},
iitd_GltfDemo_start = $status => {
    let var$2, $width, $height, $scene, var$6, var$7, $camera, $renderer, var$10, var$11, $key, $rim, $floorSettings, var$15, $floor, $grid, $controls, $lastFrame, $mixer, $loader, var$22, $size;
    iitd_GltfDemo_$callClinit();
    ed_DomGlobal_$callClinit();
    var$2 = ed_DomGlobal_document.getElementById("view");
    $width = jl_Math_max(1, var$2.clientWidth);
    $height = jl_Math_max(1, var$2.clientHeight);
    $scene = new globalThis.THREE.Scene();
    var$6 = new globalThis.THREE.Color(725272.0);
    $scene.background = var$6;
    var$7 = $width / $height;
    $camera = new globalThis.THREE.PerspectiveCamera(42.0, var$7, 0.10000000149011612, 100.0);
    $camera.position.set(5.0, 3.4000000953674316, 6.199999809265137);
    $camera.lookAt(0.4000000059604645, 0.10000000149011612, 0.0);
    $renderer = new globalThis.THREE.WebGLRenderer();
    var$10 = globalThis.window.devicePixelRatio;
    $renderer.setPixelRatio(var$10);
    $renderer.setSize($width, $height);
    var$6 = $renderer.domElement;
    var$2.appendChild(var$6);
    var$11 = $rt_createArray(jl_Object, 1);
    var$11.data[0] = otji_JSWrapper_wrap(new globalThis.THREE.HemisphereLight(14150399, 1582387, 1.2000000476837158));
    $rt_apply($scene, "add", otji_JS_wrap(var$11));
    $key = new globalThis.THREE.DirectionalLight(16777215, 2.200000047683716);
    $key.position.set(3.0, 5.0, 4.0);
    var$11 = $rt_createArray(jl_Object, 1);
    var$11.data[0] = otji_JSWrapper_wrap($key);
    $rt_apply($scene, "add", otji_JS_wrap(var$11));
    $rim = new globalThis.THREE.DirectionalLight(4886244, 1.399999976158142);
    $rim.position.set((-4.0), 2.0, (-3.0));
    var$11 = $rt_createArray(jl_Object, 1);
    var$11.data[0] = otji_JSWrapper_wrap($rim);
    $rt_apply($scene, "add", otji_JS_wrap(var$11));
    $floorSettings = new globalThis.Object();
    var$6 = new globalThis.THREE.Color(858144.0);
    $floorSettings.color = var$6;
    var$6 = 0.949999988079071;
    $floorSettings.roughness = var$6;
    var$6 = 0.0;
    $floorSettings.metalness = var$6;
    var$6 = new globalThis.THREE.PlaneGeometry(14.0, 14.0);
    var$15 = new globalThis.THREE.MeshStandardMaterial($floorSettings);
    $floor = new globalThis.THREE.Mesh(var$6, var$15);
    var$6 = $floor.rotation;
    var$15 = (-1.5707963705062866);
    var$6.x = var$15;
    var$6 = $floor.position;
    var$15 = (-1.0199999809265137);
    var$6.y = var$15;
    var$11 = $rt_createArray(jl_Object, 1);
    var$11.data[0] = otji_JSWrapper_wrap($floor);
    $rt_apply($scene, "add", otji_JS_wrap(var$11));
    $grid = new globalThis.THREE.GridHelper(7, 14, 2377310, 1518134);
    var$6 = $grid.position;
    var$15 = (-1.0099999904632568);
    var$6.y = var$15;
    var$11 = $rt_createArray(jl_Object, 1);
    var$11.data[0] = otji_JSWrapper_wrap($grid);
    $rt_apply($scene, "add", otji_JS_wrap(var$11));
    var$6 = $renderer.domElement;
    $controls = new globalThis.THREE.OrbitControls($camera, var$6);
    var$6 = !!1;
    $controls.enableDamping = var$6;
    var$6 = !!0;
    $controls.enablePan = var$6;
    var$6 = 3.0;
    $controls.minDistance = var$6;
    var$6 = 10.0;
    $controls.maxDistance = var$6;
    $controls.target.set(0.30000001192092896, 0.20000000298023224, 0.0);
    $lastFrame = $rt_createDoubleArray(1);
    $lastFrame.data[0] = globalThis.performance.now();
    $mixer = $rt_createArray(jl_Object, 1);
    $loader = new globalThis.THREE.GLTFLoader();
    var$6 = $loader.loadAsync("models/cube.glb");
    var$15 = iitd_GltfDemo$start$lambda$_2_0__init_0($scene, $mixer, $status);
    var$22 = iitd_GltfDemo$start$lambda$_2_1__init_0($status);
    ep_Promise_then$static0(var$6, otji_JSWrapper_unwrap(var$15), otji_JSWrapper_unwrap(var$22));
    $size = $rt_createDoubleArrayFromData([$width, $height]);
    var$6 = iitd_GltfDemo$start$lambda$_2_2__init_0(var$2, $size, $renderer, $camera, $lastFrame, $mixer, $controls, $scene);
    $renderer.setAnimationLoop(otji_JSFunctors_function(otji_JSWrapper_unwrap(var$6), "animate"));
},
iitd_GltfDemo_revision = () => {
    iitd_GltfDemo_$callClinit();
    return jl_String_valueOf(otji_JSWrapper_maybeWrap(jb_JsPropertyMap_get$static(jb_Js_asPropertyMap(otji_JSWrapper_maybeWrap(jb_JsPropertyMap_get$static(globalThis, $rt_s(5)))), $rt_s(6))));
},
iitd_GltfDemo_lambda$start$4 = ($host, $size, $renderer, $camera, $lastFrame, $mixer, $controls, $scene) => {
    let $w, $h, var$11, var$12, $now, $delta;
    iitd_GltfDemo_$callClinit();
    $w = $host.clientWidth;
    $h = $host.clientHeight;
    if ($w > 0.0 && $h > 0.0) {
        var$11 = $size.data;
        if (!($w === var$11[0] && $h === var$11[1])) {
            var$11[0] = $w;
            var$11[1] = $h;
            $renderer.setSize($w, $h);
            $camera.aspect = $w / $h;
            $camera.updateProjectionMatrix();
        }
    }
    var$11 = $lastFrame.data;
    var$12 = $mixer.data;
    $now = globalThis.performance.now();
    $delta = ($now - var$11[0]) / 1000.0;
    var$11[0] = $now;
    if (otji_JSWrapper_unwrap(var$12[0]) !== null)
        (otji_JSWrapper_unwrap(var$12[0])).update($delta);
    $controls.update();
    $renderer.render($scene, $camera);
},
iitd_GltfDemo_lambda$start$3 = ($status, $failure) => {
    let var$3, var$4;
    iitd_GltfDemo_$callClinit();
    var$3 = jl_String_valueOf($failure);
    var$4 = jl_StringBuilder__init_();
    jl_StringBuilder_append(jl_StringBuilder_append(var$4, $rt_s(7)), var$3);
    var$3 = $rt_ustr(jl_StringBuilder_toString(var$4));
    $status.textContent = var$3;
    ed_Element_setAttribute$static($status, $rt_s(8), $rt_s(9));
    return null;
},
iitd_GltfDemo_lambda$start$2 = ($scene, $mixer, $status, $gltf) => {
    let var$5, $generator, $clips, var$8, var$9, var$10;
    iitd_GltfDemo_$callClinit();
    var$5 = $rt_createArray(jl_Object, 1);
    var$5.data[0] = otji_JSWrapper_wrap($gltf.scene);
    $rt_apply($scene, "add", otji_JS_wrap(var$5));
    if (otji_JS_unwrapArray($rt_cls(otji_JSWrapper), $gltf.animations) !== null && (otji_JS_unwrapArray($rt_cls(otji_JSWrapper), $gltf.animations)).data.length > 0) {
        var$5 = $mixer.data;
        var$5[0] = otji_JSWrapper_wrap(new globalThis.THREE.AnimationMixer($gltf.scene));
        (otji_JSWrapper_unwrap(var$5[0])).clipAction(otji_JSWrapper_unwrap((otji_JS_unwrapArray($rt_cls(otji_JSWrapper), $gltf.animations)).data[0])).play();
    }
    $generator = $gltf.asset !== null && $rt_str($gltf.asset.generator) !== null ? $rt_str($gltf.asset.generator) : $rt_s(10);
    $clips = otji_JS_unwrapArray($rt_cls(otji_JSWrapper), $gltf.animations) !== null ? (otji_JS_unwrapArray($rt_cls(otji_JSWrapper), $gltf.animations)).data.length : 0;
    var$8 = $clips == 1 ? $rt_s(11) : $rt_s(12);
    var$9 = iitd_GltfDemo_revision();
    var$10 = jl_StringBuilder__init_();
    jl_StringBuilder_append(jl_StringBuilder_append(jl_StringBuilder_append(jl_StringBuilder_append1(jl_StringBuilder_append(jl_StringBuilder_append(var$10, $generator), $rt_s(13)), $clips), var$8), $rt_s(14)), var$9);
    var$8 = $rt_ustr(jl_StringBuilder_toString(var$10));
    $status.textContent = var$8;
    ed_Element_setAttribute$static($status, $rt_s(8), $rt_s(15));
    return null;
},
iitd_GltfDemo_lambda$main$1 = ($status, $message) => {
    let var$3;
    iitd_GltfDemo_$callClinit();
    var$3 = $rt_ustr($message);
    $status.textContent = var$3;
    ed_Element_setAttribute$static($status, $rt_s(8), $rt_s(9));
},
iitd_GltfDemo_lambda$main$0 = $status => {
    iitd_GltfDemo_$callClinit();
    iitd_GltfDemo_start($status);
},
iitd_GltfDemo__clinit_ = () => {
    return;
},
jl_ClassCastException = $rt_classWithoutFields(jl_RuntimeException),
otp_Platform = $rt_classWithoutFields(),
otji_JS = $rt_classWithoutFields(),
otji_JS_wrap = $array => {
    let var$2, var$3, $result, $i;
    if ($array !== null) {
        var$2 = $array.data;
        var$3 = var$2.length;
        $result = new Array(var$3);
        $i = 0;
        while ($i < var$3) {
            $result[$i] = otji_JSWrapper_unwrap(var$2[$i]);
            $i = $i + 1 | 0;
        }
        return $result;
    }
    return null;
},
otji_JS_unwrapArray = ($type, $array) => {
    let $result, $i, var$5;
    if ($array !== null) {
        $result = jlr_Array_newInstance($type, $array.length);
        $i = 0;
        while (true) {
            var$5 = $result.data;
            if ($i >= var$5.length)
                break;
            var$5[$i] = otji_JSWrapper_wrap(otji_JSWrapper_maybeUnwrap($array[$i]));
            $i = $i + 1 | 0;
        }
        return $result;
    }
    return null;
},
otji_JS_function = (var$1, var$2) => {
    if (var$1 === null || var$1 === undefined) {
        return null;
    }
    let name = 'jso$functor$' + var$2;
    let result = var$1[name];
    if (typeof result !== 'function') {
        let fn = function() {
            return var$1[var$2].apply(var$1, arguments);
        };
        result = () => fn;
        var$1[name] = result;
    }
    return result();
},
otji_JS_functionAsObject = (var$1, var$2) => {
    if (typeof var$1 !== 'function') return var$1;
    let result = {  };
    result[var$2] = var$1;
    return result;
},
otci_IntegerUtil = $rt_classWithoutFields(),
otci_IntegerUtil_toUnsignedLogRadixString = (var$1, var$2) => {
    let $radix, $mask, $sz, $chars, $pos, $target, var$9, $target_0;
    if (var$1) {
        $radix = 1 << var$2;
        $mask = $radix - 1 | 0;
        $sz = (((32 - jl_Integer_numberOfLeadingZeros(var$1) | 0) + var$2 | 0) - 1 | 0) / var$2 | 0;
        $chars = $rt_createCharArray($sz);
        $pos = $rt_imul($sz - 1 | 0, var$2);
        $target = 0;
        while ($pos >= 0) {
            var$9 = $chars.data;
            $target_0 = $target + 1 | 0;
            var$9[$target] = jl_Character_forDigit((var$1 >>> $pos | 0) & $mask, $radix);
            $pos = $pos - var$2 | 0;
            $target = $target_0;
        }
        return jl_String__init_3($chars);
    }
    return $rt_s(16);
},
otj_JSObject = $rt_classWithoutFields(0),
ed_DomGlobal = $rt_classWithoutFields(),
ed_DomGlobal_document = null,
ed_DomGlobal_isSecureContext = 0,
ed_DomGlobal_location = null,
ed_DomGlobal_navigator = null,
ed_DomGlobal_screen = null,
ed_DomGlobal_self = null;
let ed_DomGlobal_top = null,
ed_DomGlobal_visualViewport = null,
ed_DomGlobal_$callClinit = () => {
    ed_DomGlobal_$callClinit = $rt_eraseClinit(ed_DomGlobal);
    ed_DomGlobal__clinit_();
},
ed_DomGlobal__clinit_ = () => {
    ed_DomGlobal_document = globalThis.document;
    ed_DomGlobal_isSecureContext = globalThis.isSecureContext ? 1 : 0;
    ed_DomGlobal_location = globalThis.location;
    ed_DomGlobal_navigator = globalThis.navigator;
    ed_DomGlobal_screen = globalThis.screen;
    ed_DomGlobal_self = globalThis.self;
    ed_DomGlobal_top = globalThis.top;
    ed_DomGlobal_visualViewport = globalThis.visualViewport;
},
jl_Iterable = $rt_classWithoutFields(0),
ju_Collection = $rt_classWithoutFields(0),
ju_SequencedCollection = $rt_classWithoutFields(0),
ju_List = $rt_classWithoutFields(0),
ju_List_of = ($e1, $e2) => {
    ju_Objects_requireNonNull($e1);
    ju_Objects_requireNonNull($e2);
    return ju_TemplateCollections$TwoElementsList__init_0($e1, $e2);
},
jl_Runnable = $rt_classWithoutFields(0);
function iitd_GltfDemo$main$lambda$_1_0() {
    jl_Object.call(this);
    this.$_011 = null;
}
let iitd_GltfDemo$main$lambda$_1_0__init_ = (var$0, var$1) => {
    jl_Object__init_(var$0);
    var$0.$_011 = var$1;
},
iitd_GltfDemo$main$lambda$_1_0__init_0 = var_0 => {
    let var_1 = new iitd_GltfDemo$main$lambda$_1_0();
    iitd_GltfDemo$main$lambda$_1_0__init_(var_1, var_0);
    return var_1;
},
iitd_GltfDemo$main$lambda$_1_0_run = var$0 => {
    iitd_GltfDemo_lambda$main$0(var$0.$_011);
},
juf_Consumer = $rt_classWithoutFields(0);
function iitd_GltfDemo$main$lambda$_1_1() {
    jl_Object.call(this);
    this.$_08 = null;
}
let iitd_GltfDemo$main$lambda$_1_1__init_ = (var$0, var$1) => {
    jl_Object__init_(var$0);
    var$0.$_08 = var$1;
},
iitd_GltfDemo$main$lambda$_1_1__init_0 = var_0 => {
    let var_1 = new iitd_GltfDemo$main$lambda$_1_1();
    iitd_GltfDemo$main$lambda$_1_1__init_(var_1, var_0);
    return var_1;
},
iitd_GltfDemo$main$lambda$_1_1_accept0 = (var$0, var$1) => {
    iitd_GltfDemo$main$lambda$_1_1_accept(var$0, var$1);
},
iitd_GltfDemo$main$lambda$_1_1_accept = (var$0, var$1) => {
    iitd_GltfDemo_lambda$main$1(var$0.$_08, var$1);
},
otgt_ThreeResources = $rt_classWithoutFields(),
otgt_ThreeResources_importedBase = null,
otgt_ThreeResources_core = null,
otgt_ThreeResources_whenReady = ($baseUrl, $addons, $ready, $error) => {
    let var$5, $base, var$7, $all, $parts, $addon;
    if ($baseUrl !== null && $addons !== null && $ready !== null && $error !== null) {
        if (!jl_String_endsWith($baseUrl, $rt_s(17))) {
            var$5 = jl_StringBuilder__init_();
            jl_StringBuilder_append0(jl_StringBuilder_append(var$5, $baseUrl), 47);
            $baseUrl = jl_StringBuilder_toString(var$5);
        }
        $base = otgt_ThreeResources_absolute($baseUrl);
        if (otgt_ThreeResources_importedBase !== null && !jl_String_equals(otgt_ThreeResources_importedBase, $base)) {
            var$5 = otgt_ThreeResources_importedBase;
            var$7 = jl_StringBuilder__init_();
            jl_StringBuilder_append(jl_StringBuilder_append(var$7, $rt_s(18)), var$5);
            $error.$accept0(jl_StringBuilder_toString(var$7));
            return;
        }
        if (otgt_ThreeResources_core === null) {
            otgt_ThreeResources_importedBase = $base;
            otgt_ThreeResources_mapThree($base);
            var$5 = jl_StringBuilder__init_();
            jl_StringBuilder_append(jl_StringBuilder_append(var$5, $base), $rt_s(19));
            otgt_ThreeResources_core = otgt_ThreeResources_load(jl_StringBuilder_toString(var$5));
        }
        $all = otgt_ThreeResources_core;
        $parts = ju_ArrayList__init_1();
        var$7 = $addons.$iterator();
        while (var$7.$hasNext()) {
            $addon = var$7.$next();
            $parts.$add(otji_JSWrapper_maybeWrap(ep_Promise_then$static(otgt_ThreeResources_core, otji_JSWrapper_unwrap(otgt_ThreeResources$whenReady$lambda$_2_0__init_0($base, $addon)))));
        }
        if (!$parts.$isEmpty())
            $all = ep_Promise_then$static(ep_Promise_all($parts.$toArray($rt_createArray(jl_Object, 0))), otji_JSWrapper_unwrap(otgt_ThreeResources$whenReady$lambda$_2_3__init_0()));
        var$5 = otgt_ThreeResources$whenReady$lambda$_2_1__init_0($ready);
        var$7 = otgt_ThreeResources$whenReady$lambda$_2_2__init_0($error, $base);
        ep_Promise_then$static0($all, otji_JSWrapper_unwrap(var$5), otji_JSWrapper_unwrap(var$7));
        return;
    }
    $rt_throw(jl_IllegalArgumentException__init_2($rt_s(20)));
},
otgt_ThreeResources_load = $url => {
    return ep_Promise_then$static(otgt_ThreeResources_importModule$js_body$_6($rt_ustr($url)), otji_JSWrapper_unwrap(otgt_ThreeResources$load$lambda$_3_0__init_0()));
},
otgt_ThreeResources_mapThree = $base => {
    let var$2, var$3;
    ed_DomGlobal_$callClinit();
    var$2 = ed_DomGlobal_document.createElement("script");
    var$3 = "importmap";
    var$2.type = var$3;
    var$3 = jl_StringBuilder__init_();
    jl_StringBuilder_append(jl_StringBuilder_append(jl_StringBuilder_append(jl_StringBuilder_append(jl_StringBuilder_append(var$3, $rt_s(21)), $base), $rt_s(22)), $base), $rt_s(23));
    var$3 = $rt_ustr(jl_StringBuilder_toString(var$3));
    var$2.textContent = var$3;
    ed_DomGlobal_document.head.appendChild(var$2);
},
otgt_ThreeResources_absolute = $url => {
    ed_DomGlobal_$callClinit();
    return $rt_str((new globalThis.URL($rt_ustr($url), $rt_ustr($rt_str(ed_DomGlobal_document.baseURI)))).href);
},
otgt_ThreeResources_lambda$load$5 = $module => {
    let $three, $exports;
    $three = otji_JSWrapper_unwrap(jb_Js_uncheckedCast(otji_JSWrapper_maybeWrap(jb_JsPropertyMap_get$static(globalThis, $rt_s(5)))));
    if ($three === null) {
        $three = jb_JsPropertyMap_of();
        jb_JsPropertyMap_set$static(globalThis, $rt_s(5), otji_JSWrapper_maybeWrap($three));
    }
    $exports = jb_Js_asPropertyMap($module);
    jb_JsPropertyMap_forEach$static($exports, otji_JSWrapper_unwrap(otgt_ThreeResources$lambda$load$5$lambda$_7_0__init_0($three, $exports)));
    return ep_Promise_resolve($module);
},
otgt_ThreeResources_lambda$load$4 = ($target, $exports, $name) => {
    jb_JsPropertyMap_set$static($target, $name, otji_JSWrapper_maybeWrap(jb_JsPropertyMap_get$static($exports, $name)));
},
otgt_ThreeResources_lambda$whenReady$3 = ($error, $base, $failure) => {
    let var$4, var$5;
    var$4 = jl_String_valueOf($failure);
    var$5 = jl_StringBuilder__init_();
    jl_StringBuilder_append(jl_StringBuilder_append(jl_StringBuilder_append(jl_StringBuilder_append(var$5, $rt_s(24)), $base), $rt_s(25)), var$4);
    $error.$accept0(jl_StringBuilder_toString(var$5));
    return null;
},
otgt_ThreeResources_lambda$whenReady$2 = ($ready, $ignored) => {
    $ready.$run();
    return null;
},
otgt_ThreeResources_lambda$whenReady$1 = $ignored => {
    return otgt_ThreeResources_core;
},
otgt_ThreeResources_lambda$whenReady$0 = ($base, $addon, $ignored) => {
    let var$4;
    var$4 = jl_StringBuilder__init_();
    jl_StringBuilder_append(jl_StringBuilder_append(var$4, $base), $addon);
    return otgt_ThreeResources_load(jl_StringBuilder_toString(var$4));
},
otgt_ThreeResources_importModule$js_body$_6 = var$1 => {
    if (!otgt_ThreeResources_importModule$js_body$_6.$native) {
        otgt_ThreeResources_importModule$js_body$_6.$native = function(_0) {
            return (function(url) {
                return import(url);
            })(_0);
        };
        otgt_ThreeResources_importModule$js_body$_6 = otgt_ThreeResources_importModule$js_body$_6.$native;
    }
    return otgt_ThreeResources_importModule$js_body$_6(var$1);
},
ju_Comparator = $rt_classWithoutFields(0),
jl_String$_clinit_$lambda$_123_0 = $rt_classWithoutFields(),
jl_String$_clinit_$lambda$_123_0__init_ = var$0 => {
    jl_Object__init_(var$0);
},
jl_String$_clinit_$lambda$_123_0__init_0 = () => {
    let var_0 = new jl_String$_clinit_$lambda$_123_0();
    jl_String$_clinit_$lambda$_123_0__init_(var_0);
    return var_0;
},
jl_Character = $rt_classWithoutFields(),
jl_Character_TYPE = null,
jl_Character_characterCache = null,
jl_Character_$callClinit = () => {
    jl_Character_$callClinit = $rt_eraseClinit(jl_Character);
    jl_Character__clinit_();
},
jl_Character_forDigit = ($digit, $radix) => {
    jl_Character_$callClinit();
    if ($radix >= 2 && $radix <= 36 && $digit >= 0 && $digit < $radix)
        return $digit >= 10 ? ((97 + $digit | 0) - 10 | 0) & 65535 : (48 + $digit | 0) & 65535;
    return 0;
},
jl_Character__clinit_ = () => {
    jl_Character_TYPE = $rt_cls($rt_charcls);
    jl_Character_characterCache = $rt_createArray(jl_Character, 128);
},
ju_Objects = $rt_classWithoutFields(),
ju_Objects_requireNonNull = $obj => {
    return ju_Objects_requireNonNull0($obj, $rt_s(26));
},
ju_Objects_requireNonNull0 = ($obj, $message) => {
    if ($obj === null)
        $rt_throw(jl_NullPointerException__init_2($message));
    return $obj;
},
ju_Objects_checkFromIndexSize = ($fromIndex, $size, $length) => {
    if ($fromIndex >= 0 && $size >= 0 && $size <= ($length - $fromIndex | 0))
        return $fromIndex;
    $rt_throw(jl_IndexOutOfBoundsException__init_0());
},
ju_AbstractCollection = $rt_classWithoutFields(),
ju_AbstractCollection__init_ = $this => {
    jl_Object__init_($this);
},
ju_AbstractCollection_isEmpty = $this => {
    return !$this.$size() ? 1 : 0;
},
ju_AbstractCollection_toArray = ($this, $a) => {
    let var$2, $i, var$4, $iter;
    var$2 = $a.data;
    $i = $this.$size();
    var$4 = var$2.length;
    if (var$4 >= $i)
        while ($i < var$4) {
            var$2[$i] = null;
            $i = $i + 1 | 0;
        }
    else
        $a = jlr_Array_newInstance(jl_Class_getComponentType(jl_Object_getClass($a)), $i);
    $i = 0;
    $iter = $this.$iterator();
    while ($iter.$hasNext()) {
        var$2 = $a.data;
        var$4 = $i + 1 | 0;
        var$2[$i] = $iter.$next();
        $i = var$4;
    }
    return $a;
};
function ju_AbstractList() {
    ju_AbstractCollection.call(this);
    this.$modCount = 0;
}
let ju_AbstractList__init_ = $this => {
    ju_AbstractCollection__init_($this);
},
ju_AbstractList_iterator = $this => {
    return ju_AbstractList$1__init_0($this);
},
ju_RandomAccess = $rt_classWithoutFields(0),
ju_TemplateCollections$AbstractImmutableList = $rt_classWithoutFields(ju_AbstractList),
ju_TemplateCollections$AbstractImmutableList__init_ = $this => {
    ju_AbstractList__init_($this);
};
function ju_TemplateCollections$TwoElementsList() {
    let a = this; ju_TemplateCollections$AbstractImmutableList.call(a);
    a.$first = null;
    a.$second = null;
}
let ju_TemplateCollections$TwoElementsList__init_ = ($this, $first, $second) => {
    ju_TemplateCollections$AbstractImmutableList__init_($this);
    $this.$first = $first;
    $this.$second = $second;
},
ju_TemplateCollections$TwoElementsList__init_0 = (var_0, var_1) => {
    let var_2 = new ju_TemplateCollections$TwoElementsList();
    ju_TemplateCollections$TwoElementsList__init_(var_2, var_0, var_1);
    return var_2;
},
ju_TemplateCollections$TwoElementsList_size = $this => {
    return 2;
},
ju_TemplateCollections$TwoElementsList_get = ($this, $index) => {
    if ($index) {
        if ($index != 1)
            $rt_throw(jl_IndexOutOfBoundsException__init_0());
        return $this.$second;
    }
    return $this.$first;
},
jl_IllegalArgumentException = $rt_classWithoutFields(jl_RuntimeException),
jl_IllegalArgumentException__init_0 = $this => {
    jl_RuntimeException__init_($this);
},
jl_IllegalArgumentException__init_ = () => {
    let var_0 = new jl_IllegalArgumentException();
    jl_IllegalArgumentException__init_0(var_0);
    return var_0;
},
jl_IllegalArgumentException__init_1 = ($this, $message) => {
    jl_RuntimeException__init_0($this, $message);
},
jl_IllegalArgumentException__init_2 = var_0 => {
    let var_1 = new jl_IllegalArgumentException();
    jl_IllegalArgumentException__init_1(var_1, var_0);
    return var_1;
},
jl_Cloneable = $rt_classWithoutFields(0);
function ju_ArrayList() {
    let a = this; ju_AbstractList.call(a);
    a.$array = null;
    a.$size0 = 0;
}
let ju_ArrayList__init_0 = $this => {
    ju_ArrayList__init_($this, 10);
},
ju_ArrayList__init_1 = () => {
    let var_0 = new ju_ArrayList();
    ju_ArrayList__init_0(var_0);
    return var_0;
},
ju_ArrayList__init_ = ($this, $initialCapacity) => {
    ju_AbstractList__init_($this);
    if ($initialCapacity < 0)
        $rt_throw(jl_IllegalArgumentException__init_());
    $this.$array = $rt_createArray(jl_Object, $initialCapacity);
},
ju_ArrayList__init_2 = var_0 => {
    let var_1 = new ju_ArrayList();
    ju_ArrayList__init_(var_1, var_0);
    return var_1;
},
ju_ArrayList_ensureCapacity = ($this, $minCapacity) => {
    let $newLength;
    if ($this.$array.data.length < $minCapacity) {
        $newLength = $this.$array.data.length < 1073741823 ? jl_Math_max($minCapacity, jl_Math_max($this.$array.data.length * 2 | 0, 5)) : 2147483647;
        $this.$array = ju_Arrays_copyOf($this.$array, $newLength);
    }
},
ju_ArrayList_get = ($this, $index) => {
    ju_ArrayList_checkIndex($this, $index);
    return $this.$array.data[$index];
},
ju_ArrayList_size = $this => {
    return $this.$size0;
},
ju_ArrayList_add = ($this, $element) => {
    let var$2, var$3;
    $this.$ensureCapacity($this.$size0 + 1 | 0);
    var$2 = $this.$array.data;
    var$3 = $this.$size0;
    $this.$size0 = var$3 + 1 | 0;
    var$2[var$3] = $element;
    $this.$modCount = $this.$modCount + 1 | 0;
    return 1;
},
ju_ArrayList_checkIndex = ($this, $index) => {
    if ($index >= 0 && $index < $this.$size0)
        return;
    $rt_throw(jl_IndexOutOfBoundsException__init_0());
},
ep_IThenable$ThenOnFulfilledCallbackFn = $rt_classWithoutFields(0);
function otgt_ThreeResources$whenReady$lambda$_2_0() {
    let a = this; jl_Object.call(a);
    a.$_02 = null;
    a.$_10 = null;
}
let otgt_ThreeResources$whenReady$lambda$_2_0__init_ = (var$0, var$1, var$2) => {
    jl_Object__init_(var$0);
    var$0.$_02 = var$1;
    var$0.$_10 = var$2;
},
otgt_ThreeResources$whenReady$lambda$_2_0__init_0 = (var_0, var_1) => {
    let var_2 = new otgt_ThreeResources$whenReady$lambda$_2_0();
    otgt_ThreeResources$whenReady$lambda$_2_0__init_(var_2, var_0, var_1);
    return var_2;
},
otgt_ThreeResources$whenReady$lambda$_2_0_onInvoke = (var$0, var$1) => {
    return otgt_ThreeResources_lambda$whenReady$0(var$0.$_02, var$0.$_10, var$1);
},
otgt_ThreeResources$whenReady$lambda$_2_0_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
};
function otji_JSWrapper() {
    jl_Object.call(this);
    this.$js = null;
}
let otji_JSWrapper__init_0 = ($this, $js) => {
    jl_Object__init_($this);
    $this.$js = $js;
},
otji_JSWrapper__init_ = var_0 => {
    let var_1 = new otji_JSWrapper();
    otji_JSWrapper__init_0(var_1, var_0);
    return var_1;
},
otji_JSWrapper_wrap = $o => {
    let $type, $isObject, $wrappers, $jsNumber, $numberWrappers, $numberFinalizationRegistry, $existingRef, $existing, $wrapper, $wrapperAsJs, $jsString, $stringWrappers, $stringFinalizationRegistry;
    if ($o !== null) {
        $type = $rt_str(typeof $o);
        $isObject = !jl_String_equals($type, $rt_s(27)) && !jl_String_equals($type, $rt_s(28)) ? 0 : 1;
        a: {
            otji_JSWrapper$Helper_$callClinit();
            $wrappers = otji_JSWrapper$Helper_wrappers;
            if ($wrappers !== null) {
                if (!$isObject) {
                    if (!jl_String_equals($type, $rt_s(29))) {
                        if (jl_String_equals($type, $rt_s(30))) {
                            $jsNumber = $o;
                            $numberWrappers = otji_JSWrapper$Helper_numberWrappers;
                            $numberFinalizationRegistry = otji_JSWrapper$Helper_numberFinalizationRegistry;
                            $existingRef = $numberWrappers.get($jsNumber);
                            $existing = !(typeof $existingRef == 'undefined' ? 1 : 0) ? $existingRef.deref() : void 0;
                            if (typeof $existing == 'undefined' ? 1 : 0) {
                                $wrapper = otji_JSWrapper__init_($o);
                                $wrapperAsJs = $wrapper;
                                $numberWrappers.set($jsNumber, new WeakRef($wrapperAsJs));
                                $numberFinalizationRegistry.register($wrapperAsJs, $jsNumber);
                                return $wrapper;
                            }
                            return $existing;
                        }
                        if (!jl_String_equals($type, $rt_s(31)))
                            break a;
                        else {
                            $existingRef = otji_JSWrapper$Helper_undefinedWrapper;
                            $existing = $existingRef !== null ? $existingRef.deref() : void 0;
                            if (typeof $existing == 'undefined' ? 1 : 0) {
                                $wrapper = otji_JSWrapper__init_($o);
                                $wrapperAsJs = $wrapper;
                                otji_JSWrapper$Helper_undefinedWrapper = new WeakRef($wrapperAsJs);
                                return $wrapper;
                            }
                            return $existing;
                        }
                    }
                    $jsString = $o;
                    $stringWrappers = otji_JSWrapper$Helper_stringWrappers;
                    $stringFinalizationRegistry = otji_JSWrapper$Helper_stringFinalizationRegistry;
                    $existingRef = $stringWrappers.get($jsString);
                    $existing = !(typeof $existingRef == 'undefined' ? 1 : 0) ? $existingRef.deref() : void 0;
                    if (typeof $existing == 'undefined' ? 1 : 0) {
                        $wrapper = otji_JSWrapper__init_($o);
                        $wrapperAsJs = $wrapper;
                        $stringWrappers.set($jsString, new WeakRef($wrapperAsJs));
                        $stringFinalizationRegistry.register($wrapperAsJs, $jsString);
                        return $wrapper;
                    }
                    return $existing;
                }
                $existingRef = $wrappers.get($o);
                $existing = !(typeof $existingRef == 'undefined' ? 1 : 0) ? $existingRef.deref() : void 0;
                if (typeof $existing == 'undefined' ? 1 : 0) {
                    $wrapper = otji_JSWrapper__init_($o);
                    $wrappers.set($o, new WeakRef($wrapper));
                    return $wrapper;
                }
                return $existing;
            }
        }
        return otji_JSWrapper__init_($o);
    }
    return null;
},
otji_JSWrapper_maybeWrap = $o => {
    if ($o !== null && !($o instanceof $rt_objcls()))
        $o = otji_JSWrapper_wrap($o);
    return $o;
},
otji_JSWrapper_unwrap = $o => {
    if ($o !== null)
        return $o instanceof otji_JSWrapper ? $o.$js : $o;
    return null;
},
otji_JSWrapper_maybeUnwrap = $o => {
    if ($o !== null)
        return $o instanceof $rt_objcls() ? otji_JSWrapper_unwrap($o) : $o;
    return null;
},
otji_JSWrapper_javaToJs = $o => {
    if ($o !== null)
        return $o instanceof $rt_objcls() && $o instanceof otji_JSWrapper ? otji_JSWrapper_unwrap($o) : $o;
    return null;
},
otji_JSWrapper_jsToJava = $o => {
    if ($o !== null)
        return !($o instanceof $rt_objcls()) ? otji_JSWrapper_wrap($o) : $o;
    return null;
},
otji_JSWrapper_toString = $this => {
    return !(typeof $this.$js == 'undefined' ? 1 : 0) ? $rt_str($this.$js.toString()) : $rt_s(31);
},
ep_IThenable = $rt_classWithoutFields(0),
ep_Promise = $rt_classWithoutFields(),
ep_Promise_all = $promises => {
    return globalThis.Promise.all(otji_JS_wrap($promises));
},
ep_Promise_resolve = $value => {
    return globalThis.Promise.resolve(otji_JSWrapper_unwrap(jb_Js_nativeCast($value)));
},
ep_Promise_lambda$$nativethen$5 = ($onRejected, $a0) => {
    let var$3;
    var$3 = jb_Js_cast(otji_JSWrapper_maybeWrap($a0));
    return jb_Js_asAny(otji_JSWrapper_maybeWrap($onRejected.onInvoke(otji_JSBoxes_javaToJs(var$3))));
},
ep_Promise_lambda$then$3 = ($onFulfilled, $value) => {
    let var$3;
    var$3 = jb_Js_cast($value);
    return otji_JSWrapper_unwrap(jb_Js_uncheckedCast(otji_JSWrapper_maybeWrap($onFulfilled.onInvoke(otji_JSBoxes_javaToJs(var$3)))));
},
ep_Promise_lambda$then$2 = ($onRejected, $value) => {
    let var$3;
    var$3 = jb_Js_cast($value);
    return otji_JSWrapper_unwrap(jb_Js_uncheckedCast(otji_JSWrapper_maybeWrap($onRejected.onInvoke(otji_JSBoxes_javaToJs(var$3)))));
},
ep_Promise_lambda$then$1 = ($onFulfilled, $value) => {
    let var$3;
    var$3 = jb_Js_cast($value);
    return otji_JSWrapper_unwrap(jb_Js_uncheckedCast(otji_JSWrapper_maybeWrap($onFulfilled.onInvoke(otji_JSBoxes_javaToJs(var$3)))));
},
ep_Promise_then$static0 = ($this, $onFulfilled, $onRejected) => {
    let var$4, var$5;
    var$4 = $onFulfilled !== null ? ep_Promise$then$lambda$_12_0__init_0($onFulfilled) : null;
    var$5 = $onRejected !== null ? ep_Promise$then$lambda$_12_1__init_0($onRejected) : null;
    return ep_Promise_$nativethen$static($this, otji_JSWrapper_unwrap(var$4), otji_JSWrapper_unwrap(var$5));
},
ep_Promise_then$static = ($this, $onFulfilled) => {
    let var$3;
    var$3 = $onFulfilled !== null ? ep_Promise$then$lambda$_13_0__init_0($onFulfilled) : null;
    return $this.then(otji_JSFunctors_function(otji_JSWrapper_unwrap(var$3), "onInvoke"));
},
ep_Promise_$nativethen$static = ($this, $onFulfilled, $onRejected) => {
    let var$4, var$5;
    if ($onRejected !== null) {
        var$4 = ep_Promise$$nativethen$lambda$_16_0__init_0($onRejected);
        var$5 = otji_JSFunctors_object(iic_NativeCallbacks_remember(otji_JSWrapper_maybeWrap($onRejected), $rt_s(32), otji_JSWrapper_unwrap(var$4)), "call");
    } else
        var$5 = null;
    return $this.then(otji_JSFunctors_function($onFulfilled, "onInvoke"), otji_JSFunctors_function(var$5, "call"));
};
function otgt_ThreeResources$whenReady$lambda$_2_1() {
    jl_Object.call(this);
    this.$_04 = null;
}
let otgt_ThreeResources$whenReady$lambda$_2_1__init_ = (var$0, var$1) => {
    jl_Object__init_(var$0);
    var$0.$_04 = var$1;
},
otgt_ThreeResources$whenReady$lambda$_2_1__init_0 = var_0 => {
    let var_1 = new otgt_ThreeResources$whenReady$lambda$_2_1();
    otgt_ThreeResources$whenReady$lambda$_2_1__init_(var_1, var_0);
    return var_1;
},
otgt_ThreeResources$whenReady$lambda$_2_1_onInvoke = (var$0, var$1) => {
    return otgt_ThreeResources_lambda$whenReady$2(var$0.$_04, var$1);
},
otgt_ThreeResources$whenReady$lambda$_2_1_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
},
ep_IThenable$ThenOnRejectedCallbackFn = $rt_classWithoutFields(0);
function otgt_ThreeResources$whenReady$lambda$_2_2() {
    let a = this; jl_Object.call(a);
    a.$_00 = null;
    a.$_1 = null;
}
let otgt_ThreeResources$whenReady$lambda$_2_2__init_ = (var$0, var$1, var$2) => {
    jl_Object__init_(var$0);
    var$0.$_00 = var$1;
    var$0.$_1 = var$2;
},
otgt_ThreeResources$whenReady$lambda$_2_2__init_0 = (var_0, var_1) => {
    let var_2 = new otgt_ThreeResources$whenReady$lambda$_2_2();
    otgt_ThreeResources$whenReady$lambda$_2_2__init_(var_2, var_0, var_1);
    return var_2;
},
otgt_ThreeResources$whenReady$lambda$_2_2_onInvoke = (var$0, var$1) => {
    return otgt_ThreeResources_lambda$whenReady$3(var$0.$_00, var$0.$_1, var$1);
},
otgt_ThreeResources$whenReady$lambda$_2_2_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
},
otgt_ThreeResources$whenReady$lambda$_2_3 = $rt_classWithoutFields(),
otgt_ThreeResources$whenReady$lambda$_2_3__init_ = var$0 => {
    jl_Object__init_(var$0);
},
otgt_ThreeResources$whenReady$lambda$_2_3__init_0 = () => {
    let var_0 = new otgt_ThreeResources$whenReady$lambda$_2_3();
    otgt_ThreeResources$whenReady$lambda$_2_3__init_(var_0);
    return var_0;
},
otgt_ThreeResources$whenReady$lambda$_2_3_onInvoke = (var$0, var$1) => {
    return otgt_ThreeResources_lambda$whenReady$1(var$1);
},
otgt_ThreeResources$whenReady$lambda$_2_3_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
},
otgt_ThreeResources$load$lambda$_3_0 = $rt_classWithoutFields(),
otgt_ThreeResources$load$lambda$_3_0__init_ = var$0 => {
    jl_Object__init_(var$0);
},
otgt_ThreeResources$load$lambda$_3_0__init_0 = () => {
    let var_0 = new otgt_ThreeResources$load$lambda$_3_0();
    otgt_ThreeResources$load$lambda$_3_0__init_(var_0);
    return var_0;
},
otgt_ThreeResources$load$lambda$_3_0_onInvoke = (var$0, var$1) => {
    return otgt_ThreeResources_lambda$load$5(var$1);
},
otgt_ThreeResources$load$lambda$_3_0_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
};
function ep_Promise$then$lambda$_13_0() {
    jl_Object.call(this);
    this.$_09 = null;
}
let ep_Promise$then$lambda$_13_0__init_ = (var$0, var$1) => {
    jl_Object__init_(var$0);
    var$0.$_09 = var$1;
},
ep_Promise$then$lambda$_13_0__init_0 = var_0 => {
    let var_1 = new ep_Promise$then$lambda$_13_0();
    ep_Promise$then$lambda$_13_0__init_(var_1, var_0);
    return var_1;
},
ep_Promise$then$lambda$_13_0_onInvoke = (var$0, var$1) => {
    return ep_Promise_lambda$then$3(var$0.$_09, var$1);
},
ep_Promise$then$lambda$_13_0_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
},
otji_JSFunctors = $rt_classWithoutFields(),
otji_JSFunctors_function = ($value, $method) => {
    let $marshallable;
    if ($value !== null && !(typeof $value === 'function' ? 1 : 0)) {
        if ($rt_isInstance(otji_JSWrapper_maybeWrap($value), otji_JSMarshallable)) {
            $marshallable = otji_JSWrapper_maybeWrap($value);
            return otji_JS_function($marshallable.$marshallToJs(), $method);
        }
        return otji_JS_function($value, $method);
    }
    return $value;
},
otji_JSFunctors_object = ($value, $method) => {
    if ($value !== null && (typeof $value === 'function' ? 1 : 0))
        return otji_JS_functionAsObject($value, $method);
    return $value;
};
function ep_Promise$then$lambda$_12_0() {
    jl_Object.call(this);
    this.$_01 = null;
}
let ep_Promise$then$lambda$_12_0__init_ = (var$0, var$1) => {
    jl_Object__init_(var$0);
    var$0.$_01 = var$1;
},
ep_Promise$then$lambda$_12_0__init_0 = var_0 => {
    let var_1 = new ep_Promise$then$lambda$_12_0();
    ep_Promise$then$lambda$_12_0__init_(var_1, var_0);
    return var_1;
},
ep_Promise$then$lambda$_12_0_onInvoke = (var$0, var$1) => {
    return ep_Promise_lambda$then$1(var$0.$_01, var$1);
},
ep_Promise$then$lambda$_12_0_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
};
function ep_Promise$then$lambda$_12_1() {
    jl_Object.call(this);
    this.$_0 = null;
}
let ep_Promise$then$lambda$_12_1__init_ = (var$0, var$1) => {
    jl_Object__init_(var$0);
    var$0.$_0 = var$1;
},
ep_Promise$then$lambda$_12_1__init_0 = var_0 => {
    let var_1 = new ep_Promise$then$lambda$_12_1();
    ep_Promise$then$lambda$_12_1__init_(var_1, var_0);
    return var_1;
},
ep_Promise$then$lambda$_12_1_onInvoke = (var$0, var$1) => {
    return ep_Promise_lambda$then$2(var$0.$_0, var$1);
},
ep_Promise$then$lambda$_12_1_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
},
jl_IndexOutOfBoundsException = $rt_classWithoutFields(jl_RuntimeException),
jl_IndexOutOfBoundsException__init_ = $this => {
    jl_RuntimeException__init_($this);
},
jl_IndexOutOfBoundsException__init_0 = () => {
    let var_0 = new jl_IndexOutOfBoundsException();
    jl_IndexOutOfBoundsException__init_(var_0);
    return var_0;
},
jl_NullPointerException = $rt_classWithoutFields(jl_RuntimeException),
jl_NullPointerException__init_ = ($this, $message) => {
    jl_RuntimeException__init_0($this, $message);
},
jl_NullPointerException__init_2 = var_0 => {
    let var_1 = new jl_NullPointerException();
    jl_NullPointerException__init_(var_1, var_0);
    return var_1;
},
jl_NullPointerException__init_0 = $this => {
    jl_RuntimeException__init_($this);
},
jl_NullPointerException__init_1 = () => {
    let var_0 = new jl_NullPointerException();
    jl_NullPointerException__init_0(var_0);
    return var_0;
},
otji_JSMarshallable = $rt_classWithoutFields(0),
otjc_JSObjects = $rt_classWithoutFields(),
otji_JSWrapper$Helper = $rt_classWithoutFields(),
otji_JSWrapper$Helper_hashCodes = null,
otji_JSWrapper$Helper_wrappers = null,
otji_JSWrapper$Helper_stringWrappers = null,
otji_JSWrapper$Helper_numberWrappers = null,
otji_JSWrapper$Helper_undefinedWrapper = null,
otji_JSWrapper$Helper_stringFinalizationRegistry = null,
otji_JSWrapper$Helper_numberFinalizationRegistry = null,
otji_JSWrapper$Helper_$callClinit = () => {
    otji_JSWrapper$Helper_$callClinit = $rt_eraseClinit(otji_JSWrapper$Helper);
    otji_JSWrapper$Helper__clinit_();
},
otji_JSWrapper$Helper_lambda$static$1 = $token => {
    otji_JSWrapper$Helper_$callClinit();
    otji_JSWrapper$Helper_numberWrappers.delete($token);
},
otji_JSWrapper$Helper_lambda$static$0 = $token => {
    otji_JSWrapper$Helper_$callClinit();
    otji_JSWrapper$Helper_stringWrappers.delete($token);
},
otji_JSWrapper$Helper__clinit_ = () => {
    let var$1;
    otji_JSWrapper$Helper_hashCodes = new WeakMap();
    var$1 = (typeof WeakRef !== 'undefined' ? 1 : 0) ? new WeakMap() : null;
    otji_JSWrapper$Helper_wrappers = var$1;
    var$1 = (typeof WeakRef !== 'undefined' ? 1 : 0) ? new Map() : null;
    otji_JSWrapper$Helper_stringWrappers = var$1;
    var$1 = (typeof WeakRef !== 'undefined' ? 1 : 0) ? new Map() : null;
    otji_JSWrapper$Helper_numberWrappers = var$1;
    if (otji_JSWrapper$Helper_stringWrappers !== null) {
        var$1 = otji_JSWrapper$Helper$_clinit_$lambda$_3_0__init_0();
        var$1 = new FinalizationRegistry(otji_JSFunctors_function(otji_JSWrapper_unwrap(var$1), "accept"));
    } else
        var$1 = null;
    otji_JSWrapper$Helper_stringFinalizationRegistry = var$1;
    if (otji_JSWrapper$Helper_numberWrappers !== null) {
        var$1 = otji_JSWrapper$Helper$_clinit_$lambda$_3_1__init_0();
        var$1 = new FinalizationRegistry(otji_JSFunctors_function(otji_JSWrapper_unwrap(var$1), "accept"));
    } else
        var$1 = null;
    otji_JSWrapper$Helper_numberFinalizationRegistry = var$1;
},
otjc_JSUndefined = $rt_classWithoutFields(),
ep_Promise$$Raw$callback1_1 = $rt_classWithoutFields(0);
function ep_Promise$$nativethen$lambda$_16_0() {
    jl_Object.call(this);
    this.$_06 = null;
}
let ep_Promise$$nativethen$lambda$_16_0__init_ = (var$0, var$1) => {
    jl_Object__init_(var$0);
    var$0.$_06 = var$1;
},
ep_Promise$$nativethen$lambda$_16_0__init_0 = var_0 => {
    let var_1 = new ep_Promise$$nativethen$lambda$_16_0();
    ep_Promise$$nativethen$lambda$_16_0__init_(var_1, var_0);
    return var_1;
},
ep_Promise$$nativethen$lambda$_16_0_call = (var$0, var$1) => {
    return ep_Promise_lambda$$nativethen$5(var$0.$_06, var$1);
},
ep_Promise$$nativethen$lambda$_16_0_call$exported$0 = (var$1, var$2) => {
    return var$1.$call(var$2);
},
iic_NativeCallbacks = $rt_classWithoutFields(),
iic_NativeCallbacks_CACHE = null,
iic_NativeCallbacks_$callClinit = () => {
    iic_NativeCallbacks_$callClinit = $rt_eraseClinit(iic_NativeCallbacks);
    iic_NativeCallbacks__clinit_();
},
iic_NativeCallbacks_remember = ($callback, $shape, $adapter) => {
    iic_NativeCallbacks_$callClinit();
    return iic_NativeCallbacks_rememberNative$js_body$_3(iic_NativeCallbacks_CACHE, otji_JSBoxes_javaToJs($callback), $rt_ustr($shape), $adapter);
},
iic_NativeCallbacks__clinit_ = () => {
    iic_NativeCallbacks_CACHE = new WeakMap();
},
iic_NativeCallbacks_rememberNative$js_body$_3 = (var$1, var$2, var$3, var$4) => {
    var entries = var$1.get(var$2);
    if (!entries) {
        entries = new Map();
        var$1.set(var$2, entries);
    }
    if (!entries.has(var$3)) entries.set(var$3, var$4);
    return entries.get(var$3);
},
otji_JSBoxes = $rt_classWithoutFields(),
otji_JSBoxes_javaToJs = var$1 => {
    if (!(var$1 instanceof jl_Double)) {
        if (var$1 instanceof jl_Boolean)
            return !!var$1.$booleanValue();
        return otji_JSWrapper_javaToJs(var$1);
    }
    return var$1.$doubleValue();
},
otji_JSBoxes_castBox = ($value, $type) => {
    let $js;
    if ($value instanceof otji_JSWrapper) {
        $js = $value.$js;
        if ((typeof $js === 'number' ? 1 : 0) && $type !== $rt_cls(jl_Boolean))
            return otji_JSBoxes_number($type, $js);
        if ((typeof $js === 'boolean' ? 1 : 0) && $type === $rt_cls(jl_Boolean))
            return jl_Boolean_valueOf($js ? 1 : 0);
        return $value;
    }
    return $value;
},
otji_JSBoxes_instanceBox = $value => {
    let $js;
    if ($value instanceof otji_JSWrapper) {
        $js = $value.$js;
        if (!(typeof $js === 'number' ? 1 : 0)) {
            if (typeof $js === 'boolean' ? 1 : 0)
                return jl_Boolean_valueOf($js ? 1 : 0);
            return $value;
        }
        return jl_Double_valueOf($js);
    }
    return $value;
},
otji_JSBoxes_number = ($type, $value) => {
    if ($type !== $rt_cls(jl_Float)) {
        if ($type !== $rt_cls(jl_Integer)) {
            if ($type !== $rt_cls(jl_Short)) {
                if ($type === $rt_cls(jl_Byte))
                    return jl_Byte_valueOf($rt_doubleToInt($value) << 24 >> 24);
                return jl_Double_valueOf($value);
            }
            return jl_Short_valueOf($rt_doubleToInt($value) << 16 >> 16);
        }
        return jl_Integer_valueOf($rt_doubleToInt($value));
    }
    return jl_Float_valueOf($value);
},
otjc_JSWeakRef = $rt_classWithoutFields(),
otji_JSWrapper$Helper$FinalizationRegistryConsumer = $rt_classWithoutFields(0),
otji_JSWrapper$Helper$_clinit_$lambda$_3_0 = $rt_classWithoutFields(),
otji_JSWrapper$Helper$_clinit_$lambda$_3_0__init_ = var$0 => {
    jl_Object__init_(var$0);
},
otji_JSWrapper$Helper$_clinit_$lambda$_3_0__init_0 = () => {
    let var_0 = new otji_JSWrapper$Helper$_clinit_$lambda$_3_0();
    otji_JSWrapper$Helper$_clinit_$lambda$_3_0__init_(var_0);
    return var_0;
},
otji_JSWrapper$Helper$_clinit_$lambda$_3_0_accept = (var$0, var$1) => {
    otji_JSWrapper$Helper_lambda$static$0(var$1);
},
otji_JSWrapper$Helper$_clinit_$lambda$_3_0_accept$exported$0 = (var$1, var$2) => {
    var$1.$accept1(var$2);
},
otji_JSWrapper$Helper$_clinit_$lambda$_3_1 = $rt_classWithoutFields(),
otji_JSWrapper$Helper$_clinit_$lambda$_3_1__init_ = var$0 => {
    jl_Object__init_(var$0);
},
otji_JSWrapper$Helper$_clinit_$lambda$_3_1__init_0 = () => {
    let var_0 = new otji_JSWrapper$Helper$_clinit_$lambda$_3_1();
    otji_JSWrapper$Helper$_clinit_$lambda$_3_1__init_(var_0);
    return var_0;
},
otji_JSWrapper$Helper$_clinit_$lambda$_3_1_accept = (var$0, var$1) => {
    otji_JSWrapper$Helper_lambda$static$1(var$1);
},
otji_JSWrapper$Helper$_clinit_$lambda$_3_1_accept$exported$0 = (var$1, var$2) => {
    var$1.$accept1(var$2);
};
function jl_Double() {
    jl_Number.call(this);
    this.$value0 = 0.0;
}
let jl_Double_TYPE = null,
jl_Double_$callClinit = () => {
    jl_Double_$callClinit = $rt_eraseClinit(jl_Double);
    jl_Double__clinit_();
},
jl_Double__init_ = ($this, $value) => {
    jl_Double_$callClinit();
    jl_Number__init_($this);
    $this.$value0 = $value;
},
jl_Double__init_0 = var_0 => {
    let var_1 = new jl_Double();
    jl_Double__init_(var_1, var_0);
    return var_1;
},
jl_Double_doubleValue = $this => {
    return $this.$value0;
},
jl_Double_valueOf = $d => {
    jl_Double_$callClinit();
    return jl_Double__init_0($d);
},
jl_Double_toString = $d => {
    jl_Double_$callClinit();
    return ((jl_StringBuilder__init_()).$append6($d)).$toString();
},
jl_Double_toString0 = $this => {
    return jl_Double_toString($this.$value0);
},
jl_Double_isInfinite = $v => {
    jl_Double_$callClinit();
    return !(isFinite($v) ? 1 : 0) && !(isNaN($v) ? 1 : 0) ? 1 : 0;
},
jl_Double_doubleToLongBits = $value => {
    jl_Double_$callClinit();
    if (isNaN($value) ? 1 : 0)
        return 9221120237041090560n;
    return $rt_doubleToRawLongBits($value);
},
jl_Double__clinit_ = () => {
    jl_Double_TYPE = $rt_cls($rt_doublecls);
};
function jl_Boolean() {
    jl_Object.call(this);
    this.$value = 0;
}
let jl_Boolean_TRUE = null,
jl_Boolean_FALSE = null,
jl_Boolean_TYPE = null,
jl_Boolean_$callClinit = () => {
    jl_Boolean_$callClinit = $rt_eraseClinit(jl_Boolean);
    jl_Boolean__clinit_();
},
jl_Boolean__init_0 = ($this, $value) => {
    jl_Boolean_$callClinit();
    jl_Object__init_($this);
    $this.$value = $value;
},
jl_Boolean__init_ = var_0 => {
    let var_1 = new jl_Boolean();
    jl_Boolean__init_0(var_1, var_0);
    return var_1;
},
jl_Boolean_booleanValue = $this => {
    return $this.$value;
},
jl_Boolean_valueOf = $value => {
    jl_Boolean_$callClinit();
    return $value ? jl_Boolean_TRUE : jl_Boolean_FALSE;
},
jl_Boolean_toString = $value => {
    jl_Boolean_$callClinit();
    return $value ? $rt_s(33) : $rt_s(34);
},
jl_Boolean_toString0 = $this => {
    return jl_Boolean_toString($this.$value);
},
jl_Boolean__clinit_ = () => {
    jl_Boolean_TRUE = jl_Boolean__init_(1);
    jl_Boolean_FALSE = jl_Boolean__init_(0);
    jl_Boolean_TYPE = $rt_cls($rt_booleancls);
},
otjc_JSNumber = $rt_classWithoutFields(),
otjc_JSBoolean = $rt_classWithoutFields(),
ju_Iterator = $rt_classWithoutFields(0);
function ju_AbstractList$1() {
    let a = this; jl_Object.call(a);
    a.$index = 0;
    a.$modCount0 = 0;
    a.$size1 = 0;
    a.$removeIndex = 0;
    a.$this$0 = null;
}
let ju_AbstractList$1__init_ = ($this, $this$0) => {
    $this.$this$0 = $this$0;
    jl_Object__init_($this);
    $this.$modCount0 = $this.$this$0.$modCount;
    $this.$size1 = $this.$this$0.$size();
    $this.$removeIndex = (-1);
},
ju_AbstractList$1__init_0 = var_0 => {
    let var_1 = new ju_AbstractList$1();
    ju_AbstractList$1__init_(var_1, var_0);
    return var_1;
},
ju_AbstractList$1_hasNext = $this => {
    return $this.$index < $this.$size1 ? 1 : 0;
},
ju_AbstractList$1_next = $this => {
    let var$1, var$2;
    ju_AbstractList$1_checkConcurrentModification($this);
    $this.$removeIndex = $this.$index;
    var$1 = $this.$this$0;
    var$2 = $this.$index;
    $this.$index = var$2 + 1 | 0;
    return var$1.$get(var$2);
},
ju_AbstractList$1_checkConcurrentModification = $this => {
    if ($this.$modCount0 != $this.$this$0.$modCount)
        $rt_throw(ju_ConcurrentModificationException__init_0());
},
jlr_Array = $rt_classWithoutFields(),
jlr_Array_newInstance = ($componentType, $length) => {
    let $cls;
    if ($componentType !== null) {
        if ($componentType !== $rt_cls($rt_voidcls)) {
            if ($length >= 0) {
                $cls = jl_Class_getClassInfo($componentType);
                return otrr_ClassInfo_newArrayInstance($cls, $length);
            }
            $rt_throw(jl_NegativeArraySizeException__init_0());
        }
        $rt_throw(jl_IllegalArgumentException__init_());
    }
    $rt_throw(jl_NullPointerException__init_1());
},
jb_Js = $rt_classWithoutFields(),
jb_Js_nativeCast = $v => {
    return otji_JSWrapper_maybeWrap(jb_Js_asAny($v));
},
jb_Js_fromNative = $value => {
    let $type;
    if ($value !== null && !($value instanceof jl_String) && !(otji_JSBoxes_instanceBox($value) instanceof jl_Number) && !(otji_JSBoxes_instanceBox($value) instanceof jl_Boolean)) {
        $type = $rt_str(typeof otji_JSBoxes_javaToJs($value));
        if (!jl_String_equals($rt_s(31), $type)) {
            if (!jl_String_equals($rt_s(29), $type)) {
                if (!jl_String_equals($rt_s(30), $type)) {
                    if (jl_String_equals($rt_s(35), $type))
                        return jl_Boolean_valueOf(otji_JSBoxes_javaToJs($value) ? 1 : 0);
                    return $value;
                }
                return jl_Double_valueOf(otji_JSBoxes_javaToJs($value));
            }
            return jb_Js_asString($value);
        }
        return null;
    }
    return $value;
},
jb_Js_cast = $value => {
    return jb_Js_fromNative($value);
},
jb_Js_uncheckedCast = $value => {
    return jb_Js_cast($value);
},
jb_Js_asString = $value => {
    return !($value instanceof jl_String) ? $rt_str(otji_JSBoxes_javaToJs($value)) : $value;
},
jb_Js_asAny = $value => {
    let $values, $array, $i, var$5;
    if (!$rt_isInstance($value, iic_NativeHandle)) {
        if (!$rt_isInstance($value, $rt_arraycls(jl_Object))) {
            if (!($value instanceof jl_String)) {
                if (!(otji_JSBoxes_instanceBox($value) instanceof jl_Number)) {
                    if (otji_JSBoxes_instanceBox($value) instanceof jl_Boolean)
                        return !!(otji_JSBoxes_castBox($value, $rt_cls(jl_Boolean))).$booleanValue();
                    return otji_JSBoxes_javaToJs($value);
                }
                return (otji_JSBoxes_castBox($value, $rt_cls(jl_Number))).$doubleValue();
            }
            return $rt_ustr($value);
        }
        $values = $value;
        $array = jb_Js_newArray$js_body$_29();
        $i = 0;
        while (true) {
            var$5 = $values.data;
            if ($i >= var$5.length)
                break;
            $array[$i] = jb_Js_asAny(var$5[$i]);
            $i = $i + 1 | 0;
        }
        return $array;
    }
    return $value.$unwrap0();
},
jb_Js_asPropertyMap = $value => {
    if ($rt_isInstance($value, iic_NativeHandle))
        $value = $value.$unwrap0();
    return otji_JSBoxes_javaToJs($value);
},
jb_Js_emptyMap$js_body$_15 = () => {
    return {  };
},
jb_Js_newArray$js_body$_29 = () => {
    return [];
},
jb_JsPropertyMap = $rt_classWithoutFields(0),
jb_JsPropertyMap_of = () => {
    return otji_JSWrapper_unwrap(jb_Js_uncheckedCast(otji_JSWrapper_maybeWrap(jb_Js_emptyMap$js_body$_15())));
},
jb_JsPropertyMap_get$static = ($this, $key) => {
    return jb_Js_cast(jb_Js_fromNative(otji_JSWrapper_maybeWrap($this[$rt_ustr($key)])));
},
jb_JsPropertyMap_set$static = ($this, $key, $value) => {
    let var$4;
    var$4 = jb_Js_asAny($value);
    $this[$rt_ustr($key)] = var$4;
},
jb_JsPropertyMap_forEach$static = ($this, $cb) => {
    (Object.keys($this)).forEach(otji_JSFunctors_function($cb, "onKey"));
},
jb_JsForEachCallbackFn = $rt_classWithoutFields(0);
function otgt_ThreeResources$lambda$load$5$lambda$_7_0() {
    let a = this; jl_Object.call(a);
    a.$_010 = null;
    a.$_13 = null;
}
let otgt_ThreeResources$lambda$load$5$lambda$_7_0__init_ = (var$0, var$1, var$2) => {
    jl_Object__init_(var$0);
    var$0.$_010 = var$1;
    var$0.$_13 = var$2;
},
otgt_ThreeResources$lambda$load$5$lambda$_7_0__init_0 = (var_0, var_1) => {
    let var_2 = new otgt_ThreeResources$lambda$load$5$lambda$_7_0();
    otgt_ThreeResources$lambda$load$5$lambda$_7_0__init_(var_2, var_0, var_1);
    return var_2;
},
otgt_ThreeResources$lambda$load$5$lambda$_7_0_onKey = (var$0, var$1) => {
    otgt_ThreeResources_lambda$load$4(var$0.$_010, var$0.$_13, var$1);
},
otgt_ThreeResources$lambda$load$5$lambda$_7_0_onKey$exported$0 = (var$1, var$2) => {
    var$2 = $rt_str(var$2);
    var$1.$onKey(var$2);
},
jl_NegativeArraySizeException = $rt_classWithoutFields(jl_RuntimeException),
jl_NegativeArraySizeException__init_ = $this => {
    jl_RuntimeException__init_($this);
},
jl_NegativeArraySizeException__init_0 = () => {
    let var_0 = new jl_NegativeArraySizeException();
    jl_NegativeArraySizeException__init_(var_0);
    return var_0;
},
iic_NativeHandle = $rt_classWithoutFields(0),
ed_EventTarget = $rt_classWithoutFields(0),
ed_Node = $rt_classWithoutFields(),
ed_Element = $rt_classWithoutFields(ed_Node),
ed_Element_ALLOW_KEYBOARD_INPUT = 0,
ed_Element_$callClinit = () => {
    ed_Element_$callClinit = $rt_eraseClinit(ed_Element);
    ed_Element__clinit_();
},
ed_Element__clinit_ = () => {
    ed_Element_ALLOW_KEYBOARD_INPUT = globalThis.Element.ALLOW_KEYBOARD_INPUT;
},
ed_Element_setAttribute$static = ($this, $name, $value) => {
    let var$4;
    ed_Element_$callClinit();
    var$4 = otji_JSWrapper_unwrap(jb_Js_nativeCast($value));
    $this.setAttribute($rt_ustr($name), var$4);
};
function jl_Float() {
    jl_Number.call(this);
    this.$value3 = 0.0;
}
let jl_Float_TYPE = null,
jl_Float_$callClinit = () => {
    jl_Float_$callClinit = $rt_eraseClinit(jl_Float);
    jl_Float__clinit_();
},
jl_Float__init_ = ($this, $value) => {
    jl_Float_$callClinit();
    jl_Number__init_($this);
    $this.$value3 = $value;
},
jl_Float__init_0 = var_0 => {
    let var_1 = new jl_Float();
    jl_Float__init_(var_1, var_0);
    return var_1;
},
jl_Float_doubleValue = $this => {
    return $this.$value3;
},
jl_Float_valueOf = $d => {
    jl_Float_$callClinit();
    return jl_Float__init_0($d);
},
jl_Float__clinit_ = () => {
    jl_Float_TYPE = $rt_cls($rt_floatcls);
};
function jl_Short() {
    jl_Number.call(this);
    this.$value4 = 0;
}
let jl_Short_TYPE = null,
jl_Short_shortCache = null,
jl_Short_$callClinit = () => {
    jl_Short_$callClinit = $rt_eraseClinit(jl_Short);
    jl_Short__clinit_();
},
jl_Short__init_ = ($this, $value) => {
    jl_Short_$callClinit();
    jl_Number__init_($this);
    $this.$value4 = $value;
},
jl_Short__init_0 = var_0 => {
    let var_1 = new jl_Short();
    jl_Short__init_(var_1, var_0);
    return var_1;
},
jl_Short_doubleValue = $this => {
    return $this.$value4;
},
jl_Short_valueOf = $i => {
    jl_Short_$callClinit();
    if ($i >= (-128) && $i <= 127) {
        jl_Short_ensureShortCache();
        return jl_Short_shortCache.data[$i + 128 | 0];
    }
    return jl_Short__init_0($i);
},
jl_Short_ensureShortCache = () => {
    let $j;
    jl_Short_$callClinit();
    a: {
        if (jl_Short_shortCache === null) {
            jl_Short_shortCache = $rt_createArray(jl_Short, 256);
            $j = 0;
            while (true) {
                if ($j >= jl_Short_shortCache.data.length)
                    break a;
                jl_Short_shortCache.data[$j] = jl_Short__init_0(($j - 128 | 0) << 16 >> 16);
                $j = $j + 1 | 0;
            }
        }
    }
},
jl_Short__clinit_ = () => {
    jl_Short_TYPE = $rt_cls($rt_shortcls);
};
function jl_Byte() {
    jl_Number.call(this);
    this.$value1 = 0;
}
let jl_Byte_TYPE = null,
jl_Byte_byteCache = null,
jl_Byte_$callClinit = () => {
    jl_Byte_$callClinit = $rt_eraseClinit(jl_Byte);
    jl_Byte__clinit_();
},
jl_Byte__init_ = ($this, $value) => {
    jl_Byte_$callClinit();
    jl_Number__init_($this);
    $this.$value1 = $value;
},
jl_Byte__init_0 = var_0 => {
    let var_1 = new jl_Byte();
    jl_Byte__init_(var_1, var_0);
    return var_1;
},
jl_Byte_doubleValue = $this => {
    return $this.$value1;
},
jl_Byte_valueOf = $i => {
    jl_Byte_$callClinit();
    return jl_Byte_byteCache.data[$i + 128 | 0];
},
jl_Byte_ensureByteCache = () => {
    let $byteCache, $j, var$3;
    jl_Byte_$callClinit();
    $byteCache = $rt_createArray(jl_Byte, 256);
    $j = 0;
    while (true) {
        var$3 = $byteCache.data;
        if ($j >= var$3.length)
            break;
        var$3[$j] = jl_Byte__init_0(($j - 128 | 0) << 24 >> 24);
        $j = $j + 1 | 0;
    }
    return $byteCache;
},
jl_Byte__clinit_ = () => {
    jl_Byte_TYPE = $rt_cls($rt_bytecls);
    jl_Byte_byteCache = jl_Byte_ensureByteCache();
},
jl_Math = $rt_classWithoutFields(),
jl_Math_min = ($a, $b) => {
    if ($a < $b)
        $b = $a;
    return $b;
},
jl_Math_max = ($a, $b) => {
    if ($a > $b)
        $b = $a;
    return $b;
},
ju_Arrays = $rt_classWithoutFields(),
ju_Arrays_copyOf0 = ($array, $length) => {
    let var$3, $result, $sz, $i;
    var$3 = $array.data;
    $result = $rt_createCharArray($length);
    $sz = jl_Math_min($length, var$3.length);
    $i = 0;
    while ($i < $sz) {
        $result.data[$i] = var$3[$i];
        $i = $i + 1 | 0;
    }
    return $result;
},
ju_Arrays_copyOf = ($original, $newLength) => {
    let var$3, $result, $sz, $i;
    var$3 = $original.data;
    $result = jlr_Array_newInstance(jl_Class_getComponentType(jl_Object_getClass($original)), $newLength);
    $sz = jl_Math_min($newLength, var$3.length);
    $i = 0;
    while ($i < $sz) {
        $result.data[$i] = var$3[$i];
        $i = $i + 1 | 0;
    }
    return $result;
},
ju_Arrays_binarySearch0 = ($a, $key) => {
    return ju_Arrays_binarySearch($a, 0, $a.data.length, $key);
},
ju_Arrays_binarySearch = ($a, $fromIndex, $toIndex, $key) => {
    let $u, var$6, $i, $e, var$9;
    if ($fromIndex <= $toIndex) {
        $u = $toIndex - 1 | 0;
        while (true) {
            if ($fromIndex > $u)
                return ( -$fromIndex | 0) - 1 | 0;
            var$6 = $a.data;
            $i = ($fromIndex + $u | 0) / 2 | 0;
            $e = var$6[$i];
            var$9 = $rt_compare($e, $key);
            if (!var$9)
                break;
            if (var$9 > 0)
                $u = $i - 1 | 0;
            else
                $fromIndex = $i + 1 | 0;
        }
        return $i;
    }
    $rt_throw(jl_IllegalArgumentException__init_());
},
ju_ConcurrentModificationException = $rt_classWithoutFields(jl_RuntimeException),
ju_ConcurrentModificationException__init_ = $this => {
    jl_RuntimeException__init_($this);
},
ju_ConcurrentModificationException__init_0 = () => {
    let var_0 = new ju_ConcurrentModificationException();
    ju_ConcurrentModificationException__init_(var_0);
    return var_0;
};
function iitd_GltfDemo$start$lambda$_2_0() {
    let a = this; jl_Object.call(a);
    a.$_05 = null;
    a.$_12 = null;
    a.$_20 = null;
}
let iitd_GltfDemo$start$lambda$_2_0__init_ = (var$0, var$1, var$2, var$3) => {
    jl_Object__init_(var$0);
    var$0.$_05 = var$1;
    var$0.$_12 = var$2;
    var$0.$_20 = var$3;
},
iitd_GltfDemo$start$lambda$_2_0__init_0 = (var_0, var_1, var_2) => {
    let var_3 = new iitd_GltfDemo$start$lambda$_2_0();
    iitd_GltfDemo$start$lambda$_2_0__init_(var_3, var_0, var_1, var_2);
    return var_3;
},
iitd_GltfDemo$start$lambda$_2_0_onInvoke0 = (var$0, var$1) => {
    return iitd_GltfDemo$start$lambda$_2_0_onInvoke(var$0, otji_JSWrapper_unwrap(var$1));
},
iitd_GltfDemo$start$lambda$_2_0_onInvoke = (var$0, var$1) => {
    return iitd_GltfDemo_lambda$start$2(var$0.$_05, var$0.$_12, var$0.$_20, var$1);
},
iitd_GltfDemo$start$lambda$_2_0_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
};
function iitd_GltfDemo$start$lambda$_2_1() {
    jl_Object.call(this);
    this.$_07 = null;
}
let iitd_GltfDemo$start$lambda$_2_1__init_ = (var$0, var$1) => {
    jl_Object__init_(var$0);
    var$0.$_07 = var$1;
},
iitd_GltfDemo$start$lambda$_2_1__init_0 = var_0 => {
    let var_1 = new iitd_GltfDemo$start$lambda$_2_1();
    iitd_GltfDemo$start$lambda$_2_1__init_(var_1, var_0);
    return var_1;
},
iitd_GltfDemo$start$lambda$_2_1_onInvoke = (var$0, var$1) => {
    return iitd_GltfDemo_lambda$start$3(var$0.$_07, var$1);
},
iitd_GltfDemo$start$lambda$_2_1_onInvoke$exported$0 = (var$1, var$2) => {
    var$2 = otji_JSWrapper_jsToJava(var$2);
    return var$1.$onInvoke(var$2);
},
otgtr_OnAnimate = $rt_classWithoutFields(0);
function iitd_GltfDemo$start$lambda$_2_2() {
    let a = this; jl_Object.call(a);
    a.$_03 = null;
    a.$_11 = null;
    a.$_2 = null;
    a.$_3 = null;
    a.$_4 = null;
    a.$_5 = null;
    a.$_6 = null;
    a.$_7 = null;
}
let iitd_GltfDemo$start$lambda$_2_2__init_ = (var$0, var$1, var$2, var$3, var$4, var$5, var$6, var$7, var$8) => {
    jl_Object__init_(var$0);
    var$0.$_03 = var$1;
    var$0.$_11 = var$2;
    var$0.$_2 = var$3;
    var$0.$_3 = var$4;
    var$0.$_4 = var$5;
    var$0.$_5 = var$6;
    var$0.$_6 = var$7;
    var$0.$_7 = var$8;
},
iitd_GltfDemo$start$lambda$_2_2__init_0 = (var_0, var_1, var_2, var_3, var_4, var_5, var_6, var_7) => {
    let var_8 = new iitd_GltfDemo$start$lambda$_2_2();
    iitd_GltfDemo$start$lambda$_2_2__init_(var_8, var_0, var_1, var_2, var_3, var_4, var_5, var_6, var_7);
    return var_8;
},
iitd_GltfDemo$start$lambda$_2_2_animate = var$0 => {
    iitd_GltfDemo_lambda$start$4(var$0.$_03, var$0.$_11, var$0.$_2, var$0.$_3, var$0.$_4, var$0.$_5, var$0.$_6, var$0.$_7);
},
iitd_GltfDemo$start$lambda$_2_2_animate$exported$0 = var$1 => {
    var$1.$animate();
},
jl_StringIndexOutOfBoundsException = $rt_classWithoutFields(jl_IndexOutOfBoundsException),
jl_StringIndexOutOfBoundsException__init_ = $this => {
    jl_IndexOutOfBoundsException__init_($this);
},
jl_StringIndexOutOfBoundsException__init_0 = () => {
    let var_0 = new jl_StringIndexOutOfBoundsException();
    jl_StringIndexOutOfBoundsException__init_(var_0);
    return var_0;
},
jl_AbstractStringBuilder$Constants = $rt_classWithoutFields(),
jl_AbstractStringBuilder$Constants_doubleAnalysisResult = null,
jl_AbstractStringBuilder$Constants_floatAnalysisResult = null,
jl_AbstractStringBuilder$Constants_$callClinit = () => {
    jl_AbstractStringBuilder$Constants_$callClinit = $rt_eraseClinit(jl_AbstractStringBuilder$Constants);
    jl_AbstractStringBuilder$Constants__clinit_();
},
jl_AbstractStringBuilder$Constants__clinit_ = () => {
    jl_AbstractStringBuilder$Constants_doubleAnalysisResult = otcit_DoubleAnalyzer$Result__init_0();
    jl_AbstractStringBuilder$Constants_floatAnalysisResult = otcit_FloatAnalyzer$Result__init_0();
},
otcit_DoubleAnalyzer = $rt_classWithoutFields(),
otcit_DoubleAnalyzer_MAX_MANTISSA = 0n,
otcit_DoubleAnalyzer_resultForLog10 = null,
otcit_DoubleAnalyzer_mantissa10Table = null,
otcit_DoubleAnalyzer_exp10Table = null,
otcit_DoubleAnalyzer_$callClinit = () => {
    otcit_DoubleAnalyzer_$callClinit = $rt_eraseClinit(otcit_DoubleAnalyzer);
    otcit_DoubleAnalyzer__clinit_();
},
otcit_DoubleAnalyzer_analyze = ($d, $result) => {
    let $bits, $mantissa, $exponent, var$6, $decExponent, var$8, var$9, $binExponentCorrection, $mantissaShift, $decMantissa, var$13, var$14, var$15, $decMantissaHi, $decMantissaLow, $lowerPos, $upperPos, $posCmp;
    otcit_DoubleAnalyzer_$callClinit();
    $bits = jl_Double_doubleToLongBits($d);
    $result.$sign = Long_asIntN(64, $bits & (-9223372036854775808n)) !== 0n ? 1 : 0;
    $mantissa = Long_asIntN(64, $bits & 4503599627370495n);
    $exponent = Long_hi($bits) >> 20 & 2047;
    if ($mantissa === 0n && !$exponent) {
        $result.$mantissa = 0n;
        $result.$exponent = 0;
        return;
    }
    if (!$exponent) {
        var$6 = Long_asIntN(64, $mantissa << 1n);
        while (Long_asIntN(64, var$6 & 4503599627370496n) === 0n) {
            var$6 = Long_asIntN(64, var$6 << 1n);
            $exponent = $exponent + (-1) | 0;
        }
    } else
        var$6 = Long_asIntN(64, $mantissa | 4503599627370496n);
    $decExponent = ju_Arrays_binarySearch0(otcit_DoubleAnalyzer_exp10Table, $exponent << 16 >> 16);
    if ($decExponent < 0)
        $decExponent =  -$decExponent | 0;
    var$8 = otcit_DoubleAnalyzer_exp10Table.data;
    var$9 = $decExponent + 1 | 0;
    $binExponentCorrection = $exponent - var$8[var$9] | 0;
    $mantissaShift = 12 + $binExponentCorrection | 0;
    $decMantissa = otcit_DoubleAnalyzer_mulAndShiftRight(var$6, otcit_DoubleAnalyzer_mantissa10Table.data[var$9], $mantissaShift);
    if ($decMantissa <= otcit_DoubleAnalyzer_MAX_MANTISSA) {
        while (jl_Long_compareUnsigned($decMantissa, otcit_DoubleAnalyzer_MAX_MANTISSA) <= 0) {
            $decExponent = $decExponent + (-1) | 0;
            $decMantissa = Long_asIntN(64, Long_asIntN(64, $decMantissa * 10n) + 9n);
        }
        var$8 = otcit_DoubleAnalyzer_exp10Table.data;
        var$9 = $decExponent + 1 | 0;
        var$13 = $exponent - var$8[var$9] | 0;
        $mantissaShift = 12 + var$13 | 0;
        $decMantissa = otcit_DoubleAnalyzer_mulAndShiftRight(var$6, otcit_DoubleAnalyzer_mantissa10Table.data[var$9], $mantissaShift);
    }
    var$14 = Long_asIntN(64, var$6 << 1n);
    var$6 = Long_asIntN(64, var$14 + 1n);
    var$8 = otcit_DoubleAnalyzer_mantissa10Table.data;
    var$13 = $decExponent + 1 | 0;
    var$15 = var$8[var$13];
    var$9 = $mantissaShift - 1 | 0;
    $decMantissaHi = otcit_DoubleAnalyzer_mulAndShiftRight(var$6, var$15, var$9);
    $decMantissaLow = otcit_DoubleAnalyzer_mulAndShiftRight(Long_asIntN(64, var$14 - 1n), otcit_DoubleAnalyzer_mantissa10Table.data[var$13], var$9);
    $lowerPos = otcit_DoubleAnalyzer_findLowerDistance($decMantissa, $decMantissaLow);
    $upperPos = otcit_DoubleAnalyzer_findUpperDistance($decMantissa, $decMantissaHi);
    $posCmp = jl_Long_compareUnsigned($lowerPos, $upperPos);
    var$6 = $posCmp <= 0 ? ($posCmp >= 0 ? Long_asIntN(64, jl_Long_divideUnsigned(Long_asIntN(64, $decMantissa + Long_asIntN(64, $upperPos / 2n)), $upperPos) * $upperPos) : Long_asIntN(64, Long_asIntN(64, jl_Long_divideUnsigned($decMantissa, $upperPos) * $upperPos) + $upperPos)) : Long_asIntN(64, jl_Long_divideUnsigned($decMantissa, $lowerPos) * $lowerPos);
    if (jl_Long_compareUnsigned(var$6, 1000000000000000000n) >= 0)
        while (true) {
            $decExponent = $decExponent + 1 | 0;
            var$6 = jl_Long_divideUnsigned(var$6, 10n);
            if (jl_Long_compareUnsigned(var$6, 1000000000000000000n) < 0)
                break;
        }
    else if (jl_Long_compareUnsigned(var$6, 100000000000000000n) < 0) {
        $decExponent = $decExponent + (-1) | 0;
        var$6 = Long_asIntN(64, var$6 * 10n);
    }
    $result.$mantissa = var$6;
    $result.$exponent = $decExponent - 330 | 0;
},
otcit_DoubleAnalyzer_findLowerDistance = ($mantissa, $lower) => {
    let $pos, $pos_0, var$5, var$6;
    otcit_DoubleAnalyzer_$callClinit();
    $pos = 1n;
    while (true) {
        $pos_0 = Long_asIntN(64, $pos * 10n);
        var$5 = jl_Long_divideUnsigned($mantissa, $pos_0);
        var$6 = jl_Long_divideUnsigned($lower, $pos_0);
        if (jl_Long_compareUnsigned(var$5, var$6) <= 0)
            break;
        $pos = $pos_0;
    }
    return $pos;
},
otcit_DoubleAnalyzer_findUpperDistance = ($mantissa, $upper) => {
    let $pos, $pos_0, var$5, var$6;
    otcit_DoubleAnalyzer_$callClinit();
    $pos = 1n;
    while (true) {
        $pos_0 = Long_asIntN(64, $pos * 10n);
        var$5 = jl_Long_divideUnsigned($mantissa, $pos_0);
        var$6 = jl_Long_divideUnsigned($upper, $pos_0);
        if (jl_Long_compareUnsigned(var$5, var$6) >= 0)
            break;
        $pos = $pos_0;
    }
    return $pos;
},
otcit_DoubleAnalyzer_mulAndShiftRight = ($a, $b, $shift) => {
    let $a0, $a1, $b0, $b1, $p00, $p01, $p10, $p11, $mid, $hi, $lo;
    otcit_DoubleAnalyzer_$callClinit();
    $a0 = Long_asIntN(64, $a & 4294967295n);
    $a1 = Long_asIntN(64, Long_asUintN(64, $a) >> 32n);
    $b0 = Long_asIntN(64, $b & 4294967295n);
    $b1 = Long_asIntN(64, Long_asUintN(64, $b) >> 32n);
    $p00 = Long_asIntN(64, $a0 * $b0);
    $p01 = Long_asIntN(64, $a0 * $b1);
    $p10 = Long_asIntN(64, $a1 * $b0);
    $p11 = Long_asIntN(64, $a1 * $b1);
    $mid = Long_asIntN(64, Long_asIntN(64, Long_asIntN(64, Long_asUintN(64, $p00) >> 32n) + Long_asIntN(64, $p01 & 4294967295n)) + Long_asIntN(64, $p10 & 4294967295n));
    $hi = Long_asIntN(64, Long_asIntN(64, Long_asIntN(64, $p11 + Long_asIntN(64, Long_asUintN(64, $p01) >> 32n)) + Long_asIntN(64, Long_asUintN(64, $p10) >> 32n)) + Long_asIntN(64, Long_asUintN(64, $mid) >> 32n));
    if ($shift) {
        $lo = Long_asIntN(64, Long_asIntN(64, $mid << 32n) | Long_asIntN(64, $p00 & 4294967295n));
        return Long_asIntN(64, Long_shl($hi, $shift) | Long_shru($lo, 64 - $shift | 0));
    }
    return $hi;
},
otcit_DoubleAnalyzer__clinit_ = () => {
    otcit_DoubleAnalyzer_MAX_MANTISSA = jl_Long_divideUnsigned((-1n), 10n);
    otcit_DoubleAnalyzer_resultForLog10 = otcit_DoubleAnalyzer$Result__init_0();
    otcit_DoubleAnalyzer_mantissa10Table = $rt_createLongArrayFromData([(-9023189732560287392n), (-3369057127870728857n), (-6384594517038493409n), (-8797024428372705051n), (-3007192641170597111n), (-6095102927678388012n), (-8565431156884620733n), (-2636643406789662203n), (-5798663540173640086n), (-8328279646880822392n), (-2257200990783584857n), (-5495109607368778209n), (-8085436500636932890n), (-1868651956793361655n), (-5184270380176599647n), (-7836765118883190041n), (-1470777745987373096n), (-4865971011531808800n),
    (-7582125623967357363n), (-1063354554122040811n), (-4540032458039542972n), (-7321374781173544701n), (-646153205651940552n), (-4206271379263462765n), (-7054365918152680535n), (-218939024818557886n), (-3864500034596756632n), (-6780948842419315629n), (-9114107888677362827n), (-3514526177658049553n), (-6500969756868349965n), (-8890124620236590296n), (-3156152948152813503n), (-6214271173264161126n), (-8660765753353239224n), (-2789178761139451788n), (-5920691823653471754n), (-8425902273664687727n), (-2413397193637769393n),
    (-5620066569652125837n), (-8185402070463610993n), (-2028596868516046619n), (-5312226309554747619n), (-7939129862385708418n), (-1634561335591402499n), (-4996997883215032323n), (-7686947121313936181n), (-1231068949876566920n), (-4674203974643163860n), (-7428711994456441411n), (-817892746904575288n), (-4343663012265570553n), (-7164279224554366766n), (-394800315061255856n), (-4005189066790915008n), (-6893500068174642330n), (-9204148869281624187n), (-3658591746624867729n), (-6616222212041804507n), (-8982326584375353929n),
    (-3303676090774835316n), (-6332289687361778576n), (-8755180564631333184n), (-2940242459184402125n), (-6041542782089432023n), (-8522583040413455942n), (-2568086420435798537n), (-5743817951090549153n), (-8284403175614349646n), (-2186998636757228463n), (-5438947724147693094n), (-8040506994060064798n), (-1796764746270372707n), (-5126760611758208489n), (-7790757304148477115n), (-1397165242411832414n), (-4807081008671376254n), (-7535013621679011327n), (-987975350460687153n), (-4479729095110460046n), (-7273132090830278360n),
    (-568964901102714406n), (-4144520735624081848n), (-7004965403241175802n), (-139898200960150313n), (-3801267375510030573n), (-6730362715149934782n), (-9073638986861858149n), (-3449775934753242068n), (-6449169562544503978n), (-8848684464777513506n), (-3089848699418290639n), (-6161227774276542835n), (-8618331034163144591n), (-2721283210435300376n), (-5866375383090150624n), (-8382449121214030822n), (-2343872149716718346n), (-5564446534515285000n), (-8140906042354138323n), (-1957403223540890347n), (-5255271393574622601n),
    (-7893565929601608404n), (-1561659043136842477n), (-4938676049251384305n), (-7640289654143017767n), (-1156417002403097458n), (-4614482416664388289n), (-7380934748073420955n), (-741449152691742558n), (-4282508136895304370n), (-7115355324258153819n), (-316522074587315140n), (-3942566474411762436n), (-6843401994271320272n), (-9164070410158966541n), (-3594466212028615495n), (-6564921784364802720n), (-8941286242233752499n), (-3238011543348273028n), (-6279758049420528746n), (-8713155254278333320n), (-2873001962619602342n),
    (-5987750384837592197n), (-8479549122611984081n), (-2499232151953443560n), (-5688734536304665171n), (-8240336443785642460n), (-2116491865831296966n), (-5382542307406947896n), (-7995382660667468640n), (-1724565812842218855n), (-5069001465015685407n), (-7744549986754458649n), (-1323233534581402868n), (-4747935642407032618n), (-7487697328667536418n), (-912269281642327298n), (-4419164240055772162n), (-7224680206786528053n), (-491441886632713915n), (-4082502324048081455n), (-6955350673980375487n), (-60514634142869810n),
    (-3737760522056206171n), (-6679557232386875260n), (-9032994600651410532n), (-3384744916816525881n), (-6397144748195131028n), (-8807064613298015146n), (-3023256937051093263n), (-6107954364382784934n), (-8575712306248138270n), (-2653093245771290262n), (-5811823411358942533n), (-8338807543829064350n), (-2274045625900771990n), (-5508585315462527915n), (-8096217067111932656n), (-1885900863153361279n), (-5198069505264599346n), (-7847804418953589800n), (-1488440626100012711n), (-4880101315621920492n), (-7593429867239446717n),
    (-1081441343357383777n), (-4554501889427817345n), (-7332950326284164199n), (-664674077828931749n), (-4221088077005055722n), (-7066219276345954901n), (-237904397927796872n), (-3879672333084147821n), (-6793086681209228580n), (-9123818159709293187n), (-3530062611309138130n), (-6513398903789220827n), (-8900067937773286985n), (-3172062256211528206n), (-6226998619711132888n), (-8670947710510816634n), (-2805469892591575644n), (-5933724728815170839n), (-8436328597794046994n), (-2430079312244744221n), (-5633412264537705700n),
    (-8196078626372074883n), (-2045679357969588844n), (-5325892301117581398n), (-7950062655635975442n), (-1652053804791829737n), (-5010991858575374113n), (-7698142301602209614n), (-1248981238337804412n), (-4688533805412153853n), (-7440175859071633406n), (-836234930288882479n), (-4358336758973016307n), (-7176018221920323369n), (-413582710846786420n), (-4020214983419339459n), (-6905520801477381891n), (-9213765455923815836n), (-3673978285252374367n), (-6628531442943809817n), (-8992173969096958177n), (-3319431906329402113n),
    (-6344894339805432014n), (-8765264286586255934n), (-2956376414312278525n), (-6054449946191733143n), (-8532908771695296838n), (-2584607590486743971n), (-5757034887131305500n), (-8294976724446954723n), (-2203916314889396588n), (-5452481866653427593n), (-8051334308064652398n), (-1814088448677712867n), (-5140619573684080617n), (-7801844473689174817n), (-1414904713676948737n), (-4821272585683469313n), (-7546366883288685774n), (-1006140569036166268n), (-4494261269970843337n), (-7284757830718584993n), (-587566084924005019n),
    (-4159401682681114339n), (-7016870160886801794n), (-158945813193151901n), (-3816505465296431844n), (-6742553186979055799n), (-9083391364325154962n), (-3465379738694516970n), (-6461652605697523899n), (-8858670899299929442n), (-3105826994654156138n), (-6174010410465235234n), (-8628557143114098510n), (-2737644984756826647n), (-5879464802547371641n), (-8392920656779807636n), (-2360626606621961247n), (-5577850100039479321n), (-8151628894773493780n), (-1974559787411859078n), (-5268996644671397586n), (-7904546130479028392n),
    (-1579227364540714458n), (-4952730706374481889n), (-7651533379841495835n), (-1174406963520662366n), (-4628874385558440216n), (-7392448323188662496n), (-759870872876129024n), (-4297245513042813542n), (-7127145225176161157n), (-335385916056126881n), (-3957657547586811828n), (-6855474852811359786n), (-9173728696990998152n), (-3609919470959866074n), (-6577284391509803182n), (-8951176327949752869n), (-3253835680493873621n), (-6292417359137009220n), (-8723282702051517699n), (-2889205879056697349n), (-6000713517987268202n),
    (-8489919629131724885n), (-2515824962385028846n), (-5702008784649933400n), (-8250955842461857044n), (-2133482903713240300n), (-5396135137712502563n), (-8006256924911912374n), (-1741964635633328828n), (-5082920523248573386n), (-7755685233340769032n), (-1341049929119499481n), (-4762188758037509908n), (-7499099821171918250n), (-930513269649338230n), (-4433759430461380907n), (-7236356359111015049n), (-510123730351893109n), (-4097447799023424810n), (-6967307053960650171n), (-79644842111309304n), (-3753064688430957767n),
    (-6691800565486676537n), (-9042789267131251553n), (-3400416383184271515n), (-6409681921289327535n), (-8817094351773372351n), (-3039304518611664792n), (-6120792429631242157n), (-8585982758446904049n), (-2669525969289315508n), (-5824969590173362730n), (-8349324486880600507n), (-2290872734783229842n), (-5522047002568494197n), (-8106986416796705681n), (-1903131822648998119n), (-5211854272861108819n), (-7858832233030797378n), (-1506085128623544835n), (-4894216917640746191n), (-7604722348854507276n), (-1099509313941480672n),
    (-4568956265895094861n), (-7344513827457986212n), (-683175679707046970n), (-4235889358507547899n), (-7078060301547948643n), (-256850038250986858n), (-3894828845342699810n), (-6805211891016070171n), (-9133518327554766460n), (-3545582879861895366n), (-6525815118631426616n), (-8910000909647051616n), (-3187955011209551616n), (-6239712823709551616n), (-8681119073709551616n), (-2821744073709551616n), (-5946744073709551616n), (-8446744073709551616n), (-2446744073709551616n), (-5646744073709551616n), (-8206744073709551616n),
    (-2062744073709551616n), (-5339544073709551616n), (-7960984073709551616n), (-1669528073709551616n), (-5024971273709551616n), (-7709325833709551616n), (-1266874889709551616n), (-4702848726509551616n), (-7451627795949551616n), (-854558029293551616n), (-4372995238176751616n), (-7187745005283311616n), (-432345564227567616n), (-4035225266123964416n), (-6917529027641081856n), (-9223372036854775808n), (-3689348814741910324n), (-6640827866535438582n), (-9002011107970261189n), (-3335171328526686933n), (-6357485877563259869n),
    (-8775337516792518219n), (-2972493582642298180n), (-6067343680855748868n), (-8543223759426509417n), (-2601111570856684098n), (-5770238071427257602n), (-8305539271883716405n), (-2220816390788215277n), (-5466001927372482545n), (-8062150356639896359n), (-1831394126398103205n), (-5154464115860392887n), (-7812920107430224633n), (-1432625727662628443n), (-4835449396872013078n), (-7557708332239520786n), (-1024286887357502287n), (-4508778324627912153n), (-7296371474444240046n), (-606147914885053103n), (-4174267146649952806n),
    (-7028762532061872568n), (-177973607073265139n), (-3831727700400522434n), (-6754730975062328271n), (-9093133594791772940n), (-3480967307441105734n), (-6474122660694794911n), (-8868646943297746252n), (-3121788665050663033n), (-6186779746782440750n), (-8638772612167862923n), (-2753989735242849707n), (-5892540602936190089n), (-8403381297090862394n), (-2377363631119648861n), (-5591239719637629412n), (-8162340590452013853n), (-1991698500497491195n), (-5282707615139903279n), (-7915514906853832947n), (-1596777406740401745n),
    (-4966770740134231719n), (-7662765406849295699n), (-1192378206733142148n), (-4643251380128424042n), (-7403949918844649557n), (-778273425925708321n), (-4311967555482476980n), (-7138922859127891907n), (-354230130378896082n), (-3972732919045027189n), (-6867535149977932074n), (-9183376934724255983n), (-3625356651333078602n), (-6589634135808373205n), (-8961056123388608887n), (-3269643353196043250n), (-6305063497298744923n), (-8733399612580906262n), (-2905392935903719049n), (-6013663163464885563n), (-8500279345513818773n),
    (-2532400508596379068n), (-5715269221619013577n), (-8261564192037121185n), (-2150456263033662926n), (-5409713825168840664n), (-8017119874876982855n), (-1759345355577441598n), (-5096825099203863602n), (-7766808894105001205n), (-1358847786342270957n), (-4776427043815727089n), (-7510490449794491995n), (-948738275445456222n), (-4448339435098275301n), (-7248020362820530564n), (-528786136287117932n), (-4112377723771604669n), (-6979250993759194058n), (-98755145788979524n), (-3768352931373093942n), (-6704031159840385477n),
    (-9052573742614218705n), (-3416071543957018958n), (-6422206049907525490n), (-8827113654667930715n), (-3055335403242958174n), (-6133617137336276863n), (-8596242524610931813n), (-2685941595151759932n), (-5838102090863318269n), (-8359830487432564938n), (-2307682335666372931n), (-5535494683275008668n), (-8117744561361917258n), (-1920344853953336643n), (-5225624697904579637n), (-7869848573065574033n), (-1523711272679187483n), (-4908317832885260310n), (-7616003081050118571n), (-1117558485454458744n), (-4583395603105477319n),
    (-7356065297226292178n), (-701658031336336515n), (-4250675239810979535n), (-7089889006590693952n), (-275775966319379353n), (-3909969587797413806n), (-6817324484979841368n), (-9143208402725783417n), (-3561087000135522498n), (-6538218414850328322n), (-8919923546622172981n), (-3203831230369745799n), (-6252413799037706963n), (-8691279853972075893n), (-2838001322129590460n), (-5959749872445582691n), (-8457148712698376476n), (-2463391496091671392n), (-5660062011615247437n), (-8217398424034108273n), (-2079791034228842266n),
    (-5353181642124984136n), (-7971894128441897632n), (-1686984161281305242n), (-5038936143766954517n), (-7720497729755473937n), (-1284749923383027329n), (-4717148753448332187n), (-7463067817500576073n), (-872862063775190746n), (-4387638465762062920n), (-7199459587351560659n), (-451088895536766085n), (-4050219931171323192n), (-6929524759678968877n), (-19193171260619233n), (-3704703351750405709n), (-6653111496142234891n), (-9011838011655698236n), (-3350894374423386208n), (-6370064314280619289n), (-8785400266166405755n),
    (-2988593981640518238n), (-6080224000054324913n), (-8553528014785370254n), (-2617598379430861437n), (-5783427518286599473n), (-8316090829371189901n), (-2237698882768172872n), (-5479507920956448621n), (-8072955151507069220n), (-1848681798185579782n), (-5168294253290374149n), (-7823984217374209643n), (-1450328303573004458n), (-4849611457600313890n), (-7569037980822161435n), (-1042414325089727327n), (-4523280274813692185n), (-7307973034592864071n), (-624710411122851544n), (-4189117143640191558n), (-7040642529654063570n),
    (-196981603220770742n), (-3846934097318526917n), (-6766896092596731857n), (-9102865688819295809n), (-3496538657885142324n), (-6486579741050024183n), (-8878612607581929669n), (-3137733727905356501n), (-6199535797066195524n), (-8648977452394866743n), (-2770317479606055818n), (-5905602798426754978n), (-8413831053483314306n), (-2394083241347571919n), (-5604615407819967859n), (-8173041140997884610n), (-2008819381370884406n), (-5296404319838617848n), (-7926472270612804602n), (-1614309188754756393n), (-4980796165745715438n),
    (-7673985747338482674n), (-1210330751515841308n), (-4657613415954583370n), (-7415439547505577019n), (-796656831783192261n), (-4326674280168464132n), (-7150688238876681629n), (-373054737976959636n), (-3987792605123478032n), (-6879582898840692749n), (-9193015133814464522n), (-3640777769877412266n), (-6601971030643840136n), (-8970925639256982432n), (-3285434578585440922n), (-6317696477610263061n), (-8743505996830120772n), (-2921563150702462265n), (-6026599335303880135n), (-8510628282985014432n), (-2548958808550292121n),
    (-5728515861582144020n), (-8272161504007625539n), (-2167411962186469893n), (-5423278384491086237n), (-8027971522334779313n), (-1776707991509915931n), (-5110715207949843068n), (-7777920981101784778n), (-1376627125537124675n), (-4790650515171610063n), (-7521869226879198374n), (-966944318780986428n), (-4462904269766699466n), (-7259672230555269896n), (-547429124662700864n), (-4127292114472071014n), (-6991182506319567135n), (-117845565885576446n), (-3783625267450371480n), (-6716249028702207507n), (-9062348037703676329n),
    (-3431710416100151157n), (-6434717147622031249n), (-8837122532839535322n), (-3071349608317525546n), (-6146428501395930760n), (-8606491615858654931n), (-2702340141148116920n), (-5851220927660403859n), (-8370325556870233411n), (-2324474446766642487n), (-5548928372155224313n), (-8128491512466089774n), (-1937539975720012668n), (-5239380795317920458n), (-7880853450996246689n), (-1541319077368263733n), (-4922404076636521310n), (-7627272076051127371n), (-1135588877456072824n), (-4597819916706768583n), (-7367604748107325189n),
    (-720121152745989333n), (-4265445736938701790n), (-7101705404292871755n), (-294682202642863838n), (-3925094576856201394n), (-6829424476226871438n), (-9152888395723407474n), (-3576574988931720989n), (-6550608805887287114n), (-8929835859451740015n), (-3219690930897053053n), (-6265101559459552766n), (-8701430062309552536n), (-2854241655469553088n), (-5972742139117552794n), (-8467542526035952558n), (-2480021597431793123n), (-5673366092687344822n), (-8228041688891786181n), (-2096820258001126919n), (-5366805021142811859n),
    (-7982792831656159810n), (-1704422086424124727n), (-5052886483881210105n), (-7731658001846878407n), (-1302606358729274481n), (-4731433901725329908n), (-7474495936122174250n), (-891147053569747830n), (-4402266457597708587n), (-7211161980820077193n), (-469812725086392539n), (-4065198994811024355n), (-6941508010590729807n), (-38366372719436721n), (-3720041912917459700n), (-6665382345075878084n), (-9021654690802612790n), (-3366601061058449494n), (-6382629663588669919n), (-8795452545612846258n), (-3004677628754823043n),
    (-6093090917745768758n), (-8563821548938525330n), (-2634068034075909558n), (-5796603242002637969n), (-8326631408344020699n), (-2254563809124702148n), (-5492999862041672042n), (-8083748704375247957n), (-1865951482774665761n), (-5182110000961642932n), (-7835036815511224672n), (-1468012460592228864n)]);
    otcit_DoubleAnalyzer_exp10Table = $rt_createShortArrayFromData([(-70), (-66), (-63), (-60), (-56), (-53), (-50), (-46), (-43), (-40), (-36), (-33), (-30), (-26), (-23), (-20), (-16), (-13), (-10), (-6), (-3), 0, 4, 7, 10, 14, 17, 20, 23, 27, 30, 33, 37, 40, 43, 47, 50, 53, 57, 60, 63, 67, 70, 73, 77, 80, 83, 87, 90, 93, 97, 100, 103, 107, 110, 113, 116, 120, 123, 126, 130, 133, 136, 140, 143, 146, 150, 153, 156, 160, 163, 166, 170, 173, 176, 180, 183, 186, 190, 193, 196, 200, 203, 206, 210, 213, 216, 219,
    223, 226, 229, 233, 236, 239, 243, 246, 249, 253, 256, 259, 263, 266, 269, 273, 276, 279, 283, 286, 289, 293, 296, 299, 303, 306, 309, 312, 316, 319, 322, 326, 329, 332, 336, 339, 342, 346, 349, 352, 356, 359, 362, 366, 369, 372, 376, 379, 382, 386, 389, 392, 396, 399, 402, 406, 409, 412, 415, 419, 422, 425, 429, 432, 435, 439, 442, 445, 449, 452, 455, 459, 462, 465, 469, 472, 475, 479, 482, 485, 489, 492, 495, 499, 502, 505, 508, 512, 515, 518, 522, 525, 528, 532, 535, 538, 542, 545, 548, 552, 555, 558,
    562, 565, 568, 572, 575, 578, 582, 585, 588, 592, 595, 598, 601, 605, 608, 611, 615, 618, 621, 625, 628, 631, 635, 638, 641, 645, 648, 651, 655, 658, 661, 665, 668, 671, 675, 678, 681, 685, 688, 691, 695, 698, 701, 704, 708, 711, 714, 718, 721, 724, 728, 731, 734, 738, 741, 744, 748, 751, 754, 758, 761, 764, 768, 771, 774, 778, 781, 784, 788, 791, 794, 797, 801, 804, 807, 811, 814, 817, 821, 824, 827, 831, 834, 837, 841, 844, 847, 851, 854, 857, 861, 864, 867, 871, 874, 877, 881, 884, 887, 891, 894, 897,
    900, 904, 907, 910, 914, 917, 920, 924, 927, 930, 934, 937, 940, 944, 947, 950, 954, 957, 960, 964, 967, 970, 974, 977, 980, 984, 987, 990, 993, 997, 1000, 1003, 1007, 1010, 1013, 1017, 1020, 1023, 1027, 1030, 1033, 1037, 1040, 1043, 1047, 1050, 1053, 1057, 1060, 1063, 1067, 1070, 1073, 1077, 1080, 1083, 1086, 1090, 1093, 1096, 1100, 1103, 1106, 1110, 1113, 1116, 1120, 1123, 1126, 1130, 1133, 1136, 1140, 1143, 1146, 1150, 1153, 1156, 1160, 1163, 1166, 1170, 1173, 1176, 1180, 1183, 1186, 1189, 1193, 1196,
    1199, 1203, 1206, 1209, 1213, 1216, 1219, 1223, 1226, 1229, 1233, 1236, 1239, 1243, 1246, 1249, 1253, 1256, 1259, 1263, 1266, 1269, 1273, 1276, 1279, 1282, 1286, 1289, 1292, 1296, 1299, 1302, 1306, 1309, 1312, 1316, 1319, 1322, 1326, 1329, 1332, 1336, 1339, 1342, 1346, 1349, 1352, 1356, 1359, 1362, 1366, 1369, 1372, 1376, 1379, 1382, 1385, 1389, 1392, 1395, 1399, 1402, 1405, 1409, 1412, 1415, 1419, 1422, 1425, 1429, 1432, 1435, 1439, 1442, 1445, 1449, 1452, 1455, 1459, 1462, 1465, 1469, 1472, 1475, 1478,
    1482, 1485, 1488, 1492, 1495, 1498, 1502, 1505, 1508, 1512, 1515, 1518, 1522, 1525, 1528, 1532, 1535, 1538, 1542, 1545, 1548, 1552, 1555, 1558, 1562, 1565, 1568, 1572, 1575, 1578, 1581, 1585, 1588, 1591, 1595, 1598, 1601, 1605, 1608, 1611, 1615, 1618, 1621, 1625, 1628, 1631, 1635, 1638, 1641, 1645, 1648, 1651, 1655, 1658, 1661, 1665, 1668, 1671, 1674, 1678, 1681, 1684, 1688, 1691, 1694, 1698, 1701, 1704, 1708, 1711, 1714, 1718, 1721, 1724, 1728, 1731, 1734, 1738, 1741, 1744, 1748, 1751, 1754, 1758, 1761,
    1764, 1767, 1771, 1774, 1777, 1781, 1784, 1787, 1791, 1794, 1797, 1801, 1804, 1807, 1811, 1814, 1817, 1821, 1824, 1827, 1831, 1834, 1837, 1841, 1844, 1847, 1851, 1854, 1857, 1861, 1864, 1867, 1870, 1874, 1877, 1880, 1884, 1887, 1890, 1894, 1897, 1900, 1904, 1907, 1910, 1914, 1917, 1920, 1924, 1927, 1930, 1934, 1937, 1940, 1944, 1947, 1950, 1954, 1957, 1960, 1963, 1967, 1970, 1973, 1977, 1980, 1983, 1987, 1990, 1993, 1997, 2000, 2003, 2007, 2010, 2013, 2017, 2020, 2023, 2027, 2030, 2033, 2037, 2040, 2043,
    2047, 2050, 2053, 2057, 2060, 2063, 2066, 2070, 2073, 2076, 2080, 2083, 2086, 2090, 2093, 2096, 2100, 2103, 2106, 2110, 2113, 2116, 2120]);
};
function otcit_DoubleAnalyzer$Result() {
    let a = this; jl_Object.call(a);
    a.$mantissa = 0n;
    a.$exponent = 0;
    a.$sign = 0;
}
let otcit_DoubleAnalyzer$Result__init_ = $this => {
    jl_Object__init_($this);
},
otcit_DoubleAnalyzer$Result__init_0 = () => {
    let var_0 = new otcit_DoubleAnalyzer$Result();
    otcit_DoubleAnalyzer$Result__init_(var_0);
    return var_0;
},
jl_Long = $rt_classWithoutFields(jl_Number),
jl_Long_TYPE = null,
jl_Long_$callClinit = () => {
    jl_Long_$callClinit = $rt_eraseClinit(jl_Long);
    jl_Long__clinit_();
},
jl_Long_divideUnsigned = (var$1, var$2) => {
    return Long_asIntN(64, Long_asUintN(64, var$1) / Long_asUintN(64, var$2));
},
jl_Long_compareUnsigned = (var$1, var$2) => {
    return Long_ucompare(var$1, var$2);
},
jl_Long__clinit_ = () => {
    jl_Long_TYPE = $rt_cls($rt_longcls);
},
otcit_FloatAnalyzer$Result = $rt_classWithoutFields(),
otcit_FloatAnalyzer$Result__init_ = $this => {
    jl_Object__init_($this);
},
otcit_FloatAnalyzer$Result__init_0 = () => {
    let var_0 = new otcit_FloatAnalyzer$Result();
    otcit_FloatAnalyzer$Result__init_(var_0);
    return var_0;
};
$rt_packages([-1, "java", 0, "lang", -1, "org", 2, "treblereel", 3, "gwt", 4, "three4g", 2, "teavm", 6, "jso", 7, "impl", -1, "io", 9, "instanto", 10, "three4g", 11, "demo", -1, "elemental2", 13, "promise"
]);
$rt_metadata([jl_Object, "Object", 1, 0, [], 1, 0, 0, ["$getClass", $rt_wrapFunction0(jl_Object_getClass), "$toString", $rt_wrapFunction0(jl_Object_toString), "$identity$package", $rt_wrapFunction0(jl_Object_identity)],
ji_Serializable, 0, jl_Object, [], 1537, 0, 0, 0,
jl_Comparable, 0, jl_Object, [], 1537, 0, 0, 0,
jl_CharSequence, 0, jl_Object, [], 1537, 0, 0, 0,
jl_String, "String", 1, jl_Object, [ji_Serializable, jl_Comparable, jl_CharSequence], 17, 0, () => jl_String_$callClinit(), ["$_init_", $rt_wrapFunction0(jl_String__init_), "$_init_7", $rt_wrapFunction1(jl_String__init_0), "$_init_22", $rt_wrapFunction1(jl_String__init_1), "$_init_2", $rt_wrapFunction3(jl_String__init_2), "$charAt", $rt_wrapFunction1(jl_String_charAt), "$length", $rt_wrapFunction0(jl_String_length), "$isEmpty", $rt_wrapFunction0(jl_String_isEmpty), "$endsWith", $rt_wrapFunction1(jl_String_endsWith),
"$toString", $rt_wrapFunction0(jl_String_toString), "$equals", $rt_wrapFunction1(jl_String_equals)],
jlr_AnnotatedElement, 0, jl_Object, [], 1537, 0, 0, 0,
jlr_GenericDeclaration, 0, jl_Object, [jlr_AnnotatedElement], 1537, 0, 0, 0,
jlr_Type, 0, jl_Object, [], 1537, 0, 0, 0,
jl_Class, 0, jl_Object, [jlr_GenericDeclaration, jlr_Type], 17, 0, 0, ["$getClassInfo", $rt_wrapFunction0(jl_Class_getClassInfo), "$getName", $rt_wrapFunction0(jl_Class_getName), "$getComponentType", $rt_wrapFunction0(jl_Class_getComponentType)],
jl_Number, 0, jl_Object, [ji_Serializable], 1025, 0, 0, ["$_init_", $rt_wrapFunction0(jl_Number__init_)],
jl_Integer, 0, jl_Number, [jl_Comparable], 1, 0, () => jl_Integer_$callClinit(), ["$_init_1", $rt_wrapFunction1(jl_Integer__init_), "$doubleValue", $rt_wrapFunction0(jl_Integer_doubleValue)],
jl_AbstractStringBuilder, 0, jl_Object, [ji_Serializable, jl_CharSequence], 0, 0, 0, ["$_init_", $rt_wrapFunction0(jl_AbstractStringBuilder__init_), "$_init_1", $rt_wrapFunction1(jl_AbstractStringBuilder__init_0), "$append1", $rt_wrapFunction1(jl_AbstractStringBuilder_append0), "$insert2", $rt_wrapFunction2(jl_AbstractStringBuilder_insert), "$append2", $rt_wrapFunction1(jl_AbstractStringBuilder_append), "$append$package", $rt_wrapFunction2(jl_AbstractStringBuilder_append3), "$insert$package", $rt_wrapFunction3(jl_AbstractStringBuilder_insert3),
"$append3", $rt_wrapFunction1(jl_AbstractStringBuilder_append1), "$insert0", $rt_wrapFunction2(jl_AbstractStringBuilder_insert2), "$append4", $rt_wrapFunction1(jl_AbstractStringBuilder_append2), "$insert1", $rt_wrapFunction2(jl_AbstractStringBuilder_insert1), "$insert", $rt_wrapFunction2(jl_AbstractStringBuilder_insert0), "$ensureCapacity", $rt_wrapFunction1(jl_AbstractStringBuilder_ensureCapacity), "$toString", $rt_wrapFunction0(jl_AbstractStringBuilder_toString)],
jl_Appendable, 0, jl_Object, [], 1537, 0, 0, 0,
jl_StringBuilder, 0, jl_AbstractStringBuilder, [jl_Appendable], 1, 0, 0, ["$_init_", $rt_wrapFunction0(jl_StringBuilder__init_0), "$append", $rt_wrapFunction1(jl_StringBuilder_append), "$append5", $rt_wrapFunction1(jl_StringBuilder_append1), "$append6", $rt_wrapFunction1(jl_StringBuilder_append2), "$append0", $rt_wrapFunction1(jl_StringBuilder_append0), "$insert5", $rt_wrapFunction2(jl_StringBuilder_insert1), "$insert3", $rt_wrapFunction2(jl_StringBuilder_insert3), "$insert4", $rt_wrapFunction2(jl_StringBuilder_insert5),
"$insert6", $rt_wrapFunction2(jl_StringBuilder_insert4), "$toString", $rt_wrapFunction0(jl_StringBuilder_toString), "$ensureCapacity", $rt_wrapFunction1(jl_StringBuilder_ensureCapacity), "$insert", $rt_wrapFunction2(jl_StringBuilder_insert2), "$insert1", $rt_wrapFunction2(jl_StringBuilder_insert), "$insert0", $rt_wrapFunction2(jl_StringBuilder_insert0), "$insert2", $rt_wrapFunction2(jl_StringBuilder_insert6)],
jl_Throwable, 0, jl_Object, [], 1, 0, 0, ["$fillInStackTrace", $rt_wrapFunction0(jl_Throwable_fillInStackTrace), "$getMessage", $rt_wrapFunction0(jl_Throwable_getMessage), "$getCause", $rt_wrapFunction0(jl_Throwable_getCause)],
jl_Exception, 0, jl_Throwable, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(jl_Exception__init_0), "$_init_3", $rt_wrapFunction1(jl_Exception__init_)],
jl_RuntimeException, 0, jl_Exception, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(jl_RuntimeException__init_), "$_init_3", $rt_wrapFunction1(jl_RuntimeException__init_0)],
otrr_ReflectionInfo, 0, jl_Object, [], 1025, 0, 0, 0,
otrr_ClassInfo, 0, otrr_ReflectionInfo, [], 17, 0, 0, ["$newArrayInstance", $rt_wrapFunction1(otrr_ClassInfo_newArrayInstance)],
otr_StringInfo, 0, otrr_ReflectionInfo, [], 17, 0, 0, 0,
iitd_GltfDemo, 0, jl_Object, [], 17, 0, () => iitd_GltfDemo_$callClinit(), 0,
jl_ClassCastException, 0, jl_RuntimeException, [], 1, 0, 0, 0,
otp_Platform, 0, jl_Object, [], 17, 0, 0, 0,
otji_JS, 0, jl_Object, [], 17, 0, 0, 0,
otci_IntegerUtil, 0, jl_Object, [], 17, 0, 0, 0,
otj_JSObject, 0, jl_Object, [], 1537, 0, 0, 0,
ed_DomGlobal, 0, jl_Object, [otj_JSObject], 1, 0, () => ed_DomGlobal_$callClinit(), 0,
jl_Iterable, 0, jl_Object, [], 1537, 0, 0, 0,
ju_Collection, 0, jl_Object, [jl_Iterable], 1537, 0, 0, 0,
ju_SequencedCollection, 0, jl_Object, [ju_Collection], 1537, 0, 0, 0,
ju_List, 0, jl_Object, [ju_SequencedCollection], 1537, 0, 0, 0,
jl_Runnable, 0, jl_Object, [], 1537, 0, 0, 0,
iitd_GltfDemo$main$lambda$_1_0, 0, jl_Object, [jl_Runnable], 1, 0, 0, ["$_init_4", $rt_wrapFunction1(iitd_GltfDemo$main$lambda$_1_0__init_), "$run", $rt_wrapFunction0(iitd_GltfDemo$main$lambda$_1_0_run)],
juf_Consumer, 0, jl_Object, [], 1537, 0, 0, 0,
iitd_GltfDemo$main$lambda$_1_1, 0, jl_Object, [juf_Consumer], 1, 0, 0, ["$_init_4", $rt_wrapFunction1(iitd_GltfDemo$main$lambda$_1_1__init_), "$accept0", $rt_wrapFunction1(iitd_GltfDemo$main$lambda$_1_1_accept0), "$accept", $rt_wrapFunction1(iitd_GltfDemo$main$lambda$_1_1_accept)],
otgt_ThreeResources, 0, jl_Object, [], 17, 0, 0, 0,
ju_Comparator, 0, jl_Object, [], 1537, 0, 0, 0,
jl_String$_clinit_$lambda$_123_0, 0, jl_Object, [ju_Comparator], 1, 0, 0, ["$_init_", $rt_wrapFunction0(jl_String$_clinit_$lambda$_123_0__init_)],
jl_Character, 0, jl_Object, [jl_Comparable], 1, 0, () => jl_Character_$callClinit(), 0,
ju_Objects, 0, jl_Object, [], 17, 0, 0, 0,
ju_AbstractCollection, 0, jl_Object, [ju_Collection], 1025, 0, 0, ["$_init_", $rt_wrapFunction0(ju_AbstractCollection__init_), "$isEmpty", $rt_wrapFunction0(ju_AbstractCollection_isEmpty), "$toArray", $rt_wrapFunction1(ju_AbstractCollection_toArray)],
ju_AbstractList, 0, ju_AbstractCollection, [ju_List], 1025, 0, 0, ["$_init_", $rt_wrapFunction0(ju_AbstractList__init_), "$iterator", $rt_wrapFunction0(ju_AbstractList_iterator)],
ju_RandomAccess, 0, jl_Object, [], 1537, 0, 0, 0,
ju_TemplateCollections$AbstractImmutableList, 0, ju_AbstractList, [ju_RandomAccess], 1024, 0, 0, ["$_init_", $rt_wrapFunction0(ju_TemplateCollections$AbstractImmutableList__init_)],
ju_TemplateCollections$TwoElementsList, 0, ju_TemplateCollections$AbstractImmutableList, [ju_RandomAccess], 0, 0, 0, ["$_init_8", $rt_wrapFunction2(ju_TemplateCollections$TwoElementsList__init_), "$size", $rt_wrapFunction0(ju_TemplateCollections$TwoElementsList_size), "$get", $rt_wrapFunction1(ju_TemplateCollections$TwoElementsList_get)],
jl_IllegalArgumentException, 0, jl_RuntimeException, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(jl_IllegalArgumentException__init_0), "$_init_3", $rt_wrapFunction1(jl_IllegalArgumentException__init_1)],
jl_Cloneable, 0, jl_Object, [], 1537, 0, 0, 0,
ju_ArrayList, 0, ju_AbstractList, [jl_Cloneable, ji_Serializable, ju_RandomAccess], 1, 0, 0, ["$_init_", $rt_wrapFunction0(ju_ArrayList__init_0), "$_init_1", $rt_wrapFunction1(ju_ArrayList__init_), "$ensureCapacity", $rt_wrapFunction1(ju_ArrayList_ensureCapacity), "$get", $rt_wrapFunction1(ju_ArrayList_get), "$size", $rt_wrapFunction0(ju_ArrayList_size), "$add", $rt_wrapFunction1(ju_ArrayList_add)],
ep_IThenable$ThenOnFulfilledCallbackFn, 0, jl_Object, [otj_JSObject], 1537, 0, 0, 0,
otgt_ThreeResources$whenReady$lambda$_2_0, "ThreeResources$whenReady$lambda$_2_0", 5, jl_Object, [ep_IThenable$ThenOnFulfilledCallbackFn], 1, 0, 0, ["$_init_9", $rt_wrapFunction2(otgt_ThreeResources$whenReady$lambda$_2_0__init_), "$onInvoke", $rt_wrapFunction1(otgt_ThreeResources$whenReady$lambda$_2_0_onInvoke)]]);
$rt_metadata([otji_JSWrapper, "JSWrapper", 8, jl_Object, [], 17, 0, 0, ["$toString", $rt_wrapFunction0(otji_JSWrapper_toString)],
ep_IThenable, 0, jl_Object, [otj_JSObject], 1537, 0, 0, 0,
ep_Promise, 0, jl_Object, [ep_IThenable, otj_JSObject], 1, 0, 0, 0,
otgt_ThreeResources$whenReady$lambda$_2_1, "ThreeResources$whenReady$lambda$_2_1", 5, jl_Object, [ep_IThenable$ThenOnFulfilledCallbackFn], 1, 0, 0, ["$_init_10", $rt_wrapFunction1(otgt_ThreeResources$whenReady$lambda$_2_1__init_), "$onInvoke", $rt_wrapFunction1(otgt_ThreeResources$whenReady$lambda$_2_1_onInvoke)],
ep_IThenable$ThenOnRejectedCallbackFn, 0, jl_Object, [otj_JSObject], 1537, 0, 0, 0,
otgt_ThreeResources$whenReady$lambda$_2_2, "ThreeResources$whenReady$lambda$_2_2", 5, jl_Object, [ep_IThenable$ThenOnRejectedCallbackFn], 1, 0, 0, ["$_init_11", $rt_wrapFunction2(otgt_ThreeResources$whenReady$lambda$_2_2__init_), "$onInvoke", $rt_wrapFunction1(otgt_ThreeResources$whenReady$lambda$_2_2_onInvoke)],
otgt_ThreeResources$whenReady$lambda$_2_3, "ThreeResources$whenReady$lambda$_2_3", 5, jl_Object, [ep_IThenable$ThenOnFulfilledCallbackFn], 1, 0, 0, ["$_init_", $rt_wrapFunction0(otgt_ThreeResources$whenReady$lambda$_2_3__init_), "$onInvoke", $rt_wrapFunction1(otgt_ThreeResources$whenReady$lambda$_2_3_onInvoke)],
otgt_ThreeResources$load$lambda$_3_0, "ThreeResources$load$lambda$_3_0", 5, jl_Object, [ep_IThenable$ThenOnFulfilledCallbackFn], 1, 0, 0, ["$_init_", $rt_wrapFunction0(otgt_ThreeResources$load$lambda$_3_0__init_), "$onInvoke", $rt_wrapFunction1(otgt_ThreeResources$load$lambda$_3_0_onInvoke)],
ep_Promise$then$lambda$_13_0, "Promise$then$lambda$_13_0", 14, jl_Object, [ep_IThenable$ThenOnFulfilledCallbackFn], 1, 0, 0, ["$_init_15", $rt_wrapFunction1(ep_Promise$then$lambda$_13_0__init_), "$onInvoke", $rt_wrapFunction1(ep_Promise$then$lambda$_13_0_onInvoke)],
otji_JSFunctors, 0, jl_Object, [], 17, 0, 0, 0,
ep_Promise$then$lambda$_12_0, "Promise$then$lambda$_12_0", 14, jl_Object, [ep_IThenable$ThenOnFulfilledCallbackFn], 1, 0, 0, ["$_init_15", $rt_wrapFunction1(ep_Promise$then$lambda$_12_0__init_), "$onInvoke", $rt_wrapFunction1(ep_Promise$then$lambda$_12_0_onInvoke)],
ep_Promise$then$lambda$_12_1, "Promise$then$lambda$_12_1", 14, jl_Object, [ep_IThenable$ThenOnRejectedCallbackFn], 1, 0, 0, ["$_init_16", $rt_wrapFunction1(ep_Promise$then$lambda$_12_1__init_), "$onInvoke", $rt_wrapFunction1(ep_Promise$then$lambda$_12_1_onInvoke)],
jl_IndexOutOfBoundsException, 0, jl_RuntimeException, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(jl_IndexOutOfBoundsException__init_)],
jl_NullPointerException, 0, jl_RuntimeException, [], 1, 0, 0, ["$_init_3", $rt_wrapFunction1(jl_NullPointerException__init_), "$_init_", $rt_wrapFunction0(jl_NullPointerException__init_0)],
otji_JSMarshallable, 0, jl_Object, [], 1537, 0, 0, 0,
otjc_JSObjects, 0, jl_Object, [], 17, 0, 0, 0,
otji_JSWrapper$Helper, 0, jl_Object, [], 0, 0, () => otji_JSWrapper$Helper_$callClinit(), 0,
otjc_JSUndefined, 0, jl_Object, [otj_JSObject], 1, 0, 0, 0,
ep_Promise$$Raw$callback1_1, 0, jl_Object, [otj_JSObject], 1537, 0, 0, 0,
ep_Promise$$nativethen$lambda$_16_0, "Promise$$nativethen$lambda$_16_0", 14, jl_Object, [ep_Promise$$Raw$callback1_1], 1, 0, 0, ["$_init_16", $rt_wrapFunction1(ep_Promise$$nativethen$lambda$_16_0__init_), "$call", $rt_wrapFunction1(ep_Promise$$nativethen$lambda$_16_0_call)],
iic_NativeCallbacks, 0, jl_Object, [], 17, 0, () => iic_NativeCallbacks_$callClinit(), 0,
otji_JSBoxes, 0, jl_Object, [], 17, 0, 0, 0,
otjc_JSWeakRef, 0, jl_Object, [otj_JSObject], 1025, 0, 0, 0,
otji_JSWrapper$Helper$FinalizationRegistryConsumer, 0, jl_Object, [otj_JSObject], 1536, 0, 0, 0,
otji_JSWrapper$Helper$_clinit_$lambda$_3_0, "JSWrapper$Helper$<clinit>$lambda$_3_0", 8, jl_Object, [otji_JSWrapper$Helper$FinalizationRegistryConsumer], 1, 0, 0, ["$_init_", $rt_wrapFunction0(otji_JSWrapper$Helper$_clinit_$lambda$_3_0__init_), "$accept1", $rt_wrapFunction1(otji_JSWrapper$Helper$_clinit_$lambda$_3_0_accept)],
otji_JSWrapper$Helper$_clinit_$lambda$_3_1, "JSWrapper$Helper$<clinit>$lambda$_3_1", 8, jl_Object, [otji_JSWrapper$Helper$FinalizationRegistryConsumer], 1, 0, 0, ["$_init_", $rt_wrapFunction0(otji_JSWrapper$Helper$_clinit_$lambda$_3_1__init_), "$accept1", $rt_wrapFunction1(otji_JSWrapper$Helper$_clinit_$lambda$_3_1_accept)],
jl_Double, "Double", 1, jl_Number, [jl_Comparable], 1, 0, () => jl_Double_$callClinit(), ["$_init_17", $rt_wrapFunction1(jl_Double__init_), "$doubleValue", $rt_wrapFunction0(jl_Double_doubleValue), "$toString", $rt_wrapFunction0(jl_Double_toString0)],
jl_Boolean, "Boolean", 1, jl_Object, [ji_Serializable, jl_Comparable], 1, 0, () => jl_Boolean_$callClinit(), ["$_init_18", $rt_wrapFunction1(jl_Boolean__init_0), "$booleanValue", $rt_wrapFunction0(jl_Boolean_booleanValue), "$toString", $rt_wrapFunction0(jl_Boolean_toString0)],
otjc_JSNumber, 0, jl_Object, [otj_JSObject], 1025, 0, 0, 0,
otjc_JSBoolean, 0, jl_Object, [otj_JSObject], 1025, 0, 0, 0,
ju_Iterator, 0, jl_Object, [], 1537, 0, 0, 0,
ju_AbstractList$1, 0, jl_Object, [ju_Iterator], 0, 0, 0, ["$_init_13", $rt_wrapFunction1(ju_AbstractList$1__init_), "$hasNext", $rt_wrapFunction0(ju_AbstractList$1_hasNext), "$next", $rt_wrapFunction0(ju_AbstractList$1_next)],
jlr_Array, 0, jl_Object, [], 17, 0, 0, 0,
jb_Js, 0, jl_Object, [], 17, 0, 0, 0,
jb_JsPropertyMap, 0, jl_Object, [otj_JSObject], 1537, 0, 0, 0,
jb_JsForEachCallbackFn, 0, jl_Object, [otj_JSObject], 1537, 0, 0, 0,
otgt_ThreeResources$lambda$load$5$lambda$_7_0, "ThreeResources$lambda$load$5$lambda$_7_0", 5, jl_Object, [jb_JsForEachCallbackFn], 1, 0, 0, ["$_init_12", $rt_wrapFunction2(otgt_ThreeResources$lambda$load$5$lambda$_7_0__init_), "$onKey", $rt_wrapFunction1(otgt_ThreeResources$lambda$load$5$lambda$_7_0_onKey)],
jl_NegativeArraySizeException, 0, jl_RuntimeException, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(jl_NegativeArraySizeException__init_)],
iic_NativeHandle, 0, jl_Object, [], 1537, 0, 0, 0,
ed_EventTarget, 0, jl_Object, [otj_JSObject], 1537, 0, 0, 0,
ed_Node, 0, jl_Object, [ed_EventTarget, otj_JSObject], 1, 0, 0, 0,
ed_Element, 0, ed_Node, [otj_JSObject], 1, 0, () => ed_Element_$callClinit(), 0,
jl_Float, 0, jl_Number, [jl_Comparable], 1, 0, () => jl_Float_$callClinit(), ["$_init_19", $rt_wrapFunction1(jl_Float__init_), "$doubleValue", $rt_wrapFunction0(jl_Float_doubleValue)],
jl_Short, 0, jl_Number, [jl_Comparable], 1, 0, () => jl_Short_$callClinit(), ["$_init_20", $rt_wrapFunction1(jl_Short__init_), "$doubleValue", $rt_wrapFunction0(jl_Short_doubleValue)],
jl_Byte, 0, jl_Number, [jl_Comparable], 1, 0, () => jl_Byte_$callClinit(), ["$_init_21", $rt_wrapFunction1(jl_Byte__init_), "$doubleValue", $rt_wrapFunction0(jl_Byte_doubleValue)],
jl_Math, 0, jl_Object, [], 17, 0, 0, 0,
ju_Arrays, 0, jl_Object, [], 1, 0, 0, 0,
ju_ConcurrentModificationException, 0, jl_RuntimeException, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(ju_ConcurrentModificationException__init_)],
iitd_GltfDemo$start$lambda$_2_0, "GltfDemo$start$lambda$_2_0", 12, jl_Object, [ep_IThenable$ThenOnFulfilledCallbackFn], 1, 0, 0, ["$_init_5", $rt_wrapFunction3(iitd_GltfDemo$start$lambda$_2_0__init_), "$onInvoke", $rt_wrapFunction1(iitd_GltfDemo$start$lambda$_2_0_onInvoke0), "$onInvoke0", $rt_wrapFunction1(iitd_GltfDemo$start$lambda$_2_0_onInvoke)],
iitd_GltfDemo$start$lambda$_2_1, "GltfDemo$start$lambda$_2_1", 12, jl_Object, [ep_IThenable$ThenOnRejectedCallbackFn], 1, 0, 0, ["$_init_4", $rt_wrapFunction1(iitd_GltfDemo$start$lambda$_2_1__init_), "$onInvoke", $rt_wrapFunction1(iitd_GltfDemo$start$lambda$_2_1_onInvoke)]]);
$rt_metadata([otgtr_OnAnimate, 0, jl_Object, [otj_JSObject], 1537, 0, 0, 0,
iitd_GltfDemo$start$lambda$_2_2, "GltfDemo$start$lambda$_2_2", 12, jl_Object, [otgtr_OnAnimate], 1, 0, 0, ["$_init_6", function(var_1, var_2, var_3, var_4, var_5, var_6, var_7, var_8) { iitd_GltfDemo$start$lambda$_2_2__init_(this, var_1, var_2, var_3, var_4, var_5, var_6, var_7, var_8); }, "$animate", $rt_wrapFunction0(iitd_GltfDemo$start$lambda$_2_2_animate)],
jl_StringIndexOutOfBoundsException, 0, jl_IndexOutOfBoundsException, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(jl_StringIndexOutOfBoundsException__init_)],
jl_AbstractStringBuilder$Constants, 0, jl_Object, [], 0, 0, () => jl_AbstractStringBuilder$Constants_$callClinit(), 0,
otcit_DoubleAnalyzer, 0, jl_Object, [], 17, 0, () => otcit_DoubleAnalyzer_$callClinit(), 0,
otcit_DoubleAnalyzer$Result, 0, jl_Object, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(otcit_DoubleAnalyzer$Result__init_)],
jl_Long, 0, jl_Number, [jl_Comparable], 1, 0, () => jl_Long_$callClinit(), 0,
otcit_FloatAnalyzer$Result, 0, jl_Object, [], 1, 0, 0, ["$_init_", $rt_wrapFunction0(otcit_FloatAnalyzer$Result__init_)]]);
let $rt_charArrayCls = $rt_arraycls($rt_charcls),
$rt_shortArrayCls = $rt_arraycls($rt_shortcls),
$rt_longArrayCls = $rt_arraycls($rt_longcls),
$rt_doubleArrayCls = $rt_arraycls($rt_doublecls);
$rt_stringPool(["null", "[L", "examples/jsm/controls/OrbitControls.js", "examples/jsm/loaders/GLTFLoader.js", "../webjars/three/0.187.0/", "THREE", "REVISION", "Could not load models/cube.glb: ", "data-state", "error", "unknown generator", " clip", " clips", " · ", " · three.js ", "ready", "0", "/", "three.js is already loaded from ", "build/three.module.js", "A directory, the addons and both callbacks are required", "{\"imports\":{\"three\":\"", "build/three.module.js\",\"three/addons/\":\"", "examples/jsm/\"}}",
"Could not load three.js from ", ": ", "", "object", "function", "string", "number", "undefined", "elemental2.promise.IThenable.ThenOnRejectedCallbackFn[Object]IThenable<V>", "true", "false", "boolean"]);
jl_String.prototype.toString = function() {
    return $rt_ustr(this);
};
jl_String.prototype.valueOf = jl_String.prototype.toString;
jl_Object.prototype.toString = function() {
    return $rt_ustr(jl_Object_toString(this));
};
jl_Object.prototype.__teavm_class__ = function() {
    return $dbg_class(this);
};
let $rt_export_main = $rt_mainStarter(iitd_GltfDemo_main);
$rt_export_main.javaException = $rt_javaException;
let $rt_jso_marker = Symbol('jsoClass');
(() => {
    let c;
    c = otgt_ThreeResources$whenReady$lambda$_2_0.prototype;
    c.onInvoke = $rt_exportInstanceMethod(otgt_ThreeResources$whenReady$lambda$_2_0_onInvoke$exported$0);
    c = otgt_ThreeResources$whenReady$lambda$_2_1.prototype;
    c.onInvoke = $rt_exportInstanceMethod(otgt_ThreeResources$whenReady$lambda$_2_1_onInvoke$exported$0);
    c = otgt_ThreeResources$whenReady$lambda$_2_2.prototype;
    c.onInvoke = $rt_exportInstanceMethod(otgt_ThreeResources$whenReady$lambda$_2_2_onInvoke$exported$0);
    c = otgt_ThreeResources$whenReady$lambda$_2_3.prototype;
    c.onInvoke = $rt_exportInstanceMethod(otgt_ThreeResources$whenReady$lambda$_2_3_onInvoke$exported$0);
    c = otgt_ThreeResources$load$lambda$_3_0.prototype;
    c.onInvoke = $rt_exportInstanceMethod(otgt_ThreeResources$load$lambda$_3_0_onInvoke$exported$0);
    c = ep_Promise$then$lambda$_13_0.prototype;
    c.onInvoke = $rt_exportInstanceMethod(ep_Promise$then$lambda$_13_0_onInvoke$exported$0);
    c = ep_Promise$then$lambda$_12_0.prototype;
    c.onInvoke = $rt_exportInstanceMethod(ep_Promise$then$lambda$_12_0_onInvoke$exported$0);
    c = ep_Promise$then$lambda$_12_1.prototype;
    c.onInvoke = $rt_exportInstanceMethod(ep_Promise$then$lambda$_12_1_onInvoke$exported$0);
    c = ep_Promise$$nativethen$lambda$_16_0.prototype;
    c.call = $rt_exportInstanceMethod(ep_Promise$$nativethen$lambda$_16_0_call$exported$0);
    c = otji_JSWrapper$Helper$_clinit_$lambda$_3_0.prototype;
    c.accept = $rt_exportInstanceMethod(otji_JSWrapper$Helper$_clinit_$lambda$_3_0_accept$exported$0);
    c = otji_JSWrapper$Helper$_clinit_$lambda$_3_1.prototype;
    c.accept = $rt_exportInstanceMethod(otji_JSWrapper$Helper$_clinit_$lambda$_3_1_accept$exported$0);
    c = otgt_ThreeResources$lambda$load$5$lambda$_7_0.prototype;
    c.onKey = $rt_exportInstanceMethod(otgt_ThreeResources$lambda$load$5$lambda$_7_0_onKey$exported$0);
    c = iitd_GltfDemo$start$lambda$_2_0.prototype;
    c.onInvoke = $rt_exportInstanceMethod(iitd_GltfDemo$start$lambda$_2_0_onInvoke$exported$0);
    c = iitd_GltfDemo$start$lambda$_2_1.prototype;
    c.onInvoke = $rt_exportInstanceMethod(iitd_GltfDemo$start$lambda$_2_1_onInvoke$exported$0);
    c = iitd_GltfDemo$start$lambda$_2_2.prototype;
    c.animate = $rt_exportInstanceMethod(iitd_GltfDemo$start$lambda$_2_2_animate$exported$0);
})();
$rt_exports.main = $rt_export_main;
}));
