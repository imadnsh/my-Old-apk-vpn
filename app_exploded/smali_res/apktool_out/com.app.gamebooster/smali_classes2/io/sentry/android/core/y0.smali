.class public final synthetic Lio/sentry/android/core/y0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/R1;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/T;

.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Lio/sentry/R1;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Lio/sentry/R1;Lio/sentry/android/core/T;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lio/sentry/android/core/y0;->a:Lio/sentry/android/core/T;

    iput-object p1, p0, Lio/sentry/android/core/y0;->b:Landroid/content/Context;

    iput-object p2, p0, Lio/sentry/android/core/y0;->c:Lio/sentry/R1;

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    iget-object v0, v1, Lio/sentry/android/core/y0;->a:Lio/sentry/android/core/T;

    iget-object v3, v1, Lio/sentry/android/core/y0;->b:Landroid/content/Context;

    iget-object v11, v1, Lio/sentry/android/core/y0;->c:Lio/sentry/R1;

    const-string v4, "timber.log.Timber"

    invoke-static {v2, v4}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v4

    const-string v5, "androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks"

    invoke-static {v2, v5}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v5

    const/4 v6, 0x0

    if-eqz v5, :cond_0

    const-string v5, "io.sentry.android.fragment.FragmentLifecycleIntegration"

    invoke-static {v2, v5}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_0

    const/4 v5, 0x1

    goto :goto_0

    :cond_0
    move v5, v6

    :goto_0
    if-eqz v4, :cond_1

    const-string v4, "io.sentry.android.timber.SentryTimberIntegration"

    invoke-static {v2, v4}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_1

    const/4 v8, 0x1

    goto :goto_1

    :cond_1
    move v8, v6

    :goto_1
    const-string v4, "io.sentry.android.replay.ReplayIntegration"

    invoke-static {v2, v4}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v9

    const-string v4, "io.sentry.android.distribution.DistributionIntegration"

    invoke-static {v2, v4}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v10

    new-instance v4, Lio/sentry/android/core/T;

    invoke-direct {v4, v0}, Lio/sentry/android/core/T;-><init>(Lio/sentry/ILogger;)V

    move v6, v5

    new-instance v5, Lio/sentry/util/h;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    move v12, v6

    new-instance v6, LOk;

    new-instance v13, Lio/sentry/android/core/T;

    const/4 v14, 0x3

    invoke-direct {v13, v14}, Lio/sentry/android/core/T;-><init>(I)V

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    new-instance v14, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v14}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v14, v6, LOk;->c:Ljava/lang/Object;

    new-instance v14, Ljava/util/WeakHashMap;

    invoke-direct {v14}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v14, v6, LOk;->d:Ljava/lang/Object;

    new-instance v14, Lio/sentry/util/a;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    iput-object v14, v6, LOk;->f:Ljava/lang/Object;

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v14

    new-instance v15, Lio/sentry/util/f;

    new-instance v7, Lio/sentry/util/g;

    invoke-direct {v7, v5, v14}, Lio/sentry/util/g;-><init>(Lio/sentry/util/h;Lio/sentry/ILogger;)V

    invoke-direct {v15, v7}, Lio/sentry/util/f;-><init>(Lio/sentry/util/e;)V

    iput-object v15, v6, LOk;->g:Ljava/lang/Object;

    new-instance v7, Lio/sentry/util/f;

    new-instance v14, Lio/sentry/B0;

    const/4 v15, 0x6

    invoke-direct {v14, v15}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v7, v14}, Lio/sentry/util/f;-><init>(Lio/sentry/util/e;)V

    iput-object v7, v6, LOk;->a:Ljava/lang/Object;

    iput-object v2, v6, LOk;->b:Ljava/lang/Object;

    iput-object v13, v6, LOk;->e:Ljava/lang/Object;

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v7

    if-eqz v7, :cond_2

    goto :goto_2

    :cond_2
    move-object v7, v3

    :goto_2
    invoke-virtual {v2, v0}, Lio/sentry/U2;->setLogger(Lio/sentry/ILogger;)V

    new-instance v13, Lio/sentry/android/core/x;

    invoke-direct {v13}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v2, v13}, Lio/sentry/U2;->setFatalLogger(Lio/sentry/ILogger;)V

    sget-object v13, Lio/sentry/K1;->CURRENT:Lio/sentry/K1;

    invoke-virtual {v2, v13}, Lio/sentry/U2;->setDefaultScopeType(Lio/sentry/K1;)V

    sget-object v13, Lio/sentry/D2;->OFF:Lio/sentry/D2;

    invoke-virtual {v2, v13}, Lio/sentry/U2;->setOpenTelemetryMode(Lio/sentry/D2;)V

    new-instance v13, Lio/sentry/android/core/A0;

    invoke-direct {v13}, Lio/sentry/android/core/A0;-><init>()V

    invoke-virtual {v2, v13}, Lio/sentry/U2;->setDateProvider(Lio/sentry/c2;)V

    invoke-virtual {v2}, Lio/sentry/U2;->getLogs()Lio/sentry/M2;

    move-result-object v13

    new-instance v14, Lio/sentry/android/core/x;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    iput-object v14, v13, Lio/sentry/M2;->b:Lio/sentry/logger/c;

    invoke-virtual {v2}, Lio/sentry/U2;->getMetrics()Lio/sentry/N2;

    move-result-object v13

    new-instance v14, Lio/sentry/android/core/x;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    iput-object v14, v13, Lio/sentry/N2;->b:Lio/sentry/metrics/b;

    const-wide/16 v13, 0xfa0

    invoke-virtual {v2, v13, v14}, Lio/sentry/U2;->setFlushTimeoutMillis(J)V

    new-instance v13, Lio/sentry/android/core/internal/util/p;

    invoke-direct {v13, v7, v0, v4}, Lio/sentry/android/core/internal/util/p;-><init>(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)V

    invoke-virtual {v2, v13}, Lio/sentry/android/core/SentryAndroidOptions;->setFrameMetricsCollector(Lio/sentry/android/core/internal/util/p;)V

    invoke-static {v7, v4, v2}, Lio/sentry/android/core/S;->d(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/SentryAndroidOptions;)V

    new-instance v0, Ljava/io/File;

    invoke-virtual {v7}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v13

    const-string v14, "sentry"

    invoke-direct {v0, v13, v14}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lio/sentry/U2;->setCacheDirPath(Ljava/lang/String;)V

    sget-object v0, Lio/sentry/android/core/anr/e;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v13, 0x1

    invoke-virtual {v0, v13}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-static {v7, v4}, Lio/sentry/android/core/S;->o(Landroid/content/Context;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo;

    move-result-object v0

    if-eqz v0, :cond_4

    invoke-virtual {v2}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v13

    if-nez v13, :cond_3

    invoke-static {v0, v4}, Lio/sentry/android/core/S;->p(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;)Ljava/lang/String;

    move-result-object v13

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v15, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v15, "@"

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v15, v0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v15, "+"

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v2, v13}, Lio/sentry/U2;->setRelease(Ljava/lang/String;)V

    :cond_3
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    if-eqz v0, :cond_4

    const-string v13, "android."

    invoke-virtual {v0, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v13

    if-nez v13, :cond_4

    invoke-virtual {v2, v0}, Lio/sentry/U2;->addInAppInclude(Ljava/lang/String;)V

    :cond_4
    invoke-virtual {v2}, Lio/sentry/U2;->getDistinctId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    :try_start_0
    invoke-static {v7}, Lio/sentry/android/core/e0;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lio/sentry/U2;->setDistinctId(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception v0

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v13, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v14, "Could not generate distinct Id."

    invoke-interface {v7, v13, v14, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    :goto_3
    sget-object v0, Lio/sentry/android/core/I;->e:Lio/sentry/android/core/I;

    iget-object v7, v0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    if-eqz v7, :cond_6

    goto :goto_4

    :cond_6
    iget-object v7, v0, Lio/sentry/android/core/I;->a:Lio/sentry/util/a;

    invoke-virtual {v7}, Lio/sentry/util/a;->c()V

    :try_start_1
    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v13

    invoke-virtual {v0, v13}, Lio/sentry/android/core/I;->g(Lio/sentry/ILogger;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-virtual {v7}, Lio/sentry/util/a;->close()V

    :goto_4
    invoke-virtual {v2}, Lio/sentry/U2;->activate()V

    move-object v7, v3

    move-object v3, v2

    move-object v2, v7

    move v7, v12

    invoke-static/range {v2 .. v10}, Lio/sentry/android/core/s;->b(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/T;Lio/sentry/util/h;LOk;ZZZZ)V

    move-object v12, v3

    move-object v3, v2

    move-object v2, v12

    move v12, v7

    move v7, v9

    :try_start_2
    invoke-interface {v11, v2}, Lio/sentry/R1;->a(Lio/sentry/android/core/SentryAndroidOptions;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception v0

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v9

    sget-object v10, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v11, "Error in the \'OptionsConfiguration.configure\' callback."

    invoke-interface {v9, v10, v11, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_5
    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    invoke-virtual {v2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnablePerformanceV2()Z

    move-result v9

    const-wide/16 v10, 0x0

    if-eqz v9, :cond_7

    iget-object v9, v0, Lio/sentry/android/core/performance/g;->d:Lio/sentry/android/core/performance/h;

    iget-wide v13, v9, Lio/sentry/android/core/performance/h;->c:J

    cmp-long v13, v13, v10

    if-nez v13, :cond_7

    invoke-static {}, Landroid/os/Process;->getStartUptimeMillis()J

    move-result-wide v13

    invoke-virtual {v9, v13, v14}, Lio/sentry/android/core/performance/h;->f(J)V

    :cond_7
    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v9

    instance-of v9, v9, Landroid/app/Application;

    if-eqz v9, :cond_8

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v9

    check-cast v9, Landroid/app/Application;

    invoke-virtual {v0, v9}, Lio/sentry/android/core/performance/g;->h(Landroid/app/Application;)V

    :cond_8
    iget-object v0, v0, Lio/sentry/android/core/performance/g;->e:Lio/sentry/android/core/performance/h;

    iget-wide v13, v0, Lio/sentry/android/core/performance/h;->c:J

    cmp-long v9, v13, v10

    if-nez v9, :cond_9

    sget-wide v9, Lio/sentry/android/core/z0;->a:J

    invoke-virtual {v0, v9, v10}, Lio/sentry/android/core/performance/h;->f(J)V

    :cond_9
    invoke-static/range {v2 .. v7}, Lio/sentry/android/core/s;->a(Lio/sentry/android/core/SentryAndroidOptions;Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/util/h;LOk;Z)V

    invoke-static {v2, v12, v8}, Lio/sentry/android/core/z0;->a(Lio/sentry/android/core/SentryAndroidOptions;ZZ)V

    return-void

    :catchall_1
    move-exception v0

    move-object v2, v0

    :try_start_3
    invoke-virtual {v7}, Lio/sentry/util/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_6

    :catchall_2
    move-exception v0

    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_6
    throw v2
.end method
