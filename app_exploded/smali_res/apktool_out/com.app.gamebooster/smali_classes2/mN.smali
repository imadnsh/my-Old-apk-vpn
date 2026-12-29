.class public final LmN;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LXj;


# static fields
.field public static final m0:Ljava/lang/Object;

.field public static n0:Ljava/util/concurrent/ExecutorService;

.field public static o0:I


# instance fields
.field public A:Landroidx/media3/common/AudioAttributes;

.field public B:LgN;

.field public C:LgN;

.field public D:Landroidx/media3/common/PlaybackParameters;

.field public E:Z

.field public F:Ljava/nio/ByteBuffer;

.field public G:I

.field public H:J

.field public I:J

.field public J:J

.field public K:J

.field public L:I

.field public M:Z

.field public N:Z

.field public O:J

.field public P:F

.field public Q:Ljava/nio/ByteBuffer;

.field public R:I

.field public S:Ljava/nio/ByteBuffer;

.field public T:[B

.field public U:I

.field public V:Z

.field public W:Z

.field public X:Z

.field public Y:Z

.field public Z:Z

.field public final a:Landroid/content/Context;

.field public a0:I

.field public final b:LHS;

.field public b0:Landroidx/media3/common/AuxEffectInfo;

.field public final c:Z

.field public c0:LJj;

.field public final d:LKv;

.field public d0:Z

.field public final e:LTe2;

.field public e0:J

.field public final f:LgG1;

.field public f0:J

.field public final g:LgG1;

.field public g0:Z

.field public final h:Landroidx/media3/common/util/ConditionVariable;

.field public h0:Z

.field public final i:Lbk;

.field public i0:Landroid/os/Looper;

.field public final j:Ljava/util/ArrayDeque;

.field public j0:J

.field public final k:Z

.field public k0:J

.field public l:I

.field public l0:Landroid/os/Handler;

.field public m:LlN;

.field public final n:Lrw;

.field public final o:Lrw;

.field public final p:LX81;

.field public final q:LdN;

.field public r:Lup1;

.field public s:LK71;

.field public t:LfN;

.field public u:LfN;

.field public v:Landroidx/media3/common/audio/AudioProcessingPipeline;

.field public w:Landroid/media/AudioTrack;

.field public x:LEj;

.field public y:LIj;

.field public z:LiN;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LmN;->m0:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LeN;)V
    .locals 8

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iget-object v0, p1, LeN;->a:Landroid/content/Context;

    iput-object v0, p0, LmN;->a:Landroid/content/Context;

    sget-object v1, Landroidx/media3/common/AudioAttributes;->DEFAULT:Landroidx/media3/common/AudioAttributes;

    iput-object v1, p0, LmN;->A:Landroidx/media3/common/AudioAttributes;

    if-eqz v0, :cond_0

    sget-object v2, LEj;->c:LEj;

    sget v2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/4 v2, 0x0

    invoke-static {v0, v1, v2}, LEj;->c(Landroid/content/Context;Landroidx/media3/common/AudioAttributes;LJj;)LEj;

    move-result-object v0

    goto :goto_0

    :cond_0
    iget-object v0, p1, LeN;->b:LEj;

    :goto_0
    iput-object v0, p0, LmN;->x:LEj;

    iget-object v0, p1, LeN;->c:LHS;

    iput-object v0, p0, LmN;->b:LHS;

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LmN;->c:Z

    iput-boolean v0, p0, LmN;->k:Z

    iput v0, p0, LmN;->l:I

    iget-object v1, p1, LeN;->e:LX81;

    iput-object v1, p0, LmN;->p:LX81;

    iget-object p1, p1, LeN;->f:LZM;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LdN;

    iput-object p1, p0, LmN;->q:LdN;

    new-instance p1, Landroidx/media3/common/util/ConditionVariable;

    sget-object v1, Landroidx/media3/common/util/Clock;->DEFAULT:Landroidx/media3/common/util/Clock;

    invoke-direct {p1, v1}, Landroidx/media3/common/util/ConditionVariable;-><init>(Landroidx/media3/common/util/Clock;)V

    iput-object p1, p0, LmN;->h:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {p1}, Landroidx/media3/common/util/ConditionVariable;->open()Z

    new-instance p1, Lbk;

    new-instance v1, LjN;

    invoke-direct {v1, p0}, LjN;-><init>(LmN;)V

    invoke-direct {p1, v1}, Lbk;-><init>(LjN;)V

    iput-object p1, p0, LmN;->i:Lbk;

    new-instance p1, LKv;

    invoke-direct {p1}, Landroidx/media3/common/audio/BaseAudioProcessor;-><init>()V

    iput-object p1, p0, LmN;->d:LKv;

    new-instance v1, LTe2;

    invoke-direct {v1}, Landroidx/media3/common/audio/BaseAudioProcessor;-><init>()V

    sget-object v2, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    iput-object v2, v1, LTe2;->e:[B

    iput-object v1, p0, LmN;->e:LTe2;

    new-instance v2, Landroidx/media3/common/audio/ToInt16PcmAudioProcessor;

    invoke-direct {v2}, Landroidx/media3/common/audio/ToInt16PcmAudioProcessor;-><init>()V

    sget-object v3, Lns0;->b:Ljs0;

    filled-new-array {v2, p1, v1}, [Ljava/lang/Object;

    move-result-object p1

    const/4 v1, 0x3

    invoke-static {v1, p1}, LeM;->m(I[Ljava/lang/Object;)V

    invoke-static {v1, p1}, Lns0;->m(I[Ljava/lang/Object;)LgG1;

    move-result-object p1

    iput-object p1, p0, LmN;->f:LgG1;

    new-instance p1, Lac2;

    invoke-direct {p1}, Landroidx/media3/common/audio/BaseAudioProcessor;-><init>()V

    invoke-static {p1}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object p1

    iput-object p1, p0, LmN;->g:LgG1;

    const/high16 p1, 0x3f800000    # 1.0f

    iput p1, p0, LmN;->P:F

    iput v0, p0, LmN;->a0:I

    new-instance p1, Landroidx/media3/common/AuxEffectInfo;

    const/4 v1, 0x0

    invoke-direct {p1, v0, v1}, Landroidx/media3/common/AuxEffectInfo;-><init>(IF)V

    iput-object p1, p0, LmN;->b0:Landroidx/media3/common/AuxEffectInfo;

    new-instance v2, LgN;

    sget-object v3, Landroidx/media3/common/PlaybackParameters;->DEFAULT:Landroidx/media3/common/PlaybackParameters;

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    invoke-direct/range {v2 .. v7}, LgN;-><init>(Landroidx/media3/common/PlaybackParameters;JJ)V

    iput-object v2, p0, LmN;->C:LgN;

    iput-object v3, p0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    iput-boolean v0, p0, LmN;->E:Z

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LmN;->j:Ljava/util/ArrayDeque;

    new-instance p1, Lrw;

    const/4 v0, 0x1

    invoke-direct {p1, v0}, Lrw;-><init>(I)V

    iput-object p1, p0, LmN;->n:Lrw;

    new-instance p1, Lrw;

    invoke-direct {p1, v0}, Lrw;-><init>(I)V

    iput-object p1, p0, LmN;->o:Lrw;

    return-void
.end method

.method public static m(Landroid/media/AudioTrack;)Z
    .locals 2

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    invoke-static {p0}, LxD;->x(Landroid/media/AudioTrack;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public final a(J)V
    .locals 9

    invoke-virtual {p0}, LmN;->t()Z

    move-result v0

    iget-boolean v1, p0, LmN;->c:Z

    iget-object v2, p0, LmN;->b:LHS;

    if-nez v0, :cond_2

    iget-boolean v0, p0, LmN;->d0:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LmN;->u:LfN;

    iget v3, v0, LfN;->c:I

    if-nez v3, :cond_1

    iget-object v0, v0, LfN;->a:Landroidx/media3/common/Format;

    iget v0, v0, Landroidx/media3/common/Format;->pcmEncoding:I

    if-eqz v1, :cond_0

    invoke-static {v0}, Landroidx/media3/common/util/Util;->isEncodingHighResolutionPcm(I)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    invoke-virtual {v2, v0}, LHS;->applyPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)Landroidx/media3/common/PlaybackParameters;

    goto :goto_1

    :cond_1
    :goto_0
    sget-object v0, Landroidx/media3/common/PlaybackParameters;->DEFAULT:Landroidx/media3/common/PlaybackParameters;

    :goto_1
    iput-object v0, p0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    :goto_2
    move-object v4, v0

    goto :goto_3

    :cond_2
    sget-object v0, Landroidx/media3/common/PlaybackParameters;->DEFAULT:Landroidx/media3/common/PlaybackParameters;

    goto :goto_2

    :goto_3
    iget-boolean v0, p0, LmN;->d0:Z

    if-nez v0, :cond_4

    iget-object v0, p0, LmN;->u:LfN;

    iget v3, v0, LfN;->c:I

    if-nez v3, :cond_4

    iget-object v0, v0, LfN;->a:Landroidx/media3/common/Format;

    iget v0, v0, Landroidx/media3/common/Format;->pcmEncoding:I

    if-eqz v1, :cond_3

    invoke-static {v0}, Landroidx/media3/common/util/Util;->isEncodingHighResolutionPcm(I)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_4

    :cond_3
    iget-boolean v0, p0, LmN;->E:Z

    iget-object v1, v2, LHS;->b:Ljava/lang/Object;

    check-cast v1, LaU1;

    iput-boolean v0, v1, LaU1;->g:Z

    goto :goto_5

    :cond_4
    :goto_4
    const/4 v0, 0x0

    :goto_5
    iput-boolean v0, p0, LmN;->E:Z

    new-instance v3, LgN;

    const-wide/16 v0, 0x0

    invoke-static {v0, v1, p1, p2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    iget-object p1, p0, LmN;->u:LfN;

    invoke-virtual {p0}, LmN;->h()J

    move-result-wide v0

    iget p1, p1, LfN;->e:I

    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v7

    invoke-direct/range {v3 .. v8}, LgN;-><init>(Landroidx/media3/common/PlaybackParameters;JJ)V

    iget-object p1, p0, LmN;->j:Ljava/util/ArrayDeque;

    invoke-virtual {p1, v3}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LmN;->u:LfN;

    iget-object p1, p1, LfN;->i:Landroidx/media3/common/audio/AudioProcessingPipeline;

    iput-object p1, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {p1}, Landroidx/media3/common/audio/AudioProcessingPipeline;->flush()V

    iget-object p1, p0, LmN;->s:LK71;

    if-eqz p1, :cond_5

    iget-boolean p2, p0, LmN;->E:Z

    iget-object p1, p1, LK71;->b:Ljava/lang/Object;

    check-cast p1, LLX0;

    iget-object p1, p1, LLX0;->F0:LbA2;

    iget-object v0, p1, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    if-eqz v0, :cond_5

    new-instance v1, Ln;

    const/4 v2, 0x1

    invoke-direct {v1, p1, p2, v2}, Ln;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_5
    return-void
.end method

.method public final b(Landroidx/media3/common/Format;[I)V
    .locals 27

    move-object/from16 v1, p0

    move-object/from16 v3, p1

    invoke-virtual {v1}, LmN;->n()V

    const-string v0, "audio/raw"

    iget-object v2, v3, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    iget-boolean v4, v1, LmN;->k:Z

    const/16 v5, 0x8

    const/4 v6, -0x1

    const/4 v7, 0x1

    if-eqz v0, :cond_4

    iget v0, v3, Landroidx/media3/common/Format;->pcmEncoding:I

    invoke-static {v0}, Landroidx/media3/common/util/Util;->isEncodingLinearPcm(I)Z

    move-result v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget v0, v3, Landroidx/media3/common/Format;->pcmEncoding:I

    iget v9, v3, Landroidx/media3/common/Format;->channelCount:I

    invoke-static {v0, v9}, Landroidx/media3/common/util/Util;->getPcmFrameSize(II)I

    move-result v0

    new-instance v9, Lis0;

    const/4 v10, 0x4

    invoke-direct {v9, v10}, Les0;-><init>(I)V

    iget v10, v3, Landroidx/media3/common/Format;->pcmEncoding:I

    iget-boolean v11, v1, LmN;->c:Z

    if-eqz v11, :cond_0

    invoke-static {v10}, Landroidx/media3/common/util/Util;->isEncodingHighResolutionPcm(I)Z

    move-result v10

    if-eqz v10, :cond_0

    iget-object v10, v1, LmN;->g:LgG1;

    invoke-virtual {v9, v10}, Les0;->d(Ljava/lang/Iterable;)V

    goto :goto_0

    :cond_0
    iget-object v10, v1, LmN;->f:LgG1;

    invoke-virtual {v9, v10}, Les0;->d(Ljava/lang/Iterable;)V

    iget-object v10, v1, LmN;->b:LHS;

    iget-object v10, v10, LHS;->a:Ljava/lang/Object;

    check-cast v10, [Landroidx/media3/common/audio/AudioProcessor;

    invoke-virtual {v9, v10}, Les0;->b([Ljava/lang/Object;)V

    :goto_0
    new-instance v10, Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v9}, Lis0;->g()LgG1;

    move-result-object v9

    invoke-direct {v10, v9}, Landroidx/media3/common/audio/AudioProcessingPipeline;-><init>(Lns0;)V

    iget-object v9, v1, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v10, v9}, Landroidx/media3/common/audio/AudioProcessingPipeline;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1

    iget-object v10, v1, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    :cond_1
    iget v9, v3, Landroidx/media3/common/Format;->encoderDelay:I

    iget v11, v3, Landroidx/media3/common/Format;->encoderPadding:I

    iget-object v12, v1, LmN;->e:LTe2;

    iput v9, v12, LTe2;->a:I

    iput v11, v12, LTe2;->b:I

    sget v9, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v11, 0x15

    if-ge v9, v11, :cond_2

    iget v9, v3, Landroidx/media3/common/Format;->channelCount:I

    if-ne v9, v5, :cond_2

    if-nez p2, :cond_2

    const/4 v9, 0x6

    new-array v11, v9, [I

    const/4 v12, 0x0

    :goto_1
    if-ge v12, v9, :cond_3

    aput v12, v11, v12

    add-int/lit8 v12, v12, 0x1

    goto :goto_1

    :cond_2
    move-object/from16 v11, p2

    :cond_3
    iget-object v9, v1, LmN;->d:LKv;

    iput-object v11, v9, LKv;->a:[I

    new-instance v9, Landroidx/media3/common/audio/AudioProcessor$AudioFormat;

    invoke-direct {v9, v3}, Landroidx/media3/common/audio/AudioProcessor$AudioFormat;-><init>(Landroidx/media3/common/Format;)V

    :try_start_0
    invoke-virtual {v10, v9}, Landroidx/media3/common/audio/AudioProcessingPipeline;->configure(Landroidx/media3/common/audio/AudioProcessor$AudioFormat;)Landroidx/media3/common/audio/AudioProcessor$AudioFormat;

    move-result-object v9
    :try_end_0
    .catch Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException; {:try_start_0 .. :try_end_0} :catch_0

    iget v11, v9, Landroidx/media3/common/audio/AudioProcessor$AudioFormat;->encoding:I

    iget v12, v9, Landroidx/media3/common/audio/AudioProcessor$AudioFormat;->sampleRate:I

    iget v13, v9, Landroidx/media3/common/audio/AudioProcessor$AudioFormat;->channelCount:I

    invoke-static {v13}, Landroidx/media3/common/util/Util;->getAudioTrackChannelConfig(I)I

    move-result v13

    iget v9, v9, Landroidx/media3/common/audio/AudioProcessor$AudioFormat;->channelCount:I

    invoke-static {v11, v9}, Landroidx/media3/common/util/Util;->getPcmFrameSize(II)I

    move-result v9

    move v14, v4

    move v4, v0

    move v0, v11

    move-object v11, v10

    move v10, v12

    move v12, v14

    move v14, v13

    const/4 v13, 0x0

    const/4 v15, 0x0

    goto/16 :goto_3

    :catch_0
    move-exception v0

    new-instance v2, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    invoke-direct {v2, v0, v3}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Landroidx/media3/common/audio/AudioProcessor$UnhandledAudioFormatException;Landroidx/media3/common/Format;)V

    throw v2

    :cond_4
    new-instance v10, Landroidx/media3/common/audio/AudioProcessingPipeline;

    sget-object v0, Lns0;->b:Ljs0;

    sget-object v0, LgG1;->e:LgG1;

    invoke-direct {v10, v0}, Landroidx/media3/common/audio/AudioProcessingPipeline;-><init>(Lns0;)V

    iget v12, v3, Landroidx/media3/common/Format;->sampleRate:I

    iget v0, v1, LmN;->l:I

    if-eqz v0, :cond_5

    invoke-virtual/range {p0 .. p1}, LmN;->e(Landroidx/media3/common/Format;)LOj;

    move-result-object v0

    goto :goto_2

    :cond_5
    sget-object v0, LOj;->d:LOj;

    :goto_2
    iget v9, v1, LmN;->l:I

    if-eqz v9, :cond_6

    iget-boolean v9, v0, LOj;->a:Z

    if-eqz v9, :cond_6

    iget-object v4, v3, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    iget-object v9, v3, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    invoke-static {v4, v9}, Landroidx/media3/common/MimeTypes;->getEncoding(Ljava/lang/String;Ljava/lang/String;)I

    move-result v11

    iget v4, v3, Landroidx/media3/common/Format;->channelCount:I

    invoke-static {v4}, Landroidx/media3/common/util/Util;->getAudioTrackChannelConfig(I)I

    move-result v13

    iget-boolean v0, v0, LOj;->b:Z

    move v4, v6

    move v9, v4

    move v15, v7

    move v14, v13

    move v13, v0

    move v0, v11

    move-object v11, v10

    move v10, v12

    move v12, v15

    goto :goto_3

    :cond_6
    iget-object v0, v1, LmN;->x:LEj;

    iget-object v9, v1, LmN;->A:Landroidx/media3/common/AudioAttributes;

    invoke-virtual {v0, v9, v3}, LEj;->d(Landroidx/media3/common/AudioAttributes;Landroidx/media3/common/Format;)Landroid/util/Pair;

    move-result-object v0

    if-eqz v0, :cond_14

    iget-object v9, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v11

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v13

    move v9, v6

    move v0, v11

    move v14, v13

    const/4 v13, 0x0

    const/4 v15, 0x2

    move-object v11, v10

    move v10, v12

    move v12, v4

    move v4, v9

    :goto_3
    const-string v8, ") for: "

    if-eqz v0, :cond_13

    if-eqz v14, :cond_12

    iget v8, v3, Landroidx/media3/common/Format;->bitrate:I

    const-string v5, "audio/vnd.dts.hd;profile=lbr"

    iget-object v2, v3, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7

    if-ne v8, v6, :cond_7

    const v8, 0xbb800

    :cond_7
    invoke-static {v10, v14, v0}, Landroid/media/AudioTrack;->getMinBufferSize(III)I

    move-result v2

    const/4 v5, -0x2

    if-eq v2, v5, :cond_8

    move v5, v7

    goto :goto_4

    :cond_8
    const/4 v5, 0x0

    :goto_4
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    if-eq v9, v6, :cond_9

    move v5, v9

    goto :goto_5

    :cond_9
    move v5, v7

    :goto_5
    if-eqz v12, :cond_a

    const-wide/high16 v18, 0x4020000000000000L    # 8.0

    goto :goto_6

    :cond_a
    const-wide/high16 v18, 0x3ff0000000000000L    # 1.0

    :goto_6
    iget-object v6, v1, LmN;->p:LX81;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-wide/32 v20, 0xf4240

    const v6, 0x3d090

    if-eqz v15, :cond_10

    if-eq v15, v7, :cond_f

    move/from16 v22, v7

    const/4 v7, 0x2

    if-ne v15, v7, :cond_e

    const/4 v7, 0x5

    if-ne v0, v7, :cond_c

    const v6, 0x7a120

    :cond_b
    :goto_7
    const/4 v7, -0x1

    goto :goto_8

    :cond_c
    const/16 v7, 0x8

    if-ne v0, v7, :cond_b

    const v6, 0xf4240

    goto :goto_7

    :goto_8
    if-eq v8, v7, :cond_d

    sget-object v7, Ljava/math/RoundingMode;->CEILING:Ljava/math/RoundingMode;

    const/16 v7, 0x8

    invoke-static {v8, v7}, LR81;->u(II)I

    move-result v7

    :goto_9
    move/from16 p2, v4

    goto :goto_a

    :cond_d
    invoke-static {v0}, LX81;->n(I)I

    move-result v7

    goto :goto_9

    :goto_a
    int-to-long v3, v6

    int-to-long v6, v7

    mul-long/2addr v3, v6

    div-long v3, v3, v20

    invoke-static {v3, v4}, LUv2;->q(J)I

    move-result v3

    :goto_b
    move/from16 v16, v5

    goto :goto_c

    :cond_e
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_f
    move/from16 p2, v4

    move/from16 v22, v7

    invoke-static {v0}, LX81;->n(I)I

    move-result v3

    const v4, 0x2faf080

    int-to-long v6, v4

    int-to-long v3, v3

    mul-long/2addr v6, v3

    div-long v6, v6, v20

    invoke-static {v6, v7}, LUv2;->q(J)I

    move-result v3

    goto :goto_b

    :cond_10
    move/from16 p2, v4

    move/from16 v22, v7

    mul-int/lit8 v3, v2, 0x4

    int-to-long v6, v6

    move-wide/from16 v16, v6

    int-to-long v6, v10

    mul-long v16, v16, v6

    move-wide/from16 v23, v6

    int-to-long v6, v5

    mul-long v16, v16, v6

    div-long v16, v16, v20

    invoke-static/range {v16 .. v17}, LUv2;->q(J)I

    move-result v4

    const v8, 0xb71b0

    move/from16 v16, v5

    move-wide/from16 v25, v6

    int-to-long v5, v8

    mul-long v5, v5, v23

    mul-long v5, v5, v25

    div-long v5, v5, v20

    invoke-static {v5, v6}, LUv2;->q(J)I

    move-result v5

    invoke-static {v3, v4, v5}, Landroidx/media3/common/util/Util;->constrainValue(III)I

    move-result v3

    :goto_c
    int-to-double v3, v3

    mul-double v3, v3, v18

    double-to-int v3, v3

    invoke-static {v2, v3}, Ljava/lang/Math;->max(II)I

    move-result v2

    add-int v2, v2, v16

    add-int/lit8 v2, v2, -0x1

    div-int v2, v2, v16

    mul-int v2, v2, v16

    const/4 v3, 0x0

    iput-boolean v3, v1, LmN;->g0:Z

    move v7, v10

    move v10, v2

    new-instance v2, LfN;

    move v8, v14

    iget-boolean v14, v1, LmN;->d0:Z

    move-object/from16 v3, p1

    move/from16 v4, p2

    move v6, v9

    move v5, v15

    move v9, v0

    invoke-direct/range {v2 .. v14}, LfN;-><init>(Landroidx/media3/common/Format;IIIIIIILandroidx/media3/common/audio/AudioProcessingPipeline;ZZZ)V

    invoke-virtual {v1}, LmN;->l()Z

    move-result v0

    if-eqz v0, :cond_11

    iput-object v2, v1, LmN;->t:LfN;

    return-void

    :cond_11
    iput-object v2, v1, LmN;->u:LfN;

    return-void

    :cond_12
    move v5, v15

    new-instance v0, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Invalid output channel config (mode="

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v3}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;Landroidx/media3/common/Format;)V

    throw v0

    :cond_13
    move v5, v15

    new-instance v0, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Invalid output encoding (mode="

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v3}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;Landroidx/media3/common/Format;)V

    throw v0

    :cond_14
    new-instance v0, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Unable to configure passthrough for: "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2, v3}, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;-><init>(Ljava/lang/String;Landroidx/media3/common/Format;)V

    throw v0
.end method

.method public final c()Z
    .locals 5

    iget-object v0, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v0}, Landroidx/media3/common/audio/AudioProcessingPipeline;->isOperational()Z

    move-result v0

    const/4 v1, 0x0

    const-wide/high16 v2, -0x8000000000000000L

    const/4 v4, 0x1

    if-nez v0, :cond_2

    iget-object v0, p0, LmN;->S:Ljava/nio/ByteBuffer;

    if-nez v0, :cond_0

    return v4

    :cond_0
    invoke-virtual {p0, v0, v2, v3}, LmN;->u(Ljava/nio/ByteBuffer;J)V

    iget-object v0, p0, LmN;->S:Ljava/nio/ByteBuffer;

    if-nez v0, :cond_1

    return v4

    :cond_1
    return v1

    :cond_2
    iget-object v0, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v0}, Landroidx/media3/common/audio/AudioProcessingPipeline;->queueEndOfStream()V

    invoke-virtual {p0, v2, v3}, LmN;->q(J)V

    iget-object v0, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v0}, Landroidx/media3/common/audio/AudioProcessingPipeline;->isEnded()Z

    move-result v0

    if-eqz v0, :cond_4

    iget-object v0, p0, LmN;->S:Ljava/nio/ByteBuffer;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    move-result v0

    if-nez v0, :cond_4

    :cond_3
    return v4

    :cond_4
    return v1
.end method

.method public final d()V
    .locals 12

    invoke-virtual {p0}, LmN;->l()Z

    move-result v0

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    if-eqz v0, :cond_6

    iput-wide v1, p0, LmN;->H:J

    iput-wide v1, p0, LmN;->I:J

    iput-wide v1, p0, LmN;->J:J

    iput-wide v1, p0, LmN;->K:J

    const/4 v0, 0x0

    iput-boolean v0, p0, LmN;->h0:Z

    iput v0, p0, LmN;->L:I

    new-instance v4, LgN;

    iget-object v5, p0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    invoke-direct/range {v4 .. v9}, LgN;-><init>(Landroidx/media3/common/PlaybackParameters;JJ)V

    iput-object v4, p0, LmN;->C:LgN;

    iput-wide v1, p0, LmN;->O:J

    iput-object v3, p0, LmN;->B:LgN;

    iget-object v4, p0, LmN;->j:Ljava/util/ArrayDeque;

    invoke-virtual {v4}, Ljava/util/ArrayDeque;->clear()V

    iput-object v3, p0, LmN;->Q:Ljava/nio/ByteBuffer;

    iput v0, p0, LmN;->R:I

    iput-object v3, p0, LmN;->S:Ljava/nio/ByteBuffer;

    iput-boolean v0, p0, LmN;->W:Z

    iput-boolean v0, p0, LmN;->V:Z

    iput-boolean v0, p0, LmN;->X:Z

    iput-object v3, p0, LmN;->F:Ljava/nio/ByteBuffer;

    iput v0, p0, LmN;->G:I

    iget-object v4, p0, LmN;->e:LTe2;

    iput-wide v1, v4, LTe2;->g:J

    iget-object v4, p0, LmN;->u:LfN;

    iget-object v4, v4, LfN;->i:Landroidx/media3/common/audio/AudioProcessingPipeline;

    iput-object v4, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v4}, Landroidx/media3/common/audio/AudioProcessingPipeline;->flush()V

    iget-object v4, p0, LmN;->i:Lbk;

    iget-object v4, v4, Lbk;->c:Landroid/media/AudioTrack;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/media/AudioTrack;

    invoke-virtual {v4}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v4

    const/4 v5, 0x3

    if-ne v4, v5, :cond_0

    iget-object v4, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v4}, Landroid/media/AudioTrack;->pause()V

    :cond_0
    iget-object v4, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v4}, LmN;->m(Landroid/media/AudioTrack;)Z

    move-result v4

    if-eqz v4, :cond_1

    iget-object v4, p0, LmN;->m:LlN;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LlN;

    iget-object v5, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v4, v5}, LlN;->b(Landroid/media/AudioTrack;)V

    :cond_1
    sget v4, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v5, 0x15

    if-ge v4, v5, :cond_2

    iget-boolean v5, p0, LmN;->Z:Z

    if-nez v5, :cond_2

    iput v0, p0, LmN;->a0:I

    :cond_2
    iget-object v0, p0, LmN;->u:LfN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v9, LWj;

    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    iget-object v0, p0, LmN;->t:LfN;

    if-eqz v0, :cond_3

    iput-object v0, p0, LmN;->u:LfN;

    iput-object v3, p0, LmN;->t:LfN;

    :cond_3
    iget-object v0, p0, LmN;->i:Lbk;

    invoke-virtual {v0}, Lbk;->d()V

    iput-object v3, v0, Lbk;->c:Landroid/media/AudioTrack;

    iput-object v3, v0, Lbk;->f:Lak;

    const/16 v0, 0x18

    if-lt v4, v0, :cond_4

    iget-object v0, p0, LmN;->z:LiN;

    if-eqz v0, :cond_4

    invoke-virtual {v0}, LiN;->c()V

    iput-object v3, p0, LmN;->z:LiN;

    :cond_4
    iget-object v6, p0, LmN;->w:Landroid/media/AudioTrack;

    iget-object v10, p0, LmN;->h:Landroidx/media3/common/util/ConditionVariable;

    iget-object v7, p0, LmN;->s:LK71;

    invoke-virtual {v10}, Landroidx/media3/common/util/ConditionVariable;->close()Z

    new-instance v8, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v8, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sget-object v4, LmN;->m0:Ljava/lang/Object;

    monitor-enter v4

    :try_start_0
    sget-object v0, LmN;->n0:Ljava/util/concurrent/ExecutorService;

    if-nez v0, :cond_5

    const-string v0, "ExoPlayer:AudioTrackReleaseThread"

    invoke-static {v0}, Landroidx/media3/common/util/Util;->newSingleThreadExecutor(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, LmN;->n0:Ljava/util/concurrent/ExecutorService;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_5
    :goto_0
    sget v0, LmN;->o0:I

    add-int/lit8 v0, v0, 0x1

    sput v0, LmN;->o0:I

    sget-object v0, LmN;->n0:Ljava/util/concurrent/ExecutorService;

    new-instance v5, Lvg;

    const/4 v11, 0x4

    invoke-direct/range {v5 .. v11}, Lvg;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v0, v5}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    monitor-exit v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iput-object v3, p0, LmN;->w:Landroid/media/AudioTrack;

    goto :goto_2

    :goto_1
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_6
    :goto_2
    iget-object v0, p0, LmN;->o:Lrw;

    iput-object v3, v0, Lrw;->c:Ljava/lang/Object;

    iget-object v0, p0, LmN;->n:Lrw;

    iput-object v3, v0, Lrw;->c:Ljava/lang/Object;

    iput-wide v1, p0, LmN;->j0:J

    iput-wide v1, p0, LmN;->k0:J

    iget-object v0, p0, LmN;->l0:Landroid/os/Handler;

    if-eqz v0, :cond_7

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/os/Handler;

    invoke-virtual {v0, v3}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    :cond_7
    return-void
