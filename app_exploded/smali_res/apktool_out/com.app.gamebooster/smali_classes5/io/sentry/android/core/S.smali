.class public abstract Lio/sentry/android/core/S;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lvy2;

.field public static final b:Lvy2;

.field public static final c:Lvy2;

.field public static final d:Lvy2;

.field public static final e:Lvy2;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Lvy2;

    new-instance v1, Lio/sentry/B0;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v0, v1}, Lvy2;-><init>(Lio/sentry/B0;)V

    sput-object v0, Lio/sentry/android/core/S;->a:Lvy2;

    new-instance v0, Lvy2;

    new-instance v1, Lio/sentry/B0;

    const/16 v2, 0x9

    invoke-direct {v1, v2}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v0, v1}, Lvy2;-><init>(Lio/sentry/B0;)V

    sput-object v0, Lio/sentry/android/core/S;->b:Lvy2;

    new-instance v0, Lvy2;

    new-instance v1, Lio/sentry/B0;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v0, v1}, Lvy2;-><init>(Lio/sentry/B0;)V

    sput-object v0, Lio/sentry/android/core/S;->c:Lvy2;

    new-instance v0, Lvy2;

    new-instance v1, Lio/sentry/B0;

    const/16 v2, 0xb

    invoke-direct {v1, v2}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v0, v1}, Lvy2;-><init>(Lio/sentry/B0;)V

    sput-object v0, Lio/sentry/android/core/S;->d:Lvy2;

    new-instance v0, Lvy2;

    new-instance v1, Lio/sentry/B0;

    const/16 v2, 0xc

    invoke-direct {v1, v2}, Lio/sentry/B0;-><init>(I)V

    invoke-direct {v0, v1}, Lvy2;-><init>(Lio/sentry/B0;)V

    sput-object v0, Lio/sentry/android/core/S;->e:Lvy2;

    return-void
.end method

