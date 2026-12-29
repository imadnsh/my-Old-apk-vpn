.class public final LCq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/util/concurrent/atomic/AtomicReference;

.field public final synthetic h:LNq2;

.field public final synthetic i:Lmq2;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/atomic/AtomicReference;LNq2;Lmq2;LyF;)V
    .locals 0

    iput-object p1, p0, LCq2;->g:Ljava/util/concurrent/atomic/AtomicReference;

    iput-object p2, p0, LCq2;->h:LNq2;

    iput-object p3, p0, LCq2;->i:Lmq2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LCq2;

    iget-object v1, p0, LCq2;->h:LNq2;

    iget-object v2, p0, LCq2;->i:Lmq2;

    iget-object v3, p0, LCq2;->g:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {v0, v3, v1, v2, p2}, LCq2;-><init>(Ljava/util/concurrent/atomic/AtomicReference;LNq2;Lmq2;LyF;)V

    iput-object p1, v0, LCq2;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LCq2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LCq2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LCq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    iget-object v0, p0, LCq2;->f:Ljava/lang/Object;

    check-cast v0, LSG;

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    const-string p1, "Softrouter service"

    const-string v1, "app started"

    invoke-static {p1, v1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, LCq2;->h:LNq2;

    iget-object v1, p1, LNq2;->a:Lnq2;

    iget-object v2, p0, LCq2;->i:Lmq2;

    :try_start_0
    iget-object p1, p1, LNq2;->b:LP61;

    iget-boolean v3, v2, Lmq2;->k:Z

    iget-object p1, p1, LP61;->a:Lo30;

    invoke-static {v3}, Lcom/app/gamebooster/Utils;->setLauncherRulesEnabled(Z)V

    invoke-interface {v0}, LSG;->getCoroutineContext()LHG;

    move-result-object p1

    invoke-static {p1}, Luh0;->v(LHG;)V

    move-object p1, v1

    check-cast p1, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {p1, v2}, Lcom/app/gamebooster/SoftrouterService;->b(Lmq2;)I

    move-result p1

    invoke-interface {v0}, LSG;->getCoroutineContext()LHG;

    move-result-object v0

    invoke-static {v0}, Luh0;->v(LHG;)V

    move-object v0, v1

    check-cast v0, Lcom/app/gamebooster/SoftrouterService;

    iget-object v0, v0, Lcom/app/gamebooster/SoftrouterService;->g:Lfq2;

    iget-object v0, v0, Lfq2;->e:Ljr;

    sget-object v3, LWp2;->a:LWp2;

    invoke-interface {v0, v3}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v0, v1

    check-cast v0, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v0, p1, v2}, Lcom/app/gamebooster/SoftrouterService;->c(ILmq2;)I

    move-result p1

    new-instance v0, Ljava/lang/Integer;

    invoke-direct {v0, p1}, Ljava/lang/Integer;-><init>(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    new-instance p1, LjI1;

    invoke-direct {p1, v0}, LjI1;-><init>(Ljava/lang/Object;)V

    iget-object v0, p0, LCq2;->g:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    :try_start_1
    check-cast v1, Lcom/app/gamebooster/SoftrouterService;

    iget-object p1, v1, Lcom/app/gamebooster/SoftrouterService;->g:Lfq2;

    iget-object p1, p1, Lfq2;->e:Ljr;

    sget-object v0, LXp2;->a:LXp2;

    invoke-interface {p1, v0}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
