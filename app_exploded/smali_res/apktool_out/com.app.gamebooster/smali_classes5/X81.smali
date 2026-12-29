.class public final LX81;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/google/firebase/encoders/config/Configurator;
.implements LX80;
.implements Lpo1;
.implements LVp;
.implements LZH1;
.implements LAb0;
.implements LoX1;
.implements Lep2;
.implements Los;
.implements LYH1;
.implements LPc1;
.implements Lt40;
.implements LYX0;


# static fields
.field public static b:LX81;

.field public static final c:LX81;

.field public static final d:LX81;

.field public static final e:LX81;

.field public static final f:LX81;

.field public static volatile g:LX81;

.field public static final h:LX81;

.field public static final i:LX81;

.field public static final j:LX81;

.field public static final k:LX81;

.field public static final l:LX81;


# instance fields
.field public final synthetic a:I


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 2

    new-instance v0, LX81;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->c:LX81;

    new-instance v0, LX81;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->d:LX81;

    new-instance v0, LX81;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->e:LX81;

    new-instance v0, LX81;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->f:LX81;

    new-instance v0, LX81;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->h:LX81;

    new-instance v0, LX81;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->i:LX81;

    new-instance v0, LX81;

    const/16 v1, 0x8

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->j:LX81;

    new-instance v0, LX81;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->k:LX81;

    new-instance v0, LX81;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    sput-object v0, LX81;->l:LX81;

    return-void
.end method

