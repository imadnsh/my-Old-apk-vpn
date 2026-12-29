.class public final Ldq2;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Ljava/lang/Object;


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, Ldq2;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p2}, LP32;-><init>(ILyF;)V

    check-cast p1, LNv;

    iget-object p1, p1, LNv;->a:Ljava/lang/Object;

    iput-object p1, v0, Ldq2;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, LNv;

    iget-object p1, p1, LNv;->a:Ljava/lang/Object;

    check-cast p2, LyF;

    new-instance v0, Ldq2;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p2}, LP32;-><init>(ILyF;)V

    iput-object p1, v0, Ldq2;->f:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Ldq2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Ldq2;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    invoke-static {v0}, LNv;->b(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LYp2;

    if-eqz p1, :cond_0

    new-instance v0, LZp2;

    invoke-direct {v0, p1}, LZp2;-><init>(LYp2;)V

    return-object v0

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
