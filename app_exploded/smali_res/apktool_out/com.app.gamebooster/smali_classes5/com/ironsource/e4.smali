.class public final Lcom/ironsource/e4;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/t;

.field private final b:Lcom/ironsource/t;

.field private final c:Lcom/ironsource/k3;

.field private final d:Lcom/ironsource/mc;

.field private final e:Lcom/ironsource/R1;

.field private final f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LmN0;",
            "Lcom/ironsource/t;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 4

    const-string v0, "configurations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ironsource/t;

    const-string v1, "rewarded"

    invoke-direct {p0, p1, v1}, Lcom/ironsource/e4;->a(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ironsource/t;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/e4;->a:Lcom/ironsource/t;

    new-instance v1, Lcom/ironsource/t;

    const-string v2, "interstitial"

    invoke-direct {p0, p1, v2}, Lcom/ironsource/e4;->a(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/ironsource/t;-><init>(Lorg/json/JSONObject;)V

    iput-object v1, p0, Lcom/ironsource/e4;->b:Lcom/ironsource/t;

    new-instance v2, Lcom/ironsource/k3;

    const-string v3, "banner"

    invoke-direct {p0, p1, v3}, Lcom/ironsource/e4;->a(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/ironsource/k3;-><init>(Lorg/json/JSONObject;)V

    iput-object v2, p0, Lcom/ironsource/e4;->c:Lcom/ironsource/k3;

    new-instance v2, Lcom/ironsource/mc;

    const-string v3, "nativeAd"

    invoke-direct {p0, p1, v3}, Lcom/ironsource/e4;->a(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/ironsource/mc;-><init>(Lorg/json/JSONObject;)V

    iput-object v2, p0, Lcom/ironsource/e4;->d:Lcom/ironsource/mc;

    new-instance v2, Lcom/ironsource/R1;

    const-string v3, "application"

    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-nez p1, :cond_0

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object p1

    :cond_0
    invoke-direct {v2, p1}, Lcom/ironsource/R1;-><init>(Lorg/json/JSONObject;)V

    iput-object v2, p0, Lcom/ironsource/e4;->e:Lcom/ironsource/R1;

    sget-object p1, LmN0;->c:LmN0;

    new-instance v2, Lkotlin/Pair;

    invoke-direct {v2, p1, v1}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    sget-object p1, LmN0;->d:LmN0;

    new-instance v1, Lkotlin/Pair;

    invoke-direct {v1, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    filled-new-array {v2, v1}, [Lkotlin/Pair;

    move-result-object p1

    invoke-static {p1}, LfW0;->j0([Lkotlin/Pair;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/e4;->f:Ljava/util/Map;

    return-void
.end method

.method private final a(Lorg/json/JSONObject;Ljava/lang/String;)Lorg/json/JSONObject;
    .locals 1

    .line 2
    const-string v0, "adFormats"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-virtual {p1, p2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    return-object p1

    .line 3
    :cond_1
    :goto_0
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "LmN0;",
            "Lcom/ironsource/t;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/ironsource/e4;->f:Ljava/util/Map;

    return-object v0
.end method

.method public final b()Lcom/ironsource/R1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/e4;->e:Lcom/ironsource/R1;

    return-object v0
.end method

.method public final c()Lcom/ironsource/k3;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/e4;->c:Lcom/ironsource/k3;

    return-object v0
.end method

.method public final d()Lcom/ironsource/mc;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/e4;->d:Lcom/ironsource/mc;

    return-object v0
.end method
