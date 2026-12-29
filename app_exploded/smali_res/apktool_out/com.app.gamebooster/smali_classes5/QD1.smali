.class public final LQD1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LQD1;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p2}, LP32;-><init>(ILyF;)V

    iput-object p1, v0, LQD1;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LPD1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LQD1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LQD1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LQD1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, LQD1;->f:Ljava/lang/Object;

    check-cast p1, LPD1;

    sget-object v0, LPD1;->a:LPD1;

    if-ne p1, v0, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
