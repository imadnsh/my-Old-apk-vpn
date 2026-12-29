package com.adapty.internal.crossplatform;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.MB0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m32050d2 = {"Lcom/adapty/internal/crossplatform/AdaptyPlacementFetchPolicyDeserializer;", "LMB0;", "Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "<init>", "()V", "LPB0;", "json", "Ljava/lang/reflect/Type;", "typeOfT", "LLB0;", "context", "deserialize", "(LPB0;Ljava/lang/reflect/Type;LLB0;)Lcom/adapty/models/AdaptyPlacementFetchPolicy;", "crossplatform_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes5.dex */
public final class AdaptyPlacementFetchPolicyDeserializer implements MB0 {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0035  */
    @Override // p000.MB0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.adapty.models.AdaptyPlacementFetchPolicy deserialize(p000.PB0 r3, java.lang.reflect.Type r4, p000.LB0 r5) {
        /*
            r2 = this;
            java.lang.String r0 = "json"
            p000.AbstractC10379bz0.m10865q(r3, r0)
            java.lang.String r0 = "typeOfT"
            p000.AbstractC10379bz0.m10865q(r4, r0)
            java.lang.String r4 = "context"
            p000.AbstractC10379bz0.m10865q(r5, r4)
            boolean r4 = r3 instanceof p000.C11071gC0
            r5 = 0
            if (r4 == 0) goto L17
            gC0 r3 = (p000.C11071gC0) r3
            goto L18
        L17:
            r3 = r5
        L18:
            if (r3 != 0) goto L1d
            com.adapty.models.AdaptyPlacementFetchPolicy r3 = com.adapty.models.AdaptyPlacementFetchPolicy.Default
            return r3
        L1d:
            java.lang.String r4 = "type"
            PB0 r4 = r3.m29753t(r4)
            if (r4 == 0) goto L32
            boolean r0 = r4 instanceof p000.C11886lC0
            if (r0 == 0) goto L2a
            goto L2b
        L2a:
            r4 = r5
        L2b:
            if (r4 == 0) goto L32
            java.lang.String r4 = r4.mo5561n()
            goto L33
        L32:
            r4 = r5
        L33:
            if (r4 == 0) goto L9c
            int r0 = r4.hashCode()
            r1 = -1045468435(0xffffffffc1af6aed, float:-21.92721)
            if (r0 == r1) goto L60
            r3 = 659124410(0x274970ba, float:2.7955463E-15)
            if (r0 == r3) goto L54
            r3 = 1764536291(0x692cafe3, float:1.3047865E25)
            if (r0 == r3) goto L49
            goto L9c
        L49:
            java.lang.String r3 = "return_cache_data_else_load"
            boolean r3 = r4.equals(r3)
            if (r3 == 0) goto L9c
            com.adapty.models.AdaptyPlacementFetchPolicy r3 = com.adapty.models.AdaptyPlacementFetchPolicy.ReturnCacheDataElseLoad
            return r3
        L54:
            java.lang.String r3 = "reload_revalidating_cache_data"
            boolean r3 = r4.equals(r3)
            if (r3 != 0) goto L5d
            goto L9c
        L5d:
            com.adapty.models.AdaptyPlacementFetchPolicy r3 = com.adapty.models.AdaptyPlacementFetchPolicy.ReloadRevalidatingCacheData
            return r3
        L60:
            java.lang.String r0 = "return_cache_data_if_not_expired_else_load"
            boolean r4 = r4.equals(r0)
            if (r4 != 0) goto L69
            goto L9c
        L69:
            java.lang.String r4 = "max_age"
            PB0 r3 = r3.m29753t(r4)
            if (r3 == 0) goto L8c
            boolean r4 = r3 instanceof p000.C11886lC0
            if (r4 == 0) goto L76
            goto L77
        L76:
            r3 = r5
        L77:
            if (r3 == 0) goto L8c
            java.lang.Number r3 = r3.mo5560m()
            if (r3 == 0) goto L8c
            double r3 = r3.doubleValue()
            r5 = 1000(0x3e8, float:1.401E-42)
            double r0 = (double) r5
            double r3 = r3 * r0
            long r3 = (long) r3
            java.lang.Long r5 = java.lang.Long.valueOf(r3)
        L8c:
            if (r5 == 0) goto L99
            com.adapty.models.AdaptyPlacementFetchPolicy$Companion r3 = com.adapty.models.AdaptyPlacementFetchPolicy.INSTANCE
            long r4 = r5.longValue()
            com.adapty.models.AdaptyPlacementFetchPolicy r3 = r3.ReturnCacheDataIfNotExpiredElseLoad(r4)
            return r3
        L99:
            com.adapty.models.AdaptyPlacementFetchPolicy r3 = com.adapty.models.AdaptyPlacementFetchPolicy.Default
            return r3
        L9c:
            com.adapty.models.AdaptyPlacementFetchPolicy r3 = com.adapty.models.AdaptyPlacementFetchPolicy.Default
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.crossplatform.AdaptyPlacementFetchPolicyDeserializer.deserialize(PB0, java.lang.reflect.Type, LB0):com.adapty.models.AdaptyPlacementFetchPolicy");
    }
}
