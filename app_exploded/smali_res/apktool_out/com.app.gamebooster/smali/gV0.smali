.class public final LgV0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LhV0;


# direct methods
.method public constructor <init>(LhV0;LyF;)V
    .locals 0

    iput-object p1, p0, LgV0;->g:LhV0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LgV0;

    iget-object v0, p0, LgV0;->g:LhV0;

    invoke-direct {p1, v0, p2}, LgV0;-><init>(LhV0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LgV0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LgV0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LgV0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LgV0;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, LgV0;->g:LhV0;

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_3
    :goto_0
    iget-object p1, v4, LhV0;->k:Ljr;

    if-eqz p1, :cond_4

    iput v3, p0, LgV0;->f:I

    invoke-virtual {p1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    iget-object p1, v4, LhV0;->f:Lwo1;

    if-eqz p1, :cond_3

    new-instance p1, LSB0;

    const/16 v1, 0xd

    invoke-direct {p1, v1}, LSB0;-><init>(I)V

    iput v2, p0, LgV0;->f:I

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object v1

    invoke-static {v1}, LIK1;->e0(LHG;)LN11;

    move-result-object v1

    new-instance v5, LIh0;

    const/4 v6, 0x2

    invoke-direct {v5, p1, v6}, LIh0;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-interface {v1, v5, p0}, LN11;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    :goto_2
    return-object v0

    :cond_5
    :goto_3
    iget-object p1, v4, LhV0;->f:Lwo1;

    if-eqz p1, :cond_3

    check-cast p1, Lyo1;

    invoke-virtual {p1}, Lyo1;->d()V

    goto :goto_0
.end method
