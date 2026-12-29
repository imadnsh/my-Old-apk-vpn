package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.domain.SendPrivacyUpdateRequest;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1 implements ExposedFunction {
    final /* synthetic */ SendPrivacyUpdateRequest $sendPrivacyUpdateRequest;

    public CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1(SendPrivacyUpdateRequest sendPrivacyUpdateRequest) {
        this.$sendPrivacyUpdateRequest = sendPrivacyUpdateRequest;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object[] r9, p000.InterfaceC8489yF r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof com.unity3d.ads.core.domain.exposure.C5791x9d370ad6
            if (r0 == 0) goto L13
            r0 = r10
            com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1 r0 = (com.unity3d.ads.core.domain.exposure.C5791x9d370ad6) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1 r0 = new com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1$invoke$1
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 0
            java.lang.String r4 = "version"
            java.lang.String r5 = "content"
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L35
            if (r2 != r7) goto L2d
            p000.AbstractC13426uh0.m34954S(r10)
            goto L5b
        L2d:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L35:
            p000.AbstractC13426uh0.m34954S(r10)
            r9 = r9[r6]
            java.lang.String r10 = "null cannot be cast to non-null type org.json.JSONObject"
            p000.AbstractC10379bz0.m10863o(r9, r10)
            org.json.JSONObject r9 = (org.json.JSONObject) r9
            java.lang.String r10 = r9.optString(r5)
            int r9 = r9.optInt(r4)
            com.unity3d.ads.core.domain.SendPrivacyUpdateRequest r2 = r8.$sendPrivacyUpdateRequest
            p000.AbstractC10379bz0.m10862n(r10)
            us r10 = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.fromBase64$default(r10, r6, r7, r3)
            r0.label = r7
            java.lang.Object r10 = r2.invoke(r9, r10, r0)
            if (r10 != r1) goto L5b
            return r1
        L5b:
            is1 r10 = (p000.C11501is1) r10
            GV0 r9 = new GV0
            r9.<init>()
            int r0 = r10.getVersion()
            java.lang.Integer r1 = new java.lang.Integer
            r1.<init>(r0)
            r9.put(r4, r1)
            us r10 = r10.m31343e()
            java.lang.String r0 = "getContent(...)"
            p000.AbstractC10379bz0.m10864p(r10, r0)
            java.lang.String r10 = com.unity3d.ads.core.extensions.ProtobufExtensionsKt.toBase64$default(r10, r6, r7, r3)
            r9.put(r5, r10)
            GV0 r9 = r9.m2639b()
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$sendPrivacyUpdateRequest$1.invoke(java.lang.Object[], yF):java.lang.Object");
    }
}
