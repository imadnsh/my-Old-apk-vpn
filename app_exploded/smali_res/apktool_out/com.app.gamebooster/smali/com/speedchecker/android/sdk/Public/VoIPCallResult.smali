.class public Lcom/speedchecker/android/sdk/Public/VoIPCallResult;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;
    }
.end annotation


# instance fields
.field private callSetupTime:Ljava/lang/Long;

.field private downloadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

.field private errorMessages:Ljava/lang/String;

.field private id:I

.field private resultState:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

.field private uploadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->errorMessages:Ljava/lang/String;

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->uploadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->downloadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

    return-void
.end method


# virtual methods
.method public appendErrorMessages(Ljava/lang/String;)V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->errorMessages:Ljava/lang/String;

    invoke-static {v1, p1, v0}, LLz;->l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->errorMessages:Ljava/lang/String;

    return-void
.end method

.method public getCallSetupTime()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->callSetupTime:Ljava/lang/Long;

    return-object v0
.end method

.method public getDownloadRtpResult()Lcom/speedchecker/android/sdk/Public/RtpResult;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->downloadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

    return-object v0
.end method

.method public getErrorMessages()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->errorMessages:Ljava/lang/String;

    return-object v0
.end method

.method public getId()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->id:I

    return v0
.end method

.method public getResultState()Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->resultState:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    return-object v0
.end method

.method public getUploadRtpResult()Lcom/speedchecker/android/sdk/Public/RtpResult;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->uploadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

    return-object v0
.end method

.method public setCallSetupTime(Ljava/lang/Long;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->callSetupTime:Ljava/lang/Long;

    return-void
.end method

.method public setDownloadRtpResult(Lcom/speedchecker/android/sdk/Public/RtpResult;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->downloadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

    return-void
.end method

.method public setErrorMessages(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->errorMessages:Ljava/lang/String;

    return-void
.end method

.method public setId(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->id:I

    return-void
.end method

.method public setResultState(Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->resultState:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    return-void
.end method

.method public setUploadRtpResult(Lcom/speedchecker/android/sdk/Public/RtpResult;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->uploadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "VoIPCallResult{id="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->id:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", resultState="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->resultState:Lcom/speedchecker/android/sdk/Public/VoIPCallResult$VoIPCallResultState;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", downloadRtpResult="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->downloadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Public/RtpResult;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", uploadRtpResult="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->uploadRtpResult:Lcom/speedchecker/android/sdk/Public/RtpResult;

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Public/RtpResult;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", errorMessages=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->errorMessages:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', callSetupTime=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/VoIPCallResult;->callSetupTime:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "\'}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
