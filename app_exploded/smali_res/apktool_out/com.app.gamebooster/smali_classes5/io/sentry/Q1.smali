.class public final synthetic Lio/sentry/Q1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lio/sentry/android/core/SentryAndroidOptions;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;I)V
    .locals 0

    iput p2, p0, Lio/sentry/Q1;->a:I

    iput-object p1, p0, Lio/sentry/Q1;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget v0, p0, Lio/sentry/Q1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lio/sentry/Q1;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getFlushTimeoutMillis()J

    move-result-wide v0

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v2

    invoke-interface {v2, v0, v1}, Lio/sentry/h0;->a(J)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lio/sentry/Q1;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getOptionsObservers()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/a0;

    invoke-virtual {v0}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lio/sentry/a0;->g(Ljava/lang/String;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getProguardUuid()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lio/sentry/a0;->e(Ljava/lang/String;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v3

    invoke-interface {v2, v3}, Lio/sentry/a0;->f(Lio/sentry/protocol/u;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getDist()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lio/sentry/a0;->b(Ljava/lang/String;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v2, v3}, Lio/sentry/a0;->d(Ljava/lang/String;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getTags()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v2, v3}, Lio/sentry/a0;->a(Ljava/util/Map;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v3

    iget-object v3, v3, Lio/sentry/Y2;->g:Ljava/lang/Double;

    invoke-interface {v2, v3}, Lio/sentry/a0;->c(Ljava/lang/Double;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lio/sentry/U2;->findPersistingScopeObserver()Lio/sentry/cache/g;

    move-result-object v0

    if-eqz v0, :cond_1

    :try_start_0
    iget-object v1, v0, Lio/sentry/cache/g;->b:Lio/sentry/util/f;

    invoke-virtual {v1}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/cache/tape/f;

    invoke-virtual {v1}, Lio/sentry/cache/tape/f;->clear()V

    invoke-virtual {v1}, Lio/sentry/cache/tape/f;->k0()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v1

    iget-object v2, v0, Lio/sentry/cache/g;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to clear breadcrumbs from file queue"

    invoke-interface {v2, v3, v4, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    const-string v1, "user.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    const-string v1, "level.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    const-string v1, "request.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    const-string v1, "fingerprint.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    const-string v1, "contexts.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    const-string v1, "extras.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    const-string v1, "tags.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    const-string v1, "trace.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    const-string v1, "transaction.json"

    invoke-virtual {v0, v1}, Lio/sentry/cache/g;->n(Ljava/lang/String;)V

    :cond_1
    return-void

    :pswitch_1
    iget-object v0, p0, Lio/sentry/Q1;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getCacheDirPathWithoutDsn()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_6

    new-instance v2, Ljava/io/File;

    invoke-direct {v2, v1}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    new-instance v3, Ljava/io/File;

    const-string v4, "app_start_profiling_config"

    invoke-direct {v3, v2, v4}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    :try_start_1
    invoke-static {v3}, Lio/sentry/util/b;->g(Ljava/io/File;)Z

    invoke-virtual {v0}, Lio/sentry/U2;->isEnableAppStartProfiling()Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {v0}, Lio/sentry/U2;->isStartProfilerOnAppStart()Z

    move-result v4

    if-nez v4, :cond_2

    goto/16 :goto_7

    :catchall_0
    move-exception v1

    goto/16 :goto_6

    :cond_2
    invoke-virtual {v0}, Lio/sentry/U2;->isStartProfilerOnAppStart()Z

    move-result v4

    if-nez v4, :cond_3

    invoke-virtual {v0}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v4

    if-nez v4, :cond_3

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v3, "Tracing is disabled and app start profiling will not start."

    const/4 v4, 0x0

    new-array v4, v4, [Ljava/lang/Object;

    invoke-interface {v1, v2, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_3
    invoke-static {v2}, Lio/sentry/util/b;->e(Ljava/io/File;)Z

    move-result v2

    if-nez v2, :cond_4

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to create cache dir %s"

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v2, v3, v4, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_4
    invoke-virtual {v3}, Ljava/io/File;->createNewFile()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-virtual {v0}, Lio/sentry/U2;->isEnableAppStartProfiling()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_5

    new-instance v1, Lio/sentry/p3;

    const-string v4, "app.launch"

    const-string v5, "profile"

    sget-object v6, Lio/sentry/protocol/H;->CUSTOM:Lio/sentry/protocol/H;

    invoke-direct {v1, v4, v6, v5, v2}, Lio/sentry/p3;-><init>(Ljava/lang/String;Lio/sentry/protocol/H;Ljava/lang/String;LO02;)V

    new-instance v2, Lio/sentry/internal/debugmeta/c;

    invoke-static {}, Lio/sentry/util/o;->a()Lio/sentry/util/l;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/util/l;->c()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-direct {v2, v1, v4}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/p3;Ljava/lang/Double;)V

    invoke-virtual {v0}, Lio/sentry/U2;->getInternalTracesSampler()Lio/sentry/o3;

    move-result-object v1

    invoke-virtual {v1, v2}, Lio/sentry/o3;->a(Lio/sentry/internal/debugmeta/c;)LO02;

    move-result-object v1

    goto :goto_2

    :cond_5
    new-instance v1, LO02;

    sget-object v4, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-direct {v1, v4, v2}, LO02;-><init>(Ljava/lang/Boolean;Ljava/lang/Double;)V

    :goto_2
    new-instance v2, Lio/sentry/T1;

    invoke-direct {v2, v0, v1}, Lio/sentry/T1;-><init>(Lio/sentry/android/core/SentryAndroidOptions;LO02;)V

    new-instance v1, Ljava/io/FileOutputStream;

    invoke-direct {v1, v3}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    new-instance v3, Ljava/io/BufferedWriter;

    new-instance v4, Ljava/io/OutputStreamWriter;

    sget-object v5, Lio/sentry/S1;->e:Ljava/nio/charset/Charset;

    invoke-direct {v4, v1, v5}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v3, v4}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-virtual {v0}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v4

    invoke-interface {v4, v2, v3}, Lio/sentry/n0;->c(Ljava/lang/Object;Ljava/io/Writer;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :try_start_4
    invoke-virtual {v3}, Ljava/io/Writer;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_7

    :catchall_1
    move-exception v2

    goto :goto_4

    :catchall_2
    move-exception v2

    :try_start_6
    invoke-virtual {v3}, Ljava/io/Writer;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_3

    :catchall_3
    move-exception v3

    :try_start_7
    invoke-virtual {v2, v3}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_4
    :try_start_8
    invoke-virtual {v1}, Ljava/io/OutputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    goto :goto_5

    :catchall_4
    move-exception v1

    :try_start_9
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_5
    throw v2
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    :goto_6
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "Unable to create app start profiling config file. "

    invoke-interface {v0, v2, v3, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_6
    :goto_7
    return-void

    :pswitch_2
    iget-object v0, p0, Lio/sentry/Q1;->b:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->loadLazyFields()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
