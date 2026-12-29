.class public final LQ9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUo1;


# instance fields
.field public a:LXM0;

.field public b:LzZ1;

.field public c:LfN0;

.field public d:LpT1;


# virtual methods
.method public final a(LB82;LZr0;LIb;LjG;)V
    .locals 7

    new-instance v0, LK9;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v1, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v6}, LK9;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p0, v0}, LQ9;->j(LK9;)V

    return-void
.end method

.method public final b()V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LQ9;->j(LK9;)V

    return-void
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, LQ9;->b:LzZ1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0, v1}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_0
    iput-object v1, p0, LQ9;->b:LzZ1;

    invoke-virtual {p0}, LQ9;->i()LS31;

    move-result-object v0

    if-eqz v0, :cond_1

    check-cast v0, LpT1;

    invoke-virtual {v0}, LpT1;->c()V

    :cond_1
    return-void
.end method

.method public final d(LB82;LB82;)V
    .locals 13

    iget-object v0, p0, LQ9;->c:LfN0;

    if-eqz v0, :cond_e

    iget-object v1, v0, LfN0;->h:LB82;

    iget-wide v1, v1, LB82;->b:J

    iget-wide v3, p2, LB82;->b:J

    invoke-static {v1, v2, v3, v4}, Lv92;->b(JJ)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    iget-object v1, v0, LfN0;->h:LB82;

    iget-object v1, v1, LB82;->c:Lv92;

    iget-object v3, p2, LB82;->c:Lv92;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    move v1, v2

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v1, 0x1

    :goto_1
    iput-object p2, v0, LfN0;->h:LB82;

    iget-object v3, v0, LfN0;->j:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v3

    move v4, v2

    :goto_2
    if-ge v4, v3, :cond_3

    iget-object v5, v0, LfN0;->j:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/ref/WeakReference;

    invoke-virtual {v5}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LaE1;

    if-eqz v5, :cond_2

    iput-object p2, v5, LaE1;->g:LB82;

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_3
    iget-object v3, v0, LfN0;->m:LZM0;

    iget-object v4, v3, LZM0;->c:Ljava/lang/Object;

    monitor-enter v4

    const/4 v5, 0x0

    :try_start_0
    iput-object v5, v3, LZM0;->j:LB82;

    iput-object v5, v3, LZM0;->l:Lvd1;

    iput-object v5, v3, LZM0;->k:Le92;

    iput-object v5, v3, LZM0;->m:LiE1;

    iput-object v5, v3, LZM0;->n:LiE1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v4

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, -0x1

    if-eqz v3, :cond_6

    if-eqz v1, :cond_e

    iget-object p1, v0, LfN0;->b:LHw0;

    iget-wide v1, p2, LB82;->b:J

    invoke-static {v1, v2}, Lv92;->f(J)I

    move-result v7

    iget-wide v1, p2, LB82;->b:J

    invoke-static {v1, v2}, Lv92;->e(J)I

    move-result v8

    iget-object p2, v0, LfN0;->h:LB82;

    iget-object p2, p2, LB82;->c:Lv92;

    if-eqz p2, :cond_4

    iget-wide v1, p2, Lv92;->a:J

    invoke-static {v1, v2}, Lv92;->f(J)I

    move-result p2

    move v9, p2

    goto :goto_3

    :cond_4
    move v9, v4

    :goto_3
    iget-object p2, v0, LfN0;->h:LB82;

    iget-object p2, p2, LB82;->c:Lv92;

    if-eqz p2, :cond_5

    iget-wide v0, p2, Lv92;->a:J

    invoke-static {v0, v1}, Lv92;->e(J)I

    move-result v4

    :cond_5
    move v10, v4

    invoke-virtual {p1}, LHw0;->D()Landroid/view/inputmethod/InputMethodManager;

    move-result-object v5

    iget-object p1, p1, LHw0;->b:Ljava/lang/Object;

    move-object v6, p1

    check-cast v6, Landroid/view/View;

    invoke-virtual/range {v5 .. v10}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    return-void

    :cond_6
    if-eqz p1, :cond_8

    iget-object v1, p1, LB82;->a:Lwd;

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    iget-object v3, p2, LB82;->a:Lwd;

    iget-object v3, v3, Lwd;->b:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    iget-wide v5, p1, LB82;->b:J

    iget-wide v7, p2, LB82;->b:J

    invoke-static {v5, v6, v7, v8}, Lv92;->b(JJ)Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object p1, p1, LB82;->c:Lv92;

    iget-object p2, p2, LB82;->c:Lv92;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_8

    :cond_7
    iget-object p1, v0, LfN0;->b:LHw0;

    invoke-virtual {p1}, LHw0;->D()Landroid/view/inputmethod/InputMethodManager;

    move-result-object p2

    iget-object p1, p1, LHw0;->b:Ljava/lang/Object;

    check-cast p1, Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/inputmethod/InputMethodManager;->restartInput(Landroid/view/View;)V

    return-void

    :cond_8
    iget-object p1, v0, LfN0;->j:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    :goto_4
    if-ge v2, p1, :cond_e

    iget-object p2, v0, LfN0;->j:Ljava/util/ArrayList;

    invoke-virtual {p2, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/ref/WeakReference;

    invoke-virtual {p2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LaE1;

    if-eqz p2, :cond_d

    iget-object v1, v0, LfN0;->h:LB82;

    iget-object v3, v0, LfN0;->b:LHw0;

    iget-boolean v5, p2, LaE1;->k:Z

    if-nez v5, :cond_9

    goto :goto_7

    :cond_9
    iput-object v1, p2, LaE1;->g:LB82;

    iget-boolean v5, p2, LaE1;->i:Z

    if-eqz v5, :cond_a

    iget p2, p2, LaE1;->h:I

    invoke-static {v1}, Lqh2;->h(LB82;)Landroid/view/inputmethod/ExtractedText;

    move-result-object v5

    invoke-virtual {v3}, LHw0;->D()Landroid/view/inputmethod/InputMethodManager;

    move-result-object v6

    iget-object v7, v3, LHw0;->b:Ljava/lang/Object;

    check-cast v7, Landroid/view/View;

    invoke-virtual {v6, v7, p2, v5}, Landroid/view/inputmethod/InputMethodManager;->updateExtractedText(Landroid/view/View;ILandroid/view/inputmethod/ExtractedText;)V

    :cond_a
    iget-object p2, v1, LB82;->c:Lv92;

    iget-wide v5, v1, LB82;->b:J

    if-eqz p2, :cond_b

    iget-wide v7, p2, Lv92;->a:J

    invoke-static {v7, v8}, Lv92;->f(J)I

    move-result p2

    move v11, p2

    goto :goto_5

    :cond_b
    move v11, v4

    :goto_5
    iget-object p2, v1, LB82;->c:Lv92;

    if-eqz p2, :cond_c

    iget-wide v7, p2, Lv92;->a:J

    invoke-static {v7, v8}, Lv92;->e(J)I

    move-result p2

    move v12, p2

    goto :goto_6

    :cond_c
    move v12, v4

    :goto_6
    invoke-static {v5, v6}, Lv92;->f(J)I

    move-result v9

    invoke-static {v5, v6}, Lv92;->e(J)I

    move-result v10

    invoke-virtual {v3}, LHw0;->D()Landroid/view/inputmethod/InputMethodManager;

    move-result-object v7

    iget-object p2, v3, LHw0;->b:Ljava/lang/Object;

    move-object v8, p2

    check-cast v8, Landroid/view/View;

    invoke-virtual/range {v7 .. v12}, Landroid/view/inputmethod/InputMethodManager;->updateSelection(Landroid/view/View;IIII)V

    :cond_d
    :goto_7
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :catchall_0
    move-exception v0

    move-object p1, v0

    monitor-exit v4

    throw p1

    :cond_e
    return-void
.end method

.method public final e()V
    .locals 2

    iget-object v0, p0, LQ9;->a:LXM0;

    if-eqz v0, :cond_0

    sget-object v1, LTC;->p:LD02;

    invoke-static {v0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LuX1;

    if-eqz v0, :cond_0

    check-cast v0, LPQ;

    invoke-virtual {v0}, LPQ;->a()V

    :cond_0
    return-void
.end method

.method public final f(LiE1;)V
    .locals 5

    iget-object v0, p0, LQ9;->c:LfN0;

    if-eqz v0, :cond_0

    new-instance v1, Landroid/graphics/Rect;

    iget v2, p1, LiE1;->a:F

    invoke-static {v2}, Lfk0;->l0(F)I

    move-result v2

    iget v3, p1, LiE1;->b:F

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v3

    iget v4, p1, LiE1;->c:F

    invoke-static {v4}, Lfk0;->l0(F)I

    move-result v4

    iget p1, p1, LiE1;->d:F

    invoke-static {p1}, Lfk0;->l0(F)I

    move-result p1

    invoke-direct {v1, v2, v3, v4, p1}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-object v1, v0, LfN0;->l:Landroid/graphics/Rect;

    iget-object p1, v0, LfN0;->j:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, v0, LfN0;->l:Landroid/graphics/Rect;

    if-eqz p1, :cond_0

    iget-object v0, v0, LfN0;->a:Landroid/view/View;

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1, p1}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    invoke-virtual {v0, v1}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    :cond_0
    return-void
.end method

.method public final g()V
    .locals 2

    iget-object v0, p0, LQ9;->a:LXM0;

    if-eqz v0, :cond_0

    sget-object v1, LTC;->p:LD02;

    invoke-static {v0, v1}, Lbz0;->B(LNC;Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LuX1;

    if-eqz v0, :cond_0

    check-cast v0, LPQ;

    invoke-virtual {v0}, LPQ;->b()V

    :cond_0
    return-void
.end method

.method public final h(LB82;Lvd1;Le92;LJ72;LiE1;LiE1;)V
    .locals 1

    iget-object p4, p0, LQ9;->c:LfN0;

    if-eqz p4, :cond_2

    iget-object p4, p4, LfN0;->m:LZM0;

    iget-object v0, p4, LZM0;->c:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iput-object p1, p4, LZM0;->j:LB82;

    iput-object p2, p4, LZM0;->l:Lvd1;

    iput-object p3, p4, LZM0;->k:Le92;

    iput-object p5, p4, LZM0;->m:LiE1;

    iput-object p6, p4, LZM0;->n:LiE1;

    iget-boolean p1, p4, LZM0;->e:Z

    if-nez p1, :cond_0

    iget-boolean p1, p4, LZM0;->d:Z

    if-eqz p1, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {p4}, LZM0;->a()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1

    :cond_2
    return-void
.end method

.method public final i()LS31;
    .locals 4

    iget-object v0, p0, LQ9;->d:LpT1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    sget-boolean v0, LP12;->a:Z

    if-nez v0, :cond_1

    const/4 v0, 0x0

    return-object v0

    :cond_1
    sget-object v0, Lcr;->c:Lcr;

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-static {v2, v3, v0, v1}, LU51;->d(IILcr;I)LpT1;

    move-result-object v0

    iput-object v0, p0, LQ9;->d:LpT1;

    return-object v0
.end method

.method public final j(LK9;)V
    .locals 5

    iget-object v0, p0, LQ9;->a:LXM0;

    if-nez v0, :cond_0

    return-void

    :cond_0
    new-instance v1, LP9;

    const/4 v2, 0x0

    invoke-direct {v1, p1, p0, v0, v2}, LP9;-><init>(Lkotlin/jvm/functions/Function1;LQ9;LXM0;LyF;)V

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Lg11;->getCoroutineScope()LSG;

    move-result-object p1

    sget-object v3, LVG;->d:LVG;

    new-instance v4, LWM0;

    invoke-direct {v4, v0, v1, v2}, LWM0;-><init>(LXM0;LP9;LyF;)V

    const/4 v0, 0x1

    invoke-static {p1, v2, v3, v4, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v2

    :goto_0
    iput-object v2, p0, LQ9;->b:LzZ1;

    return-void
.end method

.method public final k(LXM0;)V
    .locals 2

    iget-object v0, p0, LQ9;->a:LXM0;

    if-ne v0, p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Expected textInputModifierNode to be "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " but was "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, LQ9;->a:LXM0;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lvw0;->c(Ljava/lang/String;)V

    :goto_0
    const/4 p1, 0x0

    iput-object p1, p0, LQ9;->a:LXM0;

    return-void
.end method
