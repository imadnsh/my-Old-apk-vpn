.class public final LhY1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/opengl/GLSurfaceView$Renderer;
.implements LHg1;


# instance fields
.field public final a:LcM1;

.field public final b:[F

.field public final c:[F

.field public final d:[F

.field public final e:[F

.field public final f:[F

.field public g:F

.field public h:F

.field public final i:[F

.field public final j:[F

.field public final synthetic k:LjY1;


# direct methods
.method public constructor <init>(LjY1;LcM1;)V
    .locals 4

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LhY1;->k:LjY1;

    const/16 p1, 0x10

    new-array v0, p1, [F

    iput-object v0, p0, LhY1;->b:[F

    new-array v0, p1, [F

    iput-object v0, p0, LhY1;->c:[F

    new-array v0, p1, [F

    iput-object v0, p0, LhY1;->d:[F

    new-array v1, p1, [F

    iput-object v1, p0, LhY1;->e:[F

    new-array v2, p1, [F

    iput-object v2, p0, LhY1;->f:[F

    new-array v3, p1, [F

    iput-object v3, p0, LhY1;->i:[F

    new-array p1, p1, [F

    iput-object p1, p0, LhY1;->j:[F

    iput-object p2, p0, LhY1;->a:LcM1;

    invoke-static {v0}, Landroidx/media3/common/util/GlUtil;->setToIdentity([F)V

    invoke-static {v1}, Landroidx/media3/common/util/GlUtil;->setToIdentity([F)V

    invoke-static {v2}, Landroidx/media3/common/util/GlUtil;->setToIdentity([F)V

    const p1, 0x40490fdb    # (float)Math.PI

    iput p1, p0, LhY1;->h:F

    return-void
.end method


# virtual methods
.method public final declared-synchronized a([FF)V
    .locals 6

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LhY1;->d:[F

    array-length v1, v0

    const/4 v2, 0x0

    invoke-static {p1, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    neg-float p1, p2

    iput p1, p0, LhY1;->h:F

    iget-object v0, p0, LhY1;->e:[F

    iget p2, p0, LhY1;->g:F

    neg-float v2, p2

    float-to-double p1, p1

    invoke-static {p1, p2}, Ljava/lang/Math;->cos(D)D

    move-result-wide p1

    double-to-float v3, p1

    iget p1, p0, LhY1;->h:F

    float-to-double p1, p1

    invoke-static {p1, p2}, Ljava/lang/Math;->sin(D)D

    move-result-wide p1

    double-to-float v4, p1

    const/4 v5, 0x0

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, Landroid/opengl/Matrix;->setRotateM([FIFFFF)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    move-object p1, v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final onDrawFrame(Ljavax/microedition/khronos/opengles/GL10;)V
    .locals 20

    move-object/from16 v1, p0

    monitor-enter p0

    :try_start_0
    iget-object v2, v1, LhY1;->j:[F

    iget-object v4, v1, LhY1;->d:[F

    iget-object v6, v1, LhY1;->f:[F

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    iget-object v8, v1, LhY1;->i:[F

    iget-object v10, v1, LhY1;->e:[F

    iget-object v12, v1, LhY1;->j:[F

    const/4 v13, 0x0

    const/4 v9, 0x0

    const/4 v11, 0x0

    invoke-static/range {v8 .. v13}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget-object v2, v1, LhY1;->c:[F

    iget-object v4, v1, LhY1;->b:[F

    iget-object v6, v1, LhY1;->i:[F

    const/4 v7, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    invoke-static/range {v2 .. v7}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    iget-object v2, v1, LhY1;->a:LcM1;

    iget-object v5, v1, LhY1;->c:[F

    iget-object v9, v2, LcM1;->c:Lht1;

    const-string v3, "Failed to draw a frame"

    const-string v4, "SceneRenderer"

    const/16 v0, 0x4000

    invoke-static {v0}, Landroid/opengl/GLES20;->glClear(I)V

    :try_start_1
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->checkGlError()V
    :try_end_1
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    invoke-static {v4, v3, v0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    iget-object v0, v2, LcM1;->a:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v10, 0x1

    const/4 v11, 0x0

    invoke-virtual {v0, v10, v11}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    const/4 v12, 0x2

    if-eqz v0, :cond_7

    iget-object v0, v2, LcM1;->j:Landroid/graphics/SurfaceTexture;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/SurfaceTexture;

    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->updateTexImage()V

    :try_start_2
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->checkGlError()V
    :try_end_2
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    invoke-static {v4, v3, v0}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    iget-object v0, v2, LcM1;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0, v10, v11}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, v2, LcM1;->g:[F

    invoke-static {v0}, Landroidx/media3/common/util/GlUtil;->setToIdentity([F)V

    :cond_0
    iget-object v0, v2, LcM1;->j:Landroid/graphics/SurfaceTexture;

    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->getTimestamp()J

    move-result-wide v3

    iget-object v0, v2, LcM1;->e:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {v0, v3, v4}, Landroidx/media3/common/util/TimedValueQueue;->poll(J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Long;

    if-eqz v0, :cond_4

    iget-object v6, v2, LcM1;->d:Lne0;

    iget-object v13, v2, LcM1;->g:[F

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    iget-object v0, v6, Lne0;->d:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {v0, v7, v8}, Landroidx/media3/common/util/TimedValueQueue;->pollFloor(J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [F

    if-nez v0, :cond_1

    goto :goto_3

    :cond_1
    iget-object v7, v6, Lne0;->c:Ljava/lang/Object;

    move-object v14, v7

    check-cast v14, [F

    aget v7, v0, v11

    aget v8, v0, v10

    neg-float v8, v8

    aget v0, v0, v12

    neg-float v0, v0

    invoke-static {v7, v8, v0}, Landroid/opengl/Matrix;->length(FFF)F

    move-result v15

    const/16 v16, 0x0

    cmpl-float v16, v15, v16

    if-eqz v16, :cond_2

    move/from16 p1, v11

    float-to-double v11, v15

    invoke-static {v11, v12}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide v11

    double-to-float v11, v11

    div-float v17, v7, v15

    div-float v18, v8, v15

    div-float v19, v0, v15

    const/4 v15, 0x0

    move/from16 v16, v11

    invoke-static/range {v14 .. v19}, Landroid/opengl/Matrix;->setRotateM([FIFFFF)V

    goto :goto_2

    :cond_2
    move/from16 p1, v11

    invoke-static {v14}, Landroidx/media3/common/util/GlUtil;->setToIdentity([F)V

    :goto_2
    iget-boolean v0, v6, Lne0;->a:Z

    if-nez v0, :cond_3

    iget-object v0, v6, Lne0;->b:Ljava/lang/Object;

    check-cast v0, [F

    iget-object v7, v6, Lne0;->c:Ljava/lang/Object;

    check-cast v7, [F

    invoke-static {v0, v7}, Lne0;->c([F[F)V

    iput-boolean v10, v6, Lne0;->a:Z

    :cond_3
    iget-object v0, v6, Lne0;->b:Ljava/lang/Object;

    move-object v15, v0

    check-cast v15, [F

    iget-object v0, v6, Lne0;->c:Ljava/lang/Object;

    move-object/from16 v17, v0

    check-cast v17, [F

    const/16 v18, 0x0

    const/4 v14, 0x0

    const/16 v16, 0x0

    invoke-static/range {v13 .. v18}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    goto :goto_4

    :cond_4
    :goto_3
    move/from16 p1, v11

    :goto_4
    iget-object v0, v2, LcM1;->f:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {v0, v3, v4}, Landroidx/media3/common/util/TimedValueQueue;->pollFloor(J)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lgt1;

    if-eqz v0, :cond_8

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lht1;->b(Lgt1;)Z

    move-result v3

    if-nez v3, :cond_5

    goto :goto_5

    :cond_5
    iget v3, v0, Lgt1;->c:I

    iput v3, v9, Lht1;->a:I

    new-instance v3, Laj;

    iget-object v4, v0, Lgt1;->a:Lft1;

    iget-object v4, v4, Lft1;->a:[Laj;

    aget-object v4, v4, p1

    invoke-direct {v3, v4}, Laj;-><init>(Laj;)V

    iput-object v3, v9, Lht1;->b:Laj;

    iget-boolean v3, v0, Lgt1;->d:Z

    if-eqz v3, :cond_6

    goto :goto_5

    :cond_6
    iget-object v0, v0, Lgt1;->b:Lft1;

    iget-object v0, v0, Lft1;->a:[Laj;

    aget-object v0, v0, p1

    iget-object v3, v0, Laj;->d:Ljava/lang/Object;

    check-cast v3, [F

    array-length v4, v3

    invoke-static {v3}, Landroidx/media3/common/util/GlUtil;->createBuffer([F)Ljava/nio/FloatBuffer;

    iget-object v0, v0, Laj;->e:Ljava/lang/Object;

    check-cast v0, [F

    invoke-static {v0}, Landroidx/media3/common/util/GlUtil;->createBuffer([F)Ljava/nio/FloatBuffer;

    goto :goto_5

    :cond_7
    move/from16 p1, v11

    :cond_8
    :goto_5
    iget-object v3, v2, LcM1;->h:[F

    iget-object v7, v2, LcM1;->g:[F

    const/4 v8, 0x0

    const/4 v4, 0x0

    const/4 v6, 0x0

    invoke-static/range {v3 .. v8}, Landroid/opengl/Matrix;->multiplyMM([FI[FI[FI)V

    iget v0, v2, LcM1;->i:I

    iget-object v2, v2, LcM1;->h:[F

    const-string v3, "ProjectionRenderer"

    iget-object v4, v9, Lht1;->b:Laj;

    if-nez v4, :cond_9

    goto/16 :goto_a

    :cond_9
    iget v5, v9, Lht1;->a:I

    if-ne v5, v10, :cond_a

    sget-object v5, Lht1;->j:[F

    goto :goto_6

    :cond_a
    const/4 v6, 0x2

    if-ne v5, v6, :cond_b

    sget-object v5, Lht1;->k:[F

    goto :goto_6

    :cond_b
    sget-object v5, Lht1;->i:[F

    :goto_6
    iget v6, v9, Lht1;->e:I

    move/from16 v7, p1

    invoke-static {v6, v10, v7, v5, v7}, Landroid/opengl/GLES20;->glUniformMatrix3fv(IIZ[FI)V

    iget v5, v9, Lht1;->d:I

    invoke-static {v5, v10, v7, v2, v7}, Landroid/opengl/GLES20;->glUniformMatrix4fv(IIZ[FI)V

    const v2, 0x84c0

    invoke-static {v2}, Landroid/opengl/GLES20;->glActiveTexture(I)V

    const v2, 0x8d65

    invoke-static {v2, v0}, Landroid/opengl/GLES20;->glBindTexture(II)V

    iget v0, v9, Lht1;->h:I

    invoke-static {v0, v7}, Landroid/opengl/GLES20;->glUniform1i(II)V

    :try_start_3
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->checkGlError()V
    :try_end_3
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_7

    :catch_2
    move-exception v0

    const-string v2, "Failed to bind uniforms"

    invoke-static {v3, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_7
    iget v10, v9, Lht1;->f:I

    iget-object v0, v4, Laj;->d:Ljava/lang/Object;

    move-object v15, v0

    check-cast v15, Ljava/nio/FloatBuffer;

    const/4 v11, 0x3

    const/16 v12, 0x1406

    const/4 v13, 0x0

    const/16 v14, 0xc

    invoke-static/range {v10 .. v15}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    :try_start_4
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->checkGlError()V
    :try_end_4
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_4 .. :try_end_4} :catch_3

    goto :goto_8

    :catch_3
    move-exception v0

    const-string v2, "Failed to load position data"

    invoke-static {v3, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_8
    iget v10, v9, Lht1;->g:I

    iget-object v0, v4, Laj;->e:Ljava/lang/Object;

    move-object v15, v0

    check-cast v15, Ljava/nio/FloatBuffer;

    const/4 v11, 0x2

    const/16 v12, 0x1406

    const/4 v13, 0x0

    const/16 v14, 0x8

    invoke-static/range {v10 .. v15}, Landroid/opengl/GLES20;->glVertexAttribPointer(IIIZILjava/nio/Buffer;)V

    :try_start_5
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->checkGlError()V
    :try_end_5
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_9

    :catch_4
    move-exception v0

    const-string v2, "Failed to load texture data"

    invoke-static {v3, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_9
    iget v0, v4, Laj;->c:I

    iget v2, v4, Laj;->b:I

    const/4 v7, 0x0

    invoke-static {v0, v7, v2}, Landroid/opengl/GLES20;->glDrawArrays(III)V

    :try_start_6
    invoke-static {}, Landroidx/media3/common/util/GlUtil;->checkGlError()V
    :try_end_6
    .catch Landroidx/media3/common/util/GlUtil$GlException; {:try_start_6 .. :try_end_6} :catch_5

    goto :goto_a

    :catch_5
    move-exception v0

    const-string v2, "Failed to render"

    invoke-static {v3, v2, v0}, Lio/sentry/android/core/S;->i(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_a
    return-void

    :catchall_0
    move-exception v0

    :try_start_7
    monitor-exit p0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    throw v0
.end method

.method public final onSurfaceChanged(Ljavax/microedition/khronos/opengles/GL10;II)V
    .locals 6

    const/4 p1, 0x0

    invoke-static {p1, p1, p2, p3}, Landroid/opengl/GLES20;->glViewport(IIII)V

    int-to-float p1, p2

    int-to-float p2, p3

    div-float v3, p1, p2

    const/high16 p1, 0x3f800000    # 1.0f

    cmpl-float p1, v3, p1

    if-lez p1, :cond_0

    const-wide p1, 0x4046800000000000L    # 45.0

    invoke-static {p1, p2}, Ljava/lang/Math;->toRadians(D)D

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Math;->tan(D)D

    move-result-wide p1

    float-to-double v0, v3

    div-double/2addr p1, v0

    invoke-static {p1, p2}, Ljava/lang/Math;->atan(D)D

    move-result-wide p1

    invoke-static {p1, p2}, Ljava/lang/Math;->toDegrees(D)D

    move-result-wide p1

    const-wide/high16 v0, 0x4000000000000000L    # 2.0

    mul-double/2addr p1, v0

    double-to-float p1, p1

    :goto_0
    move v2, p1

    goto :goto_1

    :cond_0
    const/high16 p1, 0x42b40000    # 90.0f

    goto :goto_0

    :goto_1
    const v4, 0x3dcccccd    # 0.1f

    const/high16 v5, 0x42c80000    # 100.0f

    iget-object v0, p0, LhY1;->b:[F

    const/4 v1, 0x0

    invoke-static/range {v0 .. v5}, Landroid/opengl/Matrix;->perspectiveM([FIFFFF)V

    return-void
.end method

.method public final declared-synchronized onSurfaceCreated(Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/khronos/egl/EGLConfig;)V
    .locals 3

    monitor-enter p0

    :try_start_0
    iget-object p1, p0, LhY1;->k:LjY1;

    iget-object p2, p0, LhY1;->a:LcM1;

    invoke-virtual {p2}, LcM1;->a()Landroid/graphics/SurfaceTexture;

    move-result-object p2

    iget-object v0, p1, LjY1;->e:Landroid/os/Handler;

    new-instance v1, LQI1;

    const/16 v2, 0x9

    invoke-direct {v1, v2, p1, p2}, LQI1;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method
