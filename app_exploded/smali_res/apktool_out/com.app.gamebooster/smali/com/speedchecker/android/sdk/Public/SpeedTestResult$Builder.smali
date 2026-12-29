.class public Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/speedchecker/android/sdk/Public/SpeedTestResult;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "Builder"
.end annotation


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

.field private cellCoverageInfo:Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;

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

.field private indoorOutdoorStatus:Ljava/lang/Integer;

.field private jitter:Ljava/lang/Integer;

.field private latitude:F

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

.field private longitude:F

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

.field private testOptions:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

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

.field private userIP:Ljava/lang/String;

.field private userISP:Ljava/lang/String;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public RSSISamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->RSSISamples:Ljava/util/ArrayList;

    return-object p0
.end method

.method public build()Lcom/speedchecker/android/sdk/Public/SpeedTestResult;
    .locals 3

    new-instance v0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;-><init>(LgY1;)V

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->indoorOutdoorStatus:Ljava/lang/Integer;

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->indoorOutdoorStatus:Ljava/lang/Integer;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$102(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->userIP:Ljava/lang/String;

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->UserIP:Ljava/lang/String;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->userISP:Ljava/lang/String;

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->UserISP:Ljava/lang/String;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->connectionType:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$202(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->connectionTypeHuman:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$302(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadSpeed:Ljava/lang/Float;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$402(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadSpeed:Ljava/lang/Float;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$502(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->ping:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$602(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->longitude:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$702(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;

    iget v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->latitude:F

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$802(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLoss:Ljava/lang/Double;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$902(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Double;)Ljava/lang/Double;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLossDL:Ljava/lang/Double;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1002(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Double;)Ljava/lang/Double;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLossUL:Ljava/lang/Double;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1102(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Double;)Ljava/lang/Double;

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadTransferredMb:D

    invoke-static {v0, v1, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1202(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;D)D

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadTransferredMb:D

    invoke-static {v0, v1, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1302(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;D)D

    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->dateInMillis:J

    invoke-static {v0, v1, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1402(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;J)J

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->cellCoverageInfo:Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;

    iput-object v1, v0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->cellCoverageInfo:Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->server:Lcom/speedchecker/android/sdk/Public/Server;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1502(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Lcom/speedchecker/android/sdk/Public/Server;)Lcom/speedchecker/android/sdk/Public/Server;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->server:Lcom/speedchecker/android/sdk/Public/Server;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lcom/speedchecker/android/sdk/Public/Server;->printInfo()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1602(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;

    :cond_0
    iget-wide v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->length:J

    invoke-static {v0, v1, v2}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1702(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;J)J

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadSamples:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1802(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadSamples:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$1902(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->linkSpeedSamples:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2002(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->pingToRouterSamples:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2102(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->RSSISamples:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2202(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadCrossTrafficSpeed:Ljava/lang/Float;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2302(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadCrossTrafficSpeed:Ljava/lang/Float;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2402(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadCrossTrafficTransferredMb:Ljava/lang/Float;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2502(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadCrossTrafficTransferredMb:Ljava/lang/Float;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2602(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Float;)Ljava/lang/Float;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->crossTrafficStatsErrors:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2702(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadThreadsUsed:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2802(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadThreadsUsed:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$2902(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->testOptions:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$3002(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->jitter:Ljava/lang/Integer;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$3102(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/Integer;)Ljava/lang/Integer;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->preTestPingSamples:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$3202(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadUsedThreadSamples:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$3302(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadUsedThreadSamples:Ljava/util/ArrayList;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$3402(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/ArrayList;)Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->deviceInfo:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$3502(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->sCellInfoList:Ljava/util/List;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$3602(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/util/List;)Ljava/util/List;

    iget-object v1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->cityName:Ljava/lang/String;

    invoke-static {v0, v1}, Lcom/speedchecker/android/sdk/Public/SpeedTestResult;->access$3702(Lcom/speedchecker/android/sdk/Public/SpeedTestResult;Ljava/lang/String;)Ljava/lang/String;

    return-object v0
.end method

.method public cellCoverageInfo(Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->cellCoverageInfo:Lcom/speedchecker/android/sdk/Public/Model/CellCoverageInfo;

    return-object p0
.end method

.method public cellInfoList(Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/speedchecker/android/sdk/Public/Model/SCellInfo;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->sCellInfoList:Ljava/util/List;

    return-object p0
.end method

.method public cityName(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->cityName:Ljava/lang/String;

    return-object p0
.end method

.method public connectionType(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->connectionType:Ljava/lang/Integer;

    return-object p0
.end method

.method public connectionTypeHuman(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->connectionTypeHuman:Ljava/lang/String;

    return-object p0
.end method

.method public crossTrafficStatsErrors(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->crossTrafficStatsErrors:Ljava/lang/String;

    return-object p0
.end method

.method public date(Ljava/util/Date;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 2

    invoke-virtual {p1}, Ljava/util/Date;->getTime()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->dateInMillis:J

    return-object p0
.end method

.method public deviceInfo(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->deviceInfo:Ljava/lang/String;

    return-object p0
.end method

.method public downloadCrossTrafficSpeed(Ljava/lang/Float;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadCrossTrafficSpeed:Ljava/lang/Float;

    return-object p0
.end method

.method public downloadCrossTrafficTransferredMb(Ljava/lang/Float;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadCrossTrafficTransferredMb:Ljava/lang/Float;

    return-object p0
.end method

.method public downloadSamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadSamples:Ljava/util/ArrayList;

    return-object p0
.end method

.method public downloadSpeed(F)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadSpeed:Ljava/lang/Float;

    return-object p0
.end method

.method public downloadThreadsUsed(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadThreadsUsed:Ljava/lang/Integer;

    return-object p0
.end method

.method public downloadTransferredMb(D)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadTransferredMb:D

    return-object p0
.end method

.method public downloadUsedThreadSamples(Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->downloadUsedThreadSamples:Ljava/util/ArrayList;

    return-object p0
.end method

.method public indoorOutdoorStatus(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->indoorOutdoorStatus:Ljava/lang/Integer;

    return-object p0
.end method

.method public jitter(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->jitter:Ljava/lang/Integer;

    return-object p0
.end method

.method public latitude(D)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    double-to-float p1, p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->latitude:F

    return-object p0
.end method

.method public length(J)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->length:J

    return-object p0
.end method

.method public linkSpeedSamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->linkSpeedSamples:Ljava/util/ArrayList;

    return-object p0
.end method

.method public longitude(D)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    double-to-float p1, p1

    iput p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->longitude:F

    return-object p0
.end method

.method public packetLoss(Ljava/lang/Double;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLoss:Ljava/lang/Double;

    return-object p0
.end method

.method public packetLossDL(Ljava/lang/Double;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLossDL:Ljava/lang/Double;

    return-object p0
.end method

.method public packetLossUL(Ljava/lang/Double;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->packetLossUL:Ljava/lang/Double;

    return-object p0
.end method

.method public ping(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->ping:Ljava/lang/Integer;

    return-object p0
.end method

.method public pingToRouterSamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Double;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->pingToRouterSamples:Ljava/util/ArrayList;

    return-object p0
.end method

.method public preTestPingSamples(Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Float;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->preTestPingSamples:Ljava/util/ArrayList;

    return-object p0
.end method

.method public setUserIP(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->userIP:Ljava/lang/String;

    return-object p0
.end method

.method public setUserISP(Ljava/lang/String;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->userISP:Ljava/lang/String;

    return-object p0
.end method

.method public targetServer(Lcom/speedchecker/android/sdk/Public/Server;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1

    new-instance v0, Lcom/speedchecker/android/sdk/Public/Server;

    invoke-direct {v0, p1}, Lcom/speedchecker/android/sdk/Public/Server;-><init>(Lcom/speedchecker/android/sdk/Public/Server;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->server:Lcom/speedchecker/android/sdk/Public/Server;

    return-object p0
.end method

.method public testOptions(Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->testOptions:Lcom/speedchecker/android/sdk/Public/SpeedTestOptions;

    return-object p0
.end method

.method public uploadCrossTrafficSpeed(Ljava/lang/Float;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadCrossTrafficSpeed:Ljava/lang/Float;

    return-object p0
.end method

.method public uploadCrossTrafficTransferredMb(Ljava/lang/Float;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadCrossTrafficTransferredMb:Ljava/lang/Float;

    return-object p0
.end method

.method public uploadSamples(Ljava/util/ArrayList;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/lang/Long;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadSamples:Ljava/util/ArrayList;

    return-object p0
.end method

.method public uploadSpeed(F)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadSpeed:Ljava/lang/Float;

    return-object p0
.end method

.method public uploadThreadsUsed(Ljava/lang/Integer;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-object p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadThreadsUsed:Ljava/lang/Integer;

    return-object p0
.end method

.method public uploadTransferredMb(D)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 0

    iput-wide p1, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadTransferredMb:D

    return-object p0
.end method

.method public uploadUsedThreadSamples(Ljava/util/List;)Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;)",
            "Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;"
        }
    .end annotation

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Public/SpeedTestResult$Builder;->uploadUsedThreadSamples:Ljava/util/ArrayList;

    return-object p0
.end method
