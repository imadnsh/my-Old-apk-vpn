.class public Lcom/speedchecker/android/sdk/Public/SpeedTestResult;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    }
.end annotation


# static fields
.field private static final serialVersionUID:J


# instance fields
.field private RSSISamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public UserIP:Ljava/lang/String;

.field public UserISP:Ljava/lang/String;

.field public cellCoverageInfo:Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;

.field private cityName:Ljava/lang/String;

.field private connectionType:Ljava/lang/Integer;

.field private connectionTypeHuman:Ljava/lang/String;

.field private crossTrafficStatsErrors:Ljava/lang/String;

.field private dateInMillis:J

.field private deviceInfo:Ljava/lang/String;

.field private downloadCrossTrafficSpeed:Ljava/lang/Float;

.field private downloadCrossTrafficTransferredMb:Ljava/lang/Float;

.field private downloadSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private downloadSpeed:Ljava/lang/Float;

.field private downloadThreadsUsed:Ljava/lang/Integer;

.field private downloadTransferredMb:D

.field private downloadUsedThreadSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field public indoorOutdoorStatus:Ljava/lang/Integer;

.field private jitter:Ljava/lang/Integer;

.field private length:J

.field private linkSpeedSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private locationAccuracy:Ljava/lang/Float;

.field private locationAltitude:Ljava/lang/Double;

.field private locationLatitude:Ljava/lang/Float;

.field private locationLongitude:Ljava/lang/Float;

.field private locationSpeed:Ljava/lang/Float;

.field public locationTime:Ljava/lang/Long;

.field private packetLoss:Ljava/lang/Double;

.field private packetLossDL:Ljava/lang/Double;

.field private packetLossUL:Ljava/lang/Double;

.field private ping:Ljava/lang/Integer;

.field private pingToRouterSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private preTestPingSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation
.end field

.field private sCellInfoList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;",
            ">;"
        }
    .end annotation
.end field

.field private server:Lcom/speedchecker/android/sdk/Public/Server;

.field private serverInfo:Ljava/lang/String;

.field private testOptions:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

.field private testUUID:Ljava/lang/String;

.field private uploadCrossTrafficSpeed:Ljava/lang/Float;

.field private uploadCrossTrafficTransferredMb:Ljava/lang/Float;

.field private uploadSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private uploadSpeed:Ljava/lang/Float;

.field private uploadThreadsUsed:Ljava/lang/Integer;

.field private uploadTransferredMb:D

.field private uploadUsedThreadSamples:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LgY1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;-><init>()V

    return-void
.end method

.method public static synthetic access$1002(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Double;)Ljava/lang/Double;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->packetLossDL:Ljava/lang/Double;

    return-object p1
.end method

