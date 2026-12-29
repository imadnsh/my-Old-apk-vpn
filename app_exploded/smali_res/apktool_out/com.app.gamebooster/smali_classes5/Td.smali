.class public final LTd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LUd;


# virtual methods
.method public final M(LRc0;)Z
    .locals 0

    invoke-static {p0, p1}, LeM;->T(LUd;LRc0;)Z

    move-result p1

    return p1
.end method

.method public final Q(LRc0;)LId;
    .locals 1

    const-string v0, "fqName"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final isEmpty()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    sget-object v0, Lq00;->a:Lq00;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "EMPTY"

    return-object v0
.end method
