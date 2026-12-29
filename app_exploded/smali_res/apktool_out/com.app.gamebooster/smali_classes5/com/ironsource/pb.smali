.class public interface abstract Lcom/ironsource/pb;
.super Ljava/lang/Object;
.source "SourceFile"


# virtual methods
.method public abstract onAdClicked(LoN0;)V
.end method

.method public abstract onAdClosed(LoN0;)V
.end method

.method public abstract onAdDisplayFailed(LnN0;LoN0;)V
.end method

.method public abstract onAdDisplayed(LoN0;)V
.end method

.method public abstract onAdInfoChanged(LoN0;)V
.end method

.method public abstract onAdLoadFailed(LnN0;)V
.end method

.method public abstract onAdLoaded(LoN0;)V
.end method

.method public onAdRewarded(Lcom/unity3d/mediation/rewarded/LevelPlayReward;LoN0;)V
    .locals 1

    const-string v0, "reward"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "adInfo"

    invoke-static {p2, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method
