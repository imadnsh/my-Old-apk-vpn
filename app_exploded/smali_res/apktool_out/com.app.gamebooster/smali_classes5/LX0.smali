.class public final LLX0;
.super LUX0;
.source "SourceFile"

# interfaces
.implements LGX0;


# instance fields
.field public final E0:Landroid/content/Context;

.field public final F0:LbA2;

.field public final G0:LmN;

.field public H0:I

.field public I0:Z

.field public J0:Z

.field public K0:Landroidx/media3/common/Format;

.field public L0:Landroidx/media3/common/Format;

.field public M0:J

.field public N0:Z

.field public O0:Z

.field public P0:Z

.field public Q0:I

.field public R0:Z

.field public S0:J


# direct methods
.method public constructor <init>(Landroid/content/Context;LIX0;Landroid/os/Handler;LVj;LmN;)V
    .locals 2

    const/4 v0, 0x1

    const v1, 0x472c4400    # 44100.0f

    invoke-direct {p0, v0, p2, v1}, LUX0;-><init>(ILIX0;F)V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, LLX0;->E0:Landroid/content/Context;

    iput-object p5, p0, LLX0;->G0:LmN;

    const/16 p1, -0x3e8

    iput p1, p0, LLX0;->Q0:I

    new-instance p1, LbA2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    invoke-static {p3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/os/Handler;

    iput-object p2, p1, LbA2;->a:Ljava/lang/Object;

    iput-object p4, p1, LbA2;->b:Ljava/lang/Object;

    iput-object p1, p0, LLX0;->F0:LbA2;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, LLX0;->S0:J

    new-instance p1, LK71;

    const/16 p2, 0x15

    invoke-direct {p1, p0, p2}, LK71;-><init>(Ljava/lang/Object;I)V

    iput-object p1, p5, LmN;->s:LK71;

    return-void
.end method

.method public static w0(LVX0;Landroidx/media3/common/Format;ZLmN;)LgG1;
    .locals 2

    iget-object v0, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    if-nez v0, :cond_0

    sget-object p0, Lns0;->b:Ljs0;

    sget-object p0, LgG1;->e:LgG1;

    return-object p0

    :cond_0
    invoke-virtual {p3, p1}, LmN;->f(Landroidx/media3/common/Format;)I

    move-result p3

    const/4 v0, 0x0

    if-eqz p3, :cond_2

    const-string p3, "audio/raw"

    invoke-static {p3, v0, v0}, LaY0;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    move-result-object p3

    invoke-interface {p3}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p3, 0x0

    goto :goto_0

    :cond_1
    invoke-interface {p3, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LNX0;

    :goto_0
    if-eqz p3, :cond_2

    invoke-static {p3}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object p0

    return-object p0

    :cond_2
    invoke-static {p0, p1, p2, v0}, LaY0;->g(LVX0;Landroidx/media3/common/Format;ZZ)LgG1;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final B(LNX0;Landroidx/media3/common/Format;Landroidx/media3/common/Format;)LLM;
    .locals 8

    invoke-virtual {p1, p2, p3}, LNX0;->b(Landroidx/media3/common/Format;Landroidx/media3/common/Format;)LLM;

    move-result-object v0

    iget v1, v0, LLM;->e:I

    iget-object v2, p0, LUX0;->E:LoX;

    if-nez v2, :cond_0

    invoke-virtual {p0, p3}, LLX0;->p0(Landroidx/media3/common/Format;)Z

    move-result v2

    if-eqz v2, :cond_0

    const v2, 0x8000

    or-int/2addr v1, v2

    :cond_0
    invoke-virtual {p0, p1, p3}, LLX0;->v0(LNX0;Landroidx/media3/common/Format;)I

    move-result v2

    iget v3, p0, LLX0;->H0:I

    if-le v2, v3, :cond_1

    or-int/lit8 v1, v1, 0x40

    :cond_1
    move v7, v1

    new-instance v2, LLM;

    iget-object v3, p1, LNX0;->a:Ljava/lang/String;

    if-eqz v7, :cond_2

    const/4 p1, 0x0

    :goto_0
    move v6, p1

    move-object v4, p2

    move-object v5, p3

    goto :goto_1

    :cond_2
    iget p1, v0, LLM;->d:I

    goto :goto_0

    :goto_1
    invoke-direct/range {v2 .. v7}, LLM;-><init>(Ljava/lang/String;Landroidx/media3/common/Format;Landroidx/media3/common/Format;II)V

    return-object v2
.end method

.method public final M(F[Landroidx/media3/common/Format;)F
    .locals 5

    array-length v0, p2

    const/4 v1, -0x1

    const/4 v2, 0x0

    move v3, v1

    :goto_0
    if-ge v2, v0, :cond_1

    aget-object v4, p2, v2

    iget v4, v4, Landroidx/media3/common/Format;->sampleRate:I

    if-eq v4, v1, :cond_0

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    if-ne v3, v1, :cond_2

    const/high16 p1, -0x40800000    # -1.0f

    return p1

    :cond_2
    int-to-float p2, v3

    mul-float/2addr p2, p1

    return p2
.end method

.method public final N(LVX0;Landroidx/media3/common/Format;Z)Ljava/util/ArrayList;
    .locals 1

    iget-object v0, p0, LLX0;->G0:LmN;

    invoke-static {p1, p2, p3, v0}, LLX0;->w0(LVX0;Landroidx/media3/common/Format;ZLmN;)LgG1;

    move-result-object p1

    sget-object p3, LaY0;->a:Ljava/util/regex/Pattern;

    new-instance p3, Ljava/util/ArrayList;

    invoke-direct {p3, p1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    new-instance p1, LWX0;

    const/4 v0, 0x0

    invoke-direct {p1, p2, v0}, LWX0;-><init>(Ljava/lang/Object;I)V

    new-instance p2, LNA;

    const/4 v0, 0x3

    invoke-direct {p2, p1, v0}, LNA;-><init>(Ljava/lang/Object;I)V

    invoke-static {p3, p2}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    return-object p3
.end method

.method public final O(JJ)J
    .locals 5

    iget-wide v0, p0, LLX0;->S0:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    const-wide/16 v3, 0x2710

    if-eqz v2, :cond_2

    sub-long/2addr v0, p1

    long-to-float p1, v0

    iget-object p2, p0, LLX0;->G0:LmN;

    iget-object p2, p2, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    if-eqz p2, :cond_0

    iget p2, p2, Landroidx/media3/common/PlaybackParameters;->speed:F

    goto :goto_0

    :cond_0
    const/high16 p2, 0x3f800000    # 1.0f

    :goto_0
    div-float/2addr p1, p2

    const/high16 p2, 0x40000000    # 2.0f

    div-float/2addr p1, p2

    float-to-long p1, p1

    iget-boolean v0, p0, LLX0;->R0:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v0

    invoke-interface {v0}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v0

    invoke-static {v0, v1}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v0

    sub-long/2addr v0, p3

    sub-long/2addr p1, v0

    :cond_1
    invoke-static {v3, v4, p1, p2}, Ljava/lang/Math;->max(JJ)J

    move-result-wide p1

    return-wide p1

    :cond_2
    return-wide v3
.end method

.method public final P(LNX0;Landroidx/media3/common/Format;Landroid/media/MediaCrypto;F)LHX0;
    .locals 12

    move/from16 v0, p4

    iget-object v2, p0, LIm;->j:[Landroidx/media3/common/Format;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [Landroidx/media3/common/Format;

    invoke-virtual/range {p0 .. p2}, LLX0;->v0(LNX0;Landroidx/media3/common/Format;)I

    move-result v4

    iget-object v5, p1, LNX0;->a:Ljava/lang/String;

    array-length v6, v2

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-ne v6, v8, :cond_0

    goto :goto_1

    :cond_0
    array-length v6, v2

    move v9, v7

    :goto_0
    if-ge v9, v6, :cond_2

    aget-object v10, v2, v9

    invoke-virtual {p1, p2, v10}, LNX0;->b(Landroidx/media3/common/Format;Landroidx/media3/common/Format;)LLM;

    move-result-object v11

    iget v11, v11, LLM;->d:I

    if-eqz v11, :cond_1

    invoke-virtual {p0, p1, v10}, LLX0;->v0(LNX0;Landroidx/media3/common/Format;)I

    move-result v10

    invoke-static {v4, v10}, Ljava/lang/Math;->max(II)I

    move-result v4

    :cond_1
    add-int/lit8 v9, v9, 0x1

    goto :goto_0

    :cond_2
    :goto_1
    iput v4, p0, LLX0;->H0:I

    sget v2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v4, 0x18

    if-ge v2, v4, :cond_4

    const-string v6, "OMX.SEC.aac.dec"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    const-string v6, "samsung"

    sget-object v9, Landroidx/media3/common/util/Util;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v6, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_4

    sget-object v6, Landroidx/media3/common/util/Util;->DEVICE:Ljava/lang/String;

    const-string v9, "zeroflte"

    invoke-virtual {v6, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_3

    const-string v9, "herolte"

    invoke-virtual {v6, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_3

    const-string v9, "heroqlte"

    invoke-virtual {v6, v9}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_4

    :cond_3
    move v6, v8

    goto :goto_2

    :cond_4
    move v6, v7

    :goto_2
    iput-boolean v6, p0, LLX0;->I0:Z

    const-string v6, "OMX.google.opus.decoder"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_6

    const-string v6, "c2.android.opus.decoder"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_6

    const-string v6, "OMX.google.vorbis.decoder"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_6

    const-string v6, "c2.android.vorbis.decoder"

    invoke-virtual {v5, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_5

    goto :goto_3

    :cond_5
    move v5, v7

    goto :goto_4

    :cond_6
    :goto_3
    move v5, v8

    :goto_4
    iput-boolean v5, p0, LLX0;->J0:Z

    iget-object v5, p1, LNX0;->c:Ljava/lang/String;

    iget v6, p0, LLX0;->H0:I

    new-instance v9, Landroid/media/MediaFormat;

    invoke-direct {v9}, Landroid/media/MediaFormat;-><init>()V

    const-string v10, "mime"

    invoke-virtual {v9, v10, v5}, Landroid/media/MediaFormat;->setString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v5, "channel-count"

    iget v10, p2, Landroidx/media3/common/Format;->channelCount:I

    invoke-virtual {v9, v5, v10}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const-string v5, "sample-rate"

    iget v10, p2, Landroidx/media3/common/Format;->sampleRate:I

    invoke-virtual {v9, v5, v10}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    iget-object v5, p2, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-static {v9, v5}, Landroidx/media3/common/util/MediaFormatUtil;->setCsdBuffers(Landroid/media/MediaFormat;Ljava/util/List;)V

    const-string v5, "max-input-size"

    invoke-static {v9, v5, v6}, Landroidx/media3/common/util/MediaFormatUtil;->maybeSetInteger(Landroid/media/MediaFormat;Ljava/lang/String;I)V

    const/16 v5, 0x17

    if-lt v2, v5, :cond_8

    const-string v6, "priority"

    invoke-virtual {v9, v6, v7}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    const/high16 v6, -0x40800000    # -1.0f

    cmpl-float v6, v0, v6

    if-eqz v6, :cond_8

    if-ne v2, v5, :cond_7

    sget-object v5, Landroidx/media3/common/util/Util;->MODEL:Ljava/lang/String;

    const-string v6, "ZTE B2017G"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_8

    const-string v6, "AXON 7 mini"

    invoke-virtual {v6, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_7

    goto :goto_5

    :cond_7
    const-string v5, "operating-rate"

    invoke-virtual {v9, v5, v0}, Landroid/media/MediaFormat;->setFloat(Ljava/lang/String;F)V

    :cond_8
    :goto_5
    const/16 v0, 0x1c

    if-gt v2, v0, :cond_9

    const-string v0, "audio/ac4"

    iget-object v5, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v0, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9

    const-string v0, "ac4-is-sync"

    invoke-virtual {v9, v0, v8}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_9
    if-lt v2, v4, :cond_a

    iget v0, p2, Landroidx/media3/common/Format;->channelCount:I

    iget v4, p2, Landroidx/media3/common/Format;->sampleRate:I

    const/4 v5, 0x4

    invoke-static {v5, v0, v4}, Landroidx/media3/common/util/Util;->getPcmFormat(III)Landroidx/media3/common/Format;

    move-result-object v0

    iget-object v4, p0, LLX0;->G0:LmN;

    invoke-virtual {v4, v0}, LmN;->f(Landroidx/media3/common/Format;)I

    move-result v0

    const/4 v4, 0x2

    if-ne v0, v4, :cond_a

    const-string v0, "pcm-encoding"

    invoke-virtual {v9, v0, v5}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_a
    const/16 v0, 0x20

    if-lt v2, v0, :cond_b

    const-string v0, "max-output-channel-count"

    const/16 v4, 0x63

    invoke-virtual {v9, v0, v4}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_b
    const/16 v0, 0x23

    if-lt v2, v0, :cond_c

    iget v0, p0, LLX0;->Q0:I

    neg-int v0, v0

    invoke-static {v7, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const-string v2, "importance"

    invoke-virtual {v9, v2, v0}, Landroid/media/MediaFormat;->setInteger(Ljava/lang/String;I)V

    :cond_c
    iget-object v0, p1, LNX0;->b:Ljava/lang/String;

    const-string v2, "audio/raw"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    iget-object v0, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_d

    move-object v0, p2

    goto :goto_6

    :cond_d
    const/4 v0, 0x0

    :goto_6
    iput-object v0, p0, LLX0;->L0:Landroidx/media3/common/Format;

    new-instance v0, LHX0;

    const/4 v4, 0x0

    move-object v1, p1

    move-object v3, p2

    move-object v5, p3

    move-object v2, v9

    invoke-direct/range {v0 .. v5}, LHX0;-><init>(LNX0;Landroid/media/MediaFormat;Landroidx/media3/common/Format;Landroid/view/Surface;Landroid/media/MediaCrypto;)V

    return-object v0
.end method

.method public final Q(LJM;)V
    .locals 4

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x1d

    if-lt v0, v1, :cond_0

    iget-object v0, p1, LJM;->c:Landroidx/media3/common/Format;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v1, "audio/opus"

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LUX0;->i0:Z

    if-eqz v0, :cond_0

    iget-object v0, p1, LJM;->h:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    iget-object p1, p1, LJM;->c:Landroidx/media3/common/Format;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/Format;

    iget p1, p1, Landroidx/media3/common/Format;->encoderDelay:I

    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    move-result v1

    const/16 v2, 0x8

    if-ne v1, v2, :cond_0

    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->getLong()J

    move-result-wide v0

    const-wide/32 v2, 0xbb80

    mul-long/2addr v0, v2

    const-wide/32 v2, 0x3b9aca00

    div-long/2addr v0, v2

    long-to-int v0, v0

    iget-object v1, p0, LLX0;->G0:LmN;

    iget-object v2, v1, LmN;->w:Landroid/media/AudioTrack;

    if-eqz v2, :cond_0

    invoke-static {v2}, LmN;->m(Landroid/media/AudioTrack;)Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, v1, LmN;->u:LfN;

    if-eqz v2, :cond_0

    iget-boolean v2, v2, LfN;->k:Z

    if-eqz v2, :cond_0

    iget-object v1, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v1, p1, v0}, LxD;->o(Landroid/media/AudioTrack;II)V

    :cond_0
    return-void
.end method

.method public final V(Ljava/lang/Exception;)V
    .locals 4

    const-string v0, "MediaCodecAudioRenderer"

    const-string v1, "Audio codec error"

    invoke-static {v0, v1, p1}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    iget-object v0, p0, LLX0;->F0:LbA2;

    iget-object v1, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    if-eqz v1, :cond_0

    new-instance v2, LRj;

    const/4 v3, 0x0

    invoke-direct {v2, v0, p1, v3}, LRj;-><init>(LbA2;Ljava/lang/Exception;I)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public final W(JJLjava/lang/String;)V
    .locals 9

    iget-object v7, p0, LLX0;->F0:LbA2;

    iget-object v0, v7, LbA2;->a:Ljava/lang/Object;

    move-object v8, v0

    check-cast v8, Landroid/os/Handler;

    if-eqz v8, :cond_0

    new-instance v0, LSj;

    const/4 v4, 0x0

    move-wide v1, p1

    move-wide v5, p3

    move-object v3, p5

    invoke-direct/range {v0 .. v7}, LSj;-><init>(JLjava/lang/String;IJLjava/lang/Object;)V

    invoke-virtual {v8, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public final X(Ljava/lang/String;)V
    .locals 4

    iget-object v0, p0, LLX0;->F0:LbA2;

    iget-object v1, v0, LbA2;->a:Ljava/lang/Object;

    check-cast v1, Landroid/os/Handler;

    if-eqz v1, :cond_0

    new-instance v2, Ll;

    const/16 v3, 0x10

    invoke-direct {v2, v3, v0, p1}, Ll;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-void
.end method

.method public final Y(Lgz2;)LLM;
    .locals 5

    iget-object v0, p1, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Format;

    iput-object v0, p0, LLX0;->K0:Landroidx/media3/common/Format;

    invoke-super {p0, p1}, LUX0;->Y(Lgz2;)LLM;

    move-result-object p1

    iget-object v1, p0, LLX0;->F0:LbA2;

    iget-object v2, v1, LbA2;->a:Ljava/lang/Object;

    check-cast v2, Landroid/os/Handler;

    if-eqz v2, :cond_0

    new-instance v3, LG7;

    const/4 v4, 0x6

    invoke-direct {v3, v1, v0, p1, v4}, LG7;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    return-object p1
.end method

.method public final Z(Landroidx/media3/common/Format;Landroid/media/MediaFormat;)V
    .locals 7

    iget-object v0, p0, LLX0;->L0:Landroidx/media3/common/Format;

    const/4 v1, 0x1

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz v0, :cond_0

    move-object p1, v0

    goto/16 :goto_3

    :cond_0
    iget-object v0, p0, LUX0;->K:LJX0;

    if-nez v0, :cond_1

    goto/16 :goto_3

    :cond_1
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v4, "audio/raw"

    invoke-virtual {v4, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v5, 0x2

    if-eqz v0, :cond_2

    iget v0, p1, Landroidx/media3/common/Format;->pcmEncoding:I

    goto :goto_0

    :cond_2
    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v6, 0x18

    if-lt v0, v6, :cond_3

    const-string v0, "pcm-encoding"

    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v0

    goto :goto_0

    :cond_3
    const-string v0, "v-bits-per-sample"

    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->containsKey(Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_4

    invoke-virtual {p2, v0}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v0

    invoke-static {v0}, Landroidx/media3/common/util/Util;->getPcmEncoding(I)I

    move-result v0

    goto :goto_0

    :cond_4
    move v0, v5

    :goto_0
    new-instance v6, Landroidx/media3/common/Format$Builder;

    invoke-direct {v6}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v6, v4}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v0}, Landroidx/media3/common/Format$Builder;->setPcmEncoding(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget v4, p1, Landroidx/media3/common/Format;->encoderDelay:I

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setEncoderDelay(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget v4, p1, Landroidx/media3/common/Format;->encoderPadding:I

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setEncoderPadding(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v4, p1, Landroidx/media3/common/Format;->metadata:Landroidx/media3/common/Metadata;

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v4, p1, Landroidx/media3/common/Format;->customData:Ljava/lang/Object;

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setCustomData(Ljava/lang/Object;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v4, p1, Landroidx/media3/common/Format;->id:Ljava/lang/String;

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v4, p1, Landroidx/media3/common/Format;->label:Ljava/lang/String;

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setLabel(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v4, p1, Landroidx/media3/common/Format;->labels:Ljava/util/List;

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setLabels(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v4, p1, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget v4, p1, Landroidx/media3/common/Format;->selectionFlags:I

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setSelectionFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget v4, p1, Landroidx/media3/common/Format;->roleFlags:I

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    const-string v4, "channel-count"

    invoke-virtual {p2, v4}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v4

    invoke-virtual {v0, v4}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    const-string v4, "sample-rate"

    invoke-virtual {p2, v4}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result p2

    invoke-virtual {v0, p2}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p2

    iget-boolean v0, p0, LLX0;->I0:Z

    const/4 v4, 0x6

    if-eqz v0, :cond_6

    iget v0, p2, Landroidx/media3/common/Format;->channelCount:I

    if-ne v0, v4, :cond_6

    iget v0, p1, Landroidx/media3/common/Format;->channelCount:I

    if-ge v0, v4, :cond_6

    new-array v3, v0, [I

    move v0, v2

    :goto_1
    iget v4, p1, Landroidx/media3/common/Format;->channelCount:I

    if-ge v0, v4, :cond_5

    aput v0, v3, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_5
    :goto_2
    move-object p1, p2

    goto :goto_3

    :cond_6
    iget-boolean p1, p0, LLX0;->J0:Z

    if-eqz p1, :cond_5

    iget p1, p2, Landroidx/media3/common/Format;->channelCount:I

    const/4 v0, 0x3

    if-eq p1, v0, :cond_b

    const/4 v6, 0x5

    if-eq p1, v6, :cond_a

    if-eq p1, v4, :cond_9

    const/4 v0, 0x7

    if-eq p1, v0, :cond_8

    const/16 v0, 0x8

    if-eq p1, v0, :cond_7

    goto :goto_2

    :cond_7
    new-array v3, v0, [I

    fill-array-data v3, :array_0

    goto :goto_2

    :cond_8
    new-array v3, v0, [I

    fill-array-data v3, :array_1

    goto :goto_2

    :cond_9
    new-array v3, v4, [I

    fill-array-data v3, :array_2

    goto :goto_2

    :cond_a
    const/4 p1, 0x4

    filled-new-array {v2, v5, v1, v0, p1}, [I

    move-result-object v3

    goto :goto_2

    :cond_b
    filled-new-array {v2, v5, v1}, [I

    move-result-object v3

    goto :goto_2

    :goto_3
    :try_start_0
    sget p2, Landroidx/media3/common/util/Util;->SDK_INT:I
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException; {:try_start_0 .. :try_end_0} :catch_0

    const/16 v0, 0x1d

    iget-object v4, p0, LLX0;->G0:LmN;

    if-lt p2, v0, :cond_f

    :try_start_1
    iget-boolean v5, p0, LUX0;->i0:Z

    if-eqz v5, :cond_d

    invoke-virtual {p0}, LIm;->n()LVG1;

    move-result-object v5

    iget v5, v5, LVG1;->a:I

    if-eqz v5, :cond_d

    invoke-virtual {p0}, LIm;->n()LVG1;

    move-result-object v5

    iget v5, v5, LVG1;->a:I

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-lt p2, v0, :cond_c

    goto :goto_4

    :cond_c
    move v1, v2

    :goto_4
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput v5, v4, LmN;->l:I

    goto :goto_6

    :catch_0
    move-exception p1

    goto :goto_7

    :cond_d
    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-lt p2, v0, :cond_e

    goto :goto_5

    :cond_e
    move v1, v2

    :goto_5
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput v2, v4, LmN;->l:I

    :cond_f
    :goto_6
    invoke-virtual {v4, p1, v3}, LmN;->b(Landroidx/media3/common/Format;[I)V
    :try_end_1
    .catch Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :goto_7
    iget-object p2, p1, Landroidx/media3/exoplayer/audio/AudioSink$ConfigurationException;->a:Landroidx/media3/common/Format;

    const/16 v0, 0x1389

    invoke-virtual {p0, p1, p2, v2, v0}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1

    nop

    :array_0
    .array-data 4
        0x0
        0x2
        0x1
        0x7
        0x5
        0x6
        0x3
        0x4
    .end array-data

    :array_1
    .array-data 4
        0x0
        0x2
        0x1
        0x6
        0x5
        0x3
        0x4
    .end array-data

    :array_2
    .array-data 4
        0x0
        0x2
        0x1
        0x5
        0x3
        0x4
    .end array-data
.end method

.method public final a0()V
    .locals 1

    iget-object v0, p0, LLX0;->G0:LmN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final c0()V
    .locals 2

    iget-object v0, p0, LLX0;->G0:LmN;

    const/4 v1, 0x1

    iput-boolean v1, v0, LmN;->M:Z

    return-void
.end method

.method public final d()Z
    .locals 2

    iget-boolean v0, p0, LLX0;->P0:Z

    const/4 v1, 0x0

    iput-boolean v1, p0, LLX0;->P0:Z

    return v0
.end method

.method public final g()J
    .locals 2

    iget v0, p0, LIm;->h:I

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, LLX0;->x0()V

    :cond_0
    iget-wide v0, p0, LLX0;->M0:J

    return-wide v0
.end method

.method public final g0(JJLJX0;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/Format;)Z
    .locals 0

    invoke-static {p6}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, LLX0;->S0:J

    iget-object p1, p0, LLX0;->L0:Landroidx/media3/common/Format;

    const/4 p2, 0x1

    const/4 p3, 0x0

    if-eqz p1, :cond_0

    and-int/lit8 p1, p8, 0x2

    if-eqz p1, :cond_0

    invoke-static {p5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LJX0;

    invoke-interface {p1, p7, p3}, LJX0;->l(IZ)V

    return p2

    :cond_0
    iget-object p1, p0, LLX0;->G0:LmN;

    if-eqz p12, :cond_2

    if-eqz p5, :cond_1

    invoke-interface {p5, p7, p3}, LJX0;->l(IZ)V

    :cond_1
    iget-object p3, p0, LUX0;->z0:LIM;

    iget p4, p3, LIM;->f:I

    add-int/2addr p4, p9

    iput p4, p3, LIM;->f:I

    iput-boolean p2, p1, LmN;->M:Z

    return p2

    :cond_2
    :try_start_0
    invoke-virtual {p1, p6, p9, p10, p11}, LmN;->i(Ljava/nio/ByteBuffer;IJ)Z

    move-result p1
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$InitializationException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroidx/media3/exoplayer/audio/AudioSink$WriteException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz p1, :cond_4

    if-eqz p5, :cond_3

    invoke-interface {p5, p7, p3}, LJX0;->l(IZ)V

    :cond_3
    iget-object p1, p0, LUX0;->z0:LIM;

    iget p3, p1, LIM;->e:I

    add-int/2addr p3, p9

    iput p3, p1, LIM;->e:I

    return p2

    :cond_4
    iput-wide p10, p0, LLX0;->S0:J

    return p3

    :catch_0
    move-exception p1

    iget-boolean p2, p0, LUX0;->i0:Z

    if-eqz p2, :cond_5

    invoke-virtual {p0}, LIm;->n()LVG1;

    move-result-object p2

    iget p2, p2, LVG1;->a:I

    if-eqz p2, :cond_5

    const/16 p2, 0x138b

    goto :goto_0

    :cond_5
    const/16 p2, 0x138a

    :goto_0
    iget-boolean p3, p1, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->b:Z

    invoke-virtual {p0, p1, p14, p3, p2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1

    :catch_1
    move-exception p1

    iget-object p2, p0, LLX0;->K0:Landroidx/media3/common/Format;

    iget-boolean p3, p0, LUX0;->i0:Z

    if-eqz p3, :cond_6

    invoke-virtual {p0}, LIm;->n()LVG1;

    move-result-object p3

    iget p3, p3, LVG1;->a:I

    if-eqz p3, :cond_6

    const/16 p3, 0x138c

    goto :goto_1

    :cond_6
    const/16 p3, 0x1389

    :goto_1
    iget-boolean p4, p1, Landroidx/media3/exoplayer/audio/AudioSink$InitializationException;->b:Z

    invoke-virtual {p0, p1, p2, p4, p3}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    const-string v0, "MediaCodecAudioRenderer"

    return-object v0
.end method

.method public final getPlaybackParameters()Landroidx/media3/common/PlaybackParameters;
    .locals 1

    iget-object v0, p0, LLX0;->G0:LmN;

    iget-object v0, v0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    return-object v0
.end method

.method public final handleMessage(ILjava/lang/Object;)V
    .locals 8

    const/4 v0, 0x2

    iget-object v1, p0, LLX0;->G0:LmN;

    if-eq p1, v0, :cond_10

    const/4 v0, 0x3

    if-eq p1, v0, :cond_c

    const/4 v0, 0x6

    if-eq p1, v0, :cond_8

    const/16 v0, 0xc

    if-eq p1, v0, :cond_7

    const/16 v0, 0x10

    const/4 v2, 0x0

    if-eq p1, v0, :cond_5

    const/16 v0, 0x9

    if-eq p1, v0, :cond_2

    const/16 v0, 0xa

    if-eq p1, v0, :cond_0

    const/16 v0, 0xb

    if-ne p1, v0, :cond_13

    check-cast p2, LSG1;

    iput-object p2, p0, LUX0;->F:LSG1;

    return-void

    :cond_0
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iget p2, v1, LmN;->a0:I

    if-eq p2, p1, :cond_13

    iput p1, v1, LmN;->a0:I

    if-eqz p1, :cond_1

    const/4 v2, 0x1

    :cond_1
    iput-boolean v2, v1, LmN;->Z:Z

    invoke-virtual {v1}, LmN;->d()V

    return-void

    :cond_2
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, v1, LmN;->E:Z

    invoke-virtual {v1}, LmN;->t()Z

    move-result p1

    if-eqz p1, :cond_3

    sget-object p1, Landroidx/media3/common/PlaybackParameters;->DEFAULT:Landroidx/media3/common/PlaybackParameters;

    :goto_0
    move-object v3, p1

    goto :goto_1

    :cond_3
    iget-object p1, v1, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    goto :goto_0

    :goto_1
    new-instance v2, LgN;

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v2 .. v7}, LgN;-><init>(Landroidx/media3/common/PlaybackParameters;JJ)V

    invoke-virtual {v1}, LmN;->l()Z

    move-result p1

    if-eqz p1, :cond_4

    iput-object v2, v1, LmN;->B:LgN;

    return-void

    :cond_4
    iput-object v2, v1, LmN;->C:LgN;

    return-void

    :cond_5
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LLX0;->Q0:I

    iget-object p1, p0, LUX0;->K:LJX0;

    if-nez p1, :cond_6

    goto/16 :goto_2

    :cond_6
    sget p2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v0, 0x23

    if-lt p2, v0, :cond_13

    new-instance p2, Landroid/os/Bundle;

    invoke-direct {p2}, Landroid/os/Bundle;-><init>()V

    iget v0, p0, LLX0;->Q0:I

    neg-int v0, v0

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    const-string v1, "importance"

    invoke-virtual {p2, v1, v0}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-interface {p1, p2}, LJX0;->b(Landroid/os/Bundle;)V

    return-void

    :cond_7
    sget p1, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v0, 0x17

    if-lt p1, v0, :cond_13

    invoke-static {v1, p2}, LKX0;->a(LXj;Ljava/lang/Object;)V

    return-void

    :cond_8
    check-cast p2, Landroidx/media3/common/AuxEffectInfo;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/AuxEffectInfo;

    iget-object p2, v1, LmN;->b0:Landroidx/media3/common/AuxEffectInfo;

    invoke-virtual {p2, p1}, Landroidx/media3/common/AuxEffectInfo;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_9

    goto/16 :goto_2

    :cond_9
    iget p2, p1, Landroidx/media3/common/AuxEffectInfo;->effectId:I

    iget v0, p1, Landroidx/media3/common/AuxEffectInfo;->sendLevel:F

    iget-object v2, v1, LmN;->w:Landroid/media/AudioTrack;

    if-eqz v2, :cond_b

    iget-object v3, v1, LmN;->b0:Landroidx/media3/common/AuxEffectInfo;

    iget v3, v3, Landroidx/media3/common/AuxEffectInfo;->effectId:I

    if-eq v3, p2, :cond_a

    invoke-virtual {v2, p2}, Landroid/media/AudioTrack;->attachAuxEffect(I)I

    :cond_a
    if-eqz p2, :cond_b

    iget-object p2, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {p2, v0}, Landroid/media/AudioTrack;->setAuxEffectSendLevel(F)I

    :cond_b
    iput-object p1, v1, LmN;->b0:Landroidx/media3/common/AuxEffectInfo;

    return-void

    :cond_c
    check-cast p2, Landroidx/media3/common/AudioAttributes;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/AudioAttributes;

    iget-object p2, v1, LmN;->A:Landroidx/media3/common/AudioAttributes;

    invoke-virtual {p2, p1}, Landroidx/media3/common/AudioAttributes;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_d

    goto :goto_2

    :cond_d
    iput-object p1, v1, LmN;->A:Landroidx/media3/common/AudioAttributes;

    iget-boolean p2, v1, LmN;->d0:Z

    if-eqz p2, :cond_e

    goto :goto_2

    :cond_e
    iget-object p2, v1, LmN;->y:LIj;

    if-eqz p2, :cond_f

    iput-object p1, p2, LIj;->j:Ljava/lang/Object;

    iget-object v0, p2, LIj;->b:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object v2, p2, LIj;->i:Ljava/lang/Object;

    check-cast v2, LJj;

    invoke-static {v0, p1, v2}, LEj;->c(Landroid/content/Context;Landroidx/media3/common/AudioAttributes;LJj;)LEj;

    move-result-object p1

    invoke-virtual {p2, p1}, LIj;->a(LEj;)V

    :cond_f
    invoke-virtual {v1}, LmN;->d()V

    return-void

    :cond_10
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Float;

    invoke-virtual {p1}, Ljava/lang/Float;->floatValue()F

    move-result p1

    iget p2, v1, LmN;->P:F

    cmpl-float p2, p2, p1

    if-eqz p2, :cond_13

    iput p1, v1, LmN;->P:F

    invoke-virtual {v1}, LmN;->l()Z

    move-result p1

    if-nez p1, :cond_11

    goto :goto_2

    :cond_11
    sget p1, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 p2, 0x15

    if-lt p1, p2, :cond_12

    iget-object p1, v1, LmN;->w:Landroid/media/AudioTrack;

    iget p2, v1, LmN;->P:F

    invoke-virtual {p1, p2}, Landroid/media/AudioTrack;->setVolume(F)I

    return-void

    :cond_12
    iget-object p1, v1, LmN;->w:Landroid/media/AudioTrack;

    iget p2, v1, LmN;->P:F

    invoke-virtual {p1, p2, p2}, Landroid/media/AudioTrack;->setStereoVolume(FF)I

    :cond_13
    :goto_2
    return-void
.end method

.method public final isEnded()Z
    .locals 2

    iget-boolean v0, p0, LUX0;->v0:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LLX0;->G0:LmN;

    invoke-virtual {v0}, LmN;->l()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-boolean v1, v0, LmN;->V:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LmN;->j()Z

    move-result v0

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final isReady()Z
    .locals 1

    iget-object v0, p0, LLX0;->G0:LmN;

    invoke-virtual {v0}, LmN;->j()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-super {p0}, LUX0;->isReady()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final j0()V
    .locals 4

    :try_start_0
    iget-object v0, p0, LLX0;->G0:LmN;

    iget-boolean v1, v0, LmN;->V:Z

    if-nez v1, :cond_0

    invoke-virtual {v0}, LmN;->l()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LmN;->c()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LmN;->p()V

    const/4 v1, 0x1

    iput-boolean v1, v0, LmN;->V:Z

    :cond_0
    iget-wide v0, p0, LUX0;->t0:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v0, v2

    if-eqz v2, :cond_1

    iput-wide v0, p0, LLX0;->S0:J
    :try_end_0
    .catch Landroidx/media3/exoplayer/audio/AudioSink$WriteException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :cond_1
    return-void

    :goto_0
    iget-boolean v1, p0, LUX0;->i0:Z

    if-eqz v1, :cond_2

    const/16 v1, 0x138b

    goto :goto_1

    :cond_2
    const/16 v1, 0x138a

    :goto_1
    iget-object v2, v0, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->c:Landroidx/media3/common/Format;

    iget-boolean v3, v0, Landroidx/media3/exoplayer/audio/AudioSink$WriteException;->b:Z

    invoke-virtual {p0, v0, v2, v3, v1}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0
.end method

.method public final k()LGX0;
    .locals 0

    return-object p0
.end method

.method public final p()V
    .locals 3

    iget-object v0, p0, LLX0;->F0:LbA2;

    const/4 v1, 0x1

    iput-boolean v1, p0, LLX0;->O0:Z

    const/4 v1, 0x0

    iput-object v1, p0, LLX0;->K0:Landroidx/media3/common/Format;

    :try_start_0
    iget-object v1, p0, LLX0;->G0:LmN;

    invoke-virtual {v1}, LmN;->d()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-super {p0}, LUX0;->p()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v1, p0, LUX0;->z0:LIM;

    invoke-virtual {v0, v1}, LbA2;->I(LIM;)V

    return-void

    :catchall_0
    move-exception v1

    iget-object v2, p0, LUX0;->z0:LIM;

    invoke-virtual {v0, v2}, LbA2;->I(LIM;)V

    throw v1

    :catchall_1
    move-exception v1

    :try_start_2
    invoke-super {p0}, LUX0;->p()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    iget-object v2, p0, LUX0;->z0:LIM;

    invoke-virtual {v0, v2}, LbA2;->I(LIM;)V

    throw v1

    :catchall_2
    move-exception v1

    iget-object v2, p0, LUX0;->z0:LIM;

    invoke-virtual {v0, v2}, LbA2;->I(LIM;)V

    throw v1
.end method

.method public final p0(Landroidx/media3/common/Format;)Z
    .locals 4

    invoke-virtual {p0}, LIm;->n()LVG1;

    move-result-object v0

    iget v0, v0, LVG1;->a:I

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1}, LLX0;->u0(Landroidx/media3/common/Format;)I

    move-result v0

    and-int/lit16 v2, v0, 0x200

    if-eqz v2, :cond_1

    invoke-virtual {p0}, LIm;->n()LVG1;

    move-result-object v2

    iget v2, v2, LVG1;->a:I

    const/4 v3, 0x2

    if-eq v2, v3, :cond_0

    and-int/lit16 v0, v0, 0x400

    if-nez v0, :cond_0

    iget v0, p1, Landroidx/media3/common/Format;->encoderDelay:I

    if-nez v0, :cond_1

    iget v0, p1, Landroidx/media3/common/Format;->encoderPadding:I

    if-nez v0, :cond_1

    :cond_0
    return v1

    :cond_1
    iget-object v0, p0, LLX0;->G0:LmN;

    invoke-virtual {v0, p1}, LmN;->f(Landroidx/media3/common/Format;)I

    move-result p1

    if-eqz p1, :cond_2

    return v1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public final q(ZZ)V
    .locals 3

    new-instance p1, LIM;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUX0;->z0:LIM;

    iget-object p2, p0, LLX0;->F0:LbA2;

    iget-object v0, p2, LbA2;->a:Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    if-eqz v0, :cond_0

    new-instance v1, LPj;

    const/4 v2, 0x0

    invoke-direct {v1, p2, p1, v2}, LPj;-><init>(LbA2;LIM;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_0
    invoke-virtual {p0}, LIm;->n()LVG1;

    move-result-object p1

    iget-boolean p1, p1, LVG1;->b:Z

    const/4 p2, 0x0

    iget-object v0, p0, LLX0;->G0:LmN;

    if-eqz p1, :cond_2

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget p1, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x15

    const/4 v2, 0x1

    if-lt p1, v1, :cond_1

    move p2, v2

    :cond_1
    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-boolean p1, v0, LmN;->Z:Z

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-boolean p1, v0, LmN;->d0:Z

    if-nez p1, :cond_3

    iput-boolean v2, v0, LmN;->d0:Z

    invoke-virtual {v0}, LmN;->d()V

    goto :goto_0

    :cond_2
    iget-boolean p1, v0, LmN;->d0:Z

    if-eqz p1, :cond_3

    iput-boolean p2, v0, LmN;->d0:Z

    invoke-virtual {v0}, LmN;->d()V

    :cond_3
    :goto_0
    iget-object p1, p0, LIm;->f:Lup1;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lup1;

    iput-object p1, v0, LmN;->r:Lup1;

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object p1

    iget-object p2, v0, LmN;->i:Lbk;

    iput-object p1, p2, Lbk;->J:Landroidx/media3/common/util/Clock;

    return-void
.end method

.method public final q0(LVX0;Landroidx/media3/common/Format;)I
    .locals 12

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-static {v0, v1, v1, v1}, LUG1;->c(IIII)I

    move-result v2

    iget-object v3, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v3}, Landroidx/media3/common/MimeTypes;->isAudio(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_0

    invoke-static {v1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_0
    sget v3, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v4, 0x15

    if-lt v3, v4, :cond_1

    const/16 v3, 0x20

    goto :goto_0

    :cond_1
    move v3, v1

    :goto_0
    iget v4, p2, Landroidx/media3/common/Format;->cryptoType:I

    if-eqz v4, :cond_2

    move v5, v0

    goto :goto_1

    :cond_2
    move v5, v1

    :goto_1
    const/4 v6, 0x2

    if-eqz v4, :cond_4

    if-ne v4, v6, :cond_3

    goto :goto_2

    :cond_3
    move v4, v1

    goto :goto_3

    :cond_4
    :goto_2
    move v4, v0

    :goto_3
    const-string v7, "audio/raw"

    const/16 v8, 0x8

    const/4 v9, 0x4

    iget-object v10, p0, LLX0;->G0:LmN;

    if-eqz v4, :cond_7

    if-eqz v5, :cond_6

    invoke-static {v7, v1, v1}, LaY0;->e(Ljava/lang/String;ZZ)Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v11

    if-eqz v11, :cond_5

    const/4 v5, 0x0

    goto :goto_4

    :cond_5
    invoke-interface {v5, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LNX0;

    :goto_4
    if-eqz v5, :cond_7

    :cond_6
    invoke-virtual {p0, p2}, LLX0;->u0(Landroidx/media3/common/Format;)I

    move-result v5

    invoke-virtual {v10, p2}, LmN;->f(Landroidx/media3/common/Format;)I

    move-result v11

    if-eqz v11, :cond_8

    invoke-static {v9, v8, v3, v5}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_7
    move v5, v1

    :cond_8
    iget-object v11, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v7, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_a

    invoke-virtual {v10, p2}, LmN;->f(Landroidx/media3/common/Format;)I

    move-result v7

    if-eqz v7, :cond_9

    goto :goto_5

    :cond_9
    return v2

    :cond_a
    :goto_5
    iget v7, p2, Landroidx/media3/common/Format;->channelCount:I

    iget v11, p2, Landroidx/media3/common/Format;->sampleRate:I

    invoke-static {v6, v7, v11}, Landroidx/media3/common/util/Util;->getPcmFormat(III)Landroidx/media3/common/Format;

    move-result-object v7

    invoke-virtual {v10, v7}, LmN;->f(Landroidx/media3/common/Format;)I

    move-result v7

    if-eqz v7, :cond_13

    invoke-static {p1, p2, v1, v10}, LLX0;->w0(LVX0;Landroidx/media3/common/Format;ZLmN;)LgG1;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_b

    return v2

    :cond_b
    if-nez v4, :cond_c

    invoke-static {v6, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_c
    invoke-virtual {p1, v1}, LgG1;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LNX0;

    invoke-virtual {v2, p2}, LNX0;->d(Landroidx/media3/common/Format;)Z

    move-result v4

    if-nez v4, :cond_e

    move v6, v0

    :goto_6
    iget v7, p1, LgG1;->d:I

    if-ge v6, v7, :cond_e

    invoke-virtual {p1, v6}, LgG1;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LNX0;

    invoke-virtual {v7, p2}, LNX0;->d(Landroidx/media3/common/Format;)Z

    move-result v10

    if-eqz v10, :cond_d

    move p1, v1

    move-object v2, v7

    goto :goto_7

    :cond_d
    add-int/lit8 v6, v6, 0x1

    goto :goto_6

    :cond_e
    move p1, v0

    move v0, v4

    :goto_7
    if-eqz v0, :cond_f

    goto :goto_8

    :cond_f
    const/4 v9, 0x3

    :goto_8
    if-eqz v0, :cond_10

    invoke-virtual {v2, p2}, LNX0;->e(Landroidx/media3/common/Format;)Z

    move-result p2

    if-eqz p2, :cond_10

    const/16 v8, 0x10

    :cond_10
    iget-boolean p2, v2, LNX0;->g:Z

    if-eqz p2, :cond_11

    const/16 p2, 0x40

    goto :goto_9

    :cond_11
    move p2, v1

    :goto_9
    if-eqz p1, :cond_12

    const/16 v1, 0x80

    :cond_12
    or-int p1, v9, v8

    or-int/2addr p1, v3

    or-int/2addr p1, p2

    or-int/2addr p1, v1

    or-int/2addr p1, v5

    return p1

    :cond_13
    return v2
.end method

.method public final r(JZ)V
    .locals 0

    invoke-super {p0, p1, p2, p3}, LUX0;->r(JZ)V

    iget-object p3, p0, LLX0;->G0:LmN;

    invoke-virtual {p3}, LmN;->d()V

    iput-wide p1, p0, LLX0;->M0:J

    const/4 p1, 0x0

    iput-boolean p1, p0, LLX0;->P0:Z

    const/4 p1, 0x1

    iput-boolean p1, p0, LLX0;->N0:Z

    return-void
.end method

.method public final s()V
    .locals 4

    iget-object v0, p0, LLX0;->G0:LmN;

    iget-object v0, v0, LmN;->y:LIj;

    if-eqz v0, :cond_4

    iget-object v1, v0, LIj;->b:Ljava/lang/Object;

    check-cast v1, Landroid/content/Context;

    iget-boolean v2, v0, LIj;->a:Z

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    iput-object v2, v0, LIj;->h:Ljava/lang/Object;

    sget v2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v3, 0x17

    if-lt v2, v3, :cond_1

    iget-object v2, v0, LIj;->e:Ljava/lang/Object;

    check-cast v2, LGj;

    if-eqz v2, :cond_1

    invoke-static {v1, v2}, LFj;->b(Landroid/content/Context;Landroid/media/AudioDeviceCallback;)V

    :cond_1
    iget-object v2, v0, LIj;->f:Ljava/lang/Object;

    check-cast v2, Llf;

    if-eqz v2, :cond_2

    invoke-virtual {v1, v2}, Landroid/content/Context;->unregisterReceiver(Landroid/content/BroadcastReceiver;)V

    :cond_2
    iget-object v1, v0, LIj;->g:Ljava/lang/Object;

    check-cast v1, LHj;

    if-eqz v1, :cond_3

    iget-object v2, v1, LHj;->a:Landroid/content/ContentResolver;

    invoke-virtual {v2, v1}, Landroid/content/ContentResolver;->unregisterContentObserver(Landroid/database/ContentObserver;)V

    :cond_3
    const/4 v1, 0x0

    iput-boolean v1, v0, LIj;->a:Z

    :cond_4
    :goto_0
    return-void
.end method

.method public final setPlaybackParameters(Landroidx/media3/common/PlaybackParameters;)V
    .locals 8

    iget-object v0, p0, LLX0;->G0:LmN;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Landroidx/media3/common/PlaybackParameters;

    iget v2, p1, Landroidx/media3/common/PlaybackParameters;->speed:F

    const v3, 0x3dcccccd    # 0.1f

    const/high16 v4, 0x41000000    # 8.0f

    invoke-static {v2, v3, v4}, Landroidx/media3/common/util/Util;->constrainValue(FFF)F

    move-result v2

    iget v5, p1, Landroidx/media3/common/PlaybackParameters;->pitch:F

    invoke-static {v5, v3, v4}, Landroidx/media3/common/util/Util;->constrainValue(FFF)F

    move-result v3

    invoke-direct {v1, v2, v3}, Landroidx/media3/common/PlaybackParameters;-><init>(FF)V

    iput-object v1, v0, LmN;->D:Landroidx/media3/common/PlaybackParameters;

    invoke-virtual {v0}, LmN;->t()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0}, LmN;->s()V

    return-void

    :cond_0
    new-instance v2, LgN;

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    move-object v3, p1

    invoke-direct/range {v2 .. v7}, LgN;-><init>(Landroidx/media3/common/PlaybackParameters;JJ)V

    invoke-virtual {v0}, LmN;->l()Z

    move-result p1

    if-eqz p1, :cond_1

    iput-object v2, v0, LmN;->B:LgN;

    return-void

    :cond_1
    iput-object v2, v0, LmN;->C:LgN;

    return-void
.end method

.method public final t()V
    .locals 5

    iget-object v0, p0, LLX0;->G0:LmN;

    const/4 v1, 0x0

    iput-boolean v1, p0, LLX0;->P0:Z

    const/4 v2, 0x0

    :try_start_0
    invoke-virtual {p0}, LUX0;->D()V

    invoke-virtual {p0}, LUX0;->i0()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    iget-object v3, p0, LUX0;->E:LoX;

    if-nez v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v3, v2}, LoX;->d(LrX;)V

    :goto_0
    iput-object v2, p0, LUX0;->E:LoX;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-boolean v2, p0, LLX0;->O0:Z

    if-eqz v2, :cond_1

    iput-boolean v1, p0, LLX0;->O0:Z

    invoke-virtual {v0}, LmN;->r()V

    :cond_1
    return-void

    :catchall_0
    move-exception v2

    goto :goto_1

    :catchall_1
    move-exception v3

    :try_start_2
    iget-object v4, p0, LUX0;->E:LoX;

    if-eqz v4, :cond_2

    invoke-interface {v4, v2}, LoX;->d(LrX;)V

    :cond_2
    iput-object v2, p0, LUX0;->E:LoX;

    throw v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    iget-boolean v3, p0, LLX0;->O0:Z

    if-eqz v3, :cond_3

    iput-boolean v1, p0, LLX0;->O0:Z

    invoke-virtual {v0}, LmN;->r()V

    :cond_3
    throw v2
.end method

.method public final u()V
    .locals 1

    iget-object v0, p0, LLX0;->G0:LmN;

    invoke-virtual {v0}, LmN;->o()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LLX0;->R0:Z

    return-void
.end method

.method public final u0(Landroidx/media3/common/Format;)I
    .locals 1

    iget-object v0, p0, LLX0;->G0:LmN;

    invoke-virtual {v0, p1}, LmN;->e(Landroidx/media3/common/Format;)LOj;

    move-result-object p1

    iget-boolean v0, p1, LOj;->a:Z

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-boolean v0, p1, LOj;->b:Z

    if-eqz v0, :cond_1

    const/16 v0, 0x600

    goto :goto_0

    :cond_1
    const/16 v0, 0x200

    :goto_0
    iget-boolean p1, p1, LOj;->c:Z

    if-eqz p1, :cond_2

    or-int/lit16 p1, v0, 0x800

    return p1

    :cond_2
    return v0
.end method

.method public final v()V
    .locals 6

    invoke-virtual {p0}, LLX0;->x0()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LLX0;->R0:Z

    iget-object v1, p0, LLX0;->G0:LmN;

    iput-boolean v0, v1, LmN;->Y:Z

    invoke-virtual {v1}, LmN;->l()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, v1, LmN;->i:Lbk;

    invoke-virtual {v0}, Lbk;->d()V

    iget-wide v2, v0, Lbk;->y:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v2, v4

    if-nez v2, :cond_0

    iget-object v0, v0, Lbk;->f:Lak;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lak;

    invoke-virtual {v0}, Lak;->a()V

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lbk;->b()J

    move-result-wide v2

    iput-wide v2, v0, Lbk;->A:J

    iget-object v0, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-static {v0}, LmN;->m(Landroid/media/AudioTrack;)Z

    move-result v0

    if-eqz v0, :cond_1

    :goto_0
    iget-object v0, v1, LmN;->w:Landroid/media/AudioTrack;

    invoke-virtual {v0}, Landroid/media/AudioTrack;->pause()V

    :cond_1
    return-void
.end method

.method public final v0(LNX0;Landroidx/media3/common/Format;)I
    .locals 1

    const-string v0, "OMX.google.raw.decoder"

    iget-object p1, p1, LNX0;->a:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget p1, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v0, 0x18

    if-ge p1, v0, :cond_1

    const/16 v0, 0x17

    if-ne p1, v0, :cond_0

    iget-object p1, p0, LLX0;->E0:Landroid/content/Context;

    invoke-static {p1}, Landroidx/media3/common/util/Util;->isTv(Landroid/content/Context;)Z

    move-result p1

    if-nez p1, :cond_1

    :cond_0
    const/4 p1, -0x1

    return p1

    :cond_1
    iget p1, p2, Landroidx/media3/common/Format;->maxInputSize:I

    return p1
.end method

.method public final x0()V
    .locals 10

    invoke-virtual {p0}, LLX0;->isEnded()Z

    move-result v0

    iget-object v1, p0, LLX0;->G0:LmN;

    iget-object v2, v1, LmN;->b:LHS;

    invoke-virtual {v1}, LmN;->l()Z

    move-result v3

    const-wide/high16 v4, -0x8000000000000000L

    if-eqz v3, :cond_4

    iget-boolean v3, v1, LmN;->N:Z

    if-eqz v3, :cond_0

    goto/16 :goto_2

    :cond_0
    iget-object v3, v1, LmN;->i:Lbk;

    invoke-virtual {v3, v0}, Lbk;->a(Z)J

    move-result-wide v6

    iget-object v0, v1, LmN;->u:LfN;

    invoke-virtual {v1}, LmN;->h()J

    move-result-wide v8

    iget v0, v0, LfN;->e:I

    invoke-static {v8, v9, v0}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v8

    invoke-static {v6, v7, v8, v9}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v6

    iget-object v0, v1, LmN;->j:Ljava/util/ArrayDeque;

    :goto_0
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->getFirst()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LgN;

    iget-wide v8, v3, LgN;->c:J

    cmp-long v3, v6, v8

    if-ltz v3, :cond_1

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->remove()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LgN;

    iput-object v3, v1, LmN;->C:LgN;

    goto :goto_0

    :cond_1
    iget-object v3, v1, LmN;->C:LgN;

    iget-wide v8, v3, LgN;->c:J

    sub-long v8, v6, v8

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-virtual {v2, v8, v9}, LHS;->getMediaDuration(J)J

    move-result-wide v6

    iget-object v0, v1, LmN;->C:LgN;

    iget-wide v8, v0, LgN;->b:J

    add-long/2addr v8, v6

    goto :goto_1

    :cond_2
    invoke-virtual {v0}, Ljava/util/ArrayDeque;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LgN;

    iget-wide v8, v0, LgN;->c:J

    sub-long/2addr v8, v6

    iget-object v3, v1, LmN;->C:LgN;

    iget-object v3, v3, LgN;->a:Landroidx/media3/common/PlaybackParameters;

    iget v3, v3, Landroidx/media3/common/PlaybackParameters;->speed:F

    invoke-static {v8, v9, v3}, Landroidx/media3/common/util/Util;->getMediaDurationForPlayoutDuration(JF)J

    move-result-wide v6

    iget-wide v8, v0, LgN;->b:J

    sub-long/2addr v8, v6

    :goto_1
    iget-object v0, v2, LHS;->b:Ljava/lang/Object;

    check-cast v0, LaU1;

    iget-wide v2, v0, LaU1;->i:J

    iget-object v0, v1, LmN;->u:LfN;

    iget v0, v0, LfN;->e:I

    invoke-static {v2, v3, v0}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v6

    add-long/2addr v6, v8

    iget-wide v8, v1, LmN;->j0:J

    cmp-long v0, v2, v8

    if-lez v0, :cond_5

    iget-object v0, v1, LmN;->u:LfN;

    sub-long v8, v2, v8

    iget v0, v0, LfN;->e:I

    invoke-static {v8, v9, v0}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v8

    iput-wide v2, v1, LmN;->j0:J

    iget-wide v2, v1, LmN;->k0:J

    add-long/2addr v2, v8

    iput-wide v2, v1, LmN;->k0:J

    iget-object v0, v1, LmN;->l0:Landroid/os/Handler;

    if-nez v0, :cond_3

    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v0, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, v1, LmN;->l0:Landroid/os/Handler;

    :cond_3
    iget-object v0, v1, LmN;->l0:Landroid/os/Handler;

    const/4 v2, 0x0

    invoke-virtual {v0, v2}, Landroid/os/Handler;->removeCallbacksAndMessages(Ljava/lang/Object;)V

    iget-object v0, v1, LmN;->l0:Landroid/os/Handler;

    new-instance v2, Lk5;

    const/16 v3, 0x18

    invoke-direct {v2, v1, v3}, Lk5;-><init>(Ljava/lang/Object;I)V

    const-wide/16 v8, 0x64

    invoke-virtual {v0, v2, v8, v9}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_3

    :cond_4
    :goto_2
    move-wide v6, v4

    :cond_5
    :goto_3
    cmp-long v0, v6, v4

    if-eqz v0, :cond_7

    iget-boolean v0, p0, LLX0;->N0:Z

    if-eqz v0, :cond_6

    goto :goto_4

    :cond_6
    iget-wide v0, p0, LLX0;->M0:J

    invoke-static {v0, v1, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v6

    :goto_4
    iput-wide v6, p0, LLX0;->M0:J

    const/4 v0, 0x0

    iput-boolean v0, p0, LLX0;->N0:Z

    :cond_7
    return-void
.end method
