.class public final Lwy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPw2;


# instance fields
.field public volatile a:J

.field public b:Lcom/speedchecker/android/sdk/Public/PingResult;

.field public c:Lcom/speedchecker/android/sdk/Models/Probe/Ping;

.field public d:Landroid/os/HandlerThread;

.field public e:Ljava/lang/Integer;

.field public f:Ljava/lang/Long;

.field public g:Ljava/lang/String;

.field public h:Ljava/lang/Long;


# virtual methods
.method public final varargs a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 4

    .line 22
    iget-wide v0, p0, Lwy2;->a:J

    const-wide/16 v2, 0x0

    cmp-long p2, v0, v2

    if-lez p2, :cond_0

    goto :goto_0

    .line 23
    :cond_0
    iget-object p2, p0, Lwy2;->d:Landroid/os/HandlerThread;

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object p2

    sget-object v0, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne p2, v0, :cond_2

    .line 24
    :cond_1
    new-instance p2, Landroid/os/HandlerThread;

    const-string v0, "ICMPPingBlock"

    invoke-direct {p2, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, Lwy2;->d:Landroid/os/HandlerThread;

    .line 25
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    :cond_2
    if-eqz p1, :cond_3

    .line 26
    new-instance p2, Landroid/location/Location;

    invoke-direct {p2, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    .line 27
    :cond_3
    :try_start_0
    new-instance p1, Landroid/os/Handler;

    iget-object p2, p0, Lwy2;->d:Landroid/os/HandlerThread;

    invoke-virtual {p2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p2, LZn2;

    const/16 v0, 0xe

    invoke-direct {p2, p0, v0}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :goto_0
    return-void
.end method

.method public final a(Lorg/json/JSONObject;)V
    .locals 5

    .line 1
    invoke-virtual {p0}, Lwy2;->a()Z

    move-result v0

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 3
    :try_start_0
    const-string v0, "PingSamples"

    iget-object v1, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 4
    const-string v0, "Ping"

    iget-object v1, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    iget v1, v1, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    float-to-double v1, v1

    invoke-virtual {p1, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 5
    const-string v0, "Jitter"

    iget-object v1, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    invoke-static {v1}, LSw2;->c(Ljava/util/List;)I

    move-result v1

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 6
    const-string v0, "Domain"

    iget-object v1, p0, Lwy2;->g:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 7
    const-string v0, "PacketDiscard"

    iget-object v1, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Public/PingResult;->getPacketDiscard()D

    move-result-wide v1

    invoke-virtual {p1, v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 8
    const-string v0, "OutOfOrderCount"

    iget-object v1, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    iget v1, v1, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsOutOfOrder:I

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 9
    const-string v0, "PacketLoss"

    iget-object v1, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Public/PingResult;->getPacketLoss()I

    move-result v1

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 10
    iget-object v0, p0, Lwy2;->c:Lcom/speedchecker/android/sdk/Models/Probe/Ping;

    if-eqz v0, :cond_1

    .line 11
    iget-wide v0, v0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->MinPing:D

    const-wide/16 v2, 0x0

    cmpl-double v2, v0, v2

    if-lez v2, :cond_1

    iget-object v2, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    iget v2, v2, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    const/4 v3, 0x0

    cmpl-float v3, v2, v3

    if-lez v3, :cond_1

    float-to-double v2, v2

    cmpl-double v4, v0, v2

    if-lez v4, :cond_1

    sub-double/2addr v0, v2

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    .line 12
    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->max(DD)D

    move-result-wide v0

    const-wide v2, 0x41a3880000000000L    # 1.6384E8

    div-double/2addr v2, v0

    const-wide v0, 0x412e848000000000L    # 1000000.0

    div-double/2addr v2, v0

    .line 13
    const-string v0, "PingBandwidth"

    invoke-virtual {p1, v0, v2, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    .line 14
    const-string v0, "PingSamplesLarge"

    iget-object v1, p0, Lwy2;->c:Lcom/speedchecker/android/sdk/Models/Probe/Ping;

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->PingTimes:Ljava/util/List;

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    .line 15
    :cond_1
    :goto_0
    iget-object v0, p0, Lwy2;->h:Ljava/lang/Long;

    if-eqz v0, :cond_2

    .line 16
    const-string v1, "TTFB"

    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    .line 17
    :goto_1
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2
    :goto_2
    const/4 p1, 0x0

    .line 18
    iput-object p1, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    .line 19
    iput-object p1, p0, Lwy2;->c:Lcom/speedchecker/android/sdk/Models/Probe/Ping;

    .line 20
    iput-object p1, p0, Lwy2;->h:Ljava/lang/Long;

    return-void
.end method

.method public final a()Z
    .locals 3

    .line 21
    iget-object v0, p0, Lwy2;->b:Lcom/speedchecker/android/sdk/Public/PingResult;

    if-eqz v0, :cond_0

    iget v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    const/4 v2, 0x0

    cmpl-float v2, v1, v2

    if-lez v2, :cond_0

    const v2, 0x461c4000    # 10000.0f

    cmpg-float v1, v1, v2

    if-gez v1, :cond_0

    iget v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    iget v0, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    if-gt v1, v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    const-string v0, "ICMPPingBlock"

    return-object v0
.end method

.method public final c()V
    .locals 1

    iget-object v0, p0, Lwy2;->d:Landroid/os/HandlerThread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_0
    return-void
.end method

.method public final d()V
    .locals 4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, Lwy2;->a:J

    sub-long/2addr v0, v2

    iget-object v2, p0, Lwy2;->f:Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    cmp-long v0, v0, v2

    if-lez v0, :cond_0

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lwy2;->a:J

    :cond_0
    return-void
.end method
