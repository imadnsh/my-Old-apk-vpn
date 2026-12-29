.class public Lcom/speedchecker/android/sdk/Public/SCWifiInfo;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private bssid:Ljava/lang/String;

.field private frequency:I

.field private linkSpeed:I

.field private rssi:I

.field private ssid:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static create(Landroid/content/Context;)Lcom/speedchecker/android/sdk/Public/SCWifiInfo;
    .locals 2

    invoke-static {p0}, LSw2;->I(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    new-instance v0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;

    invoke-direct {v0}, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;-><init>()V

    invoke-static {p0}, LSw2;->P(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->bssid:Ljava/lang/String;

    invoke-static {p0}, LSw2;->K(Landroid/content/Context;)Landroid/net/wifi/WifiInfo;

    move-result-object p0

    if-nez p0, :cond_1

    return-object v0

    :cond_1
    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getRssi()I

    move-result v1

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->rssi:I

    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getSSID()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->ssid:Ljava/lang/String;

    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getLinkSpeed()I

    move-result v1

    iput v1, v0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->linkSpeed:I

    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getFrequency()I

    move-result p0

    iput p0, v0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->frequency:I

    return-object v0
.end method


# virtual methods
.method public getBssid()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->bssid:Ljava/lang/String;

    return-object v0
.end method

.method public getFrequency()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->frequency:I

    return v0
.end method

.method public getLinkSpeed()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->linkSpeed:I

    return v0
.end method

.method public getRssi()I
    .locals 1

    iget v0, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->rssi:I

    return v0
.end method

.method public getSsid()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->ssid:Ljava/lang/String;

    return-object v0
.end method

.method public setBssid(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->bssid:Ljava/lang/String;

    return-void
.end method

.method public setFrequency(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->frequency:I

    return-void
.end method

.method public setLinkSpeed(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->linkSpeed:I

    return-void
.end method

.method public setRssi(I)V
    .locals 0

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->rssi:I

    return-void
.end method

.method public setSsid(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SCWifiInfo;->ssid:Ljava/lang/String;

    return-void
.end method
