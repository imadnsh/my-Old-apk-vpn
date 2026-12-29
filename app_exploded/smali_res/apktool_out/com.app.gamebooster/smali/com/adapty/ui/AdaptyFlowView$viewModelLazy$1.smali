.class final Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lte0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/AdaptyFlowView;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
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
        "\u0000\u0008\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n\u00a2\u0006\u0002\u0008\u0002"
    }
    d2 = {
        "<anonymous>",
        "Lcom/adapty/ui/internal/ui/FlowViewModel;",
        "invoke"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic this$0:Lcom/adapty/ui/AdaptyFlowView;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/AdaptyFlowView;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke()Lcom/adapty/ui/internal/ui/FlowViewModel;
    .locals 5

    .line 2
    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    invoke-static {v0}, Lap2;->a(Landroid/view/View;)Luo2;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    .line 4
    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1$viewModelStoreOwner$1$1;

    invoke-direct {v3, v0}, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1$viewModelStoreOwner$1$1;-><init>(Lcom/adapty/ui/AdaptyFlowView;)V

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v1

    .line 5
    :cond_0
    iget-object v2, p0, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    invoke-static {v2}, Lcom/adapty/ui/AdaptyFlowView;->access$getViewModelArgs(Lcom/adapty/ui/AdaptyFlowView;)Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    move-result-object v2

    if-eqz v2, :cond_4

    iget-object v1, p0, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;->this$0:Lcom/adapty/ui/AdaptyFlowView;

    .line 6
    new-instance v3, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;

    invoke-direct {v3, v2}, Lcom/adapty/ui/internal/ui/FlowViewModelFactory;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)V

    .line 7
    invoke-interface {v0}, Luo2;->getViewModelStore()Lto2;

    move-result-object v2

    .line 8
    instance-of v4, v0, Lxj0;

    if-eqz v4, :cond_1

    .line 9
    check-cast v0, Lxj0;

    invoke-interface {v0}, Lxj0;->getDefaultViewModelCreationExtras()LtH;

    move-result-object v0

    goto :goto_0

    .line 10
    :cond_1
    sget-object v0, LrH;->b:LrH;

    .line 11
    :goto_0
    const-string v4, "store"

    invoke-static {v2, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "defaultCreationExtras"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 12
    new-instance v4, LRQ1;

    invoke-direct {v4, v2, v3, v0}, LRQ1;-><init>(Lto2;Lro2;LtH;)V

    .line 13
    invoke-static {v1}, Lcom/adapty/ui/AdaptyFlowView;->access$resolveViewModelKey(Lcom/adapty/ui/AdaptyFlowView;)Ljava/lang/String;

    move-result-object v0

    .line 14
    const-class v1, Lcom/adapty/ui/internal/ui/FlowViewModel;

    if-nez v0, :cond_3

    .line 15
    invoke-static {v1}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v0

    .line 16
    invoke-interface {v0}, LXD0;->h()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 17
    const-string v2, "androidx.lifecycle.ViewModelProvider.DefaultKey:"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 18
    invoke-virtual {v4, v1, v0}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object v0

    .line 19
    check-cast v0, Lcom/adapty/ui/internal/ui/FlowViewModel;

    return-object v0

    .line 20
    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Local and anonymous classes can not be ViewModels"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 21
    :cond_3
    invoke-static {v1}, Ls81;->K(Ljava/lang/Class;)LXD0;

    move-result-object v1

    invoke-virtual {v4, v0, v1}, LRQ1;->g(Ljava/lang/String;LXD0;)Lno2;

    move-result-object v0

    .line 22
    check-cast v0, Lcom/adapty/ui/internal/ui/FlowViewModel;

    return-object v0

    :cond_4
    return-object v1
.end method

.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyFlowView$viewModelLazy$1;->invoke()Lcom/adapty/ui/internal/ui/FlowViewModel;

    move-result-object v0

    return-object v0
.end method
