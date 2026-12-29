.class final Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->invoke(LPU;)LOU;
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


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Landroid/content/Context;)V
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
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iput-object p4, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iput-object p5, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iput-object p6, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iput-object p7, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iput-object p8, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iput-object p9, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$products:Ljava/util/List;

    iput-object p10, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$context:Landroid/content/Context;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->invoke()V

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method

.method public final invoke()V
    .locals 10

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iget-object v5, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iget-object v6, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iget-object v7, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iget-object v8, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$products:Ljava/util/List;

    iget-object v9, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$1;->$context:Landroid/content/Context;

    invoke-static/range {v0 .. v9}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->access$invoke$pushData(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Landroid/content/Context;)V

    return-void
.end method
