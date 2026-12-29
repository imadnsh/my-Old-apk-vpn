.class public Lio/sentry/h3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public final a:Lio/sentry/protocol/w;

.field public final b:Lio/sentry/j3;

.field public final c:Lio/sentry/j3;

.field public transient d:LO02;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Lio/sentry/l3;

.field public h:Ljava/util/concurrent/ConcurrentHashMap;

.field public i:Ljava/lang/String;

.field public j:Ljava/util/Map;

.field public k:Ljava/util/concurrent/ConcurrentHashMap;

.field public l:Lio/sentry/w0;

.field public m:Lio/sentry/c;

.field public final n:Lio/sentry/internal/debugmeta/c;

.field public final o:Lio/sentry/protocol/w;


# direct methods
.method public constructor <init>(Lio/sentry/h3;)V
    .locals 2

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 26
    const-string v0, "manual"

    iput-object v0, p0, Lio/sentry/h3;->i:Ljava/lang/String;

    .line 27
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/h3;->j:Ljava/util/Map;

    .line 28
    sget-object v0, Lio/sentry/w0;->SENTRY:Lio/sentry/w0;

    iput-object v0, p0, Lio/sentry/h3;->l:Lio/sentry/w0;

    .line 29
    new-instance v0, Lio/sentry/internal/debugmeta/c;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lio/sentry/internal/debugmeta/c;-><init>(I)V

    .line 30
    iput-object v0, p0, Lio/sentry/h3;->n:Lio/sentry/internal/debugmeta/c;

    .line 31
    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/h3;->o:Lio/sentry/protocol/w;

    .line 32
    iget-object v0, p1, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    .line 33
    iget-object v0, p1, Lio/sentry/h3;->b:Lio/sentry/j3;

    iput-object v0, p0, Lio/sentry/h3;->b:Lio/sentry/j3;

    .line 34
    iget-object v0, p1, Lio/sentry/h3;->c:Lio/sentry/j3;

    iput-object v0, p0, Lio/sentry/h3;->c:Lio/sentry/j3;

    .line 35
    iget-object v0, p1, Lio/sentry/h3;->d:LO02;

    invoke-virtual {p0, v0}, Lio/sentry/h3;->a(LO02;)V

    .line 36
    iget-object v0, p1, Lio/sentry/h3;->e:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/h3;->e:Ljava/lang/String;

    .line 37
    iget-object v0, p1, Lio/sentry/h3;->f:Ljava/lang/String;

    iput-object v0, p0, Lio/sentry/h3;->f:Ljava/lang/String;

    .line 38
    iget-object v0, p1, Lio/sentry/h3;->g:Lio/sentry/l3;

    iput-object v0, p0, Lio/sentry/h3;->g:Lio/sentry/l3;

    .line 39
    iget-object v0, p1, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v0}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 40
    iput-object v0, p0, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 41
    :cond_0
    iget-object v0, p1, Lio/sentry/h3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 42
    invoke-static {v0}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 43
    iput-object v0, p0, Lio/sentry/h3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 44
    :cond_1
    iget-object v0, p1, Lio/sentry/h3;->m:Lio/sentry/c;

    iput-object v0, p0, Lio/sentry/h3;->m:Lio/sentry/c;

    .line 45
    iget-object p1, p1, Lio/sentry/h3;->j:Ljava/util/Map;

    invoke-static {p1}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 46
    iput-object p1, p0, Lio/sentry/h3;->j:Ljava/util/Map;

    :cond_2
    return-void
.end method

