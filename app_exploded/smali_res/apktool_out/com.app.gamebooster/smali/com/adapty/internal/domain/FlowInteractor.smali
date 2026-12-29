.class public final Lcom/adapty/internal/domain/FlowInteractor;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/domain/FlowInteractor$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\u0008\u0001\u0018\u0000 +2\u00020\u0001:\u0001+B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\u0008\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\u0008\u000c\u0010\rJ-\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002\u00a2\u0006\u0004\u0008\u0012\u0010\u0013JA\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00112\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00112\u0006\u0010\u0010\u001a\u00020\u000e2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u000eH\u0002\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J+\u0010\u001f\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008\u001f\u0010 J#\u0010!\u001a\u0008\u0012\u0004\u0012\u00020\u001e0\u001d2\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019\u00a2\u0006\u0004\u0008!\u0010\"J9\u0010$\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00010\u00110\u001d2\u0006\u0010#\u001a\u00020\u001e2\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001c\u001a\u00020\u001b\u00a2\u0006\u0004\u0008$\u0010%R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010&R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\'R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0007\u0010(R\u0014\u0010\t\u001a\u00020\u00088\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\t\u0010)R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u000b\u0010*\u00a8\u0006,"
    }
    d2 = {
        "Lcom/adapty/internal/domain/FlowInteractor;",
        "",
        "Lcom/adapty/internal/domain/BasePlacementFetcher;",
        "flowFetcher",
        "Lcom/adapty/internal/utils/FlowMapper;",
        "flowMapper",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "authInteractor",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "cloudRepository",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "cacheRepository",
        "<init>",
        "(Lcom/adapty/internal/domain/BasePlacementFetcher;Lcom/adapty/internal/utils/FlowMapper;Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;)V",
        "",
        "flowId",
        "viewConfigurationId",
        "",
        "getLocalViewConfig",
        "(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;",
        "rawConfig",
        "locale",
        "wrapViewConfigIfNeeded",
        "(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;",
        "placementId",
        "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
        "fetchPolicy",
        "",
        "loadTimeout",
        "Ly90;",
        "Lcom/adapty/models/AdaptyFlow;",
        "getFlow",
        "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;",
        "getFlowUntargeted",
        "(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;",
        "flow",
        "getViewConfiguration",
        "(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;I)Ly90;",
        "Lcom/adapty/internal/domain/BasePlacementFetcher;",
        "Lcom/adapty/internal/utils/FlowMapper;",
        "Lcom/adapty/internal/domain/AuthInteractor;",
        "Lcom/adapty/internal/data/cloud/CloudRepository;",
        "Lcom/adapty/internal/data/cache/CacheRepository;",
        "Companion",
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


# static fields
.field private static final Companion:Lcom/adapty/internal/domain/FlowInteractor$Companion;

.field public static final DATA_KEY:Ljava/lang/String; = "data"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final LANG_KEY:Ljava/lang/String; = "lang"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PAYWALL_BUILDER_CONFIG_KEY:Ljava/lang/String; = "paywall_builder_config"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final PAYWALL_BUILDER_ID_KEY:Ljava/lang/String; = "paywall_builder_id"
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

.field private final cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

.field private final cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

.field private final flowFetcher:Lcom/adapty/internal/domain/BasePlacementFetcher;

.field private final flowMapper:Lcom/adapty/internal/utils/FlowMapper;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/domain/FlowInteractor$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/domain/FlowInteractor$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/domain/FlowInteractor;->Companion:Lcom/adapty/internal/domain/FlowInteractor$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/internal/domain/BasePlacementFetcher;Lcom/adapty/internal/utils/FlowMapper;Lcom/adapty/internal/domain/AuthInteractor;Lcom/adapty/internal/data/cloud/CloudRepository;Lcom/adapty/internal/data/cache/CacheRepository;)V
    .locals 1

    const-string v0, "flowFetcher"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowMapper"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "authInteractor"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cloudRepository"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "cacheRepository"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/domain/FlowInteractor;->flowFetcher:Lcom/adapty/internal/domain/BasePlacementFetcher;

    iput-object p2, p0, Lcom/adapty/internal/domain/FlowInteractor;->flowMapper:Lcom/adapty/internal/utils/FlowMapper;

    iput-object p3, p0, Lcom/adapty/internal/domain/FlowInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    iput-object p4, p0, Lcom/adapty/internal/domain/FlowInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    iput-object p5, p0, Lcom/adapty/internal/domain/FlowInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-void
