package com.adapty.internal.data.cloud;

import android.app.Activity;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.AnalyticsTracker;
import com.adapty.internal.data.models.AnalyticsEvent;
import com.adapty.internal.data.models.PurchaseResult;
import com.adapty.internal.domain.models.IdentityParams;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptySubscriptionUpdateParameters;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingFlowParams;
import com.android.billingclient.api.ProductDetails;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.C6556fK;
import p000.C90;
import p000.EI0;
import p000.EnumC1281TG;
import p000.InterfaceC1218SG;
import p000.InterfaceC13254te0;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Ti2;
import p000.Uv2;
import p000.W90;

@InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$makePurchase$1", m28806f = "StoreManager.kt", m28807l = {303}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class StoreManager$makePurchase$1 extends P32 implements Function2 {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ PurchaseableProduct $purchaseableProduct;
    final /* synthetic */ AnalyticsEvent.GoogleAPIRequestData.MakePurchase $requestEvent;
    final /* synthetic */ AdaptySubscriptionUpdateParameters $subscriptionUpdateParams;
    int label;
    final /* synthetic */ StoreManager this$0;

    @Metadata(m32049d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Ly90;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/ProductDetails;", "Lcom/android/billingclient/api/BillingFlowParams$SubscriptionUpdateParams;", "invoke", "()Ly90;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1 */
    public static final class C21111 extends EI0 implements InterfaceC13254te0 {
        final /* synthetic */ PurchaseableProduct $purchaseableProduct;
        final /* synthetic */ AdaptySubscriptionUpdateParameters $subscriptionUpdateParams;
        final /* synthetic */ StoreManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21111(StoreManager storeManager, AdaptySubscriptionUpdateParameters adaptySubscriptionUpdateParameters, PurchaseableProduct purchaseableProduct) {
            super(0);
            this.this$0 = storeManager;
            this.$subscriptionUpdateParams = adaptySubscriptionUpdateParameters;
            this.$purchaseableProduct = purchaseableProduct;
        }

        @Override // p000.InterfaceC13254te0
        public final InterfaceC13999y90 invoke() {
            StoreHelper storeHelper;
            storeHelper = this.this$0.storeHelper;
            final InterfaceC13999y90 queryActivePurchasesForTypeWithSync = storeHelper.queryActivePurchasesForTypeWithSync("subs");
            final StoreManager storeManager = this.this$0;
            final AdaptySubscriptionUpdateParameters adaptySubscriptionUpdateParameters = this.$subscriptionUpdateParams;
            final PurchaseableProduct purchaseableProduct = this.$purchaseableProduct;
            return new InterfaceC13999y90() { // from class: com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1$2 */
                public static final class C21072<T> implements A90 {
                    final /* synthetic */ PurchaseableProduct $purchaseableProduct$inlined;
                    final /* synthetic */ AdaptySubscriptionUpdateParameters $subscriptionUpdateParams$inlined;
                    final /* synthetic */ A90 $this_unsafeFlow;
                    final /* synthetic */ StoreManager this$0;

                    @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1$2", m28806f = "StoreManager.kt", m28807l = {223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1$2$1, reason: invalid class name */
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
                            return C21072.this.emit(null, this);
                        }
                    }

                    public C21072(A90 a90, StoreManager storeManager, AdaptySubscriptionUpdateParameters adaptySubscriptionUpdateParameters, PurchaseableProduct purchaseableProduct) {
                        this.$this_unsafeFlow = a90;
                        this.this$0 = storeManager;
                        this.$subscriptionUpdateParams$inlined = adaptySubscriptionUpdateParameters;
                        this.$purchaseableProduct$inlined = purchaseableProduct;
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
                            boolean r0 = r7 instanceof com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1.C21072.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r7
                            com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1$2$1 r0 = (com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1.C21072.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1$2$1 r0 = new com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1$2$1
                            r0.<init>(r7)
                        L18:
                            java.lang.Object r7 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r7)
                            goto L52
                        L27:
                            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                            r6.<init>(r7)
                            throw r6
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r7)
                            A90 r7 = r5.$this_unsafeFlow
                            java.util.List r6 = (java.util.List) r6
                            com.adapty.internal.data.cloud.StoreManager r2 = r5.this$0
                            com.adapty.models.AdaptySubscriptionUpdateParameters r4 = r5.$subscriptionUpdateParams$inlined
                            com.android.billingclient.api.BillingFlowParams$SubscriptionUpdateParams r6 = com.adapty.internal.data.cloud.StoreManager.access$buildSubscriptionUpdateParams(r2, r6, r4)
                            com.adapty.internal.domain.models.PurchaseableProduct r2 = r5.$purchaseableProduct$inlined
                            com.android.billingclient.api.ProductDetails r2 = r2.getProductDetails()
                            kotlin.Pair r4 = new kotlin.Pair
                            r4.<init>(r2, r6)
                            r0.label = r3
                            java.lang.Object r6 = r7.emit(r4, r0)
                            if (r6 != r1) goto L52
                            return r1
                        L52:
                            Ti2 r6 = p000.Ti2.f14964a
                            return r6
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.data.cloud.StoreManager$makePurchase$1$1$invoke$$inlined$map$1.C21072.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new C21072(a90, storeManager, adaptySubscriptionUpdateParameters, purchaseableProduct), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            };
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$makePurchase$1$2", m28806f = "StoreManager.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\u00020\u0006*\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u0004H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m32050d2 = {"LA90;", "Lkotlin/Pair;", "Lcom/android/billingclient/api/ProductDetails;", "Lcom/android/billingclient/api/BillingFlowParams$SubscriptionUpdateParams;", "", "error", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.data.cloud.StoreManager$makePurchase$1$2 */
    public static final class C21122 extends P32 implements InterfaceC9040He0 {
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ AnalyticsEvent.GoogleAPIRequestData.MakePurchase $requestEvent;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StoreManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21122(StoreManager storeManager, AnalyticsEvent.GoogleAPIRequestData.MakePurchase makePurchase, Function1 function1, InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
            this.this$0 = storeManager;
            this.$requestEvent = makePurchase;
            this.$callback = function1;
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            C21122 c21122 = new C21122(this.this$0, this.$requestEvent, this.$callback, interfaceC8489yF);
            c21122.L$0 = th;
            return c21122.invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            AnalyticsTracker analyticsTracker;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            Throwable th = (Throwable) this.L$0;
            analyticsTracker = this.this$0.analyticsTracker;
            AnalyticsTracker.DefaultImpls.trackSystemEvent$default(analyticsTracker, AnalyticsEvent.GoogleAPIResponseData.MakePurchase.INSTANCE.create(this.$requestEvent, new PurchaseResult.Error(UtilsKt.asAdaptyError(th))), null, 2, null);
            this.this$0.onError(th, this.$callback);
            return Ti2.f14964a;
        }
    }

    @InterfaceC6427dM(m28805c = "com.adapty.internal.data.cloud.StoreManager$makePurchase$1$3", m28806f = "StoreManager.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"Lkotlin/Pair;", "Lcom/android/billingclient/api/ProductDetails;", "Lcom/android/billingclient/api/BillingFlowParams$SubscriptionUpdateParams;", "<name for destructuring parameter 0>", "LTi2;", "<anonymous>", "(Lkotlin/Pair;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.data.cloud.StoreManager$makePurchase$1$3 */
    public static final class C21133 extends P32 implements Function2 {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ Function1 $callback;
        final /* synthetic */ IdentityParams $identityParams;
        final /* synthetic */ PurchaseableProduct $purchaseableProduct;
        final /* synthetic */ AnalyticsEvent.GoogleAPIRequestData.MakePurchase $requestEvent;
        final /* synthetic */ AdaptySubscriptionUpdateParameters $subscriptionUpdateParams;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ StoreManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21133(StoreManager storeManager, AdaptySubscriptionUpdateParameters adaptySubscriptionUpdateParameters, AnalyticsEvent.GoogleAPIRequestData.MakePurchase makePurchase, Function1 function1, Activity activity, PurchaseableProduct purchaseableProduct, IdentityParams identityParams, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = storeManager;
            this.$subscriptionUpdateParams = adaptySubscriptionUpdateParameters;
            this.$requestEvent = makePurchase;
            this.$callback = function1;
            this.$activity = activity;
            this.$purchaseableProduct = purchaseableProduct;
            this.$identityParams = identityParams;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21133 c21133 = new C21133(this.this$0, this.$subscriptionUpdateParams, this.$requestEvent, this.$callback, this.$activity, this.$purchaseableProduct, this.$identityParams, interfaceC8489yF);
            c21133.L$0 = obj;
            return c21133;
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            AnalyticsTracker analyticsTracker;
            BillingClient billingClient;
            String offerToken;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            Pair pair = (Pair) this.L$0;
            ProductDetails productDetails = (ProductDetails) pair.f51157a;
            BillingFlowParams.SubscriptionUpdateParams subscriptionUpdateParams = (BillingFlowParams.SubscriptionUpdateParams) pair.f51158b;
            StoreManager storeManager = this.this$0;
            String productId = productDetails.getProductId();
            AbstractC10379bz0.m10864p(productId, "productDetails.productId");
            AdaptySubscriptionUpdateParameters adaptySubscriptionUpdateParameters = this.$subscriptionUpdateParams;
            String oldSubVendorProductId = adaptySubscriptionUpdateParameters != null ? adaptySubscriptionUpdateParameters.getOldSubVendorProductId() : null;
            AnalyticsEvent.GoogleAPIRequestData.MakePurchase makePurchase = this.$requestEvent;
            analyticsTracker = this.this$0.analyticsTracker;
            storeManager.makePurchaseCallback = new MakePurchaseCallbackWrapper(productId, oldSubVendorProductId, makePurchase, analyticsTracker, this.$callback);
            BillingFlowParams.ProductDetailsParams.Builder productDetails2 = BillingFlowParams.ProductDetailsParams.newBuilder().setProductDetails(productDetails);
            ProductDetails.SubscriptionOfferDetails currentOfferDetails = this.$purchaseableProduct.getCurrentOfferDetails();
            if (currentOfferDetails != null && (offerToken = currentOfferDetails.getOfferToken()) != null) {
                AbstractC10379bz0.m10864p(productDetails2, "invokeSuspend$lambda$0");
                productDetails2.setOfferToken(offerToken);
            }
            BillingFlowParams.ProductDetailsParams build = productDetails2.build();
            AbstractC10379bz0.m10864p(build, "newBuilder()\n           …                 .build()");
            billingClient = this.this$0.billingClient;
            Activity activity = this.$activity;
            BillingFlowParams.Builder productDetailsParamsList = BillingFlowParams.newBuilder().setProductDetailsParamsList(Uv2.m7483R(build));
            PurchaseableProduct purchaseableProduct = this.$purchaseableProduct;
            IdentityParams identityParams = this.$identityParams;
            boolean isOfferPersonalized = purchaseableProduct.getIsOfferPersonalized();
            Boolean valueOf = isOfferPersonalized ? Boolean.valueOf(isOfferPersonalized) : null;
            if (valueOf != null) {
                AbstractC10379bz0.m10864p(productDetailsParamsList, "invokeSuspend$lambda$4");
                productDetailsParamsList.setIsOfferPersonalized(valueOf.booleanValue());
            }
            if (identityParams != null) {
                if (identityParams.getObfuscatedAccountId() != null) {
                    productDetailsParamsList.setObfuscatedAccountId(identityParams.getObfuscatedAccountId());
                } else if (identityParams.getCustomerUserId() != null && UtilsKt.isValidUUID(identityParams.getCustomerUserId())) {
                    productDetailsParamsList.setObfuscatedAccountId(identityParams.getCustomerUserId());
                }
            }
            if (subscriptionUpdateParams != null) {
                AbstractC10379bz0.m10864p(productDetailsParamsList, "invokeSuspend$lambda$4");
                productDetailsParamsList.setSubscriptionUpdateParams(subscriptionUpdateParams);
            }
            billingClient.launchBillingFlow(activity, productDetailsParamsList.build());
            return Ti2.f14964a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair<ProductDetails, ? extends BillingFlowParams.SubscriptionUpdateParams> pair, InterfaceC8489yF interfaceC8489yF) {
            return ((C21133) create(pair, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoreManager$makePurchase$1(StoreManager storeManager, AdaptySubscriptionUpdateParameters adaptySubscriptionUpdateParameters, PurchaseableProduct purchaseableProduct, AnalyticsEvent.GoogleAPIRequestData.MakePurchase makePurchase, Function1 function1, Activity activity, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.this$0 = storeManager;
        this.$subscriptionUpdateParams = adaptySubscriptionUpdateParameters;
        this.$purchaseableProduct = purchaseableProduct;
        this.$requestEvent = makePurchase;
        this.$callback = function1;
        this.$activity = activity;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        return new StoreManager$makePurchase$1(this.this$0, this.$subscriptionUpdateParams, this.$purchaseableProduct, this.$requestEvent, this.$callback, this.$activity, interfaceC8489yF);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
        return ((StoreManager$makePurchase$1) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        CacheRepository cacheRepository;
        InterfaceC13999y90 c6556fK;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        int i = this.label;
        if (i == 0) {
            AbstractC13426uh0.m34954S(obj);
            cacheRepository = this.this$0.cacheRepository;
            IdentityParams identityParams = cacheRepository.getIdentityParams();
            AdaptySubscriptionUpdateParameters adaptySubscriptionUpdateParameters = this.$subscriptionUpdateParams;
            if (adaptySubscriptionUpdateParameters != null) {
                StoreManager storeManager = this.this$0;
                c6556fK = storeManager.onConnected(new C21111(storeManager, adaptySubscriptionUpdateParameters, this.$purchaseableProduct));
            } else {
                c6556fK = new C6556fK(new Pair(this.$purchaseableProduct.getProductDetails(), null), 1);
            }
            InterfaceC13999y90 flowOnMain = UtilsKt.flowOnMain(new W90(new J90(c6556fK, new C21122(this.this$0, this.$requestEvent, this.$callback, null)), new C21133(this.this$0, this.$subscriptionUpdateParams, this.$requestEvent, this.$callback, this.$activity, this.$purchaseableProduct, identityParams, null), 2));
            this.label = 1;
            if (C90.m1105r(flowOnMain, this) == enumC1281TG) {
                return enumC1281TG;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
        }
        return Ti2.f14964a;
    }
}
