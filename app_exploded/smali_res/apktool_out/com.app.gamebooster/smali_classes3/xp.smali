.class public final Lxp;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# static fields
.field public static final synthetic z:[LqF0;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LOX1;

.field public c:LEp;

.field public d:Lsr2;

.field public final e:Lwp;

.field public f:[Ljava/lang/Integer;

.field public g:LBz;

.field public h:LXC;

.field public i:I

.field public final j:F

.field public k:Landroid/graphics/Path;

.field public final l:Landroid/graphics/Paint;

.field public m:Z

.field public n:Landroid/graphics/Path;

.field public o:Landroid/graphics/Path;

.field public p:Landroid/graphics/Path;

.field public q:Landroid/graphics/Path;

.field public r:Landroid/graphics/Path;

.field public s:Landroid/graphics/PointF;

.field public t:Landroid/graphics/PointF;

.field public u:Landroid/graphics/PointF;

.field public v:Landroid/graphics/PointF;

.field public w:Landroid/graphics/RectF;

.field public x:Landroid/graphics/RectF;

.field public y:Landroid/graphics/RectF;


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, LL31;

    const-class v1, Lxp;

    const-string v2, "borderStyle"

    const-string v3, "getBorderStyle()Lcom/facebook/react/uimanager/style/BorderStyle;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->f(LL31;)LIE0;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    sput-object v1, Lxp;->z:[LqF0;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LOX1;LEp;Lsr2;)V
    .locals 1

    sget-object v0, LGp;->a:LW81;

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    iput-object p1, p0, Lxp;->a:Landroid/content/Context;

    iput-object p2, p0, Lxp;->b:LOX1;

    iput-object p3, p0, Lxp;->c:LEp;

    iput-object p4, p0, Lxp;->d:Lsr2;

    new-instance p1, Lwp;

    invoke-direct {p1, p0}, Lwp;-><init>(Lxp;)V

    iput-object p1, p0, Lxp;->e:Lwp;

    new-instance p1, LBz;

    const/high16 p2, -0x1000000

    invoke-direct {p1, p2, p2, p2, p2}, LBz;-><init>(IIII)V

    iput-object p1, p0, Lxp;->g:LBz;

    const/16 p1, 0xff

    iput p1, p0, Lxp;->i:I

    const p1, 0x3f4ccccd    # 0.8f

    iput p1, p0, Lxp;->j:F

    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, Lxp;->l:Landroid/graphics/Paint;

    iput-boolean p2, p0, Lxp;->m:Z

    return-void
.end method

.method public static d(DDDDDDDDLandroid/graphics/PointF;)V
    .locals 21

    move-object/from16 v0, p16

    add-double v1, p0, p4

    const/4 v3, 0x2

    int-to-double v3, v3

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

    mul-double v19, v3, v15

    mul-double v19, v19, v15

    mul-double v19, v19, v9

    move-wide v15, v1

    mul-double v1, v19, v13

    mul-double v19, v9, v9

    sub-double v19, v19, v17

    mul-double v11, v11, v19

    neg-double v11, v11

    div-double/2addr v11, v7

    mul-double/2addr v3, v7

    div-double v7, v1, v3

    move-wide/from16 p0, v3

    const-wide/high16 v3, 0x4000000000000000L    # 2.0

    invoke-static {v7, v8, v3, v4}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v3

    add-double/2addr v3, v11

    invoke-static {v3, v4}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v3

    neg-double v1, v1

    div-double v1, v1, p0

    sub-double/2addr v1, v3

    mul-double/2addr v13, v1

    add-double/2addr v13, v9

    add-double/2addr v1, v15

    add-double/2addr v13, v5

    invoke-static {v1, v2}, Ljava/lang/Double;->isNaN(D)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static {v13, v14}, Ljava/lang/Double;->isNaN(D)Z

    move-result v3

    if-nez v3, :cond_0

    double-to-float v1, v1

    iput v1, v0, Landroid/graphics/PointF;->x:F

    double-to-float v1, v13

    iput v1, v0, Landroid/graphics/PointF;->y:F

    :cond_0
    return-void
.end method

.method public static e(FF)F
    .locals 1

    sub-float/2addr p0, p1

    const/4 p1, 0x0

    cmpg-float v0, p0, p1

    if-gez v0, :cond_0

    return p1

    :cond_0
    return p0
.end method

.method public static f(LGp;F)Landroid/graphics/DashPathEffect;
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result p0

    if-eqz p0, :cond_2

    const/4 v0, 0x0

    const/4 v1, 0x4

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eq p0, v4, :cond_1

    if-ne p0, v3, :cond_0

    new-instance p0, Landroid/graphics/DashPathEffect;

    new-array v1, v1, [F

    aput p1, v1, v0

    aput p1, v1, v4

    aput p1, v1, v3

    aput p1, v1, v2

    invoke-direct {p0, v1, v5}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    return-object p0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    new-instance p0, Landroid/graphics/DashPathEffect;

    int-to-float v6, v2

    mul-float/2addr p1, v6

    new-array v1, v1, [F

    aput p1, v1, v0

    aput p1, v1, v4

    aput p1, v1, v3

    aput p1, v1, v2

    invoke-direct {p0, v1, v5}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    return-object p0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method public static g(II)I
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

    shr-int/lit8 p1, p1, 0x7

    mul-int/2addr v1, p1

    shr-int/lit8 p1, v1, 0x8

    shl-int/lit8 p1, p1, 0x18

    and-int/2addr p0, v0

    or-int/2addr p0, p1

    return p0
.end method


# virtual methods
.method public final a()Landroid/graphics/RectF;
    .locals 7

    iget-object v0, p0, Lxp;->d:Lsr2;

    const/4 v1, 0x0

    if-eqz v0, :cond_4

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v2

    iget-object v3, p0, Lxp;->a:Landroid/content/Context;

    invoke-virtual {v0, v2, v3}, Lsr2;->V(ILandroid/content/Context;)Landroid/graphics/RectF;

    move-result-object v0

    new-instance v2, Landroid/graphics/RectF;

    iget v3, v0, Landroid/graphics/RectF;->left:F

    invoke-static {v3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-eqz v3, :cond_0

    move v3, v1

    goto :goto_0

    :cond_0
    iget v3, v0, Landroid/graphics/RectF;->left:F

    invoke-static {v3}, Lth0;->X(F)F

    move-result v3

    :goto_0
    iget v4, v0, Landroid/graphics/RectF;->top:F

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-eqz v4, :cond_1

    move v4, v1

    goto :goto_1

    :cond_1
    iget v4, v0, Landroid/graphics/RectF;->top:F

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    :goto_1
    iget v5, v0, Landroid/graphics/RectF;->right:F

    invoke-static {v5}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-eqz v5, :cond_2

    move v5, v1

    goto :goto_2

    :cond_2
    iget v5, v0, Landroid/graphics/RectF;->right:F

    invoke-static {v5}, Lth0;->X(F)F

    move-result v5

    :goto_2
    iget v6, v0, Landroid/graphics/RectF;->bottom:F

    invoke-static {v6}, Ljava/lang/Float;->isNaN(F)Z

    move-result v6

    if-eqz v6, :cond_3

    goto :goto_3

    :cond_3
    iget v0, v0, Landroid/graphics/RectF;->bottom:F

    invoke-static {v0}, Lth0;->X(F)F

    move-result v1

    :goto_3
    invoke-direct {v2, v3, v4, v5, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v2

    :cond_4
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0, v1, v1, v1, v1}, Landroid/graphics/RectF;-><init>(FFFF)V

    return-object v0
.end method

.method public final b(Landroid/graphics/Canvas;IFFFFFFFF)V
    .locals 1

    if-nez p2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lxp;->k:Landroid/graphics/Path;

    if-nez v0, :cond_1

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, Lxp;->k:Landroid/graphics/Path;

    :cond_1
    iget v0, p0, Lxp;->i:I

    invoke-static {p2, v0}, Lxp;->g(II)I

    move-result p2

    iget-object v0, p0, Lxp;->l:Landroid/graphics/Paint;

    invoke-virtual {v0, p2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p2, p0, Lxp;->k:Landroid/graphics/Path;

    if-eqz p2, :cond_2

    invoke-virtual {p2}, Landroid/graphics/Path;->reset()V

    :cond_2
    iget-object p2, p0, Lxp;->k:Landroid/graphics/Path;

    if-eqz p2, :cond_3

    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->moveTo(FF)V

    :cond_3
    iget-object p2, p0, Lxp;->k:Landroid/graphics/Path;

    if-eqz p2, :cond_4

    invoke-virtual {p2, p5, p6}, Landroid/graphics/Path;->lineTo(FF)V

    :cond_4
    iget-object p2, p0, Lxp;->k:Landroid/graphics/Path;

    if-eqz p2, :cond_5

    invoke-virtual {p2, p7, p8}, Landroid/graphics/Path;->lineTo(FF)V

    :cond_5
    iget-object p2, p0, Lxp;->k:Landroid/graphics/Path;

    if-eqz p2, :cond_6

    invoke-virtual {p2, p9, p10}, Landroid/graphics/Path;->lineTo(FF)V

    :cond_6
    iget-object p2, p0, Lxp;->k:Landroid/graphics/Path;

    if-eqz p2, :cond_7

    invoke-virtual {p2, p3, p4}, Landroid/graphics/Path;->lineTo(FF)V

    :cond_7
    iget-object p2, p0, Lxp;->k:Landroid/graphics/Path;

    if-eqz p2, :cond_8

    invoke-virtual {p1, p2, v0}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_8
    :goto_0
    return-void
.end method

.method public final c()LGp;
    .locals 2

    sget-object v0, Lxp;->z:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, Lxp;->e:Lwp;

    invoke-virtual {v1, p0, v0}, Ljd1;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGp;

    return-object v0
.end method

.method public final draw(Landroid/graphics/Canvas;)V
    .locals 55

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "canvas"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Lxp;->c()LGp;

    move-result-object v2

    const/4 v11, 0x0

    iget-object v4, v0, Lxp;->b:LOX1;

    const/16 v5, 0x8

    iget-object v12, v0, Lxp;->l:Landroid/graphics/Paint;

    if-eqz v2, :cond_3

    invoke-virtual {v0}, Lxp;->c()LGp;

    move-result-object v7

    if-eqz v7, :cond_2

    if-eqz v4, :cond_0

    iget-object v7, v4, LOX1;->b:[F

    aget v7, v7, v5

    goto :goto_0

    :cond_0
    const/high16 v7, 0x7fc00000    # Float.NaN

    :goto_0
    invoke-static {v7}, Ljava/lang/Float;->isNaN(F)Z

    move-result v8

    if-nez v8, :cond_1

    goto :goto_1

    :cond_1
    move v7, v11

    :goto_1
    invoke-static {v2, v7}, Lxp;->f(LGp;F)Landroid/graphics/DashPathEffect;

    move-result-object v2

    goto :goto_2

    :cond_2
    const/4 v2, 0x0

    :goto_2
    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    :cond_3
    iget-object v2, v0, Lxp;->f:[Ljava/lang/Integer;

    const/4 v9, 0x3

    const/4 v10, 0x5

    iget-object v15, v0, Lxp;->a:Landroid/content/Context;

    const/4 v3, 0x0

    const/4 v6, 0x2

    const/16 v18, 0x4

    const/4 v13, 0x1

    if-eqz v2, :cond_3d

    const/16 v19, 0x7

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v7

    const/16 v20, 0x6

    const-string v8, "context"

    invoke-static {v15, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v21, 0x9

    const/16 v22, 0xb

    if-eqz v7, :cond_2a

    if-ne v7, v13, :cond_29

    const-string v7, "com.facebook.react.modules.i18nmanager.I18nUtil"

    invoke-virtual {v15, v7, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v7

    const/16 v23, 0xa

    const-string v8, "RCTI18nUtil_makeRTLFlipLeftAndRightStyles"

    invoke-interface {v7, v8, v13}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_16

    new-instance v7, LBz;

    sget-object v8, LcT0;->a:LwN;

    aget-object v8, v2, v20

    if-eqz v8, :cond_4

    :goto_3
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    goto :goto_4

    :cond_4
    aget-object v8, v2, v6

    if-eqz v8, :cond_5

    goto :goto_3

    :cond_5
    aget-object v8, v2, v19

    if-eqz v8, :cond_6

    goto :goto_3

    :cond_6
    aget-object v8, v2, v3

    if-eqz v8, :cond_7

    goto :goto_3

    :cond_7
    const/high16 v8, -0x1000000

    :goto_4
    aget-object v21, v2, v21

    if-eqz v21, :cond_8

    :goto_5
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    move-result v21

    move/from16 v24, v9

    move/from16 v9, v21

    goto :goto_6

    :cond_8
    aget-object v21, v2, v9

    if-eqz v21, :cond_9

    goto :goto_5

    :cond_9
    aget-object v21, v2, v22

    if-eqz v21, :cond_a

    goto :goto_5

    :cond_a
    aget-object v21, v2, v5

    if-eqz v21, :cond_b

    goto :goto_5

    :cond_b
    aget-object v21, v2, v3

    if-eqz v21, :cond_c

    goto :goto_5

    :cond_c
    move/from16 v24, v9

    const/high16 v9, -0x1000000

    :goto_6
    aget-object v21, v2, v10

    if-eqz v21, :cond_d

    :goto_7
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    move-result v21

    move/from16 v25, v10

    move/from16 v10, v21

    goto :goto_8

    :cond_d
    aget-object v21, v2, v13

    if-eqz v21, :cond_e

    goto :goto_7

    :cond_e
    aget-object v21, v2, v19

    if-eqz v21, :cond_f

    goto :goto_7

    :cond_f
    aget-object v21, v2, v3

    if-eqz v21, :cond_10

    goto :goto_7

    :cond_10
    move/from16 v25, v10

    const/high16 v10, -0x1000000

    :goto_8
    aget-object v21, v2, v23

    if-eqz v21, :cond_11

    :goto_9
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_a

    :cond_11
    aget-object v21, v2, v18

    if-eqz v21, :cond_12

    goto :goto_9

    :cond_12
    aget-object v21, v2, v22

    if-eqz v21, :cond_13

    goto :goto_9

    :cond_13
    aget-object v21, v2, v5

    if-eqz v21, :cond_14

    goto :goto_9

    :cond_14
    aget-object v2, v2, v3

    if-eqz v2, :cond_15

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_a

    :cond_15
    const/high16 v2, -0x1000000

    :goto_a
    invoke-direct {v7, v8, v9, v10, v2}, LBz;-><init>(IIII)V

    goto/16 :goto_1b

    :cond_16
    move/from16 v24, v9

    move/from16 v25, v10

    new-instance v7, LBz;

    sget-object v8, LcT0;->a:LwN;

    aget-object v8, v2, v20

    if-eqz v8, :cond_17

    :goto_b
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    goto :goto_c

    :cond_17
    aget-object v8, v2, v13

    if-eqz v8, :cond_18

    goto :goto_b

    :cond_18
    aget-object v8, v2, v19

    if-eqz v8, :cond_19

    goto :goto_b

    :cond_19
    aget-object v8, v2, v3

    if-eqz v8, :cond_1a

    goto :goto_b

    :cond_1a
    const/high16 v8, -0x1000000

    :goto_c
    aget-object v9, v2, v21

    if-eqz v9, :cond_1b

    :goto_d
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_e

    :cond_1b
    aget-object v9, v2, v24

    if-eqz v9, :cond_1c

    goto :goto_d

    :cond_1c
    aget-object v9, v2, v22

    if-eqz v9, :cond_1d

    goto :goto_d

    :cond_1d
    aget-object v9, v2, v5

    if-eqz v9, :cond_1e

    goto :goto_d

    :cond_1e
    aget-object v9, v2, v3

    if-eqz v9, :cond_1f

    goto :goto_d

    :cond_1f
    const/high16 v9, -0x1000000

    :goto_e
    aget-object v10, v2, v25

    if-eqz v10, :cond_20

    :goto_f
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    goto :goto_10

    :cond_20
    aget-object v10, v2, v6

    if-eqz v10, :cond_21

    goto :goto_f

    :cond_21
    aget-object v10, v2, v19

    if-eqz v10, :cond_22

    goto :goto_f

    :cond_22
    aget-object v10, v2, v3

    if-eqz v10, :cond_23

    goto :goto_f

    :cond_23
    const/high16 v10, -0x1000000

    :goto_10
    aget-object v21, v2, v23

    if-eqz v21, :cond_24

    :goto_11
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_12

    :cond_24
    aget-object v21, v2, v18

    if-eqz v21, :cond_25

    goto :goto_11

    :cond_25
    aget-object v21, v2, v22

    if-eqz v21, :cond_26

    goto :goto_11

    :cond_26
    aget-object v21, v2, v5

    if-eqz v21, :cond_27

    goto :goto_11

    :cond_27
    aget-object v2, v2, v3

    if-eqz v2, :cond_28

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_12

    :cond_28
    const/high16 v2, -0x1000000

    :goto_12
    invoke-direct {v7, v8, v9, v10, v2}, LBz;-><init>(IIII)V

    goto/16 :goto_1b

    :cond_29
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Expected resolved layout direction"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_2a
    move/from16 v24, v9

    move/from16 v25, v10

    const/16 v23, 0xa

    new-instance v7, LBz;

    sget-object v8, LcT0;->a:LwN;

    aget-object v8, v2, v25

    if-eqz v8, :cond_2b

    :goto_13
    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    goto :goto_14

    :cond_2b
    aget-object v8, v2, v13

    if-eqz v8, :cond_2c

    goto :goto_13

    :cond_2c
    aget-object v8, v2, v19

    if-eqz v8, :cond_2d

    goto :goto_13

    :cond_2d
    aget-object v8, v2, v3

    if-eqz v8, :cond_2e

    goto :goto_13

    :cond_2e
    const/high16 v8, -0x1000000

    :goto_14
    aget-object v9, v2, v21

    if-eqz v9, :cond_2f

    :goto_15
    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    goto :goto_16

    :cond_2f
    aget-object v9, v2, v24

    if-eqz v9, :cond_30

    goto :goto_15

    :cond_30
    aget-object v9, v2, v22

    if-eqz v9, :cond_31

    goto :goto_15

    :cond_31
    aget-object v9, v2, v5

    if-eqz v9, :cond_32

    goto :goto_15

    :cond_32
    aget-object v9, v2, v3

    if-eqz v9, :cond_33

    goto :goto_15

    :cond_33
    const/high16 v9, -0x1000000

    :goto_16
    aget-object v10, v2, v20

    if-eqz v10, :cond_34

    :goto_17
    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    goto :goto_18

    :cond_34
    aget-object v10, v2, v6

    if-eqz v10, :cond_35

    goto :goto_17

    :cond_35
    aget-object v10, v2, v19

    if-eqz v10, :cond_36

    goto :goto_17

    :cond_36
    aget-object v10, v2, v3

    if-eqz v10, :cond_37

    goto :goto_17

    :cond_37
    const/high16 v10, -0x1000000

    :goto_18
    aget-object v21, v2, v23

    if-eqz v21, :cond_38

    :goto_19
    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_1a

    :cond_38
    aget-object v21, v2, v18

    if-eqz v21, :cond_39

    goto :goto_19

    :cond_39
    aget-object v21, v2, v22

    if-eqz v21, :cond_3a

    goto :goto_19

    :cond_3a
    aget-object v21, v2, v5

    if-eqz v21, :cond_3b

    goto :goto_19

    :cond_3b
    aget-object v2, v2, v3

    if-eqz v2, :cond_3c

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    goto :goto_1a

    :cond_3c
    const/high16 v2, -0x1000000

    :goto_1a
    invoke-direct {v7, v8, v9, v10, v2}, LBz;-><init>(IIII)V

    goto :goto_1b

    :cond_3d
    move/from16 v24, v9

    move/from16 v25, v10

    const/16 v19, 0x7

    const/16 v20, 0x6

    iget-object v7, v0, Lxp;->g:LBz;

    :goto_1b
    iput-object v7, v0, Lxp;->g:LBz;

    iget-object v2, v0, Lxp;->c:LEp;

    if-eqz v2, :cond_7b

    invoke-virtual {v2}, LEp;->c()Z

    move-result v2

    if-ne v2, v13, :cond_7b

    iget-boolean v2, v0, Lxp;->m:Z

    const/high16 v7, 0x3f000000    # 0.5f

    if-nez v2, :cond_3e

    move/from16 v22, v3

    move/from16 v21, v7

    move/from16 v28, v11

    move-object/from16 v29, v12

    goto/16 :goto_29

    :cond_3e
    iput-boolean v3, v0, Lxp;->m:Z

    iget-object v2, v0, Lxp;->r:Landroid/graphics/Path;

    if-nez v2, :cond_3f

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    :cond_3f
    iput-object v2, v0, Lxp;->r:Landroid/graphics/Path;

    iget-object v2, v0, Lxp;->q:Landroid/graphics/Path;

    if-nez v2, :cond_40

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    :cond_40
    iput-object v2, v0, Lxp;->q:Landroid/graphics/Path;

    new-instance v2, Landroid/graphics/Path;

    invoke-direct {v2}, Landroid/graphics/Path;-><init>()V

    iput-object v2, v0, Lxp;->o:Landroid/graphics/Path;

    iget-object v2, v0, Lxp;->w:Landroid/graphics/RectF;

    if-nez v2, :cond_41

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    :cond_41
    iput-object v2, v0, Lxp;->w:Landroid/graphics/RectF;

    iget-object v2, v0, Lxp;->x:Landroid/graphics/RectF;

    if-nez v2, :cond_42

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    :cond_42
    iput-object v2, v0, Lxp;->x:Landroid/graphics/RectF;

    iget-object v2, v0, Lxp;->y:Landroid/graphics/RectF;

    if-nez v2, :cond_43

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    :cond_43
    iput-object v2, v0, Lxp;->y:Landroid/graphics/RectF;

    iget-object v2, v0, Lxp;->r:Landroid/graphics/Path;

    if-eqz v2, :cond_44

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    :cond_44
    iget-object v2, v0, Lxp;->q:Landroid/graphics/Path;

    if-eqz v2, :cond_45

    invoke-virtual {v2}, Landroid/graphics/Path;->reset()V

    :cond_45
    iget-object v2, v0, Lxp;->w:Landroid/graphics/RectF;

    if-eqz v2, :cond_46

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v8

    invoke-virtual {v2, v8}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    :cond_46
    iget-object v2, v0, Lxp;->x:Landroid/graphics/RectF;

    if-eqz v2, :cond_47

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v8

    invoke-virtual {v2, v8}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    :cond_47
    iget-object v2, v0, Lxp;->y:Landroid/graphics/RectF;

    if-eqz v2, :cond_48

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v8

    invoke-virtual {v2, v8}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    :cond_48
    invoke-virtual {v0}, Lxp;->a()Landroid/graphics/RectF;

    move-result-object v2

    iget-object v8, v0, Lxp;->g:LBz;

    iget v8, v8, LBz;->a:I

    invoke-static {v8}, Landroid/graphics/Color;->alpha(I)I

    move-result v8

    if-nez v8, :cond_49

    iget-object v8, v0, Lxp;->g:LBz;

    iget v8, v8, LBz;->b:I

    invoke-static {v8}, Landroid/graphics/Color;->alpha(I)I

    move-result v8

    if-nez v8, :cond_49

    iget-object v8, v0, Lxp;->g:LBz;

    iget v8, v8, LBz;->c:I

    invoke-static {v8}, Landroid/graphics/Color;->alpha(I)I

    move-result v8

    if-nez v8, :cond_49

    iget-object v8, v0, Lxp;->g:LBz;

    iget v8, v8, LBz;->d:I

    invoke-static {v8}, Landroid/graphics/Color;->alpha(I)I

    move-result v8

    if-eqz v8, :cond_4d

    :cond_49
    iget-object v8, v0, Lxp;->w:Landroid/graphics/RectF;

    if-eqz v8, :cond_4a

    iget v9, v8, Landroid/graphics/RectF;->top:F

    iget v10, v2, Landroid/graphics/RectF;->top:F

    add-float/2addr v9, v10

    iput v9, v8, Landroid/graphics/RectF;->top:F

    :cond_4a
    if-eqz v8, :cond_4b

    iget v9, v8, Landroid/graphics/RectF;->bottom:F

    iget v10, v2, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr v9, v10

    iput v9, v8, Landroid/graphics/RectF;->bottom:F

    :cond_4b
    if-eqz v8, :cond_4c

    iget v9, v8, Landroid/graphics/RectF;->left:F

    iget v10, v2, Landroid/graphics/RectF;->left:F

    add-float/2addr v9, v10

    iput v9, v8, Landroid/graphics/RectF;->left:F

    :cond_4c
    if-eqz v8, :cond_4d

    iget v9, v8, Landroid/graphics/RectF;->right:F

    iget v10, v2, Landroid/graphics/RectF;->right:F

    sub-float/2addr v9, v10

    iput v9, v8, Landroid/graphics/RectF;->right:F

    :cond_4d
    iget-object v8, v0, Lxp;->y:Landroid/graphics/RectF;

    if-eqz v8, :cond_4e

    iget v9, v8, Landroid/graphics/RectF;->top:F

    iget v10, v2, Landroid/graphics/RectF;->top:F

    mul-float/2addr v10, v7

    add-float/2addr v10, v9

    iput v10, v8, Landroid/graphics/RectF;->top:F

    :cond_4e
    if-eqz v8, :cond_4f

    iget v9, v8, Landroid/graphics/RectF;->bottom:F

    iget v10, v2, Landroid/graphics/RectF;->bottom:F

    mul-float/2addr v10, v7

    sub-float/2addr v9, v10

    iput v9, v8, Landroid/graphics/RectF;->bottom:F

    :cond_4f
    if-eqz v8, :cond_50

    iget v9, v8, Landroid/graphics/RectF;->left:F

    iget v10, v2, Landroid/graphics/RectF;->left:F

    mul-float/2addr v10, v7

    add-float/2addr v10, v9

    iput v10, v8, Landroid/graphics/RectF;->left:F

    :cond_50
    if-eqz v8, :cond_51

    iget v9, v8, Landroid/graphics/RectF;->right:F

    iget v10, v2, Landroid/graphics/RectF;->right:F

    mul-float/2addr v10, v7

    sub-float/2addr v9, v10

    iput v9, v8, Landroid/graphics/RectF;->right:F

    :cond_51
    iget-object v8, v0, Lxp;->c:LEp;

    if-eqz v8, :cond_54

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v9

    iget-object v10, v0, Lxp;->x:Landroid/graphics/RectF;

    if-eqz v10, :cond_52

    invoke-virtual {v10}, Landroid/graphics/RectF;->width()F

    move-result v10

    invoke-static {v10}, Lth0;->W(F)F

    move-result v10

    :goto_1c
    move/from16 v21, v7

    goto :goto_1d

    :cond_52
    move v10, v11

    goto :goto_1c

    :goto_1d
    iget-object v7, v0, Lxp;->x:Landroid/graphics/RectF;

    if-eqz v7, :cond_53

    invoke-virtual {v7}, Landroid/graphics/RectF;->height()F

    move-result v7

    invoke-static {v7}, Lth0;->W(F)F

    move-result v7

    goto :goto_1e

    :cond_53
    move v7, v11

    :goto_1e
    invoke-virtual {v8, v9, v15, v10, v7}, LEp;->d(ILandroid/content/Context;FF)LXC;

    move-result-object v7

    goto :goto_1f

    :cond_54
    move/from16 v21, v7

    const/4 v7, 0x0

    :goto_1f
    iput-object v7, v0, Lxp;->h:LXC;

    if-eqz v7, :cond_55

    iget-object v7, v7, LXC;->a:LAG;

    invoke-virtual {v7}, LAG;->a()LAG;

    move-result-object v7

    goto :goto_20

    :cond_55
    new-instance v7, LAG;

    invoke-direct {v7, v11, v11}, LAG;-><init>(FF)V

    :goto_20
    iget v8, v7, LAG;->b:F

    iget v9, v7, LAG;->a:F

    iget-object v10, v0, Lxp;->h:LXC;

    if-eqz v10, :cond_56

    iget-object v10, v10, LXC;->b:LAG;

    invoke-virtual {v10}, LAG;->a()LAG;

    move-result-object v10

    goto :goto_21

    :cond_56
    new-instance v10, LAG;

    invoke-direct {v10, v11, v11}, LAG;-><init>(FF)V

    :goto_21
    iget v15, v10, LAG;->b:F

    iget v14, v10, LAG;->a:F

    move/from16 v22, v3

    iget-object v3, v0, Lxp;->h:LXC;

    if-eqz v3, :cond_57

    iget-object v3, v3, LXC;->c:LAG;

    invoke-virtual {v3}, LAG;->a()LAG;

    move-result-object v3

    :goto_22
    move/from16 v23, v6

    goto :goto_23

    :cond_57
    new-instance v3, LAG;

    invoke-direct {v3, v11, v11}, LAG;-><init>(FF)V

    goto :goto_22

    :goto_23
    iget v6, v3, LAG;->b:F

    move/from16 v26, v13

    iget v13, v3, LAG;->a:F

    iget-object v5, v0, Lxp;->h:LXC;

    if-eqz v5, :cond_58

    iget-object v5, v5, LXC;->d:LAG;

    invoke-virtual {v5}, LAG;->a()LAG;

    move-result-object v5

    :goto_24
    move/from16 v28, v11

    goto :goto_25

    :cond_58
    new-instance v5, LAG;

    invoke-direct {v5, v11, v11}, LAG;-><init>(FF)V

    goto :goto_24

    :goto_25
    iget v11, v5, LAG;->b:F

    move-object/from16 v29, v12

    iget v12, v5, LAG;->a:F

    iget v1, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v9, v1}, Lxp;->e(FF)F

    move-result v1

    move/from16 v30, v1

    iget v1, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v8, v1}, Lxp;->e(FF)F

    move-result v1

    move/from16 v31, v1

    iget v1, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v14, v1}, Lxp;->e(FF)F

    move-result v1

    move/from16 v32, v1

    iget v1, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v15, v1}, Lxp;->e(FF)F

    move-result v1

    move/from16 v33, v1

    iget v1, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v12, v1}, Lxp;->e(FF)F

    move-result v1

    move/from16 v34, v1

    iget v1, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v11, v1}, Lxp;->e(FF)F

    move-result v1

    move/from16 v35, v1

    iget v1, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v13, v1}, Lxp;->e(FF)F

    move-result v1

    move/from16 v36, v1

    iget v1, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v6, v1}, Lxp;->e(FF)F

    move-result v1

    move/from16 v37, v1

    iget-object v1, v0, Lxp;->w:Landroid/graphics/RectF;

    move/from16 v38, v6

    if-eqz v1, :cond_59

    iget-object v6, v0, Lxp;->r:Landroid/graphics/Path;

    move/from16 v39, v8

    move/from16 v40, v9

    if-eqz v6, :cond_5a

    const/16 v8, 0x8

    new-array v9, v8, [F

    aput v30, v9, v22

    aput v31, v9, v26

    aput v32, v9, v23

    aput v33, v9, v24

    aput v34, v9, v18

    aput v35, v9, v25

    aput v36, v9, v20

    aput v37, v9, v19

    sget-object v8, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v6, v1, v9, v8}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    goto :goto_26

    :cond_59
    move/from16 v39, v8

    move/from16 v40, v9

    :cond_5a
    :goto_26
    iget-object v1, v0, Lxp;->x:Landroid/graphics/RectF;

    if-eqz v1, :cond_5b

    iget-object v6, v0, Lxp;->q:Landroid/graphics/Path;

    if-eqz v6, :cond_5b

    iget v8, v7, LAG;->a:F

    iget v7, v7, LAG;->b:F

    iget v9, v10, LAG;->a:F

    iget v10, v10, LAG;->b:F

    move/from16 v41, v7

    iget v7, v5, LAG;->a:F

    iget v5, v5, LAG;->b:F

    move/from16 v42, v5

    iget v5, v3, LAG;->a:F

    iget v3, v3, LAG;->b:F

    move/from16 v43, v3

    move/from16 v44, v5

    const/16 v3, 0x8

    new-array v5, v3, [F

    aput v8, v5, v22

    aput v41, v5, v26

    aput v9, v5, v23

    aput v10, v5, v24

    aput v7, v5, v18

    aput v42, v5, v25

    aput v44, v5, v20

    aput v43, v5, v19

    sget-object v3, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v6, v1, v5, v3}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    :cond_5b
    if-eqz v4, :cond_5c

    const/16 v3, 0x8

    invoke-virtual {v4, v3}, LOX1;->a(I)F

    move-result v1

    const/high16 v3, 0x40000000    # 2.0f

    div-float/2addr v1, v3

    goto :goto_27

    :cond_5c
    move/from16 v1, v28

    :goto_27
    iget-object v3, v0, Lxp;->o:Landroid/graphics/Path;

    if-eqz v3, :cond_5d

    new-instance v5, Landroid/graphics/RectF;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v6

    invoke-direct {v5, v6}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    add-float v9, v40, v1

    add-float v8, v39, v1

    add-float v6, v14, v1

    add-float v7, v15, v1

    add-float v10, v12, v1

    add-float v41, v11, v1

    add-float v42, v13, v1

    add-float v1, v38, v1

    move/from16 v43, v1

    move/from16 v44, v6

    const/16 v1, 0x8

    new-array v6, v1, [F

    aput v9, v6, v22

    aput v8, v6, v26

    aput v44, v6, v23

    aput v7, v6, v24

    aput v10, v6, v18

    aput v41, v6, v25

    aput v42, v6, v20

    aput v43, v6, v19

    sget-object v1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v3, v5, v6, v1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    :cond_5d
    iget-object v1, v0, Lxp;->h:LXC;

    if-eqz v1, :cond_5e

    invoke-virtual {v1}, LXC;->b()Z

    move-result v1

    move/from16 v3, v26

    if-ne v1, v3, :cond_5e

    goto :goto_28

    :cond_5e
    iget-object v1, v0, Lxp;->p:Landroid/graphics/Path;

    if-nez v1, :cond_5f

    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    :cond_5f
    iput-object v1, v0, Lxp;->p:Landroid/graphics/Path;

    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    iget-object v1, v0, Lxp;->y:Landroid/graphics/RectF;

    if-eqz v1, :cond_60

    iget-object v3, v0, Lxp;->p:Landroid/graphics/Path;

    if-eqz v3, :cond_60

    iget v5, v2, Landroid/graphics/RectF;->left:F

    mul-float v5, v5, v21

    sub-float v9, v40, v5

    iget v6, v2, Landroid/graphics/RectF;->top:F

    mul-float v6, v6, v21

    sub-float v8, v39, v6

    iget v7, v2, Landroid/graphics/RectF;->right:F

    mul-float v7, v7, v21

    sub-float/2addr v14, v7

    sub-float/2addr v15, v6

    sub-float/2addr v12, v7

    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    mul-float v2, v2, v21

    sub-float/2addr v11, v2

    sub-float/2addr v13, v5

    sub-float v6, v38, v2

    const/16 v2, 0x8

    new-array v5, v2, [F

    aput v9, v5, v22

    const/16 v26, 0x1

    aput v8, v5, v26

    aput v14, v5, v23

    aput v15, v5, v24

    aput v12, v5, v18

    aput v11, v5, v25

    aput v13, v5, v20

    aput v6, v5, v19

    sget-object v2, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v3, v1, v5, v2}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    :cond_60
    :goto_28
    iget-object v1, v0, Lxp;->w:Landroid/graphics/RectF;

    iget-object v2, v0, Lxp;->x:Landroid/graphics/RectF;

    if-eqz v1, :cond_65

    if-eqz v2, :cond_65

    iget-object v3, v0, Lxp;->u:Landroid/graphics/PointF;

    if-nez v3, :cond_61

    new-instance v3, Landroid/graphics/PointF;

    invoke-direct {v3}, Landroid/graphics/PointF;-><init>()V

    :cond_61
    iput-object v3, v0, Lxp;->u:Landroid/graphics/PointF;

    iget v5, v1, Landroid/graphics/RectF;->left:F

    iput v5, v3, Landroid/graphics/PointF;->x:F

    iget v6, v1, Landroid/graphics/RectF;->top:F

    iput v6, v3, Landroid/graphics/PointF;->y:F

    float-to-double v7, v5

    float-to-double v9, v6

    move/from16 v11, v23

    int-to-float v11, v11

    mul-float v12, v11, v30

    add-float/2addr v12, v5

    float-to-double v12, v12

    mul-float v5, v11, v31

    add-float/2addr v5, v6

    float-to-double v5, v5

    iget v14, v2, Landroid/graphics/RectF;->left:F

    float-to-double v14, v14

    move-object/from16 v54, v3

    iget v3, v2, Landroid/graphics/RectF;->top:F

    move-wide/from16 v44, v5

    float-to-double v5, v3

    move-wide/from16 v50, v7

    move-wide/from16 v52, v9

    move-wide/from16 v48, v5

    move-wide/from16 v38, v7

    move-wide/from16 v40, v9

    move-wide/from16 v42, v12

    move-wide/from16 v46, v14

    invoke-static/range {v38 .. v54}, Lxp;->d(DDDDDDDDLandroid/graphics/PointF;)V

    iget-object v3, v0, Lxp;->s:Landroid/graphics/PointF;

    if-nez v3, :cond_62

    new-instance v3, Landroid/graphics/PointF;

    invoke-direct {v3}, Landroid/graphics/PointF;-><init>()V

    :cond_62
    iput-object v3, v0, Lxp;->s:Landroid/graphics/PointF;

    iget v5, v1, Landroid/graphics/RectF;->left:F

    iput v5, v3, Landroid/graphics/PointF;->x:F

    iget v6, v1, Landroid/graphics/RectF;->bottom:F

    iput v6, v3, Landroid/graphics/PointF;->y:F

    float-to-double v7, v5

    mul-float v9, v11, v37

    sub-float v9, v6, v9

    float-to-double v9, v9

    mul-float v12, v11, v36

    add-float/2addr v12, v5

    float-to-double v12, v12

    float-to-double v5, v6

    iget v14, v2, Landroid/graphics/RectF;->left:F

    float-to-double v14, v14

    move-object/from16 v54, v3

    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    move-wide/from16 v44, v5

    float-to-double v5, v3

    move-wide/from16 v50, v7

    move-wide/from16 v52, v44

    move-wide/from16 v48, v5

    move-wide/from16 v38, v7

    move-wide/from16 v40, v9

    move-wide/from16 v42, v12

    move-wide/from16 v46, v14

    invoke-static/range {v38 .. v54}, Lxp;->d(DDDDDDDDLandroid/graphics/PointF;)V

    iget-object v3, v0, Lxp;->v:Landroid/graphics/PointF;

    if-nez v3, :cond_63

    new-instance v3, Landroid/graphics/PointF;

    invoke-direct {v3}, Landroid/graphics/PointF;-><init>()V

    :cond_63
    iput-object v3, v0, Lxp;->v:Landroid/graphics/PointF;

    iget v5, v1, Landroid/graphics/RectF;->right:F

    iput v5, v3, Landroid/graphics/PointF;->x:F

    iget v6, v1, Landroid/graphics/RectF;->top:F

    iput v6, v3, Landroid/graphics/PointF;->y:F

    mul-float v7, v11, v32

    sub-float v7, v5, v7

    float-to-double v7, v7

    float-to-double v9, v6

    float-to-double v12, v5

    mul-float v5, v11, v33

    add-float/2addr v5, v6

    float-to-double v5, v5

    iget v14, v2, Landroid/graphics/RectF;->right:F

    float-to-double v14, v14

    move-object/from16 v52, v3

    iget v3, v2, Landroid/graphics/RectF;->top:F

    move-wide/from16 v42, v5

    float-to-double v5, v3

    move-wide/from16 v48, v12

    move-wide/from16 v50, v9

    move-wide/from16 v46, v5

    move-wide/from16 v36, v7

    move-wide/from16 v38, v9

    move-wide/from16 v40, v12

    move-wide/from16 v44, v14

    invoke-static/range {v36 .. v52}, Lxp;->d(DDDDDDDDLandroid/graphics/PointF;)V

    iget-object v3, v0, Lxp;->t:Landroid/graphics/PointF;

    if-nez v3, :cond_64

    new-instance v3, Landroid/graphics/PointF;

    invoke-direct {v3}, Landroid/graphics/PointF;-><init>()V

    :cond_64
    iput-object v3, v0, Lxp;->t:Landroid/graphics/PointF;

    iget v5, v1, Landroid/graphics/RectF;->right:F

    iput v5, v3, Landroid/graphics/PointF;->x:F

    iget v1, v1, Landroid/graphics/RectF;->bottom:F

    iput v1, v3, Landroid/graphics/PointF;->y:F

    mul-float v6, v11, v34

    sub-float v6, v5, v6

    float-to-double v6, v6

    mul-float v11, v11, v35

    sub-float v8, v1, v11

    float-to-double v8, v8

    float-to-double v10, v5

    float-to-double v12, v1

    iget v1, v2, Landroid/graphics/RectF;->right:F

    float-to-double v14, v1

    iget v1, v2, Landroid/graphics/RectF;->bottom:F

    float-to-double v1, v1

    move-wide/from16 v48, v10

    move-wide/from16 v50, v12

    move-wide/from16 v46, v1

    move-object/from16 v52, v3

    move-wide/from16 v36, v6

    move-wide/from16 v38, v8

    move-wide/from16 v40, v10

    move-wide/from16 v42, v12

    move-wide/from16 v44, v14

    invoke-static/range {v36 .. v52}, Lxp;->d(DDDDDDDDLandroid/graphics/PointF;)V

    :cond_65
    :goto_29
    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    iget-object v1, v0, Lxp;->q:Landroid/graphics/Path;

    const-string v2, "Required value was null."

    if-eqz v1, :cond_7a

    move-object/from16 v3, p1

    invoke-virtual {v3, v1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z

    invoke-virtual {v0}, Lxp;->a()Landroid/graphics/RectF;

    move-result-object v11

    iget v1, v11, Landroid/graphics/RectF;->top:F

    cmpl-float v1, v1, v28

    if-gtz v1, :cond_67

    iget v1, v11, Landroid/graphics/RectF;->bottom:F

    cmpl-float v1, v1, v28

    if-gtz v1, :cond_67

    iget v1, v11, Landroid/graphics/RectF;->left:F

    cmpl-float v1, v1, v28

    if-gtz v1, :cond_67

    iget v1, v11, Landroid/graphics/RectF;->right:F

    cmpl-float v1, v1, v28

    if-lez v1, :cond_66

    goto :goto_2b

    :cond_66
    :goto_2a
    move-object v1, v3

    goto/16 :goto_34

    :cond_67
    :goto_2b
    if-eqz v4, :cond_68

    iget-object v1, v4, LOX1;->b:[F

    const/16 v27, 0x8

    aget v1, v1, v27

    move/from16 v16, v1

    goto :goto_2c

    :cond_68
    const/high16 v16, 0x7fc00000    # Float.NaN

    :goto_2c
    invoke-static/range {v16 .. v16}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_69

    move/from16 v1, v16

    goto :goto_2d

    :cond_69
    move/from16 v1, v28

    :goto_2d
    sget-object v4, LcT0;->a:LwN;

    iget-object v4, v0, Lxp;->f:[Ljava/lang/Integer;

    if-eqz v4, :cond_6a

    aget-object v4, v4, v22

    if-eqz v4, :cond_6a

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v14

    goto :goto_2e

    :cond_6a
    const/high16 v14, -0x1000000

    :goto_2e
    iget v4, v11, Landroid/graphics/RectF;->top:F

    cmpg-float v4, v4, v1

    if-nez v4, :cond_6f

    iget v4, v11, Landroid/graphics/RectF;->bottom:F

    cmpg-float v4, v4, v1

    if-nez v4, :cond_6f

    iget v4, v11, Landroid/graphics/RectF;->left:F

    cmpg-float v4, v4, v1

    if-nez v4, :cond_6f

    iget v4, v11, Landroid/graphics/RectF;->right:F

    cmpg-float v4, v4, v1

    if-nez v4, :cond_6f

    iget-object v4, v0, Lxp;->g:LBz;

    iget v5, v4, LBz;->a:I

    if-ne v5, v14, :cond_6f

    iget v5, v4, LBz;->b:I

    if-ne v5, v14, :cond_6f

    iget v5, v4, LBz;->c:I

    if-ne v5, v14, :cond_6f

    iget v4, v4, LBz;->d:I

    if-ne v4, v14, :cond_6f

    cmpl-float v4, v1, v28

    if-lez v4, :cond_66

    iget v4, v0, Lxp;->i:I

    invoke-static {v14, v4}, Lxp;->g(II)I

    move-result v4

    move-object/from16 v12, v29

    invoke-virtual {v12, v4}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v4, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v4}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    invoke-virtual {v12, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v1, v0, Lxp;->h:LXC;

    if-eqz v1, :cond_6d

    invoke-virtual {v1}, LXC;->b()Z

    move-result v1

    const/4 v4, 0x1

    if-ne v1, v4, :cond_6d

    iget-object v1, v0, Lxp;->y:Landroid/graphics/RectF;

    if-eqz v1, :cond_66

    iget-object v2, v0, Lxp;->h:LXC;

    if-eqz v2, :cond_6b

    iget-object v2, v2, LXC;->a:LAG;

    invoke-virtual {v2}, LAG;->a()LAG;

    move-result-object v2

    iget v2, v2, LAG;->a:F

    goto :goto_2f

    :cond_6b
    move/from16 v2, v28

    :goto_2f
    iget v4, v11, Landroid/graphics/RectF;->left:F

    mul-float v4, v4, v21

    sub-float/2addr v2, v4

    iget-object v4, v0, Lxp;->h:LXC;

    if-eqz v4, :cond_6c

    iget-object v4, v4, LXC;->a:LAG;

    invoke-virtual {v4}, LAG;->a()LAG;

    move-result-object v4

    iget v4, v4, LAG;->b:F

    goto :goto_30

    :cond_6c
    move/from16 v4, v28

    :goto_30
    iget v5, v11, Landroid/graphics/RectF;->top:F

    mul-float v5, v5, v21

    sub-float/2addr v4, v5

    invoke-virtual {v3, v1, v2, v4, v12}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    goto/16 :goto_2a

    :cond_6d
    iget-object v1, v0, Lxp;->p:Landroid/graphics/Path;

    if-eqz v1, :cond_6e

    invoke-virtual {v3, v1, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto/16 :goto_2a

    :cond_6e
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_6f
    move-object/from16 v12, v29

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v1, v0, Lxp;->r:Landroid/graphics/Path;

    if-eqz v1, :cond_79

    invoke-virtual {v3, v1}, Landroid/graphics/Canvas;->clipOutPath(Landroid/graphics/Path;)Z

    iget-object v1, v0, Lxp;->x:Landroid/graphics/RectF;

    if-eqz v1, :cond_78

    iget v3, v1, Landroid/graphics/RectF;->left:F

    iget v12, v1, Landroid/graphics/RectF;->right:F

    iget v13, v1, Landroid/graphics/RectF;->top:F

    iget v14, v1, Landroid/graphics/RectF;->bottom:F

    iget-object v15, v0, Lxp;->u:Landroid/graphics/PointF;

    if-eqz v15, :cond_77

    iget-object v1, v0, Lxp;->v:Landroid/graphics/PointF;

    if-eqz v1, :cond_76

    iget-object v4, v0, Lxp;->s:Landroid/graphics/PointF;

    if-eqz v4, :cond_75

    iget-object v5, v0, Lxp;->t:Landroid/graphics/PointF;

    if-eqz v5, :cond_74

    iget v2, v11, Landroid/graphics/RectF;->left:F

    cmpl-float v2, v2, v28

    iget v6, v0, Lxp;->j:F

    if-lez v2, :cond_70

    sub-float v2, v13, v6

    move-object v7, v5

    iget v5, v15, Landroid/graphics/PointF;->x:F

    iget v8, v15, Landroid/graphics/PointF;->y:F

    sub-float/2addr v8, v6

    move-object v9, v7

    iget v7, v4, Landroid/graphics/PointF;->x:F

    iget v10, v4, Landroid/graphics/PointF;->y:F

    add-float/2addr v10, v6

    move/from16 v16, v6

    move v6, v8

    move v8, v10

    add-float v10, v14, v16

    move-object/from16 v17, v1

    iget-object v1, v0, Lxp;->g:LBz;

    iget v1, v1, LBz;->a:I

    move-object/from16 v18, v9

    move v9, v3

    move/from16 v19, v12

    move-object/from16 v12, v17

    move/from16 v17, v14

    move-object/from16 v14, v18

    move/from16 v18, v16

    move/from16 v16, v13

    move-object v13, v4

    move v4, v2

    move v2, v1

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v10}, Lxp;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    :goto_31
    move/from16 v20, v3

    goto :goto_32

    :cond_70
    move/from16 v18, v6

    move/from16 v19, v12

    move/from16 v16, v13

    move/from16 v17, v14

    move-object v12, v1

    move-object v13, v4

    move-object v14, v5

    goto :goto_31

    :goto_32
    iget v1, v11, Landroid/graphics/RectF;->top:F

    cmpl-float v1, v1, v28

    if-lez v1, :cond_71

    sub-float v3, v20, v18

    iget v1, v15, Landroid/graphics/PointF;->x:F

    sub-float v5, v1, v18

    iget v6, v15, Landroid/graphics/PointF;->y:F

    iget v1, v12, Landroid/graphics/PointF;->x:F

    add-float v7, v1, v18

    iget v8, v12, Landroid/graphics/PointF;->y:F

    add-float v9, v19, v18

    iget-object v1, v0, Lxp;->g:LBz;

    iget v2, v1, LBz;->b:I

    move/from16 v10, v16

    move-object/from16 v1, p1

    move/from16 v4, v16

    invoke-virtual/range {v0 .. v10}, Lxp;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    :cond_71
    iget v1, v11, Landroid/graphics/RectF;->right:F

    cmpl-float v1, v1, v28

    if-lez v1, :cond_72

    sub-float v4, v16, v18

    iget v5, v12, Landroid/graphics/PointF;->x:F

    iget v1, v12, Landroid/graphics/PointF;->y:F

    sub-float v6, v1, v18

    iget v7, v14, Landroid/graphics/PointF;->x:F

    iget v1, v14, Landroid/graphics/PointF;->y:F

    add-float v8, v1, v18

    add-float v10, v17, v18

    iget-object v1, v0, Lxp;->g:LBz;

    iget v2, v1, LBz;->c:I

    move/from16 v9, v19

    move-object/from16 v1, p1

    move/from16 v3, v19

    invoke-virtual/range {v0 .. v10}, Lxp;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    goto :goto_33

    :cond_72
    move/from16 v3, v19

    :goto_33
    iget v1, v11, Landroid/graphics/RectF;->bottom:F

    cmpl-float v1, v1, v28

    if-lez v1, :cond_73

    sub-float v1, v20, v18

    iget v2, v13, Landroid/graphics/PointF;->x:F

    sub-float v5, v2, v18

    iget v6, v13, Landroid/graphics/PointF;->y:F

    iget v2, v14, Landroid/graphics/PointF;->x:F

    add-float v7, v2, v18

    iget v8, v14, Landroid/graphics/PointF;->y:F

    add-float v9, v3, v18

    iget-object v2, v0, Lxp;->g:LBz;

    iget v2, v2, LBz;->d:I

    move/from16 v10, v17

    move v3, v1

    move/from16 v4, v17

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v10}, Lxp;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    goto :goto_34

    :cond_73
    move-object/from16 v1, p1

    :goto_34
    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    return-void

    :cond_74
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_75
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_76
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_77
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_78
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_79
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_7a
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_7b
    move/from16 v22, v3

    invoke-virtual {v0}, Lxp;->a()Landroid/graphics/RectF;

    move-result-object v2

    iget v3, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v11

    iget v3, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v13

    iget v3, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v14

    iget v3, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v3}, Lfk0;->l0(F)I

    move-result v15

    if-gtz v11, :cond_7c

    if-gtz v14, :cond_7c

    if-gtz v13, :cond_7c

    if-lez v15, :cond_95

    :cond_7c
    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v3

    const-string v4, "getBounds(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget v4, v3, Landroid/graphics/Rect;->left:I

    iget v5, v3, Landroid/graphics/Rect;->top:I

    iget-object v6, v0, Lxp;->g:LBz;

    iget v7, v6, LBz;->a:I

    iget v8, v6, LBz;->b:I

    iget v9, v6, LBz;->c:I

    iget v6, v6, LBz;->d:I

    invoke-static {v7}, Landroid/graphics/Color;->alpha(I)I

    move-result v10

    move/from16 v16, v6

    const/16 v6, 0xff

    if-lt v10, v6, :cond_86

    invoke-static {v8}, Landroid/graphics/Color;->alpha(I)I

    move-result v10

    if-lt v10, v6, :cond_86

    invoke-static {v9}, Landroid/graphics/Color;->alpha(I)I

    move-result v10

    if-lt v10, v6, :cond_86

    invoke-static/range {v16 .. v16}, Landroid/graphics/Color;->alpha(I)I

    move-result v10

    if-ge v10, v6, :cond_7d

    goto :goto_3c

    :cond_7d
    const/4 v6, -0x1

    if-lez v11, :cond_7e

    move v10, v7

    goto :goto_35

    :cond_7e
    move v10, v6

    :goto_35
    if-lez v13, :cond_7f

    move/from16 v17, v8

    goto :goto_36

    :cond_7f
    move/from16 v17, v6

    :goto_36
    and-int v10, v10, v17

    if-lez v14, :cond_80

    move/from16 v17, v9

    goto :goto_37

    :cond_80
    move/from16 v17, v6

    :goto_37
    and-int v10, v10, v17

    if-lez v15, :cond_81

    move/from16 v6, v16

    :cond_81
    and-int/2addr v6, v10

    if-lez v11, :cond_82

    goto :goto_38

    :cond_82
    move/from16 v7, v22

    :goto_38
    if-lez v13, :cond_83

    goto :goto_39

    :cond_83
    move/from16 v8, v22

    :goto_39
    or-int/2addr v7, v8

    if-lez v14, :cond_84

    goto :goto_3a

    :cond_84
    move/from16 v9, v22

    :goto_3a
    or-int/2addr v7, v9

    if-lez v15, :cond_85

    goto :goto_3b

    :cond_85
    move/from16 v16, v22

    :goto_3b
    or-int v7, v7, v16

    if-ne v6, v7, :cond_86

    goto :goto_3d

    :cond_86
    :goto_3c
    move/from16 v6, v22

    :goto_3d
    if-eqz v6, :cond_96

    invoke-static {v6}, Landroid/graphics/Color;->alpha(I)I

    move-result v7

    if-eqz v7, :cond_95

    iget v7, v3, Landroid/graphics/Rect;->right:I

    iget v3, v3, Landroid/graphics/Rect;->bottom:I

    iget v8, v0, Lxp;->i:I

    invoke-static {v6, v8}, Lxp;->g(II)I

    move-result v6

    invoke-virtual {v12, v6}, Landroid/graphics/Paint;->setColor(I)V

    sget-object v6, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v12, v6}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    new-instance v6, Landroid/graphics/Path;

    invoke-direct {v6}, Landroid/graphics/Path;-><init>()V

    iput-object v6, v0, Lxp;->n:Landroid/graphics/Path;

    if-lez v11, :cond_89

    invoke-virtual {v6}, Landroid/graphics/Path;->reset()V

    iget v6, v2, Landroid/graphics/RectF;->left:F

    invoke-static {v6}, Lfk0;->l0(F)I

    move-result v6

    invoke-virtual {v0, v6}, Lxp;->h(I)V

    int-to-float v8, v6

    invoke-virtual {v12, v8}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v8, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v8, :cond_87

    div-int/lit8 v9, v6, 0x2

    add-int/2addr v9, v4

    int-to-float v9, v9

    int-to-float v10, v5

    invoke-virtual {v8, v9, v10}, Landroid/graphics/Path;->moveTo(FF)V

    :cond_87
    iget-object v8, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v8, :cond_88

    const/16 v23, 0x2

    div-int/lit8 v6, v6, 0x2

    add-int/2addr v6, v4

    int-to-float v6, v6

    int-to-float v9, v3

    invoke-virtual {v8, v6, v9}, Landroid/graphics/Path;->lineTo(FF)V

    :cond_88
    iget-object v6, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v6, :cond_89

    invoke-virtual {v1, v6, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_89
    if-lez v13, :cond_8d

    iget-object v6, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v6, :cond_8a

    invoke-virtual {v6}, Landroid/graphics/Path;->reset()V

    :cond_8a
    iget v6, v2, Landroid/graphics/RectF;->top:F

    invoke-static {v6}, Lfk0;->l0(F)I

    move-result v6

    invoke-virtual {v0, v6}, Lxp;->h(I)V

    int-to-float v8, v6

    invoke-virtual {v12, v8}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v8, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v8, :cond_8b

    int-to-float v9, v4

    div-int/lit8 v10, v6, 0x2

    add-int/2addr v10, v5

    int-to-float v10, v10

    invoke-virtual {v8, v9, v10}, Landroid/graphics/Path;->moveTo(FF)V

    :cond_8b
    iget-object v8, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v8, :cond_8c

    int-to-float v9, v7

    const/16 v23, 0x2

    div-int/lit8 v6, v6, 0x2

    add-int/2addr v6, v5

    int-to-float v6, v6

    invoke-virtual {v8, v9, v6}, Landroid/graphics/Path;->lineTo(FF)V

    :cond_8c
    iget-object v6, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v6, :cond_8d

    invoke-virtual {v1, v6, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_8d
    if-lez v14, :cond_91

    iget-object v6, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v6, :cond_8e

    invoke-virtual {v6}, Landroid/graphics/Path;->reset()V

    :cond_8e
    iget v6, v2, Landroid/graphics/RectF;->right:F

    invoke-static {v6}, Lfk0;->l0(F)I

    move-result v6

    invoke-virtual {v0, v6}, Lxp;->h(I)V

    int-to-float v8, v6

    invoke-virtual {v12, v8}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v8, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v8, :cond_8f

    div-int/lit8 v9, v6, 0x2

    sub-int v9, v7, v9

    int-to-float v9, v9

    int-to-float v5, v5

    invoke-virtual {v8, v9, v5}, Landroid/graphics/Path;->moveTo(FF)V

    :cond_8f
    iget-object v5, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v5, :cond_90

    const/16 v23, 0x2

    div-int/lit8 v6, v6, 0x2

    sub-int v6, v7, v6

    int-to-float v6, v6

    int-to-float v8, v3

    invoke-virtual {v5, v6, v8}, Landroid/graphics/Path;->lineTo(FF)V

    :cond_90
    iget-object v5, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v5, :cond_91

    invoke-virtual {v1, v5, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_91
    if-lez v15, :cond_95

    iget-object v5, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v5, :cond_92

    invoke-virtual {v5}, Landroid/graphics/Path;->reset()V

    :cond_92
    iget v2, v2, Landroid/graphics/RectF;->bottom:F

    invoke-static {v2}, Lfk0;->l0(F)I

    move-result v2

    invoke-virtual {v0, v2}, Lxp;->h(I)V

    int-to-float v5, v2

    invoke-virtual {v12, v5}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v5, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v5, :cond_93

    int-to-float v4, v4

    div-int/lit8 v6, v2, 0x2

    sub-int v6, v3, v6

    int-to-float v6, v6

    invoke-virtual {v5, v4, v6}, Landroid/graphics/Path;->moveTo(FF)V

    :cond_93
    iget-object v4, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v4, :cond_94

    int-to-float v5, v7

    const/16 v23, 0x2

    div-int/lit8 v2, v2, 0x2

    sub-int/2addr v3, v2

    int-to-float v2, v3

    invoke-virtual {v4, v5, v2}, Landroid/graphics/Path;->lineTo(FF)V

    :cond_94
    iget-object v2, v0, Lxp;->n:Landroid/graphics/Path;

    if-eqz v2, :cond_95

    invoke-virtual {v1, v2, v12}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    :cond_95
    return-void

    :cond_96
    move/from16 v2, v22

    invoke-virtual {v12, v2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    invoke-virtual {v3}, Landroid/graphics/Rect;->width()I

    move-result v16

    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v17

    if-lez v11, :cond_97

    int-to-float v3, v4

    move v2, v4

    int-to-float v4, v5

    add-int v6, v2, v11

    int-to-float v6, v6

    add-int v7, v5, v13

    int-to-float v7, v7

    add-int v8, v5, v17

    sub-int v9, v8, v15

    int-to-float v9, v9

    int-to-float v10, v8

    iget-object v8, v0, Lxp;->g:LBz;

    iget v8, v8, LBz;->a:I

    move/from16 v18, v5

    move v5, v6

    move v6, v7

    move v7, v5

    move/from16 v19, v2

    move v2, v8

    move v8, v9

    move v9, v3

    move/from16 v20, v18

    move/from16 v18, v13

    move/from16 v13, v20

    move/from16 v20, v11

    move/from16 v11, v19

    invoke-virtual/range {v0 .. v10}, Lxp;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    goto :goto_3e

    :cond_97
    move/from16 v20, v11

    move/from16 v18, v13

    move v11, v4

    move v13, v5

    :goto_3e
    if-lez v18, :cond_98

    int-to-float v3, v11

    int-to-float v4, v13

    add-int v1, v11, v20

    int-to-float v5, v1

    add-int v1, v13, v18

    int-to-float v6, v1

    add-int v1, v11, v16

    sub-int v2, v1, v14

    int-to-float v7, v2

    int-to-float v9, v1

    iget-object v1, v0, Lxp;->g:LBz;

    iget v2, v1, LBz;->b:I

    move v8, v6

    move v10, v4

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v10}, Lxp;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    :cond_98
    if-lez v14, :cond_99

    add-int v4, v11, v16

    int-to-float v3, v4

    move v1, v4

    int-to-float v4, v13

    add-int v5, v13, v17

    int-to-float v6, v5

    sub-int/2addr v1, v14

    int-to-float v7, v1

    sub-int/2addr v5, v15

    int-to-float v8, v5

    add-int v5, v13, v18

    int-to-float v10, v5

    iget-object v1, v0, Lxp;->g:LBz;

    iget v2, v1, LBz;->c:I

    move v5, v3

    move v9, v7

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v10}, Lxp;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    :cond_99
    if-lez v15, :cond_9a

    int-to-float v3, v11

    add-int v5, v13, v17

    int-to-float v4, v5

    add-int v1, v11, v16

    move v2, v5

    int-to-float v5, v1

    sub-int/2addr v1, v14

    int-to-float v7, v1

    sub-int v1, v2, v15

    int-to-float v8, v1

    add-int v1, v11, v20

    int-to-float v9, v1

    iget-object v1, v0, Lxp;->g:LBz;

    iget v2, v1, LBz;->d:I

    move v6, v4

    move v10, v8

    move-object/from16 v1, p1

    invoke-virtual/range {v0 .. v10}, Lxp;->b(Landroid/graphics/Canvas;IFFFFFFFF)V

    :cond_9a
    const/4 v3, 0x1

    invoke-virtual {v12, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    return-void
.end method

.method public final getOpacity()I
    .locals 5

    iget-object v0, p0, Lxp;->g:LBz;

    iget v0, v0, LBz;->a:I

    iget v1, p0, Lxp;->i:I

    invoke-static {v0, v1}, Lxp;->g(II)I

    move-result v0

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    iget-object v1, p0, Lxp;->g:LBz;

    iget v1, v1, LBz;->b:I

    iget v2, p0, Lxp;->i:I

    invoke-static {v1, v2}, Lxp;->g(II)I

    move-result v1

    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    iget-object v2, p0, Lxp;->g:LBz;

    iget v2, v2, LBz;->c:I

    iget v3, p0, Lxp;->i:I

    invoke-static {v2, v3}, Lxp;->g(II)I

    move-result v2

    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    move-result v2

    iget-object v3, p0, Lxp;->g:LBz;

    iget v3, v3, LBz;->d:I

    iget v4, p0, Lxp;->i:I

    invoke-static {v3, v4}, Lxp;->g(II)I

    move-result v3

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v3

    filled-new-array {v1, v2, v3}, [I

    move-result-object v1

    invoke-static {v0, v1}, LHP;->G(I[I)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, -0x2

    return v0

    :cond_0
    iget-object v0, p0, Lxp;->g:LBz;

    iget v0, v0, LBz;->a:I

    iget v1, p0, Lxp;->i:I

    invoke-static {v0, v1}, Lxp;->g(II)I

    move-result v0

    invoke-static {v0}, Landroid/graphics/Color;->alpha(I)I

    move-result v0

    iget-object v1, p0, Lxp;->g:LBz;

    iget v1, v1, LBz;->b:I

    iget v2, p0, Lxp;->i:I

    invoke-static {v1, v2}, Lxp;->g(II)I

    move-result v1

    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    iget-object v2, p0, Lxp;->g:LBz;

    iget v2, v2, LBz;->c:I

    iget v3, p0, Lxp;->i:I

    invoke-static {v2, v3}, Lxp;->g(II)I

    move-result v2

    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    move-result v2

    iget-object v3, p0, Lxp;->g:LBz;

    iget v3, v3, LBz;->d:I

    iget v4, p0, Lxp;->i:I

    invoke-static {v3, v4}, Lxp;->g(II)I

    move-result v3

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v3

    filled-new-array {v1, v2, v3}, [I

    move-result-object v1

    const/4 v2, 0x0

    :goto_0
    const/4 v3, 0x3

    if-ge v2, v3, :cond_1

    aget v3, v1, v2

    invoke-static {v0, v3}, Ljava/lang/Math;->min(II)I

    move-result v0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/16 v1, 0xff

    if-ne v0, v1, :cond_2

    const/4 v0, -0x1

    return v0

    :cond_2
    const/4 v0, -0x3

    return v0
.end method

.method public final h(I)V
    .locals 2

    invoke-virtual {p0}, Lxp;->c()LGp;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lxp;->c()LGp;

    move-result-object v1

    if-eqz v1, :cond_0

    int-to-float p1, p1

    invoke-static {v0, p1}, Lxp;->f(LGp;F)Landroid/graphics/DashPathEffect;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iget-object v0, p0, Lxp;->l:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    :cond_1
    return-void
.end method

.method public final invalidateSelf()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lxp;->m:Z

    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    const-string v0, "bounds"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lxp;->m:Z

    return-void
.end method

.method public final setAlpha(I)V
    .locals 0

    iput p1, p0, Lxp;->i:I

    invoke-virtual {p0}, Lxp;->invalidateSelf()V

    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    return-void
.end method
