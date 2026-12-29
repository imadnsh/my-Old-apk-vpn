.class public Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public MLUsageFrequency:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "MLUsageFrequency"
    .end annotation
.end field

.field private appIds:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "appIds"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private appSettings:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "appSettings"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Models/Config/AppSettings;",
            ">;"
        }
    .end annotation
.end field

.field private expectedCollectionTimeSec:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "expectedCollectionTimeSec"
    .end annotation
.end field

.field public isEnableActiveIndoorOutdoorDetection:Ljava/lang/Boolean;
    .annotation runtime LJQ1;
        value = "isEnableActiveIndoorOutdoorDetection"
    .end annotation
.end field

.field public isEnablePingModule:Ljava/lang/Boolean;
    .annotation runtime LJQ1;
        value = "isEnablePingModule"
    .end annotation
.end field

.field private maxCollectionTimeSec:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxCollectionTimeSec"
    .end annotation
.end field

.field public maxSendLimitMB:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxSendLimitMB"
    .end annotation
.end field

.field private maxValidLocationTime:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxValidLocationTime"
    .end annotation
.end field

.field private maxWorkerSessionTime:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxWorkerSessionTime"
    .end annotation
.end field

.field private maxWorkerSessionTimeInCharging:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "maxWorkerSessionTimeInCharging"
    .end annotation
.end field

.field public pingCount:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "pingCount"
    .end annotation
.end field

.field public pingHost:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "pingHost"
    .end annotation
.end field

.field public pingTimeout:Ljava/lang/Long;
    .annotation runtime LJQ1;
        value = "pingTimeout"
    .end annotation
.end field

.field private sendThroughputDetailResults:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "sendThroughputDetailResults"
    .end annotation
.end field

.field private throughputPercentLimitForActiveTests:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "throughputPercentLimitForActiveTests"
    .end annotation
.end field

.field private throughputPercentLimitForNonActiveTests:Ljava/lang/Integer;
    .annotation runtime LJQ1;
        value = "throughputPercentLimitForNonActiveTests"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 5

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x1e

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxValidLocationTime:Ljava/lang/Integer;

    const/16 v1, 0x21c

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxWorkerSessionTime:Ljava/lang/Integer;

    const/16 v2, 0x64

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxSendLimitMB:Ljava/lang/Integer;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->isEnablePingModule:Ljava/lang/Boolean;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->isEnableActiveIndoorOutdoorDetection:Ljava/lang/Boolean;

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    invoke-static {v2, v3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->MLUsageFrequency:Ljava/lang/Double;

    const/4 v2, 0x0

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingHost:Ljava/lang/String;

    const-wide/16 v3, 0x0

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    iput-object v3, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingTimeout:Ljava/lang/Long;

    const/4 v3, 0x0

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->pingCount:Ljava/lang/Integer;

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxWorkerSessionTimeInCharging:Ljava/lang/Integer;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appIds:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->throughputPercentLimitForActiveTests:Ljava/lang/Integer;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->throughputPercentLimitForNonActiveTests:Ljava/lang/Integer;

    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->sendThroughputDetailResults:Ljava/lang/Integer;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->expectedCollectionTimeSec:Ljava/lang/Integer;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxCollectionTimeSec:Ljava/lang/Integer;

    iput-object v2, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appSettings:Ljava/util/List;

    return-void
.end method

.method private allowForAppId(Landroid/content/Context;)Z
    .locals 3

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getAppIds()Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getAppIds()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->getAppIds()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v2, :cond_1

    invoke-virtual {v2, p1}, Ljava/lang/String;->contentEquals(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_0
    return v1
.end method


# virtual methods
.method public getActiveLocationTime(Landroid/content/Context;)Ljava/lang/Long;
    .locals 4

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appSettings:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->allowForAppId(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->fusedLocationRequestInterval:Ljava/lang/Long;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    mul-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getAppIds()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appIds:Ljava/util/List;

    return-object v0
.end method

.method public getExpectedCollectionTimeSec(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appSettings:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->allowForAppId(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->expectedCollectionTimeSec:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    return-object v1

    :cond_1
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->expectedCollectionTimeSec:Ljava/lang/Integer;

    if-eqz v0, :cond_2

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->expectedCollectionTimeSec:Ljava/lang/Integer;

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public getGridInterval(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appSettings:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->allowForAppId(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->passiveGridInterval:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    mul-int/lit16 p1, p1, 0x3e8

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getGridSize(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appSettings:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->allowForAppId(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->passiveGridSize:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    return-object v1

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method public getMaxCollectionTimeSec(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appSettings:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->allowForAppId(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->maxCollectionTimeSec:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    return-object v1

    :cond_1
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxCollectionTimeSec:Ljava/lang/Integer;

    if-eqz v0, :cond_2

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxCollectionTimeSec:Ljava/lang/Integer;

    return-object p1

    :cond_2
    const/4 p1, 0x0

    return-object p1
.end method

.method public getMaxValidLocationTime(Landroid/content/Context;)I
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appSettings:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->allowForAppId(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->maxValidLocationTime:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_1
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxValidLocationTime:Ljava/lang/Integer;

    if-eqz v0, :cond_2

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxValidLocationTime:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_2
    const/16 p1, 0x1e

    return p1
.end method

.method public getMaxWorkerSessionTime(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 3

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->appSettings:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;

    invoke-virtual {v1, p1}, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->allowForAppId(Landroid/content/Context;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v1, v1, Lcom/speedchecker/android/sdk/Models/Config/AppSettings;->maxWorkerSessionTime:Ljava/lang/Integer;

    if-eqz v1, :cond_0

    return-object v1

    :cond_1
    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxWorkerSessionTime:Ljava/lang/Integer;

    if-eqz v0, :cond_2

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxWorkerSessionTime:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    goto :goto_0

    :cond_2
    const/16 p1, 0x21c

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

.method public getMaxWorkerSessionTimeInCharging(Landroid/content/Context;)I
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxWorkerSessionTimeInCharging:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->maxWorkerSessionTimeInCharging:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_0
    const/16 p1, 0x21c

    return p1
.end method

.method public getSendThroughputDetailResults(Landroid/content/Context;)I
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->sendThroughputDetailResults:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->sendThroughputDetailResults:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public getThroughputPercentLimitForActiveTests(Landroid/content/Context;)I
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->throughputPercentLimitForActiveTests:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->throughputPercentLimitForActiveTests:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_0
    const/16 p1, 0x1e

    return p1
.end method

.method public getThroughputPercentLimitForNonActiveTests(Landroid/content/Context;)I
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->throughputPercentLimitForNonActiveTests:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->allowForAppId(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PassiveMeasurement;->throughputPercentLimitForNonActiveTests:Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1

    :cond_0
    const/16 p1, 0x1e

    return p1
.end method
