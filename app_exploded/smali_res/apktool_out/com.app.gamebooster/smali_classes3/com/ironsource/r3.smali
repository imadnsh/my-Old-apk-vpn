.class public final Lcom/ironsource/r3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Ub;
.implements Lcom/ironsource/V2;


# instance fields
.field private final a:LZl;

.field private final b:LJ5;

.field private final c:Lcom/ironsource/G2;

.field private final d:Lcom/ironsource/Vb;

.field private final e:Lcom/ironsource/Pc;

.field private final f:Lcom/ironsource/z1;

.field private final g:Lcom/ironsource/U;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/ironsource/U<",
            "Lcom/unity3d/ironsourceads/banner/BannerAdView;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Lcom/ironsource/Y2;

.field private final i:Lcom/ironsource/zg$c;

.field private final j:Ljava/util/concurrent/Executor;

.field private k:Lcom/ironsource/w5;

.field private l:Lcom/ironsource/zg;

.field private m:Lcom/ironsource/o2;

.field private n:Z


# direct methods
.method public constructor <init>(LZl;LJ5;Lcom/ironsource/G2;Lcom/ironsource/Vb;Lcom/ironsource/Pc;Lcom/ironsource/z1;Lcom/ironsource/U;Lcom/ironsource/Y2;Lcom/ironsource/zg$c;Ljava/util/concurrent/Executor;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LZl;",
            "LJ5;",
            "Lcom/ironsource/G2;",
            "Lcom/ironsource/Vb;",
            "Lcom/ironsource/Pc;",
            "Lcom/ironsource/z1;",
            "Lcom/ironsource/U<",
            "Lcom/unity3d/ironsourceads/banner/BannerAdView;",
            ">;",
            "Lcom/ironsource/Y2;",
            "Lcom/ironsource/zg$c;",
            "Ljava/util/concurrent/Executor;",
            ")V"
        }
    .end annotation

    const-string v0, "adRequest"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "size"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionResponseFetcher"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "loadTaskConfig"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkLoadApi"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analytics"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adLoadTaskListener"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adLayoutFactory"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "timerFactory"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "taskFinishedExecutor"

    invoke-static {p10, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/r3;->a:LZl;

    .line 3
    iput-object p2, p0, Lcom/ironsource/r3;->b:LJ5;

    .line 4
    iput-object p3, p0, Lcom/ironsource/r3;->c:Lcom/ironsource/G2;

    .line 5
    iput-object p4, p0, Lcom/ironsource/r3;->d:Lcom/ironsource/Vb;

    .line 6
    iput-object p5, p0, Lcom/ironsource/r3;->e:Lcom/ironsource/Pc;

    .line 7
    iput-object p6, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    .line 8
    iput-object p7, p0, Lcom/ironsource/r3;->g:Lcom/ironsource/U;

    .line 9
    iput-object p8, p0, Lcom/ironsource/r3;->h:Lcom/ironsource/Y2;

    .line 10
    iput-object p9, p0, Lcom/ironsource/r3;->i:Lcom/ironsource/zg$c;

    .line 11
    iput-object p10, p0, Lcom/ironsource/r3;->j:Ljava/util/concurrent/Executor;

    return-void
.end method

.method public synthetic constructor <init>(LZl;LJ5;Lcom/ironsource/G2;Lcom/ironsource/Vb;Lcom/ironsource/Pc;Lcom/ironsource/z1;Lcom/ironsource/U;Lcom/ironsource/Y2;Lcom/ironsource/zg$c;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 13

    move/from16 v0, p11

    and-int/lit16 v1, v0, 0x100

    if-eqz v1, :cond_0

    .line 12
    new-instance v1, Lcom/ironsource/zg$d;

    invoke-direct {v1}, Lcom/ironsource/zg$d;-><init>()V

    move-object v11, v1

    goto :goto_0

    :cond_0
    move-object/from16 v11, p9

    :goto_0
    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_1

    .line 13
    sget-object v0, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    invoke-virtual {v0}, Lcom/ironsource/h8;->e()Ljava/util/concurrent/ThreadPoolExecutor;

    move-result-object v0

    move-object v12, v0

    :goto_1
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    goto :goto_2

    :cond_1
    move-object/from16 v12, p10

    goto :goto_1

    .line 14
    :goto_2
    invoke-direct/range {v2 .. v12}, Lcom/ironsource/r3;-><init>(LZl;LJ5;Lcom/ironsource/G2;Lcom/ironsource/Vb;Lcom/ironsource/Pc;Lcom/ironsource/z1;Lcom/ironsource/U;Lcom/ironsource/Y2;Lcom/ironsource/zg$c;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method private final a(Landroid/os/Bundle;)V
    .locals 6

    if-nez p1, :cond_0

    goto :goto_1

    .line 1
    :cond_0
    sget-object v0, Lcom/ironsource/g6;->a:Lcom/ironsource/g6;

    invoke-virtual {v0, p1}, Lcom/ironsource/g6;->a(Landroid/os/Bundle;)Ljava/util/Map;

    move-result-object p1

    .line 2
    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 3
    invoke-interface {p1, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    .line 4
    sget-object v3, Lcom/ironsource/s1$c;->a:Lcom/ironsource/s1$c$a;

    new-instance v4, Lcom/ironsource/v1$l;

    const-string v5, "="

    .line 5
    invoke-static {v1, v5, v2}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-direct {v4, v1}, Lcom/ironsource/v1$l;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v4}, Lcom/ironsource/s1$c$a;->a(Lcom/ironsource/v1$l;)Lcom/ironsource/s1;

    move-result-object v1

    .line 7
    iget-object v2, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    invoke-interface {v1, v2}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method private static final a(Lcom/ironsource/r3;Lcom/ironsource/da;Lcom/ironsource/w8;)V
    .locals 3

    .line 14
    iget-boolean v0, p0, Lcom/ironsource/r3;->n:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 15
    iput-boolean v0, p0, Lcom/ironsource/r3;->n:Z

    .line 16
    iget-object v0, p0, Lcom/ironsource/r3;->l:Lcom/ironsource/zg;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lcom/ironsource/zg;->cancel()V

    .line 17
    :cond_1
    new-instance v0, Lcom/ironsource/v1$f;

    iget-object v1, p0, Lcom/ironsource/r3;->k:Lcom/ironsource/w5;

    if-eqz v1, :cond_3

    invoke-static {v1}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Lcom/ironsource/v1$f;-><init>(J)V

    .line 18
    sget-object v1, Lcom/ironsource/s1$c;->a:Lcom/ironsource/s1$c$a;

    invoke-virtual {v1, v0}, Lcom/ironsource/s1$c$a;->a(Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    .line 19
    iget-object v0, p0, Lcom/ironsource/r3;->m:Lcom/ironsource/o2;

    if-eqz v0, :cond_2

    const-string v1, "onBannerLoadSuccess"

    invoke-virtual {v0, v1}, Lcom/ironsource/o2;->c(Ljava/lang/String;)V

    .line 20
    :cond_2
    iget-object v0, p0, Lcom/ironsource/r3;->h:Lcom/ironsource/Y2;

    iget-object v1, p0, Lcom/ironsource/r3;->m:Lcom/ironsource/o2;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v0, p1, p2, v1}, Lcom/ironsource/Y2;->a(Lcom/ironsource/da;Lcom/ironsource/w8;Lcom/ironsource/o2;)Lcom/unity3d/ironsourceads/banner/BannerAdView;

    move-result-object p1

    .line 21
    iget-object p0, p0, Lcom/ironsource/r3;->g:Lcom/ironsource/U;

    invoke-interface {p0, p1}, Lcom/ironsource/U;->a(Ljava/lang/Object;)V

    return-void

    .line 22
    :cond_3
    const-string p0, "taskStartedTime"

    invoke-static {p0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method private static final a(Lcom/ironsource/r3;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 6

    .line 25
    iget-boolean v0, p0, Lcom/ironsource/r3;->n:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const/4 v0, 0x1

    .line 26
    iput-boolean v0, p0, Lcom/ironsource/r3;->n:Z

    .line 27
    iget-object v0, p0, Lcom/ironsource/r3;->l:Lcom/ironsource/zg;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Lcom/ironsource/zg;->cancel()V

    .line 28
    :cond_1
    sget-object v0, Lcom/ironsource/s1$c;->a:Lcom/ironsource/s1$c$a;

    .line 29
    new-instance v1, Lcom/ironsource/v1$j;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorCode()I

    move-result v2

    invoke-direct {v1, v2}, Lcom/ironsource/v1$j;-><init>(I)V

    .line 30
    new-instance v2, Lcom/ironsource/v1$k;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/ironsource/v1$k;-><init>(Ljava/lang/String;)V

    .line 31
    new-instance v3, Lcom/ironsource/v1$f;

    .line 32
    iget-object v4, p0, Lcom/ironsource/r3;->k:Lcom/ironsource/w5;

    if-eqz v4, :cond_3

    invoke-static {v4}, Lcom/ironsource/w5;->a(Lcom/ironsource/w5;)J

    move-result-wide v4

    .line 33
    invoke-direct {v3, v4, v5}, Lcom/ironsource/v1$f;-><init>(J)V

    .line 34
    invoke-virtual {v0, v1, v2, v3}, Lcom/ironsource/s1$c$a;->a(Lcom/ironsource/v1$j;Lcom/ironsource/v1$k;Lcom/ironsource/v1$f;)Lcom/ironsource/s1;

    move-result-object v0

    .line 35
    iget-object v1, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    .line 36
    iget-object v0, p0, Lcom/ironsource/r3;->m:Lcom/ironsource/o2;

    if-eqz v0, :cond_2

    const-string v1, "onBannerLoadFail"

    invoke-virtual {v0, v1}, Lcom/ironsource/o2;->a(Ljava/lang/String;)V

    .line 37
    :cond_2
    iget-object p0, p0, Lcom/ironsource/r3;->g:Lcom/ironsource/U;

    invoke-interface {p0, p1}, Lcom/ironsource/U;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    .line 38
    :cond_3
    const-string p0, "taskStartedTime"

    invoke-static {p0}, Lbz0;->d0(Ljava/lang/String;)V

    const/4 p0, 0x0

    throw p0
.end method

.method private final a(Ljava/lang/Exception;)V
    .locals 3

    .line 39
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/ironsource/mediationsdk/utils/ErrorBuilder;->buildLoadFailedError(Ljava/lang/String;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p1

    .line 40
    sget-object v0, Lcom/ironsource/s1$d;->a:Lcom/ironsource/s1$d$a;

    .line 41
    new-instance v1, Lcom/ironsource/v1$k;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/ironsource/v1$k;-><init>(Ljava/lang/String;)V

    .line 42
    invoke-virtual {v0, v1}, Lcom/ironsource/s1$d$a;->a(Lcom/ironsource/v1$k;)Lcom/ironsource/s1;

    move-result-object v0

    .line 43
    iget-object v1, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    .line 44
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->CALLBACK:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic b(Lcom/ironsource/r3;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/r3;->a(Lcom/ironsource/r3;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public static synthetic c(Lcom/ironsource/r3;Lcom/ironsource/da;Lcom/ironsource/w8;)V
    .locals 0

    invoke-static {p0, p1, p2}, Lcom/ironsource/r3;->a(Lcom/ironsource/r3;Lcom/ironsource/da;Lcom/ironsource/w8;)V

    return-void
.end method


# virtual methods
.method public final a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 3

    const-string v0, "error"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    :try_start_0
    iget-object v0, p0, Lcom/ironsource/r3;->j:Ljava/util/concurrent/Executor;

    new-instance v1, LFA2;

    const/16 v2, 0xa

    invoke-direct {v1, v2, p0, p1}, LFA2;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 24
    invoke-direct {p0, p1}, Lcom/ironsource/r3;->a(Ljava/lang/Exception;)V

    return-void
.end method

.method public onBannerLoadFail(Ljava/lang/String;)V
    .locals 1

    const-string v0, "description"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    invoke-virtual {v0, p1}, Lcom/ironsource/K5;->c(Ljava/lang/String;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/ironsource/r3;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public onBannerLoadSuccess(Lcom/ironsource/da;Lcom/ironsource/w8;)V
    .locals 3

    const-string v0, "adInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adContainer"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/ironsource/r3;->j:Ljava/util/concurrent/Executor;

    new-instance v1, LiA2;

    const/16 v2, 0xa

    invoke-direct {v1, p0, p1, p2, v2}, LiA2;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    invoke-direct {p0, p1}, Lcom/ironsource/r3;->a(Ljava/lang/Exception;)V

    return-void
.end method

.method public start()V
    .locals 8

    new-instance v0, Lcom/ironsource/w5;

    invoke-direct {v0}, Lcom/ironsource/w5;-><init>()V

    iput-object v0, p0, Lcom/ironsource/r3;->k:Lcom/ironsource/w5;

    iget-object v0, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    new-instance v1, Lcom/ironsource/v1$s;

    iget-object v2, p0, Lcom/ironsource/r3;->d:Lcom/ironsource/Vb;

    invoke-virtual {v2}, Lcom/ironsource/Vb;->f()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Lcom/ironsource/v1$s;-><init>(Ljava/lang/String;)V

    new-instance v2, Lcom/ironsource/v1$n;

    iget-object v3, p0, Lcom/ironsource/r3;->d:Lcom/ironsource/Vb;

    invoke-virtual {v3}, Lcom/ironsource/Vb;->g()Lcom/ironsource/J9;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/J9;->c()I

    move-result v3

    invoke-direct {v2, v3}, Lcom/ironsource/v1$n;-><init>(I)V

    new-instance v3, Lcom/ironsource/v1$c;

    iget-object v4, p0, Lcom/ironsource/r3;->b:LJ5;

    invoke-direct {v3, v4}, Lcom/ironsource/v1$c;-><init>(LJ5;)V

    new-instance v4, Lcom/ironsource/v1$b;

    iget-object v5, p0, Lcom/ironsource/r3;->a:LZl;

    iget-object v5, v5, LZl;->e:Ljava/lang/String;

    invoke-direct {v4, v5}, Lcom/ironsource/v1$b;-><init>(Ljava/lang/String;)V

    const/4 v5, 0x4

    new-array v5, v5, [Lcom/ironsource/w1;

    const/4 v6, 0x0

    aput-object v1, v5, v6

    const/4 v1, 0x1

    aput-object v2, v5, v1

    const/4 v2, 0x2

    aput-object v3, v5, v2

    const/4 v2, 0x3

    aput-object v4, v5, v2

    invoke-interface {v0, v5}, Lcom/ironsource/z1;->a([Lcom/ironsource/w1;)V

    sget-object v0, Lcom/ironsource/s1$c;->a:Lcom/ironsource/s1$c$a;

    invoke-virtual {v0}, Lcom/ironsource/s1$c$a;->a()Lcom/ironsource/s1;

    move-result-object v0

    iget-object v2, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    invoke-interface {v0, v2}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    iget-object v0, p0, Lcom/ironsource/r3;->a:LZl;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lcom/ironsource/r3;->a(Landroid/os/Bundle;)V

    iget-object v2, p0, Lcom/ironsource/r3;->d:Lcom/ironsource/Vb;

    invoke-virtual {v2}, Lcom/ironsource/Vb;->h()J

    move-result-wide v2

    iget-object v4, p0, Lcom/ironsource/r3;->i:Lcom/ironsource/zg$c;

    new-instance v5, Lcom/ironsource/zg$b;

    invoke-direct {v5}, Lcom/ironsource/zg$b;-><init>()V

    invoke-virtual {v5, v2, v3}, Lcom/ironsource/zg$b;->b(J)V

    invoke-interface {v4, v5}, Lcom/ironsource/zg$c;->a(Lcom/ironsource/zg$b;)Lcom/ironsource/zg;

    move-result-object v2

    iput-object v2, p0, Lcom/ironsource/r3;->l:Lcom/ironsource/zg;

    if-eqz v2, :cond_0

    new-instance v3, Lcom/ironsource/r3$a;

    invoke-direct {v3, p0}, Lcom/ironsource/r3$a;-><init>(Lcom/ironsource/r3;)V

    invoke-interface {v2, v3}, Lcom/ironsource/zg;->a(Lcom/ironsource/zg$a;)V

    :cond_0
    iget-object v2, p0, Lcom/ironsource/r3;->c:Lcom/ironsource/G2;

    invoke-interface {v2}, Lcom/ironsource/G2;->a()Ljava/lang/Object;

    move-result-object v2

    invoke-static {v2}, LjI1;->a(Ljava/lang/Object;)Ljava/lang/Throwable;

    move-result-object v3

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    check-cast v3, Lcom/ironsource/r8;

    invoke-virtual {v3}, Lcom/ironsource/r8;->a()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v2

    invoke-virtual {p0, v2}, Lcom/ironsource/r3;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    move-object v2, v0

    :goto_0
    check-cast v2, Lcom/ironsource/D2;

    if-nez v2, :cond_2

    return-void

    :cond_2
    iget-object v3, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    invoke-virtual {v2}, Lcom/ironsource/D2;->b()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_3

    new-instance v5, Lcom/ironsource/v1$d;

    invoke-direct {v5, v4}, Lcom/ironsource/v1$d;-><init>(Ljava/lang/String;)V

    new-array v4, v1, [Lcom/ironsource/w1;

    aput-object v5, v4, v6

    invoke-interface {v3, v4}, Lcom/ironsource/z1;->a([Lcom/ironsource/w1;)V

    :cond_3
    invoke-virtual {v2}, Lcom/ironsource/D2;->f()Lorg/json/JSONObject;

    move-result-object v4

    if-eqz v4, :cond_4

    new-instance v5, Lcom/ironsource/v1$m;

    invoke-direct {v5, v4}, Lcom/ironsource/v1$m;-><init>(Lorg/json/JSONObject;)V

    new-array v4, v1, [Lcom/ironsource/w1;

    aput-object v5, v4, v6

    invoke-interface {v3, v4}, Lcom/ironsource/z1;->a([Lcom/ironsource/w1;)V

    :cond_4
    invoke-virtual {v2}, Lcom/ironsource/D2;->a()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_5

    new-instance v5, Lcom/ironsource/v1$g;

    invoke-direct {v5, v4}, Lcom/ironsource/v1$g;-><init>(Ljava/lang/String;)V

    new-array v1, v1, [Lcom/ironsource/w1;

    aput-object v5, v1, v6

    invoke-interface {v3, v1}, Lcom/ironsource/z1;->a([Lcom/ironsource/w1;)V

    :cond_5
    iget-object v1, p0, Lcom/ironsource/r3;->d:Lcom/ironsource/Vb;

    invoke-virtual {v1}, Lcom/ironsource/Vb;->g()Lcom/ironsource/J9;

    move-result-object v1

    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/environment/ContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    new-instance v4, Lcom/ironsource/u8;

    iget-object v5, p0, Lcom/ironsource/r3;->b:LJ5;

    iget v5, v5, LJ5;->a:I

    invoke-static {v3, v5}, Lcom/ironsource/mediationsdk/AdapterUtils;->dpToPixels(Landroid/content/Context;I)I

    move-result v5

    iget-object v6, p0, Lcom/ironsource/r3;->b:LJ5;

    iget v6, v6, LJ5;->b:I

    invoke-static {v3, v6}, Lcom/ironsource/mediationsdk/AdapterUtils;->dpToPixels(Landroid/content/Context;I)I

    move-result v3

    iget-object v6, p0, Lcom/ironsource/r3;->b:LJ5;

    iget-object v6, v6, LJ5;->c:Ljava/lang/String;

    invoke-direct {v4, v5, v3, v6}, Lcom/ironsource/u8;-><init>(IILjava/lang/String;)V

    new-instance v3, Lcom/ironsource/fd;

    invoke-direct {v3}, Lcom/ironsource/fd;-><init>()V

    invoke-virtual {v3, p0}, Lcom/ironsource/fd;->a(Lcom/ironsource/V2;)V

    new-instance v5, Lcom/ironsource/Ic;

    invoke-direct {v5}, Lcom/ironsource/Ic;-><init>()V

    invoke-virtual {v5}, Lcom/ironsource/Ic;->a()Ljava/util/Map;

    move-result-object v5

    sget-object v6, Lcom/ironsource/g6;->a:Lcom/ironsource/g6;

    iget-object v7, p0, Lcom/ironsource/r3;->a:LZl;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v6, v0}, Lcom/ironsource/g6;->a(Landroid/os/Bundle;)Ljava/util/Map;

    move-result-object v0

    new-instance v6, Lcom/ironsource/ea;

    iget-object v7, p0, Lcom/ironsource/r3;->a:LZl;

    iget-object v7, v7, LZl;->d:Lcom/ironsource/Sc;

    invoke-interface {v7}, Lcom/ironsource/Zd;->value()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7, v3}, Lcom/ironsource/ea;-><init>(Ljava/lang/String;Lcom/ironsource/dd;)V

    sget-object v3, Lcom/ironsource/J9;->d:Lcom/ironsource/J9;

    invoke-virtual {v1, v3}, Lcom/ironsource/J9;->b(Lcom/ironsource/J9;)Z

    move-result v3

    invoke-virtual {v6, v3}, Lcom/ironsource/ea;->a(Z)Lcom/ironsource/ea;

    move-result-object v3

    invoke-virtual {v3, v4}, Lcom/ironsource/ea;->a(Lcom/ironsource/u8;)Lcom/ironsource/ea;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/r3;->d:Lcom/ironsource/Vb;

    invoke-virtual {v4}, Lcom/ironsource/Vb;->i()Z

    move-result v4

    invoke-virtual {v3, v4}, Lcom/ironsource/ea;->b(Z)Lcom/ironsource/ea;

    move-result-object v3

    iget-object v4, p0, Lcom/ironsource/r3;->a:LZl;

    iget-object v4, v4, LZl;->e:Ljava/lang/String;

    invoke-virtual {v3, v4}, Lcom/ironsource/ea;->a(Ljava/lang/String;)Lcom/ironsource/ea;

    move-result-object v3

    invoke-static {v5, v0}, LfW0;->n0(Ljava/util/Map;Ljava/util/Map;)Ljava/util/LinkedHashMap;

    move-result-object v0

    invoke-virtual {v3, v0}, Lcom/ironsource/ea;->a(Ljava/util/Map;)Lcom/ironsource/ea;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/ea;->a()Lcom/ironsource/da;

    move-result-object v0

    new-instance v3, Lcom/ironsource/Rc;

    iget-object v4, p0, Lcom/ironsource/r3;->d:Lcom/ironsource/Vb;

    invoke-virtual {v4}, Lcom/ironsource/Vb;->j()Z

    move-result v4

    invoke-direct {v3, v2, v4}, Lcom/ironsource/Rc;-><init>(Lcom/ironsource/D2;Z)V

    new-instance v4, Lcom/ironsource/I9;

    iget-object v5, p0, Lcom/ironsource/r3;->a:LZl;

    iget-object v5, v5, LZl;->a:Ljava/lang/String;

    invoke-virtual {v1}, Lcom/ironsource/J9;->c()I

    move-result v1

    invoke-virtual {v2}, Lcom/ironsource/D2;->a()Ljava/lang/String;

    move-result-object v6

    invoke-direct {v4, v5, v1, v6}, Lcom/ironsource/I9;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    new-instance v1, Lcom/ironsource/o2;

    new-instance v5, Lcom/ironsource/mediationsdk/d;

    invoke-direct {v5}, Lcom/ironsource/mediationsdk/d;-><init>()V

    invoke-virtual {v2}, Lcom/ironsource/D2;->c()Lcom/ironsource/x2;

    move-result-object v2

    invoke-direct {v1, v4, v5, v2}, Lcom/ironsource/o2;-><init>(Lcom/ironsource/I9;Lcom/ironsource/mediationsdk/d;Lcom/ironsource/x2;)V

    iput-object v1, p0, Lcom/ironsource/r3;->m:Lcom/ironsource/o2;

    sget-object v1, Lcom/ironsource/s1$d;->a:Lcom/ironsource/s1$d$a;

    invoke-virtual {v1}, Lcom/ironsource/s1$d$a;->c()Lcom/ironsource/s1$b;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/r3;->f:Lcom/ironsource/z1;

    invoke-virtual {v1, v2}, Lcom/ironsource/s1$b;->a(Lcom/ironsource/z1;)V

    iget-object v1, p0, Lcom/ironsource/r3;->e:Lcom/ironsource/Pc;

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v1, v0, v3}, Lcom/ironsource/Pc;->a(Lcom/ironsource/da;Lcom/ironsource/Rc;)V

    return-void
.end method
