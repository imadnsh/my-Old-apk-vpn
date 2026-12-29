.class public final Lcom/ironsource/C6;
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

    iput-object p1, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    iput-object p2, p0, Lcom/ironsource/C6;->b:LoN0;

    return-void
.end method

.method private final a(LnN0;LoN0;)Lcom/ironsource/E6;
    .locals 2

    .line 6
    sget-object v0, Lcom/ironsource/q5;->a:Lcom/ironsource/q5;

    sget-object v1, Lcom/ironsource/sg;->a:Lcom/ironsource/sg;

    invoke-virtual {v1, p1}, Lcom/ironsource/sg;->a(LnN0;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/q5;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 7
    new-instance p1, Lcom/ironsource/A6;

    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->j()Lcom/ironsource/E4;

    move-result-object v1

    invoke-direct {p1, v0, p2, v1}, Lcom/ironsource/A6;-><init>(Lcom/ironsource/ob;LoN0;Lcom/ironsource/E4;)V

    return-object p1

    .line 8
    :cond_0
    new-instance p1, Lcom/ironsource/w6;

    iget-object p2, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    sget-object v0, Lcom/ironsource/w6$a;->d:Lcom/ironsource/w6$a;

    invoke-direct {p1, p2, v0}, Lcom/ironsource/w6;-><init>(Lcom/ironsource/ob;Lcom/ironsource/w6$a;)V

    return-object p1
.end method

.method private static final a(Lcom/ironsource/C6;LoN0;)V
    .locals 0

    .line 10
    iget-object p0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {p0}, Lcom/ironsource/ob;->k()Lcom/ironsource/pb;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Lcom/ironsource/pb;->onAdDisplayed(LoN0;)V

    :cond_0
    return-void
.end method

.method public static synthetic b(Lcom/ironsource/C6;LoN0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/C6;->a(Lcom/ironsource/C6;LoN0;)V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 9
    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdExpired on showing state"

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
    iget-object p2, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {p2}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object p2

    invoke-virtual {p2}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "toString(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x276

    .line 4
    const-string v2, "Ad is already showing"

    invoke-direct {p1, v1, p2, v0, v2}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    iget-object p2, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    iget-object v0, p0, Lcom/ironsource/C6;->b:LoN0;

    invoke-virtual {p2, p1, v0}, Lcom/ironsource/ob;->a(LnN0;LoN0;)V

    return-void
.end method

.method public a(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    .line 12
    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdFailedWhileShown on showing state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 13
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public b()LoN0;
    .locals 1

    .line 5
    iget-object v0, p0, Lcom/ironsource/C6;->b:LoN0;

    return-object v0
.end method

.method public b(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/C6;->b:LoN0;

    invoke-direct {p0, p1, v0}, Lcom/ironsource/C6;->a(LnN0;LoN0;)Lcom/ironsource/E6;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {v1, v0}, Lcom/ironsource/ob;->a(Lcom/ironsource/E6;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    iget-object v1, p0, Lcom/ironsource/C6;->b:LoN0;

    invoke-virtual {v0, p1, v1}, Lcom/ironsource/ob;->a(LnN0;LoN0;)V

    return-void
.end method

.method public c()Lcom/ironsource/k0;
    .locals 2

    new-instance v0, Lcom/ironsource/k0$a;

    const-string v1, "ad is showing"

    invoke-direct {v0, v1}, Lcom/ironsource/k0$a;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public loadAd()V
    .locals 6

    new-instance v1, LnN0;

    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->e()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "toString(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {v2}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x275

    const-string v4, "Load is called while ad is showing"

    invoke-direct {v1, v3, v0, v2, v4}, LnN0;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    const/4 v4, 0x2

    const/4 v5, 0x0

    const-wide/16 v2, 0x0

    invoke-static/range {v0 .. v5}, Lcom/ironsource/ob;->a(Lcom/ironsource/ob;LnN0;JILjava/lang/Object;)V

    return-void
.end method

.method public onAdClicked()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdClicked on showing state"

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdClosed()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdClosed on showing state"

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdDisplayed(LoN0;)V
    .locals 5

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v0

    new-instance v1, LoN0;

    iget-object v2, p0, Lcom/ironsource/C6;->b:LoN0;

    iget-object v2, v2, LoN0;->f:Ljava/lang/String;

    if-nez v2, :cond_0

    const-string v2, ""

    :cond_0
    invoke-direct {v1, p1, v2}, LoN0;-><init>(LoN0;Ljava/lang/String;)V

    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAdDisplayed adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v0, v2, v3, v4, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/Gg;->d()V

    iget-object p1, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    new-instance v2, Lcom/ironsource/D6;

    invoke-direct {v2, p1, v1}, Lcom/ironsource/D6;-><init>(Lcom/ironsource/ob;LoN0;)V

    invoke-virtual {p1, v2}, Lcom/ironsource/ob;->a(Lcom/ironsource/E6;)V

    new-instance p1, Ll;

    const/16 v2, 0x14

    invoke-direct {p1, v2, p0, v1}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, p1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdInfoChanged(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdInfoChanged on showing state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoadFailed(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdLoadFailed on showing state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoaded(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/C6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdLoaded on showing state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method
