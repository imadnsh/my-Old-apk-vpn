.class public abstract Lcom/ironsource/bh;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/bh$a;,
        Lcom/ironsource/bh$b;
    }
.end annotation


# static fields
.field public static final d:Lcom/ironsource/bh$a;


# instance fields
.field private final a:Lcom/ironsource/b1;

.field private final b:Lcom/ironsource/F0;

.field private final c:Lcom/ironsource/rd;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/bh$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/bh$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/bh;->d:Lcom/ironsource/bh$a;

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/F0;)V
    .locals 1

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/bh;->a:Lcom/ironsource/b1;

    iput-object p2, p0, Lcom/ironsource/bh;->b:Lcom/ironsource/F0;

    new-instance p1, Lcom/ironsource/bh$c;

    invoke-direct {p1}, Lcom/ironsource/bh$c;-><init>()V

    iput-object p1, p0, Lcom/ironsource/bh;->c:Lcom/ironsource/rd;

    return-void
.end method

.method private final a(Lcom/ironsource/H2;Lcom/ironsource/E2;Lcom/ironsource/D;Lcom/ironsource/H;)Lcom/ironsource/A;
    .locals 14

    move-object/from16 v0, p4

    .line 29
    iget-object v1, p0, Lcom/ironsource/bh;->b:Lcom/ironsource/F0;

    invoke-virtual {p1}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object v2

    const-string v3, "getInstanceName(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Lcom/ironsource/F0;->a(Ljava/lang/String;)Lcom/ironsource/mediationsdk/model/NetworkSettings;

    move-result-object v6

    const/4 v1, 0x0

    if-nez v6, :cond_0

    .line 30
    invoke-virtual {p1}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 31
    const-string v0, "Could not find matching provider settings for auction response item"

    invoke-direct {p0, v0, p1}, Lcom/ironsource/bh;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    :cond_0
    if-nez v0, :cond_1

    .line 32
    invoke-virtual {p1}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 33
    const-string v0, "Could not find matching adInstancePayload for auction response item"

    invoke-direct {p0, v0, p1}, Lcom/ironsource/bh;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-object v1

    .line 34
    :cond_1
    invoke-static {}, Lcom/ironsource/mediationsdk/c;->c()Lcom/ironsource/mediationsdk/c;

    move-result-object v1

    .line 35
    iget-object v2, p0, Lcom/ironsource/bh;->b:Lcom/ironsource/F0;

    invoke-virtual {v2}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    iget-object v3, p0, Lcom/ironsource/bh;->b:Lcom/ironsource/F0;

    invoke-virtual {v3}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/g0;->b()Ljava/util/UUID;

    move-result-object v3

    .line 36
    invoke-virtual {v1, v6, v2, v3}, Lcom/ironsource/mediationsdk/c;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;)Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;

    .line 37
    iget-object v1, p0, Lcom/ironsource/bh;->a:Lcom/ironsource/b1;

    invoke-virtual {v1}, Lcom/ironsource/x0;->g()I

    move-result v10

    .line 38
    new-instance v4, Lcom/ironsource/B;

    .line 39
    iget-object v5, p0, Lcom/ironsource/bh;->b:Lcom/ironsource/F0;

    .line 40
    new-instance v8, Lcom/ironsource/k1;

    .line 41
    invoke-virtual {v5, v6}, Lcom/ironsource/F0;->b(Lcom/ironsource/mediationsdk/model/NetworkSettings;)Lorg/json/JSONObject;

    move-result-object v1

    .line 42
    iget-object v2, p0, Lcom/ironsource/bh;->b:Lcom/ironsource/F0;

    invoke-virtual {v2}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    .line 43
    invoke-direct {v8, v6, v1, v2}, Lcom/ironsource/k1;-><init>(Lcom/ironsource/mediationsdk/model/NetworkSettings;Lorg/json/JSONObject;Lcom/ironsource/mediationsdk/IronSource$a;)V

    const/16 v12, 0x40

    const/4 v13, 0x0

    const/4 v11, 0x0

    move-object v9, p1

    move-object/from16 v7, p2

    .line 44
    invoke-direct/range {v4 .. v13}, Lcom/ironsource/B;-><init>(Lcom/ironsource/F0;Lcom/ironsource/mediationsdk/model/NetworkSettings;Lcom/ironsource/E2;Lcom/ironsource/k1;Lcom/ironsource/H2;IZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object/from16 p1, p3

    .line 45
    invoke-interface {p1, v4, v0}, Lcom/ironsource/D;->a(Lcom/ironsource/B;Lcom/ironsource/H;)Lcom/ironsource/A;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic a(Lcom/ironsource/bh;Ljava/util/List;Ljava/util/Map;Lcom/ironsource/E2;Lcom/ironsource/D;Lcom/ironsource/A;ILjava/lang/Object;)Lcom/ironsource/dh;
    .locals 6

    if-nez p7, :cond_1

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    const/4 p5, 0x0

    :cond_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    .line 2
    invoke-virtual/range {v0 .. v5}, Lcom/ironsource/bh;->a(Ljava/util/List;Ljava/util/Map;Lcom/ironsource/E2;Lcom/ironsource/D;Lcom/ironsource/A;)Lcom/ironsource/dh;

    move-result-object p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Super calls with default arguments not supported in this target, function: createAdInstanceWaterfall"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method private final a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 46
    const-string v0, " - item = "

    .line 47
    invoke-static {p1, v0, p2}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 48
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v0, p0, Lcom/ironsource/bh;->a:Lcom/ironsource/b1;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, p1, v1, v2, v1}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 49
    iget-object p2, p0, Lcom/ironsource/bh;->a:Lcom/ironsource/b1;

    invoke-virtual {p2}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/P5;->h()Lcom/ironsource/Gg;

    move-result-object p2

    invoke-virtual {p2, p1}, Lcom/ironsource/Gg;->i(Ljava/lang/String;)V

    return-void
