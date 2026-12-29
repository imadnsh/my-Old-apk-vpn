.class public final LBz2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static I:Ljava/lang/Integer;

.field public static final J:Ljava/util/ArrayList;

.field public static K:LBz2;


# instance fields
.field public final A:[F

.field public B:Z

.field public final C:Landroid/content/Context;

.field public D:Landroid/location/LocationManager;

.field public final E:Lmz2;

.field public final F:Loz2;

.field public final G:Lqz2;

.field public final H:Luz2;

.field public final a:F

.field public final b:F

.field public final c:F

.field public final d:F

.field public final e:F

.field public final f:F

.field public g:F

.field public h:F

.field public i:F

.field public final j:Landroid/telephony/TelephonyManager;

.field public final k:Landroid/hardware/SensorManager;

.field public l:Ljava/lang/Boolean;

.field public m:F

.field public final n:Ljava/util/Calendar;

.field public o:Ljava/lang/Boolean;

.field public p:F

.field public q:Ljava/lang/Boolean;

.field public r:F

.field public s:I

.field public final t:[F

.field public final u:[F

.field public v:F

.field public final w:[F

.field public x:F

.field public y:I

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    sput-object v0, LBz2;->I:Ljava/lang/Integer;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    sput-object v0, LBz2;->J:Ljava/util/ArrayList;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LBz2;->a:F

    iput v0, p0, LBz2;->b:F

    iput v0, p0, LBz2;->c:F

    iput v0, p0, LBz2;->d:F

    iput v0, p0, LBz2;->e:F

    iput v0, p0, LBz2;->f:F

    iput v0, p0, LBz2;->g:F

    iput v0, p0, LBz2;->h:F

    iput v0, p0, LBz2;->i:F

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v1, p0, LBz2;->l:Ljava/lang/Boolean;

    invoke-static {}, Ljava/util/Calendar;->getInstance()Ljava/util/Calendar;

    move-result-object v2

    iput-object v2, p0, LBz2;->n:Ljava/util/Calendar;

    iput-object v1, p0, LBz2;->o:Ljava/lang/Boolean;

    iput-object v1, p0, LBz2;->q:Ljava/lang/Boolean;

    const/4 v1, 0x0

    iput v1, p0, LBz2;->s:I

    const/16 v2, 0x1e

    new-array v2, v2, [F

    fill-array-data v2, :array_0

    iput-object v2, p0, LBz2;->t:[F

    const/16 v2, 0x14

    new-array v2, v2, [F

    fill-array-data v2, :array_1

    iput-object v2, p0, LBz2;->u:[F

    iput v0, p0, LBz2;->v:F

    const/16 v2, 0xa

    new-array v3, v2, [F

    fill-array-data v3, :array_2

    iput-object v3, p0, LBz2;->w:[F

    iput v0, p0, LBz2;->x:F

    iput v1, p0, LBz2;->y:I

    iput v1, p0, LBz2;->z:I

    new-array v0, v2, [F

    fill-array-data v0, :array_3

    iput-object v0, p0, LBz2;->A:[F

    const/4 v0, 0x1

    iput-boolean v0, p0, LBz2;->B:Z

    new-instance v0, Lmz2;

    invoke-direct {v0, p0}, Lmz2;-><init>(LBz2;)V

    iput-object v0, p0, LBz2;->E:Lmz2;

    new-instance v0, Loz2;

    invoke-direct {v0, p0}, Loz2;-><init>(LBz2;)V

    iput-object v0, p0, LBz2;->F:Loz2;

    new-instance v0, Lqz2;

    invoke-direct {v0, p0}, Lqz2;-><init>(LBz2;)V

    iput-object v0, p0, LBz2;->G:Lqz2;

    new-instance v0, Luz2;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LBz2;->H:Luz2;

    iput-object p1, p0, LBz2;->C:Landroid/content/Context;

    const/high16 v0, 0x41b80000    # 23.0f

    iput v0, p0, LBz2;->a:F

    const/high16 v0, 0x41900000    # 18.0f

    iput v0, p0, LBz2;->b:F

    const/high16 v0, 0x41700000    # 15.0f

    iput v0, p0, LBz2;->c:F

    const/high16 v0, 0x40900000    # 4.5f

    iput v0, p0, LBz2;->d:F

    const/high16 v0, 0x40600000    # 3.5f

    iput v0, p0, LBz2;->e:F

    const/high16 v0, 0x3fc00000    # 1.5f

    iput v0, p0, LBz2;->f:F

    const-string v0, "sensor"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/hardware/SensorManager;

    iput-object v0, p0, LBz2;->k:Landroid/hardware/SensorManager;

    const-string v0, "phone"

    invoke-virtual {p1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/telephony/TelephonyManager;

    iput-object p1, p0, LBz2;->j:Landroid/telephony/TelephonyManager;

    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    :array_2
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data

    :array_3
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
    .end array-data
.end method

.method public static a(Landroid/content/Context;)LBz2;
    .locals 2

    sget-object v0, LBz2;->K:LBz2;

    if-nez v0, :cond_1

    const-class v0, LBz2;

    monitor-enter v0

    :try_start_0
    sget-object v1, LBz2;->K:LBz2;

    if-nez v1, :cond_0

    new-instance v1, LBz2;

    invoke-direct {v1, p0}, LBz2;-><init>(Landroid/content/Context;)V

    sput-object v1, LBz2;->K:LBz2;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    goto :goto_2

    :goto_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_2
    sget-object p0, LBz2;->K:LBz2;

    return-object p0
.end method

.method public static b(Landroid/content/Context;Landroid/location/Location;Lorg/json/JSONObject;)V
    .locals 12

    invoke-static {}, LBz2;->d()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const-string v1, ""

    const-string v2, "indoor"

    const-string v3, "outdoor"

    const-string v4, "autoPositionSource"

    const-string v5, "autoPosition"

    if-gez v0, :cond_6

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/location/Location;->getSpeed()F

    move-result v0

    const/high16 v6, 0x40000000    # 2.0f

    cmpl-float v0, v0, v6

    if-lez v0, :cond_0

    invoke-virtual {p2, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p0, "Speed"

    invoke-virtual {p2, v4, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-void

    :cond_0
    :try_start_0
    new-instance v6, Landroid/location/Geocoder;

    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-direct {v6, p0, v0}, Landroid/location/Geocoder;-><init>(Landroid/content/Context;Ljava/util/Locale;)V

    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v7

    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v9

    const/4 v11, 0x1

    invoke-virtual/range {v6 .. v11}, Landroid/location/Geocoder;->getFromLocation(DDI)Ljava/util/List;

    move-result-object v0

    const/4 v6, 0x0

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/location/Address;

    invoke-virtual {v7, v6}, Landroid/location/Address;->getAddressLine(I)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v0, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/location/Address;

    invoke-virtual {v0}, Landroid/location/Address;->getPostalCode()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "\\d"

    invoke-static {v1}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/util/regex/Pattern;->matcher(Ljava/lang/CharSequence;)Ljava/util/regex/Matcher;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/regex/Matcher;->find()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p2, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p0, "Address"

    invoke-virtual {p2, v4, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-void

    :cond_1
    invoke-static {p0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v1, "Wifi"

    if-eqz v0, :cond_2

    :try_start_1
    invoke-virtual {p2, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {p2, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-void

    :cond_2
    invoke-virtual {p1}, Landroid/location/Location;->getAccuracy()F

    move-result p1

    const/high16 v0, 0x41a00000    # 20.0f

    cmpg-float p1, p1, v0

    if-gez p1, :cond_3

    invoke-virtual {p2, v5, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p0, "Location"

    invoke-virtual {p2, v4, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-void

    :cond_3
    invoke-static {p0}, LSw2;->I(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p2, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {p2, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-void

    :cond_4
    const-string p1, "wifi"

    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/wifi/WifiManager;

    invoke-virtual {p0}, Landroid/net/wifi/WifiManager;->getScanResults()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    const/4 p1, 0x5

    if-lt p0, p1, :cond_5

    invoke-virtual {p2, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {p2, v4, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :cond_5
    return-void

    :cond_6
    const-string p0, "GPS"

    invoke-virtual {p2, v4, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sget-object p0, LBz2;->I:Ljava/lang/Integer;

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    const/4 p1, 0x1

    if-eq p0, p1, :cond_9

    const/4 p1, 0x2

    if-eq p0, p1, :cond_8

    const/4 p1, 0x3

    if-eq p0, p1, :cond_7

    const-string v2, "unknown"

    goto :goto_0

    :cond_7
    move-object v2, v3

    goto :goto_0

    :cond_8
    const-string v2, "semi"

    :cond_9
    :goto_0
    invoke-virtual {p2, v5, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    sget-object p0, LBz2;->J:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_a

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, "|"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_a
    const-string p0, "autoPositionSamples"

    invoke-virtual {p2, p0, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    return-void
.end method

.method public static c(LBz2;Landroid/location/GpsStatus;)V
    .locals 21

    move-object/from16 v0, p0

    iget-object v1, v0, LBz2;->u:[F

    iget-object v2, v0, LBz2;->t:[F

    iget-object v3, v0, LBz2;->w:[F

    invoke-virtual/range {p1 .. p1}, Landroid/location/GpsStatus;->getMaxSatellites()I

    move-result v4

    invoke-virtual/range {p1 .. p1}, Landroid/location/GpsStatus;->getSatellites()Ljava/lang/Iterable;

    move-result-object v5

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    move v8, v6

    move v9, v7

    :cond_0
    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    const-wide/16 v11, 0x0

    if-eqz v10, :cond_3

    if-gt v8, v4, :cond_3

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroid/location/GpsSatellite;

    invoke-virtual {v10}, Landroid/location/GpsSatellite;->getPrn()I

    move-result v13

    invoke-virtual {v10}, Landroid/location/GpsSatellite;->getSnr()F

    move-result v10

    float-to-double v14, v10

    cmpl-double v11, v14, v11

    if-lez v11, :cond_0

    const/16 v11, 0x21

    if-ge v13, v11, :cond_1

    add-int/lit8 v8, v8, 0x1

    add-float/2addr v9, v10

    :cond_1
    const/16 v10, 0x40

    if-le v13, v10, :cond_2

    const/16 v10, 0x59

    if-lt v13, v10, :cond_0

    :cond_2
    const/16 v10, 0x25

    goto :goto_0

    :cond_3
    int-to-float v4, v8

    div-float/2addr v9, v4

    move v5, v6

    :goto_1
    const/16 v10, 0x1d

    if-ge v5, v10, :cond_4

    add-int/lit8 v10, v5, 0x1

    aget v13, v2, v10

    aput v13, v2, v5

    move v5, v10

    goto :goto_1

    :cond_4
    aput v9, v2, v10

    iget v5, v0, LBz2;->s:I

    const/4 v10, 0x1

    add-int/2addr v5, v10

    iput v5, v0, LBz2;->s:I

    const/16 v13, 0x1e

    if-ne v5, v13, :cond_5

    iput-boolean v6, v0, LBz2;->B:Z

    :cond_5
    iget-boolean v5, v0, LBz2;->B:Z

    if-nez v5, :cond_8

    move v5, v6

    :goto_2
    const/16 v13, 0x14

    if-ge v5, v13, :cond_6

    aget v13, v2, v5

    add-int/lit8 v14, v5, 0x9

    aget v14, v2, v14

    sub-float/2addr v13, v14

    aput v13, v1, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_6
    aget v2, v1, v6

    iput v2, v0, LBz2;->v:F

    move v2, v10

    :goto_3
    array-length v5, v1

    if-ge v2, v5, :cond_8

    aget v5, v1, v2

    iget v13, v0, LBz2;->v:F

    cmpl-float v13, v5, v13

    if-lez v13, :cond_7

    iput v5, v0, LBz2;->v:F

    :cond_7
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_8
    const/16 v1, 0x9

    :try_start_0
    iget-object v2, v0, LBz2;->j:Landroid/telephony/TelephonyManager;

    invoke-virtual {v2}, Landroid/telephony/TelephonyManager;->getAllCellInfo()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_11

    move v5, v6

    :goto_4
    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v13

    if-ge v5, v13, :cond_11

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroid/telephony/CellInfo;

    invoke-virtual {v13}, Landroid/telephony/CellInfo;->isRegistered()Z

    move-result v13

    if-eqz v13, :cond_10

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    instance-of v13, v13, Landroid/telephony/CellInfoWcdma;

    if-eqz v13, :cond_9

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroid/telephony/CellInfoWcdma;

    invoke-virtual {v13}, Landroid/telephony/CellInfoWcdma;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthWcdma;

    move-result-object v14

    invoke-virtual {v13}, Landroid/telephony/CellInfoWcdma;->getCellIdentity()Landroid/telephony/CellIdentityWcdma;

    move-result-object v13

    invoke-virtual {v13}, Landroid/telephony/CellIdentityWcdma;->getCid()I

    move-result v13

    iput v13, v0, LBz2;->z:I

    invoke-virtual {v14}, Landroid/telephony/CellSignalStrengthWcdma;->getDbm()I

    move-result v13

    int-to-float v13, v13

    iput v13, v0, LBz2;->x:F

    goto :goto_5

    :cond_9
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    instance-of v13, v13, Landroid/telephony/CellInfoGsm;

    if-eqz v13, :cond_a

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroid/telephony/CellInfoGsm;

    invoke-virtual {v13}, Landroid/telephony/CellInfoGsm;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthGsm;

    move-result-object v14

    invoke-virtual {v13}, Landroid/telephony/CellInfoGsm;->getCellIdentity()Landroid/telephony/CellIdentityGsm;

    move-result-object v13

    invoke-virtual {v13}, Landroid/telephony/CellIdentityGsm;->getCid()I

    move-result v13

    iput v13, v0, LBz2;->z:I

    invoke-virtual {v14}, Landroid/telephony/CellSignalStrengthGsm;->getDbm()I

    move-result v13

    int-to-float v13, v13

    iput v13, v0, LBz2;->x:F

    goto :goto_5

    :cond_a
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    instance-of v13, v13, Landroid/telephony/CellInfoLte;

    if-eqz v13, :cond_b

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroid/telephony/CellInfoLte;

    invoke-virtual {v13}, Landroid/telephony/CellInfoLte;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthLte;

    move-result-object v14

    invoke-virtual {v13}, Landroid/telephony/CellInfoLte;->getCellIdentity()Landroid/telephony/CellIdentityLte;

    move-result-object v13

    invoke-virtual {v13}, Landroid/telephony/CellIdentityLte;->getCi()I

    move-result v13

    iput v13, v0, LBz2;->z:I

    invoke-virtual {v14}, Landroid/telephony/CellSignalStrengthLte;->getDbm()I

    move-result v13

    int-to-float v13, v13

    iput v13, v0, LBz2;->x:F

    goto :goto_5

    :cond_b
    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    instance-of v13, v13, Landroid/telephony/CellInfoCdma;

    if-eqz v13, :cond_c

    invoke-interface {v2, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroid/telephony/CellInfoCdma;

    invoke-virtual {v13}, Landroid/telephony/CellInfoCdma;->getCellSignalStrength()Landroid/telephony/CellSignalStrengthCdma;

    move-result-object v14

    invoke-virtual {v13}, Landroid/telephony/CellInfoCdma;->getCellIdentity()Landroid/telephony/CellIdentityCdma;

    move-result-object v13

    invoke-virtual {v13}, Landroid/telephony/CellIdentityCdma;->getBasestationId()I

    move-result v13

    iput v13, v0, LBz2;->z:I

    invoke-virtual {v14}, Landroid/telephony/CellSignalStrengthCdma;->getDbm()I

    move-result v13

    int-to-float v13, v13

    iput v13, v0, LBz2;->x:F

    :cond_c
    :goto_5
    iget v13, v0, LBz2;->z:I

    iget v14, v0, LBz2;->y:I

    if-ne v13, v14, :cond_e

    move v13, v6

    :goto_6
    if-ge v13, v1, :cond_d

    add-int/lit8 v14, v13, 0x1

    aget v15, v3, v14

    aput v15, v3, v13

    move v13, v14

    goto :goto_6

    :cond_d
    iget v13, v0, LBz2;->x:F

    aput v13, v3, v1

    iget v13, v0, LBz2;->z:I

    iput v13, v0, LBz2;->y:I

    goto :goto_8

    :cond_e
    move v13, v6

    :goto_7
    if-ge v13, v1, :cond_f

    aput v7, v3, v13

    add-int/lit8 v13, v13, 0x1

    goto :goto_7

    :cond_f
    iget v13, v0, LBz2;->x:F

    aput v13, v3, v1

    iget v13, v0, LBz2;->z:I

    iput v13, v0, LBz2;->y:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_10
    :goto_8
    add-int/lit8 v5, v5, 0x1

    goto/16 :goto_4

    :catch_0
    :cond_11
    iget-object v2, v0, LBz2;->n:Ljava/util/Calendar;

    iget v5, v0, LBz2;->m:F

    const/high16 v13, 0x40400000    # 3.0f

    cmpl-float v5, v5, v13

    const/high16 v14, 0x40e00000    # 7.0f

    const-wide/high16 v15, 0x401a000000000000L    # 6.5

    const/high16 v17, 0x41200000    # 10.0f

    const/high16 v18, 0x41100000    # 9.0f

    if-lez v5, :cond_1d

    iget v5, v0, LBz2;->p:F

    const v8, 0x453b8000    # 3000.0f

    cmpl-float v5, v5, v8

    if-lez v5, :cond_13

    iget v5, v0, LBz2;->e:F

    cmpl-float v5, v4, v5

    if-lez v5, :cond_13

    iget v2, v0, LBz2;->i:F

    add-float v2, v2, v17

    iput v2, v0, LBz2;->i:F

    :cond_12
    :goto_9
    move/from16 p1, v6

    goto/16 :goto_c

    :cond_13
    iget v5, v0, LBz2;->a:F

    cmpl-float v5, v9, v5

    const/high16 v8, 0x41000000    # 8.0f

    if-lez v5, :cond_16

    iget v2, v0, LBz2;->e:F

    cmpl-float v2, v4, v2

    if-lez v2, :cond_14

    iget v2, v0, LBz2;->i:F

    add-float v2, v2, v18

    iput v2, v0, LBz2;->i:F

    goto :goto_9

    :cond_14
    iget v2, v0, LBz2;->f:F

    cmpl-float v2, v4, v2

    if-lez v2, :cond_15

    iget v2, v0, LBz2;->h:F

    add-float/2addr v2, v8

    iput v2, v0, LBz2;->h:F

    goto :goto_9

    :cond_15
    iget v2, v0, LBz2;->g:F

    add-float v2, v2, v18

    iput v2, v0, LBz2;->g:F

    goto :goto_9

    :cond_16
    iget v5, v0, LBz2;->b:F

    cmpl-float v5, v9, v5

    if-lez v5, :cond_19

    iget v2, v0, LBz2;->e:F

    cmpl-float v2, v4, v2

    if-lez v2, :cond_18

    iget v2, v0, LBz2;->v:F

    float-to-double v4, v2

    cmpl-double v2, v4, v15

    if-lez v2, :cond_17

    iget v2, v0, LBz2;->g:F

    add-float v2, v2, v18

    iput v2, v0, LBz2;->g:F

    goto :goto_9

    :cond_17
    iget v2, v0, LBz2;->h:F

    add-float/2addr v2, v8

    iput v2, v0, LBz2;->h:F

    goto :goto_9

    :cond_18
    iget v2, v0, LBz2;->g:F

    add-float/2addr v2, v8

    iput v2, v0, LBz2;->g:F

    goto :goto_9

    :cond_19
    iget v5, v0, LBz2;->d:F

    cmpg-float v4, v4, v5

    if-ltz v4, :cond_1c

    iget v4, v0, LBz2;->c:F

    cmpg-float v4, v9, v4

    if-gez v4, :cond_1a

    goto :goto_a

    :cond_1a
    const/16 v4, 0xb

    invoke-virtual {v2, v4}, Ljava/util/Calendar;->get(I)I

    move-result v5

    if-le v5, v1, :cond_1b

    invoke-virtual {v2, v4}, Ljava/util/Calendar;->get(I)I

    move-result v2

    const/16 v4, 0x11

    if-ge v2, v4, :cond_1b

    iget v2, v0, LBz2;->p:F

    const v4, 0x44bb8000    # 1500.0f

    cmpg-float v2, v2, v4

    if-gez v2, :cond_12

    iget v2, v0, LBz2;->g:F

    add-float v2, v2, v18

    iput v2, v0, LBz2;->g:F

    goto :goto_9

    :cond_1b
    iget v2, v0, LBz2;->v:F

    float-to-double v4, v2

    cmpl-double v2, v4, v15

    if-lez v2, :cond_12

    iget v2, v0, LBz2;->g:F

    add-float/2addr v2, v14

    iput v2, v0, LBz2;->g:F

    goto/16 :goto_9

    :cond_1c
    :goto_a
    iget v2, v0, LBz2;->g:F

    add-float v2, v2, v17

    iput v2, v0, LBz2;->g:F

    goto/16 :goto_9

    :cond_1d
    int-to-double v4, v8

    const-wide/high16 v19, 0x4012000000000000L    # 4.5

    cmpl-double v2, v4, v19

    const/high16 v8, 0x40000000    # 2.0f

    move/from16 p1, v6

    if-lez v2, :cond_1e

    iget v6, v0, LBz2;->d:F

    sub-float/2addr v6, v8

    cmpl-float v6, v9, v6

    if-lez v6, :cond_1e

    iget v6, v0, LBz2;->i:F

    add-float v6, v6, v18

    iput v6, v0, LBz2;->i:F

    :cond_1e
    if-lez v2, :cond_1f

    iget v2, v0, LBz2;->v:F

    move/from16 v19, v8

    move v6, v9

    float-to-double v8, v2

    cmpl-double v2, v8, v15

    if-lez v2, :cond_20

    iget v2, v0, LBz2;->e:F

    sub-float v2, v2, v19

    cmpg-float v2, v6, v2

    if-gez v2, :cond_20

    iget v2, v0, LBz2;->g:F

    add-float/2addr v2, v14

    iput v2, v0, LBz2;->g:F

    goto :goto_b

    :cond_1f
    move/from16 v19, v8

    move v6, v9

    :cond_20
    :goto_b
    const-wide/high16 v8, 0x4004000000000000L    # 2.5

    cmpl-double v2, v4, v8

    if-lez v2, :cond_21

    iget v2, v0, LBz2;->b:F

    sub-float v2, v2, v19

    cmpl-float v2, v6, v2

    if-lez v2, :cond_21

    iget v2, v0, LBz2;->d:F

    sub-float v2, v2, v19

    cmpg-float v2, v6, v2

    if-gez v2, :cond_21

    iget v2, v0, LBz2;->h:F

    add-float/2addr v2, v14

    iput v2, v0, LBz2;->h:F

    :cond_21
    cmpg-double v2, v4, v8

    if-gez v2, :cond_22

    iget v2, v0, LBz2;->f:F

    sub-float v2, v2, v19

    cmpg-float v2, v6, v2

    if-gez v2, :cond_22

    iget v2, v0, LBz2;->g:F

    add-float v2, v2, v18

    iput v2, v0, LBz2;->g:F

    :cond_22
    const-wide/high16 v8, 0x3fe0000000000000L    # 0.5

    cmpg-double v2, v4, v8

    if-gez v2, :cond_23

    iget v2, v0, LBz2;->g:F

    add-float v2, v2, v17

    iput v2, v0, LBz2;->g:F

    :cond_23
    :goto_c
    aget v2, v3, p1

    cmpl-float v4, v2, v7

    if-nez v4, :cond_24

    goto :goto_d

    :cond_24
    aget v3, v3, v1

    sub-float/2addr v3, v2

    cmpl-float v2, v3, v17

    const/high16 v4, 0x40c00000    # 6.0f

    if-lez v2, :cond_25

    iget v2, v0, LBz2;->i:F

    add-float/2addr v2, v4

    iput v2, v0, LBz2;->i:F

    goto :goto_d

    :cond_25
    const/high16 v2, -0x3ee00000    # -10.0f

    cmpg-float v2, v3, v2

    if-gez v2, :cond_26

    iget v2, v0, LBz2;->g:F

    add-float/2addr v2, v4

    iput v2, v0, LBz2;->g:F

    :cond_26
    :goto_d
    iget-object v2, v0, LBz2;->A:[F

    move/from16 v3, p1

    :goto_e
    if-ge v3, v1, :cond_27

    add-int/lit8 v4, v3, 0x1

    aget v5, v2, v4

    aput v5, v2, v3

    move v3, v4

    goto :goto_e

    :cond_27
    iget v3, v0, LBz2;->r:F

    aput v3, v2, v1

    aget v1, v2, p1

    cmpl-float v1, v1, v7

    if-nez v1, :cond_28

    goto :goto_11

    :cond_28
    array-length v1, v2

    move/from16 v3, p1

    move-wide v4, v11

    :goto_f
    if-ge v3, v1, :cond_29

    aget v6, v2, v3

    float-to-double v8, v6

    add-double/2addr v4, v8

    add-int/lit8 v3, v3, 0x1

    goto :goto_f

    :cond_29
    array-length v1, v2

    int-to-double v8, v1

    div-double/2addr v4, v8

    array-length v1, v2

    move/from16 v3, p1

    :goto_10
    if-ge v3, v1, :cond_2a

    aget v6, v2, v3

    float-to-double v8, v6

    sub-double/2addr v8, v4

    mul-double/2addr v8, v8

    add-double/2addr v11, v8

    add-int/lit8 v3, v3, 0x1

    goto :goto_10

    :cond_2a
    double-to-float v1, v11

    array-length v2, v2

    int-to-float v2, v2

    div-float/2addr v1, v2

    const/high16 v2, 0x43160000    # 150.0f

    cmpl-float v1, v1, v2

    if-lez v1, :cond_2b

    iget v1, v0, LBz2;->g:F

    add-float/2addr v1, v13

    iput v1, v0, LBz2;->g:F

    :cond_2b
    :goto_11
    iget v1, v0, LBz2;->i:F

    iget v2, v0, LBz2;->g:F

    cmpl-float v3, v1, v2

    if-lez v3, :cond_2c

    iget v3, v0, LBz2;->h:F

    cmpl-float v3, v1, v3

    if-lez v3, :cond_2c

    const/4 v1, 0x3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sput-object v1, LBz2;->I:Ljava/lang/Integer;

    goto :goto_12

    :cond_2c
    iget v3, v0, LBz2;->h:F

    cmpl-float v4, v3, v2

    if-lez v4, :cond_2d

    cmpl-float v4, v3, v1

    if-lez v4, :cond_2d

    const/4 v1, 0x2

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sput-object v1, LBz2;->I:Ljava/lang/Integer;

    goto :goto_12

    :cond_2d
    cmpl-float v1, v2, v1

    if-lez v1, :cond_2e

    cmpl-float v4, v2, v3

    if-lez v4, :cond_2e

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sput-object v1, LBz2;->I:Ljava/lang/Integer;

    goto :goto_12

    :cond_2e
    if-nez v1, :cond_2f

    cmpl-float v1, v2, v3

    if-nez v1, :cond_2f

    invoke-static/range {p1 .. p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    sput-object v1, LBz2;->I:Ljava/lang/Integer;

    :cond_2f
    :goto_12
    sget-object v1, LBz2;->J:Ljava/util/ArrayList;

    invoke-static {}, LBz2;->d()Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput v7, v0, LBz2;->g:F

    iput v7, v0, LBz2;->h:F

    iput v7, v0, LBz2;->i:F

    return-void
.end method

.method public static d()Ljava/lang/Integer;
    .locals 2

    sget-object v0, LBz2;->I:Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-eq v0, v1, :cond_0

    const/4 v0, -0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    const/16 v0, 0x32

    goto :goto_0

    :cond_2
    const/16 v0, 0x64

    :goto_0
    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final e()V
    .locals 7

    sget-object v0, LBz2;->J:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    const/4 v0, -0x1

    iget-object v1, p0, LBz2;->k:Landroid/hardware/SensorManager;

    invoke-virtual {v1, v0}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x2

    const/16 v4, 0x8

    const/4 v5, 0x5

    if-eqz v2, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/hardware/Sensor;

    invoke-virtual {v2}, Landroid/hardware/Sensor;->getType()I

    move-result v6

    if-ne v6, v5, :cond_1

    sget-object v5, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v5, p0, LBz2;->o:Ljava/lang/Boolean;

    :cond_1
    invoke-virtual {v2}, Landroid/hardware/Sensor;->getType()I

    move-result v5

    if-ne v5, v4, :cond_2

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v4, p0, LBz2;->l:Ljava/lang/Boolean;

    :cond_2
    invoke-virtual {v2}, Landroid/hardware/Sensor;->getType()I

    move-result v2

    if-ne v2, v3, :cond_0

    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v2, p0, LBz2;->q:Ljava/lang/Boolean;

    goto :goto_0

    :cond_3
    iget-object v0, p0, LBz2;->o:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v2, 0x3

    iget-object v6, p0, LBz2;->E:Lmz2;

    if-eqz v0, :cond_4

    invoke-virtual {v1, v5}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object v0

    invoke-virtual {v1, v6, v0, v2}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    :cond_4
    iget-object v0, p0, LBz2;->l:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {v1, v4}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object v0

    invoke-virtual {v1, v6, v0, v2}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    :cond_5
    iget-object v0, p0, LBz2;->q:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {v1, v3}, Landroid/hardware/SensorManager;->getDefaultSensor(I)Landroid/hardware/Sensor;

    move-result-object v0

    invoke-virtual {v1, v6, v0, v2}, Landroid/hardware/SensorManager;->registerListener(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z

    :cond_6
    const-string v0, "location"

    iget-object v1, p0, LBz2;->C:Landroid/content/Context;

    invoke-virtual {v1, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/location/LocationManager;

    iput-object v0, p0, LBz2;->D:Landroid/location/LocationManager;

    const-string v2, "gps"

    invoke-virtual {v0, v2}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_7

    goto :goto_1

    :cond_7
    const-string v0, "android.permission.ACCESS_FINE_LOCATION"

    invoke-virtual {v1, v0}, Landroid/content/Context;->checkSelfPermission(Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_8

    :goto_1
    return-void

    :cond_8
    invoke-static {v1}, LeM;->N(Landroid/content/Context;)Ljava/util/concurrent/Executor;

    move-result-object v0

    new-instance v1, LZn2;

    const/16 v2, 0x13

    invoke-direct {v1, p0, v2}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final f()V
    .locals 2

    :try_start_0
    iget-object v0, p0, LBz2;->k:Landroid/hardware/SensorManager;

    iget-object v1, p0, LBz2;->E:Lmz2;

    invoke-virtual {v0, v1}, Landroid/hardware/SensorManager;->unregisterListener(Landroid/hardware/SensorEventListener;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-lt v0, v1, :cond_0

    iget-object v0, p0, LBz2;->D:Landroid/location/LocationManager;

    iget-object v1, p0, LBz2;->G:Lqz2;

    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->unregisterGnssStatusCallback(Landroid/location/GnssStatus$Callback;)V

    goto :goto_0

    :cond_0
    iget-object v0, p0, LBz2;->D:Landroid/location/LocationManager;

    iget-object v1, p0, LBz2;->F:Loz2;

    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->removeGpsStatusListener(Landroid/location/GpsStatus$Listener;)V

    :goto_0
    iget-object v0, p0, LBz2;->D:Landroid/location/LocationManager;

    iget-object v1, p0, LBz2;->H:Luz2;

    invoke-virtual {v0, v1}, Landroid/location/LocationManager;->removeUpdates(Landroid/location/LocationListener;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
