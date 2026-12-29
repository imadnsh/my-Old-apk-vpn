.class public final LAs;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# instance fields
.field public final A:Landroid/content/Context;

.field public final B:I

.field public a:LOX1;

.field public b:LOX1;

.field public c:LOX1;

.field public d:LGp;

.field public e:Landroid/graphics/Path;

.field public f:Landroid/graphics/Path;

.field public g:Landroid/graphics/Path;

.field public h:Landroid/graphics/Path;

.field public i:Landroid/graphics/Path;

.field public final j:Landroid/graphics/Path;

.field public k:Landroid/graphics/Path;

.field public l:Landroid/graphics/RectF;

.field public m:Landroid/graphics/RectF;

.field public n:Landroid/graphics/RectF;

.field public o:Landroid/graphics/RectF;

.field public p:Landroid/graphics/PointF;

.field public q:Landroid/graphics/PointF;

.field public r:Landroid/graphics/PointF;

.field public s:Landroid/graphics/PointF;

.field public t:Z

.field public final u:Landroid/graphics/Paint;

.field public v:I

.field public w:Ljava/util/List;

.field public x:I

.field public final y:LEp;

.field public z:LXC;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LAs;->j:Landroid/graphics/Path;

    const/4 v0, 0x0

    iput-boolean v0, p0, LAs;->t:Z

    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, LAs;->u:Landroid/graphics/Paint;

    iput v0, p0, LAs;->v:I

    const/4 v0, 0x0

    iput-object v0, p0, LAs;->w:Ljava/util/List;

    const/16 v0, 0xff

    iput v0, p0, LAs;->x:I

    new-instance v0, LEp;

    invoke-direct {v0}, LEp;-><init>()V

    iput-object v0, p0, LAs;->y:LEp;

    new-instance v0, LXC;

    new-instance v1, LAG;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v2}, LAG;-><init>(FF)V

    new-instance v3, LAG;

    invoke-direct {v3, v2, v2}, LAG;-><init>(FF)V

    new-instance v4, LAG;

    invoke-direct {v4, v2, v2}, LAG;-><init>(FF)V

    new-instance v5, LAG;

    invoke-direct {v5, v2, v2}, LAG;-><init>(FF)V

    invoke-direct {v0, v1, v3, v4, v5}, LXC;-><init>(LAG;LAG;LAG;LAG;)V

    iput-object v0, p0, LAs;->z:LXC;

    const/4 v0, -0x1

    iput v0, p0, LAs;->B:I

    iput-object p1, p0, LAs;->A:Landroid/content/Context;

    return-void
.end method

.method public static f(DDDDDDDDLandroid/graphics/PointF;)V
    .locals 21

    move-object/from16 v0, p16

    add-double v1, p0, p4

    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    div-double/2addr v1, v3

    add-double v5, p2, p6

    div-double/2addr v5, v3

    sub-double v7, p8, v1

    sub-double v9, p10, v5

    sub-double v11, p12, v1

    sub-double v13, p14, v5

    sub-double v15, p4, p0

    invoke-static/range {v15 .. v16}, Ljava/lang/Math;->abs(D)D

    move-result-wide v15

    div-double/2addr v15, v3

    sub-double v17, p6, p2

    invoke-static/range {v17 .. v18}, Ljava/lang/Math;->abs(D)D

    move-result-wide v17

    div-double v17, v17, v3

    sub-double/2addr v13, v9

    sub-double/2addr v11, v7

    div-double/2addr v13, v11

    mul-double/2addr v7, v13

    sub-double/2addr v9, v7

    mul-double v17, v17, v17

    mul-double v7, v15, v15

    move-wide v11, v13

    move-wide/from16 p0, v7

    move-wide/from16 p4, v11

    move-wide/from16 p2, v13

    move-wide/from16 p6, v17

    invoke-static/range {p0 .. p7}, LMm1;->d(DDDD)D

    move-result-wide v7

    move-wide/from16 v11, p0

    mul-double v19, v15, v3

    mul-double v19, v19, v15

    mul-double v19, v19, v9

    move-wide v15, v3

    mul-double v3, v19, v13

    mul-double v19, v9, v9

    sub-double v19, v19, v17

    mul-double v11, v11, v19

    neg-double v11, v11

    div-double/2addr v11, v7

    mul-double/2addr v7, v15

    move-wide/from16 v17, v1

    div-double v1, v3, v7

    move-wide/from16 v19, v5

    move-wide v5, v15

    invoke-static {v1, v2, v5, v6}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v1

    add-double/2addr v1, v11

    invoke-static {v1, v2}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v1

    neg-double v3, v3

    div-double/2addr v3, v7

    sub-double/2addr v3, v1

    mul-double/2addr v13, v3

    add-double/2addr v13, v9

    add-double v3, v3, v17

    add-double v13, v13, v19

    invoke-static {v3, v4}, Ljava/lang/Double;->isNaN(D)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v13, v14}, Ljava/lang/Double;->isNaN(D)Z

    move-result v1

    if-nez v1, :cond_0

    double-to-float v1, v3

    iput v1, v0, Landroid/graphics/PointF;->x:F

    double-to-float v1, v13

    iput v1, v0, Landroid/graphics/PointF;->y:F

    :cond_0
    return-void
.end method

.method public static g(FF)F
    .locals 0

    sub-float/2addr p0, p1

    const/4 p1, 0x0

    invoke-static {p0, p1}, Ljava/lang/Math;->max(FF)F

    move-result p0

    return p0
.end method

