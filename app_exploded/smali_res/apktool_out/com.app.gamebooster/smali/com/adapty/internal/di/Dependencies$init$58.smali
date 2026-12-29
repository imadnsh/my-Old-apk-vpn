.class final Lcom/adapty/internal/di/Dependencies$init$58;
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
        "Lcom/adapty/internal/domain/BasePlacementFetcher;",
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


# static fields
.field public static final INSTANCE:Lcom/adapty/internal/di/Dependencies$init$58;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/adapty/internal/di/Dependencies$init$58;

    invoke-direct {v0}, Lcom/adapty/internal/di/Dependencies$init$58;-><init>()V

    sput-object v0, Lcom/adapty/internal/di/Dependencies$init$58;->INSTANCE:Lcom/adapty/internal/di/Dependencies$init$58;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    const/4 v0, 0x0

    invoke-direct {p0, v0}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/domain/BasePlacementFetcher;
    .locals 12

    .line 2
    new-instance v0, Lcom/adapty/internal/domain/BasePlacementFetcher;

    .line 3
    sget-object v1, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 4
    sget-object v2, LIF1;->a:LJF1;

    const-class v3, Lcom/adapty/internal/domain/AuthInteractor;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    const/4 v4, 0x0

    .line 5
    invoke-virtual {v1, v4, v3, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/domain/AuthInteractor;

    .line 6
    const-class v5, Lcom/adapty/internal/domain/PurchasesInteractor;

    .line 7
    invoke-virtual {v2, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    .line 8
    invoke-virtual {v1, v4, v5, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/internal/domain/PurchasesInteractor;

    .line 9
    const-class v6, Lcom/adapty/internal/data/cloud/CloudRepository;

    .line 10
    invoke-virtual {v2, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    .line 11
    invoke-virtual {v1, v4, v6, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/internal/data/cloud/CloudRepository;

    .line 12
    const-class v7, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 13
    invoke-virtual {v2, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    .line 14
    invoke-virtual {v1, v4, v7, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/internal/data/cache/CacheRepository;

    .line 15
    const-class v8, Lcom/adapty/internal/utils/LifecycleManager;

    .line 16
    invoke-virtual {v2, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    .line 17
    invoke-virtual {v1, v4, v8, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/internal/utils/LifecycleManager;

    .line 18
    const-class v9, Lcom/adapty/internal/utils/VariationPicker;

    .line 19
    invoke-virtual {v2, v9}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    .line 20
    invoke-virtual {v1, v4, v9, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/adapty/internal/utils/VariationPicker;

    .line 21
    const-class v10, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    .line 22
    invoke-virtual {v2, v10}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    .line 23
    const-string v11, "base"

    invoke-virtual {v1, v11, v10, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    .line 24
    const-class v11, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    .line 25
    invoke-virtual {v2, v11}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    .line 26
    const-string v11, "cross_placement_info"

    invoke-virtual {v1, v11, v2, v4}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    move-object v2, v5

    move-object v4, v7

    move-object v5, v8

    move-object v7, v10

    move-object v8, v1

    move-object v1, v3

    move-object v3, v6

    move-object v6, v9

    .line 27
    invoke-direct/range {v0 .. v8}, Lcom/adapty/internal/domain/BasePlacementFetcher;-><init>(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/VariationPicker;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Ljava/util/concurrent/locks/ReentrantReadWriteLock;)V

    return-object v0
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$58;->invoke()Lcom/adapty/internal/domain/BasePlacementFetcher;

    move-result-object v0

    return-object v0
.end method
