package com.ironsource;

import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.AbstractC5452z3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.mediationsdk.C5166j;
import com.ironsource.mediationsdk.C5175o;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBindAdViewInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Map;

/* renamed from: com.ironsource.b3 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public class C4910b3 extends AbstractC5452z3<InterfaceC3305B0> implements BannerAdListener, InterfaceC3485L0 {

    /* renamed from: t */
    public static final String f34530t = "bannerLayout";

    /* renamed from: u */
    public static final String f34531u = "bannerSize";

    /* renamed from: r */
    private final C5175o f34532r;

    /* renamed from: s */
    private final boolean f34533s;

    /* renamed from: com.ironsource.b3$a */
    public class a extends AbstractRunnableC4983a {

        /* renamed from: b */
        final /* synthetic */ View f34534b;

        /* renamed from: c */
        final /* synthetic */ FrameLayout.LayoutParams f34535c;

        public a(View view, FrameLayout.LayoutParams layoutParams) {
            this.f34534b = view;
            this.f34535c = layoutParams;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            C4910b3.this.m21180a(this.f34534b, this.f34535c);
        }
    }

    /* renamed from: com.ironsource.b3$b */
    public class b extends AbstractRunnableC4983a {
        public b() {
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            C4910b3.this.m21177J();
        }
    }

    public C4910b3(InterfaceC3534Nd interfaceC3534Nd, C5375v0 c5375v0, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, C5175o c5175o, C3336Cd c3336Cd, boolean z, C3415H2 c3415h2, InterfaceC3305B0 interfaceC3305B0) {
        super(interfaceC3534Nd, c5375v0, baseAdAdapter, new C5082k1(c5375v0.m24434g(), c5375v0.m24434g().getBannerSettings(), IronSource.EnumC5137a.BANNER), c3415h2, interfaceC3305B0);
        this.f34532r = c5175o;
        this.f38335g = c3336Cd;
        this.f34533s = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: J */
    public void m21177J() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24904d());
        if (m24922y()) {
            super.onAdOpened();
            return;
        }
        if (this.f38333e == AbstractC5452z3.h.FAILED) {
            return;
        }
        ironLog.error("unexpected onAdOpened for " + m24911k() + ", state - " + this.f38333e);
        if (this.f38332d != null) {
            this.f38332d.f28919j.m18487q("unexpected onAdOpened, state - " + this.f38333e);
        }
    }

    @Override // com.ironsource.AbstractC5452z3
    /* renamed from: G */
    public void mo21181G() {
        Object obj = this.f38331c;
        if (obj instanceof AdapterBannerInterface) {
            ((AdapterBannerInterface) obj).loadAd(this.f38339k, ContextProvider.getInstance().getCurrentActiveActivity(), this.f34532r.getSize(), this);
        } else {
            IronLog.INTERNAL.error(m24900a("adapter not instance of AdapterBannerInterface"));
        }
    }

    @Override // com.ironsource.AbstractC5452z3
    /* renamed from: O */
    public boolean mo21182O() {
        return false;
    }

    /* renamed from: R */
    public void m21185R() {
        Object obj = this.f38331c;
        if (obj instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) obj).onAdViewWillBind(this.f38339k);
        }
    }

    @Override // com.ironsource.AbstractC5452z3
    /* renamed from: a */
    public AdData mo21186a(String str, Map<String, Object> map) {
        return new AdData(str, m24916q(), mo21187a(map));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        C3503M0 c3503m0;
        C3336Cd c3336Cd = this.f38335g;
        if (c3336Cd != null && (c3503m0 = this.f38332d) != null) {
            c3503m0.f28918i.m19077f(c3336Cd.m18020c());
        }
        Listener listener = this.f38330b;
        if (listener != 0) {
            ((InterfaceC3305B0) listener).m20405c(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams) {
        if (m24919u().mo19189c()) {
            m24919u().mo19188a(new a(view, layoutParams));
        } else {
            m21180a(view, layoutParams);
        }
    }

    @Override // com.ironsource.AbstractC5452z3, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        if (m24919u().mo19189c()) {
            m24919u().mo19188a(new b());
        } else {
            m21177J();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        C3503M0 c3503m0;
        C3336Cd c3336Cd = this.f38335g;
        if (c3336Cd != null && (c3503m0 = this.f38332d) != null) {
            c3503m0.f28918i.m19074c(c3336Cd.m18020c());
        }
        Listener listener = this.f38330b;
        if (listener != 0) {
            ((InterfaceC3305B0) listener).m20404b(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        C3503M0 c3503m0;
        C3336Cd c3336Cd = this.f38335g;
        if (c3336Cd != null && (c3503m0 = this.f38332d) != null) {
            c3503m0.f28918i.m19079h(c3336Cd.m18020c());
        }
        Listener listener = this.f38330b;
        if (listener != 0) {
            ((InterfaceC3305B0) listener).m20406f(this);
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdShowFailed(int i, String str) {
    }

    @Override // com.ironsource.AbstractC5452z3
    /* renamed from: v */
    public boolean mo21188v() {
        return this.f34533s;
    }

    /* renamed from: P */
    public void m21183P() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24911k());
        m24901a(AbstractC5452z3.h.NONE);
        Object obj = this.f38331c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterBannerInterface) {
                ((AdapterBannerInterface) obj).destroyAd(this.f38339k);
            } else {
                ironLog.error(m24900a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String str = "destroyBanner - exception = " + th.getLocalizedMessage() + " state = " + this.f38333e;
            IronLog.INTERNAL.error(m24900a(str));
            C3503M0 c3503m0 = this.f38332d;
            if (c3503m0 != null) {
                c3503m0.f28919j.m18477g(str);
            }
        }
        C3503M0 c3503m02 = this.f38332d;
        if (c3503m02 != null) {
            c3503m02.f28915f.m19338a(m24917r().intValue());
        }
    }

    /* renamed from: Q */
    public void m21184Q() {
        Object obj = this.f38331c;
        if (obj instanceof AdapterBindAdViewInterface) {
            ((AdapterBindAdViewInterface) obj).onAdViewBound(this.f38339k);
        }
    }

    @Override // com.ironsource.AbstractC5452z3
    /* renamed from: a */
    public Map<String, Object> mo21187a(Map<String, Object> map) {
        Map<String, Object> mo21187a = super.mo21187a(map);
        C5375v0 c5375v0 = this.f38329a;
        if (c5375v0 != null && this.f34532r != null && TextUtils.isEmpty(c5375v0.m24434g().getCustomNetwork())) {
            mo21187a.put(f34530t, this.f34532r);
        }
        return mo21187a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m21180a(View view, FrameLayout.LayoutParams layoutParams) {
        Listener listener;
        super.onAdLoadSuccess();
        if (!m24922y() || (listener = this.f38330b) == 0) {
            return;
        }
        ((InterfaceC3305B0) listener).m17694a(this, view, layoutParams);
    }

    @Override // com.ironsource.AbstractC5452z3, com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        Map<String, Object> mo17867a = super.mo17867a(enumC3449J0);
        C5175o c5175o = this.f34532r;
        if (c5175o != null && !c5175o.m22838b()) {
            C5166j.m22794a(mo17867a, this.f34532r.getSize());
        }
        if (this.f38335g != null) {
            mo17867a.put("placement", m24910j());
        }
        return mo17867a;
    }
}
