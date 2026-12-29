.class public final LmA1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/facebook/react/bridge/ReactInstanceManagerInspectorTarget$TargetDelegate;


# instance fields
.field public a:Ljava/lang/ref/WeakReference;


# virtual methods
.method public final getMetadata()Ljava/util/Map;
    .locals 1

    iget-object v0, p0, LmA1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnA1;

    if-eqz v0, :cond_0

    iget-object v0, v0, LnA1;->n:Landroid/content/Context;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, LV81;->l(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public final loadNetworkResource(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V
    .locals 0

    invoke-static {p1, p2}, Ldx0;->a(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V

    return-void
.end method

.method public final onReload()V
    .locals 2

    new-instance v0, LeA1;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final onSetPausedInDebuggerMessage(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, LmA1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LnA1;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, v0, LnA1;->i:LBS;

    if-nez p1, :cond_1

    invoke-interface {v1}, LBS;->n()V

    return-void

    :cond_1
    new-instance v2, LT41;

    const/16 v3, 0x18

    invoke-direct {v2, v0, v3}, LT41;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v1, p1, v2}, LBS;->t(Ljava/lang/String;LAS;)V

    return-void
.end method
