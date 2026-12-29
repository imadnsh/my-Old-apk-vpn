.class public Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private connectTimeout:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "\u0421onnectTimeout"
    .end annotation
.end field

.field private downloadThreads:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "DownloadThreads"
    .end annotation
.end field

.field private downloadTime:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "DownloadTime"
    .end annotation
.end field

.field private pingCount:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "PingCount"
    .end annotation
.end field

.field private sampleInterval:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "SampleInterval"
    .end annotation
.end field

.field private simServers:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "SimServers"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;",
            ">;"
        }
    .end annotation
.end field

.field private uploadThreads:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "UploadThreads"
    .end annotation
.end field

.field private uploadTime:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "UploadTime"
    .end annotation
.end field

.field private useDynamicThreads:Ljava/lang/Boolean;
    .annotation runtime LJQ1;
        value = "DynamicThreads"
    .end annotation
.end field

.field private useRoaming:Ljava/lang/Boolean;
    .annotation runtime LJQ1;
        value = "UseRoaming"
    .end annotation
.end field

.field private wifiServers:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "WifiServers"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->simServers:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->wifiServers:Ljava/util/List;

    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->useRoaming:Ljava/lang/Boolean;

    const/4 v0, 0x3

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->pingCount:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->downloadThreads:Ljava/lang/Integer;

    const/16 v1, 0x9c4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->downloadTime:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->uploadThreads:Ljava/lang/Integer;

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->uploadTime:Ljava/lang/Integer;

    const/16 v0, 0x2710

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->connectTimeout:Ljava/lang/Integer;

    const/16 v0, 0x64

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->sampleInterval:Ljava/lang/Integer;

    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->useDynamicThreads:Ljava/lang/Boolean;

    return-void
.end method


# virtual methods
.method public getConnectTimeout()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->connectTimeout:Ljava/lang/Integer;

    return-object v0
.end method

.method public getDownloadThreads()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->downloadThreads:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x3

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getDownloadTime()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->downloadTime:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_0
    const/16 v0, 0x9c4

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getPingCount()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->pingCount:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x3

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getSampleInterval()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->sampleInterval:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_0
    const/16 v0, 0x64

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getSimServers()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->simServers:Ljava/util/List;

    return-object v0
.end method

.method public getUploadThreads()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->uploadThreads:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x3

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getUploadTime()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->uploadTime:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    goto :goto_0

    :cond_0
    const/16 v0, 0x9c4

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method

.method public getUseDynamicThreads()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->useDynamicThreads:Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public getUseRoaming()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->useRoaming:Ljava/lang/Boolean;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    return-object v0
.end method

.method public getWifiServers()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->wifiServers:Ljava/util/List;

    return-object v0
.end method

.method public setConnectTimeout(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->connectTimeout:Ljava/lang/Integer;

    return-void
.end method

.method public setDownloadThreads(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->downloadThreads:Ljava/lang/Integer;

    return-void
.end method

.method public setDownloadTime(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->downloadTime:Ljava/lang/Integer;

    return-void
.end method

.method public setPingCount(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->pingCount:Ljava/lang/Integer;

    return-void
.end method

.method public setSampleInterval(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->sampleInterval:Ljava/lang/Integer;

    return-void
.end method

.method public setSimServers(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->simServers:Ljava/util/List;

    return-void
.end method

.method public setUploadThreads(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->uploadThreads:Ljava/lang/Integer;

    return-void
.end method

.method public setUploadTime(Ljava/lang/Integer;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->uploadTime:Ljava/lang/Integer;

    return-void
.end method

.method public setUseRoaming(Ljava/lang/Boolean;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->useRoaming:Ljava/lang/Boolean;

    return-void
.end method

.method public setWifiServers(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/SpeedTestCmd;->wifiServers:Ljava/util/List;

    return-void
.end method
