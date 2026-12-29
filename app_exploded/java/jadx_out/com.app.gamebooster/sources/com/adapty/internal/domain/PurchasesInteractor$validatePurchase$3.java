package com.adapty.internal.domain;

import com.adapty.internal.data.cache.CacheRepository;
import com.adapty.internal.data.models.ProductPALMappings;
import com.adapty.internal.data.models.ProfileDto;
import com.adapty.internal.data.models.requests.ValidateReceiptRequest;
import com.adapty.internal.domain.models.PurchaseableProduct;
import com.adapty.internal.utils.OfflineProfileManager;
import com.adapty.internal.utils.ProfileMapper;
import com.adapty.models.AdaptyPurchaseResult;
import com.android.billingclient.api.Purchase;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import org.apache.commons.net.imap.IMAP;
import p000.A90;
import p000.AbstractC13426uh0;
import p000.EnumC1281TG;
import p000.InterfaceC6427dM;
import p000.InterfaceC8489yF;
import p000.InterfaceC9040He0;
import p000.P32;
import p000.Ti2;

@InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3", m28806f = "PurchasesInteractor.kt", m28807l = {Sdk.SDKError.Reason.CONFIG_REFRESH_FAILED_VALUE, IMAP.DEFAULT_PORT}, m28808m = "invokeSuspend")
@Metadata(m32049d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, m32050d2 = {"LA90;", "Lcom/adapty/models/AdaptyPurchaseResult$Success;", "", "e", "LTi2;", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
/* loaded from: /home/runner/work/my-Old-apk-vpn/my-Old-apk-vpn/work/splits/com.app.gamebooster/classes.dex */
public final class PurchasesInteractor$validatePurchase$3 extends P32 implements InterfaceC9040He0 {
    final /* synthetic */ PurchaseableProduct $product;
    final /* synthetic */ Purchase $purchase;
    final /* synthetic */ ValidateReceiptRequest $validateData;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ PurchasesInteractor this$0;

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3$1", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, m32050d2 = {"LA90;", "LTi2;", "", "it", "<anonymous>", "(LA90;Ljava/lang/Throwable;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3$1 */
    public static final class C21711 extends P32 implements InterfaceC9040He0 {
        int label;

        public C21711(InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
            return new C21711(interfaceC8489yF).invokeSuspend(Ti2.f14964a);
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

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3$2", m28806f = "PurchasesInteractor.kt", m28807l = {144}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, m32050d2 = {"LA90;", "Lcom/adapty/internal/data/models/ProfileDto;", "LTi2;", "<anonymous>", "(LA90;)V"}, m32051k = 3, m32052mv = {1, 8, 0})
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3$2 */
    public static final class C21722 extends P32 implements Function2 {
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ PurchasesInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21722(PurchasesInteractor purchasesInteractor, InterfaceC8489yF interfaceC8489yF) {
            super(2, interfaceC8489yF);
            this.this$0 = purchasesInteractor;
        }

        @Override // p000.AbstractC7556km
        public final InterfaceC8489yF create(Object obj, InterfaceC8489yF interfaceC8489yF) {
            C21722 c21722 = new C21722(this.this$0, interfaceC8489yF);
            c21722.L$0 = obj;
            return c21722;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(A90 a90, InterfaceC8489yF interfaceC8489yF) {
            return ((C21722) create(a90, interfaceC8489yF)).invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            CacheRepository cacheRepository;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            int i = this.label;
            if (i == 0) {
                AbstractC13426uh0.m34954S(obj);
                A90 a90 = (A90) this.L$0;
                cacheRepository = this.this$0.cacheRepository;
                ProfileDto profile = cacheRepository.getProfile();
                this.label = 1;
                if (a90.emit(profile, this) == enumC1281TG) {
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

    @InterfaceC6427dM(m28805c = "com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3$3", m28806f = "PurchasesInteractor.kt", m28807l = {}, m28808m = "invokeSuspend")
    @Metadata(m32049d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u008a@"}, m32050d2 = {"<anonymous>", "Lcom/adapty/models/AdaptyPurchaseResult$Success;", "profile", "Lcom/adapty/internal/data/models/ProfileDto;", "localPALData", "Lcom/adapty/internal/data/models/ProductPALMappings$ItemExtended;"}, m32051k = 3, m32052mv = {1, 8, 0}, m32054xi = Sdk.SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS_VALUE)
    /* renamed from: com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3$3 */
    public static final class C21733 extends P32 implements InterfaceC9040He0 {

        /* renamed from: $e */
        final /* synthetic */ Throwable f22812$e;
        final /* synthetic */ Purchase $purchase;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;
        final /* synthetic */ PurchasesInteractor this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21733(Throwable th, PurchasesInteractor purchasesInteractor, Purchase purchase, InterfaceC8489yF interfaceC8489yF) {
            super(3, interfaceC8489yF);
            this.f22812$e = th;
            this.this$0 = purchasesInteractor;
            this.$purchase = purchase;
        }

        @Override // p000.InterfaceC9040He0
        public final Object invoke(ProfileDto profileDto, ProductPALMappings.ItemExtended itemExtended, InterfaceC8489yF interfaceC8489yF) {
            C21733 c21733 = new C21733(this.f22812$e, this.this$0, this.$purchase, interfaceC8489yF);
            c21733.L$0 = profileDto;
            c21733.L$1 = itemExtended;
            return c21733.invokeSuspend(Ti2.f14964a);
        }

        @Override // p000.AbstractC7556km
        public final Object invokeSuspend(Object obj) {
            ProfileMapper profileMapper;
            CacheRepository cacheRepository;
            OfflineProfileManager offlineProfileManager;
            EnumC1281TG enumC1281TG = EnumC1281TG.f14601a;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC13426uh0.m34954S(obj);
            ProfileDto profileDto = (ProfileDto) this.L$0;
            ProductPALMappings.ItemExtended itemExtended = (ProductPALMappings.ItemExtended) this.L$1;
            if (itemExtended == null) {
                throw this.f22812$e;
            }
            if (profileDto == null) {
                cacheRepository = this.this$0.cacheRepository;
                profileDto = cacheRepository.getProfile();
                if (profileDto == null) {
                    offlineProfileManager = this.this$0.offlineProfileManager;
                    profileDto = offlineProfileManager.constructProfile();
                }
            }
            profileMapper = this.this$0.profileMapper;
            return new AdaptyPurchaseResult.Success(profileMapper.map(profileDto, itemExtended), this.$purchase);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PurchasesInteractor$validatePurchase$3(PurchaseableProduct purchaseableProduct, PurchasesInteractor purchasesInteractor, ValidateReceiptRequest validateReceiptRequest, Purchase purchase, InterfaceC8489yF interfaceC8489yF) {
        super(3, interfaceC8489yF);
        this.$product = purchaseableProduct;
        this.this$0 = purchasesInteractor;
        this.$validateData = validateReceiptRequest;
        this.$purchase = purchase;
    }

    @Override // p000.InterfaceC9040He0
    public final Object invoke(A90 a90, Throwable th, InterfaceC8489yF interfaceC8489yF) {
        PurchasesInteractor$validatePurchase$3 purchasesInteractor$validatePurchase$3 = new PurchasesInteractor$validatePurchase$3(this.$product, this.this$0, this.$validateData, this.$purchase, interfaceC8489yF);
        purchasesInteractor$validatePurchase$3.L$0 = a90;
        purchasesInteractor$validatePurchase$3.L$1 = th;
        return purchasesInteractor$validatePurchase$3.invokeSuspend(Ti2.f14964a);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00da  */
    @Override // p000.AbstractC7556km
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 219
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
