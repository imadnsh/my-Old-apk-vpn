.class public final Lcom/adapty/internal/domain/PurchasesInteractor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\t\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0001\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J%\u0010\u001c\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ+\u0010$\u001a\u00020#2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008$\u0010%J\'\u0010*\u001a\u0008\u0012\u0004\u0012\u00020)0\u001a2\u0006\u0010\'\u001a\u00020&2\u0008\u0008\u0002\u0010(\u001a\u00020\u0012H\u0002\u00a2\u0006\u0004\u0008*\u0010+J+\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020,2\u0006\u0010\"\u001a\u00020!\u00a2\u0006\u0004\u0008$\u0010-J\u0019\u0010.\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u001aH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008.\u0010/J\u0013\u00100\u001a\u0008\u0012\u0004\u0012\u00020)0\u001a\u00a2\u0006\u0004\u00080\u00101J\u001b\u00102\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010)0\u001aH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00082\u0010/J\u0019\u00103\u001a\u0008\u0012\u0004\u0012\u00020)0\u001aH\u0086@\u00f8\u0001\u0000\u00a2\u0006\u0004\u00083\u0010/J%\u00108\u001a\u0008\u0012\u0004\u0012\u00020)0\u001a2\u0006\u00105\u001a\u0002042\u0008\u00107\u001a\u0004\u0018\u000106\u00a2\u0006\u0004\u00088\u00109R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010<R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010=R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010>R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010?R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010@R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010AR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010BR\u0014\u0010D\u001a\u00020C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008D\u0010ER\u0014\u0010F\u001a\u00020C8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008F\u0010E\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006G"
    }
    d2 = {
        "Lcom/adapty/internal/domain/PurchasesInteractor;",
        "",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "authInteractor",
        "Lcom/adapty/internal/domain/ProfileInteractor;",
        "profileInteractor",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "cloudRepository",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/data/cloud/StoreManager;",
        "storeManager",
        "Lcom/adapty/internal/utils/ProductMapper;",
        "productMapper",
        "Lcom/adapty/internal/utils/ProfileMapper;",
        "profileMapper",
        "Lcom/adapty/internal/utils/OfflineProfileManager;",
        "offlineProfileManager",
        "",
        "allowLocalPAL",
        "<init>",
        "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/internal/utils/ProductMapper;Lcom/adapty/internal/utils/ProfileMapper;Lcom/adapty/internal/utils/OfflineProfileManager;Z)V",
        "Lcom/android/billingclient/api/Purchase;",
        "purchase",
        "Lcom/adapty/internal/domain/models/PurchaseableProduct;",
        "product",
        "Ly90;",
        "Lcom/adapty/models/AdaptyPurchaseResult;",
        "validatePurchase",
        "(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;",
        "Landroid/app/Activity;",
        "activity",
        "purchaseableProduct",
        "Lcom/adapty/models/AdaptyPurchaseParameters;",
        "params",
        "Lcom/adapty/internal/data/models/PurchaseResult;",
        "makePurchase",
        "(Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/models/AdaptyPurchaseParameters;LyF;)Ljava/lang/Object;",
        "",
        "maxAttemptCount",
        "byUser",
        "Lcom/adapty/models/AdaptyProfile;",
        "syncPurchasesInternal",
        "(JZ)Ly90;",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;)Ly90;",
        "syncUnsyncedValidateData",
        "(LyF;)Ljava/lang/Object;",
        "restorePurchases",
        "()Ly90;",
        "syncPurchasesIfNeeded",
        "syncPurchasesOnStart",
        "Lcom/adapty/utils/TransactionInfo;",
        "transactionInfo",
        "",
        "variationId",
        "reportTransaction",
        "(Lcom/adapty/utils/TransactionInfo;Ljava/lang/String;)Ly90;",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "Lcom/adapty/internal/domain/ProfileInteractor;",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/data/cloud/StoreManager;",
        "Lcom/adapty/internal/utils/ProductMapper;",
        "Lcom/adapty/internal/utils/ProfileMapper;",
        "Lcom/adapty/internal/utils/OfflineProfileManager;",
        "Z",
        "LaQ1;",
        "syncPurchasesSemaphore",
        "LaQ1;",
        "syncValidateDataSemaphore",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final allowLocalPAL:Z

