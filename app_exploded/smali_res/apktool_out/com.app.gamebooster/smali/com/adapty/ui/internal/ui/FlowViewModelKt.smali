.class public final Lcom/adapty/ui/internal/ui/FlowViewModelKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0018\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u001e\u0010\u0000\u001a\u0008\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002\u00a8\u0006\u0007"
    }
    d2 = {
        "buildEffectHandlers",
        "",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "vm",
        "Lcom/adapty/ui/internal/ui/FlowViewModel;",
        "args",
        "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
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
.method public static final synthetic access$buildEffectHandlers(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)Ljava/util/List;
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/ui/FlowViewModelKt;->buildEffectHandlers(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)Ljava/util/List;

    move-result-object p0

    return-object p0
.end method

.method private static final buildEffectHandlers(Lcom/adapty/ui/internal/ui/FlowViewModel;Lcom/adapty/ui/internal/ui/FlowViewModelArgs;)Ljava/util/List;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/ui/FlowViewModel;",
            "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
            ")",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/EffectHandler;",
            ">;"
        }
    .end annotation

    invoke-static {p0}, Luh0;->z(Lno2;)LUy;

    move-result-object v0

    new-instance v1, Lcom/adapty/ui/internal/store/JsEffectHandler;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getStateHandler()Lcom/adapty/ui/internal/script/StateHandler;

    move-result-object v2

    invoke-direct {v1, v0, v2}, Lcom/adapty/ui/internal/store/JsEffectHandler;-><init>(LSG;Lcom/adapty/ui/internal/script/StateHandler;)V

    new-instance v2, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getFlowKey()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$1;

    invoke-direct {v4, p0}, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$1;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    new-instance v5, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$2;

    invoke-direct {v5, p0}, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$2;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-direct {v2, v0, v3, v4, v5}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;-><init>(LSG;Ljava/lang/String;Lte0;Lte0;)V

    new-instance v3, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getFlowKey()Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v0, v4}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;-><init>(LSG;Ljava/lang/String;)V

    new-instance v4, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getFlowKey()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getMediaFetchService()Lcom/adapty/ui/internal/cache/MediaFetchService;

    move-result-object v6

    invoke-direct {v4, v0, v5, v6}, Lcom/adapty/ui/internal/store/DataLoadingEffectHandler;-><init>(LSG;Ljava/lang/String;Lcom/adapty/ui/internal/cache/MediaFetchService;)V

    new-instance v5, Lcom/adapty/ui/internal/store/ListenerEffectHandler;

    new-instance v6, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$3;

    invoke-direct {v6, p0}, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$3;-><init>(Lcom/adapty/ui/internal/ui/FlowViewModel;)V

    invoke-direct {v5, v6}, Lcom/adapty/ui/internal/store/ListenerEffectHandler;-><init>(Lte0;)V

    new-instance v6, Lcom/adapty/ui/internal/store/EventDispatcherEffectHandler;

    invoke-virtual {p0}, Lcom/adapty/ui/internal/ui/FlowViewModel;->getEventDispatcher()Lcom/adapty/ui/internal/ui/event/EventDispatcher;

    move-result-object p0

    invoke-direct {v6, p0}, Lcom/adapty/ui/internal/store/EventDispatcherEffectHandler;-><init>(Lcom/adapty/ui/internal/ui/event/EventDispatcher;)V

    new-instance p0, Lcom/adapty/ui/internal/store/ConfigEffectHandler;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getTextResolver()Lcom/adapty/ui/internal/text/TextResolver;

    move-result-object v7

    invoke-direct {p0, v7}, Lcom/adapty/ui/internal/store/ConfigEffectHandler;-><init>(Lcom/adapty/ui/internal/text/TextResolver;)V

    new-instance v7, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getFlowKey()Ljava/lang/String;

    move-result-object v8

    invoke-direct {v7, v8}, Lcom/adapty/ui/internal/store/AnalyticsEffectHandler;-><init>(Ljava/lang/String;)V

    new-instance v8, Lcom/adapty/ui/internal/store/TimerEffectHandler;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getCacheRepository()Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object v9

    invoke-direct {v8, v9}, Lcom/adapty/ui/internal/store/TimerEffectHandler;-><init>(Lcom/adapty/internal/data/cache/CacheRepository;)V

    new-instance v9, Lcom/adapty/ui/internal/store/TimerCallbackScheduler;

    invoke-direct {v9, v0}, Lcom/adapty/ui/internal/store/TimerCallbackScheduler;-><init>(LSG;)V

    new-instance v10, Lcom/adapty/ui/internal/store/FocusLossVerifier;

    invoke-direct {v10, v0}, Lcom/adapty/ui/internal/store/FocusLossVerifier;-><init>(LSG;)V

    const/16 v11, 0xb

    new-array v11, v11, [Lcom/adapty/ui/internal/store/EffectHandler;

    const/4 v12, 0x0

    aput-object v1, v11, v12

    const/4 v1, 0x1

    aput-object v2, v11, v1

    const/4 v1, 0x2

    aput-object v3, v11, v1

    const/4 v1, 0x3

    aput-object v4, v11, v1

    const/4 v1, 0x4

    aput-object v5, v11, v1

    const/4 v1, 0x5

    aput-object v6, v11, v1

    const/4 v1, 0x6

    aput-object p0, v11, v1

    const/4 p0, 0x7

    aput-object v7, v11, p0

    const/16 p0, 0x8

    aput-object v8, v11, p0

    const/16 p0, 0x9

    aput-object v9, v11, p0

    const/16 p0, 0xa

    aput-object v10, v11, p0

    invoke-static {v11}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    check-cast v1, Ljava/util/Collection;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;->getExtraEffectHandlerFactory()Lkotlin/jvm/functions/Function1;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    if-eqz p1, :cond_0

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p1, p0}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result p0

    invoke-direct {v0, p0}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lkotlin/jvm/functions/Function2;

    new-instance v2, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$4$1;

    invoke-direct {v2, p1}, Lcom/adapty/ui/internal/ui/FlowViewModelKt$buildEffectHandlers$4$1;-><init>(Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    sget-object v0, Ls00;->a:Ls00;

    :cond_1
    invoke-static {v0, v1}, Ltz;->f1(Ljava/lang/Iterable;Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p0

    return-object p0
.end method
