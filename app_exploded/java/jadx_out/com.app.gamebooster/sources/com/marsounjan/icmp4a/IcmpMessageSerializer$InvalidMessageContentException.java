package com.marsounjan.icmp4a;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, m32050d2 = {"com/marsounjan/icmp4a/IcmpMessageSerializer$InvalidMessageContentException", "Ljava/lang/Exception;", "Lkotlin/Exception;", "icmp4a_release"}, m32051k = 1, m32052mv = {1, 9, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class IcmpMessageSerializer$InvalidMessageContentException extends Exception {

    /* renamed from: a */
    public final String f38428a;

    public IcmpMessageSerializer$InvalidMessageContentException(String str) {
        AbstractC10379bz0.m10865q(str, "message");
        this.f38428a = str;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return this.f38428a;
    }
}
