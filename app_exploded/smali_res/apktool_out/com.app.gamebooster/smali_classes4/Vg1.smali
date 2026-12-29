.class public final LVg1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lbh1;

.field public final synthetic h:LQg1;


# direct methods
.method public constructor <init>(Lbh1;LQg1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lbh1;",
            "LQg1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LVg1;->g:Lbh1;

    iput-object p2, p0, LVg1;->h:LQg1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LVg1;

    iget-object v1, p0, LVg1;->g:Lbh1;

    iget-object v2, p0, LVg1;->h:LQg1;

    invoke-direct {v0, v1, v2, p1}, LVg1;-><init>(Lbh1;LQg1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LVg1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LVg1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LVg1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LVg1;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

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

    iget-object p1, p0, LVg1;->g:Lbh1;

    iget-object p1, p1, Lbh1;->b:Lco0;

    iput v3, p0, LVg1;->f:I

    check-cast p1, Loh1;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "OutcomeEventsCache.saveUniqueOutcomeEventParams(eventParams: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, LVg1;->h:LQg1;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v4, 0x29

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x0

    invoke-static {v1, v4}, LPS0;->a(Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v1, LIO;->b:LIO;

    new-instance v5, Lnh1;

    invoke-direct {v5, v3, p1, v4}, Lnh1;-><init>(LQg1;Loh1;LyF;)V

    invoke-static {v1, v5, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    return-object v2
.end method
