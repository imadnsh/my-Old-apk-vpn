.class public Lcom/speedchecker/android/sdk/Models/Config/Settings;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private debug:Lcom/speedchecker/android/sdk/Models/Config/Debug;
    .annotation runtime LJQ1;
        value = "debug"
    .end annotation
.end field

.field private foregroundModeInterval:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "foregroundModeInterval"
    .end annotation
.end field

.field private general:Lcom/speedchecker/android/sdk/Models/Config/General;
    .annotation runtime LJQ1;
        value = "general"
    .end annotation
.end field

.field private getServers:Lcom/speedchecker/android/sdk/Models/Config/GetServers;
    .annotation runtime LJQ1;
        value = "getServers"
    .end annotation
.end field

.field private locationHelper:Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;
    .annotation runtime LJQ1;
        value = "locationHelper"
    .end annotation
.end field

.field private passiveMeasurement:Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;
    .annotation runtime LJQ1;
        value = "passiveMeasurement"
    .end annotation
.end field

.field private sendingResults:Lcom/speedchecker/android/sdk/Models/Config/SendingResults;
    .annotation runtime LJQ1;
        value = "sendingResults"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->passiveMeasurement:Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getServers:Lcom/speedchecker/android/sdk/Models/Config/GetServers;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->locationHelper:Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->sendingResults:Lcom/speedchecker/android/sdk/Models/Config/SendingResults;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->debug:Lcom/speedchecker/android/sdk/Models/Config/Debug;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->foregroundModeInterval:Ljava/lang/Integer;

    return-void
.end method


# virtual methods
.method public getDebug()Lcom/speedchecker/android/sdk/Models/Config/Debug;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->debug:Lcom/speedchecker/android/sdk/Models/Config/Debug;

    return-object v0
.end method

.method public getForegroundModeInterval()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->foregroundModeInterval:Ljava/lang/Integer;

    return-object v0
.end method

.method public getGeneral()Lcom/speedchecker/android/sdk/Models/Config/General;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->general:Lcom/speedchecker/android/sdk/Models/Config/General;

    return-object v0
.end method

.method public getGetServers()Lcom/speedchecker/android/sdk/Models/Config/GetServers;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getServers:Lcom/speedchecker/android/sdk/Models/Config/GetServers;

    return-object v0
.end method

.method public getLocationHelper()Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->locationHelper:Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;

    return-object v0
.end method

.method public getPassiveMeasurement()Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->passiveMeasurement:Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    return-object v0
.end method

.method public getSendingResults()Lcom/speedchecker/android/sdk/Models/Config/SendingResults;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->sendingResults:Lcom/speedchecker/android/sdk/Models/Config/SendingResults;

    return-object v0
.end method

.method public setDebug(Lcom/speedchecker/android/sdk/Models/Config/Debug;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->debug:Lcom/speedchecker/android/sdk/Models/Config/Debug;

    return-void
.end method

.method public setForegroundModeInterval(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->foregroundModeInterval:Ljava/lang/Integer;

    return-void
.end method

.method public setGeneral(Lcom/speedchecker/android/sdk/Models/Config/General;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->general:Lcom/speedchecker/android/sdk/Models/Config/General;

    return-void
.end method

.method public setGetServers(Lcom/speedchecker/android/sdk/Models/Config/GetServers;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getServers:Lcom/speedchecker/android/sdk/Models/Config/GetServers;

    return-void
.end method

.method public setLocationHelper(Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->locationHelper:Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;

    return-void
.end method

.method public setPassiveMeasurement(Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->passiveMeasurement:Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    return-void
.end method

.method public setSendingResults(Lcom/speedchecker/android/sdk/Models/Config/SendingResults;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->sendingResults:Lcom/speedchecker/android/sdk/Models/Config/SendingResults;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Settings{passiveMeasurement="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->passiveMeasurement:Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", getServers="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->getServers:Lcom/speedchecker/android/sdk/Models/Config/GetServers;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", locationHelper="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->locationHelper:Lcom/speedchecker/android/sdk/Models/Config/LocationHelper;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", sendingResults="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->sendingResults:Lcom/speedchecker/android/sdk/Models/Config/SendingResults;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", foregroundModeInterval="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->foregroundModeInterval:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", debug="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/Settings;->debug:Lcom/speedchecker/android/sdk/Models/Config/Debug;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
