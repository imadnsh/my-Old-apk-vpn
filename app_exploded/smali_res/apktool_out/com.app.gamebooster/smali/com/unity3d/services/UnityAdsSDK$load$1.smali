.class final Lcom/unity3d/services/UnityAdsSDK$load$1;
.super LP32;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation runtime LdM;
    c = "com.unity3d.services.UnityAdsSDK$load$1"
    f = "UnityAdsSDK.kt"
    l = {
        0xa3
    }
    m = "invokeSuspend"
.end annotation

.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/services/UnityAdsSDK;->load(Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/InternalLoadListener;Lcom/unity3d/services/banners/UnityBannerSize;)LZA0;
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
.field final synthetic $bannerSize:Lcom/unity3d/services/banners/UnityBannerSize;

.field final synthetic $contextProvider$delegate:Lkotlin/Lazy;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/Lazy;"
        }
    .end annotation
.end field

.field final synthetic $listener:Lcom/unity3d/ads/core/domain/InternalLoadListener;

.field final synthetic $loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

.field final synthetic $loadScope:LSG;

.field final synthetic $placementId:Ljava/lang/String;

.field private synthetic L$0:Ljava/lang/Object;

.field label:I

.field final synthetic this$0:Lcom/unity3d/services/UnityAdsSDK;


# direct methods
.method public constructor <init>(Lcom/unity3d/services/UnityAdsSDK;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/InternalLoadListener;Lcom/unity3d/services/banners/UnityBannerSize;LSG;Lkotlin/Lazy;LyF;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/unity3d/services/UnityAdsSDK;",
            "Ljava/lang/String;",
            "Lcom/unity3d/ads/UnityAdsLoadOptions;",
            "Lcom/unity3d/ads/core/domain/InternalLoadListener;",
            "Lcom/unity3d/services/banners/UnityBannerSize;",
            "LSG;",
            "Lkotlin/Lazy;",
            "LyF;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->this$0:Lcom/unity3d/services/UnityAdsSDK;

    iput-object p2, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$placementId:Ljava/lang/String;

    iput-object p3, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

    iput-object p4, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$listener:Lcom/unity3d/ads/core/domain/InternalLoadListener;

    iput-object p5, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$bannerSize:Lcom/unity3d/services/banners/UnityBannerSize;

    iput-object p6, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$loadScope:LSG;

    iput-object p7, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$contextProvider$delegate:Lkotlin/Lazy;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p8}, LP32;-><init>(ILyF;)V

    return-void
.end method

