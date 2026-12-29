.class public final Lpl0;
.super Lg11;
.source "SourceFile"

# interfaces
.implements LXp1;


# instance fields
.field public a:Ls31;

.field public b:Lil0;


# direct methods
.method public static final r0(Lpl0;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p1, Lll0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lll0;

    iget v1, v0, Lll0;->i:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lll0;->i:I

    goto :goto_0

    :cond_0
    new-instance v0, Lll0;

    invoke-direct {v0, p0, p1}, Lll0;-><init>(Lpl0;LAF;)V

    :goto_0
    iget-object p1, v0, Lll0;->g:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lll0;->i:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Lll0;->f:Lil0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lpl0;->b:Lil0;

    if-nez p1, :cond_4

    new-instance p1, Lil0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iget-object v2, p0, Lpl0;->a:Ls31;

    iput-object p1, v0, Lll0;->f:Lil0;

    iput v3, v0, Lll0;->i:I

    check-cast v2, Lt31;

    invoke-virtual {v2, p1, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object v0

    if-ne v0, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p1

    :goto_1
    iput-object v0, p0, Lpl0;->b:Lil0;

    :cond_4
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method public static final s0(Lpl0;LAF;)Ljava/lang/Object;
    .locals 4

    instance-of v0, p1, Lml0;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lml0;

    iget v1, v0, Lml0;->h:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lml0;->h:I

    goto :goto_0

    :cond_0
    new-instance v0, Lml0;

    invoke-direct {v0, p0, p1}, Lml0;-><init>(Lpl0;LAF;)V

    :goto_0
    iget-object p1, v0, Lml0;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lml0;->h:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lpl0;->b:Lil0;

    if-eqz p1, :cond_4

    new-instance v2, Ljl0;

    invoke-direct {v2, p1}, Ljl0;-><init>(Lil0;)V

    iget-object p1, p0, Lpl0;->a:Ls31;

    iput v3, v0, Lml0;->h:I

    check-cast p1, Lt31;

    invoke-virtual {p1, v2, v0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    iput-object p1, p0, Lpl0;->b:Lil0;

    :cond_4
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final V()V
    .locals 0

    invoke-virtual {p0}, Lpl0;->t0()V

    return-void
.end method

.method public final m(LLp1;LNp1;J)V
    .locals 0

    sget-object p3, LNp1;->b:LNp1;

    if-ne p2, p3, :cond_1

    iget p1, p1, LLp1;->f:I

    const/4 p2, 0x4

    const/4 p3, 0x3

    const/4 p4, 0x0

    if-ne p1, p2, :cond_0

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object p1

    new-instance p2, Lnl0;

    invoke-direct {p2, p0, p4}, Lnl0;-><init>(Lpl0;LyF;)V

    invoke-static {p1, p4, p4, p2, p3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    return-void

    :cond_0
    const/4 p2, 0x5

    if-ne p1, p2, :cond_1

    invoke-virtual {p0}, Lg11;->getCoroutineScope()LSG;

    move-result-object p1

    new-instance p2, Lol0;

    invoke-direct {p2, p0, p4}, Lol0;-><init>(Lpl0;LyF;)V

    invoke-static {p1, p4, p4, p2, p3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_1
    return-void
.end method

.method public final onDetach()V
    .locals 0

    invoke-virtual {p0}, Lpl0;->t0()V

    return-void
.end method

.method public final t0()V
    .locals 2

    iget-object v0, p0, Lpl0;->b:Lil0;

    if-eqz v0, :cond_0

    new-instance v1, Ljl0;

    invoke-direct {v1, v0}, Ljl0;-><init>(Lil0;)V

    iget-object v0, p0, Lpl0;->a:Ls31;

    check-cast v0, Lt31;

    invoke-virtual {v0, v1}, Lt31;->b(LRx0;)Z

    const/4 v0, 0x0

    iput-object v0, p0, Lpl0;->b:Lil0;

    :cond_0
    return-void
.end method
