.class public final LHs;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LOJ;


# instance fields
.field public final a:LDs;

.field public final b:LOJ;

.field public final c:LD62;

.field public final d:LOJ;

.field public final e:Z

.field public final f:Z

.field public final g:Z

.field public h:Landroid/net/Uri;

.field public i:LSJ;

.field public j:LSJ;

.field public k:LOJ;

.field public l:J

.field public m:J

.field public n:J

.field public o:LuU1;

.field public p:Z

.field public q:Z

.field public r:J


# direct methods
.method public constructor <init>(LDs;LOJ;LOJ;LFs;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHs;->a:LDs;

    iput-object p3, p0, LHs;->b:LOJ;

    const/4 p1, 0x0

    iput-boolean p1, p0, LHs;->e:Z

    and-int/lit8 p3, p5, 0x2

    if-eqz p3, :cond_0

    const/4 p3, 0x1

    goto :goto_0

    :cond_0
    move p3, p1

    :goto_0
    iput-boolean p3, p0, LHs;->f:Z

    iput-boolean p1, p0, LHs;->g:Z

    const/4 p1, 0x0

    if-eqz p2, :cond_2

    iput-object p2, p0, LHs;->d:LOJ;

    if-eqz p4, :cond_1

    new-instance p1, LD62;

    invoke-direct {p1, p2, p4}, LD62;-><init>(LOJ;LFs;)V

    :cond_1
    iput-object p1, p0, LHs;->c:LD62;

    return-void

    :cond_2
    sget-object p2, Lio1;->a:Lio1;

    iput-object p2, p0, LHs;->d:LOJ;

    iput-object p1, p0, LHs;->c:LD62;

    return-void
.end method


# virtual methods
.method public final addTransferListener(Lud2;)V
    .locals 1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LHs;->b:LOJ;

    invoke-interface {v0, p1}, LOJ;->addTransferListener(Lud2;)V

    iget-object v0, p0, LHs;->d:LOJ;

    invoke-interface {v0, p1}, LOJ;->addTransferListener(Lud2;)V

    return-void
.end method

.method public final close()V
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, LHs;->i:LSJ;

    iput-object v0, p0, LHs;->h:Landroid/net/Uri;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, LHs;->m:J

    :try_start_0
    invoke-virtual {p0}, LHs;->j()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    iget-object v1, p0, LHs;->k:LOJ;

    iget-object v2, p0, LHs;->b:LOJ;

    if-eq v1, v2, :cond_0

    instance-of v1, v0, Landroidx/media3/datasource/cache/Cache$CacheException;

    if-eqz v1, :cond_1

    :cond_0
    const/4 v1, 0x1

    iput-boolean v1, p0, LHs;->p:Z

    :cond_1
    throw v0
.end method

.method public final getResponseHeaders()Ljava/util/Map;
    .locals 2

    iget-object v0, p0, LHs;->k:LOJ;

    iget-object v1, p0, LHs;->b:LOJ;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-nez v0, :cond_1

    iget-object v0, p0, LHs;->d:LOJ;

    invoke-interface {v0}, LOJ;->getResponseHeaders()Ljava/util/Map;

    move-result-object v0

    return-object v0

    :cond_1
    sget-object v0, Ljava/util/Collections;->EMPTY_MAP:Ljava/util/Map;

    return-object v0
.end method

.method public final getUri()Landroid/net/Uri;
    .locals 1

    iget-object v0, p0, LHs;->h:Landroid/net/Uri;

    return-object v0
.end method

.method public final j()V
    .locals 4

    iget-object v0, p0, LHs;->a:LDs;

    iget-object v1, p0, LHs;->k:LOJ;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :try_start_0
    invoke-interface {v1}, LOJ;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-object v2, p0, LHs;->j:LSJ;

    iput-object v2, p0, LHs;->k:LOJ;

    iget-object v1, p0, LHs;->o:LuU1;

    if-eqz v1, :cond_1

    check-cast v0, LsU1;

    invoke-virtual {v0, v1}, LsU1;->j(LuU1;)V

    iput-object v2, p0, LHs;->o:LuU1;

    :cond_1
    :goto_0
    return-void

    :catchall_0
    move-exception v1

    iput-object v2, p0, LHs;->j:LSJ;

    iput-object v2, p0, LHs;->k:LOJ;

    iget-object v3, p0, LHs;->o:LuU1;

    if-eqz v3, :cond_2

    check-cast v0, LsU1;

    invoke-virtual {v0, v3}, LsU1;->j(LuU1;)V

    iput-object v2, p0, LHs;->o:LuU1;

    :cond_2
    throw v1
.end method

.method public final k(LSJ;Z)V
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v2, v0, LSJ;->h:Ljava/lang/String;

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v8, v2

    check-cast v8, Ljava/lang/String;

    iget-boolean v2, v1, LHs;->q:Z

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v2, :cond_0

    move-object v2, v10

    goto :goto_1

    :cond_0
    iget-boolean v2, v1, LHs;->e:Z

    if-eqz v2, :cond_2

    :try_start_0
    iget-object v2, v1, LHs;->a:LDs;

    iget-wide v4, v1, LHs;->m:J

    iget-wide v6, v1, LHs;->n:J

    move-object v3, v2

    check-cast v3, LsU1;

    monitor-enter v3
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    :try_start_1
    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-virtual {v3}, LsU1;->d()V

    :goto_0
    invoke-virtual/range {v3 .. v8}, LsU1;->m(JJLjava/lang/String;)LuU1;

    move-result-object v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v2, :cond_1

    :try_start_2
    monitor-exit v3
    :try_end_2
    .catch Ljava/lang/InterruptedException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_1

    :cond_1
    :try_start_3
    invoke-virtual {v3}, Ljava/lang/Object;->wait()V

    goto :goto_0

    :catchall_0
    move-exception v0

    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw v0
    :try_end_4
    .catch Ljava/lang/InterruptedException; {:try_start_4 .. :try_end_4} :catch_0

    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->interrupt()V

    new-instance v0, Ljava/io/InterruptedIOException;

    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    throw v0

    :cond_2
    iget-object v2, v1, LHs;->a:LDs;

    iget-wide v4, v1, LHs;->m:J

    iget-wide v6, v1, LHs;->n:J

    move-object v3, v2

    check-cast v3, LsU1;

    invoke-virtual/range {v3 .. v8}, LsU1;->m(JJLjava/lang/String;)LuU1;

    move-result-object v2

    :goto_1
    if-nez v2, :cond_3

    iget-object v5, v1, LHs;->d:LOJ;

    invoke-virtual {v0}, LSJ;->a()LRJ;

    move-result-object v6

    iget-wide v11, v1, LHs;->m:J

    iput-wide v11, v6, LRJ;->f:J

    iget-wide v11, v1, LHs;->n:J

    iput-wide v11, v6, LRJ;->g:J

    invoke-virtual {v6}, LRJ;->a()LSJ;

    move-result-object v6

    const-wide/16 v15, -0x1

    goto :goto_3

    :cond_3
    iget-boolean v5, v2, LQs;->d:Z

    if-eqz v5, :cond_5

    iget-object v5, v2, LQs;->e:Ljava/io/File;

    invoke-static {v5}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/io/File;

    invoke-static {v5}, Landroid/net/Uri;->fromFile(Ljava/io/File;)Landroid/net/Uri;

    move-result-object v5

    iget-wide v6, v2, LQs;->b:J

    iget-wide v11, v1, LHs;->m:J

    sub-long/2addr v11, v6

    iget-wide v13, v2, LQs;->c:J

    sub-long/2addr v13, v11

    const-wide/16 v15, -0x1

    iget-wide v3, v1, LHs;->n:J

    cmp-long v17, v3, v15

    if-eqz v17, :cond_4

    invoke-static {v13, v14, v3, v4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v13

    :cond_4
    invoke-virtual {v0}, LSJ;->a()LRJ;

    move-result-object v3

    iput-object v5, v3, LRJ;->a:Landroid/net/Uri;

    iput-wide v6, v3, LRJ;->b:J

    iput-wide v11, v3, LRJ;->f:J

    iput-wide v13, v3, LRJ;->g:J

    invoke-virtual {v3}, LRJ;->a()LSJ;

    move-result-object v6

    iget-object v5, v1, LHs;->b:LOJ;

    goto :goto_3

    :cond_5
    const-wide/16 v15, -0x1

    iget-wide v3, v2, LQs;->c:J

    cmp-long v5, v3, v15

    if-nez v5, :cond_6

    iget-wide v3, v1, LHs;->n:J

    goto :goto_2

    :cond_6
    iget-wide v5, v1, LHs;->n:J

    cmp-long v7, v5, v15

    if-eqz v7, :cond_7

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    :cond_7
    :goto_2
    invoke-virtual {v0}, LSJ;->a()LRJ;

    move-result-object v5

    iget-wide v6, v1, LHs;->m:J

    iput-wide v6, v5, LRJ;->f:J

    iput-wide v3, v5, LRJ;->g:J

    invoke-virtual {v5}, LRJ;->a()LSJ;

    move-result-object v6

    iget-object v5, v1, LHs;->c:LD62;

    if-eqz v5, :cond_8

    goto :goto_3

    :cond_8
    iget-object v5, v1, LHs;->d:LOJ;

    iget-object v3, v1, LHs;->a:LDs;

    check-cast v3, LsU1;

    invoke-virtual {v3, v2}, LsU1;->j(LuU1;)V

    move-object v2, v10

    :goto_3
    iget-boolean v3, v1, LHs;->q:Z

    if-nez v3, :cond_9

    iget-object v3, v1, LHs;->d:LOJ;

    if-ne v5, v3, :cond_9

    iget-wide v3, v1, LHs;->m:J

    const-wide/32 v11, 0x19000

    add-long/2addr v3, v11

    goto :goto_4

    :cond_9
    const-wide v3, 0x7fffffffffffffffL

    :goto_4
    iput-wide v3, v1, LHs;->r:J

    const/4 v3, 0x0

    if-eqz p2, :cond_d

    iget-object v4, v1, LHs;->k:LOJ;

    iget-object v7, v1, LHs;->d:LOJ;

    if-ne v4, v7, :cond_a

    move v4, v9

    goto :goto_5

    :cond_a
    move v4, v3

    :goto_5
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v4, v1, LHs;->d:LOJ;

    if-ne v5, v4, :cond_b

    return-void

    :cond_b
    :try_start_5
    invoke-virtual {v1}, LHs;->j()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto :goto_6

    :catchall_1
    move-exception v0

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LQs;

    iget-boolean v3, v3, LQs;->d:Z

    if-nez v3, :cond_c

    iget-object v3, v1, LHs;->a:LDs;

    check-cast v3, LsU1;

    invoke-virtual {v3, v2}, LsU1;->j(LuU1;)V

    :cond_c
    throw v0

    :cond_d
    :goto_6
    if-eqz v2, :cond_e

    iget-boolean v4, v2, LQs;->d:Z

    if-nez v4, :cond_e

    iput-object v2, v1, LHs;->o:LuU1;

    :cond_e
    iput-object v5, v1, LHs;->k:LOJ;

    iput-object v6, v1, LHs;->j:LSJ;

    const-wide/16 v11, 0x0

    iput-wide v11, v1, LHs;->l:J

    invoke-interface {v5, v6}, LOJ;->open(LSJ;)J

    move-result-wide v11

    new-instance v2, LbA2;

    const/16 v4, 0x9

    invoke-direct {v2, v4}, LbA2;-><init>(I)V

    iget-wide v6, v6, LSJ;->g:J

    cmp-long v4, v6, v15

    if-nez v4, :cond_f

    cmp-long v4, v11, v15

    if-eqz v4, :cond_f

    iput-wide v11, v1, LHs;->n:J

    iget-wide v6, v1, LHs;->m:J

    add-long/2addr v6, v11

    const-string v4, "exo_len"

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v2, v6, v4}, LbA2;->E(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_f
    iget-object v4, v1, LHs;->k:LOJ;

    iget-object v6, v1, LHs;->b:LOJ;

    if-ne v4, v6, :cond_10

    goto :goto_7

    :cond_10
    move v9, v3

    :goto_7
    if-nez v9, :cond_13

    invoke-interface {v5}, LOJ;->getUri()Landroid/net/Uri;

    move-result-object v3

    iput-object v3, v1, LHs;->h:Landroid/net/Uri;

    iget-object v0, v0, LSJ;->a:Landroid/net/Uri;

    invoke-virtual {v0, v3}, Landroid/net/Uri;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_11

    iget-object v10, v1, LHs;->h:Landroid/net/Uri;

    :cond_11
    const-string v0, "exo_redir"

    if-nez v10, :cond_12

    iget-object v3, v2, LbA2;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v3, v2, LbA2;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/HashMap;

    invoke-virtual {v3, v0}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_8

    :cond_12
    invoke-virtual {v10}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, v0}, LbA2;->E(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_13
    :goto_8
    iget-object v0, v1, LHs;->k:LOJ;

    iget-object v3, v1, LHs;->c:LD62;

    if-ne v0, v3, :cond_14

    iget-object v0, v1, LHs;->a:LDs;

    check-cast v0, LsU1;

    invoke-virtual {v0, v8, v2}, LsU1;->c(Ljava/lang/String;LbA2;)V

    :cond_14
    return-void
.end method

.method public final open(LSJ;)J
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    iget-object v2, v1, LHs;->a:LDs;

    const/4 v3, 0x1

    :try_start_0
    iget-object v4, v0, LSJ;->h:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-wide v5, v0, LSJ;->f:J

    iget-wide v7, v0, LSJ;->g:J

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    :try_start_1
    iget-object v4, v0, LSJ;->a:Landroid/net/Uri;

    invoke-virtual {v4}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v4

    :goto_0
    invoke-virtual {v0}, LSJ;->a()LRJ;

    move-result-object v0

    iput-object v4, v0, LRJ;->h:Ljava/lang/String;

    invoke-virtual {v0}, LRJ;->a()LSJ;

    move-result-object v0

    iput-object v0, v1, LHs;->i:LSJ;

    iget-object v9, v0, LSJ;->a:Landroid/net/Uri;

    move-object v10, v2

    check-cast v10, LsU1;

    invoke-virtual {v10, v4}, LsU1;->g(Ljava/lang/String;)LEN;

    move-result-object v10

    const-string v11, "exo_redir"

    iget-object v10, v10, LEN;->b:Ljava/util/Map;

    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, [B

    const/4 v11, 0x0

    if-eqz v10, :cond_1

    new-instance v12, Ljava/lang/String;

    sget-object v13, Lgw;->c:Ljava/nio/charset/Charset;

    invoke-direct {v12, v10, v13}, Ljava/lang/String;-><init>([BLjava/nio/charset/Charset;)V

    goto :goto_1

    :cond_1
    move-object v12, v11

    :goto_1
    if-nez v12, :cond_2

    goto :goto_2

    :cond_2
    invoke-static {v12}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v11

    :goto_2
    if-eqz v11, :cond_3

    move-object v9, v11

    :cond_3
    iput-object v9, v1, LHs;->h:Landroid/net/Uri;

    iput-wide v5, v1, LHs;->m:J

    iget-boolean v9, v1, LHs;->f:Z

    const/4 v10, 0x0

    const-wide/16 v11, -0x1

    if-eqz v9, :cond_4

    iget-boolean v9, v1, LHs;->p:Z

    if-eqz v9, :cond_4

    goto :goto_3

    :cond_4
    iget-boolean v9, v1, LHs;->g:Z

    if-eqz v9, :cond_5

    cmp-long v9, v7, v11

    if-nez v9, :cond_5

    :goto_3
    move v9, v3

    goto :goto_4

    :cond_5
    move v9, v10

    :goto_4
    iput-boolean v9, v1, LHs;->q:Z

    const-wide/16 v13, 0x0

    if-eqz v9, :cond_6

    iput-wide v11, v1, LHs;->n:J

    move-wide v15, v11

    goto :goto_5

    :catchall_0
    move-exception v0

    goto :goto_7

    :cond_6
    check-cast v2, LsU1;

    invoke-virtual {v2, v4}, LsU1;->g(Ljava/lang/String;)LEN;

    move-result-object v2

    move-wide v15, v11

    invoke-static {v2}, LXE;->a(LXE;)J

    move-result-wide v11

    iput-wide v11, v1, LHs;->n:J

    cmp-long v2, v11, v15

    if-eqz v2, :cond_8

    sub-long/2addr v11, v5

    iput-wide v11, v1, LHs;->n:J

    cmp-long v2, v11, v13

    if-ltz v2, :cond_7

    goto :goto_5

    :cond_7
    new-instance v0, Landroidx/media3/datasource/DataSourceException;

    const/16 v2, 0x7d8

    invoke-direct {v0, v2}, Landroidx/media3/datasource/DataSourceException;-><init>(I)V

    throw v0

    :cond_8
    :goto_5
    cmp-long v2, v7, v15

    if-eqz v2, :cond_a

    iget-wide v4, v1, LHs;->n:J

    cmp-long v6, v4, v15

    if-nez v6, :cond_9

    move-wide v4, v7

    goto :goto_6

    :cond_9
    invoke-static {v4, v5, v7, v8}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v4

    :goto_6
    iput-wide v4, v1, LHs;->n:J

    :cond_a
    iget-wide v4, v1, LHs;->n:J

    cmp-long v6, v4, v13

    if-gtz v6, :cond_b

    cmp-long v4, v4, v15

    if-nez v4, :cond_c

    :cond_b
    invoke-virtual {v1, v0, v10}, LHs;->k(LSJ;Z)V

    :cond_c
    if-eqz v2, :cond_d

    return-wide v7

    :cond_d
    iget-wide v2, v1, LHs;->n:J
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-wide v2

    :goto_7
    iget-object v2, v1, LHs;->k:LOJ;

    iget-object v4, v1, LHs;->b:LOJ;

    if-eq v2, v4, :cond_e

    instance-of v2, v0, Landroidx/media3/datasource/cache/Cache$CacheException;

    if-eqz v2, :cond_f

    :cond_e
    iput-boolean v3, v1, LHs;->p:Z

    :cond_f
    throw v0
.end method

.method public final read([BII)I
    .locals 17

    move-object/from16 v1, p0

    move/from16 v0, p3

    iget-object v2, v1, LHs;->b:LOJ;

    const/4 v3, 0x0

    if-nez v0, :cond_0

    return v3

    :cond_0
    iget-wide v4, v1, LHs;->n:J

    const-wide/16 v6, 0x0

    cmp-long v4, v4, v6

    const/4 v5, -0x1

    if-nez v4, :cond_1

    return v5

    :cond_1
    iget-object v4, v1, LHs;->i:LSJ;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LSJ;

    iget-object v8, v1, LHs;->j:LSJ;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LSJ;

    const/4 v9, 0x1

    :try_start_0
    iget-wide v10, v1, LHs;->m:J

    iget-wide v12, v1, LHs;->r:J

    cmp-long v10, v10, v12

    if-ltz v10, :cond_2

    invoke-virtual {v1, v4, v9}, LHs;->k(LSJ;Z)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_5

    :cond_2
    :goto_0
    iget-object v10, v1, LHs;->k:LOJ;

    invoke-static {v10}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LOJ;

    move-object/from16 v11, p1

    move/from16 v12, p2

    invoke-interface {v10, v11, v12, v0}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result v10

    const-wide/16 v13, -0x1

    if-eq v10, v5, :cond_4

    iget-wide v3, v1, LHs;->m:J

    int-to-long v5, v10

    add-long/2addr v3, v5

    iput-wide v3, v1, LHs;->m:J

    iget-wide v3, v1, LHs;->l:J

    add-long/2addr v3, v5

    iput-wide v3, v1, LHs;->l:J

    iget-wide v3, v1, LHs;->n:J

    cmp-long v0, v3, v13

    if-eqz v0, :cond_3

    sub-long/2addr v3, v5

    iput-wide v3, v1, LHs;->n:J

    return v10

    :cond_3
    move v8, v10

    goto :goto_3

    :cond_4
    iget-object v5, v1, LHs;->k:LOJ;

    if-ne v5, v2, :cond_5

    move v5, v9

    goto :goto_1

    :cond_5
    move v5, v3

    :goto_1
    if-nez v5, :cond_8

    move-wide v15, v13

    iget-wide v13, v8, LSJ;->g:J

    cmp-long v5, v13, v15

    if-eqz v5, :cond_6

    move v8, v10

    iget-wide v9, v1, LHs;->l:J

    cmp-long v9, v9, v13

    if-gez v9, :cond_9

    goto :goto_2

    :cond_6
    move v8, v10

    :goto_2
    iget-object v0, v4, LSJ;->h:Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iput-wide v6, v1, LHs;->n:J

    iget-object v4, v1, LHs;->k:LOJ;

    iget-object v6, v1, LHs;->c:LD62;

    if-ne v4, v6, :cond_7

    const/4 v3, 0x1

    :cond_7
    if-eqz v3, :cond_a

    new-instance v3, LbA2;

    const/16 v4, 0x9

    invoke-direct {v3, v4}, LbA2;-><init>(I)V

    iget-wide v6, v1, LHs;->m:J

    const-string v4, "exo_len"

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-virtual {v3, v6, v4}, LbA2;->E(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v4, v1, LHs;->a:LDs;

    check-cast v4, LsU1;

    invoke-virtual {v4, v0, v3}, LsU1;->c(Ljava/lang/String;LbA2;)V

    return v8

    :cond_8
    move v8, v10

    move-wide v15, v13

    :cond_9
    iget-wide v9, v1, LHs;->n:J

    cmp-long v6, v9, v6

    if-gtz v6, :cond_b

    cmp-long v6, v9, v15

    if-nez v6, :cond_a

    goto :goto_4

    :cond_a
    :goto_3
    return v8

    :cond_b
    :goto_4
    invoke-virtual {v1}, LHs;->j()V

    invoke-virtual {v1, v4, v3}, LHs;->k(LSJ;Z)V

    invoke-virtual/range {p0 .. p3}, LHs;->read([BII)I

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v0

    :goto_5
    iget-object v3, v1, LHs;->k:LOJ;

    if-eq v3, v2, :cond_c

    instance-of v2, v0, Landroidx/media3/datasource/cache/Cache$CacheException;

    if-eqz v2, :cond_d

    :cond_c
    const/4 v5, 0x1

    iput-boolean v5, v1, LHs;->p:Z

    :cond_d
    throw v0
.end method
