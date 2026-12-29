package com.unity3d.ads.adplayer;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.json.JSONArray;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7", m28806f = "CommonWebViewBridge.kt", m28807l = {127, 128}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class CommonWebViewBridge$handleInvocation$7 extends P32 implements Function2 {
    final /* synthetic */ String $callback;
    final /* synthetic */ String $location;
    final /* synthetic */ JSONArray $parameters;
    Object L$0;
    int label;
    final /* synthetic */ CommonWebViewBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonWebViewBridge$handleInvocation$7(String str, JSONArray jSONArray, CommonWebViewBridge commonWebViewBridge, String str2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$location = str;
        this.$parameters = jSONArray;
        this.this$0 = commonWebViewBridge;
        this.$callback = str2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new CommonWebViewBridge$handleInvocation$7(this.$location, this.$parameters, this.this$0, this.$callback, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((CommonWebViewBridge$handleInvocation$7) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x004e, code lost:
    
        if (r6 == r0) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (r6.emit(r1, r5) == r0) goto L15;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L18
            if (r1 != r2) goto L10
            p000.AbstractC13426uh0.m34954S(r6)
            goto L51
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            java.lang.Object r1 = r5.L$0
            com.unity3d.ads.adplayer.Invocation r1 = (com.unity3d.ads.adplayer.Invocation) r1
            p000.AbstractC13426uh0.m34954S(r6)
            goto L41
        L20:
            p000.AbstractC13426uh0.m34954S(r6)
            com.unity3d.ads.adplayer.Invocation r1 = new com.unity3d.ads.adplayer.Invocation
            java.lang.String r6 = r5.$location
            org.json.JSONArray r4 = r5.$parameters
            java.lang.Object[] r4 = com.unity3d.ads.core.extensions.JSONArrayExtensionsKt.toTypedArray(r4)
            r1.<init>(r6, r4)
            com.unity3d.ads.adplayer.CommonWebViewBridge r6 = r5.this$0
            S31 r6 = com.unity3d.ads.adplayer.CommonWebViewBridge.access$get_onInvocation$p(r6)
            r5.L$0 = r1
            r5.label = r3
            java.lang.Object r6 = r6.emit(r1, r5)
            if (r6 != r0) goto L41
            goto L50
        L41:
            com.unity3d.ads.adplayer.CommonWebViewBridge r6 = r5.this$0
            java.lang.String r3 = r5.$callback
            r4 = 0
            r5.L$0 = r4
            r5.label = r2
            java.lang.Object r6 = com.unity3d.ads.adplayer.CommonWebViewBridge.access$handleInvocationResult(r6, r1, r3, r5)
            if (r6 != r0) goto L51
        L50:
            return r0
        L51:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.adplayer.CommonWebViewBridge$handleInvocation$7.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
