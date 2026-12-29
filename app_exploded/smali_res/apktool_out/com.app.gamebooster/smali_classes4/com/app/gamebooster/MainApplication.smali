.class public final Lcom/app/gamebooster/MainApplication;
.super Landroid/app/Application;
.source "SourceFile"

# interfaces
.implements LSy1;
.implements LhT1;
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "Lcom/app/gamebooster/MainApplication;",
        "Landroid/app/Application;",
        "LSy1;",
        "LhT1;",
        "Landroid/app/Application$ActivityLifecycleCallbacks;",
        "<init>",
        "()V",
        "uj1",
        "app_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static volatile e:Z

.field public static final f:Ljava/util/concurrent/CopyOnWriteArraySet;


# instance fields
.field public a:I

.field public b:Z

.field public c:Z

.field public final d:LVA1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    sput-object v0, Lcom/app/gamebooster/MainApplication;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    return-void
.end method

.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    new-instance v0, LVA1;

    new-instance v1, LkV0;

    invoke-direct {v1, p0}, LkV0;-><init>(Lcom/app/gamebooster/MainApplication;)V

    invoke-direct {v0, p0, v1}, LVA1;-><init>(Lcom/app/gamebooster/MainApplication;LkV0;)V

    iput-object v0, p0, Lcom/app/gamebooster/MainApplication;->d:LVA1;

    return-void
.end method

