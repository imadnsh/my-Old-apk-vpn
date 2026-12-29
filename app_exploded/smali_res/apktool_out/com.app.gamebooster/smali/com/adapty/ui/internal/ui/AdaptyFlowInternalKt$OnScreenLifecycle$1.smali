.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->OnScreenLifecycle(Ljava/lang/Object;Lte0;Lte0;LXB;I)V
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

.field final synthetic $hasAppeared:LV31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LV31;"
        }
    .end annotation
.end field

.field final synthetic $lifecycleOwner:LXN0;

.field final synthetic $onEnter:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field final synthetic $onExit:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(LXN0;LV31;Lte0;Landroid/content/Context;Lte0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LXN0;",
            "LV31;",
            "Lte0;",
            "Landroid/content/Context;",
            "Lte0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$lifecycleOwner:LXN0;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$hasAppeared:LV31;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$onEnter:Lte0;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$context:Landroid/content/Context;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$onExit:Lte0;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(LPU;)LOU;
    .locals 4

    const-string v0, "$this$DisposableEffect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance p1, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$observer$1;

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$hasAppeared:LV31;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$onEnter:Lte0;

    invoke-direct {p1, v0, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$observer$1;-><init>(LV31;Lte0;)V

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$lifecycleOwner:LXN0;

    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    invoke-virtual {v0, p1}, LHN0;->a(LWN0;)V

    .line 4
    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$context:Landroid/content/Context;

    iget-object v1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$onExit:Lte0;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->$lifecycleOwner:LXN0;

    .line 5
    new-instance v3, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;

    invoke-direct {v3, v0, v1, v2, p1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1$invoke$$inlined$onDispose$1;-><init>(Landroid/content/Context;Lte0;LXN0;LPN0;)V

    return-object v3
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPU;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$OnScreenLifecycle$1;->invoke(LPU;)LOU;

    move-result-object p1

    return-object p1
.end method
