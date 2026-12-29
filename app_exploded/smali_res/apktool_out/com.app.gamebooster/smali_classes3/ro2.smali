.class public interface abstract Lro2;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public create(LXD0;LtH;)Lno2;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extras"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object p1

    invoke-interface {p0, p1, p2}, Lro2;->create(Ljava/lang/Class;LtH;)Lno2;

    move-result-object p1

    return-object p1
.end method

.method public create(Ljava/lang/Class;)Lno2;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    .line 2
    const-string v0, "`Factory.create(String, CreationExtras)` is not implemented. You may need to override the method and provide a custom implementation. Note that using `Factory.create(String)` is not supported and considered an error."

    .line 3
    invoke-direct {p1, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public create(Ljava/lang/Class;LtH;)Lno2;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "extras"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-interface {p0, p1}, Lro2;->create(Ljava/lang/Class;)Lno2;

    move-result-object p1

    return-object p1
.end method
