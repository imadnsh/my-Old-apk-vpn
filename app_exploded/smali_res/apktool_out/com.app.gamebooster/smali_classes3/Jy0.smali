.class public final LJy0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Q9;


# instance fields
.field public final a:Lcom/ironsource/P9;

.field public b:LLy0;


# direct methods
.method public constructor <init>(Lcom/ironsource/P9;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJy0;->a:Lcom/ironsource/P9;

    invoke-virtual {p1, p0}, Lcom/ironsource/P9;->a(Lcom/ironsource/Q9;)V

    return-void
.end method


# virtual methods
.method public final onAdInstanceDidBecomeVisible()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LJy0;->a:Lcom/ironsource/P9;

    invoke-virtual {v1}, Lcom/ironsource/P9;->b()LKy0;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "InterstitialAdListener onInterstitialAdShown adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LJy0;->b:LLy0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LLy0;->onInterstitialAdShown(LJy0;)V

    :cond_0
    return-void
.end method

.method public final onAdInstanceDidClick()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LJy0;->a:Lcom/ironsource/P9;

    invoke-virtual {v1}, Lcom/ironsource/P9;->b()LKy0;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "InterstitialAdListener onInterstitialAdClicked adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LJy0;->b:LLy0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LLy0;->onInterstitialAdClicked(LJy0;)V

    :cond_0
    return-void
.end method

.method public final onAdInstanceDidDismiss()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LJy0;->a:Lcom/ironsource/P9;

    invoke-virtual {v1}, Lcom/ironsource/P9;->b()LKy0;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "InterstitialAdListener onInterstitialAdDismissed adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LJy0;->b:LLy0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LLy0;->onInterstitialAdDismissed(LJy0;)V

    :cond_0
    return-void
.end method

.method public final onAdInstanceDidFailedToShow(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LJy0;->a:Lcom/ironsource/P9;

    invoke-virtual {v1}, Lcom/ironsource/P9;->b()LKy0;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "InterstitialAdListener onInterstitialAdFailedToShow error : "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " adInfo: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LJy0;->b:LLy0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0, p1}, LLy0;->onInterstitialAdFailedToShow(LJy0;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    :cond_0
    return-void
.end method

.method public final onAdInstanceDidReward(Ljava/lang/String;I)V
    .locals 0

    return-void
.end method

.method public final onAdInstanceDidShow()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LJy0;->a:Lcom/ironsource/P9;

    invoke-virtual {v1}, Lcom/ironsource/P9;->b()LKy0;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "InterstitialAdListener onInterstitialAdShown adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LJy0;->b:LLy0;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LLy0;->onInterstitialAdShown(LJy0;)V

    :cond_0
    return-void
.end method
