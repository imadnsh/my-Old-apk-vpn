.class public LmI1;
.super LK8;
.source "SourceFile"

# interfaces
.implements LkI1;


# instance fields
.field public A:Ljava/lang/Throwable;

.field public final B:LGw;

.field public final C:Ljava/util/concurrent/ExecutorService;

.field public D:LHH;

.field public final E:Ljava/util/concurrent/locks/ReentrantLock;

.field public final F:Ljava/util/concurrent/locks/Condition;

.field public final G:Ljava/lang/String;

.field public final w:Lcom/facebook/react/bridge/ReactApplicationContext;

.field public final x:Llo;

.field public y:LDw;

.field public z:LEw;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;LFw;Llo;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LmI1;->w:Lcom/facebook/react/bridge/ReactApplicationContext;

    iput-object p3, p0, LmI1;->x:Llo;

    check-cast p2, LGw;

    iput-object p2, p0, LmI1;->B:LGw;

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    const-string p2, "newSingleThreadExecutor(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LmI1;->C:Ljava/util/concurrent/ExecutorService;

    new-instance p1, Ljava/util/concurrent/locks/ReentrantLock;

    invoke-direct {p1}, Ljava/util/concurrent/locks/ReentrantLock;-><init>()V

    iput-object p1, p0, LmI1;->E:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {p1}, Ljava/util/concurrent/locks/ReentrantLock;->newCondition()Ljava/util/concurrent/locks/Condition;

    move-result-object p1

    iput-object p1, p0, LmI1;->F:Ljava/util/concurrent/locks/Condition;

    const-class p1, LmI1;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LmI1;->G:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final G0(Landroidx/fragment/app/FragmentActivity;)LO5;
    .locals 2

    new-instance v0, LO5;

    iget-object v1, p0, LmI1;->C:Ljava/util/concurrent/ExecutorService;

    invoke-direct {v0, p1, v1, p0}, LO5;-><init>(Landroidx/fragment/app/FragmentActivity;Ljava/util/concurrent/Executor;LK8;)V

    iget-object p1, p0, LmI1;->x:Llo;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, LO5;->k(Llo;LTs;)V

    return-object v0
.end method

