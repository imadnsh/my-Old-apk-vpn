.class public final Lcom/adapty/ui/internal/store/FlowReducerKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000P\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u001a\u0010\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0001H\u0002\u001a\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0002\u001a$\u0010\u0006\u001a\u00020\u00012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\t0\u00082\u0006\u0010\n\u001a\u00020\tH\u0002\u001a \u0010\u000b\u001a\u0008\u0012\u0004\u0012\u00020\r0\u000c2\u0006\u0010\u000e\u001a\u00020\u000f2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u0002\u001a*\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u000f\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c0\u00122\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0000\u001a&\u0010\u0015\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0016\u001a\u00020\u00012\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00180\u0008H\u0002\u001a&\u0010\u0019\u001a\u0014\u0012\u0004\u0012\u00020\u001a\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\r0\u000c0\u0012*\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002\u00a8\u0006\u001d"
    }
    d2 = {
        "customAssetId",
        "",
        "id",
        "extractPlainText",
        "richText",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;",
        "findFlowProductId",
        "items",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "product",
        "focusChangeEffects",
        "",
        "Lcom/adapty/ui/internal/store/Effect;",
        "state",
        "Lcom/adapty/ui/internal/store/FlowState;",
        "newFocusId",
        "reduce",
        "Lkotlin/Pair;",
        "message",
        "Lcom/adapty/ui/internal/store/Message;",
        "resolveTextParam",
        "value",
        "texts",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
        "resolvePendingSelections",
        "Lcom/adapty/ui/internal/store/ProductsState;",
        "flowShown",
        "",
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
.method private static final customAssetId(Ljava/lang/String;)Ljava/lang/String;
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

.method private static final extractPlainText(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)Ljava/lang/String;
    .locals 6

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;->getItems$adapty_ui_release()Ljava/util/List;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    instance-of v2, v1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText$Item$Text;

    if-eqz v2, :cond_0

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    sget-object v4, Lcom/adapty/ui/internal/store/FlowReducerKt$extractPlainText$1;->INSTANCE:Lcom/adapty/ui/internal/store/FlowReducerKt$extractPlainText$1;

    const/16 v5, 0x1e

    const-string v1, ""

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v5}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_2

    return-object p0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method private static final findFlowProductId(Ljava/util/Map;Lcom/adapty/models/AdaptyPaywallProduct;)Ljava/lang/String;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ">;",
            "Lcom/adapty/models/AdaptyPaywallProduct;",
            ")",
            "Ljava/lang/String;"
        }
    .end annotation

    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Ljava/util/Map$Entry;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    if-ne v1, p1, :cond_0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    check-cast v0, Ljava/util/Map$Entry;

    if-eqz v0, :cond_3

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    if-nez p0, :cond_2

    goto :goto_1

    :cond_2
    return-object p0

    :cond_3
    :goto_1
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct;->getVendorProductId()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static final focusChangeEffects(Lcom/adapty/ui/internal/store/FlowState;Ljava/lang/String;)Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/FlowState;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Effect;",
            ">;"
        }
    .end annotation

    new-instance v0, Lkotlin/Pair;

    const-string v1, "focusId"

    invoke-direct {v0, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/UiState;->getCurrentFocusId()Ljava/lang/String;

    move-result-object p1

    new-instance v1, Lkotlin/Pair;

    const-string v2, "oldFocusId"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, v1}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getNavigators$adapty_ui_release()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getScreens$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$ScreenBundle;->getScreens()Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenType()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Screen;->getOnFocusChange$adapty_ui_release()Ljava/util/List;

    move-result-object v4

    if-nez v4, :cond_2

    :cond_1
    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$NavigatorConfig;->getOnFocusChange()Ljava/util/List;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    check-cast v4, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v5, 0xa

    invoke-static {v4, v5}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v5

    invoke-direct {v3, v5}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/internal/ui/element/Action;

    new-instance v6, Lcom/adapty/ui/internal/ui/element/Action;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/Action;->getFunc$adapty_ui_release()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/Action;->getParams$adapty_ui_release()Ljava/util/Map;

    move-result-object v8

    invoke-static {v8, p1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v8

    invoke-virtual {v5}, Lcom/adapty/ui/internal/ui/element/Action;->getScope$adapty_ui_release()Lcom/adapty/ui/internal/utils/Scope;

    move-result-object v5

    invoke-direct {v6, v7, v8, v5}, Lcom/adapty/ui/internal/ui/element/Action;-><init>(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/internal/utils/Scope;)V

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    new-instance v4, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;

    invoke-direct {v4, v3, v2}, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_4
    return-object v0
.end method

.method public static final reduce(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/Message;)Lkotlin/Pair;
    .locals 29
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/FlowState;",
            "Lcom/adapty/ui/internal/store/Message;",
            ")",
            "Lkotlin/Pair<",
            "Lcom/adapty/ui/internal/store/FlowState;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Effect;",
            ">;>;"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v11, p1

    const-string v1, "state"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "message"

    invoke-static {v11, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    if-eqz v1, :cond_0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$ActionsRequested;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;->getActions()Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ActionsRequested;->getScreen()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    invoke-direct {v1, v3, v2}, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_0
    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$ToggleChanged;

    if-eqz v1, :cond_1

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$SetJSValue;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$ToggleChanged;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ToggleChanged;->getBinding()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ToggleChanged;->getValue()Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ToggleChanged;->getScreen()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    invoke-direct {v1, v3, v4, v2}, Lcom/adapty/ui/internal/store/Effect$SetJSValue;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_1
    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$ValueChanged;

    if-eqz v1, :cond_2

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$SetJSValue;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$ValueChanged;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ValueChanged;->getBinding()Lcom/adapty/ui/internal/utils/TwoWayBinding;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ValueChanged;->getValue()Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ValueChanged;->getScreen()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v2

    invoke-direct {v1, v3, v4, v2}, Lcom/adapty/ui/internal/store/Effect$SetJSValue;-><init>(Lcom/adapty/ui/internal/utils/TwoWayBinding;Ljava/lang/Object;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_2
    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$TimerCompleted;

    const/4 v12, 0x0

    const/4 v13, 0x1

    if-eqz v1, :cond_4

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$TimerCompleted;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->getActions()Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->getScreen()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v4

    invoke-direct {v1, v3, v4}, Lcom/adapty/ui/internal/store/Effect$ExecuteJSActions;-><init>(Ljava/util/List;Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    new-array v3, v13, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v1, v3, v12

    invoke-static {v3}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->getTimerId()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    new-instance v3, Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$TimerCompleted;->getTimerId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v2}, Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_4
    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;

    const/4 v14, 0x3

    const/4 v15, 0x2

    sget-object v2, Ls00;->a:Ls00;

    if-eqz v1, :cond_b

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getPurchase()Lcom/adapty/ui/internal/store/PurchaseFlowState;

    move-result-object v1

    instance-of v1, v1, Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;

    if-nez v1, :cond_5

    invoke-static {v0, v2}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_5
    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v1

    check-cast v11, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;->getProductId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/models/AdaptyPaywallProduct;

    if-nez v1, :cond_6

    invoke-static {v0, v2}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_6
    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v2

    invoke-static {v2}, Lcom/adapty/ui/internal/utils/FlowModeKt;->isLive(Lcom/adapty/ui/internal/utils/FlowMode;)Z

    move-result v2

    if-nez v2, :cond_7

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getShowPurchaseLoader$adapty_ui_release()Z

    move-result v17

    const/16 v25, 0xfe

    const/16 v26, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;->getProductId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;-><init>(Ljava/lang/String;)V

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$PreviewPurchase;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;->getProductId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;->getCallbackId()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Lcom/adapty/ui/internal/store/Effect$PreviewPurchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-array v3, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v1, v3, v12

    aput-object v2, v3, v13

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_7
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getShowPurchaseLoader$adapty_ui_release()Z

    move-result v17

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;->getCallbackId()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;->getProductId()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode()Z

    move-result v3

    if-eqz v3, :cond_8

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/ConfigState;->getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v3

    if-eqz v3, :cond_8

    new-instance v5, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;

    invoke-direct {v5, v1, v0}, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V

    const/16 v9, 0xef

    const/4 v10, 0x0

    move-object v0, v1

    const/4 v1, 0x0

    move-object v3, v2

    const/4 v2, 0x0

    move-object v4, v3

    const/4 v3, 0x0

    move-object v6, v4

    const/4 v4, 0x0

    move-object v7, v6

    const/4 v6, 0x0

    move-object v8, v7

    const/4 v7, 0x0

    move-object v11, v8

    const/4 v8, 0x0

    move-object/from16 v27, v11

    move-object v11, v0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v1

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ConfigState;->getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v2

    invoke-direct {v0, v11, v2}, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;)V

    new-array v2, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v27, v2, v12

    aput-object v0, v2, v13

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-static {v1, v0}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_8
    move-object v11, v1

    move-object/from16 v27, v2

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode()Z

    move-result v1

    if-eqz v1, :cond_9

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v1

    if-nez v1, :cond_9

    new-instance v5, Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;

    invoke-direct {v5, v11, v0}, Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    const/16 v25, 0xfe

    const/16 v26, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x6f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;

    invoke-direct {v1, v11}, Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;)V

    new-array v2, v14, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v27, v2, v12

    sget-object v3, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingHandler;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingHandler;

    aput-object v3, v2, v13

    aput-object v1, v2, v15

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_9
    new-array v1, v13, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v27, v1, v12

    invoke-static {v1}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v12

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v1

    if-eqz v1, :cond_a

    sget-object v1, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$HandlerInFullMode;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$HandlerInFullMode;

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_a
    new-instance v1, Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;

    invoke-direct {v1, v11}, Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;)V

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v5, Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;

    invoke-direct {v5, v11, v0}, Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    const/16 v25, 0xfe

    const/16 v26, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x6f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v12}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_b
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$PurchaseParamsReceived;

    const/4 v1, 0x0

    if-eqz v0, :cond_e

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getPurchase()Lcom/adapty/ui/internal/store/PurchaseFlowState;

    move-result-object v0

    instance-of v2, v0, Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;

    if-eqz v2, :cond_c

    check-cast v0, Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;

    goto :goto_0

    :cond_c
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_d

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/PurchaseFlowState$AwaitingParams;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    :cond_d
    new-instance v5, Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;

    check-cast v11, Lcom/adapty/ui/internal/store/Message$PurchaseParamsReceived;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$PurchaseParamsReceived;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v0

    invoke-direct {v5, v0, v1}, Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Ljava/lang/String;)V

    const/16 v9, 0xef

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseStarted;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$PurchaseParamsReceived;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseStarted;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;)V

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$PurchaseParamsReceived;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v3

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$PurchaseParamsReceived;->getParams()Lcom/adapty/models/AdaptyPurchaseParameters;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;)V

    new-array v3, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v1, v3, v12

    aput-object v2, v3, v13

    invoke-static {v3}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_e
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;

    const-string v3, "success"

    if-eqz v0, :cond_15

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v0

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v4

    invoke-static {v0, v4}, Lcom/adapty/ui/internal/store/FlowReducerKt;->findFlowProductId(Ljava/util/Map;Lcom/adapty/models/AdaptyPaywallProduct;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;->getResult()Lcom/adapty/models/AdaptyPurchaseResult;

    move-result-object v4

    instance-of v5, v4, Lcom/adapty/models/AdaptyPurchaseResult$Success;

    if-eqz v5, :cond_f

    goto :goto_1

    :cond_f
    instance-of v3, v4, Lcom/adapty/models/AdaptyPurchaseResult$UserCanceled;

    if-eqz v3, :cond_10

    const-string v3, "userCanceled"

    goto :goto_1

    :cond_10
    instance-of v3, v4, Lcom/adapty/models/AdaptyPurchaseResult$Pending;

    if-eqz v3, :cond_14

    const-string v3, "pending"

    :goto_1
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getPurchase()Lcom/adapty/ui/internal/store/PurchaseFlowState;

    move-result-object v4

    instance-of v5, v4, Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;

    if-eqz v5, :cond_11

    check-cast v4, Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;

    goto :goto_2

    :cond_11
    move-object v4, v1

    :goto_2
    if-eqz v4, :cond_12

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    :cond_12
    new-instance v4, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;

    invoke-direct {v4, v0, v3}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v5, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFinished;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;->getResult()Lcom/adapty/models/AdaptyPurchaseResult;

    move-result-object v6

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$PurchaseSucceeded;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v2

    invoke-direct {v5, v6, v2}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFinished;-><init>(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;)V

    new-array v2, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v4, v2, v12

    aput-object v5, v2, v13

    invoke-static {v2}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v11

    if-eqz v1, :cond_13

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;

    invoke-direct {v2, v1, v0, v3}, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_13
    sget-object v5, Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v21, 0xfe

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x6f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_14
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_15
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$PurchaseFailed;

    const-string v4, "fail"

    if-eqz v0, :cond_19

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v0

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$PurchaseFailed;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$PurchaseFailed;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v3

    invoke-static {v0, v3}, Lcom/adapty/ui/internal/store/FlowReducerKt;->findFlowProductId(Ljava/util/Map;Lcom/adapty/models/AdaptyPaywallProduct;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getPurchase()Lcom/adapty/ui/internal/store/PurchaseFlowState;

    move-result-object v3

    instance-of v5, v3, Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;

    if-eqz v5, :cond_16

    check-cast v3, Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;

    goto :goto_3

    :cond_16
    move-object v3, v1

    :goto_3
    if-eqz v3, :cond_17

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/PurchaseFlowState$InProgress;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    :cond_17
    new-instance v3, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;

    invoke-direct {v3, v0, v4}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v5, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFailed;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$PurchaseFailed;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object v6

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$PurchaseFailed;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v2

    invoke-direct {v5, v6, v2}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFailed;-><init>(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;)V

    new-array v2, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v3, v2, v12

    aput-object v5, v2, v13

    invoke-static {v2}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v11

    if-eqz v1, :cond_18

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;

    invoke-direct {v2, v1, v0, v4}, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_18
    sget-object v5, Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v21, 0xfe

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x6f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_19
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;

    if-eqz v0, :cond_1c

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/utils/FlowModeKt;->isLive(Lcom/adapty/ui/internal/utils/FlowMode;)Z

    move-result v0

    if-nez v0, :cond_1a

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getShowPurchaseLoader$adapty_ui_release()Z

    move-result v17

    const/16 v25, 0xfe

    const/16 v26, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;->getProductId()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, v3}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillPurchase;-><init>(Ljava/lang/String;)V

    new-instance v3, Lcom/adapty/ui/internal/store/Effect$PreviewPurchase;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;->getProductId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;->getCallbackId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v4, v2}, Lcom/adapty/ui/internal/store/Effect$PreviewPurchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-array v2, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v1, v2, v12

    aput-object v3, v2, v13

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_1a
    move-object/from16 v0, p0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v1

    move-object v3, v11

    check-cast v3, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;->getProductId()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/models/AdaptyPaywallProduct;

    if-nez v1, :cond_1b

    invoke-static {v0, v2}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_1b
    new-instance v2, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/utils/FlowMode$Live;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v4

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;->getOpenIn()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v1, v4, v3}, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_1c
    move-object/from16 v0, p0

    instance-of v5, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;

    if-eqz v5, :cond_23

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getRestore()Lcom/adapty/ui/internal/store/RestoreFlowState;

    move-result-object v1

    instance-of v1, v1, Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;

    if-nez v1, :cond_1d

    invoke-static {v0, v2}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_1d
    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v1

    invoke-static {v1}, Lcom/adapty/ui/internal/utils/FlowModeKt;->isLive(Lcom/adapty/ui/internal/utils/FlowMode;)Z

    move-result v1

    if-nez v1, :cond_1e

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getShowRestoreLoader$adapty_ui_release()Z

    move-result v17

    const/16 v25, 0xfe

    const/16 v26, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$PreviewRestore;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;->getCallbackId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/store/Effect$PreviewRestore;-><init>(Ljava/lang/String;)V

    new-array v2, v15, [Lcom/adapty/ui/internal/store/Effect;

    sget-object v3, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillRestorePurchases;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillRestorePurchases;

    aput-object v3, v2, v12

    aput-object v1, v2, v13

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_1e
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getShowRestoreLoader$adapty_ui_release()Z

    move-result v2

    move-object v0, v11

    check-cast v0, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;->getCallbackId()Ljava/lang/String;

    move-result-object v0

    sget-object v16, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillRestorePurchases;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$WillRestorePurchases;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode()Z

    move-result v1

    const/4 v3, 0x4

    if-eqz v1, :cond_20

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v1

    if-eqz v1, :cond_20

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v1

    invoke-interface {v1}, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;->getRestoreHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    move-result-object v11

    if-eqz v11, :cond_1f

    new-instance v6, Lcom/adapty/ui/internal/store/RestoreFlowState$ObserverModeInitiated;

    invoke-direct {v6, v0}, Lcom/adapty/ui/internal/store/RestoreFlowState$ObserverModeInitiated;-><init>(Ljava/lang/String;)V

    const/16 v9, 0xdf

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;

    invoke-direct {v1, v11}, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;-><init>(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;)V

    new-array v2, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v16, v2, v12

    aput-object v1, v2, v13

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_1f
    new-instance v1, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;

    invoke-direct {v1, v0}, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;-><init>(Ljava/lang/String;)V

    move-object v6, v1

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    const/16 v10, 0xfe

    const/4 v11, 0x0

    move v0, v3

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v7, v6

    const/4 v6, 0x0

    move-object v8, v7

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object/from16 v17, v9

    const/4 v9, 0x0

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x5f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v11, v0

    move-object/from16 v6, v17

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-array v1, v11, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v16, v1, v12

    sget-object v2, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;

    aput-object v2, v1, v13

    sget-object v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;

    aput-object v2, v1, v15

    sget-object v2, Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;

    aput-object v2, v1, v14

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_20
    move v11, v3

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode()Z

    move-result v1

    if-eqz v1, :cond_21

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v1

    if-nez v1, :cond_21

    new-instance v1, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;

    invoke-direct {v1, v0}, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;-><init>(Ljava/lang/String;)V

    move-object v6, v1

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    const/16 v10, 0xfe

    move v0, v11

    const/4 v11, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v7, v6

    const/4 v6, 0x0

    move-object v8, v7

    const/4 v7, 0x0

    move-object v9, v8

    const/4 v8, 0x0

    move-object/from16 v17, v9

    const/4 v9, 0x0

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x5f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v11, v0

    move-object/from16 v6, v17

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-array v1, v11, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v16, v1, v12

    sget-object v2, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$MissingRestoreHandler;

    aput-object v2, v1, v13

    sget-object v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;

    aput-object v2, v1, v15

    sget-object v2, Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;

    aput-object v2, v1, v14

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_21
    new-array v1, v13, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v16, v1, v12

    invoke-static {v1}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v12

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getObserverModeHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v1

    if-eqz v1, :cond_22

    sget-object v1, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$HandlerInFullMode;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning$HandlerInFullMode;

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_22
    sget-object v1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    sget-object v1, Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v13, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;

    invoke-direct {v13, v0}, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    const/16 v10, 0xfe

    const/4 v11, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x5f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object/from16 v0, p0

    move-object v6, v13

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v12}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_23
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$RestoreSucceeded;

    if-eqz v0, :cond_27

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getRestore()Lcom/adapty/ui/internal/store/RestoreFlowState;

    move-result-object v0

    instance-of v2, v0, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;

    if-eqz v2, :cond_24

    check-cast v0, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;

    goto :goto_4

    :cond_24
    move-object v0, v1

    :goto_4
    if-eqz v0, :cond_25

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    :cond_25
    new-instance v0, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;

    invoke-direct {v0, v3}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;-><init>(Ljava/lang/String;)V

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreSucceeded;

    move-object v4, v11

    check-cast v4, Lcom/adapty/ui/internal/store/Message$RestoreSucceeded;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/Message$RestoreSucceeded;->getProfile()Lcom/adapty/models/AdaptyProfile;

    move-result-object v4

    invoke-direct {v2, v4}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreSucceeded;-><init>(Lcom/adapty/models/AdaptyProfile;)V

    new-array v4, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v0, v4, v12

    aput-object v2, v4, v13

    invoke-static {v4}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v11

    if-eqz v1, :cond_26

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;

    invoke-direct {v0, v1, v3}, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_26
    sget-object v6, Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v21, 0xfe

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x5f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_27
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$RestoreFailed;

    if-eqz v0, :cond_2b

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getRestore()Lcom/adapty/ui/internal/store/RestoreFlowState;

    move-result-object v0

    instance-of v2, v0, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;

    if-eqz v2, :cond_28

    check-cast v0, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;

    goto :goto_5

    :cond_28
    move-object v0, v1

    :goto_5
    if-eqz v0, :cond_29

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/RestoreFlowState$InProgress;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    :cond_29
    new-instance v0, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;

    invoke-direct {v0, v4}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;-><init>(Ljava/lang/String;)V

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreFailed;

    move-object v3, v11

    check-cast v3, Lcom/adapty/ui/internal/store/Message$RestoreFailed;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$RestoreFailed;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreFailed;-><init>(Lcom/adapty/errors/AdaptyError;)V

    new-array v3, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v0, v3, v12

    aput-object v2, v3, v13

    invoke-static {v3}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v11

    if-eqz v1, :cond_2a

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;

    invoke-direct {v0, v1, v4}, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2a
    sget-object v6, Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v21, 0xfe

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x5f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_2b
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$ObserverPurchaseStarted;

    if-eqz v0, :cond_2c

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getShowPurchaseLoader$adapty_ui_release()Z

    move-result v17

    const/16 v25, 0xfe

    const/16 v26, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    move-object v0, v2

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v14, v0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_2c
    move-object v14, v2

    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$ObserverPurchaseFinished;

    if-eqz v0, :cond_30

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getPurchase()Lcom/adapty/ui/internal/store/PurchaseFlowState;

    move-result-object v0

    instance-of v2, v0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;

    if-eqz v2, :cond_2d

    check-cast v0, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;

    goto :goto_6

    :cond_2d
    move-object v0, v1

    :goto_6
    if-eqz v0, :cond_2e

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/PurchaseFlowState$ObserverModeInitiated;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    :cond_2e
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v0

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$ObserverPurchaseFinished;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$ObserverPurchaseFinished;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/store/FlowReducerKt;->findFlowProductId(Ljava/util/Map;Lcom/adapty/models/AdaptyPaywallProduct;)Ljava/lang/String;

    move-result-object v0

    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_2f

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;

    invoke-direct {v2, v1, v0, v3}, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2f
    sget-object v5, Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/PurchaseFlowState$Idle;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v21, 0xfe

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x6f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_30
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$ObserverRestoreStarted;

    if-eqz v0, :cond_31

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getShowRestoreLoader$adapty_ui_release()Z

    move-result v17

    const/16 v25, 0xfe

    const/16 v26, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_31
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$ObserverRestoreFinished;

    if-eqz v0, :cond_35

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getRestore()Lcom/adapty/ui/internal/store/RestoreFlowState;

    move-result-object v0

    instance-of v2, v0, Lcom/adapty/ui/internal/store/RestoreFlowState$ObserverModeInitiated;

    if-eqz v2, :cond_32

    check-cast v0, Lcom/adapty/ui/internal/store/RestoreFlowState$ObserverModeInitiated;

    goto :goto_7

    :cond_32
    move-object v0, v1

    :goto_7
    if-eqz v0, :cond_33

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/RestoreFlowState$ObserverModeInitiated;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    :cond_33
    new-instance v11, Ljava/util/ArrayList;

    invoke-direct {v11}, Ljava/util/ArrayList;-><init>()V

    if-eqz v1, :cond_34

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;

    invoke-direct {v0, v1, v3}, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_34
    sget-object v6, Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;->INSTANCE:Lcom/adapty/ui/internal/store/RestoreFlowState$Idle;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v21, 0xfe

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x5f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_35
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$PreviewPurchaseCompleted;

    if-eqz v0, :cond_37

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$PreviewPurchaseCompleted;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$PreviewPurchaseCompleted;->getProductId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v3}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidPurchase;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    new-array v2, v13, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v0, v2, v12

    invoke-static {v2}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v11

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$PreviewPurchaseCompleted;->getCallbackId()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_36

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$PreviewPurchaseCompleted;->getCallbackId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$PreviewPurchaseCompleted;->getProductId()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v2, v1, v3}, Lcom/adapty/ui/internal/store/Effect$InvokeJSPurchaseCallback;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v11, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_36
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v21, 0xfe

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_37
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$PreviewRestoreCompleted;

    if-eqz v0, :cond_39

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;

    invoke-direct {v0, v3}, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$DidRestorePurchases;-><init>(Ljava/lang/String;)V

    new-array v1, v13, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v0, v1, v12

    invoke-static {v1}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v12

    move-object v0, v11

    check-cast v0, Lcom/adapty/ui/internal/store/Message$PreviewRestoreCompleted;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Message$PreviewRestoreCompleted;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_38

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Message$PreviewRestoreCompleted;->getCallbackId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0, v3}, Lcom/adapty/ui/internal/store/Effect$InvokeJSRestoreCallback;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v12, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_38
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v13

    const/16 v22, 0xfe

    const/16 v23, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v13 .. v23}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v12}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_39
    move-object/from16 v0, p0

    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;

    if-eqz v2, :cond_3e

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;->getSource()Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;

    move-result-object v3

    instance-of v4, v3, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;

    if-eqz v4, :cond_3a

    check-cast v3, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$Url;->getUrl()Ljava/lang/String;

    move-result-object v1

    goto :goto_8

    :cond_3a
    instance-of v4, v3, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;

    if-eqz v4, :cond_3d

    check-cast v3, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->getStringId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getTexts()Lcom/adapty/ui/internal/store/TextsState;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/TextsState;->getItems()Ljava/util/Map;

    move-result-object v5

    invoke-static {v4, v5}, Lcom/adapty/ui/internal/store/FlowReducerKt;->resolveTextParam(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_3b

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source$StringId;->getStringId()Ljava/lang/String;

    move-result-object v3

    const-string v4, "open-url action string id \'"

    const-string v5, "\' did not resolve to a URL"

    invoke-static {v4, v3, v5}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->INVALID_ACTION_URL:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, v3, v4, v13, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v1

    invoke-direct {v2, v1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;-><init>(Lcom/adapty/errors/AdaptyError;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_3b
    move-object v1, v4

    :goto_8
    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;->getOpenIn()Ljava/lang/String;

    move-result-object v2

    const-string v3, "browser_in_app"

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3c

    sget-object v2, Lcom/adapty/models/AdaptyWebPresentation;->InAppBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    goto :goto_9

    :cond_3c
    sget-object v2, Lcom/adapty/models/AdaptyWebPresentation;->ExternalBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    :goto_9
    new-instance v3, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;

    new-instance v4, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;

    invoke-direct {v4, v1, v2}, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;-><init>(Ljava/lang/String;Lcom/adapty/models/AdaptyWebPresentation;)V

    invoke-direct {v3, v4}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;-><init>(Lcom/adapty/ui/AdaptyUI$Action;)V

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_3d
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_3e
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;

    if-eqz v2, :cond_3f

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;

    new-instance v2, Lcom/adapty/ui/AdaptyUI$Action$Custom;

    move-object v3, v11

    check-cast v3, Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;->getId()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/adapty/ui/AdaptyUI$Action$Custom;-><init>(Ljava/lang/String;)V

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;-><init>(Lcom/adapty/ui/AdaptyUI$Action;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_3f
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseAll;

    if-eqz v2, :cond_40

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;

    sget-object v2, Lcom/adapty/ui/AdaptyUI$Action$Close;->INSTANCE:Lcom/adapty/ui/AdaptyUI$Action$Close;

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;-><init>(Lcom/adapty/ui/AdaptyUI$Action;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_40
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;

    if-eqz v2, :cond_44

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v1

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;->getProductId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isLegacyFormat$adapty_ui_release()Z

    move-result v3

    if-eqz v1, :cond_42

    if-eqz v3, :cond_41

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/UiState;->getFlowShown()Z

    move-result v4

    if-eqz v4, :cond_42

    :cond_41
    new-instance v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;

    invoke-direct {v2, v1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_42
    if-eqz v3, :cond_43

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/ProductsState;->getPendingSelectedProductIds()Ljava/util/Set;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;->getProductId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, LlS1;->u0(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object v4

    const/4 v5, 0x3

    const/4 v6, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/internal/store/ProductsState;->copy$default(Lcom/adapty/ui/internal/store/ProductsState;Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v2

    const/16 v9, 0xfd

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_43
    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_44
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;

    if-eqz v2, :cond_49

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getNavigators$adapty_ui_release()Ljava/util/Map;

    move-result-object v2

    move-object v3, v11

    check-cast v3, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;->getEntry()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getNavigatorId()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_45

    move-object v5, v4

    goto :goto_a

    :cond_45
    const-string v5, "default"

    invoke-interface {v2, v5}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_46

    goto :goto_a

    :cond_46
    move-object v5, v1

    :goto_a
    if-nez v5, :cond_47

    sget-object v2, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/internal/store/FlowReducerKt$reduce$1;

    invoke-direct {v3, v4}, Lcom/adapty/ui/internal/store/FlowReducerKt$reduce$1;-><init>(Ljava/lang/String;)V

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;

    const-string v3, "navigator \'"

    const-string v5, "\' was not found in the view configuration and no \'default\' navigator is available"

    invoke-static {v3, v4, v5}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->NAVIGATOR_NOT_FOUND:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, v3, v4, v13, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v1

    invoke-direct {v2, v1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;-><init>(Lcom/adapty/errors/AdaptyError;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_47
    invoke-static {v5, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_48

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;->getEntry()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v1

    move-object v4, v5

    goto :goto_b

    :cond_48
    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;->getEntry()Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v14

    const/16 v22, 0x37

    const/16 v23, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const-wide/16 v20, 0x0

    move-object/from16 v18, v5

    invoke-static/range {v14 .. v23}, Lcom/adapty/ui/internal/ui/NavigationEntry;->copy$default(Lcom/adapty/ui/internal/ui/NavigationEntry;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JILjava/lang/Object;)Lcom/adapty/ui/internal/ui/NavigationEntry;

    move-result-object v1

    move-object/from16 v4, v18

    :goto_b
    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v5

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/NavigationState;->getPending()Ljava/util/Map;

    move-result-object v2

    invoke-static {v4, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v2, v1}, LfW0;->o0(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v8

    const/4 v9, 0x3

    const/4 v10, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v5 .. v10}, Lcom/adapty/ui/internal/store/NavigationState;->copy$default(Lcom/adapty/ui/internal/store/NavigationState;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v7

    const/16 v9, 0xbf

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    sget-object v1, Lcom/adapty/ui/internal/store/Effect$RefreshStateCache;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$RefreshStateCache;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_49
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$FlushPendingNavigation;

    if-eqz v2, :cond_4b

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/NavigationState;->getPending()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_4a

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_4a
    new-instance v7, Lcom/adapty/ui/internal/store/NavigationState;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v2

    invoke-static {v2, v1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v2

    const/4 v5, 0x6

    const/4 v6, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v1, v7

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/store/NavigationState;-><init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    const/16 v9, 0xbf

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_4b
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;

    if-eqz v0, :cond_4c

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    new-instance v0, Lcom/adapty/ui/internal/store/ScrollCommand;

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;->getInstanceId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;->getKind()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;->getValue()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lcom/adapty/ui/internal/store/ScrollCommand;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    const/16 v25, 0xfb

    const/16 v26, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    move-object/from16 v19, v0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_4c
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;

    const-wide/16 v2, 0x0

    const-wide/16 v4, 0x3e8

    if-eqz v0, :cond_52

    check-cast v11, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getEndAtMs()Ljava/lang/Long;

    move-result-object v0

    if-eqz v0, :cond_4e

    new-instance v0, Lcom/adapty/ui/internal/store/TimerSetCommand;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getEndAtMs()Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v6

    div-long/2addr v6, v4

    invoke-direct {v0, v6, v7}, Lcom/adapty/ui/internal/store/TimerSetCommand;-><init>(J)V

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getEndAtMs()Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    sub-long/2addr v4, v6

    cmp-long v1, v4, v2

    if-gez v1, :cond_4d

    move-wide v12, v2

    goto :goto_c

    :cond_4d
    move-wide v12, v4

    :goto_c
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v14

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/UiState;->getTimerCommands()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getTimerId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    invoke-static {v1, v0}, LfW0;->o0(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v18

    const/16 v23, 0xf7

    const/16 v24, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v14 .. v24}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getTimerId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v12, v13}, Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;-><init>(Ljava/lang/String;J)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_4e
    move-object/from16 v0, p0

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getDurationSeconds()Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_51

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getBehavior()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_4f

    const-string v1, "restart"

    :cond_4f
    const-string v2, "continue"

    invoke-static {v1, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_50

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    div-long/2addr v2, v4

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/UiState;->getTimerCommands()Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getTimerId()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v4, v5}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/store/TimerSetCommand;

    if-eqz v4, :cond_50

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/TimerSetCommand;->getEndAtSeconds()J

    move-result-wide v4

    cmp-long v2, v4, v2

    if-lez v2, :cond_50

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_50
    new-instance v15, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getTimerId()Ljava/lang/String;

    move-result-object v16

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;->getDurationSeconds()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v17

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ConfigState;->getPlacementId()Ljava/lang/String;

    move-result-object v20

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ConfigState;->getTimerResolver()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    move-result-object v21

    move-object/from16 v19, v1

    invoke-direct/range {v15 .. v21}, Lcom/adapty/ui/internal/store/Effect$ResolveTimerCommand;-><init>(Ljava/lang/String;JLjava/lang/String;Ljava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;)V

    invoke-static {v15}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_51
    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_52
    move-object/from16 v0, p0

    instance-of v6, v11, Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;

    if-eqz v6, :cond_54

    new-instance v1, Lcom/adapty/ui/internal/store/TimerSetCommand;

    check-cast v11, Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;->getEndAtSeconds()J

    move-result-wide v6

    invoke-direct {v1, v6, v7}, Lcom/adapty/ui/internal/store/TimerSetCommand;-><init>(J)V

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;->getEndAtSeconds()J

    move-result-wide v6

    mul-long/2addr v6, v4

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v6, v4

    cmp-long v4, v6, v2

    if-gez v4, :cond_53

    move-wide v12, v2

    goto :goto_d

    :cond_53
    move-wide v12, v6

    :goto_d
    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v14

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/UiState;->getTimerCommands()Ljava/util/Map;

    move-result-object v2

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;->getTimerId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v2, v1}, LfW0;->o0(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v18

    const/16 v23, 0xf7

    const/16 v24, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    invoke-static/range {v14 .. v24}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;

    invoke-virtual {v11}, Lcom/adapty/ui/internal/store/Message$TimerCommandResolved;->getTimerId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v12, v13}, Lcom/adapty/ui/internal/store/Effect$ScheduleTimerCallback;-><init>(Ljava/lang/String;J)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_54
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$TimerCallbackExpired;

    if-eqz v2, :cond_55

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$TimerCallbackExpired;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$TimerCallbackExpired;->getTimerId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/adapty/ui/internal/store/Effect$InvokeTimerCallback;-><init>(Ljava/lang/String;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_55
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;

    if-eqz v2, :cond_56

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;->getFocusId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/store/FlowReducerKt;->focusChangeEffects(Lcom/adapty/ui/internal/store/FlowState;Ljava/lang/String;)Ljava/util/List;

    move-result-object v11

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    new-instance v2, Lcom/adapty/ui/internal/store/FocusCommand;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;->getFocusId()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/adapty/ui/internal/store/FocusCommand;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;->getFocusId()Ljava/lang/String;

    move-result-object v18

    const/16 v21, 0xcf

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    move-object/from16 v17, v2

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_56
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$FocusChanged;

    if-eqz v0, :cond_58

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/UiState;->getCurrentFocusId()Ljava/lang/String;

    move-result-object v0

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$FocusChanged;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$FocusChanged;->getFocusId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_57

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/UiState;->getFocusGeneration()I

    move-result v0

    add-int/lit8 v9, v0, 0x1

    const/16 v11, 0xbf

    const/4 v12, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v10, 0x0

    invoke-static/range {v2 .. v12}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_57
    move-object/from16 v0, p0

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$FocusChanged;->getFocusId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/store/FlowReducerKt;->focusChangeEffects(Lcom/adapty/ui/internal/store/FlowState;Ljava/lang/String;)Ljava/util/List;

    move-result-object v11

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v14

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$FocusChanged;->getFocusId()Ljava/lang/String;

    move-result-object v20

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/UiState;->getFocusGeneration()I

    move-result v1

    add-int/lit8 v21, v1, 0x1

    const/16 v23, 0x9f

    const/16 v24, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v22, 0x0

    invoke-static/range {v14 .. v24}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_58
    move-object/from16 v0, p0

    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$FocusLost;

    if-eqz v2, :cond_5a

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/UiState;->getCurrentFocusId()Ljava/lang/String;

    move-result-object v1

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$FocusLost;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$FocusLost;->getFocusId()Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_59

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_59
    new-instance v1, Lcom/adapty/ui/internal/store/Effect$VerifyFocusLost;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$FocusLost;->getFocusId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/UiState;->getFocusGeneration()I

    move-result v3

    invoke-direct {v1, v2, v3}, Lcom/adapty/ui/internal/store/Effect$VerifyFocusLost;-><init>(Ljava/lang/String;I)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_5a
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$FocusLostConfirmed;

    if-eqz v2, :cond_5c

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/UiState;->getCurrentFocusId()Ljava/lang/String;

    move-result-object v2

    move-object v3, v11

    check-cast v3, Lcom/adapty/ui/internal/store/Message$FocusLostConfirmed;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$FocusLostConfirmed;->getFocusId()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5b

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/UiState;->getFocusGeneration()I

    move-result v2

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$FocusLostConfirmed;->getGeneration()I

    move-result v3

    if-ne v2, v3, :cond_5b

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/store/FlowReducerKt;->focusChangeEffects(Lcom/adapty/ui/internal/store/FlowState;Ljava/lang/String;)Ljava/util/List;

    move-result-object v11

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v12

    const/16 v21, 0xdf

    const/16 v22, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    invoke-static/range {v12 .. v22}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v11}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_5b
    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_5c
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$ScrollCommandConsumed;

    if-eqz v2, :cond_5d

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    const/16 v25, 0xfb

    const/16 v26, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_5d
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$FocusCommandConsumed;

    if-eqz v0, :cond_5e

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    const/16 v25, 0xef

    const/16 v26, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_5e
    move-object/from16 v0, p0

    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;

    if-eqz v2, :cond_65

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;->getParams()Ljava/util/Map;

    move-result-object v3

    const-string v4, "isBackendEvent"

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/Boolean;

    if-eqz v4, :cond_5f

    check-cast v3, Ljava/lang/Boolean;

    goto :goto_e

    :cond_5f
    move-object v3, v1

    :goto_e
    if-eqz v3, :cond_60

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v13

    :cond_60
    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;->getParams()Ljava/util/Map;

    move-result-object v3

    const-string v4, "isCustomerEvent"

    invoke-interface {v3, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/Boolean;

    if-eqz v4, :cond_61

    move-object v1, v3

    check-cast v1, Ljava/lang/Boolean;

    :cond_61
    if-eqz v1, :cond_62

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    :cond_62
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    if-eqz v13, :cond_63

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v3

    invoke-static {v3}, Lcom/adapty/ui/internal/utils/FlowModeKt;->isLive(Lcom/adapty/ui/internal/utils/FlowMode;)Z

    move-result v3

    if-eqz v3, :cond_63

    new-instance v3, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v4

    check-cast v4, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/utils/FlowMode$Live;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v4

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getId$adapty_ui_release()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;->getParams()Ljava/util/Map;

    move-result-object v7

    invoke-direct {v3, v4, v5, v6, v7}, Lcom/adapty/ui/internal/store/Effect$LogFlowEvent;-><init>(Lcom/adapty/models/AdaptyFlow;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_63
    if-eqz v12, :cond_64

    new-instance v3, Lcom/adapty/ui/internal/store/Effect$NotifyListener$AnalyticEvent;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;->getName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;->getParams()Ljava/util/Map;

    move-result-object v2

    invoke-direct {v3, v4, v2}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$AnalyticEvent;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_64
    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_65
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;

    if-eqz v2, :cond_6a

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_66
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_67

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Lcom/adapty/ui/internal/ui/NavigationEntry;

    invoke-virtual {v4}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getScreenInstanceId()Ljava/lang/String;

    move-result-object v4

    move-object v5, v11

    check-cast v5, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;

    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;->getInstanceId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_66

    goto :goto_f

    :cond_67
    move-object v3, v1

    :goto_f
    check-cast v3, Lcom/adapty/ui/internal/ui/NavigationEntry;

    if-eqz v3, :cond_68

    invoke-virtual {v3}, Lcom/adapty/ui/internal/ui/NavigationEntry;->getEpoch()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    :cond_68
    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;->getInstanceId()Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_69

    if-nez v1, :cond_69

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_69
    new-instance v3, Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;->getEventIds()Ljava/util/List;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;->getInstanceId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v3, v4, v2, v1}, Lcom/adapty/ui/internal/store/Effect$PublishCustomEvents;-><init>(Ljava/util/List;Ljava/lang/String;Ljava/lang/Long;)V

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_6a
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAppRate;

    if-eqz v2, :cond_6b

    sget-object v1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowAppRate;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowAppRate;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_6b
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;

    if-eqz v2, :cond_6d

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/UiState;->getAlertDialog()Lcom/adapty/ui/internal/store/AlertDialogState;

    move-result-object v1

    if-eqz v1, :cond_6c

    sget-object v1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v2, Lcom/adapty/ui/internal/store/FlowReducerKt$reduce$2;->INSTANCE:Lcom/adapty/ui/internal/store/FlowReducerKt$reduce$2;

    invoke-static {v1, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_6c
    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    new-instance v9, Lcom/adapty/ui/internal/store/AlertDialogState;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;->getTitle()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;->getActions()Ljava/util/List;

    move-result-object v5

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;->getCallbackId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v9, v3, v4, v5, v2}, Lcom/adapty/ui/internal/store/AlertDialogState;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    const/16 v10, 0x7f

    const/4 v11, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v1 .. v11}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_6d
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;

    if-eqz v2, :cond_6e

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;->getPermission()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;->getCustomArgs()Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;->getCallbackId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v3, v4, v2}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_6e
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;

    if-eqz v2, :cond_70

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v1

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;->getNavigatorId()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/ui/NavigationEntry;

    if-nez v1, :cond_6f

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_6f
    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v3

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/NavigationState;->getEntries()Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;->getNavigatorId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v4}, LfW0;->k0(Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v4

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/NavigationState;->getClosingEntries()Ljava/util/Map;

    move-result-object v5

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;->getNavigatorId()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Lcom/adapty/ui/internal/store/ClosingNavigator;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;->getTransitionId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v7, v1, v2}, Lcom/adapty/ui/internal/store/ClosingNavigator;-><init>(Lcom/adapty/ui/internal/ui/NavigationEntry;Ljava/lang/String;)V

    invoke-static {v6, v7}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v5, v1}, LfW0;->o0(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v1

    const/4 v5, 0x4

    const/4 v6, 0x0

    move-object v2, v4

    const/4 v4, 0x0

    move-object/from16 v28, v3

    move-object v3, v1

    move-object/from16 v1, v28

    invoke-static/range {v1 .. v6}, Lcom/adapty/ui/internal/store/NavigationState;->copy$default(Lcom/adapty/ui/internal/store/NavigationState;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v7

    const/16 v9, 0xbf

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v8, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_70
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$DataUpdated;

    if-eqz v0, :cond_82

    move-object v0, v11

    check-cast v0, Lcom/adapty/ui/internal/store/Message$DataUpdated;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Message$DataUpdated;->getNewData()Lcom/adapty/ui/internal/ui/UserArgs;

    move-result-object v11

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getViewConfig$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v13

    invoke-virtual {v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v23

    new-instance v12, Lcom/adapty/ui/internal/store/ConfigState;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->isObserverMode()Z

    move-result v14

    invoke-virtual/range {v23 .. v23}, Lcom/adapty/ui/internal/utils/FlowMode;->getPlacementId()Ljava/lang/String;

    move-result-object v15

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getObserverModeHandler$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v16

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getEventListener$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    move-result-object v17

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getUserInsets$adapty_ui_release()Lcom/adapty/ui/AdaptyFlowInsets;

    move-result-object v18

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getCustomAssets$adapty_ui_release()Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object v19

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getTagResolver$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    move-result-object v20

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getTimerResolver$adapty_ui_release()Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;

    move-result-object v21

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getProductLoadingFailureCallback$adapty_ui_release()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    move-result-object v22

    invoke-direct/range {v12 .. v22}, Lcom/adapty/ui/internal/store/ConfigState;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;ZLjava/lang/String;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lcom/adapty/ui/AdaptyFlowInsets;Lcom/adapty/ui/AdaptyCustomAssets;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Lcom/adapty/ui/listeners/AdaptyUiTimerResolver;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V

    invoke-static/range {v23 .. v23}, Lcom/adapty/ui/internal/utils/FlowModeKt;->isLive(Lcom/adapty/ui/internal/utils/FlowMode;)Z

    move-result v0

    if-eqz v0, :cond_71

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getProducts$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    move-object/from16 v2, v23

    check-cast v2, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/utils/FlowMode$Live;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v2

    invoke-static {v0, v2}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->associateProductsToIds(Ljava/util/List;Lcom/adapty/models/AdaptyFlow;)Ljava/util/Map;

    move-result-object v0

    goto :goto_11

    :cond_71
    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getProducts$adapty_ui_release()Ljava/util/List;

    move-result-object v0

    check-cast v0, Ljava/lang/Iterable;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-static {v2}, LgW0;->e0(I)I

    move-result v2

    invoke-static {v2}, Lfk0;->m(I)I

    move-result v2

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3, v2}, Ljava/util/LinkedHashMap;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_10
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_72

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-static {v4}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->resolveProductKey(Lcom/adapty/models/AdaptyPaywallProduct;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_10

    :cond_72
    move-object v0, v3

    :goto_11
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v2

    invoke-static {v2, v0}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v4

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getCustomAssets$adapty_ui_release()Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object v0

    invoke-static {v13, v0}, Lcom/adapty/ui/internal/store/FlowStateFactoryKt;->buildLocalAssetsMap(Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyCustomAssets;)Ljava/util/Map;

    move-result-object v0

    invoke-virtual {v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getAssets$adapty_ui_release()Ljava/util/Map;

    move-result-object v2

    new-instance v3, Ljava/util/LinkedHashMap;

    invoke-direct {v3}, Ljava/util/LinkedHashMap;-><init>()V

    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_73
    :goto_12
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_74

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    instance-of v6, v6, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    if-eqz v6, :cond_73

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v3, v6, v5}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_12

    :cond_74
    invoke-virtual {v3}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getAssets()Lcom/adapty/ui/internal/store/AssetsState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/AssetsState;->getItems()Ljava/util/Map;

    move-result-object v3

    invoke-static {v3, v0}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-static {v0}, LfW0;->w0(Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_75
    :goto_13
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_77

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getAssets()Lcom/adapty/ui/internal/store/AssetsState;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/AssetsState;->getItems()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    if-eqz v5, :cond_76

    invoke-interface {v0, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_76
    invoke-static {v3}, Lcom/adapty/ui/internal/store/FlowReducerKt;->customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getAssets()Lcom/adapty/ui/internal/store/AssetsState;

    move-result-object v5

    invoke-virtual {v5}, Lcom/adapty/ui/internal/store/AssetsState;->getItems()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    if-eqz v5, :cond_75

    invoke-interface {v0, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_13

    :cond_77
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v3

    invoke-interface {v4}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_78

    sget-object v2, Lcom/adapty/ui/internal/store/LoadingStatus$Loaded;->INSTANCE:Lcom/adapty/ui/internal/store/LoadingStatus$Loaded;

    :goto_14
    move-object v5, v2

    goto :goto_15

    :cond_78
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/ProductsState;->getLoadingStatus()Lcom/adapty/ui/internal/store/LoadingStatus;

    move-result-object v2

    goto :goto_14

    :goto_15
    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Lcom/adapty/ui/internal/store/ProductsState;->copy$default(Lcom/adapty/ui/internal/store/ProductsState;Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v2

    move-object v14, v4

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v3

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/UiState;->getFlowShown()Z

    move-result v3

    invoke-static {v2, v3}, Lcom/adapty/ui/internal/store/FlowReducerKt;->resolvePendingSelections(Lcom/adapty/ui/internal/store/ProductsState;Z)Lkotlin/Pair;

    move-result-object v2

    iget-object v3, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v3, Lcom/adapty/ui/internal/store/ProductsState;

    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v15, v2

    check-cast v15, Ljava/util/List;

    move-object v2, v3

    new-instance v3, Lcom/adapty/ui/internal/store/AssetsState;

    invoke-direct {v3, v0}, Lcom/adapty/ui/internal/store/AssetsState;-><init>(Ljava/util/Map;)V

    new-instance v4, Lcom/adapty/ui/internal/store/TextsState;

    invoke-virtual {v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getTexts$adapty_ui_release()Ljava/util/Map;

    move-result-object v0

    invoke-direct {v4, v0}, Lcom/adapty/ui/internal/store/TextsState;-><init>(Ljava/util/Map;)V

    const/16 v9, 0xf0

    const/4 v10, 0x0

    const/4 v5, 0x0

    const/4 v7, 0x0

    move-object v0, v12

    move-object v12, v1

    move-object v1, v0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v2

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    check-cast v15, Ljava/util/Collection;

    invoke-virtual {v0, v15}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getCustomAssets$adapty_ui_release()Lcom/adapty/ui/AdaptyCustomAssets;

    move-result-object v3

    invoke-static/range {v23 .. v23}, Lcom/adapty/ui/internal/utils/FlowModeKt;->isLive(Lcom/adapty/ui/internal/utils/FlowMode;)Z

    move-result v4

    if-eqz v4, :cond_79

    invoke-interface {v14}, Ljava/util/Map;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_79

    new-instance v4, Lcom/adapty/ui/internal/store/Effect$LoadProducts;

    check-cast v23, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-virtual/range {v23 .. v23}, Lcom/adapty/ui/internal/utils/FlowMode$Live;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v5

    invoke-virtual {v11}, Lcom/adapty/ui/internal/ui/UserArgs;->getProductLoadingFailureCallback$adapty_ui_release()Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lcom/adapty/ui/internal/store/Effect$LoadProducts;-><init>(Lcom/adapty/models/AdaptyFlow;Lcom/adapty/ui/internal/utils/ProductLoadingFailureCallback;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_79
    invoke-interface {v14}, Ljava/util/Map;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_7a

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v4

    invoke-virtual {v4}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v4

    invoke-static {v14, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7a

    new-instance v4, Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;

    invoke-direct {v4, v14}, Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;-><init>(Ljava/util/Map;)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7a
    invoke-virtual {v13}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getAssets$adapty_ui_release()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_7b
    :goto_16
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_81

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/Map$Entry;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-interface {v5}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    instance-of v7, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    if-eqz v7, :cond_7d

    new-instance v7, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;

    move-object v8, v5

    check-cast v8, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    invoke-direct {v7, v8, v6}, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_7c

    invoke-virtual {v3, v7}, Lcom/adapty/ui/AdaptyCustomAssets;->getImage$adapty_ui_release(Ljava/lang/String;)Lcom/adapty/ui/AdaptyCustomImageAsset;

    move-result-object v7

    goto :goto_17

    :cond_7c
    move-object v7, v12

    :goto_17
    instance-of v8, v7, Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;

    if-eqz v8, :cond_7d

    invoke-static {v6}, Lcom/adapty/ui/internal/store/FlowReducerKt;->customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;

    check-cast v7, Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;

    invoke-virtual {v7}, Lcom/adapty/ui/AdaptyCustomImageAsset;->getValue$adapty_ui_release()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    invoke-direct {v9, v7, v8}, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;Ljava/lang/String;)V

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7d
    instance-of v7, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Image;

    if-eqz v7, :cond_7f

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v7

    if-eqz v7, :cond_7e

    invoke-virtual {v3, v7}, Lcom/adapty/ui/AdaptyCustomAssets;->getImage$adapty_ui_release(Ljava/lang/String;)Lcom/adapty/ui/AdaptyCustomImageAsset;

    move-result-object v7

    goto :goto_18

    :cond_7e
    move-object v7, v12

    :goto_18
    instance-of v8, v7, Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;

    if-eqz v8, :cond_7f

    invoke-static {v6}, Lcom/adapty/ui/internal/store/FlowReducerKt;->customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;

    check-cast v7, Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;

    invoke-virtual {v7}, Lcom/adapty/ui/AdaptyCustomImageAsset;->getValue$adapty_ui_release()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    invoke-direct {v9, v7, v8}, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;Ljava/lang/String;)V

    invoke-virtual {v0, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_7f
    instance-of v7, v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Video;

    if-eqz v7, :cond_7b

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;->getCustomId$adapty_ui_release()Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_80

    invoke-virtual {v3, v5}, Lcom/adapty/ui/AdaptyCustomAssets;->getVideo$adapty_ui_release(Ljava/lang/String;)Lcom/adapty/ui/AdaptyCustomVideoAsset;

    move-result-object v5

    goto :goto_19

    :cond_80
    move-object v5, v12

    :goto_19
    if-eqz v5, :cond_7b

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyCustomVideoAsset;->getPreview$adapty_ui_release()Lcom/adapty/ui/AdaptyCustomImageAsset;

    move-result-object v5

    instance-of v7, v5, Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;

    if-eqz v7, :cond_7b

    invoke-static {v6}, Lcom/adapty/ui/internal/store/FlowReducerKt;->customAssetId(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    new-instance v7, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;

    check-cast v5, Lcom/adapty/ui/AdaptyCustomImageAsset$Remote;

    invoke-virtual {v5}, Lcom/adapty/ui/AdaptyCustomImageAsset;->getValue$adapty_ui_release()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;

    invoke-direct {v7, v5, v6}, Lcom/adapty/ui/internal/store/Effect$LoadRemoteImage;-><init>(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$RemoteImage;Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_16

    :cond_81
    new-instance v3, Lcom/adapty/ui/internal/store/Effect$UpdateTagResolver;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getTagResolver()Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    move-result-object v1

    invoke-direct {v3, v1}, Lcom/adapty/ui/internal/store/Effect$UpdateTagResolver;-><init>(Lcom/adapty/ui/listeners/AdaptyUiTagResolver;)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v2, v0}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_82
    move-object v0, v1

    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$ProductsLoaded;

    if-eqz v1, :cond_83

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v0

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$ProductsLoaded;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$ProductsLoaded;->getProducts()Ljava/util/Map;

    move-result-object v1

    invoke-static {v0, v1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v2

    sget-object v4, Lcom/adapty/ui/internal/store/LoadingStatus$Loaded;->INSTANCE:Lcom/adapty/ui/internal/store/LoadingStatus$Loaded;

    const/4 v6, 0x4

    const/4 v7, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Lcom/adapty/ui/internal/store/ProductsState;->copy$default(Lcom/adapty/ui/internal/store/ProductsState;Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v0

    move-object v11, v3

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/UiState;->getFlowShown()Z

    move-result v1

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/store/FlowReducerKt;->resolvePendingSelections(Lcom/adapty/ui/internal/store/ProductsState;Z)Lkotlin/Pair;

    move-result-object v0

    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Lcom/adapty/ui/internal/store/ProductsState;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v14, v0

    check-cast v14, Ljava/util/List;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    const/16 v25, 0xfe

    const/16 v26, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7d

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;

    invoke-direct {v1, v11}, Lcom/adapty/ui/internal/store/Effect$UpdateJSProducts;-><init>(Ljava/util/Map;)V

    new-array v2, v15, [Lcom/adapty/ui/internal/store/Effect;

    aput-object v1, v2, v12

    sget-object v1, Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$ProductsLoaded;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$SendSDKEvent$ProductsLoaded;

    aput-object v1, v2, v13

    invoke-static {v2}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    check-cast v14, Ljava/lang/Iterable;

    invoke-static {v14, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_83
    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$ProductsLoadFailed;

    if-eqz v1, :cond_84

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v2

    new-instance v4, Lcom/adapty/ui/internal/store/LoadingStatus$Error;

    move-object v0, v11

    check-cast v0, Lcom/adapty/ui/internal/store/Message$ProductsLoadFailed;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Message$ProductsLoadFailed;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    invoke-direct {v4, v0}, Lcom/adapty/ui/internal/store/LoadingStatus$Error;-><init>(Lcom/adapty/errors/AdaptyError;)V

    const/4 v6, 0x5

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Lcom/adapty/ui/internal/store/ProductsState;->copy$default(Lcom/adapty/ui/internal/store/ProductsState;Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v2

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v3

    const/16 v12, 0xfe

    const/4 v13, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v3 .. v13}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7d

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_84
    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$AssetLoaded;

    if-eqz v1, :cond_85

    new-instance v3, Lcom/adapty/ui/internal/store/AssetsState;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getAssets()Lcom/adapty/ui/internal/store/AssetsState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/AssetsState;->getItems()Ljava/util/Map;

    move-result-object v0

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$AssetLoaded;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$AssetLoaded;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$AssetLoaded;->getAsset()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v1

    invoke-static {v2, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v1

    invoke-static {v0, v1}, LfW0;->o0(Ljava/util/Map;Lkotlin/Pair;)Ljava/util/Map;

    move-result-object v0

    invoke-direct {v3, v0}, Lcom/adapty/ui/internal/store/AssetsState;-><init>(Ljava/util/Map;)V

    const/16 v9, 0xfb

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_85
    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$TextsUpdated;

    if-eqz v1, :cond_86

    new-instance v4, Lcom/adapty/ui/internal/store/TextsState;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getTexts()Lcom/adapty/ui/internal/store/TextsState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/TextsState;->getItems()Ljava/util/Map;

    move-result-object v0

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$TextsUpdated;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$TextsUpdated;->getTexts()Ljava/util/Map;

    move-result-object v1

    invoke-static {v0, v1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-direct {v4, v0}, Lcom/adapty/ui/internal/store/TextsState;-><init>(Ljava/util/Map;)V

    const/16 v9, 0xf7

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_86
    instance-of v1, v11, Lcom/adapty/ui/internal/store/Message$AssetsUpdated;

    if-eqz v1, :cond_87

    new-instance v3, Lcom/adapty/ui/internal/store/AssetsState;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getAssets()Lcom/adapty/ui/internal/store/AssetsState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/AssetsState;->getItems()Ljava/util/Map;

    move-result-object v0

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$AssetsUpdated;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$AssetsUpdated;->getAssets()Ljava/util/Map;

    move-result-object v1

    invoke-static {v0, v1}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-direct {v3, v0}, Lcom/adapty/ui/internal/store/AssetsState;-><init>(Ljava/util/Map;)V

    const/16 v9, 0xfb

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_87
    move-object v1, v0

    move-object/from16 v0, p0

    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$NavigatorAppeared;

    if-eqz v2, :cond_88

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_88
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$NavigatorDismissed;

    if-eqz v2, :cond_89

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v3

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/FlowState;->getNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/NavigationState;->getClosingEntries()Ljava/util/Map;

    move-result-object v1

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$NavigatorDismissed;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$NavigatorDismissed;->getNavigatorId()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, LfW0;->k0(Ljava/lang/String;Ljava/util/Map;)Ljava/util/Map;

    move-result-object v5

    const/4 v7, 0x5

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Lcom/adapty/ui/internal/store/NavigationState;->copy$default(Lcom/adapty/ui/internal/store/NavigationState;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v7

    const/16 v9, 0xbf

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_89
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$FlowEntered;

    if-eqz v0, :cond_8b

    new-array v0, v13, [Lcom/adapty/ui/internal/store/Effect;

    sget-object v1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowShown;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowShown;

    aput-object v1, v0, v12

    invoke-static {v0}, LUv2;->V([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v11

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/utils/FlowModeKt;->isLive(Lcom/adapty/ui/internal/utils/FlowMode;)Z

    move-result v0

    if-eqz v0, :cond_8a

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v0

    invoke-virtual {v0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->isLegacyFormat$adapty_ui_release()Z

    move-result v0

    if-eqz v0, :cond_8a

    new-instance v0, Lcom/adapty/ui/internal/store/Effect$LogShowFlow;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getConfig()Lcom/adapty/ui/internal/store/ConfigState;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/ConfigState;->getViewConfig()Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getMode$adapty_ui_release()Lcom/adapty/ui/internal/utils/FlowMode;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/utils/FlowMode$Live;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/utils/FlowMode$Live;->getFlow()Lcom/adapty/models/AdaptyFlow;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/adapty/ui/internal/store/Effect$LogShowFlow;-><init>(Lcom/adapty/models/AdaptyFlow;)V

    invoke-virtual {v11, v12, v0}, Ljava/util/ArrayList;->add(ILjava/lang/Object;)V

    :cond_8a
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getProducts()Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object v0

    invoke-static {v0, v13}, Lcom/adapty/ui/internal/store/FlowReducerKt;->resolvePendingSelections(Lcom/adapty/ui/internal/store/ProductsState;Z)Lkotlin/Pair;

    move-result-object v0

    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    move-object v2, v1

    check-cast v2, Lcom/adapty/ui/internal/store/ProductsState;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    move-object v12, v0

    check-cast v12, Ljava/util/List;

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v13

    const/16 v22, 0xfd

    const/16 v23, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x1

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-static/range {v13 .. v23}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x7d

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    check-cast v12, Ljava/lang/Iterable;

    invoke-static {v12, v11}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_8b
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$FlowExited;

    if-eqz v0, :cond_8c

    new-instance v2, Lcom/adapty/ui/internal/store/NavigationState;

    const/4 v6, 0x7

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/adapty/ui/internal/store/NavigationState;-><init>(Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v16

    const/16 v25, 0xfd

    const/16 v26, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    invoke-static/range {v16 .. v26}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/16 v9, 0x3f

    const/4 v10, 0x0

    const/4 v1, 0x0

    move-object v7, v2

    const/4 v2, 0x0

    const/4 v6, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    new-array v1, v15, [Lcom/adapty/ui/internal/store/Effect;

    sget-object v2, Lcom/adapty/ui/internal/store/Effect$ClearActionHandler;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$ClearActionHandler;

    aput-object v2, v1, v12

    sget-object v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowClosed;->INSTANCE:Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowClosed;

    aput-object v2, v1, v13

    invoke-static {v1}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_8c
    instance-of v0, v11, Lcom/adapty/ui/internal/store/Message$AlertDialogResolved;

    if-eqz v0, :cond_8e

    move-object v0, v11

    check-cast v0, Lcom/adapty/ui/internal/store/Message$AlertDialogResolved;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Message$AlertDialogResolved;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_8d

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Message$AlertDialogResolved;->getCallbackId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Message$AlertDialogResolved;->getActionId()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v0}, Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v2

    move-object v14, v2

    :cond_8d
    invoke-virtual/range {p0 .. p0}, Lcom/adapty/ui/internal/store/FlowState;->getUi()Lcom/adapty/ui/internal/store/UiState;

    move-result-object v0

    const/16 v9, 0x7f

    const/4 v10, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/UiState;->copy$default(Lcom/adapty/ui/internal/store/UiState;ZZLcom/adapty/ui/internal/store/ScrollCommand;Ljava/util/Map;Lcom/adapty/ui/internal/store/FocusCommand;Ljava/lang/String;ILcom/adapty/ui/internal/store/AlertDialogState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/UiState;

    move-result-object v8

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v7, 0x0

    move-object/from16 v0, p0

    invoke-static/range {v0 .. v10}, Lcom/adapty/ui/internal/store/FlowState;->copy$default(Lcom/adapty/ui/internal/store/FlowState;Lcom/adapty/ui/internal/store/ConfigState;Lcom/adapty/ui/internal/store/ProductsState;Lcom/adapty/ui/internal/store/AssetsState;Lcom/adapty/ui/internal/store/TextsState;Lcom/adapty/ui/internal/store/PurchaseFlowState;Lcom/adapty/ui/internal/store/RestoreFlowState;Lcom/adapty/ui/internal/store/NavigationState;Lcom/adapty/ui/internal/store/UiState;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/FlowState;

    move-result-object v0

    invoke-static {v0, v14}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_8e
    move-object/from16 v0, p0

    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSAlertCallbackInvoked;

    if-eqz v2, :cond_8f

    new-instance v1, Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;

    move-object v2, v11

    check-cast v2, Lcom/adapty/ui/internal/store/Message$JSAlertCallbackInvoked;

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSAlertCallbackInvoked;->getCallbackId()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/Message$JSAlertCallbackInvoked;->getActionId()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v3, v2}, Lcom/adapty/ui/internal/store/Effect$InvokeJSAlertCallback;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_8f
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;

    if-eqz v2, :cond_90

    new-instance v3, Lcom/adapty/ui/internal/store/Effect$InvokeJSPermissionCallback;

    move-object v1, v11

    check-cast v1, Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;->getCallbackId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;->getPermission()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;->getCustomArgs()Ljava/util/Map;

    move-result-object v6

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;->getGranted()Z

    move-result v7

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Message$JSPermissionCallbackInvoked;->getDetailResult()Ljava/lang/String;

    move-result-object v8

    invoke-direct/range {v3 .. v8}, Lcom/adapty/ui/internal/store/Effect$InvokeJSPermissionCallback;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;ZLjava/lang/String;)V

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_90
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$JSError;

    if-eqz v2, :cond_91

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;

    move-object v3, v11

    check-cast v3, Lcom/adapty/ui/internal/store/Message$JSError;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$JSError;->getMessage()Ljava/lang/String;

    move-result-object v3

    sget-object v4, Lcom/adapty/errors/AdaptyErrorCode;->JS_EXCEPTION:Lcom/adapty/errors/AdaptyErrorCode;

    invoke-static {v1, v3, v4, v13, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v1

    invoke-direct {v2, v1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;-><init>(Lcom/adapty/errors/AdaptyError;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_91
    instance-of v2, v11, Lcom/adapty/ui/internal/store/Message$UIError;

    if-eqz v2, :cond_92

    new-instance v2, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;

    move-object v3, v11

    check-cast v3, Lcom/adapty/ui/internal/store/Message$UIError;

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$UIError;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3}, Lcom/adapty/ui/internal/store/Message$UIError;->getCode()Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v3

    invoke-static {v1, v4, v3, v13, v1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->adaptyError$default(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILjava/lang/Object;)Lcom/adapty/errors/AdaptyError;

    move-result-object v1

    invoke-direct {v2, v1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;-><init>(Lcom/adapty/errors/AdaptyError;)V

    invoke-static {v2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-static {v0, v1}, LU51;->I(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;

    move-result-object v0

    return-object v0

    :cond_92
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0
.end method

.method private static final resolvePendingSelections(Lcom/adapty/ui/internal/store/ProductsState;Z)Lkotlin/Pair;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/ProductsState;",
            "Z)",
            "Lkotlin/Pair<",
            "Lcom/adapty/ui/internal/store/ProductsState;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Effect;",
            ">;>;"
        }
    .end annotation

    sget-object v0, Ls00;->a:Ls00;

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/ProductsState;->getPendingSelectedProductIds()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    move-object v2, p0

    goto/16 :goto_2

    :cond_1
    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/ProductsState;->getPendingSelectedProductIds()Ljava/util/Set;

    move-result-object p1

    check-cast p1, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Ljava/lang/String;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v4

    invoke-interface {v4, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4

    new-instance p1, Lkotlin/Pair;

    invoke-direct {p1, p0, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p1

    :cond_4
    new-instance p1, Ljava/util/ArrayList;

    const/16 v0, 0xa

    invoke-static {v1, v0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v0

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    new-instance v3, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/ProductsState;->getItems()Ljava/util/Map;

    move-result-object v4

    invoke-static {v2, v4}, LfW0;->h0(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/adapty/models/AdaptyPaywallProduct;

    invoke-direct {v3, v2}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;-><init>(Lcom/adapty/models/AdaptyPaywallProduct;)V

    invoke-interface {p1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_5
    invoke-virtual {p0}, Lcom/adapty/ui/internal/store/ProductsState;->getPendingSelectedProductIds()Ljava/util/Set;

    move-result-object v0

    invoke-static {v1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v1

    check-cast v1, Ljava/lang/Iterable;

    invoke-static {v0, v1}, LlS1;->s0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v5

    const/4 v6, 0x3

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v2, p0

    invoke-static/range {v2 .. v7}, Lcom/adapty/ui/internal/store/ProductsState;->copy$default(Lcom/adapty/ui/internal/store/ProductsState;Ljava/util/Map;Lcom/adapty/ui/internal/store/LoadingStatus;Ljava/util/Set;ILjava/lang/Object;)Lcom/adapty/ui/internal/store/ProductsState;

    move-result-object p0

    new-instance v0, Lkotlin/Pair;

    invoke-direct {v0, p0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v0

    :goto_2
    new-instance p0, Lkotlin/Pair;

    invoke-direct {p0, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method

.method private static final resolveTextParam(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    invoke-interface {p1, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;

    const/4 p1, 0x0

    if-nez p0, :cond_0

    return-object p1

    :cond_0
    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;->getValue$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

    move-result-object v0

    invoke-static {v0}, Lcom/adapty/ui/internal/store/FlowReducerKt;->extractPlainText(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$TextItem;->getFallback$adapty_ui_release()Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-static {p0}, Lcom/adapty/ui/internal/store/FlowReducerKt;->extractPlainText(Lcom/adapty/ui/AdaptyUI$FlowConfiguration$RichText;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_1
    return-object p1

    :cond_2
    return-object v0
.end method
