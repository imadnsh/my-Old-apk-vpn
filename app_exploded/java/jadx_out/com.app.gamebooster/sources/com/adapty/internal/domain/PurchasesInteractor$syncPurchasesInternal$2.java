package com.adapty.internal.domain;

import com.adapty.errors.AdaptyError;
import com.adapty.errors.AdaptyErrorCode;
import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.cloud.CloudRepository;
import com.adapty.internal.data.cloud.StoreManager;
import com.adapty.internal.data.models.PurchaseRecordModel;
import com.adapty.internal.data.models.SyncedPurchase;
import com.adapty.internal.utils.Logger;
import com.adapty.internal.utils.ProductMapper;
import com.adapty.utils.AdaptyLogLevel;
import com.android.billingclient.api.ProductDetails;
import com.android.billingclient.api.UnfetchedProduct;
import com.google.android.gms.ads.RequestConfiguration;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.telnet.TelnetCommand;
import p000.A90;
import p000.AbstractC0017AF;
import p000.AbstractC0804Lz;
import p000.AbstractC10379bz0;
import p000.AbstractC13426uh0;
import p000.AbstractC8207tz;
import p000.AbstractC8272uz;
import p000.C90;
import p000.EnumC1281TG;
import p000.InterfaceC13999y90;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u001e\u0010\u0005\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0000H\u008a@¢\u0006\u0004\b\b\u0010\t"}, m32050d2 = {"Lkotlin/Pair;", "", "Lcom/adapty/internal/data/models/PurchaseRecordModel;", "", "Lcom/adapty/internal/data/models/SyncedPurchase;", "<name for destructuring parameter 0>", "Ly90;", "Lcom/adapty/models/AdaptyProfile;", "<anonymous>", "(Lkotlin/Pair;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchasesInteractor$syncPurchasesInternal$2 extends P32 implements Function2 {
    final /* synthetic */ boolean $byUser;
    final /* synthetic */ long $maxAttemptCount;
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PurchasesInteractor this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2$2", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u001e\u0010\u0004\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00010\u0000H\u008a@¢\u0006\u0004\b\u0007\u0010\b"}, m32050d2 = {"Lkotlin/Pair;", "", "Lcom/android/billingclient/api/ProductDetails;", "Lcom/android/billingclient/api/UnfetchedProduct;", "<name for destructuring parameter 0>", "Ly90;", "Lcom/adapty/models/AdaptyProfile;", "<anonymous>", "(Lkotlin/Pair;)Ly90;"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2$2 */
    public static final class C21702 extends P32 implements Function2 {
        final /* synthetic */ List<PurchaseRecordModel> $dataToSync;
        final /* synthetic */ long $maxAttemptCount;
        final /* synthetic */ Set<SyncedPurchase> $syncedPurchases;
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PurchasesInteractor this$0;

        @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2$2$1", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
        @Metadata(m32049d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/internal/data/cloud/Response;", "Lcom/adapty/internal/data/models/ProfileDto;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
        /* renamed from: com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2$2$1, reason: invalid class name */
        public static final class AnonymousClass1 extends P32 implements Function1 {
            final /* synthetic */ List<PurchaseRecordModel> $dataToSync;
            final /* synthetic */ List<ProductDetails> $productDetailsList;
            int label;
            final /* synthetic */ PurchasesInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(PurchasesInteractor purchasesInteractor, List<PurchaseRecordModel> list, List<ProductDetails> list2, InterfaceC8489yF interfaceC8489yF) {
                super(1, interfaceC8489yF);
                this.this$0 = purchasesInteractor;
                this.$dataToSync = list;
                this.$productDetailsList = list2;
            }

            @Override // p000.AbstractC7556km
            public final InterfaceC8489yF create(InterfaceC8489yF interfaceC8489yF) {
                return new AnonymousClass1(this.this$0, this.$dataToSync, this.$productDetailsList, interfaceC8489yF);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(InterfaceC8489yF interfaceC8489yF) {
                return ((AnonymousClass1) create(interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
            }

            @Override // p000.AbstractC7556km
            public final Object invokeSuspend(Object obj) {
                CloudRepository cloudRepository;
                ProductMapper productMapper;
                Object obj2;
                EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC13426uh0.m34954S(obj);
                cloudRepository = this.this$0.cloudRepository;
                List<PurchaseRecordModel> list = this.$dataToSync;
                PurchasesInteractor purchasesInteractor = this.this$0;
                List<ProductDetails> list2 = this.$productDetailsList;
                ArrayList arrayList = new ArrayList(AbstractC8272uz.m35021t0(list, 10));
                for (PurchaseRecordModel purchaseRecordModel : list) {
                    productMapper = purchasesInteractor.productMapper;
                    Iterator<T> it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            obj2 = null;
                            break;
                        }
                        obj2 = it.next();
                        if (AbstractC10379bz0.m10859k(((ProductDetails) obj2).getProductId(), AbstractC8207tz.m34797S0(purchaseRecordModel.getProducts()))) {
                            break;
                        }
                    }
                    arrayList.add(productMapper.mapToRestore(purchaseRecordModel, (ProductDetails) obj2));
                }
                return cloudRepository.restorePurchases(arrayList);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21702(PurchasesInteractor purchasesInteractor, long j, List<PurchaseRecordModel> list, Set<SyncedPurchase> set, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = purchasesInteractor;
            this.$maxAttemptCount = j;
            this.$dataToSync = list;
            this.$syncedPurchases = set;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21702 c21702 = new C21702(this.this$0, this.$maxAttemptCount, this.$dataToSync, this.$syncedPurchases, interfaceC8489yF);
            c21702.L$0 = obj;
            return c21702;
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            AuthInteractor authInteractor;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            List list = (List) ((Pair) this.L$0).f51157a;
            authInteractor = this.this$0.authInteractor;
            final InterfaceC13999y90 runWhenAuthDataSynced$default = AuthInteractor.runWhenAuthDataSynced$default(authInteractor, this.$maxAttemptCount, null, new AnonymousClass1(this.this$0, this.$dataToSync, list, null), 2, null);
            final PurchasesInteractor purchasesInteractor = this.this$0;
            final List<PurchaseRecordModel> list2 = this.$dataToSync;
            final Set<SyncedPurchase> set = this.$syncedPurchases;
            return new InterfaceC13999y90() { // from class: com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2$2$invokeSuspend$$inlined$map$1

                @Metadata(m32049d1 = {"\u0000\f\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u00012\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {RequestConfiguration.MAX_AD_CONTENT_RATING_T, "R", "value", "LTi2;", "emit", "(Ljava/lang/Object;LyF;)Ljava/lang/Object;", "<anonymous>"}, m32051k = 3, m32052mv = {1, 8, 0})
                /* renamed from: com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2$2$invokeSuspend$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements A90 {
                    final /* synthetic */ List $dataToSync$inlined;
                    final /* synthetic */ Set $syncedPurchases$inlined;
                    final /* synthetic */ A90 $this_unsafeFlow;
                    final /* synthetic */ PurchasesInteractor this$0;

                    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2$2$invokeSuspend$$inlined$map$1$2", m28806f = "PurchasesInteractor.kt", m28807l = {TelnetCommand.ABORT, 223}, m28808m = "emit")
                    @Metadata(m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
                    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$syncPurchasesInternal$2$2$invokeSuspend$$inlined$map$1$2$1, reason: invalid class name */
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

                    public AnonymousClass2(A90 a90, PurchasesInteractor purchasesInteractor, List list, Set set) {
                        this.$this_unsafeFlow = a90;
                        this.this$0 = purchasesInteractor;
                        this.$dataToSync$inlined = list;
                        this.$syncedPurchases$inlined = set;
                    }

                    /* JADX WARN: Code restructure failed: missing block: B:18:0x012f, code lost:
                    
                        if (r14.emit(r15, r0) != r1) goto L48;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
                    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
                    @Override // p000.A90
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object emit(java.lang.Object r14, p000.InterfaceC8489yF r15) {
                        /*
                            Method dump skipped, instructions count: 309
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.C2163xad00e2d9.AnonymousClass2.emit(java.lang.Object, yF):java.lang.Object");
                    }
                }

                @Override // p000.InterfaceC13999y90
                public Object collect(A90 a90, InterfaceC8489yF interfaceC8489yF) {
                    Object collect = InterfaceC13999y90.this.collect(new AnonymousClass2(a90, purchasesInteractor, list2, set), interfaceC8489yF);
                    return collect == EnumC1281TG.f14601a ? collect : Ti2.f14964a;
                }
            };
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Pair<? extends List<ProductDetails>, ? extends List<UnfetchedProduct>> pair, InterfaceC8489yF interfaceC8489yF) {
            return ((C21702) create(pair, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchasesInteractor$syncPurchasesInternal$2(boolean z, PurchasesInteractor purchasesInteractor, long j, InterfaceC8489yF interfaceC8489yF) {
        super(2, interfaceC8489yF);
        this.$byUser = z;
        this.this$0 = purchasesInteractor;
        this.$maxAttemptCount = j;
    }

    @Override // p000.AbstractC7556km
    public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
        PurchasesInteractor$syncPurchasesInternal$2 purchasesInteractor$syncPurchasesInternal$2 = new PurchasesInteractor$syncPurchasesInternal$2(this.$byUser, this.this$0, this.$maxAttemptCount, interfaceC8489yF);
        purchasesInteractor$syncPurchasesInternal$2.L$0 = obj;
        return purchasesInteractor$syncPurchasesInternal$2;
    }

    @Override // p000.AbstractC7556km
    public final Object invokeSuspend(Object obj) {
        List list;
        Object obj2;
        CacheRepository cacheRepository;
        EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        AbstractC13426uh0.m34954S(obj);
        Pair pair = (Pair) this.L$0;
        List list2 = (List) pair.f51157a;
        Set set = (Set) pair.f51158b;
        if (this.$byUser) {
            list = list2;
        } else {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : list2) {
                PurchaseRecordModel purchaseRecordModel = (PurchaseRecordModel) obj3;
                Iterator it = set.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        obj2 = null;
                        break;
                    }
                    obj2 = it.next();
                    SyncedPurchase syncedPurchase = (SyncedPurchase) obj2;
                    if (AbstractC10379bz0.m10859k(syncedPurchase.getPurchaseToken(), purchaseRecordModel.getPurchaseToken())) {
                        Long purchaseTime = syncedPurchase.getPurchaseTime();
                        long purchaseTime2 = purchaseRecordModel.getPurchaseTime();
                        if (purchaseTime != null && purchaseTime.longValue() == purchaseTime2) {
                            break;
                        }
                    }
                }
                if (obj2 == null) {
                    arrayList.add(obj3);
                }
            }
            list = arrayList;
        }
        if (list.isEmpty()) {
            cacheRepository = this.this$0.cacheRepository;
            cacheRepository.setPurchasesHaveBeenSynced(true);
            Logger logger = Logger.INSTANCE;
            AdaptyLogLevel adaptyLogLevel = AdaptyLogLevel.INFO;
            if (logger.canLog(adaptyLogLevel.value)) {
                AbstractC0804Lz.m4603t(adaptyLogLevel, "No purchases to restore", logger.getLogExecutor());
            }
            throw new AdaptyError(null, "No purchases to restore", AdaptyErrorCode.NO_PURCHASES_TO_RESTORE, 1, null);
        }
        StoreManager storeManager = this.this$0.storeManager;
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) AbstractC8207tz.m34797S0(((PurchaseRecordModel) it2.next()).getProducts());
            if (str != null) {
                arrayList2.add(str);
            }
        }
        return C90.m1054F(storeManager.queryProductDetails(arrayList2, this.$maxAttemptCount), new C21702(this.this$0, this.$maxAttemptCount, list, set, null));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Pair<? extends List<PurchaseRecordModel>, ? extends Set<SyncedPurchase>> pair, InterfaceC8489yF interfaceC8489yF) {
        return ((PurchasesInteractor$syncPurchasesInternal$2) create(pair, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
    }
}
