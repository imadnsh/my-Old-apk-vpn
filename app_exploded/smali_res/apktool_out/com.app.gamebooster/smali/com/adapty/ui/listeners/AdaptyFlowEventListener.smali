.class public interface abstract Lcom/adapty/ui/listeners/AdaptyFlowEventListener;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;,
        Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000e\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0006\u0008f\u0018\u00002\u00020\u0001:\u0002;<J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH&\u00a2\u0006\u0004\u0008\u0011\u0010\u0012J+\u0010\u0015\u001a\u00020\u00062\u0008\u0010\r\u001a\u0004\u0018\u00010\u000c2\u0008\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0015\u0010\u0016J\u001f\u0010\u0017\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\'\u0010\u001f\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010!\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008!\u0010\u001eJ\'\u0010$\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\"2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008$\u0010%J\u001f\u0010&\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010(\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008(\u0010\'J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008)\u0010\u001cJ\u001f\u0010,\u001a\u00020\u00062\u0006\u0010+\u001a\u00020*2\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u0008,\u0010-J5\u00102\u001a\u00020\u00062\u0006\u0010/\u001a\u00020.2\u0014\u00101\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u00010\u0001002\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u00082\u00103J\u0017\u00104\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u00084\u0010\u001cJ?\u00109\u001a\u00020\u00062\u0008\u00105\u001a\u0004\u0018\u00010.2\u0014\u00106\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020.\u0018\u0001002\u0006\u00108\u001a\u0002072\u0006\u0010\u0005\u001a\u00020\u0004H&\u00a2\u0006\u0004\u00089\u0010:\u00a8\u0006="
    }
    d2 = {
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "",
        "Lcom/adapty/ui/AdaptyUI$Action;",
        "action",
        "Landroid/content/Context;",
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
        "PermissionCallback",
        "PurchaseParamsCallback",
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


# virtual methods
.method public abstract onActionPerformed(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V
.end method

.method public abstract onAnalyticEvent(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V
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
.end method

.method public abstract onAwaitingPurchaseParams(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;
.end method

.method public abstract onBackPressed(Landroid/content/Context;)Z
.end method

.method public abstract onError(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
.end method

.method public abstract onFinishWebPaymentNavigation(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
.end method

.method public abstract onFlowClosed()V
.end method

.method public abstract onFlowShown(Landroid/content/Context;)V
.end method

.method public abstract onLoadingProductsFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z
.end method

.method public abstract onProductSelected(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
.end method

.method public abstract onPurchaseFailure(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
.end method

.method public abstract onPurchaseFinished(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
.end method

.method public abstract onPurchaseStarted(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
.end method

.method public abstract onRestoreFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
.end method

.method public abstract onRestoreStarted(Landroid/content/Context;)V
.end method

.method public abstract onRestoreSuccess(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V
.end method

.method public abstract onShowAppRate(Landroid/content/Context;)V
.end method

.method public abstract onShowRequestPermission(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V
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
.end method
