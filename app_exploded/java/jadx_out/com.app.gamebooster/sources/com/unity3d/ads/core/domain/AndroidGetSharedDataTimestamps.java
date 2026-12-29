package com.unity3d.ads.core.domain;

import android.os.SystemClock;
import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3091j;
import com.unity3d.ads.core.data.datasource.ForegroundDurationReader;
import com.unity3d.ads.core.extensions.TimestampExtensionsKt;
import com.unity3d.services.core.properties.SdkProperties;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C9683Tb2;
import p000.C9737Ub2;

@Metadata(m32049d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\t¨\u0006\n"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetSharedDataTimestamps;", "Lcom/unity3d/ads/core/domain/GetSharedDataTimestamps;", "Lcom/unity3d/ads/core/data/datasource/ForegroundDurationReader;", "foregroundDurationReader", "<init>", "(Lcom/unity3d/ads/core/data/datasource/ForegroundDurationReader;)V", "LUb2;", "invoke", "()LUb2;", "Lcom/unity3d/ads/core/data/datasource/ForegroundDurationReader;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidGetSharedDataTimestamps implements GetSharedDataTimestamps {
    private final ForegroundDurationReader foregroundDurationReader;

    public AndroidGetSharedDataTimestamps(ForegroundDurationReader foregroundDurationReader) {
        AbstractC10379bz0.m10865q(foregroundDurationReader, "foregroundDurationReader");
        this.foregroundDurationReader = foregroundDurationReader;
    }

    @Override // com.unity3d.ads.core.domain.GetSharedDataTimestamps
    public C9737Ub2 invoke() {
        C9683Tb2 m7366j = C9737Ub2.m7366j();
        AbstractC10379bz0.m10864p(m7366j, "newBuilder(...)");
        C3091j fromMillis = TimestampExtensionsKt.fromMillis(System.currentTimeMillis());
        AbstractC10379bz0.m10865q(fromMillis, "value");
        m7366j.m7030d(fromMillis);
        m7366j.m7029c(SystemClock.elapsedRealtime() - SdkProperties.getInitializationTime());
        m7366j.m7028b(this.foregroundDurationReader.getSessionDurationInForegroundMs());
        AbstractC3086e build = m7366j.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C9737Ub2) build;
    }
}
