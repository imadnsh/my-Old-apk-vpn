.class public final LTh2;
.super LVi0;
.source "SourceFile"


# instance fields
.field public final a:I

.field public final synthetic b:Lei2;


# direct methods
.method public constructor <init>(Lei2;Lcom/facebook/react/bridge/ReactApplicationContext;I)V
    .locals 0

    iput-object p1, p0, LTh2;->b:Lei2;

    invoke-direct {p0, p2}, LVi0;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    iput p3, p0, LTh2;->a:I

    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 8

    :goto_0
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    sub-long/2addr v0, p1

    const-wide/32 v2, 0xf4240

    div-long/2addr v0, v2

    const-wide/16 v2, 0x10

    sub-long/2addr v2, v0

    iget v0, p0, LTh2;->a:I

    int-to-long v0, v0

    cmp-long v0, v2, v0

    if-gez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, LTh2;->b:Lei2;

    iget-object v0, v0, Lei2;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LTh2;->b:Lei2;

    iget-object v1, v1, Lei2;->j:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    iget-object v1, p0, LTh2;->b:Lei2;

    iget-object v1, v1, Lei2;->j:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pollFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lai2;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    invoke-interface {v1}, Lai2;->execute()V

    iget-object v0, p0, LTh2;->b:Lei2;

    iget-wide v4, v0, Lei2;->o:J

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v6

    sub-long/2addr v6, v2

    add-long/2addr v6, v4

    iput-wide v6, v0, Lei2;->o:J
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    iget-object p2, p0, LTh2;->b:Lei2;

    const/4 v0, 0x1

    iput-boolean v0, p2, Lei2;->m:Z

    throw p1

    :goto_1
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1
.end method

.method public final doFrameGuarded(J)V
    .locals 2

    iget-object v0, p0, LTh2;->b:Lei2;

    iget-boolean v1, v0, Lei2;->m:Z

    if-eqz v1, :cond_0

    const-string p1, "ReactNative"

    const-string p2, "Not flushing pending UI operations because of previously thrown Exception"

    invoke-static {p1, p2}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_0
    const-string v1, "dispatchNonBatchedUIOperations"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    invoke-virtual {p0, p1, p2}, LTh2;->a(J)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    invoke-virtual {v0}, Lei2;->c()V

    sget-object p1, LYy1;->f:LYy1;

    if-eqz p1, :cond_1

    sget-object p2, LXy1;->b:LXy1;

    invoke-virtual {p1, p2, p0}, LYy1;->b(LXy1;Landroid/view/Choreographer$FrameCallback;)V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "ReactChoreographer needs to be initialized."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method
