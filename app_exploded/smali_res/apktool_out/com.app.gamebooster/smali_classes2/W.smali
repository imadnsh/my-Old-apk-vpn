.class public final LW;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LFr1;

.field public g:I

.field public final synthetic h:Lj0;

.field public final synthetic i:J

.field public final synthetic j:Ls31;


# direct methods
.method public constructor <init>(Lj0;JLs31;LyF;)V
    .locals 0

    iput-object p1, p0, LW;->h:Lj0;

    iput-wide p2, p0, LW;->i:J

    iput-object p4, p0, LW;->j:Ls31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LW;

    iget-wide v2, p0, LW;->i:J

    iget-object v4, p0, LW;->j:Ls31;

    iget-object v1, p0, LW;->h:Lj0;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LW;-><init>(Lj0;JLs31;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LW;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LW;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LW;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LW;->g:I

    iget-object v2, p0, LW;->h:Lj0;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LW;->f:LFr1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lj0;->w0()Z

    move-result p1

    if-eqz p1, :cond_3

    sget-wide v5, LNx;->a:J

    iput v4, p0, LW;->g:I

    invoke-static {v5, v6, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    new-instance p1, LFr1;

    iget-wide v4, p0, LW;->i:J

    invoke-direct {p1, v4, v5}, LFr1;-><init>(J)V

    iput-object p1, p0, LW;->f:LFr1;

    iput v3, p0, LW;->g:I

    iget-object v1, p0, LW;->j:Ls31;

    check-cast v1, Lt31;

    invoke-virtual {v1, p1, p0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    move-object v0, p1

    :goto_2
    iput-object v0, v2, Lj0;->n:LFr1;

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
