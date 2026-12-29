.class public final Lmi0;
.super LLm;
.source "SourceFile"


# instance fields
.field public A:Lxl2;

.field public final q:Ljava/lang/String;

.field public final r:Z

.field public final s:LST0;

.field public final t:LST0;

.field public final u:Landroid/graphics/RectF;

.field public final v:I

.field public final w:I

.field public final x:Lhi0;

.field public final y:Lhi0;

.field public final z:Lhi0;


# direct methods
.method public constructor <init>(LIU0;Lym;Lli0;)V
    .locals 11

    iget v0, p3, Lli0;->h:I

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-eq v0, v1, :cond_0

    sget-object v0, Landroid/graphics/Paint$Cap;->SQUARE:Landroid/graphics/Paint$Cap;

    :goto_0
    move-object v3, v0

    goto :goto_1

    :cond_0
    sget-object v0, Landroid/graphics/Paint$Cap;->ROUND:Landroid/graphics/Paint$Cap;

    goto :goto_0

    :cond_1
    sget-object v0, Landroid/graphics/Paint$Cap;->BUTT:Landroid/graphics/Paint$Cap;

    goto :goto_0

    :goto_1
    iget v0, p3, Lli0;->i:I

    invoke-static {v0}, LLz;->A(I)I

    move-result v0

    const/4 v10, 0x0

    if-eqz v0, :cond_4

    if-eq v0, v1, :cond_3

    const/4 v1, 0x2

    if-eq v0, v1, :cond_2

    move-object v4, v10

    goto :goto_3

    :cond_2
    sget-object v0, Landroid/graphics/Paint$Join;->BEVEL:Landroid/graphics/Paint$Join;

    :goto_2
    move-object v4, v0

    goto :goto_3

    :cond_3
    sget-object v0, Landroid/graphics/Paint$Join;->ROUND:Landroid/graphics/Paint$Join;

    goto :goto_2

    :cond_4
    sget-object v0, Landroid/graphics/Paint$Join;->MITER:Landroid/graphics/Paint$Join;

    goto :goto_2

    :goto_3
    iget v5, p3, Lli0;->j:F

    iget-object v6, p3, Lli0;->d:LNb;

    iget-object v7, p3, Lli0;->g:LOb;

    iget-object v8, p3, Lli0;->k:Ljava/util/ArrayList;

    iget-object v9, p3, Lli0;->l:LOb;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v9}, LLm;-><init>(LIU0;Lym;Landroid/graphics/Paint$Cap;Landroid/graphics/Paint$Join;FLNb;LOb;Ljava/util/ArrayList;LOb;)V

    new-instance v1, LST0;

    invoke-direct {v1, v10}, LST0;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Lmi0;->s:LST0;

    new-instance v1, LST0;

    invoke-direct {v1, v10}, LST0;-><init>(Ljava/lang/Object;)V

    iput-object v1, p0, Lmi0;->t:LST0;

    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lmi0;->u:Landroid/graphics/RectF;

    iget-object v1, p3, Lli0;->a:Ljava/lang/String;

    iput-object v1, p0, Lmi0;->q:Ljava/lang/String;

    iget v1, p3, Lli0;->b:I

    iput v1, p0, Lmi0;->v:I

    iget-boolean v1, p3, Lli0;->m:Z

    iput-boolean v1, p0, Lmi0;->r:Z

    iget-object v1, p1, LIU0;->a:LuU0;

    invoke-virtual {v1}, LuU0;->b()F

    move-result v1

    const/high16 v3, 0x42000000    # 32.0f

    div-float/2addr v1, v3

    float-to-int v1, v1

    iput v1, p0, Lmi0;->w:I

    iget-object v1, p3, Lli0;->c:LNb;

    invoke-virtual {v1}, LNb;->l0()Lxm;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lhi0;

    iput-object v3, p0, Lmi0;->x:Lhi0;

    invoke-virtual {v1, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p2, v1}, Lym;->f(Lxm;)V

    iget-object v1, p3, Lli0;->e:LNb;

    invoke-virtual {v1}, LNb;->l0()Lxm;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lhi0;

    iput-object v3, p0, Lmi0;->y:Lhi0;

    invoke-virtual {v1, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p2, v1}, Lym;->f(Lxm;)V

    iget-object v1, p3, Lli0;->f:LNb;

    invoke-virtual {v1}, LNb;->l0()Lxm;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lhi0;

    iput-object v3, p0, Lmi0;->z:Lhi0;

    invoke-virtual {v1, p0}, Lxm;->a(Lum;)V

    invoke-virtual {p2, v1}, Lym;->f(Lxm;)V

    return-void
