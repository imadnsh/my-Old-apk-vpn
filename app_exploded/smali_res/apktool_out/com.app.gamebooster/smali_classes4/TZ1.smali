.class public final LTZ1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lp22;


# direct methods
.method public constructor <init>(Lp22;LyF;)V
    .locals 0

    iput-object p1, p0, LTZ1;->h:Lp22;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LTZ1;

    iget-object v1, p0, LTZ1;->h:Lp22;

    invoke-direct {v0, v1, p2}, LTZ1;-><init>(Lp22;LyF;)V

    iput-object p1, v0, LTZ1;->g:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LTZ1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LTZ1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LTZ1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, LTG;->a:LTG;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LTZ1;->f:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-eq v1, v2, :cond_0

    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    new-instance p1, Lkotlin/KotlinNothingValueException;

    invoke-direct {p1}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LTZ1;->g:Ljava/lang/Object;

    check-cast p1, LA90;

    new-instance v1, LTE1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v3, LQ90;

    const/16 v4, 0xa

    invoke-direct {v3, v4, v1, p1}, LQ90;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput v2, p0, LTZ1;->f:I

    iget-object p1, p0, LTZ1;->h:Lp22;

    invoke-virtual {p1, v3, p0}, LpT1;->collect(LA90;LyF;)Ljava/lang/Object;

    return-object v0
.end method
