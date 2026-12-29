.class public final Lcom/ironsource/A6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/E6;


# instance fields
.field private final a:Lcom/ironsource/ob;

.field private b:LoN0;

.field private final c:Lcom/ironsource/E4;

.field private final d:J


# direct methods
.method public constructor <init>(Lcom/ironsource/ob;LoN0;Lcom/ironsource/E4;)V
    .locals 1

    const-string v0, "adInternal"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInfo"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeProvider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    iput-object p2, p0, Lcom/ironsource/A6;->b:LoN0;

    iput-object p3, p0, Lcom/ironsource/A6;->c:Lcom/ironsource/E4;

    invoke-interface {p3}, Lcom/ironsource/E4;->a()J

    move-result-wide p1

    iput-wide p1, p0, Lcom/ironsource/A6;->d:J

    return-void
.end method

.method private static final a(Lcom/ironsource/A6;LoN0;)V
    .locals 0

    .line 7
    iget-object p0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {p0}, Lcom/ironsource/ob;->k()Lcom/ironsource/pb;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Lcom/ironsource/pb;->onAdInfoChanged(LoN0;)V

    :cond_0
    return-void
.end method

.method public static synthetic b(Lcom/ironsource/A6;LoN0;)V
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lcom/ironsource/A6;->a(Lcom/ironsource/A6;LoN0;)V

    return-void
.end method

.method private final d()J
    .locals 4

    iget-object v0, p0, Lcom/ironsource/A6;->c:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    iget-wide v2, p0, Lcom/ironsource/A6;->d:J

    sub-long/2addr v0, v2

    return-wide v0
.end method


# virtual methods
.method public a()V
    .locals 5

    .line 5
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {v1}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x2

    const-string v4, "onAdExpired"

    invoke-static {v1, v4, v2, v3, v2}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    sget-object v1, Lcom/ironsource/w6$a;->c:Lcom/ironsource/w6$a;

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->a(Lcom/ironsource/w6$a;)V

    return-void
.end method

.method public a(Landroid/app/Activity;Ljava/lang/String;)V
    .locals 3

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {v1}, Lcom/ironsource/ob;->d()LmN0;

    move-result-object v1

    invoke-virtual {v0, v1, p2}, Lcom/ironsource/x0;->a(LmN0;Ljava/lang/String;)Lcom/ironsource/Cd;

    move-result-object v0

    .line 2
    new-instance v1, LoN0;

    iget-object v2, p0, Lcom/ironsource/A6;->b:LoN0;

    invoke-direct {v1, v2, p2}, LoN0;-><init>(LoN0;Ljava/lang/String;)V

    iput-object v1, p0, Lcom/ironsource/A6;->b:LoN0;

    .line 3
    iget-object p2, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    new-instance v2, Lcom/ironsource/C6;

    invoke-direct {v2, p2, v1}, Lcom/ironsource/C6;-><init>(Lcom/ironsource/ob;LoN0;)V

    invoke-virtual {p2, v2}, Lcom/ironsource/ob;->a(Lcom/ironsource/E6;)V

    .line 4
    iget-object p2, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {p2}, Lcom/ironsource/ob;->c()Lcom/ironsource/t6;

    move-result-object p2

    invoke-virtual {p2, p1, v0}, Lcom/ironsource/t6;->a(Landroid/app/Activity;Lcom/ironsource/Cd;)V

    return-void
.end method

.method public a(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    .line 9
    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdFailedWhileShown on loaded state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 10
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public b()LoN0;
    .locals 1

    .line 2
    iget-object v0, p0, Lcom/ironsource/A6;->b:LoN0;

    return-object v0
.end method

.method public b(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    .line 4
    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdDisplayFailed on loaded state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public c()Lcom/ironsource/k0;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->l()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->g()Lcom/ironsource/F7;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {v1}, Lcom/ironsource/ob;->h()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ironsource/F7;->a(Ljava/lang/String;)Lcom/ironsource/V3;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/V3;->d()Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lcom/ironsource/k0$a;->c:Lcom/ironsource/k0$a$a;

    invoke-virtual {v0}, Lcom/ironsource/V3;->e()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ironsource/k0$a$a;->a(Ljava/lang/String;)Lcom/ironsource/k0$a;

    move-result-object v0

    return-object v0

    :cond_0
    sget-object v0, Lcom/ironsource/k0$b;->a:Lcom/ironsource/k0$b;

    return-object v0
.end method

.method public loadAd()V
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/A6;->d()J

    move-result-wide v0

    iget-object v2, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {v2}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v2

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/ironsource/Gg;->a(Ljava/lang/Long;)V

    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    iget-object v1, p0, Lcom/ironsource/A6;->b:LoN0;

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->a(LoN0;)V

    return-void
.end method

.method public onAdClicked()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdClicked on loaded state"

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdClosed()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    const-string v1, "onAdClosed on loaded state"

    invoke-virtual {v0, v1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdDisplayed(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdDisplayed on loaded state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdInfoChanged(LoN0;)V
    .locals 5

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {v0}, Lcom/ironsource/ob;->f()Lcom/ironsource/x0;

    move-result-object v0

    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "onAdInfoChanged adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x2

    invoke-static {v0, v2, v3, v4, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/A6;->b:LoN0;

    invoke-virtual {v1, v2, p1}, Lcom/ironsource/Gg;->a(LoN0;LoN0;)V

    iput-object p1, p0, Lcom/ironsource/A6;->b:LoN0;

    new-instance v1, Ll;

    const/4 v2, 0x0

    invoke-direct {v1, v2, p0, p1}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/Kb;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdLoadFailed(LnN0;)V
    .locals 2

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    invoke-virtual {p1}, LnN0;->a()Ljava/lang/String;

    move-result-object p1

    const-string v1, "onAdLoadFailed on loaded state with error: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method

.method public onAdLoaded(LoN0;)V
    .locals 1

    const-string v0, "adInfo"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lcom/ironsource/A6;->a:Lcom/ironsource/ob;

    const-string v0, "onAdLoaded on loaded state"

    invoke-virtual {p1, v0}, Lcom/ironsource/ob;->b(Ljava/lang/String;)V

    return-void
.end method
