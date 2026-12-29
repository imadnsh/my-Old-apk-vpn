.class public final LY80;
.super LW80;
.source "SourceFile"

# interfaces
.implements LUI;


# direct methods
.method public constructor <init>(LKU1;LKU1;)V
    .locals 1

    const-string v0, "lowerBound"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "upperBound"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2}, LW80;-><init>(LKU1;LKU1;)V

    return-void
.end method


# virtual methods
.method public final A0(LBR;LBR;)Ljava/lang/String;
    .locals 3

    iget-object p2, p2, LBR;->a:LER;

    invoke-virtual {p2}, LER;->n()Z

    move-result p2

    iget-object v0, p0, LW80;->c:LKU1;

    iget-object v1, p0, LW80;->b:LKU1;

    if-eqz p2, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v2, "("

    invoke-direct {p2, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v1}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".."

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x29

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_0
    invoke-virtual {p1, v1}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, v0}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0}, LUv2;->E(LtI0;)LhI0;

    move-result-object v1

    invoke-virtual {p1, p2, v0, v1}, LBR;->F(Ljava/lang/String;Ljava/lang/String;LhI0;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final D(LtI0;)Llk2;
    .locals 2

    const-string v0, "replacement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LtI0;->v0()Llk2;

    move-result-object p1

    instance-of v0, p1, LW80;

    if-eqz v0, :cond_0

    move-object v0, p1

    goto :goto_0

    :cond_0
    instance-of v0, p1, LKU1;

    if-eqz v0, :cond_1

    move-object v0, p1

    check-cast v0, LKU1;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LKU1;->z0(Z)LKU1;

    move-result-object v1

    invoke-static {v0, v1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v0

    :goto_0
    invoke-static {v0, p1}, Lgw2;->H(Llk2;LtI0;)Llk2;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final R()Z
    .locals 2

    iget-object v0, p0, LW80;->b:LKU1;

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-interface {v1}, Lig2;->c()Lzx;

    move-result-object v1

    instance-of v1, v1, LEg2;

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    iget-object v1, p0, LW80;->c:LKU1;

    invoke-virtual {v1}, LtI0;->r0()Lig2;

    move-result-object v1

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LW80;->b:LKU1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ".."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LW80;->c:LKU1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u0(LzI0;)LtI0;
    .locals 3

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LY80;

    iget-object v0, p0, LW80;->b:LKU1;

    const-string v1, "type"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LW80;->c:LKU1;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v0, v2}, LY80;-><init>(LKU1;LKU1;)V

    return-object p1
.end method

.method public final w0(Z)Llk2;
    .locals 2

    iget-object v0, p0, LW80;->b:LKU1;

    invoke-virtual {v0, p1}, LKU1;->z0(Z)LKU1;

    move-result-object v0

    iget-object v1, p0, LW80;->c:LKU1;

    invoke-virtual {v1, p1}, LKU1;->z0(Z)LKU1;

    move-result-object p1

    invoke-static {v0, p1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final x0(LzI0;)Llk2;
    .locals 3

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LY80;

    iget-object v0, p0, LW80;->b:LKU1;

    const-string v1, "type"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LW80;->c:LKU1;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v0, v2}, LY80;-><init>(LKU1;LKU1;)V

    return-object p1
.end method

.method public final y0(Ldg2;)Llk2;
    .locals 2

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LW80;->b:LKU1;

    invoke-virtual {v0, p1}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object v0

    iget-object v1, p0, LW80;->c:LKU1;

    invoke-virtual {v1, p1}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object p1

    invoke-static {v0, p1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final z0()LKU1;
    .locals 1

    iget-object v0, p0, LW80;->b:LKU1;

    return-object v0
.end method