.method public static h(LGp;F)Landroid/graphics/DashPathEffect;
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    const/4 v0, 0x3

    const/4 v1, 0x0

    const/4 v2, 0x4

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq p0, v5, :cond_1

    if-eq p0, v3, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance p0, Landroid/graphics/DashPathEffect;

    new-array v2, v2, [F

    aput p1, v2, v1

    aput p1, v2, v5

    aput p1, v2, v3

    aput p1, v2, v0

    invoke-direct {p0, v2, v4}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    return-object p0

    :cond_1
    new-instance p0, Landroid/graphics/DashPathEffect;

    const/high16 v6, 0x40400000    # 3.0f

    mul-float/2addr p1, v6

    new-array v2, v2, [F

    aput p1, v2, v1

    aput p1, v2, v5

    aput p1, v2, v3

    aput p1, v2, v0

    invoke-direct {p0, v2, v4}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    return-object p0
.end method

.method public static j(II)I
    .locals 2

    const/16 v0, 0xff

    if-ne p1, v0, :cond_0

    return p0

    :cond_0
    const v0, 0xffffff

    if-nez p1, :cond_1

    and-int/2addr p0, v0

    return p0

    :cond_1
    shr-int/lit8 v1, p1, 0x7

    add-int/2addr p1, v1

    ushr-int/lit8 v1, p0, 0x18

    mul-int/2addr v1, p1

    shr-int/lit8 p1, v1, 0x8

    shl-int/lit8 p1, p1, 0x18

    and-int/2addr p0, v0

    or-int/2addr p0, p1

    return p0
.end method


# virtual methods
.method public final a(Landroid/graphics/Canvas;IFFFFFFFF)V
    .locals 1

    if-nez p2, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LAs;->i:Landroid/graphics/Path;

    if-nez v0, :cond_1

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LAs;->i:Landroid/graphics/Path;

    :cond_1
    iget-object v0, p0, LAs;->u:Landroid/graphics/Paint;

    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p2, p0, LAs;->i:Landroid/graphics/Path;

    invoke-virtual {p2}, Landroid/graphics/Path;->reset()V

    iget-object p2, p0, LAs;->i:Landroid/graphics/Path;

    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->moveTo(FF)V

    iget-object p2, p0, LAs;->i:Landroid/graphics/Path;

    invoke-virtual {p2, p5, p6}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object p2, p0, LAs;->i:Landroid/graphics/Path;

    invoke-virtual {p2, p7, p8}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object p2, p0, LAs;->i:Landroid/graphics/Path;

    invoke-virtual {p2, p9, p10}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object p2, p0, LAs;->i:Landroid/graphics/Path;

    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object p2, p0, LAs;->i:Landroid/graphics/Path;

    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void
.end method

.method public final b()Landroid/graphics/Shader;
    .locals 5

    iget-object v0, p0, LAs;->w:Ljava/util/List;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lxl;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v4, "bounds"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v2, Lxl;->a:Lfi0;

    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v3

    int-to-float v3, v3

    invoke-interface {v2, v4, v3}, Lfi0;->s(FF)Landroid/graphics/Shader;

    move-result-object v2

    if-nez v1, :cond_1

    move-object v1, v2

    goto :goto_0

    :cond_1
    new-instance v3, Landroid/graphics/ComposeShader;

    sget-object v4, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v3, v2, v1, v4}, Landroid/graphics/ComposeShader;-><init>(Landroid/graphics/Shader;Landroid/graphics/Shader;Landroid/graphics/PorterDuff$Mode;)V

    move-object v1, v3

    goto :goto_0

    :cond_2
    return-object v1
.end method

.method public final c(I)I
    .locals 2

    iget-object v0, p0, LAs;->b:LOX1;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LOX1;->a(I)F

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object v1, p0, LAs;->c:LOX1;

    if-eqz v1, :cond_1

    invoke-virtual {v1, p1}, LOX1;->a(I)F

    move-result p1

    goto :goto_1

    :cond_1
    const/high16 p1, 0x437f0000    # 255.0f

    :goto_1
    const v1, 0xffffff

    float-to-int v0, v0

    and-int/2addr v0, v1

    float-to-int p1, p1

    shl-int/lit8 p1, p1, 0x18

    const/high16 v1, -0x1000000

    and-int/2addr p1, v1

    or-int/2addr p1, v0

    return p1
.end method

.method public final d(FI)F
    .locals 2

    iget-object v0, p0, LAs;->a:LOX1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v0, LOX1;->b:[F

    aget p2, v0, p2

    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {p2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    :goto_0
    if-nez v1, :cond_2

    return p1

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    return p1
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 29

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, LAs;->d:LGp;

    const/16 v3, 0x8

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    iget-object v5, v0, LAs;->a:LOX1;

    if-eqz v5, :cond_0

    iget-object v5, v5, LOX1;->b:[F

    aget v5, v5, v3

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_0

    iget-object v5, v0, LAs;->a:LOX1;

    iget-object v5, v5, LOX1;->b:[F

    aget v5, v5, v3

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    :goto_0
    invoke-static {v2, v5}, LAs;->h(LGp;F)Landroid/graphics/DashPathEffect;

    move-result-object v2

    goto :goto_1

    :cond_1
    move-object v2, v4

    :goto_1
    iget-object v12, v0, LAs;->u:Landroid/graphics/Paint;

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    iget-object v2, v0, LAs;->y:LEp;

    invoke-virtual {v2}, LEp;->c()Z

    move-result v2

    const-string v5, "com.facebook.react.modules.i18nmanager.I18nUtil"

    const-string v6, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    const-string v7, "context"

    iget-object v8, v0, LAs;->A:Landroid/content/Context;

    const/4 v9, 0x3

    const/4 v10, 0x0

    const/4 v13, 0x1

    const/4 v14, 0x2

    const/16 v16, 0x0

    move/from16 v17, v3

    const/16 v3, 0x9

    const/16 v11, 0xb

    if-nez v2, :cond_26

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget v2, v0, LAs;->v:I

    iget v15, v0, LAs;->x:I

    invoke-static {v2, v15}, LAs;->j(II)I

    move-result v2

    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    move-result v15

    if-eqz v15, :cond_2

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v2

    invoke-virtual {v1, v2, v12}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    :cond_2
    iget-object v2, v0, LAs;->w:Ljava/util/List;

    if-eqz v2, :cond_3

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_3

    invoke-virtual {v0}, LAs;->b()Landroid/graphics/Shader;

    move-result-object v2

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v2

    invoke-virtual {v1, v2, v12}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    invoke-virtual {v12, v4}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    :cond_3
    invoke-virtual {v0}, LAs;->e()Landroid/graphics/RectF;

    move-result-object v2

    iget v4, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v15

    iget v4, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v16

    iget v4, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v17

    iget v4, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v4}, Ljava/lang/Math;->round(F)I

    move-result v21

    if-gtz v15, :cond_4

    if-gtz v17, :cond_4

    if-gtz v16, :cond_4

    if-lez v21, :cond_20

    :cond_4
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v4

    invoke-virtual {v0, v10}, LAs;->c(I)I

    move-result v22

    invoke-virtual {v0, v13}, LAs;->c(I)I

    move-result v23

    invoke-virtual {v0, v14}, LAs;->c(I)I

    move-result v24

    invoke-virtual {v0, v9}, LAs;->c(I)I

    move-result v9

    invoke-virtual {v0, v3}, LAs;->c(I)I

    move-result v25

    invoke-virtual {v0, v11}, LAs;->c(I)I

    move-result v26

    move/from16 v27, v14

    const/16 v14, 0xa

    invoke-virtual {v0, v14}, LAs;->c(I)I

    move-result v20

    invoke-virtual {v0, v3}, LAs;->i(I)Z

    move-result v3

    if-eqz v3, :cond_5

    move/from16 v9, v25

    move/from16 v23, v9

    :cond_5
    invoke-virtual {v0, v14}, LAs;->i(I)Z

    move-result v3

    if-eqz v3, :cond_6

    goto :goto_2

    :cond_6
    move/from16 v20, v9

    :goto_2
    invoke-virtual {v0, v11}, LAs;->i(I)Z

    move-result v3

    if-eqz v3, :cond_7

    goto :goto_3

    :cond_7
    move/from16 v26, v23

    :goto_3
    invoke-virtual {v0}, LAs;->getLayoutDirection()I

    move-result v3

    if-ne v3, v13, :cond_8

    move v3, v13

    :goto_4
    const/4 v9, 0x4

    goto :goto_5

    :cond_8
    move v3, v10

    goto :goto_4

    :goto_5
    invoke-virtual {v0, v9}, LAs;->c(I)I

    move-result v11

    const/4 v14, 0x5

    invoke-virtual {v0, v14}, LAs;->c(I)I

    move-result v23

    invoke-static {v8, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v5, v10}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v5

    invoke-interface {v5, v6, v13}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_c

    invoke-virtual {v0, v9}, LAs;->i(I)Z

    move-result v5

    if-nez v5, :cond_9

    goto :goto_6

    :cond_9
    move/from16 v22, v11

    :goto_6
    invoke-virtual {v0, v14}, LAs;->i(I)Z

    move-result v5

    if-nez v5, :cond_a

    goto :goto_7

    :cond_a
    move/from16 v24, v23

    :goto_7
    if-eqz v3, :cond_b

    move/from16 v5, v24

    goto :goto_8

    :cond_b
    move/from16 v5, v22

    :goto_8
    if-eqz v3, :cond_13

    move/from16 v24, v22

    goto :goto_e

    :cond_c
    if-eqz v3, :cond_d

    move/from16 v5, v23

    goto :goto_9

    :cond_d
    move v5, v11

    :goto_9
    if-eqz v3, :cond_e

    :goto_a
    const/4 v9, 0x4

    goto :goto_b

    :cond_e
    move/from16 v11, v23

    goto :goto_a

    :goto_b
    invoke-virtual {v0, v9}, LAs;->i(I)Z

    move-result v6

    const/4 v14, 0x5

    invoke-virtual {v0, v14}, LAs;->i(I)Z

    move-result v7

    if-eqz v3, :cond_f

    move v8, v7

    goto :goto_c

    :cond_f
    move v8, v6

    :goto_c
    if-eqz v3, :cond_10

    goto :goto_d

    :cond_10
    move v6, v7

    :goto_d
    if-eqz v8, :cond_11

    move/from16 v22, v5

    :cond_11
    if-eqz v6, :cond_12

    move/from16 v24, v11

    :cond_12
    move/from16 v5, v22

    :cond_13
    :goto_e
    iget v11, v4, Landroid/graphics/Rect;->left:I

    iget v14, v4, Landroid/graphics/Rect;->top:I

    const/4 v3, -0x1

    if-lez v15, :cond_14

    move v6, v5

    goto :goto_f

    :cond_14
    move v6, v3

    :goto_f
    if-lez v16, :cond_15

    move/from16 v7, v26

    goto :goto_10

    :cond_15
    move v7, v3

    :goto_10
    and-int/2addr v6, v7

    if-lez v17, :cond_16

    move/from16 v7, v24

    goto :goto_11

    :cond_16
    move v7, v3

    :goto_11
    and-int/2addr v6, v7

    if-lez v21, :cond_17

    move/from16 v3, v20

    :cond_17
    and-int/2addr v3, v6

    if-lez v15, :cond_18

    move v6, v5

    goto :goto_12

    :cond_18
    move v6, v10

    :goto_12
    if-lez v16, :cond_19

    move/from16 v7, v26

    goto :goto_13

    :cond_19
    move v7, v10

    :goto_13
    or-int/2addr v6, v7

    if-lez v17, :cond_1a

    move/from16 v7, v24

    goto :goto_14

    :cond_1a
    move v7, v10

    :goto_14
    or-int/2addr v6, v7

    if-lez v21, :cond_1b

    move/from16 v7, v20

    goto :goto_15

    :cond_1b
    move v7, v10

    :goto_15
    or-int/2addr v6, v7

    if-ne v3, v6, :cond_1c

    goto :goto_16

    :cond_1c
    move v3, v10

    :goto_16
    if-eqz v3, :cond_21

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v5

    if-eqz v5, :cond_20

    iget v5, v4, Landroid/graphics/Rect;->right:I

    iget v4, v4, Landroid/graphics/Rect;->bottom:I

    invoke-virtual {v12, v3}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v3, v0, LAs;->j:Landroid/graphics/Path;

    if-lez v15, :cond_1d

    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    iget v6, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    invoke-virtual {v0, v6}, LAs;->l(I)V

    int-to-float v7, v6

    invoke-virtual {v12, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    div-int/lit8 v6, v6, 0x2

    add-int/2addr v6, v11

    int-to-float v6, v6

    int-to-float v7, v14

    invoke-virtual {v3, v6, v7}, Landroid/graphics/Path;->moveTo(FF)V

    int-to-float v7, v4

    invoke-virtual {v3, v6, v7}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {v1, v3, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_1d
    if-lez v16, :cond_1e

    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    iget v6, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    invoke-virtual {v0, v6}, LAs;->l(I)V

    int-to-float v7, v6

    invoke-virtual {v12, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    int-to-float v7, v11

    div-int/lit8 v6, v6, 0x2

    add-int/2addr v6, v14

    int-to-float v6, v6

    invoke-virtual {v3, v7, v6}, Landroid/graphics/Path;->moveTo(FF)V

    int-to-float v7, v5

    invoke-virtual {v3, v7, v6}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {v1, v3, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_1e
    if-lez v17, :cond_1f

    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    iget v6, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v6}, Ljava/lang/Math;->round(F)I

    move-result v6

    invoke-virtual {v0, v6}, LAs;->l(I)V

    int-to-float v7, v6

    invoke-virtual {v12, v7}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    div-int/lit8 v6, v6, 0x2

    sub-int v6, v5, v6

    int-to-float v6, v6

    int-to-float v7, v14

    invoke-virtual {v3, v6, v7}, Landroid/graphics/Path;->moveTo(FF)V

    int-to-float v7, v4

    invoke-virtual {v3, v6, v7}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {v1, v3, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_1f
    if-lez v21, :cond_20

    invoke-virtual {v3}, Landroid/graphics/Path;->reset()V

    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-virtual {v0, v2}, LAs;->l(I)V

    int-to-float v6, v2

    invoke-virtual {v12, v6}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    int-to-float v6, v11

    div-int/lit8 v2, v2, 0x2

    sub-int/2addr v4, v2

    int-to-float v2, v4

    invoke-virtual {v3, v6, v2}, Landroid/graphics/Path;->moveTo(FF)V

    int-to-float v4, v5

    invoke-virtual {v3, v4, v2}, Landroid/graphics/Path;->lineTo(FF)V

    invoke-virtual {v1, v3, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_20
    return-void

    :cond_21
    invoke-virtual {v12, v10}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    invoke-virtual {v4}, Landroid/graphics/Rect;->width()I

    move-result v18

    invoke-virtual {v4}, Landroid/graphics/Rect;->height()I

    move-result v19

    if-lez v15, :cond_22

    int-to-float v3, v11

    int-to-float v4, v14

    add-int v2, v11, v15

    int-to-float v2, v2

    add-int v6, v14, v16

    int-to-float v6, v6

    add-int v7, v14, v19

    sub-int v8, v7, v21

    int-to-float v8, v8

    int-to-float v10, v7

    move v7, v2

    move v9, v3

    move/from16 v28, v5

    move v5, v2

    move/from16 v2, v28

    invoke-virtual/range {v0 .. v10}, LAs;->a(Landroid/graphics/Canvas;IFFFFFFFF)V

    :cond_22
    if-lez v16, :cond_23

    int-to-float v3, v11

    int-to-float v4, v14

    add-int v0, v11, v15

    int-to-float v5, v0

    add-int v0, v14, v16

    int-to-float v6, v0

    add-int v0, v11, v18

    sub-int v1, v0, v17

    int-to-float v7, v1

    int-to-float v9, v0

    move v8, v6

    move v10, v4

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, v26

    invoke-virtual/range {v0 .. v10}, LAs;->a(Landroid/graphics/Canvas;IFFFFFFFF)V

    :cond_23
    if-lez v17, :cond_24

    add-int v0, v11, v18

    int-to-float v3, v0

    int-to-float v4, v14

    add-int v1, v14, v19

    int-to-float v6, v1

    sub-int v0, v0, v17

    int-to-float v7, v0

    sub-int v1, v1, v21

    int-to-float v8, v1

    add-int v0, v14, v16

    int-to-float v10, v0

    move v5, v3

    move v9, v7

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, v24

    invoke-virtual/range {v0 .. v10}, LAs;->a(Landroid/graphics/Canvas;IFFFFFFFF)V

    :cond_24
    if-lez v21, :cond_25

    int-to-float v3, v11

    add-int v14, v14, v19

    int-to-float v4, v14

    add-int v0, v11, v18

    int-to-float v5, v0

    sub-int v0, v0, v17

    int-to-float v7, v0

    sub-int v14, v14, v21

    int-to-float v8, v14

    add-int/2addr v11, v15

    int-to-float v9, v11

    move v6, v4

    move v10, v8

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, v20

    invoke-virtual/range {v0 .. v10}, LAs;->a(Landroid/graphics/Canvas;IFFFFFFFF)V

    goto :goto_17

    :cond_25
    move-object/from16 v0, p0

    :goto_17
    invoke-virtual {v12, v13}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    return-void

    :cond_26
    move/from16 v27, v14

    invoke-virtual {v0}, LAs;->k()V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    iget v2, v0, LAs;->v:I

    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    move-result v14

    iget v15, v0, LAs;->x:I

    mul-int/2addr v14, v15

    shr-int/lit8 v14, v14, 0x8

    invoke-static {v2, v14}, LVz;->e(II)I

    move-result v2

    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    move-result v14

    if-eqz v14, :cond_27

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v2, v0, LAs;->f:Landroid/graphics/Path;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_27
    iget-object v2, v0, LAs;->w:Ljava/util/List;

    if-eqz v2, :cond_28

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_28

    invoke-virtual {v0}, LAs;->b()Landroid/graphics/Shader;

    move-result-object v2

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v2, v0, LAs;->f:Landroid/graphics/Path;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    invoke-virtual {v12, v4}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    :cond_28
    invoke-virtual {v0}, LAs;->e()Landroid/graphics/RectF;

    move-result-object v14

    invoke-virtual {v0, v10}, LAs;->c(I)I

    move-result v2

    invoke-virtual {v0, v13}, LAs;->c(I)I

    move-result v4

    move/from16 v15, v27

    invoke-virtual {v0, v15}, LAs;->c(I)I

    move-result v15

    invoke-virtual {v0, v9}, LAs;->c(I)I

    move-result v9

    invoke-virtual {v0, v3}, LAs;->c(I)I

    move-result v21

    invoke-virtual {v0, v11}, LAs;->c(I)I

    move-result v22

    const/16 v10, 0xa

    invoke-virtual {v0, v10}, LAs;->c(I)I

    move-result v20

    invoke-virtual {v0, v3}, LAs;->i(I)Z

    move-result v3

    if-eqz v3, :cond_29

    move/from16 v4, v21

    move v9, v4

    :cond_29
    invoke-virtual {v0, v10}, LAs;->i(I)Z

    move-result v3

    if-eqz v3, :cond_2a

    move/from16 v3, v20

    goto :goto_18

    :cond_2a
    move v3, v9

    :goto_18
    invoke-virtual {v0, v11}, LAs;->i(I)Z

    move-result v9

    if-eqz v9, :cond_2b

    move/from16 v11, v22

    goto :goto_19

    :cond_2b
    move v11, v4

    :goto_19
    iget v4, v14, Landroid/graphics/RectF;->top:F

    cmpl-float v4, v4, v16

    if-gtz v4, :cond_2c

    iget v4, v14, Landroid/graphics/RectF;->bottom:F

    cmpl-float v4, v4, v16

    if-gtz v4, :cond_2c

    iget v4, v14, Landroid/graphics/RectF;->left:F

    cmpl-float v4, v4, v16

    if-gtz v4, :cond_2c

    iget v4, v14, Landroid/graphics/RectF;->right:F

    cmpl-float v4, v4, v16

    if-lez v4, :cond_3e

    :cond_2c
    iget-object v4, v0, LAs;->g:Landroid/graphics/Path;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Landroid/graphics/Region$Op;->INTERSECT:Landroid/graphics/Region$Op;

    invoke-virtual {v1, v4, v9}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    iget-object v4, v0, LAs;->a:LOX1;

    if-eqz v4, :cond_2d

    iget-object v4, v4, LOX1;->b:[F

    aget v4, v4, v17

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_2d

    iget-object v4, v0, LAs;->a:LOX1;

    iget-object v4, v4, LOX1;->b:[F

    aget v4, v4, v17

    :goto_1a
    move/from16 v9, v17

    goto :goto_1b

    :cond_2d
    move/from16 v4, v16

    goto :goto_1a

    :goto_1b
    invoke-virtual {v0, v9}, LAs;->c(I)I

    move-result v9

    iget v10, v14, Landroid/graphics/RectF;->top:F

    cmpl-float v10, v10, v4

    if-nez v10, :cond_2e

    iget v10, v14, Landroid/graphics/RectF;->bottom:F

    cmpl-float v10, v10, v4

    if-nez v10, :cond_2e

    iget v10, v14, Landroid/graphics/RectF;->left:F

    cmpl-float v10, v10, v4

    if-nez v10, :cond_2e

    iget v10, v14, Landroid/graphics/RectF;->right:F

    cmpl-float v10, v10, v4

    if-nez v10, :cond_2e

    if-ne v2, v9, :cond_2e

    if-ne v11, v9, :cond_2e

    if-ne v15, v9, :cond_2e

    if-ne v3, v9, :cond_2e

    cmpl-float v2, v4, v16

    if-lez v2, :cond_3e

    iget v2, v0, LAs;->x:I

    invoke-static {v9, v2}, LAs;->j(II)I

    move-result v2

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    invoke-virtual {v12, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v2, v0, LAs;->k:Landroid/graphics/Path;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1, v2, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto/16 :goto_2b

    :cond_2e
    sget-object v4, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v4, v0, LAs;->e:Landroid/graphics/Path;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v9, Landroid/graphics/Region$Op;->DIFFERENCE:Landroid/graphics/Region$Op;

    invoke-virtual {v1, v4, v9}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;Landroid/graphics/Region$Op;)Z

    invoke-virtual {v0}, LAs;->getLayoutDirection()I

    move-result v4

    if-ne v4, v13, :cond_2f

    move v4, v13

    :goto_1c
    const/4 v9, 0x4

    goto :goto_1d

    :cond_2f
    const/4 v4, 0x0

    goto :goto_1c

    :goto_1d
    invoke-virtual {v0, v9}, LAs;->c(I)I

    move-result v10

    const/4 v12, 0x5

    invoke-virtual {v0, v12}, LAs;->c(I)I

    move-result v17

    invoke-static {v8, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v7, 0x0

    invoke-virtual {v8, v5, v7}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v5

    invoke-interface {v5, v6, v13}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_34

    invoke-virtual {v0, v9}, LAs;->i(I)Z

    move-result v5

    if-nez v5, :cond_30

    goto :goto_1e

    :cond_30
    move v2, v10

    :goto_1e
    invoke-virtual {v0, v12}, LAs;->i(I)Z

    move-result v5

    if-nez v5, :cond_31

    goto :goto_1f

    :cond_31
    move/from16 v15, v17

    :goto_1f
    if-eqz v4, :cond_32

    move v5, v15

    goto :goto_20

    :cond_32
    move v5, v2

    :goto_20
    if-eqz v4, :cond_33

    move v15, v2

    :cond_33
    move v2, v5

    goto :goto_26

    :cond_34
    if-eqz v4, :cond_35

    move/from16 v5, v17

    goto :goto_21

    :cond_35
    move v5, v10

    :goto_21
    if-eqz v4, :cond_36

    :goto_22
    const/4 v9, 0x4

    goto :goto_23

    :cond_36
    move/from16 v10, v17

    goto :goto_22

    :goto_23
    invoke-virtual {v0, v9}, LAs;->i(I)Z

    move-result v6

    const/4 v12, 0x5

    invoke-virtual {v0, v12}, LAs;->i(I)Z

    move-result v7

    if-eqz v4, :cond_37

    move v8, v7

    goto :goto_24

    :cond_37
    move v8, v6

    :goto_24
    if-eqz v4, :cond_38

    goto :goto_25

    :cond_38
    move v6, v7

    :goto_25
    if-eqz v8, :cond_39

    move v2, v5

    :cond_39
    if-eqz v6, :cond_3a

    move v15, v10

    :cond_3a
    :goto_26
    iget-object v4, v0, LAs;->m:Landroid/graphics/RectF;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move/from16 v20, v3

    iget v3, v4, Landroid/graphics/RectF;->left:F

    iget v12, v4, Landroid/graphics/RectF;->right:F

    iget v13, v4, Landroid/graphics/RectF;->top:F

    iget v4, v4, Landroid/graphics/RectF;->bottom:F

    iget-object v5, v0, LAs;->p:Landroid/graphics/PointF;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v6, v0, LAs;->q:Landroid/graphics/PointF;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v7, v0, LAs;->s:Landroid/graphics/PointF;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v8, v0, LAs;->r:Landroid/graphics/PointF;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v9, v14, Landroid/graphics/RectF;->left:F

    cmpl-float v9, v9, v16

    const v17, 0x3f4ccccd    # 0.8f

    if-lez v9, :cond_3b

    move v9, v4

    sub-float v4, v13, v17

    iget v10, v5, Landroid/graphics/PointF;->x:F

    iget v0, v5, Landroid/graphics/PointF;->y:F

    sub-float v0, v0, v17

    move/from16 v18, v0

    iget v0, v7, Landroid/graphics/PointF;->x:F

    move/from16 v19, v0

    iget v0, v7, Landroid/graphics/PointF;->y:F

    add-float v0, v0, v17

    move-object/from16 v21, v5

    move v5, v10

    add-float v10, v9, v17

    move/from16 v22, v9

    move v9, v3

    move/from16 v23, v12

    move-object v12, v6

    move/from16 v6, v18

    move/from16 v18, v11

    move-object/from16 v11, v21

    move/from16 v21, v13

    move-object v13, v7

    move/from16 v7, v19

    move/from16 v19, v23

    move/from16 v23, v15

    move-object v15, v8

    move v8, v0

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v10}, LAs;->a(Landroid/graphics/Canvas;IFFFFFFFF)V

    :goto_27
    move/from16 v24, v3

    goto :goto_28

    :cond_3b
    move/from16 v22, v4

    move/from16 v18, v11

    move/from16 v19, v12

    move/from16 v21, v13

    move/from16 v23, v15

    move-object v11, v5

    move-object v12, v6

    move-object v13, v7

    move-object v15, v8

    goto :goto_27

    :goto_28
    iget v0, v14, Landroid/graphics/RectF;->top:F

    cmpl-float v0, v0, v16

    if-lez v0, :cond_3c

    sub-float v3, v24, v17

    iget v0, v11, Landroid/graphics/PointF;->x:F

    sub-float v5, v0, v17

    iget v6, v11, Landroid/graphics/PointF;->y:F

    iget v0, v12, Landroid/graphics/PointF;->x:F

    add-float v7, v0, v17

    iget v8, v12, Landroid/graphics/PointF;->y:F

    add-float v9, v19, v17

    move/from16 v10, v21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, v18

    move/from16 v4, v21

    invoke-virtual/range {v0 .. v10}, LAs;->a(Landroid/graphics/Canvas;IFFFFFFFF)V

    goto :goto_29

    :cond_3c
    move/from16 v4, v21

    :goto_29
    iget v0, v14, Landroid/graphics/RectF;->right:F

    cmpl-float v0, v0, v16

    if-lez v0, :cond_3d

    sub-float v4, v4, v17

    iget v5, v12, Landroid/graphics/PointF;->x:F

    iget v0, v12, Landroid/graphics/PointF;->y:F

    sub-float v6, v0, v17

    iget v7, v15, Landroid/graphics/PointF;->x:F

    iget v0, v15, Landroid/graphics/PointF;->y:F

    add-float v8, v0, v17

    add-float v10, v22, v17

    move/from16 v9, v19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v3, v19

    move/from16 v2, v23

    invoke-virtual/range {v0 .. v10}, LAs;->a(Landroid/graphics/Canvas;IFFFFFFFF)V

    goto :goto_2a

    :cond_3d
    move/from16 v3, v19

    :goto_2a
    iget v0, v14, Landroid/graphics/RectF;->bottom:F

    cmpl-float v0, v0, v16

    if-lez v0, :cond_3e

    sub-float v0, v24, v17

    iget v1, v13, Landroid/graphics/PointF;->x:F

    sub-float v5, v1, v17

    iget v6, v13, Landroid/graphics/PointF;->y:F

    iget v1, v15, Landroid/graphics/PointF;->x:F

    add-float v7, v1, v17

    iget v8, v15, Landroid/graphics/PointF;->y:F

    add-float v9, v3, v17

    move/from16 v10, v22

    move-object/from16 v1, p1

    move v3, v0

    move/from16 v2, v20

    move/from16 v4, v22

    move-object/from16 v0, p0

    invoke-virtual/range {v0 .. v10}, LAs;->a(Landroid/graphics/Canvas;IFFFFFFFF)V

    :cond_3e
    :goto_2b
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->restore()V

    return-void
.end method

.method public final e()Landroid/graphics/RectF;
    .locals 11

    const/4 v0, 0x0

    const/16 v1, 0x8

    invoke-virtual {p0, v0, v1}, LAs;->d(FI)F

    move-result v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, LAs;->d(FI)F

    move-result v2

    const/4 v3, 0x3

    invoke-virtual {p0, v0, v3}, LAs;->d(FI)F

    move-result v3

    const/4 v4, 0x0

    invoke-virtual {p0, v0, v4}, LAs;->d(FI)F

    move-result v5

    const/4 v6, 0x2

    invoke-virtual {p0, v0, v6}, LAs;->d(FI)F

    move-result v0

    iget-object v6, p0, LAs;->a:LOX1;

    if-eqz v6, :cond_9

    invoke-virtual {p0}, LAs;->getLayoutDirection()I

    move-result v6

    if-ne v6, v1, :cond_0

    move v6, v1

    goto :goto_0

    :cond_0
    move v6, v4

    :goto_0
    iget-object v7, p0, LAs;->a:LOX1;

    iget-object v7, v7, LOX1;->b:[F

    const/4 v8, 0x4

    aget v8, v7, v8

    const/4 v9, 0x5

    aget v7, v7, v9

    const-string v9, "context"

    iget-object v10, p0, LAs;->A:Landroid/content/Context;

    invoke-static {v10, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "com.facebook.react.modules.i18nmanager.I18nUtil"

    invoke-virtual {v10, v9, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v4

    const-string v9, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    invoke-interface {v4, v9, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    move v5, v8

    :goto_1
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    move v0, v7

    :goto_2
    if-eqz v6, :cond_3

    move v1, v0

    goto :goto_3

    :cond_3
    move v1, v5

    :goto_3
    if-eqz v6, :cond_4

    move v0, v5

    :cond_4
    move v5, v1

    goto :goto_6

    :cond_5
    if-eqz v6, :cond_6

    move v1, v7

    goto :goto_4

    :cond_6
    move v1, v8

    :goto_4
    if-eqz v6, :cond_7

    goto :goto_5

    :cond_7
    move v8, v7

    :goto_5
    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_8

    move v5, v1

    :cond_8
    invoke-static {v8}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_9

    move v0, v8

    :cond_9
    :goto_6
    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1, v5, v2, v0, v3}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v1
.end method

.method public final getAlpha()I
    .locals 1

    iget v0, p0, LAs;->x:I

    return v0
.end method

.method public final getLayoutDirection()I
    .locals 2

    const/4 v0, -0x1

    iget v1, p0, LAs;->B:I

    if-ne v1, v0, :cond_0

    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v0

    return v0

    :cond_0
    return v1
.end method

.method public final getOpacity()I
    .locals 2

    iget v0, p0, LAs;->v:I

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    iget v1, p0, LAs;->x:I

    mul-int/2addr v0, v1

    shr-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_1

    const/16 v1, 0xff

    if-eq v0, v1, :cond_0

    const/4 v0, -0x3

    return v0

    :cond_0
    const/4 v0, -0x1

    return v0

    :cond_1
    const/4 v0, -0x2

    return v0
.end method

.method public final getOutline(Landroid/graphics/Outline;)V
    .locals 1

    iget-object v0, p0, LAs;->y:LEp;

    invoke-virtual {v0}, LEp;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LAs;->k()V

    iget-object v0, p0, LAs;->h:Landroid/graphics/Path;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    return-void

    :cond_0
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setRect(Landroid/graphics/Rect;)V

    return-void
.end method

.method public final i(I)Z
    .locals 3

    iget-object v0, p0, LAs;->b:LOX1;

    const/high16 v1, 0x7fc00000    # Float.NaN

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, LOX1;->a(I)F

    move-result v0

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    iget-object v2, p0, LAs;->c:LOX1;

    if-eqz v2, :cond_1

    invoke-virtual {v2, p1}, LOX1;->a(I)F

    move-result v1

    :cond_1
    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final k()V
    .locals 58

    move-object/from16 v0, p0

    iget-boolean v1, v0, LAs;->t:Z

    if-nez v1, :cond_0

    return-void

    :cond_0
    const/4 v1, 0x0

    iput-boolean v1, v0, LAs;->t:Z

    iget-object v2, v0, LAs;->e:Landroid/graphics/Path;

    if-nez v2, :cond_1

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, v0, LAs;->e:Landroid/graphics/Path;

    :cond_1
    iget-object v2, v0, LAs;->f:Landroid/graphics/Path;

    if-nez v2, :cond_2

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, v0, LAs;->f:Landroid/graphics/Path;

    :cond_2
    iget-object v2, v0, LAs;->g:Landroid/graphics/Path;

    if-nez v2, :cond_3

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, v0, LAs;->g:Landroid/graphics/Path;

    :cond_3
    iget-object v2, v0, LAs;->h:Landroid/graphics/Path;

    if-nez v2, :cond_4

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, v0, LAs;->h:Landroid/graphics/Path;

    :cond_4
    iget-object v2, v0, LAs;->k:Landroid/graphics/Path;

    if-nez v2, :cond_5

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, v0, LAs;->k:Landroid/graphics/Path;

    :cond_5
    iget-object v2, v0, LAs;->l:Landroid/graphics/RectF;

    if-nez v2, :cond_6

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, v0, LAs;->l:Landroid/graphics/RectF;

    :cond_6
    iget-object v2, v0, LAs;->m:Landroid/graphics/RectF;

    if-nez v2, :cond_7

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, v0, LAs;->m:Landroid/graphics/RectF;

    :cond_7
    iget-object v2, v0, LAs;->n:Landroid/graphics/RectF;

    if-nez v2, :cond_8

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, v0, LAs;->n:Landroid/graphics/RectF;

    :cond_8
    iget-object v2, v0, LAs;->o:Landroid/graphics/RectF;

    if-nez v2, :cond_9

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    iput-object v2, v0, LAs;->o:Landroid/graphics/RectF;

    :cond_9
    iget-object v2, v0, LAs;->e:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget-object v2, v0, LAs;->f:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget-object v2, v0, LAs;->g:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget-object v2, v0, LAs;->h:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget-object v2, v0, LAs;->k:Landroid/graphics/Path;

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    iget-object v2, v0, LAs;->l:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    iget-object v2, v0, LAs;->m:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    iget-object v2, v0, LAs;->n:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    iget-object v2, v0, LAs;->o:Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    invoke-virtual {v0}, LAs;->e()Landroid/graphics/RectF;

    move-result-object v2

    invoke-virtual {v0, v1}, LAs;->c(I)I

    move-result v3

    const/4 v4, 0x1

    invoke-virtual {v0, v4}, LAs;->c(I)I

    move-result v5

    const/4 v6, 0x2

    invoke-virtual {v0, v6}, LAs;->c(I)I

    move-result v7

    const/4 v8, 0x3

    invoke-virtual {v0, v8}, LAs;->c(I)I

    move-result v9

    const/16 v10, 0x8

    invoke-virtual {v0, v10}, LAs;->c(I)I

    move-result v11

    const/16 v12, 0x9

    invoke-virtual {v0, v12}, LAs;->c(I)I

    move-result v13

    const/16 v14, 0xb

    invoke-virtual {v0, v14}, LAs;->c(I)I

    move-result v15

    move/from16 v16, v1

    const/16 v1, 0xa

    invoke-virtual {v0, v1}, LAs;->c(I)I

    move-result v17

    invoke-virtual {v0, v12}, LAs;->i(I)Z

    move-result v12

    if-eqz v12, :cond_a

    move v5, v13

    move v9, v5

    :cond_a
    invoke-virtual {v0, v1}, LAs;->i(I)Z

    move-result v1

    if-eqz v1, :cond_b

    goto :goto_0

    :cond_b
    move/from16 v17, v9

    :goto_0
    invoke-virtual {v0, v14}, LAs;->i(I)Z

    move-result v1

    if-eqz v1, :cond_c

    goto :goto_1

    :cond_c
    move v15, v5

    :goto_1
    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    if-nez v1, :cond_d

    invoke-static {v15}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    if-nez v1, :cond_d

    invoke-static {v7}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    if-nez v1, :cond_d

    invoke-static/range {v17 .. v17}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    if-nez v1, :cond_d

    invoke-static {v11}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    if-eqz v1, :cond_e

    :cond_d
    iget-object v1, v0, LAs;->l:Landroid/graphics/RectF;

    iget v3, v1, Landroid/graphics/RectF;->top:F

    iget v5, v2, Landroid/graphics/RectF;->top:F

    add-float/2addr v3, v5

    iput v3, v1, Landroid/graphics/RectF;->top:F

    iget v3, v1, Landroid/graphics/RectF;->bottom:F

    iget v5, v2, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr v3, v5

    iput v3, v1, Landroid/graphics/RectF;->bottom:F

    iget v3, v1, Landroid/graphics/RectF;->left:F

    iget v5, v2, Landroid/graphics/RectF;->left:F

    add-float/2addr v3, v5

    iput v3, v1, Landroid/graphics/RectF;->left:F

    iget v3, v1, Landroid/graphics/RectF;->right:F

    iget v5, v2, Landroid/graphics/RectF;->right:F

    sub-float/2addr v3, v5

    iput v3, v1, Landroid/graphics/RectF;->right:F

    :cond_e
    iget-object v1, v0, LAs;->o:Landroid/graphics/RectF;

    iget v3, v1, Landroid/graphics/RectF;->top:F

    iget v5, v2, Landroid/graphics/RectF;->top:F

    const/high16 v7, 0x3f000000    # 0.5f

    mul-float/2addr v5, v7

    add-float/2addr v5, v3

    iput v5, v1, Landroid/graphics/RectF;->top:F

    iget v3, v1, Landroid/graphics/RectF;->bottom:F

    iget v5, v2, Landroid/graphics/RectF;->bottom:F

    mul-float/2addr v5, v7

    sub-float/2addr v3, v5

    iput v3, v1, Landroid/graphics/RectF;->bottom:F

    iget v3, v1, Landroid/graphics/RectF;->left:F

    iget v5, v2, Landroid/graphics/RectF;->left:F

    mul-float/2addr v5, v7

    add-float/2addr v5, v3

    iput v5, v1, Landroid/graphics/RectF;->left:F

    iget v3, v1, Landroid/graphics/RectF;->right:F

    iget v5, v2, Landroid/graphics/RectF;->right:F

    mul-float/2addr v5, v7

    sub-float/2addr v3, v5

    iput v3, v1, Landroid/graphics/RectF;->right:F

    invoke-virtual {v0}, LAs;->getLayoutDirection()I

    move-result v1

    iget-object v3, v0, LAs;->m:Landroid/graphics/RectF;

    invoke-virtual {v3}, Landroid/graphics/RectF;->width()F

    move-result v3

    invoke-static {v3}, Lth0;->W(F)F

    move-result v3

    iget-object v5, v0, LAs;->m:Landroid/graphics/RectF;

    invoke-virtual {v5}, Landroid/graphics/RectF;->height()F

    move-result v5

    invoke-static {v5}, Lth0;->W(F)F

    move-result v5

    iget-object v9, v0, LAs;->y:LEp;

    iget-object v11, v0, LAs;->A:Landroid/content/Context;

    invoke-virtual {v9, v1, v11, v3, v5}, LEp;->d(ILandroid/content/Context;FF)LXC;

    move-result-object v1

    iput-object v1, v0, LAs;->z:LXC;

    iget-object v1, v1, LXC;->a:LAG;

    invoke-virtual {v1}, LAG;->a()LAG;

    move-result-object v1

    iget v3, v1, LAG;->b:F

    iget v5, v1, LAG;->a:F

    iget-object v9, v0, LAs;->z:LXC;

    iget-object v9, v9, LXC;->b:LAG;

    invoke-virtual {v9}, LAG;->a()LAG;

    move-result-object v9

    iget v11, v9, LAG;->b:F

    iget v12, v9, LAG;->a:F

    iget-object v13, v0, LAs;->z:LXC;

    iget-object v13, v13, LXC;->c:LAG;

    invoke-virtual {v13}, LAG;->a()LAG;

    move-result-object v13

    iget v14, v13, LAG;->b:F

    iget v15, v13, LAG;->a:F

    move/from16 v17, v4

    iget-object v4, v0, LAs;->z:LXC;

    iget-object v4, v4, LXC;->d:LAG;

    invoke-virtual {v4}, LAG;->a()LAG;

    move-result-object v4

    move/from16 v18, v6

    iget v6, v4, LAG;->b:F

    move/from16 v19, v7

    iget v7, v4, LAG;->a:F

    move/from16 v20, v8

    iget v8, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v5, v8}, LAs;->g(FF)F

    move-result v8

    iget v10, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v3, v10}, LAs;->g(FF)F

    move-result v10

    move/from16 v21, v3

    iget v3, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v12, v3}, LAs;->g(FF)F

    move-result v3

    move/from16 v22, v3

    iget v3, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v11, v3}, LAs;->g(FF)F

    move-result v3

    move/from16 v23, v3

    iget v3, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v7, v3}, LAs;->g(FF)F

    move-result v3

    move/from16 v24, v3

    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v6, v3}, LAs;->g(FF)F

    move-result v3

    move/from16 v25, v3

    iget v3, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v15, v3}, LAs;->g(FF)F

    move-result v3

    move/from16 v26, v3

    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v14, v3}, LAs;->g(FF)F

    move-result v3

    move/from16 v27, v3

    iget-object v3, v0, LAs;->e:Landroid/graphics/Path;

    move/from16 v28, v5

    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    move/from16 v29, v6

    move/from16 v30, v7

    const/16 v6, 0x8

    new-array v7, v6, [F

    aput v8, v7, v16

    aput v10, v7, v17

    aput v22, v7, v18

    aput v23, v7, v20

    const/4 v6, 0x4

    aput v24, v7, v6

    const/16 v31, 0x5

    aput v25, v7, v31

    const/16 v32, 0x6

    aput v26, v7, v32

    const/16 v33, 0x7

    aput v27, v7, v33

    move/from16 v41, v6

    sget-object v6, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v3, v5, v7, v6}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    iget-object v3, v0, LAs;->f:Landroid/graphics/Path;

    iget v5, v2, Landroid/graphics/RectF;->left:F

    const/4 v7, 0x0

    cmpl-float v5, v5, v7

    const v34, 0x3f4ccccd    # 0.8f

    if-lez v5, :cond_f

    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    iget v5, v5, Landroid/graphics/RectF;->left:F

    sub-float v5, v5, v34

    :goto_2
    move/from16 v35, v5

    goto :goto_3

    :cond_f
    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    iget v5, v5, Landroid/graphics/RectF;->left:F

    goto :goto_2

    :goto_3
    iget v5, v2, Landroid/graphics/RectF;->top:F

    cmpl-float v5, v5, v7

    if-lez v5, :cond_10

    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    iget v5, v5, Landroid/graphics/RectF;->top:F

    sub-float v5, v5, v34

    :goto_4
    move/from16 v36, v5

    goto :goto_5

    :cond_10
    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    iget v5, v5, Landroid/graphics/RectF;->top:F

    goto :goto_4

    :goto_5
    iget v5, v2, Landroid/graphics/RectF;->right:F

    cmpl-float v5, v5, v7

    if-lez v5, :cond_11

    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    iget v5, v5, Landroid/graphics/RectF;->right:F

    add-float v5, v5, v34

    :goto_6
    move/from16 v37, v5

    goto :goto_7

    :cond_11
    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    iget v5, v5, Landroid/graphics/RectF;->right:F

    goto :goto_6

    :goto_7
    iget v5, v2, Landroid/graphics/RectF;->bottom:F

    cmpl-float v5, v5, v7

    if-lez v5, :cond_12

    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    iget v5, v5, Landroid/graphics/RectF;->bottom:F

    add-float v5, v5, v34

    :goto_8
    move/from16 v38, v5

    const/16 v5, 0x8

    goto :goto_9

    :cond_12
    iget-object v5, v0, LAs;->l:Landroid/graphics/RectF;

    iget v5, v5, Landroid/graphics/RectF;->bottom:F

    goto :goto_8

    :goto_9
    new-array v7, v5, [F

    aput v8, v7, v16

    aput v10, v7, v17

    aput v22, v7, v18

    aput v23, v7, v20

    aput v24, v7, v41

    aput v25, v7, v31

    aput v26, v7, v32

    aput v27, v7, v33

    move-object/from16 v34, v3

    move-object/from16 v40, v6

    move-object/from16 v39, v7

    invoke-virtual/range {v34 .. v40}, Landroid/graphics/Path;->addRoundRect(FFFF[FLandroid/graphics/Path$Direction;)V

    move-object/from16 v3, v40

    iget-object v5, v0, LAs;->g:Landroid/graphics/Path;

    iget-object v6, v0, LAs;->m:Landroid/graphics/RectF;

    iget v7, v1, LAG;->a:F

    iget v1, v1, LAG;->b:F

    move/from16 v34, v1

    iget v1, v9, LAG;->a:F

    iget v9, v9, LAG;->b:F

    move/from16 v35, v1

    iget v1, v4, LAG;->a:F

    iget v4, v4, LAG;->b:F

    move/from16 v36, v1

    iget v1, v13, LAG;->a:F

    iget v13, v13, LAG;->b:F

    move/from16 v37, v1

    move/from16 v38, v4

    const/16 v1, 0x8

    new-array v4, v1, [F

    aput v7, v4, v16

    aput v34, v4, v17

    aput v35, v4, v18

    aput v9, v4, v20

    aput v36, v4, v41

    aput v38, v4, v31

    aput v37, v4, v32

    aput v13, v4, v33

    invoke-virtual {v5, v6, v4, v3}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    iget-object v1, v0, LAs;->a:LOX1;

    const/high16 v4, 0x40000000    # 2.0f

    if-eqz v1, :cond_13

    const/16 v5, 0x8

    invoke-virtual {v1, v5}, LOX1;->a(I)F

    move-result v1

    div-float v7, v1, v4

    goto :goto_a

    :cond_13
    const/4 v7, 0x0

    :goto_a
    iget-object v1, v0, LAs;->h:Landroid/graphics/Path;

    iget-object v5, v0, LAs;->n:Landroid/graphics/RectF;

    add-float v6, v28, v7

    add-float v9, v21, v7

    add-float v13, v12, v7

    add-float v34, v11, v7

    add-float v35, v30, v7

    add-float v36, v29, v7

    add-float v37, v15, v7

    add-float/2addr v7, v14

    move/from16 v38, v4

    move/from16 v39, v6

    const/16 v4, 0x8

    new-array v6, v4, [F

    aput v39, v6, v16

    aput v9, v6, v17

    aput v13, v6, v18

    aput v34, v6, v20

    aput v35, v6, v41

    aput v36, v6, v31

    aput v37, v6, v32

    aput v7, v6, v33

    invoke-virtual {v1, v5, v6, v3}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    iget-object v1, v0, LAs;->k:Landroid/graphics/Path;

    iget-object v4, v0, LAs;->o:Landroid/graphics/RectF;

    iget v5, v2, Landroid/graphics/RectF;->left:F

    mul-float v5, v5, v19

    sub-float v6, v28, v5

    iget v7, v2, Landroid/graphics/RectF;->top:F

    mul-float v7, v7, v19

    sub-float v9, v21, v7

    iget v13, v2, Landroid/graphics/RectF;->right:F

    mul-float v13, v13, v19

    sub-float/2addr v12, v13

    sub-float/2addr v11, v7

    sub-float v7, v30, v13

    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    mul-float v2, v2, v19

    sub-float v13, v29, v2

    sub-float/2addr v15, v5

    sub-float/2addr v14, v2

    const/16 v5, 0x8

    new-array v2, v5, [F

    aput v6, v2, v16

    aput v9, v2, v17

    aput v12, v2, v18

    aput v11, v2, v20

    aput v7, v2, v41

    aput v13, v2, v31

    aput v15, v2, v32

    aput v14, v2, v33

    invoke-virtual {v1, v4, v2, v3}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    iget-object v1, v0, LAs;->p:Landroid/graphics/PointF;

    if-nez v1, :cond_14

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    iput-object v1, v0, LAs;->p:Landroid/graphics/PointF;

    :cond_14
    iget-object v1, v0, LAs;->p:Landroid/graphics/PointF;

    iget-object v2, v0, LAs;->l:Landroid/graphics/RectF;

    iget v3, v2, Landroid/graphics/RectF;->left:F

    iput v3, v1, Landroid/graphics/PointF;->x:F

    iget v2, v2, Landroid/graphics/RectF;->top:F

    iput v2, v1, Landroid/graphics/PointF;->y:F

    float-to-double v4, v3

    float-to-double v6, v2

    mul-float v8, v8, v38

    add-float/2addr v8, v3

    float-to-double v8, v8

    mul-float v10, v10, v38

    add-float/2addr v10, v2

    float-to-double v2, v10

    iget-object v10, v0, LAs;->m:Landroid/graphics/RectF;

    iget v11, v10, Landroid/graphics/RectF;->left:F

    float-to-double v11, v11

    iget v10, v10, Landroid/graphics/RectF;->top:F

    float-to-double v13, v10

    move-wide/from16 v51, v4

    move-wide/from16 v53, v6

    move-object/from16 v55, v1

    move-wide/from16 v45, v2

    move-wide/from16 v39, v4

    move-wide/from16 v41, v6

    move-wide/from16 v43, v8

    move-wide/from16 v47, v11

    move-wide/from16 v49, v13

    invoke-static/range {v39 .. v55}, LAs;->f(DDDDDDDDLandroid/graphics/PointF;)V

    iget-object v1, v0, LAs;->s:Landroid/graphics/PointF;

    if-nez v1, :cond_15

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    iput-object v1, v0, LAs;->s:Landroid/graphics/PointF;

    :cond_15
    iget-object v1, v0, LAs;->s:Landroid/graphics/PointF;

    iget-object v2, v0, LAs;->l:Landroid/graphics/RectF;

    iget v3, v2, Landroid/graphics/RectF;->left:F

    iput v3, v1, Landroid/graphics/PointF;->x:F

    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    iput v2, v1, Landroid/graphics/PointF;->y:F

    float-to-double v4, v3

    mul-float v6, v27, v38

    sub-float v6, v2, v6

    float-to-double v6, v6

    mul-float v8, v26, v38

    add-float/2addr v8, v3

    float-to-double v8, v8

    float-to-double v2, v2

    iget-object v10, v0, LAs;->m:Landroid/graphics/RectF;

    iget v11, v10, Landroid/graphics/RectF;->left:F

    float-to-double v11, v11

    iget v10, v10, Landroid/graphics/RectF;->bottom:F

    float-to-double v13, v10

    move-wide v10, v11

    move-wide v12, v13

    move-wide v14, v4

    move-wide/from16 v16, v2

    move-wide/from16 v56, v8

    move-wide v8, v2

    move-wide v2, v4

    move-wide v4, v6

    move-wide/from16 v6, v56

    move-object/from16 v18, v1

    invoke-static/range {v2 .. v18}, LAs;->f(DDDDDDDDLandroid/graphics/PointF;)V

    iget-object v1, v0, LAs;->q:Landroid/graphics/PointF;

    if-nez v1, :cond_16

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    iput-object v1, v0, LAs;->q:Landroid/graphics/PointF;

    :cond_16
    iget-object v1, v0, LAs;->q:Landroid/graphics/PointF;

    iget-object v2, v0, LAs;->l:Landroid/graphics/RectF;

    iget v3, v2, Landroid/graphics/RectF;->right:F

    iput v3, v1, Landroid/graphics/PointF;->x:F

    iget v2, v2, Landroid/graphics/RectF;->top:F

    iput v2, v1, Landroid/graphics/PointF;->y:F

    mul-float v4, v22, v38

    sub-float v4, v3, v4

    float-to-double v4, v4

    move-wide v6, v4

    float-to-double v4, v2

    float-to-double v8, v3

    mul-float v3, v23, v38

    add-float/2addr v3, v2

    float-to-double v2, v3

    iget-object v10, v0, LAs;->m:Landroid/graphics/RectF;

    iget v11, v10, Landroid/graphics/RectF;->right:F

    float-to-double v11, v11

    iget v10, v10, Landroid/graphics/RectF;->top:F

    float-to-double v13, v10

    move-wide v10, v11

    move-wide v12, v13

    move-wide v14, v8

    move-wide/from16 v16, v4

    move-wide/from16 v56, v8

    move-wide v8, v2

    move-wide v2, v6

    move-wide/from16 v6, v56

    move-object/from16 v18, v1

    invoke-static/range {v2 .. v18}, LAs;->f(DDDDDDDDLandroid/graphics/PointF;)V

    iget-object v1, v0, LAs;->r:Landroid/graphics/PointF;

    if-nez v1, :cond_17

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    iput-object v1, v0, LAs;->r:Landroid/graphics/PointF;

    :cond_17
    iget-object v1, v0, LAs;->r:Landroid/graphics/PointF;

    iget-object v2, v0, LAs;->l:Landroid/graphics/RectF;

    iget v3, v2, Landroid/graphics/RectF;->right:F

    iput v3, v1, Landroid/graphics/PointF;->x:F

    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    iput v2, v1, Landroid/graphics/PointF;->y:F

    mul-float v4, v24, v38

    sub-float v4, v3, v4

    float-to-double v4, v4

    mul-float v6, v25, v38

    sub-float v6, v2, v6

    float-to-double v6, v6

    float-to-double v8, v3

    float-to-double v2, v2

    iget-object v10, v0, LAs;->m:Landroid/graphics/RectF;

    iget v11, v10, Landroid/graphics/RectF;->right:F

    float-to-double v11, v11

    iget v10, v10, Landroid/graphics/RectF;->bottom:F

    float-to-double v13, v10

    move-wide v10, v11

    move-wide v12, v13

    move-wide v14, v8

    move-wide/from16 v16, v2

    move-wide/from16 v56, v8

    move-wide v8, v2

    move-wide v2, v4

    move-wide v4, v6

    move-wide/from16 v6, v56

    move-object/from16 v18, v1

    invoke-static/range {v2 .. v18}, LAs;->f(DDDDDDDDLandroid/graphics/PointF;)V

    return-void
.end method

.method public final l(I)V
    .locals 1

    iget-object v0, p0, LAs;->d:LGp;

    if-eqz v0, :cond_0

    int-to-float p1, p1

    invoke-static {v0, p1}, LAs;->h(LGp;F)Landroid/graphics/DashPathEffect;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, LAs;->u:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    return-void
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LAs;->t:Z

    return-void
.end method

.method public final setAlpha(I)V
    .locals 1

    iget v0, p0, LAs;->x:I

    if-eq p1, v0, :cond_0

    iput p1, p0, LAs;->x:I

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    :cond_0
    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    return-void
.end method
