.class public final Lmy1;
.super LOg2;
.source "SourceFile"


# static fields
.field public static final c:LOA0;

.field public static final d:LOA0;


# instance fields
.field public final b:LHU1;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    sget-object v0, LSg2;->b:LSg2;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x5

    invoke-static {v0, v1, v2, v3}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v4

    sget-object v5, LPA0;->c:LPA0;

    const/4 v8, 0x0

    const/16 v9, 0x3d

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v4 .. v9}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object v4

    sput-object v4, Lmy1;->c:LOA0;

    invoke-static {v0, v1, v2, v3}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v5

    sget-object v6, LPA0;->b:LPA0;

    const/4 v9, 0x0

    const/16 v10, 0x3d

    const/4 v7, 0x0

    invoke-static/range {v5 .. v10}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object v0

    sput-object v0, Lmy1;->d:LOA0;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LTh1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LHU1;

    invoke-direct {v1, v0}, LHU1;-><init>(LTh1;)V

    iput-object v1, p0, Lmy1;->b:LHU1;

    return-void
.end method


# virtual methods
.method public final d(LtI0;)LIg2;
    .locals 7

    new-instance v0, LIZ1;

    new-instance v1, LOA0;

    sget-object v2, LSg2;->b:LSg2;

    const/4 v5, 0x0

    const/16 v6, 0x3e

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v1 .. v6}, LOA0;-><init>(LSg2;ZZLjava/util/Set;I)V

    invoke-virtual {p0, p1, v1}, Lmy1;->h(LtI0;LOA0;)LtI0;

    move-result-object p1

    invoke-direct {v0, p1}, LIZ1;-><init>(LtI0;)V

    return-object v0
.end method

.method public final g(LKU1;Ldx;LOA0;)Lkotlin/Pair;
    .locals 8

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :cond_0
    invoke-static {p1}, LhI0;->z(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, LtI0;->l0()Ljava/util/List;

    move-result-object p2

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LIg2;

    new-instance v0, LIZ1;

    invoke-virtual {p2}, LIg2;->a()LRl2;

    move-result-object v1

    invoke-virtual {p2}, LIg2;->b()LtI0;

    move-result-object p2

    const-string v2, "getType(...)"

    invoke-static {p2, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p2, p3}, Lmy1;->h(LtI0;LOA0;)LtI0;

    move-result-object p2

    invoke-direct {v0, p2, v1}, LIZ1;-><init>(LtI0;LRl2;)V

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-virtual {p1}, LtI0;->o0()Ldg2;

    move-result-object p3

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-virtual {p1}, LtI0;->t0()Z

    move-result p1

    invoke-static {p3, v0, p2, p1}, Lje0;->Q(Ldg2;Lig2;Ljava/util/List;Z)LKU1;

    move-result-object p1

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :cond_1
    invoke-static {p1}, Lpe0;->C(LtI0;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object p2, LW10;->n:LW10;

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, LX10;->c(LW10;[Ljava/lang/String;)LT10;

    move-result-object p1

    sget-object p2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :cond_2
    invoke-interface {p2, p0}, Ldx;->x(LOg2;)LaZ0;

    move-result-object v4

    const-string v0, "getMemberScope(...)"

    invoke-static {v4, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LtI0;->o0()Ldg2;

    move-result-object v0

    invoke-interface {p2}, Lzx;->o()Lig2;

    move-result-object v1

    const-string v2, "getTypeConstructor(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2}, Lzx;->o()Lig2;

    move-result-object v2

    invoke-interface {v2}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v2

    const-string v3, "getParameters(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    move-object v3, v2

    new-instance v2, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v3, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LEg2;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v6, p0, Lmy1;->b:LHU1;

    invoke-virtual {v6, v5, p3}, LHU1;->j(LEg2;LOA0;)LtI0;

    move-result-object v7

    invoke-static {v5, p3, v6, v7}, LTh1;->c(LEg2;LOA0;LHU1;LtI0;)LIg2;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-virtual {p1}, LtI0;->t0()Z

    move-result v3

    new-instance v5, LH;

    invoke-direct {v5, p2, p0, p1, p3}, LH;-><init>(Ldx;Lmy1;LKU1;LOA0;)V

    invoke-static/range {v0 .. v5}, Lje0;->S(Ldg2;Lig2;Ljava/util/List;ZLaZ0;Lkotlin/jvm/functions/Function1;)LKU1;

    move-result-object p1

    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3
.end method

.method public final h(LtI0;LOA0;)LtI0;
    .locals 7

    invoke-virtual {p1}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v1, v0, LEg2;

    if-eqz v1, :cond_0

    check-cast v0, LEg2;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    const/16 v6, 0x3b

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    move-object v1, p2

    invoke-static/range {v1 .. v6}, LOA0;->a(LOA0;LPA0;ZLjava/util/Set;LKU1;I)LOA0;

    move-result-object p1

    iget-object p2, p0, Lmy1;->b:LHU1;

    invoke-virtual {p2, v0, p1}, LHU1;->j(LEg2;LOA0;)LtI0;

    move-result-object p1

    invoke-virtual {p0, p1, v1}, Lmy1;->h(LtI0;LOA0;)LtI0;

    move-result-object p1

    return-object p1

    :cond_0
    instance-of p2, v0, Ldx;

    if-eqz p2, :cond_4

    invoke-static {p1}, LyB2;->c0(LtI0;)LKU1;

    move-result-object p2

    invoke-virtual {p2}, LtI0;->r0()Lig2;

    move-result-object p2

    invoke-interface {p2}, Lig2;->c()Lzx;

    move-result-object p2

    instance-of v1, p2, Ldx;

    if-eqz v1, :cond_3

    invoke-static {p1}, LyB2;->N(LtI0;)LKU1;

    move-result-object v1

    check-cast v0, Ldx;

    sget-object v2, Lmy1;->c:LOA0;

    invoke-virtual {p0, v1, v0, v2}, Lmy1;->g(LKU1;Ldx;LOA0;)Lkotlin/Pair;

    move-result-object v0

    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, LKU1;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    invoke-static {p1}, LyB2;->c0(LtI0;)LKU1;

    move-result-object p1

    check-cast p2, Ldx;

    sget-object v2, Lmy1;->d:LOA0;

    invoke-virtual {p0, p1, p2, v2}, Lmy1;->g(LKU1;Ldx;LOA0;)Lkotlin/Pair;

    move-result-object p1

    iget-object p2, p1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast p2, LKU1;

    iget-object p1, p1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez v0, :cond_2

    if-eqz p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {v1, p2}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object p1

    return-object p1

    :cond_2
    :goto_0
    new-instance p1, Lny1;

    invoke-direct {p1, v1, p2}, Lny1;-><init>(LKU1;LKU1;)V

    return-object p1

    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "For some reason declaration for upper bound is not a class but \""

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, "\" while for lower it\'s \""

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 p2, 0x22

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Unexpected declaration kind: "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
