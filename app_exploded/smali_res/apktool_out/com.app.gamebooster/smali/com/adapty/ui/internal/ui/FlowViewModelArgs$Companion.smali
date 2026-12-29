.class public final Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/adapty/ui/internal/ui/FlowViewModelArgs;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\u0008\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\u0008\u0002\u00a2\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0008\u00a8\u0006\t"
    }
    d2 = {
        "Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion;",
        "",
        "()V",
        "create",
        "Lcom/adapty/ui/internal/ui/FlowViewModelArgs;",
        "flowKey",
        "",
        "locale",
        "Ljava/util/Locale;",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/String;Ljava/util/Locale;)Lcom/adapty/ui/internal/ui/FlowViewModelArgs;
    .locals 16

    move-object/from16 v1, p1

    move-object/from16 v6, p2

    const-string v0, "flowKey"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "locale"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v11, 0x0

    :try_start_0
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    const-class v2, Lcom/adapty/ui/internal/cache/MediaFetchService;

    sget-object v10, LIF1;->a:LJF1;

    invoke-virtual {v10, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v0, v11, v2, v11}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    move-object v12, v2

    check-cast v12, Lcom/adapty/ui/internal/cache/MediaFetchService;

    const-class v2, Lcom/adapty/internal/data/cache/CacheRepository;

    invoke-virtual {v10, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v0, v11, v2, v11}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    move-object v13, v2

    check-cast v13, Lcom/adapty/internal/data/cache/CacheRepository;

    const-class v2, Lcom/adapty/internal/utils/MetaInfoRetriever;

    invoke-virtual {v10, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v0, v11, v2, v11}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, Lcom/adapty/internal/utils/MetaInfoRetriever;

    const-string v2, "observer_mode"

    const-class v3, Ljava/lang/Boolean;

    invoke-virtual {v10, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    invoke-virtual {v0, v2, v3, v11}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v15

    invoke-virtual {v6}, Ljava/util/Locale;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion$create$1$priceFormatter$1;

    invoke-direct {v3, v6}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion$create$1$priceFormatter$1;-><init>(Ljava/util/Locale;)V

    const-class v4, Lcom/adapty/internal/utils/PriceFormatter;

    invoke-virtual {v10, v4}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v4

    invoke-virtual {v0, v2, v4, v3}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/adapty/internal/utils/PriceFormatter;

    new-instance v4, Lcom/adapty/ui/internal/text/PriceConverter;

    invoke-direct {v4}, Lcom/adapty/ui/internal/text/PriceConverter;-><init>()V

    new-instance v2, Lcom/adapty/ui/internal/text/TagResolver;

    sget-object v5, Lcom/adapty/ui/listeners/AdaptyUiTagResolver;->Default:Lcom/adapty/ui/listeners/AdaptyUiTagResolver;

    const/16 v8, 0x10

    const/4 v9, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v2 .. v9}, Lcom/adapty/ui/internal/text/TagResolver;-><init>(Lcom/adapty/internal/utils/PriceFormatter;Lcom/adapty/ui/internal/text/PriceConverter;Lcom/adapty/ui/listeners/AdaptyUiTagResolver;Ljava/util/Locale;Lkotlin/jvm/functions/Function2;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    new-instance v6, Lcom/adapty/ui/internal/text/TextResolver;

    invoke-direct {v6, v2}, Lcom/adapty/ui/internal/text/TextResolver;-><init>(Lcom/adapty/ui/internal/text/TagResolver;)V

    const-class v2, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-virtual {v10, v2}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-virtual {v0, v11, v2, v11}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, Lcom/adapty/ui/internal/script/StateHandler;

    new-instance v0, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    const/16 v9, 0x80

    const/4 v10, 0x0

    const/4 v8, 0x0

    move-object v3, v12

    move-object v4, v13

    move-object v5, v14

    move v2, v15

    invoke-direct/range {v0 .. v10}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;-><init>(Ljava/lang/String;ZLcom/adapty/ui/internal/cache/MediaFetchService;Lcom/adapty/internal/data/cache/CacheRepository;Lcom/adapty/internal/utils/MetaInfoRetriever;Lcom/adapty/ui/internal/text/TextResolver;Lcom/adapty/ui/internal/script/StateHandler;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-nez v2, :cond_0

    move-object v11, v0

    goto :goto_1

    :cond_0
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v3, Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion$create$2$1;

    invoke-direct {v3, v1, v2}, Lcom/adapty/ui/internal/ui/FlowViewModelArgs$Companion$create$2$1;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-static {v0, v3}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_1
    check-cast v11, Lcom/adapty/ui/internal/ui/FlowViewModelArgs;

    return-object v11
.end method
