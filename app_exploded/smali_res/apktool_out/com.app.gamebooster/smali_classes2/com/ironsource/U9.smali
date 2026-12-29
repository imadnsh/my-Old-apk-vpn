.class public final Lcom/ironsource/U9;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Xb;


# instance fields
.field private final a:LOy0;

.field private final b:LNy0;

.field private final c:Lcom/ironsource/m1;

.field private final d:Lcom/ironsource/y1;


# direct methods
.method public constructor <init>(LOy0;LNy0;Lcom/ironsource/m1;Lcom/ironsource/y1;)V
    .locals 1

    const-string v0, "adRequest"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "publisherListener"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adapterConfigProvider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsFactory"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/U9;->a:LOy0;

    .line 3
    iput-object p2, p0, Lcom/ironsource/U9;->b:LNy0;

    .line 4
    iput-object p3, p0, Lcom/ironsource/U9;->c:Lcom/ironsource/m1;

    .line 5
    iput-object p4, p0, Lcom/ironsource/U9;->d:Lcom/ironsource/y1;

    return-void
.end method

.method public synthetic constructor <init>(LOy0;LNy0;Lcom/ironsource/m1;Lcom/ironsource/y1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 6
    new-instance p4, Lcom/ironsource/x1;

    sget-object p5, Lcom/ironsource/mediationsdk/IronSource$a;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-direct {p4, p5}, Lcom/ironsource/x1;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;)V

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ironsource/U9;-><init>(LOy0;LNy0;Lcom/ironsource/m1;Lcom/ironsource/y1;)V

    return-void
.end method


# virtual methods
.method public a()Lcom/ironsource/Ub;
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/U9;->a:LOy0;

    iget-object v3, v0, LOy0;->a:Ljava/lang/String;

    invoke-static {}, Lcom/ironsource/sdk/utils/SDKUtils;->getSDKVersion()Ljava/lang/String;

    move-result-object v2

    const-string v0, "getSDKVersion(...)"

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, Lcom/ironsource/mediationsdk/IronSource$a;->c:Lcom/ironsource/mediationsdk/IronSource$a;

    new-instance v1, Lcom/ironsource/t1;

    const/16 v8, 0x38

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v9}, Lcom/ironsource/t1;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/mediationsdk/IronSource$a;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object v0, p0, Lcom/ironsource/U9;->d:Lcom/ironsource/y1;

    invoke-interface {v0, v1}, Lcom/ironsource/y1;->a(Lcom/ironsource/u1;)Lcom/ironsource/z1;

    move-result-object v8

    :try_start_0
    sget-object v0, Lcom/ironsource/Ec;->e:Lcom/ironsource/Ec$a;

    invoke-virtual {v0}, Lcom/ironsource/Ec$a;->a()Lcom/ironsource/Ec;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Ec;->c()Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    new-instance v1, Lcom/ironsource/Wb;

    iget-object v2, p0, Lcom/ironsource/U9;->a:LOy0;

    iget-object v3, v2, LOy0;->b:Ljava/lang/String;

    iget-object v2, v2, LOy0;->c:Lcom/ironsource/Sc;

    iget-object v4, p0, Lcom/ironsource/U9;->c:Lcom/ironsource/m1;

    invoke-direct {v1, v3, v2, v4, v0}, Lcom/ironsource/Wb;-><init>(Ljava/lang/String;Lcom/ironsource/Zd;Lcom/ironsource/m1;Z)V

    invoke-virtual {v1}, Lcom/ironsource/Wb;->b()Lcom/ironsource/Vb;

    move-result-object v4

    new-instance v0, Lcom/ironsource/S9;

    invoke-direct {v0, v4}, Lcom/ironsource/S9;-><init>(Lcom/ironsource/Vb;)V

    invoke-virtual {v0}, Lcom/ironsource/S9;->a()V

    new-instance v7, Lcom/ironsource/Qc;

    invoke-direct {v7}, Lcom/ironsource/Qc;-><init>()V

    new-instance v6, Lcom/ironsource/F2;

    iget-object v0, p0, Lcom/ironsource/U9;->a:LOy0;

    iget-object v1, v0, LOy0;->b:Ljava/lang/String;

    iget-object v0, v0, LOy0;->c:Lcom/ironsource/Sc;

    invoke-direct {v6, v1, v0}, Lcom/ironsource/F2;-><init>(Ljava/lang/String;Lcom/ironsource/Zd;)V

    iget-object v3, p0, Lcom/ironsource/U9;->a:LOy0;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v5, Lcom/ironsource/T9;

    sget-object v0, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    iget-object v1, p0, Lcom/ironsource/U9;->b:LNy0;

    invoke-direct {v5, v0, v1}, Lcom/ironsource/T9;-><init>(Lcom/ironsource/yg;LNy0;)V

    new-instance v9, Lcom/ironsource/N9;

    invoke-virtual {v0}, Lcom/ironsource/h8;->e()Ljava/util/concurrent/ThreadPoolExecutor;

    move-result-object v0

    invoke-direct {v9, v8, v0}, Lcom/ironsource/N9;-><init>(Lcom/ironsource/z1;Ljava/util/concurrent/Executor;)V

    new-instance v2, Lcom/ironsource/R9;

    const/16 v12, 0x180

    const/4 v13, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v2 .. v13}, Lcom/ironsource/R9;-><init>(LOy0;Lcom/ironsource/Vb;Lcom/ironsource/U;Lcom/ironsource/G2;Lcom/ironsource/Pc;Lcom/ironsource/z1;Lcom/ironsource/d0;Lcom/ironsource/zg$c;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v2

    :catch_0
    move-exception v0

    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    instance-of v1, v0, Lcom/ironsource/Me;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/ironsource/Me;

    invoke-virtual {v0}, Lcom/ironsource/Me;->a()Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    goto :goto_0

    :cond_0
    sget-object v1, Lcom/ironsource/K5;->a:Lcom/ironsource/K5;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    const-string v0, "unknown error"

    :cond_1
    invoke-virtual {v1, v0}, Lcom/ironsource/K5;->b(Ljava/lang/String;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    :goto_0
    iget-object v1, p0, Lcom/ironsource/U9;->a:LOy0;

    new-instance v2, Lcom/ironsource/T9;

    sget-object v3, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    iget-object v4, p0, Lcom/ironsource/U9;->b:LNy0;

    invoke-direct {v2, v3, v4}, Lcom/ironsource/T9;-><init>(Lcom/ironsource/yg;LNy0;)V

    new-instance v3, Lcom/ironsource/L5;

    invoke-direct {v3, v1, v2, v8, v0}, Lcom/ironsource/L5;-><init>(LOy0;Lcom/ironsource/T9;Lcom/ironsource/z1;Lcom/ironsource/mediationsdk/logger/IronSourceError;)V

    return-object v3
.end method
