package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.gatewayclient.RequestPolicy;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;
import p000.C12290nj2;

@Metadata(m32049d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/CommonUniversalRequestTtlValidator;", "Lcom/unity3d/ads/core/domain/events/UniversalRequestTtlValidator;", "<init>", "()V", "Lnj2;", "universalRequest", "Lcom/unity3d/ads/gatewayclient/RequestPolicy;", "requestPolicy", "", "invoke", "(Lnj2;Lcom/unity3d/ads/gatewayclient/RequestPolicy;)Z", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class CommonUniversalRequestTtlValidator implements UniversalRequestTtlValidator {
    @Override // com.unity3d.ads.core.domain.events.UniversalRequestTtlValidator
    public boolean invoke(C12290nj2 universalRequest, RequestPolicy requestPolicy) {
        AbstractC10379bz0.m10865q(universalRequest, "universalRequest");
        AbstractC10379bz0.m10865q(requestPolicy, "requestPolicy");
        return System.currentTimeMillis() - (universalRequest.m32806i().m32525n().m7367i().m16812h() * ((long) 1000)) < ((long) requestPolicy.getMaxDuration());
    }
}
