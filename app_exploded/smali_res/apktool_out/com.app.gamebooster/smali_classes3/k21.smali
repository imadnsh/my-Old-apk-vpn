.class public final Lk21;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ltv;


# direct methods
.method public constructor <init>(Ltv;LyF;)V
    .locals 0

    iput-object p1, p0, Lk21;->h:Ltv;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lk21;

    iget-object v1, p0, Lk21;->h:Ltv;

    invoke-direct {v0, v1, p2}, Lk21;-><init>(Ltv;LyF;)V

    iput-object p1, v0, Lk21;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lk21;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lk21;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lk21;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lk21;->f:I

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Lk21;->g:Ljava/lang/Object;

    check-cast v0, LZA0;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lk21;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    new-instance v1, Lj21;

    const/4 v4, 0x2

    invoke-direct {v1, v4, v3}, LP32;-><init>(ILyF;)V

    const/4 v4, 0x3

    invoke-static {p1, v3, v3, v1, v4}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    :try_start_1
    iget-object v1, p0, Lk21;->h:Ltv;

    iput-object p1, p0, Lk21;->g:Ljava/lang/Object;

    iput v2, p0, Lk21;->f:I

    invoke-interface {v1, p0}, LAD1;->d(LyF;)Ljava/lang/Object;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    move-object p1, v1

    :goto_0
    :try_start_2
    check-cast p1, Li21;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-interface {v0, v3}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    return-object p1

    :catchall_1
    move-exception v0

    move-object v5, v0

    move-object v0, p1

    move-object p1, v5

    :goto_1
    invoke-interface {v0, v3}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    throw p1
.end method
