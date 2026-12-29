.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11;->invoke(LXB;I)V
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

.field final synthetic $viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;Landroid/content/Context;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;->$context:Landroid/content/Context;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(LPU;)LOU;
    .locals 2

    const-string v0, "$this$DisposableEffect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    new-instance v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$1;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;->$context:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$1;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setActivityProvider(Lte0;)V

    .line 3
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    .line 4
    new-instance v0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$invoke$$inlined$onDispose$1;

    invoke-direct {v0, p1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$invoke$$inlined$onDispose$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPU;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;->invoke(LPU;)LOU;

    move-result-object p1

    return-object p1
.end method
