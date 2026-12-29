package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.P2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3559P2 extends C3326C3 {

    /* renamed from: d */
    private static final C3559P2 f29534d = new C3559P2();

    /* renamed from: b */
    private InterfaceC3656Ua f29535b = null;

    /* renamed from: c */
    private InterfaceC3656Ua f29536c = null;

    /* renamed from: com.ironsource.P2$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29537a;

        public a(AdInfo adInfo) {
            this.f29537a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29535b;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19853g(c3559p2.m17877a(this.f29537a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + C3559P2.this.m17877a(this.f29537a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29539a;

        public b(AdInfo adInfo) {
            this.f29539a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29536c;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19850d(c3559p2.m17877a(this.f29539a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C3559P2.this.m17877a(this.f29539a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29541a;

        public c(AdInfo adInfo) {
            this.f29541a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29535b;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19850d(c3559p2.m17877a(this.f29541a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C3559P2.this.m17877a(this.f29541a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29543a;

        public d(AdInfo adInfo) {
            this.f29543a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29536c;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19851e(c3559p2.m17877a(this.f29543a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + C3559P2.this.m17877a(this.f29543a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29545a;

        public e(AdInfo adInfo) {
            this.f29545a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29535b;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19851e(c3559p2.m17877a(this.f29545a));
                IronLog.CALLBACK.info("onAdLoaded() adInfo = " + C3559P2.this.m17877a(this.f29545a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f29547a;

        public f(IronSourceError ironSourceError) {
            this.f29547a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3656Ua interfaceC3656Ua = C3559P2.this.f29536c;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19849a(this.f29547a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f29547a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.P2$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f29549a;

        public g(IronSourceError ironSourceError) {
            this.f29549a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3656Ua interfaceC3656Ua = C3559P2.this.f29535b;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19849a(this.f29549a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f29549a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.P2$h */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29551a;

        public h(AdInfo adInfo) {
            this.f29551a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29536c;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19854h(c3559p2.m17877a(this.f29551a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + C3559P2.this.m17877a(this.f29551a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$i */
    public class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29553a;

        public i(AdInfo adInfo) {
            this.f29553a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29535b;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19854h(c3559p2.m17877a(this.f29553a));
                IronLog.CALLBACK.info("onAdScreenPresented() adInfo = " + C3559P2.this.m17877a(this.f29553a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$j */
    public class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29555a;

        public j(AdInfo adInfo) {
            this.f29555a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29536c;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19852f(c3559p2.m17877a(this.f29555a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + C3559P2.this.m17877a(this.f29555a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$k */
    public class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29557a;

        public k(AdInfo adInfo) {
            this.f29557a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29535b;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19852f(c3559p2.m17877a(this.f29557a));
                IronLog.CALLBACK.info("onAdScreenDismissed() adInfo = " + C3559P2.this.m17877a(this.f29557a));
            }
        }
    }

    /* renamed from: com.ironsource.P2$l */
    public class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f29559a;

        public l(AdInfo adInfo) {
            this.f29559a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3559P2 c3559p2 = C3559P2.this;
            InterfaceC3656Ua interfaceC3656Ua = c3559p2.f29536c;
            if (interfaceC3656Ua != null) {
                interfaceC3656Ua.mo19853g(c3559p2.m17877a(this.f29559a));
                IronLog.CALLBACK.info("onAdLeftApplication() adInfo = " + C3559P2.this.m17877a(this.f29559a));
            }
        }
    }

    private C3559P2() {
    }

    /* renamed from: a */
    public static C3559P2 m19272a() {
        return f29534d;
    }

    /* renamed from: d */
    public void m19301d(AdInfo adInfo) {
        if (this.f29536c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.f29535b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    /* renamed from: e */
    public void m19302e(AdInfo adInfo) {
        if (this.f29536c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.f29535b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    /* renamed from: f */
    public void m19303f(AdInfo adInfo) {
        if (this.f29536c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
        } else if (this.f29535b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
        }
    }

    /* renamed from: a */
    public void m19295a(InterfaceC3656Ua interfaceC3656Ua) {
        this.f29535b = interfaceC3656Ua;
    }

    /* renamed from: b */
    public void m19298b(InterfaceC3656Ua interfaceC3656Ua) {
        this.f29536c = interfaceC3656Ua;
    }

    /* renamed from: c */
    public void m19300c(AdInfo adInfo) {
        if (this.f29536c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f29535b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }

    /* renamed from: a */
    public void m19296a(IronSourceError ironSourceError) {
        if (this.f29536c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(ironSourceError));
        } else if (this.f29535b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(ironSourceError));
        }
    }

    /* renamed from: b */
    public InterfaceC3656Ua m19297b() {
        return this.f29535b;
    }

    /* renamed from: b */
    public void m19299b(AdInfo adInfo) {
        if (this.f29536c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(adInfo));
        } else if (this.f29535b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(adInfo));
        }
    }
}
