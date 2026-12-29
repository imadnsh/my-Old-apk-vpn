.class public final LdC;
.super LFC;
.source "SourceFile"


# instance fields
.field public final a:J

.field public final b:Z

.field public final c:Z

.field public d:Ljava/util/HashSet;

.field public final e:Ljava/util/LinkedHashSet;

.field public final f:LOl1;

.field public final synthetic g:LfC;


# direct methods
.method public constructor <init>(LfC;JZZLOw2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LdC;->g:LfC;

    iput-wide p2, p0, LdC;->a:J

    iput-boolean p4, p0, LdC;->b:Z

    iput-boolean p5, p0, LdC;->c:Z

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, LdC;->e:Ljava/util/LinkedHashSet;

    sget-object p1, Lrn1;->d:Lrn1;

    sget-object p2, LeZ;->h:LeZ;

    new-instance p3, LOl1;

    invoke-direct {p3, p1, p2}, LOl1;-><init>(Ljava/lang/Object;LbX1;)V

    iput-object p3, p0, LdC;->f:LOl1;

    return-void
.end method


# virtual methods
.method public final a(LLC;Lkotlin/jvm/functions/Function2;)V
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1, p2}, LFC;->a(LLC;Lkotlin/jvm/functions/Function2;)V

    return-void
.end method

.method public final b(LLC;LHT;Lkotlin/jvm/functions/Function2;)LP31;
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1, p2, p3}, LFC;->b(LLC;LHT;Lkotlin/jvm/functions/Function2;)LP31;

    move-result-object p1

    return-object p1
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, LdC;->g:LfC;

    iget v1, v0, LfC;->A:I

    add-int/lit8 v1, v1, -0x1

    iput v1, v0, LfC;->A:I

    return-void
.end method

.method public final d()Z
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0}, LFC;->d()Z

    move-result v0

    return v0
.end method

.method public final e()Z
    .locals 1

    iget-boolean v0, p0, LdC;->b:Z

    return v0
.end method

.method public final f()Z
    .locals 1

    iget-boolean v0, p0, LdC;->c:Z

    return v0
.end method

.method public final g()J
    .locals 2

    iget-wide v0, p0, LdC;->a:J

    return-wide v0
.end method

.method public final h()LEC;
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->h:LLC;

    return-object v0
.end method

.method public final i()Lsn1;
    .locals 1

    iget-object v0, p0, LdC;->f:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsn1;

    return-object v0
.end method

.method public final j()LHG;
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0}, LFC;->j()LHG;

    move-result-object v0

    return-object v0
.end method

.method public final k()Z
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0}, LFC;->k()Z

    move-result v0

    return v0
.end method

.method public final l(LLC;)V
    .locals 3

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v1, v0, LfC;->b:LFC;

    iget-object v2, v0, LfC;->h:LLC;

    invoke-virtual {v1, v2}, LFC;->l(LLC;)V

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1}, LFC;->l(LLC;)V

    return-void
.end method

.method public final m(Lu21;)Lt21;
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1}, LFC;->m(Lu21;)Lt21;

    move-result-object p1

    return-object p1
.end method

.method public final n(LLC;LHT;LP31;)LP31;
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1, p2, p3}, LFC;->n(LLC;LHT;LP31;)LP31;

    move-result-object p1

    return-object p1
.end method

.method public final o(Ljava/util/Set;)V
    .locals 1

    iget-object v0, p0, LdC;->d:Ljava/util/HashSet;

    if-nez v0, :cond_0

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, LdC;->d:Ljava/util/HashSet;

    :cond_0
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final p(LfC;)V
    .locals 1

    iget-object v0, p0, LdC;->e:Ljava/util/LinkedHashSet;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final q(LND1;)V
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1}, LFC;->q(LND1;)V

    return-void
.end method

.method public final r(LLC;)V
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1}, LFC;->r(LLC;)V

    return-void
.end method

.method public final s(Lma;)Lou;
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1}, LFC;->s(Lma;)Lou;

    move-result-object p1

    return-object p1
.end method

.method public final t()V
    .locals 2

    iget-object v0, p0, LdC;->g:LfC;

    iget v1, v0, LfC;->A:I

    add-int/lit8 v1, v1, 0x1

    iput v1, v0, LfC;->A:I

    return-void
.end method

.method public final u(LXB;)V
    .locals 3

    iget-object v0, p0, LdC;->d:Ljava/util/HashSet;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Set;

    const-string v2, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl"

    invoke-static {p1, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v2, p1

    check-cast v2, LfC;

    invoke-virtual {v2}, LfC;->w()LHC;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, LdC;->e:Ljava/util/LinkedHashSet;

    invoke-static {v0}, LCg2;->k(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public final v(LLC;)V
    .locals 1

    iget-object v0, p0, LdC;->g:LfC;

    iget-object v0, v0, LfC;->b:LFC;

    invoke-virtual {v0, p1}, LFC;->v(LLC;)V

    return-void
.end method

.method public final w()V
    .locals 7

    iget-object v0, p0, LdC;->e:Ljava/util/LinkedHashSet;

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, LdC;->d:Ljava/util/HashSet;

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LfC;

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Set;

    invoke-virtual {v3}, LfC;->w()LHC;

    move-result-object v6

    invoke-interface {v5, v6}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-interface {v0}, Ljava/util/Set;->clear()V

    :cond_2
    return-void
.end method
