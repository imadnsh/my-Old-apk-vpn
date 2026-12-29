.class public final LGA0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final a:J

.field public volatile b:Z

.field public final synthetic c:Lcom/facebook/react/modules/core/JavaTimerManager;


# direct methods
.method public constructor <init>(Lcom/facebook/react/modules/core/JavaTimerManager;J)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LGA0;->c:Lcom/facebook/react/modules/core/JavaTimerManager;

    iput-wide p2, p0, LGA0;->a:J

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-boolean v0, p0, LGA0;->b:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v0, p0, LGA0;->a:J

    const v2, 0xf4240

    int-to-long v2, v2

    div-long/2addr v0, v2

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sub-long/2addr v0, v2

    const v4, 0x41855555

    long-to-float v2, v2

    sub-float/2addr v4, v2

    const/high16 v2, 0x3f800000    # 1.0f

    cmpg-float v2, v4, v2

    if-gez v2, :cond_1

    :goto_0
    return-void

    :cond_1
    iget-object v2, p0, LGA0;->c:Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object v3, v2, Lcom/facebook/react/modules/core/JavaTimerManager;->f:Ljava/lang/Object;

    monitor-enter v3

    :try_start_0
    iget-boolean v2, v2, Lcom/facebook/react/modules/core/JavaTimerManager;->o:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v3

    if-eqz v2, :cond_2

    iget-object v2, p0, LGA0;->c:Lcom/facebook/react/modules/core/JavaTimerManager;

    iget-object v2, v2, Lcom/facebook/react/modules/core/JavaTimerManager;->b:LDA0;

    long-to-double v0, v0

    invoke-interface {v2, v0, v1}, LDA0;->callIdleCallbacks(D)V

    :cond_2
    iget-object v0, p0, LGA0;->c:Lcom/facebook/react/modules/core/JavaTimerManager;

    const/4 v1, 0x0

    iput-object v1, v0, Lcom/facebook/react/modules/core/JavaTimerManager;->l:LGA0;

    return-void

    :catchall_0
    move-exception v0

    monitor-exit v3

    throw v0
.end method
