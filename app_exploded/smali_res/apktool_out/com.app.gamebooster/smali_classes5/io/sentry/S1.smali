.class public abstract Lio/sentry/S1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static volatile a:Lio/sentry/i0;

.field public static volatile b:Lio/sentry/h0;

.field public static final c:Lio/sentry/G1;

.field public static volatile d:Z

.field public static final e:Ljava/nio/charset/Charset;

.field public static final f:J

.field public static final g:Lio/sentry/util/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Lio/sentry/e1;->a:Lio/sentry/e1;

    sput-object v0, Lio/sentry/S1;->a:Lio/sentry/i0;

    sget-object v0, Lio/sentry/c1;->b:Lio/sentry/c1;

    sput-object v0, Lio/sentry/S1;->b:Lio/sentry/h0;

    new-instance v0, Lio/sentry/G1;

    invoke-static {}, Lio/sentry/U2;->empty()Lio/sentry/U2;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/sentry/G1;-><init>(Lio/sentry/U2;)V

    sput-object v0, Lio/sentry/S1;->c:Lio/sentry/G1;

    const/4 v0, 0x0

    sput-boolean v0, Lio/sentry/S1;->d:Z

    const-string v0, "UTF-8"

    invoke-static {v0}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v0

    sput-object v0, Lio/sentry/S1;->e:Ljava/nio/charset/Charset;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sput-wide v0, Lio/sentry/S1;->f:J

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/S1;->g:Lio/sentry/util/a;

    return-void
.end method

.method public static a(Lio/sentry/t2;LkQ1;)Lio/sentry/protocol/w;
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p0, p1}, Lio/sentry/h0;->u(Lio/sentry/t2;LkQ1;)Lio/sentry/protocol/w;

    move-result-object p0

    return-object p0
.end method

