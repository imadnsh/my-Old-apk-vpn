.class public abstract Lcom/vungle/ads/internal/embeddedbrowser/g0;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/d0;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;)Lcom/vungle/ads/internal/embeddedbrowser/x;
    .locals 3

    const-string v0, "resolution"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/c0;->a:Lcom/vungle/ads/internal/embeddedbrowser/c0;

    .line 15
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    .line 16
    :cond_0
    sget-object v0, Lcom/vungle/ads/internal/embeddedbrowser/z;->a:Lcom/vungle/ads/internal/embeddedbrowser/z;

    .line 17
    invoke-virtual {p0, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 18
    sget-object p0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_REQUEST:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 19
    invoke-static {p0, p1, p2, v1}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 20
    const-string p0, "disabled_config"

    invoke-static {p1, p2, p0}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-object v1

    .line 21
    :cond_1
    instance-of v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/b0;

    if-eqz v0, :cond_2

    .line 22
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_REQUEST:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 23
    invoke-static {v0, p1, p2, v1}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 24
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMBEDDED_BROWSER_INVALID_INDEX:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 25
    const-string v2, "reason="

    invoke-static {v2}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    .line 26
    check-cast p0, Lcom/vungle/ads/internal/embeddedbrowser/b0;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/b0;->a()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    .line 27
    invoke-static {v0, p1, p2, p0}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 28
    const-string p0, "invalid_index"

    invoke-static {p1, p2, p0}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-object v1

    .line 29
    :cond_2
    instance-of v0, p0, Lcom/vungle/ads/internal/embeddedbrowser/a0;

    if-eqz v0, :cond_3

    .line 30
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_REQUEST:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 31
    invoke-static {v0, p1, p2, v1}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    .line 32
    check-cast p0, Lcom/vungle/ads/internal/embeddedbrowser/a0;

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/a0;->a()Lcom/vungle/ads/internal/embeddedbrowser/x;

    move-result-object p0

    return-object p0

    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    const-string v0, "source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source="

    if-eqz p1, :cond_1

    .line 38
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 39
    :cond_0
    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    .line 40
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/f0;->a()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 p0, 0x3b

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    .line 41
    :cond_1
    :goto_0
    invoke-static {v0}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 42
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/f0;->a()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;)V
    .locals 2

    const-string v0, "source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_DOWNLOAD_BLOCKED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    const/4 v1, 0x0

    .line 12
    invoke-static {v0, p0, p1, v1}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;J)V
    .locals 2

    const-string v0, "source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    new-instance v0, Lcom/vungle/ads/internal/m2;

    sget-object v1, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_FIRST_PAGE:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    invoke-direct {v0, v1}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    .line 9
    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p2

    invoke-virtual {v0, p2}, Lcom/vungle/ads/internal/m2;->a(Ljava/lang/Long;)V

    .line 10
    sget-object p2, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    const/4 p3, 0x0

    invoke-static {p0, p3}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, v0, p1, p0}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Lcom/vungle/ads/internal/embeddedbrowser/e;Lcom/vungle/ads/internal/embeddedbrowser/g;Z)V
    .locals 2

    const-string v0, "source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "trigger"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "target"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_APP_OPENED:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    .line 5
    const-string v1, "trigger="

    invoke-static {v1}, Lcom/iab/omid/library/vungle/internal/l;->a(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    .line 6
    invoke-virtual {p2}, Lcom/vungle/ads/internal/embeddedbrowser/e;->a()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ";target="

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Lcom/vungle/ads/internal/embeddedbrowser/g;->a()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ";page_shown="

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 7
    invoke-static {v0, p0, p1, p2}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V
    .locals 2

    const-string v0, "source"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reason"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 13
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;->EMBEDDED_BROWSER_FALLBACK:Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;

    const-string v1, "reason="

    invoke-virtual {v1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {v0, p0, p1, p2}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/embeddedbrowser/x;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;)V
    .locals 2

    const-string v0, "policy"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/x;->e()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    const-string p0, "invalid_pattern"

    goto :goto_0

    .line 34
    :cond_0
    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/x;->d()LcG1;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Lcom/vungle/ads/internal/embeddedbrowser/x;->b()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_1

    const-string p0, "missing_ii_url"

    .line 35
    :goto_0
    sget-object v0, Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;->EMBEDDED_BROWSER_INVALID_STORE_RULE:Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;

    .line 36
    const-string v1, "mode=inline_install;reason="

    invoke-virtual {v1, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    .line 37
    invoke-static {v0, p1, p2, p0}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/n2;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V
    .locals 1

    const-string v0, "metric"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "detail"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    invoke-static {p1, p3}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p0, p2, p1}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/n2;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V
    .locals 1

    const-string v0, "reason"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "detail"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    invoke-static {p1, p3}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p0, p1, p2}, Lcom/vungle/ads/internal/AnalyticsClient;->c(Lcom/vungle/ads/internal/protos/Sdk$SDKError$Reason;Ljava/lang/String;Lcom/vungle/ads/internal/util/u;)V

    return-void
.end method

.method public static a(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;Lcom/vungle/ads/internal/embeddedbrowser/f0;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V
    .locals 2

    const-string v0, "type"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/vungle/ads/internal/AnalyticsClient;->INSTANCE:Lcom/vungle/ads/internal/AnalyticsClient;

    new-instance v1, Lcom/vungle/ads/internal/m2;

    invoke-direct {v1, p0}, Lcom/vungle/ads/internal/m2;-><init>(Lcom/vungle/ads/internal/protos/Sdk$SDKMetric$SDKMetricType;)V

    invoke-static {p1, p3}, Lcom/vungle/ads/internal/embeddedbrowser/g0;->a(Lcom/vungle/ads/internal/embeddedbrowser/f0;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, v1, p2, p0}, Lcom/vungle/ads/internal/AnalyticsClient;->a(Lcom/vungle/ads/internal/m2;Lcom/vungle/ads/internal/util/u;Ljava/lang/String;)V

    return-void
.end method
