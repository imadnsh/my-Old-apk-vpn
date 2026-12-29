.class public final LyN1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1

    new-instance p1, LyN1;

    const/4 v0, 0x2

    invoke-direct {p1, v0, p2}, LP32;-><init>(ILyF;)V

    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, LFN1;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LyN1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LyN1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LyN1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    return-object p2
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
