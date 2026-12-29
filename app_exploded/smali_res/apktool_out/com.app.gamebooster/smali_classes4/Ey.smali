.class public final LEy;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LLy;


# direct methods
.method public constructor <init>(LLy;LyF;)V
    .locals 0

    iput-object p1, p0, LEy;->g:LLy;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LEy;

    iget-object v0, p0, LEy;->g:LLy;

    invoke-direct {p1, v0, p2}, LEy;-><init>(LLy;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LEy;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LEy;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LEy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LEy;->f:I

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

    iget-object p1, p0, LEy;->g:LLy;

    iget-boolean v1, p1, LLy;->d:Z

    if-eqz v1, :cond_2

    iget-object v1, p1, LLy;->c:LF7;

    invoke-virtual {v1, v3}, LF7;->b(I)V

    :cond_2
    iget-object p1, p1, LLy;->c:LF7;

    iput v3, p0, LEy;->f:I

    iget-object v1, p1, LF7;->a:Lxb2;

    invoke-interface {v1}, Lxb2;->c()I

    move-result v1

    if-nez v1, :cond_3

    iget v1, p1, LF7;->b:F

    goto :goto_0

    :cond_3
    iget v1, p1, LF7;->c:F

    :goto_0
    invoke-virtual {p1, v1}, LF7;->j(F)F

    move-result v1

    iget-object v3, p1, LF7;->e:Lg41;

    sget-object v4, LZ31;->c:LZ31;

    new-instance v5, LD7;

    const/4 v6, 0x0

    invoke-direct {v5, p1, v1, v6}, LD7;-><init>(LF7;FLyF;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ld41;

    invoke-direct {p1, v4, v3, v5, v6}, Ld41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {p1, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_1

    :cond_4
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    return-object v2
.end method
