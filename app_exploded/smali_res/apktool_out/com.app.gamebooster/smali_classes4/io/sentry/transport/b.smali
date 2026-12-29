.class public final Lio/sentry/transport/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:Lio/sentry/internal/debugmeta/c;

.field public final b:Lio/sentry/L;

.field public final c:Lio/sentry/cache/d;

.field public final d:Lio/sentry/transport/r;

.field public final synthetic e:Lio/sentry/transport/c;


# direct methods
.method public constructor <init>(Lio/sentry/transport/c;Lio/sentry/internal/debugmeta/c;Lio/sentry/L;Lio/sentry/cache/d;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/transport/b;->e:Lio/sentry/transport/c;

    new-instance p1, Lio/sentry/transport/r;

    const/4 v0, -0x1

    invoke-direct {p1, v0}, Lio/sentry/transport/r;-><init>(I)V

    iput-object p1, p0, Lio/sentry/transport/b;->d:Lio/sentry/transport/r;

    const-string p1, "Envelope is required."

    invoke-static {p2, p1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Lio/sentry/transport/b;->a:Lio/sentry/internal/debugmeta/c;

    iput-object p3, p0, Lio/sentry/transport/b;->b:Lio/sentry/L;

    const-string p1, "EnvelopeCache is required."

    invoke-static {p4, p1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p4, p0, Lio/sentry/transport/b;->c:Lio/sentry/cache/d;

    return-void
.end method

.method public static synthetic a(Lio/sentry/transport/b;Lio/sentry/config/a;Lio/sentry/hints/k;)V
    .locals 3

    iget-object p0, p0, Lio/sentry/transport/b;->e:Lio/sentry/transport/c;

    iget-object p0, p0, Lio/sentry/transport/c;->c:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {p1}, Lio/sentry/config/a;->H()Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "Marking envelope submission result: %s"

    invoke-interface {p0, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p1}, Lio/sentry/config/a;->H()Z

    move-result p0

    invoke-interface {p2, p0}, Lio/sentry/hints/k;->b(Z)V

    return-void
.end method


# virtual methods
.method public final b()Lio/sentry/config/a;
    .locals 19

    move-object/from16 v1, p0

    const-string v0, "The transport failed to send the envelope with response code "

    iget-object v2, v1, Lio/sentry/transport/b;->a:Lio/sentry/internal/debugmeta/c;

    iget-object v3, v2, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast v3, Lio/sentry/d2;

    const/4 v4, 0x0

    iput-object v4, v3, Lio/sentry/d2;->d:Ljava/util/Date;

    iget-object v3, v1, Lio/sentry/transport/b;->c:Lio/sentry/cache/d;

    iget-object v4, v1, Lio/sentry/transport/b;->b:Lio/sentry/L;

    invoke-interface {v3, v2, v4}, Lio/sentry/cache/d;->p(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Z

    move-result v5

    const-string v6, "sentry:typeCheckHint"

    invoke-virtual {v4, v6}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    invoke-virtual {v4, v6}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v8

    const-class v9, Lio/sentry/hints/c;

    invoke-virtual {v9, v8}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v8

    iget-object v9, v1, Lio/sentry/transport/b;->e:Lio/sentry/transport/c;

    const/4 v10, 0x0

    if-eqz v8, :cond_1

    if-eqz v7, :cond_1

    check-cast v7, Lio/sentry/hints/c;

    iget-object v8, v9, Lio/sentry/transport/c;->c:Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v11, v2, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast v11, Lio/sentry/d2;

    iget-object v11, v11, Lio/sentry/d2;->a:Lio/sentry/protocol/w;

    invoke-virtual {v7, v11}, Lio/sentry/hints/c;->f(Lio/sentry/protocol/w;)Z

    move-result v11

    if-eqz v11, :cond_0

    iget-object v7, v7, Lio/sentry/hints/c;->a:Ljava/util/concurrent/CountDownLatch;

    invoke-virtual {v7}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v8, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v11, "Disk flush envelope fired"

    new-array v12, v10, [Ljava/lang/Object;

    invoke-interface {v7, v8, v11, v12}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v8}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v8, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v11, "Not firing envelope flush as there\'s an ongoing transaction"

    new-array v12, v10, [Ljava/lang/Object;

    invoke-interface {v7, v8, v11, v12}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    :goto_0
    iget-object v7, v9, Lio/sentry/transport/c;->c:Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v8, v9, Lio/sentry/transport/c;->e:Lio/sentry/transport/h;

    invoke-interface {v8}, Lio/sentry/transport/h;->isConnected()Z

    move-result v8

    const-class v12, Lio/sentry/hints/h;

    if-eqz v8, :cond_7

    invoke-virtual {v7}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v8

    invoke-interface {v8, v2}, Lio/sentry/clientreport/f;->m(Lio/sentry/internal/debugmeta/c;)Lio/sentry/internal/debugmeta/c;

    move-result-object v8

    :try_start_0
    invoke-virtual {v7}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v13

    invoke-interface {v13}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v13

    iget-object v14, v8, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast v14, Lio/sentry/d2;
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    move-object/from16 v16, v12

    :try_start_1
    invoke-virtual {v13}, Lio/sentry/b2;->d()J

    move-result-wide v11

    long-to-double v11, v11

    const-wide v17, 0x412e848000000000L    # 1000000.0

    div-double v11, v11, v17

    double-to-long v11, v11

    new-instance v13, Ljava/util/Date;

    invoke-direct {v13, v11, v12}, Ljava/util/Date;-><init>(J)V

    iput-object v13, v14, Lio/sentry/d2;->d:Ljava/util/Date;

    iget-object v9, v9, Lio/sentry/transport/c;->f:Lio/sentry/transport/e;

    invoke-virtual {v9, v8}, Lio/sentry/transport/e;->d(Lio/sentry/internal/debugmeta/c;)Lio/sentry/config/a;

    move-result-object v9

    invoke-virtual {v9}, Lio/sentry/config/a;->H()Z

    move-result v11

    if-eqz v11, :cond_2

    invoke-interface {v3, v2}, Lio/sentry/cache/d;->G(Lio/sentry/internal/debugmeta/c;)V

    return-object v9

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_2
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Lio/sentry/config/a;->C()I

    move-result v0

    invoke-virtual {v11, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v11

    sget-object v12, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-array v10, v10, [Ljava/lang/Object;

    invoke-interface {v11, v12, v0, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v9}, Lio/sentry/config/a;->C()I

    move-result v10

    const/16 v11, 0x190

    if-lt v10, v11, :cond_3

    invoke-interface {v3, v2}, Lio/sentry/cache/d;->G(Lio/sentry/internal/debugmeta/c;)V

    invoke-virtual {v9}, Lio/sentry/config/a;->C()I

    move-result v2

    const/16 v3, 0x1ad

    if-eq v2, v3, :cond_3

    invoke-virtual {v7}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v2

    sget-object v3, Lio/sentry/clientreport/d;->SEND_ERROR:Lio/sentry/clientreport/d;

    invoke-interface {v2, v3, v8}, Lio/sentry/clientreport/f;->r(Lio/sentry/clientreport/d;Lio/sentry/internal/debugmeta/c;)V

    :cond_3
    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    :catch_1
    move-exception v0

    move-object/from16 v16, v12

    :goto_1
    invoke-virtual {v4, v6}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v4, v6}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    move-object/from16 v9, v16

    invoke-virtual {v9, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    if-nez v2, :cond_4

    goto :goto_2

    :cond_4
    check-cast v2, Lio/sentry/hints/h;

    const/4 v15, 0x1

    invoke-interface {v2, v15}, Lio/sentry/hints/h;->c(Z)V

    goto :goto_3

    :cond_5
    :goto_2
    if-nez v5, :cond_6

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    invoke-static {v9, v2, v3}, Lio/sentry/util/b;->p(Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/ILogger;)V

    invoke-virtual {v7}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v2

    sget-object v3, Lio/sentry/clientreport/d;->NETWORK_ERROR:Lio/sentry/clientreport/d;

    invoke-interface {v2, v3, v8}, Lio/sentry/clientreport/f;->r(Lio/sentry/clientreport/d;Lio/sentry/internal/debugmeta/c;)V

    :cond_6
    :goto_3
    new-instance v2, Ljava/lang/IllegalStateException;

    const-string v3, "Sending the event failed."

    invoke-direct {v2, v3, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    :cond_7
    move-object v9, v12

    invoke-virtual {v4, v6}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v4, v6}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v9, v3}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v3

    iget-object v4, v1, Lio/sentry/transport/b;->d:Lio/sentry/transport/r;

    if-eqz v3, :cond_8

    if-eqz v0, :cond_8

    check-cast v0, Lio/sentry/hints/h;

    const/4 v15, 0x1

    invoke-interface {v0, v15}, Lio/sentry/hints/h;->c(Z)V

    return-object v4

    :cond_8
    if-nez v5, :cond_9

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    invoke-static {v9, v0, v3}, Lio/sentry/util/b;->p(Ljava/lang/Class;Ljava/lang/Object;Lio/sentry/ILogger;)V

    invoke-virtual {v7}, Lio/sentry/U2;->getClientReportRecorder()Lio/sentry/clientreport/f;

    move-result-object v0

    sget-object v3, Lio/sentry/clientreport/d;->NETWORK_ERROR:Lio/sentry/clientreport/d;

    invoke-interface {v0, v3, v2}, Lio/sentry/clientreport/f;->r(Lio/sentry/clientreport/d;Lio/sentry/internal/debugmeta/c;)V

    :cond_9
    return-object v4
.end method

.method public final run()V
    .locals 9

    const-string v0, "sentry:typeCheckHint"

    const-class v1, Lio/sentry/hints/k;

    iget-object v2, p0, Lio/sentry/transport/b;->e:Lio/sentry/transport/c;

    iput-object p0, v2, Lio/sentry/transport/c;->g:Lio/sentry/transport/b;

    iget-object v2, p0, Lio/sentry/transport/b;->d:Lio/sentry/transport/r;

    const/4 v3, 0x0

    const/4 v4, 0x0

    :try_start_0
    invoke-virtual {p0}, Lio/sentry/transport/b;->b()Lio/sentry/config/a;

    move-result-object v2

    iget-object v5, p0, Lio/sentry/transport/b;->e:Lio/sentry/transport/c;

    iget-object v5, v5, Lio/sentry/transport/c;->c:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v7, "Envelope flushed"

    new-array v8, v4, [Ljava/lang/Object;

    invoke-interface {v5, v6, v7, v8}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v4, p0, Lio/sentry/transport/b;->b:Lio/sentry/L;

    invoke-virtual {v4, v0}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v4, v0}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz v5, :cond_0

    check-cast v5, Lio/sentry/hints/k;

    invoke-static {p0, v2, v5}, Lio/sentry/transport/b;->a(Lio/sentry/transport/b;Lio/sentry/config/a;Lio/sentry/hints/k;)V

    :cond_0
    iget-object v0, p0, Lio/sentry/transport/b;->e:Lio/sentry/transport/c;

    iput-object v3, v0, Lio/sentry/transport/c;->g:Lio/sentry/transport/b;

    return-void

    :catchall_0
    move-exception v5

    :try_start_1
    iget-object v6, p0, Lio/sentry/transport/b;->e:Lio/sentry/transport/c;

    iget-object v6, v6, Lio/sentry/transport/c;->c:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v6}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v7, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v8, "Envelope submission failed"

    new-array v4, v4, [Ljava/lang/Object;

    invoke-interface {v6, v7, v5, v8, v4}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    throw v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v4

    iget-object v5, p0, Lio/sentry/transport/b;->b:Lio/sentry/L;

    invoke-virtual {v5, v0}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v5, v0}, Lio/sentry/L;->b(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/Class;->isInstance(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz v6, :cond_1

    check-cast v6, Lio/sentry/hints/k;

    invoke-static {p0, v2, v6}, Lio/sentry/transport/b;->a(Lio/sentry/transport/b;Lio/sentry/config/a;Lio/sentry/hints/k;)V

    :cond_1
    iget-object v0, p0, Lio/sentry/transport/b;->e:Lio/sentry/transport/c;

    iput-object v3, v0, Lio/sentry/transport/c;->g:Lio/sentry/transport/b;

    throw v4
.end method
