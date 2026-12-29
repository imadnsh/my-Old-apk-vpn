.class public final LzQ;
.super LNQ;
.source "SourceFile"

# interfaces
.implements LUI;
.implements LaJ1;


# instance fields
.field public final b:LKU1;

.field public final c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(LKU1;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LzQ;->b:LKU1;

    iput-boolean p2, p0, LzQ;->c:Z

    return-void
.end method


# virtual methods
.method public final A0(Ldg2;)LKU1;
    .locals 2

    const-string v0, "newAttributes"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LzQ;

    iget-object v1, p0, LzQ;->b:LKU1;

    invoke-virtual {v1, p1}, LKU1;->A0(Ldg2;)LKU1;

    move-result-object p1

    iget-boolean v1, p0, LzQ;->c:Z

    invoke-direct {v0, p1, v1}, LzQ;-><init>(LKU1;Z)V

    return-object v0
.end method

.method public final B0()LKU1;
    .locals 1

    iget-object v0, p0, LzQ;->b:LKU1;

    return-object v0
.end method

.method public final D(LtI0;)Llk2;
    .locals 1

    const-string v0, "replacement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, LtI0;->v0()Llk2;

    move-result-object p1

    iget-boolean v0, p0, LzQ;->c:Z

    invoke-static {p1, v0}, LU51;->x(Llk2;Z)Llk2;

    move-result-object p1

    return-object p1
.end method

.method public final D0(LKU1;)LNQ;
    .locals 2

    new-instance v0, LzQ;

    iget-boolean v1, p0, LzQ;->c:Z

    invoke-direct {v0, p1, v1}, LzQ;-><init>(LKU1;Z)V

    return-object v0
.end method

.method public final R()Z
    .locals 1

    iget-object v0, p0, LzQ;->b:LKU1;

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->c()Lzx;

    move-result-object v0

    instance-of v0, v0, LEg2;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final t0()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LzQ;->b:LKU1;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " & Any"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final z0(Z)LKU1;
    .locals 1

    if-eqz p1, :cond_0

    iget-object v0, p0, LzQ;->b:LKU1;

    invoke-virtual {v0, p1}, LKU1;->z0(Z)LKU1;

    move-result-object p1

    return-object p1

    :cond_0
    return-object p0
.end method
