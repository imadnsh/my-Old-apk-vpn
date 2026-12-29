.class public Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private gridIndex:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "gInd"
    .end annotation
.end field

.field private idCommand:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "idC"
    .end annotation
.end field

.field private idJob:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "idJ"
    .end annotation
.end field

.field private timestamp:J
    .annotation runtime LJQ1;
        value = "t"
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->idJob:Ljava/lang/String;

    .line 4
    iput-object p2, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->gridIndex:Ljava/lang/String;

    .line 5
    iput-object p3, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->idCommand:Ljava/lang/String;

    .line 6
    iput-wide p4, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->timestamp:J

    return-void
.end method


# virtual methods
.method public getGridIndex()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->gridIndex:Ljava/lang/String;

    return-object v0
.end method

.method public getIdCommand()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->idCommand:Ljava/lang/String;

    return-object v0
.end method

.method public getIdJob()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->idJob:Ljava/lang/String;

    return-object v0
.end method

.method public getTimestamp()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->timestamp:J

    return-wide v0
.end method

.method public setGridIndex(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->gridIndex:Ljava/lang/String;

    return-void
.end method

.method public setIdCommand(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->idCommand:Ljava/lang/String;

    return-void
.end method

.method public setIdJob(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->idJob:Ljava/lang/String;

    return-void
.end method

.method public setTimestamp(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->timestamp:J

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "GeofenceTestAction{idJob=\'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->idJob:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', gridIndex=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->gridIndex:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', idCommand=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->idCommand:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', timestamp="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/GeofenceTestAction;->timestamp:J

    const/16 v3, 0x7d

    invoke-static {v0, v1, v2, v3}, LxM;->g(Ljava/lang/StringBuilder;JC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
