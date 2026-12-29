.class public final Lio/sentry/android/core/A;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/transport/h;
.implements Lio/sentry/android/core/M;


# instance fields
.field public final a:Lio/sentry/android/core/SentryAndroidOptions;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 0

    iput-object p1, p0, Lio/sentry/android/core/A;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Long;
    .locals 3

    const-string v0, "last_anr_report"

    const-string v1, "ANR"

    iget-object v2, p0, Lio/sentry/android/core/A;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {v2, v0, v1}, Lio/sentry/android/core/cache/b;->n(Lio/sentry/U2;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/Long;

    move-result-object v0

    return-object v0
.end method

.method public b()Z
    .locals 1

    iget-object v0, p0, Lio/sentry/android/core/A;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/android/core/SentryAndroidOptions;->isReportHistoricalAnrs()Z

    move-result v0

    return v0
.end method

.method public c(Landroid/app/ApplicationExitInfo;Z)Lio/sentry/android/core/N;
    .locals 18

    move-object/from16 v1, p0

    iget-object v2, v1, Lio/sentry/android/core/A;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static/range {p1 .. p1}, LS2;->g(Landroid/app/ApplicationExitInfo;)J

    move-result-wide v7

    invoke-static/range {p1 .. p1}, LpA2;->t(Landroid/app/ApplicationExitInfo;)I

    move-result v0

    const/16 v3, 0x64

    if-eq v0, v3, :cond_0

    const/4 v0, 0x1

    :goto_0
    move v10, v0

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :goto_1
    :try_start_0
    invoke-static/range {p1 .. p1}, Lwt2;->i(Landroid/app/ApplicationExitInfo;)Ljava/io/InputStream;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_1

    :try_start_1
    new-instance v0, LsN;

    sget-object v4, Lio/sentry/android/core/E;->NO_DUMP:Lio/sentry/android/core/E;

    invoke-direct {v0, v4}, LsN;-><init>(Lio/sentry/android/core/E;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v3, :cond_5

    :try_start_2
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto/16 :goto_9

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :catchall_1
    move-exception v0

    move-object v4, v0

    goto/16 :goto_6

    :cond_1
    :try_start_3
    invoke-static {v3}, Lio/sentry/config/a;->M(Ljava/io/InputStream;)[B

    move-result-object v13
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    new-instance v3, Ljava/io/BufferedReader;

    new-instance v0, Ljava/io/InputStreamReader;

    new-instance v4, Ljava/io/ByteArrayInputStream;

    invoke-direct {v4, v13}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    invoke-direct {v0, v4}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v3, v0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :try_start_6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    :goto_2
    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    new-instance v5, Lio/sentry/android/core/internal/threaddump/a;

    invoke-direct {v5}, Ljava/lang/Object;-><init>()V

    iput-object v4, v5, Lio/sentry/android/core/internal/threaddump/a;->a:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    new-instance v4, Lio/sentry/android/core/internal/threaddump/b;

    invoke-direct {v4, v0}, Lio/sentry/android/core/internal/threaddump/b;-><init>(Ljava/util/ArrayList;)V

    new-instance v0, Lio/sentry/android/core/internal/threaddump/c;

    invoke-direct {v0, v2, v10}, Lio/sentry/android/core/internal/threaddump/c;-><init>(Lio/sentry/U2;Z)V

    invoke-virtual {v0, v4}, Lio/sentry/android/core/internal/threaddump/c;->d(Lio/sentry/android/core/internal/threaddump/b;)V

    iget-object v14, v0, Lio/sentry/android/core/internal/threaddump/c;->f:Ljava/util/ArrayList;

    new-instance v15, Ljava/util/ArrayList;

    iget-object v4, v0, Lio/sentry/android/core/internal/threaddump/c;->e:Ljava/util/HashMap;

    invoke-virtual {v4}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v4

    invoke-direct {v15, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iget-object v0, v0, Lio/sentry/android/core/internal/threaddump/c;->g:Lio/sentry/W1;

    iget-object v0, v0, Lio/sentry/W1;->b:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Lio/sentry/protocol/c;

    invoke-virtual {v14}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    new-instance v0, LsN;

    sget-object v4, Lio/sentry/android/core/E;->NO_DUMP:Lio/sentry/android/core/E;

    invoke-direct {v0, v4}, LsN;-><init>(Lio/sentry/android/core/E;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :try_start_7
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    goto :goto_9

    :catchall_2
    move-exception v0

    goto :goto_5

    :catchall_3
    move-exception v0

    move-object v4, v0

    goto :goto_3

    :cond_3
    :try_start_8
    new-instance v11, LsN;

    sget-object v12, Lio/sentry/android/core/E;->DUMP:Lio/sentry/android/core/E;

    const/16 v17, 0x7

    invoke-direct/range {v11 .. v17}, LsN;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :try_start_9
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    move-object v0, v11

    goto :goto_9

    :goto_3
    :try_start_a
    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    goto :goto_4

    :catchall_4
    move-exception v0

    :try_start_b
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_4
    throw v4
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    :goto_5
    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Failed to parse ANR thread dump"

    invoke-interface {v3, v4, v5, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, LsN;

    sget-object v3, Lio/sentry/android/core/E;->ERROR:Lio/sentry/android/core/E;

    invoke-direct {v0, v3, v13}, LsN;-><init>(Lio/sentry/android/core/E;[B)V

    goto :goto_9

    :goto_6
    if-eqz v3, :cond_4

    :try_start_c
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_5

    goto :goto_7

    :catchall_5
    move-exception v0

    :try_start_d
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_4
    :goto_7
    throw v4
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    :goto_8
    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v3

    sget-object v4, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v5, "Failed to read ANR thread dump"

    invoke-interface {v3, v4, v5, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    new-instance v0, LsN;

    sget-object v3, Lio/sentry/android/core/E;->NO_DUMP:Lio/sentry/android/core/E;

    invoke-direct {v0, v3}, LsN;-><init>(Lio/sentry/android/core/E;)V

    :cond_5
    :goto_9
    iget-object v3, v0, LsN;->b:Ljava/lang/Object;

    move-object v11, v3

    check-cast v11, Lio/sentry/android/core/E;

    sget-object v3, Lio/sentry/android/core/E;->NO_DUMP:Lio/sentry/android/core/E;

    if-ne v11, v3, :cond_6

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    invoke-static/range {p1 .. p1}, Lio/sentry/android/core/D;->b(Landroid/app/ApplicationExitInfo;)Ljava/lang/String;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v4, "Not reporting ANR event as there was no thread dump for the ANR %s"

    invoke-interface {v0, v2, v4, v3}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    const/4 v0, 0x0

    return-object v0

    :cond_6
    new-instance v3, Lio/sentry/android/core/C;

    invoke-virtual {v2}, Lio/sentry/U2;->getFlushTimeoutMillis()J

    move-result-wide v4

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v6

    move/from16 v9, p2

    invoke-direct/range {v3 .. v10}, Lio/sentry/android/core/C;-><init>(JLio/sentry/ILogger;JZZ)V

    invoke-static {v3}, Lio/sentry/util/b;->f(Ljava/lang/Object;)Lio/sentry/L;

    move-result-object v4

    new-instance v5, Lio/sentry/k2;

    invoke-direct {v5}, Lio/sentry/k2;-><init>()V

    sget-object v6, Lio/sentry/android/core/E;->ERROR:Lio/sentry/android/core/E;

    if-ne v11, v6, :cond_7

    new-instance v6, Lio/sentry/protocol/p;

    invoke-direct {v6}, Ljava/lang/Object;-><init>()V

    const-string v9, "Sentry Android SDK failed to parse system thread dump for this ANR. We recommend enabling [SentryOptions.isAttachAnrThreadDump] option to attach the thread dump as plain text and report this issue on GitHub."

    iput-object v9, v6, Lio/sentry/protocol/p;->a:Ljava/lang/String;

    iput-object v6, v5, Lio/sentry/k2;->q:Lio/sentry/protocol/p;

    goto :goto_a

    :cond_7
    sget-object v6, Lio/sentry/android/core/E;->DUMP:Lio/sentry/android/core/E;

    if-ne v11, v6, :cond_9

    iget-object v6, v0, LsN;->d:Ljava/lang/Object;

    check-cast v6, Ljava/util/List;

    new-instance v9, Lio/sentry/J0;

    invoke-direct {v9, v6}, Lio/sentry/J0;-><init>(Ljava/util/List;)V

    iput-object v9, v5, Lio/sentry/k2;->s:Lio/sentry/J0;

    iget-object v6, v0, LsN;->e:Ljava/lang/Object;

    check-cast v6, Ljava/util/ArrayList;

    if-eqz v6, :cond_8

    new-instance v9, Lio/sentry/protocol/f;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v9, v6}, Lio/sentry/protocol/f;->b(Ljava/util/List;)V

    iput-object v9, v5, Lio/sentry/Y1;->n:Lio/sentry/protocol/f;

    :cond_8
    iget-object v6, v0, LsN;->f:Ljava/lang/Object;

    check-cast v6, Lio/sentry/protocol/c;

    if-eqz v6, :cond_9

    iget-object v9, v5, Lio/sentry/Y1;->b:Lio/sentry/protocol/e;

    const-string v10, "art"

    invoke-virtual {v9, v6, v10}, Lio/sentry/protocol/e;->l(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    :cond_9
    :goto_a
    sget-object v6, Lio/sentry/t2;->FATAL:Lio/sentry/t2;

    iput-object v6, v5, Lio/sentry/k2;->u:Lio/sentry/t2;

    new-instance v6, Ljava/util/Date;

    invoke-direct {v6, v7, v8}, Ljava/util/Date;-><init>(J)V

    iput-object v6, v5, Lio/sentry/k2;->p:Ljava/util/Date;

    invoke-virtual {v2}, Lio/sentry/android/core/SentryAndroidOptions;->isAttachAnrThreadDump()Z

    move-result v2

    if-eqz v2, :cond_a

    iget-object v0, v0, LsN;->c:Ljava/lang/Object;

    check-cast v0, [B

    if-eqz v0, :cond_a

    new-instance v2, Lio/sentry/a;

    const-string v6, "thread-dump.txt"

    const-string v7, "text/plain"

    invoke-direct {v2, v0, v6, v7}, Lio/sentry/a;-><init>([BLjava/lang/String;Ljava/lang/String;)V

    iput-object v2, v4, Lio/sentry/L;->f:Lio/sentry/a;

    :cond_a
    new-instance v0, Lio/sentry/android/core/N;

    invoke-direct {v0, v5, v4, v3}, Lio/sentry/android/core/N;-><init>(Lio/sentry/k2;Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0
.end method

.method public d()I
    .locals 1

    const/4 v0, 0x6

    return v0
.end method

.method public e(J)V
    .locals 2

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    const-string p2, "last_anr_report"

    const-string v0, "ANR"

    iget-object v1, p0, Lio/sentry/android/core/A;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {v1, p1, p2, v0}, Lio/sentry/android/core/cache/b;->o(Lio/sentry/U2;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public getLabel()Ljava/lang/String;
    .locals 1

    const-string v0, "ANR"

    return-object v0
.end method

.method public isConnected()Z
    .locals 3

    iget-object v0, p0, Lio/sentry/android/core/A;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getConnectionStatusProvider()Lio/sentry/U;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/U;->z()Lio/sentry/S;

    move-result-object v0

    sget-object v1, Lio/sentry/android/core/z;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_0

    const/4 v2, 0x3

    if-eq v0, v2, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    return v1
.end method
