.class public final LwK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LAK;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LAK;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, LwK;->h:LAK;

    iput-object p2, p0, LwK;->i:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LwK;

    iget-object v1, p0, LwK;->h:LAK;

    iget-object v2, p0, LwK;->i:Lkotlin/jvm/functions/Function2;

    invoke-direct {v0, v1, v2, p2}, LwK;-><init>(LAK;Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object p1, v0, LwK;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LwK;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LwK;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LwK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LwK;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LwK;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    invoke-static {}, LC90;->a()LQA;

    move-result-object v1

    iget-object v3, p0, LwK;->h:LAK;

    iget-object v4, v3, LAK;->h:LQ71;

    invoke-virtual {v4}, LQ71;->v()Lb02;

    move-result-object v4

    new-instance v5, LUZ0;

    iget-object v6, p0, LwK;->i:Lkotlin/jvm/functions/Function2;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    invoke-direct {v5, v6, v1, v4, p1}, LUZ0;-><init>(Lkotlin/jvm/functions/Function2;LQA;Lb02;LHG;)V

    iget-object p1, v3, LAK;->l:LRQ1;

    iget-object v3, p1, LRQ1;->c:Ljava/lang/Object;

    check-cast v3, Ljr;

    invoke-interface {v3, v5}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, LLv;

    if-eqz v4, :cond_3

    invoke-static {v3}, LNv;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_2

    new-instance p1, Lkotlinx/coroutines/channels/ClosedSendChannelException;

    const-string v0, "Channel was closed normally"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    :cond_2
    throw p1

    :cond_3
    instance-of v3, v3, LMv;

    if-nez v3, :cond_6

    iget-object v3, p1, LRQ1;->d:Ljava/lang/Object;

    check-cast v3, LQ71;

    iget-object v3, v3, LQ71;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result v3

    if-nez v3, :cond_4

    iget-object v3, p1, LRQ1;->a:Ljava/lang/Object;

    check-cast v3, LSG;

    new-instance v4, LbU1;

    const/4 v5, 0x0

    invoke-direct {v4, p1, v5}, LbU1;-><init>(LRQ1;LyF;)V

    const/4 p1, 0x3

    invoke-static {v3, v5, v5, v4, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_4
    iput v2, p0, LwK;->f:I

    invoke-virtual {v1, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    return-object p1

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Check failed."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
