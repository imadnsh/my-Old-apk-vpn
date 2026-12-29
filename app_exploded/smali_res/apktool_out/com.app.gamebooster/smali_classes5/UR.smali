.class public final LUR;
.super LhS;
.source "SourceFile"


# instance fields
.field public final g:LzI0;

.field public final h:LvR0;

.field public final i:LvR0;

.field public final synthetic j:LXR;


# direct methods
.method public constructor <init>(LXR;LzI0;)V
    .locals 7

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LUR;->j:LXR;

    iget-object v2, p1, LXR;->l:LBL0;

    iget-object v0, p1, LXR;->e:LUt1;

    iget-object v3, v0, LUt1;->q:Ljava/util/List;

    const-string v1, "getFunctionList(...)"

    invoke-static {v3, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v0, LUt1;->r:Ljava/util/List;

    const-string v1, "getPropertyList(...)"

    invoke-static {v4, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v5, v0, LUt1;->s:Ljava/util/List;

    const-string v1, "getTypeAliasList(...)"

    invoke-static {v5, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LUt1;->k:Ljava/util/List;

    const-string v1, "getNestedClassNameList(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    iget-object p1, p1, LXR;->l:LBL0;

    iget-object p1, p1, LBL0;->b:Ljava/lang/Object;

    check-cast p1, Lq41;

    new-instance v1, Ljava/util/ArrayList;

    const/16 v6, 0xa

    invoke-static {v0, v6}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v6

    invoke-direct {v1, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Number;

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    invoke-static {p1, v6}, Lbv2;->w(Lq41;I)Lo41;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    new-instance v6, LRR;

    const/4 p1, 0x0

    invoke-direct {v6, p1, v1}, LRR;-><init>(ILjava/util/ArrayList;)V

    move-object v1, p0

    invoke-direct/range {v1 .. v6}, LhS;-><init>(LBL0;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lte0;)V

    iget-object p1, v2, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iput-object p2, v1, LUR;->g:LzI0;

    iget-object p2, p1, LMR;->a:Ljava/lang/Object;

    check-cast p2, LyR0;

    new-instance v0, LSR;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v2}, LSR;-><init>(LUR;I)V

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LvR0;

    invoke-direct {v2, p2, v0}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v2, v1, LUR;->h:LvR0;

    iget-object p1, p1, LMR;->a:Ljava/lang/Object;

    check-cast p1, LyR0;

    new-instance p2, LSR;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v0}, LSR;-><init>(LUR;I)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LvR0;

    invoke-direct {v0, p1, p2}, LuR0;-><init>(LyR0;Lte0;)V

    iput-object v0, v1, LUR;->i:LvR0;

    return-void
.end method


# virtual methods
.method public final b(Lo41;LT81;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LUR;->s(Lo41;LfU0;)V

    invoke-super {p0, p1, p2}, LhS;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LUR;->s(Lo41;LfU0;)V

    invoke-super {p0, p1, p2}, LhS;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 0

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LUR;->h:LvR0;

    invoke-virtual {p1}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    return-object p1
.end method

.method public final e(Lo41;LfU0;)Lzx;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LUR;->s(Lo41;LfU0;)V

    iget-object v0, p0, LUR;->j:LXR;

    iget-object v0, v0, LXR;->p:LTs;

    if-eqz v0, :cond_0

    iget-object v0, v0, LTs;->c:Ljava/lang/Object;

    check-cast v0, LwR0;

    invoke-virtual {v0, p1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ldx;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    invoke-super {p0, p1, p2}, LhS;->e(Lo41;LfU0;)Lzx;

    move-result-object p1

    return-object p1
.end method

.method public final h(Ljava/util/ArrayList;Lkotlin/jvm/functions/Function1;)V
    .locals 4

    iget-object p2, p0, LUR;->j:LXR;

    iget-object p2, p2, LXR;->p:LTs;

    if-eqz p2, :cond_1

    iget-object v0, p2, LTs;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/LinkedHashMap;

    invoke-virtual {v0}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lo41;

    const-string v3, "name"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p2, LTs;->c:Ljava/lang/Object;

    check-cast v3, LwR0;

    invoke-virtual {v3, v2}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ldx;

    if-eqz v2, :cond_0

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :cond_2
    if-nez v1, :cond_3

    sget-object v1, Ls00;->a:Ls00;

    :cond_3
    invoke-virtual {p1, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    return-void
.end method

.method public final j(Lo41;Ljava/util/ArrayList;)V
    .locals 7

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, p0, LUR;->i:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtI0;

    invoke-virtual {v1}, LtI0;->y()LaZ0;

    move-result-object v1

    sget-object v2, LT81;->c:LT81;

    invoke-interface {v1, p1, v2}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, LhS;->b:LBL0;

    iget-object v1, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->n:Ljava/lang/Object;

    check-cast v1, Lm6;

    iget-object v2, p0, LUR;->j:LXR;

    invoke-interface {v1, p1, v2}, Lm6;->i(Lo41;Ldx;)Ljava/util/Collection;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->q:Ljava/lang/Object;

    check-cast v0, LK81;

    check-cast v0, LL81;

    iget-object v1, v0, LL81;->d:LAj1;

    new-instance v6, LTR;

    const/4 v0, 0x0

    invoke-direct {v6, p2, v0}, LTR;-><init>(Ljava/util/AbstractCollection;I)V

    iget-object v5, p0, LUR;->j:LXR;

    move-object v2, p1

    invoke-virtual/range {v1 .. v6}, LAj1;->h(Lo41;Ljava/util/Collection;Ljava/util/Collection;Ldx;LK8;)V

    return-void
.end method

.method public final k(Lo41;Ljava/util/ArrayList;)V
    .locals 7

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iget-object v0, p0, LUR;->i:LvR0;

    invoke-virtual {v0}, LvR0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtI0;

    invoke-virtual {v1}, LtI0;->y()LaZ0;

    move-result-object v1

    sget-object v2, LT81;->c:LT81;

    invoke-interface {v1, p1, v2}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v0, p0, LhS;->b:LBL0;

    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->q:Ljava/lang/Object;

    check-cast v0, LK81;

    check-cast v0, LL81;

    iget-object v1, v0, LL81;->d:LAj1;

    new-instance v6, LTR;

    const/4 v0, 0x0

    invoke-direct {v6, p2, v0}, LTR;-><init>(Ljava/util/AbstractCollection;I)V

    iget-object v5, p0, LUR;->j:LXR;

    move-object v2, p1

    invoke-virtual/range {v1 .. v6}, LAj1;->h(Lo41;Ljava/util/Collection;Ljava/util/Collection;Ldx;LK8;)V

    return-void
.end method

.method public final l(Lo41;)Lkx;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LUR;->j:LXR;

    iget-object v0, v0, LXR;->h:Lkx;

    invoke-virtual {v0, p1}, Lkx;->d(Lo41;)Lkx;

    move-result-object p1

    return-object p1
.end method

.method public final n()Ljava/util/Set;
    .locals 3

    iget-object v0, p0, LUR;->j:LXR;

    iget-object v0, v0, LXR;->n:LVR;

    invoke-virtual {v0}, Ll2;->i()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtI0;

    invoke-virtual {v2}, LtI0;->y()LaZ0;

    move-result-object v2

    invoke-interface {v2}, LaZ0;->f()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    if-nez v2, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    invoke-static {v2, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_1
    return-object v1
.end method

.method public final o()Ljava/util/Set;
    .locals 4

    iget-object v0, p0, LUR;->j:LXR;

    iget-object v1, v0, LXR;->n:LVR;

    invoke-virtual {v1}, Ll2;->i()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LtI0;

    invoke-virtual {v3}, LtI0;->y()LaZ0;

    move-result-object v3

    invoke-interface {v3}, LaZ0;->a()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/lang/Iterable;

    invoke-static {v3, v2}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, LhS;->b:LBL0;

    iget-object v1, v1, LBL0;->a:Ljava/lang/Object;

    check-cast v1, LMR;

    iget-object v1, v1, LMR;->n:Ljava/lang/Object;

    check-cast v1, Lm6;

    invoke-interface {v1, v0}, Lm6;->f(Ldx;)Ljava/util/Collection;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/util/AbstractCollection;->addAll(Ljava/util/Collection;)Z

    return-object v2
.end method

.method public final p()Ljava/util/Set;
    .locals 3

    iget-object v0, p0, LUR;->j:LXR;

    iget-object v0, v0, LXR;->n:LVR;

    invoke-virtual {v0}, Ll2;->i()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/LinkedHashSet;

    invoke-direct {v1}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LtI0;

    invoke-virtual {v2}, LtI0;->y()LaZ0;

    move-result-object v2

    invoke-interface {v2}, LaZ0;->g()Ljava/util/Set;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final r(LkS;)Z
    .locals 2

    iget-object v0, p0, LhS;->b:LBL0;

    iget-object v0, v0, LBL0;->a:Ljava/lang/Object;

    check-cast v0, LMR;

    iget-object v0, v0, LMR;->o:Ljava/lang/Object;

    check-cast v0, Lpo1;

    iget-object v1, p0, LUR;->j:LXR;

    invoke-interface {v0, v1, p1}, Lpo1;->h(Ldx;LkS;)Z

    move-result p1

    return p1
.end method

.method public final s(Lo41;LfU0;)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "location"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LhS;->b:LBL0;

    iget-object p1, p1, LBL0;->a:Ljava/lang/Object;

    check-cast p1, LMR;

    iget-object p1, p1, LMR;->i:Ljava/lang/Object;

    check-cast p1, LyV0;

    const-string p2, "<this>"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "scopeOwner"

    iget-object p2, p0, LUR;->j:LXR;

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
