.class public final LS00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LX00;
.implements LZ00;


# static fields
.field public static final h:Z


# instance fields
.field public final a:LQ71;

.field public final b:LeZ;

.field public final c:LbV0;

.field public final d:LOk;

.field public final e:LOp;

.field public final f:LH9;

.field public final g:LTs;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-string v0, "Engine"

    const/4 v1, 0x2

    invoke-static {v0, v1}, Landroid/util/Log;->isLoggable(Ljava/lang/String;I)Z

    move-result v0

    sput-boolean v0, LS00;->h:Z

    return-void
.end method

.method public constructor <init>(LbV0;Lty2;Lzh0;Lzh0;Lzh0;Lzh0;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LS00;->c:LbV0;

    new-instance v0, Lvy2;

    invoke-direct {v0, p2}, Lvy2;-><init>(Ljava/lang/Object;)V

    new-instance p2, LTs;

    const/4 v1, 0x5

    invoke-direct {p2, v1}, LTs;-><init>(I)V

    iput-object p2, p0, LS00;->g:LTs;

    monitor-enter p0

    :try_start_0
    monitor-enter p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iput-object p0, p2, LTs;->e:Ljava/lang/Object;

    monitor-exit p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    new-instance p2, LeZ;

    const/16 v1, 0x15

    invoke-direct {p2, v1}, LeZ;-><init>(I)V

    iput-object p2, p0, LS00;->b:LeZ;

    new-instance p2, LQ71;

    const/16 v1, 0x12

    invoke-direct {p2, v1}, LQ71;-><init>(I)V

    iput-object p2, p0, LS00;->a:LQ71;

    new-instance p2, LOk;

    invoke-direct {p2}, Ljava/lang/Object;-><init>()V

    new-instance v1, LQ71;

    invoke-direct {v1, p2}, LQ71;-><init>(Ljava/lang/Object;)V

    const/16 v2, 0x96

    invoke-static {v2, v1}, La61;->D0(ILE50;)LjU;

    move-result-object v1

    iput-object v1, p2, LOk;->g:Ljava/lang/Object;

    iput-object p3, p2, LOk;->a:Ljava/lang/Object;

    iput-object p4, p2, LOk;->b:Ljava/lang/Object;

    iput-object p5, p2, LOk;->c:Ljava/lang/Object;

    iput-object p6, p2, LOk;->d:Ljava/lang/Object;

    iput-object p0, p2, LOk;->e:Ljava/lang/Object;

    iput-object p0, p2, LOk;->f:Ljava/lang/Object;

    iput-object p2, p0, LS00;->d:LOk;

    new-instance p2, LH9;

    invoke-direct {p2, v0}, LH9;-><init>(Lvy2;)V

    iput-object p2, p0, LS00;->f:LH9;

    new-instance p2, LOp;

    const/4 p3, 0x6

    invoke-direct {p2, p3}, LOp;-><init>(I)V

    iput-object p2, p0, LS00;->e:LOp;

    iput-object p0, p1, LbV0;->d:LS00;

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit p2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    throw p1

    :goto_0
    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw p1
.end method

.method public static c(Ljava/lang/String;JLY00;)V
    .locals 1

    const-string v0, " in "

    invoke-static {p0, v0}, LMm1;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-static {p1, p2}, LwS0;->a(J)D

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    const-string p1, "ms, key: "

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string p1, "Engine"

    invoke-static {p1, p0}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public static f(LJH1;)V
    .locals 1

    instance-of v0, p0, La10;

    if-eqz v0, :cond_0

    check-cast p0, La10;

    invoke-virtual {p0}, La10;->c()V

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "Cannot release anything but an EngineResource"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method


# virtual methods
.method public final a(Lvh0;Ljava/lang/Object;LKF0;IILjava/lang/Class;Ljava/lang/Class;Lbs1;LnU;LVs;ZZLBg1;ZZLWU1;Lv9;)LjU;
    .locals 23

    move-object/from16 v2, p0

    sget-boolean v0, LS00;->h:Z

    if-eqz v0, :cond_0

    sget v0, LwS0;->b:I

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtimeNanos()J

    move-result-wide v0

    goto :goto_0

    :cond_0
    const-wide/16 v0, 0x0

    :goto_0
    iget-object v3, v2, LS00;->b:LeZ;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LY00;

    move-object/from16 v5, p2

    move-object/from16 v6, p3

    move/from16 v7, p4

    move/from16 v8, p5

    move-object/from16 v10, p6

    move-object/from16 v11, p7

    move-object/from16 v9, p10

    move-object/from16 v12, p13

    invoke-direct/range {v4 .. v12}, LY00;-><init>(Ljava/lang/Object;LKF0;IILjava/util/Map;Ljava/lang/Class;Ljava/lang/Class;LBg1;)V

    monitor-enter p0

    move/from16 v3, p14

    :try_start_0
    invoke-virtual {v2, v4, v3, v0, v1}, LS00;->b(LY00;ZJ)La10;

    move-result-object v5

    if-nez v5, :cond_1

    move-object/from16 v5, p3

    move/from16 v6, p4

    move/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move/from16 v13, p11

    move/from16 v14, p12

    move-object/from16 v15, p13

    move/from16 v17, p15

    move-object/from16 v18, p16

    move-object/from16 v19, p17

    move-wide/from16 v21, v0

    move/from16 v16, v3

    move-object/from16 v20, v4

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    invoke-virtual/range {v2 .. v22}, LS00;->g(Lvh0;Ljava/lang/Object;LKF0;IILjava/lang/Class;Ljava/lang/Class;Lbs1;LnU;Ljava/util/Map;ZZLBg1;ZZLWU1;Ljava/util/concurrent/Executor;LY00;J)LjU;

    move-result-object v0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_1
    move-object v0, v5

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x5

    const/4 v2, 0x0

    move-object/from16 v3, p16

    invoke-virtual {v3, v0, v1, v2}, LWU1;->i(LJH1;IZ)V

    const/4 v0, 0x0

    return-object v0

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final b(LY00;ZJ)La10;
    .locals 7

    const/4 v0, 0x0

    if-nez p2, :cond_0

    move-object v6, p0

    goto/16 :goto_4

    :cond_0
    iget-object p2, p0, LS00;->g:LTs;

    monitor-enter p2

    :try_start_0
    iget-object v1, p2, LTs;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LX3;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    if-nez v1, :cond_1

    monitor-exit p2

    move-object v2, v0

    goto :goto_1

    :cond_1
    :try_start_1
    invoke-virtual {v1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, La10;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    if-nez v2, :cond_2

    :try_start_2
    invoke-virtual {p2, v1}, LTs;->S(LX3;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    move-object v6, p0

    goto/16 :goto_7

    :cond_2
    :goto_0
    monitor-exit p2

    :goto_1
    if-eqz v2, :cond_3

    invoke-virtual {v2}, La10;->b()V

    :cond_3
    if-eqz v2, :cond_5

    sget-boolean p2, LS00;->h:Z

    if-eqz p2, :cond_4

    const-string p2, "Loaded resource from active resources"

    invoke-static {p2, p3, p4, p1}, LS00;->c(Ljava/lang/String;JLY00;)V

    :cond_4
    return-object v2

    :cond_5
    iget-object v1, p0, LS00;->c:LbV0;

    monitor-enter v1

    :try_start_3
    iget-object p2, v1, LXU0;->c:Ljava/lang/Object;

    check-cast p2, Ljava/util/LinkedHashMap;

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LWU0;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-nez p2, :cond_6

    monitor-exit v1

    move-object p2, v0

    goto :goto_2

    :cond_6
    :try_start_4
    iget-wide v2, v1, LXU0;->b:J

    iget v4, p2, LWU0;->b:I

    int-to-long v4, v4

    sub-long/2addr v2, v4

    iput-wide v2, v1, LXU0;->b:J

    iget-object p2, p2, LWU0;->a:Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit v1

    :goto_2
    move-object v2, p2

    check-cast v2, LJH1;

    if-nez v2, :cond_7

    move-object v6, p0

    move-object v5, p1

    move-object v2, v0

    goto :goto_3

    :cond_7
    instance-of p2, v2, La10;

    if-eqz p2, :cond_8

    check-cast v2, La10;

    move-object v6, p0

    move-object v5, p1

    goto :goto_3

    :cond_8
    new-instance v1, La10;

    const/4 v3, 0x1

    const/4 v4, 0x1

    move-object v6, p0

    move-object v5, p1

    invoke-direct/range {v1 .. v6}, La10;-><init>(LJH1;ZZLKF0;LZ00;)V

    move-object v2, v1

    :goto_3
    if-eqz v2, :cond_9

    invoke-virtual {v2}, La10;->b()V

    iget-object p1, v6, LS00;->g:LTs;

    invoke-virtual {p1, v5, v2}, LTs;->O(LKF0;La10;)V

    :cond_9
    if-eqz v2, :cond_b

    sget-boolean p1, LS00;->h:Z

    if-eqz p1, :cond_a

    const-string p1, "Loaded resource from cache"

    invoke-static {p1, p3, p4, v5}, LS00;->c(Ljava/lang/String;JLY00;)V

    :cond_a
    return-object v2

    :cond_b
    :goto_4
    return-object v0

    :catchall_1
    move-exception v0

    move-object v6, p0

    :goto_5
    move-object p1, v0

    :try_start_5
    monitor-exit v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw p1

    :catchall_2
    move-exception v0

    goto :goto_5

    :catchall_3
    move-exception v0

    move-object v6, p0

    :goto_6
    move-object p1, v0

    :goto_7
    :try_start_6
    monitor-exit p2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    throw p1

    :catchall_4
    move-exception v0

    goto :goto_6
.end method

.method public final declared-synchronized d(LW00;LKF0;La10;)V
    .locals 1

    monitor-enter p0

    if-eqz p3, :cond_0

    :try_start_0
    iget-boolean v0, p3, La10;->a:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, LS00;->g:LTs;

    invoke-virtual {v0, p2, p3}, LTs;->O(LKF0;La10;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    :goto_0
    iget-object p3, p0, LS00;->a:LQ71;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p3, p3, LQ71;->a:Ljava/lang/Object;

    check-cast p3, Ljava/util/HashMap;

    invoke-virtual {p3, p2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p3, p2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_1
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final e(LKF0;La10;)V
    .locals 3

    iget-object v0, p0, LS00;->g:LTs;

    monitor-enter v0

    :try_start_0
    iget-object v1, v0, LTs;->c:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashMap;

    invoke-virtual {v1, p1}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LX3;

    if-eqz v1, :cond_0

    const/4 v2, 0x0

    iput-object v2, v1, LX3;->c:LJH1;

    invoke-virtual {v1}, Ljava/lang/ref/Reference;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_0
    monitor-exit v0

    iget-boolean v0, p2, La10;->a:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LS00;->c:LbV0;

    invoke-virtual {v0, p1, p2}, LXU0;->f(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJH1;

    return-void

    :cond_1
    iget-object p1, p0, LS00;->e:LOp;

    const/4 v0, 0x0

    invoke-virtual {p1, p2, v0}, LOp;->u(LJH1;Z)V

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final g(Lvh0;Ljava/lang/Object;LKF0;IILjava/lang/Class;Ljava/lang/Class;Lbs1;LnU;Ljava/util/Map;ZZLBg1;ZZLWU1;Ljava/util/concurrent/Executor;LY00;J)LjU;
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    move-object/from16 v6, p8

    move-object/from16 v7, p9

    move-object/from16 v8, p13

    move-object/from16 v9, p16

    move-object/from16 v10, p17

    move-object/from16 v11, p18

    move-wide/from16 v12, p19

    iget-object v14, v1, LS00;->a:LQ71;

    iget-object v14, v14, LQ71;->a:Ljava/lang/Object;

    check-cast v14, Ljava/util/HashMap;

    invoke-virtual {v14, v11}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LW00;

    if-eqz v14, :cond_1

    invoke-virtual {v14, v9, v10}, LW00;->a(LWU1;Ljava/util/concurrent/Executor;)V

    sget-boolean v0, LS00;->h:Z

    if-eqz v0, :cond_0

    const-string v0, "Added to existing load"

    invoke-static {v0, v12, v13, v11}, LS00;->c(Ljava/lang/String;JLY00;)V

    :cond_0
    new-instance v0, LjU;

    invoke-direct {v0, v1, v9, v14}, LjU;-><init>(LS00;LWU1;LW00;)V

    return-object v0

    :cond_1
    iget-object v14, v1, LS00;->d:LOk;

    iget-object v14, v14, LOk;->g:Ljava/lang/Object;

    check-cast v14, LjU;

    invoke-virtual {v14}, LjU;->b()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LW00;

    monitor-enter v14

    :try_start_0
    iput-object v11, v14, LW00;->k:LY00;

    move/from16 v15, p14

    iput-boolean v15, v14, LW00;->l:Z

    move/from16 v15, p15

    iput-boolean v15, v14, LW00;->m:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    monitor-exit v14

    iget-object v15, v1, LS00;->f:LH9;

    iget-object v12, v15, LH9;->d:Ljava/lang/Object;

    check-cast v12, LjU;

    invoke-virtual {v12}, LjU;->b()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, LyM;

    iget v13, v15, LH9;->b:I

    add-int/lit8 v9, v13, 0x1

    iput v9, v15, LH9;->b:I

    iget-object v9, v12, LyM;->a:LvM;

    iget-object v15, v12, LyM;->d:Lvy2;

    iput-object v0, v9, LvM;->c:Lvh0;

    iput-object v2, v9, LvM;->d:Ljava/lang/Object;

    iput-object v3, v9, LvM;->n:LKF0;

    iput v4, v9, LvM;->e:I

    iput v5, v9, LvM;->f:I

    iput-object v7, v9, LvM;->p:LnU;

    move-object/from16 v10, p6

    iput-object v10, v9, LvM;->g:Ljava/lang/Class;

    iput-object v15, v9, LvM;->h:Lvy2;

    move-object/from16 v10, p7

    iput-object v10, v9, LvM;->k:Ljava/lang/Class;

    iput-object v6, v9, LvM;->o:Lbs1;

    iput-object v8, v9, LvM;->i:LBg1;

    move-object/from16 v10, p10

    iput-object v10, v9, LvM;->j:Ljava/util/Map;

    move/from16 v10, p11

    iput-boolean v10, v9, LvM;->q:Z

    move/from16 v10, p12

    iput-boolean v10, v9, LvM;->r:Z

    iput-object v0, v12, LyM;->h:Lvh0;

    iput-object v3, v12, LyM;->i:LKF0;

    iput-object v6, v12, LyM;->j:Lbs1;

    iput-object v11, v12, LyM;->k:LY00;

    iput v4, v12, LyM;->l:I

    iput v5, v12, LyM;->m:I

    iput-object v7, v12, LyM;->n:LnU;

    iput-object v8, v12, LyM;->o:LBg1;

    iput-object v14, v12, LyM;->p:LW00;

    iput v13, v12, LyM;->q:I

    const/4 v3, 0x1

    iput v3, v12, LyM;->F:I

    iput-object v2, v12, LyM;->s:Ljava/lang/Object;

    iget-object v0, v0, Lvh0;->h:LAh0;

    iput-object v0, v12, LyM;->t:LAh0;

    sget-object v0, LyM;->H:Lyg1;

    invoke-virtual {v8, v0}, LBg1;->a(Lyg1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/function/Supplier;

    iput-object v0, v12, LyM;->u:Ljava/util/function/Supplier;

    iget-object v0, v1, LS00;->a:LQ71;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, v0, LQ71;->a:Ljava/lang/Object;

    check-cast v0, Ljava/util/HashMap;

    invoke-virtual {v0, v11, v14}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object/from16 v9, p16

    move-object/from16 v10, p17

    invoke-virtual {v14, v9, v10}, LW00;->a(LWU1;Ljava/util/concurrent/Executor;)V

    monitor-enter v14

    :try_start_1
    iput-object v12, v14, LW00;->t:LyM;

    invoke-virtual {v12, v3}, LyM;->h(I)I

    move-result v0

    const/4 v2, 0x2

    if-eq v0, v2, :cond_4

    const/4 v2, 0x3

    if-ne v0, v2, :cond_2

    goto :goto_0

    :cond_2
    iget-boolean v0, v14, LW00;->m:Z

    if-eqz v0, :cond_3

    iget-object v0, v14, LW00;->i:Lzh0;

    goto :goto_1

    :cond_3
    iget-object v0, v14, LW00;->h:Lzh0;

    goto :goto_1

    :cond_4
    :goto_0
    iget-object v0, v14, LW00;->g:Lzh0;

    :goto_1
    invoke-virtual {v0, v12}, Lzh0;->execute(Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit v14

    sget-boolean v0, LS00;->h:Z

    if-eqz v0, :cond_5

    const-string v0, "Started new load"

    move-wide/from16 v12, p19

    invoke-static {v0, v12, v13, v11}, LS00;->c(Ljava/lang/String;JLY00;)V

    :cond_5
    new-instance v0, LjU;

    invoke-direct {v0, v1, v9, v14}, LjU;-><init>(LS00;LWU1;LW00;)V

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v14
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception v0

    :try_start_3
    monitor-exit v14
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0
.end method
