.class public abstract Lcom/vungle/ads/internal/a1;
.super Lcom/vungle/ads/internal/u;
.source "SourceFile"


# instance fields
.field public q:Ljava/lang/ref/WeakReference;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/u;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/a1;Lcom/vungle/ads/internal/z0;Lcom/vungle/ads/internal/model/m0;Lcom/vungle/ads/internal/model/w3;)V
    .locals 3

    .line 17
    iget-object v0, p0, Lcom/vungle/ads/internal/a1;->q:Ljava/lang/ref/WeakReference;

    if-eqz v0, :cond_0

    .line 18
    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    if-nez v0, :cond_1

    :cond_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->d()Landroid/content/Context;

    move-result-object v0

    :cond_1
    const-string v1, "playContext?.get() ?: context"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    new-instance v1, Lcom/vungle/ads/internal/presenter/a;

    invoke-direct {v1, p1, p3}, Lcom/vungle/ads/internal/presenter/a;-><init>(Lcom/vungle/ads/internal/presenter/b;Lcom/vungle/ads/internal/model/w3;)V

    .line 20
    invoke-virtual {p0}, Lcom/vungle/ads/internal/a1;->k()Lcom/vungle/ads/internal/presenter/e0;

    move-result-object p1

    .line 21
    new-instance v2, Lcom/vungle/ads/internal/x0;

    invoke-direct {v2, p2, p3, p1}, Lcom/vungle/ads/internal/x0;-><init>(Lcom/vungle/ads/internal/model/m0;Lcom/vungle/ads/internal/model/w3;Lcom/vungle/ads/internal/presenter/e0;)V

    .line 22
    sget-object p1, Lcom/vungle/ads/internal/ui/l;->i:Lcom/vungle/ads/internal/x0;

    invoke-static {v2}, Lcom/vungle/ads/internal/ui/a;->a(Lcom/vungle/ads/internal/x0;)V

    .line 23
    invoke-static {v1}, Lcom/vungle/ads/internal/ui/a;->a(Lcom/vungle/ads/internal/presenter/a;)V

    .line 24
    invoke-virtual {p3}, Lcom/vungle/ads/internal/model/w3;->b()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, Lcom/vungle/ads/internal/model/m0;->h()Ljava/lang/String;

    move-result-object p2

    invoke-static {v0, p1, p2}, Lcom/vungle/ads/internal/ui/a;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    move-result-object p1

    .line 25
    sget-object p2, Lcom/vungle/ads/internal/util/d;->f:Lcom/vungle/ads/internal/util/d;

    invoke-static {}, Lcom/vungle/ads/internal/util/a;->a()Z

    move-result p2

    if-nez p2, :cond_2

    .line 26
    sget-boolean p2, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string p2, "FullscreenAdInternal"

    const-string p3, "The ad activity is in background on play, log AD_VISIBILITY_INVISIBLE."

    invoke-static {p2, p3}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    .line 27
    const-string p2, "ad_invisible_logged"

    const/4 p3, 0x1

    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    .line 28
    sget-object p2, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 29
    new-instance p3, Lcom/vungle/ads/internal/m2;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->AD_VISIBILITY:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {p3, v1}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    const-wide/16 v1, 0x1

    .line 30
    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-virtual {p3, v1}, Lcom/vungle/ads/internal/m2;->a(Ljava/lang/Long;)V

    .line 31
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->e()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    const/4 v2, 0x4

    .line 32
    invoke-static {p2, p3, v1, v2}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;I)V

    .line 33
    :cond_2
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->g()Lcom/vungle/ads/internal/s1;

    move-result-object p2

    invoke-virtual {p2}, Lcom/vungle/ads/internal/s1;->d()V

    .line 34
    sget-object p2, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->g()Lcom/vungle/ads/internal/s1;

    move-result-object p3

    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->e()Lcom/vungle/ads/internal/util/u;

    move-result-object v1

    invoke-static {p2, p3, v1}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/s1;Lcom/vungle/ads/internal/util/u;)V

    .line 35
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->h()Lcom/vungle/ads/internal/s1;

    move-result-object p0

    invoke-virtual {p0}, Lcom/vungle/ads/internal/s1;->e()V

    const/4 p0, 0x0

    .line 36
    invoke-static {v0, p0, p1, p0}, Lcom/vungle/ads/internal/util/a;->a(Landroid/content/Context;Landroid/content/Intent;Landroid/content/Intent;Lcom/vungle/ads/internal/ui/m;)Z

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/vungle/ads/BaseFullscreenAd$play$2;)V
    .locals 4

    const-string v0, "adPlayCallback"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->g()Lcom/vungle/ads/internal/s1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/vungle/ads/internal/s1;->e()V

    if-eqz p1, :cond_0

    .line 3
    new-instance v0, Ljava/lang/ref/WeakReference;

    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 4
    :goto_0
    iput-object v0, p0, Lcom/vungle/ads/internal/a1;->q:Ljava/lang/ref/WeakReference;

    const/4 p1, 0x1

    .line 5
    invoke-virtual {p0, p1}, Lcom/vungle/ads/internal/u;->a(Z)Lcom/vungle/ads/VungleError;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 6
    invoke-interface {p2, p1}, Lcom/vungle/ads/internal/presenter/b;->onFailure(Lcom/vungle/ads/VungleError;)V

    .line 7
    invoke-virtual {p1}, Lcom/vungle/ads/VungleError;->getCode()I

    move-result p1

    invoke-virtual {p0, p1}, Lcom/vungle/ads/internal/u;->a(I)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 8
    sget-object p1, Lcom/vungle/ads/internal/h;->g:Lcom/vungle/ads/internal/a;

    invoke-virtual {p0, p1}, Lcom/vungle/ads/internal/u;->a(Lcom/vungle/ads/internal/h;)V

    :cond_1
    return-void

    .line 9
    :cond_2
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->c()Lcom/vungle/ads/internal/model/m0;

    move-result-object p1

    .line 10
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->f()Lcom/vungle/ads/internal/model/w3;

    move-result-object v0

    if-eqz p1, :cond_4

    if-nez v0, :cond_3

    goto :goto_1

    .line 11
    :cond_3
    new-instance v1, Lcom/vungle/ads/internal/z0;

    invoke-direct {v1, p2, p0}, Lcom/vungle/ads/internal/z0;-><init>(Lcom/vungle/ads/BaseFullscreenAd$play$2;Lcom/vungle/ads/internal/a1;)V

    .line 12
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->a()V

    .line 13
    sget-object p2, Lcom/vungle/ads/internal/util/a0;->a:Landroid/os/Handler;

    new-instance p2, Lcom/vungle/ads/internal/y0;

    invoke-direct {p2, p0, v1, p1, v0}, Lcom/vungle/ads/internal/y0;-><init>(Lcom/vungle/ads/internal/a1;Lcom/vungle/ads/internal/z0;Lcom/vungle/ads/internal/model/m0;Lcom/vungle/ads/internal/model/w3;)V

    invoke-static {p2}, Lcom/vungle/ads/internal/util/a0;->a(Lte0;)V

    return-void

    .line 14
    :cond_4
    :goto_1
    new-instance v1, Lcom/vungle/ads/AdNotLoadedCantPlay;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Ad or Placement is null: pl="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " adv="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Lcom/vungle/ads/AdNotLoadedCantPlay;-><init>(Ljava/lang/String;)V

    .line 15
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->e()Lcom/vungle/ads/internal/util/u;

    move-result-object p1

    invoke-virtual {v1, p1}, Lcom/vungle/ads/VungleError;->setLogEntry$vungle_ads_release(Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/VungleError;

    move-result-object p1

    invoke-virtual {p1}, Lcom/vungle/ads/VungleError;->logError$vungle_ads_release()Lcom/vungle/ads/VungleError;

    move-result-object p1

    .line 16
    invoke-interface {p2, p1}, Lcom/vungle/ads/internal/presenter/b;->onFailure(Lcom/vungle/ads/VungleError;)V

    return-void
.end method

.method public final a(Lcom/vungle/ads/VungleAdSize;)Z
    .locals 0

    .line 1
    const/4 p1, 0x1

    return p1
.end method

.method public final b()Lcom/vungle/ads/VungleAdSize;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public k()Lcom/vungle/ads/internal/presenter/e0;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method