.end method


# virtual methods
.method public final f([I)[I
    .locals 4

    iget-object v0, p0, Lmi0;->A:Lxl2;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lxl2;->e()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/Integer;

    array-length v1, p1

    array-length v2, v0

    const/4 v3, 0x0

    if-ne v1, v2, :cond_0

    :goto_0
    array-length v1, p1

    if-ge v3, v1, :cond_1

    aget-object v1, v0, v3

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    aput v1, p1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    array-length p1, v0

    new-array p1, p1, [I

    :goto_1
    array-length v1, v0

    if-ge v3, v1, :cond_1

    aget-object v1, v0, v3

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    aput v1, p1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    return-object p1
.end method

.method public final g(LHw0;Ljava/lang/Object;)V
    .locals 2

    invoke-super {p0, p1, p2}, LLm;->g(LHw0;Ljava/lang/Object;)V

    sget-object v0, LNU0;->J:[Ljava/lang/Integer;

    if-ne p2, v0, :cond_1

    iget-object p2, p0, Lmi0;->A:Lxl2;

    iget-object v0, p0, LLm;->f:Lym;

    if-eqz p2, :cond_0

    invoke-virtual {v0, p2}, Lym;->o(Lxm;)V

    :cond_0
    new-instance p2, Lxl2;

    const/4 v1, 0x0

    invoke-direct {p2, p1, v1}, Lxl2;-><init>(LHw0;Ljava/lang/Object;)V

    iput-object p2, p0, Lmi0;->A:Lxl2;

    invoke-virtual {p2, p0}, Lxm;->a(Lum;)V

    iget-object p1, p0, Lmi0;->A:Lxl2;

    invoke-virtual {v0, p1}, Lym;->f(Lxm;)V

    :cond_1
    return-void
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lmi0;->q:Ljava/lang/String;

    return-object v0
.end method

.method public final h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V
    .locals 17

    move-object/from16 v0, p0

    iget-boolean v1, v0, Lmi0;->r:Z

    if-eqz v1, :cond_0

    return-void

    :cond_0
    iget-object v1, v0, Lmi0;->u:Landroid/graphics/RectF;

    const/4 v2, 0x0

    move-object/from16 v3, p2

    invoke-virtual {v0, v1, v3, v2}, LLm;->e(Landroid/graphics/RectF;Landroid/graphics/Matrix;Z)V

    iget v1, v0, Lmi0;->v:I

    const/4 v2, 0x1

    iget-object v4, v0, Lmi0;->x:Lhi0;

    iget-object v5, v0, Lmi0;->z:Lhi0;

    iget-object v6, v0, Lmi0;->y:Lhi0;

    if-ne v1, v2, :cond_2

    invoke-virtual {v0}, Lmi0;->i()I

    move-result v1

    int-to-long v1, v1

    iget-object v7, v0, Lmi0;->s:LST0;

    invoke-virtual {v7, v1, v2}, LST0;->b(J)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/graphics/LinearGradient;

    if-eqz v8, :cond_1

    goto/16 :goto_1

    :cond_1
    invoke-virtual {v6}, Lxm;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/graphics/PointF;

    invoke-virtual {v5}, Lxm;->e()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/PointF;

    invoke-virtual {v4}, Lxm;->e()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lgi0;

    iget-object v8, v4, Lgi0;->b:[I

    invoke-virtual {v0, v8}, Lmi0;->f([I)[I

    move-result-object v14

    iget-object v15, v4, Lgi0;->a:[F

    iget v10, v6, Landroid/graphics/PointF;->x:F

    iget v11, v6, Landroid/graphics/PointF;->y:F

    iget v12, v5, Landroid/graphics/PointF;->x:F

    iget v13, v5, Landroid/graphics/PointF;->y:F

    new-instance v9, Landroid/graphics/LinearGradient;

    sget-object v16, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    invoke-direct/range {v9 .. v16}, Landroid/graphics/LinearGradient;-><init>(FFFF[I[FLandroid/graphics/Shader$TileMode;)V

    invoke-virtual {v7, v1, v2, v9}, LST0;->e(JLjava/lang/Object;)V

    :goto_0
    move-object v8, v9

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Lmi0;->i()I

    move-result v1

    int-to-long v1, v1

    iget-object v7, v0, Lmi0;->t:LST0;

    invoke-virtual {v7, v1, v2}, LST0;->b(J)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/graphics/RadialGradient;

    if-eqz v8, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v6}, Lxm;->e()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/graphics/PointF;

    invoke-virtual {v5}, Lxm;->e()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/PointF;

    invoke-virtual {v4}, Lxm;->e()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lgi0;

    iget-object v8, v4, Lgi0;->b:[I

    invoke-virtual {v0, v8}, Lmi0;->f([I)[I

    move-result-object v13

    iget-object v14, v4, Lgi0;->a:[F

    iget v10, v6, Landroid/graphics/PointF;->x:F

    iget v11, v6, Landroid/graphics/PointF;->y:F

    iget v4, v5, Landroid/graphics/PointF;->x:F

    iget v5, v5, Landroid/graphics/PointF;->y:F

    sub-float/2addr v4, v10

    float-to-double v8, v4

    sub-float/2addr v5, v11

    float-to-double v4, v5

    invoke-static {v8, v9, v4, v5}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v4

    double-to-float v12, v4

    new-instance v9, Landroid/graphics/RadialGradient;

    sget-object v15, Landroid/graphics/Shader$TileMode;->CLAMP:Landroid/graphics/Shader$TileMode;

    invoke-direct/range {v9 .. v15}, Landroid/graphics/RadialGradient;-><init>(FFF[I[FLandroid/graphics/Shader$TileMode;)V

    invoke-virtual {v7, v1, v2, v9}, LST0;->e(JLjava/lang/Object;)V

    goto :goto_0

    :goto_1
    iget-object v1, v0, LLm;->i:LCI0;

    invoke-virtual {v1, v8}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    invoke-super/range {p0 .. p4}, LLm;->h(Landroid/graphics/Canvas;Landroid/graphics/Matrix;ILHX;)V

    return-void
.end method

.method public final i()I
    .locals 4

    iget-object v0, p0, Lmi0;->y:Lhi0;

    iget v0, v0, Lxm;->d:F

    iget v1, p0, Lmi0;->w:I

    int-to-float v1, v1

    mul-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    iget-object v2, p0, Lmi0;->z:Lhi0;

    iget v2, v2, Lxm;->d:F

    mul-float/2addr v2, v1

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    iget-object v3, p0, Lmi0;->x:Lhi0;

    iget v3, v3, Lxm;->d:F

    mul-float/2addr v3, v1

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v1

    if-eqz v0, :cond_0

    const/16 v3, 0x20f

    mul-int/2addr v3, v0

    goto :goto_0

    :cond_0
    const/16 v3, 0x11

    :goto_0
    if-eqz v2, :cond_1

    mul-int/lit8 v3, v3, 0x1f

    mul-int/2addr v3, v2

    :cond_1
    if-eqz v1, :cond_2

    mul-int/lit8 v3, v3, 0x1f

    mul-int/2addr v3, v1

    :cond_2
    return v3
.end method
