.class public final Lky2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lsy2;


# direct methods
.method public synthetic constructor <init>(Lsy2;I)V
    .locals 0

    iput p2, p0, Lky2;->a:I

    iput-object p1, p0, Lky2;->b:Lsy2;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget v0, p0, Lky2;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lky2;->b:Lsy2;

    const/4 v1, 0x1

    :try_start_0
    iput-boolean v1, v0, Lsy2;->P:Z

    iget-object v1, v0, Lsy2;->h:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "wifi"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/wifi/WifiManager;

    invoke-virtual {v1}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object v1

    :goto_0
    iget-boolean v2, v0, Lsy2;->P:Z

    if-eqz v2, :cond_1

    iget-object v2, v0, Lsy2;->h:Landroid/content/Context;

    invoke-static {v2}, LRx2;->M(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v2

    if-eqz v2, :cond_0

    iget-object v3, v0, Lsy2;->w:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/lang/Integer;->doubleValue()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :catch_0
    move-exception v0

    goto :goto_2

    :cond_0
    :goto_1
    iget-object v2, v0, Lsy2;->y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-wide/16 v2, 0x3e8

    invoke-static {v2, v3}, Ljava/lang/Thread;->sleep(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :goto_2
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1
    return-void

    :pswitch_0
    iget-object v0, p0, Lky2;->b:Lsy2;

    :goto_3
    :try_start_1
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, v0, Lsy2;->h:Landroid/content/Context;

    iget-object v2, v0, Lsy2;->U:Landroid/telephony/TelephonyManager;

    invoke-static {v1, v2}, Lcom/speedchecker/android/sdk/Models/Passive/PCellInfo;->getCellListSupportBGAndroid10(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/util/List;

    move-result-object v1

    iget-object v2, v0, Lsy2;->B:Landroid/util/SparseIntArray;

    invoke-static {v1, v2}, LRw2;->d(Ljava/util/List;Landroid/util/SparseIntArray;)V

    const-wide/16 v1, 0x3e8

    invoke-static {v1, v2}, Ljava/lang/Thread;->sleep(J)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    :cond_2
    return-void

    :pswitch_1
    invoke-static {}, Landroid/os/Looper;->prepare()V

    iget-object v0, p0, Lky2;->b:Lsy2;

    iget-object v1, v0, Lsy2;->K:[Landroid/os/Looper;

    const/4 v2, 0x0

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v3

    aput-object v3, v1, v2

    new-instance v1, LSj1;

    const/4 v2, 0x5

    invoke-direct {v1, p0, v2}, LSj1;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, Lsy2;->F:LSj1;

    iget-object v0, v0, Lsy2;->U:Landroid/telephony/TelephonyManager;

    const/16 v2, 0x101

    invoke-virtual {v0, v1, v2}, Landroid/telephony/TelephonyManager;->listen(Landroid/telephony/PhoneStateListener;I)V

    invoke-static {}, Landroid/os/Looper;->loop()V

    return-void

    :pswitch_2
    const-string v0, "time="

    const-string v1, "Ping process after exec() | "

    const-string v2, " -W 10 -v "

    const-string v3, "ping -i 1 -n -s 32 -t 128 -w "

    const/4 v4, 0x1

    iget-object v5, p0, Lky2;->b:Lsy2;

    iput-boolean v4, v5, Lsy2;->O:Z

    iget-object v4, v5, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getDownloadTimeMs()I

    move-result v4

    iget-object v6, v5, Lsy2;->a:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v6}, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->getUploadTimeMs()I

    move-result v6

    add-int/2addr v6, v4

    add-int/lit16 v6, v6, 0x7d0

    div-int/lit16 v6, v6, 0x3e8

    iget-object v4, v5, Lsy2;->h:Landroid/content/Context;

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    const-string v7, "wifi"

    invoke-virtual {v4, v7}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/net/wifi/WifiManager;

    invoke-virtual {v4}, Landroid/net/wifi/WifiManager;->getDhcpInfo()Landroid/net/DhcpInfo;

    move-result-object v4

    iget v4, v4, Landroid/net/DhcpInfo;->gateway:I

    invoke-static {v4}, Landroid/text/format/Formatter;->formatIpAddress(I)Ljava/lang/String;

    move-result-object v4

    const/4 v7, 0x0

    :try_start_2
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "SpeedTest:startPingThread: %s"

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    mul-int/lit16 v6, v6, 0x3e8

    int-to-long v8, v6

    add-long/2addr v3, v8

    new-instance v1, Ljava/io/BufferedReader;

    new-instance v6, Ljava/io/InputStreamReader;

    invoke-virtual {v2}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    invoke-direct {v6, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v1, v6}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    const-string v2, "Ping process after process.getInputStream()"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :cond_3
    :goto_4
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_6

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    cmp-long v6, v8, v3

    if-gez v6, :cond_6

    iget-boolean v6, v5, Lsy2;->O:Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v6, :cond_6

    :try_start_3
    invoke-virtual {v2}, Ljava/lang/String;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_3

    const-string v6, "statistics"

    invoke-virtual {v2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_3

    const-string v6, "min/avg/max/mdev"

    invoke-virtual {v2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_3

    const-string v6, "bytes of data."

    invoke-virtual {v2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_3

    const-string v6, " packets transmitted, "

    invoke-virtual {v2, v6}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v2, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {v2, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v6

    const-string v8, "ms"

    invoke-virtual {v2, v8}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v8

    if-ltz v6, :cond_3

    if-gez v8, :cond_5

    goto :goto_4

    :cond_5
    add-int/lit8 v6, v6, 0x5

    invoke-virtual {v2, v6, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    iget-object v6, v5, Lsy2;->x:Ljava/util/ArrayList;

    invoke-static {v2}, Ljava/lang/Double;->valueOf(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v2

    invoke-virtual {v6, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_4

    :catchall_0
    move-exception v0

    goto :goto_8

    :catch_2
    move-exception v2

    :try_start_4
    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_4

    :catch_3
    move-exception v0

    goto :goto_6

    :cond_6
    :goto_5
    iput-boolean v7, v5, Lsy2;->O:Z

    goto :goto_7

    :goto_6
    :try_start_5
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_5

    :goto_7
    return-void

    :goto_8
    iput-boolean v7, v5, Lsy2;->O:Z

    throw v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
