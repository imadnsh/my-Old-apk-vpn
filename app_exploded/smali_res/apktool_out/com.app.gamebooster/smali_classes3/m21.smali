.class public final Lm21;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LTE1;

.field public g:LTE1;

.field public h:I

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LVE1;

.field public final synthetic l:LYE1;

.field public final synthetic m:LYE1;

.field public final synthetic n:F

.field public final synthetic o:LcT;

.field public final synthetic p:F

.field public final synthetic q:LlO1;


# direct methods
.method public constructor <init>(LVE1;LYE1;LYE1;FLcT;FLlO1;LyF;)V
    .locals 0

    iput-object p1, p0, Lm21;->k:LVE1;

    iput-object p2, p0, Lm21;->l:LYE1;

    iput-object p3, p0, Lm21;->m:LYE1;

    iput p4, p0, Lm21;->n:F

    iput-object p5, p0, Lm21;->o:LcT;

    iput p6, p0, Lm21;->p:F

    iput-object p7, p0, Lm21;->q:LlO1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 9

    new-instance v0, Lm21;

    iget v6, p0, Lm21;->p:F

    iget-object v7, p0, Lm21;->q:LlO1;

    iget-object v1, p0, Lm21;->k:LVE1;

    iget-object v2, p0, Lm21;->l:LYE1;

    iget-object v3, p0, Lm21;->m:LYE1;

    iget v4, p0, Lm21;->n:F

    iget-object v5, p0, Lm21;->o:LcT;

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, Lm21;-><init>(LVE1;LYE1;LYE1;FLcT;FLlO1;LyF;)V

    iput-object p1, v0, Lm21;->j:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LiO1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lm21;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lm21;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lm21;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v7, p0

    sget-object v8, LTG;->a:LTG;

    iget v0, v7, Lm21;->i:I

    iget-object v1, v7, Lm21;->m:LYE1;

    iget-object v2, v7, Lm21;->k:LVE1;

    const/4 v6, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, v7, Lm21;->l:LYE1;

    if-eqz v0, :cond_3

    if-eq v0, v4, :cond_2

    if-eq v0, v3, :cond_1

    if-ne v0, v6, :cond_0

    iget-object v0, v7, Lm21;->g:LTE1;

    iget-object v9, v7, Lm21;->f:LTE1;

    iget-object v10, v7, Lm21;->j:Ljava/lang/Object;

    check-cast v10, LiO1;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move v11, v3

    move v14, v4

    move-object v4, v5

    move/from16 v18, v6

    move-object v3, v9

    move-object v9, v0

    move-object/from16 v0, p1

    goto/16 :goto_4

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget v0, v7, Lm21;->h:I

    iget-object v9, v7, Lm21;->f:LTE1;

    iget-object v10, v7, Lm21;->j:Ljava/lang/Object;

    check-cast v10, LiO1;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v19, v1

    move-object/from16 v20, v2

    move v11, v3

    move v14, v4

    move-object v6, v5

    goto/16 :goto_3

    :cond_2
    iget-object v0, v7, Lm21;->g:LTE1;

    iget-object v9, v7, Lm21;->f:LTE1;

    iget-object v10, v7, Lm21;->j:Ljava/lang/Object;

    check-cast v10, LiO1;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move v11, v3

    move v14, v4

    move-object v4, v5

    move/from16 v18, v6

    move-object v3, v9

    move-object v9, v0

    move-object/from16 v0, p1

    goto/16 :goto_8

    :cond_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v7, Lm21;->j:Ljava/lang/Object;

    check-cast v0, LiO1;

    new-instance v9, LTE1;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iput-boolean v4, v9, LTE1;->a:Z

    :goto_0
    move-object v14, v9

    :goto_1
    iget-boolean v9, v14, LTE1;->a:Z

    sget-object v16, LTi2;->a:LTi2;

    if-eqz v9, :cond_c

    const/4 v9, 0x0

    iput-boolean v9, v14, LTE1;->a:Z

    iget v10, v2, LVE1;->a:F

    iget-object v11, v5, LYE1;->a:Ljava/lang/Object;

    check-cast v11, Ljd;

    iget-object v11, v11, Ljd;->b:LOl1;

    invoke-virtual {v11}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Number;

    invoke-virtual {v11}, Ljava/lang/Number;->floatValue()F

    move-result v11

    sub-float/2addr v10, v11

    iget-object v11, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v11, Li21;

    iget-boolean v11, v11, Li21;->c:Z

    iget-object v12, v7, Lm21;->o:LcT;

    if-nez v11, :cond_4

    invoke-static {v10}, Ljava/lang/Math;->abs(F)F

    move-result v11

    iget v13, v7, Lm21;->n:F

    cmpg-float v11, v11, v13

    if-gez v11, :cond_5

    :cond_4
    move-object v13, v0

    move v11, v3

    move/from16 v18, v6

    move-object v9, v14

    move v14, v4

    move-object v4, v5

    goto/16 :goto_6

    :cond_5
    invoke-static {v10}, Ljava/lang/Math;->signum(F)F

    move-result v10

    mul-float/2addr v10, v13

    invoke-virtual {v12, v0, v10}, LcT;->c(LiO1;F)F

    iget-object v11, v5, LYE1;->a:Ljava/lang/Object;

    check-cast v11, Ljd;

    iget-object v12, v11, Ljd;->b:LOl1;

    invoke-virtual {v12}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v12

    add-float/2addr v12, v10

    const/4 v10, 0x0

    const/16 v13, 0x1e

    invoke-static {v11, v12, v10, v13}, LLV1;->o(Ljd;FFI)Ljd;

    move-result-object v10

    iput-object v10, v5, LYE1;->a:Ljava/lang/Object;

    iget v11, v2, LVE1;->a:F

    iget-object v10, v10, Ljd;->b:LOl1;

    invoke-virtual {v10}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Number;

    invoke-virtual {v10}, Ljava/lang/Number;->floatValue()F

    move-result v10

    sub-float/2addr v11, v10

    invoke-static {v11}, Ljava/lang/Math;->abs(F)F

    move-result v10

    iget v11, v7, Lm21;->p:F

    div-float/2addr v10, v11

    invoke-static {v10}, Lfk0;->l0(F)I

    move-result v10

    const/16 v11, 0x64

    if-le v10, v11, :cond_6

    move v10, v11

    :cond_6
    iget-object v11, v5, LYE1;->a:Ljava/lang/Object;

    check-cast v11, Ljd;

    iget v12, v2, LVE1;->a:F

    move v13, v9

    new-instance v9, LK9;

    const/4 v15, 0x1

    move/from16 v17, v10

    iget-object v10, v7, Lm21;->o:LcT;

    move/from16 v18, v13

    iget-object v13, v7, Lm21;->q:LlO1;

    move v4, v12

    move/from16 v6, v18

    move-object v12, v2

    move-object v2, v11

    move-object v11, v1

    move/from16 v1, v17

    invoke-direct/range {v9 .. v15}, LK9;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v19, v14

    move-object v14, v9

    move-object/from16 v9, v19

    move-object/from16 v19, v11

    move-object/from16 v20, v12

    iput-object v0, v7, Lm21;->j:Ljava/lang/Object;

    iput-object v9, v7, Lm21;->f:LTE1;

    const/4 v11, 0x0

    iput-object v11, v7, Lm21;->g:LTE1;

    iput v1, v7, Lm21;->h:I

    iput v3, v7, Lm21;->i:I

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, LVE1;

    invoke-direct {v11}, Ljava/lang/Object;-><init>()V

    iget-object v12, v2, Ljd;->b:LOl1;

    invoke-virtual {v12}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Number;

    invoke-virtual {v12}, Ljava/lang/Number;->floatValue()F

    move-result v12

    iput v12, v11, LVE1;->a:F

    new-instance v12, Ljava/lang/Float;

    invoke-direct {v12, v4}, Ljava/lang/Float;-><init>(F)V

    sget-object v4, LPY;->b:LHT;

    invoke-static {v1, v6, v4, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v4

    move-object v6, v12

    move-object v12, v10

    new-instance v10, LiG;

    const/4 v15, 0x4

    move-object v13, v0

    invoke-direct/range {v10 .. v15}, LiG;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move v0, v3

    const/4 v3, 0x1

    move v11, v0

    move-object v0, v2

    move-object v2, v4

    move-object v1, v6

    move-object v4, v10

    const/4 v14, 0x1

    move-object v6, v5

    move-object v5, v7

    invoke-static/range {v0 .. v5}, LeM;->i(Ljd;Ljava/lang/Float;Lid;ZLkotlin/jvm/functions/Function1;LAF;)Ljava/lang/Object;

    move-result-object v0

    sget-object v1, LTG;->a:LTG;

    if-ne v0, v1, :cond_7

    goto :goto_2

    :cond_7
    move-object/from16 v0, v16

    :goto_2
    if-ne v0, v8, :cond_8

    goto/16 :goto_7

    :cond_8
    move-object v10, v13

    move/from16 v0, v17

    :goto_3
    iget-boolean v1, v9, LTE1;->a:Z

    if-nez v1, :cond_a

    const-wide/16 v1, 0x32

    int-to-long v3, v0

    sub-long/2addr v1, v3

    iput-object v10, v7, Lm21;->j:Ljava/lang/Object;

    iput-object v9, v7, Lm21;->f:LTE1;

    iput-object v9, v7, Lm21;->g:LTE1;

    const/4 v0, 0x3

    iput v0, v7, Lm21;->i:I

    move/from16 v18, v0

    iget-object v0, v7, Lm21;->o:LcT;

    iget-object v3, v7, Lm21;->q:LlO1;

    move-object v4, v6

    move-wide v5, v1

    move-object/from16 v1, v19

    move-object/from16 v2, v20

    invoke-static/range {v0 .. v7}, LcT;->b(LcT;LYE1;LVE1;LlO1;LYE1;JLAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_9

    goto :goto_7

    :cond_9
    move-object v3, v9

    :goto_4
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, v9, LTE1;->a:Z

    :goto_5
    move-object v5, v4

    move-object v0, v10

    move v4, v14

    move/from16 v6, v18

    move-object v14, v3

    move v3, v11

    goto/16 :goto_1

    :cond_a
    const/16 v18, 0x3

    move-object v5, v6

    move-object v0, v10

    move v3, v11

    move v4, v14

    move/from16 v6, v18

    move-object/from16 v1, v19

    move-object/from16 v2, v20

    goto/16 :goto_0

    :goto_6
    invoke-virtual {v12, v13, v10}, LcT;->c(LiO1;F)F

    iput-object v13, v7, Lm21;->j:Ljava/lang/Object;

    iput-object v9, v7, Lm21;->f:LTE1;

    iput-object v9, v7, Lm21;->g:LTE1;

    iput v14, v7, Lm21;->i:I

    iget-object v0, v7, Lm21;->o:LcT;

    iget-object v3, v7, Lm21;->q:LlO1;

    const-wide/16 v5, 0x32

    invoke-static/range {v0 .. v7}, LcT;->b(LcT;LYE1;LVE1;LlO1;LYE1;JLAF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v8, :cond_b

    :goto_7
    return-object v8

    :cond_b
    move-object v3, v9

    move-object v10, v13

    :goto_8
    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, v9, LTE1;->a:Z

    move-object/from16 v7, p0

    goto :goto_5

    :cond_c
    return-object v16
.end method
