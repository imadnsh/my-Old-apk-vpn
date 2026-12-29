.class public final Let1;
.super LAm;
.source "SourceFile"


# instance fields
.field public final h:LMJ;

.field public final i:LWX0;

.field public final j:LvX;

.field public final k:LXO;

.field public final l:I

.field public m:Z

.field public n:J

.field public o:Z

.field public p:Z

.field public q:Lud2;

.field public r:Landroidx/media3/common/MediaItem;


# direct methods
.method public constructor <init>(Landroidx/media3/common/MediaItem;LMJ;LWX0;LvX;LXO;I)V
    .locals 0

    invoke-direct {p0}, LAm;-><init>()V

    iput-object p1, p0, Let1;->r:Landroidx/media3/common/MediaItem;

    iput-object p2, p0, Let1;->h:LMJ;

    iput-object p3, p0, Let1;->i:LWX0;

    iput-object p4, p0, Let1;->j:LvX;

    iput-object p5, p0, Let1;->k:LXO;

    iput p6, p0, Let1;->l:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Let1;->m:Z

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Let1;->n:J

    return-void
.end method


# virtual methods
.method public final declared-synchronized a()Landroidx/media3/common/MediaItem;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Let1;->r:Landroidx/media3/common/MediaItem;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final declared-synchronized b(Landroidx/media3/common/MediaItem;)V
    .locals 0

    monitor-enter p0

    :try_start_0
    iput-object p1, p0, Let1;->r:Landroidx/media3/common/MediaItem;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final c(LrY0;LQM;J)LmY0;
    .locals 14

    iget-object v1, p0, Let1;->h:LMJ;

    invoke-interface {v1}, LMJ;->createDataSource()LOJ;

    move-result-object v2

    iget-object v1, p0, Let1;->q:Lud2;

    if-eqz v1, :cond_0

    invoke-interface {v2, v1}, LOJ;->addTransferListener(Lud2;)V

    :cond_0
    invoke-virtual {p0}, Let1;->a()Landroidx/media3/common/MediaItem;

    move-result-object v1

    iget-object v1, v1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/MediaItem$LocalConfiguration;

    new-instance v3, Lbt1;

    iget-object v4, v1, Landroidx/media3/common/MediaItem$LocalConfiguration;->uri:Landroid/net/Uri;

    iget-object v5, p0, LAm;->g:Lup1;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lup1;

    iget-object v5, p0, Let1;->i:LWX0;

    iget-object v5, v5, LWX0;->b:Ljava/lang/Object;

    check-cast v5, Ls50;

    move-object v6, v3

    new-instance v3, LHS;

    const/4 v7, 0x0

    invoke-direct {v3, v5, v7}, LHS;-><init>(Ljava/lang/Object;Z)V

    new-instance v5, LrX;

    iget-object v7, p0, LAm;->d:LrX;

    iget-object v7, v7, LrX;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v9, 0x0

    invoke-direct {v5, v7, v9, p1}, LrX;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    new-instance v7, LwY0;

    iget-object v10, p0, LAm;->c:LwY0;

    iget-object v10, v10, LwY0;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v7, v10, v9, p1}, LwY0;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    iget-object v10, v1, Landroidx/media3/common/MediaItem$LocalConfiguration;->customCacheKey:Ljava/lang/String;

    iget-wide v0, v1, Landroidx/media3/common/MediaItem$LocalConfiguration;->imageDurationMs:J

    invoke-static {v0, v1}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v12

    move-object v1, v4

    iget-object v4, p0, Let1;->j:LvX;

    move-object v0, v6

    iget-object v6, p0, Let1;->k:LXO;

    iget v11, p0, Let1;->l:I

    move-object v8, p0

    move-object/from16 v9, p2

    invoke-direct/range {v0 .. v13}, Lbt1;-><init>(Landroid/net/Uri;LOJ;LHS;LvX;LrX;LXO;LwY0;Let1;LQM;Ljava/lang/String;IJ)V

    return-object v0
.end method

.method public final d()V
    .locals 0

    return-void
.end method

