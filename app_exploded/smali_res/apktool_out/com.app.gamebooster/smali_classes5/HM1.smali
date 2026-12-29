.class public LHM1;
.super Landroid/view/ViewGroup;
.source "SourceFile"


# instance fields
.field public final a:Ljava/util/ArrayList;

.field public b:Landroidx/fragment/app/x;

.field public c:Z

.field public d:Z

.field public e:Z

.field public final f:LSI;

.field public g:LSM1;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LHM1;->a:Ljava/util/ArrayList;

    new-instance p1, LSI;

    const/4 v0, 0x2

    invoke-direct {p1, p0, v0}, LSI;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LHM1;->f:LSI;

    return-void
.end method

.method private final setFragmentManager(Landroidx/fragment/app/x;)V
    .locals 0

    iput-object p1, p0, LHM1;->b:Landroidx/fragment/app/x;

    const/4 p1, 0x1

    iput-boolean p1, p0, LHM1;->d:Z

    invoke-virtual {p0}, LHM1;->g()V

    return-void
.end method


# virtual methods
.method public a(LDM1;)LSM1;
    .locals 1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LRM1;

    invoke-direct {v0, p1}, LRM1;-><init>(LDM1;)V

    return-object v0
.end method

.method public final b()Landroidx/fragment/app/a;
    .locals 2

    iget-object v0, p0, LHM1;->b:Landroidx/fragment/app/x;

    if-eqz v0, :cond_0

    new-instance v1, Landroidx/fragment/app/a;

    invoke-direct {v1, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/x;)V

    const/4 v0, 0x1

    iput-boolean v0, v1, Lxd0;->p:Z

    return-object v1

    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "fragment manager is null when creating transaction"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public c(LSM1;)Z
    .locals 1

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-static {v0, p1}, Ltz;->L0(Ljava/lang/Iterable;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public d()V
    .locals 1

    invoke-virtual {p0}, LHM1;->getTopScreen()LDM1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LDM1;->getFragmentWrapper()LSM1;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, LSM1;->b()V

    :cond_0
    return-void
.end method

.method public final e()V
    .locals 3

    const/4 v0, 0x1

    iput-boolean v0, p0, LHM1;->d:Z

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LS92;

    iget-object v0, v0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    new-instance v1, LeA1;

    const/16 v2, 0xa

    invoke-direct {v1, p0, v2}, LeA1;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->runOnUiQueueThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public f()V
    .locals 12

    invoke-virtual {p0}, LHM1;->b()Landroidx/fragment/app/a;

    move-result-object v0

    iget-object v1, p0, LHM1;->b:Landroidx/fragment/app/x;

    if-eqz v1, :cond_b

    iget-object v1, v1, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {v1}, Landroidx/fragment/app/B;->f()Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2, v1}, Ljava/util/HashSet;-><init>(Ljava/util/Collection;)V

    iget-object v1, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    const-string v4, "iterator(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    const-string v6, "next(...)"

    if-eqz v5, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, LSM1;

    invoke-interface {v5}, LSM1;->getScreen()LDM1;

    move-result-object v6

    invoke-virtual {v6}, LDM1;->getActivityState()LyM1;

    move-result-object v6

    sget-object v7, LyM1;->a:LyM1;

    if-ne v6, v7, :cond_0

    move-object v6, v5

    check-cast v6, LRM1;

    invoke-virtual {v6}, Landroidx/fragment/app/o;->isAdded()Z

    move-result v7

    if-eqz v7, :cond_0

    invoke-virtual {v0, v6}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    :cond_0
    check-cast v5, LRM1;

    invoke-virtual {v2, v5}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-virtual {v2}, Ljava/util/HashSet;->isEmpty()Z

    move-result v3

    const/4 v5, 0x0

    if-nez v3, :cond_3

    new-array v3, v5, [Landroidx/fragment/app/o;

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Landroidx/fragment/app/o;

    array-length v3, v2

    move v7, v5

    :goto_1
    if-ge v7, v3, :cond_3

    aget-object v8, v2, v7

    instance-of v9, v8, LRM1;

    if-eqz v9, :cond_2

    move-object v9, v8

    check-cast v9, LRM1;

    invoke-virtual {v9}, LRM1;->getScreen()LDM1;

    move-result-object v9

    invoke-virtual {v9}, LDM1;->getContainer()LHM1;

    move-result-object v9

    if-nez v9, :cond_2

    invoke-virtual {v0, v8}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    :cond_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    :cond_3
    invoke-virtual {p0}, LHM1;->getTopScreen()LDM1;

    move-result-object v2

    const/4 v3, 0x1

    if-nez v2, :cond_4

    move v2, v3

    goto :goto_2

    :cond_4
    move v2, v5

    :goto_2
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_5
    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    const/4 v9, 0x0

    if-eqz v8, :cond_9

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    invoke-static {v8, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v8, LSM1;

    invoke-interface {v8}, LSM1;->getScreen()LDM1;

    move-result-object v10

    invoke-virtual {v10, v2}, LDM1;->setTransitioning(Z)V

    invoke-interface {v8}, LSM1;->getScreen()LDM1;

    move-result-object v10

    invoke-virtual {v10}, LDM1;->getActivityState()LyM1;

    move-result-object v10

    sget-object v11, LyM1;->a:LyM1;

    if-ne v10, v11, :cond_6

    goto :goto_3

    :cond_6
    move-object v10, v8

    check-cast v10, LRM1;

    invoke-virtual {v10}, Landroidx/fragment/app/o;->isAdded()Z

    move-result v11

    if-eqz v11, :cond_7

    if-eqz v5, :cond_5

    invoke-virtual {v0, v10}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    if-eqz v5, :cond_8

    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_8
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v5

    invoke-virtual {v0, v5, v10, v9, v3}, Landroidx/fragment/app/a;->c(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    move v5, v3

    goto :goto_3

    :cond_9
    invoke-virtual {v7}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-static {v1, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_4
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LSM1;

    check-cast v2, LRM1;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v4

    invoke-virtual {v0, v4, v2, v9, v3}, Landroidx/fragment/app/a;->c(ILandroidx/fragment/app/o;Ljava/lang/String;I)V

    goto :goto_4

    :cond_a
    invoke-virtual {v0}, Landroidx/fragment/app/a;->i()V

    return-void

    :cond_b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "fragment manager is null when performing update in ScreenContainer"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final g()V
    .locals 2

    iget-boolean v0, p0, LHM1;->d:Z

    if-eqz v0, :cond_1

    iget-boolean v0, p0, LHM1;->c:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LHM1;->b:Landroidx/fragment/app/x;

    if-eqz v0, :cond_1

    iget-boolean v0, v0, Landroidx/fragment/app/x;->J:Z

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LHM1;->d:Z

    invoke-virtual {p0}, LHM1;->f()V

    invoke-virtual {p0}, LHM1;->d()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final getScreenCount()I
    .locals 1

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    return v0
.end method

.method public getTopScreen()LDM1;
    .locals 5

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v3, v1

    check-cast v3, LSM1;

    invoke-interface {v3}, LSM1;->getScreen()LDM1;

    move-result-object v3

    invoke-virtual {v3}, LDM1;->getActivityState()LyM1;

    move-result-object v3

    sget-object v4, LyM1;->c:LyM1;

    if-ne v3, v4, :cond_0

    goto :goto_0

    :cond_1
    move-object v1, v2

    :goto_0
    check-cast v1, LSM1;

    if-eqz v1, :cond_2

    invoke-interface {v1}, LSM1;->getScreen()LDM1;

    move-result-object v0

    return-object v0

    :cond_2
    return-object v2
.end method

.method public h()V
    .locals 4

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const-string v2, "iterator(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    const-string v3, "next(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, LSM1;

    invoke-interface {v2}, LSM1;->getScreen()LDM1;

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {v2, v3}, LDM1;->setContainer(LHM1;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {p0}, LHM1;->e()V

    return-void
.end method

.method public i(I)V
    .locals 3

    iget-object v0, p0, LHM1;->a:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LSM1;

    invoke-interface {v1}, LSM1;->getScreen()LDM1;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, LDM1;->setContainer(LHM1;)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    invoke-virtual {p0}, LHM1;->e()V

    return-void
.end method

.method public final onAttachedToWindow()V
    .locals 4

    invoke-super {p0}, Landroid/view/ViewGroup;->onAttachedToWindow()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LHM1;->c:Z

    move-object v0, p0

    :goto_0
    instance-of v1, v0, LEB1;

    if-nez v1, :cond_0

    instance-of v2, v0, Lsd0;

    if-nez v2, :cond_0

    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    const-string v1, "getParent(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    instance-of v2, v0, LDM1;

    const-string v3, "getChildFragmentManager(...)"

    if-eqz v2, :cond_3

    check-cast v0, LDM1;

    invoke-virtual {v0}, LDM1;->getFragmentWrapper()LSM1;

    move-result-object v0

    if-eqz v0, :cond_1

    iput-object v0, p0, LHM1;->g:LSM1;

    check-cast v0, LRM1;

    iget-object v1, v0, LRM1;->b:Ljava/util/ArrayList;

    invoke-virtual {v1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v0}, LHM1;->setFragmentManager(Landroidx/fragment/app/x;)V

    sget-object v0, LTi2;->a:LTi2;

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_2

    return-void

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Parent Screen does not have its Fragment attached"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    instance-of v2, v0, Lsd0;

    if-eqz v2, :cond_5

    move-object v1, v0

    check-cast v1, Lsd0;

    invoke-interface {v1}, Lsd0;->getAssociatedFragment()Landroidx/fragment/app/o;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v0}, LHM1;->setFragmentManager(Landroidx/fragment/app/x;)V

    return-void

    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "[RNScreens] Parent "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " returned nullish fragment"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_5
    if-eqz v1, :cond_9

    check-cast v0, LEB1;

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v1

    :goto_2
    instance-of v2, v1, Landroidx/fragment/app/FragmentActivity;

    if-nez v2, :cond_6

    instance-of v3, v1, Landroid/content/ContextWrapper;

    if-eqz v3, :cond_6

    check-cast v1, Landroid/content/ContextWrapper;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    goto :goto_2

    :cond_6
    if-eqz v2, :cond_8

    check-cast v1, Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {v1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object v2

    iget-object v2, v2, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {v2}, Landroidx/fragment/app/B;->f()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_7

    invoke-virtual {v1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_3

    :cond_7
    :try_start_0
    invoke-static {v0}, Landroidx/fragment/app/x;->C(Landroid/view/ViewGroup;)Landroidx/fragment/app/o;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getChildFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    invoke-virtual {v1}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/x;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    :goto_3
    invoke-direct {p0, v0}, LHM1;->setFragmentManager(Landroidx/fragment/app/x;)V

    return-void

    :cond_8
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "In order to use RNScreens components your app\'s activity need to extend ReactActivity"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_9
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ScreenContainer is not attached under ReactRootView"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final onDetachedFromWindow()V
    .locals 8

    iget-object v0, p0, LHM1;->b:Landroidx/fragment/app/x;

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_3

    iget-boolean v3, v0, Landroidx/fragment/app/x;->J:Z

    if-nez v3, :cond_3

    new-instance v3, Landroidx/fragment/app/a;

    invoke-direct {v3, v0}, Landroidx/fragment/app/a;-><init>(Landroidx/fragment/app/x;)V

    iget-object v4, v0, Landroidx/fragment/app/x;->c:Landroidx/fragment/app/B;

    invoke-virtual {v4}, Landroidx/fragment/app/B;->f()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    move v5, v2

    :cond_0
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/fragment/app/o;

    instance-of v7, v6, LRM1;

    if-eqz v7, :cond_0

    move-object v7, v6

    check-cast v7, LRM1;

    invoke-virtual {v7}, LRM1;->getScreen()LDM1;

    move-result-object v7

    invoke-virtual {v7}, LDM1;->getContainer()LHM1;

    move-result-object v7

    if-ne v7, p0, :cond_0

    invoke-virtual {v3, v6}, Landroidx/fragment/app/a;->k(Landroidx/fragment/app/o;)Landroidx/fragment/app/a;

    move v5, v1

    goto :goto_0

    :cond_1
    if-eqz v5, :cond_2

    invoke-virtual {v3}, Landroidx/fragment/app/a;->i()V

    :cond_2
    invoke-virtual {v0, v1}, Landroidx/fragment/app/x;->z(Z)Z

    invoke-virtual {v0}, Landroidx/fragment/app/x;->G()V

    :cond_3
    iget-object v0, p0, LHM1;->g:LSM1;

    if-eqz v0, :cond_4

    check-cast v0, LRM1;

    iget-object v0, v0, LRM1;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    :cond_4
    const/4 v0, 0x0

    iput-object v0, p0, LHM1;->g:LSM1;

    invoke-super {p0}, Landroid/view/ViewGroup;->onDetachedFromWindow()V

    iput-boolean v2, p0, LHM1;->c:Z

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    sub-int/2addr v0, v1

    :goto_1
    const/4 v1, -0x1

    if-ge v1, v0, :cond_5

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeViewAt(I)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_5
    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 1

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result p1

    const/4 p2, 0x0

    move p3, p2

    :goto_0
    if-ge p3, p1, :cond_0

    invoke-virtual {p0, p3}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object p4

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p5

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    invoke-virtual {p4, p2, p2, p5, v0}, Landroid/view/View;->layout(IIII)V

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final onMeasure(II)V
    .locals 3

    invoke-super {p0, p1, p2}, Landroid/view/View;->onMeasure(II)V

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    invoke-virtual {v2, p1, p2}, Landroid/view/View;->measure(II)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final removeView(Landroid/view/View;)V
    .locals 3

    const-string v0, "view"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/view/ViewGroup;->getFocusedChild()Landroid/view/View;

    move-result-object v0

    if-ne p1, v0, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "input_method"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const-string v1, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {p0}, Landroid/view/View;->getWindowToken()Landroid/os/IBinder;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v0, v1, v2}, Landroid/view/inputmethod/InputMethodManager;->hideSoftInputFromWindow(Landroid/os/IBinder;I)Z

    :cond_0
    invoke-super {p0, p1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    return-void
.end method

.method public final requestLayout()V
    .locals 3

    invoke-super {p0}, Landroid/view/View;->requestLayout()V

    iget-boolean v0, p0, LHM1;->e:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LHM1;->f:LSI;

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    iput-boolean v1, p0, LHM1;->e:Z

    sget-object v1, LYy1;->f:LYy1;

    if-eqz v1, :cond_0

    sget-object v2, LXy1;->c:LXy1;

    invoke-virtual {v1, v2, v0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "ReactChoreographer needs to be initialized."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    return-void
.end method
