.class public final LyP1;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:J

.field public final synthetic i:LXE1;


# direct methods
.method public constructor <init>(JLXE1;LyF;)V
    .locals 0

    iput-wide p1, p0, LyP1;->h:J

    iput-object p3, p0, LyP1;->i:LXE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LyP1;

    iget-wide v1, p0, LyP1;->h:J

    iget-object v3, p0, LyP1;->i:LXE1;

    invoke-direct {v0, v1, v2, v3, p2}, LyP1;-><init>(JLXE1;LyF;)V

    iput-object p1, v0, LyP1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lql;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LyP1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LyP1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LyP1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LyP1;->f:I

    iget-object v2, p0, LyP1;->i:LXE1;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LyP1;->g:Ljava/lang/Object;

    check-cast v0, Lql;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LyP1;->g:Ljava/lang/Object;

    check-cast p1, Lql;

    new-instance v1, Lca;

    const/16 v4, 0xc

    invoke-direct {v1, v2, v4}, Lca;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p0, LyP1;->g:Ljava/lang/Object;

    iput v3, p0, LyP1;->f:I

    iget-wide v3, p0, LyP1;->h:J

    invoke-static {p1, v3, v4, v1, p0}, LgW;->c(Lql;JLca;Lkm;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    move-object p1, v1

    :goto_0
    check-cast p1, LUp1;

    if-eqz p1, :cond_3

    iget-wide v1, v2, LXE1;->a:J

    const-wide v3, 0x7fffffff7fffffffL

    and-long/2addr v1, v3

    const-wide v3, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long p1, v1, v3

    if-eqz p1, :cond_3

    sget-object p1, LAV;->b:LAV;

    return-object p1

    :cond_3
    check-cast v0, LX32;

    iget-object p1, v0, LX32;->f:LZ32;

    iget-object p1, p1, LZ32;->f:LLp1;

    iget-object p1, p1, LLp1;->a:Ljava/lang/Object;

    invoke-static {p1}, Ltz;->Q0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LUp1;

    invoke-static {p1}, LpY0;->i(LUp1;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-virtual {p1}, LUp1;->a()V

    sget-object p1, LAV;->a:LAV;

    return-object p1

    :cond_4
    sget-object p1, LAV;->d:LAV;

    return-object p1
.end method
