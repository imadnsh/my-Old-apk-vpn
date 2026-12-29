.class public final Lp80;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lp80;->a:I

    iput-object p2, p0, Lp80;->c:Ljava/lang/Object;

    iput-object p3, p0, Lp80;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Lcom/google/android/material/behavior/SwipeDismissBehavior;Landroid/view/View;Z)V
    .locals 0

    const/16 p3, 0xd

    iput p3, p0, Lp80;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp80;->c:Ljava/lang/Object;

    .line 5
    iput-object p2, p0, Lp80;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;ZLjava/lang/Object;I)V
    .locals 0

    .line 2
    iput p4, p0, Lp80;->a:I

    iput-object p1, p0, Lp80;->b:Ljava/lang/Object;

    iput-object p3, p0, Lp80;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(LzQ1;)V
    .locals 1

    const/16 v0, 0xa

    iput v0, p0, Lp80;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp80;->c:Ljava/lang/Object;

    return-void
.end method

.method private final a()V
    .locals 4

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Runnable;

    invoke-static {v0, v1}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->d(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;Ljava/lang/Runnable;)V

    :goto_0
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;

    invoke-static {v0}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->b(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;)Ljava/util/List;

    move-result-object v0

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;

    invoke-static {v1}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->a(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;)Z

    move-result v2

    if-eqz v2, :cond_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    invoke-static {v1}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->b(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;

    if-eqz v1, :cond_1

    :try_start_1
    invoke-static {v2}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->c(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;)V

    monitor-exit v0

    return-void

    :cond_1
    invoke-static {v2}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->b(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;)Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Runnable;

    iget-object v3, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v3, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;

    invoke-static {v3}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->b(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;)Ljava/util/List;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;

    invoke-static {v0, v1}, Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;->d(Lcom/adjust/sdk/scheduler/SingleThreadCachedScheduler;Ljava/lang/Runnable;)V

    goto :goto_0

    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1
.end method

.method private final b()V
    .locals 5

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LF42;

    iget-object v0, v0, LF42;->a:LZu2;

    iget-object v0, v0, LZu2;->f:Lrs1;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, v0, Lrs1;->k:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    invoke-virtual {v0, v1}, Lrs1;->c(Ljava/lang/String;)LAv2;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, v0, LAv2;->d:Lpv2;

    monitor-exit v2

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lpv2;->b()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, LF42;

    iget-object v1, v1, LF42;->c:Ljava/lang/Object;

    monitor-enter v1

    :try_start_1
    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, LF42;

    iget-object v2, v2, LF42;->f:Ljava/util/HashMap;

    invoke-static {v0}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v3

    invoke-virtual {v2, v3, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, LF42;

    iget-object v3, v2, LF42;->h:Lr11;

    iget-object v4, v2, LF42;->b:Lv62;

    check-cast v4, Lev2;

    iget-object v4, v4, Lev2;->b:LKG;

    invoke-static {v3, v0, v4, v2}, LJu2;->a(Lr11;Lpv2;LKG;LYd1;)LaB0;

    move-result-object v2

    iget-object v3, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v3, LF42;

    iget-object v3, v3, LF42;->g:Ljava/util/HashMap;

    invoke-static {v0}, LXo2;->a(Lpv2;)LTu2;

    move-result-object v0

    invoke-virtual {v3, v0, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v1

    return-void

    :catchall_1
    move-exception v0

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    throw v0

    :cond_1
    return-void

    :goto_1
    :try_start_2
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method

.method private final c()V
    .locals 21

    move-object/from16 v1, p0

    :try_start_0
    iget-object v0, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LRw2;

    iget-wide v2, v0, LRw2;->c:J

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-nez v0, :cond_0

    iget-object v0, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LRw2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, LRw2;->c:J

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_b

    :cond_0
    :goto_0
    iget-object v0, v1, Lp80;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v2, v0

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v2, :cond_1e

    aget-object v5, v0, v4

    iget-object v6, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v6, LRw2;

    iget-object v6, v6, LRw2;->e:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    iget-object v6, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v6, LRw2;

    iget-object v6, v6, LRw2;->e:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_2

    :cond_1
    iget-object v6, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v6, LRw2;

    iget-object v6, v6, LRw2;->e:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-instance v8, Lyw2;

    invoke-direct {v8}, Lyw2;-><init>()V

    invoke-virtual {v6, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    iget-object v6, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v6, LRw2;

    iget-object v6, v6, LRw2;->e:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lyw2;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    const/4 v8, 0x1

    if-ne v7, v8, :cond_3

    move v7, v8

    goto :goto_2

    :cond_3
    const/4 v7, 0x0

    :goto_2
    iget v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    const v10, 0x7fffffff

    if-ne v9, v10, :cond_4

    iget v9, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    :cond_4
    iget v11, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    if-ne v11, v10, :cond_5

    iget v11, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    :cond_5
    iget v10, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    if-eqz v11, :cond_7

    const/4 v12, 0x3

    if-ne v11, v12, :cond_6

    goto :goto_3

    :cond_6
    const/4 v11, 0x0

    goto :goto_4

    :cond_7
    :goto_3
    move v11, v8

    :goto_4
    iget-object v12, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tServingCellInfo:Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    iget v5, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    const/4 v14, 0x2

    if-eq v13, v5, :cond_8

    if-ne v9, v14, :cond_8

    const/4 v9, 0x0

    :cond_8
    if-eqz v7, :cond_9

    move v7, v4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v6, Lyw2;->i:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_5

    :cond_9
    move v7, v4

    :goto_5
    const-string v3, "Nr"

    const-string v4, "Lte"

    const-string v13, "Wcdma"

    const-string v15, "Gsm"

    if-eqz v12, :cond_13

    :try_start_1
    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v15}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_a

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getGsmRssi()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    move/from16 v16, v8

    const/16 v8, -0x65

    if-ge v5, v8, :cond_b

    iget-object v5, v6, Lyw2;->e:Ljava/util/ArrayList;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :cond_a
    move/from16 v16, v8

    :cond_b
    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v13}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_c

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_c

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getWcdmaRscp()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    const/16 v8, -0x6e

    if-ge v5, v8, :cond_c

    iget-object v5, v6, Lyw2;->f:Ljava/util/ArrayList;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    invoke-static/range {v17 .. v18}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_6

    :cond_c
    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v4}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v5

    const/16 v8, -0x11

    const/16 v14, -0x72

    if-eqz v5, :cond_f

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_d

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrp()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-lt v5, v14, :cond_e

    :cond_d
    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrq()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_f

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getLteRsrq()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ge v5, v8, :cond_f

    :cond_e
    iget-object v5, v6, Lyw2;->g:Ljava/util/ArrayList;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v18

    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_f
    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getType()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v3}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_12

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrp()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_10

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrp()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-lt v5, v14, :cond_11

    :cond_10
    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrq()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_12

    invoke-virtual {v12}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getNrSsRsrq()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    if-ge v5, v8, :cond_12

    :cond_11
    iget-object v5, v6, Lyw2;->h:Ljava/util/ArrayList;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v18

    invoke-static/range {v18 .. v19}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_12
    :goto_6
    iget-object v5, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v5, LRw2;

    invoke-static {v5, v6}, LRw2;->b(LRw2;Lyw2;)V

    goto :goto_7

    :cond_13
    move/from16 v16, v8

    :goto_7
    if-nez v9, :cond_14

    move v5, v7

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iput-wide v7, v6, Lyw2;->j:J

    :goto_8
    const/4 v7, 0x2

    goto :goto_9

    :cond_14
    move v5, v7

    goto :goto_8

    :goto_9
    if-ne v9, v7, :cond_1d

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    move-wide/from16 v17, v7

    iget-wide v7, v6, Lyw2;->j:J

    sub-long v7, v17, v7

    const-wide/16 v17, 0xbb8

    cmp-long v7, v7, v17

    if-gtz v7, :cond_1d

    invoke-static {v10}, LSw2;->t(I)Z

    move-result v7

    if-eqz v7, :cond_16

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    const-wide/16 v19, 0x1770

    iget-wide v8, v6, Lyw2;->i:J

    sub-long v17, v17, v8

    cmp-long v7, v17, v19

    if-lez v7, :cond_15

    iget-object v7, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v7, LRw2;

    invoke-static {v7, v15, v6}, LRw2;->f(LRw2;Ljava/lang/String;Lyw2;)Z

    move-result v7

    if-eqz v7, :cond_17

    :cond_15
    iget v7, v6, Lyw2;->a:I

    add-int/lit8 v7, v7, 0x1

    iput v7, v6, Lyw2;->a:I

    goto :goto_a

    :cond_16
    const-wide/16 v19, 0x1770

    :cond_17
    :goto_a
    invoke-static {v10}, LSw2;->A(I)Z

    move-result v7

    if-eqz v7, :cond_19

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-wide v14, v6, Lyw2;->i:J

    sub-long/2addr v7, v14

    cmp-long v7, v7, v19

    if-lez v7, :cond_18

    iget-object v7, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v7, LRw2;

    invoke-static {v7, v13, v6}, LRw2;->f(LRw2;Ljava/lang/String;Lyw2;)Z

    move-result v7

    if-eqz v7, :cond_19

    if-eqz v11, :cond_19

    :cond_18
    iget v7, v6, Lyw2;->b:I

    add-int/lit8 v7, v7, 0x1

    iput v7, v6, Lyw2;->b:I

    :cond_19
    invoke-static {v10}, LSw2;->H(I)Z

    move-result v7

    if-eqz v7, :cond_1b

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-wide v12, v6, Lyw2;->i:J

    sub-long/2addr v7, v12

    cmp-long v7, v7, v19

    if-lez v7, :cond_1a

    iget-object v7, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v7, LRw2;

    invoke-static {v7, v4, v6}, LRw2;->f(LRw2;Ljava/lang/String;Lyw2;)Z

    move-result v4

    if-eqz v4, :cond_1b

    if-eqz v11, :cond_1b

    :cond_1a
    iget v4, v6, Lyw2;->c:I

    add-int/lit8 v4, v4, 0x1

    iput v4, v6, Lyw2;->c:I

    :cond_1b
    invoke-static {v10}, LSw2;->M(I)Z

    move-result v4

    if-eqz v4, :cond_1d

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-wide v9, v6, Lyw2;->i:J

    sub-long/2addr v7, v9

    cmp-long v4, v7, v19

    if-lez v4, :cond_1c

    iget-object v4, v1, Lp80;->c:Ljava/lang/Object;

    check-cast v4, LRw2;

    invoke-static {v4, v3, v6}, LRw2;->f(LRw2;Ljava/lang/String;Lyw2;)Z

    move-result v3

    if-eqz v3, :cond_1d

    if-eqz v11, :cond_1d

    :cond_1c
    iget v3, v6, Lyw2;->d:I

    add-int/lit8 v3, v3, 0x1

    iput v3, v6, Lyw2;->d:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :cond_1d
    add-int/lit8 v4, v5, 0x1

    goto/16 :goto_1

    :cond_1e
    return-void

    :goto_b
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method private final d()V
    .locals 7

    :try_start_0
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LRw2;

    iget-wide v0, v0, LRw2;->c:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LRw2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, LRw2;->c:J

    goto :goto_0

    :catch_0
    move-exception v0

    goto/16 :goto_4

    :cond_0
    :goto_0
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v1, v0

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_9

    aget-object v3, v0, v2

    iget-object v4, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v4, LRw2;

    iget-object v4, v4, LRw2;->e:Ljava/util/HashMap;

    iget v5, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v4, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v4, LRw2;

    iget-object v4, v4, LRw2;->e:Ljava/util/HashMap;

    iget v5, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_2

    :cond_1
    iget-object v4, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v4, LRw2;

    iget-object v4, v4, LRw2;->e:Ljava/util/HashMap;

    iget v5, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    new-instance v6, Lgx2;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v4, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    iget-object v4, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v4, LRw2;

    iget-object v4, v4, LRw2;->e:Ljava/util/HashMap;

    iget v5, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lgx2;

    iget v3, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lServiceState:I

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const v5, 0x7fffffff

    if-ne v3, v5, :cond_3

    goto :goto_3

    :cond_3
    iget v5, v4, Lgx2;->f:I

    const/4 v6, 0x1

    if-eq v5, v3, :cond_4

    if-ne v3, v6, :cond_4

    iget v5, v4, Lgx2;->a:I

    add-int/2addr v5, v6

    iput v5, v4, Lgx2;->a:I

    :cond_4
    if-eqz v3, :cond_8

    if-eq v3, v6, :cond_7

    const/4 v5, 0x2

    if-eq v3, v5, :cond_6

    const/4 v5, 0x3

    if-eq v3, v5, :cond_5

    goto :goto_2

    :cond_5
    iget v5, v4, Lgx2;->e:I

    add-int/2addr v5, v6

    iput v5, v4, Lgx2;->e:I

    goto :goto_2

    :cond_6
    iget v5, v4, Lgx2;->d:I

    add-int/2addr v5, v6

    iput v5, v4, Lgx2;->d:I

    goto :goto_2

    :cond_7
    iget v5, v4, Lgx2;->b:I

    add-int/2addr v5, v6

    iput v5, v4, Lgx2;->b:I

    goto :goto_2

    :cond_8
    iget v5, v4, Lgx2;->c:I

    add-int/2addr v5, v6

    iput v5, v4, Lgx2;->c:I

    :goto_2
    iput v3, v4, Lgx2;->f:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :goto_3
    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_1

    :cond_9
    return-void

    :goto_4
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method

