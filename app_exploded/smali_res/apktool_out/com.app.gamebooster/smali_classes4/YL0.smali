.class public abstract LYL0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x9c4

    int-to-float v0, v0

    sput v0, LYL0;->a:F

    const/16 v0, 0x5dc

    int-to-float v0, v0

    sput v0, LYL0;->b:F

    const/16 v0, 0x32

    int-to-float v0, v0

    sput v0, LYL0;->c:F

    return-void
.end method

.method public static final a(LrM0;IILcR;LAF;)Ljava/lang/Object;
    .locals 27

    move/from16 v1, p1

    move-object/from16 v0, p3

    move-object/from16 v2, p4

    instance-of v3, v2, LXL0;

    if-eqz v3, :cond_0

    move-object v3, v2

    check-cast v3, LXL0;

    iget v4, v3, LXL0;->q:I

    const/high16 v5, -0x80000000

    and-int v6, v4, v5

    if-eqz v6, :cond_0

    sub-int/2addr v4, v5

    iput v4, v3, LXL0;->q:I

    goto :goto_0

    :cond_0
    new-instance v3, LXL0;

    invoke-direct {v3, v2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object v2, v3, LXL0;->p:Ljava/lang/Object;

    sget-object v4, LTG;->a:LTG;

    iget v5, v3, LXL0;->q:I

    const/16 v6, 0x1e

    const/4 v7, 0x0

    const/4 v8, 0x2

    const/4 v10, 0x1

    if-eqz v5, :cond_3

    if-eq v5, v10, :cond_2

    if-ne v5, v8, :cond_1

    iget v0, v3, LXL0;->j:I

    iget-object v1, v3, LXL0;->f:LrM0;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_e

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget v0, v3, LXL0;->l:I

    iget v1, v3, LXL0;->o:F

    iget v5, v3, LXL0;->n:F

    iget v11, v3, LXL0;->m:F

    iget v12, v3, LXL0;->k:I

    iget v13, v3, LXL0;->j:I

    iget-object v14, v3, LXL0;->i:LWE1;

    iget-object v15, v3, LXL0;->h:LYE1;

    iget-object v9, v3, LXL0;->g:LTE1;

    iget-object v8, v3, LXL0;->f:LrM0;

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lxz0; {:try_start_0 .. :try_end_0} :catch_0

    move v6, v5

    move/from16 v25, v12

    move v2, v13

    move-object v12, v14

    move-object v5, v3

    move v3, v1

    move-object v1, v8

    move-object v8, v9

    move-object v9, v15

    goto/16 :goto_8

    :catch_0
    move-exception v0

    move v6, v13

    goto/16 :goto_b

    :cond_3
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    int-to-float v2, v1

    cmpl-float v2, v2, v7

    if-ltz v2, :cond_4

    goto :goto_1

    :cond_4
    const-string v2, "Index should be non-negative"

    invoke-static {v2}, Lvw0;->a(Ljava/lang/String;)V

    :goto_1
    :try_start_1
    sget v2, LYL0;->a:F

    invoke-interface {v0, v2}, LcR;->f0(F)F

    move-result v2

    sget v5, LYL0;->b:F

    invoke-interface {v0, v5}, LcR;->f0(F)F

    move-result v5

    sget v8, LYL0;->c:F

    invoke-interface {v0, v8}, LcR;->f0(F)F

    move-result v0

    new-instance v8, LTE1;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    iput-boolean v10, v8, LTE1;->a:Z

    new-instance v9, LYE1;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    invoke-static {v7, v7, v6}, LLV1;->a(FFI)Ljd;

    move-result-object v11

    iput-object v11, v9, LYE1;->a:Ljava/lang/Object;

    invoke-static/range {p0 .. p1}, LYL0;->c(LrM0;I)Z

    move-result v11

    if-nez v11, :cond_c

    invoke-virtual/range {p0 .. p0}, LrM0;->c()I

    move-result v11

    if-le v1, v11, :cond_5

    move v11, v10

    goto :goto_2

    :cond_5
    const/4 v11, 0x0

    :goto_2
    new-instance v12, LWE1;

    invoke-direct {v12}, Ljava/lang/Object;-><init>()V

    iput v10, v12, LWE1;->a:I
    :try_end_1
    .catch Lxz0; {:try_start_1 .. :try_end_1} :catch_7

    move/from16 v25, p2

    move/from16 v23, v5

    move-object v5, v3

    move v3, v0

    move v0, v11

    move v11, v2

    move v2, v1

    move-object/from16 v1, p0

    :goto_3
    move-object/from16 v24, v12

    :try_start_2
    iget-boolean v12, v8, LTE1;->a:Z
    :try_end_2
    .catch Lxz0; {:try_start_2 .. :try_end_2} :catch_5

    if-eqz v12, :cond_f

    :try_start_3
    iget v12, v1, LrM0;->a:I

    packed-switch v12, :pswitch_data_0

    iget-object v12, v1, LrM0;->c:LdO1;

    check-cast v12, LXk1;

    invoke-virtual {v12}, LXk1;->m()I

    move-result v12

    goto :goto_4

    :pswitch_0
    iget-object v12, v1, LrM0;->c:LdO1;

    check-cast v12, LxM0;

    invoke-virtual {v12}, LxM0;->h()LoM0;

    move-result-object v12

    iget v12, v12, LoM0;->n:I
    :try_end_3
    .catch Lxz0; {:try_start_3 .. :try_end_3} :catch_6

    :goto_4
    if-lez v12, :cond_f

    :try_start_4
    invoke-virtual {v1, v2}, LrM0;->b(I)I

    move-result v12

    invoke-static {v12}, Ljava/lang/Math;->abs(I)I

    move-result v13
    :try_end_4
    .catch Lxz0; {:try_start_4 .. :try_end_4} :catch_5

    int-to-float v13, v13

    cmpg-float v13, v13, v11

    if-gez v13, :cond_7

    int-to-float v12, v12

    :try_start_5
    invoke-static {v12}, Ljava/lang/Math;->abs(F)F

    move-result v12

    invoke-static {v12, v3}, Ljava/lang/Math;->max(FF)F

    move-result v12
    :try_end_5
    .catch Lxz0; {:try_start_5 .. :try_end_5} :catch_1

    if-eqz v0, :cond_6

    goto :goto_5

    :cond_6
    neg-float v12, v12

    goto :goto_5

    :catch_1
    move-exception v0

    move-object v8, v1

    move v6, v2

    move-object v3, v5

    goto/16 :goto_b

    :cond_7
    if-eqz v0, :cond_8

    move v12, v11

    goto :goto_5

    :cond_8
    neg-float v12, v11

    :goto_5
    :try_start_6
    iget-object v13, v9, LYE1;->a:Ljava/lang/Object;

    check-cast v13, Ljd;

    invoke-static {v13, v7, v7, v6}, LLV1;->o(Ljd;FFI)Ljd;

    move-result-object v13

    iput-object v13, v9, LYE1;->a:Ljava/lang/Object;

    new-instance v20, LVE1;

    invoke-direct/range {v20 .. v20}, Ljava/lang/Object;-><init>()V
    :try_end_6
    .catch Lxz0; {:try_start_6 .. :try_end_6} :catch_5

    :try_start_7
    new-instance v14, Ljava/lang/Float;

    invoke-direct {v14, v12}, Ljava/lang/Float;-><init>(F)V
    :try_end_7
    .catch Lxz0; {:try_start_7 .. :try_end_7} :catch_6

    :try_start_8
    iget-object v15, v9, LYE1;->a:Ljava/lang/Object;

    check-cast v15, Ljd;

    invoke-virtual {v15}, Ljd;->b()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/Number;

    invoke-virtual {v15}, Ljava/lang/Number;->floatValue()F

    move-result v15

    cmpg-float v15, v15, v7

    if-nez v15, :cond_9

    move v15, v10

    goto :goto_6

    :cond_9
    const/4 v15, 0x0

    :goto_6
    xor-int/2addr v15, v10

    if-eqz v0, :cond_a

    move/from16 v22, v10

    goto :goto_7

    :cond_a
    const/16 v22, 0x0

    :goto_7
    new-instance v16, LWL0;
    :try_end_8
    .catch Lxz0; {:try_start_8 .. :try_end_8} :catch_5

    move-object/from16 v17, v1

    move/from16 v18, v2

    move-object/from16 v21, v8

    move-object/from16 v26, v9

    move/from16 v19, v12

    :try_start_9
    invoke-direct/range {v16 .. v26}, LWL0;-><init>(LrM0;IFLVE1;LTE1;ZFLWE1;ILYE1;)V
    :try_end_9
    .catch Lxz0; {:try_start_9 .. :try_end_9} :catch_4

    move-object/from16 v8, v17

    move/from16 v6, v18

    move-object/from16 v9, v21

    move/from16 v1, v23

    move-object/from16 v12, v24

    move/from16 v7, v25

    move-object/from16 v2, v26

    :try_start_a
    iput-object v8, v5, LXL0;->f:LrM0;

    iput-object v9, v5, LXL0;->g:LTE1;

    iput-object v2, v5, LXL0;->h:LYE1;

    iput-object v12, v5, LXL0;->i:LWE1;

    iput v6, v5, LXL0;->j:I

    iput v7, v5, LXL0;->k:I

    iput v11, v5, LXL0;->m:F

    iput v1, v5, LXL0;->n:F

    iput v3, v5, LXL0;->o:F

    iput v0, v5, LXL0;->l:I

    iput v10, v5, LXL0;->q:I
    :try_end_a
    .catch Lxz0; {:try_start_a .. :try_end_a} :catch_3

    const/16 v18, 0x0

    const/16 v22, 0x2

    move-object/from16 v21, v5

    move-object/from16 v17, v14

    move/from16 v19, v15

    move-object/from16 v20, v16

    move-object/from16 v16, v13

    :try_start_b
    invoke-static/range {v16 .. v22}, LeM;->j(Ljd;Ljava/lang/Float;LMY1;ZLkotlin/jvm/functions/Function1;LAF;I)Ljava/lang/Object;

    move-result-object v5
    :try_end_b
    .catch Lxz0; {:try_start_b .. :try_end_b} :catch_2

    if-ne v5, v4, :cond_b

    goto/16 :goto_d

    :cond_b
    move v5, v6

    move v6, v1

    move-object v1, v8

    move-object v8, v9

    move-object v9, v2

    move v2, v5

    move/from16 v25, v7

    move-object/from16 v5, v21

    :goto_8
    :try_start_c
    iget v7, v12, LWE1;->a:I

    add-int/2addr v7, v10

    iput v7, v12, LWE1;->a:I
    :try_end_c
    .catch Lxz0; {:try_start_c .. :try_end_c} :catch_1

    move/from16 v23, v6

    const/16 v6, 0x1e

    const/4 v7, 0x0

    goto/16 :goto_3

    :catch_2
    move-exception v0

    :goto_9
    move-object/from16 v3, v21

    goto :goto_b

    :catch_3
    move-exception v0

    :goto_a
    move-object/from16 v21, v5

    goto :goto_9

    :catch_4
    move-exception v0

    move-object/from16 v21, v5

    move-object/from16 v8, v17

    move/from16 v6, v18

    goto :goto_9

    :catch_5
    move-exception v0

    move-object v8, v1

    move v6, v2

    goto :goto_a

    :catch_6
    move-exception v0

    move-object v8, v1

    move v6, v2

    goto :goto_a

    :catch_7
    move-exception v0

    move-object/from16 v8, p0

    move v6, v1

    goto :goto_b

    :cond_c
    :try_start_d
    invoke-virtual/range {p0 .. p1}, LrM0;->b(I)I

    move-result v0

    new-instance v2, Lxz0;

    iget-object v5, v9, LYE1;->a:Ljava/lang/Object;

    check-cast v5, Ljd;

    invoke-direct {v2, v0, v5}, Lxz0;-><init>(ILjd;)V

    throw v2
    :try_end_d
    .catch Lxz0; {:try_start_d .. :try_end_d} :catch_7

    :goto_b
    iget-object v1, v0, Lxz0;->b:Ljd;

    const/16 v2, 0x1e

    const/4 v5, 0x0

    invoke-static {v1, v5, v5, v2}, LLV1;->o(Ljd;FFI)Ljd;

    move-result-object v16

    iget v0, v0, Lxz0;->a:I

    int-to-float v0, v0

    new-instance v1, LVE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/lang/Float;

    invoke-direct {v2, v0}, Ljava/lang/Float;-><init>(F)V

    invoke-virtual/range {v16 .. v16}, Ljd;->b()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    cmpg-float v5, v7, v5

    if-nez v5, :cond_d

    move v9, v10

    goto :goto_c

    :cond_d
    const/4 v9, 0x0

    :goto_c
    xor-int/lit8 v19, v9, 0x1

    new-instance v5, LV8;

    const/4 v7, 0x1

    invoke-direct {v5, v0, v1, v8, v7}, LV8;-><init>(FLjava/lang/Object;Ljava/lang/Object;I)V

    iput-object v8, v3, LXL0;->f:LrM0;

    const/4 v0, 0x0

    iput-object v0, v3, LXL0;->g:LTE1;

    iput-object v0, v3, LXL0;->h:LYE1;

    iput-object v0, v3, LXL0;->i:LWE1;

    iput v6, v3, LXL0;->j:I

    const/4 v1, 0x2

    iput v1, v3, LXL0;->q:I

    const/16 v18, 0x0

    const/16 v22, 0x2

    move-object/from16 v17, v2

    move-object/from16 v21, v3

    move-object/from16 v20, v5

    invoke-static/range {v16 .. v22}, LeM;->j(Ljd;Ljava/lang/Float;LMY1;ZLkotlin/jvm/functions/Function1;LAF;I)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v4, :cond_e

    :goto_d
    return-object v4

    :cond_e
    move v0, v6

    move-object v1, v8

    :goto_e
    invoke-virtual {v1, v0}, LrM0;->f(I)V

    :cond_f
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public static final b(ZLrM0;I)Z
    .locals 0

    if-eqz p0, :cond_1

    invoke-virtual {p1}, LrM0;->c()I

    move-result p0

    if-le p0, p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, LrM0;->c()I

    move-result p0

    if-ne p0, p2, :cond_3

    invoke-virtual {p1}, LrM0;->d()I

    move-result p0

    if-lez p0, :cond_3

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, LrM0;->c()I

    move-result p0

    if-ge p0, p2, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, LrM0;->c()I

    move-result p0

    if-ne p0, p2, :cond_3

    invoke-virtual {p1}, LrM0;->d()I

    move-result p0

    if-gez p0, :cond_3

    :goto_0
    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method

.method public static final c(LrM0;I)Z
    .locals 2

    invoke-virtual {p0}, LrM0;->c()I

    move-result v0

    invoke-virtual {p0}, LrM0;->e()I

    move-result p0

    const/4 v1, 0x0

    if-gt p1, p0, :cond_0

    if-gt v0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    return v1
.end method
