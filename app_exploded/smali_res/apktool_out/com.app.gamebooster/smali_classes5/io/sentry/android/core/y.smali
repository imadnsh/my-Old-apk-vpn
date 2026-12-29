.class public final Lio/sentry/android/core/y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/s0;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/sentry/ILogger;

.field public final c:Ljava/lang/String;

.field public final d:Z

.field public final e:I

.field public final f:Lio/sentry/util/e;

.field public final g:Lio/sentry/android/core/T;

.field public h:Z

.field public final i:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public final j:Lio/sentry/android/core/internal/util/p;

.field public volatile k:Lio/sentry/y1;

.field public volatile l:Lio/sentry/android/core/w;

.field public m:J

.field public n:J

.field public o:Ljava/util/Date;

.field public final p:Lio/sentry/util/a;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/p;Lio/sentry/ILogger;Ljava/lang/String;ZILio/sentry/util/e;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/android/core/y;->h:Z

    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object v1, p0, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/y;->p:Lio/sentry/util/a;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    move-object p1, v0

    :cond_0
    iput-object p1, p0, Lio/sentry/android/core/y;->a:Landroid/content/Context;

    const-string p1, "ILogger is required"

    invoke-static {p4, p1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p4, p0, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    iput-object p3, p0, Lio/sentry/android/core/y;->j:Lio/sentry/android/core/internal/util/p;

    const-string p1, "The BuildInfoProvider is required."

    invoke-static {p2, p1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Lio/sentry/android/core/y;->g:Lio/sentry/android/core/T;

    iput-object p5, p0, Lio/sentry/android/core/y;->c:Ljava/lang/String;

    iput-boolean p6, p0, Lio/sentry/android/core/y;->d:Z

    iput p7, p0, Lio/sentry/android/core/y;->e:I

    iput-object p8, p0, Lio/sentry/android/core/y;->f:Lio/sentry/util/e;

    new-instance p1, Ljava/util/Date;

    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/y;->o:Ljava/util/Date;

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/r0;)V
    .locals 5

    iget-object v0, p0, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lio/sentry/android/core/y;->k:Lio/sentry/y1;

    if-nez v0, :cond_1

    iget-object v0, p0, Lio/sentry/android/core/y;->p:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lio/sentry/android/core/y;->k:Lio/sentry/y1;

    if-nez v1, :cond_0

    new-instance v1, Lio/sentry/y1;

    iget-wide v2, p0, Lio/sentry/android/core/y;->m:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iget-wide v3, p0, Lio/sentry/android/core/y;->n:J

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-direct {v1, p1, v2, v3}, Lio/sentry/y1;-><init>(Lio/sentry/r0;Ljava/lang/Long;Ljava/lang/Long;)V

    iput-object v1, p0, Lio/sentry/android/core/y;->k:Lio/sentry/y1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1

    :cond_1
    return-void
.end method

.method public final b(Lio/sentry/d3;Ljava/util/List;Lio/sentry/U2;)Lio/sentry/x1;
    .locals 7

    iget-object v1, p1, Lio/sentry/d3;->e:Ljava/lang/String;

    iget-object v0, p1, Lio/sentry/d3;->a:Lio/sentry/protocol/w;

    invoke-virtual {v0}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v2

    iget-object p1, p1, Lio/sentry/d3;->b:Lio/sentry/g3;

    iget-object p1, p1, Lio/sentry/g3;->c:Lio/sentry/h3;

    iget-object p1, p1, Lio/sentry/h3;->a:Lio/sentry/protocol/w;

    invoke-virtual {p1}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    move-object v0, p0

    move-object v5, p2

    move-object v6, p3

    invoke-virtual/range {v0 .. v6}, Lio/sentry/android/core/y;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/U2;)Lio/sentry/x1;

    move-result-object p1

    return-object p1
.end method

