package com.ironsource;

import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;

/* renamed from: com.ironsource.t8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public class C5345t8 extends C3326C3 {

    /* renamed from: d */
    private static final C5345t8 f37884d = new C5345t8();

    /* renamed from: b */
    private InterfaceC5348tb f37885b = null;

    /* renamed from: c */
    private InterfaceC5348tb f37886c = null;

    /* renamed from: com.ironsource.t8$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37887a;

        public a(AdInfo adInfo) {
            this.f37887a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37885b;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23363e(c5345t8.m17877a(this.f37887a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + C5345t8.this.m17877a(this.f37887a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f37889a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f37890b;

        public b(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f37889a = ironSourceError;
            this.f37890b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37886c;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23359a(this.f37889a, c5345t8.m17877a(this.f37890b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C5345t8.this.m17877a(this.f37890b) + ", error = " + this.f37889a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.t8$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f37892a;

        /* renamed from: b */
        final /* synthetic */ AdInfo f37893b;

        public c(IronSourceError ironSourceError, AdInfo adInfo) {
            this.f37892a = ironSourceError;
            this.f37893b = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37885b;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23359a(this.f37892a, c5345t8.m17877a(this.f37893b));
                IronLog.CALLBACK.info("onAdShowFailed() adInfo = " + C5345t8.this.m17877a(this.f37893b) + ", error = " + this.f37892a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.t8$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37895a;

        public d(AdInfo adInfo) {
            this.f37895a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37886c;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23362d(c5345t8.m17877a(this.f37895a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C5345t8.this.m17877a(this.f37895a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37897a;

        public e(AdInfo adInfo) {
            this.f37897a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37885b;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23362d(c5345t8.m17877a(this.f37897a));
                IronLog.CALLBACK.info("onAdClicked() adInfo = " + C5345t8.this.m17877a(this.f37897a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37899a;

        public f(AdInfo adInfo) {
            this.f37899a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37886c;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23357a(c5345t8.m17877a(this.f37899a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C5345t8.this.m17877a(this.f37899a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37901a;

        public g(AdInfo adInfo) {
            this.f37901a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37885b;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23357a(c5345t8.m17877a(this.f37901a));
                IronLog.CALLBACK.info("onAdReady() adInfo = " + C5345t8.this.m17877a(this.f37901a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$h */
    public class h implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f37903a;

        public h(IronSourceError ironSourceError) {
            this.f37903a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5348tb interfaceC5348tb = C5345t8.this.f37886c;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23358a(this.f37903a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f37903a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.t8$i */
    public class i implements Runnable {

        /* renamed from: a */
        final /* synthetic */ IronSourceError f37905a;

        public i(IronSourceError ironSourceError) {
            this.f37905a = ironSourceError;
        }

        @Override // java.lang.Runnable
        public void run() {
            InterfaceC5348tb interfaceC5348tb = C5345t8.this.f37885b;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23358a(this.f37905a);
                IronLog.CALLBACK.info("onAdLoadFailed() error = " + this.f37905a.getErrorMessage());
            }
        }
    }

    /* renamed from: com.ironsource.t8$j */
    public class j implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37907a;

        public j(AdInfo adInfo) {
            this.f37907a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37886c;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23361c(c5345t8.m17877a(this.f37907a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C5345t8.this.m17877a(this.f37907a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$k */
    public class k implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37909a;

        public k(AdInfo adInfo) {
            this.f37909a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37885b;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23361c(c5345t8.m17877a(this.f37909a));
                IronLog.CALLBACK.info("onAdOpened() adInfo = " + C5345t8.this.m17877a(this.f37909a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$l */
    public class l implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37911a;

        public l(AdInfo adInfo) {
            this.f37911a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37886c;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23360b(c5345t8.m17877a(this.f37911a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C5345t8.this.m17877a(this.f37911a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$m */
    public class m implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37913a;

        public m(AdInfo adInfo) {
            this.f37913a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37885b;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23360b(c5345t8.m17877a(this.f37913a));
                IronLog.CALLBACK.info("onAdClosed() adInfo = " + C5345t8.this.m17877a(this.f37913a));
            }
        }
    }

    /* renamed from: com.ironsource.t8$n */
    public class n implements Runnable {

        /* renamed from: a */
        final /* synthetic */ AdInfo f37915a;

        public n(AdInfo adInfo) {
            this.f37915a = adInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5345t8 c5345t8 = C5345t8.this;
            InterfaceC5348tb interfaceC5348tb = c5345t8.f37886c;
            if (interfaceC5348tb != null) {
                interfaceC5348tb.mo23363e(c5345t8.m17877a(this.f37915a));
                IronLog.CALLBACK.info("onAdShowSucceeded() adInfo = " + C5345t8.this.m17877a(this.f37915a));
            }
        }
    }

    private C5345t8() {
    }

    /* renamed from: a */
    public static synchronized C5345t8 m24245a() {
        C5345t8 c5345t8;
        synchronized (C5345t8.class) {
            c5345t8 = f37884d;
        }
        return c5345t8;
    }

    /* renamed from: d */
    public void m24278d(AdInfo adInfo) {
        if (this.f37886c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new j(adInfo));
        } else if (this.f37885b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new k(adInfo));
        }
    }

    /* renamed from: e */
    public void m24279e(AdInfo adInfo) {
        if (this.f37886c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new f(adInfo));
        } else if (this.f37885b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new g(adInfo));
        }
    }

    /* renamed from: f */
    public void m24280f(AdInfo adInfo) {
        if (this.f37886c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new n(adInfo));
        } else if (this.f37885b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new a(adInfo));
        }
    }

    /* renamed from: a */
    public synchronized void m24274a(InterfaceC5348tb interfaceC5348tb) {
        this.f37885b = interfaceC5348tb;
    }

    /* renamed from: b */
    public synchronized void m24276b(InterfaceC5348tb interfaceC5348tb) {
        this.f37886c = interfaceC5348tb;
    }

    /* renamed from: c */
    public void m24277c(AdInfo adInfo) {
        if (this.f37886c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new l(adInfo));
        } else if (this.f37885b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new m(adInfo));
        }
    }

    /* renamed from: a */
    public void m24272a(IronSourceError ironSourceError) {
        if (this.f37886c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new h(ironSourceError));
        } else if (this.f37885b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new i(ironSourceError));
        }
    }

    /* renamed from: b */
    public void m24275b(AdInfo adInfo) {
        if (this.f37886c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new d(adInfo));
        } else if (this.f37885b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new e(adInfo));
        }
    }

    /* renamed from: a */
    public void m24273a(IronSourceError ironSourceError, AdInfo adInfo) {
        if (this.f37886c != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new b(ironSourceError, adInfo));
        } else if (this.f37885b != null) {
            IronSourceThreadManager.INSTANCE.postOnUiThreadTask(new c(ironSourceError, adInfo));
        }
    }

    /* renamed from: a */
    private void m24246a(String str) {
        IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.CALLBACK, str, 1);
    }
}
