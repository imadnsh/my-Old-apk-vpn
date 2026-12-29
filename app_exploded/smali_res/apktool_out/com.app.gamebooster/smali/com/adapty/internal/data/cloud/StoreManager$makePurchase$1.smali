.class final Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.data.cloud.StoreManager$makePurchase$1"
    f = "StoreManager.kt"
    l = {
        0x12f
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/cloud/StoreManager;->makePurchase(Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/models/AdaptyPurchaseParameters;Lkotlin/jvm/functions/Function1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LP32;",
        "Lkotlin/jvm/functions/Function2;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LSG;",
        "LTi2;",
        "<anonymous>",
        "(LSG;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $activity:Landroid/app/Activity;

.field final synthetic $callback:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field

.field final synthetic $purchaseableProduct:Lcom/adapty/internal/domain/models/PurchaseableProduct;

.field final synthetic $requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;

.field final synthetic $subscriptionUpdateParams:Lcom/adapty/models/AdaptySubscriptionUpdateParameters;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/data/cloud/StoreManager;


# direct methods
.method public constructor <init>(Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/models/AdaptySubscriptionUpdateParameters;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/adapty/internal/data/cloud/StoreManager;",
            "Lcom/adapty/models/AdaptySubscriptionUpdateParameters;",
            "Lcom/adapty/internal/domain/models/PurchaseableProduct;",
            "Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;",
            "Lkotlin/jvm/functions/Function1;",
            "Landroid/app/Activity;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$subscriptionUpdateParams:Lcom/adapty/models/AdaptySubscriptionUpdateParameters;

    iput-object p3, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$purchaseableProduct:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    iput-object p4, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;

    iput-object p5, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$callback:Lkotlin/jvm/functions/Function1;

    iput-object p6, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$activity:Landroid/app/Activity;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p7}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    iget-object v2, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$subscriptionUpdateParams:Lcom/adapty/models/AdaptySubscriptionUpdateParameters;

    iget-object v3, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$purchaseableProduct:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    iget-object v4, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;

    iget-object v5, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$callback:Lkotlin/jvm/functions/Function1;

    iget-object v6, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$activity:Landroid/app/Activity;

    move-object v7, p2

    invoke-direct/range {v0 .. v7}, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;-><init>(Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/models/AdaptySubscriptionUpdateParameters;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;LyF;)V

    return-object v0
.end method

.method public final invoke(LSG;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LSG;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    invoke-static {p1}, Lcom/adapty/internal/data/cloud/StoreManager;->access$getCacheRepository$p(Lcom/adapty/internal/data/cloud/StoreManager;)Lcom/adapty/internal/data/cache/CacheRepository;

    move-result-object p1

    invoke-virtual {p1}, Lcom/adapty/internal/data/cache/CacheRepository;->getIdentityParams()Lcom/adapty/internal/domain/models/IdentityParams;

    move-result-object v10

    iget-object p1, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$subscriptionUpdateParams:Lcom/adapty/models/AdaptySubscriptionUpdateParameters;

    const/4 v1, 0x0

    if-eqz p1, :cond_2

    iget-object v3, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    new-instance v4, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1$1;

    iget-object v5, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$purchaseableProduct:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    invoke-direct {v4, v3, p1, v5}, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1$1;-><init>(Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/models/AdaptySubscriptionUpdateParameters;Lcom/adapty/internal/domain/models/PurchaseableProduct;)V

    invoke-static {v3, v4}, Lcom/adapty/internal/data/cloud/StoreManager;->access$onConnected(Lcom/adapty/internal/data/cloud/StoreManager;Lte0;)Ly90;

    move-result-object p1

    goto :goto_0

    :cond_2
    iget-object p1, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$purchaseableProduct:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    invoke-virtual {p1}, Lcom/adapty/internal/domain/models/PurchaseableProduct;->getProductDetails()Lcom/android/billingclient/api/ProductDetails;

    move-result-object p1

    new-instance v3, Lkotlin/Pair;

    invoke-direct {v3, p1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p1, LfK;

    const/4 v4, 0x1

    invoke-direct {p1, v3, v4}, LfK;-><init>(Ljava/lang/Object;I)V

    :goto_0
    new-instance v3, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1$2;

    iget-object v4, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    iget-object v5, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;

    iget-object v6, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$callback:Lkotlin/jvm/functions/Function1;

    invoke-direct {v3, v4, v5, v6, v1}, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1$2;-><init>(Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;Lkotlin/jvm/functions/Function1;LyF;)V

    new-instance v1, LJ90;

    invoke-direct {v1, p1, v3}, LJ90;-><init>(Ly90;LHe0;)V

    new-instance v3, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1$3;

    iget-object v4, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreManager;

    iget-object v5, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$subscriptionUpdateParams:Lcom/adapty/models/AdaptySubscriptionUpdateParameters;

    iget-object v6, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$requestEvent:Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;

    iget-object v7, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$callback:Lkotlin/jvm/functions/Function1;

    iget-object v8, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$activity:Landroid/app/Activity;

    iget-object v9, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->$purchaseableProduct:Lcom/adapty/internal/domain/models/PurchaseableProduct;

    const/4 v11, 0x0

    invoke-direct/range {v3 .. v11}, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1$3;-><init>(Lcom/adapty/internal/data/cloud/StoreManager;Lcom/adapty/models/AdaptySubscriptionUpdateParameters;Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$MakePurchase;Lkotlin/jvm/functions/Function1;Landroid/app/Activity;Lcom/adapty/internal/domain/models/PurchaseableProduct;Lcom/adapty/internal/domain/models/IdentityParams;LyF;)V

    new-instance p1, LW90;

    const/4 v4, 0x2

    invoke-direct {p1, v1, v3, v4}, LW90;-><init>(Ly90;Lkotlin/jvm/functions/Function2;I)V

    invoke-static {p1}, Lcom/adapty/internal/utils/UtilsKt;->flowOnMain(Ly90;)Ly90;

    move-result-object p1

    iput v2, p0, Lcom/adapty/internal/data/cloud/StoreManager$makePurchase$1;->label:I

    invoke-static {p1, p0}, LC90;->r(Ly90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_1
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
