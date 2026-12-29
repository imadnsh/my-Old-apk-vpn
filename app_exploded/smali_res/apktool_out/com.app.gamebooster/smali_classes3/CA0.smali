.class public final LCA0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/AutoCloseable;


# static fields
.field public static final j:Ljava/util/concurrent/atomic/AtomicBoolean;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Lty2;

.field public final c:LXm0;

.field public final d:Ljava/util/concurrent/atomic/AtomicReference;

.field public final e:Landroid/content/Context;

.field public f:Ljava/util/Set;

.field public g:I

.field public final h:Ljava/util/concurrent/ExecutorService;

.field public final i:Ljava/util/HashSet;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    sput-object v0, LCA0;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;LBA0;LXm0;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LCA0;->a:Ljava/lang/Object;

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    new-instance v0, Lty2;

    new-instance v1, LQy;

    invoke-direct {v1}, LQy;-><init>()V

    invoke-direct {v0, v1}, Lty2;-><init>(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance v0, Lty2;

    new-instance v1, LW81;

    const/16 v2, 0xf

    invoke-direct {v1, v2}, LW81;-><init>(I)V

    invoke-direct {v0, v1}, Lty2;-><init>(Ljava/lang/Object;)V

    :goto_0
    iput-object v0, p0, LCA0;->b:Lty2;

    new-instance v1, LAA0;

    invoke-direct {v1, p0}, LAA0;-><init>(LCA0;)V

    invoke-static {v1}, Ljava/util/concurrent/Executors;->newCachedThreadPool(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ExecutorService;

    move-result-object v1

    iput-object v1, p0, LCA0;->h:Ljava/util/concurrent/ExecutorService;

    iput-object p1, p0, LCA0;->e:Landroid/content/Context;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    iput-object p1, p0, LCA0;->d:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p3, p0, LCA0;->c:LXm0;

    check-cast p3, LVm0;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object p1

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object p2

    :try_start_0
    sget-object v1, LXm0;->d9:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroid/os/Parcel;->writeInterfaceToken(Ljava/lang/String;)V

    iget-object p3, p3, LVm0;->a:Landroid/os/IBinder;

    const/4 v1, 0x2

    const/4 v2, 0x0

    invoke-interface {p3, v1, p1, p2, v2}, Landroid/os/IBinder;->transact(ILandroid/os/Parcel;Landroid/os/Parcel;I)Z

    invoke-virtual {p2}, Landroid/os/Parcel;->readException()V

    invoke-virtual {p2}, Landroid/os/Parcel;->createStringArrayList()Ljava/util/ArrayList;

    move-result-object p3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V

    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    const-string p2, "ISOLATE_TERMINATION"

    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    const-string p2, "JS_FEATURE_ISOLATE_TERMINATION"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_1
    const-string p2, "WASM_FROM_ARRAY_BUFFER"

    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_2

    const-string p2, "JS_FEATURE_PROMISE_RETURN"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const-string p2, "JS_FEATURE_PROVIDE_CONSUME_ARRAY_BUFFER"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const-string p2, "JS_FEATURE_WASM_COMPILATION"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_2
    const-string p2, "ISOLATE_MAX_HEAP_SIZE_LIMIT"

    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_3

    const-string p2, "JS_FEATURE_ISOLATE_MAX_HEAP_SIZE"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_3
    const-string p2, "EVALUATE_WITHOUT_TRANSACTION_LIMIT"

    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_4

    const-string p2, "JS_FEATURE_EVALUATE_WITHOUT_TRANSACTION_LIMIT"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_4
    const-string p2, "CONSOLE_MESSAGING"

    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_5

    const-string p2, "JS_FEATURE_CONSOLE_MESSAGING"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_5
    const-string p2, "ISOLATE_CLIENT"

    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_6

    const-string p2, "JS_FEATURE_ISOLATE_CLIENT"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_6
    const-string p2, "EVALUATE_FROM_FD"

    invoke-interface {p3, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_7

    const-string p2, "JS_FEATURE_EVALUATE_FROM_FD"

    invoke-virtual {p1, p2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_7
    iput-object p1, p0, LCA0;->i:Ljava/util/HashSet;

    new-instance p1, Ljava/util/HashSet;

    invoke-direct {p1}, Ljava/util/HashSet;-><init>()V

    iput-object p1, p0, LCA0;->f:Ljava/util/Set;

    const/4 p1, 0x1

    iput p1, p0, LCA0;->g:I

    iget-object p1, v0, Lty2;->a:Ljava/lang/Object;

    check-cast p1, LRy;

    invoke-interface {p1}, LRy;->a()V

    return-void

    :catchall_0
    move-exception p3

    invoke-virtual {p2}, Landroid/os/Parcel;->recycle()V

    invoke-virtual {p1}, Landroid/os/Parcel;->recycle()V

    throw p3
.end method

.method public static c(Landroid/content/Context;)Lyt;
    .locals 5

    invoke-static {p0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Landroid/webkit/WebView;->getCurrentWebViewPackage()Landroid/content/pm/PackageInfo;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {}, Landroid/webkit/WebView;->getCurrentWebViewPackage()Landroid/content/pm/PackageInfo;

    move-result-object v1

    if-eqz v1, :cond_2

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v2, v3, :cond_0

    invoke-static {v1}, LlF;->f(Landroid/content/pm/PackageInfo;)J

    move-result-wide v1

    goto :goto_0

    :cond_0
    iget v1, v1, Landroid/content/pm/PackageInfo;->versionCode:I

    int-to-long v1, v1

    :goto_0
    const-wide/32 v3, 0x1da8c600

    cmp-long v3, v1, v3

    if-gez v3, :cond_1

    const-wide/32 v3, 0x1d82a9c0

    cmp-long v3, v3, v1

    if-gtz v3, :cond_2

    const-wide/32 v3, 0x1d842700

    cmp-long v1, v1, v3

    if-gez v1, :cond_2

    :cond_1
    new-instance v1, Landroid/content/ComponentName;

    iget-object v0, v0, Landroid/content/pm/PackageInfo;->packageName:Ljava/lang/String;

    const-string v2, "org.chromium.android_webview.js_sandbox.service.JsSandboxService0"

    invoke-direct {v1, v0, v2}, Landroid/content/ComponentName;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0}, Landroid/content/Intent;-><init>()V

    invoke-virtual {v0, v1}, Landroid/content/Intent;->setComponent(Landroid/content/ComponentName;)Landroid/content/Intent;

    new-instance v1, Lzg;

    const/16 v2, 0xf

    invoke-direct {v1, v2, p0, v0}, Lzg;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {v1}, LyB2;->v(Lwt;)Lyt;

    move-result-object p0

    return-object p0

    :cond_2
    new-instance p0, Landroidx/javascriptengine/SandboxUnsupportedException;

    const-string v0, "The system does not support JavaScriptSandbox"

    invoke-direct {p0, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final close()V
    .locals 5

    iget-object v0, p0, LCA0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, LCA0;->g:I

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    iget-object v1, p0, LCA0;->d:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LBA0;

    if-eqz v1, :cond_1

    iget-object v3, p0, LCA0;->e:Landroid/content/Context;

    invoke-virtual {v3, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    :cond_1
    sget-object v1, LCA0;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iput v2, p0, LCA0;->g:I

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, LCA0;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_1
    iget-object v0, p0, LCA0;->f:Ljava/util/Set;

    sget-object v2, Ljava/util/Collections;->EMPTY_SET:Ljava/util/Set;

    iput-object v2, p0, LCA0;->f:Ljava/util/Set;

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LwA0;

    new-instance v2, LFr;

    const/4 v3, 0x2

    const-string v4, "sandbox closed"

    invoke-direct {v2, v3, v4}, LFr;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v2}, LwA0;->h(LFr;)Z

    goto :goto_0

    :cond_2
    iget-object v0, p0, LCA0;->h:Ljava/util/concurrent/ExecutorService;

    invoke-interface {v0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    return-void

    :catchall_1
    move-exception v0

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v1
.end method

.method public final e()LwA0;
    .locals 3

    new-instance v0, LV81;

    const/16 v1, 0x1a

    invoke-direct {v0, v1}, LV81;-><init>(I)V

    iget-object v1, p0, LCA0;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget v2, p0, LCA0;->g:I

    invoke-static {v2}, LLz;->A(I)I

    move-result v2

    if-eqz v2, :cond_2

    const/4 v0, 0x1

    if-eq v2, v0, :cond_1

    const/4 v0, 0x2

    if-eq v2, v0, :cond_0

    new-instance v0, Ljava/lang/AssertionError;

    const-string v2, "unreachable"

    invoke-direct {v0, v2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Cannot create isolate in closed sandbox"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    const-string v0, "sandbox was dead before call to createIsolate"

    invoke-static {p0, v0}, LwA0;->e(LCA0;Ljava/lang/String;)LwA0;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :cond_2
    :try_start_1
    invoke-static {p0, v0}, LwA0;->c(LCA0;LV81;)LwA0;

    move-result-object v0
    :try_end_1
    .catch Landroid/os/DeadObjectException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    :goto_0
    :try_start_2
    invoke-virtual {p0, v0}, LCA0;->h(Ljava/lang/Exception;)V

    instance-of v2, v0, Ljava/lang/RuntimeException;

    if-eqz v2, :cond_3

    check-cast v0, Ljava/lang/RuntimeException;

    goto :goto_1

    :cond_3
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    move-object v0, v2

    :goto_1
    throw v0

    :catch_2
    move-exception v0

    invoke-virtual {p0, v0}, LCA0;->h(Ljava/lang/Exception;)V

    const-string v0, "sandbox found dead during call to createIsolate"

    invoke-static {p0, v0}, LwA0;->e(LCA0;Ljava/lang/String;)LwA0;

    move-result-object v0

    :goto_2
    iget-object v2, p0, LCA0;->f:Ljava/util/Set;

    invoke-interface {v2, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    monitor-exit v1

    return-object v0

    :goto_3
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method public final finalize()V
    .locals 1

    :try_start_0
    iget-object v0, p0, LCA0;->b:Lty2;

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, LRy;

    invoke-interface {v0}, LRy;->g()V

    invoke-virtual {p0}, LCA0;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    return-void

    :catchall_0
    move-exception v0

    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    throw v0
.end method

.method public final g(LV81;LvA0;)LRm0;
    .locals 2

    iget-object p1, p0, LCA0;->a:Ljava/lang/Object;

    monitor-enter p1

    :try_start_0
    const-string v0, "JS_FEATURE_ISOLATE_CLIENT"

    iget-object v1, p0, LCA0;->i:Ljava/util/HashSet;

    invoke-virtual {v1, v0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, LCA0;->c:LXm0;

    check-cast v0, LVm0;

    invoke-virtual {v0, p2}, LVm0;->g(LTm0;)LRm0;

    move-result-object p2

    monitor-exit p1

    return-object p2

    :catchall_0
    move-exception p2

    goto :goto_0

    :cond_0
    const-string p2, "JS_FEATURE_ISOLATE_MAX_HEAP_SIZE"

    iget-object v0, p0, LCA0;->i:Ljava/util/HashSet;

    invoke-virtual {v0, p2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, LCA0;->c:LXm0;

    check-cast p2, LVm0;

    invoke-virtual {p2}, LVm0;->h()LRm0;

    move-result-object p2

    monitor-exit p1

    return-object p2

    :cond_1
    iget-object p2, p0, LCA0;->c:LXm0;

    check-cast p2, LVm0;

    invoke-virtual {p2}, LVm0;->f()LRm0;

    move-result-object p2

    monitor-exit p1

    return-object p2

    :goto_0
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final h(Ljava/lang/Exception;)V
    .locals 2

    instance-of v0, p1, Landroid/os/DeadObjectException;

    const-string v1, "JavaScriptSandbox"

    if-eqz v0, :cond_0

    const-string v0, "Sandbox died before or during during remote call"

    invoke-static {v1, v0, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_0

    :cond_0
    const-string v0, "Killing sandbox due to exception"

    invoke-static {v1, v0, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_0
    iget-object p1, p0, LCA0;->d:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LBA0;

    iget-object v0, p0, LCA0;->e:Landroid/content/Context;

    if-eqz p1, :cond_1

    invoke-virtual {v0, p1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    :cond_1
    invoke-static {v0}, LeM;->N(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object p1

    new-instance v0, LPP;

    const/16 v1, 0x15

    invoke-direct {v0, p0, v1}, LPP;-><init>(Ljava/lang/Object;I)V

    invoke-interface {p1, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final i()V
    .locals 4

    iget-object v0, p0, LCA0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget v1, p0, LCA0;->g:I

    const/4 v2, 0x1

    if-eq v1, v2, :cond_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    const/4 v1, 0x2

    iput v1, p0, LCA0;->g:I

    iget-object v1, p0, LCA0;->d:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LBA0;

    if-eqz v1, :cond_1

    iget-object v2, p0, LCA0;->e:Landroid/content/Context;

    invoke-virtual {v2, v1}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v1, p0, LCA0;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_1
    iget-object v0, p0, LCA0;->f:Ljava/util/Set;

    const/4 v2, 0x0

    new-array v3, v2, [LwA0;

    invoke-interface {v0, v3}, Ljava/util/Set;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LwA0;

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    array-length v1, v0

    :goto_0
    if-ge v2, v1, :cond_2

    aget-object v3, v0, v2

    invoke-virtual {v3}, LwA0;->i()LFr;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    return-void

    :catchall_1
    move-exception v0

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :goto_1
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v1
.end method
