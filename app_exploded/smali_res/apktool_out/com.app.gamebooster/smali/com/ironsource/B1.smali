.class public final Lcom/ironsource/B1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/B1$a;,
        Lcom/ironsource/B1$b;
    }
.end annotation


# static fields
.field public static final a:Lcom/ironsource/B1$b;

.field private static final b:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/B1$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/B1$b;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/B1;->a:Lcom/ironsource/B1$b;

    const-class v0, Lcom/ironsource/B1$b;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/ironsource/B1;->b:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Landroid/content/Context;Lcom/ironsource/D1$a;)Lcom/ironsource/B1$a;
    .locals 1

    .line 4
    invoke-static {p1}, Lcom/ironsource/l0;->a(Landroid/content/Context;)Landroid/adservices/measurement/MeasurementManager;

    move-result-object p1

    if-nez p1, :cond_0

    .line 5
    sget-object p1, Lcom/ironsource/B1;->b:Ljava/lang/String;

    const-string v0, "could not obtain measurement manager"

    invoke-static {p1, v0}, Lcom/ironsource/sdk/utils/Logger;->i(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, p2, v0}, Lcom/ironsource/B1;->a(Lcom/ironsource/D1;Ljava/lang/String;)Lcom/ironsource/B1$a;

    move-result-object p1

    return-object p1

    .line 7
    :cond_0
    :try_start_0
    instance-of v0, p2, Lcom/ironsource/D1$a$b;

    if-eqz v0, :cond_1

    invoke-direct {p0, p2, p1}, Lcom/ironsource/B1;->a(Lcom/ironsource/D1$a;Landroid/adservices/measurement/MeasurementManager;)Lcom/ironsource/B1$a;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    .line 8
    :cond_1
    instance-of v0, p2, Lcom/ironsource/D1$a$a;

    if-eqz v0, :cond_2

    move-object v0, p2

    check-cast v0, Lcom/ironsource/D1$a$a;

    invoke-direct {p0, v0, p1}, Lcom/ironsource/B1;->a(Lcom/ironsource/D1$a$a;Landroid/adservices/measurement/MeasurementManager;)Lcom/ironsource/B1$a;

    move-result-object p1

    return-object p1

    .line 9
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 10
    :goto_0
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 11
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    const-string v0, "failed to handle attribution, message: "

    .line 12
    invoke-static {v0, p1}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 13
    invoke-direct {p0, p2, p1}, Lcom/ironsource/B1;->a(Lcom/ironsource/D1;Ljava/lang/String;)Lcom/ironsource/B1$a;

    move-result-object p1

    return-object p1
.end method

