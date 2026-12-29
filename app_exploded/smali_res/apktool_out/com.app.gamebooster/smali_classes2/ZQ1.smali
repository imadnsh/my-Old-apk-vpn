.class public final synthetic LZQ1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lte0;


# instance fields
.field public final synthetic a:I


# direct methods
.method public synthetic constructor <init>(I)V
    .locals 0

    iput p1, p0, LZQ1;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke()Ljava/lang/Object;
    .locals 1

    iget v0, p0, LZQ1;->a:I

    packed-switch v0, :pswitch_data_0

    sget-object v0, Lo72;->a:LYC;

    const/4 v0, 0x0

    return-object v0

    :pswitch_0
    invoke-static {}, Lcom/ironsource/T;->m()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_1
    invoke-static {}, Lcom/ironsource/T;->l()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_2
    invoke-static {}, Lcom/ironsource/T;->h()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_3
    invoke-static {}, Lcom/ironsource/T;->k()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_4
    invoke-static {}, Lcom/ironsource/T;->j()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_5
    invoke-static {}, Lcom/ironsource/T;->i()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    return-object v0

    :pswitch_6
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->N()Lcom/unity3d/ads/core/domain/privacy/FlattenerRulesUseCase;

    move-result-object v0

    return-object v0

    :pswitch_7
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->Q2()Lcom/unity3d/ads/core/domain/privacy/FlattenerRulesUseCase;

    move-result-object v0

    return-object v0

    :pswitch_8
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->u2()Lcom/unity3d/ads/core/domain/events/UniversalRequestTtlValidator;

    move-result-object v0

    return-object v0

    :pswitch_9
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->t()Lcom/unity3d/ads/core/domain/events/HandleGatewayEventResponse;

    move-result-object v0

    return-object v0

    :pswitch_a
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->A1()Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventBatchRequest;

    move-result-object v0

    return-object v0

    :pswitch_b
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->P1()Lcom/unity3d/ads/core/domain/events/GetAdRevenueEventData;

    move-result-object v0

    return-object v0

    :pswitch_c
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->Y1()Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    move-result-object v0

    return-object v0

    :pswitch_d
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->S1()Lcom/unity3d/ads/core/domain/GetByteStringId;

    move-result-object v0

    return-object v0

    :pswitch_e
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->y1()Lcom/unity3d/ads/core/data/repository/OperativeEventRepository;

    move-result-object v0

    return-object v0

    :pswitch_f
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->R0()Lcom/unity3d/ads/core/data/repository/AdRevenueRepository;

    move-result-object v0

    return-object v0

    :pswitch_10
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->r2()Lcom/unity3d/ads/core/data/repository/TransactionEventRepository;

    move-result-object v0

    return-object v0

    :pswitch_11
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->d2()Lcom/unity3d/ads/core/domain/MediationProviderParser;

    move-result-object v0

    return-object v0

    :pswitch_12
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->j0()Lcom/unity3d/ads/core/domain/GetAssetFileName;

    move-result-object v0

    return-object v0

    :pswitch_13
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->n1()Lcom/unity3d/ads/core/domain/GetCacheDirectory;

    move-result-object v0

    return-object v0

    :pswitch_14
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->j()Lcom/unity3d/ads/core/data/repository/AdRepository;

    move-result-object v0

    return-object v0

    :pswitch_15
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->T0()Lcom/unity3d/ads/core/data/manager/StorageManager;

    move-result-object v0

    return-object v0

    :pswitch_16
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->p3()Lcom/unity3d/ads/core/data/manager/SDKPropertiesManager;

    move-result-object v0

    return-object v0

    :pswitch_17
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->j2()Lcom/unity3d/ads/core/data/manager/OmidManager;

    move-result-object v0

    return-object v0

    :pswitch_18
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->k()Lcom/unity3d/ads/core/domain/RemoveUrlQuery;

    move-result-object v0

    return-object v0

    :pswitch_19
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->m2()Lcom/unity3d/ads/core/domain/CreateFile;

    move-result-object v0

    return-object v0

    :pswitch_1a
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->R2()Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;

    move-result-object v0

    return-object v0

    :pswitch_1b
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->i3()Lcom/unity3d/ads/core/data/datasource/AnalyticsDataSource;

    move-result-object v0

    return-object v0

    :pswitch_1c
    invoke-static {}, Lcom/unity3d/services/core/di/ServiceProvider;->X2()Lcom/unity3d/ads/core/data/datasource/TcfDataSource;

    move-result-object v0

    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
