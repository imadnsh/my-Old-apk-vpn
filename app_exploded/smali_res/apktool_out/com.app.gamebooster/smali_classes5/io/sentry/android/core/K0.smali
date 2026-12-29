.class public final Lio/sentry/android/core/K0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# instance fields
.field public final a:Ljava/lang/ref/WeakReference;

.field public final synthetic b:Lio/sentry/android/core/L0;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/L0;Ljava/lang/ref/WeakReference;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/K0;->b:Lio/sentry/android/core/L0;

    iput-object p2, p0, Lio/sentry/android/core/K0;->a:Ljava/lang/ref/WeakReference;

    return-void
.end method


# virtual methods
.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/K0;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_2

    iget-object p1, p0, Lio/sentry/android/core/K0;->b:Lio/sentry/android/core/L0;

    iget-object v0, p1, Lio/sentry/android/core/L0;->e:Lio/sentry/android/core/G0;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lio/sentry/android/core/G0;->a()V

    iput-object v1, p1, Lio/sentry/android/core/L0;->e:Lio/sentry/android/core/G0;

    :cond_0
    iget-object v0, p1, Lio/sentry/android/core/L0;->f:Lio/sentry/android/core/K0;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Landroid/app/Dialog;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lio/sentry/android/core/L0;->a(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    iget-object v2, p1, Lio/sentry/android/core/L0;->f:Lio/sentry/android/core/K0;

    invoke-virtual {v0, v2}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    :cond_1
    iput-object v1, p1, Lio/sentry/android/core/L0;->f:Lio/sentry/android/core/K0;

    :cond_2
    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/android/core/K0;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lio/sentry/android/core/K0;->b:Lio/sentry/android/core/L0;

    iget-object p1, p1, Lio/sentry/android/core/L0;->e:Lio/sentry/android/core/G0;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lio/sentry/android/core/G0;->d()V

    :cond_0
    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 5

    iget-object v0, p0, Lio/sentry/android/core/K0;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v1

    if-ne p1, v1, :cond_0

    iget-object v1, p0, Lio/sentry/android/core/K0;->b:Lio/sentry/android/core/L0;

    iget-object v2, v1, Lio/sentry/android/core/L0;->e:Lio/sentry/android/core/G0;

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v3, Lio/sentry/android/core/g;

    const/4 v4, 0x2

    invoke-direct {v3, v4, v1, v0}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, p1, v3}, Lio/sentry/android/core/G0;->c(Landroid/content/Context;Lio/sentry/android/core/E0;)V

    :cond_0
    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method
