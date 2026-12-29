.class public final Lio/sentry/W2;
.super Lio/sentry/Y1;
.source "SourceFile"

# interfaces
.implements Lio/sentry/M0;


# instance fields
.field public A:Ljava/util/HashMap;

.field public p:Ljava/io/File;

.field public q:Ljava/lang/String;

.field public r:Lio/sentry/V2;

.field public s:Lio/sentry/protocol/w;

.field public t:I

.field public u:Ljava/util/Date;

.field public v:Ljava/util/Date;

.field public w:Ljava/util/List;

.field public x:Ljava/util/List;

.field public y:Ljava/util/List;

.field public z:Ljava/util/List;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lio/sentry/Y1;-><init>()V

    new-instance v0, Lio/sentry/protocol/w;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/W2;->s:Lio/sentry/protocol/w;

    const-string v0, "replay_event"

    iput-object v0, p0, Lio/sentry/W2;->q:Ljava/lang/String;

    sget-object v0, Lio/sentry/V2;->SESSION:Lio/sentry/V2;

    iput-object v0, p0, Lio/sentry/W2;->r:Lio/sentry/V2;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/W2;->x:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/W2;->y:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/W2;->z:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lio/sentry/W2;->w:Ljava/util/List;

    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    iput-object v0, p0, Lio/sentry/W2;->u:Ljava/util/Date;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_2

    const-class v2, Lio/sentry/W2;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    if-eq v2, v3, :cond_1

    goto :goto_0

    :cond_1
    check-cast p1, Lio/sentry/W2;

    iget v2, p0, Lio/sentry/W2;->t:I

    iget v3, p1, Lio/sentry/W2;->t:I

    if-ne v2, v3, :cond_2

    iget-object v2, p0, Lio/sentry/W2;->q:Ljava/lang/String;

    iget-object v3, p1, Lio/sentry/W2;->q:Ljava/lang/String;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/sentry/W2;->r:Lio/sentry/V2;

    iget-object v3, p1, Lio/sentry/W2;->r:Lio/sentry/V2;

    if-ne v2, v3, :cond_2

    iget-object v2, p0, Lio/sentry/W2;->s:Lio/sentry/protocol/w;

    iget-object v3, p1, Lio/sentry/W2;->s:Lio/sentry/protocol/w;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/sentry/W2;->w:Ljava/util/List;

    iget-object v3, p1, Lio/sentry/W2;->w:Ljava/util/List;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/sentry/W2;->x:Ljava/util/List;

    iget-object v3, p1, Lio/sentry/W2;->x:Ljava/util/List;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/sentry/W2;->y:Ljava/util/List;

    iget-object v3, p1, Lio/sentry/W2;->y:Ljava/util/List;

    invoke-static {v2, v3}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    iget-object v2, p0, Lio/sentry/W2;->z:Ljava/util/List;

    iget-object p1, p1, Lio/sentry/W2;->z:Ljava/util/List;

    invoke-static {v2, p1}, Lio/sentry/util/b;->i(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return v0

    :cond_2
    :goto_0
    return v1
.end method

.method public final hashCode()I
    .locals 8

    iget-object v0, p0, Lio/sentry/W2;->q:Ljava/lang/String;

    iget-object v1, p0, Lio/sentry/W2;->r:Lio/sentry/V2;

    iget-object v2, p0, Lio/sentry/W2;->s:Lio/sentry/protocol/w;

    iget v3, p0, Lio/sentry/W2;->t:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iget-object v4, p0, Lio/sentry/W2;->w:Ljava/util/List;

    iget-object v5, p0, Lio/sentry/W2;->x:Ljava/util/List;

    iget-object v6, p0, Lio/sentry/W2;->y:Ljava/util/List;

    iget-object v7, p0, Lio/sentry/W2;->z:Ljava/util/List;

    filled-new-array/range {v0 .. v7}, [Ljava/lang/Object;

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

    iget-object v1, p0, Lio/sentry/W2;->q:Ljava/lang/String;

    invoke-interface {v0, v1}, Lio/sentry/p1;->n(Ljava/lang/String;)Lio/sentry/p1;

    const-string v0, "replay_type"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/W2;->r:Lio/sentry/V2;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    const-string v0, "segment_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget v1, p0, Lio/sentry/W2;->t:I

    int-to-long v1, v1

    invoke-interface {v0, v1, v2}, Lio/sentry/p1;->b(J)Lio/sentry/p1;

    const-string v0, "timestamp"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/W2;->u:Ljava/util/Date;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    iget-object v0, p0, Lio/sentry/W2;->s:Lio/sentry/protocol/w;

    if-eqz v0, :cond_0

    const-string v0, "replay_id"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/W2;->s:Lio/sentry/protocol/w;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_0
    iget-object v0, p0, Lio/sentry/W2;->v:Ljava/util/Date;

    if-eqz v0, :cond_1

    const-string v0, "replay_start_timestamp"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/W2;->v:Ljava/util/Date;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_1
    iget-object v0, p0, Lio/sentry/W2;->w:Ljava/util/List;

    if-eqz v0, :cond_2

    const-string v0, "urls"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/W2;->w:Ljava/util/List;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_2
    iget-object v0, p0, Lio/sentry/W2;->x:Ljava/util/List;

    if-eqz v0, :cond_3

    const-string v0, "error_ids"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/W2;->x:Ljava/util/List;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_3
    iget-object v0, p0, Lio/sentry/W2;->y:Ljava/util/List;

    if-eqz v0, :cond_4

    const-string v0, "trace_ids"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/W2;->y:Ljava/util/List;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_4
    iget-object v0, p0, Lio/sentry/W2;->z:Ljava/util/List;

    if-eqz v0, :cond_5

    const-string v0, "segment_names"

    invoke-interface {p1, v0}, Lio/sentry/p1;->l(Ljava/lang/String;)Lio/sentry/p1;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/W2;->z:Ljava/util/List;

    invoke-interface {v0, p2, v1}, Lio/sentry/p1;->u(Lio/sentry/ILogger;Ljava/lang/Object;)Lio/sentry/p1;

    :cond_5
    invoke-static {p0, p1, p2}, Lio/sentry/config/a;->O(Lio/sentry/Y1;Lio/sentry/p1;Lio/sentry/ILogger;)V

    iget-object v0, p0, Lio/sentry/W2;->A:Ljava/util/HashMap;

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

    iget-object v2, p0, Lio/sentry/W2;->A:Ljava/util/HashMap;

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
