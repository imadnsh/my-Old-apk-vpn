.class public final LQn1;
.super Ljg0;
.source "SourceFile"


# instance fields
.field public L:D

.field public M:D

.field public N:F

.field public O:F

.field public P:LSL1;

.field public Q:F

.field public R:F

.field public final S:LO5;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljg0;-><init>()V

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, LQn1;->N:F

    iput v0, p0, LQn1;->O:F

    new-instance v0, LO5;

    const/16 v1, 0x17

    invoke-direct {v0, p0, v1}, LO5;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LQn1;->S:LO5;

    return-void
.end method


# virtual methods
.method public final B()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LQn1;->M:D

    const-wide/high16 v0, 0x3ff0000000000000L    # 1.0

    iput-wide v0, p0, LQn1;->L:D

    return-void
.end method

.method public final a(Z)V
    .locals 2

    iget v0, p0, Ljg0;->f:I

    const/4 v1, 0x4

    if-eq v0, v1, :cond_0

    invoke-virtual {p0}, LQn1;->B()V

    :cond_0
    invoke-super {p0, p1}, Ljg0;->a(Z)V

    return-void
.end method

.method public final v(Landroid/view/MotionEvent;Landroid/view/MotionEvent;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    const-string v2, "sourceEvent"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v2, v0, Ljg0;->f:I

    if-nez v2, :cond_0

    iget-object v2, v0, Ljg0;->e:Landroid/view/View;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v0}, LQn1;->B()V

    new-instance v3, LSL1;

    iget-object v4, v0, LQn1;->S:LO5;

    invoke-direct {v3, v2, v4}, LSL1;-><init>(Landroid/content/Context;LO5;)V

    iput-object v3, v0, LQn1;->P:LSL1;

    invoke-static {v2}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/ViewConfiguration;->getScaledTouchSlop()I

    move-result v2

    int-to-float v2, v2

    iput v2, v0, LQn1;->R:F

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getX()F

    move-result v2

    iput v2, v0, LQn1;->N:F

    invoke-virtual/range {p1 .. p1}, Landroid/view/MotionEvent;->getY()F

    move-result v2

    iput v2, v0, LQn1;->O:F

    invoke-virtual {v0}, Ljg0;->d()V

    :cond_0
    iget-object v2, v0, LQn1;->P:LSL1;

    const/4 v3, 0x1

    if-eqz v2, :cond_26

    iget v4, v2, LSL1;->l:I

    iget-object v5, v2, LSL1;->a:LO5;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v6

    iput-wide v6, v2, LSL1;->i:J

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v6

    iget-boolean v7, v2, LSL1;->d:Z

    if-eqz v7, :cond_1

    iget-object v7, v2, LSL1;->p:Landroid/view/GestureDetector;

    invoke-virtual {v7, v1}, Landroid/view/GestureDetector;->onTouchEvent(Landroid/view/MotionEvent;)Z

    :cond_1
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v7

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v8

    and-int/lit8 v8, v8, 0x20

    const/4 v9, 0x0

    if-eqz v8, :cond_2

    move v8, v3

    goto :goto_0

    :cond_2
    move v8, v9

    :goto_0
    iget v10, v2, LSL1;->o:I

    const/4 v11, 0x2

    if-ne v10, v11, :cond_3

    if-nez v8, :cond_3

    move v10, v3

    goto :goto_1

    :cond_3
    move v10, v9

    :goto_1
    if-eq v6, v3, :cond_5

    const/4 v12, 0x3

    if-eq v6, v12, :cond_5

    if-eqz v10, :cond_4

    goto :goto_2

    :cond_4
    move v12, v9

    goto :goto_3

    :cond_5
    :goto_2
    move v12, v3

    :goto_3
    const/4 v13, 0x0

    if-eqz v6, :cond_6

    if-eqz v12, :cond_9

    :cond_6
    iget-boolean v14, v2, LSL1;->k:Z

    if-eqz v14, :cond_7

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-boolean v9, v2, LSL1;->k:Z

    iput v13, v2, LSL1;->h:F

    iput v9, v2, LSL1;->o:I

    goto :goto_4

    :cond_7
    invoke-virtual {v2}, LSL1;->a()Z

    move-result v14

    if-eqz v14, :cond_8

    if-eqz v12, :cond_8

    iput-boolean v9, v2, LSL1;->k:Z

    iput v13, v2, LSL1;->h:F

    iput v9, v2, LSL1;->o:I

    :cond_8
    :goto_4
    if-eqz v12, :cond_9

    goto/16 :goto_13

    :cond_9
    iget-boolean v14, v2, LSL1;->k:Z

    if-nez v14, :cond_a

    iget-boolean v14, v2, LSL1;->e:Z

    if-eqz v14, :cond_a

    invoke-virtual {v2}, LSL1;->a()Z

    move-result v14

    if-nez v14, :cond_a

    if-nez v12, :cond_a

    if-eqz v8, :cond_a

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    move-result v8

    iput v8, v2, LSL1;->m:F

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    move-result v8

    iput v8, v2, LSL1;->n:F

    iput v11, v2, LSL1;->o:I

    iput v13, v2, LSL1;->h:F

    :cond_a
    const/4 v8, 0x6

    if-eqz v6, :cond_c

    if-eq v6, v8, :cond_c

    const/4 v12, 0x5

    if-eq v6, v12, :cond_c

    if-eqz v10, :cond_b

    goto :goto_5

    :cond_b
    move v10, v9

    goto :goto_6

    :cond_c
    :goto_5
    move v10, v3

    :goto_6
    if-ne v6, v8, :cond_d

    move v8, v3

    goto :goto_7

    :cond_d
    move v8, v9

    :goto_7
    if-eqz v8, :cond_e

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v12

    goto :goto_8

    :cond_e
    const/4 v12, -0x1

    :goto_8
    if-eqz v8, :cond_f

    add-int/lit8 v8, v7, -0x1

    goto :goto_9

    :cond_f
    move v8, v7

    :goto_9
    invoke-virtual {v2}, LSL1;->a()Z

    move-result v14

    if-eqz v14, :cond_11

    iget v14, v2, LSL1;->m:F

    iget v15, v2, LSL1;->n:F

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    move-result v16

    cmpg-float v16, v16, v15

    if-gez v16, :cond_10

    iput-boolean v3, v2, LSL1;->q:Z

    goto :goto_c

    :cond_10
    iput-boolean v9, v2, LSL1;->q:Z

    goto :goto_c

    :cond_11
    move v14, v9

    move v15, v13

    move/from16 v16, v15

    :goto_a
    if-ge v14, v7, :cond_13

    if-ne v12, v14, :cond_12

    goto :goto_b

    :cond_12
    invoke-virtual {v1, v14}, Landroid/view/MotionEvent;->getX(I)F

    move-result v17

    add-float v15, v17, v15

    invoke-virtual {v1, v14}, Landroid/view/MotionEvent;->getY(I)F

    move-result v17

    add-float v16, v17, v16

    :goto_b
    add-int/lit8 v14, v14, 0x1

    goto :goto_a

    :cond_13
    int-to-float v14, v8

    div-float/2addr v15, v14

    div-float v14, v16, v14

    move/from16 v19, v15

    move v15, v14

    move/from16 v14, v19

    :goto_c
    move/from16 p1, v13

    move/from16 v16, p1

    move/from16 v17, v16

    move v13, v9

    :goto_d
    if-ge v13, v7, :cond_15

    if-ne v12, v13, :cond_14

    goto :goto_e

    :cond_14
    invoke-virtual {v1, v13}, Landroid/view/MotionEvent;->getX(I)F

    move-result v18

    sub-float v18, v18, v14

    invoke-static/range {v18 .. v18}, Ljava/lang/Math;->abs(F)F

    move-result v18

    add-float v16, v18, v16

    invoke-virtual {v1, v13}, Landroid/view/MotionEvent;->getY(I)F

    move-result v18

    sub-float v18, v18, v15

    invoke-static/range {v18 .. v18}, Ljava/lang/Math;->abs(F)F

    move-result v18

    add-float v17, v18, v17

    :goto_e
    add-int/lit8 v13, v13, 0x1

    goto :goto_d

    :cond_15
    int-to-float v7, v8

    div-float v16, v16, v7

    div-float v17, v17, v7

    const/high16 v7, 0x40000000    # 2.0f

    mul-float v8, v16, v7

    mul-float v7, v7, v17

    invoke-virtual {v2}, LSL1;->a()Z

    move-result v12

    if-eqz v12, :cond_16

    goto :goto_f

    :cond_16
    float-to-double v12, v8

    float-to-double v7, v7

    invoke-static {v12, v13, v7, v8}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide v7

    double-to-float v7, v7

    :goto_f
    iget-boolean v8, v2, LSL1;->k:Z

    iput v14, v2, LSL1;->b:F

    iput v15, v2, LSL1;->c:F

    invoke-virtual {v2}, LSL1;->a()Z

    move-result v12

    if-nez v12, :cond_18

    iget-boolean v12, v2, LSL1;->k:Z

    if-eqz v12, :cond_18

    int-to-float v12, v9

    cmpg-float v12, v7, v12

    if-ltz v12, :cond_17

    if-eqz v10, :cond_18

    :cond_17
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-boolean v9, v2, LSL1;->k:Z

    iput v7, v2, LSL1;->h:F

    :cond_18
    if-eqz v10, :cond_19

    iput v7, v2, LSL1;->f:F

    iput v7, v2, LSL1;->g:F

    iput v7, v2, LSL1;->h:F

    :cond_19
    invoke-virtual {v2}, LSL1;->a()Z

    move-result v10

    if-eqz v10, :cond_1a

    move v10, v4

    goto :goto_10

    :cond_1a
    move v10, v9

    :goto_10
    iget-boolean v12, v2, LSL1;->k:Z

    if-nez v12, :cond_1c

    int-to-float v10, v10

    cmpl-float v10, v7, v10

    if-ltz v10, :cond_1c

    if-nez v8, :cond_1b

    iget v8, v2, LSL1;->h:F

    sub-float v8, v7, v8

    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    move-result v8

    int-to-float v10, v4

    cmpl-float v8, v8, v10

    if-lez v8, :cond_1c

    :cond_1b
    iput v7, v2, LSL1;->f:F

    iput v7, v2, LSL1;->g:F

    iget-wide v12, v2, LSL1;->i:J

    iput-wide v12, v2, LSL1;->j:J

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v8, v5, LO5;->b:Ljava/lang/Object;

    check-cast v8, LQn1;

    iget v10, v2, LSL1;->f:F

    iput v10, v8, LQn1;->Q:F

    iput-boolean v3, v2, LSL1;->k:Z

    :cond_1c
    if-ne v6, v11, :cond_26

    iput v7, v2, LSL1;->f:F

    iget-boolean v6, v2, LSL1;->k:Z

    if-eqz v6, :cond_25

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v5, v5, LO5;->b:Ljava/lang/Object;

    check-cast v5, LQn1;

    iget-wide v6, v5, LQn1;->L:D

    invoke-virtual {v2}, LSL1;->a()Z

    move-result v8

    const/high16 v10, 0x3f800000    # 1.0f

    if-eqz v8, :cond_22

    iget-boolean v8, v2, LSL1;->q:Z

    if-eqz v8, :cond_1d

    iget v12, v2, LSL1;->f:F

    iget v13, v2, LSL1;->g:F

    cmpg-float v12, v12, v13

    if-ltz v12, :cond_1e

    :cond_1d
    if-nez v8, :cond_1f

    iget v8, v2, LSL1;->f:F

    iget v12, v2, LSL1;->g:F

    cmpl-float v8, v8, v12

    if-lez v8, :cond_1f

    :cond_1e
    move v8, v3

    goto :goto_11

    :cond_1f
    move v8, v9

    :goto_11
    iget v12, v2, LSL1;->f:F

    iget v13, v2, LSL1;->g:F

    div-float/2addr v12, v13

    sub-float v12, v10, v12

    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    move-result v12

    const/high16 v13, 0x3f000000    # 0.5f

    mul-float/2addr v12, v13

    iget v13, v2, LSL1;->g:F

    int-to-float v4, v4

    cmpg-float v4, v13, v4

    if-gtz v4, :cond_20

    goto :goto_12

    :cond_20
    if-eqz v8, :cond_21

    add-float/2addr v10, v12

    goto :goto_12

    :cond_21
    sub-float/2addr v10, v12

    goto :goto_12

    :cond_22
    iget v4, v2, LSL1;->g:F

    cmpl-float v8, v4, p1

    if-lez v8, :cond_23

    iget v8, v2, LSL1;->f:F

    div-float v10, v8, v4

    :cond_23
    :goto_12
    float-to-double v12, v10

    mul-double/2addr v12, v6

    iput-wide v12, v5, LQn1;->L:D

    iget-wide v14, v2, LSL1;->i:J

    iget-wide v3, v2, LSL1;->j:J

    sub-long/2addr v14, v3

    long-to-double v3, v14

    const-wide v14, 0x408f400000000000L    # 1000.0

    div-double/2addr v3, v14

    const-wide/16 v14, 0x0

    cmpl-double v8, v3, v14

    if-lez v8, :cond_24

    sub-double/2addr v12, v6

    div-double/2addr v12, v3

    iput-wide v12, v5, LQn1;->M:D

    :cond_24
    iget v3, v5, LQn1;->Q:F

    iget v4, v2, LSL1;->f:F

    sub-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    iget v4, v5, LQn1;->R:F

    cmpl-float v3, v3, v4

    if-ltz v3, :cond_25

    iget v3, v5, Ljg0;->f:I

    if-ne v3, v11, :cond_25

    invoke-virtual {v5, v9}, LQn1;->a(Z)V

    :cond_25
    iget v3, v2, LSL1;->f:F

    iput v3, v2, LSL1;->g:F

    iget-wide v3, v2, LSL1;->i:J

    iput-wide v3, v2, LSL1;->j:J

    :cond_26
    :goto_13
    iget-object v2, v0, LQn1;->P:LSL1;

    if-eqz v2, :cond_28

    new-instance v3, Landroid/graphics/PointF;

    iget v4, v2, LSL1;->b:F

    iget v2, v2, LSL1;->c:F

    invoke-direct {v3, v4, v2}, Landroid/graphics/PointF;-><init>(FF)V

    iget-object v2, v0, Ljg0;->z:Llg0;

    if-eqz v2, :cond_27

    iget-object v4, v0, Ljg0;->e:Landroid/view/View;

    invoke-virtual {v2, v4, v3}, Llg0;->k(Landroid/view/View;Landroid/graphics/PointF;)V

    goto :goto_14

    :cond_27
    const/high16 v2, 0x7fc00000    # Float.NaN

    iput v2, v3, Landroid/graphics/PointF;->x:F

    iput v2, v3, Landroid/graphics/PointF;->y:F

    :goto_14
    iget v2, v3, Landroid/graphics/PointF;->x:F

    iput v2, v0, LQn1;->N:F

    iget v2, v3, Landroid/graphics/PointF;->y:F

    iput v2, v0, LQn1;->O:F

    :cond_28
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_2a

    iget v1, v0, Ljg0;->f:I

    const/4 v2, 0x4

    if-ne v1, v2, :cond_29

    invoke-virtual {v0}, Ljg0;->k()V

    return-void

    :cond_29
    invoke-virtual {v0}, Ljg0;->m()V

    :cond_2a
    return-void
.end method

.method public final y()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LQn1;->P:LSL1;

    const/high16 v0, 0x7fc00000    # Float.NaN

    iput v0, p0, LQn1;->N:F

    iput v0, p0, LQn1;->O:F

    invoke-virtual {p0}, LQn1;->B()V

    return-void
.end method