.end method

.method public static final synthetic access$getCacheRepository$p(Lcom/adapty/internal/domain/FlowInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/FlowInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    return-object p0
.end method

.method public static final synthetic access$getCloudRepository$p(Lcom/adapty/internal/domain/FlowInteractor;)Lcom/adapty/internal/data/cloud/CloudRepository;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/FlowInteractor;->cloudRepository:Lcom/adapty/internal/data/cloud/CloudRepository;

    return-object p0
.end method

.method public static final synthetic access$getFlowMapper$p(Lcom/adapty/internal/domain/FlowInteractor;)Lcom/adapty/internal/utils/FlowMapper;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/domain/FlowInteractor;->flowMapper:Lcom/adapty/internal/utils/FlowMapper;

    return-object p0
.end method

.method public static final synthetic access$getLocalViewConfig(Lcom/adapty/internal/domain/FlowInteractor;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/domain/FlowInteractor;->getLocalViewConfig(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$wrapViewConfigIfNeeded(Lcom/adapty/internal/domain/FlowInteractor;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lcom/adapty/internal/domain/FlowInteractor;->wrapViewConfigIfNeeded(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method private final getLocalViewConfig(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/internal/domain/FlowInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getFlowViewConfig(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    if-nez p1, :cond_0

    iget-object p1, p0, Lcom/adapty/internal/domain/FlowInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/data/cache/CacheRepository;->getFlowViewConfigFallback(Ljava/lang/String;)Ljava/util/Map;

    move-result-object p1

    :cond_0
    return-object p1
.end method

.method private final wrapViewConfigIfNeeded(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    const-string v0, "paywall_builder_config"

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-string v1, "data"

    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Ljava/util/Map;

    if-eqz v2, :cond_0

    check-cast v1, Ljava/util/Map;

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    invoke-interface {v1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance v1, LGV0;

    invoke-direct {v1}, LGV0;-><init>()V

    const-string v2, "paywall_builder_id"

    invoke-virtual {v1, v2, p2}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v1, v0, p1}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p3, :cond_2

    const-string p1, "lang"

    invoke-virtual {v1, p1, p3}, LGV0;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2
    invoke-virtual {v1}, LGV0;->b()LGV0;

    move-result-object p1

    :cond_3
    :goto_1
    return-object p1
.end method


# virtual methods
.method public final getFlow(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
            "I)",
            "Ly90;"
        }
    .end annotation

    const-string v0, "placementId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchPolicy"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/domain/FlowInteractor;->flowFetcher:Lcom/adapty/internal/domain/BasePlacementFetcher;

    invoke-virtual {v0, p1, p2, p3}, Lcom/adapty/internal/domain/BasePlacementFetcher;->fetchFlow(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;I)Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/FlowInteractor$getFlow$$inlined$map$1;

    invoke-direct {p2, p1, p0}, Lcom/adapty/internal/domain/FlowInteractor$getFlow$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/FlowInteractor;)V

    return-object p2
.end method

.method public final getFlowUntargeted(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPlacementFetchPolicy;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "placementId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fetchPolicy"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/domain/FlowInteractor;->flowFetcher:Lcom/adapty/internal/domain/BasePlacementFetcher;

    invoke-virtual {v0, p1, p2}, Lcom/adapty/internal/domain/BasePlacementFetcher;->fetchFlowUntargeted(Ljava/lang/String;Lcom/adapty/models/AdaptyPlacementFetchPolicy;)Ly90;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/domain/FlowInteractor$getFlowUntargeted$$inlined$map$1;

    invoke-direct {p2, p1, p0}, Lcom/adapty/internal/domain/FlowInteractor$getFlowUntargeted$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/FlowInteractor;)V

    return-object p2
.end method

.method public final getViewConfiguration(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;I)Ly90;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/models/AdaptyFlow;",
            "Ljava/lang/String;",
            "I)",
            "Ly90;"
        }
    .end annotation

    move/from16 v0, p3

    const-string v1, "flow"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    if-eqz p2, :cond_2

    invoke-static/range {p2 .. p2}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    invoke-interface {v4}, Ljava/lang/CharSequence;->length()I

    move-result v5

    if-lez v5, :cond_0

    goto :goto_0

    :cond_0
    move-object v4, v1

    :goto_0
    if-nez v4, :cond_1

    goto :goto_2

    :cond_1
    :goto_1
    move-object v6, v4

    goto :goto_3

    :cond_2
    :goto_2
    const-string v4, "en"

    goto :goto_1

    :goto_3
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyFlow;->getViewConfigurationId$adapty_release()Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_3

    new-instance v0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$viewConfigurationId$1;

    invoke-direct {v0, v1}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$viewConfigurationId$1;-><init>(LyF;)V

    new-instance v1, LfK;

    invoke-direct {v1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object v1

    :cond_3
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyFlow;->getViewConfig$adapty_release()Ljava/util/Map;

    move-result-object v5

    if-eqz v5, :cond_4

    invoke-direct {p0, v5, v4, v6}, Lcom/adapty/internal/domain/FlowInteractor;->wrapViewConfigIfNeeded(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    new-instance v1, LfK;

    const/4 v3, 0x1

    invoke-direct {v1, v0, v3}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object v1

    :cond_4
    iget-object v5, p0, Lcom/adapty/internal/domain/FlowInteractor;->cacheRepository:Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v5}, Lcom/adapty/internal/data/cache/CacheRepository;->getProfile()Lcom/adapty/internal/data/models/ProfileDto;

    move-result-object v5

    if-eqz v5, :cond_5

    invoke-virtual {v5}, Lcom/adapty/internal/data/models/ProfileDto;->isTestUser()Ljava/lang/Boolean;

    move-result-object v5

    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    goto :goto_4

    :cond_5
    const/4 v5, 0x0

    :goto_4
    if-nez v5, :cond_6

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyFlow;->getId()Ljava/lang/String;

    move-result-object v7

    invoke-direct {p0, v7, v4}, Lcom/adapty/internal/domain/FlowInteractor;->getLocalViewConfig(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v7

    if-eqz v7, :cond_6

    invoke-direct {p0, v7, v4, v6}, Lcom/adapty/internal/domain/FlowInteractor;->wrapViewConfigIfNeeded(Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    new-instance v1, LfK;

    const/4 v3, 0x1

    invoke-direct {v1, v0, v3}, LfK;-><init>(Ljava/lang/Object;I)V

    return-object v1

    :cond_6
    iget-object v7, p0, Lcom/adapty/internal/domain/FlowInteractor;->authInteractor:Lcom/adapty/internal/domain/AuthInteractor;

    new-instance v11, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;

    invoke-direct {v11, p0, p1, v4, v1}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$baseFlow$1;-><init>(Lcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;LyF;)V

    const/4 v12, 0x3

    const/4 v13, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    invoke-static/range {v7 .. v13}, Lcom/adapty/internal/domain/AuthInteractor;->runWhenAuthDataSynced$default(Lcom/adapty/internal/domain/AuthInteractor;JLte0;Lkotlin/jvm/functions/Function1;ILjava/lang/Object;)Ly90;

    move-result-object v7

    const v8, 0x7fffffff

    if-ne v0, v8, :cond_7

    goto :goto_5

    :cond_7
    add-int/lit16 v0, v0, -0x1f4

    invoke-static {v7, v0}, Lcom/adapty/internal/utils/UtilsKt;->timeout(Ly90;I)Ly90;

    move-result-object v7

    :goto_5
    new-instance v0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;

    invoke-direct {v0, p0, p1, v4, v1}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$3;-><init>(Lcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;LyF;)V

    new-instance v8, LJ90;

    invoke-direct {v8, v7, v0}, LJ90;-><init>(Ly90;LHe0;)V

    new-instance v0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$4;

    move v1, v5

    const/4 v5, 0x0

    move-object v2, p0

    move-object v3, p1

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$4;-><init>(ZLcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;LyF;)V

    new-instance v1, LJ90;

    invoke-direct {v1, v8, v0}, LJ90;-><init>(Ly90;LHe0;)V

    new-instance v0, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;

    move-object v5, v6

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/domain/FlowInteractor$getViewConfiguration$$inlined$map$1;-><init>(Ly90;Lcom/adapty/internal/domain/FlowInteractor;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method
