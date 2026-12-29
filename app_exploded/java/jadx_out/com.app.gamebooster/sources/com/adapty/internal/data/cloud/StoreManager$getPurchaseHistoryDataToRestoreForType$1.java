package com.adapty.internal.data.cloud;

import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC0017AF;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.Ti2;

@Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"Ly90;", "", "Lcom/adapty/internal/data/models/PurchaseRecordModel;", "invoke", "()Ly90;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager$getPurchaseHistoryDataToRestoreForType$1 extends EI0 implements InterfaceC13254te0 {
    final /* synthetic */ String $type;
    final /* synthetic */ StoreManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreManager$getPurchaseHistoryDataToRestoreForType$1(StoreManager storeManager, String str) {
        super(0);
        this.this$0 = storeManager;
        this.$type = str;
    }

    @Override // p000.InterfaceC13254te0
    public final InterfaceC13999y90 invoke() {
        StoreHelper storeHelper;
        storeHelper = this.this$0.storeHelper;
        final InterfaceC13999y90 queryActivePurchasesForTypeWithSync = storeHelper.queryActivePurchasesForTypeWithSync(this.$type);
        final String str = this.$type;
        return new InterfaceC13999y90() { // from class: com.adapty.internal.data.cloud.StoreManager$getPurchaseHistoryDataToRestoreForType$1$invoke$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.data.cloud.StoreManager$getPurchaseHistoryDataToRestoreForType$1$invoke$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ String $type$inlined;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$getPurchaseHistoryDataToRestoreForType$1$invoke$$inlined$map$1$2", m28806f = "StoreManager.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.data.cloud.StoreManager$getPurchaseHistoryDataToRestoreForType$1$invoke$$inlined$map$1$2$1, reason: invalid class name */
                public static final class AnonymousClass1 extends AbstractC0017AF {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(InterfaceC8489yF interfaceC8489yF) {
                        super(interfaceC8489yF);
                    }

                    @Override // p000.AbstractC7556km
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(A90 a90, String str) {
                    this.$this_unsafeFlow = a90;
                    this.$type$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r12, p000.InterfaceC8489yF r13) {
                    /*
                        r11 = this;
                        boolean r0 = r13 instanceof com.adapty.internal.data.cloud.C2105x10b1a30.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r13
                        com.adapty.internal.data.cloud.StoreManager$getPurchaseHistoryDataToRestoreForType$1$invoke$$inlined$map$1$2$1 r0 = (com.adapty.internal.data.cloud.C2105x10b1a30.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.data.cloud.StoreManager$getPurchaseHistoryDataToRestoreForType$1$invoke$$inlined$map$1$2$1 r0 = new com.adapty.internal.data.cloud.StoreManager$getPurchaseHistoryDataToRestoreForType$1$invoke$$inlined$map$1$2$1
                        r0.<init>(r13)
                    L18:
                        java.lang.Object r13 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r13)
                        goto L7d
                    L27:
                        java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
                        java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
                        r12.<init>(r13)
                        throw r12
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r13)
                        A90 r13 = r11.$this_unsafeFlow
                        java.util.List r12 = (java.util.List) r12
                        java.lang.Iterable r12 = (java.lang.Iterable) r12
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r4 = 10
                        int r4 = p000.AbstractC8272uz.m35021t0(r12, r4)
                        r2.<init>(r4)
                        java.util.Iterator r12 = r12.iterator()
                    L47:
                        boolean r4 = r12.hasNext()
                        if (r4 == 0) goto L74
                        java.lang.Object r4 = r12.next()
                        com.android.billingclient.api.Purchase r4 = (com.android.billingclient.api.Purchase) r4
                        com.adapty.internal.data.models.PurchaseRecordModel r5 = new com.adapty.internal.data.models.PurchaseRecordModel
                        java.lang.String r6 = r4.getPurchaseToken()
                        java.lang.String r7 = "purchase.purchaseToken"
                        p000.AbstractC10379bz0.m10864p(r6, r7)
                        long r7 = r4.getPurchaseTime()
                        java.util.List r9 = r4.getProducts()
                        java.lang.String r4 = "purchase.products"
                        p000.AbstractC10379bz0.m10864p(r9, r4)
                        java.lang.String r10 = r11.$type$inlined
                        r5.<init>(r6, r7, r9, r10)
                        r2.add(r5)
                        goto L47
                    L74:
                        r0.label = r3
                        java.lang.Object r12 = r13.emit(r2, r0)
                        if (r12 != r1) goto L7d
                        return r1
                    L7d:
                        Ti2 r12 = p000.Ti2.f14964a
                        return r12
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.C2105x10b1a30.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, str), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }
}
