.class public final Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/android/billingclient/api/BillingClientStateListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/cloud/StoreManager;->startConnectionSync(Lcom/android/billingclient/api/BillingClient;LyF;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0008\u00a8\u0006\t"
    }
    d2 = {
        "com/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1",
        "Lcom/android/billingclient/api/BillingClientStateListener;",
        "Lcom/android/billingclient/api/BillingResult;",
        "billingResult",
        "LTi2;",
        "onBillingSetupFinished",
        "(Lcom/android/billingclient/api/BillingResult;)V",
        "onBillingServiceDisconnected",
        "()V",
        "adapty_release"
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
.field final synthetic $continuation:Llu;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Llu;"
        }
    .end annotation
.end field

.field final synthetic this$0:Lcom/adapty/internal/data/cloud/StoreManager;


# direct methods
.method public constructor <init>(Llu;Lcom/adapty/internal/data/cloud/StoreManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llu;",
            "Lcom/adapty/internal/data/cloud/StoreManager;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;->$continuation:Llu;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBillingServiceDisconnected()V
    .locals 8

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;->$continuation:Llu;

    invoke-interface {v0}, Llu;->isActive()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;->$continuation:Llu;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    :try_start_0
    new-instance v2, Lcom/adapty/errors/AdaptyError;

    const-string v4, "Play Market request failed: SERVICE_DISCONNECTED"

    sget-object v3, Lcom/adapty/errors/AdaptyErrorCode;->Companion:Lcom/adapty/errors/AdaptyErrorCode$Companion;

    const/4 v5, -0x1

    invoke-virtual {v3, v5}, Lcom/adapty/errors/AdaptyErrorCode$Companion;->fromBilling$adapty_release(I)Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v5

    const/4 v6, 0x1

    const/4 v7, 0x0

    const/4 v3, 0x0

    invoke-direct/range {v2 .. v7}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    invoke-interface {v0, v2}, LyF;->resumeWith(Ljava/lang/Object;)V

    invoke-static {v1}, Lcom/adapty/internal/data/cloud/StoreManager;->access$getStartConnectionSemaphore$p(Lcom/adapty/internal/data/cloud/StoreManager;)LaQ1;

    move-result-object v0

    check-cast v0, LdQ1;

    invoke-virtual {v0}, LdQ1;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    invoke-static {v0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :cond_0
    return-void
.end method

.method public onBillingSetupFinished(Lcom/android/billingclient/api/BillingResult;)V
    .locals 9

    const-string v0, "Play Market request failed: "

    const-string v1, "billingResult"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;->$continuation:Llu;

    invoke-interface {v1}, Llu;->isActive()Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;->$continuation:Llu;

    iget-object v2, p0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    :try_start_0
    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    move-result v3

    if-nez v3, :cond_0

    sget-object p1, LTi2;->a:LTi2;

    sget-object v0, Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1$onBillingSetupFinished$1$1;->INSTANCE:Lcom/adapty/internal/data/cloud/StoreManager$startConnectionSync$2$1$onBillingSetupFinished$1$1;

    invoke-interface {v1, p1, v0}, Llu;->f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    :cond_0
    new-instance v3, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getDebugMessage()Ljava/lang/String;

    move-result-object v4

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    sget-object v0, Lcom/adapty/errors/AdaptyErrorCode;->Companion:Lcom/adapty/errors/AdaptyErrorCode$Companion;

    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    move-result p1

    invoke-virtual {v0, p1}, Lcom/adapty/errors/AdaptyErrorCode$Companion;->fromBilling$adapty_release(I)Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v6

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v4, 0x0

    invoke-direct/range {v3 .. v8}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-static {v3}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object p1

    invoke-interface {v1, p1}, LyF;->resumeWith(Ljava/lang/Object;)V

    :goto_0
    invoke-static {v2}, Lcom/adapty/internal/data/cloud/StoreManager;->access$getStartConnectionSemaphore$p(Lcom/adapty/internal/data/cloud/StoreManager;)LaQ1;

    move-result-object p1

    check-cast p1, LdQ1;

    invoke-virtual {p1}, LdQ1;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :goto_1
    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :cond_1
    return-void
.end method