.end method

.method public final e(Landroidx/media3/common/Format;)LOj;
    .locals 5

    iget-boolean v0, p0, LmN;->g0:Z

    if-eqz v0, :cond_0

    sget-object p1, LOj;->d:LOj;

    return-object p1

    :cond_0
    iget-object v0, p0, LmN;->A:Landroidx/media3/common/AudioAttributes;

    iget-object v1, p0, LmN;->q:LdN;

    check-cast v1, LZM;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    sget v2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v2, v3, :cond_a

    iget v3, p1, Landroidx/media3/common/Format;->sampleRate:I

    const/4 v4, -0x1

    if-ne v3, v4, :cond_1

    goto/16 :goto_4

    :cond_1
    iget-object v3, v1, LZM;->a:Landroid/content/Context;

    iget-object v4, v1, LZM;->b:Ljava/lang/Boolean;

    if-eqz v4, :cond_2

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    goto :goto_2

    :cond_2
    if-eqz v3, :cond_5

    const-string v4, "audio"

    invoke-virtual {v3, v4}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/media/AudioManager;

    if-eqz v3, :cond_4

    const-string v4, "offloadVariableRateSupported"

    invoke-virtual {v3, v4}, Landroid/media/AudioManager;->getParameters(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_3

    const-string v4, "offloadVariableRateSupported=1"

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3

    const/4 v3, 0x1

    goto :goto_0

    :cond_3
    const/4 v3, 0x0

    :goto_0
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    iput-object v3, v1, LZM;->b:Ljava/lang/Boolean;

    goto :goto_1

    :cond_4
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v3, v1, LZM;->b:Ljava/lang/Boolean;

    goto :goto_1

    :cond_5
    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v3, v1, LZM;->b:Ljava/lang/Boolean;

    :goto_1
    iget-object v1, v1, LZM;->b:Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    :goto_2
    iget-object v3, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v4, p1, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    invoke-static {v3, v4}, Landroidx/media3/common/MimeTypes;->getEncoding(Ljava/lang/String;Ljava/lang/String;)I

    move-result v3

    if-eqz v3, :cond_9

    invoke-static {v3}, Landroidx/media3/common/util/Util;->getApiLevelThatAudioFormatIntroducedAudioEncoding(I)I

    move-result v4

    if-ge v2, v4, :cond_6

    goto :goto_3

    :cond_6
    iget v4, p1, Landroidx/media3/common/Format;->channelCount:I

    invoke-static {v4}, Landroidx/media3/common/util/Util;->getAudioTrackChannelConfig(I)I

    move-result v4

    if-nez v4, :cond_7

    sget-object p1, LOj;->d:LOj;

    return-object p1

    :cond_7
    :try_start_0
    iget p1, p1, Landroidx/media3/common/Format;->sampleRate:I

    invoke-static {p1, v4, v3}, Landroidx/media3/common/util/Util;->getAudioFormat(III)Landroid/media/AudioFormat;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    const/16 v3, 0x1f

    if-lt v2, v3, :cond_8

    invoke-virtual {v0}, Landroidx/media3/common/AudioAttributes;->getAudioAttributesV21()Landroidx/media3/common/AudioAttributes$AudioAttributesV21;

    move-result-object v0

    iget-object v0, v0, Landroidx/media3/common/AudioAttributes$AudioAttributesV21;->audioAttributes:Landroid/media/AudioAttributes;

    invoke-static {p1, v0, v1}, LYM;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)LOj;

    move-result-object p1

    return-object p1

    :cond_8
    invoke-virtual {v0}, Landroidx/media3/common/AudioAttributes;->getAudioAttributesV21()Landroidx/media3/common/AudioAttributes$AudioAttributesV21;

    move-result-object v0

    iget-object v0, v0, Landroidx/media3/common/AudioAttributes$AudioAttributesV21;->audioAttributes:Landroid/media/AudioAttributes;

    invoke-static {p1, v0, v1}, LXM;->a(Landroid/media/AudioFormat;Landroid/media/AudioAttributes;Z)LOj;

    move-result-object p1

    return-object p1

    :catch_0
    sget-object p1, LOj;->d:LOj;

    return-object p1

    :cond_9
    :goto_3
    sget-object p1, LOj;->d:LOj;

    return-object p1

    :cond_a
    :goto_4
    sget-object p1, LOj;->d:LOj;

    return-object p1
