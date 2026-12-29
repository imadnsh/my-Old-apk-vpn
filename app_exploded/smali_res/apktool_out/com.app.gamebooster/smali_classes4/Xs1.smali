.class public final LXs1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LeQ0;


# instance fields
.field public final a:Landroid/net/Uri;

.field public final b:LI02;

.field public final c:LHS;

.field public final d:Lbt1;

.field public final e:Landroidx/media3/common/util/ConditionVariable;

.field public final f:LE80;

.field public volatile g:Z

.field public h:Z

.field public i:J

.field public j:LSJ;

.field public k:LYc2;

.field public l:Z

.field public final synthetic m:Lbt1;


# direct methods
.method public constructor <init>(Lbt1;Landroid/net/Uri;LOJ;LHS;Lbt1;Landroidx/media3/common/util/ConditionVariable;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXs1;->m:Lbt1;

    iput-object p2, p0, LXs1;->a:Landroid/net/Uri;

    new-instance p1, LI02;

    invoke-direct {p1, p3}, LI02;-><init>(LOJ;)V

    iput-object p1, p0, LXs1;->b:LI02;

    iput-object p4, p0, LXs1;->c:LHS;

    iput-object p5, p0, LXs1;->d:Lbt1;

    iput-object p6, p0, LXs1;->e:Landroidx/media3/common/util/ConditionVariable;

    new-instance p1, LE80;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LXs1;->f:LE80;

    const/4 p1, 0x1

    iput-boolean p1, p0, LXs1;->h:Z

    sget-object p1, LYP0;->b:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    const-wide/16 p1, 0x0

    invoke-virtual {p0, p1, p2}, LXs1;->b(J)LSJ;

    move-result-object p1

    iput-object p1, p0, LXs1;->j:LSJ;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, LXs1;->g:Z

    return-void
.end method

.method public final b(J)LSJ;
    .locals 14

    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    iget-object v0, p0, LXs1;->m:Lbt1;

    iget-object v12, v0, Lbt1;->i:Ljava/lang/String;

    sget-object v7, Lbt1;->O:Ljava/util/Map;

    const-string v0, "The uri must be set."

    iget-object v2, p0, LXs1;->a:Landroid/net/Uri;

    invoke-static {v2, v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v1, LSJ;

    const-wide/16 v3, 0x0

    const/4 v5, 0x1

    const/4 v6, 0x0

    const-wide/16 v10, -0x1

    const/4 v13, 0x6

    move-wide v8, p1

    invoke-direct/range {v1 .. v13}, LSJ;-><init>(Landroid/net/Uri;JI[BLjava/util/Map;JJLjava/lang/String;I)V

    return-object v1
.end method

.method public final load()V
    .locals 15

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-nez v1, :cond_c

    iget-boolean v2, p0, LXs1;->g:Z

    if-nez v2, :cond_c

    const-wide/16 v2, -0x1

    const/4 v4, 0x1

    :try_start_0
    iget-object v5, p0, LXs1;->f:LE80;

    iget-wide v10, v5, LE80;->a:J

    invoke-virtual {p0, v10, v11}, LXs1;->b(J)LSJ;

    move-result-object v5

    iput-object v5, p0, LXs1;->j:LSJ;

    iget-object v6, p0, LXs1;->b:LI02;

    invoke-virtual {v6, v5}, LI02;->open(LSJ;)J

    move-result-wide v5

    iget-boolean v7, p0, LXs1;->g:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v7, :cond_2

    if-ne v1, v4, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LXs1;->c:LHS;

    invoke-virtual {v0}, LHS;->D()J

    move-result-wide v0

    cmp-long v0, v0, v2

    if-eqz v0, :cond_1

    iget-object v0, p0, LXs1;->f:LE80;

    iget-object v1, p0, LXs1;->c:LHS;

    invoke-virtual {v1}, LHS;->D()J

    move-result-wide v1

    iput-wide v1, v0, LE80;->a:J

    :cond_1
    :goto_1
    iget-object v0, p0, LXs1;->b:LI02;

    invoke-static {v0}, LQF0;->s(LOJ;)V

    return-void

    :cond_2
    cmp-long v7, v5, v2

    if-eqz v7, :cond_3

    add-long/2addr v5, v10

    :try_start_1
    iget-object v7, p0, LXs1;->m:Lbt1;

    iget-object v8, v7, Lbt1;->q:Landroid/os/Handler;

    new-instance v9, LVs1;

    const/4 v12, 0x0

    invoke-direct {v9, v7, v12}, LVs1;-><init>(Lbt1;I)V

    invoke-virtual {v8, v9}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_3
    move-wide v12, v5

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_7

    :goto_2
    iget-object v5, p0, LXs1;->m:Lbt1;

    iget-object v6, p0, LXs1;->b:LI02;

    iget-object v6, v6, LI02;->a:LOJ;

    invoke-interface {v6}, LOJ;->getResponseHeaders()Ljava/util/Map;

    move-result-object v6

    invoke-static {v6}, Lxq0;->a(Ljava/util/Map;)Lxq0;

    move-result-object v6

    iput-object v6, v5, Lbt1;->s:Lxq0;

    iget-object v5, p0, LXs1;->b:LI02;

    iget-object v6, p0, LXs1;->m:Lbt1;

    iget-object v6, v6, Lbt1;->s:Lxq0;

    if-eqz v6, :cond_4

    iget v6, v6, Lxq0;->f:I

    const/4 v7, -0x1

    if-eq v6, v7, :cond_4

    new-instance v7, Lvq0;

    invoke-direct {v7, v5, v6, p0}, Lvq0;-><init>(LOJ;ILXs1;)V

    iget-object v5, p0, LXs1;->m:Lbt1;

    new-instance v6, LZs1;

    invoke-direct {v6, v0, v4}, LZs1;-><init>(IZ)V

    invoke-virtual {v5, v6}, Lbt1;->B(LZs1;)LYc2;

    move-result-object v5

    iput-object v5, p0, LXs1;->k:LYc2;

    sget-object v6, Lbt1;->P:Landroidx/media3/common/Format;

    invoke-interface {v5, v6}, LYc2;->c(Landroidx/media3/common/Format;)V

    goto :goto_3

    :cond_4
    move-object v7, v5

    :goto_3
    iget-object v6, p0, LXs1;->c:LHS;

    iget-object v8, p0, LXs1;->a:Landroid/net/Uri;

    iget-object v5, p0, LXs1;->b:LI02;

    iget-object v5, v5, LI02;->a:LOJ;

    invoke-interface {v5}, LOJ;->getResponseHeaders()Ljava/util/Map;

    move-result-object v9

    iget-object v14, p0, LXs1;->d:Lbt1;

    invoke-virtual/range {v6 .. v14}, LHS;->H(LOJ;Landroid/net/Uri;Ljava/util/Map;JJLbt1;)V

    iget-object v5, p0, LXs1;->m:Lbt1;

    iget-object v5, v5, Lbt1;->s:Lxq0;

    if-eqz v5, :cond_6

    iget-object v5, p0, LXs1;->c:LHS;

    iget-object v5, v5, LHS;->b:Ljava/lang/Object;

    check-cast v5, Lo50;

    if-nez v5, :cond_5

    goto :goto_4

    :cond_5
    invoke-interface {v5}, Lo50;->e()Lo50;

    move-result-object v5

    instance-of v6, v5, Lv21;

    if-eqz v6, :cond_6

    check-cast v5, Lv21;

    iput-boolean v4, v5, Lv21;->q:Z

    :cond_6
    :goto_4
    iget-boolean v5, p0, LXs1;->h:Z

    if-eqz v5, :cond_7

    iget-object v5, p0, LXs1;->c:LHS;

    iget-wide v6, p0, LXs1;->i:J

    iget-object v5, v5, LHS;->b:Ljava/lang/Object;

    check-cast v5, Lo50;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lo50;

    invoke-interface {v5, v10, v11, v6, v7}, Lo50;->c(JJ)V

    iput-boolean v0, p0, LXs1;->h:Z

    :cond_7
    :goto_5
    if-nez v1, :cond_8

    iget-boolean v5, p0, LXs1;->g:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v5, :cond_8

    :try_start_2
    iget-object v5, p0, LXs1;->e:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v5}, Landroidx/media3/common/util/ConditionVariable;->block()V
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v5, p0, LXs1;->c:LHS;

    iget-object v6, p0, LXs1;->f:LE80;

    iget-object v7, v5, LHS;->b:Ljava/lang/Object;

    check-cast v7, Lo50;

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lo50;

    iget-object v5, v5, LHS;->c:Ljava/lang/Object;

    check-cast v5, LiO;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lp50;

    invoke-interface {v7, v5, v6}, Lo50;->a(Lp50;LE80;)I

    move-result v1

    iget-object v5, p0, LXs1;->c:LHS;

    invoke-virtual {v5}, LHS;->D()J

    move-result-wide v5

    iget-object v7, p0, LXs1;->m:Lbt1;

    iget-wide v7, v7, Lbt1;->j:J

    add-long/2addr v7, v10

    cmp-long v7, v5, v7

    if-lez v7, :cond_7

    iget-object v7, p0, LXs1;->e:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v7}, Landroidx/media3/common/util/ConditionVariable;->close()Z

    iget-object v7, p0, LXs1;->m:Lbt1;

    iget-object v8, v7, Lbt1;->q:Landroid/os/Handler;

    iget-object v7, v7, Lbt1;->p:LVs1;

    invoke-virtual {v8, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    move-wide v10, v5

    goto :goto_5

    :catch_0
    new-instance v0, Ljava/io/InterruptedIOException;

    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_8
    if-ne v1, v4, :cond_9

    move v1, v0

    goto :goto_6

    :cond_9
    iget-object v4, p0, LXs1;->c:LHS;

    invoke-virtual {v4}, LHS;->D()J

    move-result-wide v4

    cmp-long v2, v4, v2

    if-eqz v2, :cond_a

    iget-object v2, p0, LXs1;->f:LE80;

    iget-object v3, p0, LXs1;->c:LHS;

    invoke-virtual {v3}, LHS;->D()J

    move-result-wide v3

    iput-wide v3, v2, LE80;->a:J

    :cond_a
    :goto_6
    iget-object v2, p0, LXs1;->b:LI02;

    invoke-static {v2}, LQF0;->s(LOJ;)V

    goto/16 :goto_0

    :goto_7
    if-eq v1, v4, :cond_b

    iget-object v1, p0, LXs1;->c:LHS;

    invoke-virtual {v1}, LHS;->D()J

    move-result-wide v4

    cmp-long v1, v4, v2

    if-eqz v1, :cond_b

    iget-object v1, p0, LXs1;->f:LE80;

    iget-object v2, p0, LXs1;->c:LHS;

    invoke-virtual {v2}, LHS;->D()J

    move-result-wide v2

    iput-wide v2, v1, LE80;->a:J

    :cond_b
    iget-object v1, p0, LXs1;->b:LI02;

    invoke-static {v1}, LQF0;->s(LOJ;)V

    throw v0

    :cond_c
    return-void
.end method
