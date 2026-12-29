.class public final Lio/sentry/protocol/z;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public final a:Ljava/lang/Double;

.field public final b:Ljava/lang/Double;

.field public final c:Lio/sentry/protocol/w;

.field public final d:Lio/sentry/j3;

.field public final e:Lio/sentry/j3;

.field public final f:Ljava/lang/String;

.field public final g:Ljava/lang/String;

.field public final h:Lio/sentry/l3;

.field public final i:Ljava/lang/String;

.field public final j:Ljava/util/Map;

.field public k:Ljava/util/Map;

.field public final l:Ljava/util/Map;

.field public m:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>(Lio/sentry/g3;)V
    .locals 7

    .line 14
    iget-object v0, p1, Lio/sentry/g3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 15
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 16
    iget-object v1, p1, Lio/sentry/g3;->c:Lio/sentry/h3;

    .line 17
    iget-object v2, v1, Lio/sentry/h3;->f:Ljava/lang/String;

    .line 18
    iput-object v2, p0, Lio/sentry/protocol/z;->g:Ljava/lang/String;

    .line 19
    iget-object v2, v1, Lio/sentry/h3;->e:Ljava/lang/String;

    .line 20
    iput-object v2, p0, Lio/sentry/protocol/z;->f:Ljava/lang/String;

    .line 21
    iget-object v2, v1, Lio/sentry/h3;->b:Lio/sentry/j3;

    .line 22
    iput-object v2, p0, Lio/sentry/protocol/z;->d:Lio/sentry/j3;

    .line 23
    iget-object v2, v1, Lio/sentry/h3;->c:Lio/sentry/j3;

    .line 24
    iput-object v2, p0, Lio/sentry/protocol/z;->e:Lio/sentry/j3;

    .line 25
    iget-object v2, v1, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    .line 26
    iput-object v2, p0, Lio/sentry/protocol/z;->c:Lio/sentry/protocol/w;

    .line 27
    iget-object v2, v1, Lio/sentry/h3;->g:Lio/sentry/l3;

    .line 28
    iput-object v2, p0, Lio/sentry/protocol/z;->h:Lio/sentry/l3;

    .line 29
    iget-object v2, v1, Lio/sentry/h3;->i:Ljava/lang/String;

    .line 30
    iput-object v2, p0, Lio/sentry/protocol/z;->i:Ljava/lang/String;

    .line 31
    iget-object v2, v1, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 32
    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 33
    :cond_0
    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :goto_0
    iput-object v2, p0, Lio/sentry/protocol/z;->j:Ljava/util/Map;

    .line 34
    iget-object v2, p1, Lio/sentry/g3;->l:Ljava/util/concurrent/ConcurrentHashMap;

    .line 35
    invoke-static {v2}, Lio/sentry/util/b;->q(Ljava/util/Map;)Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v2

    if-eqz v2, :cond_1

    goto :goto_1

    .line 36
    :cond_1
    new-instance v2, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v2}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    :goto_1
    iput-object v2, p0, Lio/sentry/protocol/z;->l:Ljava/util/Map;

    .line 37
    iget-object v2, p1, Lio/sentry/g3;->b:Lio/sentry/b2;

    const-wide v3, 0x41cdcd6500000000L    # 1.0E9

    if-nez v2, :cond_2

    const/4 v2, 0x0

    goto :goto_2

    .line 38
    :cond_2
    iget-object v5, p1, Lio/sentry/g3;->a:Lio/sentry/b2;

    .line 39
    invoke-virtual {v5, v2}, Lio/sentry/b2;->c(Lio/sentry/b2;)J

    move-result-wide v5

    long-to-double v5, v5

    div-double/2addr v5, v3

    .line 40
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    :goto_2
    iput-object v2, p0, Lio/sentry/protocol/z;->b:Ljava/lang/Double;

    .line 41
    iget-object p1, p1, Lio/sentry/g3;->a:Lio/sentry/b2;

    .line 42
    invoke-virtual {p1}, Lio/sentry/b2;->d()J

    move-result-wide v5

    long-to-double v5, v5

    div-double/2addr v5, v3

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/protocol/z;->a:Ljava/lang/Double;

    .line 43
    iput-object v0, p0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    .line 44
    iget-object p1, v1, Lio/sentry/h3;->n:Lio/sentry/internal/debugmeta/c;

    .line 45
    invoke-virtual {p1}, Lio/sentry/internal/debugmeta/c;->getFeatureFlags()Lio/sentry/protocol/j;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 46
    iget-object v0, p0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    if-nez v0, :cond_3

    .line 47
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    .line 48
    :cond_3
    iget-object p1, p1, Lio/sentry/protocol/j;->a:Ljava/util/List;

    .line 49
    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/i;

    .line 50
    iget-object v1, p0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "flag.evaluation."

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 51
    iget-object v3, v0, Lio/sentry/protocol/i;->a:Ljava/lang/String;

    .line 52
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 53
    iget-boolean v0, v0, Lio/sentry/protocol/i;->b:Z

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 54
    invoke-interface {v1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_4
    return-void
.end method

.method public constructor <init>(Ljava/lang/Double;Ljava/lang/Double;Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Ljava/lang/String;Ljava/lang/String;Lio/sentry/l3;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lio/sentry/protocol/z;->a:Ljava/lang/Double;

    .line 3
    iput-object p2, p0, Lio/sentry/protocol/z;->b:Ljava/lang/Double;

    .line 4
    iput-object p3, p0, Lio/sentry/protocol/z;->c:Lio/sentry/protocol/w;

    .line 5
    iput-object p4, p0, Lio/sentry/protocol/z;->d:Lio/sentry/j3;

    .line 6
    iput-object p5, p0, Lio/sentry/protocol/z;->e:Lio/sentry/j3;

    .line 7
    iput-object p6, p0, Lio/sentry/protocol/z;->f:Ljava/lang/String;

    .line 8
    iput-object p7, p0, Lio/sentry/protocol/z;->g:Ljava/lang/String;

    .line 9
    iput-object p8, p0, Lio/sentry/protocol/z;->h:Lio/sentry/l3;

    .line 10
    iput-object p9, p0, Lio/sentry/protocol/z;->i:Ljava/lang/String;

    .line 11
    iput-object p10, p0, Lio/sentry/protocol/z;->j:Ljava/util/Map;

    .line 12
    iput-object p11, p0, Lio/sentry/protocol/z;->l:Ljava/util/Map;

    .line 13
    iput-object p12, p0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    return-void
.end method


# virtual methods
.method public final serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 4

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    const-string v0, "start_timestamp"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/z;->a:Ljava/lang/Double;

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v1

    invoke-static {v1, v2}, Lio/sentry/config/a;->n(D)Ljava/math/BigDecimal;

    move-result-object v1

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/protocol/z;->b:Ljava/lang/Double;

    if-eqz v0, :cond_0

    const-string v1, "timestamp"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-static {v2, v3}, Lio/sentry/config/a;->n(D)Ljava/math/BigDecimal;

    move-result-object v0

    invoke-interface {v1, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_0
    const-string v0, "trace_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/z;->c:Lio/sentry/protocol/w;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "span_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/z;->d:Lio/sentry/j3;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/protocol/z;->e:Lio/sentry/j3;

    if-eqz v0, :cond_1

    const-string v1, "parent_span_id"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_1
    const-string v0, "op"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/z;->f:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/protocol/z;->g:Ljava/lang/String;

    if-eqz v0, :cond_2

    const-string v1, "description"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, v0}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_2
    iget-object v0, p0, Lio/sentry/protocol/z;->h:Lio/sentry/l3;

    if-eqz v0, :cond_3

    const-string v1, "status"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_3
    iget-object v0, p0, Lio/sentry/protocol/z;->i:Ljava/lang/String;

    if-eqz v0, :cond_4

    const-string v1, "origin"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_4
    iget-object v0, p0, Lio/sentry/protocol/z;->j:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    const-string v1, "tags"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_5
    iget-object v0, p0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    if-eqz v0, :cond_6

    const-string v0, "data"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/z;->k:Ljava/util/Map;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_6
    iget-object v0, p0, Lio/sentry/protocol/z;->l:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_7

    const-string v1, "measurements"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_7
    iget-object v0, p0, Lio/sentry/protocol/z;->m:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz v0, :cond_8

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/protocol/z;->m:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2, v1, p1, v1, p2}, Lio/sentry/e;->a(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;Lio/sentry/p1;Ljava/lang/String;Lio/sentry/ILogger;)V

    goto :goto_0

    :cond_8
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    return-void
.end method
