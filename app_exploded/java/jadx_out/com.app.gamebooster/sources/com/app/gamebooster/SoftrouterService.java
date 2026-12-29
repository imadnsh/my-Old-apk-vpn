package com.app.gamebooster;

import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.VpnService;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import io.sentry.android.core.AbstractC6925S;
import java.util.Iterator;
import kotlin.Metadata;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13814x12;
import p000.AbstractC1676ZI;
import p000.AbstractC7626li;
import p000.AbstractC8207tz;
import p000.C11007fq2;
import p000.C11496iq2;
import p000.C11659jq2;
import p000.C11985lq2;
import p000.C12148mq2;
import p000.C12966rq2;
import p000.C13052sM1;
import p000.C13129sq2;
import p000.C1320Ts;
import p000.C13292tq2;
import p000.C13455uq2;
import p000.C13765wl1;
import p000.C1465W4;
import p000.C7473jU;
import p000.C8364wN;
import p000.IF1;
import p000.InterfaceC12311nq2;
import p000.JF1;
import p000.Nq2;
import p000.RunnableC10740eA1;
import p000.XD0;

@Metadata(m32049d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u001eB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u0006\u0010\u0004J\u0094\u0001\u0010\u001a\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0019\u001a\u00020\u0014H\u0086 ¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u001c\u0010\u0004J\u0010\u0010\u001d\u001a\u00020\u0005H\u0086 ¢\u0006\u0004\b\u001d\u0010\u0004¨\u0006\u001f"}, m32050d2 = {"Lcom/app/gamebooster/SoftrouterService;", "Landroid/net/VpnService;", "Lnq2;", "<init>", "()V", "LTi2;", "initialize", "", "tunFd", "", "dnsServers", "jFinalServerId", "jRegionId", "jFinalServerContinent", "jAppId", "jPingType", "jPingExperiments", "jPingPackets", "jSimultaneousPing", "rateLimitPercent", "", "allowMultiBridgeRoute", "jTcpRoutes", "jUdpRoutes", "jProxyRules", "jStats", "startClient", "(ILjava/lang/String;IIIIIIIIIZIILjava/lang/String;Z)I", "sendStatistics", "sendSimpleStatistics", "sh0", "app_productionRelease"}, m32051k = 1, m32052mv = {2, 2, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class SoftrouterService extends VpnService implements InterfaceC12311nq2 {

    /* renamed from: j */
    public static final /* synthetic */ int f26608j = 0;

    /* renamed from: b */
    public ParcelFileDescriptor f26610b;

    /* renamed from: d */
    public Nq2 f26612d;

    /* renamed from: e */
    public final C11659jq2 f26613e;

    /* renamed from: f */
    public final C11985lq2 f26614f;

    /* renamed from: g */
    public final C11007fq2 f26615g;

    /* renamed from: h */
    public volatile ConnectivityManager f26616h;

    /* renamed from: i */
    public final C1465W4 f26617i;

    /* renamed from: a */
    public final Object f26609a = new Object();

    /* renamed from: c */
    public int f26611c = -1;

    public SoftrouterService() {
        C7473jU c7473jU = C8364wN.f59684g;
        if (c7473jU == null) {
            throw new IllegalStateException("KoinApplication has not been started");
        }
        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) c7473jU.f50020b).f15041e;
        JF1 jf1 = IF1.f6249a;
        this.f26613e = (C11659jq2) AbstractC0804Lz.m4589f(jf1, C11659jq2.class, c13052sM1, null, null);
        C7473jU c7473jU2 = C8364wN.f59684g;
        if (c7473jU2 == null) {
            throw new IllegalStateException("KoinApplication has not been started");
        }
        this.f26614f = (C11985lq2) AbstractC0804Lz.m4589f(jf1, C11985lq2.class, (C13052sM1) ((C1320Ts) c7473jU2.f50020b).f15041e, null, null);
        RunnableC10740eA1 runnableC10740eA1 = new RunnableC10740eA1(this, 13);
        C7473jU c7473jU3 = C8364wN.f59684g;
        if (c7473jU3 == null) {
            throw new IllegalStateException("KoinApplication has not been started");
        }
        C13052sM1 c13052sM12 = (C13052sM1) ((C1320Ts) c7473jU3.f50020b).f15041e;
        XD0 mo3768b = jf1.mo3768b(C11007fq2.class);
        c13052sM12.getClass();
        this.f26615g = (C11007fq2) c13052sM12.m34219a(mo3768b, new C13765wl1(2, AbstractC7626li.m32279Q0(new Object[]{runnableC10740eA1})), null);
        this.f26617i = new C1465W4(this, 3);
    }

    public static final native int init(String str);

    public static final native int initWithStats(String str);

    public static final native int isSoftrouterStarted();

    public static final native int setupLogger(String str, int i, int i2, String str2);

    public static final native void stopClient();

    /* renamed from: a */
    public final void m16022a() {
        synchronized (this.f26609a) {
            ParcelFileDescriptor parcelFileDescriptor = this.f26610b;
            if (parcelFileDescriptor != null) {
                Log.i("Softrouter service", "Close TUN fd=" + this.f26611c);
                try {
                    parcelFileDescriptor.close();
                } catch (Exception e) {
                    AbstractC6925S.m30751h("Softrouter service", "Exception when closing TUN interface: " + e);
                }
                this.f26610b = null;
            }
            this.f26611c = -1;
        }
    }

    /* renamed from: b */
    public final int m16023b(C12148mq2 c12148mq2) {
        int fd;
        AbstractC10379bz0.m10865q(c12148mq2, "config");
        Log.i("Softrouter service", "Opening TUN interface");
        Log.i("Softrouter service", "User appId: " + c12148mq2.f52778h);
        Log.i("Softrouter service", "User packages: " + AbstractC8207tz.m34802X0(c12148mq2.f52779i, ", ", null, null, null, 62));
        VpnService.Builder builder = new VpnService.Builder(this);
        for (String str : c12148mq2.f52779i) {
            try {
                AbstractC10379bz0.m10862n(builder.addAllowedApplication(str));
            } catch (PackageManager.NameNotFoundException e) {
                String str2 = "addAllowedApplication (" + str + ") error " + e;
                AbstractC6925S.m30751h("Softrouter service", str2);
                Utils.syslogX(str2);
            }
        }
        try {
            builder.setSession("app");
            builder.addAddress("10.7.7.2", 24).addRoute("0.0.0.0", 0);
            String str3 = c12148mq2.f52780j;
            if (str3 != null && !str3.equals("system")) {
                Iterator it = AbstractC13814x12.m35612X0(str3, new String[]{","}, 6).iterator();
                while (it.hasNext()) {
                    builder.addDnsServer(AbstractC13814x12.m35628n1((String) it.next()).toString());
                }
            }
            synchronized (this.f26609a) {
                try {
                    ParcelFileDescriptor establish = builder.establish();
                    this.f26610b = establish;
                    fd = establish != null ? establish.getFd() : -1;
                    this.f26611c = fd;
                } finally {
                }
            }
            this.f26613e.f50403a.mo6630b(new C11496iq2(3, null));
            return fd;
        } catch (Exception e2) {
            m16022a();
            AbstractC6925S.m30751h("Softrouter service", "openTunnel() error: " + e2);
            return -1;
        }
    }

    /* renamed from: c */
    public final int m16024c(int i, C12148mq2 c12148mq2) {
        AbstractC10379bz0.m10865q(c12148mq2, "config");
        return startClient(i, c12148mq2.f52780j, c12148mq2.f52771a, c12148mq2.f52772b, c12148mq2.f52773c, c12148mq2.f52778h, c12148mq2.f52774d, c12148mq2.f52775e, c12148mq2.f52776f, c12148mq2.f52777g, c12148mq2.f52782l, c12148mq2.f52783m, c12148mq2.f52784n, c12148mq2.f52785o, c12148mq2.f52786p, false);
    }

    /* renamed from: d */
    public final void m16025d() {
        ConnectivityManager connectivityManager = this.f26616h;
        if (connectivityManager == null) {
            return;
        }
        this.f26616h = null;
        try {
            connectivityManager.unregisterNetworkCallback(this.f26617i);
        } catch (Exception e) {
            AbstractC6925S.m30751h("Softrouter service", "Error unregistering network callback: " + e);
        }
    }

    public final native void initialize();

    @Override // android.app.Service
    public final void onCreate() {
        C7473jU c7473jU = C8364wN.f59684g;
        if (c7473jU == null) {
            throw new IllegalStateException("KoinApplication has not been started");
        }
        C13052sM1 c13052sM1 = (C13052sM1) ((C1320Ts) c7473jU.f50020b).f15041e;
        XD0 mo3768b = IF1.f6249a.mo3768b(Nq2.class);
        c13052sM1.getClass();
        this.f26612d = (Nq2) c13052sM1.m34219a(mo3768b, new C13765wl1(2, AbstractC7626li.m32279Q0(new Object[]{this})), null);
    }

    @Override // android.app.Service
    public final void onDestroy() {
        super.onDestroy();
        C11007fq2 c11007fq2 = this.f26615g;
        c11007fq2.f45235e.m31798h(null);
        AbstractC1676ZI.m8932k(c11007fq2.f45234d, null);
        Nq2 nq2 = this.f26612d;
        if (nq2 == null) {
            AbstractC10379bz0.m10851d0("sessionManager");
            throw null;
        }
        nq2.m5045g(C13129sq2.f57270a);
        try {
            stopForeground(true);
        } catch (Exception e) {
            AbstractC6925S.m30751h("Softrouter service", "Error stopping foreground: " + e);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        C12148mq2 c12148mq2;
        Object parcelableExtra;
        if (intent == null) {
            Log.i("Softrouter service", "Service restarted by system");
            return 1;
        }
        Log.i("Softrouter service", "service action " + intent.getAction());
        String action = intent.getAction();
        if (action != null) {
            int hashCode = action.hashCode();
            if (hashCode != -1492140199) {
                if (hashCode == 563651264 && action.equals("com.app.gamebooster.LANGUAGE_CHANGE")) {
                    Nq2 nq2 = this.f26612d;
                    if (nq2 != null) {
                        nq2.m5045g(C13455uq2.f58677a);
                        return 1;
                    }
                    AbstractC10379bz0.m10851d0("sessionManager");
                    throw null;
                }
            } else if (action.equals("com.app.gamebooster.STOP")) {
                Nq2 nq22 = this.f26612d;
                if (nq22 != null) {
                    nq22.m5045g(C13292tq2.f58021a);
                    return 2;
                }
                AbstractC10379bz0.m10851d0("sessionManager");
                throw null;
            }
        }
        if (Build.VERSION.SDK_INT >= 34) {
            parcelableExtra = intent.getParcelableExtra("com.app.gamebooster.SESSION_CONFIG", C12148mq2.class);
            c12148mq2 = (C12148mq2) parcelableExtra;
        } else {
            c12148mq2 = (C12148mq2) intent.getParcelableExtra("com.app.gamebooster.SESSION_CONFIG");
        }
        if (c12148mq2 == null) {
            AbstractC6925S.m30769z("Softrouter service", "Start requested without session parameters; ignoring.");
            return 1;
        }
        Nq2 nq23 = this.f26612d;
        if (nq23 != null) {
            nq23.m5045g(new C12966rq2(c12148mq2));
            return 1;
        }
        AbstractC10379bz0.m10851d0("sessionManager");
        throw null;
    }

    @Override // android.app.Service
    public final void onTaskRemoved(Intent intent) {
        Nq2 nq2 = this.f26612d;
        if (nq2 != null) {
            nq2.m5045g(C13292tq2.f58021a);
        } else {
            AbstractC10379bz0.m10851d0("sessionManager");
            throw null;
        }
    }

    public final native void sendSimpleStatistics();

    public final native void sendStatistics();

    public final native int startClient(int tunFd, String dnsServers, int jFinalServerId, int jRegionId, int jFinalServerContinent, int jAppId, int jPingType, int jPingExperiments, int jPingPackets, int jSimultaneousPing, int rateLimitPercent, boolean allowMultiBridgeRoute, int jTcpRoutes, int jUdpRoutes, String jProxyRules, boolean jStats);
}
