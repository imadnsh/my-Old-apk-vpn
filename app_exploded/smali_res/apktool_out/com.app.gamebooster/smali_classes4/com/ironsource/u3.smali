.class public final Lcom/ironsource/u3;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Xb;


# instance fields
.field private final a:LZl;

.field private final b:LYl;

.field private final c:Lcom/ironsource/m1;

.field private final d:Lcom/ironsource/y1;


# direct methods
.method public constructor <init>(LZl;LYl;Lcom/ironsource/m1;Lcom/ironsource/y1;)V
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
    iput-object p1, p0, Lcom/ironsource/u3;->a:LZl;

    .line 3
    iput-object p2, p0, Lcom/ironsource/u3;->b:LYl;

    .line 4
    iput-object p3, p0, Lcom/ironsource/u3;->c:Lcom/ironsource/m1;

    .line 5
    iput-object p4, p0, Lcom/ironsource/u3;->d:Lcom/ironsource/y1;

    return-void
.end method

.method public synthetic constructor <init>(LZl;LYl;Lcom/ironsource/m1;Lcom/ironsource/y1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_0

    .line 6
    new-instance p4, Lcom/ironsource/x1;

    sget-object p5, Lcom/ironsource/mediationsdk/IronSource$a;->d:Lcom/ironsource/mediationsdk/IronSource$a;

    invoke-direct {p4, p5}, Lcom/ironsource/x1;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;)V

    .line 7
    :cond_0
    invoke-direct {p0, p1, p2, p3, p4}, Lcom/ironsource/u3;-><init>(LZl;LYl;Lcom/ironsource/m1;Lcom/ironsource/y1;)V

    return-void
.end method


# virtual methods
.method public a()Lcom/ironsource/Ub;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    iget-object v0, p0, Lcom/ironsource/u3;->a:LZl;

    iget-object v3, v0, LZl;->a:Ljava/lang/String;

    invoke-static {}, Lcom/ironsource/sdk/utils/SDKUtils;->getSDKVersion()Ljava/lang/String;

    move-result-object v2

    const-string v0, "getSDKVersion(...)"

    invoke-static {v2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v4, Lcom/ironsource/mediationsdk/IronSource$a;->d:Lcom/ironsource/mediationsdk/IronSource$a;

    new-instance v1, Lcom/ironsource/t1;

    const/16 v8, 0x38

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-direct/range {v1 .. v9}, Lcom/ironsource/t1;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/ironsource/mediationsdk/IronSource$a;ZZZILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iget-object v0, p0, Lcom/ironsource/u3;->d:Lcom/ironsource/y1;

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

    iget-object v2, p0, Lcom/ironsource/u3;->a:LZl;

    iget-object v3, v2, LZl;->b:Ljava/lang/String;

    iget-object v2, v2, LZl;->d:Lcom/ironsource/Sc;

    iget-object v4, p0, Lcom/ironsource/u3;->c:Lcom/ironsource/m1;

    invoke-direct {v1, v3, v2, v4, v0}, Lcom/ironsource/Wb;-><init>(Ljava/lang/String;Lcom/ironsource/Zd;Lcom/ironsource/m1;Z)V

    invoke-virtual {v1}, Lcom/ironsource/Wb;->b()Lcom/ironsource/Vb;

    move-result-object v6

    new-instance v0, Lcom/ironsource/s3;

    iget-object v1, p0, Lcom/ironsource/u3;->a:LZl;

    iget-object v1, v1, LZl;->c:LJ5;

    invoke-direct {v0, v6, v1}, Lcom/ironsource/s3;-><init>(Lcom/ironsource/Vb;LJ5;)V

    invoke-virtual {v0}, Lcom/ironsource/s3;->a()V

    new-instance v7, Lcom/ironsource/Qc;

    invoke-direct {v7}, Lcom/ironsource/Qc;-><init>()V

    new-instance v5, Lcom/ironsource/F2;

    iget-object v0, p0, Lcom/ironsource/u3;->a:LZl;

    iget-object v1, v0, LZl;->b:Ljava/lang/String;

    iget-object v0, v0, LZl;->d:Lcom/ironsource/Sc;

    invoke-direct {v5, v1, v0}, Lcom/ironsource/F2;-><init>(Ljava/lang/String;Lcom/ironsource/Zd;)V

    new-instance v2, Lcom/ironsource/r3;

    iget-object v3, p0, Lcom/ironsource/u3;->a:LZl;

    iget-object v4, v3, LZl;->c:LJ5;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v9, Lcom/ironsource/t3;

    sget-object v0, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    iget-object v1, p0, Lcom/ironsource/u3;->b:LYl;

    invoke-direct {v9, v0, v1}, Lcom/ironsource/t3;-><init>(Lcom/ironsource/yg;LYl;)V

    new-instance v10, Lcom/ironsource/Z2;

    invoke-virtual {v0}, Lcom/ironsource/h8;->e()Ljava/util/concurrent/ThreadPoolExecutor;

    move-result-object v0

    invoke-direct {v10, v8, v0}, Lcom/ironsource/Z2;-><init>(Lcom/ironsource/z1;Ljava/util/concurrent/Executor;)V

    const/16 v13, 0x300

    const/4 v14, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-direct/range {v2 .. v14}, Lcom/ironsource/r3;-><init>(LZl;LJ5;Lcom/ironsource/G2;Lcom/ironsource/Vb;Lcom/ironsource/Pc;Lcom/ironsource/z1;Lcom/ironsource/U;Lcom/ironsource/Y2;Lcom/ironsource/zg$c;Ljava/util/concurrent/Executor;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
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

    const-string v0, "Unknown error"

    :cond_1
    invoke-virtual {v1, v0}, Lcom/ironsource/K5;->a(Ljava/lang/String;)Lcom/ironsource/mediationsdk/logger/IronSourceError;

    move-result-object v0

    :goto_0
    new-instance v1, Lcom/ironsource/J5;

    new-instance v2, Lcom/ironsource/t3;

    sget-object v3, Lcom/ironsource/h8;->a:Lcom/ironsource/h8;

    iget-object v4, p0, Lcom/ironsource/u3;->b:LYl;

    invoke-direct {v2, v3, v4}, Lcom/ironsource/t3;-><init>(Lcom/ironsource/yg;LYl;)V

    invoke-direct {v1, v0, v2, v8}, Lcom/ironsource/J5;-><init>(Lcom/ironsource/mediationsdk/logger/IronSourceError;Lcom/ironsource/t3;Lcom/ironsource/z1;)V

    return-object v1
.end method
