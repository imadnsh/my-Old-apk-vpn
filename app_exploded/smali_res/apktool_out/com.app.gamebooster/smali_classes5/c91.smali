.class public final Lc91;
.super Lq91;
.source "SourceFile"


# instance fields
.field public final c:Lg11;

.field public final d:Ldm;

.field public final e:LST0;

.field public f:Lk91;

.field public g:LLp1;

.field public h:Z

.field public i:Z

.field public j:Z


# direct methods
.method public constructor <init>(Lg11;)V
    .locals 2

    invoke-direct {p0}, Lq91;-><init>()V

    iput-object p1, p0, Lc91;->c:Lg11;

    new-instance p1, Ldm;

    const/16 v0, 0xe

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Ldm;-><init>(IZ)V

    const/4 v0, 0x2

    new-array v1, v0, [J

    iput-object v1, p1, Ldm;->c:Ljava/lang/Object;

    iput-object p1, p0, Lc91;->d:Ldm;

    new-instance p1, LST0;

    invoke-direct {p1, v0}, LST0;-><init>(I)V

    iput-object p1, p0, Lc91;->e:LST0;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lc91;->i:Z

    iput-boolean p1, p0, Lc91;->j:Z

    return-void
.end method


# virtual methods
.method public final a(LST0;LYI0;LiV1;Z)Z
    .locals 51

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    invoke-super/range {p0 .. p4}, Lq91;->a(LST0;LYI0;LiV1;Z)Z

    move-result v4

    iget-object v5, v0, Lc91;->c:Lg11;

    invoke-virtual {v5}, Lg11;->isAttached()Z

    move-result v6

    const/4 v7, 0x1

    if-nez v6, :cond_0

    goto :goto_4

    :cond_0
    const/4 v8, 0x0

    :goto_0
    if-eqz v5, :cond_8

    instance-of v10, v5, LXp1;

    const/16 v11, 0x10

    if-eqz v10, :cond_1

    check-cast v5, LXp1;

    invoke-static {v5, v11}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object v5

    iput-object v5, v0, Lc91;->f:Lk91;

    goto :goto_3

    :cond_1
    invoke-virtual {v5}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v11

    if-eqz v10, :cond_7

    instance-of v10, v5, LLQ;

    if-eqz v10, :cond_7

    move-object v10, v5

    check-cast v10, LLQ;

    iget-object v10, v10, LLQ;->b:Lg11;

    const/4 v9, 0x0

    :goto_1
    if-eqz v10, :cond_6

    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/2addr v12, v11

    if-eqz v12, :cond_5

    add-int/lit8 v9, v9, 0x1

    if-ne v9, v7, :cond_2

    move-object v5, v10

    goto :goto_2

    :cond_2
    if-nez v8, :cond_3

    new-instance v8, LX31;

    new-array v12, v11, [Lg11;

    invoke-direct {v8, v12}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v5, :cond_4

    invoke-virtual {v8, v5}, LX31;->b(Ljava/lang/Object;)V

    const/4 v5, 0x0

    :cond_4
    invoke-virtual {v8, v10}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_2
    invoke-virtual {v10}, Lg11;->getChild$ui()Lg11;

    move-result-object v10

    goto :goto_1

    :cond_6
    if-ne v9, v7, :cond_7

    goto :goto_0

    :cond_7
    :goto_3
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v5

    goto :goto_0

    :cond_8
    iget-object v5, v0, Lc91;->f:Lk91;

    if-nez v5, :cond_9

    :goto_4
    return v7

    :cond_9
    invoke-virtual {v1}, LST0;->g()I

    move-result v5

    const/4 v8, 0x0

    :goto_5
    iget-object v10, v0, Lc91;->e:LST0;

    iget-object v11, v0, Lc91;->d:Ldm;

    if-ge v8, v5, :cond_12

    invoke-virtual {v1, v8}, LST0;->d(I)J

    move-result-wide v12

    invoke-virtual {v1, v8}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LUp1;

    invoke-virtual {v11, v12, v13}, Ldm;->t(J)Z

    move-result v11

    if-eqz v11, :cond_11

    move v15, v7

    iget-wide v6, v14, LUp1;->g:J

    move-object/from16 v16, v10

    iget-wide v9, v14, LUp1;->c:J

    const-wide v17, 0x7fffffff7fffffffL

    and-long v19, v6, v17

    const-wide v21, 0x7fffff007fffffL

    add-long v19, v19, v21

    const-wide v23, -0x7fffffff80000000L    # -1.0609978955E-314

    and-long v19, v19, v23

    const-wide/16 v25, 0x0

    cmp-long v11, v19, v25

    if-nez v11, :cond_10

    and-long v19, v9, v17

    add-long v19, v19, v21

    and-long v19, v19, v23

    cmp-long v11, v19, v25

    if-nez v11, :cond_10

    new-instance v11, Ljava/util/ArrayList;

    move/from16 v19, v15

    iget-object v15, v14, LUp1;->k:Ljava/util/ArrayList;

    sget-object v20, Ls00;->a:Ls00;

    if-nez v15, :cond_a

    move-object/from16 v15, v20

    :cond_a
    invoke-interface {v15}, Ljava/util/List;->size()I

    move-result v15

    invoke-direct {v11, v15}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v15, v14, LUp1;->k:Ljava/util/ArrayList;

    if-nez v15, :cond_b

    move-object/from16 v15, v20

    :cond_b
    move-object/from16 v20, v15

    check-cast v20, Ljava/util/Collection;

    move/from16 v47, v4

    invoke-interface/range {v20 .. v20}, Ljava/util/Collection;->size()I

    move-result v4

    move/from16 v20, v5

    const/4 v5, 0x0

    :goto_6
    if-ge v5, v4, :cond_d

    invoke-interface {v15, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v27

    move/from16 v28, v4

    move-object/from16 v4, v27

    check-cast v4, Lgk0;

    move-wide/from16 v48, v12

    iget-wide v12, v4, Lgk0;->b:J

    and-long v29, v12, v17

    add-long v29, v29, v21

    and-long v29, v29, v23

    cmp-long v27, v29, v25

    if-nez v27, :cond_c

    new-instance v29, Lgk0;

    move-object/from16 v50, v14

    move-object/from16 v27, v15

    iget-wide v14, v4, Lgk0;->a:J

    move/from16 v36, v5

    iget-object v5, v0, Lc91;->f:Lk91;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5, v2, v12, v13}, Lk91;->A(LYI0;J)J

    move-result-wide v32

    iget-wide v4, v4, Lgk0;->c:J

    move-wide/from16 v34, v4

    move-wide/from16 v30, v14

    invoke-direct/range {v29 .. v35}, Lgk0;-><init>(JJJ)V

    move-object/from16 v4, v29

    invoke-virtual {v11, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_c
    move/from16 v36, v5

    move-object/from16 v50, v14

    move-object/from16 v27, v15

    :goto_7
    add-int/lit8 v5, v36, 0x1

    move-object/from16 v15, v27

    move/from16 v4, v28

    move-wide/from16 v12, v48

    move-object/from16 v14, v50

    goto :goto_6

    :cond_d
    move-wide/from16 v48, v12

    move-object/from16 v50, v14

    iget-object v4, v0, Lc91;->f:Lk91;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4, v2, v6, v7}, Lk91;->A(LYI0;J)J

    move-result-wide v38

    iget-object v4, v0, Lc91;->f:Lk91;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4, v2, v9, v10}, Lk91;->A(LYI0;J)J

    move-result-wide v32

    iget-wide v4, v14, LUp1;->a:J

    iget-wide v6, v14, LUp1;->b:J

    iget-boolean v9, v14, LUp1;->d:Z

    iget-wide v12, v14, LUp1;->f:J

    iget-boolean v10, v14, LUp1;->h:Z

    iget v15, v14, LUp1;->i:I

    move-wide/from16 v28, v4

    iget-wide v4, v14, LUp1;->j:J

    iget v2, v14, LUp1;->e:F

    new-instance v27, LUp1;

    move-wide/from16 v43, v4

    iget-wide v4, v14, LUp1;->l:J

    move/from16 v35, v2

    move-wide/from16 v45, v4

    move-wide/from16 v30, v6

    move/from16 v34, v9

    move/from16 v40, v10

    move-object/from16 v42, v11

    move-wide/from16 v36, v12

    move/from16 v41, v15

    invoke-direct/range {v27 .. v46}, LUp1;-><init>(JJJZFJJZILjava/util/ArrayList;JJ)V

    move-object/from16 v2, v27

    iget-object v4, v14, LUp1;->o:LUp1;

    if-nez v4, :cond_e

    move-object v4, v14

    :cond_e
    iput-object v4, v2, LUp1;->o:LUp1;

    iget-object v4, v14, LUp1;->o:LUp1;

    if-nez v4, :cond_f

    goto :goto_8

    :cond_f
    move-object v14, v4

    :goto_8
    iput-object v14, v2, LUp1;->o:LUp1;

    move-object/from16 v6, v16

    move-wide/from16 v4, v48

    invoke-virtual {v6, v4, v5, v2}, LST0;->e(JLjava/lang/Object;)V

    goto :goto_9

    :cond_10
    move/from16 v47, v4

    move/from16 v20, v5

    move/from16 v19, v15

    goto :goto_9

    :cond_11
    move/from16 v47, v4

    move/from16 v20, v5

    move/from16 v19, v7

    :goto_9
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v2, p2

    move/from16 v7, v19

    move/from16 v5, v20

    move/from16 v4, v47

    goto/16 :goto_5

    :cond_12
    move/from16 v47, v4

    move/from16 v19, v7

    move-object v6, v10

    invoke-virtual {v6}, LST0;->g()I

    move-result v2

    if-nez v2, :cond_13

    const/4 v2, 0x0

    iput v2, v11, Ldm;->b:I

    iget-object v1, v0, Lq91;->a:LX31;

    invoke-virtual {v1}, LX31;->h()V

    return v19

    :cond_13
    iget v2, v11, Ldm;->b:I

    add-int/lit8 v2, v2, -0x1

    :goto_a
    const/4 v4, -0x1

    if-ge v4, v2, :cond_17

    iget-object v5, v11, Ldm;->c:Ljava/lang/Object;

    check-cast v5, [J

    aget-wide v7, v5, v2

    invoke-virtual {v1, v7, v8}, LST0;->c(J)I

    move-result v5

    if-ltz v5, :cond_14

    goto :goto_c

    :cond_14
    iget v5, v11, Ldm;->b:I

    if-ge v2, v5, :cond_16

    add-int/lit8 v5, v5, -0x1

    move v7, v2

    :goto_b
    if-ge v7, v5, :cond_15

    iget-object v8, v11, Ldm;->c:Ljava/lang/Object;

    check-cast v8, [J

    add-int/lit8 v9, v7, 0x1

    aget-wide v12, v8, v9

    aput-wide v12, v8, v7

    move v7, v9

    goto :goto_b

    :cond_15
    iget v5, v11, Ldm;->b:I

    add-int/2addr v5, v4

    iput v5, v11, Ldm;->b:I

    :cond_16
    :goto_c
    add-int/lit8 v2, v2, -0x1

    goto :goto_a

    :cond_17
    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v6}, LST0;->g()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v6}, LST0;->g()I

    move-result v2

    const/4 v4, 0x0

    :goto_d
    if-ge v4, v2, :cond_18

    invoke-virtual {v6, v4}, LST0;->h(I)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_d

    :cond_18
    new-instance v2, LLp1;

    invoke-direct {v2, v1, v3}, LLp1;-><init>(Ljava/util/List;LiV1;)V

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v5, 0x0

    :goto_e
    if-ge v5, v4, :cond_1a

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, LUp1;

    iget-wide v7, v7, LUp1;->a:J

    invoke-virtual {v3, v7, v8}, LiV1;->b(J)Z

    move-result v7

    if-eqz v7, :cond_19

    goto :goto_f

    :cond_19
    add-int/lit8 v5, v5, 0x1

    goto :goto_e

    :cond_1a
    const/4 v6, 0x0

    :goto_f
    check-cast v6, LUp1;

    const/4 v1, 0x3

    if-eqz v6, :cond_27

    iget-boolean v3, v6, LUp1;->d:Z

    if-nez p4, :cond_1b

    const/4 v4, 0x0

    iput-boolean v4, v0, Lc91;->i:Z

    goto :goto_14

    :cond_1b
    const/4 v4, 0x0

    iget-boolean v5, v0, Lc91;->i:Z

    if-nez v5, :cond_21

    if-nez v3, :cond_1c

    iget-boolean v5, v6, LUp1;->h:Z

    if-eqz v5, :cond_21

    :cond_1c
    iget-object v5, v0, Lc91;->f:Lk91;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v7, v5, Leo1;->c:J

    iget-wide v5, v6, LUp1;->c:J

    const/16 v9, 0x20

    shr-long v10, v5, v9

    long-to-int v10, v10

    invoke-static {v10}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v10

    const-wide v11, 0xffffffffL

    and-long/2addr v5, v11

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    shr-long v13, v7, v9

    long-to-int v6, v13

    and-long/2addr v7, v11

    long-to-int v7, v7

    const/4 v8, 0x0

    cmpg-float v9, v10, v8

    if-gez v9, :cond_1d

    move/from16 v9, v19

    goto :goto_10

    :cond_1d
    move v9, v4

    :goto_10
    int-to-float v6, v6

    cmpl-float v6, v10, v6

    if-lez v6, :cond_1e

    move/from16 v6, v19

    goto :goto_11

    :cond_1e
    move v6, v4

    :goto_11
    or-int/2addr v6, v9

    cmpg-float v8, v5, v8

    if-gez v8, :cond_1f

    move/from16 v8, v19

    goto :goto_12

    :cond_1f
    move v8, v4

    :goto_12
    or-int/2addr v6, v8

    int-to-float v7, v7

    cmpl-float v5, v5, v7

    if-lez v5, :cond_20

    move/from16 v5, v19

    goto :goto_13

    :cond_20
    move v5, v4

    :goto_13
    or-int/2addr v5, v6

    xor-int/lit8 v5, v5, 0x1

    iput-boolean v5, v0, Lc91;->i:Z

    :cond_21
    :goto_14
    iget-boolean v5, v0, Lc91;->i:Z

    iget-boolean v6, v0, Lc91;->h:Z

    const/4 v7, 0x5

    const/4 v8, 0x4

    if-eq v5, v6, :cond_25

    iget v9, v2, LLp1;->f:I

    if-ne v9, v1, :cond_22

    goto :goto_15

    :cond_22
    if-ne v9, v8, :cond_23

    goto :goto_15

    :cond_23
    if-ne v9, v7, :cond_25

    :goto_15
    if-eqz v5, :cond_24

    move v7, v8

    :cond_24
    iput v7, v2, LLp1;->f:I

    goto :goto_16

    :cond_25
    iget v9, v2, LLp1;->f:I

    if-ne v9, v8, :cond_26

    if-eqz v6, :cond_26

    iget-boolean v6, v0, Lc91;->j:Z

    if-nez v6, :cond_26

    iput v1, v2, LLp1;->f:I

    goto :goto_16

    :cond_26
    if-ne v9, v7, :cond_28

    if-eqz v5, :cond_28

    if-eqz v3, :cond_28

    iput v1, v2, LLp1;->f:I

    goto :goto_16

    :cond_27
    const/4 v4, 0x0

    :cond_28
    :goto_16
    if-nez v47, :cond_2c

    iget v3, v2, LLp1;->f:I

    if-ne v3, v1, :cond_2c

    iget-object v1, v0, Lc91;->g:LLp1;

    if-eqz v1, :cond_2c

    iget-object v1, v1, LLp1;->a:Ljava/lang/Object;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v3

    iget-object v5, v2, LLp1;->a:Ljava/lang/Object;

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v6

    if-eq v3, v6, :cond_29

    goto :goto_18

    :cond_29
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v3

    move v6, v4

    :goto_17
    if-ge v6, v3, :cond_2b

    invoke-interface {v1, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LUp1;

    invoke-interface {v5, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LUp1;

    iget-wide v9, v7, LUp1;->c:J

    iget-wide v7, v8, LUp1;->c:J

    invoke-static {v9, v10, v7, v8}, Lsd1;->b(JJ)Z

    move-result v7

    if-nez v7, :cond_2a

    goto :goto_18

    :cond_2a
    add-int/lit8 v6, v6, 0x1

    goto :goto_17

    :cond_2b
    move v7, v4

    goto :goto_19

    :cond_2c
    :goto_18
    move/from16 v7, v19

    :goto_19
    iput-object v2, v0, Lc91;->g:LLp1;

    return v7
.end method

.method public final b(LiV1;)V
    .locals 10

    invoke-super {p0, p1}, Lq91;->b(LiV1;)V

    iget-object v0, p0, Lc91;->g:LLp1;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-boolean v1, p0, Lc91;->i:Z

    iput-boolean v1, p0, Lc91;->h:Z

    iget-object v1, v0, LLp1;->a:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_4

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LUp1;

    iget-boolean v6, v5, LUp1;->d:Z

    iget-wide v7, v5, LUp1;->a:J

    invoke-virtual {p1, v7, v8}, LiV1;->b(J)Z

    move-result v5

    iget-boolean v9, p0, Lc91;->i:Z

    if-nez v6, :cond_1

    if-eqz v5, :cond_2

    :cond_1
    if-nez v6, :cond_3

    if-nez v9, :cond_3

    :cond_2
    iget-object v5, p0, Lc91;->d:Ldm;

    invoke-virtual {v5, v7, v8}, Ldm;->E(J)V

    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_4
    iput-boolean v3, p0, Lc91;->i:Z

    iget p1, v0, LLp1;->f:I

    const/4 v0, 0x5

    if-ne p1, v0, :cond_5

    const/4 v3, 0x1

    :cond_5
    iput-boolean v3, p0, Lc91;->j:Z

    return-void
.end method

.method public final c()V
    .locals 9

    iget-object v0, p0, Lq91;->a:LX31;

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v0, :cond_0

    aget-object v4, v1, v3

    check-cast v4, Lc91;

    invoke-virtual {v4}, Lc91;->c()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    iget-object v1, p0, Lc91;->c:Lg11;

    move-object v3, v0

    :goto_1
    if-eqz v1, :cond_8

    instance-of v4, v1, LXp1;

    if-eqz v4, :cond_1

    check-cast v1, LXp1;

    invoke-interface {v1}, LXp1;->V()V

    goto :goto_4

    :cond_1
    invoke-virtual {v1}, Lg11;->getKindSet$ui()I

    move-result v4

    const/16 v5, 0x10

    and-int/2addr v4, v5

    if-eqz v4, :cond_7

    instance-of v4, v1, LLQ;

    if-eqz v4, :cond_7

    move-object v4, v1

    check-cast v4, LLQ;

    iget-object v4, v4, LLQ;->b:Lg11;

    move v6, v2

    :goto_2
    const/4 v7, 0x1

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Lg11;->getKindSet$ui()I

    move-result v8

    and-int/2addr v8, v5

    if-eqz v8, :cond_5

    add-int/lit8 v6, v6, 0x1

    if-ne v6, v7, :cond_2

    move-object v1, v4

    goto :goto_3

    :cond_2
    if-nez v3, :cond_3

    new-instance v3, LX31;

    new-array v7, v5, [Lg11;

    invoke-direct {v3, v7}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_3
    if-eqz v1, :cond_4

    invoke-virtual {v3, v1}, LX31;->b(Ljava/lang/Object;)V

    move-object v1, v0

    :cond_4
    invoke-virtual {v3, v4}, LX31;->b(Ljava/lang/Object;)V

    :cond_5
    :goto_3
    invoke-virtual {v4}, Lg11;->getChild$ui()Lg11;

    move-result-object v4

    goto :goto_2

    :cond_6
    if-ne v6, v7, :cond_7

    goto :goto_1

    :cond_7
    :goto_4
    invoke-static {v3}, LIK1;->M(LX31;)Lg11;

    move-result-object v1

    goto :goto_1

    :cond_8
    return-void
.end method

.method public final d(LiV1;)Z
    .locals 14

    iget-object v0, p0, Lc91;->e:LST0;

    invoke-virtual {v0}, LST0;->g()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-nez v1, :cond_0

    goto/16 :goto_5

    :cond_0
    iget-object v1, p0, Lc91;->c:Lg11;

    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v4

    if-nez v4, :cond_1

    goto/16 :goto_5

    :cond_1
    iget-object v4, p0, Lc91;->g:LLp1;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v5, p0, Lc91;->f:Lk91;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v5, v5, Leo1;->c:J

    move-object v7, v1

    move-object v8, v2

    :goto_0
    const/4 v9, 0x1

    if-eqz v7, :cond_9

    instance-of v10, v7, LXp1;

    if-eqz v10, :cond_2

    check-cast v7, LXp1;

    sget-object v9, LNp1;->c:LNp1;

    invoke-interface {v7, v4, v9, v5, v6}, LXp1;->m(LLp1;LNp1;J)V

    goto :goto_3

    :cond_2
    invoke-virtual {v7}, Lg11;->getKindSet$ui()I

    move-result v10

    const/16 v11, 0x10

    and-int/2addr v10, v11

    if-eqz v10, :cond_8

    instance-of v10, v7, LLQ;

    if-eqz v10, :cond_8

    move-object v10, v7

    check-cast v10, LLQ;

    iget-object v10, v10, LLQ;->b:Lg11;

    move v12, v3

    :goto_1
    if-eqz v10, :cond_7

    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v13

    and-int/2addr v13, v11

    if-eqz v13, :cond_6

    add-int/lit8 v12, v12, 0x1

    if-ne v12, v9, :cond_3

    move-object v7, v10

    goto :goto_2

    :cond_3
    if-nez v8, :cond_4

    new-instance v8, LX31;

    new-array v13, v11, [Lg11;

    invoke-direct {v8, v13}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v7, :cond_5

    invoke-virtual {v8, v7}, LX31;->b(Ljava/lang/Object;)V

    move-object v7, v2

    :cond_5
    invoke-virtual {v8, v10}, LX31;->b(Ljava/lang/Object;)V

    :cond_6
    :goto_2
    invoke-virtual {v10}, Lg11;->getChild$ui()Lg11;

    move-result-object v10

    goto :goto_1

    :cond_7
    if-ne v12, v9, :cond_8

    goto :goto_0

    :cond_8
    :goto_3
    invoke-static {v8}, LIK1;->M(LX31;)Lg11;

    move-result-object v7

    goto :goto_0

    :cond_9
    invoke-virtual {v1}, Lg11;->isAttached()Z

    move-result v1

    if-eqz v1, :cond_a

    iget-object v1, p0, Lq91;->a:LX31;

    iget-object v4, v1, LX31;->a:[Ljava/lang/Object;

    iget v1, v1, LX31;->c:I

    :goto_4
    if-ge v3, v1, :cond_a

    aget-object v5, v4, v3

    check-cast v5, Lc91;

    invoke-virtual {v5, p1}, Lc91;->d(LiV1;)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_4

    :cond_a
    move v3, v9

    :goto_5
    invoke-virtual {p0, p1}, Lc91;->b(LiV1;)V

    invoke-virtual {v0}, LST0;->a()V

    iput-object v2, p0, Lc91;->f:Lk91;

    return v3
.end method

.method public final e(LiV1;Z)Z
    .locals 13

    iget-object v0, p0, Lc91;->e:LST0;

    invoke-virtual {v0}, LST0;->g()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget-object v0, p0, Lc91;->c:Lg11;

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v2

    if-nez v2, :cond_1

    return v1

    :cond_1
    iget-object v2, p0, Lc91;->g:LLp1;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v3, p0, Lc91;->f:Lk91;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    iget-wide v3, v3, Leo1;->c:J

    const/4 v5, 0x0

    move-object v6, v0

    move-object v7, v5

    :goto_0
    const/16 v8, 0x10

    const/4 v9, 0x1

    if-eqz v6, :cond_9

    instance-of v10, v6, LXp1;

    if-eqz v10, :cond_2

    check-cast v6, LXp1;

    sget-object v8, LNp1;->a:LNp1;

    invoke-interface {v6, v2, v8, v3, v4}, LXp1;->m(LLp1;LNp1;J)V

    goto :goto_3

    :cond_2
    invoke-virtual {v6}, Lg11;->getKindSet$ui()I

    move-result v10

    and-int/2addr v10, v8

    if-eqz v10, :cond_8

    instance-of v10, v6, LLQ;

    if-eqz v10, :cond_8

    move-object v10, v6

    check-cast v10, LLQ;

    iget-object v10, v10, LLQ;->b:Lg11;

    move v11, v1

    :goto_1
    if-eqz v10, :cond_7

    invoke-virtual {v10}, Lg11;->getKindSet$ui()I

    move-result v12

    and-int/2addr v12, v8

    if-eqz v12, :cond_6

    add-int/lit8 v11, v11, 0x1

    if-ne v11, v9, :cond_3

    move-object v6, v10

    goto :goto_2

    :cond_3
    if-nez v7, :cond_4

    new-instance v7, LX31;

    new-array v12, v8, [Lg11;

    invoke-direct {v7, v12}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_4
    if-eqz v6, :cond_5

    invoke-virtual {v7, v6}, LX31;->b(Ljava/lang/Object;)V

    move-object v6, v5

    :cond_5
    invoke-virtual {v7, v10}, LX31;->b(Ljava/lang/Object;)V

    :cond_6
    :goto_2
    invoke-virtual {v10}, Lg11;->getChild$ui()Lg11;

    move-result-object v10

    goto :goto_1

    :cond_7
    if-ne v11, v9, :cond_8

    goto :goto_0

    :cond_8
    :goto_3
    invoke-static {v7}, LIK1;->M(LX31;)Lg11;

    move-result-object v6

    goto :goto_0

    :cond_9
    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v6

    if-eqz v6, :cond_a

    iget-object v6, p0, Lq91;->a:LX31;

    iget-object v7, v6, LX31;->a:[Ljava/lang/Object;

    iget v6, v6, LX31;->c:I

    move v10, v1

    :goto_4
    if-ge v10, v6, :cond_a

    aget-object v11, v7, v10

    check-cast v11, Lc91;

    iget-object v12, p0, Lc91;->f:Lk91;

    invoke-static {v12}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v11, p1, p2}, Lc91;->e(LiV1;Z)Z

    add-int/lit8 v10, v10, 0x1

    goto :goto_4

    :cond_a
    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result p1

    if-eqz p1, :cond_12

    move-object p1, v5

    :goto_5
    if-eqz v0, :cond_12

    instance-of p2, v0, LXp1;

    if-eqz p2, :cond_b

    check-cast v0, LXp1;

    sget-object p2, LNp1;->b:LNp1;

    invoke-interface {v0, v2, p2, v3, v4}, LXp1;->m(LLp1;LNp1;J)V

    goto :goto_8

    :cond_b
    invoke-virtual {v0}, Lg11;->getKindSet$ui()I

    move-result p2

    and-int/2addr p2, v8

    if-eqz p2, :cond_11

    instance-of p2, v0, LLQ;

    if-eqz p2, :cond_11

    move-object p2, v0

    check-cast p2, LLQ;

    iget-object p2, p2, LLQ;->b:Lg11;

    move v6, v1

    :goto_6
    if-eqz p2, :cond_10

    invoke-virtual {p2}, Lg11;->getKindSet$ui()I

    move-result v7

    and-int/2addr v7, v8

    if-eqz v7, :cond_f

    add-int/lit8 v6, v6, 0x1

    if-ne v6, v9, :cond_c

    move-object v0, p2

    goto :goto_7

    :cond_c
    if-nez p1, :cond_d

    new-instance p1, LX31;

    new-array v7, v8, [Lg11;

    invoke-direct {p1, v7}, LX31;-><init>([Ljava/lang/Object;)V

    :cond_d
    if-eqz v0, :cond_e

    invoke-virtual {p1, v0}, LX31;->b(Ljava/lang/Object;)V

    move-object v0, v5

    :cond_e
    invoke-virtual {p1, p2}, LX31;->b(Ljava/lang/Object;)V

    :cond_f
    :goto_7
    invoke-virtual {p2}, Lg11;->getChild$ui()Lg11;

    move-result-object p2

    goto :goto_6

    :cond_10
    if-ne v6, v9, :cond_11

    goto :goto_5

    :cond_11
    :goto_8
    invoke-static {p1}, LIK1;->M(LX31;)Lg11;

    move-result-object v0

    goto :goto_5

    :cond_12
    return v9
.end method

.method public final f(JLE31;)V
    .locals 4

    iget-object v0, p0, Lc91;->d:Ldm;

    invoke-virtual {v0, p1, p2}, Ldm;->t(J)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-virtual {p3, p0}, LE31;->g(Ljava/lang/Object;)I

    move-result v1

    if-ltz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0, p1, p2}, Ldm;->E(J)V

    iget-object v0, p0, Lc91;->e:LST0;

    invoke-virtual {v0, p1, p2}, LST0;->f(J)V

    :cond_1
    :goto_0
    iget-object v0, p0, Lq91;->a:LX31;

    iget-object v1, v0, LX31;->a:[Ljava/lang/Object;

    iget v0, v0, LX31;->c:I

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v0, :cond_2

    aget-object v3, v1, v2

    check-cast v3, Lc91;

    invoke-virtual {v3, p1, p2, p3}, Lc91;->f(JLE31;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Node(modifierNode="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lc91;->c:Lg11;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", children="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lq91;->a:LX31;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", pointerIds="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc91;->d:Ldm;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
