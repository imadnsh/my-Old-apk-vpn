.class public final Lcom/ironsource/ce;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field private final a:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/Tc;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lorg/json/JSONObject;)V
    .locals 3

    const-string v0, "providerSettings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v0

    const-string v1, "keys(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, LuQ1;->f0(Ljava/util/Iterator;)LpQ1;

    move-result-object v0

    new-instance v1, LK7;

    const/4 v2, 0x2

    invoke-direct {v1, p1, v2}, LK7;-><init>(Lorg/json/JSONObject;I)V

    invoke-static {v0, v1}, LuQ1;->o0(LpQ1;Lkotlin/jvm/functions/Function1;)LPd2;

    move-result-object p1

    invoke-static {p1}, LfW0;->s0(LpQ1;)Ljava/util/Map;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/ce;->a:Ljava/util/Map;

    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Map$Entry;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/Tc;

    invoke-direct {p0, v0}, Lcom/ironsource/ce;->b(Lcom/ironsource/Tc;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-direct {p0, v0}, Lcom/ironsource/ce;->a(Lcom/ironsource/Tc;)Lcom/ironsource/Tc;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/Tc;->b(Lcom/ironsource/Tc;)V

    goto :goto_0

    :cond_1
    return-void
.end method

.method private final a(Lcom/ironsource/Tc;)Lcom/ironsource/Tc;
    .locals 1

    .line 5
    iget-object v0, p0, Lcom/ironsource/ce;->a:Ljava/util/Map;

    invoke-virtual {p1}, Lcom/ironsource/Tc;->h()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/Tc;

    return-object p1
.end method

.method public static synthetic a(Ljava/lang/String;Lorg/json/JSONObject;)Lkotlin/Pair;
    .locals 0

    .line 1
    invoke-static {p1, p0}, Lcom/ironsource/ce;->a(Lorg/json/JSONObject;Ljava/lang/String;)Lkotlin/Pair;

    move-result-object p0

    return-object p0
.end method

.method private static final a(Lorg/json/JSONObject;Ljava/lang/String;)Lkotlin/Pair;
    .locals 2

    .line 3
    new-instance v0, Lcom/ironsource/Tc;

    invoke-static {p1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p0

    const-string v1, "getJSONObject(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v0, p1, p0}, Lcom/ironsource/Tc;-><init>(Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 4
    new-instance p0, Lkotlin/Pair;

    invoke-direct {p0, p1, v0}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object p0
.end method

.method private final b(Lcom/ironsource/Tc;)Z
    .locals 1

    invoke-virtual {p1}, Lcom/ironsource/Tc;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lcom/ironsource/Tc;->l()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method


# virtual methods
.method public final a()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/Tc;",
            ">;"
        }
    .end annotation

    .line 2
    iget-object v0, p0, Lcom/ironsource/ce;->a:Ljava/util/Map;

    return-object v0
.end method
