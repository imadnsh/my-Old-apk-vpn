package com.unity3d.ads.core.extensions;

import com.google.android.gms.ads.RequestConfiguration;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.C13786ws1;
import p000.InterfaceC13999y90;
import p000.InterfaceC14273zs1;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;
import p000.ZA0;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1", m28806f = "FlowExtensions.kt", m28807l = {15, 17}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lzs1;", "LTi2;", "<anonymous>", "(Lzs1;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes2.dex */
public final class FlowExtensionsKt$timeoutAfter$1 extends P32 implements Function2 {
    final /* synthetic */ boolean $active;
    final /* synthetic */ Function2 $block;
    final /* synthetic */ InterfaceC13999y90 $this_timeoutAfter;
    final /* synthetic */ long $timeoutMillis;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlowExtensionsKt$timeoutAfter$1(long j, boolean z, Function2 function2, InterfaceC13999y90 interfaceC13999y90, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$timeoutMillis = j;
        this.$active = z;
        this.$block = function2;
        this.$this_timeoutAfter = interfaceC13999y90;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Ti2 invokeSuspend$lambda$0(ZA0 za0, InterfaceC14273zs1 interfaceC14273zs1) {
        za0.mo8854c(null);
        ((C13786ws1) interfaceC14273zs1).m35514j0(null);
        return Ti2.f14964a;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        FlowExtensionsKt$timeoutAfter$1 flowExtensionsKt$timeoutAfter$1 = new FlowExtensionsKt$timeoutAfter$1(this.$timeoutMillis, this.$active, this.$block, this.$this_timeoutAfter, interfaceC8489yF);
        flowExtensionsKt$timeoutAfter$1.L$0 = obj;
        return flowExtensionsKt$timeoutAfter$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC14273zs1 interfaceC14273zs1, InterfaceC8489yF interfaceC8489yF) {
        return ((FlowExtensionsKt$timeoutAfter$1) create(interfaceC14273zs1, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x005d, code lost:
    
        if (r8.invoke(r5, r7) == r0) goto L18;
     */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            TG r0 = p000.EnumC1281TG.f14601a
            int r1 = r7.label
            r2 = 2
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L25
            if (r1 == r3) goto L19
            if (r1 != r2) goto L11
            p000.AbstractC13426uh0.m34954S(r8)
            goto L60
        L11:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L19:
            java.lang.Object r1 = r7.L$1
            ZA0 r1 = (p000.ZA0) r1
            java.lang.Object r3 = r7.L$0
            zs1 r3 = (p000.InterfaceC14273zs1) r3
            p000.AbstractC13426uh0.m34954S(r8)
            goto L48
        L25:
            p000.AbstractC13426uh0.m34954S(r8)
            java.lang.Object r8 = r7.L$0
            zs1 r8 = (p000.InterfaceC14273zs1) r8
            com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$upstream$1 r1 = new com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$upstream$1
            y90 r5 = r7.$this_timeoutAfter
            r1.<init>(r5, r8, r4)
            r5 = 3
            zZ1 r1 = p000.AbstractC13263th0.m34687G(r8, r4, r4, r1, r5)
            long r5 = r7.$timeoutMillis
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r3 = p000.FB1.m2152Y(r5, r7)
            if (r3 != r0) goto L47
            goto L5f
        L47:
            r3 = r8
        L48:
            boolean r8 = r7.$active
            if (r8 == 0) goto L60
            kotlin.jvm.functions.Function2 r8 = r7.$block
            com.unity3d.ads.core.extensions.a r5 = new com.unity3d.ads.core.extensions.a
            r5.<init>()
            r7.L$0 = r4
            r7.L$1 = r4
            r7.label = r2
            java.lang.Object r8 = r8.invoke(r5, r7)
            if (r8 != r0) goto L60
        L5f:
            return r0
        L60:
            Ti2 r8 = p000.Ti2.f14964a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
