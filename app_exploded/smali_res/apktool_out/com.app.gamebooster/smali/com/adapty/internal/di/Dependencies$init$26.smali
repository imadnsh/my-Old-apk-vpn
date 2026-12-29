.class final Lcom/adapty/internal/di/Dependencies$init$26;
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
        "Lcom/adapty/internal/utils/MetaInfoRetriever;",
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
.field final synthetic $appContext:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$26;->$appContext:Landroid/content/Context;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/utils/MetaInfoRetriever;
    .locals 10

    .line 2
    new-instance v0, Lcom/adapty/internal/utils/MetaInfoRetriever;

    .line 3
    iget-object v1, p0, Lcom/adapty/internal/di/Dependencies$init$26;->$appContext:Landroid/content/Context;

    .line 4
    sget-object v2, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 5
    sget-object v3, LIF1;->a:LJF1;

    const-class v4, Lcom/adapty/internal/utils/CrossplatformMetaRetriever;

    invoke-virtual {v3, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    const/4 v5, 0x0

    .line 6
    invoke-virtual {v2, v5, v4, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/internal/utils/CrossplatformMetaRetriever;

    .line 7
    const-class v6, Lcom/adapty/internal/utils/AdaptyUiAccessor;

    .line 8
    invoke-virtual {v3, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    .line 9
    invoke-virtual {v2, v5, v6, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/internal/utils/AdaptyUiAccessor;

    .line 10
    const-class v7, Lcom/adapty/internal/utils/UserAgentRetriever;

    .line 11
    invoke-virtual {v3, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    .line 12
    invoke-virtual {v2, v5, v7, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/internal/utils/UserAgentRetriever;

    .line 13
    const-class v8, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 14
    invoke-virtual {v3, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    .line 15
    invoke-virtual {v2, v5, v8, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 16
    const-class v9, Lcom/adapty/internal/data/cache/PreferenceManager;

    .line 17
    invoke-virtual {v3, v9}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    .line 18
    invoke-virtual {v2, v5, v3, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/internal/data/cache/PreferenceManager;

    move-object v3, v6

    move-object v5, v8

    move-object v6, v2

    move-object v2, v4

    move-object v4, v7

    .line 19
    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/utils/MetaInfoRetriever;-><init>(Landroid/content/Context;Lcom/adapty/internal/utils/CrossplatformMetaRetriever;Lcom/adapty/internal/utils/AdaptyUiAccessor;Lcom/adapty/internal/utils/UserAgentRetriever;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/data/cache/PreferenceManager;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$26;->invoke()Lcom/adapty/internal/utils/MetaInfoRetriever;

    move-result-object v0

    return-object v0
.end method
