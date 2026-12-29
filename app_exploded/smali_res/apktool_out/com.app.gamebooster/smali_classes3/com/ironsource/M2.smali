.class public Lcom/ironsource/M2;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation build Lcom/ironsource/Jb;
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/M2$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/ironsource/b1;

.field private final b:Lcom/ironsource/F0;

.field private final c:Lcom/ironsource/mediationsdk/e;

.field private final d:Lcom/ironsource/y2;


# direct methods
.method public constructor <init>(Lcom/ironsource/b1;Lcom/ironsource/F0;)V
    .locals 4

    const-string v0, "adTools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitData"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    iput-object p2, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    new-instance v0, Lcom/ironsource/mediationsdk/e;

    new-instance v1, Lcom/ironsource/mediationsdk/f;

    invoke-virtual {p2}, Lcom/ironsource/F0;->e()Lcom/ironsource/J2;

    move-result-object p2

    invoke-static {}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "getSessionId(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, p2, v2}, Lcom/ironsource/mediationsdk/f;-><init>(Lcom/ironsource/J2;Ljava/lang/String;)V

    invoke-direct {v0, v1}, Lcom/ironsource/mediationsdk/e;-><init>(Lcom/ironsource/mediationsdk/f;)V

    iput-object v0, p0, Lcom/ironsource/M2;->c:Lcom/ironsource/mediationsdk/e;

    new-instance p2, Lcom/ironsource/y2;

    invoke-direct {p2, p1, v0}, Lcom/ironsource/y2;-><init>(Lcom/ironsource/b1;Lcom/ironsource/mediationsdk/e;)V

    iput-object p2, p0, Lcom/ironsource/M2;->d:Lcom/ironsource/y2;

    return-void
.end method

.method private final a(Lcom/ironsource/i2;ILcom/ironsource/r0;)Lcom/ironsource/mediationsdk/h;
    .locals 2

    .line 11
    new-instance v0, Lcom/ironsource/mediationsdk/h;

    iget-object v1, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/ironsource/mediationsdk/h;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;)V

    .line 12
    invoke-static {}, Lcom/ironsource/mediationsdk/utils/IronSourceUtils;->g()Z

    move-result v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/h;->b(Z)V

    .line 13
    invoke-virtual {p1}, Lcom/ironsource/i2;->d()Lcom/ironsource/z2;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/z2;->a()Ljava/util/Map;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/h;->a(Ljava/util/Map;)V

    .line 14
    invoke-virtual {p1}, Lcom/ironsource/i2;->d()Lcom/ironsource/z2;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/z2;->b()Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/h;->a(Ljava/util/List;)V

    .line 15
    iget-object v1, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    invoke-virtual {v1}, Lcom/ironsource/b1;->h()Lcom/ironsource/Y0;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/h;->a(Lcom/ironsource/s2;)V

    .line 16
    invoke-virtual {v0, p2}, Lcom/ironsource/mediationsdk/h;->a(I)V

    .line 17
    iget-object p2, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    invoke-virtual {p2}, Lcom/ironsource/b1;->k()Lcom/ironsource/ua;

    move-result-object p2

    invoke-virtual {v0, p2}, Lcom/ironsource/mediationsdk/h;->a(Lcom/ironsource/ua;)V

    .line 18
    iget-object p2, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {p2}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/g0;->g()Lcom/ironsource/kg;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p2}, Lcom/ironsource/kg;->c()Z

    move-result p2

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    .line 19
    :goto_0
    invoke-virtual {v0, p2}, Lcom/ironsource/mediationsdk/h;->e(Z)V

    .line 20
    iget-object p2, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {p2}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/g0;->d()Ljava/lang/Double;

    move-result-object p2

    invoke-virtual {v0, p2}, Lcom/ironsource/mediationsdk/h;->a(Ljava/lang/Double;)V

    .line 21
    invoke-virtual {p1}, Lcom/ironsource/i2;->d()Lcom/ironsource/z2;

    move-result-object p2

    invoke-virtual {p2}, Lcom/ironsource/z2;->c()Lcom/ironsource/x6;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Lcom/ironsource/A;->p()Ljava/lang/String;

    move-result-object p2

    goto :goto_1

    :cond_1
    const/4 p2, 0x0

    .line 22
    :goto_1
    invoke-virtual {v0, p2}, Lcom/ironsource/mediationsdk/h;->e(Ljava/lang/String;)V

    .line 23
    invoke-virtual {p1}, Lcom/ironsource/i2;->f()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/h;->c(Ljava/lang/String;)V

    .line 24
    invoke-virtual {v0, p3}, Lcom/ironsource/mediationsdk/h;->a(Lcom/ironsource/r0;)V

    .line 25
    iget-object p1, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    invoke-virtual {p1}, Lcom/ironsource/b1;->i()Lcom/ironsource/B2;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-interface {p1, v0}, Lcom/ironsource/B2;->a(Lcom/ironsource/mediationsdk/h;)V

    :cond_2
    return-object v0
