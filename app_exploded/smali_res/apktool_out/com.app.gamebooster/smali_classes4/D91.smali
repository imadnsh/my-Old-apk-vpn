.class public final LD91;
.super LNQ;
.source "SourceFile"

# interfaces
.implements LUI;


# instance fields
.field public final b:LKU1;


# direct methods
.method public constructor <init>(LKU1;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LD91;->b:LKU1;

    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 2

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LD91;

    iget-object v1, p0, LD91;->b:LKU1;

    invoke-virtual {v1, p1}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object p1

    invoke-direct {v0, p1}, LD91;-><init>(LKU1;)V

    return-object v0
.end method

.method public final B0()LKU1;
    .locals 1

    iget-object v0, p0, LD91;->b:LKU1;

    return-object v0
.end method

.method public final D(LtI0;)Llk2;
    .locals 4

    const-string v0, "replacement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LtI0;->v0()Llk2;

    move-result-object p1

    invoke-static {p1}, LUg2;->f(LtI0;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, LUg2;->e(LtI0;)Z

    move-result v0

    if-nez v0, :cond_0

    return-object p1

    :cond_0
    instance-of v0, p1, LKU1;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    check-cast p1, LKU1;

    invoke-virtual {p1, v1}, LKU1;->z0(Z)LKU1;

    move-result-object v0

    invoke-static {p1}, LUg2;->f(LtI0;)Z

    move-result p1

    if-nez p1, :cond_1

    return-object v0

    :cond_1
    new-instance p1, LD91;

    invoke-direct {p1, v0}, LD91;-><init>(LKU1;)V

    return-object p1

    :cond_2
    instance-of v0, p1, LW80;

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, LW80;

    iget-object v2, v0, LW80;->b:LKU1;

    invoke-virtual {v2, v1}, LKU1;->z0(Z)LKU1;

    move-result-object v3

    invoke-static {v2}, LUg2;->f(LtI0;)Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    new-instance v2, LD91;

    invoke-direct {v2, v3}, LD91;-><init>(LKU1;)V

    move-object v3, v2

    :goto_0
    iget-object v0, v0, LW80;->c:LKU1;

    invoke-virtual {v0, v1}, LKU1;->z0(Z)LKU1;

    move-result-object v1

    invoke-static {v0}, LUg2;->f(LtI0;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    new-instance v0, LD91;

    invoke-direct {v0, v1}, LD91;-><init>(LKU1;)V

    move-object v1, v0

    :goto_1
    invoke-static {v3, v1}, Lje0;->y(LKU1;LKU1;)Llk2;

    move-result-object v0

    invoke-static {p1}, Lgw2;->x(LtI0;)LtI0;

    move-result-object p1

    invoke-static {v0, p1}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object p1

    return-object p1

    :cond_5
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final D0(LKU1;)LNQ;
    .locals 1

    new-instance v0, LD91;

    invoke-direct {v0, p1}, LD91;-><init>(LKU1;)V

    return-object v0
.end method

.method public final R()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final t0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final y0(Ldg2;)Llk2;
    .locals 2

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LD91;

    iget-object v1, p0, LD91;->b:LKU1;

    invoke-virtual {v1, p1}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object p1

    invoke-direct {v0, p1}, LD91;-><init>(LKU1;)V

    return-object v0
.end method

.method public final z0(Z)LKU1;
    .locals 1

    if-eqz p1, :cond_0

    iget-object p1, p0, LD91;->b:LKU1;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, LKU1;->z0(Z)LKU1;

    move-result-object p1

    return-object p1

    :cond_0
    return-object p0
.end method
