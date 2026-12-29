.class public final LBy1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Lkotlinx/coroutines/sync/Mutex;

.field public g:LP32;

.field public h:I

.field public i:I

.field public synthetic j:Ljava/lang/Object;

.field public final synthetic k:LPy1;

.field public final synthetic l:LP32;


# direct methods
.method public constructor <init>(LPy1;Lkotlin/jvm/functions/Function2;LyF;)V
    .locals 0

    iput-object p1, p0, LBy1;->k:LPy1;

    check-cast p2, LP32;

    iput-object p2, p0, LBy1;->l:LP32;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LBy1;

    iget-object v1, p0, LBy1;->k:LPy1;

    iget-object v2, p0, LBy1;->l:LP32;

    invoke-direct {v0, v1, v2, p2}, LBy1;-><init>(LPy1;Lkotlin/jvm/functions/Function2;LyF;)V

    iput-object p1, v0, LBy1;->j:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LBy1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LBy1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LBy1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    iget-object v0, p0, LBy1;->j:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, LBy1;->i:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_2

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_0

    iget-object v0, p0, LBy1;->f:Lkotlinx/coroutines/sync/Mutex;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget v2, p0, LBy1;->h:I

    iget-object v4, p0, LBy1;->g:LP32;

    check-cast v4, Lkotlin/jvm/functions/Function2;

    iget-object v6, p0, LBy1;->f:Lkotlinx/coroutines/sync/Mutex;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object p1, v6

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LBy1;->k:LPy1;

    iget-object p1, p1, LPy1;->o:Lj41;

    iput-object v0, p0, LBy1;->j:Ljava/lang/Object;

    iput-object p1, p0, LBy1;->f:Lkotlinx/coroutines/sync/Mutex;

    iget-object v2, p0, LBy1;->l:LP32;

    iput-object v2, p0, LBy1;->g:LP32;

    const/4 v6, 0x0

    iput v6, p0, LBy1;->h:I

    iput v4, p0, LBy1;->i:I

    invoke-virtual {p1, p0}, Lj41;->e(LyF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v1, :cond_3

    goto :goto_1

    :cond_3
    move-object v4, v2

    move v2, v6

    :goto_0
    :try_start_1
    iput-object v5, p0, LBy1;->j:Ljava/lang/Object;

    iput-object p1, p0, LBy1;->f:Lkotlinx/coroutines/sync/Mutex;

    iput-object v5, p0, LBy1;->g:LP32;

    iput v2, p0, LBy1;->h:I

    iput v3, p0, LBy1;->i:I

    invoke-interface {v4, v0, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v0, v1, :cond_4

    :goto_1
    return-object v1

    :cond_4
    move-object v0, p1

    :goto_2
    check-cast v0, Lj41;

    invoke-virtual {v0, v5}, Lj41;->g(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_1
    move-exception v0

    move-object v7, v0

    move-object v0, p1

    move-object p1, v7

    :goto_3
    check-cast v0, Lj41;

    invoke-virtual {v0, v5}, Lj41;->g(Ljava/lang/Object;)V

    throw p1
.end method
