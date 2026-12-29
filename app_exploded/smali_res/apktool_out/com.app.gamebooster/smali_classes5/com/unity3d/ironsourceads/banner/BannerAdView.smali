.class public final Lcom/unity3d/ironsourceads/banner/BannerAdView;
.super Landroid/widget/FrameLayout;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/h3;


# instance fields
.field public a:Lcom/ironsource/g3;

.field public b:Lam;


# virtual methods
.method public final getAdInfo()LVl;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ironsourceads/banner/BannerAdView;->a:Lcom/ironsource/g3;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/g3;->c()LVl;

    move-result-object v0

    return-object v0

    :cond_0
    const-string v0, "bannerAdViewInternal"

    invoke-static {v0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final getListener()Lam;
    .locals 1

    iget-object v0, p0, Lcom/unity3d/ironsourceads/banner/BannerAdView;->b:Lam;

    return-object v0
.end method

.method public final onBannerAdClicked()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/unity3d/ironsourceads/banner/BannerAdView;->getAdInfo()LVl;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "BannerAdViewListener onBannerAdClicked adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/unity3d/ironsourceads/banner/BannerAdView;->b:Lam;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, Lam;->onBannerAdClicked(Lcom/unity3d/ironsourceads/banner/BannerAdView;)V

    :cond_0
    return-void
.end method

.method public final onBannerAdShown()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p0}, Lcom/unity3d/ironsourceads/banner/BannerAdView;->getAdInfo()LVl;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "BannerAdViewListener onBannerAdShown adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/unity3d/ironsourceads/banner/BannerAdView;->b:Lam;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, Lam;->onBannerAdShown(Lcom/unity3d/ironsourceads/banner/BannerAdView;)V

    :cond_0
    return-void
.end method

.method public final setListener(Lam;)V
    .locals 0

    iput-object p1, p0, Lcom/unity3d/ironsourceads/banner/BannerAdView;->b:Lam;

    return-void
.end method
