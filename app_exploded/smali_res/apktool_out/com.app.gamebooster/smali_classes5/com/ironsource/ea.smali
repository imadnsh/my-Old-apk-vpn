.class public Lcom/ironsource/ea;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private a:Ljava/lang/String;

.field private b:Z

.field private c:Z

.field private d:Lcom/ironsource/u8;

.field private e:Ljava/lang/String;

.field private f:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Lcom/ironsource/dd;

.field private h:Z

.field protected i:Z

.field protected j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/ironsource/dd;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/NullPointerException;
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ironsource/ea;->b:Z

    iput-boolean v0, p0, Lcom/ironsource/ea;->c:Z

    const/4 v1, 0x0

    iput-object v1, p0, Lcom/ironsource/ea;->d:Lcom/ironsource/u8;

    iput-boolean v0, p0, Lcom/ironsource/ea;->i:Z

    iput-object v1, p0, Lcom/ironsource/ea;->j:Ljava/lang/String;

    const-string v0, "Instance name can\'t be null"

    invoke-static {p1, v0}, Lcom/ironsource/sdk/utils/SDKUtils;->requireNonEmptyOrNull(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/ea;->a:Ljava/lang/String;

    const-string p1, "AdListener name can\'t be null"

    invoke-static {p2, p1}, Lcom/ironsource/sdk/utils/SDKUtils;->requireNonNull(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/dd;

    iput-object p1, p0, Lcom/ironsource/ea;->g:Lcom/ironsource/dd;

    return-void
.end method


# virtual methods
.method public a()Lcom/ironsource/da;
    .locals 11

    .line 5
    new-instance v0, Lcom/ironsource/da;

    .line 6
    invoke-virtual {p0}, Lcom/ironsource/ea;->b()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/ea;->a:Ljava/lang/String;

    iget-boolean v3, p0, Lcom/ironsource/ea;->b:Z

    iget-boolean v4, p0, Lcom/ironsource/ea;->c:Z

    iget-boolean v5, p0, Lcom/ironsource/ea;->h:Z

    iget-boolean v6, p0, Lcom/ironsource/ea;->i:Z

    iget-object v7, p0, Lcom/ironsource/ea;->j:Ljava/lang/String;

    iget-object v8, p0, Lcom/ironsource/ea;->f:Ljava/util/Map;

    iget-object v9, p0, Lcom/ironsource/ea;->g:Lcom/ironsource/dd;

    iget-object v10, p0, Lcom/ironsource/ea;->d:Lcom/ironsource/u8;

    invoke-direct/range {v0 .. v10}, Lcom/ironsource/da;-><init>(Ljava/lang/String;Ljava/lang/String;ZZZZLjava/lang/String;Ljava/util/Map;Lcom/ironsource/dd;Lcom/ironsource/u8;)V

    return-object v0
.end method

.method public a(Lcom/ironsource/u8;)Lcom/ironsource/ea;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/ironsource/ea;->d:Lcom/ironsource/u8;

    return-object p0
.end method

.method public a(Ljava/lang/String;)Lcom/ironsource/ea;
    .locals 0

    .line 3
    iput-object p1, p0, Lcom/ironsource/ea;->e:Ljava/lang/String;

    return-object p0
.end method

.method public a(Ljava/util/Map;)Lcom/ironsource/ea;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/ironsource/ea;"
        }
    .end annotation

    .line 4
    iput-object p1, p0, Lcom/ironsource/ea;->f:Ljava/util/Map;

    return-object p0
.end method

.method public a(Z)Lcom/ironsource/ea;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ironsource/ea;->c:Z

    return-object p0
.end method

.method public b(Ljava/lang/String;)Lcom/ironsource/ea;
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/ironsource/ea;->j:Ljava/lang/String;

    return-object p0
.end method

.method public b(Z)Lcom/ironsource/ea;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/ironsource/ea;->i:Z

    return-object p0
.end method

.method public b()Ljava/lang/String;
    .locals 3

    .line 3
    iget-object v0, p0, Lcom/ironsource/ea;->e:Ljava/lang/String;

    if-eqz v0, :cond_0

    return-object v0

    .line 4
    :cond_0
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v0

    .line 5
    :try_start_0
    const-string v1, "name"

    iget-object v2, p0, Lcom/ironsource/ea;->a:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 6
    const-string v1, "rewarded"

    iget-boolean v2, p0, Lcom/ironsource/ea;->b:Z

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v1

    .line 7
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v2

    invoke-virtual {v2, v1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 8
    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 9
    :goto_0
    iget-boolean v1, p0, Lcom/ironsource/ea;->c:Z

    if-nez v1, :cond_2

    iget-boolean v1, p0, Lcom/ironsource/ea;->h:Z

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {v0}, Lcom/ironsource/pa;->a(Lorg/json/JSONObject;)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    :cond_2
    :goto_1
    invoke-static {}, Lcom/ironsource/pa;->a()Ljava/lang/String;

    move-result-object v0

    :goto_2
    return-object v0
.end method

.method public c()Lcom/ironsource/ea;
    .locals 1

    const/4 v0, 0x1

    .line 1
    iput-boolean v0, p0, Lcom/ironsource/ea;->b:Z

    return-object p0
.end method

.method public c(Z)Lcom/ironsource/ea;
    .locals 0

    .line 2
    iput-boolean p1, p0, Lcom/ironsource/ea;->h:Z

    return-object p0
.end method
