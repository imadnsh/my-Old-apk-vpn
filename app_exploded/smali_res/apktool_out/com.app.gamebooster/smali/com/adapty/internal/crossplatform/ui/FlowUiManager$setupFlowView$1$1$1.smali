.class final Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/utils/ResultCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1;->onResult(Lcom/adapty/utils/AdaptyResult;)V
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
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0010\u0007\u001a\u00020\u00042\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "Lcom/adapty/utils/AdaptyResult;",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "productsResult",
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

.field final synthetic $flowView:Lcom/adapty/ui/AdaptyFlowView;

.field final synthetic $id:Ljava/lang/String;

.field final synthetic $platformViewOnEvent:LHe0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LHe0;"
        }
    .end annotation
.end field

.field final synthetic $viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
            "Lcom/adapty/ui/AdaptyFlowView;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;",
            "Ljava/lang/String;",
            "LHe0;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$flowView:Lcom/adapty/ui/AdaptyFlowView;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iput-object p4, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$createFlowViewArgs:Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    iput-object p5, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$id:Ljava/lang/String;

    iput-object p6, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$platformViewOnEvent:LHe0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onResult(Lcom/adapty/utils/AdaptyResult;)V
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/AdaptyResult<",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;>;)V"
        }
    .end annotation

    const-string v0, "productsResult"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p1, Lcom/adapty/utils/AdaptyResult$Success;

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    .line 4
    iget-object v2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$flowView:Lcom/adapty/ui/AdaptyFlowView;

    .line 5
    iget-object v3, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    .line 6
    check-cast p1, Lcom/adapty/utils/AdaptyResult$Success;

    invoke-virtual {p1}, Lcom/adapty/utils/AdaptyResult$Success;->getValue()Ljava/lang/Object;

    move-result-object p1

    move-object v4, p1

    check-cast v4, Ljava/util/List;

    .line 7
    iget-object v5, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$createFlowViewArgs:Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    .line 8
    iget-object v6, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$id:Ljava/lang/String;

    .line 9
    iget-object v7, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$platformViewOnEvent:LHe0;

    .line 10
    invoke-static/range {v1 .. v7}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$showFlowWithConfig(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V

    return-void

    .line 11
    :cond_0
    instance-of p1, p1, Lcom/adapty/utils/AdaptyResult$Error;

    if-eqz p1, :cond_1

    .line 12
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    .line 13
    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$flowView:Lcom/adapty/ui/AdaptyFlowView;

    .line 14
    iget-object v2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$viewConfig:Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    .line 15
    iget-object v4, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$createFlowViewArgs:Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;

    .line 16
    iget-object v5, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$id:Ljava/lang/String;

    .line 17
    iget-object v6, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->$platformViewOnEvent:LHe0;

    const/4 v3, 0x0

    .line 18
    invoke-static/range {v0 .. v6}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$showFlowWithConfig(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/AdaptyFlowView;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/util/List;Lcom/adapty/internal/crossplatform/ui/CreateFlowViewArgs;Ljava/lang/String;LHe0;)V

    :cond_1
    return-void
.end method

.method public bridge synthetic onResult(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/adapty/utils/AdaptyResult;

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$setupFlowView$1$1$1;->onResult(Lcom/adapty/utils/AdaptyResult;)V

    return-void
.end method
