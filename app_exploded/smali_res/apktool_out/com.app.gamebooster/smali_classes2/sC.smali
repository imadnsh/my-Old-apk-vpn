.class public final LsC;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ly42;


# virtual methods
.method public final a(Ldx;Ljava/util/ArrayList;LTs;)V
    .locals 2

    const-string v0, "thisDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    sget-object v0, Lq00;->a:Lq00;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly42;

    check-cast v0, LsC;

    invoke-virtual {v0, p1, p2, p3}, LsC;->a(Ldx;Ljava/util/ArrayList;LTs;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final b(Ldx;Lo41;Ljava/util/ArrayList;LTs;)V
    .locals 2

    const-string v0, "thisDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    sget-object v0, Lq00;->a:Lq00;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly42;

    check-cast v0, LsC;

    invoke-virtual {v0, p1, p2, p3, p4}, LsC;->b(Ldx;Lo41;Ljava/util/ArrayList;LTs;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final c(Ldx;Lo41;LXO0;LTs;)V
    .locals 2

    const-string v0, "thisDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    sget-object v0, Lq00;->a:Lq00;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly42;

    check-cast v0, LsC;

    invoke-virtual {v0, p1, p2, p3, p4}, LsC;->c(Ldx;Lo41;LXO0;LTs;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final d(Ldx;Lo41;Ljava/util/ArrayList;LTs;)V
    .locals 2

    const-string v0, "thisDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "name"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    sget-object v0, Lq00;->a:Lq00;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly42;

    check-cast v0, LsC;

    invoke-virtual {v0, p1, p2, p3, p4}, LsC;->d(Ldx;Lo41;Ljava/util/ArrayList;LTs;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final e(Ldx;LTs;)Ljava/util/ArrayList;
    .locals 3

    const-string v0, "thisDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    sget-object v1, Lq00;->a:Lq00;

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly42;

    check-cast v1, LsC;

    invoke-virtual {v1, p1, p2}, LsC;->e(Ldx;LTs;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final f(Ldx;LTs;)Ljava/util/ArrayList;
    .locals 3

    const-string v0, "thisDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    sget-object v1, Lq00;->a:Lq00;

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly42;

    check-cast v1, LsC;

    invoke-virtual {v1, p1, p2}, LsC;->f(Ldx;LTs;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final g(Ldx;LTs;)Ljava/util/ArrayList;
    .locals 3

    const-string v0, "thisDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    sget-object v1, Lq00;->a:Lq00;

    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ly42;

    check-cast v1, LsC;

    invoke-virtual {v1, p1, p2}, LsC;->g(Ldx;LTs;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v1, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final h(Ldx;LBt1;LTs;)LBt1;
    .locals 2

    const-string v0, "propertyDescriptor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "c"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    sget-object v0, Lq00;->a:Lq00;

    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ly42;

    check-cast v0, LsC;

    invoke-virtual {v0, p1, p2, p3}, LsC;->h(Ldx;LBt1;LTs;)LBt1;

    move-result-object p2

    goto :goto_0

    :cond_0
    return-object p2
.end method
