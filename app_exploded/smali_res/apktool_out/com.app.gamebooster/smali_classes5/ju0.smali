.class public final Lju0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:Ljava/util/ArrayList;

.field public g:I

.field public final synthetic h:LPt0;


# direct methods
.method public constructor <init>(LPt0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPt0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lju0;->h:LPt0;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lju0;

    iget-object v1, p0, Lju0;->h:LPt0;

    invoke-direct {v0, v1, p1}, Lju0;-><init>(LPt0;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lju0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lju0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lju0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lju0;->g:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x2

    const/4 v4, 0x1

    iget-object v5, p0, Lju0;->h:LPt0;

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, Lju0;->f:Ljava/util/ArrayList;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v5, LPt0;->k:LLm0;

    iput v4, p0, Lju0;->g:I

    check-cast p1, Llu0;

    sget-object v1, LJU;->a:LAP;

    sget-object v1, LIO;->b:LIO;

    new-instance v4, Lnu0;

    const/4 v6, 0x0

    invoke-direct {v4, p1, v6}, Lnu0;-><init>(Llu0;LyF;)V

    invoke-static {v1, v4, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_0

    :cond_3
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    iget-object p1, v5, LPt0;->E:Ljava/util/ArrayList;

    iget-object v1, v5, LPt0;->k:LLm0;

    iput-object p1, p0, Lju0;->f:Ljava/util/ArrayList;

    iput v3, p0, Lju0;->g:I

    check-cast v1, Llu0;

    invoke-virtual {v1, p0}, Llu0;->a(LAF;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_5

    :goto_2
    return-object v0

    :cond_5
    move-object v0, p1

    move-object p1, v1

    :goto_3
    check-cast p1, Ljava/util/Collection;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p1, v5, LPt0;->E:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_4
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYs0;

    const/4 v1, 0x0

    iput-boolean v1, v0, LYs0;->g:Z

    goto :goto_4

    :cond_6
    return-object v2
.end method
