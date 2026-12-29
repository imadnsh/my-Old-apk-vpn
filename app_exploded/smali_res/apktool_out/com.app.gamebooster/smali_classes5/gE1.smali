.class public final LgE1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPN0;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LHN0;LkZ1;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, LgE1;->a:I

    const-string v0, "screenLifecycle"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appearanceEventEmitter"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, LgE1;->b:Ljava/lang/Object;

    .line 4
    invoke-virtual {p1, p0}, LHN0;->a(LWN0;)V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LgE1;->a:I

    iput-object p1, p0, LgE1;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onStateChanged(LXN0;LEN0;)V
    .locals 5

    iget v0, p0, LgE1;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LgE1;->b:Ljava/lang/Object;

    check-cast v0, LkZ1;

    sget-object v1, LhZ1;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v1, p2

    packed-switch p2, :pswitch_data_1

    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :pswitch_0
    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    goto :goto_0

    :pswitch_1
    iget-object p1, v0, Ltm;->c:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance p2, LiZ1;

    iget-object v1, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v1}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    iget v0, v0, Ltm;->a:I

    const-string v2, "topDidDisappear"

    const-string v3, "onDidDisappear"

    invoke-direct {p2, v1, v2, v0, v3}, LmZ1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    invoke-interface {p1, p2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    goto :goto_0

    :pswitch_2
    iget-object p1, v0, Ltm;->c:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance p2, LiZ1;

    iget-object v1, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v1}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    iget v0, v0, Ltm;->a:I

    const-string v2, "topWillDisappear"

    const-string v3, "onWillDisappear"

    invoke-direct {p2, v1, v2, v0, v3}, LmZ1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    invoke-interface {p1, p2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    goto :goto_0

    :pswitch_3
    iget-object p1, v0, Ltm;->c:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance p2, LiZ1;

    iget-object v1, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v1}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    iget v0, v0, Ltm;->a:I

    const-string v2, "topDidAppear"

    const-string v3, "onDidAppear"

    invoke-direct {p2, v1, v2, v0, v3}, LmZ1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    invoke-interface {p1, p2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    goto :goto_0

    :pswitch_4
    iget-object p1, v0, Ltm;->c:Ljava/lang/Object;

    check-cast p1, Lcom/facebook/react/uimanager/events/EventDispatcher;

    new-instance p2, LiZ1;

    iget-object v1, v0, Ltm;->b:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/ReactContext;

    invoke-static {v1}, LLV1;->E(Landroid/content/Context;)I

    move-result v1

    iget v0, v0, Ltm;->a:I

    const-string v2, "topWillAppear"

    const-string v3, "onWillAppear"

    invoke-direct {p2, v1, v2, v0, v3}, LmZ1;-><init>(ILjava/lang/String;ILjava/lang/String;)V

    invoke-interface {p1, p2}, Lcom/facebook/react/uimanager/events/EventDispatcher;->g(Ld20;)V

    :goto_0
    :pswitch_5
    return-void

    :pswitch_6
    sget-object v0, LEN0;->ON_CREATE:LEN0;

    if-ne p2, v0, :cond_0

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    iget-object p1, p0, LgE1;->b:Ljava/lang/Object;

    check-cast p1, LAL1;

    invoke-virtual {p1}, LAL1;->b()V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "Next event must be ON_CREATE, it was "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :pswitch_7
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iget-object p1, p0, LgE1;->b:Ljava/lang/Object;

    check-cast p1, [LAf0;

    array-length p2, p1

    const/4 v0, 0x0

    const/4 v1, 0x0

    if-gtz p2, :cond_2

    array-length p2, p1

    if-gtz p2, :cond_1

    return-void

    :cond_1
    aget-object p1, p1, v1

    throw v0

    :cond_2
    aget-object p1, p1, v1

    throw v0

    :pswitch_8
    iget-object p1, p0, LgE1;->b:Ljava/lang/Object;

    check-cast p1, Landroidx/activity/ComponentActivity;

    invoke-static {p1}, Landroidx/activity/ComponentActivity;->access$ensureViewModelStore(Landroidx/activity/ComponentActivity;)V

    invoke-virtual {p1}, Landroidx/activity/ComponentActivity;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LgE1;->b:Ljava/lang/Object;

    check-cast v0, LHL1;

    sget-object v1, LEN0;->ON_CREATE:LEN0;

    if-ne p2, v1, :cond_a

    invoke-interface {p1}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, p0}, LHN0;->b(LWN0;)V

    invoke-interface {v0}, LHL1;->getSavedStateRegistry()LEL1;

    move-result-object p1

    const-string p2, "androidx.savedstate.Restarter"

    invoke-virtual {p1, p2}, LEL1;->a(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-nez p1, :cond_3

    goto/16 :goto_3

    :cond_3
    const-string p2, "classes_to_restore"

    invoke-virtual {p1, p2}, Landroid/os/Bundle;->getStringArrayList(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_4
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p2

    if-eqz p2, :cond_8

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/lang/String;

    const-string v1, "Class "

    :try_start_0
    const-class v2, LgE1;

    invoke-virtual {v2}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v2

    const/4 v3, 0x0

    invoke-static {p2, v3, v2}, Ljava/lang/Class;->forName(Ljava/lang/String;ZLjava/lang/ClassLoader;)Ljava/lang/Class;

    move-result-object v2

    const-class v3, LCL1;

    invoke-virtual {v2, v3}, Ljava/lang/Class;->asSubclass(Ljava/lang/Class;)Ljava/lang/Class;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_2

    const/4 v3, 0x0

    :try_start_1
    invoke-virtual {v2, v3}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v1
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_1

    const/4 v2, 0x1

    invoke-virtual {v1, v2}, Ljava/lang/reflect/AccessibleObject;->setAccessible(Z)V

    :try_start_2
    invoke-virtual {v1, v3}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, LCL1;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    instance-of p2, v0, Luo2;

    if-eqz p2, :cond_7

    move-object p2, v0

    check-cast p2, Luo2;

    invoke-interface {p2}, Luo2;->getViewModelStore()Lto2;

    move-result-object p2

    invoke-interface {v0}, LHL1;->getSavedStateRegistry()LEL1;

    move-result-object v1

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p2, p2, Lto2;->a:Ljava/util/LinkedHashMap;

    new-instance v2, Ljava/util/HashSet;

    invoke-virtual {p2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    invoke-direct {v2, v3}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v2}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v4, "key"

    invoke-static {v3, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lno2;

    if-nez v3, :cond_5

    goto :goto_2

    :cond_5
    invoke-interface {v0}, LXN0;->getLifecycle()LHN0;

    move-result-object v4

    invoke-static {v3, v1, v4}, LLV1;->i(Lno2;LEL1;LHN0;)V

    goto :goto_2

    :cond_6
    new-instance v2, Ljava/util/HashSet;

    invoke-virtual {p2}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object p2

    check-cast p2, Ljava/util/Collection;

    invoke-direct {v2, p2}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v2}, Ljava/util/HashSet;->isEmpty()Z

    move-result p2

    if-nez p2, :cond_4

    invoke-virtual {v1}, LEL1;->d()V

    goto/16 :goto_1

    :cond_7
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner. Received owner: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Failed to instantiate "

    invoke-static {v1, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :catch_1
    move-exception p1

    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " must have default constructor in order to be automatically recreated"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :catch_2
    move-exception p1

    new-instance v0, Ljava/lang/RuntimeException;

    const-string v2, " wasn\'t found"

    invoke-static {v1, p2, v2}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {v0, p2, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v0

    :cond_8
    :goto_3
    return-void

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "SavedState with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\""

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    new-instance p1, Ljava/lang/AssertionError;

    const-string p2, "Next event must be ON_CREATE"

    invoke-direct {p1, p2}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_5
        :pswitch_5
    .end packed-switch
.end method
