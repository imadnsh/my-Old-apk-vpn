.class public final LNb2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LOb2;

.field public final synthetic h:LqP1;

.field public final synthetic i:LSG;

.field public final synthetic j:Lkotlin/jvm/functions/Function2;


# direct methods
.method public constructor <init>(LOb2;LqP1;LSG;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, LNb2;->g:LOb2;

    iput-object p2, p0, LNb2;->h:LqP1;

    iput-object p3, p0, LNb2;->i:LSG;

    iput-object p4, p0, LNb2;->j:Lkotlin/jvm/functions/Function2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LNb2;

    iget-object v3, p0, LNb2;->i:LSG;

    iget-object v4, p0, LNb2;->j:Lkotlin/jvm/functions/Function2;

    iget-object v1, p0, LNb2;->g:LOb2;

    iget-object v2, p0, LNb2;->h:LqP1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LNb2;-><init>(LOb2;LqP1;LSG;Lkotlin/jvm/functions/Function2;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LNb2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LNb2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LNb2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LNb2;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :cond_2
    iget-object p1, p0, LNb2;->g:LOb2;

    iget-object v1, p1, LOb2;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v3

    iget-object v1, p0, LNb2;->h:LqP1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    cmp-long v1, v3, v5

    sget-object v3, LTi2;->a:LTi2;

    if-lez v1, :cond_4

    invoke-virtual {p1}, LOb2;->a()J

    move-result-wide v4

    iput v2, p0, LNb2;->f:I

    invoke-static {v4, v5}, LFB1;->I0(J)J

    move-result-wide v4

    invoke-static {v4, v5, p0}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v1, LTG;->a:LTG;

    if-ne p1, v1, :cond_3

    move-object v3, p1

    :cond_3
    if-ne v3, v0, :cond_2

    return-object v0

    :cond_4
    new-instance p1, Landroidx/glance/session/TimeoutCancellationException;

    iget-object v0, p0, LNb2;->j:Lkotlin/jvm/functions/Function2;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    const-string v1, "Timed out of executing block."

    invoke-direct {p1, v1, v0}, Landroidx/glance/session/TimeoutCancellationException;-><init>(Ljava/lang/String;I)V

    iget-object v0, p0, LNb2;->i:LSG;

    invoke-static {v0, p1}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-object v3
.end method
