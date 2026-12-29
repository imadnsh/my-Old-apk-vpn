.class public Lcom/speedchecker/android/sdk/Public/PingResult;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public array:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field public avg:F

.field public max:F

.field public mdev:F

.field public min:F

.field public packetsOutOfOrder:I

.field public packetsReceived:I

.field public packetsTransmitted:I


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, -0x40800000    # -1.0f

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->avg:F

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->max:F

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->mdev:F

    const/4 v0, -0x1

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    const/4 v0, 0x0

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsOutOfOrder:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    return-void
.end method

.method public static copy(Lcom/speedchecker/android/sdk/Public/PingResult;)Lcom/speedchecker/android/sdk/Public/PingResult;
    .locals 2

    new-instance v0, Lcom/speedchecker/android/sdk/Public/PingResult;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Public/PingResult;-><init>()V

    if-nez p0, :cond_0

    return-object v0

    :cond_0
    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->avg:F

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->avg:F

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->max:F

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->max:F

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->mdev:F

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->mdev:F

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsOutOfOrder:I

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsOutOfOrder:I

    new-instance v1, Ljava/util/ArrayList;

    iget-object p0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    invoke-direct {v1, p0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    return-object v0
.end method


# virtual methods
.method public append(Lcom/speedchecker/android/sdk/Public/PingResult;)V
    .locals 4

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    iget-object v1, p1, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    const/4 v1, 0x0

    const/4 v2, -0x1

    if-ne v0, v2, :cond_2

    iget v0, p1, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    if-ne v0, v2, :cond_1

    move v0, v1

    :cond_1
    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    goto :goto_0

    :cond_2
    iget v3, p1, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    if-ne v3, v2, :cond_3

    move v3, v1

    :cond_3
    add-int/2addr v0, v3

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    :goto_0
    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    if-ne v0, v2, :cond_5

    iget p1, p1, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    if-ne p1, v2, :cond_4

    goto :goto_1

    :cond_4
    move v1, p1

    :goto_1
    iput v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    return-void

    :cond_5
    iget p1, p1, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    if-ne p1, v2, :cond_6

    goto :goto_2

    :cond_6
    move v1, p1

    :goto_2
    add-int/2addr v0, v1

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    return-void
.end method

.method public calcFromArray()V
    .locals 9

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v1, 0x0

    const/high16 v2, -0x40800000    # -1.0f

    move v3, v1

    move v5, v3

    move v4, v2

    move v6, v4

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Float;

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v8

    cmpl-float v8, v8, v2

    if-nez v8, :cond_1

    goto :goto_0

    :cond_1
    cmpl-float v8, v4, v2

    if-nez v8, :cond_2

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v4

    :cond_2
    cmpl-float v8, v6, v2

    if-nez v8, :cond_3

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v6

    :cond_3
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v8

    cmpl-float v8, v8, v6

    if-lez v8, :cond_4

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v6

    :cond_4
    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v8

    cmpg-float v8, v8, v4

    if-gez v8, :cond_5

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v4

    :cond_5
    const/high16 v8, 0x3f800000    # 1.0f

    add-float/2addr v3, v8

    invoke-virtual {v7}, Ljava/lang/Float;->floatValue()F

    move-result v7

    add-float/2addr v5, v7

    goto :goto_0

    :cond_6
    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->avg:F

    cmpl-float v0, v0, v2

    if-nez v0, :cond_7

    cmpl-float v0, v3, v1

    if-eqz v0, :cond_7

    div-float/2addr v5, v3

    const/4 v0, 0x2

    invoke-static {v5, v0}, LSw2;->b(FI)F

    move-result v0

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->avg:F

    :cond_7
    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    cmpl-float v0, v0, v2

    if-nez v0, :cond_8

    iput v4, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    :cond_8
    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->max:F

    cmpl-float v0, v0, v2

    if-nez v0, :cond_9

    iput v6, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->max:F

    :cond_9
    :goto_1
    return-void
.end method

.method public getPacketDiscard()D
    .locals 6

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsOutOfOrder:I

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    sub-int v2, v1, v2

    add-int/2addr v2, v0

    int-to-double v2, v2

    const-wide/high16 v4, 0x4059000000000000L    # 100.0

    mul-double/2addr v2, v4

    int-to-double v0, v1

    div-double/2addr v2, v0

    return-wide v2
.end method

.method public getPacketLoss()I
    .locals 3

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    if-eq v2, v1, :cond_1

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    mul-int/lit8 v0, v0, 0x64

    div-int/2addr v0, v2

    rsub-int/lit8 v0, v0, 0x64

    return v0

    :cond_1
    :goto_0
    return v1
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PingResult{min="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->min:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", avg="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->avg:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", max="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->max:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", mdev="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->mdev:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", packetLoss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/PingResult;->getPacketLoss()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "%, packetsTransmitted="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsTransmitted:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", packetsReceived="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->packetsReceived:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", array="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/PingResult;->array:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
