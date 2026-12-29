.class public final LNy1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LPy1;

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(LPy1;ZLyF;)V
    .locals 0

    iput-object p1, p0, LNy1;->g:LPy1;

    iput-boolean p2, p0, LNy1;->h:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LNy1;

    iget-object v0, p0, LNy1;->g:LPy1;

    iget-boolean v1, p0, LNy1;->h:Z

    invoke-direct {p1, v0, v1, p2}, LNy1;-><init>(LPy1;ZLyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LNy1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LNy1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LNy1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LNy1;->f:I

    iget-object v2, p0, LNy1;->g:LPy1;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v2, LPy1;->n:LQA;

    iput v3, p0, LNy1;->f:I

    invoke-virtual {p1, p0}, LnB0;->s(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    iget-object p1, v2, LPy1;->g:Lzy1;

    iget-boolean v0, p0, LNy1;->h:Z

    invoke-virtual {p1, v0}, Lzy1;->onWindowFocusChanged(Z)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
