.class public LvC0;
.super Ld1;
.source "SourceFile"


# instance fields
.field public final f:LfC0;

.field public final g:LAQ1;

.field public h:I

.field public i:Z


# direct methods
.method public synthetic constructor <init>(LtB0;LfC0;Ljava/lang/String;I)V
    .locals 1

    and-int/lit8 p4, p4, 0x4

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move-object p3, v0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3, v0}, LvC0;-><init>(LtB0;LfC0;Ljava/lang/String;LAQ1;)V

    return-void
.end method

.method public constructor <init>(LtB0;LfC0;Ljava/lang/String;LAQ1;)V
    .locals 1

    const-string v0, "json"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1, p3}, Ld1;-><init>(LtB0;Ljava/lang/String;)V

    .line 3
    iput-object p2, p0, LvC0;->f:LfC0;

    .line 4
    iput-object p4, p0, LvC0;->g:LAQ1;

    return-void
.end method


# virtual methods
.method public final C()Z
    .locals 1

    iget-boolean v0, p0, LvC0;->i:Z

    if-nez v0, :cond_0

    invoke-super {p0}, Ld1;->C()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public R(LAQ1;I)Ljava/lang/String;
    .locals 6

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ld1;->c:LtB0;

    invoke-static {v0, p1}, LLV1;->N(LtB0;LAQ1;)V

    invoke-interface {p1, p2}, LAQ1;->f(I)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Ld1;->e:LEB0;

    iget-boolean v2, v2, LEB0;->h:Z

    if-nez v2, :cond_0

    goto/16 :goto_3

    :cond_0
    invoke-virtual {p0}, LvC0;->Y()LfC0;

    move-result-object v2

    iget-object v2, v2, LfC0;->a:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_3

    :cond_1
    const-string v2, "<this>"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, LtB0;->c:LxZ1;

    sget-object v3, LLV1;->h:LwN;

    new-instance v4, LV9;

    const/16 v5, 0xf

    invoke-direct {v4, v5, p1, v0}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2, p1, v3}, LxZ1;->S(LAQ1;LwN;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v4}, LV9;->invoke()Ljava/lang/Object;

    move-result-object v0

    iget-object v2, v2, LxZ1;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v2, p1}, Ljava/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_3

    new-instance v4, Ljava/util/concurrent/ConcurrentHashMap;

    const/4 v5, 0x2

    invoke-direct {v4, v5}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    invoke-virtual {v2, p1, v4}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    check-cast v4, Ljava/util/Map;

    invoke-interface {v4, v3, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    check-cast v0, Ljava/util/Map;

    invoke-virtual {p0}, LvC0;->Y()LfC0;

    move-result-object p1

    iget-object p1, p1, LfC0;->a:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_4
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    invoke-interface {v0, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    if-nez v3, :cond_5

    goto :goto_1

    :cond_5
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-ne v3, p2, :cond_4

    goto :goto_2

    :cond_6
    const/4 v2, 0x0

    :goto_2
    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_7

    return-object v2

    :cond_7
    :goto_3
    return-object v1
.end method

.method public bridge synthetic T()LOB0;
    .locals 1

    invoke-virtual {p0}, LvC0;->Y()LfC0;

    move-result-object v0

    return-object v0
.end method

.method public Y()LfC0;
    .locals 1

    iget-object v0, p0, LvC0;->f:LfC0;

    return-object v0
.end method

.method public b(LAQ1;)V
    .locals 3

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Ld1;->e:LEB0;

    iget-boolean v1, v0, LEB0;->b:Z

    if-nez v1, :cond_6

    invoke-interface {p1}, LAQ1;->b()LQF0;

    move-result-object v1

    instance-of v1, v1, Lgq1;

    if-eqz v1, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v1, p0, Ld1;->c:LtB0;

    invoke-static {v1, p1}, LLV1;->N(LtB0;LAQ1;)V

    iget-boolean v0, v0, LEB0;->h:Z

    if-nez v0, :cond_1

    invoke-static {p1}, LUv2;->o(LAQ1;)Ljava/util/Set;

    move-result-object p1

    goto :goto_1

    :cond_1
    invoke-static {p1}, LUv2;->o(LAQ1;)Ljava/util/Set;

    move-result-object v0

    const-string v2, "<this>"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, LtB0;->c:LxZ1;

    sget-object v2, LLV1;->h:LwN;

    invoke-virtual {v1, p1, v2}, LxZ1;->S(LAQ1;LwN;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Map;

    if-eqz p1, :cond_2

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_3

    sget-object p1, Ly00;->a:Ly00;

    :cond_3
    check-cast p1, Ljava/lang/Iterable;

    invoke-static {v0, p1}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object p1

    :goto_1
    invoke-virtual {p0}, LvC0;->Y()LfC0;

    move-result-object v0

    iget-object v0, v0, LfC0;->a:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_4
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {p1, v1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_4

    iget-object v2, p0, Ld1;->d:Ljava/lang/String;

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {p0}, LvC0;->Y()LfC0;

    move-result-object p1

    invoke-virtual {p1}, LfC0;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "key"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "input"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "Encountered an unknown key \'"

    const-string v2, "\'.\nUse \'ignoreUnknownKeys = true\' in \'Json {}\' builder to ignore unknown keys.\nCurrent input: "

    invoke-static {v0, v1, v2}, LLz;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const/4 v1, -0x1

    invoke-static {v1, p1}, Lfk0;->a0(ILjava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lfk0;->e(ILjava/lang/String;)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object p1

    throw p1

    :cond_6
    :goto_3
    return-void
.end method

.method public final c(LAQ1;)LkC;
    .locals 4

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LvC0;->g:LAQ1;

    if-ne p1, v0, :cond_1

    new-instance p1, LvC0;

    invoke-virtual {p0}, Ld1;->G()LOB0;

    move-result-object v1

    invoke-interface {v0}, LAQ1;->i()Ljava/lang/String;

    move-result-object v2

    instance-of v3, v1, LfC0;

    if-eqz v3, :cond_0

    check-cast v1, LfC0;

    iget-object v2, p0, Ld1;->d:Ljava/lang/String;

    iget-object v3, p0, Ld1;->c:LtB0;

    invoke-direct {p1, v3, v1, v2, v0}, LvC0;-><init>(LtB0;LfC0;Ljava/lang/String;LAQ1;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Expected "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v0, LIF1;->a:LJF1;

    const-class v3, LfC0;

    invoke-virtual {v0, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-interface {v3}, LXD0;->i()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ", but had "

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v0, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->i()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " as the serialized body of "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " at element: "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ld1;->V()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, -0x1

    invoke-static {v0, p1, v1}, Lfk0;->f(Ljava/lang/CharSequence;Ljava/lang/String;I)Lkotlinx/serialization/json/internal/JsonDecodingException;

    move-result-object p1

    throw p1

    :cond_1
    invoke-super {p0, p1}, Ld1;->c(LAQ1;)LkC;

    move-result-object p1

    return-object p1
.end method

.method public n(Ljava/lang/String;)LOB0;
    .locals 1

    const-string v0, "tag"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LvC0;->Y()LfC0;

    move-result-object v0

    invoke-static {p1, v0}, LfW0;->h0(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LOB0;

    return-object p1
.end method

.method public x(LAQ1;)I
    .locals 5

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    iget v0, p0, LvC0;->h:I

    invoke-interface {p1}, LAQ1;->e()I

    move-result v1

    if-ge v0, v1, :cond_3

    iget v0, p0, LvC0;->h:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, LvC0;->h:I

    invoke-virtual {p0, p1, v0}, Ld1;->S(LAQ1;I)Ljava/lang/String;

    move-result-object v0

    iget v1, p0, LvC0;->h:I

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    const/4 v3, 0x0

    iput-boolean v3, p0, LvC0;->i:Z

    invoke-virtual {p0}, LvC0;->Y()LfC0;

    move-result-object v4

    invoke-virtual {v4, v0}, LfC0;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Ld1;->c:LtB0;

    iget-object v0, v0, LtB0;->a:LEB0;

    iget-boolean v0, v0, LEB0;->e:Z

    if-nez v0, :cond_1

    invoke-interface {p1, v1}, LAQ1;->j(I)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-interface {p1, v1}, LAQ1;->h(I)LAQ1;

    move-result-object v0

    invoke-interface {v0}, LAQ1;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    move v2, v3

    :goto_0
    iput-boolean v2, p0, LvC0;->i:Z

    if-eqz v2, :cond_0

    :cond_2
    iget-object p1, p0, Ld1;->e:LEB0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return v1

    :cond_3
    const/4 p1, -0x1

    return p1
.end method
