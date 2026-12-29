package com.ironsource;

import com.ironsource.InterfaceC5215o8;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerListener;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.O2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C3541O2 extends InterfaceC5215o8.a<ISDemandOnlyBannerListener> {

    /* renamed from: com.ironsource.O2$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f29055a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f29056b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyBannerListener f29057c;

        public a(String str, IronSourceError ironSourceError, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f29055a = str;
            this.f29056b = ironSourceError;
            this.f29057c = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3541O2.this.m23227a(this.f29055a, "onBannerAdLoadFailed() error = " + this.f29056b.getErrorMessage());
            this.f29057c.onBannerAdLoadFailed(this.f29055a, this.f29056b);
        }
    }

    /* renamed from: com.ironsource.O2$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f29059a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f29060b;

        public b(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f29059a = str;
            this.f29060b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3541O2.this.m23227a(this.f29059a, "onBannerAdLoaded()");
            this.f29060b.onBannerAdLoaded(this.f29059a);
        }
    }

    /* renamed from: com.ironsource.O2$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f29062a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f29063b;

        public c(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f29062a = str;
            this.f29063b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3541O2.this.m23227a(this.f29062a, "onBannerAdShown()");
            this.f29063b.onBannerAdShown(this.f29062a);
        }
    }

    /* renamed from: com.ironsource.O2$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f29065a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f29066b;

        public d(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f29065a = str;
            this.f29066b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3541O2.this.m23227a(this.f29065a, "onBannerAdClicked()");
            this.f29066b.onBannerAdClicked(this.f29065a);
        }
    }

    /* renamed from: com.ironsource.O2$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f29068a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyBannerListener f29069b;

        public e(String str, ISDemandOnlyBannerListener iSDemandOnlyBannerListener) {
            this.f29068a = str;
            this.f29069b = iSDemandOnlyBannerListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C3541O2.this.m23227a(this.f29068a, "onBannerAdLeftApplication()");
            this.f29069b.onBannerAdLeftApplication(this.f29068a);
        }
    }

    /* renamed from: a */
    public void m19222a(String str, IronSourceError ironSourceError) {
        ISDemandOnlyBannerListener m23225a = m23225a();
        m23226a(new a(str, ironSourceError, m23225a), m23225a != null);
    }

    /* renamed from: b */
    public void m19223b(String str) {
        ISDemandOnlyBannerListener m23225a = m23225a();
        m23226a(new e(str, m23225a), m23225a != null);
    }

    /* renamed from: c */
    public void m19224c(String str) {
        ISDemandOnlyBannerListener m23225a = m23225a();
        m23226a(new b(str, m23225a), m23225a != null);
    }

    /* renamed from: d */
    public void m19225d(String str) {
        ISDemandOnlyBannerListener m23225a = m23225a();
        m23226a(new c(str, m23225a), m23225a != null);
    }

    /* renamed from: a */
    public void m19221a(String str) {
        ISDemandOnlyBannerListener m23225a = m23225a();
        m23226a(new d(str, m23225a), m23225a != null);
    }
}