.method public synthetic constructor <init>(I)V
    .locals 0

    .line 1
    iput p1, p0, LX81;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lty2;)V
    .locals 0

    const/16 p1, 0x13

    iput p1, p0, LX81;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static l(LKU1;Ld2;ILhg2;ZZ)Ls;
    .locals 18

    move-object/from16 v0, p1

    move-object/from16 v1, p3

    move/from16 v2, p5

    sget-object v3, Lhg2;->c:Lhg2;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v1, v3, :cond_0

    move v6, v5

    goto :goto_0

    :cond_0
    move v6, v4

    :goto_0
    if-eqz v2, :cond_2

    if-nez p4, :cond_1

    goto :goto_1

    :cond_1
    move v7, v4

    goto :goto_2

    :cond_2
    :goto_1
    move v7, v5

    :goto_2
    const/4 v8, 0x0

    if-nez v6, :cond_3

    invoke-virtual/range {p0 .. p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_3

    new-instance v0, Ls;

    invoke-direct {v0, v8, v5, v4}, Ls;-><init>(LKU1;IZ)V

    return-object v0

    :cond_3
    invoke-virtual/range {p0 .. p0}, LtI0;->r0()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->c()Lzx;

    move-result-object v6

    if-nez v6, :cond_4

    new-instance v0, Ls;

    invoke-direct {v0, v8, v5, v4}, Ls;-><init>(LKU1;IZ)V

    return-object v0

    :cond_4
    invoke-static/range {p2 .. p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v0, v9}, Ld2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LRA0;

    sget-object v10, Lvg2;->a:LWd;

    if-eq v1, v3, :cond_8

    instance-of v10, v6, Ldx;

    if-nez v10, :cond_5

    goto :goto_3

    :cond_5
    iget-object v10, v9, LRA0;->b:Lh31;

    sget-object v11, Lh31;->a:Lh31;

    if-ne v10, v11, :cond_7

    sget-object v10, Lhg2;->a:Lhg2;

    if-ne v1, v10, :cond_7

    move-object v10, v6

    check-cast v10, Ldx;

    sget-object v11, LJA0;->a:Ljava/lang/String;

    invoke-static {v10}, LGR;->g(LlM;)LSc0;

    move-result-object v11

    sget-object v12, LJA0;->j:Ljava/util/HashMap;

    invoke-virtual {v12, v11}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_7

    invoke-static {v10}, LGR;->g(LlM;)LSc0;

    move-result-object v6

    invoke-virtual {v12, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRc0;

    if-eqz v6, :cond_6

    invoke-static {v10}, LIR;->e(LlM;)LhI0;

    move-result-object v10

    invoke-virtual {v10, v6}, LhI0;->j(LRc0;)Ldx;

    move-result-object v6

    goto :goto_4

    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Given class "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " is not a mutable collection"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_7
    iget-object v10, v9, LRA0;->b:Lh31;

    sget-object v11, Lh31;->b:Lh31;

    if-ne v10, v11, :cond_8

    sget-object v10, Lhg2;->b:Lhg2;

    if-ne v1, v10, :cond_8

    check-cast v6, Ldx;

    sget-object v10, LJA0;->a:Ljava/lang/String;

    invoke-static {v6}, LGR;->g(LlM;)LSc0;

    move-result-object v10

    sget-object v11, LJA0;->k:Ljava/util/HashMap;

    invoke-virtual {v11, v10}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_8

    invoke-static {v6}, LU81;->j(Ldx;)Ldx;

    move-result-object v6

    goto :goto_4

    :cond_8
    :goto_3
    move-object v6, v8

    :goto_4
    const/4 v10, 0x2

    if-eq v1, v3, :cond_c

    iget-object v1, v9, LRA0;->a:Lxc1;

    if-nez v1, :cond_9

    const/4 v1, -0x1

    goto :goto_5

    :cond_9
    sget-object v3, Lug2;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v3, v1

    :goto_5
    if-eq v1, v5, :cond_b

    if-eq v1, v10, :cond_a

    goto :goto_6

    :cond_a
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    goto :goto_7

    :cond_b
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    goto :goto_7

    :cond_c
    :goto_6
    move-object v1, v8

    :goto_7
    if-eqz v6, :cond_d

    invoke-interface {v6}, Lzx;->o()Lig2;

    move-result-object v3

    if-nez v3, :cond_e

    :cond_d
    invoke-virtual/range {p0 .. p0}, LtI0;->r0()Lig2;

    move-result-object v3

    :cond_e
    add-int/lit8 v11, p2, 0x1

    invoke-virtual/range {p0 .. p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v12

    check-cast v12, Ljava/lang/Iterable;

    invoke-interface {v3}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v13

    const-string v14, "getParameters(...)"

    invoke-static {v13, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v13, Ljava/lang/Iterable;

    invoke-interface {v12}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v14

    invoke-interface {v13}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    move/from16 p4, v10

    new-instance v10, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v12, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v12

    invoke-static {v13, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v13

    invoke-static {v12, v13}, Ljava/lang/Math;->min(II)I

    move-result v12

    invoke-direct {v10, v12}, Ljava/util/ArrayList;-><init>(I)V

    :goto_8
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_15

    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_15

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LEg2;

    check-cast v12, LIg2;

    const/4 v5, 0x5

    if-nez v7, :cond_f

    move-object/from16 v16, v1

    new-instance v1, Ldm;

    invoke-direct {v1, v8, v4, v5}, Ldm;-><init>(Ljava/lang/Object;II)V

    goto :goto_9

    :cond_f
    move-object/from16 v16, v1

    invoke-virtual {v12}, LIg2;->c()Z

    move-result v1

    if-nez v1, :cond_10

    invoke-virtual {v12}, LIg2;->b()LtI0;

    move-result-object v1

    invoke-virtual {v1}, LtI0;->v0()Llk2;

    move-result-object v1

    invoke-static {v1, v0, v11, v2}, LX81;->m(Llk2;Ld2;IZ)Ldm;

    move-result-object v1

    goto :goto_9

    :cond_10
    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ld2;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LRA0;

    iget-object v1, v1, LRA0;->a:Lxc1;

    sget-object v8, Lxc1;->a:Lxc1;

    if-ne v1, v8, :cond_11

    invoke-virtual {v12}, LIg2;->b()LtI0;

    move-result-object v1

    invoke-virtual {v1}, LtI0;->v0()Llk2;

    move-result-object v1

    new-instance v8, Ldm;

    invoke-static {v1}, LyB2;->N(LtI0;)LKU1;

    move-result-object v5

    invoke-virtual {v5, v4}, LKU1;->z0(Z)LKU1;

    move-result-object v5

    invoke-static {v1}, LyB2;->c0(LtI0;)LKU1;

    move-result-object v1

    const/4 v4, 0x1

    invoke-virtual {v1, v4}, LKU1;->z0(Z)LKU1;

    move-result-object v1

    invoke-static {v5, v1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v1

    const/4 v5, 0x5

    invoke-direct {v8, v1, v4, v5}, Ldm;-><init>(Ljava/lang/Object;II)V

    move-object v1, v8

    goto :goto_9

    :cond_11
    const/4 v4, 0x1

    new-instance v1, Ldm;

    const/4 v8, 0x0

    invoke-direct {v1, v8, v4, v5}, Ldm;-><init>(Ljava/lang/Object;II)V

    :goto_9
    iget v4, v1, Ldm;->b:I

    add-int/2addr v11, v4

    iget-object v1, v1, Ldm;->c:Ljava/lang/Object;

    check-cast v1, LtI0;

    const-string v4, "getProjectionKind(...)"

    if-eqz v1, :cond_12

    invoke-virtual {v12}, LIg2;->a()LRl2;

    move-result-object v5

    invoke-static {v5, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v5, v13}, LUv2;->y(LtI0;LRl2;LEg2;)LIZ1;

    move-result-object v8

    goto :goto_a

    :cond_12
    if-eqz v6, :cond_13

    invoke-virtual {v12}, LIg2;->c()Z

    move-result v1

    if-nez v1, :cond_13

    invoke-virtual {v12}, LIg2;->b()LtI0;

    move-result-object v1

    const-string v5, "getType(...)"

    invoke-static {v1, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v12}, LIg2;->a()LRl2;

    move-result-object v5

    invoke-static {v5, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v5, v13}, LUv2;->y(LtI0;LRl2;LEg2;)LIZ1;

    move-result-object v8

    goto :goto_a

    :cond_13
    if-eqz v6, :cond_14

    invoke-static {v13}, LUg2;->j(LEg2;)LIZ1;

    move-result-object v8

    goto :goto_a

    :cond_14
    const/4 v8, 0x0

    :goto_a
    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v1, v16

    const/4 v4, 0x0

    const/16 v5, 0xa

    const/4 v8, 0x0

    goto/16 :goto_8

    :cond_15
    move-object/from16 v16, v1

    sub-int v11, v11, p2

    if-nez v6, :cond_17

    if-nez v16, :cond_17

    invoke-virtual {v10}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_16

    goto :goto_c

    :cond_16
    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_b
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_18

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LIg2;

    if-nez v1, :cond_17

    goto :goto_b

    :cond_17
    const/4 v8, 0x0

    goto :goto_d

    :cond_18
    :goto_c
    new-instance v0, Ls;

    const/4 v1, 0x0

    const/4 v8, 0x0

    invoke-direct {v0, v8, v11, v1}, Ls;-><init>(LKU1;IZ)V

    return-object v0

    :goto_d
    invoke-virtual/range {p0 .. p0}, LtI0;->getAnnotations()LUd;

    move-result-object v0

    sget-object v1, Lvg2;->b:LWd;

    if-eqz v6, :cond_19

    goto :goto_e

    :cond_19
    move-object v1, v8

    :goto_e
    sget-object v2, Lvg2;->a:LWd;

    if-eqz v16, :cond_1a

    move-object v8, v2

    :cond_1a
    const/4 v2, 0x3

    new-array v2, v2, [LUd;

    const/16 v17, 0x0

    aput-object v0, v2, v17

    const/4 v4, 0x1

    aput-object v1, v2, v4

    aput-object v8, v2, p4

    invoke-static {v2}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-eqz v1, :cond_21

    if-eq v1, v4, :cond_1b

    new-instance v1, LWd;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    invoke-direct {v1, v0, v4}, LWd;-><init>(Ljava/util/List;I)V

    goto :goto_f

    :cond_1b
    invoke-static {v0}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, LUd;

    :goto_f
    invoke-static {v1}, Ls81;->k0(LUd;)Ldg2;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, LtI0;->l0()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-virtual {v10}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    new-instance v6, Ljava/util/ArrayList;

    const/16 v7, 0xa

    invoke-static {v10, v7}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-static {v1, v7}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-static {v8, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-direct {v6, v1}, Ljava/util/ArrayList;-><init>(I)V

    :goto_10
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1d

    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1d

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LIg2;

    check-cast v1, LIg2;

    if-nez v1, :cond_1c

    goto :goto_11

    :cond_1c
    move-object v7, v1

    :goto_11
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_1d
    if-eqz v16, :cond_1e

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    goto :goto_12

    :cond_1e
    invoke-virtual/range {p0 .. p0}, LtI0;->t0()Z

    move-result v1

    :goto_12
    invoke-static {v0, v3, v6, v1}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v0

    iget-boolean v1, v9, LRA0;->c:Z

    if-eqz v1, :cond_1f

    new-instance v1, LD91;

    invoke-direct {v1, v0}, LD91;-><init>(LKU1;)V

    move-object v0, v1

    :cond_1f
    if-eqz v16, :cond_20

    iget-boolean v1, v9, LRA0;->d:Z

    if-eqz v1, :cond_20

    goto :goto_13

    :cond_20
    move/from16 v4, v17

    :goto_13
    new-instance v1, Ls;

    invoke-direct {v1, v0, v11, v4}, Ls;-><init>(LKU1;IZ)V

    return-object v1

    :cond_21
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "At least one Annotations object expected"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static m(Llk2;Ld2;IZ)Ldm;
    .locals 18

    move-object/from16 v0, p0

    invoke-static {v0}, Lpe0;->C(LtI0;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    new-instance v0, Ldm;

    const/4 v1, 0x1

    const/4 v3, 0x5

    invoke-direct {v0, v2, v1, v3}, Ldm;-><init>(Ljava/lang/Object;II)V

    return-object v0

    :cond_0
    instance-of v1, v0, LW80;

    if-eqz v1, :cond_b

    instance-of v7, v0, Lny1;

    move-object v1, v0

    check-cast v1, LW80;

    iget-object v9, v1, LW80;->c:LKU1;

    iget-object v10, v1, LW80;->b:LKU1;

    iget-object v3, v1, LW80;->b:LKU1;

    sget-object v6, Lhg2;->a:Lhg2;

    move-object/from16 v4, p1

    move/from16 v5, p2

    move/from16 v8, p3

    invoke-static/range {v3 .. v8}, LX81;->l(LKU1;Ld2;ILhg2;ZZ)Ls;

    move-result-object v11

    iget-object v3, v1, LW80;->c:LKU1;

    sget-object v6, Lhg2;->b:Lhg2;

    invoke-static/range {v3 .. v8}, LX81;->l(LKU1;Ld2;ILhg2;ZZ)Ls;

    move-result-object v1

    iget-object v3, v1, Ls;->c:Ljava/lang/Object;

    check-cast v3, LKU1;

    iget-object v4, v11, Ls;->c:Ljava/lang/Object;

    check-cast v4, LKU1;

    if-nez v4, :cond_1

    if-nez v3, :cond_1

    goto :goto_6

    :cond_1
    iget-boolean v2, v11, Ls;->b:Z

    if-nez v2, :cond_8

    iget-boolean v1, v1, Ls;->b:Z

    if-eqz v1, :cond_2

    goto :goto_4

    :cond_2
    if-eqz v7, :cond_5

    new-instance v2, Lny1;

    if-nez v4, :cond_3

    goto :goto_0

    :cond_3
    move-object v10, v4

    :goto_0
    if-nez v3, :cond_4

    goto :goto_1

    :cond_4
    move-object v9, v3

    :goto_1
    invoke-direct {v2, v10, v9}, Lny1;-><init>(LKU1;LKU1;)V

    goto :goto_6

    :cond_5
    if-nez v4, :cond_6

    goto :goto_2

    :cond_6
    move-object v10, v4

    :goto_2
    if-nez v3, :cond_7

    goto :goto_3

    :cond_7
    move-object v9, v3

    :goto_3
    invoke-static {v10, v9}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v2

    goto :goto_6

    :cond_8
    :goto_4
    if-eqz v3, :cond_a

    if-nez v4, :cond_9

    move-object v4, v3

    :cond_9
    invoke-static {v4, v3}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v4

    goto :goto_5

    :cond_a
    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_5
    invoke-static {v0, v4}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object v2

    :goto_6
    new-instance v0, Ldm;

    iget v1, v11, Ls;->a:I

    const/4 v3, 0x5

    invoke-direct {v0, v2, v1, v3}, Ldm;-><init>(Ljava/lang/Object;II)V

    return-object v0

    :cond_b
    instance-of v1, v0, LKU1;

    if-eqz v1, :cond_d

    move-object v12, v0

    check-cast v12, LKU1;

    sget-object v15, Lhg2;->c:Lhg2;

    const/16 v16, 0x0

    move-object/from16 v13, p1

    move/from16 v14, p2

    move/from16 v17, p3

    invoke-static/range {v12 .. v17}, LX81;->l(LKU1;Ld2;ILhg2;ZZ)Ls;

    move-result-object v1

    iget-object v2, v1, Ls;->c:Ljava/lang/Object;

    check-cast v2, LKU1;

    new-instance v3, Ldm;

    iget-boolean v4, v1, Ls;->b:Z

    if-eqz v4, :cond_c

    invoke-static {v0, v2}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object v2

    :cond_c
    iget v0, v1, Ls;->a:I

    const/4 v1, 0x5

    invoke-direct {v3, v2, v0, v1}, Ldm;-><init>(Ljava/lang/Object;II)V

    return-object v3

    :cond_d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method public static n(I)I
    .locals 1

    const/16 v0, 0x14

    if-eq p0, v0, :cond_1

    const/16 v0, 0x1e

    if-eq p0, v0, :cond_0

    packed-switch p0, :pswitch_data_0

    packed-switch p0, :pswitch_data_1

    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0

    :pswitch_0
    const p0, 0x52080

    return p0

    :pswitch_1
    const p0, 0x3e800

    return p0

    :pswitch_2
    const/16 p0, 0x1f40

    return p0

    :pswitch_3
    const p0, 0x2ebae4

    return p0

    :pswitch_4
    const/16 p0, 0x1b58

    return p0

    :pswitch_5
    const/16 p0, 0x3e80

    return p0

    :pswitch_6
    const p0, 0x186a0

    return p0

    :pswitch_7
    const p0, 0x9c40

    return p0

    :pswitch_8
    const p0, 0x2ee00

    return p0

    :pswitch_9
    const p0, 0xbb800

    return p0

    :pswitch_a
    const p0, 0x13880

    return p0

    :cond_0
    :pswitch_b
    const p0, 0x225510

    return p0

    :cond_1
    const p0, 0xf906

    return p0

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_b
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0xe
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_9
    .end packed-switch
.end method

.method public static o(LVZ;Landroid/text/Editable;IIZ)Z
    .locals 7

    const/4 v0, 0x0

    if-eqz p1, :cond_19

    if-ltz p2, :cond_19

    if-gez p3, :cond_0

    goto/16 :goto_9

    :cond_0
    invoke-static {p1}, Landroid/text/Selection;->getSelectionStart(Ljava/lang/CharSequence;)I

    move-result v1

    invoke-static {p1}, Landroid/text/Selection;->getSelectionEnd(Ljava/lang/CharSequence;)I

    move-result v2

    const/4 v3, -0x1

    if-eq v1, v3, :cond_19

    if-eq v2, v3, :cond_19

    if-eq v1, v2, :cond_1

    goto/16 :goto_9

    :cond_1
    const/4 v4, 0x1

    if-eqz p4, :cond_16

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p4

    if-ltz v1, :cond_3

    if-ge p4, v1, :cond_2

    goto :goto_0

    :cond_2
    if-gez p2, :cond_4

    :cond_3
    :goto_0
    move v1, v3

    goto :goto_3

    :cond_4
    :goto_1
    move p4, v0

    :goto_2
    if-nez p2, :cond_5

    goto :goto_3

    :cond_5
    add-int/lit8 v1, v1, -0x1

    if-gez v1, :cond_7

    if-eqz p4, :cond_6

    goto :goto_0

    :cond_6
    move v1, v0

    goto :goto_3

    :cond_7
    invoke-interface {p1, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v5

    if-eqz p4, :cond_9

    invoke-static {v5}, Ljava/lang/Character;->isHighSurrogate(C)Z

    move-result p4

    if-nez p4, :cond_8

    goto :goto_0

    :cond_8
    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    :cond_9
    invoke-static {v5}, Ljava/lang/Character;->isSurrogate(C)Z

    move-result v6

    if-nez v6, :cond_a

    add-int/lit8 p2, p2, -0x1

    goto :goto_2

    :cond_a
    invoke-static {v5}, Ljava/lang/Character;->isHighSurrogate(C)Z

    move-result p4

    if-eqz p4, :cond_b

    goto :goto_0

    :cond_b
    move p4, v4

    goto :goto_2

    :goto_3
    invoke-static {p3, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p3

    if-ltz v2, :cond_d

    if-ge p3, v2, :cond_c

    goto :goto_4

    :cond_c
    if-gez p2, :cond_e

    :cond_d
    :goto_4
    move p3, v3

    goto :goto_7

    :cond_e
    :goto_5
    move p4, v0

    :goto_6
    if-nez p2, :cond_f

    move p3, v2

    goto :goto_7

    :cond_f
    if-lt v2, p3, :cond_10

    if-eqz p4, :cond_15

    goto :goto_4

    :cond_10
    invoke-interface {p1, v2}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v5

    if-eqz p4, :cond_12

    invoke-static {v5}, Ljava/lang/Character;->isLowSurrogate(C)Z

    move-result p4

    if-nez p4, :cond_11

    goto :goto_4

    :cond_11
    add-int/lit8 p2, p2, -0x1

    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_12
    invoke-static {v5}, Ljava/lang/Character;->isSurrogate(C)Z

    move-result v6

    if-nez v6, :cond_13

    add-int/lit8 p2, p2, -0x1

    add-int/lit8 v2, v2, 0x1

    goto :goto_6

    :cond_13
    invoke-static {v5}, Ljava/lang/Character;->isLowSurrogate(C)Z

    move-result p4

    if-eqz p4, :cond_14

    goto :goto_4

    :cond_14
    add-int/lit8 v2, v2, 0x1

    move p4, v4

    goto :goto_6

    :cond_15
    :goto_7
    if-eq v1, v3, :cond_19

    if-ne p3, v3, :cond_17

    goto :goto_9

    :cond_16
    sub-int/2addr v1, p2

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v1

    add-int/2addr v2, p3

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p2

    invoke-static {v2, p2}, Ljava/lang/Math;->min(II)I

    move-result p3

    :cond_17
    const-class p2, Lih2;

    invoke-interface {p1, v1, p3, p2}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Lih2;

    if-eqz p2, :cond_19

    array-length p4, p2

    if-lez p4, :cond_19

    array-length p4, p2

    move v2, v0

    :goto_8
    if-ge v2, p4, :cond_18

    aget-object v3, p2, v2

    invoke-interface {p1, v3}, Landroid/text/Spanned;->getSpanStart(Ljava/lang/Object;)I

    move-result v5

    invoke-interface {p1, v3}, Landroid/text/Spanned;->getSpanEnd(Ljava/lang/Object;)I

    move-result v3

    invoke-static {v5, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {v3, p3}, Ljava/lang/Math;->max(II)I

    move-result p3

    add-int/lit8 v2, v2, 0x1

    goto :goto_8

    :cond_18
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result p4

    invoke-static {p3, p4}, Ljava/lang/Math;->min(II)I

    move-result p3

    invoke-virtual {p0}, Landroid/view/inputmethod/InputConnectionWrapper;->beginBatchEdit()Z

    invoke-interface {p1, p2, p3}, Landroid/text/Editable;->delete(II)Landroid/text/Editable;

    invoke-virtual {p0}, Landroid/view/inputmethod/InputConnectionWrapper;->endBatchEdit()Z

    return v4

    :cond_19
    :goto_9
    return v0
.end method


# virtual methods
.method public a(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Ljava/io/Closeable;

    :try_start_0
    invoke-static {p1}, Laz;->a(Ljava/io/Closeable;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method

.method public b(I[BI)[B
    .locals 2

    new-array v0, p3, [B

    const/4 v1, 0x0

    invoke-static {p2, p1, v0, v1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method

.method public c(I)Landroid/media/MediaCodecInfo;
    .locals 0

    invoke-static {p1}, Landroid/media/MediaCodecList;->getCodecInfoAt(I)Landroid/media/MediaCodecInfo;

    move-result-object p1

    return-object p1
.end method

.method public configure(Lcom/google/firebase/encoders/config/EncoderConfig;)V
    .locals 2

    sget-object v0, Lnk;->a:Lnk;

    const-class v1, Lpn;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v1, LIk;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    sget-object v0, Lqk;->a:Lqk;

    const-class v1, LjS0;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v1, LQk;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    sget-object v0, Lok;->a:Lok;

    const-class v1, LQx;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v1, LJk;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    sget-object v0, Lmk;->a:Lmk;

    const-class v1, Lf8;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v1, LGk;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    sget-object v0, Lpk;->a:Lpk;

    const-class v1, LUR0;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v1, LPk;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    sget-object v0, Lrk;->a:Lrk;

    const-class v1, LP71;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    const-class v1, LSk;

    invoke-interface {p1, v1, v0}, Lcom/google/firebase/encoders/config/EncoderConfig;->registerEncoder(Ljava/lang/Class;Lcom/google/firebase/encoders/ObjectEncoder;)Lcom/google/firebase/encoders/config/EncoderConfig;

    return-void
.end method

.method public d()Lcom/facebook/react/bridge/WritableArray;
    .locals 2

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    const-string v1, "createArray(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public e(Ljava/lang/String;Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;)Z
    .locals 0

    const-string p3, "secure-playback"

    invoke-virtual {p3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const-string p1, "video/avc"

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public f(Ljava/lang/String;Landroid/media/MediaCodecInfo$CodecCapabilities;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public g()I
    .locals 1

    invoke-static {}, Landroid/media/MediaCodecList;->getCodecCount()I

    move-result v0

    return v0
.end method

.method public h(Ldx;LkS;)Z
    .locals 1

    const-string v0, "classDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, LA;->getAnnotations()LUd;

    move-result-object p1

    sget-object p2, Lqo1;->a:LRc0;

    invoke-interface {p1, p2}, LUd;->M(LRc0;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public i(Landroid/view/View;LQt2;Lfp2;)LQt2;
    .locals 5

    iget v0, p3, Lfp2;->d:I

    invoke-virtual {p2}, LQt2;->a()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p3, Lfp2;->d:I

    invoke-virtual {p1}, Landroid/view/View;->getLayoutDirection()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p2}, LQt2;->b()I

    move-result v0

    invoke-virtual {p2}, LQt2;->c()I

    move-result v2

    iget v3, p3, Lfp2;->a:I

    if-eqz v1, :cond_1

    move v4, v2

    goto :goto_1

    :cond_1
    move v4, v0

    :goto_1
    add-int/2addr v3, v4

    iput v3, p3, Lfp2;->a:I

    iget v4, p3, Lfp2;->c:I

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    move v0, v2

    :goto_2
    add-int/2addr v4, v0

    iput v4, p3, Lfp2;->c:I

    iget v0, p3, Lfp2;->b:I

    iget p3, p3, Lfp2;->d:I

    invoke-virtual {p1, v3, v0, v4, p3}, Landroid/view/View;->setPaddingRelative(IIII)V

    return-object p2
.end method

.method public j(LOw;I)J
    .locals 1

    iget-object p1, p1, LOw;->e:Ljava/lang/Object;

    check-cast p1, Le92;

    iget-object p1, p1, Le92;->a:LZ82;

    iget-object p1, p1, LZ82;->a:Lwd;

    iget-object p1, p1, Lwd;->b:Ljava/lang/String;

    invoke-static {p2, p1}, LCg2;->M(ILjava/lang/CharSequence;)I

    move-result v0

    invoke-static {p2, p1}, LCg2;->L(ILjava/lang/CharSequence;)I

    move-result p1

    invoke-static {v0, p1}, Lbv2;->g(II)J

    move-result-wide p1

    return-wide p1
.end method

.method public k(LJH1;LBg1;)LJH1;
    .locals 0

    return-object p1
.end method

.method public q(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iget v0, p0, LX81;->a:I

    packed-switch v0, :pswitch_data_0

    check-cast p1, [I

    if-eqz p1, :cond_0

    sget-object v0, LX81;->f:LX81;

    invoke-static {p1, v0}, LYI;->S([ILX81;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return-object p1

    :pswitch_0
    const/4 v0, 0x2

    invoke-static {v0, p1}, LY81;->p(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x15
        :pswitch_0
    .end packed-switch
.end method

.method public r()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public s(LCu1;Ljava/lang/String;LKU1;LKU1;)LtI0;
    .locals 1

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "flexibleId"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "lowerBound"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "upperBound"

    invoke-static {p4, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "This method should not be used."

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public w()Ljava/lang/Object;
    .locals 1

    new-instance v0, Ljava/util/TreeMap;

    invoke-direct {v0}, Ljava/util/TreeMap;-><init>()V

    return-object v0
.end method
