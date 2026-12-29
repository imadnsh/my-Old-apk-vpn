.class public final Lio/sentry/y1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public a:Ljava/lang/String;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/Long;

.field public e:Ljava/lang/Long;

.field public f:Ljava/lang/Long;

.field public g:Ljava/lang/Long;

.field public h:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>(Lio/sentry/r0;Ljava/lang/Long;Ljava/lang/Long;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-interface {p1}, Lio/sentry/r0;->getEventId()Lio/sentry/protocol/w;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/y1;->a:Ljava/lang/String;

    invoke-interface {p1}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {v0}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/y1;->b:Ljava/lang/String;

    invoke-interface {p1}, Lio/sentry/r0;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, "unknown"

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lio/sentry/r0;->getName()Ljava/lang/String;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lio/sentry/y1;->c:Ljava/lang/String;

    iput-object p2, p0, Lio/sentry/y1;->d:Ljava/lang/Long;

    iput-object p3, p0, Lio/sentry/y1;->f:Ljava/lang/Long;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_2

    const-class v0, Lio/sentry/y1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, Lio/sentry/y1;

    iget-object v0, p0, Lio/sentry/y1;->a:Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/y1;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/y1;->b:Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/y1;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/y1;->c:Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/y1;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/y1;->d:Ljava/lang/Long;

    iget-object v1, p1, Lio/sentry/y1;->d:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/y1;->f:Ljava/lang/Long;

    iget-object v1, p1, Lio/sentry/y1;->f:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/Long;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/y1;->g:Ljava/lang/Long;

    iget-object v1, p1, Lio/sentry/y1;->g:Ljava/lang/Long;

    invoke-static {v0, v1}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/y1;->e:Ljava/lang/Long;

    iget-object v1, p1, Lio/sentry/y1;->e:Ljava/lang/Long;

    invoke-static {v0, v1}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/y1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object p1, p1, Lio/sentry/y1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v0, p1}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public final hashCode()I
    .locals 8

    iget-object v0, p0, Lio/sentry/y1;->a:Ljava/lang/String;

    iget-object v1, p0, Lio/sentry/y1;->b:Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/y1;->c:Ljava/lang/String;

    iget-object v3, p0, Lio/sentry/y1;->d:Ljava/lang/Long;

    iget-object v4, p0, Lio/sentry/y1;->e:Ljava/lang/Long;

    iget-object v5, p0, Lio/sentry/y1;->f:Ljava/lang/Long;

    iget-object v6, p0, Lio/sentry/y1;->g:Ljava/lang/Long;

    iget-object v7, p0, Lio/sentry/y1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 3

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    const-string v0, "id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/y1;->a:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "trace_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/y1;->b:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "name"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/y1;->c:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "relative_start_ns"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/y1;->d:Ljava/lang/Long;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "relative_end_ns"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/y1;->e:Ljava/lang/Long;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "relative_cpu_start_ms"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/y1;->f:Ljava/lang/Long;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "relative_cpu_end_ms"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/y1;->g:Ljava/lang/Long;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/y1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/y1;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2, v1, p1, v1, p2}, Lio/sentry/e;->a(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;Lio/sentry/p1;Ljava/lang/String;Lio/sentry/ILogger;)V

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    return-void
.end method
