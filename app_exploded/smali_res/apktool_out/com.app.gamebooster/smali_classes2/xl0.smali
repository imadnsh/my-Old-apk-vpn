.class public final Lxl0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public g:Ljava/net/HttpURLConnection;

.field public h:Ljava/net/HttpURLConnection;

.field public i:Ljava/lang/String;

.field public j:I

.field public final synthetic k:Ltl0;

.field public final synthetic l:Ljava/lang/String;

.field public final synthetic m:I

.field public final synthetic n:Lorg/json/JSONObject;

.field public final synthetic o:Ljava/lang/String;

.field public final synthetic p:LAg1;

.field public final synthetic q:LYE1;


# direct methods
.method public constructor <init>(Ltl0;Ljava/lang/String;ILorg/json/JSONObject;Ljava/lang/String;LAg1;LYE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ltl0;",
            "Ljava/lang/String;",
            "I",
            "Lorg/json/JSONObject;",
            "Ljava/lang/String;",
            "LAg1;",
            "LYE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lxl0;->k:Ltl0;

    iput-object p2, p0, Lxl0;->l:Ljava/lang/String;

    iput p3, p0, Lxl0;->m:I

    iput-object p4, p0, Lxl0;->n:Lorg/json/JSONObject;

    iput-object p5, p0, Lxl0;->o:Ljava/lang/String;

    iput-object p6, p0, Lxl0;->p:LAg1;

    iput-object p7, p0, Lxl0;->q:LYE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p8}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 9

    new-instance v0, Lxl0;

    iget-object v6, p0, Lxl0;->p:LAg1;

    iget-object v7, p0, Lxl0;->q:LYE1;

    iget-object v1, p0, Lxl0;->k:Ltl0;

    iget-object v2, p0, Lxl0;->l:Ljava/lang/String;

    iget v3, p0, Lxl0;->m:I

    iget-object v4, p0, Lxl0;->n:Lorg/json/JSONObject;

    iget-object v5, p0, Lxl0;->o:Ljava/lang/String;

    move-object v8, p1

    invoke-direct/range {v0 .. v8}, Lxl0;-><init>(Ltl0;Ljava/lang/String;ILorg/json/JSONObject;Ljava/lang/String;LAg1;LYE1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lxl0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lxl0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lxl0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 29

    move-object/from16 v1, p0

    const-string v0, "key"

    const-string v2, "OneSignal"

    iget v3, v1, Lxl0;->m:I

    const-string v4, "HttpClient: Could not send last request, device is offline. Throwable: "

    const-string v5, "HttpClient: "

    const-string v6, "HttpClient: Got Response = Response has etag of "

    const-string v7, "Bearer "

    const-string v8, "HttpClient: Adding header if-none-match: "

    const-string v9, "onesignal/"

    sget-object v10, LTG;->a:LTG;

    iget v11, v1, Lxl0;->j:I

    iget-object v13, v1, Lxl0;->q:LYE1;

    const/4 v14, 0x1

    iget-object v15, v1, Lxl0;->o:Ljava/lang/String;

    iget-object v12, v1, Lxl0;->k:Ltl0;

    move-object/from16 v17, v4

    if-eqz v11, :cond_1

    if-ne v11, v14, :cond_0

    iget v3, v1, Lxl0;->f:I

    iget-object v9, v1, Lxl0;->i:Ljava/lang/String;

    iget-object v10, v1, Lxl0;->h:Ljava/net/HttpURLConnection;

    iget-object v11, v1, Lxl0;->g:Ljava/net/HttpURLConnection;

    :try_start_0
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v4, v11

    move v11, v3

    move-object/from16 v3, p1

    goto/16 :goto_5

    :catchall_0
    move-exception v0

    :goto_0
    move-object/from16 v26, v5

    move-object v1, v13

    move-object/from16 v27, v15

    move-object v5, v0

    goto/16 :goto_1f

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    invoke-static/range {p1 .. p1}, Luh0;->S(Ljava/lang/Object;)V

    const/16 v11, 0x2710

    invoke-static {v11}, Landroid/net/TrafficStats;->setThreadStatsTag(I)V

    const/4 v11, -0x1

    :try_start_1
    iget-object v4, v12, Ltl0;->a:Lzm0;

    iget-object v14, v1, Lxl0;->l:Ljava/lang/String;

    check-cast v4, Lzl0;

    invoke-virtual {v4, v14}, Lzl0;->a(Ljava/lang/String;)Ljava/net/HttpURLConnection;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_12

    const/4 v14, 0x0

    :try_start_2
    invoke-virtual {v4, v14}, Ljava/net/URLConnection;->setUseCaches(Z)V

    invoke-virtual {v4, v3}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v4, v3}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const-string v3, "SDK-Version"

    sget-object v14, Lyl0;->a:Ljava/lang/String;

    invoke-virtual {v4, v3, v14}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v3, Lbf1;->a:Ljava/lang/String;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_11

    if-eqz v3, :cond_2

    :try_start_3
    sget-object v3, Lbf1;->b:Ljava/lang/String;

    if-eqz v3, :cond_2

    const-string v3, "SDK-Wrapper"

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v9, Lbf1;->a:Ljava/lang/String;

    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v9, 0x2f

    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    sget-object v9, Lbf1;->b:Ljava/lang/String;

    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v4, v3, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object/from16 v26, v5

    move v3, v11

    :goto_1
    move-object v1, v13

    move-object/from16 v27, v15

    :goto_2
    move-object v5, v0

    :goto_3
    move-object v11, v4

    goto/16 :goto_1f

    :cond_2
    :goto_4
    :try_start_4
    const-string v3, "Accept"

    const-string v9, "application/vnd.onesignal.v1+json"

    invoke-virtual {v4, v3, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v12, Ltl0;->c:LpD;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LoD;

    invoke-virtual {v3}, LoD;->getPushSubscriptionId()Ljava/lang/String;

    move-result-object v3
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_11

    if-eqz v3, :cond_3

    :try_start_5
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v9

    if-lez v9, :cond_3

    const-string v9, "OneSignal-Subscription-Id"

    invoke-virtual {v4, v9, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :cond_3
    :try_start_6
    const-string v9, "OneSignal-Install-Id"

    iget-object v3, v12, Ltl0;->d:LOm0;

    iput-object v4, v1, Lxl0;->g:Ljava/net/HttpURLConnection;

    iput-object v4, v1, Lxl0;->h:Ljava/net/HttpURLConnection;

    iput-object v9, v1, Lxl0;->i:Ljava/lang/String;

    iput v11, v1, Lxl0;->f:I

    const/4 v14, 0x1

    iput v14, v1, Lxl0;->j:I

    check-cast v3, Lex0;

    iget-object v3, v3, Lex0;->b:Lv42;

    invoke-virtual {v3}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object v3

    const-string v14, "getValue(...)"

    invoke-static {v3, v14}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/util/UUID;
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_11

    if-ne v3, v10, :cond_4

    return-object v10

    :cond_4
    move-object v10, v4

    :goto_5
    :try_start_7
    check-cast v3, Ljava/util/UUID;

    invoke-virtual {v3}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v10, v9, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v3, v12, Ltl0;->e:Ltm0;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_f

    :try_start_8
    check-cast v3, Lv60;

    invoke-virtual {v3}, Lv60;->a()Ljava/lang/String;

    move-result-object v3
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_10

    :try_start_9
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v9
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_f

    if-lez v9, :cond_5

    :try_start_a
    const-string v9, "OneSignal-Fid-Env"

    invoke-virtual {v4, v9, v3}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_a
    .catch Ljava/lang/IllegalArgumentException; {:try_start_a .. :try_end_a} :catch_0
    .catchall {:try_start_a .. :try_end_a} :catchall_1

    :catch_0
    :cond_5
    iget-object v3, v1, Lxl0;->n:Lorg/json/JSONObject;

    if-eqz v3, :cond_6

    const/4 v14, 0x1

    :try_start_b
    invoke-virtual {v4, v14}, Ljava/net/URLConnection;->setDoInput(Z)V

    :cond_6
    if-eqz v15, :cond_7

    const-string v9, "Content-Type"

    const-string v10, "application/json; charset=UTF-8"

    invoke-virtual {v4, v9, v10}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v4, v15}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const/4 v14, 0x1

    invoke-virtual {v4, v14}, Ljava/net/URLConnection;->setDoOutput(Z)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    :cond_7
    iget-object v9, v1, Lxl0;->p:LAg1;

    if-eqz v9, :cond_8

    :try_start_c
    iget-object v10, v9, LAg1;->a:Ljava/lang/String;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_1

    goto :goto_6

    :cond_8
    const/4 v10, 0x0

    :goto_6
    const-string v14, "PREFS_OS_ETAG_PREFIX_"

    if-eqz v10, :cond_9

    :try_start_d
    iget-object v10, v12, Ltl0;->b:LCo0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_3

    move/from16 p1, v11

    :try_start_e
    iget-object v11, v9, LAg1;->a:Ljava/lang/String;

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v10}, LGa2;->S(Ljava/lang/String;LCo0;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_a

    const-string v10, "If-None-Match"

    invoke-virtual {v4, v10, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v8, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v8, 0x0

    invoke-static {v1, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_9

    :catchall_2
    move-exception v0

    :goto_7
    move/from16 v3, p1

    :goto_8
    move-object v11, v4

    goto/16 :goto_0

    :catchall_3
    move-exception v0

    move/from16 p1, v11

    goto :goto_7

    :cond_9
    move/from16 p1, v11

    :cond_a
    :goto_9
    if-eqz v9, :cond_b

    iget-object v1, v9, LAg1;->b:Ljava/lang/String;

    goto :goto_a

    :cond_b
    const/4 v1, 0x0

    :goto_a
    if-eqz v1, :cond_c

    const-string v1, "OneSignal-RYW-Token"

    iget-object v8, v9, LAg1;->b:Ljava/lang/String;

    invoke-virtual {v8}, Ljava/lang/String;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v1, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    :cond_c
    if-eqz v9, :cond_d

    iget-object v1, v9, LAg1;->c:Ljava/lang/Integer;

    goto :goto_b

    :cond_d
    const/4 v1, 0x0

    :goto_b
    if-eqz v1, :cond_e

    const-string v1, "Onesignal-Retry-Count"

    iget-object v8, v9, LAg1;->c:Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v1, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    :cond_e
    if-eqz v9, :cond_f

    iget-object v1, v9, LAg1;->d:Ljava/lang/Long;

    goto :goto_c

    :cond_f
    const/4 v1, 0x0

    :goto_c
    if-eqz v1, :cond_10

    const-string v1, "OneSignal-Session-Duration"

    iget-object v8, v9, LAg1;->d:Ljava/lang/Long;

    invoke-virtual {v8}, Ljava/lang/Long;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v1, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    :cond_10
    if-eqz v9, :cond_11

    iget-object v1, v9, LAg1;->e:Ljava/lang/String;

    goto :goto_d

    :cond_11
    const/4 v1, 0x0

    :goto_d
    if-eqz v1, :cond_12

    const-string v1, "Authorization"

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v7, v9, LAg1;->e:Ljava/lang/String;

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v1, v7}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    :cond_12
    :try_start_f
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getRequestMethod()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    move-result-object v7

    const-string v8, "getURL(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/net/URLConnection;->getRequestProperties()Ljava/util/Map;

    move-result-object v8

    const-string v10, "getRequestProperties(...)"

    invoke-static {v8, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v12, v1, v7, v3, v8}, Ltl0;->a(Ltl0;Ljava/lang/String;Ljava/net/URL;Lorg/json/JSONObject;Ljava/util/Map;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_e

    const-string v1, "UTF-8"

    if-eqz v3, :cond_13

    :try_start_10
    sget-object v7, LNz0;->a:LNz0;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, LNz0;->g(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object v7

    const-string v8, "forName(...)"

    invoke-static {v7, v8}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v3, v7}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v3

    const-string v7, "getBytes(...)"

    invoke-static {v3, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v7, v3

    invoke-virtual {v4, v7}, Ljava/net/HttpURLConnection;->setFixedLengthStreamingMode(I)V

    invoke-virtual {v4}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v7

    invoke-virtual {v7, v3}, Ljava/io/OutputStream;->write([B)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    :cond_13
    :try_start_11
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v3
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_e

    :try_start_12
    invoke-static {v12, v4}, Ltl0;->c(Ltl0;Ljava/net/HttpURLConnection;)Ljava/lang/Integer;

    move-result-object v22
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_c

    :try_start_13
    const-string v7, "OneSignal-Retry-Limit"

    invoke-virtual {v4, v7}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_14

    const-string v8, "HttpClient: Response OneSignal-Retry-Limit: "

    invoke-virtual {v8, v7}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/4 v10, 0x0

    invoke-static {v8, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v7}, LE12;->w0(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v7
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_d

    move-object/from16 v23, v7

    goto :goto_e

    :cond_14
    const/16 v23, 0x0

    :goto_e
    :try_start_14
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_c

    if-eqz v22, :cond_15

    :try_start_15
    invoke-virtual/range {v22 .. v22}, Ljava/lang/Integer;->intValue()I

    move-result v10
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_4

    goto :goto_f

    :catchall_4
    move-exception v0

    goto/16 :goto_8

    :cond_15
    const/4 v10, 0x0

    :goto_f
    mul-int/lit16 v10, v10, 0x3e8

    int-to-long v10, v10

    add-long/2addr v7, v10

    :try_start_16
    iget-wide v10, v12, Ltl0;->f:J
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_c

    cmp-long v10, v7, v10

    if-lez v10, :cond_16

    :try_start_17
    iput-wide v7, v12, Ltl0;->f:J
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_4

    :cond_16
    const/16 v7, 0x130

    const-string v10, "GET"

    const-string v11, "HttpClient: Got Response = "

    const-string v8, "PREFS_OS_HTTP_CACHE_PREFIX_"

    if-eq v3, v7, :cond_1f

    const-string v7, " - Body: "

    const-string v16, ""

    move-object/from16 v18, v10

    const-string v10, "\\A"

    move-object/from16 v26, v5

    const-string v5, " - STATUS: "

    packed-switch v3, :pswitch_data_0

    :try_start_18
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-nez v15, :cond_17

    move-object/from16 v2, v18

    goto :goto_10

    :cond_17
    move-object v2, v15

    :goto_10
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v2, 0x20

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " - FAILED STATUS: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v8, 0x0

    invoke-static {v0, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    move-result-object v0

    if-nez v0, :cond_18

    invoke-virtual {v4}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    goto :goto_12

    :catchall_5
    move-exception v0

    :goto_11
    move-object v5, v0

    move-object v11, v4

    move-object v1, v13

    move-object/from16 v27, v15

    goto/16 :goto_1f

    :cond_18
    :goto_12
    if-eqz v0, :cond_1a

    new-instance v2, Ljava/util/Scanner;

    invoke-direct {v2, v0, v1}, Ljava/util/Scanner;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-virtual {v2, v10}, Ljava/util/Scanner;->useDelimiter(Ljava/lang/String;)Ljava/util/Scanner;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Scanner;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_19

    invoke-virtual {v2}, Ljava/util/Scanner;->next()Ljava/lang/String;

    move-result-object v0

    goto :goto_13

    :cond_19
    move-object/from16 v0, v16

    :goto_13
    invoke-virtual {v2}, Ljava/util/Scanner;->close()V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v8, 0x0

    invoke-static {v1, v8}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object/from16 v20, v0

    goto :goto_14

    :cond_1a
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " - No response body!"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v8, 0x0

    invoke-static {v0, v8}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/16 v20, 0x0

    :goto_14
    new-instance v18, LBl0;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_5

    const/16 v24, 0x4

    const/16 v25, 0x0

    const/16 v21, 0x0

    move/from16 v19, v3

    :try_start_19
    invoke-direct/range {v18 .. v25}, LBl0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_6

    move-object/from16 v0, v18

    :try_start_1a
    iput-object v0, v13, LYE1;->a:Ljava/lang/Object;
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_5

    goto/16 :goto_1b

    :catchall_6
    move-exception v0

    move/from16 v3, v19

    goto :goto_11

    :pswitch_0
    move-object/from16 v27, v15

    :try_start_1b
    invoke-virtual {v4}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v15
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_b

    move-object/from16 v28, v13

    :try_start_1c
    new-instance v13, Ljava/util/Scanner;

    invoke-direct {v13, v15, v1}, Ljava/util/Scanner;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-virtual {v13, v10}, Ljava/util/Scanner;->useDelimiter(Ljava/lang/String;)Ljava/util/Scanner;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/Scanner;->hasNext()Z

    move-result v1
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_a

    if-eqz v1, :cond_1b

    :try_start_1d
    invoke-virtual {v13}, Ljava/util/Scanner;->next()Ljava/lang/String;

    move-result-object v16
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_7

    :cond_1b
    move-object/from16 v1, v16

    goto :goto_15

    :catchall_7
    move-exception v0

    move-object v5, v0

    move-object v11, v4

    move-object/from16 v1, v28

    goto/16 :goto_1f

    :goto_15
    :try_start_1e
    invoke-virtual {v13}, Ljava/util/Scanner;->close()V

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-nez v27, :cond_1c

    move-object/from16 v11, v18

    goto :goto_16

    :cond_1c
    move-object/from16 v11, v27

    :goto_16
    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v11, 0x20

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    move-result-object v11

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v10, 0x0

    invoke-static {v5, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_a

    if-eqz v9, :cond_1d

    :try_start_1f
    iget-object v5, v9, LAg1;->a:Ljava/lang/String;

    goto :goto_17

    :cond_1d
    const/4 v5, 0x0

    :goto_17
    if-eqz v5, :cond_1e

    const-string v5, "etag"

    invoke-virtual {v4, v5}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_1e

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " so caching the response."

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v10, 0x0

    invoke-static {v6, v10}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v6, v12, Ltl0;->b:LCo0;

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v10, v9, LAg1;->a:Ljava/lang/String;

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    check-cast v6, Llr1;

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v6, v5, v2, v7}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v5, v12, Ltl0;->b:LCo0;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v7, v9, LAg1;->a:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    check-cast v5, Llr1;

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5, v1, v2, v6}, Llr1;->e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_7

    :cond_1e
    :try_start_20
    new-instance v18, LBl0;
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_a

    const/16 v24, 0x4

    const/16 v25, 0x0

    const/16 v21, 0x0

    move-object/from16 v20, v1

    move/from16 v19, v3

    :try_start_21
    invoke-direct/range {v18 .. v25}, LBl0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_9

    move-object/from16 v0, v18

    move-object/from16 v1, v28

    :try_start_22
    iput-object v0, v1, LYE1;->a:Ljava/lang/Object;

    goto/16 :goto_1b

    :catchall_8
    move-exception v0

    :goto_18
    move-object v5, v0

    move-object v11, v4

    move/from16 v3, v19

    goto/16 :goto_1f

    :catchall_9
    move-exception v0

    move-object/from16 v1, v28

    goto :goto_18

    :catchall_a
    move-exception v0

    move/from16 v19, v3

    move-object/from16 v1, v28

    goto/16 :goto_2

    :catchall_b
    move-exception v0

    move/from16 v19, v3

    move-object v1, v13

    goto/16 :goto_2

    :cond_1f
    move/from16 v19, v3

    move-object/from16 v26, v5

    move-object/from16 v18, v10

    move-object v1, v13

    move-object/from16 v27, v15

    iget-object v0, v12, Ltl0;->b:LCo0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-eqz v9, :cond_20

    iget-object v3, v9, LAg1;->a:Ljava/lang/String;

    goto :goto_19

    :cond_20
    const/4 v3, 0x0

    :goto_19
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, LGa2;->S(Ljava/lang/String;LCo0;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-nez v27, :cond_21

    move-object/from16 v10, v18

    goto :goto_1a

    :cond_21
    move-object/from16 v10, v27

    :goto_1a
    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v11, 0x20

    invoke-virtual {v2, v11}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " - Using Cached response due to 304: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v8, 0x0

    invoke-static {v2, v8}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v18, LBl0;

    const/16 v24, 0x4

    const/16 v25, 0x0

    const/16 v21, 0x0

    move-object/from16 v20, v0

    invoke-direct/range {v18 .. v25}, LBl0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 v0, v18

    iput-object v0, v1, LYE1;->a:Ljava/lang/Object;
    :try_end_22
    .catchall {:try_start_22 .. :try_end_22} :catchall_8

    :goto_1b
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    goto/16 :goto_22

    :catchall_c
    move-exception v0

    move/from16 v19, v3

    move-object/from16 v26, v5

    goto/16 :goto_1

    :catchall_d
    move-exception v0

    move/from16 v19, v3

    move-object/from16 v26, v5

    move-object v1, v13

    move-object/from16 v27, v15

    goto/16 :goto_18

    :catchall_e
    move-exception v0

    move-object/from16 v26, v5

    :goto_1c
    move-object v1, v13

    move-object/from16 v27, v15

    move/from16 v3, p1

    goto/16 :goto_2

    :catchall_f
    move-exception v0

    move-object/from16 v26, v5

    move/from16 p1, v11

    goto :goto_1c

    :catchall_10
    move-exception v0

    move-object/from16 v26, v5

    move/from16 p1, v11

    goto :goto_1c

    :goto_1d
    move-object v5, v0

    move v3, v11

    goto/16 :goto_3

    :catchall_11
    move-exception v0

    move-object/from16 v26, v5

    move-object v1, v13

    move-object/from16 v27, v15

    goto :goto_1d

    :goto_1e
    move-object v5, v0

    move v3, v11

    const/4 v11, 0x0

    goto :goto_1f

    :catchall_12
    move-exception v0

    move-object/from16 v26, v5

    move-object v1, v13

    move-object/from16 v27, v15

    goto :goto_1e

    :goto_1f
    :try_start_23
    instance-of v0, v5, Ljava/net/ConnectException;

    if-nez v0, :cond_23

    instance-of v0, v5, Ljava/net/UnknownHostException;

    if-eqz v0, :cond_22

    goto :goto_20

    :cond_22
    new-instance v0, Ljava/lang/StringBuilder;

    move-object/from16 v2, v26

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v2, v27

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " Error thrown from network stack. "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v5}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_21

    :catchall_13
    move-exception v0

    goto :goto_23

    :cond_23
    :goto_20
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    move-object/from16 v2, v17

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v8, 0x0

    invoke-static {v0, v8}, LPS0;->c(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_21
    new-instance v2, LBl0;

    const/16 v8, 0x18

    const/4 v9, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v9}, LBl0;-><init>(ILjava/lang/String;Ljava/lang/Throwable;Ljava/lang/Integer;Ljava/lang/Integer;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v2, v1, LYE1;->a:Ljava/lang/Object;
    :try_end_23
    .catchall {:try_start_23 .. :try_end_23} :catchall_13

    if-eqz v11, :cond_24

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_24
    :goto_22
    sget-object v0, LTi2;->a:LTi2;

    return-object v0

    :goto_23
    if-eqz v11, :cond_25

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_25
    throw v0

    :pswitch_data_0
    .packed-switch 0xc8
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch
.end method
