.class public Lcom/speedchecker/android/sdk/Public/RtpResult;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private MOS:F

.field private avgStallTime:J

.field private maxJitter:F

.field private maxSequential:I

.field private meanJitter:F

.field private minSequential:I

.field private numPackets:I

.field private numberOfStalls:I

.field private outOfOrder:I

.field private receivedPackets:I


# direct methods
.method public constructor <init>(IFFIIIIJIF)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->receivedPackets:I

    iput p2, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->maxJitter:F

    iput p3, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->meanJitter:F

    iput p4, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->outOfOrder:I

    iput p5, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->minSequential:I

    iput p6, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->maxSequential:I

    iput p7, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numberOfStalls:I

    iput-wide p8, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->avgStallTime:J

    iput p10, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numPackets:I

    iput p11, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->MOS:F

    return-void
.end method


# virtual methods
.method public getAvgStallTime()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->avgStallTime:J

    return-wide v0
.end method

.method public getMOS()F
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->MOS:F

    return v0
.end method

.method public getMaxJitter()F
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->maxJitter:F

    return v0
.end method

.method public getMaxSequential()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->maxSequential:I

    return v0
.end method

.method public getMeanJitter()F
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->meanJitter:F

    return v0
.end method

.method public getMinSequential()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->minSequential:I

    return v0
.end method

.method public getNumPackets()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numPackets:I

    return v0
.end method

.method public getNumberOfStalls()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numberOfStalls:I

    return v0
.end method

.method public getOutOfOrder()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->outOfOrder:I

    return v0
.end method

.method public getPacketLossPercentage()F
    .locals 2

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numPackets:I

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->receivedPackets:I

    int-to-float v1, v1

    int-to-float v0, v0

    div-float/2addr v1, v0

    const/high16 v0, 0x3f800000    # 1.0f

    sub-float/2addr v0, v1

    const/high16 v1, 0x42c80000    # 100.0f

    mul-float/2addr v0, v1

    return v0
.end method

.method public getReceivedPackets()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->receivedPackets:I

    return v0
.end method

.method public setAvgStallTime(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->avgStallTime:J

    return-void
.end method

.method public setMOS(F)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->MOS:F

    return-void
.end method

.method public setMaxJitter(F)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->maxJitter:F

    return-void
.end method

.method public setMaxSequential(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->maxSequential:I

    return-void
.end method

.method public setMeanJitter(F)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->meanJitter:F

    return-void
.end method

.method public setMinSequential(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->minSequential:I

    return-void
.end method

.method public setNumPackets(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numPackets:I

    return-void
.end method

.method public setNumberOfStalls(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numberOfStalls:I

    return-void
.end method

.method public setOutOfOrder(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->outOfOrder:I

    return-void
.end method

.method public setReceivedPackets(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->receivedPackets:I

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "RtpResult{receivedPackets="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->receivedPackets:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", maxJitter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->maxJitter:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", meanJitter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->meanJitter:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", outOfOrder="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->outOfOrder:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", minSequential="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->minSequential:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", maxSequential="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->maxSequential:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", numberOfStalls="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numberOfStalls:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", avgStallTime="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->avgStallTime:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", numPackets="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->numPackets:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", MOS="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/RtpResult;->MOS:F

    const/16 v2, 0x7d

    invoke-static {v0, v1, v2}, LLz;->m(Ljava/lang/StringBuilder;FC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
