.class public abstract LSa1;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public a()V
    .locals 2

    const-class v0, LQz0;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Notification is not supported"

    invoke-static {v0, v1}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public b(LHw0;Ljava/lang/Object;)V
    .locals 0

    const-string p2, "Request is not supported"

    invoke-virtual {p1, p2}, LHw0;->y(Ljava/lang/String;)V

    const-class p1, LQz0;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p2}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
