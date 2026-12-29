.class final Lcom/unity3d/ads/RewardedOffersAd$1$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.ads.RewardedOffersAd$1$1"
    f = "RewardedOffersAd.kt"
    l = {
        0x48
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/RewardedOffersAd;-><init>(Lcom/unity3d/ads/core/data/model/AdObject;Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;)V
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
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0002\u0010\u0003"
    }
    d2 = {
        "LSG;",
        "LTi2;",
        "<anonymous>",
        "(LSG;)V"
    }
    k = 0x3
    mv = {
        0x2,
        0x1,
        0x0
    }
.end annotation


# instance fields
.field label:I

.field final synthetic this$0:Lcom/unity3d/ads/RewardedOffersAd;


# direct methods
.method public constructor <init>(Lcom/unity3d/ads/RewardedOffersAd;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/ads/RewardedOffersAd;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/RewardedOffersAd$1$1;->this$0:Lcom/unity3d/ads/RewardedOffersAd;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p2}, LP32;-><init>(ILyF;)V

    return-void
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance p1, Lcom/unity3d/ads/RewardedOffersAd$1$1;

    iget-object v0, p0, Lcom/unity3d/ads/RewardedOffersAd$1$1;->this$0:Lcom/unity3d/ads/RewardedOffersAd;

    invoke-direct {p1, v0, p2}, Lcom/unity3d/ads/RewardedOffersAd$1$1;-><init>(Lcom/unity3d/ads/RewardedOffersAd;LyF;)V

    return-object p1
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
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/RewardedOffersAd$1$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/RewardedOffersAd$1$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/ads/RewardedOffersAd$1$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/ads/RewardedOffersAd$1$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/unity3d/ads/RewardedOffersAd$1$1;->label:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/RewardedOffersAd$1$1;->this$0:Lcom/unity3d/ads/RewardedOffersAd;

    invoke-static {p1}, Lcom/unity3d/ads/RewardedOffersAd;->access$getAdObject$p(Lcom/unity3d/ads/RewardedOffersAd;)Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object p1

    invoke-virtual {p1}, Lcom/unity3d/ads/core/data/model/AdObject;->getState()LW31;

    move-result-object p1

    sget-object v1, Lcom/unity3d/ads/core/data/model/AdObjectState;->EXPIRED:Lcom/unity3d/ads/core/data/model/AdObjectState;

    new-instance v3, Lcom/unity3d/ads/RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1;

    invoke-direct {v3, p1, v1}, Lcom/unity3d/ads/RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1;-><init>(Ly90;Lcom/unity3d/ads/core/data/model/AdObjectState;)V

    new-instance p1, LO90;

    const/4 v1, 0x1

    invoke-direct {p1, v3, v1}, LO90;-><init>(Ly90;I)V

    new-instance v1, Lcom/unity3d/ads/RewardedOffersAd$1$1$2;

    iget-object v3, p0, Lcom/unity3d/ads/RewardedOffersAd$1$1;->this$0:Lcom/unity3d/ads/RewardedOffersAd;

    invoke-direct {v1, v3}, Lcom/unity3d/ads/RewardedOffersAd$1$1$2;-><init>(Lcom/unity3d/ads/RewardedOffersAd;)V

    iput v2, p0, Lcom/unity3d/ads/RewardedOffersAd$1$1;->label:I

    invoke-virtual {p1, v1, p0}, LO90;->collect(LA90;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method
