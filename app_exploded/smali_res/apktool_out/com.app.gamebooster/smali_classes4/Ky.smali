.class public final LKy;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LF7;


# direct methods
.method public constructor <init>(LF7;LyF;)V
    .locals 0

    iput-object p1, p0, LKy;->g:LF7;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LKy;

    iget-object v0, p0, LKy;->g:LF7;

    invoke-direct {p1, v0, p2}, LKy;-><init>(LF7;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LKy;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LKy;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LKy;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LKy;->f:I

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

    iput v3, p0, LKy;->f:I

    iget-object p1, p0, LKy;->g:LF7;

    iget-object v1, p1, LF7;->a:Lxb2;

    invoke-interface {v1}, Lxb2;->c()I

    move-result v4

    if-nez v4, :cond_2

    iget-object v4, p1, LF7;->d:LMb;

    iget-object v4, v4, LMb;->e:LOl1;

    invoke-virtual {v4}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-static {v4}, LF7;->k(F)F

    move-result v4

    iget v5, p1, LF7;->b:F

    invoke-static {v5}, LF7;->k(F)F

    move-result v5

    cmpg-float v4, v4, v5

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    invoke-interface {v1}, Lxb2;->c()I

    move-result v4

    if-ne v4, v3, :cond_4

    iget-object v3, p1, LF7;->d:LMb;

    iget-object v3, v3, LMb;->e:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    move-result v3

    invoke-static {v3}, LF7;->k(F)F

    move-result v3

    iget v4, p1, LF7;->c:F

    invoke-static {v4}, LF7;->k(F)F

    move-result v4

    cmpg-float v3, v3, v4

    if-nez v3, :cond_4

    :cond_3
    :goto_0
    move-object p1, v2

    goto :goto_2

    :cond_4
    invoke-interface {v1}, Lxb2;->c()I

    move-result v1

    if-nez v1, :cond_5

    iget v1, p1, LF7;->b:F

    invoke-virtual {p1, v1}, LF7;->j(F)F

    move-result v1

    goto :goto_1

    :cond_5
    iget v1, p1, LF7;->c:F

    invoke-virtual {p1, v1}, LF7;->j(F)F

    move-result v1

    :goto_1
    iget-object v3, p1, LF7;->e:Lg41;

    sget-object v4, LZ31;->c:LZ31;

    new-instance v5, LC7;

    const/4 v6, 0x0

    invoke-direct {v5, p1, v1, v6}, LC7;-><init>(LF7;FLyF;)V

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ld41;

    invoke-direct {p1, v4, v3, v5, v6}, Ld41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {p1, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    :goto_2
    if-ne p1, v0, :cond_6

    return-object v0

    :cond_6
    return-object v2
.end method
