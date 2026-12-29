.class public final LJq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LNq2;


# direct methods
.method public constructor <init>(LNq2;LyF;)V
    .locals 0

    iput-object p1, p0, LJq2;->g:LNq2;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, LJq2;

    iget-object v1, p0, LJq2;->g:LNq2;

    invoke-direct {v0, v1, p1}, LJq2;-><init>(LNq2;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LJq2;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LJq2;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LJq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LJq2;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LJq2;->g:LNq2;

    iput v3, p0, LJq2;->f:I

    const-string v1, "Softrouter service"

    const/4 v3, 0x0

    :try_start_0
    iget-object v4, p1, LNq2;->b:LP61;

    iget-object v4, v4, LP61;->a:Lo30;

    invoke-static {}, Lcom/app/gamebooster/Utils;->getSimpleStatistics()Ljava/lang/String;

    move-result-object v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v4

    const-string v5, "getSimpleStatistics() error"

    invoke-static {v1, v5, v4}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    move-object v4, v3

    :goto_0
    if-eqz v4, :cond_4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_2

    goto :goto_2

    :cond_2
    :try_start_1
    invoke-static {v4}, LUv2;->Z(Ljava/lang/String;)LJU1;

    move-result-object v1
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_1

    iget-object v4, p1, LNq2;->g:LKG;

    new-instance v5, LKq2;

    invoke-direct {v5, p1, v1, v3}, LKq2;-><init>(LNq2;LJU1;LyF;)V

    invoke-static {v4, v5, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v1, LTG;->a:LTG;

    if-ne p1, v1, :cond_3

    goto :goto_3

    :cond_3
    :goto_1
    move-object p1, v2

    goto :goto_3

    :catch_1
    move-exception p1

    const-string v3, "Failed to parse simple statistics JSON"

    invoke-static {v1, v3, p1}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_1

    :cond_4
    :goto_2
    invoke-virtual {p1, p0}, LNq2;->e(LAF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v1, LTG;->a:LTG;

    if-ne p1, v1, :cond_3

    :goto_3
    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    return-object v2
.end method
