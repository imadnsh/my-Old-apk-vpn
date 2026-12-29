.class public final Lcom/adapty/internal/utils/LifecycleManager;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/DefaultLifecycleObserver;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/utils/LifecycleManager$StateCallback;,
        Lcom/adapty/internal/utils/LifecycleManager$ActivityCallbacks;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001:\u0002 !B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000b\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u0008H\u0002\u00a2\u0006\u0004\u0008\u000c\u0010\nJ\r\u0010\r\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\r\u0010\nJ\u0017\u0010\u0010\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\u00082\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0011J\u0013\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u0013\u00a2\u0006\u0004\u0008\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0017R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u001aR\u0016\u0010\u001b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u001cR\u001a\u0010\u001e\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u001d8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001e\u0010\u001f\u00a8\u0006\""
    }
    d2 = {
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "Landroidx/lifecycle/DefaultLifecycleObserver;",
        "Landroid/app/Application;",
        "app",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "<init>",
        "(Landroid/app/Application;Lcom/adapty/internal/data/cache/CacheRepository;)V",
        "LTi2;",
        "initInternal",
        "()V",
        "allowActivateOnce",
        "allowActivate",
        "init",
        "LXN0;",
        "owner",
        "onStart",
        "(LXN0;)V",
        "onStop",
        "Ly90;",
        "",
        "onActivateAllowed",
        "()Ly90;",
        "Landroid/app/Application;",
        "Lcom/adapty/internal/utils/LifecycleManager$StateCallback;",
        "stateCallback",
        "Lcom/adapty/internal/utils/LifecycleManager$StateCallback;",
        "isFirstStart",
        "Z",
        "LW31;",
        "isActivateAllowed",
        "LW31;",
        "ActivityCallbacks",
        "StateCallback",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final app:Landroid/app/Application;

.field private final isActivateAllowed:LW31;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LW31;"
        }
    .end annotation
.end field

.field private isFirstStart:Z

.field public stateCallback:Lcom/adapty/internal/utils/LifecycleManager$StateCallback;


# direct methods
.method public constructor <init>(Landroid/app/Application;Lcom/adapty/internal/data/cache/CacheRepository;)V
    .locals 1

    const-string v0, "app"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/utils/LifecycleManager;->app:Landroid/app/Application;

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/adapty/internal/utils/LifecycleManager;->isFirstStart:Z

    invoke-virtual {p2}, Lcom/adapty/internal/data/cache/CacheRepository;->hasLocalProfile()Z

    move-result p2

    xor-int/2addr p1, p2

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-static {p1}, LGa2;->d(Ljava/lang/Object;)Lg02;

    move-result-object p1

    iput-object p1, p0, Lcom/adapty/internal/utils/LifecycleManager;->isActivateAllowed:LW31;

    return-void
.end method

.method public static synthetic a(Lcom/adapty/internal/utils/LifecycleManager;)V
    .locals 0

    invoke-static {p0}, Lcom/adapty/internal/utils/LifecycleManager;->init$lambda$0(Lcom/adapty/internal/utils/LifecycleManager;)V

    return-void
.end method

.method public static final synthetic access$allowActivateOnce(Lcom/adapty/internal/utils/LifecycleManager;)V
    .locals 0

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleManager;->allowActivateOnce()V

    return-void
.end method

.method private final allowActivate()V
    .locals 3

    iget-object v0, p0, Lcom/adapty/internal/utils/LifecycleManager;->isActivateAllowed:LW31;

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    check-cast v0, Lg02;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method

.method private final allowActivateOnce()V
    .locals 1

    iget-boolean v0, p0, Lcom/adapty/internal/utils/LifecycleManager;->isFirstStart:Z

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleManager;->allowActivate()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/adapty/internal/utils/LifecycleManager;->isFirstStart:Z

    :cond_0
    return-void
.end method

.method private static final init$lambda$0(Lcom/adapty/internal/utils/LifecycleManager;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleManager;->initInternal()V

    return-void
.end method

.method private final initInternal()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/internal/utils/LifecycleManager;->app:Landroid/app/Application;

    new-instance v1, Lcom/adapty/internal/utils/LifecycleManager$initInternal$1;

    invoke-direct {v1, p0}, Lcom/adapty/internal/utils/LifecycleManager$initInternal$1;-><init>(Lcom/adapty/internal/utils/LifecycleManager;)V

    invoke-virtual {v0, v1}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V

    sget-object v0, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    iget-object v1, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    invoke-virtual {v1, p0}, LZN0;->a(LWN0;)V

    iget-object v0, v0, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    iget-object v0, v0, LZN0;->d:LFN0;

    sget-object v1, LFN0;->c:LFN0;

    invoke-virtual {v0, v1}, LFN0;->a(LFN0;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleManager;->allowActivateOnce()V

    :cond_0
    return-void
.end method


# virtual methods
.method public final init()V
    .locals 3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-direct {p0}, Lcom/adapty/internal/utils/LifecycleManager;->initInternal()V

    return-void

    :cond_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v1, LPP;

    const/16 v2, 0x18

    invoke-direct {v1, p0, v2}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final onActivateAllowed()Ly90;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/utils/LifecycleManager;->isActivateAllowed:LW31;

    new-instance v1, Lcom/adapty/internal/utils/LifecycleManager$onActivateAllowed$$inlined$filter$1;

    invoke-direct {v1, v0}, Lcom/adapty/internal/utils/LifecycleManager$onActivateAllowed$$inlined$filter$1;-><init>(Ly90;)V

    new-instance v0, LO90;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LO90;-><init>(Ly90;I)V

    return-object v0
.end method

.method public onStart(LXN0;)V
    .locals 1

    const-string v0, "owner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-super {p0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onStart(LXN0;)V

    iget-object p1, p0, Lcom/adapty/internal/utils/LifecycleManager;->stateCallback:Lcom/adapty/internal/utils/LifecycleManager$StateCallback;

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lcom/adapty/internal/utils/LifecycleManager$StateCallback;->onGoForeground()V

    :cond_0
    return-void
.end method

.method public onStop(LXN0;)V
    .locals 1

    const-string v0, "owner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/utils/LifecycleManager;->stateCallback:Lcom/adapty/internal/utils/LifecycleManager$StateCallback;

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lcom/adapty/internal/utils/LifecycleManager$StateCallback;->onGoBackground()V

    :cond_0
    invoke-super {p0, p1}, Landroidx/lifecycle/DefaultLifecycleObserver;->onStop(LXN0;)V

    return-void
.end method
