package com.adapty.internal.data.cloud;

import com.android.billingclient.api.ProductDetails;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$findProductDetailsForPurchase$1", m28806f = "StoreManager.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/cloud/ProductDetailsResult;", "subsResult", "Ly90;", "Lcom/android/billingclient/api/ProductDetails;", "<anonymous>", "(Lcom/adapty/internal/data/cloud/ProductDetailsResult;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager$findProductDetailsForPurchase$1 extends P32 implements Function2 {
    final /* synthetic */ long $maxAttemptCount;
    final /* synthetic */ String $productId;
    final /* synthetic */ List<String> $productList;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ StoreManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreManager$findProductDetailsForPurchase$1(StoreManager storeManager, List<String> list, long j, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = storeManager;
        this.$productList = list;
        this.$maxAttemptCount = j;
        this.$productId = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        StoreManager$findProductDetailsForPurchase$1 storeManager$findProductDetailsForPurchase$1 = new StoreManager$findProductDetailsForPurchase$1(this.this$0, this.$productList, this.$maxAttemptCount, this.$productId, interfaceC8489yF);
        storeManager$findProductDetailsForPurchase$1.L$0 = obj;
        return storeManager$findProductDetailsForPurchase$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProductDetailsResult productDetailsResult, InterfaceC8489yF interfaceC8489yF) {
        return ((StoreManager$findProductDetailsForPurchase$1) create(productDetailsResult, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        final InterfaceC13999y90 queryProductDetailsForType;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        List<ProductDetails> productDetailsList = ((ProductDetailsResult) this.L$0).getProductDetailsList();
        String str = this.$productId;
        Iterator<T> it = productDetailsList.iterator();
        while (true) {
            if (!it.hasNext()) {
                obj2 = null;
                break;
            }
            obj2 = it.next();
            if (AbstractC10379bz0.m10859k(((ProductDetails) obj2).getProductId(), str)) {
                break;
            }
        }
        ProductDetails productDetails = (ProductDetails) obj2;
        if (productDetails != null) {
            return new C6556fK(productDetails, 1);
        }
        queryProductDetailsForType = this.this$0.queryProductDetailsForType(this.$productList, "inapp", this.$maxAttemptCount);
        final String str2 = this.$productId;
        return new InterfaceC13999y90() { // from class: com.adapty.internal.data.cloud.StoreManager$findProductDetailsForPurchase$1$invokeSuspend$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.data.cloud.StoreManager$findProductDetailsForPurchase$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ String $productId$inlined;
                final /* synthetic */ A90 $this_unsafeFlow;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$findProductDetailsForPurchase$1$invokeSuspend$$inlined$map$1$2", m28806f = "StoreManager.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.data.cloud.StoreManager$findProductDetailsForPurchase$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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
                    this.$productId$inlined = str;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, p000.InterfaceC8489yF r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.adapty.internal.data.cloud.C2102x485aaa5d.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.data.cloud.StoreManager$findProductDetailsForPurchase$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.internal.data.cloud.C2102x485aaa5d.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.data.cloud.StoreManager$findProductDetailsForPurchase$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.internal.data.cloud.StoreManager$findProductDetailsForPurchase$1$invokeSuspend$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L64
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        com.adapty.internal.data.cloud.ProductDetailsResult r7 = (com.adapty.internal.data.cloud.ProductDetailsResult) r7
                        java.util.List r7 = r7.getProductDetailsList()
                        java.lang.Iterable r7 = (java.lang.Iterable) r7
                        java.util.Iterator r7 = r7.iterator()
                    L40:
                        boolean r2 = r7.hasNext()
                        if (r2 == 0) goto L5a
                        java.lang.Object r2 = r7.next()
                        r4 = r2
                        com.android.billingclient.api.ProductDetails r4 = (com.android.billingclient.api.ProductDetails) r4
                        java.lang.String r4 = r4.getProductId()
                        java.lang.String r5 = r6.$productId$inlined
                        boolean r4 = p000.AbstractC10379bz0.m10859k(r4, r5)
                        if (r4 == 0) goto L40
                        goto L5b
                    L5a:
                        r2 = 0
                    L5b:
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r2, r0)
                        if (r7 != r1) goto L64
                        return r1
                    L64:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.C2102x485aaa5d.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, str2), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }
}
