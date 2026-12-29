package com.unity3d.ads.core.domain.events;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/AndroidGetAdRevenueEventData;", "Lcom/unity3d/ads/core/domain/events/GetAdRevenueEventData;", "<init>", "()V", "Lcom/unity3d/ads/core/data/model/AdRevenueData;", "data", "Lw5;", "invoke", "(Lcom/unity3d/ads/core/data/model/AdRevenueData;)Lw5;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AndroidGetAdRevenueEventData implements GetAdRevenueEventData {
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0055, code lost:
    
        r4 = com.unity3d.ads.core.domain.events.AndroidGetAdRevenueEventDataKt.toProto(r4);
     */
    @Override // com.unity3d.ads.core.domain.events.GetAdRevenueEventData
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public p000.C8346w5 invoke(com.unity3d.ads.core.data.model.AdRevenueData r4) {
        /*
            r3 = this;
            java.lang.String r0 = "data"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            v5 r0 = p000.C8346w5.m35322l()
            java.lang.String r1 = "newBuilder(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.util.UUID r1 = r4.getEventId()
            us r1 = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toByteString(r1)
            java.lang.String r2 = "value"
            p000.AbstractC10379bz0.m10865q(r1, r2)
            r0.m35051e(r1)
            java.lang.Double r1 = r4.getRevenue()
            if (r1 == 0) goto L2b
            double r1 = r1.doubleValue()
            r0.m35053g(r1)
        L2b:
            java.lang.String r1 = r4.getCountryCode()
            if (r1 == 0) goto L34
            r0.m35050d(r1)
        L34:
            java.lang.String r1 = r4.getNetworkName()
            if (r1 == 0) goto L3d
            r0.m35052f(r1)
        L3d:
            java.lang.String r1 = r4.getAdUnitId()
            if (r1 == 0) goto L46
            r0.m35049c(r1)
        L46:
            java.lang.String r1 = r4.getThirdPartyAdPlacementId()
            if (r1 == 0) goto L4f
            r0.m35054h(r1)
        L4f:
            com.unity3d.ads.core.data.model.AdRevenueAdFormat r4 = r4.getAdFormat()
            if (r4 == 0) goto L5b
            e5 r4 = com.unity3d.ads.core.domain.events.AndroidGetAdRevenueEventDataKt.access$toProto(r4)
            if (r4 != 0) goto L5d
        L5b:
            e5 r4 = p000.EnumC6473e5.AD_FORMAT_UNSPECIFIED
        L5d:
            r0.m35048b(r4)
            com.google.protobuf.e r4 = r0.build()
            java.lang.String r0 = "build(...)"
            p000.AbstractC10379bz0.m10864p(r4, r0)
            w5 r4 = (p000.C8346w5) r4
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.AndroidGetAdRevenueEventData.invoke(com.unity3d.ads.core.data.model.AdRevenueData):w5");
    }
}
