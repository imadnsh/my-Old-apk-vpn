package com.ironsource;

import android.app.Activity;
import com.ironsource.AbstractC5452z3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.Arrays;
import java.util.Map;
import p000.A91;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.RA2;
import p000.RunnableC11393iA2;

/* renamed from: com.ironsource.yc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5443yc extends AbstractC5452z3<InterfaceC3700X0> implements NativeAdListener, InterfaceC3485L0 {

    /* renamed from: r */
    private AdapterNativeAdData f38296r;

    /* renamed from: s */
    private AdapterNativeAdViewBinder f38297s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5443yc(InterfaceC3534Nd interfaceC3534Nd, C5375v0 c5375v0, BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, C3336Cd c3336Cd, C3415H2 c3415h2, InterfaceC3700X0 interfaceC3700X0) {
        super(interfaceC3534Nd, c5375v0, baseAdAdapter, new C5082k1(c5375v0.m24434g(), c5375v0.m24434g().getNativeAdSettings(), IronSource.EnumC5137a.NATIVE_AD), c3415h2, interfaceC3700X0);
        AbstractC10379bz0.m10865q(interfaceC3534Nd, "threadInterface");
        AbstractC10379bz0.m10865q(c5375v0, "adSmashData");
        AbstractC10379bz0.m10865q(c3415h2, "item");
        this.f38335g = c3336Cd;
    }

    /* renamed from: J */
    private final void m24833J() {
        C3411Gg c3411Gg;
        IronLog.INTERNAL.verbose(m24904d());
        if (m24922y()) {
            super.onAdOpened();
            return;
        }
        if (this.f38333e != AbstractC5452z3.h.FAILED) {
            String format = String.format("unexpected onAdOpened for %s, state - %s", Arrays.copyOf(new Object[]{m24911k(), this.f38333e}, 2));
            C3503M0 c3503m0 = this.f38332d;
            if (c3503m0 == null || (c3411Gg = c3503m0.f28919j) == null) {
                return;
            }
            c3411Gg.m18487q(format);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24838a(C5443yc c5443yc, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        c5443yc.m24836a(adapterNativeAdData, adapterNativeAdViewBinder);
    }

    @Override // com.ironsource.AbstractC5452z3
    /* renamed from: G */
    public void mo21181G() {
        C3411Gg c3411Gg;
        if (!(this.f38331c instanceof AdapterNativeAdInterface)) {
            IronLog.INTERNAL.error(m24900a("adapter not instance of AdapterNativeAdInterface"));
            return;
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            IronLog.INTERNAL.error(m24900a("activity must not be null"));
            C3503M0 c3503m0 = this.f38332d;
            if (c3503m0 == null || (c3411Gg = c3503m0.f28919j) == null) {
                return;
            }
            c3411Gg.m18477g("activity must not be null");
            return;
        }
        Object obj = this.f38331c;
        AbstractC10379bz0.m10863o(obj, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
        AdData adData = this.f38339k;
        AbstractC10379bz0.m10864p(adData, "mCurrentAdData");
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        AbstractC10379bz0.m10864p(currentActiveActivity, "getCurrentActiveActivity(...)");
        ((AdapterNativeAdInterface) obj).loadAd(adData, currentActiveActivity, this);
    }

    /* renamed from: R */
    public final AdapterNativeAdViewBinder m24841R() {
        return this.f38297s;
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener
    public void onAdLoadSuccess(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        AbstractC10379bz0.m10865q(adapterNativeAdData, "adapterNativeAdData");
        AbstractC10379bz0.m10865q(adapterNativeAdViewBinder, "nativeAdViewBinder");
        if (m24919u().mo19189c()) {
            m24919u().mo19188a(new RunnableC11393iA2(this, adapterNativeAdData, adapterNativeAdViewBinder, 20));
        } else {
            m24836a(adapterNativeAdData, adapterNativeAdViewBinder);
        }
    }

    @Override // com.ironsource.AbstractC5452z3, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        if (m24919u().mo19189c()) {
            m24919u().mo19188a(new RA2(this, 2));
        } else {
            m24833J();
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdShowFailed(int i, String str) {
        throw new A91("An operation is not implemented: Not yet implemented");
    }

    /* renamed from: a */
    private final void m24836a(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        this.f38296r = adapterNativeAdData;
        this.f38297s = adapterNativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    /* renamed from: P */
    public final void m24839P() {
        C3411Gg c3411Gg;
        C3568Pb c3568Pb;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m24911k());
        m24901a(AbstractC5452z3.h.NONE);
        Object obj = this.f38331c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterNativeAdInterface) {
                AdData adData = this.f38339k;
                AbstractC10379bz0.m10864p(adData, "mCurrentAdData");
                ((AdapterNativeAdInterface) obj).destroyAd(adData);
            } else {
                ironLog.error(m24900a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String m35202m = AbstractC8323vk.m35202m("destroyNativeAd - exception = ", th.getLocalizedMessage());
            IronLog.INTERNAL.error(m24900a(m35202m));
            C3503M0 c3503m0 = this.f38332d;
            if (c3503m0 != null && (c3411Gg = c3503m0.f28919j) != null) {
                c3411Gg.m18477g(m35202m);
            }
        }
        C3503M0 c3503m02 = this.f38332d;
        if (c3503m02 == null || (c3568Pb = c3503m02.f28915f) == null) {
            return;
        }
        Integer m24917r = m24917r();
        AbstractC10379bz0.m10864p(m24917r, "getSessionDepth(...)");
        c3568Pb.m19338a(m24917r.intValue());
    }

    /* renamed from: Q */
    public final AdapterNativeAdData m24840Q() {
        return this.f38296r;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m24837a(C5443yc c5443yc) {
        c5443yc.m24833J();
    }

    @Override // com.ironsource.AbstractC5452z3, com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        AbstractC10379bz0.m10865q(enumC3449J0, "event");
        Map<String, Object> mo17867a = super.mo17867a(enumC3449J0);
        if (this.f38335g != null) {
            AbstractC10379bz0.m10862n(mo17867a);
            mo17867a.put("placement", m24910j());
        }
        AbstractC10379bz0.m10862n(mo17867a);
        return mo17867a;
    }
}
