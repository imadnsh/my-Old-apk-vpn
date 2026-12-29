.class public final LaE0;
.super Ljava/lang/Object;

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I

.field public final b:LcE0;


# direct methods
.method public synthetic constructor <init>(LcE0;I)V
    .locals 0

    iput p2, p0, LaE0;->a:I

    iput-object p1, p0, LaE0;->b:LcE0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 30

    move-object/from16 v0, p0

    iget v1, v0, LaE0;->a:I

    const/16 v2, 0xa

    const-string v3, "getValue(...)"

    iget-object v4, v0, LaE0;->b:LcE0;

    packed-switch v1, :pswitch_data_0

    iget-object v1, v4, LcE0;->o:LHF1;

    sget-object v2, LcE0;->q:[LqF0;

    const/16 v5, 0xd

    aget-object v5, v2, v5

    invoke-virtual {v1}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/Collection;

    iget-object v4, v4, LcE0;->p:LHF1;

    const/16 v5, 0xe

    aget-object v2, v2, v5

    invoke-virtual {v4}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/util/Collection;

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_0
    invoke-virtual {v4}, LcE0;->a()Ljava/util/Collection;

    move-result-object v1

    iget-object v4, v4, LcE0;->l:LHF1;

    sget-object v5, LcE0;->q:[LqF0;

    aget-object v2, v5, v2

    invoke-virtual {v4}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/util/Collection;

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_1
    iget-object v1, v4, LcE0;->l:LHF1;

    sget-object v5, LcE0;->q:[LqF0;

    aget-object v2, v5, v2

    invoke-virtual {v1}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/util/Collection;

    iget-object v2, v4, LcE0;->n:LHF1;

    const/16 v4, 0xc

    aget-object v4, v5, v4

    invoke-virtual {v2}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/util/Collection;

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_2
    invoke-virtual {v4}, LcE0;->a()Ljava/util/Collection;

    move-result-object v1

    iget-object v2, v4, LcE0;->m:LHF1;

    sget-object v4, LcE0;->q:[LqF0;

    const/16 v5, 0xb

    aget-object v4, v4, v5

    invoke-virtual {v2}, LHF1;->invoke()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/util/Collection;

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    return-object v1

    :pswitch_3
    invoke-virtual {v4}, LcE0;->b()Ldx;

    move-result-object v1

    instance-of v2, v1, LXR;

    if-eqz v2, :cond_0

    check-cast v1, LXR;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_3e

    iget-object v2, v1, LXR;->e:LUt1;

    iget-object v1, v1, LXR;->l:LBL0;

    iget-object v1, v1, LBL0;->b:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, Lq41;

    const-string v1, "<this>"

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "strings"

    invoke-static {v5, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LxH0;

    invoke-direct {v1}, LxH0;-><init>()V

    new-instance v4, LOk;

    new-instance v6, LQU1;

    iget-object v7, v2, LUt1;->F:LIu1;

    const-string v8, "getTypeTable(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v6, v7}, LQU1;-><init>(LIu1;)V

    sget-object v7, LBm2;->b:LBm2;

    iget-object v7, v2, LUt1;->H:LPu1;

    const-string v8, "getVersionRequirementTable(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v7}, LGa2;->t(LPu1;)LBm2;

    move-result-object v7

    const/4 v8, 0x0

    sget-object v9, Ls00;->a:Ls00;

    invoke-direct/range {v4 .. v9}, LOk;-><init>(Lq41;LQU1;LBm2;LOk;Ljava/util/List;)V

    iget-object v5, v2, LUt1;->g:Ljava/util/List;

    const-string v6, "getTypeParameterList(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v5}, LOk;->g(Ljava/util/List;)LOk;

    move-result-object v4

    iget-object v5, v4, LOk;->g:Ljava/lang/Object;

    check-cast v5, Ljava/util/List;

    iget-object v7, v4, LOk;->b:Ljava/lang/Object;

    check-cast v7, LQU1;

    iget v8, v2, LUt1;->d:I

    iput v8, v1, LxH0;->a:I

    iget v8, v2, LUt1;->e:I

    iget-object v9, v4, LOk;->a:Ljava/lang/Object;

    check-cast v9, Lq41;

    invoke-static {v9, v8}, LIK1;->c0(Lq41;I)Ljava/lang/String;

    move-result-object v8

    const-string v10, "<set-?>"

    invoke-static {v8, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v8, v1, LxH0;->b:Ljava/lang/String;

    iget-object v8, v2, LUt1;->g:Ljava/util/List;

    invoke-static {v8, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ljava/lang/Iterable;

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LHu1;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v10, v4}, LH02;->a0(LHu1;LOk;)LQz0;

    move-result-object v10

    iget-object v11, v1, LxH0;->c:Ljava/util/ArrayList;

    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    invoke-static {v2, v7}, Lpe0;->X(LUt1;LQU1;)Ljava/util/List;

    move-result-object v8

    check-cast v8, Ljava/lang/Iterable;

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_2
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LCu1;

    invoke-static {v10, v4}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v10

    iget-object v11, v1, LxH0;->d:Ljava/util/ArrayList;

    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    iget-object v8, v2, LUt1;->p:Ljava/util/List;

    const-string v10, "getConstructorList(...)"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ljava/lang/Iterable;

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    const-string v11, "descriptor"

    const-string v12, "name"

    const-string v13, "getValueParameterList(...)"

    const-string v14, "getAnnotationList(...)"

    const-string v15, "type"

    const-string v3, "getVersionRequirementList(...)"

    if-eqz v10, :cond_8

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LXt1;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v0, LCH0;

    move-object/from16 v16, v5

    iget v5, v10, LXt1;->d:I

    invoke-direct {v0, v5}, LCH0;-><init>(I)V

    iget-object v5, v10, LXt1;->e:Ljava/util/List;

    invoke-static {v5, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_4
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LKu1;

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v13, v4}, LH02;->b0(LKu1;LOk;)LWH0;

    move-result-object v13

    move-object/from16 v17, v5

    iget-object v5, v0, LCH0;->b:Ljava/util/ArrayList;

    invoke-virtual {v5, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v5, v17

    goto :goto_4

    :cond_3
    iget-object v5, v10, LXt1;->f:Ljava/util/List;

    invoke-static {v5, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static {v5, v4}, LH02;->R(ILOk;)LyQ;

    move-result-object v5

    iget-object v13, v0, LCH0;->c:Ljava/util/ArrayList;

    invoke-virtual {v13, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_4
    move-object/from16 v5, v16

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_6
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_7

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lg01;

    check-cast v5, LjD0;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LZC0;->a:LKH0;

    invoke-static {v5, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v13, v0, LCH0;->e:Ljava/util/ArrayList;

    invoke-static {v13, v5}, LY51;->Q(Ljava/util/Collection;LKH0;)LJH0;

    move-result-object v5

    check-cast v5, LDH0;

    check-cast v5, LZC0;

    iget-object v5, v10, LXt1;->h:Ljava/util/List;

    invoke-static {v5, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_7
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LRt1;

    invoke-static {v13}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v13, v9}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v13

    move-object/from16 v17, v3

    iget-object v3, v0, LCH0;->d:Ljava/util/ArrayList;

    invoke-virtual {v3, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v3, v17

    goto :goto_7

    :cond_5
    move-object/from16 v17, v3

    sget-object v3, LFD0;->a:LX40;

    invoke-static {v10, v9, v7}, LFD0;->a(LXt1;Lq41;LQU1;)LiD0;

    move-result-object v3

    if-eqz v3, :cond_6

    iget-object v5, v3, LiD0;->f:Ljava/lang/String;

    iget-object v3, v3, LiD0;->g:Ljava/lang/String;

    invoke-static {v5, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_6
    move-object/from16 v3, v17

    goto :goto_6

    :cond_7
    iget-object v3, v1, LxH0;->h:Ljava/util/ArrayList;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, p0

    move-object/from16 v5, v16

    goto/16 :goto_3

    :cond_8
    move-object/from16 v16, v5

    iget-object v0, v2, LUt1;->q:Ljava/util/List;

    const-string v5, "getFunctionList(...)"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v5, v2, LUt1;->r:Ljava/util/List;

    const-string v8, "getPropertyList(...)"

    invoke-static {v5, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v10, v2, LUt1;->s:Ljava/util/List;

    move-object/from16 v17, v0

    const-string v0, "getTypeAliasList(...)"

    invoke-static {v10, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v0, v17

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    move-object/from16 v18, v0

    const/16 v19, 0x4

    if-eqz v17, :cond_21

    invoke-interface/range {v18 .. v18}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    move-object/from16 v0, v17

    check-cast v0, Lku1;

    move-object/from16 v17, v5

    new-instance v5, LMH0;

    move-object/from16 v21, v10

    iget v10, v0, Lku1;->d:I

    move-object/from16 v22, v8

    iget v8, v0, Lku1;->f:I

    invoke-interface {v9, v8}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v5, v10, v8}, LMH0;-><init>(ILjava/lang/String;)V

    iget-object v8, v0, Lku1;->i:Ljava/util/List;

    invoke-static {v8, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v8}, LOk;->g(Ljava/util/List;)LOk;

    move-result-object v8

    iget-object v10, v8, LOk;->b:Ljava/lang/Object;

    check-cast v10, LQU1;

    move-object/from16 v23, v7

    iget-object v7, v0, Lku1;->i:Ljava/util/List;

    invoke-static {v7, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Ljava/lang/Iterable;

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_9
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v24

    if-eqz v24, :cond_9

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v24

    move-object/from16 v25, v7

    move-object/from16 v7, v24

    check-cast v7, LHu1;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v7, v8}, LH02;->a0(LHu1;LOk;)LQz0;

    move-result-object v7

    move-object/from16 v24, v2

    iget-object v2, v5, LMH0;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, v24

    move-object/from16 v7, v25

    goto :goto_9

    :cond_9
    move-object/from16 v24, v2

    invoke-static {v0, v10}, Lpe0;->L(Lku1;LQU1;)LCu1;

    move-result-object v2

    if-eqz v2, :cond_a

    invoke-static {v2, v8}, LH02;->Z(LCu1;LOk;)LRH0;

    :cond_a
    invoke-static {v0, v10}, Lpe0;->k(Lku1;LQU1;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_a
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LCu1;

    invoke-static {v7, v8}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v7

    move-object/from16 v25, v2

    iget-object v2, v5, LMH0;->d:Ljava/util/ArrayList;

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, v25

    goto :goto_a

    :cond_b
    iget-object v2, v0, Lku1;->p:Ljava/util/List;

    invoke-static {v2, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LKu1;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v7, v8}, LH02;->b0(LKu1;LOk;)LWH0;

    move-result-object v7

    move-object/from16 v25, v2

    iget-object v2, v5, LMH0;->e:Ljava/util/ArrayList;

    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v2, v25

    goto :goto_b

    :cond_c
    invoke-static {v0, v10}, Lpe0;->S(Lku1;LQU1;)LCu1;

    move-result-object v2

    invoke-static {v2, v8}, LH02;->Z(LCu1;LOk;)LRH0;

    iget v2, v0, Lku1;->c:I

    const/16 v7, 0x100

    and-int/2addr v2, v7

    if-ne v2, v7, :cond_1a

    iget-object v2, v0, Lku1;->s:LZt1;

    const-string v7, "getContract(...)"

    invoke-static {v2, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v7, Ljava/util/ArrayList;

    move-object/from16 v25, v13

    const/4 v13, 0x1

    invoke-direct {v7, v13}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v2, v2, LZt1;->b:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v20

    if-eqz v20, :cond_19

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v20

    move/from16 v26, v13

    move-object/from16 v13, v20

    check-cast v13, Ldu1;

    move-object/from16 v27, v2

    iget v2, v13, Ldu1;->b:I

    and-int/lit8 v2, v2, 0x1

    move-object/from16 v28, v6

    move/from16 v6, v26

    if-ne v2, v6, :cond_18

    iget-object v2, v13, Ldu1;->c:Lbu1;

    const-string v6, "Required value was null."

    if-eqz v2, :cond_17

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    move-object/from16 v26, v9

    const/4 v9, 0x2

    if-eqz v2, :cond_f

    move-object/from16 v29, v4

    const/4 v4, 0x1

    if-eq v2, v4, :cond_e

    if-ne v2, v9, :cond_d

    sget-object v2, LHH0;->c:LHH0;

    goto :goto_d

    :cond_d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_e
    sget-object v2, LHH0;->b:LHH0;

    goto :goto_d

    :cond_f
    move-object/from16 v29, v4

    sget-object v2, LHH0;->a:LHH0;

    :goto_d
    iget v4, v13, Ldu1;->b:I

    and-int/lit8 v4, v4, 0x4

    move/from16 v9, v19

    if-ne v4, v9, :cond_14

    iget-object v4, v13, Ldu1;->f:Lcu1;

    if-eqz v4, :cond_13

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_12

    const/4 v6, 0x1

    if-eq v4, v6, :cond_11

    const/4 v6, 0x2

    if-ne v4, v6, :cond_10

    sget-object v4, LGH0;->a:[LGH0;

    goto :goto_e

    :cond_10
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_11
    sget-object v4, LGH0;->a:[LGH0;

    goto :goto_e

    :cond_12
    sget-object v4, LGH0;->a:[LGH0;

    goto :goto_e

    :cond_13
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_14
    :goto_e
    new-instance v4, LEH0;

    invoke-direct {v4, v2}, LEH0;-><init>(LHH0;)V

    iget-object v2, v13, Ldu1;->d:Ljava/util/List;

    const-string v6, "getEffectConstructorArgumentList(...)"

    invoke-static {v2, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_f
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_15

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Liu1;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6, v8}, LH02;->X(Liu1;LOk;)LFH0;

    move-result-object v6

    iget-object v9, v4, LEH0;->a:Ljava/util/ArrayList;

    invoke-virtual {v9, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_15
    iget v2, v13, Ldu1;->b:I

    const/4 v6, 0x2

    and-int/2addr v2, v6

    if-ne v2, v6, :cond_16

    iget-object v2, v13, Ldu1;->e:Liu1;

    const-string v6, "getConclusionOfConditionalEffect(...)"

    invoke-static {v2, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v8}, LH02;->X(Liu1;LOk;)LFH0;

    :cond_16
    invoke-virtual {v7, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v9, v26

    move-object/from16 v2, v27

    move-object/from16 v6, v28

    move-object/from16 v4, v29

    const/4 v13, 0x1

    :goto_10
    const/16 v19, 0x4

    goto/16 :goto_c

    :cond_17
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v6}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_18
    move v13, v6

    move-object/from16 v2, v27

    move-object/from16 v6, v28

    goto :goto_10

    :cond_19
    :goto_11
    move-object/from16 v29, v4

    move-object/from16 v28, v6

    move-object/from16 v26, v9

    goto :goto_12

    :cond_1a
    move-object/from16 v25, v13

    goto :goto_11

    :goto_12
    iget-object v2, v0, Lku1;->r:Ljava/util/List;

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_13
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1b

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    invoke-static {v4, v8}, LH02;->R(ILOk;)LyQ;

    move-result-object v4

    iget-object v6, v5, LMH0;->f:Ljava/util/ArrayList;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_13

    :cond_1b
    iget-object v2, v8, LOk;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1c
    :goto_14
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_20

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg01;

    check-cast v4, LjD0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v8, LOk;->a:Ljava/lang/Object;

    check-cast v4, Lq41;

    sget-object v6, LbD0;->a:LKH0;

    invoke-static {v6, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, v5, LMH0;->h:Ljava/util/ArrayList;

    invoke-static {v7, v6}, LY51;->Q(Ljava/util/Collection;LKH0;)LJH0;

    move-result-object v6

    check-cast v6, LNH0;

    check-cast v6, LbD0;

    iget-object v6, v0, Lku1;->u:Ljava/util/List;

    invoke-static {v6, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_15
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1d

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LRt1;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v7, v4}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v7

    iget-object v9, v5, LMH0;->g:Ljava/util/ArrayList;

    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_15

    :cond_1d
    iget-object v6, v0, Lku1;->v:Ljava/util/List;

    const-string v7, "getExtensionReceiverAnnotationList(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_16
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1e

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LRt1;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v7, v4}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v7

    iget-object v9, v5, LMH0;->c:Ljava/util/ArrayList;

    invoke-virtual {v9, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_16

    :cond_1e
    sget-object v6, LFD0;->a:LX40;

    invoke-static {v0, v4, v10}, LFD0;->c(Lku1;Lq41;LQU1;)LiD0;

    move-result-object v6

    if-eqz v6, :cond_1f

    iget-object v7, v6, LiD0;->f:Ljava/lang/String;

    iget-object v6, v6, LiD0;->g:Ljava/lang/String;

    invoke-static {v7, v12}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_1f
    sget-object v6, LED0;->c:LRf0;

    const-string v7, "lambdaClassOriginName"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0, v6}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    if-eqz v6, :cond_1c

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    invoke-interface {v4, v6}, Lq41;->getString(I)Ljava/lang/String;

    goto/16 :goto_14

    :cond_20
    iget-object v0, v1, LxH0;->e:Ljava/util/ArrayList;

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v5, v17

    move-object/from16 v0, v18

    move-object/from16 v10, v21

    move-object/from16 v8, v22

    move-object/from16 v7, v23

    move-object/from16 v2, v24

    move-object/from16 v13, v25

    move-object/from16 v9, v26

    move-object/from16 v6, v28

    move-object/from16 v4, v29

    goto/16 :goto_8

    :cond_21
    move-object/from16 v24, v2

    move-object/from16 v29, v4

    move-object/from16 v17, v5

    move-object/from16 v28, v6

    move-object/from16 v23, v7

    move-object/from16 v22, v8

    move-object/from16 v26, v9

    move-object/from16 v21, v10

    move-object/from16 v5, v17

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_17
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_22

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsu1;

    move-object/from16 v4, v29

    invoke-static {v2, v4}, LH02;->Y(Lsu1;LOk;)LOH0;

    move-result-object v2

    iget-object v5, v1, LxH0;->f:Ljava/util/ArrayList;

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_17

    :cond_22
    move-object/from16 v4, v29

    move-object/from16 v10, v21

    check-cast v10, Ljava/lang/Iterable;

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_18
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_27

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LEu1;

    new-instance v5, LSH0;

    iget v6, v2, LEu1;->d:I

    iget v7, v2, LEu1;->e:I

    move-object/from16 v9, v26

    invoke-interface {v9, v7}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v5, v6, v7}, LSH0;-><init>(ILjava/lang/String;)V

    iget-object v6, v2, LEu1;->f:Ljava/util/List;

    move-object/from16 v7, v28

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4, v6}, LOk;->g(Ljava/util/List;)LOk;

    move-result-object v6

    iget-object v8, v6, LOk;->b:Ljava/lang/Object;

    check-cast v8, LQU1;

    iget-object v10, v2, LEu1;->f:Ljava/util/List;

    invoke-static {v10, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v10, Ljava/lang/Iterable;

    invoke-interface {v10}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_19
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_23

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LHu1;

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v11, v6}, LH02;->a0(LHu1;LOk;)LQz0;

    move-result-object v11

    iget-object v12, v5, LSH0;->b:Ljava/util/ArrayList;

    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_19

    :cond_23
    invoke-static {v2, v8}, Lpe0;->b0(LEu1;LQU1;)LCu1;

    move-result-object v10

    invoke-static {v10, v6}, LH02;->Z(LCu1;LOk;)LRH0;

    invoke-static {v2, v8}, Lpe0;->w(LEu1;LQU1;)LCu1;

    move-result-object v8

    invoke-static {v8, v6}, LH02;->Z(LCu1;LOk;)LRH0;

    iget-object v8, v2, LEu1;->k:Ljava/util/List;

    invoke-static {v8, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, Ljava/lang/Iterable;

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_1a
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_24

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LRt1;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v11, v6, LOk;->a:Ljava/lang/Object;

    check-cast v11, Lq41;

    invoke-static {v10, v11}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v10

    iget-object v11, v5, LSH0;->c:Ljava/util/ArrayList;

    invoke-virtual {v11, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1a

    :cond_24
    iget-object v2, v2, LEu1;->l:Ljava/util/List;

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1b
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_25

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    invoke-static {v8, v6}, LH02;->R(ILOk;)LyQ;

    move-result-object v8

    iget-object v10, v5, LSH0;->d:Ljava/util/ArrayList;

    invoke-virtual {v10, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1b

    :cond_25
    iget-object v2, v6, LOk;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1c
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_26

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lg01;

    check-cast v6, LjD0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1c

    :cond_26
    iget-object v2, v1, LxH0;->g:Ljava/util/ArrayList;

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v28, v7

    move-object/from16 v26, v9

    goto/16 :goto_18

    :cond_27
    move-object/from16 v2, v24

    move-object/from16 v9, v26

    iget v0, v2, LUt1;->c:I

    const/4 v5, 0x4

    and-int/2addr v0, v5

    if-ne v0, v5, :cond_28

    iget v0, v2, LUt1;->f:I

    invoke-interface {v9, v0}, Lq41;->getString(I)Ljava/lang/String;

    :cond_28
    iget-object v0, v2, LUt1;->k:Ljava/util/List;

    const-string v5, "getNestedClassNameList(...)"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_29

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-interface {v9, v5}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v5

    iget-object v6, v1, LxH0;->i:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1d

    :cond_29
    iget-object v0, v2, LUt1;->t:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const/4 v13, 0x0

    if-eqz v5, :cond_2d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lfu1;

    iget v6, v5, Lfu1;->c:I

    const/4 v7, 0x1

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_2c

    iget v6, v5, Lfu1;->d:I

    invoke-interface {v9, v6}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v6

    iget-object v8, v1, LxH0;->j:Ljava/util/ArrayList;

    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v6, LIH0;

    iget v8, v5, Lfu1;->d:I

    invoke-interface {v9, v8}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v8

    invoke-direct {v6, v8, v13}, LIH0;-><init>(Ljava/lang/String;I)V

    move-object/from16 v8, v16

    check-cast v8, Ljava/lang/Iterable;

    invoke-interface {v8}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_2a
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2b

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lg01;

    check-cast v10, LjD0;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v10, v5, Lfu1;->e:Ljava/util/List;

    invoke-interface {v10}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v10

    :goto_1f
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_2a

    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LRt1;

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v11, v9}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v11

    iget-object v12, v6, LIH0;->c:Ljava/util/ArrayList;

    invoke-virtual {v12, v11}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1f

    :cond_2b
    iget-object v5, v1, LxH0;->k:Ljava/util/ArrayList;

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1e

    :cond_2c
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;

    const-string v1, "No name for EnumEntry"

    invoke-direct {v0, v1}, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2d
    const/4 v7, 0x1

    iget-object v0, v2, LUt1;->u:Ljava/util/List;

    const-string v5, "getSealedSubclassFqNameList(...)"

    invoke-static {v0, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_20
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-static {v9, v5}, LIK1;->c0(Lq41;I)Ljava/lang/String;

    move-result-object v5

    iget-object v6, v1, LxH0;->l:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_20

    :cond_2e
    iget v0, v2, LUt1;->c:I

    const/16 v5, 0x8

    and-int/2addr v0, v5

    if-ne v0, v5, :cond_2f

    iget v0, v2, LUt1;->w:I

    invoke-interface {v9, v0}, Lq41;->getString(I)Ljava/lang/String;

    :cond_2f
    move-object/from16 v0, v23

    invoke-static {v2, v0}, Lpe0;->B(LUt1;LQU1;)LCu1;

    move-result-object v6

    if-eqz v6, :cond_30

    move-object v5, v6

    goto :goto_24

    :cond_30
    iget v6, v2, LUt1;->c:I

    and-int/2addr v6, v5

    if-ne v6, v5, :cond_35

    iget-object v5, v2, LUt1;->r:Ljava/util/List;

    move-object/from16 v6, v22

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v6, 0x0

    :cond_31
    :goto_21
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_33

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    move-object v10, v8

    check-cast v10, Lsu1;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v10, v0}, Lpe0;->M(Lsu1;LQU1;)LCu1;

    move-result-object v11

    if-nez v11, :cond_31

    iget v10, v10, Lsu1;->f:I

    invoke-interface {v9, v10}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v10

    iget v11, v2, LUt1;->w:I

    invoke-interface {v9, v11}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_31

    if-eqz v13, :cond_32

    :goto_22
    const/4 v6, 0x0

    goto :goto_23

    :cond_32
    move v13, v7

    move-object v6, v8

    goto :goto_21

    :cond_33
    if-nez v13, :cond_34

    goto :goto_22

    :cond_34
    :goto_23
    check-cast v6, Lsu1;

    if-eqz v6, :cond_35

    invoke-static {v6, v0}, Lpe0;->T(Lsu1;LQU1;)LCu1;

    move-result-object v5

    goto :goto_24

    :cond_35
    const/4 v5, 0x0

    :goto_24
    if-eqz v5, :cond_36

    invoke-static {v5, v4}, LH02;->Z(LCu1;LOk;)LRH0;

    :cond_36
    invoke-static {v2, v0}, Lpe0;->j(LUt1;LQU1;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_25
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_37

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LCu1;

    invoke-static {v5, v4}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v5

    iget-object v6, v1, LxH0;->n:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_25

    :cond_37
    iget-object v0, v2, LUt1;->G:Ljava/util/List;

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_26
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_38

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v3, v4}, LH02;->R(ILOk;)LyQ;

    move-result-object v3

    iget-object v5, v1, LxH0;->o:Ljava/util/ArrayList;

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_26

    :cond_38
    move-object/from16 v5, v16

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_27
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg01;

    check-cast v3, LjD0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LXC0;->b:LKH0;

    invoke-static {v3, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v5, v1, LxH0;->p:Ljava/util/ArrayList;

    invoke-static {v5, v3}, LY51;->Q(Ljava/util/Collection;LKH0;)LJH0;

    move-result-object v3

    check-cast v3, LyH0;

    check-cast v3, LXC0;

    iget-object v5, v2, LUt1;->E:Ljava/util/List;

    invoke-static {v5, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_28
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_39

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRt1;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6, v9}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v6

    iget-object v7, v1, LxH0;->m:Ljava/util/ArrayList;

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_28

    :cond_39
    sget-object v5, LED0;->k:LRf0;

    const-string v6, "anonymousObjectOriginName"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v5}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Integer;

    if-eqz v5, :cond_3a

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    invoke-interface {v9, v5}, Lq41;->getString(I)Ljava/lang/String;

    :cond_3a
    sget-object v5, LED0;->j:LRf0;

    invoke-virtual {v2, v5}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_29
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3b

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lsu1;

    iget-object v7, v3, LXC0;->a:Ljava/util/ArrayList;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6, v4}, LH02;->Y(Lsu1;LOk;)LOH0;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_29

    :cond_3b
    sget-object v3, LED0;->i:LRf0;

    const-string v5, "classModuleName"

    invoke-static {v3, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-eqz v3, :cond_3c

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    invoke-interface {v9, v3}, Lq41;->getString(I)Ljava/lang/String;

    :cond_3c
    sget-object v3, LED0;->l:LRf0;

    const-string v5, "jvmClassFlags"

    invoke-static {v3, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, v3}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    goto/16 :goto_27

    :cond_3d
    move-object v3, v1

    goto :goto_2a

    :cond_3e
    const/4 v3, 0x0

    :goto_2a
    return-object v3

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
