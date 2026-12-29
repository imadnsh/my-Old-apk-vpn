.class public final Lrx2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public a:Landroid/content/Context;

.field public b:LL6;

.field public c:Ljava/lang/Thread;

.field public volatile d:Z

.field public e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

.field public f:Ljava/util/ArrayList;

.field public g:Ljava/util/ArrayList;

.field public h:Ljava/util/ArrayList;

.field public i:Ljava/util/ArrayList;

.field public j:Ljava/util/ArrayList;

.field public k:Ljava/util/ArrayList;

.field public l:Ljava/lang/Thread;

.field public m:Ljava/lang/Thread;

.field public n:Ljava/lang/Thread;

.field public o:Z

.field public p:Z

.field public q:Z

.field public r:D

.field public s:I

.field public t:F

.field public u:Lcom/speedchecker/android/sdk/Public/WifiSpeedTestListener;

.field public v:Z

.field public w:Z

.field public x:Z


# direct methods
.method public static a(DD)D
    .locals 3

    const-wide/16 v0, 0x0

    cmpl-double v0, p0, v0

    if-lez v0, :cond_1

    const-wide v0, 0x3ff199999999999aL    # 1.1

    mul-double/2addr v0, p0

    cmpl-double v2, p2, v0

    if-lez v2, :cond_0

    return-wide v0

    :cond_0
    const-wide v0, 0x3feccccccccccccdL    # 0.9

    mul-double/2addr p0, v0

    cmpg-double v0, p2, p0

    if-gez v0, :cond_1

    return-wide p0

    :cond_1
    return-wide p2
.end method

