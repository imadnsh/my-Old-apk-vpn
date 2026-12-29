package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

/* renamed from: com.ironsource.ee */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4978ee extends C3326C3 {

    /* renamed from: d */
    private static final C4978ee f34939d = new C4978ee();

    /* renamed from: b */
    private InterfaceC3388Fb f34940b = null;

    /* renamed from: c */
    private InterfaceC3388Fb f34941c = null;

    /* renamed from: com.ironsource.ee$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f34942a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f34943b;

        public a(boolean z, AdInfo adInfo) {
            this.f34942a = z;
            this.f34943b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34940b;
            if (interfaceC3388Fb != null) {
                if (!this.f34942a) {
                    ((InterfaceC3406Gb) interfaceC3388Fb).mo18433a();
                    IronLog.CALLBACK.info("onAdUnavailable()");
                    return;
                }
                ((InterfaceC3406Gb) interfaceC3388Fb).mo18434d(c4978ee.m17877a(this.f34943b));
                IronLog.CALLBACK.info("onAdAvailable() adInfo = " + C4978ee.this.m17877a(this.f34943b));
            }
        }
    }

    /* renamed from: com.ironsource.ee$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3336Cd f34945a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f34946b;

        public b(C3336Cd c3336Cd, AdInfo adInfo) {
            this.f34945a = c3336Cd;
            this.f34946b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34941c;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18361b(this.f34945a, c4978ee.m17877a(this.f34946b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f34945a + ", adInfo = " + C4978ee.this.m17877a(this.f34946b));
            }
        }
    }

    /* renamed from: com.ironsource.ee$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3336Cd f34948a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f34949b;

        public c(C3336Cd c3336Cd, AdInfo adInfo) {
            this.f34948a = c3336Cd;
            this.f34949b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34940b;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18361b(this.f34948a, c4978ee.m17877a(this.f34949b));
                IronLog.CALLBACK.info("onAdRewarded() placement = " + this.f34948a + ", adInfo = " + C4978ee.this.m17877a(this.f34949b));
            }
        }
    }

    /* renamed from: com.ironsource.ee$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f34951a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f34952b;

        public d(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f34951a = ironSourceError;
            this.f34952b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34941c;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18360a(this.f34951a, c4978ee.m17877a(this.f34952b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C4978ee.this.m17877a(this.f34952b) + ", error = " + this.f34951a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.ee$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f34954a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f34955b;

        public e(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f34954a = ironSourceError;
            this.f34955b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34940b;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18360a(this.f34954a, c4978ee.m17877a(this.f34955b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C4978ee.this.m17877a(this.f34955b) + ", error = " + this.f34954a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.ee$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3336Cd f34957a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f34958b;

        public f(C3336Cd c3336Cd, AdInfo adInfo) {
            this.f34957a = c3336Cd;
            this.f34958b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34941c;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18359a(this.f34957a, c4978ee.m17877a(this.f34958b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f34957a + ", adInfo = " + C4978ee.this.m17877a(this.f34958b));
            }
        }
    }

    /* renamed from: com.ironsource.ee$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ C3336Cd f34960a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f34961b;

        public g(C3336Cd c3336Cd, AdInfo adInfo) {
            this.f34960a = c3336Cd;
            this.f34961b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34940b;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18359a(this.f34960a, c4978ee.m17877a(this.f34961b));
                IronLog.CALLBACK.info("onAdClicked() placement = " + this.f34960a + ", adInfo = " + C4978ee.this.m17877a(this.f34961b));
            }
        }
    }

    /* renamed from: com.ironsource.ee$h */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f34963a;

        public h(AdInfo adInfo) {
            this.f34963a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34941c;
            if (interfaceC3388Fb != null) {
                ((InterfaceC3424Hb) interfaceC3388Fb).mo18533a(c4978ee.m17877a(this.f34963a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C4978ee.this.m17877a(this.f34963a));
            }
        }
    }

    /* renamed from: com.ironsource.ee$i */
    public class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f34965a;

        public i(AdInfo adInfo) {
            this.f34965a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34940b;
            if (interfaceC3388Fb != null) {
                ((InterfaceC3424Hb) interfaceC3388Fb).mo18533a(c4978ee.m17877a(this.f34965a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C4978ee.this.m17877a(this.f34965a));
            }
        }
    }

    /* renamed from: com.ironsource.ee$j */
    public class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f34967a;

        public j(IronSourceError ironSourceError) {
            this.f34967a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3388Fb interfaceC3388Fb = C4978ee.this.f34941c;
            if (interfaceC3388Fb != null) {
                ((InterfaceC3424Hb) interfaceC3388Fb).mo18534a(this.f34967a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f34967a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.ee$k */
    public class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f34969a;

        public k(IronSourceError ironSourceError) {
            this.f34969a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC3388Fb interfaceC3388Fb = C4978ee.this.f34940b;
            if (interfaceC3388Fb != null) {
                ((InterfaceC3424Hb) interfaceC3388Fb).mo18534a(this.f34969a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f34969a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.ee$l */
    public class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f34971a;

        public l(AdInfo adInfo) {
            this.f34971a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34941c;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18363c(c4978ee.m17877a(this.f34971a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C4978ee.this.m17877a(this.f34971a));
            }
        }
    }

    /* renamed from: com.ironsource.ee$m */
    public class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f34973a;

        public m(AdInfo adInfo) {
            this.f34973a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34940b;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18363c(c4978ee.m17877a(this.f34973a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C4978ee.this.m17877a(this.f34973a));
            }
        }
    }

    /* renamed from: com.ironsource.ee$n */
    public class n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f34975a;

        public n(AdInfo adInfo) {
            this.f34975a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34941c;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18362b(c4978ee.m17877a(this.f34975a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C4978ee.this.m17877a(this.f34975a));
            }
        }
    }

    /* renamed from: com.ironsource.ee$o */
    public class o implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f34977a;

        public o(AdInfo adInfo) {
            this.f34977a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34940b;
            if (interfaceC3388Fb != null) {
                interfaceC3388Fb.mo18362b(c4978ee.m17877a(this.f34977a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C4978ee.this.m17877a(this.f34977a));
            }
        }
    }

    /* renamed from: com.ironsource.ee$p */
    public class p implements Runnable {

        /* renamed from: a */
        final /* synthetic */ boolean f34979a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f34980b;

        public p(boolean z, AdInfo adInfo) {
            this.f34979a = z;
            this.f34980b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4978ee c4978ee = C4978ee.this;
            InterfaceC3388Fb interfaceC3388Fb = c4978ee.f34941c;
            if (interfaceC3388Fb != null) {
                if (!this.f34979a) {
                    ((InterfaceC3406Gb) interfaceC3388Fb).mo18433a();
                    IronLog.CALLBACK.info("onAdUnavailable()");
                    return;
                }
                ((InterfaceC3406Gb) interfaceC3388Fb).mo18434d(c4978ee.m17877a(this.f34980b));
                IronLog.CALLBACK.info("onAdAvailable() adInfo = " + C4978ee.this.m17877a(this.f34980b));
            }
        }
    }

    private C4978ee() {
    }

    /* renamed from: a */
    public static C4978ee m21604a() {
        return f34939d;
    }

    /* renamed from: b */
    public void m21639b() {
    }

    /* renamed from: c */
    public void m21643c() {
    }

    /* renamed from: d */
    public void m21645d(AdInfo adInfo) {
        if (this.f34941c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(adInfo));
            return;
        }
        InterfaceC3388Fb interfaceC3388Fb = this.f34940b;
        if (interfaceC3388Fb == null || !(interfaceC3388Fb instanceof InterfaceC3424Hb)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(adInfo));
    }

    /* renamed from: a */
    public void m21635a(InterfaceC3388Fb interfaceC3388Fb) {
        this.f34940b = interfaceC3388Fb;
    }

    /* renamed from: a */
    public void m21636a(IronSourceError ironSourceError) {
        if (this.f34941c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(ironSourceError));
            return;
        }
        InterfaceC3388Fb interfaceC3388Fb = this.f34940b;
        if (interfaceC3388Fb == null || !(interfaceC3388Fb instanceof InterfaceC3424Hb)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(ironSourceError));
    }

    /* renamed from: b */
    public void m21641b(InterfaceC3388Fb interfaceC3388Fb) {
        this.f34941c = interfaceC3388Fb;
    }

    /* renamed from: c */
    public void m21644c(AdInfo adInfo) {
        if (this.f34941c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f34940b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    /* renamed from: b */
    public void m21642b(AdInfo adInfo) {
        if (this.f34941c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f34940b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new o(adInfo));
        }
    }

    /* renamed from: a */
    public void m21638a(boolean z, AdInfo adInfo) {
        if (this.f34941c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new p(z, adInfo));
            return;
        }
        InterfaceC3388Fb interfaceC3388Fb = this.f34940b;
        if (interfaceC3388Fb == null || !(interfaceC3388Fb instanceof InterfaceC3406Gb)) {
            return;
        }
        IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(z, adInfo));
    }

    /* renamed from: b */
    public void m21640b(C3336Cd c3336Cd, AdInfo adInfo) {
        if (this.f34941c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(c3336Cd, adInfo));
        } else if (this.f34940b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(c3336Cd, adInfo));
        }
    }

    /* renamed from: a */
    public void m21637a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f34941c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(ironSourceError, adInfo));
        } else if (this.f34940b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(ironSourceError, adInfo));
        }
    }

    /* renamed from: a */
    public void m21634a(C3336Cd c3336Cd, AdInfo adInfo) {
        if (this.f34941c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(c3336Cd, adInfo));
        } else if (this.f34940b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(c3336Cd, adInfo));
        }
    }

    /* renamed from: a */
    private void m21606a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }
}
