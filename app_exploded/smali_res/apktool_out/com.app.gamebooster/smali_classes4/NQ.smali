.class public abstract LNQ;
.super LKU1;
.source "SourceFile"


# virtual methods
.method public abstract B0()LKU1;
.end method

.method public C0(LzI0;)LKU1;
    .locals 1

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LNQ;->B0()LKU1;

    move-result-object p1

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LNQ;->D0(LKU1;)LNQ;

    move-result-object p1

    return-object p1
.end method

.method public abstract D0(LKU1;)LNQ;
.end method

.method public final l0()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, LNQ;->B0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public o0()Ldg2;
    .locals 1

    invoke-virtual {p0}, LNQ;->B0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->o0()Ldg2;

    move-result-object v0

    return-object v0
.end method

.method public final r0()Lig2;
    .locals 1

    invoke-virtual {p0}, LNQ;->B0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    return-object v0
.end method

.method public t0()Z
    .locals 1

    invoke-virtual {p0}, LNQ;->B0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->t0()Z

    move-result v0

    return v0
.end method

.method public bridge synthetic u0(LzI0;)LtI0;
    .locals 0

    invoke-virtual {p0, p1}, LNQ;->C0(LzI0;)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic x0(LzI0;)Llk2;
    .locals 0

    invoke-virtual {p0, p1}, LNQ;->C0(LzI0;)LKU1;

    move-result-object p1

    return-object p1
.end method

.method public final y()LaZ0;
    .locals 1

    invoke-virtual {p0}, LNQ;->B0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->y()LaZ0;

    move-result-object v0

    return-object v0
.end method
