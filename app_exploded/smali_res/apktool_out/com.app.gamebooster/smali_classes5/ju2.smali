.class public final Lju2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LYE1;

.field public final synthetic i:LVD1;

.field public final synthetic j:LXN0;

.field public final synthetic k:Lku2;

.field public final synthetic l:Landroid/view/View;


# direct methods
.method public constructor <init>(LYE1;LVD1;LXN0;Lku2;Landroid/view/View;LyF;)V
    .locals 0

    iput-object p1, p0, Lju2;->h:LYE1;

    iput-object p2, p0, Lju2;->i:LVD1;

    iput-object p3, p0, Lju2;->j:LXN0;

    iput-object p4, p0, Lju2;->k:Lku2;

    iput-object p5, p0, Lju2;->l:Landroid/view/View;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p6}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 7

    new-instance v0, Lju2;

    iget-object v4, p0, Lju2;->k:Lku2;

    iget-object v5, p0, Lju2;->l:Landroid/view/View;

    iget-object v1, p0, Lju2;->h:LYE1;

    iget-object v2, p0, Lju2;->i:LVD1;

    iget-object v3, p0, Lju2;->j:LXN0;

    move-object v6, p2

    invoke-direct/range {v0 .. v6}, Lju2;-><init>(LYE1;LVD1;LXN0;Lku2;Landroid/view/View;LyF;)V

    iput-object p1, v0, Lju2;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lju2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lju2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lju2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lju2;->f:I

    iget-object v2, p0, Lju2;->k:Lku2;

    iget-object v3, p0, Lju2;->j:LXN0;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    iget-object v0, p0, Lju2;->g:Ljava/lang/Object;

    check-cast v0, LZA0;

    :try_start_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lju2;->g:Ljava/lang/Object;

    check-cast p1, LSG;

    :try_start_1
    iget-object v1, p0, Lju2;->h:LYE1;

    iget-object v1, v1, LYE1;->a:Ljava/lang/Object;

    check-cast v1, LX11;

    if-eqz v1, :cond_2

    iget-object v6, p0, Lju2;->l:Landroid/view/View;

    invoke-virtual {v6}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-virtual {v6}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, Lmu2;->a(Landroid/content/Context;)Le02;

    move-result-object v6

    invoke-interface {v6}, Le02;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Number;

    invoke-virtual {v7}, Ljava/lang/Number;->floatValue()F

    move-result v7

    iget-object v8, v1, LX11;->a:LKl1;

    invoke-virtual {v8, v7}, LKl1;->i(F)V

    new-instance v7, Liu2;

    invoke-direct {v7, v6, v1, v5}, Liu2;-><init>(Le02;LX11;LyF;)V

    const/4 v1, 0x3

    invoke-static {p1, v5, v5, v7, v1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    :catchall_1
    move-exception p1

    move-object v0, v5

    goto :goto_2

    :cond_2
    move-object p1, v5

    :goto_0
    :try_start_2
    iget-object v1, p0, Lju2;->i:LVD1;

    iput-object p1, p0, Lju2;->g:Ljava/lang/Object;

    iput v4, p0, Lju2;->f:I

    invoke-virtual {v1, p0}, LVD1;->M(LP32;)Ljava/lang/Object;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    if-ne v1, v0, :cond_3

    return-object v0

    :cond_3
    move-object v0, p1

    :goto_1
    if-eqz v0, :cond_4

    invoke-interface {v0, v5}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_4
    invoke-interface {v3}, LXN0;->getLifecycle()LHN0;

    move-result-object p1

    invoke-virtual {p1, v2}, LHN0;->b(LWN0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :catchall_2
    move-exception v0

    move-object v9, v0

    move-object v0, p1

    move-object p1, v9

    :goto_2
    if-eqz v0, :cond_5

    invoke-interface {v0, v5}, LZA0;->c(Ljava/util/concurrent/CancellationException;)V

    :cond_5
    invoke-interface {v3}, LXN0;->getLifecycle()LHN0;

    move-result-object v0

    invoke-virtual {v0, v2}, LHN0;->b(LWN0;)V

    throw p1
.end method
