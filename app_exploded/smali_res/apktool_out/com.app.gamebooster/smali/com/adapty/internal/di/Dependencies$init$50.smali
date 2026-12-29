.class final Lcom/adapty/internal/di/Dependencies$init$50;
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
        "Lcom/adapty/internal/data/cloud/StoreManager;",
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

.field final synthetic $config:Lcom/adapty/models/AdaptyConfig;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/adapty/models/AdaptyConfig;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$50;->$appContext:Landroid/content/Context;

    iput-object p2, p0, Lcom/adapty/internal/di/Dependencies$init$50;->$config:Lcom/adapty/models/AdaptyConfig;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/data/cloud/StoreManager;
    .locals 8

    .line 2
    new-instance v0, Lcom/adapty/internal/data/cloud/StoreManager;

    .line 3
    iget-object v1, p0, Lcom/adapty/internal/di/Dependencies$init$50;->$appContext:Landroid/content/Context;

    .line 4
    sget-object v2, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 5
    sget-object v3, LIF1;->a:LJF1;

    const-class v4, Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v3, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    const/4 v5, 0x0

    .line 6
    invoke-virtual {v2, v5, v4, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 7
    const-class v6, Lcom/adapty/internal/utils/ReplacementModeMapper;

    .line 8
    invoke-virtual {v3, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    .line 9
    invoke-virtual {v2, v5, v6, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/internal/utils/ReplacementModeMapper;

    .line 10
    const-class v7, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    .line 11
    invoke-virtual {v3, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    .line 12
    const-string v7, "base"

    invoke-virtual {v2, v7, v3, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    .line 13
    iget-object v3, p0, Lcom/adapty/internal/di/Dependencies$init$50;->$config:Lcom/adapty/models/AdaptyConfig;

    invoke-virtual {v3}, Lcom/adapty/models/AdaptyConfig;->getEnablePendingPrepaidPlans$adapty_release()Z

    move-result v5

    move-object v3, v4

    move-object v4, v2

    move-object v2, v3

    move-object v3, v6

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/data/cloud/StoreManager;-><init>(Landroid/content/Context;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/ReplacementModeMapper;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Z)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$50;->invoke()Lcom/adapty/internal/data/cloud/StoreManager;

    move-result-object v0

    return-object v0
.end method
