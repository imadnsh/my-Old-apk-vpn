.class public final LG12;
.super LLm;
.source "SourceFile"


# instance fields
.field public final q:Lym;

.field public final r:Ljava/lang/String;

.field public final s:Z

.field public final t:LEz;

.field public u:Lxl2;


# direct methods
.method public constructor <init>(LIU0;Lym;LZS1;)V
    .locals 12

    iget v0, p3, LZS1;->g:I

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v1, :cond_0

    sget-object v0, Landroid/graphics/Paint$Cap;->SQUARE:Landroid/graphics/Paint$Cap;

    :goto_0
    move-object v5, v0

    goto :goto_1

    :cond_0
    sget-object v0, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    goto :goto_0

    :cond_1
    sget-object v0, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    goto :goto_0

    :goto_1
    iget v0, p3, LZS1;->h:I

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    if-eqz v0, :cond_4

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    const/4 v0, 0x0

    :goto_2
    move-object v6, v0

    goto :goto_3

    :cond_2
    sget-object v0, Landroid/graphics/Paint$Join;->BEVEL:Landroid/graphics/Paint$Join;

    goto :goto_2

    :cond_3
    sget-object v0, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    goto :goto_2

    :cond_4
    sget-object v0, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    goto :goto_2

    :goto_3
    iget v7, p3, LZS1;->i:F

    iget-object v8, p3, LZS1;->e:LNb;

    iget-object v9, p3, LZS1;->f:LOb;

    iget-object v10, p3, LZS1;->c:Ljava/util/ArrayList;

    iget-object v11, p3, LZS1;->b:LOb;

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    invoke-direct/range {v2 .. v11}, LLm;-><init>(LIU0;Lym;Landroid/graphics/Paint$Cap;Landroid/graphics/Paint$Join;FLNb;LOb;Ljava/util/ArrayList;LOb;)V

    iput-object v4, v2, LG12;->q:Lym;

    iget-object p1, p3, LZS1;->a:Ljava/lang/String;

    iput-object p1, v2, LG12;->r:Ljava/lang/String;

    iget-boolean p1, p3, LZS1;->j:Z

    iput-boolean p1, v2, LG12;->s:Z

    iget-object p1, p3, LZS1;->d:LNb;

    invoke-virtual {p1}, LNb;->l0()Lxm;

    move-result-object p1

    move-object p2, p1

    check-cast p2, LEz;

    iput-object p2, v2, LG12;->t:LEz;

    invoke-virtual {p1, p0}, Lxm;->a(Lum;)V

    invoke-virtual {v4, p1}, Lym;->f(Lxm;)V

    return-void
.end method


# virtual methods
.method public final g(LHw0;Ljava/lang/Object;)V
    .locals 3

    invoke-super {p0, p1, p2}, LLm;->g(LHw0;Ljava/lang/Object;)V

    sget-object v0, LNU0;->a:Landroid/graphics/PointF;

    const/4 v0, 0x2

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, LG12;->t:LEz;

    if-ne p2, v0, :cond_0

    invoke-virtual {v1, p1}, Lxm;->j(LHw0;)V

    return-void

    :cond_0
    sget-object v0, LNU0;->I:Landroid/graphics/ColorFilter;

    if-ne p2, v0, :cond_2

    iget-object p2, p0, LG12;->u:Lxl2;

    iget-object v0, p0, LG12;->q:Lym;

    if-eqz p2, :cond_1

    invoke-virtual {v0, p2}, Lym;->o(Lxm;)V

    :cond_1
    new-instance p2, Lxl2;

    const/4 v2, 0x0

    invoke-direct {p2, p1, v2}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, LG12;->u:Lxl2;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    invoke-virtual {v0, v1}, Lym;->f(Lxm;)V

    :cond_2
    return-void
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LG12;->r:Ljava/lang/String;

    return-object v0
.end method

.method public final h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V
    .locals 3

    iget-boolean v0, p0, LG12;->s:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LG12;->t:LEz;

    iget-object v1, v0, Lxm;->c:Lvm;

    invoke-interface {v1}, Lvm;->f()LRG0;

    move-result-object v1

    invoke-virtual {v0}, Lxm;->c()F

    move-result v2

    invoke-virtual {v0, v1, v2}, LEz;->l(LRG0;F)I

    move-result v0

    iget-object v1, p0, LLm;->i:LCI0;

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LG12;->u:Lxl2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/ColorFilter;

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    :cond_1
    invoke-super {p0, p1, p2, p3, p4}, LLm;->h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    return-void
.end method
