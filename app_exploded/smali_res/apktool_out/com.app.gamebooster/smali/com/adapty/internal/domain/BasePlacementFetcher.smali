.class public final Lcom/adapty/internal/domain/BasePlacementFetcher;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/domain/BasePlacementFetcher$WhenMappings;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u00c2\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0010\u001e\n\u0002\u0008\u0008\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010 \n\u0002\u0008\u0004\n\u0002\u0010\t\n\u0002\u0008\u0006\n\u0002\u0010\"\n\u0002\u0008\u0004\n\u0002\u0010\u000b\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u0001\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\u000c\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J3\u0010\u001d\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ+\u0010 \u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008 \u0010!J#\u0010\"\u001a\u0008\u0012\u0004\u0012\u00020\u001f0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008\"\u0010#J+\u0010$\u001a\u0008\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017\u00a2\u0006\u0004\u0008$\u0010%J<\u0010*\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u001b\"\n\u0008\u0000\u0010\'\u0018\u0001*\u00020&*\u0008\u0012\u0004\u0012\u00020&0\u001b2\u000e\u0008\u0004\u0010)\u001a\u0008\u0012\u0004\u0012\u00020\u00140(H\u0082\u0008\u00a2\u0006\u0004\u0008*\u0010+JG\u0010.\u001a\u0008\u0012\u0004\u0012\u00020&0\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010,\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020&0\u001b0(2\u0014\u0010-\u001a\u0010\u0012\u000c\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u001b0(H\u0002\u00a2\u0006\u0004\u0008.\u0010/J=\u00104\u001a\u0008\u0012\u0004\u0012\u00020&0\u001b2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u00101\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u00084\u00105J=\u0010:\u001a\u0010\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u000209\u0018\u0001082\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\u0006\u00107\u001a\u000206H\u0002\u00a2\u0006\u0004\u0008:\u0010;J/\u0010<\u001a\u00020&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00107\u001a\u0002062\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008<\u0010=J\'\u0010>\u001a\u00020&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008>\u0010?J/\u0010A\u001a\u00020&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008A\u0010BJ/\u0010C\u001a\u00020&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010@\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008C\u0010BJ\'\u0010G\u001a\u0004\u0018\u00010&2\u000c\u0010E\u001a\u0008\u0012\u0004\u0012\u00020&0D2\u0006\u0010F\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008G\u0010HJE\u0010J\u001a\u00020&2\u000c\u0010I\u001a\u0008\u0012\u0004\u0012\u00020&0D2\u0006\u0010F\u001a\u00020\u00142\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00107\u001a\u0002092\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008J\u0010KJ\u001f\u0010N\u001a\u00020M2\u0006\u0010L\u001a\u00020&2\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008N\u0010OJ?\u0010P\u001a\u0008\u0012\u0004\u0012\u00020&0\u001b*\u0008\u0012\u0004\u0012\u00020&0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00107\u001a\u0002092\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008P\u0010QJ\u001f\u0010S\u001a\n\u0012\u0004\u0012\u00020&\u0018\u00010R2\u0006\u00100\u001a\u00020\u0014H\u0002\u00a2\u0006\u0004\u0008S\u0010TJ-\u0010U\u001a\u0008\u0012\u0004\u0012\u00020&0\u001b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u000202H\u0002\u00a2\u0006\u0004\u0008U\u0010VJ9\u0010Y\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010&0\u001b2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\u0008\u0010X\u001a\u0004\u0018\u00010WH\u0002\u00a2\u0006\u0004\u0008Y\u0010ZJ\u001f\u0010\\\u001a\u00020M2\u0006\u00100\u001a\u00020\u00142\u0006\u0010[\u001a\u00020&H\u0002\u00a2\u0006\u0004\u0008\\\u0010]J;\u0010`\u001a\u0004\u0018\u00010&2\u0006\u00100\u001a\u00020\u00142\u000c\u0010_\u001a\u0008\u0012\u0004\u0012\u00020\u00140^2\u0006\u00103\u001a\u0002022\n\u0008\u0002\u0010X\u001a\u0004\u0018\u00010WH\u0002\u00a2\u0006\u0004\u0008`\u0010aJ5\u0010`\u001a\u0004\u0018\u00010&2\u0006\u00100\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u00103\u001a\u0002022\n\u0008\u0002\u0010X\u001a\u0004\u0018\u00010WH\u0002\u00a2\u0006\u0004\u0008`\u0010bJ\u0019\u0010d\u001a\u0008\u0012\u0004\u0012\u00020c0\u001bH\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008d\u0010eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010gR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010hR\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010iR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010jR\u0014\u0010\r\u001a\u00020\u000c8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\r\u0010kR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000f\u0010lR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0011\u0010mR\u0014\u0010o\u001a\u00020n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008o\u0010p\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006q"
    }
    d2 = {
        "Lcom/adapty/internal/domain/BasePlacementFetcher;",
        "",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "authInteractor",
        "Lcom/adapty/internal/domain/PurchasesInteractor;",
        "purchasesInteractor",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "cloudRepository",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "lifecycleManager",
        "Lcom/adapty/internal/utils/VariationPicker;",
        "variationPicker",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "analyticsTracker",
        "Ljava/util/concurrent/locks/ReentrantReadWriteLock;",
        "crossPlacementInfoLock",
        "<init>",
        "(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/VariationPicker;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Ljava/util/concurrent/locks/ReentrantReadWriteLock;)V",
        "",
        "id",
        "locale",
        "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
        "fetchPolicy",
        "",
        "loadTimeout",
        "Ly90;",
        "Lcom/adapty/internal/data/models/Onboarding;",
        "fetchOnboarding",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;",
        "Lcom/adapty/internal/data/models/FlowDto;",
        "fetchFlow",
        "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;",
        "fetchFlowUntargeted",
        "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;",
        "fetchOnboardingUntargeted",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;",
        "Lcom/adapty/internal/data/models/Variation;",
        "T",
        "Lkotlin/Function0;",
        "errorMessage",
        "filterVariationByTypeOrError",
        "(Ly90;Lte0;)Ly90;",
        "fetchFromCloud",
        "fetchFromCache",
        "getPaywallInternal",
        "(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lte0;Lte0;)Ly90;",
        "placementId",
        "placementRequestId",
        "Lcom/adapty/internal/domain/VariationType;",
        "variationType",
        "getPaywallFromCloud",
        "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;",
        "Lcom/adapty/internal/domain/PlacementSource$Regular;",
        "placementSource",
        "Lkotlin/Pair;",
        "Lcom/adapty/internal/domain/PlacementSource;",
        "pickVariationWithSourceFromDeviceOrNull",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Lcom/adapty/internal/domain/PlacementSource$Regular;)Lkotlin/Pair;",
        "getPaywallOrVariationsFromCloud",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource$Regular;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;",
        "getPaywallOrVariationsFallbackFromCloud",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;",
        "variationId",
        "getPaywallByVariationId",
        "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;",
        "getRemoteFallbackEntityByVariationId",
        "",
        "variations",
        "profileId",
        "pickVariation",
        "(Ljava/util/Collection;Ljava/lang/String;)Lcom/adapty/internal/data/models/Variation;",
        "paywalls",
        "extractSingleVariation",
        "(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;",
        "paywall",
        "LTi2;",
        "sendVariationAssignedEvent",
        "(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V",
        "handleFetchPaywallError",
        "(Ly90;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Ly90;",
        "",
        "getLocalFallbackEntities",
        "(Ljava/lang/String;)Ljava/util/List;",
        "getPaywallUntargetedFromCloud",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;",
        "",
        "maxAgeMillis",
        "getPaywallFromCache",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Ly90;",
        "entity",
        "saveEntityToCache",
        "(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V",
        "",
        "locales",
        "getEntityFromCache",
        "(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;",
        "",
        "syncPurchasesIfNeeded",
        "(LyF;)Ljava/lang/Object;",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "Lcom/adapty/internal/domain/PurchasesInteractor;",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Lcom/adapty/internal/utils/LifecycleManager;",
        "Lcom/adapty/internal/utils/VariationPicker;",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "Ljava/util/concurrent/locks/ReentrantReadWriteLock;",
        "Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;",
        "checkpointHolder",
        "Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;",
        "adapty_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private final analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

