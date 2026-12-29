.class public final Lcom/ironsource/Sd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/Td;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/Sd$a;,
        Lcom/ironsource/Sd$b;
    }
.end annotation


# instance fields
.field private final a:LmN0;

.field private final b:Lcom/ironsource/Rd;

.field private final c:Lcom/ironsource/P7;

.field private d:Lcom/ironsource/Sd$a;

.field private e:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/ironsource/Pd;",
            ">;"
        }
    .end annotation
.end field

.field private final f:I


# direct methods
.method public constructor <init>(LmN0;Lcom/ironsource/Rd;Lcom/ironsource/P7;)V
    .locals 1

    const-string v0, "adFormat"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitsFactory"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "epService"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/ironsource/Sd;->a:LmN0;

    .line 3
    iput-object p2, p0, Lcom/ironsource/Sd;->b:Lcom/ironsource/Rd;

    .line 4
    iput-object p3, p0, Lcom/ironsource/Sd;->c:Lcom/ironsource/P7;

    .line 5
    sget-object p1, Lcom/ironsource/Sd$a;->a:Lcom/ironsource/Sd$a;

    iput-object p1, p0, Lcom/ironsource/Sd;->d:Lcom/ironsource/Sd$a;

    .line 6
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/ironsource/Sd;->e:Ljava/util/List;

    .line 7
    invoke-direct {p0}, Lcom/ironsource/Sd;->b()I

    move-result p1

    iput p1, p0, Lcom/ironsource/Sd;->f:I

    return-void
.end method

