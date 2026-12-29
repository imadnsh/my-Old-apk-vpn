package p000;

import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.uimanager.ViewManager;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.inject.Provider;

/* renamed from: bM */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1947bM extends AbstractC0515Hm implements Vn2 {

    /* renamed from: a */
    public final Object f21764a = AbstractC13019s81.m34079V(OM0.f10863c, new C8475y2(18));

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.Vn2
    public final ViewManager createViewManager(ReactApplicationContext reactApplicationContext, String str) {
        Provider provider;
        AbstractC10379bz0.m10865q(str, "viewManagerName");
        ModuleSpec moduleSpec = (ModuleSpec) ((Map) this.f21764a.getValue()).getOrDefault(str, null);
        NativeModule nativeModule = (moduleSpec == null || (provider = moduleSpec.provider()) == null) ? null : (NativeModule) provider.get();
        if (nativeModule instanceof ViewManager) {
            return (ViewManager) nativeModule;
        }
        return null;
    }

    @Override // p000.AbstractC0515Hm
    public final NativeModule getModule(String str, ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(str, "name");
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        return null;
    }

    @Override // p000.AbstractC0515Hm
    public final InterfaceC14003yA1 getReactModuleInfoProvider() {
        return new C0177Cg(1);
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.Vn2
    public final Collection getViewManagerNames(ReactApplicationContext reactApplicationContext) {
        return ((Map) this.f21764a.getValue()).keySet();
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, kotlin.Lazy] */
    @Override // p000.AbstractC0515Hm
    public final List getViewManagers(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        return AbstractC8207tz.m34825u1(((Map) this.f21764a.getValue()).values());
    }
}
