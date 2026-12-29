.class public abstract LUA1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final synthetic b:I


# instance fields
.field public final a:Landroid/app/Application;

.field private mReactInstanceManager:LnA1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, LYM0;->a:[LYM0;

    return-void
.end method

.method public constructor <init>(Landroid/app/Application;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUA1;->a:Landroid/app/Application;

    return-void
.end method


# virtual methods
.method public final declared-synchronized a()LnA1;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LUA1;->mReactInstanceManager:LnA1;

    if-nez v0, :cond_0

    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->INIT_REACT_RUNTIME_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->GET_REACT_INSTANCE_MANAGER_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    invoke-virtual {p0}, LUA1;->createReactInstanceManager()LnA1;

    move-result-object v0

    iput-object v0, p0, LUA1;->mReactInstanceManager:LnA1;

    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->GET_REACT_INSTANCE_MANAGER_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v0, p0, LUA1;->mReactInstanceManager:LnA1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public b()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public c()LTA1;
    .locals 2

    new-instance v0, LTA1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    return-object v0
.end method

.method public createReactInstanceManager()LnA1;
    .locals 21

    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->BUILD_REACT_INSTANCE_MANAGER_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    invoke-virtual/range {p0 .. p0}, LUA1;->getBaseReactInstanceManagerBuilder()LoA1;

    move-result-object v0

    sget-object v1, Lcom/facebook/react/bridge/ReactMarkerConstants;->BUILD_REACT_INSTANCE_MANAGER_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v1}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    iget-object v3, v0, LoA1;->e:Landroid/app/Application;

    if-eqz v3, :cond_a

    iget-object v1, v0, LoA1;->i:Lcom/facebook/react/common/LifecycleState;

    sget-object v2, Lcom/facebook/react/common/LifecycleState;->c:Lcom/facebook/react/common/LifecycleState;

    if-eq v1, v2, :cond_9

    iget-boolean v1, v0, LoA1;->f:Z

    if-nez v1, :cond_1

    iget-object v1, v0, LoA1;->b:Ljava/lang/String;

    if-nez v1, :cond_1

    iget-object v1, v0, LoA1;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "JS Bundle File or Asset URL has to be provided when dev support is disabled"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    iget-object v1, v0, LoA1;->d:Ljava/lang/String;

    if-nez v1, :cond_3

    iget-object v1, v0, LoA1;->b:Ljava/lang/String;

    if-nez v1, :cond_3

    iget-object v1, v0, LoA1;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Either MainModulePath or JS Bundle File needs to be provided"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    :goto_1
    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-static {}, LV81;->k()Ljava/lang/String;

    iget-object v2, v0, LoA1;->b:Ljava/lang/String;

    iget-object v4, v0, LoA1;->k:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    const/4 v5, 0x0

    if-nez v4, :cond_5

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v4, "getApplicationContext(...)"

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, LnA1;->A:Ljava/lang/String;

    :try_start_0
    invoke-static {v5, v1}, Lcom/facebook/soloader/SoLoader;->f(ILandroid/content/Context;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    sget-object v1, Lcom/facebook/hermes/reactexecutor/HermesExecutor;->a:LXj0;

    sget-object v1, Lcom/facebook/hermes/reactexecutor/HermesExecutor;->b:Ljava/lang/String;

    if-nez v1, :cond_4

    const-string v1, "hermes"

    invoke-static {v1}, Lcom/facebook/soloader/SoLoader;->m(Ljava/lang/String;)V

    const-string v1, "hermes_executor"

    invoke-static {v1}, Lcom/facebook/soloader/SoLoader;->m(Ljava/lang/String;)V

    const-string v1, "Release"

    sput-object v1, Lcom/facebook/hermes/reactexecutor/HermesExecutor;->b:Ljava/lang/String;

    :cond_4
    new-instance v1, LYj0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V
    :try_end_1
    .catch Ljava/lang/UnsatisfiedLinkError; {:try_start_1 .. :try_end_1} :catch_0

    :goto_2
    move-object v4, v1

    goto :goto_3

    :catch_0
    sget-object v1, LoA1;->t:Ljava/lang/String;

    const-string v4, "Unable to load Hermes. Your application is not built correctly and will fail to execute"

    invoke-static {v1, v4}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v1, 0x0

    goto :goto_2

    :catch_1
    move-exception v0

    new-instance v1, Ljava/lang/RuntimeException;

    invoke-direct {v1, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v1

    :cond_5
    :goto_3
    iget-object v1, v0, LoA1;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    if-nez v1, :cond_6

    if-eqz v2, :cond_6

    sget-object v1, Lcom/facebook/react/bridge/JSBundleLoader;->Companion:Lcom/facebook/react/bridge/JSBundleLoader$Companion;

    invoke-virtual {v1, v3, v2, v5}, Lcom/facebook/react/bridge/JSBundleLoader$Companion;->createAssetLoader(Landroid/content/Context;Ljava/lang/String;Z)Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object v1

    :cond_6
    move-object v5, v1

    iget-object v6, v0, LoA1;->d:Ljava/lang/String;

    iget-object v7, v0, LoA1;->a:Ljava/util/ArrayList;

    iget-boolean v8, v0, LoA1;->f:Z

    iget-object v1, v0, LoA1;->g:LKS;

    if-nez v1, :cond_7

    new-instance v1, LON;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    :cond_7
    move-object v9, v1

    iget-boolean v10, v0, LoA1;->h:Z

    iget-object v11, v0, LoA1;->i:Lcom/facebook/react/common/LifecycleState;

    if-eqz v11, :cond_8

    iget-object v12, v0, LoA1;->j:Lcom/facebook/react/bridge/JSExceptionHandler;

    iget v13, v0, LoA1;->l:I

    iget v14, v0, LoA1;->m:I

    iget-object v15, v0, LoA1;->n:Lcom/facebook/react/bridge/UIManagerProvider;

    iget-object v1, v0, LoA1;->o:LqB1;

    iget-object v2, v0, LoA1;->p:LTA1;

    move-object/from16 v16, v1

    iget-object v1, v0, LoA1;->q:LqS;

    move-object/from16 v18, v1

    iget-object v1, v0, LoA1;->r:Lyw;

    iget-object v0, v0, LoA1;->s:LTm1;

    move-object/from16 v17, v2

    new-instance v2, LnA1;

    move-object/from16 v20, v0

    move-object/from16 v19, v1

    invoke-direct/range {v2 .. v20}, LnA1;-><init>(Landroid/app/Application;Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;Ljava/lang/String;Ljava/util/List;ZLKS;ZLcom/facebook/react/common/LifecycleState;Lcom/facebook/react/bridge/JSExceptionHandler;IILcom/facebook/react/bridge/UIManagerProvider;LqB1;LTA1;LqS;Lyw;LTm1;)V

    return-object v2

    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Initial lifecycle state was not set"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Activity needs to be set if initial lifecycle state is resumed"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Application property has not been set with this builder"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public abstract d()Z
.end method

.method public final declared-synchronized e()Z
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LUA1;->mReactInstanceManager:LnA1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final getApplication()Landroid/app/Application;
    .locals 1

    iget-object v0, p0, LUA1;->a:Landroid/app/Application;

    return-object v0
.end method

.method public getBaseReactInstanceManagerBuilder()LoA1;
    .locals 5

    sget-object v0, LnA1;->A:Ljava/lang/String;

    new-instance v0, LoA1;

    invoke-direct {v0}, LoA1;-><init>()V

    const-string v1, "application"

    iget-object v2, p0, LUA1;->a:Landroid/app/Application;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v2, v0, LoA1;->e:Landroid/app/Application;

    invoke-virtual {p0}, LUA1;->getJSMainModuleName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "jsMainModulePath"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, LoA1;->d:Ljava/lang/String;

    invoke-virtual {p0}, LUA1;->d()Z

    move-result v1

    iput-boolean v1, v0, LoA1;->f:Z

    invoke-virtual {p0}, LUA1;->getDevSupportManagerFactory()LKS;

    move-result-object v1

    iput-object v1, v0, LoA1;->g:LKS;

    invoke-virtual {p0}, LUA1;->getDevLoadingViewManager()LqS;

    move-result-object v1

    iput-object v1, v0, LoA1;->q:LqS;

    invoke-virtual {p0}, LUA1;->b()Z

    move-result v1

    iput-boolean v1, v0, LoA1;->h:Z

    invoke-virtual {p0}, LUA1;->c()LTA1;

    move-result-object v1

    iput-object v1, v0, LoA1;->p:LTA1;

    invoke-virtual {p0}, LUA1;->getJSExceptionHandler()Lcom/facebook/react/bridge/JSExceptionHandler;

    move-result-object v1

    iput-object v1, v0, LoA1;->j:Lcom/facebook/react/bridge/JSExceptionHandler;

    invoke-virtual {p0}, LUA1;->getRedBoxHandler()LSE1;

    invoke-virtual {p0}, LUA1;->getJavaScriptExecutorFactory()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    move-result-object v1

    iput-object v1, v0, LoA1;->k:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    invoke-virtual {p0}, LUA1;->getUIManagerProvider()Lcom/facebook/react/bridge/UIManagerProvider;

    move-result-object v1

    iput-object v1, v0, LoA1;->n:Lcom/facebook/react/bridge/UIManagerProvider;

    sget-object v1, Lcom/facebook/react/common/LifecycleState;->a:Lcom/facebook/react/common/LifecycleState;

    iput-object v1, v0, LoA1;->i:Lcom/facebook/react/common/LifecycleState;

    invoke-virtual {p0}, LUA1;->getReactPackageTurboModuleManagerDelegateBuilder()LqB1;

    move-result-object v1

    iput-object v1, v0, LoA1;->o:LqB1;

    invoke-virtual {p0}, LUA1;->getChoreographerProvider()Lyw;

    move-result-object v1

    iput-object v1, v0, LoA1;->r:Lyw;

    invoke-virtual {p0}, LUA1;->getPausedInDebuggerOverlayManager()LTm1;

    move-result-object v1

    iput-object v1, v0, LoA1;->s:LTm1;

    invoke-virtual {p0}, LUA1;->getPackages()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LmB1;

    const-string v3, "reactPackage"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v0, LoA1;->a:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LUA1;->getJSBundleFile()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const-string v3, "assets://"

    if-eqz v1, :cond_2

    const/4 v4, 0x0

    invoke-static {v1, v3, v4}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v3

    if-eqz v3, :cond_1

    iput-object v1, v0, LoA1;->b:Ljava/lang/String;

    iput-object v2, v0, LoA1;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    return-object v0

    :cond_1
    sget-object v3, Lcom/facebook/react/bridge/JSBundleLoader;->Companion:Lcom/facebook/react/bridge/JSBundleLoader$Companion;

    invoke-virtual {v3, v1}, Lcom/facebook/react/bridge/JSBundleLoader$Companion;->createFileLoader(Ljava/lang/String;)Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object v1

    const-string v3, "jsBundleLoader"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v1, v0, LoA1;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    iput-object v2, v0, LoA1;->b:Ljava/lang/String;

    return-object v0

    :cond_2
    invoke-virtual {p0}, LUA1;->getBundleAssetName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v3, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, LoA1;->b:Ljava/lang/String;

    iput-object v2, v0, LoA1;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    return-object v0
.end method

.method public getBundleAssetName()Ljava/lang/String;
    .locals 1

    const-string v0, "index.android.bundle"

    return-object v0
.end method

.method public getChoreographerProvider()Lyw;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getDevLoadingViewManager()LqS;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getDevSupportManagerFactory()LKS;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getJSBundleFile()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getJSExceptionHandler()Lcom/facebook/react/bridge/JSExceptionHandler;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getJSMainModuleName()Ljava/lang/String;
    .locals 1

    const-string v0, "index.android"

    return-object v0
.end method

.method public getJavaScriptExecutorFactory()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public abstract getPackages()Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LmB1;",
            ">;"
        }
    .end annotation
.end method

.method public getPausedInDebuggerOverlayManager()LTm1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getReactPackageTurboModuleManagerDelegateBuilder()LqB1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getRedBoxHandler()LSE1;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public getUIManagerProvider()Lcom/facebook/react/bridge/UIManagerProvider;
    .locals 1

    new-instance v0, LSA1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    return-object v0
.end method
