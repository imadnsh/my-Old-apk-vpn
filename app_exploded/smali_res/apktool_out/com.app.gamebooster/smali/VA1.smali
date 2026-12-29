.class public final LVA1;
.super LwP;
.source "SourceFile"


# static fields
.field public static final synthetic f:I


# instance fields
.field public final c:LkV0;

.field public final d:Ljava/util/ArrayList;

.field public final e:Lbi;


# direct methods
.method public constructor <init>(Lcom/app/gamebooster/MainApplication;LkV0;)V
    .locals 2

    invoke-direct {p0, p1}, LUA1;-><init>(Landroid/app/Application;)V

    iput-object p2, p0, LVA1;->c:LkV0;

    sget-object p1, LD40;->b:Lv42;

    invoke-static {}, LpY0;->r()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTj1;

    invoke-interface {v0}, LTj1;->a()Ljava/util/List;

    move-result-object v0

    const-string v1, "createReactNativeHostHandlers(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Ljava/lang/Iterable;

    invoke-static {v0, p2}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    goto :goto_0

    :cond_0
    iput-object p2, p0, LVA1;->d:Ljava/util/ArrayList;

    new-instance p1, Lbi;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LcU1;-><init>(I)V

    iput-object p1, p0, LVA1;->e:Lbi;

    return-void
.end method


# virtual methods
.method public final b()Z
    .locals 1

    iget-object v0, p0, LVA1;->c:LkV0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x1

    return v0
.end method

.method public final c()LTA1;
    .locals 2

    iget-object v0, p0, LVA1;->c:LkV0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LTA1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LTA1;-><init>(I)V

    return-object v0
.end method

.method public final createReactInstanceManager()LnA1;
    .locals 4

    invoke-virtual {p0}, LVA1;->d()Z

    move-result v0

    iget-object v1, p0, LVA1;->d:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/react/expo/a;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_0

    :cond_0
    invoke-super {p0}, LUA1;->createReactInstanceManager()LnA1;

    move-result-object v2

    const-string v3, "createReactInstanceManager(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/react/expo/a;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_1

    :cond_1
    new-instance v1, LH40;

    const/4 v3, 0x1

    invoke-direct {v1, p0, v0, v3}, LH40;-><init>(LVA1;ZI)V

    iget-object v0, v2, LnA1;->r:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    const-class v0, LUA1;

    const-string v1, "mReactInstanceManager"

    invoke-virtual {v0, v1}, Ljava/lang/Class;->getDeclaredField(Ljava/lang/String;)Ljava/lang/reflect/Field;

    move-result-object v0

    invoke-virtual {v0, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    iget-object v1, p0, LVA1;->c:LkV0;

    invoke-virtual {v0, v1, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2
.end method

.method public final d()Z
    .locals 3

    iget-object v0, p0, LVA1;->d:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    new-instance v1, LSB0;

    const/16 v2, 0x1b

    invoke-direct {v1, v2}, LSB0;-><init>(I)V

    invoke-static {v0, v1}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    invoke-static {v0}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0

    :cond_0
    iget-object v0, p0, LVA1;->c:LkV0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    return v0
.end method

.method public final g(Ljava/lang/String;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LVA1;->e:Lbi;

    invoke-virtual {v0, p1}, LcU1;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/reflect/Method;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const-class v1, LUA1;

    invoke-virtual {v1, p1, v2}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    invoke-virtual {v0, p1, v1}, LcU1;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object p1, p0, LVA1;->c:LkV0;

    invoke-virtual {v1, p1, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final getBundleAssetName()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LVA1;->d:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    new-instance v1, LWA1;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LWA1;-><init>(LVA1;I)V

    invoke-static {v0, v1}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    invoke-static {v0}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "getBundleAssetName"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    :cond_0
    return-object v0
.end method

.method public final getDevSupportManagerFactory()LKS;
    .locals 3

    iget-object v0, p0, LVA1;->d:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    new-instance v1, LSB0;

    const/16 v2, 0x1a

    invoke-direct {v1, v2}, LSB0;-><init>(I)V

    invoke-static {v0, v1}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    invoke-static {v0}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKS;

    if-nez v0, :cond_0

    const-string v0, "getDevSupportManagerFactory"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKS;

    :cond_0
    return-object v0
.end method

.method public final getJSBundleFile()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, LVA1;->d:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    new-instance v1, LWA1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LWA1;-><init>(LVA1;I)V

    invoke-static {v0, v1}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    invoke-static {v0}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-nez v0, :cond_0

    const-string v0, "getJSBundleFile"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    :cond_0
    return-object v0
.end method

.method public final getJSMainModuleName()Ljava/lang/String;
    .locals 1

    const-string v0, "getJSMainModuleName"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public final getJavaScriptExecutorFactory()Lcom/facebook/react/bridge/JavaScriptExecutorFactory;
    .locals 3

    iget-object v0, p0, LVA1;->d:Ljava/util/ArrayList;

    invoke-static {v0}, Ltz;->I0(Ljava/lang/Iterable;)Loi;

    move-result-object v0

    new-instance v1, LSB0;

    const/16 v2, 0x1c

    invoke-direct {v1, v2}, LSB0;-><init>(I)V

    invoke-static {v0, v1}, LuQ1;->p0(LpQ1;Lkotlin/jvm/functions/Function1;)LU70;

    move-result-object v0

    invoke-static {v0}, LuQ1;->j0(LpQ1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    if-nez v0, :cond_0

    const-string v0, "getJavaScriptExecutorFactory"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    :cond_0
    return-object v0
.end method

.method public final getPackages()Ljava/util/List;
    .locals 1

    const-string v0, "getPackages"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public final getReactPackageTurboModuleManagerDelegateBuilder()LqB1;
    .locals 1

    const-string v0, "getReactPackageTurboModuleManagerDelegateBuilder"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LqB1;

    return-object v0
.end method

.method public final getRedBoxHandler()LSE1;
    .locals 1

    const-string v0, "getRedBoxHandler"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/ClassCastException;

    invoke-direct {v0}, Ljava/lang/ClassCastException;-><init>()V

    throw v0
.end method

.method public final getUIManagerProvider()Lcom/facebook/react/bridge/UIManagerProvider;
    .locals 1

    const-string v0, "getUIManagerProvider"

    invoke-virtual {p0, v0}, LVA1;->g(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/bridge/UIManagerProvider;

    return-object v0
.end method
