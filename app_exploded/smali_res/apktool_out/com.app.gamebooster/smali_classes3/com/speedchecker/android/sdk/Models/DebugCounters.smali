.class public Lcom/speedchecker/android/sdk/Models/DebugCounters;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/Models/DebugCounters$Counter;
    }
.end annotation


# instance fields
.field dbClearLogC:J

.field dbClearLogPM:J

.field dbClearLogS:J

.field dbLogC:J

.field dbLogPM:J

.field dbLogS:J

.field sentLogC:J

.field sentLogPM:J

.field sentLogS:J


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public getDbClearLogC()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogC:J

    return-wide v0
.end method

.method public getDbClearLogPM()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogPM:J

    return-wide v0
.end method

.method public getDbClearLogS()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogS:J

    return-wide v0
.end method

.method public getDbLogC()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogC:J

    return-wide v0
.end method

.method public getDbLogPM()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogPM:J

    return-wide v0
.end method

.method public getDbLogS()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogS:J

    return-wide v0
.end method

.method public getSentLogC()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogC:J

    return-wide v0
.end method

.method public getSentLogPM()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogPM:J

    return-wide v0
.end method

.method public getSentLogS()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogS:J

    return-wide v0
.end method

.method public objDb2params()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogS:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "-"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogC:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogPM:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public objDbClear2params()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogS:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "-"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogC:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogPM:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public objSent2params()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogS:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "-"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v2, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogC:J

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogPM:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public setDbClearLogC(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogC:J

    return-void
.end method

.method public setDbClearLogPM(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogPM:J

    return-void
.end method

.method public setDbClearLogS(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogS:J

    return-void
.end method

.method public setDbLogC(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogC:J

    return-void
.end method

.method public setDbLogPM(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogPM:J

    return-void
.end method

.method public setDbLogS(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogS:J

    return-void
.end method

.method public setSentLogC(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogC:J

    return-void
.end method

.method public setSentLogPM(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogPM:J

    return-void
.end method

.method public setSentLogS(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogS:J

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DebugCounters{dbLogPM="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogPM:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", dbLogC="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogC:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", dbLogS="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbLogS:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", sentLogPM="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogPM:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", sentLogC="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogC:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", sentLogS="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->sentLogS:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", dbClearLogPM="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogPM:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", dbClearLogC="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogC:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", dbClearLogS="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/DebugCounters;->dbClearLogS:J

    const/16 v3, 0x7d

    invoke-static {v0, v1, v2, v3}, LxM;->g(Ljava/lang/StringBuilder;JC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
