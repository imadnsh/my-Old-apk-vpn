.class public final Lzk0;
.super LAm;
.source "SourceFile"


# instance fields
.field public final h:Lqk0;

.field public final i:LtO;

.field public final j:LyV0;

.field public final k:LvX;

.field public final l:LXO;

.field public final m:Z

.field public final n:I

.field public final o:LxO;

.field public final p:J

.field public q:Landroidx/media3/common/MediaItem$LiveConfiguration;

.field public r:Lud2;

.field public s:Landroidx/media3/common/MediaItem;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "media3.exoplayer.hls"

    invoke-static {v0}, Landroidx/media3/common/MediaLibraryInfo;->registerModule(Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Landroidx/media3/common/MediaItem;LtO;Lqk0;LyV0;LvX;LXO;LxO;JZI)V
    .locals 0

    invoke-direct {p0}, LAm;-><init>()V

    iput-object p1, p0, Lzk0;->s:Landroidx/media3/common/MediaItem;

    iget-object p1, p1, Landroidx/media3/common/MediaItem;->liveConfiguration:Landroidx/media3/common/MediaItem$LiveConfiguration;

    iput-object p1, p0, Lzk0;->q:Landroidx/media3/common/MediaItem$LiveConfiguration;

    iput-object p2, p0, Lzk0;->i:LtO;

    iput-object p3, p0, Lzk0;->h:Lqk0;

    iput-object p4, p0, Lzk0;->j:LyV0;

    iput-object p5, p0, Lzk0;->k:LvX;

    iput-object p6, p0, Lzk0;->l:LXO;

    iput-object p7, p0, Lzk0;->o:LxO;

    iput-wide p8, p0, Lzk0;->p:J

    iput-boolean p10, p0, Lzk0;->m:Z

    iput p11, p0, Lzk0;->n:I

    return-void
.end method

.method public static v(JLjava/util/List;)Ltk0;
    .locals 6

    const/4 v0, 0x0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p2}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_2

    invoke-interface {p2, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ltk0;

    iget-wide v3, v2, Lwk0;->e:J

    cmp-long v5, v3, p0

    if-gtz v5, :cond_0

    iget-boolean v5, v2, Ltk0;->l:Z

    if-eqz v5, :cond_0

    move-object v0, v2

    goto :goto_1

    :cond_0
    cmp-long v2, v3, p0

    if-lez v2, :cond_1

    goto :goto_2

    :cond_1
    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_2
    :goto_2
    return-object v0
.end method


# virtual methods
.method public final declared-synchronized a()Landroidx/media3/common/MediaItem;
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lzk0;->s:Landroidx/media3/common/MediaItem;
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
    iput-object p1, p0, Lzk0;->s:Landroidx/media3/common/MediaItem;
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

    new-instance v8, LwY0;

    iget-object v0, p0, LAm;->c:LwY0;

    iget-object v0, v0, LwY0;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v1, 0x0

    invoke-direct {v8, v0, v1, p1}, LwY0;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    new-instance v6, LrX;

    iget-object v0, p0, LAm;->d:LrX;

    iget-object v0, v0, LrX;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v6, v0, v1, p1}, LrX;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    new-instance v0, Lsk0;

    iget-object v4, p0, Lzk0;->r:Lud2;

    iget-object p1, p0, LAm;->g:Lup1;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    move-object v13, p1

    check-cast v13, Lup1;

    iget-object v1, p0, Lzk0;->h:Lqk0;

    iget-object v2, p0, Lzk0;->o:LxO;

    iget-object v3, p0, Lzk0;->i:LtO;

    iget-object v5, p0, Lzk0;->k:LvX;

    iget-object v7, p0, Lzk0;->l:LXO;

    iget-object v10, p0, Lzk0;->j:LyV0;

    iget-boolean v11, p0, Lzk0;->m:Z

    iget v12, p0, Lzk0;->n:I

    move-object/from16 v9, p2

    invoke-direct/range {v0 .. v13}, Lsk0;-><init>(Lqk0;LxO;LtO;Lud2;LvX;LrX;LXO;LwY0;LQM;LyV0;ZILup1;)V

    return-object v0
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, Lzk0;->o:LxO;

    iget-object v1, v0, LxO;->g:LHS;

    if-eqz v1, :cond_2

    iget-object v2, v1, LHS;->c:Ljava/lang/Object;

    check-cast v2, Ljava/io/IOException;

    if-nez v2, :cond_1

    iget-object v1, v1, LHS;->b:Ljava/lang/Object;

    check-cast v1, LdQ0;

    if-eqz v1, :cond_2

    iget v2, v1, LdQ0;->a:I

    iget-object v3, v1, LdQ0;->e:Ljava/io/IOException;

    if-eqz v3, :cond_2

    iget v1, v1, LdQ0;->f:I

    if-gt v1, v2, :cond_0

    goto :goto_0

    :cond_0
    throw v3

    :cond_1
    throw v2

    :cond_2
    :goto_0
    iget-object v1, v0, LxO;->k:Landroid/net/Uri;

    if-eqz v1, :cond_7

    iget-object v0, v0, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LwO;

    iget-object v1, v0, LwO;->b:LHS;

    iget-object v2, v1, LHS;->c:Ljava/lang/Object;

    check-cast v2, Ljava/io/IOException;

    if-nez v2, :cond_6

    iget-object v1, v1, LHS;->b:Ljava/lang/Object;

    check-cast v1, LdQ0;

    if-eqz v1, :cond_4

    iget v2, v1, LdQ0;->a:I

    iget-object v3, v1, LdQ0;->e:Ljava/io/IOException;

    if-eqz v3, :cond_4

    iget v1, v1, LdQ0;->f:I

    if-gt v1, v2, :cond_3

    goto :goto_1

    :cond_3
    throw v3

    :cond_4
    :goto_1
    iget-object v0, v0, LwO;->j:Ljava/io/IOException;

    if-nez v0, :cond_5

    goto :goto_2

    :cond_5
    throw v0

    :cond_6
    throw v2

    :cond_7
    :goto_2
    return-void
