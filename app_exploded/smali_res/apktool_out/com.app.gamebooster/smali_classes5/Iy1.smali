.class public final LIy1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:LPy1;

.field public h:I

.field public i:I

.field public final synthetic j:LPy1;


# direct methods
.method public constructor <init>(LPy1;LyF;)V
    .locals 0

    iput-object p1, p0, LIy1;->j:LPy1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LIy1;

    iget-object v0, p0, LIy1;->j:LPy1;

    invoke-direct {p1, v0, p2}, LIy1;-><init>(LPy1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LIy1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LIy1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LIy1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LIy1;->i:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, LIy1;->g:LPy1;

    iget-object v1, p0, LIy1;->f:Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget v1, p0, LIy1;->h:I

    iget-object v3, p0, LIy1;->g:LPy1;

    iget-object v5, p0, LIy1;->f:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v5

    move v5, v1

    move-object v1, p1

    move-object p1, v3

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LIy1;->j:LPy1;

    iget-object v1, p1, LPy1;->o:Lj41;

    iput-object v1, p0, LIy1;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, p0, LIy1;->g:LPy1;

    const/4 v5, 0x0

    iput v5, p0, LIy1;->h:I

    iput v3, p0, LIy1;->i:I

    invoke-virtual {v1, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    :try_start_1
    iget-object v3, p1, LPy1;->n:LQA;

    iput-object v1, p0, LIy1;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object p1, p0, LIy1;->g:LPy1;

    iput v5, p0, LIy1;->h:I

    iput v2, p0, LIy1;->i:I

    invoke-virtual {v3, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    move-object v0, p1

    :goto_2
    iget-object p1, v0, LPy1;->h:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LQy1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_3

    :cond_5
    invoke-virtual {v0}, LPy1;->b()V

    iget-object p1, v0, LPy1;->g:Lzy1;

    invoke-virtual {p1}, Lzy1;->onDestroy()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    check-cast v1, Lj41;

    invoke-virtual {v1, v4}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_4
    check-cast v1, Lj41;

    invoke-virtual {v1, v4}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method