.end method

.method public final f(Landroidx/media3/common/Format;)I
    .locals 4

    invoke-virtual {p0}, LmN;->n()V

    const-string v0, "audio/raw"

    iget-object v1, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x2

    if-eqz v0, :cond_3

    iget v0, p1, Landroidx/media3/common/Format;->pcmEncoding:I

    invoke-static {v0}, Landroidx/media3/common/util/Util;->isEncodingLinearPcm(I)Z

    move-result v0

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Invalid PCM encoding: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p1, p1, Landroidx/media3/common/Format;->pcmEncoding:I

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DefaultAudioSink"

    invoke-static {v0, p1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    return v1

    :cond_0
    iget p1, p1, Landroidx/media3/common/Format;->pcmEncoding:I

    if-eq p1, v2, :cond_2

    iget-boolean v0, p0, LmN;->c:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x4

    if-ne p1, v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_0
    return v2

    :cond_3
    iget-object v0, p0, LmN;->x:LEj;

    iget-object v3, p0, LmN;->A:Landroidx/media3/common/AudioAttributes;

    invoke-virtual {v0, v3, p1}, LEj;->d(Landroidx/media3/common/AudioAttributes;Landroidx/media3/common/Format;)Landroid/util/Pair;

    move-result-object p1

    if-eqz p1, :cond_4

    return v2

    :cond_4
    return v1
.end method

.method public final g()J
    .locals 5

    iget-object v0, p0, LmN;->u:LfN;

    iget v1, v0, LfN;->c:I

    if-nez v1, :cond_0

    iget-wide v1, p0, LmN;->H:J

    iget v0, v0, LfN;->b:I

    int-to-long v3, v0

    div-long/2addr v1, v3

    return-wide v1

    :cond_0
    iget-wide v0, p0, LmN;->I:J

    return-wide v0
.end method

.method public final h()J
    .locals 5

    iget-object v0, p0, LmN;->u:LfN;

    iget v1, v0, LfN;->c:I

    if-nez v1, :cond_0

    iget-wide v1, p0, LmN;->J:J

    iget v0, v0, LfN;->d:I

    int-to-long v3, v0

    invoke-static {v1, v2, v3, v4}, Landroidx/media3/common/util/Util;->ceilDivide(JJ)J

    move-result-wide v0

    return-wide v0

    :cond_0
    iget-wide v0, p0, LmN;->K:J

    return-wide v0
.end method

.method public final i(Ljava/nio/ByteBuffer;IJ)Z
    .locals 27

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move/from16 v2, p2

    move-wide/from16 v3, p3

    iget-object v5, v1, LmN;->Q:Ljava/nio/ByteBuffer;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v5, :cond_1

    if-ne v0, v5, :cond_0

    goto :goto_0

    :cond_0
    move v5, v7

    goto :goto_1

    :cond_1
    :goto_0
    move v5, v6

    :goto_1
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget-object v5, v1, LmN;->t:LfN;

    const/4 v8, 0x3

    iget-object v9, v1, LmN;->i:Lbk;

    const/4 v10, 0x0

    if-eqz v5, :cond_7

    invoke-virtual {v1}, LmN;->c()Z

    move-result v5

    if-nez v5, :cond_2

    :goto_2
    move v14, v7

    goto/16 :goto_18

    :cond_2
    iget-object v5, v1, LmN;->t:LfN;

    iget-object v11, v1, LmN;->u:LfN;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v12, v11, LfN;->c:I

    iget v13, v5, LfN;->c:I

    if-ne v12, v13, :cond_4

    iget v12, v11, LfN;->g:I

    iget v13, v5, LfN;->g:I

    if-ne v12, v13, :cond_4

    iget v12, v11, LfN;->e:I

    iget v13, v5, LfN;->e:I

    if-ne v12, v13, :cond_4

    iget v12, v11, LfN;->f:I

    iget v13, v5, LfN;->f:I

    if-ne v12, v13, :cond_4

    iget v12, v11, LfN;->d:I

    iget v13, v5, LfN;->d:I

    if-ne v12, v13, :cond_4

    iget-boolean v12, v11, LfN;->j:Z

    iget-boolean v13, v5, LfN;->j:Z

    if-ne v12, v13, :cond_4

    iget-boolean v11, v11, LfN;->k:Z

    iget-boolean v5, v5, LfN;->k:Z

    if-ne v11, v5, :cond_4

    iget-object v5, v1, LmN;->t:LfN;

    iput-object v5, v1, LmN;->u:LfN;

    iput-object v10, v1, LmN;->t:LfN;

    iget-object v5, v1, LmN;->w:Landroid/media/AudioTrack;

    if-eqz v5, :cond_6

    invoke-static {v5}, LmN;->m(Landroid/media/AudioTrack;)Z

    move-result v5

    if-eqz v5, :cond_6

    iget-object v5, v1, LmN;->u:LfN;

    iget-boolean v5, v5, LfN;->k:Z

    if-eqz v5, :cond_6

    iget-object v5, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v5}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v5

    if-ne v5, v8, :cond_3

    iget-object v5, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v5}, LxD;->n(Landroid/media/AudioTrack;)V

    iput-boolean v6, v9, Lbk;->H:Z

    iget-object v5, v9, Lbk;->f:Lak;

    if-eqz v5, :cond_3

    iget-object v5, v5, Lak;->a:LZj;

    if-eqz v5, :cond_3

    iput-boolean v6, v5, LZj;->f:Z

    :cond_3
    iget-object v5, v1, LmN;->w:Landroid/media/AudioTrack;

    iget-object v11, v1, LmN;->u:LfN;

    iget-object v11, v11, LfN;->a:Landroidx/media3/common/Format;

    iget v12, v11, Landroidx/media3/common/Format;->encoderDelay:I

    iget v11, v11, Landroidx/media3/common/Format;->encoderPadding:I

    invoke-static {v5, v12, v11}, LxD;->o(Landroid/media/AudioTrack;II)V

    iput-boolean v6, v1, LmN;->h0:Z

    goto :goto_3

    :cond_4
    invoke-virtual {v1}, LmN;->p()V

    invoke-virtual {v1}, LmN;->j()Z

    move-result v5

    if-eqz v5, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {v1}, LmN;->d()V

    :cond_6
    :goto_3
    invoke-virtual {v1, v3, v4}, LmN;->a(J)V

    :cond_7
    invoke-virtual {v1}, LmN;->l()Z

    move-result v5

    iget-object v11, v1, LmN;->n:Lrw;

    if-nez v5, :cond_9

    :try_start_0
    invoke-virtual {v1}, LmN;->k()Z

    move-result v5
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_0 .. :try_end_0} :catch_0

    if-nez v5, :cond_9

    goto/16 :goto_2

    :catch_0
    move-exception v0

    iget-boolean v2, v0, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->b:Z

    if-nez v2, :cond_8

    invoke-virtual {v11, v0}, Lrw;->l(Ljava/lang/Exception;)V

    return v7

    :cond_8
    throw v0

    :cond_9
    iput-object v10, v11, Lrw;->c:Ljava/lang/Object;

    iget-boolean v5, v1, LmN;->N:Z

    const-wide/16 v11, 0x0

    if-eqz v5, :cond_b

    invoke-static {v11, v12, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v13

    iput-wide v13, v1, LmN;->O:J

    iput-boolean v7, v1, LmN;->M:Z

    iput-boolean v7, v1, LmN;->N:Z

    invoke-virtual {v1}, LmN;->t()Z

    move-result v5

    if-eqz v5, :cond_a

    invoke-virtual {v1}, LmN;->s()V

    :cond_a
    invoke-virtual {v1, v3, v4}, LmN;->a(J)V

    iget-boolean v5, v1, LmN;->Y:Z

    if-eqz v5, :cond_b

    invoke-virtual {v1}, LmN;->o()V

    :cond_b
    invoke-virtual {v1}, LmN;->h()J

    move-result-wide v13

    iget-object v5, v9, Lbk;->c:Landroid/media/AudioTrack;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/media/AudioTrack;

    invoke-virtual {v5}, Landroid/media/AudioTrack;->getPlayState()I

    move-result v5

    iget-boolean v15, v9, Lbk;->h:Z

    move-wide/from16 v16, v11

    const/4 v11, 0x2

    if-eqz v15, :cond_d

    if-ne v5, v11, :cond_c

    iput-boolean v7, v9, Lbk;->p:Z

    return v7

    :cond_c
    if-ne v5, v6, :cond_d

    invoke-virtual {v9}, Lbk;->b()J

    move-result-wide v18

    cmp-long v12, v18, v16

    if-nez v12, :cond_d

    goto/16 :goto_2

    :cond_d
    iget-boolean v12, v9, Lbk;->p:Z

    invoke-virtual {v9, v13, v14}, Lbk;->c(J)Z

    move-result v13

    iput-boolean v13, v9, Lbk;->p:Z

    if-eqz v12, :cond_e

    if-nez v13, :cond_e

    if-eq v5, v6, :cond_e

    iget-object v5, v9, Lbk;->a:LjN;

    iget v12, v9, Lbk;->e:I

    iget-wide v13, v9, Lbk;->i:J

    invoke-static {v13, v14}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v21

    iget-object v5, v5, LjN;->a:LmN;

    iget-object v13, v5, LmN;->s:LK71;

    if-eqz v13, :cond_e

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v13

    iget-wide v10, v5, LmN;->f0:J

    sub-long v23, v13, v10

    iget-object v5, v5, LmN;->s:LK71;

    iget-object v5, v5, LK71;->b:Ljava/lang/Object;

    check-cast v5, LLX0;

    iget-object v5, v5, LLX0;->F0:LbA2;

    iget-object v10, v5, LbA2;->a:Ljava/lang/Object;

    check-cast v10, Landroid/os/Handler;

    if-eqz v10, :cond_e

    new-instance v18, LUj;

    const/16 v25, 0x0

    move-object/from16 v19, v5

    move/from16 v20, v12

    invoke-direct/range {v18 .. v25}, LUj;-><init>(Ljava/lang/Object;IJJI)V

    move-object/from16 v5, v18

    invoke-virtual {v10, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_e
    iget-object v5, v1, LmN;->Q:Ljava/nio/ByteBuffer;

    if-nez v5, :cond_36

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->order()Ljava/nio/ByteOrder;

    move-result-object v5

    sget-object v10, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    if-ne v5, v10, :cond_f

    move v5, v6

    goto :goto_4

    :cond_f
    move v5, v7

    :goto_4
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    move-result v5

    if-nez v5, :cond_10

    goto/16 :goto_16

    :cond_10
    iget-object v5, v1, LmN;->u:LfN;

    iget v10, v5, LfN;->c:I

    if-eqz v10, :cond_2d

    iget v10, v1, LmN;->L:I

    if-nez v10, :cond_2d

    iget v5, v5, LfN;->g:I

    const/16 v10, 0x14

    const/4 v11, 0x5

    if-eq v5, v10, :cond_28

    const/16 v10, 0x1e

    const/4 v12, -0x2

    const/4 v14, -0x1

    if-eq v5, v10, :cond_22

    const/16 v10, 0xa

    packed-switch v5, :pswitch_data_0

    const/16 v13, 0x10

    packed-switch v5, :pswitch_data_1

    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v2, "Unexpected audio encoding: "

    invoke-static {v5, v2}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :pswitch_0
    new-array v5, v13, [B

    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v8

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    new-instance v8, Landroidx/media3/common/util/ParsableBitArray;

    invoke-direct {v8, v5}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    invoke-static {v8}, Lx2;->b(Landroidx/media3/common/util/ParsableBitArray;)Lw2;

    move-result-object v5

    iget v13, v5, Lw2;->c:I

    goto/16 :goto_15

    :cond_11
    :goto_5
    :pswitch_1
    const/16 v13, 0x400

    goto/16 :goto_15

    :pswitch_2
    const/16 v13, 0x200

    goto/16 :goto_15

    :pswitch_3
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v5

    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    move-result v8

    sub-int/2addr v8, v10

    move v10, v5

    :goto_6
    if-gt v10, v8, :cond_13

    add-int/lit8 v11, v10, 0x4

    invoke-static {v0, v11}, Landroidx/media3/common/util/Util;->getBigEndianInt(Ljava/nio/ByteBuffer;I)I

    move-result v11

    and-int/2addr v11, v12

    move/from16 v19, v13

    const v13, -0x78d9046

    if-ne v11, v13, :cond_12

    sub-int/2addr v10, v5

    goto :goto_7

    :cond_12
    add-int/lit8 v10, v10, 0x1

    move/from16 v13, v19

    goto :goto_6

    :cond_13
    move/from16 v19, v13

    move v10, v14

    :goto_7
    if-ne v10, v14, :cond_14

    move v13, v7

    goto/16 :goto_15

    :cond_14
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v5

    add-int/2addr v5, v10

    add-int/lit8 v5, v5, 0x7

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    and-int/lit16 v5, v5, 0xff

    const/16 v8, 0xbb

    if-ne v5, v8, :cond_15

    move v5, v6

    goto :goto_8

    :cond_15
    move v5, v7

    :goto_8
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v8

    add-int/2addr v8, v10

    if-eqz v5, :cond_16

    const/16 v5, 0x9

    goto :goto_9

    :cond_16
    const/16 v5, 0x8

    :goto_9
    add-int/2addr v8, v5

    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    shr-int/lit8 v5, v5, 0x4

    and-int/lit8 v5, v5, 0x7

    const/16 v8, 0x28

    shl-int v5, v8, v5

    mul-int/lit8 v13, v5, 0x10

    goto/16 :goto_15

    :pswitch_4
    const/16 v13, 0x800

    goto/16 :goto_15

    :pswitch_5
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v5

    invoke-static {v0, v5}, Landroidx/media3/common/util/Util;->getBigEndianInt(Ljava/nio/ByteBuffer;I)I

    move-result v5

    const/high16 v11, -0x200000

    and-int v12, v5, v11

    if-ne v12, v11, :cond_17

    ushr-int/lit8 v11, v5, 0x13

    and-int/2addr v11, v8

    if-ne v11, v6, :cond_18

    :cond_17
    :goto_a
    move v13, v14

    goto :goto_c

    :cond_18
    ushr-int/lit8 v12, v5, 0x11

    and-int/2addr v12, v8

    if-nez v12, :cond_19

    goto :goto_a

    :cond_19
    ushr-int/lit8 v13, v5, 0xc

    const/16 v15, 0xf

    and-int/2addr v13, v15

    ushr-int/2addr v5, v10

    and-int/2addr v5, v8

    if-eqz v13, :cond_17

    if-eq v13, v15, :cond_17

    if-ne v5, v8, :cond_1a

    goto :goto_a

    :cond_1a
    const/16 v5, 0x480

    if-eq v12, v6, :cond_1c

    const/4 v10, 0x2

    if-eq v12, v10, :cond_1e

    if-ne v12, v8, :cond_1b

    const/16 v5, 0x180

    goto :goto_b

    :cond_1b
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :cond_1c
    if-ne v11, v8, :cond_1d

    goto :goto_b

    :cond_1d
    const/16 v5, 0x240

    :cond_1e
    :goto_b
    move v13, v5

    :goto_c
    if-eq v13, v14, :cond_1f

    goto/16 :goto_15

    :cond_1f
    new-instance v0, Ljava/lang/IllegalArgumentException;

    invoke-direct {v0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v0

    :pswitch_6
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v5

    add-int/2addr v5, v11

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    and-int/lit16 v5, v5, 0xf8

    shr-int/2addr v5, v8

    if-le v5, v10, :cond_21

    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v5

    add-int/lit8 v5, v5, 0x4

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    and-int/lit16 v5, v5, 0xc0

    shr-int/lit8 v5, v5, 0x6

    if-ne v5, v8, :cond_20

    goto :goto_d

    :cond_20
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v5

    add-int/lit8 v5, v5, 0x4

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    and-int/lit8 v5, v5, 0x30

    shr-int/lit8 v8, v5, 0x4

    :goto_d
    sget-object v5, Lt2;->a:[I

    aget v5, v5, v8

    mul-int/lit16 v13, v5, 0x100

    goto/16 :goto_15

    :cond_21
    const/16 v13, 0x600

    goto/16 :goto_15

    :cond_22
    :pswitch_7
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v5

    const v8, -0xde4bec0

    if-eq v5, v8, :cond_11

    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v5

    const v8, -0x17bd3b8f

    if-ne v5, v8, :cond_23

    goto/16 :goto_5

    :cond_23
    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->getInt(I)I

    move-result v5

    const v8, 0x25205864

    if-ne v5, v8, :cond_24

    const/16 v13, 0x1000

    goto/16 :goto_15

    :cond_24
    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v5

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v8

    if-eq v8, v12, :cond_27

    if-eq v8, v14, :cond_26

    const/16 v10, 0x1f

    if-eq v8, v10, :cond_25

    add-int/lit8 v8, v5, 0x4

    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v8

    and-int/2addr v8, v6

    shl-int/lit8 v8, v8, 0x6

    add-int/2addr v5, v11

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    and-int/lit16 v5, v5, 0xfc

    const/16 v26, 0x2

    :goto_e
    shr-int/lit8 v5, v5, 0x2

    or-int/2addr v5, v8

    goto :goto_10

    :cond_25
    const/16 v26, 0x2

    add-int/lit8 v8, v5, 0x5

    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v8

    and-int/lit8 v8, v8, 0x7

    shl-int/lit8 v8, v8, 0x4

    add-int/lit8 v5, v5, 0x6

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    :goto_f
    and-int/lit8 v5, v5, 0x3c

    goto :goto_e

    :cond_26
    const/16 v26, 0x2

    add-int/lit8 v8, v5, 0x4

    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v8

    and-int/lit8 v8, v8, 0x7

    shl-int/lit8 v8, v8, 0x4

    add-int/lit8 v5, v5, 0x7

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    goto :goto_f

    :cond_27
    const/16 v26, 0x2

    add-int/lit8 v8, v5, 0x5

    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v8

    and-int/2addr v8, v6

    shl-int/lit8 v8, v8, 0x6

    add-int/lit8 v5, v5, 0x4

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    and-int/lit16 v5, v5, 0xfc

    goto :goto_e

    :goto_10
    add-int/2addr v5, v6

    mul-int/lit8 v13, v5, 0x20

    goto :goto_15

    :cond_28
    const/16 v26, 0x2

    invoke-virtual {v0, v11}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    and-int/lit8 v5, v5, 0x2

    if-nez v5, :cond_29

    move v11, v7

    goto :goto_13

    :cond_29
    const/16 v5, 0x1a

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    const/16 v8, 0x1c

    move v10, v7

    move v11, v8

    :goto_11
    if-ge v10, v5, :cond_2a

    add-int/lit8 v12, v10, 0x1b

    invoke-virtual {v0, v12}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v12

    add-int/2addr v11, v12

    add-int/lit8 v10, v10, 0x1

    goto :goto_11

    :cond_2a
    add-int/lit8 v5, v11, 0x1a

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    move v10, v7

    :goto_12
    if-ge v10, v5, :cond_2b

    add-int/lit8 v12, v11, 0x1b

    add-int/2addr v12, v10

    invoke-virtual {v0, v12}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v12

    add-int/2addr v8, v12

    add-int/lit8 v10, v10, 0x1

    goto :goto_12

    :cond_2b
    add-int/2addr v11, v8

    :goto_13
    add-int/lit8 v5, v11, 0x1a

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    add-int/lit8 v5, v5, 0x1b

    add-int/2addr v5, v11

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v8

    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    move-result v10

    sub-int/2addr v10, v5

    if-le v10, v6, :cond_2c

    add-int/2addr v5, v6

    invoke-virtual {v0, v5}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v5

    goto :goto_14

    :cond_2c
    move v5, v7

    :goto_14
    invoke-static {v8, v5}, LpY0;->s(BB)J

    move-result-wide v10

    const-wide/32 v12, 0xbb80

    mul-long/2addr v10, v12

    const-wide/32 v12, 0xf4240

    div-long/2addr v10, v12

    long-to-int v13, v10

    :goto_15
    iput v13, v1, LmN;->L:I

    if-nez v13, :cond_2d

    :goto_16
    return v6

    :cond_2d
    iget-object v5, v1, LmN;->B:LgN;

    if-eqz v5, :cond_2f

    invoke-virtual {v1}, LmN;->c()Z

    move-result v5

    if-nez v5, :cond_2e

    goto/16 :goto_2

    :cond_2e
    invoke-virtual {v1, v3, v4}, LmN;->a(J)V

    const/4 v15, 0x0

    iput-object v15, v1, LmN;->B:LgN;

    :cond_2f
    iget-wide v10, v1, LmN;->O:J

    iget-object v5, v1, LmN;->u:LfN;

    invoke-virtual {v1}, LmN;->g()J

    move-result-wide v12

    iget-object v8, v1, LmN;->e:LTe2;

    iget-wide v7, v8, LTe2;->g:J

    sub-long/2addr v12, v7

    iget-object v5, v5, LfN;->a:Landroidx/media3/common/Format;

    iget v5, v5, Landroidx/media3/common/Format;->sampleRate:I

    invoke-static {v12, v13, v5}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v7

    add-long/2addr v7, v10

    iget-boolean v5, v1, LmN;->M:Z

    if-nez v5, :cond_31

    sub-long v10, v7, v3

    invoke-static {v10, v11}, Ljava/lang/Math;->abs(J)J

    move-result-wide v10

    const-wide/32 v12, 0x30d40

    cmp-long v5, v10, v12

    if-lez v5, :cond_31

    iget-object v5, v1, LmN;->s:LK71;

    if-eqz v5, :cond_30

    new-instance v10, Landroidx/media3/exoplayer/audio/AudioSink$UnexpectedDiscontinuityException;

    const-string v11, "Unexpected audio track timestamp discontinuity: expected "

    const-string v12, ", got "

    invoke-static {v7, v8, v11, v12}, LMm1;->v(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    invoke-virtual {v11, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    invoke-direct {v10, v11}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v10}, LK71;->t(Ljava/lang/Exception;)V

    :cond_30
    iput-boolean v6, v1, LmN;->M:Z

    :cond_31
    iget-boolean v5, v1, LmN;->M:Z

    if-eqz v5, :cond_34

    invoke-virtual {v1}, LmN;->c()Z

    move-result v5

    if-nez v5, :cond_33

    :cond_32
    const/4 v14, 0x0

    goto/16 :goto_18

    :cond_33
    sub-long v7, v3, v7

    iget-wide v10, v1, LmN;->O:J

    add-long/2addr v10, v7

    iput-wide v10, v1, LmN;->O:J

    const/4 v14, 0x0

    iput-boolean v14, v1, LmN;->M:Z

    invoke-virtual {v1, v3, v4}, LmN;->a(J)V

    iget-object v5, v1, LmN;->s:LK71;

    if-eqz v5, :cond_34

    cmp-long v7, v7, v16

    if-eqz v7, :cond_34

    iget-object v5, v5, LK71;->b:Ljava/lang/Object;

    check-cast v5, LLX0;

    iput-boolean v6, v5, LLX0;->N0:Z

    :cond_34
    iget-object v5, v1, LmN;->u:LfN;

    iget v5, v5, LfN;->c:I

    if-nez v5, :cond_35

    iget-wide v7, v1, LmN;->H:J

    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    move-result v5

    int-to-long v10, v5

    add-long/2addr v7, v10

    iput-wide v7, v1, LmN;->H:J

    goto :goto_17

    :cond_35
    iget-wide v7, v1, LmN;->I:J

    iget v5, v1, LmN;->L:I

    int-to-long v10, v5

    int-to-long v12, v2

    mul-long/2addr v10, v12

    add-long/2addr v10, v7

    iput-wide v10, v1, LmN;->I:J

    :goto_17
    iput-object v0, v1, LmN;->Q:Ljava/nio/ByteBuffer;

    iput v2, v1, LmN;->R:I

    :cond_36
    invoke-virtual {v1, v3, v4}, LmN;->q(J)V

    iget-object v0, v1, LmN;->Q:Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    move-result v0

    if-nez v0, :cond_37

    const/4 v15, 0x0

    iput-object v15, v1, LmN;->Q:Ljava/nio/ByteBuffer;

    const/4 v14, 0x0

    iput v14, v1, LmN;->R:I

    return v6

    :cond_37
    invoke-virtual {v1}, LmN;->h()J

    move-result-wide v2

    iget-wide v4, v9, Lbk;->z:J

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v4, v7

    if-eqz v0, :cond_32

    cmp-long v0, v2, v16

    if-lez v0, :cond_32

    iget-object v0, v9, Lbk;->J:Landroidx/media3/common/util/Clock;

    invoke-interface {v0}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v2

    iget-wide v4, v9, Lbk;->z:J

    sub-long/2addr v2, v4

    const-wide/16 v4, 0xc8

    cmp-long v0, v2, v4

    if-ltz v0, :cond_32

    const-string v0, "DefaultAudioSink"

    const-string v2, "Resetting stalled audio track"

    invoke-static {v0, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v1}, LmN;->d()V

    return v6

    :goto_18
    return v14

    nop

    :pswitch_data_0
    .packed-switch 0x5
        :pswitch_6
        :pswitch_6
        :pswitch_7
        :pswitch_7
        :pswitch_5
        :pswitch_1
        :pswitch_4
        :pswitch_4
    .end packed-switch

    :pswitch_data_1
    .packed-switch 0xe
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
        :pswitch_6
    .end packed-switch
.end method

.method public final j()Z
    .locals 3

    invoke-virtual {p0}, LmN;->l()Z

    move-result v0

    if-eqz v0, :cond_1

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    iget-object v0, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v0}, LxD;->x(Landroid/media/AudioTrack;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LmN;->X:Z

    if-nez v0, :cond_1

    :cond_0
    iget-object v0, p0, LmN;->i:Lbk;

    invoke-virtual {p0}, LmN;->h()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lbk;->c(J)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final k()Z
    .locals 20

    move-object/from16 v1, p0

    iget-object v0, v1, LmN;->h:Landroidx/media3/common/util/ConditionVariable;

    invoke-virtual {v0}, Landroidx/media3/common/util/ConditionVariable;->isOpen()Z

    move-result v0

    const/4 v2, 0x0

    if-nez v0, :cond_0

    return v2

    :cond_0
    const/4 v3, 0x1

    :try_start_0
    iget-object v0, v1, LmN;->u:LfN;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LfN;
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_0 .. :try_end_0} :catch_1

    :try_start_1
    iget-object v4, v1, LmN;->A:Landroidx/media3/common/AudioAttributes;

    iget v5, v1, LmN;->a0:I

    invoke-virtual {v0, v4, v5}, LfN;->a(Landroidx/media3/common/AudioAttributes;I)Landroid/media/AudioTrack;

    move-result-object v0
    :try_end_1
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    :try_start_2
    iget-object v4, v1, LmN;->s:LK71;

    if-eqz v4, :cond_1

    invoke-virtual {v4, v0}, LK71;->t(Ljava/lang/Exception;)V

    :cond_1
    throw v0
    :try_end_2
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_2 .. :try_end_2} :catch_1

    :goto_0
    move-object v4, v0

    goto :goto_1

    :catch_1
    move-exception v0

    goto :goto_0

    :goto_1
    iget-object v0, v1, LmN;->u:LfN;

    iget v5, v0, LfN;->h:I

    const v6, 0xf4240

    if-le v5, v6, :cond_10

    new-instance v7, LfN;

    iget-object v8, v0, LfN;->a:Landroidx/media3/common/Format;

    iget v9, v0, LfN;->b:I

    iget v10, v0, LfN;->c:I

    iget v11, v0, LfN;->d:I

    iget v12, v0, LfN;->e:I

    iget v13, v0, LfN;->f:I

    iget v14, v0, LfN;->g:I

    iget-object v5, v0, LfN;->i:Landroidx/media3/common/audio/AudioProcessingPipeline;

    iget-boolean v6, v0, LfN;->j:Z

    iget-boolean v15, v0, LfN;->k:Z

    iget-boolean v0, v0, LfN;->l:Z

    move/from16 v18, v15

    const v15, 0xf4240

    move/from16 v19, v0

    move-object/from16 v16, v5

    move/from16 v17, v6

    invoke-direct/range {v7 .. v19}, LfN;-><init>(Landroidx/media3/common/Format;IIIIIIILandroidx/media3/common/audio/AudioProcessingPipeline;ZZZ)V

    :try_start_3
    iget-object v0, v1, LmN;->A:Landroidx/media3/common/AudioAttributes;

    iget v5, v1, LmN;->a0:I

    invoke-virtual {v7, v0, v5}, LfN;->a(Landroidx/media3/common/AudioAttributes;I)Landroid/media/AudioTrack;

    move-result-object v0
    :try_end_3
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_3 .. :try_end_3} :catch_3

    :try_start_4
    iput-object v7, v1, LmN;->u:LfN;
    :try_end_4
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_4 .. :try_end_4} :catch_2

    :goto_2
    iput-object v0, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v0}, LmN;->m(Landroid/media/AudioTrack;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, v1, LmN;->w:Landroid/media/AudioTrack;

    iget-object v4, v1, LmN;->m:LlN;

    if-nez v4, :cond_2

    new-instance v4, LlN;

    invoke-direct {v4, v1}, LlN;-><init>(LmN;)V

    iput-object v4, v1, LmN;->m:LlN;

    :cond_2
    iget-object v4, v1, LmN;->m:LlN;

    invoke-virtual {v4, v0}, LlN;->a(Landroid/media/AudioTrack;)V

    iget-object v0, v1, LmN;->u:LfN;

    iget-boolean v4, v0, LfN;->k:Z

    if-eqz v4, :cond_3

    iget-object v4, v1, LmN;->w:Landroid/media/AudioTrack;

    iget-object v0, v0, LfN;->a:Landroidx/media3/common/Format;

    iget v5, v0, Landroidx/media3/common/Format;->encoderDelay:I

    iget v0, v0, Landroidx/media3/common/Format;->encoderPadding:I

    invoke-static {v4, v5, v0}, LxD;->o(Landroid/media/AudioTrack;II)V

    :cond_3
    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v4, 0x1f

    if-lt v0, v4, :cond_4

    iget-object v4, v1, LmN;->r:Lup1;

    if-eqz v4, :cond_4

    iget-object v5, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v5, v4}, LcN;->a(Landroid/media/AudioTrack;Lup1;)V

    :cond_4
    iget-object v4, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v4}, Landroid/media/AudioTrack;->getAudioSessionId()I

    move-result v4

    iput v4, v1, LmN;->a0:I

    iget-object v4, v1, LmN;->w:Landroid/media/AudioTrack;

    iget-object v5, v1, LmN;->u:LfN;

    iget v6, v5, LfN;->c:I

    const/4 v7, 0x2

    if-ne v6, v7, :cond_5

    move v6, v3

    goto :goto_3

    :cond_5
    move v6, v2

    :goto_3
    iget v7, v5, LfN;->g:I

    iget v8, v5, LfN;->d:I

    iget v5, v5, LfN;->h:I

    iget-object v9, v1, LmN;->i:Lbk;

    iput-object v4, v9, Lbk;->c:Landroid/media/AudioTrack;

    iput v8, v9, Lbk;->d:I

    iput v5, v9, Lbk;->e:I

    new-instance v10, Lak;

    invoke-direct {v10, v4}, Lak;-><init>(Landroid/media/AudioTrack;)V

    iput-object v10, v9, Lbk;->f:Lak;

    invoke-virtual {v4}, Landroid/media/AudioTrack;->getSampleRate()I

    move-result v4

    iput v4, v9, Lbk;->g:I

    const/16 v4, 0x17

    if-eqz v6, :cond_7

    if-ge v0, v4, :cond_7

    const/4 v6, 0x5

    if-eq v7, v6, :cond_6

    const/4 v6, 0x6

    if-ne v7, v6, :cond_7

    :cond_6
    move v6, v3

    goto :goto_4

    :cond_7
    move v6, v2

    :goto_4
    iput-boolean v6, v9, Lbk;->h:Z

    invoke-static {v7}, Landroidx/media3/common/util/Util;->isEncodingLinearPcm(I)Z

    move-result v6

    iput-boolean v6, v9, Lbk;->q:Z

    const-wide v10, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v6, :cond_8

    div-int/2addr v5, v8

    int-to-long v5, v5

    iget v7, v9, Lbk;->g:I

    invoke-static {v5, v6, v7}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v5

    goto :goto_5

    :cond_8
    move-wide v5, v10

    :goto_5
    iput-wide v5, v9, Lbk;->i:J

    const-wide/16 v5, 0x0

    iput-wide v5, v9, Lbk;->t:J

    iput-wide v5, v9, Lbk;->u:J

    iput-boolean v2, v9, Lbk;->H:Z

    iput-wide v5, v9, Lbk;->I:J

    iput-wide v5, v9, Lbk;->v:J

    iput-boolean v2, v9, Lbk;->p:Z

    iput-wide v10, v9, Lbk;->y:J

    iput-wide v10, v9, Lbk;->z:J

    iput-wide v5, v9, Lbk;->r:J

    iput-wide v5, v9, Lbk;->o:J

    const/high16 v2, 0x3f800000    # 1.0f

    iput v2, v9, Lbk;->j:F

    invoke-virtual {v1}, LmN;->l()Z

    move-result v2

    if-nez v2, :cond_9

    goto :goto_6

    :cond_9
    const/16 v2, 0x15

    if-lt v0, v2, :cond_a

    iget-object v2, v1, LmN;->w:Landroid/media/AudioTrack;

    iget v5, v1, LmN;->P:F

    invoke-virtual {v2, v5}, Landroid/media/AudioTrack;->setVolume(F)I

    goto :goto_6

    :cond_a
    iget-object v2, v1, LmN;->w:Landroid/media/AudioTrack;

    iget v5, v1, LmN;->P:F

    invoke-virtual {v2, v5, v5}, Landroid/media/AudioTrack;->setStereoVolume(FF)I

    :goto_6
    iget-object v2, v1, LmN;->b0:Landroidx/media3/common/AuxEffectInfo;

    iget v2, v2, Landroidx/media3/common/AuxEffectInfo;->effectId:I

    if-eqz v2, :cond_b

    iget-object v5, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v5, v2}, Landroid/media/AudioTrack;->attachAuxEffect(I)I

    iget-object v2, v1, LmN;->w:Landroid/media/AudioTrack;

    iget-object v5, v1, LmN;->b0:Landroidx/media3/common/AuxEffectInfo;

    iget v5, v5, Landroidx/media3/common/AuxEffectInfo;->sendLevel:F

    invoke-virtual {v2, v5}, Landroid/media/AudioTrack;->setAuxEffectSendLevel(F)I

    :cond_b
    iget-object v2, v1, LmN;->c0:LJj;

    if-eqz v2, :cond_c

    if-lt v0, v4, :cond_c

    iget-object v4, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v4, v2}, LbN;->a(Landroid/media/AudioTrack;LJj;)V

    iget-object v2, v1, LmN;->y:LIj;

    if-eqz v2, :cond_c

    iget-object v4, v1, LmN;->c0:LJj;

    iget-object v4, v4, LJj;->a:Landroid/media/AudioDeviceInfo;

    invoke-virtual {v2, v4}, LIj;->b(Landroid/media/AudioDeviceInfo;)V

    :cond_c
    const/16 v2, 0x18

    if-lt v0, v2, :cond_d

    iget-object v0, v1, LmN;->y:LIj;

    if-eqz v0, :cond_d

    new-instance v2, LiN;

    iget-object v4, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-direct {v2, v4, v0}, LiN;-><init>(Landroid/media/AudioTrack;LIj;)V

    iput-object v2, v1, LmN;->z:LiN;

    :cond_d
    iput-boolean v3, v1, LmN;->N:Z

    iget-object v0, v1, LmN;->s:LK71;

    if-eqz v0, :cond_e

    iget-object v2, v1, LmN;->u:LfN;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v2, LWj;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iget-object v0, v0, LK71;->b:Ljava/lang/Object;

    check-cast v0, LLX0;

    iget-object v0, v0, LLX0;->F0:LbA2;

    iget-object v4, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v4, Landroid/os/Handler;

    if-eqz v4, :cond_e

    new-instance v5, LQj;

    const/4 v6, 0x0

    invoke-direct {v5, v0, v2, v6}, LQj;-><init>(LbA2;LWj;I)V

    invoke-virtual {v4, v5}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_e
    return v3

    :catch_2
    move-exception v0

    goto :goto_7

    :catch_3
    move-exception v0

    :try_start_5
    iget-object v2, v1, LmN;->s:LK71;

    if-eqz v2, :cond_f

    invoke-virtual {v2, v0}, LK71;->t(Ljava/lang/Exception;)V

    :cond_f
    throw v0
    :try_end_5
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_5 .. :try_end_5} :catch_2

    :goto_7
    invoke-virtual {v4, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_10
    iget-object v0, v1, LmN;->u:LfN;

    iget v0, v0, LfN;->c:I

    if-ne v0, v3, :cond_11

    iput-boolean v3, v1, LmN;->g0:Z

    :cond_11
    throw v4
.end method

.method public final l()Z
    .locals 1

    iget-object v0, p0, LmN;->w:Landroid/media/AudioTrack;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final n()V
    .locals 8

    iget-object v0, p0, LmN;->y:LIj;

    if-nez v0, :cond_4

    iget-object v0, p0, LmN;->a:Landroid/content/Context;

    if-eqz v0, :cond_4

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v1

    iput-object v1, p0, LmN;->i0:Landroid/os/Looper;

    new-instance v1, LIj;

    new-instance v2, LaN;

    invoke-direct {v2, p0}, LaN;-><init>(LmN;)V

    iget-object v3, p0, LmN;->A:Landroidx/media3/common/AudioAttributes;

    iget-object v4, p0, LmN;->c0:LJj;

    invoke-direct {v1, v0, v2, v3, v4}, LIj;-><init>(Landroid/content/Context;LaN;Landroidx/media3/common/AudioAttributes;LJj;)V

    iput-object v1, p0, LmN;->y:LIj;

    iget-object v0, v1, LIj;->f:Ljava/lang/Object;

    check-cast v0, Llf;

    iget-object v2, v1, LIj;->d:Ljava/lang/Object;

    check-cast v2, Landroid/os/Handler;

    iget-object v3, v1, LIj;->b:Ljava/lang/Object;

    check-cast v3, Landroid/content/Context;

    iget-boolean v4, v1, LIj;->a:Z

    if-eqz v4, :cond_0

    iget-object v0, v1, LIj;->h:Ljava/lang/Object;

    check-cast v0, LEj;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LEj;

    goto :goto_0

    :cond_0
    const/4 v4, 0x1

    iput-boolean v4, v1, LIj;->a:Z

    iget-object v4, v1, LIj;->g:Ljava/lang/Object;

    check-cast v4, LHj;

    if-eqz v4, :cond_1

    iget-object v5, v4, LHj;->a:Landroid/content/ContentResolver;

    iget-object v6, v4, LHj;->b:Landroid/net/Uri;

    const/4 v7, 0x0

    invoke-virtual {v5, v6, v7, v4}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    :cond_1
    sget v4, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v5, 0x17

    if-lt v4, v5, :cond_2

    iget-object v4, v1, LIj;->e:Ljava/lang/Object;

    check-cast v4, LGj;

    if-eqz v4, :cond_2

    invoke-static {v3, v4, v2}, LFj;->a(Landroid/content/Context;Landroid/media/AudioDeviceCallback;Landroid/os/Handler;)V

    :cond_2
    const/4 v4, 0x0

    if-eqz v0, :cond_3

    new-instance v5, Landroid/content/IntentFilter;

    const-string v6, "android.media.action.HDMI_AUDIO_PLUG"

    invoke-direct {v5, v6}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v0, v5, v4, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;Ljava/lang/String;Landroid/os/Handler;)Landroid/content/Intent;

    move-result-object v4

    :cond_3
    iget-object v0, v1, LIj;->j:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/AudioAttributes;

    iget-object v2, v1, LIj;->i:Ljava/lang/Object;

    check-cast v2, LJj;

    invoke-static {v3, v4, v0, v2}, LEj;->b(Landroid/content/Context;Landroid/content/Intent;Landroidx/media3/common/AudioAttributes;LJj;)LEj;

    move-result-object v0

    iput-object v0, v1, LIj;->h:Ljava/lang/Object;

    :goto_0
    iput-object v0, p0, LmN;->x:LEj;

    :cond_4
    return-void
