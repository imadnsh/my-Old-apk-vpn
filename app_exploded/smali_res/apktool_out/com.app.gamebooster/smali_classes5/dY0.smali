.class public final LdY0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public final a:Landroid/os/Handler;

.field public final synthetic b:LeY0;


# direct methods
.method public constructor <init>(LeY0;LJX0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LdY0;->b:LeY0;

    invoke-static {p0}, Landroidx/media3/common/util/Util;->createHandlerForCurrentLooper(Landroid/os/Handler$Callback;)Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, LdY0;->a:Landroid/os/Handler;

    invoke-interface {p2, p0, p1}, LJX0;->f(LdY0;Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 12

    iget-object v1, p0, LdY0;->b:LeY0;

    iget-object v0, v1, LeY0;->i1:LdY0;

    if-ne p0, v0, :cond_5

    iget-object v0, v1, LUX0;->K:LJX0;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    const-wide v2, 0x7fffffffffffffffL

    cmp-long v0, p1, v2

    const/4 v2, 0x1

    if-nez v0, :cond_1

    iput-boolean v2, v1, LUX0;->x0:Z

    return-void

    :cond_1
    :try_start_0
    invoke-virtual {v1, p1, p2}, LUX0;->t0(J)V

    iget-object v0, v1, LeY0;->d1:Landroidx/media3/common/VideoSize;

    invoke-virtual {v1, v0}, LeY0;->z0(Landroidx/media3/common/VideoSize;)V

    iget-object v0, v1, LUX0;->z0:LIM;

    iget v3, v0, LIM;->e:I

    add-int/2addr v3, v2

    iput v3, v0, LIM;->e:I

    iget-object v0, v1, LeY0;->J0:LVm2;

    iget v3, v0, LVm2;->d:I

    const/4 v4, 0x3

    if-eq v3, v4, :cond_2

    move v3, v2

    goto :goto_0

    :cond_2
    const/4 v3, 0x0

    :goto_0
    iput v4, v0, LVm2;->d:I

    iget-object v4, v0, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {v4}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v4

    invoke-static {v4, v5}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v4

    iput-wide v4, v0, LVm2;->f:J

    if-eqz v3, :cond_4

    iget-object v8, v1, LeY0;->R0:Landroid/view/Surface;

    if-eqz v8, :cond_4

    iget-object v7, v1, LeY0;->G0:LhJ1;

    iget-object v0, v7, LhJ1;->a:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    if-eqz v0, :cond_3

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v9

    new-instance v6, Lcn2;

    const/4 v11, 0x0

    invoke-direct/range {v6 .. v11}, Lcn2;-><init>(Ljava/lang/Object;Ljava/lang/Object;JI)V

    invoke-virtual {v0, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_3
    iput-boolean v2, v1, LeY0;->U0:Z

    :cond_4
    invoke-virtual {v1, p1, p2}, LeY0;->b0(J)V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    move-object p1, v0

    iput-object p1, v1, LUX0;->y0:Landroidx/media3/exoplayer/ExoPlaybackException;

    :cond_5
    :goto_1
    return-void
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 2

    iget v0, p1, Landroid/os/Message;->what:I

    if-eqz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget v0, p1, Landroid/os/Message;->arg1:I

    iget p1, p1, Landroid/os/Message;->arg2:I

    invoke-static {v0, p1}, Landroidx/media3/common/util/Util;->toLong(II)J

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, LdY0;->a(J)V

    const/4 p1, 0x1

    return p1
.end method
