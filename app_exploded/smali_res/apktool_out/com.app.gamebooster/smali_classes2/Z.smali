.class public final LZ;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LGr1;

.field public g:I

.field public final synthetic h:LZA0;

.field public final synthetic i:J

.field public final synthetic j:Ls31;


# direct methods
.method public constructor <init>(LZA0;JLs31;LyF;)V
    .locals 0

    iput-object p1, p0, LZ;->h:LZA0;

    iput-wide p2, p0, LZ;->i:J

    iput-object p4, p0, LZ;->j:Ls31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LZ;

    iget-wide v2, p0, LZ;->i:J

    iget-object v4, p0, LZ;->j:Ls31;

    iget-object v1, p0, LZ;->h:LZA0;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LZ;-><init>(LZA0;JLs31;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LZ;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LZ;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LZ;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LZ;->g:I

    iget-object v2, p0, LZ;->j:Ls31;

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
    iget-object v1, p0, LZ;->f:LGr1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v5, p0, LZ;->g:I

    iget-object p1, p0, LZ;->h:LZA0;

    invoke-interface {p1, p0}, LZA0;->C(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_0
    new-instance p1, LFr1;

    iget-wide v5, p0, LZ;->i:J

    invoke-direct {p1, v5, v6}, LFr1;-><init>(J)V

    new-instance v1, LGr1;

    invoke-direct {v1, p1}, LGr1;-><init>(LFr1;)V

    iput-object v1, p0, LZ;->f:LGr1;

    iput v4, p0, LZ;->g:I

    move-object v4, v2

    check-cast v4, Lt31;

    invoke-virtual {v4, p1, p0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto :goto_2

    :cond_5
    :goto_1
    const/4 p1, 0x0

    iput-object p1, p0, LZ;->f:LGr1;

    iput v3, p0, LZ;->g:I

    check-cast v2, Lt31;

    invoke-virtual {v2, v1, p0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_2
    return-object v0

    :cond_6
    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