.end method

.method private final b()Lcom/ironsource/Td;
    .locals 5

    iget-object v0, p0, Lcom/ironsource/bh;->b:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v0

    sget-object v1, Lcom/ironsource/bh$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v2, p0, Lcom/ironsource/bh;->a:Lcom/ironsource/b1;

    const-string v3, "Unable to reset preloaded instance"

    const/4 v4, 0x0

    invoke-static {v2, v3, v4, v1, v4}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-object v4

    :cond_0
    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->J()Lcom/ironsource/Sd;

    move-result-object v0

    return-object v0

    :cond_1
    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->E()Lcom/ironsource/Sd;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final a(Ljava/util/List;Ljava/util/Map;Lcom/ironsource/E2;Lcom/ironsource/D;Lcom/ironsource/A;)Lcom/ironsource/dh;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "+",
            "Lcom/ironsource/H2;",
            ">;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/H;",
            ">;",
            "Lcom/ironsource/E2;",
            "Lcom/ironsource/D;",
            "Lcom/ironsource/A;",
            ")",
            "Lcom/ironsource/dh;"
        }
    .end annotation

    const-string v0, "waterfallItems"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInstancePayloads"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionData"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adInstanceFactory"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/bh;->a:Lcom/ironsource/b1;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v2

    const-string v3, "waterfall.size() = "

    .line 4
    invoke-static {v2, v3}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x2

    .line 5
    invoke-static {v1, v2, v3, v4, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 7
    invoke-interface {p1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v2, 0x0

    move v5, v2

    :goto_0
    if-ge v2, v1, :cond_2

    .line 8
    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/ironsource/H2;

    if-nez v5, :cond_0

    if-eqz p5, :cond_0

    .line 9
    invoke-virtual {p5}, Lcom/ironsource/A;->p()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object v8

    invoke-static {v7, v8}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    .line 10
    invoke-virtual {p5, v6}, Lcom/ironsource/A;->a(Lcom/ironsource/H2;)V

    .line 11
    invoke-virtual {v0, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const/4 v5, 0x1

    goto :goto_1

    .line 12
    :cond_0
    invoke-virtual {v6}, Lcom/ironsource/H2;->c()Ljava/lang/String;

    move-result-object v7

    invoke-interface {p2, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lcom/ironsource/H;

    .line 13
    invoke-direct {p0, v6, p3, p4, v7}, Lcom/ironsource/bh;->a(Lcom/ironsource/H2;Lcom/ironsource/E2;Lcom/ironsource/D;Lcom/ironsource/H;)Lcom/ironsource/A;

    move-result-object v6

    if-eqz v6, :cond_1

    .line 14
    invoke-virtual {v6}, Lcom/ironsource/A;->g()Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;

    move-result-object v7

    if-eqz v7, :cond_1

    .line 15
    invoke-virtual {v0, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    if-eqz p5, :cond_3

    if-nez v5, :cond_3

    .line 16
    invoke-virtual {p0}, Lcom/ironsource/bh;->c()V

    .line 17
    :cond_3
    new-instance p1, Lcom/ironsource/dh;

    invoke-direct {p1, v0}, Lcom/ironsource/dh;-><init>(Ljava/util/List;)V

    .line 18
    invoke-virtual {p1}, Lcom/ironsource/dh;->d()Ljava/lang/String;

    move-result-object p2

    const-string p3, "updateWaterfall() - next waterfall is "

    .line 19
    invoke-static {p3, p2}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 20
    sget-object p3, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object p4, p0, Lcom/ironsource/bh;->a:Lcom/ironsource/b1;

    invoke-static {p4, p2, v3, v4, v3}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, p2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-object p1
.end method

.method public a()Lcom/ironsource/rd;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/bh;->c:Lcom/ironsource/rd;

    return-object v0
.end method

.method public abstract a(Lcom/ironsource/D;Lcom/ironsource/ch;)V
.end method

.method public final c()V
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/bh;->b()Lcom/ironsource/Td;

    move-result-object v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v1, p0, Lcom/ironsource/bh;->b:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Lcom/ironsource/Td;->a(Ljava/lang/String;Z)V

    return-void
.end method
