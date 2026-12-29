package com.ironsource;

import com.ironsource.InterfaceC5215o8;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.logger.IronSourceError;

/* renamed from: com.ironsource.p8 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public class C5234p8 extends InterfaceC5215o8.a<ISDemandOnlyRewardedVideoListener> implements ISDemandOnlyRewardedVideoListener {

    /* renamed from: com.ironsource.p8$a */
    public class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36992a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f36993b;

        public a(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f36992a = str;
            this.f36993b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5234p8.this.m23227a(this.f36992a, "onRewardedVideoAdLoadSuccess()");
            this.f36993b.onRewardedVideoAdLoadSuccess(this.f36992a);
        }
    }

    /* renamed from: com.ironsource.p8$b */
    public class b implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36995a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f36996b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f36997c;

        public b(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f36995a = str;
            this.f36996b = ironSourceError;
            this.f36997c = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5234p8.this.m23227a(this.f36995a, "onRewardedVideoAdLoadFailed() error = " + this.f36996b.getErrorMessage());
            this.f36997c.onRewardedVideoAdLoadFailed(this.f36995a, this.f36996b);
        }
    }

    /* renamed from: com.ironsource.p8$c */
    public class c implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f36999a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f37000b;

        public c(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f36999a = str;
            this.f37000b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5234p8.this.m23227a(this.f36999a, "onRewardedVideoAdOpened()");
            this.f37000b.onRewardedVideoAdOpened(this.f36999a);
        }
    }

    /* renamed from: com.ironsource.p8$d */
    public class d implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37002a;

        /* renamed from: b */
        final /* synthetic */ IronSourceError f37003b;

        /* renamed from: c */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f37004c;

        public d(String str, IronSourceError ironSourceError, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f37002a = str;
            this.f37003b = ironSourceError;
            this.f37004c = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5234p8.this.m23227a(this.f37002a, "onRewardedVideoAdShowFailed() error = " + this.f37003b.getErrorMessage());
            this.f37004c.onRewardedVideoAdShowFailed(this.f37002a, this.f37003b);
        }
    }

    /* renamed from: com.ironsource.p8$e */
    public class e implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37006a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f37007b;

        public e(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f37006a = str;
            this.f37007b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5234p8.this.m23227a(this.f37006a, "onRewardedVideoAdClicked()");
            this.f37007b.onRewardedVideoAdClicked(this.f37006a);
        }
    }

    /* renamed from: com.ironsource.p8$f */
    public class f implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37009a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f37010b;

        public f(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f37009a = str;
            this.f37010b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5234p8.this.m23227a(this.f37009a, "onRewardedVideoAdRewarded()");
            this.f37010b.onRewardedVideoAdRewarded(this.f37009a);
        }
    }

    /* renamed from: com.ironsource.p8$g */
    public class g implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f37012a;

        /* renamed from: b */
        final /* synthetic */ ISDemandOnlyRewardedVideoListener f37013b;

        public g(String str, ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
            this.f37012a = str;
            this.f37013b = iSDemandOnlyRewardedVideoListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            C5234p8.this.m23227a(this.f37012a, "onRewardedVideoAdClosed()");
            this.f37013b.onRewardedVideoAdClosed(this.f37012a);
        }
    }

    public C5234p8(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        m23228b(iSDemandOnlyRewardedVideoListener);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClicked(String str) {
        ISDemandOnlyRewardedVideoListener m23225a = m23225a();
        m23226a(new e(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdClosed(String str) {
        ISDemandOnlyRewardedVideoListener m23225a = m23225a();
        m23226a(new g(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdLoadFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyRewardedVideoListener m23225a = m23225a();
        m23226a(new b(str, ironSourceError, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdLoadSuccess(String str) {
        ISDemandOnlyRewardedVideoListener m23225a = m23225a();
        m23226a(new a(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdOpened(String str) {
        ISDemandOnlyRewardedVideoListener m23225a = m23225a();
        m23226a(new c(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdRewarded(String str) {
        ISDemandOnlyRewardedVideoListener m23225a = m23225a();
        m23226a(new f(str, m23225a), m23225a != null);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener
    public void onRewardedVideoAdShowFailed(String str, IronSourceError ironSourceError) {
        ISDemandOnlyRewardedVideoListener m23225a = m23225a();
        m23226a(new d(str, ironSourceError, m23225a), m23225a != null);
    }

    public C5234p8() {
    }
}
