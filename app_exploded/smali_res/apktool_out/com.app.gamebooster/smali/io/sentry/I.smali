.class public final Lio/sentry/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/Y;
.implements Lio/sentry/logger/a;


# instance fields
.field public final a:Lio/sentry/L1;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/L1;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/I;->a:Lio/sentry/L1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public varargs a(Lio/sentry/d;Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/HashMap;
    .locals 9

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lio/sentry/I;->a:Lio/sentry/L1;

    iget-object v2, v1, Lio/sentry/L1;->f:Lio/sentry/n;

    invoke-virtual {v2}, Lio/sentry/n;->getAttributes()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/U1;

    iget-object v4, v3, Lio/sentry/U1;->a:Ljava/lang/String;

    iget-object v3, v3, Lio/sentry/U1;->b:Ljava/lang/Object;

    invoke-static {v3}, Lio/sentry/V1;->inferFrom(Ljava/lang/Object;)Lio/sentry/V1;

    move-result-object v5

    new-instance v6, Lio/sentry/protocol/n;

    invoke-direct {v6, v5, v3}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, v4, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object p1, p1, Lio/sentry/d;->a:Ljava/lang/String;

    const-string v2, "manual"

    invoke-virtual {v2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_1

    new-instance v2, Lio/sentry/protocol/n;

    sget-object v3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {v2, v3, p1}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    const-string p1, "sentry.origin"

    invoke-virtual {v0, p1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    array-length p1, p3

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_1
    if-ge v3, p1, :cond_2

    aget-object v5, p3, v3

    invoke-static {v5}, Lio/sentry/V1;->inferFrom(Ljava/lang/Object;)Lio/sentry/V1;

    move-result-object v6

    const-string v7, "sentry.message.parameter."

    invoke-static {v4, v7}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v7

    new-instance v8, Lio/sentry/protocol/n;

    invoke-direct {v8, v6, v5}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    if-lez v4, :cond_3

    const-string p1, "sentry.message.template"

    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    if-nez p3, :cond_3

    new-instance p3, Lio/sentry/protocol/n;

    sget-object v3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {p3, v3, p2}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, p1, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance p2, Lio/sentry/protocol/n;

    sget-object p3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    iget-object v3, p1, Lio/sentry/protocol/u;->a:Ljava/lang/String;

    invoke-direct {p2, p3, v3}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    const-string v3, "sentry.sdk.name"

    invoke-virtual {v0, v3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Lio/sentry/protocol/n;

    iget-object p1, p1, Lio/sentry/protocol/u;->b:Ljava/lang/String;

    invoke-virtual {p3}, Lio/sentry/V1;->apiName()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p2, p3, p1}, Lio/sentry/protocol/n;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    const-string p1, "sentry.sdk.version"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_5

    new-instance p2, Lio/sentry/protocol/n;

    sget-object p3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {p2, p3, p1}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    const-string p1, "sentry.environment"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    iget-object p1, v1, Lio/sentry/L1;->f:Lio/sentry/n;

    invoke-virtual {p1}, Lio/sentry/n;->p()Lio/sentry/protocol/w;

    move-result-object p1

    sget-object p2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {p2, p1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result p3

    const-string v3, "sentry.replay_id"

    if-nez p3, :cond_6

    new-instance p2, Lio/sentry/protocol/n;

    sget-object p3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-virtual {p1}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p3, p1}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, v3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :cond_6
    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/A1;->p()Lio/sentry/protocol/w;

    move-result-object p1

    invoke-virtual {p2, p1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    new-instance p2, Lio/sentry/protocol/n;

    sget-object p3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-virtual {p1}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p3, p1}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, v3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lio/sentry/protocol/n;

    sget-object p2, Lio/sentry/V1;->BOOLEAN:Lio/sentry/V1;

    sget-object p3, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-direct {p1, p2, p3}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    const-string p2, "sentry._internal.replay_is_buffering"

    invoke-virtual {v0, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    :goto_2
    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_8

    new-instance p2, Lio/sentry/protocol/n;

    sget-object p3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {p2, p3, p1}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    const-string p1, "sentry.release"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    sget-boolean p1, Lio/sentry/util/k;->a:Z

    if-nez p1, :cond_b

    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getServerName()Ljava/lang/String;

    move-result-object p2

    const-string p3, "server.address"

    if-eqz p2, :cond_9

    new-instance p1, Lio/sentry/protocol/n;

    sget-object v2, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {p1, v2, p2}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, p3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    :cond_9
    invoke-virtual {p1}, Lio/sentry/U2;->isAttachServerName()Z

    move-result p1

    if-eqz p1, :cond_b

    invoke-static {}, Lio/sentry/O;->a()Lio/sentry/O;

    move-result-object p1

    iget-wide v3, p1, Lio/sentry/O;->c:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    cmp-long p2, v3, v5

    if-gez p2, :cond_a

    iget-object p2, p1, Lio/sentry/O;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x1

    invoke-virtual {p2, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p2

    if-eqz p2, :cond_a

    invoke-virtual {p1}, Lio/sentry/O;->b()V

    :cond_a
    iget-object p1, p1, Lio/sentry/O;->b:Ljava/lang/String;

    if-eqz p1, :cond_b

    new-instance p2, Lio/sentry/protocol/n;

    sget-object v2, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {p2, v2, p1}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    :goto_3
    iget-object p1, v1, Lio/sentry/L1;->f:Lio/sentry/n;

    invoke-virtual {p1}, Lio/sentry/n;->C()Lio/sentry/protocol/I;

    move-result-object p1

    const-string p2, "user.id"

    if-nez p1, :cond_c

    invoke-virtual {v1}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getDistinctId()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_f

    new-instance p3, Lio/sentry/protocol/n;

    sget-object v1, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {p3, v1, p1}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0

    :cond_c
    iget-object p3, p1, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    if-eqz p3, :cond_d

    new-instance v1, Lio/sentry/protocol/n;

    sget-object v2, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {v1, v2, p3}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {v0, p2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    iget-object p2, p1, Lio/sentry/protocol/I;->c:Ljava/lang/String;

    if-eqz p2, :cond_e

    new-instance p3, Lio/sentry/protocol/n;

    sget-object v1, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {p3, v1, p2}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    const-string p2, "user.name"

    invoke-virtual {v0, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_e
    iget-object p1, p1, Lio/sentry/protocol/I;->a:Ljava/lang/String;

    if-eqz p1, :cond_f

    new-instance p2, Lio/sentry/protocol/n;

    sget-object p3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    invoke-direct {p2, p3, p1}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    const-string p1, "user.email"

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    return-object v0
.end method

.method public varargs e(Lio/sentry/x2;Lio/sentry/d;Ljava/lang/String;[Ljava/lang/Object;)V
    .locals 11

    iget-object v0, p0, Lio/sentry/I;->a:Lio/sentry/L1;

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v1

    iget-object v2, v0, Lio/sentry/L1;->f:Lio/sentry/n;

    :try_start_0
    invoke-virtual {v0}, Lio/sentry/L1;->isEnabled()Z

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p3, "Instance is disabled and this \'logger\' call is a no-op."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-interface {p1, p2, p3, p4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_0
    invoke-virtual {v1}, Lio/sentry/U2;->getLogs()Lio/sentry/M2;

    move-result-object v3

    iget-boolean v3, v3, Lio/sentry/M2;->a:Z

    if-nez v3, :cond_1

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p3, "Sentry Log is disabled and this \'logger\' call is a no-op."

    new-array p4, v4, [Ljava/lang/Object;

    invoke-interface {p1, p2, p3, p4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_1
    if-nez p3, :cond_2

    goto/16 :goto_5

    :cond_2
    invoke-virtual {v1}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v3

    invoke-interface {v3}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v3

    array-length v4, p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v4, :cond_3

    :goto_0
    move-object v0, p3

    goto :goto_1

    :cond_3
    :try_start_1
    invoke-static {p3, p4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v4

    :try_start_2
    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "Error while running log through String.format"

    invoke-interface {v0, v5, v6, v4}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :goto_1
    invoke-virtual {v2}, Lio/sentry/n;->L()LyQ;

    move-result-object v4

    invoke-virtual {v2}, Lio/sentry/n;->c()Lio/sentry/p0;

    move-result-object v5

    if-nez v5, :cond_4

    new-instance v6, Lio/sentry/android/core/g;

    const/16 v7, 0xa

    invoke-direct {v6, v7, v2, v1}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v6}, Lio/sentry/n;->T(Lio/sentry/D1;)LyQ;

    :cond_4
    if-nez v5, :cond_5

    iget-object v6, v4, LyQ;->b:Ljava/lang/Object;

    check-cast v6, Lio/sentry/protocol/w;

    goto :goto_2

    :cond_5
    invoke-interface {v5}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v6

    iget-object v6, v6, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    :goto_2
    if-nez v5, :cond_6

    iget-object v4, v4, LyQ;->c:Ljava/lang/Object;

    check-cast v4, Lio/sentry/j3;

    goto :goto_3

    :cond_6
    invoke-interface {v5}, Lio/sentry/p0;->t()Lio/sentry/h3;

    move-result-object v4

    iget-object v4, v4, Lio/sentry/h3;->b:Lio/sentry/j3;

    :goto_3
    new-instance v5, Lio/sentry/v2;

    invoke-virtual {v3}, Lio/sentry/b2;->d()J

    move-result-wide v7

    long-to-double v7, v7

    const-wide v9, 0x41cdcd6500000000L    # 1.0E9

    div-double/2addr v7, v9

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    invoke-direct {v5, v6, v3, v0, p1}, Lio/sentry/v2;-><init>(Lio/sentry/protocol/w;Ljava/lang/Double;Ljava/lang/String;Lio/sentry/x2;)V

    iput-object v4, v5, Lio/sentry/v2;->b:Lio/sentry/j3;

    invoke-virtual {p0, p2, p3, p4}, Lio/sentry/I;->a(Lio/sentry/d;Ljava/lang/String;[Ljava/lang/Object;)Ljava/util/HashMap;

    move-result-object p2

    iput-object p2, v5, Lio/sentry/v2;->g:Ljava/util/Map;

    invoke-virtual {p1}, Lio/sentry/x2;->getSeverityNumber()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, v5, Lio/sentry/v2;->f:Ljava/lang/Integer;

    invoke-virtual {v2}, Lio/sentry/n;->N()Lio/sentry/k0;

    move-result-object p1

    invoke-interface {p1, v5, v2}, Lio/sentry/k0;->e(Lio/sentry/v2;Lio/sentry/f0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_5

    :goto_4
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string p4, "Error while capturing log event"

    invoke-interface {p2, p3, p4, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_5
    return-void
.end method

.method public j(Lio/sentry/protocol/k;Lio/sentry/L;)Lio/sentry/protocol/w;
    .locals 5

    iget-object v0, p0, Lio/sentry/I;->a:Lio/sentry/L1;

    iget-object v1, v0, Lio/sentry/L1;->f:Lio/sentry/n;

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v0}, Lio/sentry/L1;->isEnabled()Z

    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "Instance is disabled and this \'captureFeedback\' call is a no-op."

    new-array v1, v4, [Ljava/lang/Object;

    invoke-interface {p1, p2, v0, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    iget-object v3, p1, Lio/sentry/protocol/k;->a:Ljava/lang/String;

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "captureFeedback called with empty message."

    new-array v1, v4, [Ljava/lang/Object;

    invoke-interface {p1, p2, v0, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    :try_start_0
    invoke-virtual {v1}, Lio/sentry/n;->N()Lio/sentry/k0;

    move-result-object v3

    invoke-interface {v3, p1, p2, v1}, Lio/sentry/k0;->j(Lio/sentry/protocol/k;Lio/sentry/L;Lio/sentry/f0;)Lio/sentry/protocol/w;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    invoke-virtual {v0}, Lio/sentry/L1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Error while capturing feedback: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, Lio/sentry/protocol/k;->a:Ljava/lang/String;

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, v1, p1, p2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-object v2
.end method
