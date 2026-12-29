.class public final LgK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LtJ;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LAK;


# direct methods
.method public constructor <init>(LAK;LyF;)V
    .locals 0

    iput-object p1, p0, LgK;->i:LAK;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LgK;

    iget-object v1, p0, LgK;->i:LAK;

    invoke-direct {v0, v1, p2}, LgK;-><init>(LAK;LyF;)V

    iput-object p1, v0, LgK;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LgK;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LgK;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LgK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LgK;->g:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x3

    const/4 v4, 0x1

    iget-object v5, p0, LgK;->i:LAK;

    const/4 v6, 0x2

    const/4 v7, 0x0

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v6, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LgK;->f:LtJ;

    iget-object v4, p0, LgK;->h:Ljava/lang/Object;

    check-cast v4, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    iget-object v1, p0, LgK;->h:Ljava/lang/Object;

    check-cast v1, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v4, v1

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LgK;->h:Ljava/lang/Object;

    check-cast p1, LA90;

    iput-object p1, p0, LgK;->h:Ljava/lang/Object;

    iput v4, p0, LgK;->g:I

    iget-object v1, v5, LAK;->c:LSG;

    invoke-interface {v1}, LSG;->getCoroutineContext()LHG;

    move-result-object v1

    new-instance v4, LtK;

    invoke-direct {v4, v5, v7}, LtK;-><init>(LAK;LyF;)V

    invoke-static {v1, v4, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    goto :goto_2

    :cond_4
    move-object v4, p1

    move-object p1, v1

    :goto_0
    move-object v1, p1

    check-cast v1, Lb02;

    instance-of p1, v1, LtJ;

    if-eqz p1, :cond_5

    move-object p1, v1

    check-cast p1, LtJ;

    iget-object p1, p1, LtJ;->b:Ljava/lang/Object;

    iput-object v4, p0, LgK;->h:Ljava/lang/Object;

    move-object v8, v1

    check-cast v8, LtJ;

    iput-object v8, p0, LgK;->f:LtJ;

    iput v6, p0, LgK;->g:I

    invoke-interface {v4, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_2

    :cond_5
    instance-of p1, v1, LGi2;

    if-nez p1, :cond_9

    instance-of p1, v1, LdD1;

    if-nez p1, :cond_8

    instance-of p1, v1, LV70;

    if-eqz p1, :cond_6

    goto :goto_3

    :cond_6
    :goto_1
    iget-object p1, v5, LAK;->h:LQ71;

    iget-object p1, p1, LQ71;->a:Ljava/lang/Object;

    check-cast p1, Lg02;

    new-instance v8, LZJ;

    invoke-direct {v8, v5, v7}, LZJ;-><init>(LAK;LyF;)V

    new-instance v9, LJ90;

    invoke-direct {v9, p1, v8}, LJ90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;)V

    new-instance p1, LaK;

    invoke-direct {p1, v6, v7}, LP32;-><init>(ILyF;)V

    new-instance v6, LW90;

    const/4 v8, 0x0

    invoke-direct {v6, v9, p1, v8}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    new-instance p1, LbK;

    invoke-direct {p1, v1, v7}, LbK;-><init>(Lb02;LyF;)V

    new-instance v1, LJ90;

    const/4 v8, 0x3

    invoke-direct {v1, v6, p1, v8}, LJ90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    new-instance p1, LfK;

    const/4 v6, 0x0

    invoke-direct {p1, v1, v6}, LfK;-><init>(Ljava/lang/Object;I)V

    new-instance v1, LcK;

    invoke-direct {v1, v5, v7}, LcK;-><init>(LAK;LyF;)V

    new-instance v5, LH90;

    invoke-direct {v5, p1, v1}, LH90;-><init>(Ly90;LHe0;)V

    iput-object v7, p0, LgK;->h:Ljava/lang/Object;

    iput-object v7, p0, LgK;->f:LtJ;

    iput v3, p0, LgK;->g:I

    invoke-static {p0, v5, v4}, LC90;->w(LAF;Ly90;LA90;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    :goto_2
    return-object v0

    :cond_7
    :goto_3
    return-object v2

    :cond_8
    check-cast v1, LdD1;

    iget-object p1, v1, LdD1;->b:Ljava/lang/Throwable;

    throw p1

    :cond_9
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
