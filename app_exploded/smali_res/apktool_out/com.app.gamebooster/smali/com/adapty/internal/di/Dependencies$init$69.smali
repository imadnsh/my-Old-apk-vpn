.class final Lcom/adapty/internal/di/Dependencies$init$69;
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
        "Lcom/adapty/internal/AdaptyInternal;",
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

    iput-object p1, p0, Lcom/adapty/internal/di/Dependencies$init$69;->$config:Lcom/adapty/models/AdaptyConfig;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/internal/AdaptyInternal;
    .locals 17

    move-object/from16 v0, p0

    .line 2
    new-instance v1, Lcom/adapty/internal/AdaptyInternal;

    .line 3
    sget-object v2, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 4
    sget-object v3, LIF1;->a:LJF1;

    const-class v4, Lcom/adapty/internal/domain/AuthInteractor;

    invoke-virtual {v3, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    const/4 v5, 0x0

    .line 5
    invoke-virtual {v2, v5, v4, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/internal/domain/AuthInteractor;

    .line 6
    const-class v6, Lcom/adapty/internal/domain/ProfileInteractor;

    .line 7
    invoke-virtual {v3, v6}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v6

    .line 8
    invoke-virtual {v2, v5, v6, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/internal/domain/ProfileInteractor;

    .line 9
    const-class v7, Lcom/adapty/internal/domain/PurchasesInteractor;

    .line 10
    invoke-virtual {v3, v7}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v7

    .line 11
    invoke-virtual {v2, v5, v7, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/internal/domain/PurchasesInteractor;

    .line 12
    const-class v8, Lcom/adapty/internal/domain/PaywallInteractor;

    .line 13
    invoke-virtual {v3, v8}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v8

    .line 14
    invoke-virtual {v2, v5, v8, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/internal/domain/PaywallInteractor;

    .line 15
    const-class v9, Lcom/adapty/internal/domain/OnboardingInteractor;

    .line 16
    invoke-virtual {v3, v9}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v9

    .line 17
    invoke-virtual {v2, v5, v9, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lcom/adapty/internal/domain/OnboardingInteractor;

    .line 18
    const-class v10, Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    .line 19
    invoke-virtual {v3, v10}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v10

    .line 20
    invoke-virtual {v2, v5, v10, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/adapty/internal/domain/UserAcquisitionInteractor;

    .line 21
    const-class v11, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    .line 22
    invoke-virtual {v3, v11}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v11

    .line 23
    const-string v12, "base"

    invoke-virtual {v2, v12, v11, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    .line 24
    const-class v12, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;

    .line 25
    invoke-virtual {v3, v12}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v12

    .line 26
    invoke-virtual {v2, v5, v12, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;

    .line 27
    const-class v13, Lcom/adapty/internal/utils/LifecycleManager;

    .line 28
    invoke-virtual {v3, v13}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v13

    .line 29
    invoke-virtual {v2, v5, v13, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Lcom/adapty/internal/utils/LifecycleManager;

    .line 30
    const-class v14, Lcom/adapty/internal/utils/AdaptyUiAccessor;

    .line 31
    invoke-virtual {v3, v14}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v14

    .line 32
    invoke-virtual {v2, v5, v14, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lcom/adapty/internal/utils/AdaptyUiAccessor;

    .line 33
    const-class v15, Lcom/adapty/internal/domain/FlowInteractor;

    .line 34
    invoke-virtual {v3, v15}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    .line 35
    invoke-virtual {v2, v5, v3, v5}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/internal/domain/FlowInteractor;

    .line 36
    iget-object v3, v0, Lcom/adapty/internal/di/Dependencies$init$69;->$config:Lcom/adapty/models/AdaptyConfig;

    invoke-virtual {v3}, Lcom/adapty/models/AdaptyConfig;->getObserverMode$adapty_release()Z

    move-result v3

    .line 37
    iget-object v5, v0, Lcom/adapty/internal/di/Dependencies$init$69;->$config:Lcom/adapty/models/AdaptyConfig;

    invoke-virtual {v5}, Lcom/adapty/models/AdaptyConfig;->getIpAddressCollectionDisabled$adapty_release()Z

    move-result v5

    move-object/from16 v16, v12

    move-object v12, v2

    move-object v2, v4

    move-object v4, v7

    move-object v7, v10

    move-object v10, v13

    move v13, v3

    move-object v3, v6

    move-object v6, v9

    move-object/from16 v9, v16

    move-object/from16 v16, v14

    move v14, v5

    move-object v5, v8

    move-object v8, v11

    move-object/from16 v11, v16

    .line 38
    invoke-direct/range {v1 .. v14}, Lcom/adapty/internal/AdaptyInternal;-><init>(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/ProfileInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/domain/PaywallInteractor;Lcom/adapty/internal/domain/OnboardingInteractor;Lcom/adapty/internal/domain/UserAcquisitionInteractor;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/utils/LifecycleAwareRequestRunner;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/AdaptyUiAccessor;Lcom/adapty/internal/domain/FlowInteractor;ZZ)V

    return-object v1
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/internal/di/Dependencies$init$69;->invoke()Lcom/adapty/internal/AdaptyInternal;

    move-result-object v0

    return-object v0
.end method
