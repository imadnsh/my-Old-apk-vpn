.class public Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;,
        Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$PingResult;,
        Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;
    }
.end annotation


# instance fields
.field public BuildId:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "BuildId"
    .end annotation
.end field

.field public CDNPoP:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "CDNPoP"
    .end annotation
.end field

.field public CarrierName:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "CarrierName"
    .end annotation
.end field

.field public Device:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Device"
    .end annotation
.end field

.field public DeviceBrand:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "DeviceBrand"
    .end annotation
.end field

.field public DeviceCdmaCellId:I
    .annotation runtime LJQ1;
        value = "DeviceCdmaCellId"
    .end annotation
.end field

.field public DeviceGsmCellId:I
    .annotation runtime LJQ1;
        value = "DeviceGsmCellId"
    .end annotation
.end field

.field public DeviceHardware:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "DeviceHardware"
    .end annotation
.end field

.field public DeviceModel:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "DeviceModel"
    .end annotation
.end field

.field public DeviceProduct:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "DeviceProduct"
    .end annotation
.end field

.field public Download:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;
    .annotation runtime LJQ1;
        value = "Download"
    .end annotation
.end field

.field public IsoCountryCode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "IsoCountryCode"
    .end annotation
.end field

.field public Manufacturer:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "Manufacturer"
    .end annotation
.end field

.field public MobileCountryCode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "MobileCountryCode"
    .end annotation
.end field

.field public MobileNetworkCode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "MobileNetworkCode"
    .end annotation
.end field

.field public NetworkOperatorCode:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "NetworkOperatorCode"
    .end annotation
.end field

.field public NetworkOperatorName:Ljava/lang/String;
    .annotation runtime LJQ1;
        value = "NetworkOperatorName"
    .end annotation
.end field

.field public Ping:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$PingResult;
    .annotation runtime LJQ1;
        value = "Ping"
    .end annotation
.end field

.field public Server:Lcom/speedchecker/android/sdk/Public/Server;
    .annotation runtime LJQ1;
        value = "Server"
    .end annotation
.end field

.field public Upload:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;
    .annotation runtime LJQ1;
        value = "Upload"
    .end annotation
.end field

.field public User:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;
    .annotation runtime LJQ1;
        value = "User"
    .end annotation
.end field

