.class public final Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/internal/script/ActionHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt;->createActionHandler(Lcom/adapty/ui/internal/ui/FlowViewModel;Lkotlin/jvm/functions/Function1;LXB;I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $dispatch:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/jvm/functions/Function1;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onChangeFocus(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/store/Message$JSCallback$ChangeFocus;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onCloseAll()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    sget-object v1, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseAll;->INSTANCE:Lcom/adapty/ui/internal/store/Message$JSCallback$CloseAll;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onCloseScreen(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "navigatorId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "transitionId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/store/Message$JSCallback$CloseScreen;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onJsError(Ljava/lang/String;)V
    .locals 2

    const-string v0, "message"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSError;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/store/Message$JSError;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onMoveScroll(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "instanceId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "kind"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;

    invoke-direct {v1, p1, p2, p3}, Lcom/adapty/ui/internal/store/Message$JSCallback$MoveScroll;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onOpenScreen(Lcom/adapty/ui/internal/ui/NavigationEntry;)V
    .locals 2

    const-string v0, "navEntry"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenScreen;-><init>(Lcom/adapty/ui/internal/ui/NavigationEntry;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onOpenUrl(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;Ljava/lang/String;)V
    .locals 2

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl;-><init>(Lcom/adapty/ui/internal/store/Message$JSCallback$OpenUrl$Source;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onPurchaseProduct(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "productId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;

    invoke-direct {v1, p1, p2, p3}, Lcom/adapty/ui/internal/store/Message$JSCallback$PurchaseProduct;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onRestorePurchases(Ljava/lang/String;)V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/store/Message$JSCallback$RestorePurchases;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onSelectProduct(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "productId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SelectProduct;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onSendAnalyticsEvent(Ljava/lang/String;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "+",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "name"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "params"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendAnalyticsEvent;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onSendEvents(Ljava/lang/String;Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "eventIds"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/internal/store/Message$JSCallback$SendEvents;-><init>(Ljava/lang/String;Ljava/util/List;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onSetTimer(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V
    .locals 2

    const-string v0, "timerId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;

    invoke-direct {v1, p1, p2, p3, p4}, Lcom/adapty/ui/internal/store/Message$JSCallback$SetTimer;-><init>(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onShowAlertDialog(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog$AlertAction;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "actions"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;

    invoke-direct {v1, p1, p2, p3, p4}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAlertDialog;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onShowAppRate()V
    .locals 2

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    sget-object v1, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAppRate;->INSTANCE:Lcom/adapty/ui/internal/store/Message$JSCallback$ShowAppRate;

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onShowRequestPermission(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;

    invoke-direct {v1, p1, p2, p3}, Lcom/adapty/ui/internal/store/Message$JSCallback$ShowRequestPermission;-><init>(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onUserCustomAction(Ljava/lang/String;)V
    .locals 2

    const-string v0, "userCustomId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;

    invoke-direct {v1, p1}, Lcom/adapty/ui/internal/store/Message$JSCallback$CustomAction;-><init>(Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public onWebPurchaseProduct(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    const-string v0, "productId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/adapty/ui/internal/ui/AdaptyFlowInternalKt$createActionHandler$actionHandler$1$1;->$dispatch:Lkotlin/jvm/functions/Function1;

    new-instance v1, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;

    invoke-direct {v1, p1, p2, p3, p4}, Lcom/adapty/ui/internal/store/Message$JSCallback$WebPurchaseProduct;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method
