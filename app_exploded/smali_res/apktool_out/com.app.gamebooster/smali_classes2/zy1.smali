.class public Lzy1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/app/Activity;

.field public final b:Ljava/lang/String;

.field public c:Ldn1;

.field public d:Lxy1;

.field public e:Lhz1;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lzy1;->a:Landroid/app/Activity;

    .line 3
    iput-object p2, p0, Lzy1;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/react/ReactActivity;Ljava/lang/String;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, Lzy1;->a:Landroid/app/Activity;

    .line 6
    iput-object p2, p0, Lzy1;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public composeLaunchOptions()Landroid/os/Bundle;
    .locals 1

    invoke-virtual {p0}, Lzy1;->getLaunchOptions()Landroid/os/Bundle;

    move-result-object v0

    return-object v0
.end method

.method public createRootView()LEB1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getContext()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lzy1;->a:Landroid/app/Activity;

    invoke-static {v0}, LR81;->m(Ljava/lang/Object;)V

    return-object v0
.end method

.method public getCurrentReactContext()Lcom/facebook/react/bridge/ReactContext;
    .locals 2

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LZI;->r()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v0, v0, Lhz1;->f:LGz1;

    if-eqz v0, :cond_0

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0

    :cond_1
    invoke-virtual {v0}, Lhz1;->c()LnA1;

    move-result-object v0

    invoke-virtual {v0}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    return-object v0
.end method

.method public getLaunchOptions()Landroid/os/Bundle;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getMainComponentName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lzy1;->b:Ljava/lang/String;

    return-object v0
.end method

.method public getPlainActivity()Landroid/app/Activity;
    .locals 1

    invoke-virtual {p0}, Lzy1;->getContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    return-object v0
.end method

.method public getReactActivity()Lcom/facebook/react/ReactActivity;
    .locals 1

    invoke-virtual {p0}, Lzy1;->getContext()Landroid/content/Context;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/ReactActivity;

    return-object v0
.end method

.method public getReactDelegate()Lhz1;
    .locals 1

    iget-object v0, p0, Lzy1;->e:Lhz1;

    return-object v0
.end method

.method public getReactHost()LGz1;
    .locals 1

    invoke-virtual {p0}, Lzy1;->getPlainActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    check-cast v0, LSy1;

    check-cast v0, Lcom/app/gamebooster/MainApplication;

    invoke-virtual {v0}, Lcom/app/gamebooster/MainApplication;->a()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v0

    return-object v0
.end method

.method public getReactInstanceManager()LnA1;
    .locals 1

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Lhz1;->c()LnA1;

    move-result-object v0

    return-object v0
.end method

.method public getReactNativeHost()LUA1;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Lzy1;->getPlainActivity()Landroid/app/Activity;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/Activity;->getApplication()Landroid/app/Application;

    move-result-object v0

    check-cast v0, LSy1;

    check-cast v0, Lcom/app/gamebooster/MainApplication;

    iget-object v0, v0, Lcom/app/gamebooster/MainApplication;->d:LVA1;

    return-object v0
.end method

.method public isFabricEnabled()Z
    .locals 1

    invoke-static {}, LZI;->t()Z

    move-result v0

    return v0
.end method

.method public isWideColorGamutEnabled()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public loadApp(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, p1}, Lhz1;->d(Ljava/lang/String;)V

    invoke-virtual {p0}, Lzy1;->getPlainActivity()Landroid/app/Activity;

    move-result-object p1

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, LZI;->r()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v0, v0, Lhz1;->g:LkC1;

    if-eqz v0, :cond_0

    check-cast v0, LlC1;

    iget-object v0, v0, LlC1;->c:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/ViewGroup;

    check-cast v0, LEB1;

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    iget-object v0, v0, Lhz1;->b:LEB1;

    :goto_0
    invoke-virtual {p1, v0}, Landroid/app/Activity;->setContentView(Landroid/view/View;)V

    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 5

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lhz1;->e:LUA1;

    iget-object v2, v0, Lhz1;->a:Landroid/app/Activity;

    invoke-static {}, LZI;->r()Z

    move-result v3

    if-eqz v3, :cond_1

    iget-object v0, v0, Lhz1;->f:LGz1;

    if-eqz v0, :cond_1

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v1, "activity"

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "onActivityResult(activity = \""

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "\", requestCode = \""

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\", resultCode = \""

    const-string v4, "\", data = \""

    invoke-static {p1, p2, v3, v4, v1}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    invoke-virtual {v1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "\")"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3, v2, p1, p2, p3}, Lcom/facebook/react/bridge/ReactContext;->onActivityResult(Landroid/app/Activity;IILandroid/content/Intent;)V

    return-void

    :cond_0
    const-string p1, "Tried to access onActivityResult while context is not ready"

    const/4 p2, 0x0

    invoke-virtual {v0, v1, p1, p2}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void

    :cond_1
    if-eqz v1, :cond_2

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v0

    const/4 v3, 0x1

    if-ne v0, v3, :cond_2

    invoke-virtual {v1}, LUA1;->a()LnA1;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0, v2, p1, p2, p3}, Lcom/facebook/react/bridge/ReactContext;->onActivityResult(Landroid/app/Activity;IILandroid/content/Intent;)V

    :cond_2
    return-void
