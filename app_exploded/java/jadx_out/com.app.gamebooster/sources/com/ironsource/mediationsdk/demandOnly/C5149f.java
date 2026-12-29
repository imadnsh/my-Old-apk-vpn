package com.ironsource.mediationsdk.demandOnly;

import android.text.TextUtils;
import com.ironsource.C3292A5;
import com.ironsource.C3327C4;
import com.ironsource.C3709X9;
import com.ironsource.C4936ca;
import com.ironsource.EnumC3544O5;
import com.ironsource.InterfaceC4969e5;
import com.ironsource.InterfaceC5196n8;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.C5161e;
import com.ironsource.mediationsdk.C5162f;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5151h;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5152i;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5158o;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.mediationsdk.demandOnly.f */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5149f implements InterfaceC5152i.b {

    /* renamed from: a */
    private final InterfaceC4969e5 f36289a;

    /* renamed from: b */
    private final ConcurrentHashMap<String, C5150g> f36290b;

    /* renamed from: c */
    private final InterfaceC5196n8<ISDemandOnlyInterstitialListener> f36291c;

    public C5149f(List<NetworkSettings> list, C3709X9 c3709x9, C5141c c5141c, InterfaceC5196n8<ISDemandOnlyInterstitialListener> interfaceC5196n8, String str, String str2, InterfaceC4969e5 interfaceC4969e5) {
        String m23056d = IronSourceUtils.m23056d();
        boolean m20185j = c3709x9.m20185j();
        C5162f c5162f = new C5162f(c3709x9.m20182g(), m23056d);
        this.f36290b = new ConcurrentHashMap<>();
        this.f36289a = interfaceC4969e5;
        this.f36291c = interfaceC5196n8;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter m22547a = c5141c.m22547a(networkSettings, networkSettings.getInterstitialSettings(), true);
                if (m22547a != null) {
                    C5150g c5150g = new C5150g(str, str2, networkSettings, this.f36291c.mo23118a(networkSettings.getSubProviderId()), c3709x9.m20180e(), m22547a, new C5161e(c5162f));
                    c5150g.m22684a(m20185j);
                    this.f36290b.put(networkSettings.getSubProviderId(), c5150g);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.b
    /* renamed from: a */
    public void mo22625a(InterfaceC5151h.d dVar) {
        String mo22645e = dVar.mo22645e();
        String mo22643b = dVar.mo22643b();
        try {
            C5150g c5150g = this.f36290b.get(mo22645e);
            if (c5150g == null) {
                this.f36289a.mo21569a(EnumC3544O5.f29261X1, mo22645e);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.f36291c.mo23118a(mo22645e).onInterstitialAdLoadFailed(mo22645e, buildNonExistentInstanceError);
                return;
            }
            if (TextUtils.isEmpty(mo22643b)) {
                c5150g.mo22641b();
            } else {
                c5150g.mo22638a(new InterfaceC5158o.a(C4936ca.m21304b(C3292A5.m17585b().m17587c(), mo22643b)));
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadInterstitial exception " + e.getMessage());
            IronLog.API.error(buildLoadFailedError.getErrorMessage());
            this.f36291c.mo23118a(mo22645e).onInterstitialAdLoadFailed(mo22645e, buildLoadFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.b
    /* renamed from: b */
    public boolean mo22627b(String str) {
        C5150g c5150g = this.f36290b.get(str);
        if (c5150g != null) {
            return c5150g.mo22640a();
        }
        this.f36289a.mo21569a(EnumC3544O5.f29253W1, str);
        return false;
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.b
    /* renamed from: a */
    public void mo22626a(String str) {
        try {
            C5150g c5150g = this.f36290b.get(str);
            if (c5150g == null) {
                this.f36289a.mo21569a(EnumC3544O5.f29269Y1, str);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Interstitial");
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.f36291c.mo23118a(str).onInterstitialAdShowFailed(str, buildNonExistentInstanceError);
                return;
            }
            c5150g.mo22642e();
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceError buildShowFailedError = ErrorBuilder.buildShowFailedError("Interstitial", "showInterstitial exception " + e.getMessage());
            IronLog.API.error(buildShowFailedError.getErrorMessage());
            this.f36291c.mo23118a(str).onInterstitialAdShowFailed(str, buildShowFailedError);
        }
    }

    /* renamed from: a */
    public ConcurrentHashMap<String, C5150g> m22624a() {
        return this.f36290b;
    }
}
