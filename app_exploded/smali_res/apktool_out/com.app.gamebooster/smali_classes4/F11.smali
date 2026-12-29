.class public final LF11;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LmB1;


# instance fields
.field public a:LHw0;

.field public b:Lexpo/modules/adapters/react/ReactAdapterPackage;

.field public c:Lexpo/modules/adapters/react/NativeModulesProxy;

.field public d:Ljava/util/ArrayList;

.field public e:Lexpo/modules/adapters/react/FabricComponentsRegistry;


# virtual methods
.method public final declared-synchronized a(Lcom/facebook/react/bridge/ReactApplicationContext;LE11;)Lexpo/modules/adapters/react/NativeModulesProxy;
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LF11;->c:Lexpo/modules/adapters/react/NativeModulesProxy;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lexpo/modules/adapters/react/NativeModulesProxy;->getReactContext()Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object v0

    if-eq v0, p1, :cond_0

    iput-object v1, p0, LF11;->c:Lexpo/modules/adapters/react/NativeModulesProxy;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    iget-object v0, p0, LF11;->c:Lexpo/modules/adapters/react/NativeModulesProxy;

    if-nez v0, :cond_2

    if-eqz p2, :cond_1

    move-object v0, p2

    goto :goto_1

    :cond_1
    iget-object v0, p0, LF11;->a:LHw0;

    invoke-virtual {v0, p1}, LHw0;->z(Lcom/facebook/react/bridge/ReactApplicationContext;)LE11;

    move-result-object v0

    :goto_1
    new-instance v2, Lexpo/modules/adapters/react/NativeModulesProxy;

    invoke-direct {v2, p1, v0}, Lexpo/modules/adapters/react/NativeModulesProxy;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;LE11;)V

    iput-object v2, p0, LF11;->c:Lexpo/modules/adapters/react/NativeModulesProxy;

    invoke-virtual {v2}, Lexpo/modules/adapters/react/NativeModulesProxy;->getKotlinInteropModuleRegistry()LkI0;

    move-result-object p1

    iget-object v0, p0, LF11;->c:Lexpo/modules/adapters/react/NativeModulesProxy;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "proxyModule"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, LkI0;->a:Lhg;

    new-instance v2, Ljava/lang/ref/WeakReference;

    invoke-direct {v2, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    iput-object v2, p1, Lhg;->h:Ljava/lang/ref/WeakReference;

    :cond_2
    if-eqz p2, :cond_3

    iget-object p1, p0, LF11;->c:Lexpo/modules/adapters/react/NativeModulesProxy;

    invoke-virtual {p1}, Lexpo/modules/adapters/react/NativeModulesProxy;->getModuleRegistry()LE11;

    move-result-object p1

    if-eq p2, p1, :cond_3

    sget-object p1, LSF;->a:LT41;

    const-string p2, "\u274c NativeModuleProxy was configured with a different instance of the modules registry."

    invoke-virtual {p1, p2, v1}, LT41;->p(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_3
    iget-object p1, p0, LF11;->c:Lexpo/modules/adapters/react/NativeModulesProxy;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final createNativeModules(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 5

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LF11;->a(Lcom/facebook/react/bridge/ReactApplicationContext;LE11;)Lexpo/modules/adapters/react/NativeModulesProxy;

    move-result-object v0

    invoke-virtual {v0}, Lexpo/modules/adapters/react/NativeModulesProxy;->getModuleRegistry()LE11;

    move-result-object v1

    iget-object v2, p0, LF11;->b:Lexpo/modules/adapters/react/ReactAdapterPackage;

    invoke-virtual {v2, p1}, Lexpo/modules/adapters/react/ReactAdapterPackage;->e(Landroid/content/Context;)Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lty0;

    invoke-virtual {v1, v3}, LE11;->b(Lty0;)V

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/util/ArrayList;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0, p1, v1}, LF11;->a(Lcom/facebook/react/bridge/ReactApplicationContext;LE11;)Lexpo/modules/adapters/react/NativeModulesProxy;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v4, Lexpo/modules/adapters/react/ModuleRegistryReadyNotifier;

    invoke-direct {v4, v1}, Lexpo/modules/adapters/react/ModuleRegistryReadyNotifier;-><init>(LE11;)V

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-class v4, LtB1;

    iget-object v1, v1, LE11;->a:Ljava/util/HashMap;

    invoke-virtual {v1, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtB1;

    iget-object v1, v1, LtB1;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LmB1;

    invoke-interface {v4, p1}, LmB1;->createNativeModules(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    new-instance v1, Lexpo/modules/kotlin/ExpoBridgeModule;

    new-instance v4, Ljava/lang/ref/WeakReference;

    invoke-direct {v4, v3}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-direct {v1, p1, v4}, Lexpo/modules/kotlin/ExpoBridgeModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/ref/WeakReference;)V

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LF11;->d:Ljava/util/ArrayList;

    if-eqz p1, :cond_5

    invoke-virtual {v0}, Lexpo/modules/adapters/react/NativeModulesProxy;->getKotlinInteropModuleRegistry()LkI0;

    move-result-object p1

    iget-object v0, p0, LF11;->d:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "viewWrapperHolders"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "[ExpoModulesCore] KotlinInteropModuleRegistry.updateModuleHoldersInViewManagers"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    const/16 v3, 0xa

    invoke-static {v0, v3}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lnp2;

    invoke-interface {v3}, Lnp2;->getViewWrapperDelegate()Leo2;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_2
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_3
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Leo2;

    invoke-virtual {p1}, LkI0;->a()LD11;

    move-result-object v3

    iget-object v4, v1, Leo2;->a:Lw11;

    iget-object v4, v4, Lw11;->b:Lq11;

    iget-object v4, v4, Lq11;->a:Ljava/lang/String;

    invoke-virtual {v3, v4}, LD11;->b(Ljava/lang/String;)Lw11;

    move-result-object v3

    if-eqz v3, :cond_3

    iput-object v3, v1, Leo2;->a:Lw11;

    goto :goto_3

    :cond_3
    iget-object p1, v1, Leo2;->a:Lw11;

    iget-object p1, p1, Lw11;->b:Lq11;

    iget-object p1, p1, Lq11;->a:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Cannot update the module holder for "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-object v2

    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_5
    return-object v2
.end method

.method public final createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 10

    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, LF11;->a:LHw0;

    iget-object v2, v1, LHw0;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashSet;

    if-eqz v2, :cond_0

    goto :goto_1

    :cond_0
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    iput-object v2, v1, LHw0;->c:Ljava/lang/Object;

    iget-object v2, v1, LHw0;->b:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_1
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LTj1;

    instance-of v4, v3, LmB1;

    if-eqz v4, :cond_1

    iget-object v4, v1, LHw0;->c:Ljava/lang/Object;

    check-cast v4, Ljava/util/HashSet;

    check-cast v3, LmB1;

    invoke-interface {v3, p1}, LmB1;->createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v4, v3}, Ljava/util/Collection;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_2
    iget-object v1, v1, LHw0;->c:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Ljava/util/HashSet;

    :goto_1
    invoke-direct {v0, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const/4 v1, 0x0

    invoke-virtual {p0, p1, v1}, LF11;->a(Lcom/facebook/react/bridge/ReactApplicationContext;LE11;)Lexpo/modules/adapters/react/NativeModulesProxy;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, Lexpo/modules/adapters/react/NativeModulesProxy;->getKotlinInteropModuleRegistry()LkI0;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "[ExpoModulesCore] KotlinInteropModuleRegistry.exportViewManagers"

    invoke-static {v2}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p1}, LkI0;->a()LD11;

    move-result-object p1

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p1}, LD11;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lw11;

    iget-object v4, v3, Lw11;->b:Lq11;

    iget-object v4, v4, Lq11;->c:Ljava/util/Map;

    new-instance v5, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/Map;->size()I

    move-result v6

    invoke-direct {v5, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_7

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LTn2;

    new-instance v8, Leo2;

    const-string v9, "DEFAULT_MODULE_VIEW"

    invoke-static {v7, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_3

    iget-object v7, v3, Lw11;->b:Lq11;

    iget-object v7, v7, Lq11;->a:Ljava/lang/String;

    goto :goto_4

    :cond_3
    move-object v7, v1

    :goto_4
    invoke-direct {v8, v3, v6, v7}, Leo2;-><init>(Lw11;LTn2;Ljava/lang/String;)V

    const-class v7, Landroid/view/ViewGroup;

    iget-object v6, v6, LTn2;->c:Ljava/lang/Class;

    invoke-virtual {v7, v6}, Ljava/lang/Class;->isAssignableFrom(Ljava/lang/Class;)Z

    move-result v6

    if-eqz v6, :cond_4

    sget-object v6, Lco2;->b:Lco2;

    goto :goto_5

    :cond_4
    sget-object v6, Lco2;->a:Lco2;

    :goto_5
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    if-eqz v6, :cond_6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_5

    new-instance v6, Lexpo/modules/kotlin/views/GroupViewManagerWrapper;

    invoke-direct {v6, v8}, Lexpo/modules/kotlin/views/GroupViewManagerWrapper;-><init>(Leo2;)V

    goto :goto_6

    :catchall_0
    move-exception p1

    goto :goto_9

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_6
    new-instance v6, Lexpo/modules/kotlin/views/SimpleViewManagerWrapper;

    invoke-direct {v6, v8}, Lexpo/modules/kotlin/views/SimpleViewManagerWrapper;-><init>(Leo2;)V

    :goto_6
    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    invoke-static {v5, v2}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :cond_8
    invoke-static {}, Landroid/os/Trace;->endSection()V

    const-string p1, "[ExpoModulesCore] KotlinInteropModuleRegistry.extractViewManagersDelegateHolders"

    invoke-static {p1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_1
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_9
    :goto_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Lnp2;

    if-eqz v4, :cond_9

    invoke-virtual {p1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_7

    :catchall_1
    move-exception p1

    goto :goto_8

    :cond_a
    invoke-static {}, Landroid/os/Trace;->endSection()V

    iput-object p1, p0, LF11;->d:Ljava/util/ArrayList;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    new-instance p1, Lexpo/modules/adapters/react/FabricComponentsRegistry;

    invoke-direct {p1, v2}, Lexpo/modules/adapters/react/FabricComponentsRegistry;-><init>(Ljava/util/ArrayList;)V

    iput-object p1, p0, LF11;->e:Lexpo/modules/adapters/react/FabricComponentsRegistry;

    return-object v0

    :goto_8
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :goto_9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method
