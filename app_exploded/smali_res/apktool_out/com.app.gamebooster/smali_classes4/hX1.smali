.class public final LhX1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LHG;

.field public final synthetic i:Ly90;


# direct methods
.method public constructor <init>(LHG;Ly90;LyF;)V
    .locals 0

    iput-object p1, p0, LhX1;->h:LHG;

    iput-object p2, p0, LhX1;->i:Ly90;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LhX1;

    iget-object v1, p0, LhX1;->h:LHG;

    iget-object v2, p0, LhX1;->i:Ly90;

    invoke-direct {v0, v1, v2, p2}, LhX1;-><init>(LHG;Ly90;LyF;)V

    iput-object p1, v0, LhX1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lts1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LhX1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LhX1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LhX1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LhX1;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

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
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LhX1;->g:Ljava/lang/Object;

    check-cast p1, Lts1;

    sget-object v1, Lp00;->a:Lp00;

    iget-object v4, p0, LhX1;->h:LHG;

    invoke-static {v4, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    iget-object v5, p0, LhX1;->i:Ly90;

    if-eqz v1, :cond_3

    new-instance v1, LfX1;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, LfX1;-><init>(Lts1;I)V

    iput v3, p0, LhX1;->f:I

    invoke-interface {v5, v1, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_1

    :cond_3
    new-instance v1, LgX1;

    const/4 v3, 0x0

    invoke-direct {v1, v5, p1, v3}, LgX1;-><init>(Ly90;Lts1;LyF;)V

    iput v2, p0, LhX1;->f:I

    invoke-static {v4, v1, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
