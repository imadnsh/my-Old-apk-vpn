.class public final LeT;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LfT;


# direct methods
.method public constructor <init>(LfT;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LfT;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LeT;->g:LfT;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, LeT;

    iget-object v1, p0, LeT;->g:LfT;

    invoke-direct {v0, v1, p1}, LeT;-><init>(LfT;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LeT;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LeT;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LeT;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LeT;->f:I

    iget-object v2, p0, LeT;->g:LfT;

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

    iget-object p1, v2, LfT;->c:LIo0;

    iput v3, p0, LeT;->f:I

    check-cast p1, LFv1;

    invoke-virtual {p1, p0}, LFv1;->a(LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, LGv1;

    iget-object v0, v2, LfT;->d:LUn0;

    invoke-interface {v0}, LUn0;->j()Z

    move-result v0

    iget-object v1, v2, LfT;->e:Lip0;

    iget-object v2, p1, LGv1;->a:Ljava/lang/String;

    if-eqz v0, :cond_3

    iget-object p1, p1, LGv1;->b:LK22;

    goto :goto_1

    :cond_3
    sget-object p1, LK22;->NO_PERMISSION:LK22;

    :goto_1
    check-cast v1, Lw22;

    const-string v0, "pushTokenStatus"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v1, Lw22;->e:Lq22;

    invoke-virtual {v0}, Lq22;->a()LGo0;

    move-result-object v0

    instance-of v4, v0, LRi2;

    if-eqz v4, :cond_5

    sget-object v0, LL22;->PUSH:LL22;

    if-nez v2, :cond_4

    const-string v2, ""

    :cond_4
    invoke-virtual {v1, v0, v2, p1}, Lw22;->a(LL22;Ljava/lang/String;LK22;)V

    goto :goto_4

    :cond_5
    const-string v1, "null cannot be cast to non-null type com.onesignal.user.internal.Subscription"

    invoke-static {v0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Li22;

    iget-object v0, v0, Li22;->a:Lx22;

    if-eqz v2, :cond_6

    const-string v1, "address"

    const/16 v4, 0xc

    invoke-static {v0, v1, v2, v4}, LQ01;->J(LQ01;Ljava/lang/String;Ljava/lang/String;I)V

    :cond_6
    const/4 v1, 0x0

    if-nez v2, :cond_7

    invoke-virtual {p1}, LK22;->c()Z

    move-result v2

    if-eqz v2, :cond_7

    move v2, v3

    goto :goto_2

    :cond_7
    move v2, v1

    :goto_2
    invoke-virtual {v0}, Lx22;->getStatus()LK22;

    move-result-object v4

    sget-object v5, LK22;->SUBSCRIBED:LK22;

    if-ne v4, v5, :cond_8

    invoke-virtual {v0}, Lx22;->getAddress()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v4

    if-lez v4, :cond_8

    goto :goto_3

    :cond_8
    move v3, v1

    :goto_3
    if-eqz v2, :cond_9

    if-eqz v3, :cond_9

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SubscriptionManager: ignoring transient push token status "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " ("

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, LK22;->b()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ")."

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    :cond_9
    invoke-virtual {v0, p1}, Lx22;->S(LK22;)V

    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
