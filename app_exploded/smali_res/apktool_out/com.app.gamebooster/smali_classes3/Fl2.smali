.class public final LFl2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Llt2;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:LOl1;


# direct methods
.method public constructor <init>(Lax0;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LFl2;->a:Ljava/lang/String;

    invoke-static {p1}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object p1

    iput-object p1, p0, LFl2;->b:LOl1;

    return-void
.end method


# virtual methods
.method public final a(LcR;)I
    .locals 0

    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object p1

    iget p1, p1, Lax0;->b:I

    return p1
.end method

.method public final b(LcR;LbJ0;)I
    .locals 0

    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object p1

    iget p1, p1, Lax0;->c:I

    return p1
.end method

.method public final c(LcR;)I
    .locals 0

    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object p1

    iget p1, p1, Lax0;->d:I

    return p1
.end method

.method public final d(LcR;LbJ0;)I
    .locals 0

    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object p1

    iget p1, p1, Lax0;->a:I

    return p1
.end method

.method public final e()Lax0;
    .locals 1

    iget-object v0, p0, LFl2;->b:LOl1;

    invoke-virtual {v0}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lax0;

    return-object v0
.end method

.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p1, p0, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    instance-of v0, p1, LFl2;

    if-nez v0, :cond_1

    const/4 p1, 0x0

    return p1

    :cond_1
    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object v0

    check-cast p1, LFl2;

    invoke-virtual {p1}, LFl2;->e()Lax0;

    move-result-object p1

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public final f(Lax0;)V
    .locals 1

    iget-object v0, p0, LFl2;->b:LOl1;

    invoke-virtual {v0, p1}, LOl1;->setValue(Ljava/lang/Object;)V

    return-void
.end method

.method public final hashCode()I
    .locals 1

    iget-object v0, p0, LFl2;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    return v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LFl2;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "(left="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object v1

    iget v1, v1, Lax0;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", top="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object v1

    iget v1, v1, Lax0;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", right="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object v1

    iget v1, v1, Lax0;->c:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", bottom="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, LFl2;->e()Lax0;

    move-result-object v1

    iget v1, v1, Lax0;->d:I

    const/16 v2, 0x29

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
