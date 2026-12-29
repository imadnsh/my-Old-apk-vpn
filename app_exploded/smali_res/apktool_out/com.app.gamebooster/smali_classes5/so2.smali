.class public Lso2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lro2;


# static fields
.field public static a:Lso2;


# virtual methods
.method public final create(LXD0;LtH;)Lno2;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    invoke-static {p1}, Ls81;->H(LXD0;)Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lso2;->create(Ljava/lang/Class;LtH;)Lno2;

    move-result-object p1

    return-object p1
.end method

.method public create(Ljava/lang/Class;)Lno2;
    .locals 1

    const-string v0, "modelClass"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, LH02;->s(Ljava/lang/Class;)Lno2;

    move-result-object p1

    return-object p1
.end method

.method public create(Ljava/lang/Class;LtH;)Lno2;
    .locals 1

    const-string v0, "extras"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0, p1}, Lso2;->create(Ljava/lang/Class;)Lno2;

    move-result-object p1

    return-object p1
.end method
