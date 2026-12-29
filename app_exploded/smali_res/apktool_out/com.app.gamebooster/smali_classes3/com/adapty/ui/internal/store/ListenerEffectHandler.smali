.class public final Lcom/adapty/ui/internal/store/ListenerEffectHandler;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/store/EffectHandler;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0005\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J+\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0008\u001a\u00020\u00072\u0012\u0010\u000c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eR\u001c\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u000f\u00a8\u0006\u0010"
    }
    d2 = {
        "Lcom/adapty/ui/internal/store/ListenerEffectHandler;",
        "Lcom/adapty/ui/internal/store/EffectHandler;",
        "Lkotlin/Function0;",
        "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;",
        "listenerProvider",
        "<init>",
        "(Lte0;)V",
        "Lcom/adapty/ui/internal/store/Effect;",
        "effect",
        "Lkotlin/Function1;",
        "Lcom/adapty/ui/internal/store/Message;",
        "LTi2;",
        "dispatch",
        "handle",
        "(Lcom/adapty/ui/internal/store/Effect;Lkotlin/jvm/functions/Function1;)V",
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
.field private final listenerProvider:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "listenerProvider"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    return-void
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

    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;

    if-eqz v0, :cond_1

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_0

    goto/16 :goto_0

    :cond_0
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ActionPerformed;->getAction()Lcom/adapty/ui/AdaptyUI$Action;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onActionPerformed(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V

    return-void

    :cond_1
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;

    if-eqz v0, :cond_3

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_2

    goto/16 :goto_0

    :cond_2
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ProductSelected;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onProductSelected(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V

    return-void

    :cond_3
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseStarted;

    if-eqz v0, :cond_5

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_4

    goto/16 :goto_0

    :cond_4
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseStarted;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseStarted;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onPurchaseStarted(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V

    return-void

    :cond_5
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFinished;

    if-eqz v0, :cond_7

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_6

    goto/16 :goto_0

    :cond_6
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFinished;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFinished;->getResult()Lcom/adapty/models/AdaptyPurchaseResult;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFinished;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p2, v0, p1, v1}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onPurchaseFinished(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V

    return-void

    :cond_7
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFailed;

    if-eqz v0, :cond_9

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_8

    goto/16 :goto_0

    :cond_8
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFailed;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFailed;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$PurchaseFailed;->getProduct()Lcom/adapty/models/AdaptyPaywallProduct;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p2, v0, p1, v1}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onPurchaseFailure(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V

    return-void

    :cond_9
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreStarted;

    if-eqz v0, :cond_b

    iget-object p1, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p1, :cond_a

    goto/16 :goto_0

    :cond_a
    invoke-virtual {p1}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onRestoreStarted(Landroid/content/Context;)V

    return-void

    :cond_b
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreSucceeded;

    if-eqz v0, :cond_d

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_c

    goto/16 :goto_0

    :cond_c
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreSucceeded;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreSucceeded;->getProfile()Lcom/adapty/models/AdaptyProfile;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onRestoreSuccess(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V

    return-void

    :cond_d
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreFailed;

    if-eqz v0, :cond_f

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_e

    goto/16 :goto_0

    :cond_e
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreFailed;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$RestoreFailed;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onRestoreFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V

    return-void

    :cond_f
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowShown;

    if-eqz v0, :cond_11

    iget-object p1, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p1, :cond_10

    goto/16 :goto_0

    :cond_10
    invoke-virtual {p1}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onFlowShown(Landroid/content/Context;)V

    return-void

    :cond_11
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$FlowClosed;

    if-eqz v0, :cond_12

    iget-object p1, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-eqz p1, :cond_1a

    invoke-virtual {p1}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onFlowClosed()V

    return-void

    :cond_12
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;

    if-eqz v0, :cond_14

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_13

    goto :goto_0

    :cond_13
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$OnError;->getError()Lcom/adapty/errors/AdaptyError;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p2, p1, v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onError(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V

    return-void

    :cond_14
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$AnalyticEvent;

    if-eqz v0, :cond_16

    iget-object p2, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p2, :cond_15

    goto :goto_0

    :cond_15
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$AnalyticEvent;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$AnalyticEvent;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$AnalyticEvent;->getParams()Ljava/util/Map;

    move-result-object p1

    invoke-virtual {p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {p2, v0, p1, v1}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onAnalyticEvent(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V

    return-void

    :cond_16
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowAppRate;

    if-eqz v0, :cond_18

    iget-object p1, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {p1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez p1, :cond_17

    goto :goto_0

    :cond_17
    invoke-virtual {p1}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {p1, p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onShowAppRate(Landroid/content/Context;)V

    return-void

    :cond_18
    instance-of v0, p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;

    if-eqz v0, :cond_1a

    iget-object v0, p0, Lcom/adapty/ui/internal/store/ListenerEffectHandler;->listenerProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;

    if-nez v0, :cond_19

    goto :goto_0

    :cond_19
    check-cast p1, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;->getCallbackId()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;->getPermission()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, Lcom/adapty/ui/internal/store/Effect$NotifyListener$ShowRequestPermission;->getCustomArgs()Ljava/util/Map;

    move-result-object p1

    new-instance v3, Lcom/adapty/ui/internal/store/ListenerEffectHandler$handle$callback$1;

    invoke-direct {v3, v1, p2, v2, p1}, Lcom/adapty/ui/internal/store/ListenerEffectHandler$handle$callback$1;-><init>(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ljava/lang/String;Ljava/util/Map;)V

    invoke-virtual {v0}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->getContext()Landroid/content/Context;

    move-result-object p2

    invoke-virtual {v0, v2, p1, v3, p2}, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->onShowRequestPermission(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V

    :cond_1a
    :goto_0
    return-void
.end method
