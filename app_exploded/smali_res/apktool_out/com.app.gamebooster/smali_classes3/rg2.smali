.class public final Lrg2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LBL0;

.field public final b:Lrg2;

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:LwR0;

.field public final f:LwR0;

.field public final g:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LBL0;Lrg2;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const-string v0, "typeParameterProtos"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "debugName"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lrg2;->a:LBL0;

    iput-object p2, p0, Lrg2;->b:Lrg2;

    iput-object p4, p0, Lrg2;->c:Ljava/lang/String;

    iput-object p5, p0, Lrg2;->d:Ljava/lang/String;

    iget-object p1, p1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object p1, p1, LMR;->a:Ljava/lang/Object;

    check-cast p1, LyR0;

    new-instance p2, Lpg2;

    const/4 p4, 0x0

    invoke-direct {p2, p0, p4}, Lpg2;-><init>(Lrg2;I)V

    invoke-virtual {p1, p2}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p2

    iput-object p2, p0, Lrg2;->e:LwR0;

    new-instance p2, Lpg2;

    const/4 p4, 0x1

    invoke-direct {p2, p0, p4}, Lpg2;-><init>(Lrg2;I)V

    invoke-virtual {p1, p2}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, Lrg2;->f:LwR0;

    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    sget-object p1, Lt00;->a:Lt00;

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/util/LinkedHashMap;

    invoke-direct {p1}, Ljava/util/LinkedHashMap;-><init>()V

    check-cast p3, Ljava/lang/Iterable;

    invoke-interface {p3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 p3, 0x0

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_1

    add-int/lit8 p4, p3, 0x1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p5

    check-cast p5, LHu1;

    iget v0, p5, LHu1;->d:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v1, LmS;

    iget-object v2, p0, Lrg2;->a:LBL0;

    invoke-direct {v1, v2, p5, p3}, LmS;-><init>(LBL0;LHu1;I)V

    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move p3, p4

    goto :goto_0

    :cond_1
    :goto_1
    iput-object p1, p0, Lrg2;->g:Ljava/lang/Object;

    return-void
.end method

.method public static a(LKU1;LtI0;)LKU1;
    .locals 7

    invoke-static {p0}, LUv2;->E(LtI0;)LhI0;

    move-result-object v0

    invoke-virtual {p0}, LtI0;->getAnnotations()LUd;

    move-result-object v1

    invoke-static {p0}, LGa2;->Q(LtI0;)LtI0;

    move-result-object v2

    invoke-static {p0}, LGa2;->G(LtI0;)Ljava/util/List;

    move-result-object v3

    invoke-static {p0}, LGa2;->T(LtI0;)Ljava/util/List;

    move-result-object v4

    const/4 v5, 0x1

    invoke-static {v5, v4}, Ltz;->O0(ILjava/util/List;)Ljava/util/List;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    move-object v5, v4

    new-instance v4, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v5, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LIg2;

    invoke-virtual {v6}, LIg2;->b()LtI0;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 v6, 0x1

    move-object v5, p1

    invoke-static/range {v0 .. v6}, LGa2;->u(LhI0;LUd;LtI0;Ljava/util/List;Ljava/util/ArrayList;LtI0;Z)LKU1;

    move-result-object p1

    invoke-virtual {p0}, LtI0;->t0()Z

    move-result p0

    invoke-virtual {p1, p0}, LKU1;->z0(Z)LKU1;

    move-result-object p0

    return-object p0
.end method

.method public static final e(LCu1;Lrg2;)Ljava/util/ArrayList;
    .locals 2

    iget-object v0, p0, LCu1;->d:Ljava/util/List;

    const-string v1, "getArgumentList(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/util/Collection;

    iget-object v1, p1, Lrg2;->a:LBL0;

    iget-object v1, v1, LBL0;->d:Ljava/lang/Object;

    check-cast v1, LQU1;

    invoke-static {p0, v1}, Lpe0;->J(LCu1;LQU1;)LCu1;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-static {p0, p1}, Lrg2;->e(LCu1;Lrg2;)Ljava/util/ArrayList;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-nez p0, :cond_1

    sget-object p0, Ls00;->a:Ls00;

    :cond_1
    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0, v0}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p0

    return-object p0
.end method

