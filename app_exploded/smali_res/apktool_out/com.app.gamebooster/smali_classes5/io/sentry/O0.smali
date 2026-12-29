.class public final Lio/sentry/O0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/F;
.implements Ljava/io/Closeable;


# instance fields
.field public final a:Lio/sentry/U2;

.field public final b:Lio/sentry/l2;

.field public final c:Lio/sentry/l2;

.field public volatile d:Lio/sentry/O;


# direct methods
.method public constructor <init>(Lio/sentry/U2;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/O0;->d:Lio/sentry/O;

    iput-object p1, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    new-instance v0, Lio/sentry/W1;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Lio/sentry/W1;-><init>(Ljava/lang/Object;I)V

    new-instance p1, Lio/sentry/l2;

    invoke-direct {p1, v0}, Lio/sentry/l2;-><init>(Lio/sentry/W1;)V

    iput-object p1, p0, Lio/sentry/O0;->c:Lio/sentry/l2;

    new-instance p1, Lio/sentry/l2;

    invoke-direct {p1, v0}, Lio/sentry/l2;-><init>(Lio/sentry/W1;)V

    iput-object p1, p0, Lio/sentry/O0;->b:Lio/sentry/l2;

    return-void
.end method


# virtual methods
.method public final c(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/W2;
    .locals 1

    iget-object v0, p1, Lio/sentry/Y1;->h:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "java"

    iput-object v0, p1, Lio/sentry/Y1;->h:Ljava/lang/String;

    :cond_0
    invoke-virtual {p0, p1, p2}, Lio/sentry/O0;->p(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p0, p1}, Lio/sentry/O0;->i(Lio/sentry/Y1;)V

    iget-object p2, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p2

    iget-object p2, p2, Lio/sentry/Y2;->n:Lio/sentry/protocol/u;

    if-eqz p2, :cond_1

    iput-object p2, p1, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    :cond_1
    return-object p1
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, Lio/sentry/O0;->d:Lio/sentry/O;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lio/sentry/O0;->d:Lio/sentry/O;

    iget-object v0, v0, Lio/sentry/O;->f:Ljava/util/concurrent/ThreadPoolExecutor;

    invoke-virtual {v0}, Ljava/util/concurrent/ThreadPoolExecutor;->shutdown()V

    :cond_0
    return-void
.end method

.method public final e(Lio/sentry/v2;)Lio/sentry/v2;
    .locals 0

    return-object p1
.end method

.method public final g(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;
    .locals 9

    iget-object v0, p1, Lio/sentry/Y1;->h:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "java"

    iput-object v0, p1, Lio/sentry/Y1;->h:Ljava/lang/String;

    :cond_0
    iget-object v2, p1, Lio/sentry/Y1;->j:Ljava/lang/Throwable;

    if-eqz v2, :cond_1

    new-instance v3, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v0, -0x1

    invoke-direct {v3, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    new-instance v4, Ljava/util/HashSet;

    invoke-direct {v4}, Ljava/util/HashSet;-><init>()V

    new-instance v5, Ljava/util/ArrayDeque;

    invoke-direct {v5}, Ljava/util/ArrayDeque;-><init>()V

    const/4 v6, 0x0

    iget-object v1, p0, Lio/sentry/O0;->c:Lio/sentry/l2;

    invoke-virtual/range {v1 .. v6}, Lio/sentry/l2;->a(Ljava/lang/Throwable;Ljava/util/concurrent/atomic/AtomicInteger;Ljava/util/HashSet;Ljava/util/ArrayDeque;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v5}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance v1, Lio/sentry/J0;

    invoke-direct {v1, v0}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v1, p1, Lio/sentry/k2;->t:Lio/sentry/J0;

    :cond_1
    iget-object v0, p1, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    iget-object v1, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-static {v0, v1}, Lio/sentry/protocol/f;->a(Lio/sentry/protocol/f;Lio/sentry/U2;)Lio/sentry/protocol/f;

    move-result-object v0

    if-eqz v0, :cond_2

    iput-object v0, p1, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    :cond_2
    invoke-virtual {v1}, Lio/sentry/U2;->getModulesLoader()Lio/sentry/internal/modules/a;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/internal/modules/a;->a()Ljava/util/Map;

    move-result-object v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget-object v2, p1, Lio/sentry/k2;->y:Ljava/util/AbstractMap;

    if-nez v2, :cond_4

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    iput-object v2, p1, Lio/sentry/k2;->y:Ljava/util/AbstractMap;

    goto :goto_0

    :cond_4
    invoke-interface {v2, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :goto_0
    invoke-virtual {p0, p1, p2}, Lio/sentry/O0;->p(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-virtual {p0, p1}, Lio/sentry/O0;->i(Lio/sentry/Y1;)V

    invoke-virtual {p1}, Lio/sentry/k2;->e()Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_d

    invoke-virtual {p1}, Lio/sentry/k2;->d()Ljava/util/ArrayList;

    move-result-object v0

    const/4 v2, 0x0

    if-eqz v0, :cond_7

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_7

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move-object v4, v2

    :cond_5
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lio/sentry/protocol/v;

    iget-object v6, v5, Lio/sentry/protocol/v;->f:Lio/sentry/protocol/o;

    if-eqz v6, :cond_5

    iget-object v6, v5, Lio/sentry/protocol/v;->d:Ljava/lang/Long;

    if-eqz v6, :cond_5

    if-nez v4, :cond_6

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    :cond_6
    iget-object v5, v5, Lio/sentry/protocol/v;->d:Ljava/lang/Long;

    invoke-interface {v4, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_7
    move-object v4, v2

    :cond_8
    invoke-virtual {v1}, Lio/sentry/U2;->isAttachThreads()Z

    move-result v3

    const-string v5, "sentry:typeCheckHint"

    const/4 v6, 0x0

    iget-object v7, p0, Lio/sentry/O0;->b:Lio/sentry/l2;

    if-nez v3, :cond_b

    const-class v3, Lio/sentry/hints/a;

    invoke-virtual {p2, v5}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v3, v8}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_9

    goto :goto_2

    :cond_9
    invoke-virtual {v1}, Lio/sentry/U2;->isAttachStacktrace()Z

    move-result v3

    if-eqz v3, :cond_d

    if-eqz v0, :cond_a

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_d

    :cond_a
    const-class v0, Lio/sentry/hints/d;

    invoke-virtual {p2, v5}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_d

    invoke-virtual {v1}, Lio/sentry/U2;->isAttachStacktrace()Z

    move-result p2

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7, v0, v2, v6, p2}, Lio/sentry/l2;->b(Ljava/util/Map;Ljava/util/ArrayList;ZZ)Ljava/util/ArrayList;

    move-result-object p2

    new-instance v0, Lio/sentry/J0;

    invoke-direct {v0, p2}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v0, p1, Lio/sentry/k2;->s:Lio/sentry/J0;

    return-object p1

    :cond_b
    :goto_2
    invoke-virtual {p2, v5}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {v1}, Lio/sentry/U2;->isAttachStacktrace()Z

    move-result v0

    instance-of v1, p2, Lio/sentry/hints/a;

    if-eqz v1, :cond_c

    check-cast p2, Lio/sentry/hints/a;

    invoke-interface {p2}, Lio/sentry/hints/a;->c()Z

    move-result v6

    const/4 v0, 0x1

    :cond_c
    invoke-static {}, Ljava/lang/Thread;->getAllStackTraces()Ljava/util/Map;

    move-result-object p2

    invoke-virtual {v7, p2, v4, v6, v0}, Lio/sentry/l2;->b(Ljava/util/Map;Ljava/util/ArrayList;ZZ)Ljava/util/ArrayList;

    move-result-object p2

    new-instance v0, Lio/sentry/J0;

    invoke-direct {v0, p2}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v0, p1, Lio/sentry/k2;->s:Lio/sentry/J0;

    :cond_d
    return-object p1
.end method

.method public final h(Lio/sentry/protocol/F;Lio/sentry/L;)Lio/sentry/protocol/F;
    .locals 2

    iget-object v0, p1, Lio/sentry/Y1;->h:Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "java"

    iput-object v0, p1, Lio/sentry/Y1;->h:Ljava/lang/String;

    :cond_0
    iget-object v0, p1, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    iget-object v1, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-static {v0, v1}, Lio/sentry/protocol/f;->a(Lio/sentry/protocol/f;Lio/sentry/U2;)Lio/sentry/protocol/f;

    move-result-object v0

    if-eqz v0, :cond_1

    iput-object v0, p1, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lio/sentry/O0;->p(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-virtual {p0, p1}, Lio/sentry/O0;->i(Lio/sentry/Y1;)V

    :cond_2
    return-object p1
.end method

.method public final i(Lio/sentry/Y1;)V
    .locals 5

    iget-object v0, p1, Lio/sentry/Y1;->f:Ljava/lang/String;

    if-nez v0, :cond_0

    iget-object v0, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y1;->f:Ljava/lang/String;

    :cond_0
    iget-object v0, p1, Lio/sentry/Y1;->g:Ljava/lang/String;

    if-nez v0, :cond_1

    iget-object v0, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y1;->g:Ljava/lang/String;

    :cond_1
    iget-object v0, p1, Lio/sentry/Y1;->k:Ljava/lang/String;

    if-nez v0, :cond_2

    iget-object v0, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getServerName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y1;->k:Ljava/lang/String;

    :cond_2
    iget-object v0, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->isAttachServerName()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p1, Lio/sentry/Y1;->k:Ljava/lang/String;

    if-nez v0, :cond_5

    iget-object v0, p0, Lio/sentry/O0;->d:Lio/sentry/O;

    if-nez v0, :cond_3

    invoke-static {}, Lio/sentry/O;->a()Lio/sentry/O;

    move-result-object v0

    iput-object v0, p0, Lio/sentry/O0;->d:Lio/sentry/O;

    :cond_3
    iget-object v0, p0, Lio/sentry/O0;->d:Lio/sentry/O;

    if-eqz v0, :cond_5

    iget-object v0, p0, Lio/sentry/O0;->d:Lio/sentry/O;

    iget-wide v1, v0, Lio/sentry/O;->c:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    cmp-long v1, v1, v3

    if-gez v1, :cond_4

    iget-object v1, v0, Lio/sentry/O;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {v0}, Lio/sentry/O;->b()V

    :cond_4
    iget-object v0, v0, Lio/sentry/O;->b:Ljava/lang/String;

    iput-object v0, p1, Lio/sentry/Y1;->k:Ljava/lang/String;

    :cond_5
    iget-object v0, p1, Lio/sentry/Y1;->l:Ljava/lang/String;

    if-nez v0, :cond_6

    iget-object v0, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getDist()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y1;->l:Ljava/lang/String;

    :cond_6
    iget-object v0, p1, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    if-nez v0, :cond_7

    iget-object v0, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y1;->c:Lio/sentry/protocol/u;

    :cond_7
    iget-object v0, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    iget-object v1, p1, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    if-nez v1, :cond_8

    invoke-virtual {v0}, Lio/sentry/U2;->getTags()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/sentry/Y1;->c(Ljava/util/Map;)V

    goto :goto_1

    :cond_8
    invoke-virtual {v0}, Lio/sentry/U2;->getTags()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_9
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    iget-object v2, p1, Lio/sentry/Y1;->e:Ljava/util/AbstractMap;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v2, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_9

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p1, v2, v1}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_a
    :goto_1
    iget-object v0, p1, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    if-nez v0, :cond_b

    new-instance v0, Lio/sentry/protocol/I;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p1, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    :cond_b
    iget-object p1, v0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    if-nez p1, :cond_c

    iget-object p1, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {p1}, Lio/sentry/U2;->isSendDefaultPii()Z

    move-result p1

    if-eqz p1, :cond_c

    const-string p1, "{{auto}}"

    iput-object p1, v0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    :cond_c
    return-void
.end method

.method public final p(Lio/sentry/Y1;Lio/sentry/L;)Z
    .locals 2

    invoke-static {p2}, Lio/sentry/util/b;->v(Lio/sentry/L;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    iget-object p2, p0, Lio/sentry/O0;->a:Lio/sentry/U2;

    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    iget-object p1, p1, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v1, "Event was cached so not applying data relevant to the current app execution/version: %s"

    invoke-interface {p2, v0, v1, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 p1, 0x0

    return p1
.end method
