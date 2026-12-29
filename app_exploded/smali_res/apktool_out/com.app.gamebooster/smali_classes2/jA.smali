.class public final LjA;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LA90;

.field public g:I

.field public final synthetic h:Lws1;

.field public final synthetic i:LA90;

.field public final synthetic j:LP32;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:LaB0;


# direct methods
.method public constructor <init>(Lws1;LA90;LHe0;Ljava/lang/Object;LaB0;LyF;)V
    .locals 0

    iput-object p1, p0, LjA;->h:Lws1;

    iput-object p2, p0, LjA;->i:LA90;

    check-cast p3, LP32;

    iput-object p3, p0, LjA;->j:LP32;

    iput-object p4, p0, LjA;->k:Ljava/lang/Object;

    iput-object p5, p0, LjA;->l:LaB0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LjA;

    iget-object v4, p0, LjA;->k:Ljava/lang/Object;

    iget-object v5, p0, LjA;->l:LaB0;

    iget-object v1, p0, LjA;->h:Lws1;

    iget-object v2, p0, LjA;->i:LA90;

    iget-object v3, p0, LjA;->j:LP32;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LjA;-><init>(Lws1;LA90;LHe0;Ljava/lang/Object;LaB0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LTi2;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LjA;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LjA;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LjA;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LjA;->g:I

    const/4 v2, 0x0

    const/4 v3, 0x3

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LjA;->f:LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    check-cast p1, LNv;

    iget-object p1, p1, LNv;->a:Ljava/lang/Object;

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v5, p0, LjA;->g:I

    iget-object p1, p0, LjA;->h:Lws1;

    invoke-virtual {p1, p0}, Lws1;->m(LP32;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_0
    instance-of v1, p1, LMv;

    if-eqz v1, :cond_6

    invoke-static {p1}, LNv;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_5

    new-instance p1, Lkotlinx/coroutines/flow/internal/AbortFlowException;

    iget-object v0, p0, LjA;->l:LaB0;

    invoke-direct {p1, v0}, Lkotlinx/coroutines/flow/internal/AbortFlowException;-><init>(Ljava/lang/Object;)V

    :cond_5
    throw p1

    :cond_6
    sget-object v1, LY51;->g:LpV;

    if-ne p1, v1, :cond_7

    move-object p1, v2

    :cond_7
    iget-object v1, p0, LjA;->i:LA90;

    iput-object v1, p0, LjA;->f:LA90;

    iput v4, p0, LjA;->g:I

    iget-object v4, p0, LjA;->j:LP32;

    iget-object v5, p0, LjA;->k:Ljava/lang/Object;

    invoke-interface {v4, v5, p1, p0}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_8

    goto :goto_2

    :cond_8
    :goto_1
    iput-object v2, p0, LjA;->f:LA90;

    iput v3, p0, LjA;->g:I

    invoke-interface {v1, p1, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    :goto_2
    return-object v0

    :cond_9
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
