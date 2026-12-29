.class public final Lcom/ironsource/D6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/E6;


# instance fields
.field private final a:Lcom/ironsource/ob;

.field private final b:LoN0;


# direct methods
.method public constructor <init>(Lcom/ironsource/ob;LoN0;)V
    .locals 1

    const-string v0, "adInternal"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    iput-object p2, p0, Lcom/ironsource/D6;->b:LoN0;

    return-void
.end method

.method private static final a(Lcom/ironsource/D6;)V
    .locals 1

    .line 8
    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->k()Lcom/ironsource/pb;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/ironsource/D6;->b:LoN0;

    invoke-interface {v0, p0}, Lcom/ironsource/pb;->onAdClicked(LoN0;)V

    :cond_0
    return-void
.end method

.method private static final b(Lcom/ironsource/D6;)V
    .locals 1

    .line 5
    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->k()Lcom/ironsource/pb;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object p0, p0, Lcom/ironsource/D6;->b:LoN0;

    invoke-interface {v0, p0}, Lcom/ironsource/pb;->onAdClosed(LoN0;)V

    :cond_0
    return-void
.end method

.method public static synthetic c(Lcom/ironsource/D6;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/D6;->a(Lcom/ironsource/D6;)V

    return-void
.end method

.method public static synthetic d(Lcom/ironsource/D6;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/D6;->b(Lcom/ironsource/D6;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 6
    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdExpired on shown state"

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
    iget-object p2, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {p2}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "toString(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x276

    .line 4
    const-string v2, "Ad is already shown"

    invoke-direct {p1, v1, p2, v0, v2}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object p2, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    iget-object v0, p0, Lcom/ironsource/D6;->b:LoN0;

    invoke-virtual {p2, p1, v0}, Lcom/ironsource/ob;->a(LnN0;LoN0;)V

    return-void
.end method

.method public a(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    iget-object v1, p0, Lcom/ironsource/D6;->b:LoN0;

    invoke-virtual {v0, p1, v1}, Lcom/ironsource/ob;->a(LnN0;LoN0;)V

    return-void
.end method

.method public b()LoN0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/D6;->b:LoN0;

    return-object v0
.end method

.method public b(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    .line 3
    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdDisplayFailed on shown state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 4
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public c()Lcom/ironsource/k0;
    .locals 2

    .line 2
    new-instance v0, Lcom/ironsource/k0$a;

    const-string v1, "ad is shown"

    invoke-direct {v0, v1}, Lcom/ironsource/k0$a;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public loadAd()V
    .locals 6

    new-instance v1, LnN0;

    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "toString(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v2}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x275

    const-string v4, "Load is called while ad is shown"

    invoke-direct {v1, v3, v0, v2, v4}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    const/4 v4, 0x2

    const/4 v5, 0x0

    const-wide/16 v2, 0x0

    invoke-static/range {v0 .. v5}, Lcom/ironsource/ob;->a(Lcom/ironsource/ob;LnN0;JILjava/lang/Object;)V

    return-void
.end method

.method public onAdClicked()V
    .locals 5

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v1}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/D6;->b:LoN0;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "onAdClicked adInfo: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v1, v2, v3, v4, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v0

    new-instance v1, LbJ;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LbJ;-><init>(Lcom/ironsource/D6;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdClosed()V
    .locals 5

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v1}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/D6;->b:LoN0;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "onAdClosed adInfo: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v1, v2, v3, v4, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    sget-object v1, Lcom/ironsource/w6$a;->b:Lcom/ironsource/w6$a;

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->a(Lcom/ironsource/w6$a;)V

    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v0

    new-instance v1, LbJ;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LbJ;-><init>(Lcom/ironsource/D6;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdDisplayed(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdDisplayed on shown state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdInfoChanged(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdInfoChanged on shown state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoadFailed(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdLoadFailed on shown state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoaded(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/D6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdLoaded on shown state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method
