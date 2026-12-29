.class public final synthetic Lio/sentry/android/core/d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/F1;


# instance fields
.field public final synthetic a:Ljava/lang/Object;

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/android/core/d;->a:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/core/d;->b:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/core/d;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f(Lio/sentry/r0;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/d;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/ActivityLifecycleIntegration;

    iget-object v1, p0, Lio/sentry/android/core/d;->b:Ljava/lang/Object;

    check-cast v1, Lio/sentry/f0;

    iget-object v2, p0, Lio/sentry/android/core/d;->c:Ljava/lang/Object;

    check-cast v2, Lio/sentry/r0;

    if-nez p1, :cond_0

    sget p1, Lio/sentry/android/core/ActivityLifecycleIntegration;->v:I

    invoke-interface {v1, v2}, Lio/sentry/f0;->A(Lio/sentry/r0;)V

    return-void

    :cond_0
    iget-object p1, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-interface {v2}, Lio/sentry/r0;->getName()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "Transaction \'%s\' won\'t be bound to the Scope since there\'s one already in there."

    invoke-interface {p1, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1
    return-void
.end method
