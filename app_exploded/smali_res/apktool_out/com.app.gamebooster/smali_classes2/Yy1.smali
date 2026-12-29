.class public final LYy1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static f:LYy1;


# instance fields
.field public a:Lty2;

.field public final b:[Ljava/util/ArrayDeque;

.field public c:I

.field public d:Z

.field public final e:Lcl1;


# direct methods
.method public constructor <init>(Lyw;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, LXy1;->g:Lv10;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    new-array v1, v0, [Ljava/util/ArrayDeque;

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    new-instance v3, Ljava/util/ArrayDeque;

    invoke-direct {v3}, Ljava/util/ArrayDeque;-><init>()V

    aput-object v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    iput-object v1, p0, LYy1;->b:[Ljava/util/ArrayDeque;

    new-instance v0, Lcl1;

    const/4 v1, 0x2

    invoke-direct {v0, p0, v1}, Lcl1;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, LYy1;->e:Lcl1;

    new-instance v0, LWy1;

    invoke-direct {v0, p0, p1}, LWy1;-><init>(LYy1;Lyw;)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 4

    iget v0, p0, LYy1;->c:I

    const/4 v1, 0x0

    if-ltz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v1

    :goto_0
    invoke-static {v0}, LR81;->k(Z)V

    iget v0, p0, LYy1;->c:I

    if-nez v0, :cond_2

    iget-boolean v0, p0, LYy1;->d:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, LYy1;->a:Lty2;

    if-eqz v0, :cond_1

    const-string v2, "callback"

    iget-object v3, p0, LYy1;->e:Lcl1;

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/Choreographer;

    invoke-virtual {v0, v3}, Landroid/view/Choreographer;->removeFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    :cond_1
    iput-boolean v1, p0, LYy1;->d:Z

    :cond_2
    return-void
.end method

.method public final b(LXy1;Landroid/view/Choreographer$FrameCallback;)V
    .locals 2

    const-string v0, "callback"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LYy1;->b:[Ljava/util/ArrayDeque;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LYy1;->b:[Ljava/util/ArrayDeque;

    iget p1, p1, LXy1;->a:I

    aget-object p1, v1, p1

    invoke-virtual {p1, p2}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    iget p1, p0, LYy1;->c:I

    const/4 p2, 0x1

    add-int/2addr p1, p2

    iput p1, p0, LYy1;->c:I

    if-lez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    invoke-static {p2}, LR81;->k(Z)V

    invoke-virtual {p0}, LYy1;->c()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0

    throw p1
.end method

.method public final c()V
    .locals 3

    iget-boolean v0, p0, LYy1;->d:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LYy1;->a:Lty2;

    if-nez v0, :cond_0

    new-instance v0, LWy1;

    invoke-direct {v0, p0}, LWy1;-><init>(LYy1;)V

    invoke-static {v0}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)Z

    return-void

    :cond_0
    const-string v1, "callback"

    iget-object v2, p0, LYy1;->e:Lcl1;

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, Lty2;->a:Ljava/lang/Object;

    check-cast v0, Landroid/view/Choreographer;

    invoke-virtual {v0, v2}, Landroid/view/Choreographer;->postFrameCallback(Landroid/view/Choreographer$FrameCallback;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LYy1;->d:Z

    :cond_1
    return-void
.end method

.method public final d(LXy1;Landroid/view/Choreographer$FrameCallback;)V
    .locals 2

    iget-object v0, p0, LYy1;->b:[Ljava/util/ArrayDeque;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, LYy1;->b:[Ljava/util/ArrayDeque;

    iget p1, p1, LXy1;->a:I

    aget-object p1, v1, p1

    invoke-virtual {p1, p2}, Ljava/util/ArrayDeque;->removeFirstOccurrence(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget p1, p0, LYy1;->c:I

    add-int/lit8 p1, p1, -0x1

    iput p1, p0, LYy1;->c:I

    invoke-virtual {p0}, LYy1;->a()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
    const-string p1, "ReactNative"

    const-string p2, "Tried to remove non-existent frame callback"

    invoke-static {p1, p2}, Lv50;->h(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    monitor-exit v0

    throw p1
.end method
