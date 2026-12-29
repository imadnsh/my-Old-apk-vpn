.class public Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private downloadURL:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "DownloadURL"
    .end annotation
.end field

.field private nOID:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "NOID"
    .end annotation
.end field

.field private pingHostname:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "PingHostname"
    .end annotation
.end field

.field private uploadURL:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "UploadURL"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "default"

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->nOID:Ljava/lang/String;

    const-string v0, ""

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->pingHostname:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getDownloadURL()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->downloadURL:Ljava/lang/String;

    return-object v0
.end method

.method public getNOID()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->nOID:Ljava/lang/String;

    return-object v0
.end method

.method public getPingHostname()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->pingHostname:Ljava/lang/String;

    return-object v0
.end method

.method public getUploadURL()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->uploadURL:Ljava/lang/String;

    return-object v0
.end method

.method public setDownloadURL(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->downloadURL:Ljava/lang/String;

    return-void
.end method

.method public setNOID(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->nOID:Ljava/lang/String;

    return-void
.end method

.method public setPingHostname(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->pingHostname:Ljava/lang/String;

    return-void
.end method

.method public setUploadURL(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Probe/ServerSpeedTestCmd;->uploadURL:Ljava/lang/String;

    return-void
.end method
