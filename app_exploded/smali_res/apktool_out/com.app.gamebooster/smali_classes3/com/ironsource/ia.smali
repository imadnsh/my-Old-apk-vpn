.class public final Lcom/ironsource/ia;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/De;
.implements Lcom/ironsource/J4;
.implements Lcom/ironsource/I4;
.implements Lcom/ironsource/G4;
.implements Lcom/ironsource/H4;
.implements Lcom/ironsource/oa;
.implements Lcom/ironsource/jd;


# static fields
.field private static final m:Ljava/lang/String; = "IronSourceAdsPublisherAgent"

.field private static n:Lcom/ironsource/ia;


# instance fields
.field private a:Lcom/ironsource/sdk/controller/e;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Lcom/ironsource/j5;

.field private e:Lcom/ironsource/Jc;

.field private f:Z

.field private g:Lcom/ironsource/p4;

.field private h:Lcom/ironsource/sdk/controller/FeaturesManager;

.field private i:Lcom/ironsource/d9$a;

.field private j:Lcom/ironsource/P$a;

.field private k:Lcom/ironsource/P;

.field private l:Lcom/ironsource/D8;


# direct methods
.method private constructor <init>(Landroid/content/Context;I)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p2, 0x0

    .line 2
    iput-boolean p2, p0, Lcom/ironsource/ia;->f:Z

    .line 3
    invoke-static {}, Lcom/ironsource/sdk/controller/FeaturesManager;->getInstance()Lcom/ironsource/sdk/controller/FeaturesManager;

    move-result-object p2

    iput-object p2, p0, Lcom/ironsource/ia;->h:Lcom/ironsource/sdk/controller/FeaturesManager;

    .line 4
    invoke-static {}, Lcom/ironsource/dc;->f0()Lcom/ironsource/X7;

    move-result-object p2

    invoke-interface {p2}, Lcom/ironsource/X7;->j()Lcom/ironsource/d9$a;

    move-result-object p2

    iput-object p2, p0, Lcom/ironsource/ia;->i:Lcom/ironsource/d9$a;

    .line 5
    invoke-static {}, Lcom/ironsource/dc;->f0()Lcom/ironsource/X7;

    move-result-object p2

    invoke-interface {p2}, Lcom/ironsource/X7;->K()Lcom/ironsource/P$a;

    move-result-object p2

    iput-object p2, p0, Lcom/ironsource/ia;->j:Lcom/ironsource/P$a;

    .line 6
    invoke-static {}, Lcom/ironsource/dc;->o0()Lcom/ironsource/Y7;

    move-result-object p2

    invoke-interface {p2}, Lcom/ironsource/Y7;->M()Lcom/ironsource/P;

    move-result-object p2

    iput-object p2, p0, Lcom/ironsource/ia;->k:Lcom/ironsource/P;

    .line 7
    invoke-static {}, Lcom/ironsource/dc;->o0()Lcom/ironsource/Y7;

    move-result-object p2

    invoke-interface {p2}, Lcom/ironsource/Y7;->t()Lcom/ironsource/D8;

    move-result-object p2

    iput-object p2, p0, Lcom/ironsource/ia;->l:Lcom/ironsource/D8;

    .line 8
    invoke-direct {p0, p1}, Lcom/ironsource/ia;->c(Landroid/content/Context;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V
    .locals 1

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 10
    iput-boolean v0, p0, Lcom/ironsource/ia;->f:Z

    .line 11
    invoke-static {}, Lcom/ironsource/sdk/controller/FeaturesManager;->getInstance()Lcom/ironsource/sdk/controller/FeaturesManager;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/ia;->h:Lcom/ironsource/sdk/controller/FeaturesManager;

    .line 12
    invoke-static {}, Lcom/ironsource/dc;->f0()Lcom/ironsource/X7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/X7;->j()Lcom/ironsource/d9$a;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/ia;->i:Lcom/ironsource/d9$a;

    .line 13
    invoke-static {}, Lcom/ironsource/dc;->f0()Lcom/ironsource/X7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/X7;->K()Lcom/ironsource/P$a;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/ia;->j:Lcom/ironsource/P$a;

    .line 14
    invoke-static {}, Lcom/ironsource/dc;->o0()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->M()Lcom/ironsource/P;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/ia;->k:Lcom/ironsource/P;

    .line 15
    invoke-static {}, Lcom/ironsource/dc;->o0()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->t()Lcom/ironsource/D8;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/ia;->l:Lcom/ironsource/D8;

    .line 16
    iput-object p1, p0, Lcom/ironsource/ia;->b:Ljava/lang/String;

    .line 17
    iput-object p2, p0, Lcom/ironsource/ia;->c:Ljava/lang/String;

    .line 18
    invoke-direct {p0, p3}, Lcom/ironsource/ia;->c(Landroid/content/Context;)V

    return-void
.end method

.method private a(Lcom/ironsource/i5;)Lcom/ironsource/ed;
    .locals 0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 12
    :cond_0
    invoke-virtual {p1}, Lcom/ironsource/i5;->i()Lcom/ironsource/dd;

    move-result-object p1

    check-cast p1, Lcom/ironsource/ed;

    return-object p1
.end method

.method public static declared-synchronized a(Landroid/content/Context;I)Lcom/ironsource/ia;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const-class v0, Lcom/ironsource/ia;

    monitor-enter v0

    .line 7
    :try_start_0
    const-string v1, "IronSourceAdsPublisherAgent"

    const-string v2, "getInstance()"

    invoke-static {v1, v2}, Lcom/ironsource/sdk/utils/Logger;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    sget-object v1, Lcom/ironsource/ia;->n:Lcom/ironsource/ia;

    if-nez v1, :cond_0

    .line 9
    new-instance v1, Lcom/ironsource/ia;

    invoke-direct {v1, p0, p1}, Lcom/ironsource/ia;-><init>(Landroid/content/Context;I)V

    sput-object v1, Lcom/ironsource/ia;->n:Lcom/ironsource/ia;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    .line 10
    :cond_0
    :goto_0
    sget-object p0, Lcom/ironsource/ia;->n:Lcom/ironsource/ia;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)Lcom/ironsource/oa;
    .locals 0

    .line 2
    invoke-static {p1, p2, p0}, Lcom/ironsource/ia;->a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Lcom/ironsource/oa;

    move-result-object p0

    return-object p0
.end method

