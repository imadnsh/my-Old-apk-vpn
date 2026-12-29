.class public final Lio/sentry/android/core/ActivityLifecycleIntegration;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/x0;
.implements Ljava/io/Closeable;
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# static fields
.field public static final u:J

.field public static final synthetic v:I


# instance fields
.field public final a:Landroid/app/Application;

.field public final b:Lio/sentry/android/core/T;

.field public c:Lio/sentry/M1;

.field public d:Lio/sentry/android/core/SentryAndroidOptions;

.field public e:Z

.field public f:Z

.field public final g:Z

.field public h:Z

.field public i:Lio/sentry/K;

.field public j:Lio/sentry/p0;

.field public k:Lio/sentry/r0;

.field public final l:Ljava/util/WeakHashMap;

.field public final m:Ljava/util/WeakHashMap;

.field public final n:Ljava/util/WeakHashMap;

.field public o:Lio/sentry/b2;

.field public p:Ljava/util/concurrent/Future;

.field public final q:Ljava/util/WeakHashMap;

.field public final r:LOk;

.field public final s:Lio/sentry/util/a;

.field public final t:Lio/sentry/util/a;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v0

    sput-wide v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->u:J

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;Lio/sentry/android/core/T;LOk;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    iput-boolean v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->f:Z

    iput-boolean v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->h:Z

    const/4 v0, 0x0

    iput-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->i:Lio/sentry/K;

    new-instance v1, Ljava/util/WeakHashMap;

    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->l:Ljava/util/WeakHashMap;

    new-instance v1, Ljava/util/WeakHashMap;

    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->m:Ljava/util/WeakHashMap;

    new-instance v1, Ljava/util/WeakHashMap;

    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->n:Ljava/util/WeakHashMap;

    new-instance v1, Lio/sentry/C2;

    const-wide/16 v2, 0x0

    invoke-direct {v1, v2, v3, v2, v3}, Lio/sentry/C2;-><init>(JJ)V

    iput-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->o:Lio/sentry/b2;

    iput-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->p:Ljava/util/concurrent/Future;

    new-instance v0, Ljava/util/WeakHashMap;

    invoke-direct {v0}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->q:Ljava/util/WeakHashMap;

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->s:Lio/sentry/util/a;

    new-instance v0, Lio/sentry/util/a;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->t:Lio/sentry/util/a;

    iput-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->a:Landroid/app/Application;

    iput-object p2, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->b:Lio/sentry/android/core/T;

    iput-object p3, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->r:LOk;

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p2, 0x1d

    if-lt p1, p2, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->g:Z

    :cond_0
    return-void
.end method

.method public static e(Lio/sentry/p0;Lio/sentry/p0;)V
    .locals 3

    if-eqz p0, :cond_4

    invoke-interface {p0}, Lio/sentry/p0;->isFinished()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_3

    :cond_0
    invoke-interface {p0}, Lio/sentry/p0;->getDescription()Ljava/lang/String;

    move-result-object v0

    const-string v1, " - Deadline Exceeded"

    if-eqz v0, :cond_1

    invoke-virtual {v0, v1}, Ljava/lang/String;->endsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-interface {p0}, Lio/sentry/p0;->getDescription()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    invoke-interface {p0, v0}, Lio/sentry/p0;->f(Ljava/lang/String;)V

    if-eqz p1, :cond_2

    invoke-interface {p1}, Lio/sentry/p0;->u()Lio/sentry/b2;

    move-result-object p1

    goto :goto_1

    :cond_2
    const/4 p1, 0x0

    :goto_1
    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    invoke-interface {p0}, Lio/sentry/p0;->x()Lio/sentry/b2;

    move-result-object p1

    :goto_2
    sget-object v0, Lio/sentry/l3;->DEADLINE_EXCEEDED:Lio/sentry/l3;

    invoke-static {p0, p1, v0}, Lio/sentry/android/core/ActivityLifecycleIntegration;->g(Lio/sentry/p0;Lio/sentry/b2;Lio/sentry/l3;)V

    :cond_4
    :goto_3
    return-void
.end method

.method public static g(Lio/sentry/p0;Lio/sentry/b2;Lio/sentry/l3;)V
    .locals 1

    if-eqz p0, :cond_2

    invoke-interface {p0}, Lio/sentry/p0;->isFinished()Z

    move-result v0

    if-nez v0, :cond_2

    if-eqz p2, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, Lio/sentry/p0;->getStatus()Lio/sentry/l3;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-interface {p0}, Lio/sentry/p0;->getStatus()Lio/sentry/l3;

    move-result-object p2

    goto :goto_0

    :cond_1
    sget-object p2, Lio/sentry/l3;->OK:Lio/sentry/l3;

    :goto_0
    invoke-interface {p0, p2, p1}, Lio/sentry/p0;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    :cond_2
    return-void
.end method


