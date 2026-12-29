.class public Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;
.super Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;
.source "SourceFile"


# instance fields
.field private gridIndex:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;Ljava/lang/String;)V
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->getLat()D

    move-result-wide v2

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->getLon()D

    move-result-wide v4

    invoke-virtual {p1}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;->getRadius()J

    move-result-wide v6

    move-object v0, p0

    invoke-direct/range {v0 .. v7}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;-><init>(Ljava/lang/String;DDJ)V

    .line 2
    iput-object p2, v0, Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;->gridIndex:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;DDJLjava/lang/String;)V
    .locals 0

    .line 3
    invoke-direct/range {p0 .. p7}, Lcom/speedchecker/android/sdk/Models/Config/ExGeofence;-><init>(Ljava/lang/String;DDJ)V

    move-object p1, p0

    .line 4
    iput-object p8, p1, Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;->gridIndex:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getGridIndex()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;->gridIndex:Ljava/lang/String;

    return-object v0
.end method

.method public setGridIndex(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/Config/GridExGeofence;->gridIndex:Ljava/lang/String;

    return-void
.end method
