.class public final LVR;
.super LP;
.source "SourceFile"


# instance fields
.field public final synthetic c:I

.field public final d:LvR0;

.field public final synthetic e:LO;


# direct methods
.method public constructor <init>(LUK0;)V
    .locals 3

    const/4 v0, 0x1

    iput v0, p0, LVR;->c:I

    .line 1
    iput-object p1, p0, LVR;->e:LO;

    .line 2
    iget-object v0, p1, LUK0;->j:LTs;

    .line 3
    iget-object v1, v0, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    .line 4
    iget-object v1, v1, LsA0;->a:LV02;

    .line 5
    invoke-direct {p0, v1}, LP;-><init>(LV02;)V

    .line 6
    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    .line 7
    iget-object v0, v0, LsA0;->a:LV02;

    .line 8
    new-instance v1, LTK0;

    const/4 v2, 0x2

    invoke-direct {v1, p1, v2}, LTK0;-><init>(LUK0;I)V

    check-cast v0, LyR0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 9
    new-instance p1, LvR0;

    .line 10
    invoke-direct {p1, v0, v1}, LuR0;-><init>(LyR0;Lte0;)V

    .line 11
    iput-object p1, p0, LVR;->d:LvR0;

    return-void
.end method

.method public constructor <init>(LXR;)V
    .locals 3

    const/4 v0, 0x0

    iput v0, p0, LVR;->c:I

    .line 12
    iput-object p1, p0, LVR;->e:LO;

    .line 13
    iget-object v0, p1, LXR;->l:LBL0;

    .line 14
    iget-object v1, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    .line 15
    iget-object v1, v1, LMR;->a:Ljava/lang/Object;

    check-cast v1, LyR0;

    .line 16
    invoke-direct {p0, v1}, LP;-><init>(LV02;)V

    .line 17
    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    .line 18
    iget-object v0, v0, LMR;->a:Ljava/lang/Object;

    check-cast v0, LyR0;

    .line 19
    new-instance v1, LQR;

    const/4 v2, 0x6

    invoke-direct {v1, p1, v2}, LQR;-><init>(LXR;I)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 20
    new-instance p1, LvR0;

    .line 21
    invoke-direct {p1, v0, v1}, LuR0;-><init>(LyR0;Lte0;)V

    .line 22
    iput-object p1, p0, LVR;->d:LvR0;

    return-void
.end method


