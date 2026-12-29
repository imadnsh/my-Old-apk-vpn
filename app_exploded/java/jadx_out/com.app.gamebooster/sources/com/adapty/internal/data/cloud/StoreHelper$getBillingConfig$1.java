package com.adapty.internal.data.cloud;

import com.android.billingclient.api.GetBillingConfigParams;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreHelper$getBillingConfig$1", m28806f = "StoreManager.kt", m28807l = {550, 552}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/android/billingclient/api/BillingConfig;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreHelper$getBillingConfig$1 extends P32 implements Function2 {
    final /* synthetic */ GetBillingConfigParams $params;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StoreHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreHelper$getBillingConfig$1(StoreHelper storeHelper, GetBillingConfigParams getBillingConfigParams, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = storeHelper;
        this.$params = getBillingConfigParams;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        StoreHelper$getBillingConfig$1 storeHelper$getBillingConfig$1 = new StoreHelper$getBillingConfig$1(this.this$0, this.$params, interfaceC8489yF);
        storeHelper$getBillingConfig$1.L$0 = obj;
        return storeHelper$getBillingConfig$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
        return ((StoreHelper$getBillingConfig$1) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0050, code lost:
    
        if (r1.emit(r6, r5) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0052, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0034, code lost:
    
        if (r6 == r0) goto L17;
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
            goto L53
        L10:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L18:
            java.lang.Object r1 = r5.L$0
            A90 r1 = (p000.A90) r1
            p000.AbstractC13426uh0.m34954S(r6)
            goto L37
        L20:
            p000.AbstractC13426uh0.m34954S(r6)
            java.lang.Object r6 = r5.L$0
            r1 = r6
            A90 r1 = (p000.A90) r1
            com.adapty.internal.data.cloud.StoreHelper r6 = r5.this$0
            com.android.billingclient.api.GetBillingConfigParams r4 = r5.$params
            r5.L$0 = r1
            r5.label = r3
            java.lang.Object r6 = com.adapty.internal.data.cloud.StoreHelper.access$getBillingConfigSync(r6, r4, r5)
            if (r6 != r0) goto L37
            goto L52
        L37:
            kotlin.Pair r6 = (kotlin.Pair) r6
            java.lang.Object r3 = r6.f51157a
            com.android.billingclient.api.BillingResult r3 = (com.android.billingclient.api.BillingResult) r3
            java.lang.Object r6 = r6.f51158b
            com.android.billingclient.api.BillingConfig r6 = (com.android.billingclient.api.BillingConfig) r6
            int r4 = r3.getResponseCode()
            if (r4 != 0) goto L56
            r3 = 0
            r5.L$0 = r3
            r5.label = r2
            java.lang.Object r6 = r1.emit(r6, r5)
            if (r6 != r0) goto L53
        L52:
            return r0
        L53:
            Ti2 r6 = p000.Ti2.f14964a
            return r6
        L56:
            com.adapty.internal.data.cloud.StoreHelper r6 = r5.this$0
            java.lang.String r0 = "on get billing config"
            com.adapty.errors.AdaptyError r6 = com.adapty.internal.data.cloud.StoreHelper.access$createException(r6, r3, r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.StoreHelper$getBillingConfig$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