.method private final a(Lcom/ironsource/D1$a$a;Landroid/adservices/measurement/MeasurementManager;)Lcom/ironsource/B1$a;
    .locals 13

    .line 21
    invoke-virtual {p1}, Lcom/ironsource/D1$a$a;->b()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v4

    .line 22
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v5

    .line 23
    invoke-virtual {p1}, Lcom/ironsource/D1$a$a;->n()I

    move-result v9

    .line 24
    invoke-virtual {p1}, Lcom/ironsource/D1$a$a;->o()Lcom/ironsource/D1$a$a$a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/D1$a$a$a;->c()I

    move-result v0

    int-to-float v10, v0

    .line 25
    invoke-virtual {p1}, Lcom/ironsource/D1$a$a;->o()Lcom/ironsource/D1$a$a$a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/D1$a$a$a;->d()I

    move-result v0

    int-to-float v11, v0

    .line 26
    invoke-virtual {p1}, Lcom/ironsource/D1$a$a;->p()I

    move-result v12

    move-wide v7, v5

    .line 27
    invoke-static/range {v5 .. v12}, Landroid/view/MotionEvent;->obtain(JJIFFI)Landroid/view/MotionEvent;

    move-result-object v5

    .line 28
    new-instance v1, Lcom/ironsource/B1$c;

    const/4 v6, 0x0

    move-object v2, p0

    move-object v3, p2

    invoke-direct/range {v1 .. v6}, Lcom/ironsource/B1$c;-><init>(Lcom/ironsource/B1;Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;Landroid/view/MotionEvent;LyF;)V

    invoke-static {v1}, Lth0;->U(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 29
    invoke-direct {p0, p1}, Lcom/ironsource/B1;->a(Lcom/ironsource/D1$a;)Lcom/ironsource/B1$a;

    move-result-object p1

    return-object p1
.end method

.method private final a(Lcom/ironsource/D1$a;)Lcom/ironsource/B1$a;
    .locals 4

    .line 34
    instance-of v0, p1, Lcom/ironsource/D1$a$a;

    if-eqz v0, :cond_0

    const-string v0, "click"

    goto :goto_0

    :cond_0
    const-string v0, "impression"

    .line 35
    :goto_0
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v2

    const-string v3, "type"

    invoke-virtual {v2, v3, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    const-string v2, "params"

    invoke-virtual {v1, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object v0

    .line 36
    new-instance v1, Lcom/ironsource/B1$a;

    .line 37
    invoke-interface {p1}, Lcom/ironsource/D1;->a()Ljava/lang/String;

    move-result-object v2

    .line 38
    invoke-interface {p1}, Lcom/ironsource/D1;->d()Lcom/ironsource/F8$e;

    move-result-object v3

    .line 39
    invoke-interface {p1}, Lcom/ironsource/D1;->e()Ljava/lang/String;

    move-result-object p1

    .line 40
    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    .line 41
    invoke-direct {v1, v2, v3, p1, v0}, Lcom/ironsource/B1$a;-><init>(Ljava/lang/String;Lcom/ironsource/F8$e;Ljava/lang/String;Lorg/json/JSONObject;)V

    return-object v1
.end method

.method private final a(Lcom/ironsource/D1$a;Landroid/adservices/measurement/MeasurementManager;)Lcom/ironsource/B1$a;
    .locals 3

    .line 18
    invoke-interface {p1}, Lcom/ironsource/D1$a;->b()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    .line 19
    new-instance v1, Lcom/ironsource/B1$d;

    const/4 v2, 0x0

    invoke-direct {v1, p0, p2, v0, v2}, Lcom/ironsource/B1$d;-><init>(Lcom/ironsource/B1;Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;LyF;)V

    invoke-static {v1}, Lth0;->U(Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;

    .line 20
    invoke-direct {p0, p1}, Lcom/ironsource/B1;->a(Lcom/ironsource/D1$a;)Lcom/ironsource/B1$a;

    move-result-object p1

    return-object p1
.end method

.method private final a(Lcom/ironsource/D1;Ljava/lang/String;)Lcom/ironsource/B1$a;
    .locals 5

    .line 42
    instance-of v0, p1, Lcom/ironsource/D1$a$a;

    if-eqz v0, :cond_0

    const-string v0, "click"

    goto :goto_0

    :cond_0
    const-string v0, "impression"

    .line 43
    :goto_0
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "reason"

    invoke-virtual {v1, v2, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p2

    const-string v1, "type"

    invoke-virtual {p2, v1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p2

    .line 44
    new-instance v0, Lcom/ironsource/B1$a;

    .line 45
    invoke-interface {p1}, Lcom/ironsource/D1;->c()Ljava/lang/String;

    move-result-object v1

    .line 46
    invoke-interface {p1}, Lcom/ironsource/D1;->d()Lcom/ironsource/F8$e;

    move-result-object v2

    .line 47
    invoke-interface {p1}, Lcom/ironsource/D1;->e()Ljava/lang/String;

    move-result-object p1

    .line 48
    invoke-static {}, Lcom/safedk/android/internal/partials/IronSourceNetworkBridge;->jsonObjectInit()Lorg/json/JSONObject;

    move-result-object v3

    const-string v4, "params"

    invoke-virtual {v3, v4, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    move-result-object p2

    const-string v3, "put(...)"

    invoke-static {p2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 49
    invoke-direct {v0, v1, v2, p1, p2}, Lcom/ironsource/B1$a;-><init>(Ljava/lang/String;Lcom/ironsource/F8$e;Ljava/lang/String;Lorg/json/JSONObject;)V

    return-object v0
.end method

.method private final a(Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;Landroid/view/MotionEvent;LyF;)Ljava/lang/Object;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/adservices/measurement/MeasurementManager;",
            "Landroid/net/Uri;",
            "Landroid/view/MotionEvent;",
            "LyF;",
            ")",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 30
    new-instance v0, LaL1;

    invoke-static {p4}, Lbv2;->y(LyF;)LyF;

    move-result-object p4

    invoke-direct {v0, p4}, LaL1;-><init>(LyF;)V

    .line 31
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p4

    invoke-static {v0}, Lcom/ironsource/C1;->a(LyF;)Landroid/os/OutcomeReceiver;

    move-result-object v1

    .line 32
    invoke-static {p1, p2, p3, p4, v1}, Lc6;->l(Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;Landroid/view/MotionEvent;Ljava/util/concurrent/ExecutorService;Landroid/os/OutcomeReceiver;)V

    .line 33
    invoke-virtual {v0}, LaL1;->b()Ljava/lang/Object;

    move-result-object p1

    sget-object p2, LTG;->a:LTG;

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, LTi2;->a:LTi2;

    return-object p1
.end method

.method public static final synthetic a(Lcom/ironsource/B1;Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;Landroid/view/MotionEvent;LyF;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ironsource/B1;->a(Landroid/adservices/measurement/MeasurementManager;Landroid/net/Uri;Landroid/view/MotionEvent;LyF;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Landroid/content/Context;Lcom/ironsource/D1;)Lcom/ironsource/B1$a;
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "message"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    instance-of v0, p2, Lcom/ironsource/D1$a;

    if-eqz v0, :cond_0

    check-cast p2, Lcom/ironsource/D1$a;

    invoke-direct {p0, p1, p2}, Lcom/ironsource/B1;->a(Landroid/content/Context;Lcom/ironsource/D1$a;)Lcom/ironsource/B1$a;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method
