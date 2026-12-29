.class public final Lcom/vungle/ads/internal/m0;
.super Lcom/vungle/ads/internal/u;
.source "SourceFile"


# instance fields
.field public final q:Lcom/vungle/ads/VungleAdSize;

.field public volatile r:Lcom/vungle/ads/VungleAdSize;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/vungle/ads/VungleAdSize;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adSize"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/vungle/ads/internal/u;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    return-void
.end method


# virtual methods
.method public final a(Lcom/vungle/ads/internal/presenter/b;)Lcom/vungle/ads/internal/l0;
    .locals 1

    const-string v0, "adPlayCallback"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/vungle/ads/internal/l0;

    invoke-direct {v0, p1, p0}, Lcom/vungle/ads/internal/l0;-><init>(Lcom/vungle/ads/internal/presenter/b;Lcom/vungle/ads/internal/m0;)V

    return-object v0
.end method

.method public final a(Lcom/vungle/ads/internal/model/m0;)V
    .locals 6

    const-string v0, "advertisement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-super {p0, p1}, Lcom/vungle/ads/internal/u;->a(Lcom/vungle/ads/internal/model/m0;)V

    .line 5
    const-string v0, "req="

    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 6
    iget-object v1, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v1}, Lcom/vungle/ads/VungleAdSize;->getWidth()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x78

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v2}, Lcom/vungle/ads/VungleAdSize;->getHeight()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " resp="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/m0;->d()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/m0;->a()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, " adaptW="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v2}, Lcom/vungle/ads/VungleAdSize;->isAdaptiveWidth$vungle_ads_release()Z

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, " adaptH="

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v2}, Lcom/vungle/ads/VungleAdSize;->isAdaptiveHeight$vungle_ads_release()Z

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 7
    iget-object v2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v2}, Lcom/vungle/ads/VungleAdSize;->isAdaptiveWidth$vungle_ads_release()Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v2}, Lcom/vungle/ads/VungleAdSize;->isAdaptiveHeight$vungle_ads_release()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->d()Landroid/content/Context;

    move-result-object v2

    .line 9
    invoke-static {v2}, Lcom/vungle/ads/internal/util/c0;->a(Landroid/content/Context;)Lkotlin/Pair;

    move-result-object v2

    .line 10
    iget-object v3, v2, Lkotlin/Pair;->a:Ljava/lang/Object;

    .line 11
    check-cast v3, Ljava/lang/Number;

    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    move-result v3

    .line 12
    iget-object v2, v2, Lkotlin/Pair;->b:Ljava/lang/Object;

    .line 13
    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    move-result v2

    .line 14
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " device="

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 15
    iget-object v4, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v4}, Lcom/vungle/ads/VungleAdSize;->isAdaptiveWidth$vungle_ads_release()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/m0;->d()I

    move-result v4

    goto :goto_0

    :cond_1
    iget-object v4, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v4}, Lcom/vungle/ads/VungleAdSize;->getWidth()I

    move-result v4

    .line 16
    :goto_0
    iget-object v5, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v5}, Lcom/vungle/ads/VungleAdSize;->isAdaptiveHeight$vungle_ads_release()Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/m0;->a()I

    move-result p1

    goto :goto_1

    :cond_2
    iget-object p1, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {p1}, Lcom/vungle/ads/VungleAdSize;->getHeight()I

    move-result p1

    .line 17
    :goto_1
    invoke-static {v3, v4}, Ljava/lang/Math;->min(II)I

    move-result v3

    .line 18
    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    .line 19
    iget-object v2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v2}, Lcom/vungle/ads/VungleAdSize;->isAdaptiveHeight$vungle_ads_release()Z

    move-result v2

    if-eqz v2, :cond_3

    iget-object v2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v2}, Lcom/vungle/ads/VungleAdSize;->getHeight()I

    move-result v2

    if-lez v2, :cond_3

    .line 20
    iget-object v2, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    invoke-virtual {v2}, Lcom/vungle/ads/VungleAdSize;->getHeight()I

    move-result v2

    invoke-static {v2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    .line 21
    :cond_3
    new-instance v2, Lcom/vungle/ads/VungleAdSize;

    invoke-direct {v2, v3, p1}, Lcom/vungle/ads/VungleAdSize;-><init>(II)V

    iput-object v2, p0, Lcom/vungle/ads/internal/m0;->r:Lcom/vungle/ads/VungleAdSize;

    .line 22
    :cond_4
    invoke-virtual {p0}, Lcom/vungle/ads/internal/m0;->k()Lcom/vungle/ads/VungleAdSize;

    move-result-object p1

    .line 23
    const-string v2, " final="

    .line 24
    invoke-static {v0, v2}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 25
    invoke-virtual {p1}, Lcom/vungle/ads/VungleAdSize;->getWidth()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lcom/vungle/ads/VungleAdSize;->getHeight()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 26
    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    .line 27
    new-instance v1, Lcom/vungle/ads/internal/m2;

    sget-object v2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->BANNER_SIZE_NEGOTIATED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v1, v2}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    .line 28
    invoke-virtual {p0}, Lcom/vungle/ads/internal/u;->e()Lcom/vungle/ads/internal/util/u;

    move-result-object v2

    .line 29
    invoke-virtual {v0, v1, v2, p1}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-void
.end method

.method public final a(Lcom/vungle/ads/VungleAdSize;)Z
    .locals 0

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/vungle/ads/VungleAdSize;->isValidSize$vungle_ads_release()Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final a(Lcom/vungle/ads/internal/model/w3;)Z
    .locals 1

    const-string v0, "placement"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/w3;->e()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/w3;->h()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p1}, Lcom/vungle/ads/internal/model/w3;->f()Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final b()Lcom/vungle/ads/VungleAdSize;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    return-object v0
.end method

.method public final k()Lcom/vungle/ads/VungleAdSize;
    .locals 1

    iget-object v0, p0, Lcom/vungle/ads/internal/m0;->r:Lcom/vungle/ads/VungleAdSize;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/vungle/ads/internal/m0;->q:Lcom/vungle/ads/VungleAdSize;

    :cond_0
    return-object v0
.end method
