.class public final Lb0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Ls31;

.field public final synthetic h:LFr1;

.field public final synthetic i:Z

.field public final synthetic j:Lj0;


# direct methods
.method public constructor <init>(Ls31;LFr1;ZLj0;LyF;)V
    .locals 0

    iput-object p1, p0, Lb0;->g:Ls31;

    iput-object p2, p0, Lb0;->h:LFr1;

    iput-boolean p3, p0, Lb0;->i:Z

    iput-object p4, p0, Lb0;->j:Lj0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, Lb0;

    iget-boolean v3, p0, Lb0;->i:Z

    iget-object v4, p0, Lb0;->j:Lj0;

    iget-object v1, p0, Lb0;->g:Ls31;

    iget-object v2, p0, Lb0;->h:LFr1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Lb0;-><init>(Ls31;LFr1;ZLj0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lb0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lb0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lb0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lb0;->f:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    iget-object v4, p0, Lb0;->h:LFr1;

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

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

    sget-wide v5, LNx;->a:J

    iput v3, p0, Lb0;->f:I

    invoke-static {v5, v6, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    iput v2, p0, Lb0;->f:I

    iget-object p1, p0, Lb0;->g:Ls31;

    check-cast p1, Lt31;

    invoke-virtual {p1, v4, p0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    :goto_2
    iget-boolean p1, p0, Lb0;->i:Z

    iget-object v0, p0, Lb0;->j:Lj0;

    if-eqz p1, :cond_5

    iput-object v4, v0, Lj0;->r:LFr1;

    goto :goto_3

    :cond_5
    iput-object v4, v0, Lj0;->n:LFr1;

    :goto_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
