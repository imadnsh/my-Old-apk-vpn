.class public Lcom/speedchecker/android/sdk/Models/Config/PingTestPerApp;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private appId:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "appId"
    .end annotation
.end field

.field private intervalSeconds:Ljava/lang/Long;
    .annotation runtime LJQ1;
        value = "intervalSeconds"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x1e

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PingTestPerApp;->intervalSeconds:Ljava/lang/Long;

    return-void
.end method


# virtual methods
.method public getAppId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PingTestPerApp;->appId:Ljava/lang/String;

    return-object v0
.end method

.method public getIntervalSeconds()Ljava/lang/Long;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/PingTestPerApp;->intervalSeconds:Ljava/lang/Long;

    return-object v0
.end method

.method public setAppId(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PingTestPerApp;->appId:Ljava/lang/String;

    return-void
.end method

.method public setIntervalSeconds(Ljava/lang/Long;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/PingTestPerApp;->intervalSeconds:Ljava/lang/Long;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PingTestPerApp{appId=\'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/PingTestPerApp;->appId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', intervalSeconds="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/PingTestPerApp;->intervalSeconds:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
