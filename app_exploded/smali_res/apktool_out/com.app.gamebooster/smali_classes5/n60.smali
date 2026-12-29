.class public final Ln60;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lj60;


# direct methods
.method public constructor <init>(Lj60;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lj60;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Ln60;->g:Lj60;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Ln60;

    iget-object v1, p0, Ln60;->g:Lj60;

    invoke-direct {v0, v1, p1}, Ln60;-><init>(Lj60;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Ln60;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Ln60;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Ln60;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Ln60;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, Ln60;->g:Lj60;

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    move-exception p1

    goto :goto_1

    :catch_1
    move-exception p1

    goto :goto_2

    :cond_2
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_3
    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->C(LHG;)Z

    move-result p1

    if-eqz p1, :cond_6

    iget-object p1, v4, Lj60;->a:LWl0;

    check-cast p1, Lcom/onesignal/core/internal/application/impl/a;

    invoke-virtual {p1}, Lcom/onesignal/core/internal/application/impl/a;->e()Z

    move-result p1

    if-nez p1, :cond_4

    goto :goto_5

    :cond_4
    iget-object p1, v4, Lj60;->b:LpD;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LoD;

    invoke-virtual {p1}, LoD;->getAppId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_5

    :try_start_1
    iput v3, p0, Ln60;->f:I

    invoke-static {v4, p1, p0}, Lj60;->a(Lj60;Ljava/lang/String;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_5

    goto :goto_4

    :goto_1
    const-string v1, "FeatureFlagsRefreshService: fetch failed"

    invoke-static {v1, p1}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_3

    :goto_2
    throw p1

    :cond_5
    :goto_3
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput v2, p0, Ln60;->f:I

    const-wide/32 v5, 0x75300

    invoke-static {v5, v6, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    :goto_4
    return-object v0

    :cond_6
    :goto_5
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
