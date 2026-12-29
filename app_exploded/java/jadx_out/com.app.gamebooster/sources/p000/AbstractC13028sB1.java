package p000;

import com.facebook.jni.HybridData;
import com.facebook.react.bridge.CxxModuleWrapper;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.turbomodule.core.interfaces.TurboModule;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: sB1, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public abstract class AbstractC13028sB1 extends TurboModuleManagerDelegate {
    private final List<InterfaceC12865rB1> moduleProviders;
    private final Map<InterfaceC12865rB1, Map<String, ReactModuleInfo>> packageModuleInfos;
    private final boolean shouldEnableLegacyModuleInterop;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC13028sB1(final ReactApplicationContext reactApplicationContext, List list, HybridData hybridData) {
        super(hybridData);
        String name;
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactApplicationContext");
        AbstractC10379bz0.m10865q(list, "packages");
        AbstractC10379bz0.m10865q(hybridData, "hybridData");
        this.moduleProviders = new ArrayList();
        this.packageModuleInfos = new LinkedHashMap();
        this.shouldEnableLegacyModuleInterop = AbstractC1676ZI.m8939r() && ((JA1) AbstractC1676ZI.f19141f).useTurboModuleInterop();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC12047mB1 interfaceC12047mB1 = (InterfaceC12047mB1) it.next();
            if (interfaceC12047mB1 instanceof AbstractC0515Hm) {
                final AbstractC0515Hm abstractC0515Hm = (AbstractC0515Hm) interfaceC12047mB1;
                InterfaceC12865rB1 interfaceC12865rB1 = new InterfaceC12865rB1() { // from class: oB1
                    @Override // p000.InterfaceC12865rB1
                    public final NativeModule getModule(String str) {
                        return ((AbstractC0515Hm) abstractC0515Hm).getModule(str, reactApplicationContext);
                    }
                };
                this.moduleProviders.add(interfaceC12865rB1);
                this.packageModuleInfos.put(interfaceC12865rB1, ((AbstractC0515Hm) interfaceC12047mB1).getReactModuleInfoProvider().mo1277a());
            } else {
                unstable_shouldEnableLegacyModuleInterop();
                if (unstable_shouldEnableLegacyModuleInterop()) {
                    List<NativeModule> createNativeModules = interfaceC12047mB1.createNativeModules(reactApplicationContext);
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    for (NativeModule nativeModule : createNativeModules) {
                        Class<?> cls = nativeModule.getClass();
                        InterfaceC13840xA1 interfaceC13840xA1 = (InterfaceC13840xA1) cls.getAnnotation(InterfaceC13840xA1.class);
                        if (interfaceC13840xA1 == null || (name = interfaceC13840xA1.name()) == null) {
                            name = nativeModule.getName();
                            AbstractC10379bz0.m10864p(name, "getName(...)");
                        }
                        String str = name;
                        linkedHashMap2.put(str, interfaceC13840xA1 != null ? new ReactModuleInfo(str, cls.getName(), interfaceC13840xA1.canOverrideExistingModule(), true, interfaceC13840xA1.isCxxModule(), TurboModule.class.isAssignableFrom(cls)) : new ReactModuleInfo(str, cls.getName(), nativeModule.canOverrideExistingModule(), true, CxxModuleWrapper.class.isAssignableFrom(cls), TurboModule.class.isAssignableFrom(cls)));
                        linkedHashMap.put(str, nativeModule);
                    }
                    InterfaceC12865rB1 interfaceC12865rB12 = new InterfaceC12865rB1() { // from class: pB1
                        @Override // p000.InterfaceC12865rB1
                        public final NativeModule getModule(String str2) {
                            return (NativeModule) linkedHashMap.get(str2);
                        }
                    };
                    this.moduleProviders.add(interfaceC12865rB12);
                    this.packageModuleInfos.put(interfaceC12865rB12, linkedHashMap2);
                }
            }
        }
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public List<String> getEagerInitModuleNames() {
        Collection<ReactModuleInfo> collection;
        XO0 m7534x = Uv2.m7534x();
        Iterator<InterfaceC12865rB1> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            if (map == null || (collection = map.values()) == null) {
                collection = C12994s00.f56619a;
            }
            for (ReactModuleInfo reactModuleInfo : collection) {
                if (reactModuleInfo.f26784f && reactModuleInfo.f26782d) {
                    m7534x.add(reactModuleInfo.f26779a);
                }
            }
        }
        return Uv2.m7518n(m7534x);
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public NativeModule getLegacyModule(String str) {
        AbstractC10379bz0.m10865q(str, "moduleName");
        if (unstable_shouldEnableLegacyModuleInterop()) {
            NativeModule nativeModule = null;
            for (InterfaceC12865rB1 interfaceC12865rB1 : this.moduleProviders) {
                Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(interfaceC12865rB1);
                ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
                if (reactModuleInfo != null && !reactModuleInfo.f26784f && (nativeModule == null || reactModuleInfo.f26781c)) {
                    NativeModule module = interfaceC12865rB1.getModule(str);
                    if (module != null) {
                        nativeModule = module;
                    }
                }
            }
            if (!(nativeModule instanceof TurboModule)) {
                return nativeModule;
            }
        }
        return null;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public TurboModule getModule(String str) {
        AbstractC10379bz0.m10865q(str, "moduleName");
        NativeModule nativeModule = null;
        for (InterfaceC12865rB1 interfaceC12865rB1 : this.moduleProviders) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(interfaceC12865rB1);
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.f26784f && (nativeModule == null || reactModuleInfo.f26781c)) {
                NativeModule module = interfaceC12865rB1.getModule(str);
                if (module != null) {
                    nativeModule = module;
                }
            }
        }
        if (!(nativeModule instanceof TurboModule)) {
            return null;
        }
        AbstractC10379bz0.m10863o(nativeModule, "null cannot be cast to non-null type com.facebook.react.turbomodule.core.interfaces.TurboModule");
        return (TurboModule) nativeModule;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isLegacyModuleRegistered(String str) {
        AbstractC10379bz0.m10865q(str, "moduleName");
        Iterator<InterfaceC12865rB1> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && !reactModuleInfo.f26784f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_isModuleRegistered(String str) {
        AbstractC10379bz0.m10865q(str, "moduleName");
        Iterator<InterfaceC12865rB1> it = this.moduleProviders.iterator();
        while (it.hasNext()) {
            Map<String, ReactModuleInfo> map = this.packageModuleInfos.get(it.next());
            ReactModuleInfo reactModuleInfo = map != null ? map.get(str) : null;
            if (reactModuleInfo != null && reactModuleInfo.f26784f) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.react.internal.turbomodule.core.TurboModuleManagerDelegate
    public boolean unstable_shouldEnableLegacyModuleInterop() {
        return this.shouldEnableLegacyModuleInterop;
    }
}
