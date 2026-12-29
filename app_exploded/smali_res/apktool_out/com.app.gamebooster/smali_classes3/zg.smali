.class public final synthetic Lzg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/applovin/sdk/AppLovinSdk$SdkInitializationListener;
.implements Lcom/google/android/gms/tasks/Continuation;
.implements Landroidx/media3/common/util/ListenerSet$IterationFinishedEvent;
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements Ls50;
.implements LlQ;
.implements Lcom/google/android/gms/tasks/OnCompleteListener;
.implements Lcom/google/android/gms/ads/OnUserEarnedRewardListener;
.implements Lwt;
.implements Lexpo/modules/kotlin/jni/JNIFunctionBody;
.implements Lfk1;
.implements LBh2;
.implements LyK1;
.implements Lg42;
.implements Lcom/unity3d/ads/IUnityAdsTokenListener;
.implements Lt42;
.implements LOe0;
.implements Lcom/applovin/impl/w2$a;
.implements Lio/sentry/D0;
.implements Lio/sentry/F1;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Lzg;->a:I

    iput-object p2, p0, Lzg;->b:Ljava/lang/Object;

    iput-object p3, p0, Lzg;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(ILandroidx/media3/common/TrackGroup;[I)LgG1;
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v3, p2

    iget v1, v0, Lzg;->a:I

    packed-switch v1, :pswitch_data_0

    iget-object v1, v0, Lzg;->b:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, LhQ;

    iget-object v1, v0, Lzg;->c:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, Ljava/lang/String;

    .line 2
    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v8

    const/4 v1, 0x0

    move v4, v1

    .line 3
    :goto_0
    iget v1, v3, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v4, v1, :cond_0

    .line 4
    new-instance v1, LkQ;

    aget v6, p3, v4

    move/from16 v2, p1

    invoke-direct/range {v1 .. v7}, LkQ;-><init>(ILandroidx/media3/common/TrackGroup;ILhQ;ILjava/lang/String;)V

    .line 5
    invoke-virtual {v8, v1}, Les0;->a(Ljava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {v8}, Lis0;->g()LgG1;

    move-result-object v1

    return-object v1

    .line 7
    :pswitch_0
    iget-object v1, v0, Lzg;->b:Ljava/lang/Object;

    move-object v5, v1

    check-cast v5, LhQ;

    iget-object v1, v0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, [I

    .line 8
    aget v7, v1, p1

    .line 9
    iget v1, v5, Landroidx/media3/common/TrackSelectionParameters;->viewportWidth:I

    iget v2, v5, Landroidx/media3/common/TrackSelectionParameters;->viewportHeight:I

    iget-boolean v4, v5, Landroidx/media3/common/TrackSelectionParameters;->viewportOrientationMayChange:Z

    const v11, 0x7fffffff

    if-eq v1, v11, :cond_8

    if-ne v2, v11, :cond_1

    goto/16 :goto_6

    :cond_1
    move v8, v11

    const/4 v6, 0x0

    .line 10
    :goto_1
    iget v12, v3, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v6, v12, :cond_7

    .line 11
    invoke-virtual {v3, v6}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v12

    .line 12
    iget v13, v12, Landroidx/media3/common/Format;->width:I

    if-lez v13, :cond_6

    iget v14, v12, Landroidx/media3/common/Format;->height:I

    if-lez v14, :cond_6

    if-eqz v4, :cond_4

    if-le v13, v14, :cond_2

    const/4 v15, 0x1

    goto :goto_2

    :cond_2
    const/4 v15, 0x0

    :goto_2
    if-le v1, v2, :cond_3

    const/4 v9, 0x1

    goto :goto_3

    :cond_3
    const/4 v9, 0x0

    :goto_3
    if-eq v15, v9, :cond_4

    move v9, v1

    move v15, v2

    goto :goto_4

    :cond_4
    move v15, v1

    move v9, v2

    :goto_4
    mul-int v10, v13, v9

    mul-int v11, v14, v15

    if-lt v10, v11, :cond_5

    .line 13
    new-instance v9, Landroid/graphics/Point;

    invoke-static {v11, v13}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result v10

    invoke-direct {v9, v15, v10}, Landroid/graphics/Point;-><init>(II)V

    goto :goto_5

    .line 14
    :cond_5
    new-instance v11, Landroid/graphics/Point;

    invoke-static {v10, v14}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result v10

    invoke-direct {v11, v10, v9}, Landroid/graphics/Point;-><init>(II)V

    move-object v9, v11

    .line 15
    :goto_5
    iget v10, v12, Landroidx/media3/common/Format;->width:I

    iget v11, v12, Landroidx/media3/common/Format;->height:I

    mul-int v12, v10, v11

    .line 16
    iget v13, v9, Landroid/graphics/Point;->x:I

    int-to-float v13, v13

    const v14, 0x3f7ae148    # 0.98f

    mul-float/2addr v13, v14

    float-to-int v13, v13

    if-lt v10, v13, :cond_6

    iget v9, v9, Landroid/graphics/Point;->y:I

    int-to-float v9, v9

    mul-float/2addr v9, v14

    float-to-int v9, v9

    if-lt v11, v9, :cond_6

    if-ge v12, v8, :cond_6

    move v8, v12

    :cond_6
    add-int/lit8 v6, v6, 0x1

    const v11, 0x7fffffff

    goto :goto_1

    :cond_7
    move v9, v8

    goto :goto_7

    :cond_8
    :goto_6
    const v9, 0x7fffffff

    .line 17
    :goto_7
    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v10

    const/4 v4, 0x0

    .line 18
    :goto_8
    iget v1, v3, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v4, v1, :cond_b

    .line 19
    invoke-virtual {v3, v4}, Landroidx/media3/common/TrackGroup;->getFormat(I)Landroidx/media3/common/Format;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/Format;->getPixelCount()I

    move-result v1

    const v11, 0x7fffffff

    if-eq v9, v11, :cond_a

    const/4 v2, -0x1

    if-eq v1, v2, :cond_9

    if-gt v1, v9, :cond_9

    goto :goto_9

    :cond_9
    const/4 v8, 0x0

    goto :goto_a

    :cond_a
    :goto_9
    const/4 v8, 0x1

    .line 20
    :goto_a
    new-instance v1, LnQ;

    aget v6, p3, v4

    move/from16 v2, p1

    invoke-direct/range {v1 .. v8}, LnQ;-><init>(ILandroidx/media3/common/TrackGroup;ILhQ;IIZ)V

    .line 21
    invoke-virtual {v10, v1}, Les0;->a(Ljava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    move-object/from16 v3, p2

    goto :goto_8

    .line 22
    :cond_b
    invoke-virtual {v10}, Lis0;->g()LgG1;

    move-result-object v1

    return-object v1

    :pswitch_data_0
    .packed-switch 0x8
        :pswitch_0
    .end packed-switch
.end method

.method public a(Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/g0;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1, p1, p2}, Lcom/applovin/impl/g0;->a(Lcom/applovin/impl/g0;Ljava/util/List;Lcom/applovin/impl/n2;Lcom/applovin/impl/v2;)V

    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, Lzg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/ad/b;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Landroid/view/MotionEvent;

    check-cast p1, Lcom/applovin/impl/m5;

    invoke-static {v0, v1, p1}, Lcom/applovin/impl/sdk/ad/b;->z(Lcom/applovin/impl/sdk/ad/b;Landroid/view/MotionEvent;Lcom/applovin/impl/m5;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, LAK1;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, LXk;

    move-object v2, p1

    check-cast v2, Landroid/database/sqlite/SQLiteDatabase;

    iget-object p1, v0, LAK1;->d:LNk;

    iget v3, p1, LNk;->b:I

    invoke-virtual {v0, v2, v1, v3}, LAK1;->h(Landroid/database/sqlite/SQLiteDatabase;LXk;I)Ljava/util/ArrayList;

    move-result-object v10

    invoke-static {}, Las1;->values()[Las1;

    move-result-object v3

    array-length v4, v3

    const/4 v11, 0x0

    move v5, v11

    :goto_0
    if-ge v5, v4, :cond_3

    aget-object v6, v3, v5

    iget-object v7, v1, LXk;->c:Las1;

    if-ne v6, v7, :cond_0

    goto :goto_1

    :cond_0
    iget v7, p1, LNk;->b:I

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v8

    sub-int/2addr v7, v8

    if-gtz v7, :cond_1

    goto :goto_2

    :cond_1
    invoke-static {}, LXk;->a()LHS;

    move-result-object v8

    iget-object v9, v1, LXk;->a:Ljava/lang/String;

    invoke-virtual {v8, v9}, LHS;->R(Ljava/lang/String;)V

    if-eqz v6, :cond_2

    iput-object v6, v8, LHS;->c:Ljava/lang/Object;

    iget-object v6, v1, LXk;->b:[B

    iput-object v6, v8, LHS;->b:Ljava/lang/Object;

    invoke-virtual {v8}, LHS;->l()LXk;

    move-result-object v6

    invoke-virtual {v0, v2, v6, v7}, LAK1;->h(Landroid/database/sqlite/SQLiteDatabase;LXk;I)Ljava/util/ArrayList;

    move-result-object v6

    invoke-virtual {v10, v6}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "Null priority"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    :goto_2
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "event_id IN ("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move v1, v11

    :goto_3
    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v3

    const/4 v12, 0x1

    if-ge v1, v3, :cond_5

    invoke-virtual {v10, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LTk;

    iget-wide v3, v3, LTk;->a:J

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/util/ArrayList;->size()I

    move-result v3

    sub-int/2addr v3, v12

    if-ge v1, v3, :cond_4

    const/16 v3, 0x2c

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_4
    add-int/lit8 v1, v1, 0x1

    goto :goto_3

    :cond_5
    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const-string v1, "name"

    const-string v3, "value"

    const-string v4, "event_id"

    filled-new-array {v4, v1, v3}, [Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v8, 0x0

    const/4 v9, 0x0

    const-string v3, "event_metadata"

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-virtual/range {v2 .. v9}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1

    :goto_4
    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToNext()Z

    move-result v0

    if-eqz v0, :cond_7

    invoke-interface {v1, v11}, Landroid/database/Cursor;->getLong(I)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    if-nez v0, :cond_6

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    new-instance v2, LzK1;

    invoke-interface {v1, v12}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x2

    invoke-interface {v1, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4}, LzK1;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v2}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_4

    :cond_7
    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    invoke-virtual {v10}, Ljava/util/ArrayList;->listIterator()Ljava/util/ListIterator;

    move-result-object v0

    :goto_5
    invoke-interface {v0}, Ljava/util/ListIterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-interface {v0}, Ljava/util/ListIterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LTk;

    iget-wide v2, v1, LTk;->a:J

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {p1, v4}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_8

    goto :goto_5

    :cond_8
    iget-object v4, v1, LTk;->c:LMk;

    invoke-virtual {v4}, LMk;->c()LXx2;

    move-result-object v4

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {p1, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Set;

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_6
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LzK1;

    iget-object v7, v6, LzK1;->a:Ljava/lang/String;

    iget-object v6, v6, LzK1;->b:Ljava/lang/String;

    invoke-virtual {v4, v7, v6}, LXx2;->v(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_6

    :cond_9
    iget-object v1, v1, LTk;->b:LXk;

    invoke-virtual {v4}, LXx2;->C()LMk;

    move-result-object v4

    new-instance v5, LTk;

    invoke-direct {v5, v2, v3, v1, v4}, LTk;-><init>(JLXk;LMk;)V

    invoke-interface {v0, v5}, Ljava/util/ListIterator;->set(Ljava/lang/Object;)V

    goto :goto_5

    :cond_a
    return-object v10

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-interface {v1}, Landroid/database/Cursor;->close()V

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x13
        :pswitch_0
    .end packed-switch
.end method

.method public attachCompleter(Lut;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, Lzg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Landroid/content/Context;

    iget-object v0, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v0, Landroid/content/Intent;

    const-string v2, "bindService() returned false "

    new-instance v3, LBA0;

    invoke-direct {v3, v1, p1}, LBA0;-><init>(Landroid/content/Context;Lut;)V

    sget-object v4, LCA0;->j:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v5, 0x0

    const/4 v6, 0x1

    invoke-virtual {v4, v6, v5}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v5

    if-eqz v5, :cond_1

    const v5, -0x7fffffff

    :try_start_0
    invoke-virtual {v1, v0, v3, v5}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-static {v1}, LeM;->N(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object v0

    new-instance v2, LYN;

    const/16 v5, 0x15

    invoke-direct {v2, v5, v1, v3}, LYN;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object v5, p1, Lut;->c:LHH1;

    if-eqz v5, :cond_2

    invoke-interface {v5, v2, v0}, Lcom/google/common/util/concurrent/ListenableFuture;->addListener(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_0
    invoke-virtual {v1, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    invoke-virtual {v4, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    new-instance v5, Ljava/lang/RuntimeException;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v5}, Lut;->b(Ljava/lang/Throwable;)V
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :goto_0
    invoke-virtual {v1, v3}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    invoke-virtual {v4, v6}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p1, v0}, Lut;->b(Ljava/lang/Throwable;)V

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Binding to already bound service"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Lut;->b(Ljava/lang/Throwable;)V

    :cond_2
    :goto_1
    const-string p1, "JavaScriptSandbox Future"

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LTe;

    iget-object v0, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v0, [B

    new-instance v2, Lwz0;

    invoke-direct {v2, v1, p1}, Lwz0;-><init>(LTe;Lut;)V

    :try_start_1
    iget-object v3, v1, LTe;->b:Ljava/lang/Object;

    check-cast v3, LwA0;

    iget-object v3, v3, LwA0;->c:LCA0;

    iget-object v3, v3, LCA0;->h:Ljava/util/concurrent/ExecutorService;

    invoke-static {}, Landroid/os/ParcelFileDescriptor;->createPipe()[Landroid/os/ParcelFileDescriptor;

    move-result-object v4

    const/4 v5, 0x0

    aget-object v7, v4, v5

    const/4 v5, 0x1

    aget-object v4, v4, v5

    new-instance v5, Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;

    invoke-direct {v5, v4}, Landroid/os/ParcelFileDescriptor$AutoCloseOutputStream;-><init>(Landroid/os/ParcelFileDescriptor;)V

    new-instance v4, LQI1;

    const/16 v6, 0x18

    invoke-direct {v4, v6, v0, v5}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    new-instance v6, Landroid/content/res/AssetFileDescriptor;

    array-length v0, v0

    int-to-long v10, v0

    const-wide/16 v8, 0x0

    invoke-direct/range {v6 .. v11}, Landroid/content/res/AssetFileDescriptor;-><init>(Landroid/os/ParcelFileDescriptor;JJ)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_4

    :try_start_2
    iget-object v0, v1, LTe;->d:Ljava/lang/Object;

    check-cast v0, LRm0;

    check-cast v0, LPm0;

    invoke-virtual {v0, v6, v2}, LPm0;->h(Landroid/content/res/AssetFileDescriptor;Lwz0;)V
    :try_end_2
    .catch Landroid/os/DeadObjectException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Landroid/os/RemoteException; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_1
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_6

    :catch_1
    move-exception v0

    :goto_2
    move-object p1, v0

    goto :goto_3

    :catch_2
    move-exception v0

    goto :goto_2

    :catch_3
    move-exception v0

    goto :goto_5

    :goto_3
    :try_start_3
    invoke-virtual {v1, p1}, LTe;->g(Ljava/lang/Exception;)LFr;

    instance-of v0, p1, Ljava/lang/RuntimeException;

    if-eqz v0, :cond_3

    check-cast p1, Ljava/lang/RuntimeException;

    goto :goto_4

    :cond_3
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    move-object p1, v0

    :goto_4
    throw p1

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_7

    :goto_5
    invoke-virtual {v1, v0}, LTe;->g(Ljava/lang/Exception;)LFr;

    move-result-object v0

    invoke-virtual {v0}, LFr;->a()Landroidx/javascriptengine/IsolateTerminatedException;

    move-result-object v0

    invoke-virtual {p1, v0}, Lut;->b(Ljava/lang/Throwable;)V

    :goto_6
    iget-object v2, v1, LTe;->c:Ljava/lang/Object;

    monitor-enter v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    iget-object v0, v1, LTe;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    const-string p1, "evaluateJavascript Future"

    return-object p1

    :catch_4
    move-exception v0

    move-object p1, v0

    goto :goto_9

    :catchall_1
    move-exception v0

    move-object p1, v0

    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :goto_7
    :try_start_8
    invoke-virtual {v6}, Landroid/content/res/AssetFileDescriptor;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    goto :goto_8

    :catchall_2
    move-exception v0

    :try_start_9
    invoke-virtual {p1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_8
    throw p1
    :try_end_9
    .catch Ljava/io/IOException; {:try_start_9 .. :try_end_9} :catch_4

    :goto_9
    new-instance v0, Ljava/io/UncheckedIOException;

    invoke-direct {v0, p1}, Ljava/io/UncheckedIOException;-><init>(Ljava/io/IOException;)V

    throw v0

    :pswitch_1
    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LTe;

    iget-object v0, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    new-instance v2, Lvz0;

    invoke-direct {v2, v1, p1}, Lvz0;-><init>(LTe;Lut;)V

    :try_start_a
    iget-object v3, v1, LTe;->d:Ljava/lang/Object;

    check-cast v3, LRm0;

    check-cast v3, LPm0;

    invoke-virtual {v3, v0, v2}, LPm0;->g(Ljava/lang/String;Lvz0;)V

    iget-object v2, v1, LTe;->c:Ljava/lang/Object;

    monitor-enter v2
    :try_end_a
    .catch Landroid/os/DeadObjectException; {:try_start_a .. :try_end_a} :catch_7
    .catch Landroid/os/RemoteException; {:try_start_a .. :try_end_a} :catch_6
    .catch Ljava/lang/RuntimeException; {:try_start_a .. :try_end_a} :catch_5

    :try_start_b
    iget-object v0, v1, LTe;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    monitor-exit v2

    goto :goto_e

    :catchall_3
    move-exception v0

    monitor-exit v2
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    :try_start_c
    throw v0
    :try_end_c
    .catch Landroid/os/DeadObjectException; {:try_start_c .. :try_end_c} :catch_7
    .catch Landroid/os/RemoteException; {:try_start_c .. :try_end_c} :catch_6
    .catch Ljava/lang/RuntimeException; {:try_start_c .. :try_end_c} :catch_5

    :catch_5
    move-exception v0

    :goto_a
    move-object p1, v0

    goto :goto_b

    :catch_6
    move-exception v0

    goto :goto_a

    :catch_7
    move-exception v0

    goto :goto_d

    :goto_b
    invoke-virtual {v1, p1}, LTe;->g(Ljava/lang/Exception;)LFr;

    instance-of v0, p1, Ljava/lang/RuntimeException;

    if-eqz v0, :cond_4

    check-cast p1, Ljava/lang/RuntimeException;

    goto :goto_c

    :cond_4
    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    move-object p1, v0

    :goto_c
    throw p1

    :goto_d
    invoke-virtual {v1, v0}, LTe;->g(Ljava/lang/Exception;)LFr;

    move-result-object v0

    invoke-virtual {v0}, LFr;->a()Landroidx/javascriptengine/IsolateTerminatedException;

    move-result-object v0

    invoke-virtual {p1, v0}, Lut;->b(Ljava/lang/Throwable;)V

    :goto_e
    const-string p1, "evaluateJavascript Future"

    return-object p1

    :pswitch_data_0
    .packed-switch 0xd
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public c(Z)V
    .locals 4

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Lu62;

    sget-object v2, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Async result = "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "isMetroRunning()"

    invoke-virtual {v0, v3, v2}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {v1, p1}, Lu62;->e(Ljava/lang/Object;)V

    return-void
.end method

.method public d(LN61;)V
    .locals 2

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/swmansion/reanimated/ReanimatedModule;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/ArrayList;

    invoke-static {v0, v1, p1}, Lcom/swmansion/reanimated/ReanimatedModule;->a(Lcom/swmansion/reanimated/ReanimatedModule;Ljava/util/ArrayList;LN61;)V

    return-void
.end method

.method public e()[Lo50;
    .locals 3

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, LgP;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/Format;

    iget-object v2, v0, LgP;->c:LRP;

    invoke-virtual {v2, v1}, LRP;->c(Landroidx/media3/common/Format;)Z

    move-result v2

    if-eqz v2, :cond_0

    new-instance v2, LT22;

    iget-object v0, v0, LgP;->c:LRP;

    invoke-virtual {v0, v1}, LRP;->a(Landroidx/media3/common/Format;)LX22;

    move-result-object v0

    invoke-direct {v2, v0, v1}, LT22;-><init>(LX22;Landroidx/media3/common/Format;)V

    goto :goto_0

    :cond_0
    new-instance v2, LfP;

    invoke-direct {v2, v1}, LfP;-><init>(Landroidx/media3/common/Format;)V

    :goto_0
    const/4 v0, 0x1

    new-array v0, v0, [Lo50;

    const/4 v1, 0x0

    aput-object v2, v0, v1

    return-object v0
.end method

.method public execute()Ljava/lang/Object;
    .locals 7

    iget v0, p0, Lzg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lzk2;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    iget-object v3, v0, Lzk2;->i:LOx;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Integer;

    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    int-to-long v4, v4

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    check-cast v3, LAK1;

    sget-object v6, LVR0;->g:LVR0;

    invoke-virtual {v3, v4, v5, v6, v2}, LAK1;->i(JLVR0;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lzk2;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Iterable;

    iget-object v0, v0, Lzk2;->c:LH20;

    check-cast v0, LAK1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "DELETE FROM events WHERE _id in "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, LAK1;->A(Ljava/lang/Iterable;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0}, LAK1;->c()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/database/sqlite/SQLiteDatabase;->compileStatement(Ljava/lang/String;)Landroid/database/sqlite/SQLiteStatement;

    move-result-object v0

    invoke-virtual {v0}, Landroid/database/sqlite/SQLiteStatement;->execute()V

    :goto_1
    const/4 v0, 0x0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x17
        :pswitch_0
    .end packed-switch
.end method

.method public f(Lio/sentry/r0;)V
    .locals 3

    iget v0, p0, Lzg;->a:I

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    iget-object v2, p0, Lzg;->b:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast v2, Lio/sentry/r0;

    check-cast v1, Lio/sentry/f0;

    sget v0, Lio/sentry/android/core/ActivityLifecycleIntegration;->v:I

    if-ne p1, v2, :cond_0

    invoke-interface {v1}, Lio/sentry/f0;->E()V

    :cond_0
    return-void

    :pswitch_0
    check-cast v2, Lio/sentry/d3;

    check-cast v1, Lio/sentry/f0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-ne p1, v2, :cond_1

    invoke-interface {v1}, Lio/sentry/f0;->E()V

    :cond_1
    return-void

    :pswitch_data_0
    .packed-switch 0x1c
        :pswitch_0
    .end packed-switch
.end method

.method public g()Ljava/lang/Object;
    .locals 5

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/J0;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/L0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, Lio/sentry/L0;->nextDouble()D

    move-result-wide v0

    double-to-int v2, v0

    int-to-double v3, v2

    cmpl-double v3, v3, v0

    if-nez v3, :cond_0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :cond_0
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method

.method public invoke([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lwt1;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Lhg;

    .line 1
    const-string v2, "args"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, v0, Lwt1;->b:Lr42;

    .line 3
    iget-object v2, v0, Lr42;->h:Lkotlin/jvm/functions/Function1;

    invoke-static {v0, p1, v1}, Lhe;->b(Lhe;[Ljava/lang/Object;Lhg;)[Ljava/lang/Object;

    move-result-object p1

    invoke-interface {v2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    const/4 v0, 0x2

    .line 4
    invoke-static {v0, p1}, LY81;->p(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 7

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, LN7;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, LhY0;

    check-cast p1, LO7;

    .line 248
    check-cast p1, LkY0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 249
    iget-object v2, v0, LN7;->d:LrY0;

    if-nez v2, :cond_0

    goto :goto_0

    .line 250
    :cond_0
    new-instance v3, LH9;

    iget-object v4, v1, LhY0;->c:Landroidx/media3/common/Format;

    .line 251
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroidx/media3/common/Format;

    iget v5, v1, LhY0;->d:I

    iget-object v6, p1, LkY0;->b:LsP;

    iget-object v0, v0, LN7;->b:Landroidx/media3/common/Timeline;

    .line 252
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LrY0;

    .line 253
    invoke-virtual {v6, v0, v2}, LsP;->c(Landroidx/media3/common/Timeline;LrY0;)Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x8

    invoke-direct {v3, v4, v5, v0, v2}, LH9;-><init>(Ljava/lang/Object;ILjava/io/Serializable;I)V

    .line 254
    iget v0, v1, LhY0;->b:I

    if-eqz v0, :cond_3

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_3

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    :goto_0
    return-void

    .line 255
    :cond_1
    iput-object v3, p1, LkY0;->q:LH9;

    return-void

    .line 256
    :cond_2
    iput-object v3, p1, LkY0;->p:LH9;

    return-void

    .line 257
    :cond_3
    iput-object v3, p1, LkY0;->o:LH9;

    return-void
.end method

.method public invoke(Ljava/lang/Object;Landroidx/media3/common/FlagSet;)V
    .locals 24

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    iget-object v2, v1, Lzg;->b:Ljava/lang/Object;

    check-cast v2, LWM;

    iget-object v3, v1, Lzg;->c:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/common/Player;

    move-object/from16 v4, p1

    check-cast v4, LO7;

    .line 5
    iget-object v2, v2, LWM;->e:Landroid/util/SparseArray;

    .line 6
    new-instance v5, Landroid/util/SparseArray;

    invoke-virtual {v0}, Landroidx/media3/common/FlagSet;->size()I

    move-result v6

    invoke-direct {v5, v6}, Landroid/util/SparseArray;-><init>(I)V

    const/4 v6, 0x0

    move v7, v6

    .line 7
    :goto_0
    invoke-virtual {v0}, Landroidx/media3/common/FlagSet;->size()I

    move-result v8

    if-ge v7, v8, :cond_0

    .line 8
    invoke-virtual {v0, v7}, Landroidx/media3/common/FlagSet;->get(I)I

    move-result v8

    .line 9
    invoke-virtual {v2, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LN7;

    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LN7;

    invoke-virtual {v5, v8, v9}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_0

    .line 10
    :cond_0
    move-object v8, v4

    check-cast v8, LkY0;

    invoke-virtual {v8}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 11
    invoke-virtual {v0}, Landroidx/media3/common/FlagSet;->size()I

    move-result v2

    if-nez v2, :cond_1

    goto/16 :goto_36

    :cond_1
    move v2, v6

    .line 12
    :goto_1
    invoke-virtual {v0}, Landroidx/media3/common/FlagSet;->size()I

    move-result v4

    const/4 v7, 0x1

    const/16 v14, 0xb

    if-ge v2, v4, :cond_d

    .line 13
    invoke-virtual {v0, v2}, Landroidx/media3/common/FlagSet;->get(I)I

    move-result v4

    .line 14
    invoke-virtual {v5, v4}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LN7;

    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LN7;

    if-nez v4, :cond_6

    .line 15
    iget-object v10, v8, LkY0;->b:LsP;

    .line 16
    monitor-enter v10

    .line 17
    :try_start_0
    iget-object v4, v10, LsP;->d:LkY0;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    iget-object v4, v10, LsP;->e:Landroidx/media3/common/Timeline;

    .line 19
    iget-object v7, v9, LN7;->b:Landroidx/media3/common/Timeline;

    iput-object v7, v10, LsP;->e:Landroidx/media3/common/Timeline;

    .line 20
    iget-object v7, v10, LsP;->c:Ljava/util/HashMap;

    invoke-virtual {v7}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v7

    .line 21
    :cond_2
    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_5

    .line 22
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LrP;

    .line 23
    iget-object v12, v10, LsP;->e:Landroidx/media3/common/Timeline;

    invoke-virtual {v11, v4, v12}, LrP;->b(Landroidx/media3/common/Timeline;Landroidx/media3/common/Timeline;)Z

    move-result v12

    if-eqz v12, :cond_3

    .line 24
    invoke-virtual {v11, v9}, LrP;->a(LN7;)Z

    move-result v12

    if-eqz v12, :cond_2

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_4

    .line 25
    :cond_3
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->remove()V

    .line 26
    iget-boolean v12, v11, LrP;->e:Z

    if-eqz v12, :cond_2

    .line 27
    iget-object v12, v11, LrP;->a:Ljava/lang/String;

    .line 28
    iget-object v13, v10, LsP;->f:Ljava/lang/String;

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    .line 29
    invoke-virtual {v10, v11}, LsP;->a(LrP;)V

    .line 30
    :cond_4
    iget-object v12, v10, LsP;->d:LkY0;

    .line 31
    iget-object v11, v11, LrP;->a:Ljava/lang/String;

    .line 32
    invoke-virtual {v12, v9, v11}, LkY0;->d(LN7;Ljava/lang/String;)V

    goto :goto_2

    .line 33
    :cond_5
    invoke-virtual {v10, v9}, LsP;->d(LN7;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 34
    monitor-exit v10

    goto :goto_9

    :goto_4
    :try_start_1
    monitor-exit v10
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_6
    if-ne v4, v14, :cond_c

    .line 35
    iget-object v4, v8, LkY0;->b:LsP;

    iget v10, v8, LkY0;->k:I

    .line 36
    monitor-enter v4

    .line 37
    :try_start_2
    iget-object v11, v4, LsP;->d:LkY0;

    invoke-static {v11}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-nez v10, :cond_7

    goto :goto_5

    :cond_7
    move v7, v6

    .line 38
    :goto_5
    iget-object v10, v4, LsP;->c:Ljava/util/HashMap;

    invoke-virtual {v10}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v10

    invoke-interface {v10}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v10

    .line 39
    :cond_8
    :goto_6
    invoke-interface {v10}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_b

    .line 40
    invoke-interface {v10}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LrP;

    .line 41
    invoke-virtual {v11, v9}, LrP;->a(LN7;)Z

    move-result v12

    if-eqz v12, :cond_8

    .line 42
    invoke-interface {v10}, Ljava/util/Iterator;->remove()V

    .line 43
    iget-boolean v12, v11, LrP;->e:Z

    if-eqz v12, :cond_8

    .line 44
    iget-object v12, v11, LrP;->a:Ljava/lang/String;

    .line 45
    iget-object v13, v4, LsP;->f:Ljava/lang/String;

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v7, :cond_9

    if-eqz v12, :cond_9

    .line 46
    iget-boolean v13, v11, LrP;->f:Z

    goto :goto_7

    :catchall_1
    move-exception v0

    goto :goto_8

    :cond_9
    :goto_7
    if-eqz v12, :cond_a

    .line 47
    invoke-virtual {v4, v11}, LsP;->a(LrP;)V

    .line 48
    :cond_a
    iget-object v12, v4, LsP;->d:LkY0;

    .line 49
    iget-object v11, v11, LrP;->a:Ljava/lang/String;

    .line 50
    invoke-virtual {v12, v9, v11}, LkY0;->d(LN7;Ljava/lang/String;)V

    goto :goto_6

    .line 51
    :cond_b
    invoke-virtual {v4, v9}, LsP;->d(LN7;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 52
    monitor-exit v4

    goto :goto_9

    :goto_8
    :try_start_3
    monitor-exit v4
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0

    .line 53
    :cond_c
    iget-object v4, v8, LkY0;->b:LsP;

    invoke-virtual {v4, v9}, LsP;->e(LN7;)V

    :goto_9
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_1

    .line 54
    :cond_d
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v10

    .line 55
    invoke-virtual {v0, v6}, Landroidx/media3/common/FlagSet;->contains(I)Z

    move-result v2

    if-eqz v2, :cond_e

    .line 56
    invoke-virtual {v5, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LN7;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LN7;

    .line 57
    iget-object v4, v8, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-eqz v4, :cond_e

    .line 58
    iget-object v4, v2, LN7;->b:Landroidx/media3/common/Timeline;

    iget-object v2, v2, LN7;->d:LrY0;

    invoke-virtual {v8, v4, v2}, LkY0;->c(Landroidx/media3/common/Timeline;LrY0;)V

    :cond_e
    const/4 v2, 0x2

    .line 59
    invoke-virtual {v0, v2}, Landroidx/media3/common/FlagSet;->contains(I)Z

    move-result v4

    if-eqz v4, :cond_16

    .line 60
    iget-object v4, v8, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    if-eqz v4, :cond_16

    .line 61
    invoke-interface {v3}, Landroidx/media3/common/Player;->getCurrentTracks()Landroidx/media3/common/Tracks;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Tracks;->getGroups()Lns0;

    move-result-object v4

    .line 62
    invoke-virtual {v4, v6}, Lns0;->s(I)Ljs0;

    move-result-object v4

    .line 63
    :goto_a
    invoke-virtual {v4}, Ljs0;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_11

    invoke-virtual {v4}, Ljs0;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroidx/media3/common/Tracks$Group;

    move v14, v6

    .line 64
    :goto_b
    iget v12, v13, Landroidx/media3/common/Tracks$Group;->length:I

    if-ge v14, v12, :cond_10

    .line 65
    invoke-virtual {v13, v14}, Landroidx/media3/common/Tracks$Group;->isTrackSelected(I)Z

    move-result v12

    if-eqz v12, :cond_f

    .line 66
    invoke-virtual {v13, v14}, Landroidx/media3/common/Tracks$Group;->getTrackFormat(I)Landroidx/media3/common/Format;

    move-result-object v12

    iget-object v12, v12, Landroidx/media3/common/Format;->drmInitData:Landroidx/media3/common/DrmInitData;

    if-eqz v12, :cond_f

    goto :goto_c

    :cond_f
    add-int/lit8 v14, v14, 0x1

    goto :goto_b

    :cond_10
    const/16 v14, 0xb

    goto :goto_a

    :cond_11
    const/4 v12, 0x0

    :goto_c
    if-eqz v12, :cond_16

    .line 67
    iget-object v4, v8, LkY0;->j:Landroid/media/metrics/PlaybackMetrics$Builder;

    invoke-static {v4}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    invoke-static {v4}, LiY0;->i(Ljava/lang/Object;)Landroid/media/metrics/PlaybackMetrics$Builder;

    move-result-object v4

    move v13, v6

    .line 68
    :goto_d
    iget v14, v12, Landroidx/media3/common/DrmInitData;->schemeDataCount:I

    if-ge v13, v14, :cond_15

    .line 69
    invoke-virtual {v12, v13}, Landroidx/media3/common/DrmInitData;->get(I)Landroidx/media3/common/DrmInitData$SchemeData;

    move-result-object v14

    iget-object v14, v14, Landroidx/media3/common/DrmInitData$SchemeData;->uuid:Ljava/util/UUID;

    .line 70
    sget-object v2, Landroidx/media3/common/C;->WIDEVINE_UUID:Ljava/util/UUID;

    invoke-virtual {v14, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_12

    const/4 v2, 0x3

    goto :goto_e

    .line 71
    :cond_12
    sget-object v2, Landroidx/media3/common/C;->PLAYREADY_UUID:Ljava/util/UUID;

    invoke-virtual {v14, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_13

    const/4 v2, 0x2

    goto :goto_e

    .line 72
    :cond_13
    sget-object v2, Landroidx/media3/common/C;->CLEARKEY_UUID:Ljava/util/UUID;

    invoke-virtual {v14, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_14

    const/4 v2, 0x6

    goto :goto_e

    :cond_14
    add-int/lit8 v13, v13, 0x1

    const/4 v2, 0x2

    goto :goto_d

    :cond_15
    move v2, v7

    .line 73
    :goto_e
    invoke-static {v4, v2}, LiY0;->m(Landroid/media/metrics/PlaybackMetrics$Builder;I)V

    :cond_16
    const/16 v2, 0x3f3

    .line 74
    invoke-virtual {v0, v2}, Landroidx/media3/common/FlagSet;->contains(I)Z

    move-result v2

    if-eqz v2, :cond_17

    .line 75
    iget v2, v8, LkY0;->z:I

    add-int/2addr v2, v7

    iput v2, v8, LkY0;->z:I

    .line 76
    :cond_17
    iget-object v2, v8, LkY0;->n:Landroidx/media3/common/PlaybackException;

    const/4 v4, 0x5

    const/4 v12, 0x4

    if-nez v2, :cond_18

    move v13, v7

    move/from16 v18, v12

    const/16 v6, 0xd

    const/16 v16, 0x8

    const/16 v17, 0x7

    const/16 v20, 0x9

    const/16 v23, 0x6

    :goto_f
    const/4 v12, 0x2

    goto/16 :goto_1e

    .line 77
    :cond_18
    iget-object v13, v8, LkY0;->a:Landroid/content/Context;

    iget v15, v8, LkY0;->v:I

    if-ne v15, v12, :cond_19

    move v15, v7

    goto :goto_10

    :cond_19
    move v15, v6

    .line 78
    :goto_10
    iget v12, v2, Landroidx/media3/common/PlaybackException;->errorCode:I

    const/16 v9, 0x3e9

    if-ne v12, v9, :cond_1a

    .line 79
    new-instance v9, Lti;

    const/16 v12, 0x14

    invoke-direct {v9, v12, v6}, Lti;-><init>(II)V

    :goto_11
    const/16 v6, 0xd

    const/16 v16, 0x8

    const/16 v17, 0x7

    const/16 v18, 0x4

    const/16 v20, 0x9

    :goto_12
    const/16 v23, 0x6

    goto/16 :goto_1d

    .line 80
    :cond_1a
    instance-of v9, v2, Landroidx/media3/exoplayer/ExoPlaybackException;

    if-eqz v9, :cond_1c

    .line 81
    move-object v9, v2

    check-cast v9, Landroidx/media3/exoplayer/ExoPlaybackException;

    .line 82
    iget v12, v9, Landroidx/media3/exoplayer/ExoPlaybackException;->a:I

    if-ne v12, v7, :cond_1b

    move v12, v7

    goto :goto_13

    :cond_1b
    move v12, v6

    .line 83
    :goto_13
    iget v9, v9, Landroidx/media3/exoplayer/ExoPlaybackException;->e:I

    goto :goto_14

    :cond_1c
    move v9, v6

    move v12, v9

    .line 84
    :goto_14
    invoke-virtual {v2}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v20

    invoke-static/range {v20 .. v20}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v7, v20

    check-cast v7, Ljava/lang/Throwable;

    .line 85
    instance-of v14, v7, Ljava/io/IOException;

    const/16 v21, 0x19

    const/16 v22, 0x1a

    const/16 v6, 0x17

    if-eqz v14, :cond_31

    .line 86
    instance-of v9, v7, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    if-eqz v9, :cond_1d

    .line 87
    check-cast v7, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;

    iget v6, v7, Landroidx/media3/datasource/HttpDataSource$InvalidResponseCodeException;->d:I

    .line 88
    new-instance v9, Lti;

    invoke-direct {v9, v4, v6}, Lti;-><init>(II)V

    goto :goto_11

    .line 89
    :cond_1d
    instance-of v9, v7, Landroidx/media3/datasource/HttpDataSource$InvalidContentTypeException;

    if-nez v9, :cond_1e

    instance-of v9, v7, Landroidx/media3/common/ParserException;

    if-eqz v9, :cond_1f

    :cond_1e
    const/16 v6, 0x9

    const/4 v7, 0x4

    const/4 v12, 0x0

    const/4 v13, 0x7

    const/4 v14, 0x6

    const/16 v16, 0x8

    goto/16 :goto_1a

    .line 90
    :cond_1f
    instance-of v9, v7, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    if-nez v9, :cond_20

    instance-of v12, v7, Landroidx/media3/datasource/UdpDataSource$UdpDataSourceException;

    if-eqz v12, :cond_21

    :cond_20
    const/16 v6, 0x9

    const/4 v12, 0x0

    goto/16 :goto_17

    .line 91
    :cond_21
    iget v9, v2, Landroidx/media3/common/PlaybackException;->errorCode:I

    const/16 v12, 0x3ea

    const/16 v13, 0x15

    if-ne v9, v12, :cond_22

    .line 92
    new-instance v9, Lti;

    const/4 v6, 0x0

    invoke-direct {v9, v13, v6}, Lti;-><init>(II)V

    goto :goto_11

    .line 93
    :cond_22
    instance-of v9, v7, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    if-eqz v9, :cond_29

    .line 94
    invoke-virtual {v7}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v7

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Throwable;

    .line 95
    sget v9, Landroidx/media3/common/util/Util;->SDK_INT:I

    if-lt v9, v13, :cond_23

    instance-of v12, v7, Landroid/media/MediaDrm$MediaDrmStateException;

    if-eqz v12, :cond_23

    .line 96
    check-cast v7, Landroid/media/MediaDrm$MediaDrmStateException;

    invoke-virtual {v7}, Landroid/media/MediaDrm$MediaDrmStateException;->getDiagnosticInfo()Ljava/lang/String;

    move-result-object v6

    .line 97
    invoke-static {v6}, Landroidx/media3/common/util/Util;->getErrorCodeFromPlatformDiagnosticsInfo(Ljava/lang/String;)I

    move-result v6

    .line 98
    invoke-static {v6}, Landroidx/media3/common/util/Util;->getErrorCodeForMediaDrmErrorCode(I)I

    move-result v7

    packed-switch v7, :pswitch_data_0

    const/16 v7, 0x1b

    goto :goto_15

    :pswitch_0
    move/from16 v7, v22

    goto :goto_15

    :pswitch_1
    move/from16 v7, v21

    goto :goto_15

    :pswitch_2
    const/16 v7, 0x1c

    goto :goto_15

    :pswitch_3
    const/16 v7, 0x18

    .line 99
    :goto_15
    new-instance v9, Lti;

    invoke-direct {v9, v7, v6}, Lti;-><init>(II)V

    goto/16 :goto_11

    :cond_23
    if-lt v9, v6, :cond_24

    .line 100
    instance-of v9, v7, Landroid/media/MediaDrmResetException;

    if-eqz v9, :cond_24

    .line 101
    new-instance v9, Lti;

    const/4 v12, 0x0

    const/16 v13, 0x1b

    invoke-direct {v9, v13, v12}, Lti;-><init>(II)V

    goto/16 :goto_11

    :cond_24
    const/4 v12, 0x0

    .line 102
    instance-of v9, v7, Landroid/media/NotProvisionedException;

    if-eqz v9, :cond_25

    .line 103
    new-instance v9, Lti;

    const/16 v14, 0x18

    invoke-direct {v9, v14, v12}, Lti;-><init>(II)V

    goto/16 :goto_11

    .line 104
    :cond_25
    instance-of v9, v7, Landroid/media/DeniedByServerException;

    if-eqz v9, :cond_26

    .line 105
    new-instance v9, Lti;

    const/16 v6, 0x1d

    invoke-direct {v9, v6, v12}, Lti;-><init>(II)V

    goto/16 :goto_11

    .line 106
    :cond_26
    instance-of v9, v7, Landroidx/media3/exoplayer/drm/UnsupportedDrmException;

    if-eqz v9, :cond_27

    .line 107
    new-instance v9, Lti;

    invoke-direct {v9, v6, v12}, Lti;-><init>(II)V

    goto/16 :goto_11

    .line 108
    :cond_27
    instance-of v6, v7, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$MissingSchemeDataException;

    if-eqz v6, :cond_28

    .line 109
    new-instance v9, Lti;

    const/16 v15, 0x1c

    invoke-direct {v9, v15, v12}, Lti;-><init>(II)V

    goto/16 :goto_11

    .line 110
    :cond_28
    new-instance v9, Lti;

    const/16 v6, 0x1e

    invoke-direct {v9, v6, v12}, Lti;-><init>(II)V

    goto/16 :goto_11

    .line 111
    :cond_29
    instance-of v6, v7, Landroidx/media3/datasource/FileDataSource$FileDataSourceException;

    if-eqz v6, :cond_2b

    .line 112
    invoke-virtual {v7}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v6

    instance-of v6, v6, Ljava/io/FileNotFoundException;

    if-eqz v6, :cond_2b

    .line 113
    invoke-virtual {v7}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v6

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Throwable;

    invoke-virtual {v6}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v6

    .line 114
    sget v7, Landroidx/media3/common/util/Util;->SDK_INT:I

    if-lt v7, v13, :cond_2a

    instance-of v7, v6, Landroid/system/ErrnoException;

    if-eqz v7, :cond_2a

    check-cast v6, Landroid/system/ErrnoException;

    iget v6, v6, Landroid/system/ErrnoException;->errno:I

    sget v7, Landroid/system/OsConstants;->EACCES:I

    if-ne v6, v7, :cond_2a

    .line 115
    new-instance v9, Lti;

    const/16 v6, 0x20

    const/4 v12, 0x0

    invoke-direct {v9, v6, v12}, Lti;-><init>(II)V

    goto/16 :goto_11

    :cond_2a
    const/4 v12, 0x0

    .line 116
    new-instance v9, Lti;

    const/16 v6, 0x1f

    invoke-direct {v9, v6, v12}, Lti;-><init>(II)V

    goto/16 :goto_11

    :cond_2b
    const/4 v12, 0x0

    .line 117
    new-instance v9, Lti;

    const/16 v6, 0x9

    invoke-direct {v9, v6, v12}, Lti;-><init>(II)V

    :goto_16
    move/from16 v20, v6

    const/16 v6, 0xd

    const/16 v16, 0x8

    const/16 v17, 0x7

    const/16 v18, 0x4

    goto/16 :goto_12

    .line 118
    :goto_17
    invoke-static {v13}, Landroidx/media3/common/util/NetworkTypeObserver;->getInstance(Landroid/content/Context;)Landroidx/media3/common/util/NetworkTypeObserver;

    move-result-object v13

    invoke-virtual {v13}, Landroidx/media3/common/util/NetworkTypeObserver;->getNetworkType()I

    move-result v13

    const/4 v14, 0x1

    if-ne v13, v14, :cond_2c

    .line 119
    new-instance v9, Lti;

    const/4 v7, 0x3

    invoke-direct {v9, v7, v12}, Lti;-><init>(II)V

    goto :goto_16

    .line 120
    :cond_2c
    invoke-virtual {v7}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v13

    .line 121
    instance-of v14, v13, Ljava/net/UnknownHostException;

    if-eqz v14, :cond_2d

    .line 122
    new-instance v9, Lti;

    const/4 v14, 0x6

    invoke-direct {v9, v14, v12}, Lti;-><init>(II)V

    move/from16 v20, v6

    move/from16 v23, v14

    const/16 v6, 0xd

    const/16 v16, 0x8

    const/16 v17, 0x7

    :goto_18
    const/16 v18, 0x4

    goto/16 :goto_1d

    :cond_2d
    const/4 v14, 0x6

    .line 123
    instance-of v13, v13, Ljava/net/SocketTimeoutException;

    if-eqz v13, :cond_2e

    .line 124
    new-instance v9, Lti;

    const/4 v13, 0x7

    invoke-direct {v9, v13, v12}, Lti;-><init>(II)V

    move/from16 v20, v6

    move/from16 v17, v13

    move/from16 v23, v14

    const/16 v6, 0xd

    const/16 v16, 0x8

    goto :goto_18

    :cond_2e
    const/4 v13, 0x7

    if-eqz v9, :cond_2f

    .line 125
    check-cast v7, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;

    iget v7, v7, Landroidx/media3/datasource/HttpDataSource$HttpDataSourceException;->c:I

    const/4 v9, 0x1

    if-ne v7, v9, :cond_2f

    .line 126
    new-instance v9, Lti;

    const/4 v7, 0x4

    invoke-direct {v9, v7, v12}, Lti;-><init>(II)V

    move/from16 v20, v6

    move/from16 v18, v7

    move/from16 v17, v13

    move/from16 v23, v14

    const/16 v6, 0xd

    const/16 v16, 0x8

    goto/16 :goto_1d

    :cond_2f
    const/4 v7, 0x4

    .line 127
    new-instance v9, Lti;

    const/16 v15, 0x8

    invoke-direct {v9, v15, v12}, Lti;-><init>(II)V

    move/from16 v20, v6

    move/from16 v18, v7

    move/from16 v17, v13

    move/from16 v23, v14

    move/from16 v16, v15

    :goto_19
    const/16 v6, 0xd

    goto/16 :goto_1d

    .line 128
    :goto_1a
    new-instance v9, Lti;

    if-eqz v15, :cond_30

    const/16 v15, 0xa

    goto :goto_1b

    :cond_30
    const/16 v15, 0xb

    .line 129
    :goto_1b
    invoke-direct {v9, v15, v12}, Lti;-><init>(II)V

    move/from16 v20, v6

    move/from16 v18, v7

    move/from16 v17, v13

    move/from16 v23, v14

    goto :goto_19

    :cond_31
    const/4 v4, 0x0

    const/16 v13, 0x1b

    const/16 v14, 0x18

    const/16 v15, 0x1c

    const/16 v16, 0x8

    const/16 v17, 0x7

    const/16 v18, 0x4

    const/16 v20, 0x9

    const/16 v23, 0x6

    if-eqz v12, :cond_33

    if-eqz v9, :cond_32

    const/4 v13, 0x1

    if-ne v9, v13, :cond_33

    .line 130
    :cond_32
    new-instance v9, Lti;

    const/16 v6, 0x23

    invoke-direct {v9, v6, v4}, Lti;-><init>(II)V

    goto :goto_19

    :cond_33
    if-eqz v12, :cond_34

    const/4 v13, 0x3

    if-ne v9, v13, :cond_34

    .line 131
    new-instance v9, Lti;

    const/16 v6, 0xf

    invoke-direct {v9, v6, v4}, Lti;-><init>(II)V

    goto :goto_19

    :cond_34
    if-eqz v12, :cond_35

    const/4 v12, 0x2

    if-ne v9, v12, :cond_35

    .line 132
    new-instance v9, Lti;

    invoke-direct {v9, v6, v4}, Lti;-><init>(II)V

    goto :goto_19

    .line 133
    :cond_35
    instance-of v4, v7, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    if-eqz v4, :cond_36

    .line 134
    check-cast v7, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    iget-object v4, v7, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;->d:Ljava/lang/String;

    .line 135
    invoke-static {v4}, Landroidx/media3/common/util/Util;->getErrorCodeFromPlatformDiagnosticsInfo(Ljava/lang/String;)I

    move-result v4

    .line 136
    new-instance v9, Lti;

    const/16 v6, 0xd

    invoke-direct {v9, v6, v4}, Lti;-><init>(II)V

    goto/16 :goto_1d

    :cond_36
    const/16 v6, 0xd

    .line 137
    instance-of v4, v7, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    const/16 v9, 0xe

    if-eqz v4, :cond_37

    .line 138
    check-cast v7, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    iget v4, v7, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;->a:I

    .line 139
    new-instance v7, Lti;

    invoke-direct {v7, v9, v4}, Lti;-><init>(II)V

    move-object v9, v7

    goto :goto_1d

    .line 140
    :cond_37
    instance-of v4, v7, Ljava/lang/OutOfMemoryError;

    if-eqz v4, :cond_38

    .line 141
    new-instance v4, Lti;

    const/4 v12, 0x0

    invoke-direct {v4, v9, v12}, Lti;-><init>(II)V

    move-object v9, v4

    goto :goto_1d

    .line 142
    :cond_38
    instance-of v4, v7, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;

    if-eqz v4, :cond_39

    .line 143
    check-cast v7, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;

    iget v4, v7, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->a:I

    .line 144
    new-instance v9, Lti;

    const/16 v7, 0x11

    invoke-direct {v9, v7, v4}, Lti;-><init>(II)V

    goto :goto_1d

    .line 145
    :cond_39
    instance-of v4, v7, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;

    if-eqz v4, :cond_3a

    .line 146
    check-cast v7, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;

    iget v4, v7, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->a:I

    .line 147
    new-instance v9, Lti;

    const/16 v7, 0x12

    invoke-direct {v9, v7, v4}, Lti;-><init>(II)V

    goto :goto_1d

    .line 148
    :cond_3a
    instance-of v4, v7, Landroid/media/MediaCodec$CryptoException;

    if-eqz v4, :cond_3b

    .line 149
    check-cast v7, Landroid/media/MediaCodec$CryptoException;

    invoke-virtual {v7}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    move-result v4

    .line 150
    invoke-static {v4}, Landroidx/media3/common/util/Util;->getErrorCodeForMediaDrmErrorCode(I)I

    move-result v7

    packed-switch v7, :pswitch_data_1

    const/16 v14, 0x1b

    goto :goto_1c

    :pswitch_4
    move/from16 v14, v22

    goto :goto_1c

    :pswitch_5
    move/from16 v14, v21

    goto :goto_1c

    :pswitch_6
    move v14, v15

    .line 151
    :goto_1c
    :pswitch_7
    new-instance v9, Lti;

    invoke-direct {v9, v14, v4}, Lti;-><init>(II)V

    goto :goto_1d

    .line 152
    :cond_3b
    new-instance v9, Lti;

    const/16 v4, 0x16

    const/4 v12, 0x0

    invoke-direct {v9, v4, v12}, Lti;-><init>(II)V

    .line 153
    :goto_1d
    iget-object v4, v8, LkY0;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {}, LjY0;->f()Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object v7

    iget-wide v12, v8, LkY0;->d:J

    sub-long v12, v10, v12

    .line 154
    invoke-static {v7, v12, v13}, LiY0;->e(Landroid/media/metrics/PlaybackErrorEvent$Builder;J)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object v7

    iget v12, v9, Lti;->a:I

    .line 155
    invoke-static {v7, v12}, LiY0;->d(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object v7

    iget v9, v9, Lti;->b:I

    .line 156
    invoke-static {v7, v9}, LiY0;->t(Landroid/media/metrics/PlaybackErrorEvent$Builder;I)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object v7

    .line 157
    invoke-static {v7, v2}, LiY0;->f(Landroid/media/metrics/PlaybackErrorEvent$Builder;Landroidx/media3/common/PlaybackException;)Landroid/media/metrics/PlaybackErrorEvent$Builder;

    move-result-object v2

    .line 158
    invoke-static {v2}, LiY0;->g(Landroid/media/metrics/PlaybackErrorEvent$Builder;)Landroid/media/metrics/PlaybackErrorEvent;

    move-result-object v2

    .line 159
    invoke-static {v4, v2}, LiY0;->o(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackErrorEvent;)V

    const/4 v13, 0x1

    .line 160
    iput-boolean v13, v8, LkY0;->A:Z

    const/4 v12, 0x0

    .line 161
    iput-object v12, v8, LkY0;->n:Landroidx/media3/common/PlaybackException;

    goto/16 :goto_f

    .line 162
    :goto_1e
    invoke-virtual {v0, v12}, Landroidx/media3/common/FlagSet;->contains(I)Z

    move-result v2

    if-eqz v2, :cond_47

    .line 163
    invoke-interface {v3}, Landroidx/media3/common/Player;->getCurrentTracks()Landroidx/media3/common/Tracks;

    move-result-object v2

    .line 164
    invoke-virtual {v2, v12}, Landroidx/media3/common/Tracks;->isTypeSelected(I)Z

    move-result v4

    .line 165
    invoke-virtual {v2, v13}, Landroidx/media3/common/Tracks;->isTypeSelected(I)Z

    move-result v7

    const/4 v13, 0x3

    .line 166
    invoke-virtual {v2, v13}, Landroidx/media3/common/Tracks;->isTypeSelected(I)Z

    move-result v2

    if-nez v4, :cond_3d

    if-nez v7, :cond_3d

    if-eqz v2, :cond_3c

    goto :goto_1f

    :cond_3c
    move v4, v13

    move/from16 v14, v18

    const/4 v2, 0x0

    goto/16 :goto_26

    :cond_3d
    :goto_1f
    if-nez v4, :cond_40

    .line 167
    iget-object v4, v8, LkY0;->r:Landroidx/media3/common/Format;

    const/4 v12, 0x0

    invoke-static {v4, v12}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_3e

    move v4, v13

    move/from16 v14, v18

    goto :goto_21

    .line 168
    :cond_3e
    iget-object v4, v8, LkY0;->r:Landroidx/media3/common/Format;

    if-nez v4, :cond_3f

    move/from16 v19, v13

    const/4 v13, 0x1

    goto :goto_20

    :cond_3f
    move/from16 v19, v13

    const/4 v13, 0x0

    .line 169
    :goto_20
    iput-object v12, v8, LkY0;->r:Landroidx/media3/common/Format;

    const/4 v9, 0x1

    move/from16 v14, v18

    move/from16 v4, v19

    .line 170
    invoke-virtual/range {v8 .. v13}, LkY0;->e(IJLandroidx/media3/common/Format;I)V

    goto :goto_21

    :cond_40
    move v4, v13

    move/from16 v14, v18

    const/4 v12, 0x0

    :goto_21
    if-nez v7, :cond_43

    .line 171
    iget-object v7, v8, LkY0;->s:Landroidx/media3/common/Format;

    invoke-static {v7, v12}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_41

    goto :goto_23

    .line 172
    :cond_41
    iget-object v7, v8, LkY0;->s:Landroidx/media3/common/Format;

    if-nez v7, :cond_42

    const/4 v13, 0x1

    goto :goto_22

    :cond_42
    const/4 v13, 0x0

    .line 173
    :goto_22
    iput-object v12, v8, LkY0;->s:Landroidx/media3/common/Format;

    const/4 v9, 0x0

    .line 174
    invoke-virtual/range {v8 .. v13}, LkY0;->e(IJLandroidx/media3/common/Format;I)V

    :cond_43
    :goto_23
    if-nez v2, :cond_46

    .line 175
    iget-object v2, v8, LkY0;->t:Landroidx/media3/common/Format;

    invoke-static {v2, v12}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_44

    goto :goto_25

    .line 176
    :cond_44
    iget-object v2, v8, LkY0;->t:Landroidx/media3/common/Format;

    if-nez v2, :cond_45

    const/4 v13, 0x1

    goto :goto_24

    :cond_45
    const/4 v13, 0x0

    .line 177
    :goto_24
    iput-object v12, v8, LkY0;->t:Landroidx/media3/common/Format;

    const/4 v9, 0x2

    .line 178
    invoke-virtual/range {v8 .. v13}, LkY0;->e(IJLandroidx/media3/common/Format;I)V

    :cond_46
    :goto_25
    move-object v2, v12

    goto :goto_26

    :cond_47
    move/from16 v14, v18

    const/4 v2, 0x0

    const/4 v4, 0x3

    .line 179
    :goto_26
    iget-object v7, v8, LkY0;->o:LH9;

    invoke-virtual {v8, v7}, LkY0;->a(LH9;)Z

    move-result v7

    if-eqz v7, :cond_4a

    iget-object v7, v8, LkY0;->o:LH9;

    iget-object v9, v7, LH9;->c:Ljava/lang/Object;

    move-object v12, v9

    check-cast v12, Landroidx/media3/common/Format;

    iget v9, v12, Landroidx/media3/common/Format;->height:I

    const/4 v13, -0x1

    if-eq v9, v13, :cond_4a

    .line 180
    iget v7, v7, LH9;->b:I

    .line 181
    iget-object v9, v8, LkY0;->r:Landroidx/media3/common/Format;

    invoke-static {v9, v12}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_48

    goto :goto_28

    .line 182
    :cond_48
    iget-object v9, v8, LkY0;->r:Landroidx/media3/common/Format;

    if-nez v9, :cond_49

    if-nez v7, :cond_49

    const/4 v13, 0x1

    goto :goto_27

    :cond_49
    move v13, v7

    .line 183
    :goto_27
    iput-object v12, v8, LkY0;->r:Landroidx/media3/common/Format;

    const/4 v9, 0x1

    .line 184
    invoke-virtual/range {v8 .. v13}, LkY0;->e(IJLandroidx/media3/common/Format;I)V

    .line 185
    :goto_28
    iput-object v2, v8, LkY0;->o:LH9;

    .line 186
    :cond_4a
    iget-object v7, v8, LkY0;->p:LH9;

    invoke-virtual {v8, v7}, LkY0;->a(LH9;)Z

    move-result v7

    if-eqz v7, :cond_4d

    .line 187
    iget-object v7, v8, LkY0;->p:LH9;

    iget-object v9, v7, LH9;->c:Ljava/lang/Object;

    move-object v12, v9

    check-cast v12, Landroidx/media3/common/Format;

    iget v7, v7, LH9;->b:I

    .line 188
    iget-object v9, v8, LkY0;->s:Landroidx/media3/common/Format;

    invoke-static {v9, v12}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4b

    goto :goto_2a

    .line 189
    :cond_4b
    iget-object v9, v8, LkY0;->s:Landroidx/media3/common/Format;

    if-nez v9, :cond_4c

    if-nez v7, :cond_4c

    const/4 v13, 0x1

    goto :goto_29

    :cond_4c
    move v13, v7

    .line 190
    :goto_29
    iput-object v12, v8, LkY0;->s:Landroidx/media3/common/Format;

    const/4 v9, 0x0

    .line 191
    invoke-virtual/range {v8 .. v13}, LkY0;->e(IJLandroidx/media3/common/Format;I)V

    .line 192
    :goto_2a
    iput-object v2, v8, LkY0;->p:LH9;

    .line 193
    :cond_4d
    iget-object v7, v8, LkY0;->q:LH9;

    invoke-virtual {v8, v7}, LkY0;->a(LH9;)Z

    move-result v7

    if-eqz v7, :cond_50

    .line 194
    iget-object v7, v8, LkY0;->q:LH9;

    iget-object v9, v7, LH9;->c:Ljava/lang/Object;

    move-object v12, v9

    check-cast v12, Landroidx/media3/common/Format;

    iget v7, v7, LH9;->b:I

    .line 195
    iget-object v9, v8, LkY0;->t:Landroidx/media3/common/Format;

    invoke-static {v9, v12}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_4e

    goto :goto_2c

    .line 196
    :cond_4e
    iget-object v9, v8, LkY0;->t:Landroidx/media3/common/Format;

    if-nez v9, :cond_4f

    if-nez v7, :cond_4f

    const/4 v13, 0x1

    goto :goto_2b

    :cond_4f
    move v13, v7

    .line 197
    :goto_2b
    iput-object v12, v8, LkY0;->t:Landroidx/media3/common/Format;

    const/4 v9, 0x2

    .line 198
    invoke-virtual/range {v8 .. v13}, LkY0;->e(IJLandroidx/media3/common/Format;I)V

    .line 199
    :goto_2c
    iput-object v2, v8, LkY0;->q:LH9;

    .line 200
    :cond_50
    iget-object v2, v8, LkY0;->a:Landroid/content/Context;

    .line 201
    invoke-static {v2}, Landroidx/media3/common/util/NetworkTypeObserver;->getInstance(Landroid/content/Context;)Landroidx/media3/common/util/NetworkTypeObserver;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/media3/common/util/NetworkTypeObserver;->getNetworkType()I

    move-result v2

    packed-switch v2, :pswitch_data_2

    :pswitch_8
    const/4 v9, 0x1

    goto :goto_2d

    :pswitch_9
    move/from16 v9, v17

    goto :goto_2d

    :pswitch_a
    move/from16 v9, v16

    goto :goto_2d

    :pswitch_b
    move v9, v4

    goto :goto_2d

    :pswitch_c
    move/from16 v9, v23

    goto :goto_2d

    :pswitch_d
    const/4 v9, 0x5

    goto :goto_2d

    :pswitch_e
    move v9, v14

    goto :goto_2d

    :pswitch_f
    const/4 v9, 0x2

    goto :goto_2d

    :pswitch_10
    move/from16 v9, v20

    goto :goto_2d

    :pswitch_11
    const/4 v9, 0x0

    .line 202
    :goto_2d
    iget v2, v8, LkY0;->m:I

    if-eq v9, v2, :cond_51

    .line 203
    iput v9, v8, LkY0;->m:I

    .line 204
    iget-object v2, v8, LkY0;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {}, LjY0;->e()Landroid/media/metrics/NetworkEvent$Builder;

    move-result-object v7

    .line 205
    invoke-static {v7, v9}, LiY0;->a(Landroid/media/metrics/NetworkEvent$Builder;I)Landroid/media/metrics/NetworkEvent$Builder;

    move-result-object v7

    iget-wide v12, v8, LkY0;->d:J

    sub-long v12, v10, v12

    .line 206
    invoke-static {v7, v12, v13}, LiY0;->b(Landroid/media/metrics/NetworkEvent$Builder;J)Landroid/media/metrics/NetworkEvent$Builder;

    move-result-object v7

    .line 207
    invoke-static {v7}, LiY0;->c(Landroid/media/metrics/NetworkEvent$Builder;)Landroid/media/metrics/NetworkEvent;

    move-result-object v7

    .line 208
    invoke-static {v2, v7}, LiY0;->n(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/NetworkEvent;)V

    .line 209
    :cond_51
    invoke-interface {v3}, Landroidx/media3/common/Player;->getPlaybackState()I

    move-result v2

    const/4 v12, 0x2

    if-eq v2, v12, :cond_52

    const/4 v12, 0x0

    .line 210
    iput-boolean v12, v8, LkY0;->u:Z

    goto :goto_2e

    :cond_52
    const/4 v12, 0x0

    .line 211
    :goto_2e
    invoke-interface {v3}, Landroidx/media3/common/Player;->getPlayerError()Landroidx/media3/common/PlaybackException;

    move-result-object v2

    if-nez v2, :cond_53

    .line 212
    iput-boolean v12, v8, LkY0;->w:Z

    const/16 v2, 0xa

    goto :goto_2f

    :cond_53
    const/16 v2, 0xa

    .line 213
    invoke-virtual {v0, v2}, Landroidx/media3/common/FlagSet;->contains(I)Z

    move-result v7

    if-eqz v7, :cond_54

    const/4 v13, 0x1

    .line 214
    iput-boolean v13, v8, LkY0;->w:Z

    .line 215
    :cond_54
    :goto_2f
    invoke-interface {v3}, Landroidx/media3/common/Player;->getPlaybackState()I

    move-result v7

    .line 216
    iget-boolean v9, v8, LkY0;->u:Z

    if-eqz v9, :cond_55

    const/4 v13, 0x1

    const/4 v14, 0x5

    goto/16 :goto_32

    .line 217
    :cond_55
    iget-boolean v9, v8, LkY0;->w:Z

    if-eqz v9, :cond_56

    move v14, v6

    :goto_30
    const/4 v13, 0x1

    goto :goto_32

    :cond_56
    if-ne v7, v14, :cond_57

    const/4 v13, 0x1

    const/16 v14, 0xb

    goto :goto_32

    :cond_57
    const/16 v6, 0xc

    const/4 v12, 0x2

    if-ne v7, v12, :cond_5c

    .line 218
    iget v4, v8, LkY0;->l:I

    if-eqz v4, :cond_5b

    if-eq v4, v12, :cond_5b

    if-ne v4, v6, :cond_58

    goto :goto_31

    .line 219
    :cond_58
    invoke-interface {v3}, Landroidx/media3/common/Player;->getPlayWhenReady()Z

    move-result v4

    if-nez v4, :cond_59

    move/from16 v14, v17

    goto :goto_30

    .line 220
    :cond_59
    invoke-interface {v3}, Landroidx/media3/common/Player;->getPlaybackSuppressionReason()I

    move-result v3

    if-eqz v3, :cond_5a

    move v14, v2

    goto :goto_30

    :cond_5a
    move/from16 v14, v23

    goto :goto_30

    :cond_5b
    :goto_31
    move v14, v12

    goto :goto_30

    :cond_5c
    if-ne v7, v4, :cond_5f

    .line 221
    invoke-interface {v3}, Landroidx/media3/common/Player;->getPlayWhenReady()Z

    move-result v2

    if-nez v2, :cond_5d

    goto :goto_30

    .line 222
    :cond_5d
    invoke-interface {v3}, Landroidx/media3/common/Player;->getPlaybackSuppressionReason()I

    move-result v2

    if-eqz v2, :cond_5e

    move/from16 v14, v20

    goto :goto_30

    :cond_5e
    move v14, v4

    goto :goto_30

    :cond_5f
    const/4 v13, 0x1

    if-ne v7, v13, :cond_60

    .line 223
    iget v2, v8, LkY0;->l:I

    if-eqz v2, :cond_60

    move v14, v6

    goto :goto_32

    .line 224
    :cond_60
    iget v14, v8, LkY0;->l:I

    .line 225
    :goto_32
    iget v2, v8, LkY0;->l:I

    if-eq v2, v14, :cond_61

    .line 226
    iput v14, v8, LkY0;->l:I

    .line 227
    iput-boolean v13, v8, LkY0;->A:Z

    .line 228
    iget-object v2, v8, LkY0;->c:Landroid/media/metrics/PlaybackSession;

    invoke-static {}, LjY0;->i()Landroid/media/metrics/PlaybackStateEvent$Builder;

    move-result-object v3

    iget v4, v8, LkY0;->l:I

    .line 229
    invoke-static {v3, v4}, LjY0;->j(Landroid/media/metrics/PlaybackStateEvent$Builder;I)Landroid/media/metrics/PlaybackStateEvent$Builder;

    move-result-object v3

    iget-wide v6, v8, LkY0;->d:J

    sub-long/2addr v10, v6

    .line 230
    invoke-static {v3, v10, v11}, LjY0;->k(Landroid/media/metrics/PlaybackStateEvent$Builder;J)Landroid/media/metrics/PlaybackStateEvent$Builder;

    move-result-object v3

    .line 231
    invoke-static {v3}, LjY0;->l(Landroid/media/metrics/PlaybackStateEvent$Builder;)Landroid/media/metrics/PlaybackStateEvent;

    move-result-object v3

    .line 232
    invoke-static {v2, v3}, LjY0;->r(Landroid/media/metrics/PlaybackSession;Landroid/media/metrics/PlaybackStateEvent;)V

    :cond_61
    const/16 v2, 0x404

    .line 233
    invoke-virtual {v0, v2}, Landroidx/media3/common/FlagSet;->contains(I)Z

    move-result v0

    if-eqz v0, :cond_65

    .line 234
    iget-object v3, v8, LkY0;->b:LsP;

    .line 235
    invoke-virtual {v5, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LN7;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LN7;

    .line 236
    monitor-enter v3

    .line 237
    :try_start_4
    iget-object v2, v3, LsP;->f:Ljava/lang/String;

    if-eqz v2, :cond_62

    .line 238
    iget-object v4, v3, LsP;->c:Ljava/util/HashMap;

    invoke-virtual {v4, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LrP;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LrP;

    invoke-virtual {v3, v2}, LsP;->a(LrP;)V

    goto :goto_33

    :catchall_2
    move-exception v0

    goto :goto_35

    .line 239
    :cond_62
    :goto_33
    iget-object v2, v3, LsP;->c:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v2

    .line 240
    :cond_63
    :goto_34
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_64

    .line 241
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LrP;

    .line 242
    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    .line 243
    iget-boolean v5, v4, LrP;->e:Z

    if-eqz v5, :cond_63

    .line 244
    iget-object v5, v3, LsP;->d:LkY0;

    if-eqz v5, :cond_63

    .line 245
    iget-object v4, v4, LrP;->a:Ljava/lang/String;

    .line 246
    invoke-virtual {v5, v0, v4}, LkY0;->d(LN7;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    goto :goto_34

    .line 247
    :cond_64
    monitor-exit v3

    return-void

    :goto_35
    :try_start_5
    monitor-exit v3
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v0

    :cond_65
    :goto_36
    return-void

    :pswitch_data_0
    .packed-switch 0x1772
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0x1772
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x0
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_8
        :pswitch_b
        :pswitch_8
        :pswitch_a
        :pswitch_9
    .end packed-switch
.end method

.method public onComplete(Lcom/google/android/gms/tasks/Task;)V
    .locals 2

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/messaging/EnhancedIntentService;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Intent;

    invoke-static {v0, v1, p1}, Lcom/google/firebase/messaging/EnhancedIntentService;->b(Lcom/google/firebase/messaging/EnhancedIntentService;Landroid/content/Intent;Lcom/google/android/gms/tasks/Task;)V

    return-void
.end method

.method public onSdkInitialized(Lcom/applovin/sdk/AppLovinSdkConfiguration;)V
    .locals 2

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Lcom/facebook/react/bridge/Promise;

    invoke-static {v0, v1, p1}, Lcom/applovin/reactnative/AppLovinMAXModuleImpl;->c(Lcom/applovin/reactnative/AppLovinMAXModuleImpl;Lcom/facebook/react/bridge/Promise;Lcom/applovin/sdk/AppLovinSdkConfiguration;)V

    return-void
.end method

.method public onUnityAdsTokenReady(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/adapters/UnityAdsMediationAdapter;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Lcom/applovin/mediation/adapter/listeners/MaxSignalCollectionListener;

    invoke-static {v0, v1, p1}, Lcom/applovin/mediation/adapters/UnityAdsMediationAdapter;->a(Lcom/applovin/mediation/adapters/UnityAdsMediationAdapter;Lcom/applovin/mediation/adapter/listeners/MaxSignalCollectionListener;Ljava/lang/String;)V

    return-void
.end method

.method public onUserEarnedReward(Lcom/google/android/gms/ads/rewarded/RewardItem;)V
    .locals 2

    iget v0, p0, Lzg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/adapters/GoogleMediationAdapter;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/applovin/mediation/adapters/GoogleMediationAdapter;->a(Lcom/applovin/mediation/adapters/GoogleMediationAdapter;Ljava/lang/String;Lcom/google/android/gms/ads/rewarded/RewardItem;)V

    return-void

    :pswitch_0
    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/mediation/adapters/GoogleAdManagerMediationAdapter;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1, p1}, Lcom/applovin/mediation/adapters/GoogleAdManagerMediationAdapter;->a(Lcom/applovin/mediation/adapters/GoogleAdManagerMediationAdapter;Ljava/lang/String;Lcom/google/android/gms/ads/rewarded/RewardItem;)V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0xb
        :pswitch_0
    .end packed-switch
.end method

.method public then(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 2

    iget v0, p0, Lzg;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/android/gms/tasks/Task;

    invoke-static {v0, v1, p1}, Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;->a(Lcom/google/firebase/remoteconfig/internal/ConfigRealtimeHttpClient;Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    :pswitch_0
    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-static {v0, v1, p1}, Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler;->d(Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler;Ljava/util/HashMap;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    :pswitch_1
    iget-object v0, p0, Lzg;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler;

    iget-object v1, p0, Lzg;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/Date;

    invoke-static {v0, v1, p1}, Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler;->c(Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler;Ljava/util/Date;Lcom/google/android/gms/tasks/Task;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