.method public static declared-synchronized a(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Lcom/ironsource/oa;
    .locals 2

    const-class v0, Lcom/ironsource/ia;

    monitor-enter v0

    .line 3
    :try_start_0
    sget-object v1, Lcom/ironsource/ia;->n:Lcom/ironsource/ia;

    if-nez v1, :cond_0

    .line 4
    sget-object v1, Lcom/ironsource/Be;->a:Lcom/ironsource/Be$a;

    invoke-static {v1}, Lcom/ironsource/M8;->a(Lcom/ironsource/Be$a;)V

    .line 5
    new-instance v1, Lcom/ironsource/ia;

    invoke-direct {v1, p0, p1, p2}, Lcom/ironsource/ia;-><init>(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V

    sput-object v1, Lcom/ironsource/ia;->n:Lcom/ironsource/ia;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    .line 6
    :cond_0
    :goto_0
    sget-object p0, Lcom/ironsource/ia;->n:Lcom/ironsource/ia;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static bridge synthetic a(Lcom/ironsource/ia;)Lcom/ironsource/sdk/controller/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    return-object p0
.end method

.method private a(Ljava/util/Map;)Ljava/util/Map;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 162
    const-string v0, "adm"

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 163
    invoke-static {v1}, Lcom/ironsource/sdk/utils/SDKUtils;->decodeString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 164
    invoke-interface {p1, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object p1
.end method

.method private b(Lcom/ironsource/i5;)Lcom/ironsource/gd;
    .locals 0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/ironsource/i5;->i()Lcom/ironsource/dd;

    move-result-object p1

    check-cast p1, Lcom/ironsource/gd;

    return-object p1
.end method

.method public static declared-synchronized b(Landroid/content/Context;)Lcom/ironsource/ia;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const-class v0, Lcom/ironsource/ia;

    monitor-enter v0

    const/4 v1, 0x0

    .line 2
    :try_start_0
    invoke-static {p0, v1}, Lcom/ironsource/ia;->a(Landroid/content/Context;I)Lcom/ironsource/ia;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static bridge synthetic b(Lcom/ironsource/ia;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/ia;->b:Ljava/lang/String;

    return-object p0
.end method

.method private b(Lcom/ironsource/da;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/da;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 33
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "loadOnNewInstance "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "IronSourceAdsPublisherAgent"

    invoke-static {v1, v0}, Lcom/ironsource/sdk/utils/Logger;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 34
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    new-instance v1, Lcom/ironsource/ia$f;

    invoke-direct {v1, p0, p1, p2}, Lcom/ironsource/ia$f;-><init>(Lcom/ironsource/ia;Lcom/ironsource/da;Ljava/util/Map;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method private c(Lcom/ironsource/i5;)Lcom/ironsource/ld;
    .locals 0

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 28
    :cond_0
    invoke-virtual {p1}, Lcom/ironsource/i5;->i()Lcom/ironsource/dd;

    move-result-object p1

    check-cast p1, Lcom/ironsource/ld;

    return-object p1
.end method

.method public static bridge synthetic c(Lcom/ironsource/ia;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/ia;->c:Ljava/lang/String;

    return-object p0
.end method

.method private c(Landroid/content/Context;)V
    .locals 11

    .line 2
    :try_start_0
    invoke-static {}, Lcom/ironsource/sdk/utils/SDKUtils;->getNetworkConfiguration()Lorg/json/JSONObject;

    .line 3
    invoke-static {p1}, Lcom/ironsource/wa;->a(Landroid/content/Context;)Lcom/ironsource/wa;

    .line 4
    new-instance v0, Lcom/ironsource/Sf;

    .line 5
    invoke-static {}, Lcom/ironsource/sdk/utils/SDKUtils;->getNetworkConfiguration()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "storage"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ironsource/Sf;-><init>(Lorg/json/JSONObject;)V

    .line 6
    invoke-static {p1, v0}, Lcom/ironsource/sdk/utils/IronSourceStorageUtils;->initializeCacheDirectory(Landroid/content/Context;Lcom/ironsource/Sf;)V

    .line 7
    invoke-static {}, Lcom/ironsource/wa;->e()Lcom/ironsource/wa;

    move-result-object v0

    .line 8
    invoke-static {}, Lcom/ironsource/sdk/utils/SDKUtils;->getSDKVersion()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/wa;->d(Ljava/lang/String;)V

    .line 9
    new-instance v0, Lcom/ironsource/j5;

    invoke-direct {v0}, Lcom/ironsource/j5;-><init>()V

    iput-object v0, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    .line 10
    new-instance v0, Lcom/ironsource/p4;

    invoke-direct {v0}, Lcom/ironsource/p4;-><init>()V

    iput-object v0, p0, Lcom/ironsource/ia;->g:Lcom/ironsource/p4;

    .line 11
    instance-of v1, p1, Landroid/app/Activity;

    if-eqz v1, :cond_0

    .line 12
    move-object v1, p1

    check-cast v1, Landroid/app/Activity;

    invoke-virtual {v0, v1}, Lcom/ironsource/p4;->a(Landroid/app/Activity;)V

    goto :goto_0

    :catch_0
    move-exception v0

    move-object p1, v0

    goto :goto_1

    .line 13
    :cond_0
    :goto_0
    iget-object v0, p0, Lcom/ironsource/ia;->h:Lcom/ironsource/sdk/controller/FeaturesManager;

    invoke-virtual {v0}, Lcom/ironsource/sdk/controller/FeaturesManager;->getDebugMode()I

    move-result v6

    .line 14
    new-instance v0, Lcom/ironsource/Jc;

    invoke-direct {v0}, Lcom/ironsource/Jc;-><init>()V

    iput-object v0, p0, Lcom/ironsource/ia;->e:Lcom/ironsource/Jc;

    .line 15
    new-instance v1, Lcom/ironsource/sdk/controller/e;

    iget-object v3, p0, Lcom/ironsource/ia;->g:Lcom/ironsource/p4;

    iget-object v4, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    sget-object v5, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    iget-object v0, p0, Lcom/ironsource/ia;->h:Lcom/ironsource/sdk/controller/FeaturesManager;

    .line 16
    invoke-virtual {v0}, Lcom/ironsource/sdk/controller/FeaturesManager;->getDataManagerConfig()Lorg/json/JSONObject;

    move-result-object v7

    iget-object v8, p0, Lcom/ironsource/ia;->b:Ljava/lang/String;

    iget-object v9, p0, Lcom/ironsource/ia;->c:Ljava/lang/String;

    iget-object v10, p0, Lcom/ironsource/ia;->e:Lcom/ironsource/Jc;

    move-object v2, p1

    invoke-direct/range {v1 .. v10}, Lcom/ironsource/sdk/controller/e;-><init>(Landroid/content/Context;Lcom/ironsource/p4;Lcom/ironsource/j5;Lcom/ironsource/h8;ILorg/json/JSONObject;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/Jc;)V

    iput-object v1, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    .line 17
    invoke-static {v6}, Lcom/ironsource/sdk/utils/Logger;->enableLogging(I)V

    .line 18
    const-string p1, "IronSourceAdsPublisherAgent"

    const-string v0, "C\'tor"

    invoke-static {p1, v0}, Lcom/ironsource/sdk/utils/Logger;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    invoke-virtual {p0, v2}, Lcom/ironsource/ia;->a(Landroid/content/Context;)V

    .line 20
    iget-object p1, p0, Lcom/ironsource/ia;->e:Lcom/ironsource/Jc;

    invoke-virtual {p1}, Lcom/ironsource/Jc;->d()V

    .line 21
    iget-object p1, p0, Lcom/ironsource/ia;->e:Lcom/ironsource/Jc;

    invoke-virtual {p1}, Lcom/ironsource/Jc;->e()V

    .line 22
    iget-object p1, p0, Lcom/ironsource/ia;->e:Lcom/ironsource/Jc;

    invoke-virtual {p1, v2}, Lcom/ironsource/Jc;->a(Landroid/content/Context;)V

    .line 23
    iget-object p1, p0, Lcom/ironsource/ia;->e:Lcom/ironsource/Jc;

    invoke-virtual {p1}, Lcom/ironsource/Jc;->b()V

    .line 24
    iget-object p1, p0, Lcom/ironsource/ia;->e:Lcom/ironsource/Jc;

    invoke-virtual {p1}, Lcom/ironsource/Jc;->a()V

    .line 25
    iget-object p1, p0, Lcom/ironsource/ia;->e:Lcom/ironsource/Jc;

    invoke-virtual {p1}, Lcom/ironsource/Jc;->c()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 26
    :goto_1
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 27
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method private c(Lcom/ironsource/da;Ljava/util/Map;)V
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/da;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 53
    :try_start_0
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->a(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_0

    :catch_0
    move-exception v0

    .line 54
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 55
    new-instance v1, Lcom/ironsource/H8;

    invoke-direct {v1}, Lcom/ironsource/H8;-><init>()V

    .line 56
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    const-string v3, "callfailreason"

    invoke-virtual {v1, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v1

    .line 57
    invoke-virtual {p1}, Lcom/ironsource/da;->j()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const-string v3, "isbiddinginstance"

    invoke-virtual {v1, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v1

    .line 58
    invoke-virtual {p1}, Lcom/ironsource/da;->m()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const-string v3, "isoneflow"

    invoke-virtual {v1, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v1

    .line 59
    invoke-virtual {p1}, Lcom/ironsource/da;->g()Ljava/lang/String;

    move-result-object v2

    const-string v3, "demandsourcename"

    invoke-virtual {v1, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v1

    .line 60
    invoke-static {p1}, Lcom/ironsource/pa;->a(Lcom/ironsource/da;)Ljava/lang/String;

    move-result-object v2

    .line 61
    const-string v3, "producttype"

    invoke-virtual {v1, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v1

    sget-object v2, Lcom/ironsource/M;->a:Lcom/ironsource/M;

    .line 62
    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v3

    .line 63
    invoke-virtual {v2, v3}, Lcom/ironsource/M;->b(Ljava/lang/String;)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    .line 64
    const-string v3, "custom_c"

    invoke-virtual {v1, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v1

    .line 65
    sget-object v2, Lcom/ironsource/M;->a:Lcom/ironsource/M;

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Lcom/ironsource/M;->a(Ljava/lang/String;)Z

    .line 66
    sget-object v2, Lcom/ironsource/Be;->k:Lcom/ironsource/Be$a;

    invoke-virtual {v1}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object v1

    invoke-static {v2, v1}, Lcom/ironsource/M8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    .line 67
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 68
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "loadInAppBiddingAd failed decoding  ADM "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "IronSourceAdsPublisherAgent"

    invoke-static {v1, v0}, Lcom/ironsource/sdk/utils/Logger;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 69
    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->b(Lcom/ironsource/da;Ljava/util/Map;)V

    return-void
.end method

.method private d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;
    .locals 1

    .line 12
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    invoke-virtual {v0, p1, p2}, Lcom/ironsource/j5;->a(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    return-object p1
.end method

.method public static bridge synthetic d(Lcom/ironsource/ia;)Lcom/ironsource/j5;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    return-object p0
.end method


# virtual methods
.method public a()Lcom/ironsource/sdk/controller/e;
    .locals 1

    .line 11
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    return-object v0
.end method

.method public a(Landroid/app/Activity;)V
    .locals 1

    .line 25
    iget-boolean v0, p0, Lcom/ironsource/ia;->f:Z

    if-eqz v0, :cond_0

    return-void

    .line 26
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ironsource/ia;->e(Landroid/app/Activity;)V

    return-void
.end method

.method public a(Landroid/app/Activity;Lcom/ironsource/da;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/ironsource/da;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 165
    iget-object v0, p0, Lcom/ironsource/ia;->g:Lcom/ironsource/p4;

    invoke-virtual {v0, p1}, Lcom/ironsource/p4;->a(Landroid/app/Activity;)V

    .line 166
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "showAd "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "IronSourceAdsPublisherAgent"

    invoke-static {v0, p1}, Lcom/ironsource/sdk/utils/Logger;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 167
    iget-object p1, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    .line 168
    invoke-virtual {p2}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object p2

    .line 169
    invoke-virtual {p1, v0, p2}, Lcom/ironsource/j5;->a(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-nez p1, :cond_0

    return-void

    .line 170
    :cond_0
    iget-object p2, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    new-instance v0, Lcom/ironsource/ia$g;

    invoke-direct {v0, p0, p1, p3}, Lcom/ironsource/ia$g;-><init>(Lcom/ironsource/ia;Lcom/ironsource/i5;Ljava/util/Map;)V

    invoke-virtual {p2, v0}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Landroid/content/Context;)V
    .locals 2

    const/4 v0, 0x0

    .line 176
    iput-boolean v0, p0, Lcom/ironsource/ia;->f:Z

    .line 177
    iget-object v0, p0, Lcom/ironsource/ia;->l:Lcom/ironsource/D8;

    .line 178
    const-string v1, "enableLifeCycleListeners"

    invoke-interface {v0, v1}, Lcom/ironsource/D8;->c(Ljava/lang/String;)Ljava/lang/Boolean;

    move-result-object v0

    if-nez v0, :cond_0

    .line 179
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 180
    :cond_0
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, Lcom/ironsource/ia;->f:Z

    if-eqz v0, :cond_1

    .line 181
    :try_start_0
    new-instance v0, Lcom/ironsource/i;

    invoke-direct {v0, p0}, Lcom/ironsource/i;-><init>(Lcom/ironsource/jd;)V

    .line 182
    check-cast p1, Landroid/app/Application;

    .line 183
    invoke-virtual {p1, v0}, Landroid/app/Application;->registerActivityLifecycleCallbacks(Landroid/app/Application$ActivityLifecycleCallbacks;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 184
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 185
    new-instance v0, Lcom/ironsource/H8;

    invoke-direct {v0}, Lcom/ironsource/H8;-><init>()V

    .line 186
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    const-string v1, "generalmessage"

    invoke-virtual {v0, v1, p1}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    .line 187
    sget-object p1, Lcom/ironsource/Be;->u:Lcom/ironsource/Be$a;

    invoke-virtual {v0}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/ironsource/M8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    :cond_1
    return-void
.end method

.method public a(Lcom/ironsource/F8$e;Ljava/lang/String;)V
    .locals 1

    .line 63
    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p2

    if-eqz p2, :cond_2

    .line 64
    sget-object v0, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_0

    .line 65
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 66
    invoke-interface {p1}, Lcom/ironsource/ld;->a()V

    return-void

    .line 67
    :cond_0
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_1

    .line 68
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 69
    invoke-interface {p1}, Lcom/ironsource/gd;->onInterstitialClick()V

    return-void

    .line 70
    :cond_1
    sget-object v0, Lcom/ironsource/F8$e;->a:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_2

    .line 71
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->a(Lcom/ironsource/i5;)Lcom/ironsource/ed;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 72
    invoke-interface {p1}, Lcom/ironsource/ed;->onBannerClick()V

    :cond_2
    return-void
.end method

.method public a(Lcom/ironsource/F8$e;Ljava/lang/String;Lcom/ironsource/h1;)V
    .locals 1

    .line 27
    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p2

    if-eqz p2, :cond_2

    const/4 v0, 0x2

    .line 28
    invoke-virtual {p2, v0}, Lcom/ironsource/i5;->b(I)V

    .line 29
    sget-object v0, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_0

    .line 30
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 31
    invoke-interface {p1, p3}, Lcom/ironsource/ld;->a(Lcom/ironsource/h1;)V

    return-void

    .line 32
    :cond_0
    sget-object p3, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    if-ne p1, p3, :cond_1

    .line 33
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 34
    invoke-interface {p1}, Lcom/ironsource/gd;->onInterstitialInitSuccess()V

    return-void

    .line 35
    :cond_1
    sget-object p3, Lcom/ironsource/F8$e;->a:Lcom/ironsource/F8$e;

    if-ne p1, p3, :cond_2

    .line 36
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->a(Lcom/ironsource/i5;)Lcom/ironsource/ed;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 37
    invoke-interface {p1}, Lcom/ironsource/ed;->onBannerInitSuccess()V

    :cond_2
    return-void
.end method

.method public a(Lcom/ironsource/F8$e;Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 38
    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object v0

    .line 39
    new-instance v1, Lcom/ironsource/H8;

    invoke-direct {v1}, Lcom/ironsource/H8;-><init>()V

    .line 40
    const-string v2, "demandsourcename"

    invoke-virtual {v1, v2, p2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p2

    .line 41
    const-string v1, "producttype"

    invoke-virtual {p2, v1, p1}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p2

    .line 42
    const-string v1, "callfailreason"

    invoke-virtual {p2, v1, p3}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p2

    if-eqz v0, :cond_2

    .line 43
    sget-object v1, Lcom/ironsource/M;->a:Lcom/ironsource/M;

    .line 44
    invoke-virtual {v0}, Lcom/ironsource/i5;->h()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/M;->b(Ljava/lang/String;)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    .line 45
    const-string v3, "custom_c"

    invoke-virtual {p2, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    .line 46
    invoke-static {v0}, Lcom/ironsource/N8;->a(Lcom/ironsource/i5;)Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    const-string v3, "isbiddinginstance"

    invoke-virtual {p2, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    .line 47
    invoke-virtual {v0}, Lcom/ironsource/i5;->h()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/M;->a(Ljava/lang/String;)Z

    const/4 v1, 0x3

    .line 48
    invoke-virtual {v0, v1}, Lcom/ironsource/i5;->b(I)V

    .line 49
    sget-object v1, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    if-ne p1, v1, :cond_0

    .line 50
    invoke-direct {p0, v0}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 51
    invoke-interface {p1, p3}, Lcom/ironsource/ld;->b(Ljava/lang/String;)V

    goto :goto_0

    .line 52
    :cond_0
    sget-object v1, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    if-ne p1, v1, :cond_1

    .line 53
    invoke-direct {p0, v0}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 54
    invoke-interface {p1, p3}, Lcom/ironsource/gd;->onInterstitialInitFailed(Ljava/lang/String;)V

    goto :goto_0

    .line 55
    :cond_1
    sget-object v1, Lcom/ironsource/F8$e;->a:Lcom/ironsource/F8$e;

    if-ne p1, v1, :cond_2

    .line 56
    invoke-direct {p0, v0}, Lcom/ironsource/ia;->a(Lcom/ironsource/i5;)Lcom/ironsource/ed;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 57
    invoke-interface {p1, p3}, Lcom/ironsource/ed;->onBannerLoadFail(Ljava/lang/String;)V

    .line 58
    :cond_2
    :goto_0
    sget-object p1, Lcom/ironsource/Be;->i:Lcom/ironsource/Be$a;

    invoke-virtual {p2}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/ironsource/M8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    return-void
.end method

.method public a(Lcom/ironsource/F8$e;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 4

    .line 73
    const-string v0, "Received Event Notification: "

    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 74
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_1

    .line 75
    :cond_0
    :try_start_0
    const-string v2, "IronSourceAdsPublisherAgent"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " for demand source: "

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 76
    invoke-virtual {v1}, Lcom/ironsource/i5;->f()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 77
    invoke-static {v2, v0}, Lcom/ironsource/sdk/utils/Logger;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 78
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    const-string v2, "demandSourceName"

    if-ne p1, v0, :cond_1

    .line 79
    :try_start_1
    invoke-direct {p0, v1}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 80
    invoke-virtual {p4, v2, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 81
    invoke-interface {p1, p3, p4}, Lcom/ironsource/gd;->onInterstitialEventNotificationReceived(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void

    :catch_0
    move-exception p1

    goto :goto_0

    .line 82
    :cond_1
    sget-object v0, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_2

    .line 83
    invoke-direct {p0, v1}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 84
    invoke-virtual {p4, v2, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 85
    invoke-interface {p1, p3, p4}, Lcom/ironsource/ld;->a(Ljava/lang/String;Lorg/json/JSONObject;)V

    return-void

    .line 86
    :cond_2
    sget-object v0, Lcom/ironsource/F8$e;->a:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_3

    .line 87
    invoke-direct {p0, v1}, Lcom/ironsource/ia;->a(Lcom/ironsource/i5;)Lcom/ironsource/ed;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 88
    invoke-virtual {p4, v2, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 89
    const-string p2, "impressions"

    invoke-virtual {p3, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p2

    if-eqz p2, :cond_3

    .line 90
    invoke-interface {p1}, Lcom/ironsource/ed;->onBannerShowSuccess()V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    .line 91
    :goto_0
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 92
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    :cond_3
    :goto_1
    return-void
.end method

.method public a(Lcom/ironsource/da;Ljava/util/Map;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/da;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 140
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 141
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    const-string v3, "loadStartTime"

    invoke-interface {p2, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 142
    sget-object v2, Lcom/ironsource/M;->a:Lcom/ironsource/M;

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, v0, v1}, Lcom/ironsource/M;->a(Ljava/lang/String;J)Z

    .line 143
    new-instance v2, Lcom/ironsource/H8;

    invoke-direct {v2}, Lcom/ironsource/H8;-><init>()V

    .line 144
    invoke-virtual {p1}, Lcom/ironsource/da;->j()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    const-string v4, "isbiddinginstance"

    invoke-virtual {v2, v4, v3}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v3

    .line 145
    invoke-virtual {p1}, Lcom/ironsource/da;->m()Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    const-string v5, "isoneflow"

    invoke-virtual {v3, v5, v4}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v3

    .line 146
    invoke-virtual {p1}, Lcom/ironsource/da;->g()Ljava/lang/String;

    move-result-object v4

    const-string v5, "demandsourcename"

    invoke-virtual {v3, v5, v4}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v3

    .line 147
    invoke-static {p1}, Lcom/ironsource/pa;->a(Lcom/ironsource/da;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "producttype"

    invoke-virtual {v3, v5, v4}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v3

    .line 148
    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    const-string v1, "custom_c"

    invoke-virtual {v3, v1, v0}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    .line 149
    sget-object v0, Lcom/ironsource/Be;->f:Lcom/ironsource/Be$a;

    invoke-virtual {v2}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/ironsource/M8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    .line 150
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "loadAd "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "IronSourceAdsPublisherAgent"

    invoke-static {v1, v0}, Lcom/ironsource/sdk/utils/Logger;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 151
    new-instance v0, Lcom/ironsource/O;

    invoke-direct {v0, p1}, Lcom/ironsource/O;-><init>(Lcom/ironsource/da;)V

    .line 152
    iget-object v1, p0, Lcom/ironsource/ia;->j:Lcom/ironsource/P$a;

    invoke-interface {v1, v0}, Lcom/ironsource/P$a;->a(Lcom/ironsource/O;)V

    .line 153
    iget-object v1, p0, Lcom/ironsource/ia;->j:Lcom/ironsource/P$a;

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, p2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    sget-object v3, Lcom/ironsource/w0;->a:Lcom/ironsource/w0;

    .line 154
    invoke-virtual {v0}, Lcom/ironsource/O;->c()Ljava/lang/String;

    move-result-object v4

    .line 155
    invoke-interface {v1, v2, v3, v4}, Lcom/ironsource/P$a;->a(Lorg/json/JSONObject;Lcom/ironsource/w0;Ljava/lang/String;)V

    .line 156
    invoke-virtual {p0, p1}, Lcom/ironsource/ia;->c(Lcom/ironsource/da;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 157
    new-instance v1, Lcom/ironsource/yf;

    invoke-direct {v1, v0}, Lcom/ironsource/yf;-><init>(Lcom/ironsource/O;)V

    .line 158
    iget-object v0, p0, Lcom/ironsource/ia;->i:Lcom/ironsource/d9$a;

    invoke-interface {v0, v1}, Lcom/ironsource/d9$a;->a(Lcom/ironsource/wf;)V

    .line 159
    :cond_0
    invoke-virtual {p1}, Lcom/ironsource/da;->k()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 160
    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->c(Lcom/ironsource/da;Ljava/util/Map;)V

    return-void

    .line 161
    :cond_1
    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->b(Lcom/ironsource/da;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/String;I)V
    .locals 1

    .line 59
    sget-object v0, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    .line 60
    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 61
    invoke-direct {p0, p1}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 62
    invoke-interface {p1, p2}, Lcom/ironsource/ld;->a(I)V

    :cond_0
    return-void
.end method

.method public a(Ljava/lang/String;Lcom/ironsource/w8;)V
    .locals 1

    .line 137
    sget-object v0, Lcom/ironsource/F8$e;->a:Lcom/ironsource/F8$e;

    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 138
    invoke-direct {p0, p1}, Lcom/ironsource/ia;->a(Lcom/ironsource/i5;)Lcom/ironsource/ed;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 139
    invoke-virtual {p1}, Lcom/ironsource/i5;->c()Lcom/ironsource/da;

    move-result-object p1

    invoke-interface {v0, p1, p2}, Lcom/ironsource/ed;->onBannerLoadSuccess(Lcom/ironsource/da;Lcom/ironsource/w8;)V

    :cond_0
    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    .line 113
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    .line 114
    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object v1

    .line 115
    new-instance v2, Lcom/ironsource/H8;

    invoke-direct {v2}, Lcom/ironsource/H8;-><init>()V

    .line 116
    const-string v3, "callfailreason"

    invoke-virtual {v2, v3, p2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object v3

    .line 117
    const-string v4, "demandsourcename"

    invoke-virtual {v3, v4, p1}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    if-eqz v1, :cond_1

    .line 118
    invoke-static {v1, v0}, Lcom/ironsource/N8;->a(Lcom/ironsource/i5;Lcom/ironsource/F8$e;)Lcom/ironsource/F8$e;

    move-result-object p1

    .line 119
    const-string v0, "producttype"

    invoke-virtual {v2, v0, p1}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p1

    .line 120
    invoke-virtual {v1}, Lcom/ironsource/i5;->e()I

    move-result v0

    const/4 v3, 0x2

    if-ne v0, v3, :cond_0

    .line 121
    sget-object v0, Lcom/ironsource/R5;->E:Ljava/lang/Object;

    goto :goto_0

    .line 122
    :cond_0
    sget-object v0, Lcom/ironsource/R5;->F:Ljava/lang/Object;

    .line 123
    :goto_0
    const-string v3, "generalmessage"

    invoke-virtual {p1, v3, v0}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p1

    .line 124
    invoke-static {v1}, Lcom/ironsource/N8;->a(Lcom/ironsource/i5;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v3, "isbiddinginstance"

    invoke-virtual {p1, v3, v0}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p1

    sget-object v0, Lcom/ironsource/M;->a:Lcom/ironsource/M;

    .line 125
    invoke-virtual {v1}, Lcom/ironsource/i5;->h()Ljava/lang/String;

    move-result-object v3

    .line 126
    invoke-virtual {v0, v3}, Lcom/ironsource/M;->b(Ljava/lang/String;)J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    .line 127
    const-string v4, "custom_c"

    invoke-virtual {p1, v4, v3}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    .line 128
    invoke-virtual {v1}, Lcom/ironsource/i5;->h()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/M;->a(Ljava/lang/String;)Z

    .line 129
    invoke-direct {p0, v1}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 130
    invoke-interface {p1, p2}, Lcom/ironsource/gd;->onInterstitialLoadFailed(Ljava/lang/String;)V

    .line 131
    :cond_1
    sget-object p1, Lcom/ironsource/Be;->g:Lcom/ironsource/Be$a;

    invoke-virtual {v2}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object p2

    invoke-static {p1, p2}, Lcom/ironsource/M8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;I)V
    .locals 1

    .line 132
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 133
    invoke-static {p1}, Lcom/ironsource/sdk/utils/SDKUtils;->getProductType(Ljava/lang/String;)Lcom/ironsource/F8$e;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 134
    iget-object v0, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    .line 135
    invoke-virtual {v0, p1, p2}, Lcom/ironsource/j5;->a(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 136
    invoke-virtual {p1, p3}, Lcom/ironsource/i5;->c(I)V

    :cond_0
    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ironsource/gd;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/ironsource/gd;",
            ")V"
        }
    .end annotation

    .line 19
    iput-object p1, p0, Lcom/ironsource/ia;->b:Ljava/lang/String;

    .line 20
    iput-object p2, p0, Lcom/ironsource/ia;->c:Ljava/lang/String;

    .line 21
    iget-object v0, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    sget-object v1, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    .line 22
    invoke-virtual {v0, v1, p3, p4, p5}, Lcom/ironsource/j5;->a(Lcom/ironsource/F8$e;Ljava/lang/String;Ljava/util/Map;Lcom/ironsource/dd;)Lcom/ironsource/i5;

    move-result-object p3

    .line 23
    iget-object p4, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    new-instance p5, Lcom/ironsource/ia$c;

    invoke-direct {p5, p0, p1, p2, p3}, Lcom/ironsource/ia$c;-><init>(Lcom/ironsource/ia;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/i5;)V

    invoke-virtual {p4, p5}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/ironsource/ld;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lcom/ironsource/ld;",
            ")V"
        }
    .end annotation

    .line 13
    iput-object p1, p0, Lcom/ironsource/ia;->b:Ljava/lang/String;

    .line 14
    iput-object p2, p0, Lcom/ironsource/ia;->c:Ljava/lang/String;

    .line 15
    iget-object v0, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    sget-object v1, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    .line 16
    invoke-virtual {v0, v1, p3, p4, p5}, Lcom/ironsource/j5;->a(Lcom/ironsource/F8$e;Ljava/lang/String;Ljava/util/Map;Lcom/ironsource/dd;)Lcom/ironsource/i5;

    move-result-object p3

    .line 17
    iget-object p4, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    new-instance p5, Lcom/ironsource/ia$a;

    invoke-direct {p5, p0, p1, p2, p3}, Lcom/ironsource/ia$a;-><init>(Lcom/ironsource/ia;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/i5;)V

    invoke-virtual {p4, p5}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Ljava/lang/String;Lorg/json/JSONObject;)V
    .locals 6

    .line 93
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    .line 94
    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object v1

    .line 95
    new-instance v2, Lcom/ironsource/H8;

    invoke-direct {v2}, Lcom/ironsource/H8;-><init>()V

    .line 96
    const-string v3, "demandsourcename"

    invoke-virtual {v2, v3, p1}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p1

    if-eqz v1, :cond_1

    .line 97
    invoke-virtual {v1}, Lcom/ironsource/i5;->c()Lcom/ironsource/da;

    move-result-object v2

    .line 98
    iget-object v3, p0, Lcom/ironsource/ia;->j:Lcom/ironsource/P$a;

    sget-object v4, Lcom/ironsource/w0;->b:Lcom/ironsource/w0;

    invoke-virtual {v2}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v3, p2, v4, v5}, Lcom/ironsource/P$a;->a(Lorg/json/JSONObject;Lcom/ironsource/w0;Ljava/lang/String;)V

    .line 99
    invoke-virtual {p0, v2}, Lcom/ironsource/ia;->c(Lcom/ironsource/da;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 100
    iget-object p2, p0, Lcom/ironsource/ia;->k:Lcom/ironsource/P;

    invoke-virtual {v2}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p2, v2}, Lcom/ironsource/P;->a(Ljava/lang/String;)Lcom/ironsource/O;

    move-result-object p2

    .line 101
    new-instance v2, Lcom/ironsource/zf;

    invoke-direct {v2, p2}, Lcom/ironsource/zf;-><init>(Lcom/ironsource/O;)V

    .line 102
    iget-object p2, p0, Lcom/ironsource/ia;->i:Lcom/ironsource/d9$a;

    invoke-interface {p2, v2}, Lcom/ironsource/d9$a;->a(Lcom/ironsource/wf;)V

    .line 103
    :cond_0
    invoke-static {v1, v0}, Lcom/ironsource/N8;->a(Lcom/ironsource/i5;Lcom/ironsource/F8$e;)Lcom/ironsource/F8$e;

    move-result-object p2

    .line 104
    const-string v0, "producttype"

    invoke-virtual {p1, v0, p2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p2

    .line 105
    invoke-static {v1}, Lcom/ironsource/N8;->a(Lcom/ironsource/i5;)Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    const-string v2, "isbiddinginstance"

    invoke-virtual {p2, v2, v0}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    move-result-object p2

    sget-object v0, Lcom/ironsource/M;->a:Lcom/ironsource/M;

    .line 106
    invoke-virtual {v1}, Lcom/ironsource/i5;->h()Ljava/lang/String;

    move-result-object v2

    .line 107
    invoke-virtual {v0, v2}, Lcom/ironsource/M;->b(Ljava/lang/String;)J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    .line 108
    const-string v3, "custom_c"

    invoke-virtual {p2, v3, v2}, Lcom/ironsource/H8;->a(Ljava/lang/String;Ljava/lang/Object;)Lcom/ironsource/H8;

    .line 109
    invoke-virtual {v1}, Lcom/ironsource/i5;->h()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Lcom/ironsource/M;->a(Ljava/lang/String;)Z

    .line 110
    invoke-direct {p0, v1}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 111
    invoke-virtual {v1}, Lcom/ironsource/i5;->c()Lcom/ironsource/da;

    move-result-object v0

    invoke-interface {p2, v0}, Lcom/ironsource/gd;->onInterstitialLoadSuccess(Lcom/ironsource/da;)V

    .line 112
    :cond_1
    sget-object p2, Lcom/ironsource/Be;->l:Lcom/ironsource/Be$a;

    invoke-virtual {p1}, Lcom/ironsource/H8;->a()Ljava/util/HashMap;

    move-result-object p1

    invoke-static {p2, p1}, Lcom/ironsource/M8;->a(Lcom/ironsource/Be$a;Ljava/util/Map;)V

    return-void
.end method

.method public a(Lorg/json/JSONObject;)V
    .locals 2

    .line 18
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    new-instance v1, Lcom/ironsource/ia$b;

    invoke-direct {v1, p0, p1}, Lcom/ironsource/ia$b;-><init>(Lcom/ironsource/ia;Lorg/json/JSONObject;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public a(Lcom/ironsource/da;)Z
    .locals 2

    .line 171
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "isAdAvailable "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "IronSourceAdsPublisherAgent"

    invoke-static {v1, v0}, Lcom/ironsource/sdk/utils/Logger;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 172
    iget-object v0, p0, Lcom/ironsource/ia;->d:Lcom/ironsource/j5;

    sget-object v1, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    .line 173
    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object p1

    .line 174
    invoke-virtual {v0, v1, p1}, Lcom/ironsource/j5;->a(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    .line 175
    :cond_0
    invoke-virtual {p1}, Lcom/ironsource/i5;->d()Z

    move-result p1

    return p1
.end method

.method public a(Ljava/lang/String;)Z
    .locals 1

    .line 24
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    invoke-virtual {v0, p1}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public b(Landroid/app/Activity;)V
    .locals 1

    .line 7
    iget-boolean v0, p0, Lcom/ironsource/ia;->f:Z

    if-eqz v0, :cond_0

    return-void

    .line 8
    :cond_0
    invoke-virtual {p0, p1}, Lcom/ironsource/ia;->d(Landroid/app/Activity;)V

    return-void
.end method

.method public b(Landroid/app/Activity;Lcom/ironsource/da;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/app/Activity;",
            "Lcom/ironsource/da;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 30
    invoke-static {}, Lcom/ironsource/dc;->o0()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/F5;->k()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 31
    iget-object v0, p0, Lcom/ironsource/ia;->g:Lcom/ironsource/p4;

    invoke-virtual {v0, p1}, Lcom/ironsource/p4;->a(Landroid/app/Activity;)V

    .line 32
    :cond_0
    invoke-virtual {p0, p2, p3}, Lcom/ironsource/ia;->a(Lcom/ironsource/da;Ljava/util/Map;)V

    return-void
.end method

.method public b(Lcom/ironsource/F8$e;Ljava/lang/String;)V
    .locals 1

    .line 9
    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 10
    sget-object v0, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_0

    .line 11
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 12
    invoke-interface {p1}, Lcom/ironsource/ld;->d()V

    return-void

    .line 13
    :cond_0
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_1

    .line 14
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 15
    invoke-interface {p1}, Lcom/ironsource/gd;->onInterstitialClose()V

    :cond_1
    return-void
.end method

.method public b(Lcom/ironsource/da;)V
    .locals 3

    .line 35
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "destroyInstance "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "IronSourceAdsPublisherAgent"

    invoke-static {v1, v0}, Lcom/ironsource/sdk/utils/Logger;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 36
    invoke-virtual {p0, p1}, Lcom/ironsource/ia;->c(Lcom/ironsource/da;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 37
    iget-object v0, p0, Lcom/ironsource/ia;->j:Lcom/ironsource/P$a;

    sget-object v1, Lcom/ironsource/w0;->e:Lcom/ironsource/w0;

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v1, v2}, Lcom/ironsource/P$a;->a(Lcom/ironsource/w0;Ljava/lang/String;)V

    .line 38
    iget-object v0, p0, Lcom/ironsource/ia;->k:Lcom/ironsource/P;

    invoke-virtual {p1}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ironsource/P;->a(Ljava/lang/String;)Lcom/ironsource/O;

    move-result-object v0

    .line 39
    new-instance v1, Lcom/ironsource/xf;

    invoke-direct {v1, v0}, Lcom/ironsource/xf;-><init>(Lcom/ironsource/O;)V

    .line 40
    iget-object v0, p0, Lcom/ironsource/ia;->i:Lcom/ironsource/d9$a;

    invoke-interface {v0, v1}, Lcom/ironsource/d9$a;->a(Lcom/ironsource/wf;)V

    .line 41
    :cond_0
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    new-instance v1, Lcom/ironsource/ia$h;

    invoke-direct {v1, p0, p1}, Lcom/ironsource/ia$h;-><init>(Lcom/ironsource/ia;Lcom/ironsource/da;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public b(Ljava/lang/String;)V
    .locals 4

    .line 20
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    .line 21
    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 22
    invoke-virtual {p1}, Lcom/ironsource/i5;->c()Lcom/ironsource/da;

    move-result-object v0

    .line 23
    iget-object v1, p0, Lcom/ironsource/ia;->j:Lcom/ironsource/P$a;

    sget-object v2, Lcom/ironsource/w0;->c:Lcom/ironsource/w0;

    invoke-virtual {v0}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Lcom/ironsource/P$a;->a(Lcom/ironsource/w0;Ljava/lang/String;)V

    .line 24
    invoke-virtual {p0, v0}, Lcom/ironsource/ia;->c(Lcom/ironsource/da;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 25
    iget-object v1, p0, Lcom/ironsource/ia;->k:Lcom/ironsource/P;

    invoke-virtual {v0}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/ironsource/P;->a(Ljava/lang/String;)Lcom/ironsource/O;

    move-result-object v0

    .line 26
    new-instance v1, Lcom/ironsource/Bf;

    invoke-direct {v1, v0}, Lcom/ironsource/Bf;-><init>(Lcom/ironsource/O;)V

    .line 27
    iget-object v0, p0, Lcom/ironsource/ia;->i:Lcom/ironsource/d9$a;

    invoke-interface {v0, v1}, Lcom/ironsource/d9$a;->a(Lcom/ironsource/wf;)V

    .line 28
    :cond_0
    invoke-direct {p0, p1}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 29
    invoke-interface {p1}, Lcom/ironsource/gd;->onInterstitialShowSuccess()V

    :cond_1
    return-void
.end method

.method public b(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 16
    sget-object v0, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    .line 17
    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 18
    invoke-direct {p0, p1}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 19
    invoke-interface {p1, p2}, Lcom/ironsource/ld;->a(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public b(Lorg/json/JSONObject;)V
    .locals 2

    if-nez p1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    const-string v0, "demandSourceName"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    :goto_0
    return-void

    .line 6
    :cond_1
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    new-instance v1, Lcom/ironsource/ia$d;

    invoke-direct {v1, p0, p1}, Lcom/ironsource/ia$d;-><init>(Lcom/ironsource/ia;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public c(Landroid/app/Activity;)V
    .locals 3

    const/4 v0, 0x0

    .line 30
    :try_start_0
    const-string v1, "IronSourceAdsPublisherAgent"

    const-string v2, "release()"

    invoke-static {v1, v2}, Lcom/ironsource/sdk/utils/Logger;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 31
    invoke-static {}, Lcom/ironsource/n5;->g()V

    .line 32
    iget-object v1, p0, Lcom/ironsource/ia;->g:Lcom/ironsource/p4;

    invoke-virtual {v1}, Lcom/ironsource/p4;->b()V

    .line 33
    iget-object v1, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    invoke-virtual {v1, p1}, Lcom/ironsource/sdk/controller/e;->a(Landroid/content/Context;)V

    .line 34
    iget-object p1, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    invoke-virtual {p1}, Lcom/ironsource/sdk/controller/e;->a()V

    .line 35
    iput-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 36
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 37
    :goto_0
    sput-object v0, Lcom/ironsource/ia;->n:Lcom/ironsource/ia;

    return-void
.end method

.method public c(Lcom/ironsource/F8$e;Ljava/lang/String;)V
    .locals 1

    .line 42
    invoke-direct {p0, p1, p2}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 43
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_0

    .line 44
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 45
    invoke-interface {p1}, Lcom/ironsource/gd;->onInterstitialOpen()V

    return-void

    .line 46
    :cond_0
    sget-object v0, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    if-ne p1, v0, :cond_1

    .line 47
    invoke-direct {p0, p2}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 48
    invoke-interface {p1}, Lcom/ironsource/ld;->b()V

    :cond_1
    return-void
.end method

.method public c(Ljava/lang/String;)V
    .locals 1

    .line 38
    sget-object v0, Lcom/ironsource/F8$e;->c:Lcom/ironsource/F8$e;

    .line 39
    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 40
    invoke-direct {p0, p1}, Lcom/ironsource/ia;->c(Lcom/ironsource/i5;)Lcom/ironsource/ld;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 41
    invoke-interface {p1}, Lcom/ironsource/ld;->c()V

    :cond_0
    return-void
.end method

.method public c(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    .line 49
    sget-object v0, Lcom/ironsource/F8$e;->a:Lcom/ironsource/F8$e;

    .line 50
    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 51
    invoke-direct {p0, p1}, Lcom/ironsource/ia;->a(Lcom/ironsource/i5;)Lcom/ironsource/ed;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 52
    invoke-interface {p1, p2}, Lcom/ironsource/ed;->onBannerLoadFail(Ljava/lang/String;)V

    :cond_0
    return-void
.end method

.method public c(Lorg/json/JSONObject;)V
    .locals 2

    .line 29
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    new-instance v1, Lcom/ironsource/ia$e;

    invoke-direct {v1, p0, p1}, Lcom/ironsource/ia$e;-><init>(Lcom/ironsource/ia;Lorg/json/JSONObject;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/sdk/controller/e;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public c(Lcom/ironsource/da;)Z
    .locals 1

    .line 70
    invoke-virtual {p1}, Lcom/ironsource/da;->l()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/ironsource/da;->i()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Lcom/ironsource/ia;->a(Lcom/ironsource/da;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public d(Landroid/app/Activity;)V
    .locals 1

    .line 14
    :try_start_0
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    invoke-virtual {v0}, Lcom/ironsource/sdk/controller/e;->e()V

    .line 15
    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    invoke-virtual {v0, p1}, Lcom/ironsource/sdk/controller/e;->a(Landroid/content/Context;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 16
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 17
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method public d(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 2
    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    .line 3
    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 4
    invoke-virtual {p1}, Lcom/ironsource/i5;->c()Lcom/ironsource/da;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/ironsource/ia;->j:Lcom/ironsource/P$a;

    sget-object v2, Lcom/ironsource/w0;->d:Lcom/ironsource/w0;

    invoke-virtual {v0}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Lcom/ironsource/P$a;->a(Lcom/ironsource/w0;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0, v0}, Lcom/ironsource/ia;->c(Lcom/ironsource/da;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 7
    iget-object v1, p0, Lcom/ironsource/ia;->k:Lcom/ironsource/P;

    invoke-virtual {v0}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, v0}, Lcom/ironsource/P;->a(Ljava/lang/String;)Lcom/ironsource/O;

    move-result-object v0

    .line 8
    new-instance v1, Lcom/ironsource/Af;

    invoke-direct {v1, v0}, Lcom/ironsource/Af;-><init>(Lcom/ironsource/O;)V

    .line 9
    iget-object v0, p0, Lcom/ironsource/ia;->i:Lcom/ironsource/d9$a;

    invoke-interface {v0, v1}, Lcom/ironsource/d9$a;->a(Lcom/ironsource/wf;)V

    .line 10
    :cond_0
    invoke-direct {p0, p1}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 11
    invoke-interface {p1, p2}, Lcom/ironsource/gd;->onInterstitialShowFailed(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public e(Landroid/app/Activity;)V
    .locals 1

    iget-object v0, p0, Lcom/ironsource/ia;->g:Lcom/ironsource/p4;

    invoke-virtual {v0, p1}, Lcom/ironsource/p4;->a(Landroid/app/Activity;)V

    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    invoke-virtual {v0}, Lcom/ironsource/sdk/controller/e;->g()V

    iget-object v0, p0, Lcom/ironsource/ia;->a:Lcom/ironsource/sdk/controller/e;

    invoke-virtual {v0, p1}, Lcom/ironsource/sdk/controller/e;->b(Landroid/content/Context;)V

    return-void
.end method

.method public onInterstitialAdRewarded(Ljava/lang/String;I)V
    .locals 2

    sget-object v0, Lcom/ironsource/F8$e;->b:Lcom/ironsource/F8$e;

    invoke-direct {p0, v0, p1}, Lcom/ironsource/ia;->d(Lcom/ironsource/F8$e;Ljava/lang/String;)Lcom/ironsource/i5;

    move-result-object v0

    invoke-direct {p0, v0}, Lcom/ironsource/ia;->b(Lcom/ironsource/i5;)Lcom/ironsource/gd;

    move-result-object v1

    if-eqz v0, :cond_1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v1, p1, p2}, Lcom/ironsource/gd;->onInterstitialAdRewarded(Ljava/lang/String;I)V

    :cond_1
    :goto_0
    return-void
.end method
