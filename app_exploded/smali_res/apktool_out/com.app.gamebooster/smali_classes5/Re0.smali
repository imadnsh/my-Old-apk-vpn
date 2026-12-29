.class public final LRe0;
.super LP;
.source "SourceFile"


# instance fields
.field public final synthetic c:LSe0;


# direct methods
.method public constructor <init>(LSe0;)V
    .locals 0

    iput-object p1, p0, LRe0;->c:LSe0;

    iget-object p1, p1, LSe0;->e:LyR0;

    invoke-direct {p0, p1}, LP;-><init>(LV02;)V

    return-void
.end method


# virtual methods
.method public final c()Lzx;
    .locals 1

    iget-object v0, p0, LRe0;->c:LSe0;

    return-object v0
.end method

.method public final d()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final f()Ljava/util/Collection;
    .locals 10

    iget-object v0, p0, LRe0;->c:LSe0;

    iget v1, v0, LSe0;->h:I

    iget-object v2, v0, LSe0;->g:Lgf0;

    sget-object v3, Lcf0;->c:Lcf0;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    sget-object v1, LSe0;->l:Lkx;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :cond_0
    sget-object v4, Ldf0;->c:Ldf0;

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    sget-object v2, LSe0;->m:Lkx;

    new-instance v4, Lkx;

    sget-object v5, LGZ1;->l:LRc0;

    invoke-virtual {v3, v1}, Lgf0;->a(I)Lo41;

    move-result-object v1

    invoke-direct {v4, v5, v1}, Lkx;-><init>(LRc0;Lo41;)V

    filled-new-array {v2, v4}, [Lkx;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :cond_1
    sget-object v3, Lff0;->c:Lff0;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    sget-object v1, LSe0;->l:Lkx;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    goto :goto_0

    :cond_2
    sget-object v4, Lef0;->c:Lef0;

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    sget-object v2, LSe0;->m:Lkx;

    new-instance v4, Lkx;

    sget-object v5, LGZ1;->f:LRc0;

    invoke-virtual {v3, v1}, Lgf0;->a(I)Lo41;

    move-result-object v1

    invoke-direct {v4, v5, v1}, Lkx;-><init>(LRc0;Lo41;)V

    filled-new-array {v2, v4}, [Lkx;

    move-result-object v1

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    :goto_0
    iget-object v2, v0, LSe0;->f:LUj1;

    check-cast v2, LVj1;

    invoke-virtual {v2}, LVj1;->H0()Ls11;

    move-result-object v2

    check-cast v1, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v1, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lkx;

    invoke-static {v2, v5}, Lqh2;->H(Ls11;Lkx;)Ldx;

    move-result-object v6

    if-eqz v6, :cond_4

    iget-object v5, v0, LSe0;->k:Ljava/util/List;

    invoke-interface {v6}, Lzx;->o()Lig2;

    move-result-object v7

    invoke-interface {v7}, Lig2;->getParameters()Ljava/util/List;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v7

    invoke-static {v7, v5}, Ltz;->q1(ILjava/util/List;)Ljava/util/List;

    move-result-object v5

    check-cast v5, Ljava/lang/Iterable;

    new-instance v7, Ljava/util/ArrayList;

    invoke-static {v5, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LEg2;

    new-instance v9, LIZ1;

    invoke-interface {v8}, Lzx;->h()LKU1;

    move-result-object v8

    invoke-direct {v9, v8}, LIZ1;-><init>(LtI0;)V

    invoke-virtual {v7, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_3
    sget-object v5, Ldg2;->b:LhJ1;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, Ldg2;->c:Ldg2;

    invoke-static {v5, v6, v7}, Lje0;->P(Ldg2;Ldx;Ljava/util/List;)LKU1;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Built-in class "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " not found"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    invoke-static {v3}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    return-object v0

    :cond_6
    sget v0, Lk6;->a:I

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "should not be called"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final getParameters()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LRe0;->c:LSe0;

    iget-object v0, v0, LSe0;->k:Ljava/util/List;

    return-object v0
.end method

.method public final h()LV81;
    .locals 1

    sget-object v0, LV81;->l:LV81;

    return-object v0
.end method

.method public final m()Ldx;
    .locals 1

    iget-object v0, p0, LRe0;->c:LSe0;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LRe0;->c:LSe0;

    invoke-virtual {v0}, LSe0;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
