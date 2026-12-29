.class public final Lio/sentry/android/core/V;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/F;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/sentry/android/core/T;

.field public final c:Lio/sentry/android/core/SentryAndroidOptions;

.field public final d:Ljava/util/concurrent/Future;

.field public final e:Lio/sentry/util/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/util/f;

    new-instance v1, Lio/sentry/B0;

    const/16 v2, 0xd

    invoke-direct {v1, v2}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v0, v1}, Lio/sentry/util/f;-><init>(Lio/sentry/util/e;)V

    iput-object v0, p0, Lio/sentry/android/core/V;->e:Lio/sentry/util/f;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-eqz v0, :cond_0

    move-object p1, v0

    :cond_0
    iput-object p1, p0, Lio/sentry/android/core/V;->a:Landroid/content/Context;

    iput-object p2, p0, Lio/sentry/android/core/V;->b:Lio/sentry/android/core/T;

    iput-object p3, p0, Lio/sentry/android/core/V;->c:Lio/sentry/android/core/SentryAndroidOptions;

    new-instance p1, Lio/sentry/android/core/U;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    :try_start_0
    new-instance p2, Ld9;

    const/16 v0, 0x13

    invoke-direct {p2, v0, p0, p3}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;

    move-result-object p2
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p2

    invoke-virtual {p3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p3

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v1, "Device info caching task rejected."

    invoke-interface {p3, v0, v1, p2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p2, 0x0

    :goto_0
    iput-object p2, p0, Lio/sentry/android/core/V;->d:Ljava/util/concurrent/Future;

    invoke-interface {p1}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/Y1;Lio/sentry/L;)V
    .locals 7

    iget-object v0, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v0

    if-nez v0, :cond_0

    new-instance v0, Lio/sentry/protocol/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    :cond_0
    iget-object v1, p0, Lio/sentry/android/core/V;->a:Landroid/content/Context;

    sget-object v2, Lio/sentry/android/core/S;->c:Lvy2;

    invoke-virtual {v2, v1}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iput-object v1, v0, Lio/sentry/protocol/a;->e:Ljava/lang/String;

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v1

    iget-object v2, p0, Lio/sentry/android/core/V;->c:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v1, v2}, Lio/sentry/android/core/performance/g;->b(Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/h;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    invoke-virtual {v1}, Lio/sentry/android/core/performance/h;->b()Lio/sentry/y2;

    move-result-object v1

    if-nez v1, :cond_1

    move-object v4, v3

    goto :goto_0

    :cond_1
    iget-wide v1, v1, Lio/sentry/y2;->a:J

    long-to-double v1, v1

    const-wide v4, 0x412e848000000000L    # 1000000.0

    div-double/2addr v1, v4

    double-to-long v1, v1

    new-instance v4, Ljava/util/Date;

    invoke-direct {v4, v1, v2}, Ljava/util/Date;-><init>(J)V

    :goto_0
    iput-object v4, v0, Lio/sentry/protocol/a;->b:Ljava/util/Date;

    :cond_2
    invoke-static {p2}, Lio/sentry/util/b;->m(Lio/sentry/L;)Z

    move-result p2

    if-nez p2, :cond_3

    iget-object p2, v0, Lio/sentry/protocol/a;->k:Ljava/lang/Boolean;

    if-nez p2, :cond_3

    sget-object p2, Lio/sentry/android/core/I;->e:Lio/sentry/android/core/I;

    iget-object p2, p2, Lio/sentry/android/core/I;->d:Ljava/lang/Boolean;

    if-eqz p2, :cond_3

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    xor-int/lit8 p2, p2, 0x1

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    iput-object p2, v0, Lio/sentry/protocol/a;->k:Ljava/lang/Boolean;

    :cond_3
    iget-object p2, p0, Lio/sentry/android/core/V;->a:Landroid/content/Context;

    iget-object v1, p0, Lio/sentry/android/core/V;->c:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    iget-object v4, p0, Lio/sentry/android/core/V;->b:Lio/sentry/android/core/T;

    invoke-static {p2, v2, v4}, Lio/sentry/android/core/S;->n(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-static {p2, v4}, Lio/sentry/android/core/S;->p(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;)Ljava/lang/String;

    move-result-object v2

    iget-object v5, p1, Lio/sentry/Y1;->l:Ljava/lang/String;

    if-nez v5, :cond_4

    iput-object v2, p1, Lio/sentry/Y1;->l:Ljava/lang/String;

    :cond_4
    iget-object v2, p0, Lio/sentry/android/core/V;->d:Ljava/util/concurrent/Future;

    const-string v5, "Failed to retrieve device info"

    if-eqz v2, :cond_5

    :try_start_0
    invoke-interface {v2}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/android/core/Y;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v3, v2

    goto :goto_1

    :catchall_0
    move-exception v2

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v6, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {v1, v6, v5, v2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_5
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 v6, 0x0

    new-array v6, v6, [Ljava/lang/Object;

    invoke-interface {v1, v2, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_1
    invoke-static {p2, v4, v3, v0}, Lio/sentry/android/core/S;->y(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;Lio/sentry/android/core/Y;Lio/sentry/protocol/a;)V

    :cond_6
    iget-object p1, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {p1, v0}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    return-void
.end method

.method public final b(Lio/sentry/Y1;ZZ)V
    .locals 8

    iget-object v0, p1, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    if-nez v0, :cond_0

    new-instance v0, Lio/sentry/protocol/I;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p1, Lio/sentry/Y1;->i:Lio/sentry/protocol/I;

    :cond_0
    iget-object v1, v0, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    if-nez v1, :cond_1

    iget-object v1, p0, Lio/sentry/android/core/V;->a:Landroid/content/Context;

    invoke-static {v1}, Lio/sentry/android/core/e0;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lio/sentry/protocol/I;->b:Ljava/lang/String;

    :cond_1
    iget-object v1, v0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    iget-object v2, p0, Lio/sentry/android/core/V;->c:Lio/sentry/android/core/SentryAndroidOptions;

    if-nez v1, :cond_2

    invoke-virtual {v2}, Lio/sentry/U2;->isSendDefaultPii()Z

    move-result v1

    if-eqz v1, :cond_2

    const-string v1, "{{auto}}"

    iput-object v1, v0, Lio/sentry/protocol/I;->d:Ljava/lang/String;

    :cond_2
    iget-object v0, p1, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    invoke-virtual {v0}, Lio/sentry/protocol/e;->f()Lio/sentry/protocol/h;

    move-result-object v1

    const-string v3, "Failed to retrieve device info"

    iget-object v4, p0, Lio/sentry/android/core/V;->d:Ljava/util/concurrent/Future;

    const/4 v5, 0x0

    if-nez v1, :cond_6

    if-eqz v4, :cond_3

    :try_start_0
    invoke-interface {v4}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/core/Y;

    invoke-virtual {v1, p2, p3}, Lio/sentry/android/core/Y;->a(ZZ)Lio/sentry/protocol/h;

    move-result-object p2

    invoke-virtual {v0, p2}, Lio/sentry/protocol/e;->q(Lio/sentry/protocol/h;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p3

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {p3, v1, v3, p2}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-array v1, v5, [Ljava/lang/Object;

    invoke-interface {p2, p3, v3, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_0
    invoke-virtual {v0}, Lio/sentry/protocol/e;->h()Lio/sentry/protocol/q;

    move-result-object p2

    if-eqz v4, :cond_4

    :try_start_1
    invoke-interface {v4}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lio/sentry/android/core/Y;

    iget-object p3, p3, Lio/sentry/android/core/Y;->g:Lio/sentry/protocol/q;

    invoke-virtual {v0, p3}, Lio/sentry/protocol/e;->t(Lio/sentry/protocol/q;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p3

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v6, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v7, "Failed to retrieve os system"

    invoke-interface {v1, v6, v7, p3}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_4
    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p3

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-array v6, v5, [Ljava/lang/Object;

    invoke-interface {p3, v1, v3, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_1
    if-eqz p2, :cond_6

    iget-object p3, p2, Lio/sentry/protocol/q;->a:Ljava/lang/String;

    if-eqz p3, :cond_5

    invoke-virtual {p3}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_5

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v6, "os_"

    invoke-direct {v1, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p3

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p3, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    goto :goto_2

    :cond_5
    const-string p3, "os_1"

    :goto_2
    invoke-virtual {v0, p2, p3}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :cond_6
    if-eqz v4, :cond_8

    :try_start_2
    invoke-interface {v4}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lio/sentry/android/core/Y;

    iget-object p2, p2, Lio/sentry/android/core/Y;->e:LvJ1;

    if-eqz p2, :cond_9

    new-instance p3, Ljava/util/HashMap;

    invoke-direct {p3}, Ljava/util/HashMap;-><init>()V

    const-string v0, "isSideLoaded"

    iget-boolean v1, p2, LvJ1;->a:Z

    invoke-static {v1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p3, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p2, p2, LvJ1;->b:Ljava/lang/String;

    if-eqz p2, :cond_7

    const-string v0, "installerStore"

    invoke-virtual {p3, v0, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    invoke-virtual {p3}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_3
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_9

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/util/Map$Entry;

    invoke-interface {p3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-interface {p3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    invoke-virtual {p1, v0, p3}, Lio/sentry/Y1;->b(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_3

    :catchall_2
    move-exception p1

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p2

    sget-object p3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v0, "Error getting side loaded info."

    invoke-interface {p2, p3, v0, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :cond_8
    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    new-array p3, v5, [Ljava/lang/Object;

    invoke-interface {p1, p2, v3, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_9
    :goto_4
    return-void
.end method

.method public final c(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/W2;
    .locals 1

    invoke-virtual {p0, p1, p2}, Lio/sentry/android/core/V;->d(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lio/sentry/android/core/V;->a(Lio/sentry/Y1;Lio/sentry/L;)V

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2, v0}, Lio/sentry/android/core/V;->b(Lio/sentry/Y1;ZZ)V

    return-object p1
.end method

.method public final d(Lio/sentry/Y1;Lio/sentry/L;)Z
    .locals 2

    invoke-static {p2}, Lio/sentry/util/b;->v(Lio/sentry/L;)Z

    move-result p2

    if-eqz p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    iget-object p2, p0, Lio/sentry/android/core/V;->c:Lio/sentry/android/core/SentryAndroidOptions;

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

.method public final e(Lio/sentry/v2;)Lio/sentry/v2;
    .locals 6

    iget-object v0, p0, Lio/sentry/android/core/V;->c:Lio/sentry/android/core/SentryAndroidOptions;

    :try_start_0
    const-string v1, "device.brand"

    new-instance v2, Lio/sentry/protocol/n;

    sget-object v3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-direct {v2, v3, v4}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {p1, v1, v2}, Lio/sentry/v2;->a(Ljava/lang/String;Lio/sentry/protocol/n;)V

    const-string v1, "device.model"

    new-instance v2, Lio/sentry/protocol/n;

    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v3}, Lio/sentry/V1;->apiName()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v2, v5, v4}, Lio/sentry/protocol/n;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, v1, v2}, Lio/sentry/v2;->a(Ljava/lang/String;Lio/sentry/protocol/n;)V

    const-string v1, "device.family"

    new-instance v2, Lio/sentry/protocol/n;

    iget-object v4, p0, Lio/sentry/android/core/V;->e:Lio/sentry/util/f;

    invoke-virtual {v4}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v3}, Lio/sentry/V1;->apiName()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v4}, Lio/sentry/protocol/n;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, v1, v2}, Lio/sentry/v2;->a(Ljava/lang/String;Lio/sentry/protocol/n;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to retrieve device info"

    invoke-interface {v2, v3, v4, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    :try_start_1
    const-string v1, "os.name"

    new-instance v2, Lio/sentry/protocol/n;

    sget-object v3, Lio/sentry/V1;->STRING:Lio/sentry/V1;

    const-string v4, "Android"

    invoke-direct {v2, v3, v4}, Lio/sentry/protocol/n;-><init>(Lio/sentry/V1;Ljava/lang/Object;)V

    invoke-virtual {p1, v1, v2}, Lio/sentry/v2;->a(Ljava/lang/String;Lio/sentry/protocol/n;)V

    const-string v1, "os.version"

    new-instance v2, Lio/sentry/protocol/n;

    sget-object v4, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v3}, Lio/sentry/V1;->apiName()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3, v4}, Lio/sentry/protocol/n;-><init>(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-virtual {p1, v1, v2}, Lio/sentry/v2;->a(Ljava/lang/String;Lio/sentry/protocol/n;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Failed to retrieve os system"

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    return-object p1
.end method

.method public final g(Lio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;
    .locals 9

    invoke-virtual {p0, p1, p2}, Lio/sentry/android/core/V;->d(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v0

    const/4 v1, 0x1

    if-eqz v0, :cond_4

    invoke-virtual {p0, p1, p2}, Lio/sentry/android/core/V;->a(Lio/sentry/Y1;Lio/sentry/L;)V

    invoke-virtual {p1}, Lio/sentry/k2;->e()Ljava/util/ArrayList;

    move-result-object v2

    if-eqz v2, :cond_4

    invoke-static {p2}, Lio/sentry/util/b;->m(Lio/sentry/L;)Z

    move-result p2

    invoke-virtual {p1}, Lio/sentry/k2;->e()Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/protocol/E;

    sget-object v4, Lio/sentry/android/core/internal/util/e;->a:Lio/sentry/android/core/internal/util/e;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v3, Lio/sentry/protocol/E;->a:Ljava/lang/Long;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v6

    invoke-virtual {v6}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v6

    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x24

    if-lt v7, v8, :cond_1

    invoke-static {v6}, LJY0;->b(Ljava/lang/Thread;)J

    move-result-wide v6

    goto :goto_1

    :cond_1
    invoke-virtual {v6}, Ljava/lang/Thread;->getId()J

    move-result-wide v6

    :goto_1
    cmp-long v4, v6, v4

    if-nez v4, :cond_2

    move v4, v1

    goto :goto_2

    :cond_2
    const/4 v4, 0x0

    :goto_2
    iget-object v5, v3, Lio/sentry/protocol/E;->f:Ljava/lang/Boolean;

    if-nez v5, :cond_3

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    iput-object v5, v3, Lio/sentry/protocol/E;->f:Ljava/lang/Boolean;

    :cond_3
    if-nez p2, :cond_0

    iget-object v5, v3, Lio/sentry/protocol/E;->h:Ljava/lang/Boolean;

    if-nez v5, :cond_0

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    iput-object v4, v3, Lio/sentry/protocol/E;->h:Ljava/lang/Boolean;

    goto :goto_0

    :cond_4
    invoke-virtual {p0, p1, v1, v0}, Lio/sentry/android/core/V;->b(Lio/sentry/Y1;ZZ)V

    invoke-virtual {p1}, Lio/sentry/k2;->d()Ljava/util/ArrayList;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-le v0, v1, :cond_6

    invoke-static {v1, p2}, Lvk;->g(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/v;

    const-string v1, "java.lang"

    iget-object v2, v0, Lio/sentry/protocol/v;->c:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_6

    iget-object v0, v0, Lio/sentry/protocol/v;->e:Lio/sentry/protocol/C;

    if-eqz v0, :cond_6

    iget-object v0, v0, Lio/sentry/protocol/C;->a:Ljava/util/List;

    if-eqz v0, :cond_6

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/protocol/A;

    const-string v2, "com.android.internal.os.RuntimeInit$MethodAndArgsCaller"

    iget-object v1, v1, Lio/sentry/protocol/A;->f:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-static {p2}, Ljava/util/Collections;->reverse(Ljava/util/List;)V

    :cond_6
    return-object p1
.end method

.method public final h(Lio/sentry/protocol/F;Lio/sentry/L;)Lio/sentry/protocol/F;
    .locals 1

    invoke-virtual {p0, p1, p2}, Lio/sentry/android/core/V;->d(Lio/sentry/Y1;Lio/sentry/L;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lio/sentry/android/core/V;->a(Lio/sentry/Y1;Lio/sentry/L;)V

    :cond_0
    const/4 p2, 0x0

    invoke-virtual {p0, p1, p2, v0}, Lio/sentry/android/core/V;->b(Lio/sentry/Y1;ZZ)V

    return-object p1
.end method