.method private final e()V
    .locals 14

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LQx2;

    iget-wide v0, v0, LQx2;->e:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LQx2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    iput-wide v1, v0, LQx2;->e:J

    :cond_0
    :try_start_0
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    if-ge v3, v1, :cond_29

    aget-object v4, v0, v3

    iget-object v5, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    iget-object v5, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_2

    goto :goto_1

    :catch_0
    move-exception v0

    goto/16 :goto_3

    :cond_1
    :goto_1
    iget-object v5, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    new-instance v7, LIx2;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v5, v6, v7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    iget-object v5, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v5, LQx2;

    iget-object v5, v5, LQx2;->f:Ljava/util/HashMap;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LIx2;

    iget v6, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tNetworkType:I

    iget v7, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tCallState:I

    const v8, 0x7fffffff

    if-ne v7, v8, :cond_3

    iget v7, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lCallState:I

    :cond_3
    iget v9, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->tDataState:I

    if-ne v9, v8, :cond_4

    iget v9, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->lDataConnection:I

    :cond_4
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v10

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    iget v4, v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    const/4 v11, 0x2

    if-eq v10, v4, :cond_5

    if-ne v7, v11, :cond_5

    move v7, v2

    :cond_5
    if-eq v9, v8, :cond_28

    if-eq v6, v8, :cond_28

    if-ne v7, v8, :cond_6

    goto/16 :goto_2

    :cond_6
    const/16 v4, 0x10

    const/4 v8, 0x1

    if-eq v6, v4, :cond_7

    if-eq v6, v8, :cond_7

    if-ne v6, v11, :cond_8

    :cond_7
    if-nez v7, :cond_8

    if-eq v9, v11, :cond_8

    iget v10, v5, LIx2;->a:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->a:I

    :cond_8
    if-eq v6, v4, :cond_9

    if-eq v6, v8, :cond_9

    if-ne v6, v11, :cond_a

    :cond_9
    if-eqz v7, :cond_a

    if-eq v9, v11, :cond_a

    iget v10, v5, LIx2;->b:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->b:I

    :cond_a
    if-eq v6, v4, :cond_b

    if-eq v6, v8, :cond_b

    if-ne v6, v11, :cond_c

    :cond_b
    if-nez v7, :cond_c

    if-ne v9, v11, :cond_c

    iget v10, v5, LIx2;->c:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->c:I

    :cond_c
    if-eq v6, v4, :cond_d

    if-eq v6, v8, :cond_d

    if-ne v6, v11, :cond_e

    :cond_d
    if-eqz v7, :cond_e

    if-ne v9, v11, :cond_e

    iget v4, v5, LIx2;->d:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->d:I

    :cond_e
    const/4 v4, 0x3

    if-ne v6, v4, :cond_f

    if-nez v7, :cond_f

    if-eq v9, v11, :cond_f

    iget v10, v5, LIx2;->e:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->e:I

    :cond_f
    if-ne v6, v4, :cond_10

    if-eqz v7, :cond_10

    if-eq v9, v11, :cond_10

    iget v10, v5, LIx2;->f:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->f:I

    :cond_10
    if-ne v6, v4, :cond_11

    if-nez v7, :cond_11

    if-ne v9, v11, :cond_11

    iget v10, v5, LIx2;->g:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->g:I

    :cond_11
    if-ne v6, v4, :cond_12

    if-eqz v7, :cond_12

    if-ne v9, v11, :cond_12

    iget v4, v5, LIx2;->h:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->h:I

    :cond_12
    invoke-static {v6}, LSw2;->M(I)Z

    move-result v4

    if-eqz v4, :cond_13

    if-nez v7, :cond_13

    if-eq v9, v11, :cond_13

    iget v4, v5, LIx2;->i:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->i:I

    :cond_13
    invoke-static {v6}, LSw2;->M(I)Z

    move-result v4

    if-eqz v4, :cond_14

    if-eqz v7, :cond_14

    if-eq v9, v11, :cond_14

    iget v4, v5, LIx2;->j:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->j:I

    :cond_14
    invoke-static {v6}, LSw2;->M(I)Z

    move-result v4

    if-eqz v4, :cond_15

    if-nez v7, :cond_15

    if-ne v9, v11, :cond_15

    iget v4, v5, LIx2;->k:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->k:I

    :cond_15
    invoke-static {v6}, LSw2;->M(I)Z

    move-result v4

    if-eqz v4, :cond_16

    if-eqz v7, :cond_16

    if-ne v9, v11, :cond_16

    iget v4, v5, LIx2;->l:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->l:I

    :cond_16
    const/16 v4, 0xa

    const/16 v10, 0x9

    const/16 v12, 0x8

    if-eq v6, v12, :cond_17

    if-eq v6, v10, :cond_17

    if-ne v6, v4, :cond_18

    :cond_17
    if-nez v7, :cond_18

    if-eq v9, v11, :cond_18

    iget v13, v5, LIx2;->m:I

    add-int/2addr v13, v8

    iput v13, v5, LIx2;->m:I

    :cond_18
    if-eq v6, v12, :cond_19

    if-eq v6, v10, :cond_19

    if-ne v6, v4, :cond_1a

    :cond_19
    if-eqz v7, :cond_1a

    if-eq v9, v11, :cond_1a

    iget v13, v5, LIx2;->n:I

    add-int/2addr v13, v8

    iput v13, v5, LIx2;->n:I

    :cond_1a
    if-eq v6, v12, :cond_1b

    if-eq v6, v10, :cond_1b

    if-ne v6, v4, :cond_1c

    :cond_1b
    if-nez v7, :cond_1c

    if-ne v9, v11, :cond_1c

    iget v13, v5, LIx2;->o:I

    add-int/2addr v13, v8

    iput v13, v5, LIx2;->o:I

    :cond_1c
    if-eq v6, v12, :cond_1d

    if-eq v6, v10, :cond_1d

    if-ne v6, v4, :cond_1e

    :cond_1d
    if-eqz v7, :cond_1e

    if-ne v9, v11, :cond_1e

    iget v4, v5, LIx2;->p:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->p:I

    :cond_1e
    const/16 v4, 0xf

    if-ne v6, v4, :cond_1f

    if-nez v7, :cond_1f

    if-eq v9, v11, :cond_1f

    iget v10, v5, LIx2;->q:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->q:I

    :cond_1f
    if-ne v6, v4, :cond_20

    if-eqz v7, :cond_20

    if-eq v9, v11, :cond_20

    iget v10, v5, LIx2;->r:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->r:I

    :cond_20
    if-ne v6, v4, :cond_21

    if-nez v7, :cond_21

    if-ne v9, v11, :cond_21

    iget v10, v5, LIx2;->s:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->s:I

    :cond_21
    if-ne v6, v4, :cond_22

    if-eqz v7, :cond_22

    if-ne v9, v11, :cond_22

    iget v4, v5, LIx2;->t:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->t:I

    :cond_22
    const/16 v4, 0xd

    if-ne v6, v4, :cond_23

    if-nez v7, :cond_23

    if-eq v9, v11, :cond_23

    iget v10, v5, LIx2;->u:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->u:I

    :cond_23
    if-ne v6, v4, :cond_24

    if-eqz v7, :cond_24

    if-eq v9, v11, :cond_24

    iget v10, v5, LIx2;->v:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->v:I

    :cond_24
    if-ne v6, v4, :cond_25

    if-nez v7, :cond_25

    if-ne v9, v11, :cond_25

    iget v10, v5, LIx2;->w:I

    add-int/2addr v10, v8

    iput v10, v5, LIx2;->w:I

    :cond_25
    if-ne v6, v4, :cond_26

    if-eqz v7, :cond_26

    if-ne v9, v11, :cond_26

    iget v4, v5, LIx2;->x:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->x:I

    :cond_26
    iget-object v4, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v4, LQx2;

    iget-object v4, v4, LQx2;->c:Ljava/lang/Object;

    check-cast v4, Landroid/content/Context;

    invoke-static {v4}, LSw2;->I(Landroid/content/Context;)Z

    move-result v4

    if-eqz v4, :cond_27

    if-nez v7, :cond_27

    if-eq v9, v11, :cond_27

    iget v4, v5, LIx2;->y:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->y:I

    :cond_27
    iget-object v4, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v4, LQx2;

    iget-object v4, v4, LQx2;->c:Ljava/lang/Object;

    check-cast v4, Landroid/content/Context;

    invoke-static {v4}, LSw2;->I(Landroid/content/Context;)Z

    move-result v4

    if-eqz v4, :cond_28

    if-nez v7, :cond_28

    if-ne v9, v11, :cond_28

    iget v4, v5, LIx2;->z:I

    add-int/2addr v4, v8

    iput v4, v5, LIx2;->z:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_28
    :goto_2
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_0

    :cond_29
    return-void

    :goto_3
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-void
.end method


