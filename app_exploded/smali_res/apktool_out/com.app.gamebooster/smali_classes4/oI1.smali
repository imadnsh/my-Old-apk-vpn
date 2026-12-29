.class public final LoI1;
.super LmI1;
.source "SourceFile"


# instance fields
.field public H:LDw;

.field public I:LEw;

.field public J:Ljava/lang/Throwable;

.field public K:LO5;

.field public L:Z


# virtual methods
.method public final I0(LDw;)V
    .locals 0

    iput-object p1, p0, LoI1;->H:LDw;

    return-void
.end method

.method public final J0(LEw;)V
    .locals 0

    iput-object p1, p0, LoI1;->I:LEw;

    return-void
.end method

.method public final K0(Ljava/lang/Throwable;)V
    .locals 0

    iput-object p1, p0, LoI1;->J:Ljava/lang/Throwable;

    return-void
.end method

.method public final L0()V
    .locals 3

    invoke-virtual {p0}, LmI1;->H0()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, LnI1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LnI1;-><init>(LoI1;I)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    invoke-virtual {p0}, LmI1;->M0()V

    return-void

    :cond_0
    invoke-virtual {p0, v0}, LmI1;->G0(Landroidx/fragment/app/FragmentActivity;)LO5;

    move-result-object v0

    iput-object v0, p0, LoI1;->K:LO5;

    return-void
.end method

.method public final N0()V
    .locals 3

    iget-object v0, p0, LmI1;->G:Ljava/lang/String;

    const-string v1, "Retrying biometric authentication."

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, LmI1;->H0()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    const-wide/16 v1, 0x64

    :try_start_0
    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    new-instance v1, LnI1;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LnI1;-><init>(LoI1;I)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    invoke-virtual {p0, v0}, LmI1;->G0(Landroidx/fragment/app/FragmentActivity;)LO5;

    move-result-object v0

    iput-object v0, p0, LoI1;->K:LO5;

    return-void
.end method

.method public final V(ILjava/lang/CharSequence;)V
    .locals 1

    const-string v0, "errString"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v0, p0, LoI1;->L:Z

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, LoI1;->K:LO5;

    const/4 p1, 0x0

    iput-boolean p1, p0, LoI1;->L:Z

    invoke-virtual {p0}, LoI1;->N0()V

    return-void

    :cond_0
    invoke-super {p0, p1, p2}, LmI1;->V(ILjava/lang/CharSequence;)V

    return-void
.end method

.method public final W()V
    .locals 2

    const-string v0, "Authentication failed: biometric not recognized."

    iget-object v1, p0, LmI1;->G:Ljava/lang/String;

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LoI1;->K:LO5;

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, LoI1;->L:Z

    const-string v0, "Cancelling authentication"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LoI1;->K:LO5;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {v0}, LO5;->l()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-object v1, p0, LoI1;->K:LO5;

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :catch_0
    move-exception v0

    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iput-object v1, p0, LoI1;->K:LO5;

    return-void

    :goto_0
    iput-object v1, p0, LoI1;->K:LO5;

    throw v0

    :cond_1
    :goto_1
    return-void
.end method

.method public final X(Ljo;)V
    .locals 1

    const-string v0, "result"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    iput-object v0, p0, LoI1;->K:LO5;

    const/4 v0, 0x0

    iput-boolean v0, p0, LoI1;->L:Z

    invoke-super {p0, p1}, LmI1;->X(Ljo;)V

    return-void
.end method

.method public final c()LDw;
    .locals 1

    iget-object v0, p0, LoI1;->H:LDw;

    return-object v0
.end method

.method public final e()LEw;
    .locals 1

    iget-object v0, p0, LoI1;->I:LEw;

    return-object v0
.end method

.method public final getError()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, LoI1;->J:Ljava/lang/Throwable;

    return-object v0
.end method
