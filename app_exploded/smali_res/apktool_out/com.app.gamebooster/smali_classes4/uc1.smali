.class public final Luc1;
.super LKD;
.source "SourceFile"


# virtual methods
.method public final a(Ls11;)LtI0;
    .locals 1

    const-string v0, "module"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ls11;->e()LhI0;

    move-result-object p1

    invoke-virtual {p1}, LhI0;->o()LKU1;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LKU1;->z0(Z)LKU1;

    move-result-object p1

    if-eqz p1, :cond_0

    return-object p1

    :cond_0
    const/16 p1, 0x32

    invoke-static {p1}, LhI0;->a(I)V

    const/4 p1, 0x0

    throw p1
.end method
