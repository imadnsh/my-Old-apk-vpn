package p000;

import android.location.Location;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import java.math.BigDecimal;
import java.math.RoundingMode;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TQ0 implements InterfaceC10028Zm0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f14695a;

    /* renamed from: b */
    public final InterfaceC10506cn0 f14696b;

    /* renamed from: c */
    public final C12811qt1 f14697c;

    /* renamed from: d */
    public final InterfaceC10180an0 f14698d;

    /* renamed from: e */
    public boolean f14699e;

    public TQ0(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC11817kp0 interfaceC11817kp0, InterfaceC10506cn0 interfaceC10506cn0, C12811qt1 c12811qt1, InterfaceC10180an0 interfaceC10180an0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        AbstractC10379bz0.m10865q(interfaceC10506cn0, "_prefs");
        AbstractC10379bz0.m10865q(c12811qt1, "_propertiesModelStore");
        AbstractC10379bz0.m10865q(interfaceC10180an0, "_controller");
        this.f14695a = interfaceC9864Wl0;
        this.f14696b = interfaceC10506cn0;
        this.f14697c = c12811qt1;
        this.f14698d = interfaceC10180an0;
        interfaceC10180an0.mo2069i(this);
    }

    /* renamed from: a */
    public final void m7000a(Location location) {
        C11754kR0 c11754kR0 = new C11754kR0();
        c11754kR0.f50851c = Float.valueOf(location.getAccuracy());
        c11754kR0.f50853e = Boolean.valueOf(!((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f14695a).m24995e());
        c11754kR0.f50852d = this.f14699e ? 0 : 1;
        c11754kR0.f50854f = Long.valueOf(location.getTime());
        if (this.f14699e) {
            BigDecimal bigDecimal = new BigDecimal(location.getLatitude());
            RoundingMode roundingMode = RoundingMode.HALF_UP;
            c11754kR0.f50849a = Double.valueOf(bigDecimal.setScale(7, roundingMode).doubleValue());
            c11754kR0.f50850b = Double.valueOf(new BigDecimal(location.getLongitude()).setScale(7, roundingMode).doubleValue());
        } else {
            c11754kR0.f50849a = Double.valueOf(location.getLatitude());
            c11754kR0.f50850b = Double.valueOf(location.getLongitude());
        }
        C12648pt1 c12648pt1 = (C12648pt1) this.f14697c.m32482a();
        Q01.m5818H(c12648pt1, "locationLongitude", c11754kR0.f50850b);
        Q01.m5818H(c12648pt1, "locationLatitude", c11754kR0.f50849a);
        c12648pt1.m5828E("locationAccuracy", "NORMAL", c11754kR0.f50851c, false);
        Q01.m5817G(c12648pt1, "locationBackground", c11754kR0.f50853e);
        c12648pt1.m5828E("locationType", "NORMAL", c11754kR0.f50852d, false);
        c12648pt1.m5828E("locationTimestamp", "NORMAL", c11754kR0.f50854f, false);
        ((C11987lr1) ((C11917lR0) this.f14696b).f51559a).m32329e(Long.valueOf(System.currentTimeMillis()), "OneSignal", "OS_LAST_LOCATION_TIME");
    }

    /* renamed from: b */
    public final void m7001b(Location location) {
        AbstractC10379bz0.m10865q(location, FirebaseAnalytics.Param.LOCATION);
        PS0.m5634a("LocationController fireCompleteForLocation with location: " + location, null);
        m7000a(location);
    }
}
