package com.ironsource.mediationsdk.demandOnly;

import com.ironsource.C3292A5;
import com.ironsource.C4936ca;
import com.ironsource.C5103l3;
import com.ironsource.EnumC3544O5;
import com.ironsource.InterfaceC4969e5;
import com.ironsource.mediationsdk.AbstractAdapter;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.C5161e;
import com.ironsource.mediationsdk.C5162f;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5152i;
import com.ironsource.mediationsdk.demandOnly.InterfaceC5158o;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: com.ironsource.mediationsdk.demandOnly.c */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C5146c implements InterfaceC5152i.a {

    /* renamed from: a */
    private ConcurrentHashMap<String, C5147d> f36264a = new ConcurrentHashMap<>();

    /* renamed from: b */
    private InterfaceC4969e5 f36265b;

    public C5146c(List<NetworkSettings> list, C5103l3 c5103l3, String str, String str2, InterfaceC4969e5 interfaceC4969e5) {
        String m23056d = IronSourceUtils.m23056d();
        boolean m22236k = c5103l3.m22236k();
        this.f36265b = interfaceC4969e5;
        C5161e c5161e = new C5161e(new C5162f(c5103l3.m22229d(), m23056d));
        for (NetworkSettings networkSettings : list) {
            if (networkSettings.isIronSource()) {
                AbstractAdapter m22547a = C5141c.m22536c().m22547a(networkSettings, networkSettings.getBannerSettings(), true);
                if (m22547a != null) {
                    C5147d c5147d = new C5147d(str, str2, networkSettings, c5103l3.m22227b(), m22547a, c5161e);
                    c5147d.m22684a(m22236k);
                    this.f36264a.put(c5147d.m22694l(), c5147d);
                }
            } else {
                IronLog.INTERNAL.error("cannot load " + networkSettings.getProviderTypeForReflection());
            }
        }
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.a
    /* renamed from: a */
    public void mo22602a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str) {
        C5147d c5147d = this.f36264a.get(str);
        if (c5147d != null) {
            c5147d.m22618a(iSDemandOnlyBannerLayout);
            return;
        }
        this.f36265b.mo21569a(EnumC3544O5.f29270Y2, str);
        IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Banner");
        IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
        iSDemandOnlyBannerLayout.getListener().m19222a(str, buildNonExistentInstanceError);
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.a
    /* renamed from: a */
    public void mo22603a(ISDemandOnlyBannerLayout iSDemandOnlyBannerLayout, String str, String str2) {
        C5147d c5147d = this.f36264a.get(str);
        if (c5147d == null) {
            this.f36265b.mo21569a(EnumC3544O5.f29270Y2, str);
            IronSourceError buildNonExistentInstanceError = ErrorBuilder.buildNonExistentInstanceError("Banner");
            IronLog.API.error(buildNonExistentInstanceError.getErrorMessage());
            iSDemandOnlyBannerLayout.getListener().m19222a(str, buildNonExistentInstanceError);
            return;
        }
        c5147d.m22619a(iSDemandOnlyBannerLayout, new InterfaceC5158o.a(C4936ca.m21304b(C3292A5.m17585b().m17587c(), str2)));
    }

    @Override // com.ironsource.mediationsdk.demandOnly.InterfaceC5152i.a
    /* renamed from: a */
    public synchronized void mo22604a(String str) {
        C5147d c5147d = this.f36264a.get(str);
        if (c5147d == null) {
            this.f36265b.mo21569a(EnumC3544O5.f29286a3, str);
            IronLog.API.error(ErrorBuilder.buildNonExistentInstanceError("Banner").getErrorMessage());
            return;
        }
        c5147d.m22622r();
    }
}
