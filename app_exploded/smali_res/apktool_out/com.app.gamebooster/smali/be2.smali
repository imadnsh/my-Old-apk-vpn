.class public final Lbe2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:F

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:Lde2;


# direct methods
.method public constructor <init>(Lde2;LyF;)V
    .locals 0

    iput-object p1, p0, Lbe2;->i:Lde2;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lbe2;

    iget-object v1, p0, Lbe2;->i:Lde2;

    invoke-direct {v0, v1, p2}, Lbe2;-><init>(Lde2;LyF;)V

    iput-object p1, v0, Lbe2;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lbe2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lbe2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lbe2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lbe2;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget v1, p0, Lbe2;->f:F

    iget-object v3, p0, Lbe2;->h:Ljava/lang/Object;

    check-cast v3, LSG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lbe2;->h:Ljava/lang/Object;

    check-cast p1, LSG;

    invoke-interface {p1}, LSG;->getCoroutineContext()LHG;

    move-result-object v1

    invoke-static {v1}, LeM;->L(LHG;)F

    move-result v1

    move-object v3, p1

    :cond_2
    :goto_0
    invoke-static {v3}, LZI;->F(LSG;)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, LUi1;

    const/4 v4, 0x2

    iget-object v5, p0, Lbe2;->i:Lde2;

    invoke-direct {p1, v1, v4, v5}, LUi1;-><init>(FILjava/lang/Object;)V

    iput-object v3, p0, Lbe2;->h:Ljava/lang/Object;

    iput v1, p0, Lbe2;->f:F

    iput v2, p0, Lbe2;->g:I

    invoke-interface {p0}, LyF;->getContext()LHG;

    move-result-object v4

    invoke-static {v4}, LIK1;->e0(LHG;)LN11;

    move-result-object v4

    invoke-interface {v4, p1, p0}, LN11;->i(Lkotlin/jvm/functions/Function1;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_3
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