.method public static b()V
    .locals 3

    sget-object v0, Lio/sentry/S1;->g:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    sget-object v2, Lio/sentry/c1;->b:Lio/sentry/c1;

    sput-object v2, Lio/sentry/S1;->b:Lio/sentry/h0;

    sget-object v2, Lio/sentry/S1;->a:Lio/sentry/i0;

    invoke-interface {v2}, Lio/sentry/i0;->close()V

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Lio/sentry/h0;->b(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v1
.end method

.method public static c(Lio/sentry/K1;Lio/sentry/I1;)V
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0, p0, p1}, Lio/sentry/h0;->q(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void
.end method

.method public static d()Lio/sentry/h0;
    .locals 3

    sget-object v0, Lio/sentry/S1;->b:Lio/sentry/h0;

    sget-object v1, Lio/sentry/S1;->a:Lio/sentry/i0;

    invoke-interface {v1}, Lio/sentry/i0;->get()Lio/sentry/h0;

    move-result-object v1

    sget-boolean v2, Lio/sentry/S1;->d:Z

    if-eqz v2, :cond_1

    if-eqz v1, :cond_0

    invoke-interface {v1}, Lio/sentry/h0;->p()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-interface {v0, v1}, Lio/sentry/h0;->v(Lio/sentry/h0;)Z

    move-result v2

    if-eqz v2, :cond_0

    return-object v1

    :cond_0
    return-object v0

    :cond_1
    if-eqz v1, :cond_3

    invoke-interface {v1}, Lio/sentry/h0;->p()Z

    move-result v2

    if-eqz v2, :cond_2

    goto :goto_0

    :cond_2
    return-object v1

    :cond_3
    :goto_0
    const-string v1, "getCurrentScopes"

    invoke-interface {v0, v1}, Lio/sentry/h0;->D(Ljava/lang/String;)Lio/sentry/h0;

    move-result-object v0

    sget-object v1, Lio/sentry/S1;->a:Lio/sentry/i0;

    invoke-interface {v1, v0}, Lio/sentry/i0;->a(Lio/sentry/h0;)Lio/sentry/m0;

    return-object v0
.end method

.method public static e()Lio/sentry/p0;
    .locals 1

    sget-boolean v0, Lio/sentry/S1;->d:Z

    if-eqz v0, :cond_0

    sget-boolean v0, Lio/sentry/util/k;->a:Z

    if-eqz v0, :cond_0

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->l()Lio/sentry/r0;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->c()Lio/sentry/p0;

    move-result-object v0

    return-object v0
.end method

.method public static f(Lio/sentry/android/core/x;Lio/sentry/android/core/y0;)V
    .locals 8

    const-class p0, Lio/sentry/android/core/SentryAndroidOptions;

    new-instance v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-direct {v0}, Lio/sentry/android/core/SentryAndroidOptions;-><init>()V

    :try_start_0
    invoke-virtual {p1, v0}, Lio/sentry/android/core/y0;->a(Lio/sentry/android/core/SentryAndroidOptions;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Error in the \'OptionsConfiguration.configure\' callback."

    invoke-interface {v1, v2, v3, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    const-string p1, "You are running Android. Please, use SentryAndroid.init. "

    sget-object v1, Lio/sentry/S1;->g:Lio/sentry/util/a;

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    :try_start_1
    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "io.sentry.android.core.SentryAndroidOptions"

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-boolean v2, Lio/sentry/util/k;->a:Z

    if-nez v2, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :catchall_1
    move-exception p0

    goto/16 :goto_c

    :cond_1
    :goto_1
    invoke-static {v0}, Lio/sentry/S1;->j(Lio/sentry/android/core/SentryAndroidOptions;)Z

    move-result p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez p0, :cond_2

    :goto_2
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    goto/16 :goto_b

    :cond_2
    :try_start_2
    invoke-virtual {v0}, Lio/sentry/U2;->isGlobalHubMode()Ljava/lang/Boolean;

    move-result-object p0

    const/4 p1, 0x1

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    goto :goto_3

    :cond_3
    move p0, p1

    :goto_3
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v4, "GlobalHubMode: \'%s\'"

    invoke-static {p0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v5

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v5

    invoke-interface {v2, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sput-boolean p0, Lio/sentry/S1;->d:Z

    invoke-virtual {v0}, Lio/sentry/U2;->getFatalLogger()Lio/sentry/ILogger;

    move-result-object p0

    instance-of p0, p0, Lio/sentry/Y0;

    if-eqz p0, :cond_4

    new-instance p0, Lio/sentry/S0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, p0}, Lio/sentry/U2;->setFatalLogger(Lio/sentry/ILogger;)V

    :cond_4
    sget-object p0, Lio/sentry/S1;->c:Lio/sentry/G1;

    iget-object v2, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-static {}, Lio/sentry/S1;->i()Z

    move-result v3

    invoke-static {v2, v0, v3}, Lio/sentry/util/b;->w(Lio/sentry/U2;Lio/sentry/android/core/SentryAndroidOptions;Z)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_b

    invoke-static {}, Lio/sentry/S1;->i()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Sentry has been already initialized. Previous configuration will be overwritten."

    new-array v6, v3, [Ljava/lang/Object;

    invoke-interface {v2, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_5
    invoke-virtual {v0}, Lio/sentry/U2;->activate()V

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v2

    invoke-interface {v2, p1}, Lio/sentry/h0;->b(Z)V

    iput-object v0, p0, Lio/sentry/G1;->l:Lio/sentry/U2;

    iget-object v2, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    invoke-virtual {v0}, Lio/sentry/U2;->getMaxBreadcrumbs()I

    move-result v4

    invoke-static {v4}, Lio/sentry/G1;->b(I)Ljava/util/Queue;

    move-result-object v4

    iput-object v4, p0, Lio/sentry/G1;->g:Ljava/lang/Object;

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/g;

    invoke-virtual {p0, v4, v5}, Lio/sentry/G1;->h(Lio/sentry/g;Lio/sentry/L;)V

    goto :goto_4

    :cond_6
    new-instance v2, Lio/sentry/G1;

    invoke-direct {v2, v0}, Lio/sentry/G1;-><init>(Lio/sentry/U2;)V

    new-instance v4, Lio/sentry/G1;

    invoke-direct {v4, v0}, Lio/sentry/G1;-><init>(Lio/sentry/U2;)V

    new-instance v6, Lio/sentry/L1;

    invoke-direct {v6, v2, v4, p0, v5}, Lio/sentry/L1;-><init>(Lio/sentry/f0;Lio/sentry/f0;Lio/sentry/f0;Lio/sentry/L1;)V

    sput-object v6, Lio/sentry/S1;->b:Lio/sentry/h0;

    invoke-virtual {v0}, Lio/sentry/U2;->isDebug()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    instance-of v2, v2, Lio/sentry/Y0;

    if-eqz v2, :cond_7

    new-instance v2, Lio/sentry/S0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v0, v2}, Lio/sentry/U2;->setLogger(Lio/sentry/ILogger;)V

    :cond_7
    invoke-static {v0}, Lio/sentry/S1;->h(Lio/sentry/android/core/SentryAndroidOptions;)V

    sget-object v2, Lio/sentry/S1;->a:Lio/sentry/i0;

    sget-object v4, Lio/sentry/S1;->b:Lio/sentry/h0;

    invoke-interface {v2, v4}, Lio/sentry/i0;->a(Lio/sentry/h0;)Lio/sentry/m0;

    invoke-static {v0}, Lio/sentry/S1;->g(Lio/sentry/android/core/SentryAndroidOptions;)V

    new-instance v2, LjG0;

    invoke-direct {v2, v0}, LjG0;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    iput-object v2, p0, Lio/sentry/G1;->u:Lio/sentry/k0;

    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object p0

    invoke-interface {p0}, Lio/sentry/l0;->isClosed()Z

    move-result p0

    if-eqz p0, :cond_8

    new-instance p0, Lio/sentry/m2;

    invoke-direct {p0, v0}, Lio/sentry/m2;-><init>(Lio/sentry/U2;)V

    invoke-virtual {v0, p0}, Lio/sentry/U2;->setExecutorService(Lio/sentry/l0;)V

    :cond_8
    invoke-virtual {v0}, Lio/sentry/U2;->getTimerExecutorService()Lio/sentry/l0;

    move-result-object p0

    invoke-interface {p0}, Lio/sentry/l0;->isClosed()Z

    move-result p0

    if-eqz p0, :cond_9

    new-instance p0, Lio/sentry/m2;

    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-direct {p0, v0, v3}, Lio/sentry/m2;-><init>(Lio/sentry/U2;I)V

    invoke-virtual {v0, p0}, Lio/sentry/U2;->setTimerExecutorService(Lio/sentry/l0;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_9
    :try_start_3
    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object p0

    new-instance v2, Lio/sentry/Q1;

    invoke-direct {v2, v0, v3}, Lio/sentry/Q1;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    invoke-interface {p0, v2}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_3
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_5

    :catch_0
    move-exception p0

    :try_start_4
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?"

    invoke-interface {v2, v4, v5, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_5
    :try_start_5
    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object p0

    new-instance v2, Lio/sentry/R0;

    invoke-direct {v2, v0, v3}, Lio/sentry/R0;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p0, v2}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_6

    :catchall_2
    move-exception p0

    :try_start_6
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "Failed to move previous session."

    invoke-interface {v2, v3, v4, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_6
    invoke-virtual {v0}, Lio/sentry/U2;->getIntegrations()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_7
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/x0;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    invoke-interface {v2, v0}, Lio/sentry/x0;->G(Lio/sentry/android/core/SentryAndroidOptions;)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    goto :goto_7

    :catchall_3
    move-exception v3

    :try_start_8
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Failed to register the integration "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v4, v5, v2, v3}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    goto :goto_7

    :cond_a
    :try_start_9
    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object p0

    new-instance v2, Lio/sentry/Q1;

    const/4 v3, 0x2

    invoke-direct {v2, v0, v3}, Lio/sentry/Q1;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    invoke-interface {p0, v2}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    goto :goto_8

    :catchall_4
    move-exception p0

    :try_start_a
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "Failed to notify options observers."

    invoke-interface {v2, v3, v4, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :goto_8
    :try_start_b
    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object p0

    new-instance v2, Lio/sentry/s1;

    invoke-direct {v2, v0}, Lio/sentry/s1;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-interface {p0, v2}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    goto :goto_9

    :catchall_5
    move-exception p0

    :try_start_c
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "Failed to finalize previous session."

    invoke-interface {v2, v3, v4, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_9
    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object p0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    :try_start_d
    new-instance v2, Lio/sentry/Q1;

    invoke-direct {v2, v0, p1}, Lio/sentry/Q1;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    invoke-interface {p0, v2}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    goto :goto_a

    :catchall_6
    move-exception p0

    :try_start_e
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?"

    invoke-interface {p1, v2, v3, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_a
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object p1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v2, "Using openTelemetryMode %s"

    invoke-virtual {v0}, Lio/sentry/U2;->getOpenTelemetryMode()Lio/sentry/D2;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    invoke-interface {p0, p1, v2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    const-string v2, "Using span factory %s"

    invoke-virtual {v0}, Lio/sentry/U2;->getSpanFactory()Lio/sentry/q0;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    invoke-interface {p0, p1, v2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    const-string v0, "Using scopes storage %s"

    sget-object v2, Lio/sentry/S1;->a:Lio/sentry/i0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-interface {p0, p1, v0, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_b
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "This init call has been ignored due to priority being too low."

    new-array v2, v3, [Ljava/lang/Object;

    invoke-interface {p0, p1, v0, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    goto/16 :goto_2

    :goto_b
    return-void

    :goto_c
    :try_start_f
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_7

    goto :goto_d

    :catchall_7
    move-exception p1

    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_d
    throw p0
.end method

.method public static g(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 13

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    invoke-virtual {p0}, Lio/sentry/U2;->getDsn()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v3, "Initializing SDK with DSN: \'%s\'"

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0}, Lio/sentry/U2;->getOutboxPath()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    if-nez v2, :cond_0

    const-string v2, "No outbox dir path is defined in options."

    new-array v4, v3, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    invoke-virtual {p0}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lio/sentry/U2;->getEnvelopeDiskCache()Lio/sentry/cache/d;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/transport/i;

    if-eqz v0, :cond_2

    sget-object v0, Lio/sentry/cache/c;->i:Ljava/nio/charset/Charset;

    invoke-virtual {p0}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lio/sentry/U2;->getMaxCacheItems()I

    move-result v1

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "cacheDirPath is null, returning NoOpEnvelopeCache"

    new-array v4, v3, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v0, Lio/sentry/transport/i;->a:Lio/sentry/transport/i;

    goto :goto_0

    :cond_1
    new-instance v2, Lio/sentry/cache/c;

    invoke-direct {v2, p0, v0, v1}, Lio/sentry/cache/c;-><init>(Lio/sentry/android/core/SentryAndroidOptions;Ljava/lang/String;I)V

    move-object v0, v2

    :goto_0
    invoke-virtual {p0, v0}, Lio/sentry/U2;->setEnvelopeDiskCache(Lio/sentry/cache/d;)V

    :cond_2
    invoke-virtual {p0}, Lio/sentry/U2;->getProfilingTracesDirPath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lio/sentry/U2;->isProfilingEnabled()Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_3

    invoke-virtual {p0}, Lio/sentry/U2;->isContinuousProfilingEnabled()Z

    move-result v1

    if-eqz v1, :cond_4

    :cond_3
    if-eqz v0, :cond_4

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->mkdirs()Z

    :try_start_0
    invoke-virtual {p0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object v0

    new-instance v4, Lax2;

    invoke-direct {v4, v1, v2}, Lax2;-><init>(Ljava/io/File;I)V

    invoke-interface {v0, v4}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?"

    invoke-interface {v1, v4, v5, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    :goto_1
    invoke-virtual {p0}, Lio/sentry/U2;->getModulesLoader()Lio/sentry/internal/modules/a;

    move-result-object v0

    invoke-virtual {p0}, Lio/sentry/U2;->isSendModules()Z

    move-result v1

    if-nez v1, :cond_5

    sget-object v0, Lio/sentry/internal/modules/e;->a:Lio/sentry/internal/modules/e;

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setModulesLoader(Lio/sentry/internal/modules/a;)V

    goto :goto_2

    :cond_5
    instance-of v0, v0, Lio/sentry/internal/modules/e;

    if-eqz v0, :cond_6

    new-instance v0, Lio/sentry/internal/modules/f;

    new-instance v1, Lio/sentry/internal/modules/c;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    invoke-direct {v1, v4}, Lio/sentry/internal/modules/c;-><init>(Lio/sentry/ILogger;)V

    new-instance v4, Lio/sentry/internal/modules/f;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    invoke-direct {v4, v5}, Lio/sentry/internal/modules/f;-><init>(Lio/sentry/ILogger;)V

    const/4 v5, 0x2

    new-array v5, v5, [Lio/sentry/internal/modules/a;

    aput-object v1, v5, v3

    aput-object v4, v5, v2

    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lio/sentry/internal/modules/f;-><init>(Ljava/util/List;Lio/sentry/ILogger;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setModulesLoader(Lio/sentry/internal/modules/a;)V

    :cond_6
    :goto_2
    invoke-virtual {p0}, Lio/sentry/U2;->getDebugMetaLoader()Lio/sentry/internal/debugmeta/a;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/internal/debugmeta/b;

    if-eqz v0, :cond_7

    new-instance v0, Lio/sentry/internal/debugmeta/c;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    invoke-direct {v0, v1}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/ILogger;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setDebugMetaLoader(Lio/sentry/internal/debugmeta/a;)V

    :cond_7
    invoke-virtual {p0}, Lio/sentry/U2;->getDebugMetaLoader()Lio/sentry/internal/debugmeta/a;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/internal/debugmeta/a;->h()Ljava/util/List;

    move-result-object v0

    if-eqz v0, :cond_17

    invoke-virtual {p0}, Lio/sentry/U2;->getBundleIds()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->isEmpty()Z

    move-result v1

    const/4 v2, -0x1

    const-string v4, ","

    if-eqz v1, :cond_9

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Properties;

    const-string v6, "io.sentry.bundle-ids"

    invoke-virtual {v5, v6}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v7, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v8, "Bundle IDs found: %s"

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v6, v7, v8, v9}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    if-eqz v5, :cond_8

    invoke-virtual {v5, v4, v2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v5

    array-length v6, v5

    move v7, v3

    :goto_3
    if-ge v7, v6, :cond_8

    aget-object v8, v5, v7

    invoke-virtual {p0, v8}, Lio/sentry/U2;->addBundleId(Ljava/lang/String;)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_9
    invoke-virtual {p0}, Lio/sentry/U2;->getProguardUuid()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_b

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_a
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Properties;

    const-string v6, "io.sentry.ProguardUuids"

    invoke-virtual {v5, v6}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_a

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v7, "Proguard UUID found: %s"

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v8

    invoke-interface {v1, v6, v7, v8}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, v5}, Lio/sentry/U2;->setProguardUuid(Ljava/lang/String;)V

    :cond_b
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_c
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Properties;

    const-string v6, "io.sentry.build-tool"

    invoke-virtual {v5, v6}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_c

    const-string v1, "io.sentry.build-tool-version"

    invoke-virtual {v5, v1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_d

    const-string v1, "unknown"

    :cond_d
    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v7, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v8, "Build tool found: %s, version %s"

    filled-new-array {v6, v1}, [Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v5, v7, v8, v9}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {}, Lio/sentry/r2;->d()Lio/sentry/r2;

    move-result-object v5

    invoke-virtual {v5, v6, v1}, Lio/sentry/r2;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_e
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_f
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_17

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Properties;

    const-string v5, "io.sentry.distribution.org-slug"

    invoke-virtual {v1, v5}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "io.sentry.distribution.project-slug"

    invoke-virtual {v1, v6}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v7, "io.sentry.distribution.auth-token"

    invoke-virtual {v1, v7}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "io.sentry.distribution.build-configuration"

    invoke-virtual {v1, v8}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "io.sentry.distribution.install-groups-override"

    invoke-virtual {v1, v9}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v5, :cond_10

    if-nez v6, :cond_10

    if-nez v7, :cond_10

    if-nez v8, :cond_10

    if-eqz v1, :cond_f

    :cond_10
    invoke-virtual {p0}, Lio/sentry/U2;->getDistribution()Lio/sentry/L2;

    move-result-object v0

    if-eqz v5, :cond_11

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_11

    iget-object v9, v0, Lio/sentry/L2;->b:Ljava/lang/String;

    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_11

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v9

    sget-object v10, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v11, "Distribution org slug found: %s"

    filled-new-array {v5}, [Ljava/lang/Object;

    move-result-object v12

    invoke-interface {v9, v10, v11, v12}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-object v5, v0, Lio/sentry/L2;->b:Ljava/lang/String;

    :cond_11
    if-eqz v6, :cond_12

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_12

    iget-object v5, v0, Lio/sentry/L2;->c:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_12

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v9, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v10, "Distribution project slug found: %s"

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v11

    invoke-interface {v5, v9, v10, v11}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-object v6, v0, Lio/sentry/L2;->c:Ljava/lang/String;

    :cond_12
    if-eqz v7, :cond_13

    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_13

    iget-object v5, v0, Lio/sentry/L2;->a:Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_13

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v9, "Distribution org auth token found"

    new-array v10, v3, [Ljava/lang/Object;

    invoke-interface {v5, v6, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-object v7, v0, Lio/sentry/L2;->a:Ljava/lang/String;

    :cond_13
    if-eqz v8, :cond_14

    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_14

    iget-object v5, v0, Lio/sentry/L2;->d:Ljava/lang/String;

    if-nez v5, :cond_14

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v7, "Distribution build configuration found: %s"

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v9

    invoke-interface {v5, v6, v7, v9}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-object v8, v0, Lio/sentry/L2;->d:Ljava/lang/String;

    :cond_14
    if-eqz v1, :cond_17

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_17

    iget-object v5, v0, Lio/sentry/L2;->e:Ljava/util/ArrayList;

    if-nez v5, :cond_17

    invoke-virtual {v1, v4, v2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    array-length v4, v1

    move v5, v3

    :goto_4
    if-ge v5, v4, :cond_16

    aget-object v6, v1, v5

    invoke-virtual {v6}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_15

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_15
    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_16
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_17

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "Distribution install groups override found: %s"

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v1, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iput-object v2, v0, Lio/sentry/L2;->e:Ljava/util/ArrayList;

    :cond_17
    invoke-virtual {p0}, Lio/sentry/U2;->getThreadChecker()Lio/sentry/util/thread/a;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/util/thread/b;

    if-eqz v0, :cond_18

    sget-object v0, Lio/sentry/util/thread/c;->b:Lio/sentry/util/thread/c;

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setThreadChecker(Lio/sentry/util/thread/a;)V

    :cond_18
    invoke-virtual {p0}, Lio/sentry/U2;->getPerformanceCollectors()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_19

    new-instance v0, Lio/sentry/y0;

    invoke-direct {v0}, Lio/sentry/y0;-><init>()V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->addPerformanceCollector(Lio/sentry/b0;)V

    :cond_19
    invoke-virtual {p0}, Lio/sentry/U2;->isEnableBackpressureHandling()Z

    move-result v0

    if-eqz v0, :cond_1b

    sget-boolean v0, Lio/sentry/util/k;->a:Z

    if-nez v0, :cond_1b

    invoke-virtual {p0}, Lio/sentry/U2;->getBackpressureMonitor()Lio/sentry/backpressure/b;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/backpressure/c;

    if-eqz v0, :cond_1a

    new-instance v0, Lio/sentry/backpressure/a;

    invoke-direct {v0, p0}, Lio/sentry/backpressure/a;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setBackpressureMonitor(Lio/sentry/backpressure/b;)V

    :cond_1a
    invoke-virtual {p0}, Lio/sentry/U2;->getBackpressureMonitor()Lio/sentry/backpressure/b;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/backpressure/b;->start()V

    :cond_1b
    sget-boolean v0, Lio/sentry/util/k;->a:Z

    const/4 v1, 0x0

    if-nez v0, :cond_1e

    invoke-virtual {p0}, Lio/sentry/U2;->isContinuousProfilingEnabled()Z

    move-result v0

    if-eqz v0, :cond_1e

    invoke-virtual {p0}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/V0;

    if-eqz v0, :cond_1e

    :try_start_1
    invoke-static {p0}, Lio/sentry/util/b;->j(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    invoke-virtual {p0}, Lio/sentry/U2;->getProfilingTracesHz()I

    invoke-virtual {p0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    :try_start_2
    const-class v2, Lio/sentry/profiling/a;

    invoke-static {v2}, Ljava/util/ServiceLoader;->load(Ljava/lang/Class;)Ljava/util/ServiceLoader;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ServiceLoader;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1c

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    goto :goto_5

    :cond_1c
    move-object v2, v1

    :goto_5
    if-nez v2, :cond_1d

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "No continuous profiler provider found, using NoOpContinuousProfiler"

    new-array v5, v3, [Ljava/lang/Object;

    invoke-interface {v0, v2, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_7

    :catchall_0
    move-exception v2

    goto :goto_6

    :cond_1d
    new-instance v2, Ljava/lang/ClassCastException;

    invoke-direct {v2}, Ljava/lang/ClassCastException;-><init>()V

    throw v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_6
    :try_start_3
    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Failed to load continuous profiler provider, using NoOpContinuousProfiler"

    invoke-interface {v0, v4, v5, v2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_7
    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Could not load profiler, profiling will be disabled. If you are using Spring or Spring Boot with the OTEL Agent profiler init will be retried."

    new-array v5, v3, [Ljava/lang/Object;

    invoke-interface {v0, v2, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_8

    :catch_1
    move-exception v0

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v5, "Failed to create default profiling traces directory"

    invoke-interface {v2, v4, v5, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_8
    invoke-virtual {p0}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    goto :goto_9

    :cond_1e
    invoke-virtual {p0}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    :goto_9
    sget-boolean v0, Lio/sentry/util/k;->a:Z

    if-nez v0, :cond_21

    invoke-virtual {p0}, Lio/sentry/U2;->isContinuousProfilingEnabled()Z

    move-result v0

    if-eqz v0, :cond_21

    invoke-virtual {p0}, Lio/sentry/U2;->getProfilerConverter()Lio/sentry/e0;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/Z0;

    if-eqz v0, :cond_21

    sget-object v0, Lio/sentry/S1;->c:Lio/sentry/G1;

    iget-object v0, v0, Lio/sentry/G1;->l:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    :try_start_4
    const-class v2, Lio/sentry/profiling/b;

    invoke-static {v2}, Ljava/util/ServiceLoader;->load(Ljava/lang/Class;)Ljava/util/ServiceLoader;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ServiceLoader;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    :cond_1f
    if-nez v1, :cond_20

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v2, "No profile converter provider found, using NoOpProfileConverter"

    new-array v4, v3, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_b

    :catchall_1
    move-exception v1

    goto :goto_a

    :cond_20
    new-instance v1, Ljava/lang/ClassCastException;

    invoke-direct {v1}, Ljava/lang/ClassCastException;-><init>()V

    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :goto_a
    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to load profile converter provider, using NoOpProfileConverter"

    invoke-interface {v0, v2, v4, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_b
    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "Could not load profile converter. If you are using Spring or Spring Boot with the OTEL Agent, profile converter init will be retried."

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0}, Lio/sentry/U2;->getProfilerConverter()Lio/sentry/e0;

    goto :goto_c

    :cond_21
    invoke-virtual {p0}, Lio/sentry/U2;->getProfilerConverter()Lio/sentry/e0;

    :goto_c
    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    invoke-virtual {p0}, Lio/sentry/U2;->isContinuousProfilingEnabled()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {p0}, Lio/sentry/U2;->getProfileLifecycle()Lio/sentry/w1;

    move-result-object p0

    filled-new-array {v2, p0}, [Ljava/lang/Object;

    move-result-object p0

    const-string v2, "Continuous profiler is enabled %s mode: %s"

    invoke-interface {v0, v1, v2, p0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public static h(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 6

    sget-object v0, Lio/sentry/Y0;->a:Lio/sentry/Y0;

    sget-boolean v1, Lio/sentry/util/k;->a:Z

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lio/sentry/U2;->getOpenTelemetryMode()Lio/sentry/D2;

    move-result-object v2

    sget-object v3, Lio/sentry/D2;->AUTO:Lio/sentry/D2;

    invoke-virtual {v3, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const-string v2, "io.sentry.opentelemetry.agent.AgentMarker"

    invoke-static {v2, v0}, Lio/sentry/util/h;->b(Ljava/lang/String;Lio/sentry/ILogger;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_1

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "openTelemetryMode has been inferred from AUTO to AGENT"

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v2, v4, v5, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v2, Lio/sentry/D2;->AGENT:Lio/sentry/D2;

    invoke-virtual {p0, v2}, Lio/sentry/U2;->setOpenTelemetryMode(Lio/sentry/D2;)V

    goto :goto_0

    :cond_1
    const-string v2, "io.sentry.opentelemetry.agent.AgentlessMarker"

    invoke-static {v2, v0}, Lio/sentry/util/h;->b(Ljava/lang/String;Lio/sentry/ILogger;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "openTelemetryMode has been inferred from AUTO to AGENTLESS"

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v2, v4, v5, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v2, Lio/sentry/D2;->AGENTLESS:Lio/sentry/D2;

    invoke-virtual {p0, v2}, Lio/sentry/U2;->setOpenTelemetryMode(Lio/sentry/D2;)V

    goto :goto_0

    :cond_2
    const-string v2, "io.sentry.opentelemetry.agent.AgentlessSpringMarker"

    invoke-static {v2, v0}, Lio/sentry/util/h;->b(Ljava/lang/String;Lio/sentry/ILogger;)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v5, "openTelemetryMode has been inferred from AUTO to AGENTLESS_SPRING"

    new-array v3, v3, [Ljava/lang/Object;

    invoke-interface {v2, v4, v5, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    sget-object v2, Lio/sentry/D2;->AGENTLESS_SPRING:Lio/sentry/D2;

    invoke-virtual {p0, v2}, Lio/sentry/U2;->setOpenTelemetryMode(Lio/sentry/D2;)V

    :cond_3
    :goto_0
    sget-object v2, Lio/sentry/D2;->OFF:Lio/sentry/D2;

    invoke-virtual {p0}, Lio/sentry/U2;->getOpenTelemetryMode()Lio/sentry/D2;

    move-result-object v3

    const/4 v4, 0x1

    if-ne v2, v3, :cond_4

    new-instance v3, Lio/sentry/k1;

    invoke-direct {v3, v4}, Lio/sentry/k1;-><init>(I)V

    invoke-virtual {p0, v3}, Lio/sentry/U2;->setSpanFactory(Lio/sentry/q0;)V

    :cond_4
    sget-object v3, Lio/sentry/S1;->a:Lio/sentry/i0;

    invoke-interface {v3}, Lio/sentry/i0;->close()V

    invoke-virtual {p0}, Lio/sentry/U2;->getScopesStorageFactory()Lio/sentry/j0;

    invoke-virtual {p0}, Lio/sentry/U2;->getOpenTelemetryMode()Lio/sentry/D2;

    move-result-object v3

    if-ne v2, v3, :cond_5

    new-instance v0, Lio/sentry/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lio/sentry/S1;->a:Lio/sentry/i0;

    goto :goto_2

    :cond_5
    if-nez v1, :cond_6

    const-string v1, "io.sentry.opentelemetry.OtelContextScopesStorage"

    invoke-static {v1, v0}, Lio/sentry/util/h;->b(Ljava/lang/String;Lio/sentry/ILogger;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-static {v0, v1, v4}, Lio/sentry/util/h;->c(Lio/sentry/ILogger;Ljava/lang/String;Z)Ljava/lang/Class;

    move-result-object v0

    if-eqz v0, :cond_6

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v0

    invoke-virtual {v0, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    instance-of v1, v0, Lio/sentry/i0;

    if-eqz v1, :cond_6

    check-cast v0, Lio/sentry/i0;
    :try_end_0
    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    :cond_6
    new-instance v0, Lio/sentry/v;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :goto_1
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sput-object v0, Lio/sentry/S1;->a:Lio/sentry/i0;

    :goto_2
    sget-boolean v0, Lio/sentry/util/k;->a:Z

    if-nez v0, :cond_b

    invoke-virtual {p0}, Lio/sentry/U2;->getOpenTelemetryMode()Lio/sentry/D2;

    move-result-object v0

    sget-object v1, Lio/sentry/D2;->OFF:Lio/sentry/D2;

    invoke-virtual {v1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    goto/16 :goto_3

    :cond_7
    sget-object v1, Lio/sentry/util/p;->a:Ljava/util/concurrent/ConcurrentHashMap;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sget-object v2, Lio/sentry/D2;->AGENT:Lio/sentry/D2;

    if-eq v2, v0, :cond_8

    sget-object v3, Lio/sentry/D2;->AGENTLESS_SPRING:Lio/sentry/D2;

    if-ne v3, v0, :cond_9

    :cond_8
    const-string v3, "auto.http.spring_jakarta.webmvc"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring.webmvc"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring7.webmvc"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.spring_jakarta.webflux"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.spring.webflux"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.spring7.webflux"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.db.jdbc"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring_jakarta.webclient"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring.webclient"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring7.webclient"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring_jakarta.restclient"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring.restclient"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring7.restclient"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring_jakarta.resttemplate"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring.resttemplate"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.spring7.resttemplate"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.openfeign"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.http.ktor-client"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.queue.spring_jakarta.kafka.producer"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.queue.spring_jakarta.kafka.consumer"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.queue.kafka.producer"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v3, "auto.queue.kafka.consumer"

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_9
    if-ne v2, v0, :cond_a

    const-string v0, "auto.graphql.graphql"

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v0, "auto.graphql.graphql22"

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_a
    move-object v0, v1

    :goto_3
    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_b

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {p0, v1}, Lio/sentry/U2;->addIgnoredSpanOrigin(Ljava/lang/String;)V

    goto :goto_4

    :cond_b
    return-void
.end method

.method public static i()Z
    .locals 1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->isEnabled()Z

    move-result v0

    return v0
.end method

.method public static j(Lio/sentry/android/core/SentryAndroidOptions;)Z
    .locals 11

    invoke-virtual {p0}, Lio/sentry/U2;->isEnableExternalConfiguration()Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1f

    const-string v0, "sentry.properties"

    new-instance v3, Lio/sentry/S0;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    new-instance v5, Lio/sentry/config/e;

    const-string v6, "sentry."

    invoke-static {}, Ljava/lang/System;->getProperties()Ljava/util/Properties;

    move-result-object v7

    invoke-direct {v5, v6, v7}, Lio/sentry/config/e;-><init>(Ljava/lang/String;Ljava/util/Properties;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v5, Lio/sentry/config/c;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v5, "sentry.properties.file"

    invoke-static {v5}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_0

    new-instance v6, LiV1;

    invoke-direct {v6, v5, v3, v2}, LiV1;-><init>(Ljava/lang/String;Lio/sentry/S0;Z)V

    invoke-virtual {v6}, LiV1;->k()Ljava/util/Properties;

    move-result-object v5

    if-eqz v5, :cond_0

    new-instance v6, Lio/sentry/config/e;

    invoke-direct {v6, v5}, Lio/sentry/config/e;-><init>(Ljava/util/Properties;)V

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    const-string v5, "SENTRY_PROPERTIES_FILE"

    invoke-static {v5}, Ljava/lang/System;->getenv(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_1

    new-instance v6, LiV1;

    invoke-direct {v6, v5, v3, v2}, LiV1;-><init>(Ljava/lang/String;Lio/sentry/S0;Z)V

    invoke-virtual {v6}, LiV1;->k()Ljava/util/Properties;

    move-result-object v5

    if-eqz v5, :cond_1

    new-instance v6, Lio/sentry/config/e;

    invoke-direct {v6, v5}, Lio/sentry/config/e;-><init>(Ljava/util/Properties;)V

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    const-class v5, Lio/sentry/config/a;

    invoke-virtual {v5}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v5

    invoke-static {v5}, Lio/sentry/util/b;->d(Ljava/lang/ClassLoader;)Ljava/lang/ClassLoader;

    move-result-object v5

    const/4 v6, 0x0

    :try_start_0
    invoke-virtual {v5, v0}, Ljava/lang/ClassLoader;->getResourceAsStream(Ljava/lang/String;)Ljava/io/InputStream;

    move-result-object v5
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v5, :cond_2

    :try_start_1
    new-instance v7, Ljava/io/BufferedInputStream;

    invoke-direct {v7, v5}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    new-instance v8, Ljava/util/Properties;

    invoke-direct {v8}, Ljava/util/Properties;-><init>()V

    invoke-virtual {v8, v7}, Ljava/util/Properties;->load(Ljava/io/InputStream;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-virtual {v7}, Ljava/io/BufferedInputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_5

    :catch_0
    move-exception v5

    goto :goto_4

    :catchall_0
    move-exception v7

    goto :goto_1

    :catchall_1
    move-exception v8

    :try_start_5
    invoke-virtual {v7}, Ljava/io/BufferedInputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v7

    :try_start_6
    invoke-virtual {v8, v7}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v8
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_1
    :try_start_7
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    goto :goto_2

    :catchall_3
    move-exception v5

    :try_start_8
    invoke-virtual {v7, v5}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v7

    :cond_2
    if-eqz v5, :cond_3

    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_0

    :cond_3
    :goto_3
    move-object v8, v6

    goto :goto_5

    :goto_4
    sget-object v7, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v8, "Failed to load Sentry configuration from classpath resource: %s"

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v3, v7, v5, v8, v9}, Lio/sentry/S0;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_3

    :goto_5
    if-eqz v8, :cond_4

    new-instance v5, Lio/sentry/config/e;

    invoke-direct {v5, v8}, Lio/sentry/config/e;-><init>(Ljava/util/Properties;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    new-instance v5, LiV1;

    invoke-direct {v5, v0, v3, v1}, LiV1;-><init>(Ljava/lang/String;Lio/sentry/S0;Z)V

    invoke-virtual {v5}, LiV1;->k()Ljava/util/Properties;

    move-result-object v0

    if-eqz v0, :cond_5

    new-instance v3, Lio/sentry/config/e;

    invoke-direct {v3, v0}, Lio/sentry/config/e;-><init>(Ljava/util/Properties;)V

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    new-instance v0, Lio/sentry/config/b;

    invoke-direct {v0, v4}, Lio/sentry/config/b;-><init>(Ljava/util/ArrayList;)V

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    new-instance v4, Lio/sentry/H;

    invoke-direct {v4}, Lio/sentry/H;-><init>()V

    const-string v5, "dsn"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->a:Ljava/lang/String;

    const-string v5, "environment"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->b:Ljava/lang/String;

    const-string v5, "release"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->c:Ljava/lang/String;

    const-string v5, "dist"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->d:Ljava/lang/String;

    const-string v5, "servername"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->e:Ljava/lang/String;

    const-string v5, "uncaught.handler.enabled"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->f:Ljava/lang/Boolean;

    const-string v5, "uncaught.handler.print-stacktrace"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->y:Ljava/lang/Boolean;

    const-string v5, "sample-rate"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_6

    :try_start_9
    invoke-static {v5}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v5
    :try_end_9
    .catch Ljava/lang/NumberFormatException; {:try_start_9 .. :try_end_9} :catch_1

    goto :goto_6

    :catch_1
    :cond_6
    move-object v5, v6

    :goto_6
    iput-object v5, v4, Lio/sentry/H;->i:Ljava/lang/Double;

    const-string v5, "traces-sample-rate"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_7

    :try_start_a
    invoke-static {v5}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v5
    :try_end_a
    .catch Ljava/lang/NumberFormatException; {:try_start_a .. :try_end_a} :catch_2

    goto :goto_7

    :catch_2
    :cond_7
    move-object v5, v6

    :goto_7
    iput-object v5, v4, Lio/sentry/H;->j:Ljava/lang/Double;

    const-string v5, "profiles-sample-rate"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_8

    :try_start_b
    invoke-static {v5}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v5
    :try_end_b
    .catch Ljava/lang/NumberFormatException; {:try_start_b .. :try_end_b} :catch_3

    goto :goto_8

    :catch_3
    :cond_8
    move-object v5, v6

    :goto_8
    iput-object v5, v4, Lio/sentry/H;->k:Ljava/lang/Double;

    const-string v5, "debug"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->g:Ljava/lang/Boolean;

    const-string v5, "enable-deduplication"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->h:Ljava/lang/Boolean;

    const-string v5, "send-client-reports"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->z:Ljava/lang/Boolean;

    const-string v5, "force-init"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->Q:Ljava/lang/Boolean;

    const-string v5, "max-request-body-size"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_9

    sget-object v7, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v5, v7}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lio/sentry/S2;->valueOf(Ljava/lang/String;)Lio/sentry/S2;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->l:Lio/sentry/S2;

    :cond_9
    invoke-virtual {v0}, Lio/sentry/config/b;->b()Ljava/util/Map;

    move-result-object v5

    check-cast v5, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v5}, Ljava/util/concurrent/ConcurrentHashMap;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_9
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iget-object v9, v4, Lio/sentry/H;->m:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v9, v8, v7}, Ljava/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    :cond_a
    const-string v5, "proxy.host"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v7, "proxy.user"

    invoke-virtual {v0, v7}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "proxy.pass"

    invoke-virtual {v0, v8}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const-string v9, "proxy.port"

    invoke-virtual {v0, v9}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_b

    goto :goto_a

    :cond_b
    const-string v9, "80"

    :goto_a
    if-eqz v5, :cond_c

    new-instance v10, Lio/sentry/R2;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    iput-object v5, v10, Lio/sentry/R2;->a:Ljava/lang/String;

    iput-object v9, v10, Lio/sentry/R2;->b:Ljava/lang/String;

    iput-object v7, v10, Lio/sentry/R2;->c:Ljava/lang/String;

    iput-object v8, v10, Lio/sentry/R2;->d:Ljava/lang/String;

    iput-object v10, v4, Lio/sentry/H;->n:Lio/sentry/R2;

    :cond_c
    const-string v5, "in-app-includes"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->c(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_b
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_d

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iget-object v8, v4, Lio/sentry/H;->p:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v8, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_d
    const-string v5, "in-app-excludes"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->c(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_c
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_e

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iget-object v8, v4, Lio/sentry/H;->o:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v8, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_c

    :cond_e
    const-string v5, "trace-propagation-targets"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_f

    invoke-interface {v0, v5}, Lio/sentry/config/d;->c(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    goto :goto_d

    :cond_f
    move-object v5, v6

    :goto_d
    if-nez v5, :cond_10

    const-string v7, "tracing-origins"

    invoke-virtual {v0, v7}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_10

    invoke-interface {v0, v7}, Lio/sentry/config/d;->c(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    :cond_10
    if-eqz v5, :cond_13

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_11
    :goto_e
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_13

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iget-object v8, v4, Lio/sentry/H;->q:Ljava/util/concurrent/CopyOnWriteArrayList;

    if-nez v8, :cond_12

    new-instance v8, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v8}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v8, v4, Lio/sentry/H;->q:Ljava/util/concurrent/CopyOnWriteArrayList;

    :cond_12
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_11

    iget-object v8, v4, Lio/sentry/H;->q:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v8, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_e

    :cond_13
    const-string v5, "context-tags"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->c(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_f
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_14

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iget-object v8, v4, Lio/sentry/H;->r:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v8, v7}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_f

    :cond_14
    const-string v5, "proguard-uuid"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->s:Ljava/lang/String;

    const-string v5, "bundle-ids"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->c(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_10
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_15

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    iget-object v8, v4, Lio/sentry/H;->A:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v8, v7}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    goto :goto_10

    :cond_15
    const-string v5, "idle-timeout"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->t:Ljava/lang/Long;

    const-string v5, "shutdown-timeout-millis"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->u:Ljava/lang/Long;

    const-string v5, "session-flush-timeout-millis"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->v:Ljava/lang/Long;

    const-string v5, "ignored-errors"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v7, ","

    if-eqz v5, :cond_16

    invoke-virtual {v5, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    goto :goto_11

    :cond_16
    move-object v5, v6

    :goto_11
    iput-object v5, v4, Lio/sentry/H;->x:Ljava/util/List;

    const-string v5, "enabled"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->B:Ljava/lang/Boolean;

    const-string v5, "enable-pretty-serialization-output"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->C:Ljava/lang/Boolean;

    const-string v5, "send-modules"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->J:Ljava/lang/Boolean;

    const-string v5, "send-default-pii"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->K:Ljava/lang/Boolean;

    const-string v5, "ignored-checkins"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_17

    invoke-virtual {v5, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    goto :goto_12

    :cond_17
    move-object v5, v6

    :goto_12
    iput-object v5, v4, Lio/sentry/H;->H:Ljava/util/List;

    const-string v5, "ignored-transactions"

    invoke-virtual {v0, v5}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_18

    invoke-virtual {v5, v7}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    goto :goto_13

    :cond_18
    move-object v5, v6

    :goto_13
    iput-object v5, v4, Lio/sentry/H;->I:Ljava/util/List;

    const-string v5, "enable-backpressure-handling"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->L:Ljava/lang/Boolean;

    const-string v5, "enable-database-transaction-tracing"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->M:Ljava/lang/Boolean;

    const-string v5, "enable-cache-tracing"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->N:Ljava/lang/Boolean;

    const-string v5, "enable-queue-tracing"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->O:Ljava/lang/Boolean;

    const-string v5, "global-hub-mode"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->P:Ljava/lang/Boolean;

    const-string v5, "capture-open-telemetry-events"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->R:Ljava/lang/Boolean;

    const-string v5, "logs.enabled"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->E:Ljava/lang/Boolean;

    const-string v5, "metrics.enabled"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v4, Lio/sentry/H;->F:Ljava/lang/Boolean;

    const-string v5, "ignored-exceptions-for-type"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->c(Ljava/lang/String;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_14
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_1a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    :try_start_c
    invoke-static {v7}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v8

    const-class v9, Ljava/lang/Throwable;

    invoke-virtual {v9, v8}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v9

    if-eqz v9, :cond_19

    iget-object v9, v4, Lio/sentry/H;->w:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v9, v8}, Ljava/util/concurrent/CopyOnWriteArraySet;->add(Ljava/lang/Object;)Z

    goto :goto_14

    :cond_19
    sget-object v8, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v9, "Skipping setting %s as ignored-exception-for-type. Reason: %s does not extend Throwable"

    filled-new-array {v7, v7}, [Ljava/lang/Object;

    move-result-object v10

    invoke-interface {v3, v8, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_c
    .catch Ljava/lang/ClassNotFoundException; {:try_start_c .. :try_end_c} :catch_4

    goto :goto_14

    :catch_4
    sget-object v8, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v9, "Skipping setting %s as ignored-exception-for-type. Reason: %s class is not found"

    filled-new-array {v7, v7}, [Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v3, v8, v9, v7}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_14

    :cond_1a
    const-string v3, "cron.default-checkin-margin"

    invoke-interface {v0, v3}, Lio/sentry/config/d;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v3

    const-string v5, "cron.default-max-runtime"

    invoke-interface {v0, v5}, Lio/sentry/config/d;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v5

    const-string v7, "cron.default-timezone"

    invoke-virtual {v0, v7}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "cron.default-failure-issue-threshold"

    invoke-interface {v0, v8}, Lio/sentry/config/d;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v8

    const-string v9, "cron.default-recovery-threshold"

    invoke-interface {v0, v9}, Lio/sentry/config/d;->a(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v9

    if-nez v3, :cond_1b

    if-nez v5, :cond_1b

    if-nez v7, :cond_1b

    if-nez v8, :cond_1b

    if-eqz v9, :cond_1c

    :cond_1b
    new-instance v10, Lio/sentry/K2;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    iput-object v3, v10, Lio/sentry/K2;->a:Ljava/lang/Long;

    iput-object v5, v10, Lio/sentry/K2;->b:Ljava/lang/Long;

    iput-object v7, v10, Lio/sentry/K2;->c:Ljava/lang/String;

    iput-object v8, v10, Lio/sentry/K2;->d:Ljava/lang/Long;

    iput-object v9, v10, Lio/sentry/K2;->e:Ljava/lang/Long;

    iput-object v10, v4, Lio/sentry/H;->X:Lio/sentry/K2;

    :cond_1c
    const-string v3, "enable-strict-trace-continuation"

    invoke-interface {v0, v3}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/H;->V:Ljava/lang/Boolean;

    const-string v3, "org-id"

    invoke-virtual {v0, v3}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/H;->W:Ljava/lang/String;

    const-string v3, "enable-spotlight"

    invoke-interface {v0, v3}, Lio/sentry/config/d;->d(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/H;->D:Ljava/lang/Boolean;

    const-string v3, "spotlight-connection-url"

    invoke-virtual {v0, v3}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/H;->G:Ljava/lang/String;

    const-string v3, "profile-session-sample-rate"

    invoke-virtual {v0, v3}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_1d

    :try_start_d
    invoke-static {v3}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v6
    :try_end_d
    .catch Ljava/lang/NumberFormatException; {:try_start_d .. :try_end_d} :catch_5

    :catch_5
    :cond_1d
    iput-object v6, v4, Lio/sentry/H;->S:Ljava/lang/Double;

    const-string v3, "profiling-traces-dir-path"

    invoke-virtual {v0, v3}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v4, Lio/sentry/H;->T:Ljava/lang/String;

    const-string v3, "profile-lifecycle"

    invoke-virtual {v0, v3}, Lio/sentry/config/b;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1e

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1e

    invoke-virtual {v0}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/w1;->valueOf(Ljava/lang/String;)Lio/sentry/w1;

    move-result-object v0

    iput-object v0, v4, Lio/sentry/H;->U:Lio/sentry/w1;

    :cond_1e
    invoke-virtual {p0, v4}, Lio/sentry/U2;->merge(Lio/sentry/H;)V

    :cond_1f
    invoke-virtual {p0}, Lio/sentry/U2;->getDsn()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0}, Lio/sentry/U2;->isEnabled()Z

    move-result v3

    if-eqz v3, :cond_22

    if-eqz v0, :cond_20

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_20

    goto :goto_15

    :cond_20
    if-eqz v0, :cond_21

    invoke-virtual {p0}, Lio/sentry/U2;->retrieveParsedDsn()Lio/sentry/C;

    return v2

    :cond_21
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK."

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_22
    :goto_15
    invoke-static {}, Lio/sentry/S1;->b()V

    return v1
.end method
