.class public final LyQ1;
.super LhI1;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:Ljava/lang/Object;

.field public g:Ljava/util/Iterator;

.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lkotlin/Pair;

.field public final synthetic k:LB70;

.field public final synthetic l:LEg;


# direct methods
.method public constructor <init>(Lkotlin/Pair;LB70;LEg;LyF;)V
    .locals 0

    iput-object p1, p0, LyQ1;->j:Lkotlin/Pair;

    iput-object p2, p0, LyQ1;->k:LB70;

    iput-object p3, p0, LyQ1;->l:LEg;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, LhI1;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 4

    new-instance v0, LyQ1;

    iget-object v1, p0, LyQ1;->k:LB70;

    iget-object v2, p0, LyQ1;->l:LEg;

    iget-object v3, p0, LyQ1;->j:Lkotlin/Pair;

    invoke-direct {v0, v3, v1, v2, p2}, LyQ1;-><init>(Lkotlin/Pair;LB70;LEg;LyF;)V

    iput-object p1, v0, LyQ1;->i:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LrQ1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LyQ1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LyQ1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LyQ1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    iget-object v0, p0, LyQ1;->i:Ljava/lang/Object;

    check-cast v0, LrQ1;

    sget-object v1, LTG;->a:LTG;

    iget v2, p0, LyQ1;->h:I

    iget-object v3, p0, LyQ1;->j:Lkotlin/Pair;

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    const/4 v5, 0x2

    if-eq v2, v4, :cond_1

    if-ne v2, v5, :cond_0

    iget-object v2, p0, LyQ1;->g:Ljava/util/Iterator;

    iget-object v3, p0, LyQ1;->f:Ljava/lang/Object;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LyQ1;->k:LB70;

    invoke-virtual {p1}, LB70;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    iget-object v4, p0, LyQ1;->l:LEg;

    invoke-virtual {v4, v3, p1}, LEg;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    iput-object v0, p0, LyQ1;->i:Ljava/lang/Object;

    iput-object p1, p0, LyQ1;->f:Ljava/lang/Object;

    iput-object v2, p0, LyQ1;->g:Ljava/util/Iterator;

    iput v5, p0, LyQ1;->h:I

    invoke-virtual {v0, p0, p1}, LrQ1;->b(LyF;Ljava/lang/Object;)V

    return-object v1

    :cond_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_3
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput-object v0, p0, LyQ1;->i:Ljava/lang/Object;

    iput v4, p0, LyQ1;->h:I

    invoke-virtual {v0, p0, v3}, LrQ1;->b(LyF;Ljava/lang/Object;)V

    return-object v1
.end method
