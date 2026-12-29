.class public final Lcom/ironsource/D1$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/ironsource/D1;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# static fields
.field static final synthetic a:Lcom/ironsource/D1$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ironsource/D1$b;

    invoke-direct {v0}, Lcom/ironsource/D1$b;-><init>()V

    sput-object v0, Lcom/ironsource/D1$b;->a:Lcom/ironsource/D1$b;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Lorg/json/JSONObject;)Lcom/ironsource/D1$a;
    .locals 10

    .line 12
    const-string v0, "success"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 13
    const-string v0, "fail"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 14
    const-string v0, "demandSourceName"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 15
    const-string v0, "productType"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "getString(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Lcom/ironsource/F8$e;->valueOf(Ljava/lang/String;)Lcom/ironsource/F8$e;

    move-result-object v4

    .line 16
    const-string v0, "params"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    .line 17
    const-string v0, "url"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    .line 18
    const-string v0, "type"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 19
    const-string v7, "click"

    invoke-static {v1, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 20
    const-string v0, "coordinates"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    .line 21
    const-string v1, "screenX"

    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v1

    .line 22
    const-string v7, "screenY"

    invoke-virtual {v0, v7}, Lorg/json/JSONObject;->getInt(Ljava/lang/String;)I

    move-result v0

    .line 23
    const-string v7, "action"

    const/4 v8, 0x0

    invoke-virtual {p1, v7, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v7

    .line 24
    const-string v9, "metaState"

    invoke-virtual {p1, v9, v8}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v9

    move p1, v1

    .line 25
    new-instance v1, Lcom/ironsource/D1$a$a;

    .line 26
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    .line 27
    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    .line 28
    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    .line 29
    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    move v8, v7

    .line 30
    new-instance v7, Lcom/ironsource/D1$a$a$a;

    invoke-direct {v7, p1, v0}, Lcom/ironsource/D1$a$a$a;-><init>(II)V

    .line 31
    invoke-direct/range {v1 .. v9}, Lcom/ironsource/D1$a$a;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/F8$e;Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/D1$a$a$a;II)V

    return-object v1

    .line 32
    :cond_0
    const-string v7, "impression"

    invoke-static {v1, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 33
    new-instance v1, Lcom/ironsource/D1$a$b;

    .line 34
    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    .line 35
    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    .line 36
    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    .line 37
    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    .line 38
    invoke-direct/range {v1 .. v6}, Lcom/ironsource/D1$a$b;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/F8$e;Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 39
    :cond_1
    new-instance v1, Ljava/lang/IllegalArgumentException;

    .line 40
    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "JSON does not contain valid type: "

    .line 41
    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 42
    invoke-direct {v1, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Lcom/ironsource/D1;
    .locals 2

    const-string v0, "jsonString"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v0

    .line 2
    const-string p1, "type"

    const-string v1, "none"

    invoke-virtual {v0, p1, v1}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    const-string v1, "attribution"

    invoke-static {p1, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-direct {p0, v0}, Lcom/ironsource/D1$b;->a(Lorg/json/JSONObject;)Lcom/ironsource/D1$a;

    move-result-object p1

    return-object p1

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "unsupported message type: "

    .line 6
    invoke-static {v1, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
