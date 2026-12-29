.class public final Lio/sentry/android/core/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# static fields
.field public static final e:Lio/sentry/android/core/I;


# instance fields
.field public final a:Lio/sentry/util/a;

.field public volatile b:Lio/sentry/android/core/H;

.field public final c:Lio/sentry/android/core/T;

.field public volatile d:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lio/sentry/android/core/I;

    invoke-direct {v0}, Lio/sentry/android/core/I;-><init>()V

    sput-object v0, Lio/sentry/android/core/I;->e:Lio/sentry/android/core/I;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/I;->a:Lio/sentry/util/a;

    new-instance v0, Lio/sentry/android/core/T;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Lio/sentry/android/core/T;-><init>(I)V

    iput-object v0, p0, Lio/sentry/android/core/I;->c:Lio/sentry/android/core/T;

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/android/core/I;->d:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public final c(Lio/sentry/android/core/F;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/I;->a:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    sget-object v1, Lio/sentry/Y0;->a:Lio/sentry/Y0;

    invoke-virtual {p0, v1}, Lio/sentry/android/core/I;->g(Lio/sentry/ILogger;)V

    iget-object v1, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    iget-object v1, v1, Lio/sentry/android/core/H;->a:Lio/sentry/android/core/G;

    invoke-virtual {v1, p1}, Lio/sentry/android/core/G;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final close()V
    .locals 0

    invoke-virtual {p0}, Lio/sentry/android/core/I;->i()V

    return-void
.end method

.method public final e(Lio/sentry/ILogger;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    if-eqz v0, :cond_0

    :try_start_0
    sget-object v1, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    iget-object v1, v1, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    invoke-virtual {v1, v0}, LZN0;->a(LWN0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    const/4 v1, 0x0

    iput-object v1, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "AppState failed to get Lifecycle and could not install lifecycle observer."

    invoke-interface {p1, v1, v2, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method public final g(Lio/sentry/ILogger;)V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    :try_start_0
    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    new-instance v0, Lio/sentry/android/core/H;

    invoke-direct {v0, p0}, Lio/sentry/android/core/H;-><init>(Lio/sentry/android/core/I;)V

    iput-object v0, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    sget-object v0, Lio/sentry/android/core/internal/util/e;->a:Lio/sentry/android/core/internal/util/e;

    invoke-virtual {v0}, Lio/sentry/android/core/internal/util/e;->a()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, Lio/sentry/android/core/I;->e(Lio/sentry/ILogger;)V

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lio/sentry/android/core/I;->c:Lio/sentry/android/core/T;

    new-instance v1, Lhr2;

    const/16 v2, 0x1b

    invoke-direct {v1, v2, p0, p1}, Lhr2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v0, v0, Lio/sentry/android/core/T;->a:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_0
    sget-object v1, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v2, "AppState could not register lifecycle observer"

    invoke-interface {p1, v1, v2, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1

    :catch_0
    sget-object v0, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const/4 v1, 0x0

    new-array v1, v1, [Ljava/lang/Object;

    const-string v2, "androidx.lifecycle is not available, some features might not be properly working,e.g. Session Tracking, Network and System Events breadcrumbs, etc."

    invoke-interface {p1, v0, v2, v1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method public final h(Lio/sentry/android/core/F;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/I;->a:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    if-eqz v1, :cond_0

    iget-object v1, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    iget-object v1, v1, Lio/sentry/android/core/H;->a:Lio/sentry/android/core/G;

    invoke-virtual {v1, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final i()V
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/sentry/android/core/I;->a:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v1, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    iget-object v2, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;

    iget-object v2, v2, Lio/sentry/android/core/H;->a:Lio/sentry/android/core/G;

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->clear()V

    const/4 v2, 0x0

    iput-object v2, p0, Lio/sentry/android/core/I;->b:Lio/sentry/android/core/H;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    sget-object v0, Lio/sentry/android/core/internal/util/e;->a:Lio/sentry/android/core/internal/util/e;

    invoke-virtual {v0}, Lio/sentry/android/core/internal/util/e;->a()Z

    move-result v0

    if-eqz v0, :cond_2

    if-eqz v1, :cond_1

    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    iget-object v0, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    invoke-virtual {v0, v1}, LZN0;->b(LWN0;)V

    :cond_1
    :goto_0
    return-void

    :cond_2
    iget-object v0, p0, Lio/sentry/android/core/I;->c:Lio/sentry/android/core/T;

    new-instance v2, Lio/sentry/android/core/t;

    invoke-direct {v2, p0, v1}, Lio/sentry/android/core/t;-><init>(Lio/sentry/android/core/I;Lio/sentry/android/core/H;)V

    iget-object v0, v0, Lio/sentry/android/core/T;->a:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v0

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_1
    throw v1
.end method
