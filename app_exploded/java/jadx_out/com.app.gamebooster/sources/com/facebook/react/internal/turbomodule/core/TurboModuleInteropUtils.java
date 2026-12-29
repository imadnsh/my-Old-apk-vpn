package com.facebook.react.internal.turbomodule.core;

import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import com.safedk.android.analytics.brandsafety.C5626m;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import org.apache.commons.p027io.FilenameUtils;
import org.apache.commons.p027io.IOUtils;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.E12;
import p000.GD0;
import p000.InterfaceC7539kV;

@Metadata(m32049d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001:\u0002\u001e\u001fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0007\u001a\u00020\bH\u0007J\u001b\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u0007\u001a\u00020\bH\u0002¢\u0006\u0002\u0010\fJ;\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\n2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002¢\u0006\u0002\u0010\u0014J$\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\n\u0010\u0016\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002J$\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002J\u0014\u0010\u0018\u001a\u00020\u000e2\n\u0010\u0019\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002J/\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\nH\u0002¢\u0006\u0002\u0010\u001cJ;\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\u0010\u0010\u0011\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00120\n2\n\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u0012H\u0002¢\u0006\u0002\u0010\u0014¨\u0006 "}, m32050d2 = {"Lcom/facebook/react/internal/turbomodule/core/TurboModuleInteropUtils;", "", "<init>", "()V", "getMethodDescriptorsFromModule", "", "Lcom/facebook/react/internal/turbomodule/core/TurboModuleInteropUtils$MethodDescriptor;", "module", "Lcom/facebook/react/bridge/NativeModule;", "getMethodsFromModule", "", "Ljava/lang/reflect/Method;", "(Lcom/facebook/react/bridge/NativeModule;)[Ljava/lang/reflect/Method;", "createJniSignature", "", "moduleName", "methodName", "paramClasses", "Ljava/lang/Class;", "returnClass", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/String;", "convertParamClassToJniType", "paramClass", "convertReturnClassToJniType", "convertClassToJniType", C5626m.f40450T, "getJsArgCount", "", "(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/Class;)I", "createJSIReturnKind", "MethodDescriptor", "ParsingException", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TurboModuleInteropUtils {
    public static final TurboModuleInteropUtils INSTANCE = new TurboModuleInteropUtils();

    @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tR\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m32050d2 = {"Lcom/facebook/react/internal/turbomodule/core/TurboModuleInteropUtils$MethodDescriptor;", "", "methodName", "", "jniSignature", "jsiReturnKind", "jsArgCount", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class MethodDescriptor {

        @InterfaceC7539kV
        public final String jniSignature;

        @InterfaceC7539kV
        public final int jsArgCount;

        @InterfaceC7539kV
        public final String jsiReturnKind;

        @InterfaceC7539kV
        public final String methodName;

        public MethodDescriptor(String str, String str2, String str3, int i) {
            AbstractC10379bz0.m10865q(str, "methodName");
            AbstractC10379bz0.m10865q(str2, "jniSignature");
            AbstractC10379bz0.m10865q(str3, "jsiReturnKind");
            this.methodName = str;
            this.jniSignature = str2;
            this.jsiReturnKind = str3;
            this.jsArgCount = i;
        }
    }

    private TurboModuleInteropUtils() {
    }

    private final String convertClassToJniType(Class<?> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return AbstractC8323vk.m35203n("L", E12.m1731r0(canonicalName, FilenameUtils.EXTENSION_SEPARATOR, IOUtils.DIR_SEPARATOR_UNIX), ";");
        }
        throw new IllegalArgumentException("Class must have a canonical name");
    }

    private final String convertParamClassToJniType(String moduleName, String methodName, Class<?> paramClass) {
        if (AbstractC10379bz0.m10859k(paramClass, Boolean.TYPE)) {
            return "Z";
        }
        if (AbstractC10379bz0.m10859k(paramClass, Integer.TYPE)) {
            return "I";
        }
        if (AbstractC10379bz0.m10859k(paramClass, Double.TYPE)) {
            return "D";
        }
        if (AbstractC10379bz0.m10859k(paramClass, Float.TYPE)) {
            return "F";
        }
        if (AbstractC10379bz0.m10859k(paramClass, Boolean.class) || AbstractC10379bz0.m10859k(paramClass, Integer.class) || AbstractC10379bz0.m10859k(paramClass, Double.class) || AbstractC10379bz0.m10859k(paramClass, Float.class) || AbstractC10379bz0.m10859k(paramClass, String.class) || AbstractC10379bz0.m10859k(paramClass, Callback.class) || AbstractC10379bz0.m10859k(paramClass, Promise.class) || AbstractC10379bz0.m10859k(paramClass, ReadableMap.class) || AbstractC10379bz0.m10859k(paramClass, ReadableArray.class) || AbstractC10379bz0.m10859k(paramClass, Dynamic.class)) {
            return convertClassToJniType(paramClass);
        }
        throw new ParsingException(moduleName, methodName, AbstractC8323vk.m35202m("Unable to parse JNI signature. Detected unsupported parameter class: ", paramClass.getCanonicalName()));
    }

    private final String convertReturnClassToJniType(String moduleName, String methodName, Class<?> returnClass) {
        if (AbstractC10379bz0.m10859k(returnClass, Boolean.TYPE)) {
            return "Z";
        }
        if (AbstractC10379bz0.m10859k(returnClass, Integer.TYPE)) {
            return "I";
        }
        if (AbstractC10379bz0.m10859k(returnClass, Double.TYPE)) {
            return "D";
        }
        if (AbstractC10379bz0.m10859k(returnClass, Float.TYPE)) {
            return "F";
        }
        if (AbstractC10379bz0.m10859k(returnClass, Void.TYPE)) {
            return "V";
        }
        if (AbstractC10379bz0.m10859k(returnClass, Boolean.class) || AbstractC10379bz0.m10859k(returnClass, Integer.class) || AbstractC10379bz0.m10859k(returnClass, Double.class) || AbstractC10379bz0.m10859k(returnClass, Float.class) || AbstractC10379bz0.m10859k(returnClass, String.class) || AbstractC10379bz0.m10859k(returnClass, WritableMap.class) || AbstractC10379bz0.m10859k(returnClass, WritableArray.class) || AbstractC10379bz0.m10859k(returnClass, Map.class)) {
            return convertClassToJniType(returnClass);
        }
        throw new ParsingException(moduleName, methodName, AbstractC8323vk.m35202m("Unable to parse JNI signature. Detected unsupported return class: ", returnClass.getCanonicalName()));
    }

    private final String createJSIReturnKind(String moduleName, String methodName, Class<?>[] paramClasses, Class<?> returnClass) {
        for (int i = 0; i < paramClasses.length; i++) {
            if (AbstractC10379bz0.m10859k(paramClasses[i], Promise.class)) {
                if (i == paramClasses.length - 1) {
                    return "PromiseKind";
                }
                throw new ParsingException(moduleName, methodName, "Unable to parse JSI return kind. Promises must be used as last parameter only.");
            }
        }
        if (AbstractC10379bz0.m10859k(returnClass, Boolean.TYPE) || AbstractC10379bz0.m10859k(returnClass, Boolean.class)) {
            return "BooleanKind";
        }
        if (AbstractC10379bz0.m10859k(returnClass, Double.TYPE) || AbstractC10379bz0.m10859k(returnClass, Double.class) || AbstractC10379bz0.m10859k(returnClass, Float.TYPE) || AbstractC10379bz0.m10859k(returnClass, Float.class) || AbstractC10379bz0.m10859k(returnClass, Integer.TYPE) || AbstractC10379bz0.m10859k(returnClass, Integer.class)) {
            return "NumberKind";
        }
        if (AbstractC10379bz0.m10859k(returnClass, String.class)) {
            return "StringKind";
        }
        if (AbstractC10379bz0.m10859k(returnClass, Void.TYPE)) {
            return "VoidKind";
        }
        if (AbstractC10379bz0.m10859k(returnClass, WritableMap.class) || AbstractC10379bz0.m10859k(returnClass, Map.class)) {
            return "ObjectKind";
        }
        if (AbstractC10379bz0.m10859k(returnClass, WritableArray.class)) {
            return "ArrayKind";
        }
        throw new ParsingException(moduleName, methodName, AbstractC8323vk.m35202m("Unable to parse JSI return kind. Detected unsupported return class: ", returnClass.getCanonicalName()));
    }

    private final String createJniSignature(String moduleName, String methodName, Class<?>[] paramClasses, Class<?> returnClass) {
        StringBuilder sb = new StringBuilder("(");
        for (Class<?> cls : paramClasses) {
            sb.append(convertParamClassToJniType(moduleName, methodName, cls));
        }
        sb.append(")");
        sb.append(convertReturnClassToJniType(moduleName, methodName, returnClass));
        String sb2 = sb.toString();
        AbstractC10379bz0.m10864p(sb2, "toString(...)");
        return sb2;
    }

    private final int getJsArgCount(String moduleName, String methodName, Class<?>[] paramClasses) {
        for (int i = 0; i < paramClasses.length; i++) {
            if (AbstractC10379bz0.m10859k(paramClasses[i], Promise.class)) {
                if (i == paramClasses.length - 1) {
                    return paramClasses.length - 1;
                }
                throw new ParsingException(moduleName, methodName, "Unable to parse JavaScript arg count. Promises must be used as last parameter only.");
            }
        }
        return paramClasses.length;
    }

    public static final List<MethodDescriptor> getMethodDescriptorsFromModule(NativeModule module) {
        AbstractC10379bz0.m10865q(module, "module");
        Method[] methodsFromModule = INSTANCE.getMethodsFromModule(module);
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        for (Method method : methodsFromModule) {
            ReactMethod reactMethod = (ReactMethod) method.getAnnotation(ReactMethod.class);
            String name = module.getName();
            AbstractC10379bz0.m10864p(name, "getName(...)");
            String name2 = method.getName();
            if (reactMethod != null || "getConstants".equals(name2)) {
                if (hashSet.contains(name2)) {
                    throw new ParsingException(name, AbstractC8323vk.m35202m("Module exports two methods to JavaScript with the same name: \"", name2));
                }
                AbstractC10379bz0.m10862n(name2);
                hashSet.add(name2);
                Class<?>[] parameterTypes = method.getParameterTypes();
                Class<?> returnType = method.getReturnType();
                if ("getConstants".equals(name2)) {
                    if (!AbstractC10379bz0.m10859k(returnType, Map.class)) {
                        throw new ParsingException(name, "getConstants must return a Map");
                    }
                } else if (reactMethod != null) {
                    boolean isBlockingSynchronousMethod = reactMethod.isBlockingSynchronousMethod();
                    Class cls = Void.TYPE;
                    if ((isBlockingSynchronousMethod && AbstractC10379bz0.m10859k(returnType, cls)) || (!reactMethod.isBlockingSynchronousMethod() && !AbstractC10379bz0.m10859k(returnType, cls))) {
                        throw new ParsingException(name, "TurboModule system assumes returnType == void iff the method is synchronous.");
                    }
                }
                TurboModuleInteropUtils turboModuleInteropUtils = INSTANCE;
                AbstractC10379bz0.m10862n(parameterTypes);
                AbstractC10379bz0.m10862n(returnType);
                arrayList.add(new MethodDescriptor(name2, turboModuleInteropUtils.createJniSignature(name, name2, parameterTypes, returnType), turboModuleInteropUtils.createJSIReturnKind(name, name2, parameterTypes, returnType), turboModuleInteropUtils.getJsArgCount(name, name2, parameterTypes)));
            }
        }
        return arrayList;
    }

    private final Method[] getMethodsFromModule(NativeModule module) {
        Class<?> cls = module.getClass();
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass == null) {
            superclass = null;
        }
        if (superclass != null && TurboModule.class.isAssignableFrom(superclass)) {
            cls = superclass;
        }
        Method[] declaredMethods = cls.getDeclaredMethods();
        AbstractC10379bz0.m10864p(declaredMethods, "getDeclaredMethods(...)");
        return declaredMethods;
    }

    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/facebook/react/internal/turbomodule/core/TurboModuleInteropUtils$ParsingException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "moduleName", "", "message", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "methodName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class ParsingException extends RuntimeException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ParsingException(String str, String str2) {
            super(GD0.m2530l(str, ". Details: ", new StringBuilder("Unable to parse @ReactMethod annotations from native module: "), str2));
            AbstractC10379bz0.m10865q(str, "moduleName");
            AbstractC10379bz0.m10865q(str2, "message");
        }

        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public ParsingException(java.lang.String r4, java.lang.String r5, java.lang.String r6) {
            /*
                r3 = this;
                java.lang.String r0 = "moduleName"
                p000.AbstractC10379bz0.m10865q(r4, r0)
                java.lang.String r0 = "methodName"
                p000.AbstractC10379bz0.m10865q(r5, r0)
                java.lang.String r0 = "message"
                p000.AbstractC10379bz0.m10865q(r6, r0)
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Unable to parse @ReactMethod annotation from native module method: "
                r0.<init>(r1)
                java.lang.String r1 = "."
                java.lang.String r2 = "(). Details: "
                p000.AbstractC8323vk.m35210u(r0, r4, r1, r5, r2)
                r0.append(r6)
                java.lang.String r4 = r0.toString()
                r3.<init>(r4)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facebook.react.internal.turbomodule.core.TurboModuleInteropUtils.ParsingException.<init>(java.lang.String, java.lang.String, java.lang.String):void");
        }
    }
}
