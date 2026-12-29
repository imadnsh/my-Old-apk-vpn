.class public Lcom/speedchecker/android/sdk/Public/Model/Location;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final WIFI_TYPE_ID:I = 0x11


# instance fields
.field public Accuracy:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "Accuracy"
    .end annotation
.end field

.field public AvailableNetworks:Ljava/util/List;
    .annotation runtime LJQ1;
        value = "AvailableNetworks"
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/NetworkData;",
            ">;"
        }
    .end annotation
.end field

.field public LanguageCode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "LanguageCode"
    .end annotation
.end field

.field public Latitude:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "Latitude"
    .end annotation
.end field

.field public Longitude:Ljava/lang/Double;
    .annotation runtime LJQ1;
        value = "Longitude"
    .end annotation
.end field

.field public Network:Lcom/speedchecker/android/sdk/Public/Model/NetworkData;
    .annotation runtime LJQ1;
        value = "Network"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->LanguageCode:Ljava/lang/String;

    .line 3
    invoke-static {p1}, LSw2;->K(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Landroid/net/wifi/WifiInfo;->getBSSID()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1, p1}, Lcom/speedchecker/android/sdk/Public/Model/Location;->GetAllWifiNetworkData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    move-result-object v1

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->AvailableNetworks:Ljava/util/List;

    .line 5
    const-string v1, "connectivity"

    invoke-virtual {p1, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/ConnectivityManager;

    if-eqz v1, :cond_2

    .line 6
    invoke-virtual {v1}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 7
    invoke-virtual {v1}, Landroid/net/NetworkInfo;->getType()I

    move-result v1

    if-eqz v1, :cond_1

    const/4 p1, 0x1

    if-eq v1, p1, :cond_0

    const/4 p1, 0x0

    .line 8
    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Network:Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    return-void

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->AvailableNetworks:Ljava/util/List;

    invoke-direct {p0, v0, p1}, Lcom/speedchecker/android/sdk/Public/Model/Location;->GetConnectedWifiNetworkData(Landroid/net/wifi/WifiInfo;Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Network:Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    return-void

    .line 10
    :cond_1
    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Public/Model/Location;->GetMobileNetworkData(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Network:Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    :cond_2
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;DDLjava/lang/Float;)V
    .locals 3

    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    cmpl-double v2, p2, v0

    if-nez v2, :cond_0

    cmpl-double v0, p4, v0

    if-nez v0, :cond_0

    .line 12
    invoke-virtual {p6}, Ljava/lang/Float;->floatValue()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-eqz v0, :cond_1

    .line 13
    :cond_0
    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Latitude:Ljava/lang/Double;

    .line 14
    invoke-static {p4, p5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Longitude:Ljava/lang/Double;

    .line 15
    invoke-virtual {p6}, Ljava/lang/Float;->floatValue()F

    move-result p2

    float-to-double p2, p2

    invoke-static {p2, p3}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p2

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Accuracy:Ljava/lang/Double;

    .line 16
    :cond_1
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object p2

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->LanguageCode:Ljava/lang/String;

    .line 17
    invoke-static {p1}, LSw2;->K(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    move-result-object p2

    .line 18
    invoke-virtual {p2}, Landroid/net/wifi/WifiInfo;->getBSSID()Ljava/lang/String;

    move-result-object p3

    invoke-direct {p0, p3, p1}, Lcom/speedchecker/android/sdk/Public/Model/Location;->GetAllWifiNetworkData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;

    move-result-object p3

    iput-object p3, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->AvailableNetworks:Ljava/util/List;

    .line 19
    const-string p3, "connectivity"

    invoke-virtual {p1, p3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroid/net/ConnectivityManager;

    if-eqz p3, :cond_4

    .line 20
    invoke-virtual {p3}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object p3

    if-eqz p3, :cond_4

    .line 21
    invoke-virtual {p3}, Landroid/net/NetworkInfo;->getType()I

    move-result p3

    if-eqz p3, :cond_3

    const/4 p1, 0x1

    if-eq p3, p1, :cond_2

    const/4 p1, 0x0

    .line 22
    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Network:Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    return-void

    .line 23
    :cond_2
    iget-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->AvailableNetworks:Ljava/util/List;

    invoke-direct {p0, p2, p1}, Lcom/speedchecker/android/sdk/Public/Model/Location;->GetConnectedWifiNetworkData(Landroid/net/wifi/WifiInfo;Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Network:Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    return-void

    .line 24
    :cond_3
    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Public/Model/Location;->GetMobileNetworkData(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/Location;->Network:Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    :cond_4
    return-void
.end method

.method private GetAllWifiNetworkData(Ljava/lang/String;Landroid/content/Context;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/NetworkData;",
            ">;"
        }
    .end annotation

    :try_start_0
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    const-string v0, "wifi"

    invoke-virtual {p2, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/net/wifi/WifiManager;

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Landroid/net/wifi/WifiManager;->getScanResults()Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/net/wifi/ScanResult;

    new-instance v2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    iget-object v3, v1, Landroid/net/wifi/ScanResult;->BSSID:Ljava/lang/String;

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    invoke-direct {v2, v3}, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;-><init>(Z)V

    const/16 v3, 0x11

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->ConnectionTypeID:Ljava/lang/Integer;

    iget v3, v1, Landroid/net/wifi/ScanResult;->frequency:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->Frequency:Ljava/lang/Integer;

    iget-object v3, v1, Landroid/net/wifi/ScanResult;->capabilities:Ljava/lang/String;

    iput-object v3, v2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->Capabilities:Ljava/lang/String;

    iget v3, v1, Landroid/net/wifi/ScanResult;->level:I

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->SignalStrength:Ljava/lang/Integer;

    iget-object v3, v1, Landroid/net/wifi/ScanResult;->SSID:Ljava/lang/String;

    iput-object v3, v2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->SSID:Ljava/lang/String;

    iget-object v1, v1, Landroid/net/wifi/ScanResult;->BSSID:Ljava/lang/String;

    iput-object v1, v2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->BSSID:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/SecurityException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_1

    :cond_0
    return-object v0

    :goto_1
    const-string p2, "GetAllWifiNetworkData"

    invoke-static {p1, p2}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;Ljava/lang/String;)V

    :cond_1
    const/4 p1, 0x0

    return-object p1
.end method

.method private GetConnectedWifiNetworkData(Landroid/net/wifi/WifiInfo;Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/Model/NetworkData;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/wifi/WifiInfo;",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/NetworkData;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/Model/NetworkData;"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    :cond_0
    if-eqz p2, :cond_4

    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_2
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    iget-object v2, v1, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->BSSID:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/net/wifi/WifiInfo;->getBSSID()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    return-object v1

    :cond_3
    return-object v0

    :cond_4
    :goto_0
    new-instance p2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;-><init>(Z)V

    const/16 v0, 0x11

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->ConnectionTypeID:Ljava/lang/Integer;

    const-string v0, ""

    iput-object v0, p2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->Capabilities:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->SignalStrength:Ljava/lang/Integer;

    invoke-virtual {p1}, Landroid/net/wifi/WifiInfo;->getSSID()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->SSID:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/net/wifi/WifiInfo;->getBSSID()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->BSSID:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/net/wifi/WifiInfo;->getFrequency()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p2, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->Frequency:Ljava/lang/Integer;

    return-object p2
.end method

.method private GetMobileNetworkData(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Public/Model/NetworkData;
    .locals 4

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance v1, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;

    const/4 v2, 0x1

    invoke-direct {v1, v2}, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;-><init>(Z)V

    :try_start_0
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getNetworkType()I

    move-result v3

    add-int/2addr v3, v2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v1, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->ConnectionTypeID:Ljava/lang/Integer;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    :try_start_1
    invoke-static {p1, v0}, LSw2;->L(Landroid/content/Context;Landroid/telephony/TelephonyManager;)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, v1, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->ConnectionTypeID:Ljava/lang/Integer;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_0

    :catch_1
    move-exception p1

    invoke-static {p1}, Lcom/speedchecker/android/sdk/Public/EDebug;->l(Ljava/lang/Throwable;)V

    :goto_0
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Lcom/speedchecker/android/sdk/Public/Model/NetworkData;->ProviderName:Ljava/lang/String;

    return-object v1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method
