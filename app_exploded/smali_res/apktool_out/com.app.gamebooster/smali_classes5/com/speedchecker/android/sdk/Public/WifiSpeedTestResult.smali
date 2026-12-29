.class public Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private RSSISamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private frequency:I

.field private linkSpeed:D

.field private linkSpeedSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private pingToRouterSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private procWifiSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private routerLatency:I

.field private signalLevelSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private signalStrength:I

.field private speed:D

.field private transferredMb:D

.field private wifiSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(IIIDDDLjava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;Ljava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(IIIDDD",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p2, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->frequency:I

    iput p3, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->signalStrength:I

    iput-wide p4, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->speed:D

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->routerLatency:I

    iput-wide p6, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->linkSpeed:D

    iput-wide p8, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->transferredMb:D

    iput-object p10, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->wifiSamples:Ljava/util/ArrayList;

    iput-object p11, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->procWifiSamples:Ljava/util/ArrayList;

    iput-object p12, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->linkSpeedSamples:Ljava/util/ArrayList;

    iput-object p13, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->pingToRouterSamples:Ljava/util/ArrayList;

    iput-object p14, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->RSSISamples:Ljava/util/ArrayList;

    iput-object p15, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->signalLevelSamples:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public getFrequency()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->frequency:I

    return v0
.end method

.method public getLinkSpeed()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->linkSpeed:D

    return-wide v0
.end method

.method public getLinkSpeedSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->linkSpeedSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getPingToRouterSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->pingToRouterSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getProcWifiSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->procWifiSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getRSSISamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->RSSISamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getRouterLatency()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->routerLatency:I

    return v0
.end method

.method public getSignalLevelSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->signalLevelSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getSignalStrength()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->signalStrength:I

    return v0
.end method

.method public getSpeed()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->speed:D

    return-wide v0
.end method

.method public getTransferredMb()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->transferredMb:D

    return-wide v0
.end method

.method public getWifiSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->wifiSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public setFrequency(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->frequency:I

    return-void
.end method

.method public setLinkSpeed(D)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->linkSpeed:D

    return-void
.end method

.method public setRouterLatency(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->routerLatency:I

    return-void
.end method

.method public setSignalStrength(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->signalStrength:I

    return-void
.end method

.method public setSpeed(D)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->speed:D

    return-void
.end method

.method public setTransferredMb(D)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->transferredMb:D

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "WifiSpeedTestResult{frequency="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->frequency:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", signalStrength="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->signalStrength:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", routerLatency="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->routerLatency:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", speed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->speed:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", linkSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->linkSpeed:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", transferredMb="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->transferredMb:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", wifiSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->wifiSamples:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", procWifiSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->procWifiSamples:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->toArray()[Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", linkSpeedSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->linkSpeedSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", pingToRouterSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->pingToRouterSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", RSSISamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->RSSISamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", signalLevelSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/WifiSpeedTestResult;->signalLevelSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
