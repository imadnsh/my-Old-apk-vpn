.class public final Lcom/ironsource/t6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/I6;
.implements Lcom/ironsource/J6;


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation


# instance fields
.field private final a:Lcom/ironsource/v6;

.field private final b:Lcom/ironsource/g0;

.field private final c:Lcom/ironsource/K6;


# direct methods
.method public constructor <init>(Lcom/ironsource/v6;Lcom/ironsource/x0;Lcom/ironsource/g0;Lcom/ironsource/K6$b;Lcom/ironsource/G6;)V
    .locals 6

    const-string v0, "listener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adTools"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adProperties"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitStrategyFactory"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fullscreenAdUnitFactory"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    .line 3
    iput-object p3, p0, Lcom/ironsource/t6;->b:Lcom/ironsource/g0;

    .line 4
    invoke-virtual {p3}, Lcom/ironsource/g0;->e()LmN0;

    move-result-object p1

    invoke-virtual {p3}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object p3

    .line 5
    invoke-virtual {p2, p1, p3}, Lcom/ironsource/x0;->b(LmN0;Ljava/lang/String;)Lcom/ironsource/K6$a;

    move-result-object v2

    move-object v5, p0

    move-object v4, p0

    move-object v1, p2

    move-object v0, p4

    move-object v3, p5

    .line 6
    invoke-virtual/range {v0 .. v5}, Lcom/ironsource/K6$b;->a(Lcom/ironsource/x0;Lcom/ironsource/K6$a;Lcom/ironsource/G6;Lcom/ironsource/I6;Lcom/ironsource/J6;)Lcom/ironsource/K6;

    move-result-object p1

    iput-object p1, v4, Lcom/ironsource/t6;->c:Lcom/ironsource/K6;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/v6;Lcom/ironsource/x0;Lcom/ironsource/g0;Lcom/ironsource/K6$b;Lcom/ironsource/G6;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 6

    and-int/lit8 p6, p6, 0x8

    if-eqz p6, :cond_0

    .line 7
    new-instance p4, Lcom/ironsource/K6$b;

    invoke-direct {p4}, Lcom/ironsource/K6$b;-><init>()V

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 8
    invoke-direct/range {v0 .. v5}, Lcom/ironsource/t6;-><init>(Lcom/ironsource/v6;Lcom/ironsource/x0;Lcom/ironsource/g0;Lcom/ironsource/K6$b;Lcom/ironsource/G6;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 1

    .line 5
    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    invoke-interface {v0}, Lcom/ironsource/v6;->a()V

    return-void
.end method

.method public final a(Landroid/app/Activity;Lcom/ironsource/Cd;)V
    .locals 1

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/t6;->b:Lcom/ironsource/g0;

    invoke-virtual {v0, p2}, Lcom/ironsource/g0;->a(Lcom/ironsource/Cd;)V

    .line 2
    iget-object p2, p0, Lcom/ironsource/t6;->c:Lcom/ironsource/K6;

    invoke-interface {p2, p1}, Lcom/ironsource/K6;->a(Landroid/app/Activity;)V

    return-void
.end method

.method public a(Lcom/unity3d/mediation/rewarded/LevelPlayReward;)V
    .locals 1

    const-string v0, "reward"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    invoke-interface {v0, p1}, Lcom/ironsource/v6;->a(Lcom/unity3d/mediation/rewarded/LevelPlayReward;)V

    return-void
.end method

.method public a(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    invoke-interface {v0, p1}, Lcom/ironsource/v6;->onAdDisplayed(LoN0;)V

    return-void
.end method

.method public final b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/t6;->c:Lcom/ironsource/K6;

    invoke-interface {v0}, Lcom/ironsource/K6;->loadAd()V

    return-void
.end method

.method public b(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 4

    .line 3
    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    .line 4
    new-instance v1, LnN0;

    iget-object v2, p0, Lcom/ironsource/t6;->b:Lcom/ironsource/g0;

    invoke-virtual {v2}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "toString(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/ironsource/t6;->b:Lcom/ironsource/g0;

    invoke-virtual {v3}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p1, v2, v3}, LnN0;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-interface {v0, v1}, Lcom/ironsource/v6;->onAdLoadFailed(LnN0;)V

    return-void
.end method

.method public b(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    invoke-interface {v0, p1}, Lcom/ironsource/v6;->onAdLoaded(LoN0;)V

    return-void
.end method

.method public c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 4

    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    new-instance v1, LnN0;

    iget-object v2, p0, Lcom/ironsource/t6;->b:Lcom/ironsource/g0;

    invoke-virtual {v2}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "toString(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/ironsource/t6;->b:Lcom/ironsource/g0;

    invoke-virtual {v3}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p1, v2, v3}, LnN0;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lcom/ironsource/v6;->b(LnN0;)V

    return-void
.end method

.method public d(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    new-instance v1, LnN0;

    iget-object v2, p0, Lcom/ironsource/t6;->b:Lcom/ironsource/g0;

    invoke-virtual {v2}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "toString(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, p0, Lcom/ironsource/t6;->b:Lcom/ironsource/g0;

    invoke-virtual {v3}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v1, p1, v2, v3}, LnN0;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Lcom/ironsource/v6;->a(LnN0;)V

    return-void
.end method

.method public e()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    invoke-interface {v0}, Lcom/ironsource/v6;->onAdClicked()V

    return-void
.end method

.method public onAdInfoChanged(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    invoke-interface {v0, p1}, Lcom/ironsource/v6;->onAdInfoChanged(LoN0;)V

    return-void
.end method

.method public onClosed()V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/t6;->a:Lcom/ironsource/v6;

    invoke-interface {v0}, Lcom/ironsource/v6;->onAdClosed()V

    return-void
.end method
