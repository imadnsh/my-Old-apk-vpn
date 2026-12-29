.class public final Lvl;
.super Landroid/graphics/drawable/Drawable;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public b:LEp;

.field public c:Lsr2;

.field public final d:F

.field public e:Landroid/graphics/RectF;

.field public f:LXC;

.field public g:Z

.field public h:I

.field public final i:Landroid/graphics/RectF;

.field public j:Landroid/graphics/Path;

.field public k:Ljava/util/List;

.field public final l:Landroid/graphics/Paint;


# direct methods
.method public constructor <init>(Landroid/content/Context;LEp;Lsr2;)V
    .locals 0

    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    iput-object p1, p0, Lvl;->a:Landroid/content/Context;

    iput-object p2, p0, Lvl;->b:LEp;

    iput-object p3, p0, Lvl;->c:Lsr2;

    const p1, 0x3f4ccccd    # 0.8f

    iput p1, p0, Lvl;->d:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lvl;->g:Z

    new-instance p2, Landroid/graphics/RectF;

    invoke-direct {p2}, Landroid/graphics/RectF;-><init>()V

    iput-object p2, p0, Lvl;->i:Landroid/graphics/RectF;

    new-instance p2, Landroid/graphics/Paint;

    invoke-direct {p2, p1}, Landroid/graphics/Paint;-><init>(I)V

    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget p1, p0, Lvl;->h:I

    invoke-virtual {p2, p1}, Landroid/graphics/Paint;->setColor(I)V

    iput-object p2, p0, Lvl;->l:Landroid/graphics/Paint;

    return-void
.end method


