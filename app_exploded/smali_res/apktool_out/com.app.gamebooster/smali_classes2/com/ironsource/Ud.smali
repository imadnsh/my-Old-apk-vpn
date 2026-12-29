.class public final Lcom/ironsource/Ud;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Vd;


# instance fields
.field private final a:Lcom/ironsource/b1;

.field private final b:Lcom/ironsource/F0;

.field private final c:Lkotlin/jvm/functions/Function1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/jvm/functions/Function1;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/F0;Lkotlin/jvm/functions/Function1;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/b1;",
            "Lcom/ironsource/F0;",
            "Lkotlin/jvm/functions/Function1;",
            ")V"
        }
    .end annotation

    const-string v0, "adUnitTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "createProviderTools"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Ud;->a:Lcom/ironsource/b1;

    .line 3
    iput-object p2, p0, Lcom/ironsource/Ud;->b:Lcom/ironsource/F0;

    .line 4
    iput-object p3, p0, Lcom/ironsource/Ud;->c:Lkotlin/jvm/functions/Function1;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/F0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_0

    .line 5
    new-instance p3, LT72;

    const/16 p4, 0x9

    invoke-direct {p3, p4}, LT72;-><init>(I)V

    .line 6
    :cond_0
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/Ud;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private final a()Lcom/ironsource/E2;
    .locals 6

    .line 23
    new-instance v0, Lcom/ironsource/E2;

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v2

    const/4 v4, 0x0

    const-string v5, ""

    const-string v1, ""

    const/4 v3, 0x0

    invoke-direct/range {v0 .. v5}, Lcom/ironsource/E2;-><init>(Ljava/lang/String;Lorg/json/JSONObject;Lcom/ironsource/H2;ILjava/lang/String;)V

    return-object v0
.end method

.method private static final a(Lcom/ironsource/b1;)Lcom/ironsource/b1;
    .locals 2

    const-string v0, "tools"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/ironsource/b1;

    sget-object v1, Lcom/ironsource/M0$b;->b:Lcom/ironsource/M0$b;

    invoke-direct {v0, p0, v1}, Lcom/ironsource/b1;-><init>(Lcom/ironsource/b1;Lcom/ironsource/M0$b;)V

    return-object v0
.end method

.method private final a(Lcom/ironsource/E2;Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lcom/ironsource/x6;
    .locals 11

    .line 11
    new-instance v0, Lcom/ironsource/H;

    iget-object v1, p0, Lcom/ironsource/Ud;->a:Lcom/ironsource/b1;

    iget-object v2, p0, Lcom/ironsource/Ud;->b:Lcom/ironsource/F0;

    invoke-direct {v0, v1, v2, p2}, Lcom/ironsource/H;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;Lcom/ironsource/mediationsdk/model/NetworkSettings;)V

    .line 12
    new-instance v7, Lcom/ironsource/k1;

    .line 13
    iget-object v1, p0, Lcom/ironsource/Ud;->b:Lcom/ironsource/F0;

    invoke-virtual {v1, p2}, Lcom/ironsource/F0;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lorg/json/JSONObject;

    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/ironsource/Ud;->b:Lcom/ironsource/F0;

    invoke-virtual {v2}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    .line 15
    invoke-direct {v7, p2, v1, v2}, Lcom/ironsource/k1;-><init>(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/IronSource$a;)V

    .line 16
    new-instance v3, Lcom/ironsource/B;

    .line 17
    iget-object v4, p0, Lcom/ironsource/Ud;->b:Lcom/ironsource/F0;

    .line 18
    new-instance v8, Lcom/ironsource/H2;

    invoke-virtual {p2}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v8, v1}, Lcom/ironsource/H2;-><init>(Ljava/lang/String;)V

    .line 19
    iget-object v1, p0, Lcom/ironsource/Ud;->a:Lcom/ironsource/b1;

    invoke-virtual {v1}, Lcom/ironsource/x0;->g()I

    move-result v9

    const/4 v10, 0x1

    move-object v6, p1

    move-object v5, p2

    .line 20
    invoke-direct/range {v3 .. v10}, Lcom/ironsource/B;-><init>(Lcom/ironsource/F0;Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/E2;Lcom/ironsource/k1;Lcom/ironsource/H2;IZ)V

    .line 21
    iget-object p1, p0, Lcom/ironsource/Ud;->c:Lkotlin/jvm/functions/Function1;

    iget-object p2, p0, Lcom/ironsource/Ud;->a:Lcom/ironsource/b1;

    invoke-interface {p1, p2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/b1;

    .line 22
    new-instance p2, Lcom/ironsource/x6;

    invoke-direct {p2, p1, v3, v0}, Lcom/ironsource/x6;-><init>(Lcom/ironsource/b1;Lcom/ironsource/B;Lcom/ironsource/H;)V

    return-object p2
.end method

.method public static synthetic b(Lcom/ironsource/b1;)Lcom/ironsource/b1;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/ironsource/Ud;->a(Lcom/ironsource/b1;)Lcom/ironsource/b1;

    move-result-object p0

    return-object p0
.end method

.method private final b(Ljava/util/List;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ironsource/mediationsdk/model/NetworkSettings;",
            ">;"
        }
    .end annotation

    .line 2
    invoke-static {p1}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/util/HashMap;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/HashMap;-><init>(I)V

    .line 4
    iget-object v2, p0, Lcom/ironsource/Ud;->b:Lcom/ironsource/F0;

    invoke-virtual {v2}, Lcom/ironsource/F0;->n()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ironsource/mediationsdk/model/NetworkSettings;

    .line 5
    invoke-virtual {v3}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 6
    invoke-virtual {v3}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getProviderInstanceName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 7
    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/ironsource/mediationsdk/model/NetworkSettings;

    if-eqz v2, :cond_2

    .line 11
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    return-object v0
.end method


# virtual methods
.method public a(Ljava/util/List;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Ljava/util/List<",
            "Lcom/ironsource/x6;",
            ">;"
        }
    .end annotation

    const-string v0, "instances"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    sget-object p1, Ls00;->a:Ls00;

    return-object p1

    .line 4
    :cond_0
    invoke-direct {p0, p1}, Lcom/ironsource/Ud;->b(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    .line 5
    invoke-direct {p0}, Lcom/ironsource/Ud;->a()Lcom/ironsource/E2;

    move-result-object v0

    .line 6
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {p1, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 8
    check-cast v2, Lcom/ironsource/mediationsdk/model/NetworkSettings;

    .line 9
    invoke-direct {p0, v0, v2}, Lcom/ironsource/Ud;->a(Lcom/ironsource/E2;Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lcom/ironsource/x6;

    move-result-object v2

    .line 10
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v1
.end method