.field private final authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

.field private final offlineProfileManager:Lcom/adapty/internal/utils/OfflineProfileManager;

.field private final productMapper:Lcom/adapty/internal/utils/ProductMapper;

.field private final profileInteractor:Lcom/adapty/internal/domain/ProfileInteractor;

.field private final profileMapper:Lcom/adapty/internal/utils/ProfileMapper;

.field private final storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

.field private final syncPurchasesSemaphore:LaQ1;

.field private final syncValidateDataSemaphore:LaQ1;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/internal/utils/ProductMapper;Lcom/adapty/internal/utils/ProfileMapper;Lcom/adapty/internal/utils/OfflineProfileManager;Z)V
    .locals 1

    const-string v0, "authInteractor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "profileInteractor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cloudRepository"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storeManager"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productMapper"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "profileMapper"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "offlineProfileManager"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->profileInteractor:Lcom/adapty/internal/domain/ProfileInteractor;

    iput-object p3, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    iput-object p4, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p5, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    iput-object p6, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->productMapper:Lcom/adapty/internal/utils/ProductMapper;

    iput-object p7, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->profileMapper:Lcom/adapty/internal/utils/ProfileMapper;

    iput-object p8, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->offlineProfileManager:Lcom/adapty/internal/utils/OfflineProfileManager;

    iput-boolean p9, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->allowLocalPAL:Z

    new-instance p1, Lcom/adapty/internal/domain/PurchasesInteractor$1;

    const/4 p2, 0x0

    invoke-direct {p1, p0, p2}, Lcom/adapty/internal/domain/PurchasesInteractor$1;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->execute(Lkotlin/jvm/functions/Function2;)LZA0;

    sget p1, LfQ1;->a:I

    new-instance p1, LeQ1;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LdQ1;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesSemaphore:LaQ1;

    new-instance p1, LeQ1;

    invoke-direct {p1, p2}, LdQ1;-><init>(I)V

    iput-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->syncValidateDataSemaphore:LaQ1;

    return-void
.end method

.method public static final synthetic access$getAllowLocalPAL$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Z
    .locals 0

    iget-boolean p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->allowLocalPAL:Z

    return p0
.end method

.method public static final synthetic access$getAuthInteractor$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/domain/AuthInteractor;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    return-object p0
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getCloudRepository$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    return-object p0
.end method

.method public static final synthetic access$getOfflineProfileManager$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/utils/OfflineProfileManager;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->offlineProfileManager:Lcom/adapty/internal/utils/OfflineProfileManager;

    return-object p0
.end method

.method public static final synthetic access$getProductMapper$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/utils/ProductMapper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->productMapper:Lcom/adapty/internal/utils/ProductMapper;

    return-object p0
.end method

.method public static final synthetic access$getProfileInteractor$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/domain/ProfileInteractor;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->profileInteractor:Lcom/adapty/internal/domain/ProfileInteractor;

    return-object p0
.end method

.method public static final synthetic access$getProfileMapper$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/utils/ProfileMapper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->profileMapper:Lcom/adapty/internal/utils/ProfileMapper;

    return-object p0
.end method

.method public static final synthetic access$getStoreManager$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/data/cloud/StoreManager;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    return-object p0
.end method