.method public final H0()Landroidx/fragment/app/FragmentActivity;
    .locals 2

    iget-object v0, p0, LmI1;->w:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->getCurrentActivity()Landroid/app/Activity;

    move-result-object v0

    instance-of v1, v0, Landroidx/fragment/app/FragmentActivity;

    if-eqz v1, :cond_0

    check-cast v0, Landroidx/fragment/app/FragmentActivity;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/NullPointerException;

    const-string v1, "Not assigned current activity"

    invoke-direct {v0, v1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public I0(LDw;)V
    .locals 0

    iput-object p1, p0, LmI1;->y:LDw;

    return-void
.end method

.method public J0(LEw;)V
    .locals 0

    iput-object p1, p0, LmI1;->z:LEw;

    return-void
.end method

.method public K0(Ljava/lang/Throwable;)V
    .locals 0

    iput-object p1, p0, LmI1;->A:Ljava/lang/Throwable;

    return-void
.end method

.method public L0()V
    .locals 3

    invoke-virtual {p0}, LmI1;->H0()Landroidx/fragment/app/FragmentActivity;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-virtual {v2}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, LeA1;

    const/16 v2, 0x8

    invoke-direct {v1, p0, v2}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    invoke-virtual {p0}, LmI1;->M0()V

    return-void

    :cond_0
    invoke-virtual {p0, v0}, LmI1;->G0(Landroidx/fragment/app/FragmentActivity;)LO5;

    return-void
.end method

.method public final M0()V
    .locals 3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "blocking thread. waiting for done UI operation."

    iget-object v1, p0, LmI1;->G:Ljava/lang/String;

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_0
    iget-object v0, p0, LmI1;->E:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->lock()V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    iget-object v2, p0, LmI1;->F:Ljava/util/concurrent/locks/Condition;

    invoke-interface {v2}, Ljava/util/concurrent/locks/Condition;->await()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto :goto_0

    :catchall_0
    move-exception v2

    invoke-interface {v0}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v2
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    :goto_0
    const-string v0, "unblocking thread."

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    new-instance v0, Lcom/facebook/react/bridge/AssertionException;

    const-string v1, "method should not be executed from MAIN thread"

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/AssertionException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public V(ILjava/lang/CharSequence;)V
    .locals 3

    const-string v0, "errString"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "code: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ", msg: "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    iget-object p1, p0, LmI1;->D:LHH;

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p1, LHH;->e:LQH;

    goto :goto_0

    :cond_0
    move-object p1, p2

    :goto_0
    const/4 v1, -0x1

    if-nez p1, :cond_1

    move p1, v1

    goto :goto_1

    :cond_1
    sget-object v2, LlI1;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v2, p1

    :goto_1
    if-eq p1, v1, :cond_4

    const/4 v1, 0x1

    if-eq p1, v1, :cond_3

    const/4 v1, 0x2

    if-ne p1, v1, :cond_2

    invoke-virtual {p0, p2, v0}, LmI1;->a(LDw;Ljava/lang/Throwable;)V

    return-void

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    invoke-virtual {p0, p2, v0}, LmI1;->g(LEw;Ljava/lang/Throwable;)V

    return-void

    :cond_4
    iget-object p1, p0, LmI1;->G:Ljava/lang/String;

    const-string p2, "No operation context available"

    invoke-static {p1, p2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public X(Ljo;)V
    .locals 12

    const-string v0, "No operation context available"

    iget-object v1, p0, LmI1;->G:Ljava/lang/String;

    const-string v2, "result"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x2

    const/4 v2, 0x1

    const/4 v3, -0x1

    const/4 v4, 0x0

    :try_start_0
    iget-object v5, p0, LmI1;->D:LHH;

    if-eqz v5, :cond_3

    iget-object v5, v5, LHH;->e:LQH;

    sget-object v6, LlI1;->a:[I

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v5, v6, v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eq v5, v3, :cond_2

    iget-object v6, p0, LmI1;->B:LGw;

    if-eq v5, v2, :cond_1

    if-ne v5, p1, :cond_0

    :try_start_1
    new-instance v5, LDw;

    iget-object v7, p0, LmI1;->D:LHH;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v7, v7, LHH;->b:Ljava/security/Key;

    iget-object v8, p0, LmI1;->D:LHH;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v8, v8, LHH;->d:[B

    invoke-virtual {v6, v7, v8}, LGw;->f(Ljava/security/Key;[B)Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, LmI1;->D:LHH;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v8, v8, LHH;->b:Ljava/security/Key;

    iget-object v9, p0, LmI1;->D:LHH;

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v9, v9, LHH;->c:[B

    invoke-virtual {v6, v8, v9}, LGw;->f(Ljava/security/Key;[B)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v5, v7, v6}, LDw;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v5, v4}, LmI1;->a(LDw;Ljava/lang/Throwable;)V

    return-void

    :catchall_0
    move-exception v5

    goto :goto_0

    :cond_0
    new-instance v5, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v5}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v5

    :cond_1
    new-instance v5, LEw;

    iget-object v7, p0, LmI1;->D:LHH;

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v7, v7, LHH;->b:Ljava/security/Key;

    new-instance v8, Ljava/lang/String;

    iget-object v9, p0, LmI1;->D:LHH;

    invoke-static {v9}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v9, v9, LHH;->d:[B

    sget-object v10, Lfw;->a:Ljava/nio/charset/Charset;

    invoke-direct {v8, v9, v10}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-virtual {v6, v8, v7}, LGw;->h(Ljava/lang/String;Ljava/security/Key;)[B

    move-result-object v7

    iget-object v8, p0, LmI1;->D:LHH;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v8, v8, LHH;->b:Ljava/security/Key;

    new-instance v9, Ljava/lang/String;

    iget-object v11, p0, LmI1;->D:LHH;

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v11, v11, LHH;->c:[B

    invoke-direct {v9, v11, v10}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    invoke-virtual {v6, v9, v8}, LGw;->h(Ljava/lang/String;Ljava/security/Key;)[B

    move-result-object v8

    invoke-direct {v5, v7, v8, v6}, LEw;-><init>([B[BLFw;)V

    invoke-virtual {p0, v5, v4}, LmI1;->g(LEw;Ljava/lang/Throwable;)V

    return-void

    :cond_2
    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_3
    new-instance v5, Ljava/lang/NullPointerException;

    const-string v6, "Crypto context is not assigned yet."

    invoke-direct {v5, v6}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    iget-object v6, p0, LmI1;->D:LHH;

    if-eqz v6, :cond_4

    iget-object v6, v6, LHH;->e:LQH;

    goto :goto_1

    :cond_4
    move-object v6, v4

    :goto_1
    if-nez v6, :cond_5

    move v6, v3

    goto :goto_2

    :cond_5
    sget-object v7, LlI1;->a:[I

    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v6, v7, v6

    :goto_2
    if-eq v6, v3, :cond_8

    if-eq v6, v2, :cond_7

    if-ne v6, p1, :cond_6

    invoke-virtual {p0, v4, v5}, LmI1;->a(LDw;Ljava/lang/Throwable;)V

    goto :goto_3

    :cond_6
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_7
    invoke-virtual {p0, v4, v5}, LmI1;->g(LEw;Ljava/lang/Throwable;)V

    goto :goto_3

    :cond_8
    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_3
    return-void
.end method

.method public final a(LDw;Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, LmI1;->E:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    :try_start_0
    invoke-virtual {p0, p1}, LmI1;->I0(LDw;)V

    invoke-virtual {p0, p2}, LmI1;->K0(Ljava/lang/Throwable;)V

    iget-object p1, p0, LmI1;->F:Ljava/util/concurrent/locks/Condition;

    invoke-interface {p1}, Ljava/util/concurrent/locks/Condition;->signalAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw p1
.end method

.method public final b(LHH;)V
    .locals 3

    iput-object p1, p0, LmI1;->D:LHH;

    const-string v0, "keyguard"

    iget-object v1, p0, LmI1;->w:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {v1, v0}, Lcom/facebook/react/bridge/ReactContext;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v2, "null cannot be cast to non-null type android.app.KeyguardManager"

    invoke-static {v0, v2}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/app/KeyguardManager;

    invoke-virtual {v0}, Landroid/app/KeyguardManager;->isKeyguardSecure()Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1c

    if-lt v0, v2, :cond_1

    const-string v0, "android.permission.USE_BIOMETRIC"

    invoke-virtual {v1, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_1
    const-string v0, "android.permission.USE_FINGERPRINT"

    invoke-virtual {v1, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v0

    if-nez v0, :cond_2

    :goto_0
    invoke-virtual {p0}, LmI1;->L0()V

    return-void

    :cond_2
    :goto_1
    new-instance v0, Lcom/oblador/keychain/exceptions/CryptoFailedException;

    const-string v1, "Could not start biometric Authentication. No permissions granted."

    invoke-direct {v0, v1}, Ljava/security/GeneralSecurityException;-><init>(Ljava/lang/String;)V

    iget-object p1, p1, LHH;->e:LQH;

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    const/4 v1, 0x0

    if-eqz p1, :cond_4

    const/4 v2, 0x1

    if-ne p1, v2, :cond_3

    invoke-virtual {p0, v1, v0}, LmI1;->a(LDw;Ljava/lang/Throwable;)V

    return-void

    :cond_3
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_4
    invoke-virtual {p0, v1, v0}, LmI1;->g(LEw;Ljava/lang/Throwable;)V

    return-void
.end method

.method public c()LDw;
    .locals 1

    iget-object v0, p0, LmI1;->y:LDw;

    return-object v0
.end method

.method public e()LEw;
    .locals 1

    iget-object v0, p0, LmI1;->z:LEw;

    return-object v0
.end method

.method public final g(LEw;Ljava/lang/Throwable;)V
    .locals 1

    iget-object v0, p0, LmI1;->E:Ljava/util/concurrent/locks/ReentrantLock;

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->lock()V

    :try_start_0
    invoke-virtual {p0, p1}, LmI1;->J0(LEw;)V

    invoke-virtual {p0, p2}, LmI1;->K0(Ljava/lang/Throwable;)V

    iget-object p1, p0, LmI1;->F:Ljava/util/concurrent/locks/Condition;

    invoke-interface {p1}, Ljava/util/concurrent/locks/Condition;->signalAll()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, Ljava/util/concurrent/locks/ReentrantLock;->unlock()V

    throw p1
.end method

.method public getError()Ljava/lang/Throwable;
    .locals 1

    iget-object v0, p0, LmI1;->A:Ljava/lang/Throwable;

    return-object v0
.end method
