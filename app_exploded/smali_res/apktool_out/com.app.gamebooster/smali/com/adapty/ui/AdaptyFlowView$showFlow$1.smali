.class final Lcom/adapty/ui/AdaptyFlowView$showFlow$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyFlowView;->showFlow(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V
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
        "\u0000\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "LTi2;",
        "invoke",
        "()V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $args:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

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

.field final synthetic this$0:Lcom/adapty/ui/AdaptyFlowView;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyFlowView;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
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

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p3, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$args:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    iput-object p4, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iput-object p5, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iput-object p6, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iput-object p7, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iput-object p8, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iput-object p9, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iput-object p10, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$products:Ljava/util/List;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method

.method public static final synthetic access$invoke$pushData(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V
    .locals 0

    invoke-static/range {p0 .. p9}, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->invoke$pushData(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V

    return-void
.end method

.method private static final invoke$pushData(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyFlowView;",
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
            ">;)V"
        }
    .end annotation

    new-instance v0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;

    move-object v10, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Lcom/adapty/ui/AdaptyFlowView;)V

    invoke-static {p0, v0}, Lcom/adapty/ui/AdaptyFlowView;->access$runOnceWhenAttached(Lcom/adapty/ui/AdaptyFlowView;Lte0;)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 14

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    invoke-static {v0}, Lcom/adapty/ui/AdaptyFlowView;->access$getViewModel(Lcom/adapty/ui/AdaptyFlowView;)Lcom/adapty/ui/internal/ui/FlowViewModel;

    move-result-object v2

    if-nez v2, :cond_0

    return-void

    .line 3
    :cond_0
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getDataState()LV31;

    move-result-object v0

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/ui/UserArgs;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/UserArgs;->getViewConfig$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v1

    .line 4
    :goto_0
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getConfigChangeHandoffPending()Z

    move-result v3

    const/4 v4, 0x0

    .line 5
    invoke-virtual {v2, v4}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setConfigChangeHandoffPending(Z)V

    .line 6
    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    if-ne v0, v4, :cond_2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getState()Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v4

    if-eqz v4, :cond_2

    .line 7
    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v5, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object v6, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iget-object v7, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iget-object v8, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iget-object v9, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iget-object v10, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$products:Ljava/util/List;

    invoke-static/range {v1 .. v10}, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->invoke$pushData(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V

    return-void

    :cond_2
    if-eqz v3, :cond_3

    if-eqz v0, :cond_3

    .line 8
    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getId$adapty_ui_release()Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getState()Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v3

    if-eqz v3, :cond_3

    .line 9
    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    invoke-static {v3}, Lcom/adapty/ui/AdaptyFlowView;->access$getStateHandler(Lcom/adapty/ui/AdaptyFlowView;)Lcom/adapty/ui/internal/script/StateHandler;

    move-result-object v3

    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-static {v3, v0, v4}, Lcom/adapty/ui/internal/utils/UtilsKt;->adoptFlowStateForConfigChange(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;)V

    .line 10
    :cond_3
    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    invoke-static {v0}, Lcom/adapty/ui/AdaptyFlowView;->access$getStateHandler(Lcom/adapty/ui/AdaptyFlowView;)Lcom/adapty/ui/internal/script/StateHandler;

    move-result-object v0

    invoke-interface {v0}, Lcom/adapty/ui/internal/script/StateHandler;->getStateOwner()Ljava/lang/Object;

    move-result-object v0

    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    if-eq v0, v3, :cond_4

    .line 11
    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getDataState()LV31;

    move-result-object v0

    invoke-interface {v0, v1}, LV31;->setValue(Ljava/lang/Object;)V

    .line 12
    :cond_4
    sget-object v3, Lcom/adapty/ui/internal/script/SDKGlobals;->INSTANCE:Lcom/adapty/ui/internal/script/SDKGlobals;

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$args:Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getMetaInfoRetriever()Lcom/adapty/internal/utils/MetaInfoRetriever;

    move-result-object v4

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v5

    const-string v0, "context"

    invoke-static {v5, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v6

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocale$adapty_ui_release()Ljava/util/Locale;

    move-result-object v7

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getLocalizationId$adapty_ui_release()Ljava/lang/String;

    move-result-object v8

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isRtl$adapty_ui_release()Z

    move-result v9

    invoke-virtual/range {v3 .. v9}, Lcom/adapty/ui/internal/script/SDKGlobals;->buildSDKEnvJson(Lcom/adapty/internal/utils/MetaInfoRetriever;Landroid/content/Context;Lcom/adapty/ui/internal/utils/FlowMode;Ljava/util/Locale;Ljava/lang/String;Z)Ljava/lang/String;

    move-result-object v0

    .line 13
    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v1

    .line 14
    instance-of v4, v1, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    if-eqz v4, :cond_5

    .line 15
    check-cast v1, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/utils/FlowMode$Live;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v1

    invoke-virtual {v3, v1}, Lcom/adapty/ui/internal/script/SDKGlobals;->buildStaticSDKProductsJson(Lcom/adapty/models/AdaptyFlow;)Ljava/lang/String;

    move-result-object v1

    :goto_1
    move-object v12, v1

    goto :goto_2

    .line 16
    :cond_5
    sget-object v1, Lt00;->a:Lt00;

    invoke-virtual {v3, v1}, Lcom/adapty/ui/internal/script/SDKGlobals;->buildSDKProductsJson(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    .line 17
    :goto_2
    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    invoke-static {v1}, Lcom/adapty/ui/AdaptyFlowView;->access$getStateHandler(Lcom/adapty/ui/AdaptyFlowView;)Lcom/adapty/ui/internal/script/StateHandler;

    move-result-object v13

    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    new-instance v1, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$1;

    move-object v3, v2

    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    iget-object v5, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v6, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object v7, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iget-object v8, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iget-object v9, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iget-object v10, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iget-object v11, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->$products:Ljava/util/List;

    invoke-direct/range {v1 .. v11}, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$1;-><init>(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V

    invoke-static {v13, v4, v0, v12, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->initializeFlowStateAsync(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;Lte0;)V

    return-void
.end method
