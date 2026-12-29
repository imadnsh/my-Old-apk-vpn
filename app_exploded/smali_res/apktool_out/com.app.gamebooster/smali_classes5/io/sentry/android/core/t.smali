.class public final synthetic Lio/sentry/android/core/t;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/I;Lio/sentry/android/core/H;)V
    .locals 0

    .line 1
    const/4 p1, 0x1

    iput p1, p0, Lio/sentry/android/core/t;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p2, p0, Lio/sentry/android/core/t;->a:I

    iput-object p1, p0, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 34

    move-object/from16 v1, p0

    iget v0, v1, Lio/sentry/android/core/t;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/w2;

    invoke-virtual {v0}, Lcom/applovin/impl/w2;->notifyDataSetChanged()V

    return-void

    :pswitch_0
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/sdk/controller/v;

    invoke-static {v0}, Lcom/ironsource/sdk/controller/v;->b(Lcom/ironsource/sdk/controller/v;)V

    return-void

    :pswitch_1
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/tg$b;

    invoke-static {v0}, Lcom/ironsource/tg$b;->b(Lcom/ironsource/tg$b;)V

    return-void

    :pswitch_2
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/i9;

    invoke-static {v0}, Lcom/ironsource/tg;->h(Lcom/ironsource/i9;)V

    return-void

    :pswitch_3
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/tg;

    invoke-static {v0}, Lcom/ironsource/tg;->f(Lcom/ironsource/tg;)V

    return-void

    :pswitch_4
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/s3;

    invoke-virtual {v0}, Lcom/applovin/impl/w2;->notifyDataSetChanged()V

    return-void

    :pswitch_5
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/r5;

    invoke-virtual {v0}, Lcom/applovin/impl/q5;->e()V

    return-void

    :pswitch_6
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/q8;

    invoke-static {v0}, Lcom/applovin/impl/q8;->c(Lcom/applovin/impl/q8;)V

    return-void

    :pswitch_7
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/l6;

    invoke-static {v0}, Lcom/applovin/impl/l6;->p(Lcom/applovin/impl/l6;)V

    return-void

    :pswitch_8
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/k6;

    invoke-static {v0}, Lcom/applovin/impl/k6;->g(Lcom/applovin/impl/k6;)V

    return-void

    :pswitch_9
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/j5;

    invoke-static {v0}, Lcom/applovin/impl/j5;->b(Lcom/applovin/impl/j5;)V

    return-void

    :pswitch_a
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/transport/p;

    iget-object v2, v0, Lio/sentry/transport/p;->d:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v2}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lio/sentry/transport/o;

    invoke-interface {v3, v0}, Lio/sentry/transport/o;->i(Lio/sentry/transport/p;)V

    goto :goto_0

    :cond_0
    return-void

    :pswitch_b
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/react/h;

    sget-object v2, Lio/sentry/react/h;->h:Lio/sentry/android/core/T;

    iget-object v3, v0, Lio/sentry/react/h;->b:Lio/sentry/android/core/A0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    const-wide/32 v5, 0xf4240

    mul-long/2addr v3, v5

    long-to-double v3, v3

    const-wide v5, 0x41cdcd6500000000L    # 1.0E9

    div-double/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v3

    iget-object v4, v0, Lio/sentry/react/h;->g:Ljava/lang/String;

    const/4 v5, 0x0

    if-nez v4, :cond_1

    sget-object v0, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    const-string v3, "[TimeToDisplay] parentSpanId removed before frame was rendered."

    new-array v4, v5, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v3, v4}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    iget-boolean v4, v0, Lio/sentry/react/h;->d:Z

    if-eqz v4, :cond_2

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "ttid-"

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lio/sentry/react/h;->g:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v2, Lio/sentry/react/p;->a:Lre0;

    invoke-virtual {v2, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_2
    iget-boolean v4, v0, Lio/sentry/react/h;->e:Z

    if-eqz v4, :cond_3

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "ttfd-"

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Lio/sentry/react/h;->g:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v2, Lio/sentry/react/p;->a:Lre0;

    invoke-virtual {v2, v0, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "[TimeToDisplay] display type removed before frame was rendered."

    new-array v4, v5, [Ljava/lang/Object;

    invoke-virtual {v2, v0, v3, v4}, Lio/sentry/android/core/T;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_1
    return-void

    :pswitch_c
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/react/g;

    iget-object v0, v0, Lio/sentry/react/g;->p:Lio/sentry/android/core/A0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    const-wide/32 v4, 0xf4240

    mul-long/2addr v2, v4

    long-to-double v2, v2

    const-wide v4, 0x41cdcd6500000000L    # 1.0E9

    div-double/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    sget-object v2, Lio/sentry/react/p;->b:Ljava/lang/String;

    if-eqz v2, :cond_4

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ttid-navigation-"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lio/sentry/react/p;->b:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    sget-object v3, Lio/sentry/react/p;->a:Lre0;

    invoke-virtual {v3, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    return-void

    :pswitch_d
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, LXx2;

    iget-object v2, v0, LXx2;->d:Ljava/lang/Object;

    check-cast v2, Lio/sentry/m2;

    iget-object v0, v0, LXx2;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getShutdownTimeoutMillis()J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Lio/sentry/m2;->b(J)V

    return-void

    :pswitch_e
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/logger/d;

    iget-object v2, v0, Lio/sentry/logger/d;->d:Lio/sentry/m2;

    iget-object v0, v0, Lio/sentry/logger/d;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getShutdownTimeoutMillis()J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Lio/sentry/m2;->b(J)V

    return-void

    :pswitch_f
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/capture/c;

    iget-object v2, v0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Lio/sentry/android/replay/i;->close()V

    :cond_5
    iget-object v2, v0, Lio/sentry/android/replay/capture/c;->k:Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v3, 0x0

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Lio/sentry/android/replay/capture/c;->m(Ljava/util/Date;)V

    sget-object v2, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    const-string v3, "EMPTY_ID"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v0, Lio/sentry/android/replay/capture/c;->m:Lio/sentry/android/replay/capture/b;

    sget-object v4, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v5, 0x3

    aget-object v4, v4, v5

    invoke-virtual {v3, v0, v4, v2}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void

    :pswitch_10
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/v;

    iget-object v2, v0, Lio/sentry/android/replay/v;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_2

    :cond_6
    new-instance v2, LUc1;

    const/16 v3, 0xa

    invoke-direct {v2, v0, v3}, LUc1;-><init>(Ljava/lang/Object;I)V

    :try_start_0
    sget-object v0, Lio/sentry/android/replay/B;->b:Ljava/lang/Object;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_7

    sget-object v3, Lio/sentry/android/replay/B;->c:Ljava/lang/Object;

    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/reflect/Field;

    if-eqz v3, :cond_7

    invoke-virtual {v3, v0}, Ljava/lang/reflect/Field;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/util/ArrayList;

    invoke-virtual {v2, v4}, LUc1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v3, v0, v2}, Ljava/lang/reflect/Field;->set(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    const-string v2, "WindowManagerSpy"

    invoke-static {v2, v0}, Landroid/util/Log;->w(Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_7
    :goto_2
    return-void

    :pswitch_11
    const-string v0, ""

    iget-object v2, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/replay/ReplayIntegration;

    sget-object v19, Ls00;->a:Ls00;

    const-string v3, "options"

    iget-object v4, v2, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v4, :cond_2a

    invoke-virtual {v4}, Lio/sentry/U2;->findPersistingScopeObserver()Lio/sentry/cache/g;

    move-result-object v4

    if-eqz v4, :cond_29

    iget-object v6, v2, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v6, :cond_28

    const-string v7, "replay.json"

    const-class v8, Ljava/lang/String;

    invoke-virtual {v4, v6, v7, v8}, Lio/sentry/cache/g;->p(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    if-nez v6, :cond_8

    goto/16 :goto_1c

    :cond_8
    new-instance v8, Lio/sentry/protocol/w;

    invoke-direct {v8, v6}, Lio/sentry/protocol/w;-><init>(Ljava/lang/String;)V

    sget-object v7, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    invoke-virtual {v8, v7}, Lio/sentry/protocol/w;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_9

    invoke-virtual {v2, v0}, Lio/sentry/android/replay/ReplayIntegration;->Q(Ljava/lang/String;)V

    goto/16 :goto_1d

    :cond_9
    iget-object v7, v2, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v7, :cond_27

    invoke-virtual {v7}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x0

    if-eqz v9, :cond_b

    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v9

    if-nez v9, :cond_a

    goto :goto_3

    :cond_a
    new-instance v9, Ljava/io/File;

    invoke-virtual {v7}, Lio/sentry/U2;->getCacheDirPath()Ljava/lang/String;

    move-result-object v11

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v12, Ljava/lang/StringBuilder;

    const-string v13, "replay_"

    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-direct {v9, v11, v12}, Ljava/io/File;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/io/File;->mkdirs()Z

    goto :goto_4

    :cond_b
    :goto_3
    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v9

    sget-object v11, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v12, "SentryOptions.cacheDirPath is not set, session replay is no-op"

    new-array v13, v10, [Ljava/lang/Object;

    invoke-interface {v9, v11, v12, v13}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v9, 0x0

    :goto_4
    new-instance v11, Ljava/io/File;

    const-string v12, ".ongoing_segment"

    invoke-direct {v11, v9, v12}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v11}, Ljava/io/File;->exists()Z

    move-result v12

    if-nez v12, :cond_c

    invoke-virtual {v7}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v7

    sget-object v10, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v11, "No ongoing segment found for replay: %s"

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v12

    invoke-interface {v7, v10, v11, v12}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v9}, Lio/sentry/util/b;->g(Ljava/io/File;)Z

    move-object/from16 v20, v3

    move-object/from16 v31, v6

    const/4 v5, 0x0

    const/16 v17, 0x0

    goto/16 :goto_19

    :cond_c
    new-instance v12, Ljava/util/LinkedHashMap;

    invoke-direct {v12}, Ljava/util/LinkedHashMap;-><init>()V

    sget-object v13, Lfw;->a:Ljava/nio/charset/Charset;

    new-instance v14, Ljava/io/InputStreamReader;

    new-instance v15, Ljava/io/FileInputStream;

    invoke-direct {v15, v11}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-direct {v14, v15, v13}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    new-instance v11, Ljava/io/BufferedReader;

    const/16 v13, 0x2000

    invoke-direct {v11, v14, v13}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V

    :try_start_1
    invoke-static {v11}, LUv2;->Q(Ljava/io/BufferedReader;)LpQ1;

    move-result-object v13

    check-cast v13, LQD;

    invoke-virtual {v13}, LQD;->iterator()Ljava/util/Iterator;

    move-result-object v13

    :goto_5
    invoke-interface {v13}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_d

    invoke-interface {v13}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    const-string v16, "="

    const/16 v17, 0x0

    filled-new-array/range {v16 .. v16}, [Ljava/lang/String;

    move-result-object v5

    const/4 v15, 0x2

    invoke-static {v14, v5, v15}, Lx12;->X0(Ljava/lang/CharSequence;[Ljava/lang/String;I)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    const/4 v15, 0x1

    invoke-interface {v5, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-interface {v12, v14, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_5

    :catchall_1
    move-exception v0

    move-object v2, v0

    goto/16 :goto_1b

    :cond_d
    const/16 v17, 0x0

    invoke-interface {v11}, Ljava/io/Closeable;->close()V

    const-string v5, "config.height"

    invoke-virtual {v12, v5}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    if-eqz v5, :cond_e

    invoke-static {v5}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v5

    goto :goto_6

    :cond_e
    move-object/from16 v5, v17

    :goto_6
    const-string v11, "config.width"

    invoke-virtual {v12, v11}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    if-eqz v11, :cond_f

    invoke-static {v11}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v11

    goto :goto_7

    :cond_f
    move-object/from16 v11, v17

    :goto_7
    const-string v13, "config.frame-rate"

    invoke-virtual {v12, v13}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/String;

    if-eqz v13, :cond_10

    invoke-static {v13}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v13

    goto :goto_8

    :cond_10
    move-object/from16 v13, v17

    :goto_8
    const-string v14, "config.bit-rate"

    invoke-virtual {v12, v14}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    if-eqz v14, :cond_11

    invoke-static {v14}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v14

    goto :goto_9

    :cond_11
    move-object/from16 v14, v17

    :goto_9
    const-string v15, "segment.id"

    invoke-virtual {v12, v15}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/String;

    if-eqz v15, :cond_12

    invoke-static {v15}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v15

    goto :goto_a

    :cond_12
    move-object/from16 v15, v17

    :goto_a
    :try_start_2
    const-string v10, "segment.timestamp"

    invoke-virtual {v12, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/String;

    if-nez v10, :cond_13

    move-object v10, v0

    :cond_13
    invoke-static {v10}, Lio/sentry/config/a;->x(Ljava/lang/String;)Ljava/util/Date;

    move-result-object v10
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :goto_b
    move-object/from16 v20, v3

    goto :goto_c

    :catchall_2
    move-object/from16 v10, v17

    goto :goto_b

    :goto_c
    :try_start_3
    const-string v3, "replay.type"

    invoke-virtual {v12, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    if-nez v3, :cond_14

    move-object v3, v0

    :cond_14
    invoke-static {v3}, Lio/sentry/V2;->valueOf(Ljava/lang/String;)Lio/sentry/V2;

    move-result-object v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    goto :goto_d

    :catchall_3
    move-object/from16 v3, v17

    :goto_d
    if-eqz v5, :cond_21

    if-eqz v11, :cond_21

    if-eqz v13, :cond_21

    if-eqz v14, :cond_21

    if-eqz v15, :cond_21

    move-object/from16 v21, v5

    const/4 v5, -0x1

    move-object/from16 v31, v6

    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    move-result v6

    if-eq v6, v5, :cond_15

    if-eqz v10, :cond_15

    if-nez v3, :cond_16

    :cond_15
    :goto_e
    move-object/from16 v21, v7

    goto/16 :goto_18

    :cond_16
    new-instance v22, Lio/sentry/android/replay/y;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v23

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Integer;->intValue()I

    move-result v24

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v27

    invoke-virtual {v14}, Ljava/lang/Integer;->intValue()I

    move-result v28

    const/high16 v25, 0x3f800000    # 1.0f

    const/high16 v26, 0x3f800000    # 1.0f

    invoke-direct/range {v22 .. v28}, Lio/sentry/android/replay/y;-><init>(IIFFII)V

    new-instance v5, Lio/sentry/android/replay/i;

    invoke-direct {v5, v7, v8}, Lio/sentry/android/replay/i;-><init>(Lio/sentry/U2;Lio/sentry/protocol/w;)V

    iget-object v6, v5, Lio/sentry/android/replay/i;->h:Ljava/util/ArrayList;

    invoke-virtual {v5}, Lio/sentry/android/replay/i;->g()Ljava/io/File;

    move-result-object v11

    if-eqz v11, :cond_17

    new-instance v14, Lio/sentry/x;

    move-object/from16 v21, v7

    const/4 v7, 0x1

    invoke-direct {v14, v5, v7}, Lio/sentry/x;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v11, v14}, Ljava/io/File;->listFiles(Ljava/io/FilenameFilter;)[Ljava/io/File;

    goto :goto_f

    :cond_17
    move-object/from16 v21, v7

    :goto_f
    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_18

    invoke-virtual/range {v21 .. v21}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v5, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v6, "No frames found for replay: %s, deleting the replay"

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v3, v5, v6, v7}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v9}, Lio/sentry/util/b;->g(Ljava/io/File;)Z

    :goto_10
    move-object/from16 v5, v17

    goto/16 :goto_19

    :cond_18
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v9, 0x1

    if-le v7, v9, :cond_19

    new-instance v7, Lio/sentry/android/replay/g;

    const/4 v9, 0x0

    invoke-direct {v7, v9}, Lio/sentry/android/replay/g;-><init>(I)V

    invoke-static {v6, v7}, Lxz;->w0(Ljava/util/List;Ljava/util/Comparator;)V

    :cond_19
    const-string v7, "replay.flushed"

    invoke-virtual {v12, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    if-eqz v7, :cond_1a

    invoke-static {v7}, Lx12;->m1(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v7

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v7, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    goto :goto_11

    :cond_1a
    const/4 v7, 0x0

    :goto_11
    sget-object v9, Lio/sentry/V2;->SESSION:Lio/sentry/V2;

    if-eq v3, v9, :cond_1c

    if-eqz v7, :cond_1b

    goto :goto_12

    :cond_1b
    const/16 v25, 0x0

    goto :goto_13

    :cond_1c
    :goto_12
    invoke-virtual {v15}, Ljava/lang/Integer;->intValue()I

    move-result v7

    move/from16 v25, v7

    :goto_13
    if-ne v3, v9, :cond_1d

    move-object/from16 v24, v10

    goto :goto_14

    :cond_1d
    invoke-static {v6}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lio/sentry/android/replay/j;

    iget-wide v9, v7, Lio/sentry/android/replay/j;->b:J

    new-instance v7, Ljava/util/Date;

    invoke-direct {v7, v9, v10}, Ljava/util/Date;-><init>(J)V

    move-object/from16 v24, v7

    :goto_14
    invoke-static {v6}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/android/replay/j;

    iget-wide v6, v6, Lio/sentry/android/replay/j;->b:J

    invoke-virtual/range {v24 .. v24}, Ljava/util/Date;->getTime()J

    move-result-wide v9

    sub-long/2addr v6, v9

    const/16 v9, 0x3e8

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v10

    div-int/2addr v9, v10

    int-to-long v9, v9

    add-long v26, v6, v9

    const-string v6, "replay.recording"

    invoke-virtual {v12, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    if-eqz v6, :cond_20

    new-instance v7, Ljava/io/StringReader;

    invoke-direct {v7, v6}, Ljava/io/StringReader;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {v21 .. v21}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v6

    const-class v9, Lio/sentry/C1;

    invoke-interface {v6, v7, v9}, Lio/sentry/n0;->d(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/C1;

    if-eqz v6, :cond_1e

    iget-object v7, v6, Lio/sentry/C1;->b:Ljava/util/List;

    goto :goto_15

    :cond_1e
    move-object/from16 v7, v17

    :goto_15
    if-eqz v7, :cond_1f

    new-instance v7, Ljava/util/LinkedList;

    iget-object v6, v6, Lio/sentry/C1;->b:Ljava/util/List;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v6, Ljava/util/Collection;

    invoke-direct {v7, v6}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    goto :goto_16

    :cond_1f
    move-object/from16 v7, v17

    :goto_16
    if-eqz v7, :cond_20

    goto :goto_17

    :cond_20
    move-object/from16 v7, v19

    :goto_17
    new-instance v21, Lio/sentry/android/replay/e;

    const-string v6, "replay.screen-at-start"

    invoke-virtual {v12, v6}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    move-object/from16 v29, v6

    check-cast v29, Ljava/lang/String;

    check-cast v7, Ljava/lang/Iterable;

    new-instance v6, Lio/sentry/android/replay/g;

    const/4 v9, 0x1

    invoke-direct {v6, v9}, Lio/sentry/android/replay/g;-><init>(I)V

    invoke-static {v6, v7}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v30

    move-object/from16 v28, v3

    move-object/from16 v23, v5

    invoke-direct/range {v21 .. v30}, Lio/sentry/android/replay/e;-><init>(Lio/sentry/android/replay/y;Lio/sentry/android/replay/i;Ljava/util/Date;IJLio/sentry/V2;Ljava/lang/String;Ljava/util/List;)V

    move-object/from16 v5, v21

    goto :goto_19

    :cond_21
    move-object/from16 v31, v6

    goto/16 :goto_e

    :goto_18
    invoke-virtual/range {v21 .. v21}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v5, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v6, "Incorrect segment values found for replay: %s, deleting the replay"

    filled-new-array {v8}, [Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v3, v5, v6, v7}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v9}, Lio/sentry/util/b;->g(Ljava/io/File;)Z

    goto/16 :goto_10

    :goto_19
    if-nez v5, :cond_22

    invoke-virtual {v2, v0}, Lio/sentry/android/replay/ReplayIntegration;->Q(Ljava/lang/String;)V

    goto/16 :goto_1d

    :cond_22
    iget-object v0, v2, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v0, :cond_26

    const-string v3, "breadcrumbs.json"

    const-class v6, Ljava/util/List;

    invoke-virtual {v4, v0, v3, v6}, Lio/sentry/cache/g;->p(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    instance-of v3, v0, Ljava/util/List;

    if-eqz v3, :cond_23

    check-cast v0, Ljava/util/List;

    goto :goto_1a

    :cond_23
    move-object/from16 v0, v17

    :goto_1a
    iget-object v3, v2, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    iget-object v4, v2, Lio/sentry/android/replay/ReplayIntegration;->d:Lio/sentry/android/core/SentryAndroidOptions;

    if-eqz v4, :cond_25

    iget-wide v6, v5, Lio/sentry/android/replay/e;->e:J

    move-wide v9, v6

    iget-object v7, v5, Lio/sentry/android/replay/e;->c:Ljava/util/Date;

    move-wide v10, v9

    iget v9, v5, Lio/sentry/android/replay/e;->d:I

    iget-object v6, v5, Lio/sentry/android/replay/e;->a:Lio/sentry/android/replay/y;

    move-wide v11, v10

    iget v10, v6, Lio/sentry/android/replay/y;->b:I

    move-wide v12, v11

    iget v11, v6, Lio/sentry/android/replay/y;->a:I

    iget v14, v6, Lio/sentry/android/replay/y;->e:I

    iget v15, v6, Lio/sentry/android/replay/y;->f:I

    move-wide/from16 v16, v12

    iget-object v13, v5, Lio/sentry/android/replay/e;->b:Lio/sentry/android/replay/i;

    iget-object v12, v5, Lio/sentry/android/replay/e;->f:Lio/sentry/V2;

    iget-object v6, v5, Lio/sentry/android/replay/e;->g:Ljava/lang/String;

    move-object/from16 v18, v0

    new-instance v0, Ljava/util/LinkedList;

    iget-object v5, v5, Lio/sentry/android/replay/e;->h:Ljava/util/List;

    check-cast v5, Ljava/util/Collection;

    invoke-direct {v0, v5}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    move-object/from16 v20, v19

    move-wide/from16 v32, v16

    move-object/from16 v16, v6

    move-wide/from16 v5, v32

    move-object/from16 v17, v18

    move-object/from16 v18, v0

    move-object/from16 v0, v31

    invoke-static/range {v3 .. v20}, Lio/sentry/android/replay/capture/g;->a(Lio/sentry/h0;Lio/sentry/U2;JLjava/util/Date;Lio/sentry/protocol/w;IIILio/sentry/V2;Lio/sentry/android/replay/i;IILjava/lang/String;Ljava/util/List;Ljava/util/Deque;Ljava/util/List;Ljava/util/List;)Lio/sentry/android/replay/capture/j;

    move-result-object v3

    instance-of v4, v3, Lio/sentry/android/replay/capture/h;

    if-eqz v4, :cond_24

    new-instance v4, Lio/sentry/android/replay/l;

    invoke-direct {v4}, Ljava/lang/Object;-><init>()V

    invoke-static {v4}, Lio/sentry/util/b;->f(Ljava/lang/Object;)Lio/sentry/L;

    move-result-object v4

    check-cast v3, Lio/sentry/android/replay/capture/h;

    iget-object v5, v2, Lio/sentry/android/replay/ReplayIntegration;->e:Lio/sentry/M1;

    if-eqz v5, :cond_24

    iget-object v6, v3, Lio/sentry/android/replay/capture/h;->a:Lio/sentry/W2;

    iget-object v3, v3, Lio/sentry/android/replay/capture/h;->b:Lio/sentry/C1;

    iput-object v3, v4, Lio/sentry/L;->h:Lio/sentry/C1;

    invoke-virtual {v5, v6, v4}, Lio/sentry/M1;->t(Lio/sentry/W2;Lio/sentry/L;)Lio/sentry/protocol/w;

    :cond_24
    invoke-virtual {v2, v0}, Lio/sentry/android/replay/ReplayIntegration;->Q(Ljava/lang/String;)V

    goto :goto_1d

    :cond_25
    invoke-static/range {v20 .. v20}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_26
    invoke-static/range {v20 .. v20}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :goto_1b
    :try_start_4
    throw v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    :catchall_4
    move-exception v0

    invoke-static {v11, v2}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    :cond_27
    move-object/from16 v20, v3

    const/16 v17, 0x0

    invoke-static/range {v20 .. v20}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_28
    move-object/from16 v20, v3

    const/16 v17, 0x0

    invoke-static/range {v20 .. v20}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :cond_29
    :goto_1c
    invoke-virtual {v2, v0}, Lio/sentry/android/replay/ReplayIntegration;->Q(Ljava/lang/String;)V

    :goto_1d
    return-void

    :cond_2a
    move-object/from16 v20, v3

    const/16 v17, 0x0

    invoke-static/range {v20 .. v20}, Lbz0;->d0(Ljava/lang/String;)V

    throw v17

    :pswitch_12
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/ndk/d;

    iget-object v0, v0, Lio/sentry/android/ndk/d;->b:Lio/sentry/ndk/NativeScope;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lio/sentry/ndk/NativeScope;->nativeClearAttachments()V

    return-void

    :pswitch_13
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/internal/modules/f;

    invoke-virtual {v0}, Lio/sentry/internal/modules/d;->a()Ljava/util/Map;

    return-void

    :pswitch_14
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/anr/AnrProfilingIntegration;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, Lio/sentry/android/core/anr/AnrProfilingIntegration;->e:J

    return-void

    :pswitch_15
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SystemEventsBreadcrumbsIntegration;

    iget-object v2, v0, Lio/sentry/android/core/SystemEventsBreadcrumbsIntegration;->c:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0, v2}, Lio/sentry/android/core/SystemEventsBreadcrumbsIntegration;->h(Lio/sentry/android/core/SentryAndroidOptions;)V

    return-void

    :pswitch_16
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/G0;

    iget-object v0, v0, Lio/sentry/android/core/G0;->h:LRW1;

    :goto_1e
    iget-object v2, v0, LRW1;->d:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/F0;

    if-eqz v2, :cond_2b

    iget-object v3, v2, Lio/sentry/android/core/F0;->c:Lio/sentry/android/core/F0;

    iput-object v3, v0, LRW1;->d:Ljava/lang/Object;

    iget-object v3, v0, LRW1;->c:Ljava/lang/Object;

    check-cast v3, Lio/sentry/android/core/T;

    iget-object v4, v3, Lio/sentry/android/core/T;->a:Ljava/lang/Object;

    check-cast v4, Lio/sentry/android/core/F0;

    iput-object v4, v2, Lio/sentry/android/core/F0;->c:Lio/sentry/android/core/F0;

    iput-object v2, v3, Lio/sentry/android/core/T;->a:Ljava/lang/Object;

    goto :goto_1e

    :cond_2b
    const/4 v2, 0x0

    iput-object v2, v0, LRW1;->e:Ljava/lang/Object;

    const/4 v2, 0x0

    iput v2, v0, LRW1;->a:I

    iput v2, v0, LRW1;->b:I

    return-void

    :pswitch_17
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/t0;

    iget-object v2, v0, Lio/sentry/android/core/t0;->e:Ljava/lang/Object;

    monitor-enter v2

    :try_start_5
    iget-object v3, v0, Lio/sentry/android/core/t0;->g:Ljava/util/function/Consumer;

    const/4 v4, 0x0

    if-eqz v3, :cond_2c

    iget-object v3, v0, Lio/sentry/android/core/t0;->a:Lio/sentry/ILogger;

    sget-object v5, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v6, "Timed out waiting for Perfetto profiling result."

    new-array v4, v4, [Ljava/lang/Object;

    invoke-interface {v3, v5, v6, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v3, v0, Lio/sentry/android/core/t0;->g:Ljava/util/function/Consumer;

    const/4 v4, 0x0

    invoke-interface {v3, v4}, Ljava/util/function/Consumer;->accept(Ljava/lang/Object;)V

    new-instance v3, LXw1;

    const/4 v4, 0x1

    invoke-direct {v3, v0, v4}, LXw1;-><init>(Ljava/lang/Object;I)V

    iput-object v3, v0, Lio/sentry/android/core/t0;->g:Ljava/util/function/Consumer;

    const/4 v4, 0x1

    goto :goto_1f

    :catchall_5
    move-exception v0

    goto :goto_20

    :cond_2c
    :goto_1f
    monitor-exit v2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    if-eqz v4, :cond_2d

    iget-object v0, v0, Lio/sentry/android/core/t0;->i:Lio/sentry/android/core/internal/profiling/a;

    if-eqz v0, :cond_2d

    sget-object v2, Lio/sentry/profiling/c;->NOT_RECORDED:Lio/sentry/profiling/c;

    invoke-virtual {v0, v2}, Lio/sentry/android/core/internal/profiling/a;->a(Lio/sentry/profiling/c;)V

    :cond_2d
    return-void

    :goto_20
    :try_start_6
    monitor-exit v2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_5

    throw v0

    :pswitch_18
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/q0;

    iget-object v2, v0, Lio/sentry/android/core/q0;->r:Lio/sentry/util/a;

    invoke-virtual {v2}, Lio/sentry/util/a;->c()V

    const/4 v3, 0x1

    :try_start_7
    invoke-virtual {v0, v3}, Lio/sentry/android/core/q0;->k(Z)V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    invoke-virtual {v2}, Lio/sentry/util/a;->close()V

    return-void

    :catchall_6
    move-exception v0

    move-object v3, v0

    :try_start_8
    invoke-virtual {v2}, Lio/sentry/util/a;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_7

    goto :goto_21

    :catchall_7
    move-exception v0

    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_21
    throw v3

    :pswitch_19
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/h0;

    iget-object v2, v0, Lio/sentry/android/core/h0;->e:Lio/sentry/M1;

    iget-boolean v0, v0, Lio/sentry/android/core/h0;->f:Z

    if-eqz v0, :cond_2e

    invoke-virtual {v2}, Lio/sentry/M1;->n()V

    :cond_2e
    invoke-virtual {v2}, Lio/sentry/M1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/A1;->A()V

    invoke-virtual {v2}, Lio/sentry/M1;->j()Lio/sentry/U2;

    move-result-object v0

    invoke-virtual {v0}, Lio/sentry/U2;->getContinuousProfiler()Lio/sentry/V;

    move-result-object v0

    const/4 v2, 0x0

    invoke-interface {v0, v2}, Lio/sentry/V;->b(Z)V

    return-void

    :pswitch_1a
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/U2;

    invoke-static {v0}, Lio/sentry/android/core/S;->g(Lio/sentry/U2;)V

    return-void

    :pswitch_1b
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/H;

    if-eqz v0, :cond_2f

    sget-object v2, Landroidx/lifecycle/ProcessLifecycleOwner;->i:Landroidx/lifecycle/ProcessLifecycleOwner;

    iget-object v2, v2, Landroidx/lifecycle/ProcessLifecycleOwner;->f:LZN0;

    invoke-virtual {v2, v0}, LZN0;->b(LWN0;)V

    :cond_2f
    return-void

    :pswitch_1c
    iget-object v0, v1, Lio/sentry/android/core/t;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/w;

    const/4 v2, 0x1

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v2}, Lio/sentry/android/core/w;->a(Ljava/util/List;Z)Lio/sentry/android/core/v;

    return-void

    nop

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
