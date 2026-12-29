.class public final Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/listeners/AdaptyFlowEventListener;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008\u0000\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u000c\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\u00082\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0010J\'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u0013H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J+\u0010\u001a\u001a\u00020\u000b2\u0008\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0008\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ\u001f\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008 \u0010!J\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\'\u0010$\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008$\u0010%J\u001f\u0010&\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008&\u0010#J\'\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\'2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008)\u0010*J\u001f\u0010+\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u001f\u0010-\u001a\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008-\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008.\u0010!J\u001f\u00101\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/2\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u00081\u00102J5\u00108\u001a\u00020\u000b2\u0006\u00104\u001a\u0002032\u0014\u00107\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0006\u0012\u0004\u0018\u000106052\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u00088\u00109J\u0017\u0010:\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008:\u0010!J?\u0010?\u001a\u00020\u000b2\u0008\u0010;\u001a\u0004\u0018\u0001032\u0014\u0010<\u001a\u0010\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u000203\u0018\u0001052\u0006\u0010>\u001a\u00020=2\u0006\u0010\n\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008?\u0010@R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0002\u0010AR\u001a\u0010\u0005\u001a\u0008\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010BR\u0011\u0010\n\u001a\u00020\u00048F\u00a2\u0006\u0006\u001a\u0004\u0008C\u0010D\u00a8\u0006E"
    }
    d2 = {
        "Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "delegate",
        "Lkotlin/Function0;",
        "Landroid/content/Context;",
        "contextProvider",
        "<init>",
        "(Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lte0;)V",
        "Lcom/adapty/ui/AdaptyUI$Action;",
        "action",
        "context",
        "LTi2;",
        "onActionPerformed",
        "(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V",
        "",
        "onBackPressed",
        "(Landroid/content/Context;)Z",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "product",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;",
        "onPurchaseParamsReceived",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;",
        "onAwaitingPurchaseParams",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;",
        "Lcom/adapty/errors/AdaptyError;",
        "error",
        "onFinishWebPaymentNavigation",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V",
        "onLoadingProductsFailure",
        "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z",
        "onFlowClosed",
        "()V",
        "onFlowShown",
        "(Landroid/content/Context;)V",
        "onProductSelected",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V",
        "onPurchaseFailure",
        "(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V",
        "onPurchaseStarted",
        "Lcom/adapty/models/AdaptyPurchaseResult;",
        "purchaseResult",
        "onPurchaseFinished",
        "(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V",
        "onError",
        "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V",
        "onRestoreFailure",
        "onRestoreStarted",
        "Lcom/adapty/models/AdaptyProfile;",
        "profile",
        "onRestoreSuccess",
        "(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V",
        "",
        "name",
        "",
        "",
        "params",
        "onAnalyticEvent",
        "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V",
        "onShowAppRate",
        "permission",
        "customArgs",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;",
        "callback",
        "onShowRequestPermission",
        "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "Lte0;",
        "getContext",
        "()Landroid/content/Context;",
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
.field private final contextProvider:Lte0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lte0;"
        }
    .end annotation
.end field

.field private final delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;


# direct methods
.method public constructor <init>(Lcom/adapty/ui/listeners/AdaptyFlowEventListener;Lte0;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
            "Lte0;",
            ")V"
        }
    .end annotation

    const-string v0, "delegate"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "contextProvider"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iput-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    return-void
.end method


# virtual methods
.method public final getContext()Landroid/content/Context;
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    return-object v0
.end method

.method public onActionPerformed(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V
    .locals 1

    const-string v0, "action"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onActionPerformed(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V

    return-void
.end method

.method public onAnalyticEvent(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "params"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p3, p1, p2, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onAnalyticEvent(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V

    return-void
.end method

.method public onAwaitingPurchaseParams(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "onPurchaseParamsReceived"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p2, p1, v0, p3}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onAwaitingPurchaseParams(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;

    move-result-object p1

    return-object p1
.end method

.method public onBackPressed(Landroid/content/Context;)Z
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onBackPressed(Landroid/content/Context;)Z

    move-result p1

    return p1
.end method

.method public onError(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onError(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V

    return-void
.end method

.method public onFinishWebPaymentNavigation(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p3, p1, p2, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onFinishWebPaymentNavigation(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V

    return-void
.end method

.method public onFlowClosed()V
    .locals 1

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    invoke-interface {v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onFlowClosed()V

    return-void
.end method

.method public onFlowShown(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onFlowShown(Landroid/content/Context;)V

    return-void
.end method

.method public onLoadingProductsFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onLoadingProductsFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z

    move-result p1

    return p1
.end method

.method public onProductSelected(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onProductSelected(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V

    return-void
.end method

.method public onPurchaseFailure(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "product"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p3, p1, p2, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onPurchaseFailure(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V

    return-void
.end method

.method public onPurchaseFinished(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 1

    const-string v0, "purchaseResult"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "product"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p3, p1, p2, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onPurchaseFinished(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V

    return-void
.end method

.method public onPurchaseStarted(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onPurchaseStarted(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V

    return-void
.end method

.method public onRestoreFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onRestoreFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V

    return-void
.end method

.method public onRestoreStarted(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onRestoreStarted(Landroid/content/Context;)V

    return-void
.end method

.method public onRestoreSuccess(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V
    .locals 1

    const-string v0, "profile"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p2, p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onRestoreSuccess(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V

    return-void
.end method

.method public onShowAppRate(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p1, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onShowAppRate(Landroid/content/Context;)V

    return-void
.end method

.method public onShowRequestPermission(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;",
            "Landroid/content/Context;",
            ")V"
        }
    .end annotation

    const-string v0, "callback"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p4, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->delegate:Lcom/adapty/ui/listeners/AdaptyFlowEventListener;

    iget-object v0, p0, Lcom/adapty/ui/internal/listeners/ContextAwareEventListener;->contextProvider:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-interface {p4, p1, p2, p3, v0}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener;->onShowRequestPermission(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V

    return-void
.end method
