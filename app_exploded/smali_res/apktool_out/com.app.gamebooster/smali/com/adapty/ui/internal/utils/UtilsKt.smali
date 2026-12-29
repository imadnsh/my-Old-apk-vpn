.class public final Lcom/adapty/ui/internal/utils/UtilsKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u001b\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00010\u0001*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0006\u0010\u0007\u001a\u0015\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\u0008H\u0000\u00a2\u0006\u0004\u0008\n\u0010\u000b\u001a\u0017\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\r\u001a\u00020\u000cH\u0000\u00a2\u0006\u0004\u0008\u000e\u0010\u000f\u001a\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u0010*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0011\u0010\u0012\u001a\u0015\u0010\u0014\u001a\u0004\u0018\u00010\u0013*\u00020\u0000H\u0000\u00a2\u0006\u0004\u0008\u0014\u0010\u0015\u001a\'\u0010\u0019\u001a\u00028\u0000\"\u0004\u0008\u0000\u0010\u00162\u000c\u0010\u0018\u001a\u0008\u0012\u0004\u0012\u00028\u00000\u0017H\u0080\u0008\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0019\u0010\u001a\u001a\u000f\u0010\u001c\u001a\u00020\u001bH\u0002\u00a2\u0006\u0004\u0008\u001c\u0010\u001d\u001a@\u0010#\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\"\"\n\u0008\u0000\u0010\u0016\u0018\u0001*\u00020\u001e*\u0012\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u001e0\u001fj\u0002` 2\u0006\u0010!\u001a\u00020\u000cH\u0087\u0008\u00a2\u0006\u0004\u0008#\u0010$\u001a5\u0010#\u001a\u0004\u0018\u00010\u001e*\u0012\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u001e0\u001fj\u0002` 2\u0006\u0010!\u001a\u00020\u000c2\u0006\u0010%\u001a\u00020\u0005H\u0001\u00a2\u0006\u0004\u0008#\u0010&\u001a7\u0010*\u001a\u0004\u0018\u00018\u0000\"\u0004\u0008\u0000\u0010\'*\u000e\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00028\u00000\u001f2\u0006\u0010(\u001a\u00020\u000c2\u0006\u0010)\u001a\u00020\u0005H\u0000\u00a2\u0006\u0004\u0008*\u0010+\u001a/\u0010-\u001a\u0004\u0018\u00010\u001e*\u0012\u0012\u0004\u0012\u00020\u000c\u0012\u0004\u0012\u00020\u001e0\u001fj\u0002` 2\u0008\u0010,\u001a\u0004\u0018\u00010\u001eH\u0002\u00a2\u0006\u0004\u0008-\u0010.\u001a9\u00105\u001a\u00020\u001b*\u00020/2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u000c2\u0006\u00103\u001a\u00020\u000c2\u000c\u00104\u001a\u0008\u0012\u0004\u0012\u00020\u001b0\u0017H\u0000\u00a2\u0006\u0004\u00085\u00106\u001a/\u00107\u001a\u00020\u001b*\u00020/2\u0006\u00101\u001a\u0002002\u0006\u00102\u001a\u00020\u000c2\u0006\u00103\u001a\u00020\u000cH\u0080@\u00f8\u0001\u0001\u00a2\u0006\u0004\u00087\u00108\u001a#\u0010;\u001a\u00020\u001b*\u00020/2\u0006\u00109\u001a\u0002002\u0006\u0010:\u001a\u000200H\u0000\u00a2\u0006\u0004\u0008;\u0010<\u001a%\u0010@\u001a\u00020\u001b2\u0006\u0010>\u001a\u00020=2\u000c\u0010?\u001a\u0008\u0012\u0004\u0012\u00020\u000c0\u0017H\u0007\u00a2\u0006\u0004\u0008@\u0010A\"\u001c\u0010C\u001a\n \u0002*\u0004\u0018\u00010B0B8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008C\u0010D\u0082\u0002\u000b\n\u0005\u0008\u009920\u0001\n\u0002\u0008\u0019\u00a8\u0006E"
    }
    d2 = {
        "Landroid/content/Context;",
        "Ljava/util/Locale;",
        "kotlin.jvm.PlatformType",
        "getCurrentLocale",
        "(Landroid/content/Context;)Ljava/util/Locale;",
        "",
        "areAnimationsDisabled",
        "(Landroid/content/Context;)Z",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "Lcom/adapty/models/AdaptyProductDiscountPhase;",
        "firstDiscountOfferOrNull",
        "(Lcom/adapty/models/AdaptyPaywallProduct;)Lcom/adapty/models/AdaptyProductDiscountPhase;",
        "",
        "groupId",
        "getProductGroupKey",
        "(Ljava/lang/String;)Ljava/lang/String;",
        "Landroid/app/Activity;",
        "getActivityOrNull",
        "(Landroid/content/Context;)Landroid/app/Activity;",
        "",
        "getProgressCustomColorOrNull",
        "(Landroid/content/Context;)Ljava/lang/Integer;",
        "T",
        "Lkotlin/Function0;",
        "body",
        "withAdaptyUIActivated",
        "(Lte0;)Ljava/lang/Object;",
        "LTi2;",
        "ensureAdaptyUIInitialized",
        "()V",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "",
        "Lcom/adapty/ui/internal/mapping/element/Assets;",
        "assetId",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "getAsset",
        "(Ljava/util/Map;Ljava/lang/String;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;",
        "isCustom",
        "(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "V",
        "key",
        "isRtl",
        "getRtlAware",
        "(Ljava/util/Map;Ljava/lang/String;Z)Ljava/lang/Object;",
        "asset",
        "resolveFallbackChain",
        "(Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
        "Lcom/adapty/ui/internal/script/StateHandler;",
        "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
        "viewConfiguration",
        "sdkEnvJson",
        "sdkProductsJson",
        "callback",
        "initializeFlowStateAsync",
        "(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;Lte0;)V",
        "initializeFlowState",
        "(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;",
        "previous",
        "next",
        "adoptFlowStateForConfigChange",
        "(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;)V",
        "Lcom/adapty/utils/AdaptyLogLevel;",
        "messageLogLevel",
        "msg",
        "log",
        "(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V",
        "Ljava/util/concurrent/ExecutorService;",
        "logExecutor",
        "Ljava/util/concurrent/ExecutorService;",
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


# static fields
.field private static final logExecutor:Ljava/util/concurrent/ExecutorService;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, Lcom/adapty/ui/internal/utils/UtilsKt;->logExecutor:Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method public static synthetic a(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log$lambda$12(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void
.end method

.method public static final synthetic access$ensureAdaptyUIInitialized()V
    .locals 0

    invoke-static {}, Lcom/adapty/ui/internal/utils/UtilsKt;->ensureAdaptyUIInitialized()V

    return-void
.end method

.method public static final adoptFlowStateForConfigChange(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;)V
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "previous"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "next"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v1, Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;->INSTANCE:Lcom/adapty/ui/internal/utils/UtilsKt$adoptFlowStateForConfigChange$1;

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    invoke-virtual {p2}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getRuntimeState$adapty_ui_release()Lcom/adapty/ui/internal/store/FlowRuntimeState;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getRuntimeState$adapty_ui_release()Lcom/adapty/ui/internal/store/FlowRuntimeState;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->adoptFrom(Lcom/adapty/ui/internal/store/FlowRuntimeState;)V

    invoke-interface {p0}, Lcom/adapty/ui/internal/script/StateHandler;->getStateOwner()Ljava/lang/Object;

    move-result-object v0

    if-ne v0, p1, :cond_0

    invoke-interface {p0, p2}, Lcom/adapty/ui/internal/script/StateHandler;->setStateOwner(Ljava/lang/Object;)V

    :cond_0
    return-void
.end method

.method public static final areAnimationsDisabled(Landroid/content/Context;)Z
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    const-string v0, "animator_duration_scale"

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {p0, v0, v1}, Landroid/provider/Settings$Global;->getFloat(Landroid/content/ContentResolver;Ljava/lang/String;F)F

    move-result p0

    const/4 v0, 0x0

    cmpg-float p0, p0, v0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    :goto_1
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    instance-of v1, p0, LiI1;

    if-eqz v1, :cond_1

    move-object p0, v0

    :cond_1
    check-cast p0, Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method private static final ensureAdaptyUIInitialized()V
    .locals 1

    sget-object v0, Lcom/adapty/ui/AdaptyUI;->INSTANCE:Lcom/adapty/ui/AdaptyUI;

    return-void
.end method

.method public static final firstDiscountOfferOrNull(Lcom/adapty/models/AdaptyPaywallProduct;)Lcom/adapty/models/AdaptyProductDiscountPhase;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Lcom/adapty/models/AdaptyPaywallProduct;->getSubscriptionDetails()Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    move-result-object p0

    const/4 v0, 0x0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Lcom/adapty/models/AdaptyProductSubscriptionDetails;->getIntroductoryOfferPhases()Lcom/adapty/utils/ImmutableList;

    move-result-object v1

    invoke-static {v1}, Ltz;->R0(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/models/AdaptyProductDiscountPhase;

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Lcom/adapty/models/AdaptyProductSubscriptionDetails;->getIntroductoryOfferEligibility()Lcom/adapty/models/AdaptyEligibility;

    move-result-object p0

    sget-object v2, Lcom/adapty/models/AdaptyEligibility;->ELIGIBLE:Lcom/adapty/models/AdaptyEligibility;

    if-ne p0, v2, :cond_0

    return-object v1

    :cond_0
    return-object v0
.end method

.method public static final getActivityOrNull(Landroid/content/Context;)Landroid/app/Activity;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p0

    :goto_0
    instance-of v1, v0, Landroid/content/ContextWrapper;

    if-eqz v1, :cond_1

    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_0

    check-cast v0, Landroid/app/Activity;

    return-object v0

    :cond_0
    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    const-string v1, "context.baseContext"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/utils/UtilsKt$getActivityOrNull$1;

    invoke-direct {v1, p0}, Lcom/adapty/ui/internal/utils/UtilsKt$getActivityOrNull$1;-><init>(Landroid/content/Context;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    const/4 p0, 0x0

    return-object p0
.end method

.method public static final getAsset(Ljava/util/Map;Ljava/lang/String;LXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite;
    .locals 2
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Ljava/lang/String;",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Composite<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "assetId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p2, LfC;

    const v0, -0x4792b755

    invoke-virtual {p2, v0}, LfC;->Z(I)V

    and-int/lit8 p3, p3, 0x70

    or-int/lit16 p3, p3, 0x188

    const/4 v0, 0x1

    .line 1
    invoke-static {p0, p1, v0, p2, p3}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    .line 2
    invoke-static {p0, p1, v0, p2, p3}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    if-nez p0, :cond_0

    .line 3
    invoke-virtual {p2, v0}, LfC;->p(Z)V

    return-object v1

    .line 4
    :cond_0
    invoke-static {}, Lbz0;->c0()V

    throw v1

    .line 5
    :cond_1
    invoke-static {}, Lbz0;->c0()V

    throw v1
.end method

.method public static final getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Ljava/lang/String;",
            "Z",
            "LXB;",
            "I)",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;"
        }
    .end annotation

    const-string p4, "<this>"

    invoke-static {p0, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p4, "assetId"

    invoke-static {p1, p4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p3, LfC;

    const p4, -0x2a8a1fba

    invoke-virtual {p3, p4}, LfC;->Z(I)V

    const p4, 0x145025e6

    .line 6
    invoke-virtual {p3, p4}, LfC;->Z(I)V

    const/4 p4, 0x0

    if-nez p2, :cond_2

    .line 7
    invoke-static {p3}, Lbz0;->L(LXB;)Z

    move-result p2

    if-nez p2, :cond_0

    .line 8
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    goto :goto_0

    .line 9
    :cond_0
    const-string p2, "@dark"

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    if-nez p2, :cond_1

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    goto :goto_0

    :cond_1
    move-object p1, p2

    .line 10
    :goto_0
    invoke-static {p0, p1}, Lcom/adapty/ui/internal/utils/UtilsKt;->resolveFallbackChain(Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    .line 11
    invoke-virtual {p3, p4}, LfC;->p(Z)V

    invoke-virtual {p3, p4}, LfC;->p(Z)V

    return-object p0

    :cond_2
    invoke-virtual {p3, p4}, LfC;->p(Z)V

    .line 12
    const-string p2, "$$custom"

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/16 p2, 0x188

    invoke-static {p0, p1, p4, p3, p2}, Lcom/adapty/ui/internal/utils/UtilsKt;->getAsset(Ljava/util/Map;Ljava/lang/String;ZLXB;I)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    move-result-object p0

    .line 13
    invoke-virtual {p3, p4}, LfC;->p(Z)V

    return-object p0
.end method

.method public static final getCurrentLocale(Landroid/content/Context;)Ljava/util/Locale;
    .locals 2

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object p0

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object p0

    if-nez p0, :cond_0

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p0

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v1, Lcom/adapty/ui/internal/utils/UtilsKt$getCurrentLocale$1$1;->INSTANCE:Lcom/adapty/ui/internal/utils/UtilsKt$getCurrentLocale$1$1;

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_0
    return-object p0
.end method

.method public static final getProductGroupKey(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "groupId"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "group_"

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final getProgressCustomColorOrNull(Landroid/content/Context;)Ljava/lang/Integer;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p0}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    sget v2, Lcom/adapty/ui/R$attr;->adapty_progressIndicatorColor:I

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_2

    :cond_0
    iget v1, v0, Landroid/util/TypedValue;->type:I

    const/16 v4, 0x1c

    if-gt v4, v1, :cond_1

    const/16 v4, 0x20

    if-ge v1, v4, :cond_1

    iget p0, v0, Landroid/util/TypedValue;->data:I

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_1
    if-ne v1, v3, :cond_3

    :try_start_0
    iget v0, v0, Landroid/util/TypedValue;->resourceId:I

    invoke-virtual {p0, v0}, Landroid/content/Context;->getColor(I)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    :goto_0
    instance-of v0, p0, LiI1;

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    move-object v2, p0

    :goto_1
    check-cast v2, Ljava/lang/Integer;

    :cond_3
    :goto_2
    return-object v2
.end method

.method public static final getRtlAware(Ljava/util/Map;Ljava/lang/String;Z)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<V:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+TV;>;",
            "Ljava/lang/String;",
            "Z)TV;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz p2, :cond_0

    const-string p2, "@rtl"

    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-interface {p0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_1

    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_1
    return-object p2
.end method

.method public static final initializeFlowState(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/script/StateHandler;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p4, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;

    if-eqz v0, :cond_0

    move-object v0, p4

    check-cast v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;

    iget v1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    goto :goto_0

    :cond_0
    new-instance v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;

    invoke-direct {v0, p4}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;-><init>(LyF;)V

    :goto_0
    iget-object p4, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->result:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    const/4 v3, 0x0

    sget-object v4, LTi2;->a:LTi2;

    const/4 v5, 0x1

    const/4 v6, 0x0

    packed-switch v2, :pswitch_data_0

    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :pswitch_0
    iget-object p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_b

    :pswitch_1
    iget p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    check-cast p2, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_9

    :pswitch_2
    iget p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    check-cast p1, Ljava/util/Map;

    iget-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    check-cast p2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    check-cast p3, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_8

    :pswitch_3
    iget p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    check-cast p1, Ljava/util/Map;

    iget-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    check-cast p3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_7

    :pswitch_4
    iget p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    check-cast p1, Ljava/util/Map;

    iget-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    check-cast p3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_6

    :pswitch_5
    iget p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    check-cast p1, Ljava/util/Map;

    iget-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    check-cast p3, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :pswitch_6
    iget p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$4:Ljava/lang/Object;

    check-cast p1, Ljava/util/Map;

    iget-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    iget-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    check-cast p3, Ljava/lang/String;

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v7, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    check-cast v7, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_4

    :pswitch_7
    iget-object p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$4:Ljava/lang/Object;

    check-cast p0, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    move-object p3, p1

    check-cast p3, Ljava/lang/String;

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    move-object p2, p1

    check-cast p2, Ljava/lang/String;

    iget-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    check-cast p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    check-cast v2, Lcom/adapty/ui/internal/script/StateHandler;

    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_2

    :pswitch_8
    invoke-static {p4}, Luh0;->S(Ljava/lang/Object;)V

    invoke-interface {p0}, Lcom/adapty/ui/internal/script/StateHandler;->getStateOwner()Ljava/lang/Object;

    move-result-object p4

    if-ne p4, p1, :cond_1

    sget-object p0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object p1, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$2;->INSTANCE:Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$2;

    invoke-static {p0, p1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-object v4

    :cond_1
    invoke-interface {p0}, Lcom/adapty/ui/internal/script/StateHandler;->getStateOwner()Ljava/lang/Object;

    move-result-object p4

    instance-of v2, p4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    if-eqz v2, :cond_2

    check-cast p4, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;

    goto :goto_1

    :cond_2
    move-object p4, v6

    :goto_1
    if-eqz p4, :cond_5

    iput-object p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    iput-object p4, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$4:Ljava/lang/Object;

    iput v5, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    invoke-interface {p0, v0}, Lcom/adapty/ui/internal/script/StateHandler;->collectStateSnapshot(LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v1, :cond_3

    goto/16 :goto_a

    :cond_3
    move-object v9, v2

    move-object v2, p0

    move-object p0, p4

    move-object p4, v9

    :goto_2
    check-cast p4, Ljava/util/Map;

    if-eqz p4, :cond_4

    sget-object v7, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v8, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$3$1$1;

    invoke-direct {v8, p4}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$3$1$1;-><init>(Ljava/util/Map;)V

    invoke-static {v7, v8}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    invoke-virtual {p0}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getRuntimeState$adapty_ui_release()Lcom/adapty/ui/internal/store/FlowRuntimeState;

    move-result-object p0

    invoke-virtual {p0, p4}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->setJsSnapshot(Ljava/util/Map;)V

    :cond_4
    move-object p0, v2

    :cond_5
    invoke-interface {p0, v6}, Lcom/adapty/ui/internal/script/StateHandler;->setStateOwner(Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getRuntimeState$adapty_ui_release()Lcom/adapty/ui/internal/store/FlowRuntimeState;

    move-result-object p4

    invoke-virtual {p4}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->getJsSnapshot()Ljava/util/Map;

    move-result-object p4

    if-eqz p4, :cond_6

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getRuntimeState$adapty_ui_release()Lcom/adapty/ui/internal/store/FlowRuntimeState;

    move-result-object v2

    invoke-virtual {v2}, Lcom/adapty/ui/internal/store/FlowRuntimeState;->getRestorableNavigation()Lcom/adapty/ui/internal/store/NavigationState;

    move-result-object v2

    if-eqz v2, :cond_6

    move v2, v5

    goto :goto_3

    :cond_6
    move v2, v3

    :goto_3
    iput-object p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    iput-object p4, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$4:Ljava/lang/Object;

    iput v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    const/4 v7, 0x2

    iput v7, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    invoke-interface {p0, v0}, Lcom/adapty/ui/internal/script/StateHandler;->reset(LyF;)Ljava/lang/Object;

    move-result-object v7

    if-ne v7, v1, :cond_7

    goto/16 :goto_a

    :cond_7
    move-object v7, p3

    move-object p3, p2

    move-object p2, v7

    move-object v7, p0

    move p0, v2

    move-object v2, p1

    move-object p1, p4

    :goto_4
    iput-object v7, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    iput-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    iput-object v6, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$4:Ljava/lang/Object;

    iput p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    const/4 p4, 0x3

    iput p4, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    invoke-interface {v7, p3, p2, v0}, Lcom/adapty/ui/internal/script/StateHandler;->injectSDKGlobals(Ljava/lang/String;Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_8

    goto/16 :goto_a

    :cond_8
    move-object p3, v2

    move-object v2, v7

    :goto_5
    if-eqz p0, :cond_9

    iput-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    iput p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    const/4 p4, 0x4

    iput p4, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    invoke-interface {v2, v5, v0}, Lcom/adapty/ui/internal/script/StateHandler;->setActionsSuppressed(ZLyF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_9

    goto/16 :goto_a

    :cond_9
    :goto_6
    invoke-virtual {p3}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration;->getInitialScript$adapty_ui_release()Ljava/lang/String;

    move-result-object p4

    iput-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    iput p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    const/4 v5, 0x5

    iput v5, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    invoke-interface {v2, p4, v0}, Lcom/adapty/ui/internal/script/StateHandler;->loadScript(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p4

    if-ne p4, v1, :cond_a

    goto :goto_a

    :cond_a
    :goto_7
    const-string p4, "{}"

    invoke-static {p2, p4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_b

    iput-object v2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    iput-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    iput-object v6, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    iput p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    const/4 p2, 0x6

    iput p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    const-string p2, "{\"name\":\"productsLoaded\"}"

    invoke-interface {v2, p2, v0}, Lcom/adapty/ui/internal/script/StateHandler;->sendSDKEvent(Ljava/lang/String;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_b

    goto :goto_a

    :cond_b
    move-object p2, p3

    move-object p3, v2

    :goto_8
    if-eqz p1, :cond_c

    sget-object p4, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v2, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$4;

    invoke-direct {v2, p1}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$4;-><init>(Ljava/util/Map;)V

    invoke-static {p4, v2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    iput-object p3, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    iput-object v6, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    iput-object v6, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    iput p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->I$0:I

    const/4 p4, 0x7

    iput p4, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    invoke-interface {p3, p1, v0}, Lcom/adapty/ui/internal/script/StateHandler;->applyStateSnapshot(Ljava/util/Map;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_c

    goto :goto_a

    :cond_c
    move-object p1, p2

    move-object p2, p3

    :goto_9
    if-eqz p0, :cond_e

    iput-object p2, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$0:Ljava/lang/Object;

    iput-object p1, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$1:Ljava/lang/Object;

    iput-object v6, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$2:Ljava/lang/Object;

    iput-object v6, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->L$3:Ljava/lang/Object;

    const/16 p0, 0x8

    iput p0, v0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowState$1;->label:I

    invoke-interface {p2, v3, v0}, Lcom/adapty/ui/internal/script/StateHandler;->setActionsSuppressed(ZLyF;)Ljava/lang/Object;

    move-result-object p0

    if-ne p0, v1, :cond_d

    :goto_a
    return-object v1

    :cond_d
    move-object p0, p1

    move-object p1, p2

    :goto_b
    move-object p2, p1

    move-object p1, p0

    :cond_e
    invoke-interface {p2, p1}, Lcom/adapty/ui/internal/script/StateHandler;->setStateOwner(Ljava/lang/Object;)V

    return-object v4

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final initializeFlowStateAsync(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;Lte0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/script/StateHandler;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "viewConfiguration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkEnvJson"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkProductsJson"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "callback"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$1;-><init>(Lcom/adapty/ui/internal/script/StateHandler;Lcom/adapty/ui/AdaptyUI$FlowConfiguration;Ljava/lang/String;Ljava/lang/String;LyF;)V

    new-instance p0, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1;

    sget-object p1, Lp00;->a:Lp00;

    invoke-direct {p0, p1, p4}, Lcom/adapty/ui/internal/utils/UtilsKt$initializeFlowStateAsync$$inlined$Continuation$1;-><init>(LHG;Lte0;)V

    invoke-virtual {v1, p0}, Lkm;->create(LyF;)LyF;

    move-result-object p0

    invoke-static {p0}, Lbv2;->y(LyF;)LyF;

    move-result-object p0

    sget-object p1, LTi2;->a:LTi2;

    invoke-interface {p0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V

    return-void
.end method

.method public static final log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V
    .locals 3
    .annotation runtime Lcom/adapty/internal/utils/InternalAdaptyApi;
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/utils/AdaptyLogLevel;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "messageLogLevel"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "msg"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/internal/utils/UtilsKt;->logExecutor:Ljava/util/concurrent/ExecutorService;

    new-instance v1, LQI1;

    const/16 v2, 0x19

    invoke-direct {v1, v2, p0, p1}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final log$lambda$12(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V
    .locals 1

    const-string v0, "$messageLogLevel"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$msg"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1}, Lcom/adapty/internal/utils/LibraryGroupInternalsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    return-void
.end method

.method private static final resolveFallbackChain(Ljava/util/Map;Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;)Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ">;",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;",
            ")",
            "Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;"
        }
    .end annotation

    instance-of v0, p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Unknown;

    if-nez v0, :cond_0

    return-object p1

    :cond_0
    new-instance v0, Ljava/util/LinkedHashSet;

    invoke-direct {v0}, Ljava/util/LinkedHashSet;-><init>()V

    :goto_0
    instance-of v1, p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Unknown;

    if-eqz v1, :cond_3

    check-cast p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Unknown;

    invoke-virtual {p1}, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset$Unknown;->getFallbackAssetId$adapty_ui_release()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    if-nez p1, :cond_1

    return-object v1

    :cond_1
    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2

    return-object v1

    :cond_2
    invoke-interface {p0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/AdaptyUI$FlowConfiguration$Asset;

    goto :goto_0

    :cond_3
    return-object p1
.end method

.method public static final withAdaptyUIActivated(Lte0;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lte0;",
            ")TT;"
        }
    .end annotation

    const-string v0, "body"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v0

    :goto_0
    invoke-static {v0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_1

    :cond_0
    instance-of v0, v1, Ljava/lang/NullPointerException;

    if-eqz v0, :cond_1

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    sget-object v1, Lcom/adapty/ui/internal/utils/UtilsKt$withAdaptyUIActivated$2$1;->INSTANCE:Lcom/adapty/ui/internal/utils/UtilsKt$withAdaptyUIActivated$2$1;

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    invoke-static {}, Lcom/adapty/ui/internal/utils/UtilsKt;->access$ensureAdaptyUIInitialized()V

    invoke-interface {p0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    :goto_1
    return-object v0

    :cond_1
    throw v1
.end method
