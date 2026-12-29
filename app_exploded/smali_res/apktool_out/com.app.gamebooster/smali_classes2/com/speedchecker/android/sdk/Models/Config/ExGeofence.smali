.class public Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private id:Ljava/lang/String;

.field private lat:D

.field private lon:D

.field private radius:J


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;DDJ)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->id:Ljava/lang/String;

    .line 4
    iput-wide p2, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->lat:D

    .line 5
    iput-wide p4, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->lon:D

    .line 6
    iput-wide p6, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->radius:J

    return-void
.end method


# virtual methods
.method public getId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->id:Ljava/lang/String;

    return-object v0
.end method

.method public getLat()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->lat:D

    return-wide v0
.end method

.method public getLon()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->lon:D

    return-wide v0
.end method

.method public getRadius()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->radius:J

    return-wide v0
.end method

.method public setId(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->id:Ljava/lang/String;

    return-void
.end method

.method public setLat(D)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->lat:D

    return-void
.end method

.method public setLon(D)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->lon:D

    return-void
.end method

.method public setRadius(J)V
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->radius:J

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ExGeofence{id=\'"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->id:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', lat="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->lat:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", lon="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->lon:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", radius="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->radius:J

    const/16 v3, 0x7d

    invoke-static {v0, v1, v2, v3}, LxM;->g(Ljava/lang/StringBuilder;JC)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