.method public final c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/U2;)Lio/sentry/x1;
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v6, p1

    move-object/from16 v8, p3

    move-object/from16 v0, p6

    iget-object v2, v1, Lio/sentry/android/core/y;->g:Lio/sentry/android/core/T;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    iget-object v2, v1, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, v1, Lio/sentry/android/core/y;->p:Lio/sentry/util/a;

    invoke-virtual {v2}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v4, v1, Lio/sentry/android/core/y;->k:Lio/sentry/y1;

    if-eqz v4, :cond_1

    iget-object v5, v4, Lio/sentry/y1;->a:Ljava/lang/String;

    move-object/from16 v7, p2

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    :cond_1
    move-object/from16 v19, v3

    goto/16 :goto_9

    :cond_2
    iput-object v3, v1, Lio/sentry/android/core/y;->k:Lio/sentry/y1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, Lio/sentry/util/a;->close()V

    iget-object v2, v1, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    sget-object v5, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v9, "Transaction %s (%s) finished."

    filled-new-array {v6, v8}, [Ljava/lang/Object;

    move-result-object v11

    invoke-interface {v2, v5, v9, v11}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v2, v1, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    const/4 v5, 0x0

    move-object/from16 v9, p5

    invoke-virtual {v2, v9, v5}, Lio/sentry/android/core/w;->a(Ljava/util/List;Z)Lio/sentry/android/core/v;

    move-result-object v2

    iget-object v9, v1, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v9, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    if-nez v2, :cond_3

    :goto_0
    return-object v3

    :cond_3
    iget-wide v11, v2, Lio/sentry/android/core/v;->a:J

    iget-wide v13, v1, Lio/sentry/android/core/y;->m:J

    sub-long/2addr v11, v13

    move v9, v5

    new-instance v5, Ljava/util/ArrayList;

    const/4 v13, 0x1

    invoke-direct {v5, v13}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-wide v13, v2, Lio/sentry/android/core/v;->a:J

    move/from16 p5, v9

    move v15, v10

    iget-wide v9, v1, Lio/sentry/android/core/y;->m:J

    move-object/from16 v16, v5

    iget-wide v5, v2, Lio/sentry/android/core/v;->b:J

    move-wide/from16 v17, v5

    iget-wide v5, v1, Lio/sentry/android/core/y;->n:J

    move-object/from16 v19, v3

    iget-object v3, v4, Lio/sentry/y1;->e:Ljava/lang/Long;

    if-nez v3, :cond_4

    sub-long/2addr v13, v9

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/y1;->e:Ljava/lang/Long;

    iget-object v3, v4, Lio/sentry/y1;->d:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v13

    sub-long/2addr v13, v9

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/y1;->d:Ljava/lang/Long;

    sub-long v9, v17, v5

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/y1;->g:Ljava/lang/Long;

    iget-object v3, v4, Lio/sentry/y1;->f:Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v9

    sub-long/2addr v9, v5

    invoke-static {v9, v10}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/y1;->f:Ljava/lang/Long;

    :cond_4
    instance-of v3, v0, Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v3, :cond_5

    iget-object v3, v1, Lio/sentry/android/core/y;->a:Landroid/content/Context;

    move-object v4, v0

    check-cast v4, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {v3, v4}, Lio/sentry/android/core/Y;->c(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/Y;

    move-result-object v3

    iget-object v3, v3, Lio/sentry/android/core/Y;->h:Ljava/lang/Long;

    goto :goto_1

    :cond_5
    move-object/from16 v3, v19

    :goto_1
    if-eqz v3, :cond_6

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v3

    :goto_2
    move-object/from16 v17, v3

    goto :goto_3

    :cond_6
    const-string v3, "0"

    goto :goto_2

    :goto_3
    sget-object v3, Landroid/os/Build;->SUPPORTED_ABIS:[Ljava/lang/String;

    new-instance v4, Lio/sentry/x1;

    iget-object v5, v2, Lio/sentry/android/core/v;->c:Ljava/io/File;

    move-object v6, v4

    iget-object v4, v1, Lio/sentry/android/core/y;->o:Ljava/util/Date;

    invoke-static {v11, v12}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v9

    iget-object v10, v1, Lio/sentry/android/core/y;->g:Lio/sentry/android/core/T;

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz v3, :cond_7

    array-length v10, v3

    if-lez v10, :cond_7

    aget-object v3, v3, p5

    :goto_4
    move-object v11, v3

    goto :goto_5

    :cond_7
    const-string v3, ""

    goto :goto_4

    :goto_5
    new-instance v12, Lio/sentry/M;

    const/4 v3, 0x2

    invoke-direct {v12, v3}, Lio/sentry/M;-><init>(I)V

    iget-object v3, v1, Lio/sentry/android/core/y;->g:Lio/sentry/android/core/T;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    iget-object v3, v1, Lio/sentry/android/core/y;->g:Lio/sentry/android/core/T;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v14, Landroid/os/Build;->MODEL:Ljava/lang/String;

    iget-object v3, v1, Lio/sentry/android/core/y;->g:Lio/sentry/android/core/T;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move v10, v15

    sget-object v15, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    iget-object v3, v1, Lio/sentry/android/core/y;->g:Lio/sentry/android/core/T;

    invoke-virtual {v3}, Lio/sentry/android/core/T;->b()Ljava/lang/Boolean;

    move-result-object v3

    invoke-virtual {v0}, Lio/sentry/U2;->getProguardUuid()Ljava/lang/String;

    move-result-object v18

    invoke-virtual {v0}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v19

    invoke-virtual {v0}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object v20

    iget-boolean v0, v2, Lio/sentry/android/core/v;->e:Z

    if-nez v0, :cond_9

    if-eqz p4, :cond_8

    goto :goto_7

    :cond_8
    const-string v0, "normal"

    :goto_6
    move-object/from16 v21, v0

    goto :goto_8

    :cond_9
    :goto_7
    const-string v0, "timeout"

    goto :goto_6

    :goto_8
    iget-object v0, v2, Lio/sentry/android/core/v;->d:Ljava/util/Map;

    move-object/from16 v2, v16

    move-object/from16 v16, v3

    move-object v3, v5

    move-object v5, v2

    move-object/from16 v22, v0

    move-object v2, v6

    move-object/from16 v6, p1

    invoke-direct/range {v2 .. v22}, Lio/sentry/x1;-><init>(Ljava/io/File;Ljava/util/Date;Ljava/util/ArrayList;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/util/concurrent/Callable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    return-object v2

    :catchall_0
    move-exception v0

    move-object v3, v0

    goto :goto_a

    :goto_9
    :try_start_1
    iget-object v0, v1, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    sget-object v3, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v4, "Transaction %s (%s) finished, but was not currently being profiled. Skipping"

    filled-new-array {v6, v8}, [Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v0, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v2}, Lio/sentry/util/a;->close()V

    return-object v19

    :goto_a
    :try_start_2
    invoke-virtual {v2}, Lio/sentry/util/a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_b

    :catchall_1
    move-exception v0

    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_b
    throw v3
.end method

.method public final close()V
    .locals 8

    iget-object v0, p0, Lio/sentry/android/core/y;->k:Lio/sentry/y1;

    if-eqz v0, :cond_0

    iget-object v2, v0, Lio/sentry/y1;->c:Ljava/lang/String;

    iget-object v3, v0, Lio/sentry/y1;->a:Ljava/lang/String;

    iget-object v4, v0, Lio/sentry/y1;->b:Ljava/lang/String;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v7

    const/4 v5, 0x1

    const/4 v6, 0x0

    move-object v1, p0

    invoke-virtual/range {v1 .. v7}, Lio/sentry/android/core/y;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lio/sentry/U2;)Lio/sentry/x1;

    goto :goto_0

    :cond_0
    move-object v1, p0

    :goto_0
    iget-object v0, v1, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, v1, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    if-eqz v0, :cond_3

    iget-object v0, v1, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    iget-object v2, v0, Lio/sentry/android/core/w;->o:Lio/sentry/util/a;

    invoke-virtual {v2}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v3, v0, Lio/sentry/android/core/w;->d:Ljava/util/concurrent/Future;

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v3, :cond_1

    invoke-interface {v3, v5}, Ljava/util/concurrent/Future;->cancel(Z)Z

    iput-object v4, v0, Lio/sentry/android/core/w;->d:Ljava/util/concurrent/Future;

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object v3, v0

    goto :goto_2

    :cond_1
    :goto_1
    iget-boolean v3, v0, Lio/sentry/android/core/w;->n:Z

    if-eqz v3, :cond_2

    invoke-virtual {v0, v4, v5}, Lio/sentry/android/core/w;->a(Ljava/util/List;Z)Lio/sentry/android/core/v;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    invoke-virtual {v2}, Lio/sentry/util/a;->close()V

    return-void

    :goto_2
    :try_start_1
    invoke-virtual {v2}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw v3

    :cond_3
    return-void
.end method

.method public final isRunning()Z
    .locals 1

    iget-object v0, p0, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    return v0
.end method

.method public final start()V
    .locals 11

    iget-object v0, p0, Lio/sentry/android/core/y;->g:Lio/sentry/android/core/T;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-nez v0, :cond_7

    iget-boolean v0, p0, Lio/sentry/android/core/y;->h:Z

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean v1, p0, Lio/sentry/android/core/y;->h:Z

    iget-boolean v0, p0, Lio/sentry/android/core/y;->d:Z

    if-nez v0, :cond_1

    iget-object v0, p0, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v3, "Profiling is disabled in options."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    iget-object v6, p0, Lio/sentry/android/core/y;->c:Ljava/lang/String;

    if-nez v6, :cond_2

    iget-object v0, p0, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Disabling profiling because no profiling traces dir path is defined in options."

    new-array v4, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    iget v0, p0, Lio/sentry/android/core/y;->e:I

    if-gtz v0, :cond_3

    iget-object v1, p0, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v4, "Disabling profiling because trace rate is set to %d"

    invoke-interface {v1, v3, v4, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    new-instance v5, Lio/sentry/android/core/w;

    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v3, 0x1

    invoke-virtual {v0, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMicros(J)J

    move-result-wide v0

    long-to-int v0, v0

    iget v1, p0, Lio/sentry/android/core/y;->e:I

    div-int v7, v0, v1

    iget-object v8, p0, Lio/sentry/android/core/y;->j:Lio/sentry/android/core/internal/util/p;

    iget-object v9, p0, Lio/sentry/android/core/y;->f:Lio/sentry/util/e;

    iget-object v10, p0, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    invoke-direct/range {v5 .. v10}, Lio/sentry/android/core/w;-><init>(Ljava/lang/String;ILio/sentry/android/core/internal/util/p;Lio/sentry/util/e;Lio/sentry/ILogger;)V

    iput-object v5, p0, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    :goto_0
    iget-object v0, p0, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    iget-object v0, p0, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    invoke-virtual {v0}, Lio/sentry/android/core/w;->c()LXU0;

    move-result-object v0

    if-nez v0, :cond_6

    :goto_1
    iget-object v0, p0, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    if-eqz v0, :cond_5

    iget-object v0, p0, Lio/sentry/android/core/y;->l:Lio/sentry/android/core/w;

    iget-boolean v0, v0, Lio/sentry/android/core/w;->n:Z

    if-eqz v0, :cond_5

    iget-object v0, p0, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "A profile is already running. This profile will be ignored."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_5
    iget-object v1, p0, Lio/sentry/android/core/y;->p:Lio/sentry/util/a;

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    const/4 v0, 0x0

    :try_start_0
    iput-object v0, p0, Lio/sentry/android/core/y;->k:Lio/sentry/y1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    iget-object v0, p0, Lio/sentry/android/core/y;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void

    :catchall_0
    move-exception v0

    move-object v2, v0

    :try_start_1
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v2

    :cond_6
    iget-wide v3, v0, LXU0;->a:J

    iput-wide v3, p0, Lio/sentry/android/core/y;->m:J

    iget-wide v3, v0, LXU0;->b:J

    iput-wide v3, p0, Lio/sentry/android/core/y;->n:J

    iget-object v0, v0, LXU0;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/Date;

    iput-object v0, p0, Lio/sentry/android/core/y;->o:Ljava/util/Date;

    iget-object v0, p0, Lio/sentry/android/core/y;->b:Lio/sentry/ILogger;

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Profiler started."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_7
    return-void
.end method
