.class public final LcI;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:LdI;


# direct methods
.method public constructor <init>(LdI;LyF;)V
    .locals 0

    iput-object p1, p0, LcI;->g:LdI;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LcI;

    iget-object v1, p0, LcI;->g:LdI;

    invoke-direct {v0, v1, p2}, LcI;-><init>(LdI;LyF;)V

    iput-object p1, v0, LcI;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LcI;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LcI;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LcI;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LcI;->f:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object v0, p0, LcI;->g:LdI;

    iget-object v1, v0, LdI;->b:Ljava/util/concurrent/atomic/AtomicReference;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Ljava/util/concurrent/atomic/AtomicReference;->getAndSet(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LZA0;

    iget-object v3, v0, LdI;->b:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v4, LbI;

    invoke-direct {v4, v1, v0, v2}, LbI;-><init>(LZA0;LdI;LyF;)V

    const/4 v0, 0x3

    invoke-static {p1, v2, v2, v4, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1

    :cond_0
    invoke-virtual {v3, v2, p1}, Ljava/util/concurrent/atomic/AtomicReference;->compareAndSet(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
