.class public final LW3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    iput p2, p0, LW3;->a:I

    iput-object p1, p0, LW3;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final b()V
    .locals 4

    iget-object v0, p0, LW3;->b:Ljava/lang/Object;

    check-cast v0, LSP0;

    iget-object v0, v0, LSP0;->a:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LW3;->b:Ljava/lang/Object;

    check-cast v1, LSP0;

    iget-object v1, v1, LSP0;->f:Ljava/lang/Object;

    iget-object v2, p0, LW3;->b:Ljava/lang/Object;

    check-cast v2, LSP0;

    sget-object v3, LSP0;->k:Ljava/lang/Object;

    iput-object v3, v2, LSP0;->f:Ljava/lang/Object;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v0, p0, LW3;->b:Ljava/lang/Object;

    check-cast v0, LSP0;

    invoke-virtual {v0, v1}, LSP0;->i(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception v1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method private final c()V
    .locals 5

    iget-object v0, p0, LW3;->b:Ljava/lang/Object;

    check-cast v0, LEq1;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LW3;->b:Ljava/lang/Object;

    check-cast v1, LEq1;

    iget-object v2, v1, LEq1;->g:LAN;

    iget v3, v1, LEq1;->h:I

    const/4 v4, 0x0

    iput-object v4, v1, LEq1;->g:LAN;

    const/4 v4, 0x0

    iput-boolean v4, v1, LEq1;->i:Z

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    invoke-static {v2}, LAN;->C(LAN;)Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_1
    iget-object v0, p0, LW3;->b:Ljava/lang/Object;

    check-cast v0, LEq1;

    invoke-static {v0, v2, v3}, LEq1;->m(LEq1;LAN;I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v2}, LAN;->close()V

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v2}, LAN;->h(LAN;)V

    throw v0

    :cond_0
    :goto_0
    iget-object v0, p0, LW3;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LEq1;

    monitor-enter v1

    :try_start_2
    iput-boolean v4, v1, LEq1;->j:Z

    invoke-virtual {v1}, LEq1;->q()Z

    move-result v0

    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz v0, :cond_1

    iget-object v0, v1, LEq1;->k:LmU;

    iget-object v0, v0, LmU;->d:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/Executor;

    new-instance v2, LW3;

    const/16 v3, 0x18

    invoke-direct {v2, v1, v3}, LW3;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :cond_1
    return-void

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0

    :catchall_2
    move-exception v1

    :try_start_4
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    throw v1
.end method


