package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.Refresh;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CommonAdViewerExposedFunctionsKt$refreshAdData$1 implements ExposedFunction {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ Refresh $refresh;

    public CommonAdViewerExposedFunctionsKt$refreshAdData$1(Refresh refresh, AdObject adObject) {
        this.$refresh = refresh;
        this.$adObject = adObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object[] r8, p000.InterfaceC8489yF r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1
            if (r0 == 0) goto L13
            r0 = r9
            com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1 r0 = (com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1 r0 = new com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$refreshAdData$1$invoke$1
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            java.lang.String r3 = "adDataRefreshToken"
            r4 = 0
            r5 = 0
            r6 = 1
            if (r2 == 0) goto L33
            if (r2 != r6) goto L2b
            p000.AbstractC13426uh0.m34954S(r9)
            goto L64
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            p000.AbstractC13426uh0.m34954S(r9)
            int r9 = r8.length
            if (r9 != 0) goto L3c
            rs r8 = p000.AbstractC8264us.f58684b
            goto L50
        L3c:
            r8 = r8[r5]
            java.lang.String r9 = "null cannot be cast to non-null type org.json.JSONObject"
            p000.AbstractC10379bz0.m10863o(r8, r9)
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            java.lang.String r8 = r8.optString(r3)
            p000.AbstractC10379bz0.m10862n(r8)
            us r8 = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.fromBase64$default(r8, r5, r6, r4)
        L50:
            com.unity3d.ads.core.domain.Refresh r9 = r7.$refresh
            com.unity3d.ads.core.data.model.AdObject r2 = r7.$adObject
            us r2 = r2.getOpportunityId()
            p000.AbstractC10379bz0.m10862n(r8)
            r0.label = r6
            java.lang.Object r9 = r9.invoke(r2, r8, r0)
            if (r9 != r1) goto L64
            return r1
        L64:
            c5 r9 = (p000.C1993c5) r9
            boolean r8 = r9.m10952l()
            if (r8 != 0) goto Laa
            GV0 r8 = new GV0
            r8.<init>()
            us r0 = r9.m10946e()
            java.lang.String r1 = "getAdData(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.lang.String r0 = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64$default(r0, r5, r6, r4)
            java.lang.String r1 = "adData"
            r8.put(r1, r0)
            us r0 = r9.m10947f()
            java.lang.String r1 = "getAdDataRefreshToken(...)"
            p000.AbstractC10379bz0.m10864p(r0, r1)
            java.lang.String r0 = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64$default(r0, r5, r6, r4)
            r8.put(r3, r0)
            us r9 = r9.m10950j()
            java.lang.String r0 = "getTrackingToken(...)"
            p000.AbstractC10379bz0.m10864p(r9, r0)
            java.lang.String r9 = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64$default(r9, r5, r6, r4)
            java.lang.String r0 = "trackingToken"
            r8.put(r0, r9)
            GV0 r8 = r8.m2639b()
            return r8
        Laa:
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r9 = "Refresh failed"
            r8.<init>(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$refreshAdData$1.invoke(java.lang.Object[], yF):java.lang.Object");
    }
}
