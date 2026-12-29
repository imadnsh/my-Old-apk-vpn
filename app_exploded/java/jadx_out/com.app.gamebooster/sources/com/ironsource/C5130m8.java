package com.ironsource;

import com.ironsource.InterfaceC5215o8;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.m8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5130m8 extends InterfaceC5215o8.a<ISDemandOnlyInterstitialListener> implements ISDemandOnlyInterstitialListener {

    /* renamed from: com.ironsource.m8$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36090a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f36091b;

        public a(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f36090a = str;
            this.f36091b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5130m8.this.m23227a(this.f36090a, "onInterstitialAdReady()");
            this.f36091b.onInterstitialAdReady(this.f36090a);
        }
    }

    /* renamed from: com.ironsource.m8$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36093a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f36094b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyInterstitialListener f36095c;

        public b(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f36093a = str;
            this.f36094b = ironSourceError;
            this.f36095c = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5130m8.this.m23227a(this.f36093a, "onInterstitialAdLoadFailed() error = " + this.f36094b.getErrorMessage());
            this.f36095c.onInterstitialAdLoadFailed(this.f36093a, this.f36094b);
        }
    }

    /* renamed from: com.ironsource.m8$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36097a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f36098b;

        public c(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f36097a = str;
            this.f36098b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5130m8.this.m23227a(this.f36097a, "onInterstitialAdOpened()");
            this.f36098b.onInterstitialAdOpened(this.f36097a);
        }
    }

    /* renamed from: com.ironsource.m8$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36100a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f36101b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyInterstitialListener f36102c;

        public d(String str, IronSourceError ironSourceError, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f36100a = str;
            this.f36101b = ironSourceError;
            this.f36102c = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5130m8.this.m23227a(this.f36100a, "onInterstitialAdShowFailed() error = " + this.f36101b.getErrorMessage());
            this.f36102c.onInterstitialAdShowFailed(this.f36100a, this.f36101b);
        }
    }

    /* renamed from: com.ironsource.m8$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36104a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f36105b;

        public e(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f36104a = str;
            this.f36105b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5130m8.this.m23227a(this.f36104a, "onInterstitialAdClicked()");
            this.f36105b.onInterstitialAdClicked(this.f36104a);
        }
    }

    /* renamed from: com.ironsource.m8$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36107a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyInterstitialListener f36108b;

        public f(String str, ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
            this.f36107a = str;
            this.f36108b = iSDemandOnlyInterstitialListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5130m8.this.m23227a(this.f36107a, "onInterstitialAdClosed()");
            this.f36108b.onInterstitialAdClosed(this.f36107a);
        }
    }

    public C5130m8(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        m23228b(iSDemandOnlyInterstitialListener);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdClicked(String str) {
        ISDemandOnlyInterstitialListener m23225a = m23225a();
        m23226a(new e(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdClosed(String str) {
        ISDemandOnlyInterstitialListener m23225a = m23225a();
        m23226a(new f(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdLoadFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyInterstitialListener m23225a = m23225a();
        m23226a(new b(str, ironSourceError, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdOpened(String str) {
        ISDemandOnlyInterstitialListener m23225a = m23225a();
        m23226a(new c(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdReady(String str) {
        ISDemandOnlyInterstitialListener m23225a = m23225a();
        m23226a(new a(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener
    public void onInterstitialAdShowFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyInterstitialListener m23225a = m23225a();
        m23226a(new d(str, ironSourceError, m23225a), m23225a != null);
    }

    public C5130m8() {
    }
}
