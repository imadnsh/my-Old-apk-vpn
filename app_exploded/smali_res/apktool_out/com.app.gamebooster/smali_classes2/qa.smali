.class public final Lqa;
.super LEI0;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic i:I

.field public final synthetic j:Ljava/lang/Object;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Ljava/lang/Object;

.field public final synthetic m:Ljava/lang/Object;

.field public final synthetic n:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    .locals 0

    iput p6, p0, Lqa;->i:I

    iput-object p1, p0, Lqa;->j:Ljava/lang/Object;

    iput-object p2, p0, Lqa;->k:Ljava/lang/Object;

    iput-object p3, p0, Lqa;->l:Ljava/lang/Object;

    iput-object p4, p0, Lqa;->m:Ljava/lang/Object;

    iput-object p5, p0, Lqa;->n:Ljava/lang/Object;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LEI0;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    move-object/from16 v0, p0

    iget v1, v0, Lqa;->i:I

    iget-object v2, v0, Lqa;->m:Ljava/lang/Object;

    iget-object v3, v0, Lqa;->n:Ljava/lang/Object;

    iget-object v4, v0, Lqa;->l:Ljava/lang/Object;

    iget-object v5, v0, Lqa;->k:Ljava/lang/Object;

    iget-object v6, v0, Lqa;->j:Ljava/lang/Object;

    const/4 v7, 0x1

    const/4 v8, 0x0

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, Lio/sentry/android/replay/viewhierarchy/g;

    check-cast v6, Lio/sentry/android/replay/util/d;

    iget-object v9, v6, Lio/sentry/android/replay/util/d;->c:Ljava/lang/Object;

    iget-object v10, v6, Lio/sentry/android/replay/util/d;->a:Ljava/lang/Object;

    const-string v11, "node"

    invoke-static {v1, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v11, v1, Lio/sentry/android/replay/viewhierarchy/g;->f:Landroid/graphics/Rect;

    iget-boolean v12, v1, Lio/sentry/android/replay/viewhierarchy/g;->d:Z

    if-eqz v12, :cond_15

    iget v12, v1, Lio/sentry/android/replay/viewhierarchy/g;->a:I

    if-lez v12, :cond_15

    iget v12, v1, Lio/sentry/android/replay/viewhierarchy/g;->b:I

    if-lez v12, :cond_15

    if-nez v11, :cond_0

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto/16 :goto_12

    :cond_0
    instance-of v12, v1, Lio/sentry/android/replay/viewhierarchy/d;

    const/4 v14, 0x0

    if-eqz v12, :cond_4

    invoke-static {v11}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v5, Landroid/graphics/Bitmap;

    check-cast v4, Landroid/graphics/Matrix;

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v12

    if-nez v12, :cond_3

    invoke-interface {v10}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/graphics/Bitmap;

    invoke-virtual {v12}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v12

    if-eqz v12, :cond_1

    goto :goto_0

    :cond_1
    new-instance v12, Landroid/graphics/Rect;

    invoke-direct {v12, v11}, Landroid/graphics/Rect;-><init>(Landroid/graphics/Rect;)V

    new-instance v11, Landroid/graphics/RectF;

    invoke-direct {v11, v12}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    if-eqz v4, :cond_2

    invoke-virtual {v4, v11}, Landroid/graphics/Matrix;->mapRect(Landroid/graphics/RectF;)Z

    :cond_2
    invoke-virtual {v11, v12}, Landroid/graphics/RectF;->round(Landroid/graphics/Rect;)V

    iget-object v4, v6, Lio/sentry/android/replay/util/d;->b:Ljava/lang/Object;

    invoke-interface {v4}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Canvas;

    new-instance v6, Landroid/graphics/Rect;

    invoke-direct {v6, v14, v14, v7, v7}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {v4, v5, v12, v6, v8}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    invoke-interface {v10}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Bitmap;

    invoke-virtual {v4, v14, v14}, Landroid/graphics/Bitmap;->getPixel(II)I

    move-result v13

    goto :goto_1

    :cond_3
    :goto_0
    const/high16 v13, -0x1000000

    :goto_1
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v1, v4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v15, v9

    goto/16 :goto_10

    :cond_4
    instance-of v4, v1, Lio/sentry/android/replay/viewhierarchy/f;

    if-eqz v4, :cond_13

    check-cast v1, Lio/sentry/android/replay/viewhierarchy/f;

    iget-object v4, v1, Lio/sentry/android/replay/viewhierarchy/f;->h:Lio/sentry/W1;

    if-eqz v4, :cond_a

    iget v5, v4, Lio/sentry/W1;->a:I

    packed-switch v5, :pswitch_data_1

    :goto_2
    const/high16 p1, -0x1000000

    goto/16 :goto_5

    :pswitch_0
    iget-object v5, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v5, Landroid/text/Layout;

    invoke-virtual {v5}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v6

    instance-of v6, v6, Landroid/text/Spanned;

    if-nez v6, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {v5}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v6

    const-string v7, "null cannot be cast to non-null type android.text.Spanned"

    invoke-static {v6, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Landroid/text/Spanned;

    invoke-virtual {v5}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v10

    invoke-interface {v10}, Ljava/lang/CharSequence;->length()I

    move-result v10

    const-class v12, Landroid/text/style/ForegroundColorSpan;

    invoke-interface {v6, v14, v10, v12}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [Landroid/text/style/ForegroundColorSpan;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    array-length v10, v6

    const/high16 v12, -0x80000000

    move-object/from16 v16, v8

    move v15, v14

    :goto_3
    if-ge v15, v10, :cond_8

    const/high16 p1, -0x1000000

    aget-object v13, v6, v15

    invoke-virtual {v5}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v14

    invoke-static {v14, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v14, Landroid/text/Spanned;

    invoke-interface {v14, v13}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v14

    invoke-virtual {v5}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v8

    invoke-static {v8, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Landroid/text/Spanned;

    invoke-interface {v8, v13}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v8

    const/4 v0, -0x1

    if-eq v14, v0, :cond_7

    if-ne v8, v0, :cond_6

    goto :goto_4

    :cond_6
    sub-int/2addr v8, v14

    if-le v8, v12, :cond_7

    invoke-virtual {v13}, Landroid/text/style/ForegroundColorSpan;->getForegroundColor()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    move v12, v8

    :cond_7
    :goto_4
    add-int/lit8 v15, v15, 0x1

    move-object/from16 v0, p0

    const/4 v8, 0x0

    const/4 v14, 0x0

    goto :goto_3

    :cond_8
    const/high16 p1, -0x1000000

    if-eqz v16, :cond_9

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Integer;->intValue()I

    move-result v0

    or-int v0, v0, p1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    move-object v8, v0

    goto :goto_5

    :cond_9
    const/4 v8, 0x0

    :goto_5
    if-eqz v8, :cond_b

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v13

    goto :goto_6

    :cond_a
    const/high16 p1, -0x1000000

    :cond_b
    iget-object v0, v1, Lio/sentry/android/replay/viewhierarchy/f;->i:Ljava/lang/Integer;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v13

    goto :goto_6

    :cond_c
    move/from16 v13, p1

    :goto_6
    iget v0, v1, Lio/sentry/android/replay/viewhierarchy/f;->j:I

    iget v1, v1, Lio/sentry/android/replay/viewhierarchy/f;->k:I

    if-nez v4, :cond_d

    invoke-static {v11}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    :goto_7
    move-object v15, v9

    goto/16 :goto_f

    :cond_d
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    iget v6, v4, Lio/sentry/W1;->a:I

    packed-switch v6, :pswitch_data_2

    iget-object v6, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v6, Le92;

    iget-object v6, v6, Le92;->b:LS21;

    iget v6, v6, LS21;->f:I

    goto :goto_8

    :pswitch_1
    iget-object v6, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v6, Landroid/text/Layout;

    invoke-virtual {v6}, Landroid/text/Layout;->getLineCount()I

    move-result v6

    :goto_8
    const/4 v14, 0x0

    :goto_9
    if-ge v14, v6, :cond_12

    iget v7, v4, Lio/sentry/W1;->a:I

    const/16 v10, 0x20

    packed-switch v7, :pswitch_data_3

    iget-object v7, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v7, Le92;

    iget-object v12, v7, Le92;->b:LS21;

    iget v12, v12, LS21;->d:F

    move-object v15, v9

    iget-wide v8, v7, Le92;->c:J

    shr-long/2addr v8, v10

    long-to-int v8, v8

    int-to-float v8, v8

    cmpl-float v8, v12, v8

    if-lez v8, :cond_e

    :goto_a
    const/4 v8, 0x0

    goto :goto_b

    :cond_e
    invoke-virtual {v7, v14}, Le92;->e(I)F

    move-result v8

    goto :goto_b

    :pswitch_2
    move-object v15, v9

    iget-object v7, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v7, Landroid/text/Layout;

    invoke-virtual {v7}, Landroid/text/Layout;->getEllipsizedWidth()I

    move-result v8

    if-lez v8, :cond_f

    invoke-virtual {v7}, Landroid/text/Layout;->getEllipsizedWidth()I

    move-result v8

    invoke-virtual {v7}, Landroid/text/Layout;->getWidth()I

    move-result v9

    if-ge v8, v9, :cond_f

    goto :goto_a

    :cond_f
    invoke-virtual {v7, v14}, Landroid/text/Layout;->getLineLeft(I)F

    move-result v8

    :goto_b
    float-to-int v7, v8

    iget v8, v4, Lio/sentry/W1;->a:I

    packed-switch v8, :pswitch_data_4

    iget-object v8, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v8, Le92;

    iget-object v9, v8, Le92;->b:LS21;

    iget v12, v9, LS21;->d:F

    move/from16 p1, v10

    move-object/from16 v16, v11

    iget-wide v10, v8, Le92;->c:J

    shr-long v10, v10, p1

    long-to-int v10, v10

    int-to-float v10, v10

    cmpl-float v10, v12, v10

    if-lez v10, :cond_10

    invoke-virtual {v9, v14}, LS21;->m(I)V

    iget-object v8, v9, LS21;->h:Ljava/util/ArrayList;

    invoke-static {v14, v8}, Lqh2;->M(ILjava/util/List;)I

    move-result v9

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lml1;

    iget-object v9, v8, Lml1;->a:Lda;

    iget v8, v8, Lml1;->d:I

    sub-int v8, v14, v8

    iget-object v9, v9, Lda;->d:LY82;

    iget-object v9, v9, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v9, v8}, Landroid/text/Layout;->getLineWidth(I)F

    move-result v8

    goto :goto_c

    :cond_10
    invoke-virtual {v8, v14}, Le92;->f(I)F

    move-result v8

    goto :goto_c

    :pswitch_3
    move-object/from16 v16, v11

    iget-object v8, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v8, Landroid/text/Layout;

    invoke-virtual {v8}, Landroid/text/Layout;->getEllipsizedWidth()I

    move-result v9

    if-lez v9, :cond_11

    invoke-virtual {v8}, Landroid/text/Layout;->getEllipsizedWidth()I

    move-result v9

    invoke-virtual {v8}, Landroid/text/Layout;->getWidth()I

    move-result v10

    if-ge v9, v10, :cond_11

    invoke-virtual {v8}, Landroid/text/Layout;->getEllipsizedWidth()I

    move-result v8

    int-to-float v8, v8

    goto :goto_c

    :cond_11
    invoke-virtual {v8, v14}, Landroid/text/Layout;->getLineRight(I)F

    move-result v8

    :goto_c
    float-to-int v8, v8

    iget v9, v4, Lio/sentry/W1;->a:I

    packed-switch v9, :pswitch_data_5

    iget-object v9, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v9, Le92;

    iget-object v9, v9, Le92;->b:LS21;

    invoke-virtual {v9, v14}, LS21;->f(I)F

    move-result v9

    invoke-static {v9}, Lfk0;->l0(F)I

    move-result v9

    goto :goto_d

    :pswitch_4
    iget-object v9, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v9, Landroid/text/Layout;

    invoke-virtual {v9, v14}, Landroid/text/Layout;->getLineTop(I)I

    move-result v9

    :goto_d
    iget v10, v4, Lio/sentry/W1;->a:I

    packed-switch v10, :pswitch_data_6

    iget-object v10, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v10, Le92;

    iget-object v10, v10, Le92;->b:LS21;

    invoke-virtual {v10, v14}, LS21;->b(I)F

    move-result v10

    invoke-static {v10}, Lfk0;->l0(F)I

    move-result v10

    goto :goto_e

    :pswitch_5
    iget-object v10, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v10, Landroid/text/Layout;

    invoke-virtual {v10, v14}, Landroid/text/Layout;->getLineBottom(I)I

    move-result v10

    :goto_e
    new-instance v11, Landroid/graphics/Rect;

    invoke-direct {v11}, Landroid/graphics/Rect;-><init>()V

    move-object/from16 v12, v16

    move/from16 v16, v0

    iget v0, v12, Landroid/graphics/Rect;->left:I

    add-int v0, v0, v16

    add-int/2addr v0, v7

    iput v0, v11, Landroid/graphics/Rect;->left:I

    iget v0, v12, Landroid/graphics/Rect;->left:I

    add-int v0, v0, v16

    add-int/2addr v0, v8

    iput v0, v11, Landroid/graphics/Rect;->right:I

    iget v0, v12, Landroid/graphics/Rect;->top:I

    add-int/2addr v0, v1

    add-int/2addr v0, v9

    iput v0, v11, Landroid/graphics/Rect;->top:I

    sub-int/2addr v10, v9

    add-int/2addr v10, v0

    iput v10, v11, Landroid/graphics/Rect;->bottom:I

    invoke-virtual {v5, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v14, v14, 0x1

    move-object v11, v12

    move-object v9, v15

    move/from16 v0, v16

    goto/16 :goto_9

    :cond_12
    move-object v0, v5

    goto/16 :goto_7

    :goto_f
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_10

    :cond_13
    move-object v15, v9

    move-object v12, v11

    const/high16 p1, -0x1000000

    invoke-static {v12}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v0, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_10
    iget-object v0, v5, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/List;

    iget-object v1, v5, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-interface {v15}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Paint;

    invoke-virtual {v4, v1}, Landroid/graphics/Paint;->setColor(I)V

    move-object v1, v0

    check-cast v1, Ljava/lang/Iterable;

    check-cast v3, Landroid/graphics/Canvas;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_11
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_14

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Rect;

    new-instance v5, Landroid/graphics/RectF;

    invoke-direct {v5, v4}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    invoke-interface {v15}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Paint;

    const/high16 v6, 0x41200000    # 10.0f

    invoke-virtual {v3, v5, v6, v6, v4}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    goto :goto_11

    :cond_14
    check-cast v2, Ljava/util/ArrayList;

    check-cast v0, Ljava/util/Collection;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_15
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    :goto_12
    return-object v1

    :pswitch_6
    move-object/from16 v0, p1

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v10

    check-cast v5, LV31;

    sget v0, LNL;->a:F

    invoke-interface {v5}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    xor-int/2addr v0, v7

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    invoke-interface {v5, v0}, LV31;->setValue(Ljava/lang/Object;)V

    check-cast v6, LSG;

    new-instance v8, LjL;

    move-object v9, v4

    check-cast v9, LxM0;

    move-object v11, v2

    check-cast v11, LBx0;

    move-object v12, v3

    check-cast v12, Ljt;

    const/4 v13, 0x0

    invoke-direct/range {v8 .. v13}, LjL;-><init>(LxM0;ILBx0;Ljt;LyF;)V

    const/4 v0, 0x3

    const/4 v1, 0x0

    invoke-static {v6, v1, v1, v8, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_7
    move-object/from16 v0, p1

    check-cast v0, LPU;

    check-cast v6, Lxq1;

    iget-object v0, v6, Lxq1;->g:Landroid/view/WindowManager;

    iget-object v1, v6, Lxq1;->h:Landroid/view/WindowManager$LayoutParams;

    invoke-interface {v0, v6, v1}, Landroid/view/ViewManager;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    check-cast v5, Lte0;

    check-cast v4, LAq1;

    check-cast v2, Ljava/lang/String;

    check-cast v3, LbJ0;

    invoke-virtual {v6, v5, v4, v2, v3}, Lxq1;->f(Lte0;LAq1;Ljava/lang/String;LbJ0;)V

    new-instance v0, LL8;

    const/4 v1, 0x2

    invoke-direct {v0, v6, v1}, LL8;-><init>(Ljava/lang/Object;I)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_7
        :pswitch_6
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x5
        :pswitch_0
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x5
        :pswitch_1
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x5
        :pswitch_2
    .end packed-switch

    :pswitch_data_4
    .packed-switch 0x5
        :pswitch_3
    .end packed-switch

    :pswitch_data_5
    .packed-switch 0x5
        :pswitch_4
    .end packed-switch

    :pswitch_data_6
    .packed-switch 0x5
        :pswitch_5
    .end packed-switch
.end method
