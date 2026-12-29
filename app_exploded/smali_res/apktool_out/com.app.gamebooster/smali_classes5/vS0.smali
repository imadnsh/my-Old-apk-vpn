.class public final LvS0;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LoS0;


# direct methods
.method public constructor <init>(LoS0;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LoS0;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LvS0;->g:LoS0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LvS0;

    iget-object v0, p0, LvS0;->g:LoS0;

    invoke-direct {p1, v0, p2}, LvS0;-><init>(LoS0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LvS0;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LvS0;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LvS0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LvS0;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, LuS0;

    iget-object v1, p0, LvS0;->g:LoS0;

    const/4 v3, 0x0

    invoke-direct {p1, v1, v3}, LuS0;-><init>(LoS0;LyF;)V

    iput v2, p0, LvS0;->f:I

    const-wide/16 v1, 0x1388

    invoke-static {v1, v2, p1, p0}, LC90;->m0(JLkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
