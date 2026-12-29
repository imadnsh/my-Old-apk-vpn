.class public final LvK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:I

.field public final synthetic h:LAK;

.field public final synthetic i:LHG;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LAK;LHG;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, LvK;->h:LAK;

    iput-object p2, p0, LvK;->i:LHG;

    iput-object p3, p0, LvK;->j:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LvK;

    iget-object v1, p0, LvK;->i:LHG;

    iget-object v2, p0, LvK;->j:Lkotlin/jvm/functions/Function2;

    iget-object v3, p0, LvK;->h:LAK;

    invoke-direct {v0, v3, v1, v2, p1}, LvK;-><init>(LAK;LHG;Lkotlin/jvm/functions/Function2;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LvK;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LvK;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LvK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LvK;->g:I

    iget-object v2, p0, LvK;->h:LAK;

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LvK;->f:Ljava/lang/Object;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LvK;->f:Ljava/lang/Object;

    check-cast v1, LtJ;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v5, p0, LvK;->g:I

    invoke-static {v2, v5, p0}, LAK;->f(LAK;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_3

    :cond_4
    :goto_0
    move-object v1, p1

    check-cast v1, LtJ;

    new-instance p1, LuK;

    iget-object v6, p0, LvK;->j:Lkotlin/jvm/functions/Function2;

    const/4 v7, 0x0

    invoke-direct {p1, v6, v1, v7}, LuK;-><init>(Lkotlin/jvm/functions/Function2;LtJ;LyF;)V

    iput-object v1, p0, LvK;->f:Ljava/lang/Object;

    iput v4, p0, LvK;->g:I

    iget-object v4, p0, LvK;->i:LHG;

    invoke-static {v4, p1, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_3

    :cond_5
    :goto_1
    iget-object v4, v1, LtJ;->b:Ljava/lang/Object;

    if-eqz v4, :cond_6

    invoke-virtual {v4}, Ljava/lang/Object;->hashCode()I

    move-result v4

    goto :goto_2

    :cond_6
    const/4 v4, 0x0

    :goto_2
    iget v6, v1, LtJ;->c:I

    if-ne v4, v6, :cond_8

    iget-object v1, v1, LtJ;->b:Ljava/lang/Object;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    iput-object p1, p0, LvK;->f:Ljava/lang/Object;

    iput v3, p0, LvK;->g:I

    invoke-virtual {v2, p1, v5, p0}, LAK;->j(Ljava/lang/Object;ZLAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_7

    :goto_3
    return-object v0

    :cond_7
    return-object p1

    :cond_8
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Data in DataStore was mutated but DataStore is only compatible with Immutable types."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
