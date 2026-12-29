.class public final LsA2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LPw2;


# instance fields
.field public a:Landroid/content/Context;

.field public b:Landroid/location/Location;

.field public c:I

.field public volatile d:J

.field public e:Landroid/os/HandlerThread;


# virtual methods
.method public final varargs a(Landroid/location/Location;[Lcom/speedchecker/android/sdk/Models/Passive/PState;)V
    .locals 1

    .line 18
    iget-object p2, p0, LsA2;->e:Landroid/os/HandlerThread;

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Ljava/lang/Thread;->getState()Ljava/lang/Thread$State;

    move-result-object p2

    sget-object v0, Ljava/lang/Thread$State;->TERMINATED:Ljava/lang/Thread$State;

    if-ne p2, v0, :cond_1

    .line 19
    :cond_0
    new-instance p2, Landroid/os/HandlerThread;

    const-string v0, "Timer"

    invoke-direct {p2, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p2, p0, LsA2;->e:Landroid/os/HandlerThread;

    .line 20
    invoke-virtual {p2}, Ljava/lang/Thread;->start()V

    :cond_1
    if-eqz p1, :cond_2

    .line 21
    new-instance p2, Landroid/location/Location;

    invoke-direct {p2, p1}, Landroid/location/Location;-><init>(Landroid/location/Location;)V

    iput-object p2, p0, LsA2;->b:Landroid/location/Location;

    .line 22
    :cond_2
    new-instance p1, Landroid/os/Handler;

    iget-object p2, p0, LsA2;->e:Landroid/os/HandlerThread;

    invoke-virtual {p2}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-direct {p1, p2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance p2, LK82;

    const/16 v0, 0xd

    invoke-direct {p2, p0, v0}, LK82;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final a(Lorg/json/JSONObject;)V
    .locals 8

    .line 1
    invoke-virtual {p0}, LsA2;->a()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    const-string p1, "TimerModule::getJsonResult: INVALID result"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    .line 4
    :try_start_0
    iget v0, p0, LsA2;->c:I

    if-eqz v0, :cond_1

    .line 5
    const-string v1, "TotalCollectingTime"

    invoke-virtual {p1, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 6
    invoke-static {}, Lvy2;->b()Lvy2;

    move-result-object p1

    iget-object v0, p0, LsA2;->a:Landroid/content/Context;

    iget v1, p0, LsA2;->c:I

    .line 7
    const-string v2, "counter"

    .line 8
    invoke-virtual {p1, v0}, Lvy2;->d(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    .line 9
    :try_start_1
    invoke-virtual {v3, v2}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v4
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    .line 10
    :try_start_2
    invoke-static {v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    const-wide/16 v4, 0x0

    :goto_0
    int-to-long v6, v1

    add-long/2addr v4, v6

    .line 11
    :try_start_3
    invoke-virtual {v3, v2, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_1

    :catch_1
    move-exception v1

    .line 12
    :try_start_4
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    .line 13
    :goto_1
    invoke-virtual {p1, v0, v3}, Lvy2;->c(Landroid/content/Context;Lorg/json/JSONObject;)V

    .line 14
    invoke-virtual {p1, v0, v3}, Lvy2;->e(Landroid/content/Context;Lorg/json/JSONObject;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2

    goto :goto_2

    :catch_2
    move-exception p1

    .line 15
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1
    :goto_2
    const-wide/16 v0, -0x1

    .line 16
    iput-wide v0, p0, LsA2;->d:J

    return-void
.end method

.method public final a()Z
    .locals 1

    .line 17
    iget v0, p0, LsA2;->c:I

    if-lez v0, :cond_0

    iget-object v0, p0, LsA2;->b:Landroid/location/Location;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final b()Ljava/lang/String;
    .locals 1

    const-string v0, "Timer"

    return-object v0
.end method

.method public final c()V
    .locals 1

    iget-object v0, p0, LsA2;->e:Landroid/os/HandlerThread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    :cond_0
    return-void
.end method

.method public final d()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LsA2;->c:I

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LsA2;->d:J

    return-void
.end method
