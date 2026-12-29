.class public final LNc0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Choreographer$FrameCallback;


# instance fields
.field public final a:Lcom/facebook/react/bridge/ReactContext;

.field public b:Landroid/view/Choreographer;

.field public final c:LFT;

.field public d:J

.field public e:J

.field public f:I

.field public g:I

.field public h:I

.field public i:I

.field public j:D

.field public k:Z


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 2

    const-string v0, "reactContext"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNc0;->a:Lcom/facebook/react/bridge/ReactContext;

    new-instance p1, LFT;

    invoke-direct {p1}, LFT;-><init>()V

    iput-object p1, p0, LNc0;->c:LFT;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LNc0;->d:J

    iput-wide v0, p0, LNc0;->e:J

    const-wide/high16 v0, 0x404e000000000000L    # 60.0

    iput-wide v0, p0, LNc0;->j:D

    const/4 p1, 0x1

    iput-boolean p1, p0, LNc0;->k:Z

    return-void
.end method


# virtual methods
.method public final a()I
    .locals 4

    iget-wide v0, p0, LNc0;->e:J

    long-to-double v0, v0

    iget-wide v2, p0, LNc0;->d:J

    long-to-double v2, v2

    sub-double/2addr v0, v2

    const-wide v2, 0x412e848000000000L    # 1000000.0

    div-double/2addr v0, v2

    double-to-int v0, v0

    int-to-double v0, v0

    iget-wide v2, p0, LNc0;->j:D

    mul-double/2addr v2, v0

    const/16 v0, 0x3e8

    int-to-double v0, v0

    div-double/2addr v2, v0

    const/4 v0, 0x1

    int-to-double v0, v0

    add-double/2addr v2, v0

    double-to-int v0, v2

    return v0
.end method

.method public final doFrame(J)V
    .locals 13

    iget-wide v0, p0, LNc0;->d:J

    const-wide/16 v2, -0x1

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    iput-wide p1, p0, LNc0;->d:J

    :cond_0
    iget-wide v0, p0, LNc0;->e:J

    iput-wide p1, p0, LNc0;->e:J

    iget-object v4, p0, LNc0;->c:LFT;

    monitor-enter v4

    :try_start_0
    iget-object v5, v4, LFT;->d:Ljava/util/ArrayList;

    invoke-static {v5, v0, v1, p1, p2}, LK8;->m(Ljava/util/ArrayList;JJ)Z

    move-result v5

    iget-object v6, v4, LFT;->a:Ljava/util/ArrayList;

    invoke-static {v6, v0, v1, p1, p2}, LK8;->l(Ljava/util/ArrayList;JJ)J

    move-result-wide v6

    iget-object v8, v4, LFT;->b:Ljava/util/ArrayList;

    invoke-static {v8, v0, v1, p1, p2}, LK8;->l(Ljava/util/ArrayList;JJ)J

    move-result-wide v8

    cmp-long v10, v6, v2

    const/4 v11, 0x1

    const/4 v12, 0x0

    if-nez v10, :cond_1

    cmp-long v2, v8, v2

    if-nez v2, :cond_1

    iget-boolean v2, v4, LFT;->e:Z

    goto :goto_0

    :cond_1
    cmp-long v2, v6, v8

    if-lez v2, :cond_2

    move v2, v11

    goto :goto_0

    :cond_2
    move v2, v12

    :goto_0
    if-eqz v5, :cond_3

    :goto_1
    move v12, v11

    goto :goto_2

    :cond_3
    if-eqz v2, :cond_4

    iget-object v3, v4, LFT;->c:Ljava/util/ArrayList;

    invoke-static {v3, v0, v1, p1, p2}, LK8;->m(Ljava/util/ArrayList;JJ)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_1

    :catchall_0
    move-exception p1

    goto :goto_3

    :cond_4
    :goto_2
    iget-object v0, v4, LFT;->a:Ljava/util/ArrayList;

    invoke-static {v0, p1, p2}, LK8;->j(Ljava/util/ArrayList;J)V

    iget-object v0, v4, LFT;->b:Ljava/util/ArrayList;

    invoke-static {v0, p1, p2}, LK8;->j(Ljava/util/ArrayList;J)V

    iget-object v0, v4, LFT;->c:Ljava/util/ArrayList;

    invoke-static {v0, p1, p2}, LK8;->j(Ljava/util/ArrayList;J)V

    iget-object v0, v4, LFT;->d:Ljava/util/ArrayList;

    invoke-static {v0, p1, p2}, LK8;->j(Ljava/util/ArrayList;J)V

    iput-boolean v2, v4, LFT;->e:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v4

    if-eqz v12, :cond_5

    iget p1, p0, LNc0;->i:I

    add-int/2addr p1, v11

    iput p1, p0, LNc0;->i:I

    :cond_5
    iget p1, p0, LNc0;->f:I

    add-int/2addr p1, v11

    iput p1, p0, LNc0;->f:I

    invoke-virtual {p0}, LNc0;->a()I

    move-result p1

    iget p2, p0, LNc0;->g:I

    sub-int p2, p1, p2

    sub-int/2addr p2, v11

    const/4 v0, 0x4

    if-lt p2, v0, :cond_6

    iget p2, p0, LNc0;->h:I

    add-int/2addr p2, v11

    iput p2, p0, LNc0;->h:I

    :cond_6
    iput p1, p0, LNc0;->g:I

    iget-object p1, p0, LNc0;->b:Landroid/view/Choreographer;

    if-eqz p1, :cond_7

    invoke-virtual {p1, p0}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    :cond_7
    return-void

    :goto_3
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
