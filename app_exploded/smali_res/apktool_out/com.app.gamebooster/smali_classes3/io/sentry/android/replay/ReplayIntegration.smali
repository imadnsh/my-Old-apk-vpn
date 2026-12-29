.class public final Lio/sentry/android/replay/ReplayIntegration;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/x0;
.implements Ljava/io/Closeable;
.implements Lio/sentry/A1;
.implements Lio/sentry/T;
.implements Lio/sentry/transport/o;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u0003:\u0004\u0007\u0008\u0008\t\u00a8\u0006\n"
    }
    d2 = {
        "Lio/sentry/android/replay/ReplayIntegration;",
        "Lio/sentry/x0;",
        "Ljava/io/Closeable;",
        "",
        "Lio/sentry/A1;",
        "Lio/sentry/T;",
        "Lio/sentry/transport/o;",
        "io/sentry/android/replay/l",
        "io/sentry/N",
        "io/sentry/android/replay/m",
        "sentry-android-replay_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x9,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final synthetic p:I


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lio/sentry/transport/d;

.field public c:Lio/sentry/S;

.field public d:Lio/sentry/android/core/SentryAndroidOptions;

.field public e:Lio/sentry/M1;

.field public f:Lio/sentry/android/replay/E;

.field public g:Lio/sentry/android/replay/gestures/b;

.field public final h:Ljava/lang/ThreadLocal;

.field public final i:Lv42;

.field public final j:Lv42;

.field public final k:Lv42;

.field public final l:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public m:Lio/sentry/z1;

.field public final n:Lio/sentry/W1;

.field public final o:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lio/sentry/r2;->d()Lio/sentry/r2;

    move-result-object v0

    const-string v1, "maven:io.sentry:sentry-android-replay"

    const-string v2, "8.55.0"

    invoke-virtual {v0, v1, v2}, Lio/sentry/r2;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 6

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->a:Landroid/content/Context;

    sget-object p1, Lio/sentry/transport/d;->a:Lio/sentry/transport/d;

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->b:Lio/sentry/transport/d;

    sget-object p1, Lio/sentry/S;->UNKNOWN:Lio/sentry/S;

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->c:Lio/sentry/S;

    new-instance p1, Ljava/lang/ThreadLocal;

    invoke-direct {p1}, Ljava/lang/ThreadLocal;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->h:Ljava/lang/ThreadLocal;

    sget-object p1, Lio/sentry/android/replay/a;->k:Lio/sentry/android/replay/a;

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->i:Lv42;

    new-instance p1, Lio/sentry/android/replay/q;

    const/4 v0, 0x1

    invoke-direct {p1, p0, v0}, Lio/sentry/android/replay/q;-><init>(Lio/sentry/android/replay/ReplayIntegration;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->j:Lv42;

    new-instance p1, Lio/sentry/android/replay/q;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, Lio/sentry/android/replay/q;-><init>(Lio/sentry/android/replay/ReplayIntegration;I)V

    invoke-static {p1}, Ls81;->U(Lte0;)Lv42;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->k:Lv42;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    sget-object p1, Lio/sentry/a1;->a:Lio/sentry/a1;

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->m:Lio/sentry/z1;

    new-instance p1, Lio/sentry/W1;

    const/4 v0, 0x7

    invoke-direct {p1, v0}, Lio/sentry/W1;-><init>(I)V

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Lio/sentry/android/replay/m;

    sget-object v3, Lio/sentry/android/replay/t;->INITIAL:Lio/sentry/android/replay/t;

    sget-object v4, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    const-string v1, "EMPTY_ID"

    invoke-static {v4, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-wide/16 v1, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v0 .. v5}, Lio/sentry/android/replay/m;-><init>(JLio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;)V

    invoke-direct {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    return-void
.end method

.method public static final M(Lio/sentry/android/replay/ReplayIntegration;)V
    .locals 11

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object v1, v0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    sget-object v2, Lio/sentry/android/replay/t;->RESUMED:Lio/sentry/android/replay/t;

    invoke-static {v1, v2}, Lio/sentry/config/a;->G(Lio/sentry/android/replay/t;Lio/sentry/android/replay/t;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->c:Lio/sentry/S;

    sget-object v3, Lio/sentry/S;->DISCONNECTED:Lio/sentry/S;

    if-eq v1, v3, :cond_8

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lio/sentry/M1;->f()Lio/sentry/transport/p;

    move-result-object v1

    if-eqz v1, :cond_1

    sget-object v4, Lio/sentry/p;->All:Lio/sentry/p;

    invoke-virtual {v1, v4}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v1

    if-ne v1, v3, :cond_1

    goto/16 :goto_0

    :cond_1
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lio/sentry/M1;->f()Lio/sentry/transport/p;

    move-result-object v1

    if-eqz v1, :cond_2

    sget-object v4, Lio/sentry/p;->Replay:Lio/sentry/p;

    invoke-virtual {v1, v4}, Lio/sentry/transport/p;->e(Lio/sentry/p;)Z

    move-result v1

    if-ne v1, v3, :cond_2

    goto/16 :goto_0

    :cond_2
    iget-object v1, v0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    if-eqz v1, :cond_3

    check-cast v1, Lio/sentry/android/replay/capture/c;

    new-instance v4, Ljava/util/Date;

    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    iget-object v5, v1, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v6, Lio/sentry/android/replay/util/f;

    new-instance v7, Lio/sentry/android/core/J0;

    const/4 v8, 0x7

    invoke-direct {v7, v8, v1, v4}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const-string v1, "CaptureStrategy.resume"

    invoke-direct {v6, v7, v1}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-interface {v5, v6}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    :cond_3
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v1, :cond_7

    iget-object v1, v1, Lio/sentry/android/replay/E;->m:LRu2;

    if-eqz v1, :cond_7

    iget-object v4, v1, LRu2;->c:Ljava/lang/Object;

    check-cast v4, Lio/sentry/W1;

    iget-object v5, v1, LRu2;->b:Ljava/lang/Object;

    check-cast v5, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v5}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v6

    iget-boolean v6, v6, Lio/sentry/Y2;->o:Z

    const/4 v7, 0x0

    if-eqz v6, :cond_4

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    sget-object v8, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v9, "Resuming the capture runnable."

    new-array v10, v7, [Ljava/lang/Object;

    invoke-interface {v6, v8, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_4
    iget-object v6, v1, LRu2;->d:Ljava/lang/Object;

    check-cast v6, Lio/sentry/android/replay/x;

    if-eqz v6, :cond_6

    iget-object v8, v6, Lio/sentry/android/replay/x;->b:Ljava/lang/ref/WeakReference;

    if-eqz v8, :cond_5

    invoke-virtual {v8}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/view/View;

    if-eqz v8, :cond_5

    invoke-static {v8, v6}, Lio/sentry/config/a;->a(Landroid/view/View;Landroid/view/ViewTreeObserver$OnDrawListener;)V

    :cond_5
    iget-object v6, v6, Lio/sentry/android/replay/x;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v6, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    :cond_6
    iget-object v6, v1, LRu2;->f:Ljava/lang/Object;

    check-cast v6, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v6, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    iget-object v3, v4, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v3, Landroid/os/Handler;

    invoke-virtual {v3, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-virtual {v4, v1}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    move-result v1

    if-nez v1, :cond_7

    invoke-virtual {v5}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Failed to post the capture runnable, main looper is not ready."

    new-array v5, v7, [Ljava/lang/Object;

    invoke-interface {v1, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_7
    iget-object p0, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    const/16 v1, 0xd

    const/4 v3, 0x0

    invoke-static {v0, v2, v3, v3, v1}, Lio/sentry/android/replay/m;->a(Lio/sentry/android/replay/m;Lio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;I)Lio/sentry/android/replay/m;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_8
    :goto_0
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/r;

    const/4 v1, 0x1

    invoke-direct {v0, p0, v1}, Lio/sentry/android/replay/r;-><init>(Lio/sentry/android/replay/ReplayIntegration;I)V

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {v1, v0}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final C(Ljava/lang/Boolean;)Lio/sentry/protocol/w;
    .locals 9

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    const-string v2, "EMPTY_ID"

    if-eqz v1, :cond_9

    invoke-virtual {v0}, Lio/sentry/android/replay/m;->b()Z

    move-result v1

    iget-object v3, v0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    iget-object v4, v0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    if-nez v1, :cond_0

    goto/16 :goto_0

    :cond_0
    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-static {v4, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    const/4 v6, 0x0

    const-string v7, "options"

    const/4 v8, 0x0

    if-eqz v5, :cond_2

    iget-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Replay id is not set, not capturing for event"

    new-array v4, v6, [Ljava/lang/Object;

    invoke-interface {p1, v0, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1

    :cond_1
    invoke-static {v7}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_2
    instance-of v5, v3, Lio/sentry/android/replay/capture/e;

    if-eqz v5, :cond_5

    iget-object v5, p0, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v5, :cond_4

    invoke-virtual {v5}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v5

    iget-object v5, v5, Lio/sentry/Y2;->g:Ljava/lang/Double;

    invoke-virtual {p0, v5}, Lio/sentry/android/replay/ReplayIntegration;->k0(Ljava/lang/Double;)Z

    move-result v5

    if-nez v5, :cond_5

    iget-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz p1, :cond_3

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->INFO:Lio/sentry/t2;

    const-string v3, "Replay wasn\'t sampled by onErrorSampleRate, not capturing for event"

    new-array v4, v6, [Ljava/lang/Object;

    invoke-interface {p1, v0, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v1

    :cond_3
    invoke-static {v7}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_4
    invoke-static {v7}, Lbz0;->d0(Ljava/lang/String;)V

    throw v8

    :cond_5
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    if-eqz v1, :cond_6

    new-instance v1, Lcl2;

    const/16 v2, 0x18

    invoke-direct {v1, v0, v2}, Lcl2;-><init>(Ljava/lang/Object;I)V

    invoke-static {v8, v1}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    :cond_6
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    if-eqz v3, :cond_7

    const/4 p1, 0x1

    sget-object v0, Lio/sentry/android/replay/b;->l:Lio/sentry/android/replay/b;

    invoke-interface {v3, v0, p1}, Lio/sentry/android/replay/capture/k;->c(Lkotlin/jvm/functions/Function1;Z)V

    :cond_7
    return-object v4

    :cond_8
    new-instance p1, Lio/sentry/android/replay/p;

    const/4 v1, 0x0

    invoke-direct {p1, p0, v0, v1}, Lio/sentry/android/replay/p;-><init>(Lio/sentry/android/replay/ReplayIntegration;Ljava/lang/Object;I)V

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {v0, p1}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    return-object v4

    :cond_9
    :goto_0
    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final D(Lio/sentry/protocol/w;)V
    .locals 4

    const-string v0, "traceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lio/sentry/android/replay/m;->b()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, v0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    if-eqz v0, :cond_2

    check-cast v0, Lio/sentry/android/replay/capture/c;

    sget-object v1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {p1, v1}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, v0, Lio/sentry/android/replay/capture/c;->r:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lio/sentry/android/replay/capture/c;->s:Ljava/util/LinkedHashSet;

    invoke-interface {v2}, Ljava/util/Set;->size()I

    move-result v2

    const/16 v3, 0x64

    if-ge v2, v3, :cond_1

    iget-object v0, v0, Lio/sentry/android/replay/capture/c;->s:Ljava/util/LinkedHashSet;

    invoke-virtual {p1}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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

    throw p1

    :cond_2
    :goto_2
    return-void
.end method

.method public final G(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 7

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    sget-object v0, Lio/sentry/M1;->a:Lio/sentry/M1;

    iput-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    new-instance v1, Lio/sentry/android/replay/E;

    iget-object v2, p0, Lio/sentry/android/replay/ReplayIntegration;->j:Lv42;

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v2

    move-object v6, v2

    check-cast v6, Lio/sentry/android/replay/util/e;

    iget-object v5, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    move-object v4, p0

    move-object v3, p0

    move-object v2, p1

    invoke-direct/range {v1 .. v6}, Lio/sentry/android/replay/E;-><init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/replay/ReplayIntegration;Lio/sentry/android/replay/ReplayIntegration;Lio/sentry/W1;Lio/sentry/android/replay/util/e;)V

    iput-object v1, v3, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    new-instance p1, Lio/sentry/android/replay/gestures/b;

    invoke-direct {p1, v2, p0}, Lio/sentry/android/replay/gestures/b;-><init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/replay/ReplayIntegration;)V

    iput-object p1, v3, Lio/sentry/android/replay/ReplayIntegration;->g:Lio/sentry/android/replay/gestures/b;

    iget-object p1, v3, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {v2}, Lio/sentry/U2;->getConnectionStatusProvider()Lio/sentry/U;

    move-result-object p1

    invoke-interface {p1, p0}, Lio/sentry/U;->X(Lio/sentry/T;)Z

    invoke-virtual {v0}, Lio/sentry/M1;->f()Lio/sentry/transport/p;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p1, Lio/sentry/transport/p;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    const-string p1, "Replay"

    invoke-static {p1}, Lio/sentry/util/b;->a(Ljava/lang/String;)V

    iget-object p1, v3, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v0, 0x0

    const-string v1, "options"

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object p1

    const-string v2, "getExecutorService(...)"

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v3, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v2, :cond_1

    new-instance v0, Lio/sentry/android/core/t;

    const/16 v1, 0xb

    invoke-direct {v0, p0, v1}, Lio/sentry/android/core/t;-><init>(Ljava/lang/Object;I)V

    :try_start_0
    new-instance v1, Lio/sentry/android/core/J0;

    const/16 v4, 0x9

    invoke-direct {v1, v4, v0, v2}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {p1, v1}, Lio/sentry/l0;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "Failed to submit task ReplayIntegration.finalize_previous_replay to executor"

    invoke-interface {v0, v1, v2, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_1
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0

    :cond_2
    invoke-static {v1}, Lbz0;->d0(Ljava/lang/String;)V

    throw v0
.end method

.method public final H(Ljava/lang/String;)V
    .locals 4

    const-string v0, "segmentName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {v0}, Lio/sentry/android/replay/m;->b()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_2

    :cond_0
    iget-object v0, v0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    if-eqz v0, :cond_2

    check-cast v0, Lio/sentry/android/replay/capture/c;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_2

    iget-object v1, v0, Lio/sentry/android/replay/capture/c;->r:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, v0, Lio/sentry/android/replay/capture/c;->t:Ljava/util/LinkedHashSet;

    invoke-interface {v2}, Ljava/util/Set;->size()I

    move-result v2

    const/16 v3, 0x64

    if-ge v2, v3, :cond_1

    iget-object v0, v0, Lio/sentry/android/replay/capture/c;->t:Ljava/util/LinkedHashSet;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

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

    throw p1

    :cond_2
    :goto_2
    return-void
.end method

.method public final I()Lio/sentry/z1;
    .locals 1

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->m:Lio/sentry/z1;

    return-object v0
.end method

.method public final Q(Ljava/lang/String;)V
    .locals 7

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    new-instance v1, Ljava/io/File;

    invoke-direct {v1, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_2

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_2

    aget-object v4, v0, v3

    invoke-virtual {v4}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v6, "replay_"

    invoke-static {v5, v6, v2}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-virtual {p0}, Lio/sentry/android/replay/ReplayIntegration;->p()Lio/sentry/protocol/w;

    move-result-object v6

    invoke-virtual {v6}, Lio/sentry/protocol/w;->a()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v6

    if-nez v6, :cond_1

    invoke-static {p1}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_0

    invoke-static {v5, p1, v2}, Lx12;->y0(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Z)Z

    move-result v5

    if-nez v5, :cond_1

    :cond_0
    invoke-static {v4}, Lio/sentry/util/b;->g(Ljava/io/File;)Z

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_2
    return-void

    :cond_3
    const-string p1, "options"

    invoke-static {p1}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final c(Z)V
    .locals 2

    new-instance v0, Lx4;

    const/4 v1, 0x4

    invoke-direct {v0, p0, p1, v1}, Lx4;-><init>(Ljava/lang/Object;ZI)V

    iget-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {p1, v0}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final close()V
    .locals 6

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v1, 0x0

    const-string v2, "options"

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lio/sentry/U2;->getThreadChecker()Lio/sentry/util/thread/a;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/util/thread/a;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lio/sentry/android/replay/ReplayIntegration;->g0()V

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lio/sentry/android/replay/ReplayIntegration;->l0(Z)V

    return-void

    :cond_1
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    const/4 v3, 0x1

    invoke-direct {v0, v3}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    new-instance v4, Lio/sentry/android/core/J0;

    const/4 v5, 0x6

    invoke-direct {v4, v5, p0, v0}, Lio/sentry/android/core/J0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v5, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {v5, v4}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    move-result v4

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    :try_start_0
    iget-object v4, p0, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v4, :cond_4

    invoke-virtual {v4}, Lio/sentry/U2;->getShutdownTimeoutMillis()J

    move-result-wide v1

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v1, v2, v4}, Ljava/util/concurrent/CountDownLatch;->await(JLjava/util/concurrent/TimeUnit;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p0, v3}, Lio/sentry/android/replay/ReplayIntegration;->l0(Z)V

    :cond_3
    :goto_0
    return-void

    :cond_4
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    return-void

    :cond_5
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1
.end method

.method public final e(Lio/sentry/S;)V
    .locals 2

    const-string v0, "status"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lio/sentry/android/replay/p;

    const/4 v1, 0x1

    invoke-direct {v0, p0, p1, v1}, Lio/sentry/android/replay/p;-><init>(Lio/sentry/android/replay/ReplayIntegration;Ljava/lang/Object;I)V

    iget-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {p1, v0}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final g()V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/r;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lio/sentry/android/replay/r;-><init>(Lio/sentry/android/replay/ReplayIntegration;I)V

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {v1, v0}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final g0()V
    .locals 5

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/replay/m;

    iget-object v1, v1, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    sget-object v2, Lio/sentry/android/replay/t;->CLOSED:Lio/sentry/android/replay/t;

    invoke-static {v1, v2}, Lio/sentry/config/a;->G(Lio/sentry/android/replay/t;Lio/sentry/android/replay/t;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v3, 0x0

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lio/sentry/U2;->getConnectionStatusProvider()Lio/sentry/U;

    move-result-object v1

    invoke-interface {v1, p0}, Lio/sentry/U;->d0(Lio/sentry/T;)V

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Lio/sentry/M1;->f()Lio/sentry/transport/p;

    move-result-object v1

    if-eqz v1, :cond_1

    iget-object v1, v1, Lio/sentry/transport/p;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1, p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    :cond_1
    const/4 v1, 0x1

    invoke-virtual {p0, v1}, Lio/sentry/android/replay/ReplayIntegration;->m0(Z)V

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lio/sentry/android/replay/E;->close()V

    :cond_2
    iput-object v3, p0, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->i:Lv42;

    invoke-virtual {v1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/replay/v;

    invoke-virtual {v1}, Lio/sentry/android/replay/v;->close()V

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    const-string v4, "get(...)"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Lio/sentry/android/replay/m;

    const/16 v4, 0xd

    invoke-static {v1, v2, v3, v3, v4}, Lio/sentry/android/replay/m;->a(Lio/sentry/android/replay/m;Lio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;I)Lio/sentry/android/replay/m;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    return-void

    :cond_3
    const-string v0, "options"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3
.end method

.method public final h(Lio/sentry/android/replay/c;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->m:Lio/sentry/z1;

    return-void
.end method

.method public final h0(Landroid/graphics/Bitmap;)V
    .locals 4

    const-string v0, "bitmap"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LYE1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    if-eqz v1, :cond_0

    new-instance v1, Lio/sentry/android/replay/k;

    const/4 v2, 0x0

    invoke-direct {v1, v0, v2}, Lio/sentry/android/replay/k;-><init>(LYE1;I)V

    const/4 v2, 0x0

    invoke-static {v2, v1}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    :cond_0
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/replay/m;

    iget-object v1, v1, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    if-eqz v1, :cond_1

    new-instance v2, Ld3;

    const/4 v3, 0x5

    invoke-direct {v2, p0, p1, v0, v3}, Ld3;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v1, v2}, Lio/sentry/android/replay/capture/k;->b(Ld3;)V

    :cond_1
    new-instance p1, Lio/sentry/android/replay/r;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, Lio/sentry/android/replay/r;-><init>(Lio/sentry/android/replay/ReplayIntegration;I)V

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {v0, p1}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final i(Lio/sentry/transport/p;)V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/p;

    const/4 v1, 0x2

    invoke-direct {v0, p0, p1, v1}, Lio/sentry/android/replay/p;-><init>(Lio/sentry/android/replay/ReplayIntegration;Ljava/lang/Object;I)V

    iget-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {p1, v0}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final i0(II)V
    .locals 17

    move-object/from16 v1, p0

    iget-object v0, v1, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_11

    iget-object v0, v1, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    invoke-virtual {v0}, Lio/sentry/android/replay/m;->b()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_c

    :cond_0
    iget-object v0, v1, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    const-string v2, "options"

    const/4 v3, 0x0

    if-eqz v0, :cond_10

    invoke-virtual {v0}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v0

    iget-boolean v0, v0, Lio/sentry/Y2;->m:Z

    if-eqz v0, :cond_11

    iget-object v0, v1, Lio/sentry/android/replay/ReplayIntegration;->a:Landroid/content/Context;

    iget-object v4, v1, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v4, :cond_f

    invoke-virtual {v4}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v2

    const-string v4, "getSessionReplay(...)"

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "context"

    invoke-static {v0, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v4, p2

    int-to-float v4, v4

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v5

    iget v5, v5, Landroid/util/DisplayMetrics;->density:F

    div-float v5, v4, v5

    iget-object v6, v2, Lio/sentry/Y2;->h:Lio/sentry/X2;

    iget v7, v6, Lio/sentry/X2;->sizeScale:F

    mul-float/2addr v5, v7

    invoke-static {v5}, Lfk0;->l0(F)I

    move-result v5

    rem-int/lit8 v7, v5, 0x10

    const/16 v8, 0x8

    const/16 v9, 0x10

    if-gt v7, v8, :cond_1

    sub-int/2addr v5, v7

    invoke-static {v9, v5}, Ljava/lang/Math;->max(II)I

    move-result v5

    :goto_0
    move v12, v5

    move/from16 v5, p1

    goto :goto_1

    :cond_1
    rsub-int/lit8 v7, v7, 0x10

    add-int/2addr v5, v7

    goto :goto_0

    :goto_1
    int-to-float v5, v5

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    div-float v0, v5, v0

    iget v7, v6, Lio/sentry/X2;->sizeScale:F

    mul-float/2addr v0, v7

    invoke-static {v0}, Lfk0;->l0(F)I

    move-result v0

    rem-int/lit8 v7, v0, 0x10

    if-gt v7, v8, :cond_2

    sub-int/2addr v0, v7

    invoke-static {v9, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    :goto_2
    move v11, v0

    goto :goto_3

    :cond_2
    sub-int/2addr v9, v7

    add-int/2addr v0, v9

    goto :goto_2

    :goto_3
    new-instance v10, Lio/sentry/android/replay/y;

    int-to-float v0, v11

    div-float v13, v0, v5

    int-to-float v0, v12

    div-float v14, v0, v4

    iget v15, v2, Lio/sentry/Y2;->i:I

    iget v0, v6, Lio/sentry/X2;->bitRate:I

    move/from16 v16, v0

    invoke-direct/range {v10 .. v16}, Lio/sentry/android/replay/y;-><init>(IIFFII)V

    iget-object v0, v1, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-object v2, v1, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-eqz v2, :cond_11

    invoke-virtual {v0}, Lio/sentry/android/replay/m;->b()Z

    move-result v2

    if-nez v2, :cond_3

    goto/16 :goto_c

    :cond_3
    iget-object v2, v0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    if-eqz v2, :cond_4

    invoke-interface {v2, v10}, Lio/sentry/android/replay/capture/k;->a(Lio/sentry/android/replay/y;)V

    :cond_4
    iget-object v2, v1, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v2, :cond_e

    iget-object v4, v2, Lio/sentry/android/replay/E;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v4

    if-nez v4, :cond_5

    goto/16 :goto_b

    :cond_5
    iget-object v4, v2, Lio/sentry/android/replay/E;->m:LRu2;

    if-nez v4, :cond_7

    iget-object v4, v2, Lio/sentry/android/replay/E;->k:Lio/sentry/util/a;

    invoke-virtual {v4}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v5, v2, Lio/sentry/android/replay/E;->m:LRu2;

    if-nez v5, :cond_6

    new-instance v5, LRu2;

    iget-object v6, v2, Lio/sentry/android/replay/E;->a:Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v7, v2, Lio/sentry/android/replay/E;->d:Lio/sentry/W1;

    invoke-direct {v5, v6, v7}, LRu2;-><init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/W1;)V

    iput-object v5, v2, Lio/sentry/android/replay/E;->m:LRu2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v0

    move-object v2, v0

    goto :goto_5

    :cond_6
    :goto_4
    invoke-static {v4, v3}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    goto :goto_6

    :goto_5
    :try_start_1
    throw v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    invoke-static {v4, v2}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_7
    :goto_6
    iget-object v4, v2, Lio/sentry/android/replay/E;->m:LRu2;

    if-nez v4, :cond_8

    goto :goto_7

    :cond_8
    iput-object v10, v4, LRu2;->e:Ljava/lang/Object;

    :goto_7
    iget-object v4, v2, Lio/sentry/android/replay/E;->m:LRu2;

    if-nez v4, :cond_9

    goto :goto_8

    :cond_9
    new-instance v5, Lio/sentry/android/replay/x;

    iget-object v6, v2, Lio/sentry/android/replay/E;->a:Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v7, v2, Lio/sentry/android/replay/E;->b:Lio/sentry/android/replay/ReplayIntegration;

    invoke-direct {v5, v6, v7, v10, v2}, Lio/sentry/android/replay/x;-><init>(Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/replay/ReplayIntegration;Lio/sentry/android/replay/y;Lio/sentry/android/replay/E;)V

    iput-object v5, v4, LRu2;->d:Ljava/lang/Object;

    :goto_8
    iget-object v4, v2, Lio/sentry/android/replay/E;->g:Ljava/util/ArrayList;

    invoke-static {v4}, Ltz;->b1(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/ref/WeakReference;

    if-eqz v4, :cond_a

    invoke-virtual {v4}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/view/View;

    :cond_a
    if-eqz v3, :cond_b

    iget-object v4, v2, Lio/sentry/android/replay/E;->m:LRu2;

    if-eqz v4, :cond_b

    iget-object v4, v4, LRu2;->d:Ljava/lang/Object;

    check-cast v4, Lio/sentry/android/replay/x;

    if-eqz v4, :cond_b

    invoke-virtual {v4, v3}, Lio/sentry/android/replay/x;->a(Landroid/view/View;)V

    :cond_b
    iget-object v3, v2, Lio/sentry/android/replay/E;->d:Lio/sentry/W1;

    iget-object v4, v2, Lio/sentry/android/replay/E;->m:LRu2;

    iget-object v3, v3, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v3, Landroid/os/Handler;

    if-nez v4, :cond_c

    goto :goto_9

    :cond_c
    invoke-virtual {v3, v4}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    :goto_9
    iget-object v3, v2, Lio/sentry/android/replay/E;->d:Lio/sentry/W1;

    iget-object v4, v2, Lio/sentry/android/replay/E;->m:LRu2;

    iget-object v3, v3, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v3, Landroid/os/Handler;

    const/4 v5, 0x0

    if-nez v4, :cond_d

    move v3, v5

    goto :goto_a

    :cond_d
    const-wide/16 v6, 0x64

    invoke-virtual {v3, v4, v6, v7}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    move-result v3

    :goto_a
    if-nez v3, :cond_e

    iget-object v2, v2, Lio/sentry/android/replay/E;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v4, "Failed to post the capture runnable, main looper is shutting down."

    new-array v5, v5, [Ljava/lang/Object;

    invoke-interface {v2, v3, v4, v5}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_e
    :goto_b
    iget-object v0, v0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    sget-object v2, Lio/sentry/android/replay/t;->PAUSED:Lio/sentry/android/replay/t;

    if-ne v0, v2, :cond_11

    iget-object v0, v1, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Lio/sentry/android/replay/E;->h()V

    return-void

    :cond_f
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_10
    invoke-static {v2}, Lbz0;->d0(Ljava/lang/String;)V

    throw v3

    :cond_11
    :goto_c
    return-void
.end method

.method public final j0()V
    .locals 5

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/replay/m;

    iget-object v2, p0, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, v1, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    sget-object v3, Lio/sentry/android/replay/t;->PAUSED:Lio/sentry/android/replay/t;

    invoke-static {v2, v3}, Lio/sentry/config/a;->G(Lio/sentry/android/replay/t;Lio/sentry/android/replay/t;)Z

    move-result v2

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Lio/sentry/android/replay/E;->h()V

    :cond_1
    iget-object v2, v1, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    if-eqz v2, :cond_2

    invoke-interface {v2}, Lio/sentry/android/replay/capture/k;->pause()V

    :cond_2
    const/16 v2, 0xd

    const/4 v4, 0x0

    invoke-static {v1, v3, v4, v4, v2}, Lio/sentry/android/replay/m;->a(Lio/sentry/android/replay/m;Lio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;I)Lio/sentry/android/replay/m;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_3
    :goto_0
    return-void
.end method

.method public final k0(Ljava/lang/Double;)Z
    .locals 4

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->h:Ljava/lang/ThreadLocal;

    invoke-virtual {v0}, Ljava/lang/ThreadLocal;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/util/l;

    if-nez v1, :cond_0

    new-instance v1, Lio/sentry/util/l;

    invoke-direct {v1}, Lio/sentry/util/l;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/ThreadLocal;->set(Ljava/lang/Object;)V

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-virtual {v1}, Lio/sentry/util/l;->c()D

    move-result-wide v0

    cmpg-double p1, v2, v0

    if-ltz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final l0(Z)V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->j:Lv42;

    invoke-virtual {v0}, Lv42;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_2

    if-eqz p1, :cond_0

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->j:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/util/e;

    invoke-virtual {v0}, Lio/sentry/android/replay/util/e;->shutdown()V

    goto :goto_2

    :cond_0
    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->j:Lv42;

    invoke-virtual {v0}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/util/e;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, Lio/sentry/android/replay/util/e;->a:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, v0, Lio/sentry/android/replay/util/e;->a:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->shutdown()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0

    throw p1

    :cond_2
    :goto_2
    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->k:Lv42;

    invoke-virtual {v0}, Lv42;->isInitialized()Z

    move-result v0

    if-eqz v0, :cond_5

    if-eqz p1, :cond_3

    iget-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->k:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/android/replay/util/e;

    invoke-virtual {p1}, Lio/sentry/android/replay/util/e;->shutdown()V

    return-void

    :cond_3
    iget-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->k:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/android/replay/util/e;

    monitor-enter p1

    :try_start_1
    iget-object v0, p1, Lio/sentry/android/replay/util/e;->a:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->isShutdown()Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p1, Lio/sentry/android/replay/util/e;->a:Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdown()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_4

    :cond_4
    :goto_3
    monitor-exit p1

    return-void

    :goto_4
    monitor-exit p1

    throw v0

    :cond_5
    return-void
.end method

.method public final m0(Z)V
    .locals 7

    iget-object p1, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->l:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object v1, v0, Lio/sentry/android/replay/m;->b:Lio/sentry/android/replay/t;

    sget-object v2, Lio/sentry/android/replay/t;->STOPPED:Lio/sentry/android/replay/t;

    invoke-static {v1, v2}, Lio/sentry/config/a;->G(Lio/sentry/android/replay/t;Lio/sentry/android/replay/t;)Z

    move-result v1

    if-nez v1, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    iget-object v2, p0, Lio/sentry/android/replay/ReplayIntegration;->i:Lv42;

    if-eqz v1, :cond_1

    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/replay/v;

    iget-object v1, v1, Lio/sentry/android/replay/v;->c:Lio/sentry/android/core/G;

    iget-object v3, p0, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    const-string v4, "null cannot be cast to non-null type io.sentry.android.replay.OnRootViewsChangedListener"

    invoke-static {v3, v4}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Lio/sentry/android/core/G;->remove(Ljava/lang/Object;)Z

    :cond_1
    invoke-virtual {v2}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/replay/v;

    iget-object v1, v1, Lio/sentry/android/replay/v;->c:Lio/sentry/android/core/G;

    iget-object v2, p0, Lio/sentry/android/replay/ReplayIntegration;->g:Lio/sentry/android/replay/gestures/b;

    invoke-virtual {v1, v2}, Lio/sentry/android/core/G;->remove(Ljava/lang/Object;)Z

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Lio/sentry/android/replay/E;->i()V

    :cond_2
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->f:Lio/sentry/android/replay/E;

    if-eqz v1, :cond_3

    invoke-virtual {v1}, Lio/sentry/android/replay/E;->p()V

    :cond_3
    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->g:Lio/sentry/android/replay/gestures/b;

    const/4 v2, 0x0

    if-eqz v1, :cond_6

    iget-object v3, v1, Lio/sentry/android/replay/gestures/b;->c:Ljava/util/ArrayList;

    iget-object v4, v1, Lio/sentry/android/replay/gestures/b;->d:Lio/sentry/util/a;

    invoke-virtual {v4}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :cond_4
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/ref/WeakReference;

    invoke-virtual {v6}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/view/View;

    if-eqz v6, :cond_4

    invoke-virtual {v1, v6}, Lio/sentry/android/replay/gestures/b;->b(Landroid/view/View;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_5
    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v4, v2}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    goto :goto_2

    :goto_1
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    invoke-static {v4, p1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_6
    :goto_2
    iget-object v1, v0, Lio/sentry/android/replay/m;->d:Lio/sentry/android/replay/capture/k;

    if-eqz v1, :cond_7

    invoke-interface {v1}, Lio/sentry/android/replay/capture/k;->stop()V

    :cond_7
    sget-object v1, Lio/sentry/android/replay/t;->STOPPED:Lio/sentry/android/replay/t;

    sget-object v3, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    const-string v4, "EMPTY_ID"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x1

    invoke-static {v0, v1, v3, v2, v4}, Lio/sentry/android/replay/m;->a(Lio/sentry/android/replay/m;Lio/sentry/android/replay/t;Lio/sentry/protocol/w;Lio/sentry/android/replay/capture/k;I)Lio/sentry/android/replay/m;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_8
    :goto_3
    return-void
.end method

.method public final p()Lio/sentry/protocol/w;
    .locals 1

    iget-object v0, p0, Lio/sentry/android/replay/ReplayIntegration;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/m;

    iget-object v0, v0, Lio/sentry/android/replay/m;->c:Lio/sentry/protocol/w;

    return-object v0
.end method

.method public final stop()V
    .locals 2

    new-instance v0, Lio/sentry/android/replay/r;

    const/4 v1, 0x3

    invoke-direct {v0, p0, v1}, Lio/sentry/android/replay/r;-><init>(Lio/sentry/android/replay/ReplayIntegration;I)V

    iget-object v1, p0, Lio/sentry/android/replay/ReplayIntegration;->n:Lio/sentry/W1;

    invoke-virtual {v1, v0}, Lio/sentry/W1;->p(Ljava/lang/Runnable;)Z

    return-void
.end method
