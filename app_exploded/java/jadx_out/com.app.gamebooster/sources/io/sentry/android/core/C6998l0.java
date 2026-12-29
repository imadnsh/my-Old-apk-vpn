package io.sentry.android.core;

import android.net.NetworkCapabilities;
import android.os.Build;
import io.sentry.android.core.internal.util.C6978b;
import io.sentry.util.AbstractC7386b;

/* renamed from: io.sentry.android.core.l0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C6998l0 {

    /* renamed from: a */
    public final int f48129a;

    /* renamed from: b */
    public final int f48130b;

    /* renamed from: c */
    public final int f48131c;

    /* renamed from: d */
    public final long f48132d;

    /* renamed from: e */
    public final boolean f48133e;

    /* renamed from: f */
    public final String f48134f;

    public C6998l0(NetworkCapabilities networkCapabilities, C6926T c6926t, long j) {
        AbstractC7386b.m31279t(networkCapabilities, "NetworkCapabilities is required");
        AbstractC7386b.m31279t(c6926t, "BuildInfoProvider is required");
        this.f48129a = networkCapabilities.getLinkDownstreamBandwidthKbps();
        this.f48130b = networkCapabilities.getLinkUpstreamBandwidthKbps();
        int signalStrength = Build.VERSION.SDK_INT >= 29 ? networkCapabilities.getSignalStrength() : 0;
        this.f48131c = signalStrength > -100 ? signalStrength : 0;
        this.f48133e = networkCapabilities.hasTransport(4);
        String m30830p = C6978b.m30830p(networkCapabilities);
        this.f48134f = m30830p == null ? "" : m30830p;
        this.f48132d = j;
    }
}
