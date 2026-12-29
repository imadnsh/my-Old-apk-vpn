.class public final LFy1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LPy1;

.field public final synthetic h:I

.field public final synthetic i:I

.field public final synthetic j:Landroid/content/Intent;


# direct methods
.method public constructor <init>(LPy1;IILandroid/content/Intent;LyF;)V
    .locals 0

    iput-object p1, p0, LFy1;->g:LPy1;

    iput p2, p0, LFy1;->h:I

    iput p3, p0, LFy1;->i:I

    iput-object p4, p0, LFy1;->j:Landroid/content/Intent;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 6

    new-instance v0, LFy1;

    iget v3, p0, LFy1;->i:I

    iget-object v4, p0, LFy1;->j:Landroid/content/Intent;

    iget-object v1, p0, LFy1;->g:LPy1;

    iget v2, p0, LFy1;->h:I

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, LFy1;-><init>(LPy1;IILandroid/content/Intent;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LFy1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LFy1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LFy1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LFy1;->f:I

    const/4 v2, 0x1

    iget-object v3, p0, LFy1;->g:LPy1;

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v3, LPy1;->n:LQA;

    iput v2, p0, LFy1;->f:I

    invoke-virtual {p1, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-boolean p1, LHA1;->a:Z

    sget-object v0, LTi2;->a:LTi2;

    iget-object v1, p0, LFy1;->j:Landroid/content/Intent;

    iget v2, p0, LFy1;->i:I

    iget v4, p0, LFy1;->h:I

    if-nez p1, :cond_3

    iget-object p1, v3, LPy1;->g:Lzy1;

    invoke-virtual {p1}, Lzy1;->getReactInstanceManager()LnA1;

    move-result-object p1

    invoke-virtual {p1}, LnA1;->e()Lcom/facebook/react/bridge/ReactContext;

    move-result-object p1

    if-nez p1, :cond_3

    new-instance p1, LEy1;

    invoke-direct {p1, v3, v4, v2, v1}, LEy1;-><init>(LPy1;IILandroid/content/Intent;)V

    iget-object v1, v3, LPy1;->g:Lzy1;

    invoke-virtual {v1}, Lzy1;->getReactInstanceManager()LnA1;

    move-result-object v1

    iget-object v1, v1, LnA1;->r:Ljava/util/List;

    invoke-interface {v1, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-object v0

    :cond_3
    iget-object p1, v3, LPy1;->g:Lzy1;

    invoke-virtual {p1, v4, v2, v1}, Lzy1;->onActivityResult(IILandroid/content/Intent;)V

    return-object v0
.end method
