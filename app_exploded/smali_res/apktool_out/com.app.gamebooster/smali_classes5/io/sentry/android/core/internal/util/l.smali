.class public final synthetic Lio/sentry/android/core/internal/util/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/Window$OnFrameMetricsAvailableListener;


# instance fields
.field public final synthetic a:Lio/sentry/android/core/internal/util/p;

.field public final synthetic b:Lio/sentry/android/core/T;


# direct methods
.method public synthetic constructor <init>(Lio/sentry/android/core/internal/util/p;Lio/sentry/android/core/T;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/core/internal/util/l;->a:Lio/sentry/android/core/internal/util/p;

    iput-object p2, p0, Lio/sentry/android/core/internal/util/l;->b:Lio/sentry/android/core/T;

    return-void
.end method


# virtual methods
.method public final onFrameMetricsAvailable(Landroid/view/Window;Landroid/view/FrameMetrics;I)V
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    iget-object v2, v0, Lio/sentry/android/core/internal/util/l;->a:Lio/sentry/android/core/internal/util/p;

    iget-object v3, v2, Lio/sentry/android/core/internal/util/p;->o:Ljava/util/concurrent/ConcurrentSkipListSet;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v4

    iget-object v6, v0, Lio/sentry/android/core/internal/util/l;->b:Lio/sentry/android/core/T;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1e

    if-lt v6, v7, :cond_0

    invoke-virtual/range {p1 .. p1}, Landroid/view/Window;->getContext()Landroid/content/Context;

    move-result-object v6

    invoke-static {v6}, Lio/sentry/android/core/D;->a(Landroid/content/Context;)Landroid/view/Display;

    move-result-object v6

    invoke-virtual {v6}, Landroid/view/Display;->getRefreshRate()F

    move-result v6

    :goto_0
    move/from16 v18, v6

    goto :goto_1

    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroid/view/Window;->getWindowManager()Landroid/view/WindowManager;

    move-result-object v6

    invoke-interface {v6}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object v6

    invoke-virtual {v6}, Landroid/view/Display;->getRefreshRate()F

    move-result v6

    goto :goto_0

    :goto_1
    sget-wide v6, Lio/sentry/android/core/internal/util/p;->p:J

    long-to-float v6, v6

    div-float v7, v6, v18

    float-to-long v7, v7

    const/4 v9, 0x0

    invoke-virtual {v1, v9}, Landroid/view/FrameMetrics;->getMetric(I)J

    move-result-wide v10

    const/4 v12, 0x1

    invoke-virtual {v1, v12}, Landroid/view/FrameMetrics;->getMetric(I)J

    move-result-wide v13

    add-long/2addr v13, v10

    const/4 v10, 0x2

    invoke-virtual {v1, v10}, Landroid/view/FrameMetrics;->getMetric(I)J

    move-result-wide v10

    add-long/2addr v10, v13

    const/4 v13, 0x3

    invoke-virtual {v1, v13}, Landroid/view/FrameMetrics;->getMetric(I)J

    move-result-wide v13

    add-long/2addr v13, v10

    const/4 v10, 0x4

    invoke-virtual {v1, v10}, Landroid/view/FrameMetrics;->getMetric(I)J

    move-result-wide v10

    add-long/2addr v10, v13

    const/4 v13, 0x5

    invoke-virtual {v1, v13}, Landroid/view/FrameMetrics;->getMetric(I)J

    move-result-wide v13

    add-long/2addr v13, v10

    sub-long v7, v13, v7

    const-wide/16 v10, 0x0

    invoke-static {v10, v11, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v24

    iget-object v7, v2, Lio/sentry/android/core/internal/util/p;->a:Lio/sentry/android/core/T;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v7, 0xa

    invoke-virtual {v1, v7}, Landroid/view/FrameMetrics;->getMetric(I)J

    move-result-wide v7

    cmp-long v1, v7, v10

    if-gez v1, :cond_1

    sub-long v7, v4, v13

    :cond_1
    iget-wide v4, v2, Lio/sentry/android/core/internal/util/p;->n:J

    invoke-static {v7, v8, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v4

    iget-wide v7, v2, Lio/sentry/android/core/internal/util/p;->m:J

    cmp-long v1, v4, v7

    if-nez v1, :cond_2

    goto/16 :goto_6

    :cond_2
    iput-wide v4, v2, Lio/sentry/android/core/internal/util/p;->m:J

    add-long v7, v4, v13

    iput-wide v7, v2, Lio/sentry/android/core/internal/util/p;->n:J

    const/high16 v1, 0x3f800000    # 1.0f

    sub-float v1, v18, v1

    div-float/2addr v6, v1

    move-wide v15, v10

    float-to-long v9, v6

    cmp-long v1, v13, v9

    move-wide v9, v15

    if-lez v1, :cond_3

    move/from16 v16, v12

    goto :goto_2

    :cond_3
    const/16 v16, 0x0

    :goto_2
    if-eqz v16, :cond_4

    sget-wide v19, Lio/sentry/android/core/internal/util/p;->q:J

    cmp-long v1, v13, v19

    if-lez v1, :cond_4

    move/from16 v17, v12

    goto :goto_3

    :cond_4
    const/16 v17, 0x0

    :goto_3
    cmp-long v1, v24, v9

    if-lez v1, :cond_5

    const-wide v9, 0x45d964b800L

    sub-long/2addr v7, v9

    new-instance v1, Lio/sentry/android/core/internal/util/n;

    invoke-direct {v1, v7, v8}, Lio/sentry/android/core/internal/util/n;-><init>(J)V

    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentSkipListSet;->headSet(Ljava/lang/Object;)Ljava/util/NavigableSet;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Set;->clear()V

    invoke-virtual {v3}, Ljava/util/concurrent/ConcurrentSkipListSet;->size()I

    move-result v1

    const/16 v6, 0xe10

    if-ge v1, v6, :cond_5

    new-instance v19, Lio/sentry/android/core/internal/util/n;

    iget-wide v6, v2, Lio/sentry/android/core/internal/util/p;->n:J

    move-wide/from16 v20, v4

    move-wide/from16 v22, v6

    invoke-direct/range {v19 .. v25}, Lio/sentry/android/core/internal/util/n;-><init>(JJJ)V

    move-object/from16 v1, v19

    invoke-virtual {v3, v1}, Ljava/util/concurrent/ConcurrentSkipListSet;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_5
    move-wide/from16 v20, v4

    :goto_4
    iget-object v1, v2, Lio/sentry/android/core/internal/util/p;->g:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_5
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v7, v3

    check-cast v7, Lio/sentry/android/core/internal/util/o;

    iget-wide v10, v2, Lio/sentry/android/core/internal/util/p;->n:J

    move-wide v12, v13

    move-wide/from16 v8, v20

    move-wide/from16 v14, v24

    invoke-interface/range {v7 .. v18}, Lio/sentry/android/core/internal/util/o;->c(JJJJZZF)V

    move-wide v13, v12

    goto :goto_5

    :cond_6
    :goto_6
    return-void
.end method
