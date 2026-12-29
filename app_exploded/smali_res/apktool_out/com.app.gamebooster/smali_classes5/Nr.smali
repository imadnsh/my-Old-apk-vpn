.class public final LNr;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LMb;

.field public final synthetic h:F

.field public final synthetic i:Z

.field public final synthetic j:LRx0;


# direct methods
.method public constructor <init>(LMb;FZLpY0;LRx0;LyF;)V
    .locals 0

    iput-object p1, p0, LNr;->g:LMb;

    iput p2, p0, LNr;->h:F

    iput-boolean p3, p0, LNr;->i:Z

    iput-object p5, p0, LNr;->j:LRx0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, LNr;

    const/4 v4, 0x0

    iget-object v5, p0, LNr;->j:LRx0;

    iget-object v1, p0, LNr;->g:LMb;

    iget v2, p0, LNr;->h:F

    iget-boolean v3, p0, LNr;->i:Z

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, LNr;-><init>(LMb;FZLpY0;LRx0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LNr;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LNr;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LNr;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LNr;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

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

    return-object v2

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LNr;->g:LMb;

    iget-object v1, p1, LMb;->e:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LGV;

    iget v1, v1, LGV;->a:F

    iget v5, p0, LNr;->h:F

    invoke-static {v1, v5}, LGV;->b(FF)Z

    move-result v1

    if-nez v1, :cond_11

    iget-boolean v1, p0, LNr;->i:Z

    if-nez v1, :cond_3

    new-instance v1, LGV;

    invoke-direct {v1, v5}, LGV;-><init>(F)V

    iput v4, p0, LNr;->f:I

    invoke-virtual {p1, p0, v1}, LMb;->e(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_11

    goto/16 :goto_5

    :cond_3
    iget-object v1, p1, LMb;->e:LOl1;

    invoke-virtual {v1}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LGV;

    iget v1, v1, LGV;->a:F

    const/4 v4, 0x0

    invoke-static {v1, v4}, LGV;->b(FF)Z

    move-result v4

    const/4 v6, 0x0

    if-eqz v4, :cond_4

    new-instance v1, LFr1;

    const-wide/16 v7, 0x0

    invoke-direct {v1, v7, v8}, LFr1;-><init>(J)V

    goto :goto_0

    :cond_4
    const/4 v4, 0x0

    invoke-static {v1, v4}, LGV;->b(FF)Z

    move-result v4

    if-eqz v4, :cond_5

    new-instance v1, Lil0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    goto :goto_0

    :cond_5
    const/4 v4, 0x0

    invoke-static {v1, v4}, LGV;->b(FF)Z

    move-result v1

    if-eqz v1, :cond_6

    new-instance v1, LMa0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    goto :goto_0

    :cond_6
    move-object v1, v6

    :goto_0
    iput v3, p0, LNr;->f:I

    sget-object v3, LoZ;->b:Llf2;

    sget-object v4, LoZ;->a:Llf2;

    iget-object v7, p0, LNr;->j:LRx0;

    if-eqz v7, :cond_a

    instance-of v1, v7, LFr1;

    if-eqz v1, :cond_7

    :goto_1
    move-object v6, v4

    goto :goto_3

    :cond_7
    instance-of v1, v7, LpW;

    if-eqz v1, :cond_8

    goto :goto_1

    :cond_8
    instance-of v1, v7, Lil0;

    if-eqz v1, :cond_9

    goto :goto_1

    :cond_9
    instance-of v1, v7, LMa0;

    if-eqz v1, :cond_e

    goto :goto_1

    :cond_a
    if-eqz v1, :cond_e

    instance-of v4, v1, LFr1;

    if-eqz v4, :cond_b

    :goto_2
    move-object v6, v3

    goto :goto_3

    :cond_b
    instance-of v4, v1, LpW;

    if-eqz v4, :cond_c

    goto :goto_2

    :cond_c
    instance-of v4, v1, Lil0;

    if-eqz v4, :cond_d

    sget-object v6, LoZ;->c:Llf2;

    goto :goto_3

    :cond_d
    instance-of v1, v1, LMa0;

    if-eqz v1, :cond_e

    goto :goto_2

    :cond_e
    :goto_3
    if-eqz v6, :cond_10

    new-instance v1, LGV;

    invoke-direct {v1, v5}, LGV;-><init>(F)V

    invoke-static {p1, v1, v6, p0}, LMb;->c(LMb;Ljava/lang/Object;Lid;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_f

    goto :goto_4

    :cond_f
    move-object p1, v2

    goto :goto_4

    :cond_10
    new-instance v1, LGV;

    invoke-direct {v1, v5}, LGV;-><init>(F)V

    invoke-virtual {p1, p0, v1}, LMb;->e(LyF;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_f

    :goto_4
    if-ne p1, v0, :cond_11

    :goto_5
    return-object v0

    :cond_11
    return-object v2
.end method
