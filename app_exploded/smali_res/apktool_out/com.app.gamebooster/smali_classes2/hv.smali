.class public final Lhv;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LaZ0;


# instance fields
.field public final b:Ljava/lang/String;

.field public final c:[LaZ0;


# direct methods
.method public constructor <init>(Ljava/lang/String;[LaZ0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhv;->b:Ljava/lang/String;

    iput-object p2, p0, Lhv;->c:[LaZ0;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 5

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iget-object v1, p0, Lhv;->c:[LaZ0;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v1, v3

    invoke-interface {v4}, LaZ0;->a()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final b(Lo41;LT81;)Ljava/util/Collection;
    .locals 5

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lhv;->c:[LaZ0;

    array-length v1, v0

    if-eqz v1, :cond_3

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2

    array-length v1, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, v0, v2

    invoke-interface {v4, p1, p2}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object v4

    invoke-static {v3, v4}, LyB2;->n(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    if-nez v3, :cond_1

    sget-object p1, Ly00;->a:Ly00;

    return-object p1

    :cond_1
    return-object v3

    :cond_2
    aget-object v0, v0, v2

    invoke-interface {v0, p1, p2}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    return-object p1

    :cond_3
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 5

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lhv;->c:[LaZ0;

    array-length v1, v0

    if-eqz v1, :cond_3

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2

    array-length v1, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, v0, v2

    invoke-interface {v4, p1, p2}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object v4

    invoke-static {v3, v4}, LyB2;->n(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    if-nez v3, :cond_1

    sget-object p1, Ly00;->a:Ly00;

    return-object p1

    :cond_1
    return-object v3

    :cond_2
    aget-object v0, v0, v2

    invoke-interface {v0, p1, p2}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    return-object p1

    :cond_3
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 5

    const-string v0, "kindFilter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lhv;->c:[LaZ0;

    array-length v1, v0

    if-eqz v1, :cond_3

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v1, v3, :cond_2

    array-length v1, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v4, v0, v2

    invoke-interface {v4, p1, p2}, LGH1;->d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object v4

    invoke-static {v3, v4}, LyB2;->n(Ljava/util/Collection;Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    if-nez v3, :cond_1

    sget-object p1, Ly00;->a:Ly00;

    return-object p1

    :cond_1
    return-object v3

    :cond_2
    aget-object v0, v0, v2

    invoke-interface {v0, p1, p2}, LGH1;->d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;

    move-result-object p1

    return-object p1

    :cond_3
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final e(Lo41;LfU0;)Lzx;
    .locals 6

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "location"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lhv;->c:[LaZ0;

    array-length v1, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, v0, v3

    invoke-interface {v4, p1, p2}, LGH1;->e(Lo41;LfU0;)Lzx;

    move-result-object v4

    if-eqz v4, :cond_1

    instance-of v5, v4, LAx;

    if-eqz v5, :cond_0

    move-object v5, v4

    check-cast v5, LQY0;

    invoke-interface {v5}, LQY0;->Z()Z

    move-result v5

    if-eqz v5, :cond_0

    if-nez v2, :cond_1

    move-object v2, v4

    goto :goto_1

    :cond_0
    return-object v4

    :cond_1
    :goto_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return-object v2
.end method

.method public final f()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, Lhv;->c:[LaZ0;

    invoke-static {v0}, Lli;->Z([Ljava/lang/Object;)Ljava/lang/Iterable;

    move-result-object v0

    invoke-static {v0}, Lbz0;->F(Ljava/lang/Iterable;)Ljava/util/HashSet;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/util/Set;
    .locals 5

    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    iget-object v1, p0, Lhv;->c:[LaZ0;

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v1, v3

    invoke-interface {v4}, LaZ0;->g()Ljava/util/Set;

    move-result-object v4

    check-cast v4, Ljava/lang/Iterable;

    invoke-static {v4, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lhv;->b:Ljava/lang/String;

    return-object v0
.end method
