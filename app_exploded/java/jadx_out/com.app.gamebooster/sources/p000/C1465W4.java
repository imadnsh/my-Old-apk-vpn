package p000;

import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.os.Handler;
import android.os.SystemClock;
import com.app.gamebooster.SoftrouterService;
import com.app.gamebooster.Utils;
import io.sentry.EnumC6853S;
import io.sentry.EnumC7361t2;
import io.sentry.InterfaceC6857T;
import io.sentry.android.core.internal.util.C6978b;
import io.sentry.util.C7385a;
import java.net.InetAddress;
import java.util.Iterator;

/* renamed from: W4 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C1465W4 extends ConnectivityManager.NetworkCallback {

    /* renamed from: a */
    public final /* synthetic */ int f16688a;

    /* renamed from: b */
    public final /* synthetic */ Object f16689b;

    public /* synthetic */ C1465W4(Object obj, int i) {
        this.f16688a = i;
        this.f16689b = obj;
    }

    /* renamed from: a */
    public void m7825a() {
        ((C6978b) this.f16689b).f48071k.set(false);
        C7385a c7385a = ((C6978b) this.f16689b).f48066f;
        c7385a.m31259c();
        try {
            ((C6978b) this.f16689b).f48068h = null;
            ((C6978b) this.f16689b).f48069i = null;
            C6978b c6978b = (C6978b) this.f16689b;
            c6978b.f48064d.getClass();
            c6978b.f48070j = SystemClock.uptimeMillis();
            ((C6978b) this.f16689b).f48062b.getLogger().mo30505i(EnumC7361t2.DEBUG, "Cache cleared - network lost/unavailable", new Object[0]);
            Iterator it = ((C6978b) this.f16689b).f48065e.iterator();
            while (it.hasNext()) {
                ((InterfaceC6857T) it.next()).mo30609e(EnumC6853S.DISCONNECTED);
            }
            c7385a.close();
        } catch (Throwable th) {
            try {
                c7385a.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onAvailable(Network network) {
        switch (this.f16688a) {
            case 2:
                AbstractC10992fl2.m29628f().post(new RunnableC8414x4(this, true, 2));
                return;
            case 3:
                AbstractC10379bz0.m10865q(network, "network");
                Utils.syslogX("[ConnectivityManager] The default network is now: " + network);
                return;
            case 4:
                AbstractC10379bz0.m10865q(network, "network");
                Ki2 ki2 = (Ki2) this.f16689b;
                Handler handler = ki2.f8141c;
                RunnableC10740eA1 runnableC10740eA1 = ki2.f8142d;
                handler.removeCallbacks(runnableC10740eA1);
                handler.postDelayed(runnableC10740eA1, 250L);
                return;
            case 5:
                ((C6978b) this.f16689b).f48069i = network;
                if (((C6978b) this.f16689b).f48071k.getAndSet(true)) {
                    return;
                }
                C7385a c7385a = C6978b.f48057n;
                c7385a.m31259c();
                try {
                    Iterator it = C6978b.f48058o.iterator();
                    while (it.hasNext()) {
                        ((ConnectivityManager.NetworkCallback) it.next()).onAvailable(network);
                    }
                    c7385a.close();
                    return;
                } catch (Throwable th) {
                    try {
                        c7385a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            default:
                super.onAvailable(network);
                return;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00af A[Catch: all -> 0x00b9, LOOP:0: B:19:0x00a9->B:21:0x00af, LOOP_END, TRY_LEAVE, TryCatch #2 {all -> 0x00b9, blocks: (B:18:0x00a3, B:19:0x00a9, B:21:0x00af), top: B:17:0x00a3 }] */
    @Override // android.net.ConnectivityManager.NetworkCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onCapabilitiesChanged(android.net.Network r8, android.net.NetworkCapabilities r9) {
        /*
            Method dump skipped, instructions count: 524
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p000.C1465W4.onCapabilitiesChanged(android.net.Network, android.net.NetworkCapabilities):void");
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLinkPropertiesChanged(Network network, LinkProperties linkProperties) {
        switch (this.f16688a) {
            case 3:
                AbstractC10379bz0.m10865q(network, "network");
                AbstractC10379bz0.m10865q(linkProperties, "linkProperties");
                Utils.syslogX("[ConnectivityManager] The default network " + network + " changed link properties: " + linkProperties);
                Iterator<InetAddress> it = linkProperties.getDnsServers().iterator();
                while (it.hasNext()) {
                    Utils.syslogX("[ConnectivityManager] New DNS " + it.next().getHostAddress());
                }
                String interfaceName = linkProperties.getInterfaceName();
                if (((SoftrouterService) this.f16689b).f26610b != null && interfaceName != null && !E12.m1735v0(interfaceName, "tun", false)) {
                    Utils.syslogX("[ConnectivityManager] Non VPN interface, ping routes");
                    break;
                }
                break;
            case 4:
                AbstractC10379bz0.m10865q(network, "network");
                AbstractC10379bz0.m10865q(linkProperties, "linkProperties");
                Ki2 ki2 = (Ki2) this.f16689b;
                Handler handler = ki2.f8141c;
                RunnableC10740eA1 runnableC10740eA1 = ki2.f8142d;
                handler.removeCallbacks(runnableC10740eA1);
                handler.postDelayed(runnableC10740eA1, 250L);
                break;
            default:
                super.onLinkPropertiesChanged(network, linkProperties);
                break;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onLost(Network network) {
        switch (this.f16688a) {
            case 1:
                AbstractC10379bz0.m10865q(network, "network");
                C13996y80.m35989h().m35991e(AbstractC12530p81.f54601a, "Network connection lost");
                C12364o81 c12364o81 = (C12364o81) this.f16689b;
                c12364o81.m31454h(AbstractC12530p81.m33147a(c12364o81.f53776f));
                return;
            case 2:
                AbstractC10992fl2.m29628f().post(new RunnableC8414x4(this, false, 2));
                return;
            case 3:
                AbstractC10379bz0.m10865q(network, "network");
                Utils.syslogX("[ConnectivityManager] The application no longer has a default network. The last default network was " + network);
                return;
            case 4:
                AbstractC10379bz0.m10865q(network, "network");
                ((Ki2) this.f16689b).m4169a();
                return;
            case 5:
                if (network.equals(((C6978b) this.f16689b).f48069i)) {
                    m7825a();
                    C7385a c7385a = C6978b.f48057n;
                    c7385a.m31259c();
                    try {
                        Iterator it = C6978b.f48058o.iterator();
                        while (it.hasNext()) {
                            ((ConnectivityManager.NetworkCallback) it.next()).onLost(network);
                        }
                        c7385a.close();
                        return;
                    } catch (Throwable th) {
                        try {
                            c7385a.close();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                }
                return;
            default:
                super.onLost(network);
                return;
        }
    }

    @Override // android.net.ConnectivityManager.NetworkCallback
    public void onUnavailable() {
        switch (this.f16688a) {
            case 4:
                ((Ki2) this.f16689b).m4169a();
                return;
            case 5:
                m7825a();
                C7385a c7385a = C6978b.f48057n;
                c7385a.m31259c();
                try {
                    Iterator it = C6978b.f48058o.iterator();
                    while (it.hasNext()) {
                        ((ConnectivityManager.NetworkCallback) it.next()).onUnavailable();
                    }
                    c7385a.close();
                    return;
                } catch (Throwable th) {
                    try {
                        c7385a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            default:
                super.onUnavailable();
                return;
        }
    }
}
