.class public abstract LW80;
.super Llk2;
.source "SourceFile"

# interfaces
.implements LxI0;


# instance fields
.field public final b:LKU1;

.field public final c:LKU1;


# direct methods
.method public constructor <init>(LKU1;LKU1;)V
    .locals 1

    const-string v0, "lowerBound"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "upperBound"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LW80;->b:LKU1;

    iput-object p2, p0, LW80;->c:LKU1;

    return-void
.end method


# virtual methods
.method public abstract A0(LBR;LBR;)Ljava/lang/String;
.end method

.method public final l0()Ljava/util/List;
    .locals 1

    invoke-virtual {p0}, LW80;->z0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->l0()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method public final o0()Ldg2;
    .locals 1

    invoke-virtual {p0}, LW80;->z0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->o0()Ldg2;

    move-result-object v0

    return-object v0
.end method

.method public final r0()Lig2;
    .locals 1

    invoke-virtual {p0}, LW80;->z0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    return-object v0
.end method

.method public final t0()Z
    .locals 1

    invoke-virtual {p0}, LW80;->z0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->t0()Z

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    sget-object v0, LBR;->e:LBR;

    invoke-virtual {v0, p0}, LBR;->X(LtI0;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public y()LaZ0;
    .locals 1

    invoke-virtual {p0}, LW80;->z0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->y()LaZ0;

    move-result-object v0

    return-object v0
.end method

.method public abstract z0()LKU1;
.end method
