.class public final LXJ;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/io/Serializable;

.field public h:Ljava/lang/Object;

.field public i:Ljava/lang/Object;

.field public j:Ljava/util/Iterator;

.field public k:I

.field public l:I

.field public final synthetic m:LAK;

.field public final synthetic n:LTs;


# direct methods
.method public constructor <init>(LAK;LTs;LyF;)V
    .locals 0

    iput-object p1, p0, LXJ;->m:LAK;

    iput-object p2, p0, LXJ;->n:LTs;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LXJ;

    iget-object v1, p0, LXJ;->m:LAK;

    iget-object v2, p0, LXJ;->n:LTs;

    invoke-direct {v0, v1, v2, p1}, LXJ;-><init>(LAK;LTs;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LXJ;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LXJ;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LXJ;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LXJ;->l:I

    iget-object v2, p0, LXJ;->n:LTs;

    const/4 v3, 0x4

    const/4 v4, 0x3

    const/4 v5, 0x2

    iget-object v6, p0, LXJ;->m:LAK;

    const/4 v7, 0x1

    const/4 v8, 0x0

    if-eqz v1, :cond_4

    if-eq v1, v7, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget v0, p0, LXJ;->k:I

    iget-object v1, p0, LXJ;->f:Ljava/lang/Object;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LXJ;->h:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/sync/Mutex;

    iget-object v2, p0, LXJ;->g:Ljava/io/Serializable;

    check-cast v2, LYE1;

    iget-object v4, p0, LXJ;->f:Ljava/lang/Object;

    check-cast v4, LTE1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_2
    iget-object v1, p0, LXJ;->j:Ljava/util/Iterator;

    iget-object v9, p0, LXJ;->i:Ljava/lang/Object;

    check-cast v9, LWJ;

    iget-object v10, p0, LXJ;->h:Ljava/lang/Object;

    check-cast v10, LYE1;

    iget-object v11, p0, LXJ;->g:Ljava/io/Serializable;

    check-cast v11, LTE1;

    iget-object v12, p0, LXJ;->f:Ljava/lang/Object;

    check-cast v12, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    iget-object v1, p0, LXJ;->i:Ljava/lang/Object;

    check-cast v1, LYE1;

    iget-object v9, p0, LXJ;->h:Ljava/lang/Object;

    check-cast v9, LYE1;

    iget-object v10, p0, LXJ;->g:Ljava/io/Serializable;

    check-cast v10, LTE1;

    iget-object v11, p0, LXJ;->f:Ljava/lang/Object;

    check-cast v11, Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_4
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance v11, Lj41;

    invoke-direct {v11}, Lj41;-><init>()V

    new-instance v10, LTE1;

    invoke-direct {v10}, Ljava/lang/Object;-><init>()V

    new-instance v1, LYE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v11, p0, LXJ;->f:Ljava/lang/Object;

    iput-object v10, p0, LXJ;->g:Ljava/io/Serializable;

    iput-object v1, p0, LXJ;->h:Ljava/lang/Object;

    iput-object v1, p0, LXJ;->i:Ljava/lang/Object;

    iput v7, p0, LXJ;->l:I

    invoke-static {v6, v7, p0}, LAK;->f(LAK;ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    goto/16 :goto_4

    :cond_5
    move-object v9, v1

    :goto_0
    check-cast p1, LtJ;

    iget-object p1, p1, LtJ;->b:Ljava/lang/Object;

    iput-object p1, v1, LYE1;->a:Ljava/lang/Object;

    new-instance p1, LWJ;

    invoke-direct {p1, v11, v10, v9, v6}, LWJ;-><init>(Lkotlinx/coroutines/sync/Mutex;LTE1;LYE1;LAK;)V

    iget-object v1, v2, LTs;->d:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    if-eqz v1, :cond_8

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object v12, v11

    move-object v11, v10

    move-object v10, v9

    move-object v9, p1

    :cond_6
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_7

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/jvm/functions/Function2;

    iput-object v12, p0, LXJ;->f:Ljava/lang/Object;

    iput-object v11, p0, LXJ;->g:Ljava/io/Serializable;

    iput-object v10, p0, LXJ;->h:Ljava/lang/Object;

    iput-object v9, p0, LXJ;->i:Ljava/lang/Object;

    iput-object v1, p0, LXJ;->j:Ljava/util/Iterator;

    iput v5, p0, LXJ;->l:I

    invoke-interface {p1, v9, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_4

    :cond_7
    move-object v9, v10

    move-object v10, v11

    move-object v11, v12

    :cond_8
    iput-object v8, v2, LTs;->d:Ljava/lang/Object;

    iput-object v10, p0, LXJ;->f:Ljava/lang/Object;

    iput-object v9, p0, LXJ;->g:Ljava/io/Serializable;

    iput-object v11, p0, LXJ;->h:Ljava/lang/Object;

    iput-object v8, p0, LXJ;->i:Ljava/lang/Object;

    iput-object v8, p0, LXJ;->j:Ljava/util/Iterator;

    iput v4, p0, LXJ;->l:I

    move-object v1, v11

    check-cast v1, Lj41;

    invoke-virtual {v1, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_9

    goto :goto_4

    :cond_9
    move-object v2, v9

    move-object v4, v10

    :goto_2
    :try_start_0
    iput-boolean v7, v4, LTE1;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    check-cast v1, Lj41;

    invoke-virtual {v1, v8}, Lj41;->g(Ljava/lang/Object;)V

    iget-object v1, v2, LYE1;->a:Ljava/lang/Object;

    if-eqz v1, :cond_a

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result p1

    goto :goto_3

    :cond_a
    const/4 p1, 0x0

    :goto_3
    invoke-virtual {v6}, LAK;->g()LVU1;

    move-result-object v2

    iput-object v1, p0, LXJ;->f:Ljava/lang/Object;

    iput-object v8, p0, LXJ;->g:Ljava/io/Serializable;

    iput-object v8, p0, LXJ;->h:Ljava/lang/Object;

    iput p1, p0, LXJ;->k:I

    iput v3, p0, LXJ;->l:I

    invoke-virtual {v2}, LVU1;->a()Ljava/lang/Integer;

    move-result-object v2

    if-ne v2, v0, :cond_b

    :goto_4
    return-object v0

    :cond_b
    move v0, p1

    move-object p1, v2

    :goto_5
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    new-instance v2, LtJ;

    invoke-direct {v2, v1, v0, p1}, LtJ;-><init>(Ljava/lang/Object;II)V

    return-object v2

    :catchall_0
    move-exception p1

    check-cast v1, Lj41;

    invoke-virtual {v1, v8}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method