.end method

.method public onBackPressed()Z
    .locals 4

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LZI;->r()Z

    move-result v1

    const-class v2, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    const/4 v3, 0x1

    if-eqz v1, :cond_3

    iget-object v1, v0, Lhz1;->f:LGz1;

    if-eqz v1, :cond_3

    check-cast v1, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->l:Lcom/facebook/react/runtime/ReactInstance;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    const-class v1, LxA1;

    invoke-virtual {v2, v1}, Ljava/lang/Class;->getAnnotation(Ljava/lang/Class;)Ljava/lang/annotation/Annotation;

    move-result-object v1

    check-cast v1, LxA1;

    if-eqz v1, :cond_1

    invoke-interface {v1}, LxA1;->name()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/runtime/ReactInstance;->e(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Lcom/facebook/react/modules/core/DeviceEventManagerModule;->emitHardwareBackPressed()V

    return v3

    :cond_3
    iget-object v1, v0, Lhz1;->e:LUA1;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v1

    if-ne v1, v3, :cond_6

    iget-object v0, v0, Lhz1;->e:LUA1;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, LUA1;->a()LnA1;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v1, v0, LnA1;->m:Lcom/facebook/react/bridge/BridgeReactContext;

    if-nez v1, :cond_4

    sget-object v1, LnA1;->A:Ljava/lang/String;

    const-string v2, "Instance detached from instance manager"

    invoke-static {v1, v2}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0}, LnA1;->h()V

    return v3

    :cond_4
    invoke-virtual {v1, v2}, Lcom/facebook/react/bridge/BridgeReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Lcom/facebook/react/modules/core/DeviceEventManagerModule;->emitHardwareBackPressed()V

    :cond_5
    :goto_1
    return v3

    :cond_6
    const/4 v0, 0x0

    return v0
.end method

