.class public final Lcom/adapty/internal/utils/FlowMapper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0001\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\u0008J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\u000cR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"
    }
    d2 = {
        "Lcom/adapty/internal/utils/FlowMapper;",
        "",
        "placementMapper",
        "Lcom/adapty/internal/utils/PlacementMapper;",
        "remoteConfigMapper",
        "Lcom/adapty/internal/utils/RemoteConfigMapper;",
        "productMapper",
        "Lcom/adapty/internal/utils/ProductMapper;",
        "(Lcom/adapty/internal/utils/PlacementMapper;Lcom/adapty/internal/utils/RemoteConfigMapper;Lcom/adapty/internal/utils/ProductMapper;)V",
        "map",
        "Lcom/adapty/models/AdaptyFlow;",
        "flowDto",
        "Lcom/adapty/internal/data/models/FlowDto;",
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
.field private final placementMapper:Lcom/adapty/internal/utils/PlacementMapper;

.field private final productMapper:Lcom/adapty/internal/utils/ProductMapper;

.field private final remoteConfigMapper:Lcom/adapty/internal/utils/RemoteConfigMapper;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/utils/PlacementMapper;Lcom/adapty/internal/utils/RemoteConfigMapper;Lcom/adapty/internal/utils/ProductMapper;)V
    .locals 1

    const-string v0, "placementMapper"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "remoteConfigMapper"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productMapper"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/utils/FlowMapper;->placementMapper:Lcom/adapty/internal/utils/PlacementMapper;

    iput-object p2, p0, Lcom/adapty/internal/utils/FlowMapper;->remoteConfigMapper:Lcom/adapty/internal/utils/RemoteConfigMapper;

    iput-object p3, p0, Lcom/adapty/internal/utils/FlowMapper;->productMapper:Lcom/adapty/internal/utils/ProductMapper;

    return-void
.end method


# virtual methods
.method public final map(Lcom/adapty/internal/data/models/FlowDto;)Lcom/adapty/models/AdaptyFlow;
    .locals 16

    move-object/from16 v0, p0

    const-string v1, "flowDto"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v0, Lcom/adapty/internal/utils/FlowMapper;->placementMapper:Lcom/adapty/internal/utils/PlacementMapper;

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/Variation;->getPlacement()Lcom/adapty/internal/data/models/Placement;

    move-result-object v3

    invoke-virtual {v1, v3}, Lcom/adapty/internal/utils/PlacementMapper;->map(Lcom/adapty/internal/data/models/Placement;)Lcom/adapty/models/AdaptyPlacement;

    move-result-object v8

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/FlowDto;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/Variation;->getVariationId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/FlowDto;->getName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/FlowDto;->getRemoteConfigs()Ljava/util/List;

    move-result-object v4

    sget-object v5, Ls00;->a:Ls00;

    if-nez v4, :cond_0

    move-object v4, v5

    :cond_0
    check-cast v4, Ljava/lang/Iterable;

    iget-object v6, v0, Lcom/adapty/internal/utils/FlowMapper;->remoteConfigMapper:Lcom/adapty/internal/utils/RemoteConfigMapper;

    new-instance v7, Ljava/util/ArrayList;

    const/16 v9, 0xa

    invoke-static {v4, v9}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v10

    invoke-direct {v7, v10}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Lcom/adapty/internal/data/models/RemoteConfigDto;

    invoke-virtual {v6, v10}, Lcom/adapty/internal/utils/RemoteConfigMapper;->map(Lcom/adapty/internal/data/models/RemoteConfigDto;)Lcom/adapty/models/AdaptyRemoteConfig;

    move-result-object v10

    invoke-interface {v7, v10}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    invoke-static {v7}, Lcom/adapty/internal/utils/UtilsKt;->immutableWithInterop(Ljava/util/List;)Lcom/adapty/utils/ImmutableList;

    move-result-object v12

    move-object v13, v11

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/FlowDto;->getViewConfigurationId()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/FlowDto;->getPaywalls()Ljava/util/List;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_1

    :cond_2
    move-object v5, v4

    :goto_1
    check-cast v5, Ljava/lang/Iterable;

    new-instance v14, Ljava/util/ArrayList;

    invoke-static {v5, v9}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v14, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v15

    :goto_2
    invoke-interface {v15}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v15}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/internal/data/models/FlowPaywallDto;

    move-object v5, v4

    new-instance v4, Lcom/adapty/models/AdaptyFlowPaywall;

    move-object v6, v5

    invoke-virtual {v6}, Lcom/adapty/internal/data/models/FlowPaywallDto;->getId()Ljava/lang/String;

    move-result-object v5

    move-object v7, v6

    invoke-virtual {v7}, Lcom/adapty/internal/data/models/FlowPaywallDto;->getVariationId()Ljava/lang/String;

    move-result-object v6

    move-object v9, v7

    invoke-virtual {v9}, Lcom/adapty/internal/data/models/FlowPaywallDto;->getName()Ljava/lang/String;

    move-result-object v7

    iget-object v10, v0, Lcom/adapty/internal/utils/FlowMapper;->productMapper:Lcom/adapty/internal/utils/ProductMapper;

    invoke-virtual {v9}, Lcom/adapty/internal/data/models/FlowPaywallDto;->getProducts()Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v10, v0}, Lcom/adapty/internal/utils/ProductMapper;->map(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    invoke-virtual {v9}, Lcom/adapty/internal/data/models/FlowPaywallDto;->getWebPurchaseUrl()Ljava/lang/String;

    move-result-object v10

    move-object v9, v0

    invoke-direct/range {v4 .. v10}, Lcom/adapty/models/AdaptyFlowPaywall;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/models/AdaptyPlacement;Ljava/util/List;Ljava/lang/String;)V

    invoke-interface {v14, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    move-object/from16 v0, p0

    goto :goto_2

    :cond_3
    invoke-static {v14}, Lcom/adapty/internal/utils/UtilsKt;->immutableWithInterop(Ljava/util/List;)Lcom/adapty/utils/ImmutableList;

    move-result-object v10

    invoke-virtual {v2}, Lcom/adapty/internal/data/models/Variation;->getSnapshotAt()J

    move-result-wide v4

    move-object v7, v13

    move-wide v13, v4

    new-instance v4, Lcom/adapty/models/AdaptyFlow;

    move-object v9, v8

    move-object v8, v12

    const/4 v12, 0x0

    move-object v5, v1

    move-object v6, v3

    invoke-direct/range {v4 .. v14}, Lcom/adapty/models/AdaptyFlow;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/adapty/utils/ImmutableList;Lcom/adapty/models/AdaptyPlacement;Lcom/adapty/utils/ImmutableList;Ljava/lang/String;Ljava/util/Map;J)V

    return-object v4
.end method
