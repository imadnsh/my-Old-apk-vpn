.class public final Lbk;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public A:J

.field public B:J

.field public C:J

.field public D:J

.field public E:Z

.field public F:J

.field public G:J

.field public H:Z

.field public I:J

.field public J:Landroidx/media3/common/util/Clock;

.field public final a:LjN;

.field public final b:[J

.field public c:Landroid/media/AudioTrack;

.field public d:I

.field public e:I

.field public f:Lak;

.field public g:I

.field public h:Z

.field public i:J

.field public j:F

.field public k:Z

.field public l:J

.field public m:J

.field public n:Ljava/lang/reflect/Method;

.field public o:J

.field public p:Z

.field public q:Z

.field public r:J

.field public s:J

.field public t:J

.field public u:J

.field public v:J

.field public w:I

.field public x:I

.field public y:J

.field public z:J


# direct methods
.method public constructor <init>(LjN;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LjN;

    iput-object p1, p0, Lbk;->a:LjN;

    :try_start_0
    const-class p1, Landroid/media/AudioTrack;

    const-string v0, "getLatency"

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object p1

    iput-object p1, p0, Lbk;->n:Ljava/lang/reflect/Method;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    const/16 p1, 0xa

    new-array p1, p1, [J

    iput-object p1, p0, Lbk;->b:[J

    sget-object p1, Landroidx/media3/common/util/Clock;->DEFAULT:Landroidx/media3/common/util/Clock;

    iput-object p1, p0, Lbk;->J:Landroidx/media3/common/util/Clock;

    return-void
.end method


# virtual methods
.method public final a(Z)J
    .locals 26

    move-object/from16 v0, p0

    iget-object v1, v0, Lbk;->c:Landroid/media/AudioTrack;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v1

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    iget-object v10, v0, Lbk;->a:LjN;

    const/4 v11, 0x1

    const-wide/16 v12, 0x3e8

    const/4 v14, 0x3

    if-ne v1, v14, :cond_1a

    iget-object v1, v0, Lbk;->J:Landroidx/media3/common/util/Clock;

    invoke-interface {v1}, Landroidx/media3/common/util/Clock;->nanoTime()J

    move-result-wide v15

    div-long v2, v15, v12

    iget-wide v4, v0, Lbk;->m:J

    sub-long v4, v2, v4

    const-wide/16 v17, 0x7530

    cmp-long v1, v4, v17

    if-ltz v1, :cond_2

    invoke-virtual {v0}, Lbk;->b()J

    move-result-wide v4

    iget v1, v0, Lbk;->g:I

    invoke-static {v4, v5, v1}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v4

    cmp-long v1, v4, v7

    if-nez v1, :cond_0

    goto/16 :goto_a

    :cond_0
    iget v1, v0, Lbk;->w:I

    move-wide/from16 v17, v12

    iget v12, v0, Lbk;->j:F

    invoke-static {v4, v5, v12}, Landroidx/media3/common/util/Util;->getPlayoutDurationForMediaDuration(JF)J

    move-result-wide v4

    sub-long/2addr v4, v2

    iget-object v12, v0, Lbk;->b:[J

    aput-wide v4, v12, v1

    iget v1, v0, Lbk;->w:I

    add-int/2addr v1, v11

    const/16 v4, 0xa

    rem-int/2addr v1, v4

    iput v1, v0, Lbk;->w:I

    iget v1, v0, Lbk;->x:I

    if-ge v1, v4, :cond_1

    add-int/2addr v1, v11

    iput v1, v0, Lbk;->x:I

    :cond_1
    iput-wide v2, v0, Lbk;->m:J

    iput-wide v7, v0, Lbk;->l:J

    move v1, v9

    :goto_0
    iget v4, v0, Lbk;->x:I

    if-ge v1, v4, :cond_3

    iget-wide v7, v0, Lbk;->l:J

    aget-wide v19, v12, v1

    int-to-long v4, v4

    div-long v19, v19, v4

    add-long v4, v19, v7

    iput-wide v4, v0, Lbk;->l:J

    add-int/lit8 v1, v1, 0x1

    const-wide/16 v7, 0x0

    goto :goto_0

    :cond_2
    move-wide/from16 v17, v12

    :cond_3
    iget-boolean v1, v0, Lbk;->h:Z

    if-eqz v1, :cond_4

    goto/16 :goto_b

    :cond_4
    iget-object v1, v0, Lbk;->f:Lak;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lak;

    iget-object v4, v1, Lak;->a:LZj;

    if-eqz v4, :cond_11

    iget-object v12, v4, LZj;->b:Landroid/media/AudioTimestamp;

    const-wide/32 v19, 0x7a120

    iget-wide v7, v1, Lak;->e:J

    sub-long v7, v2, v7

    iget-wide v14, v1, Lak;->d:J

    cmp-long v7, v7, v14

    if-gez v7, :cond_5

    goto/16 :goto_3

    :cond_5
    iput-wide v2, v1, Lak;->e:J

    iget-object v7, v4, LZj;->a:Landroid/media/AudioTrack;

    invoke-virtual {v7, v12}, Landroid/media/AudioTrack;->getTimestamp(Landroid/media/AudioTimestamp;)Z

    move-result v7

    if-eqz v7, :cond_8

    iget-wide v14, v12, Landroid/media/AudioTimestamp;->framePosition:J

    iget-wide v5, v4, LZj;->d:J

    cmp-long v21, v5, v14

    if-lez v21, :cond_7

    iget-boolean v8, v4, LZj;->f:Z

    if-eqz v8, :cond_6

    move-object/from16 v22, v12

    iget-wide v11, v4, LZj;->g:J

    add-long/2addr v11, v5

    iput-wide v11, v4, LZj;->g:J

    iput-boolean v9, v4, LZj;->f:Z

    goto :goto_1

    :cond_6
    move-object/from16 v22, v12

    iget-wide v5, v4, LZj;->c:J

    const-wide/16 v11, 0x1

    add-long/2addr v5, v11

    iput-wide v5, v4, LZj;->c:J

    goto :goto_1

    :cond_7
    move-object/from16 v22, v12

    :goto_1
    iput-wide v14, v4, LZj;->d:J

    iget-wide v5, v4, LZj;->g:J

    add-long/2addr v14, v5

    iget-wide v5, v4, LZj;->c:J

    const/16 v8, 0x20

    shl-long/2addr v5, v8

    add-long/2addr v14, v5

    iput-wide v14, v4, LZj;->e:J

    goto :goto_2

    :cond_8
    move-object/from16 v22, v12

    :goto_2
    iget v5, v1, Lak;->b:I

    if-eqz v5, :cond_e

    const/4 v6, 0x1

    if-eq v5, v6, :cond_c

    const/4 v8, 0x2

    if-eq v5, v8, :cond_b

    const/4 v13, 0x3

    if-eq v5, v13, :cond_a

    const/4 v4, 0x4

    if-ne v5, v4, :cond_9

    goto :goto_4

    :cond_9
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_a
    if-eqz v7, :cond_12

    invoke-virtual {v1}, Lak;->a()V

    goto :goto_4

    :cond_b
    if-nez v7, :cond_12

    invoke-virtual {v1}, Lak;->a()V

    goto :goto_4

    :cond_c
    if-eqz v7, :cond_d

    iget-wide v4, v4, LZj;->e:J

    iget-wide v11, v1, Lak;->f:J

    cmp-long v4, v4, v11

    if-lez v4, :cond_12

    const/4 v8, 0x2

    invoke-virtual {v1, v8}, Lak;->b(I)V

    goto :goto_4

    :cond_d
    invoke-virtual {v1}, Lak;->a()V

    goto :goto_4

    :cond_e
    if-eqz v7, :cond_10

    move-object/from16 v5, v22

    iget-wide v5, v5, Landroid/media/AudioTimestamp;->nanoTime:J

    div-long v5, v5, v17

    iget-wide v11, v1, Lak;->c:J

    cmp-long v5, v5, v11

    if-ltz v5, :cond_f

    iget-wide v4, v4, LZj;->e:J

    iput-wide v4, v1, Lak;->f:J

    const/4 v6, 0x1

    invoke-virtual {v1, v6}, Lak;->b(I)V

    goto :goto_4

    :cond_f
    :goto_3
    move v7, v9

    goto :goto_4

    :cond_10
    iget-wide v4, v1, Lak;->c:J

    sub-long v4, v2, v4

    cmp-long v4, v4, v19

    if-lez v4, :cond_12

    const/4 v13, 0x3

    invoke-virtual {v1, v13}, Lak;->b(I)V

    goto :goto_4

    :cond_11
    const-wide/32 v19, 0x7a120

    goto :goto_3

    :cond_12
    :goto_4
    const-string v6, "DefaultAudioSink"

    if-nez v7, :cond_13

    const-wide/32 v22, 0x4c4b40

    goto/16 :goto_8

    :cond_13
    iget-object v7, v1, Lak;->a:LZj;

    if-eqz v7, :cond_14

    iget-object v11, v7, LZj;->b:Landroid/media/AudioTimestamp;

    iget-wide v11, v11, Landroid/media/AudioTimestamp;->nanoTime:J

    div-long v11, v11, v17

    goto :goto_5

    :cond_14
    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    :goto_5
    if-eqz v7, :cond_15

    iget-wide v13, v7, LZj;->e:J

    :goto_6
    const-wide/32 v22, 0x4c4b40

    goto :goto_7

    :cond_15
    const-wide/16 v13, -0x1

    goto :goto_6

    :goto_7
    invoke-virtual {v0}, Lbk;->b()J

    move-result-wide v4

    iget v7, v0, Lbk;->g:I

    invoke-static {v4, v5, v7}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v4

    sub-long v24, v11, v2

    invoke-static/range {v24 .. v25}, Ljava/lang/Math;->abs(J)J

    move-result-wide v24

    cmp-long v7, v24, v22

    const-string v15, ", "

    if-lez v7, :cond_16

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Spurious audio timestamp (system clock mismatch): "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-static {v7, v15, v2, v3, v15}, LLz;->x(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v10, LjN;->a:LmN;

    invoke-virtual {v4}, LmN;->g()J

    move-result-wide v11

    invoke-virtual {v7, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, LmN;->h()J

    move-result-wide v4

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v6, v4}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v4, 0x4

    invoke-virtual {v1, v4}, Lak;->b(I)V

    goto :goto_8

    :cond_16
    iget v7, v0, Lbk;->g:I

    invoke-static {v13, v14, v7}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v7

    sub-long/2addr v7, v4

    invoke-static {v7, v8}, Ljava/lang/Math;->abs(J)J

    move-result-wide v7

    cmp-long v7, v7, v22

    if-lez v7, :cond_17

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Spurious audio timestamp (frame position mismatch): "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-static {v7, v15, v2, v3, v15}, LLz;->x(Ljava/lang/StringBuilder;Ljava/lang/String;JLjava/lang/String;)V

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, v10, LjN;->a:LmN;

    invoke-virtual {v4}, LmN;->g()J

    move-result-wide v11

    invoke-virtual {v7, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, LmN;->h()J

    move-result-wide v4

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v6, v4}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v4, 0x4

    invoke-virtual {v1, v4}, Lak;->b(I)V

    goto :goto_8

    :cond_17
    const/4 v4, 0x4

    iget v5, v1, Lak;->b:I

    if-ne v5, v4, :cond_18

    invoke-virtual {v1}, Lak;->a()V

    :cond_18
    :goto_8
    iget-boolean v1, v0, Lbk;->q:Z

    if-eqz v1, :cond_1b

    iget-object v1, v0, Lbk;->n:Ljava/lang/reflect/Method;

    if-eqz v1, :cond_1b

    iget-wide v4, v0, Lbk;->r:J

    sub-long v4, v2, v4

    cmp-long v4, v4, v19

    if-ltz v4, :cond_1b

    const/4 v4, 0x0

    :try_start_0
    iget-object v5, v0, Lbk;->c:Landroid/media/AudioTrack;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-virtual {v1, v5, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    int-to-long v7, v1

    mul-long v7, v7, v17

    iget-wide v11, v0, Lbk;->i:J

    sub-long/2addr v7, v11

    iput-wide v7, v0, Lbk;->o:J

    const-wide/16 v11, 0x0

    invoke-static {v7, v8, v11, v12}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v7

    iput-wide v7, v0, Lbk;->o:J

    cmp-long v1, v7, v22

    if-lez v1, :cond_19

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v5, "Ignoring impossibly large audio latency: "

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v6, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    const-wide/16 v11, 0x0

    iput-wide v11, v0, Lbk;->o:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_9

    :catch_0
    iput-object v4, v0, Lbk;->n:Ljava/lang/reflect/Method;

    :cond_19
    :goto_9
    iput-wide v2, v0, Lbk;->r:J

    goto :goto_b

    :cond_1a
    :goto_a
    move-wide/from16 v17, v12

    :cond_1b
    :goto_b
    iget-object v1, v0, Lbk;->J:Landroidx/media3/common/util/Clock;

    invoke-interface {v1}, Landroidx/media3/common/util/Clock;->nanoTime()J

    move-result-wide v1

    div-long v1, v1, v17

    iget-object v3, v0, Lbk;->f:Lak;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lak;

    iget v4, v3, Lak;->b:I

    iget-object v3, v3, Lak;->a:LZj;

    const/4 v8, 0x2

    if-ne v4, v8, :cond_1c

    const/4 v9, 0x1

    :cond_1c
    if-eqz v9, :cond_1f

    if-eqz v3, :cond_1d

    iget-wide v4, v3, LZj;->e:J

    goto :goto_c

    :cond_1d
    const-wide/16 v4, -0x1

    :goto_c
    iget v6, v0, Lbk;->g:I

    invoke-static {v4, v5, v6}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v4

    if-eqz v3, :cond_1e

    iget-object v3, v3, LZj;->b:Landroid/media/AudioTimestamp;

    iget-wide v6, v3, Landroid/media/AudioTimestamp;->nanoTime:J

    div-long v6, v6, v17

    goto :goto_d

    :cond_1e
    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    :goto_d
    sub-long v6, v1, v6

    iget v3, v0, Lbk;->j:F

    invoke-static {v6, v7, v3}, Landroidx/media3/common/util/Util;->getMediaDurationForPlayoutDuration(JF)J

    move-result-wide v6

    add-long/2addr v6, v4

    goto :goto_10

    :cond_1f
    iget v3, v0, Lbk;->x:I

    if-nez v3, :cond_20

    invoke-virtual {v0}, Lbk;->b()J

    move-result-wide v3

    iget v5, v0, Lbk;->g:I

    invoke-static {v3, v4, v5}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v3

    :goto_e
    move-wide v6, v3

    goto :goto_f

    :cond_20
    iget-wide v3, v0, Lbk;->l:J

    add-long/2addr v3, v1

    iget v5, v0, Lbk;->j:F

    invoke-static {v3, v4, v5}, Landroidx/media3/common/util/Util;->getMediaDurationForPlayoutDuration(JF)J

    move-result-wide v3

    goto :goto_e

    :goto_f
    if-nez p1, :cond_21

    iget-wide v3, v0, Lbk;->o:J

    sub-long/2addr v6, v3

    const-wide/16 v11, 0x0

    invoke-static {v11, v12, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v6

    :cond_21
    :goto_10
    iget-boolean v3, v0, Lbk;->E:Z

    if-eq v3, v9, :cond_22

    iget-wide v3, v0, Lbk;->D:J

    iput-wide v3, v0, Lbk;->G:J

    iget-wide v3, v0, Lbk;->C:J

    iput-wide v3, v0, Lbk;->F:J

    :cond_22
    iget-wide v3, v0, Lbk;->G:J

    sub-long v3, v1, v3

    const-wide/32 v11, 0xf4240

    cmp-long v5, v3, v11

    if-gez v5, :cond_23

    iget-wide v13, v0, Lbk;->F:J

    iget v5, v0, Lbk;->j:F

    invoke-static {v3, v4, v5}, Landroidx/media3/common/util/Util;->getMediaDurationForPlayoutDuration(JF)J

    move-result-wide v15

    add-long/2addr v15, v13

    mul-long v3, v3, v17

    div-long/2addr v3, v11

    mul-long/2addr v6, v3

    sub-long v12, v17, v3

    mul-long/2addr v12, v15

    add-long/2addr v12, v6

    div-long v6, v12, v17

    :cond_23
    iget-boolean v3, v0, Lbk;->k:Z

    if-nez v3, :cond_24

    iget-wide v3, v0, Lbk;->C:J

    cmp-long v5, v6, v3

    if-lez v5, :cond_24

    const/4 v5, 0x1

    iput-boolean v5, v0, Lbk;->k:Z

    sub-long v3, v6, v3

    invoke-static {v3, v4}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v3

    iget v5, v0, Lbk;->j:F

    invoke-static {v3, v4, v5}, Landroidx/media3/common/util/Util;->getPlayoutDurationForMediaDuration(JF)J

    move-result-wide v3

    iget-object v5, v0, Lbk;->J:Landroidx/media3/common/util/Clock;

    invoke-interface {v5}, Landroidx/media3/common/util/Clock;->currentTimeMillis()J

    move-result-wide v11

    invoke-static {v3, v4}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v3

    sub-long/2addr v11, v3

    iget-object v3, v10, LjN;->a:LmN;

    iget-object v3, v3, LmN;->s:LK71;

    if-eqz v3, :cond_24

    iget-object v3, v3, LK71;->b:Ljava/lang/Object;

    check-cast v3, LLX0;

    iget-object v3, v3, LLX0;->F0:LbA2;

    iget-object v4, v3, LbA2;->a:Ljava/lang/Object;

    check-cast v4, Landroid/os/Handler;

    if-eqz v4, :cond_24

    new-instance v5, LTj;

    const/4 v8, 0x0

    invoke-direct {v5, v3, v11, v12, v8}, LTj;-><init>(Ljava/lang/Object;JI)V

    invoke-virtual {v4, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_24
    iput-wide v1, v0, Lbk;->D:J

    iput-wide v6, v0, Lbk;->C:J

    iput-boolean v9, v0, Lbk;->E:Z

    return-wide v6
.end method

.method public final b()J
    .locals 11

    iget-object v0, p0, Lbk;->J:Landroidx/media3/common/util/Clock;

    invoke-interface {v0}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v0

    iget-wide v2, p0, Lbk;->y:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v2, v4

    const/4 v3, 0x2

    if-eqz v2, :cond_1

    iget-object v2, p0, Lbk;->c:Landroid/media/AudioTrack;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/media/AudioTrack;

    invoke-virtual {v2}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v2

    if-ne v2, v3, :cond_0

    iget-wide v0, p0, Lbk;->A:J

    return-wide v0

    :cond_0
    invoke-static {v0, v1}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v0

    iget-wide v2, p0, Lbk;->y:J

    sub-long/2addr v0, v2

    iget v2, p0, Lbk;->j:F

    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/Util;->getMediaDurationForPlayoutDuration(JF)J

    move-result-wide v0

    iget v2, p0, Lbk;->g:I

    invoke-static {v0, v1, v2}, Landroidx/media3/common/util/Util;->durationUsToSampleCount(JI)J

    move-result-wide v0

    iget-wide v2, p0, Lbk;->B:J

    iget-wide v4, p0, Lbk;->A:J

    add-long/2addr v4, v0

    invoke-static {v2, v3, v4, v5}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v0

    return-wide v0

    :cond_1
    iget-wide v6, p0, Lbk;->s:J

    sub-long v6, v0, v6

    const-wide/16 v8, 0x5

    cmp-long v2, v6, v8

    if-ltz v2, :cond_a

    iget-object v2, p0, Lbk;->c:Landroid/media/AudioTrack;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/media/AudioTrack;

    invoke-virtual {v2}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v6

    const/4 v7, 0x1

    if-ne v6, v7, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Landroid/media/AudioTrack;->getPlaybackHeadPosition()I

    move-result v2

    int-to-long v7, v2

    const-wide v9, 0xffffffffL

    and-long/2addr v7, v9

    iget-boolean v2, p0, Lbk;->h:Z

    const-wide/16 v9, 0x0

    if-eqz v2, :cond_4

    if-ne v6, v3, :cond_3

    cmp-long v2, v7, v9

    if-nez v2, :cond_3

    iget-wide v2, p0, Lbk;->t:J

    iput-wide v2, p0, Lbk;->v:J

    :cond_3
    iget-wide v2, p0, Lbk;->v:J

    add-long/2addr v7, v2

    :cond_4
    sget v2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v3, 0x1d

    if-gt v2, v3, :cond_6

    cmp-long v2, v7, v9

    if-nez v2, :cond_5

    iget-wide v2, p0, Lbk;->t:J

    cmp-long v2, v2, v9

    if-lez v2, :cond_5

    const/4 v2, 0x3

    if-ne v6, v2, :cond_5

    iget-wide v2, p0, Lbk;->z:J

    cmp-long v2, v2, v4

    if-nez v2, :cond_9

    iput-wide v0, p0, Lbk;->z:J

    goto :goto_1

    :cond_5
    iput-wide v4, p0, Lbk;->z:J

    :cond_6
    iget-wide v2, p0, Lbk;->t:J

    cmp-long v4, v2, v7

    if-lez v4, :cond_8

    iget-boolean v4, p0, Lbk;->H:Z

    if-eqz v4, :cond_7

    iget-wide v4, p0, Lbk;->I:J

    add-long/2addr v4, v2

    iput-wide v4, p0, Lbk;->I:J

    const/4 v2, 0x0

    iput-boolean v2, p0, Lbk;->H:Z

    goto :goto_0

    :cond_7
    iget-wide v2, p0, Lbk;->u:J

    const-wide/16 v4, 0x1

    add-long/2addr v2, v4

    iput-wide v2, p0, Lbk;->u:J

    :cond_8
    :goto_0
    iput-wide v7, p0, Lbk;->t:J

    :cond_9
    :goto_1
    iput-wide v0, p0, Lbk;->s:J

    :cond_a
    iget-wide v0, p0, Lbk;->t:J

    iget-wide v2, p0, Lbk;->I:J

    add-long/2addr v0, v2

    iget-wide v2, p0, Lbk;->u:J

    const/16 v4, 0x20

    shl-long/2addr v2, v4

    add-long/2addr v0, v2

    return-wide v0
.end method

.method public final c(J)Z
    .locals 4

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, Lbk;->a(Z)J

    move-result-wide v1

    iget v3, p0, Lbk;->g:I

    invoke-static {v1, v2, v3}, Landroidx/media3/common/util/Util;->durationUsToSampleCount(JI)J

    move-result-wide v1

    cmp-long p1, p1, v1

    if-gtz p1, :cond_1

    iget-boolean p1, p0, Lbk;->h:Z

    if-eqz p1, :cond_0

    iget-object p1, p0, Lbk;->c:Landroid/media/AudioTrack;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/AudioTrack;

    invoke-virtual {p1}, Landroid/media/AudioTrack;->getPlayState()I

    move-result p1

    const/4 p2, 0x2

    if-ne p1, p2, :cond_0

    invoke-virtual {p0}, Lbk;->b()J

    move-result-wide p1

    const-wide/16 v1, 0x0

    cmp-long p1, p1, v1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    return v0

    :cond_1
    :goto_0
    const/4 p1, 0x1

    return p1
.end method

.method public final d()V
    .locals 3

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lbk;->l:J

    const/4 v2, 0x0

    iput v2, p0, Lbk;->x:I

    iput v2, p0, Lbk;->w:I

    iput-wide v0, p0, Lbk;->m:J

    iput-wide v0, p0, Lbk;->D:J

    iput-wide v0, p0, Lbk;->G:J

    iput-boolean v2, p0, Lbk;->k:Z

    return-void
.end method
