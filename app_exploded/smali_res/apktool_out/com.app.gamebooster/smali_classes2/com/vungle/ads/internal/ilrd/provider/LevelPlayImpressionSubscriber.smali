.class public final Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;


# annotations
.annotation runtime Lkotlin/Metadata;
    bv = {}
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;",
        "Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;",
        "<init>",
        "()V",
        "vungle-ads_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x7,
        0x1
    }
.end annotation


# static fields
.field public static final a:Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;

.field public static final b:Ljava/util/Set;

.field public static final c:Ljava/util/Set;

.field public static volatile d:Ljava/lang/String;

.field public static volatile e:Ljava/lang/String;


# direct methods
.method public static constructor <clinit>()V
    .locals 11

    new-instance v0, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;

    invoke-direct {v0}, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->a:Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;

    const-string v9, "precision"

    const-string v10, "lifetimeRevenue"

    const-string v1, "auctionId"

    const-string v2, "mediationAdUnitId"

    const-string v3, "adFormat"

    const-string v4, "adNetwork"

    const-string v5, "instanceId"

    const-string v6, "creativeId"

    const-string v7, "instanceName"

    const-string v8, "revenue"

    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->b:Ljava/util/Set;

    const-string v0, "ab"

    const-string v1, "temp"

    const-string v2, "country"

    filled-new-array {v2, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->c:Ljava/util/Set;

    const-string v0, "insights"

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->d:Ljava/lang/String;

    const-string v0, ""

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->e:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final a(Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;LrN0;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    iget-object p0, p1, LrN0;->a:Lorg/json/JSONObject;

    .line 3
    const-string v0, "data.allData"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->a:Lcom/vungle/ads/internal/ilrd/b;

    sget-object v0, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->e:Ljava/lang/String;

    const-string v1, "levelplay"

    invoke-static {v1, v0}, Lcom/vungle/ads/internal/ilrd/b;->a(Ljava/lang/String;Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 5
    invoke-virtual {p1}, LrN0;->a()Ljava/lang/String;

    move-result-object v1

    const-string v2, ""

    if-nez v1, :cond_0

    move-object v1, v2

    :cond_0
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceEventId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 6
    iget-object v1, p1, LrN0;->a:Lorg/json/JSONObject;

    const-string v3, "mediationAdUnitId"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    const/4 v4, 0x0

    if-lez v3, :cond_1

    goto :goto_0

    :cond_1
    move-object v1, v4

    :goto_0
    if-nez v1, :cond_2

    move-object v1, v2

    .line 7
    :cond_2
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceAdUnitId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 8
    iget-object v1, p1, LrN0;->a:Lorg/json/JSONObject;

    const-string v3, "adFormat"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_3

    goto :goto_1

    :cond_3
    move-object v1, v4

    :goto_1
    if-nez v1, :cond_4

    move-object v1, v2

    .line 9
    :cond_4
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceAdFormat(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 10
    invoke-virtual {p0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    const-string v3, "allData.keys()"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, LuQ1;->f0(Ljava/util/Iterator;)LpQ1;

    move-result-object v1

    .line 11
    new-instance v3, Lni;

    const/4 v5, 0x3

    invoke-direct {v3, v1, v5}, Lni;-><init>(Ljava/lang/Object;I)V

    .line 12
    sget-object v1, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->b:Ljava/util/Set;

    sget-object v5, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->c:Ljava/util/Set;

    invoke-static {v1, v5}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v1

    .line 13
    new-instance v5, Lcom/vungle/ads/internal/ilrd/provider/b;

    invoke-direct {v5, p0}, Lcom/vungle/ads/internal/ilrd/provider/b;-><init>(Lorg/json/JSONObject;)V

    invoke-static {v3, v1, v5}, Lcom/vungle/ads/internal/ilrd/provider/a;->a(Ljava/lang/Iterable;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceExtraJson(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 15
    iget-object v1, p1, LrN0;->a:Lorg/json/JSONObject;

    const-string v3, "adNetwork"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_5

    goto :goto_2

    :cond_5
    move-object v1, v4

    :goto_2
    if-nez v1, :cond_6

    move-object v1, v2

    .line 16
    :cond_6
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setNetwork(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 17
    iget-object v1, p1, LrN0;->a:Lorg/json/JSONObject;

    const-string v3, "instanceId"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_7

    goto :goto_3

    :cond_7
    move-object v1, v4

    :goto_3
    if-nez v1, :cond_8

    move-object v1, v2

    .line 18
    :cond_8
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setNetworkPlacement(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 19
    iget-object v1, p1, LrN0;->a:Lorg/json/JSONObject;

    const-string v3, "creativeId"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_9

    goto :goto_4

    :cond_9
    move-object v1, v4

    :goto_4
    if-nez v1, :cond_a

    move-object v1, v2

    .line 20
    :cond_a
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setNetworkCreativeId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 21
    iget-object v1, p1, LrN0;->a:Lorg/json/JSONObject;

    const-string v3, "instanceName"

    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_b

    goto :goto_5

    :cond_b
    move-object v1, v4

    :goto_5
    if-nez v1, :cond_c

    move-object v1, v2

    .line 22
    :cond_c
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setNetworkInstanceName(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 23
    invoke-virtual {p1}, LrN0;->b()Ljava/lang/Double;

    move-result-object v1

    const-wide/high16 v5, -0x4010000000000000L    # -1.0

    if-nez v1, :cond_d

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    :cond_d
    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v7

    invoke-virtual {v0, v7, v8}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setRevenueUsd(D)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 24
    iget-object p1, p1, LrN0;->a:Lorg/json/JSONObject;

    const-string v1, "precision"

    invoke-virtual {p1, v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_e

    move-object v4, p1

    :cond_e
    if-nez v4, :cond_f

    goto :goto_6

    :cond_f
    move-object v2, v4

    .line 25
    :goto_6
    invoke-virtual {v0, v2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setRevenuePrecision(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object p1

    .line 26
    const-string v0, "lifetimeRevenue"

    invoke-virtual {p0, v0, v5, v6}, Lorg/json/JSONObject;->optDouble(Ljava/lang/String;D)D

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setLifetimeRevenue(D)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object p0

    .line 27
    const-string p1, "IlrdClient.newEvent(SOUR\u2026_LIFETIME_REVENUE, -1.0))"

    invoke-static {p0, p1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method


# virtual methods
.method public final a()V
    .locals 4

    .line 28
    const-string v0, "adding listener: "

    const-string v1, "LevelPlayImpressionSubscriber"

    :try_start_0
    invoke-static {}, Lcom/unity3d/mediation/LevelPlay;->a()V

    const-string v2, "9.8.0"
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v2

    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    .line 29
    :goto_0
    instance-of v3, v2, LiI1;

    if-eqz v3, :cond_0

    .line 30
    const-string v2, ""

    :cond_0
    check-cast v2, Ljava/lang/String;

    sput-object v2, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->e:Ljava/lang/String;

    .line 31
    sget-object v2, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "levelplay"

    invoke-static {v2}, Lcom/vungle/ads/internal/ConfigManager;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 32
    invoke-static {v2}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    if-eqz v2, :cond_2

    sput-object v2, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->d:Ljava/lang/String;

    .line 33
    :cond_2
    :try_start_1
    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 34
    sget-object v2, Lcom/ironsource/Ib;->a:Lcom/ironsource/Ib;

    invoke-virtual {v2, p0}, Lcom/ironsource/Ib;->a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    .line 35
    sget-object v2, LTi2;->a:LTi2;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v2

    .line 36
    invoke-static {v2}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v2

    .line 37
    :goto_2
    invoke-static {v2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v2

    if-eqz v2, :cond_3

    .line 38
    sget-object v2, Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;->d:Ljava/lang/String;

    .line 39
    const-string v3, "subscriberId"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    sget-object v3, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 41
    sget-object v0, Lcom/ironsource/Ib;->a:Lcom/ironsource/Ib;

    invoke-virtual {v0, p0, v2}, Lcom/ironsource/Ib;->a(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;Ljava/lang/String;)V

    :cond_3
    return-void
.end method

.method public final b()V
    .locals 3

    const-string v0, "LevelPlayImpressionSubscriber"

    :try_start_0
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "removing listener: "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    sget-object v1, Lcom/ironsource/Ib;->a:Lcom/ironsource/Ib;

    invoke-virtual {v1, p0}, Lcom/ironsource/Ib;->b(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    sget-object v1, LTi2;->a:LTi2;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    invoke-static {v1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    move-result-object v1

    :goto_0
    invoke-static {v1}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v1

    if-eqz v1, :cond_0

    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "removing subscriber listener: "

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/Ib;->a:Lcom/ironsource/Ib;

    invoke-virtual {v0, p0}, Lcom/ironsource/Ib;->c(Lcom/unity3d/mediation/impression/LevelPlayImpressionDataListener;)V

    :cond_0
    return-void
.end method

.method public final onImpressionSuccess(LrN0;)V
    .locals 2

    const-string v0, "levelplay"

    const-string v1, "impressionData"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    sget-object v1, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lcom/vungle/ads/internal/ConfigManager;->c(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    sget-object v1, Lcom/vungle/ads/internal/ilrd/b;->a:Lcom/vungle/ads/internal/ilrd/b;

    new-instance v1, Lcom/vungle/ads/internal/ilrd/provider/c;

    invoke-direct {v1, p0, p1}, Lcom/vungle/ads/internal/ilrd/provider/c;-><init>(Lcom/vungle/ads/internal/ilrd/provider/LevelPlayImpressionSubscriber;LrN0;)V

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/ilrd/b;->a(Ljava/lang/String;Lte0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    return-void
.end method
