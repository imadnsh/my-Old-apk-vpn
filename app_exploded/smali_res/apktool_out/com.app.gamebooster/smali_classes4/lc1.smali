.class public final Llc1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public final synthetic g:Lgc1;

.field public final synthetic h:Z


# direct methods
.method public constructor <init>(Lgc1;ZLyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lgc1;",
            "Z",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Llc1;->g:Lgc1;

    iput-boolean p2, p0, Llc1;->h:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance p1, Llc1;

    iget-object v0, p0, Llc1;->g:Lgc1;

    iget-boolean v1, p0, Llc1;->h:Z

    invoke-direct {p1, v0, v1, p2}, Llc1;-><init>(Lgc1;ZLyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Llc1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Llc1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Llc1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Llc1;->f:I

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

    iget-object p1, p0, Llc1;->g:Lgc1;

    iget-object p1, p1, Lgc1;->b:LLn0;

    iput v2, p0, Llc1;->f:I

    check-cast p1, Lcb1;

    iget-boolean v1, p0, Llc1;->h:Z

    invoke-virtual {p1, v1, p0}, Lcb1;->g(ZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    return-object p1
.end method
