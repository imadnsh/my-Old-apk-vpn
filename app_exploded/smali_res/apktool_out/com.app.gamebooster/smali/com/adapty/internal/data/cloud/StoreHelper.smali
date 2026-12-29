.class final Lcom/adapty/internal/data/cloud/StoreHelper;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010 \n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0018\u0002\n\u0002\u0008\n\u0008\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J)\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\n2\u0006\u0010\t\u001a\u00020\u0008H\u0082@\u00f8\u0001\u0000\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002\u00a2\u0006\u0004\u0008\u0013\u0010\u0014J)\u0010\u001a\u001a\u0008\u0012\u0004\u0012\u00020\u00190\u00182\u000c\u0010\u0016\u001a\u0008\u0012\u0004\u0012\u00020\u00100\u00152\u0006\u0010\u0017\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u001a\u0010\u001bJ!\u0010\u001e\u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001d0\u00150\u00182\u0006\u0010\u001c\u001a\u00020\u0010\u00a2\u0006\u0004\u0008\u001e\u0010\u001fJ!\u0010 \u001a\u000e\u0012\n\u0012\u0008\u0012\u0004\u0012\u00020\u001d0\u00150\u00182\u0006\u0010\u001c\u001a\u00020\u0010\u00a2\u0006\u0004\u0008 \u0010\u001fJ\u001b\u0010#\u001a\u0008\u0012\u0004\u0012\u00020\"0\u00182\u0006\u0010!\u001a\u00020\u001d\u00a2\u0006\u0004\u0008#\u0010$J\u001b\u0010%\u001a\u0008\u0012\u0004\u0012\u00020\"0\u00182\u0006\u0010!\u001a\u00020\u001d\u00a2\u0006\u0004\u0008%\u0010$J\u001d\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000c0\u00182\u0006\u0010\t\u001a\u00020\u0008\u00a2\u0006\u0004\u0008&\u0010\'J\u001d\u0010(\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0010\u00a2\u0006\u0004\u0008(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0005\u0010+\u0082\u0002\u0004\n\u0002\u0008\u0019\u00a8\u0006,"
    }
    d2 = {
        "Lcom/adapty/internal/data/cloud/StoreHelper;",
        "",
        "Lcom/android/billingclient/api/BillingClient;",
        "billingClient",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
        "analyticsTracker",
        "<init>",
        "(Lcom/android/billingclient/api/BillingClient;Lcom/adapty/internal/data/cloud/AnalyticsTracker;)V",
        "Lcom/android/billingclient/api/GetBillingConfigParams;",
        "params",
        "Lkotlin/Pair;",
        "Lcom/android/billingclient/api/BillingResult;",
        "Lcom/android/billingclient/api/BillingConfig;",
        "getBillingConfigSync",
        "(Lcom/android/billingclient/api/GetBillingConfigParams;LyF;)Ljava/lang/Object;",
        "billingResult",
        "",
        "where",
        "Lcom/adapty/errors/AdaptyError;",
        "createException",
        "(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Lcom/adapty/errors/AdaptyError;",
        "",
        "productList",
        "productType",
        "Ly90;",
        "Lcom/adapty/internal/data/cloud/ProductDetailsResult;",
        "queryProductDetailsForType",
        "(Ljava/util/List;Ljava/lang/String;)Ly90;",
        "type",
        "Lcom/android/billingclient/api/Purchase;",
        "queryActivePurchasesForType",
        "(Ljava/lang/String;)Ly90;",
        "queryActivePurchasesForTypeWithSync",
        "purchase",
        "LTi2;",
        "acknowledgePurchase",
        "(Lcom/android/billingclient/api/Purchase;)Ly90;",
        "consumePurchase",
        "getBillingConfig",
        "(Lcom/android/billingclient/api/GetBillingConfigParams;)Ly90;",
        "errorMessageFromBillingResult",
        "(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Ljava/lang/String;",
        "Lcom/android/billingclient/api/BillingClient;",
        "Lcom/adapty/internal/data/cloud/AnalyticsTracker;",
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
.field private final analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

.field private final billingClient:Lcom/android/billingclient/api/BillingClient;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/BillingClient;Lcom/adapty/internal/data/cloud/AnalyticsTracker;)V
    .locals 1

    const-string v0, "billingClient"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsTracker"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/StoreHelper;->billingClient:Lcom/android/billingclient/api/BillingClient;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/StoreHelper;->analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    return-void
.end method

