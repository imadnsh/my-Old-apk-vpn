.class public final Lcs2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LVr2;

.field public final synthetic h:I


# direct methods
.method public constructor <init>(LVr2;ILyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LVr2;",
            "I",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcs2;->g:LVr2;

    iput p2, p0, Lcs2;->h:I

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Lcs2;

    iget-object v1, p0, Lcs2;->g:LVr2;

    iget v2, p0, Lcs2;->h:I

    invoke-direct {v0, v1, v2, p1}, Lcs2;-><init>(LVr2;ILyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lcs2;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcs2;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lcs2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcs2;->f:I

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

    new-instance p1, Ljava/lang/Integer;

    iget v1, p0, Lcs2;->h:I

    invoke-direct {p1, v1}, Ljava/lang/Integer;-><init>(I)V

    iput v2, p0, Lcs2;->f:I

    sget v1, LVr2;->r:I

    iget-object v1, p0, Lcs2;->g:LVr2;

    invoke-virtual {v1, p1, p0}, LVr2;->j(Ljava/lang/Integer;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
