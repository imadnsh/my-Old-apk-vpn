.class public final LMr;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LSx0;

.field public final synthetic h:LlX1;


# direct methods
.method public constructor <init>(LSx0;LlX1;LyF;)V
    .locals 0

    iput-object p1, p0, LMr;->g:LSx0;

    iput-object p2, p0, LMr;->h:LlX1;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, LMr;

    iget-object v0, p0, LMr;->g:LSx0;

    iget-object v1, p0, LMr;->h:LlX1;

    invoke-direct {p1, v0, v1, p2}, LMr;-><init>(LSx0;LlX1;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LMr;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LMr;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LMr;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LMr;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LMr;->g:LSx0;

    check-cast p1, Lt31;

    iget-object p1, p1, Lt31;->a:LpT1;

    new-instance v1, LL9;

    iget-object v3, p0, LMr;->h:LlX1;

    const/4 v4, 0x1

    invoke-direct {v1, v3, v4}, LL9;-><init>(Ljava/lang/Object;I)V

    iput v2, p0, LMr;->f:I

    invoke-virtual {p1, v1, p0}, LpT1;->collect(LA90;LyF;)Ljava/lang/Object;

    return-object v0
.end method