.field public VpnActive:I
    .annotation runtime LJQ1;
        value = "VpnActive"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->init(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;ILcom/speedchecker/android/sdk/Public/Model/Location;Lcom/speedchecker/android/sdk/Public/Server;Lcom/speedchecker/android/sdk/Public/SpeedTestResult;I)V
    .locals 3

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    new-instance v0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    new-instance v1, Lcom/speedchecker/android/sdk/Public/Model/Client;

    sget v2, Ldr2;->a:I

    invoke-direct {v1, v2}, Lcom/speedchecker/android/sdk/Public/Model/Client;-><init>(I)V

    invoke-direct {v0, p0, p2, v1, p3}, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;-><init>(Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;Ljava/lang/Integer;Lcom/speedchecker/android/sdk/Public/Model/Client;Lcom/speedchecker/android/sdk/Public/Model/Location;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->User:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;

    .line 8
    iput-object p4, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Server:Lcom/speedchecker/android/sdk/Public/Server;

    .line 9
    new-instance p2, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$PingResult;

    invoke-virtual {p5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPing()Ljava/lang/Integer;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Integer;->intValue()I

    move-result p3

    invoke-direct {p2, p3}, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$PingResult;-><init>(I)V

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Ping:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$PingResult;

    .line 10
    new-instance p2, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;

    invoke-virtual {p5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadSpeed()Ljava/lang/Float;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    move-result p3

    const/high16 v0, 0x447a0000    # 1000.0f

    mul-float/2addr p3, v0

    float-to-int p3, p3

    invoke-direct {p2, p3}, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;-><init>(I)V

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Download:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;

    .line 11
    new-instance p2, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;

    invoke-virtual {p5}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadSpeed()Ljava/lang/Float;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Float;->floatValue()F

    move-result p3

    mul-float/2addr p3, v0

    float-to-int p3, p3

    invoke-direct {p2, p3}, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;-><init>(I)V

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Upload:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;

    .line 12
    iput p6, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->VpnActive:I

    .line 13
    iget-object p2, p4, Lcom/speedchecker/android/sdk/Public/Server;->Domain:Ljava/lang/String;

    const-string p3, "loadingtest.com"

    invoke-virtual {p2, p3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 14
    iget-object p2, p4, Lcom/speedchecker/android/sdk/Public/Server;->Location:Lcom/speedchecker/android/sdk/Public/Server$Location;

    iget-object p2, p2, Lcom/speedchecker/android/sdk/Public/Server$Location;->City:Ljava/lang/String;

    iput-object p2, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->CDNPoP:Ljava/lang/String;

    .line 15
    :cond_0
    invoke-direct {p0, p1}, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->init(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;Landroid/content/Context;)V
    .locals 0

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    invoke-direct {p0, p2}, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->init(Landroid/content/Context;)V

    .line 5
    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->User:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;

    return-void
.end method

.method private init(Landroid/content/Context;)V
    .locals 2

    invoke-static {}, Lbz2;->t()Lbz2;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lbz2;->A(Landroid/content/Context;)Landroid/telephony/TelephonyManager;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/telephony/TelephonyManager;->getNetworkOperatorName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorName:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorCode:Ljava/lang/String;

    invoke-virtual {p1}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->IsoCountryCode:Ljava/lang/String;

    :cond_0
    sget-object p1, Landroid/os/Build;->BRAND:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceBrand:Ljava/lang/String;

    sget-object p1, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Device:Ljava/lang/String;

    sget-object p1, Landroid/os/Build;->HARDWARE:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceHardware:Ljava/lang/String;

    sget-object p1, Landroid/os/Build;->ID:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->BuildId:Ljava/lang/String;

    sget-object p1, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Manufacturer:Ljava/lang/String;

    sget-object p1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceModel:Ljava/lang/String;

    sget-object p1, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceProduct:Ljava/lang/String;

    new-instance p1, Landroid/telephony/cdma/CdmaCellLocation;

    invoke-direct {p1}, Landroid/telephony/cdma/CdmaCellLocation;-><init>()V

    invoke-virtual {p1}, Landroid/telephony/cdma/CdmaCellLocation;->getBaseStationId()I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceCdmaCellId:I

    new-instance p1, Landroid/telephony/gsm/GsmCellLocation;

    invoke-direct {p1}, Landroid/telephony/gsm/GsmCellLocation;-><init>()V

    invoke-virtual {p1}, Landroid/telephony/gsm/GsmCellLocation;->getCid()I

    move-result p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceGsmCellId:I

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorName:Ljava/lang/String;

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->CarrierName:Ljava/lang/String;

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorCode:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorCode:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v0, 0x3

    if-lt p1, v0, :cond_1

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorCode:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p1, v1, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->MobileCountryCode:Ljava/lang/String;

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorCode:Ljava/lang/String;

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    const/4 v1, 0x4

    if-lt p1, v1, :cond_1

    iget-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorCode:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->MobileNetworkCode:Ljava/lang/String;

    :cond_1
    return-void
.end method


# virtual methods
.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "downloadSpeed - "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Download:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", uploadSpeed - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Upload:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$Speed;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", pingResult - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Ping:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$PingResult;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", user - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->User:Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest$User;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", server - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Server:Lcom/speedchecker/android/sdk/Public/Server;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", networkOperatorCode - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorCode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", networkOperatorName - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->NetworkOperatorName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", device - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Device:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", deviceBrand - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceBrand:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", deviceHardware - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceHardware:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", deviceModel - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceModel:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", deviceProduct - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceProduct:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", deviceCdmaCellId - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceCdmaCellId:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", deviceGsmCellId - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->DeviceGsmCellId:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", build_id - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->BuildId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", manufacturer - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->Manufacturer:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", carrierName - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->CarrierName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", isoCountryCode - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->IsoCountryCode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", mobileCountryCode - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->MobileCountryCode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", mobileNetworkCode - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->MobileNetworkCode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", CDNPoP - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->CDNPoP:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", vpnActive - "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/Model/mobileTakenTest;->VpnActive:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