.method public final g(Landroidx/media3/common/MediaItem;)Z
    .locals 5

    invoke-virtual {p0}, Let1;->a()Landroidx/media3/common/MediaItem;

    move-result-object v0

    iget-object v0, v0, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/MediaItem$LocalConfiguration;

    iget-object p1, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    if-eqz p1, :cond_0

    iget-object v1, p1, Landroidx/media3/common/MediaItem$LocalConfiguration;->uri:Landroid/net/Uri;

    iget-object v2, v0, Landroidx/media3/common/MediaItem$LocalConfiguration;->uri:Landroid/net/Uri;

    invoke-virtual {v1, v2}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-wide v1, p1, Landroidx/media3/common/MediaItem$LocalConfiguration;->imageDurationMs:J

    iget-wide v3, v0, Landroidx/media3/common/MediaItem$LocalConfiguration;->imageDurationMs:J

    cmp-long v1, v1, v3

    if-nez v1, :cond_0

    iget-object p1, p1, Landroidx/media3/common/MediaItem$LocalConfiguration;->customCacheKey:Ljava/lang/String;

    iget-object v0, v0, Landroidx/media3/common/MediaItem$LocalConfiguration;->customCacheKey:Ljava/lang/String;

    invoke-static {p1, v0}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final h(LmY0;)V
    .locals 7

    check-cast p1, Lbt1;

    iget-boolean v0, p1, Lbt1;->w:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p1, Lbt1;->t:[LnL1;

    array-length v2, v0

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, v0, v3

    invoke-virtual {v4}, LnL1;->g()V

    iget-object v5, v4, LnL1;->h:LoX;

    if-eqz v5, :cond_0

    iget-object v6, v4, LnL1;->e:LrX;

    invoke-interface {v5, v6}, LoX;->d(LrX;)V

    iput-object v1, v4, LnL1;->h:LoX;

    iput-object v1, v4, LnL1;->g:Landroidx/media3/common/Format;

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_1
    iget-object v0, p1, Lbt1;->l:LHS;

    invoke-virtual {v0, p1}, LHS;->P(LhQ0;)V

    iget-object v0, p1, Lbt1;->q:Landroid/os/Handler;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iput-object v1, p1, Lbt1;->r:LlY0;

    const/4 v0, 0x1

    iput-boolean v0, p1, Lbt1;->N:Z

    return-void
.end method

.method public final p(Lud2;)V
    .locals 2

    iput-object p1, p0, Let1;->q:Lud2;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Looper;

    iget-object v0, p0, LAm;->g:Lup1;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lup1;

    iget-object v1, p0, Let1;->j:LvX;

    invoke-interface {v1, p1, v0}, LvX;->b(Landroid/os/Looper;Lup1;)V

    invoke-interface {v1}, LvX;->prepare()V

    invoke-virtual {p0}, Let1;->v()V

    return-void
.end method

.method public final s()V
    .locals 1

    iget-object v0, p0, Let1;->j:LvX;

    invoke-interface {v0}, LvX;->release()V

    return-void
.end method

.method public final v()V
    .locals 20

    move-object/from16 v0, p0

    new-instance v1, LRU1;

    iget-wide v6, v0, Let1;->n:J

    iget-boolean v14, v0, Let1;->o:Z

    iget-boolean v2, v0, Let1;->p:Z

    invoke-virtual {v0}, Let1;->a()Landroidx/media3/common/MediaItem;

    move-result-object v3

    if-eqz v2, :cond_0

    iget-object v2, v3, Landroidx/media3/common/MediaItem;->liveConfiguration:Landroidx/media3/common/MediaItem$LiveConfiguration;

    :goto_0
    move-object/from16 v19, v2

    move-object/from16 v18, v3

    goto :goto_1

    :cond_0
    const/4 v2, 0x0

    goto :goto_0

    :goto_1
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    const-wide/16 v10, 0x0

    const-wide/16 v12, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    move-wide v8, v6

    invoke-direct/range {v1 .. v19}, LRU1;-><init>(JJJJJJZZZLW81;Landroidx/media3/common/MediaItem;Landroidx/media3/common/MediaItem$LiveConfiguration;)V

    iget-boolean v2, v0, Let1;->m:Z

    if-eqz v2, :cond_1

    new-instance v2, Lct1;

    invoke-direct {v2, v1}, LLc0;-><init>(Landroidx/media3/common/Timeline;)V

    move-object v1, v2

    :cond_1
    invoke-virtual {v0, v1}, LAm;->q(Landroidx/media3/common/Timeline;)V

    return-void
.end method

.method public final w(JZZ)V
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, p1, v0

    if-nez v0, :cond_0

    iget-wide p1, p0, Let1;->n:J

    :cond_0
    iget-boolean v0, p0, Let1;->m:Z

    if-nez v0, :cond_1

    iget-wide v0, p0, Let1;->n:J

    cmp-long v0, v0, p1

    if-nez v0, :cond_1

    iget-boolean v0, p0, Let1;->o:Z

    if-ne v0, p3, :cond_1

    iget-boolean v0, p0, Let1;->p:Z

    if-ne v0, p4, :cond_1

    return-void

    :cond_1
    iput-wide p1, p0, Let1;->n:J

    iput-boolean p3, p0, Let1;->o:Z

    iput-boolean p4, p0, Let1;->p:Z

    const/4 p1, 0x0

    iput-boolean p1, p0, Let1;->m:Z

    invoke-virtual {p0}, Let1;->v()V

    return-void
.end method
