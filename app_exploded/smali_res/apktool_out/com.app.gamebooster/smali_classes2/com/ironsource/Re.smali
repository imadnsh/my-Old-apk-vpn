.class public final Lcom/ironsource/Re;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Lcom/ironsource/lf;

.field private final b:Lcom/ironsource/ae;

.field private final c:Lcom/ironsource/ce;

.field private final d:Lcom/ironsource/e4;

.field private final e:Lcom/ironsource/c6;


# direct methods
.method public constructor <init>(Lcom/ironsource/lf;)V
    .locals 3

    const-string v0, "fullResponse"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Re;->a:Lcom/ironsource/lf;

    new-instance v0, Lcom/ironsource/ae;

    invoke-virtual {p1}, Lcom/ironsource/lf;->j()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "providerOrder"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    :cond_0
    invoke-direct {v0, v1}, Lcom/ironsource/ae;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/Re;->b:Lcom/ironsource/ae;

    new-instance v0, Lcom/ironsource/ce;

    invoke-virtual {p1}, Lcom/ironsource/lf;->j()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "providerSettings"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_1

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    :cond_1
    invoke-direct {v0, v1}, Lcom/ironsource/ce;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/Re;->c:Lcom/ironsource/ce;

    new-instance v0, Lcom/ironsource/e4;

    invoke-virtual {p1}, Lcom/ironsource/lf;->j()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "configurations"

    invoke-virtual {v1, v2}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v1

    if-nez v1, :cond_2

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    :cond_2
    invoke-direct {v0, v1}, Lcom/ironsource/e4;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/Re;->d:Lcom/ironsource/e4;

    new-instance v0, Lcom/ironsource/c6;

    invoke-virtual {p1}, Lcom/ironsource/lf;->j()Lorg/json/JSONObject;

    move-result-object p1

    const-string v1, "experiments"

    invoke-virtual {p1, v1}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    if-nez p1, :cond_3

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object p1

    :cond_3
    invoke-direct {v0, p1}, Lcom/ironsource/c6;-><init>(Lorg/json/JSONObject;)V

    iput-object v0, p0, Lcom/ironsource/Re;->e:Lcom/ironsource/c6;

    return-void
.end method


# virtual methods
.method public final a()Lcom/ironsource/e4;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Re;->d:Lcom/ironsource/e4;

    return-object v0
.end method

.method public final b()Lcom/ironsource/c6;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Re;->e:Lcom/ironsource/c6;

    return-object v0
.end method

.method public final c()Lcom/ironsource/lf;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Re;->a:Lcom/ironsource/lf;

    return-object v0
.end method

.method public final d()Lcom/ironsource/ae;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Re;->b:Lcom/ironsource/ae;

    return-object v0
.end method

.method public final e()Lcom/ironsource/ce;
    .locals 1

    iget-object v0, p0, Lcom/ironsource/Re;->c:Lcom/ironsource/ce;

    return-object v0
.end method
