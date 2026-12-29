.class public final Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0010\u0008\u0000\u0018\u00002\u00020\u0001Bw\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001c\u001a\u00020\u000e\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u0018\u0010\"\u001a\u00020!2\u0006\u0010 \u001a\u00020\u001fH\u0096B\u00a2\u0006\u0004\u0008\"\u0010#R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010$R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010%R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010&R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010\'R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010(R\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010)R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010*R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010+R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010,R\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010-R\u0014\u0010\u0017\u001a\u00020\u00168\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010.R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010/R\u0014\u0010\u001b\u001a\u00020\u001a8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001b\u00100R\u0014\u0010\u001c\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u001c\u0010*\u00a8\u00061"
    }
    d2 = {
        "Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;",
        "Lcom/unity3d/ads/core/domain/HandleGatewayInitializationResponse;",
        "Lcom/unity3d/ads/core/data/manager/TransactionEventManager;",
        "transactionEventManager",
        "Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;",
        "adRevenueObserver",
        "Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;",
        "maxAdRevenueObserver",
        "Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;",
        "lifecycleEventObserver",
        "Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;",
        "triggerInitializationCompletedRequest",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "sessionRepository",
        "LSG;",
        "sdkScope",
        "Lcom/unity3d/ads/core/domain/HandleDebugSettings;",
        "handleDebugSettings",
        "Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;",
        "getSafeguardedInitializationPolicy",
        "Lg51;",
        "defaultNativeConfiguration",
        "Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;",
        "initializeAdQuality",
        "Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;",
        "deliverModuleConfigs",
        "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;",
        "coherenceLibraryManager",
        "coherenceScope",
        "<init>",
        "(Lcom/unity3d/ads/core/data/manager/TransactionEventManager;Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;Lcom/unity3d/ads/core/data/repository/SessionRepository;LSG;Lcom/unity3d/ads/core/domain/HandleDebugSettings;Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;Lg51;Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;LSG;)V",
        "Lrj2;",
        "response",
        "LTi2;",
        "invoke",
        "(Lrj2;LyF;)Ljava/lang/Object;",
        "Lcom/unity3d/ads/core/data/manager/TransactionEventManager;",
        "Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;",
        "Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;",
        "Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;",
        "Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;",
        "Lcom/unity3d/ads/core/data/repository/SessionRepository;",
        "LSG;",
        "Lcom/unity3d/ads/core/domain/HandleDebugSettings;",
        "Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;",
        "Lg51;",
        "Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;",
        "Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;",
        "Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;",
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
.field private final adRevenueObserver:Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;

.field private final coherenceLibraryManager:Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;

.field private final coherenceScope:LSG;

.field private final defaultNativeConfiguration:Lg51;

.field private final deliverModuleConfigs:Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;

.field private final getSafeguardedInitializationPolicy:Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;

.field private final handleDebugSettings:Lcom/unity3d/ads/core/domain/HandleDebugSettings;

.field private final initializeAdQuality:Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;

.field private final lifecycleEventObserver:Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;

.field private final maxAdRevenueObserver:Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;

.field private final sdkScope:LSG;

.field private final sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

.field private final transactionEventManager:Lcom/unity3d/ads/core/data/manager/TransactionEventManager;

.field private final triggerInitializationCompletedRequest:Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/core/data/manager/TransactionEventManager;Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;Lcom/unity3d/ads/core/data/repository/SessionRepository;LSG;Lcom/unity3d/ads/core/domain/HandleDebugSettings;Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;Lg51;Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;LSG;)V
    .locals 1

    const-string v0, "transactionEventManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adRevenueObserver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "maxAdRevenueObserver"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycleEventObserver"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "triggerInitializationCompletedRequest"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionRepository"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkScope"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "handleDebugSettings"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "getSafeguardedInitializationPolicy"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "defaultNativeConfiguration"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initializeAdQuality"

    invoke-static {p11, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deliverModuleConfigs"

    invoke-static {p12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "coherenceLibraryManager"

    invoke-static {p13, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "coherenceScope"

    invoke-static {p14, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->transactionEventManager:Lcom/unity3d/ads/core/data/manager/TransactionEventManager;

    iput-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->adRevenueObserver:Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;

    iput-object p3, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->maxAdRevenueObserver:Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;

    iput-object p4, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->lifecycleEventObserver:Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;

    iput-object p5, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->triggerInitializationCompletedRequest:Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;

    iput-object p6, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    iput-object p7, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sdkScope:LSG;

    iput-object p8, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->handleDebugSettings:Lcom/unity3d/ads/core/domain/HandleDebugSettings;

    iput-object p9, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->getSafeguardedInitializationPolicy:Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;

    iput-object p10, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->defaultNativeConfiguration:Lg51;

    iput-object p11, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->initializeAdQuality:Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;

    iput-object p12, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->deliverModuleConfigs:Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;

    iput-object p13, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->coherenceLibraryManager:Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;

    iput-object p14, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->coherenceScope:LSG;

    return-void
.end method

.method public static final synthetic access$getCoherenceLibraryManager$p(Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;)Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->coherenceLibraryManager:Lcom/unity3d/ads/core/domain/coherence/CoherenceLibraryManager;

    return-object p0
.end method

.method public static final synthetic access$getTriggerInitializationCompletedRequest$p(Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;)Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;
    .locals 0

    iget-object p0, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->triggerInitializationCompletedRequest:Lcom/unity3d/ads/core/domain/TriggerInitializationCompletedRequest;

    return-object p0
.end method


# virtual methods
.method public invoke(Lrj2;LyF;)Ljava/lang/Object;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lrj2;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p1}, Lrj2;->k()Z

    move-result p2

    const-string v0, "getError(...)"

    if-eqz p2, :cond_1

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p2

    invoke-virtual {p2}, Lqj2;->l()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p2

    invoke-virtual {p2}, Lqj2;->j()Liw0;

    move-result-object p2

    invoke-virtual {p2}, Liw0;->l()Z

    move-result p2

    if-eqz p2, :cond_1

    new-instance v1, Lcom/unity3d/ads/core/data/model/exception/GatewayException;

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p2

    invoke-virtual {p2}, Lqj2;->j()Liw0;

    move-result-object p2

    invoke-virtual {p2}, Liw0;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->g()LM10;

    move-result-object p2

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v2}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getGameId()Ljava/lang/String;

    move-result-object v2

    invoke-static {p2, v2}, Lcom/unity3d/ads/UnityAdsErrorKt;->getInitErrorMsg(LM10;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_0

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p2

    invoke-virtual {p2}, Lqj2;->j()Liw0;

    move-result-object p2

    invoke-virtual {p2}, Liw0;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->h()Ljava/lang/String;

    move-result-object p2

    :cond_0
    move-object v2, p2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v3, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p2

    invoke-virtual {p2}, Lqj2;->j()Liw0;

    move-result-object p2

    invoke-virtual {p2}, Liw0;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->h()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v3, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p2

    invoke-virtual {p2}, Lqj2;->j()Liw0;

    move-result-object p2

    invoke-virtual {p2}, Liw0;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->h()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p2

    invoke-virtual {p2}, Lqj2;->j()Liw0;

    move-result-object p2

    invoke-virtual {p2}, Liw0;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->g()LM10;

    move-result-object v6

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p1

    invoke-virtual {p1}, Lqj2;->j()Liw0;

    move-result-object p1

    invoke-virtual {p1}, Liw0;->f()LL10;

    move-result-object p1

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/unity3d/ads/core/extensions/ErrorExtensionsKt;->getErrorTokenOrNull(LL10;)Lus;

    move-result-object v7

    const-string v4, "gateway_initialization"

    invoke-direct/range {v1 .. v7}, Lcom/unity3d/ads/core/data/model/exception/GatewayException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;LM10;Lus;)V

    throw v1

    :cond_1
    invoke-virtual {p1}, Lrj2;->i()Z

    move-result p2

    if-eqz p2, :cond_3

    new-instance v1, Lcom/unity3d/ads/core/data/model/exception/InitializationException;

    invoke-virtual {p1}, Lrj2;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->g()LM10;

    move-result-object p2

    iget-object v2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v2}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getGameId()Ljava/lang/String;

    move-result-object v2

    invoke-static {p2, v2}, Lcom/unity3d/ads/UnityAdsErrorKt;->getInitErrorMsg(LM10;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_2

    invoke-virtual {p1}, Lrj2;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->h()Ljava/lang/String;

    move-result-object p2

    :cond_2
    move-object v2, p2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v3, Ljava/lang/IllegalStateException;

    invoke-virtual {p1}, Lrj2;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->h()Ljava/lang/String;

    move-result-object p2

    invoke-direct {v3, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lrj2;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->h()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lrj2;->f()LL10;

    move-result-object p2

    invoke-virtual {p2}, LL10;->g()LM10;

    move-result-object v6

    invoke-virtual {p1}, Lrj2;->f()LL10;

    move-result-object p1

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/unity3d/ads/core/extensions/ErrorExtensionsKt;->getErrorTokenOrNull(LL10;)Lus;

    move-result-object v7

    const-string v4, "gateway_initialization"

    invoke-direct/range {v1 .. v7}, Lcom/unity3d/ads/core/data/model/exception/InitializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;LM10;Lus;)V

    throw v1

    :cond_3
    invoke-virtual {p1}, Lrj2;->k()Z

    move-result p2

    if-eqz p2, :cond_10

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p2

    invoke-virtual {p2}, Lqj2;->l()Z

    move-result p2

    if-eqz p2, :cond_10

    invoke-virtual {p1}, Lrj2;->h()Lqj2;

    move-result-object p1

    invoke-virtual {p1}, Lqj2;->j()Liw0;

    move-result-object p1

    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object v0

    const-string v1, "getNativeConfiguration(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/google/protobuf/e;->toBuilder()LHf0;

    move-result-object v0

    const-string v1, "toBuilder(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lf51;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->getSafeguardedInitializationPolicy:Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;

    invoke-virtual {v0}, Lf51;->b()Lk51;

    move-result-object v2

    const-string v3, "getInitPolicy(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v1, v2}, Lcom/unity3d/ads/core/domain/GetSafeguardedInitializationPolicy;->invoke(Lk51;)Lk51;

    move-result-object v1

    const-string v2, "value"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lf51;->h(Lk51;)V

    invoke-virtual {v0}, Lf51;->c()I

    move-result v1

    if-nez v1, :cond_4

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->defaultNativeConfiguration:Lg51;

    invoke-virtual {v1}, Lg51;->C()I

    move-result v1

    goto :goto_0

    :cond_4
    invoke-virtual {v0}, Lf51;->c()I

    move-result v1

    :goto_0
    invoke-virtual {v0, v1}, Lf51;->i(I)V

    invoke-virtual {v0}, LHf0;->build()Lcom/google/protobuf/e;

    move-result-object v0

    const-string v1, "build(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, Lg51;

    invoke-interface {p2, v0}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setNativeConfiguration(Lg51;)V

    invoke-virtual {p1}, Liw0;->m()Z

    move-result p2

    if-eqz p2, :cond_6

    invoke-virtual {p1}, Liw0;->k()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    if-nez p2, :cond_5

    goto :goto_1

    :cond_5
    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-virtual {p1}, Liw0;->k()Ljava/lang/String;

    move-result-object v0

    const-string v1, "getUniversalRequestUrl(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p2, v0}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setGatewayUrl(Ljava/lang/String;)V

    :cond_6
    :goto_1
    invoke-virtual {p1}, Liw0;->i()Lky0;

    move-result-object p2

    if-eqz p2, :cond_7

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v0, p2}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->setRequestUrlOverrides(Ljava/util/List;)V

    :cond_7
    invoke-virtual {p1}, Liw0;->j()Z

    move-result p2

    const/4 v0, 0x3

    const/4 v1, 0x0

    if-eqz p2, :cond_8

    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sdkScope:LSG;

    new-instance v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse$invoke$4;

    invoke-direct {v2, p0, v1}, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse$invoke$4;-><init>(Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;LyF;)V

    invoke-static {p2, v1, v1, v2, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_8
    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object p2

    invoke-virtual {p2}, Lg51;->x()Z

    move-result p2

    if-eqz p2, :cond_9

    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->transactionEventManager:Lcom/unity3d/ads/core/data/manager/TransactionEventManager;

    invoke-virtual {p2}, Lcom/unity3d/ads/core/data/manager/TransactionEventManager;->invoke()V

    :cond_9
    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object p2

    invoke-virtual {p2}, Lg51;->z()Ld51;

    move-result-object p2

    invoke-virtual {p2}, Ld51;->h()Z

    move-result p2

    if-eqz p2, :cond_a

    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->adRevenueObserver:Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;

    invoke-virtual {p2}, Lcom/unity3d/ads/core/domain/events/AdRevenueObserver;->invoke()V

    :cond_a
    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->maxAdRevenueObserver:Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;

    invoke-virtual {p2}, Lcom/unity3d/ads/core/domain/events/MaxAdRevenueObserver;->invoke()V

    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object p2

    invoke-virtual {p2}, Lg51;->z()Ld51;

    move-result-object p2

    invoke-virtual {p2}, Ld51;->i()Z

    move-result p2

    if-eqz p2, :cond_b

    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->lifecycleEventObserver:Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;

    invoke-virtual {p2}, Lcom/unity3d/ads/core/domain/events/LifecycleEventObserver;->invoke()V

    :cond_b
    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object p2

    invoke-virtual {p2}, Lg51;->z()Ld51;

    move-result-object p2

    invoke-virtual {p2}, Ld51;->l()Z

    move-result p2

    if-eqz p2, :cond_c

    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->coherenceScope:LSG;

    new-instance v2, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse$invoke$5;

    invoke-direct {v2, p0, p1, v1}, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse$invoke$5;-><init>(Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;Liw0;LyF;)V

    invoke-static {p2, v1, v1, v2, v0}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;

    :cond_c
    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object p2

    invoke-virtual {p2}, Lg51;->L()Z

    move-result p2

    if-eqz p2, :cond_d

    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->handleDebugSettings:Lcom/unity3d/ads/core/domain/HandleDebugSettings;

    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object v0

    invoke-virtual {v0}, Lg51;->t()LZ41;

    move-result-object v0

    const-string v1, "getDebugSettings(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Lcom/unity3d/ads/core/domain/HandleDebugSettings;->invoke(LZ41;)V

    :cond_d
    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object p2

    invoke-virtual {p2}, Lg51;->B()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object v0

    invoke-virtual {v0}, Lg51;->M()Z

    move-result v0

    if-eqz v0, :cond_e

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {p2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_e

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->initializeAdQuality:Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;

    iget-object v1, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v1}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getSessionToken()Lus;

    move-result-object v1

    invoke-interface {v0, p2, v1}, Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;->invoke(Ljava/lang/String;Lus;)V

    goto :goto_2

    :cond_e
    invoke-virtual {p1}, Liw0;->h()Lg51;

    move-result-object p2

    invoke-virtual {p2}, Lg51;->z()Ld51;

    move-result-object p2

    invoke-virtual {p2}, Ld51;->B()Z

    move-result p2

    if-eqz p2, :cond_f

    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->initializeAdQuality:Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;

    iget-object v0, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->sessionRepository:Lcom/unity3d/ads/core/data/repository/SessionRepository;

    invoke-interface {v0}, Lcom/unity3d/ads/core/data/repository/SessionRepository;->getSessionToken()Lus;

    move-result-object v0

    invoke-interface {p2, v0}, Lcom/unity3d/ads/core/domain/adquality/InitializeAdQuality;->invokeWithGameId(Lus;)V

    :cond_f
    :goto_2
    iget-object p2, p0, Lcom/unity3d/ads/core/domain/AndroidHandleGatewayInitializationResponse;->deliverModuleConfigs:Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;

    invoke-interface {p2, p1}, Lcom/unity3d/ads/core/domain/DeliverModuleConfigs;->invoke(Liw0;)V

    sget-object p1, LTi2;->a:LTi2;

    return-object p1

    :cond_10
    new-instance v0, Lcom/unity3d/ads/core/data/model/exception/InitializationException;

    const/16 v7, 0x22

    const/4 v8, 0x0

    const-string v1, "Unity Ads SDK initialization failed: Internal protocol error occurred.Try again later."

    const/4 v2, 0x0

    const-string v3, "gateway"

    const-string v4, "No payload"

    sget-object v5, LM10;->g:LM10;

    const/4 v6, 0x0

    invoke-direct/range {v0 .. v8}, Lcom/unity3d/ads/core/data/model/exception/InitializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;Ljava/lang/String;LM10;Lus;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v0
.end method
