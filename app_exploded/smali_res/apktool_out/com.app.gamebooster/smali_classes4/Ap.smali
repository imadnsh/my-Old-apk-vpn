.class public final synthetic LAp;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:J

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Ljava/io/Serializable;

.field public final synthetic e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(J[FLWE1;LVE1;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, LAp;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, LAp;->b:J

    iput-object p3, p0, LAp;->c:Ljava/lang/Object;

    iput-object p4, p0, LAp;->d:Ljava/io/Serializable;

    iput-object p5, p0, LAp;->e:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LiE1;LYE1;JLPo;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, LAp;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LAp;->c:Ljava/lang/Object;

    iput-object p2, p0, LAp;->d:Ljava/io/Serializable;

    iput-wide p3, p0, LAp;->b:J

    iput-object p5, p0, LAp;->e:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    move-object/from16 v1, p0

    iget v0, v1, LAp;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LAp;->c:Ljava/lang/Object;

    check-cast v0, [F

    iget-object v2, v1, LAp;->d:Ljava/io/Serializable;

    check-cast v2, LWE1;

    iget-object v3, v1, LAp;->e:Ljava/lang/Object;

    check-cast v3, LVE1;

    move-object/from16 v4, p1

    check-cast v4, Lml1;

    iget v5, v4, Lml1;->b:I

    iget-object v6, v4, Lml1;->a:Lda;

    iget v7, v4, Lml1;->c:I

    iget-wide v8, v1, LAp;->b:J

    invoke-static {v8, v9}, Lv92;->f(J)I

    move-result v10

    if-le v5, v10, :cond_0

    iget v5, v4, Lml1;->b:I

    goto :goto_0

    :cond_0
    invoke-static {v8, v9}, Lv92;->f(J)I

    move-result v5

    :goto_0
    invoke-static {v8, v9}, Lv92;->e(J)I

    move-result v10

    if-ge v7, v10, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v8, v9}, Lv92;->e(J)I

    move-result v7

    :goto_1
    invoke-virtual {v4, v5}, Lml1;->d(I)I

    move-result v5

    invoke-virtual {v4, v7}, Lml1;->d(I)I

    move-result v4

    invoke-static {v5, v4}, Lbv2;->g(II)J

    move-result-wide v4

    iget v7, v2, LWE1;->a:I

    iget-object v8, v6, Lda;->d:LY82;

    invoke-static {v4, v5}, Lv92;->f(J)I

    move-result v9

    invoke-static {v4, v5}, Lv92;->e(J)I

    move-result v10

    iget-object v11, v8, LY82;->f:Landroid/text/Layout;

    invoke-virtual {v11}, Landroid/text/Layout;->getText()Ljava/lang/CharSequence;

    move-result-object v12

    invoke-interface {v12}, Ljava/lang/CharSequence;->length()I

    move-result v12

    if-ltz v9, :cond_2

    goto :goto_2

    :cond_2
    const-string v13, "startOffset must be > 0"

    invoke-static {v13}, Ltw0;->a(Ljava/lang/String;)V

    :goto_2
    if-ge v9, v12, :cond_3

    goto :goto_3

    :cond_3
    const-string v13, "startOffset must be less than text length"

    invoke-static {v13}, Ltw0;->a(Ljava/lang/String;)V

    :goto_3
    if-le v10, v9, :cond_4

    goto :goto_4

    :cond_4
    const-string v13, "endOffset must be greater than startOffset"

    invoke-static {v13}, Ltw0;->a(Ljava/lang/String;)V

    :goto_4
    if-gt v10, v12, :cond_5

    goto :goto_5

    :cond_5
    const-string v12, "endOffset must be smaller or equal to text length"

    invoke-static {v12}, Ltw0;->a(Ljava/lang/String;)V

    :goto_5
    sub-int v12, v10, v9

    mul-int/lit8 v12, v12, 0x4

    array-length v13, v0

    sub-int/2addr v13, v7

    if-lt v13, v12, :cond_6

    goto :goto_6

    :cond_6
    const-string v12, "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4"

    invoke-static {v12}, Ltw0;->a(Ljava/lang/String;)V

    :goto_6
    invoke-virtual {v11, v9}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v12

    add-int/lit8 v13, v10, -0x1

    invoke-virtual {v11, v13}, Landroid/text/Layout;->getLineForOffset(I)I

    move-result v13

    new-instance v14, LYk0;

    invoke-direct {v14, v8}, LYk0;-><init>(LY82;)V

    if-gt v12, v13, :cond_c

    :goto_7
    invoke-virtual {v11, v12}, Landroid/text/Layout;->getLineStart(I)I

    move-result v15

    move-object/from16 v16, v0

    invoke-virtual {v8, v12}, LY82;->f(I)I

    move-result v0

    invoke-static {v9, v15}, Ljava/lang/Math;->max(II)I

    move-result v15

    invoke-static {v10, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-virtual {v8, v12}, LY82;->g(I)F

    move-result v17

    invoke-virtual {v8, v12}, LY82;->e(I)F

    move-result v18

    move-wide/from16 v19, v4

    invoke-virtual {v11, v12}, Landroid/text/Layout;->getParagraphDirection(I)I

    move-result v4

    const/4 v5, 0x1

    move-object/from16 p1, v6

    const/4 v6, 0x0

    if-ne v4, v5, :cond_7

    move v4, v5

    goto :goto_8

    :cond_7
    move v4, v6

    :goto_8
    if-ge v15, v0, :cond_b

    invoke-virtual {v11, v15}, Landroid/text/Layout;->isRtlCharAt(I)Z

    move-result v21

    if-eqz v4, :cond_8

    if-nez v21, :cond_8

    invoke-virtual {v14, v15, v6, v6, v5}, LYk0;->a(IZZZ)F

    move-result v21

    add-int/lit8 v6, v15, 0x1

    invoke-virtual {v14, v6, v5, v5, v5}, LYk0;->a(IZZZ)F

    move-result v6

    move/from16 v22, v0

    move v0, v6

    :goto_9
    const/4 v6, 0x0

    goto :goto_a

    :cond_8
    if-eqz v4, :cond_9

    if-eqz v21, :cond_9

    const/4 v6, 0x0

    invoke-virtual {v14, v15, v6, v6, v6}, LYk0;->a(IZZZ)F

    move-result v21

    move/from16 v22, v0

    add-int/lit8 v0, v15, 0x1

    invoke-virtual {v14, v0, v5, v5, v6}, LYk0;->a(IZZZ)F

    move-result v0

    move/from16 v23, v21

    move/from16 v21, v0

    move/from16 v0, v23

    goto :goto_a

    :cond_9
    move/from16 v22, v0

    const/4 v6, 0x0

    if-nez v4, :cond_a

    if-eqz v21, :cond_a

    invoke-virtual {v14, v15, v6, v6, v5}, LYk0;->a(IZZZ)F

    move-result v0

    add-int/lit8 v6, v15, 0x1

    invoke-virtual {v14, v6, v5, v5, v5}, LYk0;->a(IZZZ)F

    move-result v6

    move/from16 v21, v6

    goto :goto_9

    :cond_a
    invoke-virtual {v14, v15, v6, v6, v6}, LYk0;->a(IZZZ)F

    move-result v21

    add-int/lit8 v0, v15, 0x1

    invoke-virtual {v14, v0, v5, v5, v6}, LYk0;->a(IZZZ)F

    move-result v0

    :goto_a
    aput v21, v16, v7

    add-int/lit8 v21, v7, 0x1

    aput v17, v16, v21

    add-int/lit8 v21, v7, 0x2

    aput v0, v16, v21

    add-int/lit8 v0, v7, 0x3

    aput v18, v16, v0

    add-int/lit8 v7, v7, 0x4

    add-int/lit8 v15, v15, 0x1

    move/from16 v0, v22

    goto :goto_8

    :cond_b
    if-eq v12, v13, :cond_d

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v6, p1

    move-object/from16 v0, v16

    move-wide/from16 v4, v19

    goto/16 :goto_7

    :cond_c
    move-object/from16 v16, v0

    move-wide/from16 v19, v4

    move-object/from16 p1, v6

    :cond_d
    iget v0, v2, LWE1;->a:I

    invoke-static/range {v19 .. v20}, Lv92;->d(J)I

    move-result v4

    mul-int/lit8 v4, v4, 0x4

    add-int/2addr v4, v0

    iget v0, v2, LWE1;->a:I

    :goto_b
    if-ge v0, v4, :cond_e

    add-int/lit8 v5, v0, 0x1

    aget v6, v16, v5

    iget v7, v3, LVE1;->a:F

    add-float/2addr v6, v7

    aput v6, v16, v5

    add-int/lit8 v5, v0, 0x3

    aget v6, v16, v5

    add-float/2addr v6, v7

    aput v6, v16, v5

    add-int/lit8 v0, v0, 0x4

    goto :goto_b

    :cond_e
    iput v4, v2, LWE1;->a:I

    iget v0, v3, LVE1;->a:F

    invoke-virtual/range {p1 .. p1}, Lda;->b()F

    move-result v2

    add-float/2addr v2, v0

    iput v2, v3, LVE1;->a:F

    :goto_c
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :pswitch_0
    iget-object v0, v1, LAp;->c:Ljava/lang/Object;

    check-cast v0, LiE1;

    iget-object v2, v1, LAp;->d:Ljava/io/Serializable;

    check-cast v2, LYE1;

    iget-wide v5, v1, LAp;->b:J

    iget-object v3, v1, LAp;->e:Ljava/lang/Object;

    move-object v10, v3

    check-cast v10, LDz;

    move-object/from16 v3, p1

    check-cast v3, LKE;

    check-cast v3, LwJ0;

    invoke-virtual {v3}, LwJ0;->a()V

    iget v13, v0, LiE1;->a:F

    iget v14, v0, LiE1;->b:F

    iget-object v15, v3, LwJ0;->a:Lvu;

    iget-object v0, v15, Lvu;->b:LHS;

    iget-object v0, v0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LQ71;

    invoke-virtual {v0, v13, v14}, LQ71;->I(FF)V

    :try_start_0
    iget-object v0, v2, LYE1;->a:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LXq0;

    const/4 v11, 0x0

    const/16 v12, 0x37a

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    invoke-static/range {v3 .. v12}, LIW;->d(LIW;LXq0;JJFLDz;II)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, v15, Lvu;->b:LHS;

    iget-object v0, v0, LHS;->a:Ljava/lang/Object;

    check-cast v0, LQ71;

    neg-float v2, v13

    neg-float v3, v14

    invoke-virtual {v0, v2, v3}, LQ71;->I(FF)V

    goto :goto_c

    :catchall_0
    move-exception v0

    iget-object v2, v15, Lvu;->b:LHS;

    iget-object v2, v2, LHS;->a:Ljava/lang/Object;

    check-cast v2, LQ71;

    neg-float v3, v13

    neg-float v4, v14

    invoke-virtual {v2, v3, v4}, LQ71;->I(FF)V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
