package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.C3292A5;
import com.ironsource.C3327C4;
import com.ironsource.C4936ca;
import com.ironsource.C5445ye;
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
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.mediationsdk.demandOnly.k */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5154k implements InterfaceC5152i.c {

    /* renamed from: a */
    private final InterfaceC4969e5 f36327a;

    /* renamed from: b */
    private final ConcurrentHashMap<String, C5155l> f36328b;

    /* renamed from: c */
    private final InterfaceC5196n8<ISDemandOnlyRewardedVideoListener> f36329c;

    public C5154k(List<NetworkSettings> list, C5445ye c5445ye, C5141c c5141c, InterfaceC5196n8<ISDemandOnlyRewardedVideoListener> interfaceC5196n8, String str, String str2, InterfaceC4969e5 interfaceC4969e5) {
        String m23056d = IronSourceUtils.m23056d();
        boolean m24848d = c5445ye.m24848d();
        C5162f c5162f = new C5162f(c5445ye.m24855k(), m23056d);
        this.f36328b = new ConcurrentHashMap<>();
        this.f36327a = interfaceC4969e5;
        this.f36329c = interfaceC5196n8;
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter m22547a = c5141c.m22547a(networkSettings, networkSettings.getRewardedVideoSettings(), true);
                if (m22547a != null) {
                    C5155l c5155l = new C5155l(str, str2, networkSettings, this.f36329c.mo23118a(networkSettings.getSubProviderId()), c5445ye.m24853i(), m22547a, new C5161e(c5162f));
                    c5155l.m22684a(m24848d);
                    this.f36328b.put(networkSettings.getSubProviderId(), c5155l);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.c
    /* renamed from: a */
    public void mo22658a(InterfaceC5151h.d dVar) {
        String mo22645e = dVar.mo22645e();
        try {
            C5155l c5155l = this.f36328b.get(mo22645e);
            if (c5155l == null) {
                this.f36327a.mo21569a(EnumC3544O5.f29252W0, mo22645e);
                IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
                IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
                this.f36329c.mo23118a(mo22645e).onRewardedVideoAdLoadFailed(mo22645e, buildNonExistentInstanceError);
                return;
            }
            if (dVar.mo22644c()) {
                c5155l.mo22676b(new InterfaceC5158o.a(C4936ca.m21304b(C3292A5.m17585b().m17587c(), dVar.mo22643b())));
            } else {
                c5155l.mo22677c();
            }
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceError buildLoadFailedError = ErrorBuilder.buildLoadFailedError("loadRewardedVideo exception " + e.getMessage());
            IronLog.API.error(buildLoadFailedError.getErrorMessage());
            this.f36329c.mo23118a(mo22645e).onRewardedVideoAdLoadFailed(mo22645e, buildLoadFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.c
    /* renamed from: b */
    public void mo22660b(String str) {
        try {
            C5155l c5155l = this.f36328b.get(str);
            if (c5155l != null) {
                c5155l.mo22678d();
                return;
            }
            this.f36327a.mo21569a(EnumC3544O5.f29260X0, str);
            IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT);
            IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
            this.f36329c.mo23118a(str).onRewardedVideoAdShowFailed(str, buildNonExistentInstanceError);
        } catch (Exception e) {
            C3327C4.m17884d().m17887a(e);
            IronSourceError buildShowFailedError = ErrorBuilder.buildShowFailedError(IronSourceConstants.REWARDED_VIDEO_AD_UNIT, "showRewardedVideo exception " + e.getMessage());
            IronLog.API.error(buildShowFailedError.getErrorMessage());
            this.f36329c.mo23118a(str).onRewardedVideoAdShowFailed(str, buildShowFailedError);
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.c
    /* renamed from: a */
    public boolean mo22659a(String str) {
        C5155l c5155l = this.f36328b.get(str);
        if (c5155l == null) {
            this.f36327a.mo21569a(EnumC3544O5.f29244V0, str);
            return false;
        }
        return c5155l.mo22675a();
    }

    /* renamed from: a */
    public ConcurrentHashMap<String, C5155l> m22661a() {
        return this.f36328b;
    }
}
