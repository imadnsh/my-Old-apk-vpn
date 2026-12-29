.class public final Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;


# annotations
.annotation runtime Lkotlin/Metadata;
    bv = {}
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0003\u0008\u00c0\u0002\u0018\u00002\u00020\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;",
        "Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;",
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
.field public static final a:Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

.field public static final b:Ljava/util/Set;

.field public static final c:Ljava/util/Set;

.field public static volatile d:Ljava/lang/String;

.field public static final e:Ljava/lang/String;

.field public static volatile f:Lcom/applovin/communicator/AppLovinCommunicator;


# direct methods
.method public static constructor <clinit>()V
    .locals 11

    new-instance v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

    invoke-direct {v0}, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;-><init>()V

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->a:Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

    const-string v9, "precision"

    const-string v10, "revenue_event"

    const-string v1, "id"

    const-string v2, "network_name"

    const-string v3, "max_ad_unit_id"

    const-string v4, "third_party_ad_placement_id"

    const-string v5, "ad_format"

    const-string v6, "creative_id"

    const-string v7, "ad_review_creative_id"

    const-string v8, "revenue"

    filled-new-array/range {v1 .. v10}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->b:Ljava/util/Set;

    const-string v0, "country_code"

    const-string v1, "network_placement"

    const-string v2, "ad_view"

    const-string v3, "video_view"

    filled-new-array {v2, v3, v0, v1}, [Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lli;->R0([Ljava/lang/Object;)Ljava/util/Set;

    move-result-object v0

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->c:Ljava/util/Set;

    const-string v0, "insights"

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->d:Ljava/lang/String;

    sget-object v0, Lcom/applovin/sdk/AppLovinSdk;->VERSION:Ljava/lang/String;

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->e:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Landroid/os/Bundle;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;
    .locals 5

    const-string v0, "bundle"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 11
    sget-object v0, Lcom/vungle/ads/internal/ilrd/b;->a:Lcom/vungle/ads/internal/ilrd/b;

    sget-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->e:Ljava/lang/String;

    const-string v1, "mediationSdkVersion"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "max"

    invoke-static {v1, v0}, Lcom/vungle/ads/internal/ilrd/b;->a(Ljava/lang/String;Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 12
    const-string v1, "id"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    const-string v2, ""

    if-eqz v1, :cond_0

    .line 13
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    :cond_0
    move-object v1, v2

    .line 14
    :cond_1
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceEventId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 15
    const-string v1, "max_ad_unit_id"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_2

    .line 16
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_3

    :cond_2
    move-object v1, v2

    .line 17
    :cond_3
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceAdUnitId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 18
    const-string v1, "ad_format"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_4

    .line 19
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_5

    :cond_4
    move-object v1, v2

    .line 20
    :cond_5
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceAdFormat(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 21
    invoke-virtual {p0}, Landroid/os/BaseBundle;->keySet()Ljava/util/Set;

    move-result-object v1

    const-string v3, "bundle.keySet()"

    invoke-static {v1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    sget-object v3, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->b:Ljava/util/Set;

    sget-object v4, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->c:Ljava/util/Set;

    invoke-static {v3, v4}, LlS1;->t0(Ljava/util/Set;Ljava/lang/Iterable;)Ljava/util/LinkedHashSet;

    move-result-object v3

    .line 23
    new-instance v4, Lcom/vungle/ads/internal/ilrd/provider/d;

    invoke-direct {v4, p0}, Lcom/vungle/ads/internal/ilrd/provider/d;-><init>(Landroid/os/Bundle;)V

    invoke-static {v1, v3, v4}, Lcom/vungle/ads/internal/ilrd/provider/a;->a(Ljava/lang/Iterable;Ljava/util/Set;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;

    move-result-object v1

    .line 24
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setSourceExtraJson(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 25
    const-string v1, "network_name"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_6

    .line 26
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_7

    :cond_6
    move-object v1, v2

    .line 27
    :cond_7
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setNetwork(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 28
    const-string v1, "third_party_ad_placement_id"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_8

    .line 29
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_9

    :cond_8
    move-object v1, v2

    .line 30
    :cond_9
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setNetworkPlacement(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 31
    const-string v1, "creative_id"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_a

    .line 32
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_b

    :cond_a
    move-object v1, v2

    .line 33
    :cond_b
    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_d

    sget-object v1, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->a:Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 34
    const-string v1, "ad_review_creative_id"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_c

    .line 35
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_d

    :cond_c
    move-object v1, v2

    .line 36
    :cond_d
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setNetworkCreativeId(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 37
    const-string v1, "revenue"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    .line 38
    instance-of v3, v1, Ljava/lang/Number;

    if-eqz v3, :cond_e

    check-cast v1, Ljava/lang/Number;

    invoke-virtual {v1}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v3

    goto :goto_1

    :cond_e
    if-nez v1, :cond_f

    goto :goto_0

    .line 39
    :cond_f
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LD12;->h0(Ljava/lang/String;)Ljava/lang/Double;

    move-result-object v1

    if-eqz v1, :cond_10

    invoke-virtual {v1}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    goto :goto_1

    :cond_10
    :goto_0
    const-wide/high16 v3, -0x4010000000000000L    # -1.0

    .line 40
    :goto_1
    invoke-virtual {v0, v3, v4}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setRevenueUsd(D)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 41
    const-string v1, "precision"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_11

    .line 42
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_12

    :cond_11
    move-object v1, v2

    .line 43
    :cond_12
    invoke-virtual {v0, v1}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setRevenuePrecision(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object v0

    .line 44
    const-string v1, "revenue_event"

    invoke-virtual {p0, v1}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    if-eqz p0, :cond_14

    .line 45
    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    if-nez p0, :cond_13

    goto :goto_2

    :cond_13
    move-object v2, p0

    .line 46
    :cond_14
    :goto_2
    invoke-virtual {v0, v2}, Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;->setRevenueEvent(Ljava/lang/String;)Lcom/vungle/ads/internal/protos/Ilrd$IlrdEvent$Builder;

    move-result-object p0

    .line 47
    const-string v0, "IlrdClient.newEvent(SOUR\u2026e.str(KEY_REVENUE_EVENT))"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public static final a(Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;Landroid/os/Bundle;Ljava/lang/String;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 2
    invoke-virtual {p1, p2}, Landroid/os/BaseBundle;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 9
    sget-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->f:Lcom/applovin/communicator/AppLovinCommunicator;

    if-eqz v0, :cond_0

    const-string v1, "max_revenue_events"

    invoke-virtual {v0, p0, v1}, Lcom/applovin/communicator/AppLovinCommunicator;->unsubscribe(Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x0

    .line 10
    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->f:Lcom/applovin/communicator/AppLovinCommunicator;

    return-void
.end method

.method public final a(Landroid/content/Context;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "max"

    invoke-static {v0}, Lcom/vungle/ads/internal/ConfigManager;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 4
    invoke-static {v0}, Lx12;->K0(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    sput-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->d:Ljava/lang/String;

    .line 5
    :cond_1
    :try_start_0
    invoke-static {}, Lcom/applovin/communicator/AppLovinCommunicator;->getInstance()Lcom/applovin/communicator/AppLovinCommunicator;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    .line 6
    :catchall_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lcom/applovin/communicator/AppLovinCommunicator;->getInstance(Landroid/content/Context;)Lcom/applovin/communicator/AppLovinCommunicator;

    move-result-object p1

    .line 7
    :goto_1
    const-string v0, "max_revenue_events"

    invoke-virtual {p1, p0, v0}, Lcom/applovin/communicator/AppLovinCommunicator;->subscribe(Lcom/applovin/communicator/AppLovinCommunicatorSubscriber;Ljava/lang/String;)V

    .line 8
    sput-object p1, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->f:Lcom/applovin/communicator/AppLovinCommunicator;

    return-void
.end method

.method public final getCommunicatorId()Ljava/lang/String;
    .locals 1

    sget-object v0, Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;->d:Ljava/lang/String;

    return-object v0
.end method

.method public final onMessageReceived(Lcom/applovin/communicator/AppLovinCommunicatorMessage;)V
    .locals 2

    const-string v0, "max"

    const-string v1, "message"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    sget-object v1, Lcom/vungle/ads/internal/ConfigManager;->INSTANCE:Lcom/vungle/ads/internal/ConfigManager;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lcom/vungle/ads/internal/ConfigManager;->c(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lcom/applovin/communicator/AppLovinCommunicatorMessage;->getMessageData()Landroid/os/Bundle;

    move-result-object v1

    if-nez v1, :cond_1

    :goto_0
    return-void

    :cond_1
    sget-object v1, Lcom/vungle/ads/internal/ilrd/b;->a:Lcom/vungle/ads/internal/ilrd/b;

    new-instance v1, Lcom/vungle/ads/internal/ilrd/provider/e;

    invoke-direct {v1, p0, p1}, Lcom/vungle/ads/internal/ilrd/provider/e;-><init>(Lcom/vungle/ads/internal/ilrd/provider/MaxCommunicatorSubscriber;Lcom/applovin/communicator/AppLovinCommunicatorMessage;)V

    invoke-static {v0, v1}, Lcom/vungle/ads/internal/ilrd/b;->a(Ljava/lang/String;Lte0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-static {p1}, Luh0;->o(Ljava/lang/Throwable;)LiI1;

    return-void
.end method
