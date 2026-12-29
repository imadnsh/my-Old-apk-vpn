.class public final LkI0;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lhg;


# direct methods
.method public constructor <init>(LH11;LE11;Ljava/lang/ref/WeakReference;)V
    .locals 1

    const-string v0, "legacyModuleRegistry"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lhg;

    invoke-direct {v0, p1, p2, p3}, Lhg;-><init>(LH11;LE11;Ljava/lang/ref/WeakReference;)V

    iput-object v0, p0, LkI0;->a:Lhg;

    return-void
.end method


# virtual methods
.method public final a()LD11;
    .locals 1

    iget-object v0, p0, LkI0;->a:Lhg;

    iget-object v0, v0, Lhg;->b:LqK1;

    iget-object v0, v0, LqK1;->c:LD11;

    return-object v0
.end method

.method public final b()V
    .locals 9

    iget-object v0, p0, LkI0;->a:Lhg;

    iget-object v0, v0, Lhg;->b:LqK1;

    const-string v1, "\u274c Cannot install JSI interop: "

    const-string v2, "[ExpoModulesCore] "

    monitor-enter v0

    :try_start_0
    iget-object v3, v0, LqK1;->d:Lexpo/modules/kotlin/jni/JSIContext;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    sget-object v1, LSF;->a:LT41;

    const-string v2, "\u26a0\ufe0f JSI interop was already installed"

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LxS0;->d:LxS0;

    invoke-virtual {v1, v3, v2, v4}, LT41;->t(LxS0;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto/16 :goto_4

    :cond_0
    :try_start_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ".installJSIContext"

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lth0;->h(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    new-instance v2, Lexpo/modules/kotlin/jni/JSIContext;

    invoke-direct {v2}, Lexpo/modules/kotlin/jni/JSIContext;-><init>()V

    iput-object v2, v0, LqK1;->d:Lexpo/modules/kotlin/jni/JSIContext;

    iget-object v2, v0, LqK1;->a:Ljava/lang/ref/WeakReference;

    invoke-virtual {v2}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/bridge/ReactApplicationContext;

    if-nez v2, :cond_1

    goto/16 :goto_3

    :cond_1
    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactContext;->getJavaScriptContextHolder()Lcom/facebook/react/bridge/JavaScriptContextHolder;

    move-result-object v3

    if-eqz v3, :cond_5

    invoke-virtual {v3}, Lcom/facebook/react/bridge/JavaScriptContextHolder;->get()J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    const-wide/16 v7, 0x0

    cmp-long v5, v5, v7

    if-eqz v5, :cond_2

    goto :goto_0

    :cond_2
    move-object v3, v4

    :goto_0
    if-nez v3, :cond_3

    sget-object v2, LSF;->a:LT41;

    const-string v3, "\u274c Cannot install JSI interop - JS runtime pointer is null"

    invoke-virtual {v2, v3, v4}, LT41;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :catchall_1
    move-exception v2

    goto :goto_2

    :cond_3
    invoke-virtual {v3}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactContext;->isBridgeless()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-virtual {v0}, LqK1;->a()Lexpo/modules/kotlin/jni/JSIContext;

    move-result-object v3

    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object v2

    invoke-interface {v2}, Lcom/facebook/react/bridge/CatalystInstance;->getRuntimeExecutor()Lcom/facebook/react/bridge/RuntimeExecutor;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3, v0, v5, v6, v2}, Lexpo/modules/kotlin/jni/JSIContext;->h(LqK1;JLcom/facebook/react/bridge/RuntimeExecutor;)V

    goto :goto_1

    :cond_4
    invoke-virtual {v0}, LqK1;->a()Lexpo/modules/kotlin/jni/JSIContext;

    move-result-object v3

    invoke-virtual {v2}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object v2

    invoke-interface {v2}, Lcom/facebook/react/bridge/CatalystInstance;->getJSCallInvokerHolder()Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;

    move-result-object v2

    const-string v7, "null cannot be cast to non-null type com.facebook.react.turbomodule.core.CallInvokerHolderImpl"

    invoke-static {v2, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Lcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;

    invoke-virtual {v3, v0, v5, v6, v2}, Lexpo/modules/kotlin/jni/JSIContext;->g(LqK1;JLcom/facebook/react/turbomodule/core/CallInvokerHolderImpl;)V

    :goto_1
    sget-object v2, LSF;->a:LT41;

    const-string v3, "\u2705 JSI interop was installed"

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LxS0;->c:LxS0;

    invoke-virtual {v2, v5, v3, v4}, LT41;->t(LxS0;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_3

    :goto_2
    :try_start_3
    sget-object v3, LSF;->a:LT41;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1, v2}, LT41;->p(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :cond_5
    :goto_3
    :try_start_4
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    monitor-exit v0

    return-void

    :catchall_2
    move-exception v1

    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_4
    monitor-exit v0

    throw v1
.end method
