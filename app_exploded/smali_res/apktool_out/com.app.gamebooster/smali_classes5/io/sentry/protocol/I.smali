.class public final Lio/sentry/protocol/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Lio/sentry/protocol/l;

.field public g:Ljava/util/concurrent/ConcurrentHashMap;

.field public h:Ljava/util/concurrent/ConcurrentHashMap;


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_2

    const-class v2, Lio/sentry/protocol/I;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    if-eq v2, v3, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Lio/sentry/protocol/I;

    iget-object v2, p0, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    iget-object p1, p1, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    invoke-static {v2, p1}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 4

    iget-object v0, p0, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    iget-object v1, p0, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    iget-object v3, p0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    filled-new-array {v0, v1, v2, v3}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 3

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    if-eqz v0, :cond_0

    const-string v0, "email"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_0
    iget-object v0, p0, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    if-eqz v0, :cond_1

    const-string v0, "id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_1
    iget-object v0, p0, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    if-eqz v0, :cond_2

    const-string v0, "username"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_2
    iget-object v0, p0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    if-eqz v0, :cond_3

    const-string v0, "ip_address"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_3
    iget-object v0, p0, Lio/sentry/protocol/I;->e:Ljava/lang/String;

    if-eqz v0, :cond_4

    const-string v0, "name"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/I;->e:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_4
    iget-object v0, p0, Lio/sentry/protocol/I;->f:Lio/sentry/protocol/l;

    if-eqz v0, :cond_5

    const-string v0, "geo"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/protocol/I;->f:Lio/sentry/protocol/l;

    invoke-virtual {v0, p1, p2}, Lio/sentry/protocol/l;->serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V

    :cond_5
    iget-object v0, p0, Lio/sentry/protocol/I;->g:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz v0, :cond_6

    const-string v0, "data"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/I;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_6
    iget-object v0, p0, Lio/sentry/protocol/I;->h:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz v0, :cond_7

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/protocol/I;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2, v1, p1, v1, p2}, Lio/sentry/e;->a(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;Lio/sentry/p1;Ljava/lang/String;Lio/sentry/ILogger;)V

    goto :goto_0

    :cond_7
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    return-void
.end method
