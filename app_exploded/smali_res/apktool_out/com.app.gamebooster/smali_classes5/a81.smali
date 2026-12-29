.class public final La81;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/util/List;

.field public g:Ljava/util/List;

.field public h:Ljava/util/List;

.field public i:LWE1;

.field public j:LWE1;

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:I

.field public n:I

.field public o:I

.field public p:I

.field public q:I

.field public final synthetic r:LuF;

.field public final synthetic s:Z

.field public final synthetic t:Ljava/lang/String;

.field public final synthetic u:LjV0;

.field public final synthetic v:I


# direct methods
.method public constructor <init>(LuF;ZLjava/lang/String;LjV0;ILyF;)V
    .locals 0

    iput-object p1, p0, La81;->r:LuF;

    iput-boolean p2, p0, La81;->s:Z

    iput-object p3, p0, La81;->t:Ljava/lang/String;

    iput-object p4, p0, La81;->u:LjV0;

    iput p5, p0, La81;->v:I

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, La81;

    iget-object v4, p0, La81;->u:LjV0;

    iget v5, p0, La81;->v:I

    iget-object v1, p0, La81;->r:LuF;

    iget-boolean v2, p0, La81;->s:Z

    iget-object v3, p0, La81;->t:Ljava/lang/String;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, La81;-><init>(LuF;ZLjava/lang/String;LjV0;ILyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, La81;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, La81;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, La81;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 33

    move-object/from16 v1, p0

    const-string v2, "ms, spikes="

    const-string v3, "%, jitter="

    const-string v4, "ms, packetLoss="

    sget-object v5, LTG;->a:LTG;

    iget v0, v1, La81;->q:I

    iget v6, v1, La81;->v:I

    iget-object v7, v1, La81;->u:LjV0;

    const/4 v8, 0x3

    const/4 v9, 0x2

    const-string v10, "NONE"

    const-string v11, "NetworkPingHelper"

    iget-object v12, v1, La81;->t:Ljava/lang/String;

    const/4 v14, 0x1

    if-eqz v0, :cond_3

    if-eq v0, v14, :cond_2

    if-eq v0, v9, :cond_1

    if-ne v0, v8, :cond_0

    iget v0, v1, La81;->p:I

    iget v8, v1, La81;->o:I

    iget v9, v1, La81;->n:I

    iget v13, v1, La81;->m:I

    iget-object v15, v1, La81;->l:Ljava/lang/String;

    iget-object v14, v1, La81;->k:Ljava/lang/String;

    move/from16 v17, v0

    iget-object v0, v1, La81;->j:LWE1;

    move-object/from16 v18, v0

    iget-object v0, v1, La81;->i:LWE1;

    move-object/from16 v19, v0

    iget-object v0, v1, La81;->h:Ljava/util/List;

    check-cast v0, Ljava/util/List;

    move-object/from16 v20, v0

    iget-object v0, v1, La81;->g:Ljava/util/List;

    check-cast v0, Ljava/util/List;

    move-object/from16 v21, v0

    iget-object v0, v1, La81;->f:Ljava/util/List;

    check-cast v0, Ljava/util/List;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v16, v12

    move-object v12, v10

    move v10, v13

    move-object/from16 v13, v16

    move-object/from16 v23, v2

    move-object/from16 v28, v3

    move-object/from16 v29, v4

    move v2, v6

    move-object/from16 v22, v11

    move-object v6, v14

    move-object v11, v15

    move-object/from16 v14, v18

    move-object/from16 v18, v20

    move-object/from16 v3, v21

    const/16 v16, 0x1

    move-object v15, v1

    move-object/from16 v21, v7

    const/4 v1, 0x3

    move-object v7, v5

    move v5, v8

    move-object/from16 v8, v19

    goto/16 :goto_36

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    iget v8, v1, La81;->p:I

    iget v9, v1, La81;->o:I

    iget v13, v1, La81;->n:I

    iget v14, v1, La81;->m:I

    iget-object v15, v1, La81;->l:Ljava/lang/String;

    move/from16 v17, v8

    iget-object v8, v1, La81;->k:Ljava/lang/String;

    move-object/from16 v18, v8

    iget-object v8, v1, La81;->j:LWE1;

    move-object/from16 v19, v8

    iget-object v8, v1, La81;->i:LWE1;

    iget-object v0, v1, La81;->h:Ljava/util/List;

    move-object/from16 v20, v0

    check-cast v20, Ljava/util/List;

    iget-object v0, v1, La81;->g:Ljava/util/List;

    move-object/from16 v21, v0

    check-cast v21, Ljava/util/List;

    iget-object v0, v1, La81;->f:Ljava/util/List;

    move-object/from16 v22, v0

    check-cast v22, Ljava/util/List;

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    move-object v0, v5

    move-object v5, v1

    move-object v1, v7

    move-object v7, v0

    move-object v0, v4

    move-object v4, v2

    move v2, v6

    move-object v6, v11

    move-object v11, v0

    move-object/from16 v0, v19

    move-object/from16 v19, v10

    move v10, v14

    move-object v14, v0

    move-object/from16 v28, v3

    move v0, v9

    move-object/from16 v31, v12

    move v9, v13

    move/from16 v13, v17

    move-object/from16 v27, v20

    move-object/from16 v17, v21

    move-object/from16 v30, v22

    const/4 v3, 0x2

    goto/16 :goto_15

    :catch_0
    move-exception v0

    move-object/from16 v23, v2

    move-object/from16 v28, v3

    move-object/from16 v29, v4

    move v2, v6

    move/from16 p1, v9

    move-object v6, v11

    move-object/from16 v31, v12

    move v3, v13

    move/from16 v32, v14

    move-object v11, v15

    move/from16 v13, v17

    move-object/from16 v4, v18

    move-object/from16 v14, v19

    move-object v12, v5

    move-object v9, v8

    move-object/from16 v19, v10

    move-object/from16 v10, v20

    move-object/from16 v8, v22

    move-object v5, v1

    move-object v1, v7

    move-object/from16 v7, v21

    goto/16 :goto_33

    :catch_1
    move-exception v0

    move-object v15, v1

    goto/16 :goto_37

    :cond_2
    iget v8, v1, La81;->p:I

    iget v9, v1, La81;->o:I

    iget v13, v1, La81;->n:I

    iget v14, v1, La81;->m:I

    iget-object v15, v1, La81;->l:Ljava/lang/String;

    move/from16 v17, v8

    iget-object v8, v1, La81;->k:Ljava/lang/String;

    move-object/from16 v18, v8

    iget-object v8, v1, La81;->j:LWE1;

    move-object/from16 v19, v8

    iget-object v8, v1, La81;->i:LWE1;

    iget-object v0, v1, La81;->h:Ljava/util/List;

    move-object/from16 v20, v0

    check-cast v20, Ljava/util/List;

    iget-object v0, v1, La81;->g:Ljava/util/List;

    move-object/from16 v21, v0

    check-cast v21, Ljava/util/List;

    iget-object v0, v1, La81;->f:Ljava/util/List;

    move-object/from16 v22, v0

    check-cast v22, Ljava/util/List;

    :try_start_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    move-object/from16 v0, v19

    move-object/from16 v19, v10

    move v10, v14

    move-object v14, v0

    move-object/from16 v0, p1

    move-object/from16 v23, v2

    move-object v2, v8

    move/from16 p1, v17

    move-object/from16 v8, v22

    move-object/from16 v22, v11

    move-object/from16 v11, v20

    move/from16 v20, v6

    move-object/from16 v6, v21

    move-object/from16 v21, v7

    move-object/from16 v7, v18

    goto/16 :goto_1

    :cond_3
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    new-instance v13, LWE1;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    new-instance v14, LWE1;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    const-string v15, "8.8.8.8"

    const-string v17, "1.1.1.1"

    move-object/from16 p1, v0

    move/from16 v20, v6

    move-object/from16 v21, v7

    move-object/from16 v18, v9

    move-object/from16 v19, v10

    move-object v6, v15

    move-object/from16 v7, v17

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v15, 0x0

    move-object/from16 v17, v8

    move-object v8, v13

    const/4 v13, 0x0

    :goto_0
    iget-object v0, v1, La81;->r:LuF;

    invoke-static {v0}, LZI;->F(LSG;)Z

    move-result v0

    if-eqz v0, :cond_15

    :try_start_2
    sget-object v0, Le81;->a:LT41;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3c

    move-object/from16 v22, v11

    :try_start_3
    iget-boolean v11, v1, La81;->s:Z
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_34
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3b

    move-object/from16 v23, v2

    :try_start_4
    move-object/from16 v2, p1

    check-cast v2, Ljava/util/List;

    iput-object v2, v1, La81;->f:Ljava/util/List;

    move-object/from16 v2, v17

    check-cast v2, Ljava/util/List;

    iput-object v2, v1, La81;->g:Ljava/util/List;

    move-object/from16 v2, v18

    check-cast v2, Ljava/util/List;

    iput-object v2, v1, La81;->h:Ljava/util/List;
    :try_end_4
    .catch Ljava/util/concurrent/CancellationException; {:try_start_4 .. :try_end_4} :catch_34
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3a

    :try_start_5
    iput-object v8, v1, La81;->i:LWE1;

    iput-object v14, v1, La81;->j:LWE1;

    iput-object v6, v1, La81;->k:Ljava/lang/String;

    iput-object v7, v1, La81;->l:Ljava/lang/String;

    iput v10, v1, La81;->m:I

    iput v9, v1, La81;->n:I

    iput v15, v1, La81;->o:I

    iput v13, v1, La81;->p:I

    const/4 v2, 0x1

    iput v2, v1, La81;->q:I
    :try_end_5
    .catch Ljava/util/concurrent/CancellationException; {:try_start_5 .. :try_end_5} :catch_34
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_39

    :try_start_6
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, Lk81;
    :try_end_6
    .catch Ljava/util/concurrent/CancellationException; {:try_start_6 .. :try_end_6} :catch_34
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_38

    move-object/from16 v24, v6

    const/4 v6, 0x0

    :try_start_7
    invoke-direct {v2, v6, v0, v12, v11}, Lk81;-><init>(LyF;LT41;Ljava/lang/String;Z)V

    invoke-static {v2, v1}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_7
    .catch Ljava/util/concurrent/CancellationException; {:try_start_7 .. :try_end_7} :catch_34
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_37

    if-ne v0, v5, :cond_4

    move-object v15, v1

    move-object v7, v5

    goto/16 :goto_35

    :cond_4
    move-object v2, v8

    move-object/from16 v6, v17

    move-object/from16 v11, v18

    move-object/from16 v8, p1

    move/from16 p1, v13

    move v13, v9

    move v9, v15

    move-object v15, v7

    move-object/from16 v7, v24

    :goto_1
    :try_start_8
    check-cast v0, Lf81;
    :try_end_8
    .catch Ljava/util/concurrent/CancellationException; {:try_start_8 .. :try_end_8} :catch_34
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_36

    move/from16 v17, v9

    :try_start_9
    iget-object v9, v0, Lf81;->a:Lg81;
    :try_end_9
    .catch Ljava/util/concurrent/CancellationException; {:try_start_9 .. :try_end_9} :catch_34
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_35

    if-eqz v9, :cond_5

    move/from16 v18, v10

    :try_start_a
    iget-object v10, v9, Lg81;->c:Ljava/lang/String;
    :try_end_a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_a .. :try_end_a} :catch_1
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2

    goto :goto_3

    :catch_2
    move-exception v0

    move-object v9, v2

    move-object/from16 v28, v3

    move-object/from16 v29, v4

    move-object v4, v7

    move-object v10, v11

    move-object/from16 v31, v12

    move v3, v13

    move-object v11, v15

    move/from16 v32, v18

    move/from16 v2, v20

    move/from16 v13, p1

    move-object v12, v5

    move-object v7, v6

    move/from16 p1, v17

    move-object/from16 v6, v22

    move-object v5, v1

    :goto_2
    move-object/from16 v1, v21

    goto/16 :goto_33

    :cond_5
    move/from16 v18, v10

    move-object/from16 v10, v19

    :goto_3
    move/from16 v24, v13

    add-int/lit8 v13, v18, 0x1

    move-object/from16 v25, v5

    if-eqz v9, :cond_7

    add-int/lit8 v18, v24, 0x1

    move-object/from16 v26, v6

    :try_start_b
    iget-wide v5, v9, Lg81;->a:D

    new-instance v9, Ljava/lang/Double;

    invoke-direct {v9, v5, v6}, Ljava/lang/Double;-><init>(D)V

    invoke-interface {v8, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v5

    const/16 v6, 0x3e8

    if-le v5, v6, :cond_6

    const/4 v5, 0x0

    invoke-interface {v8, v5}, Ljava/util/List;->remove(I)Ljava/lang/Object;
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_1
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_3

    goto :goto_4

    :catch_3
    move-exception v0

    move-object v5, v1

    move-object v9, v2

    move-object/from16 v28, v3

    move-object/from16 v29, v4

    move-object v4, v7

    move-object v10, v11

    move-object/from16 v31, v12

    move/from16 v32, v13

    move-object v11, v15

    move/from16 v3, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v12, v25

    move-object/from16 v7, v26

    move/from16 v13, p1

    move/from16 p1, v17

    goto/16 :goto_33

    :cond_6
    :goto_4
    move/from16 v5, v18

    goto :goto_5

    :cond_7
    move-object/from16 v26, v6

    move/from16 v5, v24

    :goto_5
    :try_start_c
    iget-object v6, v0, Lf81;->b:Lg81;
    :try_end_c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_c .. :try_end_c} :catch_34
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_33

    if-eqz v6, :cond_8

    :try_start_d
    iget-object v9, v6, Lg81;->c:Ljava/lang/String;
    :try_end_d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_d .. :try_end_d} :catch_1
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_4

    goto :goto_6

    :catch_4
    move-exception v0

    move-object v9, v2

    move-object/from16 v28, v3

    move-object/from16 v29, v4

    move v3, v5

    move-object v4, v7

    move-object v10, v11

    move-object/from16 v31, v12

    move/from16 v32, v13

    move-object v11, v15

    move/from16 v2, v20

    move-object/from16 v6, v22

    move-object/from16 v12, v25

    move-object/from16 v7, v26

    move/from16 v13, p1

    move-object v5, v1

    move/from16 p1, v17

    goto :goto_2

    :cond_8
    move-object/from16 v9, v19

    :goto_6
    add-int/lit8 v1, v17, 0x1

    if-eqz v6, :cond_a

    add-int/lit8 v17, p1, 0x1

    move-object/from16 v28, v3

    move-object/from16 v29, v4

    :try_start_e
    iget-wide v3, v6, Lg81;->a:D

    new-instance v6, Ljava/lang/Double;

    invoke-direct {v6, v3, v4}, Ljava/lang/Double;-><init>(D)V
    :try_end_e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_e .. :try_end_e} :catch_6
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_7

    move-object/from16 v3, v26

    :try_start_f
    invoke-interface {v3, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v4

    const/16 v6, 0x3e8

    if-le v4, v6, :cond_9

    const/4 v4, 0x0

    invoke-interface {v3, v4}, Ljava/util/List;->remove(I)Ljava/lang/Object;
    :try_end_f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_f .. :try_end_f} :catch_6
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_5

    goto :goto_9

    :catch_5
    move-exception v0

    :goto_7
    move/from16 p1, v1

    move-object v9, v2

    move-object v4, v7

    move-object v10, v11

    move-object/from16 v31, v12

    move/from16 v32, v13

    move-object v11, v15

    move/from16 v13, v17

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v12, v25

    :goto_8
    move-object v7, v3

    move v3, v5

    move-object/from16 v5, p0

    goto/16 :goto_33

    :catch_6
    move-exception v0

    move-object/from16 v15, p0

    goto/16 :goto_37

    :cond_9
    :goto_9
    move/from16 v4, v17

    goto :goto_a

    :catch_7
    move-exception v0

    move-object/from16 v3, v26

    goto :goto_7

    :cond_a
    move-object/from16 v28, v3

    move-object/from16 v29, v4

    move-object/from16 v3, v26

    move/from16 v4, p1

    :goto_a
    :try_start_10
    iget-object v0, v0, Lf81;->c:Lg81;
    :try_end_10
    .catch Ljava/util/concurrent/CancellationException; {:try_start_10 .. :try_end_10} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_32

    if-eqz v0, :cond_b

    :try_start_11
    iget-object v6, v0, Lg81;->c:Ljava/lang/String;
    :try_end_11
    .catch Ljava/util/concurrent/CancellationException; {:try_start_11 .. :try_end_11} :catch_6
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_8

    goto :goto_c

    :catch_8
    move-exception v0

    move/from16 p1, v1

    :goto_b
    move-object v9, v2

    move-object v10, v11

    move-object/from16 v31, v12

    move/from16 v32, v13

    move-object v11, v15

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v12, v25

    move v13, v4

    move-object v4, v7

    goto :goto_8

    :cond_b
    move-object/from16 v6, v19

    :goto_c
    if-eqz v12, :cond_e

    move-object/from16 v17, v6

    :try_start_12
    iget v6, v2, LWE1;->a:I

    const/16 v16, 0x1

    add-int/lit8 v6, v6, 0x1

    iput v6, v2, LWE1;->a:I

    if-eqz v0, :cond_d

    iget v6, v14, LWE1;->a:I

    add-int/lit8 v6, v6, 0x1

    iput v6, v14, LWE1;->a:I
    :try_end_12
    .catch Ljava/util/concurrent/CancellationException; {:try_start_12 .. :try_end_12} :catch_6
    .catch Ljava/lang/Exception; {:try_start_12 .. :try_end_12} :catch_d

    move v6, v1

    :try_start_13
    iget-wide v0, v0, Lg81;->a:D
    :try_end_13
    .catch Ljava/util/concurrent/CancellationException; {:try_start_13 .. :try_end_13} :catch_6
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_c

    move/from16 p1, v6

    :try_start_14
    new-instance v6, Ljava/lang/Double;

    invoke-direct {v6, v0, v1}, Ljava/lang/Double;-><init>(D)V
    :try_end_14
    .catch Ljava/util/concurrent/CancellationException; {:try_start_14 .. :try_end_14} :catch_6
    .catch Ljava/lang/Exception; {:try_start_14 .. :try_end_14} :catch_b

    :try_start_15
    invoke-interface {v11, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {v11}, Ljava/util/List;->size()I

    move-result v0
    :try_end_15
    .catch Ljava/util/concurrent/CancellationException; {:try_start_15 .. :try_end_15} :catch_6
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_a

    const/16 v6, 0x3e8

    if-le v0, v6, :cond_c

    const/4 v1, 0x0

    :try_start_16
    invoke-interface {v11, v1}, Ljava/util/List;->remove(I)Ljava/lang/Object;
    :try_end_16
    .catch Ljava/util/concurrent/CancellationException; {:try_start_16 .. :try_end_16} :catch_6
    .catch Ljava/lang/Exception; {:try_start_16 .. :try_end_16} :catch_9

    goto :goto_f

    :catch_9
    move-exception v0

    goto :goto_b

    :cond_c
    :goto_d
    const/4 v1, 0x0

    goto :goto_f

    :catch_a
    move-exception v0

    :goto_e
    const/4 v1, 0x0

    goto :goto_b

    :catch_b
    move-exception v0

    goto :goto_e

    :catch_c
    move-exception v0

    move/from16 p1, v6

    goto :goto_e

    :catch_d
    move-exception v0

    move/from16 p1, v1

    goto :goto_e

    :cond_d
    move/from16 p1, v1

    goto :goto_d

    :cond_e
    move/from16 p1, v1

    move-object/from16 v17, v6

    goto :goto_d

    :goto_f
    :try_start_17
    sget-object v0, Le81;->a:LT41;
    :try_end_17
    .catch Ljava/util/concurrent/CancellationException; {:try_start_17 .. :try_end_17} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_31

    :try_start_18
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8, v13, v5, v7, v10}, LT41;->o(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;)LSn1;

    move-result-object v0
    :try_end_18
    .catch Ljava/util/concurrent/CancellationException; {:try_start_18 .. :try_end_18} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_30

    move/from16 v6, p1

    :try_start_19
    invoke-static {v3, v6, v4, v15, v9}, LT41;->o(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;)LSn1;

    move-result-object v9
    :try_end_19
    .catch Ljava/util/concurrent/CancellationException; {:try_start_19 .. :try_end_19} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_2f

    if-eqz v12, :cond_f

    :try_start_1a
    iget v10, v2, LWE1;->a:I

    iget v1, v14, LWE1;->a:I
    :try_end_1a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1a .. :try_end_1a} :catch_6
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_f

    move-object/from16 v26, v3

    move-object/from16 v3, v17

    :try_start_1b
    invoke-static {v11, v10, v1, v12, v3}, LT41;->o(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;)LSn1;

    move-result-object v1
    :try_end_1b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1b .. :try_end_1b} :catch_6
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_e

    :goto_10
    move-object v3, v11

    goto :goto_13

    :catch_e
    move-exception v0

    :goto_11
    move-object v9, v2

    move v3, v5

    move/from16 p1, v6

    move-object v10, v11

    move-object/from16 v31, v12

    move/from16 v32, v13

    move-object v11, v15

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v12, v25

    move-object/from16 v5, p0

    move v13, v4

    move-object v4, v7

    :goto_12
    move-object/from16 v7, v26

    goto/16 :goto_33

    :catch_f
    move-exception v0

    move-object/from16 v26, v3

    goto :goto_11

    :cond_f
    move-object/from16 v26, v3

    const/4 v1, 0x0

    goto :goto_10

    :goto_13
    :try_start_1c
    iget-wide v10, v0, LSn1;->a:D
    :try_end_1c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1c .. :try_end_1c} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_2e

    move-object/from16 v27, v3

    move/from16 v17, v4

    :try_start_1d
    iget-wide v3, v0, LSn1;->b:D
    :try_end_1d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1d .. :try_end_1d} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_2d

    move/from16 v18, v5

    move/from16 p1, v6

    :try_start_1e
    iget-wide v5, v0, LSn1;->c:D
    :try_end_1e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1e .. :try_end_1e} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_1e .. :try_end_1e} :catch_2c

    move-object/from16 v30, v8

    :try_start_1f
    iget v8, v0, LSn1;->d:I
    :try_end_1f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1f .. :try_end_1f} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_2b

    move-object/from16 v31, v12

    :try_start_20
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_20
    .catch Ljava/util/concurrent/CancellationException; {:try_start_20 .. :try_end_20} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_20 .. :try_end_20} :catch_2a

    move/from16 v32, v13

    :try_start_21
    const-string v13, "Metrics - Google: latency="

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v10, v11}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;
    :try_end_21
    .catch Ljava/util/concurrent/CancellationException; {:try_start_21 .. :try_end_21} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_21 .. :try_end_21} :catch_29

    move-object/from16 v11, v29

    :try_start_22
    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;
    :try_end_22
    .catch Ljava/util/concurrent/CancellationException; {:try_start_22 .. :try_end_22} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_22 .. :try_end_22} :catch_28

    move-object/from16 v3, v28

    :try_start_23
    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v5, v6}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;
    :try_end_23
    .catch Ljava/util/concurrent/CancellationException; {:try_start_23 .. :try_end_23} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_23 .. :try_end_23} :catch_27

    move-object/from16 v4, v23

    :try_start_24
    invoke-virtual {v12, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5
    :try_end_24
    .catch Ljava/util/concurrent/CancellationException; {:try_start_24 .. :try_end_24} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_24 .. :try_end_24} :catch_26

    move-object/from16 v6, v22

    :try_start_25
    invoke-static {v6, v5}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    iget-wide v12, v9, LSn1;->a:D
    :try_end_25
    .catch Ljava/util/concurrent/CancellationException; {:try_start_25 .. :try_end_25} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_25 .. :try_end_25} :catch_25

    move-object v5, v7

    :try_start_26
    iget-wide v7, v9, LSn1;->b:D
    :try_end_26
    .catch Ljava/util/concurrent/CancellationException; {:try_start_26 .. :try_end_26} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_26 .. :try_end_26} :catch_24

    move-object v10, v14

    move-object/from16 v22, v15

    :try_start_27
    iget-wide v14, v9, LSn1;->c:D
    :try_end_27
    .catch Ljava/util/concurrent/CancellationException; {:try_start_27 .. :try_end_27} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_27 .. :try_end_27} :catch_23

    move-object/from16 v23, v5

    :try_start_28
    iget v5, v9, LSn1;->d:I
    :try_end_28
    .catch Ljava/util/concurrent/CancellationException; {:try_start_28 .. :try_end_28} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_28 .. :try_end_28} :catch_22

    move-object/from16 v24, v10

    :try_start_29
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V
    :try_end_29
    .catch Ljava/util/concurrent/CancellationException; {:try_start_29 .. :try_end_29} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_29 .. :try_end_29} :catch_21

    move-object/from16 v28, v2

    :try_start_2a
    const-string v2, "Metrics - Cloudflare: latency="

    invoke-virtual {v10, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v12, v13}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v14, v15}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v6, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2a
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2a .. :try_end_2a} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_2a .. :try_end_2a} :catch_20

    if-eqz v1, :cond_10

    :try_start_2b
    iget-wide v7, v1, LSn1;->a:D

    iget-wide v12, v1, LSn1;->b:D

    iget-wide v14, v1, LSn1;->c:D

    iget v2, v1, LSn1;->d:I

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "Metrics - Gateway: latency="

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v7, v8}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12, v13}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v14, v15}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v6, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2b .. :try_end_2b} :catch_6
    .catch Ljava/lang/Exception; {:try_start_2b .. :try_end_2b} :catch_10

    goto :goto_14

    :catch_10
    move-exception v0

    move-object/from16 v1, v23

    move-object/from16 v23, v4

    move-object v4, v1

    move-object/from16 v5, p0

    move-object/from16 v29, v11

    move/from16 v13, v17

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v11, v22

    move-object/from16 v14, v24

    move-object/from16 v12, v25

    move-object/from16 v7, v26

    move-object/from16 v10, v27

    move-object/from16 v9, v28

    move-object/from16 v8, v30

    move-object/from16 v28, v3

    move/from16 v3, v18

    goto/16 :goto_33

    :cond_10
    :goto_14
    :try_start_2c
    new-instance v2, LTn1;

    invoke-direct {v2, v0, v9, v1}, LTn1;-><init>(LSn1;LSn1;LSn1;)V
    :try_end_2c
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2c .. :try_end_2c} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_2c .. :try_end_2c} :catch_20

    move-object/from16 v1, v21

    :try_start_2d
    invoke-virtual {v1, v2}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2d
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2d .. :try_end_2d} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_2d .. :try_end_2d} :catch_1e

    move/from16 v2, v20

    int-to-long v7, v2

    :try_start_2e
    move-object/from16 v0, v30

    check-cast v0, Ljava/util/List;
    :try_end_2e
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2e .. :try_end_2e} :catch_1f
    .catch Ljava/lang/Exception; {:try_start_2e .. :try_end_2e} :catch_1d

    move-object/from16 v5, p0

    :try_start_2f
    iput-object v0, v5, La81;->f:Ljava/util/List;
    :try_end_2f
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2f .. :try_end_2f} :catch_12
    .catch Ljava/lang/Exception; {:try_start_2f .. :try_end_2f} :catch_1c

    :try_start_30
    move-object/from16 v0, v26

    check-cast v0, Ljava/util/List;

    iput-object v0, v5, La81;->g:Ljava/util/List;

    move-object/from16 v0, v27

    check-cast v0, Ljava/util/List;

    iput-object v0, v5, La81;->h:Ljava/util/List;
    :try_end_30
    .catch Ljava/util/concurrent/CancellationException; {:try_start_30 .. :try_end_30} :catch_12
    .catch Ljava/lang/Exception; {:try_start_30 .. :try_end_30} :catch_1b

    move-object/from16 v9, v28

    :try_start_31
    iput-object v9, v5, La81;->i:LWE1;
    :try_end_31
    .catch Ljava/util/concurrent/CancellationException; {:try_start_31 .. :try_end_31} :catch_12
    .catch Ljava/lang/Exception; {:try_start_31 .. :try_end_31} :catch_1a

    move-object/from16 v10, v24

    :try_start_32
    iput-object v10, v5, La81;->j:LWE1;
    :try_end_32
    .catch Ljava/util/concurrent/CancellationException; {:try_start_32 .. :try_end_32} :catch_12
    .catch Ljava/lang/Exception; {:try_start_32 .. :try_end_32} :catch_19

    move-object/from16 v12, v23

    :try_start_33
    iput-object v12, v5, La81;->k:Ljava/lang/String;
    :try_end_33
    .catch Ljava/util/concurrent/CancellationException; {:try_start_33 .. :try_end_33} :catch_12
    .catch Ljava/lang/Exception; {:try_start_33 .. :try_end_33} :catch_18

    move-object/from16 v15, v22

    :try_start_34
    iput-object v15, v5, La81;->l:Ljava/lang/String;
    :try_end_34
    .catch Ljava/util/concurrent/CancellationException; {:try_start_34 .. :try_end_34} :catch_12
    .catch Ljava/lang/Exception; {:try_start_34 .. :try_end_34} :catch_17

    move/from16 v13, v32

    :try_start_35
    iput v13, v5, La81;->m:I
    :try_end_35
    .catch Ljava/util/concurrent/CancellationException; {:try_start_35 .. :try_end_35} :catch_12
    .catch Ljava/lang/Exception; {:try_start_35 .. :try_end_35} :catch_16

    move/from16 v14, v18

    :try_start_36
    iput v14, v5, La81;->n:I
    :try_end_36
    .catch Ljava/util/concurrent/CancellationException; {:try_start_36 .. :try_end_36} :catch_12
    .catch Ljava/lang/Exception; {:try_start_36 .. :try_end_36} :catch_15

    move-object/from16 v28, v3

    move/from16 v3, p1

    :try_start_37
    iput v3, v5, La81;->o:I
    :try_end_37
    .catch Ljava/util/concurrent/CancellationException; {:try_start_37 .. :try_end_37} :catch_12
    .catch Ljava/lang/Exception; {:try_start_37 .. :try_end_37} :catch_14

    move/from16 p1, v3

    move/from16 v3, v17

    :try_start_38
    iput v3, v5, La81;->p:I
    :try_end_38
    .catch Ljava/util/concurrent/CancellationException; {:try_start_38 .. :try_end_38} :catch_12
    .catch Ljava/lang/Exception; {:try_start_38 .. :try_end_38} :catch_13

    move/from16 v17, v3

    const/4 v3, 0x2

    :try_start_39
    iput v3, v5, La81;->q:I

    invoke-static {v7, v8, v5}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v0
    :try_end_39
    .catch Ljava/util/concurrent/CancellationException; {:try_start_39 .. :try_end_39} :catch_12
    .catch Ljava/lang/Exception; {:try_start_39 .. :try_end_39} :catch_11

    move-object/from16 v7, v25

    if-ne v0, v7, :cond_11

    move-object v15, v5

    goto/16 :goto_35

    :cond_11
    move/from16 v0, p1

    move-object v8, v9

    move-object/from16 v18, v12

    move v9, v14

    move-object v14, v10

    move v10, v13

    move/from16 v13, v17

    move-object/from16 v17, v26

    :goto_15
    move-object/from16 v21, v1

    move/from16 v20, v2

    move-object v2, v4

    move-object v1, v5

    move-object v5, v7

    move-object v4, v11

    move-object v7, v15

    move-object/from16 v3, v28

    move-object/from16 p1, v30

    move-object/from16 v12, v31

    move v15, v0

    move-object v11, v6

    move-object/from16 v6, v18

    move-object/from16 v18, v27

    goto/16 :goto_0

    :catch_11
    move-exception v0

    move-object/from16 v7, v25

    :goto_16
    move-object/from16 v23, v4

    move-object/from16 v29, v11

    :goto_17
    move-object v4, v12

    move/from16 v32, v13

    :goto_18
    move v3, v14

    move-object v11, v15

    move/from16 v13, v17

    move-object/from16 v8, v30

    :goto_19
    move-object v12, v7

    move-object v14, v10

    :goto_1a
    move-object/from16 v7, v26

    move-object/from16 v10, v27

    goto/16 :goto_33

    :catch_12
    move-exception v0

    :goto_1b
    move-object v15, v5

    goto/16 :goto_37

    :catch_13
    move-exception v0

    move/from16 v17, v3

    :goto_1c
    move-object/from16 v7, v25

    :goto_1d
    const/4 v3, 0x2

    goto :goto_16

    :catch_14
    move-exception v0

    move/from16 p1, v3

    goto :goto_1c

    :catch_15
    move-exception v0

    move-object/from16 v28, v3

    goto :goto_1c

    :catch_16
    move-exception v0

    move-object/from16 v28, v3

    move/from16 v14, v18

    goto :goto_1c

    :catch_17
    move-exception v0

    move-object/from16 v28, v3

    move/from16 v14, v18

    :goto_1e
    move-object/from16 v7, v25

    move/from16 v13, v32

    :goto_1f
    const/4 v3, 0x2

    :goto_20
    move-object/from16 v23, v4

    :goto_21
    move-object/from16 v29, v11

    :goto_22
    move-object v4, v12

    goto :goto_18

    :catch_18
    move-exception v0

    move-object/from16 v28, v3

    move/from16 v14, v18

    move-object/from16 v15, v22

    goto :goto_1e

    :catch_19
    move-exception v0

    move-object/from16 v28, v3

    move/from16 v14, v18

    :goto_23
    move-object/from16 v15, v22

    move-object/from16 v12, v23

    goto :goto_1e

    :catch_1a
    move-exception v0

    move-object/from16 v28, v3

    move/from16 v14, v18

    :goto_24
    move-object/from16 v15, v22

    move-object/from16 v12, v23

    move-object/from16 v10, v24

    goto :goto_1e

    :catch_1b
    move-exception v0

    :goto_25
    move/from16 v14, v18

    move-object/from16 v15, v22

    move-object/from16 v12, v23

    move-object/from16 v10, v24

    move-object/from16 v7, v25

    move-object/from16 v9, v28

    move/from16 v13, v32

    move-object/from16 v28, v3

    goto :goto_1d

    :catch_1c
    move-exception v0

    goto :goto_25

    :catch_1d
    move-exception v0

    move-object/from16 v5, p0

    goto :goto_25

    :catch_1e
    move-exception v0

    move-object/from16 v5, p0

    move/from16 v14, v18

    move/from16 v2, v20

    :goto_26
    move-object/from16 v15, v22

    move-object/from16 v12, v23

    move-object/from16 v10, v24

    move-object/from16 v7, v25

    move-object/from16 v9, v28

    move/from16 v13, v32

    move-object/from16 v28, v3

    goto :goto_1f

    :catch_1f
    move-exception v0

    move-object/from16 v5, p0

    goto :goto_1b

    :catch_20
    move-exception v0

    move-object/from16 v5, p0

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    goto :goto_26

    :catch_21
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object/from16 v28, v3

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    goto :goto_24

    :catch_22
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object/from16 v28, v3

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    goto :goto_23

    :catch_23
    move-exception v0

    move-object v9, v2

    move-object/from16 v28, v3

    move-object v12, v5

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v15, v22

    :goto_27
    move-object/from16 v7, v25

    move/from16 v13, v32

    const/4 v3, 0x2

    move-object/from16 v5, p0

    goto/16 :goto_20

    :catch_24
    move-exception v0

    move-object v9, v2

    move-object/from16 v28, v3

    move-object v12, v5

    move-object v10, v14

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    goto :goto_27

    :catch_25
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object/from16 v28, v3

    move-object v12, v7

    move-object v10, v14

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    goto/16 :goto_1e

    :catch_26
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object/from16 v28, v3

    move-object v12, v7

    move-object v10, v14

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    goto/16 :goto_1e

    :catch_27
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object/from16 v28, v3

    :goto_28
    move-object v12, v7

    move-object v10, v14

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    move-object/from16 v7, v25

    move/from16 v13, v32

    const/4 v3, 0x2

    goto/16 :goto_21

    :catch_28
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    goto :goto_28

    :catch_29
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object v12, v7

    move-object v10, v14

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    move-object/from16 v7, v25

    move-object/from16 v11, v29

    move/from16 v13, v32

    const/4 v3, 0x2

    goto/16 :goto_22

    :catch_2a
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object v12, v7

    move-object v10, v14

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    move-object/from16 v7, v25

    move-object/from16 v11, v29

    const/4 v3, 0x2

    goto/16 :goto_17

    :catch_2b
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object/from16 v31, v12

    move-object v10, v14

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    move-object/from16 v11, v29

    const/4 v3, 0x2

    move-object v12, v7

    move-object/from16 v7, v25

    goto/16 :goto_17

    :catch_2c
    move-exception v0

    move-object/from16 v5, p0

    move-object v9, v2

    move-object/from16 v30, v8

    move-object/from16 v31, v12

    move-object v10, v14

    move/from16 v14, v18

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    move-object/from16 v11, v29

    const/4 v3, 0x2

    move-object v12, v7

    move-object/from16 v7, v25

    :goto_29
    move-object v4, v12

    move/from16 v32, v13

    move v3, v14

    move-object v11, v15

    move/from16 v13, v17

    goto/16 :goto_19

    :catch_2d
    move-exception v0

    move-object v9, v2

    :goto_2a
    move/from16 p1, v6

    move-object/from16 v30, v8

    :goto_2b
    move-object/from16 v31, v12

    move-object v10, v14

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    move-object/from16 v11, v29

    const/4 v3, 0x2

    move v14, v5

    move-object v12, v7

    move-object/from16 v7, v25

    move-object/from16 v5, p0

    goto :goto_29

    :catch_2e
    move-exception v0

    move-object v9, v2

    move-object/from16 v27, v3

    move/from16 v17, v4

    goto :goto_2a

    :catch_2f
    move-exception v0

    move-object v9, v2

    move-object/from16 v26, v3

    move/from16 v17, v4

    move/from16 p1, v6

    :goto_2c
    move-object/from16 v30, v8

    move-object/from16 v27, v11

    goto :goto_2b

    :catch_30
    move-exception v0

    move-object v9, v2

    move-object/from16 v26, v3

    move/from16 v17, v4

    move-object/from16 v30, v8

    move-object/from16 v27, v11

    move-object/from16 v31, v12

    move-object v10, v14

    move/from16 v2, v20

    move-object/from16 v1, v21

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    move-object/from16 v11, v29

    const/4 v3, 0x2

    move v14, v5

    move-object v12, v7

    move-object/from16 v7, v25

    move-object/from16 v5, p0

    goto/16 :goto_16

    :catch_31
    move-exception v0

    :goto_2d
    move-object v9, v2

    move-object/from16 v26, v3

    move/from16 v17, v4

    goto :goto_2c

    :catch_32
    move-exception v0

    move/from16 p1, v1

    goto :goto_2d

    :catch_33
    move-exception v0

    move-object v9, v2

    move-object/from16 v28, v3

    move-object/from16 v30, v8

    move-object/from16 v27, v11

    move-object/from16 v31, v12

    move-object v10, v14

    move/from16 v2, v20

    move-object/from16 v6, v22

    const/4 v3, 0x2

    move-object v11, v4

    move v14, v5

    move-object v12, v7

    move-object/from16 v4, v23

    move-object/from16 v7, v25

    move-object v5, v1

    move-object/from16 v1, v21

    move-object/from16 v29, v11

    move-object v4, v12

    move/from16 v32, v13

    move v3, v14

    move-object v11, v15

    move/from16 v13, p1

    move-object v12, v7

    move-object v14, v10

    move/from16 p1, v17

    goto/16 :goto_1a

    :catch_34
    move-exception v0

    move-object v5, v1

    goto/16 :goto_1b

    :catch_35
    move-exception v0

    move-object v9, v2

    move-object/from16 v28, v3

    move-object/from16 v26, v6

    move-object/from16 v30, v8

    move/from16 v18, v10

    move-object/from16 v27, v11

    move-object/from16 v31, v12

    move/from16 v24, v13

    move-object v10, v14

    move/from16 v2, v20

    move-object/from16 v6, v22

    const/4 v3, 0x2

    move-object v11, v4

    move-object v12, v7

    :goto_2e
    move-object/from16 v4, v23

    move-object v7, v5

    move-object v5, v1

    move-object/from16 v1, v21

    move/from16 v13, p1

    move-object/from16 v29, v11

    move-object v4, v12

    move-object v11, v15

    move/from16 p1, v17

    move/from16 v32, v18

    move/from16 v3, v24

    move-object/from16 v10, v27

    move-object v12, v7

    goto/16 :goto_12

    :catch_36
    move-exception v0

    move-object/from16 v28, v3

    move-object/from16 v26, v6

    move-object/from16 v30, v8

    move/from16 v17, v9

    move/from16 v18, v10

    move-object/from16 v27, v11

    move-object/from16 v31, v12

    move/from16 v24, v13

    move-object v10, v14

    move-object/from16 v6, v22

    const/4 v3, 0x2

    move-object v9, v2

    move-object v11, v4

    move-object v12, v7

    move/from16 v2, v20

    goto :goto_2e

    :catch_37
    move-exception v0

    move-object/from16 v28, v3

    move-object v11, v4

    goto :goto_2f

    :catch_38
    move-exception v0

    move-object/from16 v28, v3

    move-object v11, v4

    move-object/from16 v24, v6

    :goto_2f
    move-object/from16 v31, v12

    move/from16 v2, v20

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    const/4 v3, 0x2

    move-object v12, v5

    move-object v5, v1

    goto :goto_32

    :goto_30
    move-object/from16 v23, v4

    :goto_31
    move v3, v9

    move/from16 v32, v10

    move-object/from16 v29, v11

    move-object/from16 v10, v18

    move-object/from16 v4, v24

    move-object v11, v7

    move-object v9, v8

    move-object/from16 v7, v17

    move-object/from16 v8, p1

    move/from16 p1, v15

    goto :goto_33

    :catch_39
    move-exception v0

    move-object/from16 v28, v3

    move-object v11, v4

    move-object/from16 v24, v6

    move-object/from16 v31, v12

    move/from16 v2, v20

    move-object/from16 v6, v22

    move-object/from16 v4, v23

    const/4 v3, 0x2

    move-object v12, v5

    move-object v5, v1

    move-object/from16 v1, v21

    goto :goto_31

    :catch_3a
    move-exception v0

    move-object/from16 v28, v3

    move-object v11, v4

    move-object/from16 v24, v6

    goto :goto_2f

    :catch_3b
    move-exception v0

    move-object/from16 v28, v3

    move-object v11, v4

    move-object/from16 v24, v6

    move-object/from16 v31, v12

    move-object/from16 v6, v22

    const/4 v3, 0x2

    move-object v4, v2

    move-object v12, v5

    move/from16 v2, v20

    move-object v5, v1

    :goto_32
    move-object/from16 v1, v21

    goto :goto_30

    :catch_3c
    move-exception v0

    move-object/from16 v28, v3

    move-object/from16 v24, v6

    move-object v6, v11

    move-object/from16 v31, v12

    const/4 v3, 0x2

    move-object v11, v4

    move-object v12, v5

    move-object v5, v1

    move-object v4, v2

    move/from16 v2, v20

    goto :goto_32

    :goto_33
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v15

    move-object/from16 v25, v12

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v5, "ERROR: "

    invoke-direct {v12, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v6, v5, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/16 v16, 0x1

    add-int/lit8 v0, v32, 0x1

    add-int/lit8 v5, p1, 0x1

    if-eqz v31, :cond_12

    iget v12, v9, LWE1;->a:I

    add-int/lit8 v12, v12, 0x1

    iput v12, v9, LWE1;->a:I

    :cond_12
    sget-object v12, Le81;->a:LT41;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v12, v19

    invoke-static {v8, v0, v3, v4, v12}, LT41;->o(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;)LSn1;

    move-result-object v15

    move-object/from16 v22, v6

    invoke-static {v7, v5, v13, v11, v12}, LT41;->o(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;)LSn1;

    move-result-object v6

    move-object/from16 v17, v7

    if-eqz v31, :cond_13

    iget v7, v9, LWE1;->a:I

    move-object/from16 v18, v8

    iget v8, v14, LWE1;->a:I

    move/from16 v19, v13

    move-object/from16 v13, v31

    invoke-static {v10, v7, v8, v13, v12}, LT41;->o(Ljava/util/List;IILjava/lang/String;Ljava/lang/String;)LSn1;

    move-result-object v7

    goto :goto_34

    :cond_13
    move-object/from16 v18, v8

    move/from16 v19, v13

    move-object/from16 v13, v31

    const/4 v7, 0x0

    :goto_34
    new-instance v8, LTn1;

    invoke-direct {v8, v15, v6, v7}, LTn1;-><init>(LSn1;LSn1;LSn1;)V

    invoke-virtual {v1, v8}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    int-to-long v6, v2

    move-object/from16 v8, v18

    check-cast v8, Ljava/util/List;

    move-object/from16 v15, p0

    iput-object v8, v15, La81;->f:Ljava/util/List;

    move-object/from16 v8, v17

    check-cast v8, Ljava/util/List;

    iput-object v8, v15, La81;->g:Ljava/util/List;

    move-object v8, v10

    check-cast v8, Ljava/util/List;

    iput-object v8, v15, La81;->h:Ljava/util/List;

    iput-object v9, v15, La81;->i:LWE1;

    iput-object v14, v15, La81;->j:LWE1;

    iput-object v4, v15, La81;->k:Ljava/lang/String;

    iput-object v11, v15, La81;->l:Ljava/lang/String;

    iput v0, v15, La81;->m:I

    iput v3, v15, La81;->n:I

    iput v5, v15, La81;->o:I

    move/from16 v8, v19

    iput v8, v15, La81;->p:I

    move-object/from16 v21, v1

    const/4 v1, 0x3

    iput v1, v15, La81;->q:I

    invoke-static {v6, v7, v15}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v7, v25

    if-ne v6, v7, :cond_14

    :goto_35
    return-object v7

    :cond_14
    move-object v6, v10

    move v10, v0

    move-object/from16 v0, v18

    move-object/from16 v18, v6

    move-object v6, v9

    move v9, v3

    move-object/from16 v3, v17

    move/from16 v17, v8

    move-object v8, v6

    move-object v6, v4

    :goto_36
    move-object/from16 p1, v0

    move/from16 v20, v2

    move-object/from16 v19, v12

    move-object v12, v13

    move-object v1, v15

    move/from16 v13, v17

    move-object/from16 v2, v23

    move-object/from16 v4, v29

    move-object/from16 v17, v3

    move v15, v5

    move-object v5, v7

    move-object v7, v11

    move-object/from16 v11, v22

    move-object/from16 v3, v28

    goto/16 :goto_0

    :goto_37
    throw v0

    :cond_15
    move-object v15, v1

    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
