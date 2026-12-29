.class public final Lr;
.super LNQ;
.source "SourceFile"


# instance fields
.field public final b:LKU1;

.field public final c:LKU1;


# direct methods
.method public constructor <init>(LKU1;LKU1;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "abbreviation"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lr;->b:LKU1;

    iput-object p2, p0, Lr;->c:LKU1;

    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 2

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lr;

    iget-object v1, p0, Lr;->b:LKU1;

    invoke-virtual {v1, p1}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object p1

    iget-object v1, p0, Lr;->c:LKU1;

    invoke-direct {v0, p1, v1}, Lr;-><init>(LKU1;LKU1;)V

    return-object v0
.end method

.method public final B0()LKU1;
    .locals 1

    iget-object v0, p0, Lr;->b:LKU1;

    return-object v0
.end method

.method public final bridge synthetic C0(LzI0;)LKU1;
    .locals 0

    invoke-virtual {p0, p1}, Lr;->F0(LzI0;)Lr;

    move-result-object p1

    return-object p1
.end method

.method public final D0(LKU1;)LNQ;
    .locals 2

    new-instance v0, Lr;

    iget-object v1, p0, Lr;->c:LKU1;

    invoke-direct {v0, p1, v1}, Lr;-><init>(LKU1;LKU1;)V

    return-object v0
.end method

.method public final E0(Z)Lr;
    .locals 3

    new-instance v0, Lr;

    iget-object v1, p0, Lr;->b:LKU1;

    invoke-virtual {v1, p1}, LKU1;->z0(Z)LKU1;

    move-result-object v1

    iget-object v2, p0, Lr;->c:LKU1;

    invoke-virtual {v2, p1}, LKU1;->z0(Z)LKU1;

    move-result-object p1

    invoke-direct {v0, v1, p1}, Lr;-><init>(LKU1;LKU1;)V

    return-object v0
.end method

.method public final F0(LzI0;)Lr;
    .locals 3

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lr;

    iget-object v0, p0, Lr;->b:LKU1;

    const-string v1, "type"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lr;->c:LKU1;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v0, v2}, Lr;-><init>(LKU1;LKU1;)V

    return-object p1
.end method

.method public final bridge synthetic u0(LzI0;)LtI0;
    .locals 0

    invoke-virtual {p0, p1}, Lr;->F0(LzI0;)Lr;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic w0(Z)Llk2;
    .locals 0

    invoke-virtual {p0, p1}, Lr;->E0(Z)Lr;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic x0(LzI0;)Llk2;
    .locals 0

    invoke-virtual {p0, p1}, Lr;->F0(LzI0;)Lr;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic z0(Z)LKU1;
    .locals 0

    invoke-virtual {p0, p1}, Lr;->E0(Z)Lr;

    move-result-object p1

    return-object p1
.end method
