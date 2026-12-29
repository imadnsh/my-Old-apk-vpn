.class public final LGr;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lokhttp3/Callback;


# instance fields
.field public final synthetic a:LIr;

.field public final synthetic b:LHS;

.field public final synthetic c:Ljava/io/File;

.field public final synthetic d:LFr;


# direct methods
.method public constructor <init>(LIr;LHS;Ljava/io/File;LFr;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGr;->a:LIr;

    iput-object p2, p0, LGr;->b:LHS;

    iput-object p3, p0, LGr;->c:Ljava/io/File;

    iput-object p4, p0, LGr;->d:LFr;

    return-void
.end method


# virtual methods
.method public final onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 4

    const-string v0, "call"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "e"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LGr;->a:LIr;

    iget-object v1, v0, LIr;->b:Lokhttp3/Call;

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v1}, Lokhttp3/Call;->isCanceled()Z

    move-result v1

    const/4 v3, 0x1

    if-ne v1, v3, :cond_0

    goto :goto_0

    :cond_0
    iput-object v2, v0, LIr;->b:Lokhttp3/Call;

    invoke-interface {p1}, Lokhttp3/Call;->request()Lokhttp3/Request;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/Request;->-deprecated_url()Lokhttp3/HttpUrl;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/HttpUrl;->toString()Ljava/lang/String;

    move-result-object p1

    sget v0, Lcom/facebook/react/common/DebugServerException;->a:I

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "URL: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Could not connect to development server."

    invoke-static {p1, v1, v0, p2}, LY51;->K(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Exception;)Lcom/facebook/react/common/DebugServerException;

    move-result-object p1

    iget-object p2, p0, LGr;->b:LHS;

    invoke-virtual {p2, p1}, LHS;->L(Lcom/facebook/react/common/DebugServerException;)V

    return-void

    :cond_1
    :goto_0
    iput-object v2, v0, LIr;->b:Lokhttp3/Call;

    return-void
.end method

.method public final onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 10

    const-string v0, "call"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "response"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LGr;->a:LIr;

    :try_start_0
    iget-object p1, v0, LIr;->b:Lokhttp3/Call;

    const/4 v8, 0x0

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lokhttp3/Call;->isCanceled()Z

    move-result p1

    const/4 v1, 0x1

    if-ne p1, v1, :cond_1

    :cond_0
    move-object p1, p2

    goto/16 :goto_4

    :cond_1
    iput-object v8, v0, LIr;->b:Lokhttp3/Call;

    invoke-virtual {p2}, Lokhttp3/Response;->-deprecated_request()Lokhttp3/Request;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/Request;->-deprecated_url()Lokhttp3/HttpUrl;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/HttpUrl;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "content-type"

    const/4 v3, 0x2

    invoke-static {p2, v2, v8, v3, v8}, Lokhttp3/Response;->header$default(Lokhttp3/Response;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-nez v2, :cond_2

    :try_start_1
    const-string v2, ""
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    move-object v9, p2

    move-object p2, p1

    move-object p1, v9

    goto/16 :goto_5

    :cond_2
    :goto_0
    :try_start_2
    const-string v3, "multipart/mixed;.*boundary=\"([^\"]+)\""

    invoke-static {v3}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    iget-object v4, p0, LGr;->c:Ljava/io/File;

    iget-object v5, p0, LGr;->d:LFr;

    iget-object v6, p0, LGr;->b:LHS;

    if-lez v2, :cond_3

    :try_start_3
    invoke-virtual {v3}, Ljava/util/regex/Matcher;->find()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v3, v1}, Ljava/util/regex/Matcher;->group(I)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, LR81;->m(Ljava/lang/Object;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    move-object v1, p1

    move-object v2, p2

    :try_start_4
    invoke-static/range {v0 .. v6}, LIr;->b(LIr;Ljava/lang/String;Lokhttp3/Response;Ljava/lang/String;Ljava/io/File;LFr;LHS;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move-object p1, v2

    goto :goto_3

    :catchall_1
    move-exception v0

    move-object p1, v2

    :goto_1
    move-object p2, v0

    goto :goto_5

    :catchall_2
    move-exception v0

    move-object p1, p2

    goto :goto_1

    :cond_3
    move-object v1, p1

    move-object p1, p2

    :try_start_5
    invoke-virtual {p1}, Lokhttp3/Response;->-deprecated_body()Lokhttp3/ResponseBody;

    move-result-object p2
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_5

    if-eqz p2, :cond_4

    :try_start_6
    invoke-virtual {p1}, Lokhttp3/Response;->-deprecated_code()I

    move-result v2

    invoke-virtual {p1}, Lokhttp3/Response;->-deprecated_headers()Lokhttp3/Headers;

    move-result-object v3

    move-object v7, v6

    move-object v6, v5

    move-object v5, v4

    invoke-virtual {p2}, Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;

    move-result-object v4

    invoke-static/range {v0 .. v7}, LIr;->a(LIr;Ljava/lang/String;ILokhttp3/Headers;Lokio/BufferedSource;Ljava/io/File;LFr;LHS;)V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_2

    :catchall_3
    move-exception v0

    move-object v1, v0

    :try_start_7
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_4

    :catchall_4
    move-exception v0

    :try_start_8
    invoke-static {p2, v1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    :catchall_5
    move-exception v0

    goto :goto_1

    :cond_4
    :goto_2
    invoke-static {p2, v8}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_5

    :goto_3
    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    return-void

    :goto_4
    :try_start_9
    iput-object v8, v0, LIr;->b:Lokhttp3/Call;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    invoke-interface {p1}, Ljava/io/Closeable;->close()V

    return-void

    :goto_5
    :try_start_a
    throw p2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_6

    :catchall_6
    move-exception v0

    invoke-static {p1, p2}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
.end method