.method public static synthetic access$102(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->testUUID:Ljava/lang/String;

    return-object p1
.end method

.method public static synthetic access$1102(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Double;)Ljava/lang/Double;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->packetLossUL:Ljava/lang/Double;

    return-object p1
.end method

.method public static synthetic access$1202(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;D)D
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadTransferredMb:D

    return-wide p1
.end method

.method public static synthetic access$1302(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;D)D
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadTransferredMb:D

    return-wide p1
.end method

.method public static synthetic access$1402(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;J)J
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->dateInMillis:J

    return-wide p1
.end method

.method public static synthetic access$1502(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Lcom/speedchecker/android/sdk/Public/Server;)Lcom/speedchecker/android/sdk/Public/Server;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->server:Lcom/speedchecker/android/sdk/Public/Server;

    return-object p1
.end method

.method public static synthetic access$1602(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->serverInfo:Ljava/lang/String;

    return-object p1
.end method

.method public static synthetic access$1702(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;J)J
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->length:J

    return-wide p1
.end method

.method public static synthetic access$1802(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadSamples:Ljava/util/ArrayList;

    return-object p1
.end method

.method public static synthetic access$1902(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadSamples:Ljava/util/ArrayList;

    return-object p1
.end method

.method public static synthetic access$2002(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->linkSpeedSamples:Ljava/util/ArrayList;

    return-object p1
.end method

.method public static synthetic access$202(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->connectionType:Ljava/lang/Integer;

    return-object p1
.end method

.method public static synthetic access$2102(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->pingToRouterSamples:Ljava/util/ArrayList;

    return-object p1
.end method

.method public static synthetic access$2202(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->RSSISamples:Ljava/util/ArrayList;

    return-object p1
.end method

.method public static synthetic access$2302(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadCrossTrafficSpeed:Ljava/lang/Float;

    return-object p1
.end method

.method public static synthetic access$2402(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadCrossTrafficSpeed:Ljava/lang/Float;

    return-object p1
.end method

.method public static synthetic access$2502(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadCrossTrafficTransferredMb:Ljava/lang/Float;

    return-object p1
.end method

.method public static synthetic access$2602(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadCrossTrafficTransferredMb:Ljava/lang/Float;

    return-object p1
.end method

.method public static synthetic access$2702(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->crossTrafficStatsErrors:Ljava/lang/String;

    return-object p1
.end method

.method public static synthetic access$2802(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadThreadsUsed:Ljava/lang/Integer;

    return-object p1
.end method

.method public static synthetic access$2902(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadThreadsUsed:Ljava/lang/Integer;

    return-object p1
.end method

.method public static synthetic access$3002(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->testOptions:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    return-object p1
.end method

.method public static synthetic access$302(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->connectionTypeHuman:Ljava/lang/String;

    return-object p1
.end method

.method public static synthetic access$3102(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->jitter:Ljava/lang/Integer;

    return-object p1
.end method

.method public static synthetic access$3202(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->preTestPingSamples:Ljava/util/ArrayList;

    return-object p1
.end method

.method public static synthetic access$3302(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadUsedThreadSamples:Ljava/util/ArrayList;

    return-object p1
.end method

.method public static synthetic access$3402(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadUsedThreadSamples:Ljava/util/ArrayList;

    return-object p1
.end method

.method public static synthetic access$3502(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->deviceInfo:Ljava/lang/String;

    return-object p1
.end method

.method public static synthetic access$3602(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/List;)Ljava/util/List;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->sCellInfoList:Ljava/util/List;

    return-object p1
.end method

.method public static synthetic access$3702(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->cityName:Ljava/lang/String;

    return-object p1
.end method

.method public static synthetic access$402(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadSpeed:Ljava/lang/Float;

    return-object p1
.end method

.method public static synthetic access$502(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadSpeed:Ljava/lang/Float;

    return-object p1
.end method

.method public static synthetic access$602(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->ping:Ljava/lang/Integer;

    return-object p1
.end method

.method public static synthetic access$702(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationLongitude:Ljava/lang/Float;

    return-object p1
.end method

.method public static synthetic access$802(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationLatitude:Ljava/lang/Float;

    return-object p1
.end method

.method public static synthetic access$902(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Double;)Ljava/lang/Double;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->packetLoss:Ljava/lang/Double;

    return-object p1
.end method


# virtual methods
.method public getCityName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->cityName:Ljava/lang/String;

    return-object v0
.end method

.method public getConnectionType()Ljava/lang/Integer;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->connectionType:Ljava/lang/Integer;

    return-object v0
.end method

.method public getConnectionTypeHuman()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->connectionTypeHuman:Ljava/lang/String;

    return-object v0
.end method

.method public getConnectionTypeId()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->connectionType:Ljava/lang/Integer;

    return-object v0
.end method

.method public getCrossTrafficStatsErrors()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->crossTrafficStatsErrors:Ljava/lang/String;

    return-object v0
.end method

.method public getDate()Ljava/util/Date;
    .locals 3

    new-instance v0, Ljava/util/Date;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->dateInMillis:J

    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    return-object v0
.end method

.method public getDeviceInfo()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->deviceInfo:Ljava/lang/String;

    return-object v0
.end method

.method public getDownloadCrossTrafficSpeed()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadCrossTrafficSpeed:Ljava/lang/Float;

    return-object v0
.end method

.method public getDownloadCrossTrafficTransferredMb()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadCrossTrafficTransferredMb:Ljava/lang/Float;

    return-object v0
.end method

.method public getDownloadSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getDownloadSpeed()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadSpeed:Ljava/lang/Float;

    return-object v0
.end method

.method public getDownloadThreadsUsed()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadThreadsUsed:Ljava/lang/Integer;

    return-object v0
.end method

.method public getDownloadTransferredMb()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadTransferredMb:D

    return-wide v0
.end method

.method public getDownloadUsedThreadSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadUsedThreadSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getJitter()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->jitter:Ljava/lang/Integer;

    return-object v0
.end method

.method public getLength()J
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->length:J

    return-wide v0
.end method

.method public getLinkSpeedSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->linkSpeedSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getLocationAccuracy()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationAccuracy:Ljava/lang/Float;

    return-object v0
.end method

.method public getLocationAltitude()Ljava/lang/Double;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationAltitude:Ljava/lang/Double;

    return-object v0
.end method

.method public getLocationLatitude()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationLatitude:Ljava/lang/Float;

    return-object v0
.end method

.method public getLocationLongitude()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationLongitude:Ljava/lang/Float;

    return-object v0
.end method

.method public getLocationSpeed()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationSpeed:Ljava/lang/Float;

    return-object v0
.end method

.method public getPacketLoss()Ljava/lang/Double;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->packetLoss:Ljava/lang/Double;

    return-object v0
.end method

.method public getPacketLossDL()Ljava/lang/Double;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->packetLossDL:Ljava/lang/Double;

    return-object v0
.end method

.method public getPacketLossUL()Ljava/lang/Double;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->packetLossUL:Ljava/lang/Double;

    return-object v0
.end method

.method public getPing()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->ping:Ljava/lang/Integer;

    return-object v0
.end method

.method public getPingToRouterSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->pingToRouterSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getPreTestPingSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Float;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->preTestPingSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getRSSISamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->RSSISamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getServer()Lcom/speedchecker/android/sdk/Public/Server;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->server:Lcom/speedchecker/android/sdk/Public/Server;

    return-object v0
.end method

.method public getServerInfo()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->serverInfo:Ljava/lang/String;

    return-object v0
.end method

.method public getTestOptions()Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->testOptions:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    return-object v0
.end method

.method public getTestUUID()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->testUUID:Ljava/lang/String;

    return-object v0
.end method

.method public getUploadCrossTrafficSpeed()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadCrossTrafficSpeed:Ljava/lang/Float;

    return-object v0
.end method

.method public getUploadCrossTrafficTransferredMb()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadCrossTrafficTransferredMb:Ljava/lang/Float;

    return-object v0
.end method

.method public getUploadSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getUploadSpeed()Ljava/lang/Float;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadSpeed:Ljava/lang/Float;

    return-object v0
.end method

.method public getUploadThreadsUsed()Ljava/lang/Integer;
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadThreadsUsed:Ljava/lang/Integer;

    return-object v0
.end method

.method public getUploadTransferredMb()D
    .locals 2

    iget-wide v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadTransferredMb:D

    return-wide v0
.end method

.method public getUploadUsedThreadSamples()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadUsedThreadSamples:Ljava/util/ArrayList;

    return-object v0
.end method

.method public getsCellInfoList()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->sCellInfoList:Ljava/util/List;

    return-object v0
.end method

.method public hasDownloadSpeed()Z
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadSpeed:Ljava/lang/Float;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public hasPing()Z
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->ping:Ljava/lang/Integer;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public hasServerInfo()Z
    .locals 2

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->serverInfo:Ljava/lang/String;

    if-eqz v0, :cond_0

    const-string v1, ""

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public hasUploadSpeed()Z
    .locals 1

    iget-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadSpeed:Ljava/lang/Float;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public isDownloadSpeedValid()Z
    .locals 2

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getDownloadSpeed()Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public isPingValid()Z
    .locals 1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getPing()Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public isServerValid()Z
    .locals 1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getServer()Lcom/speedchecker/android/sdk/Public/Server;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public isUploadSpeedValid()Z
    .locals 2

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->getUploadSpeed()Ljava/lang/Float;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Float;->floatValue()F

    move-result v0

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public isValid()Z
    .locals 1

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->isServerValid()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->isPingValid()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->isDownloadSpeedValid()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->isUploadSpeedValid()Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public setLocationAccuracy(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationAccuracy:Ljava/lang/Float;

    return-void
.end method

.method public setLocationAltitude(Ljava/lang/Double;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationAltitude:Ljava/lang/Double;

    return-void
.end method

.method public setLocationLatitude(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationLatitude:Ljava/lang/Float;

    return-void
.end method

.method public setLocationLongitude(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationLongitude:Ljava/lang/Float;

    return-void
.end method

.method public setLocationSpeed(Ljava/lang/Float;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationSpeed:Ljava/lang/Float;

    return-void
.end method

.method public setPacketLoss(Ljava/lang/Double;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->packetLoss:Ljava/lang/Double;

    return-void
.end method

.method public setPing(I)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->ping:Ljava/lang/Integer;

    return-void
.end method

.method public setTestUUID(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->testUUID:Ljava/lang/String;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "SpeedTestResult{dateInMillis="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->dateInMillis:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", downloadSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadSpeed:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", uploadSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadSpeed:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", downloadTransferredMb="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadTransferredMb:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", uploadTransferredMb="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadTransferredMb:D

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string v1, ", ping="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->ping:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", jitter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->jitter:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", connectionType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->connectionType:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", connectionTypeHuman=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->connectionTypeHuman:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', serverInfo=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->serverInfo:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', locationLatitude="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationLatitude:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", locationAltitude="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationAltitude:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", locationLongitude="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationLongitude:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", locationAccuracy="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationAccuracy:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", locationSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->locationSpeed:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", server="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->server:Lcom/speedchecker/android/sdk/Public/Server;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", length="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->length:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", downloadCrossTrafficSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadCrossTrafficSpeed:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", uploadCrossTrafficSpeed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadCrossTrafficSpeed:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", downloadCrossTrafficTransferredMb="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadCrossTrafficTransferredMb:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", uploadCrossTrafficTransferredMb="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadCrossTrafficTransferredMb:Ljava/lang/Float;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", crossTrafficStatsErrors=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->crossTrafficStatsErrors:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', downloadSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", uploadSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", linkSpeedSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->linkSpeedSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", pingToRouterSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->pingToRouterSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", RSSISamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->RSSISamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", preTestPingSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->preTestPingSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", downloadUsedThreadSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadUsedThreadSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", uploadUsedThreadSamples="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadUsedThreadSamples:Ljava/util/ArrayList;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", downloadThreadsUsed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->downloadThreadsUsed:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", uploadThreadsUsed="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->uploadThreadsUsed:Ljava/lang/Integer;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", testOptions="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->testOptions:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", deviceInfo=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->deviceInfo:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', packetLoss="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->packetLoss:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", cityName=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->cityName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\', sCellInfoList=\'"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->sCellInfoList:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->toArray()[Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\'}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
