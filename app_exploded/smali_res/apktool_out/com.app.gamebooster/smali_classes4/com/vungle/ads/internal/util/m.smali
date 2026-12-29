.class public final Lcom/vungle/ads/internal/util/m;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/vungle/ads/internal/ui/m;


# instance fields
.field public final a:Lcom/vungle/ads/internal/util/u;

.field public final b:Lcom/vungle/ads/internal/ui/m;


# direct methods
.method public constructor <init>(Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/ui/m;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/vungle/ads/internal/util/m;->a:Lcom/vungle/ads/internal/util/u;

    iput-object p2, p0, Lcom/vungle/ads/internal/util/m;->b:Lcom/vungle/ads/internal/ui/m;

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 6

    iget-object v4, p0, Lcom/vungle/ads/internal/util/m;->a:Lcom/vungle/ads/internal/util/u;

    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->DEEPLINK_OPEN_ATTEMPTED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    const-string v2, "result="

    invoke-static {v2}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    if-eqz p1, :cond_0

    const-string v3, "opened"

    goto :goto_0

    :cond_0
    const-string v3, "failed"

    :goto_0
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const-wide/16 v2, 0x0

    invoke-virtual/range {v0 .. v5}, Lcom/vungle/ads/internal/AnalyticsClient;->c(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;JLcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    iget-object v0, p0, Lcom/vungle/ads/internal/util/m;->b:Lcom/vungle/ads/internal/ui/m;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1}, Lcom/vungle/ads/internal/ui/m;->a(Z)V

    :cond_1
    return-void
.end method
