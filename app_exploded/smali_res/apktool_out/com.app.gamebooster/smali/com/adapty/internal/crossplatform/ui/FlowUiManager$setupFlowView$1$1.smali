.class final Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/utils/ResultCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->setupFlowView(Lcom/adapty/ui/AdaptyFlowView;Luo2;Ljava/lang/Object;Ljava/lang/String;LHe0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/adapty/utils/ResultCallback;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u00032\u000c\u0010\u0002\u001a\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "Lcom/adapty/utils/AdaptyResult;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "viewConfigResult",
        "LTi2;",
        "onResult",
        "(Lcom/adapty/utils/AdaptyResult;)V",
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
.field final synthetic $createFlowViewArgs:Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

.field final synthetic $flow:Lcom/adapty/models/AdaptyFlow;

.field final synthetic $flowView:Lcom/adapty/ui/AdaptyFlowView;

.field final synthetic $id:Ljava/lang/String;

.field final synthetic $platformViewOnEvent:LHe0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LHe0;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Lcom/adapty/models/AdaptyFlow;Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Ljava/lang/String;LHe0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;",
            "Lcom/adapty/models/AdaptyFlow;",
            "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
            "Lcom/adapty/ui/AdaptyFlowView;",
            "Ljava/lang/String;",
            "LHe0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$createFlowViewArgs:Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$flow:Lcom/adapty/models/AdaptyFlow;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iput-object p4, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$flowView:Lcom/adapty/ui/AdaptyFlowView;

    iput-object p5, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$id:Ljava/lang/String;

    iput-object p6, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$platformViewOnEvent:LHe0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onResult(Lcom/adapty/utils/AdaptyResult;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/AdaptyResult<",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            ">;)V"
        }
    .end annotation

    const-string v0, "viewConfigResult"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v0, :cond_1

    .line 3
    check-cast p1, Lcom/adapty/utils/AdaptyResult$Success;

    invoke-virtual {p1}, Lcom/adapty/utils/AdaptyResult$Success;->getValue()Ljava/lang/Object;

    move-result-object p1

    move-object v2, p1

    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    .line 4
    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$createFlowViewArgs:Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;->getPreloadProducts()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 5
    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$flow:Lcom/adapty/models/AdaptyFlow;

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    move-object v3, v2

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$flowView:Lcom/adapty/ui/AdaptyFlowView;

    iget-object v4, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$createFlowViewArgs:Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    iget-object v5, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$id:Ljava/lang/String;

    iget-object v6, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$platformViewOnEvent:LHe0;

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;-><init>(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V

    invoke-static {p1, v0}, Lcom/adapty/Adapty;->getPaywallProducts(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/utils/ResultCallback;)V

    return-void

    :cond_0
    move-object v3, v2

    .line 6
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    .line 7
    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$flowView:Lcom/adapty/ui/AdaptyFlowView;

    .line 8
    iget-object v4, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$createFlowViewArgs:Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    .line 9
    iget-object v5, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$id:Ljava/lang/String;

    .line 10
    iget-object v6, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->$platformViewOnEvent:LHe0;

    const/4 v3, 0x0

    .line 11
    invoke-static/range {v0 .. v6}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$showFlowWithConfig(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V

    return-void

    .line 12
    :cond_1
    instance-of v0, p1, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz v0, :cond_2

    .line 13
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$2;

    invoke-direct {v1, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$2;-><init>(Lcom/adapty/utils/AdaptyResult;)V

    invoke-static {v0, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_2
    return-void
.end method

.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->onResult(Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method
