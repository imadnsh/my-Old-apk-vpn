package com.ironsource;

import android.view.View;
import android.widget.FrameLayout;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.C5175o;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface;
import com.ironsource.mediationsdk.adunit.adapter.listener.BannerAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronLog;
import java.util.LinkedHashMap;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC10949fW0;
import p000.AbstractC8323vk;
import p000.C12400oN0;
import p000.C6552fG;
import p000.QI1;
import p000.RunnableC12808qs1;
import p000.RunnableC13537vK1;
import p000.Ti2;

/* renamed from: com.ironsource.S2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C3612S2 extends AbstractC3286A implements BannerAdListener {

    /* renamed from: A */
    private View f29770A;

    /* renamed from: B */
    private FrameLayout.LayoutParams f29771B;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3612S2(C4908b1 c4908b1, C3304B c3304b, C3412H c3412h, InterfaceC3648U2 interfaceC3648U2) {
        super(c4908b1, c3304b, c3412h, null, null, 24, null);
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(c3304b, "instanceData");
        AbstractC10379bz0.m10865q(c3412h, "adInstancePayload");
        AbstractC10379bz0.m10865q(interfaceC3648U2, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        m17533a(interfaceC3648U2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public static final void m19556d(C3612S2 c3612s2) {
        c3612s2.m19540O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public static final void m19558f(C3612S2 c3612s2) {
        String str;
        C3520N m19304a = c3612s2.m17546f().m24638f().m19304a();
        C3336Cd m17550j = c3612s2.m17550j();
        if (m17550j == null || (str = m17550j.m18020c()) == null) {
            str = "";
        }
        m19304a.m19081j(str);
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: D */
    public void mo17530D() {
        if (!(m17547g() instanceof AdapterBannerInterface)) {
            IronLog.INTERNAL.error(m17531a("adapter not instance of AdapterBannerInterface"));
            return;
        }
        AdData m17549i = m17549i();
        ISBannerSize m19536M = m19536M();
        Map<String, Object> adUnitData = m17549i.getAdUnitData();
        AbstractC10379bz0.m10864p(adUnitData, "getAdUnitData(...)");
        adUnitData.put(C4910b3.f34530t, new C5175o(ContextProvider.getInstance().getApplicationContext(), m19536M));
        Object m17547g = m17547g();
        AbstractC10379bz0.m10863o(m17547g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener>");
        ((AdapterBannerInterface) m17547g).loadAd(m17549i, ContextProvider.getInstance().getCurrentActiveActivity(), m19536M, this);
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: a */
    public void mo17536a(InterfaceC3448J interfaceC3448J) {
        AbstractC10379bz0.m10865q(interfaceC3448J, "adInstancePresenter");
        interfaceC3448J.mo18655a(this);
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: b */
    public void mo17540b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m17556q());
        C3478Kb.m18865a(m17546f(), new RunnableC13537vK1(this, 4), 0L, 2, null);
        if (m17547g() == null) {
            ironLog.warning("adapter == null");
        } else {
            mo17543c();
            super.mo17540b();
        }
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: c */
    public void mo17543c() {
        m17538a(new C6552fG(this, 25));
    }

    @Override // com.ironsource.AbstractC3286A
    /* renamed from: e */
    public C12400oN0 mo17545e() {
        String uuid = m17554n().m17678j().mo17624b().m21758b().toString();
        AbstractC10379bz0.m10864p(uuid, "toString(...)");
        String m21759c = m17554n().m17678j().mo17624b().m21759c();
        String enumC5137a = m17554n().m17677i().toString();
        AbstractC10379bz0.m10864p(enumC5137a, "toString(...)");
        C3415H2 m17683o = m17554n().m17683o();
        AbstractC3377F0 m17678j = m17554n().m17678j();
        AbstractC10379bz0.m10863o(m17678j, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return new C12400oN0(uuid, m21759c, enumC5137a, m17683o, ((C4948d3) m17678j).mo17624b().m20407i(), m17554n().m17678j().m18264m(), AbstractC10949fW0.m29448u0(m17552l()));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLeftApplication() {
        m17546f().m18872a(new RunnableC13537vK1(this, 2));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams) {
        AbstractC10379bz0.m10865q(view, "adView");
        AbstractC10379bz0.m10865q(layoutParams, "frameLayoutParams");
        onAdLoadSuccess(view, layoutParams, new LinkedHashMap());
    }

    @Override // com.ironsource.AbstractC3286A, com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened(Map<String, Object> map) {
        AbstractC10379bz0.m10865q(map, "extraData");
        m17546f().m18872a(new QI1(1, this, map));
        super.onAdOpened(map);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenDismissed() {
        m17546f().m18872a(new RunnableC13537vK1(this, 0));
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdScreenPresented() {
        m17546f().m18872a(new RunnableC13537vK1(this, 3));
    }

    /* renamed from: L */
    private final InterfaceC3648U2 m19534L() {
        InterfaceC3358E m17558s = m17558s();
        if (m17558s instanceof InterfaceC3648U2) {
            return (InterfaceC3648U2) m17558s;
        }
        return null;
    }

    /* renamed from: M */
    private final ISBannerSize m19536M() {
        C4908b1 m17546f = m17546f();
        AbstractC3377F0 m17678j = m17554n().m17678j();
        AbstractC10379bz0.m10863o(m17678j, "null cannot be cast to non-null type com.unity3d.mediation.internal.ads.controllers.adunits.data.BannerAdUnitData");
        return m17546f.m24627a(((C4948d3) m17678j).mo17624b().m20407i());
    }

    /* renamed from: N */
    private final void m19538N() {
        C3336Cd m17550j = m17550j();
        if (m17550j != null) {
            m17546f().m24638f().m19304a().m19077f(m17550j.m18020c());
        }
        InterfaceC3648U2 m19534L = m19534L();
        if (m19534L != null) {
            m19534L.mo19840a(this);
        }
    }

    /* renamed from: O */
    private final void m19540O() {
        C3336Cd m17550j = m17550j();
        if (m17550j != null) {
            m17546f().m24638f().m19304a().m19074c(m17550j.m18020c());
        }
        InterfaceC3648U2 m19534L = m19534L();
        if (m19534L != null) {
            m19534L.mo19841b(this);
        }
    }

    /* renamed from: P */
    private final void m19542P() {
        C3336Cd m17550j = m17550j();
        if (m17550j != null) {
            m17546f().m24638f().m19304a().m19079h(m17550j.m18020c());
        }
        InterfaceC3648U2 m19534L = m19534L();
        if (m19534L != null) {
            m19534L.mo19842c(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public static final void m19555c(C3612S2 c3612s2) {
        c3612s2.m19538N();
    }

    /* renamed from: a */
    public final void m19559a(InterfaceC3626Sg interfaceC3626Sg) {
        AbstractC10379bz0.m10865q(interfaceC3626Sg, "viewBinder");
        C3478Kb.m18865a(m17546f(), new QI1(3, this, interfaceC3626Sg), 0L, 2, null);
    }

    @Override // com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener
    public void onAdLoadSuccess(View view, FrameLayout.LayoutParams layoutParams, Map<String, Object> map) {
        AbstractC10379bz0.m10865q(view, "adView");
        AbstractC10379bz0.m10865q(layoutParams, "frameLayoutParams");
        AbstractC10379bz0.m10865q(map, "extraData");
        C3478Kb.m18865a(m17546f(), new RunnableC12808qs1(this, view, layoutParams, 2), 0L, 2, null);
        super.onAdLoadSuccess(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19551a(C3612S2 c3612s2, InterfaceC3626Sg interfaceC3626Sg) {
        FrameLayout.LayoutParams layoutParams;
        View view = c3612s2.f29770A;
        if (view == null || (layoutParams = c3612s2.f29771B) == null) {
            return;
        }
        interfaceC3626Sg.mo19638a(view, layoutParams, c3612s2.m17546f());
        IronLog.INTERNAL.verbose(C5413x0.m24624a(c3612s2.m17546f(), "Bind banner view", (String) null, 2, (Object) null));
        c3612s2.m17546f().m18872a(new RunnableC13537vK1(c3612s2, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static final Ti2 m19554b(C3612S2 c3612s2) {
        try {
            if (c3612s2.m17547g() instanceof AdapterBannerInterface) {
                Object m17547g = c3612s2.m17547g();
                AbstractC10379bz0.m10863o(m17547g, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBannerInterface<*>");
                ((AdapterBannerInterface) m17547g).destroyAd(c3612s2.m17549i());
            } else {
                IronLog.INTERNAL.error(c3612s2.m17531a("adapter not instance of AdapterBannerInterface"));
            }
        } catch (Throwable th) {
            c3612s2.m17546f().m18872a(new QI1(2, th, c3612s2));
        }
        return Ti2.f14964a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19549a(C3612S2 c3612s2) {
        c3612s2.f29770A = null;
        c3612s2.f29771B = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19553a(Throwable th, C3612S2 c3612s2) {
        C3327C4.m17884d().m17887a(th);
        String m35202m = AbstractC8323vk.m35202m("destroyBanner - exception = ", th.getLocalizedMessage());
        IronLog.INTERNAL.error(c3612s2.m17531a(m35202m));
        c3612s2.m17546f().m24638f().m19313h().m18477g(m35202m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: e */
    public static final void m19557e(C3612S2 c3612s2) {
        c3612s2.m19542P();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19550a(C3612S2 c3612s2, View view, FrameLayout.LayoutParams layoutParams) {
        c3612s2.f29770A = view;
        c3612s2.f29771B = layoutParams;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public static final void m19552a(C3612S2 c3612s2, Map map) {
        c3612s2.m17552l().putAll(map);
    }
}
