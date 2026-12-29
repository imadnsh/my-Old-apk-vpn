.class public final Lj2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lig2;


# instance fields
.field public final synthetic a:LlS;


# direct methods
.method public constructor <init>(LlS;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lj2;->a:LlS;

    return-void
.end method


# virtual methods
.method public final b()Ljava/util/Collection;
    .locals 2

    iget-object v0, p0, Lj2;->a:LlS;

    invoke-virtual {v0}, LlS;->J0()LKU1;

    move-result-object v0

    invoke-virtual {v0}, LtI0;->r0()Lig2;

    move-result-object v0

    invoke-interface {v0}, Lig2;->b()Ljava/util/Collection;

    move-result-object v0

    const-string v1, "getSupertypes(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final c()Lzx;
    .locals 1

    iget-object v0, p0, Lj2;->a:LlS;

    return-object v0
.end method

.method public final d()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final e()LhI0;
    .locals 1

    iget-object v0, p0, Lj2;->a:LlS;

    invoke-static {v0}, LIR;->e(LlM;)LhI0;

    move-result-object v0

    return-object v0
.end method

.method public final getParameters()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lj2;->a:LlS;

    iget-object v0, v0, LlS;->q:Ljava/util/List;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    const-string v0, "typeConstructorParameters"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[typealias "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lj2;->a:LlS;

    invoke-virtual {v1}, LmM;->getName()Lo41;

    move-result-object v1

    invoke-virtual {v1}, Lo41;->b()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
