package com.unity3d.ads.core.domain;

import com.unity3d.services.core.network.model.RequestType;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest$invoke$2", m28806f = "AndroidExecuteAdViewerRequest.kt", m28807l = {28, 29}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "Lcom/unity3d/services/core/network/model/HttpResponse;", "<anonymous>", "(LSG;)Lcom/unity3d/services/core/network/model/HttpResponse;"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes3.dex */
public final class AndroidExecuteAdViewerRequest$invoke$2 extends P32 implements Function2 {
    final /* synthetic */ Object[] $parameters;
    final /* synthetic */ RequestType $type;
    int label;
    final /* synthetic */ AndroidExecuteAdViewerRequest this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidExecuteAdViewerRequest$invoke$2(Object[] objArr, AndroidExecuteAdViewerRequest androidExecuteAdViewerRequest, RequestType requestType, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$parameters = objArr;
        this.this$0 = androidExecuteAdViewerRequest;
        this.$type = requestType;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new AndroidExecuteAdViewerRequest$invoke$2(this.$parameters, this.this$0, this.$type, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((AndroidExecuteAdViewerRequest$invoke$2) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x0095, code lost:
    
        if (r0 == r6) goto L47;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r3 = r18
            TG r6 = p000.EnumC1281TG.f14601a
            int r0 = r3.label
            r1 = 2
            r2 = 1
            if (r0 == 0) goto L21
            if (r0 == r2) goto L1a
            if (r0 != r1) goto L12
            p000.AbstractC13426uh0.m34954S(r19)
            return r19
        L12:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L1a:
            p000.AbstractC13426uh0.m34954S(r19)
            r0 = r19
            goto L98
        L21:
            p000.AbstractC13426uh0.m34954S(r19)
            java.lang.Object[] r0 = r3.$parameters
            java.lang.Object r0 = p000.AbstractC7626li.m32263A0(r2, r0)
            boolean r4 = r0 instanceof java.lang.String
            r5 = 0
            if (r4 == 0) goto L32
            java.lang.String r0 = (java.lang.String) r0
            goto L33
        L32:
            r0 = r5
        L33:
            if (r0 != 0) goto L37
            java.lang.String r0 = ""
        L37:
            int r4 = r0.length()
            if (r4 <= 0) goto Lb2
            android.net.Uri r0 = android.net.Uri.parse(r0)     // Catch: java.lang.Throwable -> L47
            java.lang.String r4 = "parse(this)"
            p000.AbstractC10379bz0.m10864p(r0, r4)     // Catch: java.lang.Throwable -> L47
            goto L4c
        L47:
            r0 = move-exception
            iI1 r0 = p000.AbstractC13426uh0.m34972o(r0)
        L4c:
            boolean r4 = r0 instanceof p000.C11411iI1
            if (r4 == 0) goto L51
            r0 = r5
        L51:
            android.net.Uri r0 = (android.net.Uri) r0
            if (r0 == 0) goto L75
            com.unity3d.services.core.network.model.RequestType r4 = r3.$type
            com.unity3d.services.core.network.model.RequestType r7 = com.unity3d.services.core.network.model.RequestType.GET
            if (r4 != r7) goto L5c
            goto L5d
        L5c:
            r0 = r5
        L5d:
            if (r0 == 0) goto L75
            com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest r4 = r3.this$0
            com.unity3d.ads.core.domain.GetCachedAsset r4 = com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest.access$getGetCachedAsset$p(r4)
            android.webkit.WebResourceResponse r0 = com.unity3d.ads.core.domain.GetCachedAsset.invoke$default(r4, r0, r5, r1, r5)
            if (r0 == 0) goto L75
            java.io.InputStream r0 = r0.getData()
            if (r0 == 0) goto L75
            byte[] r5 = p000.FB1.m2173w0(r0)
        L75:
            r8 = r5
            if (r8 == 0) goto L89
            com.unity3d.services.core.network.model.HttpResponse r7 = new com.unity3d.services.core.network.model.HttpResponse
            r16 = 126(0x7e, float:1.77E-43)
            r17 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r7.<init>(r8, r9, r10, r11, r12, r13, r14, r16, r17)
            return r7
        L89:
            com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest r0 = r3.this$0
            com.unity3d.ads.core.domain.HttpClientProvider r0 = com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest.access$getHttpClientProvider$p(r0)
            r3.label = r2
            java.lang.Object r0 = r0.invoke(r3)
            if (r0 != r6) goto L98
            goto Lb0
        L98:
            com.unity3d.services.core.network.core.HttpClient r0 = (com.unity3d.services.core.network.core.HttpClient) r0
            com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest r2 = r3.this$0
            com.unity3d.services.core.network.model.RequestType r4 = r3.$type
            java.lang.Object[] r5 = r3.$parameters
            com.unity3d.services.core.network.model.HttpRequest r2 = com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest.access$createRequest(r2, r4, r5)
            r3.label = r1
            r1 = r2
            r2 = 0
            r4 = 2
            r5 = 0
            java.lang.Object r0 = com.unity3d.services.core.network.core.HttpClient.DefaultImpls.execute$default(r0, r1, r2, r3, r4, r5)
            if (r0 != r6) goto Lb1
        Lb0:
            return r6
        Lb1:
            return r0
        Lb2:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Failed requirement."
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.AndroidExecuteAdViewerRequest$invoke$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
