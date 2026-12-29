.class final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;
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
.field final synthetic $backDispatcher:LUd1;

.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $navigatorConfigs:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

.field final synthetic $viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;


# direct methods
.method public constructor <init>(LUd1;Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LUd1;",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;",
            ">;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$backDispatcher:LUd1;

    iput-object p2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iput-object p3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$navigatorConfigs:Ljava/util/Map;

    iput-object p5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(LPU;)LOU;
    .locals 7

    const-string v0, "$this$DisposableEffect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;

    iget-object v2, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$viewModel:Lcom/adapty/ui/internal/ui/FlowViewModel;

    iget-object v3, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$backDispatcher:LUd1;

    iget-object v4, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v5, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$navigatorConfigs:Ljava/util/Map;

    iget-object v6, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$dispatch:Lkotlin/jvm/functions/Function1;

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;LUd1;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/Map;Lkotlin/jvm/functions/Function1;)V

    .line 3
    iget-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->$backDispatcher:LUd1;

    if-eqz p1, :cond_0

    .line 4
    invoke-virtual {p1, v1}, LUd1;->b(LMd1;)LTd1;

    .line 5
    :cond_0
    new-instance p1, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$invoke$$inlined$onDispose$1;

    invoke-direct {p1, v1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$invoke$$inlined$onDispose$1;-><init>(Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2$callback$1;)V

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LPU;

    invoke-virtual {p0, p1}, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$AdaptyFlowInternal$1$1$1$11$2;->invoke(LPU;)LOU;

    move-result-object p1

    return-object p1
.end method
