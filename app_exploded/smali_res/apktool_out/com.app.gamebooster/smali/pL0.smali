.class public final LpL0;
.super Lg1;
.source "SourceFile"


# instance fields
.field public final l:LTs;

.field public final m:LBF1;


# direct methods
.method public constructor <init>(LTs;LBF1;ILnM;)V
    .locals 10

    const-string v0, "javaTypeParameter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p1, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v2, v0, LsA0;->a:LV02;

    new-instance v4, LSK0;

    const/4 v1, 0x0

    invoke-direct {v4, p1, p2, v1}, LSK0;-><init>(LTs;LbA0;Z)V

    iget-object v1, p2, LBF1;->a:Ljava/lang/reflect/TypeVariable;

    invoke-interface {v1}, Ljava/lang/reflect/TypeVariable;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v5

    sget-object v6, LRl2;->c:LRl2;

    const/4 v7, 0x0

    iget-object v9, v0, LsA0;->m:LV81;

    move-object v1, p0

    move v8, p3

    move-object v3, p4

    invoke-direct/range {v1 .. v9}, Lg1;-><init>(LV02;LlM;LUd;Lo41;LRl2;ZILV81;)V

    iput-object p1, v1, LpL0;->l:LTs;

    iput-object p2, v1, LpL0;->m:LBF1;

    return-void
.end method


# virtual methods
.method public final H0(Ljava/util/List;)Ljava/util/List;
    .locals 11

    iget-object v3, p0, LpL0;->l:LTs;

    iget-object v0, v3, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v6, v0, LsA0;->r:LTk1;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast p1, Ljava/lang/Iterable;

    new-instance v10, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p1, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v10, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LtI0;

    sget-object v0, LOF1;->l:LOF1;

    const-string v1, "<this>"

    invoke-static {v7, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-static {v7, v0, v1}, LUg2;->c(LtI0;Lkotlin/jvm/functions/Function1;LyW1;)Z

    move-result v0

    if-eqz v0, :cond_0

    move-object v4, v6

    move-object v6, v7

    goto :goto_1

    :cond_0
    new-instance v0, LZT1;

    sget-object v4, LMd;->f:LMd;

    const/4 v5, 0x0

    const/4 v2, 0x0

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, LZT1;-><init>(Lrd;ZLTs;LMd;Z)V

    move-object v4, v6

    move-object v6, v7

    sget-object v7, Ls00;->a:Ls00;

    const/4 v9, 0x0

    const/4 v8, 0x0

    move-object v5, v0

    invoke-virtual/range {v4 .. v9}, LTk1;->e(LZT1;LtI0;Ljava/util/List;Ltg2;Z)LtI0;

    move-result-object v7

    if-nez v7, :cond_1

    :goto_1
    move-object v7, v6

    :cond_1
    invoke-virtual {v10, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v6, v4

    goto :goto_0

    :cond_2
    return-object v10
.end method

.method public final I0()Ljava/util/List;
    .locals 8

    iget-object v0, p0, LpL0;->m:LBF1;

    iget-object v0, v0, LBF1;->a:Ljava/lang/reflect/TypeVariable;

    invoke-interface {v0}, Ljava/lang/reflect/TypeVariable;->getBounds()[Ljava/lang/reflect/Type;

    move-result-object v0

    const-string v1, "getBounds(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/util/ArrayList;

    array-length v2, v0

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    array-length v2, v0

    const/4 v3, 0x0

    move v4, v3

    :goto_0
    if-ge v4, v2, :cond_0

    aget-object v5, v0, v4

    check-cast v5, Ljava/lang/reflect/Type;

    new-instance v6, LpF1;

    invoke-direct {v6, v5}, LpF1;-><init>(Ljava/lang/reflect/Type;)V

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    invoke-static {v1}, Ltz;->l1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpF1;

    if-eqz v0, :cond_1

    iget-object v0, v0, LpF1;->a:Ljava/lang/reflect/Type;

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-class v2, Ljava/lang/Object;

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v1, Ls00;->a:Ls00;

    :cond_2
    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    iget-object v2, p0, LpL0;->l:LTs;

    if-eqz v0, :cond_3

    iget-object v0, v2, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v0, v0, LsA0;->o:Ls11;

    invoke-interface {v0}, Ls11;->e()LhI0;

    move-result-object v0

    invoke-virtual {v0}, LhI0;->e()LKU1;

    move-result-object v0

    iget-object v1, v2, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->o:Ls11;

    invoke-interface {v1}, Ls11;->e()LhI0;

    move-result-object v1

    invoke-virtual {v1}, LhI0;->p()LKU1;

    move-result-object v1

    invoke-static {v0, v1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v0

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0

    :cond_3
    check-cast v1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v0, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LpF1;

    iget-object v5, v2, LTs;->e:Ljava/lang/Object;

    check-cast v5, LjU;

    sget-object v6, LSg2;->b:LSg2;

    const/4 v7, 0x3

    invoke-static {v6, v3, p0, v7}, Lrh0;->O(LSg2;ZLpL0;I)LOA0;

    move-result-object v6

    invoke-virtual {v5, v4, v6}, LjU;->y(LMA0;LOA0;)LtI0;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    return-object v0
.end method
