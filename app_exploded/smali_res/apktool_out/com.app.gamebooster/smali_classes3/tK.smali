.class public final LtK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LAK;


# direct methods
.method public constructor <init>(LAK;LyF;)V
    .locals 0

    iput-object p1, p0, LtK;->g:LAK;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LtK;

    iget-object v0, p0, LtK;->g:LAK;

    invoke-direct {p1, v0, p2}, LtK;-><init>(LAK;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LtK;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LtK;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LtK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, LtK;->g:LAK;

    iget-object v1, v0, LAK;->h:LQ71;

    sget-object v2, LTG;->a:LTG;

    iget v3, p0, LtK;->f:I

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v3, :cond_2

    if-eq v3, v5, :cond_1

    if-ne v3, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v1}, LQ71;->v()Lb02;

    move-result-object p1

    instance-of p1, p1, LV70;

    if-eqz p1, :cond_3

    invoke-virtual {v1}, LQ71;->v()Lb02;

    move-result-object p1

    return-object p1

    :cond_3
    :try_start_1
    iput v5, p0, LtK;->f:I

    invoke-virtual {v0, p0}, LAK;->h(LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v2, :cond_4

    goto :goto_1

    :cond_4
    :goto_0
    iput v4, p0, LtK;->f:I

    const/4 p1, 0x0

    invoke-static {v0, p1, p0}, LAK;->e(LAK;ZLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v2, :cond_5

    :goto_1
    return-object v2

    :cond_5
    :goto_2
    check-cast p1, Lb02;

    return-object p1

    :goto_3
    new-instance v0, LdD1;

    const/4 v1, -0x1

    invoke-direct {v0, p1, v1}, LdD1;-><init>(Ljava/lang/Throwable;I)V

    return-object v0
.end method
