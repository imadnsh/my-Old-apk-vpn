.class public final Lcom/ironsource/ue;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/U;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ironsource/U<",
        "LKI1;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/yg;

.field private final b:LOI1;


# direct methods
.method public constructor <init>(Lcom/ironsource/yg;LOI1;)V
    .locals 1

    const-string v0, "threadManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "publisherListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/ue;->a:Lcom/ironsource/yg;

    iput-object p2, p0, Lcom/ironsource/ue;->b:LOI1;

    return-void
.end method

.method private static final a(LKI1;Lcom/ironsource/ue;)V
    .locals 4

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 4
    iget-object v1, p0, LKI1;->a:Lcom/ironsource/qe;

    .line 5
    invoke-virtual {v1}, Lcom/ironsource/qe;->b()LLI1;

    move-result-object v1

    .line 6
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "RewardedAdLoaderListener.onRewardedAdLoaded adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 8
    iget-object p1, p1, Lcom/ironsource/ue;->b:LOI1;

    invoke-interface {p1, p0}, LOI1;->onRewardedAdLoaded(LKI1;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/ue;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    .line 11
    iget-object p0, p0, Lcom/ironsource/ue;->b:LOI1;

    invoke-interface {p0, p1}, LOI1;->onRewardedAdLoadFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public static synthetic b(LKI1;Lcom/ironsource/ue;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/ue;->a(LKI1;Lcom/ironsource/ue;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/ue;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/ue;->a(Lcom/ironsource/ue;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method


# virtual methods
.method public a(LKI1;)V
    .locals 3

    const-string v0, "adObject"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/ue;->a:Lcom/ironsource/yg;

    new-instance v1, LFA2;

    const/16 v2, 0x13

    invoke-direct {v1, v2, p1, p0}, LFA2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "RewardedAdLoaderListener.onRewardedAdLoadFailed error: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 10
    iget-object v0, p0, Lcom/ironsource/ue;->a:Lcom/ironsource/yg;

    new-instance v1, LFA2;

    const/16 v2, 0x12

    invoke-direct {v1, v2, p0, p1}, LFA2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LKI1;

    invoke-virtual {p0, p1}, Lcom/ironsource/ue;->a(LKI1;)V

    return-void
.end method
