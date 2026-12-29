.class public final Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
.super Lcom/google/protobuf/e;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/protos/Ilrd$IlrdEventOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/vungle/ads/internal/protos/Ilrd;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "IlrdEvent"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/google/protobuf/e;",
        "Lcom/vungle/ads/internal/protos/Ilrd$IlrdEventOrBuilder;"
    }
.end annotation


# static fields
.field private static final DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

.field public static final EVENT_UUID_FIELD_NUMBER:I = 0x1

.field public static final LIFETIME_REVENUE_FIELD_NUMBER:I = 0x10

.field public static final NETWORK_CREATIVE_ID_FIELD_NUMBER:I = 0xb

.field public static final NETWORK_FIELD_NUMBER:I = 0x9

.field public static final NETWORK_INSTANCE_NAME_FIELD_NUMBER:I = 0xc

.field public static final NETWORK_PLACEMENT_FIELD_NUMBER:I = 0xa

.field private static volatile PARSER:LWl1; = null
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "LWl1;"
        }
    .end annotation
.end field

.field public static final REVENUE_EVENT_FIELD_NUMBER:I = 0xf

.field public static final REVENUE_PRECISION_FIELD_NUMBER:I = 0xe

.field public static final REVENUE_USD_FIELD_NUMBER:I = 0xd

.field public static final SOURCE_AD_FORMAT_FIELD_NUMBER:I = 0x6

.field public static final SOURCE_AD_UNIT_ID_FIELD_NUMBER:I = 0x5

.field public static final SOURCE_EVENT_ID_FIELD_NUMBER:I = 0x4

.field public static final SOURCE_EXTRA_JSON_FIELD_NUMBER:I = 0x7

.field public static final SOURCE_FIELD_NUMBER:I = 0x3

.field public static final SOURCE_SDK_VERSION_FIELD_NUMBER:I = 0x8

.field public static final TS_MS_FIELD_NUMBER:I = 0x2


# instance fields
.field private eventUuid_:Ljava/lang/String;

.field private lifetimeRevenue_:D

.field private networkCreativeId_:Ljava/lang/String;

.field private networkInstanceName_:Ljava/lang/String;

.field private networkPlacement_:Ljava/lang/String;

.field private network_:Ljava/lang/String;

.field private revenueEvent_:Ljava/lang/String;

.field private revenuePrecision_:Ljava/lang/String;

.field private revenueUsd_:D

.field private sourceAdFormat_:Ljava/lang/String;

.field private sourceAdUnitId_:Ljava/lang/String;

.field private sourceEventId_:Ljava/lang/String;

.field private sourceExtraJson_:Ljava/lang/String;

.field private sourceSdkVersion_:Ljava/lang/String;

.field private source_:Ljava/lang/String;

.field private tsMs_:J


# direct methods
.method public static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-direct {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    const-class v1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v1, v0}, Lcom/google/protobuf/e;->registerDefaultInstance(Ljava/lang/Class;Lcom/google/protobuf/e;)V

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lcom/google/protobuf/e;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->eventUuid_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->source_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceEventId_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdUnitId_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdFormat_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceExtraJson_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceSdkVersion_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->network_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkPlacement_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkCreativeId_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkInstanceName_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenuePrecision_:Ljava/lang/String;

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueEvent_:Ljava/lang/String;

    return-void
.end method

.method public static synthetic access$000()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object v0
.end method

