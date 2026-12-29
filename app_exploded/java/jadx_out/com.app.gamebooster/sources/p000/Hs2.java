package p000;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import com.ironsource.C5126m4;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public abstract class Hs2 {
    /* renamed from: a */
    public static final void m3328a(C8668Ah0 c8668Ah0, InterfaceC1537XB interfaceC1537XB, int i) {
        C6548fC c6548fC = (C6548fC) interfaceC1537XB;
        c6548fC.m29340a0(-846682366);
        int i2 = (c6548fC.m29353h(c8668Ah0) ? 4 : 2) | i;
        if (c6548fC.m29327O(i2 & 1, (i2 & 3) != 2)) {
            LV1.m4375c(AbstractC12776qh2.m33638g0(AbstractC13032sC2.m34197u(C10652dh0.f43526a), 16), 1, 1, FB1.m2174x0(938754764, new C7526kJ(c8668Ah0, 2), c6548fC), c6548fC, 3072, 0);
        } else {
            c6548fC.m29330R();
        }
        ND1 m29369r = c6548fC.m29369r();
        if (m29369r != null) {
            m29369r.f9985d = new C7950qJ(c8668Ah0, i, 3);
        }
    }

    /* renamed from: b */
    public static Notification m3329b(Context context) {
        ((NotificationManager) context.getSystemService("notification")).createNotificationChannel(new NotificationChannel("SpeedChecker channel", "Speedchecker", 4));
        V91 v91 = new V91(context, "SpeedChecker channel");
        v91.f16104w.icon = 2131231118;
        v91.f16086e = V91.m7585b("Data sync");
        return v91.m7586a();
    }

    /* renamed from: c */
    public static final E92 m3330c(InterfaceC0591Iz interfaceC0591Iz, int i) {
        AbstractC10379bz0.m10865q(interfaceC0591Iz, C5126m4.i.f35949V);
        return new E92(interfaceC0591Iz, new M92(AbstractC14007yB2.m36001E(12)), new C12267nc0(400), new I62(i), 104);
    }
}
