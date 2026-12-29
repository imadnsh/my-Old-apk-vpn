.class public final LeS1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LfZ;


# instance fields
.field public final a:I

.field public final b:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LeS1;->a:I

    iput p2, p0, LeS1;->b:I

    return-void
.end method


# virtual methods
.method public final a(Lbj;)V
    .locals 4

    iget-object v0, p1, Lbj;->f:Ljava/lang/Object;

    check-cast v0, Laj;

    invoke-virtual {v0}, Laj;->n()I

    move-result v0

    iget v1, p0, LeS1;->a:I

    const/4 v2, 0x0

    invoke-static {v1, v2, v0}, Lfk0;->r(III)I

    move-result v0

    iget-object v1, p1, Lbj;->f:Ljava/lang/Object;

    check-cast v1, Laj;

    invoke-virtual {v1}, Laj;->n()I

    move-result v1

    iget v3, p0, LeS1;->b:I

    invoke-static {v3, v2, v1}, Lfk0;->r(III)I

    move-result v1

    if-ge v0, v1, :cond_0

    invoke-virtual {p1, v0, v1}, Lbj;->f(II)V

    return-void

    :cond_0
    invoke-virtual {p1, v1, v0}, Lbj;->f(II)V

    return-void
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LeS1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LeS1;

    iget v1, p1, LeS1;->a:I

    iget v3, p0, LeS1;->a:I

    if-eq v3, v1, :cond_2

    return v2

    :cond_2
    iget v1, p0, LeS1;->b:I

    iget p1, p1, LeS1;->b:I

    if-eq v1, p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, LeS1;->a:I

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, LeS1;->b:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SetSelectionCommand(start="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LeS1;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", end="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LeS1;->b:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