.method public synthetic constructor <init>(LmN0;Lcom/ironsource/Rd;Lcom/ironsource/P7;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_0

    .line 8
    new-instance p2, Lcom/ironsource/Qd;

    invoke-direct {p2, p1}, Lcom/ironsource/Qd;-><init>(LmN0;)V

    :cond_0
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_1

    .line 9
    sget-object p3, Lcom/ironsource/dc;->x:Lcom/ironsource/dc$a;

    invoke-virtual {p3}, Lcom/ironsource/dc$a;->d()Lcom/ironsource/Y7;

    move-result-object p3

    invoke-interface {p3}, Lcom/ironsource/Y7;->h()Lcom/ironsource/P7;

    move-result-object p3

    .line 10
    :cond_1
    invoke-direct {p0, p1, p2, p3}, Lcom/ironsource/Sd;-><init>(LmN0;Lcom/ironsource/Rd;Lcom/ironsource/P7;)V

    return-void
.end method

.method private static final a(Lcom/ironsource/Pd;Lcom/ironsource/Sd;Z)LTi2;
    .locals 3

    if-nez p2, :cond_0

    .line 12
    sget-object p2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-interface {p0}, Lcom/ironsource/Pd;->b()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "adunit \""

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\" failed to load, removing"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 13
    iget-object p2, p1, Lcom/ironsource/Sd;->e:Ljava/util/List;

    invoke-interface {p2, p0}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    .line 14
    :cond_0
    invoke-direct {p1}, Lcom/ironsource/Sd;->d()V

    .line 15
    sget-object p0, LTi2;->a:LTi2;

    return-object p0
.end method

.method private final a()Z
    .locals 4

    .line 16
    iget-object v0, p0, Lcom/ironsource/Sd;->e:Ljava/util/List;

    .line 17
    instance-of v1, v0, Ljava/util/Collection;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    move v1, v2

    goto :goto_1

    .line 18
    :cond_0
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move v1, v2

    :cond_1
    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/ironsource/Pd;

    .line 19
    invoke-interface {v3}, Lcom/ironsource/Pd;->a()Z

    move-result v3

    if-nez v3, :cond_1

    add-int/lit8 v1, v1, 0x1

    if-ltz v1, :cond_2

    goto :goto_0

    .line 20
    :cond_2
    invoke-static {}, LUv2;->o0()V

    const/4 v0, 0x0

    throw v0

    .line 21
    :cond_3
    :goto_1
    iget v0, p0, Lcom/ironsource/Sd;->f:I

    if-ge v1, v0, :cond_4

    const/4 v0, 0x1

    return v0

    :cond_4
    return v2
.end method

.method private final b()I
    .locals 2

    .line 2
    iget-object v0, p0, Lcom/ironsource/Sd;->a:LmN0;

    sget-object v1, Lcom/ironsource/Sd$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Sd;->c:Lcom/ironsource/P7;

    invoke-interface {v0}, Lcom/ironsource/F5;->F()I

    move-result v0

    return v0

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/ironsource/Sd;->c:Lcom/ironsource/P7;

    invoke-interface {v0}, Lcom/ironsource/F5;->j()I

    move-result v0

    return v0
.end method

.method public static synthetic b(Lcom/ironsource/Pd;Lcom/ironsource/Sd;Z)LTi2;
    .locals 0

    .line 1
    invoke-static {p0, p1, p2}, Lcom/ironsource/Sd;->a(Lcom/ironsource/Pd;Lcom/ironsource/Sd;Z)LTi2;

    move-result-object p0

    return-object p0
.end method

.method private final b(Ljava/lang/String;)Lcom/ironsource/Pd;
    .locals 3

    .line 5
    iget-object v0, p0, Lcom/ironsource/Sd;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Lcom/ironsource/Pd;

    invoke-interface {v2}, Lcom/ironsource/Pd;->b()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast v1, Lcom/ironsource/Pd;

    return-object v1
.end method

.method private final c()I
    .locals 2

    iget-object v0, p0, Lcom/ironsource/Sd;->a:LmN0;

    sget-object v1, Lcom/ironsource/Sd$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    iget-object v0, p0, Lcom/ironsource/Sd;->c:Lcom/ironsource/P7;

    invoke-interface {v0}, Lcom/ironsource/F5;->I()I

    move-result v0

    return v0

    :cond_1
    iget-object v0, p0, Lcom/ironsource/Sd;->c:Lcom/ironsource/P7;

    invoke-interface {v0}, Lcom/ironsource/F5;->S()I

    move-result v0

    return v0
.end method

.method private final d()V
    .locals 3

    invoke-direct {p0}, Lcom/ironsource/Sd;->e()Lcom/ironsource/Pd;

    move-result-object v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/ironsource/Sd$a;->b:Lcom/ironsource/Sd$a;

    iput-object v0, p0, Lcom/ironsource/Sd;->d:Lcom/ironsource/Sd$a;

    return-void

    :cond_0
    sget-object v1, Lcom/ironsource/Sd$a;->c:Lcom/ironsource/Sd$a;

    iput-object v1, p0, Lcom/ironsource/Sd;->d:Lcom/ironsource/Sd$a;

    new-instance v1, LUN1;

    const/4 v2, 0x1

    invoke-direct {v1, v2, v0, p0}, LUN1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Lcom/ironsource/Pd;->a(Lkotlin/jvm/functions/Function1;)V

    return-void
.end method

.method private final e()Lcom/ironsource/Pd;
    .locals 4

    invoke-direct {p0}, Lcom/ironsource/Sd;->a()Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v2, p0, Lcom/ironsource/Sd;->a:LmN0;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " - reached capacity"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-object v1

    :cond_0
    iget-object v0, p0, Lcom/ironsource/Sd;->e:Ljava/util/List;

    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Lcom/ironsource/Pd;

    invoke-interface {v3}, Lcom/ironsource/Pd;->a()Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_2
    move-object v2, v1

    :goto_0
    check-cast v2, Lcom/ironsource/Pd;

    if-nez v2, :cond_3

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v2, p0, Lcom/ironsource/Sd;->a:LmN0;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " - preload done"

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-object v1

    :cond_3
    return-object v2
.end method


# virtual methods
.method public a(Ljava/lang/String;)Lcom/ironsource/x6;
    .locals 3

    const-string v0, "adUnitId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 22
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/Sd;->a:LmN0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " - adunit: \""

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\""

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 23
    invoke-direct {p0, p1}, Lcom/ironsource/Sd;->b(Ljava/lang/String;)Lcom/ironsource/Pd;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 24
    invoke-interface {p1}, Lcom/ironsource/Pd;->c()Lcom/ironsource/x6;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method public a(Lcom/ironsource/mb;)V
    .locals 3

    const-string v0, "config"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/ironsource/Sd;->c:Lcom/ironsource/P7;

    invoke-interface {v0}, Lcom/ironsource/F5;->C()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v0, p0, Lcom/ironsource/Sd;->a:LmN0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " - preload is disabled"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/ironsource/Sd;->d:Lcom/ironsource/Sd$a;

    sget-object v1, Lcom/ironsource/Sd$a;->a:Lcom/ironsource/Sd$a;

    if-eq v0, v1, :cond_1

    .line 4
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v0, p0, Lcom/ironsource/Sd;->a:LmN0;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " - initializing service again"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-void

    .line 5
    :cond_1
    invoke-direct {p0}, Lcom/ironsource/Sd;->c()I

    move-result v0

    const/4 v1, 0x1

    if-ge v0, v1, :cond_2

    .line 6
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/Sd;->a:LmN0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " - invalid maxParallelLoad: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-void

    .line 7
    :cond_2
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v2, p0, Lcom/ironsource/Sd;->a:LmN0;

    invoke-static {v2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 8
    sget-object v1, Lcom/ironsource/Sd$a;->b:Lcom/ironsource/Sd$a;

    iput-object v1, p0, Lcom/ironsource/Sd;->d:Lcom/ironsource/Sd$a;

    .line 9
    iget-object v1, p0, Lcom/ironsource/Sd;->a:LmN0;

    invoke-virtual {p1, v1}, Lcom/ironsource/mb;->c(LmN0;)Ljava/util/List;

    move-result-object v1

    .line 10
    iget-object v2, p0, Lcom/ironsource/Sd;->b:Lcom/ironsource/Rd;

    invoke-interface {v2, v1, v0, p1}, Lcom/ironsource/Rd;->a(Ljava/util/List;ILcom/ironsource/mb;)Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/Sd;->e:Ljava/util/List;

    .line 11
    invoke-direct {p0}, Lcom/ironsource/Sd;->d()V

    return-void
.end method

.method public a(Ljava/lang/String;Z)V
    .locals 3

    const-string v0, "adUnitId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 25
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    iget-object v1, p0, Lcom/ironsource/Sd;->a:LmN0;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " - adunit: \""

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "\", didUseInstance: "

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 26
    invoke-direct {p0, p1}, Lcom/ironsource/Sd;->b(Ljava/lang/String;)Lcom/ironsource/Pd;

    move-result-object v1

    if-nez v1, :cond_0

    .line 27
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "adunit is null at \""

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "\""

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/ironsource/mediationsdk/logger/IronLog;->warning(Ljava/lang/String;)V

    return-void

    .line 28
    :cond_0
    invoke-interface {v1, p2}, Lcom/ironsource/Pd;->a(Z)V

    if-eqz p2, :cond_1

    .line 29
    iget-object p1, p0, Lcom/ironsource/Sd;->d:Lcom/ironsource/Sd$a;

    sget-object p2, Lcom/ironsource/Sd$a;->b:Lcom/ironsource/Sd$a;

    if-ne p1, p2, :cond_1

    .line 30
    invoke-direct {p0}, Lcom/ironsource/Sd;->d()V

    :cond_1
    return-void
.end method
