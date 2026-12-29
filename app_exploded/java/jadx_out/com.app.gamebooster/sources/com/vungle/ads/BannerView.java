package com.vungle.ads;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.ironsource.C5126m4;
import com.ironsource.C5383v8;
import com.safedk.android.analytics.brandsafety.DetectTouchUtils;
import com.safedk.android.utils.C5666h;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.C5943f1;
import com.vungle.ads.internal.C6003m2;
import com.vungle.ads.internal.InterfaceC5864c1;
import com.vungle.ads.internal.executor.C5934d;
import com.vungle.ads.internal.executor.FutureC5932b;
import com.vungle.ads.internal.executor.InterfaceC5931a;
import com.vungle.ads.internal.model.C6071m0;
import com.vungle.ads.internal.model.C6124w3;
import com.vungle.ads.internal.omsdk.C6189d;
import com.vungle.ads.internal.omsdk.C6190e;
import com.vungle.ads.internal.p022ui.C6337x;
import com.vungle.ads.internal.p022ui.C6338y;
import com.vungle.ads.internal.p022ui.view.C6330j;
import com.vungle.ads.internal.p022ui.view.InterfaceC6326f;
import com.vungle.ads.internal.p022ui.view.InterfaceC6328h;
import com.vungle.ads.internal.platform.InterfaceC6202f;
import com.vungle.ads.internal.presenter.C6204a;
import com.vungle.ads.internal.presenter.C6235u;
import com.vungle.ads.internal.presenter.InterfaceC6206b;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.AbstractC6344c0;
import com.vungle.ads.internal.util.AbstractC6363v;
import com.vungle.ads.internal.util.AbstractC6364w;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.AbstractC13019s81;
import p000.InterfaceC7607lR;
import p000.OM0;

