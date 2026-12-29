.class public final Lcom/ironsource/P9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/s6;


# instance fields
.field private a:Lcom/ironsource/da;

.field private b:Lcom/ironsource/b0;

.field private c:Lcom/ironsource/p2;

.field private d:Lcom/ironsource/z1;

.field private e:Lcom/ironsource/Gc;

.field private f:Lcom/ironsource/yg;

.field private g:Lcom/ironsource/c9;

.field private h:Lcom/ironsource/c9$a;

.field private final i:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/P9;",
            ">;"
        }
    .end annotation
.end field

.field private j:LKy0;

.field private k:Lcom/ironsource/Q9;


# direct methods
.method public constructor <init>(Lcom/ironsource/da;Lcom/ironsource/b0;Lcom/ironsource/p2;Lcom/ironsource/z1;Lcom/ironsource/Gc;Lcom/ironsource/yg;Lcom/ironsource/c9;Lcom/ironsource/c9$a;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/ironsource/da;",
            "Lcom/ironsource/b0;",
            "Lcom/ironsource/p2;",
            "Lcom/ironsource/z1;",
            "Lcom/ironsource/Gc;",
            "Lcom/ironsource/yg;",
            "Lcom/ironsource/c9;",
            "Lcom/ironsource/c9$a;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Lcom/ironsource/P9;",
            ">;)V"
        }
    .end annotation

    const-string v0, "adInstance"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adNetworkShow"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "auctionDataReporter"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analytics"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkDestroyAPI"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "threadManager"

    invoke-static {p6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionDepthService"

    invoke-static {p7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sessionDepthServiceEditor"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "retainer"

    invoke-static {p9, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/P9;->a:Lcom/ironsource/da;

    .line 3
    iput-object p2, p0, Lcom/ironsource/P9;->b:Lcom/ironsource/b0;

    .line 4
    iput-object p3, p0, Lcom/ironsource/P9;->c:Lcom/ironsource/p2;

    .line 5
    iput-object p4, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    .line 6
    iput-object p5, p0, Lcom/ironsource/P9;->e:Lcom/ironsource/Gc;

    .line 7
    iput-object p6, p0, Lcom/ironsource/P9;->f:Lcom/ironsource/yg;

    .line 8
    iput-object p7, p0, Lcom/ironsource/P9;->g:Lcom/ironsource/c9;

    .line 9
    iput-object p8, p0, Lcom/ironsource/P9;->h:Lcom/ironsource/c9$a;

    .line 10
    iput-object p9, p0, Lcom/ironsource/P9;->i:Ljava/util/Map;

    .line 11
    new-instance p2, LKy0;

    invoke-virtual {p1}, Lcom/ironsource/da;->f()Ljava/lang/String;

    move-result-object p1

    const-string p3, "getInstanceId(...)"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p3, p0, Lcom/ironsource/P9;->a:Lcom/ironsource/da;

    invoke-virtual {p3}, Lcom/ironsource/da;->e()Ljava/lang/String;

    move-result-object p3

    const-string p4, "getId(...)"

    invoke-static {p3, p4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p2, p1, p3}, LKy0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    iput-object p2, p0, Lcom/ironsource/P9;->j:LKy0;

    .line 12
    new-instance p1, Lcom/ironsource/q6;

    invoke-direct {p1}, Lcom/ironsource/q6;-><init>()V

    .line 13
    iget-object p2, p0, Lcom/ironsource/P9;->a:Lcom/ironsource/da;

    invoke-virtual {p2, p1}, Lcom/ironsource/da;->a(Lcom/ironsource/dd;)V

    .line 14
    invoke-virtual {p1, p0}, Lcom/ironsource/q6;->a(Lcom/ironsource/s6;)V

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/da;Lcom/ironsource/b0;Lcom/ironsource/p2;Lcom/ironsource/z1;Lcom/ironsource/Gc;Lcom/ironsource/yg;Lcom/ironsource/c9;Lcom/ironsource/c9$a;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 12

    move/from16 v0, p10

    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_0

    .line 15
    new-instance v1, Lcom/ironsource/Hc;

    invoke-direct {v1}, Lcom/ironsource/Hc;-><init>()V

    move-object v7, v1

    goto :goto_0

    :cond_0
    move-object/from16 v7, p5

    :goto_0
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_1

    .line 16
    sget-object v1, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    move-object v8, v1

    goto :goto_1

    :cond_1
    move-object/from16 v8, p6

    :goto_1
    and-int/lit8 v1, v0, 0x40

    if-eqz v1, :cond_2

    .line 17
    sget-object v1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v1}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y7;->s()Lcom/ironsource/c9;

    move-result-object v1

    move-object v9, v1

    goto :goto_2

    :cond_2
    move-object/from16 v9, p7

    :goto_2
    and-int/lit16 v0, v0, 0x80

    if-eqz v0, :cond_3

    .line 18
    sget-object v0, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v0}, Lcom/ironsource/dc$a;->a()Lcom/ironsource/X7;

    move-result-object v0

    invoke-interface {v0}, Lcom/ironsource/X7;->i()Lcom/ironsource/c9$a;

    move-result-object v0

    move-object v10, v0

    :goto_3
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object/from16 v6, p4

    move-object/from16 v11, p9

    goto :goto_4

    :cond_3
    move-object/from16 v10, p8

    goto :goto_3

    .line 19
    :goto_4
    invoke-direct/range {v2 .. v11}, Lcom/ironsource/P9;-><init>(Lcom/ironsource/da;Lcom/ironsource/b0;Lcom/ironsource/p2;Lcom/ironsource/z1;Lcom/ironsource/Gc;Lcom/ironsource/yg;Lcom/ironsource/c9;Lcom/ironsource/c9$a;Ljava/util/Map;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/P9;)V
    .locals 2

    .line 22
    sget-object v0, Lcom/ironsource/s1$d;->a:Lcom/ironsource/s1$d$a;

    invoke-virtual {v0}, Lcom/ironsource/s1$d$a;->b()Lcom/ironsource/s1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    .line 23
    iget-object v0, p0, Lcom/ironsource/P9;->e:Lcom/ironsource/Gc;

    iget-object p0, p0, Lcom/ironsource/P9;->a:Lcom/ironsource/da;

    invoke-interface {v0, p0}, Lcom/ironsource/Gc;->a(Lcom/ironsource/da;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/P9;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    .line 20
    iget-object p0, p0, Lcom/ironsource/P9;->k:Lcom/ironsource/Q9;

    if-eqz p0, :cond_0

    invoke-interface {p0, p1}, Lcom/ironsource/Q9;->onAdInstanceDidFailedToShow(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    :cond_0
    return-void
.end method

.method private final a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 4

    .line 11
    iget-object v0, p0, Lcom/ironsource/P9;->i:Ljava/util/Map;

    iget-object v1, p0, Lcom/ironsource/P9;->j:LKy0;

    .line 12
    iget-object v1, v1, LKy0;->b:Ljava/lang/String;

    .line 13
    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    .line 15
    new-instance v1, Lcom/ironsource/v1$j;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorCode()I

    move-result v2

    invoke-direct {v1, v2}, Lcom/ironsource/v1$j;-><init>(I)V

    .line 16
    new-instance v2, Lcom/ironsource/v1$k;

    invoke-virtual {p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;->getErrorMessage()Ljava/lang/String;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/ironsource/v1$k;-><init>(Ljava/lang/String;)V

    .line 17
    invoke-virtual {v0, v1, v2}, Lcom/ironsource/s1$a$a;->a(Lcom/ironsource/v1$j;Lcom/ironsource/v1$k;)Lcom/ironsource/s1;

    move-result-object v0

    .line 18
    iget-object v1, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    .line 19
    iget-object v0, p0, Lcom/ironsource/P9;->f:Lcom/ironsource/yg;

    new-instance v1, Lc01;

    const/16 v2, 0xd

    invoke-direct {v1, v2, p0, p1}, Lc01;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method private static final b(Lcom/ironsource/P9;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/ironsource/P9;->k:Lcom/ironsource/Q9;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lcom/ironsource/Q9;->onAdInstanceDidClick()V

    :cond_0
    return-void
.end method

.method private static final c(Lcom/ironsource/P9;)V
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/ironsource/P9;->k:Lcom/ironsource/Q9;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lcom/ironsource/Q9;->onAdInstanceDidDismiss()V

    :cond_0
    return-void
.end method

.method private static final d(Lcom/ironsource/P9;)V
    .locals 0

    .line 3
    iget-object p0, p0, Lcom/ironsource/P9;->k:Lcom/ironsource/Q9;

    if-eqz p0, :cond_0

    invoke-interface {p0}, Lcom/ironsource/Q9;->onAdInstanceDidShow()V

    :cond_0
    return-void
.end method

.method public static synthetic e(Lcom/ironsource/P9;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/P9;->c(Lcom/ironsource/P9;)V

    return-void
.end method

.method public static synthetic f(Lcom/ironsource/P9;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/P9;->d(Lcom/ironsource/P9;)V

    return-void
.end method

.method public static synthetic g(Lcom/ironsource/P9;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/P9;->a(Lcom/ironsource/P9;)V

    return-void
.end method

.method public static synthetic h(Lcom/ironsource/P9;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/ironsource/P9;->a(Lcom/ironsource/P9;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public static synthetic i(Lcom/ironsource/P9;)V
    .locals 0

    invoke-static {p0}, Lcom/ironsource/P9;->b(Lcom/ironsource/P9;)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 6

    .line 21
    iget-object v0, p0, Lcom/ironsource/P9;->f:Lcom/ironsource/yg;

    new-instance v1, LNj1;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, LNj1;-><init>(Lcom/ironsource/P9;I)V

    const/4 v4, 0x2

    const/4 v5, 0x0

    const-wide/16 v2, 0x0

    invoke-static/range {v0 .. v5}, Lcom/ironsource/yg;->a(Lcom/ironsource/yg;Ljava/lang/Runnable;JILjava/lang/Object;)V

    return-void
.end method

.method public final a(LKy0;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/ironsource/P9;->j:LKy0;

    return-void
.end method

.method public final a(Landroid/app/Activity;)V
    .locals 2

    const-string v0, "activity"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/ironsource/P9;->i:Ljava/util/Map;

    iget-object v1, p0, Lcom/ironsource/P9;->j:LKy0;

    .line 4
    iget-object v1, v1, LKy0;->b:Ljava/lang/String;

    .line 5
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lcom/ironsource/P9;->b:Lcom/ironsource/b0;

    iget-object v1, p0, Lcom/ironsource/P9;->a:Lcom/ironsource/da;

    invoke-interface {v0, v1}, Lcom/ironsource/b0;->a(Lcom/ironsource/da;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 7
    sget-object p1, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    invoke-virtual {p1}, Lcom/ironsource/K5;->t()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ironsource/P9;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void

    .line 8
    :cond_0
    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    const/4 v1, 0x0

    new-array v1, v1, [Lcom/ironsource/w1;

    invoke-virtual {v0, v1}, Lcom/ironsource/s1$a$a;->d([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    .line 9
    iget-object v0, p0, Lcom/ironsource/P9;->b:Lcom/ironsource/b0;

    iget-object v1, p0, Lcom/ironsource/P9;->a:Lcom/ironsource/da;

    invoke-interface {v0, p1, v1}, Lcom/ironsource/b0;->a(Landroid/app/Activity;Lcom/ironsource/da;)V

    return-void
.end method

.method public final a(Lcom/ironsource/Q9;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/ironsource/P9;->k:Lcom/ironsource/Q9;

    return-void
.end method

.method public a(Ljava/lang/String;)V
    .locals 3

    .line 10
    sget-object v0, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    new-instance v1, Lcom/ironsource/mediationsdk/logger/IronSourceError;

    const/4 v2, 0x0

    invoke-direct {v1, v2, p1}, Lcom/ironsource/mediationsdk/logger/IronSourceError;-><init>(ILjava/lang/String;)V

    invoke-virtual {v0, v1}, Lcom/ironsource/K5;->c(Lcom/ironsource/mediationsdk/logger/IronSourceError;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/ironsource/P9;->a(Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-void
.end method

.method public final b()LKy0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/P9;->j:LKy0;

    return-object v0
.end method

.method public final c()Lcom/ironsource/Q9;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/P9;->k:Lcom/ironsource/Q9;

    return-object v0
.end method

.method public final d()Z
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/ironsource/P9;->b:Lcom/ironsource/b0;

    iget-object v1, p0, Lcom/ironsource/P9;->a:Lcom/ironsource/da;

    invoke-interface {v0, v1}, Lcom/ironsource/b0;->a(Lcom/ironsource/da;)Z

    move-result v0

    .line 2
    sget-object v1, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v1, v0}, Lcom/ironsource/s1$a$a;->a(Z)Lcom/ironsource/s1;

    move-result-object v1

    iget-object v2, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    invoke-interface {v1, v2}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    return v0
.end method

.method public final finalize()V
    .locals 0

    invoke-virtual {p0}, Lcom/ironsource/P9;->a()V

    return-void
.end method

.method public onAdInstanceDidBecomeVisible()V
    .locals 2

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    const/4 v1, 0x0

    new-array v1, v1, [Lcom/ironsource/w1;

    invoke-virtual {v0, v1}, Lcom/ironsource/s1$a$a;->f([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    return-void
.end method

.method public onAdInstanceDidClick()V
    .locals 3

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    invoke-virtual {v0}, Lcom/ironsource/s1$a$a;->a()Lcom/ironsource/s1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    iget-object v0, p0, Lcom/ironsource/P9;->f:Lcom/ironsource/yg;

    new-instance v1, LNj1;

    const/4 v2, 0x3

    invoke-direct {v1, p0, v2}, LNj1;-><init>(Lcom/ironsource/P9;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdInstanceDidDismiss()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/P9;->i:Ljava/util/Map;

    iget-object v1, p0, Lcom/ironsource/P9;->j:LKy0;

    iget-object v1, v1, LKy0;->b:Ljava/lang/String;

    invoke-interface {v0, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    sget-object v0, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    const/4 v1, 0x0

    new-array v1, v1, [Lcom/ironsource/w1;

    invoke-virtual {v0, v1}, Lcom/ironsource/s1$a$a;->a([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v1}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    iget-object v0, p0, Lcom/ironsource/P9;->f:Lcom/ironsource/yg;

    new-instance v1, LNj1;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, LNj1;-><init>(Lcom/ironsource/P9;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public onAdInstanceDidReward(Ljava/lang/String;I)V
    .locals 0

    return-void
.end method

.method public onAdInstanceDidShow()V
    .locals 5

    iget-object v0, p0, Lcom/ironsource/P9;->g:Lcom/ironsource/c9;

    sget-object v1, Lcom/ironsource/mediationsdk/IronSource$a;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-interface {v0, v1}, Lcom/ironsource/c9;->a(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result v0

    sget-object v2, Lcom/ironsource/s1$a;->a:Lcom/ironsource/s1$a$a;

    new-instance v3, Lcom/ironsource/v1$w;

    invoke-direct {v3, v0}, Lcom/ironsource/v1$w;-><init>(I)V

    const/4 v0, 0x1

    new-array v0, v0, [Lcom/ironsource/w1;

    const/4 v4, 0x0

    aput-object v3, v0, v4

    invoke-virtual {v2, v0}, Lcom/ironsource/s1$a$a;->b([Lcom/ironsource/w1;)Lcom/ironsource/s1;

    move-result-object v0

    iget-object v2, p0, Lcom/ironsource/P9;->d:Lcom/ironsource/z1;

    invoke-interface {v0, v2}, Lcom/ironsource/s1;->a(Lcom/ironsource/z1;)V

    iget-object v0, p0, Lcom/ironsource/P9;->h:Lcom/ironsource/c9$a;

    invoke-interface {v0, v1}, Lcom/ironsource/c9$a;->b(Lcom/ironsource/mediationsdk/IronSource$a;)V

    iget-object v0, p0, Lcom/ironsource/P9;->c:Lcom/ironsource/p2;

    const-string v1, "onAdInstanceDidShow"

    invoke-interface {v0, v1}, Lcom/ironsource/p2;->b(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/P9;->f:Lcom/ironsource/yg;

    new-instance v1, LNj1;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, LNj1;-><init>(Lcom/ironsource/P9;I)V

    invoke-interface {v0, v1}, Lcom/ironsource/yg;->a(Ljava/lang/Runnable;)V

    return-void
.end method
