.class public final LjR;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:LnE;

.field public b:Z

.field public c:Z

.field public d:LnE;

.field public e:Ljava/util/ArrayList;

.field public f:LZD;

.field public g:LXm;

.field public h:Ljava/util/ArrayList;


# virtual methods
.method public final a(LkR;ILjava/util/ArrayList;LoK1;)V
    .locals 6

    iget-object p1, p1, LkR;->d:LWs2;

    iget-object v0, p1, LWs2;->c:LoK1;

    iget-object v1, p1, LWs2;->i:LkR;

    iget-object v2, p1, LWs2;->h:LkR;

    if-nez v0, :cond_a

    iget-object v0, p0, LjR;->a:LnE;

    iget-object v3, v0, LmE;->d:Ldl0;

    if-eq p1, v3, :cond_a

    iget-object v0, v0, LmE;->e:LKm2;

    if-ne p1, v0, :cond_0

    goto/16 :goto_6

    :cond_0
    if-nez p4, :cond_1

    new-instance p4, LoK1;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p4, LoK1;->a:LWs2;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p4, LoK1;->b:Ljava/util/ArrayList;

    iput-object p1, p4, LoK1;->a:LWs2;

    invoke-virtual {p3, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    iput-object p4, p1, LWs2;->c:LoK1;

    iget-object v0, p4, LoK1;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, v2, LkR;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_2
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LgR;

    instance-of v4, v3, LkR;

    if-eqz v4, :cond_2

    check-cast v3, LkR;

    invoke-virtual {p0, v3, p2, p3, p4}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_0

    :cond_3
    iget-object v0, v1, LkR;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LgR;

    instance-of v4, v3, LkR;

    if-eqz v4, :cond_4

    check-cast v3, LkR;

    invoke-virtual {p0, v3, p2, p3, p4}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_1

    :cond_5
    const/4 v0, 0x1

    if-ne p2, v0, :cond_7

    instance-of v3, p1, LKm2;

    if-eqz v3, :cond_7

    move-object v3, p1

    check-cast v3, LKm2;

    iget-object v3, v3, LKm2;->k:LkR;

    iget-object v3, v3, LkR;->k:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_6
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LgR;

    instance-of v5, v4, LkR;

    if-eqz v5, :cond_6

    check-cast v4, LkR;

    invoke-virtual {p0, v4, p2, p3, p4}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_2

    :cond_7
    iget-object v2, v2, LkR;->l:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LkR;

    invoke-virtual {p0, v3, p2, p3, p4}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_3

    :cond_8
    iget-object v1, v1, LkR;->l:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LkR;

    invoke-virtual {p0, v2, p2, p3, p4}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_4

    :cond_9
    if-ne p2, v0, :cond_a

    instance-of v0, p1, LKm2;

    if-eqz v0, :cond_a

    check-cast p1, LKm2;

    iget-object p1, p1, LKm2;->k:LkR;

    iget-object p1, p1, LkR;->l:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LkR;

    invoke-virtual {p0, v0, p2, p3, p4}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_5

    :cond_a
    :goto_6
    return-void
.end method

.method public final b(LnE;)V
    .locals 24

    move-object/from16 v0, p1

    iget-object v1, v0, LnE;->q0:Ljava/util/ArrayList;

    iget-object v2, v0, LmE;->p0:[I

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v9, v3

    check-cast v9, LmE;

    iget-object v3, v9, LmE;->p0:[I

    iget-object v4, v9, LmE;->Q:[LRD;

    iget-object v5, v9, LmE;->L:LRD;

    iget-object v6, v9, LmE;->J:LRD;

    iget-object v7, v9, LmE;->K:LRD;

    iget-object v8, v9, LmE;->I:LRD;

    const/4 v10, 0x0

    aget v11, v3, v10

    const/4 v12, 0x1

    aget v3, v3, v12

    iget v13, v9, LmE;->g0:I

    const/16 v14, 0x8

    if-ne v13, v14, :cond_1

    iput-boolean v12, v9, LmE;->a:Z

    goto :goto_0

    :cond_1
    iget v13, v9, LmE;->w:F

    const/high16 v14, 0x3f800000    # 1.0f

    cmpg-float v15, v13, v14

    move/from16 v16, v10

    const/4 v10, 0x3

    move/from16 v17, v14

    const/4 v14, 0x2

    if-gez v15, :cond_2

    if-ne v11, v10, :cond_2

    iput v14, v9, LmE;->r:I

    :cond_2
    iget v15, v9, LmE;->z:F

    cmpg-float v18, v15, v17

    if-gez v18, :cond_3

    if-ne v3, v10, :cond_3

    iput v14, v9, LmE;->s:I

    :cond_3
    iget v14, v9, LmE;->W:F

    const/16 v19, 0x0

    cmpl-float v14, v14, v19

    const/4 v12, 0x1

    if-lez v14, :cond_9

    const/4 v14, 0x2

    if-ne v11, v10, :cond_5

    if-eq v3, v14, :cond_4

    if-ne v3, v12, :cond_5

    :cond_4
    iput v10, v9, LmE;->r:I

    goto :goto_1

    :cond_5
    if-ne v3, v10, :cond_7

    if-eq v11, v14, :cond_6

    if-ne v11, v12, :cond_7

    :cond_6
    iput v10, v9, LmE;->s:I

    goto :goto_1

    :cond_7
    if-ne v11, v10, :cond_9

    if-ne v3, v10, :cond_9

    iget v14, v9, LmE;->r:I

    if-nez v14, :cond_8

    iput v10, v9, LmE;->r:I

    :cond_8
    iget v14, v9, LmE;->s:I

    if-nez v14, :cond_9

    iput v10, v9, LmE;->s:I

    :cond_9
    :goto_1
    if-ne v11, v10, :cond_b

    iget v14, v9, LmE;->r:I

    const/4 v12, 0x1

    if-ne v14, v12, :cond_b

    iget-object v12, v8, LRD;->f:LRD;

    if-eqz v12, :cond_a

    iget-object v12, v7, LRD;->f:LRD;

    if-nez v12, :cond_b

    :cond_a
    const/4 v11, 0x2

    :cond_b
    if-ne v3, v10, :cond_d

    iget v12, v9, LmE;->s:I

    const/4 v14, 0x1

    if-ne v12, v14, :cond_d

    iget-object v12, v6, LRD;->f:LRD;

    if-eqz v12, :cond_c

    iget-object v12, v5, LRD;->f:LRD;

    if-nez v12, :cond_d

    :cond_c
    const/4 v3, 0x2

    :cond_d
    iget-object v12, v9, LmE;->d:Ldl0;

    iput v11, v12, LWs2;->d:I

    iget v14, v9, LmE;->r:I

    iput v14, v12, LWs2;->a:I

    iget-object v12, v9, LmE;->e:LKm2;

    iput v3, v12, LWs2;->d:I

    iget v10, v9, LmE;->s:I

    iput v10, v12, LWs2;->a:I

    const/4 v12, 0x4

    if-eq v11, v12, :cond_e

    const/4 v12, 0x1

    if-eq v11, v12, :cond_e

    const/4 v12, 0x2

    if-ne v11, v12, :cond_10

    :cond_e
    const/4 v12, 0x4

    if-eq v3, v12, :cond_f

    const/4 v12, 0x1

    if-eq v3, v12, :cond_2a

    const/4 v12, 0x2

    if-ne v3, v12, :cond_10

    :cond_f
    move v4, v3

    move v12, v11

    const/16 v21, 0x1

    goto/16 :goto_e

    :cond_10
    const/high16 v20, 0x3f000000    # 0.5f

    const/4 v5, 0x3

    if-ne v11, v5, :cond_1b

    if-eq v3, v12, :cond_12

    const/4 v7, 0x1

    if-ne v3, v7, :cond_11

    goto :goto_2

    :cond_11
    move/from16 v23, v7

    move v7, v3

    move v3, v5

    move/from16 v5, v23

    goto/16 :goto_5

    :cond_12
    :goto_2
    if-ne v14, v5, :cond_14

    if-ne v3, v12, :cond_13

    const/4 v6, 0x0

    const/4 v8, 0x0

    move v7, v12

    move-object/from16 v4, p0

    move v5, v12

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    :cond_13
    invoke-virtual {v9}, LmE;->k()I

    move-result v8

    int-to-float v3, v8

    iget v4, v9, LmE;->W:F

    mul-float/2addr v3, v4

    add-float v3, v3, v20

    float-to-int v6, v3

    const/16 v21, 0x1

    move/from16 v7, v21

    move-object/from16 v4, p0

    move/from16 v5, v21

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    const/4 v12, 0x1

    iput-boolean v12, v9, LmE;->a:Z

    goto/16 :goto_0

    :cond_14
    move v5, v12

    const/4 v7, 0x1

    const/4 v12, 0x1

    if-ne v14, v12, :cond_15

    const/4 v6, 0x0

    const/4 v8, 0x0

    move-object/from16 v4, p0

    move v7, v3

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    iput v4, v3, LOT;->m:I

    goto/16 :goto_0

    :cond_15
    move v12, v5

    const/4 v5, 0x2

    if-ne v14, v5, :cond_19

    aget v5, v2, v16

    if-eq v5, v7, :cond_18

    const/4 v6, 0x4

    if-ne v5, v6, :cond_16

    goto :goto_4

    :cond_16
    move v5, v7

    move v7, v3

    :cond_17
    :goto_3
    const/4 v3, 0x3

    goto :goto_5

    :cond_18
    :goto_4
    invoke-virtual {v0}, LmE;->q()I

    move-result v4

    int-to-float v4, v4

    mul-float/2addr v13, v4

    add-float v13, v13, v20

    float-to-int v6, v13

    invoke-virtual {v9}, LmE;->k()I

    move-result v8

    move-object/from16 v4, p0

    move v5, v7

    move v7, v3

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    const/4 v3, 0x1

    iput-boolean v3, v9, LmE;->a:Z

    goto/16 :goto_0

    :cond_19
    move v5, v7

    move v7, v3

    const/4 v3, 0x1

    aget-object v6, v4, v16

    iget-object v6, v6, LRD;->f:LRD;

    if-eqz v6, :cond_1a

    aget-object v6, v4, v3

    iget-object v3, v6, LRD;->f:LRD;

    if-nez v3, :cond_17

    :cond_1a
    const/4 v6, 0x0

    const/4 v8, 0x0

    move-object/from16 v4, p0

    move v5, v12

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    const/4 v12, 0x1

    iput-boolean v12, v9, LmE;->a:Z

    goto/16 :goto_0

    :cond_1b
    move v7, v3

    const/4 v5, 0x1

    goto :goto_3

    :goto_5
    if-ne v7, v3, :cond_27

    if-eq v11, v12, :cond_1d

    if-ne v11, v5, :cond_1c

    goto :goto_6

    :cond_1c
    move v6, v3

    move v4, v7

    move v7, v12

    const/4 v3, 0x1

    move v12, v11

    goto/16 :goto_c

    :cond_1d
    :goto_6
    if-ne v10, v3, :cond_20

    if-ne v11, v12, :cond_1e

    const/4 v6, 0x0

    const/4 v8, 0x0

    move v7, v12

    move-object/from16 v4, p0

    move/from16 v21, v5

    move v5, v12

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    goto :goto_7

    :cond_1e
    move/from16 v21, v5

    :goto_7
    invoke-virtual {v9}, LmE;->q()I

    move-result v6

    iget v3, v9, LmE;->W:F

    iget v4, v9, LmE;->X:I

    const/4 v5, -0x1

    if-ne v4, v5, :cond_1f

    div-float v3, v17, v3

    :cond_1f
    int-to-float v4, v6

    mul-float/2addr v4, v3

    add-float v4, v4, v20

    float-to-int v8, v4

    move/from16 v7, v21

    move-object/from16 v4, p0

    move/from16 v5, v21

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    const/4 v12, 0x1

    iput-boolean v12, v9, LmE;->a:Z

    goto/16 :goto_0

    :cond_20
    move v3, v7

    move v7, v5

    move v5, v12

    const/4 v12, 0x1

    if-ne v10, v12, :cond_21

    const/4 v6, 0x0

    const/4 v8, 0x0

    move-object/from16 v4, p0

    move v7, v5

    move v5, v11

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    iput v4, v3, LOT;->m:I

    goto/16 :goto_0

    :cond_21
    move v8, v5

    move v5, v11

    const/4 v6, 0x2

    if-ne v10, v6, :cond_24

    aget v4, v2, v12

    if-eq v4, v7, :cond_23

    const/4 v6, 0x4

    if-ne v4, v6, :cond_22

    goto :goto_a

    :cond_22
    move v4, v3

    move v12, v5

    move v5, v7

    :goto_8
    move v7, v8

    const/4 v3, 0x1

    :goto_9
    const/4 v6, 0x3

    goto/16 :goto_c

    :cond_23
    :goto_a
    invoke-virtual {v9}, LmE;->q()I

    move-result v6

    invoke-virtual {v0}, LmE;->k()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v15, v3

    add-float v15, v15, v20

    float-to-int v8, v15

    move-object/from16 v4, p0

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    const/4 v12, 0x1

    iput-boolean v12, v9, LmE;->a:Z

    goto/16 :goto_0

    :cond_24
    move v12, v5

    move/from16 v18, v6

    move v5, v7

    aget-object v6, v4, v18

    iget-object v6, v6, LRD;->f:LRD;

    if-eqz v6, :cond_26

    const/16 v22, 0x3

    aget-object v4, v4, v22

    iget-object v4, v4, LRD;->f:LRD;

    if-nez v4, :cond_25

    goto :goto_b

    :cond_25
    move v4, v3

    goto :goto_8

    :cond_26
    :goto_b
    const/4 v6, 0x0

    move v5, v8

    const/4 v8, 0x0

    move-object/from16 v4, p0

    move v7, v3

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    const/4 v3, 0x1

    iput-boolean v3, v9, LmE;->a:Z

    goto/16 :goto_0

    :cond_27
    move v4, v7

    move v7, v12

    const/4 v3, 0x1

    move v12, v11

    goto :goto_9

    :goto_c
    if-ne v12, v6, :cond_0

    if-ne v4, v6, :cond_0

    if-eq v14, v3, :cond_29

    if-ne v10, v3, :cond_28

    goto :goto_d

    :cond_28
    const/4 v6, 0x2

    if-ne v10, v6, :cond_0

    if-ne v14, v6, :cond_0

    aget v4, v2, v16

    if-ne v4, v5, :cond_0

    aget v4, v2, v3

    if-ne v4, v5, :cond_0

    invoke-virtual {v0}, LmE;->q()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v13, v3

    add-float v13, v13, v20

    float-to-int v6, v13

    invoke-virtual {v0}, LmE;->k()I

    move-result v3

    int-to-float v3, v3

    mul-float/2addr v15, v3

    add-float v15, v15, v20

    float-to-int v8, v15

    move v7, v5

    move-object/from16 v4, p0

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    const/4 v12, 0x1

    iput-boolean v12, v9, LmE;->a:Z

    goto/16 :goto_0

    :cond_29
    :goto_d
    const/4 v6, 0x0

    const/4 v8, 0x0

    move v5, v7

    move-object/from16 v4, p0

    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    iput v4, v3, LOT;->m:I

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    iput v4, v3, LOT;->m:I

    goto/16 :goto_0

    :cond_2a
    move v4, v3

    move/from16 v21, v12

    move v12, v11

    :goto_e
    invoke-virtual {v9}, LmE;->q()I

    move-result v3

    const/4 v10, 0x4

    if-ne v12, v10, :cond_2b

    invoke-virtual {v0}, LmE;->q()I

    move-result v3

    iget v8, v8, LRD;->g:I

    sub-int/2addr v3, v8

    iget v7, v7, LRD;->g:I

    sub-int/2addr v3, v7

    move/from16 v12, v21

    :cond_2b
    invoke-virtual {v9}, LmE;->k()I

    move-result v7

    if-ne v4, v10, :cond_2c

    invoke-virtual {v0}, LmE;->k()I

    move-result v4

    iget v6, v6, LRD;->g:I

    sub-int/2addr v4, v6

    iget v5, v5, LRD;->g:I

    sub-int v7, v4, v5

    move v8, v7

    move/from16 v7, v21

    move-object/from16 v4, p0

    move v6, v3

    move v5, v12

    goto :goto_f

    :cond_2c
    move v8, v7

    move v7, v4

    move v6, v3

    move v5, v12

    move-object/from16 v4, p0

    :goto_f
    invoke-virtual/range {v4 .. v9}, LjR;->f(IIIILmE;)V

    iget-object v3, v9, LmE;->d:Ldl0;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->q()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    iget-object v3, v9, LmE;->e:LKm2;

    iget-object v3, v3, LWs2;->e:LOT;

    invoke-virtual {v9}, LmE;->k()I

    move-result v4

    invoke-virtual {v3, v4}, LOT;->d(I)V

    const/4 v12, 0x1

    iput-boolean v12, v9, LmE;->a:Z

    goto/16 :goto_0

    :cond_2d
    return-void
.end method

.method public final c()V
    .locals 10

    iget-object v0, p0, LjR;->a:LnE;

    iget-object v1, p0, LjR;->h:Ljava/util/ArrayList;

    iget-object v2, p0, LjR;->e:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iget-object v3, p0, LjR;->d:LnE;

    iget-object v4, v3, LmE;->d:Ldl0;

    invoke-virtual {v4}, Ldl0;->f()V

    iget-object v4, v3, LmE;->e:LKm2;

    invoke-virtual {v4}, LKm2;->f()V

    iget-object v4, v3, LmE;->d:Ldl0;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v3, LmE;->e:LKm2;

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v3, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    const/4 v5, 0x0

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v6, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LmE;

    instance-of v9, v6, LWi0;

    if-eqz v9, :cond_1

    new-instance v7, LXi0;

    invoke-direct {v7, v6}, LWs2;-><init>(LmE;)V

    iget-object v8, v6, LmE;->d:Ldl0;

    invoke-virtual {v8}, Ldl0;->f()V

    iget-object v8, v6, LmE;->e:LKm2;

    invoke-virtual {v8}, LKm2;->f()V

    check-cast v6, LWi0;

    iget v6, v6, LWi0;->u0:I

    iput v6, v7, LWs2;->f:I

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v6}, LmE;->x()Z

    move-result v9

    if-eqz v9, :cond_4

    iget-object v9, v6, LmE;->b:Lgv;

    if-nez v9, :cond_2

    new-instance v9, Lgv;

    invoke-direct {v9, v6, v8}, Lgv;-><init>(LmE;I)V

    iput-object v9, v6, LmE;->b:Lgv;

    :cond_2
    if-nez v5, :cond_3

    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    :cond_3
    iget-object v8, v6, LmE;->b:Lgv;

    invoke-virtual {v5, v8}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    iget-object v8, v6, LmE;->d:Ldl0;

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_1
    invoke-virtual {v6}, LmE;->y()Z

    move-result v8

    if-eqz v8, :cond_7

    iget-object v8, v6, LmE;->c:Lgv;

    if-nez v8, :cond_5

    new-instance v8, Lgv;

    invoke-direct {v8, v6, v7}, Lgv;-><init>(LmE;I)V

    iput-object v8, v6, LmE;->c:Lgv;

    :cond_5
    if-nez v5, :cond_6

    new-instance v5, Ljava/util/HashSet;

    invoke-direct {v5}, Ljava/util/HashSet;-><init>()V

    :cond_6
    iget-object v7, v6, LmE;->c:Lgv;

    invoke-virtual {v5, v7}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_7
    iget-object v7, v6, LmE;->e:LKm2;

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_2
    instance-of v7, v6, LWj0;

    if-eqz v7, :cond_0

    new-instance v7, LVj0;

    invoke-direct {v7, v6}, LWs2;-><init>(LmE;)V

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_8
    if-eqz v5, :cond_9

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_9
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LWs2;

    invoke-virtual {v5}, LWs2;->f()V

    goto :goto_3

    :cond_a
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LWs2;

    iget-object v5, v4, LWs2;->b:LmE;

    if-ne v5, v3, :cond_b

    goto :goto_4

    :cond_b
    invoke-virtual {v4}, LWs2;->d()V

    goto :goto_4

    :cond_c
    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    iget-object v2, v0, LmE;->d:Ldl0;

    invoke-virtual {p0, v2, v8, v1}, LjR;->e(LWs2;ILjava/util/ArrayList;)V

    iget-object v0, v0, LmE;->e:LKm2;

    invoke-virtual {p0, v0, v7, v1}, LjR;->e(LWs2;ILjava/util/ArrayList;)V

    iput-boolean v8, p0, LjR;->b:Z

    return-void
.end method

.method public final d(LnE;I)I
    .locals 19

    move-object/from16 v0, p1

    move-object/from16 v1, p0

    move/from16 v2, p2

    iget-object v3, v1, LjR;->h:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->size()I

    move-result v4

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    move-wide v8, v5

    :goto_0
    if-ge v7, v4, :cond_d

    invoke-virtual {v3, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LoK1;

    iget-object v10, v10, LoK1;->a:LWs2;

    instance-of v11, v10, Lgv;

    if-eqz v11, :cond_0

    move-object v11, v10

    check-cast v11, Lgv;

    iget v11, v11, LWs2;->f:I

    if-eq v11, v2, :cond_2

    :goto_1
    move-object/from16 v17, v3

    move/from16 v18, v4

    move-wide v0, v5

    goto/16 :goto_8

    :cond_0
    if-nez v2, :cond_1

    instance-of v11, v10, Ldl0;

    if-nez v11, :cond_2

    goto :goto_1

    :cond_1
    instance-of v11, v10, LKm2;

    if-nez v11, :cond_2

    goto :goto_1

    :cond_2
    if-nez v2, :cond_3

    iget-object v11, v0, LmE;->d:Ldl0;

    :goto_2
    iget-object v11, v11, LWs2;->h:LkR;

    goto :goto_3

    :cond_3
    iget-object v11, v0, LmE;->e:LKm2;

    goto :goto_2

    :goto_3
    if-nez v2, :cond_4

    iget-object v12, v0, LmE;->d:Ldl0;

    :goto_4
    iget-object v12, v12, LWs2;->i:LkR;

    goto :goto_5

    :cond_4
    iget-object v12, v0, LmE;->e:LKm2;

    goto :goto_4

    :goto_5
    iget-object v13, v10, LWs2;->h:LkR;

    iget-object v14, v10, LWs2;->i:LkR;

    iget-object v15, v13, LkR;->l:Ljava/util/ArrayList;

    invoke-virtual {v15, v11}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v11

    iget-object v15, v14, LkR;->l:Ljava/util/ArrayList;

    invoke-virtual {v15, v12}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    move-result v12

    invoke-virtual {v10}, LWs2;->j()J

    move-result-wide v15

    if-eqz v11, :cond_a

    if-eqz v12, :cond_a

    invoke-static {v13, v5, v6}, LoK1;->b(LkR;J)J

    move-result-wide v11

    invoke-static {v14, v5, v6}, LoK1;->a(LkR;J)J

    move-result-wide v0

    sub-long/2addr v11, v15

    iget v5, v14, LkR;->f:I

    neg-int v6, v5

    move-object/from16 v17, v3

    move/from16 v18, v4

    int-to-long v3, v6

    cmp-long v3, v11, v3

    if-ltz v3, :cond_5

    int-to-long v3, v5

    add-long/2addr v11, v3

    :cond_5
    neg-long v0, v0

    sub-long/2addr v0, v15

    iget v3, v13, LkR;->f:I

    int-to-long v3, v3

    sub-long/2addr v0, v3

    cmp-long v5, v0, v3

    if-ltz v5, :cond_6

    sub-long/2addr v0, v3

    :cond_6
    iget-object v3, v10, LWs2;->b:LmE;

    if-nez v2, :cond_7

    iget v3, v3, LmE;->d0:F

    goto :goto_6

    :cond_7
    const/4 v4, 0x1

    if-ne v2, v4, :cond_8

    iget v3, v3, LmE;->e0:F

    goto :goto_6

    :cond_8
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/high16 v3, -0x40800000    # -1.0f

    :goto_6
    const/4 v4, 0x0

    cmpl-float v4, v3, v4

    const/high16 v5, 0x3f800000    # 1.0f

    if-lez v4, :cond_9

    long-to-float v0, v0

    div-float/2addr v0, v3

    long-to-float v1, v11

    sub-float v4, v5, v3

    div-float/2addr v1, v4

    add-float/2addr v1, v0

    float-to-long v0, v1

    goto :goto_7

    :cond_9
    const-wide/16 v0, 0x0

    :goto_7
    long-to-float v0, v0

    mul-float v1, v0, v3

    const/high16 v4, 0x3f000000    # 0.5f

    add-float/2addr v1, v4

    float-to-long v10, v1

    invoke-static {v5, v3, v0, v4}, LLz;->c(FFFF)F

    move-result v0

    float-to-long v0, v0

    add-long/2addr v10, v15

    add-long/2addr v10, v0

    iget v0, v13, LkR;->f:I

    int-to-long v0, v0

    add-long/2addr v0, v10

    iget v3, v14, LkR;->f:I

    int-to-long v3, v3

    sub-long/2addr v0, v3

    goto :goto_8

    :cond_a
    move-object/from16 v17, v3

    move/from16 v18, v4

    if-eqz v11, :cond_b

    iget v0, v13, LkR;->f:I

    int-to-long v0, v0

    invoke-static {v13, v0, v1}, LoK1;->b(LkR;J)J

    move-result-wide v0

    iget v3, v13, LkR;->f:I

    int-to-long v3, v3

    add-long/2addr v3, v15

    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    goto :goto_8

    :cond_b
    if-eqz v12, :cond_c

    iget v0, v14, LkR;->f:I

    int-to-long v0, v0

    invoke-static {v14, v0, v1}, LoK1;->a(LkR;J)J

    move-result-wide v0

    iget v3, v14, LkR;->f:I

    neg-int v3, v3

    int-to-long v3, v3

    add-long/2addr v3, v15

    neg-long v0, v0

    invoke-static {v0, v1, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    goto :goto_8

    :cond_c
    iget v0, v13, LkR;->f:I

    int-to-long v0, v0

    invoke-virtual {v10}, LWs2;->j()J

    move-result-wide v3

    add-long/2addr v3, v0

    iget v0, v14, LkR;->f:I

    int-to-long v0, v0

    sub-long v0, v3, v0

    :goto_8
    invoke-static {v8, v9, v0, v1}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v8

    add-int/lit8 v7, v7, 0x1

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v3, v17

    move/from16 v4, v18

    const-wide/16 v5, 0x0

    goto/16 :goto_0

    :cond_d
    long-to-int v0, v8

    return v0
.end method

.method public final e(LWs2;ILjava/util/ArrayList;)V
    .locals 5

    iget-object v0, p1, LWs2;->h:LkR;

    iget-object v1, p1, LWs2;->i:LkR;

    iget-object v0, v0, LkR;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LgR;

    instance-of v4, v2, LkR;

    if-eqz v4, :cond_1

    check-cast v2, LkR;

    invoke-virtual {p0, v2, p2, p3, v3}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_0

    :cond_1
    instance-of v4, v2, LWs2;

    if-eqz v4, :cond_0

    check-cast v2, LWs2;

    iget-object v2, v2, LWs2;->h:LkR;

    invoke-virtual {p0, v2, p2, p3, v3}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_0

    :cond_2
    iget-object v0, v1, LkR;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LgR;

    instance-of v2, v1, LkR;

    if-eqz v2, :cond_4

    check-cast v1, LkR;

    invoke-virtual {p0, v1, p2, p3, v3}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_1

    :cond_4
    instance-of v2, v1, LWs2;

    if-eqz v2, :cond_3

    check-cast v1, LWs2;

    iget-object v1, v1, LWs2;->i:LkR;

    invoke-virtual {p0, v1, p2, p3, v3}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_1

    :cond_5
    const/4 v0, 0x1

    if-ne p2, v0, :cond_7

    check-cast p1, LKm2;

    iget-object p1, p1, LKm2;->k:LkR;

    iget-object p1, p1, LkR;->k:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_6
    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LgR;

    instance-of v1, v0, LkR;

    if-eqz v1, :cond_6

    check-cast v0, LkR;

    invoke-virtual {p0, v0, p2, p3, v3}, LjR;->a(LkR;ILjava/util/ArrayList;LoK1;)V

    goto :goto_2

    :cond_7
    return-void
.end method

.method public final f(IIIILmE;)V
    .locals 1

    iget-object v0, p0, LjR;->g:LXm;

    iput p1, v0, LXm;->a:I

    iput p3, v0, LXm;->b:I

    iput p2, v0, LXm;->c:I

    iput p4, v0, LXm;->d:I

    iget-object p1, p0, LjR;->f:LZD;

    invoke-virtual {p1, p5, v0}, LZD;->b(LmE;LXm;)V

    iget p1, v0, LXm;->e:I

    invoke-virtual {p5, p1}, LmE;->O(I)V

    iget p1, v0, LXm;->f:I

    invoke-virtual {p5, p1}, LmE;->L(I)V

    iget-boolean p1, v0, LXm;->h:Z

    iput-boolean p1, p5, LmE;->E:Z

    iget p1, v0, LXm;->g:I

    invoke-virtual {p5, p1}, LmE;->I(I)V

    return-void
.end method

.method public final g()V
    .locals 14

    iget-object v0, p0, LjR;->a:LnE;

    iget-object v0, v0, LnE;->q0:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v7, v1

    check-cast v7, LmE;

    iget-boolean v1, v7, LmE;->a:Z

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v1, v7, LmE;->p0:[I

    const/4 v2, 0x0

    aget v8, v1, v2

    const/4 v9, 0x1

    aget v1, v1, v9

    iget v3, v7, LmE;->r:I

    iget v4, v7, LmE;->s:I

    const/4 v10, 0x3

    const/4 v5, 0x2

    if-eq v8, v5, :cond_3

    if-ne v8, v10, :cond_2

    if-ne v3, v9, :cond_2

    goto :goto_1

    :cond_2
    move v3, v2

    goto :goto_2

    :cond_3
    :goto_1
    move v3, v9

    :goto_2
    if-eq v1, v5, :cond_4

    if-ne v1, v10, :cond_5

    if-ne v4, v9, :cond_5

    :cond_4
    move v2, v9

    :cond_5
    iget-object v4, v7, LmE;->d:Ldl0;

    iget-object v4, v4, LWs2;->e:LOT;

    iget-boolean v6, v4, LkR;->j:Z

    iget-object v11, v7, LmE;->e:LKm2;

    iget-object v11, v11, LWs2;->e:LOT;

    iget-boolean v12, v11, LkR;->j:Z

    move v13, v3

    const/4 v3, 0x1

    if-eqz v6, :cond_6

    if-eqz v12, :cond_6

    iget v4, v4, LkR;->g:I

    iget v6, v11, LkR;->g:I

    move v5, v3

    move-object v2, p0

    invoke-virtual/range {v2 .. v7}, LjR;->f(IIIILmE;)V

    iput-boolean v9, v7, LmE;->a:Z

    goto :goto_3

    :cond_6
    if-eqz v6, :cond_8

    if-eqz v2, :cond_8

    iget v4, v4, LkR;->g:I

    iget v6, v11, LkR;->g:I

    move-object v2, p0

    invoke-virtual/range {v2 .. v7}, LjR;->f(IIIILmE;)V

    if-ne v1, v10, :cond_7

    iget-object v1, v7, LmE;->e:LKm2;

    iget-object v1, v1, LWs2;->e:LOT;

    invoke-virtual {v7}, LmE;->k()I

    move-result v2

    iput v2, v1, LOT;->m:I

    goto :goto_3

    :cond_7
    iget-object v1, v7, LmE;->e:LKm2;

    iget-object v1, v1, LWs2;->e:LOT;

    invoke-virtual {v7}, LmE;->k()I

    move-result v2

    invoke-virtual {v1, v2}, LOT;->d(I)V

    iput-boolean v9, v7, LmE;->a:Z

    goto :goto_3

    :cond_8
    if-eqz v12, :cond_a

    if-eqz v13, :cond_a

    iget v4, v4, LkR;->g:I

    iget v6, v11, LkR;->g:I

    move v2, v5

    move v5, v3

    move v3, v2

    move-object v2, p0

    invoke-virtual/range {v2 .. v7}, LjR;->f(IIIILmE;)V

    if-ne v8, v10, :cond_9

    iget-object v1, v7, LmE;->d:Ldl0;

    iget-object v1, v1, LWs2;->e:LOT;

    invoke-virtual {v7}, LmE;->q()I

    move-result v2

    iput v2, v1, LOT;->m:I

    goto :goto_3

    :cond_9
    iget-object v1, v7, LmE;->d:Ldl0;

    iget-object v1, v1, LWs2;->e:LOT;

    invoke-virtual {v7}, LmE;->q()I

    move-result v2

    invoke-virtual {v1, v2}, LOT;->d(I)V

    iput-boolean v9, v7, LmE;->a:Z

    :cond_a
    :goto_3
    iget-boolean v1, v7, LmE;->a:Z

    if-eqz v1, :cond_0

    iget-object v1, v7, LmE;->e:LKm2;

    iget-object v1, v1, LKm2;->l:LTm;

    if-eqz v1, :cond_0

    iget v2, v7, LmE;->a0:I

    invoke-virtual {v1, v2}, LOT;->d(I)V

    goto/16 :goto_0

    :cond_b
    return-void
.end method
