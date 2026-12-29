package p000;

import android.widget.RemoteViews;

/* renamed from: Qr0, reason: case insensitive filesystem */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C9552Qr0 {

    /* renamed from: a */
    public static final C9552Qr0 f12724a = new C9552Qr0();

    /* renamed from: a */
    public final void m6104a(C12604pe2 c12604pe2, RemoteViews remoteViews, InterfaceC0591Iz interfaceC0591Iz, int i) {
        if (interfaceC0591Iz instanceof MH1) {
            int i2 = ((MH1) interfaceC0591Iz).f9269a;
            AbstractC10379bz0.m10865q(remoteViews, "<this>");
            HG1.m3023d(remoteViews, i, "setColorFilter", i2);
        } else {
            int m36023a0 = AbstractC14007yB2.m36023a0(interfaceC0591Iz.mo3714a(c12604pe2.f54953a));
            AbstractC10379bz0.m10865q(remoteViews, "<this>");
            remoteViews.setInt(i, "setColorFilter", m36023a0);
        }
    }
}
