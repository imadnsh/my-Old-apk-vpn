.class public final LVR1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public synthetic f:Z


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 2

    new-instance v0, LVR1;

    const/4 v1, 0x2

    invoke-direct {v0, v1, p2}, LP32;-><init>(ILyF;)V

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v0, LVR1;->f:Z

    return-object v0
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, LVR1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, LVR1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, LVR1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    sget-object v0, LTG;->a:LTG;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-boolean p1, p0, LVR1;->f:Z

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method
