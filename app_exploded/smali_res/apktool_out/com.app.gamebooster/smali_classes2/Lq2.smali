.class public final LLq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic f:LNq2;


# direct methods
.method public constructor <init>(LNq2;LyF;)V
    .locals 0

    iput-object p1, p0, LLq2;->f:LNq2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LLq2;

    iget-object v0, p0, LLq2;->f:LNq2;

    invoke-direct {p1, v0, p2}, LLq2;-><init>(LNq2;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LLq2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LLq2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LLq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    sget-object v0, Lwq2;->a:Lwq2;

    const-string v1, "closeTunFd() error: "

    const-string v2, "Softrouter service"

    iget-object v3, p0, LLq2;->f:LNq2;

    iget-object v4, v3, LNq2;->i:Ljr;

    iget-object v5, v3, LNq2;->a:Lnq2;

    const-string v6, "Error stopping client: "

    sget-object v7, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    :try_start_0
    iget-object p1, v3, LNq2;->b:LP61;

    iget-object p1, p1, LP61;->a:Lo30;

    invoke-static {}, Lcom/app/gamebooster/SoftrouterService;->stopClient()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    check-cast v5, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v5}, Lcom/app/gamebooster/SoftrouterService;->a()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    invoke-interface {v4, v0}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    :catchall_1
    move-exception p1

    :try_start_2
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    :try_start_3
    check-cast v5, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v5}, Lcom/app/gamebooster/SoftrouterService;->a()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_1

    :catchall_2
    move-exception p1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_3
    move-exception p1

    :try_start_4
    check-cast v5, Lcom/app/gamebooster/SoftrouterService;

    invoke-virtual {v5}, Lcom/app/gamebooster/SoftrouterService;->a()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_4

    goto :goto_3

    :catchall_4
    move-exception v3

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_3
    invoke-interface {v4, v0}, LhQ1;->l(Ljava/lang/Object;)Ljava/lang/Object;

    throw p1
.end method
