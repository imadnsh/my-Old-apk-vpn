.class public Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field cellInfoList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;",
            ">;"
        }
    .end annotation
.end field

.field lastBitrate:Ljava/lang/String;

.field rebufferRate:I

.field speed:F

.field startTime:J


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->parse(Ljava/lang/String;)V

    return-void
.end method

.method private parse(Ljava/lang/String;)V
    .locals 7

    const-string v0, "\\|"

    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_0
    if-ge v2, v0, :cond_4

    aget-object v3, p1, v2

    const-string v4, "="

    invoke-virtual {v3, v4}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v3

    aget-object v4, v3, v1

    const-string v5, "startTime"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_0

    aget-object v3, v3, v6

    invoke-static {v3}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v3

    iput-wide v3, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->startTime:J

    goto :goto_1

    :cond_0
    const-string v5, "rebufferRate"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_1

    aget-object v3, v3, v6

    invoke-static {v3}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v3

    iput v3, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->rebufferRate:I

    goto :goto_1

    :cond_1
    const-string v5, "speed"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_2

    aget-object v3, v3, v6

    invoke-static {v3}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v3

    iput v3, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->speed:F

    const/4 v4, 0x2

    invoke-static {v3, v4}, LSw2;->b(FI)F

    move-result v3

    iput v3, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->speed:F

    goto :goto_1

    :cond_2
    const-string v5, "lastBitrate"

    invoke-virtual {v4, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_3

    aget-object v3, v3, v6

    iput-object v3, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->lastBitrate:Ljava/lang/String;

    :cond_3
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    return-void
.end method


# virtual methods
.method public getCellInfoList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->cellInfoList:Ljava/util/List;

    return-object v0
.end method

.method public getLastBitrate()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->lastBitrate:Ljava/lang/String;

    return-object v0
.end method

.method public getRebufferRate()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->rebufferRate:I

    return v0
.end method

.method public getSpeed()F
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->speed:F

    return v0
.end method

.method public getStartTime()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->startTime:J

    return-wide v0
.end method

.method public setCellInfoList(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->cellInfoList:Ljava/util/List;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "YouTubeTestResult{startTime="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->startTime:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", rebufferRate="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->rebufferRate:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", speed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->speed:F

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    const-string v1, ", lastBitrate=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->lastBitrate:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', cellInfoList="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/YouTubeTestResult;->cellInfoList:Ljava/util/List;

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
