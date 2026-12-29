.class public final synthetic Lm;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Yc;
.implements Lwt;
.implements Lcom/google/android/gms/tasks/OnSuccessListener;
.implements Lcr0;
.implements LOe0;
.implements Lcom/google/android/gms/tasks/SuccessContinuation;
.implements Lexpo/modules/kotlin/jni/JNINoArgsFunctionBody;
.implements Lpm0;
.implements LCO1;
.implements Landroidx/media3/common/util/ListenerSet$Event;
.implements LlQ;
.implements Lcom/ironsource/D;
.implements Lcom/google/android/gms/tasks/Continuation;
.implements LOn;
.implements LRq1;
.implements Lexpo/modules/kotlin/jni/JNIFunctionBody;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LN7;LYP0;LhY0;Ljava/io/IOException;Z)V
    .locals 0

    .line 1
    const/16 p1, 0x13

    iput p1, p0, Lm;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p3, p0, Lm;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LN7;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Lm;->a:I

    iput-object p2, p0, Lm;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LN7;Ljava/lang/Object;J)V
    .locals 0

    .line 3
    const/16 p1, 0x12

    iput p1, p0, Lm;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lm;->b:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;I)V
    .locals 0

    .line 4
    iput p2, p0, Lm;->a:I

    iput-object p1, p0, Lm;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;
    .locals 1

    .line 1
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/F6;

    invoke-static {v0, p1, p2}, Lcom/ironsource/F6;->c(Lcom/ironsource/F6;Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;

    move-result-object p1

    return-object p1
.end method

.method public a(ILandroidx/media3/common/TrackGroup;[I)LgG1;
    .locals 7

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    move-object v5, v0

    check-cast v5, LhQ;

    .line 3
    invoke-static {}, Lns0;->n()Lis0;

    move-result-object v0

    const/4 v1, 0x0

    move v4, v1

    .line 4
    :goto_0
    iget v1, p2, Landroidx/media3/common/TrackGroup;->length:I

    if-ge v4, v1, :cond_0

    .line 5
    new-instance v1, LeQ;

    aget v6, p3, v4

    move v2, p1

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, LeQ;-><init>(ILandroidx/media3/common/TrackGroup;ILhQ;I)V

    .line 6
    invoke-virtual {v0, v1}, Les0;->a(Ljava/lang/Object;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 7
    :cond_0
    invoke-virtual {v0}, Lis0;->g()LgG1;

    move-result-object p1

    return-object p1
.end method

.method public a(Z)V
    .locals 1

    .line 2
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/ironsource/A9;

    invoke-static {v0, p1}, Lcom/ironsource/A9;->c(Lcom/ironsource/A9;Z)V

    return-void
.end method

.method public apply(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LDg;

    check-cast p1, Lcom/applovin/impl/m5;

    invoke-static {v0, p1}, Lcom/applovin/impl/sdk/nativeAd/AppLovinNativeAdImpl;->u(LDg;Lcom/applovin/impl/m5;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public apply(Ljava/lang/Object;)Z
    .locals 2

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Landroid/net/Uri;

    check-cast p1, LOs;

    .line 2
    const-string v1, "$uri"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "key"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-interface {p1, v0}, LOs;->b(Landroid/net/Uri;)Z

    move-result p1

    return p1
.end method

.method public attachCompleter(Lut;)Ljava/lang/Object;
    .locals 4

    iget v0, p0, Lm;->a:I

    sparse-switch v0, :sswitch_data_0

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LxZ1;

    iget-object v0, v0, LxZ1;->b:Ljava/lang/Object;

    check-cast v0, LFr;

    invoke-virtual {v0}, LFr;->a()Landroidx/javascriptengine/IsolateTerminatedException;

    move-result-object v0

    invoke-virtual {p1, v0}, Lut;->b(Ljava/lang/Throwable;)V

    const-string p1, "evaluateJavascript Future"

    return-object p1

    :sswitch_0
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LvQ;

    new-instance v1, Le3;

    const/16 v2, 0xb

    invoke-direct {v1, v2, p1, v0}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, LnB0;->A(Lkotlin/jvm/functions/Function1;)LRU;

    const-string p1, "Deferred.asListenableFuture"

    return-object p1

    :sswitch_1
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Workers/ConfigWorker;

    new-instance v1, Lvc0;

    invoke-virtual {v0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LHs2;->b(Landroid/content/Context;)Landroid/app/Notification;

    move-result-object v0

    const/4 v2, 0x0

    const/16 v3, 0x65

    invoke-direct {v1, v3, v0, v2}, Lvc0;-><init>(ILandroid/app/Notification;I)V

    invoke-virtual {p1, v1}, Lut;->a(Ljava/lang/Object;)V

    const-string p1, "Completer"

    return-object p1

    :sswitch_2
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Workers/BackupWorker;

    new-instance v1, Lvc0;

    invoke-virtual {v0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LHs2;->b(Landroid/content/Context;)Landroid/app/Notification;

    move-result-object v0

    const/4 v2, 0x0

    const/16 v3, 0x65

    invoke-direct {v1, v3, v0, v2}, Lvc0;-><init>(ILandroid/app/Notification;I)V

    invoke-virtual {p1, v1}, Lut;->a(Ljava/lang/Object;)V

    const-string p1, "Completer"

    return-object p1

    :sswitch_3
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/speedchecker/android/sdk/Workers/AkamaiWorker;

    new-instance v1, Lvc0;

    invoke-virtual {v0}, LBP0;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LHs2;->b(Landroid/content/Context;)Landroid/app/Notification;

    move-result-object v0

    const/4 v2, 0x0

    const/16 v3, 0x65

    invoke-direct {v1, v3, v0, v2}, Lvc0;-><init>(ILandroid/app/Notification;I)V

    invoke-virtual {p1, v1}, Lut;->a(Ljava/lang/Object;)V

    const-string p1, "Completer"

    return-object p1

    :sswitch_data_0
    .sparse-switch
        0x1 -> :sswitch_3
        0x5 -> :sswitch_2
        0x9 -> :sswitch_1
        0xc -> :sswitch_0
    .end sparse-switch
.end method

.method public b(J)J
    .locals 9

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LH80;

    iget v1, v0, LH80;->e:I

    int-to-long v1, v1

    mul-long/2addr p1, v1

    const-wide/32 v1, 0xf4240

    div-long v3, p1, v1

    iget-wide p1, v0, LH80;->j:J

    const-wide/16 v0, 0x1

    sub-long v7, p1, v0

    const-wide/16 v5, 0x0

    invoke-static/range {v3 .. v8}, Landroidx/media3/common/util/Util;->constrainValue(JJJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public c()Z
    .locals 4

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LwI;

    iget-object v1, v0, LwI;->k0:LCO1;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v1}, LCO1;->c()Z

    move-result v1

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    iget-object v0, v0, LwI;->m0:Lpu;

    iget-boolean v3, v0, Lpu;->a:Z

    if-eqz v3, :cond_1

    iget-object v3, v0, Lpu;->d:Ljava/lang/Object;

    check-cast v3, LvI;

    invoke-virtual {v3}, LMd1;->remove()V

    iput-boolean v2, v0, Lpu;->a:Z

    :cond_1
    return v1
.end method

.method public d(LF00;ILMv1;Lar0;)LVy;
    .locals 3

    iget-object p2, p0, Lm;->b:Ljava/lang/Object;

    check-cast p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;

    iget-object p3, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->e:LBc;

    if-nez p3, :cond_0

    new-instance p3, LO5;

    const/4 v0, 0x5

    invoke-direct {p3, p2, v0}, LO5;-><init>(Ljava/lang/Object;I)V

    new-instance v0, LBc;

    iget-object v1, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->a:Lmo1;

    iget-boolean v2, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->k:Z

    invoke-direct {v0, p3, v1, v2}, LBc;-><init>(LO5;Lmo1;Z)V

    iput-object v0, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->e:LBc;

    :cond_0
    iget-object p2, p2, Lcom/facebook/fresco/animation/factory/AnimatedFactoryV2Impl;->e:LBc;

    iget-object p3, p4, Lar0;->b:Landroid/graphics/Bitmap$Config;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p2, LBc;->b:Lcom/facebook/animated/gif/GifImage;

    if-eqz p2, :cond_2

    iget-object p2, p1, LF00;->a:LAN;

    invoke-static {p2}, LAN;->g(LAN;)LAN;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    invoke-virtual {p2}, LAN;->p()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LjZ0;

    invoke-virtual {p3}, LjZ0;->e()Ljava/nio/ByteBuffer;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p3}, LjZ0;->e()Ljava/nio/ByteBuffer;

    move-result-object p3

    invoke-static {p3, p4}, Lcom/facebook/animated/gif/GifImage;->a(Ljava/nio/ByteBuffer;Lar0;)Lcom/facebook/animated/gif/GifImage;

    move-result-object p3

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    invoke-virtual {p3}, LjZ0;->g()J

    move-result-wide v0

    invoke-virtual {p3}, LjZ0;->p()I

    move-result p3

    invoke-static {v0, v1, p3, p4}, Lcom/facebook/animated/gif/GifImage;->b(JILar0;)Lcom/facebook/animated/gif/GifImage;

    move-result-object p3

    :goto_0
    iget-object p1, p1, LF00;->k:Ljava/lang/String;

    invoke-static {p1, p4, p3}, LBc;->a(Ljava/lang/String;Lar0;Lcom/facebook/animated/gif/GifImage;)LTy;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p2}, LAN;->close()V

    return-object p1

    :goto_1
    invoke-virtual {p2}, LAN;->close()V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "To encode animated webp please add the dependency to the animated-webp module"

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public e(LHS;)LQu;
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v2, v1, Lm;->b:Ljava/lang/Object;

    check-cast v2, LRu;

    iget-object v3, v0, LHS;->a:Ljava/lang/Object;

    check-cast v3, Ljava/net/URL;

    const-string v4, "TRuntime."

    const-string v5, "CctTransportBackend"

    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x4

    invoke-static {v6, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v8

    if-eqz v8, :cond_0

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v8

    const-string v9, "Making request to: %s"

    invoke-static {v9, v8}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v8

    invoke-static {v6, v8}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    invoke-virtual {v3}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v3

    check-cast v3, Ljava/net/HttpURLConnection;

    const/16 v6, 0x7530

    invoke-virtual {v3, v6}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    iget v6, v2, LRu;->g:I

    invoke-virtual {v3, v6}, Ljava/net/URLConnection;->setReadTimeout(I)V

    const/4 v6, 0x1

    invoke-virtual {v3, v6}, Ljava/net/URLConnection;->setDoOutput(Z)V

    const/4 v6, 0x0

    invoke-virtual {v3, v6}, Ljava/net/HttpURLConnection;->setInstanceFollowRedirects(Z)V

    const-string v6, "POST"

    invoke-virtual {v3, v6}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    const-string v6, "User-Agent"

    const-string v8, "datatransport/3.1.9 android/"

    invoke-virtual {v3, v6, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const-string v6, "Content-Encoding"

    const-string v8, "gzip"

    invoke-virtual {v3, v6, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const-string v9, "application/json"

    const-string v10, "Content-Type"

    invoke-virtual {v3, v10, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const-string v9, "Accept-Encoding"

    invoke-virtual {v3, v9, v8}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v9, v0, LHS;->c:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    if-eqz v9, :cond_1

    const-string v11, "X-Goog-Api-Key"

    invoke-virtual {v3, v11, v9}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const-wide/16 v11, 0x0

    :try_start_0
    invoke-virtual {v3}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v13
    :try_end_0
    .catch Ljava/net/ConnectException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/google/firebase/encoders/EncodingException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    new-instance v14, Ljava/util/zip/GZIPOutputStream;

    invoke-direct {v14, v13}, Ljava/util/zip/GZIPOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    :try_start_2
    iget-object v2, v2, LRu;->a:Lcom/google/firebase/encoders/DataEncoder;

    iget-object v0, v0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LIk;

    new-instance v15, Ljava/io/BufferedWriter;

    new-instance v9, Ljava/io/OutputStreamWriter;

    invoke-direct {v9, v14}, Ljava/io/OutputStreamWriter;-><init>(Ljava/io/OutputStream;)V

    invoke-direct {v15, v9}, Ljava/io/BufferedWriter;-><init>(Ljava/io/Writer;)V

    invoke-interface {v2, v0, v15}, Lcom/google/firebase/encoders/DataEncoder;->encode(Ljava/lang/Object;Ljava/io/Writer;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    :try_start_3
    invoke-virtual {v14}, Ljava/io/OutputStream;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    if-eqz v13, :cond_2

    :try_start_4
    invoke-virtual {v13}, Ljava/io/OutputStream;->close()V
    :try_end_4
    .catch Ljava/net/ConnectException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_4 .. :try_end_4} :catch_2
    .catch Lcom/google/firebase/encoders/EncodingException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    goto/16 :goto_b

    :catch_1
    move-exception v0

    goto/16 :goto_b

    :catch_2
    move-exception v0

    :goto_0
    const/4 v3, 0x0

    goto/16 :goto_c

    :catch_3
    move-exception v0

    goto :goto_0

    :cond_2
    :goto_1
    invoke-virtual {v3}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v4, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v7}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v7

    if-eqz v7, :cond_3

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    const-string v7, "Status Code: %d"

    invoke-static {v7, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v4, v2}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_3
    const-string v2, "Content-Type: %s"

    invoke-virtual {v3, v10}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5, v2}, Ls81;->w(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    const-string v2, "Content-Encoding: %s"

    invoke-virtual {v3, v6}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v5, v2}, Ls81;->w(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;)V

    const/16 v2, 0x12e

    if-eq v0, v2, :cond_b

    const/16 v2, 0x12d

    if-eq v0, v2, :cond_b

    const/16 v2, 0x133

    if-ne v0, v2, :cond_4

    goto :goto_7

    :cond_4
    const/16 v2, 0xc8

    if-eq v0, v2, :cond_5

    new-instance v2, LQu;

    const/4 v3, 0x0

    invoke-direct {v2, v0, v3, v11, v12}, LQu;-><init>(ILjava/net/URL;J)V

    return-object v2

    :cond_5
    invoke-virtual {v3}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    :try_start_5
    invoke-virtual {v3, v6}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v8, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_6

    new-instance v3, Ljava/util/zip/GZIPInputStream;

    invoke-direct {v3, v2}, Ljava/util/zip/GZIPInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    goto :goto_2

    :cond_6
    move-object v3, v2

    :goto_2
    :try_start_6
    new-instance v4, Ljava/io/BufferedReader;

    new-instance v5, Ljava/io/InputStreamReader;

    invoke-direct {v5, v3}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    invoke-direct {v4, v5}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    invoke-static {v4}, LRk;->a(Ljava/io/BufferedReader;)LRk;

    move-result-object v4

    iget-wide v4, v4, LRk;->a:J

    new-instance v6, LQu;

    const/4 v7, 0x0

    invoke-direct {v6, v0, v7, v4, v5}, LQu;-><init>(ILjava/net/URL;J)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-eqz v3, :cond_7

    :try_start_7
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v0

    move-object v3, v0

    goto :goto_5

    :cond_7
    :goto_3
    if-eqz v2, :cond_8

    invoke-virtual {v2}, Ljava/io/InputStream;->close()V

    :cond_8
    return-object v6

    :catchall_1
    move-exception v0

    move-object v4, v0

    if-eqz v3, :cond_9

    :try_start_8
    invoke-virtual {v3}, Ljava/io/InputStream;->close()V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v0

    :try_start_9
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_9
    :goto_4
    throw v4
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    :goto_5
    if-eqz v2, :cond_a

    :try_start_a
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_3

    goto :goto_6

    :catchall_3
    move-exception v0

    invoke-virtual {v3, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_a
    :goto_6
    throw v3

    :cond_b
    :goto_7
    const-string v2, "Location"

    invoke-virtual {v3, v2}, Ljava/net/URLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v3, LQu;

    new-instance v4, Ljava/net/URL;

    invoke-direct {v4, v2}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    invoke-direct {v3, v0, v4, v11, v12}, LQu;-><init>(ILjava/net/URL;J)V

    return-object v3

    :catchall_4
    move-exception v0

    move-object v2, v0

    goto :goto_9

    :catchall_5
    move-exception v0

    move-object v2, v0

    :try_start_b
    invoke-virtual {v14}, Ljava/io/OutputStream;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_6

    goto :goto_8

    :catchall_6
    move-exception v0

    :try_start_c
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_8
    throw v2
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_4

    :goto_9
    if-eqz v13, :cond_c

    :try_start_d
    invoke-virtual {v13}, Ljava/io/OutputStream;->close()V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_7

    goto :goto_a

    :catchall_7
    move-exception v0

    :try_start_e
    invoke-virtual {v2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_c
    :goto_a
    throw v2
    :try_end_e
    .catch Ljava/net/ConnectException; {:try_start_e .. :try_end_e} :catch_3
    .catch Ljava/net/UnknownHostException; {:try_start_e .. :try_end_e} :catch_2
    .catch Lcom/google/firebase/encoders/EncodingException; {:try_start_e .. :try_end_e} :catch_1
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_0

    :goto_b
    const-string v2, "Couldn\'t encode request, returning with 400"

    invoke-static {v5, v2, v0}, Ls81;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    new-instance v0, LQu;

    const/16 v2, 0x190

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3, v11, v12}, LQu;-><init>(ILjava/net/URL;J)V

    goto :goto_d

    :goto_c
    const-string v2, "Couldn\'t open connection, returning with 500"

    invoke-static {v5, v2, v0}, Ls81;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    new-instance v0, LQu;

    const/16 v2, 0x1f4

    invoke-direct {v0, v2, v3, v11, v12}, LQu;-><init>(ILjava/net/URL;J)V

    :goto_d
    return-object v0
.end method

.method public invoke()Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LID;

    .line 4
    iget-object v0, v0, LID;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x6

    .line 5
    invoke-static {v1, v0}, LY81;->p(ILjava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0
.end method

.method public invoke([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LV9;

    .line 1
    const-string v1, "it"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {v0}, LV9;->invoke()Ljava/lang/Object;

    .line 3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public invoke(Ljava/lang/Object;)V
    .locals 6

    iget v0, p0, Lm;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LhY0;

    check-cast p1, LO7;

    .line 6
    check-cast p1, LkY0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    iget v0, v0, LhY0;->a:I

    iput v0, p1, LkY0;->v:I

    return-void

    .line 8
    :pswitch_0
    check-cast p1, LO7;

    .line 9
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    .line 10
    :pswitch_1
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/VideoSize;

    check-cast p1, LO7;

    .line 11
    check-cast p1, LkY0;

    .line 12
    iget-object v1, p1, LkY0;->o:LH9;

    if-eqz v1, :cond_0

    .line 13
    iget-object v2, v1, LH9;->c:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/Format;

    iget v3, v2, Landroidx/media3/common/Format;->height:I

    const/4 v4, -0x1

    if-ne v3, v4, :cond_0

    .line 14
    invoke-virtual {v2}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v3, v0, Landroidx/media3/common/VideoSize;->width:I

    .line 15
    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v3, v0, Landroidx/media3/common/VideoSize;->height:I

    .line 16
    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    .line 17
    invoke-virtual {v2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    .line 18
    new-instance v3, LH9;

    iget v4, v1, LH9;->b:I

    iget-object v1, v1, LH9;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const/16 v5, 0x8

    invoke-direct {v3, v2, v4, v1, v5}, LH9;-><init>(Ljava/lang/Object;ILjava/io/Serializable;I)V

    iput-object v3, p1, LkY0;->o:LH9;

    .line 19
    :cond_0
    iget p1, v0, Landroidx/media3/common/VideoSize;->width:I

    return-void

    .line 20
    :pswitch_2
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/PlaybackException;

    check-cast p1, LO7;

    .line 21
    check-cast p1, LkY0;

    .line 22
    iput-object v0, p1, LkY0;->n:Landroidx/media3/common/PlaybackException;

    return-void

    .line 23
    :pswitch_3
    check-cast p1, LO7;

    .line 24
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void

    .line 25
    :pswitch_4
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, LIM;

    check-cast p1, LO7;

    .line 26
    check-cast p1, LkY0;

    .line 27
    iget v1, p1, LkY0;->x:I

    .line 28
    iget v2, v0, LIM;->g:I

    add-int/2addr v1, v2

    iput v1, p1, LkY0;->x:I

    .line 29
    iget v1, p1, LkY0;->y:I

    iget v0, v0, LIM;->e:I

    add-int/2addr v1, v0

    iput v1, p1, LkY0;->y:I

    return-void

    :pswitch_data_0
    .packed-switch 0xe
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1

    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lk0;

    invoke-static {v0, p1}, Lcom/unity3d/ads/core/data/datasource/AndroidAppSetIdDataSource;->a(Lk0;Ljava/lang/Object;)V

    return-void
.end method

.method public then(Ljava/lang/Object;)Lcom/google/android/gms/tasks/Task;
    .locals 1

    .line 1
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler$FetchResponse;

    check-cast p1, Lcom/google/firebase/remoteconfig/internal/ConfigContainer;

    invoke-static {v0, p1}, Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler;->b(Lcom/google/firebase/remoteconfig/internal/ConfigFetchHandler$FetchResponse;Lcom/google/firebase/remoteconfig/internal/ConfigContainer;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    return-object p1
.end method

.method public then(Lcom/google/android/gms/tasks/Task;)Ljava/lang/Object;
    .locals 1

    .line 2
    iget-object v0, p0, Lm;->b:Ljava/lang/Object;

    check-cast v0, Lcom/google/android/gms/tasks/Task;

    invoke-static {v0, p1}, Lcom/google/firebase/remoteconfig/FirebaseRemoteConfig;->e(Lcom/google/android/gms/tasks/Task;Lcom/google/android/gms/tasks/Task;)Lcom/google/firebase/remoteconfig/FirebaseRemoteConfigInfo;

    move-result-object p1

    return-object p1
.end method
