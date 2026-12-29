.class public final Lexpo/modules/fetch/NativeResponse;
.super Lexpo/modules/kotlin/sharedobjects/SharedObject;
.source "SourceFile"

# interfaces
.implements Lokhttp3/Callback;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0008\u0000\u0018\u00002\u00020\u00012\u00020\u0002\u00a8\u0006\u0003"
    }
    d2 = {
        "Lexpo/modules/fetch/NativeResponse;",
        "Lexpo/modules/kotlin/sharedobjects/SharedObject;",
        "Lokhttp3/Callback;",
        "expo_productionRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x2,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field public final c:LSG;

.field public final d:LOp;

.field public e:LfI1;

.field public final f:Ljava/util/ArrayList;

.field public g:LD61;

.field public h:Ljava/lang/Exception;

.field public i:Lexpo/modules/fetch/NativeRequestRedirect;


# direct methods
.method public constructor <init>(Lhg;LSG;)V
    .locals 1

    const-string v0, "coroutineScope"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lhg;->b:LqK1;

    invoke-direct {p0, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;-><init>(LqK1;)V

    iput-object p2, p0, Lexpo/modules/fetch/NativeResponse;->c:LSG;

    new-instance p1, LOp;

    const/4 p2, 0x7

    invoke-direct {p1, p2}, LOp;-><init>(I)V

    iput-object p1, p0, Lexpo/modules/fetch/NativeResponse;->d:LOp;

    sget-object p1, LfI1;->b:LfI1;

    iput-object p1, p0, Lexpo/modules/fetch/NativeResponse;->e:LfI1;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lexpo/modules/fetch/NativeResponse;->f:Ljava/util/ArrayList;

    return-void
.end method

.method public static final c(Lexpo/modules/fetch/NativeResponse;Lokio/BufferedSource;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p2, LA61;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, LA61;

    iget v1, v0, LA61;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, LA61;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, LA61;

    invoke-direct {v0, p0, p2}, LA61;-><init>(Lexpo/modules/fetch/NativeResponse;LAF;)V

    :goto_0
    iget-object p2, v0, LA61;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, LA61;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, LA61;->f:Lokio/BufferedSource;

    :try_start_0
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    :goto_1
    :try_start_1
    sget-object p2, LJU;->a:LAP;

    sget-object p2, LIO;->b:LIO;

    new-instance v2, LB61;

    const/4 v4, 0x0

    invoke-direct {v2, p1, v4}, LB61;-><init>(Lokio/BufferedSource;LyF;)V

    iput-object p1, v0, LA61;->f:Lokio/BufferedSource;

    iput v3, v0, LA61;->i:I

    invoke-static {p2, v2, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_2
    check-cast p2, [B

    if-nez p2, :cond_4

    goto :goto_4

    :cond_4
    sget-object v2, LfI1;->d:LfI1;

    sget-object v4, LfI1;->f:LfI1;

    sget-object v5, LfI1;->g:LfI1;

    filled-new-array {v2, v4, v5}, [LfI1;

    move-result-object v5

    invoke-virtual {p0, v5}, Lexpo/modules/fetch/NativeResponse;->e([LfI1;)Z

    move-result v5

    if-eqz v5, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object v5

    if-ne v5, v2, :cond_6

    iget-object v2, p0, Lexpo/modules/fetch/NativeResponse;->d:LOp;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-boolean v3, v2, LOp;->b:Z

    iget-object v2, v2, LOp;->c:Ljava/lang/Object;

    check-cast v2, Ljava/util/ArrayList;

    invoke-virtual {v2, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_6
    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object v2

    if-ne v2, v4, :cond_8

    const-string v2, "didReceiveResponseData"

    filled-new-array {p2}, [Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p0, v2, p2}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_1

    :goto_3
    iput-object p1, p0, Lexpo/modules/fetch/NativeResponse;->h:Ljava/lang/Exception;

    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object p2

    sget-object v0, LfI1;->f:LfI1;

    if-ne p2, v0, :cond_7

    invoke-static {p1}, La61;->p0(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "didFailWithError"

    invoke-virtual {p0, p2, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_7
    sget-object p1, LfI1;->h:LfI1;

    invoke-virtual {p0, p1}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    :cond_8
    :goto_4
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final a()V
    .locals 1

    iget-object v0, p0, Lexpo/modules/fetch/NativeResponse;->d:LOp;

    invoke-virtual {v0}, LOp;->e()[B

    return-void
.end method

.method public final d()LfI1;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lexpo/modules/fetch/NativeResponse;->e:LfI1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final varargs e([LfI1;)Z
    .locals 6

    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object v0

    invoke-static {p1, v0}, Lli;->d0([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    new-instance v4, LSB0;

    const/16 v0, 0x11

    invoke-direct {v4, v0}, LSB0;-><init>(I)V

    const/16 v5, 0x1e

    const-string v1, ","

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lli;->F0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object v0

    iget v0, v0, LfI1;->a:I

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Invalid state - currentState["

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "] validStates["

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "]"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "NativeResponse"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x1

    return p1
.end method

.method public final f(LfI1;)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iput-object p1, p0, Lexpo/modules/fetch/NativeResponse;->e:LfI1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    iget-object v0, p0, Lexpo/modules/fetch/NativeResponse;->c:LSG;

    new-instance v1, LC61;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p1, v2}, LC61;-><init>(Lexpo/modules/fetch/NativeResponse;LfI1;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public final g()[B
    .locals 5

    sget-object v0, LfI1;->d:LfI1;

    sget-object v1, LfI1;->e:LfI1;

    filled-new-array {v0, v1}, [LfI1;

    move-result-object v2

    invoke-virtual {p0, v2}, Lexpo/modules/fetch/NativeResponse;->e([LfI1;)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    return-object v3

    :cond_0
    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object v2

    iget-object v4, p0, Lexpo/modules/fetch/NativeResponse;->d:LOp;

    if-ne v2, v0, :cond_1

    sget-object v0, LfI1;->f:LfI1;

    invoke-virtual {p0, v0}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    invoke-virtual {v4}, LOp;->e()[B

    move-result-object v0

    const-string v1, "didReceiveResponseData"

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v1, v0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object v0

    if-ne v0, v1, :cond_2

    invoke-virtual {v4}, LOp;->e()[B

    move-result-object v0

    return-object v0

    :cond_2
    :goto_0
    return-object v3
.end method

.method public final h(Ljava/util/List;Lkotlin/jvm/functions/Function1;)V
    .locals 2

    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object v0

    invoke-interface {p1, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object p1

    invoke-interface {p2, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    new-instance v0, LS;

    const/16 v1, 0x15

    invoke-direct {v0, v1, p1, p2}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, Lexpo/modules/fetch/NativeResponse;->f:Ljava/util/ArrayList;

    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public final onFailure(Lokhttp3/Call;Ljava/io/IOException;)V
    .locals 3

    const-string v0, "call"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "e"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Canceled"

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object p1, LfI1;->c:LfI1;

    sget-object v0, LfI1;->d:LfI1;

    sget-object v1, LfI1;->f:LfI1;

    sget-object v2, LfI1;->g:LfI1;

    filled-new-array {p1, v0, v1, v2}, [LfI1;

    move-result-object p1

    invoke-virtual {p0, p1}, Lexpo/modules/fetch/NativeResponse;->e([LfI1;)Z

    move-result p1

    if-eqz p1, :cond_1

    :goto_0
    return-void

    :cond_1
    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object p1

    if-ne p1, v1, :cond_2

    invoke-static {p2}, La61;->p0(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v0, "didFailWithError"

    invoke-virtual {p0, v0, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_2
    iput-object p2, p0, Lexpo/modules/fetch/NativeResponse;->h:Ljava/lang/Exception;

    sget-object p1, LfI1;->h:LfI1;

    invoke-virtual {p0, p1}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    const/4 p1, 0x0

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "readyForJSFinalization"

    invoke-virtual {p0, p2, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public final onResponse(Lokhttp3/Call;Lokhttp3/Response;)V
    .locals 6

    const-string v0, "call"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "response"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Lokhttp3/Response;->isRedirect()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lexpo/modules/fetch/NativeResponse;->i:Lexpo/modules/fetch/NativeRequestRedirect;

    sget-object v0, Lexpo/modules/fetch/NativeRequestRedirect;->ERROR:Lexpo/modules/fetch/NativeRequestRedirect;

    if-ne p1, v0, :cond_1

    invoke-virtual {p2}, Lokhttp3/Response;->close()V

    new-instance p1, Lexpo/modules/fetch/FetchRedirectException;

    invoke-direct {p1}, Lexpo/modules/fetch/FetchRedirectException;-><init>()V

    iput-object p1, p0, Lexpo/modules/fetch/NativeResponse;->h:Ljava/lang/Exception;

    invoke-virtual {p0}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object p2

    sget-object v0, LfI1;->f:LfI1;

    if-ne p2, v0, :cond_0

    invoke-static {p1}, La61;->p0(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string p2, "didFailWithError"

    invoke-virtual {p0, p2, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_0
    sget-object p1, LfI1;->h:LfI1;

    invoke-virtual {p0, p1}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    const/4 p1, 0x0

    new-array p1, p1, [Ljava/lang/Object;

    const-string p2, "readyForJSFinalization"

    invoke-virtual {p0, p2, p1}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_1
    invoke-virtual {p2}, Lokhttp3/Response;->code()I

    move-result v2

    invoke-virtual {p2}, Lokhttp3/Response;->message()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p2}, Lokhttp3/Response;->headers()Lokhttp3/Headers;

    move-result-object p1

    new-instance v1, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {p1, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lkotlin/Pair;

    iget-object v4, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-virtual {p2}, Lokhttp3/Response;->isRedirect()Z

    move-result v5

    invoke-virtual {p2}, Lokhttp3/Response;->request()Lokhttp3/Request;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/Request;->url()Lokhttp3/HttpUrl;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/HttpUrl;->toString()Ljava/lang/String;

    move-result-object v4

    new-instance v0, LD61;

    invoke-direct/range {v0 .. v5}, LD61;-><init>(Ljava/util/ArrayList;ILjava/lang/String;Ljava/lang/String;Z)V

    iput-object v0, p0, Lexpo/modules/fetch/NativeResponse;->g:LD61;

    sget-object p1, LfI1;->d:LfI1;

    invoke-virtual {p0, p1}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    new-instance p1, Lz61;

    const/4 v0, 0x0

    invoke-direct {p1, p2, p0, v0}, Lz61;-><init>(Lokhttp3/Response;Lexpo/modules/fetch/NativeResponse;LyF;)V

    const/4 p2, 0x3

    iget-object v1, p0, Lexpo/modules/fetch/NativeResponse;->c:LSG;

    invoke-static {v1, v0, v0, p1, p2}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void
.end method
