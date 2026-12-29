.class public final Lah1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public f:I

.field public final synthetic g:Lbh1;


# direct methods
.method public constructor <init>(Lbh1;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lbh1;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lah1;->g:Lbh1;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Lah1;

    iget-object v1, p0, Lah1;->g:Lbh1;

    invoke-direct {v0, v1, p1}, Lah1;-><init>(Lbh1;LyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Lah1;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Lah1;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Lah1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lah1;->f:I

    sget-object v2, LTi2;->a:LTi2;

    iget-object v3, p0, Lah1;->g:Lbh1;

    const/4 v4, 0x2

    const/4 v5, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v5, :cond_1

    if-ne v1, v4, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    return-object v2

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

    iput v5, p0, Lah1;->f:I

    invoke-static {v3, p0}, Lbh1;->a(Lbh1;LAF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    goto :goto_2

    :cond_3
    :goto_0
    iget-object p1, v3, Lbh1;->b:Lco0;

    iput v4, p0, Lah1;->f:I

    check-cast p1, Loh1;

    sget-object v1, LJU;->a:LAP;

    sget-object v1, LIO;->b:LIO;

    new-instance v3, Leh1;

    const/4 v4, 0x0

    const-string v5, "notification"

    const-string v6, "notification_id"

    invoke-direct {v3, v5, v6, p1, v4}, Leh1;-><init>(Ljava/lang/String;Ljava/lang/String;Loh1;LyF;)V

    invoke-static {v1, v3, p0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    goto :goto_1

    :cond_4
    move-object p1, v2

    :goto_1
    if-ne p1, v0, :cond_5

    :goto_2
    return-object v0

    :cond_5
    return-object v2
.end method
