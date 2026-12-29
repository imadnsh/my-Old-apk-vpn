.class public final LVm2;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final a:LeY0;

.field public final b:LZm2;

.field public c:Z

.field public d:I

.field public e:J

.field public f:J

.field public g:J

.field public h:J

.field public i:Z

.field public j:F

.field public k:Landroidx/media3/common/util/Clock;


# direct methods
.method public constructor <init>(Landroid/content/Context;LeY0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, LVm2;->a:LeY0;

    new-instance p2, LZm2;

    invoke-direct {p2, p1}, LZm2;-><init>(Landroid/content/Context;)V

    iput-object p2, p0, LVm2;->b:LZm2;

    const/4 p1, 0x0

    iput p1, p0, LVm2;->d:I

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, LVm2;->e:J

    iput-wide p1, p0, LVm2;->g:J

    iput-wide p1, p0, LVm2;->h:J

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, LVm2;->j:F

    sget-object p1, Landroidx/media3/common/util/Clock;->DEFAULT:Landroidx/media3/common/util/Clock;

    iput-object p1, p0, LVm2;->k:Landroidx/media3/common/util/Clock;

    return-void
.end method


# virtual methods
.method public final a(JJJJZLBU;)I
    .locals 26

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    move-wide/from16 v3, p3

    move-object/from16 v5, p10

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v6, v5, LBU;->a:J

    iput-wide v6, v5, LBU;->b:J

    iget-wide v8, v0, LVm2;->e:J

    cmp-long v8, v8, v6

    if-nez v8, :cond_0

    iput-wide v3, v0, LVm2;->e:J

    :cond_0
    iget-wide v8, v0, LVm2;->g:J

    cmp-long v8, v8, v1

    const-wide/16 v11, -0x1

    const/4 v15, 0x0

    move-wide/from16 v16, v6

    const/4 v6, 0x1

    if-eqz v8, :cond_9

    iget-object v7, v0, LVm2;->b:LZm2;

    const-wide/16 v18, 0x3e8

    iget-wide v13, v7, LZm2;->n:J

    cmp-long v8, v13, v11

    if-eqz v8, :cond_1

    iput-wide v13, v7, LZm2;->p:J

    iget-wide v13, v7, LZm2;->o:J

    iput-wide v13, v7, LZm2;->q:J

    :cond_1
    iget-wide v13, v7, LZm2;->m:J

    const-wide/16 v20, 0x1

    add-long v13, v13, v20

    iput-wide v13, v7, LZm2;->m:J

    iget-object v8, v7, LZm2;->a:Lw80;

    mul-long v13, v1, v18

    move-wide/from16 v22, v11

    iget-object v11, v8, Lw80;->a:Lv80;

    invoke-virtual {v11, v13, v14}, Lv80;->b(J)V

    iget-object v11, v8, Lw80;->a:Lv80;

    invoke-virtual {v11}, Lv80;->a()Z

    move-result v11

    if-eqz v11, :cond_3

    iput-boolean v15, v8, Lw80;->c:Z

    :cond_2
    const-wide/16 v24, 0x0

    goto :goto_2

    :cond_3
    iget-wide v11, v8, Lw80;->d:J

    cmp-long v11, v11, v16

    if-eqz v11, :cond_2

    iget-boolean v11, v8, Lw80;->c:Z

    if-eqz v11, :cond_5

    iget-object v11, v8, Lw80;->b:Lv80;

    const-wide/16 v24, 0x0

    iget-wide v9, v11, Lv80;->d:J

    cmp-long v12, v9, v24

    if-nez v12, :cond_4

    move v9, v15

    goto :goto_0

    :cond_4
    iget-object v11, v11, Lv80;->g:[Z

    sub-long v9, v9, v20

    const-wide/16 v20, 0xf

    rem-long v9, v9, v20

    long-to-int v9, v9

    aget-boolean v9, v11, v9

    :goto_0
    if-eqz v9, :cond_6

    goto :goto_1

    :cond_5
    const-wide/16 v24, 0x0

    :goto_1
    iget-object v9, v8, Lw80;->b:Lv80;

    invoke-virtual {v9}, Lv80;->c()V

    iget-object v9, v8, Lw80;->b:Lv80;

    iget-wide v10, v8, Lw80;->d:J

    invoke-virtual {v9, v10, v11}, Lv80;->b(J)V

    :cond_6
    iput-boolean v6, v8, Lw80;->c:Z

    iget-object v9, v8, Lw80;->b:Lv80;

    invoke-virtual {v9, v13, v14}, Lv80;->b(J)V

    :goto_2
    iget-boolean v9, v8, Lw80;->c:Z

    if-eqz v9, :cond_7

    iget-object v9, v8, Lw80;->b:Lv80;

    invoke-virtual {v9}, Lv80;->a()Z

    move-result v9

    if-eqz v9, :cond_7

    iget-object v9, v8, Lw80;->a:Lv80;

    iget-object v10, v8, Lw80;->b:Lv80;

    iput-object v10, v8, Lw80;->a:Lv80;

    iput-object v9, v8, Lw80;->b:Lv80;

    iput-boolean v15, v8, Lw80;->c:Z

    :cond_7
    iput-wide v13, v8, Lw80;->d:J

    iget-object v9, v8, Lw80;->a:Lv80;

    invoke-virtual {v9}, Lv80;->a()Z

    move-result v9

    if-eqz v9, :cond_8

    move v9, v15

    goto :goto_3

    :cond_8
    iget v9, v8, Lw80;->e:I

    add-int/2addr v9, v6

    :goto_3
    iput v9, v8, Lw80;->e:I

    invoke-virtual {v7}, LZm2;->c()V

    iput-wide v1, v0, LVm2;->g:J

    goto :goto_4

    :cond_9
    move-wide/from16 v22, v11

    const-wide/16 v18, 0x3e8

    const-wide/16 v24, 0x0

    :goto_4
    sub-long/2addr v1, v3

    long-to-double v1, v1

    iget v7, v0, LVm2;->j:F

    float-to-double v7, v7

    div-double/2addr v1, v7

    double-to-long v1, v1

    iget-boolean v7, v0, LVm2;->c:Z

    if-eqz v7, :cond_a

    iget-object v7, v0, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {v7}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v7

    invoke-static {v7, v8}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v7

    sub-long v7, v7, p5

    sub-long/2addr v1, v7

    :cond_a
    iput-wide v1, v5, LBU;->a:J

    iget-wide v7, v0, LVm2;->h:J

    cmp-long v7, v7, v16

    const-wide/16 v8, -0x7530

    const/4 v10, 0x3

    const/4 v11, 0x2

    if-eqz v7, :cond_c

    iget-boolean v7, v0, LVm2;->i:Z

    if-nez v7, :cond_c

    move v14, v6

    :cond_b
    move v1, v15

    goto :goto_6

    :cond_c
    iget v7, v0, LVm2;->d:I

    if-eqz v7, :cond_10

    if-eq v7, v6, :cond_f

    if-eq v7, v11, :cond_e

    if-ne v7, v10, :cond_d

    iget-object v7, v0, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {v7}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v12

    invoke-static {v12, v13}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v12

    move v14, v6

    iget-wide v6, v0, LVm2;->f:J

    sub-long/2addr v12, v6

    iget-boolean v6, v0, LVm2;->c:Z

    if-eqz v6, :cond_b

    cmp-long v1, v1, v8

    if-gez v1, :cond_b

    const-wide/32 v1, 0x186a0

    cmp-long v1, v12, v1

    if-lez v1, :cond_b

    :goto_5
    move v1, v14

    goto :goto_6

    :cond_d
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_e
    move v14, v6

    cmp-long v1, v3, p7

    if-ltz v1, :cond_b

    goto :goto_5

    :cond_f
    move v14, v6

    goto :goto_5

    :cond_10
    move v14, v6

    iget-boolean v1, v0, LVm2;->c:Z

    :goto_6
    if-eqz v1, :cond_11

    return v15

    :cond_11
    iget-boolean v1, v0, LVm2;->c:Z

    if-eqz v1, :cond_27

    iget-wide v1, v0, LVm2;->e:J

    cmp-long v1, v3, v1

    if-nez v1, :cond_12

    goto/16 :goto_11

    :cond_12
    iget-object v1, v0, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {v1}, Landroidx/media3/common/util/Clock;->nanoTime()J

    move-result-wide v1

    iget-object v6, v0, LVm2;->b:LZm2;

    iget-wide v12, v5, LBU;->a:J

    mul-long v12, v12, v18

    add-long/2addr v12, v1

    move-wide/from16 p1, v8

    iget-wide v8, v6, LZm2;->p:J

    cmp-long v7, v8, v22

    if-eqz v7, :cond_16

    iget-object v7, v6, LZm2;->a:Lw80;

    iget-object v7, v7, Lw80;->a:Lv80;

    invoke-virtual {v7}, Lv80;->a()Z

    move-result v7

    if-eqz v7, :cond_16

    iget-object v7, v6, LZm2;->a:Lw80;

    iget-object v8, v7, Lw80;->a:Lv80;

    invoke-virtual {v8}, Lv80;->a()Z

    move-result v8

    if-eqz v8, :cond_14

    iget-object v7, v7, Lw80;->a:Lv80;

    iget-wide v8, v7, Lv80;->e:J

    cmp-long v20, v8, v24

    move/from16 p5, v10

    move/from16 p6, v11

    if-nez v20, :cond_13

    move-wide/from16 v10, v24

    goto :goto_7

    :cond_13
    iget-wide v10, v7, Lv80;->f:J

    div-long/2addr v10, v8

    goto :goto_7

    :cond_14
    move/from16 p5, v10

    move/from16 p6, v11

    move-wide/from16 v10, v16

    :goto_7
    iget-wide v7, v6, LZm2;->q:J

    move/from16 v20, v14

    iget-wide v14, v6, LZm2;->m:J

    move-wide/from16 p7, v10

    iget-wide v9, v6, LZm2;->p:J

    sub-long/2addr v14, v9

    mul-long v14, v14, p7

    long-to-float v9, v14

    iget v10, v6, LZm2;->i:F

    div-float/2addr v9, v10

    float-to-long v9, v9

    add-long/2addr v7, v9

    sub-long v9, v12, v7

    invoke-static {v9, v10}, Ljava/lang/Math;->abs(J)J

    move-result-wide v9

    const-wide/32 v14, 0x1312d00

    cmp-long v9, v9, v14

    if-gtz v9, :cond_15

    move-wide v12, v7

    goto :goto_8

    :cond_15
    move-wide/from16 v7, v24

    iput-wide v7, v6, LZm2;->m:J

    move-wide/from16 v7, v22

    iput-wide v7, v6, LZm2;->p:J

    iput-wide v7, v6, LZm2;->n:J

    goto :goto_8

    :cond_16
    move/from16 p5, v10

    move/from16 p6, v11

    move/from16 v20, v14

    :goto_8
    iget-wide v7, v6, LZm2;->m:J

    iput-wide v7, v6, LZm2;->n:J

    iput-wide v12, v6, LZm2;->o:J

    iget-object v7, v6, LZm2;->c:LYm2;

    if-eqz v7, :cond_1b

    iget-wide v8, v6, LZm2;->k:J

    cmp-long v8, v8, v16

    if-nez v8, :cond_17

    goto :goto_b

    :cond_17
    iget-wide v7, v7, LYm2;->a:J

    cmp-long v9, v7, v16

    if-nez v9, :cond_18

    goto :goto_b

    :cond_18
    iget-wide v9, v6, LZm2;->k:J

    sub-long v14, v12, v7

    div-long/2addr v14, v9

    mul-long/2addr v14, v9

    add-long/2addr v14, v7

    cmp-long v7, v12, v14

    if-gtz v7, :cond_19

    sub-long v7, v14, v9

    goto :goto_9

    :cond_19
    add-long/2addr v9, v14

    move-wide v7, v14

    move-wide v14, v9

    :goto_9
    sub-long v9, v14, v12

    sub-long/2addr v12, v7

    cmp-long v9, v9, v12

    if-gez v9, :cond_1a

    goto :goto_a

    :cond_1a
    move-wide v14, v7

    :goto_a
    iget-wide v6, v6, LZm2;->l:J

    sub-long v12, v14, v6

    :cond_1b
    :goto_b
    iput-wide v12, v5, LBU;->b:J

    sub-long/2addr v12, v1

    div-long v12, v12, v18

    iput-wide v12, v5, LBU;->a:J

    iget-wide v1, v0, LVm2;->h:J

    cmp-long v1, v1, v16

    if-eqz v1, :cond_1c

    iget-boolean v1, v0, LVm2;->i:Z

    if-nez v1, :cond_1c

    move/from16 v1, v20

    goto :goto_c

    :cond_1c
    const/4 v1, 0x0

    :goto_c
    iget-object v2, v0, LVm2;->a:LeY0;

    const-wide/32 v6, -0x7a120

    cmp-long v6, v12, v6

    if-gez v6, :cond_1d

    if-nez p9, :cond_1d

    iget-object v6, v2, LIm;->i:LoL1;

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LoL1;

    iget-wide v7, v2, LIm;->k:J

    sub-long/2addr v3, v7

    invoke-interface {v6, v3, v4}, LoL1;->c(J)I

    move-result v3

    if-nez v3, :cond_1e

    :cond_1d
    const/4 v9, 0x0

    goto :goto_e

    :cond_1e
    if-eqz v1, :cond_1f

    iget-object v4, v2, LUX0;->z0:LIM;

    iget v6, v4, LIM;->d:I

    add-int/2addr v6, v3

    iput v6, v4, LIM;->d:I

    iget v3, v4, LIM;->f:I

    iget v6, v2, LeY0;->Z0:I

    add-int/2addr v3, v6

    iput v3, v4, LIM;->f:I

    goto :goto_d

    :cond_1f
    iget-object v4, v2, LUX0;->z0:LIM;

    iget v6, v4, LIM;->j:I

    add-int/lit8 v6, v6, 0x1

    iput v6, v4, LIM;->j:I

    iget v4, v2, LeY0;->Z0:I

    invoke-virtual {v2, v3, v4}, LeY0;->G0(II)V

    :goto_d
    invoke-virtual {v2}, LUX0;->I()Z

    move-result v3

    if-eqz v3, :cond_20

    invoke-virtual {v2}, LUX0;->T()V

    :cond_20
    iget-object v2, v2, LeY0;->O0:LCC;

    const/4 v9, 0x0

    if-eqz v2, :cond_21

    invoke-virtual {v2, v9}, LCC;->a(Z)V

    :cond_21
    move/from16 v11, v20

    goto :goto_f

    :goto_e
    move v11, v9

    :goto_f
    if-eqz v11, :cond_22

    const/4 v1, 0x4

    return v1

    :cond_22
    iget-wide v2, v5, LBU;->a:J

    cmp-long v4, v2, p1

    if-gez v4, :cond_23

    if-nez p9, :cond_23

    move/from16 v15, v20

    goto :goto_10

    :cond_23
    move v15, v9

    :goto_10
    if-eqz v15, :cond_25

    if-eqz v1, :cond_24

    return p5

    :cond_24
    return p6

    :cond_25
    const-wide/32 v4, 0xc350

    cmp-long v1, v2, v4

    if-lez v1, :cond_26

    goto :goto_11

    :cond_26
    return v20

    :cond_27
    :goto_11
    const/4 v1, 0x5

    return v1
.end method

.method public final b(Z)Z
    .locals 8

    const/4 v0, 0x1

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz p1, :cond_0

    iget p1, p0, LVm2;->d:I

    const/4 v3, 0x3

    if-ne p1, v3, :cond_0

    iput-wide v1, p0, LVm2;->h:J

    return v0

    :cond_0
    iget-wide v3, p0, LVm2;->h:J

    cmp-long p1, v3, v1

    const/4 v3, 0x0

    if-nez p1, :cond_1

    return v3

    :cond_1
    iget-object p1, p0, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {p1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v4

    iget-wide v6, p0, LVm2;->h:J

    cmp-long p1, v4, v6

    if-gez p1, :cond_2

    return v0

    :cond_2
    iput-wide v1, p0, LVm2;->h:J

    return v3
.end method

.method public final c(I)V
    .locals 1

    iget v0, p0, LVm2;->d:I

    invoke-static {v0, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, LVm2;->d:I

    return-void
.end method

.method public final d()V
    .locals 6

    const/4 v0, 0x1

    iput-boolean v0, p0, LVm2;->c:Z

    iget-object v1, p0, LVm2;->k:Landroidx/media3/common/util/Clock;

    invoke-interface {v1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v1

    invoke-static {v1, v2}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v1

    iput-wide v1, p0, LVm2;->f:J

    iget-object v1, p0, LVm2;->b:LZm2;

    iput-boolean v0, v1, LZm2;->d:Z

    const-wide/16 v2, 0x0

    iput-wide v2, v1, LZm2;->m:J

    const-wide/16 v2, -0x1

    iput-wide v2, v1, LZm2;->p:J

    iput-wide v2, v1, LZm2;->n:J

    iget-object v0, v1, LZm2;->b:LXm2;

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    iget-object v3, v0, LXm2;->a:Landroid/hardware/display/DisplayManager;

    iget-object v4, v1, LZm2;->c:LYm2;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LYm2;

    iget-object v4, v4, LYm2;->b:Landroid/os/Handler;

    const/4 v5, 0x2

    invoke-virtual {v4, v5}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    invoke-static {}, Landroidx/media3/common/util/Util;->createHandlerForCurrentLooper()Landroid/os/Handler;

    move-result-object v4

    invoke-virtual {v3, v0, v4}, Landroid/hardware/display/DisplayManager;->registerDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;Landroid/os/Handler;)V

    iget-object v0, v0, LXm2;->b:LZm2;

    invoke-virtual {v3, v2}, Landroid/hardware/display/DisplayManager;->getDisplay(I)Landroid/view/Display;

    move-result-object v3

    invoke-static {v0, v3}, LZm2;->a(LZm2;Landroid/view/Display;)V

    :cond_0
    invoke-virtual {v1, v2}, LZm2;->d(Z)V

    return-void
.end method

.method public final e()V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, LVm2;->c:Z

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, LVm2;->h:J

    iget-object v1, p0, LVm2;->b:LZm2;

    iput-boolean v0, v1, LZm2;->d:Z

    iget-object v0, v1, LZm2;->b:LXm2;

    if-eqz v0, :cond_0

    iget-object v2, v0, LXm2;->a:Landroid/hardware/display/DisplayManager;

    invoke-virtual {v2, v0}, Landroid/hardware/display/DisplayManager;->unregisterDisplayListener(Landroid/hardware/display/DisplayManager$DisplayListener;)V

    iget-object v0, v1, LZm2;->c:LYm2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYm2;

    iget-object v0, v0, LYm2;->b:Landroid/os/Handler;

    const/4 v2, 0x3

    invoke-virtual {v0, v2}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    :cond_0
    invoke-virtual {v1}, LZm2;->b()V

    return-void
.end method

.method public final f(F)V
    .locals 4

    iget-object v0, p0, LVm2;->b:LZm2;

    iput p1, v0, LZm2;->f:F

    iget-object p1, v0, LZm2;->a:Lw80;

    iget-object v1, p1, Lw80;->a:Lv80;

    invoke-virtual {v1}, Lv80;->c()V

    iget-object v1, p1, Lw80;->b:Lv80;

    invoke-virtual {v1}, Lv80;->c()V

    const/4 v1, 0x0

    iput-boolean v1, p1, Lw80;->c:Z

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v2, p1, Lw80;->d:J

    iput v1, p1, Lw80;->e:I

    invoke-virtual {v0}, LZm2;->c()V

    return-void
.end method

.method public final g(Landroid/view/Surface;)V
    .locals 3

    iget-object v0, p0, LVm2;->b:LZm2;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    instance-of v1, p1, Llo1;

    if-eqz v1, :cond_0

    const/4 p1, 0x0

    :cond_0
    iget-object v1, v0, LZm2;->e:Landroid/view/Surface;

    const/4 v2, 0x1

    if-ne v1, p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, LZm2;->b()V

    iput-object p1, v0, LZm2;->e:Landroid/view/Surface;

    invoke-virtual {v0, v2}, LZm2;->d(Z)V

    :goto_0
    invoke-virtual {p0, v2}, LVm2;->c(I)V

    return-void
.end method
