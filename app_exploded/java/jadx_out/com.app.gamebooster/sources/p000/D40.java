package p000;

import com.facebook.react.bridge.ReactApplicationContext;
import expo.modules.adapters.react.ReactAdapterPackage;
import java.util.List;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class D40 implements InterfaceC12047mB1 {

    /* renamed from: b */
    public static final C13497v42 f2413b = AbstractC13019s81.m34078U(new C8475y2(25));

    /* renamed from: a */
    public final F11 f2414a;

    public D40() {
        List m33290r = AbstractC12586pY0.m33290r();
        F11 f11 = new F11();
        f11.f3915b = new ReactAdapterPackage();
        f11.f3917d = null;
        C9076Hw0 c9076Hw0 = new C9076Hw0(29, false);
        c9076Hw0.f6090b = m33290r;
        f11.f3914a = c9076Hw0;
        this.f2414a = f11;
    }

    @Override // p000.InterfaceC12047mB1
    public final List createNativeModules(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        return this.f2414a.createNativeModules(reactApplicationContext);
    }

    @Override // p000.InterfaceC12047mB1
    public final List createViewManagers(ReactApplicationContext reactApplicationContext) {
        AbstractC10379bz0.m10865q(reactApplicationContext, "reactContext");
        return this.f2414a.createViewManagers(reactApplicationContext);
    }
}
