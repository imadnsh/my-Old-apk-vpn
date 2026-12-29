.class public final LNz2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public a:Ljava/lang/String;

.field public b:J

.field public c:J

.field public d:D

.field public e:D

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:J

.field public j:D

.field public k:Ljava/lang/String;

.field public l:Ljava/lang/String;

.field public m:D

.field public n:D

.field public o:I

.field public p:I

.field public q:J

.field public r:J

.field public s:J

.field public t:J

.field public u:J


# direct methods
.method public static a(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 18

    invoke-static/range {p0 .. p0}, LNx2;->c(Landroid/content/Context;)Lretrofit2/Response;

    move-result-object v0

    if-nez v0, :cond_0

    goto/16 :goto_8

    :cond_0
    invoke-virtual {v0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    if-eqz v0, :cond_e

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    goto/16 :goto_8

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const v0, 0x8000

    new-array v0, v0, [B

    const-string v2, "|"

    invoke-static {v2}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v3, p1

    invoke-virtual {v3, v2}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    array-length v3, v2

    const-string v4, ""

    const/4 v5, 0x0

    const-wide/16 v6, 0x4e20

    move v10, v5

    move-wide v8, v6

    move-object v6, v4

    move-object v7, v6

    :goto_0
    if-ge v10, v3, :cond_6

    aget-object v11, v2, v10

    const-string v12, "normalUrl="

    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_2

    const/16 v4, 0xa

    invoke-virtual {v11, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    :cond_2
    const-string v12, "lowUrl="

    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_3

    const/4 v6, 0x7

    invoke-virtual {v11, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v6

    :cond_3
    const-string v12, "highUrl="

    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    const/16 v13, 0x8

    if-eqz v12, :cond_4

    invoke-virtual {v11, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v7

    :cond_4
    const-string v12, "timeout="

    invoke-virtual {v11, v12}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_5

    invoke-virtual {v11, v13}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v8

    invoke-static {v8}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v8

    :cond_5
    add-int/lit8 v10, v10, 0x1

    goto :goto_0

    :cond_6
    const/4 v10, 0x0

    :try_start_0
    new-instance v11, Ljava/net/URL;

    invoke-direct {v11, v4}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v11

    check-cast v11, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_3
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v10, 0x1

    :try_start_1
    invoke-virtual {v11, v10}, Ljava/net/URLConnection;->setDoInput(Z)V

    invoke-virtual {v11, v5}, Ljava/net/URLConnection;->setDoOutput(Z)V

    const/16 v10, 0x1f40

    invoke-virtual {v11, v10}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    invoke-virtual {v11, v10}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const-string v10, "GET"

    invoke-virtual {v11, v10}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    invoke-virtual {v11, v5}, Ljava/net/URLConnection;->setDefaultUseCaches(Z)V

    invoke-virtual {v11, v5}, Ljava/net/URLConnection;->setUseCaches(Z)V

    const-string v5, "Connection"

    const-string v10, "close"

    invoke-virtual {v11, v5, v10}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v11}, LSw2;->r(Ljava/net/HttpURLConnection;)V

    invoke-virtual {v11}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v5

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v12

    const-wide/16 v14, 0x0

    :cond_7
    invoke-virtual {v5, v0}, Ljava/io/InputStream;->read([B)I

    move-result v10
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-wide/16 p0, 0x0

    const/4 v2, -0x1

    if-eq v10, v2, :cond_8

    int-to-long v2, v10

    add-long/2addr v14, v2

    :try_start_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    sub-long/2addr v2, v12

    const-wide/16 v16, 0x7d0

    cmp-long v10, v2, v16

    if-lez v10, :cond_7

    const-wide/16 v12, 0x8

    mul-long/2addr v14, v12

    long-to-double v12, v14

    long-to-double v2, v2

    const-wide/high16 v14, 0x3ff0000000000000L    # 1.0

    mul-double/2addr v2, v14

    div-double/2addr v12, v2

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v10, v11

    goto :goto_7

    :catch_0
    move-exception v0

    :goto_1
    move-wide/from16 v12, p0

    :goto_2
    move-object v10, v11

    goto :goto_4

    :cond_8
    move-wide/from16 v12, p0

    :goto_3
    :try_start_3
    invoke-virtual {v5}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    invoke-virtual {v11}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_5

    :catch_1
    move-exception v0

    goto :goto_2

    :catch_2
    move-exception v0

    const-wide/16 p0, 0x0

    goto :goto_1

    :catchall_1
    move-exception v0

    goto :goto_7

    :catch_3
    move-exception v0

    const-wide/16 p0, 0x0

    move-wide/from16 v12, p0

    :goto_4
    :try_start_4
    const-string v2, "|PlayingStatus=fail"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-eqz v10, :cond_9

    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_9
    :goto_5
    cmpl-double v0, v12, p0

    if-lez v0, :cond_c

    const-wide/high16 v0, 0x40c0000000000000L    # 8192.0

    cmpg-double v0, v12, v0

    if-gez v0, :cond_a

    move-object v4, v6

    :cond_a
    const-wide/high16 v0, 0x40d0000000000000L    # 16384.0

    cmpl-double v0, v12, v0

    if-lez v0, :cond_b

    goto :goto_6

    :cond_b
    move-object v7, v4

    :goto_6
    invoke-static {v7, v8, v9}, LNz2;->b(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_c
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :goto_7
    if-eqz v10, :cond_d

    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    :cond_d
    throw v0

    :cond_e
    :goto_8
    const-string v0, "|ERROR=GetServers"

    return-object v0
.end method

.method public static b(Ljava/lang/String;J)Ljava/lang/String;
    .locals 13

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    new-instance v3, LNz2;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const-wide/16 v4, 0x0

    iput-wide v4, v3, LNz2;->b:J

    iput-wide v4, v3, LNz2;->c:J

    const-wide/16 v6, 0x0

    iput-wide v6, v3, LNz2;->d:D

    iput-wide v6, v3, LNz2;->e:D

    const/4 v8, 0x0

    iput-boolean v8, v3, LNz2;->f:Z

    const/4 v9, 0x1

    iput-boolean v9, v3, LNz2;->g:Z

    iput-boolean v8, v3, LNz2;->h:Z

    iput-wide v4, v3, LNz2;->i:J

    iput-wide v6, v3, LNz2;->j:D

    iput-wide v6, v3, LNz2;->m:D

    iput-wide v6, v3, LNz2;->n:D

    iput v8, v3, LNz2;->o:I

    iput v8, v3, LNz2;->p:I

    iput-wide v4, v3, LNz2;->q:J

    iput-wide v4, v3, LNz2;->r:J

    iput-wide v4, v3, LNz2;->s:J

    iput-wide v4, v3, LNz2;->t:J

    iput-wide v4, v3, LNz2;->u:J

    iput-object p0, v3, LNz2;->a:Ljava/lang/String;

    new-instance p0, Ljava/lang/Thread;

    new-instance v9, LZn2;

    const/16 v10, 0x16

    invoke-direct {v9, v3, v10}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p0, v9}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {p0}, Ljava/lang/Thread;->start()V

    :goto_0
    iget-boolean p0, v3, LNz2;->g:Z

    if-eqz p0, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v9

    sub-long/2addr v9, v1

    cmp-long p0, v9, p1

    if-gez p0, :cond_0

    const-wide/16 v9, 0xc8

    invoke-static {v9, v10}, Ljava/lang/Thread;->sleep(J)V

    goto :goto_0

    :cond_0
    iget-wide v1, v3, LNz2;->n:D

    cmpl-double p0, v1, v6

    if-nez p0, :cond_1

    iget-wide v1, v3, LNz2;->b:J

    const-wide/16 v6, 0x8

    mul-long/2addr v1, v6

    long-to-double v1, v1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    long-to-double v6, v6

    iget-wide v9, v3, LNz2;->c:J

    long-to-double v9, v9

    const-wide/high16 v11, 0x3ff0000000000000L    # 1.0

    mul-double/2addr v9, v11

    sub-double/2addr v6, v9

    div-double/2addr v1, v6

    iput-wide v1, v3, LNz2;->n:D

    :cond_1
    iput-boolean v8, v3, LNz2;->g:Z

    iget-wide v1, v3, LNz2;->r:J

    cmp-long p0, v1, v4

    const-string v1, "|TimeBeforeFail="

    if-nez p0, :cond_2

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide p1, v3, LNz2;->s:J

    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "|PlayingStatus=fail"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_2
    iget-wide v6, v3, LNz2;->m:D

    iget-wide v9, v3, LNz2;->n:D

    invoke-static {v6, v7, v9, v10}, Ljava/lang/Math;->max(DD)D

    move-result-wide v6

    iget-wide v9, v3, LNz2;->r:J

    sub-long v9, p1, v9

    iget-wide v11, v3, LNz2;->t:J

    sub-long/2addr v9, v11

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v2, "|OptPlayerHeight="

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-wide v11, 0x40e1800000000000L    # 35840.0

    cmpl-double v2, v6, v11

    if-lez v2, :cond_3

    const/16 v2, 0x870

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_3
    const-wide/high16 v11, 0x40d0000000000000L    # 16384.0

    cmpl-double v2, v6, v11

    if-lez v2, :cond_4

    const/16 v2, 0x5a0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_4
    const-wide/high16 v11, 0x40c0000000000000L    # 8192.0

    cmpl-double v2, v6, v11

    if-lez v2, :cond_5

    const/16 v2, 0x438

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_5
    const-wide/high16 v11, 0x40b4000000000000L    # 5120.0

    cmpl-double v2, v6, v11

    if-lez v2, :cond_6

    const/16 v2, 0x2d0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_6
    const-wide/high16 v11, 0x40a4000000000000L    # 2560.0

    cmpl-double v2, v6, v11

    if-lez v2, :cond_7

    const/16 v2, 0x1e0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_7
    const-wide v11, 0x408fe00000000000L    # 1020.0

    cmpl-double v2, v6, v11

    if-lez v2, :cond_8

    const/16 v2, 0x168

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_8
    const-wide/high16 v11, 0x4070000000000000L    # 256.0

    cmpl-double v2, v6, v11

    if-lez v2, :cond_9

    const/16 v2, 0x90

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    goto :goto_1

    :cond_9
    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    :goto_1
    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v2, "|ttfb="

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v6, v3, LNz2;->q:J

    invoke-virtual {p0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, v3, LNz2;->k:Ljava/lang/String;

    invoke-static {p0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v6

    const-wide v11, 0x408f400000000000L    # 1000.0

    div-double/2addr v6, v11

    invoke-static {v6, v7}, LSw2;->e(D)Ljava/lang/String;

    move-result-object p0

    const-string v2, "|PlayingBitRate="

    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v2, "|VideoHeight="

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, v3, LNz2;->l:Ljava/lang/String;

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v6, v3, LNz2;->m:D

    invoke-static {v6, v7}, LSw2;->e(D)Ljava/lang/String;

    move-result-object p0

    const-string v2, "|PlayerStartDataRate="

    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v6, v3, LNz2;->n:D

    invoke-static {v6, v7}, LSw2;->e(D)Ljava/lang/String;

    move-result-object p0

    const-string v2, "|PlayerDataRate="

    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v2, "|StartTime="

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v6, v3, LNz2;->r:J

    invoke-virtual {p0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v2, "|PlayingFails="

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v3, LNz2;->o:I

    invoke-virtual {p0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v2, "|BytesRead="

    invoke-direct {p0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v6, v3, LNz2;->b:J

    invoke-virtual {p0, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p0, v3, LNz2;->o:I

    const-string v2, "|rebufferRate="

    const-string v6, "|rebufferTime="

    const-string v7, "|rebufferEvents="

    if-lez p0, :cond_b

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide p1, v3, LNz2;->s:J

    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "|FailsAtRebuffer=1|PlayingStatus=fail"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p0, v3, LNz2;->p:I

    if-nez p0, :cond_a

    const-string p0, "|rebufferEvents=1"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_2

    :cond_a
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p1, v3, LNz2;->p:I

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_2
    cmp-long p0, v9, v4

    if-ltz p0, :cond_e

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide p0, v3, LNz2;->t:J

    cmp-long p2, p0, v4

    if-lez p2, :cond_e

    long-to-double v3, v9

    long-to-double p0, p0

    div-double/2addr v3, p0

    invoke-static {v3, v4}, LSw2;->e(D)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto/16 :goto_5

    :cond_b
    iget p0, v3, LNz2;->p:I

    const-string v1, "|PlayingTime="

    if-nez p0, :cond_c

    const-string p0, "|rebufferTime=0"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v11, v3, LNz2;->r:J

    sub-long/2addr p1, v11

    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_3

    :cond_c
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide p1, v3, LNz2;->t:J

    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_3
    new-instance p0, Ljava/lang/StringBuilder;

    invoke-direct {p0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p1, v3, LNz2;->p:I

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, "|FailsAtRebuffer=0"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p0, v3, LNz2;->p:I

    if-lez p0, :cond_d

    iget-wide p0, v3, LNz2;->t:J

    cmp-long p2, p0, v4

    if-lez p2, :cond_d

    long-to-double v3, v9

    long-to-double p0, p0

    div-double/2addr v3, p0

    invoke-static {v3, v4}, LSw2;->e(D)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_4

    :cond_d
    const-string p0, "|rebufferRate=0"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_4
    const-string p0, "|PlayingStatus=success"

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_e
    :goto_5
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    const-string v0, "|"

    invoke-static {v0}, Ljava/util/regex/Pattern;->quote(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v0, p1

    const-wide/16 v1, 0x4e20

    const-string v3, ""

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v4, v0, :cond_3

    aget-object v6, p1, v4

    const-string v7, "url="

    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v3, 0x4

    invoke-virtual {v6, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v3

    :cond_0
    const-string v7, "timeout="

    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_1

    const/16 v1, 0x8

    invoke-virtual {v6, v1}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v1

    :cond_1
    const-string v7, "ignoreOperatorCheck="

    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_2

    const/16 v5, 0x14

    invoke-virtual {v6, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result v5

    :cond_2
    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_3
    if-nez v5, :cond_6

    invoke-static {p0}, LNx2;->c(Landroid/content/Context;)Lretrofit2/Response;

    move-result-object p0

    if-nez p0, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, Lretrofit2/Response;->body()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/List;

    if-eqz p0, :cond_5

    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result p0

    if-eqz p0, :cond_6

    :cond_5
    :goto_1
    const-string p0, "|ERROR=GetServers"

    return-object p0

    :cond_6
    invoke-static {v3, v1, v2}, LNz2;->b(Ljava/lang/String;J)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final d()V
    .locals 10

    iget-boolean v0, p0, LNz2;->f:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iget-wide v2, p0, LNz2;->u:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-lez v0, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-wide v4, p0, LNz2;->u:J

    sub-long/2addr v2, v4

    iget-wide v4, p0, LNz2;->t:J

    add-long/2addr v4, v2

    iput-wide v4, p0, LNz2;->t:J

    :cond_0
    iget-wide v2, p0, LNz2;->t:J

    long-to-double v2, v2

    iget-wide v4, p0, LNz2;->e:D

    mul-double/2addr v2, v4

    iput-wide v2, p0, LNz2;->j:D

    iget-wide v4, p0, LNz2;->b:J

    long-to-double v4, v4

    cmpl-double v0, v2, v4

    if-ltz v0, :cond_3

    const/4 v0, 0x0

    iput-boolean v0, p0, LNz2;->f:Z

    iget v0, p0, LNz2;->p:I

    add-int/2addr v0, v1

    iput v0, p0, LNz2;->p:I

    goto :goto_0

    :cond_1
    iget-boolean v0, p0, LNz2;->h:Z

    if-nez v0, :cond_2

    iget-wide v2, p0, LNz2;->b:J

    long-to-double v2, v2

    iget-wide v4, p0, LNz2;->d:D

    cmpl-double v0, v2, v4

    if-ltz v0, :cond_3

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iget-wide v4, p0, LNz2;->i:J

    sub-long/2addr v2, v4

    iput-wide v2, p0, LNz2;->r:J

    iget-wide v2, p0, LNz2;->b:J

    const-wide/16 v4, 0x8

    mul-long/2addr v2, v4

    long-to-double v2, v2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    long-to-double v4, v4

    iget-wide v6, p0, LNz2;->c:J

    long-to-double v6, v6

    const-wide/high16 v8, 0x3ff0000000000000L    # 1.0

    mul-double/2addr v6, v8

    sub-double/2addr v4, v6

    div-double/2addr v2, v4

    iput-wide v2, p0, LNz2;->m:D

    iput-boolean v1, p0, LNz2;->h:Z

    iput-boolean v1, p0, LNz2;->f:Z

    goto :goto_0

    :cond_2
    iget-wide v2, p0, LNz2;->b:J

    long-to-double v2, v2

    iget-wide v4, p0, LNz2;->j:D

    sub-double/2addr v2, v4

    iget-wide v4, p0, LNz2;->d:D

    cmpl-double v0, v2, v4

    if-ltz v0, :cond_3

    iput-boolean v1, p0, LNz2;->h:Z

    iput-boolean v1, p0, LNz2;->f:Z

    :cond_3
    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LNz2;->u:J

    return-void
.end method
