package com.unity3d.ads.core.domain.events;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.C8479y5;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.events.AdRevenueObserver$invoke$2", m28806f = "AdRevenueObserver.kt", m28807l = {36, 37}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Ly5;", "currentAdRevenueEventRequest", "LTi2;", "<anonymous>", "(Ly5;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class AdRevenueObserver$invoke$2 extends P32 implements Function2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AdRevenueObserver this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdRevenueObserver$invoke$2(AdRevenueObserver adRevenueObserver, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = adRevenueObserver;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        AdRevenueObserver$invoke$2 adRevenueObserver$invoke$2 = new AdRevenueObserver$invoke$2(this.this$0, interfaceC8489yF);
        adRevenueObserver$invoke$2.L$0 = obj;
        return adRevenueObserver$invoke$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C8479y5 c8479y5, InterfaceC8489yF interfaceC8489yF) {
        return ((AdRevenueObserver$invoke$2) create(c8479y5, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|2|(2:26|(1:(4:29|30|16|17)(2:31|32))(1:33))(4:4|5|6|(2:8|9))|11|12|13|14|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0076, code lost:
    
        if (com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r3, null, r5, r6, r7, null, r9, 17, null) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0079, code lost:
    
        r0 = e;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r12.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L22
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L12
        Lf:
            r9 = r12
            goto L8a
        L12:
            r0 = move-exception
            r13 = r0
            r9 = r12
            goto L7f
        L16:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1e:
            p000.AbstractC13426uh0.m34954S(r13)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L12
            goto L55
        L22:
            p000.AbstractC13426uh0.m34954S(r13)
            java.lang.Object r13 = r12.L$0
            y5 r13 = (p000.C8479y5) r13
            jj2 r1 = p000.C11801kj2.m32032u()     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            java.lang.String r4 = "newBuilder(...)"
            p000.AbstractC10379bz0.m10864p(r1, r4)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            java.lang.String r4 = "value"
            p000.AbstractC10379bz0.m10865q(r13, r4)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            r1.m31750f(r13)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.google.protobuf.e r13 = r1.build()     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            java.lang.String r1 = "build(...)"
            p000.AbstractC10379bz0.m10864p(r13, r1)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            kj2 r13 = (p000.C11801kj2) r13     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.unity3d.ads.core.domain.events.AdRevenueObserver r1 = r12.this$0     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.unity3d.ads.core.domain.GetUniversalRequestForPayLoad r1 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGetUniversalRequestForPayLoad$p(r1)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            r12.label = r3     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            java.lang.Object r13 = r1.invoke(r13, r12)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            if (r13 != r0) goto L55
            r9 = r12
            goto L78
        L55:
            r5 = r13
            nj2 r5 = (p000.C12290nj2) r5     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.unity3d.ads.core.domain.events.AdRevenueObserver r13 = r12.this$0     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.unity3d.ads.gatewayclient.GatewayClient r3 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGatewayClient$p(r13)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.unity3d.ads.core.domain.events.AdRevenueObserver r13 = r12.this$0     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.unity3d.ads.core.domain.GetRequestPolicy r13 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getGetRequestPolicy$p(r13)     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.unity3d.ads.gatewayclient.RequestPolicy r6 = r13.invoke()     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            com.unity3d.ads.core.data.model.OperationType r7 = com.unity3d.ads.core.data.model.OperationType.AD_REVENUE_EVENT     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            r12.label = r2     // Catch: com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> Lf java.lang.Exception -> L7c
            r4 = 0
            r8 = 0
            r10 = 17
            r11 = 0
            r9 = r12
            java.lang.Object r13 = com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Exception -> L79 com.unity3d.ads.core.data.model.exception.UnityAdsNetworkException -> L8a
            if (r13 != r0) goto L8a
        L78:
            return r0
        L79:
            r0 = move-exception
        L7a:
            r13 = r0
            goto L7f
        L7c:
            r0 = move-exception
            r9 = r12
            goto L7a
        L7f:
            com.unity3d.ads.core.domain.events.AdRevenueObserver r0 = r9.this$0
            com.unity3d.ads.core.log.Logger r0 = com.unity3d.ads.core.domain.events.AdRevenueObserver.access$getLogger$p(r0)
            java.lang.String r1 = "Unexpected error processing ad revenue event"
            r0.trace(r1, r13)
        L8a:
            Ti2 r13 = p000.Ti2.f14964a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.events.AdRevenueObserver$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
