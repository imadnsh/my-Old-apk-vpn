.class public abstract Lio/sentry/android/replay/capture/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lio/sentry/android/replay/capture/k;


# static fields
.field public static final synthetic u:[LqF0;


# instance fields
.field public final a:Lio/sentry/U2;

.field public final b:Lio/sentry/h0;

.field public final c:Lio/sentry/transport/f;

.field public final d:Ljava/util/concurrent/ScheduledExecutorService;

.field public final e:Ljava/util/concurrent/ScheduledExecutorService;

.field public final f:LYi;

.field public final g:Ljava/util/concurrent/atomic/AtomicBoolean;

.field public h:Lio/sentry/android/replay/i;

.field public final i:Lio/sentry/android/replay/capture/b;

.field public final j:Lio/sentry/android/replay/capture/b;

.field public final k:Ljava/util/concurrent/atomic/AtomicLong;

.field public final l:Lio/sentry/android/replay/capture/b;

.field public final m:Lio/sentry/android/replay/capture/b;

.field public final n:Lio/sentry/android/replay/capture/b;

.field public final o:Lio/sentry/android/replay/capture/b;

.field public final p:Lio/sentry/android/replay/capture/b;

.field public final q:Ljava/util/concurrent/ConcurrentLinkedDeque;

.field public final r:Ljava/lang/Object;

.field public final s:Ljava/util/LinkedHashSet;

.field public final t:Ljava/util/LinkedHashSet;


# direct methods
.method static constructor <clinit>()V
    .locals 11

    new-instance v0, LL31;

    const-class v1, Lio/sentry/android/replay/capture/c;

    const-string v2, "recorderConfig"

    const-string v3, "getRecorderConfig$sentry_android_replay_release()Lio/sentry/android/replay/ScreenshotRecorderConfig;"

    const/4 v4, 0x0

    invoke-direct {v0, v1, v2, v3, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v2, LL31;

    const-string v3, "segmentTimestamp"

    const-string v5, "getSegmentTimestamp()Ljava/util/Date;"

    invoke-direct {v2, v1, v3, v5, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v3, LL31;

    const-string v5, "screenAtStart"

    const-string v6, "getScreenAtStart()Ljava/lang/String;"

    invoke-direct {v3, v1, v5, v6, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v5, LL31;

    const-string v6, "currentReplayId"

    const-string v7, "getCurrentReplayId()Lio/sentry/protocol/SentryId;"

    invoke-direct {v5, v1, v6, v7, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v6, LL31;

    const-string v7, "currentSegment"

    const-string v8, "getCurrentSegment()I"

    invoke-direct {v6, v1, v7, v8, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v7, LL31;

    const-string v8, "replayType"

    const-string v9, "getReplayType()Lio/sentry/SentryReplayEvent$ReplayType;"

    invoke-direct {v7, v1, v8, v9, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    new-instance v8, LL31;

    const-string v9, "isFlushed"

    const-string v10, "isFlushed()Z"

    invoke-direct {v8, v1, v9, v10, v4}, LL31;-><init>(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;I)V

    const/4 v1, 0x7

    new-array v1, v1, [LqF0;

    aput-object v0, v1, v4

    const/4 v0, 0x1

    aput-object v2, v1, v0

    const/4 v0, 0x2

    aput-object v3, v1, v0

    const/4 v0, 0x3

    aput-object v5, v1, v0

    const/4 v0, 0x4

    aput-object v6, v1, v0

    const/4 v0, 0x5

    aput-object v7, v1, v0

    const/4 v0, 0x6

    aput-object v8, v1, v0

    sput-object v1, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    return-void
.end method

.method public constructor <init>(Lio/sentry/U2;Lio/sentry/h0;Lio/sentry/transport/f;Ljava/util/concurrent/ScheduledExecutorService;Ljava/util/concurrent/ScheduledExecutorService;)V
    .locals 1

    const-string v0, "options"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "dateProvider"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "replayExecutor"

    invoke-static {p4, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "persistingExecutor"

    invoke-static {p5, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->a:Lio/sentry/U2;

    iput-object p2, p0, Lio/sentry/android/replay/capture/c;->b:Lio/sentry/h0;

    iput-object p3, p0, Lio/sentry/android/replay/capture/c;->c:Lio/sentry/transport/f;

    iput-object p4, p0, Lio/sentry/android/replay/capture/c;->d:Ljava/util/concurrent/ScheduledExecutorService;

    iput-object p5, p0, Lio/sentry/android/replay/capture/c;->e:Ljava/util/concurrent/ScheduledExecutorService;

    new-instance p1, LYi;

    invoke-direct {p1, p3}, LYi;-><init>(Lio/sentry/transport/f;)V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->f:LYi;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->g:Ljava/util/concurrent/atomic/AtomicBoolean;

    new-instance p1, Lio/sentry/android/replay/capture/b;

    const/4 p2, 0x4

    invoke-direct {p1, p0, p0, p2}, Lio/sentry/android/replay/capture/b;-><init>(Lio/sentry/android/replay/capture/c;Lio/sentry/android/replay/capture/c;I)V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->i:Lio/sentry/android/replay/capture/b;

    new-instance p1, Lio/sentry/android/replay/capture/b;

    const/4 p2, 0x5

    invoke-direct {p1, p0, p0, p2}, Lio/sentry/android/replay/capture/b;-><init>(Lio/sentry/android/replay/capture/c;Lio/sentry/android/replay/capture/c;I)V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->j:Lio/sentry/android/replay/capture/b;

    new-instance p1, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {p1}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->k:Ljava/util/concurrent/atomic/AtomicLong;

    new-instance p1, Lio/sentry/android/replay/capture/b;

    const/4 p2, 0x6

    invoke-direct {p1, p0, p0, p2}, Lio/sentry/android/replay/capture/b;-><init>(Lio/sentry/android/replay/capture/c;Lio/sentry/android/replay/capture/c;I)V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->l:Lio/sentry/android/replay/capture/b;

    sget-object p1, Lio/sentry/protocol/w;->b:Lio/sentry/protocol/w;

    new-instance p2, Lio/sentry/android/replay/capture/b;

    invoke-direct {p2, p1, p0, p0}, Lio/sentry/android/replay/capture/b;-><init>(Ljava/lang/Object;Lio/sentry/android/replay/capture/c;Lio/sentry/android/replay/capture/c;)V

    iput-object p2, p0, Lio/sentry/android/replay/capture/c;->m:Lio/sentry/android/replay/capture/b;

    new-instance p1, Lio/sentry/android/replay/capture/b;

    const/4 p2, 0x1

    invoke-direct {p1, p0, p0, p2}, Lio/sentry/android/replay/capture/b;-><init>(Lio/sentry/android/replay/capture/c;Lio/sentry/android/replay/capture/c;I)V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->n:Lio/sentry/android/replay/capture/b;

    new-instance p1, Lio/sentry/android/replay/capture/b;

    const/4 p2, 0x2

    invoke-direct {p1, p0, p0, p2}, Lio/sentry/android/replay/capture/b;-><init>(Lio/sentry/android/replay/capture/c;Lio/sentry/android/replay/capture/c;I)V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->o:Lio/sentry/android/replay/capture/b;

    new-instance p1, Lio/sentry/android/replay/capture/b;

    const/4 p2, 0x3

    invoke-direct {p1, p0, p0, p2}, Lio/sentry/android/replay/capture/b;-><init>(Lio/sentry/android/replay/capture/c;Lio/sentry/android/replay/capture/c;I)V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->p:Lio/sentry/android/replay/capture/b;

    new-instance p1, Ljava/util/concurrent/ConcurrentLinkedDeque;

    invoke-direct {p1}, Ljava/util/concurrent/ConcurrentLinkedDeque;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->q:Ljava/util/concurrent/ConcurrentLinkedDeque;

    new-instance p1, Ljava/lang/Object;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->r:Ljava/lang/Object;

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->s:Ljava/util/LinkedHashSet;

    new-instance p1, Ljava/util/LinkedHashSet;

    invoke-direct {p1}, Ljava/util/LinkedHashSet;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/capture/c;->t:Ljava/util/LinkedHashSet;

    return-void
.end method

.method public static g(Lio/sentry/android/replay/capture/c;JLjava/util/Date;Lio/sentry/protocol/w;IIIII)Lio/sentry/android/replay/capture/j;
    .locals 21

    move-object/from16 v0, p0

    iget-object v1, v0, Lio/sentry/android/replay/capture/c;->o:Lio/sentry/android/replay/capture/b;

    sget-object v2, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v3, 0x5

    aget-object v3, v2, v3

    invoke-virtual {v1, v0, v3}, Lio/sentry/android/replay/capture/b;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v1

    move-object v12, v1

    check-cast v12, Lio/sentry/V2;

    iget-object v13, v0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    iget-object v1, v0, Lio/sentry/android/replay/capture/c;->l:Lio/sentry/android/replay/capture/b;

    const/4 v3, 0x2

    aget-object v2, v2, v3

    invoke-virtual {v1, v0, v2}, Lio/sentry/android/replay/capture/b;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v16, v1

    check-cast v16, Ljava/lang/String;

    iget-object v1, v0, Lio/sentry/android/replay/capture/c;->q:Ljava/util/concurrent/ConcurrentLinkedDeque;

    const-string v2, "replayId"

    move-object/from16 v8, p4

    invoke-static {v8, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "replayType"

    invoke-static {v12, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "events"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, v0, Lio/sentry/android/replay/capture/c;->r:Ljava/lang/Object;

    monitor-enter v2

    :try_start_0
    iget-object v3, v0, Lio/sentry/android/replay/capture/c;->s:Ljava/util/LinkedHashSet;

    invoke-static {v3}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    iget-object v4, v0, Lio/sentry/android/replay/capture/c;->t:Ljava/util/LinkedHashSet;

    invoke-static {v4}, Ltz;->u1(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v4

    iget-object v5, v0, Lio/sentry/android/replay/capture/c;->s:Ljava/util/LinkedHashSet;

    invoke-interface {v5}, Ljava/util/Set;->clear()V

    iget-object v5, v0, Lio/sentry/android/replay/capture/c;->t:Ljava/util/LinkedHashSet;

    invoke-interface {v5}, Ljava/util/Set;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    move-object/from16 v19, v3

    check-cast v19, Ljava/util/List;

    move-object/from16 v20, v4

    check-cast v20, Ljava/util/List;

    iget-object v3, v0, Lio/sentry/android/replay/capture/c;->b:Lio/sentry/h0;

    iget-object v4, v0, Lio/sentry/android/replay/capture/c;->a:Lio/sentry/U2;

    const/16 v17, 0x0

    move-wide/from16 v5, p1

    move-object/from16 v7, p3

    move/from16 v9, p5

    move/from16 v10, p6

    move/from16 v11, p7

    move/from16 v14, p8

    move/from16 v15, p9

    move-object/from16 v18, v1

    invoke-static/range {v3 .. v20}, Lio/sentry/android/replay/capture/g;->a(Lio/sentry/h0;Lio/sentry/U2;JLjava/util/Date;Lio/sentry/protocol/w;IIILio/sentry/V2;Lio/sentry/android/replay/i;IILjava/lang/String;Ljava/util/List;Ljava/util/Deque;Ljava/util/List;Ljava/util/List;)Lio/sentry/android/replay/capture/j;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit v2

    throw v0
.end method


# virtual methods
.method public d(Landroid/view/MotionEvent;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual {v0}, Lio/sentry/android/replay/capture/c;->j()Lio/sentry/android/replay/y;

    move-result-object v2

    if-eqz v2, :cond_f

    iget-object v3, v0, Lio/sentry/android/replay/capture/c;->f:LYi;

    iget-object v4, v3, LYi;->c:Ljava/lang/Object;

    check-cast v4, Lio/sentry/transport/f;

    iget-object v5, v3, LYi;->d:Ljava/lang/Object;

    check-cast v5, Ljava/util/LinkedHashMap;

    iget v6, v2, Lio/sentry/android/replay/y;->d:F

    iget v2, v2, Lio/sentry/android/replay/y;->c:F

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v7

    const/4 v9, -0x1

    const/4 v10, 0x0

    if-eqz v7, :cond_d

    const/4 v12, 0x1

    if-eq v7, v12, :cond_b

    const/4 v12, 0x2

    if-eq v7, v12, :cond_2

    const/4 v3, 0x3

    if-eq v7, v3, :cond_1

    const/4 v3, 0x5

    if-eq v7, v3, :cond_d

    const/4 v3, 0x6

    if-eq v7, v3, :cond_b

    :cond_0
    :goto_0
    const/4 v11, 0x0

    goto/16 :goto_4

    :cond_1
    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->clear()V

    new-instance v3, Lio/sentry/rrweb/g;

    invoke-direct {v3}, Lio/sentry/rrweb/g;-><init>()V

    invoke-interface {v4}, Lio/sentry/transport/f;->a()J

    move-result-wide v4

    iput-wide v4, v3, Lio/sentry/rrweb/b;->b:J

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getX()F

    move-result v4

    mul-float/2addr v4, v2

    iput v4, v3, Lio/sentry/rrweb/g;->f:F

    invoke-virtual {v1}, Landroid/view/MotionEvent;->getY()F

    move-result v1

    mul-float/2addr v1, v6

    iput v1, v3, Lio/sentry/rrweb/g;->g:F

    iput v10, v3, Lio/sentry/rrweb/g;->e:I

    iput v10, v3, Lio/sentry/rrweb/g;->i:I

    sget-object v1, Lio/sentry/rrweb/f;->TouchCancel:Lio/sentry/rrweb/f;

    iput-object v1, v3, Lio/sentry/rrweb/g;->d:Lio/sentry/rrweb/f;

    invoke-static {v3}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    goto/16 :goto_4

    :cond_2
    invoke-interface {v4}, Lio/sentry/transport/f;->a()J

    move-result-wide v12

    iget-wide v14, v3, LYi;->b:J

    const-wide/16 v10, 0x0

    cmp-long v4, v14, v10

    if-eqz v4, :cond_3

    const/16 v4, 0x32

    move-wide/from16 v16, v10

    int-to-long v10, v4

    add-long/2addr v14, v10

    cmp-long v4, v14, v12

    if-lez v4, :cond_4

    goto :goto_0

    :cond_3
    move-wide/from16 v16, v10

    :cond_4
    iput-wide v12, v3, LYi;->b:J

    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->keySet()Ljava/util/Set;

    move-result-object v4

    const-string v10, "<get-keys>(...)"

    invoke-static {v4, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_1
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v10

    if-eqz v10, :cond_7

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v11

    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v11

    if-ne v11, v9, :cond_5

    goto :goto_1

    :cond_5
    iget-wide v14, v3, LYi;->a:J

    cmp-long v14, v14, v16

    if-nez v14, :cond_6

    iput-wide v12, v3, LYi;->a:J

    :cond_6
    invoke-virtual {v5, v10}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v10, Ljava/util/Collection;

    new-instance v14, Lio/sentry/rrweb/h;

    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->getX(I)F

    move-result v15

    mul-float/2addr v15, v2

    iput v15, v14, Lio/sentry/rrweb/h;->b:F

    invoke-virtual {v1, v11}, Landroid/view/MotionEvent;->getY(I)F

    move-result v11

    mul-float/2addr v11, v6

    iput v11, v14, Lio/sentry/rrweb/h;->c:F

    const/4 v11, 0x0

    iput v11, v14, Lio/sentry/rrweb/h;->a:I

    iget-wide v7, v3, LYi;->a:J

    sub-long v7, v12, v7

    iput-wide v7, v14, Lio/sentry/rrweb/h;->d:J

    invoke-interface {v10, v14}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_7
    iget-wide v1, v3, LYi;->a:J

    sub-long v1, v12, v1

    const-wide/16 v6, 0x1f4

    cmp-long v4, v1, v6

    if-lez v4, :cond_0

    new-instance v4, Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/AbstractMap;->size()I

    move-result v6

    invoke-direct {v4, v6}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->entrySet()Ljava/util/Set;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v6

    :cond_8
    :goto_2
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/Map$Entry;

    invoke-interface {v7}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Number;

    invoke-virtual {v8}, Ljava/lang/Number;->intValue()I

    move-result v8

    invoke-interface {v7}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/ArrayList;

    invoke-interface {v7}, Ljava/util/Collection;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_8

    new-instance v9, Lio/sentry/rrweb/i;

    invoke-direct {v9}, Lio/sentry/rrweb/i;-><init>()V

    iput-wide v12, v9, Lio/sentry/rrweb/b;->b:J

    new-instance v10, Ljava/util/ArrayList;

    const/16 v11, 0xa

    invoke-static {v7, v11}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v14

    invoke-direct {v10, v14}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v14

    if-eqz v14, :cond_9

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Lio/sentry/rrweb/h;

    move-wide/from16 v18, v12

    iget-wide v11, v14, Lio/sentry/rrweb/h;->d:J

    sub-long/2addr v11, v1

    iput-wide v11, v14, Lio/sentry/rrweb/h;->d:J

    invoke-virtual {v10, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-wide/from16 v12, v18

    goto :goto_3

    :cond_9
    move-wide/from16 v18, v12

    iput-object v10, v9, Lio/sentry/rrweb/i;->e:Ljava/util/List;

    iput v8, v9, Lio/sentry/rrweb/i;->d:I

    invoke-virtual {v4, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v7, Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->clear()V

    goto :goto_2

    :cond_a
    move-wide/from16 v7, v16

    iput-wide v7, v3, LYi;->a:J

    move-object v11, v4

    goto/16 :goto_4

    :cond_b
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v7

    if-ne v7, v9, :cond_c

    goto/16 :goto_0

    :cond_c
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v5, v8}, Ljava/util/AbstractMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v5, Lio/sentry/rrweb/g;

    invoke-direct {v5}, Lio/sentry/rrweb/g;-><init>()V

    invoke-interface {v4}, Lio/sentry/transport/f;->a()J

    move-result-wide v8

    iput-wide v8, v5, Lio/sentry/rrweb/b;->b:J

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getX(I)F

    move-result v4

    mul-float/2addr v4, v2

    iput v4, v5, Lio/sentry/rrweb/g;->f:F

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getY(I)F

    move-result v1

    mul-float/2addr v1, v6

    iput v1, v5, Lio/sentry/rrweb/g;->g:F

    const/4 v11, 0x0

    iput v11, v5, Lio/sentry/rrweb/g;->e:I

    iput v3, v5, Lio/sentry/rrweb/g;->i:I

    sget-object v1, Lio/sentry/rrweb/f;->TouchEnd:Lio/sentry/rrweb/f;

    iput-object v1, v5, Lio/sentry/rrweb/g;->d:Lio/sentry/rrweb/f;

    invoke-static {v5}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    goto :goto_4

    :cond_d
    invoke-virtual {v1}, Landroid/view/MotionEvent;->getActionIndex()I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->getPointerId(I)I

    move-result v3

    invoke-virtual {v1, v3}, Landroid/view/MotionEvent;->findPointerIndex(I)I

    move-result v7

    if-ne v7, v9, :cond_e

    goto/16 :goto_0

    :cond_e
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    new-instance v9, Ljava/util/ArrayList;

    const/16 v11, 0xa

    invoke-direct {v9, v11}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v5, v8, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v5, Lio/sentry/rrweb/g;

    invoke-direct {v5}, Lio/sentry/rrweb/g;-><init>()V

    invoke-interface {v4}, Lio/sentry/transport/f;->a()J

    move-result-wide v8

    iput-wide v8, v5, Lio/sentry/rrweb/b;->b:J

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getX(I)F

    move-result v4

    mul-float/2addr v4, v2

    iput v4, v5, Lio/sentry/rrweb/g;->f:F

    invoke-virtual {v1, v7}, Landroid/view/MotionEvent;->getY(I)F

    move-result v1

    mul-float/2addr v1, v6

    iput v1, v5, Lio/sentry/rrweb/g;->g:F

    const/4 v11, 0x0

    iput v11, v5, Lio/sentry/rrweb/g;->e:I

    iput v3, v5, Lio/sentry/rrweb/g;->i:I

    sget-object v1, Lio/sentry/rrweb/f;->TouchStart:Lio/sentry/rrweb/f;

    iput-object v1, v5, Lio/sentry/rrweb/g;->d:Lio/sentry/rrweb/f;

    invoke-static {v5}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v11

    :goto_4
    if-eqz v11, :cond_f

    iget-object v1, v0, Lio/sentry/android/replay/capture/c;->q:Ljava/util/concurrent/ConcurrentLinkedDeque;

    check-cast v11, Ljava/lang/Iterable;

    invoke-static {v11, v1}, Lyz;->x0(Ljava/lang/Iterable;Ljava/util/Collection;)V

    :cond_f
    return-void
.end method

.method public f(ILio/sentry/protocol/w;Lio/sentry/V2;)V
    .locals 3

    const-string v0, "replayId"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lio/sentry/android/replay/i;

    iget-object v1, p0, Lio/sentry/android/replay/capture/c;->a:Lio/sentry/U2;

    invoke-direct {v0, v1, p2}, Lio/sentry/android/replay/i;-><init>(Lio/sentry/U2;Lio/sentry/protocol/w;)V

    iput-object v0, p0, Lio/sentry/android/replay/capture/c;->h:Lio/sentry/android/replay/i;

    const/4 v0, 0x3

    sget-object v1, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    aget-object v0, v1, v0

    iget-object v2, p0, Lio/sentry/android/replay/capture/c;->m:Lio/sentry/android/replay/capture/b;

    invoke-virtual {v2, p0, v0, p2}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    invoke-virtual {p0, p1}, Lio/sentry/android/replay/capture/c;->k(I)V

    if-nez p3, :cond_1

    instance-of p1, p0, Lio/sentry/android/replay/capture/m;

    if-eqz p1, :cond_0

    sget-object p3, Lio/sentry/V2;->SESSION:Lio/sentry/V2;

    goto :goto_0

    :cond_0
    sget-object p3, Lio/sentry/V2;->BUFFER:Lio/sentry/V2;

    :cond_1
    :goto_0
    const-string p1, "<set-?>"

    invoke-static {p3, p1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x5

    aget-object p1, v1, p1

    iget-object p2, p0, Lio/sentry/android/replay/capture/c;->o:Lio/sentry/android/replay/capture/b;

    invoke-virtual {p2, p0, p1, p3}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    new-instance p1, Ljava/util/Date;

    invoke-direct {p1}, Ljava/util/Date;-><init>()V

    invoke-virtual {p0, p1}, Lio/sentry/android/replay/capture/c;->m(Ljava/util/Date;)V

    iget-object p1, p0, Lio/sentry/android/replay/capture/c;->c:Lio/sentry/transport/f;

    invoke-interface {p1}, Lio/sentry/transport/f;->a()J

    move-result-wide p1

    iget-object p3, p0, Lio/sentry/android/replay/capture/c;->k:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {p3, p1, p2}, Ljava/util/concurrent/atomic/AtomicLong;->set(J)V

    return-void
.end method

.method public final h()Lio/sentry/protocol/w;
    .locals 2

    sget-object v0, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v1, 0x3

    aget-object v0, v0, v1

    iget-object v1, p0, Lio/sentry/android/replay/capture/c;->m:Lio/sentry/android/replay/capture/b;

    invoke-virtual {v1, p0, v0}, Lio/sentry/android/replay/capture/b;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/protocol/w;

    return-object v0
.end method

.method public final i()I
    .locals 2

    sget-object v0, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v1, 0x4

    aget-object v0, v0, v1

    iget-object v1, p0, Lio/sentry/android/replay/capture/c;->n:Lio/sentry/android/replay/capture/b;

    invoke-virtual {v1, p0, v0}, Lio/sentry/android/replay/capture/b;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->intValue()I

    move-result v0

    return v0
.end method

.method public final j()Lio/sentry/android/replay/y;
    .locals 2

    sget-object v0, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, Lio/sentry/android/replay/capture/c;->i:Lio/sentry/android/replay/capture/b;

    invoke-virtual {v1, p0, v0}, Lio/sentry/android/replay/capture/b;->getValue(Ljava/lang/Object;LqF0;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lio/sentry/android/replay/y;

    return-object v0
.end method

.method public final k(I)V
    .locals 2

    sget-object v0, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v1, 0x4

    aget-object v0, v0, v1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    iget-object v1, p0, Lio/sentry/android/replay/capture/c;->n:Lio/sentry/android/replay/capture/b;

    invoke-virtual {v1, p0, v0, p1}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final l(Lio/sentry/android/replay/y;)V
    .locals 2

    sget-object v0, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v1, 0x0

    aget-object v0, v0, v1

    iget-object v1, p0, Lio/sentry/android/replay/capture/c;->i:Lio/sentry/android/replay/capture/b;

    invoke-virtual {v1, p0, v0, p1}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method

.method public final m(Ljava/util/Date;)V
    .locals 2

    sget-object v0, Lio/sentry/android/replay/capture/c;->u:[LqF0;

    const/4 v1, 0x1

    aget-object v0, v0, v1

    iget-object v1, p0, Lio/sentry/android/replay/capture/c;->j:Lio/sentry/android/replay/capture/b;

    invoke-virtual {v1, p0, v0, p1}, Lio/sentry/android/replay/capture/b;->setValue(Ljava/lang/Object;LqF0;Ljava/lang/Object;)V

    return-void
.end method
