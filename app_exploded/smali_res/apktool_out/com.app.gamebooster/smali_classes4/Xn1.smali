.class public final LXn1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final b:I

.field public final c:Ljava/lang/String;

.field public final d:Ljava/lang/String;

.field public final e:J

.field public final f:Ljava/lang/Double;

.field public final g:I


# direct methods
.method public synthetic constructor <init>(IILjava/lang/String;I)V
    .locals 11

    and-int/lit8 v0, p4, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move v3, v1

    goto :goto_0

    :cond_0
    move v3, p1

    :goto_0
    and-int/lit8 p1, p4, 0x2

    if-eqz p1, :cond_1

    move v4, v1

    goto :goto_1

    :cond_1
    move v4, p2

    :goto_1
    and-int/lit8 p1, p4, 0x4

    if-eqz p1, :cond_2

    const/4 p3, 0x0

    :cond_2
    move-object v5, p3

    const-wide/16 v7, 0x0

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v9, 0x0

    move-object v2, p0

    .line 1
    invoke-direct/range {v2 .. v10}, LXn1;-><init>(IILjava/lang/String;Ljava/lang/String;JLjava/lang/Double;I)V

    return-void
.end method

.method public constructor <init>(IILjava/lang/String;Ljava/lang/String;JLjava/lang/Double;I)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, LXn1;->a:I

    .line 4
    iput p2, p0, LXn1;->b:I

    .line 5
    iput-object p3, p0, LXn1;->c:Ljava/lang/String;

    .line 6
    iput-object p4, p0, LXn1;->d:Ljava/lang/String;

    .line 7
    iput-wide p5, p0, LXn1;->e:J

    .line 8
    iput-object p7, p0, LXn1;->f:Ljava/lang/Double;

    .line 9
    iput p8, p0, LXn1;->g:I

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LXn1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LXn1;

    iget v1, p0, LXn1;->a:I

    iget v3, p1, LXn1;->a:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget v1, p0, LXn1;->b:I

    iget v3, p1, LXn1;->b:I

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, LXn1;->c:Ljava/lang/String;

    iget-object v3, p1, LXn1;->c:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, LXn1;->d:Ljava/lang/String;

    iget-object v3, p1, LXn1;->d:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-wide v3, p0, LXn1;->e:J

    iget-wide v5, p1, LXn1;->e:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, LXn1;->f:Ljava/lang/Double;

    iget-object v3, p1, LXn1;->f:Ljava/lang/Double;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget v1, p0, LXn1;->g:I

    iget p1, p1, LXn1;->g:I

    if-eq v1, p1, :cond_8

    return v2

    :cond_8
    return v0
.end method

.method public final hashCode()I
    .locals 5

    iget v0, p0, LXn1;->a:I

    invoke-static {v0}, Ljava/lang/Integer;->hashCode(I)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget v2, p0, LXn1;->b:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    const/4 v2, 0x0

    iget-object v3, p0, LXn1;->c:Ljava/lang/String;

    if-nez v3, :cond_0

    move v3, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_0
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-object v3, p0, LXn1;->d:Ljava/lang/String;

    if-nez v3, :cond_1

    move v3, v2

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Ljava/lang/String;->hashCode()I

    move-result v3

    :goto_1
    add-int/2addr v0, v3

    mul-int/2addr v0, v1

    iget-wide v3, p0, LXn1;->e:J

    invoke-static {v0, v1, v3, v4}, LMm1;->f(IIJ)I

    move-result v0

    iget-object v3, p0, LXn1;->f:Ljava/lang/Double;

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v3}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/2addr v0, v1

    iget v1, p0, LXn1;->g:I

    invoke-static {v1}, Ljava/lang/Integer;->hashCode(I)I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    const-string v0, ", estimatedPing="

    const-string v1, ", city="

    iget v2, p0, LXn1;->a:I

    const-string v3, "PingMonitoringState(ping="

    iget v4, p0, LXn1;->b:I

    invoke-static {v2, v3, v4, v0, v1}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, ", country="

    const-string v2, ", lastFsActivity="

    iget-object v3, p0, LXn1;->c:Ljava/lang/String;

    iget-object v4, p0, LXn1;->d:Ljava/lang/String;

    invoke-static {v0, v3, v1, v4, v2}, Lvk;->u(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-wide v1, p0, LXn1;->e:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", estimatedPacketLoss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LXn1;->f:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", estimatedPacketLossConfidence="

    const-string v2, ")"

    iget v3, p0, LXn1;->g:I

    invoke-static {v0, v1, v3, v2}, LMm1;->t(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
