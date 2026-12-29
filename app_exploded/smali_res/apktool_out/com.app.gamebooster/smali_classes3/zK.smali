.class public final LzK;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:LWE1;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LWE1;

.field public final synthetic j:LAK;

.field public final synthetic k:Ljava/lang/Object;

.field public final synthetic l:Z


# direct methods
.method public constructor <init>(LWE1;LAK;Ljava/lang/Object;ZLyF;)V
    .locals 0

    iput-object p1, p0, LzK;->i:LWE1;

    iput-object p2, p0, LzK;->j:LAK;

    iput-object p3, p0, LzK;->k:Ljava/lang/Object;

    iput-boolean p4, p0, LzK;->l:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LzK;

    iget-object v3, p0, LzK;->k:Ljava/lang/Object;

    iget-boolean v4, p0, LzK;->l:Z

    iget-object v1, p0, LzK;->i:LWE1;

    iget-object v2, p0, LzK;->j:LAK;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LzK;-><init>(LWE1;LAK;Ljava/lang/Object;ZLyF;)V

    iput-object p1, v0, LzK;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LE70;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LzK;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LzK;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LzK;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LzK;->g:I

    iget-object v2, p0, LzK;->k:Ljava/lang/Object;

    iget-object v3, p0, LzK;->j:LAK;

    iget-object v4, p0, LzK;->i:LWE1;

    const/4 v5, 0x2

    const/4 v6, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v6, :cond_1

    if-ne v1, v5, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LzK;->f:LWE1;

    iget-object v6, p0, LzK;->h:Ljava/lang/Object;

    check-cast v6, LE70;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LzK;->h:Ljava/lang/Object;

    check-cast p1, LE70;

    invoke-virtual {v3}, LAK;->g()LVU1;

    move-result-object v1

    iput-object p1, p0, LzK;->h:Ljava/lang/Object;

    iput-object v4, p0, LzK;->f:LWE1;

    iput v6, p0, LzK;->g:I

    iget-object v1, v1, LVU1;->b:LQ71;

    iget-object v1, v1, LQ71;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result v1

    new-instance v6, Ljava/lang/Integer;

    invoke-direct {v6, v1}, Ljava/lang/Integer;-><init>(I)V

    if-ne v6, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object v1, v6

    move-object v6, p1

    move-object p1, v1

    move-object v1, v4

    :goto_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    iput p1, v1, LWE1;->a:I

    const/4 p1, 0x0

    iput-object p1, p0, LzK;->h:Ljava/lang/Object;

    iput-object p1, p0, LzK;->f:LWE1;

    iput v5, p0, LzK;->g:I

    invoke-virtual {v6, v2, p0}, LE70;->b(Ljava/lang/Object;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    :goto_2
    iget-boolean p1, p0, LzK;->l:Z

    if-eqz p1, :cond_6

    iget-object p1, v3, LAK;->h:LQ71;

    new-instance v0, LtJ;

    if-eqz v2, :cond_5

    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    goto :goto_3

    :cond_5
    const/4 v1, 0x0

    :goto_3
    iget v3, v4, LWE1;->a:I

    invoke-direct {v0, v2, v1, v3}, LtJ;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {p1, v0}, LQ71;->K(Lb02;)V

    :cond_6
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
