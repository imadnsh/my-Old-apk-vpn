.class public final Lcom/vungle/ads/internal/bidding/g;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Lte0;

.field public c:Lcom/vungle/ads/internal/m2;

.field public d:I

.field public final e:LtB0;

.field public f:J


# direct methods
.method public constructor <init>(Landroid/content/Context;Lte0;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "currentTimeMillis"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/bidding/g;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/vungle/ads/internal/bidding/g;->b:Lte0;

    new-instance p1, Lcom/vungle/ads/internal/m2;

    sget-object p2, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->BID_TOKEN_REQUESTED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {p1, p2}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    iput-object p1, p0, Lcom/vungle/ads/internal/bidding/g;->c:Lcom/vungle/ads/internal/m2;

    sget-object p1, Lcom/vungle/ads/internal/bidding/f;->a:Lcom/vungle/ads/internal/bidding/f;

    invoke-static {p1}, LpY0;->c(Lkotlin/jvm/functions/Function1;)LXB0;

    move-result-object p1

    iput-object p1, p0, Lcom/vungle/ads/internal/bidding/g;->e:LtB0;

    sget-object p1, Lcom/vungle/ads/internal/util/d;->f:Lcom/vungle/ads/internal/util/d;

    new-instance p1, Lcom/vungle/ads/internal/bidding/b;

    invoke-direct {p1, p0}, Lcom/vungle/ads/internal/bidding/b;-><init>(Lcom/vungle/ads/internal/bidding/g;)V

    invoke-static {p1}, Lcom/vungle/ads/internal/util/a;->a(Lcom/vungle/ads/internal/util/b;)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 7

    iget-object v0, p0, Lcom/vungle/ads/internal/bidding/g;->a:Landroid/content/Context;

    sget-object v1, LOM0;->a:LOM0;

    new-instance v2, Lcom/vungle/ads/internal/bidding/e;

    invoke-direct {v2, v0}, Lcom/vungle/ads/internal/bidding/e;-><init>(Landroid/content/Context;)V

    invoke-static {v1, v2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/vungle/ads/internal/network/VungleApiClient;

    sget-object v1, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->v()Z

    move-result v1

    xor-int/lit8 v1, v1, 0x1

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->d()Z

    move-result v2

    invoke-virtual {v0, v1, v2}, Lcom/vungle/ads/internal/network/VungleApiClient;->a(ZZ)Lcom/vungle/ads/internal/model/y1;

    move-result-object v0

    new-instance v1, Lcom/vungle/ads/internal/model/c4;

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/y1;->a()Lcom/vungle/ads/internal/model/p3;

    move-result-object v2

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/y1;->d()Lcom/vungle/ads/internal/model/x1;

    move-result-object v3

    invoke-virtual {v0}, Lcom/vungle/ads/internal/model/y1;->b()Lcom/vungle/ads/internal/model/r1;

    move-result-object v4

    new-instance v5, Lcom/vungle/ads/internal/model/z3;

    invoke-static {}, Lcom/vungle/ads/internal/network/h0;->d()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v5, v0}, Lcom/vungle/ads/internal/model/z3;-><init>(Ljava/lang/String;)V

    iget v6, p0, Lcom/vungle/ads/internal/bidding/g;->d:I

    invoke-direct/range {v1 .. v6}, Lcom/vungle/ads/internal/model/c4;-><init>(Lcom/vungle/ads/internal/model/p3;Lcom/vungle/ads/internal/model/x1;Lcom/vungle/ads/internal/model/r1;Lcom/vungle/ads/internal/model/z3;I)V

    iget-object v0, p0, Lcom/vungle/ads/internal/bidding/g;->e:LtB0;

    iget-object v2, v0, LtB0;->b:Lyj1;

    const-class v3, Lcom/vungle/ads/internal/model/c4;

    invoke-static {v3}, LIF1;->d(Ljava/lang/Class;)LzF0;

    move-result-object v3

    invoke-static {v2, v3}, LpY0;->F(Lyj1;LzF0;)LyF0;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LtB0;->c(LyF0;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final b()Lcom/vungle/ads/internal/bidding/d;
    .locals 7

    const-string v0, ""

    const-string v1, "After conversion: "

    const-string v2, "6:"

    iget v3, p0, Lcom/vungle/ads/internal/bidding/g;->d:I

    add-int/lit8 v3, v3, 0x1

    iput v3, p0, Lcom/vungle/ads/internal/bidding/g;->d:I

    sget-object v3, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    iget-object v4, p0, Lcom/vungle/ads/internal/bidding/g;->c:Lcom/vungle/ads/internal/m2;

    const/4 v5, 0x0

    const/4 v6, 0x6

    invoke-static {v3, v4, v5, v6}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/AnalyticsClient;Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;I)V

    :try_start_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/bidding/g;->a()Ljava/lang/String;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    sget-boolean v4, Lcom/vungle/ads/internal/util/w;->a:Z

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "BidToken: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "BidTokenEncoder"

    invoke-static {v5, v4}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_1
    invoke-static {v3}, Lcom/vungle/ads/internal/util/s;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v5, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v1, Lcom/vungle/ads/internal/bidding/d;

    invoke-direct {v1, v2, v0}, Lcom/vungle/ads/internal/bidding/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object v1

    :catchall_0
    move-exception v1

    const-string v2, "Fail to gzip token data. "

    invoke-static {v2}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/vungle/ads/GzipEncodeError;

    invoke-direct {v2, v1}, Lcom/vungle/ads/GzipEncodeError;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    new-instance v2, Lcom/vungle/ads/internal/bidding/d;

    invoke-direct {v2, v0, v1}, Lcom/vungle/ads/internal/bidding/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :catchall_1
    move-exception v1

    const-string v2, "Failed to encode TokenParameters. "

    invoke-static {v2}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v1}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/vungle/ads/JsonEncodeError;

    invoke-direct {v2, v1}, Lcom/vungle/ads/JsonEncodeError;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Lcom/vungle/ads/VungleError;->logErrorNoReturnValue$vungle_ads_release()V

    new-instance v2, Lcom/vungle/ads/internal/bidding/d;

    invoke-direct {v2, v0, v1}, Lcom/vungle/ads/internal/bidding/d;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-object v2
.end method

.method public final c()V
    .locals 2

    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "BidTokenEncoder"

    const-string v1, "BidTokenEncoder#onBackground()"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lcom/vungle/ads/internal/bidding/g;->b:Lte0;

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    iput-wide v0, p0, Lcom/vungle/ads/internal/bidding/g;->f:J

    return-void
.end method

.method public final d()V
    .locals 6

    sget-boolean v0, Lcom/vungle/ads/internal/util/w;->a:Z

    const-string v0, "BidTokenEncoder"

    const-string v1, "BidTokenEncoder#onForeground()"

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/util/v;->a(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lcom/vungle/ads/internal/ConfigManager;->q()J

    move-result-wide v0

    iget-object v2, p0, Lcom/vungle/ads/internal/bidding/g;->b:Lte0;

    invoke-interface {v2}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    iget-wide v4, p0, Lcom/vungle/ads/internal/bidding/g;->f:J

    add-long/2addr v4, v0

    cmp-long v0, v2, v4

    if-lez v0, :cond_0

    const/4 v0, 0x0

    iput v0, p0, Lcom/vungle/ads/internal/bidding/g;->d:I

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcom/vungle/ads/internal/bidding/g;->f:J

    :cond_0
    return-void
.end method
