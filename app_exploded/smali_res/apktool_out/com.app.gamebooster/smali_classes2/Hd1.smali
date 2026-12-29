.class public LHd1;
.super LCg2;
.source "SourceFile"


# instance fields
.field public final g:Lokhttp3/OkHttpClient;

.field public final h:Ljava/util/concurrent/ExecutorService;

.field public final i:Lokhttp3/CacheControl;


# direct methods
.method public constructor <init>(Lokhttp3/OkHttpClient;)V
    .locals 2

    invoke-virtual {p1}, Lokhttp3/OkHttpClient;->dispatcher()Lokhttp3/Dispatcher;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/Dispatcher;->executorService()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    const-string v1, "executorService(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHd1;->g:Lokhttp3/OkHttpClient;

    iput-object v0, p0, LHd1;->h:Ljava/util/concurrent/ExecutorService;

    new-instance p1, Lokhttp3/CacheControl$Builder;

    invoke-direct {p1}, Lokhttp3/CacheControl$Builder;-><init>()V

    invoke-virtual {p1}, Lokhttp3/CacheControl$Builder;->noStore()Lokhttp3/CacheControl$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/CacheControl$Builder;->build()Lokhttp3/CacheControl;

    move-result-object p1

    iput-object p1, p0, LHd1;->i:Lokhttp3/CacheControl;

    return-void
.end method

.method public static final t0(LHd1;Lokhttp3/Call;Ljava/lang/Exception;LQz0;)V
    .locals 0

    invoke-interface {p1}, Lokhttp3/Call;->isCanceled()Z

    move-result p0

    if-eqz p0, :cond_0

    iget-object p0, p3, LQz0;->a:Ljava/lang/Object;

    check-cast p0, LI5;

    invoke-virtual {p0}, LI5;->g()Lys1;

    move-result-object p1

    iget-object p2, p0, LI5;->e:Ljava/lang/Object;

    check-cast p2, Lvs1;

    const-string p3, "NetworkFetchProducer"

    invoke-interface {p1, p2, p3}, Lys1;->f(Lvs1;Ljava/lang/String;)V

    iget-object p0, p0, LI5;->b:Ljava/lang/Object;

    check-cast p0, Ljm;

    invoke-virtual {p0}, Ljm;->c()V

    return-void

    :cond_0
    invoke-virtual {p3, p2}, LQz0;->x(Ljava/lang/Exception;)V

    return-void
.end method

.method public static final u0(LHd1;Ljava/lang/String;Lokhttp3/Response;)Ljava/io/IOException;
    .locals 2

    new-instance p0, Ljava/io/IOException;

    new-instance v0, Lcom/facebook/imagepipeline/backends/okhttp3/OkHttpNetworkFetcherException;

    invoke-virtual {p2}, Lokhttp3/Response;->networkResponse()Lokhttp3/Response;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lokhttp3/Response;->code()I

    :cond_0
    invoke-virtual {p2}, Lokhttp3/Response;->networkResponse()Lokhttp3/Response;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Lokhttp3/Response;->headers()Lokhttp3/Headers;

    :cond_1
    invoke-direct {v0}, Ljava/lang/Exception;-><init>()V

    invoke-direct {p0, p1, v0}, Ljava/io/IOException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object p0
.end method


# virtual methods
.method public final H(Ljm;Lvs1;)LI5;
    .locals 1

    const-string v0, "consumer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LGd1;

    invoke-direct {v0, p1, p2}, LI5;-><init>(Ljm;Lvs1;)V

    return-object v0
.end method

.method public bridge synthetic K(LI5;LQz0;)V
    .locals 0

    check-cast p1, LGd1;

    invoke-virtual {p0, p1, p2}, LHd1;->v0(LGd1;LQz0;)V

    return-void
.end method

