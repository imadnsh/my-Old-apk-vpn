.class public final Lz61;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Throwable;

.field public g:I

.field public final synthetic h:Lokhttp3/Response;

.field public final synthetic i:Lexpo/modules/fetch/NativeResponse;


# direct methods
.method public constructor <init>(Lokhttp3/Response;Lexpo/modules/fetch/NativeResponse;LyF;)V
    .locals 0

    iput-object p1, p0, Lz61;->h:Lokhttp3/Response;

    iput-object p2, p0, Lz61;->i:Lexpo/modules/fetch/NativeResponse;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lz61;

    iget-object v0, p0, Lz61;->h:Lokhttp3/Response;

    iget-object v1, p0, Lz61;->i:Lexpo/modules/fetch/NativeResponse;

    invoke-direct {p1, v0, v1, p2}, Lz61;-><init>(Lokhttp3/Response;Lexpo/modules/fetch/NativeResponse;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lz61;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lz61;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lz61;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lz61;->g:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    iget-object v6, p0, Lz61;->h:Lokhttp3/Response;

    const/4 v7, 0x0

    iget-object v8, p0, Lz61;->i:Lexpo/modules/fetch/NativeResponse;

    if-eqz v1, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-eq v1, v3, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    iget-object v0, p0, Lz61;->f:Ljava/lang/Throwable;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v6}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_5

    :cond_4
    :try_start_1
    iput v5, p0, Lz61;->g:I

    invoke-static {v8, p1, p0}, Lexpo/modules/fetch/NativeResponse;->c(Lexpo/modules/fetch/NativeResponse;Lokio/BufferedSource;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_5

    goto :goto_3

    :cond_5
    :goto_0
    sget-object p1, Lr91;->a:Lr91;

    sget-object v1, LJU;->a:LAP;

    sget-object v1, LIO;->b:LIO;

    invoke-virtual {p1, v1}, Lr0;->plus(LHG;)LHG;

    move-result-object p1

    new-instance v1, Ly61;

    invoke-direct {v1, v6, v7}, Ly61;-><init>(Lokhttp3/Response;LyF;)V

    iput v4, p0, Lz61;->g:I

    invoke-static {p1, v1, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_3

    :cond_6
    :goto_1
    invoke-virtual {v8}, Lexpo/modules/fetch/NativeResponse;->d()LfI1;

    move-result-object p1

    sget-object v0, LfI1;->f:LfI1;

    const/4 v1, 0x0

    if-ne p1, v0, :cond_7

    const-string p1, "didComplete"

    new-array v0, v1, [Ljava/lang/Object;

    invoke-virtual {v8, p1, v0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    :cond_7
    sget-object p1, LfI1;->e:LfI1;

    invoke-virtual {v8, p1}, Lexpo/modules/fetch/NativeResponse;->f(LfI1;)V

    const-string p1, "readyForJSFinalization"

    new-array v0, v1, [Ljava/lang/Object;

    invoke-virtual {v8, p1, v0}, Lexpo/modules/kotlin/sharedobjects/SharedObject;->b(Ljava/lang/String;[Ljava/lang/Object;)V

    return-object v2

    :goto_2
    sget-object v1, Lr91;->a:Lr91;

    sget-object v2, LJU;->a:LAP;

    sget-object v2, LIO;->b:LIO;

    invoke-virtual {v1, v2}, Lr0;->plus(LHG;)LHG;

    move-result-object v1

    new-instance v2, Ly61;

    invoke-direct {v2, v6, v7}, Ly61;-><init>(Lokhttp3/Response;LyF;)V

    iput-object p1, p0, Lz61;->f:Ljava/lang/Throwable;

    iput v3, p0, Lz61;->g:I

    invoke-static {v1, v2, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_8

    :goto_3
    return-object v0

    :cond_8
    move-object v0, p1

    :goto_4
    throw v0

    :cond_9
    :goto_5
    return-object v2
.end method
