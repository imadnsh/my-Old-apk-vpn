.class public final LPe1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LJe1;

.field public final synthetic h:LeT0$a;


# direct methods
.method public constructor <init>(LJe1;LeT0$a;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LJe1;",
            "LeT0$a;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LPe1;->g:LJe1;

    iput-object p2, p0, LPe1;->h:LeT0$a;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, LPe1;

    iget-object v1, p0, LPe1;->g:LJe1;

    iget-object v2, p0, LPe1;->h:LeT0$a;

    invoke-direct {v0, v1, v2, p1}, LPe1;-><init>(LJe1;LeT0$a;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LPe1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LPe1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LPe1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LPe1;->f:I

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

    iget-object p1, p0, LPe1;->g:LJe1;

    iget-object p1, p1, LJe1;->w:Lv42;

    invoke-virtual {p1}, Lv42;->getValue()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LeT0;

    iput v2, p0, LPe1;->f:I

    iget-object v1, p0, LPe1;->h:LeT0$a;

    invoke-virtual {p1, v1, p0}, LeT0;->a(LeT0$a;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
