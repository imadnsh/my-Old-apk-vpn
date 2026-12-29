.class public final LOw1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactContext;

.field public final b:Llg0;

.field public final c:LNw1;

.field public final d:Landroid/view/ViewGroup;

.field public e:Z

.field public f:Z

.field public g:Z


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;LPw1;)V
    .locals 6

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOw1;->a:Lcom/facebook/react/bridge/ReactContext;

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v0

    const-class v1, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    invoke-virtual {p1, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast p1, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    invoke-virtual {p1}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->getRegistry()LMw1;

    move-result-object v1

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    move-object v2, p2

    :goto_0
    if-eqz v2, :cond_0

    instance-of v3, v2, LDJ1;

    if-nez v3, :cond_0

    invoke-interface {v2}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v2

    goto :goto_0

    :cond_0
    if-eqz v2, :cond_1

    check-cast v2, Landroid/view/ViewGroup;

    iput-object v2, p0, LOw1;->d:Landroid/view/ViewGroup;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "[GESTURE HANDLER] Initialize gesture handler for root view "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    const-string v4, "ReactNative"

    invoke-static {v4, v3}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v3, Llg0;

    new-instance v4, Ltd1;

    const/4 v5, 0x2

    invoke-direct {v4, v5}, Ltd1;-><init>(I)V

    invoke-direct {v3, p2, v1, v4, v2}, Llg0;-><init>(LPw1;LMw1;Ltd1;Landroid/view/ViewGroup;)V

    const p2, 0x3dcccccd    # 0.1f

    iput p2, v3, Llg0;->d:F

    iput-object v3, p0, LOw1;->b:Llg0;

    new-instance p2, LNw1;

    neg-int v2, v0

    invoke-direct {p2, p0, v2}, LNw1;-><init>(LOw1;I)V

    iput-object p2, p0, LOw1;->c:LNw1;

    invoke-virtual {v1, p2}, LMw1;->f(Ljg0;)V

    iget p2, p2, Ljg0;->d:I

    const/4 v2, 0x3

    invoke-virtual {v1, p2, v0, v2}, LMw1;->a(III)Z

    invoke-virtual {p1, p0}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->registerRootHelper(LOw1;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "View "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " has not been mounted under ReactRootView"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2
.end method


# virtual methods
.method public final a(Landroid/view/MotionEvent;)Z
    .locals 12

    const/4 v0, 0x1

    iput-boolean v0, p0, LOw1;->g:Z

    iget-object v1, p0, LOw1;->b:Llg0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v1, Llg0;->e:Ljava/util/ArrayList;

    iput-boolean v0, v1, Llg0;->k:Z

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v3

    iget-object v4, v1, Llg0;->i:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v5

    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v6

    const/4 v7, 0x5

    const/4 v8, 0x3

    if-eqz v6, :cond_2

    if-eq v6, v0, :cond_1

    if-eq v6, v8, :cond_1

    if-eq v6, v7, :cond_2

    const/4 v9, 0x6

    if-eq v6, v9, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v5

    invoke-virtual {v4, v5}, Landroid/util/SparseArray;->remove(I)V

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, Landroid/util/SparseArray;->clear()V

    goto :goto_0

    :cond_2
    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v6

    new-instance v9, Landroid/graphics/PointF;

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    move-result v10

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    invoke-direct {v9, v10, v5}, Landroid/graphics/PointF;-><init>(FF)V

    invoke-virtual {v4, v6, v9}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :goto_0
    const/4 v4, 0x0

    if-eqz v3, :cond_5

    if-eq v3, v8, :cond_3

    if-eq v3, v7, :cond_5

    const/4 v5, 0x7

    if-eq v3, v5, :cond_5

    goto :goto_3

    :cond_3
    iget-object v5, v1, Llg0;->f:Ljava/util/ArrayList;

    invoke-static {v5}, Ltz;->H0(Ljava/util/List;)LHI1;

    move-result-object v5

    invoke-static {v5}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_1
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljg0;

    invoke-virtual {v6}, Ljg0;->e()V

    goto :goto_1

    :cond_4
    invoke-static {v2}, Ltz;->h1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_2
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_6

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljg0;

    invoke-virtual {v6}, Ljg0;->e()V

    goto :goto_2

    :cond_5
    invoke-virtual {p1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v5

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v6

    sget-object v7, Llg0;->r:[F

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getX(I)F

    move-result v9

    aput v9, v7, v4

    invoke-virtual {p1, v5}, Landroid/view/MotionEvent;->getY(I)F

    move-result v5

    aput v5, v7, v0

    iget-object v5, v1, Llg0;->a:LPw1;

    invoke-virtual {v1, v5, v7, v6, p1}, Llg0;->l(Landroid/view/View;[FILandroid/view/MotionEvent;)Z

    invoke-virtual {v1, v5, v7, v6, p1}, Llg0;->e(Landroid/view/ViewGroup;[FILandroid/view/MotionEvent;)Z

    :cond_6
    :goto_3
    iget-object v5, v1, Llg0;->g:Ljava/util/ArrayDeque;

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->pollLast()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/ArrayList;

    if-nez v6, :cond_7

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    :cond_7
    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    sget-object v7, Llg0;->s:Lza;

    invoke-static {v6, v7}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    :try_start_0
    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    const-string v9, "iterator(...)"

    invoke-static {v7, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_4
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljg0;

    invoke-virtual {v1, v9, p1}, Llg0;->d(Ljg0;Landroid/view/MotionEvent;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception p1

    goto/16 :goto_f

    :cond_8
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v5, v6}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    iput-boolean v4, v1, Llg0;->k:Z

    iget-boolean v5, v1, Llg0;->m:Z

    if-eqz v5, :cond_9

    iget v5, v1, Llg0;->l:I

    if-nez v5, :cond_9

    invoke-virtual {v1}, Llg0;->b()V

    :cond_9
    if-eq v3, v0, :cond_a

    if-eq v3, v8, :cond_a

    const/16 v5, 0xa

    if-eq v3, v5, :cond_a

    goto :goto_5

    :cond_a
    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_b

    iget-object v1, v1, Llg0;->c:Landroid/view/ViewGroup;

    instance-of v2, v1, LDJ1;

    if-eqz v2, :cond_b

    move-object v2, v1

    check-cast v2, LDJ1;

    invoke-interface {v2, v1, p1}, LDJ1;->b(Landroid/view/View;Landroid/view/MotionEvent;)V

    :cond_b
    :goto_5
    iput-boolean v4, p0, LOw1;->g:Z

    iget-boolean v1, p0, LOw1;->e:Z

    if-eqz v1, :cond_1a

    iget-boolean v1, p0, LOw1;->f:Z

    if-nez v1, :cond_1a

    iget-object v1, p0, LOw1;->b:Llg0;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object v2, v1, Llg0;->h:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->clear()V

    iget-object v2, v1, Llg0;->i:Landroid/util/SparseArray;

    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    move-result v2

    move v3, v4

    :goto_6
    if-ge v3, v2, :cond_c

    iget-object v5, v1, Llg0;->i:Landroid/util/SparseArray;

    invoke-virtual {v5, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/PointF;

    sget-object v6, Llg0;->r:[F

    iget v7, v5, Landroid/graphics/PointF;->x:F

    aput v7, v6, v4

    iget v5, v5, Landroid/graphics/PointF;->y:F

    aput v5, v6, v0

    iget-object v5, v1, Llg0;->a:LPw1;

    iget-object v7, v1, Llg0;->h:Ljava/util/ArrayList;

    invoke-virtual {v1, v5, v7, v6}, Llg0;->c(Landroid/view/View;Ljava/util/List;[F)Z

    add-int/lit8 v3, v3, 0x1

    goto :goto_6

    :cond_c
    iget-object v2, v1, Llg0;->h:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_d

    goto/16 :goto_e

    :cond_d
    iget-object v2, v1, Llg0;->e:Ljava/util/ArrayList;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_e
    :goto_7
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_f

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, Ljg0;

    iget-boolean v6, v6, Ljg0;->F:Z

    if-eqz v6, :cond_e

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_f
    invoke-static {p1}, Landroid/view/MotionEvent;->obtain(Landroid/view/MotionEvent;)Landroid/view/MotionEvent;

    move-result-object p1

    invoke-virtual {p1, v8}, Landroid/view/MotionEvent;->setAction(I)V

    iget-object v2, v1, Llg0;->h:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    const-string v5, "iterator(...)"

    invoke-static {v2, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_10
    :goto_8
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_19

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    const-string v6, "next(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Landroid/view/View;

    iget-object v6, v1, Llg0;->a:LPw1;

    if-eq v5, v6, :cond_10

    iget-object v6, v1, Llg0;->b:LMw1;

    invoke-virtual {v6, v5}, LMw1;->e(Landroid/view/View;)Ljava/util/ArrayList;

    move-result-object v6

    if-eqz v6, :cond_17

    monitor-enter v6

    :try_start_1
    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_12

    :cond_11
    move v7, v4

    goto :goto_b

    :cond_12
    invoke-interface {v6}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_13
    :goto_9
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_11

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljg0;

    instance-of v9, v8, LM61;

    if-eqz v9, :cond_13

    iget-boolean v9, v8, Ljg0;->F:Z

    if-nez v9, :cond_16

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_14

    goto :goto_a

    :cond_14
    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v9

    :cond_15
    invoke-interface {v9}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_16

    invoke-interface {v9}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljg0;

    sget-object v11, Llg0;->o:Landroid/graphics/PointF;

    invoke-static {v8, v10}, LwN;->l(Ljg0;Ljg0;)Z

    move-result v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v10, :cond_15

    goto :goto_9

    :cond_16
    :goto_a
    move v7, v0

    goto :goto_b

    :catchall_1
    move-exception p1

    goto :goto_c

    :goto_b
    monitor-exit v6

    goto :goto_d

    :goto_c
    monitor-exit v6

    throw p1

    :cond_17
    move v7, v4

    :goto_d
    if-eqz v7, :cond_18

    goto :goto_8

    :cond_18
    invoke-virtual {v5, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    goto :goto_8

    :cond_19
    invoke-virtual {p1}, Landroid/view/MotionEvent;->recycle()V

    iget-object p1, v1, Llg0;->h:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    :cond_1a
    :goto_e
    iget-boolean p1, p0, LOw1;->e:Z

    iput-boolean p1, p0, LOw1;->f:Z

    return p1

    :goto_f
    invoke-virtual {v6}, Ljava/util/ArrayList;->clear()V

    invoke-virtual {v5, v6}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    throw p1
.end method

.method public final b()V
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[GESTURE HANDLER] Tearing down gesture handler registered for root view "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LOw1;->d:Landroid/view/ViewGroup;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ReactNative"

    invoke-static {v1, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LOw1;->a:Lcom/facebook/react/bridge/ReactContext;

    check-cast v0, LS92;

    iget-object v0, v0, LS92;->a:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v1, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v0, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;

    invoke-virtual {v0}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->getRegistry()LMw1;

    move-result-object v1

    iget-object v2, p0, LOw1;->c:LNw1;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    iget v2, v2, Ljg0;->d:I

    invoke-virtual {v1, v2}, LMw1;->c(I)V

    invoke-virtual {v0, p0}, Lcom/swmansion/gesturehandler/react/RNGestureHandlerModule;->unregisterRootHelper(LOw1;)V

    return-void
.end method
