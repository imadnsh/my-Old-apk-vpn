.class public final Lq21;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:I

.field public synthetic h:Ljava/lang/Object;

.field public final synthetic i:LfG;


# direct methods
.method public constructor <init>(LfG;LyF;)V
    .locals 0

    iput-object p1, p0, Lq21;->i:LfG;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Lq21;

    iget-object v1, p0, Lq21;->i:LfG;

    invoke-direct {v0, v1, p2}, Lq21;-><init>(LfG;LyF;)V

    iput-object p1, v0, Lq21;->h:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LrQ1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lq21;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lq21;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lq21;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lq21;->g:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v1, p0, Lq21;->f:Ljava/lang/Object;

    iget-object v3, p0, Lq21;->h:Ljava/lang/Object;

    check-cast v3, LrQ1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lq21;->h:Ljava/lang/Object;

    check-cast p1, LrQ1;

    move-object v3, p1

    :cond_2
    iget-object p1, p0, Lq21;->i:LfG;

    invoke-virtual {p1}, LfG;->invoke()Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_3

    iput-object v3, p0, Lq21;->h:Ljava/lang/Object;

    iput-object p1, p0, Lq21;->f:Ljava/lang/Object;

    iput v2, p0, Lq21;->g:I

    invoke-virtual {v3, p0, p1}, LrQ1;->b(LyF;Ljava/lang/Object;)V

    sget-object p1, LTG;->a:LTG;

    return-object v0

    :cond_3
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_2

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
