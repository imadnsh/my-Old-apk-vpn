package com.vungle.ads.internal;

import com.vungle.ads.internal.protos.Sdk;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.h1 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public abstract class AbstractC5951h1 {

    /* renamed from: a */
    public Sdk.SDKMetric.SDKMetricType f41826a;

    /* renamed from: b */
    public String f41827b;

    public AbstractC5951h1(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        AbstractC10379bz0.m10865q(sDKMetricType, "metricType");
        this.f41826a = sDKMetricType;
    }

    /* renamed from: a */
    public final void m27800a(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        AbstractC10379bz0.m10865q(sDKMetricType, "<set-?>");
        this.f41826a = sDKMetricType;
    }

    /* renamed from: b */
    public final Sdk.SDKMetric.SDKMetricType m27802b() {
        return this.f41826a;
    }

    /* renamed from: a */
    public final String m27799a() {
        return this.f41827b;
    }

    /* renamed from: a */
    public final void m27801a(String str) {
        this.f41827b = str;
    }
}
