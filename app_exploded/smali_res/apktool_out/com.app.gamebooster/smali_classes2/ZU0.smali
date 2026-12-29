.class public final LZU0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LbH;
.implements LdZ0;


# instance fields
.field public a:J

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LCl2;Lm32;)V
    .locals 2

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    .line 10
    iput-object p1, p0, LZU0;->d:Ljava/lang/Object;

    .line 11
    new-instance v0, LH9;

    .line 12
    new-instance v1, LQ71;

    invoke-direct {v1, p0, p1}, LQ71;-><init>(LZU0;LCl2;)V

    .line 13
    invoke-direct {v0, v1}, LH9;-><init>(LQ71;)V

    iput-object v0, p0, LZU0;->b:Ljava/lang/Object;

    .line 14
    new-instance v0, LH9;

    .line 15
    new-instance v1, LQ71;

    invoke-direct {v1, p0, p1}, LQ71;-><init>(LZU0;LCl2;)V

    .line 16
    invoke-direct {v0, v1}, LH9;-><init>(LQ71;)V

    iput-object v0, p0, LZU0;->c:Ljava/lang/Object;

    .line 17
    iput-object p2, p0, LZU0;->e:Ljava/lang/Object;

    .line 18
    invoke-interface {p2}, Lm32;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LeZ0;

    const-string p2, "mMemoryCacheParamsSupplier returned null"

    .line 19
    invoke-static {p1, p2}, LGa2;->n(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LZU0;->f:Ljava/lang/Object;

    .line 20
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide p1

    iput-wide p1, p0, LZU0;->a:J

    return-void
.end method

.method public constructor <init>(Lio/sentry/p0;Ljava/io/File;Lio/sentry/U2;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lio/sentry/l3;->OK:Lio/sentry/l3;

    iput-object v0, p0, LZU0;->e:Ljava/lang/Object;

    .line 3
    iput-object p1, p0, LZU0;->b:Ljava/lang/Object;

    .line 4
    iput-object p2, p0, LZU0;->c:Ljava/lang/Object;

    .line 5
    iput-object p3, p0, LZU0;->d:Ljava/lang/Object;

    .line 6
    new-instance p1, Lio/sentry/W1;

    const/4 p2, 0x1

    invoke-direct {p1, p3, p2}, Lio/sentry/W1;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LZU0;->f:Ljava/lang/Object;

    .line 7
    invoke-static {}, Lio/sentry/r2;->d()Lio/sentry/r2;

    move-result-object p1

    const-string p2, "FileIO"

    invoke-virtual {p1, p2}, Lio/sentry/r2;->a(Ljava/lang/String;)V

    return-void
.end method

.method public static i(LaH;)V
    .locals 2

    if-eqz p0, :cond_0

    iget-object v0, p0, LaH;->e:LT41;

    if-eqz v0, :cond_0

    iget-object p0, p0, LaH;->a:Ljava/lang/Object;

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, LT41;->z(Ljava/lang/Object;Z)V

    :cond_0
    return-void
.end method


# virtual methods
.method public a(LRq1;)I
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0, p1}, LH9;->v(LRq1;)Ljava/util/ArrayList;

    move-result-object v0

    iget-object v1, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v1, LH9;

    invoke-virtual {v1, p1}, LH9;->v(LRq1;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p0, p1}, LZU0;->f(Ljava/util/ArrayList;)V

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LaH;

    invoke-virtual {p0, v2}, LZU0;->m(LaH;)LAN;

    move-result-object v2

    invoke-static {v2}, LAN;->h(LAN;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LaH;

    invoke-static {v1}, LZU0;->i(LaH;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LZU0;->j()V

    invoke-virtual {p0}, LZU0;->g()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I

    move-result p1

    return p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized b(Lm;)Z
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0, p1}, LH9;->m(Lm;)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    xor-int/lit8 p1, p1, 0x1

    monitor-exit p0

    return p1

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public c(Ljava/lang/Object;LAN;LT41;)LAN;
    .locals 7

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, LZU0;->j()V

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0, p1}, LH9;->u(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaH;

    iget-object v1, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v1, LH9;

    invoke-virtual {v1, p1}, LH9;->u(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LaH;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_0

    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-boolean v4, v1, LaH;->d:Z

    xor-int/2addr v4, v2

    invoke-static {v4}, LGa2;->o(Z)V

    iput-boolean v2, v1, LaH;->d:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p0

    invoke-virtual {p0, v1}, LZU0;->m(LaH;)LAN;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw p1

    :cond_0
    move-object v1, v3

    :goto_0
    invoke-virtual {p2}, LAN;->p()Ljava/lang/Object;

    move-result-object v4

    iget-object v5, p0, LZU0;->d:Ljava/lang/Object;

    check-cast v5, LCl2;

    invoke-interface {v5, v4}, LCl2;->g(Ljava/lang/Object;)I

    move-result v4

    monitor-enter p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    iget-object v5, p0, LZU0;->f:Ljava/lang/Object;

    check-cast v5, LeZ0;

    iget v5, v5, LeZ0;->d:I

    if-gt v4, v5, :cond_1

    monitor-enter p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :try_start_6
    iget-object v5, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v5, LH9;

    invoke-virtual {v5}, LH9;->j()I

    move-result v5

    iget-object v6, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v6, LH9;

    invoke-virtual {v6}, LH9;->j()I

    move-result v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    sub-int/2addr v5, v6

    :try_start_7
    monitor-exit p0

    iget-object v6, p0, LZU0;->f:Ljava/lang/Object;

    check-cast v6, LeZ0;

    iget v6, v6, LeZ0;->b:I

    sub-int/2addr v6, v2

    if-gt v5, v6, :cond_1

    monitor-enter p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :try_start_8
    iget-object v5, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v5, LH9;

    invoke-virtual {v5}, LH9;->o()I

    move-result v5

    iget-object v6, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v6, LH9;

    invoke-virtual {v6}, LH9;->o()I

    move-result v6
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    sub-int/2addr v5, v6

    :try_start_9
    monitor-exit p0

    iget-object v6, p0, LZU0;->f:Ljava/lang/Object;

    check-cast v6, LeZ0;

    iget v6, v6, LeZ0;->a:I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    sub-int/2addr v6, v4

    if-gt v5, v6, :cond_1

    goto :goto_1

    :catchall_2
    move-exception p1

    goto :goto_2

    :catchall_3
    move-exception p1

    :try_start_a
    monitor-exit p0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    :try_start_b
    throw p1
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    :catchall_4
    move-exception p1

    :try_start_c
    monitor-exit p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    :try_start_d
    throw p1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_2

    :cond_1
    const/4 v2, 0x0

    :goto_1
    :try_start_e
    monitor-exit p0

    if-eqz v2, :cond_2

    new-instance v2, LaH;

    const/4 v3, -0x1

    invoke-direct {v2, p1, p2, p3, v3}, LaH;-><init>(Ljava/lang/Object;LAN;LT41;I)V

    iget-object p2, p0, LZU0;->c:Ljava/lang/Object;

    check-cast p2, LH9;

    invoke-virtual {p2, p1, v2}, LH9;->t(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0, v2}, LZU0;->k(LaH;)LAN;

    move-result-object v3

    :cond_2
    monitor-exit p0
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_0

    invoke-static {v1}, LAN;->h(LAN;)V

    invoke-static {v0}, LZU0;->i(LaH;)V

    invoke-virtual {p0}, LZU0;->g()V

    return-object v3

    :goto_2
    :try_start_f
    monitor-exit p0
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    :try_start_10
    throw p1

    :goto_3
    monitor-exit p0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    throw p1
.end method

.method public d(Ljava/io/Closeable;)V
    .locals 2

    iget-object v0, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/p0;

    :try_start_0
    invoke-interface {p1}, Ljava/io/Closeable;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, LZU0;->e()V

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :catch_0
    move-exception p1

    :try_start_1
    sget-object v1, Lio/sentry/l3;->INTERNAL_ERROR:Lio/sentry/l3;

    iput-object v1, p0, LZU0;->e:Ljava/lang/Object;

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Lio/sentry/p0;->h(Ljava/lang/Exception;)V

    :cond_0
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    invoke-virtual {p0}, LZU0;->e()V

    throw p1
.end method

.method public e()V
    .locals 8

    iget-object v0, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v1, p0, LZU0;->d:Ljava/lang/Object;

    check-cast v1, Lio/sentry/U2;

    iget-object v2, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/p0;

    if-eqz v2, :cond_c

    iget-wide v3, p0, LZU0;->a:J

    invoke-static {v3, v4}, Lio/sentry/util/q;->a(J)Ljava/lang/String;

    move-result-object v3

    if-eqz v0, :cond_2

    iget-wide v3, p0, LZU0;->a:J

    invoke-static {v3, v4}, Lio/sentry/util/q;->a(J)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Lio/sentry/U2;->isSendDefaultPii()Z

    move-result v4

    const-string v5, " ("

    const-string v6, ")"

    if-eqz v4, :cond_0

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v4

    const/16 v7, 0x2e

    invoke-virtual {v4, v7}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v4

    if-lez v4, :cond_1

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->length()I

    move-result v7

    add-int/lit8 v7, v7, -0x1

    if-ge v4, v7, :cond_1

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    const-string v7, "***"

    invoke-static {v7, v4, v5, v3, v6}, LLz;->k(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_0

    :cond_1
    const-string v4, "*** ("

    invoke-static {v4, v3, v6}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    :goto_0
    invoke-interface {v2, v3}, Lio/sentry/p0;->f(Ljava/lang/String;)V

    invoke-virtual {v1}, Lio/sentry/U2;->isSendDefaultPii()Z

    move-result v3

    if-eqz v3, :cond_3

    const-string v3, "file.path"

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v2, v0, v3}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-interface {v2, v3}, Lio/sentry/p0;->f(Ljava/lang/String;)V

    :cond_3
    :goto_1
    iget-wide v3, p0, LZU0;->a:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v3, "file.size"

    invoke-interface {v2, v0, v3}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Lio/sentry/U2;->getThreadChecker()Lio/sentry/util/thread/a;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/util/thread/a;->a()Z

    move-result v0

    const-string v1, "blocked_main_thread"

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-interface {v2, v3, v1}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v0, :cond_b

    iget-object v0, p0, LZU0;->f:Ljava/lang/Object;

    check-cast v0, Lio/sentry/W1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/lang/Exception;

    invoke-direct {v1}, Ljava/lang/Exception;-><init>()V

    invoke-virtual {v1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v1

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3}, Lio/sentry/W1;->i([Ljava/lang/StackTraceElement;Z)Ljava/util/ArrayList;

    move-result-object v0

    if-nez v0, :cond_4

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    goto/16 :goto_4

    :cond_4
    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_5
    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    move-object v5, v4

    check-cast v5, Lio/sentry/protocol/A;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v5, v5, Lio/sentry/protocol/A;->k:Ljava/lang/Boolean;

    invoke-virtual {v6, v5}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_8

    :cond_7
    move-object v0, v1

    goto :goto_4

    :cond_8
    new-instance v1, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_9
    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_7

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lio/sentry/protocol/A;

    iget-object v4, v4, Lio/sentry/protocol/A;->f:Ljava/lang/String;

    if-eqz v4, :cond_a

    const-string v5, "sun."

    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_9

    const-string v5, "java."

    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_9

    const-string v5, "android."

    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_9

    const-string v5, "com.android."

    invoke-virtual {v4, v5}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_a

    goto :goto_3

    :cond_a
    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :goto_4
    const-string v1, "call_stack"

    invoke-interface {v2, v0, v1}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_b
    iget-object v0, p0, LZU0;->e:Ljava/lang/Object;

    check-cast v0, Lio/sentry/l3;

    invoke-interface {v2, v0}, Lio/sentry/p0;->l(Lio/sentry/l3;)V

    :cond_c
    return-void
.end method

.method public declared-synchronized f(Ljava/util/ArrayList;)V
    .locals 3

    monitor-enter p0

    if-eqz p1, :cond_0

    :try_start_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaH;

    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean v1, v0, LaH;->d:Z

    const/4 v2, 0x1

    xor-int/2addr v1, v2

    invoke-static {v1}, LGa2;->o(Z)V

    iput-boolean v2, v0, LaH;->d:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_0

    :catchall_0
    move-exception p1

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p1

    :catchall_1
    move-exception p1

    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1

    :cond_0
    monitor-exit p0

    return-void
.end method

.method public g()V
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LZU0;->f:Ljava/lang/Object;

    check-cast v0, LeZ0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, LZU0;->f:Ljava/lang/Object;

    check-cast v0, LeZ0;

    iget v0, v0, LeZ0;->b:I

    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v1, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v1, LH9;

    invoke-virtual {v1}, LH9;->j()I

    move-result v1

    iget-object v2, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v2, LH9;

    invoke-virtual {v2}, LH9;->j()I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    sub-int/2addr v1, v2

    :try_start_2
    monitor-exit p0

    sub-int/2addr v0, v1

    const v1, 0x7fffffff

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget-object v1, p0, LZU0;->f:Ljava/lang/Object;

    check-cast v1, LeZ0;

    iget v2, v1, LeZ0;->c:I

    iget v1, v1, LeZ0;->a:I

    monitor-enter p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v3, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v3, LH9;

    invoke-virtual {v3}, LH9;->o()I

    move-result v3

    iget-object v4, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v4, LH9;

    invoke-virtual {v4}, LH9;->o()I

    move-result v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    sub-int/2addr v3, v4

    :try_start_4
    monitor-exit p0

    sub-int/2addr v1, v3

    invoke-static {v2, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-virtual {p0, v0, v1}, LZU0;->n(II)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {p0, v0}, LZU0;->f(Ljava/util/ArrayList;)V

    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LaH;

    invoke-virtual {p0, v2}, LZU0;->m(LaH;)LAN;

    move-result-object v2

    invoke-static {v2}, LAN;->h(LAN;)V

    goto :goto_0

    :cond_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LaH;

    invoke-static {v1}, LZU0;->i(LaH;)V

    goto :goto_1

    :cond_1
    return-void

    :catchall_0
    move-exception v0

    goto :goto_2

    :catchall_1
    move-exception v0

    :try_start_5
    monitor-exit p0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :catchall_2
    move-exception v0

    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :try_start_8
    throw v0

    :goto_2
    monitor-exit p0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    throw v0
.end method

.method public get(Ljava/lang/Object;)LAN;
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0, p1}, LH9;->u(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaH;

    iget-object v1, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v1, LH9;

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v2, v1, LH9;->d:Ljava/lang/Object;

    check-cast v2, Ljava/util/LinkedHashMap;

    invoke-virtual {v2, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit v1

    check-cast p1, LaH;

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, LZU0;->k(LaH;)LAN;

    move-result-object p1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {v0}, LZU0;->i(LaH;)V

    invoke-virtual {p0}, LZU0;->j()V

    invoke-virtual {p0}, LZU0;->g()V

    return-object p1

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw p1

    :goto_1
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public h(Ljava/lang/Object;LAN;)LAN;
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, v0}, LZU0;->c(Ljava/lang/Object;LAN;LT41;)LAN;

    move-result-object p1

    return-object p1
.end method

.method public declared-synchronized j()V
    .locals 4

    monitor-enter p0

    :try_start_0
    iget-wide v0, p0, LZU0;->a:J

    iget-object v2, p0, LZU0;->f:Ljava/lang/Object;

    check-cast v2, LeZ0;

    iget-wide v2, v2, LeZ0;->e:J

    add-long/2addr v0, v2

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    cmp-long v0, v0, v2

    if-lez v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LZU0;->a:J

    iget-object v0, p0, LZU0;->e:Ljava/lang/Object;

    check-cast v0, Lm32;

    invoke-interface {v0}, Lm32;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LeZ0;

    const-string v1, "mMemoryCacheParamsSupplier returned null"

    invoke-static {v0, v1}, LGa2;->n(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, LZU0;->f:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public declared-synchronized k(LaH;)LAN;
    .locals 3

    monitor-enter p0

    :try_start_0
    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-boolean v0, p1, LaH;->d:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, LGa2;->o(Z)V

    iget v0, p1, LaH;->c:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p1, LaH;->c:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p0

    iget-object v0, p1, LaH;->b:LAN;

    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    new-instance v1, LQz0;

    const/4 v2, 0x0

    invoke-direct {v1, v2, p0, p1}, LQz0;-><init>(ZLjava/lang/Object;Ljava/lang/Object;)V

    sget-object p1, LAN;->f:LY81;

    invoke-static {v0, v1, p1}, LAN;->G(Ljava/lang/Object;LYH1;LXy;)LAN;

    move-result-object p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-object p1

    :catchall_0
    move-exception p1

    goto :goto_0

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw p1

    :goto_0
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public l(Lio/sentry/instrumentation/file/a;)Ljava/lang/Object;
    .locals 5

    :try_start_0
    invoke-interface {p1}, Lio/sentry/instrumentation/file/a;->call()Ljava/lang/Object;

    move-result-object p1

    instance-of v0, p1, Ljava/lang/Integer;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-wide v1, p0, LZU0;->a:J

    int-to-long v3, v0

    add-long/2addr v1, v3

    iput-wide v1, p0, LZU0;->a:J

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    instance-of v0, p1, Ljava/lang/Long;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long v2, v0, v2

    if-eqz v2, :cond_1

    iget-wide v2, p0, LZU0;->a:J

    add-long/2addr v2, v0

    iput-wide v2, p0, LZU0;->a:J
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return-object p1

    :goto_0
    sget-object v0, Lio/sentry/l3;->INTERNAL_ERROR:Lio/sentry/l3;

    iput-object v0, p0, LZU0;->e:Ljava/lang/Object;

    iget-object v0, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/p0;

    if-eqz v0, :cond_2

    invoke-interface {v0, p1}, Lio/sentry/p0;->h(Ljava/lang/Exception;)V

    :cond_2
    throw p1
.end method

.method public declared-synchronized m(LaH;)LAN;
    .locals 1

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-boolean v0, p1, LaH;->d:Z

    if-eqz v0, :cond_0

    iget v0, p1, LaH;->c:I

    if-nez v0, :cond_0

    iget-object p1, p1, LaH;->b:LAN;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const/4 p1, 0x0

    :goto_0
    monitor-exit p0

    return-object p1

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized n(II)Ljava/util/ArrayList;
    .locals 4

    monitor-enter p0

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    iget-object v0, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0}, LH9;->j()I

    move-result v0

    const/4 v1, 0x0

    if-gt v0, p1, :cond_0

    iget-object v0, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0}, LH9;->o()I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-gt v0, p2, :cond_0

    monitor-exit p0

    return-object v1

    :catchall_0
    move-exception p1

    goto/16 :goto_3

    :cond_0
    :try_start_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_0
    iget-object v2, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v2, LH9;

    invoke-virtual {v2}, LH9;->j()I

    move-result v2

    if-gt v2, p1, :cond_2

    iget-object v2, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v2, LH9;

    invoke-virtual {v2}, LH9;->o()I

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-le v2, p2, :cond_1

    goto :goto_1

    :cond_1
    monitor-exit p0

    return-object v0

    :cond_2
    :goto_1
    :try_start_2
    iget-object v2, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v2, LH9;

    monitor-enter v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v3, v2, LH9;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-virtual {v3}, Ljava/util/AbstractMap;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_3

    move-object v3, v1

    goto :goto_2

    :cond_3
    iget-object v3, v2, LH9;->d:Ljava/lang/Object;

    check-cast v3, Ljava/util/LinkedHashMap;

    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_2
    :try_start_4
    monitor-exit v2

    if-eqz v3, :cond_4

    iget-object v2, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v2, LH9;

    invoke-virtual {v2, v3}, LH9;->u(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, LZU0;->c:Ljava/lang/Object;

    check-cast v2, LH9;

    invoke-virtual {v2, v3}, LH9;->u(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LaH;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_4
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "key is null, but exclusiveEntries count: %d, size: %d"

    iget-object v0, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v0, LH9;

    invoke-virtual {v0}, LH9;->j()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iget-object v1, p0, LZU0;->b:Ljava/lang/Object;

    check-cast v1, LH9;

    invoke-virtual {v1}, LH9;->o()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    filled-new-array {v0, v1}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {p2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :catchall_1
    move-exception p1

    :try_start_5
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw p1

    :goto_3
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    throw p1
.end method