.method public static A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    .locals 1

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    invoke-static {p0, v0, p1, p2}, Lio/sentry/android/core/S;->a(Ljava/lang/String;Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lio/sentry/x2;->WARN:Lio/sentry/x2;

    invoke-static {v0, p1, p2}, Lio/sentry/android/core/S;->b(Lio/sentry/x2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p0, p1, p2}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-result p0

    return p0
.end method

.method public static B(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-static {p0, v0, p1, p2}, Lio/sentry/android/core/S;->a(Ljava/lang/String;Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lio/sentry/x2;->FATAL:Lio/sentry/x2;

    invoke-static {v0, p1, p2}, Lio/sentry/android/core/S;->b(Lio/sentry/x2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p0, p1, p2}, Landroid/util/Log;->wtf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-void
.end method

.method public static a(Ljava/lang/String;Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    new-instance v0, Lio/sentry/g;

    invoke-direct {v0}, Lio/sentry/g;-><init>()V

    const-string v1, "Logcat"

    iput-object v1, v0, Lio/sentry/g;->g:Ljava/lang/String;

    iput-object p2, v0, Lio/sentry/g;->d:Ljava/lang/String;

    iput-object p1, v0, Lio/sentry/g;->i:Lio/sentry/t2;

    if-eqz p0, :cond_0

    const-string p1, "tag"

    invoke-virtual {v0, p0, p1}, Lio/sentry/g;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_0
    if-eqz p3, :cond_1

    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_1

    const-string p0, "throwable"

    invoke-virtual {p3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, p0}, Lio/sentry/g;->d(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_1
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object p0

    invoke-interface {p0, v0}, Lio/sentry/h0;->e(Lio/sentry/g;)V

    return-void
.end method

.method public static b(Lio/sentry/x2;Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 4

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogs()Lio/sentry/M2;

    move-result-object v0

    iget-boolean v0, v0, Lio/sentry/M2;->a:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    new-instance v1, Lio/sentry/d;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const-string v2, "auto.log.logcat"

    iput-object v2, v1, Lio/sentry/d;->a:Ljava/lang/String;

    const/4 v2, 0x0

    if-eqz p2, :cond_4

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object p2

    invoke-interface {p2}, Lio/sentry/h0;->r()Lio/sentry/logger/a;

    move-result-object p2

    if-eqz p1, :cond_3

    const-string v3, "\n"

    invoke-static {p1, v3, v0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_3
    new-array p1, v2, [Ljava/lang/Object;

    invoke-interface {p2, p0, v1, v0, p1}, Lio/sentry/logger/a;->e(Lio/sentry/x2;Lio/sentry/d;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_4
    :goto_1
    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object p2

    invoke-interface {p2}, Lio/sentry/h0;->r()Lio/sentry/logger/a;

    move-result-object p2

    new-array v0, v2, [Ljava/lang/Object;

    invoke-interface {p2, p0, v1, p1, v0}, Lio/sentry/logger/a;->e(Lio/sentry/x2;Lio/sentry/d;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public static c(Lio/sentry/android/core/performance/h;Ljava/util/ArrayList;)V
    .locals 6

    iget-wide v0, p0, Lio/sentry/android/core/performance/h;->c:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object p0

    invoke-interface {p0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object p0

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "Can not convert not-started TimeSpan to Map for Hybrid SDKs."

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {p0, p1, v0, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    invoke-virtual {p0}, Lio/sentry/android/core/performance/h;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object p0

    invoke-interface {p0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object p0

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object p1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v0, "Can not convert not-stopped TimeSpan to Map for Hybrid SDKs."

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {p0, p1, v0, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "description"

    iget-object v4, p0, Lio/sentry/android/core/performance/h;->a:Ljava/lang/String;

    invoke-virtual {v0, v1, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v4, p0, Lio/sentry/android/core/performance/h;->b:J

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    const-string v4, "start_timestamp_ms"

    invoke-virtual {v0, v4, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v1

    if-eqz v1, :cond_2

    iget-wide v1, p0, Lio/sentry/android/core/performance/h;->b:J

    invoke-virtual {p0}, Lio/sentry/android/core/performance/h;->a()J

    move-result-wide v3

    add-long v2, v3, v1

    :cond_2
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    const-string v1, "end_timestamp_ms"

    invoke-virtual {v0, v1, p0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public static d(Landroid/content/Context;Lio/sentry/android/core/T;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 12

    const-string p1, ""

    const-string v0, "io.sentry.traces.trace-propagation-targets"

    :try_start_0
    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x21

    if-lt v1, v2, :cond_0

    sget-object v1, Lio/sentry/android/core/S;->d:Lvy2;

    invoke-virtual {v1, p0}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/content/pm/ApplicationInfo;

    goto :goto_0

    :cond_0
    sget-object v1, Lio/sentry/android/core/S;->e:Lvy2;

    invoke-virtual {v1, p0}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/content/pm/ApplicationInfo;

    :goto_0
    const/4 v1, 0x0

    if-eqz p0, :cond_1

    iget-object p0, p0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    goto :goto_1

    :cond_1
    move-object p0, v1

    :goto_1
    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    const/4 v3, 0x0

    if-eqz p0, :cond_27

    const-string v4, "io.sentry.debug"

    invoke-virtual {p2}, Lio/sentry/U2;->isDebug()Z

    move-result v5

    invoke-static {p0, v2, v4, v5}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setDebug(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->isDebug()Z

    move-result v4

    if-eqz v4, :cond_2

    const-string v4, "io.sentry.debug.level"

    invoke-virtual {p2}, Lio/sentry/U2;->getDiagnosticLevel()Lio/sentry/t2;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v5, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v5

    invoke-static {p0, v2, v4, v5}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-virtual {v4, v6}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lio/sentry/t2;->valueOf(Ljava/lang/String;)Lio/sentry/t2;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setDiagnosticLevel(Lio/sentry/t2;)V

    goto :goto_2

    :catchall_0
    move-exception p0

    goto/16 :goto_e

    :cond_2
    :goto_2
    const-string v4, "io.sentry.anr.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isAnrEnabled()Z

    move-result v5

    invoke-static {p0, v2, v4, v5}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setAnrEnabled(Z)V

    const-string v4, "io.sentry.tombstone.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isTombstoneEnabled()Z

    move-result v5

    invoke-static {p0, v2, v4, v5}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setTombstoneEnabled(Z)V

    const-string v4, "io.sentry.tombstone.attach-raw"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isAttachRawTombstone()Z

    move-result v5

    invoke-static {p0, v2, v4, v5}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setAttachRawTombstone(Z)V

    const-string v4, "io.sentry.tombstone.report-historical"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isReportHistoricalTombstones()Z

    move-result v5

    invoke-static {p0, v2, v4, v5}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setReportHistoricalTombstones(Z)V

    const-string v4, "io.sentry.auto-session-tracking.enable"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableAutoSessionTracking()Z

    move-result v5

    invoke-static {p0, v2, v4, v5}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setEnableAutoSessionTracking(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getSampleRate()Ljava/lang/Double;

    move-result-object v4

    const-wide/high16 v5, -0x4010000000000000L    # -1.0

    if-nez v4, :cond_3

    const-string v4, "io.sentry.sample-rate"

    invoke-static {p0, v2, v4}, Lio/sentry/android/core/S;->s(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)D

    move-result-wide v7

    cmpl-double v4, v7, v5

    if-eqz v4, :cond_3

    invoke-static {v7, v8}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setSampleRate(Ljava/lang/Double;)V

    :cond_3
    const-string v4, "io.sentry.anr.report-debug"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isAnrReportInDebug()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setAnrReportInDebug(Z)V

    const-string v4, "io.sentry.anr.timeout-interval-millis"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->getAnrTimeoutIntervalMillis()J

    move-result-wide v7

    invoke-static {p0, v2, v4, v7, v8}, Lio/sentry/android/core/S;->u(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;J)J

    move-result-wide v7

    invoke-virtual {p2, v7, v8}, Lio/sentry/android/core/SentryAndroidOptions;->setAnrTimeoutIntervalMillis(J)V

    const-string v4, "io.sentry.anr.attach-thread-dumps"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isAttachAnrThreadDump()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setAttachAnrThreadDump(Z)V

    const-string v4, "io.sentry.anr.report-historical"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isReportHistoricalAnrs()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setReportHistoricalAnrs(Z)V

    const-string v4, "io.sentry.ndk.app-hang.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableNdkAppHangTracking()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableNdkAppHangTracking(Z)V

    const-string v4, "io.sentry.ndk.app-hang.timeout-interval-millis"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->getNdkAppHangTimeoutIntervalMillis()J

    move-result-wide v7

    invoke-static {p0, v2, v4, v7, v8}, Lio/sentry/android/core/S;->u(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;J)J

    move-result-wide v7

    invoke-virtual {p2, v7, v8}, Lio/sentry/android/core/SentryAndroidOptions;->setNdkAppHangTimeoutIntervalMillis(J)V

    const-string v4, "io.sentry.dsn"

    invoke-virtual {p2}, Lio/sentry/U2;->getDsn()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v7, "io.sentry.enabled"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnabled()Z

    move-result v8

    invoke-static {p0, v2, v7, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v7

    if-eqz v7, :cond_5

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_4

    goto :goto_3

    :cond_4
    if-nez v4, :cond_6

    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v8

    sget-object v9, Lio/sentry/t2;->FATAL:Lio/sentry/t2;

    const-string v10, "DSN is required. Use empty string to disable SDK."

    new-array v11, v3, [Ljava/lang/Object;

    invoke-interface {v8, v9, v10, v11}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_4

    :cond_5
    :goto_3
    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v8

    sget-object v9, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v10, "Sentry enabled flag set to false or DSN is empty: disabling sentry-android"

    new-array v11, v3, [Ljava/lang/Object;

    invoke-interface {v8, v9, v10, v11}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_6
    :goto_4
    invoke-virtual {p2, v7}, Lio/sentry/U2;->setEnabled(Z)V

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setDsn(Ljava/lang/String;)V

    const-string v4, "io.sentry.ndk.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableNdk()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableNdk(Z)V

    const-string v4, "io.sentry.ndk.scope-sync.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableScopeSync()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableScopeSync(Z)V

    const-string v4, "io.sentry.ndk.sdk-name"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->getNativeSdkName()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_7

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setNativeSdkName(Ljava/lang/String;)V

    :cond_7
    const-string v4, "io.sentry.release"

    invoke-virtual {p2}, Lio/sentry/U2;->getRelease()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setRelease(Ljava/lang/String;)V

    const-string v4, "io.sentry.dist"

    invoke-virtual {p2}, Lio/sentry/U2;->getDist()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setDist(Ljava/lang/String;)V

    const-string v4, "io.sentry.environment"

    invoke-virtual {p2}, Lio/sentry/U2;->getEnvironment()Ljava/lang/String;

    move-result-object v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setEnvironment(Ljava/lang/String;)V

    const-string v4, "io.sentry.session-tracking.timeout-interval-millis"

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionTrackingIntervalMillis()J

    move-result-wide v7

    invoke-static {p0, v2, v4, v7, v8}, Lio/sentry/android/core/S;->u(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;J)J

    move-result-wide v7

    invoke-virtual {p2, v7, v8}, Lio/sentry/U2;->setSessionTrackingIntervalMillis(J)V

    const-string v4, "io.sentry.max-breadcrumbs"

    invoke-virtual {p2}, Lio/sentry/U2;->getMaxBreadcrumbs()I

    move-result v7

    int-to-long v7, v7

    invoke-static {p0, v2, v4, v7, v8}, Lio/sentry/android/core/S;->u(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;J)J

    move-result-wide v7

    long-to-int v4, v7

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setMaxBreadcrumbs(I)V

    const-string v4, "io.sentry.breadcrumbs.activity-lifecycle"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableActivityLifecycleBreadcrumbs()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableActivityLifecycleBreadcrumbs(Z)V

    const-string v4, "io.sentry.breadcrumbs.app-lifecycle"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableAppLifecycleBreadcrumbs()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableAppLifecycleBreadcrumbs(Z)V

    const-string v4, "io.sentry.breadcrumbs.system-events"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableSystemEventBreadcrumbs()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableSystemEventBreadcrumbs(Z)V

    const-string v4, "io.sentry.breadcrumbs.app-components"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableAppComponentBreadcrumbs()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableAppComponentBreadcrumbs(Z)V

    const-string v4, "io.sentry.breadcrumbs.user-interaction"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableUserInteractionBreadcrumbs()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setEnableUserInteractionBreadcrumbs(Z)V

    const-string v4, "io.sentry.breadcrumbs.network-events"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableNetworkEventBreadcrumbs()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableNetworkEventBreadcrumbs(Z)V

    const-string v4, "io.sentry.uncaught-exception-handler.enable"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableUncaughtExceptionHandler()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setEnableUncaughtExceptionHandler(Z)V

    const-string v4, "io.sentry.attach-threads"

    invoke-virtual {p2}, Lio/sentry/U2;->isAttachThreads()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setAttachThreads(Z)V

    const-string v4, "io.sentry.attach-screenshot"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isAttachScreenshot()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setAttachScreenshot(Z)V

    const-string v4, "io.sentry.attach-view-hierarchy"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isAttachViewHierarchy()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setAttachViewHierarchy(Z)V

    const-string v4, "io.sentry.send-client-reports"

    invoke-virtual {p2}, Lio/sentry/U2;->isSendClientReports()Z

    move-result v7

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setSendClientReports(Z)V

    const-string v4, "io.sentry.auto-init"

    const/4 v7, 0x1

    invoke-static {p0, v2, v4, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    if-eqz v4, :cond_8

    sget-object v4, Lio/sentry/v0;->LOW:Lio/sentry/v0;

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setInitPriority(Lio/sentry/v0;)V

    :cond_8
    const-string v4, "io.sentry.force-init"

    invoke-virtual {p2}, Lio/sentry/U2;->isForceInit()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setForceInit(Z)V

    const-string v4, "io.sentry.additional-context"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isCollectAdditionalContext()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setCollectAdditionalContext(Z)V

    const-string v4, "io.sentry.external-storage-context"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isCollectExternalStorageContext()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setCollectExternalStorageContext(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getTracesSampleRate()Ljava/lang/Double;

    move-result-object v4

    if-nez v4, :cond_9

    const-string v4, "io.sentry.traces.sample-rate"

    invoke-static {p0, v2, v4}, Lio/sentry/android/core/S;->s(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)D

    move-result-wide v8

    cmpl-double v4, v8, v5

    if-eqz v4, :cond_9

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setTracesSampleRate(Ljava/lang/Double;)V

    :cond_9
    const-string v4, "io.sentry.traces.trace-sampling"

    invoke-virtual {p2}, Lio/sentry/U2;->isTraceSampling()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setTraceSampling(Z)V

    const-string v4, "io.sentry.traces.activity.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableAutoActivityLifecycleTracing()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableAutoActivityLifecycleTracing(Z)V

    const-string v4, "io.sentry.traces.activity.auto-finish.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableActivityLifecycleTracingAutoFinish()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableActivityLifecycleTracingAutoFinish(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getProfilesSampleRate()Ljava/lang/Double;

    move-result-object v4

    if-nez v4, :cond_a

    const-string v4, "io.sentry.traces.profiling.sample-rate"

    invoke-static {p0, v2, v4}, Lio/sentry/android/core/S;->s(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)D

    move-result-wide v8

    cmpl-double v4, v8, v5

    if-eqz v4, :cond_a

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setProfilesSampleRate(Ljava/lang/Double;)V

    :cond_a
    invoke-virtual {p2}, Lio/sentry/U2;->getProfileSessionSampleRate()Ljava/lang/Double;

    move-result-object v4

    if-nez v4, :cond_b

    const-string v4, "io.sentry.traces.profiling.session-sample-rate"

    invoke-static {p0, v2, v4}, Lio/sentry/android/core/S;->s(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)D

    move-result-wide v8

    cmpl-double v4, v8, v5

    if-eqz v4, :cond_b

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setProfileSessionSampleRate(Ljava/lang/Double;)V

    :cond_b
    const-string v4, "io.sentry.traces.profiling.lifecycle"

    invoke-virtual {p2}, Lio/sentry/U2;->getProfileLifecycle()Lio/sentry/w1;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v8

    sget-object v9, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v8, v9}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_c

    invoke-virtual {v4, v9}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lio/sentry/w1;->valueOf(Ljava/lang/String;)Lio/sentry/w1;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setProfileLifecycle(Lio/sentry/w1;)V

    :cond_c
    const-string v4, "io.sentry.traces.profiling.start-on-app-start"

    invoke-virtual {p2}, Lio/sentry/U2;->isStartProfilerOnAppStart()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setStartProfilerOnAppStart(Z)V

    const-string v4, "io.sentry.traces.user-interaction.enable"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableUserInteractionTracing()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setEnableUserInteractionTracing(Z)V

    const-string v4, "io.sentry.traces.time-to-full-display.enable"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableTimeToFullDisplayTracing()Z

    move-result v8

    invoke-static {p0, v2, v4, v8}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setEnableTimeToFullDisplayTracing(Z)V

    const-string v4, "io.sentry.traces.idle-timeout"

    const-wide/16 v8, -0x1

    invoke-static {p0, v2, v4, v8, v9}, Lio/sentry/android/core/S;->u(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;J)J

    move-result-wide v10

    cmp-long v4, v10, v8

    if-eqz v4, :cond_d

    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {p2, v4}, Lio/sentry/U2;->setIdleTimeout(Ljava/lang/Long;)V

    :cond_d
    invoke-static {p0, v2, v0}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object v0

    invoke-static {p0}, Lio/sentry/android/core/S;->f(Landroid/os/Bundle;)Z

    move-result v4

    if-eqz v4, :cond_e

    if-nez v0, :cond_e

    sget-object v0, Ljava/util/Collections;->EMPTY_LIST:Ljava/util/List;

    invoke-virtual {p2, v0}, Lio/sentry/U2;->setTracePropagationTargets(Ljava/util/List;)V

    goto :goto_5

    :cond_e
    if-eqz v0, :cond_f

    invoke-virtual {p2, v0}, Lio/sentry/U2;->setTracePropagationTargets(Ljava/util/List;)V

    :cond_f
    :goto_5
    const-string v0, "io.sentry.traces.frames-tracking"

    invoke-static {p0, v2, v0, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p2, v0}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableFramesTracking(Z)V

    const-string v0, "io.sentry.proguard-uuid"

    invoke-virtual {p2}, Lio/sentry/U2;->getProguardUuid()Ljava/lang/String;

    move-result-object v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lio/sentry/U2;->setProguardUuid(Ljava/lang/String;)V

    invoke-virtual {p2}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v0

    if-nez v0, :cond_10

    new-instance v0, Lio/sentry/protocol/u;

    invoke-direct {v0, p1, p1}, Lio/sentry/protocol/u;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :cond_10
    const-string p1, "io.sentry.sdk.name"

    invoke-virtual {v0}, Lio/sentry/protocol/u;->a()Ljava/lang/String;

    move-result-object v4

    invoke-static {p0, v2, p1, v4}, Lio/sentry/android/core/S;->w(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v4, "name is required."

    invoke-static {p1, v4}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, v0, Lio/sentry/protocol/u;->a:Ljava/lang/String;

    const-string p1, "io.sentry.sdk.version"

    invoke-virtual {v0}, Lio/sentry/protocol/u;->b()Ljava/lang/String;

    move-result-object v4

    invoke-static {p0, v2, p1, v4}, Lio/sentry/android/core/S;->w(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v4, "version is required."

    invoke-static {p1, v4}, Lio/sentry/util/b;->t(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, v0, Lio/sentry/protocol/u;->b:Ljava/lang/String;

    invoke-virtual {p2, v0}, Lio/sentry/U2;->setSdkVersion(Lio/sentry/protocol/u;)V

    const-string p1, "io.sentry.send-default-pii"

    invoke-virtual {p2}, Lio/sentry/U2;->isSendDefaultPii()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setSendDefaultPii(Z)V

    const-string p1, "io.sentry.gradle-plugin-integrations"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_11

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_11

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {}, Lio/sentry/r2;->d()Lio/sentry/r2;

    move-result-object v4

    invoke-virtual {v4, v0}, Lio/sentry/r2;->a(Ljava/lang/String;)V

    goto :goto_6

    :cond_11
    const-string p1, "io.sentry.enable-root-check"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableRootCheck()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableRootCheck(Z)V

    const-string p1, "io.sentry.send-modules"

    invoke-virtual {p2}, Lio/sentry/U2;->isSendModules()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setSendModules(Z)V

    const-string p1, "io.sentry.performance-v2.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnablePerformanceV2()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/android/core/SentryAndroidOptions;->setEnablePerformanceV2(Z)V

    const-string p1, "io.sentry.standalone-app-start-tracing.enable"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableStandaloneAppStartTracing()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableStandaloneAppStartTracing(Z)V

    const-string p1, "io.sentry.profiling.enable-app-start"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableAppStartProfiling()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setEnableAppStartProfiling(Z)V

    const-string p1, "io.sentry.profiling.enable-legacy-profiling"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableLegacyProfiling()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setEnableLegacyProfiling(Z)V

    const-string p1, "io.sentry.enable-scope-persistence"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableScopePersistence()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setEnableScopePersistence(Z)V

    const-string p1, "io.sentry.traces.enable-auto-id-generation"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableAutoTraceIdGeneration()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableAutoTraceIdGeneration(Z)V

    const-string p1, "io.sentry.traces.deadline-timeout"

    invoke-virtual {p2}, Lio/sentry/U2;->getDeadlineTimeout()J

    move-result-wide v8

    invoke-static {p0, v2, p1, v8, v9}, Lio/sentry/android/core/S;->u(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;J)J

    move-result-wide v8

    invoke-virtual {p2, v8, v9}, Lio/sentry/U2;->setDeadlineTimeout(J)V

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/Y2;->j()Ljava/lang/Double;

    move-result-object p1

    if-nez p1, :cond_12

    const-string p1, "io.sentry.session-replay.session-sample-rate"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->s(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)D

    move-result-wide v8

    cmpl-double p1, v8, v5

    if-eqz p1, :cond_12

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/sentry/Y2;->q(Ljava/lang/Double;)V

    :cond_12
    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/Y2;->i()Ljava/lang/Double;

    move-result-object p1

    if-nez p1, :cond_13

    const-string p1, "io.sentry.session-replay.on-error-sample-rate"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->s(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)D

    move-result-wide v8

    cmpl-double p1, v8, v5

    if-eqz p1, :cond_13

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-static {v8, v9}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    invoke-virtual {p1, v0}, Lio/sentry/Y2;->p(Ljava/lang/Double;)V

    :cond_13
    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    const-string v0, "io.sentry.session-replay.mask-all-text"

    invoke-static {p0, v2, v0, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/Y2;->c(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    const-string v0, "io.sentry.session-replay.mask-all-images"

    invoke-static {p0, v2, v0, v7}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/Y2;->b(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    const-string v0, "io.sentry.session-replay.debug"

    invoke-static {p0, v2, v0, v3}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/Y2;->n(Z)V

    const-string p1, "io.sentry.session-replay.screenshot-strategy"

    invoke-static {p0, v2, p1, v1}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_15

    const-string v0, "canvas"

    sget-object v4, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {p1, v4}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_14

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    sget-object v0, Lio/sentry/N1;->CANVAS:Lio/sentry/N1;

    iput-object v0, p1, Lio/sentry/Y2;->p:Lio/sentry/N1;

    goto :goto_7

    :cond_14
    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    sget-object v0, Lio/sentry/N1;->PIXEL_COPY:Lio/sentry/N1;

    iput-object v0, p1, Lio/sentry/Y2;->p:Lio/sentry/N1;

    :cond_15
    :goto_7
    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    const-string v0, "io.sentry.session-replay.capture-surface-views"

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/Y2;->k()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/Y2;->m(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/Y2;->e()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_18

    const-string p1, "io.sentry.session-replay.network-detail-allow-urls"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_18

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_16
    :goto_8
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_17

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_16

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_17
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_18

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y2;->r:Ljava/util/List;

    :cond_18
    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/Y2;->f()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_1b

    const-string p1, "io.sentry.session-replay.network-detail-deny-urls"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1b

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1b

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_19
    :goto_9
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_19

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_1a
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1b

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y2;->s:Ljava/util/List;

    :cond_1b
    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    const-string v0, "io.sentry.session-replay.network-capture-bodies"

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/Y2;->l()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/Y2;->o(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/Y2;->g()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    sget-object v0, Lio/sentry/Y2;->w:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ne p1, v0, :cond_1e

    const-string p1, "io.sentry.session-replay.network-request-headers"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_1e

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1c
    :goto_a
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1d

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_1c

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_1d
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_1e

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lio/sentry/Y2;->w:Ljava/util/List;

    new-instance v7, Ljava/util/LinkedHashSet;

    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v7, v4}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-interface {v7, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y2;->u:Ljava/util/List;

    :cond_1e
    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/Y2;->h()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    sget-object v0, Lio/sentry/Y2;->w:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-ne p1, v0, :cond_21

    const-string p1, "io.sentry.session-replay.network-response-headers"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_21

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_21

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1f
    :goto_b
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_20

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_1f

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_20
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_21

    invoke-virtual {p2}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, Lio/sentry/Y2;->w:Ljava/util/List;

    new-instance v7, Ljava/util/LinkedHashSet;

    invoke-direct {v7}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-interface {v7, v4}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-interface {v7, v0}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, v7}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    iput-object v0, p1, Lio/sentry/Y2;->v:Ljava/util/List;

    :cond_21
    const-string p1, "io.sentry.ignored-errors"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setIgnoredErrors(Ljava/util/List;)V

    const-string p1, "io.sentry.in-app-includes"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_22

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_22

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_c
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_22

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p2, v0}, Lio/sentry/U2;->addInAppInclude(Ljava/lang/String;)V

    goto :goto_c

    :cond_22
    const-string p1, "io.sentry.in-app-excludes"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_23

    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_23

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_d
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_23

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-virtual {p2, v0}, Lio/sentry/U2;->addInAppExclude(Ljava/lang/String;)V

    goto :goto_d

    :cond_23
    invoke-virtual {p2}, Lio/sentry/U2;->getLogs()Lio/sentry/M2;

    move-result-object p1

    const-string v0, "io.sentry.logs.enabled"

    invoke-virtual {p2}, Lio/sentry/U2;->getLogs()Lio/sentry/M2;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/M2;->a()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/M2;->b(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getMetrics()Lio/sentry/N2;

    move-result-object p1

    const-string v0, "io.sentry.metrics.enabled"

    invoke-virtual {p2}, Lio/sentry/U2;->getMetrics()Lio/sentry/N2;

    move-result-object v4

    invoke-virtual {v4}, Lio/sentry/N2;->a()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/N2;->b(Z)V

    invoke-virtual {p2}, Lio/sentry/U2;->getFeedbackOptions()Lio/sentry/o2;

    move-result-object p1

    const-string v0, "io.sentry.feedback.is-name-required"

    invoke-virtual {p1}, Lio/sentry/o2;->c()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/o2;->k(Z)V

    const-string v0, "io.sentry.feedback.show-name"

    invoke-virtual {p1}, Lio/sentry/o2;->f()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/o2;->n(Z)V

    const-string v0, "io.sentry.feedback.is-email-required"

    invoke-virtual {p1}, Lio/sentry/o2;->a()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/o2;->i(Z)V

    const-string v0, "io.sentry.feedback.show-email"

    invoke-virtual {p1}, Lio/sentry/o2;->e()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/o2;->m(Z)V

    const-string v0, "io.sentry.feedback.use-sentry-user"

    invoke-virtual {p1}, Lio/sentry/o2;->g()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/o2;->o(Z)V

    const-string v0, "io.sentry.feedback.show-branding"

    invoke-virtual {p1}, Lio/sentry/o2;->d()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/o2;->l(Z)V

    const-string v0, "io.sentry.feedback.use-shake-gesture"

    invoke-virtual {p1}, Lio/sentry/o2;->h()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/o2;->p(Z)V

    const-string v0, "io.sentry.feedback.enable-attach-screenshot"

    invoke-virtual {p1}, Lio/sentry/o2;->b()Z

    move-result v4

    invoke-static {p0, v2, v0, v4}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/o2;->j(Z)V

    const-string p1, "io.sentry.strict-trace-continuation.enabled"

    invoke-virtual {p2}, Lio/sentry/U2;->isStrictTraceContinuation()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setStrictTraceContinuation(Z)V

    const-string p1, "io.sentry.org-id"

    invoke-static {p0, v2, p1, v1}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_24

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setOrgId(Ljava/lang/String;)V

    :cond_24
    const-string p1, "io.sentry.spotlight.enable"

    invoke-virtual {p2}, Lio/sentry/U2;->isEnableSpotlight()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p1

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setEnableSpotlight(Z)V

    const-string p1, "io.sentry.spotlight.url"

    invoke-static {p0, v2, p1, v1}, Lio/sentry/android/core/S;->v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_25

    invoke-virtual {p2, p1}, Lio/sentry/U2;->setSpotlightConnectionUrl(Ljava/lang/String;)V

    :cond_25
    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->getScreenshot()Lio/sentry/android/core/D0;

    move-result-object p1

    const-string v0, "io.sentry.screenshot.mask-all-text"

    invoke-static {p0, v2, v0, v3}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/z2;->c(Z)V

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->getScreenshot()Lio/sentry/android/core/D0;

    move-result-object p1

    const-string v0, "io.sentry.screenshot.mask-all-images"

    invoke-static {p0, v2, v0, v3}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result v0

    invoke-virtual {p1, v0}, Lio/sentry/android/core/D0;->b(Z)V

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->getAnrProfilingSampleRate()Ljava/lang/Double;

    move-result-object p1

    if-nez p1, :cond_26

    const-string p1, "io.sentry.anr.profiling.sample-rate"

    invoke-static {p0, v2, p1}, Lio/sentry/android/core/S;->s(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)D

    move-result-wide v0

    cmpl-double p1, v0, v5

    if-eqz p1, :cond_26

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-virtual {p2, p1}, Lio/sentry/android/core/SentryAndroidOptions;->setAnrProfilingSampleRate(Ljava/lang/Double;)V

    :cond_26
    const-string p1, "io.sentry.anr.enable-fingerprinting"

    invoke-virtual {p2}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableAnrFingerprinting()Z

    move-result v0

    invoke-static {p0, v2, p1, v0}, Lio/sentry/android/core/S;->r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z

    move-result p0

    invoke-virtual {p2, p0}, Lio/sentry/android/core/SentryAndroidOptions;->setEnableAnrFingerprinting(Z)V

    :cond_27
    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object p1, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v0, "Retrieving configuration from AndroidManifest.xml"

    new-array v1, v3, [Ljava/lang/Object;

    invoke-interface {p0, p1, v0, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_e
    invoke-virtual {p2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v0, "Failed to read configuration from android manifest metadata."

    invoke-interface {p1, p2, v0, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static e([BZ)V
    .locals 8

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    new-instance v2, Ljava/io/ByteArrayInputStream;

    invoke-direct {v2, p0}, Ljava/io/ByteArrayInputStream;-><init>([B)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/U2;->getEnvelopeReader()Lio/sentry/X;

    move-result-object p0

    invoke-interface {p0, v2}, Lio/sentry/X;->a(Ljava/io/InputStream;)Lio/sentry/internal/debugmeta/c;

    move-result-object p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    move-exception p0

    goto :goto_1

    :catch_1
    move-exception p0

    goto :goto_1

    :catchall_0
    move-exception p0

    :try_start_3
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v2

    :try_start_4
    invoke-virtual {p0, v2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw p0
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_0

    :goto_1
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v4, "Failed to read envelope"

    invoke-interface {v2, v3, v4, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p0, v1

    :goto_2
    if-nez p0, :cond_0

    goto/16 :goto_8

    :cond_0
    :try_start_5
    invoke-virtual {v0}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v2

    invoke-static {p0, v2}, Lio/sentry/android/core/S;->j(Lio/sentry/internal/debugmeta/c;Lio/sentry/n0;)Lio/sentry/android/core/g0;

    move-result-object v3

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iget-object v5, p0, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_3
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/i2;

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :catchall_2
    move-exception p0

    goto/16 :goto_9

    :cond_1
    sget-object v5, Lio/sentry/android/core/g0;->UNHANDLED:Lio/sentry/android/core/g0;

    if-ne v3, v5, :cond_2

    sget-object v5, Lio/sentry/e3;->Crashed:Lio/sentry/e3;

    goto :goto_4

    :cond_2
    move-object v5, v1

    :goto_4
    sget-object v6, Lio/sentry/android/core/g0;->NONE:Lio/sentry/android/core/g0;

    if-eq v3, v6, :cond_3

    const/4 v3, 0x1

    goto :goto_5

    :cond_3
    const/4 v3, 0x0

    :goto_5
    new-instance v6, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v6}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    new-instance v7, LbQ;

    invoke-direct {v7, v5, v3, v6, v0}, LbQ;-><init>(Lio/sentry/e3;ZLjava/util/concurrent/atomic/AtomicReference;Lio/sentry/U2;)V

    invoke-static {v1, v7}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/f3;

    if-eqz v1, :cond_6

    invoke-static {v2, v1}, Lio/sentry/i2;->e(Lio/sentry/n0;Lio/sentry/f3;)Lio/sentry/i2;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    if-eqz p1, :cond_5

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v1

    invoke-virtual {v1}, Lio/sentry/U2;->getThreadChecker()Lio/sentry/util/thread/a;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/util/thread/a;->a()Z

    move-result v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    if-nez v1, :cond_4

    goto :goto_6

    :cond_4
    :try_start_6
    invoke-virtual {v0}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object v1

    new-instance v2, Lio/sentry/android/core/t;

    const/4 v3, 0x2

    invoke-direct {v2, v0, v3}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v1, v2}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_7

    :catchall_3
    move-exception v1

    :try_start_7
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Submission of deletion of the current session file rejected."

    invoke-interface {v2, v3, v5, v1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_7

    :cond_5
    :goto_6
    invoke-static {v0}, Lio/sentry/android/core/S;->g(Lio/sentry/U2;)V

    :goto_7
    if-eqz p1, :cond_6

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/h0;->s()V

    :cond_6
    new-instance p1, Lio/sentry/internal/debugmeta/c;

    iget-object p0, p0, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast p0, Lio/sentry/d2;

    invoke-direct {p1, p0, v4}, Lio/sentry/internal/debugmeta/c;-><init>(Lio/sentry/d2;Ljava/util/List;)V

    new-instance p0, Lio/sentry/L;

    invoke-direct {p0}, Lio/sentry/L;-><init>()V

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v1

    invoke-interface {v1, p1, p0}, Lio/sentry/h0;->i(Lio/sentry/internal/debugmeta/c;Lio/sentry/L;)Lio/sentry/protocol/w;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    :goto_8
    return-void

    :goto_9
    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v1, "Failed to capture envelope"

    invoke-interface {p1, v0, v1, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public static f(Landroid/os/Bundle;)Z
    .locals 1

    const-string v0, "io.sentry.traces.trace-propagation-targets"

    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static g(Lio/sentry/U2;)V
    .locals 4

    invoke-virtual {p0}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object v0, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v2, "Cache dir is not set, not deleting the current session."

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {p0, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    sget-object v2, Lio/sentry/cache/c;->i:Ljava/nio/charset/Charset;

    new-instance v2, Ljava/io/File;

    const-string v3, "session.json"

    invoke-direct {v2, v0, v3}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/File;->delete()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p0

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v2, "Failed to delete the current session file."

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {p0, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public static h(Ljava/lang/String;Ljava/lang/String;)I
    .locals 2

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const/4 v1, 0x0

    invoke-static {p0, v0, p1, v1}, Lio/sentry/android/core/S;->a(Ljava/lang/String;Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lio/sentry/x2;->ERROR:Lio/sentry/x2;

    invoke-static {v0, p1, v1}, Lio/sentry/android/core/S;->b(Lio/sentry/x2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p0, p1}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method

.method public static i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    .locals 1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-static {p0, v0, p1, p2}, Lio/sentry/android/core/S;->a(Ljava/lang/String;Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lio/sentry/x2;->ERROR:Lio/sentry/x2;

    invoke-static {v0, p1, p2}, Lio/sentry/android/core/S;->b(Lio/sentry/x2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p0, p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-result p0

    return p0
.end method

.method public static j(Lio/sentry/internal/debugmeta/c;Lio/sentry/n0;)Lio/sentry/android/core/g0;
    .locals 6

    iget-object p0, p0, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v0, 0x0

    move v1, v0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/i2;

    iget-object v3, v2, Lio/sentry/i2;->a:Lio/sentry/j2;

    if-eqz v3, :cond_2

    iget-object v3, v3, Lio/sentry/j2;->e:Lio/sentry/s2;

    sget-object v4, Lio/sentry/s2;->Event:Lio/sentry/s2;

    if-eq v3, v4, :cond_1

    goto :goto_2

    :cond_1
    new-instance v3, Ljava/io/BufferedReader;

    new-instance v4, Ljava/io/InputStreamReader;

    new-instance v5, Ljava/io/ByteArrayInputStream;

    invoke-virtual {v2}, Lio/sentry/i2;->g()[B

    move-result-object v2

    invoke-direct {v5, v2}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    sget-object v2, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v4, v5, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    :try_start_0
    const-class v2, Lio/sentry/k2;

    invoke-interface {p1, v3, v2}, Lio/sentry/n0;->d(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/k2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v3}, Ljava/io/Reader;->close()V

    goto :goto_3

    :catchall_0
    move-exception p0

    :try_start_1
    invoke-virtual {v3}, Ljava/io/Reader;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-virtual {p0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw p0

    :cond_2
    :goto_2
    const/4 v2, 0x0

    :goto_3
    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lio/sentry/k2;->f()Lio/sentry/protocol/v;

    move-result-object v3

    const/4 v4, 0x1

    if-eqz v3, :cond_3

    move v0, v4

    :cond_3
    invoke-virtual {v2}, Lio/sentry/k2;->f()Lio/sentry/protocol/v;

    move-result-object v3

    if-eqz v3, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v2}, Lio/sentry/k2;->g()Z

    move-result v2

    if-eqz v2, :cond_0

    :goto_4
    move v1, v4

    goto :goto_0

    :cond_5
    if-eqz v0, :cond_6

    sget-object p0, Lio/sentry/android/core/g0;->UNHANDLED:Lio/sentry/android/core/g0;

    return-object p0

    :cond_6
    if-eqz v1, :cond_7

    sget-object p0, Lio/sentry/android/core/g0;->ERRORED:Lio/sentry/android/core/g0;

    return-object p0

    :cond_7
    sget-object p0, Lio/sentry/android/core/g0;->NONE:Lio/sentry/android/core/g0;

    return-object p0
.end method

.method public static k()Lio/sentry/f0;
    .locals 4

    new-instance v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    sget-object v1, Lio/sentry/K1;->COMBINED:Lio/sentry/K1;

    new-instance v2, Lcl2;

    const/16 v3, 0x11

    invoke-direct {v2, v0, v3}, Lcl2;-><init>(Ljava/lang/Object;I)V

    invoke-static {v1, v2}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/f0;

    return-object v0
.end method

.method public static l(Lio/sentry/ILogger;)Ljava/lang/String;
    .locals 3

    :try_start_0
    sget-object v0, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v1, " "

    const/4 v2, -0x1

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    aget-object p0, v0, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception v0

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "Error getting device family."

    invoke-interface {p0, v1, v2, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static m(Landroid/content/Context;Lio/sentry/ILogger;)Landroid/app/ActivityManager$MemoryInfo;
    .locals 3

    const-string v0, "Error getting MemoryInfo."

    const/4 v1, 0x0

    :try_start_0
    const-string v2, "activity"

    invoke-virtual {p0, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/app/ActivityManager;

    new-instance v2, Landroid/app/ActivityManager$MemoryInfo;

    invoke-direct {v2}, Landroid/app/ActivityManager$MemoryInfo;-><init>()V

    if-eqz p0, :cond_0

    invoke-virtual {p0, v2}, Landroid/app/ActivityManager;->getMemoryInfo(Landroid/app/ActivityManager$MemoryInfo;)V

    return-object v2

    :catchall_0
    move-exception p0

    goto :goto_0

    :cond_0
    sget-object p0, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, p0, v0, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v1

    :goto_0
    sget-object v2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-interface {p1, v2, v0, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v1
.end method

.method public static n(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo;
    .locals 2

    :try_start_0
    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x21

    const/16 v1, 0x1000

    if-lt p2, v0, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    int-to-long v0, v1

    invoke-static {v0, v1}, LR2;->d(J)Landroid/content/pm/PackageManager$PackageInfoFlags;

    move-result-object v0

    invoke-static {p2, p0, v0}, LR2;->b(Landroid/content/pm/PackageManager;Ljava/lang/String;Landroid/content/pm/PackageManager$PackageInfoFlags;)Landroid/content/pm/PackageInfo;

    move-result-object p0

    return-object p0

    :catchall_0
    move-exception p0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p2

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :goto_0
    sget-object p2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v0, "Error getting package info."

    invoke-interface {p1, p2, v0, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static o(Landroid/content/Context;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x21

    if-lt p1, v0, :cond_0

    sget-object p1, Lio/sentry/android/core/S;->a:Lvy2;

    invoke-virtual {p1, p0}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/content/pm/PackageInfo;

    return-object p0

    :cond_0
    sget-object p1, Lio/sentry/android/core/S;->b:Lvy2;

    invoke-virtual {p1, p0}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/content/pm/PackageInfo;

    return-object p0
.end method

.method public static p(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1c

    if-lt p1, v0, :cond_0

    invoke-static {p0}, Ldy;->d(Landroid/content/pm/PackageInfo;)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    iget p0, p0, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {p0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static q()Z
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Landroid/app/ActivityManager$RunningAppProcessInfo;

    invoke-direct {v1}, Landroid/app/ActivityManager$RunningAppProcessInfo;-><init>()V

    invoke-static {v1}, Landroid/app/ActivityManager;->getMyMemoryState(Landroid/app/ActivityManager$RunningAppProcessInfo;)V

    iget v1, v1, Landroid/app/ActivityManager$RunningAppProcessInfo;->importance:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v2, 0x64

    if-ne v1, v2, :cond_0

    const/4 v0, 0x1

    :catchall_0
    :cond_0
    return v0
.end method

.method public static r(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Z)Z
    .locals 1

    invoke-virtual {p0, p2, p3}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    sget-object p3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {p1, p3}, Lio/sentry/ILogger;->k(Lio/sentry/t2;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " read: "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    invoke-interface {p1, p3, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    return p0
.end method

.method public static s(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)D
    .locals 4

    const/high16 v0, -0x40800000    # -1.0f

    invoke-virtual {p0, p2, v0}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;F)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Float;->doubleValue()D

    move-result-wide v0

    const-wide/high16 v2, -0x4010000000000000L    # -1.0

    cmpl-double v2, v0, v2

    if-nez v2, :cond_0

    const/4 v0, -0x1

    invoke-virtual {p0, p2, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Integer;->doubleValue()D

    move-result-wide v0

    :cond_0
    sget-object p0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {p1, p0}, Lio/sentry/ILogger;->k(Lio/sentry/t2;)Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " read: "

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, p0, p2, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    return-wide v0
.end method

.method public static t(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;)Ljava/util/List;
    .locals 2

    invoke-virtual {p0, p2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {p1, v0}, Lio/sentry/ILogger;->k(Lio/sentry/t2;)Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, " read: "

    invoke-static {p2, v1, p0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    invoke-interface {p1, v0, p2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    if-eqz p0, :cond_1

    const-string p1, ","

    const/4 p2, -0x1

    invoke-virtual {p0, p1, p2}, Ljava/lang/String;->split(Ljava/lang/String;I)[Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    return-object p0

    :cond_1
    const/4 p0, 0x0

    return-object p0
.end method

.method public static u(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;J)J
    .locals 1

    long-to-int p3, p3

    invoke-virtual {p0, p2, p3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result p0

    int-to-long p3, p0

    sget-object p0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {p1, p0}, Lio/sentry/ILogger;->k(Lio/sentry/t2;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " read: "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3, p4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    invoke-interface {p1, p0, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    return-wide p3
.end method

.method public static v(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0, p2, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {p1, p3}, Lio/sentry/ILogger;->k(Lio/sentry/t2;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, " read: "

    invoke-static {p2, v0, p0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    invoke-interface {p1, p3, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    return-object p0
.end method

.method public static w(Landroid/os/Bundle;Lio/sentry/ILogger;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    invoke-virtual {p0, p2, p3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget-object p3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {p1, p3}, Lio/sentry/ILogger;->k(Lio/sentry/t2;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, " read: "

    invoke-static {p2, v0, p0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    invoke-interface {p1, p3, p2, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    return-object p0
.end method

.method public static x(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/f0;)Ljava/util/HashMap;
    .locals 10

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    if-nez p2, :cond_0

    goto/16 :goto_3

    :cond_0
    :try_start_0
    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    new-instance v2, Lio/sentry/W1;

    invoke-direct {v2, v0}, Lio/sentry/W1;-><init>(Ljava/util/HashMap;)V

    iget-object v3, v2, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayDeque;

    invoke-static {p0, p1}, Lio/sentry/android/core/Y;->c(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/Y;

    move-result-object v4

    const/4 v5, 0x1

    invoke-virtual {v4, v5, v5}, Lio/sentry/android/core/Y;->a(ZZ)Lio/sentry/protocol/h;

    move-result-object v5

    invoke-interface {p2}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object v6

    invoke-virtual {v6, v5}, Lio/sentry/protocol/e;->q(Lio/sentry/protocol/h;)V

    invoke-interface {p2}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object v5

    iget-object v6, v4, Lio/sentry/android/core/Y;->g:Lio/sentry/protocol/q;

    invoke-virtual {v5, v6}, Lio/sentry/protocol/e;->t(Lio/sentry/protocol/q;)V

    invoke-interface {p2}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object v5

    if-nez v5, :cond_1

    new-instance v5, Lio/sentry/protocol/I;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    invoke-interface {p2, v5}, Lio/sentry/f0;->k(Lio/sentry/protocol/I;)V

    goto :goto_0

    :catchall_0
    move-exception p0

    goto/16 :goto_4

    :cond_1
    :goto_0
    iget-object v6, v5, Lio/sentry/protocol/I;->b:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v6, :cond_2

    :try_start_1
    invoke-static {p0}, Lio/sentry/android/core/e0;->a(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    iput-object v6, v5, Lio/sentry/protocol/I;->b:Ljava/lang/String;
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catch_0
    move-exception v5

    :try_start_2
    sget-object v6, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v7, "Could not retrieve installation ID"

    invoke-interface {v1, v6, v7, v5}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    invoke-interface {p2}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object v5

    invoke-virtual {v5}, Lio/sentry/protocol/e;->e()Lio/sentry/protocol/a;

    move-result-object v5

    if-nez v5, :cond_3

    new-instance v5, Lio/sentry/protocol/a;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    :cond_3
    sget-object v6, Lio/sentry/android/core/S;->c:Lvy2;

    invoke-virtual {v6, p0}, Lvy2;->g(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    iput-object v6, v5, Lio/sentry/protocol/a;->e:Ljava/lang/String;

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v6

    invoke-virtual {v6, p1}, Lio/sentry/android/core/performance/g;->b(Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/h;

    move-result-object v6

    invoke-virtual {v6}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v7

    if-eqz v7, :cond_5

    invoke-virtual {v6}, Lio/sentry/android/core/performance/h;->b()Lio/sentry/y2;

    move-result-object v6

    if-nez v6, :cond_4

    const/4 v6, 0x0

    goto :goto_2

    :cond_4
    iget-wide v6, v6, Lio/sentry/y2;->a:J

    long-to-double v6, v6

    const-wide v8, 0x412e848000000000L    # 1000000.0

    div-double/2addr v6, v8

    double-to-long v6, v6

    new-instance v8, Ljava/util/Date;

    invoke-direct {v8, v6, v7}, Ljava/util/Date;-><init>(J)V

    move-object v6, v8

    :goto_2
    iput-object v6, v5, Lio/sentry/protocol/a;->b:Ljava/util/Date;

    :cond_5
    new-instance v6, Lio/sentry/android/core/T;

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    invoke-direct {v6, v7}, Lio/sentry/android/core/T;-><init>(Lio/sentry/ILogger;)V

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    invoke-static {p0, v7, v6}, Lio/sentry/android/core/S;->n(Landroid/content/Context;Lio/sentry/ILogger;Lio/sentry/android/core/T;)Landroid/content/pm/PackageInfo;

    move-result-object p0

    if-eqz p0, :cond_6

    invoke-static {p0, v6, v4, v5}, Lio/sentry/android/core/S;->y(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;Lio/sentry/android/core/Y;Lio/sentry/protocol/a;)V

    :cond_6
    invoke-interface {p2}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object p0

    invoke-virtual {p0, v5}, Lio/sentry/protocol/e;->o(Lio/sentry/protocol/a;)V

    const-string p0, "user"

    invoke-virtual {v3, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-interface {p2}, Lio/sentry/f0;->C()Lio/sentry/protocol/I;

    move-result-object p0

    invoke-virtual {v2, v1, p0}, Lio/sentry/W1;->y(Lio/sentry/ILogger;Ljava/lang/Object;)V

    const-string p0, "contexts"

    invoke-virtual {v3, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-interface {p2}, Lio/sentry/f0;->z()Lio/sentry/protocol/e;

    move-result-object p0

    invoke-virtual {v2, v1, p0}, Lio/sentry/W1;->y(Lio/sentry/ILogger;Ljava/lang/Object;)V

    const-string p0, "tags"

    invoke-virtual {v3, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-interface {p2}, Lio/sentry/f0;->w()Ljava/util/Map;

    move-result-object p0

    invoke-virtual {v2, v1, p0}, Lio/sentry/W1;->y(Lio/sentry/ILogger;Ljava/lang/Object;)V

    const-string p0, "extras"

    invoke-virtual {v3, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-interface {p2}, Lio/sentry/f0;->getExtras()Ljava/util/Map;

    move-result-object p0

    invoke-virtual {v2, v1, p0}, Lio/sentry/W1;->y(Lio/sentry/ILogger;Ljava/lang/Object;)V

    const-string p0, "fingerprint"

    invoke-virtual {v3, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-interface {p2}, Lio/sentry/f0;->B()Ljava/util/List;

    move-result-object p0

    invoke-virtual {v2, v1, p0}, Lio/sentry/W1;->y(Lio/sentry/ILogger;Ljava/lang/Object;)V

    const-string p0, "level"

    invoke-virtual {v3, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-interface {p2}, Lio/sentry/f0;->J()Lio/sentry/t2;

    move-result-object p0

    invoke-virtual {v2, v1, p0}, Lio/sentry/W1;->y(Lio/sentry/ILogger;Ljava/lang/Object;)V

    const-string p0, "breadcrumbs"

    invoke-virtual {v3, p0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    invoke-interface {p2}, Lio/sentry/f0;->t()Ljava/util/Queue;

    move-result-object p0

    invoke-virtual {v2, v1, p0}, Lio/sentry/W1;->y(Lio/sentry/ILogger;Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_3
    return-object v0

    :goto_4
    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v0, "Could not serialize scope."

    invoke-interface {p1, p2, v0, p0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance p0, Ljava/util/HashMap;

    invoke-direct {p0}, Ljava/util/HashMap;-><init>()V

    return-object p0
.end method

.method public static y(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;Lio/sentry/android/core/Y;Lio/sentry/protocol/a;)V
    .locals 5

    iget-object v0, p0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    iput-object v0, p3, Lio/sentry/protocol/a;->a:Ljava/lang/String;

    iget-object v0, p0, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    iput-object v0, p3, Lio/sentry/protocol/a;->f:Ljava/lang/String;

    invoke-static {p0, p1}, Lio/sentry/android/core/S;->p(Landroid/content/pm/PackageInfo;Lio/sentry/android/core/T;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p3, Lio/sentry/protocol/a;->g:Ljava/lang/String;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iget-object v0, p0, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    iget-object p0, p0, Landroid/content/pm/PackageInfo;->requestedPermissionsFlags:[I

    if-eqz v0, :cond_1

    array-length v1, v0

    if-lez v1, :cond_1

    if-eqz p0, :cond_1

    array-length v1, p0

    if-lez v1, :cond_1

    const/4 v1, 0x0

    :goto_0
    array-length v2, v0

    if-ge v1, v2, :cond_1

    aget-object v2, v0, v1

    const/16 v3, 0x2e

    invoke-virtual {v2, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v3

    add-int/lit8 v3, v3, 0x1

    invoke-virtual {v2, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v2

    aget v3, p0, v1

    const/4 v4, 0x2

    and-int/2addr v3, v4

    if-ne v3, v4, :cond_0

    const-string v3, "granted"

    goto :goto_1

    :cond_0
    const-string v3, "not_granted"

    :goto_1
    invoke-virtual {p1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    iput-object p1, p3, Lio/sentry/protocol/a;->h:Ljava/util/AbstractMap;

    if-eqz p2, :cond_2

    :try_start_0
    iget-object p0, p2, Lio/sentry/android/core/Y;->f:LOp;

    if-eqz p0, :cond_2

    iget-boolean p1, p0, LOp;->b:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    iput-object p1, p3, Lio/sentry/protocol/a;->l:Ljava/lang/Boolean;

    iget-object p0, p0, LOp;->c:Ljava/lang/Object;

    check-cast p0, [Ljava/lang/String;

    if-eqz p0, :cond_2

    invoke-static {p0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p0

    iput-object p0, p3, Lio/sentry/protocol/a;->m:Ljava/util/List;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_2
    return-void
.end method

.method public static z(Ljava/lang/String;Ljava/lang/String;)I
    .locals 2

    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const/4 v1, 0x0

    invoke-static {p0, v0, p1, v1}, Lio/sentry/android/core/S;->a(Ljava/lang/String;Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lio/sentry/x2;->WARN:Lio/sentry/x2;

    invoke-static {v0, p1, v1}, Lio/sentry/android/core/S;->b(Lio/sentry/x2;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {p0, p1}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)I

    move-result p0

    return p0
.end method
