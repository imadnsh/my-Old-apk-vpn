package com.ironsource;

import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.safedk.android.internal.partials.IronSourceNetworkBridge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC8272uz;

@InterfaceC3460Jb
/* renamed from: com.ironsource.ad */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C3767ad extends AbstractC4924bh {

    /* renamed from: e */
    private final C4908b1 f30458e;

    /* renamed from: f */
    private final AbstractC3377F0 f30459f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3767ad(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0) {
        super(c4908b1, abstractC3377F0);
        AbstractC10379bz0.m10865q(c4908b1, "tools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        this.f30458e = c4908b1;
        this.f30459f = abstractC3377F0;
    }

    /* renamed from: d */
    private final C3361E2 m20452d() {
        return new C3361E2("", IronSourceNetworkBridge.jsonObjectInit(), null, 0, "");
    }

    /* renamed from: e */
    private final Map<String, C3412H> m20453e() {
        C5097kg m21763g = this.f30459f.mo17624b().m21763g();
        List<NetworkSettings> m18265n = this.f30459f.m18265n();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m18265n) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if (m21763g == null || m21763g.m22213a(networkSettings, this.f30459f.mo17624b().m21756a())) {
                if (!networkSettings.isBidder(this.f30459f.mo17624b().m21756a())) {
                    arrayList.add(obj);
                }
            }
        }
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(arrayList, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            NetworkSettings networkSettings2 = (NetworkSettings) it.next();
            linkedHashMap.put(networkSettings2.getProviderInstanceName(), new C3412H(this.f30458e, this.f30459f, networkSettings2));
        }
        return linkedHashMap;
    }

    /* renamed from: f */
    private final List<C3415H2> m20454f() {
        C5097kg m21763g = this.f30459f.mo17624b().m21763g();
        List<NetworkSettings> m18265n = this.f30459f.m18265n();
        ArrayList arrayList = new ArrayList();
        for (Object obj : m18265n) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if (m21763g == null || m21763g.m22213a(networkSettings, this.f30459f.mo17624b().m21756a())) {
                if (!networkSettings.isBidder(this.f30459f.mo17624b().m21756a())) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(AbstractC8272uz.m35021t0(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C3415H2(((NetworkSettings) it.next()).getProviderInstanceName()));
        }
        return arrayList2;
    }

    @Override // com.ironsource.AbstractC4924bh
    /* renamed from: a */
    public void mo18927a(InterfaceC3340D interfaceC3340D, InterfaceC4943ch interfaceC4943ch) {
        AbstractC10379bz0.m10865q(interfaceC3340D, "adInstanceFactory");
        AbstractC10379bz0.m10865q(interfaceC4943ch, "waterfallFetcherListener");
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f30458e, "auction disabled", (String) null, 2, (Object) null));
        m20451a(interfaceC4943ch, m20452d(), interfaceC3340D);
    }

    /* renamed from: a */
    public final void m20455a(InterfaceC4943ch interfaceC4943ch, int i, String str, String str2, InterfaceC3340D interfaceC3340D) {
        AbstractC10379bz0.m10865q(interfaceC4943ch, "waterfallFetcherListener");
        AbstractC10379bz0.m10865q(str, IronSourceConstants.AUCTION_FALLBACK);
        AbstractC10379bz0.m10865q(str2, "auctionId");
        AbstractC10379bz0.m10865q(interfaceC3340D, "adInstanceFactory");
        m20451a(interfaceC4943ch, new C3361E2(str2, IronSourceNetworkBridge.jsonObjectInit(), null, i, str), interfaceC3340D);
    }

    /* renamed from: a */
    private final void m20451a(InterfaceC4943ch interfaceC4943ch, C3361E2 c3361e2, InterfaceC3340D interfaceC3340D) {
        IronLog.INTERNAL.verbose(C5413x0.m24624a(this.f30458e, (String) null, (String) null, 3, (Object) null));
        interfaceC4943ch.mo20319a(AbstractC4924bh.m21251a(this, m20454f(), m20453e(), c3361e2, interfaceC3340D, null, 16, null));
    }
}
