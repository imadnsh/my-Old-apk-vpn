.class public final LHg0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LLg;


# direct methods
.method public constructor <init>(LLg;LyF;)V
    .locals 0

    iput-object p1, p0, LHg0;->h:LLg;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LHg0;

    iget-object v1, p0, LHg0;->h:LLg;

    invoke-direct {v0, v1, p2}, LHg0;-><init>(LLg;LyF;)V

    iput-object p1, v0, LHg0;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LvR1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LHg0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LHg0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LHg0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LHg0;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LHg0;->g:Ljava/lang/Object;

    check-cast p1, LvR1;

    iget-object v1, p0, LHg0;->h:LLg;

    iget v1, v1, LLg;->a:I

    invoke-static {v1}, Luh0;->p(I)Ljava/lang/String;

    move-result-object v1

    iput v3, p0, LHg0;->f:I

    iget-object p1, p1, LvR1;->a:Ljava/util/LinkedHashMap;

    invoke-interface {p1, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVg;

    if-eqz p1, :cond_2

    iget-object v1, p1, LVg;->c:Ljr;

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Ljr;->h(Ljava/lang/Throwable;)Z

    iget-object v1, p1, LVg;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object p1, p1, LVg;->l:LaB0;

    invoke-virtual {p1, v3}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    if-ne v2, v0, :cond_3

    return-object v0

    :cond_3
    return-object v2
.end method