.end method

.method private final a()Ljava/lang/String;
    .locals 3

    .line 27
    iget-object v0, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, v1, v1, v2, v1}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private final a(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 26
    iget-object v0, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-static {v0, p1, v1, v2, v1}, Lcom/ironsource/x0;->a(Lcom/ironsource/x0;Ljava/lang/String;Ljava/lang/String;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public static synthetic a(Lcom/ironsource/M2;Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;ILjava/lang/Object;)V
    .locals 1

    if-nez p5, :cond_2

    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p2, v0

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    move-object p3, v0

    .line 2
    :cond_1
    invoke-virtual {p0, p1, p2, p3}, Lcom/ironsource/M2;->a(Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;)V

    return-void

    :cond_2
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    const-string p1, "Super calls with default arguments not supported in this target, function: startAuction"

    invoke-direct {p0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final synthetic a(Lcom/ironsource/M2;Lcom/ironsource/i2;Lcom/ironsource/N2;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ironsource/M2;->b(Lcom/ironsource/i2;Lcom/ironsource/N2;)V

    return-void
.end method

.method private final a(Lcom/ironsource/i2;Lcom/ironsource/N2;)V
    .locals 1

    .line 7
    invoke-virtual {p1}, Lcom/ironsource/i2;->g()Z

    move-result v0

    if-nez v0, :cond_0

    .line 8
    invoke-direct {p0, p1, p2}, Lcom/ironsource/M2;->b(Lcom/ironsource/i2;Lcom/ironsource/N2;)V

    return-void

    .line 9
    :cond_0
    new-instance v0, Lcom/ironsource/M2$b;

    invoke-direct {v0, p0, p2}, Lcom/ironsource/M2$b;-><init>(Lcom/ironsource/M2;Lcom/ironsource/N2;)V

    .line 10
    invoke-virtual {p1, v0}, Lcom/ironsource/i2;->a(Lcom/ironsource/i2$d;)V

    return-void
.end method

.method private final b(Lcom/ironsource/i2;Lcom/ironsource/N2;)V
    .locals 4

    .line 2
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 3
    invoke-virtual {p1}, Lcom/ironsource/i2;->d()Lcom/ironsource/z2;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/z2;->d()Ljava/lang/StringBuilder;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "auction waterfallString = "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/ironsource/M2;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 4
    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 5
    invoke-virtual {p1}, Lcom/ironsource/i2;->h()Z

    move-result v1

    if-nez v1, :cond_0

    .line 6
    const-string p1, "auction failed - no candidates"

    invoke-direct {p0, p1}, Lcom/ironsource/M2;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    invoke-virtual {p1}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/P5;->b()Lcom/ironsource/j2;

    move-result-object p1

    const/16 v0, 0x3ed

    const-string v1, "No candidates available for auctioning"

    invoke-virtual {p1, v0, v1}, Lcom/ironsource/j2;->a(ILjava/lang/String;)V

    .line 8
    iget-object p1, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {p1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object p1

    invoke-static {p1}, Lcom/ironsource/I0;->e(Lcom/ironsource/mediationsdk/IronSource$a;)I

    move-result p1

    .line 9
    const-string v0, "no available ad to load"

    invoke-interface {p2, p1, v0}, Lcom/ironsource/N2;->a(ILjava/lang/String;)V

    return-void

    .line 10
    :cond_0
    iget-object v0, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->b()Lcom/ironsource/j2;

    move-result-object v0

    .line 11
    invoke-virtual {p1}, Lcom/ironsource/i2;->d()Lcom/ironsource/z2;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/z2;->d()Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 12
    invoke-virtual {v0, v1}, Lcom/ironsource/j2;->b(Ljava/lang/String;)V

    .line 13
    iget-object v0, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->g()I

    move-result v0

    .line 14
    invoke-virtual {p1}, Lcom/ironsource/i2;->d()Lcom/ironsource/z2;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/z2;->c()Lcom/ironsource/x6;

    move-result-object v1

    .line 15
    new-instance v2, Lcom/ironsource/M2$c;

    invoke-direct {v2, p2, p1, v1}, Lcom/ironsource/M2$c;-><init>(Lcom/ironsource/N2;Lcom/ironsource/i2;Lcom/ironsource/x6;)V

    .line 16
    invoke-direct {p0}, Lcom/ironsource/M2;->f()Lcom/ironsource/r0;

    move-result-object p2

    .line 17
    iget-object v1, p0, Lcom/ironsource/M2;->c:Lcom/ironsource/mediationsdk/e;

    .line 18
    invoke-static {}, Lcom/ironsource/environment/ContextProvider;->getInstance()Lcom/ironsource/environment/ContextProvider;

    move-result-object v3

    invoke-virtual {v3}, Lcom/ironsource/environment/ContextProvider;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    .line 19
    invoke-direct {p0, p1, v0, p2}, Lcom/ironsource/M2;->a(Lcom/ironsource/i2;ILcom/ironsource/r0;)Lcom/ironsource/mediationsdk/h;

    move-result-object p1

    .line 20
    invoke-virtual {v1, v3, p1, v2}, Lcom/ironsource/mediationsdk/e;->a(Landroid/content/Context;Lcom/ironsource/mediationsdk/h;Lcom/ironsource/k2;)V

    if-eqz p2, :cond_1

    .line 21
    sget-object p1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {p1}, Lcom/ironsource/dc$a;->a()Lcom/ironsource/X7;

    move-result-object p1

    invoke-interface {p1}, Lcom/ironsource/X7;->y()Lcom/ironsource/y7$a;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1, p2}, Lcom/ironsource/y7$a;->a(Lcom/ironsource/r0;)V

    :cond_1
    return-void
.end method

.method private final c()Lcom/ironsource/Td;
    .locals 2

    iget-object v0, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/g0;->e()LmN0;

    move-result-object v0

    sget-object v1, Lcom/ironsource/M2$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    return-object v0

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

.method private final d()Lcom/ironsource/x6;
    .locals 2

    invoke-direct {p0}, Lcom/ironsource/M2;->c()Lcom/ironsource/Td;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Lcom/ironsource/Td;->a(Ljava/lang/String;)Lcom/ironsource/x6;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method private final e()Lcom/ironsource/o0;
    .locals 3

    iget-object v0, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {v0}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/g0;->e()LmN0;

    move-result-object v2

    invoke-virtual {v0}, Lcom/ironsource/g0;->c()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lcom/ironsource/x0;->b(LmN0;Ljava/lang/String;)Lcom/ironsource/K6$a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/K6$a;->b()Lcom/ironsource/K6$c;

    move-result-object v0

    sget-object v1, Lcom/ironsource/o0;->b:Lcom/ironsource/o0$a;

    iget-object v2, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {v2}, Lcom/ironsource/F0;->v()Z

    move-result v2

    invoke-virtual {v1, v2, v0}, Lcom/ironsource/o0$a;->a(ZLcom/ironsource/K6$c;)Lcom/ironsource/o0;

    move-result-object v0

    return-object v0
.end method

.method private final f()Lcom/ironsource/r0;
    .locals 22

    move-object/from16 v0, p0

    iget-object v1, v0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v1

    sget-object v2, Lcom/ironsource/M2$a;->b:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v1, v2, :cond_0

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v2, v0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {v2}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/g0;->a()Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "ad signals not sent for "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Lcom/ironsource/M2;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-object v3

    :cond_0
    sget-object v1, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {v1}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object v1

    invoke-interface {v1}, Lcom/ironsource/Y7;->B()Lcom/ironsource/y7;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-interface {v1}, Lcom/ironsource/y7;->b()Lcom/ironsource/r0;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-direct {v0}, Lcom/ironsource/M2;->e()Lcom/ironsource/o0;

    move-result-object v19

    const/16 v20, 0x7ff

    const/16 v21, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const-wide/16 v8, 0x0

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    invoke-static/range {v4 .. v21}, Lcom/ironsource/r0;->a(Lcom/ironsource/r0;JLjava/lang/Long;JJZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/ironsource/o0;ILjava/lang/Object;)Lcom/ironsource/r0;

    move-result-object v1

    return-object v1

    :cond_1
    return-object v3
.end method


# virtual methods
.method public a(Lcom/ironsource/N2;Ljava/lang/String;Lcom/ironsource/x6;)V
    .locals 3

    const-string v0, "completionListener"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-direct {p0}, Lcom/ironsource/M2;->a()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    invoke-virtual {v0}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/P5;->b()Lcom/ironsource/j2;

    move-result-object v0

    iget-object v1, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    invoke-virtual {v1}, Lcom/ironsource/F0;->b()Lcom/ironsource/g0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/g0;->d()Ljava/lang/Double;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/j2;->a(Ljava/lang/Double;)V

    .line 5
    new-instance v0, Lcom/ironsource/i2;

    iget-object v1, p0, Lcom/ironsource/M2;->a:Lcom/ironsource/b1;

    iget-object v2, p0, Lcom/ironsource/M2;->b:Lcom/ironsource/F0;

    if-nez p3, :cond_0

    invoke-direct {p0}, Lcom/ironsource/M2;->d()Lcom/ironsource/x6;

    move-result-object p3

    :cond_0
    invoke-direct {v0, v1, v2, p3, p2}, Lcom/ironsource/i2;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;Lcom/ironsource/x6;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, v0, p1}, Lcom/ironsource/M2;->a(Lcom/ironsource/i2;Lcom/ironsource/N2;)V

    return-void
.end method

.method public final b()Lcom/ironsource/y2;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/ironsource/M2;->d:Lcom/ironsource/y2;

    return-object v0
.end method
