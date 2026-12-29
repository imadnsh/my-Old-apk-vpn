.class public final Lcom/adapty/internal/domain/OnboardingInteractor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0001\u0018\u00002\u00020\u0001B\'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008\n\u0010\u000bJ3\u0010\u0015\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J+\u0010\u0017\u001a\u0008\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\u0010\u001a\u00020\u000f\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J/\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00142\u0008\u0010\u001a\u001a\u0004\u0018\u00010\u000c2\u0006\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001d\u001a\u00020\u001c\u00a2\u0006\u0004\u0008\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010#R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010$\u00a8\u0006%"
    }
    d2 = {
        "Lcom/adapty/internal/domain/OnboardingInteractor;",
        "",
        "Lcom/adapty/internal/domain/BasePlacementFetcher;",
        "onboardingFetcher",
        "Lcom/adapty/internal/utils/OnboardingMapper;",
        "onboardingMapper",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "analyticsTracker",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "<init>",
        "(Lcom/adapty/internal/domain/BasePlacementFetcher;Lcom/adapty/internal/utils/OnboardingMapper;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cache/CacheRepository;)V",
        "",
        "placementId",
        "locale",
        "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
        "fetchPolicy",
        "",
        "loadTimeout",
        "Ly90;",
        "Lcom/adapty/models/AdaptyOnboarding;",
        "getOnboarding",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;",
        "getOnboardingUntargeted",
        "(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;",
        "onboarding",
        "screenName",
        "screenOrder",
        "",
        "isLastScreen",
        "LTi2;",
        "logShowOnboardingInternal",
        "(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;IZ)V",
        "Lcom/adapty/internal/domain/BasePlacementFetcher;",
        "Lcom/adapty/internal/utils/OnboardingMapper;",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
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

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final onboardingFetcher:Lcom/adapty/internal/domain/BasePlacementFetcher;

.field private final onboardingMapper:Lcom/adapty/internal/utils/OnboardingMapper;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Lcom/adapty/internal/utils/OnboardingMapper;Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/cache/CacheRepository;)V
    .locals 1

    const-string v0, "onboardingFetcher"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onboardingMapper"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsTracker"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->onboardingFetcher:Lcom/adapty/internal/domain/BasePlacementFetcher;

    iput-object p2, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->onboardingMapper:Lcom/adapty/internal/utils/OnboardingMapper;

    iput-object p3, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    iput-object p4, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-void
.end method

.method public static final synthetic access$getOnboardingMapper$p(Lcom/adapty/internal/domain/OnboardingInteractor;)Lcom/adapty/internal/utils/OnboardingMapper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->onboardingMapper:Lcom/adapty/internal/utils/OnboardingMapper;

    return-object p0
.end method


# virtual methods
.method public final getOnboarding(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;
    .locals 1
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

    const-string v0, "placementId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchPolicy"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->onboardingFetcher:Lcom/adapty/internal/domain/BasePlacementFetcher;

    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/adapty/internal/domain/BasePlacementFetcher;->fetchOnboarding(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;

    move-result-object p1

    new-instance p3, Lcom/adapty/internal/domain/OnboardingInteractor$getOnboarding$$inlined$map$1;

    invoke-direct {p3, p1, p0, p2}, Lcom/adapty/internal/domain/OnboardingInteractor$getOnboarding$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/OnboardingInteractor;Ljava/lang/String;)V

    return-object p3
.end method

.method public final getOnboardingUntargeted(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;
    .locals 1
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

    const-string v0, "placementId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchPolicy"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->onboardingFetcher:Lcom/adapty/internal/domain/BasePlacementFetcher;

    invoke-virtual {v0, p1, p2, p3}, Lcom/adapty/internal/domain/BasePlacementFetcher;->fetchOnboardingUntargeted(Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;

    move-result-object p1

    new-instance p3, Lcom/adapty/internal/domain/OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1;

    invoke-direct {p3, p1, p0, p2}, Lcom/adapty/internal/domain/OnboardingInteractor$getOnboardingUntargeted$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/OnboardingInteractor;Ljava/lang/String;)V

    return-object p3
.end method

.method public final logShowOnboardingInternal(Lcom/adapty/models/AdaptyOnboarding;Ljava/lang/String;IZ)V
    .locals 8

    const-string v0, "onboarding"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyOnboarding;->getVariationId()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Lkotlin/Pair;

    const-string v3, "variation_id"

    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    new-instance v3, Lkotlin/Pair;

    const-string v4, "onboarding_screen_order"

    invoke-direct {v3, v4, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p4

    new-instance v0, Lkotlin/Pair;

    const-string v4, "onboarding_latest_screen"

    invoke-direct {v0, v4, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v3, v0}, [Lkotlin/Pair;

    move-result-object p4

    invoke-static {p4}, LfW0;->i0([Lkotlin/Pair;)Ljava/util/HashMap;

    move-result-object v3

    if-eqz p2, :cond_0

    const-string p4, "onboarding_screen_name"

    invoke-virtual {v3, p4, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    const/16 v6, 0xc

    const/4 v7, 0x0

    const-string v2, "new_onboarding_screen_showed"

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-static/range {v1 .. v7}, Lcom/adapty/internal/data/cloud/AnalyticsTracker$DefaultImpls;->trackEvent$default(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Ljava/lang/String;Ljava/util/Map;Lkotlin/jvm/functions/Function2;Lcom/adapty/utils/ErrorCallback;ILjava/lang/Object;)V

    if-nez p3, :cond_1

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyOnboarding;->getPlacement()Lcom/adapty/models/AdaptyPlacement;

    move-result-object p2

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyPlacement;->isTrackingPurchases$adapty_release()Z

    move-result p2

    if-eqz p2, :cond_1

    iget-object p2, p0, Lcom/adapty/internal/domain/OnboardingInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyOnboarding;->getVariationId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/adapty/internal/data/cache/CacheRepository;->saveOnboardingVariationId(Ljava/lang/String;)V

    :cond_1
    return-void
.end method
