.class public final LSQ;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LfZ;


# virtual methods
.method public final a(Lbj;)V
    .locals 3

    iget-object v0, p1, Lbj;->f:Ljava/lang/Object;

    check-cast v0, Laj;

    invoke-virtual {v0}, Laj;->n()I

    move-result v0

    const-string v1, ""

    const/4 v2, 0x0

    invoke-virtual {p1, v2, v0, v1}, Lbj;->d(IILjava/lang/String;)V

    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, LSQ;

    return p1
.end method

.method public final hashCode()I
    .locals 2

    const-class v0, LSQ;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "DeleteAllCommand()"

    return-object v0
.end method
