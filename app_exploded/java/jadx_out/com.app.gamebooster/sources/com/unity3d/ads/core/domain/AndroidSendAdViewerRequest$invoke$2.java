package com.unity3d.ads.core.domain;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.AbstractC8264us;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$2", m28806f = "AndroidSendAdViewerRequest.kt", m28807l = {21, 23}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LSG;", "LN5;", "kotlin.jvm.PlatformType", "<anonymous>", "(LSG;)LN5;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class AndroidSendAdViewerRequest$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ AbstractC8264us $opportunityId;
    final /* synthetic */ AbstractC8264us $payload;
    int label;
    final /* synthetic */ AndroidSendAdViewerRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidSendAdViewerRequest$invoke$2(AndroidSendAdViewerRequest androidSendAdViewerRequest, AbstractC8264us abstractC8264us, AbstractC8264us abstractC8264us2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = androidSendAdViewerRequest;
        this.$opportunityId = abstractC8264us;
        this.$payload = abstractC8264us2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidSendAdViewerRequest$invoke$2(this.this$0, this.$opportunityId, this.$payload, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidSendAdViewerRequest$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0053, code lost:
    
        if (r13 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0055, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002f, code lost:
    
        if (r13 == r0) goto L15;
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
            if (r1 == 0) goto L1c
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p000.AbstractC13426uh0.m34954S(r13)
            goto L56
        L10:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L18:
            p000.AbstractC13426uh0.m34954S(r13)
            goto L32
        L1c:
            p000.AbstractC13426uh0.m34954S(r13)
            com.unity3d.ads.core.domain.AndroidSendAdViewerRequest r13 = r12.this$0
            com.unity3d.ads.core.domain.GetAdViewerRequest r13 = com.unity3d.ads.core.domain.AndroidSendAdViewerRequest.access$getGetAdViewerRequest$p(r13)
            us r1 = r12.$opportunityId
            us r4 = r12.$payload
            r12.label = r3
            java.lang.Object r13 = r13.invoke(r1, r4, r12)
            if (r13 != r0) goto L32
            goto L55
        L32:
            r5 = r13
            nj2 r5 = (p000.C12290nj2) r5
            com.unity3d.ads.core.domain.AndroidSendAdViewerRequest r13 = r12.this$0
            com.unity3d.ads.core.domain.GetRequestPolicy r13 = com.unity3d.ads.core.domain.AndroidSendAdViewerRequest.access$getGetRequestPolicy$p(r13)
            com.unity3d.ads.gatewayclient.RequestPolicy r6 = r13.invoke()
            com.unity3d.ads.core.domain.AndroidSendAdViewerRequest r13 = r12.this$0
            com.unity3d.ads.gatewayclient.GatewayClient r3 = com.unity3d.ads.core.domain.AndroidSendAdViewerRequest.access$getGatewayClient$p(r13)
            com.unity3d.ads.core.data.model.OperationType r7 = com.unity3d.ads.core.data.model.OperationType.AD_VIEWER_REQUEST
            r12.label = r2
            r4 = 0
            r8 = 0
            r10 = 17
            r11 = 0
            r9 = r12
            java.lang.Object r13 = com.unity3d.ads.gatewayclient.GatewayClient.DefaultImpls.request$default(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            if (r13 != r0) goto L56
        L55:
            return r0
        L56:
            rj2 r13 = (p000.C12945rj2) r13
            qj2 r13 = r13.m33948h()
            N5 r13 = r13.m33676h()
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidSendAdViewerRequest$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
