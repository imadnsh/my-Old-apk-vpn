.class public final LK82;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LQc1;Li62;)V
    .locals 0

    const/16 p1, 0xe

    iput p1, p0, LK82;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LK82;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 1
    iput p2, p0, LK82;->a:I

    iput-object p1, p0, LK82;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 26

    move-object/from16 v1, p0

    iget v0, v1, LK82;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LsB2;

    iget-object v0, v0, LsB2;->c:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LxB2;

    const/4 v3, 0x4

    invoke-virtual {v2, v3}, LxB2;->a(I)Z

    invoke-interface {v0}, Ljava/util/Iterator;->remove()V

    goto :goto_0

    :cond_0
    const-string v0, "HsdpClientImpl"

    const-string v2, "HSDP overlays: empty"

    invoke-static {v0, v2}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :pswitch_0
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LN21;

    iget-object v0, v0, LN21;->b:Ljava/lang/Object;

    check-cast v0, LGB2;

    iget-object v2, v0, LGB2;->k:Landroid/os/IInterface;

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    const/4 v2, 0x4

    const-string v4, "ServiceConnMgrImpl"

    invoke-static {v4, v2}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, "unlinkToDeath"

    invoke-static {v4, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    iget-object v2, v0, LGB2;->k:Landroid/os/IInterface;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    check-cast v2, Landroid/os/IInterface;

    invoke-interface {v2}, Landroid/os/IInterface;->asBinder()Landroid/os/IBinder;

    move-result-object v2

    iget-object v5, v0, LGB2;->i:LFB2;

    invoke-interface {v2, v5, v3}, Landroid/os/IBinder;->unlinkToDeath(Landroid/os/IBinder$DeathRecipient;I)Z

    const/4 v2, 0x0

    iput-object v2, v0, LGB2;->k:Landroid/os/IInterface;

    const-string v2, "notifyOnDisconnected in onServiceDisconnected()"

    invoke-static {v4, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v0}, LGB2;->b()V

    :cond_2
    iput-boolean v3, v0, LGB2;->f:Z

    return-void

    :pswitch_1
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LpI1;

    const-string v2, "HsdpLoadingPanel"

    iget-object v3, v0, LpI1;->b:Ljava/lang/Object;

    check-cast v3, Landroid/app/Activity;

    iget-object v4, v0, LpI1;->d:Ljava/lang/Object;

    check-cast v4, Landroid/view/View;

    if-nez v4, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v3}, Landroid/app/Activity;->isInPictureInPictureMode()Z

    move-result v5

    if-eqz v5, :cond_4

    invoke-virtual {v0}, LpI1;->u()V

    goto :goto_3

    :cond_4
    :try_start_0
    invoke-virtual {v4}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v5

    check-cast v5, Landroid/view/WindowManager$LayoutParams;

    if-eqz v5, :cond_6

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    const v7, 0x7f07044b

    invoke-virtual {v6, v7}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result v6

    invoke-static {v3}, Lmv2;->c(Landroid/app/Activity;)I

    move-result v7

    int-to-float v7, v7

    const v8, 0x3f19999a    # 0.6f

    mul-float/2addr v7, v8

    float-to-int v7, v7

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    iput v6, v5, Landroid/view/WindowManager$LayoutParams;->height:I

    invoke-virtual {v3}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v6

    iget v6, v6, Landroid/content/res/Configuration;->screenWidthDp:I

    const/16 v7, 0x280

    if-le v6, v7, :cond_5

    invoke-static {v3, v7}, Lmv2;->b(Landroid/app/Activity;I)I

    move-result v3

    iput v3, v5, Landroid/view/WindowManager$LayoutParams;->width:I

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_5
    const/4 v3, -0x1

    iput v3, v5, Landroid/view/WindowManager$LayoutParams;->width:I

    :goto_1
    iget-object v0, v0, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Landroid/view/WindowManager;

    invoke-interface {v0, v4, v5}, Landroid/view/ViewManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    const-string v0, "updateLoadingView: updated window size."

    invoke-static {v2, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :goto_2
    const-string v3, "updateLoadingView: error updating window size."

    invoke-static {v2, v3, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_6
    :goto_3
    return-void

    :pswitch_2
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, Li62;

    iget-object v0, v0, Li62;->a:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, [LrA2;

    const-string v0, "UserTrafficActivity::start(): rxDiffBytes -> "

    const/4 v3, 0x0

    :try_start_1
    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v4

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v6

    const/16 v8, 0x1388

    int-to-long v9, v8

    invoke-static {v9, v10}, LSw2;->m(J)V

    invoke-static {}, Landroid/net/TrafficStats;->getTotalRxBytes()J

    move-result-wide v9

    sub-long/2addr v9, v4

    invoke-static {}, Landroid/net/TrafficStats;->getTotalTxBytes()J

    move-result-wide v4

    sub-long/2addr v4, v6

    long-to-double v6, v9

    const-wide/high16 v11, 0x4020000000000000L    # 8.0

    mul-double/2addr v6, v11

    int-to-double v13, v8

    const-wide v15, 0x408f400000000000L    # 1000.0

    div-double/2addr v13, v15

    div-double/2addr v6, v13

    const-wide v15, 0x412e848000000000L    # 1000000.0

    div-double/2addr v6, v15

    move-wide/from16 v17, v11

    long-to-double v11, v4

    mul-double v11, v11, v17

    div-double/2addr v11, v13

    div-double/2addr v11, v15

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " | txDiffBytes -> "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " | speed: "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v0, " # "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v13, LrA2;

    const-wide v4, 0x3fe0624dd2f1a9fcL    # 0.512

    cmpl-double v0, v6, v4

    if-gtz v0, :cond_8

    cmpl-double v0, v11, v4

    if-lez v0, :cond_7

    goto :goto_4

    :cond_7
    move v14, v3

    goto :goto_5

    :cond_8
    :goto_4
    const/4 v0, 0x1

    move v14, v0

    :goto_5
    const/4 v0, 0x2

    invoke-static {v0, v6, v7}, LSw2;->a(ID)D

    move-result-wide v15

    invoke-static {v0, v11, v12}, LSw2;->a(ID)D

    move-result-wide v17

    invoke-direct/range {v13 .. v18}, LrA2;-><init>(ZDD)V

    aput-object v13, v2, v3
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_6

    :catch_1
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    new-instance v4, LrA2;

    const-wide/high16 v6, -0x4010000000000000L    # -1.0

    const-wide/high16 v8, -0x4010000000000000L    # -1.0

    const/4 v5, 0x1

    invoke-direct/range {v4 .. v9}, LrA2;-><init>(ZDD)V

    aput-object v4, v2, v3

    :goto_6
    return-void

    :pswitch_3
    :try_start_2
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LsA2;

    iget-wide v2, v0, LsA2;->d:J

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-nez v0, :cond_9

    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LsA2;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, LsA2;->d:J

    goto :goto_7

    :catch_2
    move-exception v0

    goto :goto_8

    :cond_9
    :goto_7
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LsA2;

    iget v2, v0, LsA2;->c:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v0, LsA2;->c:I
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_9

    :goto_8
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_9
    return-void

    :pswitch_4
    const-string v2, ""

    const-string v3, "UTF-8"

    const-string v4, "SOAPACTION"

    const-string v5, "Pragma"

    const-string v6, "Cache-Control"

    const-string v7, " UPnP/1.1 UPnPTool/1.5.1"

    const-string v8, "User-Agent"

    const-string v9, "Close"

    const-string v10, "Connection"

    const-string v11, "text/xml; charset=\"utf-8\""

    const-string v12, "Content-Type"

    const-string v13, "POST"

    const-string v14, "Android/"

    const-string v15, "no-cache"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v16

    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    move-object/from16 v18, v2

    move-object v2, v0

    check-cast v2, LjA2;

    iget-wide v0, v2, LjA2;->f:J

    add-long v16, v16, v0

    :goto_a
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    cmp-long v0, v0, v16

    if-gez v0, :cond_16

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v20, 0x0

    :try_start_3
    new-instance v0, Ljava/net/URL;

    iget-object v1, v2, LjA2;->b:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/net/HttpURLConnection;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_5

    :try_start_4
    invoke-virtual {v1, v13}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    invoke-virtual {v1, v12, v11}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v10, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    move-object/from16 v22, v14

    :try_start_5
    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v8, v0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v6, v15}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v5, v15}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "\"urn:schemas-upnp-org:service:WANCommonInterfaceConfig:1#GetTotalBytesSent\""

    invoke-virtual {v1, v4, v0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v14, 0xbb8

    invoke-virtual {v1, v14}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v1, v14}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const/4 v14, 0x1

    invoke-virtual {v1, v14}, Ljava/net/URLConnection;->setDoOutput(Z)V

    new-instance v0, Ljava/io/DataOutputStream;

    invoke-virtual {v1}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v14

    invoke-direct {v0, v14}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    const-string v14, "<?xml version=\"1.0\" encoding=\"utf-8\"?><s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\"><s:Body><u:GetTotalBytesSent xmlns:u=\"urn:schemas-upnp-org:service:WANCommonInterfaceConfig:1\"></u:GetTotalBytesSent></s:Body></s:Envelope>"

    invoke-virtual {v0, v14}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/DataOutputStream;->flush()V

    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    const/16 v14, 0xc8

    if-ne v0, v14, :cond_a

    :try_start_6
    invoke-virtual {v1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_c

    :catchall_0
    move-exception v0

    :goto_b
    move-object/from16 v24, v4

    move-object/from16 v25, v5

    goto/16 :goto_10

    :cond_a
    :try_start_7
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    move-result-object v0

    :goto_c
    new-instance v14, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v14}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    move-object/from16 v23, v1

    move-object/from16 v24, v4

    const/16 v1, 0x400

    :try_start_8
    new-array v4, v1, [B

    :goto_d
    invoke-virtual {v0, v4}, Ljava/io/InputStream;->read([B)I

    move-result v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    move-object/from16 v25, v5

    const/4 v5, -0x1

    if-eq v1, v5, :cond_b

    const/4 v5, 0x0

    :try_start_9
    invoke-virtual {v14, v4, v5, v1}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    move-object/from16 v5, v25

    goto :goto_d

    :catchall_1
    move-exception v0

    :goto_e
    move-object/from16 v1, v23

    goto :goto_10

    :cond_b
    invoke-virtual {v14, v3}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "<NewTotalBytesSent>"

    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v1

    const-string v4, "</NewTotalBytesSent>"

    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v4

    if-ltz v1, :cond_c

    if-ltz v4, :cond_c

    add-int/lit8 v1, v1, 0x13

    invoke-virtual {v0, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    goto :goto_f

    :cond_c
    move-object/from16 v0, v18

    :goto_f
    iget-object v1, v2, LjA2;->e:LgA2;

    if-eqz v1, :cond_d

    const/16 v14, 0xc8

    invoke-interface {v1, v14, v0}, LgA2;->d(ILjava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :cond_d
    invoke-virtual/range {v23 .. v23}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_11

    :catchall_2
    move-exception v0

    move-object/from16 v25, v5

    goto :goto_e

    :catchall_3
    move-exception v0

    move-object/from16 v23, v1

    goto :goto_b

    :catchall_4
    move-exception v0

    move-object/from16 v23, v1

    move-object/from16 v24, v4

    move-object/from16 v25, v5

    move-object/from16 v22, v14

    goto :goto_10

    :catchall_5
    move-exception v0

    move-object/from16 v24, v4

    move-object/from16 v25, v5

    move-object/from16 v22, v14

    move-object/from16 v1, v20

    :goto_10
    :try_start_a
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v5, v2, LjA2;->a:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "[UPnPIS:3]"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ";"

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v2, LjA2;->a:Ljava/lang/String;
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_11

    if-eqz v1, :cond_e

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_e
    :goto_11
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_b
    new-instance v0, Ljava/net/URL;

    iget-object v1, v2, LjA2;->b:Ljava/lang/String;

    invoke-direct {v0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/net/HttpURLConnection;
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_f

    :try_start_c
    invoke-virtual {v1, v13}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    invoke-virtual {v1, v12, v11}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v10, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_e

    move-object/from16 v4, v22

    :try_start_d
    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v0, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v8, v0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1, v6, v15}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_d

    move-object/from16 v5, v25

    :try_start_e
    invoke-virtual {v1, v5, v15}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "\"urn:schemas-upnp-org:service:WANCommonInterfaceConfig:1#GetTotalBytesReceived\""
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_c

    move-object/from16 v14, v24

    :try_start_f
    invoke-virtual {v1, v14, v0}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_b

    move-object/from16 v22, v4

    const/16 v4, 0xbb8

    :try_start_10
    invoke-virtual {v1, v4}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v1, v4}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const/4 v4, 0x1

    invoke-virtual {v1, v4}, Ljava/net/URLConnection;->setDoOutput(Z)V

    new-instance v0, Ljava/io/DataOutputStream;

    invoke-virtual {v1}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v4

    invoke-direct {v0, v4}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    const-string v4, "<?xml version=\"1.0\" encoding=\"utf-8\"?><s:Envelope xmlns:s=\"http://schemas.xmlsoap.org/soap/envelope/\" s:encodingStyle=\"http://schemas.xmlsoap.org/soap/encoding/\"><s:Body><u:GetTotalBytesReceived xmlns:u=\"urn:schemas-upnp-org:service:WANCommonInterfaceConfig:1\"></u:GetTotalBytesReceived></s:Body></s:Envelope>"

    invoke-virtual {v0, v4}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/DataOutputStream;->flush()V

    invoke-virtual {v0}, Ljava/io/OutputStream;->close()V

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_a

    const/16 v4, 0xc8

    if-ne v0, v4, :cond_f

    :try_start_11
    invoke-virtual {v1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_6

    goto :goto_12

    :catchall_6
    move-exception v0

    move-object/from16 v20, v1

    move-object/from16 v25, v5

    move-object/from16 v19, v6

    goto/16 :goto_19

    :cond_f
    :try_start_12
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    move-result-object v0

    :goto_12
    new-instance v4, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v4}, Ljava/io/ByteArrayOutputStream;-><init>()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    move-object/from16 v21, v1

    const/16 v1, 0x400

    :try_start_13
    new-array v1, v1, [B
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_9

    move-object/from16 v25, v5

    :goto_13
    :try_start_14
    invoke-virtual {v0, v1}, Ljava/io/InputStream;->read([B)I

    move-result v5
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_8

    move-object/from16 v19, v6

    const/4 v6, -0x1

    if-eq v5, v6, :cond_10

    const/4 v6, 0x0

    :try_start_15
    invoke-virtual {v4, v1, v6, v5}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    move-object/from16 v6, v19

    goto :goto_13

    :catchall_7
    move-exception v0

    :goto_14
    move-object/from16 v20, v21

    goto :goto_19

    :cond_10
    invoke-virtual {v4, v3}, Ljava/io/ByteArrayOutputStream;->toString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "<NewTotalBytesReceived>"

    invoke-virtual {v0, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v1

    const-string v4, "</NewTotalBytesReceived>"

    invoke-virtual {v0, v4, v1}, Ljava/lang/String;->indexOf(Ljava/lang/String;I)I

    move-result v4

    if-ltz v1, :cond_11

    if-ltz v4, :cond_11

    add-int/lit8 v1, v1, 0x17

    invoke-virtual {v0, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    goto :goto_15

    :cond_11
    move-object/from16 v0, v18

    :goto_15
    iget-object v1, v2, LjA2;->e:LgA2;

    if-eqz v1, :cond_12

    const/16 v4, 0x64

    invoke-interface {v1, v4, v0}, LgA2;->d(ILjava/lang/Object;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_7

    :cond_12
    invoke-virtual/range {v21 .. v21}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_1a

    :catchall_8
    move-exception v0

    :goto_16
    move-object/from16 v19, v6

    goto :goto_14

    :catchall_9
    move-exception v0

    :goto_17
    move-object/from16 v25, v5

    goto :goto_16

    :catchall_a
    move-exception v0

    move-object/from16 v21, v1

    goto :goto_17

    :catchall_b
    move-exception v0

    move-object/from16 v21, v1

    move-object/from16 v22, v4

    goto :goto_17

    :catchall_c
    move-exception v0

    move-object/from16 v21, v1

    move-object/from16 v22, v4

    move-object/from16 v25, v5

    :goto_18
    move-object/from16 v19, v6

    move-object/from16 v14, v24

    goto :goto_14

    :catchall_d
    move-exception v0

    move-object/from16 v21, v1

    move-object/from16 v22, v4

    goto :goto_18

    :catchall_e
    move-exception v0

    move-object/from16 v21, v1

    goto :goto_18

    :catchall_f
    move-exception v0

    move-object/from16 v19, v6

    move-object/from16 v14, v24

    :goto_19
    :try_start_16
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, v2, LjA2;->a:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "[UPnPIS:4]"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ";"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, v2, LjA2;->a:Ljava/lang/String;
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_10

    if-eqz v20, :cond_13

    invoke-virtual/range {v20 .. v20}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_13
    :goto_1a
    const-wide/16 v0, 0x3e8

    invoke-static {v0, v1}, LSw2;->m(J)V

    move-object v4, v14

    move-object/from16 v6, v19

    move-object/from16 v14, v22

    move-object/from16 v5, v25

    goto/16 :goto_a

    :catchall_10
    move-exception v0

    if-eqz v20, :cond_14

    invoke-virtual/range {v20 .. v20}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_14
    throw v0

    :catchall_11
    move-exception v0

    if-eqz v1, :cond_15

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_15
    throw v0

    :cond_16
    return-void

    :pswitch_5
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    move-object v2, v0

    check-cast v2, LRW1;

    :catch_3
    :cond_17
    :goto_1b
    iget-object v0, v2, LRW1;->c:Ljava/lang/Object;

    check-cast v0, LXy2;

    iget-object v0, v0, LXy2;->f:Ljava/net/DatagramSocket;

    invoke-virtual {v0}, Ljava/net/DatagramSocket;->isClosed()Z

    move-result v0

    if-nez v0, :cond_18

    const/16 v0, 0x400

    :try_start_17
    new-array v3, v0, [B

    new-instance v4, Ljava/net/DatagramPacket;

    invoke-direct {v4, v3, v0}, Ljava/net/DatagramPacket;-><init>([BI)V

    iget-object v0, v2, LRW1;->c:Ljava/lang/Object;

    check-cast v0, LXy2;

    iget-object v0, v0, LXy2;->f:Ljava/net/DatagramSocket;

    invoke-virtual {v0, v4}, Ljava/net/DatagramSocket;->receive(Ljava/net/DatagramPacket;)V

    iget-object v0, v2, LRW1;->d:Ljava/lang/Object;

    check-cast v0, LtK0;

    if-eqz v0, :cond_17

    invoke-virtual {v0, v4}, LtK0;->b(Ljava/net/DatagramPacket;)Z

    move-result v0

    if-eqz v0, :cond_17

    iget v0, v2, LRW1;->b:I

    add-int/lit8 v0, v0, 0x1

    iput v0, v2, LRW1;->b:I
    :try_end_17
    .catch Ljava/net/SocketException; {:try_start_17 .. :try_end_17} :catch_3
    .catch Ljava/lang/Exception; {:try_start_17 .. :try_end_17} :catch_4

    goto :goto_1b

    :catch_4
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_1b

    :cond_18
    return-void

    :pswitch_6
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, Ldz2;

    iget-object v2, v0, Ldz2;->m:Landroid/webkit/WebView;

    invoke-virtual {v2}, Landroid/webkit/WebView;->destroy()V

    const/4 v2, 0x0

    iput-object v2, v0, Ldz2;->m:Landroid/webkit/WebView;

    return-void

    :pswitch_7
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LEy2;

    iget-object v2, v0, LEy2;->c:Landroid/media/AudioManager;

    const/4 v3, 0x3

    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->getStreamVolume(I)I

    move-result v4

    invoke-virtual {v2, v3}, Landroid/media/AudioManager;->getStreamMaxVolume(I)I

    move-result v2

    iget-object v3, v0, LEy2;->d:LQc1;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-lez v2, :cond_1a

    if-gtz v4, :cond_19

    goto :goto_1c

    :cond_19
    int-to-float v3, v4

    int-to-float v2, v2

    div-float/2addr v3, v2

    const/high16 v2, 0x3f800000    # 1.0f

    cmpl-float v4, v3, v2

    if-lez v4, :cond_1b

    move v3, v2

    goto :goto_1d

    :cond_1a
    :goto_1c
    const/4 v3, 0x0

    :cond_1b
    :goto_1d
    iget-object v2, v0, LEy2;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x0

    invoke-virtual {v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v2, v0, LEy2;->f:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    cmpl-float v2, v2, v3

    if-eqz v2, :cond_1c

    iget-object v0, v0, LEy2;->a:Landroid/os/Handler;

    new-instance v2, Lly2;

    invoke-direct {v2, v1, v3}, Lly2;-><init>(LK82;F)V

    invoke-virtual {v0, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_1c
    return-void

    :pswitch_8
    const-string v2, "SPEEDCHECKER_SDK_LOG"

    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Landroid/content/Context;

    :try_start_18
    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->initWritableLogs(Landroid/content/Context;)V

    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->y()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->setSDKUserID(Ljava/lang/String;)V
    :try_end_18
    .catch Ljava/lang/Exception; {:try_start_18 .. :try_end_18} :catch_5

    :catch_5
    invoke-static {v3}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->z()Z

    move-result v0

    if-eqz v0, :cond_1f

    const-string v4, "CONFIG_COMMAND_WORKER"

    const-wide/16 v5, 0xf

    :try_start_19
    invoke-static {v3}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v0

    iget-boolean v0, v0, Lxw2;->a:Z

    if-nez v0, :cond_1d

    const-string v0, "BaseProbe::initConfigWorker: BackgroundJob - permission denied"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "03 - permission denied!"

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_19
    .catch Ljava/lang/Exception; {:try_start_19 .. :try_end_19} :catch_6

    goto :goto_20

    :catch_6
    move-exception v0

    goto :goto_1f

    :cond_1d
    :try_start_1a
    new-instance v0, Liz2;

    invoke-direct {v0, v3}, Liz2;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Liz2;->b()V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_7

    goto :goto_1e

    :catch_7
    move-exception v0

    :try_start_1b
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_1e
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-static {v0}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v17

    new-instance v7, LpE;

    const/4 v9, 0x0

    const/4 v8, 0x2

    const-wide/16 v15, -0x1

    const-wide/16 v13, -0x1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v7 .. v17}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    new-instance v0, Lan1;

    const-class v8, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;

    sget-object v9, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    invoke-direct {v0, v8, v5, v6}, Lan1;-><init>(Ljava/lang/Class;J)V

    sget-object v8, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0}, LW91;->f()LW91;

    move-result-object v0

    check-cast v0, Lan1;

    iget-object v8, v0, LW91;->c:Ljava/lang/Object;

    check-cast v8, Lpv2;

    iput-object v7, v8, Lpv2;->j:LpE;

    iget-object v7, v0, LW91;->d:Ljava/lang/Object;

    check-cast v7, Ljava/util/LinkedHashSet;

    invoke-interface {v7, v4}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, LW91;->b()Llv2;

    move-result-object v0

    check-cast v0, Lbn1;

    invoke-static {v3}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v7

    invoke-virtual {v7, v4, v0}, LZu2;->d(Ljava/lang/String;Lbn1;)Lgz2;

    const-string v0, "BaseProbe::initConfigWorker() - job initialized"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "SpeedcheckerSDK - 03 successfully initialized"

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1b
    .catch Ljava/lang/Exception; {:try_start_1b .. :try_end_1b} :catch_6

    goto :goto_20

    :goto_1f
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v7, "### BASE:initConfigWorker() MAIN CRASH ### -> "

    invoke-direct {v4, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_20
    const-string v0, "PASSIVE_WORKER"

    :try_start_1c
    invoke-static {v3}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v4

    iget-boolean v4, v4, Lxw2;->d:Z

    if-nez v4, :cond_1e

    const-string v0, "BaseProbe::initPassiveWorker: PassiveWorker - permission denied"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "02 - permission denied!"

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_22

    :catch_8
    move-exception v0

    goto :goto_21

    :cond_1e
    new-instance v4, Lan1;

    const-class v7, Lcom/speedchecker/android/sdk/Workers/PassiveWorker;

    sget-object v8, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    invoke-direct {v4, v7, v5, v6}, Lan1;-><init>(Ljava/lang/Class;J)V

    iget-object v5, v4, LW91;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/LinkedHashSet;

    invoke-interface {v5, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4}, LW91;->b()Llv2;

    move-result-object v4

    check-cast v4, Lbn1;

    invoke-static {v3}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v5

    invoke-virtual {v5, v0, v4}, LZu2;->d(Ljava/lang/String;Lbn1;)Lgz2;

    const-string v0, "BaseProbe::initPassiveWorker() - worker initialized"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v0, "SpeedcheckerSDK - 02 successfully initialized"

    invoke-static {v2, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1c
    .catch Ljava/lang/Exception; {:try_start_1c .. :try_end_1c} :catch_8

    goto :goto_22

    :goto_21
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "### BASE:initPassiveWorker() MAIN CRASH ### -> "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_22
    const-string v0, "BackupWorker"

    :try_start_1d
    new-instance v2, Ljava/util/LinkedHashSet;

    invoke-direct {v2}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-static {v2}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v14

    new-instance v4, LpE;

    const/4 v6, 0x0

    const/4 v5, 0x3

    const-wide/16 v12, -0x1

    const-wide/16 v10, -0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-direct/range {v4 .. v14}, LpE;-><init>(IZZZZJJLjava/util/Set;)V

    new-instance v2, Lan1;

    const-class v5, Lcom/speedchecker/android/sdk/Workers/BackupWorker;

    sget-object v6, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v6, 0x1e

    invoke-direct {v2, v5, v6, v7}, Lan1;-><init>(Ljava/lang/Class;J)V

    iget-object v5, v2, LW91;->c:Ljava/lang/Object;

    check-cast v5, Lpv2;

    iput-object v4, v5, Lpv2;->j:LpE;

    iget-object v4, v2, LW91;->d:Ljava/lang/Object;

    check-cast v4, Ljava/util/LinkedHashSet;

    invoke-interface {v4, v0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    invoke-virtual {v2}, LW91;->b()Llv2;

    move-result-object v2

    check-cast v2, Lbn1;

    invoke-static {v3}, LZu2;->e(Landroid/content/Context;)LZu2;

    move-result-object v4

    invoke-virtual {v4, v0, v2}, LZu2;->d(Ljava/lang/String;Lbn1;)Lgz2;

    const-string v0, "BaseProbe::initBackupWorker() - job initialized"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_1d
    .catch Ljava/lang/Exception; {:try_start_1d .. :try_end_1d} :catch_9

    goto :goto_23

    :catch_9
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "### BASE:initBackupWorker() MAIN CRASH ### -> "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_23
    invoke-static {v3}, LFw2;->b(Landroid/content/Context;)V

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Workers/AlarmReceiver;->a(Landroid/content/Context;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v0

    sget-object v2, LLz2;->s:LLz2;

    const/4 v4, 0x0

    invoke-virtual {v0, v3, v2, v4}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    :cond_1f
    return-void

    :pswitch_9
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LDn2;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, LDn2;->o(I)V

    return-void

    :pswitch_a
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LFe2;

    iget-object v0, v0, LFe2;->e:LhL1;

    iget-object v2, v0, LhL1;->b:Ljava/lang/Object;

    check-cast v2, LpI1;

    new-instance v3, LAy2;

    invoke-direct {v3, v0}, LBx2;-><init>(LhL1;)V

    iput-object v2, v3, LBx2;->a:LpI1;

    iget-object v0, v2, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayDeque;

    invoke-virtual {v0, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object v0, v2, LpI1;->d:Ljava/lang/Object;

    check-cast v0, LBx2;

    if-nez v0, :cond_20

    invoke-virtual {v2}, LpI1;->d()V

    :cond_20
    return-void

    :pswitch_b
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, LEe2;

    iget-object v0, v0, LEe2;->e:LhJ1;

    iget-object v2, v0, LhJ1;->b:Ljava/lang/Object;

    check-cast v2, LpI1;

    new-instance v3, LCy2;

    invoke-direct {v3, v0}, Llx2;-><init>(LhJ1;)V

    iput-object v2, v3, Llx2;->a:LpI1;

    iget-object v0, v2, LpI1;->c:Ljava/lang/Object;

    check-cast v0, Ljava/util/ArrayDeque;

    invoke-virtual {v0, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object v0, v2, LpI1;->d:Ljava/lang/Object;

    check-cast v0, Llx2;

    if-nez v0, :cond_21

    invoke-virtual {v2}, LpI1;->d()V

    :cond_21
    return-void

    :pswitch_c
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, Lsc2;

    iget-object v2, v0, Lsc2;->x:Landroid/view/Window$Callback;

    invoke-virtual {v0}, Lsc2;->G0()Landroid/view/Menu;

    move-result-object v0

    instance-of v3, v0, LpZ0;

    const/4 v4, 0x0

    if-eqz v3, :cond_22

    move-object v3, v0

    check-cast v3, LpZ0;

    goto :goto_24

    :cond_22
    move-object v3, v4

    :goto_24
    if-eqz v3, :cond_23

    invoke-virtual {v3}, LpZ0;->w()V

    :cond_23
    :try_start_1e
    invoke-interface {v0}, Landroid/view/Menu;->clear()V

    const/4 v5, 0x0

    invoke-interface {v2, v5, v0}, Landroid/view/Window$Callback;->onCreatePanelMenu(ILandroid/view/Menu;)Z

    move-result v6

    if-eqz v6, :cond_24

    invoke-interface {v2, v5, v4, v0}, Landroid/view/Window$Callback;->onPreparePanel(ILandroid/view/View;Landroid/view/Menu;)Z

    move-result v2

    if-nez v2, :cond_25

    goto :goto_25

    :catchall_12
    move-exception v0

    goto :goto_26

    :cond_24
    :goto_25
    invoke-interface {v0}, Landroid/view/Menu;->clear()V
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_12

    :cond_25
    if-eqz v3, :cond_26

    invoke-virtual {v3}, LpZ0;->v()V

    :cond_26
    return-void

    :goto_26
    if-eqz v3, :cond_27

    invoke-virtual {v3}, LpZ0;->v()V

    :cond_27
    throw v0

    :pswitch_d
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/appcompat/widget/Toolbar;

    invoke-virtual {v0}, Landroidx/appcompat/widget/Toolbar;->u()Z

    return-void

    :pswitch_e
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/scheduler/TimerOnce;

    invoke-static {v0}, Lcom/adjust/sdk/scheduler/TimerOnce;->b(Lcom/adjust/sdk/scheduler/TimerOnce;)Lcom/adjust/sdk/ILogger;

    move-result-object v2

    invoke-static {v0}, Lcom/adjust/sdk/scheduler/TimerOnce;->c(Lcom/adjust/sdk/scheduler/TimerOnce;)Ljava/lang/String;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "%s fired"

    invoke-interface {v2, v4, v3}, Lcom/adjust/sdk/ILogger;->verbose(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/adjust/sdk/scheduler/TimerOnce;->a(Lcom/adjust/sdk/scheduler/TimerOnce;)Ljava/lang/Runnable;

    move-result-object v2

    invoke-interface {v2}, Ljava/lang/Runnable;->run()V

    invoke-static {v0}, Lcom/adjust/sdk/scheduler/TimerOnce;->d(Lcom/adjust/sdk/scheduler/TimerOnce;)V

    return-void

    :pswitch_f
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, Lcom/adjust/sdk/scheduler/TimerCycle;

    invoke-static {v0}, Lcom/adjust/sdk/scheduler/TimerCycle;->b(Lcom/adjust/sdk/scheduler/TimerCycle;)Lcom/adjust/sdk/ILogger;

    move-result-object v2

    invoke-static {v0}, Lcom/adjust/sdk/scheduler/TimerCycle;->c(Lcom/adjust/sdk/scheduler/TimerCycle;)Ljava/lang/String;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "%s fired"

    invoke-interface {v2, v4, v3}, Lcom/adjust/sdk/ILogger;->verbose(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/adjust/sdk/scheduler/TimerCycle;->a(Lcom/adjust/sdk/scheduler/TimerCycle;)Ljava/lang/Runnable;

    move-result-object v0

    invoke-interface {v0}, Ljava/lang/Runnable;->run()V

    return-void

    :pswitch_10
    iget-object v0, v1, LK82;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/material/textfield/TextInputLayout;

    iget-object v0, v0, Lcom/google/android/material/textfield/TextInputLayout;->c:LQ00;

    iget-object v0, v0, LQ00;->g:Lcom/google/android/material/internal/CheckableImageButton;

    invoke-virtual {v0}, Landroid/view/View;->performClick()Z

    invoke-virtual {v0}, Landroid/view/View;->jumpDrawablesToCurrentState()V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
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