.method public final P(LI5;I)Ljava/util/Map;
    .locals 7

    check-cast p1, LGd1;

    const-string v0, "fetchState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-wide v0, p1, LGd1;->h:J

    iget-wide v2, p1, LGd1;->g:J

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "queue_time"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-wide v2, p1, LGd1;->i:J

    iget-wide v4, p1, LGd1;->h:J

    sub-long/2addr v2, v4

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Lkotlin/Pair;

    const-string v3, "fetch_time"

    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-wide v3, p1, LGd1;->i:J

    iget-wide v5, p1, LGd1;->g:J

    sub-long/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lkotlin/Pair;

    const-string v3, "total_time"

    invoke-direct {v0, v3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lkotlin/Pair;

    const-string v3, "image_size"

    invoke-direct {p2, v3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2, v0, p2}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method public final f0(LI5;)V
    .locals 2

    check-cast p1, LGd1;

    const-string v0, "fetchState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iput-wide v0, p1, LGd1;->i:J

    return-void
.end method

.method public v0(LGd1;LQz0;)V
    .locals 5

    const-string v0, "fetchState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iput-wide v0, p1, LGd1;->g:J

    iget-object v0, p1, LI5;->e:Ljava/lang/Object;

    check-cast v0, Lvs1;

    move-object v1, v0

    check-cast v1, LDm;

    iget-object v1, v1, LDm;->a:LIr0;

    iget-object v1, v1, LIr0;->b:Landroid/net/Uri;

    const-string v2, "getUri(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    new-instance v2, Lokhttp3/Request$Builder;

    invoke-direct {v2}, Lokhttp3/Request$Builder;-><init>()V

    invoke-virtual {v1}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Lokhttp3/Request$Builder;->url(Ljava/lang/String;)Lokhttp3/Request$Builder;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/Request$Builder;->get()Lokhttp3/Request$Builder;

    move-result-object v1

    iget-object v2, p0, LHd1;->i:Lokhttp3/CacheControl;

    if-eqz v2, :cond_0

    invoke-virtual {v1, v2}, Lokhttp3/Request$Builder;->cacheControl(Lokhttp3/CacheControl;)Lokhttp3/Request$Builder;

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    check-cast v0, LDm;

    iget-object v0, v0, LDm;->a:LIr0;

    iget-object v0, v0, LIr0;->j:Lxs;

    if-eqz v0, :cond_1

    const-string v2, "Range"

    const-string v3, "bytes=%s-%s"

    sget-object v4, Lxs;->c:Lv42;

    iget v4, v0, Lxs;->a:I

    invoke-static {v4}, LTA1;->d(I)Ljava/lang/String;

    move-result-object v4

    iget v0, v0, Lxs;->b:I

    invoke-static {v0}, LTA1;->d(I)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v4, v0}, [Ljava/lang/Object;

    move-result-object v0

    const/4 v4, 0x2

    invoke-static {v0, v4}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    const/4 v4, 0x0

    invoke-static {v4, v3, v0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lokhttp3/Request$Builder;->addHeader(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/Request$Builder;

    :cond_1
    invoke-virtual {v1}, Lokhttp3/Request$Builder;->build()Lokhttp3/Request;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2, v0}, LHd1;->w0(LGd1;LQz0;Lokhttp3/Request;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_1
    invoke-virtual {p2, p1}, LQz0;->x(Ljava/lang/Exception;)V

    return-void
.end method

.method public final w0(LGd1;LQz0;Lokhttp3/Request;)V
    .locals 3

    const-string v0, "fetchState"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "request"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LHd1;->g:Lokhttp3/OkHttpClient;

    invoke-interface {v0, p3}, Lokhttp3/Call$Factory;->newCall(Lokhttp3/Request;)Lokhttp3/Call;

    move-result-object p3

    iget-object v0, p1, LI5;->e:Ljava/lang/Object;

    check-cast v0, Lvs1;

    new-instance v1, LCl0;

    const/4 v2, 0x2

    invoke-direct {v1, v2, p3, p0}, LCl0;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    check-cast v0, LDm;

    invoke-virtual {v0, v1}, LDm;->a(LEm;)V

    new-instance v0, LjU;

    const/16 v1, 0x19

    invoke-direct {v0, p1, p0, p2, v1}, LjU;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {p3, v0}, Lokhttp3/Call;->enqueue(Lokhttp3/Callback;)V

    return-void
.end method
