.class public final Lt52;
.super Landroidx/fragment/app/o;
.source "SourceFile"


# instance fields
.field public final a:Lp52;


# direct methods
.method public constructor <init>(Lp52;)V
    .locals 1

    const-string v0, "tabsScreen"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Landroidx/fragment/app/o;-><init>()V

    iput-object p1, p0, Lt52;->a:Lp52;

    return-void
.end method


# virtual methods
.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 1

    const-string v0, "newConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroidx/fragment/app/o;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    iget-object v0, p0, Lt52;->a:Lp52;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, Lp52;->b:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lq52;

    if-eqz v0, :cond_0

    check-cast v0, Lj52;

    invoke-virtual {v0, p1}, Lj52;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    :cond_0
    return-void
.end method

.method public final onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 0

    const-string p2, "inflater"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lt52;->a:Lp52;

    return-object p1
.end method

.method public final onPause()V
    .locals 5

    iget-object v0, p0, Lt52;->a:Lp52;

    invoke-virtual {v0}, Lp52;->getEventEmitter$react_native_screens_release()Ls52;

    move-result-object v0

    iget v1, v0, Ltm;->a:I

    const-string v2, "onWillDisappear"

    invoke-static {v1, v2}, Lsh0;->k(ILjava/lang/String;)V

    iget-object v2, v0, Ltm;->c:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v3, Lr52;

    iget-object v0, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v0

    const/4 v4, 0x3

    invoke-direct {v3, v0, v1, v4}, Lr52;-><init>(III)V

    invoke-interface {v2, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    invoke-super {p0}, Landroidx/fragment/app/o;->onPause()V

    return-void
.end method

.method public final onResume()V
    .locals 5

    iget-object v0, p0, Lt52;->a:Lp52;

    invoke-virtual {v0}, Lp52;->getEventEmitter$react_native_screens_release()Ls52;

    move-result-object v0

    iget v1, v0, Ltm;->a:I

    const-string v2, "onDidAppear"

    invoke-static {v1, v2}, Lsh0;->k(ILjava/lang/String;)V

    iget-object v2, v0, Ltm;->c:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v3, Lr52;

    iget-object v0, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v0

    const/4 v4, 0x0

    invoke-direct {v3, v0, v1, v4}, Lr52;-><init>(III)V

    invoke-interface {v2, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    invoke-super {p0}, Landroidx/fragment/app/o;->onResume()V

    return-void
.end method

.method public final onStart()V
    .locals 5

    iget-object v0, p0, Lt52;->a:Lp52;

    invoke-virtual {v0}, Lp52;->getEventEmitter$react_native_screens_release()Ls52;

    move-result-object v0

    iget v1, v0, Ltm;->a:I

    const-string v2, "onWillAppear"

    invoke-static {v1, v2}, Lsh0;->k(ILjava/lang/String;)V

    iget-object v2, v0, Ltm;->c:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v3, Lr52;

    iget-object v0, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v0

    const/4 v4, 0x2

    invoke-direct {v3, v0, v1, v4}, Lr52;-><init>(III)V

    invoke-interface {v2, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    invoke-super {p0}, Landroidx/fragment/app/o;->onStart()V

    return-void
.end method

.method public final onStop()V
    .locals 5

    iget-object v0, p0, Lt52;->a:Lp52;

    invoke-virtual {v0}, Lp52;->getEventEmitter$react_native_screens_release()Ls52;

    move-result-object v0

    iget v1, v0, Ltm;->a:I

    const-string v2, "onDidDisappear"

    invoke-static {v1, v2}, Lsh0;->k(ILjava/lang/String;)V

    iget-object v2, v0, Ltm;->c:Ljava/lang/Object;

    check-cast v2, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance v3, Lr52;

    iget-object v0, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v0}, LLV1;->E(Landroid/content/Context;)I

    move-result v0

    const/4 v4, 0x1

    invoke-direct {v3, v0, v1, v4}, Lr52;-><init>(III)V

    invoke-interface {v2, v3}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    invoke-super {p0}, Landroidx/fragment/app/o;->onStop()V

    return-void
.end method
