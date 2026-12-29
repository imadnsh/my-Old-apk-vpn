.class public final Lio/sentry/o3;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:Lio/sentry/U2;


# direct methods
.method public constructor <init>(Lio/sentry/U2;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/o3;->a:Lio/sentry/U2;

    return-void
.end method


# virtual methods
.method public final a(Lio/sentry/internal/debugmeta/c;)LO02;
    .locals 11

    iget-object v0, p1, Lio/sentry/internal/debugmeta/c;->c:Ljava/lang/Object;

    move-object v4, v0

    check-cast v4, Ljava/lang/Double;

    iget-object p1, p1, Lio/sentry/internal/debugmeta/c;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/p3;

    iget-object v0, p1, Lio/sentry/h3;->d:LO02;

    if-eqz v0, :cond_0

    invoke-static {v0}, Lio/sentry/util/b;->b(LO02;)LO02;

    move-result-object p1

    return-object p1

    :cond_0
    iget-object v0, p0, Lio/sentry/o3;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getProfilesSampler()Lio/sentry/Q2;

    invoke-virtual {v0}, Lio/sentry/U2;->getProfilesSampleRate()Ljava/lang/Double;

    move-result-object v6

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v6, :cond_1

    invoke-virtual {v6}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    cmpg-double v3, v7, v9

    if-ltz v3, :cond_1

    move v3, v2

    goto :goto_0

    :cond_1
    move v3, v1

    :goto_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    invoke-virtual {v0}, Lio/sentry/U2;->getTracesSampler()Lio/sentry/T2;

    iget-object p1, p1, Lio/sentry/p3;->r:LO02;

    if-eqz p1, :cond_2

    invoke-static {p1}, Lio/sentry/util/b;->b(LO02;)LO02;

    move-result-object p1

    return-object p1

    :cond_2
    invoke-virtual {v0}, Lio/sentry/U2;->getTracesSampleRate()Ljava/lang/Double;

    move-result-object p1

    invoke-virtual {v0}, Lio/sentry/U2;->getBackpressureMonitor()Lio/sentry/backpressure/b;

    move-result-object v0

    invoke-interface {v0}, Lio/sentry/backpressure/b;->a()I

    move-result v0

    int-to-double v7, v0

    const-wide/high16 v9, 0x4000000000000000L    # 2.0

    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v7

    if-nez p1, :cond_3

    const/4 p1, 0x0

    :goto_1
    move-object v3, p1

    goto :goto_2

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    div-double/2addr v9, v7

    invoke-static {v9, v10}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    goto :goto_1

    :goto_2
    if-eqz v3, :cond_5

    move p1, v1

    new-instance v1, LO02;

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v7

    invoke-virtual {v4}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v9

    cmpg-double v0, v7, v9

    if-ltz v0, :cond_4

    move p1, v2

    :cond_4
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-direct/range {v1 .. v6}, LO02;-><init>(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;)V

    return-object v1

    :cond_5
    new-instance v1, LO02;

    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const/4 v3, 0x0

    const/4 v6, 0x0

    move-object v5, v2

    invoke-direct/range {v1 .. v6}, LO02;-><init>(Ljava/lang/Boolean;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Double;)V

    return-object v1
.end method

.method public final b(D)Z
    .locals 2

    iget-object v0, p0, Lio/sentry/o3;->a:Lio/sentry/U2;

    invoke-virtual {v0}, Lio/sentry/U2;->getProfileSessionSampleRate()Ljava/lang/Double;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    cmpg-double p1, v0, p1

    if-ltz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