# virtual methods
.method public f()V
    .locals 10

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    :try_start_0
    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, LzQ1;

    iget-object v2, v2, LzQ1;->b:Ljava/util/ArrayDeque;

    monitor-enter v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v3, 0x1

    if-nez v0, :cond_1

    :try_start_1
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LzQ1;

    iget v4, v0, LzQ1;->c:I

    const/4 v5, 0x4

    if-ne v4, v5, :cond_0

    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v1, :cond_2

    :goto_1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_5

    :cond_0
    :try_start_2
    iget-wide v6, v0, LzQ1;->d:J

    const-wide/16 v8, 0x1

    add-long/2addr v6, v8

    iput-wide v6, v0, LzQ1;->d:J

    iput v5, v0, LzQ1;->c:I

    move v0, v3

    :cond_1
    iget-object v4, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v4, LzQ1;

    iget-object v4, v4, LzQ1;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v4}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Runnable;

    iput-object v4, p0, Lp80;->b:Ljava/lang/Object;

    if-nez v4, :cond_3

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LzQ1;

    iput v3, v0, LzQ1;->c:I

    monitor-exit v2

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    :goto_2
    return-void

    :cond_3
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    or-int/2addr v1, v2

    const/4 v2, 0x0

    :try_start_4
    iget-object v3, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Runnable;

    invoke-interface {v3}, Ljava/lang/Runnable;->run()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :goto_3
    :try_start_5
    iput-object v2, p0, Lp80;->b:Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception v0

    goto :goto_6

    :catchall_2
    move-exception v0

    goto :goto_4

    :catch_0
    move-exception v3

    :try_start_6
    sget-object v4, LzQ1;->f:LzM0;

    invoke-virtual {v4}, LzM0;->a()Ljava/util/logging/Logger;

    move-result-object v4

    sget-object v5, Ljava/util/logging/Level;->SEVERE:Ljava/util/logging/Level;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Exception while executing runnable "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v7, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v7, Ljava/lang/Runnable;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v5, v6, v3}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_3

    :goto_4
    :try_start_7
    iput-object v2, p0, Lp80;->b:Ljava/lang/Object;

    throw v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_5
    :try_start_8
    monitor-exit v2
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :try_start_9
    throw v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :goto_6
    if-eqz v1, :cond_4

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->interrupt()V

    :cond_4
    throw v0
