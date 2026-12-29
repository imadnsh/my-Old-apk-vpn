.class public final LM9;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LQ9;

.field public final synthetic h:LHw0;


# direct methods
.method public constructor <init>(LQ9;LHw0;LyF;)V
    .locals 0

    iput-object p1, p0, LM9;->g:LQ9;

    iput-object p2, p0, LM9;->h:LHw0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LM9;

    iget-object v0, p0, LM9;->g:LQ9;

    iget-object v1, p0, LM9;->h:LHw0;

    invoke-direct {p1, v0, v1, p2}, LM9;-><init>(LQ9;LHw0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LM9;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LM9;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LM9;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LM9;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LSB0;

    const/16 v1, 0xd

    invoke-direct {p1, v1}, LSB0;-><init>(I)V

    iput v3, p0, LM9;->f:I

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object v1

    invoke-static {v1}, LIK1;->e0(LHG;)LN11;

    move-result-object v1

    new-instance v3, LIh0;

    const/4 v4, 0x2

    invoke-direct {v3, p1, v4}, LIh0;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-interface {v1, v3, p0}, LN11;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    iget-object p1, p0, LM9;->g:LQ9;

    invoke-virtual {p1}, LQ9;->i()LS31;

    move-result-object p1

    if-eqz p1, :cond_4

    new-instance v1, LL9;

    iget-object v3, p0, LM9;->h:LHw0;

    const/4 v4, 0x0

    invoke-direct {v1, v3, v4}, LL9;-><init>(Ljava/lang/Object;I)V

    iput v2, p0, LM9;->f:I

    check-cast p1, LpT1;

    invoke-static {p1, v1, p0}, LpT1;->k(LpT1;LA90;LyF;)V

    return-object v0

    :cond_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
