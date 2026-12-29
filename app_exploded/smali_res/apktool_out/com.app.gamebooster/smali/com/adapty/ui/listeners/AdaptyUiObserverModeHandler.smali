.class public interface abstract Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;,
        Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;,
        Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;,
        Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;,
        Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;,
        Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$DefaultImpls;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008\u0008f\u0018\u00002\u00020\u0001:\u0005\u000e\u000f\u0010\u0011\u0012J\'\u0010\t\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H&\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0011\u0010\u000c\u001a\u0004\u0018\u00010\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u0013"
    }
    d2 = {
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
        "",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "product",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;",
        "onStartPurchase",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;",
        "onFinishPurchase",
        "LTi2;",
        "onPurchaseInitiated",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)V",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;",
        "getRestoreHandler",
        "()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;",
        "PurchaseFinishCallback",
        "PurchaseStartCallback",
        "RestoreFinishCallback",
        "RestoreHandler",
        "RestoreStartCallback",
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
.method public abstract getRestoreHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;
.end method

.method public abstract onPurchaseInitiated(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)V
.end method
