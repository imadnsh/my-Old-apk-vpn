.class public final Lcom/ironsource/ag;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lcom/ironsource/ag;

.field private static final b:Lkotlin/Lazy;

.field private static final c:Lkotlin/Lazy;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/ag;

    invoke-direct {v0}, Lcom/ironsource/ag;-><init>()V

    sput-object v0, Lcom/ironsource/ag;->a:Lcom/ironsource/ag;

    new-instance v0, Lh92;

    const/16 v1, 0xa

    invoke-direct {v0, v1}, Lh92;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, Lcom/ironsource/ag;->b:Lkotlin/Lazy;

    new-instance v0, Lh92;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Lh92;-><init>(I)V

    invoke-static {v0}, Ls81;->U(Lte0;)Lv42;

    move-result-object v0

    sput-object v0, Lcom/ironsource/ag;->c:Lkotlin/Lazy;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static final a()LSG;
    .locals 3

    .line 1
    sget-object v0, LJU;->a:LAP;

    .line 2
    sget-object v0, LIO;->b:LIO;

    .line 3
    new-instance v1, Lcom/ironsource/ag$a;

    sget-object v2, LLG;->a:LLG;

    invoke-direct {v1, v2}, Lcom/ironsource/ag$a;-><init>(LLG;)V

    .line 4
    invoke-virtual {v0, v1}, Lr0;->plus(LHG;)LHG;

    move-result-object v0

    .line 5
    invoke-static {v0}, LZI;->b(LHG;)LuF;

    move-result-object v0

    return-object v0
.end method

.method private final a(Ljava/lang/Runnable;)Z
    .locals 3

    .line 6
    :try_start_0
    invoke-direct {p0}, Lcom/ironsource/ag;->b()LSG;

    move-result-object v0

    new-instance v1, Lcom/ironsource/ag$b;

    const/4 v2, 0x0

    invoke-direct {v1, p1, v2}, Lcom/ironsource/ag$b;-><init>(Ljava/lang/Runnable;LyF;)V

    const/4 p1, 0x3

    invoke-static {v0, v2, v2, v1, p1}, Lth0;->G(LSG;LHG;LVG;Lkotlin/jvm/functions/Function2;I)LzZ1;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 p1, 0x1

    return p1

    :catchall_0
    move-exception p1

    .line 7
    :try_start_1
    invoke-static {p1}, Lcom/ironsource/Zf;->a(Ljava/lang/Throwable;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 8
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 9
    :goto_0
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Failed to launch coroutine: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    const/4 p1, 0x0

    return p1
.end method

.method private final b()LSG;
    .locals 1

    .line 1
    sget-object v0, Lcom/ironsource/ag;->c:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LSG;

    return-object v0
.end method

.method private final c()Lcom/ironsource/Fe;
    .locals 1

    sget-object v0, Lcom/ironsource/ag;->b:Lkotlin/Lazy;

    invoke-interface {v0}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/Fe;

    return-object v0
.end method

.method private static final d()Lcom/ironsource/Fe;
    .locals 4

    new-instance v0, Lcom/ironsource/Fe;

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/16 v3, 0x10

    invoke-direct {v0, v3, v1, v2, v1}, Lcom/ironsource/Fe;-><init>(ILjava/util/concurrent/ThreadFactory;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public static synthetic e()LSG;
    .locals 1

    invoke-static {}, Lcom/ironsource/ag;->a()LSG;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic f()Lcom/ironsource/Fe;
    .locals 1

    invoke-static {}, Lcom/ironsource/ag;->d()Lcom/ironsource/Fe;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final b(Ljava/lang/Runnable;)V
    .locals 1

    const-string v0, "action"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0, p1}, Lcom/ironsource/ag;->a(Ljava/lang/Runnable;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/ironsource/ag;->c()Lcom/ironsource/Fe;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/util/concurrent/ScheduledThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V

    :cond_0
    return-void
.end method