.method public static synthetic access$100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setEventUuid(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$1000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearSourceEventId()V

    return-void
.end method

.method public static synthetic access$1100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceEventIdBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$1200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceAdUnitId(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$1300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearSourceAdUnitId()V

    return-void
.end method

.method public static synthetic access$1400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceAdUnitIdBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$1500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceAdFormat(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$1600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearSourceAdFormat()V

    return-void
.end method

.method public static synthetic access$1700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceAdFormatBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$1800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceExtraJson(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$1900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearSourceExtraJson()V

    return-void
.end method

.method public static synthetic access$200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearEventUuid()V

    return-void
.end method

.method public static synthetic access$2000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceExtraJsonBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$2100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceSdkVersion(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$2200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearSourceSdkVersion()V

    return-void
.end method

.method public static synthetic access$2300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceSdkVersionBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$2400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setNetwork(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$2500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearNetwork()V

    return-void
.end method

.method public static synthetic access$2600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setNetworkBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$2700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setNetworkPlacement(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$2800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearNetworkPlacement()V

    return-void
.end method

.method public static synthetic access$2900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setNetworkPlacementBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setEventUuidBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$3000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setNetworkCreativeId(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$3100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearNetworkCreativeId()V

    return-void
.end method

.method public static synthetic access$3200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setNetworkCreativeIdBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$3300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setNetworkInstanceName(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$3400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearNetworkInstanceName()V

    return-void
.end method

.method public static synthetic access$3500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setNetworkInstanceNameBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$3600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;D)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setRevenueUsd(D)V

    return-void
.end method

.method public static synthetic access$3700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearRevenueUsd()V

    return-void
.end method

.method public static synthetic access$3800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setRevenuePrecision(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$3900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearRevenuePrecision()V

    return-void
.end method

.method public static synthetic access$400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;J)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setTsMs(J)V

    return-void
.end method

.method public static synthetic access$4000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setRevenuePrecisionBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$4100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setRevenueEvent(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$4200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearRevenueEvent()V

    return-void
.end method

.method public static synthetic access$4300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setRevenueEventBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$4400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;D)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setLifetimeRevenue(D)V

    return-void
.end method

.method public static synthetic access$4500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearLifetimeRevenue()V

    return-void
.end method

.method public static synthetic access$500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearTsMs()V

    return-void
.end method

.method public static synthetic access$600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSource(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic access$700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V
    .locals 0

    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->clearSource()V

    return-void
.end method

.method public static synthetic access$800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceBytes(Lus;)V

    return-void
.end method

.method public static synthetic access$900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->setSourceEventId(Ljava/lang/String;)V

    return-void
.end method

.method private clearEventUuid()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getEventUuid()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->eventUuid_:Ljava/lang/String;

    return-void
.end method

.method private clearLifetimeRevenue()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->lifetimeRevenue_:D

    return-void
.end method

.method private clearNetwork()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetwork()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->network_:Ljava/lang/String;

    return-void
.end method

.method private clearNetworkCreativeId()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkCreativeId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkCreativeId_:Ljava/lang/String;

    return-void
.end method

.method private clearNetworkInstanceName()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkInstanceName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkInstanceName_:Ljava/lang/String;

    return-void
.end method

.method private clearNetworkPlacement()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkPlacement()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkPlacement_:Ljava/lang/String;

    return-void
.end method

.method private clearRevenueEvent()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getRevenueEvent()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueEvent_:Ljava/lang/String;

    return-void
.end method

.method private clearRevenuePrecision()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getRevenuePrecision()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenuePrecision_:Ljava/lang/String;

    return-void
.end method

.method private clearRevenueUsd()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueUsd_:D

    return-void
.end method

.method private clearSource()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSource()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->source_:Ljava/lang/String;

    return-void
.end method

.method private clearSourceAdFormat()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceAdFormat()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdFormat_:Ljava/lang/String;

    return-void
.end method

.method private clearSourceAdUnitId()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceAdUnitId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdUnitId_:Ljava/lang/String;

    return-void
.end method

.method private clearSourceEventId()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceEventId()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceEventId_:Ljava/lang/String;

    return-void
.end method

.method private clearSourceExtraJson()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceExtraJson()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceExtraJson_:Ljava/lang/String;

    return-void
.end method

.method private clearSourceSdkVersion()V
    .locals 1

    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceSdkVersion()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceSdkVersion_:Ljava/lang/String;

    return-void
.end method

.method private clearTsMs()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->tsMs_:J

    return-void
.end method

.method public static getDefaultInstance()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object v0
.end method

.method public static newBuilder()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->createBuilder()LHf0;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    return-object v0
.end method

.method public static newBuilder(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    .line 2
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0, p0}, Lcom/google/protobuf/e;->createBuilder(Lcom/google/protobuf/e;)LHf0;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseDelimitedFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseDelimitedFrom(Ljava/io/InputStream;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseDelimitedFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom(Ldz;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 9
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ldz;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom(Ldz;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 10
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ldz;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 7
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom(Ljava/io/InputStream;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 8
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/io/InputStream;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/nio/ByteBuffer;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom(Ljava/nio/ByteBuffer;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 2
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Ljava/nio/ByteBuffer;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 3
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Lus;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom(Lus;LW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 4
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;Lus;LW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom([B)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 5
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;[B)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parseFrom([BLW40;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/google/protobuf/InvalidProtocolBufferException;
        }
    .end annotation

    .line 6
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p0, p1}, Lcom/google/protobuf/e;->parseFrom(Lcom/google/protobuf/e;[BLW40;)Lcom/google/protobuf/e;

    move-result-object p0

    check-cast p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object p0
.end method

.method public static parser()LWl1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LWl1;"
        }
    .end annotation

    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/google/protobuf/e;->getParserForType()LWl1;

    move-result-object v0

    return-object v0
.end method

.method private setEventUuid(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->eventUuid_:Ljava/lang/String;

    return-void
.end method

.method private setEventUuidBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->eventUuid_:Ljava/lang/String;

    return-void
.end method

.method private setLifetimeRevenue(D)V
    .locals 0

    iput-wide p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->lifetimeRevenue_:D

    return-void
.end method

.method private setNetwork(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->network_:Ljava/lang/String;

    return-void
.end method

.method private setNetworkBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->network_:Ljava/lang/String;

    return-void
.end method

.method private setNetworkCreativeId(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkCreativeId_:Ljava/lang/String;

    return-void
.end method

.method private setNetworkCreativeIdBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkCreativeId_:Ljava/lang/String;

    return-void
.end method

.method private setNetworkInstanceName(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkInstanceName_:Ljava/lang/String;

    return-void
.end method

.method private setNetworkInstanceNameBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkInstanceName_:Ljava/lang/String;

    return-void
.end method

.method private setNetworkPlacement(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkPlacement_:Ljava/lang/String;

    return-void
.end method

.method private setNetworkPlacementBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkPlacement_:Ljava/lang/String;

    return-void
.end method

.method private setRevenueEvent(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueEvent_:Ljava/lang/String;

    return-void
.end method

.method private setRevenueEventBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueEvent_:Ljava/lang/String;

    return-void
.end method

.method private setRevenuePrecision(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenuePrecision_:Ljava/lang/String;

    return-void
.end method

.method private setRevenuePrecisionBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenuePrecision_:Ljava/lang/String;

    return-void
.end method

.method private setRevenueUsd(D)V
    .locals 0

    iput-wide p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueUsd_:D

    return-void
.end method

.method private setSource(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->source_:Ljava/lang/String;

    return-void
.end method

.method private setSourceAdFormat(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdFormat_:Ljava/lang/String;

    return-void
.end method

.method private setSourceAdFormatBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdFormat_:Ljava/lang/String;

    return-void
.end method

.method private setSourceAdUnitId(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdUnitId_:Ljava/lang/String;

    return-void
.end method

.method private setSourceAdUnitIdBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdUnitId_:Ljava/lang/String;

    return-void
.end method

.method private setSourceBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->source_:Ljava/lang/String;

    return-void
.end method

.method private setSourceEventId(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceEventId_:Ljava/lang/String;

    return-void
.end method

.method private setSourceEventIdBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceEventId_:Ljava/lang/String;

    return-void
.end method

.method private setSourceExtraJson(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceExtraJson_:Ljava/lang/String;

    return-void
.end method

.method private setSourceExtraJsonBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceExtraJson_:Ljava/lang/String;

    return-void
.end method

.method private setSourceSdkVersion(Ljava/lang/String;)V
    .locals 0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceSdkVersion_:Ljava/lang/String;

    return-void
.end method

.method private setSourceSdkVersionBytes(Lus;)V
    .locals 1

    invoke-static {p1}, LE1;->checkByteStringIsUtf8(Lus;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Lny0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Lus;->s(Ljava/nio/charset/Charset;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceSdkVersion_:Ljava/lang/String;

    return-void
.end method

.method private setTsMs(J)V
    .locals 0

    iput-wide p1, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->tsMs_:J

    return-void
.end method


# virtual methods
.method public final dynamicMethod(LTf0;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 18

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    const/4 v1, 0x0

    packed-switch v0, :pswitch_data_0

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    invoke-direct {v0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    throw v0

    :pswitch_0
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->PARSER:LWl1;

    if-nez v0, :cond_1

    const-class v1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    monitor-enter v1

    :try_start_0
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->PARSER:LWl1;

    if-nez v0, :cond_0

    new-instance v0, LLf0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->PARSER:LWl1;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    return-object v0

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0

    :cond_1
    return-object v0

    :pswitch_1
    sget-object v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    return-object v0

    :pswitch_2
    new-instance v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    invoke-direct {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;-><init>(Lcom/vungle/ads/internal/protos/Ilrd$1;)V

    return-object v0

    :pswitch_3
    new-instance v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-direct {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;-><init>()V

    return-object v0

    :pswitch_4
    const-string v2, "eventUuid_"

    const-string v3, "tsMs_"

    const-string v4, "source_"

    const-string v5, "sourceEventId_"

    const-string v6, "sourceAdUnitId_"

    const-string v7, "sourceAdFormat_"

    const-string v8, "sourceExtraJson_"

    const-string v9, "sourceSdkVersion_"

    const-string v10, "network_"

    const-string v11, "networkPlacement_"

    const-string v12, "networkCreativeId_"

    const-string v13, "networkInstanceName_"

    const-string v14, "revenueUsd_"

    const-string v15, "revenuePrecision_"

    const-string v16, "revenueEvent_"

    const-string v17, "lifetimeRevenue_"

    filled-new-array/range {v2 .. v17}, [Ljava/lang/Object;

    move-result-object v0

    sget-object v1, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->DEFAULT_INSTANCE:Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    const-string v2, "\u0000\u0010\u0000\u0000\u0001\u0010\u0010\u0000\u0000\u0000\u0001\u0208\u0002\u0002\u0003\u0208\u0004\u0208\u0005\u0208\u0006\u0208\u0007\u0208\u0008\u0208\t\u0208\n\u0208\u000b\u0208\u000c\u0208\r\u0000\u000e\u0208\u000f\u0208\u0010\u0000"

    invoke-static {v1, v2, v0}, Lcom/google/protobuf/e;->newMessageInfo(LZZ0;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    return-object v0

    :pswitch_5
    return-object v1

    :pswitch_6
    const/4 v0, 0x1

    invoke-static {v0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v0

    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public getEventUuid()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->eventUuid_:Ljava/lang/String;

    return-object v0
.end method

.method public getEventUuidBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->eventUuid_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getLifetimeRevenue()D
    .locals 2

    iget-wide v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->lifetimeRevenue_:D

    return-wide v0
.end method

.method public getNetwork()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->network_:Ljava/lang/String;

    return-object v0
.end method

.method public getNetworkBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->network_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkCreativeId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkCreativeId_:Ljava/lang/String;

    return-object v0
.end method

.method public getNetworkCreativeIdBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkCreativeId_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkInstanceName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkInstanceName_:Ljava/lang/String;

    return-object v0
.end method

.method public getNetworkInstanceNameBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkInstanceName_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkPlacement()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkPlacement_:Ljava/lang/String;

    return-object v0
.end method

.method public getNetworkPlacementBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->networkPlacement_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getRevenueEvent()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueEvent_:Ljava/lang/String;

    return-object v0
.end method

.method public getRevenueEventBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueEvent_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getRevenuePrecision()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenuePrecision_:Ljava/lang/String;

    return-object v0
.end method

.method public getRevenuePrecisionBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenuePrecision_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getRevenueUsd()D
    .locals 2

    iget-wide v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->revenueUsd_:D

    return-wide v0
.end method

.method public getSource()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->source_:Ljava/lang/String;

    return-object v0
.end method

.method public getSourceAdFormat()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdFormat_:Ljava/lang/String;

    return-object v0
.end method

.method public getSourceAdFormatBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdFormat_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getSourceAdUnitId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdUnitId_:Ljava/lang/String;

    return-object v0
.end method

.method public getSourceAdUnitIdBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceAdUnitId_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getSourceBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->source_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getSourceEventId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceEventId_:Ljava/lang/String;

    return-object v0
.end method

.method public getSourceEventIdBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceEventId_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getSourceExtraJson()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceExtraJson_:Ljava/lang/String;

    return-object v0
.end method

.method public getSourceExtraJsonBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceExtraJson_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getSourceSdkVersion()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceSdkVersion_:Ljava/lang/String;

    return-object v0
.end method

.method public getSourceSdkVersionBytes()Lus;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->sourceSdkVersion_:Ljava/lang/String;

    invoke-static {v0}, Lus;->j(Ljava/lang/String;)Lrs;

    move-result-object v0

    return-object v0
.end method

.method public getTsMs()J
    .locals 2

    iget-wide v0, p0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->tsMs_:J

    return-wide v0
.end method
