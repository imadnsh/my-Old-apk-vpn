package com.ironsource;

import android.content.Context;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;
import p000.FA2;
import p000.KN1;
import p000.Ti2;

/* renamed from: com.ironsource.rc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5276rc extends AbstractC3286A implements NativeAdListener {

    /* renamed from: A */
    private AdapterNativeAdData f37182A;

    /* renamed from: B */
    private AdapterNativeAdViewBinder f37183B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5276rc(C4908b1 c4908b1, C3304B c3304b, C3412H c3412h, InterfaceC3358E interfaceC3358E) {
        super(c4908b1, c3304b, c3412h, null, interfaceC3358E, 8, null);
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(c3304b, "instanceData");
        AbstractC10379bz0.m10865q(c3412h, "adInstancePayload");
        AbstractC10379bz0.m10865q(interfaceC3358E, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: D */
    public void mo17530D() {
        if (!(m17547g() instanceof AdapterNativeAdInterface)) {
            IronLog.INTERNAL.error(m17531a("adapter not instance of AdapterNativeAdInterface"));
            return;
        }
        AdData m17549i = m17549i();
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            IronLog.INTERNAL.error(m17531a("activity must not be null"));
            m17546f().m24638f().m19313h().m18477g("activity must not be null");
            return;
        }
        Object m17547g = m17547g();
        AbstractC10379bz0.m10863o(m17547g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
        Context activeContext = ContextProvider.getInstance().getActiveContext();
        AbstractC10379bz0.m10864p(activeContext, "getActiveContext(...)");
        ((AdapterNativeAdInterface) m17547g).loadAd(m17549i, activeContext, this);
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: a */
    public void mo17536a(InterfaceC3448J interfaceC3448J) {
        AbstractC10379bz0.m10865q(interfaceC3448J, "adInstancePresenter");
        interfaceC3448J.mo18656a(this);
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: b */
    public void mo17540b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m17556q());
        super.mo17540b();
        if (m17547g() == null) {
            ironLog.warning("adapter == null");
        } else {
            m17538a(new KN1(this, 16));
        }
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener
    public void onAdLoadSuccess(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        AbstractC10379bz0.m10865q(adapterNativeAdData, "adapterNativeAdData");
        AbstractC10379bz0.m10865q(adapterNativeAdViewBinder, "nativeAdViewBinder");
        this.f37182A = adapterNativeAdData;
        this.f37183B = adapterNativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    /* renamed from: L */
    public final AdapterNativeAdData m23581L() {
        return this.f37182A;
    }

    /* renamed from: M */
    public final AdapterNativeAdViewBinder m23582M() {
        return this.f37183B;
    }

    /* renamed from: a */
    public final void m23583a(C5093kc c5093kc) {
        AbstractC10379bz0.m10865q(c5093kc, "nativeAdBinder");
        c5093kc.m22207a(this.f37182A);
        c5093kc.m22208a(this.f37183B);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final Ti2 m23579a(C5276rc c5276rc) {
        try {
            if (c5276rc.m17547g() instanceof AdapterNativeAdInterface) {
                Object m17547g = c5276rc.m17547g();
                AbstractC10379bz0.m10863o(m17547g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                ((AdapterNativeAdInterface) m17547g).destroyAd(c5276rc.m17549i());
            } else {
                IronLog.INTERNAL.error(c5276rc.m17531a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            c5276rc.m17546f().m18872a(new FA2(11, th, c5276rc));
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m23580a(Throwable th, C5276rc c5276rc) {
        C3327C4.m17884d().m17887a(th);
        String m35202m = AbstractC8323vk.m35202m("destroyNativeAd - exception = ", th.getLocalizedMessage());
        IronLog.INTERNAL.error(c5276rc.m17531a(m35202m));
        c5276rc.m17546f().m24638f().m19313h().m18477g(m35202m);
    }
}
