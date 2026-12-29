.class public final synthetic Ld9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Callable;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    iput p1, p0, Ld9;->a:I

    iput-object p2, p0, Ld9;->b:Ljava/lang/Object;

    iput-object p3, p0, Ld9;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final call()Ljava/lang/Object;
    .locals 7

    iget v0, p0, Ld9;->a:I

    const/16 v1, 0x200

    const/4 v2, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/ContentResolver;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Landroid/net/Uri;

    invoke-static {}, Lio/sentry/S1;->d()Lio/sentry/h0;

    move-result-object v2

    invoke-interface {v2}, Lio/sentry/h0;->j()Lio/sentry/U2;

    move-result-object v2

    invoke-virtual {v2}, Lio/sentry/U2;->getMaxAttachmentSize()J

    move-result-wide v2

    invoke-virtual {v0, v1}, Landroid/content/ContentResolver;->openInputStream(Landroid/net/Uri;)Ljava/io/InputStream;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0, v2, v3}, Lio/sentry/util/b;->l(Ljava/io/InputStream;J)[B

    move-result-object v0

    return-object v0

    :cond_0
    new-instance v0, Ljava/io/IOException;

    const-string v2, "Unable to open image attachment: "

    invoke-static {v1, v2}, LMm1;->n(Landroid/net/Uri;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/ScreenshotEventProcessor;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Bitmap;

    iget-object v0, v0, Lio/sentry/android/core/ScreenshotEventProcessor;->a:Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    invoke-static {v1, v0}, Lio/sentry/config/a;->f(Landroid/graphics/Bitmap;Lio/sentry/ILogger;)[B

    move-result-object v0

    return-object v0

    :pswitch_1
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/V;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v0, v0, Lio/sentry/android/core/V;->a:Landroid/content/Context;

    invoke-static {v0, v1}, Lio/sentry/android/core/Y;->c(Landroid/content/Context;Lio/sentry/android/core/SentryAndroidOptions;)Lio/sentry/android/core/Y;

    move-result-object v0

    return-object v0

    :pswitch_2
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/n0;

    iget-object v2, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v2, Lio/sentry/B2;

    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    :try_start_0
    new-instance v4, Ljava/io/BufferedWriter;

    new-instance v5, Ljava/io/OutputStreamWriter;

    sget-object v6, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v5, v3, v6}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v4, v5, v1}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-interface {v0, v2, v4}, Lio/sentry/n0;->c(Ljava/lang/Object;Ljava/io/Writer;)V

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catchall_1
    move-exception v0

    :try_start_3
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_0

    :catchall_2
    move-exception v1

    :try_start_4
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_0
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_1
    :try_start_5
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    goto :goto_2

    :catchall_3
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw v0

    :pswitch_3
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/n0;

    iget-object v2, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v2, Lio/sentry/clientreport/b;

    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    :try_start_6
    new-instance v4, Ljava/io/BufferedWriter;

    new-instance v5, Ljava/io/OutputStreamWriter;

    sget-object v6, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v5, v3, v6}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v4, v5, v1}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    :try_start_7
    invoke-interface {v0, v2, v4}, Lio/sentry/n0;->c(Ljava/lang/Object;Ljava/io/Writer;)V

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    :try_start_8
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_4

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object v0

    :catchall_4
    move-exception v0

    goto :goto_4

    :catchall_5
    move-exception v0

    :try_start_9
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_6

    goto :goto_3

    :catchall_6
    move-exception v1

    :try_start_a
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_3
    throw v0
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_4

    :goto_4
    :try_start_b
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_7

    goto :goto_5

    :catchall_7
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_5
    throw v0

    :pswitch_4
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/n0;

    iget-object v2, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v2, Lio/sentry/Y1;

    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    :try_start_c
    new-instance v4, Ljava/io/BufferedWriter;

    new-instance v5, Ljava/io/OutputStreamWriter;

    sget-object v6, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v5, v3, v6}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v4, v5, v1}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    :try_start_d
    invoke-interface {v0, v2, v4}, Lio/sentry/n0;->c(Ljava/lang/Object;Ljava/io/Writer;)V

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_9

    :try_start_e
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_8

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object v0

    :catchall_8
    move-exception v0

    goto :goto_7

    :catchall_9
    move-exception v0

    :try_start_f
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_a

    goto :goto_6

    :catchall_a
    move-exception v1

    :try_start_10
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_6
    throw v0
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    :goto_7
    :try_start_11
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_b

    goto :goto_8

    :catchall_b
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_8
    throw v0

    :pswitch_5
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/n0;

    iget-object v2, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v2, Lio/sentry/w2;

    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    :try_start_12
    new-instance v4, Ljava/io/BufferedWriter;

    new-instance v5, Ljava/io/OutputStreamWriter;

    sget-object v6, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v5, v3, v6}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v4, v5, v1}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_c

    :try_start_13
    invoke-interface {v0, v2, v4}, Lio/sentry/n0;->c(Ljava/lang/Object;Ljava/io/Writer;)V

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_d

    :try_start_14
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_c

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object v0

    :catchall_c
    move-exception v0

    goto :goto_a

    :catchall_d
    move-exception v0

    :try_start_15
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_e

    goto :goto_9

    :catchall_e
    move-exception v1

    :try_start_16
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_9
    throw v0
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_c

    :goto_a
    :try_start_17
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_f

    goto :goto_b

    :catchall_f
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_b
    throw v0

    :pswitch_6
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/n0;

    iget-object v2, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v2, Lio/sentry/f3;

    new-instance v3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    :try_start_18
    new-instance v4, Ljava/io/BufferedWriter;

    new-instance v5, Ljava/io/OutputStreamWriter;

    sget-object v6, Lio/sentry/i2;->d:Ljava/nio/charset/Charset;

    invoke-direct {v5, v3, v6}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;Ljava/nio/charset/Charset;)V

    invoke-direct {v4, v5, v1}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;I)V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_10

    :try_start_19
    invoke-interface {v0, v2, v4}, Lio/sentry/n0;->c(Ljava/lang/Object;Ljava/io/Writer;)V

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v0
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_11

    :try_start_1a
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_10

    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V

    return-object v0

    :catchall_10
    move-exception v0

    goto :goto_d

    :catchall_11
    move-exception v0

    :try_start_1b
    invoke-virtual {v4}, Ljava/io/Writer;->close()V
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_12

    goto :goto_c

    :catchall_12
    move-exception v1

    :try_start_1c
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_c
    throw v0
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_10

    :goto_d
    :try_start_1d
    invoke-virtual {v3}, Ljava/io/ByteArrayOutputStream;->close()V
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_13

    goto :goto_e

    :catchall_13
    move-exception v1

    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_e
    throw v0

    :pswitch_7
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/Callable;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Lte0;

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/executor/g;->a(Ljava/util/concurrent/Callable;Lte0;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_8
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Landroid/os/Bundle;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/firebase/FirebaseApp;

    const-string v3, "fetchTimeout"

    new-instance v4, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;

    invoke-direct {v4}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;-><init>()V

    const-string v5, "minimumFetchInterval"

    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-virtual {v0, v5}, Landroid/os/BaseBundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    double-to-long v5, v5

    invoke-virtual {v4, v5, v6}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;->setMinimumFetchIntervalInSeconds(J)Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;

    :cond_1
    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {v0, v3}, Landroid/os/BaseBundle;->getDouble(Ljava/lang/String;)D

    move-result-wide v5

    double-to-long v5, v5

    invoke-virtual {v4, v5, v6}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;->setFetchTimeoutInSeconds(J)Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;

    :cond_2
    invoke-static {v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->getInstance(Lcom/google/firebase/FirebaseApp;)Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;

    move-result-object v0

    invoke-virtual {v4}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings$Builder;->build()Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->setConfigSettingsAsync(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings;)Lcom/google/android/gms/tasks/Task;

    return-object v2

    :pswitch_9
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lcj2;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v0, v0, LJ2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lcom/google/firebase/analytics/FirebaseAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/firebase/analytics/FirebaseAnalytics;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/google/firebase/analytics/FirebaseAnalytics;->setUserId(Ljava/lang/String;)V

    return-object v2

    :pswitch_a
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lcj2;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Boolean;

    iget-object v0, v0, LJ2;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lcom/google/firebase/analytics/FirebaseAnalytics;->getInstance(Landroid/content/Context;)Lcom/google/firebase/analytics/FirebaseAnalytics;

    move-result-object v0

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v0, v1}, Lcom/google/firebase/analytics/FirebaseAnalytics;->setAnalyticsCollectionEnabled(Z)V

    return-object v2

    :pswitch_b
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/facebook/react/runtime/ReactHostImpl;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v2, v0, Lcom/facebook/react/runtime/ReactHostImpl;->z:Lr62;

    iget-object v3, v0, Lcom/facebook/react/runtime/ReactHostImpl;->d:Ljava/util/concurrent/Executor;

    if-eqz v2, :cond_3

    const-string v4, "reload()"

    const-string v5, "Waiting for destroy to finish, before reloading React Native."

    invoke-virtual {v0, v4, v5}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v4, LLz1;

    const/4 v5, 0x2

    invoke-direct {v4, v0, v1, v5}, LLz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;Ljava/lang/String;I)V

    invoke-virtual {v2, v4, v3}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v2

    if-nez v2, :cond_4

    :cond_3
    invoke-virtual {v0, v1}, Lcom/facebook/react/runtime/ReactHostImpl;->e(Ljava/lang/String;)Lr62;

    move-result-object v2

    :cond_4
    new-instance v1, LQz1;

    const/4 v4, 0x1

    invoke-direct {v1, v4}, LQz1;-><init>(I)V

    sget-object v4, LU51;->d:Lv9;

    invoke-virtual {v2, v1, v4}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v1

    new-instance v2, LPz1;

    const/4 v4, 0x3

    invoke-direct {v2, v0, v4}, LPz1;-><init>(Lcom/facebook/react/runtime/ReactHostImpl;I)V

    invoke-virtual {v1, v2, v3}, Lr62;->b(LxF;Ljava/util/concurrent/Executor;)Lr62;

    move-result-object v0

    return-object v0

    :pswitch_c
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Ljava/util/zip/ZipInputStream;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v2, v0, v1}, LzU0;->g(Landroid/content/Context;Ljava/util/zip/ZipInputStream;Ljava/lang/String;)LOU0;

    move-result-object v0

    return-object v0

    :pswitch_d
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Ljava/io/InputStream;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-static {v0, v1}, LzU0;->d(Ljava/io/InputStream;Ljava/lang/String;)LOU0;

    move-result-object v0

    return-object v0

    :pswitch_e
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, LlU0;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-boolean v3, v0, LlU0;->m:Z

    if-eqz v3, :cond_5

    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    sget-object v2, LzU0;->a:Ljava/util/HashMap;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "asset_"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, LzU0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)LOU0;

    move-result-object v0

    goto :goto_f

    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0, v1, v2}, LzU0;->b(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)LOU0;

    move-result-object v0

    :goto_f
    return-object v0

    :pswitch_f
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings;

    invoke-static {v0, v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->a(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigSettings;)Ljava/lang/Void;

    move-result-object v0

    return-object v0

    :pswitch_10
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/firebase/remoteconfig/CustomSignals;

    invoke-static {v0, v1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->c(Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;Lcom/google/firebase/remoteconfig/CustomSignals;)Ljava/lang/Void;

    move-result-object v0

    return-object v0

    :pswitch_11
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Landroid/content/Intent;

    invoke-static {v0, v1}, Lcom/google/firebase/messaging/FcmBroadcastProcessor;->b(Landroid/content/Context;Landroid/content/Intent;)Ljava/lang/Integer;

    move-result-object v0

    return-object v0

    :pswitch_12
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/internal/ConfigCacheClient;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Lcom/google/firebase/remoteconfig/internal/ConfigContainer;

    invoke-static {v0, v1}, Lcom/google/firebase/remoteconfig/internal/ConfigCacheClient;->b(Lcom/google/firebase/remoteconfig/internal/ConfigCacheClient;Lcom/google/firebase/remoteconfig/internal/ConfigContainer;)Ljava/lang/Void;

    move-result-object v0

    return-object v0

    :pswitch_13
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lor;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, LOs;

    const-string v3, "$key"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v0, Lor;->g:LxZ1;

    invoke-virtual {v3, v1}, LxZ1;->W(LOs;)V

    iget-object v0, v0, Lor;->a:LQ60;

    check-cast v0, LCU;

    iget-object v3, v0, LCU;->l:Ljava/lang/Object;

    monitor-enter v3

    :try_start_1e
    invoke-static {v1}, Lqh2;->S(LOs;)Ljava/util/ArrayList;

    move-result-object v1

    const/4 v4, 0x0

    :goto_10
    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v5

    if-ge v4, v5, :cond_6

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    iget-object v6, v0, LCU;->g:LsY;

    invoke-virtual {v6, v5}, LsY;->remove(Ljava/lang/String;)J

    iget-object v6, v0, LCU;->d:Ljava/util/HashSet;

    invoke-virtual {v6, v5}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z
    :try_end_1e
    .catch Ljava/io/IOException; {:try_start_1e .. :try_end_1e} :catch_0
    .catchall {:try_start_1e .. :try_end_1e} :catchall_14

    add-int/lit8 v4, v4, 0x1

    goto :goto_10

    :catchall_14
    move-exception v0

    goto :goto_11

    :catch_0
    move-exception v1

    :try_start_1f
    iget-object v0, v0, LCU;->i:LU81;

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_6
    monitor-exit v3

    return-object v2

    :goto_11
    monitor-exit v3
    :try_end_1f
    .catchall {:try_start_1f .. :try_end_1f} :catchall_14

    throw v0

    :pswitch_14
    iget-object v0, p0, Ld9;->b:Ljava/lang/Object;

    check-cast v0, Lcom/unity3d/ads/core/data/repository/AndroidDiagnosticEventRepository;

    iget-object v1, p0, Ld9;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    invoke-static {v0, v1}, Lcom/unity3d/ads/core/data/repository/AndroidDiagnosticEventRepository;->a(Lcom/unity3d/ads/core/data/repository/AndroidDiagnosticEventRepository;Ljava/util/List;)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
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
