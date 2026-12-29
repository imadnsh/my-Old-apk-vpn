package com.unity3d.ads.core.domain.exposure;

import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.CacheFile;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;

@Metadata(m32051k = 3, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CommonAdViewerExposedFunctionsKt$download$1 implements ExposedFunction {
    final /* synthetic */ AdObject $adObject;
    final /* synthetic */ CacheFile $cacheFile;
    final /* synthetic */ SessionRepository $sessionRepository;

    public CommonAdViewerExposedFunctionsKt$download$1(SessionRepository sessionRepository, CacheFile cacheFile, AdObject adObject) {
        this.$sessionRepository = sessionRepository;
        this.$cacheFile = cacheFile;
        this.$adObject = adObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    @Override // com.unity3d.ads.adplayer.ExposedFunction, kotlin.jvm.functions.Function2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(java.lang.Object[] r13, p000.InterfaceC8489yF r14) {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$download$1$invoke$1
            if (r0 == 0) goto L14
            r0 = r14
            com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$download$1$invoke$1 r0 = (com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$download$1$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.label = r1
        L12:
            r9 = r0
            goto L1a
        L14:
            com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$download$1$invoke$1 r0 = new com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$download$1$invoke$1
            r0.<init>(r12, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r9.result
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r9.label
            r2 = 1
            if (r1 == 0) goto L37
            if (r1 != r2) goto L2f
            boolean r13 = r9.Z$0
            java.lang.Object r0 = r9.L$0
            java.lang.String r0 = (java.lang.String) r0
            p000.AbstractC13426uh0.m34954S(r14)
            goto L7f
        L2f:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L37:
            p000.AbstractC13426uh0.m34954S(r14)
            r14 = 0
            r1 = r13[r14]
            java.lang.String r3 = "null cannot be cast to non-null type org.json.JSONObject"
            p000.AbstractC10379bz0.m10863o(r1, r3)
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            java.lang.String r3 = "url"
            java.lang.String r3 = r1.getString(r3)
            r4 = 2
            java.lang.Object r13 = p000.AbstractC7626li.m32263A0(r4, r13)
            r4 = r13
            org.json.JSONArray r4 = (org.json.JSONArray) r4
            java.lang.String r13 = "priority"
            int r5 = r1.optInt(r13, r14)
            com.unity3d.ads.core.data.repository.SessionRepository r13 = r12.$sessionRepository
            d51 r13 = r13.getFeatureFlags()
            boolean r13 = r13.m28707k()
            com.unity3d.ads.core.domain.CacheFile r1 = r12.$cacheFile
            p000.AbstractC10379bz0.m10862n(r3)
            r14 = r2
            r2 = r3
            com.unity3d.ads.core.data.model.AdObject r3 = r12.$adObject
            r9.L$0 = r2
            r9.Z$0 = r13
            r9.label = r14
            r6 = 0
            r7 = 0
            r8 = 0
            r10 = 112(0x70, float:1.57E-43)
            r11 = 0
            java.lang.Object r14 = com.unity3d.ads.core.domain.CacheFile.DefaultImpls.invoke$default(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r14 != r0) goto L7e
            return r0
        L7e:
            r0 = r2
        L7f:
            com.unity3d.ads.core.data.model.CacheResult r14 = (com.unity3d.ads.core.data.model.CacheResult) r14
            boolean r1 = r14 instanceof com.unity3d.ads.core.data.model.CacheResult.Success
            if (r1 == 0) goto La1
            if (r13 == 0) goto L88
            return r0
        L88:
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "unity-ads-cache://unity.ads.cache/"
            r13.<init>(r0)
            com.unity3d.ads.core.data.model.CacheResult$Success r14 = (com.unity3d.ads.core.data.model.CacheResult.Success) r14
            com.unity3d.ads.core.data.model.CachedFile r14 = r14.getCachedFile()
            java.lang.String r14 = r14.getName()
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            return r13
        La1:
            boolean r13 = r14 instanceof com.unity3d.ads.core.data.model.CacheResult.Failure
            if (r13 == 0) goto Lb9
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            com.unity3d.ads.core.data.model.CacheResult$Failure r14 = (com.unity3d.ads.core.data.model.CacheResult.Failure) r14
            com.unity3d.ads.core.data.model.CacheError r14 = r14.getError()
            java.lang.String r14 = r14.name()
            java.lang.String r14 = r14.toString()
            r13.<init>(r14)
            throw r13
        Lb9:
            kotlin.NoWhenBranchMatchedException r13 = new kotlin.NoWhenBranchMatchedException
            r13.<init>()
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt$download$1.invoke(java.lang.Object[], yF):java.lang.Object");
    }
}
