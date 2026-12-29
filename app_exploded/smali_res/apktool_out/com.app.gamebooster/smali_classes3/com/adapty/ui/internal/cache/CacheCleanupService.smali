.class public final Lcom/adapty/ui/internal/cache/CacheCleanupService;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/internal/cache/CacheCleanupService$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0001\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\r\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u000cR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\rR\u001c\u0010\u0010\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0010\u0010\u0011\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/ui/internal/cache/CacheCleanupService;",
        "",
        "Lcom/adapty/ui/internal/cache/CacheFileManager;",
        "cacheFileManager",
        "Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;",
        "cacheConfigManager",
        "<init>",
        "(Lcom/adapty/ui/internal/cache/CacheFileManager;Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;)V",
        "LTi2;",
        "clearExpired",
        "()V",
        "clearAll",
        "Lcom/adapty/ui/internal/cache/CacheFileManager;",
        "Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;",
        "Ljava/util/concurrent/ExecutorService;",
        "kotlin.jvm.PlatformType",
        "executor",
        "Ljava/util/concurrent/ExecutorService;",
        "Companion",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field private static final Companion:Lcom/adapty/ui/internal/cache/CacheCleanupService$Companion;

.field private static final TEMP_FILE_VALIDITY_TIME:Lcom/adapty/utils/TimeInterval;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final cacheConfigManager:Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;

.field private final cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

.field private final executor:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/ui/internal/cache/CacheCleanupService$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/cache/CacheCleanupService$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->Companion:Lcom/adapty/ui/internal/cache/CacheCleanupService$Companion;

    const/4 v0, 0x1

    invoke-static {v0}, Lcom/adapty/utils/TimeIntervalKt;->getHours(I)Lcom/adapty/utils/TimeInterval;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->TEMP_FILE_VALIDITY_TIME:Lcom/adapty/utils/TimeInterval;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/ui/internal/cache/CacheFileManager;Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;)V
    .locals 1

    const-string v0, "cacheFileManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheConfigManager"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    iput-object p2, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheConfigManager:Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->executor:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public static synthetic a(Lcom/adapty/ui/internal/cache/CacheCleanupService;)V
    .locals 0

    invoke-static {p0}, Lcom/adapty/ui/internal/cache/CacheCleanupService;->clearAll$lambda$4(Lcom/adapty/ui/internal/cache/CacheCleanupService;)V

    return-void
.end method

.method public static final synthetic access$getTEMP_FILE_VALIDITY_TIME$cp()Lcom/adapty/utils/TimeInterval;
    .locals 1

    sget-object v0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->TEMP_FILE_VALIDITY_TIME:Lcom/adapty/utils/TimeInterval;

    return-object v0
.end method

.method public static synthetic b(Lcom/adapty/ui/internal/cache/CacheCleanupService;Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/cache/CacheCleanupService;->clearExpired$lambda$2(Lcom/adapty/ui/internal/cache/CacheCleanupService;Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V

    return-void
.end method

.method private static final clearAll$lambda$4(Lcom/adapty/ui/internal/cache/CacheCleanupService;)V
    .locals 6

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/cache/CacheFileManager;->getDir()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_2

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, v0, v2

    if-eqz v3, :cond_1

    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v4

    const/4 v5, 0x1

    if-ne v4, v5, :cond_1

    iget-object v4, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    const-string v5, "file"

    invoke-static {v3, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Lcom/adapty/ui/internal/cache/CacheFileManager;->isTemp(Ljava/io/File;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget-object v4, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    sget-object v5, Lcom/adapty/ui/internal/cache/CacheCleanupService;->TEMP_FILE_VALIDITY_TIME:Lcom/adapty/utils/TimeInterval;

    invoke-virtual {v4, v5, v3}, Lcom/adapty/ui/internal/cache/CacheFileManager;->isOlderThan(Lcom/adapty/utils/TimeInterval;Ljava/io/File;)Z

    move-result v4

    if-eqz v4, :cond_1

    :cond_0
    invoke-virtual {v3}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void

    :catchall_0
    move-exception p0

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/cache/CacheCleanupService$clearAll$1$2;

    invoke-direct {v1, p0}, Lcom/adapty/ui/internal/cache/CacheCleanupService$clearAll$1$2;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void
.end method

.method private static final clearExpired$lambda$2(Lcom/adapty/ui/internal/cache/CacheCleanupService;Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;)V
    .locals 7

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$currentCacheConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/cache/CacheFileManager;->getDir()Ljava/io/File;

    move-result-object v0

    iget-object v1, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    invoke-virtual {v1, v0}, Lcom/adapty/ui/internal/cache/CacheFileManager;->getSize(Ljava/io/File;)J

    move-result-wide v1

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;->getDiskStorageSizeLimit()J

    move-result-wide v3

    cmp-long v1, v1, v3

    if-gtz v1, :cond_0

    goto :goto_2

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_3

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_3

    aget-object v3, v0, v2

    if-eqz v3, :cond_2

    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v4

    iget-object v5, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    invoke-virtual {v5, v3}, Lcom/adapty/ui/internal/cache/CacheFileManager;->isTemp(Ljava/io/File;)Z

    move-result v5

    if-nez v5, :cond_1

    iget-object v5, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;->getDiskCacheValidityTime()Lcom/adapty/utils/TimeInterval;

    move-result-object v6

    invoke-virtual {v5, v6, v3}, Lcom/adapty/ui/internal/cache/CacheFileManager;->isOlderThan(Lcom/adapty/utils/TimeInterval;Ljava/io/File;)Z

    move-result v5

    goto :goto_1

    :cond_1
    iget-object v5, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheFileManager:Lcom/adapty/ui/internal/cache/CacheFileManager;

    sget-object v6, Lcom/adapty/ui/internal/cache/CacheCleanupService;->TEMP_FILE_VALIDITY_TIME:Lcom/adapty/utils/TimeInterval;

    invoke-virtual {v5, v6, v3}, Lcom/adapty/ui/internal/cache/CacheFileManager;->isOlderThan(Lcom/adapty/utils/TimeInterval;Ljava/io/File;)Z

    move-result v5

    :goto_1
    if-eqz v4, :cond_2

    if-eqz v5, :cond_2

    invoke-virtual {v3}, Ljava/io/File;->delete()Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    :goto_2
    return-void

    :catchall_0
    move-exception p0

    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/cache/CacheCleanupService$clearExpired$1$2;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/cache/CacheCleanupService$clearExpired$1$2;-><init>(Ljava/lang/Throwable;)V

    invoke-static {p1, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void
.end method


# virtual methods
.method public final clearAll()V
    .locals 3

    iget-object v0, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->executor:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lk5;

    const/16 v2, 0xd

    invoke-direct {v1, p0, v2}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final clearExpired()V
    .locals 5

    iget-object v0, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->cacheConfigManager:Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/cache/MediaCacheConfigManager;->getCurrentCacheConfig()Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$MediaCacheConfiguration;->getDiskStorageSizeLimit()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long v1, v1, v3

    if-lez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v1, p0, Lcom/adapty/ui/internal/cache/CacheCleanupService;->executor:Ljava/util/concurrent/ExecutorService;

    new-instance v2, Ll;

    const/16 v3, 0x15

    invoke-direct {v2, v3, p0, v0}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v1, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
