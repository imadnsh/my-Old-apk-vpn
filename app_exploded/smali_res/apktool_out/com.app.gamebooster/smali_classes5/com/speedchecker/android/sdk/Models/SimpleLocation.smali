.class public Lcom/speedchecker/android/sdk/Models/SimpleLocation;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private acc:Ljava/lang/Float;

.field private lat:Ljava/lang/Double;

.field private lon:Ljava/lang/Double;

.field private provider:Ljava/lang/String;

.field private time:Ljava/lang/Long;


# direct methods
.method public constructor <init>(DDFLjava/lang/String;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->lat:Ljava/lang/Double;

    invoke-static {p3, p4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->lon:Ljava/lang/Double;

    invoke-static {p5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->acc:Ljava/lang/Float;

    iput-object p6, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->provider:Ljava/lang/String;

    invoke-static {p7, p8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->time:Ljava/lang/Long;

    return-void
.end method

.method public static create(Landroid/location/Location;)Lcom/speedchecker/android/sdk/Models/SimpleLocation;
    .locals 11

    const/4 v1, 0x0

    if-nez p0, :cond_0

    return-object v1

    :cond_0
    :try_start_0
    new-instance v2, Lcom/speedchecker/android/sdk/Models/SimpleLocation;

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

    invoke-direct/range {v2 .. v10}, Lcom/speedchecker/android/sdk/Models/SimpleLocation;-><init>(DDFLjava/lang/String;J)V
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
    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->lat:Ljava/lang/Double;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->lon:Ljava/lang/Double;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->acc:Ljava/lang/Float;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->provider:Ljava/lang/String;

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->time:Ljava/lang/Long;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    new-instance v1, Landroid/location/Location;

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->provider:Ljava/lang/String;

    invoke-direct {v1, v2}, Landroid/location/Location;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->lat:Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/location/Location;->setLatitude(D)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->lon:Ljava/lang/Double;

    invoke-virtual {v2}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/location/Location;->setLongitude(D)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->acc:Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    invoke-virtual {v1, v2}, Landroid/location/Location;->setAccuracy(F)V

    iget-object v2, p0, Lcom/speedchecker/android/sdk/Models/SimpleLocation;->time:Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Landroid/location/Location;->setTime(J)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v1

    :catch_0
    move-exception v1

    goto :goto_1

    :cond_1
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
