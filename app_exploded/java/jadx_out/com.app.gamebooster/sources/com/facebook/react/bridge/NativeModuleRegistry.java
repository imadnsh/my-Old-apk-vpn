package com.facebook.react.bridge;

import android.os.Trace;
import com.facebook.react.uimanager.UIManagerModule;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC13263th0;
import p000.InterfaceC13840xA1;
import p000.Uv2;
import p000.XO0;
import p000.YM0;

@Metadata(m32049d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010$\n\u0002\b\n\u0018\u0000 /2\u00020\u0001:\u0001/B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0011¢\u0006\u0004\b\u0017\u0010\u0015J%\u0010\u001d\u001a\u00020\u001c\"\b\b\u0000\u0010\u0019*\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\u001f\u001a\u00028\u0000\"\b\b\u0000\u0010\u0019*\u00020\u00182\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\u001d\u001a\u00020\u001c2\u0006\u0010!\u001a\u00020\u0005¢\u0006\u0004\b\u001d\u0010\"J\u0015\u0010\u001f\u001a\u00020\u00182\u0006\u0010!\u001a\u00020\u0005¢\u0006\u0004\b\u001f\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010$R \u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010%R \u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060&8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u001a\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00060\f8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b*\u0010+R\u0017\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00180\f8F¢\u0006\u0006\u001a\u0004\b-\u0010+¨\u00060"}, m32050d2 = {"Lcom/facebook/react/bridge/NativeModuleRegistry;", "", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactApplicationContext", "", "", "Lcom/facebook/react/bridge/ModuleHolder;", "modules", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/Map;)V", "Lcom/facebook/react/bridge/JSInstance;", "jsInstance", "", "Lcom/facebook/react/bridge/JavaModuleWrapper;", "getJavaModules", "(Lcom/facebook/react/bridge/JSInstance;)Ljava/util/List;", "newRegister", "LTi2;", "registerModules", "(Lcom/facebook/react/bridge/NativeModuleRegistry;)V", "notifyJSInstanceDestroy", "()V", "notifyJSInstanceInitialized", "onBatchComplete", "Lcom/facebook/react/bridge/NativeModule;", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Ljava/lang/Class;", "moduleInterface", "", "hasModule", "(Ljava/lang/Class;)Z", "getModule", "(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;", "name", "(Ljava/lang/String;)Z", "(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "Ljava/util/Map;", "", "getModuleMap", "()Ljava/util/Map;", "moduleMap", "getCxxModules", "()Ljava/util/List;", "cxxModules", "getAllModules", "allModules", "Companion", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class NativeModuleRegistry {
    private static final Companion Companion = new Companion(null);
    private final Map<String, ModuleHolder> modules;
    private final ReactApplicationContext reactApplicationContext;

    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m32050d2 = {"Lcom/facebook/react/bridge/NativeModuleRegistry$Companion;", "", "<init>", "()V", "ReactAndroid_release"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    static {
        YM0[] ym0Arr = YM0.f18507a;
    }

    public NativeModuleRegistry(ReactApplicationContext reactApplicationContext, Map<String, ModuleHolder> map) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactApplicationContext");
        AbstractC10379bz0.m10865q(map, "modules");
        this.reactApplicationContext = reactApplicationContext;
        this.modules = map;
    }

    private final Map<String, ModuleHolder> getModuleMap() {
        return this.modules;
    }

    public final List<NativeModule> getAllModules() {
        XO0 m7534x = Uv2.m7534x();
        Iterator<ModuleHolder> it = this.modules.values().iterator();
        while (it.hasNext()) {
            m7534x.add(it.next().getModule());
        }
        return Uv2.m7518n(m7534x);
    }

    public final List<ModuleHolder> getCxxModules() {
        XO0 m7534x = Uv2.m7534x();
        Iterator<Map.Entry<String, ModuleHolder>> it = this.modules.entrySet().iterator();
        while (it.hasNext()) {
            ModuleHolder value = it.next().getValue();
            if (value.isCxxModule()) {
                m7534x.add(value);
            }
        }
        return Uv2.m7518n(m7534x);
    }

    public final List<JavaModuleWrapper> getJavaModules(JSInstance jsInstance) {
        AbstractC10379bz0.m10865q(jsInstance, "jsInstance");
        XO0 m7534x = Uv2.m7534x();
        Iterator<Map.Entry<String, ModuleHolder>> it = this.modules.entrySet().iterator();
        while (it.hasNext()) {
            ModuleHolder value = it.next().getValue();
            if (!value.isCxxModule()) {
                m7534x.add(new JavaModuleWrapper(jsInstance, value));
            }
        }
        return Uv2.m7518n(m7534x);
    }

    public final <T extends NativeModule> T getModule(Class<T> moduleInterface) {
        AbstractC10379bz0.m10865q(moduleInterface, "moduleInterface");
        InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) moduleInterface.getAnnotation(InterfaceC13840xA1.class);
        if (interfaceC13840xA1 == null) {
            throw new IllegalArgumentException("Could not find @ReactModule annotation in class ".concat(moduleInterface.getName()).toString());
        }
        ModuleHolder moduleHolder = this.modules.get(interfaceC13840xA1.name());
        if (moduleHolder != null) {
            T t = (T) moduleHolder.getModule();
            AbstractC10379bz0.m10863o(t, "null cannot be cast to non-null type T of com.facebook.react.bridge.NativeModuleRegistry.getModule");
            return t;
        }
        throw new IllegalStateException((interfaceC13840xA1 + ".name could not be found. Is it defined in " + moduleInterface.getName()).toString());
    }

    public final <T extends NativeModule> boolean hasModule(Class<T> moduleInterface) {
        AbstractC10379bz0.m10865q(moduleInterface, "moduleInterface");
        InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) moduleInterface.getAnnotation(InterfaceC13840xA1.class);
        if (interfaceC13840xA1 == null) {
            throw new IllegalArgumentException("Could not find @ReactModule annotation in class ".concat(moduleInterface.getName()).toString());
        }
        return this.modules.containsKey(interfaceC13840xA1.name());
    }

    public final void notifyJSInstanceDestroy() {
        this.reactApplicationContext.assertOnNativeModulesQueueThread();
        AbstractC13263th0.m34717h("NativeModuleRegistry_notifyJSInstanceDestroy");
        try {
            Iterator<ModuleHolder> it = this.modules.values().iterator();
            while (it.hasNext()) {
                it.next().destroy();
            }
        } finally {
            Trace.endSection();
        }
    }

    public final void notifyJSInstanceInitialized() {
        this.reactApplicationContext.assertOnNativeModulesQueueThread("From version React Native v0.44, native modules are explicitly not initialized on the UI thread.");
        ReactMarker.logMarker(ReactMarkerConstants.NATIVE_MODULE_INITIALIZE_START);
        AbstractC13263th0.m34717h("NativeModuleRegistry_notifyJSInstanceInitialized");
        try {
            Iterator<ModuleHolder> it = this.modules.values().iterator();
            while (it.hasNext()) {
                it.next().markInitializable$ReactAndroid_release();
            }
        } finally {
            Trace.endSection();
            ReactMarker.logMarker(ReactMarkerConstants.NATIVE_MODULE_INITIALIZE_END);
        }
    }

    public final void onBatchComplete() {
        YM0[] ym0Arr = YM0.f18507a;
        ModuleHolder moduleHolder = this.modules.get(UIManagerModule.NAME);
        if (moduleHolder == null || !moduleHolder.hasInstance$ReactAndroid_release()) {
            return;
        }
        NativeModule module = moduleHolder.getModule();
        AbstractC10379bz0.m10863o(module, "null cannot be cast to non-null type com.facebook.react.bridge.OnBatchCompleteListener");
        ((OnBatchCompleteListener) module).onBatchComplete();
    }

    public final void registerModules(NativeModuleRegistry newRegister) {
        AbstractC10379bz0.m10865q(newRegister, "newRegister");
        if (!AbstractC10379bz0.m10859k(this.reactApplicationContext, newRegister.reactApplicationContext)) {
            throw new IllegalStateException("Extending native modules with non-matching application contexts.");
        }
        for (Map.Entry<String, ModuleHolder> entry : newRegister.getModuleMap().entrySet()) {
            String key = entry.getKey();
            ModuleHolder value = entry.getValue();
            if (!this.modules.containsKey(key)) {
                this.modules.put(key, value);
            }
        }
    }

    public final boolean hasModule(String name) {
        AbstractC10379bz0.m10865q(name, "name");
        return this.modules.containsKey(name);
    }

    public final NativeModule getModule(String name) {
        AbstractC10379bz0.m10865q(name, "name");
        ModuleHolder moduleHolder = this.modules.get(name);
        if (moduleHolder != null) {
            return moduleHolder.getModule();
        }
        throw new IllegalStateException("Could not find module with name ".concat(name).toString());
    }
}
