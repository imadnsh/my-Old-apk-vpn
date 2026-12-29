.class final Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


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
        "Lkotlin/jvm/functions/Function2;"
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
.field final synthetic $$changed:I

.field final synthetic $$default:I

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


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lcom/adapty/ui/AdaptyFlowInsets;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            "Lcom/adapty/ui/listeners/AdaptyUiTagResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;",
            "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
            "II)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$products:Ljava/util/List;

    iput-object p3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iput-object p4, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iput-object p5, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iput-object p6, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iput-object p7, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iput-object p8, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iput p9, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$$changed:I

    iput p10, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$$default:I

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LXB;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->invoke(LXB;I)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public final invoke(LXB;I)V
    .locals 11

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$flowConfiguration:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$products:Ljava/util/List;

    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v3, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$insets:Lcom/adapty/ui/AdaptyFlowInsets;

    iget-object v4, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$customAssets:Lcom/adapty/ui/AdaptyCustomAssets;

    iget-object v5, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$tagResolver:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    iget-object v6, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$timerResolver:Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    iget-object v7, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$observerModeHandler:Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    iget p2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$$changed:I

    or-int/lit8 p2, p2, 0x1

    invoke-static {p2}, LCg2;->r0(I)I

    move-result v9

    iget v10, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$vmArgs$2;->$$default:I

    move-object v8, p1

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/AdaptyFlowScreenKt;->AdaptyFlowScreen(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;LXB;II)V

    return-void
.end method
