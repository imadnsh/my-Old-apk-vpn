package com.unity3d.ads.core.domain;

import com.unity3d.ads.gatewayclient.GatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.AbstractC0685KG;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0096B¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0015¨\u0006\u0016"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/AndroidSendAdViewerRequest;", "Lcom/unity3d/ads/core/domain/SendAdViewerRequest;", "LKG;", "defaultDispatcher", "Lcom/unity3d/ads/core/domain/GetAdViewerRequest;", "getAdViewerRequest", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "getRequestPolicy", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "gatewayClient", "<init>", "(LKG;Lcom/unity3d/ads/core/domain/GetAdViewerRequest;Lcom/unity3d/ads/core/domain/GetRequestPolicy;Lcom/unity3d/ads/gatewayclient/GatewayClient;)V", "Lus;", "opportunityId", HandleInvocationsFromAdViewer.KEY_PAYLOAD, "LN5;", "invoke", "(Lus;Lus;LyF;)Ljava/lang/Object;", "LKG;", "Lcom/unity3d/ads/core/domain/GetAdViewerRequest;", "Lcom/unity3d/ads/core/domain/GetRequestPolicy;", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidSendAdViewerRequest implements SendAdViewerRequest {
    private final AbstractC0685KG defaultDispatcher;
    private final GatewayClient gatewayClient;
    private final GetAdViewerRequest getAdViewerRequest;
    private final GetRequestPolicy getRequestPolicy;

    public AndroidSendAdViewerRequest(AbstractC0685KG abstractC0685KG, GetAdViewerRequest getAdViewerRequest, GetRequestPolicy getRequestPolicy, GatewayClient gatewayClient) {
        AbstractC10379bz0.m10865q(abstractC0685KG, "defaultDispatcher");
        AbstractC10379bz0.m10865q(getAdViewerRequest, "getAdViewerRequest");
        AbstractC10379bz0.m10865q(getRequestPolicy, "getRequestPolicy");
        AbstractC10379bz0.m10865q(gatewayClient, "gatewayClient");
        this.defaultDispatcher = abstractC0685KG;
        this.getAdViewerRequest = getAdViewerRequest;
        this.getRequestPolicy = getRequestPolicy;
        this.gatewayClient = gatewayClient;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    @Override // com.unity3d.ads.core.domain.SendAdViewerRequest
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object invoke(p000.AbstractC8264us r6, p000.AbstractC8264us r7, p000.InterfaceC8489yF r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$1
            if (r0 == 0) goto L13
            r0 = r8
            com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$1 r0 = (com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$1 r0 = new com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$1
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            p000.AbstractC13426uh0.m34954S(r8)
            goto L43
        L27:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L2f:
            p000.AbstractC13426uh0.m34954S(r8)
            KG r8 = r5.defaultDispatcher
            com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$2 r2 = new com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$2
            r4 = 0
            r2.<init>(r5, r6, r7, r4)
            r0.label = r3
            java.lang.Object r8 = p000.AbstractC13263th0.m34711c0(r8, r2, r0)
            if (r8 != r1) goto L43
            return r1
        L43:
            java.lang.String r6 = "withContext(...)"
            p000.AbstractC10379bz0.m10864p(r8, r6)
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidSendAdViewerRequest.invoke(us, us, yF):java.lang.Object");
    }
}