.end method

.method public final g(Landroidx/media3/common/MediaItem;)Z
    .locals 5

    invoke-virtual {p0}, Lzk0;->a()Landroidx/media3/common/MediaItem;

    move-result-object v0

    iget-object v1, v0, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/MediaItem$LocalConfiguration;

    iget-object v2, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    if-eqz v2, :cond_0

    iget-object v3, v2, Landroidx/media3/common/MediaItem$LocalConfiguration;->uri:Landroid/net/Uri;

    iget-object v4, v1, Landroidx/media3/common/MediaItem$LocalConfiguration;->uri:Landroid/net/Uri;

    invoke-virtual {v3, v4}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v3, v2, Landroidx/media3/common/MediaItem$LocalConfiguration;->streamKeys:Ljava/util/List;

    iget-object v4, v1, Landroidx/media3/common/MediaItem$LocalConfiguration;->streamKeys:Ljava/util/List;

    invoke-interface {v3, v4}, Ljava/util/List;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    iget-object v2, v2, Landroidx/media3/common/MediaItem$LocalConfiguration;->drmConfiguration:Landroidx/media3/common/MediaItem$DrmConfiguration;

    iget-object v1, v1, Landroidx/media3/common/MediaItem$LocalConfiguration;->drmConfiguration:Landroidx/media3/common/MediaItem$DrmConfiguration;

    invoke-static {v2, v1}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v0, v0, Landroidx/media3/common/MediaItem;->liveConfiguration:Landroidx/media3/common/MediaItem$LiveConfiguration;

    iget-object p1, p1, Landroidx/media3/common/MediaItem;->liveConfiguration:Landroidx/media3/common/MediaItem$LiveConfiguration;

    invoke-virtual {v0, p1}, Landroidx/media3/common/MediaItem$LiveConfiguration;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final h(LmY0;)V
    .locals 12

    check-cast p1, Lsk0;

    iget-object v0, p1, Lsk0;->b:LxO;

    iget-object v0, v0, LxO;->e:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, p1, Lsk0;->t:[LLk0;

    array-length v1, v0

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    const/4 v4, 0x0

    if-ge v3, v1, :cond_3

    aget-object v5, v0, v3

    iget-boolean v6, v5, LLk0;->D:Z

    if-eqz v6, :cond_1

    iget-object v6, v5, LLk0;->v:[LKk0;

    array-length v7, v6

    move v8, v2

    :goto_1
    if-ge v8, v7, :cond_1

    aget-object v9, v6, v8

    invoke-virtual {v9}, LnL1;->g()V

    iget-object v10, v9, LnL1;->h:LoX;

    if-eqz v10, :cond_0

    iget-object v11, v9, LnL1;->e:LrX;

    invoke-interface {v10, v11}, LoX;->d(LrX;)V

    iput-object v4, v9, LnL1;->h:LoX;

    iput-object v4, v9, LnL1;->g:Landroidx/media3/common/Format;

    :cond_0
    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_1
    iget-object v6, v5, LLk0;->d:Lpk0;

    iget-object v7, v6, Lpk0;->q:Ld40;

    invoke-interface {v7}, Ld40;->o()I

    move-result v7

    iget-object v8, v6, Lpk0;->g:LxO;

    iget-object v9, v6, Lpk0;->e:[Landroid/net/Uri;

    aget-object v7, v9, v7

    iget-object v8, v8, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v8, v7}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LwO;

    if-eqz v7, :cond_2

    iput-boolean v2, v7, LwO;->k:Z

    :cond_2
    iput-object v4, v6, Lpk0;->n:Landroidx/media3/exoplayer/source/BehindLiveWindowException;

    iget-object v6, v5, LLk0;->j:LHS;

    invoke-virtual {v6, v5}, LHS;->P(LhQ0;)V

    iget-object v6, v5, LLk0;->r:Landroid/os/Handler;

    invoke-virtual {v6, v4}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    const/4 v4, 0x1

    iput-boolean v4, v5, LLk0;->H:Z

    iget-object v4, v5, LLk0;->s:Ljava/util/ArrayList;

    invoke-virtual {v4}, Ljava/util/ArrayList;->clear()V

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    iput-object v4, p1, Lsk0;->q:LlY0;

    return-void
.end method

.method public final p(Lud2;)V
    .locals 13

    iput-object p1, p0, Lzk0;->r:Lud2;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object p1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Looper;

    iget-object v0, p0, LAm;->g:Lup1;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lup1;

    iget-object v1, p0, Lzk0;->k:LvX;

    invoke-interface {v1, p1, v0}, LvX;->b(Landroid/os/Looper;Lup1;)V

    invoke-interface {v1}, LvX;->prepare()V

    new-instance v2, LwY0;

    iget-object p1, p0, LAm;->c:LwY0;

    iget-object p1, p1, LwY0;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {v2, p1, v0, v1}, LwY0;-><init>(Ljava/util/concurrent/CopyOnWriteArrayList;ILrY0;)V

    invoke-virtual {p0}, Lzk0;->a()Landroidx/media3/common/MediaItem;

    move-result-object p1

    iget-object p1, p1, Landroidx/media3/common/MediaItem;->localConfiguration:Landroidx/media3/common/MediaItem$LocalConfiguration;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/MediaItem$LocalConfiguration;

    iget-object p1, p1, Landroidx/media3/common/MediaItem$LocalConfiguration;->uri:Landroid/net/Uri;

    iget-object v1, p0, Lzk0;->o:LxO;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Landroidx/media3/common/util/Util;->createHandlerForCurrentLooper()Landroid/os/Handler;

    move-result-object v3

    iput-object v3, v1, LxO;->h:Landroid/os/Handler;

    iput-object v2, v1, LxO;->f:LwY0;

    iput-object p0, v1, LxO;->i:Lzk0;

    new-instance v3, Lam1;

    iget-object v4, v1, LxO;->a:LtO;

    iget-object v4, v4, LtO;->a:LMJ;

    invoke-interface {v4}, LMJ;->createDataSource()LOJ;

    move-result-object v4

    iget-object v5, v1, LxO;->b:LFk0;

    invoke-interface {v5}, LFk0;->n()LZl1;

    move-result-object v5

    invoke-direct {v3, v4, p1, v5}, Lam1;-><init>(LOJ;Landroid/net/Uri;LZl1;)V

    iget-object p1, v1, LxO;->g:LHS;

    if-nez p1, :cond_0

    const/4 v0, 0x1

    :cond_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    new-instance p1, LHS;

    const-string v0, "DefaultHlsPlaylistTracker:MultivariantPlaylist"

    invoke-direct {p1, v0}, LHS;-><init>(Ljava/lang/String;)V

    iput-object p1, v1, LxO;->g:LHS;

    iget-object v0, v1, LxO;->c:LXO;

    iget v4, v3, Lam1;->c:I

    invoke-virtual {v0, v4}, LXO;->b(I)I

    move-result v0

    invoke-virtual {p1, v3, v1, v0}, LHS;->X(LeQ0;LcQ0;I)J

    move-object p1, v3

    new-instance v3, LYP0;

    iget-object p1, p1, Lam1;->b:LSJ;

    invoke-direct {v3, p1}, LYP0;-><init>(LSJ;)V

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v5, -0x1

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-virtual/range {v2 .. v12}, LwY0;->h(LYP0;IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    return-void
.end method

.method public final s()V
    .locals 5

    iget-object v0, p0, Lzk0;->o:LxO;

    const/4 v1, 0x0

    iput-object v1, v0, LxO;->k:Landroid/net/Uri;

    iput-object v1, v0, LxO;->l:Lyk0;

    iput-object v1, v0, LxO;->j:LCk0;

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v2, v0, LxO;->n:J

    iget-object v2, v0, LxO;->g:LHS;

    invoke-virtual {v2, v1}, LHS;->P(LhQ0;)V

    iput-object v1, v0, LxO;->g:LHS;

    iget-object v2, v0, LxO;->d:Ljava/util/HashMap;

    invoke-virtual {v2}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LwO;

    iget-object v4, v4, LwO;->b:LHS;

    invoke-virtual {v4, v1}, LHS;->P(LhQ0;)V

    goto :goto_0

    :cond_0
    iget-object v3, v0, LxO;->h:Landroid/os/Handler;

    invoke-virtual {v3, v1}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iput-object v1, v0, LxO;->h:Landroid/os/Handler;

    invoke-virtual {v2}, Ljava/util/HashMap;->clear()V

    iget-object v0, p0, Lzk0;->k:LvX;

    invoke-interface {v0}, LvX;->release()V

    return-void
.end method

.method public final w(Lyk0;)V
    .locals 39

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-boolean v2, v1, Lyk0;->p:Z

    iget-boolean v3, v1, Lyk0;->g:Z

    iget-object v4, v1, Lyk0;->r:Lns0;

    iget-wide v5, v1, Lyk0;->u:J

    iget-wide v7, v1, Lyk0;->e:J

    iget v9, v1, Lyk0;->d:I

    iget-wide v10, v1, Lyk0;->h:J

    if-eqz v2, :cond_0

    invoke-static {v10, v11}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v14

    move-wide/from16 v19, v14

    goto :goto_0

    :cond_0
    const-wide v19, -0x7fffffffffffffffL    # -4.9E-324

    :goto_0
    const/4 v2, 0x1

    const/4 v14, 0x2

    if-eq v9, v14, :cond_2

    if-ne v9, v2, :cond_1

    goto :goto_1

    :cond_1
    const-wide v17, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_2

    :cond_2
    :goto_1
    move-wide/from16 v17, v19

    :goto_2
    new-instance v15, LW81;

    const-wide v21, -0x7fffffffffffffffL    # -4.9E-324

    iget-object v12, v0, Lzk0;->o:LxO;

    iget-object v13, v12, LxO;->j:LCk0;

    invoke-static {v13}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LCk0;

    const/16 v13, 0x19

    invoke-direct {v15, v13}, LW81;-><init>(I)V

    iget-boolean v13, v12, LxO;->m:Z

    const-wide/16 v23, 0x0

    if-eqz v13, :cond_12

    iget-object v13, v1, Lyk0;->v:Lxk0;

    move-object/from16 v32, v15

    iget-wide v14, v12, LxO;->n:J

    sub-long v25, v10, v14

    iget-boolean v12, v1, Lyk0;->o:Z

    if-eqz v12, :cond_3

    add-long v14, v25, v5

    goto :goto_3

    :cond_3
    move-wide/from16 v14, v21

    :goto_3
    iget-boolean v2, v1, Lyk0;->p:Z

    move/from16 v28, v3

    if-eqz v2, :cond_4

    iget-wide v2, v0, Lzk0;->p:J

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->getNowUnixTimeMs(J)J

    move-result-wide v2

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v2

    add-long/2addr v10, v5

    sub-long/2addr v2, v10

    move-wide/from16 v35, v2

    goto :goto_4

    :cond_4
    move-wide/from16 v35, v23

    :goto_4
    iget-object v2, v0, Lzk0;->q:Landroidx/media3/common/MediaItem$LiveConfiguration;

    iget-wide v2, v2, Landroidx/media3/common/MediaItem$LiveConfiguration;->targetOffsetMs:J

    cmp-long v10, v2, v21

    if-eqz v10, :cond_5

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v2

    :goto_5
    move-wide/from16 v33, v2

    goto :goto_7

    :cond_5
    cmp-long v2, v7, v21

    if-eqz v2, :cond_6

    sub-long v2, v5, v7

    goto :goto_6

    :cond_6
    iget-wide v2, v13, Lxk0;->d:J

    cmp-long v10, v2, v21

    if-eqz v10, :cond_7

    iget-wide v10, v1, Lyk0;->n:J

    cmp-long v10, v10, v21

    if-eqz v10, :cond_7

    goto :goto_6

    :cond_7
    iget-wide v2, v13, Lxk0;->c:J

    cmp-long v10, v2, v21

    if-eqz v10, :cond_8

    goto :goto_6

    :cond_8
    const-wide/16 v2, 0x3

    iget-wide v10, v1, Lyk0;->m:J

    mul-long/2addr v2, v10

    :goto_6
    add-long v2, v2, v35

    goto :goto_5

    :goto_7
    add-long v37, v5, v35

    invoke-static/range {v33 .. v38}, Landroidx/media3/common/util/Util;->constrainValue(JJJ)J

    move-result-wide v2

    invoke-virtual {v0}, Lzk0;->a()Landroidx/media3/common/MediaItem;

    move-result-object v5

    iget-object v5, v5, Landroidx/media3/common/MediaItem;->liveConfiguration:Landroidx/media3/common/MediaItem$LiveConfiguration;

    iget v6, v5, Landroidx/media3/common/MediaItem$LiveConfiguration;->minPlaybackSpeed:F

    const v10, -0x800001

    cmpl-float v6, v6, v10

    const/4 v11, 0x0

    if-nez v6, :cond_9

    iget v5, v5, Landroidx/media3/common/MediaItem$LiveConfiguration;->maxPlaybackSpeed:F

    cmpl-float v5, v5, v10

    if-nez v5, :cond_9

    iget-wide v5, v13, Lxk0;->c:J

    cmp-long v5, v5, v21

    if-nez v5, :cond_9

    iget-wide v5, v13, Lxk0;->d:J

    cmp-long v5, v5, v21

    if-nez v5, :cond_9

    const/4 v5, 0x1

    goto :goto_8

    :cond_9
    move v5, v11

    :goto_8
    new-instance v6, Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;

    invoke-direct {v6}, Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;-><init>()V

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v2

    invoke-virtual {v6, v2, v3}, Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;->setTargetOffsetMs(J)Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;

    move-result-object v2

    const/high16 v3, 0x3f800000    # 1.0f

    if-eqz v5, :cond_a

    move v6, v3

    goto :goto_9

    :cond_a
    iget-object v6, v0, Lzk0;->q:Landroidx/media3/common/MediaItem$LiveConfiguration;

    iget v6, v6, Landroidx/media3/common/MediaItem$LiveConfiguration;->minPlaybackSpeed:F

    :goto_9
    invoke-virtual {v2, v6}, Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;->setMinPlaybackSpeed(F)Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;

    move-result-object v2

    if-eqz v5, :cond_b

    goto :goto_a

    :cond_b
    iget-object v3, v0, Lzk0;->q:Landroidx/media3/common/MediaItem$LiveConfiguration;

    iget v3, v3, Landroidx/media3/common/MediaItem$LiveConfiguration;->maxPlaybackSpeed:F

    :goto_a
    invoke-virtual {v2, v3}, Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;->setMaxPlaybackSpeed(F)Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/media3/common/MediaItem$LiveConfiguration$Builder;->build()Landroidx/media3/common/MediaItem$LiveConfiguration;

    move-result-object v2

    iput-object v2, v0, Lzk0;->q:Landroidx/media3/common/MediaItem$LiveConfiguration;

    cmp-long v3, v7, v21

    if-eqz v3, :cond_c

    goto :goto_b

    :cond_c
    iget-wide v2, v2, Landroidx/media3/common/MediaItem$LiveConfiguration;->targetOffsetMs:J

    invoke-static {v2, v3}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v2

    sub-long v7, v37, v2

    :goto_b
    if-eqz v28, :cond_d

    move-wide/from16 v23, v7

    :goto_c
    const/4 v2, 0x2

    goto :goto_e

    :cond_d
    iget-object v2, v1, Lyk0;->s:Lns0;

    invoke-static {v7, v8, v2}, Lzk0;->v(JLjava/util/List;)Ltk0;

    move-result-object v2

    if-eqz v2, :cond_e

    iget-wide v2, v2, Lwk0;->e:J

    :goto_d
    move-wide/from16 v23, v2

    goto :goto_c

    :cond_e
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_f

    goto :goto_c

    :cond_f
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    const/4 v3, 0x1

    invoke-static {v4, v2, v3, v3}, Landroidx/media3/common/util/Util;->binarySearchFloor(Ljava/util/List;Ljava/lang/Comparable;ZZ)I

    move-result v2

    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lvk0;

    iget-object v3, v2, Lvk0;->m:Lns0;

    invoke-static {v7, v8, v3}, Lzk0;->v(JLjava/util/List;)Ltk0;

    move-result-object v3

    if-eqz v3, :cond_10

    iget-wide v2, v3, Lwk0;->e:J

    goto :goto_d

    :cond_10
    iget-wide v2, v2, Lwk0;->e:J

    goto :goto_d

    :goto_e
    if-ne v9, v2, :cond_11

    iget-boolean v2, v1, Lyk0;->f:Z

    if-eqz v2, :cond_11

    const/16 v31, 0x1

    goto :goto_f

    :cond_11
    move/from16 v31, v11

    :goto_f
    new-instance v16, LRU1;

    iget-wide v1, v1, Lyk0;->u:J

    const/16 v27, 0x1

    xor-int/lit8 v30, v12, 0x1

    invoke-virtual {v0}, Lzk0;->a()Landroidx/media3/common/MediaItem;

    move-result-object v33

    iget-object v3, v0, Lzk0;->q:Landroidx/media3/common/MediaItem$LiveConfiguration;

    const/16 v29, 0x1

    move-object/from16 v34, v3

    move-wide/from16 v21, v14

    move-wide/from16 v27, v23

    move-wide/from16 v23, v1

    invoke-direct/range {v16 .. v34}, LRU1;-><init>(JJJJJJZZZLW81;Landroidx/media3/common/MediaItem;Landroidx/media3/common/MediaItem$LiveConfiguration;)V

    :goto_10
    move-object/from16 v1, v16

    goto :goto_14

    :cond_12
    move/from16 v28, v3

    move-object/from16 v32, v15

    cmp-long v2, v7, v21

    if-eqz v2, :cond_16

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_13

    goto :goto_12

    :cond_13
    if-nez v28, :cond_15

    cmp-long v2, v7, v5

    if-nez v2, :cond_14

    goto :goto_11

    :cond_14
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    const/4 v3, 0x1

    invoke-static {v4, v2, v3, v3}, Landroidx/media3/common/util/Util;->binarySearchFloor(Ljava/util/List;Ljava/lang/Comparable;ZZ)I

    move-result v2

    invoke-interface {v4, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lvk0;

    iget-wide v7, v2, Lwk0;->e:J

    :cond_15
    :goto_11
    move-wide/from16 v27, v7

    goto :goto_13

    :cond_16
    :goto_12
    move-wide/from16 v27, v23

    :goto_13
    new-instance v16, LRU1;

    iget-wide v1, v1, Lyk0;->u:J

    invoke-virtual {v0}, Lzk0;->a()Landroidx/media3/common/MediaItem;

    move-result-object v33

    const/16 v34, 0x0

    const-wide/16 v25, 0x0

    const/16 v29, 0x1

    const/16 v30, 0x0

    const/16 v31, 0x1

    move-wide/from16 v23, v1

    move-wide/from16 v21, v1

    invoke-direct/range {v16 .. v34}, LRU1;-><init>(JJJJJJZZZLW81;Landroidx/media3/common/MediaItem;Landroidx/media3/common/MediaItem$LiveConfiguration;)V

    goto :goto_10

    :goto_14
    invoke-virtual {v0, v1}, LAm;->q(Landroidx/media3/common/Timeline;)V

    return-void
.end method
