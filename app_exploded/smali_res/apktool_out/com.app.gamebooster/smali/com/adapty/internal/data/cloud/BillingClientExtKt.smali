.class public final Lcom/adapty/internal/data/cloud/BillingClientExtKt;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000T\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u001a\u0019\u0010\u0003\u001a\u00020\u0002*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u0000\u00a2\u0006\u0004\u0008\u0003\u0010\u0004\u001a\'\u0010\t\u001a\u00020\u0008\"\u0004\u0008\u0000\u0010\u0005*\u0008\u0012\u0004\u0012\u00028\u00000\u00062\u0006\u0010\u0007\u001a\u00028\u0000H\u0002\u00a2\u0006\u0004\u0008\t\u0010\n\u001a\u001f\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000cH\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u001a\u001f\u0010\u0013\u001a\u00020\u0012*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0011H\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0013\u0010\u0014\u001a\u001f\u0010\u0017\u001a\u00020\u0016*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0015H\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u0017\u0010\u0018\u001a\u001f\u0010\u001b\u001a\u00020\u001a*\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0019H\u0080@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\u001b\u0010\u001c\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006\u001d"
    }
    d2 = {
        "",
        "Lcom/android/billingclient/api/UnfetchedProduct;",
        "",
        "toLogString",
        "(Ljava/util/List;)Ljava/lang/String;",
        "T",
        "Llu;",
        "value",
        "LTi2;",
        "safeResume",
        "(Llu;Ljava/lang/Object;)V",
        "Lcom/android/billingclient/api/BillingClient;",
        "Lcom/android/billingclient/api/QueryProductDetailsParams;",
        "params",
        "Lcom/adapty/internal/data/cloud/ProductDetailsResult;",
        "queryProductDetails",
        "(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/QueryProductDetailsParams;LyF;)Ljava/lang/Object;",
        "Lcom/android/billingclient/api/QueryPurchasesParams;",
        "Lcom/adapty/internal/data/cloud/PurchasesResult;",
        "queryPurchasesAsync",
        "(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/QueryPurchasesParams;LyF;)Ljava/lang/Object;",
        "Lcom/android/billingclient/api/AcknowledgePurchaseParams;",
        "Lcom/android/billingclient/api/BillingResult;",
        "acknowledgePurchase",
        "(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/AcknowledgePurchaseParams;LyF;)Ljava/lang/Object;",
        "Lcom/android/billingclient/api/ConsumeParams;",
        "Lcom/adapty/internal/data/cloud/ConsumeResult;",
        "consumePurchase",
        "(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/ConsumeParams;LyF;)Ljava/lang/Object;",
        "adapty_release"
    }
    k = 0x2
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# direct methods
.method public static final synthetic access$safeResume(Llu;Ljava/lang/Object;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/adapty/internal/data/cloud/BillingClientExtKt;->safeResume(Llu;Ljava/lang/Object;)V

    return-void
.end method

.method public static final acknowledgePurchase(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/AcknowledgePurchaseParams;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/BillingClient;",
            "Lcom/android/billingclient/api/AcknowledgePurchaseParams;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p2, Lcom/adapty/internal/data/cloud/BillingClientExtKt$acknowledgePurchase$2$1;

    invoke-direct {p2, v0}, Lcom/adapty/internal/data/cloud/BillingClientExtKt$acknowledgePurchase$2$1;-><init>(Llu;)V

    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/BillingClient;->acknowledgePurchase(Lcom/android/billingclient/api/AcknowledgePurchaseParams;Lcom/android/billingclient/api/AcknowledgePurchaseResponseListener;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0
.end method

.method public static final consumePurchase(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/ConsumeParams;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/BillingClient;",
            "Lcom/android/billingclient/api/ConsumeParams;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p2, Lcom/adapty/internal/data/cloud/BillingClientExtKt$consumePurchase$2$1;

    invoke-direct {p2, v0}, Lcom/adapty/internal/data/cloud/BillingClientExtKt$consumePurchase$2$1;-><init>(Llu;)V

    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/BillingClient;->consumeAsync(Lcom/android/billingclient/api/ConsumeParams;Lcom/android/billingclient/api/ConsumeResponseListener;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0
.end method

.method public static final queryProductDetails(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/QueryProductDetailsParams;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/BillingClient;",
            "Lcom/android/billingclient/api/QueryProductDetailsParams;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p2, Lcom/adapty/internal/data/cloud/BillingClientExtKt$queryProductDetails$2$1;

    invoke-direct {p2, v0}, Lcom/adapty/internal/data/cloud/BillingClientExtKt$queryProductDetails$2$1;-><init>(Llu;)V

    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/BillingClient;->queryProductDetailsAsync(Lcom/android/billingclient/api/QueryProductDetailsParams;Lcom/android/billingclient/api/ProductDetailsResponseListener;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0
.end method

.method public static final queryPurchasesAsync(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/QueryPurchasesParams;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/BillingClient;",
            "Lcom/android/billingclient/api/QueryPurchasesParams;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Lnu;

    invoke-static {p2}, Lbv2;->y(LyF;)LyF;

    move-result-object p2

    const/4 v1, 0x1

    invoke-direct {v0, v1, p2}, Lnu;-><init>(ILyF;)V

    invoke-virtual {v0}, Lnu;->t()V

    new-instance p2, Lcom/adapty/internal/data/cloud/BillingClientExtKt$queryPurchasesAsync$2$1;

    invoke-direct {p2, v0}, Lcom/adapty/internal/data/cloud/BillingClientExtKt$queryPurchasesAsync$2$1;-><init>(Llu;)V

    invoke-virtual {p0, p1, p2}, Lcom/android/billingclient/api/BillingClient;->queryPurchasesAsync(Lcom/android/billingclient/api/QueryPurchasesParams;Lcom/android/billingclient/api/PurchasesResponseListener;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p0

    sget-object p1, LTG;->a:LTG;

    return-object p0
.end method

.method private static final safeResume(Llu;Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Llu;",
            "TT;)V"
        }
    .end annotation

    invoke-interface {p0}, Llu;->isActive()Z

    move-result v0

    if-eqz v0, :cond_0

    :try_start_0
    invoke-interface {p0, p1}, LyF;->resumeWith(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    invoke-static {p0}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    :cond_0
    return-void
.end method

.method public static final toLogString(Ljava/util/List;)Ljava/lang/String;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/android/billingclient/api/UnfetchedProduct;",
            ">;)",
            "Ljava/lang/String;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v1, p0

    check-cast v1, Ljava/lang/Iterable;

    sget-object v5, Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;->INSTANCE:Lcom/adapty/internal/data/cloud/BillingClientExtKt$toLogString$1;

    const/16 v6, 0x19

    const/4 v2, 0x0

    const-string v3, "["

    const-string v4, "]"

    invoke-static/range {v1 .. v6}, Ltz;->X0(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
