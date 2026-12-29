.class public final Lio/sentry/android/replay/capture/g;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public static a(Lio/sentry/h0;Lio/sentry/U2;JLjava/util/Date;Lio/sentry/protocol/w;IIILio/sentry/V2;Lio/sentry/android/replay/i;IILjava/lang/String;Ljava/util/List;Ljava/util/Deque;Ljava/util/List;Ljava/util/List;)Lio/sentry/android/replay/capture/j;
    .locals 33

    move-object/from16 v1, p0

    move-object/from16 v3, p5

    move/from16 v4, p6

    move-object/from16 v11, p10

    move-object/from16 v13, p16

    move-object/from16 v14, p17

    const-string v15, "options"

    move-object/from16 v5, p1

    invoke-static {v5, v15}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "replayId"

    invoke-static {v3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "traceIds"

    invoke-static {v13, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "segmentNames"

    invoke-static {v14, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-eqz v11, :cond_29

    iget-object v6, v11, Lio/sentry/android/replay/i;->a:Lio/sentry/U2;

    const-wide/32 v7, 0x493e0

    move-wide/from16 v9, p2

    invoke-static {v9, v10, v7, v8}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v16

    invoke-virtual/range {p4 .. p4}, Ljava/util/Date;->getTime()J

    move-result-wide v7

    move-object v9, v6

    new-instance v6, Ljava/io/File;

    invoke-virtual {v11}, Lio/sentry/android/replay/i;->g()Ljava/io/File;

    move-result-object v0

    const-string v10, ".mp4"

    invoke-static {v4, v10}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v6, v0, v10}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    iget-object v10, v11, Lio/sentry/android/replay/i;->e:Lio/sentry/util/a;

    move-object/from16 v18, v15

    iget-object v15, v11, Lio/sentry/android/replay/i;->h:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/io/File;->exists()Z

    move-result v0

    const-wide/16 v19, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v6}, Ljava/io/File;->length()J

    move-result-wide v21

    cmp-long v0, v21, v19

    if-lez v0, :cond_0

    invoke-virtual {v6}, Ljava/io/File;->delete()Z

    :cond_0
    invoke-virtual {v10}, Lio/sentry/util/a;->c()V

    :try_start_0
    invoke-virtual {v15}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_5

    if-eqz v0, :cond_1

    :try_start_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    move-object/from16 p2, v0

    move-object/from16 v21, v15

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object v1, v0

    move-object v2, v10

    goto/16 :goto_1a

    :cond_1
    :try_start_2
    invoke-static {v15}, Ltz;->v1(Ljava/util/Collection;)Ljava/util/ArrayList;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_5

    goto :goto_0

    :goto_1
    const/4 v15, 0x0

    invoke-static {v10, v15}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    invoke-interface/range {p2 .. p2}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {v9}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v6, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v7, "No captured frames, skipping generating a video segment"

    const/4 v8, 0x0

    new-array v9, v8, [Ljava/lang/Object;

    invoke-interface {v0, v6, v7, v9}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    :goto_2
    const/4 v12, 0x0

    goto/16 :goto_11

    :cond_2
    new-instance v15, Lig;

    new-instance v5, Lio/sentry/android/replay/video/a;

    move-wide v13, v7

    move-object v12, v9

    move-object/from16 v24, v10

    move/from16 v8, p7

    move/from16 v7, p8

    move/from16 v9, p11

    move/from16 v10, p12

    invoke-direct/range {v5 .. v10}, Lio/sentry/android/replay/video/a;-><init>(Ljava/io/File;IIII)V

    const-string v0, "options"

    invoke-static {v12, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v15}, Ljava/lang/Object;-><init>()V

    iput-object v12, v15, Lig;->a:Ljava/lang/Object;

    iput-object v5, v15, Lig;->b:Ljava/lang/Object;

    sget-object v0, LOM0;->c:LOM0;

    sget-object v10, Lio/sentry/android/replay/video/c;->i:Lio/sentry/android/replay/video/c;

    invoke-static {v0, v10}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v10

    iput-object v10, v15, Lig;->c:Ljava/lang/Object;

    invoke-interface {v10}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Boolean;

    invoke-virtual {v10}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    if-eqz v10, :cond_3

    const-string v10, "c2.android.avc.encoder"

    invoke-static {v10}, Landroid/media/MediaCodec;->createByCodecName(Ljava/lang/String;)Landroid/media/MediaCodec;

    move-result-object v10

    goto :goto_3

    :cond_3
    iget-object v10, v5, Lio/sentry/android/replay/video/a;->f:Ljava/lang/String;

    invoke-static {v10}, Landroid/media/MediaCodec;->createEncoderByType(Ljava/lang/String;)Landroid/media/MediaCodec;

    move-result-object v10

    :goto_3
    invoke-static {v10}, Lbz0;->n(Ljava/lang/Object;)V

    iput-object v10, v15, Lig;->d:Ljava/lang/Object;

    new-instance v10, LHu2;

    move-object/from16 v25, v12

    const/4 v12, 0x4

    invoke-direct {v10, v15, v12}, LHu2;-><init>(Ljava/lang/Object;I)V

    invoke-static {v0, v10}, Ls81;->V(LOM0;Lte0;)Lkotlin/Lazy;

    move-result-object v0

    iput-object v0, v15, Lig;->e:Ljava/lang/Object;

    new-instance v0, Landroid/media/MediaCodec$BufferInfo;

    invoke-direct {v0}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    iput-object v0, v15, Lig;->f:Ljava/lang/Object;

    new-instance v0, Lio/sentry/android/replay/video/b;

    iget-object v10, v5, Lio/sentry/android/replay/video/a;->a:Ljava/io/File;

    invoke-virtual {v10}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v10

    const-string v12, "getAbsolutePath(...)"

    invoke-static {v10, v12}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iget v5, v5, Lio/sentry/android/replay/video/a;->d:I

    int-to-float v5, v5

    invoke-direct {v0, v10, v5}, Lio/sentry/android/replay/video/b;-><init>(Ljava/lang/String;F)V

    iput-object v0, v15, Lig;->g:Ljava/lang/Object;

    :try_start_3
    iget-object v0, v15, Lig;->d:Ljava/lang/Object;

    check-cast v0, Landroid/media/MediaCodec;

    iget-object v5, v15, Lig;->e:Ljava/lang/Object;

    invoke-interface {v5}, Lkotlin/Lazy;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/media/MediaFormat;

    const/4 v10, 0x1

    const/4 v12, 0x0

    invoke-virtual {v0, v5, v12, v12, v10}, Landroid/media/MediaCodec;->configure(Landroid/media/MediaFormat;Landroid/view/Surface;Landroid/media/MediaCrypto;I)V

    invoke-virtual {v0}, Landroid/media/MediaCodec;->createInputSurface()Landroid/view/Surface;

    move-result-object v5

    iput-object v5, v15, Lig;->h:Ljava/lang/Object;

    invoke-virtual {v0}, Landroid/media/MediaCodec;->start()V

    const/4 v5, 0x0

    invoke-virtual {v15, v5}, Lig;->e(Z)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    iput-object v15, v11, Lio/sentry/android/replay/i;->f:Lig;

    const/16 v0, 0x3e8

    int-to-long v7, v0

    move-wide/from16 v26, v7

    int-to-long v7, v9

    div-long v7, v26, v7

    invoke-static/range {p2 .. p2}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v0

    add-long v9, v13, v16

    const-wide/high16 v15, -0x8000000000000000L

    cmp-long v5, v9, v15

    if-gtz v5, :cond_4

    sget-object v5, LPT0;->d:LPT0;

    goto :goto_4

    :cond_4
    new-instance v5, LPT0;

    const-wide/16 v15, 0x1

    sub-long v2, v9, v15

    invoke-direct {v5, v13, v14, v2, v3}, LPT0;-><init>(JJ)V

    :goto_4
    const-string v2, "<this>"

    invoke-static {v5, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    cmp-long v2, v7, v19

    if-lez v2, :cond_5

    const/4 v2, 0x1

    goto :goto_5

    :cond_5
    const/4 v2, 0x0

    :goto_5
    invoke-static {v7, v8}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-static {v2, v3}, Lfk0;->j(ZLjava/lang/Number;)V

    iget-wide v2, v5, LNT0;->a:J

    iget-wide v12, v5, LNT0;->b:J

    iget-wide v14, v5, LNT0;->c:J

    cmp-long v5, v14, v19

    if-lez v5, :cond_6

    move-wide/from16 v31, v7

    goto :goto_6

    :cond_6
    neg-long v14, v7

    move-wide/from16 v31, v14

    :goto_6
    new-instance v26, LNT0;

    move-wide/from16 v27, v2

    move-wide/from16 v29, v12

    invoke-direct/range {v26 .. v32}, LNT0;-><init>(JJJ)V

    move-object/from16 v2, v26

    cmp-long v3, v31, v19

    iget-wide v12, v2, LNT0;->b:J

    if-lez v3, :cond_7

    cmp-long v2, v27, v12

    if-lez v2, :cond_8

    :cond_7
    if-gez v3, :cond_10

    cmp-long v2, v12, v27

    if-gtz v2, :cond_10

    :cond_8
    move-wide/from16 v2, v27

    const/4 v5, 0x0

    :goto_7
    invoke-interface/range {p2 .. p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v14

    :goto_8
    invoke-interface {v14}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_b

    invoke-interface {v14}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lio/sentry/android/replay/j;

    add-long v16, v2, v7

    move-wide/from16 v26, v2

    iget-wide v2, v15, Lio/sentry/android/replay/j;->b:J

    cmp-long v28, v26, v2

    if-gtz v28, :cond_9

    cmp-long v28, v2, v16

    if-gtz v28, :cond_9

    goto :goto_a

    :cond_9
    cmp-long v2, v2, v16

    if-lez v2, :cond_a

    goto :goto_9

    :cond_a
    move-wide/from16 v2, v26

    goto :goto_8

    :cond_b
    move-wide/from16 v26, v2

    :goto_9
    move-object v15, v0

    :goto_a
    move-object v0, v15

    check-cast v0, Lio/sentry/android/replay/j;

    if-nez v0, :cond_c

    goto :goto_d

    :cond_c
    :try_start_4
    iget-object v0, v0, Lio/sentry/android/replay/j;->a:Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeFile(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v2, v11, Lio/sentry/android/replay/i;->f:Lig;

    if-eqz v2, :cond_d

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v2, v0}, Lig;->f(Landroid/graphics/Bitmap;)V

    goto :goto_b

    :catchall_1
    move-exception v0

    goto :goto_c

    :cond_d
    :goto_b
    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    add-int/lit8 v5, v5, 0x1

    move-object/from16 v3, p2

    move-object v0, v15

    move-object/from16 v2, v24

    goto :goto_e

    :goto_c
    invoke-virtual/range {v25 .. v25}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v2

    sget-object v3, Lio/sentry/t2;->WARNING:Lio/sentry/t2;

    const-string v14, "Unable to decode bitmap and encode it into a video, skipping frame"

    invoke-interface {v2, v3, v14, v0}, Lio/sentry/ILogger;->f(Lio/sentry/t2;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_d
    if-eqz v15, :cond_e

    move-object v0, v15

    check-cast v0, Lio/sentry/android/replay/j;

    iget-object v0, v0, Lio/sentry/android/replay/j;->a:Ljava/io/File;

    invoke-virtual {v11, v0}, Lio/sentry/android/replay/i;->e(Ljava/io/File;)V

    invoke-virtual/range {v24 .. v24}, Lio/sentry/util/a;->c()V

    :try_start_5
    invoke-static/range {v21 .. v21}, LCg2;->k(Ljava/util/Collection;)Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0, v15}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    move-object/from16 v2, v24

    const/4 v3, 0x0

    invoke-static {v2, v3}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    move-object/from16 v3, p2

    invoke-interface {v3, v15}, Ljava/util/List;->remove(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    goto :goto_e

    :catchall_2
    move-exception v0

    move-object/from16 v2, v24

    move-object v1, v0

    :try_start_6
    throw v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :catchall_3
    move-exception v0

    invoke-static {v2, v1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_e
    move-object/from16 v3, p2

    move-object/from16 v2, v24

    move-object v0, v15

    :goto_e
    cmp-long v14, v26, v12

    if-eqz v14, :cond_f

    add-long v14, v26, v31

    move-object/from16 v24, v2

    move-object/from16 p2, v3

    move-wide v2, v14

    goto/16 :goto_7

    :cond_f
    move v8, v5

    goto :goto_f

    :cond_10
    const/4 v8, 0x0

    :goto_f
    if-nez v8, :cond_12

    invoke-virtual/range {v25 .. v25}, Lio/sentry/U2;->getLogger()Lio/sentry/ILogger;

    move-result-object v0

    sget-object v2, Lio/sentry/t2;->DEBUG:Lio/sentry/t2;

    const-string v3, "Generated a video with no frames, not capturing a replay segment"

    const/4 v5, 0x0

    new-array v7, v5, [Ljava/lang/Object;

    invoke-interface {v0, v2, v3, v7}, Lio/sentry/ILogger;->i(Lio/sentry/t2;Ljava/lang/String;[Ljava/lang/Object;)V

    iget-object v0, v11, Lio/sentry/android/replay/i;->f:Lig;

    if-eqz v0, :cond_11

    invoke-virtual {v0}, Lig;->j()V

    :cond_11
    const/4 v3, 0x0

    iput-object v3, v11, Lio/sentry/android/replay/i;->f:Lig;

    invoke-virtual {v11, v6}, Lio/sentry/android/replay/i;->e(Ljava/io/File;)V

    goto/16 :goto_2

    :cond_12
    iget-object v0, v11, Lio/sentry/android/replay/i;->f:Lig;

    if-eqz v0, :cond_13

    invoke-virtual {v0}, Lig;->j()V

    :cond_13
    iget-object v0, v11, Lio/sentry/android/replay/i;->f:Lig;

    if-eqz v0, :cond_15

    iget-object v0, v0, Lig;->g:Ljava/lang/Object;

    check-cast v0, Lio/sentry/android/replay/video/b;

    iget v2, v0, Lio/sentry/android/replay/video/b;->e:I

    if-nez v2, :cond_14

    goto :goto_10

    :cond_14
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    iget-wide v12, v0, Lio/sentry/android/replay/video/b;->f:J

    iget-wide v14, v0, Lio/sentry/android/replay/video/b;->a:J

    add-long/2addr v12, v14

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MICROSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v2, v12, v13, v0}, Ljava/util/concurrent/TimeUnit;->convert(JLjava/util/concurrent/TimeUnit;)J

    move-result-wide v19

    :cond_15
    :goto_10
    move-wide/from16 v2, v19

    const/4 v12, 0x0

    iput-object v12, v11, Lio/sentry/android/replay/i;->f:Lig;

    invoke-virtual {v11, v9, v10}, Lio/sentry/android/replay/i;->i(J)Ljava/lang/String;

    new-instance v12, Lio/sentry/android/replay/d;

    invoke-direct {v12, v6, v8, v2, v3}, Lio/sentry/android/replay/d;-><init>(Ljava/io/File;IJ)V

    :goto_11
    if-nez v12, :cond_16

    goto/16 :goto_1b

    :cond_16
    iget-object v0, v12, Lio/sentry/android/replay/d;->a:Ljava/io/File;

    iget v2, v12, Lio/sentry/android/replay/d;->b:I

    iget-wide v5, v12, Lio/sentry/android/replay/d;->c:J

    if-nez p14, :cond_18

    new-instance v3, LYE1;

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    sget-object v7, Ls00;->a:Ls00;

    iput-object v7, v3, LYE1;->a:Ljava/lang/Object;

    if-eqz v1, :cond_17

    new-instance v7, Lio/sentry/android/replay/k;

    const/4 v8, 0x1

    invoke-direct {v7, v3, v8}, Lio/sentry/android/replay/k;-><init>(LYE1;I)V

    const/4 v12, 0x0

    invoke-interface {v1, v12, v7}, Lio/sentry/h0;->q(Lio/sentry/K1;Lio/sentry/I1;)V

    goto :goto_12

    :cond_17
    const/4 v12, 0x0

    :goto_12
    iget-object v1, v3, LYE1;->a:Ljava/lang/Object;

    check-cast v1, Ljava/util/List;

    goto :goto_13

    :cond_18
    const/4 v12, 0x0

    move-object/from16 v1, p14

    :goto_13
    invoke-virtual/range {p4 .. p4}, Ljava/util/Date;->getTime()J

    move-result-wide v7

    add-long/2addr v7, v5

    new-instance v3, Ljava/util/Date;

    invoke-direct {v3, v7, v8}, Ljava/util/Date;-><init>(J)V

    new-instance v7, Lio/sentry/W2;

    invoke-direct {v7}, Lio/sentry/W2;-><init>()V

    move-object/from16 v8, p5

    iput-object v8, v7, Lio/sentry/Y1;->a:Lio/sentry/protocol/w;

    iput-object v8, v7, Lio/sentry/W2;->s:Lio/sentry/protocol/w;

    iput v4, v7, Lio/sentry/W2;->t:I

    iput-object v3, v7, Lio/sentry/W2;->u:Ljava/util/Date;

    move-object/from16 v8, p4

    iput-object v8, v7, Lio/sentry/W2;->v:Ljava/util/Date;

    move-object/from16 v9, p9

    iput-object v9, v7, Lio/sentry/W2;->r:Lio/sentry/V2;

    iput-object v0, v7, Lio/sentry/W2;->p:Ljava/io/File;

    move-object/from16 v13, p16

    iput-object v13, v7, Lio/sentry/W2;->y:Ljava/util/List;

    move-object/from16 v14, p17

    iput-object v14, v7, Lio/sentry/W2;->z:Ljava/util/List;

    new-instance v9, Ljava/util/ArrayList;

    invoke-direct {v9}, Ljava/util/ArrayList;-><init>()V

    new-instance v10, Lio/sentry/rrweb/j;

    invoke-direct {v10}, Lio/sentry/rrweb/j;-><init>()V

    invoke-virtual {v8}, Ljava/util/Date;->getTime()J

    move-result-wide v13

    iput-wide v13, v10, Lio/sentry/rrweb/b;->b:J

    move/from16 v11, p7

    iput v11, v10, Lio/sentry/rrweb/j;->d:I

    move/from16 v13, p8

    iput v13, v10, Lio/sentry/rrweb/j;->e:I

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v10, Lio/sentry/rrweb/m;

    invoke-direct {v10}, Lio/sentry/rrweb/m;-><init>()V

    invoke-virtual {v8}, Ljava/util/Date;->getTime()J

    move-result-wide v14

    iput-wide v14, v10, Lio/sentry/rrweb/b;->b:J

    iput v4, v10, Lio/sentry/rrweb/m;->d:I

    iput-wide v5, v10, Lio/sentry/rrweb/m;->f:J

    iput v2, v10, Lio/sentry/rrweb/m;->k:I

    invoke-virtual {v0}, Ljava/io/File;->length()J

    move-result-wide v5

    iput-wide v5, v10, Lio/sentry/rrweb/m;->e:J

    move/from16 v2, p11

    iput v2, v10, Lio/sentry/rrweb/m;->m:I

    iput v11, v10, Lio/sentry/rrweb/m;->i:I

    iput v13, v10, Lio/sentry/rrweb/m;->j:I

    const/4 v5, 0x0

    iput v5, v10, Lio/sentry/rrweb/m;->n:I

    iput v5, v10, Lio/sentry/rrweb/m;->o:I

    invoke-virtual {v9, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v0, Ljava/util/LinkedList;

    invoke-direct {v0}, Ljava/util/LinkedList;-><init>()V

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    move-object v2, v12

    :goto_14
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_21

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/g;

    if-eqz v2, :cond_1a

    iget-object v10, v2, Lio/sentry/g;->g:Ljava/lang/String;

    const-string v11, "network.event"

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_1a

    invoke-virtual {v2}, Lio/sentry/g;->b()Ljava/util/Map;

    move-result-object v2

    const-string v10, "getData(...)"

    invoke-static {v2, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v10, "action"

    invoke-interface {v2, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_19

    move-object v2, v12

    :cond_19
    const-string v10, "NETWORK_AVAILABLE"

    invoke-static {v2, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1a

    iget-object v2, v6, Lio/sentry/g;->g:Ljava/lang/String;

    invoke-static {v2, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1a

    invoke-virtual {v6}, Lio/sentry/g;->b()Ljava/util/Map;

    move-result-object v2

    const-string v10, "network_type"

    invoke-interface {v2, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1a

    invoke-virtual {v6}, Lio/sentry/g;->c()Ljava/util/Date;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    move-result-wide v10

    const-wide/16 v13, 0x1388

    add-long/2addr v10, v13

    invoke-virtual {v8}, Ljava/util/Date;->getTime()J

    move-result-wide v13

    cmp-long v2, v10, v13

    if-ltz v2, :cond_1a

    const/4 v2, 0x1

    goto :goto_15

    :cond_1a
    move v2, v5

    :goto_15
    invoke-virtual {v6}, Lio/sentry/g;->c()Ljava/util/Date;

    move-result-object v10

    invoke-virtual {v10}, Ljava/util/Date;->getTime()J

    move-result-wide v10

    invoke-virtual {v8}, Ljava/util/Date;->getTime()J

    move-result-wide v13

    cmp-long v10, v10, v13

    if-gez v10, :cond_1b

    if-eqz v2, :cond_20

    :cond_1b
    invoke-virtual {v6}, Lio/sentry/g;->c()Ljava/util/Date;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/Date;->getTime()J

    move-result-wide v10

    invoke-virtual {v3}, Ljava/util/Date;->getTime()J

    move-result-wide v13

    cmp-long v2, v10, v13

    if-gez v2, :cond_20

    invoke-virtual/range {p1 .. p1}, Lio/sentry/U2;->getReplayController()Lio/sentry/A1;

    move-result-object v2

    invoke-interface {v2}, Lio/sentry/A1;->I()Lio/sentry/z1;

    move-result-object v2

    invoke-interface {v2, v6}, Lio/sentry/z1;->a(Lio/sentry/g;)Lio/sentry/rrweb/b;

    move-result-object v2

    if-eqz v2, :cond_20

    invoke-virtual {v9, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    instance-of v10, v2, Lio/sentry/rrweb/a;

    if-eqz v10, :cond_1c

    move-object v10, v2

    check-cast v10, Lio/sentry/rrweb/a;

    goto :goto_16

    :cond_1c
    move-object v10, v12

    :goto_16
    if-eqz v10, :cond_1d

    iget-object v10, v10, Lio/sentry/rrweb/a;->f:Ljava/lang/String;

    goto :goto_17

    :cond_1d
    move-object v10, v12

    :goto_17
    const-string v11, "navigation"

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_20

    check-cast v2, Lio/sentry/rrweb/a;

    iget-object v10, v2, Lio/sentry/rrweb/a;->i:Ljava/util/concurrent/ConcurrentHashMap;

    const-string v11, "to"

    if-eqz v10, :cond_1e

    invoke-interface {v10, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_1f

    :cond_1e
    move-object v10, v12

    :cond_1f
    instance-of v10, v10, Ljava/lang/String;

    if-eqz v10, :cond_20

    iget-object v2, v2, Lio/sentry/rrweb/a;->i:Ljava/util/concurrent/ConcurrentHashMap;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-interface {v2, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    const-string v10, "null cannot be cast to non-null type kotlin.String"

    invoke-static {v2, v10}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    :cond_20
    move-object v2, v6

    goto/16 :goto_14

    :cond_21
    if-eqz p13, :cond_22

    invoke-static {v0}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    move-object/from16 v12, p13

    invoke-static {v1, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_22

    invoke-virtual {v0, v12}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    :cond_22
    invoke-virtual {v3}, Ljava/util/Date;->getTime()J

    move-result-wide v1

    new-instance v3, Le3;

    const/16 v5, 0x1a

    invoke-direct {v3, v5, v8, v9}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-interface/range {p15 .. p15}, Ljava/util/Deque;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const-string v6, "iterator(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_23
    :goto_18
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_24

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lio/sentry/rrweb/b;

    iget-wide v10, v6, Lio/sentry/rrweb/b;->b:J

    cmp-long v8, v10, v1

    if-gez v8, :cond_23

    invoke-virtual {v3, v6}, Le3;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v5}, Ljava/util/Iterator;->remove()V

    goto :goto_18

    :cond_24
    if-nez v4, :cond_28

    new-instance v1, Lio/sentry/rrweb/k;

    sget-object v2, Lio/sentry/rrweb/c;->Custom:Lio/sentry/rrweb/c;

    invoke-direct {v1, v2}, Lio/sentry/rrweb/b;-><init>(Lio/sentry/rrweb/c;)V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    iput-object v2, v1, Lio/sentry/rrweb/k;->d:Ljava/util/HashMap;

    move-object/from16 v3, v18

    iput-object v3, v1, Lio/sentry/rrweb/k;->c:Ljava/lang/String;

    invoke-virtual/range {p1 .. p1}, Lio/sentry/U2;->getSdkVersion()Lio/sentry/protocol/u;

    move-result-object v3

    if-eqz v3, :cond_25

    const-string v5, "nativeSdkName"

    iget-object v6, v3, Lio/sentry/protocol/u;->a:Ljava/lang/String;

    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "nativeSdkVersion"

    iget-object v3, v3, Lio/sentry/protocol/u;->b:Ljava/lang/String;

    invoke-virtual {v2, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_25
    invoke-virtual/range {p1 .. p1}, Lio/sentry/U2;->getSessionReplay()Lio/sentry/Y2;

    move-result-object v3

    iget-object v5, v3, Lio/sentry/Y2;->g:Ljava/lang/Double;

    iget-object v6, v3, Lio/sentry/z2;->a:Ljava/util/concurrent/CopyOnWriteArraySet;

    const-string v8, "errorSampleRate"

    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "sessionSampleRate"

    iget-object v8, v3, Lio/sentry/Y2;->f:Ljava/lang/Double;

    invoke-virtual {v2, v5, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "android.widget.ImageView"

    invoke-virtual {v6, v5}, Ljava/util/concurrent/CopyOnWriteArraySet;->contains(Ljava/lang/Object;)Z

    move-result v5

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const-string v8, "maskAllImages"

    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "android.widget.TextView"

    invoke-virtual {v6, v5}, Ljava/util/concurrent/CopyOnWriteArraySet;->contains(Ljava/lang/Object;)Z

    move-result v5

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const-string v8, "maskAllText"

    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v3, Lio/sentry/Y2;->h:Lio/sentry/X2;

    invoke-virtual {v5}, Lio/sentry/X2;->serializedName()Ljava/lang/String;

    move-result-object v5

    const-string v8, "quality"

    invoke-virtual {v2, v8, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "maskedViewClasses"

    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "unmaskedViewClasses"

    iget-object v6, v3, Lio/sentry/z2;->b:Ljava/util/concurrent/CopyOnWriteArraySet;

    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v3, Lio/sentry/Y2;->p:Lio/sentry/N1;

    sget-object v6, Lio/sentry/N1;->PIXEL_COPY:Lio/sentry/N1;

    if-ne v5, v6, :cond_26

    const-string v5, "pixelCopy"

    goto :goto_19

    :cond_26
    const-string v5, "canvas"

    :goto_19
    const-string v6, "screenshotStrategy"

    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v3, Lio/sentry/Y2;->r:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    const/16 v23, 0x1

    xor-int/lit8 v5, v5, 0x1

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const-string v6, "networkDetailHasUrls"

    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v3, Lio/sentry/Y2;->r:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_27

    const-string v5, "networkDetailAllowUrls"

    iget-object v6, v3, Lio/sentry/Y2;->r:Ljava/util/List;

    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "networkRequestHeaders"

    iget-object v6, v3, Lio/sentry/Y2;->u:Ljava/util/List;

    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "networkResponseHeaders"

    iget-object v6, v3, Lio/sentry/Y2;->v:Ljava/util/List;

    invoke-virtual {v2, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v5, v3, Lio/sentry/Y2;->t:Z

    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    const-string v6, "networkCaptureBodies"

    invoke-virtual {v2, v6, v5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v3, Lio/sentry/Y2;->s:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_27

    const-string v5, "networkDetailDenyUrls"

    iget-object v3, v3, Lio/sentry/Y2;->s:Ljava/util/List;

    invoke-virtual {v2, v5, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_27
    invoke-virtual {v9, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_28
    new-instance v1, Lio/sentry/C1;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iput-object v2, v1, Lio/sentry/C1;->a:Ljava/lang/Integer;

    new-instance v2, Lio/sentry/android/replay/capture/f;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-static {v2, v9}, Ltz;->o1(Ljava/util/Comparator;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lio/sentry/C1;->b:Ljava/util/List;

    iput-object v0, v7, Lio/sentry/W2;->w:Ljava/util/List;

    new-instance v0, Lio/sentry/android/replay/capture/h;

    invoke-direct {v0, v7, v1}, Lio/sentry/android/replay/capture/h;-><init>(Lio/sentry/W2;Lio/sentry/C1;)V

    return-object v0

    :catchall_4
    move-exception v0

    invoke-virtual {v15}, Lig;->j()V

    throw v0

    :catchall_5
    move-exception v0

    move-object v2, v10

    move-object v1, v0

    :goto_1a
    :try_start_7
    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_6

    :catchall_6
    move-exception v0

    invoke-static {v2, v1}, LIK1;->U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V

    throw v0

    :cond_29
    :goto_1b
    sget-object v0, Lio/sentry/android/replay/capture/i;->a:Lio/sentry/android/replay/capture/i;

    return-object v0
.end method