.end method

.method public final o()V
    .locals 5

    const/4 v0, 0x1

    iput-boolean v0, p0, LmN;->Y:Z

    invoke-virtual {p0}, LmN;->l()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LmN;->i:Lbk;

    iget-wide v1, v0, Lbk;->y:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v1, v1, v3

    if-eqz v1, :cond_0

    iget-object v1, v0, Lbk;->J:Landroidx/media3/common/util/Clock;

    invoke-interface {v1}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v1

    invoke-static {v1, v2}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v1

    iput-wide v1, v0, Lbk;->y:J

    :cond_0
    iget-object v0, v0, Lbk;->f:Lak;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lak;

    invoke-virtual {v0}, Lak;->a()V

    iget-object v0, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->play()V

    :cond_1
    return-void
.end method

.method public final p()V
    .locals 5

    iget-boolean v0, p0, LmN;->W:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, LmN;->W:Z

    invoke-virtual {p0}, LmN;->h()J

    move-result-wide v0

    iget-object v2, p0, LmN;->i:Lbk;

    invoke-virtual {v2}, Lbk;->b()J

    move-result-wide v3

    iput-wide v3, v2, Lbk;->A:J

    iget-object v3, v2, Lbk;->J:Landroidx/media3/common/util/Clock;

    invoke-interface {v3}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v3

    invoke-static {v3, v4}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v3

    iput-wide v3, v2, Lbk;->y:J

    iput-wide v0, v2, Lbk;->B:J

    iget-object v0, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v0}, LmN;->m(Landroid/media/AudioTrack;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iput-boolean v1, p0, LmN;->X:Z

    :cond_0
    iget-object v0, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->stop()V

    iput v1, p0, LmN;->G:I

    :cond_1
    return-void
.end method

.method public final q(J)V
    .locals 2

    iget-object v0, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v0}, Landroidx/media3/common/audio/AudioProcessingPipeline;->isOperational()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LmN;->Q:Ljava/nio/ByteBuffer;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, Landroidx/media3/common/audio/AudioProcessor;->EMPTY_BUFFER:Ljava/nio/ByteBuffer;

    :goto_0
    invoke-virtual {p0, v0, p1, p2}, LmN;->u(Ljava/nio/ByteBuffer;J)V

    return-void

    :cond_1
    :goto_1
    iget-object v0, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v0}, Landroidx/media3/common/audio/AudioProcessingPipeline;->isEnded()Z

    move-result v0

    if-nez v0, :cond_5

    :cond_2
    iget-object v0, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    invoke-virtual {v0}, Landroidx/media3/common/audio/AudioProcessingPipeline;->getOutput()Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-virtual {p0, v0, p1, p2}, LmN;->u(Ljava/nio/ByteBuffer;J)V

    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_2

    :cond_3
    iget-object v0, p0, LmN;->Q:Ljava/nio/ByteBuffer;

    if-eqz v0, :cond_5

    invoke-virtual {v0}, Ljava/nio/Buffer;->hasRemaining()Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_2

    :cond_4
    iget-object v0, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    iget-object v1, p0, LmN;->Q:Ljava/nio/ByteBuffer;

    invoke-virtual {v0, v1}, Landroidx/media3/common/audio/AudioProcessingPipeline;->queueInput(Ljava/nio/ByteBuffer;)V

    goto :goto_1

    :cond_5
    :goto_2
    return-void
