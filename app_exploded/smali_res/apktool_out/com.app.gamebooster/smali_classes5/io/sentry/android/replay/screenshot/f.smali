.class public final synthetic Lio/sentry/android/replay/screenshot/f;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:LMR;

.field public final synthetic b:[Lio/sentry/android/core/internal/threaddump/b;

.field public final synthetic c:I

.field public final synthetic d:I

.field public final synthetic e:Landroid/view/View;

.field public final synthetic f:Lio/sentry/android/replay/viewhierarchy/g;

.field public final synthetic g:Z


# direct methods
.method public synthetic constructor <init>(LMR;[Lio/sentry/android/core/internal/threaddump/b;IILandroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Z)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lio/sentry/android/replay/screenshot/f;->a:LMR;

    iput-object p2, p0, Lio/sentry/android/replay/screenshot/f;->b:[Lio/sentry/android/core/internal/threaddump/b;

    iput p3, p0, Lio/sentry/android/replay/screenshot/f;->c:I

    iput p4, p0, Lio/sentry/android/replay/screenshot/f;->d:I

    iput-object p5, p0, Lio/sentry/android/replay/screenshot/f;->e:Landroid/view/View;

    iput-object p6, p0, Lio/sentry/android/replay/screenshot/f;->f:Lio/sentry/android/replay/viewhierarchy/g;

    iput-boolean p7, p0, Lio/sentry/android/replay/screenshot/f;->g:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 20

    move-object/from16 v1, p0

    iget-object v2, v1, Lio/sentry/android/replay/screenshot/f;->a:LMR;

    iget v10, v1, Lio/sentry/android/replay/screenshot/f;->c:I

    iget v11, v1, Lio/sentry/android/replay/screenshot/f;->d:I

    iget-object v0, v1, Lio/sentry/android/replay/screenshot/f;->e:Landroid/view/View;

    iget-object v14, v1, Lio/sentry/android/replay/screenshot/f;->f:Lio/sentry/android/replay/viewhierarchy/g;

    iget-boolean v15, v1, Lio/sentry/android/replay/screenshot/f;->g:Z

    :try_start_0
    iget-object v3, v2, LMR;->m:Ljava/lang/Object;

    check-cast v3, Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v3}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v4, v1, Lio/sentry/android/replay/screenshot/f;->b:[Lio/sentry/android/core/internal/threaddump/b;

    const/4 v5, 0x0

    if-nez v3, :cond_0

    :try_start_1
    iget-object v3, v2, LMR;->g:Ljava/lang/Object;

    check-cast v3, Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v3

    if-eqz v3, :cond_1

    :cond_0
    move-object v1, v4

    goto/16 :goto_2

    :cond_1
    array-length v3, v4

    :goto_0
    if-ge v5, v3, :cond_3

    aget-object v6, v4, v5

    if-eqz v6, :cond_2

    iget-object v7, v6, Lio/sentry/android/core/internal/threaddump/b;->c:Ljava/lang/Object;

    move-object/from16 v16, v7

    check-cast v16, Landroid/graphics/Bitmap;

    invoke-virtual/range {v16 .. v16}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v7

    if-nez v7, :cond_2

    iget-object v7, v2, LMR;->p:Ljava/lang/Object;

    invoke-interface {v7}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/graphics/Canvas;

    iget-object v8, v2, LMR;->o:Ljava/lang/Object;

    invoke-interface {v8}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/graphics/Paint;

    iget-object v9, v2, LMR;->q:Ljava/lang/Object;

    check-cast v9, Landroid/graphics/Rect;

    iget-object v12, v2, LMR;->r:Ljava/lang/Object;

    check-cast v12, Landroid/graphics/RectF;

    iget-object v13, v6, Lio/sentry/android/core/internal/threaddump/b;->c:Ljava/lang/Object;

    check-cast v13, Landroid/graphics/Bitmap;

    move-object/from16 v17, v4

    move-object v4, v8

    iget v8, v6, Lio/sentry/android/core/internal/threaddump/b;->a:I

    iget v6, v6, Lio/sentry/android/core/internal/threaddump/b;->b:I

    iget-object v1, v2, LMR;->c:Ljava/lang/Object;

    check-cast v1, Lio/sentry/android/replay/y;

    move/from16 v18, v5

    move-object v5, v9

    move v9, v6

    move-object v6, v12

    iget v12, v1, Lio/sentry/android/replay/y;->c:F

    iget v1, v1, Lio/sentry/android/replay/y;->d:F

    move-object/from16 v19, v13

    move v13, v1

    move-object/from16 v1, v17

    move/from16 v17, v3

    move-object v3, v7

    move-object/from16 v7, v19

    invoke-static/range {v3 .. v13}, Lio/sentry/config/a;->e(Landroid/graphics/Canvas;Landroid/graphics/Paint;Landroid/graphics/Rect;Landroid/graphics/RectF;Landroid/graphics/Bitmap;IIIIFF)V

    invoke-virtual/range {v16 .. v16}, Landroid/graphics/Bitmap;->recycle()V

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_4

    :cond_2
    move/from16 v17, v3

    move-object v1, v4

    move/from16 v18, v5

    :goto_1
    add-int/lit8 v5, v18, 0x1

    move-object v4, v1

    move/from16 v3, v17

    move-object/from16 v1, p0

    goto :goto_0

    :cond_3
    invoke-virtual {v2, v0, v14, v15}, LMR;->d(Landroid/view/View;Lio/sentry/android/replay/viewhierarchy/g;Z)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v2}, LMR;->j()V

    return-void

    :goto_2
    :try_start_2
    iget-object v0, v2, LMR;->b:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/core/SentryAndroidOptions;

    invoke-virtual {v0}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v3, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v4, "PixelCopyStrategy is closed, skipping compositing"

    new-array v6, v5, [Ljava/lang/Object;

    invoke-interface {v0, v3, v4, v6}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    array-length v0, v1

    :goto_3
    if-ge v5, v0, :cond_5

    aget-object v3, v1, v5

    if-eqz v3, :cond_4

    iget-object v3, v3, Lio/sentry/android/core/internal/threaddump/b;->c:Ljava/lang/Object;

    check-cast v3, Landroid/graphics/Bitmap;

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v4

    if-nez v4, :cond_4

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :cond_4
    add-int/lit8 v5, v5, 0x1

    goto :goto_3

    :cond_5
    invoke-virtual {v2}, LMR;->j()V

    return-void

    :goto_4
    invoke-virtual {v2}, LMR;->j()V

    throw v0
.end method
