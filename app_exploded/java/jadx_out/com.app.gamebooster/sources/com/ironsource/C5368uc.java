package com.ironsource;

import android.text.TextUtils;
import com.ironsource.AbstractC5434y3;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;
import p000.AbstractC10379bz0;
import p000.AbstractC8323vk;

/* renamed from: com.ironsource.uc */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5368uc extends AbstractC5434y3<C5443yc, AdapterAdListener> implements InterfaceC3700X0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5368uc(List<? extends NetworkSettings> list, C5112lc c5112lc, String str, C3387Fa c3387Fa, C5366ua c5366ua) {
        super(new C5387vc(str, list, c5112lc), c3387Fa, c5366ua);
        AbstractC10379bz0.m10865q(c5112lc, C5383v8.f38082p);
        AbstractC10379bz0.m10865q(c3387Fa, "publisherDataHolder");
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: D */
    public void mo24398D() {
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: E */
    public boolean mo24399E() {
        return false;
    }

    /* renamed from: J */
    public final void m24400J() {
        C3411Gg c3411Gg;
        C3568Pb c3568Pb;
        IronLog.INTERNAL.verbose();
        try {
            C5443yc c5443yc = (C5443yc) this.f38234a.m21665d();
            if (c5443yc != null) {
                Integer m24917r = c5443yc.m24917r();
                int intValue = m24917r != null ? m24917r.intValue() : this.f38226D.mo21297a(this.f38249p.m19878b());
                C3503M0 c3503m0 = this.f38253t;
                if (c3503m0 != null && (c3568Pb = c3503m0.f28915f) != null) {
                    c3568Pb.m19338a(intValue);
                }
                c5443yc.m24839P();
                this.f38234a.m21659a(null);
                this.f38234a.m21663b(null);
            }
            this.f38243j = null;
            m24769a(AbstractC5434y3.f.NONE);
        } catch (Throwable th) {
            C3327C4.m17884d().m17887a(th);
            String m35202m = AbstractC8323vk.m35202m("destroyNativeAd - exception = ", th.getLocalizedMessage());
            IronLog.INTERNAL.error(m24773b(m35202m));
            C3503M0 c3503m02 = this.f38253t;
            if (c3503m02 == null || (c3411Gg = c3503m02.f28919j) == null) {
                return;
            }
            c3411Gg.m18477g(m35202m);
        }
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public C5443yc mo24401a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, int i, String str, C3415H2 c3415h2) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        AbstractC10379bz0.m10865q(baseAdAdapter, C4933c7.f34663U1);
        AbstractC10379bz0.m10865q(str, "currentAuctionId");
        AbstractC10379bz0.m10865q(c3415h2, "item");
        return new C5443yc(this, new C5375v0(IronSource.EnumC5137a.NATIVE_AD, this.f38249p.mo19892o(), i, this.f38241h, str, this.f38239f, this.f38240g, networkSettings, this.f38249p.m19891n()), baseAdAdapter, this.f38243j, c3415h2, this);
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: c */
    public JSONObject mo24407c(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        JSONObject nativeAdSettings = networkSettings.getNativeAdSettings();
        AbstractC10379bz0.m10864p(nativeAdSettings, "getNativeAdSettings(...)");
        return nativeAdSettings;
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: d */
    public AbstractC3610S0 mo24408d() {
        return new C5418x5();
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: i */
    public String mo24409i() {
        return "NA";
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: l */
    public String mo24410l() {
        return IronSourceConstants.OPW_NT_MANAGER_NAME;
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: s */
    public boolean mo24411s() {
        return false;
    }

    /* renamed from: a */
    public final void m24402a(C3336Cd c3336Cd) {
        String format;
        int m18558b;
        IronLog.INTERNAL.verbose("placement = " + c3336Cd);
        if (c3336Cd == null || TextUtils.isEmpty(c3336Cd.m18020c())) {
            format = String.format("can't load native ad - %s", Arrays.copyOf(new Object[]{c3336Cd == null ? "placement is null" : "placement name is empty"}, 1));
            m18558b = C3431I0.m18558b(this.f38249p.m19878b());
        } else if (this.f38228F.mo18445c(ContextProvider.getInstance().getApplicationContext(), c3336Cd, this.f38249p.m19878b())) {
            format = String.format("placement %s is capped", Arrays.copyOf(new Object[]{c3336Cd.m18020c()}, 1));
            m18558b = C3431I0.m18562f(this.f38249p.m19878b());
        } else {
            format = null;
            m18558b = 510;
        }
        if (TextUtils.isEmpty(format)) {
            this.f38243j = c3336Cd;
            m24792x();
        } else {
            IronLog.API.error(m24773b(format));
            m24763a(m18558b, format, false);
        }
    }

    /* renamed from: a */
    public final void m24403a(InternalNativeAdListener internalNativeAdListener) {
        AbstractC10379bz0.m10865q(internalNativeAdListener, "nativeAdListener");
        m24766a(new C5349tc(internalNativeAdListener));
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: a */
    public void mo24405a(AbstractC5452z3<?> abstractC5452z3, AdInfo adInfo) {
        if (abstractC5452z3 instanceof C5443yc) {
            C5443yc c5443yc = (C5443yc) abstractC5452z3;
            this.f38254u.mo19510a(c5443yc.m24840Q(), c5443yc.m24841R(), adInfo);
        }
    }

    @Override // com.ironsource.AbstractC5434y3
    /* renamed from: a */
    public void mo24404a(IronSourceError ironSourceError) {
        this.f38254u.mo19512a(ironSourceError);
    }

    @Override // com.ironsource.AbstractC5434y3, com.ironsource.InterfaceC3485L0
    /* renamed from: a */
    public Map<String, Object> mo17867a(EnumC3449J0 enumC3449J0) {
        AbstractC10379bz0.m10865q(enumC3449J0, "event");
        Map<String, Object> mo17867a = super.mo17867a(enumC3449J0);
        C3336Cd c3336Cd = this.f38243j;
        if (c3336Cd != null) {
            AbstractC10379bz0.m10862n(mo17867a);
            mo17867a.put("placement", c3336Cd.m18020c());
        }
        UUID uuid = this.f38257x;
        if (uuid != null) {
            AbstractC10379bz0.m10862n(mo17867a);
            mo17867a.put("objectId", uuid);
        }
        AbstractC10379bz0.m10862n(mo17867a);
        return mo17867a;
    }
}
