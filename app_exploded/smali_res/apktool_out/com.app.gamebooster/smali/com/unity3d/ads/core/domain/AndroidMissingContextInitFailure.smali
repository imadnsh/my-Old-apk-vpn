.class public final Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\u0008\u0008\u0010\tJ\u0017\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000b\u001a\u00020\nH\u0002\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u000c2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0086\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J\u001a\u0010\u0011\u001a\u00020\u000c2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0013H\u0086\u0002\u00a2\u0006\u0004\u0008\u0011\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;",
        "",
        "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;",
        "diagnosticEventRepository",
        "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;",
        "getDiagnosticEventRequest",
        "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;",
        "lifecycleDataSource",
        "<init>",
        "(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;)V",
        "",
        "isNewApi",
        "LTi2;",
        "reportFailure",
        "(Z)V",
        "Lcom/unity3d/ads/IUnityAdsInitializationListener;",
        "listener",
        "invoke",
        "(Lcom/unity3d/ads/IUnityAdsInitializationListener;)V",
        "Lcom/unity3d/ads/InitializationListener;",
        "(Lcom/unity3d/ads/InitializationListener;)V",
        "Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;",
        "Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;",
        "Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final diagnosticEventRepository:Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;

.field private final getDiagnosticEventRequest:Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;

.field private final lifecycleDataSource:Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;)V
    .locals 1

    const-string v0, "diagnosticEventRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getDiagnosticEventRequest"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycleDataSource"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->diagnosticEventRepository:Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->getDiagnosticEventRequest:Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->lifecycleDataSource:Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;

    return-void
.end method

.method public static synthetic a(Lcom/unity3d/ads/InitializationListener;)V
    .locals 0

    invoke-static {p0}, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->invoke$lambda$3$lambda$2(Lcom/unity3d/ads/InitializationListener;)V

    return-void
.end method

.method public static synthetic b(Lcom/unity3d/ads/IUnityAdsInitializationListener;)V
    .locals 0

    invoke-static {p0}, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->invoke$lambda$1$lambda$0(Lcom/unity3d/ads/IUnityAdsInitializationListener;)V

    return-void
.end method

.method private static final invoke$lambda$1$lambda$0(Lcom/unity3d/ads/IUnityAdsInitializationListener;)V
    .locals 2

    sget-object v0, Lcom/unity3d/ads/UnityAds$UnityAdsInitializationError;->INVALID_ARGUMENT:Lcom/unity3d/ads/UnityAds$UnityAdsInitializationError;

    const-string v1, "Unity Ads SDK initialization failed: Application context is not set."

    invoke-interface {p0, v0, v1}, Lcom/unity3d/ads/IUnityAdsInitializationListener;->onInitializationFailed(Lcom/unity3d/ads/UnityAds$UnityAdsInitializationError;Ljava/lang/String;)V

    return-void
.end method

.method private static final invoke$lambda$3$lambda$2(Lcom/unity3d/ads/InitializationListener;)V
    .locals 3

    new-instance v0, Lcom/unity3d/ads/UnityAdsError;

    sget-object v1, LM10;->k:LM10;

    invoke-virtual {v1}, LM10;->getNumber()I

    move-result v1

    const-string v2, "Unity Ads SDK initialization failed: Application context is not set."

    invoke-direct {v0, v1, v2}, Lcom/unity3d/ads/UnityAdsError;-><init>(ILjava/lang/String;)V

    invoke-interface {p0, v0}, Lcom/unity3d/ads/InitializationListener;->onInitializationComplete(Lcom/unity3d/ads/UnityAdsError;)V

    return-void
.end method

.method private final reportFailure(Z)V
    .locals 16

    move-object/from16 v0, p0

    const-string v1, "Unity Ads SDK initialization failed: Application context is not set."

    invoke-static {v1}, Lcom/unity3d/services/core/log/DeviceLog;->error(Ljava/lang/String;)V

    iget-object v1, v0, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->diagnosticEventRepository:Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;

    iget-object v2, v0, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->getDiagnosticEventRequest:Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;

    sget-object v3, Lcom/unity3d/ads/core/data/model/OperationType;->INITIALIZATION:Lcom/unity3d/ads/core/data/model/OperationType;

    invoke-virtual {v3}, Lcom/unity3d/ads/core/data/model/OperationType;->toString()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lkotlin/Pair;

    const-string v5, "operation"

    invoke-direct {v4, v5, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v5, Lkotlin/Pair;

    const-string v3, "reason"

    const-string v6, "context_null"

    invoke-direct {v5, v3, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v6, Lkotlin/Pair;

    const-string v3, "source"

    const-string v7, "api"

    invoke-direct {v6, v3, v7}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v7, Lkotlin/Pair;

    const-string v3, "is_retry"

    const-string v8, "false"

    invoke-direct {v7, v3, v8}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static/range {p1 .. p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v3

    new-instance v8, Lkotlin/Pair;

    const-string v9, "new_api"

    invoke-direct {v8, v9, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    iget-object v3, v0, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->lifecycleDataSource:Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;

    invoke-interface {v3}, Lcom/unity3d/ads/core/data/datasource/LifecycleDataSource;->appIsForeground()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v3

    new-instance v9, Lkotlin/Pair;

    const-string v10, "app_active"

    invoke-direct {v9, v10, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array/range {v4 .. v9}, [Lkotlin/Pair;

    move-result-object v3

    invoke-static {v3}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v5

    const-wide/16 v3, 0x0

    invoke-static {v3, v4}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v7

    const/16 v14, 0x400

    const/4 v15, 0x0

    sget-object v3, LqT;->f:LqT;

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-static/range {v2 .. v15}, Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;->invoke$default(Lcom/unity3d/ads/core/domain/events/GetDiagnosticEventRequest;LqT;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Ljava/lang/Double;Ljava/lang/Boolean;Lus;Ljava/lang/String;LjT;Ljava/lang/Integer;Lus;ILjava/lang/Object;)LnT;

    move-result-object v2

    invoke-interface {v1, v2}, Lcom/unity3d/ads/core/data/repository/DiagnosticEventRepository;->addDiagnosticEvent(LnT;)V

    return-void
.end method


# virtual methods
.method public final invoke(Lcom/unity3d/ads/IUnityAdsInitializationListener;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 1
    new-instance v0, LW9;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LW9;-><init>(Lcom/unity3d/ads/IUnityAdsInitializationListener;I)V

    invoke-static {v0}, Lcom/unity3d/services/core/misc/Utilities;->wrapCustomerListener(Ljava/lang/Runnable;)V

    :cond_0
    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->reportFailure(Z)V

    return-void
.end method

.method public final invoke(Lcom/unity3d/ads/InitializationListener;)V
    .locals 2

    if-eqz p1, :cond_0

    .line 3
    new-instance v0, LX9;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, LX9;-><init>(Lcom/unity3d/ads/InitializationListener;I)V

    invoke-static {v0}, Lcom/unity3d/services/core/misc/Utilities;->wrapCustomerListener(Ljava/lang/Runnable;)V

    :cond_0
    const/4 p1, 0x1

    .line 4
    invoke-direct {p0, p1}, Lcom/unity3d/ads/core/domain/AndroidMissingContextInitFailure;->reportFailure(Z)V

    return-void
.end method
