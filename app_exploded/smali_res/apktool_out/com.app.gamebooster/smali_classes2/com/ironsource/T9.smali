.class public final Lcom/ironsource/T9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/U;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/ironsource/U<",
        "LJy0;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/yg;

.field private final b:LNy0;


# direct methods
.method public constructor <init>(Lcom/ironsource/yg;LNy0;)V
    .locals 1

    const-string v0, "threadManager"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "publisherListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/T9;->a:Lcom/ironsource/yg;

    iput-object p2, p0, Lcom/ironsource/T9;->b:LNy0;

    return-void
.end method

.method private static final a(LJy0;Lcom/ironsource/T9;)V
    .locals 4

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 4
    iget-object v1, p0, LJy0;->a:Lcom/ironsource/P9;

    .line 5
    invoke-virtual {v1}, Lcom/ironsource/P9;->b()LKy0;

    move-result-object v1

    .line 6
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "InterstitialAdLoaderListener.onInterstitialAdLoaded adInfo: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 8
    iget-object p1, p1, Lcom/ironsource/T9;->b:LNy0;

    invoke-interface {p1, p0}, LNy0;->onInterstitialAdLoaded(LJy0;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/T9;)V
    .locals 3

    .line 10
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "InterstitialAdLoaderListener.onInterstitialAdLoadFailed error: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 11
    iget-object p1, p1, Lcom/ironsource/T9;->b:LNy0;

    invoke-interface {p1, p0}, LNy0;->onInterstitialAdLoadFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public static synthetic b(LJy0;Lcom/ironsource/T9;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/T9;->a(LJy0;Lcom/ironsource/T9;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/T9;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/T9;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/T9;)V

    return-void
.end method


# virtual methods
.method public a(LJy0;)V
    .locals 3

    const-string v0, "adObject"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/ironsource/T9;->a:Lcom/ironsource/yg;

    new-instance v1, LQI1;

    const/16 v2, 0xd

    invoke-direct {v1, v2, p1, p0}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    iget-object v0, p0, Lcom/ironsource/T9;->a:Lcom/ironsource/yg;

    new-instance v1, LQI1;

    const/16 v2, 0xe

    invoke-direct {v1, v2, p1, p0}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public bridge synthetic a(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, LJy0;

    invoke-virtual {p0, p1}, Lcom/ironsource/T9;->a(LJy0;)V

    return-void
.end method
