.class public abstract Lio/sentry/android/core/s;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lio/sentry/android/core/SentryAndroidOptions;Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/util/h;LOk;Z)V
    .locals 9

    invoke-virtual {p0}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lio/sentry/U2;->getEnvelopeDiskCache()Lio/sentry/cache/d;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/transport/i;

    if-eqz v0, :cond_0

    new-instance v0, Lio/sentry/android/core/cache/b;

    invoke-direct {v0, p0}, Lio/sentry/android/core/cache/b;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setEnvelopeDiskCache(Lio/sentry/cache/d;)V

    :cond_0
    invoke-virtual {p0}, Lio/sentry/U2;->getConnectionStatusProvider()Lio/sentry/U;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/U0;

    if-eqz v0, :cond_1

    new-instance v0, Lio/sentry/android/core/internal/util/b;

    invoke-direct {v0, p1, p2, p0}, Lio/sentry/android/core/internal/util/b;-><init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setConnectionStatusProvider(Lio/sentry/U;)V

    :cond_1
    invoke-virtual {p0}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_2

    new-instance v0, Lio/sentry/cache/g;

    invoke-direct {v0, p0}, Lio/sentry/cache/g;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->addScopeObserver(Lio/sentry/g0;)V

    new-instance v0, Lio/sentry/cache/e;

    invoke-direct {v0, p0}, Lio/sentry/cache/e;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->addOptionsObserver(Lio/sentry/a0;)V

    invoke-static {p1, p2}, Lio/sentry/android/core/S;->o(Landroid/content/Context;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo;

    move-result-object v0

    if-eqz v0, :cond_2

    iget-wide v3, v0, Landroid/content/pm/PackageInfo;->lastUpdateTime:J

    cmp-long v0, v3, v1

    if-lez v0, :cond_2

    new-instance v0, Lio/sentry/android/core/v0;

    invoke-direct {v0, p0, v3, v4}, Lio/sentry/android/core/v0;-><init>(Lio/sentry/android/core/SentryAndroidOptions;J)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->addOptionsObserver(Lio/sentry/a0;)V

    :cond_2
    new-instance v0, Lio/sentry/q;

    invoke-direct {v0, p0}, Lio/sentry/q;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->addEventProcessor(Lio/sentry/F;)V

    new-instance v0, Lio/sentry/android/core/V;

    invoke-direct {v0, p1, p2, p0}, Lio/sentry/android/core/V;-><init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->addEventProcessor(Lio/sentry/F;)V

    new-instance v0, Lio/sentry/android/core/u0;

    invoke-direct {v0, p0, p4}, Lio/sentry/android/core/u0;-><init>(Lio/sentry/android/core/SentryAndroidOptions;LOk;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->addEventProcessor(Lio/sentry/F;)V

    new-instance p4, Lio/sentry/android/core/ScreenshotEventProcessor;

    invoke-direct {p4, p0, p2, p5}, Lio/sentry/android/core/ScreenshotEventProcessor;-><init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/T;Z)V

    invoke-virtual {p0, p4}, Lio/sentry/U2;->addEventProcessor(Lio/sentry/F;)V

    new-instance p4, Lio/sentry/android/core/ViewHierarchyEventProcessor;

    invoke-direct {p4, p0}, Lio/sentry/android/core/ViewHierarchyEventProcessor;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, p4}, Lio/sentry/U2;->addEventProcessor(Lio/sentry/F;)V

    new-instance p4, Lio/sentry/android/core/L;

    invoke-direct {p4, p1, p2, p0}, Lio/sentry/android/core/L;-><init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, p4}, Lio/sentry/U2;->addEventProcessor(Lio/sentry/F;)V

    invoke-virtual {p0}, Lio/sentry/U2;->getTransportGate()Lio/sentry/transport/h;

    move-result-object p4

    instance-of p4, p4, Lio/sentry/transport/k;

    if-eqz p4, :cond_3

    new-instance p4, Lio/sentry/android/core/A;

    invoke-direct {p4, p0}, Lio/sentry/android/core/A;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, p4}, Lio/sentry/U2;->setTransportGate(Lio/sentry/transport/h;)V

    :cond_3
    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object p4

    iget-object v0, p4, Lio/sentry/android/core/performance/g;->x:Lio/sentry/internal/debugmeta/c;

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setAppStartExtender(Lio/sentry/Q;)V

    invoke-virtual {p0}, Lio/sentry/U2;->getModulesLoader()Lio/sentry/internal/modules/a;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/internal/modules/e;

    if-eqz v0, :cond_4

    new-instance v0, Lio/sentry/internal/modules/f;

    invoke-direct {v0, p1, p0}, Lio/sentry/internal/modules/f;-><init>(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setModulesLoader(Lio/sentry/internal/modules/a;)V

    :cond_4
    invoke-virtual {p0}, Lio/sentry/U2;->getDebugMetaLoader()Lio/sentry/internal/debugmeta/a;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/internal/debugmeta/b;

    if-eqz v0, :cond_5

    new-instance v0, Lio/sentry/internal/debugmeta/c;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    invoke-direct {v0, p1, v3}, Lio/sentry/internal/debugmeta/c;-><init>(Landroid/content/Context;Lio/sentry/ILogger;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setDebugMetaLoader(Lio/sentry/internal/debugmeta/a;)V

    :cond_5
    invoke-virtual {p0}, Lio/sentry/U2;->getVersionDetector()Lio/sentry/u0;

    move-result-object v0

    instance-of v0, v0, Lio/sentry/n1;

    if-eqz v0, :cond_6

    new-instance v0, Lio/sentry/w;

    const/4 v3, 0x0

    invoke-direct {v0, p0, v3}, Lio/sentry/w;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setVersionDetector(Lio/sentry/u0;)V

    :cond_6
    new-instance v0, Lio/sentry/util/f;

    new-instance v3, Lio/sentry/android/core/q;

    invoke-direct {v3, p3, p0}, Lio/sentry/android/core/q;-><init>(Lio/sentry/util/h;Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-direct {v0, v3}, Lio/sentry/util/f;-><init>(Lio/sentry/util/e;)V

    const-string p3, "androidx.compose.ui.node.Owner"

    invoke-static {p0, p3}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result p3

    invoke-virtual {p0}, Lio/sentry/U2;->getGestureTargetLocators()Ljava/util/List;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_8

    new-instance v3, Ljava/util/ArrayList;

    const/4 v4, 0x2

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v4, Lio/sentry/android/core/internal/gestures/a;

    invoke-direct {v4, v0}, Lio/sentry/android/core/internal/gestures/a;-><init>(Lio/sentry/util/f;)V

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz p3, :cond_7

    const-string v0, "io.sentry.compose.gestures.ComposeGestureTargetLocator"

    invoke-static {p0, v0}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, Lio/sentry/compose/gestures/ComposeGestureTargetLocator;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    invoke-direct {v0, v4}, Lio/sentry/compose/gestures/ComposeGestureTargetLocator;-><init>(Lio/sentry/ILogger;)V

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7
    invoke-virtual {p0, v3}, Lio/sentry/U2;->setGestureTargetLocators(Ljava/util/List;)V

    :cond_8
    invoke-virtual {p0}, Lio/sentry/U2;->getViewHierarchyExporters()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_9

    if-eqz p3, :cond_9

    const-string p3, "io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter"

    invoke-static {p0, p3}, Lio/sentry/util/h;->a(Lio/sentry/U2;Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_9

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3, v3}, Ljava/util/ArrayList;-><init>(I)V

    new-instance v0, Lio/sentry/compose/viewhierarchy/ComposeViewHierarchyExporter;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    invoke-direct {v0, v4}, Lio/sentry/compose/viewhierarchy/ComposeViewHierarchyExporter;-><init>(Lio/sentry/ILogger;)V

    invoke-virtual {p3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {p0, p3}, Lio/sentry/U2;->setViewHierarchyExporters(Ljava/util/List;)V

    :cond_9
    invoke-virtual {p0}, Lio/sentry/U2;->getThreadChecker()Lio/sentry/util/thread/a;

    move-result-object p3

    instance-of p3, p3, Lio/sentry/util/thread/b;

    if-eqz p3, :cond_a

    sget-object p3, Lio/sentry/android/core/internal/util/e;->a:Lio/sentry/android/core/internal/util/e;

    invoke-virtual {p0, p3}, Lio/sentry/U2;->setThreadChecker(Lio/sentry/util/thread/a;)V

    :cond_a
    invoke-virtual {p0}, Lio/sentry/U2;->getSocketTagger()Lio/sentry/o0;

    move-result-object p3

    instance-of p3, p3, Lio/sentry/i1;

    if-eqz p3, :cond_b

    sget-object p3, Lio/sentry/android/core/x;->a:Lio/sentry/android/core/x;

    invoke-virtual {p0, p3}, Lio/sentry/U2;->setSocketTagger(Lio/sentry/o0;)V

    :cond_b
    invoke-virtual {p0}, Lio/sentry/U2;->getPerformanceCollectors()Ljava/util/List;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result p3

    const-string v0, "options.getFrameMetricsCollector is required"

    const/4 v4, 0x0

    if-eqz p3, :cond_c

    new-instance p3, Lio/sentry/android/core/o;

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p0, p3}, Lio/sentry/U2;->addPerformanceCollector(Lio/sentry/b0;)V

    new-instance p3, Lio/sentry/android/core/j;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v5

    invoke-direct {p3}, Ljava/lang/Object;-><init>()V

    iput-wide v1, p3, Lio/sentry/android/core/j;->a:J

    iput-wide v1, p3, Lio/sentry/android/core/j;->b:J

    const-wide/16 v1, 0x1

    iput-wide v1, p3, Lio/sentry/android/core/j;->c:J

    iput-boolean v4, p3, Lio/sentry/android/core/j;->d:Z

    const-string v1, "Logger is required."

    invoke-static {v5, v1}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p3}, Lio/sentry/U2;->addPerformanceCollector(Lio/sentry/b0;)V

    invoke-virtual {p0}, Lio/sentry/android/core/SentryAndroidOptions;->isEnablePerformanceV2()Z

    move-result p3

    if-eqz p3, :cond_c

    new-instance p3, Lio/sentry/android/core/O0;

    invoke-virtual {p0}, Lio/sentry/android/core/SentryAndroidOptions;->getFrameMetricsCollector()Lio/sentry/android/core/internal/util/p;

    move-result-object v1

    invoke-static {v1, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p3, p0, v1}, Lio/sentry/android/core/O0;-><init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/internal/util/p;)V

    invoke-virtual {p0, p3}, Lio/sentry/U2;->addPerformanceCollector(Lio/sentry/b0;)V

    :cond_c
    invoke-virtual {p0}, Lio/sentry/U2;->getCompositePerformanceCollector()Lio/sentry/o;

    move-result-object p3

    instance-of p3, p3, Lio/sentry/T0;

    if-eqz p3, :cond_d

    new-instance p3, Lio/sentry/t;

    invoke-direct {p3, p0}, Lio/sentry/t;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-virtual {p0, p3}, Lio/sentry/U2;->setCompositePerformanceCollector(Lio/sentry/o;)V

    :cond_d
    if-eqz p5, :cond_e

    invoke-virtual {p0}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object p3

    invoke-interface {p3}, Lio/sentry/A1;->I()Lio/sentry/z1;

    move-result-object p3

    instance-of p3, p3, Lio/sentry/a1;

    if-eqz p3, :cond_e

    invoke-virtual {p0}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object p3

    new-instance p5, Lio/sentry/android/replay/c;

    invoke-direct {p5}, Lio/sentry/android/replay/c;-><init>()V

    new-instance v1, Lio/sentry/W1;

    invoke-virtual {p0}, Lio/sentry/U2;->getBeforeBreadcrumb()Lio/sentry/F2;

    move-result-object v2

    invoke-direct {v1, p5, v2}, Lio/sentry/W1;-><init>(Lio/sentry/android/replay/c;Lio/sentry/F2;)V

    invoke-virtual {p0, v1}, Lio/sentry/U2;->setBeforeBreadcrumb(Lio/sentry/F2;)V

    invoke-interface {p3, p5}, Lio/sentry/A1;->h(Lio/sentry/android/replay/c;)V

    :cond_e
    sget-object p3, Lio/sentry/android/core/performance/g;->A:Lio/sentry/util/a;

    invoke-virtual {p3}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object p5, p4, Lio/sentry/android/core/performance/g;->i:Lio/sentry/android/core/y;

    iget-object v1, p4, Lio/sentry/android/core/performance/g;->j:Lio/sentry/android/core/i;

    const/4 v2, 0x0

    iput-object v2, p4, Lio/sentry/android/core/performance/g;->i:Lio/sentry/android/core/y;

    iput-object v2, p4, Lio/sentry/android/core/performance/g;->j:Lio/sentry/android/core/i;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p3}, Lio/sentry/util/a;->close()V

    invoke-virtual {p0}, Lio/sentry/U2;->getCompositePerformanceCollector()Lio/sentry/o;

    move-result-object p3

    sget-object p4, Lio/sentry/S0;->e:Lio/sentry/S0;

    invoke-virtual {p0}, Lio/sentry/U2;->isProfilingEnabled()Z

    move-result v2

    if-nez v2, :cond_f

    invoke-virtual {p0}, Lio/sentry/U2;->getProfilesSampleRate()Ljava/lang/Double;

    move-result-object v2

    if-eqz v2, :cond_10

    :cond_f
    move-object v2, p2

    goto/16 :goto_0

    :cond_10
    invoke-virtual {p0, p4}, Lio/sentry/U2;->setTransactionProfiler(Lio/sentry/s0;)V

    if-eqz p5, :cond_11

    invoke-virtual {p5}, Lio/sentry/android/core/y;->close()V

    :cond_11
    if-eqz v1, :cond_12

    invoke-virtual {p0, v1}, Lio/sentry/U2;->setContinuousProfiler(Lio/sentry/V;)V

    iget-object p0, v1, Lio/sentry/android/core/i;->o:Lio/sentry/protocol/w;

    iget-boolean p1, v1, Lio/sentry/android/core/i;->i:Z

    if-eqz p1, :cond_17

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {p0, p1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_17

    invoke-virtual {p0}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object p0

    invoke-interface {p3, p0}, Lio/sentry/o;->f(Ljava/lang/String;)V

    return-void

    :cond_12
    invoke-virtual {p0}, Lio/sentry/android/core/SentryAndroidOptions;->getFrameMetricsCollector()Lio/sentry/android/core/internal/util/p;

    move-result-object v2

    invoke-static {v2, v0}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x23

    if-lt p3, p4, :cond_14

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    if-eqz p2, :cond_13

    move-object p1, p2

    :cond_13
    new-instance p2, Lio/sentry/android/core/q0;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p3

    new-instance p4, Lio/sentry/android/core/q;

    const/4 p5, 0x0

    invoke-direct {p4, p0, p5}, Lio/sentry/android/core/q;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    new-instance p5, Lio/sentry/android/core/r;

    invoke-direct {p5, p1, p0}, Lio/sentry/android/core/r;-><init>(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)V

    invoke-direct {p2, p3, v2, p4, p5}, Lio/sentry/android/core/q0;-><init>(Lio/sentry/ILogger;Lio/sentry/android/core/internal/util/p;Lio/sentry/android/core/q;Lio/sentry/android/core/r;)V

    invoke-virtual {p0, p2}, Lio/sentry/U2;->setContinuousProfiler(Lio/sentry/V;)V

    const-string p0, "PerfettoContinuousProfiling"

    invoke-static {p0}, Lio/sentry/util/b;->a(Ljava/lang/String;)V

    return-void

    :cond_14
    invoke-virtual {p0}, Lio/sentry/U2;->isEnableLegacyProfiling()Z

    move-result p1

    if-eqz p1, :cond_15

    new-instance v0, Lio/sentry/android/core/i;

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    invoke-virtual {p0}, Lio/sentry/U2;->getProfilingTracesDirPath()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p0}, Lio/sentry/U2;->getProfilingTracesHz()I

    move-result v5

    new-instance v6, Lio/sentry/android/core/q;

    const/4 p1, 0x1

    invoke-direct {v6, p0, p1}, Lio/sentry/android/core/q;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    move-object v1, p2

    invoke-direct/range {v0 .. v6}, Lio/sentry/android/core/i;-><init>(Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/p;Lio/sentry/ILogger;Ljava/lang/String;ILio/sentry/util/e;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setContinuousProfiler(Lio/sentry/V;)V

    return-void

    :cond_15
    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p2, "enableLegacyProfiling is disabled and device is below API 35. No profiling data will be collected."

    new-array p3, v4, [Ljava/lang/Object;

    invoke-interface {p0, p1, p2, p3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :goto_0
    sget-object p2, Lio/sentry/V0;->a:Lio/sentry/V0;

    invoke-virtual {p0, p2}, Lio/sentry/U2;->setContinuousProfiler(Lio/sentry/V;)V

    invoke-virtual {p0}, Lio/sentry/U2;->isEnableLegacyProfiling()Z

    move-result p2

    if-nez p2, :cond_18

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p3, "Transaction-based profiling (profilesSampleRate/profilesSampler) is disabled because enableLegacyProfiling is false. Transaction-based profiling always uses the legacy profiler and is not supported by Perfetto. No profiling data will be collected. Use profileSessionSampleRate for continuous profiling instead."

    new-array v0, v4, [Ljava/lang/Object;

    invoke-interface {p1, p2, p3, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0, p4}, Lio/sentry/U2;->setTransactionProfiler(Lio/sentry/s0;)V

    if-eqz p5, :cond_16

    invoke-virtual {p5}, Lio/sentry/android/core/y;->close()V

    :cond_16
    if-eqz v1, :cond_17

    invoke-virtual {v1, v3}, Lio/sentry/android/core/i;->b(Z)V

    :cond_17
    return-void

    :cond_18
    if-eqz v1, :cond_19

    invoke-virtual {v1, v3}, Lio/sentry/android/core/i;->b(Z)V

    :cond_19
    if-eqz p5, :cond_1a

    invoke-virtual {p0, p5}, Lio/sentry/U2;->setTransactionProfiler(Lio/sentry/s0;)V

    return-void

    :cond_1a
    move-object p2, v0

    new-instance v0, Lio/sentry/android/core/y;

    invoke-virtual {p0}, Lio/sentry/android/core/SentryAndroidOptions;->getFrameMetricsCollector()Lio/sentry/android/core/internal/util/p;

    move-result-object v3

    invoke-static {v3, p2}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    invoke-virtual {p0}, Lio/sentry/U2;->getProfilingTracesDirPath()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0}, Lio/sentry/U2;->isProfilingEnabled()Z

    move-result v6

    invoke-virtual {p0}, Lio/sentry/U2;->getProfilingTracesHz()I

    move-result v7

    new-instance v8, Lio/sentry/android/core/q;

    const/4 p2, 0x4

    invoke-direct {v8, p0, p2}, Lio/sentry/android/core/q;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    move-object v1, p1

    invoke-direct/range {v0 .. v8}, Lio/sentry/android/core/y;-><init>(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/internal/util/p;Lio/sentry/ILogger;Ljava/lang/String;ZILio/sentry/util/e;)V

    invoke-virtual {p0, v0}, Lio/sentry/U2;->setTransactionProfiler(Lio/sentry/s0;)V

    return-void

    :catchall_0
    move-exception v0

    move-object p0, v0

    :try_start_1
    invoke-virtual {p3}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object p1, v0

    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw p0
.end method

.method public static b(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/core/T;Lio/sentry/util/h;LOk;ZZZZ)V
    .locals 7

    new-instance p3, Lio/sentry/util/f;

    new-instance v0, Lio/sentry/android/core/q;

    const/4 v1, 0x2

    invoke-direct {v0, p1, v1}, Lio/sentry/android/core/q;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    invoke-direct {p3, v0}, Lio/sentry/util/f;-><init>(Lio/sentry/util/e;)V

    new-instance v0, Lio/sentry/android/core/SendCachedEnvelopeIntegration;

    new-instance v1, Lio/sentry/P1;

    new-instance v2, Lio/sentry/android/core/q;

    const/4 v3, 0x3

    invoke-direct {v2, p1, v3}, Lio/sentry/android/core/q;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, Lio/sentry/P1;-><init>(Lio/sentry/android/core/q;I)V

    invoke-direct {v0, v1, p3}, Lio/sentry/android/core/SendCachedEnvelopeIntegration;-><init>(Lio/sentry/P1;Lio/sentry/util/f;)V

    invoke-virtual {p1, v0}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    const-string v1, "io.sentry.android.ndk.SentryNdk"

    const/4 v2, 0x1

    invoke-static {v0, v1, v2}, Lio/sentry/util/h;->c(Lio/sentry/ILogger;Ljava/lang/String;Z)Ljava/lang/Class;

    move-result-object v0

    new-instance v1, Lio/sentry/android/core/NdkIntegration;

    invoke-direct {v1, v0}, Lio/sentry/android/core/NdkIntegration;-><init>(Ljava/lang/Class;)V

    invoke-virtual {p1, v1}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1f

    if-lt v0, v1, :cond_0

    new-instance v1, Lio/sentry/android/core/TombstoneIntegration;

    invoke-direct {v1, p0}, Lio/sentry/android/core/TombstoneIntegration;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v1}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    :cond_0
    new-instance v1, Lio/sentry/android/core/EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration;

    const/4 v3, 0x0

    invoke-direct {v1, v3}, Lio/sentry/android/core/EnvelopeFileObserverIntegration$OutboxEnvelopeFileObserverIntegration;-><init>(I)V

    invoke-virtual {p1, v1}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    new-instance v1, Lio/sentry/android/core/SendCachedEnvelopeIntegration;

    new-instance v4, Lio/sentry/P1;

    new-instance v5, Lio/sentry/android/core/q;

    const/4 v6, 0x3

    invoke-direct {v5, p1, v6}, Lio/sentry/android/core/q;-><init>(Lio/sentry/android/core/SentryAndroidOptions;I)V

    const/4 v6, 0x1

    invoke-direct {v4, v5, v6}, Lio/sentry/P1;-><init>(Lio/sentry/android/core/q;I)V

    invoke-direct {v1, v4, p3}, Lio/sentry/android/core/SendCachedEnvelopeIntegration;-><init>(Lio/sentry/P1;Lio/sentry/util/f;)V

    invoke-virtual {p1, v1}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    new-instance p3, Lio/sentry/android/core/AppLifecycleIntegration;

    invoke-direct {p3}, Lio/sentry/android/core/AppLifecycleIntegration;-><init>()V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    const/16 p3, 0x1e

    if-lt v0, p3, :cond_1

    new-instance p3, Lio/sentry/android/core/AnrV2Integration;

    invoke-direct {p3, p0}, Lio/sentry/android/core/AnrV2Integration;-><init>(Landroid/content/Context;)V

    goto :goto_0

    :cond_1
    new-instance p3, Lio/sentry/android/core/AnrIntegration;

    invoke-direct {p3, p0}, Lio/sentry/android/core/AnrIntegration;-><init>(Landroid/content/Context;)V

    :goto_0
    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    new-instance p3, Lio/sentry/android/core/anr/AnrProfilingIntegration;

    invoke-direct {p3}, Lio/sentry/android/core/anr/AnrProfilingIntegration;-><init>()V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    instance-of p3, p0, Landroid/app/Application;

    if-eqz p3, :cond_2

    new-instance p3, Lio/sentry/android/core/ActivityLifecycleIntegration;

    move-object v0, p0

    check-cast v0, Landroid/app/Application;

    invoke-direct {p3, v0, p2, p4}, Lio/sentry/android/core/ActivityLifecycleIntegration;-><init>(Landroid/app/Application;Lio/sentry/android/core/T;LOk;)V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    new-instance p3, Lio/sentry/android/core/ActivityBreadcrumbsIntegration;

    invoke-direct {p3, v0}, Lio/sentry/android/core/ActivityBreadcrumbsIntegration;-><init>(Landroid/app/Application;)V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    new-instance p3, Lio/sentry/android/core/UserInteractionIntegration;

    invoke-direct {p3, v0}, Lio/sentry/android/core/UserInteractionIntegration;-><init>(Landroid/app/Application;)V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    new-instance p3, Lio/sentry/android/core/FeedbackShakeIntegration;

    invoke-direct {p3, v0}, Lio/sentry/android/core/FeedbackShakeIntegration;-><init>(Landroid/app/Application;)V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    if-eqz p5, :cond_3

    new-instance p3, Lio/sentry/android/fragment/FragmentLifecycleIntegration;

    invoke-direct {p3, v0, v2, v2}, Lio/sentry/android/fragment/FragmentLifecycleIntegration;-><init>(Landroid/app/Application;ZZ)V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p3

    sget-object p4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string p5, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed."

    new-array v0, v3, [Ljava/lang/Object;

    invoke-interface {p3, p4, p5, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_3
    :goto_1
    if-eqz p6, :cond_4

    new-instance p3, Lio/sentry/android/timber/SentryTimberIntegration;

    invoke-direct {p3}, Lio/sentry/android/timber/SentryTimberIntegration;-><init>()V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    :cond_4
    new-instance p3, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;

    invoke-direct {p3, p0}, Lio/sentry/android/core/AppComponentsBreadcrumbsIntegration;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    new-instance p3, Lio/sentry/android/core/SystemEventsBreadcrumbsIntegration;

    invoke-direct {p3, p0}, Lio/sentry/android/core/SystemEventsBreadcrumbsIntegration;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    new-instance p3, Lio/sentry/android/core/NetworkBreadcrumbsIntegration;

    invoke-direct {p3, p0, p2}, Lio/sentry/android/core/NetworkBreadcrumbsIntegration;-><init>(Landroid/content/Context;Lio/sentry/android/core/T;)V

    invoke-virtual {p1, p3}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    if-eqz p7, :cond_5

    new-instance p2, Lio/sentry/android/replay/ReplayIntegration;

    invoke-direct {p2, p0}, Lio/sentry/android/replay/ReplayIntegration;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, p2}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    invoke-virtual {p1, p2}, Lio/sentry/U2;->setReplayController(Lio/sentry/A1;)V

    :cond_5
    if-eqz p8, :cond_6

    new-instance p2, Lio/sentry/android/distribution/DistributionIntegration;

    invoke-direct {p2, p0}, Lio/sentry/android/distribution/DistributionIntegration;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, p2}, Lio/sentry/U2;->setDistributionController(Lio/sentry/W;)V

    invoke-virtual {p1, p2}, Lio/sentry/U2;->addIntegration(Lio/sentry/x0;)V

    :cond_6
    invoke-virtual {p1}, Lio/sentry/U2;->getFeedbackOptions()Lio/sentry/o2;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method