.method public static f(Ljava/util/List;LUd;Lig2;LlM;)Ldg2;
    .locals 1

    check-cast p0, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/ArrayList;

    const/16 p3, 0xa

    invoke-static {p0, p3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p3

    invoke-direct {p2, p3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LsQ;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {p1}, LUd;->isEmpty()Z

    move-result p3

    if-eqz p3, :cond_0

    sget-object p3, Ldg2;->b:LhJ1;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p3, Ldg2;->c:Ldg2;

    goto :goto_1

    :cond_0
    sget-object p3, Ldg2;->b:LhJ1;

    new-instance v0, LXd;

    invoke-direct {v0, p1}, LXd;-><init>(LUd;)V

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LhJ1;->c(Ljava/util/List;)Ldg2;

    move-result-object p3

    :goto_1
    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {p2}, Luz;->u0(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object p0

    sget-object p1, Ldg2;->b:LhJ1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p0}, LhJ1;->c(Ljava/util/List;)Ldg2;

    move-result-object p0

    return-object p0
.end method

.method public static final h(Lrg2;LCu1;I)Ldx;
    .locals 3

    iget-object v0, p0, Lrg2;->a:LBL0;

    iget-object v1, v0, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    invoke-static {v1, p2}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object p2

    new-instance v1, Lpg2;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Lpg2;-><init>(Lrg2;I)V

    invoke-static {p1, v1}, LuQ1;->m0(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LpQ1;

    move-result-object p0

    sget-object p1, LOF1;->q:LOF1;

    invoke-static {p0, p1}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object p0

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, LPd2;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    move-object v1, p0

    check-cast v1, LOd2;

    invoke-virtual {v1}, LOd2;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v1}, LOd2;->next()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sget-object p0, Lqg2;->b:Lqg2;

    invoke-static {p2, p0}, LuQ1;->m0(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)LpQ1;

    move-result-object p0

    invoke-static {p0}, LuQ1;->g0(LpQ1;)I

    move-result p0

    :goto_1
    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v1, p0, :cond_1

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    iget-object p0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast p0, LMR;

    iget-object p0, p0, LMR;->l:Ljava/lang/Object;

    check-cast p0, LTs;

    invoke-virtual {p0, p2, p1}, LTs;->W(Lkx;Ljava/util/List;)Ldx;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final b()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lrg2;->g:Ljava/lang/Object;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final c(I)LEg2;
    .locals 2

    iget-object v0, p0, Lrg2;->g:Ljava/lang/Object;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEg2;

    if-nez v0, :cond_1

    iget-object v0, p0, Lrg2;->b:Lrg2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1}, Lrg2;->c(I)LEg2;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1

    :cond_1
    return-object v0
.end method

.method public final d(LCu1;Z)LKU1;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lrg2;->a:LBL0;

    iget-object v3, v2, LBL0;->d:Ljava/lang/Object;

    check-cast v3, LQU1;

    iget-object v4, v2, LBL0;->a:Ljava/lang/Object;

    check-cast v4, LMR;

    iget-object v5, v2, LBL0;->c:Ljava/lang/Object;

    check-cast v5, LlM;

    const-string v6, "proto"

    invoke-static {v1, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, LCu1;->n()Z

    move-result v6

    const/16 v7, 0x80

    if-eqz v6, :cond_0

    iget v6, v1, LCu1;->i:I

    iget-object v8, v2, LBL0;->b:Ljava/lang/Object;

    check-cast v8, Lq41;

    invoke-static {v8, v6}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object v6

    iget-boolean v6, v6, Lkx;->c:Z

    if-eqz v6, :cond_1

    iget-object v6, v2, LBL0;->a:Ljava/lang/Object;

    check-cast v6, LMR;

    iget-object v6, v6, LMR;->g:Ljava/lang/Object;

    check-cast v6, LwN;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_0
    iget v6, v1, LCu1;->c:I

    and-int/2addr v6, v7

    if-ne v6, v7, :cond_1

    iget v6, v1, LCu1;->l:I

    iget-object v8, v2, LBL0;->b:Ljava/lang/Object;

    check-cast v8, Lq41;

    invoke-static {v8, v6}, Lbv2;->u(Lq41;I)Lkx;

    move-result-object v6

    iget-boolean v6, v6, Lkx;->c:Z

    if-eqz v6, :cond_1

    iget-object v6, v2, LBL0;->a:Ljava/lang/Object;

    check-cast v6, LMR;

    iget-object v6, v6, LMR;->g:Ljava/lang/Object;

    check-cast v6, LwN;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    :goto_0
    invoke-virtual {v1}, LCu1;->n()Z

    move-result v6

    const-string v8, "getTypeConstructor(...)"

    const/4 v10, 0x0

    if-eqz v6, :cond_2

    iget v2, v1, LCu1;->i:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v6, v0, Lrg2;->e:LwR0;

    invoke-virtual {v6, v2}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lzx;

    if-nez v2, :cond_8

    iget v2, v1, LCu1;->i:I

    invoke-static {v0, v1, v2}, Lrg2;->h(Lrg2;LCu1;I)Ldx;

    move-result-object v2

    goto/16 :goto_2

    :cond_2
    iget v6, v1, LCu1;->c:I

    and-int/lit8 v11, v6, 0x20

    const/16 v12, 0x20

    if-ne v11, v12, :cond_3

    iget v2, v1, LCu1;->j:I

    invoke-virtual {v0, v2}, Lrg2;->c(I)LEg2;

    move-result-object v2

    if-nez v2, :cond_8

    sget-object v2, LX10;->a:LX10;

    sget-object v2, LW10;->o:LW10;

    iget v6, v1, LCu1;->j:I

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    iget-object v7, v0, Lrg2;->d:Ljava/lang/String;

    filled-new-array {v6, v7}, [Ljava/lang/String;

    move-result-object v6

    invoke-static {v2, v6}, LX10;->d(LW10;[Ljava/lang/String;)LV10;

    move-result-object v2

    goto/16 :goto_3

    :cond_3
    and-int/lit8 v11, v6, 0x40

    const/16 v12, 0x40

    if-ne v11, v12, :cond_7

    iget-object v2, v2, LBL0;->b:Ljava/lang/Object;

    check-cast v2, Lq41;

    iget v6, v1, LCu1;->k:I

    invoke-interface {v2, v6}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lrg2;->b()Ljava/util/List;

    move-result-object v6

    check-cast v6, Ljava/lang/Iterable;

    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_4
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    move-object v11, v7

    check-cast v11, LEg2;

    invoke-interface {v11}, LlM;->getName()Lo41;

    move-result-object v11

    invoke-virtual {v11}, Lo41;->b()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    goto :goto_1

    :cond_5
    const/4 v7, 0x0

    :goto_1
    move-object v6, v7

    check-cast v6, LEg2;

    if-nez v6, :cond_6

    sget-object v6, LX10;->a:LX10;

    sget-object v6, LW10;->p:LW10;

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v7

    filled-new-array {v2, v7}, [Ljava/lang/String;

    move-result-object v2

    invoke-static {v6, v2}, LX10;->d(LW10;[Ljava/lang/String;)LV10;

    move-result-object v2

    goto :goto_3

    :cond_6
    move-object v2, v6

    goto :goto_2

    :cond_7
    and-int/lit16 v2, v6, 0x80

    if-ne v2, v7, :cond_9

    iget v2, v1, LCu1;->l:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v6, v0, Lrg2;->f:LwR0;

    invoke-virtual {v6, v2}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lzx;

    if-nez v2, :cond_8

    iget v2, v1, LCu1;->l:I

    invoke-static {v0, v1, v2}, Lrg2;->h(Lrg2;LCu1;I)Ldx;

    move-result-object v2

    :cond_8
    :goto_2
    invoke-interface {v2}, Lzx;->o()Lig2;

    move-result-object v2

    invoke-static {v2, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_3

    :cond_9
    sget-object v2, LX10;->a:LX10;

    sget-object v2, LW10;->r:LW10;

    new-array v6, v10, [Ljava/lang/String;

    invoke-static {v2, v6}, LX10;->d(LW10;[Ljava/lang/String;)LV10;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Lig2;->c()Lzx;

    move-result-object v6

    invoke-static {v6}, LX10;->f(LlM;)Z

    move-result v6

    const/4 v7, 0x1

    if-eqz v6, :cond_a

    sget-object v1, LX10;->a:LX10;

    sget-object v1, LW10;->w:LW10;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v7}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Ljava/lang/String;

    sget-object v4, Ls00;->a:Ls00;

    invoke-static {v1, v4, v2, v3}, LX10;->e(LW10;Ljava/util/List;Lig2;[Ljava/lang/String;)LT10;

    move-result-object v1

    return-object v1

    :cond_a
    new-instance v6, LNR;

    iget-object v11, v4, LMR;->a:Ljava/lang/Object;

    check-cast v11, LyR0;

    new-instance v12, Ln2;

    const/16 v13, 0x12

    invoke-direct {v12, v13, v0, v1}, Ln2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-direct {v6, v11, v12}, LNR;-><init>(LV02;Lte0;)V

    iget-object v11, v4, LMR;->r:Ljava/lang/Object;

    check-cast v11, Ljava/util/List;

    invoke-static {v11, v6, v2, v5}, Lrg2;->f(Ljava/util/List;LUd;Lig2;LlM;)Ldg2;

    move-result-object v11

    invoke-static {v1, v0}, Lrg2;->e(LCu1;Lrg2;)Ljava/util/ArrayList;

    move-result-object v12

    new-instance v13, Ljava/util/ArrayList;

    const/16 v14, 0xa

    invoke-static {v12, v14}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v14

    invoke-direct {v13, v14}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v12}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v12

    move v14, v10

    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_13

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    add-int/lit8 v16, v14, 0x1

    if-ltz v14, :cond_12

    check-cast v15, LAu1;

    invoke-interface {v2}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v10

    const/16 v17, 0x0

    const-string v9, "getParameters(...)"

    invoke-static {v10, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v14, v10}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LEg2;

    iget-object v10, v15, LAu1;->c:Lzu1;

    sget-object v14, Lzu1;->e:Lzu1;

    if-ne v10, v14, :cond_c

    if-nez v9, :cond_b

    new-instance v9, LHZ1;

    iget-object v10, v4, LMR;->b:Ljava/lang/Object;

    check-cast v10, Ls11;

    invoke-interface {v10}, Ls11;->e()LhI0;

    move-result-object v10

    invoke-direct {v9, v10}, LHZ1;-><init>(LhI0;)V

    goto :goto_6

    :cond_b
    new-instance v10, LIZ1;

    invoke-direct {v10, v9}, LIZ1;-><init>(LEg2;)V

    move-object v9, v10

    goto :goto_6

    :cond_c
    const-string v9, "getProjection(...)"

    invoke-static {v10, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v9

    if-eqz v9, :cond_10

    if-eq v9, v7, :cond_f

    const/4 v14, 0x2

    if-eq v9, v14, :cond_e

    const/4 v1, 0x3

    if-eq v9, v1, :cond_d

    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_d
    new-instance v1, Ljava/lang/IllegalArgumentException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Only IN, OUT and INV are supported. Actual argument: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_e
    sget-object v9, LRl2;->c:LRl2;

    goto :goto_5

    :cond_f
    sget-object v9, LRl2;->e:LRl2;

    goto :goto_5

    :cond_10
    sget-object v9, LRl2;->d:LRl2;

    :goto_5
    invoke-static {v15, v3}, Lpe0;->Y(LAu1;LQU1;)LCu1;

    move-result-object v10

    if-nez v10, :cond_11

    new-instance v9, LIZ1;

    sget-object v10, LW10;->B:LW10;

    invoke-virtual {v15}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v14

    filled-new-array {v14}, [Ljava/lang/String;

    move-result-object v14

    invoke-static {v10, v14}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object v10

    invoke-direct {v9, v10}, LIZ1;-><init>(LtI0;)V

    goto :goto_6

    :cond_11
    new-instance v14, LIZ1;

    invoke-virtual {v0, v10}, Lrg2;->g(LCu1;)LtI0;

    move-result-object v10

    invoke-direct {v14, v10, v9}, LIZ1;-><init>(LtI0;LRl2;)V

    move-object v9, v14

    :goto_6
    invoke-virtual {v13, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v14, v16

    const/4 v10, 0x0

    goto/16 :goto_4

    :cond_12
    const/16 v17, 0x0

    invoke-static {}, LUv2;->p0()V

    throw v17

    :cond_13
    const/16 v17, 0x0

    invoke-static {v13}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    invoke-interface {v2}, Lig2;->c()Lzx;

    move-result-object v10

    if-eqz p2, :cond_17

    instance-of v12, v10, Lag2;

    if-eqz v12, :cond_17

    check-cast v10, Lag2;

    const-string v8, "<this>"

    invoke-static {v10, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v11, LZi1;

    const/16 v8, 0x8

    invoke-direct {v11, v8}, LZi1;-><init>(I)V

    move-object/from16 v12, v17

    invoke-static {v12, v10, v9}, La61;->D(LRQ1;Lag2;Ljava/util/List;)LRQ1;

    move-result-object v12

    sget-object v8, Ldg2;->b:LhJ1;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Ldg2;->c:Ldg2;

    const-string v8, "attributes"

    invoke-static {v13, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v15, 0x0

    const/16 v16, 0x1

    const/4 v14, 0x0

    invoke-virtual/range {v11 .. v16}, LZi1;->d(LRQ1;Ldg2;ZIZ)LKU1;

    move-result-object v8

    iget-object v4, v4, LMR;->r:Ljava/lang/Object;

    check-cast v4, Ljava/util/List;

    invoke-virtual {v8}, LtI0;->getAnnotations()LUd;

    move-result-object v9

    invoke-static {v6, v9}, Ltz;->d1(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_14

    sget-object v6, LW81;->c:LTd;

    goto :goto_7

    :cond_14
    new-instance v9, LWd;

    const/4 v10, 0x0

    invoke-direct {v9, v6, v10}, LWd;-><init>(Ljava/util/List;I)V

    move-object v6, v9

    :goto_7
    invoke-static {v4, v6, v2, v5}, Lrg2;->f(Ljava/util/List;LUd;Lig2;LlM;)Ldg2;

    move-result-object v2

    invoke-static {v8}, LUg2;->e(LtI0;)Z

    move-result v4

    if-nez v4, :cond_16

    iget-boolean v4, v1, LCu1;->e:Z

    if-eqz v4, :cond_15

    goto :goto_8

    :cond_15
    const/4 v7, 0x0

    :cond_16
    :goto_8
    invoke-virtual {v8, v7}, LKU1;->z0(Z)LKU1;

    move-result-object v4

    invoke-virtual {v4, v2}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object v2

    goto/16 :goto_10

    :cond_17
    move-object/from16 v12, v17

    sget-object v4, LT80;->a:LQ80;

    iget v6, v1, LCu1;->q:I

    invoke-virtual {v4, v6}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_25

    iget-boolean v4, v1, LCu1;->e:Z

    invoke-interface {v2}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v10

    sub-int/2addr v6, v10

    if-eqz v6, :cond_1a

    if-eq v6, v7, :cond_19

    :cond_18
    :goto_9
    move-object v4, v12

    goto/16 :goto_e

    :cond_19
    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v5

    sub-int/2addr v5, v7

    if-ltz v5, :cond_18

    invoke-interface {v2}, Lig2;->e()LhI0;

    move-result-object v6

    invoke-virtual {v6, v5}, LhI0;->w(I)Ldx;

    move-result-object v5

    invoke-interface {v5}, Lzx;->o()Lig2;

    move-result-object v5

    invoke-static {v5, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v11, v5, v9, v4}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v4

    goto/16 :goto_e

    :cond_1a
    invoke-static {v11, v2, v9, v4}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v4

    invoke-virtual {v4}, LtI0;->r0()Lig2;

    move-result-object v6

    invoke-interface {v6}, Lig2;->c()Lzx;

    move-result-object v6

    if-eqz v6, :cond_1b

    invoke-static {v6}, LGa2;->I(Lzx;)Lgf0;

    move-result-object v6

    goto :goto_a

    :cond_1b
    move-object v6, v12

    :goto_a
    sget-object v8, Lcf0;->c:Lcf0;

    invoke-static {v6, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_1c

    goto :goto_9

    :cond_1c
    invoke-static {v4}, LGa2;->T(LtI0;)Ljava/util/List;

    move-result-object v6

    invoke-static {v6}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LIg2;

    if-eqz v6, :cond_18

    invoke-virtual {v6}, LIg2;->b()LtI0;

    move-result-object v6

    if-nez v6, :cond_1d

    goto :goto_9

    :cond_1d
    invoke-virtual {v6}, LtI0;->r0()Lig2;

    move-result-object v8

    invoke-interface {v8}, Lig2;->c()Lzx;

    move-result-object v8

    if-eqz v8, :cond_1e

    invoke-static {v8}, LIR;->g(LlM;)LRc0;

    move-result-object v8

    goto :goto_b

    :cond_1e
    move-object v8, v12

    :goto_b
    invoke-virtual {v6}, LtI0;->l0()Ljava/util/List;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/List;->size()I

    move-result v10

    if-ne v10, v7, :cond_23

    sget-object v7, LGZ1;->g:LRc0;

    invoke-static {v8, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1f

    sget-object v7, Lsg2;->a:LRc0;

    invoke-static {v8, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_1f

    goto :goto_e

    :cond_1f
    invoke-virtual {v6}, LtI0;->l0()Ljava/util/List;

    move-result-object v6

    invoke-static {v6}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LIg2;

    invoke-virtual {v6}, LIg2;->b()LtI0;

    move-result-object v6

    const-string v7, "getType(...)"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v7, v5, Lkt;

    if-eqz v7, :cond_20

    check-cast v5, Lkt;

    goto :goto_c

    :cond_20
    move-object v5, v12

    :goto_c
    if-eqz v5, :cond_21

    invoke-static {v5}, LIR;->c(LnM;)LRc0;

    move-result-object v5

    goto :goto_d

    :cond_21
    move-object v5, v12

    :goto_d
    sget-object v7, LN32;->a:LRc0;

    invoke-static {v5, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_22

    invoke-static {v4, v6}, Lrg2;->a(LKU1;LtI0;)LKU1;

    move-result-object v4

    goto :goto_e

    :cond_22
    invoke-static {v4, v6}, Lrg2;->a(LKU1;LtI0;)LKU1;

    move-result-object v4

    :cond_23
    :goto_e
    if-nez v4, :cond_24

    sget-object v4, LX10;->a:LX10;

    sget-object v4, LW10;->q:LW10;

    const/4 v10, 0x0

    new-array v5, v10, [Ljava/lang/String;

    invoke-static {v4, v9, v2, v5}, LX10;->e(LW10;Ljava/util/List;Lig2;[Ljava/lang/String;)LT10;

    move-result-object v2

    goto :goto_10

    :cond_24
    :goto_f
    move-object v2, v4

    goto :goto_10

    :cond_25
    iget-boolean v4, v1, LCu1;->e:Z

    invoke-static {v11, v2, v9, v4}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object v2

    sget-object v4, LT80;->b:LQ80;

    iget v5, v1, LCu1;->q:I

    invoke-virtual {v4, v5}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_27

    invoke-static {v2, v7}, LTA1;->n(Llk2;Z)LzQ;

    move-result-object v4

    if-eqz v4, :cond_26

    goto :goto_f

    :cond_26
    new-instance v1, Ljava/lang/IllegalStateException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "null DefinitelyNotNullType for \'"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v2, 0x27

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_27
    :goto_10
    invoke-static {v1, v3}, Lpe0;->d(LCu1;LQU1;)LCu1;

    move-result-object v1

    if-eqz v1, :cond_28

    const/4 v10, 0x0

    invoke-virtual {v0, v1, v10}, Lrg2;->d(LCu1;Z)LKU1;

    move-result-object v1

    invoke-static {v2, v1}, LU51;->N(LKU1;LKU1;)LKU1;

    move-result-object v1

    return-object v1

    :cond_28
    return-object v2
.end method

.method public final g(LCu1;)LtI0;
    .locals 5

    const-string v0, "proto"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p1, LCu1;->c:I

    const/4 v1, 0x2

    and-int/2addr v0, v1

    const/4 v2, 0x1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, Lrg2;->a:LBL0;

    iget-object v1, v0, LBL0;->b:Ljava/lang/Object;

    check-cast v1, Lq41;

    iget v3, p1, LCu1;->f:I

    invoke-interface {v1, v3}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, p1, v2}, Lrg2;->d(LCu1;Z)LKU1;

    move-result-object v3

    iget-object v4, v0, LBL0;->d:Ljava/lang/Object;

    check-cast v4, LQU1;

    invoke-static {p1, v4}, Lpe0;->x(LCu1;LQU1;)LCu1;

    move-result-object v4

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, v4, v2}, Lrg2;->d(LCu1;Z)LKU1;

    move-result-object v2

    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->j:Ljava/lang/Object;

    check-cast v0, LX80;

    invoke-interface {v0, p1, v1, v3, v2}, LX80;->s(LCu1;Ljava/lang/String;LKU1;LKU1;)LtI0;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0, p1, v2}, Lrg2;->d(LCu1;Z)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lrg2;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lrg2;->b:Lrg2;

    if-nez v1, :cond_0

    const-string v1, ""

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, ". Child of "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, Lrg2;->c:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
