.class public final Lcom/adapty/ui/internal/store/FlowStateFactoryKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000D\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a*\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u000c\u0010\u0004\u001a\u0008\u0012\u0004\u0012\u00020\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0000\u001a\"\u0010\u0008\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u000c\u001a\u00020\r2\u0008\u0010\u000e\u001a\u0004\u0018\u00010\tH\u0000\u001a$\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00100\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a\u0010\u0010\u0015\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u0003H\u0000\u00a8\u0006\u0017"
    }
    d2 = {
        "associateProductsToIds",
        "",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "products",
        "",
        "flow",
        "Lcom/adapty/models/AdaptyFlow;",
        "buildInitialState",
        "Lcom/adapty/ui/internal/store/FlowState;",
        "userArgs",
        "Lcom/adapty/ui/internal/ui/UserArgs;",
        "isObserverMode",
        "",
        "previousState",
        "buildLocalAssetsMap",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "viewConfig",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "customAssets",
        "Lcom/adapty/ui/AdaptyCustomAssets;",
        "resolveProductKey",
        "product",
        "adapty-ui_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final associateProductsToIds(Ljava/util/List;Lcom/adapty/models/AdaptyFlow;)Ljava/util/Map;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/models/AdaptyFlow;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;"
        }
    .end annotation

    const-string v0, "products"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flow"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p0, Lt00;->a:Lt00;

    return-object p0

    :cond_0
    invoke-static {p1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->extractProducts(Lcom/adapty/models/AdaptyFlow;)Ljava/util/List;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/internal/domain/models/BackendProduct;

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/BackendProduct;->getFlowProductId()Ljava/lang/String;

    move-result-object v2

    if-nez v2, :cond_2

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/BackendProduct;->getId()Ljava/lang/String;

    move-result-object v2

    :cond_2
    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/BackendProduct;->getVendorProductId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/BackendProduct;->getType()Lcom/adapty/internal/domain/models/ProductType;

    move-result-object v1

    instance-of v4, v1, Lcom/adapty/internal/domain/models/ProductType$Subscription;

    const/4 v5, 0x0

    if-eqz v4, :cond_3

    check-cast v1, Lcom/adapty/internal/domain/models/ProductType$Subscription;

    goto :goto_1

    :cond_3
    move-object v1, v5

    :goto_1
    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/ProductType$Subscription;->getSubscriptionData()Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, Lcom/adapty/internal/domain/models/BackendProduct$SubscriptionData;->getBasePlanId()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_4
    move-object v1, v5

    :goto_2
    move-object v4, p0

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    move-object v7, v6

    check-cast v7, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-virtual {v7}, Lcom/adapty/models/AdaptyPaywallProduct;->getVendorProductId()Ljava/lang/String;

    move-result-object v8

    invoke-static {v8, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_7

    invoke-virtual {v7}, Lcom/adapty/models/AdaptyPaywallProduct;->getSubscriptionDetails()Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    move-result-object v7

    const/4 v8, 0x1

    if-eqz v7, :cond_6

    invoke-virtual {v7}, Lcom/adapty/models/AdaptyProductSubscriptionDetails;->getBasePlanId()Ljava/lang/String;

    move-result-object v7

    invoke-static {v7, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    goto :goto_3

    :cond_6
    move v7, v8

    :goto_3
    if-eqz v7, :cond_7

    goto :goto_4

    :cond_7
    const/4 v8, 0x0

    :goto_4
    if-eqz v8, :cond_5

    goto :goto_5

    :cond_8
    move-object v6, v5

    :goto_5
    check-cast v6, Lcom/adapty/models/AdaptyPaywallProduct;

    if-eqz v6, :cond_9

    new-instance v5, Lkotlin/Pair;

    invoke-direct {v5, v2, v6}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_9
    if-eqz v5, :cond_1

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_a
    invoke-static {v0}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p0

    return-object p0
.end method

.method public static final buildInitialState(Lcom/adapty/ui/internal/ui/UserArgs;ZLcom/adapty/ui/internal/store/FlowState;)Lcom/adapty/ui/internal/store/FlowState;
    .locals 23

    const-string v0, "userArgs"

    move-object/from16 v1, p0

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getViewConfig$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v0

    new-instance v2, Lcom/adapty/ui/internal/store/ConfigState;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/utils/FlowMode;->getPlacementId()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getObserverModeHandler$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v6

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getEventListener$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    move-result-object v7

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getUserInsets$adapty_ui_release()Lcom/adapty/ui/AdaptyFlowInsets;

    move-result-object v8

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getCustomAssets$adapty_ui_release()Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object v9

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getTagResolver$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    move-result-object v10

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getTimerResolver$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    move-result-object v11

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getProductLoadingFailureCallback$adapty_ui_release()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    move-result-object v12

    move/from16 v4, p1

    invoke-direct/range {v2 .. v12}, Lcom/adapty/ui/internal/store/ConfigState;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getCustomAssets$adapty_ui_release()Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object v4

    invoke-static {v3, v4}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyCustomAssets;)Ljava/util/Map;

    move-result-object v4

    invoke-static {v0}, Lcom/adapty/ui/internal/utils/FlowModeKt;->isLive(Lcom/adapty/ui/internal/utils/FlowMode;)Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getProducts$adapty_ui_release()Ljava/util/List;

    move-result-object v1

    check-cast v0, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/utils/FlowMode$Live;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v0

    invoke-static {v1, v0}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->associateProductsToIds(Ljava/util/List;Lcom/adapty/models/AdaptyFlow;)Ljava/util/Map;

    move-result-object v0

    move-object v8, v0

    goto :goto_1

    :cond_0
    invoke-virtual {v1}, Lcom/adapty/ui/internal/ui/UserArgs;->getProducts$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    const/16 v1, 0xa

    invoke-static {v0, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-static {v1}, LgW0;->e0(I)I

    move-result v1

    const/16 v5, 0x10

    if-ge v1, v5, :cond_1

    move v1, v5

    :cond_1
    new-instance v5, Ljava/util/LinkedHashMap;

    invoke-direct {v5, v1}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v6, v1

    check-cast v6, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-static {v6}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->resolveProductKey(Lcom/adapty/models/AdaptyPaywallProduct;)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v5, v6, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    move-object v8, v5

    :goto_1
    new-instance v0, Lcom/adapty/ui/internal/store/FlowState;

    new-instance v6, Lcom/adapty/ui/internal/store/ProductsState;

    invoke-interface {v8}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, Lcom/adapty/ui/internal/store/LoadingStatus$Loaded;->INSTANCE:Lcom/adapty/ui/internal/store/LoadingStatus$Loaded;

    :goto_2
    move-object v9, v1

    goto :goto_3

    :cond_3
    sget-object v1, Lcom/adapty/ui/internal/store/LoadingStatus$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/LoadingStatus$Idle;

    goto :goto_2

    :goto_3
    const/4 v11, 0x4

    const/4 v12, 0x0

    const/4 v10, 0x0

    move-object v7, v6

    invoke-direct/range {v7 .. v12}, Lcom/adapty/ui/internal/store/ProductsState;-><init>(Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v7, Lcom/adapty/ui/internal/store/AssetsState;

    invoke-direct {v7, v4}, Lcom/adapty/ui/internal/store/AssetsState;-><init>(Ljava/util/Map;)V

    new-instance v8, Lcom/adapty/ui/internal/store/TextsState;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getTexts$adapty_ui_release()Ljava/util/Map;

    move-result-object v1

    invoke-direct {v8, v1}, Lcom/adapty/ui/internal/store/TextsState;-><init>(Ljava/util/Map;)V

    sget-object v9, Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;

    sget-object v10, Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;

    if-eqz p2, :cond_5

    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v1

    if-nez v1, :cond_4

    goto :goto_4

    :cond_4
    move-object v11, v1

    goto :goto_5

    :cond_5
    :goto_4
    new-instance v11, Lcom/adapty/ui/internal/store/NavigationState;

    const/4 v15, 0x6

    const/16 v16, 0x0

    sget-object v12, Lt00;->a:Lt00;

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v11 .. v16}, Lcom/adapty/ui/internal/store/NavigationState;-><init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :goto_5
    new-instance v12, Lcom/adapty/ui/internal/store/UiState;

    if-eqz p2, :cond_6

    invoke-virtual/range {p2 .. p2}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    if-eqz v1, :cond_6

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/UiState;->getFlowShown()Z

    move-result v1

    :goto_6
    move v14, v1

    goto :goto_7

    :cond_6
    const/4 v1, 0x0

    goto :goto_6

    :goto_7
    const/16 v21, 0xfc

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;-><init>(ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v4, v0

    move-object v5, v2

    invoke-direct/range {v4 .. v12}, Lcom/adapty/ui/internal/store/FlowState;-><init>(Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;)V

    return-object v4
.end method

.method public static final buildLocalAssetsMap(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyCustomAssets;)Ljava/util/Map;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Lcom/adapty/ui/AdaptyCustomAssets;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;"
        }
    .end annotation

    const-string v0, "viewConfig"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "customAssets"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getAssets$adapty_ui_release()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    instance-of v4, v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    if-eqz v4, :cond_1

    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;->getPreview$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getAssets$adapty_ui_release()Ljava/util/Map;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_3
    :goto_1
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_11

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    instance-of v3, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    const/4 v4, 0x0

    if-eqz v3, :cond_5

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_4

    invoke-virtual {p1, v3}, Lcom/adapty/ui/AdaptyCustomAssets;->getImage$adapty_ui_release(Ljava/lang/String;)Lcom/adapty/ui/AdaptyCustomImageAsset;

    move-result-object v3

    goto :goto_2

    :cond_4
    move-object v3, v4

    :goto_2
    instance-of v5, v3, Lcom/adapty/ui/AdaptyCustomImageAsset$Local;

    if-eqz v5, :cond_5

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    check-cast v3, Lcom/adapty/ui/AdaptyCustomImageAsset$Local;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomImageAsset;->getValue$adapty_ui_release()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v0, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    instance-of v3, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-eqz v3, :cond_7

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_6

    invoke-virtual {p1, v3}, Lcom/adapty/ui/AdaptyCustomAssets;->getImage$adapty_ui_release(Ljava/lang/String;)Lcom/adapty/ui/AdaptyCustomImageAsset;

    move-result-object v3

    goto :goto_3

    :cond_6
    move-object v3, v4

    :goto_3
    instance-of v5, v3, Lcom/adapty/ui/AdaptyCustomImageAsset$Local;

    if-eqz v5, :cond_7

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    check-cast v3, Lcom/adapty/ui/AdaptyCustomImageAsset$Local;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomImageAsset;->getValue$adapty_ui_release()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v0, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_7
    instance-of v3, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    if-eqz v3, :cond_a

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_8

    sget-object v5, Lcom/adapty/ui/AdaptyCustomAssets$AssetType;->COLOR:Lcom/adapty/ui/AdaptyCustomAssets$AssetType;

    sget-object v6, Lcom/adapty/ui/AdaptyCustomAssets$AssetType;->GRADIENT:Lcom/adapty/ui/AdaptyCustomAssets$AssetType;

    filled-new-array {v5, v6}, [Lcom/adapty/ui/AdaptyCustomAssets$AssetType;

    move-result-object v5

    invoke-static {v5}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lcom/adapty/ui/AdaptyCustomAssets;->getFirstAvailable$adapty_ui_release(Ljava/lang/String;Ljava/util/List;)Lcom/adapty/ui/AdaptyCustomAsset;

    move-result-object v3

    goto :goto_4

    :cond_8
    move-object v3, v4

    :goto_4
    instance-of v5, v3, Lcom/adapty/ui/AdaptyCustomColorAsset;

    if-eqz v5, :cond_9

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    check-cast v3, Lcom/adapty/ui/AdaptyCustomColorAsset;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomColorAsset;->getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    move-result-object v3

    invoke-interface {v0, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_5

    :cond_9
    instance-of v5, v3, Lcom/adapty/ui/AdaptyCustomGradientAsset;

    if-eqz v5, :cond_a

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    check-cast v3, Lcom/adapty/ui/AdaptyCustomGradientAsset;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomGradientAsset;->getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    move-result-object v3

    invoke-interface {v0, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_a
    :goto_5
    instance-of v3, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    if-eqz v3, :cond_d

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_b

    sget-object v5, Lcom/adapty/ui/AdaptyCustomAssets$AssetType;->GRADIENT:Lcom/adapty/ui/AdaptyCustomAssets$AssetType;

    sget-object v6, Lcom/adapty/ui/AdaptyCustomAssets$AssetType;->COLOR:Lcom/adapty/ui/AdaptyCustomAssets$AssetType;

    filled-new-array {v5, v6}, [Lcom/adapty/ui/AdaptyCustomAssets$AssetType;

    move-result-object v5

    invoke-static {v5}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-virtual {p1, v3, v5}, Lcom/adapty/ui/AdaptyCustomAssets;->getFirstAvailable$adapty_ui_release(Ljava/lang/String;Ljava/util/List;)Lcom/adapty/ui/AdaptyCustomAsset;

    move-result-object v3

    goto :goto_6

    :cond_b
    move-object v3, v4

    :goto_6
    instance-of v5, v3, Lcom/adapty/ui/AdaptyCustomColorAsset;

    if-eqz v5, :cond_c

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    check-cast v3, Lcom/adapty/ui/AdaptyCustomColorAsset;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomColorAsset;->getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Color;

    move-result-object v3

    invoke-interface {v0, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_7

    :cond_c
    instance-of v5, v3, Lcom/adapty/ui/AdaptyCustomGradientAsset;

    if-eqz v5, :cond_d

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    check-cast v3, Lcom/adapty/ui/AdaptyCustomGradientAsset;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomGradientAsset;->getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Gradient;

    move-result-object v3

    invoke-interface {v0, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    :goto_7
    instance-of v3, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    if-eqz v3, :cond_f

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_e

    invoke-virtual {p1, v3}, Lcom/adapty/ui/AdaptyCustomAssets;->getVideo$adapty_ui_release(Ljava/lang/String;)Lcom/adapty/ui/AdaptyCustomVideoAsset;

    move-result-object v3

    goto :goto_8

    :cond_e
    move-object v3, v4

    :goto_8
    if-eqz v3, :cond_f

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomVideoAsset;->getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    move-result-object v6

    invoke-interface {v0, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomVideoAsset;->getPreview$adapty_ui_release()Lcom/adapty/ui/AdaptyCustomImageAsset;

    move-result-object v3

    instance-of v5, v3, Lcom/adapty/ui/AdaptyCustomImageAsset$Local;

    if-eqz v5, :cond_f

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    check-cast v3, Lcom/adapty/ui/AdaptyCustomImageAsset$Local;

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyCustomImageAsset;->getValue$adapty_ui_release()Ljava/lang/Object;

    move-result-object v3

    invoke-interface {v0, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_f
    instance-of v3, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;

    if-eqz v3, :cond_3

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_10

    invoke-virtual {p1, v1}, Lcom/adapty/ui/AdaptyCustomAssets;->getFont$adapty_ui_release(Ljava/lang/String;)Lcom/adapty/ui/AdaptyCustomFontAsset;

    move-result-object v4

    :cond_10
    if-eqz v4, :cond_3

    invoke-static {v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyCustomFontAsset;->getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Font;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_1

    :cond_11
    return-object v0
.end method

.method private static final buildLocalAssetsMap$lambda$8$customAssetId(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const/4 v0, 0x0

    const-string v1, "@dark"

    invoke-static {p0, v1, v0}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p0, v1, p0}, Lx12;->i1(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "$$custom@dark"

    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const-string v0, "$$custom"

    invoke-virtual {p0, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final resolveProductKey(Lcom/adapty/models/AdaptyPaywallProduct;)Ljava/lang/String;
    .locals 1

    const-string v0, "product"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/adapty/models/AdaptyPaywallProduct;->getPayloadData$adapty_release()Lcom/adapty/models/AdaptyPaywallProduct$Payload;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/models/AdaptyPaywallProduct$Payload;->getFlowProductId()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Lcom/adapty/models/AdaptyPaywallProduct;->getPayloadData$adapty_release()Lcom/adapty/models/AdaptyPaywallProduct$Payload;

    move-result-object p0

    invoke-virtual {p0}, Lcom/adapty/models/AdaptyPaywallProduct$Payload;->getAdaptyProductId()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    return-object v0
.end method