.end method

.method public final run()V
    .locals 10

    iget v0, p0, Lp80;->a:I

    const/4 v1, 0x4

    const/4 v2, 0x0

    const/4 v3, 0x1

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    :goto_0
    :try_start_0
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getCellListSupportBGAndroid10(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/util/List;

    move-result-object v1

    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseIntArray;

    invoke-static {v1, v2}, LRw2;->d(Ljava/util/List;Landroid/util/SparseIntArray;)V

    const-wide/16 v1, 0x3e8

    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :cond_0
    return-void

    :pswitch_0
    invoke-direct {p0}, Lp80;->e()V

    return-void

    :pswitch_1
    invoke-direct {p0}, Lp80;->d()V

    return-void

    :pswitch_2
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "phone"

    invoke-virtual {v0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/telephony/TelephonyManager;

    invoke-static {v0, v1}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, Lcom/speedchecker/android/sdk/Public/INetworkTypeCallback;

    invoke-interface {v1, v0}, Lcom/speedchecker/android/sdk/Public/INetworkTypeCallback;->onComplete(Ljava/lang/String;)V

    return-void

    :pswitch_3
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lcom/speedchecker/android/sdk/Public/YouTubeTestListener;

    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    const-string v2, "BaseProbe:youTubeTestResult: result str -> "

    :try_start_1
    const-string v3, "PAGELOADWPTCEF|url=http://probeapilogger.speedcheckerapi.com/YoutubeVideoTestAndroid.html?v=kTJczUoc26U|script=H4sIAAAAAAAEAIWUy07DMBBF1yDxD2bT2KpUsa+ygDRSeUhAW4FYusmktTBO5NipKui/k4cb3OCku3jmzj1jZ2ycaBEplgpM0PfV5UVBJZKQa66Qj7yfPJIsU4s64H+kWuk1eNNSxxKEsdpnkCa4YDGk9zOCrv2yRosYEiYg9ggajVCbJWXVhbEeV94m4XtojMx31znjdA/yncVq2+NuK/4RrGRNsdZu0hzYZqsGUUbSw2qyFqwJuGhrGn2+asqZ2g8AbZWTaQlarBUryc6dDu6xJlXTUBee1E02oAItJQi1Yl9AUOVynCGv7vCkxehPa51KxwWTaS9spiWtvM+SYiPsYI71Q4zbgjJO1xzMoT1BATw/S6TOsg7f7d10c2h/jmkpV2n2Vl0FF7tN4oTyHEjfUDW39cxMGVFnpE6zzezsmIjT3WT5EoazYB4Gj+Hi+e4hDFaTJZiXATcOdUcSlJbCvCFl4EDKvRYpi/FNlf8FN5eA4nAEAAA=|getDomains=1|afterFrameLoadTimeout=15000"

    invoke-static {v0, v3}, LRx2;->c(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v2, "ERROR"

    invoke-virtual {v3, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v0, "Error during the test"

    invoke-interface {v1, v0}, Lcom/speedchecker/android/sdk/Public/YouTubeTestListener;->onError(Ljava/lang/String;)V

    goto :goto_3

    :catch_1
    move-exception v0

    goto :goto_2

    :cond_1
    new-instance v2, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;

    invoke-direct {v2, v3}, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;-><init>(Ljava/lang/String;)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getPStatePerSIMList(Landroid/content/Context;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v5, v0}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->generateNewState(Landroid/content/Context;)V

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->getSCellInfo()Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    invoke-virtual {v2, v3}, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->setCellInfoList(Ljava/util/List;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "BaseProbe:youTubeTestResult: "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-interface {v1, v2}, Lcom/speedchecker/android/sdk/Public/YouTubeTestListener;->onResult(Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :goto_2
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "FATAL ERROR: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/speedchecker/android/sdk/Public/YouTubeTestListener;->onError(Ljava/lang/String;)V

    :goto_3
    return-void

    :pswitch_4
    :try_start_2
    invoke-static {}, Landroid/os/Looper;->prepare()V

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v0

    new-instance v1, Lsw2;

    invoke-direct {v1, p0, v0, v2}, Lsw2;-><init>(Ljava/lang/Runnable;Landroid/telephony/TelephonyManager;I)V

    invoke-virtual {v0, v1, v3}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {}, Landroid/os/Looper;->loop()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_4

    :catch_2
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_4
    return-void

    :pswitch_5
    invoke-direct {p0}, Lp80;->c()V

    return-void

    :pswitch_6
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, Ljava/lang/String;

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LAv2;

    :try_start_3
    iget-object v0, v3, LAv2;->q:LnS1;

    invoke-virtual {v0}, La1;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LAP0;

    if-nez v0, :cond_3

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v0

    sget-object v4, LAv2;->s:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v6, v3, LAv2;->d:Lpv2;

    iget-object v6, v6, Lpv2;->c:Ljava/lang/String;

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " returned a null result. Treating it as a failure."

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v4, v5}, Ly80;->f(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :catchall_0
    move-exception v0

    goto :goto_9

    :catch_3
    move-exception v0

    goto :goto_6

    :catch_4
    move-exception v0

    goto :goto_6

    :catch_5
    move-exception v0

    goto :goto_7

    :cond_3
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    sget-object v5, LAv2;->s:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, v3, LAv2;->d:Lpv2;

    iget-object v7, v7, Lpv2;->c:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " returned a "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v7, "."

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v5, v6}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iput-object v0, v3, LAv2;->g:LAP0;
    :try_end_3
    .catch Ljava/util/concurrent/CancellationException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/InterruptedException; {:try_start_3 .. :try_end_3} :catch_4
    .catch Ljava/util/concurrent/ExecutionException; {:try_start_3 .. :try_end_3} :catch_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_4
    :goto_5
    invoke-virtual {v3}, LAv2;->c()V

    goto :goto_8

    :goto_6
    :try_start_4
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    sget-object v4, LAv2;->s:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " failed because it threw an exception/error"

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v4, v2, v0}, Ly80;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_5

    :goto_7
    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v4

    sget-object v5, LAv2;->s:Ljava/lang/String;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " was cancelled"

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iget v4, v4, Ly80;->b:I

    if-gt v4, v1, :cond_4

    invoke-static {v5, v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_5

    :goto_8
    return-void

    :goto_9
    invoke-virtual {v3}, LAv2;->c()V

    throw v0

    :pswitch_7
    const-string v0, "Starting work for "

    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, LAv2;

    iget-object v1, v1, LAv2;->q:LnS1;

    iget-object v1, v1, La1;->a:Ljava/lang/Object;

    instance-of v1, v1, LD0;

    if-eqz v1, :cond_5

    goto :goto_a

    :cond_5
    :try_start_5
    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Lcom/google/common/util/concurrent/ListenableFuture;

    invoke-interface {v1}, Ljava/util/concurrent/Future;->get()Ljava/lang/Object;

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    sget-object v2, LAv2;->s:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LAv2;

    iget-object v0, v0, LAv2;->d:Lpv2;

    iget-object v0, v0, Lpv2;->c:Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LAv2;

    iget-object v1, v0, LAv2;->q:LnS1;

    iget-object v0, v0, LAv2;->e:LBP0;

    invoke-virtual {v0}, LBP0;->startWork()Lcom/google/common/util/concurrent/ListenableFuture;

    move-result-object v0

    invoke-virtual {v1, v0}, LnS1;->j(Lcom/google/common/util/concurrent/ListenableFuture;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_a

    :catchall_1
    move-exception v0

    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, LAv2;

    iget-object v1, v1, LAv2;->q:LnS1;

    invoke-virtual {v1, v0}, LnS1;->i(Ljava/lang/Throwable;)Z

    :goto_a
    return-void

    :pswitch_8
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LnS1;

    :try_start_6
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/work/Worker;

    invoke-virtual {v0}, Landroidx/work/Worker;->getForegroundInfo()Lvc0;

    move-result-object v0

    invoke-virtual {v1, v0}, LnS1;->h(Ljava/lang/Object;)Z
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    goto :goto_b

    :catchall_2
    move-exception v0

    invoke-virtual {v1, v0}, LnS1;->i(Ljava/lang/Throwable;)Z

    :goto_b
    return-void

    :pswitch_9
    const-string v0, "Updating notification for "

    const-string v1, "Worker was marked important ("

    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, LQu2;

    iget-object v2, v2, LQu2;->a:LnS1;

    iget-object v2, v2, La1;->a:Ljava/lang/Object;

    instance-of v2, v2, LD0;

    if-eqz v2, :cond_6

    goto/16 :goto_d

    :cond_6
    :try_start_7
    iget-object v2, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v2, LnS1;

    invoke-virtual {v2}, La1;->get()Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Lvc0;

    if-eqz v7, :cond_7

    invoke-static {}, Ly80;->h()Ly80;

    move-result-object v1

    sget-object v2, LQu2;->g:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LQu2;

    iget-object v0, v0, LQu2;->c:Lpv2;

    iget-object v0, v0, Lpv2;->c:Ljava/lang/String;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Ly80;->e(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LQu2;

    iget-object v1, v0, LQu2;->a:LnS1;

    iget-object v4, v0, LQu2;->e:LSu2;

    iget-object v8, v0, LQu2;->b:Landroid/content/Context;

    iget-object v0, v0, LQu2;->d:LBP0;

    invoke-virtual {v0}, LBP0;->getId()Ljava/util/UUID;

    move-result-object v6

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LnS1;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iget-object v0, v4, LSu2;->a:Lv62;

    new-instance v3, LRu2;

    invoke-direct/range {v3 .. v8}, LRu2;-><init>(LSu2;LnS1;Ljava/util/UUID;Lvc0;Landroid/content/Context;)V

    invoke-interface {v0, v3}, Lv62;->a(Ljava/lang/Runnable;)V

    invoke-virtual {v1, v5}, LnS1;->j(Lcom/google/common/util/concurrent/ListenableFuture;)Z

    goto :goto_d

    :catchall_3
    move-exception v0

    goto :goto_c

    :cond_7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, LQu2;

    iget-object v1, v1, LQu2;->c:Lpv2;

    iget-object v1, v1, Lpv2;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ") but did not provide ForegroundInfo"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :goto_c
    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, LQu2;

    iget-object v1, v1, LQu2;->a:LnS1;

    invoke-virtual {v1, v0}, LnS1;->i(Ljava/lang/Throwable;)Z

    :goto_d
    return-void

    :pswitch_a
    const-string v0, "tmpfile"

    iget-object v2, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v2, Landroid/view/View;

    iget-object v3, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v3, LUo2;

    iget-object v4, v3, LUo2;->i:Lcom/facebook/react/bridge/Promise;

    iget v5, v3, LUo2;->c:I

    iget-object v6, v3, LUo2;->h:Ljava/lang/String;

    :try_start_8
    new-instance v7, LSo2;

    sget-object v8, LUo2;->n:[B

    invoke-direct {v7, v8}, LSo2;-><init>([B)V

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v8

    invoke-virtual {v2}, Landroid/view/View;->getHeight()I

    move-result v9

    mul-int/2addr v9, v8

    mul-int/2addr v9, v1

    const/16 v1, 0x20

    invoke-static {v9, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-virtual {v7, v1}, LSo2;->g(I)V

    invoke-virtual {v7}, LSo2;->e()[B

    move-result-object v1

    sput-object v1, LUo2;->n:[B

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    const/4 v7, -0x1

    if-eqz v1, :cond_8

    if-ne v7, v5, :cond_8

    invoke-static {v3, v2}, LUo2;->c(LUo2;Landroid/view/View;)V

    goto/16 :goto_11

    :catchall_4
    move-exception v0

    goto :goto_f

    :cond_8
    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    if-eq v7, v5, :cond_9

    new-instance v0, Ljava/io/FileOutputStream;

    iget-object v1, v3, LUo2;->g:Ljava/io/File;

    invoke-direct {v0, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V

    invoke-static {v0, v1}, Lio/sentry/config/a;->k(Ljava/io/FileOutputStream;Ljava/io/File;)Ljava/io/FileOutputStream;

    move-result-object v5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    :try_start_9
    invoke-virtual {v3, v2, v5}, LUo2;->g(Landroid/view/View;Ljava/io/OutputStream;)Landroid/graphics/Point;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    :try_start_a
    invoke-virtual {v5}, Ljava/io/OutputStream;->close()V

    invoke-static {v1}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v4, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_11

    :catchall_5
    move-exception v0

    invoke-virtual {v5}, Ljava/io/OutputStream;->close()V

    throw v0

    :cond_9
    const-string v0, "base64"

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_b

    const-string/jumbo v0, "zip-base64"

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_a

    goto :goto_e

    :cond_a
    const-string v0, "data-uri"

    invoke-virtual {v0, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-static {v3, v2}, LUo2;->b(LUo2;Landroid/view/View;)V

    goto :goto_11

    :cond_b
    :goto_e
    invoke-static {v3, v2}, LUo2;->a(LUo2;Landroid/view/View;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    goto :goto_11

    :goto_f
    sget-object v1, LUo2;->n:[B

    const-string v1, "Uo2"

    const-string v2, "Failed to capture view snapshot"

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_c

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    goto :goto_10

    :cond_c
    invoke-virtual {v0}, Ljava/lang/Throwable;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_10
    const-string v2, "E_UNABLE_TO_SNAPSHOT"

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v5, "Failed to capture view snapshot: "

    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v4, v2, v1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_d
    :goto_11
    return-void

    :pswitch_b
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LCh2;

    iget-object v0, v0, LCh2;->d:LuS1;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, LfC1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v0, LuS1;->c:LK71;

    invoke-virtual {v2}, LK71;->p()V

    iget v2, v1, LfC1;->a:I

    iget-object v4, v0, LuS1;->a:Landroid/util/SparseArray;

    invoke-virtual {v4, v2, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-object v0, v0, LuS1;->b:Landroid/util/SparseBooleanArray;

    invoke-virtual {v0, v2, v3}, Landroid/util/SparseBooleanArray;->put(IZ)V

    return-void

    :pswitch_c
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lpa2;

    iget-object v0, v0, Lpa2;->c:Lqa2;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Landroid/util/Pair;

    iget-object v2, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, Ljm;

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Lvs1;

    move-object v3, v1

    check-cast v3, LDm;

    iget-object v3, v3, LDm;->c:Lys1;

    const-string v4, "ThrottlingProducer"

    const/4 v5, 0x0

    invoke-interface {v3, v1, v4, v5}, Lys1;->a(Lvs1;Ljava/lang/String;Ljava/util/Map;)V

    iget-object v3, v0, Lqa2;->a:LEH1;

    new-instance v4, Lpa2;

    invoke-direct {v4, v0, v2}, Lpa2;-><init>(Lqa2;Ljm;)V

    invoke-virtual {v3, v4, v1}, LEH1;->b(Ljm;Lvs1;)V

    return-void

    :pswitch_d
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, LzX1;

    iget-object v0, v1, LzX1;->a:Ljava/lang/Object;

    check-cast v0, Lt62;

    :try_start_b
    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/concurrent/Callable;

    invoke-interface {v2}, Ljava/util/concurrent/Callable;->call()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v0, v2}, Lt62;->g(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_e

    goto :goto_12

    :cond_e
    new-instance v2, Ljava/lang/IllegalStateException;

    const-string v3, "Cannot set the result of a completed task."

    invoke-direct {v2, v3}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2
    :try_end_b
    .catch Ljava/util/concurrent/CancellationException; {:try_start_b .. :try_end_b} :catch_7
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_6

    :catch_6
    move-exception v0

    invoke-virtual {v1, v0}, LzX1;->b(Ljava/lang/Exception;)V

    goto :goto_12

    :catch_7
    invoke-virtual {v0}, Lt62;->f()Z

    move-result v0

    if-eqz v0, :cond_f

    :goto_12
    return-void

    :cond_f
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Cannot cancel a completed task."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_e
    invoke-direct {p0}, Lp80;->b()V

    return-void

    :pswitch_f
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/behavior/SwipeDismissBehavior;

    iget-object v0, v0, Lcom/google/android/material/behavior/SwipeDismissBehavior;->a:LDn2;

    if-eqz v0, :cond_10

    invoke-virtual {v0}, LDn2;->g()Z

    move-result v0

    if-eqz v0, :cond_10

    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, Landroid/view/View;

    invoke-virtual {v0, p0}, Landroid/view/View;->postOnAnimation(Ljava/lang/Runnable;)V

    :cond_10
    return-void

    :pswitch_10
    invoke-direct {p0}, Lp80;->a()V

    return-void

    :pswitch_11
    :try_start_c
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, LDQ1;

    iget-object v1, v0, LDQ1;->e:Ljava/lang/Object;

    monitor-enter v1

    :try_start_d
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, LDQ1;

    invoke-virtual {v0}, LDQ1;->a()V

    monitor-exit v1

    return-void

    :catchall_6
    move-exception v0

    monitor-exit v1
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_6

    throw v0

    :catchall_7
    move-exception v0

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, LDQ1;

    iget-object v1, v1, LDQ1;->e:Ljava/lang/Object;

    monitor-enter v1

    :try_start_e
    iget-object v2, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v2, LDQ1;

    invoke-virtual {v2}, LDQ1;->a()V

    monitor-exit v1
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_8

    throw v0

    :catchall_8
    move-exception v0

    :try_start_f
    monitor-exit v1
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    throw v0

    :pswitch_12
    :try_start_10
    invoke-virtual {p0}, Lp80;->f()V
    :try_end_10
    .catch Ljava/lang/Error; {:try_start_10 .. :try_end_10} :catch_8

    return-void

    :catch_8
    move-exception v0

    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, LzQ1;

    iget-object v1, v1, LzQ1;->b:Ljava/util/ArrayDeque;

    monitor-enter v1

    :try_start_11
    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, LzQ1;

    iput v3, v2, LzQ1;->c:I

    monitor-exit v1
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_9

    throw v0

    :catchall_9
    move-exception v0

    :try_start_12
    monitor-exit v1
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_9

    throw v0

    :pswitch_13
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lnu;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, LU20;

    invoke-virtual {v0, v1}, Lnu;->C(LKG;)V

    return-void

    :pswitch_14
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, LXb0;

    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    invoke-virtual {v0, v1}, LXb0;->accept(Ljava/lang/Object;)V

    return-void

    :pswitch_15
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/PurchaseVerificationHandler;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Lcom/adjust/sdk/ActivityPackage;

    invoke-static {v0, v1}, Lcom/adjust/sdk/PurchaseVerificationHandler;->d(Lcom/adjust/sdk/PurchaseVerificationHandler;Lcom/adjust/sdk/ActivityPackage;)V

    return-void

    :pswitch_16
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lcom/shopify/reactnative/skia/PlatformContext;

    iget-object v0, v0, Lcom/shopify/reactnative/skia/PlatformContext;->a:Lcom/facebook/react/bridge/ReactContext;

    new-instance v1, Ljava/lang/Exception;

    iget-object v2, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    invoke-direct {v1, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->handleException(Ljava/lang/Exception;)V

    return-void

    :pswitch_17
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/PackageHandler;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Lcom/adjust/sdk/ResponseData;

    iget-object v1, v1, Lcom/adjust/sdk/ResponseData;->continueIn:Ljava/lang/Long;

    invoke-static {v0, v1}, Lcom/adjust/sdk/PackageHandler;->g(Lcom/adjust/sdk/PackageHandler;Ljava/lang/Long;)V

    return-void

    :pswitch_18
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/PackageHandler;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Lcom/adjust/sdk/ActivityPackage;

    invoke-static {v0, v1}, Lcom/adjust/sdk/PackageHandler;->c(Lcom/adjust/sdk/PackageHandler;Lcom/adjust/sdk/ActivityPackage;)V

    return-void

    :pswitch_19
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LJi;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    iget-object v2, v0, LJi;->c:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-eqz v2, :cond_11

    iget-object v2, v0, LJi;->f:LKi;

    invoke-virtual {v2, v0, v1}, LKi;->dispatchOnCancelled(LJi;Ljava/lang/Object;)V

    goto :goto_13

    :cond_11
    iget-object v2, v0, LJi;->f:LKi;

    invoke-virtual {v2, v0, v1}, LKi;->dispatchOnLoadComplete(LJi;Ljava/lang/Object;)V

    :goto_13
    const/4 v1, 0x3

    iput v1, v0, LJi;->b:I

    return-void

    :cond_12
    :pswitch_1a
    :try_start_13
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_a

    goto :goto_14

    :catchall_a
    move-exception v0

    :try_start_14
    sget-object v1, Lp00;->a:Lp00;

    invoke-static {v1, v0}, LYI;->q(LHG;Ljava/lang/Throwable;)V

    :goto_14
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LjO0;

    invoke-virtual {v0}, LjO0;->k0()Ljava/lang/Runnable;

    move-result-object v0

    if-nez v0, :cond_13

    goto :goto_15

    :cond_13
    iput-object v0, p0, Lp80;->b:Ljava/lang/Object;

    add-int/2addr v2, v3

    const/16 v0, 0x10

    if-lt v2, v0, :cond_12

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LjO0;

    iget-object v1, v0, LjO0;->c:LKG;

    invoke-static {v1, v0}, Lpe0;->V(LKG;LHG;)Z

    move-result v0

    if-eqz v0, :cond_12

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, LjO0;

    iget-object v1, v0, LjO0;->c:LKG;

    invoke-static {v1, v0, p0}, Lpe0;->U(LKG;LHG;Ljava/lang/Runnable;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_b

    :goto_15
    return-void

    :catchall_b
    move-exception v0

    iget-object v1, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v1, LjO0;

    iget-object v2, v1, LjO0;->f:Ljava/lang/Object;

    monitor-enter v2

    :try_start_15
    sget-object v3, LjO0;->g:Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;

    invoke-virtual {v3, v1}, Ljava/util/concurrent/atomic/AtomicIntegerFieldUpdater;->decrementAndGet(Ljava/lang/Object;)I
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_c

    monitor-exit v2

    throw v0

    :catchall_c
    move-exception v0

    monitor-exit v2

    throw v0

    :pswitch_1b
    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lyh0;

    iget-boolean v0, v1, Lyh0;->d:Z

    if-eqz v0, :cond_14

    new-instance v0, Landroid/os/StrictMode$ThreadPolicy$Builder;

    invoke-direct {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;-><init>()V

    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->detectNetwork()Landroid/os/StrictMode$ThreadPolicy$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->penaltyDeath()Landroid/os/StrictMode$ThreadPolicy$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/StrictMode$ThreadPolicy$Builder;->build()Landroid/os/StrictMode$ThreadPolicy;

    move-result-object v0

    invoke-static {v0}, Landroid/os/StrictMode;->setThreadPolicy(Landroid/os/StrictMode$ThreadPolicy;)V

    :cond_14
    :try_start_16
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_d

    goto :goto_16

    :catchall_d
    move-exception v0

    iget-object v1, v1, Lyh0;->c:Lbz2;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "GlideExecutor"

    const/4 v2, 0x6

    invoke-static {v1, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_15

    const-string v2, "Request threw uncaught throwable"

    invoke-static {v1, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_15
    :goto_16
    return-void

    :pswitch_1c
    invoke-static {}, Lwj0;->a()Lwj0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lfl2;->a()V

    iget-object v0, v0, Lwj0;->d:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lq80;

    iget-object v0, v0, Lq80;->b:Lr80;

    iput-boolean v3, v0, Lr80;->b:Z

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lq80;

    iget-object v0, v0, Lq80;->a:Landroid/view/View;

    iget-object v1, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v1, Lq80;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnDrawListener(Landroid/view/ViewTreeObserver$OnDrawListener;)V

    iget-object v0, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v0, Lq80;

    iget-object v0, v0, Lq80;->b:Lr80;

    iget-object v0, v0, Lr80;->a:Ljava/util/Set;

    invoke-interface {v0}, Ljava/util/Set;->clear()V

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

.method public toString()Ljava/lang/String;
    .locals 4

    iget v0, p0, Lp80;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lp80;->b:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Runnable;

    const-string/jumbo v1, "}"

    if-eqz v0, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "SequentialExecutorWorker{running="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "SequentialExecutorWorker{state="

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lp80;->c:Ljava/lang/Object;

    check-cast v2, LzQ1;

    iget v2, v2, LzQ1;->c:I

    const/4 v3, 0x1

    if-eq v2, v3, :cond_4

    const/4 v3, 0x2

    if-eq v2, v3, :cond_3

    const/4 v3, 0x3

    if-eq v2, v3, :cond_2

    const/4 v3, 0x4

    if-eq v2, v3, :cond_1

    const-string v2, "null"

    goto :goto_0

    :cond_1
    const-string v2, "RUNNING"

    goto :goto_0

    :cond_2
    const-string v2, "QUEUED"

    goto :goto_0

    :cond_3
    const-string v2, "QUEUING"

    goto :goto_0

    :cond_4
    const-string v2, "IDLE"

    :goto_0
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_1
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0xa
        :pswitch_0
    .end packed-switch
.end method
