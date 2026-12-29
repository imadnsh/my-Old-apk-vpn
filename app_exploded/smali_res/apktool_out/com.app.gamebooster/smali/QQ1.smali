.class public final LQQ1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LRQ1;

.field public final synthetic h:J


# direct methods
.method public constructor <init>(LRQ1;JLyF;)V
    .locals 0

    iput-object p1, p0, LQQ1;->g:LRQ1;

    iput-wide p2, p0, LQQ1;->h:J

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance p1, LQQ1;

    iget-object v0, p0, LQQ1;->g:LRQ1;

    iget-wide v1, p0, LQQ1;->h:J

    invoke-direct {p1, v0, v1, v2, p2}, LQQ1;-><init>(LRQ1;JLyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LQQ1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LQQ1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LQQ1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LQQ1;->f:I

    iget-object v2, p0, LQQ1;->g:LRQ1;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/16 v4, 0x1388

    iget-wide v6, p0, LQQ1;->h:J

    sub-long/2addr v4, v6

    iput v3, p0, LQQ1;->f:I

    invoke-static {v4, v5, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, v2, LRQ1;->b:Ljava/lang/Object;

    check-cast p1, Lg02;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Lg02;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