.end method

.method public final r()V
    .locals 3

    invoke-virtual {p0}, LmN;->d()V

    iget-object v0, p0, LmN;->f:LgG1;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lns0;->s(I)Ljs0;

    move-result-object v0

    :goto_0
    invoke-virtual {v0}, Ljs0;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v0}, Ljs0;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/audio/AudioProcessor;

    invoke-interface {v2}, Landroidx/media3/common/audio/AudioProcessor;->reset()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, LmN;->g:LgG1;

    invoke-virtual {v0, v1}, Lns0;->s(I)Ljs0;

    move-result-object v0

    :goto_1
    invoke-virtual {v0}, Ljs0;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v0}, Ljs0;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/audio/AudioProcessor;

    invoke-interface {v2}, Landroidx/media3/common/audio/AudioProcessor;->reset()V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LmN;->v:Landroidx/media3/common/audio/AudioProcessingPipeline;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroidx/media3/common/audio/AudioProcessingPipeline;->reset()V

    :cond_2
    iput-boolean v1, p0, LmN;->Y:Z

    iput-boolean v1, p0, LmN;->g0:Z

    return-void
.end method

.method public final s()V
    .locals 3

    invoke-virtual {p0}, LmN;->l()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Landroid/media/PlaybackParams;

    invoke-direct {v0}, Landroid/media/PlaybackParams;-><init>()V

    invoke-virtual {v0}, Landroid/media/PlaybackParams;->allowDefaults()Landroid/media/PlaybackParams;

    move-result-object v0

    iget-object v1, p0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    iget v1, v1, Landroidx/media3/common/PlaybackParameters;->speed:F

    invoke-virtual {v0, v1}, Landroid/media/PlaybackParams;->setSpeed(F)Landroid/media/PlaybackParams;

    move-result-object v0

    iget-object v1, p0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    iget v1, v1, Landroidx/media3/common/PlaybackParameters;->pitch:F

    invoke-virtual {v0, v1}, Landroid/media/PlaybackParams;->setPitch(F)Landroid/media/PlaybackParams;

    move-result-object v0

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroid/media/PlaybackParams;->setAudioFallbackMode(I)Landroid/media/PlaybackParams;

    move-result-object v0

    :try_start_0
    iget-object v1, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v1, v0}, Landroid/media/AudioTrack;->setPlaybackParams(Landroid/media/PlaybackParams;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v1, "DefaultAudioSink"

    const-string v2, "Failed to set playback params"

    invoke-static {v1, v2, v0}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    new-instance v0, Landroidx/media3/common/PlaybackParameters;

    iget-object v1, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v1}, Landroid/media/AudioTrack;->getPlaybackParams()Landroid/media/PlaybackParams;

    move-result-object v1

    invoke-virtual {v1}, Landroid/media/PlaybackParams;->getSpeed()F

    move-result v1

    iget-object v2, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v2}, Landroid/media/AudioTrack;->getPlaybackParams()Landroid/media/PlaybackParams;

    move-result-object v2

    invoke-virtual {v2}, Landroid/media/PlaybackParams;->getPitch()F

    move-result v2

    invoke-direct {v0, v1, v2}, Landroidx/media3/common/PlaybackParameters;-><init>(FF)V

    iput-object v0, p0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    iget v0, v0, Landroidx/media3/common/PlaybackParameters;->speed:F

    iget-object v1, p0, LmN;->i:Lbk;

    iput v0, v1, Lbk;->j:F

    iget-object v0, v1, Lbk;->f:Lak;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lak;->a()V

    :cond_0
    invoke-virtual {v1}, Lbk;->d()V

    :cond_1
    return-void
