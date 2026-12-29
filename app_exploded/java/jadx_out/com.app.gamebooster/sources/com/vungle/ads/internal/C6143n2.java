package com.vungle.ads.internal;

import androidx.media3.common.PlaybackException;
import com.vungle.ads.internal.protos.Sdk;
import p000.AbstractC10379bz0;

/* renamed from: com.vungle.ads.internal.n2 */
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public class C6143n2 extends AbstractC5951h1 {

    /* renamed from: c */
    public Long f42254c;

    /* renamed from: d */
    public Long f42255d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6143n2(Sdk.SDKMetric.SDKMetricType sDKMetricType) {
        super(sDKMetricType);
        AbstractC10379bz0.m10865q(sDKMetricType, "metricType");
    }

    /* renamed from: c */
    public final long m28075c() {
        long nanoTime = System.nanoTime();
        Long l = this.f42255d;
        long longValue = l != null ? l.longValue() : nanoTime;
        Long l2 = this.f42254c;
        if (l2 != null) {
            nanoTime = l2.longValue();
        }
        return (longValue - nanoTime) / PlaybackException.CUSTOM_ERROR_CODE_BASE;
    }

    /* renamed from: d */
    public void mo28076d() {
        this.f42255d = Long.valueOf(System.nanoTime());
    }

    /* renamed from: e */
    public void mo28077e() {
        this.f42254c = Long.valueOf(System.nanoTime());
    }
}
