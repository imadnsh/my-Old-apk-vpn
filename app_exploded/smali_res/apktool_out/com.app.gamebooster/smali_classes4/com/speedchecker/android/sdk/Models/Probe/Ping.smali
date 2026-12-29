.class public Lcom/speedchecker/android/sdk/Models/Probe/Ping;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public Address:Ljava/lang/String;

.field public AveragePing:D

.field public Error:Ljava/lang/String;

.field public Hostname:Ljava/lang/String;

.field public MaxPing:D

.field public MinPing:D

.field public PingTimes:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field public RTTL:Ljava/lang/String;

.field public Received:I

.field public ReplyAddress:Ljava/lang/String;

.field public ReplyHostname:Ljava/lang/String;

.field public Result:Ljava/lang/String;

.field public Sent:I

.field public StandardDeviation:D

.field public Statistics:Ljava/lang/String;

.field public Status:Ljava/lang/String;

.field public Times:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field public outOfOrderCount:I

.field public packetDiscard:D


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Address:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Hostname:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->ReplyAddress:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->ReplyHostname:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->RTTL:Ljava/lang/String;

    new-instance v1, Ljava/util/Vector;

    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Times:Ljava/util/List;

    new-instance v1, Ljava/util/Vector;

    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    iput-object v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->PingTimes:Ljava/util/List;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Statistics:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Status:Ljava/lang/String;

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Result:Ljava/lang/String;

    const-wide/high16 v1, -0x4010000000000000L    # -1.0

    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->MinPing:D

    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->AveragePing:D

    iput-wide v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->MaxPing:D

    const/4 v1, 0x0

    iput v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Sent:I

    iput v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Received:I

    iput-object v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->Error:Ljava/lang/String;

    iput v1, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->outOfOrderCount:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/speedchecker/android/sdk/Models/Probe/Ping;->packetDiscard:D

    return-void
.end method
