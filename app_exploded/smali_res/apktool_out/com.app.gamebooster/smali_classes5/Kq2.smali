.class public final LKq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LNq2;

.field public final synthetic g:LJU1;


# direct methods
.method public constructor <init>(LNq2;LJU1;LyF;)V
    .locals 0

    iput-object p1, p0, LKq2;->f:LNq2;

    iput-object p2, p0, LKq2;->g:LJU1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LKq2;

    iget-object v0, p0, LKq2;->f:LNq2;

    iget-object v1, p0, LKq2;->g:LJU1;

    invoke-direct {p1, v0, v1, p2}, LKq2;-><init>(LNq2;LJU1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LKq2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LKq2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LKq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    move-object/from16 v1, p0

    sget-object v0, LTG;->a:LTG;

    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object v0, v1, LKq2;->f:LNq2;

    iget-object v2, v1, LKq2;->g:LJU1;

    iget v3, v2, LJU1;->h:I

    if-nez v3, :cond_0

    iget v4, v0, LNq2;->r:I

    goto :goto_0

    :cond_0
    move v4, v3

    :goto_0
    if-nez v3, :cond_1

    iget v3, v0, LNq2;->s:I

    goto :goto_1

    :cond_1
    iget v3, v2, LJU1;->i:I

    :goto_1
    iget v5, v2, LJU1;->c:I

    if-eqz v5, :cond_6

    iget v5, v2, LJU1;->d:I

    if-eqz v5, :cond_6

    iget-object v5, v0, LNq2;->c:Llq2;

    iget-object v5, v5, Llq2;->b:Lg02;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v7, 0x0

    invoke-virtual {v5, v7, v6}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    iget-object v5, v0, LNq2;->e:Lte0;

    invoke-interface {v5}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->longValue()J

    move-result-wide v5

    iput-wide v5, v0, LNq2;->q:J

    const-string v5, "Ping "

    const-string v6, "ms\nJitter "

    const-string v7, "ms"

    invoke-static {v4, v5, v3, v6, v7}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget v6, v2, LJU1;->f:I

    const/4 v7, -0x1

    if-ne v6, v7, :cond_2

    goto :goto_3

    :cond_2
    iget v7, v2, LJU1;->e:I

    if-nez v7, :cond_3

    const-string v7, "TCP"

    goto :goto_2

    :cond_3
    const-string v7, "UDP"

    :goto_2
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " FS "

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v6, "\n"

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    :goto_3
    iput-object v5, v0, LNq2;->p:Ljava/lang/String;

    invoke-virtual {v0}, LNq2;->f()V

    iget-object v5, v0, LNq2;->a:Lnq2;

    check-cast v5, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v6, v2, LJU1;->g:I

    iget v7, v2, LJU1;->f:I

    iget v8, v2, LJU1;->c:I

    iget v9, v2, LJU1;->d:I

    iget v10, v2, LJU1;->e:I

    iget v11, v2, LJU1;->j:I

    iget-object v12, v2, LJU1;->a:Ljava/lang/String;

    iget-object v13, v2, LJU1;->b:Ljava/lang/String;

    iget-wide v14, v2, LJU1;->k:J

    iget-object v1, v2, LJU1;->l:Ljava/lang/Double;

    move-object/from16 p1, v1

    iget v1, v2, LJU1;->m:I

    sget-object v16, LYn1;->c:Ljava/util/concurrent/atomic/AtomicLong;

    move-object/from16 v17, v0

    move/from16 v18, v1

    invoke-virtual/range {v16 .. v16}, Ljava/util/concurrent/atomic/AtomicLong;->incrementAndGet()J

    move-result-wide v0

    move-object/from16 v16, v2

    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1

    move-object/from16 v19, v5

    :try_start_1
    const-string v5, "id"

    invoke-virtual {v2, v5, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v5, "time"

    invoke-virtual {v2, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "fs_id"

    invoke-virtual {v2, v5, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "ip"

    invoke-virtual {v2, v5, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "port"

    invoke-virtual {v2, v5, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "type"

    invoke-virtual {v2, v5, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "ping"

    invoke-virtual {v2, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "jitter"

    invoke-virtual {v2, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "est_ping"

    invoke-virtual {v2, v5, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v5, "country"

    invoke-virtual {v2, v5, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v5, "city"

    invoke-virtual {v2, v5, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v5, "last_fs_activity"

    invoke-virtual {v2, v5, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v5, "estimated_packet_loss"

    move-object/from16 v20, v13

    invoke-static/range {p1 .. p1}, Lorg/json/JSONObject;->wrap(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    invoke-virtual {v2, v5, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v5, "estimated_packet_loss_confidence"

    move/from16 v13, v18

    invoke-virtual {v2, v5, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v5, "toString(...)"

    invoke-static {v2, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5}, Lorg/json/JSONObject;-><init>()V

    move-object/from16 v18, v2

    const-string v2, "id"

    invoke-virtual {v5, v2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v0, "session_time"

    invoke-virtual {v5, v0, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "fs_id"

    invoke-virtual {v5, v0, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "address"

    invoke-virtual {v5, v0, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "port"

    invoke-virtual {v5, v0, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "protocol"

    invoke-virtual {v5, v0, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "last_rtt"

    invoke-virtual {v5, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "jitter"

    invoke-virtual {v5, v0, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "estimated_ping"

    invoke-virtual {v5, v0, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "last_fs_activity"

    invoke-virtual {v5, v0, v14, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v0, "estimated_packet_loss"

    invoke-static/range {p1 .. p1}, Lorg/json/JSONObject;->wrap(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v5, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "estimated_packet_loss_confidence"

    invoke-virtual {v5, v0, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "country"

    invoke-virtual {v5, v0, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "city"

    move-object/from16 v1, v20

    invoke-virtual {v5, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v5}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "toString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "json"

    move-object/from16 v5, v18

    invoke-interface {v1, v2, v5}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v2, LZI;->b:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-string v5, "softrouterSimpleStatistic"

    invoke-static {v2, v5, v1}, Lcom/app/gamebooster/BridgeModule;->sendEvent(Lcom/facebook/react/bridge/ReactContext;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    invoke-static {v0}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_4

    goto :goto_5

    :cond_4
    sget-object v1, LYn1;->a:Ljava/lang/Object;

    monitor-enter v1

    :try_start_2
    sget-object v2, LYn1;->b:Ljava/util/ArrayDeque;

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->size()I

    move-result v5

    const/16 v6, 0x1f4

    if-lt v5, v6, :cond_5

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    goto :goto_4

    :catchall_0
    move-exception v0

    goto :goto_6

    :cond_5
    :goto_4
    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit v1

    :catch_0
    :goto_5
    move-object/from16 v5, v19

    goto :goto_7

    :goto_6
    monitor-exit v1

    throw v0

    :catch_1
    move-object/from16 v19, v5

    goto :goto_5

    :goto_7
    iget-object v0, v5, Lcom/app/gamebooster/SoftrouterService;->e:Ljq2;

    new-instance v1, Lhq2;

    move-object/from16 v2, v16

    invoke-direct {v1, v2, v4, v3}, Lhq2;-><init>(LJU1;II)V

    iget-object v0, v0, Ljq2;->a:LpT1;

    invoke-virtual {v0, v1}, LpT1;->b(Ljava/lang/Object;)Z

    move-object/from16 v0, v17

    iput v4, v0, LNq2;->r:I

    iput v3, v0, LNq2;->s:I

    const-string v0, "Softrouter service"

    iget v1, v2, LJU1;->h:I

    iget v3, v2, LJU1;->j:I

    iget v4, v2, LJU1;->i:I

    iget-object v5, v2, LJU1;->l:Ljava/lang/Double;

    iget v2, v2, LJU1;->m:I

    const-string v6, "receiveSimpleStatistics raw={ping="

    const-string v7, ", est_ping="

    const-string v8, ", jitter="

    invoke-static {v1, v6, v3, v7, v8}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", estimated_packet_loss="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", estimated_packet_loss_confidence="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string/jumbo v2, "}"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :cond_6
    sget-object v0, LTi2;->a:LTi2;

    return-object v0
.end method