.field private final authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final checkpointHolder:Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

.field private final cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

.field private final crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

.field private final lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

.field private final purchasesInteractor:Lcom/adapty/internal/domain/PurchasesInteractor;

.field private final variationPicker:Lcom/adapty/internal/utils/VariationPicker;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/LifecycleManager;Lcom/adapty/internal/utils/VariationPicker;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Ljava/util/concurrent/locks/ReentrantReadWriteLock;)V
    .locals 1

    const-string v0, "authInteractor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "purchasesInteractor"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cloudRepository"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lifecycleManager"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "variationPicker"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsTracker"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "crossPlacementInfoLock"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    iput-object p2, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->purchasesInteractor:Lcom/adapty/internal/domain/PurchasesInteractor;

    iput-object p3, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    iput-object p4, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    iput-object p5, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    iput-object p6, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->variationPicker:Lcom/adapty/internal/utils/VariationPicker;

    iput-object p7, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    iput-object p8, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    new-instance p1, Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

    invoke-direct {p1}, Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->checkpointHolder:Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

    return-void
.end method

.method public static final synthetic access$extractSingleVariation(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    invoke-direct/range {p0 .. p6}, Lcom/adapty/internal/domain/BasePlacementFetcher;->extractSingleVariation(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/domain/BasePlacementFetcher;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getCheckpointHolder$p(Lcom/adapty/internal/domain/BasePlacementFetcher;)Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->checkpointHolder:Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

    return-object p0
.end method

.method public static final synthetic access$getCloudRepository$p(Lcom/adapty/internal/domain/BasePlacementFetcher;)Lcom/adapty/internal/data/cloud/CloudRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    return-object p0
.end method

.method public static final synthetic access$getEntityFromCache(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getEntityFromCache(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getLocalFallbackEntities(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;)Ljava/util/List;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getLocalFallbackEntities(Ljava/lang/String;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getPaywallFromCache(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Ly90;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallFromCache(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Ly90;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getPaywallFromCloud(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;
    .locals 0

    invoke-direct/range {p0 .. p5}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallFromCloud(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getPaywallOrVariationsFallbackFromCloud(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallOrVariationsFallbackFromCloud(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getPaywallOrVariationsFromCloud(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource$Regular;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallOrVariationsFromCloud(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource$Regular;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getPaywallUntargetedFromCloud(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallUntargetedFromCloud(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getRemoteFallbackEntityByVariationId(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getRemoteFallbackEntityByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$pickVariationWithSourceFromDeviceOrNull(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Lcom/adapty/internal/domain/PlacementSource$Regular;)Lkotlin/Pair;
    .locals 0

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->pickVariationWithSourceFromDeviceOrNull(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Lcom/adapty/internal/domain/PlacementSource$Regular;)Lkotlin/Pair;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$saveEntityToCache(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/domain/BasePlacementFetcher;->saveEntityToCache(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V

    return-void
.end method

.method public static final synthetic access$syncPurchasesIfNeeded(Lcom/adapty/internal/domain/BasePlacementFetcher;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher;->syncPurchasesIfNeeded(LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final extractSingleVariation(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 17
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Lcom/adapty/internal/data/models/Variation;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/PlacementSource;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Lcom/adapty/internal/data/models/Variation;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p3

    move-object/from16 v2, p4

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_1

    sget-object v1, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    iget v3, v2, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v1, v3}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v3

    const-string v4, "Paywall couldn\'t be found: empty list"

    if-eqz v3, :cond_0

    invoke-static {v1}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v1

    invoke-static {v2, v4, v1}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_0
    new-instance v1, Lcom/adapty/errors/AdaptyError;

    sget-object v2, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v3, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 p1, v1

    move-object/from16 p4, v2

    move/from16 p5, v3

    move-object/from16 p3, v4

    move-object/from16 p6, v5

    move-object/from16 p2, v6

    invoke-direct/range {p1 .. p6}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v1

    :cond_1
    move-object/from16 v5, p1

    check-cast v5, Ljava/lang/Iterable;

    instance-of v6, v5, Ljava/util/Collection;

    const/4 v7, 0x1

    if-eqz v6, :cond_2

    move-object v6, v5

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_2

    goto/16 :goto_d

    :cond_2
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_3
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_1e

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lcom/adapty/internal/data/models/Variation;

    invoke-virtual {v8}, Lcom/adapty/internal/data/models/Variation;->getCrossPlacementInfo()Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v8

    const/4 v9, 0x0

    if-eqz v8, :cond_4

    invoke-virtual {v8}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getPlacementWithVariationMap()Ljava/util/Map;

    move-result-object v8

    goto :goto_0

    :cond_4
    move-object v8, v9

    :goto_0
    if-eqz v8, :cond_6

    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    move-result v8

    if-eqz v8, :cond_5

    goto :goto_1

    :cond_5
    const/4 v8, 0x0

    goto :goto_2

    :cond_6
    :goto_1
    move v8, v7

    :goto_2
    if-nez v8, :cond_3

    iget-object v6, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v6}, Lcom/adapty/internal/data/cache/CacheRepository;->getCrossPlacementInfo()Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v6

    if-eqz v6, :cond_7

    invoke-virtual {v6}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getPlacementWithVariationMap()Ljava/util/Map;

    move-result-object v6

    if-eqz v6, :cond_7

    invoke-interface {v6, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    goto :goto_3

    :cond_7
    move-object v6, v9

    :goto_3
    if-eqz v6, :cond_d

    instance-of v7, v3, Lcom/adapty/internal/domain/PlacementSource$Regular;

    if-eqz v7, :cond_8

    iget-object v8, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->checkpointHolder:Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

    check-cast v3, Lcom/adapty/internal/domain/PlacementSource$Regular;

    invoke-virtual {v3}, Lcom/adapty/internal/domain/PlacementSource$Regular;->getPlacementRequestId()Ljava/lang/String;

    move-result-object v3

    new-instance v10, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;

    invoke-direct {v10, v6}, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v3, v10}, Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;->getAndUpdate(Ljava/lang/String;Lcom/adapty/internal/domain/CheckPoint;)Lcom/adapty/internal/domain/CheckPoint;

    :cond_8
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_9
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, Lcom/adapty/internal/data/models/Variation;

    invoke-virtual {v8}, Lcom/adapty/internal/data/models/Variation;->getVariationId()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_9

    move-object v9, v5

    :cond_a
    check-cast v9, Lcom/adapty/internal/data/models/Variation;

    if-nez v9, :cond_c

    if-eqz v7, :cond_b

    invoke-direct {v0, v1, v2, v6, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object v1

    :goto_4
    move-object v9, v1

    goto :goto_5

    :cond_b
    invoke-direct {v0, v1, v2, v6, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getRemoteFallbackEntityByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object v1

    goto :goto_4

    :cond_c
    :goto_5
    invoke-direct {v0, v9, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->sendVariationAssignedEvent(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V

    return-object v9

    :cond_d
    iget-object v6, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v6

    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;->lock()V

    iget-object v6, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v6}, Lcom/adapty/internal/data/cache/CacheRepository;->getCrossPlacementInfo()Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v6

    if-eqz v6, :cond_e

    invoke-virtual {v6}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getPlacementWithVariationMap()Ljava/util/Map;

    move-result-object v8

    goto :goto_6

    :cond_e
    move-object v8, v9

    :goto_6
    if-eqz v8, :cond_f

    invoke-interface {v8, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    goto :goto_7

    :cond_f
    move-object v8, v9

    :goto_7
    const-string v10, "crossPlacementInfoLock.writeLock()"

    if-eqz v8, :cond_15

    iget-object v6, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v6}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v6

    invoke-static {v6, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v6}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    instance-of v6, v3, Lcom/adapty/internal/domain/PlacementSource$Regular;

    if-eqz v6, :cond_10

    iget-object v7, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->checkpointHolder:Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

    check-cast v3, Lcom/adapty/internal/domain/PlacementSource$Regular;

    invoke-virtual {v3}, Lcom/adapty/internal/domain/PlacementSource$Regular;->getPlacementRequestId()Ljava/lang/String;

    move-result-object v3

    new-instance v10, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;

    invoke-direct {v10, v8}, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v3, v10}, Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;->getAndUpdate(Ljava/lang/String;Lcom/adapty/internal/domain/CheckPoint;)Lcom/adapty/internal/domain/CheckPoint;

    :cond_10
    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_11
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_12

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v7, v5

    check-cast v7, Lcom/adapty/internal/data/models/Variation;

    invoke-virtual {v7}, Lcom/adapty/internal/data/models/Variation;->getVariationId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_11

    move-object v9, v5

    :cond_12
    check-cast v9, Lcom/adapty/internal/data/models/Variation;

    if-nez v9, :cond_14

    if-eqz v6, :cond_13

    invoke-direct {v0, v1, v2, v8, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object v1

    :goto_8
    move-object v9, v1

    goto :goto_9

    :cond_13
    invoke-direct {v0, v1, v2, v8, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getRemoteFallbackEntityByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object v1

    goto :goto_8

    :cond_14
    :goto_9
    invoke-direct {v0, v9, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->sendVariationAssignedEvent(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V

    return-object v9

    :cond_15
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    move-result v1

    if-ne v1, v7, :cond_16

    invoke-static {v5}, Ltz;->P0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/data/models/Variation;

    goto :goto_a

    :cond_16
    invoke-direct/range {p0 .. p2}, Lcom/adapty/internal/domain/BasePlacementFetcher;->pickVariation(Ljava/util/Collection;Ljava/lang/String;)Lcom/adapty/internal/data/models/Variation;

    move-result-object v1

    :goto_a
    if-eqz v1, :cond_1c

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/Variation;->getCrossPlacementInfo()Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v11

    if-eqz v11, :cond_18

    invoke-virtual {v11}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getPlacementWithVariationMap()Ljava/util/Map;

    move-result-object v2

    if-eqz v2, :cond_18

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_17

    goto :goto_b

    :cond_17
    move-object v2, v9

    :goto_b
    if-eqz v2, :cond_18

    if-eqz v6, :cond_18

    invoke-virtual {v6}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getPlacementWithVariationMap()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_18

    iget-object v2, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v6}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getVersion()J

    move-result-wide v13

    const/4 v15, 0x1

    const/16 v16, 0x0

    const/4 v12, 0x0

    invoke-static/range {v11 .. v16}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->copy$default(Lcom/adapty/internal/data/models/CrossPlacementInfo;Ljava/util/Map;JILjava/lang/Object;)Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v5

    invoke-virtual {v2, v5}, Lcom/adapty/internal/data/cache/CacheRepository;->saveCrossPlacementInfoFromPaywall(Lcom/adapty/internal/data/models/CrossPlacementInfo;)V

    :cond_18
    instance-of v2, v3, Lcom/adapty/internal/domain/PlacementSource$Regular;

    if-eqz v2, :cond_19

    move-object v2, v3

    check-cast v2, Lcom/adapty/internal/domain/PlacementSource$Regular;

    goto :goto_c

    :cond_19
    move-object v2, v9

    :goto_c
    if-eqz v2, :cond_1a

    invoke-virtual {v2}, Lcom/adapty/internal/domain/PlacementSource$Regular;->getPlacementRequestId()Ljava/lang/String;

    move-result-object v9

    :cond_1a
    if-eqz v9, :cond_1b

    iget-object v2, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->checkpointHolder:Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

    new-instance v3, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;

    invoke-virtual {v1}, Lcom/adapty/internal/data/models/Variation;->getVariationId()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v3, v5}, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v9, v3}, Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;->getAndUpdate(Ljava/lang/String;Lcom/adapty/internal/domain/CheckPoint;)Lcom/adapty/internal/domain/CheckPoint;

    :cond_1b
    iget-object v2, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v2}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v2

    invoke-static {v2, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    invoke-direct {v0, v1, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->sendVariationAssignedEvent(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V

    return-object v1

    :cond_1c
    iget-object v1, v0, Lcom/adapty/internal/domain/BasePlacementFetcher;->crossPlacementInfoLock:Ljava/util/concurrent/locks/ReentrantReadWriteLock;

    invoke-virtual {v1}, Ljava/util/concurrent/locks/ReentrantReadWriteLock;->writeLock()Ljava/util/concurrent/locks/ReentrantReadWriteLock$WriteLock;

    move-result-object v1

    invoke-static {v1, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lcom/adapty/internal/utils/UtilsKt;->unlockQuietly(Ljava/util/concurrent/locks/Lock;)V

    sget-object v1, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    iget v3, v2, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v1, v3}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v3

    const-string v4, "Paywall couldn\'t be found"

    if-eqz v3, :cond_1d

    invoke-static {v1}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v1

    invoke-static {v2, v4, v1}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_1d
    new-instance v1, Lcom/adapty/errors/AdaptyError;

    sget-object v2, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v3, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 p1, v1

    move-object/from16 p4, v2

    move/from16 p5, v3

    move-object/from16 p3, v4

    move-object/from16 p6, v5

    move-object/from16 p2, v6

    invoke-direct/range {p1 .. p6}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v1

    :cond_1e
    :goto_d
    invoke-interface/range {p1 .. p1}, Ljava/util/Collection;->size()I

    move-result v1

    if-ne v1, v7, :cond_1f

    invoke-static {v5}, Ltz;->P0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/data/models/Variation;

    invoke-direct {v0, v1, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->sendVariationAssignedEvent(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V

    return-object v1

    :cond_1f
    invoke-direct/range {p0 .. p2}, Lcom/adapty/internal/domain/BasePlacementFetcher;->pickVariation(Ljava/util/Collection;Ljava/lang/String;)Lcom/adapty/internal/data/models/Variation;

    move-result-object v1

    if-eqz v1, :cond_20

    invoke-direct {v0, v1, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->sendVariationAssignedEvent(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V

    return-object v1

    :cond_20
    sget-object v1, Lcom/adapty/internal/utils/Logger;->INSTANCE:Lcom/adapty/internal/utils/Logger;

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    iget v3, v2, Lcom/adapty/utils/AdaptyLogLevel;->value:I

    invoke-static {v1, v3}, Lcom/adapty/internal/utils/Logger;->access$canLog(Lcom/adapty/internal/utils/Logger;I)Z

    move-result v3

    const-string v4, "Paywall couldn\'t be found"

    if-eqz v3, :cond_21

    invoke-static {v1}, Lcom/adapty/internal/utils/Logger;->access$getLogExecutor(Lcom/adapty/internal/utils/Logger;)Ljava/util/concurrent/ExecutorService;

    move-result-object v1

    invoke-static {v2, v4, v1}, LLz;->t(Lcom/adapty/utils/AdaptyLogLevel;Ljava/lang/String;Ljava/util/concurrent/ExecutorService;)V

    :cond_21
    new-instance v1, Lcom/adapty/errors/AdaptyError;

    sget-object v2, Lcom/adapty/errors/AdaptyErrorCode;->DECODING_FAILED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v3, 0x1

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object/from16 p1, v1

    move-object/from16 p4, v2

    move/from16 p5, v3

    move-object/from16 p3, v4

    move-object/from16 p6, v5

    move-object/from16 p2, v6

    invoke-direct/range {p1 .. p6}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v1
.end method

.method private final filterVariationByTypeOrError(Ly90;Lte0;)Ly90;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/adapty/internal/data/models/Variation;",
            ">(",
            "Ly90;",
            "Lte0;",
            ")",
            "Ly90;"
        }
    .end annotation

    invoke-static {}, Lbz0;->c0()V

    const/4 p1, 0x0

    throw p1
.end method

.method private final getEntityFromCache(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    .line 2
    invoke-static {p2}, Ls81;->f0(Ljava/lang/Object;)Ljava/util/Set;

    move-result-object p2

    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getEntityFromCache(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    return-object p1
.end method

.method private final getEntityFromCache(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/adapty/internal/domain/VariationType;",
            "Ljava/lang/Long;",
            ")",
            "Lcom/adapty/internal/data/models/Variation;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/adapty/internal/data/cache/CacheRepository;->getVariation(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic getEntityFromCache$default(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;ILjava/lang/Object;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 2
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getEntityFromCache(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p0

    return-object p0
.end method

.method public static synthetic getEntityFromCache$default(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;ILjava/lang/Object;)Lcom/adapty/internal/data/models/Variation;
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    const/4 p4, 0x0

    .line 1
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getEntityFromCache(Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p0

    return-object p0
.end method

.method private final getLocalFallbackEntities(Ljava/lang/String;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/adapty/internal/data/models/Variation;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getPaywallVariationsFallback(Ljava/lang/String;)Lcom/adapty/internal/data/models/FallbackVariations;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/FallbackVariations;->getData()Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method private final getPaywallByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 7

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfile()Lcom/adapty/internal/data/models/ProfileDto;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cloud/CloudRepository;->getProfile()Lcom/adapty/internal/data/cloud/Response;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/models/ProfileDto;

    :cond_0
    invoke-virtual {v0}, Lcom/adapty/internal/data/models/ProfileDto;->getSegmentId()Ljava/lang/String;

    move-result-object v4

    :try_start_0
    iget-object v1, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-object v2, p1

    move-object v3, p2

    move-object v5, p3

    move-object v6, p4

    :try_start_1
    invoke-virtual/range {v1 .. v6}, Lcom/adapty/internal/data/cloud/CloudRepository;->getVariationById(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/models/Variation;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object p1

    :catchall_0
    move-exception v0

    :goto_0
    move-object p1, v0

    goto :goto_1

    :catchall_1
    move-exception v0

    move-object v2, p1

    move-object v3, p2

    move-object v5, p3

    move-object v6, p4

    goto :goto_0

    :goto_1
    instance-of p2, p1, Lcom/adapty/internal/data/cloud/Response$Error;

    if-eqz p2, :cond_3

    move-object p2, p1

    check-cast p2, Lcom/adapty/internal/data/cloud/Response$Error;

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/Response$Error;->getBackendError()Lcom/adapty/internal/data/models/BackendError;

    move-result-object p3

    if-eqz p3, :cond_3

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/Response$Error;->getBackendError()Lcom/adapty/internal/data/models/BackendError;

    move-result-object p2

    const-string p3, "INCORRECT_SEGMENT_HASH_ERROR"

    invoke-virtual {p2, p3}, Lcom/adapty/internal/data/models/BackendError;->containsErrorCode(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_3

    iget-object p2, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfile()Lcom/adapty/internal/data/models/ProfileDto;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ProfileDto;->getSegmentId()Ljava/lang/String;

    move-result-object p2

    invoke-static {v4, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    invoke-direct {p0, v2, v3, v5, v6}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    return-object p1

    :cond_1
    iget-object p2, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/CloudRepository;->getProfile()Lcom/adapty/internal/data/cloud/Response;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/internal/data/models/ProfileDto;

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ProfileDto;->getSegmentId()Ljava/lang/String;

    move-result-object p2

    invoke-static {v4, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_2

    invoke-direct {p0, v2, v3, v5, v6}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    return-object p1

    :cond_2
    throw p1

    :cond_3
    throw p1
.end method

.method private final getPaywallFromCache(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            "Ljava/lang/Long;",
            ")",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCache$1;

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCache$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method private final getPaywallFromCloud(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Ly90;"
        }
    .end annotation

    move/from16 v7, p3

    new-instance v2, Lcom/adapty/internal/domain/PlacementSource$Regular;

    move-object/from16 v0, p4

    invoke-direct {v2, v0}, Lcom/adapty/internal/domain/PlacementSource$Regular;-><init>(Ljava/lang/String;)V

    iget-object v8, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v11, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCloud$baseFlow$1;

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p5

    invoke-direct {v11, p0, v3, v4, v5}, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCloud$baseFlow$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)V

    new-instance v12, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCloud$baseFlow$2;

    const/4 v6, 0x0

    move-object v0, v4

    move-object v4, v2

    move-object v2, v3

    move-object v3, v0

    move-object v1, p0

    move-object v0, v12

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCloud$baseFlow$2;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource$Regular;Lcom/adapty/internal/domain/VariationType;LyF;)V

    move-object v2, v4

    const/4 v13, 0x1

    const/4 v14, 0x0

    const-wide/16 v9, 0x0

    invoke-static/range {v8 .. v14}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object v0

    sget v1, Lea0;->a:I

    new-instance v1, LO90;

    const/4 v3, 0x2

    invoke-direct {v1, v0, v3}, LO90;-><init>(Ly90;I)V

    const v0, 0x7fffffff

    if-ne v7, v0, :cond_0

    :goto_0
    move-object v6, v1

    goto :goto_1

    :cond_0
    add-int/lit16 v0, v7, -0x1f4

    invoke-static {v1, v0}, Lcom/adapty/internal/utils/UtilsKt;->timeout(Ly90;I)Ly90;

    move-result-object v1

    goto :goto_0

    :goto_1
    new-instance v0, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCloud$1;

    move-object v1, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCloud$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Lcom/adapty/internal/domain/PlacementSource$Regular;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)V

    invoke-static {v6, v0}, Lcom/adapty/internal/utils/UtilsKt;->recoverOnReachabilityError(Ly90;Lkotlin/jvm/functions/Function1;)Ly90;

    move-result-object v6

    new-instance v0, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCloud$2;

    const/4 v5, 0x0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p5

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallFromCloud$2;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;LyF;)V

    invoke-static {v6, v0}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object v0

    return-object v0
.end method

.method private final getPaywallInternal(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lte0;Lte0;)Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
            "Lte0;",
            "Lte0;",
            ")",
            "Ly90;"
        }
    .end annotation

    instance-of p1, p1, Lcom/adapty/models/AdaptyPlacementFetchPolicy$ReloadRevalidatingCacheData;

    if-eqz p1, :cond_0

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ly90;

    return-object p1

    :cond_0
    invoke-interface {p3}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ly90;

    new-instance p3, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallInternal$1;

    const/4 v0, 0x0

    invoke-direct {p3, p2, v0}, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallInternal$1;-><init>(Lte0;LyF;)V

    invoke-static {p1, p3}, LC90;->F(Ly90;Lkotlin/jvm/functions/Function2;)LO90;

    move-result-object p1

    return-object p1
.end method

.method private final getPaywallOrVariationsFallbackFromCloud(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 9

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {v0, p1, p2, p3}, Lcom/adapty/internal/data/cloud/CloudRepository;->getVariationsFallback(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/models/Variations;

    iget-object v1, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v1}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/Variations;->getData()Ljava/util/List;

    move-result-object v0

    move-object v3, v0

    check-cast v3, Ljava/util/Collection;

    sget-object v7, Lcom/adapty/internal/domain/PlacementSource$Fallback$Remote;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Fallback$Remote;

    move-object v2, p0

    move-object v5, p1

    move-object v6, p2

    move-object v8, p3

    invoke-direct/range {v2 .. v8}, Lcom/adapty/internal/domain/BasePlacementFetcher;->extractSingleVariation(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    invoke-direct {p0, v5, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher;->saveEntityToCache(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V

    return-object p1
.end method

.method private final getPaywallOrVariationsFromCloud(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource$Regular;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 11

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getCrossPlacementInfo()Lcom/adapty/internal/data/models/CrossPlacementInfo;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/CrossPlacementInfo;->getPlacementWithVariationMap()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_1

    iget-object v1, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->checkpointHolder:Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

    invoke-virtual {p3}, Lcom/adapty/internal/domain/PlacementSource$Regular;->getPlacementRequestId()Ljava/lang/String;

    move-result-object p3

    new-instance v2, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;

    invoke-direct {v2, v0}, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p3, v2}, Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;->getAndUpdate(Ljava/lang/String;Lcom/adapty/internal/domain/CheckPoint;)Lcom/adapty/internal/domain/CheckPoint;

    invoke-direct {p0, p1, p2, v0, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p2

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/domain/BasePlacementFetcher;->saveEntityToCache(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V

    invoke-direct {p0, p2, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->sendVariationAssignedEvent(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V

    return-object p2

    :cond_1
    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfile()Lcom/adapty/internal/data/models/ProfileDto;

    move-result-object v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cloud/CloudRepository;->getProfile()Lcom/adapty/internal/data/cloud/Response;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/models/ProfileDto;

    :cond_2
    invoke-virtual {v0}, Lcom/adapty/internal/data/models/ProfileDto;->getSegmentId()Ljava/lang/String;

    move-result-object v2

    :try_start_0
    iget-object v3, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {v3, p1, p2, v2, p4}, Lcom/adapty/internal/data/cloud/CloudRepository;->getVariations(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, Lcom/adapty/internal/data/cloud/Response;->component1()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/internal/data/models/Variations;

    invoke-virtual {v2}, Lcom/adapty/internal/data/cloud/Response;->component2()Lcom/adapty/internal/data/cloud/Request;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/internal/data/cloud/Request;->getCurrentDataWhenSent()Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-virtual {v2}, Lcom/adapty/internal/data/cloud/Request$CurrentDataWhenSent;->getProfileId()Ljava/lang/String;

    move-result-object v1

    :cond_3
    iget-object v2, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v2}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    const/16 v9, 0x8

    const/4 v10, 0x0

    const/4 v8, 0x0

    move-object v4, p0

    move-object v5, p1

    move-object v6, p2

    move-object v7, p4

    invoke-static/range {v4 .. v10}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getEntityFromCache$default(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;ILjava/lang/Object;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {v3}, Lcom/adapty/internal/data/models/Variations;->getSnapshotAt()J

    move-result-wide v1

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/Variation;->getSnapshotAt()J

    move-result-wide v8

    cmp-long p2, v1, v8

    if-gez p2, :cond_4

    return-object p1

    :cond_4
    invoke-virtual {v3}, Lcom/adapty/internal/data/models/Variations;->getData()Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    invoke-virtual {v0}, Lcom/adapty/internal/data/models/ProfileDto;->getProfileId()Ljava/lang/String;

    move-result-object p2

    move-object v4, p0

    move-object v9, p3

    move-object v8, v6

    move-object v10, v7

    move-object v6, p2

    move-object v7, v5

    move-object v5, p1

    invoke-direct/range {v4 .. v10}, Lcom/adapty/internal/domain/BasePlacementFetcher;->extractSingleVariation(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    move-object v5, v7

    invoke-direct {p0, v5, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher;->saveEntityToCache(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V

    return-object p1

    :cond_5
    move-object v4, p0

    new-instance v5, Lcom/adapty/errors/AdaptyError;

    sget-object v8, Lcom/adapty/errors/AdaptyErrorCode;->PROFILE_WAS_CHANGED:Lcom/adapty/errors/AdaptyErrorCode;

    const/4 v9, 0x1

    const/4 v10, 0x0

    const/4 v6, 0x0

    const-string v7, "Profile was changed!"

    invoke-direct/range {v5 .. v10}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    throw v5

    :catchall_0
    move-exception v0

    move-object v4, p0

    move-object v5, p1

    move-object v6, p2

    move-object v9, p3

    move-object v7, p4

    move-object p1, v0

    instance-of p2, p1, Lcom/adapty/internal/data/cloud/Response$Error;

    if-eqz p2, :cond_8

    move-object p2, p1

    check-cast p2, Lcom/adapty/internal/data/cloud/Response$Error;

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/Response$Error;->getBackendError()Lcom/adapty/internal/data/models/BackendError;

    move-result-object p3

    if-eqz p3, :cond_8

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/Response$Error;->getBackendError()Lcom/adapty/internal/data/models/BackendError;

    move-result-object p2

    const-string p3, "INCORRECT_SEGMENT_HASH_ERROR"

    invoke-virtual {p2, p3}, Lcom/adapty/internal/data/models/BackendError;->containsErrorCode(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_8

    iget-object p2, v4, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfile()Lcom/adapty/internal/data/models/ProfileDto;

    move-result-object p2

    if-eqz p2, :cond_6

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ProfileDto;->getSegmentId()Ljava/lang/String;

    move-result-object p2

    invoke-static {v2, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_6

    invoke-direct {p0, v5, v6, v9, v7}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallOrVariationsFromCloud(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource$Regular;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    return-object p1

    :cond_6
    iget-object p2, v4, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/CloudRepository;->getProfile()Lcom/adapty/internal/data/cloud/Response;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/internal/data/models/ProfileDto;

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/ProfileDto;->getSegmentId()Ljava/lang/String;

    move-result-object p2

    invoke-static {v2, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_7

    invoke-direct {p0, v5, v6, v9, v7}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallOrVariationsFromCloud(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource$Regular;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    return-object p1

    :cond_7
    throw p1

    :cond_8
    throw p1
.end method

.method private final getPaywallUntargetedFromCloud(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Ly90;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Ly90;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->lifecycleManager:Lcom/adapty/internal/utils/LifecycleManager;

    invoke-virtual {v0}, Lcom/adapty/internal/utils/LifecycleManager;->onActivateAllowed()Ly90;

    move-result-object v0

    new-instance v1, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallUntargetedFromCloud$1;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object/from16 v5, p3

    invoke-direct/range {v1 .. v6}, Lcom/adapty/internal/domain/BasePlacementFetcher$getPaywallUntargetedFromCloud$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;LyF;)V

    invoke-static {v0, v1}, LC90;->T(Ly90;Lkotlin/jvm/functions/Function2;)LIv;

    move-result-object v2

    const/4 v6, 0x2

    const/4 v7, 0x0

    const-wide/16 v3, 0x3

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Lcom/adapty/internal/utils/UtilsKt;->retryIfNecessary$default(Ly90;JLkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object v8

    sget-object v11, Lcom/adapty/internal/domain/PlacementSource$Untargeted;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Untargeted;

    move-object v7, p0

    move-object v9, p1

    move-object v10, p2

    move-object/from16 v12, p3

    invoke-direct/range {v7 .. v12}, Lcom/adapty/internal/domain/BasePlacementFetcher;->handleFetchPaywallError(Ly90;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Ly90;

    move-result-object p1

    return-object p1
.end method

.method private final getRemoteFallbackEntityByVariationId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/adapty/internal/data/cloud/CloudRepository;->getVariationByIdFallback(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/cloud/Response;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cloud/Response;->getData()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/models/Variation;

    return-object p1
.end method

.method private final handleFetchPaywallError(Ly90;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ly90;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/PlacementSource;",
            "Lcom/adapty/internal/domain/VariationType;",
            ")",
            "Ly90;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/domain/BasePlacementFetcher$handleFetchPaywallError$1;

    const/4 v6, 0x0

    move-object v1, p0

    move-object v2, p2

    move-object v3, p3

    move-object v5, p4

    move-object v4, p5

    invoke-direct/range {v0 .. v6}, Lcom/adapty/internal/domain/BasePlacementFetcher$handleFetchPaywallError$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Lcom/adapty/internal/domain/PlacementSource;LyF;)V

    new-instance p2, LJ90;

    invoke-direct {p2, p1, v0}, LJ90;-><init>(Ly90;LHe0;)V

    return-object p2
.end method

.method private final pickVariation(Ljava/util/Collection;Ljava/lang/String;)Lcom/adapty/internal/data/models/Variation;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Collection<",
            "+",
            "Lcom/adapty/internal/data/models/Variation;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Lcom/adapty/internal/data/models/Variation;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->variationPicker:Lcom/adapty/internal/utils/VariationPicker;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/utils/VariationPicker;->pick(Ljava/util/Collection;Ljava/lang/String;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    return-object p1
.end method

.method private final pickVariationWithSourceFromDeviceOrNull(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;Lcom/adapty/internal/domain/PlacementSource$Regular;)Lkotlin/Pair;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/internal/domain/VariationType;",
            "Lcom/adapty/internal/domain/PlacementSource$Regular;",
            ")",
            "Lkotlin/Pair<",
            "Lcom/adapty/internal/data/models/Variation;",
            "Lcom/adapty/internal/domain/PlacementSource;",
            ">;"
        }
    .end annotation

    const-string v0, "en"

    filled-new-array {p2, v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v3

    const/16 v6, 0x8

    const/4 v7, 0x0

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p1

    move-object v4, p3

    invoke-static/range {v1 .. v7}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getEntityFromCache$default(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/util/Set;Lcom/adapty/internal/domain/VariationType;Ljava/lang/Long;ILjava/lang/Object;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1

    move-object v7, v4

    move-object v4, v2

    const/4 p3, 0x0

    if-nez p1, :cond_3

    invoke-direct {p0, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getLocalFallbackEntities(Ljava/lang/String;)Ljava/util/List;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, v1, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v3

    :try_start_0
    move-object v2, p1

    check-cast v2, Ljava/util/Collection;

    move-object v5, p2

    move-object v6, p4

    invoke-direct/range {v1 .. v7}, Lcom/adapty/internal/domain/BasePlacementFetcher;->extractSingleVariation(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    instance-of p2, p1, LiI1;

    if-eqz p2, :cond_1

    move-object p1, p3

    :cond_1
    check-cast p1, Lcom/adapty/internal/data/models/Variation;

    if-nez p1, :cond_2

    :goto_1
    return-object p3

    :cond_2
    sget-object p2, Lcom/adapty/internal/domain/PlacementSource$Fallback$Local;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Fallback$Local;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :cond_3
    move-object v5, p2

    move-object v6, p4

    iget-object p2, v1, Lcom/adapty/internal/domain/BasePlacementFetcher;->checkpointHolder:Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;

    invoke-virtual {v6}, Lcom/adapty/internal/domain/PlacementSource$Regular;->getPlacementRequestId()Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p2, p4}, Lcom/adapty/internal/domain/FetchPaywallCheckpointHolder;->get(Ljava/lang/String;)Lcom/adapty/internal/domain/CheckPoint;

    move-result-object p2

    instance-of p4, p2, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;

    if-eqz p4, :cond_4

    check-cast p2, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;

    goto :goto_2

    :cond_4
    move-object p2, p3

    :goto_2
    if-eqz p2, :cond_5

    invoke-virtual {p2}, Lcom/adapty/internal/domain/CheckPoint$VariationAssigned;->getVariationId()Ljava/lang/String;

    move-result-object p2

    goto :goto_3

    :cond_5
    move-object p2, p3

    :goto_3
    const/4 p4, 0x1

    if-eqz p2, :cond_6

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/Variation;->getVariationId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_4

    :cond_6
    move v0, p4

    :goto_4
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/Variation;->getSnapshotAt()J

    move-result-wide v2

    iget-object v8, v1, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v8}, Lcom/adapty/internal/data/cache/CacheRepository;->getFallbackPaywallsSnapshotAt()Ljava/lang/Long;

    move-result-object v8

    const-wide/16 v9, 0x0

    invoke-static {v8, v9, v10, p4, p3}, Lcom/adapty/internal/utils/UtilsKt;->orDefault$default(Ljava/lang/Long;JILjava/lang/Object;)J

    move-result-wide v8

    cmp-long v2, v2, v8

    if-ltz v2, :cond_7

    goto :goto_5

    :cond_7
    const/4 p4, 0x0

    :goto_5
    if-eqz v0, :cond_8

    if-eqz p4, :cond_8

    sget-object p2, Lcom/adapty/internal/domain/PlacementSource$Cache;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Cache;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :cond_8
    invoke-direct {p0, v4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getLocalFallbackEntities(Ljava/lang/String;)Ljava/util/List;

    move-result-object p4

    if-nez p4, :cond_9

    sget-object p2, Lcom/adapty/internal/domain/PlacementSource$Cache;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Cache;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :cond_9
    if-nez p2, :cond_c

    iget-object p2, v1, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v3

    :try_start_1
    move-object v2, p4

    check-cast v2, Ljava/util/Collection;

    invoke-direct/range {v1 .. v7}, Lcom/adapty/internal/domain/BasePlacementFetcher;->extractSingleVariation(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_6

    :catchall_1
    move-exception v0

    move-object p2, v0

    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    :goto_6
    instance-of p4, p2, LiI1;

    if-eqz p4, :cond_a

    goto :goto_7

    :cond_a
    move-object p3, p2

    :goto_7
    check-cast p3, Lcom/adapty/internal/data/models/Variation;

    if-nez p3, :cond_b

    sget-object p2, Lcom/adapty/internal/domain/PlacementSource$Cache;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Cache;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :cond_b
    sget-object p1, Lcom/adapty/internal/domain/PlacementSource$Fallback$Local;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Fallback$Local;

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p2

    :cond_c
    move-object v0, p4

    check-cast v0, Ljava/lang/Iterable;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_d
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_e

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/adapty/internal/data/models/Variation;

    invoke-virtual {v3}, Lcom/adapty/internal/data/models/Variation;->getVariationId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    goto :goto_8

    :cond_e
    move-object v2, p3

    :goto_8
    check-cast v2, Lcom/adapty/internal/data/models/Variation;

    if-eqz v2, :cond_f

    sget-object p1, Lcom/adapty/internal/domain/PlacementSource$Fallback$Local;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Fallback$Local;

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p2

    :cond_f
    iget-object v0, v1, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfileId()Ljava/lang/String;

    move-result-object v3

    :try_start_2
    move-object v2, p4

    check-cast v2, Ljava/util/Collection;

    invoke-direct/range {v1 .. v7}, Lcom/adapty/internal/domain/BasePlacementFetcher;->extractSingleVariation(Ljava/util/Collection;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/PlacementSource;Lcom/adapty/internal/domain/VariationType;)Lcom/adapty/internal/data/models/Variation;

    move-result-object p4
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_9

    :catchall_2
    move-exception v0

    move-object p4, v0

    invoke-static {p4}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p4

    :goto_9
    instance-of v0, p4, LiI1;

    if-eqz v0, :cond_10

    goto :goto_a

    :cond_10
    move-object p3, p4

    :goto_a
    check-cast p3, Lcom/adapty/internal/data/models/Variation;

    if-nez p3, :cond_11

    sget-object p2, Lcom/adapty/internal/domain/PlacementSource$Cache;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Cache;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3

    :cond_11
    invoke-virtual {p3}, Lcom/adapty/internal/data/models/Variation;->getVariationId()Ljava/lang/String;

    move-result-object p4

    invoke-static {p4, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_12

    sget-object p1, Lcom/adapty/internal/domain/PlacementSource$Fallback$Local;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Fallback$Local;

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, p3, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p2

    :cond_12
    sget-object p2, Lcom/adapty/internal/domain/PlacementSource$Cache;->INSTANCE:Lcom/adapty/internal/domain/PlacementSource$Cache;

    new-instance p3, Lkotlin/Pair;

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p3
.end method

.method private final saveEntityToCache(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V
    .locals 1

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->saveVariation(Ljava/lang/String;Lcom/adapty/internal/data/models/Variation;)V

    return-void
.end method

.method private final sendVariationAssignedEvent(Lcom/adapty/internal/data/models/Variation;Lcom/adapty/internal/domain/VariationType;)V
    .locals 7

    iget-object v0, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    sget-object v1, Lcom/adapty/internal/domain/BasePlacementFetcher$WhenMappings;->$EnumSwitchMapping$0:[I

    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    move-result p2

    aget p2, v1, p2

    const/4 v1, 0x1

    if-eq p2, v1, :cond_1

    const/4 v1, 0x2

    if-ne p2, v1, :cond_0

    const-string p2, "flow_variation_assigned"

    :goto_0
    move-object v1, p2

    goto :goto_1

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_1
    const-string p2, "onboarding_variation_assigned"

    goto :goto_0

    :goto_1
    invoke-virtual {p1}, Lcom/adapty/internal/data/models/Variation;->getPlacement()Lcom/adapty/internal/data/models/Placement;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/internal/data/models/Placement;->getPlacementAudienceVersionId()Ljava/lang/String;

    move-result-object p2

    new-instance v2, Lkotlin/Pair;

    const-string v3, "placement_audience_version_id"

    invoke-direct {v2, v3, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/Variation;->getVariationId()Ljava/lang/String;

    move-result-object p2

    new-instance v3, Lkotlin/Pair;

    const-string v4, "variation_id"

    invoke-direct {v3, v4, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3}, [Lkotlin/Pair;

    move-result-object p2

    invoke-static {p2}, LfW0;->l0([Lkotlin/Pair;)Ljava/util/LinkedHashMap;

    move-result-object v2

    instance-of p2, p1, Lcom/adapty/internal/data/models/FlowDto;

    if-eqz p2, :cond_2

    check-cast p1, Lcom/adapty/internal/data/models/FlowDto;

    goto :goto_2

    :cond_2
    const/4 p1, 0x0

    :goto_2
    if-eqz p1, :cond_3

    invoke-virtual {p1}, Lcom/adapty/internal/data/models/FlowDto;->getViewConfigurationId()Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_3

    const-string p2, "flow_version_id"

    invoke-interface {v2, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_3
    const/16 v5, 0xc

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static/range {v0 .. v6}, Lcom/adapty/internal/data/cloud/AnalyticsTracker$DefaultImpls;->trackEvent$default(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;ILjava/lang/Object;)V

    return-void
.end method

.method private final syncPurchasesIfNeeded(LyF;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;

    iget v1, v0, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;

    invoke-direct {v0, p0, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;LyF;)V

    :goto_0
    iget-object p1, v0, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;->label:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/BasePlacementFetcher;->purchasesInteractor:Lcom/adapty/internal/domain/PurchasesInteractor;

    iput v3, v0, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$1;->label:I

    invoke-virtual {p1, v0}, Lcom/adapty/internal/domain/PurchasesInteractor;->syncPurchasesIfNeeded(LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    check-cast p1, Ly90;

    new-instance v0, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$$inlined$map$1;

    invoke-direct {v0, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$$inlined$map$1;-><init>(Ly90;)V

    new-instance p1, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$3;

    const/4 v1, 0x0

    invoke-direct {p1, v1}, Lcom/adapty/internal/domain/BasePlacementFetcher$syncPurchasesIfNeeded$3;-><init>(LyF;)V

    new-instance v1, LJ90;

    invoke-direct {v1, v0, p1}, LJ90;-><init>(Ly90;LHe0;)V

    return-object v1
.end method


# virtual methods
.method public final fetchFlow(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
            "I)",
            "Ly90;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchPolicy"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/internal/domain/VariationType;->Flow:Lcom/adapty/internal/domain/VariationType;

    new-instance v1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlow$1;

    invoke-direct {v1, p0, p1, p3, v0}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlow$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;ILcom/adapty/internal/domain/VariationType;)V

    new-instance p3, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlow$2;

    invoke-direct {p3, p2, p0, p1, v0}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlow$2;-><init>(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)V

    invoke-direct {p0, p2, v1, p3}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallInternal(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lte0;Lte0;)Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1;

    invoke-direct {p2, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$1;-><init>(Ly90;)V

    new-instance p1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2;

    invoke-direct {p1, p2}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlow$$inlined$filterVariationByTypeOrError$2;-><init>(Ly90;)V

    return-object p1
.end method

.method public final fetchFlowUntargeted(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchPolicy"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/internal/domain/VariationType;->Flow:Lcom/adapty/internal/domain/VariationType;

    new-instance v1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlowUntargeted$1;

    invoke-direct {v1, p0, p1, v0}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlowUntargeted$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)V

    new-instance v2, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlowUntargeted$2;

    invoke-direct {v2, p2, p0, p1, v0}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlowUntargeted$2;-><init>(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)V

    invoke-direct {p0, p2, v1, v2}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallInternal(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lte0;Lte0;)Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1;

    invoke-direct {p2, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$1;-><init>(Ly90;)V

    new-instance p1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2;

    invoke-direct {p1, p2}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchFlowUntargeted$$inlined$filterVariationByTypeOrError$2;-><init>(Ly90;)V

    return-object p1
.end method

.method public final fetchOnboarding(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
            "I)",
            "Ly90;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchPolicy"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v6, Lcom/adapty/internal/domain/VariationType;->Onboarding:Lcom/adapty/internal/domain/VariationType;

    new-instance v1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboarding$1;

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move v5, p4

    invoke-direct/range {v1 .. v6}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboarding$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;ILcom/adapty/internal/domain/VariationType;)V

    move-object p1, v1

    new-instance v1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboarding$2;

    move-object v2, p3

    move-object v5, v4

    move-object v4, v3

    move-object v3, p0

    invoke-direct/range {v1 .. v6}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboarding$2;-><init>(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)V

    move-object p2, v2

    move-object v2, v3

    invoke-direct {p0, p2, p1, v1}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallInternal(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lte0;Lte0;)Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1;

    invoke-direct {p2, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$1;-><init>(Ly90;)V

    new-instance p1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2;

    invoke-direct {p1, p2}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboarding$$inlined$filterVariationByTypeOrError$2;-><init>(Ly90;)V

    return-object p1
.end method

.method public final fetchOnboardingUntargeted(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "id"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchPolicy"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v6, Lcom/adapty/internal/domain/VariationType;->Onboarding:Lcom/adapty/internal/domain/VariationType;

    new-instance v0, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboardingUntargeted$1;

    invoke-direct {v0, p0, p1, p2, v6}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboardingUntargeted$1;-><init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)V

    new-instance v1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboardingUntargeted$2;

    move-object v3, p0

    move-object v4, p1

    move-object v5, p2

    move-object v2, p3

    invoke-direct/range {v1 .. v6}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboardingUntargeted$2;-><init>(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lcom/adapty/internal/domain/BasePlacementFetcher;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/internal/domain/VariationType;)V

    invoke-direct {p0, v2, v0, v1}, Lcom/adapty/internal/domain/BasePlacementFetcher;->getPaywallInternal(Lcom/adapty/models/AdaptyPlacementFetchPolicy;Lte0;Lte0;)Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1;

    invoke-direct {p2, p1}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$1;-><init>(Ly90;)V

    new-instance p1, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2;

    invoke-direct {p1, p2}, Lcom/adapty/internal/domain/BasePlacementFetcher$fetchOnboardingUntargeted$$inlined$filterVariationByTypeOrError$2;-><init>(Ly90;)V

    return-object p1
.end method
