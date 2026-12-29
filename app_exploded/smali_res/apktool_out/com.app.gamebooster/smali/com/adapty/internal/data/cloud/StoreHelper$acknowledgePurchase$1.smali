.class final Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.adapty.internal.data.cloud.StoreHelper$acknowledgePurchase$1"
    f = "StoreManager.kt"
    l = {
        0x207,
        0x209
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/adapty/internal/data/cloud/StoreHelper;->acknowledgePurchase(Lcom/android/billingclient/api/Purchase;)Ly90;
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u0008\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LA90;",
        "LTi2;",
        "<anonymous>",
        "(LA90;)V"
    }
    k = 0x3
    mv = {
        0x1,
        0x8,
        0x0
    }
.end annotation


# instance fields
.field final synthetic $purchase:Lcom/android/billingclient/api/Purchase;

.field private synthetic L$0:Ljava/lang/Object;

.field L$1:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/adapty/internal/data/cloud/StoreHelper;


# direct methods
.method public constructor <init>(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/data/cloud/StoreHelper;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/android/billingclient/api/Purchase;",
            "Lcom/adapty/internal/data/cloud/StoreHelper;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->$purchase:Lcom/android/billingclient/api/Purchase;

    iput-object p2, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreHelper;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;

    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->$purchase:Lcom/android/billingclient/api/Purchase;

    iget-object v2, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreHelper;

    invoke-direct {v0, v1, v2, p2}, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;-><init>(Lcom/android/billingclient/api/Purchase;Lcom/adapty/internal/data/cloud/StoreHelper;LyF;)V

    iput-object p1, v0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$0:Ljava/lang/Object;

    return-object v0
.end method

.method public final invoke(LA90;LyF;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LA90;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LA90;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->invoke(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    const/4 v4, 0x2

    const/4 v5, 0x0

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v4, :cond_0

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$0:Ljava/lang/Object;

    check-cast v0, Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_2

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    iget-object v1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$1:Ljava/lang/Object;

    check-cast v1, Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase;

    iget-object v3, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$0:Ljava/lang/Object;

    check-cast v3, LA90;

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$0:Ljava/lang/Object;

    check-cast p1, LA90;

    sget-object v1, Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase;->Companion:Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase$Companion;

    iget-object v6, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->$purchase:Lcom/android/billingclient/api/Purchase;

    invoke-virtual {v1, v6}, Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase$Companion;->create(Lcom/android/billingclient/api/Purchase;)Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData$AcknowledgePurchase;

    move-result-object v1

    iget-object v6, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreHelper;

    invoke-static {v6}, Lcom/adapty/internal/data/cloud/StoreHelper;->access$getAnalyticsTracker$p(Lcom/adapty/internal/data/cloud/StoreHelper;)Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    move-result-object v6

    invoke-static {v6, v1, v5, v4, v5}, Lcom/adapty/internal/data/cloud/AnalyticsTracker$DefaultImpls;->trackSystemEvent$default(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    invoke-static {}, Lcom/android/billingclient/api/AcknowledgePurchaseParams;->newBuilder()Lcom/android/billingclient/api/AcknowledgePurchaseParams$Builder;

    move-result-object v6

    iget-object v7, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->$purchase:Lcom/android/billingclient/api/Purchase;

    invoke-virtual {v7}, Lcom/android/billingclient/api/Purchase;->getPurchaseToken()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Lcom/android/billingclient/api/AcknowledgePurchaseParams$Builder;->setPurchaseToken(Ljava/lang/String;)Lcom/android/billingclient/api/AcknowledgePurchaseParams$Builder;

    move-result-object v6

    invoke-virtual {v6}, Lcom/android/billingclient/api/AcknowledgePurchaseParams$Builder;->build()Lcom/android/billingclient/api/AcknowledgePurchaseParams;

    move-result-object v6

    const-string v7, "newBuilder()\n           \u2026\n                .build()"

    invoke-static {v6, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v7, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreHelper;

    invoke-static {v7}, Lcom/adapty/internal/data/cloud/StoreHelper;->access$getBillingClient$p(Lcom/adapty/internal/data/cloud/StoreHelper;)Lcom/android/billingclient/api/BillingClient;

    move-result-object v7

    iput-object p1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$0:Ljava/lang/Object;

    iput-object v1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$1:Ljava/lang/Object;

    iput v3, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->label:I

    invoke-static {v7, v6, p0}, Lcom/adapty/internal/data/cloud/BillingClientExtKt;->acknowledgePurchase(Lcom/android/billingclient/api/BillingClient;Lcom/android/billingclient/api/AcknowledgePurchaseParams;LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object v8, v3

    move-object v3, p1

    move-object p1, v8

    :goto_0
    check-cast p1, Lcom/android/billingclient/api/BillingResult;

    invoke-virtual {p1}, Lcom/android/billingclient/api/BillingResult;->getResponseCode()I

    move-result v6

    if-nez v6, :cond_5

    iput-object v1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$0:Ljava/lang/Object;

    iput-object v5, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->L$1:Ljava/lang/Object;

    iput v4, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->label:I

    invoke-interface {v3, v2, p0}, LA90;->emit(Ljava/lang/Object;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    :goto_1
    return-object v0

    :cond_4
    move-object v0, v1

    :goto_2
    iget-object p1, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreHelper;

    invoke-static {p1}, Lcom/adapty/internal/data/cloud/StoreHelper;->access$getAnalyticsTracker$p(Lcom/adapty/internal/data/cloud/StoreHelper;)Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    move-result-object p1

    sget-object v1, Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;->Companion:Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Companion;

    invoke-static {v1, v0, v5, v4, v5}, Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Companion;->create$default(Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Companion;Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;Lcom/adapty/errors/AdaptyError;ILjava/lang/Object;)Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Basic;

    move-result-object v0

    invoke-static {p1, v0, v5, v4, v5}, Lcom/adapty/internal/data/cloud/AnalyticsTracker$DefaultImpls;->trackSystemEvent$default(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    return-object v2

    :cond_5
    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreHelper;

    const-string v2, "on acknowledge"

    invoke-static {v0, p1, v2}, Lcom/adapty/internal/data/cloud/StoreHelper;->access$createException(Lcom/adapty/internal/data/cloud/StoreHelper;Lcom/android/billingclient/api/BillingResult;Ljava/lang/String;)Lcom/adapty/errors/AdaptyError;

    move-result-object p1

    iget-object v0, p0, Lcom/adapty/internal/data/cloud/StoreHelper$acknowledgePurchase$1;->this$0:Lcom/adapty/internal/data/cloud/StoreHelper;

    invoke-static {v0}, Lcom/adapty/internal/data/cloud/StoreHelper;->access$getAnalyticsTracker$p(Lcom/adapty/internal/data/cloud/StoreHelper;)Lcom/adapty/internal/data/cloud/AnalyticsTracker;

    move-result-object v0

    sget-object v2, Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData;->Companion:Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Companion;

    invoke-virtual {v2, v1, p1}, Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Companion;->create(Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIRequestData;Lcom/adapty/errors/AdaptyError;)Lcom/adapty/internal/data/models/AnalyticsEvent$GoogleAPIResponseData$Basic;

    move-result-object v1

    invoke-static {v0, v1, v5, v4, v5}, Lcom/adapty/internal/data/cloud/AnalyticsTracker$DefaultImpls;->trackSystemEvent$default(Lcom/adapty/internal/data/cloud/AnalyticsTracker;Lcom/adapty/internal/data/models/AnalyticsEvent$CustomData;Lkotlin/jvm/functions/Function2;ILjava/lang/Object;)V

    throw p1
.end method
