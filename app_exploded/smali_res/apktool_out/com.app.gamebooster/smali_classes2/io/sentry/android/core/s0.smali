.class public final synthetic Lio/sentry/android/core/s0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Consumer;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/t0;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/t0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/s0;->a:Lio/sentry/android/core/t0;

    return-void
.end method


# virtual methods
.method public final accept(Ljava/lang/Object;)V
    .locals 6

    iget-object v0, p0, Lio/sentry/android/core/s0;->a:Lio/sentry/android/core/t0;

    check-cast p1, Landroid/os/ProfilingResult;

    iget-object v1, v0, Lio/sentry/android/core/t0;->a:Lio/sentry/ILogger;

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Perfetto ProfilingResult received: errorCode=%d, filePath=%s"

    invoke-virtual {p1}, Landroid/os/ProfilingResult;->getErrorCode()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {p1}, Landroid/os/ProfilingResult;->getResultFilePath()Ljava/lang/String;

    move-result-object v5

    filled-new-array {v4, v5}, [Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v1, v2, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v1, v0, Lio/sentry/android/core/t0;->i:Lio/sentry/android/core/internal/profiling/a;

    if-eqz v1, :cond_0

    invoke-virtual {p1}, Landroid/os/ProfilingResult;->getErrorCode()I

    move-result v2

    if-eqz v2, :cond_0

    sget-object v2, Lio/sentry/profiling/c;->NOT_RECORDED:Lio/sentry/profiling/c;

    invoke-virtual {v1, v2}, Lio/sentry/android/core/internal/profiling/a;->a(Lio/sentry/profiling/c;)V

    :cond_0
    iget-object v1, v0, Lio/sentry/android/core/t0;->e:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iput-object p1, v0, Lio/sentry/android/core/t0;->f:Landroid/os/ProfilingResult;

    iget-object v2, v0, Lio/sentry/android/core/t0;->g:Ljava/util/function/Consumer;

    if-eqz v2, :cond_1

    invoke-virtual {v0, p1}, Lio/sentry/android/core/t0;->b(Landroid/os/ProfilingResult;)Ljava/io/File;

    move-result-object p1

    invoke-interface {v2, p1}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    const/4 p1, 0x0

    iput-object p1, v0, Lio/sentry/android/core/t0;->g:Ljava/util/function/Consumer;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method
