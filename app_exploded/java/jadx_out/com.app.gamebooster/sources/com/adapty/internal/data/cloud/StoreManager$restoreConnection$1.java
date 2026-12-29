package com.adapty.internal.data.cloud;

import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$restoreConnection$1", m28806f = "StoreManager.kt", m28807l = {383, 383}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LA90;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager$restoreConnection$1 extends P32 implements Function2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StoreManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreManager$restoreConnection$1(StoreManager storeManager, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = storeManager;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        StoreManager$restoreConnection$1 storeManager$restoreConnection$1 = new StoreManager$restoreConnection$1(this.this$0, interfaceC8489yF);
        storeManager$restoreConnection$1.L$0 = obj;
        return storeManager$restoreConnection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((StoreManager$restoreConnection$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0038, code lost:
    
        if (r7 == r0) goto L15;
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
            Ti2 r2 = p000.Ti2.f14964a
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1a
            if (r1 != r3) goto L12
            p000.AbstractC13426uh0.m34954S(r7)
            goto L47
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            java.lang.Object r1 = r6.L$0
            A90 r1 = (p000.A90) r1
            p000.AbstractC13426uh0.m34954S(r7)
            goto L3b
        L22:
            p000.AbstractC13426uh0.m34954S(r7)
            java.lang.Object r7 = r6.L$0
            r1 = r7
            A90 r1 = (p000.A90) r1
            com.adapty.internal.data.cloud.StoreManager r7 = r6.this$0
            com.android.billingclient.api.BillingClient r5 = com.adapty.internal.data.cloud.StoreManager.access$getBillingClient$p(r7)
            r6.L$0 = r1
            r6.label = r4
            java.lang.Object r7 = com.adapty.internal.data.cloud.StoreManager.access$startConnectionSync(r7, r5, r6)
            if (r7 != r0) goto L3b
            goto L46
        L3b:
            r7 = 0
            r6.L$0 = r7
            r6.label = r3
            java.lang.Object r7 = r1.emit(r2, r6)
            if (r7 != r0) goto L47
        L46:
            return r0
        L47:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.StoreManager$restoreConnection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
