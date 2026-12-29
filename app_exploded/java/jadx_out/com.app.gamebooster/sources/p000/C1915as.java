package p000;

import android.os.Build;
import android.os.ParcelFileDescriptor;
import java.nio.ByteBuffer;

/* renamed from: as */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C1915as implements NH1 {

    /* renamed from: a */
    public final /* synthetic */ int f21548a;

    /* renamed from: b */
    public final C0295EV f21549b;

    public /* synthetic */ C1915as(C0295EV c0295ev, int i) {
        this.f21548a = i;
        this.f21549b = c0295ev;
    }

    @Override // p000.NH1
    /* renamed from: a */
    public final boolean mo225a(Object obj, C8721Bg1 c8721Bg1) {
        switch (this.f21548a) {
            case 0:
                return true;
            default:
                ParcelFileDescriptor parcelFileDescriptor = (ParcelFileDescriptor) obj;
                String str = Build.MANUFACTURER;
                return (!("HUAWEI".equalsIgnoreCase(str) || "HONOR".equalsIgnoreCase(str)) || parcelFileDescriptor.getStatSize() <= 536870912) && !"robolectric".equals(Build.FINGERPRINT);
        }
    }

    @Override // p000.NH1
    /* renamed from: b */
    public final JH1 mo226b(Object obj, int i, int i2, C8721Bg1 c8721Bg1) {
        switch (this.f21548a) {
            case 0:
                C0295EV c0295ev = this.f21549b;
                return c0295ev.m1897a(new C7473jU((ByteBuffer) obj, c0295ev.f3431d, c0295ev.f3430c, 10), i, i2, c8721Bg1, C0295EV.f3426j);
            default:
                C0295EV c0295ev2 = this.f21549b;
                return c0295ev2.m1897a(new C7473jU((ParcelFileDescriptor) obj, c0295ev2.f3431d, c0295ev2.f3430c), i, i2, c8721Bg1, C0295EV.f3426j);
        }
    }
}
