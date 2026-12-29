.class public final Lcom/ironsource/R1;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/Zb;

.field private final b:Lcom/ironsource/Y1;

.field private final c:Z

.field private final d:Lcom/ironsource/V1;

.field private final e:Lcom/ironsource/c2;

.field private final f:Lcom/ironsource/P1;


# direct methods
.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 2

    const-string v0, "applicationConfigurations"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lcom/ironsource/Zb;

    const-string v1, "loggers"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    :cond_0
    invoke-direct {v0, v1}, Lcom/ironsource/Zb;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/R1;->a:Lcom/ironsource/Zb;

    new-instance v0, Lcom/ironsource/Y1;

    const-string v1, "events"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    :cond_1
    invoke-direct {v0, v1}, Lcom/ironsource/Y1;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/R1;->b:Lcom/ironsource/Y1;

    const-string v0, "integration"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, Lcom/ironsource/R1;->c:Z

    new-instance v0, Lcom/ironsource/V1;

    const-string v1, "crashReporter"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    :cond_2
    invoke-direct {v0, v1}, Lcom/ironsource/V1;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/R1;->d:Lcom/ironsource/V1;

    new-instance v0, Lcom/ironsource/c2;

    const-string v1, "settings"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_3

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    :cond_3
    invoke-direct {v0, v1}, Lcom/ironsource/c2;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/R1;->e:Lcom/ironsource/c2;

    new-instance v0, Lcom/ironsource/P1;

    const-string v1, "auction"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-nez p1, :cond_4

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object p1

    :cond_4
    invoke-direct {v0, p1}, Lcom/ironsource/P1;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/R1;->f:Lcom/ironsource/P1;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/P1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/R1;->f:Lcom/ironsource/P1;

    return-object v0
.end method

.method public final b()Lcom/ironsource/V1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/R1;->d:Lcom/ironsource/V1;

    return-object v0
.end method

.method public final c()Lcom/ironsource/Y1;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/R1;->b:Lcom/ironsource/Y1;

    return-object v0
.end method

.method public final d()Lcom/ironsource/c2;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/R1;->e:Lcom/ironsource/c2;

    return-object v0
.end method

.method public final e()Z
    .locals 1

    iget-boolean v0, p0, Lcom/ironsource/R1;->c:Z

    return v0
.end method

.method public final f()Lcom/ironsource/Zb;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/R1;->a:Lcom/ironsource/Zb;

    return-object v0
.end method
