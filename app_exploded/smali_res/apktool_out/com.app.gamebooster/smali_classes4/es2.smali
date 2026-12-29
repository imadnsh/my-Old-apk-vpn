.class public final Les2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Ljava/lang/String;

.field public final synthetic h:LVr2;


# direct methods
.method public constructor <init>(Ljava/lang/String;LVr2;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LVr2;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Les2;->g:Ljava/lang/String;

    iput-object p2, p0, Les2;->h:LVr2;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 3

    new-instance v0, Les2;

    iget-object v1, p0, Les2;->g:Ljava/lang/String;

    iget-object v2, p0, Les2;->h:LVr2;

    invoke-direct {v0, v1, v2, p1}, Les2;-><init>(Ljava/lang/String;LVr2;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Les2;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Les2;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Les2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Les2;->f:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Les2;->g:Ljava/lang/String;

    if-nez p1, :cond_3

    iget-object p1, p0, Les2;->h:LVr2;

    iput v4, p0, Les2;->f:I

    sget v1, LVr2;->r:I

    const/4 v1, 0x0

    invoke-virtual {p1, v1, p0}, LVr2;->j(Ljava/lang/Integer;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_1

    :cond_3
    iget-object v1, p0, Les2;->h:LVr2;

    iget-object v1, v1, LVr2;->j:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    iget-object p1, p0, Les2;->h:LVr2;

    iget-boolean p1, p1, LVr2;->p:Z

    if-nez p1, :cond_6

    iget-object p1, p0, Les2;->h:LVr2;

    iget-object p1, p1, LVr2;->i:Lst0;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Lst0;->h()V

    :cond_4
    iget-object p1, p0, Les2;->h:LVr2;

    iget-object v1, p1, LVr2;->k:Ljava/lang/Integer;

    iput v3, p0, Les2;->f:I

    invoke-virtual {p1, v1, p0}, LVr2;->j(Ljava/lang/Integer;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    goto :goto_1

    :cond_5
    iget-object p1, p0, Les2;->h:LVr2;

    iput v2, p0, Les2;->f:I

    invoke-static {p1, p0}, LVr2;->b(LVr2;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_6

    :goto_1
    return-object v0

    :cond_6
    :goto_2
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
