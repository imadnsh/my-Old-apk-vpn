.class public final LWN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoX;


# instance fields
.field public final a:Ljava/util/List;

.field public final b:LS30;

.field public final c:LbA2;

.field public final d:LK71;

.field public final e:Z

.field public final f:Z

.field public final g:Ljava/util/HashMap;

.field public final h:Landroidx/media3/common/util/CopyOnWriteMultiset;

.field public final i:LXO;

.field public final j:Lup1;

.field public final k:Lne0;

.field public final l:Ljava/util/UUID;

.field public final m:Landroid/os/Looper;

.field public final n:LVN;

.field public o:I

.field public p:I

.field public q:Landroid/os/HandlerThread;

.field public r:LTN;

.field public s:LGH;

.field public t:Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

.field public u:[B

.field public v:[B

.field public w:LQ30;

.field public x:LR30;


# direct methods
.method public constructor <init>(Ljava/util/UUID;LS30;LbA2;LK71;Ljava/util/List;ZZ[BLjava/util/HashMap;Lne0;Landroid/os/Looper;LXO;Lup1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LWN;->l:Ljava/util/UUID;

    iput-object p3, p0, LWN;->c:LbA2;

    iput-object p4, p0, LWN;->d:LK71;

    iput-object p2, p0, LWN;->b:LS30;

    iput-boolean p6, p0, LWN;->e:Z

    iput-boolean p7, p0, LWN;->f:Z

    if-eqz p8, :cond_0

    iput-object p8, p0, LWN;->v:[B

    const/4 p1, 0x0

    iput-object p1, p0, LWN;->a:Ljava/util/List;

    goto :goto_0

    :cond_0
    invoke-static {p5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/List;

    invoke-static {p1}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LWN;->a:Ljava/util/List;

    :goto_0
    iput-object p9, p0, LWN;->g:Ljava/util/HashMap;

    iput-object p10, p0, LWN;->k:Lne0;

    new-instance p1, Landroidx/media3/common/util/CopyOnWriteMultiset;

    invoke-direct {p1}, Landroidx/media3/common/util/CopyOnWriteMultiset;-><init>()V

    iput-object p1, p0, LWN;->h:Landroidx/media3/common/util/CopyOnWriteMultiset;

    iput-object p12, p0, LWN;->i:LXO;

    iput-object p13, p0, LWN;->j:Lup1;

    const/4 p1, 0x2

    iput p1, p0, LWN;->o:I

    iput-object p11, p0, LWN;->m:Landroid/os/Looper;

    new-instance p1, LVN;

    invoke-direct {p1, p0, p11}, LVN;-><init>(LWN;Landroid/os/Looper;)V

    iput-object p1, p0, LWN;->n:LVN;

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/UUID;
    .locals 1

    invoke-virtual {p0}, LWN;->m()V

    iget-object v0, p0, LWN;->l:Ljava/util/UUID;

    return-object v0
.end method

.method public final b()Z
    .locals 1

    invoke-virtual {p0}, LWN;->m()V

    iget-boolean v0, p0, LWN;->e:Z

    return v0
.end method

.method public final c()LGH;
    .locals 1

    invoke-virtual {p0}, LWN;->m()V

    iget-object v0, p0, LWN;->s:LGH;

    return-object v0
.end method

.method public final d(LrX;)V
    .locals 12

    invoke-virtual {p0}, LWN;->m()V

    iget v0, p0, LWN;->p:I

    if-gtz v0, :cond_0

    const-string p1, "DefaultDrmSession"

    const-string v0, "release() called on a session that\'s already fully released."

    invoke-static {p1, v0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    const/4 v1, 0x1

    sub-int/2addr v0, v1

    iput v0, p0, LWN;->p:I

    const/4 v2, 0x0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    iput v0, p0, LWN;->o:I

    iget-object v0, p0, LWN;->n:LVN;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LVN;

    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v0, p0, LWN;->r:LTN;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v3, v0

    check-cast v3, LTN;

    monitor-enter v3

    :try_start_0
    invoke-virtual {v3, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iput-boolean v1, v3, LTN;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    iput-object v2, p0, LWN;->r:LTN;

    iget-object v0, p0, LWN;->q:Landroid/os/HandlerThread;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quit()Z

    iput-object v2, p0, LWN;->q:Landroid/os/HandlerThread;

    iput-object v2, p0, LWN;->s:LGH;

    iput-object v2, p0, LWN;->t:Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    iput-object v2, p0, LWN;->w:LQ30;

    iput-object v2, p0, LWN;->x:LR30;

    iget-object v0, p0, LWN;->u:[B

    if-eqz v0, :cond_1

    iget-object v3, p0, LWN;->b:LS30;

    invoke-interface {v3, v0}, LS30;->j([B)V

    iput-object v2, p0, LWN;->u:[B

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    :try_start_1
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_1
    :goto_0
    if-eqz p1, :cond_2

    iget-object v0, p0, LWN;->h:Landroidx/media3/common/util/CopyOnWriteMultiset;

    invoke-virtual {v0, p1}, Landroidx/media3/common/util/CopyOnWriteMultiset;->remove(Ljava/lang/Object;)V

    iget-object v0, p0, LWN;->h:Landroidx/media3/common/util/CopyOnWriteMultiset;

    invoke-virtual {v0, p1}, Landroidx/media3/common/util/CopyOnWriteMultiset;->count(Ljava/lang/Object;)I

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p1}, LrX;->e()V

    :cond_2
    iget-object p1, p0, LWN;->d:LK71;

    iget v0, p0, LWN;->p:I

    iget-object p1, p1, LK71;->b:Ljava/lang/Object;

    check-cast p1, LaO;

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    if-ne v0, v1, :cond_3

    iget v1, p1, LaO;->p:I

    if-lez v1, :cond_3

    iget-wide v5, p1, LaO;->l:J

    cmp-long v1, v5, v3

    if-eqz v1, :cond_3

    iget-object v0, p1, LaO;->o:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    iget-object v0, p1, LaO;->u:Landroid/os/Handler;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;

    new-instance v1, Lk5;

    const/16 v2, 0x1b

    invoke-direct {v1, p0, v2}, Lk5;-><init>(Ljava/lang/Object;I)V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    iget-wide v4, p1, LaO;->l:J

    add-long/2addr v2, v4

    invoke-virtual {v0, v1, p0, v2, v3}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;Ljava/lang/Object;J)Z

    goto/16 :goto_1

    :cond_3
    if-nez v0, :cond_7

    iget-object v0, p1, LaO;->m:Ljava/util/ArrayList;

    invoke-virtual {v0, p0}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    iget-object v0, p1, LaO;->r:LWN;

    if-ne v0, p0, :cond_4

    iput-object v2, p1, LaO;->r:LWN;

    :cond_4
    iget-object v0, p1, LaO;->s:LWN;

    if-ne v0, p0, :cond_5

    iput-object v2, p1, LaO;->s:LWN;

    :cond_5
    iget-object v0, p1, LaO;->i:LbA2;

    iget-object v1, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/HashSet;

    invoke-virtual {v1, p0}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    iget-object v5, v0, LbA2;->b:Ljava/lang/Object;

    check-cast v5, LWN;

    if-ne v5, p0, :cond_6

    iput-object v2, v0, LbA2;->b:Ljava/lang/Object;

    invoke-virtual {v1}, Ljava/util/HashSet;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_6

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWN;

    iput-object v1, v0, LbA2;->b:Ljava/lang/Object;

    iget-object v0, v1, LWN;->b:LS30;

    invoke-interface {v0}, LS30;->b()LR30;

    move-result-object v0

    iput-object v0, v1, LWN;->x:LR30;

    iget-object v0, v1, LWN;->r:LTN;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTN;

    iget-object v1, v1, LWN;->x:LR30;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v5, LUN;

    sget-object v1, LYP0;->b:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v6

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v9

    const/4 v8, 0x1

    invoke-direct/range {v5 .. v11}, LUN;-><init>(JZJLjava/lang/Object;)V

    invoke-virtual {v0, v8, v5}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Message;->sendToTarget()V

    :cond_6
    iget-wide v0, p1, LaO;->l:J

    cmp-long v0, v0, v3

    if-eqz v0, :cond_7

    iget-object v0, p1, LaO;->u:Landroid/os/Handler;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;

    invoke-virtual {v0, p0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v0, p1, LaO;->o:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    :cond_7
    :goto_1
    invoke-virtual {p1}, LaO;->j()V

    return-void
.end method

.method public final e(LrX;)V
    .locals 4

    invoke-virtual {p0}, LWN;->m()V

    iget v0, p0, LWN;->p:I

    const/4 v1, 0x0

    if-gez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Session reference count less than zero: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p0, LWN;->p:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "DefaultDrmSession"

    invoke-static {v2, v0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    iput v1, p0, LWN;->p:I

    :cond_0
    iget-object v0, p0, LWN;->h:Landroidx/media3/common/util/CopyOnWriteMultiset;

    if-eqz p1, :cond_1

    invoke-virtual {v0, p1}, Landroidx/media3/common/util/CopyOnWriteMultiset;->add(Ljava/lang/Object;)V

    :cond_1
    iget v2, p0, LWN;->p:I

    const/4 v3, 0x1

    add-int/2addr v2, v3

    iput v2, p0, LWN;->p:I

    if-ne v2, v3, :cond_3

    iget p1, p0, LWN;->o:I

    const/4 v0, 0x2

    if-ne p1, v0, :cond_2

    move v1, v3

    :cond_2
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    new-instance p1, Landroid/os/HandlerThread;

    const-string v0, "ExoPlayer:DrmRequestHandler"

    invoke-direct {p1, v0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object p1, p0, LWN;->q:Landroid/os/HandlerThread;

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    new-instance p1, LTN;

    iget-object v0, p0, LWN;->q:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {p1, p0, v0}, LTN;-><init>(LWN;Landroid/os/Looper;)V

    iput-object p1, p0, LWN;->r:LTN;

    invoke-virtual {p0}, LWN;->k()Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-virtual {p0, v3}, LWN;->g(Z)V

    goto :goto_0

    :cond_3
    if-eqz p1, :cond_4

    invoke-virtual {p0}, LWN;->h()Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-virtual {v0, p1}, Landroidx/media3/common/util/CopyOnWriteMultiset;->count(Ljava/lang/Object;)I

    move-result v0

    if-ne v0, v3, :cond_4

    iget v0, p0, LWN;->o:I

    invoke-virtual {p1, v0}, LrX;->c(I)V

    :cond_4
    :goto_0
    iget-object p1, p0, LWN;->d:LK71;

    iget-object p1, p1, LK71;->b:Ljava/lang/Object;

    check-cast p1, LaO;

    iget-wide v0, p1, LaO;->l:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v2

    if-eqz v0, :cond_5

    iget-object v0, p1, LaO;->o:Ljava/util/Set;

    invoke-interface {v0, p0}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    iget-object p1, p1, LaO;->u:Landroid/os/Handler;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Handler;

    invoke-virtual {p1, p0}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_5
    return-void
.end method

.method public final f(Ljava/lang/String;)Z
    .locals 2

    invoke-virtual {p0}, LWN;->m()V

    iget-object v0, p0, LWN;->u:[B

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iget-object v1, p0, LWN;->b:LS30;

    invoke-interface {v1, p1, v0}, LS30;->m(Ljava/lang/String;[B)Z

    move-result p1

    return p1
.end method

.method public final g(Z)V
    .locals 9

    iget-boolean v0, p0, LWN;->f:Z

    if-eqz v0, :cond_0

    goto/16 :goto_7

    :cond_0
    iget-object v0, p0, LWN;->u:[B

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iget-object v1, p0, LWN;->v:[B

    if-nez v1, :cond_1

    const/4 v1, 0x1

    invoke-virtual {p0, v1, v0, p1}, LWN;->l(I[BZ)V

    return-void

    :cond_1
    iget v1, p0, LWN;->o:I

    const/4 v2, 0x4

    if-eq v1, v2, :cond_2

    const/4 v1, 0x1

    :try_start_0
    iget-object v3, p0, LWN;->b:LS30;

    iget-object v4, p0, LWN;->u:[B

    iget-object v5, p0, LWN;->v:[B

    invoke-interface {v3, v4, v5}, LS30;->d([B[B)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v3

    goto :goto_0

    :catch_1
    move-exception v3

    :goto_0
    invoke-virtual {p0, v1, v3}, LWN;->i(ILjava/lang/Throwable;)V

    const/4 v1, 0x0

    :goto_1
    if-eqz v1, :cond_a

    :cond_2
    sget-object v1, Landroidx/media3/common/C;->WIDEVINE_UUID:Ljava/util/UUID;

    iget-object v3, p0, LWN;->l:Ljava/util/UUID;

    invoke-virtual {v1, v3}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    const-wide v3, 0x7fffffffffffffffL

    goto :goto_5

    :cond_3
    invoke-virtual {p0}, LWN;->m()V

    iget-object v1, p0, LWN;->u:[B

    const/4 v3, 0x0

    if-nez v1, :cond_4

    move-object v1, v3

    goto :goto_2

    :cond_4
    iget-object v4, p0, LWN;->b:LS30;

    invoke-interface {v4, v1}, LS30;->a([B)Ljava/util/Map;

    move-result-object v1

    :goto_2
    if-nez v1, :cond_5

    goto :goto_4

    :cond_5
    new-instance v3, Landroid/util/Pair;

    const-string v4, "LicenseDurationRemaining"

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    :try_start_1
    invoke-interface {v1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    if-eqz v4, :cond_6

    invoke-static {v4}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v7
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_2

    goto :goto_3

    :catch_2
    :cond_6
    move-wide v7, v5

    :goto_3
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    const-string v7, "PlaybackDurationRemaining"

    :try_start_2
    invoke-interface {v1, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    if-eqz v1, :cond_7

    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v5
    :try_end_2
    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_3

    :catch_3
    :cond_7
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v1

    invoke-direct {v3, v4, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_4
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/util/Pair;

    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, Ljava/lang/Long;

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    invoke-static {v3, v4, v5, v6}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    :goto_5
    const-wide/16 v5, 0x3c

    cmp-long v1, v3, v5

    const/4 v5, 0x2

    if-gtz v1, :cond_8

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Offline license has expired or will expire soon. Remaining seconds: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DefaultDrmSession"

    invoke-static {v2, v1}, Landroidx/media3/common/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {p0, v5, v0, p1}, LWN;->l(I[BZ)V

    return-void

    :cond_8
    const-wide/16 v0, 0x0

    cmp-long p1, v3, v0

    if-gtz p1, :cond_9

    new-instance p1, Landroidx/media3/exoplayer/drm/KeysExpiredException;

    invoke-direct {p1}, Landroidx/media3/exoplayer/drm/KeysExpiredException;-><init>()V

    invoke-virtual {p0, v5, p1}, LWN;->i(ILjava/lang/Throwable;)V

    return-void

    :cond_9
    iput v2, p0, LWN;->o:I

    iget-object p1, p0, LWN;->h:Landroidx/media3/common/util/CopyOnWriteMultiset;

    invoke-virtual {p1}, Landroidx/media3/common/util/CopyOnWriteMultiset;->elementSet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_6
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LrX;

    invoke-virtual {v0}, LrX;->b()V

    goto :goto_6

    :cond_a
    :goto_7
    return-void
.end method

.method public final getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;
    .locals 2

    invoke-virtual {p0}, LWN;->m()V

    iget v0, p0, LWN;->o:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object v0, p0, LWN;->t:Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final getState()I
    .locals 1

    invoke-virtual {p0}, LWN;->m()V

    iget v0, p0, LWN;->o:I

    return v0
.end method

.method public final h()Z
    .locals 2

    iget v0, p0, LWN;->o:I

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    const/4 v1, 0x4

    if-ne v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final i(ILjava/lang/Throwable;)V
    .locals 5

    new-instance v0, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    sget v1, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v2, 0x15

    const/4 v3, 0x1

    if-lt v1, v2, :cond_0

    invoke-static {p2}, LxX;->a(Ljava/lang/Throwable;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-static {p2}, LxX;->b(Ljava/lang/Throwable;)I

    move-result p1

    goto :goto_2

    :cond_0
    const/16 v2, 0x17

    const/16 v4, 0x1776

    if-lt v1, v2, :cond_1

    invoke-static {p2}, LyX;->a(Ljava/lang/Throwable;)Z

    move-result v1

    if-eqz v1, :cond_1

    :goto_0
    move p1, v4

    goto :goto_2

    :cond_1
    instance-of v1, p2, Landroid/media/NotProvisionedException;

    const/16 v2, 0x1772

    if-nez v1, :cond_9

    invoke-static {p2}, LpY0;->v(Ljava/lang/Throwable;)Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_1

    :cond_2
    instance-of v1, p2, Landroid/media/DeniedByServerException;

    if-eqz v1, :cond_3

    const/16 p1, 0x1777

    goto :goto_2

    :cond_3
    instance-of v1, p2, Landroidx/media3/exoplayer/drm/UnsupportedDrmException;

    if-eqz v1, :cond_4

    const/16 p1, 0x1771

    goto :goto_2

    :cond_4
    instance-of v1, p2, Landroidx/media3/exoplayer/drm/DefaultDrmSessionManager$MissingSchemeDataException;

    if-eqz v1, :cond_5

    const/16 p1, 0x1773

    goto :goto_2

    :cond_5
    instance-of v1, p2, Landroidx/media3/exoplayer/drm/KeysExpiredException;

    if-eqz v1, :cond_6

    const/16 p1, 0x1778

    goto :goto_2

    :cond_6
    if-ne p1, v3, :cond_7

    goto :goto_0

    :cond_7
    const/4 v1, 0x2

    if-ne p1, v1, :cond_8

    const/16 p1, 0x1774

    goto :goto_2

    :cond_8
    const/4 v1, 0x3

    if-ne p1, v1, :cond_a

    :cond_9
    :goto_1
    move p1, v2

    goto :goto_2

    :cond_a
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1

    :goto_2
    invoke-direct {v0, p2, p1}, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;-><init>(Ljava/lang/Throwable;I)V

    iput-object v0, p0, LWN;->t:Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    const-string p1, "DefaultDrmSession"

    const-string v0, "DRM session error"

    invoke-static {p1, v0, p2}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    instance-of p1, p2, Ljava/lang/Exception;

    if-eqz p1, :cond_b

    iget-object p1, p0, LWN;->h:Landroidx/media3/common/util/CopyOnWriteMultiset;

    invoke-virtual {p1}, Landroidx/media3/common/util/CopyOnWriteMultiset;->elementSet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_3
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_d

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LrX;

    move-object v1, p2

    check-cast v1, Ljava/lang/Exception;

    invoke-virtual {v0, v1}, LrX;->d(Ljava/lang/Exception;)V

    goto :goto_3

    :cond_b
    instance-of p1, p2, Ljava/lang/Error;

    if-eqz p1, :cond_f

    invoke-static {p2}, LpY0;->w(Ljava/lang/Throwable;)Z

    move-result p1

    if-nez p1, :cond_d

    invoke-static {p2}, LpY0;->v(Ljava/lang/Throwable;)Z

    move-result p1

    if-eqz p1, :cond_c

    goto :goto_4

    :cond_c
    check-cast p2, Ljava/lang/Error;

    throw p2

    :cond_d
    :goto_4
    iget p1, p0, LWN;->o:I

    const/4 p2, 0x4

    if-eq p1, p2, :cond_e

    iput v3, p0, LWN;->o:I

    :cond_e
    return-void

    :cond_f
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Unexpected Throwable subclass"

    invoke-direct {p1, v0, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1
.end method

.method public final j(ZLjava/lang/Throwable;)V
    .locals 1

    instance-of v0, p2, Landroid/media/NotProvisionedException;

    if-nez v0, :cond_2

    invoke-static {p2}, LpY0;->v(Ljava/lang/Throwable;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x2

    :goto_0
    invoke-virtual {p0, p1, p2}, LWN;->i(ILjava/lang/Throwable;)V

    return-void

    :cond_2
    :goto_1
    iget-object p1, p0, LWN;->c:LbA2;

    invoke-virtual {p1, p0}, LbA2;->S(LWN;)V

    return-void
.end method

.method public final k()Z
    .locals 5

    iget-object v0, p0, LWN;->c:LbA2;

    iget-object v1, p0, LWN;->b:LS30;

    invoke-virtual {p0}, LWN;->h()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    return v3

    :cond_0
    :try_start_0
    invoke-interface {v1}, LS30;->c()[B

    move-result-object v2

    iput-object v2, p0, LWN;->u:[B

    iget-object v4, p0, LWN;->j:Lup1;

    invoke-interface {v1, v2, v4}, LS30;->h([BLup1;)V

    iget-object v2, p0, LWN;->u:[B

    invoke-interface {v1, v2}, LS30;->i([B)LGH;

    move-result-object v1

    iput-object v1, p0, LWN;->s:LGH;

    const/4 v1, 0x3

    iput v1, p0, LWN;->o:I

    iget-object v2, p0, LWN;->h:Landroidx/media3/common/util/CopyOnWriteMultiset;

    invoke-virtual {v2}, Landroidx/media3/common/util/CopyOnWriteMultiset;->elementSet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LrX;

    invoke-virtual {v4, v1}, LrX;->c(I)V

    goto :goto_0

    :cond_1
    iget-object v1, p0, LWN;->u:[B

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Landroid/media/NotProvisionedException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    return v3

    :catch_0
    move-exception v1

    goto :goto_1

    :catch_1
    move-exception v1

    :goto_1
    invoke-static {v1}, LpY0;->v(Ljava/lang/Throwable;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {v0, p0}, LbA2;->S(LWN;)V

    goto :goto_2

    :cond_2
    invoke-virtual {p0, v3, v1}, LWN;->i(ILjava/lang/Throwable;)V

    goto :goto_2

    :catch_2
    invoke-virtual {v0, p0}, LbA2;->S(LWN;)V

    :goto_2
    const/4 v0, 0x0

    return v0
.end method

.method public final l(I[BZ)V
    .locals 7

    :try_start_0
    iget-object v0, p0, LWN;->b:LS30;

    iget-object v1, p0, LWN;->a:Ljava/util/List;

    iget-object v2, p0, LWN;->g:Ljava/util/HashMap;

    invoke-interface {v0, p2, v1, p1, v2}, LS30;->l([BLjava/util/List;ILjava/util/HashMap;)LQ30;

    move-result-object p1

    iput-object p1, p0, LWN;->w:LQ30;

    iget-object p1, p0, LWN;->r:LTN;

    invoke-static {p1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LTN;

    iget-object p2, p0, LWN;->w:LQ30;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, LUN;

    sget-object p2, LYP0;->b:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v1

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v4

    move v3, p3

    invoke-direct/range {v0 .. v6}, LUN;-><init>(JZJLjava/lang/Object;)V

    const/4 p2, 0x2

    invoke-virtual {p1, p2, v0}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    :goto_0
    move-object p1, v0

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_0

    :goto_1
    const/4 p2, 0x1

    invoke-virtual {p0, p2, p1}, LWN;->j(ZLjava/lang/Throwable;)V

    return-void
.end method

.method public final m()V
    .locals 3

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    iget-object v1, p0, LWN;->m:Landroid/os/Looper;

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v2

    if-eq v0, v2, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "DefaultDrmSession accessed on the wrong thread.\nCurrent thread: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\nExpected thread: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Thread;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    const-string v2, "DefaultDrmSession"

    invoke-static {v2, v0, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method
