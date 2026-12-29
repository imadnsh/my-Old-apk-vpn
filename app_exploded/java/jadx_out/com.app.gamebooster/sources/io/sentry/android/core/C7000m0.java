package io.sentry.android.core;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Build;
import io.sentry.C6826L;
import io.sentry.C6832M1;
import io.sentry.C7176g;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC7128c2;
import io.sentry.android.core.internal.util.C6978b;
import io.sentry.util.AbstractC7386b;

/* renamed from: io.sentry.android.core.m0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class C7000m0 extends ConnectivityManager.NetworkCallback {

    /* renamed from: b */
    public final C6926T f48138b;

    /* renamed from: e */
    public final InterfaceC7128c2 f48141e;

    /* renamed from: c */
    public NetworkCapabilities f48139c = null;

    /* renamed from: d */
    public long f48140d = 0;

    /* renamed from: a */
    public final C6832M1 f48137a = C6832M1.f47488a;

    public C7000m0(C6926T c6926t, InterfaceC7128c2 interfaceC7128c2) {
        AbstractC7386b.m31279t(c6926t, "BuildInfoProvider is required");
        this.f48138b = c6926t;
        AbstractC7386b.m31279t(interfaceC7128c2, "SentryDateProvider is required");
        this.f48141e = interfaceC7128c2;
    }

    /* renamed from: a */
    public static C7176g m30848a(String str) {
        C7176g c7176g = new C7176g();
        c7176g.f48728e = "system";
        c7176g.f48730g = "network.event";
        c7176g.m31122d(str, "action");
        c7176g.f48732i = EnumC7361t2.INFO;
        return c7176g;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onAvailable(Network network) {
        this.f48137a.mo30555e(m30848a("NETWORK_AVAILABLE"));
        this.f48139c = null;
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onCapabilitiesChanged(Network network, NetworkCapabilities networkCapabilities) {
        int i;
        C6998l0 c6998l0;
        boolean z;
        C6998l0 c6998l02;
        long mo30442d = this.f48141e.now().mo30442d();
        NetworkCapabilities networkCapabilities2 = this.f48139c;
        long j = this.f48140d;
        C6926T c6926t = this.f48138b;
        if (networkCapabilities2 == null) {
            c6998l02 = new C6998l0(networkCapabilities, c6926t, mo30442d);
        } else {
            AbstractC7386b.m31279t(c6926t, "BuildInfoProvider is required");
            int linkDownstreamBandwidthKbps = networkCapabilities2.getLinkDownstreamBandwidthKbps();
            int linkUpstreamBandwidthKbps = networkCapabilities2.getLinkUpstreamBandwidthKbps();
            int signalStrength = Build.VERSION.SDK_INT >= 29 ? networkCapabilities2.getSignalStrength() : 0;
            if (signalStrength <= -100) {
                signalStrength = 0;
            }
            boolean hasTransport = networkCapabilities2.hasTransport(4);
            String m30830p = C6978b.m30830p(networkCapabilities2);
            if (m30830p == null) {
                m30830p = "";
            }
            C6998l0 c6998l03 = new C6998l0(networkCapabilities, c6926t, mo30442d);
            int abs = Math.abs(signalStrength - c6998l03.f48131c);
            int abs2 = Math.abs(linkDownstreamBandwidthKbps - c6998l03.f48129a);
            int abs3 = Math.abs(linkUpstreamBandwidthKbps - c6998l03.f48130b);
            boolean z2 = ((double) Math.abs(j - c6998l03.f48132d)) / 1000000.0d < 5000.0d;
            boolean z3 = z2 || abs <= 5;
            if (z2) {
                i = linkUpstreamBandwidthKbps;
                c6998l0 = c6998l03;
            } else {
                c6998l0 = c6998l03;
                double d = abs2;
                i = linkUpstreamBandwidthKbps;
                if (d > Math.max(1000.0d, Math.abs(linkDownstreamBandwidthKbps) * 0.1d)) {
                    z = false;
                    boolean z4 = !z2 || ((double) abs3) <= Math.max(1000.0d, ((double) Math.abs(i)) * 0.1d);
                    C6998l0 c6998l04 = c6998l0;
                    c6998l02 = (hasTransport != c6998l04.f48133e && m30830p.equals(c6998l04.f48134f) && z3 && z && z4) ? null : c6998l04;
                }
            }
            z = true;
            if (z2) {
            }
            C6998l0 c6998l042 = c6998l0;
            if (hasTransport != c6998l042.f48133e) {
            }
        }
        if (c6998l02 == null) {
            return;
        }
        this.f48139c = networkCapabilities;
        this.f48140d = mo30442d;
        C7176g m30848a = m30848a("NETWORK_CAPABILITIES_CHANGED");
        m30848a.m31122d(Integer.valueOf(c6998l02.f48129a), "download_bandwidth");
        m30848a.m31122d(Integer.valueOf(c6998l02.f48130b), "upload_bandwidth");
        m30848a.m31122d(Boolean.valueOf(c6998l02.f48133e), "vpn_active");
        m30848a.m31122d(c6998l02.f48134f, "network_type");
        int i2 = c6998l02.f48131c;
        if (i2 != 0) {
            m30848a.m31122d(Integer.valueOf(i2), "signal_strength");
        }
        C6826L c6826l = new C6826L();
        c6826l.m30526d(c6998l02, "android:networkCapabilities");
        this.f48137a.mo30558h(m30848a, c6826l);
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public final void onLost(Network network) {
        this.f48137a.mo30555e(m30848a("NETWORK_LOST"));
        this.f48139c = null;
    }
}
