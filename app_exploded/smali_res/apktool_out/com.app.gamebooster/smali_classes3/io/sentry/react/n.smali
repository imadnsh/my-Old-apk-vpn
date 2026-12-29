.class public final synthetic Lio/sentry/react/n;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/function/Predicate;


# virtual methods
.method public final test(Ljava/lang/Object;)Z
    .locals 1

    check-cast p1, Lio/sentry/x0;

    instance-of v0, p1, Lio/sentry/UncaughtExceptionHandlerIntegration;

    if-nez v0, :cond_1

    instance-of v0, p1, Lio/sentry/android/core/AnrIntegration;

    if-nez v0, :cond_1

    instance-of p1, p1, Lio/sentry/android/core/NdkIntegration;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method
