.class final Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyFlowScreenKt;->AdaptyFlowScreen(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;LXB;II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LEI0;",
        "Lkotlin/jvm/functions/Function1;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $context:Landroid/content/Context;

.field final synthetic $customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

.field final synthetic $eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

.field final synthetic $flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

.field final synthetic $insets:Lcom/adapty/ui/AdaptyFlowInsets;

.field final synthetic $observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

.field final synthetic $products:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

.field final synthetic $timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

.field final synthetic $viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

.field final synthetic $vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
            "Landroid/content/Context;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    iput-object p4, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$context:Landroid/content/Context;

    iput-object p5, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iput-object p6, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iput-object p7, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iput-object p8, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iput-object p9, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iput-object p10, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iput-object p11, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$products:Ljava/util/List;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$pushData(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Landroid/content/Context;)V
    .locals 0

    invoke-static/range {p0 .. p9}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->invoke$pushData(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Landroid/content/Context;)V

    return-void
.end method

.method private static final invoke$pushData(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Landroid/content/Context;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    sget-object v0, Lcom/adapty/ui/internal/ui/UserArgs;->Companion:Lcom/adapty/ui/internal/ui/UserArgs$Companion;

    new-instance v9, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$pushData$1;

    move-object/from16 v1, p9

    invoke-direct {v9, p2, v1}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$pushData$1;-><init>(Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Landroid/content/Context;)V

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    invoke-virtual/range {v0 .. v9}, Lcom/adapty/ui/internal/ui/UserArgs$Companion;->create$adapty_ui_release(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)Lcom/adapty/ui/internal/ui/UserArgs;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setNewData(Lcom/adapty/ui/internal/ui/UserArgs;)V

    return-void
.end method


# virtual methods
.method public final invoke(LPU;)LOU;
    .locals 14

    const-class v1, Lcom/adapty/ui/internal/script/StateHandler;

    const-string v0, "$this$DisposableEffect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    .line 2
    :try_start_0
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 3
    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    .line 4
    invoke-virtual {v0, p1, v2, p1}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/script/StateHandler;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 5
    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_1

    .line 6
    :cond_0
    instance-of v0, v2, Ljava/lang/NullPointerException;

    if-eqz v0, :cond_6

    .line 7
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v2, Lcom/adapty/ui/internal/utils/UtilsKt$withAdaptyUIActivated$2$1;->INSTANCE:Lcom/adapty/ui/internal/utils/UtilsKt$withAdaptyUIActivated$2$1;

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    .line 8
    invoke-static {}, Lcom/adapty/ui/internal/utils/UtilsKt;->access$ensureAdaptyUIInitialized()V

    .line 9
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    .line 10
    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    .line 11
    invoke-virtual {v0, p1, v1, p1}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/script/StateHandler;

    .line 12
    :goto_1
    check-cast v0, Lcom/adapty/ui/internal/script/StateHandler;

    .line 13
    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getDataState()LV31;

    move-result-object v1

    invoke-interface {v1}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/UserArgs;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getViewConfig$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v1

    goto :goto_2

    :cond_1
    move-object v1, p1

    .line 14
    :goto_2
    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getConfigChangeHandoffPending()Z

    move-result v2

    .line 15
    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    const/4 v4, 0x0

    invoke-virtual {v3, v4}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setConfigChangeHandoffPending(Z)V

    .line 16
    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    if-ne v1, v3, :cond_2

    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getState()Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v3

    if-eqz v3, :cond_2

    .line 17
    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object v5, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v6, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v7, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object v8, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iget-object v9, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iget-object v10, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iget-object v11, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iget-object v12, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$products:Ljava/util/List;

    iget-object v13, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$context:Landroid/content/Context;

    invoke-static/range {v4 .. v13}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->invoke$pushData(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Landroid/content/Context;)V

    goto/16 :goto_4

    :cond_2
    if-eqz v2, :cond_3

    if-eqz v1, :cond_3

    .line 18
    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getId$adapty_ui_release()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getState()Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 19
    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-static {v0, v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->adoptFlowStateForConfigChange(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;)V

    .line 20
    :cond_3
    invoke-interface {v0}, Lcom/adapty/ui/internal/script/StateHandler;->getStateOwner()Ljava/lang/Object;

    move-result-object v1

    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    if-eq v1, v2, :cond_4

    .line 21
    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getDataState()LV31;

    move-result-object v1

    invoke-interface {v1, p1}, LV31;->setValue(Ljava/lang/Object;)V

    .line 22
    :cond_4
    sget-object v2, Lcom/adapty/ui/internal/script/SDKGlobals;->INSTANCE:Lcom/adapty/ui/internal/script/SDKGlobals;

    iget-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$vmArgs:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getMetaInfoRetriever()Lcom/adapty/internal/utils/MetaInfoRetriever;

    move-result-object v3

    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$context:Landroid/content/Context;

    iget-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v5

    iget-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocale$adapty_ui_release()Ljava/util/Locale;

    move-result-object v6

    iget-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocalizationId$adapty_ui_release()Ljava/lang/String;

    move-result-object v7

    iget-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isRtl$adapty_ui_release()Z

    move-result v8

    invoke-virtual/range {v2 .. v8}, Lcom/adapty/ui/internal/script/SDKGlobals;->buildSDKEnvJson(Lcom/adapty/internal/utils/MetaInfoRetriever;Landroid/content/Context;Lcom/adapty/ui/internal/utils/FlowMode;Ljava/util/Locale;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object p1

    .line 23
    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v1

    .line 24
    instance-of v3, v1, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    if-eqz v3, :cond_5

    .line 25
    check-cast v1, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/utils/FlowMode$Live;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v1

    invoke-virtual {v2, v1}, Lcom/adapty/ui/internal/script/SDKGlobals;->buildStaticSDKProductsJson(Lcom/adapty/models/AdaptyFlow;)Ljava/lang/String;

    move-result-object v1

    goto :goto_3

    .line 26
    :cond_5
    sget-object v1, Lt00;->a:Lt00;

    invoke-virtual {v2, v1}, Lcom/adapty/ui/internal/script/SDKGlobals;->buildSDKProductsJson(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    .line 27
    :goto_3
    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    new-instance v2, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;

    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object v5, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v6, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object v7, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iget-object v8, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iget-object v9, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iget-object v10, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iget-object v11, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$products:Ljava/util/List;

    iget-object v12, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$context:Landroid/content/Context;

    invoke-direct/range {v2 .. v12}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Landroid/content/Context;)V

    invoke-static {v0, v4, p1, v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->initializeFlowStateAsync(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;Lte0;)V

    .line 28
    :goto_4
    iget-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$context:Landroid/content/Context;

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 29
    new-instance v1, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$invoke$$inlined$onDispose$1;

    invoke-direct {v1, p1, v0}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$invoke$$inlined$onDispose$1;-><init>(Landroid/content/Context;Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    return-object v1

    .line 30
    :cond_6
    throw v2
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPU;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->invoke(LPU;)LOU;

    move-result-object p1

    return-object p1
.end method
