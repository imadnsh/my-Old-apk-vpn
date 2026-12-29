package io.sentry;

import io.sentry.internal.debugmeta.C7213c;
import io.sentry.util.AbstractC7386b;
import p000.O02;

/* renamed from: io.sentry.o3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7260o3 {

    /* renamed from: a */
    public final C6864U2 f48907a;

    public C7260o3(C6864U2 c6864u2) {
        this.f48907a = c6864u2;
    }

    /* renamed from: a */
    public final O02 m31207a(C7213c c7213c) {
        Double d = (Double) c7213c.f48806c;
        C7265p3 c7265p3 = (C7265p3) c7213c.f48805b;
        O02 o02 = c7265p3.f48762d;
        if (o02 != null) {
            return AbstractC7386b.m31261b(o02);
        }
        C6864U2 c6864u2 = this.f48907a;
        c6864u2.getProfilesSampler();
        Double profilesSampleRate = c6864u2.getProfilesSampleRate();
        Boolean valueOf = Boolean.valueOf(profilesSampleRate != null && profilesSampleRate.doubleValue() >= d.doubleValue());
        c6864u2.getTracesSampler();
        O02 o022 = c7265p3.f48912r;
        if (o022 != null) {
            return AbstractC7386b.m31261b(o022);
        }
        Double tracesSampleRate = c6864u2.getTracesSampleRate();
        Double valueOf2 = tracesSampleRate == null ? null : Double.valueOf(tracesSampleRate.doubleValue() / Math.pow(2.0d, c6864u2.getBackpressureMonitor().mo30956a()));
        if (valueOf2 == null) {
            Boolean bool = Boolean.FALSE;
            return new O02(bool, (Double) null, d, bool, (Double) null);
        }
        boolean z = false;
        if (valueOf2.doubleValue() >= d.doubleValue()) {
            z = true;
        }
        return new O02(Boolean.valueOf(z), valueOf2, d, valueOf, profilesSampleRate);
    }

    /* renamed from: b */
    public final boolean m31208b(double d) {
        Double profileSessionSampleRate = this.f48907a.getProfileSessionSampleRate();
        return profileSessionSampleRate != null && profileSessionSampleRate.doubleValue() >= d;
    }
}
