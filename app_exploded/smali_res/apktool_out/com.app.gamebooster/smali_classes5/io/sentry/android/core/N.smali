.class public final Lio/sentry/android/core/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/android/core/M;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 1

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lio/sentry/android/core/N;->a:Ljava/lang/Object;

    .line 4
    new-instance v0, LiV1;

    invoke-direct {v0, p2}, LiV1;-><init>(Lio/sentry/android/core/SentryAndroidOptions;)V

    iput-object v0, p0, Lio/sentry/android/core/N;->b:Ljava/lang/Object;

    .line 5
    iput-object p1, p0, Lio/sentry/android/core/N;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Lio/sentry/k2;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/android/core/N;->a:Ljava/lang/Object;

    iput-object p2, p0, Lio/sentry/android/core/N;->b:Ljava/lang/Object;

    iput-object p3, p0, Lio/sentry/android/core/N;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Long;
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/N;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    const-string v1, "last_tombstone_report"

    const-string v2, "Tombstone"

    invoke-static {v0, v1, v2}, Lio/sentry/android/core/cache/b;->n(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method

.method public b()Z
    .locals 1

    iget-object v0, p0, Lio/sentry/android/core/N;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/android/core/SentryAndroidOptions;->isReportHistoricalTombstones()Z

    move-result v0

    return v0
.end method

.method public c(Landroid/app/ApplicationExitInfo;Z)Lio/sentry/android/core/N;
    .locals 14

    iget-object v0, p0, Lio/sentry/android/core/N;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {v1}, Lio/sentry/android/core/SentryAndroidOptions;->isAttachRawTombstone()Z

    move-result v0

    invoke-static {p1}, Lwt2;->i(Landroid/app/ApplicationExitInfo;)Ljava/io/InputStream;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_1

    :try_start_1
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "No tombstone InputStream available for ApplicationExitInfo from %s"

    sget-object v6, Ljava/time/format/DateTimeFormatter;->ISO_INSTANT:Ljava/time/format/DateTimeFormatter;

    invoke-static {p1}, LS2;->g(Landroid/app/ApplicationExitInfo;)J

    move-result-wide v7

    invoke-static {v7, v8}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    move-result-object v7

    invoke-virtual {v6, v7}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v0, v4, v5, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v3, :cond_0

    :try_start_2
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-object v2

    :catchall_0
    move-exception v0

    goto/16 :goto_6

    :cond_0
    return-object v2

    :catchall_1
    move-exception v0

    move-object v4, v0

    goto/16 :goto_4

    :cond_1
    if-eqz v0, :cond_2

    :try_start_3
    invoke-static {v3}, Lio/sentry/config/a;->M(Ljava/io/InputStream;)[B

    move-result-object v4

    goto :goto_0

    :cond_2
    move-object v4, v2

    :goto_0
    if-eqz v0, :cond_3

    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, v4}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    goto :goto_1

    :cond_3
    move-object v0, v3

    :goto_1
    new-instance v5, Lio/sentry/android/core/internal/tombstone/c;

    invoke-virtual {v1}, Lio/sentry/U2;->getInAppIncludes()Ljava/util/List;

    move-result-object v6

    invoke-virtual {v1}, Lio/sentry/U2;->getInAppExcludes()Ljava/util/List;

    move-result-object v7

    iget-object v8, p0, Lio/sentry/android/core/N;->c:Ljava/lang/Object;

    check-cast v8, Landroid/content/Context;

    invoke-virtual {v8}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v8

    iget-object v8, v8, Landroid/content/pm/ApplicationInfo;->nativeLibraryDir:Ljava/lang/String;

    invoke-direct {v5, v0, v6, v7, v8}, Lio/sentry/android/core/internal/tombstone/c;-><init>(Ljava/io/InputStream;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v5}, Lio/sentry/android/core/internal/tombstone/c;->c()Lio/sentry/k2;

    move-result-object v6
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    :try_start_5
    invoke-virtual {v5}, Lio/sentry/android/core/internal/tombstone/c;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    invoke-static {p1}, LS2;->g(Landroid/app/ApplicationExitInfo;)J

    move-result-wide v11

    new-instance p1, Ljava/util/Date;

    invoke-direct {p1, v11, v12}, Ljava/util/Date;-><init>(J)V

    iput-object p1, v6, Lio/sentry/k2;->p:Ljava/util/Date;

    new-instance v7, Lio/sentry/android/core/R0;

    invoke-virtual {v1}, Lio/sentry/U2;->getFlushTimeoutMillis()J

    move-result-wide v8

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v10

    move/from16 v13, p2

    invoke-direct/range {v7 .. v13}, Lio/sentry/android/core/R0;-><init>(JLio/sentry/ILogger;JZ)V

    invoke-static {v7}, Lio/sentry/util/b;->f(Ljava/lang/Object;)Lio/sentry/L;

    move-result-object p1

    if-eqz v4, :cond_4

    new-instance v0, Lio/sentry/a;

    const-string v2, "tombstone.pb"

    const-string v3, "application/x-protobuf"

    invoke-direct {v0, v4, v2, v3}, Lio/sentry/a;-><init>([BLjava/lang/String;Ljava/lang/String;)V

    iput-object v0, p1, Lio/sentry/L;->g:Lio/sentry/a;

    :cond_4
    :try_start_7
    invoke-virtual {p0, v11, v12, v6, p1}, Lio/sentry/android/core/N;->f(JLio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;

    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    if-eqz v0, :cond_5

    move-object v6, v0

    goto :goto_2

    :catchall_2
    move-exception v0

    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v3, "Failed to merge native event with tombstone, continuing without merge: %s"

    invoke-interface {v1, v2, v3, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_5
    :goto_2
    new-instance v0, Lio/sentry/android/core/N;

    invoke-direct {v0, v6, p1, v7}, Lio/sentry/android/core/N;-><init>(Lio/sentry/k2;Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :catchall_3
    move-exception v0

    move-object v4, v0

    :try_start_8
    invoke-virtual {v5}, Lio/sentry/android/core/internal/tombstone/c;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    goto :goto_3

    :catchall_4
    move-exception v0

    :try_start_9
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :goto_4
    if-eqz v3, :cond_6

    :try_start_a
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_5

    goto :goto_5

    :catchall_5
    move-exception v0

    :try_start_b
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_6
    :goto_5
    throw v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    :goto_6
    invoke-virtual {v1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    sget-object v4, Ljava/time/format/DateTimeFormatter;->ISO_INSTANT:Ljava/time/format/DateTimeFormatter;

    invoke-static {p1}, LS2;->g(Landroid/app/ApplicationExitInfo;)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    move-result-object p1

    invoke-virtual {v4, p1}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    filled-new-array {p1, v0}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "Failed to parse tombstone from %s: %s"

    invoke-interface {v1, v3, v0, p1}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v2
.end method

.method public d()I
    .locals 1

    const/4 v0, 0x5

    return v0
.end method

.method public e(J)V
    .locals 2

    iget-object v0, p0, Lio/sentry/android/core/N;->a:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p2, "last_tombstone_report"

    const-string v1, "Tombstone"

    invoke-static {v0, p1, p2, v1}, Lio/sentry/android/core/cache/b;->o(Lio/sentry/U2;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public f(JLio/sentry/k2;Lio/sentry/L;)Lio/sentry/k2;
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v2, p3

    iget-object v0, v1, Lio/sentry/android/core/N;->a:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v0, v1, Lio/sentry/android/core/N;->b:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, LiV1;

    iget-object v0, v4, LiV1;->d:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, Ljava/util/ArrayList;

    iget-object v0, v4, LiV1;->c:Ljava/lang/Object;

    move-object v6, v0

    check-cast v6, Lio/sentry/android/core/SentryAndroidOptions;

    iget-boolean v0, v4, LiV1;->b:Z

    const/4 v8, 0x0

    if-eqz v0, :cond_0

    :goto_0
    move-object/from16 v20, v6

    const/16 v16, 0x0

    goto/16 :goto_f

    :cond_0
    const/4 v9, 0x1

    iput-boolean v9, v4, LiV1;->b:Z

    invoke-virtual {v6}, Lio/sentry/U2;->getOutboxPath()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    invoke-virtual {v6}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v9, "Outbox path is null, skipping native event collection."

    new-array v10, v8, [Ljava/lang/Object;

    invoke-interface {v0, v4, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    new-instance v10, Ljava/io/File;

    invoke-direct {v10, v0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v10

    if-nez v10, :cond_2

    invoke-virtual {v6}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v9, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v10, "Outbox path is not a directory or an I/O error occurred: %s"

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-interface {v4, v9, v10, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    array-length v0, v10

    if-nez v0, :cond_3

    invoke-virtual {v6}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v9, "No envelope files found in outbox."

    new-array v10, v8, [Ljava/lang/Object;

    invoke-interface {v0, v4, v9, v10}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-virtual {v6}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v11, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    array-length v12, v10

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    filled-new-array {v12}, [Ljava/lang/Object;

    move-result-object v12

    const-string v13, "Scanning %d files in outbox for native events."

    invoke-interface {v0, v11, v13, v12}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    array-length v11, v10

    move v12, v8

    :goto_1
    if-ge v12, v11, :cond_14

    aget-object v13, v10, v12

    invoke-virtual {v13}, Ljava/io/File;->isFile()Z

    move-result v0

    if-eqz v0, :cond_12

    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_12

    const-string v14, "session"

    invoke-virtual {v0, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v14

    if-nez v14, :cond_12

    const-string v14, "previous_session"

    invoke-virtual {v0, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v14

    if-nez v14, :cond_12

    const-string v14, "startup_crash"

    invoke-virtual {v0, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_12

    :try_start_0
    new-instance v14, Ljava/io/BufferedInputStream;

    new-instance v0, Ljava/io/FileInputStream;

    invoke-direct {v0, v13}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-direct {v14, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_6

    move v0, v8

    :goto_2
    :try_start_1
    invoke-virtual {v14}, Ljava/io/InputStream;->read()I

    move-result v15
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    const/16 v16, 0x0

    const/16 v7, 0xa

    move/from16 v17, v9

    const/4 v9, -0x1

    if-eq v15, v9, :cond_5

    add-int/lit8 v0, v0, 0x1

    if-ne v15, v7, :cond_4

    goto :goto_3

    :cond_4
    move/from16 v9, v17

    goto :goto_2

    :cond_5
    if-lez v0, :cond_6

    goto :goto_3

    :cond_6
    move v0, v9

    :goto_3
    if-gez v0, :cond_7

    :try_start_2
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move-object/from16 v20, v6

    :goto_4
    move-object/from16 v0, v16

    goto/16 :goto_d

    :catchall_0
    move-exception v0

    move-object/from16 v20, v6

    goto/16 :goto_c

    :cond_7
    int-to-long v7, v0

    :goto_5
    const-wide/32 v18, 0xc800000

    cmp-long v0, v7, v18

    if-gez v0, :cond_b

    :try_start_3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    :goto_6
    invoke-virtual {v14}, Ljava/io/InputStream;->read()I

    move-result v15

    if-eq v15, v9, :cond_9

    const/16 v9, 0xa

    if-ne v15, v9, :cond_8

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_8
    int-to-char v9, v15

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    const/4 v9, -0x1

    goto :goto_6

    :cond_9
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I

    move-result v9

    if-lez v9, :cond_a

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto :goto_7

    :cond_a
    move-object/from16 v0, v16

    :goto_7
    if-eqz v0, :cond_b

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_c

    :cond_b
    move-object/from16 v20, v6

    goto :goto_9

    :cond_c
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v9
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    add-int/lit8 v9, v9, 0x1

    move-object/from16 v20, v6

    move-wide/from16 v21, v7

    int-to-long v6, v9

    add-long v7, v21, v6

    :try_start_4
    invoke-virtual {v4, v0}, LiV1;->o(Ljava/lang/String;)LFr;

    move-result-object v0

    if-nez v0, :cond_d

    goto :goto_9

    :cond_d
    iget v6, v0, LFr;->b:I

    const-string v9, "event"

    iget-object v0, v0, LFr;->c:Ljava/lang/String;

    invoke-virtual {v9, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-virtual {v4, v14, v6, v13}, LiV1;->g(Ljava/io/BufferedInputStream;ILjava/io/File;)Lio/sentry/android/core/j0;

    move-result-object v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    if-eqz v0, :cond_f

    :try_start_5
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_d

    :catchall_1
    move-exception v0

    goto :goto_c

    :catchall_2
    move-exception v0

    :goto_8
    move-object v1, v0

    goto :goto_a

    :cond_e
    int-to-long v0, v6

    :try_start_6
    invoke-static {v14, v0, v1}, LiV1;->p(Ljava/io/BufferedInputStream;J)V

    :cond_f
    int-to-long v0, v6

    add-long/2addr v7, v0

    invoke-virtual {v14}, Ljava/io/InputStream;->read()I

    move-result v0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    const/4 v1, -0x1

    if-ne v0, v1, :cond_10

    goto :goto_9

    :cond_10
    const-wide/16 v21, 0x1

    add-long v7, v7, v21

    const/16 v9, 0xa

    if-eq v0, v9, :cond_11

    goto :goto_9

    :cond_11
    move v9, v1

    move-object/from16 v6, v20

    move-object/from16 v1, p0

    goto/16 :goto_5

    :catchall_3
    move-exception v0

    move-object/from16 v20, v6

    goto :goto_8

    :goto_9
    :try_start_7
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    goto/16 :goto_4

    :catchall_4
    move-exception v0

    move-object/from16 v20, v6

    move/from16 v17, v9

    const/16 v16, 0x0

    goto :goto_8

    :goto_a
    :try_start_8
    invoke-virtual {v14}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    goto :goto_b

    :catchall_5
    move-exception v0

    :try_start_9
    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_b
    throw v1
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :catchall_6
    move-exception v0

    move-object/from16 v20, v6

    move/from16 v17, v9

    const/16 v16, 0x0

    :goto_c
    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v13}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    const-string v8, "Error extracting metadata from envelope file: %s"

    invoke-interface {v1, v6, v0, v8, v7}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    goto/16 :goto_4

    :goto_d
    if-eqz v0, :cond_13

    invoke-virtual {v5, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v1

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v13}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    iget-wide v8, v0, Lio/sentry/android/core/j0;->b:J

    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    filled-new-array {v7, v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v7, "Found native event in outbox: %s (timestamp: %d)"

    invoke-interface {v1, v6, v7, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_e

    :cond_12
    move-object/from16 v20, v6

    move/from16 v17, v9

    const/16 v16, 0x0

    :cond_13
    :goto_e
    add-int/lit8 v12, v12, 0x1

    move-object/from16 v1, p0

    move/from16 v9, v17

    move-object/from16 v6, v20

    const/4 v8, 0x0

    goto/16 :goto_1

    :cond_14
    move-object/from16 v20, v6

    const/16 v16, 0x0

    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    const-string v6, "Collected %d native events from outbox."

    invoke-interface {v0, v1, v6, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_f
    invoke-virtual {v5}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_15
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1a

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lio/sentry/android/core/j0;

    iget-wide v6, v1, Lio/sentry/android/core/j0;->b:J

    sub-long v6, p1, v6

    invoke-static {v6, v7}, Ljava/lang/Math;->abs(J)J

    move-result-wide v6

    const-wide/16 v8, 0x1388

    cmp-long v4, v6, v8

    if-gtz v4, :cond_15

    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    const-string v7, "Matched native event by timestamp (diff: %d ms)"

    invoke-interface {v0, v4, v7, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {v5, v1}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v1, v1, Lio/sentry/android/core/j0;->a:Ljava/io/File;

    :try_start_a
    new-instance v4, Ljava/io/BufferedInputStream;

    new-instance v0, Ljava/io/FileInputStream;

    invoke-direct {v0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V

    invoke-direct {v4, v0}, Ljava/io/BufferedInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    :try_start_b
    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getEnvelopeReader()Lio/sentry/X;

    move-result-object v0

    invoke-interface {v0, v4}, Lio/sentry/X;->a(Ljava/io/InputStream;)Lio/sentry/internal/debugmeta/c;

    move-result-object v0
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_8

    if-nez v0, :cond_17

    :cond_16
    :try_start_c
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_7

    goto/16 :goto_16

    :catchall_7
    move-exception v0

    goto/16 :goto_15

    :cond_17
    :try_start_d
    iget-object v5, v0, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast v5, Ljava/lang/Iterable;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_10
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_16

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/i2;

    sget-object v7, Lio/sentry/s2;->Event:Lio/sentry/s2;

    iget-object v8, v6, Lio/sentry/i2;->a:Lio/sentry/j2;

    iget-object v8, v8, Lio/sentry/j2;->e:Lio/sentry/s2;

    invoke-virtual {v7, v8}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_18

    goto :goto_10

    :cond_18
    new-instance v7, Ljava/io/BufferedReader;

    new-instance v8, Ljava/io/InputStreamReader;

    new-instance v9, Ljava/io/ByteArrayInputStream;

    invoke-virtual {v6}, Lio/sentry/i2;->g()[B

    move-result-object v6

    invoke-direct {v9, v6}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    sget-object v6, Ljava/nio/charset/StandardCharsets;->UTF_8:Ljava/nio/charset/Charset;

    invoke-direct {v8, v9, v6}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v7, v8}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    :try_start_e
    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getSerializer()Lio/sentry/n0;

    move-result-object v6

    const-class v8, Lio/sentry/k2;

    invoke-interface {v6, v7, v8}, Lio/sentry/n0;->d(Ljava/io/Reader;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/k2;

    if-eqz v6, :cond_19

    const-string v8, "native"

    iget-object v9, v6, Lio/sentry/Y1;->h:Ljava/lang/String;

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_19

    new-instance v5, Lio/sentry/android/core/N;

    invoke-direct {v5, v6, v1, v0}, Lio/sentry/android/core/N;-><init>(Lio/sentry/k2;Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_9

    :try_start_f
    invoke-virtual {v7}, Ljava/io/Reader;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    :try_start_10
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_7

    goto :goto_17

    :catchall_8
    move-exception v0

    move-object v5, v0

    goto :goto_13

    :catchall_9
    move-exception v0

    move-object v5, v0

    goto :goto_11

    :cond_19
    :try_start_11
    invoke-virtual {v7}, Ljava/io/Reader;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    goto :goto_10

    :goto_11
    :try_start_12
    invoke-virtual {v7}, Ljava/io/Reader;->close()V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_a

    goto :goto_12

    :catchall_a
    move-exception v0

    :try_start_13
    invoke-virtual {v5, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_12
    throw v5
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    :goto_13
    :try_start_14
    invoke-virtual {v4}, Ljava/io/InputStream;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_b

    goto :goto_14

    :catchall_b
    move-exception v0

    :try_start_15
    invoke-virtual {v5, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_14
    throw v5
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_7

    :goto_15
    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v5, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v6, "Error loading envelope file: %s"

    invoke-interface {v4, v5, v0, v6, v1}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_1a
    :goto_16
    move-object/from16 v5, v16

    :goto_17
    if-nez v5, :cond_1b

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v2, "No matching native event found for tombstone."

    const/4 v15, 0x0

    new-array v3, v15, [Ljava/lang/Object;

    invoke-interface {v0, v1, v2, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v16

    :cond_1b
    iget-object v0, v5, Lio/sentry/android/core/N;->b:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/io/File;

    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v4, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/Object;

    move-result-object v6

    const-string v7, "Found matching native event for tombstone, removing from outbox: %s"

    invoke-interface {v0, v4, v7, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :try_start_16
    invoke-virtual {v1}, Ljava/io/File;->delete()Z

    move-result v0

    if-eqz v0, :cond_23

    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    const-string v6, "Deleted native event file from outbox: %s"

    invoke-virtual {v1}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v7

    filled-new-array {v7}, [Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v0, v4, v6, v7}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_e

    iget-object v0, v5, Lio/sentry/android/core/N;->a:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Lio/sentry/k2;

    invoke-virtual {v2}, Lio/sentry/k2;->d()Ljava/util/ArrayList;

    move-result-object v0

    iget-object v4, v2, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    invoke-virtual {v2}, Lio/sentry/k2;->e()Ljava/util/ArrayList;

    move-result-object v6

    if-eqz v0, :cond_1f

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_1f

    if-eqz v4, :cond_1f

    if-eqz v6, :cond_1f

    const/4 v15, 0x0

    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lio/sentry/protocol/v;

    iget-object v7, v7, Lio/sentry/protocol/v;->f:Lio/sentry/protocol/o;

    if-eqz v7, :cond_1c

    sget-object v8, Lio/sentry/android/core/internal/tombstone/a;->TOMBSTONE_MERGED:Lio/sentry/android/core/internal/tombstone/a;

    invoke-virtual {v8}, Lio/sentry/android/core/internal/tombstone/a;->getValue()Ljava/lang/String;

    move-result-object v8

    iput-object v8, v7, Lio/sentry/protocol/o;->a:Ljava/lang/String;

    :cond_1c
    iget-object v7, v1, Lio/sentry/k2;->q:Lio/sentry/protocol/p;

    if-eqz v7, :cond_1d

    iget-object v7, v7, Lio/sentry/protocol/p;->b:Ljava/lang/String;

    if-eqz v7, :cond_1d

    invoke-virtual {v7}, Ljava/lang/String;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_1e

    :cond_1d
    iget-object v2, v2, Lio/sentry/k2;->q:Lio/sentry/protocol/p;

    iput-object v2, v1, Lio/sentry/k2;->q:Lio/sentry/protocol/p;

    :cond_1e
    new-instance v2, Lio/sentry/J0;

    invoke-direct {v2, v0}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v2, v1, Lio/sentry/k2;->t:Lio/sentry/J0;

    iput-object v4, v1, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    new-instance v0, Lio/sentry/J0;

    invoke-direct {v0, v6}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v0, v1, Lio/sentry/k2;->s:Lio/sentry/J0;

    :cond_1f
    iget-object v0, v5, Lio/sentry/android/core/N;->c:Ljava/lang/Object;

    check-cast v0, Lio/sentry/internal/debugmeta/c;

    iget-object v0, v0, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_18
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_22

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/i2;

    :try_start_17
    iget-object v4, v0, Lio/sentry/i2;->a:Lio/sentry/j2;

    iget-object v5, v4, Lio/sentry/j2;->c:Ljava/lang/String;

    iget-object v4, v4, Lio/sentry/j2;->e:Lio/sentry/s2;

    sget-object v6, Lio/sentry/s2;->Attachment:Lio/sentry/s2;

    if-ne v4, v6, :cond_20

    if-nez v5, :cond_21

    :cond_20
    move-object/from16 v5, p4

    goto :goto_18

    :cond_21
    new-instance v4, Lio/sentry/a;

    invoke-virtual {v0}, Lio/sentry/i2;->g()[B

    move-result-object v6

    iget-object v0, v0, Lio/sentry/i2;->a:Lio/sentry/j2;

    iget-object v7, v0, Lio/sentry/j2;->a:Ljava/lang/String;

    iget-object v0, v0, Lio/sentry/j2;->h:Ljava/lang/String;

    invoke-direct {v4, v6, v5, v7, v0}, Lio/sentry/a;-><init>([BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_d

    move-object/from16 v5, p4

    :try_start_18
    iget-object v0, v5, Lio/sentry/L;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_c

    goto :goto_18

    :catchall_c
    move-exception v0

    goto :goto_19

    :catchall_d
    move-exception v0

    move-object/from16 v5, p4

    :goto_19
    invoke-virtual {v3}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v4

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v7, "Failed to process envelope item: %s"

    invoke-interface {v4, v6, v7, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_18

    :cond_22
    return-object v1

    :catchall_e
    move-exception v0

    goto :goto_1a

    :cond_23
    :try_start_19
    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Failed to delete native event file: %s"

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v4

    filled-new-array {v4}, [Ljava/lang/Object;

    move-result-object v4

    invoke-interface {v0, v2, v3, v4}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_e

    goto :goto_1b

    :goto_1a
    invoke-virtual/range {v20 .. v20}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->ERROR:Lio/sentry/t2;

    invoke-virtual {v1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v4, "Error deleting native event file: %s"

    invoke-interface {v2, v3, v0, v4, v1}, Lio/sentry/ILogger;->d(Lio/sentry/t2;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_1b
    return-object v16
.end method

.method public getLabel()Ljava/lang/String;
    .locals 1

    const-string v0, "Tombstone"

    return-object v0
.end method
