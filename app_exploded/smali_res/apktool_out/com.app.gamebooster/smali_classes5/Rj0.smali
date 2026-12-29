.class public abstract LRj0;
.super Landroid/app/Service;
.source "SourceFile"

# interfaces
.implements LPj0;


# static fields
.field public static b:Landroid/os/PowerManager$WakeLock;


# instance fields
.field public final a:Ljava/util/concurrent/CopyOnWriteArraySet;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;-><init>()V

    iput-object v0, p0, LRj0;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 0

    return-void
.end method

.method public final b(I)V
    .locals 1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v0, p0, LRj0;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArraySet;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    :cond_0
    return-void
.end method

.method public final c()Lcom/facebook/react/bridge/ReactContext;
    .locals 2

    invoke-static {}, LZI;->r()Z

    move-result v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.ReactApplication"

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LSy1;

    check-cast v0, Lcom/app/gamebooster/MainApplication;

    invoke-virtual {v0}, Lcom/app/gamebooster/MainApplication;->a()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object v0

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LSy1;

    check-cast v0, Lcom/app/gamebooster/MainApplication;

    iget-object v0, v0, Lcom/app/gamebooster/MainApplication;->d:LVA1;

    invoke-virtual {v0}, LUA1;->a()LnA1;

    move-result-object v0

    const-string v1, "getReactInstanceManager(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    return-object v0
.end method

.method public final d(Lcom/facebook/react/bridge/ReactContext;LMj0;)V
    .locals 2

    sget-object v0, LOj0;->g:Ljava/util/WeakHashMap;

    invoke-static {p1}, Laz0;->o(Lcom/facebook/react/bridge/ReactContext;)LOj0;

    move-result-object p1

    invoke-virtual {p1, p0}, LOj0;->a(LPj0;)V

    new-instance v0, LG7;

    const/16 v1, 0x11

    invoke-direct {v0, p1, p2, p0, v1}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    const-string v0, "intent"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final onDestroy()V
    .locals 2

    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    invoke-virtual {p0}, LRj0;->c()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_0

    sget-object v1, LOj0;->g:Ljava/util/WeakHashMap;

    invoke-static {v0}, Laz0;->o(Lcom/facebook/react/bridge/ReactContext;)LOj0;

    move-result-object v0

    iget-object v0, v0, LOj0;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v0, p0}, Ljava/util/concurrent/CopyOnWriteArraySet;->remove(Ljava/lang/Object;)Z

    :cond_0
    sget-object v0, LRj0;->b:Landroid/os/PowerManager$WakeLock;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/os/PowerManager$WakeLock;->release()V

    :cond_1
    return-void
.end method

.method public final onStartCommand(Landroid/content/Intent;II)I
    .locals 3

    invoke-virtual {p1}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object p2

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_1

    :cond_0
    const-string p2, "message"

    invoke-virtual {p1, p2}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Lcom/google/firebase/messaging/RemoteMessage;

    new-instance p2, LMj0;

    invoke-static {p1}, LRA1;->a(Lcom/google/firebase/messaging/RemoteMessage;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    sget-object p3, LQA1;->b:LQA1;

    iget-object p3, p3, LQA1;->a:Lorg/json/JSONObject;

    const-wide/32 v0, 0xea60

    if-nez p3, :cond_1

    goto :goto_0

    :cond_1
    const-string v2, "messaging_android_headless_task_timeout"

    invoke-virtual {p3, v2, v0, v1}, Lorg/json/JSONObject;->optLong(Ljava/lang/String;J)J

    move-result-wide v0

    :goto_0
    sget-object p3, LeZ;->g:LeZ;

    invoke-direct {p2, p1, v0, v1, p3}, LMj0;-><init>(Lcom/facebook/react/bridge/WritableMap;JLeZ;)V

    move-object p1, p2

    :goto_1
    if-eqz p1, :cond_5

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-static {p0}, Lbz0;->i(Landroid/content/Context;)V

    invoke-virtual {p0}, LRj0;->c()Lcom/facebook/react/bridge/ReactContext;

    move-result-object p2

    if-nez p2, :cond_3

    invoke-static {}, LZI;->r()Z

    move-result p2

    const/4 p3, 0x1

    const-string v0, "null cannot be cast to non-null type com.facebook.react.ReactApplication"

    if-eqz p2, :cond_2

    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object p2

    invoke-static {p2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LSy1;

    check-cast p2, Lcom/app/gamebooster/MainApplication;

    invoke-virtual {p2}, Lcom/app/gamebooster/MainApplication;->a()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object p2

    new-instance v0, LQj0;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p2, v1}, LQj0;-><init>(LRj0;LMj0;Ljava/lang/Object;I)V

    iget-object p1, p2, Lcom/facebook/react/runtime/ReactHostImpl;->u:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    sget-object p1, Lr62;->g:Lr62;

    new-instance p1, LHz1;

    invoke-direct {p1, p2, p3}, LHz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    iget-object p2, p2, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    invoke-static {p1, p2}, La91;->g(Ljava/util/concurrent/Callable;Ljava/util/concurrent/Executor;)Lr62;

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Landroid/app/Service;->getApplication()Landroid/app/Application;

    move-result-object p2

    invoke-static {p2, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LSy1;

    check-cast p2, Lcom/app/gamebooster/MainApplication;

    iget-object p2, p2, Lcom/app/gamebooster/MainApplication;->d:LVA1;

    invoke-virtual {p2}, LUA1;->a()LnA1;

    move-result-object p2

    const-string v0, "getReactInstanceManager(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LQj0;

    invoke-direct {v0, p0, p1, p2, p3}, LQj0;-><init>(LRj0;LMj0;Ljava/lang/Object;I)V

    iget-object p1, p2, LnA1;->r:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    sget-object p1, LnA1;->A:Ljava/lang/String;

    const-string v0, "ReactInstanceManager.createReactContextInBackground()"

    invoke-static {p1, v0}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-boolean p1, p2, LnA1;->s:Z

    if-nez p1, :cond_4

    iput-boolean p3, p2, LnA1;->s:Z

    invoke-virtual {p2}, LnA1;->k()V

    goto :goto_2

    :cond_3
    invoke-virtual {p0, p2, p1}, LRj0;->d(Lcom/facebook/react/bridge/ReactContext;LMj0;)V

    :cond_4
    :goto_2
    const/4 p1, 0x3

    return p1

    :cond_5
    const/4 p1, 0x2

    return p1
.end method
