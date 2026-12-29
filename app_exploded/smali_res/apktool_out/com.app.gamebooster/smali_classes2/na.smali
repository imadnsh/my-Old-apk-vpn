.class public final Lna;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Loa;


# direct methods
.method public constructor <init>(Loa;LyF;)V
    .locals 0

    iput-object p1, p0, Lna;->h:Loa;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lna;

    iget-object v1, p0, Lna;->h:Loa;

    invoke-direct {v0, v1, p2}, Lna;-><init>(Loa;LyF;)V

    iput-object p1, v0, Lna;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LIw0;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lna;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lna;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lna;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lna;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    iget-object v0, p0, Lna;->g:Ljava/lang/Object;

    check-cast v0, LIw0;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lna;->g:Ljava/lang/Object;

    check-cast p1, LIw0;

    iput-object p1, p0, Lna;->g:Ljava/lang/Object;

    iput v2, p0, Lna;->f:I

    new-instance v1, Lnu;

    invoke-static {p0}, Lbv2;->y(LyF;)LyF;

    move-result-object v3

    invoke-direct {v1, v2, v3}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v1}, Lnu;->t()V

    iget-object v2, p0, Lna;->h:Loa;

    iget-object v3, v2, Loa;->b:LO82;

    iget-object v4, v3, LO82;->a:LUo1;

    invoke-interface {v4}, LUo1;->b()V

    new-instance v5, LR82;

    invoke-direct {v5, v3, v4}, LR82;-><init>(LO82;LUo1;)V

    iget-object v3, v3, LO82;->b:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v3, v5}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    new-instance v3, Le3;

    const/4 v4, 0x4

    invoke-direct {v3, v4, p1, v2}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v3}, Lnu;->v(Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v1}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1
.end method
