.class public final Lcom/adapty/internal/domain/PaywallInteractor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00b2\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0001\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J)\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00150\u0014H\u0002\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ7\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\"0 0\u00172\u000c\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u00182\u0006\u0010\u001f\u001a\u00020\u001eH\u0002\u00a2\u0006\u0004\u0008#\u0010$J\u001f\u0010(\u001a\u00020\'2\u000e\u0008\u0002\u0010&\u001a\u0008\u0012\u0004\u0012\u00020%0\u0018H\u0002\u00a2\u0006\u0004\u0008(\u0010)J!\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010+\u001a\u00020*\u00a2\u0006\u0004\u0008\u001a\u0010,J!\u0010\u001a\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00190\u00180\u00172\u0006\u0010-\u001a\u00020\u0015\u00a2\u0006\u0004\u0008\u001a\u0010.J+\u00100\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\"0\u0018\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020%0\u00180/0\u0017\u00a2\u0006\u0004\u00080\u00101J\u001b\u00105\u001a\u0008\u0012\u0004\u0012\u0002040\u00172\u0006\u00103\u001a\u000202\u00a2\u0006\u0004\u00085\u00106J\u0015\u00109\u001a\u0002082\u0006\u00107\u001a\u00020\u0019\u00a2\u0006\u0004\u00089\u0010:J%\u0010?\u001a\u0002042\u0006\u0010<\u001a\u00020;2\u0006\u00107\u001a\u00020\u00192\u0006\u0010>\u001a\u00020=\u00a2\u0006\u0004\u0008?\u0010@J\u0015\u00109\u001a\u0002082\u0006\u0010-\u001a\u00020\u0015\u00a2\u0006\u0004\u00089\u0010AJ%\u0010?\u001a\u0002042\u0006\u0010<\u001a\u00020;2\u0006\u0010-\u001a\u00020\u00152\u0006\u0010>\u001a\u00020=\u00a2\u0006\u0004\u0008?\u0010BR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010CR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010DR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010ER\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010FR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010GR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010HR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010IR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010J\u00a8\u0006K"
    }
    d2 = {
        "Lcom/adapty/internal/domain/PaywallInteractor;",
        "",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "cloudRepository",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "lifecycleManager",
        "Lcom/adapty/internal/data/cloud/StoreManager;",
        "storeManager",
        "Lcom/adapty/internal/utils/ProductMapper;",
        "productMapper",
        "Lcom/adapty/internal/utils/WebPaywallUrlCreator;",
        "webPaywallUrlCreator",
        "Lcom/adapty/internal/data/cloud/BrowserLauncher;",
        "browserLauncher",
        "",
        "allowLocalPAL",
        "<init>",
        "(Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/internal/utils/ProductMapper;Lcom/adapty/internal/utils/WebPaywallUrlCreator;Lcom/adapty/internal/data/cloud/BrowserLauncher;Z)V",
        "",
        "Lcom/adapty/models/AdaptyFlowPaywall;",
        "paywalls",
        "Ly90;",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "getPaywallProducts",
        "(Ljava/lang/Iterable;)Ly90;",
        "Lcom/adapty/internal/domain/models/BackendProduct;",
        "products",
        "",
        "maxAttemptCount",
        "",
        "",
        "Lcom/android/billingclient/api/ProductDetails;",
        "getBillingInfo",
        "(Ljava/util/List;J)Ly90;",
        "Lcom/android/billingclient/api/UnfetchedProduct;",
        "unfetchedProductList",
        "",
        "throwNoProductIdsFoundError",
        "(Ljava/util/List;)Ljava/lang/Void;",
        "Lcom/adapty/models/AdaptyFlow;",
        "flow",
        "(Lcom/adapty/models/AdaptyFlow;)Ly90;",
        "paywall",
        "(Lcom/adapty/models/AdaptyFlowPaywall;)Ly90;",
        "Lkotlin/Pair;",
        "getProductsOnStart",
        "()Ly90;",
        "Lcom/adapty/utils/FileLocation;",
        "source",
        "LTi2;",
        "setFallback",
        "(Lcom/adapty/utils/FileLocation;)Ly90;",
        "product",
        "Landroid/net/Uri;",
        "createWebPaywallUrl",
        "(Lcom/adapty/models/AdaptyPaywallProduct;)Landroid/net/Uri;",
        "Landroid/app/Activity;",
        "activity",
        "Lcom/adapty/models/AdaptyWebPresentation;",
        "presentation",
        "openWebPaywall",
        "(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;)V",
        "(Lcom/adapty/models/AdaptyFlowPaywall;)Landroid/net/Uri;",
        "(Landroid/app/Activity;Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/models/AdaptyWebPresentation;)V",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "Lcom/adapty/internal/data/cloud/StoreManager;",
        "Lcom/adapty/internal/utils/ProductMapper;",
        "Lcom/adapty/internal/utils/WebPaywallUrlCreator;",
        "Lcom/adapty/internal/data/cloud/BrowserLauncher;",
        "Z",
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

.field private final browserLauncher:Lcom/adapty/internal/data/cloud/BrowserLauncher;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

.field private final lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

.field private final productMapper:Lcom/adapty/internal/utils/ProductMapper;

.field private final storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

.field private final webPaywallUrlCreator:Lcom/adapty/internal/utils/WebPaywallUrlCreator;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/internal/utils/ProductMapper;Lcom/adapty/internal/utils/WebPaywallUrlCreator;Lcom/adapty/internal/data/cloud/BrowserLauncher;Z)V
    .locals 1

    const-string v0, "cloudRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycleManager"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storeManager"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productMapper"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "webPaywallUrlCreator"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "browserLauncher"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/PaywallInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    iput-object p2, p0, Lcom/adapty/internal/domain/PaywallInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p3, p0, Lcom/adapty/internal/domain/PaywallInteractor;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    iput-object p4, p0, Lcom/adapty/internal/domain/PaywallInteractor;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    iput-object p5, p0, Lcom/adapty/internal/domain/PaywallInteractor;->productMapper:Lcom/adapty/internal/utils/ProductMapper;

    iput-object p6, p0, Lcom/adapty/internal/domain/PaywallInteractor;->webPaywallUrlCreator:Lcom/adapty/internal/utils/WebPaywallUrlCreator;

    iput-object p7, p0, Lcom/adapty/internal/domain/PaywallInteractor;->browserLauncher:Lcom/adapty/internal/data/cloud/BrowserLauncher;

    iput-boolean p8, p0, Lcom/adapty/internal/domain/PaywallInteractor;->allowLocalPAL:Z

    return-void
