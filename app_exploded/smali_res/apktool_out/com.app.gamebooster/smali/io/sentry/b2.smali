.class public abstract Lio/sentry/b2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Comparable;


# virtual methods
.method public a(Lio/sentry/b2;)I
    .locals 4

    invoke-virtual {p0}, Lio/sentry/b2;->d()J

    move-result-wide v0

    invoke-virtual {p1}, Lio/sentry/b2;->d()J

    move-result-wide v2

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Long;->compare(JJ)I

    move-result p1

    return p1
.end method

.method public b(Lio/sentry/b2;)J
    .locals 4

    invoke-virtual {p0}, Lio/sentry/b2;->d()J

    move-result-wide v0

    invoke-virtual {p1}, Lio/sentry/b2;->d()J

    move-result-wide v2

    sub-long/2addr v0, v2

    return-wide v0
.end method

.method public c(Lio/sentry/b2;)J
    .locals 2

    if-eqz p1, :cond_0

    invoke-virtual {p0, p1}, Lio/sentry/b2;->a(Lio/sentry/b2;)I

    move-result v0

    if-gez v0, :cond_0

    invoke-virtual {p1}, Lio/sentry/b2;->d()J

    move-result-wide v0

    return-wide v0

    :cond_0
    invoke-virtual {p0}, Lio/sentry/b2;->d()J

    move-result-wide v0

    return-wide v0
.end method

.method public bridge synthetic compareTo(Ljava/lang/Object;)I
    .locals 0

    check-cast p1, Lio/sentry/b2;

    invoke-virtual {p0, p1}, Lio/sentry/b2;->a(Lio/sentry/b2;)I

    move-result p1

    return p1
.end method

.method public abstract d()J
.end method
