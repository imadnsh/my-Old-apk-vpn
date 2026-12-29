package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0096B¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u000e¨\u0006\u000f"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidGetUniversalRequestForPayLoad;", "Lcom/unity3d/ads/core/domain/GetUniversalRequestForPayLoad;", "Lcom/unity3d/ads/core/domain/GetUniversalRequestSharedData;", "getUniversalRequestSharedData", "Lcom/unity3d/ads/core/domain/GetUniversalRequestCommonAttributes;", "getUniversalRequestCommonAttributes", "<init>", "(Lcom/unity3d/ads/core/domain/GetUniversalRequestSharedData;Lcom/unity3d/ads/core/domain/GetUniversalRequestCommonAttributes;)V", "Lkj2;", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "Lnj2;", "invoke", "(Lkj2;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/core/domain/GetUniversalRequestSharedData;", "Lcom/unity3d/ads/core/domain/GetUniversalRequestCommonAttributes;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidGetUniversalRequestForPayLoad implements GetUniversalRequestForPayLoad {
    private final GetUniversalRequestCommonAttributes getUniversalRequestCommonAttributes;
    private final GetUniversalRequestSharedData getUniversalRequestSharedData;

    public AndroidGetUniversalRequestForPayLoad(GetUniversalRequestSharedData getUniversalRequestSharedData, GetUniversalRequestCommonAttributes getUniversalRequestCommonAttributes) {
        AbstractC10379bz0.m10865q(getUniversalRequestSharedData, "getUniversalRequestSharedData");
        AbstractC10379bz0.m10865q(getUniversalRequestCommonAttributes, "getUniversalRequestCommonAttributes");
        this.getUniversalRequestSharedData = getUniversalRequestSharedData;
        this.getUniversalRequestCommonAttributes = getUniversalRequestCommonAttributes;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(p000.C11801kj2 r5, p000.InterfaceC8489yF r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad$invoke$1
            if (r0 == 0) goto L13
            r0 = r6
            com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad$invoke$1 r0 = (com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad$invoke$1 r0 = new com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad$invoke$1
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3f
            if (r2 != r3) goto L37
            java.lang.Object r5 = r0.L$3
            ej2 r5 = (p000.C10823ej2) r5
            java.lang.Object r1 = r0.L$2
            ej2 r1 = (p000.C10823ej2) r1
            java.lang.Object r2 = r0.L$1
            ej2 r2 = (p000.C10823ej2) r2
            java.lang.Object r0 = r0.L$0
            kj2 r0 = (p000.C11801kj2) r0
            p000.AbstractC13426uh0.m34954S(r6)
            goto L66
        L37:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L3f:
            p000.AbstractC13426uh0.m34954S(r6)
            ij2 r6 = p000.C12290nj2.m32803j()
            java.lang.String r2 = "newBuilder(...)"
            p000.AbstractC10379bz0.m10864p(r6, r2)
            ej2 r2 = new ej2
            r2.<init>(r6)
            com.unity3d.ads.core.domain.GetUniversalRequestSharedData r6 = r4.getUniversalRequestSharedData
            r0.L$0 = r5
            r0.L$1 = r2
            r0.L$2 = r2
            r0.L$3 = r2
            r0.label = r3
            java.lang.Object r6 = r6.invoke(r0)
            if (r6 != r1) goto L63
            return r1
        L63:
            r0 = r5
            r5 = r2
            r1 = r5
        L66:
            mj2 r6 = (p000.C12127mj2) r6
            r5.getClass()
            java.lang.String r3 = "value"
            p000.AbstractC10379bz0.m10865q(r6, r3)
            ij2 r5 = r5.f44361a
            r5.m30367e(r6)
            r1.getClass()
            ij2 r5 = r1.f44361a
            p000.AbstractC10379bz0.m10865q(r0, r3)
            r5.m30366d(r0)
            boolean r6 = r0.m32034s()
            if (r6 != 0) goto L95
            com.unity3d.ads.core.domain.GetUniversalRequestCommonAttributes r6 = r4.getUniversalRequestCommonAttributes
            boolean r0 = r0.m32035t()
            us r6 = r6.invoke(r0)
            if (r6 == 0) goto L95
            r5.m30365c(r6)
        L95:
            ij2 r5 = r2.f44361a
            com.google.protobuf.e r5 = r5.build()
            java.lang.String r6 = "build(...)"
            p000.AbstractC10379bz0.m10864p(r5, r6)
            nj2 r5 = (p000.C12290nj2) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidGetUniversalRequestForPayLoad.invoke(kj2, yF):java.lang.Object");
    }
}
