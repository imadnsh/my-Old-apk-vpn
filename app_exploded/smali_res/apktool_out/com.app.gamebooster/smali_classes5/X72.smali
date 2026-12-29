.class public final LX72;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:I

.field public final synthetic h:LV31;

.field public final synthetic i:J

.field public final synthetic j:Ls31;


# direct methods
.method public constructor <init>(LV31;JLs31;LyF;)V
    .locals 0

    iput-object p1, p0, LX72;->h:LV31;

    iput-wide p2, p0, LX72;->i:J

    iput-object p4, p0, LX72;->j:Ls31;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LX72;

    iget-wide v2, p0, LX72;->i:J

    iget-object v4, p0, LX72;->j:Ls31;

    iget-object v1, p0, LX72;->h:LV31;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LX72;-><init>(LV31;JLs31;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LX72;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LX72;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LX72;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LX72;->g:I

    iget-object v2, p0, LX72;->j:Ls31;

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, LX72;->h:LV31;

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LX72;->f:Ljava/lang/Object;

    check-cast v0, LFr1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LX72;->f:Ljava/lang/Object;

    check-cast v1, LV31;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-interface {v5}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LFr1;

    if-eqz p1, :cond_4

    new-instance v1, LEr1;

    invoke-direct {v1, p1}, LEr1;-><init>(LFr1;)V

    if-eqz v2, :cond_3

    iput-object v5, p0, LX72;->f:Ljava/lang/Object;

    iput v4, p0, LX72;->g:I

    move-object p1, v2

    check-cast p1, Lt31;

    invoke-virtual {p1, v1, p0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object v1, v5

    :goto_0
    const/4 p1, 0x0

    invoke-interface {v1, p1}, LV31;->setValue(Ljava/lang/Object;)V

    :cond_4
    new-instance p1, LFr1;

    iget-wide v6, p0, LX72;->i:J

    invoke-direct {p1, v6, v7}, LFr1;-><init>(J)V

    if-eqz v2, :cond_6

    iput-object p1, p0, LX72;->f:Ljava/lang/Object;

    iput v3, p0, LX72;->g:I

    check-cast v2, Lt31;

    invoke-virtual {v2, p1, p0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_5

    :goto_1
    return-object v0

    :cond_5
    move-object v0, p1

    :goto_2
    move-object p1, v0

    :cond_6
    invoke-interface {v5, p1}, LV31;->setValue(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
