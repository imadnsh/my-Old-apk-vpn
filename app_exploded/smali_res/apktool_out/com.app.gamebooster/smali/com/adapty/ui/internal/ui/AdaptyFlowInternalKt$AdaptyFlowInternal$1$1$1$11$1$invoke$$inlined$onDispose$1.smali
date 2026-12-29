.class public final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$invoke$$inlined$onDispose$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOU;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1;->invoke(LPU;)LOU;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u00a8\u0006\u0005"
    }
    d2 = {
        "com/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$invoke$$inlined$onDispose$1",
        "LOU;",
        "LTi2;",
        "dispose",
        "()V",
        "runtime_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $viewModel$inlined:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$invoke$$inlined$onDispose$1;->$viewModel$inlined:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public dispose()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$invoke$$inlined$onDispose$1;->$viewModel$inlined:Lcom/adapty/ui/internal/ui/FlowViewModel;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setActivityProvider(Lte0;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$1$invoke$$inlined$onDispose$1;->$viewModel$inlined:Lcom/adapty/ui/internal/ui/FlowViewModel;

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/ui/FlowViewModel;->setContextAwareListener(Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;)V

    return-void
.end method
