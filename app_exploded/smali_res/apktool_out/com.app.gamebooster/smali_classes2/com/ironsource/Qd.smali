.class public final Lcom/ironsource/Qd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Rd;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Qd$a;
    }
.end annotation


# instance fields
.field private final a:LmN0;


# direct methods
.method public constructor <init>(LmN0;)V
    .locals 1

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Qd;->a:LmN0;

    return-void
.end method

.method private final a(Lcom/ironsource/g0;Lcom/ironsource/mb;)Lcom/ironsource/F0;
    .locals 4

    const-string v0, "Unsupported ad format for preload: "

    .line 16
    :try_start_0
    iget-object v1, p0, Lcom/ironsource/Qd;->a:LmN0;

    sget-object v2, Lcom/ironsource/Qd$a;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v1, v2, v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    .line 17
    sget-object v0, Lcom/ironsource/we;->A:Lcom/ironsource/we$a;

    invoke-virtual {v0, p1, p2, v3}, Lcom/ironsource/we$a;->a(Lcom/ironsource/g0;Lcom/ironsource/mb;Z)Lcom/ironsource/we;

    move-result-object p1

    return-object p1

    :catch_0
    move-exception p1

    goto :goto_0

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    iget-object p2, p0, Lcom/ironsource/Qd;->a:LmN0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 19
    :cond_1
    sget-object v0, Lcom/ironsource/V9;->A:Lcom/ironsource/V9$a;

    invoke-virtual {v0, p1, p2, v3}, Lcom/ironsource/V9$a;->a(Lcom/ironsource/g0;Lcom/ironsource/mb;Z)Lcom/ironsource/V9;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    .line 20
    :goto_0
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    .line 21
    iget-object v0, p0, Lcom/ironsource/Qd;->a:LmN0;

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1}, LC90;->d0(Ljava/lang/Throwable;)Ljava/lang/String;

    move-result-object p1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Failed to create AdUnitData for ad format "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, ": "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\n"

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 22
    invoke-virtual {p2, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method private final a(Lcom/ironsource/ae$c;ILcom/ironsource/mb;)Lcom/ironsource/Od;
    .locals 19
    .annotation build Lcom/ironsource/Jb;
    .end annotation

    move-object/from16 v0, p0

    .line 1
    invoke-virtual/range {p1 .. p1}, Lcom/ironsource/ae$c;->c()Ljava/lang/String;

    move-result-object v2

    const/4 v10, 0x0

    if-nez v2, :cond_0

    .line 2
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "invalid adUnitId"

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-object v10

    .line 3
    :cond_0
    invoke-virtual/range {p1 .. p1}, Lcom/ironsource/ae$c;->d()Ljava/util/List;

    move-result-object v11

    if-nez v11, :cond_1

    .line 4
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "invalid instances"

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-object v10

    .line 5
    :cond_1
    new-instance v1, Lcom/ironsource/g0;

    .line 6
    iget-object v3, v0, Lcom/ironsource/Qd;->a:LmN0;

    invoke-static {v3}, LUw2;->a(LmN0;)Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v3

    .line 7
    sget-object v4, Lcom/ironsource/L7;->a:Lcom/ironsource/L7;

    invoke-virtual {v4}, Lcom/ironsource/L7;->a()Ljava/util/UUID;

    move-result-object v4

    const/16 v8, 0x38

    const/4 v9, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object/from16 v18, v4

    move-object v4, v2

    move-object v2, v3

    move-object/from16 v3, v18

    .line 8
    invoke-direct/range {v1 .. v9}, Lcom/ironsource/g0;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Ljava/util/UUID;Ljava/lang/String;Lcom/ironsource/Cd;Lcom/ironsource/kg;Ljava/lang/Double;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    move-object v5, v1

    move-object v2, v4

    move-object/from16 v1, p3

    .line 9
    invoke-direct {v0, v5, v1}, Lcom/ironsource/Qd;->a(Lcom/ironsource/g0;Lcom/ironsource/mb;)Lcom/ironsource/F0;

    move-result-object v14

    if-nez v14, :cond_2

    .line 10
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "adunit data is null"

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-object v10

    .line 11
    :cond_2
    new-instance v1, Lcom/ironsource/x0;

    iget-object v3, v0, Lcom/ironsource/Qd;->a:LmN0;

    invoke-static {v3}, LUw2;->a(LmN0;)Lcom/ironsource/mediationsdk/IronSource$a;

    move-result-object v3

    sget-object v4, Lcom/ironsource/M0$b;->a:Lcom/ironsource/M0$b;

    invoke-direct {v1, v3, v4}, Lcom/ironsource/x0;-><init>(Lcom/ironsource/mediationsdk/IronSource$a;Lcom/ironsource/M0$b;)V

    .line 12
    new-instance v13, Lcom/ironsource/b1;

    invoke-direct {v13, v1, v14, v4}, Lcom/ironsource/b1;-><init>(Lcom/ironsource/x0;Lcom/ironsource/F0;Lcom/ironsource/M0$b;)V

    .line 13
    invoke-virtual {v13}, Lcom/ironsource/x0;->f()Lcom/ironsource/P5;

    move-result-object v1

    new-instance v3, Lcom/ironsource/K0;

    const/4 v7, 0x4

    const/4 v8, 0x0

    const/4 v6, 0x0

    move-object v4, v13

    invoke-direct/range {v3 .. v8}, Lcom/ironsource/K0;-><init>(Lcom/ironsource/x0;Lcom/ironsource/g0;Ljava/lang/String;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    invoke-virtual {v1, v3}, Lcom/ironsource/P5;->a(Lcom/ironsource/L0;)V

    .line 14
    new-instance v12, Lcom/ironsource/Ud;

    const/16 v16, 0x4

    const/16 v17, 0x0

    const/4 v15, 0x0

    invoke-direct/range {v12 .. v17}, Lcom/ironsource/Ud;-><init>(Lcom/ironsource/b1;Lcom/ironsource/F0;Lkotlin/jvm/functions/Function1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 15
    new-instance v1, Lcom/ironsource/Od;

    move/from16 v4, p2

    move-object v3, v11

    move-object v5, v12

    move-object v6, v13

    invoke-direct/range {v1 .. v6}, Lcom/ironsource/Od;-><init>(Ljava/lang/String;Ljava/util/List;ILcom/ironsource/Vd;Lcom/ironsource/b1;)V

    return-object v1
.end method


# virtual methods
.method public a(Ljava/util/List;ILcom/ironsource/mb;)Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Lcom/ironsource/ae$c;",
            ">;I",
            "Lcom/ironsource/mb;",
            ")",
            "Ljava/util/List<",
            "Lcom/ironsource/Pd;",
            ">;"
        }
    .end annotation

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "levelPlayConfig"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 24
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_0
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 25
    check-cast v1, Lcom/ironsource/ae$c;

    .line 26
    invoke-direct {p0, v1, p2, p3}, Lcom/ironsource/Qd;->a(Lcom/ironsource/ae$c;ILcom/ironsource/mb;)Lcom/ironsource/Od;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 27
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    return-object v0
.end method
