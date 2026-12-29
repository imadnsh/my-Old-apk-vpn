.class public final LoR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:LqR1;

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:F


# direct methods
.method public constructor <init>(LqR1;Ljava/lang/String;FLyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LqR1;",
            "Ljava/lang/String;",
            "F",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, LoR1;->g:LqR1;

    iput-object p2, p0, LoR1;->h:Ljava/lang/String;

    iput p3, p0, LoR1;->i:F

    const/4 p1, 0x1

    invoke-direct {p0, p1, p4}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 4

    new-instance v0, LoR1;

    iget-object v1, p0, LoR1;->h:Ljava/lang/String;

    iget v2, p0, LoR1;->i:F

    iget-object v3, p0, LoR1;->g:LqR1;

    invoke-direct {v0, v3, v1, v2, p1}, LoR1;-><init>(LqR1;Ljava/lang/String;FLyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, LoR1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, LoR1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, LoR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, LoR1;->f:I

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

    iget-object p1, p0, LoR1;->g:LqR1;

    iget-object p1, p1, LqR1;->a:Lao0;

    iput v2, p0, LoR1;->f:I

    move-object v3, p1

    check-cast v3, Lbh1;

    iget-object p1, v3, Lbh1;->a:LMm0;

    check-cast p1, Lnv0;

    invoke-virtual {p1}, Lnv0;->d()Ljava/util/ArrayList;

    move-result-object v8

    const-wide/16 v6, 0x0

    iget-object v4, p0, LoR1;->h:Ljava/lang/String;

    iget v5, p0, LoR1;->i:F

    move-object v9, p0

    invoke-virtual/range {v3 .. v9}, Lbh1;->d(Ljava/lang/String;FJLjava/util/List;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
