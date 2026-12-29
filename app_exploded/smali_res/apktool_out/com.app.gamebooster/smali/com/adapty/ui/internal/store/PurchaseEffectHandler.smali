.class public final Lcom/adapty/ui/internal/store/PurchaseEffectHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0007\u0008\u0000\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u000e\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ+\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00110\u000fH\u0016\u00a2\u0006\u0004\u0008\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0016R\u001c\u0010\u0008\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0008\u0010\u0017R\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00068\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\n\u0010\u0017\u00a8\u0006\u0018"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/PurchaseEffectHandler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "LSG;",
        "scope",
        "",
        "flowKey",
        "Lkotlin/Function0;",
        "Landroid/app/Activity;",
        "activityProvider",
        "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;",
        "listenerProvider",
        "<init>",
        "(LSG;Ljava/lang/String;Lte0;Lte0;)V",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "handle",
        "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V",
        "LSG;",
        "Ljava/lang/String;",
        "Lte0;",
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


# instance fields
.field private final activityProvider:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final flowKey:Ljava/lang/String;

.field private final listenerProvider:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final scope:LSG;


# direct methods
.method public constructor <init>(LSG;Ljava/lang/String;Lte0;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "Ljava/lang/String;",
            "Lte0;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowKey"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "activityProvider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listenerProvider"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->scope:LSG;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->flowKey:Ljava/lang/String;

    iput-object p3, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->activityProvider:Lte0;

    iput-object p4, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->listenerProvider:Lte0;

    return-void
.end method

.method public static synthetic a(Landroid/app/Activity;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->handle$lambda$0(Landroid/app/Activity;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method public static final synthetic access$getFlowKey$p(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->flowKey:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getScope$p(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;)LSG;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->scope:LSG;

    return-object p0
.end method

.method private static final handle$lambda$0(Landroid/app/Activity;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lkotlin/jvm/functions/Function1;)V
    .locals 3

    const-string v0, "$activity"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$effect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "this$0"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$dispatch"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;->getParams()Lcom/adapty/models/AdaptyPurchaseParameters;

    move-result-object v0

    new-instance v2, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;

    invoke-direct {v2, p2, p3, p1}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$3$1;-><init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;)V

    invoke-static {p0, v1, v0, v2}, Lcom/adapty/Adapty;->makePurchase(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyPurchaseParameters;Lcom/adapty/utils/ResultCallback;)V

    return-void
.end method


# virtual methods
.method public handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/internal/store/Effect;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "effect"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dispatch"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->listenerProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez v0, :cond_0

    :goto_0
    move-object v4, p0

    goto/16 :goto_2

    :cond_0
    move-object v1, p1

    check-cast v1, Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;

    invoke-virtual {v1}, Lcom/adapty/ui/internal/store/Effect$AwaitPurchaseParams;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v2

    new-instance v3, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$1;

    invoke-direct {v3, p0, p2, p1}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$1;-><init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;)V

    invoke-virtual {v0, v1, v2, v3}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onAwaitingPurchaseParams(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;

    return-void

    :cond_1
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$StartPurchaseFlow;

    if-eqz v0, :cond_3

    iget-object v0, p0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->activityProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    move-object v2, v0

    check-cast v2, Landroid/app/Activity;

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$2;

    invoke-direct {v1, p0}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$2;-><init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    new-instance v1, LV5;

    const/16 v6, 0x10

    move-object v4, p0

    move-object v3, p1

    move-object v5, p2

    invoke-direct/range {v1 .. v6}, LV5;-><init>(Landroid/app/Activity;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void

    :cond_3
    move-object v4, p0

    move-object v3, p1

    move-object v5, p2

    instance-of p1, v3, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;

    if-eqz p1, :cond_6

    iget-object p1, v4, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->activityProvider:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/Activity;

    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    sget-object p2, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v0, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$4;

    invoke-direct {v0, p0}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$4;-><init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    move-object p2, v3

    check-cast p2, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->getOpenIn()Ljava/lang/String;

    move-result-object v0

    const-string v1, "browser_in_app"

    invoke-static {v0, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    sget-object v0, Lcom/adapty/models/AdaptyWebPresentation;->InAppBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    goto :goto_1

    :cond_5
    sget-object v0, Lcom/adapty/models/AdaptyWebPresentation;->ExternalBrowser:Lcom/adapty/models/AdaptyWebPresentation;

    :goto_1
    iget-object v1, v4, Lcom/adapty/ui/internal/store/PurchaseEffectHandler;->listenerProvider:Lte0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    new-instance v2, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$callback$1;

    invoke-direct {v2, v1, v3, p0}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$callback$1;-><init>(Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;Lcom/adapty/ui/internal/store/Effect;Lcom/adapty/ui/internal/store/PurchaseEffectHandler;)V

    invoke-virtual {p2}, Lcom/adapty/ui/internal/store/Effect$StartWebPurchase;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object p2

    invoke-static {p1, p2, v0, v2}, Lcom/adapty/Adapty;->openWebPaywall(Landroid/app/Activity;Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/models/AdaptyWebPresentation;Lcom/adapty/utils/ErrorCallback;)V

    return-void

    :cond_6
    instance-of p1, v3, Lcom/adapty/ui/internal/store/Effect$StartRestoreFlow;

    if-eqz p1, :cond_7

    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance p2, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$5;

    invoke-direct {p2, p0}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$5;-><init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;)V

    invoke-static {p1, p2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    new-instance p1, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$6;

    invoke-direct {p1, p0, v5}, Lcom/adapty/ui/internal/store/PurchaseEffectHandler$handle$6;-><init>(Lcom/adapty/ui/internal/store/PurchaseEffectHandler;Lkotlin/jvm/functions/Function1;)V

    invoke-static {p1}, Lcom/adapty/Adapty;->restorePurchases(Lcom/adapty/utils/ResultCallback;)V

    :cond_7
    :goto_2
    return-void
.end method