.method public static final synthetic access$createException(Lcom/adapty/internal/data/cloud/StoreHelper;Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Lcom/adapty/errors/AdaptyError;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreHelper;->createException(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Lcom/adapty/errors/AdaptyError;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic access$getAnalyticsTracker$p(Lcom/adapty/internal/data/cloud/StoreHelper;)Lcom/adapty/internal/data/cloud/AnalyticsTracker;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/StoreHelper;->analyticsTracker:Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    return-object p0
.end method

.method public static final synthetic access$getBillingClient$p(Lcom/adapty/internal/data/cloud/StoreHelper;)Lcom/android/billingclient/api/BillingClient;
    .locals 0

    iget-object p0, p0, Lcom/adapty/internal/data/cloud/StoreHelper;->billingClient:Lcom/android/billingclient/api/BillingClient;

    return-object p0
.end method

.method public static final synthetic access$getBillingConfigSync(Lcom/adapty/internal/data/cloud/StoreHelper;Lcom/android/billingclient/api/GetBillingConfigParams;LyF;)Ljava/lang/Object;
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreHelper;->getBillingConfigSync(Lcom/android/billingclient/api/GetBillingConfigParams;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method private final createException(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Lcom/adapty/errors/AdaptyError;
    .locals 6

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreHelper;->errorMessageFromBillingResult(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    new-instance v0, Lcom/adapty/errors/AdaptyError;

    sget-object p2, Lcom/adapty/errors/AdaptyErrorCode;->Companion:Lcom/adapty/errors/AdaptyErrorCode$Companion;

    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    move-result p1

    invoke-virtual {p2, p1}, Lcom/adapty/errors/AdaptyErrorCode$Companion;->fromBilling$adapty_release(I)Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v3

    const/4 v4, 0x1

    const/4 v5, 0x0

    const/4 v1, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/adapty/errors/AdaptyError;-><init>(Ljava/lang/Throwable;Ljava/lang/String;Lcom/adapty/errors/AdaptyErrorCode;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method private final getBillingConfigSync(Lcom/android/billingclient/api/GetBillingConfigParams;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/GetBillingConfigParams;",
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

    invoke-static {p0}, Lcom/adapty/internal/data/cloud/StoreHelper;->access$getBillingClient$p(Lcom/adapty/internal/data/cloud/StoreHelper;)Lcom/android/billingclient/api/BillingClient;

    move-result-object p2

    new-instance v1, Lcom/adapty/internal/data/cloud/StoreHelper$getBillingConfigSync$2$1;

    invoke-direct {v1, v0}, Lcom/adapty/internal/data/cloud/StoreHelper$getBillingConfigSync$2$1;-><init>(Llu;)V

    invoke-virtual {p2, p1, v1}, Lcom/android/billingclient/api/BillingClient;->getBillingConfigAsync(Lcom/android/billingclient/api/GetBillingConfigParams;Lcom/android/billingclient/api/BillingConfigResponseListener;)V

    invoke-virtual {v0}, Lnu;->s()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    return-object p1
.end method


# virtual methods
.method public final acknowledgePurchase(Lcom/android/billingclient/api/Purchase;)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/Purchase;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "purchase"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;-><init>(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/data/cloud/StoreHelper;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method public final consumePurchase(Lcom/android/billingclient/api/Purchase;)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/Purchase;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "purchase"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreHelper$consumePurchase$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Lcom/adapty/internal/data/cloud/StoreHelper$consumePurchase$1;-><init>(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/data/cloud/StoreHelper;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method public final errorMessageFromBillingResult(Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    const-string v0, "billingResult"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "where"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    move-result v0

    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getDebugMessage()Ljava/lang/String;

    move-result-object p1

    const-string v1, "billingResult.debugMessage"

    invoke-static {p1, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    const/4 v2, 0x0

    if-lez v1, :cond_0

    goto :goto_0

    :cond_0
    move-object p1, v2

    :goto_0
    if-eqz p1, :cond_1

    const-string v1, ", debugMessage="

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_1
    if-nez v2, :cond_2

    const-string v2, ""

    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "Play Market request failed "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ": responseCode="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final getBillingConfig(Lcom/android/billingclient/api/GetBillingConfigParams;)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/GetBillingConfigParams;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "params"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreHelper$getBillingConfig$1;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Lcom/adapty/internal/data/cloud/StoreHelper$getBillingConfig$1;-><init>(Lcom/adapty/internal/data/cloud/StoreHelper;Lcom/android/billingclient/api/GetBillingConfigParams;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method public final queryActivePurchasesForType(Ljava/lang/String;)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreHelper$queryActivePurchasesForType$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p0, v1}, Lcom/adapty/internal/data/cloud/StoreHelper$queryActivePurchasesForType$1;-><init>(Ljava/lang/String;Lcom/adapty/internal/data/cloud/StoreHelper;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method

.method public final queryActivePurchasesForTypeWithSync(Ljava/lang/String;)Ly90;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "type"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, Lcom/adapty/internal/data/cloud/StoreHelper;->queryActivePurchasesForType(Ljava/lang/String;)Ly90;

    move-result-object p1

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1;

    invoke-direct {v0, p1}, Lcom/adapty/internal/data/cloud/StoreHelper$queryActivePurchasesForTypeWithSync$$inlined$map$1;-><init>(Ly90;)V

    return-object v0
.end method

.method public final queryProductDetailsForType(Ljava/util/List;Ljava/lang/String;)Ly90;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            ")",
            "Ly90;"
        }
    .end annotation

    const-string v0, "productList"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "productType"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreHelper$queryProductDetailsForType$1;

    const/4 v1, 0x0

    invoke-direct {v0, p1, p2, p0, v1}, Lcom/adapty/internal/data/cloud/StoreHelper$queryProductDetailsForType$1;-><init>(Ljava/util/List;Ljava/lang/String;Lcom/adapty/internal/data/cloud/StoreHelper;LyF;)V

    new-instance p1, LfK;

    invoke-direct {p1, v0}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    return-object p1
.end method
