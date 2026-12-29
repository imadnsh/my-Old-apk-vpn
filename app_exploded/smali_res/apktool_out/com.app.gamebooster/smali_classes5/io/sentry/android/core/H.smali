.class public final Lio/sentry/android/core/H;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/DefaultLifecycleObserver;


# instance fields
.field public final a:Lio/sentry/android/core/G;

.field public final synthetic b:Lio/sentry/android/core/I;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/I;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/H;->b:Lio/sentry/android/core/I;

    new-instance p1, Lio/sentry/android/core/G;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lio/sentry/android/core/G;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, Lio/sentry/android/core/H;->a:Lio/sentry/android/core/G;

    return-void
.end method


# virtual methods
.method public final onStart(LXN0;)V
    .locals 1

    iget-object p1, p0, Lio/sentry/android/core/H;->b:Lio/sentry/android/core/I;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, p1, Lio/sentry/android/core/I;->d:Ljava/lang/Boolean;

    iget-object p1, p0, Lio/sentry/android/core/H;->a:Lio/sentry/android/core/G;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/core/F;

    invoke-interface {v0}, Lio/sentry/android/core/F;->e()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onStop(LXN0;)V
    .locals 1

    iget-object p1, p0, Lio/sentry/android/core/H;->b:Lio/sentry/android/core/I;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p1, Lio/sentry/android/core/I;->d:Ljava/lang/Boolean;

    iget-object p1, p0, Lio/sentry/android/core/H;->a:Lio/sentry/android/core/G;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/core/F;

    invoke-interface {v0}, Lio/sentry/android/core/F;->g()V

    goto :goto_0

    :cond_0
    return-void
.end method