@InterfaceC7607lR
@Metadata(m32049d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 %2\u00020\u0001:\u0001%B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0010¢\u0006\u0004\b\u0016\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010$\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#¨\u0006,²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002²\u0006\f\u0010)\u001a\u00020(8\nX\u008a\u0084\u0002²\u0006\f\u0010+\u001a\u00020*8\nX\u008a\u0084\u0002"}, m32050d2 = {"Lcom/vungle/ads/BannerView;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Lcom/vungle/ads/internal/model/w3;", "placement", "Lcom/vungle/ads/internal/model/m0;", "advertisement", "Lcom/vungle/ads/VungleAdSize;", C5126m4.i.f35945R, "Lcom/vungle/ads/AdConfig;", "adConfig", "Lcom/vungle/ads/internal/presenter/b;", "adPlayCallback", "<init>", "(Landroid/content/Context;Lcom/vungle/ads/internal/model/w3;Lcom/vungle/ads/internal/model/m0;Lcom/vungle/ads/VungleAdSize;Lcom/vungle/ads/AdConfig;Lcom/vungle/ads/internal/presenter/b;)V", "", C5383v8.f38077k, "LTi2;", "setAdVisibility", "(Z)V", "isFinishedByApi", "finishAdInternal", "a", "Lcom/vungle/ads/internal/model/w3;", "getPlacement", "()Lcom/vungle/ads/internal/model/w3;", FutureC5932b.f41786b, "Lcom/vungle/ads/internal/model/m0;", "getAdvertisement", "()Lcom/vungle/ads/internal/model/m0;", "Lcom/vungle/ads/internal/f1;", "l", "Lkotlin/Lazy;", "getImpressionTracker", "()Lcom/vungle/ads/internal/f1;", "impressionTracker", "Companion", "Lcom/vungle/ads/internal/executor/a;", "executors", "Lcom/vungle/ads/internal/omsdk/d;", "omTrackerFactory", "Lcom/vungle/ads/internal/platform/f;", "platform", "vungle-ads_release"}, m32051k = 1, m32052mv = {1, 7, 1})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class BannerView extends RelativeLayout {

    /* renamed from: a, reason: from kotlin metadata */
    public final C6124w3 placement;

    /* renamed from: b, reason: from kotlin metadata */
    public final C6071m0 advertisement;

    /* renamed from: c */
    public int f41434c;

    /* renamed from: d */
    public int f41435d;

    /* renamed from: e */
    public C6330j f41436e;

    /* renamed from: f */
    public C6235u f41437f;

    /* renamed from: g */
    public C6338y f41438g;

    /* renamed from: h */
    public boolean f41439h;

    /* renamed from: i */
    public final AtomicBoolean f41440i;

    /* renamed from: j */
    public final AtomicBoolean f41441j;

    /* renamed from: k */
    public final AtomicBoolean f41442k;

    /* renamed from: l, reason: from kotlin metadata */
    public final Lazy impressionTracker;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerView(Context context, C6124w3 c6124w3, C6071m0 c6071m0, VungleAdSize vungleAdSize, AdConfig adConfig, InterfaceC6206b interfaceC6206b) throws InstantiationException {
        super(context);
        AbstractC10379bz0.m10865q(context, "context");
        AbstractC10379bz0.m10865q(c6124w3, "placement");
        AbstractC10379bz0.m10865q(c6071m0, "advertisement");
        AbstractC10379bz0.m10865q(vungleAdSize, C5126m4.i.f35945R);
        AbstractC10379bz0.m10865q(adConfig, "adConfig");
        AbstractC10379bz0.m10865q(interfaceC6206b, "adPlayCallback");
        this.placement = c6124w3;
        this.advertisement = c6071m0;
        this.f41440i = new AtomicBoolean(false);
        this.f41441j = new AtomicBoolean(false);
        this.f41442k = new AtomicBoolean(false);
        this.impressionTracker = AbstractC13019s81.m34078U(BannerView$impressionTracker$2.INSTANCE);
        this.f41435d = AbstractC6344c0.m28510a(context, vungleAdSize.getHeight());
        this.f41434c = AbstractC6344c0.m28510a(context, vungleAdSize.getWidth());
        C6204a c6204a = new C6204a(interfaceC6206b, c6124w3);
        try {
            C6330j c6330j = new C6330j(context, c6071m0.m27955h());
            this.f41436e = c6330j;
            c6330j.setCloseDelegate(new InterfaceC6326f() { // from class: com.vungle.ads.BannerView.1
                @Override // com.vungle.ads.internal.p022ui.view.InterfaceC6326f
                public void close() {
                    BannerView.this.finishAdInternal(false);
                }
            });
            c6330j.setOnViewTouchListener(new InterfaceC6328h() { // from class: com.vungle.ads.BannerView.2
                @Override // com.vungle.ads.internal.p022ui.view.InterfaceC6328h
                public boolean onTouch(MotionEvent event) {
                    C6235u c6235u = BannerView.this.f41437f;
                    if (c6235u == null) {
                        return false;
                    }
                    c6235u.m28262a(event);
                    return false;
                }
            });
            OM0 om0 = OM0.f10861a;
            Lazy m34079V = AbstractC13019s81.m34079V(om0, new BannerView$special$$inlined$inject$1(context));
            C6189d m27554b = m27554b(AbstractC13019s81.m34079V(om0, new BannerView$special$$inlined$inject$2(context)));
            boolean m27973z = c6071m0.m27973z();
            m27554b.getClass();
            C6190e m28180a = C6189d.m28180a(m27973z);
            Lazy m34079V2 = AbstractC13019s81.m34079V(om0, new BannerView$special$$inlined$inject$3(context));
            C6337x c6337x = new C6337x(c6071m0, c6124w3, ((C5934d) m27553a(m34079V)).m27776f(), m27555c(m34079V2));
            c6337x.m28479a(m28180a);
            C6235u c6235u = new C6235u(c6330j, c6071m0, c6124w3, c6337x, ((C5934d) m27553a(m34079V)).m27774d(), m28180a, m27555c(m34079V2));
            c6235u.m28264a(c6204a);
            this.f41437f = c6235u;
            String watermark$vungle_ads_release = adConfig.getWatermark$vungle_ads_release();
            if (watermark$vungle_ads_release != null) {
                this.f41438g = new C6338y(context, watermark$vungle_ads_release);
            }
        } catch (InstantiationException e) {
            c6204a.m28226a(new AdCantPlayWithoutWebView(null, 1, null).setLogEntry$vungle_ads_release(this.advertisement.m27964q()).logError$vungle_ads_release(), this.placement.m28047b());
            throw e;
        }
    }

    /* renamed from: a */
    public static final InterfaceC5931a m27553a(Lazy lazy) {
        return (InterfaceC5931a) lazy.getValue();
    }

    public static final void access$checkHardwareAcceleration(BannerView bannerView) {
        bannerView.getClass();
        boolean z = AbstractC6364w.f42790a;
        StringBuilder m17298a = AbstractC3251l.m17298a("hardwareAccelerated = ");
        m17298a.append(bannerView.isHardwareAccelerated());
        AbstractC6363v.m28589c("BannerView", m17298a.toString());
        if (bannerView.isHardwareAccelerated()) {
            return;
        }
        AnalyticsClient.m27565a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0L, bannerView.advertisement.f42090h, null, 10);
    }

    public static final void access$logViewVisibleOnPlay(BannerView bannerView) {
        long j = bannerView.f41442k.get() ? 3L : 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        c6003m2.f41936c = Long.valueOf(j);
        AnalyticsClient.m27563a(analyticsClient, c6003m2, bannerView.advertisement.f42090h, 4);
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("BannerView", "Log metric AD_VISIBILITY: " + j);
    }

    /* renamed from: b */
    public static final C6189d m27554b(Lazy lazy) {
        return (C6189d) lazy.getValue();
    }

    /* renamed from: c */
    public static final InterfaceC6202f m27555c(Lazy lazy) {
        return (InterfaceC6202f) lazy.getValue();
    }

    private final C5943f1 getImpressionTracker() {
        return (C5943f1) this.impressionTracker.getValue();
    }

    private final void setAdVisibility(boolean isVisible) {
        C6235u c6235u;
        if (!this.f41439h || this.f41440i.get() || (c6235u = this.f41437f) == null) {
            return;
        }
        c6235u.f42443d.m28487b(isVisible);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent me) {
        DetectTouchUtils.viewOnTouch(C5666h.f41165d, this, me);
        return super.dispatchTouchEvent(me);
    }

    public final void finishAdInternal(boolean isFinishedByApi) {
        if (this.f41440i.get()) {
            return;
        }
        this.f41440i.set(true);
        int i = (isFinishedByApi ? 4 : 0) | 2;
        C6235u c6235u = this.f41437f;
        if (c6235u != null) {
            boolean z = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("MRAIDPresenter", "stop()");
            c6235u.f42440a.m28452b();
            c6235u.f42443d.m28487b(false);
        }
        C6235u c6235u2 = this.f41437f;
        if (c6235u2 != null) {
            c6235u2.m28261a(i);
        }
        getImpressionTracker().m27793a();
        try {
            ViewParent parent = getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this);
            }
            removeAllViews();
        } catch (Exception e) {
            boolean z2 = AbstractC6364w.f42790a;
            AbstractC6363v.m28583a("BannerView", "Removing webView error: " + e);
        }
    }

    public final C6071m0 getAdvertisement() {
        return this.advertisement;
    }

    public final C6124w3 getPlacement() {
        return this.placement;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = AbstractC6364w.f42790a;
        AbstractC6363v.m28583a("BannerView", "onAttachedToWindow()");
        if (!this.f41441j.getAndSet(true)) {
            C6235u c6235u = this.f41437f;
            if (c6235u != null) {
                c6235u.m28279i();
            }
            getImpressionTracker().m27795a(this, new InterfaceC5864c1() { // from class: com.vungle.ads.BannerView$onAttachedToWindow$1
                @Override // com.vungle.ads.internal.InterfaceC5864c1
                public void onImpression(View view) {
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("BannerView", "ImpressionTracker checked the banner view become visible.");
                    BannerView.this.f41439h = true;
                    BannerView.access$logViewVisibleOnPlay(BannerView.this);
                    BannerView.access$checkHardwareAcceleration(BannerView.this);
                    C6235u c6235u2 = BannerView.this.f41437f;
                    if (c6235u2 != null) {
                        AbstractC6363v.m28583a("MRAIDPresenter", "start()");
                        c6235u2.f42440a.m28454d();
                        c6235u2.f42443d.m28487b(true);
                    }
                }

                @Override // com.vungle.ads.internal.InterfaceC5864c1
                public void onViewInvisible(View view) {
                    AtomicBoolean atomicBoolean;
                    atomicBoolean = BannerView.this.f41442k;
                    if (atomicBoolean.getAndSet(true)) {
                        return;
                    }
                    boolean z2 = AbstractC6364w.f42790a;
                    AbstractC6363v.m28583a("BannerView", "ImpressionTracker checked the banner view invisible on play.");
                    AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                    C6003m2 c6003m2 = new C6003m2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
                    c6003m2.f41936c = 1L;
                    AnalyticsClient.m27563a(analyticsClient, c6003m2, BannerView.this.getAdvertisement().f42090h, 4);
                }
            });
        }
        C6330j c6330j = this.f41436e;
        if (c6330j != null && !AbstractC10379bz0.m10859k(c6330j.getParent(), this)) {
            addView(this.f41436e, this.f41434c, this.f41435d);
            C6338y c6338y = this.f41438g;
            if (c6338y != null) {
                addView(c6338y, this.f41434c, this.f41435d);
                C6338y c6338y2 = this.f41438g;
                if (c6338y2 != null) {
                    c6338y2.bringToFront();
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.f41435d;
            layoutParams.width = this.f41434c;
            requestLayout();
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        if (1 == 0) {
            setMeasuredDimension(0, 0);
        } else {
            super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        setAdVisibility(i == 0);
    }
}
