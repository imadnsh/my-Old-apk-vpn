.class public final Lqn1;
.super Ljava/util/AbstractMap;
.source "SourceFile"

# interfaces
.implements Ljava/util/Map;
.implements LBE0;


# instance fields
.field public a:Lbz2;

.field public b:LHe2;

.field public c:Ljava/lang/Object;

.field public d:I

.field public e:I

.field public f:Lrn1;


# direct methods
.method public constructor <init>(Lrn1;)V
    .locals 2

    invoke-direct {p0}, Ljava/util/AbstractMap;-><init>()V

    new-instance v0, Lbz2;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    iput-object v0, p0, Lqn1;->a:Lbz2;

    iget-object v0, p1, Ltn1;->a:LHe2;

    iput-object v0, p0, Lqn1;->b:LHe2;

    iget v0, p1, Ltn1;->b:I

    iput v0, p0, Lqn1;->e:I

    iput-object p1, p0, Lqn1;->f:Lrn1;

    return-void
.end method


# virtual methods
.method public final a()Lrn1;
    .locals 3

    iget-object v0, p0, Lqn1;->b:LHe2;

    iget-object v1, p0, Lqn1;->f:Lrn1;

    iget-object v2, v1, Ltn1;->a:LHe2;

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lbz2;

    const/16 v1, 0x1c

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    iput-object v0, p0, Lqn1;->a:Lbz2;

    new-instance v1, Lrn1;

    iget-object v0, p0, Lqn1;->b:LHe2;

    iget v2, p0, Lqn1;->e:I

    invoke-direct {v1, v0, v2}, Ltn1;-><init>(LHe2;I)V

    :goto_0
    iput-object v1, p0, Lqn1;->f:Lrn1;

    return-object v1
.end method

