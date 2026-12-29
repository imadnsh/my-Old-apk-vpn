.class public final LgA;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:[Ly90;

.field public final synthetic h:I

.field public final synthetic i:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final synthetic j:Ljr;


# direct methods
.method public constructor <init>([Ly90;ILjava/util/concurrent/atomic/AtomicInteger;Ljr;LyF;)V
    .locals 0

    iput-object p1, p0, LgA;->g:[Ly90;

    iput p2, p0, LgA;->h:I

    iput-object p3, p0, LgA;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    iput-object p4, p0, LgA;->j:Ljr;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LgA;

    iget-object v3, p0, LgA;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v4, p0, LgA;->j:Ljr;

    iget-object v1, p0, LgA;->g:[Ly90;

    iget v2, p0, LgA;->h:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LgA;-><init>([Ly90;ILjava/util/concurrent/atomic/AtomicInteger;Ljr;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LgA;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LgA;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LgA;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LgA;->f:I

    const/4 v2, 0x0

    iget-object v3, p0, LgA;->i:Ljava/util/concurrent/atomic/AtomicInteger;

    iget-object v4, p0, LgA;->j:Ljr;

    const/4 v5, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v5, :cond_0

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

    :try_start_1
    iget-object p1, p0, LgA;->g:[Ly90;

    iget v1, p0, LgA;->h:I

    aget-object p1, p1, v1

    new-instance v6, LfA;

    invoke-direct {v6, v4, v1}, LfA;-><init>(Ljr;I)V

    iput v5, p0, LgA;->f:I

    invoke-interface {p1, v6, p0}, Ly90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result p1

    if-nez p1, :cond_3

    invoke-virtual {v4, v2}, Ljr;->h(Ljava/lang/Throwable;)Z

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :goto_1
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {v4, v2}, Ljr;->h(Ljava/lang/Throwable;)Z

    :cond_4
    throw p1
.end method
