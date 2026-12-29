package com.adapty.internal.domain;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.utils.Logger;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.TransactionInfo;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0804Lz;
import p000.AbstractC13426uh0;
import p000.AbstractC8323vk;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/android/billingclient/api/Purchase;", FirebaseAnalytics.Event.PURCHASE, "Ly90;", "Lcom/adapty/models/AdaptyProfile;", "<anonymous>", "(Lcom/android/billingclient/api/Purchase;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchasesInteractor$reportTransaction$1 extends P32 implements Function2 {
    final /* synthetic */ TransactionInfo $transactionInfo;
    final /* synthetic */ String $variationId;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PurchasesInteractor this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lcom/android/billingclient/api/ProductDetails;", "product", "Ly90;", "Lcom/adapty/models/AdaptyProfile;", "<anonymous>", "(Lcom/android/billingclient/api/ProductDetails;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4 */
    public static final class C21694 extends P32 implements Function2 {
        final /* synthetic */ Purchase $purchase;
        final /* synthetic */ String $transactionId;
        final /* synthetic */ String $variationId;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PurchasesInteractor this$0;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$3", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/ValidationResult;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$3, reason: invalid class name */
        public static final class AnonymousClass3 extends P32 implements Function1 {
            final /* synthetic */ ProductDetails $product;
            final /* synthetic */ Purchase $purchase;
            final /* synthetic */ String $transactionId;
            final /* synthetic */ String $variationId;
            int label;
            final /* synthetic */ PurchasesInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(PurchasesInteractor purchasesInteractor, String str, String str2, Purchase purchase, ProductDetails productDetails, InterfaceC8489yF interfaceC8489yF) {
                super(1, interfaceC8489yF);
                this.this$0 = purchasesInteractor;
                this.$transactionId = str;
                this.$variationId = str2;
                this.$purchase = purchase;
                this.$product = productDetails;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass3(this.this$0, this.$transactionId, this.$variationId, this.$purchase, this.$product, interfaceC8489yF);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass3) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                CloudRepository cloudRepository;
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                cloudRepository = this.this$0.cloudRepository;
                return cloudRepository.reportTransactionWithVariation(this.$transactionId, this.$variationId, this.$purchase, this.$product);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21694(PurchasesInteractor purchasesInteractor, Purchase purchase, String str, String str2, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = purchasesInteractor;
            this.$purchase = purchase;
            this.$transactionId = str;
            this.$variationId = str2;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21694 c21694 = new C21694(this.this$0, this.$purchase, this.$transactionId, this.$variationId, interfaceC8489yF);
            c21694.L$0 = obj;
            return c21694;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(ProductDetails productDetails, InterfaceC8489yF interfaceC8489yF) {
            return ((C21694) create(productDetails, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            AuthInteractor authInteractor;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            ProductDetails productDetails = (ProductDetails) this.L$0;
            if (productDetails != null) {
                authInteractor = this.this$0.authInteractor;
                final InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(authInteractor, 0L, null, new AnonymousClass3(this.this$0, this.$transactionId, this.$variationId, this.$purchase, productDetails, null), 3, null);
                final PurchasesInteractor purchasesInteractor = this.this$0;
                return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$2

                    @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$2$2, reason: invalid class name */
                    public static final class AnonymousClass2<T> implements A90 {
                        final /* synthetic */ A90 $this_unsafeFlow;
                        final /* synthetic */ PurchasesInteractor this$0;

                        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$2$2", m28806f = "PurchasesInteractor.kt", m28807l = {225, 223}, m28808m = "emit")
                        @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                        /* renamed from: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$2$2$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends AbstractC0017AF {
                            Object L$0;
                            Object L$1;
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

                        public AnonymousClass2(A90 a90, PurchasesInteractor purchasesInteractor) {
                            this.$this_unsafeFlow = a90;
                            this.this$0 = purchasesInteractor;
                        }

                        /* JADX WARN: Code restructure failed: missing block: B:18:0x008d, code lost:
                        
                            if (r8.emit(r9, r0) != r1) goto L27;
                         */
                        /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
                        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                        @Override // p000.A90
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final java.lang.Object emit(java.lang.Object r8, p000.InterfaceC8489yF r9) {
                            /*
                                r7 = this;
                                boolean r0 = r9 instanceof com.adapty.internal.domain.C2161x8648cb83.AnonymousClass2.AnonymousClass1
                                if (r0 == 0) goto L13
                                r0 = r9
                                com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$2$2$1 r0 = (com.adapty.internal.domain.C2161x8648cb83.AnonymousClass2.AnonymousClass1) r0
                                int r1 = r0.label
                                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                r3 = r1 & r2
                                if (r3 == 0) goto L13
                                int r1 = r1 - r2
                                r0.label = r1
                                goto L18
                            L13:
                                com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$2$2$1 r0 = new com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$2$2$1
                                r0.<init>(r9)
                            L18:
                                java.lang.Object r9 = r0.result
                                TG r1 = p000.EnumC1281TG.f14601a
                                int r2 = r0.label
                                r3 = 2
                                r4 = 1
                                r5 = 0
                                if (r2 == 0) goto L3f
                                if (r2 == r4) goto L33
                                if (r2 != r3) goto L2b
                                p000.AbstractC13426uh0.m34954S(r9)
                                goto L90
                            L2b:
                                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                                r8.<init>(r9)
                                throw r8
                            L33:
                                java.lang.Object r8 = r0.L$1
                                A90 r8 = (p000.A90) r8
                                java.lang.Object r2 = r0.L$0
                                com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$2$2 r2 = (com.adapty.internal.domain.C2161x8648cb83.AnonymousClass2) r2
                                p000.AbstractC13426uh0.m34954S(r9)
                                goto L77
                            L3f:
                                p000.AbstractC13426uh0.m34954S(r9)
                                A90 r9 = r7.$this_unsafeFlow
                                com.adapty.internal.data.cloud.Response r8 = (com.adapty.internal.data.cloud.Response) r8
                                java.lang.Object r2 = r8.component1()
                                com.adapty.internal.data.models.ValidationResult r2 = (com.adapty.internal.data.models.ValidationResult) r2
                                com.adapty.internal.data.cloud.Request r8 = r8.getRequest()
                                com.adapty.internal.domain.PurchasesInteractor r6 = r7.this$0
                                com.adapty.internal.data.cache.CacheRepository r6 = com.adapty.internal.domain.PurchasesInteractor.access$getCacheRepository$p(r6)
                                com.adapty.internal.data.models.ProfileDto r2 = r2.getProfile()
                                com.adapty.internal.data.cloud.Request$CurrentDataWhenSent r8 = r8.getCurrentDataWhenSent()
                                if (r8 == 0) goto L65
                                java.lang.String r8 = r8.getProfileId()
                                goto L66
                            L65:
                                r8 = r5
                            L66:
                                r0.L$0 = r7
                                r0.L$1 = r9
                                r0.label = r4
                                java.lang.Object r8 = r6.updateOnProfileReceived(r2, r8, r0)
                                if (r8 != r1) goto L73
                                goto L8f
                            L73:
                                r2 = r9
                                r9 = r8
                                r8 = r2
                                r2 = r7
                            L77:
                                com.adapty.internal.domain.PurchasesInteractor r2 = r2.this$0
                                com.adapty.internal.utils.ProfileMapper r2 = com.adapty.internal.domain.PurchasesInteractor.access$getProfileMapper$p(r2)
                                com.adapty.internal.data.models.ProfileDto r9 = (com.adapty.internal.data.models.ProfileDto) r9
                                com.adapty.models.AdaptyProfile r9 = r2.map(r9)
                                r0.L$0 = r5
                                r0.L$1 = r5
                                r0.label = r3
                                java.lang.Object r8 = r8.emit(r9, r0)
                                if (r8 != r1) goto L90
                            L8f:
                                return r1
                            L90:
                                Ti2 r8 = p000.Ti2.f14964a
                                return r8
                            */
                            throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2161x8648cb83.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                        }
                    }

                    @Override // p000.InterfaceC13999y90
                    public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                        Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, purchasesInteractor), interfaceC8489yF);
                        return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                    }
                };
            }
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.WARN;
            Purchase purchase = this.$purchase;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, "Product was not found for purchase (" + purchase.getProducts() + ")", logger.getLogExecutor());
            }
            final InterfaceC13999y90 restorePurchases = this.this$0.restorePurchases();
            final PurchasesInteractor purchasesInteractor2 = this.this$0;
            final String str = this.$transactionId;
            final String str2 = this.$variationId;
            return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements A90 {
                    final /* synthetic */ A90 $this_unsafeFlow;
                    final /* synthetic */ String $transactionId$inlined;
                    final /* synthetic */ String $variationId$inlined;
                    final /* synthetic */ PurchasesInteractor this$0;

                    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$1$2", m28806f = "PurchasesInteractor.kt", m28807l = {223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                    public AnonymousClass2(A90 a90, PurchasesInteractor purchasesInteractor, String str, String str2) {
                        this.$this_unsafeFlow = a90;
                        this.this$0 = purchasesInteractor;
                        this.$transactionId$inlined = str;
                        this.$variationId$inlined = str2;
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
                            boolean r0 = r8 instanceof com.adapty.internal.domain.C2160x8648cb82.AnonymousClass2.AnonymousClass1
                            if (r0 == 0) goto L13
                            r0 = r8
                            com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.C2160x8648cb82.AnonymousClass2.AnonymousClass1) r0
                            int r1 = r0.label
                            r2 = -2147483648(0xffffffff80000000, float:-0.0)
                            r3 = r1 & r2
                            if (r3 == 0) goto L13
                            int r1 = r1 - r2
                            r0.label = r1
                            goto L18
                        L13:
                            com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$4$invokeSuspend$$inlined$map$1$2$1
                            r0.<init>(r8)
                        L18:
                            java.lang.Object r8 = r0.result
                            TG r1 = p000.EnumC1281TG.f14601a
                            int r2 = r0.label
                            r3 = 1
                            if (r2 == 0) goto L2f
                            if (r2 != r3) goto L27
                            p000.AbstractC13426uh0.m34954S(r8)
                            goto L4c
                        L27:
                            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                            r7.<init>(r8)
                            throw r7
                        L2f:
                            p000.AbstractC13426uh0.m34954S(r8)
                            A90 r8 = r6.$this_unsafeFlow
                            com.adapty.models.AdaptyProfile r7 = (com.adapty.models.AdaptyProfile) r7
                            com.adapty.internal.domain.PurchasesInteractor r2 = r6.this$0
                            com.adapty.internal.data.cloud.CloudRepository r2 = com.adapty.internal.domain.PurchasesInteractor.access$getCloudRepository$p(r2)
                            java.lang.String r4 = r6.$transactionId$inlined
                            java.lang.String r5 = r6.$variationId$inlined
                            r2.setVariationId(r4, r5)
                            r0.label = r3
                            java.lang.Object r7 = r8.emit(r7, r0)
                            if (r7 != r1) goto L4c
                            return r1
                        L4c:
                            Ti2 r7 = p000.Ti2.f14964a
                            return r7
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2160x8648cb82.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, purchasesInteractor2, str, str2), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            };
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchasesInteractor$reportTransaction$1(TransactionInfo transactionInfo, PurchasesInteractor purchasesInteractor, String str, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$transactionInfo = transactionInfo;
        this.this$0 = purchasesInteractor;
        this.$variationId = str;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        PurchasesInteractor$reportTransaction$1 purchasesInteractor$reportTransaction$1 = new PurchasesInteractor$reportTransaction$1(this.$transactionInfo, this.this$0, this.$variationId, interfaceC8489yF);
        purchasesInteractor$reportTransaction$1.L$0 = obj;
        return purchasesInteractor$reportTransaction$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Purchase purchase, InterfaceC8489yF interfaceC8489yF) {
        return ((PurchasesInteractor$reportTransaction$1) create(purchase, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        final String orderId;
        String transactionId;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        Purchase purchase = (Purchase) this.L$0;
        TransactionInfo transactionInfo = this.$transactionInfo;
        TransactionInfo.C2348Id c2348Id = transactionInfo instanceof TransactionInfo.C2348Id ? (TransactionInfo.C2348Id) transactionInfo : null;
        if (c2348Id == null || (transactionId = c2348Id.getTransactionId()) == null) {
            orderId = purchase != null ? purchase.getOrderId() : null;
        } else {
            orderId = transactionId;
        }
        if (orderId == null) {
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, "orderId in Purchase should not be null", logger.getLogExecutor());
            }
            throw new AdaptyError(null, "orderId in Purchase should not be null", AdaptyErrorCode.WRONG_PARAMETER, 1, null);
        }
        if (purchase != null) {
            return C90.m1054F(this.this$0.storeManager.findProductDetailsForPurchase(purchase, 3L), new C21694(this.this$0, purchase, orderId, this.$variationId, null));
        }
        Logger logger2 = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel2 = AdaptyLogLevel.WARN;
        if (logger2.canLog(adaptyLogLevel2.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel2, AbstractC8323vk.m35203n("Purchase ", orderId, " was not found in active purchases"), logger2.getLogExecutor());
        }
        final InterfaceC13999y90 restorePurchases = this.this$0.restorePurchases();
        final PurchasesInteractor purchasesInteractor = this.this$0;
        final String str = this.$variationId;
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$invokeSuspend$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
            public static final class AnonymousClass2<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ String $transactionId$inlined;
                final /* synthetic */ String $variationId$inlined;
                final /* synthetic */ PurchasesInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$invokeSuspend$$inlined$map$1$2", m28806f = "PurchasesInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                public AnonymousClass2(A90 a90, PurchasesInteractor purchasesInteractor, String str, String str2) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = purchasesInteractor;
                    this.$transactionId$inlined = str;
                    this.$variationId$inlined = str2;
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
                        boolean r0 = r8 instanceof com.adapty.internal.domain.C2162xb6024692.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$invokeSuspend$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.C2162xb6024692.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$invokeSuspend$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.PurchasesInteractor$reportTransaction$1$invokeSuspend$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r8)
                        goto L4c
                    L27:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r8)
                        A90 r8 = r6.$this_unsafeFlow
                        com.adapty.models.AdaptyProfile r7 = (com.adapty.models.AdaptyProfile) r7
                        com.adapty.internal.domain.PurchasesInteractor r2 = r6.this$0
                        com.adapty.internal.data.cloud.CloudRepository r2 = com.adapty.internal.domain.PurchasesInteractor.access$getCloudRepository$p(r2)
                        java.lang.String r4 = r6.$transactionId$inlined
                        java.lang.String r5 = r6.$variationId$inlined
                        r2.setVariationId(r4, r5)
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L4c
                        return r1
                    L4c:
                        Ti2 r7 = p000.Ti2.f14964a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2162xb6024692.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, purchasesInteractor, orderId, str), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }
}
