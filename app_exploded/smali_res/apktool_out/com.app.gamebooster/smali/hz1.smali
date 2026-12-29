.class public Lhz1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/app/Activity;

.field public b:LEB1;

.field public final c:Landroid/os/Bundle;

.field public final d:LCU1;

.field public final e:LUA1;

.field public final f:LGz1;

.field public g:LkC1;

.field public final h:Z


# direct methods
.method public constructor <init>(Landroid/app/Activity;LGz1;Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, LZI;->t()Z

    move-result v0

    .line 3
    iput-boolean v0, p0, Lhz1;->h:Z

    .line 4
    iput-object p1, p0, Lhz1;->a:Landroid/app/Activity;

    .line 5
    iput-object p3, p0, Lhz1;->c:Landroid/os/Bundle;

    .line 6
    new-instance p1, LCU1;

    .line 7
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, Lhz1;->d:LCU1;

    .line 9
    iput-object p2, p0, Lhz1;->f:LGz1;

    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;LUA1;Landroid/os/Bundle;Z)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    invoke-static {}, LZI;->t()Z

    .line 12
    iput-boolean p4, p0, Lhz1;->h:Z

    .line 13
    iput-object p1, p0, Lhz1;->a:Landroid/app/Activity;

    .line 14
    iput-object p3, p0, Lhz1;->c:Landroid/os/Bundle;

    .line 15
    new-instance p1, LCU1;

    .line 16
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 17
    iput-object p1, p0, Lhz1;->d:LCU1;

    .line 18
    iput-object p2, p0, Lhz1;->e:LUA1;

    return-void
.end method


# virtual methods
.method public a()LEB1;
    .locals 2

    new-instance v0, LEB1;

    iget-object v1, p0, Lhz1;->a:Landroid/app/Activity;

    invoke-direct {v0, v1}, LEB1;-><init>(Landroid/content/Context;)V

    iget-boolean v1, p0, Lhz1;->h:Z

    invoke-virtual {v0, v1}, LEB1;->setIsFabric(Z)V

    return-object v0
.end method

.method public final b()LBS;
    .locals 4

    invoke-static {}, LZI;->r()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lhz1;->f:LGz1;

    if-eqz v0, :cond_0

    move-object v2, v0

    check-cast v2, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v2, v2, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    goto :goto_0

    :cond_0
    move-object v2, v1

    :goto_0
    if-eqz v2, :cond_2

    if-eqz v0, :cond_1

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v0, v0, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    return-object v0

    :cond_1
    return-object v1

    :cond_2
    iget-object v0, p0, Lhz1;->e:LUA1;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, LUA1;->e()Z

    move-result v2

    const/4 v3, 0x1

    if-ne v2, v3, :cond_4

    if-eqz v0, :cond_3

    invoke-virtual {v0}, LUA1;->a()LnA1;

    move-result-object v2

    goto :goto_1

    :cond_3
    move-object v2, v1

    :goto_1
    if-eqz v2, :cond_4

    if-eqz v0, :cond_4

    invoke-virtual {v0}, LUA1;->a()LnA1;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-object v0, v0, LnA1;->i:LBS;

    return-object v0

    :cond_4
    return-object v1
.end method

