.class public final LcE1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LdE1;


# direct methods
.method public constructor <init>(LdE1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LdE1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LcE1;->g:LdE1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, LcE1;

    iget-object v1, p0, LcE1;->g:LdE1;

    invoke-direct {v0, v1, p1}, LcE1;-><init>(LdE1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LcE1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LcE1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LcE1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LcE1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LcE1;->g:LdE1;

    iget-object p1, p1, LdE1;->a:LYn0;

    iput v2, p0, LcE1;->f:I

    check-cast p1, LVf1;

    iget-object p1, p1, LVf1;->l:LQA;

    invoke-virtual {p1, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    iget-object p1, p0, LcE1;->g:LdE1;

    iget-object v0, p1, LdE1;->b:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LKq0;

    invoke-virtual {v0}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p1, LdE1;->b:LLq0;

    invoke-virtual {v1}, LmV1;->a()LQ01;

    move-result-object v1

    check-cast v1, LKq0;

    invoke-virtual {v1}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v1

    if-eqz v0, :cond_7

    sget-object v0, Ljm0;->a:Ljm0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, Ljm0;->b(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_7

    iget-object p1, p1, LdE1;->a:LYn0;

    const-class v0, LoT0;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    check-cast p1, LVf1;

    iget-object v1, p1, LVf1;->h:Ljava/util/ArrayList;

    monitor-enter v1

    :try_start_0
    iget-object p1, p1, LVf1;->h:Ljava/util/ArrayList;

    const/4 v3, 0x0

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_5

    :cond_4
    move v2, v3

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_5
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LVf1$b;

    iget-object v4, v4, LVf1$b;->a:LSf1;

    invoke-interface {v0, v4}, LXD0;->g(Ljava/lang/Object;)Z

    move-result v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v4, :cond_6

    :goto_2
    monitor-exit v1

    if-nez v2, :cond_7

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "User with externalId:"

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, p0, LcE1;->g:LdE1;

    iget-object v0, v0, LdE1;->b:LLq0;

    invoke-virtual {v0}, LmV1;->a()LQ01;

    move-result-object v0

    check-cast v0, LKq0;

    invoke-virtual {v0}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " was in a bad state, causing it to not update on OneSignal\'s backend! We are recovering and replaying all unsent operations now."

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, LPS0;->g(Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p1, p0, LcE1;->g:LdE1;

    iget-object v1, p1, LdE1;->a:LYn0;

    new-instance v2, LoT0;

    iget-object v3, p1, LdE1;->c:LpD;

    invoke-virtual {v3}, LmV1;->a()LQ01;

    move-result-object v3

    check-cast v3, LoD;

    invoke-virtual {v3}, LoD;->getAppId()Ljava/lang/String;

    move-result-object v3

    iget-object p1, p1, LdE1;->b:LLq0;

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object v4

    check-cast v4, LKq0;

    invoke-virtual {v4}, LKq0;->getOnesignalId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, LmV1;->a()LQ01;

    move-result-object p1

    check-cast p1, LKq0;

    invoke-virtual {p1}, LKq0;->getExternalId()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v2, v3, v4, p1, v0}, LoT0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1, v2}, LH02;->u(LYn0;LSf1;)V

    goto :goto_4

    :goto_3
    monitor-exit v1

    throw p1

    :cond_7
    :goto_4
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
