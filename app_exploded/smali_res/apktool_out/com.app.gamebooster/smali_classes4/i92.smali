.class public final Li92;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:LNO0;


# direct methods
.method public constructor <init>(LNO0;LyF;)V
    .locals 0

    iput-object p1, p0, Li92;->g:LNO0;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, Li92;

    iget-object v0, p0, Li92;->g:LNO0;

    invoke-direct {p1, v0, p2}, Li92;-><init>(LNO0;LyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Li92;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Li92;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Li92;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Li92;->f:I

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

    iput v2, p0, Li92;->f:I

    iget-object p1, p0, Li92;->g:LNO0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, LE31;

    invoke-direct {v1}, LE31;-><init>()V

    iget-object v2, p1, LNO0;->a:LSx0;

    check-cast v2, Lt31;

    iget-object v2, v2, Lt31;->a:LpT1;

    new-instance v3, LQ90;

    const/4 v4, 0x6

    invoke-direct {v3, v4, v1, p1}, LQ90;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v2, v3, p0}, LpT1;->collect(LA90;LyF;)Ljava/lang/Object;

    return-object v0
.end method
