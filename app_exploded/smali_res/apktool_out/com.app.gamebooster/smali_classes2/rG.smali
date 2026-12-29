.class public final LrG;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LYp1;

.field public final synthetic h:LB72;


# direct methods
.method public constructor <init>(LYp1;LB72;LyF;)V
    .locals 0

    iput-object p1, p0, LrG;->g:LYp1;

    iput-object p2, p0, LrG;->h:LB72;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LrG;

    iget-object v0, p0, LrG;->g:LYp1;

    iget-object v1, p0, LrG;->h:LB72;

    invoke-direct {p1, v0, v1, p2}, LrG;-><init>(LYp1;LB72;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LrG;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LrG;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LrG;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LrG;->f:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iput v3, p0, LrG;->f:I

    new-instance p1, LLT0;

    const/4 v1, 0x0

    iget-object v3, p0, LrG;->g:LYp1;

    iget-object v4, p0, LrG;->h:LB72;

    invoke-direct {p1, v3, v4, v1}, LLT0;-><init>(LYp1;LB72;LyF;)V

    invoke-static {p1, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    goto :goto_0

    :cond_2
    move-object p1, v2

    :goto_0
    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    return-object v2
.end method