.method public constructor <init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Ljava/lang/String;Ljava/lang/String;LO02;Lio/sentry/l3;Ljava/lang/String;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 4
    const-string v0, "manual"

    iput-object v0, p0, Lio/sentry/h3;->i:Ljava/lang/String;

    .line 5
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/h3;->j:Ljava/util/Map;

    .line 6
    sget-object v0, Lio/sentry/w0;->SENTRY:Lio/sentry/w0;

    iput-object v0, p0, Lio/sentry/h3;->l:Lio/sentry/w0;

    .line 7
    new-instance v0, Lio/sentry/internal/debugmeta/c;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, Lio/sentry/internal/debugmeta/c;-><init>(I)V

    .line 8
    iput-object v0, p0, Lio/sentry/h3;->n:Lio/sentry/internal/debugmeta/c;

    .line 9
    sget-object v0, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    iput-object v0, p0, Lio/sentry/h3;->o:Lio/sentry/protocol/w;

    .line 10
    const-string v0, "traceId is required"

    invoke-static {p1, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    .line 11
    const-string p1, "spanId is required"

    invoke-static {p2, p1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Lio/sentry/h3;->b:Lio/sentry/j3;

    .line 12
    const-string p1, "operation is required"

    invoke-static {p4, p1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p4, p0, Lio/sentry/h3;->e:Ljava/lang/String;

    .line 13
    iput-object p3, p0, Lio/sentry/h3;->c:Lio/sentry/j3;

    .line 14
    iput-object p5, p0, Lio/sentry/h3;->f:Ljava/lang/String;

    .line 15
    iput-object p7, p0, Lio/sentry/h3;->g:Lio/sentry/l3;

    .line 16
    iput-object p8, p0, Lio/sentry/h3;->i:Ljava/lang/String;

    .line 17
    invoke-virtual {p0, p6}, Lio/sentry/h3;->a(LO02;)V

    .line 18
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object p1

    .line 19
    invoke-virtual {p1}, Lio/sentry/U2;->getThreadChecker()Lio/sentry/util/thread/a;

    move-result-object p1

    .line 20
    iget-object p2, p0, Lio/sentry/h3;->j:Ljava/util/Map;

    .line 21
    invoke-interface {p1}, Lio/sentry/util/thread/a;->c()J

    move-result-wide p3

    invoke-static {p3, p4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p3

    .line 22
    const-string p4, "thread.id"

    invoke-interface {p2, p4, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    iget-object p2, p0, Lio/sentry/h3;->j:Ljava/util/Map;

    const-string p3, "thread.name"

    invoke-interface {p1}, Lio/sentry/util/thread/a;->b()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p2, p3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Lio/sentry/protocol/w;Lio/sentry/j3;Ljava/lang/String;Lio/sentry/j3;)V
    .locals 9

    const/4 v7, 0x0

    .line 1
    const-string v8, "manual"

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v4, p3

    move-object v3, p4

    invoke-direct/range {v0 .. v8}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Ljava/lang/String;Ljava/lang/String;LO02;Lio/sentry/l3;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public final a(LO02;)V
    .locals 3

    iput-object p1, p0, Lio/sentry/h3;->d:LO02;

    iget-object v0, p0, Lio/sentry/h3;->m:Lio/sentry/c;

    if-eqz v0, :cond_3

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p1, LO02;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Boolean;

    sget-object v2, Lio/sentry/util/q;->a:Ljava/nio/charset/Charset;

    if-nez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_0
    const-string v2, "sentry-sampled"

    invoke-virtual {v0, v2, v1}, Lio/sentry/c;->d(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p1, LO02;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Double;

    if-eqz v1, :cond_2

    iget-boolean v2, v0, Lio/sentry/c;->f:Z

    if-eqz v2, :cond_2

    iput-object v1, v0, Lio/sentry/c;->d:Ljava/lang/Double;

    :cond_2
    iget-object p1, p1, LO02;->b:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Double;

    if-eqz p1, :cond_3

    iput-object p1, v0, Lio/sentry/c;->c:Ljava/lang/Double;

    :cond_3
    :goto_1
    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lio/sentry/h3;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lio/sentry/h3;

    iget-object v1, p0, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    iget-object v3, p1, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {v1, v3}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lio/sentry/h3;->b:Lio/sentry/j3;

    iget-object v3, p1, Lio/sentry/h3;->b:Lio/sentry/j3;

    invoke-virtual {v1, v3}, Lio/sentry/j3;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lio/sentry/h3;->c:Lio/sentry/j3;

    iget-object v3, p1, Lio/sentry/h3;->c:Lio/sentry/j3;

    invoke-static {v1, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lio/sentry/h3;->e:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/h3;->e:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lio/sentry/h3;->f:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/h3;->f:Ljava/lang/String;

    invoke-static {v1, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    iget-object v1, p0, Lio/sentry/h3;->g:Lio/sentry/l3;

    iget-object p1, p1, Lio/sentry/h3;->g:Lio/sentry/l3;

    if-ne v1, p1, :cond_2

    return v0

    :cond_2
    return v2
.end method

.method public final hashCode()I
    .locals 6

    iget-object v3, p0, Lio/sentry/h3;->e:Ljava/lang/String;

    iget-object v4, p0, Lio/sentry/h3;->f:Ljava/lang/String;

    iget-object v5, p0, Lio/sentry/h3;->g:Lio/sentry/l3;

    iget-object v0, p0, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    iget-object v1, p0, Lio/sentry/h3;->b:Lio/sentry/j3;

    iget-object v2, p0, Lio/sentry/h3;->c:Lio/sentry/j3;

    filled-new-array/range {v0 .. v5}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 3

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    const-string v0, "trace_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {v0, p1, p2}, Lio/sentry/protocol/w;->serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V

    const-string v0, "span_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/h3;->b:Lio/sentry/j3;

    invoke-virtual {v0, p1, p2}, Lio/sentry/j3;->serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V

    iget-object v0, p0, Lio/sentry/h3;->c:Lio/sentry/j3;

    if-eqz v0, :cond_0

    const-string v1, "parent_span_id"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    invoke-virtual {v0, p1, p2}, Lio/sentry/j3;->serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V

    :cond_0
    const-string v0, "op"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/h3;->e:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/h3;->f:Ljava/lang/String;

    if-eqz v0, :cond_1

    const-string v0, "description"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/h3;->f:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_1
    iget-object v0, p0, Lio/sentry/h3;->g:Lio/sentry/l3;

    if-eqz v0, :cond_2

    const-string v0, "status"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/h3;->g:Lio/sentry/l3;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_2
    iget-object v0, p0, Lio/sentry/h3;->i:Ljava/lang/String;

    if-eqz v0, :cond_3

    const-string v0, "origin"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/h3;->i:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_3
    iget-object v0, p0, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "tags"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_4
    iget-object v0, p0, Lio/sentry/h3;->j:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    const-string v0, "data"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/h3;->j:Ljava/util/Map;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_5
    iget-object v0, p0, Lio/sentry/h3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz v0, :cond_6

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/h3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, p2, v2}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    goto :goto_0

    :cond_6
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    return-void
.end method