# virtual methods
.method public a()LaS1;
    .locals 5

    iget-object v0, p0, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lnz0;

    new-instance v1, LaS1;

    invoke-direct {v1}, LaS1;-><init>()V

    iget-object v0, v0, Lnz0;->a:LuJ1;

    new-instance v2, LHU1;

    const-string v3, "SELECT * FROM room_table_modification_log WHERE invalidated = 1;"

    invoke-direct {v2, v3}, LHU1;-><init>(Ljava/lang/String;)V

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v0, v2, v3, v4, v3}, LuJ1;->query$default(LuJ1;Lz32;Landroid/os/CancellationSignal;ILjava/lang/Object;)Landroid/database/Cursor;

    move-result-object v0

    :goto_0
    :try_start_0
    invoke-interface {v0}, Landroid/database/Cursor;->moveToNext()Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Landroid/database/Cursor;->getInt(I)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, LaS1;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-interface {v0}, Ljava/io/Closeable;->close()V

    invoke-static {v1}, Ls81;->k(LaS1;)LaS1;

    move-result-object v0

    iget-object v1, v0, LaS1;->a:LGV0;

    invoke-virtual {v1}, LGV0;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    iget-object v1, p0, LW3;->b:Ljava/lang/Object;

    check-cast v1, Lnz0;

    iget-object v1, v1, Lnz0;->h:LA32;

    const-string v2, "Required value was null."

    if-eqz v1, :cond_2

    iget-object v1, p0, LW3;->b:Ljava/lang/Object;

    check-cast v1, Lnz0;

    iget-object v1, v1, Lnz0;->h:LA32;

    if-eqz v1, :cond_1

    invoke-interface {v1}, LA32;->n()I

    return-object v0

    :cond_1
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    return-object v0

    :goto_1
    :try_start_1
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v2

    invoke-static {v0, v1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public final run()V
    .locals 17

    move-object/from16 v1, p0

    iget v0, v1, LW3;->a:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/StaggeredGridLayoutManager;->D0()Z

    return-void

    :pswitch_0
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;

    iget-boolean v2, v0, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;->g:Z

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v2

    const-string v3, "input_method"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/view/inputmethod/InputMethodManager;

    invoke-virtual {v2, v0, v6}, Landroid/view/inputmethod/InputMethodManager;->showSoftInput(Landroid/view/View;I)Z

    iput-boolean v6, v0, Landroidx/appcompat/widget/SearchView$SearchAutoComplete;->g:Z

    :cond_0
    return-void

    :pswitch_1
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/SdkClickHandler;

    invoke-static {v0}, Lcom/adjust/sdk/SdkClickHandler;->e(Lcom/adjust/sdk/SdkClickHandler;)V

    return-void

    :pswitch_2
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LuH1;

    iget-object v2, v0, LuH1;->c:LGN0;

    invoke-interface {v2, v0}, LGN0;->i(LVN0;)V

    return-void

    :pswitch_3
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LXA1;

    invoke-virtual {v0}, LXA1;->f()V

    invoke-static {v0}, LXA1;->b(LXA1;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-wide/16 v2, 0x21

    invoke-virtual {v0, v1, v2, v3}, Landroid/view/View;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_1
    return-void

    :pswitch_4
    invoke-direct {v1}, LW3;->c()V

    return-void

    :pswitch_5
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LhQ0;

    invoke-interface {v0}, LhQ0;->i()V

    return-void

    :pswitch_6
    invoke-direct {v1}, LW3;->b()V

    return-void

    :pswitch_7
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lnz0;

    iget-object v0, v0, Lnz0;->a:LuJ1;

    invoke-virtual {v0}, LuJ1;->getCloseLock$room_runtime_release()Ljava/util/concurrent/locks/Lock;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->lock()V

    :try_start_0
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lnz0;

    invoke-virtual {v0}, Lnz0;->b()Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_2

    :goto_0
    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto/16 :goto_7

    :cond_2
    :try_start_1
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lnz0;

    iget-object v0, v0, Lnz0;->f:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v5, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lnz0;

    iget-object v0, v0, Lnz0;->a:LuJ1;

    invoke-virtual {v0}, LuJ1;->inTransaction()Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_0

    :cond_4
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lnz0;

    iget-object v0, v0, Lnz0;->a:LuJ1;

    invoke-virtual {v0}, LuJ1;->getOpenHelper()Lx32;

    move-result-object v0

    invoke-interface {v0}, Lx32;->U()Lv32;

    move-result-object v3

    invoke-interface {v3}, Lv32;->u()V
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v1}, LW3;->a()LaS1;

    move-result-object v0

    invoke-interface {v3}, Lv32;->t()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :try_start_3
    invoke-interface {v3}, Lv32;->x()V
    :try_end_3
    .catch Ljava/lang/IllegalStateException; {:try_start_3 .. :try_end_3} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :goto_1
    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->unlock()V

    goto :goto_4

    :catchall_0
    move-exception v0

    goto :goto_8

    :catch_0
    move-exception v0

    goto :goto_2

    :catch_1
    move-exception v0

    goto :goto_3

    :catchall_1
    move-exception v0

    :try_start_4
    invoke-interface {v3}, Lv32;->x()V

    throw v0
    :try_end_4
    .catch Ljava/lang/IllegalStateException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_2
    :try_start_5
    const-string v3, "ROOM"

    const-string v4, "Cannot run invalidation tracker. Is the db closed?"

    invoke-static {v3, v4, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    sget-object v0, Ly00;->a:Ly00;

    goto :goto_1

    :goto_3
    const-string v3, "ROOM"

    const-string v4, "Cannot run invalidation tracker. Is the db closed?"

    invoke-static {v3, v4, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    sget-object v0, Ly00;->a:Ly00;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_1

    :goto_4
    move-object v2, v0

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_6

    iget-object v2, v1, LW3;->b:Ljava/lang/Object;

    check-cast v2, Lnz0;

    iget-object v3, v2, Lnz0;->j:LfL1;

    monitor-enter v3

    :try_start_6
    iget-object v2, v2, Lnz0;->j:LfL1;

    invoke-virtual {v2}, LfL1;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_5
    move-object v4, v2

    check-cast v4, LbL1;

    invoke-virtual {v4}, LbL1;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-virtual {v4}, LbL1;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lmz0;

    invoke-virtual {v4, v0}, Lmz0;->a(Ljava/util/Set;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_5

    :catchall_2
    move-exception v0

    goto :goto_6

    :cond_5
    monitor-exit v3

    goto :goto_7

    :goto_6
    monitor-exit v3

    throw v0

    :cond_6
    :goto_7
    return-void

    :goto_8
    invoke-interface {v2}, Ljava/util/concurrent/locks/Lock;->unlock()V

    throw v0

    :pswitch_8
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/InstallReferrer;

    invoke-virtual {v0}, Lcom/adjust/sdk/InstallReferrer;->startConnection()V

    return-void

    :pswitch_9
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/x;

    invoke-virtual {v0, v5}, Landroidx/fragment/app/x;->z(Z)Z

    return-void

    :pswitch_a
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/h;

    iget-object v2, v0, Landroidx/fragment/app/h;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_7

    invoke-virtual {v0}, Landroidx/fragment/app/h;->e()V

    :cond_7
    return-void

    :pswitch_b
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lc80;

    invoke-virtual {v0}, Landroidx/fragment/app/o;->getContext()Landroid/content/Context;

    move-result-object v2

    if-nez v2, :cond_8

    const-string v0, "FingerprintFragment"

    const-string v2, "Not resetting the dialog. Context is null."

    invoke-static {v0, v2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_9

    :cond_8
    iget-object v3, v0, Lc80;->c:Lpo;

    invoke-virtual {v3, v5}, Lpo;->d(I)V

    iget-object v0, v0, Lc80;->c:Lpo;

    const v3, 0x7f130103

    invoke-virtual {v2, v3}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lpo;->c(Ljava/lang/CharSequence;)V

    :goto_9
    return-void

    :pswitch_c
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/recyclerview/widget/d;

    iget-object v4, v0, Landroidx/recyclerview/widget/d;->z:Landroid/animation/ValueAnimator;

    iget v7, v0, Landroidx/recyclerview/widget/d;->A:I

    if-eq v7, v5, :cond_9

    if-eq v7, v3, :cond_a

    goto :goto_a

    :cond_9
    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_a
    iput v2, v0, Landroidx/recyclerview/widget/d;->A:I

    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->getAnimatedValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Float;

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    new-array v2, v3, [F

    aput v0, v2, v6

    const/4 v0, 0x0

    aput v0, v2, v5

    invoke-virtual {v4, v2}, Landroid/animation/ValueAnimator;->setFloatValues([F)V

    const/16 v0, 0x1f4

    int-to-long v2, v0

    invoke-virtual {v4, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    invoke-virtual {v4}, Landroid/animation/ValueAnimator;->start()V

    :goto_a
    return-void

    :pswitch_d
    const-string v0, "DispatchEventsRunnable"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_7
    const-string v0, "ScheduleDispatchFrameCallback"

    iget-object v2, v1, LW3;->b:Ljava/lang/Object;

    check-cast v2, Lf20;

    iget-object v2, v2, Lf20;->k:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result v2

    invoke-static {v0, v2}, Lth0;->r(Ljava/lang/String;I)V

    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lf20;

    iput-boolean v6, v0, Lf20;->p:Z

    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lf20;

    iget-object v2, v0, Lf20;->c:Ljava/lang/Object;

    monitor-enter v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :try_start_8
    iget v3, v0, Lf20;->m:I

    if-lez v3, :cond_e

    if-le v3, v5, :cond_b

    iget-object v5, v0, Lf20;->l:[Ld20;

    sget-object v7, Lf20;->q:Lza;

    invoke-static {v5, v6, v3, v7}, Ljava/util/Arrays;->sort([Ljava/lang/Object;IILjava/util/Comparator;)V

    goto :goto_b

    :catchall_3
    move-exception v0

    goto :goto_f

    :cond_b
    :goto_b
    iget v3, v0, Lf20;->m:I

    move v5, v6

    :goto_c
    if-ge v5, v3, :cond_d

    iget-object v7, v0, Lf20;->l:[Ld20;

    aget-object v7, v7, v5

    if-nez v7, :cond_c

    goto :goto_d

    :cond_c
    invoke-virtual {v7}, Ld20;->getEventName()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7}, Ld20;->getUniqueID()I

    move-result v9

    const-string v10, "sectionName"

    invoke-static {v8, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v8, v9}, Lth0;->r(Ljava/lang/String;I)V

    iget-object v8, v0, Lf20;->n:Lcom/facebook/react/uimanager/events/EventEmitterImpl;

    invoke-virtual {v7, v8}, Ld20;->dispatchModern(Lcom/facebook/react/uimanager/events/RCTModernEventEmitter;)V

    invoke-virtual {v7}, Ld20;->dispose()V

    :goto_d
    add-int/lit8 v5, v5, 0x1

    goto :goto_c

    :cond_d
    iget-object v3, v0, Lf20;->l:[Ld20;

    iget v5, v0, Lf20;->m:I

    invoke-static {v3, v6, v5, v4}, Ljava/util/Arrays;->fill([Ljava/lang/Object;IILjava/lang/Object;)V

    iput v6, v0, Lf20;->m:I

    iget-object v0, v0, Lf20;->d:Landroid/util/LongSparseArray;

    invoke-virtual {v0}, Landroid/util/LongSparseArray;->clear()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :cond_e
    :try_start_9
    monitor-exit v2

    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lf20;

    iget-object v0, v0, Lf20;->i:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const-string v2, "iterator(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_e
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_f

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lon;

    invoke-interface {v2}, Lon;->onBatchEventDispatched()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    goto :goto_e

    :catchall_4
    move-exception v0

    goto :goto_10

    :cond_f
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_f
    :try_start_a
    monitor-exit v2

    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    :goto_10
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :pswitch_e
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Landroid/app/Activity;

    const-string v2, "No selected log files"

    invoke-static {v0, v2, v5}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void

    :pswitch_f
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LEX;

    iput-object v4, v0, LEX;->l:LW3;

    invoke-virtual {v0}, LEX;->drawableStateChanged()V

    return-void

    :pswitch_10
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LjX;

    iget-object v3, v0, LjX;->g:LkX;

    iget-object v4, v0, LjX;->e:LDn2;

    iget v4, v4, LDn2;->o:I

    iget v7, v0, LjX;->d:I

    if-ne v7, v2, :cond_10

    move v8, v5

    goto :goto_11

    :cond_10
    move v8, v6

    :goto_11
    const/4 v9, 0x5

    if-eqz v8, :cond_12

    invoke-virtual {v3, v2}, LkX;->d(I)Landroid/view/View;

    move-result-object v10

    if-eqz v10, :cond_11

    invoke-virtual {v10}, Landroid/view/View;->getWidth()I

    move-result v11

    neg-int v11, v11

    goto :goto_12

    :cond_11
    move v11, v6

    :goto_12
    add-int/2addr v11, v4

    goto :goto_13

    :cond_12
    invoke-virtual {v3, v9}, LkX;->d(I)Landroid/view/View;

    move-result-object v10

    invoke-virtual {v3}, Landroid/view/View;->getWidth()I

    move-result v11

    sub-int/2addr v11, v4

    :goto_13
    if-eqz v10, :cond_18

    if-eqz v8, :cond_13

    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    move-result v4

    if-lt v4, v11, :cond_14

    :cond_13
    if-nez v8, :cond_18

    invoke-virtual {v10}, Landroid/view/View;->getLeft()I

    move-result v4

    if-le v4, v11, :cond_18

    :cond_14
    invoke-virtual {v3, v10}, LkX;->f(Landroid/view/View;)I

    move-result v4

    if-nez v4, :cond_18

    invoke-virtual {v10}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v4

    check-cast v4, LhX;

    iget-object v0, v0, LjX;->e:LDn2;

    invoke-virtual {v10}, Landroid/view/View;->getTop()I

    move-result v8

    invoke-virtual {v0, v10, v11, v8}, LDn2;->r(Landroid/view/View;II)Z

    iput-boolean v5, v4, LhX;->c:Z

    invoke-virtual {v3}, Landroid/view/View;->invalidate()V

    if-ne v7, v2, :cond_15

    move v2, v9

    :cond_15
    invoke-virtual {v3, v2}, LkX;->d(I)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_16

    invoke-virtual {v3, v0}, LkX;->b(Landroid/view/View;)V

    :cond_16
    iget-boolean v0, v3, LkX;->r:Z

    if-nez v0, :cond_18

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v7

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x3

    const/4 v12, 0x0

    move-wide v9, v7

    invoke-static/range {v7 .. v14}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v0

    invoke-virtual {v3}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v2

    :goto_14
    if-ge v6, v2, :cond_17

    invoke-virtual {v3, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v4

    invoke-virtual {v4, v0}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    add-int/lit8 v6, v6, 0x1

    goto :goto_14

    :cond_17
    invoke-virtual {v0}, Landroid/view/MotionEvent;->recycle()V

    iput-boolean v5, v3, LkX;->r:Z

    :cond_18
    return-void

    :pswitch_11
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/fragment/app/i;

    invoke-static {v0}, Landroidx/fragment/app/i;->access$100(Landroidx/fragment/app/i;)Landroid/content/DialogInterface$OnDismissListener;

    move-result-object v2

    invoke-static {v0}, Landroidx/fragment/app/i;->access$000(Landroidx/fragment/app/i;)Landroid/app/Dialog;

    move-result-object v0

    invoke-interface {v2, v0}, Landroid/content/DialogInterface$OnDismissListener;->onDismiss(Landroid/content/DialogInterface;)V

    return-void

    :pswitch_12
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LyQ;

    iget-object v2, v0, LyQ;->b:Ljava/lang/Object;

    monitor-enter v2

    :try_start_b
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LyQ;

    iget-object v3, v0, LyQ;->e:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    iget-object v4, v0, LyQ;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/ArrayList;

    iput-object v4, v0, LyQ;->e:Ljava/lang/Object;

    iput-object v3, v0, LyQ;->d:Ljava/lang/Object;

    monitor-exit v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_5

    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v0

    :goto_15
    if-ge v6, v0, :cond_19

    iget-object v2, v1, LW3;->b:Ljava/lang/Object;

    check-cast v2, LyQ;

    iget-object v2, v2, LyQ;->e:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LxQ;

    check-cast v2, Lw0;

    invoke-virtual {v2}, Lw0;->m()V

    add-int/lit8 v6, v6, 0x1

    goto :goto_15

    :cond_19
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LyQ;

    iget-object v0, v0, LyQ;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    return-void

    :catchall_5
    move-exception v0

    :try_start_c
    monitor-exit v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    throw v0

    :pswitch_13
    const-string v2, "%s: worker finished; %d workers left"

    const-class v3, LGP;

    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LGP;

    iget-object v5, v4, LGP;->f:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v6, v4, LGP;->a:Ljava/lang/String;

    iget-object v7, v4, LGP;->d:Ljava/util/concurrent/LinkedBlockingQueue;

    :try_start_d
    invoke-virtual {v7}, Ljava/util/concurrent/LinkedBlockingQueue;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Runnable;

    if-eqz v0, :cond_1a

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    goto :goto_16

    :catchall_6
    move-exception v0

    goto :goto_18

    :cond_1a
    sget v0, LGP;->h:I

    const-string v0, "%s: Worker has nothing to run"

    invoke-static {v3, v0, v6}, Lv50;->l(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    :goto_16
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result v0

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_1b

    invoke-virtual {v4}, LGP;->e()V

    goto :goto_17

    :cond_1b
    sget v4, LGP;->h:I

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {v3, v2, v6, v0}, Lv50;->m(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_17
    return-void

    :goto_18
    invoke-virtual {v5}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result v5

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_1c

    invoke-virtual {v4}, LGP;->e()V

    goto :goto_19

    :cond_1c
    sget v4, LGP;->h:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v2, v6, v4}, Lv50;->m(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_19
    throw v0

    :pswitch_14
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LSp;

    iput-boolean v6, v0, LSp;->c:Z

    iget-object v2, v0, LSp;->e:Ljava/lang/Object;

    check-cast v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;

    iget-object v4, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->P:LDn2;

    if-eqz v4, :cond_1d

    invoke-virtual {v4}, LDn2;->g()Z

    move-result v4

    if-eqz v4, :cond_1d

    iget v2, v0, LSp;->b:I

    invoke-virtual {v0, v2}, LSp;->a(I)V

    goto :goto_1a

    :cond_1d
    iget v4, v2, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->O:I

    if-ne v4, v3, :cond_1e

    iget v0, v0, LSp;->b:I

    invoke-virtual {v2, v0}, Lcom/google/android/material/bottomsheet/BottomSheetBehavior;->K(I)V

    :cond_1e
    :goto_1a
    return-void

    :pswitch_15
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LuP0;

    iget-object v2, v0, LuP0;->c:LEX;

    iget-object v3, v0, LuP0;->a:LEk;

    iget-boolean v4, v0, LuP0;->o:Z

    if-nez v4, :cond_1f

    goto/16 :goto_1c

    :cond_1f
    iget-boolean v4, v0, LuP0;->m:Z

    if-eqz v4, :cond_20

    iput-boolean v6, v0, LuP0;->m:Z

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v4

    iput-wide v4, v3, LEk;->e:J

    const-wide/16 v7, -0x1

    iput-wide v7, v3, LEk;->g:J

    iput-wide v4, v3, LEk;->f:J

    const/high16 v4, 0x3f000000    # 0.5f

    iput v4, v3, LEk;->h:F

    :cond_20
    iget-wide v4, v3, LEk;->g:J

    const-wide/16 v7, 0x0

    cmp-long v4, v4, v7

    if-lez v4, :cond_21

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v4

    iget-wide v9, v3, LEk;->g:J

    iget v11, v3, LEk;->i:I

    int-to-long v11, v11

    add-long/2addr v9, v11

    cmp-long v4, v4, v9

    if-lez v4, :cond_21

    goto :goto_1b

    :cond_21
    invoke-virtual {v0}, LuP0;->e()Z

    move-result v4

    if-nez v4, :cond_22

    :goto_1b
    iput-boolean v6, v0, LuP0;->o:Z

    goto :goto_1c

    :cond_22
    iget-boolean v4, v0, LuP0;->n:Z

    if-eqz v4, :cond_23

    iput-boolean v6, v0, LuP0;->n:Z

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v9

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/4 v13, 0x3

    const/4 v14, 0x0

    move-wide v11, v9

    invoke-static/range {v9 .. v16}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v4

    invoke-virtual {v2, v4}, LEX;->onTouchEvent(Landroid/view/MotionEvent;)Z

    invoke-virtual {v4}, Landroid/view/MotionEvent;->recycle()V

    :cond_23
    iget-wide v4, v3, LEk;->f:J

    cmp-long v4, v4, v7

    if-eqz v4, :cond_24

    invoke-static {}, Landroid/view/animation/AnimationUtils;->currentAnimationTimeMillis()J

    move-result-wide v4

    invoke-virtual {v3, v4, v5}, LEk;->a(J)F

    move-result v6

    const/high16 v7, -0x3f800000    # -4.0f

    mul-float/2addr v7, v6

    mul-float/2addr v7, v6

    const/high16 v8, 0x40800000    # 4.0f

    mul-float/2addr v6, v8

    add-float/2addr v6, v7

    iget-wide v7, v3, LEk;->f:J

    sub-long v7, v4, v7

    iput-wide v4, v3, LEk;->f:J

    long-to-float v4, v7

    mul-float/2addr v4, v6

    iget v3, v3, LEk;->d:F

    mul-float/2addr v4, v3

    float-to-int v3, v4

    iget-object v0, v0, LuP0;->q:LEX;

    invoke-virtual {v0, v3}, Landroid/widget/AbsListView;->scrollListBy(I)V

    sget-object v0, Lxn2;->a:Ljava/util/WeakHashMap;

    invoke-virtual {v2, v1}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    :goto_1c
    return-void

    :cond_24
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v2, "Cannot compute scroll delta before calling start()"

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_16
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LTc;

    monitor-enter v2

    :try_start_e
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LTc;

    iput-boolean v6, v0, LTc;->d:Z

    iget-object v3, v0, LTc;->b:LM11;

    invoke-interface {v3}, LM11;->now()J

    move-result-wide v3

    iget-wide v5, v0, LTc;->e:J

    sub-long/2addr v3, v5

    const-wide/16 v5, 0x7d0

    cmp-long v0, v3, v5

    if-lez v0, :cond_26

    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LTc;

    iget-object v0, v0, LTc;->f:Lro;

    iget-boolean v3, v0, Lro;->e:Z

    if-eqz v3, :cond_25

    iget-object v0, v0, Lro;->f:Lzo;

    if-eqz v0, :cond_27

    invoke-interface {v0}, Lzo;->onStop()V

    goto :goto_1d

    :cond_25
    invoke-virtual {v0}, Lro;->a()V

    goto :goto_1d

    :catchall_7
    move-exception v0

    goto :goto_1e

    :cond_26
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LTc;

    invoke-virtual {v0}, LTc;->d()V

    :cond_27
    :goto_1d
    monitor-exit v2

    return-void

    :goto_1e
    monitor-exit v2
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_7

    throw v0

    :pswitch_17
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lrc;

    invoke-virtual {v0, v1}, Landroid/graphics/drawable/Drawable;->unscheduleSelf(Ljava/lang/Runnable;)V

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->invalidateSelf()V

    return-void

    :pswitch_18
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v0, v1}, Landroid/view/View;->removeCallbacks(Ljava/lang/Runnable;)Z

    iget-object v8, v0, Landroidx/compose/ui/platform/AndroidComposeView;->u0:Landroid/view/MotionEvent;

    if-eqz v8, :cond_2b

    invoke-virtual {v8, v6}, Landroid/view/MotionEvent;->getToolType(I)I

    move-result v0

    if-ne v0, v2, :cond_28

    move v6, v5

    :cond_28
    invoke-virtual {v8}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    if-eqz v6, :cond_29

    const/16 v2, 0xa

    if-eq v0, v2, :cond_2b

    if-eq v0, v5, :cond_2b

    goto :goto_1f

    :cond_29
    if-eq v0, v5, :cond_2b

    :goto_1f
    const/4 v2, 0x7

    if-eq v0, v2, :cond_2a

    const/16 v4, 0x9

    if-eq v0, v4, :cond_2a

    move v9, v3

    goto :goto_20

    :cond_2a
    move v9, v2

    :goto_20
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-wide v10, v7, Landroidx/compose/ui/platform/AndroidComposeView;->v0:J

    const/4 v12, 0x0

    invoke-virtual/range {v7 .. v12}, Landroidx/compose/ui/platform/AndroidComposeView;->G(Landroid/view/MotionEvent;IJZ)V

    :cond_2b
    return-void

    :pswitch_19
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lu4;

    iget-object v2, v0, Lu4;->b:Lcom/adjust/sdk/AdjustTimeoutCallback;

    invoke-virtual {v2}, Lcom/adjust/sdk/AdjustTimeoutCallback;->getOnThirdPartySharingSettingsReadListener()Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;

    move-result-object v2

    if-eqz v2, :cond_2c

    invoke-interface {v2, v4}, Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;->onThirdPartySharingSettingsRead(Lcom/adjust/sdk/AdjustThirdPartySharingResult;)V

    :cond_2c
    iget-object v0, v0, Lu4;->b:Lcom/adjust/sdk/AdjustTimeoutCallback;

    invoke-virtual {v0, v4}, Lcom/adjust/sdk/AdjustTimeoutCallback;->setOnThirdPartySharingSettingsReadListener(Lcom/adjust/sdk/OnThirdPartySharingSettingsReadListener;)V

    return-void

    :pswitch_1a
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lu4;

    iget-object v2, v0, Lu4;->b:Lcom/adjust/sdk/AdjustTimeoutCallback;

    invoke-virtual {v2}, Lcom/adjust/sdk/AdjustTimeoutCallback;->getOnAttributionReadListener()Lcom/adjust/sdk/OnAttributionReadListener;

    move-result-object v2

    if-eqz v2, :cond_2d

    invoke-interface {v2, v4}, Lcom/adjust/sdk/OnAttributionReadListener;->onAttributionRead(Lcom/adjust/sdk/AdjustAttribution;)V

    :cond_2d
    iget-object v0, v0, Lu4;->b:Lcom/adjust/sdk/AdjustTimeoutCallback;

    invoke-virtual {v0, v4}, Lcom/adjust/sdk/AdjustTimeoutCallback;->setOnAttributionReadListener(Lcom/adjust/sdk/OnAttributionReadListener;)V

    return-void

    :pswitch_1b
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, Lu4;

    iget-object v2, v0, Lu4;->b:Lcom/adjust/sdk/AdjustTimeoutCallback;

    invoke-virtual {v2}, Lcom/adjust/sdk/AdjustTimeoutCallback;->getOnAdidReadListener()Lcom/adjust/sdk/OnAdidReadListener;

    move-result-object v2

    if-eqz v2, :cond_2e

    invoke-interface {v2, v4}, Lcom/adjust/sdk/OnAdidReadListener;->onAdidRead(Ljava/lang/String;)V

    :cond_2e
    iget-object v0, v0, Lu4;->b:Lcom/adjust/sdk/AdjustTimeoutCallback;

    invoke-virtual {v0, v4}, Lcom/adjust/sdk/AdjustTimeoutCallback;->setOnAdidReadListener(Lcom/adjust/sdk/OnAdidReadListener;)V

    return-void

    :pswitch_1c
    iget-object v0, v1, LW3;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :goto_21
    :try_start_f
    iget-object v2, v0, LTs;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/ref/ReferenceQueue;

    invoke-virtual {v2}, Ljava/lang/ref/ReferenceQueue;->remove()Ljava/lang/ref/Reference;

    move-result-object v2

    check-cast v2, LX3;

    invoke-virtual {v0, v2}, LTs;->S(LX3;)V
    :try_end_f
    .catch Ljava/lang/InterruptedException; {:try_start_f .. :try_end_f} :catch_2

    goto :goto_21

    :catch_2
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->interrupt()V

    goto :goto_21

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
