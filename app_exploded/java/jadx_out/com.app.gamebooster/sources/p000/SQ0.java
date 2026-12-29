package p000;

import android.content.Context;
import android.location.Location;
import com.onesignal.core.internal.application.impl.ViewTreeObserverOnGlobalLayoutListenerC5477a;
import com.safedk.android.analytics.brandsafety.creatives.discoveries.AbstractC5606d;

/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class SQ0 implements InterfaceC9972Yl0 {

    /* renamed from: a */
    public final InterfaceC9864Wl0 f13871a;

    /* renamed from: b */
    public final InterfaceC10343bn0 f13872b;

    /* renamed from: c */
    public final InterfaceC10506cn0 f13873c;

    /* renamed from: d */
    public final InterfaceC10028Zm0 f13874d;

    public SQ0(InterfaceC9864Wl0 interfaceC9864Wl0, InterfaceC10343bn0 interfaceC10343bn0, InterfaceC10506cn0 interfaceC10506cn0, InterfaceC10028Zm0 interfaceC10028Zm0, InterfaceC11817kp0 interfaceC11817kp0) {
        AbstractC10379bz0.m10865q(interfaceC9864Wl0, "_applicationService");
        AbstractC10379bz0.m10865q(interfaceC10343bn0, "_locationManager");
        AbstractC10379bz0.m10865q(interfaceC10506cn0, "_prefs");
        AbstractC10379bz0.m10865q(interfaceC10028Zm0, "_capturer");
        AbstractC10379bz0.m10865q(interfaceC11817kp0, "_time");
        this.f13871a = interfaceC9864Wl0;
        this.f13872b = interfaceC10343bn0;
        this.f13873c = interfaceC10506cn0;
        this.f13874d = interfaceC10028Zm0;
    }

    @Override // p000.InterfaceC9972Yl0
    /* renamed from: a */
    public final Long mo3145a() {
        if (!this.f13872b.mo424c()) {
            PS0.m5634a("LocationController scheduleUpdate not possible, location shared not enabled", null);
            return null;
        }
        C12243nR0 c12243nR0 = C12243nR0.f53210a;
        Context context = ((ViewTreeObserverOnGlobalLayoutListenerC5477a) this.f13871a).f38468e;
        AbstractC10379bz0.m10862n(context);
        c12243nR0.getClass();
        if (AbstractC6490eM.m29076n(context, "android.permission.ACCESS_FINE_LOCATION") != 0 && AbstractC6490eM.m29076n(context, "android.permission.ACCESS_COARSE_LOCATION") != 0) {
            PS0.m5634a("LocationController scheduleUpdate not possible, location permission not enabled", null);
            return null;
        }
        long currentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((C11987lr1) ((C11917lR0) this.f13873c).f51559a).m32325a("OneSignal", "OS_LAST_LOCATION_TIME", Long.TYPE, -600000L);
        AbstractC10379bz0.m10862n(l);
        return Long.valueOf(AbstractC5606d.f39666D - (currentTimeMillis - l.longValue()));
    }

    @Override // p000.InterfaceC9972Yl0
    /* renamed from: b */
    public final void mo3146b() {
        TQ0 tq0 = (TQ0) this.f13874d;
        Location lastLocation = tq0.f14698d.getLastLocation();
        if (lastLocation != null) {
            tq0.m7000a(lastLocation);
            return;
        }
        InterfaceC10506cn0 interfaceC10506cn0 = tq0.f14696b;
        long currentTimeMillis = System.currentTimeMillis();
        ((C11987lr1) ((C11917lR0) interfaceC10506cn0).f51559a).m32329e(Long.valueOf(currentTimeMillis), "OneSignal", "OS_LAST_LOCATION_TIME");
    }
}
