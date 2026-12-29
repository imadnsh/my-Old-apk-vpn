.class public final LQb2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:LqP1;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;LqP1;LyF;)V
    .locals 0

    iput-object p1, p0, LQb2;->h:Lkotlin/jvm/functions/Function2;

    iput-object p2, p0, LQb2;->i:LqP1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3

    new-instance v0, LQb2;

    iget-object v1, p0, LQb2;->h:Lkotlin/jvm/functions/Function2;

    iget-object v2, p0, LQb2;->i:LqP1;

    invoke-direct {v0, v1, v2, p2}, LQb2;-><init>(Lkotlin/jvm/functions/Function2;LqP1;LyF;)V

    iput-object p1, v0, LQb2;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LQb2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LQb2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LQb2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LQb2;->f:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, LQb2;->g:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LQb2;->g:Ljava/lang/Object;

    move-object v7, p1

    check-cast v7, LSG;

    new-instance v8, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v8, v2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    new-instance v4, LPb2;

    iget-object v6, p0, LQb2;->i:LqP1;

    const/4 v9, 0x0

    iget-object v5, p0, LQb2;->h:Lkotlin/jvm/functions/Function2;

    invoke-direct/range {v4 .. v9}, LPb2;-><init>(Lkotlin/jvm/functions/Function2;LqP1;LSG;Ljava/util/concurrent/atomic/AtomicReference;LyF;)V

    iput-object v8, p0, LQb2;->g:Ljava/lang/Object;

    iput v3, p0, LQb2;->f:I

    invoke-static {v4, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, v8

    :goto_0
    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LZA0;

    if-eqz v0, :cond_3

    invoke-interface {v0, v2}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_3
    return-object p1
.end method
