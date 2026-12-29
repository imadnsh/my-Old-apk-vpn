package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.m2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class C6003m2 extends AbstractC5951h1 {

    /* renamed from: c */
    public Long f41936c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6003m2(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        AbstractC10379bz0.m10865q(sDKMetricType, "metricType");
    }

    /* renamed from: a */
    public final void m27871a(Long l) {
        this.f41936c = l;
    }

    /* renamed from: c */
    public final long m27872c() {
        Long l = this.f41936c;
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }
}
