package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.data.model.OperationType;
import com.unity3d.ads.gatewayclient.GatewayClient;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p000.AbstractC10379bz0;

@Metadata(m32049d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ \u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0086B¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0015R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0016¨\u0006\u0017"}, m32050d2 = {"Lcom/unity3d/ads/core/domain/events/UniversalRequestEventSender;", "", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "gatewayClient", "Lcom/unity3d/ads/core/domain/events/HandleGatewayEventResponse;", "handleGatewayEventResponse", "Lcom/unity3d/ads/core/domain/events/UniversalRequestTtlValidator;", "universalRequestTtlValidator", "Lcom/unity3d/ads/core/data/model/OperationType;", "operationType", "<init>", "(Lcom/unity3d/ads/gatewayclient/GatewayClient;Lcom/unity3d/ads/core/domain/events/HandleGatewayEventResponse;Lcom/unity3d/ads/core/domain/events/UniversalRequestTtlValidator;Lcom/unity3d/ads/core/data/model/OperationType;)V", "Lnj2;", "universalRequest", "Lcom/unity3d/ads/gatewayclient/RequestPolicy;", "requestPolicy", "LTi2;", "invoke", "(Lnj2;Lcom/unity3d/ads/gatewayclient/RequestPolicy;LyF;)Ljava/lang/Object;", "Lcom/unity3d/ads/gatewayclient/GatewayClient;", "Lcom/unity3d/ads/core/domain/events/HandleGatewayEventResponse;", "Lcom/unity3d/ads/core/domain/events/UniversalRequestTtlValidator;", "Lcom/unity3d/ads/core/data/model/OperationType;", "unity-ads_defaultRelease"}, m32051k = 1, m32052mv = {2, 1, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class UniversalRequestEventSender {
    private final GatewayClient gatewayClient;
    private final HandleGatewayEventResponse handleGatewayEventResponse;
    private final OperationType operationType;
    private final UniversalRequestTtlValidator universalRequestTtlValidator;

    public UniversalRequestEventSender(GatewayClient gatewayClient, HandleGatewayEventResponse handleGatewayEventResponse, UniversalRequestTtlValidator universalRequestTtlValidator, OperationType operationType) {
        AbstractC10379bz0.m10865q(gatewayClient, "gatewayClient");
        AbstractC10379bz0.m10865q(handleGatewayEventResponse, "handleGatewayEventResponse");
        AbstractC10379bz0.m10865q(universalRequestTtlValidator, "universalRequestTtlValidator");
        AbstractC10379bz0.m10865q(operationType, "operationType");
        this.gatewayClient = gatewayClient;
        this.handleGatewayEventResponse = handleGatewayEventResponse;
        this.universalRequestTtlValidator = universalRequestTtlValidator;
        this.operationType = operationType;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:0|1|(2:3|(9:5|6|7|8|(1:(1:(2:12|13)(2:15|16))(1:17))(3:26|(2:28|(2:30|23))|24)|18|19|(2:21|(1:23))|24))|34|6|7|8|(0)(0)|18|19|(0)|24) */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x003c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0062, code lost:
    
        r0 = p000.AbstractC13426uh0.m34972o(r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invoke(p000.C12290nj2 r14, com.unity3d.ads.gatewayclient.RequestPolicy r15, p000.InterfaceC8489yF r16) {
        /*
            r13 = this;
            r0 = r16
            boolean r1 = r0 instanceof com.unity3d.ads.core.domain.events.UniversalRequestEventSender$invoke$1
            if (r1 == 0) goto L16
            r1 = r0
            com.unity3d.ads.core.domain.events.UniversalRequestEventSender$invoke$1 r1 = (com.unity3d.ads.core.domain.events.UniversalRequestEventSender$invoke$1) r1
            int r2 = r1.label
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.label = r2
        L14:
            r8 = r1
            goto L1c
        L16:
            com.unity3d.ads.core.domain.events.UniversalRequestEventSender$invoke$1 r1 = new com.unity3d.ads.core.domain.events.UniversalRequestEventSender$invoke$1
            r1.<init>(r13, r0)
            goto L14
        L1c:
            java.lang.Object r0 = r8.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r8.label
            r11 = 2
            r3 = 1
            Ti2 r12 = p000.Ti2.f14964a
            if (r2 == 0) goto L3f
            if (r2 == r3) goto L38
            if (r2 != r11) goto L30
            p000.AbstractC13426uh0.m34954S(r0)
            return r12
        L30:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r15 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r15)
            throw r14
        L38:
            p000.AbstractC13426uh0.m34954S(r0)     // Catch: java.lang.Throwable -> L3c
            goto L5f
        L3c:
            r0 = move-exception
            r14 = r0
            goto L62
        L3f:
            p000.AbstractC13426uh0.m34954S(r0)
            com.unity3d.ads.core.domain.events.UniversalRequestTtlValidator r0 = r13.universalRequestTtlValidator
            boolean r0 = r0.invoke(r14, r15)
            if (r0 != 0) goto L4b
            goto L7f
        L4b:
            com.unity3d.ads.gatewayclient.GatewayClient r2 = r13.gatewayClient     // Catch: java.lang.Throwable -> L3c
            com.unity3d.ads.core.data.model.OperationType r6 = r13.operationType     // Catch: java.lang.Throwable -> L3c
            r8.label = r3     // Catch: java.lang.Throwable -> L3c
            r3 = 0
            r7 = 0
            r9 = 17
            r10 = 0
            r4 = r14
            r5 = r15
            java.lang.Object r0 = com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L3c
            if (r0 != r1) goto L5f
            goto L7e
        L5f:
            rj2 r0 = (p000.C12945rj2) r0     // Catch: java.lang.Throwable -> L3c
            goto L66
        L62:
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r14)
        L66:
            java.lang.Throwable r14 = p000.C11574jI1.m31478a(r0)
            boolean r14 = r14 instanceof com.unity3d.ads.core.data.model.exception.GatewayException
            if (r14 == 0) goto L6f
            goto L7f
        L6f:
            com.unity3d.ads.core.domain.events.HandleGatewayEventResponse r14 = r13.handleGatewayEventResponse
            p000.AbstractC13426uh0.m34954S(r0)
            rj2 r0 = (p000.C12945rj2) r0
            r8.label = r11
            java.lang.Object r14 = r14.invoke(r0, r8)
            if (r14 != r1) goto L7f
        L7e:
            return r1
        L7f:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.UniversalRequestEventSender.invoke(nj2, com.unity3d.ads.gatewayclient.RequestPolicy, yF):java.lang.Object");
    }

    public /* synthetic */ UniversalRequestEventSender(GatewayClient gatewayClient, HandleGatewayEventResponse handleGatewayEventResponse, UniversalRequestTtlValidator universalRequestTtlValidator, OperationType operationType, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(gatewayClient, handleGatewayEventResponse, universalRequestTtlValidator, (i & 8) != 0 ? OperationType.UNIVERSAL_EVENT : operationType);
    }
}
