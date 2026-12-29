package com.adapty.internal.domain;

import android.app.Activity;
import android.net.Uri;
import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.crossplatform.AdaptyFlowPaywallTypeAdapterFactory;
import com.adapty.internal.crossplatform.WebPurchaseArgsTypeAdapterFactory;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.BillingClientExtKt;
import com.adapty.internal.data.cloud.BrowserLauncher;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.cloud.StoreManager;
import com.adapty.internal.domain.models.BackendProduct;
import com.adapty.internal.utils.LifecycleManager;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.ProductMapper;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.internal.utils.WebPaywallUrlCreator;
import com.adapty.models.AdaptyFlow;
import com.adapty.models.AdaptyFlowPaywall;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyWebPresentation;
import com.adapty.utils.AdaptyLogLevel;
import com.adapty.utils.FileLocation;
import com.android.billingclient.api.UnfetchedProduct;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.AbstractC8323vk;
import p000.C12994s00;
import p000.C6556fK;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.Ti2;
import p000.Uv2;

@Metadata(m32049d1 = {"\u0000²\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00172\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 0\u00172\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b#\u0010$J\u001f\u0010(\u001a\u00020'2\u000e\b\u0002\u0010&\u001a\b\u0012\u0004\u0012\u00020%0\u0018H\u0002¢\u0006\u0004\b(\u0010)J!\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010+\u001a\u00020*¢\u0006\u0004\b\u001a\u0010,J!\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010-\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010.J+\u00100\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020%0\u00180/0\u0017¢\u0006\u0004\b0\u00101J\u001b\u00105\u001a\b\u0012\u0004\u0012\u0002040\u00172\u0006\u00103\u001a\u000202¢\u0006\u0004\b5\u00106J\u0015\u00109\u001a\u0002082\u0006\u00107\u001a\u00020\u0019¢\u0006\u0004\b9\u0010:J%\u0010?\u001a\u0002042\u0006\u0010<\u001a\u00020;2\u0006\u00107\u001a\u00020\u00192\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u0015\u00109\u001a\u0002082\u0006\u0010-\u001a\u00020\u0015¢\u0006\u0004\b9\u0010AJ%\u0010?\u001a\u0002042\u0006\u0010<\u001a\u00020;2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010ER\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010FR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010GR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010HR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010IR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010J¨\u0006K"}, m32050d2 = {"Lcom/adapty/internal/domain/PaywallInteractor;", "", "Lcom/adapty/internal/data/cloud/CloudRepository;", "cloudRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/utils/LifecycleManager;", "lifecycleManager", "Lcom/adapty/internal/data/cloud/StoreManager;", "storeManager", "Lcom/adapty/internal/utils/ProductMapper;", "productMapper", "Lcom/adapty/internal/utils/WebPaywallUrlCreator;", "webPaywallUrlCreator", "Lcom/adapty/internal/data/cloud/BrowserLauncher;", "browserLauncher", "", "allowLocalPAL", "<init>", "(Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/internal/utils/ProductMapper;Lcom/adapty/internal/utils/WebPaywallUrlCreator;Lcom/adapty/internal/data/cloud/BrowserLauncher;Z)V", "", "Lcom/adapty/models/AdaptyFlowPaywall;", "paywalls", "Ly90;", "", "Lcom/adapty/models/AdaptyPaywallProduct;", "getPaywallProducts", "(Ljava/lang/Iterable;)Ly90;", "Lcom/adapty/internal/domain/models/BackendProduct;", AdaptyFlowPaywallTypeAdapterFactory.PRODUCTS, "", "maxAttemptCount", "", "", "Lcom/android/billingclient/api/ProductDetails;", "getBillingInfo", "(Ljava/util/List;J)Ly90;", "Lcom/android/billingclient/api/UnfetchedProduct;", "unfetchedProductList", "", "throwNoProductIdsFoundError", "(Ljava/util/List;)Ljava/lang/Void;", "Lcom/adapty/models/AdaptyFlow;", "flow", "(Lcom/adapty/models/AdaptyFlow;)Ly90;", WebPurchaseArgsTypeAdapterFactory.PAYWALL, "(Lcom/adapty/models/AdaptyFlowPaywall;)Ly90;", "Lkotlin/Pair;", "getProductsOnStart", "()Ly90;", "Lcom/adapty/utils/FileLocation;", "source", "LTi2;", "setFallback", "(Lcom/adapty/utils/FileLocation;)Ly90;", "product", "Landroid/net/Uri;", "createWebPaywallUrl", "(Lcom/adapty/models/AdaptyPaywallProduct;)Landroid/net/Uri;", "Landroid/app/Activity;", "activity", "Lcom/adapty/models/AdaptyWebPresentation;", "presentation", "openWebPaywall", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;)V", "(Lcom/adapty/models/AdaptyFlowPaywall;)Landroid/net/Uri;", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/models/AdaptyWebPresentation;)V", "Lcom/adapty/internal/data/cloud/CloudRepository;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/utils/LifecycleManager;", "Lcom/adapty/internal/data/cloud/StoreManager;", "Lcom/adapty/internal/utils/ProductMapper;", "Lcom/adapty/internal/utils/WebPaywallUrlCreator;", "Lcom/adapty/internal/data/cloud/BrowserLauncher;", "Z", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PaywallInteractor {
    private final boolean allowLocalPAL;
    private final BrowserLauncher browserLauncher;
    private final CacheRepository cacheRepository;
    private final CloudRepository cloudRepository;
    private final LifecycleManager lifecycleManager;
    private final ProductMapper productMapper;
    private final StoreManager storeManager;
    private final WebPaywallUrlCreator webPaywallUrlCreator;

    public PaywallInteractor(CloudRepository cloudRepository, CacheRepository cacheRepository, LifecycleManager lifecycleManager, StoreManager storeManager, ProductMapper productMapper, WebPaywallUrlCreator webPaywallUrlCreator, BrowserLauncher browserLauncher, boolean z) {
        AbstractC10379bz0.m10865q(cloudRepository, "cloudRepository");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(lifecycleManager, "lifecycleManager");
        AbstractC10379bz0.m10865q(storeManager, "storeManager");
        AbstractC10379bz0.m10865q(productMapper, "productMapper");
        AbstractC10379bz0.m10865q(webPaywallUrlCreator, "webPaywallUrlCreator");
        AbstractC10379bz0.m10865q(browserLauncher, "browserLauncher");
        this.cloudRepository = cloudRepository;
        this.cacheRepository = cacheRepository;
        this.lifecycleManager = lifecycleManager;
        this.storeManager = storeManager;
        this.productMapper = productMapper;
        this.webPaywallUrlCreator = webPaywallUrlCreator;
        this.browserLauncher = browserLauncher;
        this.allowLocalPAL = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 getBillingInfo(List<BackendProduct> products, long maxAttemptCount) {
        if (products.isEmpty()) {
            throwNoProductIdsFoundError$default(this, null, 1, null);
            throw new KotlinNothingValueException();
        }
        List<BackendProduct> list = products;
        ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((BackendProduct) it.next()).getVendorProductId());
        }
        final InterfaceC13999y90 queryProductDetails = this.storeManager.queryProductDetails(AbstractC8207tz.m34791M0(arrayList), maxAttemptCount);
        return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1$2 */
            public static final class C21452<T> implements A90 {
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ PaywallInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1$2", m28806f = "PaywallInteractor.kt", m28807l = {223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21452.this.emit(null, this);
                    }
                }

                public C21452(A90 a90, PaywallInteractor paywallInteractor) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = paywallInteractor;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x002f  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, p000.InterfaceC8489yF r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1.C21452.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r9
                        com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1.C21452.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1$2$1
                        r0.<init>(r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L2f
                        if (r2 != r3) goto L27
                        p000.AbstractC13426uh0.m34954S(r9)
                        goto L81
                    L27:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L2f:
                        p000.AbstractC13426uh0.m34954S(r9)
                        A90 r9 = r7.$this_unsafeFlow
                        kotlin.Pair r8 = (kotlin.Pair) r8
                        java.lang.Object r2 = r8.f51157a
                        java.util.List r2 = (java.util.List) r2
                        java.lang.Object r8 = r8.f51158b
                        java.util.List r8 = (java.util.List) r8
                        boolean r4 = r2.isEmpty()
                        if (r4 != 0) goto L84
                        java.lang.Iterable r2 = (java.lang.Iterable) r2
                        r8 = 10
                        int r8 = p000.AbstractC8272uz.m35021t0(r2, r8)
                        int r8 = p000.AbstractC11112gW0.m29786e0(r8)
                        r4 = 16
                        if (r8 >= r4) goto L55
                        r8 = r4
                    L55:
                        java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
                        r4.<init>(r8)
                        java.util.Iterator r8 = r2.iterator()
                    L5e:
                        boolean r2 = r8.hasNext()
                        if (r2 == 0) goto L78
                        java.lang.Object r2 = r8.next()
                        r5 = r2
                        com.android.billingclient.api.ProductDetails r5 = (com.android.billingclient.api.ProductDetails) r5
                        java.lang.String r5 = r5.getProductId()
                        java.lang.String r6 = "productDetails.productId"
                        p000.AbstractC10379bz0.m10864p(r5, r6)
                        r4.put(r5, r2)
                        goto L5e
                    L78:
                        r0.label = r3
                        java.lang.Object r8 = r9.emit(r4, r0)
                        if (r8 != r1) goto L81
                        return r1
                    L81:
                        Ti2 r8 = p000.Ti2.f14964a
                        return r8
                    L84:
                        com.adapty.internal.domain.PaywallInteractor r9 = r7.this$0
                        com.adapty.internal.domain.PaywallInteractor.access$throwNoProductIdsFoundError(r9, r8)
                        kotlin.KotlinNothingValueException r8 = new kotlin.KotlinNothingValueException
                        r8.<init>()
                        throw r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.PaywallInteractor$getBillingInfo$$inlined$map$1.C21452.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21452(a90, this), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Void throwNoProductIdsFoundError(List<UnfetchedProduct> unfetchedProductList) {
        if (unfetchedProductList.isEmpty()) {
            unfetchedProductList = null;
        }
        String m35202m = unfetchedProductList != null ? AbstractC8323vk.m35202m(" Requested products were not fetched by Google Play: ", BillingClientExtKt.toLogString(unfetchedProductList)) : null;
        if (m35202m == null) {
            m35202m = "";
        }
        String concat = "No In-App Purchase product identifiers were found.".concat(m35202m);
        Logger logger = Logger.INSTANCE;
        AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.ERROR;
        if (logger.canLog(adaptyLogLevel.value)) {
            AbstractC0804Lz.m4603t(adaptyLogLevel, concat, logger.getLogExecutor());
        }
        throw new AdaptyError(null, concat, AdaptyErrorCode.NO_PRODUCT_IDS_FOUND, 1, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Void throwNoProductIdsFoundError$default(PaywallInteractor paywallInteractor, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = C12994s00.f56619a;
        }
        return paywallInteractor.throwNoProductIdsFoundError(list);
    }

    public final Uri createWebPaywallUrl(AdaptyPaywallProduct product) {
        AbstractC10379bz0.m10865q(product, "product");
        return this.webPaywallUrlCreator.create(product);
    }

    public final InterfaceC13999y90 getPaywallProducts(AdaptyFlow flow) {
        AbstractC10379bz0.m10865q(flow, "flow");
        return getPaywallProducts(flow.getPaywalls());
    }

    public final InterfaceC13999y90 getProductsOnStart() {
        return C90.m1054F(UtilsKt.retryIfNecessary$default(C90.m1068T(this.lifecycleManager.onActivateAllowed(), new PaywallInteractor$getProductsOnStart$1(this, null)), -1L, null, 2, null), new PaywallInteractor$getProductsOnStart$2(this, null));
    }

    public final void openWebPaywall(Activity activity, AdaptyPaywallProduct product, AdaptyWebPresentation presentation) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(presentation, "presentation");
        Uri create = this.webPaywallUrlCreator.create(product);
        this.cacheRepository.saveLastWebPaywallOpenedTime(System.currentTimeMillis());
        this.browserLauncher.openUrl(activity, create, presentation);
    }

    public final InterfaceC13999y90 setFallback(FileLocation source) {
        AbstractC10379bz0.m10865q(source, "source");
        return new C6556fK(new PaywallInteractor$setFallback$1(this, source, null));
    }

    public final Uri createWebPaywallUrl(AdaptyFlowPaywall paywall) {
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        return this.webPaywallUrlCreator.create(paywall);
    }

    public final InterfaceC13999y90 getPaywallProducts(AdaptyFlowPaywall paywall) {
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        return getPaywallProducts(Uv2.m7483R(paywall));
    }

    private final InterfaceC13999y90 getPaywallProducts(Iterable<AdaptyFlowPaywall> paywalls) {
        return C90.m1054F(new C6556fK(new PaywallInteractor$getPaywallProducts$1(paywalls, null)), new PaywallInteractor$getPaywallProducts$2(this, paywalls, null));
    }

    public final void openWebPaywall(Activity activity, AdaptyFlowPaywall paywall, AdaptyWebPresentation presentation) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(paywall, WebPurchaseArgsTypeAdapterFactory.PAYWALL);
        AbstractC10379bz0.m10865q(presentation, "presentation");
        Uri create = this.webPaywallUrlCreator.create(paywall);
        this.cacheRepository.saveLastWebPaywallOpenedTime(System.currentTimeMillis());
        this.browserLauncher.openUrl(activity, create, presentation);
    }
}
