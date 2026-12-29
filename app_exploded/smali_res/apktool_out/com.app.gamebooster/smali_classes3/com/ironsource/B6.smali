.class public final Lcom/ironsource/B6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/E6;


# instance fields
.field private final a:Lcom/ironsource/ob;

.field private final b:Lcom/ironsource/E4;

.field private final c:J

.field private final d:LoN0;


# direct methods
.method public constructor <init>(Lcom/ironsource/ob;Lcom/ironsource/E4;)V
    .locals 10

    const-string v0, "adInternal"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeProvider"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    iput-object p2, p0, Lcom/ironsource/B6;->b:Lcom/ironsource/E4;

    invoke-interface {p2}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/ironsource/B6;->c:J

    new-instance v2, LoN0;

    invoke-virtual {p1}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v3

    const-string p2, "toString(...)"

    invoke-static {v3, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lcom/ironsource/ob;->d()LmN0;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    sget-object v9, Lt00;->a:Lt00;

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v2 .. v9}, LoN0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/H2;Lcom/unity3d/mediation/LevelPlayAdSize;Ljava/lang/String;Ljava/util/Map;)V

    iput-object v2, p0, Lcom/ironsource/B6;->d:LoN0;

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 6
    iget-object v0, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdExpired on loading state"

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public a(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3

    const-string p2, "activity"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance p1, LnN0;

    .line 2
    iget-object p2, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    invoke-virtual {p2}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "toString(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x274

    .line 4
    const-string v2, "Show is called while loading ad"

    invoke-direct {p1, v1, p2, v0, v2}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object p2, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    iget-object v0, p0, Lcom/ironsource/B6;->d:LoN0;

    invoke-virtual {p2, p1, v0}, Lcom/ironsource/ob;->a(LnN0;LoN0;)V

    return-void
.end method

.method public a(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    .line 8
    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdFailedWhileShown on loading state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 9
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public b()LoN0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/B6;->d:LoN0;

    return-object v0
.end method

.method public b(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    .line 3
    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdDisplayFailed on loading state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public c()Lcom/ironsource/k0;
    .locals 2

    new-instance v0, Lcom/ironsource/k0$a;

    const-string v1, "Ad is loading"

    invoke-direct {v0, v1}, Lcom/ironsource/k0$a;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public loadAd()V
    .locals 5

    new-instance v0, LnN0;

    iget-object v1, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    invoke-virtual {v1}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "toString(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    invoke-virtual {v2}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x273

    const-string v4, "Load is already called"

    invoke-direct {v0, v3, v1, v2, v4}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/ironsource/B6;->b:Lcom/ironsource/E4;

    invoke-interface {v1}, Lcom/ironsource/E4;->a()J

    move-result-wide v1

    iget-wide v3, p0, Lcom/ironsource/B6;->c:J

    sub-long/2addr v1, v3

    iget-object v3, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    invoke-virtual {v3, v0, v1, v2}, Lcom/ironsource/ob;->a(LnN0;J)V

    return-void
.end method

.method public onAdClicked()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdClicked on loading state"

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdClosed()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdClosed on loading state"

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdDisplayed(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdDisplayed on loading state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdInfoChanged(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdInfoChanged on loading state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoadFailed(LnN0;)V
    .locals 4

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/B6;->b:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/ironsource/B6;->c:J

    sub-long/2addr v0, v2

    iget-object v2, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    invoke-virtual {v2, p1, v0, v1}, Lcom/ironsource/ob;->a(LnN0;J)V

    iget-object p1, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    sget-object v0, Lcom/ironsource/w6$a;->e:Lcom/ironsource/w6$a;

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->a(Lcom/ironsource/w6$a;)V

    return-void
.end method

.method public onAdLoaded(LoN0;)V
    .locals 3

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    new-instance v1, Lcom/ironsource/A6;

    iget-object v2, p0, Lcom/ironsource/B6;->b:Lcom/ironsource/E4;

    invoke-direct {v1, v0, p1, v2}, Lcom/ironsource/A6;-><init>(Lcom/ironsource/ob;LoN0;Lcom/ironsource/E4;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->a(Lcom/ironsource/E6;)V

    iget-object v0, p0, Lcom/ironsource/B6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->a(LoN0;)V

    return-void
.end method
