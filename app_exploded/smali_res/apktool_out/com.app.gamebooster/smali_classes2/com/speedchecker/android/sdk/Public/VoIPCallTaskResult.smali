.class public Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private callCompletionSuccessCount:I

.field callResultList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/VoIPCallResult;",
            ">;"
        }
    .end annotation
.end field

.field private callSetupSuccessCount:I

.field private taskCallAttemptCount:I

.field private taskCallDuration:J

.field private taskPayloadType:Lcom/speedchecker/android/sdk/Public/PayloadType;

.field private taskRtpTimeout:J

.field private taskSipTimeout:J


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getAverageCallSetupTime()Ljava/lang/Long;
    .locals 7

    const-wide/16 v0, 0x0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callResultList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    move-object v3, v0

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->getResultState()Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    move-result-object v5

    sget-object v6, Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;->OK:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    if-ne v5, v6, :cond_0

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    invoke-virtual {v4}, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->getCallSetupTime()Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    add-long/2addr v3, v5

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    goto :goto_0

    :cond_1
    if-lez v2, :cond_2

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    int-to-long v2, v2

    div-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    :cond_2
    return-object v0
.end method

.method public getCallCompletionSuccessCount()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callCompletionSuccessCount:I

    return v0
.end method

.method public getCallResultList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/VoIPCallResult;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callResultList:Ljava/util/List;

    return-object v0
.end method

.method public getCallSetupSuccessCount()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callSetupSuccessCount:I

    return v0
.end method

.method public getTaskCallAttemptCount()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskCallAttemptCount:I

    return v0
.end method

.method public getTaskCallDuration()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskCallDuration:J

    return-wide v0
.end method

.method public getTaskPayloadType()Lcom/speedchecker/android/sdk/Public/PayloadType;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskPayloadType:Lcom/speedchecker/android/sdk/Public/PayloadType;

    return-object v0
.end method

.method public getTaskRtpTimeout()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskRtpTimeout:J

    return-wide v0
.end method

.method public getTaskSipTimeout()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskSipTimeout:J

    return-wide v0
.end method

.method public setCallCompletionSuccessCount(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callCompletionSuccessCount:I

    return-void
.end method

.method public setCallResultList(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/VoIPCallResult;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callResultList:Ljava/util/List;

    return-void
.end method

.method public setCallSetupSuccessCount(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callSetupSuccessCount:I

    return-void
.end method

.method public setTaskCallAttemptCount(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskCallAttemptCount:I

    return-void
.end method

.method public setTaskCallDuration(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskCallDuration:J

    return-void
.end method

.method public setTaskPayloadType(Lcom/speedchecker/android/sdk/Public/PayloadType;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskPayloadType:Lcom/speedchecker/android/sdk/Public/PayloadType;

    return-void
.end method

.method public setTaskRtpTimeout(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskRtpTimeout:J

    return-void
.end method

.method public setTaskSipTimeout(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskSipTimeout:J

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "VoIPCallTaskResult{taskCallAttemptCount="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskCallAttemptCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", taskCallDuration="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskCallDuration:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", taskRtpTimeout="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskRtpTimeout:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", taskSipTimeout="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskSipTimeout:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", taskPayloadType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->taskPayloadType:Lcom/speedchecker/android/sdk/Public/PayloadType;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", callCompletionSuccessCount="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callCompletionSuccessCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", callSetupSuccessCount="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callSetupSuccessCount:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", callResultList="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->callResultList:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", callAverageSetupTime="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/VoIPCallTaskResult;->getAverageCallSetupTime()Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
