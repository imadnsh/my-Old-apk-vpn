.class public final Lcom/facebook/react/runtime/ReactHostImpl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGz1;


# annotations
.annotation build LkV;
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010$\n\u0002\u0008\u0005\u0008\u0007\u0018\u00002\u00020\u0001:\u0001\u0010J\u0019\u0010\u0005\u001a\u00020\u00042\u0008\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\u0008H\u0003\u00a2\u0006\u0004\u0008\n\u0010\u000bR\"\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u000c8CX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\u0008\r\u0010\u000e\u00a8\u0006\u0011"
    }
    d2 = {
        "Lcom/facebook/react/runtime/ReactHostImpl;",
        "LGz1;",
        "",
        "message",
        "LTi2;",
        "setPausedInDebuggerMessage",
        "(Ljava/lang/String;)V",
        "url",
        "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;",
        "listener",
        "loadNetworkResource",
        "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V",
        "",
        "getHostMetadata",
        "()Ljava/util/Map;",
        "hostMetadata",
        "Tz1",
        "ReactAndroid_release"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# static fields
.field public static final A:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:LG40;

.field public final c:Lcom/facebook/react/fabric/ComponentFactory;

.field public final d:Ljava/util/concurrent/Executor;

.field public final e:Ljava/util/concurrent/Executor;

.field public final f:Z

.field public final g:Z

.field public final h:LBS;

.field public final i:LD9;

.field public final j:Ljava/util/HashSet;

.field public final k:Loq;

.field public l:Lcom/facebook/react/runtime/ReactInstance;

.field public final m:Loq;

.field public final n:Ljava/util/concurrent/atomic/AtomicReference;

.field public final o:Ljava/util/concurrent/atomic/AtomicReference;

.field public final p:LOw2;

.field public final q:LbA2;

.field public final r:I

.field public s:LRz1;

.field public t:LqO;

.field public final u:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public final v:Ljava/util/concurrent/CopyOnWriteArrayList;

.field public w:Lcom/facebook/react/runtime/ReactHostInspectorTarget;

.field public x:Lr62;

.field public y:Lr62;

.field public z:Lr62;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    sput-object v0, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LG40;Lcom/facebook/react/fabric/ComponentFactory;Z)V
    .locals 3

    sget-object v0, LU51;->c:Lv9;

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v1

    const-string v2, "newSingleThreadExecutor(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, Lr62;->g:Lr62;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/facebook/react/runtime/ReactHostImpl;->b:LG40;

    iput-object p3, p0, Lcom/facebook/react/runtime/ReactHostImpl;->c:Lcom/facebook/react/fabric/ComponentFactory;

    iput-object v1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    iput-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->e:Ljava/util/concurrent/Executor;

    const/4 p3, 0x1

    iput-boolean p3, p0, Lcom/facebook/react/runtime/ReactHostImpl;->f:Z

    iput-boolean p4, p0, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p3

    const-string v0, "getApplicationContext(...)"

    invoke-static {p3, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LWz1;

    invoke-direct {v0, p0}, LWz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;)V

    iget-object p2, p2, LG40;->b:LVA1;

    invoke-virtual {p2}, LVA1;->getJSMainModuleName()Ljava/lang/String;

    move-result-object p2

    if-eqz p4, :cond_0

    new-instance p4, Lqq;

    invoke-direct {p4, p3, v0, p2}, LJS;-><init>(Landroid/content/Context;LWz1;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance p4, LsG1;

    invoke-direct {p4}, LsG1;-><init>()V

    :goto_0
    iput-object p4, p0, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    new-instance p2, LD9;

    invoke-direct {p2, p1}, LD9;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lcom/facebook/react/runtime/ReactHostImpl;->i:LD9;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    new-instance p1, Loq;

    sget-object p2, Lr62;->g:Lr62;

    const/4 p2, 0x0

    invoke-static {p2}, La91;->k(Ljava/lang/Object;)Lr62;

    move-result-object p3

    invoke-direct {p1, p3}, Loq;-><init>(Lr62;)V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->k:Loq;

    new-instance p1, Loq;

    invoke-direct {p1, p2}, Loq;-><init>(Lr62;)V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->m:Loq;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicReference;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->n:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    new-instance p3, Ljava/lang/ref/WeakReference;

    invoke-direct {p3, p2}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-direct {p1, p3}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->o:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance p1, LOw2;

    const/16 p2, 0x8

    invoke-direct {p1, p2}, LOw2;-><init>(I)V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->p:LOw2;

    new-instance p2, LbA2;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    iput-object p1, p2, LbA2;->a:Ljava/lang/Object;

    sget-object p1, Lcom/facebook/react/common/LifecycleState;->a:Lcom/facebook/react/common/LifecycleState;

    iput-object p1, p2, LbA2;->b:Ljava/lang/Object;

    iput-object p2, p0, Lcom/facebook/react/runtime/ReactHostImpl;->q:LbA2;

    sget-object p1, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result p1

    iput p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->r:I

    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance p1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {p1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->v:Ljava/util/concurrent/CopyOnWriteArrayList;

    return-void
.end method

.method private final getHostMetadata()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build LkV;
    .end annotation

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->a:Landroid/content/Context;

    invoke-static {v0}, LV81;->l(Landroid/content/Context;)Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method private final loadNetworkResource(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V
    .locals 0
    .annotation build LkV;
    .end annotation

    invoke-static {p1, p2}, Ldx0;->a(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V

    return-void
.end method

.method private final setPausedInDebuggerMessage(Ljava/lang/String;)V
    .locals 3
    .annotation build LkV;
    .end annotation

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    if-nez p1, :cond_0

    invoke-interface {v0}, LBS;->n()V

    return-void

    :cond_0
    new-instance v1, Lsr2;

    const/16 v2, 0x19

    invoke-direct {v1, p0, v2}, Lsr2;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, p1, v1}, LBS;->t(Ljava/lang/String;LAS;)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/WritableNativeArray;)V
    .locals 3

    const-string v0, "moduleName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "callFunctionOnModule(\""

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", \""

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\")"

    invoke-static {p2, v1, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v0

    new-instance v1, LIb;

    const/16 v2, 0x8

    invoke-direct {v1, p1, p2, p3, v2}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    sget-object p1, Lr62;->g:Lr62;

    sget-object p1, LU51;->d:Lv9;

    iget-object p2, p0, Lcom/facebook/react/runtime/ReactHostImpl;->k:Loq;

    invoke-virtual {p2}, Loq;->a()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lr62;

    new-instance p3, LNz1;

    const/4 v2, 0x0

    invoke-direct {p3, p0, v0, v1, v2}, LNz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Ljava/lang/Object;I)V

    invoke-virtual {p2, p3, p1}, Lr62;->g(LxF;Ljava/util/concurrent/Executor;)Lr62;

    return-void
.end method

.method public final b()Lcom/facebook/react/bridge/ReactContext;
    .locals 1

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->m:Loq;

    invoke-virtual {v0}, Loq;->b()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/ReactContext;

    return-object v0
.end method

.method public final c(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;
    .locals 3

    const-class v0, Lcom/facebook/react/uimanager/UIManagerModule;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lcom/facebook/react/bridge/ReactNoCrashBridgeNotAllowedSoftException;

    const-string v1, "getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/ReactNoCrashBridgeNotAllowedSoftException;-><init>(Ljava/lang/String;)V

    const-string v1, "ReactHost"

    invoke-static {v1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftExceptionVerbose(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const-class v2, LxA1;

    invoke-virtual {p1, v2}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object p1

    check-cast p1, LxA1;

    if-eqz p1, :cond_1

    invoke-interface {p1}, LxA1;->name()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/facebook/react/runtime/ReactInstance;->e(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v1
.end method

.method public final d(Ljava/lang/String;Ljava/lang/Exception;)Lr62;
    .locals 8

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    iget-object v1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->e:Ljava/util/concurrent/Executor;

    const-string v6, "getOrCreateDestroyTask()"

    invoke-virtual {p0, v6}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    invoke-virtual {p0, v6, p1, p2}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    iget-object p2, p0, Lcom/facebook/react/runtime/ReactHostImpl;->z:Lr62;

    if-eqz p2, :cond_0

    return-object p2

    :cond_0
    const-string v4, "Destroy"

    new-instance v2, Lcn;

    const/4 v7, 0x4

    move-object v3, p0

    move-object v5, p1

    invoke-direct/range {v2 .. v7}, Lcn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const-string p1, "Resetting createReactInstance task ref"

    invoke-virtual {p0, v6, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v3, Lcom/facebook/react/runtime/ReactHostImpl;->k:Loq;

    monitor-enter p1

    :try_start_0
    invoke-virtual {p1}, Loq;->a()Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p1}, Loq;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    check-cast p2, Lr62;

    new-instance p1, LJz1;

    const/4 v4, 0x1

    invoke-direct {p1, p0, v2, v5, v4}, LJz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Lcn;Ljava/lang/String;I)V

    invoke-virtual {p2, p1, v1}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance p2, LKz1;

    const/4 v4, 0x4

    invoke-direct {p2, v2, p0, v4}, LKz1;-><init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {p1, p2, v0}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance p2, LJz1;

    invoke-direct {p2, v2, p0, v5}, LJz1;-><init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;)V

    invoke-virtual {p1, p2, v1}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance p2, LKz1;

    const/4 v1, 0x5

    invoke-direct {p2, v2, p0, v1}, LKz1;-><init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {p1, p2, v0}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance p2, LLz1;

    const/4 v0, 0x1

    invoke-direct {p2, p0, v5, v0}, LLz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;I)V

    invoke-static {p1, p2}, Lr62;->a(Lr62;LxF;)Lr62;

    move-result-object p1

    iput-object p1, v3, Lcom/facebook/react/runtime/ReactHostImpl;->z:Lr62;

    return-object p1

    :catchall_0
    move-exception v0

    move-object p2, v0

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p2
.end method

.method public final e(Ljava/lang/String;)Lr62;
    .locals 8

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->e:Ljava/util/concurrent/Executor;

    iget-object v1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    const-string v6, "getOrCreateReloadTask()"

    invoke-virtual {p0, v6}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-virtual {p0, v6, p1, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    iget-object v2, p0, Lcom/facebook/react/runtime/ReactHostImpl;->y:Lr62;

    if-eqz v2, :cond_0

    return-object v2

    :cond_0
    const-string v4, "Reload"

    new-instance v2, Lcn;

    const/4 v7, 0x4

    move-object v3, p0

    move-object v5, p1

    invoke-direct/range {v2 .. v7}, Lcn;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    const-string p1, "Resetting createReactInstance task ref"

    invoke-virtual {p0, v6, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, v3, Lcom/facebook/react/runtime/ReactHostImpl;->k:Loq;

    monitor-enter p1

    :try_start_0
    invoke-virtual {p1}, Loq;->a()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {p1}, Loq;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p1

    check-cast v4, Lr62;

    new-instance p1, LJz1;

    const/4 v6, 0x0

    invoke-direct {p1, p0, v2, v5, v6}, LJz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Lcn;Ljava/lang/String;I)V

    invoke-virtual {v4, p1, v0}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance v4, LKz1;

    invoke-direct {v4, v2, p0, v6}, LKz1;-><init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {p1, v4, v1}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance v4, LKz1;

    const/4 v6, 0x1

    invoke-direct {v4, v2, p0, v6}, LKz1;-><init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {p1, v4, v0}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance v0, LKz1;

    const/4 v4, 0x2

    invoke-direct {v0, v2, p0, v4}, LKz1;-><init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {p1, v0, v1}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance v0, LKz1;

    const/4 v4, 0x3

    invoke-direct {v0, v2, p0, v4}, LKz1;-><init>(Lcn;Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {p1, v0, v1}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    new-instance v0, LLz1;

    const/4 v2, 0x0

    invoke-direct {v0, p0, v5, v2}, LLz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;I)V

    invoke-virtual {p1, v0, v1}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    iput-object p1, v3, Lcom/facebook/react/runtime/ReactHostImpl;->y:Lr62;

    return-object p1

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final f(Ljava/lang/Exception;)V
    .locals 3

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "handleHostException(message = \""

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\")"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    iget-boolean v1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    invoke-interface {v1, p1}, Lcom/facebook/react/bridge/JSExceptionHandler;->handleException(Ljava/lang/Exception;)V

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->b:LG40;

    invoke-virtual {v1, p1}, LG40;->b(Ljava/lang/Exception;)V

    :goto_0
    const-string v1, "reason"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, Lr62;->g:Lr62;

    new-instance v1, Lmr;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v0, p1, v2}, Lmr;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    iget-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    invoke-static {v1, p1}, La91;->g(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lr62;

    return-void
.end method

.method public final g(Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ReactHost{"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->r:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v1, "}."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->p:LOw2;

    invoke-virtual {v0, p1}, LOw2;->m(Ljava/lang/String;)V

    return-void
.end method

.method public final h(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ReactHost{"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->r:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v1, "}."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ": "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/facebook/react/runtime/ReactHostImpl;->p:LOw2;

    invoke-virtual {p2, p1}, LOw2;->m(Ljava/lang/String;)V

    return-void
.end method

.method public final i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "raiseSoftException("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ")"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Lcom/facebook/react/bridge/ReactNoCrashSoftException;

    const-string v1, ": "

    invoke-static {p1, v1, p2}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1, p3}, Lcom/facebook/react/bridge/ReactNoCrashSoftException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    const-string p1, "ReactHost"

    invoke-static {p1, v0}, Lcom/facebook/react/bridge/ReactSoftExceptionLogger;->logSoftException(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method public final j(Ljava/lang/String;)Lr62;
    .locals 2

    sget-object v0, Lr62;->g:Lr62;

    new-instance v0, Ld9;

    const/16 v1, 0x9

    invoke-direct {v0, v1, p0, p1}, Ld9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    invoke-static {v0, p1}, La91;->g(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    return-object p1
.end method

.method public final k(LjA1;)V
    .locals 1

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public final l(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->n:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    if-eqz p1, :cond_0

    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->o:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public final m(Ljava/lang/String;Lcom/facebook/react/runtime/ReactInstance;)V
    .locals 4

    const-string v0, "Stopping all React Native surfaces"

    invoke-virtual {p0, p1, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    monitor-enter p1

    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LlC1;

    invoke-virtual {p2, v1}, Lcom/facebook/react/runtime/ReactInstance;->i(LlC1;)V

    new-instance v2, LeA1;

    const/4 v3, 0x5

    invoke-direct {v2, v1, v3}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-static {v2}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_0
    monitor-exit p1

    return-void

    :goto_1
    monitor-exit p1

    throw p2
.end method

.method public final n(Lcom/facebook/react/runtime/ReactInstance;)V
    .locals 3

    if-eqz p1, :cond_2

    invoke-static {}, Lcom/facebook/react/devsupport/InspectorFlags;->getFuseboxEnabled()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->w:Lcom/facebook/react/runtime/ReactHostInspectorTarget;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostInspectorTarget;->isValid()Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_0

    move v1, v2

    :cond_0
    const-string v0, "Host inspector target destroyed before instance was unregistered"

    invoke-static {v1, v0}, LR81;->l(ZLjava/lang/String;)V

    :cond_1
    invoke-virtual {p1}, Lcom/facebook/react/runtime/ReactInstance;->unregisterFromInspector()V

    :cond_2
    return-void
.end method

.method public final o(I)Lr62;
    .locals 4

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->y:Lr62;

    const-string v1, "waitThenCallGetOrCreateReactInstanceTaskWithRetries"

    if-eqz v0, :cond_0

    const-string p1, "React Native is reloading. Return reload task."

    invoke-virtual {p0, v1, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :cond_0
    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->z:Lr62;

    if-eqz v0, :cond_2

    const/4 v2, 0x4

    if-ge p1, v2, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "React Native is tearing down.Wait for teardown to finish, before trying again (try count = "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ")."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0, v1, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, LIz1;

    invoke-direct {v1, p0, p1}, LIz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    const-string p1, "executor"

    iget-object v2, p0, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    invoke-static {v2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Ln62;

    const/4 v3, 0x1

    invoke-direct {p1, v1, v3}, Ln62;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, p1, v2}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object p1

    return-object p1

    :cond_1
    const-string p1, "React Native is tearing down. Not wait for teardown to finish: reached max retries."

    const/4 v0, 0x0

    invoke-virtual {p0, v1, p1, v0}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_2
    const-string p1, "getOrCreateReactInstanceTask()"

    invoke-virtual {p0, p1}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    new-instance p1, LOz1;

    const/4 v0, 0x0

    invoke-direct {p1, p0, v0}, LOz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    iget-object v0, p0, Lcom/facebook/react/runtime/ReactHostImpl;->k:Loq;

    invoke-virtual {v0, p1}, Loq;->c(LOz1;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lr62;

    return-object p1
.end method
