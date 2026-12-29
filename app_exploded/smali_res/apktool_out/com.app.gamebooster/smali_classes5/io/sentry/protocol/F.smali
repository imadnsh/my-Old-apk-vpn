.class public final Lio/sentry/protocol/F;
.super Lio/sentry/Y1;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public p:Ljava/lang/String;

.field public q:Ljava/lang/Double;

.field public r:Ljava/lang/Double;

.field public final s:Ljava/util/ArrayList;

.field public final t:Ljava/util/HashMap;

.field public u:Lio/sentry/w2;

.field public v:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>(Lio/sentry/d3;)V
    .locals 12

    .line 14
    iget-object v0, p1, Lio/sentry/d3;->a:Lio/sentry/protocol/w;

    .line 15
    invoke-direct {p0, v0}, Lio/sentry/Y1;-><init>(Lio/sentry/protocol/w;)V

    .line 16
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    .line 17
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/protocol/F;->t:Ljava/util/HashMap;

    .line 18
    iget-object v0, p1, Lio/sentry/d3;->b:Lio/sentry/g3;

    .line 19
    iget-object v1, v0, Lio/sentry/g3;->a:Lio/sentry/b2;

    .line 20
    invoke-virtual {v1}, Lio/sentry/b2;->d()J

    move-result-wide v1

    long-to-double v1, v1

    const-wide v3, 0x41cdcd6500000000L    # 1.0E9

    div-double/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    iput-object v1, p0, Lio/sentry/protocol/F;->q:Ljava/lang/Double;

    .line 21
    iget-object v1, v0, Lio/sentry/g3;->a:Lio/sentry/b2;

    .line 22
    iget-object v2, v0, Lio/sentry/g3;->b:Lio/sentry/b2;

    .line 23
    invoke-virtual {v1, v2}, Lio/sentry/b2;->c(Lio/sentry/b2;)J

    move-result-wide v1

    long-to-double v1, v1

    div-double/2addr v1, v3

    .line 24
    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    iput-object v1, p0, Lio/sentry/protocol/F;->r:Ljava/lang/Double;

    .line 25
    iget-object v1, p1, Lio/sentry/d3;->e:Ljava/lang/String;

    .line 26
    iput-object v1, p0, Lio/sentry/protocol/F;->p:Ljava/lang/String;

    .line 27
    iget-object v1, p1, Lio/sentry/d3;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    .line 28
    invoke-virtual {v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/g3;

    .line 29
    sget-object v3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 30
    iget-object v4, v2, Lio/sentry/g3;->c:Lio/sentry/h3;

    .line 31
    iget-object v4, v4, Lio/sentry/h3;->d:LO02;

    if-nez v4, :cond_1

    const/4 v4, 0x0

    goto :goto_1

    .line 32
    :cond_1
    iget-object v4, v4, LO02;->a:Ljava/lang/Object;

    check-cast v4, Ljava/lang/Boolean;

    .line 33
    :goto_1
    invoke-virtual {v3, v4}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 34
    iget-object v3, p0, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    new-instance v4, Lio/sentry/protocol/z;

    invoke-direct {v4, v2}, Lio/sentry/protocol/z;-><init>(Lio/sentry/g3;)V

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 35
    :cond_2
    iget-object v1, p0, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    .line 36
    iget-object v2, p1, Lio/sentry/d3;->p:Lio/sentry/protocol/e;

    .line 37
    invoke-virtual {v1, v2}, Lio/sentry/protocol/e;->m(Lio/sentry/protocol/e;)V

    .line 38
    iget-object v2, v0, Lio/sentry/g3;->c:Lio/sentry/h3;

    .line 39
    iget-object v0, v0, Lio/sentry/g3;->k:Ljava/util/concurrent/ConcurrentHashMap;

    .line 40
    new-instance v3, Lio/sentry/h3;

    .line 41
    iget-object v4, v2, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    .line 42
    iget-object v5, v2, Lio/sentry/h3;->b:Lio/sentry/j3;

    .line 43
    iget-object v6, v2, Lio/sentry/h3;->c:Lio/sentry/j3;

    .line 44
    iget-object v7, v2, Lio/sentry/h3;->e:Ljava/lang/String;

    .line 45
    iget-object v8, v2, Lio/sentry/h3;->f:Ljava/lang/String;

    .line 46
    iget-object v9, v2, Lio/sentry/h3;->d:LO02;

    .line 47
    iget-object v10, v2, Lio/sentry/h3;->g:Lio/sentry/l3;

    .line 48
    iget-object v11, v2, Lio/sentry/h3;->i:Ljava/lang/String;

    .line 49
    invoke-direct/range {v3 .. v11}, Lio/sentry/h3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;Ljava/lang/String;Ljava/lang/String;LO02;Lio/sentry/l3;Ljava/lang/String;)V

    .line 50
    iget-object v4, v2, Lio/sentry/h3;->h:Ljava/util/concurrent/ConcurrentHashMap;

    .line 51
    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    .line 52
    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {p0, v6, v5}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_3
    if-eqz v0, :cond_6

    .line 53
    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    .line 54
    invoke-interface {v4}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    if-nez v5, :cond_4

    goto :goto_3

    :cond_4
    if-nez v4, :cond_5

    .line 55
    iget-object v4, v3, Lio/sentry/h3;->j:Ljava/util/Map;

    invoke-interface {v4, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 56
    :cond_5
    iget-object v6, v3, Lio/sentry/h3;->j:Ljava/util/Map;

    invoke-interface {v6, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 57
    :cond_6
    iget-object v0, v2, Lio/sentry/h3;->n:Lio/sentry/internal/debugmeta/c;

    .line 58
    invoke-virtual {v0}, Lio/sentry/internal/debugmeta/c;->getFeatureFlags()Lio/sentry/protocol/j;

    move-result-object v0

    if-eqz v0, :cond_8

    .line 59
    iget-object v0, v0, Lio/sentry/protocol/j;->a:Ljava/util/List;

    .line 60
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/protocol/i;

    .line 61
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "flag.evaluation."

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 62
    iget-object v5, v2, Lio/sentry/protocol/i;->a:Ljava/lang/String;

    .line 63
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 64
    iget-boolean v2, v2, Lio/sentry/protocol/i;->b:Z

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    if-nez v4, :cond_7

    goto :goto_4

    .line 65
    :cond_7
    iget-object v5, v3, Lio/sentry/h3;->j:Ljava/util/Map;

    invoke-interface {v5, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    .line 66
    :cond_8
    invoke-virtual {v1, v3}, Lio/sentry/protocol/e;->x(Lio/sentry/h3;)V

    .line 67
    new-instance v0, Lio/sentry/w2;

    .line 68
    iget-object p1, p1, Lio/sentry/d3;->n:Lio/sentry/protocol/H;

    .line 69
    invoke-virtual {p1}, Lio/sentry/protocol/H;->apiName()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lio/sentry/w2;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lio/sentry/protocol/F;->u:Lio/sentry/w2;

    return-void
.end method

.method public constructor <init>(Ljava/util/ArrayList;Ljava/util/HashMap;Lio/sentry/w2;)V
    .locals 4

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    .line 1
    invoke-direct {p0}, Lio/sentry/Y1;-><init>()V

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    .line 3
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iput-object v2, p0, Lio/sentry/protocol/F;->t:Ljava/util/HashMap;

    .line 4
    const-string v3, ""

    iput-object v3, p0, Lio/sentry/protocol/F;->p:Ljava/lang/String;

    .line 5
    iput-object v0, p0, Lio/sentry/protocol/F;->q:Ljava/lang/Double;

    const/4 v0, 0x0

    .line 6
    iput-object v0, p0, Lio/sentry/protocol/F;->r:Ljava/lang/Double;

    .line 7
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    .line 8
    invoke-virtual {v2, p2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 9
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lio/sentry/protocol/z;

    .line 10
    iget-object v0, p0, Lio/sentry/protocol/F;->t:Ljava/util/HashMap;

    .line 11
    iget-object p2, p2, Lio/sentry/protocol/z;->l:Ljava/util/Map;

    .line 12
    invoke-virtual {v0, p2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    goto :goto_0

    .line 13
    :cond_0
    iput-object p3, p0, Lio/sentry/protocol/F;->u:Lio/sentry/w2;

    return-void
.end method


# virtual methods
.method public final serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 4

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/protocol/F;->p:Ljava/lang/String;

    const-string v1, "transaction"

    if-eqz v0, :cond_0

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v2, p0, Lio/sentry/protocol/F;->p:Ljava/lang/String;

    invoke-interface {v0, v2}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    :cond_0
    const-string v0, "start_timestamp"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v2, p0, Lio/sentry/protocol/F;->q:Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-static {v2, v3}, Lio/sentry/config/a;->n(D)Ljava/math/BigDecimal;

    move-result-object v2

    invoke-interface {v0, p2, v2}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/protocol/F;->r:Ljava/lang/Double;

    if-eqz v0, :cond_1

    const-string v0, "timestamp"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v2, p0, Lio/sentry/protocol/F;->r:Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-static {v2, v3}, Lio/sentry/config/a;->n(D)Ljava/math/BigDecimal;

    move-result-object v2

    invoke-interface {v0, p2, v2}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_1
    iget-object v0, p0, Lio/sentry/protocol/F;->s:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_2

    const-string v2, "spans"

    invoke-interface {p1, v2}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v2

    invoke-interface {v2, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_2
    const-string v0, "type"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/protocol/F;->t:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "measurements"

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_3
    const-string v0, "transaction_info"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/protocol/F;->u:Lio/sentry/w2;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    invoke-static {p0, p1, p2}, Lio/sentry/config/a;->O(Lio/sentry/Y1;Lio/sentry/p1;Lio/sentry/ILogger;)V

    iget-object v0, p0, Lio/sentry/protocol/F;->v:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz v0, :cond_4

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/protocol/F;->v:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2, v1, p1, v1, p2}, Lio/sentry/e;->a(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;Lio/sentry/p1;Ljava/lang/String;Lio/sentry/ILogger;)V

    goto :goto_0

    :cond_4
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    return-void
.end method
