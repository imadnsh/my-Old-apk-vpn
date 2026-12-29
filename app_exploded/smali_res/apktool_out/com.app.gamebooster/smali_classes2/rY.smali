.class public abstract LrY;
.super Lu91;
.source "SourceFile"


# virtual methods
.method public final d(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
    .locals 1

    instance-of v0, p1, Lcom/facebook/react/bridge/Dynamic;

    if-eqz v0, :cond_0

    check-cast p1, Lcom/facebook/react/bridge/Dynamic;

    invoke-virtual {p0, p1, p2, p3}, LrY;->f(Lcom/facebook/react/bridge/Dynamic;Lhg;Z)Ljava/lang/Object;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p0, p1, p2, p3}, LrY;->e(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public abstract e(Ljava/lang/Object;Lhg;Z)Ljava/lang/Object;
.end method

.method public abstract f(Lcom/facebook/react/bridge/Dynamic;Lhg;Z)Ljava/lang/Object;
.end method
