.class public final Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->observerModeHandlerOrNull(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;)Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\'\u0010\t\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u000f\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\r\u00a8\u0006\u000e"
    }
    d2 = {
        "com/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1",
        "Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler;",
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
        "crossplatform_release"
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
.field final synthetic $currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

.field final synthetic $eventListener:Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V
    .locals 0

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->$eventListener:Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->$currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)V
    .locals 0

    invoke-static {p0, p1, p2, p3, p4}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->getRestoreHandler$lambda$0(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)V

    return-void
.end method

.method private static final getRestoreHandler$lambda$0(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)V
    .locals 1

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$eventListener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "$currentData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onStartRestore"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onFinishRestore"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p3, p4}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$registerObserverRestore(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreFinishCallback;)Ljava/lang/String;

    move-result-object p0

    new-instance p3, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object p2

    new-instance p4, Lkotlin/Pair;

    const-string v0, "view"

    invoke-direct {p4, v0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, Lkotlin/Pair;

    const-string v0, "event_id"

    invoke-direct {p2, v0, p0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {p4, p2}, [Lkotlin/Pair;

    move-result-object p0

    const-string p2, "flow_view_observer_did_initiate_restore"

    invoke-direct {p3, p2, p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p1, p3}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method


# virtual methods
.method public getRestoreHandler()Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$RestoreHandler;
    .locals 5

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->$eventListener:Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->$currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    new-instance v3, LX5;

    const/4 v4, 0x5

    invoke-direct {v3, v0, v1, v2, v4}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v3
.end method

.method public onPurchaseInitiated(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)V
    .locals 5

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onStartPurchase"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onFinishPurchase"

    invoke-static {p3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-static {v1, p2, p3}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$registerObserverPurchase(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseStartCallback;Lcom/adapty/ui/listeners/AdaptyUiObserverModeHandler$PurchaseFinishCallback;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->$eventListener:Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;

    new-instance v1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$observerModeHandlerOrNull$1;->$currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    const-string v4, "view"

    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    const-string v4, "event_id"

    invoke-direct {v2, v4, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v2, p2}, [Lkotlin/Pair;

    move-result-object p1

    const-string p2, "flow_view_observer_did_initiate_purchase"

    invoke-direct {v1, p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p3, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method
