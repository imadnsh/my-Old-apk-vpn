.class final Lcom/adapty/internal/di/Dependencies$init$23;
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
        "Lcom/adapty/internal/data/cloud/MainRequestFactory;",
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

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$23;->$config:Lcom/adapty/models/AdaptyConfig;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/data/cloud/MainRequestFactory;
    .locals 10

    .line 2
    new-instance v0, Lcom/adapty/internal/data/cloud/MainRequestFactory;

    .line 3
    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 4
    sget-object v2, LIF1;->a:LJF1;

    const-class v3, Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    const/4 v4, 0x0

    .line 5
    invoke-virtual {v1, v4, v3, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 6
    const-class v5, Lcom/adapty/internal/data/cache/ResponseCacheKeyProvider;

    .line 7
    invoke-virtual {v2, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    .line 8
    invoke-virtual {v1, v4, v5, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/internal/data/cache/ResponseCacheKeyProvider;

    .line 9
    const-class v6, Lcom/adapty/internal/utils/MetaInfoRetriever;

    .line 10
    invoke-virtual {v2, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    .line 11
    invoke-virtual {v1, v4, v6, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/internal/utils/MetaInfoRetriever;

    .line 12
    const-class v7, Lcom/adapty/internal/utils/PayloadProvider;

    .line 13
    invoke-virtual {v2, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    .line 14
    invoke-virtual {v1, v4, v7, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/internal/utils/PayloadProvider;

    .line 15
    const-class v8, Lcom/adapty/internal/data/cloud/NetConfigManager;

    .line 16
    invoke-virtual {v2, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    .line 17
    invoke-virtual {v1, v4, v8, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/internal/data/cloud/NetConfigManager;

    .line 18
    const-class v9, LTi0;

    .line 19
    invoke-virtual {v2, v9}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    .line 20
    const-string v9, "base"

    invoke-virtual {v1, v9, v2, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LTi0;

    move-object v4, v7

    .line 21
    iget-object v7, p0, Lcom/adapty/internal/di/Dependencies$init$23;->$config:Lcom/adapty/models/AdaptyConfig;

    move-object v2, v6

    move-object v6, v1

    move-object v1, v3

    move-object v3, v2

    move-object v2, v5

    move-object v5, v8

    .line 22
    invoke-direct/range {v0 .. v7}, Lcom/adapty/internal/data/cloud/MainRequestFactory;-><init>(Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cache/ResponseCacheKeyProvider;Lcom/adapty/internal/utils/MetaInfoRetriever;Lcom/adapty/internal/utils/PayloadProvider;Lcom/adapty/internal/data/cloud/NetConfigManager;LTi0;Lcom/adapty/models/AdaptyConfig;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$23;->invoke()Lcom/adapty/internal/data/cloud/MainRequestFactory;

    move-result-object v0

    return-object v0
.end method
