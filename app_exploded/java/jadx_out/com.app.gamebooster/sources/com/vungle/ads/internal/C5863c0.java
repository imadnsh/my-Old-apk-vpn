package com.vungle.ads.internal;

import com.iab.omid.library.vungle.internal.AbstractC3251l;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.C6362u;
import p000.AbstractC10379bz0;
import p000.EI0;
import p000.InterfaceC13254te0;

/* renamed from: com.vungle.ads.internal.c0 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class C5863c0 extends EI0 implements InterfaceC13254te0 {

    /* renamed from: a */
    public final /* synthetic */ Sdk.SDKMetric.SDKMetricType f41636a;

    /* renamed from: b */
    public final /* synthetic */ long f41637b;

    /* renamed from: c */
    public final /* synthetic */ C6362u f41638c;

    /* renamed from: d */
    public final /* synthetic */ Sdk.SDKMetric.Builder f41639d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5863c0(Sdk.SDKMetric.SDKMetricType sDKMetricType, long j, C6362u c6362u, Sdk.SDKMetric.Builder builder) {
        super(0);
        this.f41636a = sDKMetricType;
        this.f41637b = j;
        this.f41638c = c6362u;
        this.f41639d = builder;
    }

    @Override // p000.InterfaceC13254te0
    public final Object invoke() {
        String str;
        StringBuilder m17298a = AbstractC3251l.m17298a("Logging Metric ");
        m17298a.append(this.f41636a);
        m17298a.append(" with value ");
        m17298a.append(this.f41637b);
        m17298a.append(" for placement ");
        C6362u c6362u = this.f41638c;
        m17298a.append(c6362u != null ? c6362u.m28581l() : null);
        m17298a.append(" mediation:");
        m17298a.append(this.f41639d.getMediationName());
        String meta = this.f41639d.getMeta();
        AbstractC10379bz0.m10864p(meta, "metric.meta");
        if (meta.length() > 0) {
            StringBuilder m17298a2 = AbstractC3251l.m17298a(" meta:");
            m17298a2.append(this.f41639d.getMeta());
            str = m17298a2.toString();
        } else {
            str = "";
        }
        m17298a.append(str);
        return m17298a.toString();
    }
}
