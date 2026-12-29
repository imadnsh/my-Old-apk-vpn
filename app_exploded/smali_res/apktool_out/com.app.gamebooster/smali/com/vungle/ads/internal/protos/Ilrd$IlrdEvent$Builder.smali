.class public final Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
.super LHf0;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/protos/Ilrd$IlrdEventOrBuilder;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Builder"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LHf0;",
        "Lcom/vungle/ads/internal/protos/Ilrd$IlrdEventOrBuilder;"
    }
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 1

    .line 2
    invoke-static {}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$000()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    move-result-object v0

    invoke-direct {p0, v0}, LHf0;-><init>(Lcom/google/protobuf/e;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/vungle/ads/internal/protos/Ilrd$1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;-><init>()V

    return-void
.end method


# virtual methods
.method public clearEventUuid()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearLifetimeRevenue()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$4500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearNetwork()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearNetworkCreativeId()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearNetworkInstanceName()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearNetworkPlacement()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearRevenueEvent()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$4200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearRevenuePrecision()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearRevenueUsd()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearSource()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearSourceAdFormat()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearSourceAdUnitId()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearSourceEventId()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearSourceExtraJson()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearSourceSdkVersion()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public clearTsMs()Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;)V

    return-object p0
.end method

.method public getEventUuid()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getEventUuid()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getEventUuidBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getEventUuidBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getLifetimeRevenue()D
    .locals 2

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getLifetimeRevenue()D

    move-result-wide v0

    return-wide v0
.end method

.method public getNetwork()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetwork()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkCreativeId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkCreativeId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkCreativeIdBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkCreativeIdBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkInstanceName()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkInstanceName()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkInstanceNameBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkInstanceNameBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkPlacement()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkPlacement()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getNetworkPlacementBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getNetworkPlacementBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getRevenueEvent()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getRevenueEvent()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getRevenueEventBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getRevenueEventBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getRevenuePrecision()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getRevenuePrecision()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getRevenuePrecisionBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getRevenuePrecisionBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getRevenueUsd()D
    .locals 2

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getRevenueUsd()D

    move-result-wide v0

    return-wide v0
.end method

.method public getSource()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSource()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getSourceAdFormat()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceAdFormat()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getSourceAdFormatBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceAdFormatBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getSourceAdUnitId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceAdUnitId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getSourceAdUnitIdBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceAdUnitIdBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getSourceBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getSourceEventId()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceEventId()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getSourceEventIdBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceEventIdBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getSourceExtraJson()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceExtraJson()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getSourceExtraJsonBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceExtraJsonBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getSourceSdkVersion()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceSdkVersion()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getSourceSdkVersionBytes()Lus;
    .locals 1

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getSourceSdkVersionBytes()Lus;

    move-result-object v0

    return-object v0
.end method

.method public getTsMs()J
    .locals 2

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->getTsMs()J

    move-result-wide v0

    return-wide v0
.end method

.method public setEventUuid(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setEventUuidBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setLifetimeRevenue(D)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$4400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;D)V

    return-object p0
.end method

.method public setNetwork(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setNetworkBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setNetworkCreativeId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setNetworkCreativeIdBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setNetworkInstanceName(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setNetworkInstanceNameBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setNetworkPlacement(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setNetworkPlacementBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setRevenueEvent(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$4100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setRevenueEventBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$4300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setRevenuePrecision(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setRevenuePrecisionBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$4000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setRevenueUsd(D)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$3600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;D)V

    return-object p0
.end method

.method public setSource(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$600(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setSourceAdFormat(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1500(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setSourceAdFormatBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1700(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setSourceAdUnitId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1200(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setSourceAdUnitIdBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setSourceBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setSourceEventId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$900(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setSourceEventIdBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setSourceExtraJson(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$1800(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setSourceExtraJsonBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2000(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setSourceSdkVersion(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2100(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Ljava/lang/String;)V

    return-object p0
.end method

.method public setSourceSdkVersionBytes(Lus;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$2300(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;Lus;)V

    return-object p0
.end method

.method public setTsMs(J)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 1

    invoke-virtual {p0}, LHf0;->copyOnWrite()V

    iget-object v0, p0, LHf0;->instance:Lcom/google/protobuf/e;

    check-cast v0, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;->access$400(Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent;J)V

    return-object p0
.end method
