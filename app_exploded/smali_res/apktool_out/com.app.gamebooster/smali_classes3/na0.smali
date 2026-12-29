.class public final Lna0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LGT1;

.field public final synthetic h:Ly90;

.field public final synthetic i:Lb2;

.field public final synthetic j:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LGT1;Ly90;LS31;Ljava/lang/Object;LyF;)V
    .locals 0

    iput-object p1, p0, Lna0;->g:LGT1;

    iput-object p2, p0, Lna0;->h:Ly90;

    check-cast p3, Lb2;

    iput-object p3, p0, Lna0;->i:Lb2;

    iput-object p4, p0, Lna0;->j:Ljava/lang/Object;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, Lna0;

    iget-object v3, p0, Lna0;->i:Lb2;

    iget-object v4, p0, Lna0;->j:Ljava/lang/Object;

    iget-object v1, p0, Lna0;->g:LGT1;

    iget-object v2, p0, Lna0;->h:Ly90;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lna0;-><init>(LGT1;Ly90;LS31;Ljava/lang/Object;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lna0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lna0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lna0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lna0;->f:I

    const/4 v2, 0x4

    const/4 v3, 0x3

    const/4 v4, 0x1

    iget-object v5, p0, Lna0;->h:Ly90;

    const/4 v6, 0x2

    iget-object v7, p0, Lna0;->i:Lb2;

    if-eqz v1, :cond_3

    if-eq v1, v4, :cond_2

    if-eq v1, v6, :cond_1

    if-eq v1, v3, :cond_2

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LFT1;->a:LQc1;

    iget-object v1, p0, Lna0;->g:LGT1;

    if-ne v1, p1, :cond_4

    iput v4, p0, Lna0;->f:I

    invoke-interface {v5, v7, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    goto :goto_2

    :cond_4
    sget-object p1, LFT1;->b:Ltd1;

    const/4 v4, 0x0

    if-ne v1, p1, :cond_6

    invoke-virtual {v7}, Lb2;->h()Lp22;

    move-result-object p1

    new-instance v1, Lla0;

    invoke-direct {v1, v6, v4}, LP32;-><init>(ILyF;)V

    iput v6, p0, Lna0;->f:I

    invoke-static {p1, v1, p0}, LC90;->D(Ly90;Lkotlin/jvm/functions/Function2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    :goto_1
    iput v3, p0, Lna0;->f:I

    invoke-interface {v5, v7, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    goto :goto_2

    :cond_6
    invoke-virtual {v7}, Lb2;->h()Lp22;

    move-result-object p1

    invoke-interface {v1, p1}, LGT1;->a(Lp22;)Ly90;

    move-result-object p1

    invoke-static {p1}, LC90;->u(Ly90;)Ly90;

    move-result-object p1

    new-instance v1, Lma0;

    iget-object v3, p0, Lna0;->j:Ljava/lang/Object;

    invoke-direct {v1, v5, v7, v3, v4}, Lma0;-><init>(Ly90;LS31;Ljava/lang/Object;LyF;)V

    iput v2, p0, Lna0;->f:I

    invoke-static {p1, v1, p0}, LC90;->s(Ly90;Lkotlin/jvm/functions/Function2;LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    :goto_2
    return-object v0

    :cond_7
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
