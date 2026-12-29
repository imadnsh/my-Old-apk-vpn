.class final Lcom/adapty/internal/di/Dependencies$init$7;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/di/Dependencies;->init$adapty_release(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lte0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $config:Lcom/adapty/models/AdaptyConfig;


# direct methods
.method public constructor <init>(Lcom/adapty/models/AdaptyConfig;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$7;->$config:Lcom/adapty/models/AdaptyConfig;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 10

    .line 2
    new-instance v0, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 3
    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 4
    sget-object v2, LIF1;->a:LJF1;

    const-class v3, Lcom/adapty/internal/data/cache/PreferenceManager;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    const/4 v4, 0x0

    .line 5
    invoke-virtual {v1, v4, v3, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/data/cache/PreferenceManager;

    .line 6
    const-class v5, Lcom/adapty/internal/utils/FallbackPaywallRetriever;

    .line 7
    invoke-virtual {v2, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    .line 8
    invoke-virtual {v1, v4, v5, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/internal/utils/FallbackPaywallRetriever;

    .line 9
    const-class v6, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v2, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    .line 10
    const-string v8, "cross_placement_info"

    invoke-virtual {v1, v8, v7, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 11
    const-string v8, "product_pal_mapping"

    .line 12
    invoke-virtual {v2, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    .line 13
    invoke-virtual {v1, v8, v9, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 14
    const-string v9, "validate_data"

    .line 15
    invoke-virtual {v2, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    .line 16
    invoke-virtual {v1, v9, v2, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 17
    iget-object v2, p0, Lcom/adapty/internal/di/Dependencies$init$7;->$config:Lcom/adapty/models/AdaptyConfig;

    invoke-virtual {v2}, Lcom/adapty/models/AdaptyConfig;->getServerCluster$adapty_release()Lcom/adapty/models/AdaptyConfig$ServerCluster;

    move-result-object v6

    move-object v2, v5

    move-object v4, v8

    move-object v5, v1

    move-object v1, v3

    move-object v3, v7

    .line 18
    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/data/cache/CacheRepository;-><init>(Lcom/adapty/internal/data/cache/PreferenceManager;Lcom/adapty/internal/utils/FallbackPaywallRetriever;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Ljava/util/concurrent/locks/ReentrantReadWriteLock;Lcom/adapty/models/AdaptyConfig$ServerCluster;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$7;->invoke()Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object v0

    return-object v0
.end method
