.class public final Lcom/ironsource/hc;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/mediationsdk/c;

.field private final b:Lcom/ironsource/Fa;

.field private final c:Lcom/ironsource/na;

.field private final d:Lcom/ironsource/h7;

.field private final e:Lcom/ironsource/C4;


# direct methods
.method public constructor <init>()V
    .locals 8

    const/16 v6, 0x1f

    const/4 v7, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v7}, Lcom/ironsource/hc;-><init>(Lcom/ironsource/mediationsdk/c;Lcom/ironsource/Fa;Lcom/ironsource/na;Lcom/ironsource/h7;Lcom/ironsource/C4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/mediationsdk/c;Lcom/ironsource/Fa;Lcom/ironsource/na;Lcom/ironsource/h7;Lcom/ironsource/C4;)V
    .locals 1

    const-string v0, "adapterRepository"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "publisherDataHolder"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "globalDataWriter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "googleWaterMarkDataWriter"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "crashReporter"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/ironsource/hc;->a:Lcom/ironsource/mediationsdk/c;

    .line 4
    iput-object p2, p0, Lcom/ironsource/hc;->b:Lcom/ironsource/Fa;

    .line 5
    iput-object p3, p0, Lcom/ironsource/hc;->c:Lcom/ironsource/na;

    .line 6
    iput-object p4, p0, Lcom/ironsource/hc;->d:Lcom/ironsource/h7;

    .line 7
    iput-object p5, p0, Lcom/ironsource/hc;->e:Lcom/ironsource/C4;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/mediationsdk/c;Lcom/ironsource/Fa;Lcom/ironsource/na;Lcom/ironsource/h7;Lcom/ironsource/C4;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    .line 8
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object p1

    :cond_0
    and-int/lit8 p7, p6, 0x2

    if-eqz p7, :cond_1

    .line 9
    invoke-static {}, Lcom/ironsource/Fa;->b()Lcom/ironsource/Fa;

    move-result-object p2

    :cond_1
    and-int/lit8 p7, p6, 0x4

    if-eqz p7, :cond_2

    .line 10
    new-instance p3, Lcom/ironsource/na;

    invoke-direct {p3}, Lcom/ironsource/na;-><init>()V

    :cond_2
    and-int/lit8 p7, p6, 0x8

    if-eqz p7, :cond_3

    .line 11
    new-instance p4, Lcom/ironsource/h7;

    invoke-direct {p4, p3}, Lcom/ironsource/h7;-><init>(Lcom/ironsource/na;)V

    :cond_3
    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_4

    .line 12
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object p5

    :cond_4
    move-object p6, p4

    move-object p7, p5

    move-object p4, p2

    move-object p5, p3

    move-object p2, p0

    move-object p3, p1

    .line 13
    invoke-direct/range {p2 .. p7}, Lcom/ironsource/hc;-><init>(Lcom/ironsource/mediationsdk/c;Lcom/ironsource/Fa;Lcom/ironsource/na;Lcom/ironsource/h7;Lcom/ironsource/C4;)V

    return-void
.end method

.method private final a()V
    .locals 4

    .line 6
    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    iget-object v1, p0, Lcom/ironsource/hc;->a:Lcom/ironsource/mediationsdk/c;

    invoke-virtual {v1}, Lcom/ironsource/mediationsdk/c;->e()Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 7
    iget-object v1, p0, Lcom/ironsource/hc;->b:Lcom/ironsource/Fa;

    invoke-virtual {v1}, Lcom/ironsource/Fa;->c()Ljava/util/concurrent/ConcurrentHashMap;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    .line 8
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    .line 9
    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/Map$Entry;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    .line 10
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    .line 11
    :cond_0
    iget-object v0, p0, Lcom/ironsource/hc;->d:Lcom/ironsource/h7;

    invoke-virtual {v0, v1}, Lcom/ironsource/h7;->a(Lorg/json/JSONObject;)V

    .line 12
    iget-object v0, p0, Lcom/ironsource/hc;->c:Lcom/ironsource/na;

    invoke-virtual {v0, v1}, Lcom/ironsource/na;->a(Lorg/json/JSONObject;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 13
    :goto_1
    iget-object v1, p0, Lcom/ironsource/hc;->e:Lcom/ironsource/C4;

    invoke-virtual {v1, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 14
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "got the following error "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method private final a(Ljava/lang/String;Z)V
    .locals 1

    .line 2
    invoke-static {p2}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    .line 3
    invoke-static {p1}, Lcom/ironsource/mediationsdk/metadata/MetaDataUtils;->isMediationOnlyKey(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/ironsource/hc;->b:Lcom/ironsource/Fa;

    invoke-virtual {v0, p1, p2}, Lcom/ironsource/Fa;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/ironsource/hc;->a:Lcom/ironsource/mediationsdk/c;

    invoke-virtual {v0, p1, p2}, Lcom/ironsource/mediationsdk/c;->c(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method private final a(Ljava/util/List;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;Z)V"
        }
    .end annotation

    .line 15
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 16
    invoke-direct {p0, v0, p2}, Lcom/ironsource/hc;->a(Ljava/lang/String;Z)V

    goto :goto_0

    .line 17
    :cond_0
    invoke-direct {p0}, Lcom/ironsource/hc;->a()V

    return-void
.end method


# virtual methods
.method public final a(Z)V
    .locals 1

    .line 1
    const-string v0, "do_not_sell"

    invoke-static {v0}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-direct {p0, v0, p1}, Lcom/ironsource/hc;->a(Ljava/util/List;Z)V

    return-void
.end method

.method public final b(Z)V
    .locals 2

    sget-object v0, Lcom/ironsource/mediationsdk/metadata/a;->g:Ljava/util/List;

    const-string v1, "META_DATA_COPPA_FLAGS"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, v0, p1}, Lcom/ironsource/hc;->a(Ljava/util/List;Z)V

    return-void
.end method
