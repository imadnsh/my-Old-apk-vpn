.class public final Lio/sentry/android/core/performance/h;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# instance fields
.field public a:Ljava/lang/String;

.field public b:J

.field public c:J

.field public d:J


# virtual methods
.method public final a()J
    .locals 4

    invoke-virtual {p0}, Lio/sentry/android/core/performance/h;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-wide v0, p0, Lio/sentry/android/core/performance/h;->d:J

    iget-wide v2, p0, Lio/sentry/android/core/performance/h;->c:J

    sub-long/2addr v0, v2

    return-wide v0

    :cond_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public final b()Lio/sentry/y2;
    .locals 5

    invoke-virtual {p0}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lio/sentry/y2;

    iget-wide v1, p0, Lio/sentry/android/core/performance/h;->b:J

    const-wide/32 v3, 0xf4240

    mul-long/2addr v1, v3

    invoke-direct {v0, v1, v2}, Lio/sentry/y2;-><init>(J)V

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final c()Z
    .locals 4

    iget-wide v0, p0, Lio/sentry/android/core/performance/h;->d:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final compareTo(Ljava/lang/Object;)I
    .locals 4

    check-cast p1, Lio/sentry/android/core/performance/h;

    iget-wide v0, p0, Lio/sentry/android/core/performance/h;->b:J

    iget-wide v2, p1, Lio/sentry/android/core/performance/h;->b:J

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Long;->compare(JJ)I

    move-result p1

    return p1
.end method

.method public final d()Z
    .locals 4

    iget-wide v0, p0, Lio/sentry/android/core/performance/h;->c:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final e()Z
    .locals 4

    iget-wide v0, p0, Lio/sentry/android/core/performance/h;->d:J

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final f(J)V
    .locals 2

    iput-wide p1, p0, Lio/sentry/android/core/performance/h;->c:J

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide p1

    iget-wide v0, p0, Lio/sentry/android/core/performance/h;->c:J

    sub-long/2addr p1, v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sub-long/2addr v0, p1

    iput-wide v0, p0, Lio/sentry/android/core/performance/h;->b:J

    return-void
.end method