.end method

.method public final t()Z
    .locals 2

    iget-object v0, p0, LmN;->u:LfN;

    if-eqz v0, :cond_0

    iget-boolean v0, v0, LfN;->j:Z

    if-eqz v0, :cond_0

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x17

    if-lt v0, v1, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final u(Ljava/nio/ByteBuffer;J)V
    .locals 12

    invoke-virtual {p1}, Ljava/nio/Buffer;->hasRemaining()Z

    move-result v0

    if-nez v0, :cond_0

    goto/16 :goto_9

    :cond_0
    iget-object v0, p0, LmN;->S:Ljava/nio/ByteBuffer;

    const/16 v1, 0x15

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    if-ne v0, p1, :cond_1

    move v0, v2

    goto :goto_0

    :cond_1
    move v0, v3

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    goto :goto_1

    :cond_2
    iput-object p1, p0, LmN;->S:Ljava/nio/ByteBuffer;

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    if-ge v0, v1, :cond_5

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    iget-object v4, p0, LmN;->T:[B

    if-eqz v4, :cond_3

    array-length v4, v4

    if-ge v4, v0, :cond_4

    :cond_3
    new-array v4, v0, [B

    iput-object v4, p0, LmN;->T:[B

    :cond_4
    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    move-result v4

    iget-object v5, p0, LmN;->T:[B

    invoke-virtual {p1, v5, v3, v0}, Ljava/nio/ByteBuffer;->get([BII)Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    iput v3, p0, LmN;->U:I

    :cond_5
    :goto_1
    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result v8

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    if-ge v0, v1, :cond_8

    iget-wide p2, p0, LmN;->J:J

    iget-object v1, p0, LmN;->i:Lbk;

    invoke-virtual {v1}, Lbk;->b()J

    move-result-wide v4

    iget v6, v1, Lbk;->d:I

    int-to-long v6, v6

    mul-long/2addr v4, v6

    sub-long/2addr p2, v4

    long-to-int p2, p2

    iget p3, v1, Lbk;->e:I

    sub-int/2addr p3, p2

    if-lez p3, :cond_6

    invoke-static {v8, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    iget-object p3, p0, LmN;->w:Landroid/media/AudioTrack;

    iget-object v1, p0, LmN;->T:[B

    iget v4, p0, LmN;->U:I

    invoke-virtual {p3, v1, v4, p2}, Landroid/media/AudioTrack;->write([BII)I

    move-result p2

    if-lez p2, :cond_7

    iget p3, p0, LmN;->U:I

    add-int/2addr p3, p2

    iput p3, p0, LmN;->U:I

    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I

    move-result p3

    add-int/2addr p3, p2

    invoke-virtual {p1, p3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    goto :goto_2

    :cond_6
    move p2, v3

    :cond_7
    :goto_2
    move-object v7, p1

    goto/16 :goto_6

    :cond_8
    iget-boolean v1, p0, LmN;->d0:Z

    if-eqz v1, :cond_11

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v1, p2, v4

    if-eqz v1, :cond_9

    move v1, v2

    goto :goto_3

    :cond_9
    move v1, v3

    :goto_3
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    const-wide/high16 v4, -0x8000000000000000L

    cmp-long v1, p2, v4

    if-nez v1, :cond_a

    iget-wide p2, p0, LmN;->e0:J

    goto :goto_4

    :cond_a
    iput-wide p2, p0, LmN;->e0:J

    :goto_4
    iget-object v6, p0, LmN;->w:Landroid/media/AudioTrack;

    const/16 v1, 0x1a

    const-wide/16 v4, 0x3e8

    if-lt v0, v1, :cond_b

    const/4 v9, 0x1

    mul-long v10, p2, v4

    move-object v7, p1

    invoke-virtual/range {v6 .. v11}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;IIJ)I

    move-result p1

    :goto_5
    move p2, p1

    goto :goto_6

    :cond_b
    move-object v7, p1

    iget-object p1, p0, LmN;->F:Ljava/nio/ByteBuffer;

    if-nez p1, :cond_c

    const/16 p1, 0x10

    invoke-static {p1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object p1

    iput-object p1, p0, LmN;->F:Ljava/nio/ByteBuffer;

    sget-object v1, Ljava/nio/ByteOrder;->BIG_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    iget-object p1, p0, LmN;->F:Ljava/nio/ByteBuffer;

    const v1, 0x55550001

    invoke-virtual {p1, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    :cond_c
    iget p1, p0, LmN;->G:I

    if-nez p1, :cond_d

    iget-object p1, p0, LmN;->F:Ljava/nio/ByteBuffer;

    const/4 v1, 0x4

    invoke-virtual {p1, v1, v8}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    iget-object p1, p0, LmN;->F:Ljava/nio/ByteBuffer;

    const/16 v1, 0x8

    mul-long/2addr p2, v4

    invoke-virtual {p1, v1, p2, p3}, Ljava/nio/ByteBuffer;->putLong(IJ)Ljava/nio/ByteBuffer;

    iget-object p1, p0, LmN;->F:Ljava/nio/ByteBuffer;

    invoke-virtual {p1, v3}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    iput v8, p0, LmN;->G:I

    :cond_d
    iget-object p1, p0, LmN;->F:Ljava/nio/ByteBuffer;

    invoke-virtual {p1}, Ljava/nio/Buffer;->remaining()I

    move-result p1

    if-lez p1, :cond_f

    iget-object p2, p0, LmN;->F:Ljava/nio/ByteBuffer;

    invoke-virtual {v6, p2, p1, v2}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    move-result p2

    if-gez p2, :cond_e

    iput v3, p0, LmN;->G:I

    goto :goto_6

    :cond_e
    if-ge p2, p1, :cond_f

    move p2, v3

    goto :goto_6

    :cond_f
    invoke-virtual {v6, v7, v8, v2}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    move-result p1

    if-gez p1, :cond_10

    iput v3, p0, LmN;->G:I

    goto :goto_5

    :cond_10
    iget p2, p0, LmN;->G:I

    sub-int/2addr p2, p1

    iput p2, p0, LmN;->G:I

    goto :goto_5

    :cond_11
    move-object v7, p1

    iget-object p1, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {p1, v7, v8, v2}, Landroid/media/AudioTrack;->write(Ljava/nio/ByteBuffer;II)I

    move-result p2

    :goto_6
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v4

    iput-wide v4, p0, LmN;->f0:J

    iget-object p1, p0, LmN;->o:Lrw;

    const-wide/16 v4, 0x0

    if-gez p2, :cond_19

    const/16 p3, 0x18

    if-lt v0, p3, :cond_12

    const/4 p3, -0x6

    if-eq p2, p3, :cond_13

    :cond_12
    const/16 p3, -0x20

    if-ne p2, p3, :cond_15

    :cond_13
    invoke-virtual {p0}, LmN;->h()J

    move-result-wide v0

    cmp-long p3, v0, v4

    if-lez p3, :cond_14

    goto :goto_7

    :cond_14
    iget-object p3, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {p3}, LmN;->m(Landroid/media/AudioTrack;)Z

    move-result p3

    if-eqz p3, :cond_15

    iget-object p3, p0, LmN;->u:LfN;

    iget p3, p3, LfN;->c:I

    if-ne p3, v2, :cond_16

    iput-boolean v2, p0, LmN;->g0:Z

    goto :goto_7

    :cond_15
    move v2, v3

    :cond_16
    :goto_7
    new-instance p3, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;

    iget-object v0, p0, LmN;->u:LfN;

    iget-object v0, v0, LfN;->a:Landroidx/media3/common/Format;

    invoke-direct {p3, p2, v0, v2}, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;-><init>(ILandroidx/media3/common/Format;Z)V

    iget-object p2, p0, LmN;->s:LK71;

    if-eqz p2, :cond_17

    invoke-virtual {p2, p3}, LK71;->t(Ljava/lang/Exception;)V

    :cond_17
    iget-boolean p2, p3, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->b:Z

    if-nez p2, :cond_18

    invoke-virtual {p1, p3}, Lrw;->l(Ljava/lang/Exception;)V

    return-void

    :cond_18
    sget-object p1, LEj;->c:LEj;

    iput-object p1, p0, LmN;->x:LEj;

    throw p3

    :cond_19
    const/4 p3, 0x0

    iput-object p3, p1, Lrw;->c:Ljava/lang/Object;

    iget-object p1, p0, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {p1}, LmN;->m(Landroid/media/AudioTrack;)Z

    move-result p1

    if-eqz p1, :cond_1b

    iget-wide v0, p0, LmN;->K:J

    cmp-long p1, v0, v4

    if-lez p1, :cond_1a

    iput-boolean v3, p0, LmN;->h0:Z

    :cond_1a
    iget-boolean p1, p0, LmN;->Y:Z

    if-eqz p1, :cond_1b

    iget-object p1, p0, LmN;->s:LK71;

    if-eqz p1, :cond_1b

    if-ge p2, v8, :cond_1b

    iget-boolean v0, p0, LmN;->h0:Z

    if-nez v0, :cond_1b

    iget-object p1, p1, LK71;->b:Ljava/lang/Object;

    check-cast p1, LLX0;

    iget-object p1, p1, LUX0;->F:LSG1;

    if-eqz p1, :cond_1b

    invoke-interface {p1}, LSG1;->onSleep()V

    :cond_1b
    iget-object p1, p0, LmN;->u:LfN;

    iget p1, p1, LfN;->c:I

    if-nez p1, :cond_1c

    iget-wide v0, p0, LmN;->J:J

    int-to-long v4, p2

    add-long/2addr v0, v4

    iput-wide v0, p0, LmN;->J:J

    :cond_1c
    if-ne p2, v8, :cond_1f

    if-eqz p1, :cond_1e

    iget-object p1, p0, LmN;->Q:Ljava/nio/ByteBuffer;

    if-ne v7, p1, :cond_1d

    goto :goto_8

    :cond_1d
    move v2, v3

    :goto_8
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide p1, p0, LmN;->K:J

    iget v0, p0, LmN;->L:I

    int-to-long v0, v0

    iget v2, p0, LmN;->R:I

    int-to-long v2, v2

    mul-long/2addr v0, v2

    add-long/2addr v0, p1

    iput-wide v0, p0, LmN;->K:J

    :cond_1e
    iput-object p3, p0, LmN;->S:Ljava/nio/ByteBuffer;

    :cond_1f
    :goto_9
    return-void
.end method
