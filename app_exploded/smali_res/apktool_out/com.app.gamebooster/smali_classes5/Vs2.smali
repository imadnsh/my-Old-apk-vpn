.class public abstract LVs2;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Landroid/view/View;)Ljava/lang/String;
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v0

    if-nez v0, :cond_0

    const-string p0, "notAttached"

    return-object p0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v0

    const/16 v1, 0x8

    if-ne v0, v1, :cond_1

    const-string p0, "viewGone"

    return-object p0

    :cond_1
    const/4 v1, 0x4

    if-ne v0, v1, :cond_2

    const-string p0, "viewInvisible"

    return-object p0

    :cond_2
    if-eqz v0, :cond_3

    const-string p0, "viewNotVisible"

    return-object p0

    :cond_3
    invoke-virtual {p0}, Landroid/view/View;->getAlpha()F

    move-result p0

    const/4 v0, 0x0

    cmpl-float p0, p0, v0

    if-nez p0, :cond_4

    const-string p0, "viewAlphaZero"

    return-object p0

    :cond_4
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final b(LzZ;)LRJ0;
    .locals 6

    invoke-static {}, LRJ0;->w()LQJ0;

    move-result-object v0

    sget-object v1, LLj1;->u:LLj1;

    instance-of v2, p0, LAZ;

    if-eqz v2, :cond_0

    sget-object v1, LSJ0;->d:LSJ0;

    goto :goto_0

    :cond_0
    instance-of v2, p0, LEZ;

    if-eqz v2, :cond_2

    move-object v2, p0

    check-cast v2, LEZ;

    iget-object v2, v2, LEZ;->c:Lfh0;

    invoke-interface {v2, v1}, Lfh0;->any(Lkotlin/jvm/functions/Function1;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v1, LSJ0;->i:LSJ0;

    goto :goto_0

    :cond_1
    sget-object v1, LSJ0;->b:LSJ0;

    goto :goto_0

    :cond_2
    instance-of v2, p0, LBZ;

    if-eqz v2, :cond_4

    move-object v2, p0

    check-cast v2, LBZ;

    iget-object v2, v2, LBZ;->c:Lfh0;

    invoke-interface {v2, v1}, Lfh0;->any(Lkotlin/jvm/functions/Function1;)Z

    move-result v1

    if-eqz v1, :cond_3

    sget-object v1, LSJ0;->j:LSJ0;

    goto :goto_0

    :cond_3
    sget-object v1, LSJ0;->c:LSJ0;

    goto :goto_0

    :cond_4
    instance-of v1, p0, LHZ;

    if-eqz v1, :cond_5

    sget-object v1, LSJ0;->e:LSJ0;

    goto :goto_0

    :cond_5
    instance-of v1, p0, LGZ;

    if-eqz v1, :cond_6

    sget-object v1, LSJ0;->f:LSJ0;

    goto :goto_0

    :cond_6
    instance-of v1, p0, LDZ;

    if-eqz v1, :cond_7

    sget-object v1, LSJ0;->h:LSJ0;

    goto :goto_0

    :cond_7
    instance-of v1, p0, LKG1;

    if-eqz v1, :cond_8

    sget-object v1, LSJ0;->g:LSJ0;

    goto :goto_0

    :cond_8
    instance-of v1, p0, LFZ;

    if-eqz v1, :cond_17

    sget-object v1, LSJ0;->k:LSJ0;

    :goto_0
    invoke-virtual {v0}, LGf0;->c()V

    iget-object v2, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v2, LRJ0;

    invoke-static {v2, v1}, LRJ0;->k(LRJ0;LSJ0;)V

    invoke-interface {p0}, LzZ;->b()Lfh0;

    move-result-object v1

    sget-object v2, Lyb2;->m:Lyb2;

    const/4 v3, 0x0

    invoke-interface {v1, v3, v2}, Lfh0;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LXs2;

    sget-object v2, LMT;->a:LMT;

    if-eqz v1, :cond_9

    iget-object v1, v1, LXs2;->a:LNT;

    goto :goto_1

    :cond_9
    move-object v1, v2

    :goto_1
    invoke-static {v1}, LVs2;->c(LNT;)LKJ0;

    move-result-object v1

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v4, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v4, LRJ0;

    invoke-static {v4, v1}, LRJ0;->l(LRJ0;LKJ0;)V

    invoke-interface {p0}, LzZ;->b()Lfh0;

    move-result-object v1

    sget-object v4, Lyb2;->n:Lyb2;

    invoke-interface {v1, v3, v4}, Lfh0;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUj0;

    if-eqz v1, :cond_a

    iget-object v2, v1, LUj0;->a:LNT;

    :cond_a
    invoke-static {v2}, LVs2;->c(LNT;)LKJ0;

    move-result-object v1

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v2, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v2, LRJ0;

    invoke-static {v2, v1}, LRJ0;->m(LRJ0;LKJ0;)V

    invoke-interface {p0}, LzZ;->b()Lfh0;

    move-result-object v1

    sget-object v2, Lyb2;->k:Lyb2;

    invoke-interface {v1, v3, v2}, Lfh0;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v4, 0x1

    if-eqz v1, :cond_b

    move v1, v4

    goto :goto_2

    :cond_b
    move v1, v2

    :goto_2
    invoke-virtual {v0}, LGf0;->c()V

    iget-object v5, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v5, LRJ0;

    invoke-static {v5, v1}, LRJ0;->r(LRJ0;Z)V

    invoke-interface {p0}, LzZ;->b()Lfh0;

    move-result-object v1

    sget-object v5, Lyb2;->l:Lyb2;

    invoke-interface {v1, v3, v5}, Lfh0;->foldIn(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_c

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v1, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v1, LRJ0;

    invoke-static {v1}, LRJ0;->q(LRJ0;)V

    :cond_c
    instance-of v1, p0, LDZ;

    if-eqz v1, :cond_11

    move-object v1, p0

    check-cast v1, LDZ;

    iget v3, v1, LDZ;->d:I

    if-ne v3, v4, :cond_d

    sget-object v3, LJJ0;->b:LJJ0;

    goto :goto_3

    :cond_d
    if-nez v3, :cond_e

    sget-object v3, LJJ0;->c:LJJ0;

    goto :goto_3

    :cond_e
    const/4 v5, 0x2

    if-ne v3, v5, :cond_10

    sget-object v3, LJJ0;->d:LJJ0;

    :goto_3
    invoke-virtual {v0}, LGf0;->c()V

    iget-object v5, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v5, LRJ0;

    invoke-static {v5, v3}, LRJ0;->p(LRJ0;LJJ0;)V

    invoke-static {v1}, LHP;->C(LDZ;)Z

    move-result v3

    xor-int/2addr v3, v4

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v5, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v5, LRJ0;

    invoke-static {v5, v3}, LRJ0;->t(LRJ0;Z)V

    iget-object v1, v1, LDZ;->c:LWb2;

    if-eqz v1, :cond_f

    move v2, v4

    :cond_f
    invoke-virtual {v0}, LGf0;->c()V

    iget-object v1, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v1, LRJ0;

    invoke-static {v1, v2}, LRJ0;->u(LRJ0;Z)V

    goto/16 :goto_4

    :cond_10
    new-instance p0, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Unknown content scale "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, v1, LDZ;->d:I

    invoke-static {v1}, LbF;->a(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_11
    instance-of v1, p0, LBZ;

    if-eqz v1, :cond_12

    move-object v1, p0

    check-cast v1, LBZ;

    iget v1, v1, LBZ;->e:I

    invoke-static {v1}, LVs2;->e(I)LLJ0;

    move-result-object v1

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v2, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v2, LRJ0;

    invoke-static {v2, v1}, LRJ0;->n(LRJ0;LLJ0;)V

    goto :goto_4

    :cond_12
    instance-of v1, p0, LEZ;

    if-eqz v1, :cond_13

    move-object v1, p0

    check-cast v1, LEZ;

    iget v1, v1, LEZ;->e:I

    invoke-static {v1}, LVs2;->d(I)LTJ0;

    move-result-object v1

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v2, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v2, LRJ0;

    invoke-static {v2, v1}, LRJ0;->o(LRJ0;LTJ0;)V

    goto :goto_4

    :cond_13
    instance-of v1, p0, LAZ;

    if-eqz v1, :cond_14

    move-object v1, p0

    check-cast v1, LAZ;

    iget-object v2, v1, LAZ;->d:Lo7;

    iget v2, v2, Lo7;->a:I

    invoke-static {v2}, LVs2;->e(I)LLJ0;

    move-result-object v2

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v3, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v3, LRJ0;

    invoke-static {v3, v2}, LRJ0;->n(LRJ0;LLJ0;)V

    iget-object v1, v1, LAZ;->d:Lo7;

    iget v1, v1, Lo7;->b:I

    invoke-static {v1}, LVs2;->d(I)LTJ0;

    move-result-object v1

    invoke-virtual {v0}, LGf0;->c()V

    iget-object v2, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast v2, LRJ0;

    invoke-static {v2, v1}, LRJ0;->o(LRJ0;LTJ0;)V

    :cond_14
    :goto_4
    instance-of v1, p0, LIZ;

    if-eqz v1, :cond_16

    check-cast p0, LIZ;

    iget-object p0, p0, LIZ;->b:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_5
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_15

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LzZ;

    invoke-static {v2}, LVs2;->b(LzZ;)LRJ0;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_15
    invoke-virtual {v0}, LGf0;->c()V

    iget-object p0, v0, LGf0;->b:Landroidx/glance/appwidget/protobuf/e;

    check-cast p0, LRJ0;

    invoke-static {p0, v1}, LRJ0;->s(LRJ0;Ljava/util/ArrayList;)V

    :cond_16
    invoke-virtual {v0}, LGf0;->a()Landroidx/glance/appwidget/protobuf/e;

    move-result-object p0

    check-cast p0, LRJ0;

    return-object p0

    :cond_17
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unknown element type "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final c(LNT;)LKJ0;
    .locals 2

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    sget-object v0, LUs2;->a:LUs2;

    invoke-virtual {v0, p0}, LUs2;->a(LNT;)LKJ0;

    move-result-object p0

    return-object p0

    :cond_0
    sget-object v0, LWJ0;->a:Ljava/lang/Object;

    instance-of v0, p0, LJT;

    if-eqz v0, :cond_1

    sget-object p0, LKJ0;->b:LKJ0;

    return-object p0

    :cond_1
    instance-of v0, p0, LMT;

    if-eqz v0, :cond_2

    sget-object p0, LKJ0;->c:LKJ0;

    return-object p0

    :cond_2
    instance-of v0, p0, LLT;

    if-eqz v0, :cond_3

    sget-object p0, LKJ0;->d:LKJ0;

    return-object p0

    :cond_3
    instance-of p0, p0, LKT;

    if-eqz p0, :cond_4

    sget-object p0, LKJ0;->e:LKJ0;

    return-object p0

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "After resolution, no other type should be present"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final d(I)LTJ0;
    .locals 3

    if-nez p0, :cond_0

    sget-object p0, LTJ0;->b:LTJ0;

    return-object p0

    :cond_0
    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    sget-object p0, LTJ0;->c:LTJ0;

    return-object p0

    :cond_1
    const/4 v0, 0x2

    if-ne p0, v0, :cond_2

    sget-object p0, LTJ0;->d:LTJ0;

    return-object p0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "unknown vertical alignment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lm7;->b(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static final e(I)LLJ0;
    .locals 3

    if-nez p0, :cond_0

    sget-object p0, LLJ0;->b:LLJ0;

    return-object p0

    :cond_0
    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    sget-object p0, LLJ0;->c:LLJ0;

    return-object p0

    :cond_1
    const/4 v0, 0x2

    if-ne p0, v0, :cond_2

    sget-object p0, LLJ0;->d:LLJ0;

    return-object p0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "unknown horizontal alignment "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p0}, Lk7;->b(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