.end method

.method public static final synthetic access$getAllowLocalPAL$p(Lcom/adapty/internal/domain/PaywallInteractor;)Z
    .locals 0

    iget-boolean p0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->allowLocalPAL:Z

    return p0
.end method

.method public static final synthetic access$getBillingInfo(Lcom/adapty/internal/domain/PaywallInteractor;Ljava/util/List;J)Ly90;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/domain/PaywallInteractor;->getBillingInfo(Ljava/util/List;J)Ly90;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/domain/PaywallInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getCloudRepository$p(Lcom/adapty/internal/domain/PaywallInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    return-object p0
.end method

.method public static final synthetic access$getProductMapper$p(Lcom/adapty/internal/domain/PaywallInteractor;)Lcom/adapty/internal/utils/ProductMapper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->productMapper:Lcom/adapty/internal/utils/ProductMapper;

    return-object p0
.end method

.method public static final synthetic access$getStoreManager$p(Lcom/adapty/internal/domain/PaywallInteractor;)Lcom/adapty/internal/data/cloud/StoreManager;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    return-object p0
.end method

.method public static final synthetic access$throwNoProductIdsFoundError(Lcom/adapty/internal/domain/PaywallInteractor;Ljava/util/List;)Ljava/lang/Void;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/domain/PaywallInteractor;->throwNoProductIdsFoundError(Ljava/util/List;)Ljava/lang/Void;

    move-result-object p0

    return-object p0
.end method

.method private final getBillingInfo(Ljava/util/List;J)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/internal/domain/models/BackendProduct;",
            ">;J)",
            "Ly90;"
        }
    .end annotation

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/domain/models/BackendProduct;

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/BackendProduct;->getVendorProductId()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {v0}, Ltz;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    invoke-virtual {v0, p1, p2, p3}, Lcom/adapty/internal/data/cloud/StoreManager;->queryProductDetails(Ljava/util/List;J)Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/PaywallInteractor$getBillingInfo$$inlined$map$1;

    invoke-direct {p2, p1, p0}, Lcom/adapty/internal/domain/PaywallInteractor$getBillingInfo$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/PaywallInteractor;)V

    return-object p2

    :cond_1
    const/4 p1, 0x1

    const/4 p2, 0x0

    invoke-static {p0, p2, p1, p2}, Lcom/adapty/internal/domain/PaywallInteractor;->throwNoProductIdsFoundError$default(Lcom/adapty/internal/domain/PaywallInteractor;Ljava/util/List;ILjava/lang/Object;)Ljava/lang/Void;

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method

