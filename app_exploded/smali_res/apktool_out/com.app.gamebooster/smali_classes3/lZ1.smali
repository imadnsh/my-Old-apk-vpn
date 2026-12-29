.class public final LlZ1;
.super Landroidx/fragment/app/o;
.source "SourceFile"


# instance fields
.field public final a:LgZ1;

.field public b:LKr1;

.field public c:Z


# direct methods
.method public constructor <init>(LgZ1;)V
    .locals 1

    const-string v0, "stackScreen"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    iput-object p1, p0, LlZ1;->a:LgZ1;

    return-void
.end method


# virtual methods
.method public final onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onCreate(Landroid/os/Bundle;)V

    new-instance p1, LKr1;

    iget-object v0, p0, LlZ1;->a:LgZ1;

    invoke-direct {p1, p0, v0}, LKr1;-><init>(LlZ1;LgZ1;)V

    iput-object p1, p0, LlZ1;->b:LKr1;

    invoke-virtual {p0}, Landroidx/fragment/app/o;->requireActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/activity/ComponentActivity;->getOnBackPressedDispatcher()LUd1;

    move-result-object p1

    iget-object v0, p0, LlZ1;->b:LKr1;

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v0}, LUd1;->b(LMd1;)LTd1;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setAllowEnterTransitionOverlap(Z)V

    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setAllowReturnTransitionOverlap(Z)V

    new-instance p1, LNV1;

    const/4 v0, 0x5

    invoke-direct {p1, v0}, LNV1;-><init>(I)V

    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setEnterTransition(Ljava/lang/Object;)V

    new-instance p1, LNV1;

    const/4 v1, 0x3

    invoke-direct {p1, v1}, LNV1;-><init>(I)V

    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setExitTransition(Ljava/lang/Object;)V

    new-instance p1, LNV1;

    invoke-direct {p1, v0}, LNV1;-><init>(I)V

    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setReturnTransition(Ljava/lang/Object;)V

    new-instance p1, LNV1;

    invoke-direct {p1, v1}, LNV1;-><init>(I)V

    invoke-virtual {p0, p1}, Landroidx/fragment/app/o;->setReenterTransition(Ljava/lang/Object;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "[RNScreens] Attempt to require nullish OnBackPressedCallback"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    const-string p2, "inflater"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LlZ1;->a:LgZ1;

    return-object p1
.end method

.method public final onDestroy()V
    .locals 5

    invoke-super {p0}, Landroidx/fragment/app/o;->onDestroy()V

    iget-object v0, p0, LlZ1;->a:LgZ1;

    invoke-virtual {v0}, LgZ1;->getActivityMode()LeZ1;

    move-result-object v1

    sget-object v2, LeZ1;->b:LeZ1;

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LgZ1;->setNativelyDismissed$react_native_screens_release(Z)V

    :cond_0
    invoke-virtual {v0}, LgZ1;->getEventEmitter$react_native_screens_release()LkZ1;

    move-result-object v1

    iget-boolean v0, v0, LgZ1;->c:Z

    iget-object v2, v1, Ltm;->c:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v3, LjZ1;

    iget-object v4, v1, Ltm;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v4}, LLV1;->E(Landroid/content/Context;)I

    move-result v4

    iget v1, v1, Ltm;->a:I

    invoke-direct {v3, v4, v1, v0}, LjZ1;-><init>(IIZ)V

    invoke-interface {v2, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    iget-object v0, p0, LlZ1;->b:LKr1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LMd1;->remove()V

    const/4 v0, 0x0

    iput-object v0, p0, LlZ1;->b:LKr1;

    return-void

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "[RNScreens] Attempt to require nullish OnBackPressedCallback"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1, p2}, Landroidx/fragment/app/o;->onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V

    invoke-virtual {p0}, Landroidx/fragment/app/o;->getViewLifecycleOwner()LXN0;

    move-result-object p1

    const-string p2, "getViewLifecycleOwner(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, LlZ1;->a:LgZ1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LgE1;

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p2}, LgZ1;->getEventEmitter$react_native_screens_release()LkZ1;

    move-result-object p2

    invoke-direct {v0, p1, p2}, LgE1;-><init>(LHN0;LkZ1;)V

    return-void
.end method