.method public static synthetic d(Lcom/unity3d/ads/core/domain/InternalLoadListener;)LTi2;
    .locals 0

    invoke-static {p0}, Lcom/unity3d/services/UnityAdsSDK$load$1;->invokeSuspend$lambda$2$lambda$1(Lcom/unity3d/ads/core/domain/InternalLoadListener;)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private static final invokeSuspend$lambda$2$lambda$0(Lkotlin/Lazy;)Lcom/unity3d/ads/core/log/Logger;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/Lazy;",
            ")",
            "Lcom/unity3d/ads/core/log/Logger;"
        }
    .end annotation

    invoke-interface {p0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lcom/unity3d/ads/core/log/Logger;

    return-object p0
.end method

.method private static final invokeSuspend$lambda$2$lambda$1(Lcom/unity3d/ads/core/domain/InternalLoadListener;)LTi2;
    .locals 3

    if-eqz p0, :cond_0

    new-instance v0, Lcom/unity3d/ads/UnityAdsError;

    sget-object v1, LM10;->m:LM10;

    invoke-virtual {v1}, LM10;->getNumber()I

    move-result v1

    const-string v2, "Unity Ads SDK ad load failed: The Unity Ads SDK is not initialized. Initialize the SDK before loading ads."

    invoke-direct {v0, v1, v2}, Lcom/unity3d/ads/UnityAdsError;-><init>(ILjava/lang/String;)V

    invoke-interface {p0, v0}, Lcom/unity3d/ads/core/domain/InternalLoadListener;->onAdLoadFail(Lcom/unity3d/ads/UnityAdsError;)V

    :cond_0
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method


# virtual methods
.method public final create(Ljava/lang/Object;LyF;)LyF;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "LyF;",
            ")",
            "LyF;"
        }
    .end annotation

    new-instance v0, Lcom/unity3d/services/UnityAdsSDK$load$1;

    iget-object v1, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->this$0:Lcom/unity3d/services/UnityAdsSDK;

    iget-object v2, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$placementId:Ljava/lang/String;

    iget-object v3, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

    iget-object v4, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$listener:Lcom/unity3d/ads/core/domain/InternalLoadListener;

    iget-object v5, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$bannerSize:Lcom/unity3d/services/banners/UnityBannerSize;

    iget-object v6, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$loadScope:LSG;

    iget-object v7, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$contextProvider$delegate:Lkotlin/Lazy;

    move-object v8, p2

    invoke-direct/range {v0 .. v8}, Lcom/unity3d/services/UnityAdsSDK$load$1;-><init>(Lcom/unity3d/services/UnityAdsSDK;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/InternalLoadListener;Lcom/unity3d/services/banners/UnityBannerSize;LSG;Lkotlin/Lazy;LyF;)V

    iput-object p1, v0, Lcom/unity3d/services/UnityAdsSDK$load$1;->L$0:Ljava/lang/Object;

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
    invoke-virtual {p0, p1, p2}, Lcom/unity3d/services/UnityAdsSDK$load$1;->create(Ljava/lang/Object;LyF;)LyF;

    move-result-object p1

    check-cast p1, Lcom/unity3d/services/UnityAdsSDK$load$1;

    sget-object p2, LTi2;->a:LTi2;

    invoke-virtual {p1, p2}, Lcom/unity3d/services/UnityAdsSDK$load$1;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 2
    check-cast p1, LSG;

    check-cast p2, LyF;

    invoke-virtual {p0, p1, p2}, Lcom/unity3d/services/UnityAdsSDK$load$1;->invoke(LSG;LyF;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    sget-object v0, LTG;->a:LTG;

    iget v1, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->label:I

    sget-object v2, LTi2;->a:LTi2;

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    move-object v11, p0

    goto/16 :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Luh0;->S(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->L$0:Ljava/lang/Object;

    check-cast p1, LSG;

    iget-object p1, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$contextProvider$delegate:Lkotlin/Lazy;

    invoke-static {p1}, Lcom/unity3d/services/UnityAdsSDK;->access$load$lambda$9(Lkotlin/Lazy;)Lcom/unity3d/services/core/properties/ApplicationContextProvider;

    move-result-object p1

    invoke-virtual {p1}, Lcom/unity3d/services/core/properties/ApplicationContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    const-string p1, ""

    if-nez v6, :cond_2

    iget-object v0, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->this$0:Lcom/unity3d/services/UnityAdsSDK;

    iget-object v1, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$loadScope:LSG;

    iget-object v3, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$listener:Lcom/unity3d/ads/core/domain/InternalLoadListener;

    sget-object v5, LOM0;->c:LOM0;

    new-instance v6, Lcom/unity3d/services/UnityAdsSDK$load$1$invokeSuspend$lambda$2$$inlined$inject$default$1;

    invoke-direct {v6, v0, p1}, Lcom/unity3d/services/UnityAdsSDK$load$1$invokeSuspend$lambda$2$$inlined$inject$default$1;-><init>(Lcom/unity3d/services/core/di/IServiceComponent;Ljava/lang/String;)V

    invoke-static {v5, v6}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v5

    invoke-static {v5}, Lcom/unity3d/services/UnityAdsSDK$load$1;->invokeSuspend$lambda$2$lambda$0(Lkotlin/Lazy;)Lcom/unity3d/ads/core/log/Logger;

    move-result-object v5

    const-string v6, "load: ApplicationContext not initialized"

    const/4 v7, 0x2

    invoke-static {v5, v6, v4, v7, v4}, Lcom/unity3d/ads/core/log/Logger$DefaultImpls;->error$default(Lcom/unity3d/ads/core/log/Logger;Ljava/lang/String;Ljava/lang/Throwable;ILjava/lang/Object;)V

    invoke-interface {v0}, Lcom/unity3d/services/core/di/IServiceComponent;->getServiceProvider()Lcom/unity3d/services/core/di/IServiceProvider;

    move-result-object v0

    invoke-interface {v0}, Lcom/unity3d/services/core/di/IServiceProvider;->getRegistry()Lcom/unity3d/services/core/di/IServicesRegistry;

    move-result-object v0

    const-class v5, Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;

    sget-object v6, LIF1;->a:LJF1;

    invoke-virtual {v6, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-interface {v0, p1, v5}, Lcom/unity3d/services/core/di/IServicesRegistry;->getService(Ljava/lang/String;LXD0;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;

    new-instance v0, Lcom/unity3d/services/a;

    invoke-direct {v0, v3}, Lcom/unity3d/services/a;-><init>(Lcom/unity3d/ads/core/domain/InternalLoadListener;)V

    invoke-interface {p1, v0}, Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;->invoke(Lte0;)V

    invoke-static {v1, v4}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-object v2

    :cond_2
    iget-object v1, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->this$0:Lcom/unity3d/services/UnityAdsSDK;

    invoke-interface {v1}, Lcom/unity3d/services/core/di/IServiceComponent;->getServiceProvider()Lcom/unity3d/services/core/di/IServiceProvider;

    move-result-object v1

    invoke-interface {v1}, Lcom/unity3d/services/core/di/IServiceProvider;->getRegistry()Lcom/unity3d/services/core/di/IServicesRegistry;

    move-result-object v1

    const-class v5, Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;

    sget-object v7, LIF1;->a:LJF1;

    invoke-virtual {v7, v5}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v5

    invoke-interface {v1, p1, v5}, Lcom/unity3d/services/core/di/IServicesRegistry;->getService(Ljava/lang/String;LXD0;)Ljava/lang/Object;

    move-result-object p1

    move-object v5, p1

    check-cast v5, Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;

    iget-object v7, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$placementId:Ljava/lang/String;

    iget-object v8, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$loadOptions:Lcom/unity3d/ads/UnityAdsLoadOptions;

    iget-object v9, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$listener:Lcom/unity3d/ads/core/domain/InternalLoadListener;

    iget-object v10, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->$bannerSize:Lcom/unity3d/services/banners/UnityBannerSize;

    iput v3, p0, Lcom/unity3d/services/UnityAdsSDK$load$1;->label:I

    move-object v11, p0

    invoke-virtual/range {v5 .. v11}, Lcom/unity3d/ads/core/domain/LegacyLoadUseCase;->invoke(Landroid/content/Context;Ljava/lang/String;Lcom/unity3d/ads/UnityAdsLoadOptions;Lcom/unity3d/ads/core/domain/InternalLoadListener;Lcom/unity3d/services/banners/UnityBannerSize;LyF;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    :cond_3
    :goto_0
    iget-object p1, v11, Lcom/unity3d/services/UnityAdsSDK$load$1;->$loadScope:LSG;

    invoke-static {p1, v4}, LZI;->k(LSG;Ljava/util/concurrent/CancellationException;)V

    return-object v2
.end method