.method public static e(Landroid/content/Context;Lorg/json/JSONObject;I)V
    .locals 12

    const-string v0, ":"

    const-string v1, "! WifiSpeedTest::sendToLogW:BACKUP! -> "

    const-string v2, "WifiSpeedTest:sendToLogW:Retry:"

    const-string v3, "WifiSpeedTest:sendToLogW:Response:"

    const-string v4, "/logw"

    const-string v5, "WifiSpeedTest:sendToLogW: URL -> "

    const/4 v6, 0x1

    const/4 v7, -0x1

    const/4 v8, 0x0

    :try_start_0
    const-string v9, "Retry"

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {p1, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {p1}, LSw2;->l(Lorg/json/JSONObject;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v9

    iget-object v9, v9, Lxw2;->p:Ljava/lang/String;

    invoke-static {p0}, Lwx2;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_0

    move-object v9, v10

    :cond_0
    const-string v10, "probeapilogger.speedcheckerapi.com"

    invoke-virtual {v9, v10}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v10

    iget-boolean v10, v10, Lxw2;->k:Z

    if-nez v10, :cond_1

    const-string v3, "WifiSpeedTest::sendToLogW - permission denied"

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception p0

    goto/16 :goto_4

    :catch_0
    move-exception v3

    move-object v4, v8

    goto/16 :goto_1

    :cond_1
    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v5, Ljava/net/URL;

    invoke-virtual {v9, v4}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v5, v4}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v4

    check-cast v4, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    const-string v5, "POST"

    invoke-virtual {v4, v5}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const-string v5, "Content-Type"

    const-string v9, "application/json"

    invoke-virtual {v4, v5, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Ljava/net/HttpURLConnection;->setChunkedStreamingMode(I)V

    invoke-virtual {v4, v6}, Ljava/net/URLConnection;->setDoOutput(Z)V

    invoke-virtual {v4, v6}, Ljava/net/URLConnection;->setDoInput(Z)V

    const/16 v5, 0x1388

    invoke-virtual {v4, v5}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v4, v5}, Ljava/net/URLConnection;->setReadTimeout(I)V

    new-instance v5, Ljava/io/DataOutputStream;

    invoke-virtual {v4}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v9

    invoke-direct {v5, v9}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v9

    const-string v10, "\\\\u"

    const-string v11, "\\u"

    invoke-virtual {v9, v10, v11}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/io/DataOutputStream;->flush()V

    invoke-virtual {v5}, Ljava/io/OutputStream;->close()V

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v7

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->getResponseMessage()Ljava/lang/String;

    move-result-object v5

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_0
    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_2

    :catchall_1
    move-exception p0

    move-object v8, v4

    goto/16 :goto_4

    :catch_1
    move-exception v3

    :goto_1
    :try_start_2
    const-string v5, "WifiSpeedTest:sendToLogW: %d"

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    filled-new-array {v9}, [Ljava/lang/Object;

    move-result-object v9

    invoke-static {v3, v5, v9}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz v4, :cond_2

    goto :goto_0

    :cond_2
    :goto_2
    const/16 v3, 0xc8

    if-ne v7, v3, :cond_3

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v4

    sget-object v5, LLz2;->m:LLz2;

    invoke-virtual {v4, p0, v5, v8}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    :cond_3
    const/4 v4, 0x3

    if-eq v7, v3, :cond_4

    if-ge p2, v4, :cond_4

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    add-int/2addr p2, v6

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {p0, p1, p2}, Lrx2;->e(Landroid/content/Context;Lorg/json/JSONObject;I)V

    goto :goto_3

    :cond_4
    if-eq v7, v3, :cond_5

    if-ne p2, v4, :cond_5

    :try_start_3
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string p2, "Backup"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-virtual {p1, p2, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    new-instance p2, LGw2;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p2, LGw2;->b:J

    const-string v0, "logW"

    iput-object v0, p2, LGw2;->c:Ljava/lang/String;

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p2, LGw2;->d:Ljava/lang/String;

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object p1

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object p1

    filled-new-array {p2}, [LGw2;

    move-result-object p2

    invoke-virtual {p1, p2}, LXx2;->n([LGw2;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object p1

    sget-object p2, LLz2;->n:LLz2;

    invoke-virtual {p1, p0, p2, v8}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_3

    :catch_2
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_5
    :goto_3
    return-void

    :goto_4
    if-eqz v8, :cond_6

    invoke-virtual {v8}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_6
    throw p0
.end method

.method public static f(Landroid/content/Context;Ljava/lang/String;)Z
    .locals 7

    const-string v0, "WifiSpeedTest:sendBackupToLogW:Response:"

    const-string v1, "/logw"

    const-string v2, "WifiSpeedTest:sendBackupToLogW: URL -> "

    const-string v3, "WifiSpeedTest:sendBackupToLogW - START"

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v3, 0x0

    const/4 v4, 0x0

    :try_start_0
    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object v5

    iget-object v5, v5, Lxw2;->p:Ljava/lang/String;

    invoke-static {p0}, Lwx2;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_0

    move-object v5, v6

    :cond_0
    const-string v6, "probeapilogger.speedcheckerapi.com"

    invoke-virtual {v5, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-static {p0}, Ldr2;->a(Landroid/content/Context;)Lxw2;

    move-result-object p0

    iget-boolean p0, p0, Lxw2;->k:Z

    if-nez p0, :cond_1

    const-string p0, "WifiSpeedTest::sendBackupToLogW - permission denied"

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return v3

    :catchall_0
    move-exception p0

    goto/16 :goto_1

    :catch_0
    move-exception p0

    goto/16 :goto_0

    :cond_1
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance p0, Ljava/net/URL;

    invoke-virtual {v5, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p0

    check-cast p0, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    const-string v1, "POST"

    invoke-virtual {p0, v1}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const-string v1, "Content-Type"

    const-string v2, "application/json"

    invoke-virtual {p0, v1, v2}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v3}, Ljava/net/HttpURLConnection;->setChunkedStreamingMode(I)V

    const/4 v1, 0x1

    invoke-virtual {p0, v1}, Ljava/net/URLConnection;->setDoOutput(Z)V

    invoke-virtual {p0, v1}, Ljava/net/URLConnection;->setDoInput(Z)V

    const/16 v2, 0x2710

    invoke-virtual {p0, v2}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {p0, v2}, Ljava/net/URLConnection;->setReadTimeout(I)V

    new-instance v2, Ljava/io/DataOutputStream;

    invoke-virtual {p0}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v4

    invoke-direct {v2, v4}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V

    const-string v4, "\\\\u"

    const-string v5, "\\u"

    invoke-virtual {p1, v4, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, p1}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/io/DataOutputStream;->flush()V

    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V

    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/16 v0, 0xc8

    if-ne p1, v0, :cond_2

    move v3, v1

    :cond_2
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->disconnect()V

    return v3

    :catchall_1
    move-exception p1

    move-object v4, p0

    move-object p0, p1

    goto :goto_1

    :catch_1
    move-exception p1

    move-object v4, p0

    move-object p0, p1

    :goto_0
    :try_start_2
    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v4, :cond_3

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_3
    return v3

    :goto_1
    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_4
    throw p0
.end method


# virtual methods
.method public final b(ILjava/lang/Object;)V
    .locals 1

    new-instance v0, Landroid/os/Message;

    invoke-direct {v0}, Landroid/os/Message;-><init>()V

    iput p1, v0, Landroid/os/Message;->what:I

    iput-object p2, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    iget-object p1, p0, Lrx2;->b:LL6;

    if-eqz p1, :cond_0

    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    :cond_0
    return-void
.end method

.method public final c(Landroid/content/Context;)V
    .locals 4

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lrx2;->a:Landroid/content/Context;

    new-instance p1, LL6;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v0

    const/4 v1, 0x6

    invoke-direct {p1, p0, v0, v1}, LL6;-><init>(Ljava/lang/Object;Landroid/os/Looper;I)V

    iput-object p1, p0, Lrx2;->b:LL6;

    iget-object p1, p0, Lrx2;->c:Ljava/lang/Thread;

    if-eqz p1, :cond_0

    const-string p1, "startAsync:testThread != null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_0
    const/4 p1, 0x0

    iput-boolean p1, p0, Lrx2;->d:Z

    sget-object p1, Lsy2;->Y:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    iput-object p1, p0, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    if-eqz p1, :cond_1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-object p1, p0, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDate()Ljava/util/Date;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v2

    sub-long/2addr v0, v2

    const-wide/16 v2, 0x1388

    cmp-long p1, v0, v2

    if-gez p1, :cond_1

    iget-object p1, p0, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadSpeed()Ljava/lang/Float;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget-object v0, p0, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadSpeed()Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    invoke-static {p1, v0}, Ljava/lang/Math;->max(FF)F

    move-result p1

    float-to-double v0, p1

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    double-to-float p1, v0

    iput p1, p0, Lrx2;->t:F

    :cond_1
    new-instance p1, Ljava/lang/Thread;

    invoke-direct {p1, p0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object p1, p0, Lrx2;->c:Ljava/lang/Thread;

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final d(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;)V
    .locals 28

    move-object/from16 v2, p1

    const-string v3, "|ERROR="

    const-string v4, ":"

    const-string v5, ""

    const-string v0, "WifiSpeedTest:prepareDataForLogW - START"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v6, Lorg/json/JSONObject;

    invoke-direct {v6}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->d()I

    move-result v9

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    const-string v8, "LOCATION_HELPER_MAX_VALID_ACCURACY"

    iget-object v0, v0, LDz2;->b:Landroid/content/Context;

    invoke-static {v0}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const/16 v10, 0x1f4

    invoke-interface {v0, v8, v10}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v10

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    const-string v8, "LOCATION_HELPER_TIMEOUT"

    const-wide/16 v11, 0x2710

    invoke-virtual {v0, v8, v11, v12}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v13

    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    const-string v8, "LOCATION_HELPER_VALID_TIME_MS"

    const-wide/16 v11, 0x3a98

    invoke-virtual {v0, v8, v11, v12}, LDz2;->f(Ljava/lang/String;J)J

    move-result-wide v11

    invoke-static {v2}, LSx2;->e(Landroid/content/Context;)LSx2;

    move-result-object v8

    move-wide v15, v13

    move-wide v13, v11

    move-wide v11, v15

    const-wide/16 v15, 0x2710

    invoke-virtual/range {v8 .. v14}, LSx2;->c(IIJJ)Landroid/location/Location;

    move-result-object v8

    invoke-static {}, LSw2;->y()Ljava/lang/String;

    move-result-object v9

    invoke-static {v2, v8}, LUr2;->f(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v10

    invoke-static {v2, v8}, LUr2;->c(Landroid/content/Context;Landroid/location/Location;)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    const-string v12, "wifi"

    invoke-virtual {v0, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v12, v0

    check-cast v12, Landroid/net/wifi/WifiManager;

    invoke-virtual {v12}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v0

    invoke-virtual {v12}, Landroid/net/wifi/WifiManager;->getDhcpInfo()Landroid/net/DhcpInfo;

    move-result-object v13

    iget v13, v13, Landroid/net/DhcpInfo;->gateway:I

    invoke-static {v13}, Landroid/text/format/Formatter;->formatIpAddress(I)Ljava/lang/String;

    move-result-object v17

    invoke-static/range {v17 .. v17}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object v18

    const/16 v26, 0x1

    const/16 v27, 0x0

    const/16 v19, 0x3

    const/16 v20, 0x1388

    const/16 v21, 0x1388

    const-wide v22, 0x4072c00000000000L    # 300.0

    const/16 v24, 0x80

    const/16 v25, 0x38

    invoke-static/range {v17 .. v27}, LRx2;->r(Ljava/lang/String;Ljava/net/InetAddress;IIIDIIZZ)Lcom/speedchecker/android/sdk/Models/Probe/Ping;

    move-result-object v13

    iget-object v14, v13, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Times:Ljava/util/List;

    invoke-virtual {v14}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v14

    move-wide/from16 v17, v15

    const-string v15, "["

    invoke-virtual {v14, v15, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v14

    const-string v15, "]"

    invoke-virtual {v14, v15, v5}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v14

    const-string v15, ", "

    const/16 v16, 0x0

    const-string v7, ","

    invoke-virtual {v14, v15, v7}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getSSID()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LY51;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LSw2;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    invoke-static {v2}, LRx2;->b(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v19, v8

    const/4 v8, 0x1

    new-array v0, v8, [Z

    aput-boolean v16, v0, v16

    move/from16 v20, v8

    new-instance v8, Ldx2;

    move-object/from16 v21, v12

    move/from16 v12, v16

    invoke-direct {v8, v0, v12}, Ldx2;-><init>([ZI)V

    new-instance v12, Landroid/content/IntentFilter;

    move-object/from16 v22, v0

    const-string v0, "android.net.wifi.SCAN_RESULTS"

    invoke-direct {v12, v0}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const/4 v0, 0x2

    invoke-virtual {v2, v8, v12, v0}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;I)Landroid/content/Intent;

    invoke-virtual/range {v21 .. v21}, Landroid/net/wifi/WifiManager;->startScan()Z

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v23

    add-long v23, v23, v17

    :goto_0
    const/16 v16, 0x0

    aget-boolean v0, v22, v16

    if-nez v0, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v17

    cmp-long v0, v17, v23

    if-gez v0, :cond_0

    const-wide/16 v17, 0x3e8

    invoke-static/range {v17 .. v18}, LSw2;->m(J)V

    const-string v0, "WifiSpeedTest::Scanning Wifi networks..."

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    move-object/from16 v3, p0

    :goto_1
    move-object v1, v0

    goto/16 :goto_1a

    :cond_0
    :try_start_1
    invoke-virtual {v2, v8}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_1
    move-exception v0

    :try_start_2
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual/range {v21 .. v21}, Landroid/net/wifi/WifiManager;->getScanResults()Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :goto_3
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_1

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/net/wifi/ScanResult;

    move-object/from16 v17, v8

    iget-object v8, v12, Landroid/net/wifi/ScanResult;->BSSID:Ljava/lang/String;

    invoke-virtual {v0, v8, v12}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v8, v17

    goto :goto_3

    :cond_1
    invoke-virtual/range {v21 .. v21}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v8

    invoke-virtual {v8}, Landroid/net/wifi/WifiInfo;->getBSSID()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, LY51;->d(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v0, v8}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_2

    const-string v0, "@ wifiNetworkList does not contain our BSSID"

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-void

    :cond_2
    invoke-virtual {v0, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Landroid/net/wifi/ScanResult;

    invoke-virtual {v0, v8}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v12}, LY51;->c(Landroid/net/wifi/ScanResult;)I

    move-result v8

    move-object/from16 v17, v0

    invoke-static {v12}, LY51;->g(Landroid/net/wifi/ScanResult;)I

    move-result v0

    invoke-virtual/range {v21 .. v21}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v18

    invoke-virtual/range {v18 .. v18}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v1

    move/from16 v18, v1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v8, v12, Landroid/net/wifi/ScanResult;->capabilities:Ljava/lang/String;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-virtual/range {v17 .. v17}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v12

    invoke-interface {v12}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v12

    :goto_4
    invoke-interface {v12}, Ljava/util/Iterator;->hasNext()Z

    move-result v17

    if-eqz v17, :cond_4

    invoke-interface {v12}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v17

    check-cast v17, Landroid/net/wifi/ScanResult;

    move-object/from16 v21, v12

    invoke-static/range {v17 .. v17}, LY51;->c(Landroid/net/wifi/ScanResult;)I

    move-result v12

    move-object/from16 v22, v1

    invoke-static/range {v17 .. v17}, LY51;->g(Landroid/net/wifi/ScanResult;)I

    move-result v1

    move-object/from16 v17, v8

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_3

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    add-int/lit8 v8, v8, 0x1

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v0, v1, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_3
    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v0, v1, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_5
    move-object/from16 v8, v17

    move-object/from16 v12, v21

    move-object/from16 v1, v22

    goto :goto_4

    :cond_4
    move-object/from16 v22, v1

    move-object/from16 v17, v8

    invoke-virtual {v0}, Ljava/util/HashMap;->keySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object v8, v5

    :goto_6
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    move-object/from16 v21, v1

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v8, ";"

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    move-object/from16 v1, v21

    goto :goto_6

    :cond_5
    invoke-virtual {v8}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    invoke-virtual {v8}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    const/4 v12, 0x0

    invoke-virtual {v8, v12, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    :cond_6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget v1, v13, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Received:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, v13, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Sent:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    :try_start_3
    new-instance v0, LoA2;

    invoke-direct {v0, v2}, LoA2;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    const-wide/16 v12, 0xfa0

    invoke-static {v12, v13}, Ljava/lang/Thread;->sleep(J)V

    invoke-virtual {v0}, LoA2;->b()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/String;->isEmpty()Z

    move-result v12

    if-nez v12, :cond_7

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, LoA2;->b()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_a

    :catchall_0
    move-exception v0

    move-object v12, v5

    :goto_7
    const/4 v13, 0x0

    :goto_8
    const/16 v21, 0x0

    :goto_9
    const/16 v23, 0x0

    goto :goto_c

    :cond_7
    move-object v12, v5

    :goto_a
    :try_start_4
    iget-object v13, v0, LoA2;->a:Ljava/util/HashSet;

    invoke-virtual {v13}, Ljava/util/HashSet;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_9

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, "|ERROR=Devices not found"

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    :cond_8
    const/4 v0, 0x0

    const/4 v4, 0x0

    const/16 v21, 0x0

    const/16 v23, 0x0

    goto :goto_b

    :catchall_1
    move-exception v0

    goto :goto_7

    :cond_9
    invoke-virtual {v0, v2}, LoA2;->a(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Models/UPnPDevice;

    move-result-object v0

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/UPnPDevice;->getFriendlyName()Ljava/lang/String;

    move-result-object v13
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :try_start_5
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/UPnPDevice;->getModelName()Ljava/lang/String;

    move-result-object v21
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    :try_start_6
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/UPnPDevice;->getModelNumber()Ljava/lang/String;

    move-result-object v23
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :try_start_7
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/UPnPDevice;->getManufacturer()Ljava/lang/String;

    move-result-object v4
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    move-object v0, v4

    move-object v4, v13

    goto :goto_b

    :catchall_2
    move-exception v0

    goto :goto_c

    :catchall_3
    move-exception v0

    goto :goto_9

    :catchall_4
    move-exception v0

    goto :goto_8

    :goto_b
    move-object/from16 v3, v21

    move-object/from16 v13, v23

    goto :goto_d

    :goto_c
    :try_start_8
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    move-object v4, v13

    const/4 v0, 0x0

    goto :goto_b

    :goto_d
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v21

    invoke-virtual/range {v21 .. v21}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v21, v8

    invoke-static {v2}, Lbz2;->x(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v8

    move-object/from16 v23, v12

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    invoke-static {v2, v8}, LSw2;->E(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v2}, LSw2;->Q(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object v24

    if-eqz v24, :cond_a

    move-object/from16 v25, v12

    const-string v12, "Charging"

    move-object/from16 v26, v8

    invoke-virtual/range {v24 .. v24}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    invoke-virtual {v6, v12, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    goto :goto_e

    :cond_a
    move-object/from16 v26, v8

    move-object/from16 v25, v12

    :goto_e
    if-eqz v19, :cond_b

    const-string v8, "Lat"

    move-object/from16 v24, v13

    invoke-virtual/range {v19 .. v19}, Landroid/location/Location;->getLatitude()D

    move-result-wide v12

    invoke-virtual {v6, v8, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v8, "Lon"

    invoke-virtual/range {v19 .. v19}, Landroid/location/Location;->getLongitude()D

    move-result-wide v12

    invoke-virtual {v6, v8, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v8, "Acc"

    invoke-virtual/range {v19 .. v19}, Landroid/location/Location;->getAccuracy()F

    move-result v12

    float-to-double v12, v12

    invoke-virtual {v6, v8, v12, v13}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    const-string v8, "Provider"

    invoke-virtual/range {v19 .. v19}, Landroid/location/Location;->getProvider()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v6, v8, v12}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_f

    :cond_b
    move-object/from16 v24, v13

    :goto_f
    if-eqz v10, :cond_c

    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_c

    const-string v8, "CountryCode"

    invoke-virtual {v6, v8, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_c
    if-eqz v11, :cond_d

    invoke-virtual {v11}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_d

    const-string v8, "CityName"

    invoke-virtual {v6, v8, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_d
    if-eqz v9, :cond_e

    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_e

    const-string v8, "OS"

    invoke-virtual {v6, v8, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_e
    invoke-virtual {v15}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_f

    const-string v8, "BSSID"

    invoke-virtual {v6, v8, v15}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_f
    if-eqz v14, :cond_10

    invoke-virtual {v14}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_10

    const-string v8, "SSID"

    invoke-virtual {v6, v8, v14}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_10
    if-eqz v1, :cond_11

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_11

    const-string v8, "Packets"

    invoke-virtual {v6, v8, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_11
    if-eqz v7, :cond_12

    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_12

    const-string v1, "Pings"

    invoke-virtual {v6, v1, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_12
    if-eqz v4, :cond_13

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_13

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "|FriendlyName="

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_10

    :cond_13
    move-object v1, v5

    :goto_10
    if-eqz v0, :cond_14

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_14

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "|Manufacturer="

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :cond_14
    if-eqz v3, :cond_15

    invoke-virtual {v3}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_15

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "|ModelName="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :cond_15
    if-eqz v24, :cond_16

    invoke-virtual/range {v24 .. v24}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_16

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "|ModelNumber="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v1, v24

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :cond_16
    if-eqz v23, :cond_17

    invoke-virtual/range {v23 .. v23}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_17

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v12, v23

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :cond_17
    if-eqz v1, :cond_18

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_18

    const-string v0, "Router"

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_18
    if-eqz v21, :cond_19

    invoke-virtual/range {v21 .. v21}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_19

    const-string v0, "NeighbourWifis"

    move-object/from16 v8, v21

    invoke-virtual {v6, v0, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_19
    if-eqz v17, :cond_1a

    invoke-virtual/range {v17 .. v17}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1a

    const-string v0, "UserNetworkAuth"

    move-object/from16 v1, v17

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1a
    if-eqz v22, :cond_1b

    invoke-virtual/range {v22 .. v22}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1b

    const-string v0, "UserNetworkStr"

    move-object/from16 v1, v22

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1b
    const-string v0, "WifiSignalLevel"

    move/from16 v1, v18

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v0, "LinkSpeed"

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getLinkSpeed()D

    move-result-wide v3

    invoke-virtual {v6, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;D)Lorg/json/JSONObject;

    invoke-static {v2, v10}, LSy2;->b(Landroid/content/Context;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1c

    const-string v0, "NONE"

    goto :goto_11

    :cond_1c
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v0

    invoke-virtual {v0}, LDz2;->y()Ljava/lang/String;

    move-result-object v0

    :goto_11
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "frequency="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getFrequency()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "|signalStrength="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getSignalStrength()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "|routerLatency="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getRouterLatency()I

    move-result v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, "|transferredMb="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getTransferredMb()D

    move-result-wide v3

    const/4 v7, 0x5

    invoke-static {v7, v3, v4}, LSw2;->a(ID)D

    move-result-wide v3

    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v3, "|speed="

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getSpeed()D

    move-result-wide v3

    invoke-static {v7, v3, v4}, LSw2;->a(ID)D

    move-result-wide v3

    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getWifiSamples()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move-object v4, v5

    :goto_12
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v7
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_0

    const-string v8, "|"

    if-eqz v7, :cond_1d

    :try_start_9
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Long;

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v9, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    goto :goto_12

    :cond_1d
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getLinkSpeedSamples()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move-object v7, v5

    :goto_13
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_1e

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Double;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    goto :goto_13

    :cond_1e
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getPingToRouterSamples()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move-object v9, v5

    :goto_14
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Double;

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v9

    goto :goto_14

    :cond_1f
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getRSSISamples()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move-object v10, v5

    :goto_15
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v11

    if-eqz v11, :cond_20

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    goto :goto_15

    :cond_20
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getSignalLevelSamples()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    move-object v11, v5

    :goto_16
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_21

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Integer;

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    goto :goto_16

    :cond_21
    invoke-virtual/range {p2 .. p2}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->getProcWifiSamples()Ljava/util/ArrayList;

    move-result-object v3

    invoke-virtual {v3}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_17
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v12

    if-eqz v12, :cond_22

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Long;

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    goto :goto_17

    :cond_22
    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_23

    const-string v3, "WifiSamples2"

    invoke-virtual {v6, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_23
    invoke-virtual {v5}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_24

    const-string v3, "ProcWifiSamples2"

    invoke-virtual {v6, v3, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_24
    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_25

    const-string v3, "LinkSpeedSamples"

    invoke-virtual {v6, v3, v7}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_25
    invoke-virtual {v9}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_26

    const-string v3, "PingSamples"

    invoke-virtual {v6, v3, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_26
    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_27

    const-string v3, "RSSISamples"

    invoke-virtual {v6, v3, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_27
    invoke-virtual {v11}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_28

    const-string v3, "RSSISamplesLevels"

    invoke-virtual {v6, v3, v11}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_0

    :cond_28
    move-object/from16 v3, p0

    :try_start_a
    iget-boolean v4, v3, Lrx2;->v:Z

    if-eqz v4, :cond_29

    const-string v4, "isUnstableWifi"

    move/from16 v5, v20

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    goto :goto_18

    :catch_2
    move-exception v0

    goto/16 :goto_1

    :cond_29
    :goto_18
    iget-boolean v4, v3, Lrx2;->x:Z

    if-eqz v4, :cond_2a

    const-string v4, "isSlowWifi"

    const/4 v5, 0x1

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_2a
    iget-boolean v4, v3, Lrx2;->w:Z

    if-eqz v4, :cond_2b

    const-string v4, "isCongestedWifi"

    const/4 v5, 0x1

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    :cond_2b
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->t()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2c

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_2c

    const-string v5, "CustomerTag"

    invoke-virtual {v6, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2c
    invoke-static {v2}, LDz2;->h(Landroid/content/Context;)LDz2;

    move-result-object v4

    invoke-virtual {v4}, LDz2;->w()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2d

    invoke-virtual {v4}, Ljava/lang/String;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_2d

    const-string v5, "CustomerID"

    invoke-virtual {v6, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2d
    invoke-static {v2}, Lbz2;->C(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v4

    if-eqz v4, :cond_2e

    invoke-virtual {v4}, Lorg/json/JSONObject;->length()I

    move-result v5

    if-lez v5, :cond_2e

    const-string v5, "Subscriptions"

    invoke-virtual {v6, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_2e
    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->y()Ljava/lang/Integer;

    move-result-object v4

    const-string v5, "DefaultSubId"

    invoke-virtual {v6, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lbz2;->B()Ljava/lang/Integer;

    move-result-object v4

    const-string v5, "DefaultDataSubId"

    invoke-virtual {v6, v5, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "Timestamp"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    invoke-virtual {v6, v4, v9, v10}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v4, "Brand"

    sget-object v5, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "Device"

    sget-object v5, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "Hardware"

    sget-object v5, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "BuildId"

    sget-object v5, Landroid/os/Build;->ID:Ljava/lang/String;

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "Manufacturer"

    sget-object v5, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "Model"

    sget-object v5, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "ActiveConnection"

    move-object/from16 v5, v26

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "PackageName"

    move-object/from16 v5, v25

    invoke-virtual {v6, v4, v5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v4, "TestResult"

    invoke-virtual {v6, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "UniqueID"

    invoke-virtual {v6, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "Version"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "4.2.299|"

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v2}, Lxy2;->i(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "OSVersion"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    sget v4, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v4, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v0, "Retry"

    const/16 v16, 0x0

    invoke-static/range {v16 .. v16}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_a
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_2

    :goto_19
    const/4 v12, 0x0

    goto :goto_1c

    :goto_1a
    :try_start_b
    const-string v0, "ERROR"

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v6, v0, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_b
    .catch Lorg/json/JSONException; {:try_start_b .. :try_end_b} :catch_3

    goto :goto_1b

    :catch_3
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_1b
    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    goto :goto_19

    :goto_1c
    invoke-static {v2, v6, v12}, Lrx2;->e(Landroid/content/Context;Lorg/json/JSONObject;I)V

    return-void
.end method

.method public final g()Ljava/lang/Double;
    .locals 6

    iget-object v0, p0, Lrx2;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object v3, p0, Lrx2;->j:Ljava/util/ArrayList;

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/lang/Double;

    const/4 v5, 0x1

    aget-object v4, v4, v5

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    add-double/2addr v1, v4

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    int-to-double v3, v0

    div-double/2addr v1, v3

    const-wide v3, 0x408f400000000000L    # 1000.0

    div-double/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method

.method public final h()J
    .locals 5

    iget-object v0, p0, Lrx2;->j:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    return-wide v1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object v3, p0, Lrx2;->j:Ljava/util/ArrayList;

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Ljava/lang/Double;

    long-to-double v1, v1

    const/4 v4, 0x0

    aget-object v3, v3, v4

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    add-double/2addr v3, v1

    double-to-long v1, v3

    goto :goto_0

    :cond_1
    return-wide v1
.end method

.method public final i()Ljava/lang/Double;
    .locals 6

    iget-object v0, p0, Lrx2;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object v3, p0, Lrx2;->k:Ljava/util/ArrayList;

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [Ljava/lang/Double;

    const/4 v5, 0x1

    aget-object v4, v4, v5

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v4

    add-double/2addr v1, v4

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    int-to-double v3, v0

    div-double/2addr v1, v3

    const-wide v3, 0x408f400000000000L    # 1000.0

    div-double/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    return-object v0
.end method

.method public final j()J
    .locals 5

    iget-object v0, p0, Lrx2;->k:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_0

    return-wide v1

    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    iget-object v3, p0, Lrx2;->k:Ljava/util/ArrayList;

    invoke-direct {v0, v3}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, [Ljava/lang/Double;

    long-to-double v1, v1

    const/4 v4, 0x0

    aget-object v3, v3, v4

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    add-double/2addr v3, v1

    double-to-long v1, v3

    goto :goto_0

    :cond_1
    return-wide v1
.end method

.method public final k()V
    .locals 4

    :try_start_0
    new-instance v0, Ljava/io/BufferedReader;

    new-instance v1, Ljava/io/FileReader;

    new-instance v2, Ljava/io/File;

    const-string v3, "/proc/net/dev"

    invoke-direct {v2, v3}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v2}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V

    invoke-direct {v0, v1}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    :cond_0
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    const-string v2, "wlan0"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_2

    const-string v1, "!!! isNetFileAvailable == false"

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_2
    new-instance v1, Ljava/lang/Thread;

    new-instance v2, Lx4;

    const/4 v3, 0x3

    invoke-direct {v2, p0, v0, v3}, Lx4;-><init>(Ljava/lang/Object;ZI)V

    invoke-direct {v1, v2}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v1, p0, Lrx2;->n:Ljava/lang/Thread;

    invoke-virtual {v1}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final l()V
    .locals 3

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcx2;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lcx2;-><init>(Lrx2;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, p0, Lrx2;->l:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final m()V
    .locals 3

    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcx2;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Lcx2;-><init>(Lrx2;I)V

    invoke-direct {v0, v1}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    iput-object v0, p0, Lrx2;->m:Ljava/lang/Thread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final n()V
    .locals 1

    const/4 v0, 0x0

    iput-boolean v0, p0, Lrx2;->q:Z

    iget-object v0, p0, Lrx2;->n:Ljava/lang/Thread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_0
    return-void
.end method

.method public final run()V
    .locals 56

    move-object/from16 v1, p0

    const-string v0, " Mb/s (Total Mb:"

    const-string v2, "% -> "

    const-string v3, "WST_FINISHED"

    const-string v4, "state"

    const-string v5, "WifiSpeedTest:: Latency: "

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, v1, Lrx2;->f:Ljava/util/ArrayList;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, v1, Lrx2;->g:Ljava/util/ArrayList;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, v1, Lrx2;->h:Ljava/util/ArrayList;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, v1, Lrx2;->i:Ljava/util/ArrayList;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, v1, Lrx2;->j:Ljava/util/ArrayList;

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    iput-object v6, v1, Lrx2;->k:Ljava/util/ArrayList;

    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const/4 v7, 0x1

    invoke-virtual {v1, v7, v6}, Lrx2;->b(ILjava/lang/Object;)V

    iget-object v8, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v8}, LSw2;->I(Landroid/content/Context;)Z

    move-result v8

    const/4 v9, 0x2

    const/4 v11, 0x5

    if-nez v8, :cond_0

    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-direct {v0, v9}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    invoke-virtual {v1, v11, v0}, Lrx2;->b(ILjava/lang/Object;)V

    return-void

    :cond_0
    const/4 v13, 0x3

    :try_start_0
    new-instance v10, Landroid/os/Bundle;

    invoke-direct {v10}, Landroid/os/Bundle;-><init>()V

    const-string v12, "WST_STARTED"

    invoke-virtual {v10, v4, v12}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v12, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v12, v10}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    iget-object v10, v1, Lrx2;->a:Landroid/content/Context;

    invoke-virtual {v10}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v10

    const-string v12, "wifi"

    invoke-virtual {v10, v12}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/net/wifi/WifiManager;

    invoke-virtual {v10}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v16

    const/4 v12, 0x6

    invoke-virtual {v1, v12, v6}, Lrx2;->b(ILjava/lang/Object;)V

    invoke-virtual {v10}, Landroid/net/wifi/WifiManager;->getDhcpInfo()Landroid/net/DhcpInfo;

    move-result-object v6

    iget v10, v6, Landroid/net/DhcpInfo;->gateway:I

    invoke-static {v10}, Landroid/text/format/Formatter;->formatIpAddress(I)Ljava/lang/String;

    move-result-object v10

    const-wide v14, 0x3fc999999999999aL    # 0.2

    move/from16 v17, v12

    const/4 v12, 0x2

    invoke-static/range {v10 .. v15}, LRs2;->e(Ljava/lang/String;IIID)Lcom/speedchecker/android/sdk/Public/PingResult;

    move-result-object v12

    iget v12, v12, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    float-to-int v12, v12

    if-nez v12, :cond_1

    move v12, v7

    :cond_1
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v14, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " Host: "

    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-boolean v5, v1, Lrx2;->d:Z

    const/4 v14, 0x4

    if-eqz v5, :cond_2

    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-direct {v0, v14}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    invoke-virtual {v1, v14, v0}, Lrx2;->b(ILjava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {v4, v3}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :catchall_0
    move-exception v0

    move-object v2, v3

    move-object v3, v4

    :goto_0
    const/4 v4, 0x0

    goto/16 :goto_1d

    :cond_2
    :try_start_1
    iget-object v5, v1, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v5, :cond_6

    :try_start_2
    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDate()Ljava/util/Date;

    move-result-object v5

    if-eqz v5, :cond_6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v18

    iget-object v5, v1, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDate()Ljava/util/Date;

    move-result-object v5

    invoke-virtual {v5}, Ljava/util/Date;->getTime()J

    move-result-wide v20

    sub-long v18, v18, v20

    const-wide/32 v20, 0xea60

    cmp-long v5, v18, v20

    if-gez v5, :cond_6

    iget-object v5, v1, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPing()Ljava/lang/Integer;

    move-result-object v5

    if-eqz v5, :cond_6

    iget-object v5, v1, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPingToRouterSamples()Ljava/util/ArrayList;

    move-result-object v5

    invoke-virtual {v5}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_6

    iget-object v5, v1, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {v5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPing()Ljava/lang/Integer;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/Integer;->intValue()I

    move-result v5

    iget-object v15, v1, Lrx2;->e:Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    invoke-virtual {v15}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPingToRouterSamples()Ljava/util/ArrayList;

    move-result-object v15

    invoke-virtual {v15}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v17
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/4 v8, 0x0

    const/16 v18, 0x0

    :goto_1
    :try_start_3
    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->hasNext()Z

    move-result v19

    if-eqz v19, :cond_3

    invoke-interface/range {v17 .. v17}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Ljava/lang/Double;

    move/from16 v20, v7

    int-to-double v7, v8

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v21

    add-double v7, v7, v21

    double-to-int v8, v7

    move-object/from16 v21, v15

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v14

    move/from16 v19, v8

    int-to-double v7, v12

    invoke-static {v14, v15, v7, v8}, Ljava/lang/Math;->min(DD)D

    move-result-wide v7

    double-to-int v12, v7

    move/from16 v8, v19

    move/from16 v7, v20

    move-object/from16 v15, v21

    const/4 v14, 0x4

    goto :goto_1

    :catchall_1
    move-exception v0

    :goto_2
    move-object v2, v3

    move-object v3, v4

    move/from16 v4, v18

    goto/16 :goto_1d

    :cond_3
    move/from16 v20, v7

    move-object/from16 v21, v15

    invoke-virtual/range {v21 .. v21}, Ljava/util/ArrayList;->size()I

    move-result v7

    div-int/2addr v8, v7

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "PING DURING INTERNET TEST: "

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v14, " | WIFI PING AVG: "

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v14, " | WIFI MIN PING: "

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    if-ge v8, v5, :cond_4

    move v12, v8

    :cond_4
    if-nez v12, :cond_5

    move/from16 v12, v20

    :cond_5
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "FINAL PING: "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_3

    :catchall_2
    move-exception v0

    const/16 v18, 0x0

    goto :goto_2

    :cond_6
    move/from16 v20, v7

    const/16 v18, 0x0

    :goto_3
    :try_start_4
    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    const/4 v8, 0x7

    invoke-virtual {v1, v8, v5}, Lrx2;->b(ILjava/lang/Object;)V

    iget-object v5, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v5}, LSw2;->I(Landroid/content/Context;)Z

    move-result v5
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-nez v5, :cond_7

    :try_start_5
    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-direct {v0, v9}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    invoke-virtual {v1, v11, v0}, Lrx2;->b(ILjava/lang/Object;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    invoke-static {v4, v3}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :cond_7
    :try_start_6
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Device: "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v7, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, " | Threads: "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, " | PacketSize: "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const v14, 0xffe3

    invoke-virtual {v5, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, " | IP: "

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget v5, v6, Landroid/net/DhcpInfo;->gateway:I

    and-int/lit16 v6, v5, 0xff

    int-to-byte v6, v6

    shr-int/lit8 v7, v5, 0x8

    and-int/lit16 v7, v7, 0xff

    int-to-byte v10, v7

    shr-int/lit8 v7, v5, 0x10

    and-int/lit16 v7, v7, 0xff

    int-to-byte v15, v7

    shr-int/lit8 v5, v5, 0x18

    and-int/lit16 v5, v5, 0xff

    int-to-byte v5, v5

    const/4 v7, 0x4

    new-array v8, v7, [B

    aput-byte v6, v8, v18

    aput-byte v10, v8, v20

    aput-byte v15, v8, v9

    const/4 v6, 0x3

    aput-byte v5, v8, v6
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :try_start_7
    invoke-static {v8}, Ljava/net/InetAddress;->getByAddress([B)Ljava/net/InetAddress;

    move-result-object v5
    :try_end_7
    .catch Ljava/net/UnknownHostException; {:try_start_7 .. :try_end_7} :catch_0
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :try_start_8
    iget-boolean v6, v1, Lrx2;->d:Z
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    if-eqz v6, :cond_8

    :try_start_9
    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v7, 0x4

    invoke-direct {v0, v7}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    invoke-virtual {v1, v7, v0}, Lrx2;->b(ILjava/lang/Object;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    invoke-static {v4, v3}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :cond_8
    :try_start_a
    iget-object v6, v1, Lrx2;->a:Landroid/content/Context;

    move/from16 v8, v20

    invoke-static {v6, v8}, LSw2;->q(Landroid/content/Context;Z)V

    invoke-virtual {v1}, Lrx2;->m()V

    invoke-virtual {v1}, Lrx2;->l()V

    invoke-virtual {v1}, Lrx2;->k()V

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    move/from16 v8, v18

    :goto_4
    if-ge v8, v13, :cond_9

    :try_start_b
    new-instance v10, LLw2;

    const/16 v15, 0x1388

    invoke-direct {v10, v5, v15, v14}, LLw2;-><init>(Ljava/net/InetAddress;II)V

    invoke-virtual {v6, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v10}, Ljava/lang/Thread;->start()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_1

    add-int/lit8 v8, v8, 0x1

    goto :goto_4

    :cond_9
    :try_start_c
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v14

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v21

    iget v8, v1, Lrx2;->s:I

    int-to-long v7, v8

    add-long v21, v21, v7

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v7

    const-wide/16 v23, 0x7d0

    add-long v7, v7, v23

    const-wide/16 v23, 0x0

    const-wide/16 v25, 0x0

    move/from16 v35, v12

    move-wide/from16 v31, v14

    move-wide/from16 v33, v31

    move/from16 v10, v18

    move/from16 v27, v10

    move/from16 v28, v27

    move/from16 v29, v28

    move/from16 v30, v29

    move-wide/from16 v13, v23

    move-wide/from16 v39, v13

    move-wide/from16 v11, v25

    move-wide/from16 v37, v11

    :goto_5
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v41
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    cmp-long v36, v41, v21

    const/high16 v41, -0x40800000    # -1.0f

    const-string v9, "|"

    const-wide/high16 v44, 0x4090000000000000L    # 1024.0

    if-gtz v36, :cond_21

    const/16 v15, 0x64

    if-ge v10, v15, :cond_21

    :try_start_d
    iget-boolean v15, v1, Lrx2;->d:Z

    if-eqz v15, :cond_b

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_6
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LLw2;

    const/4 v8, 0x1

    iput-boolean v8, v2, LLw2;->b:Z

    goto :goto_6

    :cond_a
    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v15, 0x4

    invoke-direct {v0, v15}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    invoke-virtual {v1, v15, v0}, Lrx2;->b(ILjava/lang/Object;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    invoke-static {v4, v3}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :cond_b
    move-object/from16 v36, v6

    move-wide/from16 v46, v7

    const/16 v15, 0x64

    int-to-long v6, v15

    :try_start_e
    invoke-static {v6, v7}, LSw2;->m(J)V

    iget-object v8, v1, Lrx2;->g:Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_c

    iget-object v8, v1, Lrx2;->g:Ljava/util/ArrayList;

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v15

    const/16 v20, 0x1

    add-int/lit8 v15, v15, -0x1

    invoke-virtual {v8, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Double;

    invoke-virtual {v8}, Ljava/lang/Double;->intValue()I

    move-result v8

    if-nez v28, :cond_d

    move/from16 v28, v8

    goto :goto_7

    :cond_c
    move/from16 v8, v27

    :cond_d
    :goto_7
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v48
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_1

    cmp-long v15, v46, v48

    move-wide/from16 v48, v6

    const-string v6, ")"

    if-lez v15, :cond_13

    :try_start_f
    iget-object v7, v1, Lrx2;->j:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    const-string v15, " ("

    if-nez v7, :cond_10

    :try_start_10
    invoke-virtual {v1}, Lrx2;->g()Ljava/lang/Double;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v43

    cmpl-double v27, v43, v25

    if-eqz v27, :cond_e

    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v43

    move-wide/from16 v50, v13

    int-to-double v13, v8

    cmpg-double v13, v43, v13

    if-gez v13, :cond_f

    const/4 v13, 0x1

    goto :goto_8

    :cond_e
    move-wide/from16 v50, v13

    :cond_f
    move/from16 v13, v18

    :goto_8
    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    move/from16 v52, v10

    const-string v10, "! isDumpDevFileOk -> "

    invoke-virtual {v14, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move/from16 v30, v13

    goto :goto_9

    :cond_10
    move/from16 v52, v10

    move-wide/from16 v50, v13

    :goto_9
    iget-object v7, v1, Lrx2;->k:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_12

    invoke-virtual {v1}, Lrx2;->i()Ljava/lang/Double;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    cmpl-double v10, v13, v25

    if-eqz v10, :cond_11

    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v13

    move-wide/from16 v43, v13

    int-to-double v13, v8

    cmpg-double v10, v43, v13

    if-gez v10, :cond_11

    const/4 v10, 0x1

    goto :goto_a

    :cond_11
    move/from16 v10, v18

    :goto_a
    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    const-string v14, "! isTrafficStatOk -> "

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v10}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move/from16 v27, v8

    move/from16 v29, v10

    :goto_b
    move-object/from16 v6, v36

    move-wide/from16 v7, v46

    move-wide/from16 v13, v50

    move/from16 v10, v52

    const/4 v9, 0x2

    goto/16 :goto_5

    :cond_12
    move/from16 v27, v8

    goto :goto_b

    :cond_13
    move-wide/from16 v50, v13

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v9

    invoke-virtual/range {v36 .. v36}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v7

    move-wide/from16 v13, v23

    :goto_c
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_14

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LLw2;

    move-wide/from16 v27, v9

    iget-wide v9, v15, LLw2;->a:J

    add-long/2addr v13, v9

    move-wide/from16 v9, v27

    goto :goto_c

    :cond_14
    move-wide/from16 v27, v9

    sub-long v9, v27, v31

    const-wide/16 v37, 0x8

    mul-long v52, v13, v37

    div-long v52, v52, v9

    sub-long v33, v27, v33

    sub-long v50, v13, v50

    mul-long v37, v37, v50

    div-long v37, v37, v33

    invoke-static/range {v37 .. v38}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move/from16 v7, v18

    move-wide/from16 v33, v23

    :goto_d
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v15

    if-ge v7, v15, :cond_15

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/lang/Long;

    invoke-virtual {v15}, Ljava/lang/Long;->longValue()J

    move-result-wide v37

    add-long v33, v33, v37

    add-int/lit8 v7, v7, 0x1

    goto :goto_d

    :cond_15
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v7

    move-wide/from16 v37, v9

    int-to-long v9, v7

    div-long v33, v33, v9

    cmp-long v7, v52, v33

    if-lez v7, :cond_16

    move-wide/from16 v9, v52

    goto :goto_e

    :cond_16
    move-wide/from16 v9, v33

    :goto_e
    long-to-double v9, v9

    const-wide v33, 0x408f400000000000L    # 1000.0

    div-double v9, v9, v33

    invoke-static {v11, v12, v9, v10}, Lrx2;->a(DD)D

    move-result-wide v9

    if-eqz v29, :cond_17

    invoke-virtual {v1}, Lrx2;->j()J

    move-result-wide v9

    invoke-virtual {v1}, Lrx2;->i()Ljava/lang/Double;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v11

    const-string v7, "=== Use numbers from TrafficStat object"

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :goto_f
    move-wide v13, v9

    goto :goto_10

    :cond_17
    if-eqz v30, :cond_18

    invoke-virtual {v1}, Lrx2;->h()J

    move-result-wide v9

    invoke-virtual {v1}, Lrx2;->g()Ljava/lang/Double;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v11

    const-string v7, "=== Use numbers from DUMP file"

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_f

    :cond_18
    const-string v7, "=== Calculating based on transferred packets"

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move-wide v11, v9

    :goto_10
    const-wide/16 v9, 0x64

    mul-long v37, v37, v9

    iget v7, v1, Lrx2;->s:I

    move-wide/from16 v52, v9

    int-to-long v9, v7

    div-long v9, v37, v9

    long-to-int v7, v9

    iget-wide v9, v1, Lrx2;->r:D

    const-wide/high16 v37, -0x4010000000000000L    # -1.0

    cmpl-double v15, v9, v37

    if-eqz v15, :cond_19

    const-wide/16 v37, 0x400

    div-long v54, v13, v37

    div-long v54, v54, v37

    move-wide/from16 v37, v9

    mul-long v9, v54, v52

    long-to-double v9, v9

    div-double v9, v9, v37

    double-to-int v9, v9

    invoke-static {v9, v7}, Ljava/lang/Math;->max(II)I

    move-result v7

    :cond_19
    move v10, v7

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "REAL: "

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-wide/from16 v37, v11

    long-to-double v11, v13

    div-double v11, v11, v44

    div-double v11, v11, v44

    invoke-virtual {v7, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v7, v1, Lrx2;->i:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_1a

    iget-object v7, v1, Lrx2;->i:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v7

    const/4 v9, 0x1

    if-le v7, v9, :cond_1a

    iget-object v7, v1, Lrx2;->i:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->size()I

    move-result v11

    sub-int/2addr v11, v9

    invoke-virtual {v7, v11}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Integer;

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    const/16 v9, 0xb

    invoke-static {v7, v9}, Landroid/net/wifi/WifiManager;->calculateSignalLevel(II)I

    :cond_1a
    const/16 v7, 0x46

    if-le v10, v7, :cond_1b

    iget v7, v1, Lrx2;->t:F

    cmpl-float v9, v7, v41

    if-eqz v9, :cond_1b

    float-to-double v11, v7

    cmpl-double v7, v11, v37

    if-lez v7, :cond_1b

    const-string v7, "#2 - Internet speed > wifi speed AND progress > 70"

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v9, 0x1

    iput-boolean v9, v1, Lrx2;->v:Z

    new-instance v7, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v15, 0x5

    invoke-direct {v7, v15}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    const/16 v9, 0x8

    invoke-virtual {v1, v9, v7}, Lrx2;->b(ILjava/lang/Object;)V

    iget v7, v1, Lrx2;->t:F

    int-to-float v9, v10

    mul-float/2addr v7, v9

    const/high16 v9, 0x42c80000    # 100.0f

    div-float/2addr v7, v9

    float-to-double v11, v7

    cmpl-double v7, v11, v37

    if-lez v7, :cond_1b

    const/4 v7, 0x1

    goto :goto_11

    :cond_1b
    move/from16 v7, v18

    move-wide/from16 v11, v37

    :goto_11
    const/16 v9, 0x1e

    if-le v10, v9, :cond_1c

    if-lez v8, :cond_1c

    move-wide/from16 v52, v13

    int-to-double v13, v8

    cmpl-double v9, v11, v13

    if-lez v9, :cond_1d

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v9, "#3 mainSpeedForUI > linkSpeed -> "

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v9, " > "

    invoke-virtual {v7, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v9, 0x1

    iput-boolean v9, v1, Lrx2;->v:Z

    new-instance v7, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v15, 0x5

    invoke-direct {v7, v15}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    const/16 v9, 0x8

    invoke-virtual {v1, v9, v7}, Lrx2;->b(ILjava/lang/Object;)V

    invoke-static {}, Ljava/lang/Math;->random()D

    move-result-wide v11

    sub-double/2addr v13, v11

    move-wide v11, v13

    const/4 v7, 0x1

    goto :goto_12

    :cond_1c
    move-wide/from16 v52, v13

    :cond_1d
    :goto_12
    if-eqz v7, :cond_1e

    const-string v7, "SPEED FAKED..."

    invoke-static {v7}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-wide/high16 v13, 0x4020000000000000L    # 8.0

    div-double v13, v11, v13

    mul-double v13, v13, v44

    mul-double v13, v13, v44

    double-to-long v13, v13

    mul-long v13, v13, v48

    const-wide/16 v41, 0x3e8

    div-long v13, v13, v41

    move/from16 v42, v8

    move-wide/from16 v7, v39

    add-long v39, v7, v13

    :goto_13
    move-wide/from16 v7, v39

    goto :goto_14

    :cond_1e
    move/from16 v42, v8

    move-wide/from16 v7, v39

    if-eqz v29, :cond_1f

    invoke-virtual {v1}, Lrx2;->j()J

    move-result-wide v7

    goto :goto_14

    :cond_1f
    if-eqz v30, :cond_20

    invoke-virtual {v1}, Lrx2;->h()J

    move-result-wide v7

    goto :goto_14

    :cond_20
    add-long v39, v7, v50

    goto :goto_13

    :goto_14
    iget-object v9, v1, Lrx2;->f:Ljava/util/ArrayList;

    mul-double v13, v11, v33

    double-to-long v13, v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v13

    invoke-virtual {v9, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v9, Ljava/lang/StringBuilder;

    invoke-direct {v9}, Ljava/lang/StringBuilder;-><init>()V

    const-string v13, "UI: "

    invoke-virtual {v9, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    long-to-double v13, v7

    div-double v13, v13, v44

    div-double v13, v13, v44

    invoke-virtual {v9, v13, v14}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v9, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v9}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const-string v6, "-----------------------"

    invoke-static {v6}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    move-object/from16 v33, v5

    int-to-double v5, v10

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    invoke-static {v11, v12}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v6

    invoke-static {v13, v14}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v9

    filled-new-array {v5, v6, v9}, [Ljava/lang/Double;

    move-result-object v5

    const/4 v6, 0x2

    invoke-virtual {v1, v6, v5}, Lrx2;->b(ILjava/lang/Object;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_1

    move-wide/from16 v5, v37

    move-wide/from16 v37, v11

    move-wide v11, v5

    move-wide/from16 v39, v7

    move-object/from16 v5, v33

    move-object/from16 v6, v36

    move-wide/from16 v7, v46

    move-wide/from16 v13, v52

    const/4 v9, 0x2

    move-wide/from16 v33, v27

    move/from16 v27, v42

    move/from16 v28, v27

    goto/16 :goto_5

    :cond_21
    move-object/from16 v33, v5

    move-object/from16 v36, v6

    move-wide/from16 v50, v13

    move-wide/from16 v7, v39

    move/from16 v2, v18

    :try_start_11
    iput-boolean v2, v1, Lrx2;->p:Z

    iget-object v0, v1, Lrx2;->m:Ljava/lang/Thread;

    if-eqz v0, :cond_22

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_22
    iput-boolean v2, v1, Lrx2;->o:Z

    iget-object v0, v1, Lrx2;->l:Ljava/lang/Thread;

    if-eqz v0, :cond_23

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    :cond_23
    invoke-virtual {v1}, Lrx2;->n()V

    iget-object v0, v1, Lrx2;->a:Landroid/content/Context;

    const/4 v2, 0x0

    invoke-static {v0, v2}, LSw2;->q(Landroid/content/Context;Z)V

    invoke-virtual/range {v36 .. v36}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_24

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LLw2;

    const/4 v5, 0x1

    iput-boolean v5, v2, LLw2;->b:Z

    goto :goto_15

    :cond_24
    invoke-virtual/range {v33 .. v33}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_25

    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v9, 0x1

    invoke-direct {v0, v9}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    const/4 v15, 0x5

    invoke-virtual {v1, v15, v0}, Lrx2;->b(ILjava/lang/Object;)V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    invoke-static {v4, v3}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :cond_25
    if-nez v27, :cond_26

    const/16 v27, -0x1

    :cond_26
    move/from16 v0, v27

    :try_start_12
    invoke-virtual/range {v16 .. v16}, Landroid/net/wifi/WifiInfo;->getFrequency()I

    move-result v23

    invoke-virtual/range {v16 .. v16}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v24

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "TEST:Speed: "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v5, " LinkSpeed: "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2}, LSw2;->I(Landroid/content/Context;)Z

    move-result v2

    if-nez v2, :cond_27

    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v6, 0x2

    invoke-direct {v0, v6}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    const/4 v15, 0x5

    invoke-virtual {v1, v15, v0}, Lrx2;->b(ILjava/lang/Object;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    invoke-static {v4, v3}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :cond_27
    :try_start_13
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v5, v1, Lrx2;->i:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_16
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_28

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/Integer;

    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v6

    const/16 v10, 0xb

    invoke-static {v6, v10}, Landroid/net/wifi/WifiManager;->calculateSignalLevel(II)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-virtual {v2, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_16

    :cond_28
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    if-eqz v29, :cond_29

    iget-object v6, v1, Lrx2;->k:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_17
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, [Ljava/lang/Double;

    const/16 v20, 0x1

    aget-object v10, v10, v20

    invoke-virtual {v10}, Ljava/lang/Double;->longValue()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v10

    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_17

    :cond_29
    if-eqz v30, :cond_2a

    iget-object v6, v1, Lrx2;->j:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :goto_18
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_2a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, [Ljava/lang/Double;

    const/16 v20, 0x1

    aget-object v10, v10, v20

    invoke-virtual {v10}, Ljava/lang/Double;->longValue()J

    move-result-wide v13

    invoke-static {v13, v14}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v10

    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_18

    :cond_2a
    new-instance v21, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;

    int-to-double v13, v0

    move-object/from16 v32, v5

    move-wide/from16 v5, v50

    long-to-double v5, v5

    div-double v5, v5, v44

    div-double v29, v5, v44

    iget-object v5, v1, Lrx2;->g:Ljava/util/ArrayList;

    iget-object v6, v1, Lrx2;->h:Ljava/util/ArrayList;

    iget-object v10, v1, Lrx2;->i:Ljava/util/ArrayList;

    move-object/from16 v36, v2

    move-object/from16 v34, v6

    move-wide/from16 v25, v11

    move-wide/from16 v27, v13

    move-object/from16 v31, v33

    move/from16 v22, v35

    move-object/from16 v33, v5

    move-object/from16 v35, v10

    invoke-direct/range {v21 .. v36}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;-><init>(IIIDDDLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    move-object/from16 v2, v21

    new-instance v21, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;

    long-to-double v5, v7

    div-double v5, v5, v44

    div-double v29, v5, v44

    iget-object v5, v1, Lrx2;->f:Ljava/util/ArrayList;

    iget-object v6, v1, Lrx2;->g:Ljava/util/ArrayList;

    iget-object v7, v1, Lrx2;->h:Ljava/util/ArrayList;

    iget-object v8, v1, Lrx2;->i:Ljava/util/ArrayList;

    move-object/from16 v31, v5

    move-object/from16 v33, v6

    move-object/from16 v34, v7

    move-object/from16 v35, v8

    move-wide/from16 v25, v37

    invoke-direct/range {v21 .. v36}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;-><init>(IIIDDDLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V

    move-object/from16 v5, v21

    move-wide/from16 v11, v25

    iget-object v6, v1, Lrx2;->g:Ljava/util/ArrayList;

    invoke-static {v6}, LSw2;->J(Ljava/util/ArrayList;)D

    move-result-wide v6

    invoke-static/range {v36 .. v36}, LSw2;->J(Ljava/util/ArrayList;)D

    move-result-wide v13

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "=== linkSpeedPercentDeviation: "

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_0

    move-object/from16 v16, v3

    move-object/from16 v19, v4

    const/4 v10, 0x2

    :try_start_14
    invoke-static {v10, v6, v7}, LSw2;->a(ID)D

    move-result-wide v3

    invoke-virtual {v8, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v3, "% | RSSISignalPercentDeviation: "

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v10, v13, v14}, LSw2;->a(ID)D

    move-result-wide v3

    invoke-virtual {v8, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v3, "%"

    invoke-virtual {v8, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    cmpg-double v3, v27, v11

    move v8, v3

    const-wide/high16 v3, 0x402e000000000000L    # 15.0

    if-ltz v8, :cond_2b

    cmpl-double v8, v6, v3

    if-gtz v8, :cond_2b

    cmpl-double v8, v13, v3

    if-lez v8, :cond_2c

    :cond_2b
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    const-string v10, "WARNING::UNSTABLE_WIFI linkSpeed < mainSpeedForUI -> "

    invoke-virtual {v8, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, " < "

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v11, v12}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "WARNING::UNSTABLE_WIFI linkSpeedPercentDeviation;RSSISignalPercentDeviation;UNSTABLE_DEVIATION_PERCENT_LIMIT -> "

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v13, v14}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v3, v4}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    const/4 v9, 0x1

    iput-boolean v9, v1, Lrx2;->v:Z

    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v15, 0x5

    invoke-direct {v0, v15}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    const/16 v9, 0x8

    invoke-virtual {v1, v9, v0}, Lrx2;->b(ILjava/lang/Object;)V

    :cond_2c
    const-wide/high16 v3, 0x3fe0000000000000L    # 0.5

    mul-double v13, v27, v3

    cmpg-double v0, v11, v13

    if-gez v0, :cond_2d

    const/4 v9, 0x1

    iput-boolean v9, v1, Lrx2;->w:Z

    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v3, 0x7

    invoke-direct {v0, v3}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    const/16 v9, 0x8

    invoke-virtual {v1, v9, v0}, Lrx2;->b(ILjava/lang/Object;)V

    goto :goto_19

    :catchall_3
    move-exception v0

    move-object/from16 v2, v16

    move-object/from16 v3, v19

    goto/16 :goto_0

    :cond_2d
    :goto_19
    iget v0, v1, Lrx2;->t:F

    cmpl-float v3, v0, v41

    if-eqz v3, :cond_2f

    float-to-double v3, v0

    const-wide v6, 0x3fe999999999999aL    # 0.8

    mul-double v37, v11, v6

    cmpl-double v0, v3, v37

    if-gez v0, :cond_2e

    cmpl-double v0, v3, v13

    if-ltz v0, :cond_2f

    :cond_2e
    const/4 v9, 0x1

    goto :goto_1b

    :cond_2f
    :goto_1a
    const/4 v13, 0x3

    goto :goto_1c

    :goto_1b
    iput-boolean v9, v1, Lrx2;->x:Z

    new-instance v0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    const/4 v3, 0x6

    invoke-direct {v0, v3}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(I)V

    const/16 v9, 0x8

    invoke-virtual {v1, v9, v0}, Lrx2;->b(ILjava/lang/Object;)V

    goto :goto_1a

    :goto_1c
    invoke-virtual {v1, v13, v5}, Lrx2;->b(ILjava/lang/Object;)V

    iget-object v0, v1, Lrx2;->a:Landroid/content/Context;

    invoke-virtual {v1, v0, v2}, Lrx2;->d(Landroid/content/Context;Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_3

    move-object/from16 v2, v16

    move-object/from16 v3, v19

    invoke-static {v3, v2}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :catch_0
    move-exception v0

    move-object v2, v3

    move-object v3, v4

    :try_start_15
    new-instance v4, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    const/4 v13, 0x3

    invoke-direct {v4, v13, v0}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(ILjava/lang/String;)V

    const/4 v15, 0x5

    invoke-virtual {v1, v15, v4}, Lrx2;->b(ILjava/lang/Object;)V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_4

    invoke-static {v3, v2}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :catchall_4
    move-exception v0

    goto/16 :goto_0

    :goto_1d
    :try_start_16
    iput-boolean v4, v1, Lrx2;->p:Z

    iget-object v5, v1, Lrx2;->m:Ljava/lang/Thread;

    if-eqz v5, :cond_30

    invoke-virtual {v5}, Ljava/lang/Thread;->interrupt()V

    :cond_30
    iput-boolean v4, v1, Lrx2;->o:Z

    iget-object v4, v1, Lrx2;->l:Ljava/lang/Thread;

    if-eqz v4, :cond_31

    invoke-virtual {v4}, Ljava/lang/Thread;->interrupt()V

    :cond_31
    iget-object v4, v1, Lrx2;->a:Landroid/content/Context;

    const/4 v5, 0x0

    invoke-static {v4, v5}, LSw2;->q(Landroid/content/Context;Z)V

    new-instance v4, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v5

    const/4 v13, 0x3

    invoke-direct {v4, v13, v5}, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestError;-><init>(ILjava/lang/String;)V

    const/4 v15, 0x5

    invoke-virtual {v1, v15, v4}, Lrx2;->b(ILjava/lang/Object;)V

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_5

    invoke-static {v3, v2}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    iget-object v2, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v2, v0}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void

    :catchall_5
    move-exception v0

    invoke-static {v3, v2}, LMA2;->g(Ljava/lang/String;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v2

    iget-object v3, v1, Lrx2;->a:Landroid/content/Context;

    invoke-static {v3, v2}, LSw2;->o(Landroid/content/Context;Landroid/os/Bundle;)V

    throw v0
.end method
