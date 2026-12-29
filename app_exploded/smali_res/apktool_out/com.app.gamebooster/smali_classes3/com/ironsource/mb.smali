.class public final Lcom/ironsource/mb;
.super Lcom/ironsource/He;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/mb$a;
    }
.end annotation


# direct methods
.method public constructor <init>(Lcom/ironsource/He;)V
    .locals 1

    const-string v0, "sdkConfig"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1}, Lcom/ironsource/He;-><init>(Lcom/ironsource/He;)V

    return-void
.end method

.method private final a(LmN0;Ljava/lang/String;)Lcom/ironsource/K6$c;
    .locals 3

    .line 19
    sget-object v0, LmN0;->d:LmN0;

    if-ne p1, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 20
    :goto_0
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/e4;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/t;

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    .line 21
    invoke-virtual {p1}, Lcom/ironsource/t;->a()Ljava/util/Map;

    move-result-object v2

    if-eqz v2, :cond_1

    invoke-interface {v2, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ironsource/t$b;

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Lcom/ironsource/t$b;->g()Lcom/ironsource/Xd;

    move-result-object p2

    if-eqz p2, :cond_1

    invoke-virtual {p2}, Lcom/ironsource/Xd;->a()Lcom/ironsource/K6$c;

    move-result-object p2

    goto :goto_1

    :cond_1
    move-object p2, v1

    :goto_1
    if-eqz p1, :cond_2

    .line 22
    invoke-virtual {p1}, Lcom/ironsource/t;->b()Lcom/ironsource/t$b;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/ironsource/t$b;->g()Lcom/ironsource/Xd;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lcom/ironsource/Xd;->a()Lcom/ironsource/K6$c;

    move-result-object v1

    :cond_2
    if-nez p2, :cond_3

    move-object p2, v1

    :cond_3
    if-eqz p2, :cond_4

    return-object p2

    :cond_4
    if-eqz v0, :cond_5

    .line 23
    sget-object p1, Lcom/ironsource/K6$c;->c:Lcom/ironsource/K6$c;

    return-object p1

    .line 24
    :cond_5
    sget-object p1, Lcom/ironsource/K6$c;->b:Lcom/ironsource/K6$c;

    return-object p1
.end method


# virtual methods
.method public final a(Lcom/ironsource/Kb;)Lcom/ironsource/D0;
    .locals 2

    const-string v0, "tools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 16
    new-instance v0, Lcom/ironsource/D0;

    .line 17
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/e4;->a()Ljava/util/Map;

    move-result-object v1

    .line 18
    invoke-direct {v0, p1, v1}, Lcom/ironsource/D0;-><init>(Lcom/ironsource/Kb;Ljava/util/Map;)V

    return-object v0
.end method

.method public final a(Ljava/lang/String;)Lcom/ironsource/lb$a;
    .locals 9

    const-string v0, "adUnitId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->c()Lcom/ironsource/k3;

    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/ironsource/k3;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/k3$a;

    if-eqz p1, :cond_0

    .line 9
    invoke-virtual {p1}, Lcom/ironsource/k3$a;->c()I

    move-result v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lcom/ironsource/k3;->b()Lcom/ironsource/k3$a;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/k3$a;->c()I

    move-result v1

    :goto_0
    if-eqz p1, :cond_1

    .line 10
    invoke-virtual {p1}, Lcom/ironsource/k3$a;->e()Z

    move-result v2

    :goto_1
    move v4, v2

    goto :goto_2

    :cond_1
    invoke-virtual {v0}, Lcom/ironsource/k3;->b()Lcom/ironsource/k3$a;

    move-result-object v2

    invoke-virtual {v2}, Lcom/ironsource/k3$a;->e()Z

    move-result v2

    goto :goto_1

    :goto_2
    if-eqz p1, :cond_2

    .line 11
    invoke-virtual {p1}, Lcom/ironsource/k3$a;->d()J

    move-result-wide v2

    :goto_3
    move-wide v7, v2

    goto :goto_4

    .line 12
    :cond_2
    invoke-virtual {v0}, Lcom/ironsource/k3;->b()Lcom/ironsource/k3$a;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/k3$a;->d()J

    move-result-wide v2

    goto :goto_3

    .line 13
    :goto_4
    new-instance v3, Lcom/ironsource/lb$a;

    int-to-long v5, v1

    invoke-direct/range {v3 .. v8}, Lcom/ironsource/lb$a;-><init>(ZJJ)V

    return-object v3
.end method

.method public final a(LmN0;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LmN0;",
            ")",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->d()Lcom/ironsource/ae;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/ae;->a()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/ae$a;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lcom/ironsource/ae$a;->a()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    return-object p1

    .line 15
    :cond_0
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final a(Ljava/lang/String;LmN0;)Z
    .locals 1

    const-string v0, "adUnitId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adFormat"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/ironsource/Re;->d()Lcom/ironsource/ae;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/ironsource/ae;->a()Ljava/util/Map;

    move-result-object v0

    .line 4
    invoke-interface {v0, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lcom/ironsource/ae$a;

    if-eqz p2, :cond_0

    .line 5
    invoke-virtual {p2}, Lcom/ironsource/ae$a;->a()Ljava/util/Map;

    move-result-object p2

    if-eqz p2, :cond_0

    .line 6
    invoke-interface {p2, p1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    const/4 p2, 0x1

    if-ne p1, p2, :cond_0

    return p2

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final b(LmN0;)J
    .locals 4

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    .line 7
    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    .line 8
    invoke-virtual {v0}, Lcom/ironsource/e4;->a()Ljava/util/Map;

    move-result-object v0

    .line 9
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/t;

    if-eqz p1, :cond_0

    .line 10
    invoke-virtual {p1}, Lcom/ironsource/t;->b()Lcom/ironsource/t$b;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 11
    invoke-virtual {p1}, Lcom/ironsource/t$b;->d()Ljava/lang/Long;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 12
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x3c

    :goto_0
    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-lez p1, :cond_1

    .line 13
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    :cond_1
    return-wide v0
.end method

.method public final b(Lcom/ironsource/Kb;)Lcom/ironsource/Fd;
    .locals 2

    const-string v0, "tools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/ironsource/Fd;

    .line 4
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/e4;->a()Ljava/util/Map;

    move-result-object v1

    .line 5
    invoke-direct {v0, p1, v1}, Lcom/ironsource/Fd;-><init>(Lcom/ironsource/Kb;Ljava/util/Map;)V

    return-object v0
.end method

.method public final b(LmN0;Ljava/lang/String;)Lcom/ironsource/K6$a;
    .locals 1
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/ironsource/mb;->a(LmN0;Ljava/lang/String;)Lcom/ironsource/K6$c;

    move-result-object p1

    .line 2
    new-instance p2, Lcom/ironsource/K6$a;

    invoke-direct {p2, p1}, Lcom/ironsource/K6$a;-><init>(Lcom/ironsource/K6$c;)V

    return-object p2
.end method

.method public final c(LmN0;Ljava/lang/String;)Lcom/ironsource/Cd;
    .locals 10

    .line 1
    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/ironsource/mb$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_8

    const/4 v1, 0x2

    if-eq v0, v1, :cond_6

    const/4 v1, 0x3

    const-string v2, " configurations"

    const-string v3, "Error getting "

    if-eq v0, v1, :cond_3

    const/4 v1, 0x4

    if-ne v0, v1, :cond_2

    .line 3
    invoke-virtual {p0}, Lcom/ironsource/He;->d()Lcom/ironsource/lf;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/lf;->c()Lcom/ironsource/d4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/d4;->e()Lcom/ironsource/lc;

    move-result-object v0

    if-eqz v0, :cond_1

    if-eqz p2, :cond_1

    .line 4
    invoke-virtual {v0, p2}, Lcom/ironsource/lc;->a(Ljava/lang/String;)Lcom/ironsource/wc;

    move-result-object p2

    if-nez p2, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/lc;->e()Lcom/ironsource/wc;

    move-result-object p2

    :cond_0
    if-eqz p2, :cond_1

    .line 5
    new-instance p1, Lcom/ironsource/Cd;

    invoke-direct {p1, p2}, Lcom/ironsource/Cd;-><init>(Lcom/ironsource/D3;)V

    return-object p1

    .line 6
    :cond_1
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 7
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 8
    :cond_3
    invoke-virtual {p0}, Lcom/ironsource/He;->d()Lcom/ironsource/lf;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/lf;->c()Lcom/ironsource/d4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/d4;->c()Lcom/ironsource/l3;

    move-result-object v0

    if-eqz v0, :cond_5

    .line 9
    invoke-virtual {v0, p2}, Lcom/ironsource/l3;->a(Ljava/lang/String;)Lcom/ironsource/v3;

    move-result-object p1

    if-nez p1, :cond_4

    invoke-virtual {v0}, Lcom/ironsource/l3;->i()Lcom/ironsource/v3;

    move-result-object p1

    const-string p2, "getDefaultBannerPlacement(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    .line 10
    :cond_4
    new-instance p2, Lcom/ironsource/Cd;

    invoke-direct {p2, p1}, Lcom/ironsource/Cd;-><init>(Lcom/ironsource/D3;)V

    return-object p2

    .line 11
    :cond_5
    new-instance p2, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p2

    .line 12
    :cond_6
    invoke-virtual {p0}, Lcom/ironsource/He;->d()Lcom/ironsource/lf;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/lf;->c()Lcom/ironsource/d4;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/d4;->d()Lcom/ironsource/X9;

    move-result-object p1

    if-eqz p1, :cond_7

    .line 13
    invoke-virtual {p1, p2}, Lcom/ironsource/X9;->a(Ljava/lang/String;)Lcom/ironsource/ba;

    move-result-object p1

    if-eqz p1, :cond_7

    .line 14
    new-instance p2, Lcom/ironsource/Cd;

    invoke-direct {p2, p1}, Lcom/ironsource/Cd;-><init>(Lcom/ironsource/D3;)V

    return-object p2

    :cond_7
    return-object v2

    .line 15
    :cond_8
    invoke-virtual {p0}, Lcom/ironsource/He;->d()Lcom/ironsource/lf;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/lf;->c()Lcom/ironsource/d4;

    move-result-object p1

    invoke-virtual {p1}, Lcom/ironsource/d4;->f()Lcom/ironsource/ye;

    move-result-object p1

    if-eqz p1, :cond_9

    .line 16
    invoke-virtual {p1, p2}, Lcom/ironsource/ye;->a(Ljava/lang/String;)Lcom/ironsource/Cd;

    move-result-object p1

    if-eqz p1, :cond_9

    .line 17
    new-instance v3, Lcom/ironsource/Cd;

    .line 18
    invoke-virtual {p1}, Lcom/ironsource/D3;->b()I

    move-result v4

    .line 19
    invoke-virtual {p1}, Lcom/ironsource/D3;->c()Ljava/lang/String;

    move-result-object v5

    .line 20
    invoke-virtual {p1}, Lcom/ironsource/D3;->d()Z

    move-result v6

    .line 21
    invoke-virtual {p1}, Lcom/ironsource/Cd;->f()Ljava/lang/String;

    move-result-object v7

    .line 22
    invoke-virtual {p1}, Lcom/ironsource/Cd;->e()I

    move-result v8

    .line 23
    invoke-virtual {p1}, Lcom/ironsource/D3;->a()Lcom/ironsource/Dd;

    move-result-object v9

    .line 24
    invoke-direct/range {v3 .. v9}, Lcom/ironsource/Cd;-><init>(ILjava/lang/String;ZLjava/lang/String;ILcom/ironsource/Dd;)V

    return-object v3

    :cond_9
    return-object v2
.end method

.method public final c(Lcom/ironsource/Kb;)Lcom/ironsource/me;
    .locals 4

    const-string v0, "tools"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->a()Ljava/util/Map;

    move-result-object v0

    sget-object v1, LmN0;->d:LmN0;

    invoke-interface {v0, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/t;

    .line 26
    new-instance v1, Lcom/ironsource/me;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    .line 27
    invoke-virtual {v0}, Lcom/ironsource/t;->a()Ljava/util/Map;

    move-result-object v3

    goto :goto_0

    :cond_0
    move-object v3, v2

    :goto_0
    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lcom/ironsource/t;->c()Ljava/util/Map;

    move-result-object v2

    .line 28
    :cond_1
    invoke-direct {v1, p1, v3, v2}, Lcom/ironsource/me;-><init>(Lcom/ironsource/Kb;Ljava/util/Map;Ljava/util/Map;)V

    return-object v1
.end method

.method public final c(LmN0;)Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LmN0;",
            ")",
            "Ljava/util/List<",
            "Lcom/ironsource/ae$c;",
            ">;"
        }
    .end annotation

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 29
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->d()Lcom/ironsource/ae;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/ironsource/ae;->a(LmN0;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public final d(LmN0;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LmN0;",
            ")",
            "Ljava/util/List<",
            "Lcom/ironsource/Tc;",
            ">;"
        }
    .end annotation

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lcom/ironsource/Re;->d()Lcom/ironsource/ae;

    move-result-object v0

    .line 3
    invoke-virtual {v0}, Lcom/ironsource/ae;->a()Ljava/util/Map;

    move-result-object v0

    .line 4
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/ae$a;

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v0}, Lcom/ironsource/ae$a;->a()Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 6
    invoke-interface {v0}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 7
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 8
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 9
    check-cast v2, Ljava/lang/String;

    .line 10
    invoke-virtual {p0, p1, v2}, Lcom/ironsource/mb;->d(LmN0;Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    .line 11
    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 12
    :cond_0
    invoke-static {v1}, Luz;->u0(Ljava/lang/Iterable;)Ljava/util/ArrayList;

    move-result-object p1

    .line 13
    invoke-static {p1}, Ltz;->M0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object p1

    return-object p1

    :cond_1
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final d(LmN0;Ljava/lang/String;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LmN0;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Lcom/ironsource/Tc;",
            ">;"
        }
    .end annotation

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    .line 15
    invoke-virtual {v0}, Lcom/ironsource/Re;->d()Lcom/ironsource/ae;

    move-result-object v0

    .line 16
    invoke-virtual {v0}, Lcom/ironsource/ae;->a()Ljava/util/Map;

    move-result-object v0

    .line 17
    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/ae$a;

    if-eqz p1, :cond_2

    .line 18
    invoke-virtual {p1}, Lcom/ironsource/ae$a;->a()Ljava/util/Map;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 19
    invoke-interface {p1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/ironsource/ae$b;

    if-eqz p1, :cond_2

    .line 20
    invoke-virtual {p1}, Lcom/ironsource/ae$b;->a()Ljava/util/List;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 21
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    .line 22
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 23
    check-cast v0, Ljava/lang/String;

    .line 24
    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/Re;->e()Lcom/ironsource/ce;

    move-result-object v1

    invoke-virtual {v1}, Lcom/ironsource/ce;->a()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/ironsource/Tc;

    if-eqz v0, :cond_0

    .line 25
    invoke-virtual {p2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object p2

    .line 26
    :cond_2
    sget-object p1, Ls00;->a:Ls00;

    return-object p1
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->b()Lcom/ironsource/R1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/R1;->c()Lcom/ironsource/Y1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Y1;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final i()Ljava/util/Set;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->b()Lcom/ironsource/R1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/R1;->d()Lcom/ironsource/c2;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/c2;->e()Lorg/json/JSONArray;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-static {v0}, Lcom/ironsource/Ba;->b(Lorg/json/JSONArray;)Ljava/util/List;

    move-result-object v0

    const-string v1, "jsonArrayToStringList(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v0}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final j()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/unity3d/mediation/LevelPlayAdSize;",
            ">;"
        }
    .end annotation

    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->c()Lcom/ironsource/k3;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/k3;->b()Lcom/ironsource/k3$a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/k3$a;->a()Ljava/util/List;

    move-result-object v0

    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, LeM;->v(Ljava/lang/String;)Lcom/unity3d/mediation/LevelPlayAdSize;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public final k()F
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->c()Lcom/ironsource/k3;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/k3;->b()Lcom/ironsource/k3$a;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/k3$a;->b()F

    move-result v0

    return v0
.end method

.method public final l()Z
    .locals 2

    invoke-virtual {p0}, Lcom/ironsource/He;->d()Lcom/ironsource/lf;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/lf;->c()Lcom/ironsource/d4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/d4;->a()Lcom/ironsource/mediationsdk/adquality/a;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lcom/ironsource/mediationsdk/adquality/a;->c()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    return v1

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final m()Z
    .locals 1

    invoke-virtual {p0}, Lcom/ironsource/He;->g()Lcom/ironsource/Re;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/Re;->a()Lcom/ironsource/e4;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/e4;->b()Lcom/ironsource/R1;

    move-result-object v0

    invoke-virtual {v0}, Lcom/ironsource/R1;->e()Z

    move-result v0

    return v0
.end method
