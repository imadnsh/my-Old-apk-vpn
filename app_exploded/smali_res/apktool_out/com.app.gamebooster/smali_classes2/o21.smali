.class public final Lo21;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LcT;


# direct methods
.method public constructor <init>(LcT;LyF;)V
    .locals 0

    iput-object p1, p0, Lo21;->g:LcT;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Lo21;

    iget-object v0, p0, Lo21;->g:LcT;

    invoke-direct {p1, v0, p2}, Lo21;-><init>(LcT;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lo21;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lo21;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lo21;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lo21;->f:I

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

    iget-object p1, p0, Lo21;->g:LcT;

    iget-object p1, p1, LcT;->f:Ljava/lang/Object;

    check-cast p1, Ljr;

    iput v2, p0, Lo21;->f:I

    new-instance v1, Lk21;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Lk21;-><init>(Ltv;LyF;)V

    invoke-static {v1, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
