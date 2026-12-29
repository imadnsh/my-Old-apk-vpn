.class public final LNn2;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Landroid/view/View;


# direct methods
.method public constructor <init>(Landroid/view/View;LyF;)V
    .locals 0

    iput-object p1, p0, LNn2;->h:Landroid/view/View;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LNn2;

    iget-object v1, p0, LNn2;->h:Landroid/view/View;

    invoke-direct {v0, v1, p2}, LNn2;-><init>(Landroid/view/View;LyF;)V

    iput-object p1, v0, LNn2;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LrQ1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LNn2;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LNn2;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LNn2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LNn2;->f:I

    iget-object v2, p0, LNn2;->h:Landroid/view/View;

    const/4 v3, 0x1

    if-eqz v1, :cond_5

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x2

    if-eq v1, v3, :cond_1

    if-ne v1, v5, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v4

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, LNn2;->g:Ljava/lang/Object;

    check-cast v1, LrQ1;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    instance-of p1, v2, Landroid/view/ViewGroup;

    if-eqz p1, :cond_4

    check-cast v2, Landroid/view/ViewGroup;

    const/4 p1, 0x0

    iput-object p1, p0, LNn2;->g:Ljava/lang/Object;

    iput v5, p0, LNn2;->f:I

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, LOd2;

    new-instance v3, Li1;

    const/16 v6, 0xa

    invoke-direct {v3, v2, v6}, Li1;-><init>(Ljava/lang/Object;I)V

    invoke-direct {p1, v3}, LOd2;-><init>(Li1;)V

    check-cast v1, LqQ1;

    iget-object v2, p1, LOd2;->b:Ljava/util/Iterator;

    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-nez v2, :cond_2

    move-object p1, v4

    goto :goto_0

    :cond_2
    iput-object p1, v1, LqQ1;->c:Ljava/util/Iterator;

    iput v5, v1, LqQ1;->a:I

    iput-object p0, v1, LqQ1;->d:LyF;

    move-object p1, v0

    :goto_0
    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object p1, v4

    :goto_1
    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    return-object v4

    :cond_5
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LNn2;->g:Ljava/lang/Object;

    check-cast p1, LrQ1;

    iput-object p1, p0, LNn2;->g:Ljava/lang/Object;

    iput v3, p0, LNn2;->f:I

    invoke-virtual {p1, p0, v2}, LrQ1;->b(LyF;Ljava/lang/Object;)V

    return-object v0
.end method