.method private final getPaywallProducts(Ljava/lang/Iterable;)Ly90;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Iterable<",
            "Lcom/adapty/models/AdaptyFlowPaywall;",
            ">;)",
            "Ly90;"
        }
    .end annotation

    .line 3
    new-instance v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$1;-><init>(Ljava/lang/Iterable;LyF;)V

    .line 4
    new-instance v2, LfK;

    invoke-direct {v2, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    .line 5
    new-instance v0, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;

    invoke-direct {v0, p0, p1, v1}, Lcom/adapty/internal/domain/PaywallInteractor$getPaywallProducts$2;-><init>(Lcom/adapty/internal/domain/PaywallInteractor;Ljava/lang/Iterable;LyF;)V

    invoke-static {v2, v0}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object p1

    return-object p1
.end method

.method private final throwNoProductIdsFoundError(Ljava/util/List;)Ljava/lang/Void;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/UnfetchedProduct;",
            ">;)",
            "Ljava/lang/Void;"
        }
    .end annotation

    move-object v0, p1

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v1

    :goto_0
    if-eqz p1, :cond_1

    invoke-static {p1}, Lcom/adapty/internal/data/cloud/BillingClientExtKt;->toLogString(Ljava/util/List;)Ljava/lang/String;

    move-result-object p1

    const-string v0, " Requested products were not fetched by Google Play: "

    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :cond_1
    if-nez v1, :cond_2

    const-string v1, ""

    :cond_2
    const-string p1, "No In-App Purchase product identifiers were found."

    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    sget-object p1, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    iget v1, v0, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {p1, v1}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-static {p1}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    invoke-static {v0, v4, p1}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_3
    new-instance v2, Lcom/adapty/errors/AdaptyError;

    sget-object v5, Lcom/adapty/errors/AdaptyErrorCode;->NO_PRODUCT_IDS_FOUND:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v2
.end method

.method public static synthetic throwNoProductIdsFoundError$default(Lcom/adapty/internal/domain/PaywallInteractor;Ljava/util/List;ILjava/lang/Object;)Ljava/lang/Void;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    sget-object p1, Ls00;->a:Ls00;

    :cond_0
    invoke-direct {p0, p1}, Lcom/adapty/internal/domain/PaywallInteractor;->throwNoProductIdsFoundError(Ljava/util/List;)Ljava/lang/Void;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final createWebPaywallUrl(Lcom/adapty/models/AdaptyFlowPaywall;)Landroid/net/Uri;
    .locals 1

    const-string v0, "paywall"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->webPaywallUrlCreator:Lcom/adapty/internal/utils/WebPaywallUrlCreator;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/utils/WebPaywallUrlCreator;->create(Lcom/adapty/models/AdaptyFlowPaywall;)Landroid/net/Uri;

    move-result-object p1

    return-object p1
.end method

.method public final createWebPaywallUrl(Lcom/adapty/models/AdaptyPaywallProduct;)Landroid/net/Uri;
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->webPaywallUrlCreator:Lcom/adapty/internal/utils/WebPaywallUrlCreator;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/utils/WebPaywallUrlCreator;->create(Lcom/adapty/models/AdaptyPaywallProduct;)Landroid/net/Uri;

    move-result-object p1

    return-object p1
.end method

