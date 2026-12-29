.class public final LOz2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static d:LOz2;


# instance fields
.field public a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

.field public b:Lcom/speedchecker/android/sdk/Models/Config/Config;

.field public c:LTi0;


# direct methods
.method public static b()LOz2;
    .locals 2

    sget-object v0, LOz2;->d:LOz2;

    if-nez v0, :cond_1

    const-class v0, LOz2;

    monitor-enter v0

    :try_start_0
    sget-object v1, LOz2;->d:LOz2;

    if-nez v1, :cond_0

    new-instance v1, LOz2;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    sput-object v1, LOz2;->d:LOz2;

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1

    :cond_1
    :goto_2
    sget-object v0, LOz2;->d:LOz2;

    return-object v0
.end method

.method public static e(Ljava/lang/String;)Z
    .locals 7

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "RDebug::sendBackupToLogDebug: RESULT -> "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    sget-object v0, LOw2;->b:LOw2;

    if-nez v0, :cond_2

    const-class v0, LOw2;

    monitor-enter v0

    :try_start_0
    sget-object v1, LOw2;->b:LOw2;

    if-nez v1, :cond_1

    new-instance v1, LOw2;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, LOx2;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-object v3, v2, LOx2;->a:Lokhttp3/OkHttpClient;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    new-instance v3, Lokhttp3/OkHttpClient$Builder;

    invoke-direct {v3}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    sget-object v4, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v5, 0x3c

    invoke-virtual {v3, v5, v6, v4}, Lokhttp3/OkHttpClient$Builder;->callTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v3

    const-wide/16 v5, 0xa

    invoke-virtual {v3, v5, v6, v4}, Lokhttp3/OkHttpClient$Builder;->connectTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v3

    invoke-virtual {v3, v5, v6, v4}, Lokhttp3/OkHttpClient$Builder;->writeTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v3

    const-wide/16 v5, 0x1e

    invoke-virtual {v3, v5, v6, v4}, Lokhttp3/OkHttpClient$Builder;->readTimeout(JLjava/util/concurrent/TimeUnit;)Lokhttp3/OkHttpClient$Builder;

    move-result-object v3

    invoke-virtual {v3}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object v3

    iput-object v3, v2, LOx2;->a:Lokhttp3/OkHttpClient;

    :goto_0
    iput-object v2, v1, LOw2;->a:Ljava/lang/Object;

    sput-object v1, LOw2;->b:LOw2;

    goto :goto_1

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_1
    :goto_1
    monitor-exit v0

    goto :goto_3

    :goto_2
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_2
    :goto_3
    sget-object v0, LOw2;->b:LOw2;

    iget-object v0, v0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, LOx2;

    const-string v1, "https://probeapilogger.speedcheckerapi.com/logDbg"

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LOx2;->b:Lokhttp3/MediaType;

    invoke-static {v2, p0}, Lokhttp3/RequestBody;->create(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;

    move-result-object v2

    new-instance v3, Lokhttp3/Request$Builder;

    invoke-direct {v3}, Lokhttp3/Request$Builder;-><init>()V

    invoke-virtual {v3, v1}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v1

    invoke-virtual {v1, v2}, Lokhttp3/Request$Builder;->post(Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v1

    const-string v2, "NetHelper::POST URL: https://probeapilogger.speedcheckerapi.com/logDbg"

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "NetHelper::POST BODY: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    :try_start_1
    iget-object p0, v0, LOx2;->a:Lokhttp3/OkHttpClient;

    invoke-virtual {p0, v1}, Lokhttp3/OkHttpClient;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object p0

    invoke-interface {p0}, Lokhttp3/Call;->execute()Lokhttp3/Response;

    move-result-object p0

    new-instance v0, LH9;

    invoke-virtual {p0}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/ResponseBody;->string()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Lokhttp3/Response;->code()I

    move-result p0

    const/16 v2, 0x12

    invoke-direct {v0, v2}, LH9;-><init>(I)V

    iput-object v1, v0, LH9;->c:Ljava/lang/Object;

    iput p0, v0, LH9;->b:I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    :catch_0
    move-exception p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    new-instance v0, LH9;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    const/16 v1, 0x12

    invoke-direct {v0, v1}, LH9;-><init>(I)V

    iput-object p0, v0, LH9;->d:Ljava/lang/Object;

    :goto_4
    new-instance p0, Ljava/lang/StringBuilder;

    const-string v1, "RDebug::sendBackupToLogDebug: STATUS -> "

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, v0, LH9;->b:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/16 v4, 0xc8

    if-ne v1, v4, :cond_3

    move v1, v3

    goto :goto_5

    :cond_3
    move v1, v2

    :goto_5
    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget p0, v0, LH9;->b:I

    if-ne p0, v4, :cond_4

    move v2, v3

    :cond_4
    return v2
.end method


# virtual methods
.method public final declared-synchronized a(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Models/DebugCounters;
    .locals 5

    const-string v0, "#DEBUG#:getDebugCountersObj: JSON -> "

    monitor-enter p0

    :try_start_0
    iget-object v1, p0, LOz2;->c:LTi0;

    if-nez v1, :cond_0

    new-instance v1, LTi0;

    invoke-direct {v1}, LTi0;-><init>()V

    iput-object v1, p0, LOz2;->c:LTi0;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    iget-object v1, p0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    if-nez v1, :cond_1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object p1

    iput-object p1, p0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    :cond_1
    iget-object p1, p0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object p1

    invoke-virtual {p1}, LXx2;->E()LGw2;

    move-result-object p1

    new-instance v1, Lcom/speedchecker/android/sdk/Models/DebugCounters;

    invoke-direct {v1}, Lcom/speedchecker/android/sdk/Models/DebugCounters;-><init>()V

    if-eqz p1, :cond_2

    iget-object v1, p0, LOz2;->c:LTi0;

    iget-object v2, p1, LGw2;->d:Ljava/lang/String;

    const-class v3, Lcom/speedchecker/android/sdk/Models/DebugCounters;

    invoke-virtual {v1, v2, v3}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/DebugCounters;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v3, p1, LGw2;->a:J

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " | "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p1, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " | "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v3, p1, LGw2;->b:J

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " | "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, LGw2;->d:Ljava/lang/String;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    const-string p1, "#DEBUG#:getDebugCountersObj: backupData == null"

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    monitor-exit p0

    return-object v1

    :goto_2
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final declared-synchronized c(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;)V
    .locals 0

    monitor-enter p0

    :try_start_0
    invoke-virtual {p0, p1, p2}, LOz2;->f(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final d(Landroid/content/Context;LLz2;Ljava/lang/String;)V
    .locals 7

    if-nez p1, :cond_0

    return-void

    :cond_0
    invoke-static {}, Landroid/os/Process;->myTid()I

    move-result v3

    new-instance v6, Ljava/lang/Thread;

    new-instance v0, LEd0;

    move-object v1, p0

    move-object v2, p1

    move-object v4, p2

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, LEd0;-><init>(LOz2;Landroid/content/Context;ILLz2;Ljava/lang/String;)V

    invoke-direct {v6, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v6}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final declared-synchronized f(Landroid/content/Context;Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;)V
    .locals 6

    const-string v0, " | +1"

    const-string v1, "#DEBUG#:incrementDebugCounter: "

    const-string v2, "RDebug:: increaseDebugCounter(): "

    monitor-enter p0

    :try_start_0
    iget-object v3, p0, LOz2;->c:LTi0;

    if-nez v3, :cond_0

    new-instance v3, LTi0;

    invoke-direct {v3}, LTi0;-><init>()V

    iput-object v3, p0, LOz2;->c:LTi0;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :catch_0
    move-exception p1

    goto/16 :goto_2

    :cond_0
    :goto_0
    iget-object v3, p0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    if-nez v3, :cond_1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object p1

    iput-object p1, p0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    iget-object p1, p0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object p1

    invoke-virtual {p1}, LXx2;->E()LGw2;

    move-result-object p1

    new-instance v0, Lcom/speedchecker/android/sdk/Models/DebugCounters;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;-><init>()V

    if-eqz p1, :cond_2

    iget-object v0, p0, LOz2;->c:LTi0;

    iget-object p1, p1, LGw2;->d:Ljava/lang/String;

    const-class v2, Lcom/speedchecker/android/sdk/Models/DebugCounters;

    invoke-virtual {v0, p1, v2}, LTi0;->d(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p1

    move-object v0, p1

    check-cast v0, Lcom/speedchecker/android/sdk/Models/DebugCounters;

    :cond_2
    sget-object p1, LJz2;->a:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result v2

    aget p1, p1, v2

    const-wide/16 v2, 0x1

    packed-switch p1, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getDbClearLogPM()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setDbClearLogPM(J)V

    goto :goto_1

    :pswitch_1
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getDbClearLogC()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setDbClearLogC(J)V

    goto :goto_1

    :pswitch_2
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getDbClearLogS()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setDbClearLogS(J)V

    goto :goto_1

    :pswitch_3
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getSentLogC()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setSentLogC(J)V

    goto :goto_1

    :pswitch_4
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getSentLogPM()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setSentLogPM(J)V

    goto :goto_1

    :pswitch_5
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getSentLogS()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setSentLogS(J)V

    goto :goto_1

    :pswitch_6
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getDbLogC()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setDbLogC(J)V

    goto :goto_1

    :pswitch_7
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getDbLogPM()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setDbLogPM(J)V

    goto :goto_1

    :pswitch_8
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->getDbLogS()J

    move-result-wide v4

    add-long/2addr v4, v2

    invoke-virtual {v0, v4, v5}, Lcom/speedchecker/android/sdk/Models/DebugCounters;->setDbLogS(J)V

    :goto_1
    new-instance p1, LGw2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, p1, LGw2;->b:J

    const-string v2, "debugCounters"

    iput-object v2, p1, LGw2;->c:Ljava/lang/String;

    iget-object v2, p0, LOz2;->c:LTi0;

    invoke-virtual {v2, v0}, LTi0;->j(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, LGw2;->d:Ljava/lang/String;

    iget-object v0, p0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v0

    invoke-virtual {v0}, LXx2;->z()V

    iget-object v0, p0, LOz2;->a:Lcom/speedchecker/android/sdk/Room/AppDatabase;

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v0

    filled-new-array {p1}, [LGw2;

    move-result-object v2

    invoke-virtual {v0, v2}, LXx2;->n([LGw2;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " :: JSON -> "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p1, LGw2;->a:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, " | "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p2, p1, LGw2;->c:Ljava/lang/String;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " | "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p1, LGw2;->b:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, " | "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p1, LGw2;->d:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :goto_2
    :try_start_1
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_3
    monitor-exit p0

    return-void

    :goto_4
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    nop

    :pswitch_data_0
    .packed-switch 0x1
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