# virtual methods
.method public final draw(Landroid/graphics/Canvas;)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "canvas"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-boolean v2, v0, Lvl;->g:Z

    iget-object v3, v0, Lvl;->i:Landroid/graphics/RectF;

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-nez v2, :cond_0

    goto/16 :goto_15

    :cond_0
    const/4 v2, 0x0

    iput-boolean v2, v0, Lvl;->g:Z

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v7

    invoke-virtual {v3, v7}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    iget-object v7, v0, Lvl;->c:Lsr2;

    iget-object v8, v0, Lvl;->a:Landroid/content/Context;

    if-eqz v7, :cond_1

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v9

    invoke-virtual {v7, v9, v8}, Lsr2;->V(ILandroid/content/Context;)Landroid/graphics/RectF;

    move-result-object v7

    goto :goto_0

    :cond_1
    move-object v7, v5

    :goto_0
    new-instance v9, Landroid/graphics/RectF;

    if-eqz v7, :cond_2

    iget v10, v7, Landroid/graphics/RectF;->left:F

    invoke-static {v10}, Lth0;->X(F)F

    move-result v10

    goto :goto_1

    :cond_2
    move v10, v6

    :goto_1
    if-eqz v7, :cond_3

    iget v11, v7, Landroid/graphics/RectF;->top:F

    invoke-static {v11}, Lth0;->X(F)F

    move-result v11

    goto :goto_2

    :cond_3
    move v11, v6

    :goto_2
    if-eqz v7, :cond_4

    iget v12, v7, Landroid/graphics/RectF;->right:F

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    goto :goto_3

    :cond_4
    move v12, v6

    :goto_3
    if-eqz v7, :cond_5

    iget v7, v7, Landroid/graphics/RectF;->bottom:F

    invoke-static {v7}, Lth0;->X(F)F

    move-result v7

    goto :goto_4

    :cond_5
    move v7, v6

    :goto_4
    invoke-direct {v9, v10, v11, v12, v7}, Landroid/graphics/RectF;-><init>(FFFF)V

    iput-object v9, v0, Lvl;->e:Landroid/graphics/RectF;

    iget-object v7, v0, Lvl;->b:LEp;

    if-eqz v7, :cond_6

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v9

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v10

    invoke-virtual {v10}, Landroid/graphics/Rect;->width()I

    move-result v10

    int-to-float v10, v10

    invoke-static {v10}, Lth0;->W(F)F

    move-result v10

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v11

    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    move-result v11

    int-to-float v11, v11

    invoke-static {v11}, Lth0;->W(F)F

    move-result v11

    invoke-virtual {v7, v9, v8, v10, v11}, LEp;->d(ILandroid/content/Context;FF)LXC;

    move-result-object v7

    goto :goto_5

    :cond_6
    move-object v7, v5

    :goto_5
    iput-object v7, v0, Lvl;->f:LXC;

    iget-object v7, v0, Lvl;->e:Landroid/graphics/RectF;

    if-eqz v7, :cond_7

    iget v7, v7, Landroid/graphics/RectF;->left:F

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    goto :goto_6

    :cond_7
    move-object v7, v5

    :goto_6
    invoke-static {v6, v7}, Lbz0;->j(FLjava/lang/Float;)Z

    move-result v7

    if-eqz v7, :cond_c

    iget-object v7, v0, Lvl;->e:Landroid/graphics/RectF;

    if-eqz v7, :cond_8

    iget v7, v7, Landroid/graphics/RectF;->top:F

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    goto :goto_7

    :cond_8
    move-object v7, v5

    :goto_7
    invoke-static {v6, v7}, Lbz0;->j(FLjava/lang/Float;)Z

    move-result v7

    if-eqz v7, :cond_c

    iget-object v7, v0, Lvl;->e:Landroid/graphics/RectF;

    if-eqz v7, :cond_9

    iget v7, v7, Landroid/graphics/RectF;->right:F

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    goto :goto_8

    :cond_9
    move-object v7, v5

    :goto_8
    invoke-static {v6, v7}, Lbz0;->j(FLjava/lang/Float;)Z

    move-result v7

    if-eqz v7, :cond_c

    iget-object v7, v0, Lvl;->e:Landroid/graphics/RectF;

    if-eqz v7, :cond_a

    iget v7, v7, Landroid/graphics/RectF;->bottom:F

    invoke-static {v7}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    goto :goto_9

    :cond_a
    move-object v7, v5

    :goto_9
    invoke-static {v6, v7}, Lbz0;->j(FLjava/lang/Float;)Z

    move-result v7

    if-nez v7, :cond_b

    goto :goto_a

    :cond_b
    move v7, v2

    goto :goto_b

    :cond_c
    :goto_a
    move v7, v4

    :goto_b
    iget-object v8, v0, Lvl;->f:LXC;

    if-eqz v8, :cond_e

    invoke-virtual {v8}, LXC;->a()Z

    move-result v8

    if-ne v8, v4, :cond_e

    iget-object v8, v0, Lvl;->f:LXC;

    if-eqz v8, :cond_e

    invoke-virtual {v8}, LXC;->b()Z

    move-result v8

    if-nez v8, :cond_e

    iget-object v8, v0, Lvl;->j:Landroid/graphics/Path;

    if-nez v8, :cond_d

    new-instance v8, Landroid/graphics/Path;

    invoke-direct {v8}, Landroid/graphics/Path;-><init>()V

    :cond_d
    iput-object v8, v0, Lvl;->j:Landroid/graphics/Path;

    invoke-virtual {v8}, Landroid/graphics/Path;->reset()V

    :cond_e
    if-eqz v7, :cond_f

    iget-object v7, v0, Lvl;->b:LEp;

    if-eqz v7, :cond_f

    invoke-virtual {v7}, LEp;->c()Z

    move-result v7

    if-ne v7, v4, :cond_f

    iget v7, v3, Landroid/graphics/RectF;->left:F

    iget v8, v0, Lvl;->d:F

    add-float/2addr v7, v8

    iput v7, v3, Landroid/graphics/RectF;->left:F

    iget v7, v3, Landroid/graphics/RectF;->top:F

    add-float/2addr v7, v8

    iput v7, v3, Landroid/graphics/RectF;->top:F

    iget v7, v3, Landroid/graphics/RectF;->right:F

    sub-float/2addr v7, v8

    iput v7, v3, Landroid/graphics/RectF;->right:F

    iget v7, v3, Landroid/graphics/RectF;->bottom:F

    sub-float/2addr v7, v8

    iput v7, v3, Landroid/graphics/RectF;->bottom:F

    :cond_f
    iget-object v7, v0, Lvl;->b:LEp;

    if-eqz v7, :cond_19

    invoke-virtual {v7}, LEp;->c()Z

    move-result v7

    if-ne v7, v4, :cond_19

    iget-object v7, v0, Lvl;->f:LXC;

    if-eqz v7, :cond_10

    invoke-virtual {v7}, LXC;->b()Z

    move-result v7

    if-ne v7, v4, :cond_10

    goto/16 :goto_15

    :cond_10
    iget-object v7, v0, Lvl;->j:Landroid/graphics/Path;

    if-eqz v7, :cond_19

    iget-object v8, v0, Lvl;->f:LXC;

    if-eqz v8, :cond_11

    iget-object v8, v8, LXC;->a:LAG;

    iget v8, v8, LAG;->a:F

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    goto :goto_c

    :cond_11
    move v8, v6

    :goto_c
    iget-object v9, v0, Lvl;->f:LXC;

    if-eqz v9, :cond_12

    iget-object v9, v9, LXC;->a:LAG;

    iget v9, v9, LAG;->b:F

    invoke-static {v9}, Lth0;->X(F)F

    move-result v9

    goto :goto_d

    :cond_12
    move v9, v6

    :goto_d
    iget-object v10, v0, Lvl;->f:LXC;

    if-eqz v10, :cond_13

    iget-object v10, v10, LXC;->b:LAG;

    iget v10, v10, LAG;->a:F

    invoke-static {v10}, Lth0;->X(F)F

    move-result v10

    goto :goto_e

    :cond_13
    move v10, v6

    :goto_e
    iget-object v11, v0, Lvl;->f:LXC;

    if-eqz v11, :cond_14

    iget-object v11, v11, LXC;->b:LAG;

    iget v11, v11, LAG;->b:F

    invoke-static {v11}, Lth0;->X(F)F

    move-result v11

    goto :goto_f

    :cond_14
    move v11, v6

    :goto_f
    iget-object v12, v0, Lvl;->f:LXC;

    if-eqz v12, :cond_15

    iget-object v12, v12, LXC;->d:LAG;

    iget v12, v12, LAG;->a:F

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    goto :goto_10

    :cond_15
    move v12, v6

    :goto_10
    iget-object v13, v0, Lvl;->f:LXC;

    if-eqz v13, :cond_16

    iget-object v13, v13, LXC;->d:LAG;

    iget v13, v13, LAG;->b:F

    invoke-static {v13}, Lth0;->X(F)F

    move-result v13

    goto :goto_11

    :cond_16
    move v13, v6

    :goto_11
    iget-object v14, v0, Lvl;->f:LXC;

    if-eqz v14, :cond_17

    iget-object v14, v14, LXC;->c:LAG;

    iget v14, v14, LAG;->a:F

    invoke-static {v14}, Lth0;->X(F)F

    move-result v14

    goto :goto_12

    :cond_17
    move v14, v6

    :goto_12
    iget-object v15, v0, Lvl;->f:LXC;

    if-eqz v15, :cond_18

    iget-object v15, v15, LXC;->c:LAG;

    iget v15, v15, LAG;->b:F

    invoke-static {v15}, Lth0;->X(F)F

    move-result v15

    :goto_13
    move/from16 v16, v2

    goto :goto_14

    :cond_18
    move v15, v6

    goto :goto_13

    :goto_14
    const/16 v2, 0x8

    new-array v2, v2, [F

    aput v8, v2, v16

    aput v9, v2, v4

    const/4 v8, 0x2

    aput v10, v2, v8

    const/4 v8, 0x3

    aput v11, v2, v8

    const/4 v8, 0x4

    aput v12, v2, v8

    const/4 v8, 0x5

    aput v13, v2, v8

    const/4 v8, 0x6

    aput v14, v2, v8

    const/4 v8, 0x7

    aput v15, v2, v8

    sget-object v8, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v7, v3, v2, v8}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    :cond_19
    :goto_15
    invoke-virtual {v1}, Landroid/graphics/Canvas;->save()I

    iget-object v2, v0, Lvl;->l:Landroid/graphics/Paint;

    invoke-virtual {v2}, Landroid/graphics/Paint;->getAlpha()I

    move-result v7

    const-string v8, "Required value was null."

    if-eqz v7, :cond_1f

    iget-object v7, v0, Lvl;->f:LXC;

    if-eqz v7, :cond_1c

    invoke-virtual {v7}, LXC;->b()Z

    move-result v7

    if-ne v7, v4, :cond_1c

    iget-object v7, v0, Lvl;->b:LEp;

    if-eqz v7, :cond_1c

    invoke-virtual {v7}, LEp;->c()Z

    move-result v7

    if-ne v7, v4, :cond_1c

    iget-object v7, v0, Lvl;->f:LXC;

    if-eqz v7, :cond_1a

    iget-object v7, v7, LXC;->a:LAG;

    iget v7, v7, LAG;->a:F

    invoke-static {v7}, Lth0;->X(F)F

    move-result v7

    goto :goto_16

    :cond_1a
    move v7, v6

    :goto_16
    iget-object v9, v0, Lvl;->f:LXC;

    if-eqz v9, :cond_1b

    iget-object v9, v9, LXC;->a:LAG;

    iget v9, v9, LAG;->b:F

    invoke-static {v9}, Lth0;->X(F)F

    move-result v9

    goto :goto_17

    :cond_1b
    move v9, v6

    :goto_17
    invoke-virtual {v1, v3, v7, v9, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    goto :goto_18

    :cond_1c
    iget-object v7, v0, Lvl;->b:LEp;

    if-eqz v7, :cond_1e

    invoke-virtual {v7}, LEp;->c()Z

    move-result v7

    if-ne v7, v4, :cond_1e

    iget-object v7, v0, Lvl;->j:Landroid/graphics/Path;

    if-eqz v7, :cond_1d

    invoke-virtual {v1, v7, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto :goto_18

    :cond_1d
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1e
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    :cond_1f
    :goto_18
    const/16 v7, 0xff

    invoke-virtual {v2, v7}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object v7, v0, Lvl;->k:Ljava/util/List;

    if-eqz v7, :cond_28

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    xor-int/2addr v7, v4

    if-ne v7, v4, :cond_28

    iget-object v7, v0, Lvl;->k:Ljava/util/List;

    if-eqz v7, :cond_21

    invoke-interface {v7}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    move-object v9, v5

    :goto_19
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_22

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lxl;

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v11

    const-string v12, "getBounds(...)"

    invoke-static {v11, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v10, v10, Lxl;->a:Lfi0;

    invoke-virtual {v11}, Landroid/graphics/Rect;->width()I

    move-result v12

    int-to-float v12, v12

    invoke-virtual {v11}, Landroid/graphics/Rect;->height()I

    move-result v11

    int-to-float v11, v11

    invoke-interface {v10, v12, v11}, Lfi0;->s(FF)Landroid/graphics/Shader;

    move-result-object v10

    if-nez v9, :cond_20

    move-object v9, v10

    goto :goto_19

    :cond_20
    new-instance v11, Landroid/graphics/ComposeShader;

    sget-object v12, Landroid/graphics/PorterDuff$Mode;->SRC_OVER:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v11, v10, v9, v12}, Landroid/graphics/ComposeShader;-><init>(Landroid/graphics/Shader;Landroid/graphics/Shader;Landroid/graphics/PorterDuff$Mode;)V

    move-object v9, v11

    goto :goto_19

    :cond_21
    move-object v9, v5

    :cond_22
    invoke-virtual {v2, v9}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    iget-object v7, v0, Lvl;->f:LXC;

    if-eqz v7, :cond_25

    invoke-virtual {v7}, LXC;->b()Z

    move-result v7

    if-ne v7, v4, :cond_25

    iget-object v7, v0, Lvl;->b:LEp;

    if-eqz v7, :cond_25

    invoke-virtual {v7}, LEp;->c()Z

    move-result v7

    if-ne v7, v4, :cond_25

    iget-object v4, v0, Lvl;->f:LXC;

    if-eqz v4, :cond_23

    iget-object v4, v4, LXC;->a:LAG;

    iget v4, v4, LAG;->a:F

    invoke-static {v4}, Lth0;->X(F)F

    move-result v4

    goto :goto_1a

    :cond_23
    move v4, v6

    :goto_1a
    iget-object v7, v0, Lvl;->f:LXC;

    if-eqz v7, :cond_24

    iget-object v6, v7, LXC;->a:LAG;

    iget v6, v6, LAG;->b:F

    invoke-static {v6}, Lth0;->X(F)F

    move-result v6

    :cond_24
    invoke-virtual {v1, v3, v4, v6, v2}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    goto :goto_1b

    :cond_25
    iget-object v6, v0, Lvl;->b:LEp;

    if-eqz v6, :cond_27

    invoke-virtual {v6}, LEp;->c()Z

    move-result v6

    if-ne v6, v4, :cond_27

    iget-object v3, v0, Lvl;->j:Landroid/graphics/Path;

    if-eqz v3, :cond_26

    invoke-virtual {v1, v3, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    goto :goto_1b

    :cond_26
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v8}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_27
    invoke-virtual {v1, v3, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    :goto_1b
    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    :cond_28
    iget v3, v0, Lvl;->h:I

    invoke-static {v3}, Landroid/graphics/Color;->alpha(I)I

    move-result v3

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    invoke-virtual {v1}, Landroid/graphics/Canvas;->restore()V

    return-void
.end method

.method public final getOpacity()I
    .locals 3

    iget-object v0, p0, Lvl;->l:Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getAlpha()I

    move-result v0

    const/16 v1, 0xff

    if-ne v0, v1, :cond_0

    const/4 v0, -0x1

    return v0

    :cond_0
    const/4 v2, 0x1

    if-gt v2, v0, :cond_1

    if-ge v0, v1, :cond_1

    const/4 v0, -0x3

    return v0

    :cond_1
    const/4 v0, -0x2

    return v0
.end method

.method public final invalidateSelf()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lvl;->g:Z

    invoke-super {p0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void
.end method

.method public final onBoundsChange(Landroid/graphics/Rect;)V
    .locals 1

    const-string v0, "bounds"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/graphics/drawable/Drawable;->onBoundsChange(Landroid/graphics/Rect;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lvl;->g:Z

    return-void
.end method

.method public final setAlpha(I)V
    .locals 2

    int-to-float p1, p1

    const/high16 v0, 0x437f0000    # 255.0f

    div-float/2addr p1, v0

    iget v1, p0, Lvl;->h:I

    invoke-static {v1}, Landroid/graphics/Color;->alpha(I)I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v0

    mul-float/2addr v1, p1

    mul-float/2addr v1, v0

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result p1

    iget-object v0, p0, Lvl;->l:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    invoke-virtual {p0}, Lvl;->invalidateSelf()V

    return-void
.end method

.method public final setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 0

    return-void
.end method
