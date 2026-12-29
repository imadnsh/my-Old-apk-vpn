.class public final Lhu0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LPt0;

.field public final synthetic h:LYs0;

.field public final synthetic i:Ljava/util/List;


# direct methods
.method public constructor <init>(LPt0;LYs0;Ljava/util/List;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LPt0;",
            "LYs0;",
            "Ljava/util/List<",
            "+",
            "Llt0;",
            ">;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lhu0;->g:LPt0;

    iput-object p2, p0, Lhu0;->h:LYs0;

    iput-object p3, p0, Lhu0;->i:Ljava/util/List;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, Lhu0;

    iget-object v1, p0, Lhu0;->h:LYs0;

    iget-object v2, p0, Lhu0;->i:Ljava/util/List;

    iget-object v3, p0, Lhu0;->g:LPt0;

    invoke-direct {v0, v3, v1, v2, p1}, Lhu0;-><init>(LPt0;LYs0;Ljava/util/List;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lhu0;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lhu0;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lhu0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lhu0;->f:I

    const/4 v2, 0x1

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

    iput v2, p0, Lhu0;->f:I

    iget-object p1, p0, Lhu0;->g:LPt0;

    iget-object v1, p0, Lhu0;->h:LYs0;

    iget-object v2, p0, Lhu0;->i:Ljava/util/List;

    invoke-virtual {p1, v1, v2, p0}, LPt0;->L(LYs0;Ljava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
