.class public final Lcom/ironsource/q0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/ironsource/y7;
.implements Lcom/ironsource/y7$a;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/ironsource/q0$a;
    }
.end annotation


# static fields
.field private static final l:Lcom/ironsource/q0$a;

.field public static final m:J = 0x3e8L
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field


# instance fields
.field private final a:Lcom/ironsource/s0;

.field private final b:Lcom/ironsource/E4;

.field private final c:Lcom/ironsource/m0;

.field private final d:Lcom/ironsource/E4;

.field private final e:Lcom/ironsource/lifecycle/b;

.field private final f:Lcom/ironsource/Kb;

.field private g:Landroid/content/Context;

.field private h:Lcom/ironsource/p0;

.field private i:Z

.field private j:Ljava/lang/Long;

.field private k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/ironsource/q0$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/ironsource/q0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    sput-object v0, Lcom/ironsource/q0;->l:Lcom/ironsource/q0$a;

    return-void
.end method

.method public constructor <init>()V
    .locals 9

    const/16 v7, 0x3f

    const/4 v8, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    .line 1
    invoke-direct/range {v0 .. v8}, Lcom/ironsource/q0;-><init>(Lcom/ironsource/s0;Lcom/ironsource/E4;Lcom/ironsource/m0;Lcom/ironsource/E4;Lcom/ironsource/lifecycle/b;Lcom/ironsource/Kb;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Lcom/ironsource/s0;Lcom/ironsource/E4;Lcom/ironsource/m0;Lcom/ironsource/E4;Lcom/ironsource/lifecycle/b;Lcom/ironsource/Kb;)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    const-string v7, "storage"

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "currentTimeProvider"

    invoke-static {v2, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "eventReporter"

    invoke-static {v3, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "elapsedTimeProvider"

    invoke-static {v4, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "lifecycleManager"

    invoke-static {v5, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v7, "tools"

    invoke-static {v6, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object v1, v0, Lcom/ironsource/q0;->a:Lcom/ironsource/s0;

    .line 4
    iput-object v2, v0, Lcom/ironsource/q0;->b:Lcom/ironsource/E4;

    .line 5
    iput-object v3, v0, Lcom/ironsource/q0;->c:Lcom/ironsource/m0;

    .line 6
    iput-object v4, v0, Lcom/ironsource/q0;->d:Lcom/ironsource/E4;

    .line 7
    iput-object v5, v0, Lcom/ironsource/q0;->e:Lcom/ironsource/lifecycle/b;

    .line 8
    iput-object v6, v0, Lcom/ironsource/q0;->f:Lcom/ironsource/Kb;

    .line 9
    new-instance v8, Lcom/ironsource/p0;

    const/16 v20, 0x1ff

    const/16 v21, 0x0

    const/4 v9, 0x0

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    invoke-direct/range {v8 .. v21}, Lcom/ironsource/p0;-><init>(Ljava/lang/Long;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    iput-object v8, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/ironsource/s0;Lcom/ironsource/E4;Lcom/ironsource/m0;Lcom/ironsource/E4;Lcom/ironsource/lifecycle/b;Lcom/ironsource/Kb;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 1

    and-int/lit8 p8, p7, 0x1

    if-eqz p8, :cond_0

    .line 10
    new-instance p1, Lcom/ironsource/t0;

    invoke-direct {p1}, Lcom/ironsource/t0;-><init>()V

    :cond_0
    and-int/lit8 p8, p7, 0x2

    if-eqz p8, :cond_1

    .line 11
    new-instance p2, Lcom/ironsource/E4$a;

    invoke-direct {p2}, Lcom/ironsource/E4$a;-><init>()V

    :cond_1
    and-int/lit8 p8, p7, 0x4

    if-eqz p8, :cond_2

    .line 12
    new-instance p3, Lcom/ironsource/m0;

    const/4 p8, 0x0

    const/4 v0, 0x1

    invoke-direct {p3, p8, v0, p8}, Lcom/ironsource/m0;-><init>(Lcom/ironsource/O1;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    :cond_2
    and-int/lit8 p8, p7, 0x8

    if-eqz p8, :cond_3

    .line 13
    new-instance p4, Lcom/ironsource/E4$b;

    invoke-direct {p4}, Lcom/ironsource/E4$b;-><init>()V

    :cond_3
    and-int/lit8 p8, p7, 0x10

    if-eqz p8, :cond_4

    .line 14
    invoke-static {}, Lcom/ironsource/lifecycle/b;->d()Lcom/ironsource/lifecycle/b;

    move-result-object p5

    :cond_4
    and-int/lit8 p7, p7, 0x20

    if-eqz p7, :cond_5

    .line 15
    new-instance p6, Lcom/ironsource/Kb;

    invoke-direct {p6}, Lcom/ironsource/Kb;-><init>()V

    :cond_5
    move-object p7, p5

    move-object p8, p6

    move-object p5, p3

    move-object p6, p4

    move-object p3, p1

    move-object p4, p2

    move-object p2, p0

    .line 16
    invoke-direct/range {p2 .. p8}, Lcom/ironsource/q0;-><init>(Lcom/ironsource/s0;Lcom/ironsource/E4;Lcom/ironsource/m0;Lcom/ironsource/E4;Lcom/ironsource/lifecycle/b;Lcom/ironsource/Kb;)V

    return-void
.end method

.method private final b(Landroid/content/Context;)Lcom/ironsource/p0;
    .locals 17

    move-object/from16 v1, p0

    .line 13
    :try_start_0
    iget-object v0, v1, Lcom/ironsource/q0;->a:Lcom/ironsource/s0;

    move-object/from16 v2, p1

    invoke-interface {v0, v2}, Lcom/ironsource/s0;->a(Landroid/content/Context;)Lcom/ironsource/p0;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    .line 14
    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    .line 15
    sget-object v2, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    .line 16
    new-instance v3, Lcom/ironsource/p0;

    const/16 v15, 0x1ff

    const/16 v16, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v3 .. v16}, Lcom/ironsource/p0;-><init>(Ljava/lang/Long;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v3
.end method

.method private final f()J
    .locals 7

    iget-object v0, p0, Lcom/ironsource/q0;->j:Ljava/lang/Long;

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v0}, Lcom/ironsource/p0;->m()J

    move-result-wide v0

    return-wide v0

    :cond_0
    iget-object v1, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->m()J

    move-result-wide v1

    iget-object v3, p0, Lcom/ironsource/q0;->d:Lcom/ironsource/E4;

    invoke-interface {v3}, Lcom/ironsource/E4;->a()J

    move-result-wide v3

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    sub-long/2addr v3, v5

    add-long/2addr v3, v1

    return-wide v3
.end method

.method private final g()V
    .locals 14

    iget-object v0, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-direct {p0}, Lcom/ironsource/q0;->f()J

    move-result-wide v4

    const/16 v12, 0x1fb

    const/4 v13, 0x0

    const/4 v1, 0x0

    const-wide/16 v2, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-static/range {v0 .. v13}, Lcom/ironsource/p0;->a(Lcom/ironsource/p0;Ljava/lang/Long;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Object;)Lcom/ironsource/p0;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/ironsource/q0;->j:Ljava/lang/Long;

    return-void
.end method

.method private final h()V
    .locals 3

    iget-object v0, p0, Lcom/ironsource/q0;->g:Landroid/content/Context;

    if-nez v0, :cond_0

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals service has no context, state not saved"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_0
    :try_start_0
    iget-object v1, p0, Lcom/ironsource/q0;->a:Lcom/ironsource/s0;

    iget-object v2, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-interface {v1, v0, v2}, Lcom/ironsource/s0;->a(Landroid/content/Context;Lcom/ironsource/p0;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-static {}, Lcom/ironsource/C4;->d()Lcom/ironsource/C4;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/ironsource/C4;->a(Ljava/lang/Throwable;)V

    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->error(Ljava/lang/String;)V

    return-void
.end method

.method private final i()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/q0;->d:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    iput-object v0, p0, Lcom/ironsource/q0;->j:Ljava/lang/Long;

    return-void
.end method

.method private final j()V
    .locals 2

    iget-object v0, p0, Lcom/ironsource/q0;->e:Lcom/ironsource/lifecycle/b;

    invoke-virtual {v0}, Lcom/ironsource/lifecycle/b;->f()Z

    move-result v0

    if-nez v0, :cond_0

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals play time not started, app is not in foreground"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_0
    invoke-direct {p0}, Lcom/ironsource/q0;->i()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 15

    .line 12
    iget-boolean v0, p0, Lcom/ironsource/q0;->k:Z

    if-nez v0, :cond_0

    .line 13
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals service not started, impression start not recorded"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    .line 14
    :cond_0
    iget-boolean v0, p0, Lcom/ironsource/q0;->i:Z

    if-eqz v0, :cond_1

    .line 15
    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals impression started while an ad is showing"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    .line 16
    iget-object v0, p0, Lcom/ironsource/q0;->c:Lcom/ironsource/m0;

    invoke-virtual {v0}, Lcom/ironsource/m0;->b()V

    .line 17
    :cond_1
    iget-object v1, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    .line 18
    invoke-virtual {v1}, Lcom/ironsource/p0;->j()Ljava/lang/Long;

    move-result-object v10

    .line 19
    iget-object v0, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v0}, Lcom/ironsource/p0;->r()Ljava/lang/Long;

    move-result-object v11

    .line 20
    iget-object v0, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v0}, Lcom/ironsource/p0;->l()Ljava/lang/Long;

    move-result-object v12

    .line 21
    iget-object v0, p0, Lcom/ironsource/q0;->b:Lcom/ironsource/E4;

    invoke-interface {v0}, Lcom/ironsource/E4;->a()J

    move-result-wide v2

    const-wide/16 v4, 0x3e8

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->floorDiv(JJ)J

    move-result-wide v2

    .line 22
    iget-object v0, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v0}, Lcom/ironsource/p0;->q()J

    move-result-wide v4

    .line 23
    invoke-direct {p0}, Lcom/ironsource/q0;->f()J

    move-result-wide v6

    .line 24
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    .line 25
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    .line 26
    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v9

    const/4 v13, 0x7

    const/4 v14, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    move-object v7, v0

    .line 27
    invoke-static/range {v1 .. v14}, Lcom/ironsource/p0;->a(Lcom/ironsource/p0;Ljava/lang/Long;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Object;)Lcom/ironsource/p0;

    move-result-object v0

    .line 28
    iput-object v0, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    .line 29
    invoke-direct {p0}, Lcom/ironsource/q0;->g()V

    const/4 v0, 0x1

    .line 30
    iput-boolean v0, p0, Lcom/ironsource/q0;->i:Z

    .line 31
    invoke-direct {p0}, Lcom/ironsource/q0;->h()V

    return-void
.end method

.method public a(Landroid/content/Context;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lcom/ironsource/q0;->k:Z

    if-eqz v0, :cond_0

    .line 2
    sget-object p1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v0, "Ad signals service already started"

    invoke-virtual {p1, v0}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    iput-object p1, p0, Lcom/ironsource/q0;->g:Landroid/content/Context;

    .line 4
    invoke-direct {p0, p1}, Lcom/ironsource/q0;->b(Landroid/content/Context;)Lcom/ironsource/p0;

    move-result-object p1

    iput-object p1, p0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    .line 5
    iget-object p1, p0, Lcom/ironsource/q0;->e:Lcom/ironsource/lifecycle/b;

    new-instance v0, Lcom/ironsource/n0;

    iget-object v1, p0, Lcom/ironsource/q0;->f:Lcom/ironsource/Kb;

    invoke-direct {v0, p0, v1}, Lcom/ironsource/n0;-><init>(Lcom/ironsource/y7$a;Lcom/ironsource/Kb;)V

    invoke-virtual {p1, v0}, Lcom/ironsource/lifecycle/b;->a(Lcom/ironsource/Ca;)V

    .line 6
    invoke-direct {p0}, Lcom/ironsource/q0;->j()V

    const/4 p1, 0x1

    .line 7
    iput-boolean p1, p0, Lcom/ironsource/q0;->k:Z

    return-void
.end method

.method public a(Lcom/ironsource/r0;)V
    .locals 17

    move-object/from16 v0, p0

    const-string v1, "snapshot"

    move-object/from16 v2, p1

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    iget-boolean v1, v0, Lcom/ironsource/q0;->k:Z

    if-nez v1, :cond_0

    .line 9
    sget-object v1, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v2, "Ad signals service not started, auction request not counted"

    invoke-virtual {v1, v2}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    .line 10
    :cond_0
    iget-object v3, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v2}, Lcom/ironsource/r0;->p()J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->q()J

    move-result-wide v1

    const-wide/16 v5, 0x1

    add-long/2addr v5, v1

    const/16 v15, 0x1fc

    const/16 v16, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-static/range {v3 .. v16}, Lcom/ironsource/p0;->a(Lcom/ironsource/p0;Ljava/lang/Long;JJLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;ILjava/lang/Object;)Lcom/ironsource/p0;

    move-result-object v1

    iput-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    .line 11
    invoke-direct {v0}, Lcom/ironsource/q0;->h()V

    return-void
.end method

.method public b()Lcom/ironsource/r0;
    .locals 23

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lcom/ironsource/q0;->b:Lcom/ironsource/E4;

    invoke-interface {v1}, Lcom/ironsource/E4;->a()J

    move-result-wide v1

    const-wide/16 v3, 0x3e8

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->floorDiv(JJ)J

    move-result-wide v6

    .line 2
    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->k()Ljava/lang/Long;

    move-result-object v8

    .line 3
    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->q()J

    move-result-wide v9

    .line 4
    invoke-direct {v0}, Lcom/ironsource/q0;->f()J

    move-result-wide v1

    div-long v11, v1, v3

    .line 5
    iget-boolean v13, v0, Lcom/ironsource/q0;->i:Z

    .line 6
    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->j()Ljava/lang/Long;

    move-result-object v14

    .line 7
    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->r()Ljava/lang/Long;

    move-result-object v15

    .line 8
    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->l()Ljava/lang/Long;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v16

    div-long v16, v16, v3

    invoke-static/range {v16 .. v17}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    move-object/from16 v16, v1

    goto :goto_0

    :cond_0
    move-object/from16 v16, v2

    .line 9
    :goto_0
    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->n()Ljava/lang/Long;

    move-result-object v17

    .line 10
    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->p()Ljava/lang/Long;

    move-result-object v18

    .line 11
    iget-object v1, v0, Lcom/ironsource/q0;->h:Lcom/ironsource/p0;

    invoke-virtual {v1}, Lcom/ironsource/p0;->o()Ljava/lang/Long;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Number;->longValue()J

    move-result-wide v1

    div-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    :cond_1
    move-object/from16 v19, v2

    .line 12
    new-instance v5, Lcom/ironsource/r0;

    const/16 v21, 0x800

    const/16 v22, 0x0

    const/16 v20, 0x0

    invoke-direct/range {v5 .. v22}, Lcom/ironsource/r0;-><init>(JLjava/lang/Long;JJZLjava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Lcom/ironsource/o0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v5
.end method

.method public c()V
    .locals 2

    iget-boolean v0, p0, Lcom/ironsource/q0;->k:Z

    if-nez v0, :cond_0

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals service not started, impression end not recorded"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-boolean v0, p0, Lcom/ironsource/q0;->i:Z

    if-nez v0, :cond_1

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals impression ended while no ad is showing"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    iget-object v0, p0, Lcom/ironsource/q0;->c:Lcom/ironsource/m0;

    invoke-virtual {v0}, Lcom/ironsource/m0;->a()V

    return-void

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/ironsource/q0;->i:Z

    invoke-direct {p0}, Lcom/ironsource/q0;->j()V

    return-void
.end method

.method public d()V
    .locals 2

    iget-boolean v0, p0, Lcom/ironsource/q0;->k:Z

    if-nez v0, :cond_0

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals service not started, app foreground ignored"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-boolean v0, p0, Lcom/ironsource/q0;->i:Z

    if-eqz v0, :cond_1

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals play time not started, an ad is showing"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_1
    iget-object v0, p0, Lcom/ironsource/q0;->j:Ljava/lang/Long;

    if-eqz v0, :cond_2

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals play time already counting"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_2
    invoke-direct {p0}, Lcom/ironsource/q0;->i()V

    return-void
.end method

.method public e()V
    .locals 2

    iget-boolean v0, p0, Lcom/ironsource/q0;->k:Z

    if-nez v0, :cond_0

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals service not started, app background ignored"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_0
    iget-object v0, p0, Lcom/ironsource/q0;->j:Ljava/lang/Long;

    if-nez v0, :cond_1

    sget-object v0, Lcom/ironsource/mediationsdk/logger/IronLog;->INTERNAL:Lcom/ironsource/mediationsdk/logger/IronLog;

    const-string v1, "Ad signals play time not counting, nothing to save"

    invoke-virtual {v0, v1}, Lcom/ironsource/mediationsdk/logger/IronLog;->verbose(Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-direct {p0}, Lcom/ironsource/q0;->g()V

    invoke-direct {p0}, Lcom/ironsource/q0;->h()V

    return-void
.end method
