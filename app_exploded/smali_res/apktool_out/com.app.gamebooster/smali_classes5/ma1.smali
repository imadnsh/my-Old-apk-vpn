.class public final Lma1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:LTE1;

.field public g:I

.field public final synthetic h:Lqa1;

.field public final synthetic i:Lfc1;

.field public final synthetic j:LTE1;

.field public final synthetic k:LH91;


# direct methods
.method public constructor <init>(Lqa1;Lfc1;LTE1;LH91;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lqa1;",
            "Lfc1;",
            "LTE1;",
            "LH91;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lma1;->h:Lqa1;

    iput-object p2, p0, Lma1;->i:Lfc1;

    iput-object p3, p0, Lma1;->j:LTE1;

    iput-object p4, p0, Lma1;->k:LH91;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 6

    new-instance v0, Lma1;

    iget-object v3, p0, Lma1;->j:LTE1;

    iget-object v4, p0, Lma1;->k:LH91;

    iget-object v1, p0, Lma1;->h:Lqa1;

    iget-object v2, p0, Lma1;->i:Lfc1;

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lma1;-><init>(Lqa1;Lfc1;LTE1;LH91;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lma1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lma1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lma1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lma1;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lma1;->f:LTE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lma1;->h:Lqa1;

    iget-object p1, p1, Lqa1;->f:LFn0;

    check-cast p1, Lva1;

    const-string v1, "willDisplayEvent"

    iget-object v3, p0, Lma1;->i:Lfc1;

    invoke-static {v3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p1, Lva1;->l:LF20;

    new-instance v1, LCa1;

    invoke-direct {v1, v3}, LCa1;-><init>(LTn0;)V

    invoke-virtual {p1, v1}, LF20;->a(Lkotlin/jvm/functions/Function1;)V

    iget-boolean p1, v3, Lfc1;->b:Z

    if-eqz p1, :cond_3

    iget-object p1, p0, Lma1;->j:LTE1;

    const/4 v1, 0x0

    iput-boolean v1, p1, LTE1;->a:Z

    iget-object v1, p0, Lma1;->k:LH91;

    iget-object v1, v1, LH91;->a:LUq2;

    iput-object p1, p0, Lma1;->f:LTE1;

    iput v2, p0, Lma1;->g:I

    iget-object v1, v1, LUq2;->a:Ljr;

    invoke-virtual {v1, p0}, Ljr;->d(LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    move-object p1, v1

    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v0, LTE1;->a:Z

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
