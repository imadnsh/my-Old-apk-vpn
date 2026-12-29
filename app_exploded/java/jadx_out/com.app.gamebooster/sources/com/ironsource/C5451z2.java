package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p000.AbstractC10379bz0;

/* renamed from: com.ironsource.z2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes4.dex */
public final class C5451z2 {

    /* renamed from: a */
    private final AbstractC3377F0 f38324a;

    /* renamed from: b */
    private final Map<String, Object> f38325b;

    /* renamed from: c */
    private final List<String> f38326c;

    /* renamed from: d */
    private final StringBuilder f38327d;

    /* renamed from: e */
    private C5419x6 f38328e;

    public C5451z2(AbstractC3377F0 abstractC3377F0) {
        AbstractC10379bz0.m10865q(abstractC3377F0, "adUnitData");
        this.f38324a = abstractC3377F0;
        this.f38325b = new HashMap();
        this.f38326c = new ArrayList();
        this.f38327d = new StringBuilder();
    }

    /* renamed from: a */
    public final Map<String, Object> m24865a() {
        return this.f38325b;
    }

    /* renamed from: b */
    public final List<String> m24870b() {
        return this.f38326c;
    }

    /* renamed from: c */
    public final C5419x6 m24871c() {
        return this.f38328e;
    }

    /* renamed from: d */
    public final StringBuilder m24872d() {
        return this.f38327d;
    }

    /* renamed from: e */
    public final boolean m24873e() {
        return (this.f38328e == null && this.f38325b.isEmpty() && this.f38326c.isEmpty()) ? false : true;
    }

    /* renamed from: a */
    public final void m24869a(C5419x6 c5419x6) {
        this.f38328e = c5419x6;
        if (c5419x6 != null) {
            StringBuilder sb = this.f38327d;
            sb.append(c5419x6.m17557r());
            sb.append(c5419x6.m17555p());
            sb.append(",");
        }
    }

    /* renamed from: a */
    public final void m24867a(NetworkSettings networkSettings) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        List<String> list = this.f38326c;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        AbstractC10379bz0.m10864p(providerInstanceName, "getProviderInstanceName(...)");
        list.add(providerInstanceName);
        StringBuilder sb = this.f38327d;
        sb.append(networkSettings.getInstanceType(this.f38324a.mo17624b().m21756a()));
        sb.append(networkSettings.getProviderInstanceName());
        sb.append(",");
    }

    /* renamed from: a */
    public final void m24868a(NetworkSettings networkSettings, Map<String, ? extends Object> map) {
        AbstractC10379bz0.m10865q(networkSettings, C3624Se.f29847b);
        AbstractC10379bz0.m10865q(map, "biddingData");
        String providerInstanceName = networkSettings.getProviderInstanceName();
        AbstractC10379bz0.m10864p(providerInstanceName, "getProviderInstanceName(...)");
        m24864a(providerInstanceName, networkSettings.getInstanceType(this.f38324a.mo17624b().m21756a()), map);
    }

    /* renamed from: a */
    public final void m24866a(C3470K3 c3470k3) {
        AbstractC10379bz0.m10865q(c3470k3, "biddingResponse");
        String m18788c = c3470k3.m18788c();
        AbstractC10379bz0.m10864p(m18788c, "getInstanceName(...)");
        int m18789d = c3470k3.m18789d();
        Map<String, Object> m18786a = c3470k3.m18786a();
        AbstractC10379bz0.m10864p(m18786a, "getBiddingData(...)");
        m24864a(m18788c, m18789d, m18786a);
    }

    /* renamed from: a */
    private final void m24864a(String str, int i, Map<String, ? extends Object> map) {
        this.f38325b.put(str, map);
        StringBuilder sb = this.f38327d;
        sb.append(i);
        sb.append(str);
        sb.append(",");
    }
}
