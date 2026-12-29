.class public final LDq;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LGq;

.field public final synthetic h:Lk91;

.field public final synthetic i:Lf3;


# direct methods
.method public constructor <init>(LGq;Lk91;Lf3;LyF;)V
    .locals 0

    iput-object p1, p0, LDq;->g:LGq;

    iput-object p2, p0, LDq;->h:Lk91;

    iput-object p3, p0, LDq;->i:Lf3;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LDq;

    iget-object v0, p0, LDq;->h:Lk91;

    iget-object v1, p0, LDq;->i:Lf3;

    iget-object v2, p0, LDq;->g:LGq;

    invoke-direct {p1, v2, v0, v1, p2}, LDq;-><init>(LGq;Lk91;Lf3;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LDq;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LDq;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LDq;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LDq;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LDq;->g:LGq;

    iget-object v4, p1, LGq;->a:LQE;

    new-instance v1, LCq;

    iget-object v5, p0, LDq;->h:Lk91;

    iget-object v6, p0, LDq;->i:Lf3;

    invoke-direct {v1, p1, v5, v6}, LCq;-><init>(LGq;Lk91;Lf3;)V

    iput v3, p0, LDq;->f:I

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v1}, LCq;->invoke()Ljava/lang/Object;

    move-result-object p1

    move-object v5, p1

    check-cast v5, LiE1;

    if-eqz v5, :cond_8

    const-wide/16 v8, 0x0

    const/4 v10, 0x3

    const-wide/16 v6, 0x0

    invoke-static/range {v4 .. v10}, LQE;->s0(LQE;LiE1;JJI)Z

    move-result p1

    if-nez p1, :cond_8

    new-instance p1, Lnu;

    invoke-static {p0}, Lbv2;->y(LyF;)LyF;

    move-result-object v5

    invoke-direct {p1, v3, v5}, Lnu;-><init>(ILyF;)V

    invoke-virtual {p1}, Lnu;->t()V

    new-instance v5, LNE;

    invoke-direct {v5, v1, p1}, LNE;-><init>(LCq;Lnu;)V

    iget-object v6, v4, LQE;->f:Lty2;

    iget-object v7, v6, Lty2;->a:Ljava/lang/Object;

    check-cast v7, LX31;

    invoke-virtual {v1}, LCq;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LiE1;

    if-nez v1, :cond_2

    invoke-virtual {p1, v2}, Lnu;->resumeWith(Ljava/lang/Object;)V

    goto :goto_4

    :cond_2
    new-instance v8, LS;

    const/4 v9, 0x5

    invoke-direct {v8, v9, v6, v5}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1, v8}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    iget v6, v7, LX31;->c:I

    const/4 v8, 0x0

    invoke-static {v8, v6}, Lfk0;->w0(II)LBx0;

    move-result-object v6

    iget v9, v6, Lzx0;->a:I

    iget v6, v6, Lzx0;->b:I

    if-gt v9, v6, :cond_6

    :goto_0
    iget-object v10, v7, LX31;->a:[Ljava/lang/Object;

    aget-object v10, v10, v6

    check-cast v10, LNE;

    iget-object v10, v10, LNE;->a:LCq;

    invoke-virtual {v10}, LCq;->invoke()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LiE1;

    if-nez v10, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v1, v10}, LiE1;->e(LiE1;)LiE1;

    move-result-object v11

    invoke-virtual {v11, v1}, LiE1;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_4

    add-int/2addr v6, v3

    invoke-virtual {v7, v6, v5}, LX31;->a(ILjava/lang/Object;)V

    goto :goto_3

    :cond_4
    invoke-virtual {v11, v10}, LiE1;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_5

    new-instance v10, Ljava/util/concurrent/CancellationException;

    const-string v11, "bringIntoView call interrupted by a newer, non-overlapping call"

    invoke-direct {v10, v11}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    iget v11, v7, LX31;->c:I

    sub-int/2addr v11, v3

    if-gt v11, v6, :cond_5

    :goto_1
    iget-object v12, v7, LX31;->a:[Ljava/lang/Object;

    aget-object v12, v12, v6

    check-cast v12, LNE;

    iget-object v12, v12, LNE;->b:Lnu;

    invoke-virtual {v12, v10}, Lnu;->j(Ljava/lang/Throwable;)Z

    if-eq v11, v6, :cond_5

    add-int/lit8 v11, v11, 0x1

    goto :goto_1

    :cond_5
    :goto_2
    if-eq v6, v9, :cond_6

    add-int/lit8 v6, v6, -0x1

    goto :goto_0

    :cond_6
    invoke-virtual {v7, v8, v5}, LX31;->a(ILjava/lang/Object;)V

    :goto_3
    iget-boolean v1, v4, LQE;->i:Z

    if-nez v1, :cond_7

    const-wide/16 v5, 0x0

    invoke-virtual {v4, v5, v6}, LQE;->t0(J)V

    :cond_7
    :goto_4
    invoke-virtual {p1}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object v1, LTG;->a:LTG;

    if-ne p1, v1, :cond_8

    goto :goto_5

    :cond_8
    move-object p1, v2

    :goto_5
    if-ne p1, v0, :cond_9

    return-object v0

    :cond_9
    return-object v2
.end method
