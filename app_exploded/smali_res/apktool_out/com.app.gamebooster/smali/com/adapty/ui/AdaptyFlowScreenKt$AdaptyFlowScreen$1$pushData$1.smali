.class final Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$pushData$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1;->invoke$pushData(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Ljava/util/List;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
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

.field final synthetic $eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$pushData$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iput-object p2, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$pushData$1;->$context:Landroid/content/Context;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onLoadingProductsFailure(Lcom/adapty/errors/AdaptyError;)Z
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$pushData$1;->$eventListener:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowScreenKt$AdaptyFlowScreen$1$pushData$1;->$context:Landroid/content/Context;

    invoke-interface {v0, p1, v1}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onLoadingProductsFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z

    move-result p1

    return p1
.end method
