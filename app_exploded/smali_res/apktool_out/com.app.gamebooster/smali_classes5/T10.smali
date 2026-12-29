.class public final LT10;
.super LKU1;
.source "SourceFile"


# instance fields
.field public final b:Lig2;

.field public final c:LQ10;

.field public final d:LW10;

.field public final e:Ljava/util/List;

.field public final f:Z

.field public final g:[Ljava/lang/String;

.field public final h:Ljava/lang/String;


# direct methods
.method public varargs constructor <init>(Lig2;LQ10;LW10;Ljava/util/List;Z[Ljava/lang/String;)V
    .locals 1

    const-string v0, "kind"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "arguments"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "formatParams"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LT10;->b:Lig2;

    iput-object p2, p0, LT10;->c:LQ10;

    iput-object p3, p0, LT10;->d:LW10;

    iput-object p4, p0, LT10;->e:Ljava/util/List;

    iput-boolean p5, p0, LT10;->f:Z

    iput-object p6, p0, LT10;->g:[Ljava/lang/String;

    iget-object p1, p3, LW10;->a:Ljava/lang/String;

    array-length p2, p6

    invoke-static {p6, p2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    array-length p3, p2

    invoke-static {p2, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p2

    invoke-static {p1, p2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LT10;->h:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 1

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final l0()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LT10;->e:Ljava/util/List;

    return-object v0
.end method

.method public final o0()Ldg2;
    .locals 1

    sget-object v0, Ldg2;->b:LhJ1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Ldg2;->c:Ldg2;

    return-object v0
.end method

.method public final r0()Lig2;
    .locals 1

    iget-object v0, p0, LT10;->b:Lig2;

    return-object v0
.end method

.method public final t0()Z
    .locals 1

    iget-boolean v0, p0, LT10;->f:Z

    return v0
.end method

.method public final u0(LzI0;)LtI0;
    .locals 1

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final x0(LzI0;)Llk2;
    .locals 1

    const-string v0, "kotlinTypeRefiner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final y()LaZ0;
    .locals 1

    iget-object v0, p0, LT10;->c:LQ10;

    return-object v0
.end method

.method public final y0(Ldg2;)Llk2;
    .locals 1

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public final z0(Z)LKU1;
    .locals 7

    new-instance v0, LT10;

    iget-object v1, p0, LT10;->g:[Ljava/lang/String;

    array-length v2, v1

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, [Ljava/lang/String;

    iget-object v1, p0, LT10;->b:Lig2;

    iget-object v2, p0, LT10;->c:LQ10;

    iget-object v3, p0, LT10;->d:LW10;

    iget-object v4, p0, LT10;->e:Ljava/util/List;

    move v5, p1

    invoke-direct/range {v0 .. v6}, LT10;-><init>(Lig2;LQ10;LW10;Ljava/util/List;Z[Ljava/lang/String;)V

    return-object v0
.end method