.method public final getPaywallProducts(Lcom/adapty/models/AdaptyFlow;)Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyFlow;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "flow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyFlow;->getPaywalls()Lcom/adapty/utils/ImmutableList;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/adapty/internal/domain/PaywallInteractor;->getPaywallProducts(Ljava/lang/Iterable;)Ly90;

    move-result-object p1

    return-object p1
.end method

.method public final getPaywallProducts(Lcom/adapty/models/AdaptyFlowPaywall;)Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyFlowPaywall;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "paywall"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-direct {p0, p1}, Lcom/adapty/internal/domain/PaywallInteractor;->getPaywallProducts(Ljava/lang/Iterable;)Ly90;

    move-result-object p1

    return-object p1
.end method

.method public final getProductsOnStart()Ly90;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    invoke-virtual {v0}, Lcom/adapty/internal/utils/LifecycleManager;->onActivateAllowed()Ly90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/PaywallInteractor$getProductsOnStart$1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcom/adapty/internal/domain/PaywallInteractor$getProductsOnStart$1;-><init>(Lcom/adapty/internal/domain/PaywallInteractor;LyF;)V

    invoke-static {v0, v1}, LC90;->T(Ly90;Lkotlin/jvm/functions/Function2;)LIv;

    move-result-object v3

    const/4 v7, 0x2

    const/4 v8, 0x0

    const-wide/16 v4, -0x1

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Lcom/adapty/internal/utils/UtilsKt;->retryIfNecessary$default(Ly90;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/PaywallInteractor$getProductsOnStart$2;

    invoke-direct {v1, p0, v2}, Lcom/adapty/internal/domain/PaywallInteractor$getProductsOnStart$2;-><init>(Lcom/adapty/internal/domain/PaywallInteractor;LyF;)V

    invoke-static {v0, v1}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object v0

    return-object v0
.end method

.method public final openWebPaywall(Landroid/app/Activity;Lcom/adapty/models/AdaptyFlowPaywall;Lcom/adapty/models/AdaptyWebPresentation;)V
    .locals 3

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "paywall"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "presentation"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->webPaywallUrlCreator:Lcom/adapty/internal/utils/WebPaywallUrlCreator;

    invoke-virtual {v0, p2}, Lcom/adapty/internal/utils/WebPaywallUrlCreator;->create(Lcom/adapty/models/AdaptyFlowPaywall;)Landroid/net/Uri;

    move-result-object p2

    .line 5
    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveLastWebPaywallOpenedTime(J)V

    .line 6
    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->browserLauncher:Lcom/adapty/internal/data/cloud/BrowserLauncher;

    invoke-virtual {v0, p1, p2, p3}, Lcom/adapty/internal/data/cloud/BrowserLauncher;->openUrl(Landroid/content/Context;Landroid/net/Uri;Lcom/adapty/models/AdaptyWebPresentation;)V

    return-void
.end method

.method public final openWebPaywall(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;)V
    .locals 3

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "product"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "presentation"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->webPaywallUrlCreator:Lcom/adapty/internal/utils/WebPaywallUrlCreator;

    invoke-virtual {v0, p2}, Lcom/adapty/internal/utils/WebPaywallUrlCreator;->create(Lcom/adapty/models/AdaptyPaywallProduct;)Landroid/net/Uri;

    move-result-object p2

    .line 2
    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveLastWebPaywallOpenedTime(J)V

    .line 3
    iget-object v0, p0, Lcom/adapty/internal/domain/PaywallInteractor;->browserLauncher:Lcom/adapty/internal/data/cloud/BrowserLauncher;

    invoke-virtual {v0, p1, p2, p3}, Lcom/adapty/internal/data/cloud/BrowserLauncher;->openUrl(Landroid/content/Context;Landroid/net/Uri;Lcom/adapty/models/AdaptyWebPresentation;)V

    return-void
.end method

.method public final setFallback(Lcom/adapty/utils/FileLocation;)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/FileLocation;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/domain/PaywallInteractor$setFallback$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lcom/adapty/internal/domain/PaywallInteractor$setFallback$1;-><init>(Lcom/adapty/internal/domain/PaywallInteractor;Lcom/adapty/utils/FileLocation;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method
