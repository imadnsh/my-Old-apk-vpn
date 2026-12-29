.class public final LdO;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:J

.field public b:I

.field public c:I

.field public final d:Ljava/lang/Cloneable;

.field public final e:Ljava/lang/Cloneable;

.field public final f:Ljava/lang/Object;

.field public g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 1

    packed-switch p1, :pswitch_data_0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 p1, 0x8

    new-array p1, p1, [B

    iput-object p1, p0, LdO;->d:Ljava/lang/Cloneable;

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LdO;->e:Ljava/lang/Cloneable;

    new-instance p1, LSl2;

    invoke-direct {p1}, LSl2;-><init>()V

    iput-object p1, p0, LdO;->f:Ljava/lang/Object;

    return-void

    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance p1, Landroid/util/SparseLongArray;

    invoke-direct {p1}, Landroid/util/SparseLongArray;-><init>()V

    iput-object p1, p0, LdO;->d:Ljava/lang/Cloneable;

    new-instance p1, Landroid/util/SparseBooleanArray;

    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object p1, p0, LdO;->e:Ljava/lang/Cloneable;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LdO;->f:Ljava/lang/Object;

    new-instance p1, LST0;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LST0;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LdO;->g:Ljava/lang/Object;

    const/4 p1, -0x1

    iput p1, p0, LdO;->b:I

    iput p1, p0, LdO;->c:I

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a(Landroid/view/MotionEvent;)V
    .locals 7

    iget-object v0, p0, LdO;->d:Ljava/lang/Cloneable;

    check-cast v0, Landroid/util/SparseLongArray;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v1

    const-wide/16 v2, 0x1

    if-eqz v1, :cond_1

    const/4 v4, 0x5

    if-eq v1, v4, :cond_1

    const/16 v4, 0x9

    if-eq v1, v4, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    move-result v1

    if-gez v1, :cond_2

    iget-wide v4, p0, LdO;->a:J

    add-long/2addr v2, v4

    iput-wide v2, p0, LdO;->a:J

    invoke-virtual {v0, p1, v4, v5}, Landroid/util/SparseLongArray;->put(IJ)V

    return-void

    :cond_1
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v4

    invoke-virtual {v0, v4}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    move-result v5

    if-gez v5, :cond_2

    iget-wide v5, p0, LdO;->a:J

    add-long/2addr v2, v5

    iput-wide v2, p0, LdO;->a:J

    invoke-virtual {v0, v4, v5, v6}, Landroid/util/SparseLongArray;->put(IJ)V

    invoke-virtual {p1, v1}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result p1

    const/4 v0, 0x3

    if-ne p1, v0, :cond_2

    iget-object p1, p0, LdO;->e:Ljava/lang/Cloneable;

    check-cast p1, Landroid/util/SparseBooleanArray;

    const/4 v0, 0x1

    invoke-virtual {p1, v4, v0}, Landroid/util/SparseBooleanArray;->put(IZ)V

    :cond_2
    :goto_0
    return-void
.end method

.method public b(Landroid/view/MotionEvent;)V
    .locals 2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v0

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getSource()I

    move-result p1

    iget v1, p0, LdO;->b:I

    if-ne v0, v1, :cond_2

    iget v1, p0, LdO;->c:I

    if-eq p1, v1, :cond_1

    goto :goto_1

    :cond_1
    :goto_0
    return-void

    :cond_2
    :goto_1
    iput v0, p0, LdO;->b:I

    iput p1, p0, LdO;->c:I

    iget-object p1, p0, LdO;->e:Ljava/lang/Cloneable;

    check-cast p1, Landroid/util/SparseBooleanArray;

    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    iget-object p1, p0, LdO;->d:Ljava/lang/Cloneable;

    check-cast p1, Landroid/util/SparseLongArray;

    invoke-virtual {p1}, Landroid/util/SparseLongArray;->clear()V

    return-void
.end method

.method public c(Landroid/view/MotionEvent;Landroidx/compose/ui/platform/AndroidComposeView;)LHw0;
    .locals 45

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v0, LdO;->d:Ljava/lang/Cloneable;

    check-cast v3, Landroid/util/SparseLongArray;

    iget-object v4, v0, LdO;->f:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    iget-object v5, v0, LdO;->e:Ljava/lang/Cloneable;

    check-cast v5, Landroid/util/SparseBooleanArray;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v6

    const/4 v7, 0x3

    if-eq v6, v7, :cond_14

    const/4 v8, 0x4

    if-eq v6, v8, :cond_14

    invoke-virtual/range {p0 .. p1}, LdO;->b(Landroid/view/MotionEvent;)V

    invoke-virtual/range {p0 .. p1}, LdO;->a(Landroid/view/MotionEvent;)V

    const/16 v9, 0xa

    const/16 v10, 0x9

    const/4 v12, 0x1

    if-eq v6, v10, :cond_1

    const/4 v13, 0x7

    if-eq v6, v13, :cond_1

    if-ne v6, v9, :cond_0

    goto :goto_0

    :cond_0
    const/4 v13, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    move v13, v12

    :goto_1
    const/16 v14, 0x8

    if-ne v6, v14, :cond_2

    move v15, v12

    goto :goto_2

    :cond_2
    const/4 v15, 0x0

    :goto_2
    if-eqz v13, :cond_3

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v11

    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v11

    invoke-virtual {v5, v11, v12}, Landroid/util/SparseBooleanArray;->put(IZ)V

    :cond_3
    if-eq v6, v12, :cond_5

    const/4 v11, 0x6

    if-eq v6, v11, :cond_4

    const/4 v6, -0x1

    goto :goto_3

    :cond_4
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v6

    goto :goto_3

    :cond_5
    const/4 v6, 0x0

    :goto_3
    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v11

    const/4 v10, 0x0

    :goto_4
    if-ge v10, v11, :cond_13

    if-nez v13, :cond_7

    if-eq v10, v6, :cond_7

    if-eqz v15, :cond_6

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getButtonState()I

    move-result v16

    if-eqz v16, :cond_7

    :cond_6
    move/from16 v26, v12

    goto :goto_5

    :cond_7
    const/16 v26, 0x0

    :goto_5
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v9

    invoke-virtual {v3, v9}, Landroid/util/SparseLongArray;->indexOfKey(I)I

    move-result v14

    if-ltz v14, :cond_8

    invoke-virtual {v3, v14}, Landroid/util/SparseLongArray;->valueAt(I)J

    move-result-wide v17

    move/from16 v35, v13

    move/from16 v36, v15

    goto :goto_6

    :cond_8
    move/from16 v35, v13

    iget-wide v12, v0, LdO;->a:J

    const-wide/16 v17, 0x1

    move/from16 v36, v15

    add-long v14, v12, v17

    iput-wide v14, v0, LdO;->a:J

    invoke-virtual {v3, v9, v12, v13}, Landroid/util/SparseLongArray;->put(IJ)V

    move-wide/from16 v17, v12

    :goto_6
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getPressure(I)F

    move-result v27

    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getX(I)F

    move-result v9

    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getY(I)F

    move-result v12

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v13, v9

    invoke-static {v12}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v9

    int-to-long v8, v9

    const/16 v15, 0x20

    shl-long/2addr v13, v15

    const-wide v20, 0xffffffffL

    and-long v8, v8, v20

    or-long/2addr v8, v13

    const/4 v13, 0x0

    invoke-static {v8, v9, v7, v13}, Lsd1;->a(JIF)J

    move-result-wide v33

    if-nez v10, :cond_9

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawX()F

    move-result v8

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getRawY()F

    move-result v9

    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    move/from16 v22, v13

    int-to-long v12, v8

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v8, v8

    shl-long/2addr v12, v15

    and-long v8, v8, v20

    or-long/2addr v8, v12

    invoke-virtual {v2, v8, v9}, Landroidx/compose/ui/platform/AndroidComposeView;->E(J)J

    move-result-wide v12

    :goto_7
    move-wide/from16 v24, v12

    goto :goto_8

    :cond_9
    move/from16 v22, v13

    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v13, 0x1d

    if-lt v12, v13, :cond_a

    invoke-static {v1, v10}, LOX0;->a(Landroid/view/MotionEvent;I)F

    move-result v8

    invoke-static {v1, v10}, LOX0;->s(Landroid/view/MotionEvent;I)F

    move-result v9

    invoke-static {v8}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v12, v8

    invoke-static {v9}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v8

    int-to-long v8, v8

    shl-long/2addr v12, v15

    and-long v8, v8, v20

    or-long/2addr v8, v12

    invoke-virtual {v2, v8, v9}, Landroidx/compose/ui/platform/AndroidComposeView;->E(J)J

    move-result-wide v12

    goto :goto_7

    :cond_a
    invoke-virtual {v2, v8, v9}, Landroidx/compose/ui/platform/AndroidComposeView;->q(J)J

    move-result-wide v12

    move-wide/from16 v24, v8

    move-wide v8, v12

    :goto_8
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v12

    if-eqz v12, :cond_f

    const/4 v13, 0x1

    if-eq v12, v13, :cond_e

    const/4 v13, 0x2

    if-eq v12, v13, :cond_d

    if-eq v12, v7, :cond_c

    const/4 v14, 0x4

    if-eq v12, v14, :cond_b

    :goto_9
    const/16 v28, 0x0

    goto :goto_a

    :cond_b
    move/from16 v28, v14

    goto :goto_a

    :cond_c
    const/4 v14, 0x4

    move/from16 v28, v13

    goto :goto_a

    :cond_d
    const/4 v14, 0x4

    move/from16 v28, v7

    goto :goto_a

    :cond_e
    const/4 v14, 0x4

    const/16 v28, 0x1

    goto :goto_a

    :cond_f
    const/4 v14, 0x4

    goto :goto_9

    :goto_a
    new-instance v12, Ljava/util/ArrayList;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getHistorySize()I

    move-result v13

    invoke-direct {v12, v13}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getHistorySize()I

    move-result v13

    const/4 v7, 0x0

    :goto_b
    if-ge v7, v13, :cond_11

    invoke-virtual {v1, v10, v7}, Landroid/view/MotionEvent;->getHistoricalX(II)F

    move-result v19

    invoke-virtual {v1, v10, v7}, Landroid/view/MotionEvent;->getHistoricalY(II)F

    move-result v23

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v29

    const v30, 0x7fffffff

    and-int v14, v29, v30

    move/from16 v29, v15

    const/high16 v15, 0x7f800000    # Float.POSITIVE_INFINITY

    if-ge v14, v15, :cond_10

    invoke-static/range {v23 .. v23}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v14

    and-int v14, v14, v30

    if-ge v14, v15, :cond_10

    invoke-static/range {v19 .. v19}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v14

    int-to-long v14, v14

    invoke-static/range {v23 .. v23}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v0

    move-object/from16 v37, v3

    int-to-long v2, v0

    shl-long v14, v14, v29

    and-long v2, v2, v20

    or-long v41, v14, v2

    new-instance v38, Lgk0;

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getHistoricalEventTime(I)J

    move-result-wide v39

    move-wide/from16 v43, v41

    invoke-direct/range {v38 .. v44}, Lgk0;-><init>(JJJ)V

    move-object/from16 v0, v38

    invoke-virtual {v12, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_10
    move-object/from16 v37, v3

    :goto_c
    add-int/lit8 v7, v7, 0x1

    const/4 v14, 0x4

    move-object/from16 v0, p0

    move-object/from16 v2, p2

    move/from16 v15, v29

    move-object/from16 v3, v37

    goto :goto_b

    :cond_11
    move-object/from16 v37, v3

    move/from16 v29, v15

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    const/16 v2, 0x8

    if-ne v0, v2, :cond_12

    const/16 v0, 0xa

    invoke-virtual {v1, v0}, Landroid/view/MotionEvent;->getAxisValue(I)F

    move-result v3

    const/16 v7, 0x9

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getAxisValue(I)F

    move-result v13

    neg-float v13, v13

    add-float v13, v13, v22

    invoke-static {v3}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v14, v3

    invoke-static {v13}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v3

    int-to-long v2, v3

    shl-long v13, v14, v29

    and-long v2, v2, v20

    or-long/2addr v2, v13

    :goto_d
    move-wide/from16 v31, v2

    goto :goto_e

    :cond_12
    const/16 v0, 0xa

    const/16 v7, 0x9

    const-wide/16 v2, 0x0

    goto :goto_d

    :goto_e
    invoke-virtual {v1, v10}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v5, v2, v3}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    move-result v29

    move-wide/from16 v18, v17

    new-instance v17, LWp1;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    move-result-wide v20

    move-wide/from16 v22, v8

    move-object/from16 v30, v12

    invoke-direct/range {v17 .. v34}, LWp1;-><init>(JJJJZFIZLjava/util/ArrayList;JJ)V

    move-object/from16 v2, v17

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v10, v10, 0x1

    const/4 v7, 0x3

    const/4 v8, 0x4

    const/4 v12, 0x1

    const/16 v14, 0x8

    move-object/from16 v2, p2

    move v9, v0

    move/from16 v13, v35

    move/from16 v15, v36

    move-object/from16 v3, v37

    move-object/from16 v0, p0

    goto/16 :goto_4

    :cond_13
    invoke-virtual/range {p0 .. p1}, LdO;->e(Landroid/view/MotionEvent;)V

    new-instance v0, LHw0;

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getEventTime()J

    const/16 v2, 0x1b

    invoke-direct {v0, v2, v4, v1}, LHw0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :cond_14
    move-object/from16 v37, v3

    invoke-virtual/range {v37 .. v37}, Landroid/util/SparseLongArray;->clear()V

    invoke-virtual {v5}, Landroid/util/SparseBooleanArray;->clear()V

    const/4 v0, 0x0

    return-object v0
.end method

.method public d(Lp50;I)J
    .locals 6

    iget-object v0, p0, LdO;->d:Ljava/lang/Cloneable;

    check-cast v0, [B

    const/4 v1, 0x0

    invoke-interface {p1, v0, v1, p2}, Lp50;->readFully([BII)V

    const-wide/16 v2, 0x0

    :goto_0
    if-ge v1, p2, :cond_0

    const/16 p1, 0x8

    shl-long/2addr v2, p1

    aget-byte p1, v0, v1

    and-int/lit16 p1, p1, 0xff

    int-to-long v4, p1

    or-long/2addr v2, v4

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-wide v2
.end method

.method public e(Landroid/view/MotionEvent;)V
    .locals 8

    iget-object v0, p0, LdO;->e:Ljava/lang/Cloneable;

    check-cast v0, Landroid/util/SparseBooleanArray;

    iget-object v1, p0, LdO;->d:Ljava/lang/Cloneable;

    check-cast v1, Landroid/util/SparseLongArray;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v2, v4, :cond_0

    const/4 v5, 0x6

    if-eq v2, v5, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v2

    invoke-virtual {p1, v2}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v2

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    move-result v5

    if-nez v5, :cond_1

    invoke-virtual {v1, v2}, Landroid/util/SparseLongArray;->delete(I)V

    invoke-virtual {v0, v2}, Landroid/util/SparseBooleanArray;->delete(I)V

    :cond_1
    :goto_0
    invoke-virtual {v1}, Landroid/util/SparseLongArray;->size()I

    move-result v2

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v5

    if-le v2, v5, :cond_4

    invoke-virtual {v1}, Landroid/util/SparseLongArray;->size()I

    move-result v2

    sub-int/2addr v2, v4

    :goto_1
    const/4 v4, -0x1

    if-ge v4, v2, :cond_4

    invoke-virtual {v1, v2}, Landroid/util/SparseLongArray;->keyAt(I)I

    move-result v4

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getPointerCount()I

    move-result v5

    move v6, v3

    :goto_2
    if-ge v6, v5, :cond_3

    invoke-virtual {p1, v6}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v7

    if-ne v7, v4, :cond_2

    goto :goto_3

    :cond_2
    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_3
    invoke-virtual {v1, v2}, Landroid/util/SparseLongArray;->removeAt(I)V

    invoke-virtual {v0, v4}, Landroid/util/SparseBooleanArray;->delete(I)V

    :goto_3
    add-int/lit8 v2, v2, -0x1

    goto :goto_1

    :cond_4
    return-void
.end method
