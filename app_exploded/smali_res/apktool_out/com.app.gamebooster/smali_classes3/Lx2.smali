.class public LLx2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field final a:Ljava/util/Map;
    .annotation runtime LJQ1;
        value = "jitterMap"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field final b:I
    .annotation runtime LJQ1;
        value = "receivedPackets"
    .end annotation
.end field

.field final c:J
    .annotation runtime LJQ1;
        value = "maxJitter"
    .end annotation
.end field

.field final d:J
    .annotation runtime LJQ1;
        value = "meanJitter"
    .end annotation
.end field

.field final e:J
    .annotation runtime LJQ1;
        value = "skew"
    .end annotation
.end field

.field final f:J
    .annotation runtime LJQ1;
        value = "maxDelta"
    .end annotation
.end field

.field final g:I
    .annotation runtime LJQ1;
        value = "outOfOrder"
    .end annotation
.end field

.field final h:I
    .annotation runtime LJQ1;
        value = "minSequential"
    .end annotation
.end field

.field final i:I
    .annotation runtime LJQ1;
        value = "maxSequential"
    .end annotation
.end field

.field final j:I
    .annotation runtime LJQ1;
        value = "numberOfStalls"
    .end annotation
.end field

.field final k:J
    .annotation runtime LJQ1;
        value = "avgStallTime"
    .end annotation
.end field

.field final l:I
    .annotation runtime LJQ1;
        value = "numPackets"
    .end annotation
.end field

.field final m:Ljava/lang/Float;
    .annotation runtime LJQ1;
        value = "MOS"
    .end annotation
.end field


# direct methods
.method public constructor <init>(JJJJIIIIJLjava/util/HashMap;ILjava/lang/Float;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p15

    iput-object v0, p0, LLx2;->a:Ljava/util/Map;

    iput-wide p1, p0, LLx2;->c:J

    iput-wide p3, p0, LLx2;->d:J

    iput-wide p5, p0, LLx2;->e:J

    iput-wide p7, p0, LLx2;->f:J

    iput p9, p0, LLx2;->g:I

    invoke-virtual {v0}, Ljava/util/HashMap;->size()I

    move-result p1

    iput p1, p0, LLx2;->b:I

    invoke-static {p10, p1}, Ljava/lang/Math;->min(II)I

    move-result p2

    iput p2, p0, LLx2;->h:I

    invoke-static {p11, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, LLx2;->i:I

    iput p12, p0, LLx2;->j:I

    iput-wide p13, p0, LLx2;->k:J

    move/from16 p1, p16

    iput p1, p0, LLx2;->l:I

    move-object/from16 p1, p17

    iput-object p1, p0, LLx2;->m:Ljava/lang/Float;

    return-void
.end method


# virtual methods
.method public final a()Lcom/speedchecker/android/sdk/Public/RtpResult;
    .locals 13

    new-instance v0, Lcom/speedchecker/android/sdk/Public/RtpResult;

    iget v1, p0, LLx2;->b:I

    iget-wide v2, p0, LLx2;->c:J

    long-to-float v2, v2

    iget-wide v3, p0, LLx2;->d:J

    long-to-float v3, v3

    iget v4, p0, LLx2;->g:I

    iget v5, p0, LLx2;->h:I

    iget v6, p0, LLx2;->i:I

    iget v7, p0, LLx2;->j:I

    iget-wide v8, p0, LLx2;->k:J

    iget v10, p0, LLx2;->l:I

    iget-object v11, p0, LLx2;->m:Ljava/lang/Float;

    invoke-virtual {v11}, Ljava/lang/Float;->floatValue()F

    move-result v11

    const/4 v12, 0x2

    invoke-static {v11, v12}, LSw2;->b(FI)F

    move-result v11

    invoke-direct/range {v0 .. v11}, Lcom/speedchecker/android/sdk/Public/RtpResult;-><init>(IFFIIIIJIF)V

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "RtpQoSResult{receivedPackets="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, LLx2;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", numPackets="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LLx2;->l:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", packetLossPercentage="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LLx2;->l:I

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    iget v2, p0, LLx2;->b:I

    int-to-float v2, v2

    int-to-float v1, v1

    div-float/2addr v2, v1

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float/2addr v1, v2

    const/high16 v2, 0x42c80000    # 100.0f

    mul-float/2addr v1, v2

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, "%, maxJitter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LLx2;->c:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", meanJitter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LLx2;->d:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", skew="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LLx2;->e:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", maxDelta="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LLx2;->f:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", outOfOrder="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LLx2;->g:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", minSequential="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LLx2;->h:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", maxSequential="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LLx2;->i:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", numberOfStalls="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LLx2;->j:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", avgStallTime="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, LLx2;->k:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", MOS="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LLx2;->m:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
