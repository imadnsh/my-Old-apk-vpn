package com.adapty.internal.domain;

import android.app.Activity;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.models.PurchaseResult;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.adapty.internal.utils.ProductMapper;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.models.AdaptyPurchaseResult;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$makePurchase$1", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/android/billingclient/api/ProductDetails;", "productDetails", "Ly90;", "Lcom/adapty/models/AdaptyPurchaseResult;", "<anonymous>", "(Lcom/android/billingclient/api/ProductDetails;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchasesInteractor$makePurchase$1 extends P32 implements Function2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ AdaptyPurchaseParameters $params;
    final /* synthetic */ AdaptyPaywallProduct $product;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PurchasesInteractor this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$1", m28806f = "PurchasesInteractor.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_VISIBLE_DURATION_MS_VALUE, Sdk.SDKMetric.SDKMetricType.ASSET_DOWNLOAD_RETRY_STATUS_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/models/PurchaseResult;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$1 */
    public static final class C21661 extends P32 implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ AdaptyPurchaseParameters $params;
        final /* synthetic */ PurchaseableProduct $purchaseableProduct;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PurchasesInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21661(PurchasesInteractor purchasesInteractor, Activity activity, PurchaseableProduct purchaseableProduct, AdaptyPurchaseParameters adaptyPurchaseParameters, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = purchasesInteractor;
            this.$activity = activity;
            this.$purchaseableProduct = purchaseableProduct;
            this.$params = adaptyPurchaseParameters;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21661 c21661 = new C21661(this.this$0, this.$activity, this.$purchaseableProduct, this.$params, interfaceC8489yF);
            c21661.L$0 = obj;
            return c21661;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
            return ((C21661) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0044, code lost:
        
            if (r1.emit(r8, r7) == r0) goto L15;
         */
        /* JADX WARN: Code restructure failed: missing block: B:14:0x0046, code lost:
        
            return r0;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0038, code lost:
        
            if (r8 == r0) goto L15;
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
                if (r1 == 0) goto L20
                if (r1 == r3) goto L18
                if (r1 != r2) goto L10
                p000.AbstractC13426uh0.m34954S(r8)
                goto L47
            L10:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L18:
                java.lang.Object r1 = r7.L$0
                A90 r1 = (p000.A90) r1
                p000.AbstractC13426uh0.m34954S(r8)
                goto L3b
            L20:
                p000.AbstractC13426uh0.m34954S(r8)
                java.lang.Object r8 = r7.L$0
                r1 = r8
                A90 r1 = (p000.A90) r1
                com.adapty.internal.domain.PurchasesInteractor r8 = r7.this$0
                android.app.Activity r4 = r7.$activity
                com.adapty.internal.domain.models.PurchaseableProduct r5 = r7.$purchaseableProduct
                com.adapty.models.AdaptyPurchaseParameters r6 = r7.$params
                r7.L$0 = r1
                r7.label = r3
                java.lang.Object r8 = com.adapty.internal.domain.PurchasesInteractor.access$makePurchase(r8, r4, r5, r6, r7)
                if (r8 != r0) goto L3b
                goto L46
            L3b:
                r3 = 0
                r7.L$0 = r3
                r7.label = r2
                java.lang.Object r8 = r1.emit(r8, r7)
                if (r8 != r0) goto L47
            L46:
                return r0
            L47:
                Ti2 r8 = p000.Ti2.f14964a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.PurchasesInteractor$makePurchase$1.C21661.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/adapty/internal/data/models/PurchaseResult;", "purchaseResult", "Ly90;", "Lcom/adapty/models/AdaptyPurchaseResult;", "<anonymous>", "(Lcom/adapty/internal/data/models/PurchaseResult;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2 */
    public static final class C21672 extends P32 implements Function2 {
        final /* synthetic */ AdaptyPaywallProduct $product;
        final /* synthetic */ PurchaseableProduct $purchaseableProduct;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PurchasesInteractor this$0;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$2", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/android/billingclient/api/Purchase;", FirebaseAnalytics.Event.PURCHASE, "Ly90;", "Lcom/adapty/models/AdaptyPurchaseResult;", "<anonymous>", "(Lcom/android/billingclient/api/Purchase;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$2, reason: invalid class name */
        public static final class AnonymousClass2 extends P32 implements Function2 {
            final /* synthetic */ AdaptyError $error;
            final /* synthetic */ PurchaseableProduct $purchaseableProduct;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PurchasesInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(AdaptyError adaptyError, PurchasesInteractor purchasesInteractor, PurchaseableProduct purchaseableProduct, InterfaceC8489yF interfaceC8489yF) {
                super(2, interfaceC8489yF);
                this.$error = adaptyError;
                this.this$0 = purchasesInteractor;
                this.$purchaseableProduct = purchaseableProduct;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$error, this.this$0, this.$purchaseableProduct, interfaceC8489yF);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Purchase purchase, InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass2) create(purchase, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                InterfaceC13999y90 validatePurchase;
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                Purchase purchase = (Purchase) this.L$0;
                if (purchase == null) {
                    throw this.$error;
                }
                validatePurchase = this.this$0.validatePurchase(purchase, this.$purchaseableProduct);
                return validatePurchase;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21672(PurchasesInteractor purchasesInteractor, PurchaseableProduct purchaseableProduct, AdaptyPaywallProduct adaptyPaywallProduct, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = purchasesInteractor;
            this.$purchaseableProduct = purchaseableProduct;
            this.$product = adaptyPaywallProduct;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21672 c21672 = new C21672(this.this$0, this.$purchaseableProduct, this.$product, interfaceC8489yF);
            c21672.L$0 = obj;
            return c21672;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(PurchaseResult purchaseResult, InterfaceC8489yF interfaceC8489yF) {
            return ((C21672) create(purchaseResult, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            InterfaceC13999y90 validatePurchase;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            PurchaseResult purchaseResult = (PurchaseResult) this.L$0;
            if (purchaseResult instanceof PurchaseResult.Success) {
                PurchaseResult.Success success = (PurchaseResult.Success) purchaseResult;
                if (success.getState() == PurchaseResult.Success.State.PENDING) {
                    return new C6556fK(AdaptyPurchaseResult.Pending.INSTANCE, 1);
                }
                if (success.getPurchase() != null) {
                    validatePurchase = this.this$0.validatePurchase(success.getPurchase(), this.$purchaseableProduct);
                    return validatePurchase;
                }
                final InterfaceC13999y90 profile$default = ProfileInteractor.getProfile$default(this.this$0.profileInteractor, 0L, 1, null);
                return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$invokeSuspend$$inlined$map$1

                    @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements A90 {
                        final /* synthetic */ A90 $this_unsafeFlow;

                        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$invokeSuspend$$inlined$map$1$2", m28806f = "PurchasesInteractor.kt", m28807l = {223}, m28808m = "emit")
                        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                        /* renamed from: com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                        public AnonymousClass2(A90 a90) {
                            this.$this_unsafeFlow = a90;
                        }

                        /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                        /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                        @Override // p000.A90
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r6, p000.InterfaceC8489yF r7) {
                            /*
                                r5 = this;
                                boolean r0 = r7 instanceof com.adapty.internal.domain.C2159x9edbce0d.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r7
                                com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.C2159x9edbce0d.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.PurchasesInteractor$makePurchase$1$2$invokeSuspend$$inlined$map$1$2$1
                                r0.<init>(r7)
                            L18:
                                java.lang.Object r7 = r0.result
                                TG r1 = p000.EnumC1281TG.f14601a
                                int r2 = r0.label
                                r3 = 1
                                if (r2 == 0) goto L2f
                                if (r2 != r3) goto L27
                                p000.AbstractC13426uh0.m34954S(r7)
                                goto L45
                            L27:
                                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                                r6.<init>(r7)
                                throw r6
                            L2f:
                                p000.AbstractC13426uh0.m34954S(r7)
                                A90 r7 = r5.$this_unsafeFlow
                                com.adapty.models.AdaptyProfile r6 = (com.adapty.models.AdaptyProfile) r6
                                com.adapty.models.AdaptyPurchaseResult$Success r2 = new com.adapty.models.AdaptyPurchaseResult$Success
                                r4 = 0
                                r2.<init>(r6, r4)
                                r0.label = r3
                                java.lang.Object r6 = r7.emit(r2, r0)
                                if (r6 != r1) goto L45
                                return r1
                            L45:
                                Ti2 r6 = p000.Ti2.f14964a
                                return r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2159x9edbce0d.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                        }
                    }

                    @Override // p000.InterfaceC13999y90
                    public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                        Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90), interfaceC8489yF);
                        return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                    }
                };
            }
            if (purchaseResult instanceof PurchaseResult.Canceled) {
                return new C6556fK(AdaptyPurchaseResult.UserCanceled.INSTANCE, 1);
            }
            if (!(purchaseResult instanceof PurchaseResult.Error)) {
                throw new NoWhenBranchMatchedException();
            }
            AdaptyError error = ((PurchaseResult.Error) purchaseResult).getError();
            if (error.getAdaptyErrorCode() == AdaptyErrorCode.ITEM_ALREADY_OWNED) {
                return C90.m1054F(this.this$0.storeManager.findActivePurchaseForProduct(this.$product.getVendorProductId(), this.$product.getPayloadData().getType()), new AnonymousClass2(error, this.this$0, this.$purchaseableProduct, null));
            }
            throw error;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchasesInteractor$makePurchase$1(PurchasesInteractor purchasesInteractor, AdaptyPaywallProduct adaptyPaywallProduct, AdaptyPurchaseParameters adaptyPurchaseParameters, Activity activity, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = purchasesInteractor;
        this.$product = adaptyPaywallProduct;
        this.$params = adaptyPurchaseParameters;
        this.$activity = activity;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        PurchasesInteractor$makePurchase$1 purchasesInteractor$makePurchase$1 = new PurchasesInteractor$makePurchase$1(this.this$0, this.$product, this.$params, this.$activity, interfaceC8489yF);
        purchasesInteractor$makePurchase$1.L$0 = obj;
        return purchasesInteractor$makePurchase$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ProductDetails productDetails, InterfaceC8489yF interfaceC8489yF) {
        return ((PurchasesInteractor$makePurchase$1) create(productDetails, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        ProductMapper productMapper;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        ProductDetails productDetails = (ProductDetails) this.L$0;
        productMapper = this.this$0.productMapper;
        PurchaseableProduct mapToPurchaseableProduct = productMapper.mapToPurchaseableProduct(this.$product, productDetails, this.$params.getIsOfferPersonalized());
        return C90.m1054F(new C6556fK(new C21661(this.this$0, this.$activity, mapToPurchaseableProduct, this.$params, null)), new C21672(this.this$0, mapToPurchaseableProduct, this.$product, null));
    }
}
