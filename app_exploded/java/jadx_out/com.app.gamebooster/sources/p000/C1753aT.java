package p000;

import android.os.Build;
import com.facebook.react.bridge.ReactMarker;

/* renamed from: aT */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1753aT implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ int f20064a;

    public /* synthetic */ C1753aT(int i) {
        this.f20064a = i;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        switch (this.f20064a) {
            case 0:
                return Boolean.valueOf(!Z81.m8818t());
            case 1:
                return Build.BRAND;
            case 2:
                return Build.MANUFACTURER;
            case 3:
                return Build.MODEL;
            case 4:
                return Build.DEVICE;
            case 5:
                return Build.PRODUCT;
            case 6:
                throw null;
            default:
                ReactMarker.removeListener(AbstractC12587pY1.f54878d);
                return Ti2.f14964a;
        }
    }

    public C1753aT(C9240Kx0 c9240Kx0) {
        this.f20064a = 6;
    }
}
