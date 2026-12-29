.class public final Lcom/ironsource/hg;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LwN0;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onAdClicked(LoN0;)V
    .locals 2

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/ironsource/t8;->a()Lcom/ironsource/t8;

    move-result-object v0

    sget-object v1, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    invoke-virtual {v1, p1}, Lcom/ironsource/sg;->a(LoN0;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/t8;->b(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void
.end method

.method public onAdClosed(LoN0;)V
    .locals 2

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/ironsource/t8;->a()Lcom/ironsource/t8;

    move-result-object v0

    sget-object v1, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    invoke-virtual {v1, p1}, Lcom/ironsource/sg;->a(LoN0;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/t8;->c(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void
.end method

.method public onAdDisplayFailed(LnN0;LoN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/ironsource/t8;->a()Lcom/ironsource/t8;

    move-result-object v0

    sget-object v1, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    invoke-virtual {v1, p1}, Lcom/ironsource/sg;->a(LnN0;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p1

    invoke-virtual {v1, p2}, Lcom/ironsource/sg;->a(LoN0;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Lcom/ironsource/t8;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void
.end method

.method public onAdDisplayed(LoN0;)V
    .locals 2

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/ironsource/t8;->a()Lcom/ironsource/t8;

    move-result-object v0

    sget-object v1, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    invoke-virtual {v1, p1}, Lcom/ironsource/sg;->a(LoN0;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/t8;->f(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void
.end method

.method public onAdInfoChanged(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoadFailed(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/ironsource/t8;->a()Lcom/ironsource/t8;

    move-result-object v0

    sget-object v1, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    invoke-virtual {v1, p1}, Lcom/ironsource/sg;->a(LnN0;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/t8;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public onAdLoaded(LoN0;)V
    .locals 2

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/ironsource/t8;->a()Lcom/ironsource/t8;

    move-result-object v0

    sget-object v1, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    invoke-virtual {v1, p1}, Lcom/ironsource/sg;->a(LoN0;)Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/t8;->e(Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;)V

    return-void
.end method
