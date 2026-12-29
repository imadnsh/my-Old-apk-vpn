.class public Lcom/speedchecker/android/sdk/Public/SimpleLocation;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private acc:Ljava/lang/Float;

.field private alt:Ljava/lang/Double;

.field private lat:Ljava/lang/Double;

.field private lon:Ljava/lang/Double;

.field private provider:Ljava/lang/String;

.field private speed:Ljava/lang/Float;

.field private time:Ljava/lang/Long;


# direct methods
.method public constructor <init>(DDFLjava/lang/String;JFD)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->lat:Ljava/lang/Double;

    invoke-static {p3, p4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->lon:Ljava/lang/Double;

    invoke-static {p5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->acc:Ljava/lang/Float;

    iput-object p6, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->provider:Ljava/lang/String;

    invoke-static {p7, p8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->time:Ljava/lang/Long;

    invoke-static {p9}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->speed:Ljava/lang/Float;

    invoke-static {p10, p11}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->alt:Ljava/lang/Double;

    return-void
.end method

.method public static create(Landroid/location/Location;)Lcom/speedchecker/android/sdk/Public/SimpleLocation;
    .locals 14

    const/4 v1, 0x0

    if-nez p0, :cond_0

    return-object v1

    :cond_0
    :try_start_0
    new-instance v2, Lcom/speedchecker/android/sdk/Public/SimpleLocation;

    invoke-virtual {p0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v3

    invoke-virtual {p0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v5

    invoke-virtual {p0}, Landroid/location/Location;->getAccuracy()F

    move-result v7

    invoke-virtual {p0}, Landroid/location/Location;->getProvider()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p0}, Landroid/location/Location;->getTime()J

    move-result-wide v9

    invoke-virtual {p0}, Landroid/location/Location;->getSpeed()F

    move-result v11

    invoke-virtual {p0}, Landroid/location/Location;->getAltitude()D

    move-result-wide v12

    const/4 p0, 0x3

    invoke-static {p0, v12, v13}, LSw2;->a(ID)D

    move-result-wide v12

    invoke-direct/range {v2 .. v13}, Lcom/speedchecker/android/sdk/Public/SimpleLocation;-><init>(DDFLjava/lang/String;JFD)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    move-exception v0

    move-object p0, v0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "@ SimpleLocation::create() -> "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-object v1
.end method


# virtual methods
.method public generateLocation()Landroid/location/Location;
    .locals 4

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->lat:Ljava/lang/Double;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->lon:Ljava/lang/Double;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->acc:Ljava/lang/Float;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->provider:Ljava/lang/String;

    if-eqz v1, :cond_2

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->time:Ljava/lang/Long;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Landroid/location/Location;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->provider:Ljava/lang/String;

    invoke-direct {v1, v2}, Landroid/location/Location;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->lat:Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/location/Location;->setLatitude(D)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->lon:Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/location/Location;->setLongitude(D)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->acc:Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/location/Location;->setAccuracy(F)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->time:Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/location/Location;->setTime(J)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->alt:Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/location/Location;->setAltitude(D)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->speed:Ljava/lang/Float;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/location/Location;->setSpeed(F)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception v1

    goto :goto_1

    :cond_1
    return-object v1

    :cond_2
    :goto_0
    return-object v0

    :goto_1
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "@ SimpleLocation::generateLocation() -> "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/String;)V

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SimpleLocation{lat="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->lat:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", lon="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->lon:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", acc="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->acc:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", provider=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->provider:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', time="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->time:Ljava/lang/Long;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", alt ="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->alt:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", speed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SimpleLocation;->speed:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
