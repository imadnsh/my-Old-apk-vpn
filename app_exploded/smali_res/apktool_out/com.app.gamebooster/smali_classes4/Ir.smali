.class public final LIr;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lokhttp3/OkHttpClient;

.field public b:Lokhttp3/Call;


# direct methods
.method public constructor <init>(Lokhttp3/OkHttpClient;)V
    .locals 1

    const-string v0, "client"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIr;->a:Lokhttp3/OkHttpClient;

    return-void
.end method

.method public static final a(LIr;Ljava/lang/String;ILokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;LFr;LHS;)V
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p0, 0xc8

    const/4 v0, 0x0

    if-eq p2, p0, :cond_3

    invoke-interface {p4}, Lokio/BufferedSource;->readUtf8()Ljava/lang/String;

    move-result-object p0

    sget p3, Lcom/facebook/react/common/DebugServerException;->a:I

    if-eqz p0, :cond_1

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result p3

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance p3, Lorg/json/JSONObject;

    invoke-direct {p3, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p4, "filename"

    invoke-virtual {p3, p4}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    new-instance p5, Lcom/facebook/react/common/DebugServerException;

    const-string p6, "message"

    invoke-virtual {p3, p6}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p6

    const-string v1, "getString(...)"

    invoke-static {p6, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p4}, LY51;->O(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    const-string v1, "lineNumber"

    invoke-virtual {p3, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    const-string v2, "column"

    invoke-virtual {p3, v2}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result p3

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p6, "\n  at "

    invoke-virtual {v2, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p4, ":"

    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p5, p3}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    move-object v0, p5

    goto :goto_0

    :catch_0
    move-exception p3

    const-string p4, "Could not parse DebugServerException from: "

    invoke-virtual {p4, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    const-string p5, "ReactNative"

    invoke-static {p5, p4, p3}, Lv50;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)V

    :cond_1
    :goto_0
    if-eqz v0, :cond_2

    invoke-virtual {p7, v0}, LHS;->L(Lcom/facebook/react/common/DebugServerException;)V

    goto/16 :goto_3

    :cond_2
    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "The development server returned response error code: "

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, "\n\nURL: "

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\n\nBody:\n"

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, Lcom/facebook/react/common/DebugServerException;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "toString(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p7, p0}, LHS;->L(Lcom/facebook/react/common/DebugServerException;)V

    goto/16 :goto_3

    :cond_3
    iput-object p1, p6, LFr;->c:Ljava/lang/String;

    const-string p0, "X-Metro-Files-Changed-Count"

    invoke-virtual {p3, p0}, Lokhttp3/Headers;->get(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string p1, "BundleDownloader"

    if-eqz p0, :cond_4

    :try_start_1
    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p0

    iput p0, p6, LFr;->b:I
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception p0

    const/4 p2, -0x2

    iput p2, p6, LFr;->b:I

    const-string p2, "Can\'t populate bundle info: "

    invoke-static {p1, p2, p0}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_4
    :goto_1
    new-instance p0, Ljava/io/File;

    invoke-virtual {p5}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p2

    const-string p3, ".tmp"

    invoke-static {p2, p3}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p2}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {}, Lokio/-DeprecatedUpgrade;->getOkio()Lokio/-DeprecatedOkio;

    move-result-object p2

    invoke-virtual {p2, p0}, Lokio/-DeprecatedOkio;->sink(Ljava/io/File;)Lokio/Sink;

    move-result-object p2

    :try_start_2
    invoke-interface {p4, p2}, Lokio/BufferedSource;->readAll(Lokio/Sink;)J
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {p2, v0}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    invoke-virtual {p0, p5}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result p2

    if-eqz p2, :cond_6

    iget-object p0, p7, LHS;->a:Ljava/lang/Object;

    check-cast p0, LJS;

    iget-object p2, p0, LJS;->d:LHS;

    if-eqz p2, :cond_5

    new-instance p3, Lk5;

    const/16 p4, 0x19

    invoke-direct {p3, p2, p4}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-static {p3}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    :cond_5
    const/4 p2, 0x0

    iput-boolean p2, p0, LJS;->t:Z

    sget-object p0, Lcom/facebook/react/bridge/ReactMarkerConstants;->DOWNLOAD_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    iget-object p2, p7, LHS;->b:Ljava/lang/Object;

    check-cast p2, LFr;

    :try_start_3
    new-instance p3, Lorg/json/JSONObject;

    invoke-direct {p3}, Lorg/json/JSONObject;-><init>()V

    const-string p4, "url"

    iget-object p5, p2, LFr;->c:Ljava/lang/String;

    invoke-virtual {p3, p4, p5}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p4, "filesChangedCount"

    iget p2, p2, LFr;->b:I

    invoke-virtual {p3, p4, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    invoke-virtual {p3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_2

    :catch_2
    move-exception p2

    const-string p3, "Can\'t serialize bundle info: "

    invoke-static {p1, p3, p2}, Lv50;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_2
    invoke-static {p0, v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;)V

    iget-object p0, p7, LHS;->c:Ljava/lang/Object;

    check-cast p0, LUz1;

    iget-object p1, p0, LUz1;->a:Lcom/facebook/react/runtime/ReactHostImpl;

    sget-object p2, Lcom/facebook/react/runtime/ReactHostImpl;->A:Ljava/util/concurrent/atomic/AtomicInteger;

    const-string p2, "loadJSBundleFromMetro()"

    const-string p3, "Creating BundleLoader"

    invoke-virtual {p1, p2, p3}, Lcom/facebook/react/runtime/ReactHostImpl;->h(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p1, Lcom/facebook/react/bridge/JSBundleLoader;->Companion:Lcom/facebook/react/bridge/JSBundleLoader$Companion;

    iget-object p2, p0, LUz1;->b:Ljava/lang/String;

    iget-object p3, p0, LUz1;->c:LJS;

    invoke-virtual {p3}, LJS;->a()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Lcom/facebook/react/bridge/JSBundleLoader$Companion;->createCachedBundleFromNetworkLoader(Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object p1

    iget-object p0, p0, LUz1;->d:Lu62;

    invoke-virtual {p0, p1}, Lu62;->e(Ljava/lang/Object;)V

    :goto_3
    return-void

    :cond_6
    new-instance p1, Ljava/io/IOException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Couldn\'t rename "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, " to "

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p0

    :try_start_4
    throw p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    move-exception p1

    invoke-static {p2, p0}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public static final b(LIr;Ljava/lang/String;Lokhttp3/Response;Ljava/lang/String;Ljava/io/File;LFr;LHS;)V
    .locals 25

    move-object/from16 v3, p1

    move-object/from16 v7, p3

    move-object/from16 v6, p6

    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual/range {p2 .. p2}, Lokhttp3/Response;->-deprecated_body()Lokhttp3/ResponseBody;

    move-result-object v0

    const-string v8, "\n                    \n                    \n                    "

    const-string v9, "\n                    \n                    URL: "

    if-nez v0, :cond_0

    new-instance v0, Lcom/facebook/react/common/DebugServerException;

    invoke-virtual/range {p2 .. p2}, Lokhttp3/Response;->-deprecated_code()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "\n                    Error while reading multipart response.\n                    \n                    Response body was empty: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/react/common/DebugServerException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v0}, LHS;->L(Lcom/facebook/react/common/DebugServerException;)V

    return-void

    :cond_0
    invoke-virtual/range {p2 .. p2}, Lokhttp3/Response;->-deprecated_body()Lokhttp3/ResponseBody;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;

    move-result-object v0

    move-object v11, v0

    goto :goto_0

    :cond_1
    const/4 v11, 0x0

    :goto_0
    if-eqz v11, :cond_a

    new-instance v12, Lc31;

    invoke-direct {v12, v11, v7}, Lc31;-><init>(Lokio/BufferedSource;Ljava/lang/String;)V

    new-instance v5, LHr;

    move-object/from16 v2, p0

    move-object/from16 v1, p2

    move-object/from16 v4, p4

    move-object v0, v5

    move-object/from16 v5, p5

    invoke-direct/range {v0 .. v6}, LHr;-><init>(Lokhttp3/Response;LIr;Ljava/lang/String;Ljava/io/File;LFr;LHS;)V

    move-object v5, v0

    move-object v6, v3

    sget-object v0, Lokio/ByteString;->Companion:Lokio/ByteString$Companion;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "\r\n--"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "\r\n"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lokio/ByteString$Companion;->-deprecated_encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    move-result-object v14

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "--\r\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lokio/ByteString$Companion;->-deprecated_encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    move-result-object v7

    const-string v15, "\r\n\r\n"

    invoke-virtual {v0, v15}, Lokio/ByteString$Companion;->-deprecated_encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    move-result-object v0

    new-instance v1, Lokio/Buffer;

    invoke-direct {v1}, Lokio/Buffer;-><init>()V

    const-wide/16 v22, 0x0

    move-object/from16 p0, v5

    move-wide/from16 v2, v22

    move-wide v4, v2

    move-wide/from16 v17, v4

    const/16 v16, 0x0

    :goto_1
    invoke-virtual {v7}, Lokio/ByteString;->-deprecated_size()I

    move-result v10

    move-wide/from16 p3, v2

    int-to-long v2, v10

    sub-long v2, p3, v2

    long-to-double v2, v2

    move-object v10, v12

    long-to-double v12, v4

    invoke-static {v2, v3, v12, v13}, Ljava/lang/Math;->max(DD)D

    move-result-wide v2

    double-to-long v2, v2

    invoke-virtual {v1, v14, v2, v3}, Lokio/Buffer;->indexOf(Lokio/ByteString;J)J

    move-result-wide v12

    const-wide/16 v19, -0x1

    cmp-long v21, v12, v19

    if-nez v21, :cond_2

    invoke-virtual {v1, v7, v2, v3}, Lokio/Buffer;->indexOf(Lokio/ByteString;J)J

    move-result-wide v12

    const/16 v21, 0x1

    :goto_2
    move/from16 v24, v21

    goto :goto_3

    :cond_2
    const/16 v21, 0x0

    goto :goto_2

    :goto_3
    cmp-long v21, v12, v19

    if-nez v21, :cond_6

    invoke-virtual {v1}, Lokio/Buffer;->-deprecated_size()J

    move-result-wide v12

    if-nez v16, :cond_4

    move-wide/from16 p3, v4

    invoke-virtual {v1, v0, v2, v3}, Lokio/Buffer;->indexOf(Lokio/ByteString;J)J

    move-result-wide v4

    cmp-long v19, v4, v22

    if-ltz v19, :cond_3

    invoke-interface {v11, v1, v4, v5}, Lokio/Source;->read(Lokio/Buffer;J)J

    new-instance v17, Lokio/Buffer;

    invoke-direct/range {v17 .. v17}, Lokio/Buffer;-><init>()V

    sub-long v20, v4, v2

    move-object/from16 v16, v1

    move-wide/from16 v18, v2

    invoke-virtual/range {v16 .. v21}, Lokio/Buffer;->copyTo(Lokio/Buffer;JJ)Lokio/Buffer;

    invoke-virtual/range {v17 .. v17}, Lokio/Buffer;->-deprecated_size()J

    move-result-wide v2

    invoke-virtual {v0}, Lokio/ByteString;->-deprecated_size()I

    move-result v4

    int-to-long v4, v4

    add-long/2addr v2, v4

    invoke-static/range {v17 .. v17}, Lc31;->b(Lokio/Buffer;)Ljava/util/LinkedHashMap;

    move-result-object v16

    move-object v5, v10

    move-object v10, v0

    move-object v0, v5

    move-object/from16 v5, p0

    move-wide/from16 v17, v2

    move-object/from16 p0, v7

    move-wide/from16 v19, v12

    move-wide/from16 v12, p3

    move-object v7, v1

    goto :goto_5

    :cond_3
    move-object v5, v10

    move-object v10, v0

    move-object v0, v5

    move-object/from16 v5, p0

    move-object/from16 p0, v7

    move-wide/from16 v19, v12

    move-wide/from16 v12, p3

    move-object v7, v1

    move-object/from16 v1, v16

    goto :goto_4

    :cond_4
    move-wide/from16 p3, v4

    invoke-virtual {v1}, Lokio/Buffer;->-deprecated_size()J

    move-result-wide v2

    sub-long v2, v2, v17

    const/4 v4, 0x0

    move-object v5, v10

    move-object v10, v0

    move-object v0, v5

    move-object/from16 v5, p0

    move-object/from16 p0, v7

    move-wide/from16 v19, v12

    move-wide/from16 v12, p3

    move-object v7, v1

    move-object/from16 v1, v16

    invoke-virtual/range {v0 .. v5}, Lc31;->a(Ljava/util/LinkedHashMap;JZLHr;)V

    :goto_4
    move-object/from16 v16, v1

    :goto_5
    const/16 v1, 0x1000

    int-to-long v1, v1

    invoke-interface {v11, v7, v1, v2}, Lokio/Source;->read(Lokio/Buffer;J)J

    move-result-wide v1

    cmp-long v1, v1, v22

    if-gtz v1, :cond_5

    new-instance v0, Lcom/facebook/react/common/DebugServerException;

    invoke-virtual/range {p2 .. p2}, Lokhttp3/Response;->-deprecated_code()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "\n                    Error while reading multipart response.\n                    \n                    Response code: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ly12;->e0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/react/common/DebugServerException;-><init>(Ljava/lang/String;)V

    move-object/from16 v2, p6

    invoke-virtual {v2, v0}, LHS;->L(Lcom/facebook/react/common/DebugServerException;)V

    return-void

    :cond_5
    move-object/from16 v2, p6

    move-object v1, v7

    move-wide/from16 v2, v19

    move-object/from16 v7, p0

    move-object/from16 p0, v5

    move-wide v4, v12

    move-object v12, v0

    move-object v0, v10

    goto/16 :goto_1

    :cond_6
    move-wide/from16 p3, v12

    move-wide v12, v4

    move-wide/from16 v3, p3

    move-object/from16 v5, p0

    move-object/from16 v2, p6

    move-object/from16 p0, v7

    move-object/from16 p4, v10

    move-object/from16 p3, v16

    move-object v10, v0

    move-object v7, v1

    sub-long v0, v3, v12

    cmp-long v16, v12, v22

    if-lez v16, :cond_8

    new-instance v3, Lokio/Buffer;

    invoke-direct {v3}, Lokio/Buffer;-><init>()V

    invoke-virtual {v7, v12, v13}, Lokio/Buffer;->skip(J)V

    invoke-virtual {v7, v3, v0, v1}, Lokio/Buffer;->read(Lokio/Buffer;J)J

    invoke-virtual {v3}, Lokio/Buffer;->-deprecated_size()J

    move-result-wide v0

    sub-long v0, v0, v17

    const/4 v4, 0x1

    move-object v12, v3

    move-wide v2, v0

    move-object/from16 v1, p3

    move-object/from16 v0, p4

    invoke-virtual/range {v0 .. v5}, Lc31;->a(Ljava/util/LinkedHashMap;JZLHr;)V

    sget-object v1, Lokio/ByteString;->Companion:Lokio/ByteString$Companion;

    invoke-virtual {v1, v15}, Lokio/ByteString$Companion;->-deprecated_encodeUtf8(Ljava/lang/String;)Lokio/ByteString;

    move-result-object v1

    invoke-virtual {v12, v1}, Lokio/Buffer;->indexOf(Lokio/ByteString;)J

    move-result-wide v2

    cmp-long v4, v2, v19

    if-nez v4, :cond_7

    sget-object v1, Lt00;->a:Lt00;

    move/from16 v13, v24

    invoke-virtual {v5, v1, v12, v13}, LHr;->a(Ljava/util/Map;Lokio/Buffer;Z)V

    move-object/from16 p4, v0

    goto :goto_6

    :cond_7
    move/from16 v13, v24

    new-instance v4, Lokio/Buffer;

    invoke-direct {v4}, Lokio/Buffer;-><init>()V

    move-object/from16 p4, v0

    new-instance v0, Lokio/Buffer;

    invoke-direct {v0}, Lokio/Buffer;-><init>()V

    invoke-virtual {v12, v4, v2, v3}, Lokio/Buffer;->read(Lokio/Buffer;J)J

    invoke-virtual {v1}, Lokio/ByteString;->-deprecated_size()I

    move-result v1

    int-to-long v1, v1

    invoke-virtual {v12, v1, v2}, Lokio/Buffer;->skip(J)V

    invoke-virtual {v12, v0}, Lokio/Buffer;->readAll(Lokio/Sink;)J

    invoke-static {v4}, Lc31;->b(Lokio/Buffer;)Ljava/util/LinkedHashMap;

    move-result-object v1

    invoke-virtual {v5, v1, v0, v13}, LHr;->a(Ljava/util/Map;Lokio/Buffer;Z)V

    :goto_6
    move-wide/from16 v17, v22

    const/16 v16, 0x0

    goto :goto_7

    :cond_8
    move-object/from16 v1, p3

    move/from16 v13, v24

    invoke-virtual {v7, v3, v4}, Lokio/Buffer;->skip(J)V

    move-object/from16 v16, v1

    :goto_7
    if-eqz v13, :cond_9

    return-void

    :cond_9
    invoke-virtual {v14}, Lokio/ByteString;->-deprecated_size()I

    move-result v0

    int-to-long v0, v0

    move-object/from16 v12, p4

    move-wide v2, v0

    move-object v1, v7

    move-object v0, v10

    move-object/from16 v7, p0

    move-object/from16 p0, v5

    move-wide v4, v2

    goto/16 :goto_1

    :cond_a
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
