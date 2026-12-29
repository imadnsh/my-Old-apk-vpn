.class public abstract Lym;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX;
.implements Lum;
.implements LYF0;


# instance fields
.field public A:F

.field public B:Landroid/graphics/BlurMaskFilter;

.field public C:LCI0;

.field public final a:Landroid/graphics/Path;

.field public final b:Landroid/graphics/Matrix;

.field public final c:Landroid/graphics/Matrix;

.field public final d:LCI0;

.field public final e:LCI0;

.field public final f:LCI0;

.field public final g:LCI0;

.field public final h:LCI0;

.field public final i:Landroid/graphics/RectF;

.field public final j:Landroid/graphics/RectF;

.field public final k:Landroid/graphics/RectF;

.field public final l:Landroid/graphics/RectF;

.field public final m:Landroid/graphics/RectF;

.field public final n:Landroid/graphics/Matrix;

.field public final o:LIU0;

.field public final p:LKI0;

.field public final q:LjU;

.field public final r:Ls90;

.field public s:Lym;

.field public t:Lym;

.field public u:Ljava/util/List;

.field public final v:Ljava/util/ArrayList;

.field public final w:LFd2;

.field public x:Z

.field public y:Z

.field public z:LCI0;


# direct methods
.method public constructor <init>(LIU0;LKI0;)V
    .locals 7

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lym;->a:Landroid/graphics/Path;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lym;->b:Landroid/graphics/Matrix;

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lym;->c:Landroid/graphics/Matrix;

    new-instance v0, LCI0;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, LCI0;-><init>(II)V

    iput-object v0, p0, Lym;->d:LCI0;

    new-instance v0, LCI0;

    sget-object v1, Landroid/graphics/PorterDuff$Mode;->DST_IN:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v0, v1}, LCI0;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    iput-object v0, p0, Lym;->e:LCI0;

    new-instance v0, LCI0;

    sget-object v3, Landroid/graphics/PorterDuff$Mode;->DST_OUT:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v0, v3}, LCI0;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    iput-object v0, p0, Lym;->f:LCI0;

    new-instance v0, LCI0;

    const/4 v4, 0x0

    invoke-direct {v0, v2, v4}, LCI0;-><init>(II)V

    iput-object v0, p0, Lym;->g:LCI0;

    new-instance v4, LCI0;

    sget-object v5, Landroid/graphics/PorterDuff$Mode;->CLEAR:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v4}, LCI0;-><init>()V

    new-instance v6, Landroid/graphics/PorterDuffXfermode;

    invoke-direct {v6, v5}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v4, v6}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    iput-object v4, p0, Lym;->h:LCI0;

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, p0, Lym;->i:Landroid/graphics/RectF;

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, p0, Lym;->j:Landroid/graphics/RectF;

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, p0, Lym;->k:Landroid/graphics/RectF;

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, p0, Lym;->l:Landroid/graphics/RectF;

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, p0, Lym;->m:Landroid/graphics/RectF;

    new-instance v4, Landroid/graphics/Matrix;

    invoke-direct {v4}, Landroid/graphics/Matrix;-><init>()V

    iput-object v4, p0, Lym;->n:Landroid/graphics/Matrix;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iput-object v4, p0, Lym;->v:Ljava/util/ArrayList;

    iput-boolean v2, p0, Lym;->x:Z

    const/4 v4, 0x0

    iput v4, p0, Lym;->A:F

    iput-object p1, p0, Lym;->o:LIU0;

    iput-object p2, p0, Lym;->p:LKI0;

    iget-object p1, p2, LKI0;->h:Ljava/util/List;

    iget v4, p2, LKI0;->u:I

    const/4 v5, 0x3

    if-ne v4, v5, :cond_0

    new-instance v1, Landroid/graphics/PorterDuffXfermode;

    invoke-direct {v1, v3}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    goto :goto_0

    :cond_0
    new-instance v3, Landroid/graphics/PorterDuffXfermode;

    invoke-direct {v3, v1}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    invoke-virtual {v0, v3}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    :goto_0
    iget-object p2, p2, LKI0;->i:LTb;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LFd2;

    invoke-direct {v0, p2}, LFd2;-><init>(LTb;)V

    iput-object v0, p0, Lym;->w:LFd2;

    invoke-virtual {v0, p0}, LFd2;->b(Lum;)V

    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_2

    new-instance p2, LjU;

    invoke-direct {p2, p1}, LjU;-><init>(Ljava/util/List;)V

    iput-object p2, p0, Lym;->q:LjU;

    iget-object p1, p2, LjU;->b:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lxm;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, Lym;->q:LjU;

    iget-object p1, p1, LjU;->c:Ljava/lang/Object;

    check-cast p1, Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lxm;

    invoke-virtual {p0, p2}, Lym;->f(Lxm;)V

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    goto :goto_2

    :cond_2
    iget-object p1, p0, Lym;->p:LKI0;

    iget-object p2, p1, LKI0;->t:Ljava/util/List;

    invoke-interface {p2}, Ljava/util/List;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_5

    new-instance p2, Ls90;

    iget-object p1, p1, LKI0;->t:Ljava/util/List;

    invoke-direct {p2, p1}, Lxm;-><init>(Ljava/util/List;)V

    iput-object p2, p0, Lym;->r:Ls90;

    iput-boolean v2, p2, Lxm;->b:Z

    new-instance p1, LEd2;

    const/4 v0, 0x3

    invoke-direct {p1, p0, v0}, LEd2;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, p1}, Lxm;->a(Lum;)V

    iget-object p1, p0, Lym;->r:Ls90;

    invoke-virtual {p1}, Lxm;->e()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    const/high16 p2, 0x3f800000    # 1.0f

    cmpl-float p1, p1, p2

    if-nez p1, :cond_3

    goto :goto_3

    :cond_3
    const/4 v2, 0x0

    :goto_3
    iget-boolean p1, p0, Lym;->x:Z

    if-eq v2, p1, :cond_4

    iput-boolean v2, p0, Lym;->x:Z

    iget-object p1, p0, Lym;->o:LIU0;

    invoke-virtual {p1}, LIU0;->invalidateSelf()V

    :cond_4
    iget-object p1, p0, Lym;->r:Ls90;

    invoke-virtual {p0, p1}, Lym;->f(Lxm;)V

    return-void

    :cond_5
    iget-boolean p1, p0, Lym;->x:Z

    if-eq v2, p1, :cond_6

    iput-boolean v2, p0, Lym;->x:Z

    iget-object p1, p0, Lym;->o:LIU0;

    invoke-virtual {p1}, LIU0;->invalidateSelf()V

    :cond_6
    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, Lym;->o:LIU0;

    invoke-virtual {v0}, LIU0;->invalidateSelf()V

    return-void
