.class public final LKI1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/re;


# instance fields
.field public final a:Lcom/ironsource/qe;

.field public b:LMI1;


# direct methods
.method public constructor <init>(Lcom/ironsource/qe;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LKI1;->a:Lcom/ironsource/qe;

    invoke-virtual {p1, p0}, Lcom/ironsource/qe;->a(Lcom/ironsource/re;)V

    return-void
.end method


# virtual methods
.method public final onAdInstanceDidBecomeVisible()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LKI1;->a:Lcom/ironsource/qe;

    invoke-virtual {v1}, Lcom/ironsource/qe;->b()LLI1;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RewardedAdListener onRewardedAdShown adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LKI1;->b:LMI1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LMI1;->onRewardedAdShown(LKI1;)V

    :cond_0
    return-void
.end method

.method public final onRewardedAdClicked()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LKI1;->a:Lcom/ironsource/qe;

    invoke-virtual {v1}, Lcom/ironsource/qe;->b()LLI1;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RewardedAdListener onRewardedAdClicked adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LKI1;->b:LMI1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LMI1;->onRewardedAdClicked(LKI1;)V

    :cond_0
    return-void
.end method

.method public final onRewardedAdDismissed()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LKI1;->a:Lcom/ironsource/qe;

    invoke-virtual {v1}, Lcom/ironsource/qe;->b()LLI1;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RewardedAdListener onRewardedAdDismissed adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LKI1;->b:LMI1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LMI1;->onRewardedAdDismissed(LKI1;)V

    :cond_0
    return-void
.end method

.method public final onRewardedAdFailedToShow(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LKI1;->a:Lcom/ironsource/qe;

    invoke-virtual {v1}, Lcom/ironsource/qe;->b()LLI1;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RewardedAdListener onRewardedAdFailedToShow error: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " adInfo: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LKI1;->b:LMI1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0, p1}, LMI1;->onRewardedAdFailedToShow(LKI1;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    :cond_0
    return-void
.end method

.method public final onRewardedAdShown()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LKI1;->a:Lcom/ironsource/qe;

    invoke-virtual {v1}, Lcom/ironsource/qe;->b()LLI1;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RewardedAdListener onRewardedAdShown adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LKI1;->b:LMI1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LMI1;->onRewardedAdShown(LKI1;)V

    :cond_0
    return-void
.end method

.method public final onUserEarnedReward()V
    .locals 4

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, LKI1;->a:Lcom/ironsource/qe;

    invoke-virtual {v1}, Lcom/ironsource/qe;->b()LLI1;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RewardedAdListener onUserEarnedReward adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    iget-object v0, p0, LKI1;->b:LMI1;

    if-eqz v0, :cond_0

    invoke-interface {v0, p0}, LMI1;->onUserEarnedReward(LKI1;)V

    :cond_0
    return-void
.end method
