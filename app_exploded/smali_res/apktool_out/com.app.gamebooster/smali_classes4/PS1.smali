.class public final LPS1;
.super Lym;
.source "SourceFile"


# instance fields
.field public final D:LME;

.field public final E:LMC;

.field public final F:LKX;


# direct methods
.method public constructor <init>(LIU0;LKI0;LMC;LuU0;)V
    .locals 2

    invoke-direct {p0, p1, p2}, Lym;-><init>(LIU0;LKI0;)V

    iput-object p3, p0, LPS1;->E:LMC;

    new-instance p3, LMS1;

    iget-object p2, p2, LKI0;->a:Ljava/util/List;

    const/4 v0, 0x0

    const-string v1, "__container"

    invoke-direct {p3, v1, p2, v0}, LMS1;-><init>(Ljava/lang/String;Ljava/util/List;Z)V

    new-instance p2, LME;

    invoke-direct {p2, p1, p0, p3, p4}, LME;-><init>(LIU0;Lym;LMS1;LuU0;)V

    iput-object p2, p0, LPS1;->D:LME;

    sget-object p1, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-virtual {p2, p1, p1}, LME;->b(Ljava/util/List;Ljava/util/List;)V

    iget-object p1, p0, Lym;->p:LKI0;

    iget-object p1, p1, LKI0;->x:LsN;

    if-eqz p1, :cond_0

    new-instance p2, LKX;

    invoke-direct {p2, p0, p0, p1}, LKX;-><init>(Lym;Lym;LsN;)V

    iput-object p2, p0, LPS1;->F:LKX;

    :cond_0
    return-void
.end method


# virtual methods
.method public final e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V
    .locals 1

    invoke-super {p0, p1, p2, p3}, Lym;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    iget-object p2, p0, LPS1;->D:LME;

    iget-object v0, p0, Lym;->n:Landroid/graphics/Matrix;

    invoke-virtual {p2, p1, v0, p3}, LME;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    return-void
.end method

.method public final g(LHw0;Ljava/lang/Object;)V
    .locals 2

    invoke-super {p0, p1, p2}, Lym;->g(LHw0;Ljava/lang/Object;)V

    sget-object v0, LNU0;->a:Landroid/graphics/PointF;

    const/4 v0, 0x5

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, LPS1;->F:LKX;

    if-ne p2, v0, :cond_0

    if-eqz v1, :cond_0

    iget-object p2, v1, LKX;->c:LEz;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    return-void

    :cond_0
    sget-object v0, LNU0;->E:Ljava/lang/Float;

    if-ne p2, v0, :cond_1

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1}, LKX;->c(LHw0;)V

    return-void

    :cond_1
    sget-object v0, LNU0;->F:Ljava/lang/Float;

    if-ne p2, v0, :cond_2

    if-eqz v1, :cond_2

    iget-object p2, v1, LKX;->e:Ls90;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    return-void

    :cond_2
    sget-object v0, LNU0;->G:Ljava/lang/Float;

    if-ne p2, v0, :cond_3

    if-eqz v1, :cond_3

    iget-object p2, v1, LKX;->f:Ls90;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    return-void

    :cond_3
    sget-object v0, LNU0;->H:Ljava/lang/Float;

    if-ne p2, v0, :cond_4

    if-eqz v1, :cond_4

    iget-object p2, v1, LKX;->g:Ls90;

    invoke-virtual {p2, p1}, Lxm;->j(LHw0;)V

    :cond_4
    return-void
.end method

.method public final k(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V
    .locals 1

    iget-object v0, p0, LPS1;->F:LKX;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p2, p3}, LKX;->b(Landroid/graphics/Matrix;I)LHX;

    move-result-object p4

    :cond_0
    iget-object v0, p0, LPS1;->D:LME;

    invoke-virtual {v0, p1, p2, p3, p4}, LME;->h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    return-void
.end method

.method public final l()LxZ1;
    .locals 1

    iget-object v0, p0, Lym;->p:LKI0;

    iget-object v0, v0, LKI0;->w:LxZ1;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, LPS1;->E:LMC;

    iget-object v0, v0, Lym;->p:LKI0;

    iget-object v0, v0, LKI0;->w:LxZ1;

    return-object v0
.end method

.method public final p(LXF0;ILjava/util/ArrayList;LXF0;)V
    .locals 1

    iget-object v0, p0, LPS1;->D:LME;

    invoke-virtual {v0, p1, p2, p3, p4}, LME;->c(LXF0;ILjava/util/ArrayList;LXF0;)V

    return-void
.end method