# virtual methods
.method public final G(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 4

    sget-object v0, Lio/sentry/M1;->a:Lio/sentry/M1;

    iput-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    iput-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    invoke-virtual {p1}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableAutoActivityLifecycleTracing()Z

    move-result p1

    if-eqz p1, :cond_0

    move p1, v1

    goto :goto_0

    :cond_0
    move p1, v2

    :goto_0
    iput-boolean p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getFullyDisplayedReporter()Lio/sentry/K;

    move-result-object p1

    iput-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->i:Lio/sentry/K;

    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->isEnableTimeToFullDisplayTracing()Z

    move-result p1

    iput-boolean p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->f:Z

    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->a:Landroid/app/Application;

    invoke-virtual {p1, p0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    iget-boolean p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    if-eqz p1, :cond_3

    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableStandaloneAppStartTracing()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object p1

    new-instance v0, Lcl2;

    const/16 v3, 0xe

    invoke-direct {v0, p0, v3}, Lcl2;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p1, Lio/sentry/android/core/performance/g;->r:Lcl2;

    iget-boolean v0, p1, Lio/sentry/android/core/performance/g;->l:Z

    if-eqz v0, :cond_2

    iget-object v0, p1, Lio/sentry/android/core/performance/g;->n:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p1, Lio/sentry/android/core/performance/g;->o:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p1, Lio/sentry/android/core/performance/g;->p:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getQueue()Landroid/os/MessageQueue;

    move-result-object v0

    new-instance v1, Lio/sentry/android/core/performance/e;

    invoke-direct {v1, p1}, Lio/sentry/android/core/performance/e;-><init>(Lio/sentry/android/core/performance/g;)V

    invoke-virtual {v0, v1}, Landroid/os/MessageQueue;->addIdleHandler(Landroid/os/MessageQueue$IdleHandler;)V

    :cond_2
    :goto_1
    iget-object p1, p1, Lio/sentry/android/core/performance/g;->x:Lio/sentry/internal/debugmeta/c;

    iget-object p1, p1, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/util/a;

    invoke-virtual {p1}, Lio/sentry/util/a;->c()V

    invoke-virtual {p1}, Lio/sentry/util/a;->close()V

    const-string p1, "StandaloneAppStart"

    invoke-static {p1}, Lio/sentry/util/b;->a(Ljava/lang/String;)V

    :cond_3
    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "ActivityLifecycleIntegration installed."

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const-string p1, "ActivityLifecycle"

    invoke-static {p1}, Lio/sentry/util/b;->a(Ljava/lang/String;)V

    return-void
.end method

.method public final c(Lio/sentry/b2;)V
    .locals 6

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object p1

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {p1, v1}, Lio/sentry/android/core/performance/g;->b(Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/h;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/android/core/performance/h;->e()Z

    move-result v1

    if-eqz v1, :cond_2

    new-instance v1, Lio/sentry/y2;

    invoke-virtual {p1}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-wide v2, p1, Lio/sentry/android/core/performance/h;->b:J

    invoke-virtual {p1}, Lio/sentry/android/core/performance/h;->a()J

    move-result-wide v4

    add-long/2addr v4, v2

    goto :goto_0

    :cond_1
    const-wide/16 v4, 0x0

    :goto_0
    const-wide/32 v2, 0xf4240

    mul-long/2addr v4, v2

    invoke-direct {v1, v4, v5}, Lio/sentry/y2;-><init>(J)V

    move-object p1, v1

    goto :goto_1

    :cond_2
    move-object p1, v0

    :goto_1
    iget-boolean v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    if-eqz v1, :cond_4

    if-eqz p1, :cond_4

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->j:Lio/sentry/p0;

    invoke-static {v1, p1, v0}, Lio/sentry/android/core/ActivityLifecycleIntegration;->g(Lio/sentry/p0;Lio/sentry/b2;Lio/sentry/l3;)V

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Lio/sentry/p0;->isFinished()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    sget-object v1, Lio/sentry/l3;->OK:Lio/sentry/l3;

    invoke-interface {v0, v1, p1}, Lio/sentry/p0;->v(Lio/sentry/l3;Lio/sentry/b2;)V

    :cond_3
    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object p1

    iget-object p1, p1, Lio/sentry/android/core/performance/g;->x:Lio/sentry/internal/debugmeta/c;

    iget-object v0, p1, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object p1, p1, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/util/a;

    invoke-virtual {p1}, Lio/sentry/util/a;->c()V

    invoke-virtual {p1}, Lio/sentry/util/a;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_0
    move-exception p1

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

    :cond_4
    return-void
.end method

.method public final close()V
    .locals 4

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->a:Landroid/app/Application;

    invoke-virtual {v0, p0}, Landroid/app/Application;->unregisterActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    const/4 v1, 0x0

    iput-object v1, v0, Lio/sentry/android/core/performance/g;->r:Lcl2;

    iget-object v0, v0, Lio/sentry/android/core/performance/g;->x:Lio/sentry/internal/debugmeta/c;

    iget-object v0, v0, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/Object;

    const-string v3, "ActivityLifecycleIntegration removed."

    invoke-interface {v0, v1, v3, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->r:LOk;

    iget-object v1, v0, LOk;->f:Ljava/lang/Object;

    check-cast v1, Lio/sentry/util/a;

    invoke-virtual {v1}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {v0}, LOk;->e()Z

    move-result v2

    if-eqz v2, :cond_1

    new-instance v2, LZn2;

    const/16 v3, 0x1c

    invoke-direct {v2, v0, v3}, LZn2;-><init>(Ljava/lang/Object;I)V

    const-string v3, "FrameMetricsAggregator.stop"

    invoke-virtual {v0, v2, v3}, LOk;->f(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object v2, v0, LOk;->a:Ljava/lang/Object;

    check-cast v2, Lio/sentry/util/f;

    invoke-virtual {v2}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/core/app/FrameMetricsAggregator;

    iget-object v2, v2, Landroidx/core/app/FrameMetricsAggregator;->a:Laa;

    iget-object v3, v2, Laa;->b:Ljava/lang/Object;

    const/16 v3, 0x9

    new-array v3, v3, [Landroid/util/SparseIntArray;

    iput-object v3, v2, Laa;->b:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v0, v0, LOk;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v1}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {v1}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v0
.end method

.method public final h(Lio/sentry/r0;Lio/sentry/p0;Lio/sentry/p0;)V
    .locals 2

    if-eqz p1, :cond_4

    invoke-interface {p1}, Lio/sentry/p0;->isFinished()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Lio/sentry/l3;->DEADLINE_EXCEEDED:Lio/sentry/l3;

    if-eqz p2, :cond_1

    invoke-interface {p2}, Lio/sentry/p0;->isFinished()Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {p2, v0}, Lio/sentry/p0;->l(Lio/sentry/l3;)V

    :cond_1
    invoke-static {p3, p2}, Lio/sentry/android/core/ActivityLifecycleIntegration;->e(Lio/sentry/p0;Lio/sentry/p0;)V

    iget-object p2, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->p:Ljava/util/concurrent/Future;

    const/4 p3, 0x0

    if-eqz p2, :cond_2

    const/4 v0, 0x0

    invoke-interface {p2, v0}, Ljava/util/concurrent/Future;->cancel(Z)Z

    iput-object p3, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->p:Ljava/util/concurrent/Future;

    :cond_2
    invoke-interface {p1}, Lio/sentry/p0;->getStatus()Lio/sentry/l3;

    move-result-object p2

    if-nez p2, :cond_3

    sget-object p2, Lio/sentry/l3;->OK:Lio/sentry/l3;

    :cond_3
    invoke-interface {p1, p2}, Lio/sentry/p0;->l(Lio/sentry/l3;)V

    iget-object p2, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    if-eqz p2, :cond_4

    new-instance p2, Lcl2;

    invoke-direct {p2, p0, p1}, Lcl2;-><init>(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/r0;)V

    invoke-static {p3, p2}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    :cond_4
    :goto_0
    return-void
.end method

.method public final i(Lio/sentry/p0;Lio/sentry/p0;)V
    .locals 7

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object p1

    iget-object v0, p1, Lio/sentry/android/core/performance/g;->d:Lio/sentry/android/core/performance/h;

    iget-object p1, p1, Lio/sentry/android/core/performance/g;->e:Lio/sentry/android/core/performance/h;

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v1

    invoke-interface {v1}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    invoke-virtual {v0}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v0}, Lio/sentry/android/core/performance/h;->c()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v0}, Lio/sentry/android/core/performance/h;->b()Lio/sentry/y2;

    move-result-object v3

    if-eqz v1, :cond_1

    if-eqz v3, :cond_1

    sget-object v4, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1, v3}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide v5

    invoke-virtual {v4, v5, v6}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v3

    iget-wide v5, v0, Lio/sentry/android/core/performance/h;->c:J

    add-long/2addr v5, v3

    iput-wide v5, v0, Lio/sentry/android/core/performance/h;->d:J

    goto :goto_1

    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    iput-wide v3, v0, Lio/sentry/android/core/performance/h;->d:J

    :cond_2
    :goto_1
    invoke-virtual {p1}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lio/sentry/android/core/performance/h;->c()Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lio/sentry/android/core/performance/h;->b()Lio/sentry/y2;

    move-result-object v0

    if-eqz v1, :cond_3

    if-eqz v0, :cond_3

    sget-object v3, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v1, v0}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v3

    iget-wide v5, p1, Lio/sentry/android/core/performance/h;->c:J

    add-long/2addr v5, v3

    iput-wide v5, p1, Lio/sentry/android/core/performance/h;->d:J

    goto :goto_2

    :cond_3
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    iput-wide v3, p1, Lio/sentry/android/core/performance/h;->d:J

    :cond_4
    :goto_2
    invoke-virtual {p0, v1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->c(Lio/sentry/b2;)V

    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->t:Lio/sentry/util/a;

    invoke-virtual {p1}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_5

    if-eqz p2, :cond_5

    if-eqz v1, :cond_5

    invoke-interface {p2}, Lio/sentry/p0;->x()Lio/sentry/b2;

    move-result-object v0

    invoke-virtual {v1, v0}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide v3

    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v3

    const-string v0, "time_to_initial_display"

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    sget-object v4, Lio/sentry/P0;->MILLISECOND:Lio/sentry/P0;

    invoke-interface {p2, v0, v3, v4}, Lio/sentry/p0;->s(Ljava/lang/String;Ljava/lang/Long;Lio/sentry/Q0;)V

    invoke-static {p2, v1, v2}, Lio/sentry/android/core/ActivityLifecycleIntegration;->g(Lio/sentry/p0;Lio/sentry/b2;Lio/sentry/l3;)V

    goto :goto_3

    :catchall_0
    move-exception p2

    goto :goto_4

    :cond_5
    if-eqz p2, :cond_6

    invoke-interface {p2}, Lio/sentry/p0;->isFinished()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-interface {p2}, Lio/sentry/p0;->e()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_6
    :goto_3
    invoke-virtual {p1}, Lio/sentry/util/a;->close()V

    return-void

    :goto_4
    :try_start_1
    invoke-virtual {p1}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_5

    :catchall_1
    move-exception p1

    invoke-virtual {p2, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_5
    throw p2
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 4

    iget-boolean v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->g:Z

    if-nez v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lio/sentry/android/core/ActivityLifecycleIntegration;->onActivityPreCreated(Landroid/app/Activity;Landroid/os/Bundle;)V

    :cond_0
    iget-object p2, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->s:Lio/sentry/util/a;

    invoke-virtual {p2}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lio/sentry/U2;->isEnableScreenTracking()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p1}, Lio/sentry/config/a;->w(Landroid/view/KeyEvent$Callback;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    new-instance v2, Lio/sentry/android/core/e;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3}, Lio/sentry/android/core/e;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-static {v0, v2}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    invoke-virtual {p0, p1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->p(Landroid/app/Activity;)V

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->l:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/p0;

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->m:Ljava/util/WeakHashMap;

    invoke-virtual {v1, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/p0;

    const/4 v1, 0x1

    iput-boolean v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->h:Z

    iget-boolean v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    if-eqz v1, :cond_2

    if-eqz v0, :cond_2

    if-eqz p1, :cond_2

    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->i:Lio/sentry/K;

    if-eqz p1, :cond_2

    new-instance v0, Lio/sentry/B0;

    const/4 v1, 0x7

    invoke-direct {v0, v1}, Lio/sentry/B0;-><init>(I)V

    iget-object p1, p1, Lio/sentry/K;->a:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    invoke-virtual {p2}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_1
    invoke-virtual {p2}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception p2

    invoke-virtual {p1, p2}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 11

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->m:Ljava/util/WeakHashMap;

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->l:Ljava/util/WeakHashMap;

    iget-object v2, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->n:Ljava/util/WeakHashMap;

    iget-object v3, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->s:Lio/sentry/util/a;

    invoke-virtual {v3}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {v2, p1}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/android/core/performance/b;

    const/4 v5, 0x0

    if-eqz v4, :cond_2

    iget-object v6, v4, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    if-eqz v6, :cond_0

    invoke-interface {v6}, Lio/sentry/p0;->isFinished()Z

    move-result v6

    if-nez v6, :cond_0

    iget-object v6, v4, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    sget-object v7, Lio/sentry/l3;->CANCELLED:Lio/sentry/l3;

    invoke-interface {v6, v7}, Lio/sentry/p0;->l(Lio/sentry/l3;)V

    :cond_0
    iput-object v5, v4, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    iget-object v6, v4, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    if-eqz v6, :cond_1

    invoke-interface {v6}, Lio/sentry/p0;->isFinished()Z

    move-result v6

    if-nez v6, :cond_1

    iget-object v6, v4, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    sget-object v7, Lio/sentry/l3;->CANCELLED:Lio/sentry/l3;

    invoke-interface {v6, v7}, Lio/sentry/p0;->l(Lio/sentry/l3;)V

    :cond_1
    iput-object v5, v4, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    :cond_2
    iget-boolean v4, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v6, 0x0

    iget-object v7, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->q:Ljava/util/WeakHashMap;

    if-eqz v4, :cond_8

    :try_start_1
    iget-object v4, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->j:Lio/sentry/p0;

    sget-object v8, Lio/sentry/l3;->CANCELLED:Lio/sentry/l3;

    if-eqz v4, :cond_3

    invoke-interface {v4}, Lio/sentry/p0;->isFinished()Z

    move-result v9

    if-nez v9, :cond_3

    invoke-interface {v4, v8}, Lio/sentry/p0;->l(Lio/sentry/l3;)V

    :cond_3
    iget-object v4, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    if-eqz v4, :cond_4

    invoke-interface {v4}, Lio/sentry/p0;->isFinished()Z

    move-result v4

    if-nez v4, :cond_4

    iget-object v4, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    invoke-interface {v4, v8}, Lio/sentry/p0;->l(Lio/sentry/l3;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_4
    :goto_0
    invoke-virtual {v1, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/p0;

    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lio/sentry/p0;

    sget-object v9, Lio/sentry/l3;->DEADLINE_EXCEEDED:Lio/sentry/l3;

    if-eqz v4, :cond_5

    invoke-interface {v4}, Lio/sentry/p0;->isFinished()Z

    move-result v10

    if-nez v10, :cond_5

    invoke-interface {v4, v9}, Lio/sentry/p0;->l(Lio/sentry/l3;)V

    :cond_5
    invoke-static {v8, v4}, Lio/sentry/android/core/ActivityLifecycleIntegration;->e(Lio/sentry/p0;Lio/sentry/p0;)V

    iget-object v4, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->p:Ljava/util/concurrent/Future;

    if-eqz v4, :cond_6

    invoke-interface {v4, v6}, Ljava/util/concurrent/Future;->cancel(Z)Z

    iput-object v5, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->p:Ljava/util/concurrent/Future;

    :cond_6
    iget-boolean v4, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    if-eqz v4, :cond_7

    invoke-virtual {v7, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lio/sentry/r0;

    invoke-virtual {p0, v4, v5, v5}, Lio/sentry/android/core/ActivityLifecycleIntegration;->h(Lio/sentry/r0;Lio/sentry/p0;Lio/sentry/p0;)V

    :cond_7
    iput-object v5, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->j:Lio/sentry/p0;

    iput-object v5, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    invoke-virtual {v1, p1}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    invoke-virtual {v7, p1}, Ljava/util/WeakHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v7}, Ljava/util/WeakHashMap;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_9

    invoke-virtual {p1}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result p1

    if-nez p1, :cond_9

    iput-boolean v6, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->h:Z

    new-instance p1, Lio/sentry/C2;

    const-wide/16 v0, 0x0

    invoke-direct {p1, v0, v1, v0, v1}, Lio/sentry/C2;-><init>(JJ)V

    iput-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->o:Lio/sentry/b2;

    invoke-virtual {v2}, Ljava/util/WeakHashMap;->clear()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_9
    invoke-virtual {v3}, Lio/sentry/util/a;->close()V

    return-void

    :goto_1
    :try_start_2
    invoke-virtual {v3}, Lio/sentry/util/a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p1
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->s:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->g:Z

    if-nez v1, :cond_0

    invoke-virtual {p0, p1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->onActivityPrePaused(Landroid/app/Activity;)V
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

.method public final onActivityPostCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 2

    iget-object p2, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->n:Ljava/util/WeakHashMap;

    invoke-virtual {p2, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lio/sentry/android/core/performance/b;

    if-eqz p2, :cond_2

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->j:Lio/sentry/p0;

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->q:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Lio/sentry/p0;

    :goto_0
    iget-object p1, p2, Lio/sentry/android/core/performance/b;->b:Lio/sentry/b2;

    if-eqz p1, :cond_2

    if-eqz v0, :cond_2

    iget-object p1, p2, Lio/sentry/android/core/performance/b;->a:Ljava/lang/String;

    const-string v1, ".onCreate"

    invoke-virtual {p1, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p2, Lio/sentry/android/core/performance/b;->b:Lio/sentry/b2;

    invoke-static {v0, p1, v1}, Lio/sentry/android/core/performance/b;->a(Lio/sentry/p0;Ljava/lang/String;Lio/sentry/b2;)Lio/sentry/p0;

    move-result-object p1

    iput-object p1, p2, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    invoke-interface {p1}, Lio/sentry/p0;->e()V

    :cond_2
    return-void
.end method

.method public final onActivityPostResumed(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public final onActivityPostStarted(Landroid/app/Activity;)V
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->n:Ljava/util/WeakHashMap;

    invoke-virtual {v2, v1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/android/core/performance/b;

    if-eqz v2, :cond_5

    iget-object v3, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    iget-object v3, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->j:Lio/sentry/p0;

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    iget-object v3, v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->q:Ljava/util/WeakHashMap;

    invoke-virtual {v3, v1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lio/sentry/p0;

    :goto_0
    iget-object v1, v2, Lio/sentry/android/core/performance/b;->c:Lio/sentry/b2;

    if-eqz v1, :cond_2

    if-eqz v3, :cond_2

    iget-object v1, v2, Lio/sentry/android/core/performance/b;->a:Ljava/lang/String;

    const-string v4, ".onStart"

    invoke-virtual {v1, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v4, v2, Lio/sentry/android/core/performance/b;->c:Lio/sentry/b2;

    invoke-static {v3, v1, v4}, Lio/sentry/android/core/performance/b;->a(Lio/sentry/p0;Ljava/lang/String;Lio/sentry/b2;)Lio/sentry/p0;

    move-result-object v1

    iput-object v1, v2, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    invoke-interface {v1}, Lio/sentry/p0;->e()V

    :cond_2
    iget-object v1, v2, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    if-eqz v1, :cond_5

    iget-object v3, v2, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    if-nez v3, :cond_3

    goto/16 :goto_1

    :cond_3
    invoke-interface {v1}, Lio/sentry/p0;->u()Lio/sentry/b2;

    move-result-object v1

    iget-object v3, v2, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    invoke-interface {v3}, Lio/sentry/p0;->u()Lio/sentry/b2;

    move-result-object v3

    if-eqz v1, :cond_5

    if-nez v3, :cond_4

    goto/16 :goto_1

    :cond_4
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v4

    sget-object v6, Lio/sentry/android/core/k;->a:Lio/sentry/android/core/A0;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v6, Lio/sentry/C2;

    invoke-direct {v6}, Lio/sentry/C2;-><init>()V

    sget-object v7, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    iget-object v8, v2, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    invoke-interface {v8}, Lio/sentry/p0;->x()Lio/sentry/b2;

    move-result-object v8

    invoke-virtual {v6, v8}, Lio/sentry/C2;->b(Lio/sentry/b2;)J

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v8

    invoke-virtual {v6, v1}, Lio/sentry/C2;->b(Lio/sentry/b2;)J

    move-result-wide v10

    invoke-virtual {v7, v10, v11}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v10

    iget-object v1, v2, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    invoke-interface {v1}, Lio/sentry/p0;->x()Lio/sentry/b2;

    move-result-object v1

    invoke-virtual {v6, v1}, Lio/sentry/C2;->b(Lio/sentry/b2;)J

    move-result-wide v12

    invoke-virtual {v7, v12, v13}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v12

    invoke-virtual {v6, v3}, Lio/sentry/C2;->b(Lio/sentry/b2;)J

    move-result-wide v14

    invoke-virtual {v7, v14, v15}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v14

    new-instance v1, Lio/sentry/android/core/performance/c;

    invoke-direct {v1}, Lio/sentry/android/core/performance/c;-><init>()V

    iget-object v3, v2, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    invoke-interface {v3}, Lio/sentry/p0;->getDescription()Ljava/lang/String;

    move-result-object v3

    iget-object v6, v2, Lio/sentry/android/core/performance/b;->d:Lio/sentry/p0;

    invoke-interface {v6}, Lio/sentry/p0;->x()Lio/sentry/b2;

    move-result-object v6

    move-wide/from16 v16, v4

    invoke-virtual {v6}, Lio/sentry/b2;->d()J

    move-result-wide v4

    invoke-virtual {v7, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    sub-long v8, v16, v8

    sub-long v10, v16, v10

    iget-object v6, v1, Lio/sentry/android/core/performance/c;->a:Lio/sentry/android/core/performance/h;

    iput-object v3, v6, Lio/sentry/android/core/performance/h;->a:Ljava/lang/String;

    iput-wide v4, v6, Lio/sentry/android/core/performance/h;->b:J

    iput-wide v8, v6, Lio/sentry/android/core/performance/h;->c:J

    iput-wide v10, v6, Lio/sentry/android/core/performance/h;->d:J

    iget-object v3, v2, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    invoke-interface {v3}, Lio/sentry/p0;->getDescription()Ljava/lang/String;

    move-result-object v3

    iget-object v2, v2, Lio/sentry/android/core/performance/b;->e:Lio/sentry/p0;

    invoke-interface {v2}, Lio/sentry/p0;->x()Lio/sentry/b2;

    move-result-object v2

    invoke-virtual {v2}, Lio/sentry/b2;->d()J

    move-result-wide v4

    invoke-virtual {v7, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    sub-long v6, v16, v12

    sub-long v8, v16, v14

    iget-object v2, v1, Lio/sentry/android/core/performance/c;->b:Lio/sentry/android/core/performance/h;

    iput-object v3, v2, Lio/sentry/android/core/performance/h;->a:Ljava/lang/String;

    iput-wide v4, v2, Lio/sentry/android/core/performance/h;->b:J

    iput-wide v6, v2, Lio/sentry/android/core/performance/h;->c:J

    iput-wide v8, v2, Lio/sentry/android/core/performance/h;->d:J

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v2

    iget-object v2, v2, Lio/sentry/android/core/performance/g;->h:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    :goto_1
    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->c(Lio/sentry/b2;)V

    return-void
.end method

.method public final onActivityPreCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    new-instance p2, Lio/sentry/android/core/performance/b;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Lio/sentry/android/core/performance/b;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->n:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p1, p2}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->h:Z

    if-eqz p1, :cond_0

    return-void

    :cond_0
    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lio/sentry/M1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object p1

    goto :goto_0

    :cond_1
    sget-object p1, Lio/sentry/android/core/k;->a:Lio/sentry/android/core/A0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Lio/sentry/C2;

    invoke-direct {p1}, Lio/sentry/C2;-><init>()V

    :goto_0
    iput-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->o:Lio/sentry/b2;

    iput-object p1, p2, Lio/sentry/android/core/performance/b;->b:Lio/sentry/b2;

    return-void
.end method

.method public final onActivityPrePaused(Landroid/app/Activity;)V
    .locals 0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->h:Z

    iget-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lio/sentry/M1;->j()Lio/sentry/U2;

    move-result-object p1

    invoke-virtual {p1}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object p1

    invoke-interface {p1}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object p1

    goto :goto_0

    :cond_0
    sget-object p1, Lio/sentry/android/core/k;->a:Lio/sentry/android/core/A0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Lio/sentry/C2;

    invoke-direct {p1}, Lio/sentry/C2;-><init>()V

    :goto_0
    iput-object p1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->o:Lio/sentry/b2;

    return-void
.end method

.method public final onActivityPreStarted(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->n:Ljava/util/WeakHashMap;

    invoke-virtual {v0, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lio/sentry/android/core/performance/b;

    if-eqz p1, :cond_1

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getDateProvider()Lio/sentry/c2;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/c2;->now()Lio/sentry/b2;

    move-result-object v0

    goto :goto_0

    :cond_0
    sget-object v0, Lio/sentry/android/core/k;->a:Lio/sentry/android/core/A0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lio/sentry/C2;

    invoke-direct {v0}, Lio/sentry/C2;-><init>()V

    :goto_0
    iput-object v0, p1, Lio/sentry/android/core/performance/b;->c:Lio/sentry/b2;

    :cond_1
    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 5

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->s:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->g:Z

    if-nez v1, :cond_0

    invoke-virtual {p0, p1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->onActivityPostStarted(Landroid/app/Activity;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    iget-boolean v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    if-eqz v1, :cond_2

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->l:Ljava/util/WeakHashMap;

    invoke-virtual {v1, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/p0;

    iget-object v2, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->m:Ljava/util/WeakHashMap;

    invoke-virtual {v2, p1}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lio/sentry/p0;

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v3

    if-eqz v3, :cond_1

    new-instance v3, Lio/sentry/android/core/f;

    const/4 v4, 0x0

    invoke-direct {v3, p0, v2, v1, v4}, Lio/sentry/android/core/f;-><init>(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/p0;Lio/sentry/p0;I)V

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->b:Lio/sentry/android/core/T;

    invoke-static {p1, v3, v1}, Lio/sentry/android/core/internal/util/h;->a(Landroid/app/Activity;Ljava/lang/Runnable;Lio/sentry/android/core/T;)V

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v3

    invoke-direct {p1, v3}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v3, Lio/sentry/android/core/f;

    const/4 v4, 0x1

    invoke-direct {v3, p0, v2, v1, v4}, Lio/sentry/android/core/f;-><init>(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/p0;Lio/sentry/p0;I)V

    invoke-virtual {p1, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    :goto_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    return-void

    :goto_2
    :try_start_1
    invoke-virtual {v0}, Lio/sentry/util/a;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw p1
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->s:Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    :try_start_0
    iget-boolean v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->g:Z

    if-nez v1, :cond_0

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->onActivityPostCreated(Landroid/app/Activity;Landroid/os/Bundle;)V

    invoke-virtual {p0, p1}, Lio/sentry/android/core/ActivityLifecycleIntegration;->onActivityPreStarted(Landroid/app/Activity;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-boolean v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    if-eqz v1, :cond_1

    iget-object v1, p0, Lio/sentry/android/core/ActivityLifecycleIntegration;->r:LOk;

    invoke-virtual {v1, p1}, LOk;->b(Landroid/app/Activity;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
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

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 0

    return-void
.end method

.method public final p(Landroid/app/Activity;)V
    .locals 28

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, v2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iget-object v3, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    if-eqz v3, :cond_1f

    iget-object v3, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->q:Ljava/util/WeakHashMap;

    invoke-virtual {v3, v2}, Ljava/util/WeakHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_1f

    iget-boolean v4, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->e:Z

    const/4 v5, 0x0

    if-nez v4, :cond_0

    sget-object v0, Lio/sentry/l1;->a:Lio/sentry/l1;

    invoke-virtual {v3, v2, v0}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableAutoTraceIdGeneration()Z

    move-result v0

    if-eqz v0, :cond_1f

    iget-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    new-instance v2, Lio/sentry/B0;

    const/16 v3, 0x14

    invoke-direct {v2, v3}, Lio/sentry/B0;-><init>(I)V

    invoke-virtual {v0, v5, v2}, Lio/sentry/M1;->q(Lio/sentry/K1;Lio/sentry/I1;)V

    return-void

    :cond_0
    invoke-virtual {v3}, Ljava/util/WeakHashMap;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    iget-object v7, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->m:Ljava/util/WeakHashMap;

    iget-object v8, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->l:Ljava/util/WeakHashMap;

    if-eqz v6, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lio/sentry/r0;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v10

    invoke-virtual {v8, v10}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lio/sentry/p0;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v7, v6}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/p0;

    invoke-virtual {v1, v9, v8, v6}, Lio/sentry/android/core/ActivityLifecycleIntegration;->h(Lio/sentry/r0;Lio/sentry/p0;Lio/sentry/p0;)V

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v4

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v6

    iget-object v9, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v6, v9}, Lio/sentry/android/core/performance/g;->b(Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/performance/h;

    move-result-object v6

    invoke-static {}, Lio/sentry/android/core/S;->q()Z

    move-result v9

    const/4 v11, 0x1

    if-eqz v9, :cond_3

    invoke-virtual {v6}, Lio/sentry/android/core/performance/h;->d()Z

    move-result v9

    if-eqz v9, :cond_3

    invoke-virtual {v6}, Lio/sentry/android/core/performance/h;->b()Lio/sentry/y2;

    move-result-object v6

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v9

    iget-object v9, v9, Lio/sentry/android/core/performance/g;->a:Lio/sentry/android/core/performance/f;

    sget-object v12, Lio/sentry/android/core/performance/f;->COLD:Lio/sentry/android/core/performance/f;

    if-ne v9, v12, :cond_2

    move v9, v11

    goto :goto_1

    :cond_2
    const/4 v9, 0x0

    :goto_1
    invoke-static {v9}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v9

    move-object v15, v6

    goto :goto_2

    :cond_3
    move-object v9, v5

    move-object v15, v9

    :goto_2
    new-instance v6, Lio/sentry/q3;

    invoke-direct {v6}, Lio/sentry/q3;-><init>()V

    iget-object v12, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v12}, Lio/sentry/U2;->getDeadlineTimeout()J

    move-result-wide v12

    const-wide/16 v16, 0x0

    cmp-long v14, v12, v16

    if-gtz v14, :cond_4

    move-object v12, v5

    goto :goto_3

    :cond_4
    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    :goto_3
    iput-object v12, v6, Lio/sentry/q3;->h:Ljava/lang/Long;

    iget-object v12, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v12}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableActivityLifecycleTracingAutoFinish()Z

    move-result v12

    if-eqz v12, :cond_5

    iget-object v12, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v12}, Lio/sentry/U2;->getIdleTimeout()Ljava/lang/Long;

    move-result-object v12

    iput-object v12, v6, Lio/sentry/q3;->g:Ljava/lang/Long;

    iput-boolean v11, v6, Lio/sentry/k3;->c:Z

    :cond_5
    iput-boolean v11, v6, Lio/sentry/q3;->f:Z

    new-instance v12, Lio/sentry/android/core/d;

    invoke-direct {v12, v1, v0, v4}, Lio/sentry/android/core/d;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    iput-object v12, v6, Lio/sentry/q3;->i:Lio/sentry/android/core/d;

    iget-boolean v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->h:Z

    if-nez v0, :cond_6

    if-eqz v15, :cond_6

    if-eqz v9, :cond_6

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/android/core/performance/g;->k:LO02;

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v12

    iput-object v5, v12, Lio/sentry/android/core/performance/g;->k:LO02;

    move-object v13, v0

    move-object v12, v15

    goto :goto_4

    :cond_6
    iget-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->o:Lio/sentry/b2;

    move-object v12, v0

    move-object v13, v5

    :goto_4
    iput-object v12, v6, Lio/sentry/k3;->a:Lio/sentry/b2;

    if-eqz v13, :cond_7

    move v0, v11

    goto :goto_5

    :cond_7
    const/4 v0, 0x0

    :goto_5
    iput-boolean v0, v6, Lio/sentry/q3;->e:Z

    const-string v14, "auto.ui.activity"

    iput-object v14, v6, Lio/sentry/k3;->d:Ljava/lang/String;

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/android/core/performance/g;->x:Lio/sentry/internal/debugmeta/c;

    iget-object v0, v0, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/util/a;

    invoke-virtual {v0}, Lio/sentry/util/a;->c()V

    invoke-virtual {v0}, Lio/sentry/util/a;->close()V

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/android/core/performance/g;->s:Lio/sentry/protocol/w;

    if-eqz v0, :cond_8

    move/from16 v16, v11

    goto :goto_6

    :cond_8
    const/16 v16, 0x0

    :goto_6
    iget-boolean v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->h:Z

    if-nez v0, :cond_9

    if-eqz v15, :cond_9

    if-eqz v9, :cond_9

    move/from16 v17, v11

    goto :goto_7

    :cond_9
    const/16 v17, 0x0

    :goto_7
    if-eqz v17, :cond_a

    iget-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableStandaloneAppStartTracing()Z

    move-result v0

    if-eqz v0, :cond_a

    if-nez v16, :cond_a

    move/from16 v18, v11

    goto :goto_8

    :cond_a
    const/16 v18, 0x0

    :goto_8
    if-eqz v18, :cond_c

    new-instance v0, Lio/sentry/q3;

    invoke-direct {v0}, Lio/sentry/q3;-><init>()V

    sget-object v11, Lio/sentry/H1;->OFF:Lio/sentry/H1;

    iput-object v11, v0, Lio/sentry/k3;->b:Lio/sentry/H1;

    iput-object v15, v0, Lio/sentry/k3;->a:Lio/sentry/b2;

    if-eqz v13, :cond_b

    const/4 v11, 0x1

    goto :goto_9

    :cond_b
    const/4 v11, 0x0

    :goto_9
    iput-boolean v11, v0, Lio/sentry/q3;->e:Z

    const-string v11, "auto.app.start"

    iput-object v11, v0, Lio/sentry/k3;->d:Ljava/lang/String;

    iget-object v11, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    new-instance v5, Lio/sentry/p3;

    sget-object v10, Lio/sentry/protocol/H;->COMPONENT:Lio/sentry/protocol/H;

    move-object/from16 v19, v9

    const-string v9, "app.start"

    move-object/from16 v20, v15

    const-string v15, "App Start"

    invoke-direct {v5, v15, v10, v9, v13}, Lio/sentry/p3;-><init>(Ljava/lang/String;Lio/sentry/protocol/H;Ljava/lang/String;LO02;)V

    invoke-virtual {v11, v5, v0}, Lio/sentry/M1;->x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;

    move-result-object v0

    iput-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    const-string v5, "app.vitals.start.screen"

    invoke-interface {v0, v4, v5}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/android/core/performance/g;->a()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_d

    iget-object v5, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    const-string v9, "app.vitals.start.reason"

    invoke-interface {v5, v0, v9}, Lio/sentry/p0;->m(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_a

    :cond_c
    move-object/from16 v19, v9

    move-object/from16 v20, v15

    :cond_d
    :goto_a
    if-eqz v18, :cond_f

    iget-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    invoke-interface {v0}, Lio/sentry/p0;->b()Lio/sentry/a3;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/a3;->a()Ljava/lang/String;

    move-result-object v0

    iget-object v5, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->k:Lio/sentry/r0;

    invoke-interface {v5}, Lio/sentry/p0;->n()Lio/sentry/d;

    move-result-object v5

    if-nez v5, :cond_e

    goto :goto_c

    :cond_e
    iget-object v5, v5, Lio/sentry/d;->a:Ljava/lang/String;

    goto :goto_d

    :cond_f
    if-eqz v16, :cond_11

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/android/core/performance/g;->v:Lio/sentry/b2;

    if-nez v0, :cond_10

    goto :goto_b

    :cond_10
    invoke-virtual {v12, v0}, Lio/sentry/b2;->b(Lio/sentry/b2;)J

    move-result-wide v9

    sget-wide v22, Lio/sentry/android/core/ActivityLifecycleIntegration;->u:J

    cmp-long v0, v9, v22

    if-gtz v0, :cond_11

    :goto_b
    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    iget-object v0, v0, Lio/sentry/android/core/performance/g;->t:Ljava/lang/String;

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v5

    iget-object v5, v5, Lio/sentry/android/core/performance/g;->u:Ljava/lang/String;

    goto :goto_d

    :cond_11
    const/4 v0, 0x0

    :goto_c
    const/4 v5, 0x0

    :goto_d
    const-string v9, "ui.load"

    if-nez v0, :cond_13

    :cond_12
    :goto_e
    move-object/from16 v21, v12

    const/4 v0, 0x0

    goto/16 :goto_16

    :cond_13
    iget-object v10, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v10, :cond_12

    invoke-virtual {v10}, Lio/sentry/U2;->isTracingEnabled()Z

    move-result v10

    if-nez v10, :cond_14

    goto :goto_e

    :cond_14
    iget-object v10, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v10}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v10

    if-nez v5, :cond_15

    const/4 v5, 0x0

    goto :goto_f

    :cond_15
    invoke-static {v5}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    :goto_f
    iget-object v11, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    :try_start_0
    new-instance v15, Lio/sentry/a3;

    invoke-direct {v15, v0}, Lio/sentry/a3;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lio/sentry/exception/InvalidSentryTraceHeaderException; {:try_start_0 .. :try_end_0} :catch_2

    if-eqz v5, :cond_16

    :try_start_1
    sget-object v0, Lio/sentry/c;->i:Lib;

    check-cast v5, Ljava/util/List;

    invoke-static {v5}, Lio/sentry/util/q;->c(Ljava/util/List;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catch Lio/sentry/exception/InvalidSentryTraceHeaderException; {:try_start_1 .. :try_end_1} :catch_0

    const/4 v5, 0x0

    :try_start_2
    invoke-static {v10, v0, v5}, Lio/sentry/c;->a(Lio/sentry/ILogger;Ljava/lang/String;Z)Lio/sentry/c;

    move-result-object v0
    :try_end_2
    .catch Lio/sentry/exception/InvalidSentryTraceHeaderException; {:try_start_2 .. :try_end_2} :catch_2

    move-object/from16 v21, v12

    goto :goto_10

    :catch_0
    move-exception v0

    const/4 v5, 0x0

    goto :goto_11

    :cond_16
    move-object/from16 v21, v12

    const/4 v5, 0x0

    const/4 v12, 0x0

    :try_start_3
    invoke-static {v10, v12, v5}, Lio/sentry/c;->a(Lio/sentry/ILogger;Ljava/lang/String;Z)Lio/sentry/c;

    move-result-object v0

    :goto_10
    invoke-static {v15, v0, v11}, LyQ;->f(Lio/sentry/a3;Lio/sentry/c;Lio/sentry/U2;)LyQ;

    move-result-object v0
    :try_end_3
    .catch Lio/sentry/exception/InvalidSentryTraceHeaderException; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_13

    :catch_1
    move-exception v0

    goto :goto_12

    :catch_2
    move-exception v0

    :goto_11
    move-object/from16 v21, v12

    :goto_12
    sget-object v5, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v11

    filled-new-array {v11}, [Ljava/lang/Object;

    move-result-object v11

    const-string v12, "Failed to parse Sentry trace header: %s"

    invoke-interface {v10, v5, v0, v12, v11}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    new-instance v0, LyQ;

    const/4 v5, 0x6

    invoke-direct {v0, v5}, LyQ;-><init>(I)V

    :goto_13
    iget-object v5, v0, LyQ;->e:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Boolean;

    iget-object v10, v0, LyQ;->f:Ljava/lang/Object;

    check-cast v10, Lio/sentry/c;

    if-nez v5, :cond_17

    const/16 v26, 0x0

    goto :goto_15

    :cond_17
    new-instance v11, LO02;

    iget-object v12, v10, Lio/sentry/c;->c:Ljava/lang/Double;

    iget-object v15, v10, Lio/sentry/c;->d:Ljava/lang/Double;

    if-nez v15, :cond_18

    const-wide/16 v22, 0x0

    goto :goto_14

    :cond_18
    invoke-virtual {v15}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v22

    :goto_14
    invoke-static/range {v22 .. v23}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v15

    invoke-direct {v11, v5, v12, v15}, LO02;-><init>(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;)V

    move-object/from16 v26, v11

    :goto_15
    new-instance v22, Lio/sentry/p3;

    iget-object v5, v0, LyQ;->b:Ljava/lang/Object;

    move-object/from16 v23, v5

    check-cast v23, Lio/sentry/protocol/w;

    iget-object v0, v0, LyQ;->c:Ljava/lang/Object;

    move-object/from16 v24, v0

    check-cast v24, Lio/sentry/j3;

    const/16 v25, 0x0

    move-object/from16 v27, v10

    invoke-direct/range {v22 .. v27}, Lio/sentry/p3;-><init>(Lio/sentry/protocol/w;Lio/sentry/j3;Lio/sentry/j3;LO02;Lio/sentry/c;)V

    move-object/from16 v0, v22

    iput-object v4, v0, Lio/sentry/p3;->p:Ljava/lang/String;

    sget-object v5, Lio/sentry/protocol/H;->COMPONENT:Lio/sentry/protocol/H;

    iput-object v5, v0, Lio/sentry/p3;->q:Lio/sentry/protocol/H;

    iput-object v9, v0, Lio/sentry/h3;->e:Ljava/lang/String;

    :goto_16
    if-eqz v0, :cond_19

    iget-object v5, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    invoke-virtual {v5, v0, v6}, Lio/sentry/M1;->x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;

    move-result-object v0

    :goto_17
    move-object v12, v0

    goto :goto_18

    :cond_19
    iget-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    new-instance v5, Lio/sentry/p3;

    sget-object v10, Lio/sentry/protocol/H;->COMPONENT:Lio/sentry/protocol/H;

    invoke-direct {v5, v4, v10, v9, v13}, Lio/sentry/p3;-><init>(Ljava/lang/String;Lio/sentry/protocol/H;Ljava/lang/String;LO02;)V

    invoke-virtual {v0, v5, v6}, Lio/sentry/M1;->x(Lio/sentry/p3;Lio/sentry/q3;)Lio/sentry/r0;

    move-result-object v0

    goto :goto_17

    :goto_18
    if-nez v16, :cond_1a

    goto :goto_19

    :cond_1a
    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    const/4 v5, 0x0

    iput-object v5, v0, Lio/sentry/android/core/performance/g;->s:Lio/sentry/protocol/w;

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    iput-object v5, v0, Lio/sentry/android/core/performance/g;->t:Ljava/lang/String;

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v0

    iput-object v5, v0, Lio/sentry/android/core/performance/g;->u:Ljava/lang/String;

    :goto_19
    new-instance v0, Lio/sentry/k3;

    invoke-direct {v0}, Lio/sentry/k3;-><init>()V

    iput-object v14, v0, Lio/sentry/k3;->d:Ljava/lang/String;

    if-eqz v17, :cond_1d

    if-nez v18, :cond_1d

    iget-object v5, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v5}, Lio/sentry/android/core/SentryAndroidOptions;->isEnableStandaloneAppStartTracing()Z

    move-result v5

    if-nez v5, :cond_1d

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_1b

    const-string v5, "app.start.cold"

    :goto_1a
    move-object v13, v5

    goto :goto_1b

    :cond_1b
    const-string v5, "app.start.warm"

    goto :goto_1a

    :goto_1b
    invoke-virtual/range {v19 .. v19}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    if-eqz v5, :cond_1c

    const-string v5, "Cold Start"

    :goto_1c
    move-object v14, v5

    goto :goto_1d

    :cond_1c
    const-string v5, "Warm Start"

    goto :goto_1c

    :goto_1d
    sget-object v16, Lio/sentry/w0;->SENTRY:Lio/sentry/w0;

    move-object/from16 v17, v0

    move-object/from16 v15, v20

    move-object/from16 v19, v21

    invoke-interface/range {v12 .. v17}, Lio/sentry/p0;->q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object v0

    move-object/from16 v16, v12

    move-object/from16 v21, v17

    iput-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->j:Lio/sentry/p0;

    const/4 v5, 0x0

    invoke-virtual {v1, v5}, Lio/sentry/android/core/ActivityLifecycleIntegration;->c(Lio/sentry/b2;)V

    goto :goto_1e

    :cond_1d
    move-object/from16 v16, v12

    move-object/from16 v19, v21

    move-object/from16 v21, v0

    :goto_1e
    const-string v0, " initial display"

    invoke-virtual {v4, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    sget-object v20, Lio/sentry/w0;->SENTRY:Lio/sentry/w0;

    const-string v17, "ui.load.initial_display"

    invoke-interface/range {v16 .. v21}, Lio/sentry/p0;->q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object v0

    invoke-virtual {v8, v2, v0}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v5, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->f:Z

    if-eqz v5, :cond_1e

    iget-object v5, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->i:Lio/sentry/K;

    if-eqz v5, :cond_1e

    iget-object v5, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v5, :cond_1e

    const-string v5, " full display"

    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    const-string v17, "ui.load.full_display"

    invoke-interface/range {v16 .. v21}, Lio/sentry/p0;->q(Ljava/lang/String;Ljava/lang/String;Lio/sentry/b2;Lio/sentry/w0;Lio/sentry/k3;)Lio/sentry/p0;

    move-result-object v4

    move-object/from16 v12, v16

    :try_start_4
    invoke-virtual {v7, v2, v4}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v5}, Lio/sentry/U2;->getExecutorService()Lio/sentry/l0;

    move-result-object v5

    new-instance v6, Lhr2;

    invoke-direct {v6, v1, v4, v0}, Lhr2;-><init>(Lio/sentry/android/core/ActivityLifecycleIntegration;Lio/sentry/p0;Lio/sentry/p0;)V

    const-wide/16 v7, 0x61a8

    invoke-interface {v5, v7, v8, v6}, Lio/sentry/l0;->a(JLjava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v0

    iput-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->p:Ljava/util/concurrent/Future;
    :try_end_4
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_1f

    :catch_3
    move-exception v0

    iget-object v4, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v4}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v6, "Failed to call the executor. Time to full display span will not be finished automatically. Did you call Sentry.close()?"

    invoke-interface {v4, v5, v6, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_1f

    :cond_1e
    move-object/from16 v12, v16

    :goto_1f
    iget-object v0, v1, Lio/sentry/android/core/ActivityLifecycleIntegration;->c:Lio/sentry/M1;

    new-instance v4, Lio/sentry/android/core/g;

    const/4 v5, 0x0

    invoke-direct {v4, v5, v1, v12}, Lio/sentry/android/core/g;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v5, 0x0

    invoke-static {v5, v4}, Lio/sentry/S1;->c(Lio/sentry/K1;Lio/sentry/I1;)V

    invoke-virtual {v3, v2, v12}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1f
    return-void
.end method
