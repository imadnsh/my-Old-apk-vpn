.class public final Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J+\u0010\u000e\u001a\u00020\u000c2\u0006\u0010\t\u001a\u00020\u00082\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000c0\nH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010\u0011\u00a8\u0006\u0012"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "LSG;",
        "scope",
        "",
        "flowKey",
        "<init>",
        "(LSG;Ljava/lang/String;)V",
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
.field private final flowKey:Ljava/lang/String;

.field private final scope:LSG;


# direct methods
.method public constructor <init>(LSG;Ljava/lang/String;)V
    .locals 1

    const-string v0, "scope"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "flowKey"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;->scope:LSG;

    iput-object p2, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;->flowKey:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic access$getFlowKey$p(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;->flowKey:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic access$getScope$p(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;)LSG;
    .locals 0

    iget-object p0, p0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;->scope:LSG;

    return-object p0
.end method


# virtual methods
.method public handle(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V
    .locals 4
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

    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;

    if-eqz v0, :cond_0

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$1;

    invoke-direct {v1, p0}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$1;-><init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    move-object v0, p1

    check-cast v0, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;->getHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;

    move-result-object v1

    invoke-virtual {v0}, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModePurchase;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object v0

    new-instance v2, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$2;

    invoke-direct {v2, p0, p2, p1}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$2;-><init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;)V

    new-instance v3, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;

    invoke-direct {v3, p0, p2, p1}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$3;-><init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;Lkotlin/jvm/functions/Function1;Lcom/adapty/ui/internal/store/Effect;)V

    invoke-interface {v1, v0, v2, v3}, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;->onPurchaseInitiated(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)V

    return-void

    :cond_0
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;

    if-eqz v0, :cond_1

    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->VERBOSE:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$4;

    invoke-direct {v1, p0}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$4;-><init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    check-cast p1, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$InitiateObserverModeRestore;->getRestoreHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;

    move-result-object p1

    new-instance v0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$5;

    invoke-direct {v0, p0, p2}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$5;-><init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;Lkotlin/jvm/functions/Function1;)V

    new-instance v1, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$6;

    invoke-direct {v1, p0, p2}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$6;-><init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;Lkotlin/jvm/functions/Function1;)V

    invoke-interface {p1, v0, v1}, Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;->onRestoreInitiated(Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)V

    return-void

    :cond_1
    instance-of p2, p1, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;

    if-eqz p2, :cond_2

    move-object p2, p1

    check-cast p2, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;

    invoke-virtual {p2}, Lcom/adapty/ui/internal/store/Effect$ObserverModeWarning;->getLevel()Lcom/adapty/utils/AdaptyLogLevel;

    move-result-object p2

    new-instance v0, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$7;

    invoke-direct {v0, p0, p1}, Lcom/adapty/ui/internal/store/ObserverModeEffectHandler$handle$7;-><init>(Lcom/adapty/ui/internal/store/ObserverModeEffectHandler;Lcom/adapty/ui/internal/store/Effect;)V

    invoke-static {p2, v0}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_2
    return-void
.end method
