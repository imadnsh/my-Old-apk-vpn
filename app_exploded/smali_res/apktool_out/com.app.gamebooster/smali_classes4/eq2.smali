.class public final Leq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# virtual methods
.method public final create(LyF;)LyF;
    .locals 2

    new-instance v0, Leq2;

    const/4 v1, 0x1

    invoke-direct {v0, v1, p1}, LP32;-><init>(ILyF;)V

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    check-cast p1, LyF;

    invoke-virtual {p0, p1}, Leq2;->create(LyF;)LyF;

    move-result-object p1

    check-cast p1, Leq2;

    sget-object v0, LTi2;->a:LTi2;

    invoke-virtual {p1, v0}, Leq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object p1, Laq2;->a:Laq2;

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, Laq2;->a:Laq2;

    return-object p1
.end method
