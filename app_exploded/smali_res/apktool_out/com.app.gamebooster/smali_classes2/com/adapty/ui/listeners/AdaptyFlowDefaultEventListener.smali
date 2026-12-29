.class public Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/adapty/ui/listeners/AdaptyFlowEventListener;


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0006\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u000c\n\u0002\u0018\u0002\n\u0002\u0008\u0007\n\u0002\u0018\u0002\n\u0002\u0008\u0004\u0008\u0017\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003J5\u0010\u000c\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0008\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00062\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\rJ\u0017\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000fJ?\u0010\u0014\u001a\u00020\u000b2\u0008\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00062\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u0018\u0010\u0019J\u0017\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008\u001b\u0010\u001cJ\'\u0010\"\u001a\u00020!2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u001fH\u0016\u00a2\u0006\u0004\u0008\"\u0010#J+\u0010&\u001a\u00020\u000b2\u0008\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0008\u0010%\u001a\u0004\u0018\u00010$2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008&\u0010\'J\u001f\u0010(\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008(\u0010)J\u000f\u0010*\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008*\u0010\u0003J\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008+\u0010\u000fJ\u001f\u0010,\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008,\u0010-J\'\u0010.\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008.\u0010/J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00080\u0010-J\'\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u0002012\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00083\u00104J\u001f\u00105\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00085\u00106J\u001f\u00107\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00087\u00106J\u0017\u00108\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u00088\u0010\u000fJ\u001f\u0010;\u001a\u00020\u000b2\u0006\u0010:\u001a\u0002092\u0006\u0010\n\u001a\u00020\tH\u0016\u00a2\u0006\u0004\u0008;\u0010<\u00a8\u0006="
    }
    d2 = {
        "Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener;",
        "<init>",
        "()V",
        "",
        "name",
        "",
        "",
        "params",
        "Landroid/content/Context;",
        "context",
        "LTi2;",
        "onAnalyticEvent",
        "(Ljava/lang/String;Ljava/util/Map;Landroid/content/Context;)V",
        "onShowAppRate",
        "(Landroid/content/Context;)V",
        "permission",
        "customArgs",
        "Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;",
        "callback",
        "onShowRequestPermission",
        "(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V",
        "Lcom/adapty/ui/AdaptyUI$Action;",
        "action",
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
        "onFlowShown",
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


# static fields
.field public static final $stable:I


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic a(Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;LHU1;Landroid/app/Activity;Lcom/google/android/gms/tasks/Task;)V
    .locals 0

    invoke-static {p0, p1, p2, p3}, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;->onShowAppRate$lambda$3$lambda$2(Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;LJI1;Landroid/app/Activity;Lcom/google/android/gms/tasks/Task;)V

    return-void
.end method

.method private static final onShowAppRate$lambda$3$lambda$2(Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener;LJI1;Landroid/app/Activity;Lcom/google/android/gms/tasks/Task;)V
    .locals 1

    const-string v0, "$this_runCatching"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "$manager"

    invoke-static {p1, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "$activity"

    invoke-static {p2, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p0, "task"

    invoke-static {p3, p0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p3}, Lcom/google/android/gms/tasks/Task;->isSuccessful()Z

    move-result p0

    if-eqz p0, :cond_0

    :try_start_0
    invoke-virtual {p3}, Lcom/google/android/gms/tasks/Task;->getResult()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LII1;

    check-cast p1, LHU1;

    invoke-virtual {p1, p2, p0}, LHU1;->m(Landroid/app/Activity;LII1;)Lcom/google/android/gms/tasks/Task;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p0

    :goto_0
    invoke-static {p0}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p0

    if-eqz p0, :cond_0

    sget-object p1, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance p2, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener$onShowAppRate$1$1$2$1;

    invoke-direct {p2, p0}, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener$onShowAppRate$1$1$2$1;-><init>(Ljava/lang/Throwable;)V

    invoke-static {p1, p2}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public onActionPerformed(Lcom/adapty/ui/AdaptyUI$Action;Landroid/content/Context;)V
    .locals 3

    const-string v0, "action"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/adapty/ui/AdaptyUI$Action$Close;->INSTANCE:Lcom/adapty/ui/AdaptyUI$Action$Close;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p2}, Lcom/adapty/ui/internal/utils/UtilsKt;->getActivityOrNull(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Landroid/app/Activity;->onBackPressed()V

    return-void

    :cond_0
    instance-of v0, p1, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;

    if-eqz v0, :cond_2

    :try_start_0
    sget-object v0, Lcom/adapty/internal/di/Dependencies;->INSTANCE:Lcom/adapty/internal/di/Dependencies;

    const-class v1, Lcom/adapty/internal/data/cloud/BrowserLauncher;

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, v1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1, v2}, Lcom/adapty/internal/di/Dependencies;->resolve(Ljava/lang/String;LXD0;Lte0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/adapty/internal/data/cloud/BrowserLauncher;

    move-object v1, p1

    check-cast v1, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;

    invoke-virtual {v1}, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;->getUrl()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    const-string v2, "parse(action.url)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v2, p1

    check-cast v2, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;

    invoke-virtual {v2}, Lcom/adapty/ui/AdaptyUI$Action$OpenUrl;->getPresentation()Lcom/adapty/models/AdaptyWebPresentation;

    move-result-object v2

    invoke-virtual {v0, p2, v1, v2}, Lcom/adapty/internal/data/cloud/BrowserLauncher;->openUrl(Landroid/content/Context;Landroid/net/Uri;Lcom/adapty/models/AdaptyWebPresentation;)V

    sget-object p2, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p2

    invoke-static {p2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p2

    :goto_0
    invoke-static {p2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p2

    if-nez p2, :cond_1

    goto :goto_1

    :cond_1
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->ERROR:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener$onActionPerformed$2$1;

    invoke-direct {v1, p1, p2}, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener$onActionPerformed$2$1;-><init>(Lcom/adapty/ui/AdaptyUI$Action;Ljava/lang/Throwable;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :cond_2
    :goto_1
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

    const-string p1, "params"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onAwaitingPurchaseParams(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;)Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "onPurchaseParamsReceived"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Lcom/adapty/models/AdaptyPurchaseParameters;->Empty:Lcom/adapty/models/AdaptyPurchaseParameters;

    invoke-interface {p3, p1}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;->invoke(Lcom/adapty/models/AdaptyPurchaseParameters;)V

    sget-object p1, Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback;->IveBeenInvoked:Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PurchaseParamsCallback$IveBeenInvoked;

    return-object p1
.end method

.method public onBackPressed(Landroid/content/Context;)Z
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method

.method public onError(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onFinishWebPaymentNavigation(Lcom/adapty/models/AdaptyPaywallProduct;Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 0

    const-string p1, "context"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onFlowClosed()V
    .locals 0

    return-void
.end method

.method public onFlowShown(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onLoadingProductsFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)Z
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method public onProductSelected(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onPurchaseFailure(Lcom/adapty/errors/AdaptyError;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "product"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onPurchaseFinished(Lcom/adapty/models/AdaptyPurchaseResult;Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 1

    const-string v0, "purchaseResult"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "product"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onPurchaseStarted(Lcom/adapty/models/AdaptyPaywallProduct;Landroid/content/Context;)V
    .locals 1

    const-string v0, "product"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onRestoreFailure(Lcom/adapty/errors/AdaptyError;Landroid/content/Context;)V
    .locals 1

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onRestoreStarted(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onRestoreSuccess(Lcom/adapty/models/AdaptyProfile;Landroid/content/Context;)V
    .locals 1

    const-string v0, "profile"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onShowAppRate(Landroid/content/Context;)V
    .locals 4

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, Lcom/adapty/ui/internal/utils/UtilsKt;->getActivityOrNull(Landroid/content/Context;)Landroid/app/Activity;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    if-eqz v1, :cond_1

    move-object p1, v1

    :cond_1
    new-instance v1, LHU1;

    new-instance v2, LfC2;

    invoke-direct {v2, p1}, LfC2;-><init>(Landroid/content/Context;)V

    invoke-direct {v1, v2}, LHU1;-><init>(LfC2;)V

    invoke-virtual {v1}, LHU1;->n()Lcom/google/android/gms/tasks/Task;

    move-result-object p1

    new-instance v2, LX5;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v1, v0, v3}, LX5;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p1, v2}, Lcom/google/android/gms/tasks/Task;->addOnCompleteListener(Lcom/google/android/gms/tasks/OnCompleteListener;)Lcom/google/android/gms/tasks/Task;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    :goto_0
    invoke-static {p1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    sget-object v0, Lcom/adapty/utils/AdaptyLogLevel;->WARN:Lcom/adapty/utils/AdaptyLogLevel;

    new-instance v1, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener$onShowAppRate$2$1;

    invoke-direct {v1, p1}, Lcom/adapty/ui/listeners/AdaptyFlowDefaultEventListener$onShowAppRate$2$1;-><init>(Ljava/lang/Throwable;)V

    invoke-static {v0, v1}, Lcom/adapty/ui/internal/utils/UtilsKt;->log(Lcom/adapty/utils/AdaptyLogLevel;Lte0;)V

    :goto_1
    return-void
.end method

.method public onShowRequestPermission(Ljava/lang/String;Ljava/util/Map;Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;Landroid/content/Context;)V
    .locals 0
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

    const-string p1, "callback"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "context"

    invoke-static {p4, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    const/4 p2, 0x0

    invoke-interface {p3, p1, p2}, Lcom/adapty/ui/listeners/AdaptyFlowEventListener$PermissionCallback;->invoke(ZLjava/lang/String;)V

    return-void
.end method
