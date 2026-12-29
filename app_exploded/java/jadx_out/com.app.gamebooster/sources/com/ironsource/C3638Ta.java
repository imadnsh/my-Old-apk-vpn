package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ironsource.C5126m4;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.sdk.mediation.C5329R;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.impression.LevelPlayImpressionDataListener;
import java.util.UUID;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC6490eM;
import p000.C12235nN0;
import p000.C12400oN0;
import p000.C12564pN0;
import p000.EnumC12072mN0;
import p000.InterfaceC12727qN0;
import p000.QI1;
import p000.RunnableC10073a52;
import p000.RunnableC12808qs1;
import p000.X42;
import p000.Y42;
import p000.Z42;

/* renamed from: com.ironsource.Ta */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3638Ta implements InterfaceC3594R2 {

    /* renamed from: o */
    public static final a f29912o = new a(null);

    /* renamed from: a */
    private final UUID f29913a;

    /* renamed from: b */
    private final String f29914b;

    /* renamed from: c */
    private final C5191n3 f29915c;

    /* renamed from: d */
    private final C12564pN0 f29916d;

    /* renamed from: e */
    private final C5413x0 f29917e;

    /* renamed from: f */
    private final C5235p9 f29918f;

    /* renamed from: g */
    private final InterfaceC5033h9 f29919g;

    /* renamed from: h */
    private final LevelPlayAdSize f29920h;

    /* renamed from: i */
    private InterfaceC12727qN0 f29921i;

    /* renamed from: j */
    private final String f29922j;

    /* renamed from: k */
    private C3585Qa f29923k;

    /* renamed from: l */
    private Boolean f29924l;

    /* renamed from: m */
    private C3336Cd f29925m;

    /* renamed from: n */
    private boolean f29926n;

    /* renamed from: com.ironsource.Ta$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Pair<String, C12564pN0> m19772a(Context context, AttributeSet attributeSet) {
            AbstractC10379bz0.m10865q(context, "context");
            String str = "";
            LevelPlayAdSize levelPlayAdSize = null;
            if (attributeSet == null) {
                return new Pair<>("", new C12564pN0(null, null));
            }
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, C5329R.styleable.LevelPlayBannerAdView);
            AbstractC10379bz0.m10864p(obtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                Double valueOf = obtainStyledAttributes.hasValue(C5329R.styleable.LevelPlayBannerAdView_bidFloor) ? Double.valueOf(obtainStyledAttributes.getFloat(C5329R.styleable.LevelPlayBannerAdView_bidFloor, -1.0f)) : null;
                String string = obtainStyledAttributes.getString(C5329R.styleable.LevelPlayBannerAdView_adSize);
                if (string != null) {
                    levelPlayAdSize = AbstractC6490eM.m29092v(string);
                    AbstractC10379bz0.m10865q(levelPlayAdSize, C5126m4.i.f35945R);
                }
                String string2 = obtainStyledAttributes.getString(C5329R.styleable.LevelPlayBannerAdView_adUnitId);
                if (string2 != null) {
                    str = string2;
                }
                Pair<String, C12564pN0> pair = new Pair<>(str, new C12564pN0(levelPlayAdSize, valueOf));
                obtainStyledAttributes.recycle();
                return pair;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        }

        private a() {
        }
    }

    public C3638Ta(UUID uuid, String str, C5191n3 c5191n3, C12564pN0 c12564pN0, C5413x0 c5413x0, C5235p9 c5235p9) {
        AbstractC10379bz0.m10865q(uuid, "adId");
        AbstractC10379bz0.m10865q(str, "adUnitId");
        AbstractC10379bz0.m10865q(c5191n3, "bannerContainer");
        AbstractC10379bz0.m10865q(c12564pN0, "config");
        AbstractC10379bz0.m10865q(c5413x0, "adTools");
        AbstractC10379bz0.m10865q(c5235p9, "impressionDataListenerHolder");
        this.f29913a = uuid;
        this.f29914b = str;
        this.f29915c = c5191n3;
        this.f29916d = c12564pN0;
        this.f29917e = c5413x0;
        this.f29918f = c5235p9;
        this.f29919g = C4957dc.f34873x.m21537d().mo20248D();
        LevelPlayAdSize levelPlayAdSize = c12564pN0.f54783a;
        this.f29920h = levelPlayAdSize == null ? LevelPlayAdSize.BANNER : levelPlayAdSize;
        this.f29922j = "";
        c5413x0.m18872a(new X42(this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19728a(C3638Ta c3638Ta) {
        c3638Ta.f29917e.m24638f().m19305a(new C5187n(IronSource.EnumC5137a.BANNER, c3638Ta.f29913a, c3638Ta.f29914b));
        Double d = c3638Ta.f29916d.f54784b;
        if (d != null) {
            c3638Ta.f29917e.m24638f().m19311f().m23412a(d.doubleValue());
        }
    }

    /* renamed from: b */
    public final void m19763b() {
        IronLog.API.info("LevelPlayBannerAdView.destroyBanner()");
        this.f29917e.m18872a(new X42(this, 0));
    }

    /* renamed from: c */
    public final UUID m19764c() {
        return this.f29913a;
    }

    /* renamed from: d */
    public final LevelPlayAdSize m19765d() {
        return this.f29920h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m19739c(C3638Ta c3638Ta) {
        c3638Ta.f29915c.removeAllViews();
        ViewParent parent = c3638Ta.f29915c.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(c3638Ta.f29915c);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m19741d(C3638Ta c3638Ta) {
        if (c3638Ta.f29926n) {
            IronLog.INTERNAL.warning(C5413x0.m24624a(c3638Ta.f29917e, "Banner load already called", (String) null, 2, (Object) null));
            return;
        }
        c3638Ta.f29926n = true;
        if (c3638Ta.m19748h()) {
            C3585Qa m19727a = c3638Ta.m19727a();
            c3638Ta.f29923k = m19727a;
            Boolean bool = c3638Ta.f29924l;
            if (bool != null) {
                if (bool.booleanValue()) {
                    m19727a.m19392f();
                } else {
                    m19727a.m19390d();
                }
            }
            m19727a.m19388b();
        }
    }

    /* renamed from: h */
    private final boolean m19748h() {
        if (this.f29914b.length() == 0) {
            String uuid = this.f29913a.toString();
            AbstractC10379bz0.m10864p(uuid, "toString(...)");
            mo19431a(new C12235nN0(624, uuid, this.f29914b, "Ad unit ID should be specified"));
            return false;
        }
        if (!this.f29917e.m18878a()) {
            String uuid2 = this.f29913a.toString();
            AbstractC10379bz0.m10864p(uuid2, "toString(...)");
            mo19431a(new C12235nN0(625, uuid2, this.f29914b, "load must be called after init success callback"));
            return false;
        }
        C5133mb mo18648a = C4957dc.f34873x.m21537d().mo20257f().mo18648a();
        if (mo18648a != null && mo18648a.m22423a(this.f29914b, EnumC12072mN0.f52440b)) {
            return true;
        }
        InterfaceC12727qN0 interfaceC12727qN0 = this.f29921i;
        if (interfaceC12727qN0 != null) {
            String uuid3 = this.f29913a.toString();
            AbstractC10379bz0.m10864p(uuid3, "toString(...)");
            interfaceC12727qN0.onAdLoadFailed(new C12235nN0(626, uuid3, this.f29914b, "Invalid ad unit id"));
        }
        return false;
    }

    /* renamed from: e */
    public final String m19766e() {
        return this.f29914b;
    }

    /* renamed from: f */
    public final InterfaceC12727qN0 m19767f() {
        return this.f29921i;
    }

    /* renamed from: g */
    public final String m19768g() {
        return this.f29922j;
    }

    /* renamed from: i */
    public final void m19769i() {
        IronLog.API.info("LevelPlayBannerAdView.loadAd()");
        this.f29917e.m18872a(new X42(this, 1));
    }

    /* renamed from: j */
    public final void m19770j() {
        IronLog.API.info("LevelPlayBannerAdView.pauseAutoRefresh()");
        C3585Qa c3585Qa = this.f29923k;
        if (c3585Qa != null) {
            this.f29917e.m18872a(new Y42(this, c3585Qa, 1));
        } else {
            this.f29924l = Boolean.FALSE;
        }
    }

    /* renamed from: k */
    public final void m19771k() {
        IronLog.API.info("LevelPlayBannerAdView.resumeAutoRefresh()");
        C3585Qa c3585Qa = this.f29923k;
        if (c3585Qa != null) {
            this.f29917e.m18872a(new Y42(this, c3585Qa, 0));
        } else {
            this.f29924l = Boolean.TRUE;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m19736b(C3638Ta c3638Ta) {
        if (!c3638Ta.f29926n) {
            IronLog.INTERNAL.warning(C5413x0.m24624a(c3638Ta.f29917e, "Banner not loaded", (String) null, 2, (Object) null));
            return;
        }
        if (c3638Ta.f29923k == null) {
            IronLog.INTERNAL.warning(C5413x0.m24624a(c3638Ta.f29917e, "Banner already destroyed", (String) null, 2, (Object) null));
            return;
        }
        C3478Kb.m18865a(c3638Ta.f29917e, new X42(c3638Ta, 2), 0L, 2, null);
        C3585Qa c3585Qa = c3638Ta.f29923k;
        if (c3585Qa != null) {
            c3585Qa.m19389c();
        }
        c3638Ta.f29923k = null;
        c3638Ta.f29924l = null;
        c3638Ta.f29921i = null;
        c3638Ta.f29918f.m23405b();
    }

    @Override // com.ironsource.InterfaceC3594R2
    /* renamed from: e */
    public void mo19438e(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29917e.m18883b(new Z42(c12400oN0, this, 2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m19740c(C12400oN0 c12400oN0, C3638Ta c3638Ta) {
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLeftApplication() adInfo: " + c12400oN0);
        InterfaceC12727qN0 interfaceC12727qN0 = c3638Ta.f29921i;
        if (interfaceC12727qN0 != null) {
            interfaceC12727qN0.onAdLeftApplication(c12400oN0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m19744e(C12400oN0 c12400oN0, C3638Ta c3638Ta) {
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdScreenPresented() adInfo: " + c12400oN0);
        InterfaceC12727qN0 interfaceC12727qN0 = c3638Ta.f29921i;
        if (interfaceC12727qN0 != null) {
            interfaceC12727qN0.onAdExpanded(c12400oN0);
        }
    }

    /* renamed from: a */
    public final void m19762a(InterfaceC12727qN0 interfaceC12727qN0) {
        IronLog.API.info("LevelPlayBannerAdView.setBannerListener()");
        this.f29917e.m18872a(new QI1(17, this, interfaceC12727qN0));
    }

    @Override // com.ironsource.InterfaceC3594R2
    /* renamed from: c */
    public void mo19436c(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29917e.m18883b(new Z42(c12400oN0, this, 3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19731a(C3638Ta c3638Ta, InterfaceC12727qN0 interfaceC12727qN0) {
        c3638Ta.f29921i = interfaceC12727qN0;
    }

    /* renamed from: a */
    public final void m19761a(LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        IronLog.API.info("LevelPlayBannerAdView.setImpressionDataListener()");
        this.f29917e.m18872a(new QI1(16, this, levelPlayImpressionDataListener));
    }

    @Override // com.ironsource.InterfaceC3594R2
    /* renamed from: d */
    public void mo19437d(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29917e.m18883b(new Z42(c12400oN0, this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19730a(C3638Ta c3638Ta, LevelPlayImpressionDataListener levelPlayImpressionDataListener) {
        c3638Ta.f29918f.m23403a(levelPlayImpressionDataListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m19742d(C12400oN0 c12400oN0, C3638Ta c3638Ta) {
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdScreenDismissed() adInfo: " + c12400oN0);
        InterfaceC12727qN0 interfaceC12727qN0 = c3638Ta.f29921i;
        if (interfaceC12727qN0 != null) {
            interfaceC12727qN0.onAdCollapsed(c12400oN0);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ C3638Ta(java.util.UUID r2, java.lang.String r3, com.ironsource.C5191n3 r4, p000.C12564pN0 r5, com.ironsource.C5413x0 r6, com.ironsource.C5235p9 r7, int r8, kotlin.jvm.internal.DefaultConstructorMarker r9) {
        /*
            r1 = this;
            r9 = r8 & 1
            if (r9 == 0) goto La
            com.ironsource.L7 r2 = com.ironsource.C3492L7.f28882a
            java.util.UUID r2 = r2.m18945a()
        La:
            r9 = r8 & 16
            if (r9 == 0) goto L17
            com.ironsource.x0 r6 = new com.ironsource.x0
            com.ironsource.mediationsdk.IronSource$a r9 = com.ironsource.mediationsdk.IronSource.EnumC5137a.BANNER
            com.ironsource.M0$b r0 = com.ironsource.C3503M0.b.MEDIATION
            r6.<init>(r9, r0)
        L17:
            r8 = r8 & 32
            if (r8 == 0) goto L20
            com.ironsource.p9 r7 = new com.ironsource.p9
            r7.<init>(r6)
        L20:
            r8 = r6
            r9 = r7
            r6 = r4
            r7 = r5
            r4 = r2
            r5 = r3
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.C3638Ta.<init>(java.util.UUID, java.lang.String, com.ironsource.n3, pN0, com.ironsource.x0, com.ironsource.p9, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19729a(C3638Ta c3638Ta, C3585Qa c3585Qa) {
        c3638Ta.f29917e.m24638f().m19311f().m23416b();
        c3585Qa.m19390d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m19737b(C3638Ta c3638Ta, C3585Qa c3585Qa) {
        c3638Ta.f29917e.m24638f().m19311f().m23417c();
        c3585Qa.m19392f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @InterfaceC3460Jb
    /* renamed from: a */
    private final C3585Qa m19727a() {
        this.f29925m = this.f29917e.m24625a(this.f29922j);
        Context context = this.f29915c.getContext();
        if (context instanceof Activity) {
            ContextProvider.getInstance().updateActivity((Activity) context);
        }
        UUID uuid = this.f29913a;
        String str = this.f29914b;
        C3336Cd c3336Cd = this.f29925m;
        if (c3336Cd != null) {
            C3757a3 c3757a3 = new C3757a3(uuid, str, c3336Cd, this.f29920h, null, null, this.f29919g.mo21909a(), this.f29916d.f54784b, 48, null);
            this.f29917e.m24638f().m19305a(new C3467K0(this.f29917e, c3757a3, null, 4, 0 == true ? 1 : 0));
            ISBannerSize m24627a = this.f29917e.m24627a(c3757a3.m20407i());
            C3562P5 m24638f = this.f29917e.m24638f();
            C5413x0 c5413x0 = this.f29917e;
            C3336Cd c3336Cd2 = this.f29925m;
            if (c3336Cd2 != null) {
                m24638f.m19305a(new C5229p3(c5413x0, m24627a, c3336Cd2.m18020c()));
                return new C3585Qa(this, this.f29917e, c3757a3, this.f29915c, this.f29918f);
            }
            AbstractC10379bz0.m10851d0("bannerPlacement");
            throw null;
        }
        AbstractC10379bz0.m10851d0("bannerPlacement");
        throw null;
    }

    @Override // com.ironsource.InterfaceC3594R2
    /* renamed from: b */
    public void mo19435b(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29917e.m18883b(new Z42(c12400oN0, this, 4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final void m19738b(C12400oN0 c12400oN0, C3638Ta c3638Ta) {
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdDisplayed() adInfo: " + c12400oN0);
        InterfaceC12727qN0 interfaceC12727qN0 = c3638Ta.f29921i;
        if (interfaceC12727qN0 != null) {
            interfaceC12727qN0.onAdDisplayed(c12400oN0);
        }
    }

    @Override // com.ironsource.InterfaceC3594R2
    /* renamed from: a */
    public void mo19434a(C12400oN0 c12400oN0, boolean z) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29917e.m18883b(new RunnableC10073a52(z, c12400oN0, this, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19735a(boolean z, C12400oN0 c12400oN0, C3638Ta c3638Ta) {
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLoaded() isReload: " + z + " adInfo: " + c12400oN0);
        InterfaceC12727qN0 interfaceC12727qN0 = c3638Ta.f29921i;
        if (interfaceC12727qN0 != null) {
            interfaceC12727qN0.onAdLoaded(c12400oN0);
        }
    }

    @Override // com.ironsource.InterfaceC3594R2
    /* renamed from: a */
    public void mo19431a(C12235nN0 c12235nN0) {
        if (c12235nN0 != null) {
            this.f29917e.m18883b(new QI1(15, c12235nN0, this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19732a(C12235nN0 c12235nN0, C3638Ta c3638Ta) {
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdLoadFailed() error: " + c12235nN0);
        InterfaceC12727qN0 interfaceC12727qN0 = c3638Ta.f29921i;
        if (interfaceC12727qN0 != null) {
            interfaceC12727qN0.onAdLoadFailed(c12235nN0);
        }
    }

    @Override // com.ironsource.InterfaceC3594R2
    /* renamed from: a */
    public void mo19433a(C12400oN0 c12400oN0, C12235nN0 c12235nN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        if (c12235nN0 != null) {
            this.f29917e.m18883b(new RunnableC12808qs1(c12400oN0, c12235nN0, this, 5));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19734a(C12400oN0 c12400oN0, C12235nN0 c12235nN0, C3638Ta c3638Ta) {
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdDisplayFailed() adInfo " + c12400oN0 + " error: " + c12235nN0);
        InterfaceC12727qN0 interfaceC12727qN0 = c3638Ta.f29921i;
        if (interfaceC12727qN0 != null) {
            interfaceC12727qN0.onAdDisplayFailed(c12400oN0, c12235nN0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19733a(C12400oN0 c12400oN0, C3638Ta c3638Ta) {
        IronLog.CALLBACK.info("LevelPlayBannerAdViewListener.onBannerAdClicked() adInfo: " + c12400oN0);
        InterfaceC12727qN0 interfaceC12727qN0 = c3638Ta.f29921i;
        if (interfaceC12727qN0 != null) {
            interfaceC12727qN0.onAdClicked(c12400oN0);
        }
    }

    @Override // com.ironsource.InterfaceC3594R2
    /* renamed from: a */
    public void mo19432a(C12400oN0 c12400oN0) {
        AbstractC10379bz0.m10865q(c12400oN0, "adInfo");
        this.f29917e.m18883b(new Z42(c12400oN0, this, 1));
    }
}
