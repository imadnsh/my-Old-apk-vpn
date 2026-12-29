.class public final Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private additionalThreadsCount:I

.field private connectionTimeoutMs:I

.field private downloadSampleTimeMs:I

.field private downloadThreadsCount:I

.field private downloadTimeMs:I

.field private downloadValidSlidingWindowTimeMs:I

.field private isValidSlidingWindow:Z

.field private pingProtocol:I

.field private sendResultsToSpeedChecker:Z

.field private speedLimitForAdditionalThreadsMbps:I

.field private speedTestType:I

.field private uploadSampleTimeMs:I

.field private uploadThreadsCount:I

.field private uploadTimeMs:I

.field private uploadValidSlidingWindowTimeMs:I


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2710

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadTimeMs:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadTimeMs:I

    const/4 v1, 0x3

    iput v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadThreadsCount:I

    iput v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadThreadsCount:I

    const/16 v1, 0x64

    iput v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadSampleTimeMs:I

    iput v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadSampleTimeMs:I

    const/16 v1, 0x5a

    iput v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedLimitForAdditionalThreadsMbps:I

    const/16 v1, 0xa

    iput v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->additionalThreadsCount:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->connectionTimeoutMs:I

    const/4 v1, 0x0

    iput v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedTestType:I

    iput v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->pingProtocol:I

    iput-boolean v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow:Z

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadValidSlidingWindowTimeMs:I

    iput v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadValidSlidingWindowTimeMs:I

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->sendResultsToSpeedChecker:Z

    return-void
.end method


# virtual methods
.method public getAdditionalThreadsCount()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->additionalThreadsCount:I

    return v0
.end method

.method public getConnectionTimeoutMs()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->connectionTimeoutMs:I

    return v0
.end method

.method public getDownloadSampleTimeMs()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadSampleTimeMs:I

    return v0
.end method

.method public getDownloadThreadsCount()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadThreadsCount:I

    return v0
.end method

.method public getDownloadTimeMs()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadTimeMs:I

    return v0
.end method

.method public getDownloadValidSlidingWindowTimeMs()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadValidSlidingWindowTimeMs:I

    return v0
.end method

.method public getJsonObject()Lorg/json/JSONObject;
    .locals 3

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v1, "DownloadTimeMs"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadTimeMs:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "UploadTimeMs"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadTimeMs:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "ConnectionTimeoutMs"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->connectionTimeoutMs:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "DownloadThreadsCount"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadThreadsCount:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "UploadThreadsCount"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadThreadsCount:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "DownloadSampleTimeMs"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadSampleTimeMs:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "UploadSampleTimeMs"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadSampleTimeMs:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "SpeedLimitForAdditionalThreadsMbps"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedLimitForAdditionalThreadsMbps:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "AdditionalThreadsCount"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->additionalThreadsCount:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "IsValidSlidingWindow"

    iget-boolean v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow:Z

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v1, "DownloadValidSlidingWindowTimeMs"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadValidSlidingWindowTimeMs:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "UploadValidSlidingWindowTimeMs"

    iget v2, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadValidSlidingWindowTimeMs:I

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public getPingProtocol()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->pingProtocol:I

    return v0
.end method

.method public getSpeedLimitForAdditionalThreadsMbps()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedLimitForAdditionalThreadsMbps:I

    return v0
.end method

.method public getSpeedTestType()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedTestType:I

    return v0
.end method

.method public getUploadSampleTimeMs()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadSampleTimeMs:I

    return v0
.end method

.method public getUploadThreadsCount()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadThreadsCount:I

    return v0
.end method

.method public getUploadTimeMs()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadTimeMs:I

    return v0
.end method

.method public getUploadValidSlidingWindowTimeMs()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadValidSlidingWindowTimeMs:I

    return v0
.end method

.method public isSendResultsToSpeedChecker()Z
    .locals 1

    iget-boolean v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->sendResultsToSpeedChecker:Z

    return v0
.end method

.method public isValidSlidingWindow()Z
    .locals 1

    iget-boolean v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow:Z

    return v0
.end method

.method public setAdditionalThreadsCount(I)V
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->additionalThreadsCount:I

    return-void
.end method

.method public setConnectionTimeoutMs(I)V
    .locals 1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->connectionTimeoutMs:I

    return-void
.end method

.method public setDownloadSampleTimeMs(I)V
    .locals 1

    const/16 v0, 0xa

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadSampleTimeMs:I

    return-void
.end method

.method public setDownloadThreadsCount(I)V
    .locals 1

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadThreadsCount:I

    return-void
.end method

.method public setDownloadTimeMs(I)V
    .locals 1

    const/16 v0, 0x3e8

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadTimeMs:I

    return-void
.end method

.method public setPingProtocol(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->pingProtocol:I

    return-void
.end method

.method public setSendResultsToSpeedChecker(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->sendResultsToSpeedChecker:Z

    return-void
.end method

.method public setSlidingWindow(II)V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow:Z

    const/16 v0, 0x3e8

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadValidSlidingWindowTimeMs:I

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadValidSlidingWindowTimeMs:I

    return-void
.end method

.method public setSpeedLimitForAdditionalThreadsMbps(I)V
    .locals 1

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedLimitForAdditionalThreadsMbps:I

    return-void
.end method

.method public setSpeedTestType(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedTestType:I

    return-void
.end method

.method public setUploadSampleTimeMs(I)V
    .locals 1

    const/16 v0, 0xa

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadSampleTimeMs:I

    return-void
.end method

.method public setUploadThreadsCount(I)V
    .locals 1

    const/4 v0, 0x1

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadThreadsCount:I

    return-void
.end method

.method public setUploadTimeMs(I)V
    .locals 1

    const/16 v0, 0x3e8

    invoke-static {p1, v0}, Ljava/lang/Math;->max(II)I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadTimeMs:I

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SpeedTestOptions{downloadTimeMs="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadTimeMs:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", uploadTimeMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadTimeMs:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", downloadThreadsCount="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadThreadsCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", uploadThreadsCount="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadThreadsCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", downloadSampleTimeMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadSampleTimeMs:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", uploadSampleTimeMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadSampleTimeMs:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", speedLimitForAdditionalThreadsMbps="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedLimitForAdditionalThreadsMbps:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", additionalThreadsCount="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->additionalThreadsCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", isValidSlidingWindow="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->isValidSlidingWindow:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", downloadValidSlidingWindowTimeMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->downloadValidSlidingWindowTimeMs:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", uploadValidSlidingWindowTimeMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->uploadValidSlidingWindowTimeMs:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", connectionTimeoutMs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->connectionTimeoutMs:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", uploadTestType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;->speedTestType:I

    const/16 v2, 0x7d

    invoke-static {v0, v1, v2}, Lvk;->o(Ljava/lang/StringBuilder;IC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
