.class public final LMo0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/util/ArrayList;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Landroid/net/Network;


# direct methods
.method public constructor <init>(Landroid/net/Network;LyF;)V
    .locals 0

    iput-object p1, p0, LMo0;->i:Landroid/net/Network;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LMo0;

    iget-object v1, p0, LMo0;->i:Landroid/net/Network;

    invoke-direct {v0, v1, p2}, LMo0;-><init>(Landroid/net/Network;LyF;)V

    iput-object p1, v0, LMo0;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LMo0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LMo0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LMo0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LMo0;->h:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, LMo0;->g:I

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v2, :cond_1

    if-ne v2, v3, :cond_0

    iget-object v0, p0, LMo0;->f:Ljava/util/ArrayList;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LPo0;->b:Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    new-instance v2, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {p1, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    new-instance v6, LLo0;

    iget-object v7, p0, LMo0;->i:Landroid/net/Network;

    invoke-direct {v6, v5, v7, v4}, LLo0;-><init>(Ljava/util/List;Landroid/net/Network;LyF;)V

    invoke-static {v0, v6}, Lth0;->c(LSG;Lkotlin/jvm/functions/Function2;)LvQ;

    move-result-object v5

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    :try_start_1
    sget-object p1, LPo0;->a:LPo0;

    iput-object v4, p0, LMo0;->h:Ljava/lang/Object;

    iput-object v2, p0, LMo0;->f:Ljava/util/ArrayList;

    iput v3, p0, LMo0;->g:I

    invoke-virtual {p1, v2, p0}, LPo0;->a(Ljava/util/ArrayList;LAF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, v2

    :goto_1
    :try_start_2
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LuQ;

    check-cast v1, LnB0;

    invoke-virtual {v1, v4}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_2

    :cond_4
    return-object p1

    :catchall_1
    move-exception p1

    move-object v0, v2

    :goto_3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LuQ;

    check-cast v1, LnB0;

    invoke-virtual {v1, v4}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    goto :goto_4

    :cond_5
    throw p1
.end method
