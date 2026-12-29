package com.unity3d.ads.core.utils;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1", m28806f = "CommonCoroutineTimer.kt", m28807l = {21, 24}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {2, 1, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class CommonCoroutineTimer$start$1 extends P32 implements Function2 {
    final /* synthetic */ InterfaceC13254te0 $action;
    final /* synthetic */ long $delayStartMillis;
    final /* synthetic */ long $repeatMillis;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonCoroutineTimer$start$1(long j, InterfaceC13254te0 interfaceC13254te0, long j2, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$delayStartMillis = j;
        this.$action = interfaceC13254te0;
        this.$repeatMillis = j2;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        CommonCoroutineTimer$start$1 commonCoroutineTimer$start$1 = new CommonCoroutineTimer$start$1(this.$delayStartMillis, this.$action, this.$repeatMillis, interfaceC8489yF);
        commonCoroutineTimer$start$1.L$0 = obj;
        return commonCoroutineTimer$start$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((CommonCoroutineTimer$start$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x002f, code lost:
    
        if (p000.FB1.m2152Y(r4, r6) == r0) goto L17;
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
            if (r1 == 0) goto L1d
            if (r1 == r3) goto L15
            if (r1 != r2) goto Ld
            goto L15
        Ld:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L15:
            java.lang.Object r1 = r6.L$0
            SG r1 = (p000.InterfaceC1218SG) r1
            p000.AbstractC13426uh0.m34954S(r7)
            goto L32
        L1d:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r6.L$0
            r1 = r7
            SG r1 = (p000.InterfaceC1218SG) r1
            long r4 = r6.$delayStartMillis
            r6.L$0 = r1
            r6.label = r3
            java.lang.Object r7 = p000.FB1.m2152Y(r4, r6)
            if (r7 != r0) goto L32
            goto L49
        L32:
            boolean r7 = p000.AbstractC1676ZI.m8906F(r1)
            if (r7 == 0) goto L4a
            te0 r7 = r6.$action
            r7.invoke()
            long r3 = r6.$repeatMillis
            r6.L$0 = r1
            r6.label = r2
            java.lang.Object r7 = p000.FB1.m2152Y(r3, r6)
            if (r7 != r0) goto L32
        L49:
            return r0
        L4a:
            Ti2 r7 = p000.Ti2.f14964a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
