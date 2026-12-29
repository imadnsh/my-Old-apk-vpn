.class public final Lcom/unity3d/ads/BannerAd$Companion$load$2$2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/services/banners/BannerView$IListener;
.implements Lcom/unity3d/ads/BannerShowListenerWithOnFailedToShow;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/unity3d/ads/BannerAd$Companion$load$2;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0008*\u0001\u0000\u0008\n\u0018\u00002\u00020\u00012\u00020\u0002J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u0006\u0010\u0007J\u001f\u0010\n\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u0017\u0010\u000c\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u000c\u0010\u0007J\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\r\u0010\u0007J\u001f\u0010\u000e\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\u0008H\u0016\u00a2\u0006\u0004\u0008\u000e\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\u0008\u000f\u0010\u0007\u00a8\u0006\u0010"
    }
    d2 = {
        "com/unity3d/ads/BannerAd$Companion$load$2$2",
        "Lcom/unity3d/services/banners/BannerView$IListener;",
        "Lcom/unity3d/ads/BannerShowListenerWithOnFailedToShow;",
        "Lcom/unity3d/services/banners/BannerView;",
        "bannerAdView",
        "LTi2;",
        "onBannerLoaded",
        "(Lcom/unity3d/services/banners/BannerView;)V",
        "Lcom/unity3d/services/banners/BannerErrorInfo;",
        "errorInfo",
        "onBannerFailedToLoad",
        "(Lcom/unity3d/services/banners/BannerView;Lcom/unity3d/services/banners/BannerErrorInfo;)V",
        "onBannerClick",
        "onBannerLeftApplication",
        "onBannerFailedToShow",
        "onBannerShown",
        "unity-ads_defaultRelease"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field final synthetic $bannerAdRef:Ljava/util/concurrent/atomic/AtomicReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lcom/unity3d/ads/BannerAd;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $bannerView:Lcom/unity3d/services/banners/BannerView;

.field final synthetic $configuration:Lcom/unity3d/ads/BannerConfiguration;

.field final synthetic $listener:Lcom/unity3d/ads/LoadListener;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/unity3d/ads/LoadListener<",
            "Lcom/unity3d/ads/BannerAd;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic $opportunityId:Ljava/util/UUID;


# direct methods
.method public constructor <init>(Ljava/util/UUID;Lcom/unity3d/ads/LoadListener;Lcom/unity3d/ads/BannerConfiguration;Lcom/unity3d/services/banners/BannerView;Ljava/util/concurrent/atomic/AtomicReference;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/UUID;",
            "Lcom/unity3d/ads/LoadListener<",
            "Lcom/unity3d/ads/BannerAd;",
            ">;",
            "Lcom/unity3d/ads/BannerConfiguration;",
            "Lcom/unity3d/services/banners/BannerView;",
            "Ljava/util/concurrent/atomic/AtomicReference<",
            "Lcom/unity3d/ads/BannerAd;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$opportunityId:Ljava/util/UUID;

    iput-object p2, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$listener:Lcom/unity3d/ads/LoadListener;

    iput-object p3, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$configuration:Lcom/unity3d/ads/BannerConfiguration;

    iput-object p4, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$bannerView:Lcom/unity3d/services/banners/BannerView;

    iput-object p5, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$bannerAdRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBannerClick(Lcom/unity3d/services/banners/BannerView;)V
    .locals 1

    const-string v0, "bannerAdView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$bannerAdRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/BannerAd;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$configuration:Lcom/unity3d/ads/BannerConfiguration;

    invoke-virtual {v0}, Lcom/unity3d/ads/BannerConfiguration;->getListener()Lcom/unity3d/ads/BannerShowListener;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/unity3d/ads/BannerShowListener;->onClicked(Lcom/unity3d/ads/BannerAd;)V

    :cond_0
    return-void
.end method

.method public onBannerFailedToLoad(Lcom/unity3d/services/banners/BannerView;Lcom/unity3d/services/banners/BannerErrorInfo;)V
    .locals 4

    const-string v0, "bannerAdView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "errorInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$listener:Lcom/unity3d/ads/LoadListener;

    new-instance v1, Lcom/unity3d/ads/UnityAdsError;

    iget v2, p2, Lcom/unity3d/services/banners/BannerErrorInfo;->publicErrorCode:I

    iget-object p2, p2, Lcom/unity3d/services/banners/BannerErrorInfo;->errorMessage:Ljava/lang/String;

    if-nez p2, :cond_0

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v3, "Failed to load banner ad for placement: "

    invoke-direct {p2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/unity3d/services/banners/BannerView;->getPlacementId()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p1, 0x2e

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    :cond_0
    invoke-direct {v1, v2, p2}, Lcom/unity3d/ads/UnityAdsError;-><init>(ILjava/lang/String;)V

    const/4 p1, 0x0

    invoke-interface {v0, p1, v1}, Lcom/unity3d/ads/LoadListener;->onAdLoaded(Ljava/lang/Object;Lcom/unity3d/ads/UnityAdsError;)V

    return-void
.end method

.method public onBannerFailedToShow(Lcom/unity3d/services/banners/BannerView;Lcom/unity3d/services/banners/BannerErrorInfo;)V
    .locals 4

    const-string v0, "bannerAdView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "errorInfo"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$bannerAdRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/BannerAd;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$configuration:Lcom/unity3d/ads/BannerConfiguration;

    invoke-virtual {v0}, Lcom/unity3d/ads/BannerConfiguration;->getListener()Lcom/unity3d/ads/BannerShowListener;

    move-result-object v0

    new-instance v1, Lcom/unity3d/ads/UnityAdsError;

    iget v2, p2, Lcom/unity3d/services/banners/BannerErrorInfo;->publicErrorCode:I

    iget-object p2, p2, Lcom/unity3d/services/banners/BannerErrorInfo;->errorMessage:Ljava/lang/String;

    const-string v3, "errorMessage"

    invoke-static {p2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v2, p2}, Lcom/unity3d/ads/UnityAdsError;-><init>(ILjava/lang/String;)V

    invoke-interface {v0, p1, v1}, Lcom/unity3d/ads/BannerShowListener;->onFailedToShow(Lcom/unity3d/ads/BannerAd;Lcom/unity3d/ads/UnityAdsError;)V

    :cond_0
    return-void
.end method

.method public onBannerLeftApplication(Lcom/unity3d/services/banners/BannerView;)V
    .locals 1

    const-string v0, "bannerAdView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onBannerLoaded(Lcom/unity3d/services/banners/BannerView;)V
    .locals 6

    const-string v0, "bannerAdView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object p1, Lcom/unity3d/services/core/di/ServiceProvider;->INSTANCE:Lcom/unity3d/services/core/di/ServiceProvider;

    invoke-virtual {p1}, Lcom/unity3d/services/core/di/ServiceProvider;->getRegistry()Lcom/unity3d/services/core/di/IServicesRegistry;

    move-result-object v0

    new-instance v1, Lcom/unity3d/services/core/di/ServiceKey;

    sget-object v2, LIF1;->a:LJF1;

    const-class v3, Lcom/unity3d/ads/core/data/repository/AdRepository;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x1

    invoke-direct {v1, v4, v3, v5, v4}, Lcom/unity3d/services/core/di/ServiceKey;-><init>(Ljava/lang/String;LXD0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {v0, v1}, Lcom/unity3d/services/core/di/IServicesRegistry;->resolveService(Lcom/unity3d/services/core/di/ServiceKey;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/unity3d/ads/core/data/repository/AdRepository;

    invoke-virtual {p1}, Lcom/unity3d/services/core/di/ServiceProvider;->getRegistry()Lcom/unity3d/services/core/di/IServicesRegistry;

    move-result-object p1

    new-instance v1, Lcom/unity3d/services/core/di/ServiceKey;

    const-class v3, Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;

    invoke-virtual {v2, v3}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object v2

    invoke-direct {v1, v4, v2, v5, v4}, Lcom/unity3d/services/core/di/ServiceKey;-><init>(Ljava/lang/String;LXD0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-interface {p1, v1}, Lcom/unity3d/services/core/di/IServicesRegistry;->resolveService(Lcom/unity3d/services/core/di/ServiceKey;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;

    iget-object v1, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$opportunityId:Ljava/util/UUID;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1}, Lcom/unity3d/ads/core/extensions/ProtobufExtensionsKt;->toByteString(Ljava/util/UUID;)Lus;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/unity3d/ads/core/data/repository/AdRepository;->getAd(Lus;)Lcom/unity3d/ads/core/data/model/AdObject;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object p1, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$listener:Lcom/unity3d/ads/LoadListener;

    new-instance v0, Lcom/unity3d/ads/UnityAdsError;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Failed to load banner ad for placement: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$configuration:Lcom/unity3d/ads/BannerConfiguration;

    invoke-virtual {v2}, Lcom/unity3d/ads/BannerConfiguration;->getPlacementId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lcom/unity3d/ads/UnityAdsError;-><init>(ILjava/lang/String;)V

    invoke-interface {p1, v4, v0}, Lcom/unity3d/ads/LoadListener;->onAdLoaded(Ljava/lang/Object;Lcom/unity3d/ads/UnityAdsError;)V

    return-void

    :cond_0
    new-instance v1, Lcom/unity3d/ads/BannerAd;

    iget-object v2, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$bannerView:Lcom/unity3d/services/banners/BannerView;

    invoke-direct {v1, v0, v2, p1}, Lcom/unity3d/ads/BannerAd;-><init>(Lcom/unity3d/ads/core/data/model/AdObject;Landroid/view/View;Lcom/unity3d/ads/core/domain/SafeCallbackInvoke;)V

    iget-object p1, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$bannerAdRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1, v1}, Ljava/util/concurrent/atomic/AtomicReference;->set(Ljava/lang/Object;)V

    iget-object p1, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$listener:Lcom/unity3d/ads/LoadListener;

    invoke-interface {p1, v1, v4}, Lcom/unity3d/ads/LoadListener;->onAdLoaded(Ljava/lang/Object;Lcom/unity3d/ads/UnityAdsError;)V

    return-void
.end method

.method public onBannerShown(Lcom/unity3d/services/banners/BannerView;)V
    .locals 1

    const-string v0, "bannerAdView"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$bannerAdRef:Ljava/util/concurrent/atomic/AtomicReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicReference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/unity3d/ads/BannerAd;

    if-eqz p1, :cond_0

    iget-object v0, p0, Lcom/unity3d/ads/BannerAd$Companion$load$2$2;->$configuration:Lcom/unity3d/ads/BannerConfiguration;

    invoke-virtual {v0}, Lcom/unity3d/ads/BannerConfiguration;->getListener()Lcom/unity3d/ads/BannerShowListener;

    move-result-object v0

    invoke-interface {v0, p1}, Lcom/unity3d/ads/BannerShowListener;->onImpression(Lcom/unity3d/ads/BannerAd;)V

    :cond_0
    return-void
.end method
