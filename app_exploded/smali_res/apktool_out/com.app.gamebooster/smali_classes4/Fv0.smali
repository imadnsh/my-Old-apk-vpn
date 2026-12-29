.class public final LFv0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LIv0;


# direct methods
.method public constructor <init>(LIv0;LyF;)V
    .locals 0

    iput-object p1, p0, LFv0;->f:LIv0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LFv0;

    iget-object v0, p0, LFv0;->f:LIv0;

    invoke-direct {p1, v0, p2}, LFv0;-><init>(LIv0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFv0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFv0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFv0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LFv0;->f:LIv0;

    iget-object v0, p1, LIv0;->i:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p1, LIv0;->d:Ltv0;

    sget-object v1, Ltv0;->b:Ltv0;

    if-ne v0, v1, :cond_3

    iget-object v0, p1, LIv0;->e:LQ51;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v0, p1, LIv0;->g:Z

    if-eqz v0, :cond_1

    sget-object p1, Lxv0;->b:Lxv0;

    return-object p1

    :cond_1
    sget-object v0, Ltv0;->c:Ltv0;

    iput-object v0, p1, LIv0;->d:Ltv0;

    iget-object v0, p1, LIv0;->k:LzZ1;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {v0, v1}, LnB0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_2
    iget-object v0, p1, LIv0;->c:LuF;

    new-instance v2, LHv0;

    invoke-direct {v2, p1, v1}, LHv0;-><init>(LIv0;LyF;)V

    const/4 v3, 0x3

    invoke-static {v0, v1, v1, v2, v3}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object v0

    iput-object v0, p1, LIv0;->k:LzZ1;

    sget-object p1, Lxv0;->c:Lxv0;

    return-object p1

    :cond_3
    :goto_0
    sget-object p1, Lxv0;->a:Lxv0;

    return-object p1
.end method
