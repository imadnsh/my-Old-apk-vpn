.class public abstract Lap2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static final a(Landroid/view/View;)Luo2;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    const/4 v0, 0x0

    if-eqz p0, :cond_3

    const v1, 0x7f0a035f

    invoke-virtual {p0, v1}, Landroid/view/View;->getTag(I)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Luo2;

    if-eqz v2, :cond_0

    check-cast v1, Luo2;

    goto :goto_1

    :cond_0
    move-object v1, v0

    :goto_1
    if-eqz v1, :cond_1

    return-object v1

    :cond_1
    invoke-static {p0}, LXo2;->b(Landroid/view/View;)Landroid/view/ViewParent;

    move-result-object p0

    instance-of v1, p0, Landroid/view/View;

    if-eqz v1, :cond_2

    check-cast p0, Landroid/view/View;

    goto :goto_0

    :cond_2
    move-object p0, v0

    goto :goto_0

    :cond_3
    return-object v0
.end method

.method public static final b(Landroid/view/View;Luo2;)V
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const v0, 0x7f0a035f

    invoke-virtual {p0, v0, p1}, Landroid/view/View;->setTag(ILjava/lang/Object;)V

    return-void
.end method

.method public static final c(LAF;)Ljava/lang/Object;
    .locals 7

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object v0

    invoke-static {v0}, Luh0;->v(LHG;)V

    invoke-static {p0}, Lbv2;->y(LyF;)LyF;

    move-result-object p0

    instance-of v1, p0, LDU;

    if-eqz v1, :cond_0

    check-cast p0, LDU;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    sget-object v1, LTi2;->a:LTi2;

    if-nez p0, :cond_1

    :goto_1
    move-object p0, v1

    goto/16 :goto_6

    :cond_1
    iget-object v2, p0, LDU;->d:LKG;

    invoke-static {v2, v0}, Lpe0;->V(LKG;LHG;)Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_2

    iput-object v1, p0, LDU;->f:Ljava/lang/Object;

    iput v4, p0, LFU;->c:I

    invoke-virtual {v2, v0, p0}, LKG;->h0(LHG;Ljava/lang/Runnable;)V

    goto :goto_5

    :cond_2
    new-instance v3, LXv2;

    sget-object v5, LXv2;->b:Le91;

    invoke-direct {v3, v5}, Lr0;-><init>(LGG;)V

    invoke-interface {v0, v3}, LHG;->plus(LHG;)LHG;

    move-result-object v0

    iput-object v1, p0, LDU;->f:Ljava/lang/Object;

    iput v4, p0, LFU;->c:I

    invoke-virtual {v2, v0, p0}, LKG;->h0(LHG;Ljava/lang/Runnable;)V

    iget-boolean v0, v3, LXv2;->a:Z

    if-eqz v0, :cond_8

    invoke-static {}, LX92;->a()Lx20;

    move-result-object v0

    iget-object v2, v0, Lx20;->d:LRh;

    if-eqz v2, :cond_3

    invoke-virtual {v2}, LRh;->isEmpty()Z

    move-result v2

    goto :goto_2

    :cond_3
    move v2, v4

    :goto_2
    if-eqz v2, :cond_4

    goto :goto_1

    :cond_4
    iget-wide v2, v0, Lx20;->b:J

    const-wide v5, 0x100000000L

    cmp-long v2, v2, v5

    if-ltz v2, :cond_5

    move v2, v4

    goto :goto_3

    :cond_5
    const/4 v2, 0x0

    :goto_3
    if-eqz v2, :cond_6

    iput-object v1, p0, LDU;->f:Ljava/lang/Object;

    iput v4, p0, LFU;->c:I

    invoke-virtual {v0, p0}, Lx20;->l0(LFU;)V

    sget-object p0, LTG;->a:LTG;

    goto :goto_6

    :cond_6
    invoke-virtual {v0, v4}, Lx20;->n0(Z)V

    :try_start_0
    invoke-virtual {p0}, LFU;->run()V

    :cond_7
    invoke-virtual {v0}, Lx20;->p0()Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_7

    :goto_4
    invoke-virtual {v0, v4}, Lx20;->k0(Z)V

    goto :goto_1

    :catchall_0
    move-exception v2

    :try_start_1
    invoke-virtual {p0, v2}, LFU;->h(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception p0

    invoke-virtual {v0, v4}, Lx20;->k0(Z)V

    throw p0

    :cond_8
    :goto_5
    sget-object p0, LTG;->a:LTG;

    :goto_6
    sget-object v0, LTG;->a:LTG;

    if-ne p0, v0, :cond_9

    return-object p0

    :cond_9
    return-object v1
.end method
