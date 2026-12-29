.class public final Le80;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LfZ;


# virtual methods
.method public final a(Lbj;)V
    .locals 1

    const/4 v0, -0x1

    iput v0, p1, Lbj;->d:I

    iput v0, p1, Lbj;->e:I

    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, Le80;

    return p1
.end method

.method public final hashCode()I
    .locals 2

    const-class v0, Le80;

    sget-object v1, LIF1;->a:LJF1;

    invoke-virtual {v1, v0}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v0

    invoke-interface {v0}, LXD0;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 1

    const-string v0, "FinishComposingTextCommand()"

    return-object v0
.end method