# virtual methods
.method public final c()Lzx;
    .locals 1

    iget v0, p0, LVR;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVR;->e:LO;

    check-cast v0, LUK0;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LVR;->e:LO;

    check-cast v0, LXR;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final d()Z
    .locals 1

    iget v0, p0, LVR;->c:I

    packed-switch v0, :pswitch_data_0

    const/4 v0, 0x1

    return v0

    :pswitch_0
    const/4 v0, 0x1

    return v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final f()Ljava/util/Collection;
    .locals 19

    move-object/from16 v0, p0

    iget v1, v0, LVR;->c:I

    iget-object v2, v0, LVR;->e:LO;

    const/16 v3, 0xa

    packed-switch v1, :pswitch_data_0

    check-cast v2, LUK0;

    iget-object v8, v2, LUK0;->j:LTs;

    iget-object v1, v2, LUK0;->h:LnF1;

    iget-object v1, v1, LnF1;->a:Ljava/lang/Class;

    const-class v5, Ljava/lang/Object;

    invoke-static {v1, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    const/4 v7, 0x2

    sget-object v12, Ls00;->a:Ls00;

    if-eqz v6, :cond_0

    move-object v5, v12

    goto :goto_2

    :cond_0
    new-instance v6, LEH0;

    invoke-direct {v6, v7}, LEH0;-><init>(I)V

    invoke-virtual {v1}, Ljava/lang/Class;->getGenericSuperclass()Ljava/lang/reflect/Type;

    move-result-object v9

    if-nez v9, :cond_1

    goto :goto_0

    :cond_1
    move-object v5, v9

    :goto_0
    invoke-virtual {v6, v5}, LEH0;->a(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/Class;->getGenericInterfaces()[Ljava/lang/reflect/Type;

    move-result-object v1

    invoke-virtual {v6, v1}, LEH0;->b(Ljava/lang/Object;)V

    iget-object v1, v6, LEH0;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v5

    new-array v5, v5, [Ljava/lang/reflect/Type;

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/reflect/Type;

    new-instance v9, LpF1;

    invoke-direct {v9, v6}, LpF1;-><init>(Ljava/lang/reflect/Type;)V

    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    :goto_2
    new-instance v1, Ljava/util/ArrayList;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v6

    invoke-direct {v1, v6}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v15, Ljava/util/ArrayList;

    const/4 v11, 0x0

    invoke-direct {v15, v11}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v6, v2, LUK0;->u:LSK0;

    sget-object v9, LKC0;->n:LRc0;

    const-string v10, "PURELY_IMPLEMENTS_ANNOTATION"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v9}, LSK0;->Q(LRc0;)LId;

    move-result-object v6

    const/4 v9, 0x1

    if-nez v6, :cond_4

    :cond_3
    :goto_3
    const/4 v4, 0x0

    goto/16 :goto_9

    :cond_4
    invoke-interface {v6}, LId;->a()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-static {v6}, Ltz;->k1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v6

    instance-of v10, v6, Lw12;

    if-eqz v10, :cond_5

    check-cast v6, Lw12;

    goto :goto_4

    :cond_5
    const/4 v6, 0x0

    :goto_4
    if-eqz v6, :cond_3

    iget-object v6, v6, LKD;->a:Ljava/lang/Object;

    check-cast v6, Ljava/lang/String;

    if-nez v6, :cond_6

    goto :goto_3

    :cond_6
    sget-object v10, Lc02;->a:Lc02;

    move v13, v11

    :goto_5
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v14

    if-ge v13, v14, :cond_d

    invoke-virtual {v6, v13}, Ljava/lang/String;->charAt(I)C

    move-result v14

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_a

    if-eq v4, v9, :cond_8

    if-ne v4, v7, :cond_7

    goto :goto_7

    :cond_7
    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_8
    const/16 v4, 0x2e

    if-ne v14, v4, :cond_9

    sget-object v4, Lc02;->c:Lc02;

    :goto_6
    move-object v10, v4

    goto :goto_8

    :cond_9
    invoke-static {v14}, Ljava/lang/Character;->isJavaIdentifierPart(C)Z

    move-result v4

    if-nez v4, :cond_c

    goto :goto_3

    :cond_a
    :goto_7
    invoke-static {v14}, Ljava/lang/Character;->isJavaIdentifierStart(C)Z

    move-result v4

    if-nez v4, :cond_b

    goto :goto_3

    :cond_b
    sget-object v4, Lc02;->b:Lc02;

    goto :goto_6

    :cond_c
    :goto_8
    add-int/lit8 v13, v13, 0x1

    goto :goto_5

    :cond_d
    sget-object v4, Lc02;->c:Lc02;

    if-eq v10, v4, :cond_3

    new-instance v4, LRc0;

    invoke-direct {v4, v6}, LRc0;-><init>(Ljava/lang/String;)V

    :goto_9
    if-eqz v4, :cond_e

    iget-object v6, v4, LRc0;->a:LSc0;

    invoke-virtual {v6}, LSc0;->c()Z

    move-result v6

    if-nez v6, :cond_e

    sget-object v6, LGZ1;->k:Lo41;

    invoke-virtual {v4, v6}, LRc0;->c(Lo41;)Z

    move-result v6

    if-eqz v6, :cond_e

    goto :goto_a

    :cond_e
    const/4 v4, 0x0

    :goto_a
    if-nez v4, :cond_10

    sget-object v6, LL50;->a:Ljava/util/LinkedHashMap;

    invoke-static {v2}, LIR;->g(LlM;)LRc0;

    move-result-object v6

    sget-object v7, LL50;->b:Ljava/util/Map;

    invoke-interface {v7, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRc0;

    if-nez v6, :cond_11

    :cond_f
    :goto_b
    const/4 v4, 0x0

    goto/16 :goto_f

    :cond_10
    move-object v6, v4

    :cond_11
    iget-object v7, v8, LTs;->b:Ljava/lang/Object;

    check-cast v7, LsA0;

    iget-object v7, v7, LsA0;->o:Ls11;

    sget-object v10, LT81;->h:LT81;

    sget v13, LIR;->a:I

    const-string v13, "<this>"

    invoke-static {v7, v13}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v13, v6, LRc0;->a:LSc0;

    invoke-virtual {v13}, LSc0;->c()Z

    invoke-virtual {v6}, LRc0;->b()LRc0;

    move-result-object v6

    invoke-interface {v7, v6}, Ls11;->L(LRc0;)Lck1;

    move-result-object v6

    check-cast v6, LBM0;

    iget-object v6, v6, LBM0;->h:LDM0;

    invoke-virtual {v13}, LSc0;->f()Lo41;

    move-result-object v7

    invoke-virtual {v6, v7, v10}, LDM0;->e(Lo41;LfU0;)Lzx;

    move-result-object v6

    instance-of v7, v6, Ldx;

    if-eqz v7, :cond_12

    check-cast v6, Ldx;

    goto :goto_c

    :cond_12
    const/4 v6, 0x0

    :goto_c
    if-nez v6, :cond_13

    goto :goto_b

    :cond_13
    invoke-interface {v6}, Lzx;->o()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    iget-object v10, v2, LUK0;->p:LVR;

    invoke-virtual {v10}, LVR;->getParameters()Ljava/util/List;

    move-result-object v10

    const-string v13, "getParameters(...)"

    invoke-static {v10, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v13

    if-ne v13, v7, :cond_14

    check-cast v10, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    invoke-static {v10, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v7

    invoke-direct {v4, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_d
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_16

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LEg2;

    new-instance v10, LIZ1;

    sget-object v13, LRl2;->c:LRl2;

    invoke-interface {v9}, Lzx;->h()LKU1;

    move-result-object v9

    invoke-direct {v10, v9, v13}, LIZ1;-><init>(LtI0;LRl2;)V

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_d

    :cond_14
    if-ne v13, v9, :cond_f

    if-le v7, v9, :cond_f

    if-nez v4, :cond_f

    new-instance v4, LIZ1;

    sget-object v13, LRl2;->c:LRl2;

    invoke-static {v10}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LEg2;

    invoke-interface {v10}, Lzx;->h()LKU1;

    move-result-object v10

    invoke-direct {v4, v10, v13}, LIZ1;-><init>(LtI0;LRl2;)V

    new-instance v10, LBx0;

    invoke-direct {v10, v9, v7, v9}, Lzx0;-><init>(III)V

    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v10, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v9

    invoke-direct {v7, v9}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v10}, Lzx0;->a()LAx0;

    move-result-object v9

    :goto_e
    iget-boolean v10, v9, LAx0;->c:Z

    if-eqz v10, :cond_15

    invoke-virtual {v9}, LAx0;->nextInt()I

    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_15
    move-object v4, v7

    :cond_16
    sget-object v7, Ldg2;->b:LhJ1;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, Ldg2;->c:Ldg2;

    invoke-static {v7, v6, v4}, Lje0;->P(Ldg2;Ldx;Ljava/util/List;)LKU1;

    move-result-object v4

    :goto_f
    invoke-interface {v5}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v17

    :goto_10
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1c

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v13, v5

    check-cast v13, LpF1;

    iget-object v5, v8, LTs;->e:Ljava/lang/Object;

    check-cast v5, LjU;

    sget-object v6, LSg2;->a:LSg2;

    const/4 v7, 0x7

    const/4 v14, 0x0

    invoke-static {v6, v11, v14, v7}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v6

    invoke-virtual {v5, v13, v6}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v16

    iget-object v5, v8, LTs;->b:Ljava/lang/Object;

    check-cast v5, LsA0;

    iget-object v5, v5, LsA0;->r:LTk1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v10, LZT1;

    sget-object v9, LMd;->e:LMd;

    move-object v6, v5

    move-object v5, v10

    const/4 v10, 0x1

    move-object v7, v6

    const/4 v6, 0x0

    move-object/from16 v18, v7

    const/4 v7, 0x0

    invoke-direct/range {v5 .. v10}, LZT1;-><init>(Lrd;ZLTs;LMd;Z)V

    move-object v6, v13

    const/4 v13, 0x0

    move-object v7, v14

    const/4 v14, 0x0

    move-object v10, v5

    move v5, v11

    move-object/from16 v11, v16

    move-object/from16 v9, v18

    move-object/from16 v16, v7

    invoke-virtual/range {v9 .. v14}, LTk1;->e(LZT1;LtI0;Ljava/util/List;Ltg2;Z)LtI0;

    move-result-object v7

    if-nez v7, :cond_17

    move-object v7, v11

    :cond_17
    invoke-virtual {v7}, LtI0;->r0()Lig2;

    move-result-object v9

    invoke-interface {v9}, Lig2;->c()Lzx;

    move-result-object v9

    instance-of v9, v9, Lz91;

    if-eqz v9, :cond_18

    invoke-virtual {v15, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_18
    invoke-virtual {v7}, LtI0;->r0()Lig2;

    move-result-object v6

    if-eqz v4, :cond_19

    invoke-virtual {v4}, LtI0;->r0()Lig2;

    move-result-object v14

    goto :goto_11

    :cond_19
    move-object/from16 v14, v16

    :goto_11
    invoke-static {v6, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1b

    :cond_1a
    :goto_12
    move v11, v5

    goto :goto_10

    :cond_1b
    invoke-static {v7}, LhI0;->y(LtI0;)Z

    move-result v6

    if-nez v6, :cond_1a

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_12

    :cond_1c
    const/16 v16, 0x0

    iget-object v5, v2, LUK0;->i:Ldx;

    if-eqz v5, :cond_1d

    invoke-static {v5, v2}, Lgw2;->n(Ldx;Ldx;)LJZ1;

    move-result-object v6

    new-instance v7, LQg2;

    invoke-direct {v7, v6}, LQg2;-><init>(LOg2;)V

    invoke-interface {v5}, Ldx;->h()LKU1;

    move-result-object v5

    sget-object v6, LRl2;->c:LRl2;

    invoke-virtual {v7, v5, v6}, LQg2;->i(LtI0;LRl2;)LtI0;

    move-result-object v5

    goto :goto_13

    :cond_1d
    move-object/from16 v5, v16

    :goto_13
    invoke-static {v1, v5}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    invoke-static {v1, v4}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_1f

    iget-object v4, v8, LTs;->b:Ljava/lang/Object;

    check-cast v4, LsA0;

    iget-object v4, v4, LsA0;->f:LO10;

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v15, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v5, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_14
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LMA0;

    const-string v7, "null cannot be cast to non-null type org.jetbrains.kotlin.load.java.structure.JavaClassifierType"

    invoke-static {v6, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, LpF1;

    iget-object v6, v6, LpF1;->a:Ljava/lang/reflect/Type;

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_1e
    invoke-interface {v4, v2, v5}, LO10;->a(Ldx;Ljava/util/ArrayList;)V

    :cond_1f
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_20

    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    :goto_15
    check-cast v1, Ljava/util/Collection;

    goto :goto_16

    :cond_20
    iget-object v1, v8, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->o:Ls11;

    invoke-interface {v1}, Ls11;->e()LhI0;

    move-result-object v1

    invoke-virtual {v1}, LhI0;->e()LKU1;

    move-result-object v1

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_15

    :goto_16
    return-object v1

    :pswitch_0
    const/16 v16, 0x0

    check-cast v2, LXR;

    iget-object v1, v2, LXR;->e:LUt1;

    iget-object v4, v2, LXR;->l:LBL0;

    iget-object v5, v4, LBL0;->d:Ljava/lang/Object;

    check-cast v5, LQU1;

    invoke-static {v1, v5}, Lpe0;->X(LUt1;LQU1;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v5, Ljava/util/ArrayList;

    invoke-static {v1, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_17
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_21

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LCu1;

    iget-object v7, v4, LBL0;->h:Ljava/lang/Object;

    check-cast v7, Lrg2;

    invoke-virtual {v7, v6}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_17

    :cond_21
    iget-object v1, v4, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->n:Ljava/lang/Object;

    check-cast v1, Lm6;

    invoke-interface {v1, v2}, Lm6;->a(Ldx;)Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, v5}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_22
    :goto_18
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_24

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LtI0;

    invoke-virtual {v7}, LtI0;->r0()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->c()Lzx;

    move-result-object v7

    instance-of v8, v7, Lz91;

    if-eqz v8, :cond_23

    move-object v14, v7

    check-cast v14, Lz91;

    goto :goto_19

    :cond_23
    move-object/from16 v14, v16

    :goto_19
    if-eqz v14, :cond_22

    invoke-virtual {v5, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_18

    :cond_24
    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_28

    iget-object v4, v4, LBL0;->a:Ljava/lang/Object;

    check-cast v4, LMR;

    iget-object v4, v4, LMR;->h:Ljava/lang/Object;

    check-cast v4, LO10;

    new-instance v6, Ljava/util/ArrayList;

    invoke-static {v5, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v6, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1a
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_27

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz91;

    invoke-static {v5}, LIR;->f(Lzx;)Lkx;

    move-result-object v7

    if-eqz v7, :cond_25

    invoke-virtual {v7}, Lkx;->a()LRc0;

    move-result-object v7

    if-eqz v7, :cond_25

    iget-object v7, v7, LRc0;->a:LSc0;

    iget-object v7, v7, LSc0;->a:Ljava/lang/String;

    if-nez v7, :cond_26

    :cond_25
    invoke-virtual {v5}, LO;->getName()Lo41;

    move-result-object v5

    invoke-virtual {v5}, Lo41;->b()Ljava/lang/String;

    move-result-object v7

    const-string v5, "asString(...)"

    invoke-static {v7, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_26
    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_27
    invoke-interface {v4, v2, v6}, LO10;->a(Ldx;Ljava/util/ArrayList;)V

    :cond_28
    invoke-static {v1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final getParameters()Ljava/util/List;
    .locals 1

    iget v0, p0, LVR;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVR;->d:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LVR;->d:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final h()LV81;
    .locals 1

    iget v0, p0, LVR;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVR;->e:LO;

    check-cast v0, LUK0;

    iget-object v0, v0, LUK0;->j:LTs;

    iget-object v0, v0, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->m:LV81;

    return-object v0

    :pswitch_0
    sget-object v0, LV81;->l:LV81;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final m()Ldx;
    .locals 1

    iget v0, p0, LVR;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVR;->e:LO;

    check-cast v0, LUK0;

    return-object v0

    :pswitch_0
    iget-object v0, p0, LVR;->e:LO;

    check-cast v0, LXR;

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    iget v0, p0, LVR;->c:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LVR;->e:LO;

    check-cast v0, LUK0;

    invoke-virtual {v0}, LO;->getName()Lo41;

    move-result-object v0

    invoke-virtual {v0}, Lo41;->b()Ljava/lang/String;

    move-result-object v0

    const-string v1, "asString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :pswitch_0
    iget-object v0, p0, LVR;->e:LO;

    check-cast v0, LXR;

    invoke-virtual {v0}, LO;->getName()Lo41;

    move-result-object v0

    iget-object v0, v0, Lo41;->a:Ljava/lang/String;

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
