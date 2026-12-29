package com.ironsource;

import com.ironsource.C3452J3;
import com.ironsource.environment.thread.AbstractRunnableC4983a;
import com.ironsource.mediationsdk.C5141c;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;
import p000.AbstractC11112gW0;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.RunnableC12808qs1;
import p000.Uz2;

/* renamed from: com.ironsource.i2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class C5045i2 {

    /* renamed from: a */
    private final C4908b1 f35211a;

    /* renamed from: b */
    private final AbstractC3377F0 f35212b;

    /* renamed from: c */
    private final String f35213c;

    /* renamed from: d */
    private final Map<String, C3412H> f35214d;

    /* renamed from: e */
    private final C5451z2 f35215e;

    /* renamed from: f */
    private final List<CallableC3398G3> f35216f;

    /* renamed from: g */
    private final boolean f35217g;

    /* renamed from: com.ironsource.i2$a */
    public static final class a extends AbstractRunnableC4983a {

        /* renamed from: b */
        final /* synthetic */ C3452J3 f35218b;

        /* renamed from: c */
        final /* synthetic */ C5045i2 f35219c;

        /* renamed from: d */
        final /* synthetic */ C3452J3.b f35220d;

        public a(C3452J3 c3452j3, C5045i2 c5045i2, C3452J3.b bVar) {
            this.f35218b = c3452j3;
            this.f35219c = c5045i2;
            this.f35220d = bVar;
        }

        @Override // com.ironsource.environment.thread.AbstractRunnableC4983a
        /* renamed from: a */
        public void mo20287a() {
            this.f35218b.m18688a(this.f35219c.m21983e(), this.f35220d, this.f35219c.f35212b.m18258f(), TimeUnit.MILLISECONDS);
        }
    }

    /* renamed from: com.ironsource.i2$c */
    public static final class c implements C3452J3.b {

        /* renamed from: b */
        final /* synthetic */ d f35223b;

        public c(d dVar) {
            this.f35223b = dVar;
        }

        @Override // com.ironsource.C3452J3.b
        /* renamed from: a */
        public void mo18689a(List<? extends C3470K3> list, long j, List<String> list2) {
            AbstractC10379bz0.m10865q(list, "biddingDataList");
            AbstractC10379bz0.m10865q(list2, "reachedTimeout");
            C5045i2.this.f35211a.m18872a(new Uz2(C5045i2.this, j, list, list2, this.f35223b));
        }

        @Override // com.ironsource.C3452J3.b
        public void onFailure(String str) {
            AbstractC10379bz0.m10865q(str, "error");
            C5045i2.this.f35211a.m18872a(new RunnableC12808qs1(C5045i2.this, str, this.f35223b, 24));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m21988a(C5045i2 c5045i2, long j, List list, List list2, d dVar) {
            c5045i2.m21974a(j, list, list2, dVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static final void m21989a(C5045i2 c5045i2, String str, d dVar) {
            c5045i2.f35211a.m24638f().m19312g().m17949a(str);
            dVar.mo19013a(c5045i2, str);
        }
    }

    /* renamed from: com.ironsource.i2$d */
    public interface d {
        /* renamed from: a */
        void mo19012a(C5045i2 c5045i2);

        /* renamed from: a */
        void mo19013a(C5045i2 c5045i2, String str);
    }

    public C5045i2(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, C5419x6 c5419x6, String str) {
        AbstractC10379bz0.m10865q(c4908b1, "adTools");
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        this.f35211a = c4908b1;
        this.f35212b = abstractC3377F0;
        this.f35213c = str;
        this.f35214d = m21970a();
        this.f35215e = new C5451z2(abstractC3377F0);
        this.f35216f = new ArrayList();
        this.f35217g = abstractC3377F0.m18257e().m18684r();
        b m21978b = m21978b();
        C5097kg m21763g = abstractC3377F0.mo17624b().m21763g();
        boolean z = C4957dc.f34873x.m21537d().mo20259h().mo18061C() && (abstractC3377F0.mo17624b().m21756a() == IronSource.EnumC5137a.INTERSTITIAL || abstractC3377F0.mo17624b().m21756a() == IronSource.EnumC5137a.REWARDED_VIDEO);
        for (NetworkSettings networkSettings : abstractC3377F0.m18265n()) {
            if (m21763g == null || m21763g.m22213a(networkSettings, this.f35212b.mo17624b().m21756a())) {
                AdData mo18250a = this.f35212b.mo18250a(networkSettings);
                if (networkSettings.isBidder(this.f35212b.mo17624b().m21756a())) {
                    Object m21979b = this.f35217g ? m21979b(networkSettings.getProviderName()) : m21968a(networkSettings);
                    if (m21979b instanceof InterfaceC3434I3) {
                        this.f35216f.add(new CallableC3398G3(networkSettings.getInstanceType(this.f35212b.mo17624b().m21756a()), networkSettings.getProviderInstanceName(), mo18250a, (InterfaceC3434I3) m21979b, m21978b, networkSettings));
                    } else {
                        this.f35211a.m24638f().m19313h().m18477g(m21979b == null ? AbstractC8323vk.m35202m("prepareAuctionCandidates - could not load network adapter ", networkSettings.getProviderName()) : AbstractC8323vk.m35203n("network adapter ", networkSettings.getProviderName(), " does not implementing BiddingDataInterface"));
                    }
                } else if (!z) {
                    this.f35215e.m24867a(networkSettings);
                }
            }
        }
        this.f35215e.m24869a(c5419x6);
    }

    /* renamed from: c */
    public final Map<String, C3412H> m21981c() {
        return this.f35214d;
    }

    /* renamed from: d */
    public final C5451z2 m21982d() {
        return this.f35215e;
    }

    /* renamed from: e */
    public final List<CallableC3398G3> m21983e() {
        return this.f35216f;
    }

    /* renamed from: f */
    public final String m21984f() {
        return this.f35213c;
    }

    /* renamed from: g */
    public final boolean m21985g() {
        return !this.f35216f.isEmpty();
    }

    /* renamed from: h */
    public final boolean m21986h() {
        return this.f35215e.m24873e();
    }

    /* renamed from: i */
    public final boolean m21987i() {
        return this.f35217g;
    }

    /* renamed from: b */
    private final b m21978b() {
        return new b();
    }

    /* renamed from: b */
    private final C3452J3.b m21977b(d dVar) {
        return new c(dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final BaseAdAdapter<?, ?> m21979b(String str) {
        C3412H c3412h = this.f35214d.get(str);
        if (c3412h != null) {
            return c3412h.m18496b();
        }
        return null;
    }

    /* renamed from: com.ironsource.i2$b */
    public static final class b implements InterfaceC3416H3 {
        public b() {
        }

        @Override // com.ironsource.InterfaceC3416H3
        /* renamed from: a */
        public void mo18520a(NetworkSettings networkSettings) {
            AdapterBaseInterface m21968a;
            if (C5045i2.this.m21987i()) {
                m21968a = null;
                BaseAdAdapter m21979b = C5045i2.this.m21979b(networkSettings != null ? networkSettings.getProviderName() : null);
                if (m21979b != null) {
                    m21968a = m21979b.getNetworkAdapter();
                }
            } else {
                m21968a = C5045i2.this.m21968a(networkSettings);
            }
            if (m21968a != null) {
                C5045i2.this.f35211a.m24638f().m19312g().m17954b(C5045i2.this.m21972a(networkSettings, m21968a));
            }
        }

        @Override // com.ironsource.InterfaceC3416H3
        /* renamed from: a */
        public void mo18521a(String str) {
            C5045i2.this.f35211a.m24638f().m19313h().m18477g(str);
        }
    }

    /* renamed from: a */
    private final Map<String, C3412H> m21970a() {
        List<NetworkSettings> m18265n = this.f35212b.m18265n();
        int m29786e0 = AbstractC11112gW0.m29786e0(AbstractC8272uz.m35021t0(m18265n, 10));
        if (m29786e0 < 16) {
            m29786e0 = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(m29786e0);
        Iterator<T> it = m18265n.iterator();
        while (it.hasNext()) {
            C3412H c3412h = new C3412H(this.f35211a, this.f35212b, (NetworkSettings) it.next());
            linkedHashMap.put(c3412h.m18497c(), c3412h);
        }
        return linkedHashMap;
    }

    /* renamed from: a */
    public final void m21980a(d dVar) {
        AbstractC10379bz0.m10865q(dVar, "biddingDataListener");
        C3452J3 c3452j3 = new C3452J3();
        C3452J3.b m21977b = m21977b(dVar);
        this.f35211a.m24638f().m19312g().m17948a(this.f35212b.m18258f());
        this.f35211a.m21166a((AbstractRunnableC4983a) new a(c3452j3, this, m21977b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m21974a(long j, List<? extends C3470K3> list, List<String> list2, d dVar) {
        this.f35211a.m24638f().m19312g().m17953b(j);
        for (C3470K3 c3470k3 : list) {
            String m18788c = c3470k3.m18788c();
            AbstractC10379bz0.m10864p(m18788c, "getInstanceName(...)");
            Map<String, Object> m21973a = m21973a(m18788c);
            if (c3470k3.m18786a() != null) {
                this.f35215e.m24866a(c3470k3);
                this.f35211a.m24638f().m19312g().m17951a(m21973a, c3470k3.m18790e());
            } else {
                this.f35211a.m24638f().m19312g().m17952a(m21973a, c3470k3.m18790e(), c3470k3.m18787b());
            }
        }
        Iterator<String> it = list2.iterator();
        while (it.hasNext()) {
            this.f35211a.m24638f().m19312g().m17955b(m21973a(it.next()), j);
        }
        dVar.mo19012a(this);
    }

    /* renamed from: a */
    private final Map<String, Object> m21973a(String str) {
        AdapterBaseInterface m21968a;
        NetworkSettings m18251a = this.f35212b.m18251a(str);
        if (this.f35217g) {
            BaseAdAdapter<?, ?> m21979b = m21979b(str);
            m21968a = m21979b != null ? m21979b.getNetworkAdapter() : null;
        } else {
            m21968a = m21968a(m18251a);
        }
        return m21972a(m18251a, m21968a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final Map<String, Object> m21972a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        String providerDefaultInstance;
        HashMap hashMap = new HashMap();
        if (networkSettings != null) {
            try {
                providerDefaultInstance = networkSettings.getProviderDefaultInstance();
            } catch (Exception e) {
                C3327C4.m17884d().m17887a(e);
                IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.INTERNAL, "getProviderEventData " + (networkSettings != null ? networkSettings.getProviderDefaultInstance() : null), e);
                return hashMap;
            }
        } else {
            providerDefaultInstance = null;
        }
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER, providerDefaultInstance);
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, adapterBaseInterface != null ? adapterBaseInterface.getAdapterVersion() : null);
        hashMap.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, adapterBaseInterface != null ? adapterBaseInterface.getNetworkSDKVersion() : null);
        hashMap.put("spId", networkSettings != null ? networkSettings.getSubProviderId() : null);
        hashMap.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        hashMap.put("instanceType", networkSettings != null ? Integer.valueOf(networkSettings.getInstanceType(this.f35212b.mo17624b().m21756a())) : null);
        return hashMap;
    }

    public /* synthetic */ C5045i2(C4908b1 c4908b1, AbstractC3377F0 abstractC3377F0, C5419x6 c5419x6, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4908b1, abstractC3377F0, (i & 4) != 0 ? null : c5419x6, (i & 8) != 0 ? null : str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final AdapterBaseInterface m21968a(NetworkSettings networkSettings) {
        return C5141c.m22536c().m22553b(networkSettings, this.f35212b.mo17624b().m21756a(), this.f35212b.mo17624b().m21758b());
    }
}
