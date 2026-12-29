.class public final La0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LFr1;

.field public final synthetic h:Ls31;


# direct methods
.method public constructor <init>(LyF;Ls31;LFr1;)V
    .locals 0

    iput-object p3, p0, La0;->g:LFr1;

    iput-object p2, p0, La0;->h:Ls31;

    const/4 p2, 0x2

    invoke-direct {p0, p2, p1}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, La0;

    iget-object v0, p0, La0;->g:LFr1;

    iget-object v1, p0, La0;->h:Ls31;

    invoke-direct {p1, p2, v1, v0}, La0;-><init>(LyF;Ls31;LFr1;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, La0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, La0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, La0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, La0;->f:I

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

    new-instance p1, LGr1;

    iget-object v1, p0, La0;->g:LFr1;

    invoke-direct {p1, v1}, LGr1;-><init>(LFr1;)V

    iput v2, p0, La0;->f:I

    iget-object v1, p0, La0;->h:Ls31;

    check-cast v1, Lt31;

    invoke-virtual {v1, p1, p0}, Lt31;->a(LRx0;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
