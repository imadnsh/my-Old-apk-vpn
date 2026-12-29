.class public final Lio/sentry/android/core/o;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/d0;


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final b(Lio/sentry/r1;)V
    .locals 6

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Runtime;->totalMemory()J

    move-result-wide v0

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Runtime;->freeMemory()J

    move-result-wide v2

    sub-long/2addr v0, v2

    invoke-static {}, Landroid/os/Debug;->getNativeHeapSize()J

    move-result-wide v2

    invoke-static {}, Landroid/os/Debug;->getNativeHeapFreeSize()J

    move-result-wide v4

    sub-long/2addr v2, v4

    iput-wide v0, p1, Lio/sentry/r1;->c:J

    const/4 v0, 0x1

    iput-boolean v0, p1, Lio/sentry/r1;->d:Z

    iput-wide v2, p1, Lio/sentry/r1;->e:J

    iput-boolean v0, p1, Lio/sentry/r1;->f:Z

    return-void
.end method
