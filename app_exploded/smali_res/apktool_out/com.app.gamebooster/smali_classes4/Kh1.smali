.class public final LKh1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnX0;


# instance fields
.field public final a:Lkotlin/jvm/functions/Function1;

.field public final b:Z

.field public final c:F

.field public final d:Lrk1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;ZFLrk1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKh1;->a:Lkotlin/jvm/functions/Function1;

    iput-boolean p2, p0, LKh1;->b:Z

    iput p3, p0, LKh1;->c:F

    iput-object p4, p0, LKh1;->d:Lrk1;

    return-void
.end method


# virtual methods
.method public final a(LTy0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move/from16 v2, p3

    move-object/from16 v3, p4

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v4, :cond_1

    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, LSy0;

    invoke-static {v9}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v9

    const-string v10, "Leading"

    invoke-static {v9, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_1
    const/4 v8, 0x0

    :goto_1
    check-cast v8, LSy0;

    const v4, 0x7fffffff

    if-eqz v8, :cond_3

    invoke-interface {v8, v4}, LSy0;->N(I)I

    move-result v6

    if-ne v2, v4, :cond_2

    move v6, v2

    goto :goto_2

    :cond_2
    sub-int v6, v2, v6

    :goto_2
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-interface {v3, v8, v9}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    goto :goto_3

    :cond_3
    move v6, v2

    const/4 v8, 0x0

    :goto_3
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v9

    const/4 v10, 0x0

    :goto_4
    if-ge v10, v9, :cond_5

    invoke-interface {v1, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LSy0;

    invoke-static {v12}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v12

    const-string v13, "Trailing"

    invoke-static {v12, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    goto :goto_5

    :cond_4
    add-int/lit8 v10, v10, 0x1

    goto :goto_4

    :cond_5
    const/4 v11, 0x0

    :goto_5
    check-cast v11, LSy0;

    if-eqz v11, :cond_7

    invoke-interface {v11, v4}, LSy0;->N(I)I

    move-result v9

    if-ne v6, v4, :cond_6

    goto :goto_6

    :cond_6
    sub-int/2addr v6, v9

    :goto_6
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-interface {v3, v11, v9}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    move-result v9

    goto :goto_7

    :cond_7
    const/4 v9, 0x0

    :goto_7
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, 0x0

    :goto_8
    if-ge v11, v10, :cond_9

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, LSy0;

    invoke-static {v13}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v13

    const-string v14, "Label"

    invoke-static {v13, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_8

    goto :goto_9

    :cond_8
    add-int/lit8 v11, v11, 0x1

    goto :goto_8

    :cond_9
    const/4 v12, 0x0

    :goto_9
    check-cast v12, LSy0;

    if-eqz v12, :cond_a

    iget v10, v0, LKh1;->c:F

    invoke-static {v10, v6, v2}, LeM;->b0(FII)I

    move-result v10

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v3, v12, v10}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    move-result v10

    move v13, v10

    goto :goto_a

    :cond_a
    const/4 v13, 0x0

    :goto_a
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v10

    const/4 v11, 0x0

    :goto_b
    if-ge v11, v10, :cond_c

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    move-object v14, v12

    check-cast v14, LSy0;

    invoke-static {v14}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v14

    const-string v15, "Prefix"

    invoke-static {v14, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_b

    goto :goto_c

    :cond_b
    add-int/lit8 v11, v11, 0x1

    goto :goto_b

    :cond_c
    const/4 v12, 0x0

    :goto_c
    check-cast v12, LSy0;

    if-eqz v12, :cond_e

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-interface {v3, v12, v10}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->intValue()I

    move-result v10

    invoke-interface {v12, v4}, LSy0;->N(I)I

    move-result v11

    if-ne v6, v4, :cond_d

    goto :goto_d

    :cond_d
    sub-int/2addr v6, v11

    goto :goto_d

    :cond_e
    const/4 v10, 0x0

    :goto_d
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v11

    const/4 v12, 0x0

    :goto_e
    if-ge v12, v11, :cond_10

    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, LSy0;

    invoke-static {v15}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v15

    const-string v5, "Suffix"

    invoke-static {v15, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_f

    goto :goto_f

    :cond_f
    add-int/lit8 v12, v12, 0x1

    goto :goto_e

    :cond_10
    const/4 v14, 0x0

    :goto_f
    check-cast v14, LSy0;

    if-eqz v14, :cond_12

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v3, v14, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    invoke-interface {v14, v4}, LSy0;->N(I)I

    move-result v11

    if-ne v6, v4, :cond_11

    goto :goto_10

    :cond_11
    sub-int/2addr v6, v11

    :goto_10
    move v11, v5

    goto :goto_11

    :cond_12
    const/4 v11, 0x0

    :goto_11
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_12
    if-ge v5, v4, :cond_1a

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    move-object v14, v12

    check-cast v14, LSy0;

    invoke-static {v14}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v14

    const-string v15, "TextField"

    invoke-static {v14, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_19

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v12, v4}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v12

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_13
    if-ge v5, v4, :cond_14

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, LSy0;

    invoke-static {v15}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v15

    const-string v7, "Hint"

    invoke-static {v15, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_13

    goto :goto_14

    :cond_13
    add-int/lit8 v5, v5, 0x1

    goto :goto_13

    :cond_14
    const/4 v14, 0x0

    :goto_14
    check-cast v14, LSy0;

    if-eqz v14, :cond_15

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-interface {v3, v14, v4}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    move v14, v4

    goto :goto_15

    :cond_15
    const/4 v14, 0x0

    :goto_15
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_16
    if-ge v5, v4, :cond_17

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LSy0;

    invoke-static {v7}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v7

    const-string v15, "Supporting"

    invoke-static {v7, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_16

    move-object v7, v6

    goto :goto_17

    :cond_16
    add-int/lit8 v5, v5, 0x1

    goto :goto_16

    :cond_17
    const/4 v7, 0x0

    :goto_17
    check-cast v7, LSy0;

    if-eqz v7, :cond_18

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v3, v7, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v5

    move v15, v5

    goto :goto_18

    :cond_18
    const/4 v15, 0x0

    :goto_18
    sget-wide v17, LS72;->a:J

    invoke-interface/range {p1 .. p1}, LcR;->getDensity()F

    move-result v19

    iget-object v1, v0, LKh1;->d:Lrk1;

    iget v2, v0, LKh1;->c:F

    move-object/from16 v20, v1

    move/from16 v16, v2

    invoke-static/range {v8 .. v20}, LIh1;->c(IIIIIIIIFJFLrk1;)I

    move-result v1

    return v1

    :cond_19
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_12

    :cond_1a
    new-instance v1, Ljava/util/NoSuchElementException;

    const-string v2, "Collection contains no element matching the predicate."

    invoke-direct {v1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final b(LTy0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p4

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v3, :cond_13

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LSy0;

    invoke-static {v7}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v7

    const-string v8, "TextField"

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_12

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v6, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v9

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    move v5, v4

    :goto_1
    const/4 v6, 0x0

    if-ge v5, v3, :cond_1

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LSy0;

    invoke-static {v8}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v8

    const-string v10, "Label"

    invoke-static {v8, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    goto :goto_2

    :cond_0
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_1
    move-object v7, v6

    :goto_2
    check-cast v7, LSy0;

    if-eqz v7, :cond_2

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v7, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    move v10, v3

    goto :goto_3

    :cond_2
    move v10, v4

    :goto_3
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    move v5, v4

    :goto_4
    if-ge v5, v3, :cond_4

    invoke-interface {v1, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, LSy0;

    invoke-static {v8}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v8

    const-string v11, "Trailing"

    invoke-static {v8, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    goto :goto_5

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_4
    move-object v7, v6

    :goto_5
    check-cast v7, LSy0;

    if-eqz v7, :cond_5

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-interface {v2, v7, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    goto :goto_6

    :cond_5
    move v3, v4

    :goto_6
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v5

    move v7, v4

    :goto_7
    if-ge v7, v5, :cond_7

    invoke-interface {v1, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v11, v8

    check-cast v11, LSy0;

    invoke-static {v11}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v11

    const-string v12, "Leading"

    invoke-static {v11, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_6

    goto :goto_8

    :cond_6
    add-int/lit8 v7, v7, 0x1

    goto :goto_7

    :cond_7
    move-object v8, v6

    :goto_8
    check-cast v8, LSy0;

    if-eqz v8, :cond_8

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v2, v8, v5}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    goto :goto_9

    :cond_8
    move v5, v4

    :goto_9
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v7

    move v8, v4

    :goto_a
    if-ge v8, v7, :cond_a

    invoke-interface {v1, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v12, v11

    check-cast v12, LSy0;

    invoke-static {v12}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v12

    const-string v13, "Prefix"

    invoke-static {v12, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_9

    goto :goto_b

    :cond_9
    add-int/lit8 v8, v8, 0x1

    goto :goto_a

    :cond_a
    move-object v11, v6

    :goto_b
    check-cast v11, LSy0;

    if-eqz v11, :cond_b

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-interface {v2, v11, v7}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->intValue()I

    move-result v7

    goto :goto_c

    :cond_b
    move v7, v4

    :goto_c
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v8

    move v11, v4

    :goto_d
    if-ge v11, v8, :cond_d

    invoke-interface {v1, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    move-object v13, v12

    check-cast v13, LSy0;

    invoke-static {v13}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v13

    const-string v14, "Suffix"

    invoke-static {v13, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_c

    goto :goto_e

    :cond_c
    add-int/lit8 v11, v11, 0x1

    goto :goto_d

    :cond_d
    move-object v12, v6

    :goto_e
    check-cast v12, LSy0;

    if-eqz v12, :cond_e

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-interface {v2, v12, v8}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    goto :goto_f

    :cond_e
    move v8, v4

    :goto_f
    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v11

    move v12, v4

    :goto_10
    if-ge v12, v11, :cond_10

    invoke-interface {v1, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    move-object v14, v13

    check-cast v14, LSy0;

    invoke-static {v14}, LS72;->c(LSy0;)Ljava/lang/Object;

    move-result-object v14

    const-string v15, "Hint"

    invoke-static {v14, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_f

    move-object v6, v13

    goto :goto_11

    :cond_f
    add-int/lit8 v12, v12, 0x1

    goto :goto_10

    :cond_10
    :goto_11
    check-cast v6, LSy0;

    if-eqz v6, :cond_11

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v2, v6, v1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    move-result v4

    :cond_11
    move v11, v4

    sget-wide v13, LS72;->a:J

    invoke-interface/range {p1 .. p1}, LcR;->getDensity()F

    move-result v15

    iget-object v1, v0, LKh1;->d:Lrk1;

    iget v12, v0, LKh1;->c:F

    move-object/from16 v16, v1

    move v6, v3

    invoke-static/range {v5 .. v16}, LIh1;->d(IIIIIIIFJFLrk1;)I

    move-result v1

    return v1

    :cond_12
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_0

    :cond_13
    new-instance v1, Ljava/util/NoSuchElementException;

    const-string v2, "Collection contains no element matching the predicate."

    invoke-direct {v1, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final maxIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 1

    sget-object v0, Lnr0;->I:Lnr0;

    invoke-virtual {p0, p1, p2, p3, v0}, LKh1;->a(LTy0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I

    move-result p1

    return p1
.end method

.method public final maxIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 1

    sget-object v0, Lnr0;->J:Lnr0;

    invoke-virtual {p0, p1, p2, p3, v0}, LKh1;->b(LTy0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I

    move-result p1

    return p1
.end method

.method public final measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;
    .locals 39

    move-object/from16 v12, p0

    move-object/from16 v13, p1

    move-object/from16 v0, p2

    iget-object v1, v12, LKh1;->d:Lrk1;

    check-cast v1, Ltk1;

    iget v2, v1, Ltk1;->d:F

    invoke-interface {v13, v2}, LcR;->G(F)I

    move-result v2

    const/4 v8, 0x0

    const/16 v9, 0xa

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-wide/from16 v3, p3

    invoke-static/range {v3 .. v9}, LqE;->a(JIIIII)J

    move-result-wide v5

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v3

    const/4 v4, 0x0

    move v7, v4

    :goto_0
    if-ge v7, v3, :cond_1

    invoke-interface {v0, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, LiX0;

    invoke-static {v10}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v10

    const-string v11, "Leading"

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    :cond_1
    const/4 v9, 0x0

    :goto_1
    check-cast v9, LiX0;

    if-eqz v9, :cond_2

    invoke-interface {v9, v5, v6}, LiX0;->P(J)Leo1;

    move-result-object v3

    goto :goto_2

    :cond_2
    const/4 v3, 0x0

    :goto_2
    sget v7, LS72;->b:F

    if-eqz v3, :cond_3

    iget v7, v3, Leo1;->a:I

    goto :goto_3

    :cond_3
    move v7, v4

    :goto_3
    if-eqz v3, :cond_4

    iget v9, v3, Leo1;->b:I

    goto :goto_4

    :cond_4
    move v9, v4

    :goto_4
    invoke-static {v4, v9}, Ljava/lang/Math;->max(II)I

    move-result v9

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v10

    move v11, v4

    :goto_5
    if-ge v11, v10, :cond_6

    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    move-object v15, v14

    check-cast v15, LiX0;

    invoke-static {v15}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v15

    const-string v8, "Trailing"

    invoke-static {v15, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_5

    goto :goto_6

    :cond_5
    add-int/lit8 v11, v11, 0x1

    goto :goto_5

    :cond_6
    const/4 v14, 0x0

    :goto_6
    check-cast v14, LiX0;

    const/4 v8, 0x2

    if-eqz v14, :cond_7

    neg-int v10, v7

    invoke-static {v10, v4, v8, v5, v6}, LtE;->j(IIIJ)J

    move-result-wide v10

    invoke-interface {v14, v10, v11}, LiX0;->P(J)Leo1;

    move-result-object v10

    goto :goto_7

    :cond_7
    const/4 v10, 0x0

    :goto_7
    if-eqz v10, :cond_8

    iget v11, v10, Leo1;->a:I

    goto :goto_8

    :cond_8
    move v11, v4

    :goto_8
    add-int/2addr v7, v11

    if-eqz v10, :cond_9

    iget v11, v10, Leo1;->b:I

    goto :goto_9

    :cond_9
    move v11, v4

    :goto_9
    invoke-static {v9, v11}, Ljava/lang/Math;->max(II)I

    move-result v9

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v11

    move v14, v4

    :goto_a
    if-ge v14, v11, :cond_b

    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v16, v15

    check-cast v16, LiX0;

    invoke-static/range {v16 .. v16}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v4

    const-string v8, "Prefix"

    invoke-static {v4, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_a

    goto :goto_b

    :cond_a
    add-int/lit8 v14, v14, 0x1

    const/4 v4, 0x0

    const/4 v8, 0x2

    goto :goto_a

    :cond_b
    const/4 v15, 0x0

    :goto_b
    check-cast v15, LiX0;

    if-eqz v15, :cond_c

    neg-int v4, v7

    move-object/from16 v28, v3

    const/4 v8, 0x2

    const/4 v11, 0x0

    invoke-static {v4, v11, v8, v5, v6}, LtE;->j(IIIJ)J

    move-result-wide v3

    invoke-interface {v15, v3, v4}, LiX0;->P(J)Leo1;

    move-result-object v3

    goto :goto_c

    :cond_c
    move-object/from16 v28, v3

    const/4 v3, 0x0

    :goto_c
    if-eqz v3, :cond_d

    iget v4, v3, Leo1;->a:I

    goto :goto_d

    :cond_d
    const/4 v4, 0x0

    :goto_d
    add-int/2addr v7, v4

    if-eqz v3, :cond_e

    iget v4, v3, Leo1;->b:I

    goto :goto_e

    :cond_e
    const/4 v4, 0x0

    :goto_e
    invoke-static {v9, v4}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    const/4 v9, 0x0

    :goto_f
    if-ge v9, v8, :cond_10

    invoke-interface {v0, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    move-object v14, v11

    check-cast v14, LiX0;

    invoke-static {v14}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v14

    const-string v15, "Suffix"

    invoke-static {v14, v15}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_f

    goto :goto_10

    :cond_f
    add-int/lit8 v9, v9, 0x1

    goto :goto_f

    :cond_10
    const/4 v11, 0x0

    :goto_10
    check-cast v11, LiX0;

    if-eqz v11, :cond_11

    neg-int v8, v7

    move v15, v7

    const/4 v9, 0x2

    const/4 v14, 0x0

    invoke-static {v8, v14, v9, v5, v6}, LtE;->j(IIIJ)J

    move-result-wide v7

    invoke-interface {v11, v7, v8}, LiX0;->P(J)Leo1;

    move-result-object v7

    goto :goto_11

    :cond_11
    move v15, v7

    const/4 v7, 0x0

    :goto_11
    if-eqz v7, :cond_12

    iget v11, v7, Leo1;->a:I

    goto :goto_12

    :cond_12
    const/4 v11, 0x0

    :goto_12
    add-int v8, v15, v11

    if-eqz v7, :cond_13

    iget v11, v7, Leo1;->b:I

    goto :goto_13

    :cond_13
    const/4 v11, 0x0

    :goto_13
    invoke-static {v4, v11}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-interface {v13}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v9

    invoke-virtual {v1, v9}, Ltk1;->a(LbJ0;)F

    move-result v9

    invoke-interface {v13, v9}, LcR;->G(F)I

    move-result v9

    invoke-interface {v13}, LTy0;->getLayoutDirection()LbJ0;

    move-result-object v11

    invoke-virtual {v1, v11}, Ltk1;->b(LbJ0;)F

    move-result v11

    invoke-interface {v13, v11}, LcR;->G(F)I

    move-result v11

    add-int/2addr v11, v9

    neg-int v8, v8

    sub-int v9, v8, v11

    neg-int v11, v11

    iget v14, v12, LKh1;->c:F

    invoke-static {v14, v9, v11}, LeM;->b0(FII)I

    move-result v9

    neg-int v11, v2

    invoke-static {v9, v11, v5, v6}, LtE;->i(IIJ)J

    move-result-wide v14

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v9

    move/from16 v17, v2

    const/4 v2, 0x0

    :goto_14
    if-ge v2, v9, :cond_15

    invoke-interface {v0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v19, v18

    check-cast v19, LiX0;

    move/from16 v20, v2

    invoke-static/range {v19 .. v19}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v2

    move/from16 v19, v9

    const-string v9, "Label"

    invoke-static {v2, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_14

    goto :goto_15

    :cond_14
    add-int/lit8 v2, v20, 0x1

    move/from16 v9, v19

    goto :goto_14

    :cond_15
    const/16 v18, 0x0

    :goto_15
    move-object/from16 v2, v18

    check-cast v2, LiX0;

    if-eqz v2, :cond_16

    invoke-interface {v2, v14, v15}, LiX0;->P(J)Leo1;

    move-result-object v2

    goto :goto_16

    :cond_16
    const/4 v2, 0x0

    :goto_16
    if-eqz v2, :cond_17

    iget v9, v2, Leo1;->a:I

    int-to-float v9, v9

    iget v14, v2, Leo1;->b:I

    int-to-float v14, v14

    invoke-static {v9, v14}, LyB2;->i(FF)J

    move-result-wide v14

    goto :goto_17

    :cond_17
    const-wide/16 v14, 0x0

    :goto_17
    new-instance v9, LoV1;

    invoke-direct {v9, v14, v15}, LoV1;-><init>(J)V

    iget-object v14, v12, LKh1;->a:Lkotlin/jvm/functions/Function1;

    invoke-interface {v14, v9}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v9

    const/4 v14, 0x0

    :goto_18
    if-ge v14, v9, :cond_19

    invoke-interface {v0, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    move-object/from16 v18, v15

    check-cast v18, LiX0;

    move/from16 v19, v9

    invoke-static/range {v18 .. v18}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v9

    move/from16 v18, v11

    const-string v11, "Supporting"

    invoke-static {v9, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_18

    goto :goto_19

    :cond_18
    add-int/lit8 v14, v14, 0x1

    move/from16 v11, v18

    move/from16 v9, v19

    goto :goto_18

    :cond_19
    move/from16 v18, v11

    const/4 v15, 0x0

    :goto_19
    move-object v9, v15

    check-cast v9, LiX0;

    if-eqz v9, :cond_1a

    invoke-static/range {p3 .. p4}, LqE;->j(J)I

    move-result v11

    invoke-interface {v9, v11}, LSy0;->E(I)I

    move-result v11

    goto :goto_1a

    :cond_1a
    const/4 v11, 0x0

    :goto_1a
    if-eqz v2, :cond_1b

    iget v14, v2, Leo1;->b:I

    :goto_1b
    const/16 v16, 0x2

    goto :goto_1c

    :cond_1b
    const/4 v14, 0x0

    goto :goto_1b

    :goto_1c
    div-int/lit8 v14, v14, 0x2

    iget v1, v1, Ltk1;->b:F

    invoke-interface {v13, v1}, LcR;->G(F)I

    move-result v1

    invoke-static {v14, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    sub-int v14, v18, v1

    sub-int/2addr v14, v11

    move-wide/from16 v29, v5

    move-wide/from16 v5, p3

    invoke-static {v8, v14, v5, v6}, LtE;->i(IIJ)J

    move-result-wide v18

    const/16 v23, 0x0

    const/16 v24, 0xb

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v18 .. v24}, LqE;->a(JIIIII)J

    move-result-wide v14

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v8

    move/from16 v16, v1

    const/4 v11, 0x0

    :goto_1d
    const-string v1, "Collection contains no element matching the predicate."

    if-ge v11, v8, :cond_34

    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v18

    move-object/from16 v5, v18

    check-cast v5, LiX0;

    invoke-static {v5}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v6

    move/from16 v18, v8

    const-string v8, "TextField"

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_33

    invoke-interface {v5, v14, v15}, LiX0;->P(J)Leo1;

    move-result-object v5

    const/16 v36, 0x0

    const/16 v37, 0xe

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    move-wide/from16 v31, v14

    invoke-static/range {v31 .. v37}, LqE;->a(JIIIII)J

    move-result-wide v14

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v6

    const/4 v11, 0x0

    :goto_1e
    if-ge v11, v6, :cond_1d

    invoke-interface {v0, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object/from16 v18, v8

    check-cast v18, LiX0;

    move/from16 v19, v6

    invoke-static/range {v18 .. v18}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v18, v8

    const-string v8, "Hint"

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1c

    move-object/from16 v8, v18

    goto :goto_1f

    :cond_1c
    add-int/lit8 v11, v11, 0x1

    move/from16 v6, v19

    goto :goto_1e

    :cond_1d
    const/4 v8, 0x0

    :goto_1f
    check-cast v8, LiX0;

    if-eqz v8, :cond_1e

    invoke-interface {v8, v14, v15}, LiX0;->P(J)Leo1;

    move-result-object v6

    goto :goto_20

    :cond_1e
    const/4 v6, 0x0

    :goto_20
    iget v8, v5, Leo1;->b:I

    if-eqz v6, :cond_1f

    iget v11, v6, Leo1;->b:I

    goto :goto_21

    :cond_1f
    const/4 v11, 0x0

    :goto_21
    invoke-static {v8, v11}, Ljava/lang/Math;->max(II)I

    move-result v8

    add-int v8, v8, v16

    add-int v8, v8, v17

    invoke-static {v4, v8}, Ljava/lang/Math;->max(II)I

    move-result v4

    move-object/from16 v8, v28

    if-eqz v28, :cond_20

    iget v11, v8, Leo1;->a:I

    move v14, v11

    goto :goto_22

    :cond_20
    const/4 v14, 0x0

    :goto_22
    if-eqz v10, :cond_21

    iget v11, v10, Leo1;->a:I

    move v15, v11

    goto :goto_23

    :cond_21
    const/4 v15, 0x0

    :goto_23
    if-eqz v3, :cond_22

    iget v11, v3, Leo1;->a:I

    move/from16 v16, v11

    goto :goto_24

    :cond_22
    const/16 v16, 0x0

    :goto_24
    if-eqz v7, :cond_23

    iget v11, v7, Leo1;->a:I

    move/from16 v17, v11

    goto :goto_25

    :cond_23
    const/16 v17, 0x0

    :goto_25
    iget v11, v5, Leo1;->a:I

    move/from16 v18, v11

    if-eqz v2, :cond_24

    iget v11, v2, Leo1;->a:I

    move/from16 v19, v11

    goto :goto_26

    :cond_24
    const/16 v19, 0x0

    :goto_26
    if-eqz v6, :cond_25

    iget v11, v6, Leo1;->a:I

    move/from16 v20, v11

    goto :goto_27

    :cond_25
    const/16 v20, 0x0

    :goto_27
    invoke-interface {v13}, LcR;->getDensity()F

    move-result v24

    iget-object v11, v12, LKh1;->d:Lrk1;

    move-object/from16 v25, v11

    iget v11, v12, LKh1;->c:F

    move-wide/from16 v22, p3

    move/from16 v21, v11

    invoke-static/range {v14 .. v25}, LIh1;->d(IIIIIIIFJFLrk1;)I

    move-result v34

    neg-int v4, v4

    const/4 v11, 0x1

    move-object/from16 v27, v1

    move-wide/from16 v0, v29

    const/4 v14, 0x0

    invoke-static {v14, v4, v11, v0, v1}, LtE;->j(IIIJ)J

    move-result-wide v31

    const/16 v36, 0x0

    const/16 v37, 0x9

    const/16 v33, 0x0

    const/16 v35, 0x0

    invoke-static/range {v31 .. v37}, LqE;->a(JIIIII)J

    move-result-wide v0

    move/from16 v11, v34

    if-eqz v9, :cond_26

    invoke-interface {v9, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object v0

    goto :goto_28

    :cond_26
    const/4 v0, 0x0

    :goto_28
    if-eqz v0, :cond_27

    iget v1, v0, Leo1;->b:I

    goto :goto_29

    :cond_27
    move v1, v14

    :goto_29
    if-eqz v8, :cond_28

    iget v4, v8, Leo1;->b:I

    move/from16 v38, v14

    move v14, v4

    move/from16 v4, v38

    goto :goto_2a

    :cond_28
    move v4, v14

    :goto_2a
    if-eqz v10, :cond_29

    iget v9, v10, Leo1;->b:I

    move v15, v9

    goto :goto_2b

    :cond_29
    move v15, v4

    :goto_2b
    if-eqz v3, :cond_2a

    iget v9, v3, Leo1;->b:I

    move/from16 v16, v9

    goto :goto_2c

    :cond_2a
    move/from16 v16, v4

    :goto_2c
    if-eqz v7, :cond_2b

    iget v9, v7, Leo1;->b:I

    move/from16 v17, v9

    goto :goto_2d

    :cond_2b
    move/from16 v17, v4

    :goto_2d
    iget v9, v5, Leo1;->b:I

    if-eqz v2, :cond_2c

    iget v4, v2, Leo1;->b:I

    move/from16 v19, v4

    goto :goto_2e

    :cond_2c
    const/16 v19, 0x0

    :goto_2e
    if-eqz v6, :cond_2d

    iget v4, v6, Leo1;->b:I

    move/from16 v20, v4

    goto :goto_2f

    :cond_2d
    const/16 v20, 0x0

    :goto_2f
    if-eqz v0, :cond_2e

    iget v4, v0, Leo1;->b:I

    move/from16 v21, v4

    goto :goto_30

    :cond_2e
    const/16 v21, 0x0

    :goto_30
    invoke-interface {v13}, LcR;->getDensity()F

    move-result v25

    iget-object v4, v12, LKh1;->d:Lrk1;

    move-object/from16 v28, v0

    iget v0, v12, LKh1;->c:F

    move-wide/from16 v23, p3

    move/from16 v22, v0

    move-object/from16 v26, v4

    move/from16 v18, v9

    const/16 v29, 0x0

    invoke-static/range {v14 .. v26}, LIh1;->c(IIIIIIIIFJFLrk1;)I

    move-result v0

    sub-int v1, v0, v1

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v4

    move/from16 v9, v29

    :goto_31
    if-ge v9, v4, :cond_32

    move-object/from16 v14, p2

    invoke-interface {v14, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LiX0;

    move/from16 p3, v0

    invoke-static {v15}, LHP;->x(LiX0;)Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v19, v2

    const-string v2, "Container"

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_31

    const v0, 0x7fffffff

    if-eq v11, v0, :cond_2f

    move v2, v11

    goto :goto_32

    :cond_2f
    move/from16 v2, v29

    :goto_32
    if-eq v1, v0, :cond_30

    move v4, v1

    goto :goto_33

    :cond_30
    move/from16 v4, v29

    :goto_33
    invoke-static {v2, v11, v4, v1}, LtE;->a(IIII)J

    move-result-wide v0

    invoke-interface {v15, v0, v1}, LiX0;->P(J)Leo1;

    move-result-object v0

    move-object v4, v10

    move-object v10, v0

    new-instance v0, LJh1;

    move/from16 v1, p3

    move-object v9, v6

    move-object v6, v7

    move v2, v11

    move-object/from16 v11, v28

    move-object v7, v5

    move-object v5, v3

    move-object v3, v8

    move-object/from16 v8, v19

    invoke-direct/range {v0 .. v13}, LJh1;-><init>(IILeo1;Leo1;Leo1;Leo1;Leo1;Leo1;Leo1;Leo1;Leo1;LKh1;LpX0;)V

    move v11, v1

    move-object v1, v0

    move v0, v11

    move v11, v2

    sget-object v2, Lt00;->a:Lt00;

    invoke-interface {v13, v11, v0, v2, v1}, LpX0;->R(IILjava/util/Map;Lkotlin/jvm/functions/Function1;)LoX0;

    move-result-object v0

    return-object v0

    :cond_31
    move/from16 v0, p3

    move-object/from16 v26, v6

    move-object v6, v7

    move-object/from16 v2, v28

    move-object v7, v5

    move-object/from16 v28, v8

    move-object v5, v3

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v12, p0

    move-object v5, v7

    move-object/from16 v28, v2

    move-object v7, v6

    move-object/from16 v2, v19

    move-object/from16 v6, v26

    goto :goto_31

    :cond_32
    new-instance v0, Ljava/util/NoSuchElementException;

    move-object/from16 v2, v27

    invoke-direct {v0, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_33
    move-object/from16 v19, v2

    move-object v5, v3

    move-object v6, v7

    move-wide/from16 v31, v14

    move-object v14, v0

    move-wide/from16 v0, v29

    const/16 v29, 0x0

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v12, p0

    move-wide/from16 v29, v0

    move-object v0, v14

    move/from16 v8, v18

    move-wide/from16 v14, v31

    move-wide/from16 v5, p3

    goto/16 :goto_1d

    :cond_34
    move-object v2, v1

    new-instance v0, Ljava/util/NoSuchElementException;

    invoke-direct {v0, v2}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final minIntrinsicHeight(LTy0;Ljava/util/List;I)I
    .locals 1

    sget-object v0, Lnr0;->K:Lnr0;

    invoke-virtual {p0, p1, p2, p3, v0}, LKh1;->a(LTy0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I

    move-result p1

    return p1
.end method

.method public final minIntrinsicWidth(LTy0;Ljava/util/List;I)I
    .locals 1

    sget-object v0, Lnr0;->L:Lnr0;

    invoke-virtual {p0, p1, p2, p3, v0}, LKh1;->b(LTy0;Ljava/util/List;ILkotlin/jvm/functions/Function2;)I

    move-result p1

    return p1
.end method
