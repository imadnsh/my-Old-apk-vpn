.class public Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field AR_activityType:Ljava/lang/Integer;

.field AR_elapsedRealTimeNanos:Ljava/lang/Long;

.field AR_transitionType:Ljava/lang/Integer;

.field cellMaxRSRP:Ljava/lang/Integer;

.field cellMaxRSSI:Ljava/lang/Integer;

.field cellRegRSRP:Ljava/lang/Integer;

.field cellRegRSSI:Ljava/lang/Integer;

.field gpsAccuracy:Ljava/lang/Float;

.field gpsProvider:Ljava/lang/String;

.field isCharging:Ljava/lang/Boolean;

.field isWifi5Ghz:Ljava/lang/Boolean;

.field isWifiConnected:Ljava/lang/Boolean;

.field speed:Ljava/lang/Float;

.field speedAccuracyMetersPerSecond:Ljava/lang/Float;

.field timestamp:Ljava/lang/Long;

.field wifiFrequency:Ljava/lang/Integer;

.field wifiSignal:Ljava/lang/Integer;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->speedAccuracyMetersPerSecond:Ljava/lang/Float;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->speed:Ljava/lang/Float;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->wifiSignal:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellRegRSSI:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellMaxRSSI:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellRegRSRP:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellMaxRSRP:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->gpsProvider:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->gpsAccuracy:Ljava/lang/Float;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->wifiFrequency:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isCharging:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isWifiConnected:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isWifi5Ghz:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->timestamp:Ljava/lang/Long;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_activityType:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_transitionType:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_elapsedRealTimeNanos:Ljava/lang/Long;

    return-void
.end method


# virtual methods
.method public getAR_activityType()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_activityType:Ljava/lang/Integer;

    return-object v0
.end method

.method public getAR_elapsedRealTimeNanos()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_elapsedRealTimeNanos:Ljava/lang/Long;

    return-object v0
.end method

.method public getAR_transitionType()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_transitionType:Ljava/lang/Integer;

    return-object v0
.end method

.method public getCellMaxRSRP()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellMaxRSRP:Ljava/lang/Integer;

    return-object v0
.end method

.method public getCellMaxRSSI()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellMaxRSSI:Ljava/lang/Integer;

    return-object v0
.end method

.method public getCellRegRSRP()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellRegRSRP:Ljava/lang/Integer;

    return-object v0
.end method

.method public getCellRegRSSI()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellRegRSSI:Ljava/lang/Integer;

    return-object v0
.end method

.method public getCharging()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isCharging:Ljava/lang/Boolean;

    return-object v0
.end method

.method public getGpsAccuracy()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->gpsAccuracy:Ljava/lang/Float;

    return-object v0
.end method

.method public getGpsProvider()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->gpsProvider:Ljava/lang/String;

    return-object v0
.end method

.method public getSpeed()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->speed:Ljava/lang/Float;

    return-object v0
.end method

.method public getSpeedAccuracyMetersPerSecond()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->speedAccuracyMetersPerSecond:Ljava/lang/Float;

    return-object v0
.end method

.method public getTimestamp()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->timestamp:Ljava/lang/Long;

    return-object v0
.end method

.method public getWifi5Ghz()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isWifi5Ghz:Ljava/lang/Boolean;

    return-object v0
.end method

.method public getWifiConnected()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isWifiConnected:Ljava/lang/Boolean;

    return-object v0
.end method

.method public getWifiFrequency()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->wifiFrequency:Ljava/lang/Integer;

    return-object v0
.end method

.method public getWifiSignal()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->wifiSignal:Ljava/lang/Integer;

    return-object v0
.end method

.method public setAR_activityType(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_activityType:Ljava/lang/Integer;

    return-void
.end method

.method public setAR_elapsedRealTimeNanos(Ljava/lang/Long;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_elapsedRealTimeNanos:Ljava/lang/Long;

    return-void
.end method

.method public setAR_transitionType(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_transitionType:Ljava/lang/Integer;

    return-void
.end method

.method public setCellMaxRSRP(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellMaxRSRP:Ljava/lang/Integer;

    return-void
.end method

.method public setCellMaxRSSI(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellMaxRSSI:Ljava/lang/Integer;

    return-void
.end method

.method public setCellRegRSRP(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellRegRSRP:Ljava/lang/Integer;

    return-void
.end method

.method public setCellRegRSSI(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellRegRSSI:Ljava/lang/Integer;

    return-void
.end method

.method public setCharging(Ljava/lang/Boolean;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isCharging:Ljava/lang/Boolean;

    return-void
.end method

.method public setGpsAccuracy(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->gpsAccuracy:Ljava/lang/Float;

    return-void
.end method

.method public setGpsProvider(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->gpsProvider:Ljava/lang/String;

    return-void
.end method

.method public setSpeed(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->speed:Ljava/lang/Float;

    return-void
.end method

.method public setSpeedAccuracyMetersPerSecond(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->speedAccuracyMetersPerSecond:Ljava/lang/Float;

    return-void
.end method

.method public setTimestamp(Ljava/lang/Long;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->timestamp:Ljava/lang/Long;

    return-void
.end method

.method public setWifi5Ghz(Ljava/lang/Boolean;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isWifi5Ghz:Ljava/lang/Boolean;

    return-void
.end method

.method public setWifiConnected(Ljava/lang/Boolean;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isWifiConnected:Ljava/lang/Boolean;

    return-void
.end method

.method public setWifiFrequency(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->wifiFrequency:Ljava/lang/Integer;

    return-void
.end method

.method public setWifiSignal(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->wifiSignal:Ljava/lang/Integer;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "IndoorOutdoor{speedAccuracyMetersPerSecond="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->speedAccuracyMetersPerSecond:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", speed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->speed:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", wifiSignal="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->wifiSignal:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", cellRegRSSI="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellRegRSSI:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", cellMaxRSSI="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellMaxRSSI:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", cellRegRSRP="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellRegRSRP:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", cellMaxRSRP="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->cellMaxRSRP:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", gpsProvider=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->gpsProvider:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', gpsAccuracy="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->gpsAccuracy:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", wifiFrequency="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->wifiFrequency:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isCharging="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isCharging:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isWifiConnected="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isWifiConnected:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isWifi5Ghz="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->isWifi5Ghz:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", timestamp="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->timestamp:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", AR_activityType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_activityType:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", AR_transitionType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_transitionType:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", AR_elapsedRealTimeNanos="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/IndoorOutdoor;->AR_elapsedRealTimeNanos:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
