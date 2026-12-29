.class public abstract LOQ;
.super LNQ;
.source "SourceFile"


# instance fields
.field public final b:LKU1;


# direct methods
.method public constructor <init>(LKU1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LOQ;->b:LKU1;

    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 1

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, LNQ;->o0()Ldg2;

    move-result-object v0

    if-eq p1, v0, :cond_0

    new-instance v0, LNU1;

    invoke-direct {v0, p0, p1}, LNU1;-><init>(LKU1;Ldg2;)V

    return-object v0

    :cond_0
    return-object p0
.end method

.method public final B0()LKU1;
    .locals 1

    iget-object v0, p0, LOQ;->b:LKU1;

    return-object v0
.end method

.method public final z0(Z)LKU1;
    .locals 1

    invoke-virtual {p0}, LNQ;->t0()Z

    move-result v0

    if-ne p1, v0, :cond_0

    return-object p0

    :cond_0
    iget-object v0, p0, LOQ;->b:LKU1;

    invoke-virtual {v0, p1}, LKU1;->z0(Z)LKU1;

    move-result-object p1

    invoke-virtual {p0}, LNQ;->o0()Ldg2;

    move-result-object v0

    invoke-virtual {p1, v0}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object p1

    return-object p1
.end method