.method public onConfigurationChanged(Landroid/content/res/Configuration;)V
    .locals 5

    iget-object p1, p0, Lzy1;->e:Lhz1;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Lhz1;->a:Landroid/app/Activity;

    invoke-static {}, LZI;->r()Z

    move-result v1

    const-class v2, Lcom/facebook/react/modules/appearance/AppearanceModule;

    const-string v3, "Required value was null."

    if-eqz v1, :cond_2

    iget-object v1, p1, Lhz1;->f:LGz1;

    if-eqz v1, :cond_2

    if-eqz v0, :cond_1

    check-cast v1, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v1}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object p1

    if-eqz p1, :cond_4

    sget-object v1, LZI;->f:LIA1;

    check-cast v1, LJA1;

    invoke-virtual {v1}, LJA1;->enableFontScaleChangesUpdatingLayout()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p1}, LZI;->D(Landroid/content/Context;)V

    :cond_0
    invoke-virtual {p1, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/modules/appearance/AppearanceModule;

    if-eqz p1, :cond_4

    invoke-virtual {p1, v0}, Lcom/facebook/react/modules/appearance/AppearanceModule;->onConfigurationChanged(Landroid/content/Context;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    iget-object v1, p1, Lhz1;->e:LUA1;

    if-eqz v1, :cond_4

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v1

    const/4 v4, 0x1

    if-ne v1, v4, :cond_4

    invoke-virtual {p1}, Lhz1;->c()LnA1;

    move-result-object p1

    if-eqz v0, :cond_3

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {p1}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1, v2}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    check-cast p1, Lcom/facebook/react/modules/appearance/AppearanceModule;

    if-eqz p1, :cond_4

    invoke-virtual {p1, v0}, Lcom/facebook/react/modules/appearance/AppearanceModule;->onConfigurationChanged(Landroid/content/Context;)V

    return-void

    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    new-instance p1, LoV0;

    const/16 v0, 0x1c

    invoke-direct {p1, p0, v0}, LoV0;-><init>(Ljava/lang/Object;I)V

    const-string v0, "ReactActivityDelegate.onCreate::init"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p1}, LoV0;->run()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception p1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public onDestroy()V
    .locals 10

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LZI;->r()Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    iget-object v1, v0, Lhz1;->g:LkC1;

    if-eqz v1, :cond_1

    check-cast v1, LlC1;

    invoke-virtual {v1}, LlC1;->c()Lcom/facebook/react/runtime/ReactHostImpl;

    move-result-object v5

    if-nez v5, :cond_0

    sget-object v1, Lr62;->g:Lr62;

    new-instance v1, Ljava/lang/IllegalStateException;

    const-string v5, "Trying to call ReactSurface.stop(), but no ReactHost is attached."

    invoke-direct {v1, v5}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, La91;->i(Ljava/lang/Exception;)Lr62;

    goto :goto_0

    :cond_0
    iget-object v6, v1, LlC1;->a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    invoke-virtual {v6}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->getSurfaceId()I

    move-result v6

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "stopSurface(surfaceId = "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, ")"

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const-string v7, "Schedule"

    invoke-virtual {v5, v6, v7}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v7, v1, LlC1;->a:Lcom/facebook/react/fabric/SurfaceHandlerBinding;

    invoke-virtual {v7}, Lcom/facebook/react/fabric/SurfaceHandlerBinding;->getSurfaceId()I

    move-result v7

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "detachSurface(surfaceId = "

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, ")"

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v7}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    iget-object v7, v5, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    monitor-enter v7

    :try_start_0
    iget-object v8, v5, Lcom/facebook/react/runtime/ReactHostImpl;->j:Ljava/util/HashSet;

    invoke-virtual {v8, v1}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v7

    iget-object v7, v5, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    new-instance v8, LMz1;

    invoke-direct {v8, v5, v6, v1, v2}, LMz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;LlC1;I)V

    iget-object v1, v5, Lcom/facebook/react/runtime/ReactHostImpl;->k:Loq;

    invoke-virtual {v1}, Loq;->a()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lr62;

    new-instance v9, LNz1;

    invoke-direct {v9, v5, v6, v8, v3}, LNz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;Ljava/lang/Object;I)V

    invoke-virtual {v1, v9, v7}, Lr62;->g(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v1

    new-instance v5, LQz1;

    invoke-direct {v5, v2}, LQz1;-><init>(I)V

    sget-object v6, LU51;->d:Lv9;

    invoke-virtual {v1, v5, v6}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v7

    throw v0

    :cond_1
    :goto_0
    iput-object v4, v0, Lhz1;->g:LkC1;

    goto :goto_2

    :cond_2
    iget-object v1, v0, Lhz1;->b:LEB1;

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v5, v1, LEB1;->a:LnA1;

    if-eqz v5, :cond_5

    iget-boolean v6, v1, LEB1;->f:Z

    if-eqz v6, :cond_5

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object v6, v5, LnA1;->a:Ljava/util/Set;

    invoke-interface {v6, v1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3

    goto :goto_1

    :cond_3
    iget-object v5, v5, LnA1;->m:Lcom/facebook/react/bridge/BridgeReactContext;

    if-eqz v5, :cond_4

    invoke-virtual {v5}, Lcom/facebook/react/bridge/BridgeReactContext;->hasActiveReactInstance()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-static {v1, v5}, LnA1;->d(LAB1;Lcom/facebook/react/bridge/ReactContext;)V

    :cond_4
    :goto_1
    iput-boolean v3, v1, LEB1;->f:Z

    :cond_5
    iput-object v4, v1, LEB1;->a:LnA1;

    iput-boolean v3, v1, LEB1;->g:Z

    iput-object v4, v0, Lhz1;->b:LEB1;

    :cond_6
    :goto_2
    invoke-static {}, LZI;->r()Z

    move-result v1

    if-eqz v1, :cond_8

    iget-object v1, v0, Lhz1;->f:LGz1;

    if-eqz v1, :cond_8

    iget-object v0, v0, Lhz1;->a:Landroid/app/Activity;

    check-cast v1, Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v2, "onHostDestroy(activity)"

    invoke-virtual {v1, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    iget-object v2, v1, Lcom/facebook/react/runtime/ReactHostImpl;->n:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/app/Activity;

    if-ne v2, v0, :cond_c

    iget-boolean v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v0, :cond_7

    iget-object v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    invoke-interface {v0, v3}, LBS;->j(Z)V

    :cond_7
    invoke-virtual {v1}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    iget-object v2, v1, Lcom/facebook/react/runtime/ReactHostImpl;->q:LbA2;

    invoke-virtual {v2, v0}, LbA2;->O(Lcom/facebook/react/bridge/ReactContext;)V

    invoke-virtual {v1, v4}, Lcom/facebook/react/runtime/ReactHostImpl;->l(Landroid/app/Activity;)V

    return-void

    :cond_8
    iget-object v1, v0, Lhz1;->e:LUA1;

    if-eqz v1, :cond_c

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v1

    if-ne v1, v2, :cond_c

    iget-object v1, v0, Lhz1;->e:LUA1;

    if-eqz v1, :cond_c

    invoke-virtual {v1}, LUA1;->a()LnA1;

    move-result-object v1

    if-eqz v1, :cond_c

    iget-object v0, v0, Lhz1;->a:Landroid/app/Activity;

    iget-object v2, v1, LnA1;->p:Landroid/app/Activity;

    if-ne v0, v2, :cond_c

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-boolean v0, v1, LnA1;->j:Z

    if-eqz v0, :cond_9

    iget-object v0, v1, LnA1;->i:LBS;

    invoke-interface {v0, v3}, LBS;->j(Z)V

    :cond_9
    monitor-enter v1

    :try_start_1
    invoke-virtual {v1}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_b

    iget-object v2, v1, LnA1;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v5, Lcom/facebook/react/common/LifecycleState;->c:Lcom/facebook/react/common/LifecycleState;

    if-ne v2, v5, :cond_a

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    sget-object v2, Lcom/facebook/react/common/LifecycleState;->b:Lcom/facebook/react/common/LifecycleState;

    iput-object v2, v1, LnA1;->b:Lcom/facebook/react/common/LifecycleState;

    goto :goto_3

    :catchall_1
    move-exception v0

    goto :goto_4

    :cond_a
    :goto_3
    iget-object v2, v1, LnA1;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v5, Lcom/facebook/react/common/LifecycleState;->b:Lcom/facebook/react/common/LifecycleState;

    if-ne v2, v5, :cond_b

    invoke-virtual {v0, v3}, Lcom/facebook/react/bridge/ReactContext;->onHostDestroy(Z)V

    :cond_b
    sget-object v0, Lcom/facebook/react/common/LifecycleState;->a:Lcom/facebook/react/common/LifecycleState;

    iput-object v0, v1, LnA1;->b:Lcom/facebook/react/common/LifecycleState;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    monitor-exit v1

    iput-object v4, v1, LnA1;->p:Landroid/app/Activity;

    return-void

    :goto_4
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v0

    :cond_c
    return-void
.end method

.method public onKeyDown(ILandroid/view/KeyEvent;)Z
    .locals 3

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lhz1;->e:LUA1;

    const-string v2, "event"

    invoke-static {p2, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/16 v2, 0x5a

    if-ne p1, v2, :cond_3

    invoke-static {}, LZI;->r()Z

    move-result p1

    const/4 v2, 0x1

    if-eqz p1, :cond_1

    iget-object p1, v0, Lhz1;->f:LGz1;

    if-eqz p1, :cond_0

    check-cast p1, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object p1, p1, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-nez p1, :cond_2

    :cond_1
    if-eqz v1, :cond_3

    invoke-virtual {v1}, LUA1;->e()Z

    move-result p1

    if-ne p1, v2, :cond_3

    invoke-virtual {v1}, LUA1;->d()Z

    move-result p1

    if-ne p1, v2, :cond_3

    :cond_2
    invoke-virtual {p2}, Landroid/view/KeyEvent;->startTracking()V

    return v2

    :cond_3
    const/4 p1, 0x0

    return p1
.end method

.method public onKeyLongPress(ILandroid/view/KeyEvent;)Z
    .locals 2

    iget-object p2, p0, Lzy1;->e:Lhz1;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p2, Lhz1;->e:LUA1;

    const/16 v1, 0x5a

    if-ne p1, v1, :cond_2

    invoke-static {}, LZI;->r()Z

    move-result p1

    const/4 v1, 0x1

    if-eqz p1, :cond_0

    iget-object p1, p2, Lhz1;->f:LGz1;

    if-eqz p1, :cond_0

    check-cast p1, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object p1, p1, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    if-eqz p1, :cond_2

    instance-of p2, p1, LsG1;

    if-nez p2, :cond_2

    invoke-interface {p1}, LBS;->x()V

    return v1

    :cond_0
    if-eqz v0, :cond_2

    invoke-virtual {v0}, LUA1;->e()Z

    move-result p1

    if-ne p1, v1, :cond_2

    invoke-virtual {v0}, LUA1;->d()Z

    move-result p1

    if-ne p1, v1, :cond_2

    invoke-virtual {v0}, LUA1;->a()LnA1;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iget-object p1, p1, LnA1;->i:LBS;

    invoke-interface {p1}, LBS;->x()V

    :cond_1
    return v1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public onKeyUp(ILandroid/view/KeyEvent;)Z
    .locals 3

    iget-object p2, p0, Lzy1;->e:Lhz1;

    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2}, Lhz1;->b()LBS;

    move-result-object v0

    if-eqz v0, :cond_3

    instance-of v1, v0, LsG1;

    if-eqz v1, :cond_0

    goto :goto_1

    :cond_0
    const/16 v1, 0x52

    const/4 v2, 0x1

    if-ne p1, v1, :cond_1

    invoke-interface {v0}, LBS;->x()V

    return v2

    :cond_1
    iget-object v1, p2, Lhz1;->d:LCU1;

    if-eqz v1, :cond_2

    iget-object p2, p2, Lhz1;->a:Landroid/app/Activity;

    invoke-virtual {p2}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object p2

    invoke-virtual {v1, p1, p2}, LCU1;->e(ILandroid/view/View;)Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    goto :goto_0

    :cond_2
    const/4 p1, 0x0

    :goto_0
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-interface {v0}, LBS;->u()V

    return v2

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return p1
.end method

.method public onNewIntent(Landroid/content/Intent;)Z
    .locals 8

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lhz1;->e:LUA1;

    invoke-static {}, LZI;->r()Z

    move-result v2

    const-class v3, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    const-string v4, "android.nfc.action.NDEF_DISCOVERED"

    const-string v5, "android.intent.action.VIEW"

    const/4 v6, 0x1

    if-eqz v2, :cond_3

    iget-object v0, v0, Lhz1;->f:LGz1;

    if-eqz v0, :cond_3

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v7

    if-eqz v7, :cond_1

    invoke-virtual {v5, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_0

    invoke-virtual {v4, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    :cond_0
    invoke-virtual {v1, v3}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    if-eqz v2, :cond_1

    invoke-virtual {v2, v7}, Lcom/facebook/react/modules/core/DeviceEventManagerModule;->emitNewIntentReceived(Landroid/net/Uri;)V

    :cond_1
    iget-object v0, v0, Lcom/facebook/react/runtime/ReactHostImpl;->n:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v1, v0, p1}, Lcom/facebook/react/bridge/ReactContext;->onNewIntent(Landroid/app/Activity;Landroid/content/Intent;)V

    return v6

    :cond_2
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "onNewIntent(intent = \""

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "\")"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Tried to access onNewIntent while context is not ready"

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return v6

    :cond_3
    if-eqz v1, :cond_8

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v0

    if-ne v0, v6, :cond_8

    invoke-virtual {v1}, LUA1;->a()LnA1;

    move-result-object v0

    if-eqz v0, :cond_7

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {v0}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    if-nez v1, :cond_4

    sget-object p1, LnA1;->A:Ljava/lang/String;

    const-string v0, "Instance detached from instance manager"

    invoke-static {p1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return v6

    :cond_4
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v7

    if-eqz v7, :cond_6

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    invoke-virtual {v4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    :cond_5
    invoke-virtual {v1, v3}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    if-eqz v2, :cond_6

    invoke-virtual {v2, v7}, Lcom/facebook/react/modules/core/DeviceEventManagerModule;->emitNewIntentReceived(Landroid/net/Uri;)V

    :cond_6
    iget-object v0, v0, LnA1;->p:Landroid/app/Activity;

    invoke-virtual {v1, v0, p1}, Lcom/facebook/react/bridge/ReactContext;->onNewIntent(Landroid/app/Activity;Landroid/content/Intent;)V

    :cond_7
    return v6

    :cond_8
    const/4 p1, 0x0

    return p1
.end method

.method public onPause()V
    .locals 10

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LZI;->r()Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v1, :cond_7

    iget-object v1, v0, Lhz1;->f:LGz1;

    if-eqz v1, :cond_7

    iget-object v0, v0, Lhz1;->a:Landroid/app/Activity;

    check-cast v1, Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v5, "onHostPause(activity)"

    invoke-virtual {v1, v5}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    iget-object v5, v1, Lcom/facebook/react/runtime/ReactHostImpl;->n:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/app/Activity;

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v6

    if-nez v0, :cond_0

    const-string v7, "null"

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v7

    :goto_0
    if-ne v0, v5, :cond_1

    goto :goto_1

    :cond_1
    move v4, v3

    :goto_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v8, "Pausing an activity that is not the current activity, this is incorrect! Current activity: "

    invoke-direct {v0, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " Paused activity: "

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, LR81;->l(ZLjava/lang/String;)V

    :cond_2
    iget-boolean v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v0, :cond_3

    iget-object v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    invoke-interface {v0, v3}, LBS;->j(Z)V

    :cond_3
    iput-object v2, v1, Lcom/facebook/react/runtime/ReactHostImpl;->t:LqO;

    iget-object v0, v1, Lcom/facebook/react/runtime/ReactHostImpl;->q:LbA2;

    invoke-virtual {v1}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    const-string v2, "ReactContext.onHostPause()"

    iget-object v3, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v3, LOw2;

    if-eqz v1, :cond_6

    iget-object v4, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v4, Lcom/facebook/react/common/LifecycleState;

    invoke-virtual {v4}, Ljava/lang/Enum;->ordinal()I

    move-result v4

    if-eqz v4, :cond_5

    const/4 v5, 0x2

    if-eq v4, v5, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v3, v2}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    goto :goto_2

    :cond_5
    const-string v4, "ReactContext.onHostResume()"

    invoke-virtual {v3, v4}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    invoke-virtual {v3, v2}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    :cond_6
    :goto_2
    sget-object v1, Lcom/facebook/react/common/LifecycleState;->b:Lcom/facebook/react/common/LifecycleState;

    iput-object v1, v0, LbA2;->b:Ljava/lang/Object;

    return-void

    :cond_7
    iget-object v1, v0, Lhz1;->e:LUA1;

    if-eqz v1, :cond_10

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v1

    if-ne v1, v4, :cond_10

    iget-object v1, v0, Lhz1;->e:LUA1;

    if-eqz v1, :cond_10

    invoke-virtual {v1}, LUA1;->a()LnA1;

    move-result-object v1

    if-eqz v1, :cond_10

    iget-object v0, v0, Lhz1;->a:Landroid/app/Activity;

    iget-boolean v5, v1, LnA1;->k:Z

    if-eqz v5, :cond_a

    iget-object v5, v1, LnA1;->p:Landroid/app/Activity;

    if-nez v5, :cond_8

    const-string v5, "ReactInstanceManager.onHostPause called with null activity"

    sget-object v6, LnA1;->A:Ljava/lang/String;

    invoke-static {v6, v5}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Thread;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object v5

    array-length v6, v5

    move v7, v3

    :goto_3
    if-ge v7, v6, :cond_8

    aget-object v8, v5, v7

    sget-object v9, LnA1;->A:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/StackTraceElement;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-static {v9, v8}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_8
    iget-object v5, v1, LnA1;->p:Landroid/app/Activity;

    if-eqz v5, :cond_9

    move v5, v4

    goto :goto_4

    :cond_9
    move v5, v3

    :goto_4
    invoke-static {v5}, LR81;->k(Z)V

    :cond_a
    iget-object v5, v1, LnA1;->p:Landroid/app/Activity;

    if-eqz v5, :cond_c

    if-ne v0, v5, :cond_b

    goto :goto_5

    :cond_b
    move v4, v3

    :goto_5
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Pausing an activity that is not the current activity, this is incorrect! Current activity: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v6, v1, LnA1;->p:Landroid/app/Activity;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " Paused activity: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, LR81;->l(ZLjava/lang/String;)V

    :cond_c
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iput-object v2, v1, LnA1;->o:LqO;

    iget-boolean v0, v1, LnA1;->j:Z

    if-eqz v0, :cond_d

    iget-object v0, v1, LnA1;->i:LBS;

    invoke-interface {v0, v3}, LBS;->j(Z)V

    :cond_d
    monitor-enter v1

    :try_start_0
    invoke-virtual {v1}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_f

    iget-object v2, v1, LnA1;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v3, Lcom/facebook/react/common/LifecycleState;->a:Lcom/facebook/react/common/LifecycleState;

    if-ne v2, v3, :cond_e

    iget-object v2, v1, LnA1;->p:Landroid/app/Activity;

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    goto :goto_6

    :catchall_0
    move-exception v0

    goto :goto_7

    :cond_e
    iget-object v2, v1, LnA1;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v3, Lcom/facebook/react/common/LifecycleState;->c:Lcom/facebook/react/common/LifecycleState;

    if-ne v2, v3, :cond_f

    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    :cond_f
    :goto_6
    sget-object v0, Lcom/facebook/react/common/LifecycleState;->b:Lcom/facebook/react/common/LifecycleState;

    iput-object v0, v1, LnA1;->b:Lcom/facebook/react/common/LifecycleState;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-void

    :goto_7
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_10
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    new-instance v0, Lxy1;

    invoke-direct {v0, p0, p1, p2, p3}, Lxy1;-><init>(Lzy1;I[Ljava/lang/String;[I)V

    invoke-virtual {p0}, Lzy1;->isFabricEnabled()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Lzy1;->getReactHost()LGz1;

    move-result-object p1

    if-eqz p1, :cond_0

    check-cast p1, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object p1, p1, Lcom/facebook/react/runtime/ReactHostImpl;->q:LbA2;

    iget-object p1, p1, LbA2;->b:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/common/LifecycleState;

    goto :goto_0

    :cond_0
    sget-object p1, Lcom/facebook/react/common/LifecycleState;->a:Lcom/facebook/react/common/LifecycleState;

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lzy1;->getReactNativeHost()LUA1;

    move-result-object p1

    invoke-virtual {p1}, LUA1;->e()Z

    move-result p2

    if-nez p2, :cond_2

    sget-object p1, Lcom/facebook/react/common/LifecycleState;->a:Lcom/facebook/react/common/LifecycleState;

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, LUA1;->a()LnA1;

    move-result-object p1

    iget-object p1, p1, LnA1;->b:Lcom/facebook/react/common/LifecycleState;

    :goto_0
    sget-object p2, Lcom/facebook/react/common/LifecycleState;->c:Lcom/facebook/react/common/LifecycleState;

    if-ne p1, p2, :cond_3

    const/4 p1, 0x0

    new-array p1, p1, [Ljava/lang/Object;

    invoke-virtual {v0, p1}, Lxy1;->invoke([Ljava/lang/Object;)V

    return-void

    :cond_3
    iput-object v0, p0, Lzy1;->d:Lxy1;

    return-void
.end method

.method public onResume()V
    .locals 7

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lhz1;->e:LUA1;

    iget-object v2, v0, Lhz1;->a:Landroid/app/Activity;

    instance-of v3, v2, LqO;

    if-eqz v3, :cond_8

    invoke-static {}, LZI;->r()Z

    move-result v3

    const/4 v4, 0x0

    const-string v5, "null cannot be cast to non-null type com.facebook.react.modules.core.DefaultHardwareBackBtnHandler"

    const/4 v6, 0x1

    if-eqz v3, :cond_3

    iget-object v0, v0, Lhz1;->f:LGz1;

    if-eqz v0, :cond_3

    invoke-static {v2, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v2

    check-cast v1, LqO;

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    iput-object v1, v0, Lcom/facebook/react/runtime/ReactHostImpl;->t:LqO;

    const-string v1, "onHostResume(activity)"

    invoke-virtual {v0, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->l(Landroid/app/Activity;)V

    iget-boolean v1, v0, Lcom/facebook/react/runtime/ReactHostImpl;->g:Z

    if-eqz v1, :cond_0

    iget-object v1, v0, Lcom/facebook/react/runtime/ReactHostImpl;->h:LBS;

    invoke-interface {v1, v6}, LBS;->j(Z)V

    :cond_0
    iget-object v1, v0, Lcom/facebook/react/runtime/ReactHostImpl;->q:LbA2;

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    iget-object v3, v1, LbA2;->b:Ljava/lang/Object;

    check-cast v3, Lcom/facebook/react/common/LifecycleState;

    sget-object v5, Lcom/facebook/react/common/LifecycleState;->c:Lcom/facebook/react/common/LifecycleState;

    if-ne v3, v5, :cond_1

    goto :goto_1

    :cond_1
    if-eqz v0, :cond_2

    iget-object v3, v1, LbA2;->a:Ljava/lang/Object;

    check-cast v3, LOw2;

    const-string v6, "ReactContext.onHostResume()"

    invoke-virtual {v3, v6}, LOw2;->m(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    :cond_2
    iput-object v5, v1, LbA2;->b:Ljava/lang/Object;

    goto :goto_1

    :cond_3
    if-eqz v1, :cond_6

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v0

    if-ne v0, v6, :cond_6

    invoke-virtual {v1}, LUA1;->a()LnA1;

    move-result-object v0

    if-eqz v0, :cond_6

    invoke-static {v2, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, v2

    check-cast v1, LqO;

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iput-object v1, v0, LnA1;->o:LqO;

    iget-object v1, v0, LnA1;->i:LBS;

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    iput-object v2, v0, LnA1;->p:Landroid/app/Activity;

    iget-boolean v3, v0, LnA1;->j:Z

    if-eqz v3, :cond_5

    invoke-virtual {v2}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v2

    invoke-virtual {v2}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v2

    sget-object v3, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v2}, Landroid/view/View;->isAttachedToWindow()Z

    move-result v3

    if-nez v3, :cond_4

    new-instance v1, LlA1;

    invoke-direct {v1, v0, v2}, LlA1;-><init>(LnA1;Landroid/view/View;)V

    invoke-virtual {v2, v1}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    goto :goto_0

    :cond_4
    invoke-interface {v1, v6}, LBS;->j(Z)V

    :cond_5
    :goto_0
    invoke-virtual {v0, v4}, LnA1;->i(Z)V

    :cond_6
    :goto_1
    iget-object v0, p0, Lzy1;->d:Lxy1;

    if-eqz v0, :cond_7

    new-array v1, v4, [Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lxy1;->invoke([Ljava/lang/Object;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lzy1;->d:Lxy1;

    :cond_7
    return-void

    :cond_8
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Host Activity `"

    const-string v3, "` does not implement DefaultHardwareBackBtnHandler"

    invoke-static {v2, v1, v3}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public onUserLeaveHint()V
    .locals 4

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lhz1;->e:LUA1;

    iget-object v2, v0, Lhz1;->a:Landroid/app/Activity;

    invoke-static {}, LZI;->r()Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v0, v0, Lhz1;->f:LGz1;

    if-eqz v0, :cond_0

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    const-string v1, "onUserLeaveHint(activity)"

    invoke-virtual {v0, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->g(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->onUserLeaveHint(Landroid/app/Activity;)V

    return-void

    :cond_0
    if-eqz v1, :cond_1

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v0

    const/4 v3, 0x1

    if-ne v0, v3, :cond_1

    invoke-virtual {v1}, LUA1;->a()LnA1;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, v0, LnA1;->p:Landroid/app/Activity;

    if-eqz v1, :cond_1

    if-ne v2, v1, :cond_1

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {v0}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0, v2}, Lcom/facebook/react/bridge/ReactContext;->onUserLeaveHint(Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public onWindowFocusChanged(Z)V
    .locals 3

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lhz1;->e:LUA1;

    invoke-static {}, LZI;->r()Z

    move-result v2

    if-eqz v2, :cond_1

    iget-object v0, v0, Lhz1;->f:LGz1;

    if-eqz v0, :cond_1

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    invoke-virtual {v0}, Lcom/facebook/react/runtime/ReactHostImpl;->b()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1, p1}, Lcom/facebook/react/bridge/ReactContext;->onWindowFocusChange(Z)V

    return-void

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "onWindowFocusChange(hasFocus = \""

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p1, "\")"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Tried to access onWindowFocusChange while context is not ready"

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    return-void

    :cond_1
    if-eqz v1, :cond_2

    invoke-virtual {v1}, LUA1;->e()Z

    move-result v0

    const/4 v2, 0x1

    if-ne v0, v2, :cond_2

    invoke-virtual {v1}, LUA1;->a()LnA1;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {v0}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Lcom/facebook/react/bridge/ReactContext;->onWindowFocusChange(Z)V

    :cond_2
    return-void
.end method

.method public requestPermissions([Ljava/lang/String;ILdn1;)V
    .locals 0

    iput-object p3, p0, Lzy1;->c:Ldn1;

    invoke-virtual {p0}, Lzy1;->getPlainActivity()Landroid/app/Activity;

    move-result-object p3

    invoke-virtual {p3, p1, p2}, Landroid/app/Activity;->requestPermissions([Ljava/lang/String;I)V

    return-void
.end method

.method public setReactRootView(LEB1;)V
    .locals 1

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, v0, Lhz1;->b:LEB1;

    return-void
.end method

.method public setReactSurface(LkC1;)V
    .locals 1

    iget-object v0, p0, Lzy1;->e:Lhz1;

    invoke-static {v0}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iput-object p1, v0, Lhz1;->g:LkC1;

    return-void
.end method
