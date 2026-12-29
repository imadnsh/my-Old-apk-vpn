.class public final Lvy2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LBh0;


# static fields
.field public static c:J = 0xe10L

.field public static d:J = 0xa8c0L

.field public static e:Lvy2;


# instance fields
.field public a:Ljava/lang/Object;

.field public volatile b:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lio/sentry/B0;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    .line 4
    iput-object p1, p0, Lvy2;->a:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lvy2;->a:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static b()Lvy2;
    .locals 4

    sget-object v0, Lvy2;->e:Lvy2;

    if-nez v0, :cond_1

    const-class v0, Lvy2;

    monitor-enter v0

    :try_start_0
    sget-object v1, Lvy2;->e:Lvy2;

    if-nez v1, :cond_0

    new-instance v1, Lvy2;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    const/4 v2, 0x0

    iput-object v2, v1, Lvy2;->a:Ljava/lang/Object;

    new-instance v2, LTp;

    const/4 v3, 0x2

    invoke-direct {v2, v3}, LTp;-><init>(I)V

    iput-object v2, v1, Lvy2;->b:Ljava/lang/Object;

    sput-object v1, Lvy2;->e:Lvy2;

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
    sget-object v0, Lvy2;->e:Lvy2;

    return-object v0
.end method


# virtual methods
.method public declared-synchronized a(Landroid/content/Context;)LTp;
    .locals 3

    monitor-enter p0

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p1, v0}, Lwx2;->a(Landroid/content/Context;Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/Config/Config;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v1

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v1

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getExpectedCollectionTimeSec(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v1

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getExpectedCollectionTimeSec(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-long v1, v1

    sput-wide v1, Lvy2;->c:J

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v1

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getMaxCollectionTimeSec(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Config;->getSettings()Lcom/speedchecker/android/sdk/Models/Config/Settings;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getMaxCollectionTimeSec(Landroid/content/Context;)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    int-to-long v0, v0

    sput-wide v0, Lvy2;->d:J

    :cond_1
    invoke-virtual {p0, p1}, Lvy2;->d(Landroid/content/Context;)Lorg/json/JSONObject;

    move-result-object v0

    invoke-virtual {p0, p1, v0}, Lvy2;->e(Landroid/content/Context;Lorg/json/JSONObject;)V

    iget-object p1, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast p1, LTp;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object p1

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized c(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 2

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lvy2;->a:Ljava/lang/Object;

    check-cast v0, LXx2;

    if-nez v0, :cond_0

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object p1

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object p1

    iput-object p1, p0, Lvy2;->a:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    new-instance p1, LGw2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p1, LGw2;->d:Ljava/lang/String;

    const-string p2, "pm_total_active_time"

    iput-object p2, p1, LGw2;->c:Ljava/lang/String;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p1, LGw2;->b:J

    iget-object p2, p0, Lvy2;->a:Ljava/lang/Object;

    check-cast p2, LXx2;

    const-string v0, "pm_total_active_time"

    invoke-virtual {p2, v0}, LXx2;->A(Ljava/lang/String;)V

    iget-object p2, p0, Lvy2;->a:Ljava/lang/Object;

    check-cast p2, LXx2;

    filled-new-array {p1}, [LGw2;

    move-result-object p1

    invoke-virtual {p2, p1}, LXx2;->n([LGw2;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized d(Landroid/content/Context;)Lorg/json/JSONObject;
    .locals 7

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lvy2;->a:Ljava/lang/Object;

    check-cast v0, LXx2;

    if-nez v0, :cond_0

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->d(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Room/AppDatabase;

    move-result-object v0

    invoke-virtual {v0}, Lcom/speedchecker/android/sdk/Room/AppDatabase;->c()LXx2;

    move-result-object v0

    iput-object v0, p0, Lvy2;->a:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_6

    :cond_0
    :goto_0
    iget-object v0, p0, Lvy2;->a:Ljava/lang/Object;

    check-cast v0, LXx2;

    const-string v1, "pm_total_active_time"

    invoke-virtual {v0, v1}, LXx2;->j(Ljava/lang/String;)Ljava/util/ArrayList;

    move-result-object v0

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v2, 0x0

    :try_start_1
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1

    new-instance v3, Lorg/json/JSONObject;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LGw2;

    iget-object v0, v0, LGw2;->d:Ljava/lang/String;

    invoke-direct {v3, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    move-object v1, v3

    goto :goto_1

    :catch_0
    move-exception v0

    :try_start_2
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_1
    :goto_1
    const-string v0, "init_time"

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-nez v0, :cond_2

    :try_start_3
    const-string v0, "init_time"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v1, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_2

    :catch_1
    move-exception v0

    :try_start_4
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_2
    :goto_2
    const-string v0, "counter"

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-nez v0, :cond_3

    :try_start_5
    const-string v0, "counter"

    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_2
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_3

    :catch_2
    move-exception v0

    :try_start_6
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :cond_3
    :goto_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :try_start_7
    const-string v0, "init_time"

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v3
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_3
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_4

    :catch_3
    move-exception v0

    :try_start_8
    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_4
    const-wide/32 v5, 0x5265c00

    add-long/2addr v3, v5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    cmp-long v0, v3, v5

    if-gez v0, :cond_4

    :try_start_9
    const-string v0, "init_time"

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v3

    invoke-virtual {v1, v0, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v0, "counter"

    invoke-virtual {v1, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    invoke-virtual {p0, p1, v1}, Lvy2;->c(Landroid/content/Context;Lorg/json/JSONObject;)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    goto :goto_5

    :catch_4
    move-exception p1

    :try_start_a
    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :cond_4
    :goto_5
    monitor-exit p0

    return-object v1

    :goto_6
    :try_start_b
    monitor-exit p0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    throw p1
.end method

.method public e(Landroid/content/Context;Lorg/json/JSONObject;)V
    .locals 11

    new-instance v0, LTp;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, LTp;-><init>(I)V

    iput-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    :try_start_0
    const-string v0, "counter"

    invoke-virtual {p2, v0}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    const-wide/16 v0, 0x0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    :try_start_1
    const-string v4, "init_time"

    invoke-virtual {p2, v4}, Lorg/json/JSONObject;->getLong(Ljava/lang/String;)J

    move-result-wide v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p2

    invoke-static {p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    const-wide/16 v6, 0x1

    add-long/2addr v4, v6

    sub-long/2addr v4, v2

    long-to-double v4, v4

    const-wide/high16 v6, 0x3ff0000000000000L    # 1.0

    mul-double/2addr v4, v6

    const-wide v6, 0x4194997000000000L    # 8.64E7

    div-double/2addr v4, v6

    sget-wide v6, Lvy2;->c:J

    long-to-double v6, v6

    mul-double/2addr v6, v4

    sget-wide v8, Lvy2;->d:J

    long-to-double v8, v8

    mul-double/2addr v8, v4

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v10, "setNewMode(): percentDay = "

    invoke-direct {p2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v4, v5}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v4, " | expectedCollectionTimeNow = "

    invoke-virtual {p2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v6, v7}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v4, " | collectedTimeSec = "

    const-string v5, " | maxCollectionTimeNow = "

    invoke-static {p2, v4, v0, v1, v5}, LLz;->x(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    invoke-virtual {p2, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v4, " | initTimestamp: "

    const-string v5, " | EXPECTED_COLLECTION_TIME_SEC: "

    invoke-static {p2, v4, v2, v3, v5}, LLz;->x(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    sget-wide v2, Lvy2;->c:J

    invoke-virtual {p2, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, " | MAX_COLLECTION_TIME_SEC: "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-wide v2, Lvy2;->d:J

    invoke-virtual {p2, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "PMModeHelper::"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    invoke-static {}, LOz2;->b()LOz2;

    move-result-object v2

    sget-object v3, LLz2;->v:LLz2;

    invoke-virtual {v2, p1, v3, p2}, LOz2;->d(Landroid/content/Context;LLz2;Ljava/lang/String;)V

    invoke-static {p1}, LSw2;->Q(Landroid/content/Context;)Ljava/lang/Boolean;

    move-result-object p1

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    goto :goto_2

    :cond_0
    move p1, p2

    :goto_2
    const/4 v2, 0x1

    if-nez p1, :cond_2

    long-to-double v3, v0

    cmpg-double p1, v3, v6

    if-gez p1, :cond_1

    goto :goto_3

    :cond_1
    iget-object p1, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast p1, LTp;

    iput-boolean p2, p1, LTp;->b:Z

    goto :goto_4

    :cond_2
    :goto_3
    iget-object p1, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast p1, LTp;

    iput-boolean v2, p1, LTp;->b:Z

    :goto_4
    long-to-double v0, v0

    cmpl-double p1, v0, v8

    if-ltz p1, :cond_3

    iget-object p1, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast p1, LTp;

    iput-boolean v2, p1, LTp;->c:Z

    goto :goto_5

    :cond_3
    iget-object p1, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast p1, LTp;

    iput-boolean p2, p1, LTp;->c:Z

    :goto_5
    return-void
.end method

.method public f()LhU;
    .locals 4

    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast v0, LhU;

    if-nez v0, :cond_6

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast v0, LhU;

    if-nez v0, :cond_4

    iget-object v0, p0, Lvy2;->a:Ljava/lang/Object;

    check-cast v0, Lty2;

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, Lqy0;

    const-string v1, "image_manager_disk_cache"

    iget-object v0, v0, Lqy0;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getCacheDir()Ljava/io/File;

    move-result-object v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move-object v3, v2

    goto :goto_0

    :cond_0
    new-instance v3, Ljava/io/File;

    invoke-direct {v3, v0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    :goto_0
    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {v3}, Ljava/io/File;->mkdirs()Z

    move-result v0

    if-eqz v0, :cond_3

    :cond_2
    new-instance v2, LyU;

    invoke-direct {v2, v3}, LyU;-><init>(Ljava/io/File;)V

    :cond_3
    :goto_1
    iput-object v2, p0, Lvy2;->b:Ljava/lang/Object;

    goto :goto_2

    :catchall_0
    move-exception v0

    goto :goto_3

    :cond_4
    :goto_2
    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast v0, LhU;

    if-nez v0, :cond_5

    new-instance v0, Lbz2;

    const/16 v1, 0x13

    invoke-direct {v0, v1}, Lbz2;-><init>(I)V

    iput-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    :cond_5
    monitor-exit p0

    goto :goto_4

    :goto_3
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_6
    :goto_4
    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    check-cast v0, LhU;

    return-object v0
.end method

.method public g(Landroid/content/Context;)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    if-nez v0, :cond_1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    if-nez v0, :cond_0

    iget-object v0, p0, Lvy2;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/B0;

    invoke-virtual {v0, p1}, Lio/sentry/B0;->c(Landroid/content/Context;)Ljava/lang/Object;

    move-result-object p1

    iput-object p1, p0, Lvy2;->b:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    goto :goto_2

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    :cond_1
    :goto_2
    iget-object p1, p0, Lvy2;->b:Ljava/lang/Object;

    return-object p1
.end method

.method public get()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    if-nez v0, :cond_1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    if-nez v0, :cond_0

    iget-object v0, p0, Lvy2;->a:Ljava/lang/Object;

    check-cast v0, LBh0;

    invoke-interface {v0}, LBh0;->get()Ljava/lang/Object;

    move-result-object v0

    const-string v1, "Argument must not be null"

    invoke-static {v0, v1}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit p0

    goto :goto_2

    :goto_1
    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    :goto_2
    iget-object v0, p0, Lvy2;->b:Ljava/lang/Object;

    return-object v0
.end method
