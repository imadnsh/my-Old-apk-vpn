.class public final Laa0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ly90;

.field public final synthetic i:LP32;


# direct methods
.method public constructor <init>(Ly90;LHe0;LyF;)V
    .locals 0

    iput-object p1, p0, Laa0;->h:Ly90;

    check-cast p2, LP32;

    iput-object p2, p0, Laa0;->i:LP32;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, Laa0;

    iget-object v1, p0, Laa0;->h:Ly90;

    iget-object v2, p0, Laa0;->i:LP32;

    invoke-direct {v0, v1, v2, p2}, Laa0;-><init>(Ly90;LHe0;LyF;)V

    iput-object p1, v0, Laa0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Laa0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Laa0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Laa0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Laa0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Laa0;->g:Ljava/lang/Object;

    check-cast v0, LZ90;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Laa0;->g:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object v1, p0, Laa0;->h:Ly90;

    new-instance v3, LZ90;

    iget-object v4, p0, Laa0;->i:LP32;

    invoke-direct {v3, v4, p1}, LZ90;-><init>(LHe0;LA90;)V

    :try_start_1
    iput-object v3, p0, Laa0;->g:Ljava/lang/Object;

    iput v2, p0, Laa0;->f:I

    invoke-interface {v1, v3, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lkotlinx/coroutines/flow/internal/AbortFlowException; {:try_start_1 .. :try_end_1} :catch_1

    if-ne p1, v0, :cond_2

    return-object v0

    :catch_1
    move-exception p1

    move-object v0, v3

    :goto_0
    iget-object v1, p1, Lkotlinx/coroutines/flow/internal/AbortFlowException;->a:Ljava/lang/Object;

    if-ne v1, v0, :cond_3

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->v(LHG;)V

    :cond_2
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_3
    throw p1
.end method
