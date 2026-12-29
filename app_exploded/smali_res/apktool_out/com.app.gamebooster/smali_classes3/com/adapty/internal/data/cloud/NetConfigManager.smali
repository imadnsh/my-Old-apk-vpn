.class public final Lcom/adapty/internal/data/cloud/NetConfigManager;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\u000cH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u000c\u00a2\u0006\u0004\u0008\u000f\u0010\u000eJ\r\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u0015\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\u001a\u00a8\u0006\u001b"
    }
    d2 = {
        "Lcom/adapty/internal/data/cloud/NetConfigManager;",
        "",
        "Lcom/adapty/internal/data/cloud/HttpClient;",
        "httpClient",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/data/cloud/AuxRequestFactory;",
        "auxRequestFactory",
        "Ljava/util/concurrent/locks/ReentrantReadWriteLock;",
        "netConfigLock",
        "<init>",
        "(Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/AuxRequestFactory;Ljava/util/concurrent/locks/ReentrantReadWriteLock;)V",
        "Lcom/adapty/internal/data/models/NetConfig;",
        "fetchNetConfig",
        "()Lcom/adapty/internal/data/models/NetConfig;",
        "getConfig",
        "",
        "getBaseUrl",
        "()Ljava/lang/String;",
        "fromBaseUrl",
        "LTi2;",
        "switch",
        "(Ljava/lang/String;)V",
        "Lcom/adapty/internal/data/cloud/HttpClient;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/data/cloud/AuxRequestFactory;",
        "Ljava/util/concurrent/locks/ReentrantReadWriteLock;",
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
.field private final auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

.field private final netConfigLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/HttpClient;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cloud/AuxRequestFactory;Ljava/util/concurrent/locks/ReentrantReadWriteLock;)V
    .locals 1

    const-string v0, "httpClient"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auxRequestFactory"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "netConfigLock"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p3, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    iput-object p4, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->netConfigLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    return-void
.end method

.method private final fetchNetConfig()Lcom/adapty/internal/data/models/NetConfig;
    .locals 3

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->httpClient:Lcom/adapty/internal/data/cloud/HttpClient;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->auxRequestFactory:Lcom/adapty/internal/data/cloud/AuxRequestFactory;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cloud/AuxRequestFactory;->fetchNetConfigRequest()Lcom/adapty/internal/data/cloud/Request;

    move-result-object v1

    const-class v2, Lcom/adapty/internal/data/models/NetConfig;

    invoke-interface {v0, v1, v2}, Lcom/adapty/internal/data/cloud/HttpClient;->newCall(Lcom/adapty/internal/data/cloud/Request;Ljava/lang/reflect/Type;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/models/NetConfig;

    return-object v0
.end method


# virtual methods
.method public final getBaseUrl()Ljava/lang/String;
    .locals 9

    invoke-virtual {p0}, Lcom/adapty/internal/data/cloud/NetConfigManager;->getConfig()Lcom/adapty/internal/data/models/NetConfig;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/NetConfig;->getCurrentEndpointOrNull()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    iget v2, v1, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v0, v2}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v2

    const-string v5, "Request can\'t be processed: no valid endpoint available"

    if-eqz v2, :cond_0

    invoke-static {v0}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {v1, v5, v0}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_0
    new-instance v3, Lcom/adapty/errors/AdaptyError;

    sget-object v6, Lcom/adapty/errors/AdaptyErrorCode;->BAD_REQUEST:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v3 .. v8}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v3

    :cond_1
    return-object v0
.end method

.method public final getConfig()Lcom/adapty/internal/data/models/NetConfig;
    .locals 6

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->netConfigLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->readLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$ReadLock;

    move-result-object v0

    const-string v1, "netConfigLock.readLock()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getNetConfig()Lcom/adapty/internal/data/models/NetConfig;

    move-result-object v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/NetConfig;->getExpiresAt()J

    move-result-wide v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    cmp-long v2, v2, v4

    if-gez v2, :cond_0

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-object v1

    :cond_0
    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->netConfigLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    const-string v1, "netConfigLock.writeLock()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_1
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getNetConfig()Lcom/adapty/internal/data/models/NetConfig;

    move-result-object v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/NetConfig;->getExpiresAt()J

    move-result-wide v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    cmp-long v2, v2, v4

    if-gez v2, :cond_1

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-object v1

    :cond_1
    :try_start_2
    invoke-direct {p0}, Lcom/adapty/internal/data/cloud/NetConfigManager;->fetchNetConfig()Lcom/adapty/internal/data/models/NetConfig;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2, v1}, Lcom/adapty/internal/data/cache/CacheRepository;->setNetConfig(Lcom/adapty/internal/data/models/NetConfig;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    :try_start_3
    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_0
    invoke-static {v1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_1

    :cond_2
    iget-object v1, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getNetConfig()Lcom/adapty/internal/data/models/NetConfig;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/NetConfig;->extend()V

    :goto_1
    check-cast v1, Lcom/adapty/internal/data/models/NetConfig;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-object v1

    :catchall_1
    move-exception v1

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw v1

    :catchall_2
    move-exception v1

    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw v1
.end method

.method public final switch(Ljava/lang/String;)V
    .locals 3

    const-string v0, "fromBaseUrl"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->netConfigLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v0

    const-string v1, "netConfigLock.writeLock()"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/NetConfigManager;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getNetConfig()Lcom/adapty/internal/data/models/NetConfig;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/NetConfig;->getCurrentEndpointOrNull()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/NetConfig;->switch()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    return-void

    :goto_2
    invoke-static {v0}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    throw p1
.end method