.method public final c()LnA1;
    .locals 2

    iget-object v0, p0, Lhz1;->e:LUA1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LUA1;->a()LnA1;

    move-result-object v0

    const-string v1, "getReactInstanceManager(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot get ReactInstanceManager without a ReactNativeHost."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final d(Ljava/lang/String;)V
    .locals 6

    iget-object v0, p0, Lhz1;->c:Landroid/os/Bundle;

    const-string v1, "appKey"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZI;->r()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lhz1;->f:LGz1;

    iget-object v2, p0, Lhz1;->g:LkC1;

    if-nez v2, :cond_0

    if-eqz v1, :cond_0

    iget-object v2, p0, Lhz1;->a:Landroid/app/Activity;

    check-cast v1, Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v3, "context"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, LlC1;

    invoke-direct {v3, v2, p1, v0}, LlC1;-><init>(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V

    new-instance p1, LmC1;

    invoke-direct {p1, v2, v3}, LmC1;-><init>(Landroid/content/Context;LlC1;)V

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LEB1;->setShouldLogContentAppeared(Z)V

    invoke-virtual {v3, p1}, LlC1;->b(LmC1;)V

    invoke-virtual {v3, v1}, LlC1;->a(LGz1;)V

    iput-object v3, p0, Lhz1;->g:LkC1;

    :cond_0
    iget-object p1, p0, Lhz1;->g:LkC1;

    if-eqz p1, :cond_6

    check-cast p1, LlC1;

    invoke-virtual {p1}, LlC1;->d()Lr62;

    return-void

    :cond_1
    iget-object v1, p0, Lhz1;->b:LEB1;

    if-nez v1, :cond_7

    invoke-virtual {p0}, Lhz1;->a()LEB1;

    move-result-object v1

    iput-object v1, p0, Lhz1;->b:LEB1;

    iget-object v2, p0, Lhz1;->e:LUA1;

    if-eqz v2, :cond_6

    invoke-virtual {v2}, LUA1;->a()LnA1;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v3, "startReactApplication"

    invoke-static {v3}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v3, v1, LEB1;->a:LnA1;

    const/4 v4, 0x1

    if-nez v3, :cond_2

    move v3, v4

    goto :goto_0

    :cond_2
    const/4 v3, 0x0

    :goto_0
    const-string v5, "This root view has already been attached to a catalyst instance manager"

    invoke-static {v3, v5}, LR81;->l(ZLjava/lang/String;)V

    iput-object v2, v1, LEB1;->a:LnA1;

    iput-object p1, v1, LEB1;->b:Ljava/lang/String;

    iput-object v0, v1, LEB1;->c:Landroid/os/Bundle;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p1, LnA1;->A:Ljava/lang/String;

    const-string v0, "ReactInstanceManager.createReactContextInBackground()"

    invoke-static {p1, v0}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-boolean p1, v2, LnA1;->s:Z

    if-nez p1, :cond_3

    iput-boolean v4, v2, LnA1;->s:Z

    invoke-virtual {v2}, LnA1;->k()V

    :cond_3
    sget-object p1, LZI;->f:LIA1;

    check-cast p1, LJA1;

    invoke-virtual {p1}, LJA1;->enableEagerRootViewAttachment()Z

    move-result p1

    if-eqz p1, :cond_5

    iget-boolean p1, v1, LEB1;->k:Z

    if-nez p1, :cond_4

    invoke-virtual {v1}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    iget v0, p1, Landroid/util/DisplayMetrics;->widthPixels:I

    const/high16 v2, -0x80000000

    invoke-static {v0, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    iput v0, v1, LEB1;->l:I

    iget p1, p1, Landroid/util/DisplayMetrics;->heightPixels:I

    invoke-static {p1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    iput p1, v1, LEB1;->m:I

    :cond_4
    invoke-virtual {v1}, LEB1;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_5
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_6
    return-void

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot loadApp while app is already running."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final e()V
    .locals 2

    invoke-virtual {p0}, Lhz1;->b()LBS;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    instance-of v1, v0, LsG1;

    if-eqz v1, :cond_3

    invoke-static {}, LZI;->r()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lhz1;->f:LGz1;

    if-eqz v0, :cond_1

    const-string v1, "ReactDelegate.reload()"

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v0, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->j(Ljava/lang/String;)Lr62;

    :cond_1
    :goto_0
    return-void

    :cond_2
    new-instance v0, LoV0;

    const/16 v1, 0x1d

    invoke-direct {v0, p0, v1}, LoV0;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void

    :cond_3
    invoke-interface {v0}, LBS;->u()V

    return-void
.end method
