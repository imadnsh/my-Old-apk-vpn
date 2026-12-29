.class public final Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;
.super Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->newFlowEventListener(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;)Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000E\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008J\'\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016\u00a2\u0006\u0004\u0008\u0010\u0010\u0011J?\u0010\u0018\u001a\u00020\u00042\u0008\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0014\u0010\u0015\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019\u00a8\u0006\u001a"
    }
    d2 = {
        "com/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;",
        "event",
        "LTi2;",
        "onEvent",
        "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V",
        "onFlowClosed",
        "()V",
        "Lcom/adapty/models/AdaptyPaywallProduct;",
        "product",
        "Landroid/content/Context;",
        "context",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;",
        "onPurchaseParamsReceived",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;",
        "onAwaitingPurchaseParams",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;",
        "",
        "permission",
        "",
        "customArgs",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;",
        "callback",
        "onShowRequestPermission",
        "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V",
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

.field final synthetic $platformViewOnEvent:Lkotlin/Pair;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "LHe0;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/crossplatform/ui/FlowUiData;Lkotlin/Pair;Lcom/adapty/internal/crossplatform/ui/FlowUiManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/crossplatform/ui/FlowUiData;",
            "Lkotlin/Pair<",
            "Ljava/lang/String;",
            "+",
            "LHe0;",
            ">;",
            "Lcom/adapty/internal/crossplatform/ui/FlowUiManager;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->$currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    iput-object p2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->$platformViewOnEvent:Lkotlin/Pair;

    iput-object p3, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-direct {p0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;-><init>(Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V

    return-void
.end method


# virtual methods
.method public onAwaitingPurchaseParams(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p2, "onPurchaseParamsReceived"

    invoke-static {p3, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct;->getPayloadData$adapty_release()Lcom/adapty/models/AdaptyPaywallProduct$Payload;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct$Payload;->getAdaptyProductId()Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->$currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getProductPurchaseParams()Ljava/util/Map;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-interface {p2, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/adapty/models/AdaptyPurchaseParameters;

    if-nez p1, :cond_1

    :cond_0
    sget-object p1, Lcom/adapty/models/AdaptyPurchaseParameters;->Empty:Lcom/adapty/models/AdaptyPurchaseParameters;

    :cond_1
    invoke-interface {p3, p1}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;->invoke(Lcom/adapty/models/AdaptyPurchaseParameters;)V

    sget-object p1, Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;->IveBeenInvoked:Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;

    return-object p1
.end method

.method public onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V
    .locals 4

    const-string v0, "event"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->$platformViewOnEvent:Lkotlin/Pair;

    if-eqz v0, :cond_0

    iget-object v1, v0, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    iget-object v0, v0, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v0, LHe0;

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;->getId()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-static {v3}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$getSerializationHelper$p(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;)Lcom/adapty/internal/crossplatform/SerializationHelper;

    move-result-object v3

    invoke-virtual {p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;->getData()Ljava/util/Map;

    move-result-object p1

    invoke-virtual {v3, p1}, Lcom/adapty/internal/crossplatform/SerializationHelper;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v3, "serializationHelper.toJson(event.data)"

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v0, v1, v2, p1}, LHe0;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    :cond_0
    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->getUiEventsObserver()Lkotlin/jvm/functions/Function1;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public onFlowClosed()V
    .locals 2

    invoke-super {p0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onFlowClosed()V

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->$currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;->getId()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$invokePendingDismissCallbacks(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Ljava/lang/String;)V

    return-void
.end method

.method public onShowRequestPermission(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V
    .locals 2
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

    iget-object p4, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->this$0:Lcom/adapty/internal/crossplatform/ui/FlowUiManager;

    invoke-static {p4, p3}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager;->access$registerPermissionRequest(Lcom/adapty/internal/crossplatform/ui/FlowUiManager;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;)Ljava/lang/String;

    move-result-object p3

    iget-object p4, p0, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->$currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {p4}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object p4

    new-instance v0, Lkotlin/Pair;

    const-string v1, "view"

    invoke-direct {v0, v1, p4}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p4, Lkotlin/Pair;

    const-string v1, "event_id"

    invoke-direct {p4, v1, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    if-nez p1, :cond_0

    const-string p1, ""

    :cond_0
    new-instance p3, Lkotlin/Pair;

    const-string v1, "permission"

    invoke-direct {p3, v1, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    if-eqz p2, :cond_1

    new-instance p1, Lkotlin/Pair;

    const-string v1, "custom_args"

    invoke-direct {p1, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    filled-new-array {v0, p4, p3, p1}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, Lli;->u0([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    const/4 p2, 0x0

    new-array p2, p2, [Lkotlin/Pair;

    invoke-interface {p1, p2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lkotlin/Pair;

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    array-length p3, p1

    invoke-static {p1, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lkotlin/Pair;

    const-string p3, "flow_view_did_ask_permission"

    invoke-direct {p2, p3, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiManager$newFlowEventListener$1;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method
