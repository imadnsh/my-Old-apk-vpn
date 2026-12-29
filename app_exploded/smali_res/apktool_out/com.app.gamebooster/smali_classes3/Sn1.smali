.class public final LSn1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:D

.field public final b:D

.field public final c:D

.field public final d:I

.field public final e:Z

.field public final f:D

.field public final g:D

.field public final h:I

.field public final i:I

.field public final j:Ljava/lang/String;

.field public final k:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(DDDDILjava/lang/String;Ljava/lang/String;)V
    .locals 17

    const/4 v13, 0x1

    const/4 v8, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-wide/from16 v3, p3

    move-wide/from16 v9, p5

    move-wide/from16 v11, p7

    move/from16 v14, p9

    move-object/from16 v15, p10

    move-object/from16 v16, p11

    .line 1
    invoke-direct/range {v0 .. v16}, LSn1;-><init>(DDDIZDDIILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(DDDIZDDIILjava/lang/String;Ljava/lang/String;)V
    .locals 2

    move-object/from16 v0, p15

    const-string v1, "host"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, LSn1;->a:D

    .line 4
    iput-wide p3, p0, LSn1;->b:D

    .line 5
    iput-wide p5, p0, LSn1;->c:D

    .line 6
    iput p7, p0, LSn1;->d:I

    .line 7
    iput-boolean p8, p0, LSn1;->e:Z

    .line 8
    iput-wide p9, p0, LSn1;->f:D

    .line 9
    iput-wide p11, p0, LSn1;->g:D

    .line 10
    iput p13, p0, LSn1;->h:I

    move/from16 p1, p14

    .line 11
    iput p1, p0, LSn1;->i:I

    .line 12
    iput-object v0, p0, LSn1;->j:Ljava/lang/String;

    move-object/from16 p1, p16

    .line 13
    iput-object p1, p0, LSn1;->k:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, LSn1;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, LSn1;

    iget-wide v3, p0, LSn1;->a:D

    iget-wide v5, p1, LSn1;->a:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-wide v3, p0, LSn1;->b:D

    iget-wide v5, p1, LSn1;->b:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, LSn1;->c:D

    iget-wide v5, p1, LSn1;->c:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget v1, p0, LSn1;->d:I

    iget v3, p1, LSn1;->d:I

    if-eq v1, v3, :cond_5

    return v2

    :cond_5
    iget-boolean v1, p0, LSn1;->e:Z

    iget-boolean v3, p1, LSn1;->e:Z

    if-eq v1, v3, :cond_6

    return v2

    :cond_6
    iget-wide v3, p0, LSn1;->f:D

    iget-wide v5, p1, LSn1;->f:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_7

    return v2

    :cond_7
    iget-wide v3, p0, LSn1;->g:D

    iget-wide v5, p1, LSn1;->g:D

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Double;->compare(DD)I

    move-result v1

    if-eqz v1, :cond_8

    return v2

    :cond_8
    iget v1, p0, LSn1;->h:I

    iget v3, p1, LSn1;->h:I

    if-eq v1, v3, :cond_9

    return v2

    :cond_9
    iget v1, p0, LSn1;->i:I

    iget v3, p1, LSn1;->i:I

    if-eq v1, v3, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, LSn1;->j:Ljava/lang/String;

    iget-object v3, p1, LSn1;->j:Ljava/lang/String;

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, LSn1;->k:Ljava/lang/String;

    iget-object p1, p1, LSn1;->k:Ljava/lang/String;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_c

    return v2

    :cond_c
    return v0
.end method

.method public final hashCode()I
    .locals 4

    iget-wide v0, p0, LSn1;->a:D

    invoke-static {v0, v1}, Ljava/lang/Double;->hashCode(D)I

    move-result v0

    const/16 v1, 0x1f

    mul-int/2addr v0, v1

    iget-wide v2, p0, LSn1;->b:D

    invoke-static {v0, v1, v2, v3}, Lt92;->b(IID)I

    move-result v0

    iget-wide v2, p0, LSn1;->c:D

    invoke-static {v0, v1, v2, v3}, Lt92;->b(IID)I

    move-result v0

    iget v2, p0, LSn1;->d:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-boolean v2, p0, LSn1;->e:Z

    invoke-static {v0, v1, v2}, Lt92;->e(IIZ)I

    move-result v0

    iget-wide v2, p0, LSn1;->f:D

    invoke-static {v0, v1, v2, v3}, Lt92;->b(IID)I

    move-result v0

    iget-wide v2, p0, LSn1;->g:D

    invoke-static {v0, v1, v2, v3}, Lt92;->b(IID)I

    move-result v0

    iget v2, p0, LSn1;->h:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget v2, p0, LSn1;->i:I

    invoke-static {v2, v0, v1}, LGD0;->a(III)I

    move-result v0

    iget-object v2, p0, LSn1;->j:Ljava/lang/String;

    invoke-static {v0, v1, v2}, Lt92;->c(IILjava/lang/String;)I

    move-result v0

    iget-object v1, p0, LSn1;->k:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v1, v0

    return v1
.end method

.method public final toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PingMetrics(latency="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, LSn1;->a:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", packetLoss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LSn1;->b:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", jitter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LSn1;->c:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", spikes="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LSn1;->d:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", isLatestSpike="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, LSn1;->e:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", minLatency="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LSn1;->f:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", maxLatency="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LSn1;->g:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", packetsSent="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", packetsReceived="

    const-string v2, ", host="

    iget v3, p0, LSn1;->h:I

    iget v4, p0, LSn1;->i:I

    invoke-static {v3, v4, v1, v2, v0}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v1, ", protocol="

    const-string v2, ")"

    iget-object v3, p0, LSn1;->j:Ljava/lang/String;

    iget-object v4, p0, LSn1;->k:Ljava/lang/String;

    invoke-static {v0, v3, v1, v4, v2}, LxM;->h(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
