.class public final Lio/sentry/u1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public a:Lio/sentry/protocol/f;

.field public b:Lio/sentry/protocol/w;

.field public c:Lio/sentry/protocol/w;

.field public d:Lio/sentry/protocol/u;

.field public final e:Ljava/util/Map;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:Ljava/lang/String;

.field public j:D

.field public k:Ljava/lang/String;

.field public final l:Ljava/io/File;

.field public m:Ljava/lang/String;

.field public n:Lio/sentry/protocol/profiling/a;

.field public o:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>(Lio/sentry/protocol/w;Lio/sentry/protocol/w;Ljava/io/File;Ljava/util/AbstractMap;Ljava/lang/Double;Ljava/lang/String;Lio/sentry/U2;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/u1;->m:Ljava/lang/String;

    iput-object p1, p0, Lio/sentry/u1;->b:Lio/sentry/protocol/w;

    iput-object p2, p0, Lio/sentry/u1;->c:Lio/sentry/protocol/w;

    iput-object p3, p0, Lio/sentry/u1;->l:Ljava/io/File;

    iput-object p4, p0, Lio/sentry/u1;->e:Ljava/util/Map;

    iput-object v0, p0, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    invoke-virtual {p7}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/u1;->d:Lio/sentry/protocol/u;

    invoke-virtual {p7}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p7}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const-string p1, ""

    :goto_0
    iput-object p1, p0, Lio/sentry/u1;->g:Ljava/lang/String;

    invoke-virtual {p7}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/u1;->h:Ljava/lang/String;

    iput-object p6, p0, Lio/sentry/u1;->f:Ljava/lang/String;

    const-string p1, "2"

    iput-object p1, p0, Lio/sentry/u1;->i:Ljava/lang/String;

    invoke-virtual {p5}, Ljava/lang/Double;->doubleValue()D

    move-result-wide p1

    iput-wide p1, p0, Lio/sentry/u1;->j:D

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    goto/16 :goto_0

    :cond_0
    instance-of v0, p1, Lio/sentry/u1;

    if-nez v0, :cond_1

    goto/16 :goto_1

    :cond_1
    check-cast p1, Lio/sentry/u1;

    iget-object v0, p0, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    iget-object v1, p1, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->b:Lio/sentry/protocol/w;

    iget-object v1, p1, Lio/sentry/u1;->b:Lio/sentry/protocol/w;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->c:Lio/sentry/protocol/w;

    iget-object v1, p1, Lio/sentry/u1;->c:Lio/sentry/protocol/w;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->d:Lio/sentry/protocol/u;

    iget-object v1, p1, Lio/sentry/u1;->d:Lio/sentry/protocol/u;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->e:Ljava/util/Map;

    iget-object v1, p1, Lio/sentry/u1;->e:Ljava/util/Map;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->f:Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/u1;->f:Ljava/lang/String;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->g:Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/u1;->g:Ljava/lang/String;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->h:Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/u1;->h:Ljava/lang/String;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->i:Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/u1;->i:Ljava/lang/String;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->m:Ljava/lang/String;

    iget-object v1, p1, Lio/sentry/u1;->m:Ljava/lang/String;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->o:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v1, p1, Lio/sentry/u1;->o:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, Lio/sentry/u1;->n:Lio/sentry/protocol/profiling/a;

    iget-object p1, p1, Lio/sentry/u1;->n:Lio/sentry/protocol/profiling/a;

    invoke-static {v0, p1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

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
    .locals 12

    iget-object v0, p0, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    iget-object v1, p0, Lio/sentry/u1;->b:Lio/sentry/protocol/w;

    iget-object v2, p0, Lio/sentry/u1;->c:Lio/sentry/protocol/w;

    iget-object v3, p0, Lio/sentry/u1;->d:Lio/sentry/protocol/u;

    iget-object v5, p0, Lio/sentry/u1;->f:Ljava/lang/String;

    iget-object v6, p0, Lio/sentry/u1;->g:Ljava/lang/String;

    iget-object v7, p0, Lio/sentry/u1;->h:Ljava/lang/String;

    iget-object v8, p0, Lio/sentry/u1;->i:Ljava/lang/String;

    iget-object v9, p0, Lio/sentry/u1;->m:Ljava/lang/String;

    iget-object v10, p0, Lio/sentry/u1;->n:Lio/sentry/protocol/profiling/a;

    iget-object v11, p0, Lio/sentry/u1;->o:Ljava/util/concurrent/ConcurrentHashMap;

    iget-object v4, p0, Lio/sentry/u1;->e:Ljava/util/Map;

    filled-new-array/range {v0 .. v11}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Objects;->hash([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 3

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    if-eqz v0, :cond_0

    const-string v0, "debug_meta"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->a:Lio/sentry/protocol/f;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_0
    const-string v0, "profiler_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->b:Lio/sentry/protocol/w;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "chunk_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->c:Lio/sentry/protocol/w;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/u1;->d:Lio/sentry/protocol/u;

    if-eqz v0, :cond_1

    const-string v0, "client_sdk"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->d:Lio/sentry/protocol/u;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_1
    iget-object v0, p0, Lio/sentry/u1;->e:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_2

    invoke-interface {p1}, Lio/sentry/p1;->o()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    invoke-interface {p1, v2}, Lio/sentry/p1;->q(Ljava/lang/String;)V

    const-string v2, "measurements"

    invoke-interface {p1, v2}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v2

    invoke-interface {v2, p2, v0}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    invoke-interface {p1, v1}, Lio/sentry/p1;->q(Ljava/lang/String;)V

    :cond_2
    const-string v0, "platform"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->f:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "release"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->g:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/u1;->h:Ljava/lang/String;

    if-eqz v0, :cond_3

    const-string v0, "environment"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->h:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_3
    const-string v0, "version"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->i:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/u1;->k:Ljava/lang/String;

    if-eqz v0, :cond_4

    const-string v0, "content_type"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->k:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_4
    iget-object v0, p0, Lio/sentry/u1;->m:Ljava/lang/String;

    if-eqz v0, :cond_5

    const-string v0, "sampled_profile"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->m:Ljava/lang/String;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_5
    const-string v0, "timestamp"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-wide v1, p0, Lio/sentry/u1;->j:D

    invoke-static {v1, v2}, Lio/sentry/config/a;->n(D)Ljava/math/BigDecimal;

    move-result-object v1

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/u1;->n:Lio/sentry/protocol/profiling/a;

    if-eqz v0, :cond_6

    const-string v0, "profile"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/u1;->n:Lio/sentry/protocol/profiling/a;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_6
    iget-object v0, p0, Lio/sentry/u1;->o:Ljava/util/concurrent/ConcurrentHashMap;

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

    iget-object v2, p0, Lio/sentry/u1;->o:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v1

    invoke-interface {v1, p2, v2}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    goto :goto_0

    :cond_7
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    return-void
.end method
