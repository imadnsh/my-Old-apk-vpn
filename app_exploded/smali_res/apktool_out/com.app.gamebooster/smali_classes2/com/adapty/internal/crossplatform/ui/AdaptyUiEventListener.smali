.class public abstract Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;
.super Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener$Companion;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\n\u0002\u0018\u0002\n\u0002\u0008\t\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008 \u0018\u0000 =2\u00020\u0001:\u0001=B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u000cJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0012\u0010\u0013J\'\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0016\u0010\u0017J\u001f\u0010\u0018\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0013J\'\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u001f\u0010 J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008!\u0010 J\u0017\u0010\"\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\"\u0010#J\u001f\u0010&\u001a\u00020\n2\u0006\u0010%\u001a\u00020$2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u000f\u0010(\u001a\u00020\nH\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008*\u0010#J+\u0010+\u001a\u00020\n2\u0008\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0008\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008+\u0010,J\u0017\u0010-\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008-\u0010#J5\u00103\u001a\u00020\n2\u0006\u0010/\u001a\u00020.2\u0014\u00102\u001a\u0010\u0012\u0004\u0012\u00020.\u0012\u0006\u0012\u0004\u0018\u000101002\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u00083\u00104J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u000205H&\u00a2\u0006\u0004\u00087\u00108R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u00109R\u0014\u0010;\u001a\u00020:8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008;\u0010<\u00a8\u0006>"
    }
    d2 = {
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;",
        "Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;",
        "Lcom/adapty/internal/crossplatform/ui/FlowUiData;",
        "currentData",
        "<init>",
        "(Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V",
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
        "onProductSelected",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V",
        "Lcom/adapty/errors/AdaptyError;",
        "error",
        "onPurchaseFailure",
        "(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V",
        "onPurchaseStarted",
        "Lcom/adapty/models/AdaptyPurchaseResult;",
        "purchaseResult",
        "onPurchaseFinished",
        "(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V",
        "onLoadingProductsFailure",
        "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z",
        "onError",
        "(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V",
        "onRestoreFailure",
        "onRestoreStarted",
        "(Landroid/content/Context;)V",
        "Lcom/adapty/models/AdaptyProfile;",
        "profile",
        "onRestoreSuccess",
        "(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V",
        "onFlowClosed",
        "()V",
        "onFlowShown",
        "onFinishWebPaymentNavigation",
        "(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V",
        "onShowAppRate",
        "",
        "name",
        "",
        "",
        "params",
        "onAnalyticEvent",
        "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V",
        "Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;",
        "event",
        "onEvent",
        "(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V",
        "Lcom/adapty/internal/crossplatform/ui/FlowUiData;",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "retryCounter",
        "Ljava/util/concurrent/atomic/AtomicInteger;",
        "Companion",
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


# static fields
.field public static final ACTION:Ljava/lang/String; = "action"

.field public static final ACTION_ID:Ljava/lang/String; = "action_id"

.field public static final CUSTOM_ARGS:Ljava/lang/String; = "custom_args"

.field public static final Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener$Companion;

.field public static final ERROR:Ljava/lang/String; = "error"

.field public static final EVENT:Ljava/lang/String; = "event"

.field public static final EVENT_ID:Ljava/lang/String; = "event_id"

.field public static final FLOW_VIEW_DID_APPEAR:Ljava/lang/String; = "flow_view_did_appear"

.field public static final FLOW_VIEW_DID_ASK_PERMISSION:Ljava/lang/String; = "flow_view_did_ask_permission"

.field public static final FLOW_VIEW_DID_DISAPPEAR:Ljava/lang/String; = "flow_view_did_disappear"

.field public static final FLOW_VIEW_DID_FAIL_LOADING_PRODUCTS:Ljava/lang/String; = "flow_view_did_fail_loading_products"

.field public static final FLOW_VIEW_DID_FAIL_PURCHASE:Ljava/lang/String; = "flow_view_did_fail_purchase"

.field public static final FLOW_VIEW_DID_FAIL_RESTORE:Ljava/lang/String; = "flow_view_did_fail_restore"

.field public static final FLOW_VIEW_DID_FINISH_PURCHASE:Ljava/lang/String; = "flow_view_did_finish_purchase"

.field public static final FLOW_VIEW_DID_FINISH_RESTORE:Ljava/lang/String; = "flow_view_did_finish_restore"

.field public static final FLOW_VIEW_DID_FINISH_WEB_PAYMENT_NAVIGATION:Ljava/lang/String; = "flow_view_did_finish_web_payment_navigation"

.field public static final FLOW_VIEW_DID_PERFORM_ACTION:Ljava/lang/String; = "flow_view_did_perform_action"

.field public static final FLOW_VIEW_DID_RECEIVE_ANALYTIC_EVENT:Ljava/lang/String; = "flow_view_did_receive_analytic_event"

.field public static final FLOW_VIEW_DID_RECEIVE_ERROR:Ljava/lang/String; = "flow_view_did_receive_error"

.field public static final FLOW_VIEW_DID_REQUEST_APP_REVIEW:Ljava/lang/String; = "flow_view_did_request_app_review"

.field public static final FLOW_VIEW_DID_SELECT_PRODUCT:Ljava/lang/String; = "flow_view_did_select_product"

.field public static final FLOW_VIEW_DID_START_PURCHASE:Ljava/lang/String; = "flow_view_did_start_purchase"

.field public static final FLOW_VIEW_DID_START_RESTORE:Ljava/lang/String; = "flow_view_did_start_restore"

.field public static final FLOW_VIEW_OBSERVER_DID_INITIATE_PURCHASE:Ljava/lang/String; = "flow_view_observer_did_initiate_purchase"

.field public static final FLOW_VIEW_OBSERVER_DID_INITIATE_RESTORE:Ljava/lang/String; = "flow_view_observer_did_initiate_restore"

.field public static final META:Ljava/lang/String; = "meta"

.field public static final NAME:Ljava/lang/String; = "name"

.field public static final PARAMS:Ljava/lang/String; = "params"

.field public static final PERMISSION:Ljava/lang/String; = "permission"

.field public static final PRODUCT:Ljava/lang/String; = "product"

.field public static final PRODUCT_ID:Ljava/lang/String; = "product_id"

.field public static final PROFILE:Ljava/lang/String; = "profile"

.field public static final PURCHASE_RESULT:Ljava/lang/String; = "purchased_result"

.field public static final VIEW:Ljava/lang/String; = "view"


# instance fields
.field private final currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

.field private final retryCounter:Ljava/util/concurrent/atomic/AtomicInteger;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener$Companion;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->Companion:Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener$Companion;

    return-void
.end method

.method public constructor <init>(Lcom/adapty/internal/crossplatform/ui/FlowUiData;)V
    .locals 1

    const-string v0, "currentData"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->retryCounter:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method


# virtual methods
.method public onActionPerformed(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V
    .locals 4

    const-string v0, "action"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "view"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1}, [Lkotlin/Pair;

    move-result-object p1

    const-string v0, "flow_view_did_perform_action"

    invoke-direct {p2, v0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onAnalyticEvent(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V
    .locals 5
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

    const-string v1, "params"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "context"

    invoke-static {p3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p3, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    const-string v4, "view"

    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, Lkotlin/Pair;

    invoke-direct {p1, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v2, p1}, [Lkotlin/Pair;

    move-result-object p1

    const-string p2, "flow_view_did_receive_analytic_event"

    invoke-direct {p3, p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p3}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onBackPressed(Landroid/content/Context;)Z
    .locals 4

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "view"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const-string v0, "type"

    const-string v2, "system_back"

    invoke-static {v0, v2}, LLz;->p(Ljava/lang/String;Ljava/lang/String;)Ljava/util/Map;

    move-result-object v0

    new-instance v2, Lkotlin/Pair;

    const-string v3, "action"

    invoke-direct {v2, v3, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1, v2}, [Lkotlin/Pair;

    move-result-object v0

    const-string v1, "flow_view_did_perform_action"

    invoke-direct {p1, v1, v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    const/4 p1, 0x1

    return p1
.end method

.method public onError(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "view"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1}, [Lkotlin/Pair;

    move-result-object p1

    const-string v0, "flow_view_did_receive_error"

    invoke-direct {p2, v0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public abstract onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V
.end method

.method public onFinishWebPaymentNavigation(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {p3}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object p3

    new-instance v0, Lkotlin/Pair;

    const-string v1, "view"

    invoke-direct {v0, v1, p3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 p3, 0x0

    if-eqz p1, :cond_0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "product"

    invoke-direct {v1, v2, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    move-object v1, p3

    :goto_0
    if-eqz p2, :cond_1

    new-instance p3, Lkotlin/Pair;

    const-string p1, "error"

    invoke-direct {p3, p1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_1
    filled-new-array {v0, v1, p3}, [Lkotlin/Pair;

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

    const-string p3, "flow_view_did_finish_web_payment_navigation"

    invoke-direct {p2, p3, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onFlowClosed()V
    .locals 4

    new-instance v0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "view"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2}, [Lkotlin/Pair;

    move-result-object v1

    const-string v2, "flow_view_did_disappear"

    invoke-direct {v0, v2, v1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onFlowShown(Landroid/content/Context;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "view"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lkotlin/Pair;

    move-result-object v0

    const-string v1, "flow_view_did_appear"

    invoke-direct {p1, v1, v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onLoadingProductsFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "view"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1}, [Lkotlin/Pair;

    move-result-object p1

    const-string v0, "flow_view_did_fail_loading_products"

    invoke-direct {p2, v0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    iget-object p1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->retryCounter:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I

    move-result p1

    const/4 p2, 0x3

    if-gt p1, p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public onProductSelected(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 3

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p2, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {p2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object p2

    new-instance v0, Lkotlin/Pair;

    const-string v1, "view"

    invoke-direct {v0, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct;->getSubscriptionDetails()Lcom/adapty/models/AdaptyProductSubscriptionDetails;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lcom/adapty/models/AdaptyProductSubscriptionDetails;->getBasePlanId()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct;->getVendorProductId()Ljava/lang/String;

    move-result-object v1

    const-string v2, ":"

    invoke-static {p2, v2, v1}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_1

    :cond_0
    invoke-virtual {p1}, Lcom/adapty/models/AdaptyPaywallProduct;->getVendorProductId()Ljava/lang/String;

    move-result-object p2

    :cond_1
    new-instance p1, Lkotlin/Pair;

    const-string v1, "product_id"

    invoke-direct {p1, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v0, p1}, [Lkotlin/Pair;

    move-result-object p1

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    const-string v0, "flow_view_did_select_product"

    invoke-direct {p2, v0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onPurchaseFailure(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 5

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "product"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "context"

    invoke-static {p3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p3, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v2, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v2}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v2

    new-instance v3, Lkotlin/Pair;

    const-string v4, "view"

    invoke-direct {v3, v4, v2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, v1, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, Lkotlin/Pair;

    invoke-direct {p2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v3, v2, p2}, [Lkotlin/Pair;

    move-result-object p1

    const-string p2, "flow_view_did_fail_purchase"

    invoke-direct {p3, p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p3}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onPurchaseFinished(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 4

    const-string v0, "purchaseResult"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "product"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    invoke-static {p3, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p3, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "view"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p2}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, Lkotlin/Pair;

    const-string v0, "purchased_result"

    invoke-direct {p2, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1, p2}, [Lkotlin/Pair;

    move-result-object p1

    const-string p2, "flow_view_did_finish_purchase"

    invoke-direct {p3, p2, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p3}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onPurchaseStarted(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 4

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "view"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1}, [Lkotlin/Pair;

    move-result-object p1

    const-string v0, "flow_view_did_start_purchase"

    invoke-direct {p2, v0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onRestoreFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "view"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1}, [Lkotlin/Pair;

    move-result-object p1

    const-string v0, "flow_view_did_fail_restore"

    invoke-direct {p2, v0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onRestoreStarted(Landroid/content/Context;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "view"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lkotlin/Pair;

    move-result-object v0

    const-string v1, "flow_view_did_start_restore"

    invoke-direct {p1, v1, v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onRestoreSuccess(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V
    .locals 4

    const-string v0, "profile"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "context"

    invoke-static {p2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p2, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v1, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v1}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v1

    new-instance v2, Lkotlin/Pair;

    const-string v3, "view"

    invoke-direct {v2, v3, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, v0, p1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1}, [Lkotlin/Pair;

    move-result-object p1

    const-string v0, "flow_view_did_finish_restore"

    invoke-direct {p2, v0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p2}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method

.method public onShowAppRate(Landroid/content/Context;)V
    .locals 3

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p1, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;

    iget-object v0, p0, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->currentData:Lcom/adapty/internal/crossplatform/ui/FlowUiData;

    invoke-virtual {v0}, Lcom/adapty/internal/crossplatform/ui/FlowUiData;->getView()Lcom/adapty/internal/crossplatform/ui/AdaptyUiFlowView;

    move-result-object v0

    new-instance v1, Lkotlin/Pair;

    const-string v2, "view"

    invoke-direct {v1, v2, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v1}, [Lkotlin/Pair;

    move-result-object v0

    const-string v1, "flow_view_did_request_app_review"

    invoke-direct {p1, v1, v0}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;-><init>(Ljava/lang/String;[Lkotlin/Pair;)V

    invoke-virtual {p0, p1}, Lcom/adapty/internal/crossplatform/ui/AdaptyUiEventListener;->onEvent(Lcom/adapty/internal/crossplatform/ui/AdaptyUiEvent;)V

    return-void
.end method
