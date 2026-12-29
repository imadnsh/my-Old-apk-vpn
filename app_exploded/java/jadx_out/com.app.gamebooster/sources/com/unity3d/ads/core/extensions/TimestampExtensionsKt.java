package com.unity3d.ads.core.extensions;

import androidx.media3.common.PlaybackException;
import com.google.protobuf.AbstractC3086e;
import com.google.protobuf.C3091j;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C9629Sb2;

@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0011\u0010\u0005\u001a\u00020\u0000*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m32050d2 = {"", "millis", "Lcom/google/protobuf/j;", "fromMillis", "(J)Lcom/google/protobuf/j;", "duration", "(J)J", "unity-ads_defaultRelease"}, m32051k = 2, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class TimestampExtensionsKt {
    public static final long duration(long j) {
        return System.nanoTime() - j;
    }

    public static final C3091j fromMillis(long j) {
        C9629Sb2 m16810i = C3091j.m16810i();
        long j2 = 1000;
        m16810i.m6749c(j / j2);
        m16810i.m6748b((int) ((j % j2) * PlaybackException.CUSTOM_ERROR_CODE_BASE));
        AbstractC3086e build = m16810i.build();
        AbstractC10379bz0.m10864p(build, "build(...)");
        return (C3091j) build;
    }
}