.method public final b(Ljava/lang/Object;)Z
    .locals 3

    iget-object v0, p0, Lqn1;->b:LHe2;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    invoke-virtual {v0, v2, v1, p1}, LHe2;->d(IILjava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final c(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lqn1;->b:LHe2;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    invoke-virtual {v0, v2, v1, p1}, LHe2;->g(IILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final clear()V
    .locals 1

    sget-object v0, LHe2;->e:LHe2;

    iput-object v0, p0, Lqn1;->b:LHe2;

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lqn1;->e(I)V

    return-void
.end method

.method public final bridge containsKey(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, Ldv1;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, Ldv1;

    invoke-virtual {p0, p1}, Lqn1;->b(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final bridge containsValue(Ljava/lang/Object;)Z
    .locals 1

    instance-of v0, p1, LEl2;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    check-cast p1, LEl2;

    invoke-super {p0, p1}, Ljava/util/AbstractMap;->containsValue(Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, Lqn1;->c:Ljava/lang/Object;

    iget-object v0, p0, Lqn1;->b:LHe2;

    const/4 v1, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v1

    :goto_0
    invoke-virtual {v0, v2, p1, v1, p0}, LHe2;->n(ILjava/lang/Object;ILqn1;)LHe2;

    move-result-object p1

    if-nez p1, :cond_1

    sget-object p1, LHe2;->e:LHe2;

    :cond_1
    iput-object p1, p0, Lqn1;->b:LHe2;

    iget-object p1, p0, Lqn1;->c:Ljava/lang/Object;

    return-object p1
.end method

.method public final e(I)V
    .locals 0

    iput p1, p0, Lqn1;->e:I

    iget p1, p0, Lqn1;->d:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, Lqn1;->d:I

    return-void
.end method

.method public final entrySet()Ljava/util/Set;
    .locals 2

    new-instance v0, Lwn1;

    const/4 v1, 0x0

    invoke-direct {v0, v1, p0}, Lwn1;-><init>(ILqn1;)V

    return-object v0
.end method

.method public final bridge get(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, Ldv1;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    check-cast p1, Ldv1;

    invoke-virtual {p0, p1}, Lqn1;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LEl2;

    return-object p1
.end method

.method public final bridge getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, Ldv1;

    if-nez v0, :cond_0

    return-object p2

    :cond_0
    check-cast p1, Ldv1;

    check-cast p2, LEl2;

    invoke-super {p0, p1, p2}, Ljava/util/AbstractMap;->getOrDefault(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LEl2;

    return-object p1
.end method

.method public final keySet()Ljava/util/Set;
    .locals 2

    new-instance v0, Lwn1;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p0}, Lwn1;-><init>(ILqn1;)V

    return-object v0
.end method

.method public final put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    const/4 v0, 0x0

    iput-object v0, p0, Lqn1;->c:Ljava/lang/Object;

    iget-object v1, p0, Lqn1;->b:LHe2;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    move v2, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    const/4 v5, 0x0

    move-object v6, p0

    move-object v3, p1

    move-object v4, p2

    invoke-virtual/range {v1 .. v6}, LHe2;->l(ILjava/lang/Object;Ljava/lang/Object;ILqn1;)LHe2;

    move-result-object p1

    iput-object p1, v6, Lqn1;->b:LHe2;

    iget-object p1, v6, Lqn1;->c:Ljava/lang/Object;

    return-object p1
.end method

.method public final putAll(Ljava/util/Map;)V
    .locals 6

    instance-of v0, p1, Ltn1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Ltn1;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-nez v0, :cond_2

    instance-of v0, p1, Lqn1;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Lqn1;

    goto :goto_1

    :cond_1
    move-object v0, v1

    :goto_1
    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lqn1;->a()Lrn1;

    move-result-object v1

    goto :goto_2

    :cond_2
    move-object v1, v0

    :cond_3
    :goto_2
    if-eqz v1, :cond_5

    new-instance p1, LbR;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p1, LbR;->a:I

    iget v2, p0, Lqn1;->e:I

    iget-object v3, p0, Lqn1;->b:LHe2;

    iget-object v4, v1, Ltn1;->a:LHe2;

    const-string v5, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.PersistentHashMapBuilder>"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v4, v0, p1, p0}, LHe2;->m(LHe2;ILbR;Lqn1;)LHe2;

    move-result-object v0

    iput-object v0, p0, Lqn1;->b:LHe2;

    iget v0, v1, Ltn1;->b:I

    add-int/2addr v0, v2

    iget p1, p1, LbR;->a:I

    sub-int/2addr v0, p1

    if-eq v2, v0, :cond_4

    invoke-virtual {p0, v0}, Lqn1;->e(I)V

    :cond_4
    return-void

    :cond_5
    invoke-super {p0, p1}, Ljava/util/AbstractMap;->putAll(Ljava/util/Map;)V

    return-void
.end method

.method public final bridge remove(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 4
    instance-of v0, p1, Ldv1;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    check-cast p1, Ldv1;

    .line 5
    invoke-virtual {p0, p1}, Lqn1;->d(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LEl2;

    return-object p1
.end method

.method public final remove(Ljava/lang/Object;Ljava/lang/Object;)Z
    .locals 8

    .line 1
    iget v0, p0, Lqn1;->e:I

    .line 2
    iget-object v1, p0, Lqn1;->b:LHe2;

    const/4 v7, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    goto :goto_0

    :cond_0
    move v2, v7

    :goto_0
    const/4 v5, 0x0

    move-object v6, p0

    move-object v3, p1

    move-object v4, p2

    invoke-virtual/range {v1 .. v6}, LHe2;->o(ILjava/lang/Object;Ljava/lang/Object;ILqn1;)LHe2;

    move-result-object p1

    if-nez p1, :cond_1

    sget-object p1, LHe2;->e:LHe2;

    :cond_1
    iput-object p1, v6, Lqn1;->b:LHe2;

    .line 3
    iget p1, v6, Lqn1;->e:I

    if-eq v0, p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    return v7
.end method

.method public final size()I
    .locals 1

    iget v0, p0, Lqn1;->e:I

    return v0
.end method

.method public final values()Ljava/util/Collection;
    .locals 2

    new-instance v0, LIV0;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, LIV0;-><init>(Ljava/lang/Object;I)V

    return-object v0
.end method
