.class public final Lvq;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lwq;

.field public final synthetic h:LiE1;


# direct methods
.method public constructor <init>(Lwq;LiE1;LyF;)V
    .locals 0

    iput-object p1, p0, Lvq;->g:Lwq;

    iput-object p2, p0, Lvq;->h:LiE1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Lvq;

    iget-object v0, p0, Lvq;->g:Lwq;

    iget-object v1, p0, Lvq;->h:LiE1;

    invoke-direct {p1, v0, v1, p2}, Lvq;-><init>(Lwq;LiE1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lvq;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lvq;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lvq;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lvq;->f:I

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

    new-instance p1, Lma;

    iget-object v1, p0, Lvq;->h:LiE1;

    const/4 v3, 0x4

    invoke-direct {p1, v1, v3}, Lma;-><init>(Ljava/lang/Object;I)V

    iput v2, p0, Lvq;->f:I

    iget-object v1, p0, Lvq;->g:Lwq;

    invoke-static {v1, p1, p0}, Lsh0;->p(LJQ;Lte0;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
