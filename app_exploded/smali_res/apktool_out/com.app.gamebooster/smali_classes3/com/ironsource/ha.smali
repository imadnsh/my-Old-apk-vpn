.class public final Lcom/ironsource/ha;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lcom/ironsource/ha;

.field private static final b:Lcom/ironsource/D9;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lcom/ironsource/ha;

    invoke-direct {v0}, Lcom/ironsource/ha;-><init>()V

    sput-object v0, Lcom/ironsource/ha;->a:Lcom/ironsource/ha;

    new-instance v0, Lcom/ironsource/D9;

    invoke-direct {v0}, Lcom/ironsource/D9;-><init>()V

    sput-object v0, Lcom/ironsource/ha;->b:Lcom/ironsource/D9;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Landroid/content/Context;Lcom/ironsource/lf;Lcom/ironsource/w5;Lqv0;)V
    .locals 5

    .line 19
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/p;->n()Ljava/lang/String;

    move-result-object v0

    .line 20
    invoke-virtual {p2}, Lcom/ironsource/lf;->g()Lcom/ironsource/r9;

    move-result-object v1

    const-string v2, "getInitialConfiguration(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 21
    invoke-virtual {p2}, Lcom/ironsource/lf;->l()Lcom/ironsource/de;

    move-result-object v2

    const-string v3, "IronSource"

    invoke-virtual {v2, v3}, Lcom/ironsource/de;->b(Ljava/lang/String;)Lcom/ironsource/mediationsdk/model/NetworkSettings;

    move-result-object v2

    const-string v3, "getProviderSettings(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    new-instance v3, Lcom/ironsource/W$a;

    invoke-virtual {v2}, Lcom/ironsource/mediationsdk/model/NetworkSettings;->getInterstitialSettings()Lorg/json/JSONObject;

    move-result-object v2

    const-string v4, "getInterstitialSettings(...)"

    invoke-static {v2, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v4}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v4

    invoke-interface {v4}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object v4

    invoke-direct {v3, v2, v4}, Lcom/ironsource/W$a;-><init>(Lorg/json/JSONObject;Lcom/ironsource/P7;)V

    .line 23
    invoke-virtual {v1, v3}, Lcom/ironsource/r9;->a(Lcom/ironsource/W;)V

    .line 24
    invoke-static {}, Lcom/ironsource/mediationsdk/config/ConfigFile;->getConfigFile()Lcom/ironsource/mediationsdk/config/ConfigFile;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/mediationsdk/config/ConfigFile;->getPluginType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/r9;->a(Ljava/lang/String;)V

    .line 25
    invoke-virtual {v1, v0}, Lcom/ironsource/r9;->b(Ljava/lang/String;)V

    .line 26
    new-instance v0, Lcom/ironsource/Y;

    new-instance v2, Lcom/ironsource/Lc;

    invoke-direct {v2}, Lcom/ironsource/Lc;-><init>()V

    invoke-direct {v0, v2}, Lcom/ironsource/Y;-><init>(Lcom/ironsource/Kc;)V

    .line 27
    new-instance v2, Lcom/ironsource/ha$a;

    invoke-direct {v2}, Lcom/ironsource/ha$a;-><init>()V

    .line 28
    invoke-interface {v0, p1, v1, v2}, Lcom/ironsource/X;->a(Landroid/content/Context;Lcom/ironsource/r9;Lqv0;)V

    .line 29
    invoke-direct {p0, p2, p3, p4}, Lcom/ironsource/ha;->a(Lcom/ironsource/lf;Lcom/ironsource/w5;Lqv0;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Je;Lqv0;Lcom/ironsource/Je;)V
    .locals 3

    .line 50
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "InitListener.onInitFailed() error "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    if-eqz p1, :cond_0

    .line 51
    sget-object p0, Lcom/ironsource/ha;->b:Lcom/ironsource/D9;

    invoke-virtual {p0, p2}, Lcom/ironsource/D9;->a(Lcom/ironsource/Je;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p0

    invoke-interface {p1, p0}, Lqv0;->onInitFailed(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    :cond_0
    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/ha;Landroid/content/Context;Lcom/ironsource/lf;Lcom/ironsource/w5;Lqv0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ironsource/ha;->a(Landroid/content/Context;Lcom/ironsource/lf;Lcom/ironsource/w5;Lqv0;)V

    return-void
.end method

.method public static final synthetic a(Lcom/ironsource/ha;Lqv0;Lcom/ironsource/w5;Lcom/ironsource/Je;)V
    .locals 0

    .line 2
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/ha;->a(Lqv0;Lcom/ironsource/w5;Lcom/ironsource/Je;)V

    return-void
.end method

.method private final a(Lcom/ironsource/lf;Lcom/ironsource/w5;Lqv0;)V
    .locals 3

    .line 30
    invoke-virtual {p1}, Lcom/ironsource/lf;->c()Lcom/ironsource/d4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/d4;->b()Lcom/ironsource/S1;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 31
    invoke-virtual {v0}, Lcom/ironsource/S1;->e()Lcom/ironsource/b2;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 32
    invoke-virtual {v0}, Lcom/ironsource/b2;->b()Ljava/util/Map;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 33
    :goto_0
    new-instance v1, Lcom/ironsource/ec;

    invoke-direct {v1}, Lcom/ironsource/ec;-><init>()V

    const/4 v2, 0x1

    .line 34
    invoke-virtual {v1, v0, v2}, Lcom/ironsource/ec;->a(Ljava/util/Map;Z)V

    .line 35
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/p;->n()Ljava/lang/String;

    move-result-object v0

    .line 36
    sget-object v1, Lcom/ironsource/Ec;->e:Lcom/ironsource/Ec$a;

    invoke-virtual {v1}, Lcom/ironsource/Ec$a;->a()Lcom/ironsource/Ec;

    move-result-object v1

    .line 37
    invoke-virtual {p1}, Lcom/ironsource/lf;->l()Lcom/ironsource/de;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/Ec;->a(Lcom/ironsource/de;)V

    .line 38
    invoke-virtual {p1}, Lcom/ironsource/lf;->c()Lcom/ironsource/d4;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/Ec;->a(Lcom/ironsource/d4;)V

    .line 39
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v1, v0}, Lcom/ironsource/Ec;->a(Ljava/lang/String;)V

    .line 40
    invoke-virtual {v1}, Lcom/ironsource/Ec;->g()V

    .line 41
    invoke-static {p2}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v0

    .line 42
    sget-object p2, Lcom/ironsource/ha;->b:Lcom/ironsource/D9;

    invoke-virtual {p1}, Lcom/ironsource/lf;->i()Lcom/ironsource/lf$a;

    move-result-object p1

    const-string v2, "getOrigin(...)"

    invoke-static {p1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2, v0, v1, p1}, Lcom/ironsource/D9;->a(JLcom/ironsource/lf$a;)V

    .line 43
    new-instance p1, LZn2;

    const/16 v0, 0x19

    invoke-direct {p1, p3, v0}, LZn2;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {p2, p1}, Lcom/ironsource/D9;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final a(Lqv0;)V
    .locals 2

    .line 44
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "InitListener.onInitSuccess()"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    if-eqz p0, :cond_0

    .line 45
    invoke-interface {p0}, Lqv0;->onInitSuccess()V

    :cond_0
    return-void
.end method

.method private final a(Lqv0;Lcom/ironsource/w5;Lcom/ironsource/Je;)V
    .locals 3

    .line 46
    invoke-static {p2}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v0

    .line 47
    sget-object p2, Lcom/ironsource/ha;->b:Lcom/ironsource/D9;

    invoke-virtual {p2, p3}, Lcom/ironsource/D9;->b(Lcom/ironsource/Je;)Lcom/ironsource/Je;

    move-result-object v2

    .line 48
    invoke-virtual {p2, v2, v0, v1}, Lcom/ironsource/D9;->a(Lcom/ironsource/Je;J)V

    .line 49
    new-instance v0, Lqs1;

    const/16 v1, 0x14

    invoke-direct {v0, p3, p1, v2, v1}, Lqs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {p2, v0}, Lcom/ironsource/D9;->b(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final a(Lrv0;Landroid/content/Context;Lqv0;)V
    .locals 7

    .line 9
    new-instance v0, Lcom/ironsource/w5;

    invoke-direct {v0}, Lcom/ironsource/w5;-><init>()V

    .line 10
    new-instance v1, Lcom/ironsource/Qe;

    .line 11
    iget-object v2, p0, Lrv0;->a:Ljava/lang/String;

    .line 12
    sget-object v3, Lcom/ironsource/ha;->b:Lcom/ironsource/D9;

    .line 13
    iget-object p0, p0, Lrv0;->b:Ljava/util/List;

    .line 14
    invoke-virtual {v3, p0}, Lcom/ironsource/D9;->a(Ljava/util/List;)[Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object p0

    invoke-static {p0}, Lli;->Q0([Ljava/lang/Object;)Ljava/util/ArrayList;

    move-result-object v4

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v3, 0x0

    .line 15
    invoke-direct/range {v1 .. v6}, Lcom/ironsource/Qe;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 16
    sget-object p0, Lcom/ironsource/Xe;->a:Lcom/ironsource/Xe;

    .line 17
    new-instance v2, Lcom/ironsource/ha$b;

    invoke-direct {v2, p1, v0, p2}, Lcom/ironsource/ha$b;-><init>(Landroid/content/Context;Lcom/ironsource/w5;Lqv0;)V

    .line 18
    invoke-virtual {p0, p1, v1, v2}, Lcom/ironsource/Xe;->c(Landroid/content/Context;Lcom/ironsource/Qe;Lcom/ironsource/Oe;)V

    return-void
.end method

.method private final a(Z)V
    .locals 2

    .line 52
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v0

    .line 53
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ext1"

    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 54
    new-instance p1, Lcom/ironsource/N5;

    sget-object v1, Lcom/ironsource/O5;->f:Lcom/ironsource/O5;

    invoke-direct {p1, v1, v0}, Lcom/ironsource/N5;-><init>(Lcom/ironsource/O5;Lorg/json/JSONObject;)V

    .line 55
    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/Y7;->q()Lcom/ironsource/O1;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/B3;->a(Lcom/ironsource/N5;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/Je;Lqv0;Lcom/ironsource/Je;)V
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ironsource/ha;->a(Lcom/ironsource/Je;Lqv0;Lcom/ironsource/Je;)V

    return-void
.end method

.method public static synthetic c(Lrv0;Landroid/content/Context;Lqv0;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/ha;->a(Lrv0;Landroid/content/Context;Lqv0;)V

    return-void
.end method

.method public static synthetic d(Lqv0;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/ha;->a(Lqv0;)V

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lrv0;Lqv0;)V
    .locals 6

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initRequest"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "initializationListener"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->API:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 4
    iget-object v1, p2, Lrv0;->a:Ljava/lang/String;

    .line 5
    iget-object v2, p2, Lrv0;->b:Ljava/util/List;

    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "IronSourceAds.init() appkey: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", legacyAdFormats: "

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", context: "

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->info(Ljava/lang/String;)V

    .line 8
    sget-object v0, Lcom/ironsource/ha;->b:Lcom/ironsource/D9;

    new-instance v1, Lqs1;

    const/16 v2, 0x15

    invoke-direct {v1, p2, p1, p3, v2}, Lqs1;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v0, v1}, Lcom/ironsource/D9;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final a(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "key"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 56
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 57
    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 58
    invoke-static {}, Lcom/ironsource/mediationsdk/p;->g()Lcom/ironsource/mediationsdk/p;

    move-result-object p2

    invoke-virtual {p2, p1, v0}, Lcom/ironsource/mediationsdk/p;->a(Ljava/lang/String;Ljava/util/List;)V

    return-void
.end method

.method public final b(Z)V
    .locals 1

    .line 2
    invoke-direct {p0, p1}, Lcom/ironsource/ha;->a(Z)V

    .line 3
    new-instance v0, Lcom/ironsource/Jc;

    invoke-direct {v0}, Lcom/ironsource/Jc;-><init>()V

    invoke-virtual {v0, p1}, Lcom/ironsource/Jc;->a(Z)V

    return-void
.end method
