package com.unity3d.ads.core.domain;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.domain.WebViewScreenCapture$scheduleEviction$1", m28806f = "WebViewScreenCapture.kt", m28807l = {Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE, 172}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class WebViewScreenCapture$scheduleEviction$1 extends P32 implements Function2 {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ WebViewScreenCapture this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewScreenCapture$scheduleEviction$1(WebViewScreenCapture webViewScreenCapture, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = webViewScreenCapture;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new WebViewScreenCapture$scheduleEviction$1(this.this$0, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((WebViewScreenCapture$scheduleEviction$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0033, code lost:
    
        if (p000.FB1.m2152Y(r4, r6) == r0) goto L15;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r6.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L24
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r6.L$1
            com.unity3d.ads.core.domain.WebViewScreenCapture r0 = (com.unity3d.ads.core.domain.WebViewScreenCapture) r0
            java.lang.Object r1 = r6.L$0
            kotlinx.coroutines.sync.Mutex r1 = (kotlinx.coroutines.sync.Mutex) r1
            p000.AbstractC13426uh0.m34954S(r7)
            goto L4f
        L18:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L20:
            p000.AbstractC13426uh0.m34954S(r7)
            goto L36
        L24:
            p000.AbstractC13426uh0.m34954S(r7)
            com.unity3d.ads.core.domain.WebViewScreenCapture r7 = r6.this$0
            long r4 = com.unity3d.ads.core.domain.WebViewScreenCapture.access$getCacheTtlMs$p(r7)
            r6.label = r3
            java.lang.Object r7 = p000.FB1.m2152Y(r4, r6)
            if (r7 != r0) goto L36
            goto L4c
        L36:
            com.unity3d.ads.core.domain.WebViewScreenCapture r7 = r6.this$0
            kotlinx.coroutines.sync.Mutex r7 = com.unity3d.ads.core.domain.WebViewScreenCapture.access$getMutex$p(r7)
            com.unity3d.ads.core.domain.WebViewScreenCapture r1 = r6.this$0
            r6.L$0 = r7
            r6.L$1 = r1
            r6.label = r2
            j41 r7 = (p000.C11537j41) r7
            java.lang.Object r2 = r7.m31419e(r6)
            if (r2 != r0) goto L4d
        L4c:
            return r0
        L4d:
            r0 = r1
            r1 = r7
        L4f:
            r7 = 0
            com.unity3d.ads.core.domain.WebViewScreenCapture.access$setCachedBitmap$p(r0, r7)     // Catch: java.lang.Throwable -> L5e
            com.unity3d.ads.core.domain.WebViewScreenCapture.access$setCachedViewRef$p(r0, r7)     // Catch: java.lang.Throwable -> L5e
            j41 r1 = (p000.C11537j41) r1
            r1.m31421g(r7)
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        L5e:
            r0 = move-exception
            j41 r1 = (p000.C11537j41) r1
            r1.m31421g(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.domain.WebViewScreenCapture$scheduleEviction$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