.method public static safedk_MainApplication_onCreate_4a85c2972568624f9c21b362fbd30385(Lcom/app/gamebooster/MainApplication;)V
    .locals 8
    .param p0, "p0"    # Lcom/app/gamebooster/MainApplication;

    sget-object v0, Lio/sentry/android/core/performance/g;->z:Lio/sentry/android/core/performance/g;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v2

    iget-object v3, v2, Lio/sentry/android/core/performance/g;->f:Lio/sentry/android/core/performance/h;

    iget-wide v4, v3, Lio/sentry/android/core/performance/h;->c:J

    const-wide/16 v6, 0x0

    cmp-long v4, v4, v6

    if-nez v4, :cond_0

    invoke-virtual {v3, v0, v1}, Lio/sentry/android/core/performance/h;->f(J)V

    invoke-virtual {v2, p0}, Lio/sentry/android/core/performance/g;->h(Landroid/app/Application;)V

    :cond_0
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    sget-object v0, LwN;->f:LwN;

    sget-object v1, LwN;->g:LjU;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    new-instance v1, LjV0;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LjV0;-><init>(Ljava/lang/Object;I)V

    monitor-enter v0

    :try_start_0
    new-instance v2, LbI0;

    invoke-direct {v2}, LbI0;-><init>()V

    sget-object v3, LwN;->g:LjU;

    if-nez v3, :cond_6

    iget-object v3, v2, LbI0;->a:LjU;

    sput-object v3, LwN;->g:LjU;

    invoke-virtual {v1, v2}, LjV0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v2, LbI0;->a:LjU;

    invoke-virtual {v1}, LjU;->h()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    :goto_0
    invoke-virtual {p0, p0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    sget-object v0, Laz0;->f:Ljava/util/ArrayList;

    if-nez v0, :cond_3

    sget-object v0, LD40;->b:Lv42;

    invoke-static {}, LpY0;->r()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LTj1;

    invoke-interface {v2}, LTj1;->d()Ljava/util/List;

    move-result-object v2

    const-string v3, "createApplicationLifecycleListeners(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-static {v2, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_1

    :cond_2
    sput-object v1, Laz0;->f:Ljava/util/ArrayList;

    move-object v0, v1

    :cond_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LQQ0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_2

    :cond_4
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    invoke-static {}, Lio/sentry/android/core/performance/g;->c()Lio/sentry/android/core/performance/g;

    move-result-object v2

    iget-object v2, v2, Lio/sentry/android/core/performance/g;->f:Lio/sentry/android/core/performance/h;

    invoke-virtual {v2}, Lio/sentry/android/core/performance/h;->c()Z

    move-result v3

    if-eqz v3, :cond_5

    const-class v3, Lcom/app/gamebooster/MainApplication;

    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    const-string v4, ".onCreate"

    invoke-virtual {v3, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v2, Lio/sentry/android/core/performance/h;->a:Ljava/lang/String;

    iput-wide v0, v2, Lio/sentry/android/core/performance/h;->d:J

    :cond_5
    return-void

    :catchall_0
    move-exception v1

    goto :goto_3

    :cond_6
    :try_start_1
    new-instance v1, Lorg/koin/core/error/KoinApplicationAlreadyStartedException;

    const-string v2, "A Koin Application has already been started"

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    monitor-exit v0

    throw v1
.end method


# virtual methods
.method public final a()Lcom/facebook/react/runtime/ReactHostImpl;
    .locals 8

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "getApplicationContext(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Lcom/app/gamebooster/MainApplication;->b(Landroid/content/Context;)V

    sget v0, LVA1;->f:I

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "reactNativeHost"

    iget-object v2, p0, Lcom/app/gamebooster/MainApplication;->d:LVA1;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LU51;->j:Lcom/facebook/react/runtime/ReactHostImpl;

    if-nez v1, :cond_2

    iget-object v1, v2, LVA1;->d:Ljava/util/ArrayList;

    invoke-virtual {v2}, LVA1;->d()Z

    move-result v3

    new-instance v4, LG40;

    new-instance v5, Ljava/lang/ref/WeakReference;

    invoke-direct {v5, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-direct {v4, v5, v2}, LG40;-><init>(Ljava/lang/ref/WeakReference;LVA1;)V

    new-instance v5, Lcom/facebook/react/fabric/ComponentFactory;

    invoke-direct {v5}, Lcom/facebook/react/fabric/ComponentFactory;-><init>()V

    invoke-static {v5}, Lcom/facebook/react/defaults/DefaultComponentsRegistry;->register(Lcom/facebook/react/fabric/ComponentFactory;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_0
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lio/sentry/react/expo/a;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_0
    new-instance v6, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-direct {v6, v0, v4, v5, v3}, Lcom/facebook/react/runtime/ReactHostImpl;-><init>(Landroid/content/Context;LG40;Lcom/facebook/react/fabric/ComponentFactory;Z)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/react/expo/a;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    :cond_1
    new-instance v0, LH40;

    const/4 v1, 0x0

    invoke-direct {v0, v2, v3, v1}, LH40;-><init>(LVA1;ZI)V

    iget-object v1, v6, Lcom/facebook/react/runtime/ReactHostImpl;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    sput-object v6, LU51;->j:Lcom/facebook/react/runtime/ReactHostImpl;

    :cond_2
    sget-object v0, LU51;->j:Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v1, "null cannot be cast to non-null type com.facebook.react.ReactHost"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final declared-synchronized b(Landroid/content/Context;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lcom/app/gamebooster/MainApplication;->c:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    monitor-exit p0

    return-void

    :cond_0
    :try_start_1
    sget-object v0, LhP;->a:LtG1;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    const-string v0, "stable"

    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v0, v1}, Ljava/lang/String;->toUpperCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "toUpperCase(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LtG1;->valueOf(Ljava/lang/String;)LtG1;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/IllegalArgumentException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    :try_start_3
    sget-object v0, LtG1;->a:LtG1;

    :goto_0
    const-string v1, "<set-?>"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, LhP;->a:LtG1;

    invoke-static {p1}, LU51;->w(Landroid/content/Context;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/app/gamebooster/MainApplication;->c:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    :try_start_4
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public final onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 0

    const-string p2, "activity"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onActivityDestroyed(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onActivityPaused(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onActivityResumed(Landroid/app/Activity;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "outState"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final onActivityStarted(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget p1, p0, Lcom/app/gamebooster/MainApplication;->a:I

    const/4 v0, 0x1

    add-int/2addr p1, v0

    iput p1, p0, Lcom/app/gamebooster/MainApplication;->a:I

    if-ne p1, v0, :cond_0

    iget-boolean p1, p0, Lcom/app/gamebooster/MainApplication;->b:Z

    if-nez p1, :cond_0

    sput-boolean v0, Lcom/app/gamebooster/MainApplication;->e:Z

    sget-object p1, Lcom/app/gamebooster/MainApplication;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Luj1;

    iget-object v0, v0, Luj1;->a:Lcom/app/gamebooster/features/overlay/OverlayService;

    sget v1, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->f()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onActivityStopped(Landroid/app/Activity;)V
    .locals 3

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/app/Activity;->isChangingConfigurations()Z

    move-result p1

    iput-boolean p1, p0, Lcom/app/gamebooster/MainApplication;->b:Z

    iget v0, p0, Lcom/app/gamebooster/MainApplication;->a:I

    add-int/lit8 v0, v0, -0x1

    iput v0, p0, Lcom/app/gamebooster/MainApplication;->a:I

    if-nez v0, :cond_0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    sput-boolean p1, Lcom/app/gamebooster/MainApplication;->e:Z

    sget-object p1, Lcom/app/gamebooster/MainApplication;->f:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Luj1;

    iget-object v0, v0, Luj1;->a:Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v1, v0, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    sget-object v2, Lyi1;->a:Lyi1;

    invoke-virtual {v1, v2}, Lgz2;->m(LRi1;)V

    invoke-virtual {v0}, Lcom/app/gamebooster/features/overlay/OverlayService;->n()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 3

    const-string v0, "newConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroid/app/Application;->onConfigurationChanged(Landroid/content/res/Configuration;)V

    sget-object p1, Laz0;->f:Ljava/util/ArrayList;

    if-nez p1, :cond_1

    sget-object p1, LD40;->b:Lv42;

    invoke-static {}, LpY0;->r()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LTj1;

    invoke-interface {v1}, LTj1;->d()Ljava/util/List;

    move-result-object v1

    const-string v2, "createApplicationLifecycleListeners(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v1, v0}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    sput-object v0, Laz0;->f:Ljava/util/ArrayList;

    move-object p1, v0

    :cond_1
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LQQ0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lpc1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    goto :goto_1

    :cond_3
    return-void
.end method

.method public final onCreate()V
    .locals 1

    const-string v0, "SafeDK|SafeDK: App> Lcom/app/gamebooster/MainApplication;->onCreate()V"

    invoke-static {v0}, Lcom/safedk/android/utils/Logger;->d(Ljava/lang/String;)I

    invoke-static {p0}, Lcom/safedk/android/internal/DexBridge;->appClassOnCreateBefore(Landroid/app/Application;)V

    invoke-static {p0}, Lcom/app/gamebooster/MainApplication;->safedk_MainApplication_onCreate_4a85c2972568624f9c21b362fbd30385(Lcom/app/gamebooster/MainApplication;)V

    return-void
.end method
