.class public final synthetic LZn2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/a;Lio/sentry/B0;)V
    .locals 0

    .line 2
    const/16 p2, 0x1b

    iput p2, p0, LZn2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZn2;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 3
    iput p2, p0, LZn2;->a:I

    iput-object p1, p0, LZn2;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lte0;)V
    .locals 1

    .line 1
    const/4 v0, 0x4

    iput v0, p0, LZn2;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    check-cast p1, LEI0;

    iput-object p1, p0, LZn2;->b:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 15

    iget v0, p0, LZn2;->a:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/i;

    invoke-virtual {v0, v3}, Lio/sentry/android/core/i;->j(Z)V

    return-void

    :pswitch_0
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, LOk;

    iget-object v0, v0, LOk;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/util/f;

    invoke-virtual {v0}, Lio/sentry/util/f;->a()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/core/app/FrameMetricsAggregator;

    invoke-virtual {v0}, Landroidx/core/app/FrameMetricsAggregator;->b()V

    return-void

    :pswitch_1
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/a;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    iput-wide v3, v0, Lio/sentry/android/core/a;->h:J

    iget-object v0, v0, Lio/sentry/android/core/a;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void

    :pswitch_2
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/load/i;

    invoke-static {v0}, Lcom/vungle/ads/internal/load/i;->i(Lcom/vungle/ads/internal/load/i;)V

    return-void

    :pswitch_3
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lqv0;

    invoke-static {v0}, Lcom/ironsource/ha;->d(Lqv0;)V

    return-void

    :pswitch_4
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/h6;

    invoke-static {v0}, Lcom/applovin/impl/h6;->f(Lcom/applovin/impl/h6;)V

    return-void

    :pswitch_5
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/mediation/h;

    invoke-static {v0}, Lcom/applovin/impl/mediation/h;->k(Lcom/applovin/impl/mediation/h;)V

    return-void

    :pswitch_6
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LNz2;

    iget-object v0, v4, LNz2;->a:Ljava/lang/String;

    const v5, 0x8000

    new-array v5, v5, [B

    :try_start_0
    new-instance v6, Landroid/media/MediaMetadataRetriever;

    invoke-direct {v6}, Landroid/media/MediaMetadataRetriever;-><init>()V

    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {v6, v0, v7}, Landroid/media/MediaMetadataRetriever;->setDataSource(Ljava/lang/String;Ljava/util/Map;)V

    const/16 v7, 0x9

    invoke-virtual {v6, v7}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v7

    const/16 v9, 0x14

    invoke-virtual {v6, v9}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    move-result-object v9

    iput-object v9, v4, LNz2;->k:Ljava/lang/String;

    const/16 v9, 0x13

    invoke-virtual {v6, v9}, Landroid/media/MediaMetadataRetriever;->extractMetadata(I)Ljava/lang/String;

    move-result-object v9

    iput-object v9, v4, LNz2;->l:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-virtual {v6}, Landroid/media/MediaMetadataRetriever;->release()V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_4

    :catch_0
    :goto_0
    :try_start_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    iput-wide v9, v4, LNz2;->i:J

    new-instance v6, Ljava/net/URL;

    invoke-direct {v6, v0}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v0

    move-object v6, v0

    check-cast v6, Ljava/net/HttpURLConnection;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {v6, v3}, Ljava/net/URLConnection;->setDoInput(Z)V

    invoke-virtual {v6, v2}, Ljava/net/URLConnection;->setDoOutput(Z)V

    const/16 v0, 0x1f40

    invoke-virtual {v6, v0}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v6, v0}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const-string v0, "GET"

    invoke-virtual {v6, v0}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    invoke-virtual {v6, v2}, Ljava/net/URLConnection;->setDefaultUseCaches(Z)V

    invoke-virtual {v6, v2}, Ljava/net/URLConnection;->setUseCaches(Z)V

    const-string v0, "Connection"

    const-string v1, "close"

    invoke-virtual {v6, v0, v1}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v6}, LSw2;->r(Ljava/net/HttpURLConnection;)V

    invoke-virtual {v6}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    invoke-virtual {v6}, Ljava/net/URLConnection;->getContentLength()I

    move-result v1

    int-to-double v9, v1

    long-to-double v7, v7

    const-wide/high16 v11, 0x3ff0000000000000L    # 1.0

    mul-double/2addr v7, v11

    div-double/2addr v9, v7

    iput-wide v9, v4, LNz2;->e:D

    const-wide/16 v7, 0x2

    long-to-double v7, v7

    mul-double/2addr v7, v9

    const-wide v9, 0x408f400000000000L    # 1000.0

    mul-double/2addr v7, v9

    iput-wide v7, v4, LNz2;->d:D

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iget-wide v9, v4, LNz2;->i:J

    sub-long/2addr v7, v9

    iput-wide v7, v4, LNz2;->q:J

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v7

    iput-wide v7, v4, LNz2;->c:J

    :goto_1
    invoke-virtual {v0, v5}, Ljava/io/InputStream;->read([B)I

    move-result v1

    const/4 v7, -0x1

    if-eq v1, v7, :cond_0

    iget-boolean v7, v4, LNz2;->g:Z

    if-eqz v7, :cond_0

    iget-wide v7, v4, LNz2;->b:J

    int-to-long v9, v1

    add-long/2addr v7, v9

    iput-wide v7, v4, LNz2;->b:J

    invoke-virtual {v4}, LNz2;->d()V

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v1, v6

    goto :goto_4

    :catch_1
    move-exception v0

    move-object v1, v6

    goto :goto_2

    :cond_0
    iget-wide v7, v4, LNz2;->b:J

    const-wide/16 v9, 0x8

    mul-long/2addr v7, v9

    long-to-double v7, v7

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    long-to-double v9, v9

    iget-wide v13, v4, LNz2;->c:J

    long-to-double v13, v13

    mul-double/2addr v13, v11

    sub-double/2addr v9, v13

    div-double/2addr v7, v9

    iput-wide v7, v4, LNz2;->n:D

    invoke-virtual {v0}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    invoke-virtual {v6}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_3

    :catch_2
    move-exception v0

    :goto_2
    :try_start_4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    iget-wide v7, v4, LNz2;->i:J

    sub-long/2addr v5, v7

    iput-wide v5, v4, LNz2;->s:J

    iput-boolean v2, v4, LNz2;->g:Z

    iget v2, v4, LNz2;->o:I

    add-int/2addr v2, v3

    iput v2, v4, LNz2;->o:I

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_1
    :goto_3
    return-void

    :goto_4
    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_2
    throw v0

    :pswitch_7
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ui/view/g;

    invoke-static {v0}, Lcom/vungle/ads/internal/ui/view/g;->a(Lcom/vungle/ads/internal/ui/view/g;)V

    return-void

    :pswitch_8
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/g;

    invoke-static {v0}, Lcom/applovin/impl/sdk/g;->a(Lcom/applovin/impl/sdk/g;)V

    return-void

    :pswitch_9
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, LBz2;

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_3

    iget-object v1, v0, LBz2;->D:Landroid/location/LocationManager;

    iget-object v2, v0, LBz2;->G:Lqz2;

    invoke-virtual {v1, v2}, Landroid/location/LocationManager;->registerGnssStatusCallback(Landroid/location/GnssStatus$Callback;)Z

    goto :goto_5

    :cond_3
    iget-object v1, v0, LBz2;->D:Landroid/location/LocationManager;

    iget-object v2, v0, LBz2;->F:Loz2;

    invoke-virtual {v1, v2}, Landroid/location/LocationManager;->addGpsStatusListener(Landroid/location/GpsStatus$Listener;)Z

    :goto_5
    iget-object v3, v0, LBz2;->D:Landroid/location/LocationManager;

    const/high16 v7, 0x3f800000    # 1.0f

    iget-object v8, v0, LBz2;->H:Luz2;

    const-string v4, "gps"

    const-wide/16 v5, 0x3e8

    invoke-virtual/range {v3 .. v8}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;)V

    return-void

    :pswitch_a
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/SharedPreferences$Editor;

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    return-void

    :pswitch_b
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/e1;

    invoke-virtual {v0}, Lcom/applovin/impl/w2;->notifyDataSetChanged()V

    return-void

    :pswitch_c
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/a;

    invoke-virtual {v0}, Lcom/applovin/impl/a;->b()V

    return-void

    :pswitch_d
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lsy2;

    :try_start_5
    const-string v0, "Sending result thread STARTED!"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    sget-object v3, Lsy2;->Y:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    if-eqz v3, :cond_4

    iget-object v2, v1, Lsy2;->h:Landroid/content/Context;

    iget-object v0, v1, Lsy2;->B:Landroid/util/SparseIntArray;

    invoke-virtual {v0}, Landroid/util/SparseIntArray;->clone()Landroid/util/SparseIntArray;

    move-result-object v4

    iget-object v5, v1, Lsy2;->C:Ljava/util/HashMap;

    iget-object v6, v1, Lsy2;->D:Ljava/util/HashMap;

    iget-object v7, v1, Lsy2;->E:Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;

    invoke-virtual/range {v1 .. v7}, Lsy2;->d(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Landroid/util/SparseIntArray;Ljava/util/HashMap;Ljava/util/HashMap;Lcom/speedchecker/android/sdk/Models/SignalStrengthValues;)V
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_6

    :catch_3
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_4
    :goto_6
    const-string v0, "Sending result thread FINISHED!"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :pswitch_e
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lwy2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "https:/"

    :try_start_6
    iget-wide v2, v0, Lwy2;->a:J

    const-wide/16 v4, -0x1

    cmp-long v2, v2, v4

    if-nez v2, :cond_5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, v0, Lwy2;->a:J
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5

    :cond_5
    :try_start_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    new-instance v4, Ljava/net/URL;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v0, Lwy2;->g:Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v4, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v1

    check-cast v1, Ljava/net/HttpURLConnection;

    const-string v4, "HEAD"

    invoke-virtual {v1, v4}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v1

    invoke-virtual {v1}, Ljava/io/InputStream;->close()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v4, v2

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    iput-object v1, v0, Lwy2;->h:Ljava/lang/Long;
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_4

    :catch_4
    :try_start_8
    iget-object v2, v0, Lwy2;->g:Ljava/lang/String;

    const/4 v12, 0x0

    const/4 v3, 0x0

    const/16 v4, 0xa

    const/16 v5, 0x61a8

    const/16 v6, 0x61a8

    const-wide v7, 0x407f400000000000L    # 500.0

    const/16 v9, 0x80

    const/16 v10, 0x2800

    const/4 v11, 0x0

    invoke-static/range {v2 .. v12}, LRx2;->r(Ljava/lang/String;Ljava/net/InetAddress;IIIDIIZZ)Lcom/speedchecker/android/sdk/Models/Probe/Ping;

    move-result-object v1

    iput-object v1, v0, Lwy2;->c:Lcom/speedchecker/android/sdk/Models/Probe/Ping;

    iget-object v2, v0, Lwy2;->g:Ljava/lang/String;

    iget-object v1, v0, Lwy2;->e:Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const/16 v5, 0x19

    const-wide v6, 0x3fc999999999999aL    # 0.2

    const/4 v4, 0x2

    invoke-static/range {v2 .. v7}, LRs2;->b(Ljava/lang/String;IIID)Lcom/speedchecker/android/sdk/Public/PingResult;

    move-result-object v1

    iput-object v1, v0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_5

    :catch_5
    return-void

    :pswitch_f
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/omsdk/c;

    invoke-static {v0}, Lcom/vungle/ads/internal/omsdk/c;->a(Lcom/vungle/ads/internal/omsdk/c;)V

    return-void

    :pswitch_10
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/network/b;

    invoke-static {v0}, Lcom/applovin/impl/sdk/network/b;->d(Lcom/applovin/impl/sdk/network/b;)V

    return-void

    :pswitch_11
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/vungle/ads/internal/ilrd/b;

    invoke-static {v0}, Lcom/vungle/ads/internal/ilrd/b;->a(Lcom/vungle/ads/internal/ilrd/b;)V

    return-void

    :pswitch_12
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lux2;

    :try_start_9
    invoke-static {}, LTz2;->b()LTz2;

    move-result-object v1

    invoke-virtual {v1}, LTz2;->g()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    iput-wide v3, v0, Lux2;->m:J

    :goto_7
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v1

    if-nez v1, :cond_f

    iget-boolean v1, v0, Lux2;->l:Z

    const-wide/16 v3, 0x32

    if-eqz v1, :cond_6

    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V

    goto :goto_7

    :catch_6
    move-exception v0

    goto/16 :goto_a

    :cond_6
    sget-object v1, Lux2;->o:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    sget-object v6, Lux2;->p:Ljava/util/HashMap;

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_8

    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    new-instance v8, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-direct {v8, v5}, Lcom/speedchecker/android/sdk/Models/Passive/PState;-><init>(Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-virtual {v6, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_8
    iget v7, v5, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    iget-object v7, v0, Lux2;->c:Landroid/content/Context;

    invoke-virtual {v6, v7}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->generateNewState(Landroid/content/Context;)V

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v7

    sget-object v8, Lux2;->o:Ljava/util/List;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v8}, Lbz2;->v(Ljava/util/List;)Z

    move-result v7

    if-eqz v7, :cond_9

    invoke-virtual {v0}, Lux2;->b()V

    :cond_9
    if-nez v7, :cond_a

    iget-object v7, v0, Lux2;->c:Landroid/content/Context;

    invoke-static {v7, v5, v6}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->isChanged(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/Passive/PState;Lcom/speedchecker/android/sdk/Models/Passive/PState;)Z

    move-result v5

    if-eqz v5, :cond_7

    :cond_a
    iget-object v1, v0, Lux2;->k:LRw2;

    iget-object v5, v0, Lux2;->e:Landroid/location/Location;

    filled-new-array {v6}, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    move-result-object v6

    invoke-virtual {v1, v5, v6}, LRw2;->a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {v0}, Lux2;->c()V

    :cond_b
    sget-object v1, Lux2;->o:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_8
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_d

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    sget-object v4, Lux2;->p:Ljava/util/HashMap;

    iget v5, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_c

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "MainHandlerThread::startWorkerThread():tempPState == null | subId: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_8

    :cond_c
    iget v5, v3, Lcom/speedchecker/android/sdk/Models/Passive/PState;->subscriptionId:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-virtual {v3, v4}, Lcom/speedchecker/android/sdk/Models/Passive/PState;->copy(Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    goto :goto_8

    :cond_d
    iget-object v1, v0, Lux2;->b:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_9
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LPw2;

    iget-object v4, v0, Lux2;->e:Landroid/location/Location;

    sget-object v5, Lux2;->o:Ljava/util/List;

    new-array v6, v2, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-interface {v5, v6}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [Lcom/speedchecker/android/sdk/Models/Passive/PState;

    invoke-interface {v3, v4, v5}, LPw2;->a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V

    goto :goto_9

    :cond_e
    const-wide/16 v3, 0x3e8

    invoke-static {v3, v4}, Ljava/lang/Thread;->sleep(J)V
    :try_end_9
    .catch Ljava/lang/InterruptedException; {:try_start_9 .. :try_end_9} :catch_7
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_6

    goto/16 :goto_7

    :goto_a
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :catch_7
    :cond_f
    return-void

    :pswitch_13
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/applovin/impl/sdk/b;

    invoke-static {v0}, Lcom/applovin/impl/sdk/b;->a(Lcom/applovin/impl/sdk/b;)V

    return-void

    :pswitch_14
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/lf;

    invoke-static {v0}, Lcom/ironsource/Xe;->d(Lcom/ironsource/lf;)V

    return-void

    :pswitch_15
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    invoke-static {v0}, Lcom/ironsource/Xe;->c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    :pswitch_16
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/Oe;

    invoke-static {v0}, Lcom/ironsource/Xe;->f(Lcom/ironsource/Oe;)V

    return-void

    :pswitch_17
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, LXu2;

    iget-object v1, v0, LXu2;->d:Lu42;

    new-instance v2, Lcl2;

    invoke-direct {v2, v0, v3}, Lcl2;-><init>(Ljava/lang/Object;I)V

    check-cast v1, LAK1;

    invoke-virtual {v1, v2}, LAK1;->p(Lt42;)Ljava/lang/Object;

    return-void

    :pswitch_18
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, LEI0;

    sget v1, LVr2;->r:I

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_19
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;

    iget-boolean v2, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->l:Z

    if-eqz v2, :cond_10

    goto :goto_b

    :cond_10
    iget-object v2, v0, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->c:Ljs2;

    if-eqz v2, :cond_11

    iget-wide v1, v2, Ljs2;->v:J

    const-string v3, "The page did not load within "

    const-string v4, "ms."

    invoke-static {v1, v2, v3, v4}, LMm1;->m(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "WEBVIEW_INITIAL_LOAD_TIMEOUT"

    invoke-virtual {v0, v2, v1}, Lcom/app/gamebooster/turbomodule/webview/WebViewActivity;->f(Ljava/lang/String;Ljava/lang/String;)V

    :goto_b
    return-void

    :cond_11
    const-string v0, "options"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    throw v1

    :pswitch_1a
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/We;

    invoke-static {v0}, Lcom/ironsource/We;->p(Lcom/ironsource/We;)V

    return-void

    :pswitch_1b
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, LrP1;

    invoke-virtual {v0}, LrP1;->invoke()Ljava/lang/Object;

    return-void

    :pswitch_1c
    iget-object v0, p0, LZn2;->b:Ljava/lang/Object;

    check-cast v0, LPQ1;

    invoke-virtual {v0}, LPQ1;->invoke()Ljava/lang/Object;

    return-void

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
