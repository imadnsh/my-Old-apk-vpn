.class final Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;
.super LP32;
.source "SourceFile"

# interfaces
.implements LHe0;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.domain.PurchasesInteractor$validatePurchase$3"
    f = "PurchasesInteractor.kt"
    l = {
        0x8a,
        0x8f
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/domain/PurchasesInteractor;->validatePurchase(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "LHe0;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0005\u001a\u00020\u0004*\u0008\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u008a@\u00a2\u0006\u0004\u0008\u0005\u0010\u0006"
    }
    d2 = {
        "LA90;",
        "Lcom/adapty/models/AdaptyPurchaseResult$Success;",
        "",
        "e",
        "LTi2;",
        "<anonymous>",
        "(LA90;Ljava/lang/Throwable;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $product:Lcom/adapty/internal/domain/models/PurchaseableProduct;

.field final synthetic $purchase:Lcom/android/billingclient/api/Purchase;

.field final synthetic $validateData:Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;

.field private synthetic L$0:Ljava/lang/Object;

.field synthetic L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/domain/PurchasesInteractor;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/domain/models/PurchaseableProduct;",
            "Lcom/adapty/internal/domain/PurchasesInteractor;",
            "Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;",
            "Lcom/android/billingclient/api/Purchase;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$product:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    iput-object p2, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    iput-object p3, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$validateData:Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;

    iput-object p4, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$purchase:Lcom/android/billingclient/api/Purchase;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p5}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final invoke(LA90;Ljava/lang/Throwable;LyF;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "Ljava/lang/Throwable;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;

    iget-object v1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$product:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    iget-object v2, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    iget-object v3, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$validateData:Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;

    iget-object v4, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$purchase:Lcom/android/billingclient/api/Purchase;

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;-><init>(Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;Lcom/android/billingclient/api/Purchase;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$0:Ljava/lang/Object;

    iput-object p2, v0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$1:Ljava/lang/Object;

    sget-object p1, LTi2;->a:LTi2;

    invoke-virtual {v0, p1}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, Ljava/lang/Throwable;

    check-cast p3, LyF;

    invoke-virtual {p0, p1, p2, p3}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->invoke(LA90;Ljava/lang/Throwable;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_5

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$1:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Throwable;

    iget-object v4, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$0:Ljava/lang/Object;

    check-cast v4, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$0:Ljava/lang/Object;

    check-cast p1, LA90;

    iget-object v1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$1:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Throwable;

    iget-object v6, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$product:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    invoke-virtual {v6}, Lcom/adapty/internal/domain/models/PurchaseableProduct;->getVendorProductId()Ljava/lang/String;

    move-result-object v6

    iget-object v7, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-static {v7}, Lcom/adapty/internal/domain/PurchasesInteractor;->access$getCacheRepository$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object v7

    iget-object v8, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$validateData:Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;

    invoke-virtual {v7, v6, v8}, Lcom/adapty/internal/data/cache/CacheRepository;->saveUnsyncedValidateData(Ljava/lang/String;Lcom/adapty/internal/data/models/requests/ValidateReceiptRequest;)V

    instance-of v6, v1, Lcom/adapty/errors/AdaptyError;

    if-eqz v6, :cond_4

    sget-object v6, Lcom/adapty/errors/AdaptyErrorCode;->BAD_REQUEST:Lcom/adapty/errors/AdaptyErrorCode;

    sget-object v7, Lcom/adapty/errors/AdaptyErrorCode;->SERVER_ERROR:Lcom/adapty/errors/AdaptyErrorCode;

    filled-new-array {v6, v7}, [Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v6

    invoke-static {v6}, LUv2;->S([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    move-object v7, v1

    check-cast v7, Lcom/adapty/errors/AdaptyError;

    invoke-virtual {v7}, Lcom/adapty/errors/AdaptyError;->getAdaptyErrorCode()Lcom/adapty/errors/AdaptyErrorCode;

    move-result-object v7

    invoke-interface {v6, v7}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    iget-object v6, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-static {v6}, Lcom/adapty/internal/domain/PurchasesInteractor;->access$getStoreManager$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/data/cloud/StoreManager;

    move-result-object v6

    iget-object v7, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$purchase:Lcom/android/billingclient/api/Purchase;

    iget-object v8, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$product:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    invoke-virtual {v6, v7, v8}, Lcom/adapty/internal/data/cloud/StoreManager;->acknowledgeOrConsume(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/domain/models/PurchaseableProduct;)Ly90;

    move-result-object v6

    new-instance v7, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3$1;

    invoke-direct {v7, v5}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3$1;-><init>(LyF;)V

    new-instance v8, LJ90;

    invoke-direct {v8, v6, v7}, LJ90;-><init>(Ly90;LHe0;)V

    iput-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$0:Ljava/lang/Object;

    iput-object v1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$1:Ljava/lang/Object;

    iput v4, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->label:I

    invoke-static {v8, p0}, LC90;->r(Ly90;LyF;)Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v0, :cond_3

    goto :goto_4

    :cond_3
    move-object v4, p1

    :goto_0
    move-object v9, v4

    goto :goto_1

    :cond_4
    move-object v9, p1

    :goto_1
    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-static {p1}, Lcom/adapty/internal/domain/PurchasesInteractor;->access$getAllowLocalPAL$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Z

    move-result p1

    if-eqz p1, :cond_9

    new-instance p1, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3$2;

    iget-object v4, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-direct {p1, v4, v5}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3$2;-><init>(Lcom/adapty/internal/domain/PurchasesInteractor;LyF;)V

    new-instance v8, LfK;

    invoke-direct {v8, p1}, LfK;-><init>(Lkotlin/jvm/functions/Function2;)V

    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    invoke-static {p1}, Lcom/adapty/internal/domain/PurchasesInteractor;->access$getOfflineProfileManager$p(Lcom/adapty/internal/domain/PurchasesInteractor;)Lcom/adapty/internal/utils/OfflineProfileManager;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/utils/OfflineProfileManager;->getLocalPAL()Ly90;

    move-result-object v7

    new-instance v10, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3$3;

    iget-object p1, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->this$0:Lcom/adapty/internal/domain/PurchasesInteractor;

    iget-object v4, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->$purchase:Lcom/android/billingclient/api/Purchase;

    invoke-direct {v10, v1, p1, v4, v5}, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3$3;-><init>(Ljava/lang/Throwable;Lcom/adapty/internal/domain/PurchasesInteractor;Lcom/android/billingclient/api/Purchase;LyF;)V

    iput-object v5, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$0:Ljava/lang/Object;

    iput-object v5, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->L$1:Ljava/lang/Object;

    iput v3, p0, Lcom/adapty/internal/domain/PurchasesInteractor$validatePurchase$3;->label:I

    instance-of p1, v9, Lsa2;

    if-nez p1, :cond_8

    new-instance v6, LpA;

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, LpA;-><init>(Ly90;Ly90;LA90;LHe0;LyF;)V

    invoke-static {v6, p0}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p1

    sget-object v1, LTG;->a:LTG;

    if-ne p1, v1, :cond_5

    goto :goto_2

    :cond_5
    move-object p1, v2

    :goto_2
    sget-object v1, LTG;->a:LTG;

    if-ne p1, v1, :cond_6

    goto :goto_3

    :cond_6
    move-object p1, v2

    :goto_3
    if-ne p1, v0, :cond_7

    :goto_4
    return-object v0

    :cond_7
    :goto_5
    return-object v2

    :cond_8
    check-cast v9, Lsa2;

    iget-object p1, v9, Lsa2;->a:Ljava/lang/Throwable;

    throw p1

    :cond_9
    throw v1
.end method
