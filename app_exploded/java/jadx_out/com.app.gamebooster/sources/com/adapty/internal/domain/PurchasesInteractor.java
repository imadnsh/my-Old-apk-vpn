package com.adapty.internal.domain;

import android.app.Activity;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.cloud.StoreManager;
import com.adapty.internal.data.models.requests.ValidateReceiptRequest;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.adapty.internal.utils.OfflineProfileManager;
import com.adapty.internal.utils.ProductMapper;
import com.adapty.internal.utils.ProfileMapper;
import com.adapty.internal.utils.UtilsKt;
import com.adapty.models.AdaptyPaywallProduct;
import com.adapty.models.AdaptyPurchaseParameters;
import com.adapty.utils.TransactionInfo;
import com.android.billingclient.api.Purchase;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function2;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC10369bv2;
import p000.AbstractC10379bz0;
import p000.AbstractC10938fQ1;
import p000.AbstractC13426uh0;
import p000.C10775eQ1;
import p000.C6556fK;
import p000.C6742iA;
import p000.C7770nu;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC10122aQ1;
import p000.InterfaceC1218SG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.J90;
import p000.P32;
import p000.Ti2;
import p000.W90;

@Metadata(m32049d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J%\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ+\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0082@ø\u0001\u0000¢\u0006\u0004\b$\u0010%J'\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u001a2\u0006\u0010'\u001a\u00020&2\b\b\u0002\u0010(\u001a\u00020\u0012H\u0002¢\u0006\u0004\b*\u0010+J+\u0010$\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020,2\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b$\u0010-J\u0019\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00010\u001aH\u0086@ø\u0001\u0000¢\u0006\u0004\b.\u0010/J\u0013\u00100\u001a\b\u0012\u0004\u0012\u00020)0\u001a¢\u0006\u0004\b0\u00101J\u001b\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u001aH\u0086@ø\u0001\u0000¢\u0006\u0004\b2\u0010/J\u0019\u00103\u001a\b\u0012\u0004\u0012\u00020)0\u001aH\u0086@ø\u0001\u0000¢\u0006\u0004\b3\u0010/J%\u00108\u001a\b\u0012\u0004\u0012\u00020)0\u001a2\u0006\u00105\u001a\u0002042\b\u00107\u001a\u0004\u0018\u000106¢\u0006\u0004\b8\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010<R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010=R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010>R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010?R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010@R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010AR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010E\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006G"}, m32050d2 = {"Lcom/adapty/internal/domain/PurchasesInteractor;", "", "Lcom/adapty/internal/domain/AuthInteractor;", "authInteractor", "Lcom/adapty/internal/domain/ProfileInteractor;", "profileInteractor", "Lcom/adapty/internal/data/cloud/CloudRepository;", "cloudRepository", "Lcom/adapty/internal/data/cache/CacheRepository;", "cacheRepository", "Lcom/adapty/internal/data/cloud/StoreManager;", "storeManager", "Lcom/adapty/internal/utils/ProductMapper;", "productMapper", "Lcom/adapty/internal/utils/ProfileMapper;", "profileMapper", "Lcom/adapty/internal/utils/OfflineProfileManager;", "offlineProfileManager", "", "allowLocalPAL", "<init>", "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/internal/utils/ProductMapper;Lcom/adapty/internal/utils/ProfileMapper;Lcom/adapty/internal/utils/OfflineProfileManager;Z)V", "Lcom/android/billingclient/api/Purchase;", FirebaseAnalytics.Event.PURCHASE, "Lcom/adapty/internal/domain/models/PurchaseableProduct;", "product", "Ly90;", "Lcom/adapty/models/AdaptyPurchaseResult;", "validatePurchase", "(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;", "Landroid/app/Activity;", "activity", "purchaseableProduct", "Lcom/adapty/models/AdaptyPurchaseParameters;", "params", "Lcom/adapty/internal/data/models/PurchaseResult;", "makePurchase", "(Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/models/AdaptyPurchaseParameters;LyF;)Ljava/lang/Object;", "", "maxAttemptCount", "byUser", "Lcom/adapty/models/AdaptyProfile;", "syncPurchasesInternal", "(JZ)Ly90;", "Lcom/adapty/models/AdaptyPaywallProduct;", "(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;)Ly90;", "syncUnsyncedValidateData", "(LyF;)Ljava/lang/Object;", "restorePurchases", "()Ly90;", "syncPurchasesIfNeeded", "syncPurchasesOnStart", "Lcom/adapty/utils/TransactionInfo;", "transactionInfo", "", "variationId", "reportTransaction", "(Lcom/adapty/utils/TransactionInfo;Ljava/lang/String;)Ly90;", "Lcom/adapty/internal/domain/AuthInteractor;", "Lcom/adapty/internal/domain/ProfileInteractor;", "Lcom/adapty/internal/data/cloud/CloudRepository;", "Lcom/adapty/internal/data/cache/CacheRepository;", "Lcom/adapty/internal/data/cloud/StoreManager;", "Lcom/adapty/internal/utils/ProductMapper;", "Lcom/adapty/internal/utils/ProfileMapper;", "Lcom/adapty/internal/utils/OfflineProfileManager;", "Z", "LaQ1;", "syncPurchasesSemaphore", "LaQ1;", "syncValidateDataSemaphore", "adapty_release"}, m32051k = 1, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchasesInteractor {
    private final boolean allowLocalPAL;
    private final AuthInteractor authInteractor;
    private final CacheRepository cacheRepository;
    private final CloudRepository cloudRepository;
    private final OfflineProfileManager offlineProfileManager;
    private final ProductMapper productMapper;
    private final ProfileInteractor profileInteractor;
    private final ProfileMapper profileMapper;
    private final StoreManager storeManager;
    private final InterfaceC10122aQ1 syncPurchasesSemaphore;
    private final InterfaceC10122aQ1 syncValidateDataSemaphore;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$1", m28806f = "PurchasesInteractor.kt", m28807l = {Sdk.SDKMetric.SDKMetricType.AD_OPTIONAL_DOWNLOAD_DURATION_MS_VALUE}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m32050d2 = {"LSG;", "LTi2;", "<anonymous>", "(LSG;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$1 */
    public static final class C21651 extends P32 implements Function2 {
        int label;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$1$1", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"Lkotlin/Pair;", "", "<name for destructuring parameter 0>", "LTi2;", "<anonymous>", "(Lkotlin/Pair;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.domain.PurchasesInteractor$1$1, reason: invalid class name */
        public static final class AnonymousClass1 extends P32 implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ PurchasesInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PurchasesInteractor purchasesInteractor, InterfaceC8489yF interfaceC8489yF) {
                super(2, interfaceC8489yF);
                this.this$0 = purchasesInteractor;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, interfaceC8489yF);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                Pair pair = (Pair) this.L$0;
                boolean booleanValue = ((Boolean) pair.f51157a).booleanValue();
                boolean booleanValue2 = ((Boolean) pair.f51158b).booleanValue();
                if (booleanValue || booleanValue2) {
                    UtilsKt.releaseQuietly(this.this$0.syncPurchasesSemaphore);
                }
                return Ti2.f14964a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Pair<Boolean, Boolean> pair, InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass1) create(pair, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }
        }

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$1$2", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, m32050d2 = {"LA90;", "Lkotlin/Pair;", "", "", "it", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
        /* renamed from: com.adapty.internal.domain.PurchasesInteractor$1$2, reason: invalid class name */
        public static final class AnonymousClass2 extends P32 implements InterfaceC9040He0 {
            int label;

            public AnonymousClass2(InterfaceC8489yF interfaceC8489yF) {
                super(3, interfaceC8489yF);
            }

            @Override // p000.InterfaceC9040He0
            public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass2(interfaceC8489yF).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                return Ti2.f14964a;
            }
        }

        public C21651(InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            return PurchasesInteractor.this.new C21651(interfaceC8489yF);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1218SG interfaceC1218SG, InterfaceC8489yF interfaceC8489yF) {
            return ((C21651) create(interfaceC1218SG, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                J90 j90 = new J90(new W90(PurchasesInteractor.this.profileInteractor.subscribeOnEventsForStartRequests(), new AnonymousClass1(PurchasesInteractor.this, null), 2), new AnonymousClass2(null));
                this.label = 1;
                if (C90.m1105r(j90, this) == enumC1281TG) {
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

    public PurchasesInteractor(AuthInteractor authInteractor, ProfileInteractor profileInteractor, CloudRepository cloudRepository, CacheRepository cacheRepository, StoreManager storeManager, ProductMapper productMapper, ProfileMapper profileMapper, OfflineProfileManager offlineProfileManager, boolean z) {
        AbstractC10379bz0.m10865q(authInteractor, "authInteractor");
        AbstractC10379bz0.m10865q(profileInteractor, "profileInteractor");
        AbstractC10379bz0.m10865q(cloudRepository, "cloudRepository");
        AbstractC10379bz0.m10865q(cacheRepository, "cacheRepository");
        AbstractC10379bz0.m10865q(storeManager, "storeManager");
        AbstractC10379bz0.m10865q(productMapper, "productMapper");
        AbstractC10379bz0.m10865q(profileMapper, "profileMapper");
        AbstractC10379bz0.m10865q(offlineProfileManager, "offlineProfileManager");
        this.authInteractor = authInteractor;
        this.profileInteractor = profileInteractor;
        this.cloudRepository = cloudRepository;
        this.cacheRepository = cacheRepository;
        this.storeManager = storeManager;
        this.productMapper = productMapper;
        this.profileMapper = profileMapper;
        this.offlineProfileManager = offlineProfileManager;
        this.allowLocalPAL = z;
        UtilsKt.execute(new C21651(null));
        int i = AbstractC10938fQ1.f44965a;
        this.syncPurchasesSemaphore = new C10775eQ1(1);
        this.syncValidateDataSemaphore = new C10775eQ1(1);
    }

    private final InterfaceC13999y90 syncPurchasesInternal(long maxAttemptCount, boolean byUser) {
        return C90.m1054F(new C6742iA(new C6556fK(this.cacheRepository.getSyncedPurchases(), 1), this.storeManager.getPurchaseHistoryDataToRestore(maxAttemptCount), new PurchasesInteractor$syncPurchasesInternal$1(null)), new PurchasesInteractor$syncPurchasesInternal$2(byUser, this, maxAttemptCount, null));
    }

    public static /* synthetic */ InterfaceC13999y90 syncPurchasesInternal$default(PurchasesInteractor purchasesInteractor, long j, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return purchasesInteractor.syncPurchasesInternal(j, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InterfaceC13999y90 validatePurchase(final Purchase purchase, PurchaseableProduct product) {
        ValidateReceiptRequest create = ValidateReceiptRequest.INSTANCE.create(this.cacheRepository.getProfileId(), purchase, product, this.cacheRepository.getOnboardingVariationId());
        final InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(this.authInteractor, 0L, null, new PurchasesInteractor$validatePurchase$1(this, create, purchase, null), 3, null);
        return new J90(new InterfaceC13999y90() { // from class: com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1

            @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
            /* renamed from: com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1$2 */
            public static final class C21642<T> implements A90 {
                final /* synthetic */ Purchase $purchase$inlined;
                final /* synthetic */ A90 $this_unsafeFlow;
                final /* synthetic */ PurchasesInteractor this$0;

                @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1$2", m28806f = "PurchasesInteractor.kt", m28807l = {225, 223}, m28808m = "emit")
                @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                /* renamed from: com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1$2$1, reason: invalid class name */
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
                        return C21642.this.emit(null, this);
                    }
                }

                public C21642(A90 a90, PurchasesInteractor purchasesInteractor, Purchase purchase) {
                    this.$this_unsafeFlow = a90;
                    this.this$0 = purchasesInteractor;
                    this.$purchase$inlined = purchase;
                }

                /* JADX WARN: Code restructure failed: missing block: B:18:0x0095, code lost:
                
                    if (r8.emit(r4, r0) != r1) goto L27;
                 */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                @Override // p000.A90
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r8, p000.InterfaceC8489yF r9) {
                    /*
                        r7 = this;
                        boolean r0 = r9 instanceof com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1.C21642.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r9
                        com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1$2$1 r0 = (com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1.C21642.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1$2$1 r0 = new com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1$2$1
                        r0.<init>(r9)
                    L18:
                        java.lang.Object r9 = r0.result
                        TG r1 = p000.EnumC1281TG.f14601a
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        r5 = 0
                        if (r2 == 0) goto L40
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        p000.AbstractC13426uh0.m34954S(r9)
                        goto L98
                    L2c:
                        java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                        java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                        r8.<init>(r9)
                        throw r8
                    L34:
                        java.lang.Object r8 = r0.L$1
                        A90 r8 = (p000.A90) r8
                        java.lang.Object r2 = r0.L$0
                        com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1$2 r2 = (com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1.C21642) r2
                        p000.AbstractC13426uh0.m34954S(r9)
                        goto L78
                    L40:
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
                        if (r8 == 0) goto L66
                        java.lang.String r8 = r8.getProfileId()
                        goto L67
                    L66:
                        r8 = r5
                    L67:
                        r0.L$0 = r7
                        r0.L$1 = r9
                        r0.label = r4
                        java.lang.Object r8 = r6.updateOnProfileReceived(r2, r8, r0)
                        if (r8 != r1) goto L74
                        goto L97
                    L74:
                        r2 = r9
                        r9 = r8
                        r8 = r2
                        r2 = r7
                    L78:
                        com.adapty.internal.data.models.ProfileDto r9 = (com.adapty.internal.data.models.ProfileDto) r9
                        com.adapty.models.AdaptyPurchaseResult$Success r4 = new com.adapty.models.AdaptyPurchaseResult$Success
                        com.adapty.internal.domain.PurchasesInteractor r6 = r2.this$0
                        com.adapty.internal.utils.ProfileMapper r6 = com.adapty.internal.domain.PurchasesInteractor.access$getProfileMapper$p(r6)
                        com.adapty.models.AdaptyProfile r9 = r6.map(r9)
                        com.android.billingclient.api.Purchase r2 = r2.$purchase$inlined
                        r4.<init>(r9, r2)
                        r0.L$0 = r5
                        r0.L$1 = r5
                        r0.label = r3
                        java.lang.Object r8 = r8.emit(r4, r0)
                        if (r8 != r1) goto L98
                    L97:
                        return r1
                    L98:
                        Ti2 r8 = p000.Ti2.f14964a
                        return r8
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.PurchasesInteractor$validatePurchase$$inlined$map$1.C21642.emit(java.lang.Object, yF):java.lang.Object");
                }
            }

            @Override // p000.InterfaceC13999y90
            public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                Object collect = InterfaceC13999y90.this.collect(new C21642(a90, this, purchase), interfaceC8489yF);
                return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
            }
        }, new PurchasesInteractor$validatePurchase$3(product, this, create, purchase, null));
    }

    public final InterfaceC13999y90 makePurchase(Activity activity, AdaptyPaywallProduct product, AdaptyPurchaseParameters params) {
        AbstractC10379bz0.m10865q(activity, "activity");
        AbstractC10379bz0.m10865q(product, "product");
        AbstractC10379bz0.m10865q(params, "params");
        return C90.m1054F(this.storeManager.queryInfoForProduct(product.getVendorProductId(), product.getPayloadData().getType()), new PurchasesInteractor$makePurchase$1(this, product, params, activity, null));
    }

    public final InterfaceC13999y90 reportTransaction(TransactionInfo transactionInfo, String variationId) {
        InterfaceC13999y90 findPurchaseForTransactionId;
        AbstractC10379bz0.m10865q(transactionInfo, "transactionInfo");
        if (variationId == null) {
            return restorePurchases();
        }
        if (transactionInfo instanceof TransactionInfo.Purchase) {
            findPurchaseForTransactionId = new C6556fK(((TransactionInfo.Purchase) transactionInfo).getPurchase(), 1);
        } else {
            if (!(transactionInfo instanceof TransactionInfo.C2348Id)) {
                throw new NoWhenBranchMatchedException();
            }
            findPurchaseForTransactionId = this.storeManager.findPurchaseForTransactionId(((TransactionInfo.C2348Id) transactionInfo).getTransactionId(), 3L);
        }
        return C90.m1054F(findPurchaseForTransactionId, new PurchasesInteractor$reportTransaction$1(transactionInfo, this, variationId, null));
    }

    public final InterfaceC13999y90 restorePurchases() {
        return syncPurchasesInternal(3L, true);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object syncPurchasesIfNeeded(p000.InterfaceC8489yF r12) {
        /*
            r11 = this;
            boolean r0 = r12 instanceof com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$1
            if (r0 == 0) goto L13
            r0 = r12
            com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$1 r0 = (com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$1 r0 = new com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$1
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            java.lang.Object r0 = r0.L$0
            com.adapty.internal.domain.PurchasesInteractor r0 = (com.adapty.internal.domain.PurchasesInteractor) r0
            p000.AbstractC13426uh0.m34954S(r12)
            r5 = r0
            goto L57
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L35:
            p000.AbstractC13426uh0.m34954S(r12)
            com.adapty.internal.data.cache.CacheRepository r12 = r11.cacheRepository
            boolean r12 = r12.getPurchasesHaveBeenSynced()
            if (r12 == 0) goto L47
            fK r12 = new fK
            r0 = 1
            r12.<init>(r4, r0)
            return r12
        L47:
            aQ1 r12 = r11.syncPurchasesSemaphore
            r0.L$0 = r11
            r0.label = r3
            dQ1 r12 = (p000.C10612dQ1) r12
            java.lang.Object r12 = r12.m28819a(r0)
            if (r12 != r1) goto L56
            return r1
        L56:
            r5 = r11
        L57:
            com.adapty.internal.data.cache.CacheRepository r12 = r5.cacheRepository
            boolean r12 = r12.getPurchasesHaveBeenSynced()
            if (r12 == 0) goto L6b
            aQ1 r12 = r5.syncPurchasesSemaphore
            com.adapty.internal.utils.UtilsKt.releaseQuietly(r12)
            fK r12 = new fK
            r0 = 1
            r12.<init>(r4, r0)
            return r12
        L6b:
            r9 = 2
            r10 = 0
            r6 = 3
            r8 = 0
            y90 r12 = syncPurchasesInternal$default(r5, r6, r8, r9, r10)
            com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$2 r0 = new com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$2
            r0.<init>(r5, r4)
            W90 r1 = new W90
            r2 = 2
            r1.<init>(r12, r0, r2)
            com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$3 r12 = new com.adapty.internal.domain.PurchasesInteractor$syncPurchasesIfNeeded$3
            r12.<init>(r5, r4)
            J90 r0 = new J90
            r0.<init>(r1, r12)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.PurchasesInteractor.syncPurchasesIfNeeded(yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object syncPurchasesOnStart(p000.InterfaceC8489yF r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$1
            if (r0 == 0) goto L13
            r0 = r9
            com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$1 r0 = (com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$1 r0 = new com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$1
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r0 = r0.L$0
            com.adapty.internal.domain.PurchasesInteractor r0 = (com.adapty.internal.domain.PurchasesInteractor) r0
            p000.AbstractC13426uh0.m34954S(r9)
            r2 = r0
            goto L47
        L2c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L34:
            p000.AbstractC13426uh0.m34954S(r9)
            aQ1 r9 = r8.syncPurchasesSemaphore
            r0.L$0 = r8
            r0.label = r3
            dQ1 r9 = (p000.C10612dQ1) r9
            java.lang.Object r9 = r9.m28819a(r0)
            if (r9 != r1) goto L46
            return r1
        L46:
            r2 = r8
        L47:
            r6 = 2
            r7 = 0
            r3 = 3
            r5 = 0
            y90 r9 = syncPurchasesInternal$default(r2, r3, r5, r6, r7)
            com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$2 r0 = new com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$2
            r1 = 0
            r0.<init>(r2, r1)
            W90 r3 = new W90
            r4 = 2
            r3.<init>(r9, r0, r4)
            com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$3 r9 = new com.adapty.internal.domain.PurchasesInteractor$syncPurchasesOnStart$3
            r9.<init>(r2, r1)
            J90 r0 = new J90
            r0.<init>(r3, r9)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.PurchasesInteractor.syncPurchasesOnStart(yF):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object syncUnsyncedValidateData(p000.InterfaceC8489yF r14) {
        /*
            r13 = this;
            boolean r0 = r14 instanceof com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$1
            if (r0 == 0) goto L13
            r0 = r14
            com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$1 r0 = (com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$1 r0 = new com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$1
            r0.<init>(r13, r14)
        L18:
            java.lang.Object r14 = r0.result
            TG r1 = p000.EnumC1281TG.f14601a
            int r2 = r0.label
            Ti2 r3 = p000.Ti2.f14964a
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L36
            if (r2 != r4) goto L2e
            java.lang.Object r0 = r0.L$0
            com.adapty.internal.domain.PurchasesInteractor r0 = (com.adapty.internal.domain.PurchasesInteractor) r0
            p000.AbstractC13426uh0.m34954S(r14)
            goto L5c
        L2e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L36:
            p000.AbstractC13426uh0.m34954S(r14)
            com.adapty.internal.data.cache.CacheRepository r14 = r13.cacheRepository
            java.util.Map r14 = r14.getUnsyncedValidateData()
            if (r14 == 0) goto Lb3
            boolean r2 = r14.isEmpty()
            if (r2 != 0) goto L48
            goto L49
        L48:
            r14 = r5
        L49:
            if (r14 != 0) goto L4c
            goto Lb3
        L4c:
            aQ1 r14 = r13.syncValidateDataSemaphore
            r0.L$0 = r13
            r0.label = r4
            dQ1 r14 = (p000.C10612dQ1) r14
            java.lang.Object r14 = r14.m28819a(r0)
            if (r14 != r1) goto L5b
            return r1
        L5b:
            r0 = r13
        L5c:
            com.adapty.internal.data.cache.CacheRepository r14 = r0.cacheRepository
            java.util.Map r14 = r14.getUnsyncedValidateData()
            if (r14 == 0) goto La7
            java.util.Set r14 = r14.entrySet()
            if (r14 == 0) goto La7
            java.lang.Iterable r14 = (java.lang.Iterable) r14
            java.lang.Object r14 = p000.AbstractC8207tz.m34796R0(r14)
            java.util.Map$Entry r14 = (java.util.Map.Entry) r14
            if (r14 != 0) goto L75
            goto La7
        L75:
            java.lang.Object r1 = r14.getKey()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r14 = r14.getValue()
            com.adapty.internal.data.models.requests.ValidateReceiptRequest r14 = (com.adapty.internal.data.models.requests.ValidateReceiptRequest) r14
            com.adapty.internal.domain.AuthInteractor r6 = r0.authInteractor
            com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$4 r10 = new com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$4
            r10.<init>(r0, r14, r5)
            r11 = 3
            r12 = 0
            r7 = 0
            r9 = 0
            y90 r14 = com.adapty.internal.domain.AuthInteractor.runWhenAuthDataSynced$default(r6, r7, r9, r10, r11, r12)
            com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$5 r2 = new com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$5
            r2.<init>(r0, r1, r5)
            W90 r1 = new W90
            r3 = 2
            r1.<init>(r14, r2, r3)
            com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$6 r14 = new com.adapty.internal.domain.PurchasesInteractor$syncUnsyncedValidateData$6
            r14.<init>(r0, r5)
            J90 r0 = new J90
            r0.<init>(r1, r14)
            return r0
        La7:
            aQ1 r14 = r0.syncValidateDataSemaphore
            com.adapty.internal.utils.UtilsKt.releaseQuietly(r14)
            fK r14 = new fK
            r0 = 1
            r14.<init>(r3, r0)
            return r14
        Lb3:
            fK r14 = new fK
            r0 = 1
            r14.<init>(r3, r0)
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.PurchasesInteractor.syncUnsyncedValidateData(yF):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object makePurchase(Activity activity, PurchaseableProduct purchaseableProduct, AdaptyPurchaseParameters adaptyPurchaseParameters, InterfaceC8489yF interfaceC8489yF) {
        C7770nu c7770nu = new C7770nu(1, AbstractC10369bv2.m10803y(interfaceC8489yF));
        c7770nu.m32863t();
        this.storeManager.makePurchase(activity, purchaseableProduct, adaptyPurchaseParameters, new PurchasesInteractor$makePurchase$3$1(c7770nu));
        Object m32862s = c7770nu.m32862s();
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        return m32862s;
    }
}
