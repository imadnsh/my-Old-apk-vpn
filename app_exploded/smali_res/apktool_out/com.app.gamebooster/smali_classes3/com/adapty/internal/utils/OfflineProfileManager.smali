.class public final Lcom/adapty/internal/utils/OfflineProfileManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u0015\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\r\u0010\r\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/adapty/internal/utils/OfflineProfileManager;",
        "",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/data/cloud/StoreManager;",
        "storeManager",
        "<init>",
        "(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/StoreManager;)V",
        "Ly90;",
        "Lcom/adapty/internal/data/models/ProductPALMappings$ItemExtended;",
        "getLocalPAL",
        "()Ly90;",
        "Lcom/adapty/internal/data/models/ProfileDto;",
        "constructProfile",
        "()Lcom/adapty/internal/data/models/ProfileDto;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/data/cloud/StoreManager;",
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
.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final storeManager:Lcom/adapty/internal/data/cloud/StoreManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/StoreManager;)V
    .locals 1

    const-string v0, "cacheRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "storeManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/utils/OfflineProfileManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p2, p0, Lcom/adapty/internal/utils/OfflineProfileManager;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    return-void
.end method


# virtual methods
.method public final constructProfile()Lcom/adapty/internal/data/models/ProfileDto;
    .locals 13

    iget-object v0, p0, Lcom/adapty/internal/utils/OfflineProfileManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedAuthData()Lkotlin/Pair;

    move-result-object v0

    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/domain/models/IdentityParams;

    new-instance v2, Lcom/adapty/internal/data/models/ProfileDto;

    if-nez v1, :cond_0

    iget-object v1, p0, Lcom/adapty/internal/utils/OfflineProfileManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v1

    :cond_0
    move-object v3, v1

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adapty/internal/domain/models/IdentityParams;->getCustomerUserId()Ljava/lang/String;

    move-result-object v0

    :goto_0
    move-object v4, v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    sget-object v6, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-string v5, ""

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    invoke-direct/range {v2 .. v12}, Lcom/adapty/internal/data/models/ProfileDto;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/HashMap;Ljava/util/ArrayList;)V

    return-object v2
.end method

.method public final getLocalPAL()Ly90;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/utils/OfflineProfileManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getUnsyncedValidateData()Ljava/util/Map;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_1

    goto :goto_3

    :cond_1
    iget-object v2, p0, Lcom/adapty/internal/utils/OfflineProfileManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheRepository;->getProductPALMappings()Lcom/adapty/internal/data/models/ProductPALMappings;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/ProductPALMappings;->getItems()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    move-object v2, v1

    :goto_1
    if-nez v2, :cond_3

    goto :goto_2

    :cond_3
    iget-object v3, p0, Lcom/adapty/internal/utils/OfflineProfileManager;->storeManager:Lcom/adapty/internal/data/cloud/StoreManager;

    const-wide/16 v4, 0x3

    invoke-virtual {v3, v4, v5}, Lcom/adapty/internal/data/cloud/StoreManager;->queryActivePurchases(J)Ly90;

    move-result-object v3

    new-instance v4, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$1;

    invoke-direct {v4, v1}, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$1;-><init>(LyF;)V

    new-instance v1, LJ90;

    invoke-direct {v1, v3, v4}, LJ90;-><init>(Ly90;LHe0;)V

    new-instance v3, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1;

    invoke-direct {v3, v1, v0, v2}, Lcom/adapty/internal/utils/OfflineProfileManager$getLocalPAL$$inlined$map$1;-><init>(Ly90;Ljava/util/Map;Lcom/adapty/internal/data/models/ProductPALMappings;)V

    return-object v3

    :cond_4
    :goto_2
    sget-object v0, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    iget v3, v2, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v0, v3}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v3

    if-eqz v3, :cond_5

    const-string v3, "Cannot retrieve local access level: no product-to-access-level mappings available"

    invoke-static {v0}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v2, v3, v0}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_5
    new-instance v0, LfK;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object v0

    :cond_6
    :goto_3
    sget-object v0, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->INFO:Lcom/adapty/utils/AdaptyLogLevel;

    iget v3, v2, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v0, v3}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v3

    if-eqz v3, :cond_7

    const-string v3, "Cannot retrieve local access level: no unsynced validate data available"

    invoke-static {v0}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v2, v3, v0}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_7
    new-instance v0, LfK;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method
