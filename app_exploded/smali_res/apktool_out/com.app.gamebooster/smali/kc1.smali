.class public final Lkc1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lgc1;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(Lgc1;ILyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lgc1;",
            "I",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lkc1;->g:Lgc1;

    iput p2, p0, Lkc1;->h:I

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Lkc1;

    iget-object v1, p0, Lkc1;->g:Lgc1;

    iget v2, p0, Lkc1;->h:I

    invoke-direct {v0, v1, v2, p1}, Lkc1;-><init>(Lgc1;ILyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lkc1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lkc1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lkc1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lkc1;->f:I

    iget v2, p0, Lkc1;->h:I

    iget-object v3, p0, Lkc1;->g:Lgc1;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, v3, Lgc1;->e:LPn0;

    iput v5, p0, Lkc1;->f:I

    check-cast p1, Lrb1;

    invoke-virtual {p1, v2, v5, p0}, Lrb1;->h(IZLAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_1

    :cond_3
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_4

    iget-object p1, v3, Lgc1;->f:LSn0;

    iput v4, p0, Lkc1;->f:I

    check-cast p1, Ldc1;

    invoke-virtual {p1, v2, p0}, Ldc1;->d(ILAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
