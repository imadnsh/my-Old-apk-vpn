.class final Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyFlowView$showFlow$1;->invoke$pushData(Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;)V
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

.field final synthetic $vm:Lcom/adapty/ui/internal/ui/FlowViewModel;

.field final synthetic this$0:Lcom/adapty/ui/AdaptyFlowView;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Lcom/adapty/ui/AdaptyFlowView;)V
    .locals 0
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
            "Lcom/adapty/ui/AdaptyFlowView;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$vm:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p3, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iput-object p4, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iput-object p5, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iput-object p6, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iput-object p7, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iput-object p8, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iput-object p9, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$products:Ljava/util/List;

    iput-object p10, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 12

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$vm:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 3
    sget-object v1, Lcom/adapty/ui/internal/ui/UserArgs;->Companion:Lcom/adapty/ui/internal/ui/UserArgs$Companion;

    .line 4
    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    .line 5
    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    .line 6
    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    .line 7
    iget-object v5, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    .line 8
    iget-object v6, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    .line 9
    iget-object v7, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    .line 10
    iget-object v8, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    .line 11
    iget-object v9, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->$products:Ljava/util/List;

    .line 12
    new-instance v10, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1$1;

    iget-object v11, p0, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    invoke-direct {v10, v3, v11}, Lcom/adapty/ui/AdaptyFlowView$showFlow$1$pushData$1$1;-><init>(Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowView;)V

    .line 13
    invoke-virtual/range {v1 .. v10}, Lcom/adapty/ui/internal/ui/UserArgs$Companion;->create$adapty_ui_release(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)Lcom/adapty/ui/internal/ui/UserArgs;

    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setNewData(Lcom/adapty/ui/internal/ui/UserArgs;)V

    return-void
.end method