.method public static final synthetic access$getSyncPurchasesSemaphore$p(Lcom/adapty/internal/domain/PurchasesInteractor;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesSemaphore:LaQ1;

    return-object p0
.end method

.method public static final synthetic access$getSyncValidateDataSemaphore$p(Lcom/adapty/internal/domain/PurchasesInteractor;)LaQ1;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->syncValidateDataSemaphore:LaQ1;

    return-object p0
.end method

.method public static final synthetic access$makePurchase(Lcom/adapty/internal/domain/PurchasesInteractor;Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/models/AdaptyPurchaseParameters;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/PurchasesInteractor;->makePurchase(Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/models/AdaptyPurchaseParameters;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$validatePurchase(Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/domain/PurchasesInteractor;->validatePurchase(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;

    move-result-object p0

    return-object p0
.end method

.method private final makePurchase(Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/models/AdaptyPurchaseParameters;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/adapty/internal/domain/models/PurchaseableProduct;",
            "Lcom/adapty/models/AdaptyPurchaseParameters;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 3
    new-instance v0, Lnu;

    invoke-static {p4}, Lbv2;->y(LyF;)LyF;

    move-result-object p4

    const/4 v1, 0x1

    invoke-direct {v0, v1, p4}, Lnu;-><init>(ILyF;)V

    .line 4
    invoke-virtual {v0}, Lnu;->t()V

    .line 5
    invoke-static {p0}, Lcom/adapty/internal/domain/PurchasesInteractor;->access$getStoreManager$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/data/cloud/StoreManager;

    move-result-object p4

    new-instance v1, Lcom/adapty/internal/domain/PurchasesInteractor$makePurchase$3$1;

    invoke-direct {v1, v0}, Lcom/adapty/internal/domain/PurchasesInteractor$makePurchase$3$1;-><init>(Llu;)V

    invoke-virtual {p4, p1, p2, p3, v1}, Lcom/adapty/internal/data/cloud/StoreManager;->makePurchase(Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/models/AdaptyPurchaseParameters;Lkotlin/jvm/functions/Function1;)V

    .line 6
    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    .line 7
    sget-object p2, LTG;->a:LTG;

    return-object p1
.end method

.method private final syncPurchasesInternal(JZ)Ly90;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(JZ)",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreManager;->getPurchaseHistoryDataToRestore(J)Ly90;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getSyncedPurchases()Ljava/util/Set;

    move-result-object v1

    new-instance v2, LfK;

    const/4 v3, 0x1

    invoke-direct {v2, v1, v3}, LfK;-><init>(Ljava/lang/Object;I)V

    new-instance v1, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesInternal$1;

    const/4 v3, 0x0

    invoke-direct {v1, v3}, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesInternal$1;-><init>(LyF;)V

    new-instance v3, LiA;

    invoke-direct {v3, v2, v0, v1}, LiA;-><init>(Ly90;Ly90;LHe0;)V

    new-instance v4, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesInternal$2;

    const/4 v9, 0x0

    move-object v6, p0

    move-wide v7, p1

    move v5, p3

    invoke-direct/range {v4 .. v9}, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesInternal$2;-><init>(ZLcom/adapty/internal/domain/PurchasesInteractor;JLyF;)V

    invoke-static {v3, v4}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic syncPurchasesInternal$default(Lcom/adapty/internal/domain/PurchasesInteractor;JZILjava/lang/Object;)Ly90;
    .locals 0

    and-int/lit8 p4, p4, 0x2

    if-eqz p4, :cond_0

    const/4 p3, 0x0

    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesInternal(JZ)Ly90;

    move-result-object p0

    return-object p0
.end method

.method private final validatePurchase(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/Purchase;",
            "Lcom/adapty/internal/domain/models/PurchaseableProduct;",
            ")",
            "Ly90;"
        }
    .end annotation

    sget-object v0, Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;->Companion:Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Companion;

    iget-object v1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v1

    iget-object v3, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v3}, Lcom/adapty/internal/data/cache/CacheRepository;->getOnboardingVariationId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, p1, p2, v3}, Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest$Companion;->create(Ljava/lang/String;Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;Ljava/lang/String;)Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;

    move-result-object v3

    iget-object v6, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v10, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$1;

    const/4 v0, 0x0

    invoke-direct {v10, p0, v3, p1, v0}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$1;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;LyF;)V

    const/4 v11, 0x3

    const/4 v12, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    invoke-static/range {v6 .. v12}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object v0

    new-instance v6, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$$inlined$map$1;

    invoke-direct {v6, v0, p0, p1}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/android/billingclient/api/Purchase;)V

    new-instance v0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;

    const/4 v5, 0x0

    move-object v2, p0

    move-object v4, p1

    move-object v1, p2

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;-><init>(Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;LyF;)V

    new-instance v1, LJ90;

    invoke-direct {v1, v6, v0}, LJ90;-><init>(Ly90;LHe0;)V

    return-object v1
.end method


# virtual methods
.method public final makePurchase(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            "Lcom/adapty/models/AdaptyPurchaseParameters;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "product"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "params"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getVendorProductId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPaywallProduct;->getPayloadData$adapty_release()Lcom/adapty/models/AdaptyPaywallProduct$Payload;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/models/AdaptyPaywallProduct$Payload;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/adapty/internal/data/cloud/StoreManager;->queryInfoForProduct(Ljava/lang/String;Ljava/lang/String;)Ly90;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/adapty/internal/domain/PurchasesInteractor$makePurchase$1;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v5, p1

    move-object v3, p2

    move-object v4, p3

    invoke-direct/range {v1 .. v6}, Lcom/adapty/internal/domain/PurchasesInteractor$makePurchase$1;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;Landroid/app/Activity;LyF;)V

    invoke-static {v0, v1}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object p1

    return-object p1
.end method

.method public final reportTransaction(Lcom/adapty/utils/TransactionInfo;Ljava/lang/String;)Ly90;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/TransactionInfo;",
            "Ljava/lang/String;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "transactionInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_2

    instance-of v0, p1, Lcom/adapty/utils/TransactionInfo$Purchase;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/utils/TransactionInfo$Purchase;

    invoke-virtual {v0}, Lcom/adapty/utils/TransactionInfo$Purchase;->getPurchase()Lcom/android/billingclient/api/Purchase;

    move-result-object v0

    new-instance v1, LfK;

    const/4 v2, 0x1

    invoke-direct {v1, v0, v2}, LfK;-><init>(Ljava/lang/Object;I)V

    goto :goto_0

    :cond_0
    instance-of v0, p1, Lcom/adapty/utils/TransactionInfo$Id;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Lcom/adapty/utils/TransactionInfo$Id;

    invoke-virtual {v0}, Lcom/adapty/utils/TransactionInfo$Id;->getTransactionId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    const-wide/16 v2, 0x3

    invoke-virtual {v1, v0, v2, v3}, Lcom/adapty/internal/data/cloud/StoreManager;->findPurchaseForTransactionId(Ljava/lang/String;J)Ly90;

    move-result-object v1

    :goto_0
    new-instance v0, Lcom/adapty/internal/domain/PurchasesInteractor$reportTransaction$1;

    const/4 v2, 0x0

    invoke-direct {v0, p1, p0, p2, v2}, Lcom/adapty/internal/domain/PurchasesInteractor$reportTransaction$1;-><init>(Lcom/adapty/utils/TransactionInfo;Lcom/adapty/internal/domain/PurchasesInteractor;Ljava/lang/String;LyF;)V

    invoke-static {v1, v0}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_2
    invoke-virtual {p0}, Lcom/adapty/internal/domain/PurchasesInteractor;->restorePurchases()Ly90;

    move-result-object p1

    return-object p1
.end method

.method public final restorePurchases()Ly90;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    const-wide/16 v0, 0x3

    const/4 v2, 0x1

    invoke-direct {p0, v0, v1, v2}, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesInternal(JZ)Ly90;

    move-result-object v0

    return-object v0
.end method

.method public final syncPurchasesIfNeeded(LyF;)Ljava/lang/Object;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;

    iget v1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;->label:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v5, v0

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getPurchasesHaveBeenSynced()Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, LfK;

    const/4 v0, 0x1

    invoke-direct {p1, v4, v0}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :cond_3
    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesSemaphore:LaQ1;

    iput-object p0, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$1;->label:I

    check-cast p1, LdQ1;

    invoke-virtual {p1, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_4

    return-object v1

    :cond_4
    move-object v5, p0

    :goto_1
    iget-object p1, v5, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getPurchasesHaveBeenSynced()Z

    move-result p1

    if-eqz p1, :cond_5

    iget-object p1, v5, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesSemaphore:LaQ1;

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->releaseQuietly(LaQ1;)V

    new-instance p1, LfK;

    const/4 v0, 0x1

    invoke-direct {p1, v4, v0}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :cond_5
    const/4 v9, 0x2

    const/4 v10, 0x0

    const-wide/16 v6, 0x3

    const/4 v8, 0x0

    invoke-static/range {v5 .. v10}, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesInternal$default(Lcom/adapty/internal/domain/PurchasesInteractor;JZILjava/lang/Object;)Ly90;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$2;

    invoke-direct {v0, v5, v4}, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$2;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    new-instance v1, LW90;

    const/4 v2, 0x2

    invoke-direct {v1, p1, v0, v2}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    new-instance p1, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$3;

    invoke-direct {p1, v5, v4}, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesIfNeeded$3;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    new-instance v0, LJ90;

    invoke-direct {v0, v1, p1}, LJ90;-><init>(Ly90;LHe0;)V

    return-object v0
.end method

.method public final syncPurchasesOnStart(LyF;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;

    iget v1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v2, v0

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesSemaphore:LaQ1;

    iput-object p0, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;->L$0:Ljava/lang/Object;

    iput v3, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$1;->label:I

    check-cast p1, LdQ1;

    invoke-virtual {p1, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v2, p0

    :goto_1
    const/4 v6, 0x2

    const/4 v7, 0x0

    const-wide/16 v3, 0x3

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesInternal$default(Lcom/adapty/internal/domain/PurchasesInteractor;JZILjava/lang/Object;)Ly90;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$2;

    const/4 v1, 0x0

    invoke-direct {v0, v2, v1}, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$2;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    new-instance v3, LW90;

    const/4 v4, 0x2

    invoke-direct {v3, p1, v0, v4}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    new-instance p1, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$3;

    invoke-direct {p1, v2, v1}, Lcom/adapty/internal/domain/PurchasesInteractor$syncPurchasesOnStart$3;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    new-instance v0, LJ90;

    invoke-direct {v0, v3, p1}, LJ90;-><init>(Ly90;LHe0;)V

    return-object v0
.end method

.method public final syncUnsyncedValidateData(LyF;)Ljava/lang/Object;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;

    iget v1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->label:I

    sget-object v3, LTi2;->a:LTi2;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object v0, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedValidateData()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_8

    invoke-interface {p1}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    move-object p1, v5

    :goto_1
    if-nez p1, :cond_4

    goto :goto_4

    :cond_4
    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor;->syncValidateDataSemaphore:LaQ1;

    iput-object p0, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->L$0:Ljava/lang/Object;

    iput v4, v0, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$1;->label:I

    check-cast p1, LdQ1;

    invoke-virtual {p1, v0}, LdQ1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_5

    return-object v1

    :cond_5
    move-object v0, p0

    :goto_2
    iget-object p1, v0, Lcom/adapty/internal/domain/PurchasesInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedValidateData()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    if-eqz p1, :cond_7

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->R0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map$Entry;

    if-nez p1, :cond_6

    goto :goto_3

    :cond_6
    invoke-interface {p1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {p1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;

    iget-object v6, v0, Lcom/adapty/internal/domain/PurchasesInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v10, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$4;

    invoke-direct {v10, v0, p1, v5}, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$4;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;LyF;)V

    const/4 v11, 0x3

    const/4 v12, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    invoke-static/range {v6 .. v12}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object p1

    new-instance v2, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$5;

    invoke-direct {v2, v0, v1, v5}, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$5;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;Ljava/lang/String;LyF;)V

    new-instance v1, LW90;

    const/4 v3, 0x2

    invoke-direct {v1, p1, v2, v3}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    new-instance p1, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$6;

    invoke-direct {p1, v0, v5}, Lcom/adapty/internal/domain/PurchasesInteractor$syncUnsyncedValidateData$6;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    new-instance v0, LJ90;

    invoke-direct {v0, v1, p1}, LJ90;-><init>(Ly90;LHe0;)V

    return-object v0

    :cond_7
    :goto_3
    iget-object p1, v0, Lcom/adapty/internal/domain/PurchasesInteractor;->syncValidateDataSemaphore:LaQ1;

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->releaseQuietly(LaQ1;)V

    new-instance p1, LfK;

    const/4 v0, 0x1

    invoke-direct {p1, v3, v0}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object p1

    :cond_8
    :goto_4
    new-instance p1, LfK;

    const/4 v0, 0x1

    invoke-direct {p1, v3, v0}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object p1
.end method
