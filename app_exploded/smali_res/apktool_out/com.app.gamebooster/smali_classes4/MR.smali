.class public final LMR;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/android/replay/screenshot/i;


# instance fields
.field public final a:Ljava/lang/Object;

.field public final b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public final e:Ljava/lang/Object;

.field public final f:Ljava/lang/Object;

.field public final g:Ljava/lang/Object;

.field public final h:Ljava/lang/Object;

.field public final i:Ljava/lang/Object;

.field public final j:Ljava/lang/Object;

.field public final k:Ljava/lang/Object;

.field public final l:Ljava/lang/Object;

.field public final m:Ljava/lang/Object;

.field public final n:Ljava/lang/Object;

.field public final o:Ljava/lang/Object;

.field public final p:Ljava/lang/Object;

.field public final q:Ljava/lang/Object;

.field public final r:Ljava/lang/Object;

.field public final s:Ljava/lang/Object;

.field public final t:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lio/sentry/android/replay/E;Lio/sentry/android/replay/ReplayIntegration;Lio/sentry/android/core/SentryAndroidOptions;Lio/sentry/android/replay/y;Lio/sentry/android/replay/util/b;LHu2;)V
    .locals 0

    const-string p5, "executorProvider"

    invoke-static {p1, p5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, LMR;->a:Ljava/lang/Object;

    .line 3
    iput-object p3, p0, LMR;->b:Ljava/lang/Object;

    .line 4
    iput-object p4, p0, LMR;->c:Ljava/lang/Object;

    .line 5
    iput-object p6, p0, LMR;->d:Ljava/lang/Object;

    .line 6
    iget-object p2, p1, Lio/sentry/android/replay/E;->e:Ljava/util/concurrent/ScheduledExecutorService;

    .line 7
    iput-object p2, p0, LMR;->e:Ljava/lang/Object;

    .line 8
    iget-object p1, p1, Lio/sentry/android/replay/E;->d:Lio/sentry/W1;

    .line 9
    iput-object p1, p0, LMR;->f:Ljava/lang/Object;

    .line 10
    iget p1, p4, Lio/sentry/android/replay/y;->a:I

    .line 11
    iget p2, p4, Lio/sentry/android/replay/y;->b:I

    .line 12
    invoke-virtual {p3}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object p3

    .line 13
    iget-boolean p3, p3, Lio/sentry/Y2;->q:Z

    if-eqz p3, :cond_0

    .line 14
    sget-object p3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    goto :goto_0

    .line 15
    :cond_0
    sget-object p3, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    .line 16
    :goto_0
    invoke-static {p1, p2, p3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    const-string p2, "createBitmap(...)"

    invoke-static {p1, p2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LMR;->g:Ljava/lang/Object;

    .line 17
    sget-object p1, LOM0;->c:LOM0;

    new-instance p2, Lio/sentry/android/replay/screenshot/h;

    const/4 p3, 0x0

    invoke-direct {p2, p0, p3}, Lio/sentry/android/replay/screenshot/h;-><init>(LMR;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, LMR;->h:Ljava/lang/Object;

    .line 18
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, LMR;->i:Ljava/lang/Object;

    .line 19
    new-instance p2, Lio/sentry/android/replay/util/d;

    invoke-direct {p2}, Lio/sentry/android/replay/util/d;-><init>()V

    iput-object p2, p0, LMR;->j:Ljava/lang/Object;

    .line 20
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, LMR;->k:Ljava/lang/Object;

    .line 21
    new-instance p2, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    iput-object p2, p0, LMR;->l:Ljava/lang/Object;

    .line 22
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, LMR;->m:Ljava/lang/Object;

    .line 23
    new-instance p2, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-direct {p2, p3}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p2, p0, LMR;->n:Ljava/lang/Object;

    .line 24
    sget-object p2, Lio/sentry/android/replay/screenshot/g;->i:Lio/sentry/android/replay/screenshot/g;

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p2

    iput-object p2, p0, LMR;->o:Ljava/lang/Object;

    .line 25
    new-instance p2, Lio/sentry/android/replay/screenshot/h;

    const/4 p3, 0x1

    invoke-direct {p2, p0, p3}, Lio/sentry/android/replay/screenshot/h;-><init>(LMR;I)V

    invoke-static {p1, p2}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object p1

    iput-object p1, p0, LMR;->p:Ljava/lang/Object;

    .line 26
    new-instance p1, Landroid/graphics/Rect;

    invoke-direct {p1}, Landroid/graphics/Rect;-><init>()V

    iput-object p1, p0, LMR;->q:Ljava/lang/Object;

    .line 27
    new-instance p1, Landroid/graphics/RectF;

    invoke-direct {p1}, Landroid/graphics/RectF;-><init>()V

    iput-object p1, p0, LMR;->r:Ljava/lang/Object;

    const/4 p1, 0x2

    .line 28
    new-array p2, p1, [I

    iput-object p2, p0, LMR;->s:Ljava/lang/Object;

    .line 29
    new-array p1, p1, [I

    iput-object p1, p0, LMR;->t:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LyR0;Ls11;Lax;LBd;LXj1;LO10;LX80;Ljava/lang/Iterable;LTs;Lm6;Lpo1;LX40;LK81;LTk1;Ljava/util/List;Lu10;)V
    .locals 7

    move-object/from16 v0, p12

    move-object/from16 v1, p13

    move-object/from16 v2, p16

    sget-object v3, LTA1;->c:LTA1;

    sget-object v4, LwN;->i:LwN;

    sget-object v5, LyV0;->v:LyV0;

    const-string v6, "moduleDescriptor"

    invoke-static {p2, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "extensionRegistryLite"

    invoke-static {v0, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "kotlinTypeChecker"

    invoke-static {v1, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "enumEntriesDeserializationSupport"

    invoke-static {v2, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 30
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 31
    iput-object p1, p0, LMR;->a:Ljava/lang/Object;

    .line 32
    iput-object p2, p0, LMR;->b:Ljava/lang/Object;

    .line 33
    iput-object v3, p0, LMR;->c:Ljava/lang/Object;

    .line 34
    iput-object p3, p0, LMR;->d:Ljava/lang/Object;

    .line 35
    iput-object p4, p0, LMR;->e:Ljava/lang/Object;

    .line 36
    iput-object p5, p0, LMR;->f:Ljava/lang/Object;

    .line 37
    iput-object v4, p0, LMR;->g:Ljava/lang/Object;

    .line 38
    iput-object p6, p0, LMR;->h:Ljava/lang/Object;

    .line 39
    iput-object v5, p0, LMR;->i:Ljava/lang/Object;

    .line 40
    iput-object p7, p0, LMR;->j:Ljava/lang/Object;

    .line 41
    iput-object p8, p0, LMR;->k:Ljava/lang/Object;

    move-object/from16 p1, p9

    .line 42
    iput-object p1, p0, LMR;->l:Ljava/lang/Object;

    .line 43
    sget-object p1, LHF;->a:LyV0;

    iput-object p1, p0, LMR;->m:Ljava/lang/Object;

    move-object/from16 p1, p10

    .line 44
    iput-object p1, p0, LMR;->n:Ljava/lang/Object;

    move-object/from16 p1, p11

    .line 45
    iput-object p1, p0, LMR;->o:Ljava/lang/Object;

    .line 46
    iput-object v0, p0, LMR;->p:Ljava/lang/Object;

    .line 47
    iput-object v1, p0, LMR;->q:Ljava/lang/Object;

    move-object/from16 p1, p15

    .line 48
    iput-object p1, p0, LMR;->r:Ljava/lang/Object;

    .line 49
    iput-object v2, p0, LMR;->s:Ljava/lang/Object;

    .line 50
    new-instance p1, Lix;

    invoke-direct {p1, p0}, Lix;-><init>(LMR;)V

    iput-object p1, p0, LMR;->t:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LyR0;Ls11;Lsr2;LbA2;LXj1;Ljava/lang/Iterable;LTs;Lm6;Lpo1;LX40;LK81;LTk1;I)V
    .locals 17

    sget-object v7, LX81;->e:LX81;

    sget-object v0, LZ81;->h:LZ81;

    const/high16 v1, 0x10000

    and-int v1, p13, v1

    if-eqz v1, :cond_0

    .line 51
    sget-object v1, LK81;->b:LJ81;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 52
    sget-object v1, LJ81;->b:LL81;

    move-object v13, v1

    goto :goto_0

    :cond_0
    move-object/from16 v13, p11

    .line 53
    :goto_0
    sget-object v1, LsQ;->a:LsQ;

    invoke-static {v1}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v15

    const/high16 v1, 0x80000

    and-int v1, p13, v1

    if-eqz v1, :cond_1

    .line 54
    sget-object v0, LV81;->f:LV81;

    :cond_1
    move-object/from16 v16, v0

    .line 55
    sget-object v6, LO10;->V8:LyV0;

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move-object/from16 v14, p12

    invoke-direct/range {v0 .. v16}, LMR;-><init>(LyR0;Ls11;Lax;LBd;LXj1;LO10;LX80;Ljava/lang/Iterable;LTs;Lm6;Lpo1;LX40;LK81;LTk1;Ljava/util/List;Lu10;)V

    return-void
.end method

.method public static final f(Ljava/util/concurrent/atomic/AtomicInteger;LMR;Landroid/view/View;[Lio/sentry/android/core/internal/threaddump/b;Lio/sentry/android/replay/viewhierarchy/g;IIZ)V
    .locals 9

    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I

    move-result p0

    if-nez p0, :cond_2

    iget-object p0, p1, LMR;->e:Ljava/lang/Object;

    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v0, Lio/sentry/android/replay/util/f;

    new-instance v1, Lio/sentry/android/replay/screenshot/f;

    move-object v2, p1

    move-object v6, p2

    move-object v3, p3

    move-object v7, p4

    move v4, p5

    move v5, p6

    move/from16 v8, p7

    invoke-direct/range {v1 .. v8}, Lio/sentry/android/replay/screenshot/f;-><init>(LMR;[Lio/sentry/android/core/internal/threaddump/b;IILandroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Z)V

    const-string p2, "screenshot_recorder.composite"

    invoke-direct {v0, v1, p2}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-interface {p0, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object p0

    if-nez p0, :cond_2

    array-length p0, p3

    const/4 p2, 0x0

    :goto_0
    if-ge p2, p0, :cond_1

    aget-object p4, p3, p2

    if-eqz p4, :cond_0

    iget-object p4, p4, Lio/sentry/android/core/internal/threaddump/b;->c:Ljava/lang/Object;

    check-cast p4, Landroid/graphics/Bitmap;

    invoke-virtual {p4}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result p5

    if-nez p5, :cond_0

    invoke-virtual {p4}, Landroid/graphics/Bitmap;->recycle()V

    :cond_0
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, LMR;->j()V

    :cond_2
    return-void
.end method


# virtual methods
.method public a()Z
    .locals 1

    iget-object v0, p0, LMR;->i:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    return v0
.end method

.method public b()V
    .locals 4

    iget-object v0, p0, LMR;->n:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LMR;->i:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LMR;->g:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object v0, p0, LMR;->e:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v1, Lio/sentry/android/replay/util/f;

    new-instance v2, Lio/sentry/android/replay/screenshot/d;

    const/4 v3, 0x1

    invoke-direct {v2, p0, v3}, Lio/sentry/android/replay/screenshot/d;-><init>(LMR;I)V

    const-string v3, "PixelCopyStrategy.emit"

    invoke-direct {v1, v2, v3}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v0

    if-nez v0, :cond_2

    invoke-virtual {p0}, LMR;->j()V

    :cond_2
    :goto_0
    return-void

    :cond_3
    :goto_1
    invoke-virtual {p0}, LMR;->j()V

    return-void
.end method

.method public c(Landroid/view/View;)V
    .locals 6

    iget-object v0, p0, LMR;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-static {p1}, Lio/sentry/config/a;->A(Landroid/view/View;)Landroid/view/Window;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "Window is invalid, not capturing screenshot"

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void

    :cond_0
    iget-object v3, p0, LMR;->n:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v4, 0x1

    invoke-virtual {v3, v2, v4}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "PixelCopyStrategy capture is already in flight, skipping"

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object p1, p0, LMR;->d:Ljava/lang/Object;

    check-cast p1, LHu2;

    invoke-virtual {p1}, LHu2;->invoke()Ljava/lang/Object;

    return-void

    :cond_1
    iget-object v3, p0, LMR;->m:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object v0, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v1, "PixelCopyStrategy is closed, not capturing screenshot"

    new-array v2, v2, [Ljava/lang/Object;

    invoke-interface {p1, v0, v1, v2}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    invoke-virtual {p0}, LMR;->j()V

    return-void

    :cond_2
    :try_start_0
    iget-object v3, p0, LMR;->k:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v3, p0, LMR;->g:Ljava/lang/Object;

    check-cast v3, Landroid/graphics/Bitmap;

    new-instance v4, Lio/sentry/android/core/internal/util/j;

    const/4 v5, 0x1

    invoke-direct {v4, v5, p0, p1}, Lio/sentry/android/core/internal/util/j;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iget-object p1, p0, LMR;->f:Ljava/lang/Object;

    check-cast p1, Lio/sentry/W1;

    iget-object p1, p1, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast p1, Landroid/os/Handler;

    invoke-static {v1, v3, v4, p1}, Landroid/view/PixelCopy;->request(Landroid/view/Window;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v1, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v3, "Failed to capture replay recording"

    invoke-interface {v0, v1, v3, p1}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object p1, p0, LMR;->l:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    iget-object p1, p0, LMR;->i:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    invoke-virtual {p0}, LMR;->j()V

    return-void
.end method

.method public close()V
    .locals 2

    iget-object v0, p0, LMR;->m:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, LMR;->l:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    invoke-virtual {p0}, LMR;->g()V

    return-void
.end method

.method public d(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Z)V
    .locals 4

    iget-object p1, p0, LMR;->b:Ljava/lang/Object;

    check-cast p1, Lio/sentry/android/core/SentryAndroidOptions;

    iget-object v0, p0, LMR;->g:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Bitmap;

    iget-object v1, p0, LMR;->m:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_2

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, LMR;->j:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/util/d;

    iget-object v3, p0, LMR;->h:Ljava/lang/Object;

    invoke-interface {v3}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/graphics/Matrix;

    invoke-virtual {v1, v0, p2, v3}, Lio/sentry/android/replay/util/d;->c(Landroid/graphics/Bitmap;Lio/sentry/android/replay/viewhierarchy/g;Landroid/graphics/Matrix;)Ljava/util/List;

    invoke-virtual {p1}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object p1, p0, LMR;->a:Ljava/lang/Object;

    check-cast p1, Lio/sentry/android/replay/ReplayIntegration;

    invoke-virtual {p1, v0}, Lio/sentry/android/replay/ReplayIntegration;->h0(Landroid/graphics/Bitmap;)V

    iget-object p1, p0, LMR;->i:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object p1, p0, LMR;->k:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    if-eqz p3, :cond_1

    iget-object p1, p0, LMR;->l:Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    :cond_1
    return-void

    :cond_2
    :goto_0
    invoke-virtual {p1}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object p1

    sget-object p2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string p3, "PixelCopyStrategy is closed, skipping masking"

    new-array v0, v2, [Ljava/lang/Object;

    invoke-interface {p1, p2, p3, v0}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public e(Landroid/view/View;Ljava/util/ArrayList;Lio/sentry/android/replay/viewhierarchy/g;Z)V
    .locals 18

    move-object/from16 v2, p0

    iget-object v0, v2, LMR;->t:Ljava/lang/Object;

    move-object v13, v0

    check-cast v13, [I

    iget-object v0, v2, LMR;->s:Ljava/lang/Object;

    check-cast v0, [I

    move-object/from16 v3, p1

    invoke-virtual {v3, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    const/4 v14, 0x0

    aget v6, v0, v14

    const/4 v15, 0x1

    aget v7, v0, v15

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v0

    new-array v4, v0, [Lio/sentry/android/core/internal/threaddump/b;

    new-instance v1, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->size()I

    move-result v0

    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    invoke-interface/range {p2 .. p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v16

    move-object v3, v4

    move v4, v14

    :goto_0
    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_4

    add-int/lit8 v17, v4, 0x1

    invoke-interface/range {v16 .. v16}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/viewhierarchy/e;

    iget-object v0, v0, Lio/sentry/android/replay/viewhierarchy/e;->h:Ljava/lang/ref/WeakReference;

    invoke-virtual {v0}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/view/SurfaceView;

    const/4 v5, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v8

    if-eqz v8, :cond_0

    invoke-interface {v8}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v8

    goto :goto_1

    :cond_0
    move-object v8, v5

    :goto_1
    if-eqz v0, :cond_3

    if-eqz v8, :cond_3

    invoke-virtual {v8}, Landroid/view/Surface;->isValid()Z

    move-result v8

    if-nez v8, :cond_1

    :goto_2
    move-object/from16 v5, p3

    move/from16 v8, p4

    move-object v4, v3

    move-object/from16 v3, p1

    goto/16 :goto_7

    :cond_1
    :try_start_0
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v8

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v9

    sget-object v10, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v8, v9, v10}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    :try_start_1
    invoke-virtual {v0, v13}, Landroid/view/View;->getLocationOnScreen([I)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_4

    move-object v2, v5

    :try_start_2
    aget v5, v13, v14
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    move v10, v6

    :try_start_3
    aget v6, v13, v15

    move-object v8, v0

    new-instance v0, Lio/sentry/android/replay/screenshot/e;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    move-object/from16 v9, p3

    move/from16 v12, p4

    move v11, v7

    move-object v14, v8

    move-object/from16 v8, p1

    move-object v7, v1

    move-object/from16 v1, p0

    :try_start_4
    invoke-direct/range {v0 .. v12}, Lio/sentry/android/replay/screenshot/e;-><init>(LMR;Landroid/graphics/Bitmap;[Lio/sentry/android/core/internal/threaddump/b;IIILjava/util/concurrent/atomic/AtomicInteger;Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;IIZ)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move-object v4, v7

    move v6, v10

    move v7, v11

    :try_start_5
    iget-object v5, v1, LMR;->f:Ljava/lang/Object;

    check-cast v5, Lio/sentry/W1;

    iget-object v5, v5, Lio/sentry/W1;->b:Ljava/lang/Object;

    check-cast v5, Landroid/os/Handler;

    invoke-static {v14, v2, v0, v5}, Landroid/view/PixelCopy;->request(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    move-object v1, v4

    goto :goto_8

    :catchall_0
    move-exception v0

    :goto_3
    move-object v5, v2

    goto :goto_5

    :catchall_1
    move-exception v0

    move-object v4, v7

    move v6, v10

    move v7, v11

    goto :goto_3

    :catchall_2
    move-exception v0

    move-object v4, v1

    move v6, v10

    :goto_4
    move-object/from16 v1, p0

    goto :goto_3

    :catchall_3
    move-exception v0

    move-object v4, v1

    goto :goto_4

    :catchall_4
    move-exception v0

    move-object v4, v1

    move-object v1, v2

    move-object v2, v5

    goto :goto_5

    :catchall_5
    move-exception v0

    move-object v4, v1

    move-object v1, v2

    :goto_5
    iget-object v2, v1, LMR;->b:Ljava/lang/Object;

    check-cast v2, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v2}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v8, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v9, "Failed to capture SurfaceView"

    invoke-interface {v2, v8, v9, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v5, :cond_2

    invoke-virtual {v5}, Landroid/graphics/Bitmap;->recycle()V

    :cond_2
    move-object/from16 v5, p3

    move/from16 v8, p4

    move-object v2, v1

    move-object v1, v4

    move-object v4, v3

    move-object/from16 v3, p1

    invoke-static/range {v1 .. v8}, LMR;->f(Ljava/util/concurrent/atomic/AtomicInteger;LMR;Landroid/view/View;[Lio/sentry/android/core/internal/threaddump/b;Lio/sentry/android/replay/viewhierarchy/g;IIZ)V

    :goto_6
    move-object v3, v4

    goto :goto_8

    :cond_3
    move-object/from16 v2, p0

    goto :goto_2

    :goto_7
    invoke-static/range {v1 .. v8}, LMR;->f(Ljava/util/concurrent/atomic/AtomicInteger;LMR;Landroid/view/View;[Lio/sentry/android/core/internal/threaddump/b;Lio/sentry/android/replay/viewhierarchy/g;IIZ)V

    goto :goto_6

    :goto_8
    const/4 v14, 0x0

    move-object/from16 v2, p0

    move/from16 v4, v17

    goto/16 :goto_0

    :cond_4
    return-void
.end method

.method public g()V
    .locals 3

    iget-object v0, p0, LMR;->n:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lio/sentry/android/replay/util/f;

    new-instance v1, Lio/sentry/android/replay/screenshot/d;

    const/4 v2, 0x0

    invoke-direct {v1, p0, v2}, Lio/sentry/android/replay/screenshot/d;-><init>(LMR;I)V

    const-string v2, "PixelCopyStrategy.close"

    invoke-direct {v0, v1, v2}, Lio/sentry/android/replay/util/f;-><init>(Ljava/lang/Runnable;Ljava/lang/String;)V

    iget-object v1, p0, LMR;->e:Ljava/lang/Object;

    check-cast v1, Ljava/util/concurrent/ScheduledExecutorService;

    invoke-interface {v1, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Lio/sentry/android/replay/util/f;->run()V

    :cond_0
    return-void
.end method

.method public h(LUj1;Lq41;LQU1;LBm2;LRn;LZR;)LBL0;
    .locals 11

    const-string v0, "nameResolver"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "metadataVersion"

    move-object/from16 v7, p5

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v1, LBL0;

    const/4 v9, 0x0

    sget-object v10, Ls00;->a:Ls00;

    move-object v2, p0

    move-object v4, p1

    move-object v3, p2

    move-object v5, p3

    move-object v6, p4

    move-object/from16 v8, p6

    invoke-direct/range {v1 .. v10}, LBL0;-><init>(LMR;Lq41;LlM;LQU1;LBm2;LRn;LZR;Lrg2;Ljava/util/List;)V

    return-object v1
.end method

.method public i(Lkx;)Ldx;
    .locals 2

    const-string v0, "classId"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LMR;->t:Ljava/lang/Object;

    check-cast v0, Lix;

    sget-object v1, Lix;->c:Ljava/util/Set;

    const/4 v1, 0x0

    invoke-virtual {v0, p1, v1}, Lix;->a(Lkx;LZw;)Ldx;

    move-result-object p1

    return-object p1
.end method

.method public j()V
    .locals 2

    iget-object v0, p0, LMR;->n:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    iget-object v0, p0, LMR;->m:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, LMR;->g()V

    :cond_0
    return-void
.end method

.method public onContentChanged()V
    .locals 2

    iget-object v0, p0, LMR;->k:Ljava/lang/Object;

    check-cast v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    return-void
.end method
