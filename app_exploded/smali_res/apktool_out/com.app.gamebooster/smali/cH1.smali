.class public final LcH1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX;
.implements Lnm1;
.implements LCi0;
.implements Lum;
.implements LZF0;


# instance fields
.field public final a:Landroid/graphics/Matrix;

.field public final b:Landroid/graphics/Path;

.field public final c:LIU0;

.field public final d:Lym;

.field public final e:Ljava/lang/String;

.field public final f:Z

.field public final g:Ls90;

.field public final h:Ls90;

.field public final i:LFd2;

.field public j:LME;


# direct methods
.method public constructor <init>(LIU0;Lym;LmE1;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, LcH1;->a:Landroid/graphics/Matrix;

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LcH1;->b:Landroid/graphics/Path;

    iput-object p1, p0, LcH1;->c:LIU0;

    iput-object p2, p0, LcH1;->d:Lym;

    iget-object p1, p3, LmE1;->b:Ljava/lang/String;

    iput-object p1, p0, LcH1;->e:Ljava/lang/String;

    iget-boolean p1, p3, LmE1;->d:Z

    iput-boolean p1, p0, LcH1;->f:Z

    iget-object p1, p3, LmE1;->c:LOb;

    invoke-virtual {p1}, LOb;->F0()Ls90;

    move-result-object p1

    iput-object p1, p0, LcH1;->g:Ls90;

    invoke-virtual {p2, p1}, Lym;->f(Lxm;)V

    invoke-virtual {p1, p0}, Lxm;->a(Lum;)V

    iget-object p1, p3, LmE1;->e:LVb;

    check-cast p1, LOb;

    invoke-virtual {p1}, LOb;->F0()Ls90;

    move-result-object p1

    iput-object p1, p0, LcH1;->h:Ls90;

    invoke-virtual {p2, p1}, Lym;->f(Lxm;)V

    invoke-virtual {p1, p0}, Lxm;->a(Lum;)V

    iget-object p1, p3, LmE1;->f:Ljava/lang/Object;

    check-cast p1, LTb;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p3, LFd2;

    invoke-direct {p3, p1}, LFd2;-><init>(LTb;)V

    iput-object p3, p0, LcH1;->i:LFd2;

    invoke-virtual {p3, p2}, LFd2;->a(Lym;)V

    invoke-virtual {p3, p0}, LFd2;->b(Lum;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, LcH1;->c:LIU0;

    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 1

    iget-object v0, p0, LcH1;->j:LME;

    invoke-virtual {v0, p1, p2}, LME;->b(Ljava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public final c(LXF0;ILjava/util/ArrayList;LXF0;)V
    .locals 3

    invoke-static {p1, p2, p3, p4, p0}, Lz01;->g(LXF0;ILjava/util/ArrayList;LXF0;LZF0;)V

    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LcH1;->j:LME;

    iget-object v1, v1, LME;->i:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, LcH1;->j:LME;

    iget-object v1, v1, LME;->i:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEE;

    instance-of v2, v1, LZF0;

    if-eqz v2, :cond_0

    check-cast v1, LZF0;

    invoke-static {p1, p2, p3, p4, v1}, Lz01;->g(LXF0;ILjava/util/ArrayList;LXF0;LZF0;)V

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final d()Landroid/graphics/Path;
    .locals 6

    iget-object v0, p0, LcH1;->j:LME;

    invoke-virtual {v0}, LME;->d()Landroid/graphics/Path;

    move-result-object v0

    iget-object v1, p0, LcH1;->b:Landroid/graphics/Path;

    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    iget-object v2, p0, LcH1;->g:Ls90;

    invoke-virtual {v2}, Lxm;->e()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    iget-object v3, p0, LcH1;->h:Ls90;

    invoke-virtual {v3}, Lxm;->e()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    float-to-int v2, v2

    add-int/lit8 v2, v2, -0x1

    :goto_0
    if-ltz v2, :cond_0

    int-to-float v4, v2

    add-float/2addr v4, v3

    iget-object v5, p0, LcH1;->i:LFd2;

    invoke-virtual {v5, v4}, LFd2;->f(F)Landroid/graphics/Matrix;

    move-result-object v4

    iget-object v5, p0, LcH1;->a:Landroid/graphics/Matrix;

    invoke-virtual {v5, v4}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    invoke-virtual {v1, v0, v5}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;Landroid/graphics/Matrix;)V

    add-int/lit8 v2, v2, -0x1

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    iget-object v0, p0, LcH1;->j:LME;

    invoke-virtual {v0, p1, p2, p3}, LME;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    return-void
.end method

.method public final f(Ljava/util/ListIterator;)V
    .locals 8

    iget-object v0, p0, LcH1;->j:LME;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v0

    if-eq v0, p0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :goto_1
    invoke-interface {p1}, Ljava/util/ListIterator;->hasPrevious()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/ListIterator;->previous()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEE;

    invoke-virtual {v6, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-interface {p1}, Ljava/util/ListIterator;->remove()V

    goto :goto_1

    :cond_2
    invoke-static {v6}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    new-instance v1, LME;

    iget-boolean v5, p0, LcH1;->f:Z

    const/4 v7, 0x0

    iget-object v2, p0, LcH1;->c:LIU0;

    iget-object v3, p0, LcH1;->d:Lym;

    const-string v4, "Repeater"

    invoke-direct/range {v1 .. v7}, LME;-><init>(LIU0;Lym;Ljava/lang/String;ZLjava/util/ArrayList;LTb;)V

    iput-object v1, p0, LcH1;->j:LME;

    return-void
.end method

.method public final g(LHw0;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, LcH1;->i:LFd2;

    invoke-virtual {v0, p1, p2}, LFd2;->c(LHw0;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, LNU0;->s:Ljava/lang/Float;

    if-ne p2, v0, :cond_1

    iget-object p2, p0, LcH1;->g:Ls90;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    return-void

    :cond_1
    sget-object v0, LNU0;->t:Ljava/lang/Float;

    if-ne p2, v0, :cond_2

    iget-object p2, p0, LcH1;->h:Ls90;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LcH1;->e:Ljava/lang/String;

    return-object v0
.end method

.method public final h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V
    .locals 9

    iget-object v0, p0, LcH1;->g:Ls90;

    invoke-virtual {v0}, Lxm;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    iget-object v1, p0, LcH1;->h:Ls90;

    invoke-virtual {v1}, Lxm;->e()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    iget-object v2, p0, LcH1;->i:LFd2;

    iget-object v3, v2, LFd2;->v:Lxm;

    invoke-virtual {v3}, Lxm;->e()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Float;

    invoke-virtual {v3}, Ljava/lang/Float;->floatValue()F

    move-result v3

    const/high16 v4, 0x42c80000    # 100.0f

    div-float/2addr v3, v4

    iget-object v5, v2, LFd2;->w:Lxm;

    invoke-virtual {v5}, Lxm;->e()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Float;

    invoke-virtual {v5}, Ljava/lang/Float;->floatValue()F

    move-result v5

    div-float/2addr v5, v4

    float-to-int v4, v0

    add-int/lit8 v4, v4, -0x1

    :goto_0
    if-ltz v4, :cond_0

    iget-object v6, p0, LcH1;->a:Landroid/graphics/Matrix;

    invoke-virtual {v6, p2}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    int-to-float v7, v4

    add-float v8, v7, v1

    invoke-virtual {v2, v8}, LFd2;->f(F)Landroid/graphics/Matrix;

    move-result-object v8

    invoke-virtual {v6, v8}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    int-to-float v8, p3

    div-float/2addr v7, v0

    invoke-static {v3, v5, v7}, Lz01;->f(FFF)F

    move-result v7

    mul-float/2addr v7, v8

    iget-object v8, p0, LcH1;->j:LME;

    float-to-int v7, v7

    invoke-virtual {v8, p1, v6, v7, p4}, LME;->h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    add-int/lit8 v4, v4, -0x1

    goto :goto_0

    :cond_0
    return-void
.end method