.end method

.method public final b(Ljava/util/List;Ljava/util/List;)V
    .locals 0

    return-void
.end method

.method public final c(LXF0;ILjava/util/ArrayList;LXF0;)V
    .locals 4

    iget-object v0, p0, Lym;->s:Lym;

    iget-object v1, p0, Lym;->p:LKI0;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lym;->p:LKI0;

    iget-object v0, v0, LKI0;->c:Ljava/lang/String;

    new-instance v2, LXF0;

    invoke-direct {v2, p4}, LXF0;-><init>(LXF0;)V

    iget-object v3, v2, LXF0;->a:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lym;->s:Lym;

    iget-object v0, v0, Lym;->p:LKI0;

    iget-object v0, v0, LKI0;->c:Ljava/lang/String;

    invoke-virtual {p1, p2, v0}, LXF0;->a(ILjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lym;->s:Lym;

    new-instance v3, LXF0;

    invoke-direct {v3, v2}, LXF0;-><init>(LXF0;)V

    iput-object v0, v3, LXF0;->b:LYF0;

    invoke-virtual {p3, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    iget-object v0, p0, Lym;->s:Lym;

    iget-object v0, v0, Lym;->p:LKI0;

    iget-object v0, v0, LKI0;->c:Ljava/lang/String;

    invoke-virtual {p1, p2, v0}, LXF0;->c(ILjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, v1, LKI0;->c:Ljava/lang/String;

    invoke-virtual {p1, p2, v0}, LXF0;->d(ILjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lym;->s:Lym;

    iget-object v0, v0, Lym;->p:LKI0;

    iget-object v0, v0, LKI0;->c:Ljava/lang/String;

    invoke-virtual {p1, p2, v0}, LXF0;->b(ILjava/lang/String;)I

    move-result v0

    add-int/2addr v0, p2

    iget-object v3, p0, Lym;->s:Lym;

    invoke-virtual {v3, p1, v0, p3, v2}, Lym;->p(LXF0;ILjava/util/ArrayList;LXF0;)V

    :cond_1
    iget-object v0, v1, LKI0;->c:Ljava/lang/String;

    iget-object v1, v1, LKI0;->c:Ljava/lang/String;

    invoke-virtual {p1, p2, v0}, LXF0;->c(ILjava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    const-string v0, "__container"

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    new-instance v0, LXF0;

    invoke-direct {v0, p4}, LXF0;-><init>(LXF0;)V

    iget-object p4, v0, LXF0;->a:Ljava/util/List;

    invoke-interface {p4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-virtual {p1, p2, v1}, LXF0;->a(ILjava/lang/String;)Z

    move-result p4

    if-eqz p4, :cond_3

    new-instance p4, LXF0;

    invoke-direct {p4, v0}, LXF0;-><init>(LXF0;)V

    iput-object p0, p4, LXF0;->b:LYF0;

    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    move-object p4, v0

    :cond_4
    invoke-virtual {p1, p2, v1}, LXF0;->d(ILjava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1, p2, v1}, LXF0;->b(ILjava/lang/String;)I

    move-result v0

    add-int/2addr v0, p2

    invoke-virtual {p0, p1, v0, p3, p4}, Lym;->p(LXF0;ILjava/util/ArrayList;LXF0;)V

    :cond_5
    :goto_0
    return-void
.end method

.method public e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    iget-object p1, p0, Lym;->i:Landroid/graphics/RectF;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, v0, v0, v0}, Landroid/graphics/RectF;->set(FFFF)V

    invoke-virtual {p0}, Lym;->i()V

    iget-object p1, p0, Lym;->n:Landroid/graphics/Matrix;

    invoke-virtual {p1, p2}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    if-eqz p3, :cond_1

    iget-object p2, p0, Lym;->u:Ljava/util/List;

    if-eqz p2, :cond_0

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result p2

    add-int/lit8 p2, p2, -0x1

    :goto_0
    if-ltz p2, :cond_1

    iget-object p3, p0, Lym;->u:Ljava/util/List;

    invoke-interface {p3, p2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lym;

    iget-object p3, p3, Lym;->w:LFd2;

    invoke-virtual {p3}, LFd2;->e()Landroid/graphics/Matrix;

    move-result-object p3

    invoke-virtual {p1, p3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    add-int/lit8 p2, p2, -0x1

    goto :goto_0

    :cond_0
    iget-object p2, p0, Lym;->t:Lym;

    if-eqz p2, :cond_1

    iget-object p2, p2, Lym;->w:LFd2;

    invoke-virtual {p2}, LFd2;->e()Landroid/graphics/Matrix;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    :cond_1
    iget-object p2, p0, Lym;->w:LFd2;

    invoke-virtual {p2}, LFd2;->e()Landroid/graphics/Matrix;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    return-void
.end method

.method public final f(Lxm;)V
    .locals 1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lym;->v:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public g(LHw0;Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lym;->w:LFd2;

    invoke-virtual {v0, p1, p2}, LFd2;->c(LHw0;Ljava/lang/Object;)Z

    return-void
.end method

.method public final h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v7, p2

    move/from16 v8, p3

    move-object/from16 v9, p4

    iget-boolean v2, v0, Lym;->x:Z

    if-eqz v2, :cond_2c

    iget-object v2, v0, Lym;->p:LKI0;

    iget-boolean v3, v2, LKI0;->v:Z

    iget v4, v2, LKI0;->y:I

    if-eqz v3, :cond_0

    goto/16 :goto_13

    :cond_0
    invoke-virtual {v0}, Lym;->i()V

    iget-object v10, v0, Lym;->b:Landroid/graphics/Matrix;

    invoke-virtual {v10}, Landroid/graphics/Matrix;->reset()V

    invoke-virtual {v10, v7}, Landroid/graphics/Matrix;->set(Landroid/graphics/Matrix;)V

    iget-object v3, v0, Lym;->u:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    const/4 v11, 0x1

    sub-int/2addr v3, v11

    :goto_0
    if-ltz v3, :cond_1

    iget-object v5, v0, Lym;->u:Ljava/util/List;

    invoke-interface {v5, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lym;

    iget-object v5, v5, Lym;->w:LFd2;

    invoke-virtual {v5}, LFd2;->e()Landroid/graphics/Matrix;

    move-result-object v5

    invoke-virtual {v10, v5}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    add-int/lit8 v3, v3, -0x1

    goto :goto_0

    :cond_1
    iget-object v3, v0, Lym;->w:LFd2;

    iget-object v5, v3, LFd2;->p:Lxm;

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Lxm;->e()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    goto :goto_1

    :cond_2
    const/16 v5, 0x64

    :goto_1
    int-to-float v6, v8

    const/high16 v12, 0x437f0000    # 255.0f

    div-float/2addr v6, v12

    int-to-float v5, v5

    mul-float/2addr v6, v5

    const/high16 v5, 0x42c80000    # 100.0f

    div-float/2addr v6, v5

    mul-float/2addr v6, v12

    float-to-int v12, v6

    iget-object v5, v0, Lym;->s:Lym;

    if-eqz v5, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v0}, Lym;->m()Z

    move-result v5

    if-nez v5, :cond_4

    if-ne v4, v11, :cond_4

    invoke-virtual {v3}, LFd2;->e()Landroid/graphics/Matrix;

    move-result-object v2

    invoke-virtual {v10, v2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    invoke-virtual {v0, v1, v10, v12, v9}, Lym;->k(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    invoke-virtual {v0}, Lym;->n()V

    return-void

    :cond_4
    :goto_2
    iget-object v13, v0, Lym;->i:Landroid/graphics/RectF;

    const/4 v14, 0x0

    invoke-virtual {v0, v13, v10, v14}, Lym;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    iget-object v5, v0, Lym;->s:Lym;

    const/4 v15, 0x3

    const/4 v6, 0x0

    if-eqz v5, :cond_6

    iget v2, v2, LKI0;->u:I

    if-ne v2, v15, :cond_5

    goto :goto_3

    :cond_5
    iget-object v2, v0, Lym;->l:Landroid/graphics/RectF;

    invoke-virtual {v2, v6, v6, v6, v6}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object v5, v0, Lym;->s:Lym;

    invoke-virtual {v5, v2, v7, v11}, Lym;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    invoke-virtual {v13, v2}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    move-result v2

    if-nez v2, :cond_6

    invoke-virtual {v13, v6, v6, v6, v6}, Landroid/graphics/RectF;->set(FFFF)V

    :cond_6
    :goto_3
    invoke-virtual {v3}, LFd2;->e()Landroid/graphics/Matrix;

    move-result-object v2

    invoke-virtual {v10, v2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    iget-object v2, v0, Lym;->k:Landroid/graphics/RectF;

    invoke-virtual {v2, v6, v6, v6, v6}, Landroid/graphics/RectF;->set(FFFF)V

    invoke-virtual {v0}, Lym;->m()Z

    move-result v3

    iget-object v5, v0, Lym;->q:LjU;

    iget-object v6, v0, Lym;->a:Landroid/graphics/Path;

    if-nez v3, :cond_9

    :cond_7
    :goto_4
    move-object/from16 v18, v5

    move-object/from16 v19, v6

    :cond_8
    const/4 v2, 0x0

    goto/16 :goto_9

    :cond_9
    iget-object v3, v5, LjU;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    const/4 v15, 0x0

    :goto_5
    if-ge v15, v3, :cond_e

    iget-object v14, v5, LjU;->d:Ljava/lang/Object;

    check-cast v14, Ljava/util/List;

    invoke-interface {v14, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LiW0;

    iget-object v11, v5, LjU;->b:Ljava/lang/Object;

    check-cast v11, Ljava/util/ArrayList;

    invoke-virtual {v11, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lxm;

    invoke-virtual {v11}, Lxm;->e()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/graphics/Path;

    if-nez v11, :cond_a

    move/from16 v17, v3

    :goto_6
    move-object/from16 v18, v5

    move-object/from16 v19, v6

    goto :goto_8

    :cond_a
    invoke-virtual {v6, v11}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    invoke-virtual {v6, v10}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    iget v11, v14, LiW0;->a:I

    invoke-static {v11}, LLz;->A(I)I

    move-result v11

    move/from16 v17, v3

    if-eqz v11, :cond_b

    const/4 v3, 0x1

    if-eq v11, v3, :cond_7

    const/4 v3, 0x2

    if-eq v11, v3, :cond_b

    const/4 v3, 0x3

    if-eq v11, v3, :cond_7

    goto :goto_7

    :cond_b
    iget-boolean v3, v14, LiW0;->d:Z

    if-eqz v3, :cond_c

    goto :goto_4

    :cond_c
    :goto_7
    iget-object v3, v0, Lym;->m:Landroid/graphics/RectF;

    const/4 v11, 0x0

    invoke-virtual {v6, v3, v11}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    if-nez v15, :cond_d

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/RectF;)V

    goto :goto_6

    :cond_d
    iget v14, v2, Landroid/graphics/RectF;->left:F

    iget v11, v3, Landroid/graphics/RectF;->left:F

    invoke-static {v14, v11}, Ljava/lang/Math;->min(FF)F

    move-result v11

    iget v14, v2, Landroid/graphics/RectF;->top:F

    move-object/from16 v18, v5

    iget v5, v3, Landroid/graphics/RectF;->top:F

    invoke-static {v14, v5}, Ljava/lang/Math;->min(FF)F

    move-result v5

    iget v14, v2, Landroid/graphics/RectF;->right:F

    move-object/from16 v19, v6

    iget v6, v3, Landroid/graphics/RectF;->right:F

    invoke-static {v14, v6}, Ljava/lang/Math;->max(FF)F

    move-result v6

    iget v14, v2, Landroid/graphics/RectF;->bottom:F

    iget v3, v3, Landroid/graphics/RectF;->bottom:F

    invoke-static {v14, v3}, Ljava/lang/Math;->max(FF)F

    move-result v3

    invoke-virtual {v2, v11, v5, v6, v3}, Landroid/graphics/RectF;->set(FFFF)V

    :goto_8
    add-int/lit8 v15, v15, 0x1

    move/from16 v3, v17

    move-object/from16 v5, v18

    move-object/from16 v6, v19

    const/4 v11, 0x1

    goto/16 :goto_5

    :cond_e
    move-object/from16 v18, v5

    move-object/from16 v19, v6

    invoke-virtual {v13, v2}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    move-result v2

    if-nez v2, :cond_8

    const/4 v2, 0x0

    invoke-virtual {v13, v2, v2, v2, v2}, Landroid/graphics/RectF;->set(FFFF)V

    :goto_9
    invoke-virtual {v1}, Landroid/graphics/Canvas;->getWidth()I

    move-result v3

    int-to-float v3, v3

    invoke-virtual {v1}, Landroid/graphics/Canvas;->getHeight()I

    move-result v5

    int-to-float v5, v5

    iget-object v6, v0, Lym;->j:Landroid/graphics/RectF;

    invoke-virtual {v6, v2, v2, v3, v5}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object v3, v0, Lym;->c:Landroid/graphics/Matrix;

    invoke-virtual {v1, v3}, Landroid/graphics/Canvas;->getMatrix(Landroid/graphics/Matrix;)V

    invoke-virtual {v3}, Landroid/graphics/Matrix;->isIdentity()Z

    move-result v5

    if-nez v5, :cond_f

    invoke-virtual {v3, v3}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    invoke-virtual {v3, v6}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    :cond_f
    invoke-virtual {v13, v6}, Landroid/graphics/RectF;->intersect(Landroid/graphics/RectF;)Z

    move-result v3

    if-nez v3, :cond_10

    invoke-virtual {v13, v2, v2, v2, v2}, Landroid/graphics/RectF;->set(FFFF)V

    :cond_10
    invoke-virtual {v13}, Landroid/graphics/RectF;->width()F

    move-result v2

    const/high16 v3, 0x3f800000    # 1.0f

    cmpl-float v2, v2, v3

    if-ltz v2, :cond_2a

    invoke-virtual {v13}, Landroid/graphics/RectF;->height()F

    move-result v2

    cmpl-float v2, v2, v3

    if-ltz v2, :cond_2a

    iget-object v11, v0, Lym;->d:LCI0;

    const/16 v14, 0xff

    invoke-virtual {v11, v14}, LCI0;->setAlpha(I)V

    invoke-static {v4}, LLz;->A(I)I

    move-result v2

    const/4 v15, 0x4

    const/16 v5, 0x1d

    const/4 v6, 0x1

    if-eq v2, v6, :cond_15

    const/4 v6, 0x2

    if-eq v2, v6, :cond_14

    const/16 v6, 0x10

    move/from16 v16, v3

    const/4 v3, 0x3

    if-eq v2, v3, :cond_17

    if-eq v2, v15, :cond_13

    const/4 v3, 0x5

    if-eq v2, v3, :cond_12

    if-eq v2, v6, :cond_11

    const/4 v6, 0x0

    goto :goto_a

    :cond_11
    const/16 v6, 0xd

    goto :goto_a

    :cond_12
    const/16 v6, 0x12

    goto :goto_a

    :cond_13
    const/16 v6, 0x11

    goto :goto_a

    :cond_14
    move/from16 v16, v3

    const/16 v6, 0xf

    goto :goto_a

    :cond_15
    move/from16 v16, v3

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v2, v5, :cond_16

    const/16 v6, 0x19

    goto :goto_a

    :cond_16
    const/16 v6, 0xe

    :cond_17
    :goto_a
    invoke-static {v6, v11}, Lgl1;->a(ILCI0;)V

    sget-object v2, Ljl2;->a:Landroid/graphics/Matrix;

    invoke-virtual {v1, v13, v11}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    const/4 v3, 0x2

    if-eq v4, v3, :cond_19

    invoke-virtual/range {p0 .. p1}, Lym;->j(Landroid/graphics/Canvas;)V

    :cond_18
    move-object/from16 v14, v18

    move-object/from16 v20, v19

    goto :goto_b

    :cond_19
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    if-ge v2, v5, :cond_18

    iget-object v2, v0, Lym;->C:LCI0;

    if-nez v2, :cond_1a

    new-instance v2, LCI0;

    invoke-direct {v2}, LCI0;-><init>()V

    iput-object v2, v0, Lym;->C:LCI0;

    const/4 v3, -0x1

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    :cond_1a
    iget v2, v13, Landroid/graphics/RectF;->left:F

    sub-float v2, v2, v16

    iget v3, v13, Landroid/graphics/RectF;->top:F

    sub-float v3, v3, v16

    iget v4, v13, Landroid/graphics/RectF;->right:F

    add-float v4, v4, v16

    iget v5, v13, Landroid/graphics/RectF;->bottom:F

    add-float v5, v5, v16

    iget-object v6, v0, Lym;->C:LCI0;

    move-object/from16 v14, v18

    move-object/from16 v20, v19

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :goto_b
    invoke-virtual {v0, v1, v10, v12, v9}, Lym;->k(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    invoke-virtual {v0}, Lym;->m()Z

    move-result v2

    if-eqz v2, :cond_28

    iget-object v2, v0, Lym;->e:LCI0;

    invoke-virtual {v1, v13, v2}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1c

    if-ge v3, v4, :cond_1b

    invoke-virtual/range {p0 .. p1}, Lym;->j(Landroid/graphics/Canvas;)V

    :cond_1b
    const/4 v3, 0x0

    :goto_c
    iget-object v4, v14, LjU;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    iget-object v5, v14, LjU;->b:Ljava/lang/Object;

    check-cast v5, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    if-ge v3, v6, :cond_27

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LiW0;

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lxm;

    iget-object v12, v14, LjU;->c:Ljava/lang/Object;

    check-cast v12, Ljava/util/ArrayList;

    invoke-virtual {v12, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lxm;

    iget v15, v6, LiW0;->a:I

    iget-boolean v6, v6, LiW0;->d:Z

    invoke-static {v15}, LLz;->A(I)I

    move-result v15

    move/from16 v18, v3

    iget-object v3, v0, Lym;->f:LCI0;

    const v19, 0x40233333    # 2.55f

    if-eqz v15, :cond_25

    move-object/from16 p4, v5

    const/4 v5, 0x1

    if-eq v15, v5, :cond_22

    const/4 v5, 0x2

    if-eq v15, v5, :cond_20

    const/4 v5, 0x3

    if-eq v15, v5, :cond_1c

    move-object/from16 v4, v20

    const/16 v5, 0xff

    const/4 v15, 0x4

    goto/16 :goto_12

    :cond_1c
    invoke-virtual/range {p4 .. p4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1d

    const/4 v15, 0x4

    goto :goto_e

    :cond_1d
    const/4 v3, 0x0

    :goto_d
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    if-ge v3, v6, :cond_1f

    invoke-interface {v4, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LiW0;

    iget v6, v6, LiW0;->a:I

    const/4 v15, 0x4

    if-eq v6, v15, :cond_1e

    :goto_e
    move-object/from16 v4, v20

    :goto_f
    const/16 v5, 0xff

    goto/16 :goto_12

    :cond_1e
    add-int/lit8 v3, v3, 0x1

    goto :goto_d

    :cond_1f
    const/16 v3, 0xff

    const/4 v15, 0x4

    invoke-virtual {v11, v3}, LCI0;->setAlpha(I)V

    invoke-virtual {v1, v13, v11}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    goto :goto_e

    :cond_20
    const/4 v5, 0x3

    const/4 v15, 0x4

    if-eqz v6, :cond_21

    sget-object v4, Ljl2;->a:Landroid/graphics/Matrix;

    invoke-virtual {v1, v13, v2}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    invoke-virtual {v1, v13, v11}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    invoke-virtual {v12}, Lxm;->e()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    int-to-float v4, v4

    mul-float v4, v4, v19

    float-to-int v4, v4

    invoke-virtual {v3, v4}, LCI0;->setAlpha(I)V

    invoke-virtual {v9}, Lxm;->e()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Path;

    move-object/from16 v6, v20

    invoke-virtual {v6, v4}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    invoke-virtual {v6, v10}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    invoke-virtual {v1, v6, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    :goto_10
    move-object v4, v6

    goto :goto_f

    :cond_21
    move-object/from16 v6, v20

    sget-object v3, Ljl2;->a:Landroid/graphics/Matrix;

    invoke-virtual {v1, v13, v2}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    invoke-virtual {v9}, Lxm;->e()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/Path;

    invoke-virtual {v6, v3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    invoke-virtual {v6, v10}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    invoke-virtual {v12}, Lxm;->e()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    int-to-float v3, v3

    mul-float v3, v3, v19

    float-to-int v3, v3

    invoke-virtual {v11, v3}, LCI0;->setAlpha(I)V

    invoke-virtual {v1, v6, v11}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_10

    :cond_22
    move-object/from16 v4, v20

    const/4 v5, 0x3

    const/4 v15, 0x4

    if-nez v18, :cond_23

    const/high16 v5, -0x1000000

    invoke-virtual {v11, v5}, Landroid/graphics/Paint;->setColor(I)V

    const/16 v5, 0xff

    invoke-virtual {v11, v5}, LCI0;->setAlpha(I)V

    invoke-virtual {v1, v13, v11}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    goto :goto_11

    :cond_23
    const/16 v5, 0xff

    :goto_11
    if-eqz v6, :cond_24

    sget-object v6, Ljl2;->a:Landroid/graphics/Matrix;

    invoke-virtual {v1, v13, v3}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    invoke-virtual {v1, v13, v11}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    invoke-virtual {v12}, Lxm;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    int-to-float v6, v6

    mul-float v6, v6, v19

    float-to-int v6, v6

    invoke-virtual {v3, v6}, LCI0;->setAlpha(I)V

    invoke-virtual {v9}, Lxm;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/graphics/Path;

    invoke-virtual {v4, v6}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    invoke-virtual {v4, v10}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    invoke-virtual {v1, v4, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_12

    :cond_24
    invoke-virtual {v9}, Lxm;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/graphics/Path;

    invoke-virtual {v4, v6}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    invoke-virtual {v4, v10}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    invoke-virtual {v1, v4, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto :goto_12

    :cond_25
    move-object/from16 v4, v20

    const/16 v5, 0xff

    const/4 v15, 0x4

    if-eqz v6, :cond_26

    sget-object v6, Ljl2;->a:Landroid/graphics/Matrix;

    invoke-virtual {v1, v13, v11}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    invoke-virtual {v1, v13, v11}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    invoke-virtual {v9}, Lxm;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/graphics/Path;

    invoke-virtual {v4, v6}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    invoke-virtual {v4, v10}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    invoke-virtual {v12}, Lxm;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    int-to-float v6, v6

    mul-float v6, v6, v19

    float-to-int v6, v6

    invoke-virtual {v11, v6}, LCI0;->setAlpha(I)V

    invoke-virtual {v1, v4, v3}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_12

    :cond_26
    invoke-virtual {v9}, Lxm;->e()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/Path;

    invoke-virtual {v4, v3}, Landroid/graphics/Path;->set(Landroid/graphics/Path;)V

    invoke-virtual {v4, v10}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    invoke-virtual {v12}, Lxm;->e()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    int-to-float v3, v3

    mul-float v3, v3, v19

    float-to-int v3, v3

    invoke-virtual {v11, v3}, LCI0;->setAlpha(I)V

    invoke-virtual {v1, v4, v11}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :goto_12
    add-int/lit8 v3, v18, 0x1

    move-object/from16 v20, v4

    goto/16 :goto_c

    :cond_27
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    :cond_28
    iget-object v2, v0, Lym;->s:Lym;

    if-eqz v2, :cond_29

    iget-object v2, v0, Lym;->g:LCI0;

    invoke-virtual {v1, v13, v2}, Landroid/graphics/Canvas;->saveLayer(Landroid/graphics/RectF;Landroid/graphics/Paint;)I

    invoke-virtual/range {p0 .. p1}, Lym;->j(Landroid/graphics/Canvas;)V

    iget-object v2, v0, Lym;->s:Lym;

    const/4 v3, 0x0

    invoke-virtual {v2, v1, v7, v8, v3}, Lym;->h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    :cond_29
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    :cond_2a
    iget-boolean v2, v0, Lym;->y:Z

    if-eqz v2, :cond_2b

    iget-object v2, v0, Lym;->z:LCI0;

    if-eqz v2, :cond_2b

    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v2, v0, Lym;->z:LCI0;

    const v3, -0x3d7fd

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v2, v0, Lym;->z:LCI0;

    const/high16 v3, 0x40800000    # 4.0f

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v2, v0, Lym;->z:LCI0;

    invoke-virtual {v1, v13, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    iget-object v2, v0, Lym;->z:LCI0;

    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v2, v0, Lym;->z:LCI0;

    const v3, 0x50ebebeb

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v2, v0, Lym;->z:LCI0;

    invoke-virtual {v1, v13, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    :cond_2b
    invoke-virtual {v0}, Lym;->n()V

    :cond_2c
    :goto_13
    return-void
.end method

.method public final i()V
    .locals 2

    iget-object v0, p0, Lym;->u:Ljava/util/List;

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Lym;->t:Lym;

    if-nez v0, :cond_1

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    iput-object v0, p0, Lym;->u:Ljava/util/List;

    return-void

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lym;->u:Ljava/util/List;

    iget-object v0, p0, Lym;->t:Lym;

    :goto_0
    if-eqz v0, :cond_2

    iget-object v1, p0, Lym;->u:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v0, v0, Lym;->t:Lym;

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method

.method public final j(Landroid/graphics/Canvas;)V
    .locals 9

    iget-object v0, p0, Lym;->i:Landroid/graphics/RectF;

    iget v1, v0, Landroid/graphics/RectF;->left:F

    const/high16 v2, 0x3f800000    # 1.0f

    sub-float v4, v1, v2

    iget v1, v0, Landroid/graphics/RectF;->top:F

    sub-float v5, v1, v2

    iget v1, v0, Landroid/graphics/RectF;->right:F

    add-float v6, v1, v2

    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    add-float v7, v0, v2

    iget-object v8, p0, Lym;->h:LCI0;

    move-object v3, p1

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    return-void
.end method

.method public abstract k(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V
.end method

.method public l()LxZ1;
    .locals 1

    iget-object v0, p0, Lym;->p:LKI0;

    iget-object v0, v0, LKI0;->w:LxZ1;

    return-object v0
.end method

.method public final m()Z
    .locals 1

    iget-object v0, p0, Lym;->q:LjU;

    if-eqz v0, :cond_0

    iget-object v0, v0, LjU;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final n()V
    .locals 5

    iget-object v0, p0, Lym;->o:LIU0;

    iget-object v0, v0, LIU0;->a:LuU0;

    iget-object v0, v0, LuU0;->a:LYm1;

    iget-object v1, p0, Lym;->p:LKI0;

    iget-object v1, v1, LKI0;->c:Ljava/lang/String;

    iget-object v2, v0, LYm1;->c:Ljava/util/HashMap;

    iget-boolean v3, v0, LYm1;->a:Z

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v2, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LhX0;

    if-nez v3, :cond_1

    new-instance v3, LhX0;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v2, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    iget v2, v3, LhX0;->a:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v3, LhX0;->a:I

    const v4, 0x7fffffff

    if-ne v2, v4, :cond_2

    div-int/lit8 v2, v2, 0x2

    iput v2, v3, LhX0;->a:I

    :cond_2
    const-string v2, "__container"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v0, v0, LYm1;->b:Lgi;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LWh;

    invoke-direct {v1, v0}, LWh;-><init>(Lgi;)V

    invoke-virtual {v1}, LWh;->hasNext()Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v1}, LWh;->next()Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0

    :cond_4
    :goto_0
    return-void
.end method

.method public final o(Lxm;)V
    .locals 1

    iget-object v0, p0, Lym;->v:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public p(LXF0;ILjava/util/ArrayList;LXF0;)V
    .locals 0

    return-void
.end method

.method public q(Z)V
    .locals 1

    if-eqz p1, :cond_0

    iget-object v0, p0, Lym;->z:LCI0;

    if-nez v0, :cond_0

    new-instance v0, LCI0;

    invoke-direct {v0}, LCI0;-><init>()V

    iput-object v0, p0, Lym;->z:LCI0;

    :cond_0
    iput-boolean p1, p0, Lym;->y:Z

    return-void
.end method

.method public r(F)V
    .locals 4

    iget-object v0, p0, Lym;->w:LFd2;

    iget-object v1, v0, LFd2;->p:Lxm;

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_0
    iget-object v1, v0, LFd2;->v:Lxm;

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_1
    iget-object v1, v0, LFd2;->w:Lxm;

    if-eqz v1, :cond_2

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_2
    iget-object v1, v0, LFd2;->l:Lxm;

    if-eqz v1, :cond_3

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_3
    iget-object v1, v0, LFd2;->m:Lxm;

    if-eqz v1, :cond_4

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_4
    iget-object v1, v0, LFd2;->n:Lxm;

    if-eqz v1, :cond_5

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_5
    iget-object v1, v0, LFd2;->o:Lxm;

    if-eqz v1, :cond_6

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_6
    iget-object v1, v0, LFd2;->q:Ls90;

    if-eqz v1, :cond_7

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_7
    iget-object v1, v0, LFd2;->r:Ls90;

    if-eqz v1, :cond_8

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_8
    iget-object v1, v0, LFd2;->s:Ls90;

    if-eqz v1, :cond_9

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_9
    iget-object v1, v0, LFd2;->t:Ls90;

    if-eqz v1, :cond_a

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_a
    iget-object v0, v0, LFd2;->u:Ls90;

    if-eqz v0, :cond_b

    invoke-virtual {v0, p1}, Lxm;->i(F)V

    :cond_b
    const/4 v0, 0x0

    iget-object v1, p0, Lym;->q:LjU;

    if-eqz v1, :cond_c

    iget-object v1, v1, LjU;->b:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    move v2, v0

    :goto_0
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_c

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lxm;

    invoke-virtual {v3, p1}, Lxm;->i(F)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_c
    iget-object v1, p0, Lym;->r:Ls90;

    if-eqz v1, :cond_d

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    :cond_d
    iget-object v1, p0, Lym;->s:Lym;

    if-eqz v1, :cond_e

    invoke-virtual {v1, p1}, Lym;->r(F)V

    :cond_e
    :goto_1
    iget-object v1, p0, Lym;->v:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-ge v0, v2, :cond_f

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lxm;

    invoke-virtual {v1, p1}, Lxm;->i(F)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_f
    return-void
.end method
