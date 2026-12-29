.class public final LOU1;
.super LNQ;
.source "SourceFile"

# interfaces
.implements LXg2;


# instance fields
.field public final b:LKU1;

.field public final c:LtI0;


# direct methods
.method public constructor <init>(LKU1;LtI0;)V
    .locals 1

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enhancement"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOU1;->b:LKU1;

    iput-object p2, p0, LOU1;->c:LtI0;

    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 1

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOU1;->b:LKU1;

    invoke-virtual {v0, p1}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object p1

    iget-object v0, p0, LOU1;->c:LtI0;

    invoke-static {p1, v0}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LKU1;

    return-object p1
.end method

.method public final B0()LKU1;
    .locals 1

    iget-object v0, p0, LOU1;->b:LKU1;

    return-object v0
.end method

.method public final bridge synthetic C0(LzI0;)LKU1;
    .locals 0

    invoke-virtual {p0, p1}, LOU1;->E0(LzI0;)LOU1;

    move-result-object p1

    return-object p1
.end method

.method public final D0(LKU1;)LNQ;
    .locals 2

    new-instance v0, LOU1;

    iget-object v1, p0, LOU1;->c:LtI0;

    invoke-direct {v0, p1, v1}, LOU1;-><init>(LKU1;LtI0;)V

    return-object v0
.end method

.method public final E0(LzI0;)LOU1;
    .locals 3

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, LOU1;

    iget-object v0, p0, LOU1;->b:LKU1;

    const-string v1, "type"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LOU1;->c:LtI0;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p1, v0, v2}, LOU1;-><init>(LKU1;LtI0;)V

    return-object p1
.end method

.method public final G()LtI0;
    .locals 1

    iget-object v0, p0, LOU1;->c:LtI0;

    return-object v0
.end method

.method public final Y()Llk2;
    .locals 1

    iget-object v0, p0, LOU1;->b:LKU1;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[@EnhancedForWarnings("

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LOU1;->c:LtI0;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ")] "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LOU1;->b:LKU1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final bridge synthetic u0(LzI0;)LtI0;
    .locals 0

    invoke-virtual {p0, p1}, LOU1;->E0(LzI0;)LOU1;

    move-result-object p1

    return-object p1
.end method

.method public final bridge synthetic x0(LzI0;)Llk2;
    .locals 0

    invoke-virtual {p0, p1}, LOU1;->E0(LzI0;)LOU1;

    move-result-object p1

    return-object p1
.end method

.method public final z0(Z)LKU1;
    .locals 2

    iget-object v0, p0, LOU1;->b:LKU1;

    invoke-virtual {v0, p1}, LKU1;->z0(Z)LKU1;

    move-result-object v0

    iget-object v1, p0, LOU1;->c:LtI0;

    invoke-virtual {v1}, LtI0;->v0()Llk2;

    move-result-object v1

    invoke-virtual {v1, p1}, Llk2;->w0(Z)Llk2;

    move-result-object p1

    invoke-static {v0, p1}, Lgw2;->i0(Llk2;LtI0;)Llk2;

    move-result-object p1

    const-string v0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType"

    invoke-static {p1, v0}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, LKU1;

    return-object p1
.end method
