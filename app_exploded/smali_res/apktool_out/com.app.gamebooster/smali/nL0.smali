.class public final LnL0;
.super LoL0;
.source "SourceFile"


# static fields
.field public static final synthetic p:I


# instance fields
.field public final n:LnF1;

.field public final o:LUK0;


# direct methods
.method public constructor <init>(LTs;LnF1;LUK0;)V
    .locals 1

    const-string v0, "jClass"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LlL0;-><init>(LTs;LYK0;)V

    iput-object p2, p0, LnL0;->n:LnF1;

    iput-object p3, p0, LnL0;->o:LUK0;

    return-void
.end method

.method public static v(Lzt1;)Lzt1;
    .locals 2

    invoke-interface {p0}, Lmt;->b()I

    move-result v0

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    return-object p0

    :cond_0
    invoke-interface {p0}, Lmt;->g()Ljava/util/Collection;

    move-result-object p0

    const-string v0, "getOverriddenDescriptors(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lzt1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1}, LnL0;->v(Lzt1;)Lzt1;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v0}, Ltz;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Ltz;->j1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lzt1;

    return-object p0
.end method


# virtual methods
.method public final e(Lo41;LfU0;)Lzx;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "location"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final h(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Set;
    .locals 0

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Ly00;->a:Ly00;

    return-object p1
.end method

.method public final i(LyR;LC10;)Ljava/util/Set;
    .locals 2

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LlL0;->e:LvR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LsM;

    invoke-interface {p1}, LsM;->a()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    iget-object p2, p0, LnL0;->o:LUK0;

    invoke-static {p2}, Lbz0;->H(Ldx;)LnL0;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LlL0;->a()Ljava/util/Set;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    sget-object v0, Ly00;->a:Ly00;

    :cond_1
    check-cast v0, Ljava/util/Collection;

    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    iget-object v0, p0, LnL0;->n:LnF1;

    iget-object v0, v0, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->isEnum()Z

    move-result v0

    if-eqz v0, :cond_2

    sget-object v0, LGZ1;->c:Lo41;

    sget-object v1, LGZ1;->a:Lo41;

    filled-new-array {v0, v1}, [Lo41;

    move-result-object v0

    invoke-static {v0}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {p1, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    :cond_2
    iget-object v0, p0, LlL0;->b:LTs;

    iget-object v1, v0, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->x:Ly42;

    check-cast v1, LsC;

    invoke-virtual {v1, p2, v0}, LsC;->g(Ldx;LTs;)Ljava/util/ArrayList;

    move-result-object p2

    invoke-interface {p1, p2}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    return-object p1
.end method

.method public final j(Lo41;Ljava/util/ArrayList;)V
    .locals 3

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LlL0;->b:LTs;

    iget-object v1, v0, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v1, v1, LsA0;->x:Ly42;

    iget-object v2, p0, LnL0;->o:LUK0;

    check-cast v1, LsC;

    invoke-virtual {v1, v2, p1, p2, v0}, LsC;->d(Ldx;Lo41;Ljava/util/ArrayList;LTs;)V

    return-void
.end method

.method public final k()LsM;
    .locals 3

    new-instance v0, Lbx;

    iget-object v1, p0, LnL0;->n:LnF1;

    sget-object v2, LC10;->q:LC10;

    invoke-direct {v0, v1, v2}, Lbx;-><init>(LnF1;Lkotlin/jvm/functions/Function1;)V

    return-object v0
.end method

.method public final m(Ljava/util/LinkedHashSet;Lo41;)V
    .locals 8

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LnL0;->o:LUK0;

    invoke-static {v0}, Lbz0;->H(Ldx;)LnL0;

    move-result-object v1

    if-nez v1, :cond_0

    sget-object v1, Ly00;->a:Ly00;

    goto :goto_0

    :cond_0
    sget-object v2, LT81;->e:LT81;

    invoke-virtual {v1, p2, v2}, LlL0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    :goto_0
    move-object v3, v1

    check-cast v3, Ljava/util/Collection;

    iget-object v1, p0, LlL0;->b:LTs;

    iget-object v1, v1, LTs;->b:Ljava/lang/Object;

    check-cast v1, LsA0;

    iget-object v6, v1, LsA0;->f:LO10;

    iget-object v1, v1, LsA0;->u:LK81;

    check-cast v1, LL81;

    iget-object v7, v1, LL81;->d:LAj1;

    iget-object v5, p0, LnL0;->o:LUK0;

    move-object v4, p1

    move-object v2, p2

    invoke-static/range {v2 .. v7}, LUv2;->h0(Lo41;Ljava/util/Collection;Ljava/util/AbstractCollection;LUK0;LO10;LAj1;)Ljava/util/LinkedHashSet;

    move-result-object p1

    invoke-interface {v4, p1}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, LnL0;->n:LnF1;

    iget-object p1, p1, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Class;->isEnum()Z

    move-result p1

    if-eqz p1, :cond_2

    sget-object p1, LGZ1;->c:Lo41;

    invoke-virtual {v2, p1}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-static {v0}, Lqh2;->y(LO;)LAU1;

    move-result-object p1

    invoke-interface {v4, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void

    :cond_1
    sget-object p1, LGZ1;->a:Lo41;

    invoke-virtual {v2, p1}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-static {v0}, Lqh2;->z(LO;)LAU1;

    move-result-object p1

    invoke-interface {v4, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_2
    return-void
.end method

.method public final n(Lo41;Ljava/util/ArrayList;)V
    .locals 10

    const-string v1, "name"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    new-instance v2, LH;

    const/16 v3, 0x13

    invoke-direct {v2, p1, v3}, LH;-><init>(Ljava/lang/Object;I)V

    iget-object v6, p0, LnL0;->o:LUK0;

    invoke-static {v6}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    sget-object v4, Lbz2;->g:Lbz2;

    new-instance v5, LmL0;

    invoke-direct {v5, v6, v1, v2}, LmL0;-><init>(Ldx;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V

    invoke-static {v3, v4, v5}, Laz0;->i(Ljava/util/Collection;LdJ;Luh0;)Ljava/lang/Object;

    invoke-virtual {p2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    iget-object v7, p0, LlL0;->b:LTs;

    if-nez v2, :cond_0

    iget-object v2, v7, LTs;->b:Ljava/lang/Object;

    check-cast v2, LsA0;

    iget-object v4, v2, LsA0;->f:LO10;

    iget-object v2, v2, LsA0;->u:LK81;

    check-cast v2, LL81;

    iget-object v5, v2, LL81;->d:LAj1;

    iget-object v3, p0, LnL0;->o:LUK0;

    move-object v0, p1

    move-object v2, p2

    invoke-static/range {v0 .. v5}, LUv2;->h0(Lo41;Ljava/util/Collection;Ljava/util/AbstractCollection;LUK0;LO10;LAj1;)Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_2

    :cond_0
    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lzt1;

    invoke-static {v4}, LnL0;->v(Lzt1;)Lzt1;

    move-result-object v4

    invoke-virtual {v0, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_1

    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    check-cast v5, Ljava/util/List;

    invoke-interface {v5, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :goto_1
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/util/Collection;

    iget-object v0, v7, LTs;->b:Ljava/lang/Object;

    check-cast v0, LsA0;

    iget-object v4, v0, LsA0;->f:LO10;

    iget-object v0, v0, LsA0;->u:LK81;

    check-cast v0, LL81;

    iget-object v5, v0, LL81;->d:LAj1;

    iget-object v3, p0, LnL0;->o:LUK0;

    move-object v0, p1

    move-object v2, p2

    invoke-static/range {v0 .. v5}, LUv2;->h0(Lo41;Ljava/util/Collection;Ljava/util/AbstractCollection;LUK0;LO10;LAj1;)Ljava/util/LinkedHashSet;

    move-result-object v1

    invoke-static {v1, v8}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_1

    :cond_3
    invoke-virtual {p2, v8}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :goto_2
    iget-object v1, p0, LnL0;->n:LnF1;

    iget-object v1, v1, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v1}, Ljava/lang/Class;->isEnum()Z

    move-result v1

    if-eqz v1, :cond_4

    sget-object v1, LGZ1;->b:Lo41;

    invoke-virtual {p1, v1}, Lo41;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {v6}, Lqh2;->x(LO;)LBt1;

    move-result-object v0

    invoke-static {p2, v0}, Lbv2;->h(Ljava/util/AbstractCollection;Ljava/lang/Object;)V

    :cond_4
    return-void
.end method

.method public final o(LyR;)Ljava/util/Set;
    .locals 5

    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LlL0;->e:LvR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LsM;

    invoke-interface {p1}, LsM;->d()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-static {p1}, Ltz;->x1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p1

    sget-object v0, LC10;->r:LC10;

    iget-object v1, p0, LnL0;->o:LUK0;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/util/Collection;

    sget-object v3, Lbz2;->g:Lbz2;

    new-instance v4, LmL0;

    invoke-direct {v4, v1, p1, v0}, LmL0;-><init>(Ldx;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)V

    invoke-static {v2, v3, v4}, Laz0;->i(Ljava/util/Collection;LdJ;Luh0;)Ljava/lang/Object;

    iget-object v0, p0, LnL0;->n:LnF1;

    iget-object v0, v0, LnF1;->a:Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Class;->isEnum()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LGZ1;->b:Lo41;

    invoke-interface {p1, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    :cond_0
    return-object p1
.end method

.method public final q()LlM;
    .locals 1

    iget-object v0, p0, LnL0;->o:LUK0;

    return-object v0
.end method
