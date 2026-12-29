.class public final LN22;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LaZ0;


# instance fields
.field public final b:LaZ0;

.field public final c:LQg2;

.field public d:Ljava/util/HashMap;

.field public final e:Lv42;


# direct methods
.method public constructor <init>(LaZ0;LQg2;)V
    .locals 1

    const-string v0, "workerScope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "givenSubstitutor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LN22;->b:LaZ0;

    new-instance p1, LvM1;

    const/4 v0, 0x3

    invoke-direct {p1, p2, v0}, LvM1;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    invoke-virtual {p2}, LQg2;->f()LOg2;

    move-result-object p1

    const-string p2, "getSubstitution(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lje0;->h0(LOg2;)LOg2;

    move-result-object p1

    new-instance p2, LQg2;

    invoke-direct {p2, p1}, LQg2;-><init>(LOg2;)V

    iput-object p2, p0, LN22;->c:LQg2;

    new-instance p1, LvM1;

    const/4 p2, 0x4

    invoke-direct {p1, p0, p2}, LvM1;-><init>(Ljava/lang/Object;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, LN22;->e:Lv42;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, LN22;->b:LaZ0;

    invoke-interface {v0}, LaZ0;->a()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final b(Lo41;LT81;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LN22;->b:LaZ0;

    invoke-interface {v0, p1, p2}, LaZ0;->b(Lo41;LT81;)Ljava/util/Collection;

    move-result-object p1

    invoke-virtual {p0, p1}, LN22;->i(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final c(Lo41;LfU0;)Ljava/util/Collection;
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LN22;->b:LaZ0;

    invoke-interface {v0, p1, p2}, LaZ0;->c(Lo41;LfU0;)Ljava/util/Collection;

    move-result-object p1

    invoke-virtual {p0, p1}, LN22;->i(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object p1

    return-object p1
.end method

.method public final d(LyR;Lkotlin/jvm/functions/Function1;)Ljava/util/Collection;
    .locals 0

    const-string p2, "kindFilter"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LN22;->e:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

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

    iget-object v0, p0, LN22;->b:LaZ0;

    invoke-interface {v0, p1, p2}, LGH1;->e(Lo41;LfU0;)Lzx;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, LN22;->h(LlM;)LlM;

    move-result-object p1

    check-cast p1, Lzx;

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public final f()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, LN22;->b:LaZ0;

    invoke-interface {v0}, LaZ0;->f()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final g()Ljava/util/Set;
    .locals 1

    iget-object v0, p0, LN22;->b:LaZ0;

    invoke-interface {v0}, LaZ0;->g()Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public final h(LlM;)LlM;
    .locals 3

    iget-object v0, p0, LN22;->c:LQg2;

    iget-object v1, v0, LQg2;->a:LOg2;

    invoke-virtual {v1}, LOg2;->e()Z

    move-result v1

    if-eqz v1, :cond_0

    return-object p1

    :cond_0
    iget-object v1, p0, LN22;->d:Ljava/util/HashMap;

    if-nez v1, :cond_1

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, LN22;->d:Ljava/util/HashMap;

    :cond_1
    iget-object v1, p0, LN22;->d:Ljava/util/HashMap;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_4

    instance-of v2, p1, LM22;

    if-eqz v2, :cond_3

    move-object v2, p1

    check-cast v2, LM22;

    invoke-interface {v2, v0}, LM22;->c(LQg2;)LnM;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-virtual {v1, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " substitution fails"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/AssertionError;

    invoke-direct {v0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_3
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unknown descriptor in scope: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    :goto_0
    check-cast v2, LlM;

    return-object v2
.end method

.method public final i(Ljava/util/Collection;)Ljava/util/Collection;
    .locals 3

    iget-object v0, p0, LN22;->c:LQg2;

    iget-object v0, v0, LQg2;->a:LOg2;

    invoke-virtual {v0}, LOg2;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    return-object p1

    :cond_0
    invoke-interface {p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    return-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v0

    new-instance v1, Ljava/util/LinkedHashSet;

    const/4 v2, 0x3

    if-ge v0, v2, :cond_2

    goto :goto_0

    :cond_2
    div-int/lit8 v2, v0, 0x3

    add-int/2addr v2, v0

    add-int/lit8 v2, v2, 0x1

    :goto_0
    invoke-direct {v1, v2}, Ljava/util/LinkedHashSet;-><init>(I)V

    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LlM;

    invoke-virtual {p0, v0}, LN22;->h(LlM;)LlM;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    return-object v1
.end method
