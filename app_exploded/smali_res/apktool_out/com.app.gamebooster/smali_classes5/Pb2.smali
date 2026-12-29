.class public final LPb2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lkotlin/jvm/functions/Function2;

.field public final synthetic i:LqP1;

.field public final synthetic j:LSG;

.field public final synthetic k:Ljava/util/concurrent/atomic/AtomicReference;


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function2;LqP1;LSG;Ljava/util/concurrent/atomic/AtomicReference;LyF;)V
    .locals 0

    iput-object p1, p0, LPb2;->h:Lkotlin/jvm/functions/Function2;

    iput-object p2, p0, LPb2;->i:LqP1;

    iput-object p3, p0, LPb2;->j:LSG;

    iput-object p4, p0, LPb2;->k:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LPb2;

    iget-object v3, p0, LPb2;->j:LSG;

    iget-object v4, p0, LPb2;->k:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v1, p0, LPb2;->h:Lkotlin/jvm/functions/Function2;

    iget-object v2, p0, LPb2;->i:LqP1;

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LPb2;-><init>(Lkotlin/jvm/functions/Function2;LqP1;LSG;Ljava/util/concurrent/atomic/AtomicReference;LyF;)V

    iput-object p1, v0, LPb2;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LPb2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LPb2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LPb2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LPb2;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LPb2;->g:Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, LSG;

    new-instance v3, LOb2;

    iget-object v7, p0, LPb2;->h:Lkotlin/jvm/functions/Function2;

    iget-object v8, p0, LPb2;->k:Ljava/util/concurrent/atomic/AtomicReference;

    iget-object v5, p0, LPb2;->i:LqP1;

    iget-object v6, p0, LPb2;->j:LSG;

    invoke-direct/range {v3 .. v8}, LOb2;-><init>(LSG;LqP1;LSG;Lkotlin/jvm/functions/Function2;Ljava/util/concurrent/atomic/AtomicReference;)V

    iput v2, p0, LPb2;->f:I

    iget-object p1, p0, LPb2;->h:Lkotlin/jvm/functions/Function2;

    invoke-interface {p1, v3, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
