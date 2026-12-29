.class public final synthetic LVh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:Ljava/util/List;

.field public final synthetic b:J


# direct methods
.method public synthetic constructor <init>(Ljava/util/List;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LVh1;->a:Ljava/util/List;

    iput-wide p2, p0, LVh1;->b:J

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LIW;

    const-string v2, "$this$Canvas"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v2

    const/16 v7, 0x20

    shr-long/2addr v2, v7

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    const/4 v3, 0x0

    cmpg-float v2, v2, v3

    if-lez v2, :cond_11

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v4

    const-wide v8, 0xffffffffL

    and-long/2addr v4, v8

    long-to-int v2, v4

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    cmpg-float v2, v2, v3

    if-gtz v2, :cond_0

    goto/16 :goto_a

    :cond_0
    sget-object v2, LRq;->Companion:LPq;

    const v4, 0xf71deff

    invoke-static {v4}, LyB2;->e(I)J

    move-result-wide v4

    new-instance v6, Lzz;

    invoke-direct {v6, v4, v5}, Lzz;-><init>(J)V

    const v4, 0xf448599

    invoke-static {v4}, LyB2;->e(I)J

    move-result-wide v4

    new-instance v10, Lzz;

    invoke-direct {v10, v4, v5}, Lzz;-><init>(J)V

    filled-new-array {v6, v10}, [Lzz;

    move-result-object v4

    invoke-static {v4}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v5

    shr-long/2addr v5, v7

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    const/16 v6, 0x8

    invoke-static {v2, v4, v5, v6}, LPq;->a(LPq;Ljava/util/List;FI)LxO0;

    move-result-object v2

    iget-object v4, v0, LVh1;->a:Ljava/util/List;

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-static {v4}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    :cond_1
    check-cast v4, Ljava/util/List;

    move-object v5, v4

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    const/4 v11, 0x0

    if-nez v10, :cond_2

    move-object v6, v11

    goto :goto_1

    :cond_2
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v10

    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_3

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v12

    invoke-static {v10, v12}, Ljava/lang/Math;->max(FF)F

    move-result v10

    goto :goto_0

    :cond_3
    invoke-static {v10}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v6

    :goto_1
    if-eqz v6, :cond_4

    invoke-virtual {v6}, Ljava/lang/Float;->floatValue()F

    move-result v6

    goto :goto_2

    :cond_4
    move v6, v3

    :goto_2
    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v6, v10}, Ljava/lang/Math;->max(FF)F

    move-result v6

    sub-float/2addr v6, v3

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v12

    cmpl-float v6, v6, v3

    if-lez v6, :cond_5

    goto :goto_3

    :cond_5
    move-object v12, v11

    :goto_3
    if-eqz v12, :cond_6

    invoke-virtual {v12}, Ljava/lang/Float;->floatValue()F

    move-result v10

    :cond_6
    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    const/4 v12, 0x1

    if-gt v6, v12, :cond_7

    move v6, v3

    goto :goto_4

    :cond_7
    invoke-interface {v1}, LIW;->b()J

    move-result-wide v13

    shr-long/2addr v13, v7

    long-to-int v6, v13

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v4

    sub-int/2addr v4, v12

    int-to-float v4, v4

    div-float/2addr v6, v4

    :goto_4
    new-instance v13, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v5, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v13, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v14, 0x0

    move v5, v14

    :goto_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    add-int/lit8 v16, v5, 0x1

    if-ltz v5, :cond_9

    check-cast v15, Ljava/lang/Number;

    invoke-virtual {v15}, Ljava/lang/Number;->floatValue()F

    move-result v15

    int-to-float v5, v5

    mul-float/2addr v5, v6

    cmpg-float v17, v15, v3

    if-gez v17, :cond_8

    move v15, v3

    :cond_8
    sub-float/2addr v15, v3

    div-float/2addr v15, v10

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v17

    move/from16 p1, v7

    move-wide/from16 v19, v8

    and-long v7, v17, v19

    long-to-int v7, v7

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v8

    and-long v8, v8, v19

    long-to-int v8, v8

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    mul-float/2addr v8, v15

    sub-float/2addr v7, v8

    invoke-static {v5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    int-to-long v8, v5

    invoke-static {v7}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result v5

    move-object v15, v4

    int-to-long v3, v5

    shl-long v8, v8, p1

    and-long v3, v3, v19

    or-long/2addr v3, v8

    new-instance v5, Lsd1;

    invoke-direct {v5, v3, v4}, Lsd1;-><init>(J)V

    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v7, p1

    move-object v4, v15

    move/from16 v5, v16

    move-wide/from16 v8, v19

    const/4 v3, 0x0

    goto :goto_5

    :cond_9
    invoke-static {}, LUv2;->p0()V

    throw v11

    :cond_a
    move-object v3, v2

    move/from16 p1, v7

    move-wide/from16 v19, v8

    invoke-static {}, Lka;->a()Lia;

    move-result-object v2

    iget-object v4, v2, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ne v5, v12, :cond_b

    invoke-virtual {v13, v14}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lsd1;

    iget-wide v5, v5, Lsd1;->a:J

    and-long v5, v5, v19

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    const/4 v7, 0x0

    invoke-virtual {v4, v7, v6}, Landroid/graphics/Path;->moveTo(FF)V

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v8

    shr-long v8, v8, p1

    long-to-int v6, v8

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-virtual {v2, v6, v5}, Lia;->e(FF)V

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v5

    shr-long v5, v5, p1

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v8

    and-long v8, v8, v19

    long-to-int v6, v8

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-virtual {v2, v5, v6}, Lia;->e(FF)V

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v5

    and-long v5, v5, v19

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    const/4 v7, 0x0

    invoke-virtual {v2, v7, v5}, Lia;->e(FF)V

    invoke-virtual {v4}, Landroid/graphics/Path;->close()V

    goto/16 :goto_7

    :cond_b
    invoke-static {v13}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lsd1;

    iget-wide v5, v5, Lsd1;->a:J

    shr-long v5, v5, p1

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-static {v13}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lsd1;

    iget-wide v6, v6, Lsd1;->a:J

    and-long v6, v6, v19

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-virtual {v4, v5, v6}, Landroid/graphics/Path;->moveTo(FF)V

    invoke-virtual {v13}, Ljava/util/ArrayList;->size()I

    move-result v5

    :goto_6
    if-ge v12, v5, :cond_c

    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lsd1;

    iget-wide v6, v6, Lsd1;->a:J

    shr-long v6, v6, p1

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-virtual {v13, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lsd1;

    iget-wide v7, v7, Lsd1;->a:J

    and-long v7, v7, v19

    long-to-int v7, v7

    invoke-static {v7}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    invoke-virtual {v2, v6, v7}, Lia;->e(FF)V

    add-int/lit8 v12, v12, 0x1

    goto :goto_6

    :cond_c
    invoke-static {v13}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lsd1;

    iget-wide v5, v5, Lsd1;->a:J

    shr-long v5, v5, p1

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v6

    and-long v6, v6, v19

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-virtual {v2, v5, v6}, Lia;->e(FF)V

    invoke-static {v13}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lsd1;

    iget-wide v5, v5, Lsd1;->a:J

    shr-long v5, v5, p1

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-interface {v1}, LIW;->b()J

    move-result-wide v6

    and-long v6, v6, v19

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-virtual {v2, v5, v6}, Lia;->e(FF)V

    invoke-virtual {v4}, Landroid/graphics/Path;->close()V

    :goto_7
    const/4 v5, 0x0

    const/16 v6, 0x3c

    const/4 v4, 0x0

    invoke-static/range {v1 .. v6}, LIW;->c0(LIW;Lkm1;LRq;FLJW;I)V

    invoke-static {}, Lka;->a()Lia;

    move-result-object v2

    invoke-virtual {v13}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_8
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    add-int/lit8 v5, v14, 0x1

    if-ltz v14, :cond_e

    check-cast v4, Lsd1;

    iget-wide v6, v4, Lsd1;->a:J

    if-nez v14, :cond_d

    shr-long v8, v6, p1

    long-to-int v4, v8

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    and-long v6, v6, v19

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    iget-object v7, v2, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {v7, v4, v6}, Landroid/graphics/Path;->moveTo(FF)V

    goto :goto_9

    :cond_d
    shr-long v8, v6, p1

    long-to-int v4, v8

    invoke-static {v4}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v4

    and-long v6, v6, v19

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    invoke-virtual {v2, v4, v6}, Lia;->e(FF)V

    :goto_9
    move v14, v5

    goto :goto_8

    :cond_e
    invoke-static {}, LUv2;->p0()V

    throw v11

    :cond_f
    new-instance v12, LF12;

    const/16 v16, 0x0

    const/16 v17, 0x1a

    const/high16 v13, 0x40000000    # 2.0f

    const/4 v14, 0x0

    const/4 v15, 0x1

    invoke-direct/range {v12 .. v17}, LF12;-><init>(FFIII)V

    const/16 v3, 0x34

    and-int/lit8 v3, v3, 0x8

    if-eqz v3, :cond_10

    sget-object v12, LG70;->a:LG70;

    :cond_10
    iget-wide v3, v0, LVh1;->b:J

    invoke-interface {v1, v2, v3, v4, v12}, LIW;->r(Lkm1;JLJW;)V

    :cond_11
    :goto_a
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
