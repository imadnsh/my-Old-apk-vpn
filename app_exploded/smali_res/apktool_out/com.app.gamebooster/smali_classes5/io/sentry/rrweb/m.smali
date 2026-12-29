.class public final Lio/sentry/rrweb/m;
.super Lio/sentry/rrweb/b;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public c:Ljava/lang/String;

.field public d:I

.field public e:J

.field public f:J

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/String;

.field public i:I

.field public j:I

.field public k:I

.field public l:Ljava/lang/String;

.field public m:I

.field public n:I

.field public o:I

.field public p:Ljava/util/HashMap;

.field public q:Ljava/util/concurrent/ConcurrentHashMap;

.field public r:Ljava/util/concurrent/ConcurrentHashMap;


# direct methods
.method public constructor <init>()V
    .locals 1

    sget-object v0, Lio/sentry/rrweb/c;->Custom:Lio/sentry/rrweb/c;

    invoke-direct {p0, v0}, Lio/sentry/rrweb/b;-><init>(Lio/sentry/rrweb/c;)V

    const-string v0, "h264"

    iput-object v0, p0, Lio/sentry/rrweb/m;->g:Ljava/lang/String;

    const-string v0, "mp4"

    iput-object v0, p0, Lio/sentry/rrweb/m;->h:Ljava/lang/String;

    const-string v0, "constant"

    iput-object v0, p0, Lio/sentry/rrweb/m;->l:Ljava/lang/String;

    const-string v0, "video"

    iput-object v0, p0, Lio/sentry/rrweb/m;->c:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 6

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_3

    const-class v2, Lio/sentry/rrweb/m;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    if-eq v2, v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-super {p0, p1}, Lio/sentry/rrweb/b;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    return v1

    :cond_2
    check-cast p1, Lio/sentry/rrweb/m;

    iget v2, p0, Lio/sentry/rrweb/m;->d:I

    iget v3, p1, Lio/sentry/rrweb/m;->d:I

    if-ne v2, v3, :cond_3

    iget-wide v2, p0, Lio/sentry/rrweb/m;->e:J

    iget-wide v4, p1, Lio/sentry/rrweb/m;->e:J

    cmp-long v2, v2, v4

    if-nez v2, :cond_3

    iget-wide v2, p0, Lio/sentry/rrweb/m;->f:J

    iget-wide v4, p1, Lio/sentry/rrweb/m;->f:J

    cmp-long v2, v2, v4

    if-nez v2, :cond_3

    iget v2, p0, Lio/sentry/rrweb/m;->i:I

    iget v3, p1, Lio/sentry/rrweb/m;->i:I

    if-ne v2, v3, :cond_3

    iget v2, p0, Lio/sentry/rrweb/m;->j:I

    iget v3, p1, Lio/sentry/rrweb/m;->j:I

    if-ne v2, v3, :cond_3

    iget v2, p0, Lio/sentry/rrweb/m;->k:I

    iget v3, p1, Lio/sentry/rrweb/m;->k:I

    if-ne v2, v3, :cond_3

    iget v2, p0, Lio/sentry/rrweb/m;->m:I

    iget v3, p1, Lio/sentry/rrweb/m;->m:I

    if-ne v2, v3, :cond_3

    iget v2, p0, Lio/sentry/rrweb/m;->n:I

    iget v3, p1, Lio/sentry/rrweb/m;->n:I

    if-ne v2, v3, :cond_3

    iget v2, p0, Lio/sentry/rrweb/m;->o:I

    iget v3, p1, Lio/sentry/rrweb/m;->o:I

    if-ne v2, v3, :cond_3

    iget-object v2, p0, Lio/sentry/rrweb/m;->c:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/rrweb/m;->c:Ljava/lang/String;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Lio/sentry/rrweb/m;->g:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/rrweb/m;->g:Ljava/lang/String;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Lio/sentry/rrweb/m;->h:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/rrweb/m;->h:Ljava/lang/String;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Lio/sentry/rrweb/m;->l:Ljava/lang/String;

    iget-object p1, p1, Lio/sentry/rrweb/m;->l:Ljava/lang/String;

    invoke-static {v2, p1}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    return v0

    :cond_3
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 15

    invoke-super {p0}, Lio/sentry/rrweb/b;->hashCode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, Lio/sentry/rrweb/m;->c:Ljava/lang/String;

    iget v0, p0, Lio/sentry/rrweb/m;->d:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-wide v4, p0, Lio/sentry/rrweb/m;->e:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    iget-wide v5, p0, Lio/sentry/rrweb/m;->f:J

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    iget-object v6, p0, Lio/sentry/rrweb/m;->g:Ljava/lang/String;

    iget-object v7, p0, Lio/sentry/rrweb/m;->h:Ljava/lang/String;

    iget v0, p0, Lio/sentry/rrweb/m;->i:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    iget v0, p0, Lio/sentry/rrweb/m;->j:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    iget v0, p0, Lio/sentry/rrweb/m;->k:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    iget-object v11, p0, Lio/sentry/rrweb/m;->l:Ljava/lang/String;

    iget v0, p0, Lio/sentry/rrweb/m;->m:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    iget v0, p0, Lio/sentry/rrweb/m;->n:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    iget v0, p0, Lio/sentry/rrweb/m;->o:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    filled-new-array/range {v1 .. v14}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([Ljava/lang/Object;)I

    move-result v0

    return v0
.end method

.method public final serialize(Lio/sentry/p1;Lio/sentry/ILogger;)V
    .locals 3

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    const-string v0, "type"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/rrweb/b;->a:Lio/sentry/rrweb/c;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "timestamp"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-wide v1, p0, Lio/sentry/rrweb/b;->b:J

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "data"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    const-string v0, "tag"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/rrweb/m;->c:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    const-string v0, "payload"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    invoke-interface {p1}, Lio/sentry/p1;->beginObject()Lio/sentry/p1;

    const-string v0, "segmentId"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget v1, p0, Lio/sentry/rrweb/m;->d:I

    int-to-long v1, v1

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "size"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-wide v1, p0, Lio/sentry/rrweb/m;->e:J

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "duration"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-wide v1, p0, Lio/sentry/rrweb/m;->f:J

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "encoding"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/rrweb/m;->g:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    const-string v0, "container"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/rrweb/m;->h:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    const-string v0, "height"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget v1, p0, Lio/sentry/rrweb/m;->i:I

    int-to-long v1, v1

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "width"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget v1, p0, Lio/sentry/rrweb/m;->j:I

    int-to-long v1, v1

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "frameCount"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget v1, p0, Lio/sentry/rrweb/m;->k:I

    int-to-long v1, v1

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "frameRate"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget v1, p0, Lio/sentry/rrweb/m;->m:I

    int-to-long v1, v1

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "frameRateType"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/rrweb/m;->l:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    const-string v0, "left"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget v1, p0, Lio/sentry/rrweb/m;->n:I

    int-to-long v1, v1

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "top"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget v1, p0, Lio/sentry/rrweb/m;->o:I

    int-to-long v1, v1

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/rrweb/m;->q:Ljava/util/concurrent/ConcurrentHashMap;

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

    iget-object v2, p0, Lio/sentry/rrweb/m;->q:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2, v1, p1, v1, p2}, Lio/sentry/e;->a(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;Lio/sentry/p1;Ljava/lang/String;Lio/sentry/ILogger;)V

    goto :goto_0

    :cond_0
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/rrweb/m;->r:Ljava/util/concurrent/ConcurrentHashMap;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/rrweb/m;->r:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2, v1, p1, v1, p2}, Lio/sentry/e;->a(Ljava/util/concurrent/ConcurrentHashMap;Ljava/lang/String;Lio/sentry/p1;Ljava/lang/String;Lio/sentry/ILogger;)V

    goto :goto_1

    :cond_1
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/rrweb/m;->p:Ljava/util/HashMap;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/rrweb/m;->p:Ljava/util/HashMap;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p1, v1}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    invoke-interface {p1, p2, v2}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    goto :goto_2

    :cond_2
    invoke-interface {p1}, Lio/sentry/p1;->endObject()Lio/sentry/p1;

    return-void
.end method
