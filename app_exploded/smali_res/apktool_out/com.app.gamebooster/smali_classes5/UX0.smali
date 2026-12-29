.class public abstract LUX0;
.super LIm;
.source "SourceFile"


# static fields
.field public static final D0:[B


# instance fields
.field public final A:LAd1;

.field public A0:LTX0;

.field public B:Landroidx/media3/common/Format;

.field public B0:J

.field public C:Landroidx/media3/common/Format;

.field public C0:Z

.field public D:LoX;

.field public E:LoX;

.field public F:LSG1;

.field public G:Landroid/media/MediaCrypto;

.field public final H:J

.field public I:F

.field public J:F

.field public K:LJX0;

.field public L:Landroidx/media3/common/Format;

.field public M:Landroid/media/MediaFormat;

.field public N:Z

.field public O:F

.field public P:Ljava/util/ArrayDeque;

.field public Q:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

.field public R:LNX0;

.field public S:I

.field public T:Z

.field public U:Z

.field public V:Z

.field public W:Z

.field public X:Z

.field public Y:Z

.field public Z:Z

.field public a0:Z

.field public b0:Z

.field public c0:J

.field public d0:I

.field public e0:I

.field public f0:Ljava/nio/ByteBuffer;

.field public g0:Z

.field public h0:Z

.field public i0:Z

.field public j0:Z

.field public k0:Z

.field public l0:Z

.field public m0:I

.field public n0:I

.field public o0:I

.field public p0:Z

.field public q0:Z

.field public final r:LIX0;

.field public r0:Z

.field public final s:LVX0;

.field public s0:J

.field public final t:F

.field public t0:J

.field public final u:LJM;

.field public u0:Z

.field public final v:LJM;

.field public v0:Z

.field public final w:LJM;

.field public w0:Z

.field public final x:Lnn;

.field public x0:Z

.field public final y:Landroid/media/MediaCodec$BufferInfo;

.field public y0:Landroidx/media3/exoplayer/ExoPlaybackException;

.field public final z:Ljava/util/ArrayDeque;

.field public z0:LIM;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x26

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, LUX0;->D0:[B

    return-void

    :array_0
    .array-data 1
        0x0t
        0x0t
        0x1t
        0x67t
        0x42t
        -0x40t
        0xbt
        -0x26t
        0x25t
        -0x70t
        0x0t
        0x0t
        0x1t
        0x68t
        -0x32t
        0xft
        0x13t
        0x20t
        0x0t
        0x0t
        0x1t
        0x65t
        -0x78t
        -0x7ct
        0xdt
        -0x32t
        0x71t
        0x18t
        -0x60t
        0x0t
        0x2ft
        -0x41t
        0x1ct
        0x31t
        -0x3dt
        0x27t
        0x5dt
        0x78t
    .end array-data
.end method

.method public constructor <init>(ILIX0;F)V
    .locals 3

    invoke-direct {p0, p1}, LIm;-><init>(I)V

    iput-object p2, p0, LUX0;->r:LIX0;

    sget-object p1, LVX0;->a:LVX0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LVX0;

    iput-object p1, p0, LUX0;->s:LVX0;

    iput p3, p0, LUX0;->t:F

    new-instance p1, LJM;

    const/4 p2, 0x0

    invoke-direct {p1, p2}, LJM;-><init>(I)V

    iput-object p1, p0, LUX0;->u:LJM;

    new-instance p1, LJM;

    invoke-direct {p1, p2}, LJM;-><init>(I)V

    iput-object p1, p0, LUX0;->v:LJM;

    new-instance p1, LJM;

    const/4 p3, 0x2

    invoke-direct {p1, p3}, LJM;-><init>(I)V

    iput-object p1, p0, LUX0;->w:LJM;

    new-instance p1, Lnn;

    invoke-direct {p1, p3}, LJM;-><init>(I)V

    const/16 v0, 0x20

    iput v0, p1, Lnn;->l:I

    iput-object p1, p0, LUX0;->x:Lnn;

    new-instance v0, Landroid/media/MediaCodec$BufferInfo;

    invoke-direct {v0}, Landroid/media/MediaCodec$BufferInfo;-><init>()V

    iput-object v0, p0, LUX0;->y:Landroid/media/MediaCodec$BufferInfo;

    const/high16 v0, 0x3f800000    # 1.0f

    iput v0, p0, LUX0;->I:F

    iput v0, p0, LUX0;->J:F

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LUX0;->H:J

    new-instance v2, Ljava/util/ArrayDeque;

    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v2, p0, LUX0;->z:Ljava/util/ArrayDeque;

    sget-object v2, LTX0;->e:LTX0;

    iput-object v2, p0, LUX0;->A0:LTX0;

    invoke-virtual {p1, p2}, LJM;->v(I)V

    iget-object p1, p1, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {}, Ljava/nio/ByteOrder;->nativeOrder()Ljava/nio/ByteOrder;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    new-instance p1, LAd1;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    sget-object v2, Landroidx/media3/common/audio/AudioProcessor;->EMPTY_BUFFER:Ljava/nio/ByteBuffer;

    iput-object v2, p1, LAd1;->c:Ljava/lang/Object;

    iput p2, p1, LAd1;->b:I

    iput p3, p1, LAd1;->a:I

    iput-object p1, p0, LUX0;->A:LAd1;

    const/high16 p1, -0x40800000    # -1.0f

    iput p1, p0, LUX0;->O:F

    iput p2, p0, LUX0;->S:I

    iput p2, p0, LUX0;->m0:I

    const/4 p1, -0x1

    iput p1, p0, LUX0;->d0:I

    iput p1, p0, LUX0;->e0:I

    iput-wide v0, p0, LUX0;->c0:J

    iput-wide v0, p0, LUX0;->s0:J

    iput-wide v0, p0, LUX0;->t0:J

    iput-wide v0, p0, LUX0;->B0:J

    iput p2, p0, LUX0;->n0:I

    iput p2, p0, LUX0;->o0:I

    new-instance p1, LIM;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LUX0;->z0:LIM;

    return-void
.end method


# virtual methods
.method public final A(JJ)Z
    .locals 24

    move-object/from16 v0, p0

    iget-boolean v1, v0, LUX0;->v0:Z

    const/4 v15, 0x1

    xor-int/2addr v1, v15

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v1, v0, LUX0;->x:Lnn;

    invoke-virtual {v1}, Lnn;->y()Z

    move-result v2

    const/4 v3, 0x4

    if-eqz v2, :cond_1

    iget-object v6, v1, LJM;->e:Ljava/nio/ByteBuffer;

    iget v7, v0, LUX0;->e0:I

    iget v9, v1, Lnn;->k:I

    iget-wide v10, v1, LJM;->g:J

    iget-wide v12, v0, LIm;->l:J

    iget-wide v4, v1, Lnn;->j:J

    invoke-virtual {v0, v12, v13, v4, v5}, LUX0;->S(JJ)Z

    move-result v12

    invoke-virtual {v1, v3}, LWi;->i(I)Z

    move-result v13

    iget-object v4, v0, LUX0;->C:Landroidx/media3/common/Format;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    move-object v14, v4

    check-cast v14, Landroidx/media3/common/Format;

    const/4 v5, 0x0

    const/4 v8, 0x0

    move-wide/from16 v3, p3

    move-object v15, v1

    move-wide/from16 v1, p1

    invoke-virtual/range {v0 .. v14}, LUX0;->g0(JJLJX0;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/Format;)Z

    move-result v1

    if-eqz v1, :cond_0

    iget-wide v1, v15, Lnn;->j:J

    invoke-virtual {v0, v1, v2}, LUX0;->b0(J)V

    invoke-virtual {v15}, Lnn;->t()V

    goto :goto_0

    :cond_0
    const/16 v16, 0x0

    goto/16 :goto_13

    :cond_1
    move-object v15, v1

    :goto_0
    iget-boolean v1, v0, LUX0;->u0:Z

    if-eqz v1, :cond_2

    const/4 v1, 0x1

    iput-boolean v1, v0, LUX0;->v0:Z

    const/4 v2, 0x0

    return v2

    :cond_2
    const/4 v2, 0x0

    iget-boolean v1, v0, LUX0;->j0:Z

    iget-object v3, v0, LUX0;->w:LJM;

    if-eqz v1, :cond_3

    invoke-virtual {v15, v3}, Lnn;->x(LJM;)Z

    move-result v1

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iput-boolean v2, v0, LUX0;->j0:Z

    :cond_3
    iget-boolean v1, v0, LUX0;->k0:Z

    if-eqz v1, :cond_6

    invoke-virtual {v15}, Lnn;->y()Z

    move-result v1

    if-eqz v1, :cond_5

    :cond_4
    :goto_1
    const/16 v17, 0x1

    goto/16 :goto_14

    :cond_5
    invoke-virtual {v0}, LUX0;->D()V

    iput-boolean v2, v0, LUX0;->k0:Z

    invoke-virtual {v0}, LUX0;->T()V

    iget-boolean v1, v0, LUX0;->i0:Z

    if-nez v1, :cond_6

    move/from16 v16, v2

    goto/16 :goto_13

    :cond_6
    iget-boolean v1, v0, LUX0;->u0:Z

    const/16 v17, 0x1

    xor-int/lit8 v1, v1, 0x1

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v1, v0, LIm;->c:Lgz2;

    invoke-virtual {v1}, Lgz2;->k()V

    invoke-virtual {v3}, LJM;->t()V

    :goto_2
    invoke-virtual {v3}, LJM;->t()V

    invoke-virtual {v0, v1, v3, v2}, LIm;->x(Lgz2;LJM;I)I

    move-result v4

    const/4 v5, -0x5

    if-eq v4, v5, :cond_21

    const/4 v5, -0x4

    if-eq v4, v5, :cond_8

    const/4 v1, -0x3

    if-ne v4, v1, :cond_7

    invoke-virtual {v0}, LIm;->o()Z

    move-result v1

    if-eqz v1, :cond_22

    iget-wide v3, v0, LUX0;->s0:J

    iput-wide v3, v0, LUX0;->t0:J

    goto/16 :goto_12

    :cond_7
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_8
    const/4 v4, 0x4

    invoke-virtual {v3, v4}, LWi;->i(I)Z

    move-result v5

    if-eqz v5, :cond_9

    const/4 v5, 0x1

    iput-boolean v5, v0, LUX0;->u0:Z

    iget-wide v3, v0, LUX0;->s0:J

    iput-wide v3, v0, LUX0;->t0:J

    goto/16 :goto_12

    :cond_9
    iget-wide v5, v0, LUX0;->s0:J

    iget-wide v7, v3, LJM;->g:J

    invoke-static {v5, v6, v7, v8}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    iput-wide v5, v0, LUX0;->s0:J

    invoke-virtual {v0}, LIm;->o()Z

    move-result v5

    if-nez v5, :cond_a

    iget-object v5, v0, LUX0;->v:LJM;

    const/high16 v6, 0x20000000

    invoke-virtual {v5, v6}, LWi;->i(I)Z

    move-result v5

    if-eqz v5, :cond_b

    :cond_a
    iget-wide v5, v0, LUX0;->s0:J

    iput-wide v5, v0, LUX0;->t0:J

    :cond_b
    iget-boolean v5, v0, LUX0;->w0:Z

    const/16 v6, 0x8

    const/16 v7, 0xff

    const/4 v8, 0x0

    const-string v9, "audio/opus"

    if-eqz v5, :cond_d

    iget-object v5, v0, LUX0;->B:Landroidx/media3/common/Format;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/media3/common/Format;

    iput-object v5, v0, LUX0;->C:Landroidx/media3/common/Format;

    iget-object v5, v5, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v5, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_c

    iget-object v5, v0, LUX0;->C:Landroidx/media3/common/Format;

    iget-object v5, v5, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_c

    iget-object v5, v0, LUX0;->C:Landroidx/media3/common/Format;

    iget-object v5, v5, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [B

    const/16 v10, 0xb

    aget-byte v10, v5, v10

    and-int/2addr v10, v7

    shl-int/2addr v10, v6

    const/16 v11, 0xa

    aget-byte v5, v5, v11

    and-int/2addr v5, v7

    or-int/2addr v5, v10

    iget-object v10, v0, LUX0;->C:Landroidx/media3/common/Format;

    invoke-static {v10}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroidx/media3/common/Format;

    invoke-virtual {v10}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v10

    invoke-virtual {v10, v5}, Landroidx/media3/common/Format$Builder;->setEncoderDelay(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v5

    iput-object v5, v0, LUX0;->C:Landroidx/media3/common/Format;

    :cond_c
    iget-object v5, v0, LUX0;->C:Landroidx/media3/common/Format;

    invoke-virtual {v0, v5, v8}, LUX0;->Z(Landroidx/media3/common/Format;Landroid/media/MediaFormat;)V

    iput-boolean v2, v0, LUX0;->w0:Z

    :cond_d
    invoke-virtual {v3}, LJM;->w()V

    iget-object v5, v0, LUX0;->C:Landroidx/media3/common/Format;

    if-eqz v5, :cond_1d

    iget-object v5, v5, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v5, v9}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1d

    const/high16 v5, 0x10000000

    invoke-virtual {v3, v5}, LWi;->i(I)Z

    move-result v5

    if-eqz v5, :cond_e

    iget-object v5, v0, LUX0;->C:Landroidx/media3/common/Format;

    iput-object v5, v3, LJM;->c:Landroidx/media3/common/Format;

    invoke-virtual {v0, v3}, LUX0;->Q(LJM;)V

    :cond_e
    iget-wide v9, v0, LIm;->l:J

    iget-wide v11, v3, LJM;->g:J

    sub-long/2addr v9, v11

    const-wide/32 v11, 0x13880

    cmp-long v5, v9, v11

    if-gtz v5, :cond_1d

    iget-object v5, v0, LUX0;->C:Landroidx/media3/common/Format;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/media3/common/Format;

    iget-object v5, v5, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    iget-object v9, v0, LUX0;->A:LAd1;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v10, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v10}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v10, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-virtual {v10}, Ljava/nio/Buffer;->limit()I

    move-result v10

    iget-object v11, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-virtual {v11}, Ljava/nio/Buffer;->position()I

    move-result v11

    sub-int/2addr v10, v11

    if-nez v10, :cond_f

    goto/16 :goto_f

    :cond_f
    iget v10, v9, LAd1;->a:I

    const/4 v11, 0x2

    if-ne v10, v11, :cond_11

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    const/4 v12, 0x1

    if-eq v10, v12, :cond_10

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    const/4 v12, 0x3

    if-ne v10, v12, :cond_11

    :cond_10
    invoke-interface {v5, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    move-object v8, v5

    check-cast v8, [B

    :cond_11
    iget-object v5, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-virtual {v5}, Ljava/nio/Buffer;->position()I

    move-result v10

    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    move-result v12

    sub-int v13, v12, v10

    add-int/lit16 v14, v13, 0xff

    div-int/2addr v14, v7

    add-int/lit8 v16, v14, 0x1b

    add-int v16, v16, v13

    iget v4, v9, LAd1;->a:I

    if-ne v4, v11, :cond_13

    if-eqz v8, :cond_12

    array-length v4, v8

    add-int/lit8 v4, v4, 0x1c

    goto :goto_3

    :cond_12
    const/16 v4, 0x2f

    :goto_3
    add-int/lit8 v18, v4, 0x2c

    add-int v16, v18, v16

    :goto_4
    move/from16 p1, v6

    move/from16 v6, v16

    goto :goto_5

    :cond_13
    move v4, v2

    goto :goto_4

    :goto_5
    iget-object v7, v9, LAd1;->c:Ljava/lang/Object;

    check-cast v7, Ljava/nio/ByteBuffer;

    invoke-virtual {v7}, Ljava/nio/Buffer;->capacity()I

    move-result v7

    if-ge v7, v6, :cond_14

    invoke-static {v6}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v6

    sget-object v7, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v6

    iput-object v6, v9, LAd1;->c:Ljava/lang/Object;

    goto :goto_6

    :cond_14
    iget-object v6, v9, LAd1;->c:Ljava/lang/Object;

    check-cast v6, Ljava/nio/ByteBuffer;

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    :goto_6
    iget-object v6, v9, LAd1;->c:Ljava/lang/Object;

    move-object/from16 v18, v6

    check-cast v18, Ljava/nio/ByteBuffer;

    iget v6, v9, LAd1;->a:I

    if-ne v6, v11, :cond_17

    if-eqz v8, :cond_16

    const/16 v22, 0x1

    const/16 v23, 0x1

    const-wide/16 v19, 0x0

    const/16 v21, 0x0

    invoke-static/range {v18 .. v23}, LAd1;->v(Ljava/nio/ByteBuffer;JIIZ)V

    move-object/from16 v6, v18

    array-length v11, v8

    move-object/from16 p4, v3

    int-to-long v2, v11

    shr-long v18, v2, p1

    const-wide/16 v20, 0x0

    cmp-long v11, v18, v20

    if-nez v11, :cond_15

    const/4 v11, 0x1

    goto :goto_7

    :cond_15
    const/4 v11, 0x0

    :goto_7
    const-string v7, "out of range: %s"

    invoke-static {v2, v3, v7, v11}, LCg2;->s(JLjava/lang/String;Z)V

    long-to-int v2, v2

    int-to-byte v2, v2

    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    invoke-virtual {v6, v8}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v3

    array-length v7, v8

    add-int/lit8 v7, v7, 0x1c

    const/4 v11, 0x0

    invoke-static {v2, v3, v7, v11}, Landroidx/media3/common/util/Util;->crc32([BIII)I

    move-result v2

    const/16 v3, 0x16

    invoke-virtual {v6, v3, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    array-length v2, v8

    add-int/lit8 v2, v2, 0x1c

    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    goto :goto_8

    :cond_16
    move-object/from16 p4, v3

    move-object/from16 v6, v18

    sget-object v2, LAd1;->d:[B

    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    :goto_8
    sget-object v2, LAd1;->e:[B

    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    const/4 v2, 0x0

    goto :goto_9

    :cond_17
    move-object/from16 p4, v3

    move-object/from16 v6, v18

    :goto_9
    invoke-virtual {v5, v2}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v3

    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    move-result v2

    const/4 v7, 0x1

    if-le v2, v7, :cond_18

    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v2

    goto :goto_a

    :cond_18
    const/4 v2, 0x0

    :goto_a
    invoke-static {v3, v2}, LpY0;->s(BB)J

    move-result-wide v2

    const-wide/32 v7, 0xbb80

    mul-long/2addr v2, v7

    const-wide/32 v7, 0xf4240

    div-long/2addr v2, v7

    long-to-int v2, v2

    iget v3, v9, LAd1;->b:I

    add-int/2addr v3, v2

    iput v3, v9, LAd1;->b:I

    int-to-long v2, v3

    iget v7, v9, LAd1;->a:I

    const/16 v23, 0x0

    move-wide/from16 v19, v2

    move-object/from16 v18, v6

    move/from16 v21, v7

    move/from16 v22, v14

    invoke-static/range {v18 .. v23}, LAd1;->v(Ljava/nio/ByteBuffer;JIIZ)V

    const/4 v2, 0x0

    :goto_b
    if-ge v2, v14, :cond_1a

    const/16 v3, 0xff

    if-lt v13, v3, :cond_19

    const/4 v7, -0x1

    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    add-int/lit16 v7, v13, -0xff

    move v13, v7

    goto :goto_c

    :cond_19
    int-to-byte v7, v13

    invoke-virtual {v6, v7}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    const/4 v13, 0x0

    :goto_c
    add-int/lit8 v2, v2, 0x1

    goto :goto_b

    :cond_1a
    :goto_d
    if-ge v10, v12, :cond_1b

    invoke-virtual {v5, v10}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v2

    invoke-virtual {v6, v2}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    add-int/lit8 v10, v10, 0x1

    goto :goto_d

    :cond_1b
    invoke-virtual {v5}, Ljava/nio/Buffer;->limit()I

    move-result v2

    invoke-virtual {v5, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    iget v2, v9, LAd1;->a:I

    const/4 v3, 0x2

    if-ne v2, v3, :cond_1c

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v3

    add-int/2addr v3, v4

    add-int/lit8 v3, v3, 0x2c

    invoke-virtual {v6}, Ljava/nio/Buffer;->limit()I

    move-result v5

    invoke-virtual {v6}, Ljava/nio/Buffer;->position()I

    move-result v7

    sub-int/2addr v5, v7

    const/4 v11, 0x0

    invoke-static {v2, v3, v5, v11}, Landroidx/media3/common/util/Util;->crc32([BIII)I

    move-result v2

    add-int/lit8 v4, v4, 0x42

    invoke-virtual {v6, v4, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    goto :goto_e

    :cond_1c
    const/4 v11, 0x0

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    invoke-virtual {v6}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v3

    invoke-virtual {v6}, Ljava/nio/Buffer;->limit()I

    move-result v4

    invoke-virtual {v6}, Ljava/nio/Buffer;->position()I

    move-result v5

    sub-int/2addr v4, v5

    invoke-static {v2, v3, v4, v11}, Landroidx/media3/common/util/Util;->crc32([BIII)I

    move-result v2

    const/16 v3, 0x16

    invoke-virtual {v6, v3, v2}, Ljava/nio/ByteBuffer;->putInt(II)Ljava/nio/ByteBuffer;

    :goto_e
    iget v2, v9, LAd1;->a:I

    const/16 v17, 0x1

    add-int/lit8 v2, v2, 0x1

    iput v2, v9, LAd1;->a:I

    iput-object v6, v9, LAd1;->c:Ljava/lang/Object;

    invoke-virtual/range {p4 .. p4}, LJM;->t()V

    iget-object v2, v9, LAd1;->c:Ljava/lang/Object;

    check-cast v2, Ljava/nio/ByteBuffer;

    invoke-virtual {v2}, Ljava/nio/Buffer;->remaining()I

    move-result v2

    move-object/from16 v3, p4

    invoke-virtual {v3, v2}, LJM;->v(I)V

    iget-object v2, v3, LJM;->e:Ljava/nio/ByteBuffer;

    iget-object v4, v9, LAd1;->c:Ljava/lang/Object;

    check-cast v4, Ljava/nio/ByteBuffer;

    invoke-virtual {v2, v4}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    invoke-virtual {v3}, LJM;->w()V

    :cond_1d
    :goto_f
    invoke-virtual {v15}, Lnn;->y()Z

    move-result v2

    if-nez v2, :cond_1e

    goto :goto_10

    :cond_1e
    iget-wide v4, v0, LIm;->l:J

    iget-wide v6, v15, Lnn;->j:J

    invoke-virtual {v0, v4, v5, v6, v7}, LUX0;->S(JJ)Z

    move-result v2

    iget-wide v6, v3, LJM;->g:J

    invoke-virtual {v0, v4, v5, v6, v7}, LUX0;->S(JJ)Z

    move-result v4

    if-ne v2, v4, :cond_1f

    :goto_10
    invoke-virtual {v15, v3}, Lnn;->x(LJM;)Z

    move-result v2

    if-nez v2, :cond_20

    :cond_1f
    const/4 v12, 0x1

    goto :goto_11

    :cond_20
    const/4 v2, 0x0

    goto/16 :goto_2

    :goto_11
    iput-boolean v12, v0, LUX0;->j0:Z

    goto :goto_12

    :cond_21
    invoke-virtual {v0, v1}, LUX0;->Y(Lgz2;)LLM;

    :cond_22
    :goto_12
    invoke-virtual {v15}, Lnn;->y()Z

    move-result v1

    if-eqz v1, :cond_23

    invoke-virtual {v15}, LJM;->w()V

    :cond_23
    invoke-virtual {v15}, Lnn;->y()Z

    move-result v1

    if-nez v1, :cond_4

    iget-boolean v1, v0, LUX0;->u0:Z

    if-nez v1, :cond_4

    iget-boolean v1, v0, LUX0;->k0:Z

    if-eqz v1, :cond_0

    goto/16 :goto_1

    :goto_13
    return v16

    :goto_14
    return v17
.end method

.method public abstract B(LNX0;Landroidx/media3/common/Format;Landroidx/media3/common/Format;)LLM;
.end method

.method public C(Ljava/lang/IllegalStateException;LNX0;)Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;
    .locals 1

    new-instance v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    invoke-direct {v0, p1, p2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;-><init>(Ljava/lang/IllegalStateException;LNX0;)V

    return-object v0
.end method

.method public final D()V
    .locals 3

    const/4 v0, 0x0

    iput-boolean v0, p0, LUX0;->k0:Z

    iget-object v1, p0, LUX0;->x:Lnn;

    invoke-virtual {v1}, Lnn;->t()V

    iget-object v1, p0, LUX0;->w:LJM;

    invoke-virtual {v1}, LJM;->t()V

    iput-boolean v0, p0, LUX0;->j0:Z

    iput-boolean v0, p0, LUX0;->i0:Z

    iget-object v1, p0, LUX0;->A:LAd1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, Landroidx/media3/common/audio/AudioProcessor;->EMPTY_BUFFER:Ljava/nio/ByteBuffer;

    iput-object v2, v1, LAd1;->c:Ljava/lang/Object;

    iput v0, v1, LAd1;->b:I

    const/4 v0, 0x2

    iput v0, v1, LAd1;->a:I

    return-void
.end method

.method public final E()Z
    .locals 2

    iget-boolean v0, p0, LUX0;->p0:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    iput v1, p0, LUX0;->n0:I

    iget-boolean v0, p0, LUX0;->U:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, LUX0;->W:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    iput v0, p0, LUX0;->o0:I

    return v1

    :cond_1
    :goto_0
    const/4 v0, 0x3

    iput v0, p0, LUX0;->o0:I

    const/4 v0, 0x0

    return v0

    :cond_2
    invoke-virtual {p0}, LUX0;->s0()V

    return v1
.end method

.method public final F(JJ)Z
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, LUX0;->K:LJX0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v5, v1

    check-cast v5, LJX0;

    iget v1, v0, LUX0;->e0:I

    const/4 v15, 0x1

    const/4 v2, 0x0

    iget-object v3, v0, LUX0;->y:Landroid/media/MediaCodec$BufferInfo;

    if-ltz v1, :cond_0

    goto/16 :goto_3

    :cond_0
    iget-boolean v1, v0, LUX0;->X:Z

    if-eqz v1, :cond_2

    iget-boolean v1, v0, LUX0;->q0:Z

    if-eqz v1, :cond_2

    :try_start_0
    invoke-interface {v5, v3}, LJX0;->k(Landroid/media/MediaCodec$BufferInfo;)I

    move-result v1
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    invoke-virtual {v0}, LUX0;->f0()V

    iget-boolean v1, v0, LUX0;->v0:Z

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LUX0;->i0()V

    :cond_1
    move/from16 v16, v2

    goto/16 :goto_6

    :cond_2
    invoke-interface {v5, v3}, LJX0;->k(Landroid/media/MediaCodec$BufferInfo;)I

    move-result v1

    :goto_0
    if-gez v1, :cond_6

    const/4 v3, -0x2

    if-ne v1, v3, :cond_4

    iput-boolean v15, v0, LUX0;->r0:Z

    iget-object v1, v0, LUX0;->K:LJX0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJX0;

    invoke-interface {v1}, LJX0;->e()Landroid/media/MediaFormat;

    move-result-object v1

    iget v2, v0, LUX0;->S:I

    if-eqz v2, :cond_3

    const-string v2, "width"

    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v2

    const/16 v3, 0x20

    if-ne v2, v3, :cond_3

    const-string v2, "height"

    invoke-virtual {v1, v2}, Landroid/media/MediaFormat;->getInteger(Ljava/lang/String;)I

    move-result v2

    if-ne v2, v3, :cond_3

    iput-boolean v15, v0, LUX0;->a0:Z

    return v15

    :cond_3
    iput-object v1, v0, LUX0;->M:Landroid/media/MediaFormat;

    iput-boolean v15, v0, LUX0;->N:Z

    return v15

    :cond_4
    iget-boolean v1, v0, LUX0;->b0:Z

    if-eqz v1, :cond_1

    iget-boolean v1, v0, LUX0;->u0:Z

    if-nez v1, :cond_5

    iget v1, v0, LUX0;->n0:I

    const/4 v3, 0x2

    if-ne v1, v3, :cond_1

    :cond_5
    invoke-virtual {v0}, LUX0;->f0()V

    return v2

    :cond_6
    iget-boolean v4, v0, LUX0;->a0:Z

    if-eqz v4, :cond_7

    iput-boolean v2, v0, LUX0;->a0:Z

    invoke-interface {v5, v1, v2}, LJX0;->l(IZ)V

    return v15

    :cond_7
    iget v4, v3, Landroid/media/MediaCodec$BufferInfo;->size:I

    if-nez v4, :cond_8

    iget v4, v3, Landroid/media/MediaCodec$BufferInfo;->flags:I

    and-int/lit8 v4, v4, 0x4

    if-eqz v4, :cond_8

    invoke-virtual {v0}, LUX0;->f0()V

    return v2

    :cond_8
    iput v1, v0, LUX0;->e0:I

    invoke-interface {v5, v1}, LJX0;->m(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    iput-object v1, v0, LUX0;->f0:Ljava/nio/ByteBuffer;

    if-eqz v1, :cond_9

    iget v4, v3, Landroid/media/MediaCodec$BufferInfo;->offset:I

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    iget-object v1, v0, LUX0;->f0:Ljava/nio/ByteBuffer;

    iget v4, v3, Landroid/media/MediaCodec$BufferInfo;->offset:I

    iget v6, v3, Landroid/media/MediaCodec$BufferInfo;->size:I

    add-int/2addr v4, v6

    invoke-virtual {v1, v4}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    :cond_9
    iget-boolean v1, v0, LUX0;->Y:Z

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v1, :cond_a

    iget-wide v8, v3, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    const-wide/16 v10, 0x0

    cmp-long v1, v8, v10

    if-nez v1, :cond_a

    iget v1, v3, Landroid/media/MediaCodec$BufferInfo;->flags:I

    and-int/lit8 v1, v1, 0x4

    if-eqz v1, :cond_a

    iget-wide v8, v0, LUX0;->s0:J

    cmp-long v1, v8, v6

    if-eqz v1, :cond_a

    iget-wide v8, v0, LUX0;->t0:J

    iput-wide v8, v3, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    :cond_a
    iget-wide v8, v3, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    iget-wide v10, v0, LIm;->l:J

    cmp-long v1, v8, v10

    if-gez v1, :cond_b

    move v1, v15

    goto :goto_1

    :cond_b
    move v1, v2

    :goto_1
    iput-boolean v1, v0, LUX0;->g0:Z

    iget-wide v10, v0, LUX0;->t0:J

    cmp-long v1, v10, v6

    if-eqz v1, :cond_c

    cmp-long v1, v10, v8

    if-gtz v1, :cond_c

    move v1, v15

    goto :goto_2

    :cond_c
    move v1, v2

    :goto_2
    iput-boolean v1, v0, LUX0;->h0:Z

    invoke-virtual {v0, v8, v9}, LUX0;->t0(J)V

    :goto_3
    iget-boolean v1, v0, LUX0;->X:Z

    if-eqz v1, :cond_d

    iget-boolean v1, v0, LUX0;->q0:Z

    if-eqz v1, :cond_d

    :try_start_1
    iget-object v6, v0, LUX0;->f0:Ljava/nio/ByteBuffer;

    iget v7, v0, LUX0;->e0:I

    iget v8, v3, Landroid/media/MediaCodec$BufferInfo;->flags:I

    iget-wide v10, v3, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    iget-boolean v12, v0, LUX0;->g0:Z

    iget-boolean v13, v0, LUX0;->h0:Z

    iget-object v1, v0, LUX0;->C:Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v14, v1

    check-cast v14, Landroidx/media3/common/Format;
    :try_end_1
    .catch Ljava/lang/IllegalStateException; {:try_start_1 .. :try_end_1} :catch_1

    const/4 v9, 0x1

    move/from16 v16, v2

    move/from16 v17, v15

    move-wide/from16 v1, p1

    move-object v15, v3

    move-wide/from16 v3, p3

    :try_start_2
    invoke-virtual/range {v0 .. v14}, LUX0;->g0(JJLJX0;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/Format;)Z

    move-result v1
    :try_end_2
    .catch Ljava/lang/IllegalStateException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_4

    :catch_1
    move/from16 v16, v2

    :catch_2
    invoke-virtual {v0}, LUX0;->f0()V

    iget-boolean v1, v0, LUX0;->v0:Z

    if-eqz v1, :cond_10

    invoke-virtual {v0}, LUX0;->i0()V

    goto :goto_6

    :cond_d
    move/from16 v16, v2

    move/from16 v17, v15

    move-object v15, v3

    iget-object v6, v0, LUX0;->f0:Ljava/nio/ByteBuffer;

    iget v7, v0, LUX0;->e0:I

    iget v8, v15, Landroid/media/MediaCodec$BufferInfo;->flags:I

    iget-wide v10, v15, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    iget-boolean v12, v0, LUX0;->g0:Z

    iget-boolean v13, v0, LUX0;->h0:Z

    iget-object v1, v0, LUX0;->C:Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    move-object v14, v1

    check-cast v14, Landroidx/media3/common/Format;

    const/4 v9, 0x1

    move-wide/from16 v1, p1

    move-wide/from16 v3, p3

    invoke-virtual/range {v0 .. v14}, LUX0;->g0(JJLJX0;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/Format;)Z

    move-result v1

    :goto_4
    if-eqz v1, :cond_10

    iget-wide v1, v15, Landroid/media/MediaCodec$BufferInfo;->presentationTimeUs:J

    invoke-virtual {v0, v1, v2}, LUX0;->b0(J)V

    iget v1, v15, Landroid/media/MediaCodec$BufferInfo;->flags:I

    and-int/lit8 v1, v1, 0x4

    if-eqz v1, :cond_e

    move/from16 v2, v17

    goto :goto_5

    :cond_e
    move/from16 v2, v16

    :goto_5
    const/4 v1, -0x1

    iput v1, v0, LUX0;->e0:I

    const/4 v1, 0x0

    iput-object v1, v0, LUX0;->f0:Ljava/nio/ByteBuffer;

    if-nez v2, :cond_f

    return v17

    :cond_f
    invoke-virtual {v0}, LUX0;->f0()V

    :cond_10
    :goto_6
    return v16
.end method

.method public final G()Z
    .locals 22

    move-object/from16 v1, p0

    iget-object v0, v1, LUX0;->K:LJX0;

    const/4 v2, 0x0

    if-eqz v0, :cond_20

    iget v3, v1, LUX0;->n0:I

    const/4 v4, 0x2

    if-eq v3, v4, :cond_20

    iget-boolean v3, v1, LUX0;->u0:Z

    if-eqz v3, :cond_0

    goto/16 :goto_8

    :cond_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v5, v0

    check-cast v5, LJX0;

    iget v0, v1, LUX0;->d0:I

    iget-object v3, v1, LUX0;->v:LJM;

    if-gez v0, :cond_2

    invoke-interface {v5}, LJX0;->j()I

    move-result v0

    iput v0, v1, LUX0;->d0:I

    if-gez v0, :cond_1

    goto/16 :goto_8

    :cond_1
    invoke-interface {v5, v0}, LJX0;->g(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    iput-object v0, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-virtual {v3}, LJM;->t()V

    :cond_2
    iget v0, v1, LUX0;->n0:I

    const/4 v11, 0x0

    const/4 v12, -0x1

    const/4 v13, 0x1

    if-ne v0, v13, :cond_4

    iget-boolean v0, v1, LUX0;->b0:Z

    if-eqz v0, :cond_3

    goto :goto_0

    :cond_3
    iput-boolean v13, v1, LUX0;->q0:Z

    iget v6, v1, LUX0;->d0:I

    const-wide/16 v9, 0x0

    const/4 v8, 0x4

    const/4 v7, 0x0

    invoke-interface/range {v5 .. v10}, LJX0;->c(IIIJ)V

    iput v12, v1, LUX0;->d0:I

    iput-object v11, v3, LJM;->e:Ljava/nio/ByteBuffer;

    :goto_0
    iput v4, v1, LUX0;->n0:I

    return v2

    :cond_4
    iget-boolean v0, v1, LUX0;->Z:Z

    if-eqz v0, :cond_5

    iput-boolean v2, v1, LUX0;->Z:Z

    iget-object v0, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    sget-object v2, LUX0;->D0:[B

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    iget v6, v1, LUX0;->d0:I

    const-wide/16 v9, 0x0

    const/4 v8, 0x0

    const/16 v7, 0x26

    invoke-interface/range {v5 .. v10}, LJX0;->c(IIIJ)V

    iput v12, v1, LUX0;->d0:I

    iput-object v11, v3, LJM;->e:Ljava/nio/ByteBuffer;

    iput-boolean v13, v1, LUX0;->p0:Z

    return v13

    :cond_5
    iget v0, v1, LUX0;->m0:I

    if-ne v0, v13, :cond_7

    move v0, v2

    :goto_1
    iget-object v6, v1, LUX0;->L:Landroidx/media3/common/Format;

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroidx/media3/common/Format;

    iget-object v6, v6, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->size()I

    move-result v6

    if-ge v0, v6, :cond_6

    iget-object v6, v1, LUX0;->L:Landroidx/media3/common/Format;

    iget-object v6, v6, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-interface {v6, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [B

    iget-object v7, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/nio/ByteBuffer;

    invoke-virtual {v7, v6}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_6
    iput v4, v1, LUX0;->m0:I

    :cond_7
    iget-object v0, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v0

    iget-object v6, v1, LIm;->c:Lgz2;

    invoke-virtual {v6}, Lgz2;->k()V

    :try_start_0
    invoke-virtual {v1, v6, v3, v2}, LIm;->x(Lgz2;LJM;I)I

    move-result v7
    :try_end_0
    .catch Landroidx/media3/decoder/DecoderInputBuffer$InsufficientCapacityException; {:try_start_0 .. :try_end_0} :catch_2

    const/4 v8, -0x3

    if-ne v7, v8, :cond_8

    invoke-virtual {v1}, LIm;->o()Z

    move-result v0

    if-eqz v0, :cond_20

    iget-wide v3, v1, LUX0;->s0:J

    iput-wide v3, v1, LUX0;->t0:J

    return v2

    :cond_8
    const/4 v8, -0x5

    if-ne v7, v8, :cond_a

    iget v0, v1, LUX0;->m0:I

    if-ne v0, v4, :cond_9

    invoke-virtual {v3}, LJM;->t()V

    iput v13, v1, LUX0;->m0:I

    :cond_9
    invoke-virtual {v1, v6}, LUX0;->Y(Lgz2;)LLM;

    return v13

    :cond_a
    const/4 v6, 0x4

    invoke-virtual {v3, v6}, LWi;->i(I)Z

    move-result v6

    if-eqz v6, :cond_e

    iget-wide v6, v1, LUX0;->s0:J

    iput-wide v6, v1, LUX0;->t0:J

    iget v0, v1, LUX0;->m0:I

    if-ne v0, v4, :cond_b

    invoke-virtual {v3}, LJM;->t()V

    iput v13, v1, LUX0;->m0:I

    :cond_b
    iput-boolean v13, v1, LUX0;->u0:Z

    iget-boolean v0, v1, LUX0;->p0:Z

    if-nez v0, :cond_c

    invoke-virtual {v1}, LUX0;->f0()V

    return v2

    :cond_c
    :try_start_1
    iget-boolean v0, v1, LUX0;->b0:Z

    if-eqz v0, :cond_d

    goto/16 :goto_8

    :cond_d
    iput-boolean v13, v1, LUX0;->q0:Z

    iget v6, v1, LUX0;->d0:I

    const-wide/16 v9, 0x0

    const/4 v8, 0x4

    const/4 v7, 0x0

    invoke-interface/range {v5 .. v10}, LJX0;->c(IIIJ)V

    iput v12, v1, LUX0;->d0:I

    iput-object v11, v3, LJM;->e:Ljava/nio/ByteBuffer;
    :try_end_1
    .catch Landroid/media/MediaCodec$CryptoException; {:try_start_1 .. :try_end_1} :catch_0

    return v2

    :catch_0
    move-exception v0

    iget-object v3, v1, LUX0;->B:Landroidx/media3/common/Format;

    invoke-virtual {v0}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    move-result v4

    invoke-static {v4}, Landroidx/media3/common/util/Util;->getErrorCodeForMediaDrmErrorCode(I)I

    move-result v4

    invoke-virtual {v1, v0, v3, v2, v4}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0

    :cond_e
    iget-boolean v6, v1, LUX0;->p0:Z

    if-nez v6, :cond_f

    invoke-virtual {v3, v13}, LWi;->i(I)Z

    move-result v6

    if-nez v6, :cond_f

    invoke-virtual {v3}, LJM;->t()V

    iget v0, v1, LUX0;->m0:I

    if-ne v0, v4, :cond_17

    iput v13, v1, LUX0;->m0:I

    return v13

    :cond_f
    const/high16 v4, 0x40000000    # 2.0f

    invoke-virtual {v3, v4}, LWi;->i(I)Z

    move-result v4

    if-eqz v4, :cond_12

    iget-object v6, v3, LJM;->d:LJH;

    if-nez v0, :cond_10

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_2

    :cond_10
    iget-object v7, v6, LJH;->d:[I

    if-nez v7, :cond_11

    new-array v7, v13, [I

    iput-object v7, v6, LJH;->d:[I

    iget-object v8, v6, LJH;->i:Landroid/media/MediaCodec$CryptoInfo;

    iput-object v7, v8, Landroid/media/MediaCodec$CryptoInfo;->numBytesOfClearData:[I

    :cond_11
    iget-object v6, v6, LJH;->d:[I

    aget v7, v6, v2

    add-int/2addr v7, v0

    aput v7, v6, v2

    :cond_12
    :goto_2
    iget-boolean v0, v1, LUX0;->T:Z

    if-eqz v0, :cond_19

    if-nez v4, :cond_19

    iget-object v0, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v6

    move v7, v2

    move v8, v7

    :goto_3
    add-int/lit8 v9, v7, 0x1

    if-ge v9, v6, :cond_16

    invoke-virtual {v0, v7}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v10

    and-int/lit16 v10, v10, 0xff

    const/4 v14, 0x3

    if-ne v8, v14, :cond_13

    if-ne v10, v13, :cond_14

    invoke-virtual {v0, v9}, Ljava/nio/ByteBuffer;->get(I)B

    move-result v15

    and-int/lit8 v15, v15, 0x1f

    move/from16 v16, v14

    const/4 v14, 0x7

    if-ne v15, v14, :cond_14

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->duplicate()Ljava/nio/ByteBuffer;

    move-result-object v8

    add-int/lit8 v7, v7, -0x3

    invoke-virtual {v8, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v8, v6}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v0, v8}, Ljava/nio/ByteBuffer;->put(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    goto :goto_4

    :cond_13
    if-nez v10, :cond_14

    add-int/lit8 v8, v8, 0x1

    :cond_14
    if-eqz v10, :cond_15

    move v8, v2

    :cond_15
    move v7, v9

    goto :goto_3

    :cond_16
    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->clear()Ljava/nio/Buffer;

    :goto_4
    iget-object v0, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/Buffer;->position()I

    move-result v0

    if-nez v0, :cond_18

    :cond_17
    return v13

    :cond_18
    iput-boolean v2, v1, LUX0;->T:Z

    :cond_19
    iget-wide v6, v3, LJM;->g:J

    iget-boolean v0, v1, LUX0;->w0:Z

    if-eqz v0, :cond_1b

    iget-object v0, v1, LUX0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_1a

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peekLast()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTX0;

    iget-object v0, v0, LTX0;->d:Landroidx/media3/common/util/TimedValueQueue;

    iget-object v8, v1, LUX0;->B:Landroidx/media3/common/Format;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/media3/common/Format;

    invoke-virtual {v0, v6, v7, v8}, Landroidx/media3/common/util/TimedValueQueue;->add(JLjava/lang/Object;)V

    goto :goto_5

    :cond_1a
    iget-object v0, v1, LUX0;->A0:LTX0;

    iget-object v0, v0, LTX0;->d:Landroidx/media3/common/util/TimedValueQueue;

    iget-object v8, v1, LUX0;->B:Landroidx/media3/common/Format;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/media3/common/Format;

    invoke-virtual {v0, v6, v7, v8}, Landroidx/media3/common/util/TimedValueQueue;->add(JLjava/lang/Object;)V

    :goto_5
    iput-boolean v2, v1, LUX0;->w0:Z

    :cond_1b
    iget-wide v8, v1, LUX0;->s0:J

    invoke-static {v8, v9, v6, v7}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v8

    iput-wide v8, v1, LUX0;->s0:J

    invoke-virtual {v1}, LIm;->o()Z

    move-result v0

    if-nez v0, :cond_1c

    const/high16 v0, 0x20000000

    invoke-virtual {v3, v0}, LWi;->i(I)Z

    move-result v0

    if-eqz v0, :cond_1d

    :cond_1c
    iget-wide v8, v1, LUX0;->s0:J

    iput-wide v8, v1, LUX0;->t0:J

    :cond_1d
    invoke-virtual {v3}, LJM;->w()V

    const/high16 v0, 0x10000000

    invoke-virtual {v3, v0}, LWi;->i(I)Z

    move-result v0

    if-eqz v0, :cond_1e

    invoke-virtual {v1, v3}, LUX0;->Q(LJM;)V

    :cond_1e
    invoke-virtual {v1, v3}, LUX0;->d0(LJM;)V

    invoke-virtual {v1, v3}, LUX0;->K(LJM;)I

    move-result v17

    if-eqz v4, :cond_1f

    :try_start_2
    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v14, v0

    check-cast v14, LJX0;

    iget v15, v1, LUX0;->d0:I

    iget-object v0, v3, LJM;->d:LJH;

    move-object/from16 v16, v0

    move/from16 v19, v17

    move-wide/from16 v17, v6

    invoke-interface/range {v14 .. v19}, LJX0;->a(ILJH;JI)V

    goto :goto_6

    :catch_1
    move-exception v0

    goto :goto_7

    :cond_1f
    move/from16 v19, v17

    move-wide/from16 v17, v6

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v14, v0

    check-cast v14, LJX0;

    iget v15, v1, LUX0;->d0:I

    iget-object v0, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    move-result v16

    move-wide/from16 v20, v17

    move/from16 v17, v19

    move-wide/from16 v18, v20

    invoke-interface/range {v14 .. v19}, LJX0;->c(IIIJ)V
    :try_end_2
    .catch Landroid/media/MediaCodec$CryptoException; {:try_start_2 .. :try_end_2} :catch_1

    :goto_6
    iput v12, v1, LUX0;->d0:I

    iput-object v11, v3, LJM;->e:Ljava/nio/ByteBuffer;

    iput-boolean v13, v1, LUX0;->p0:Z

    iput v2, v1, LUX0;->m0:I

    iget-object v0, v1, LUX0;->z0:LIM;

    iget v2, v0, LIM;->c:I

    add-int/2addr v2, v13

    iput v2, v0, LIM;->c:I

    return v13

    :goto_7
    iget-object v3, v1, LUX0;->B:Landroidx/media3/common/Format;

    invoke-virtual {v0}, Landroid/media/MediaCodec$CryptoException;->getErrorCode()I

    move-result v4

    invoke-static {v4}, Landroidx/media3/common/util/Util;->getErrorCodeForMediaDrmErrorCode(I)I

    move-result v4

    invoke-virtual {v1, v0, v3, v2, v4}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0

    :catch_2
    move-exception v0

    invoke-virtual {v1, v0}, LUX0;->V(Ljava/lang/Exception;)V

    invoke-virtual {v1, v2}, LUX0;->h0(I)Z

    invoke-virtual {v1}, LUX0;->H()V

    return v13

    :cond_20
    :goto_8
    return v2
.end method

.method public final H()V
    .locals 1

    :try_start_0
    iget-object v0, p0, LUX0;->K:LJX0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJX0;

    invoke-interface {v0}, LJX0;->flush()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0}, LUX0;->k0()V

    return-void

    :catchall_0
    move-exception v0

    invoke-virtual {p0}, LUX0;->k0()V

    throw v0
.end method

.method public final I()Z
    .locals 5

    iget-object v0, p0, LUX0;->K:LJX0;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return v1

    :cond_0
    iget v0, p0, LUX0;->o0:I

    const/4 v2, 0x3

    const/4 v3, 0x1

    if-eq v0, v2, :cond_5

    iget-boolean v2, p0, LUX0;->U:Z

    if-nez v2, :cond_5

    iget-boolean v2, p0, LUX0;->V:Z

    if-eqz v2, :cond_1

    iget-boolean v2, p0, LUX0;->r0:Z

    if-eqz v2, :cond_5

    :cond_1
    iget-boolean v2, p0, LUX0;->W:Z

    if-eqz v2, :cond_2

    iget-boolean v2, p0, LUX0;->q0:Z

    if-eqz v2, :cond_2

    goto :goto_2

    :cond_2
    const/4 v2, 0x2

    if-ne v0, v2, :cond_4

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v2, 0x17

    if-lt v0, v2, :cond_3

    move v4, v3

    goto :goto_0

    :cond_3
    move v4, v1

    :goto_0
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    if-lt v0, v2, :cond_4

    :try_start_0
    invoke-virtual {p0}, LUX0;->s0()V
    :try_end_0
    .catch Landroidx/media3/exoplayer/ExoPlaybackException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    const-string v1, "MediaCodecRenderer"

    const-string v2, "Failed to update the DRM session, releasing the codec instead."

    invoke-static {v1, v2, v0}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {p0}, LUX0;->i0()V

    return v3

    :cond_4
    :goto_1
    invoke-virtual {p0}, LUX0;->H()V

    return v1

    :cond_5
    :goto_2
    invoke-virtual {p0}, LUX0;->i0()V

    return v3
.end method

.method public final J(Z)Ljava/util/List;
    .locals 4

    iget-object v0, p0, LUX0;->B:Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Format;

    iget-object v1, p0, LUX0;->s:LVX0;

    invoke-virtual {p0, v1, v0, p1}, LUX0;->N(LVX0;Landroidx/media3/common/Format;Z)Ljava/util/ArrayList;

    move-result-object v2

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_1

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    invoke-virtual {p0, v1, v0, p1}, LUX0;->N(LVX0;Landroidx/media3/common/Format;Z)Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Drm session requires secure decoder for "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", but no secure decoder available. Trying to proceed with "

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "."

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "MediaCodecRenderer"

    invoke-static {v1, v0}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object p1

    :cond_1
    return-object v2
.end method

.method public K(LJM;)I
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public L()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

.method public abstract M(F[Landroidx/media3/common/Format;)F
.end method

.method public abstract N(LVX0;Landroidx/media3/common/Format;Z)Ljava/util/ArrayList;
.end method

.method public O(JJ)J
    .locals 0

    const-wide/16 p1, 0x2710

    return-wide p1
.end method

.method public abstract P(LNX0;Landroidx/media3/common/Format;Landroid/media/MediaCrypto;F)LHX0;
.end method

.method public abstract Q(LJM;)V
.end method

.method public final R(LNX0;Landroid/media/MediaCrypto;)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    const-string v2, "createCodec:"

    iget-object v3, v1, LUX0;->B:Landroidx/media3/common/Format;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/common/Format;

    iget-object v6, v0, LNX0;->a:Ljava/lang/String;

    sget v4, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/high16 v5, -0x40800000    # -1.0f

    const/16 v7, 0x17

    if-ge v4, v7, :cond_0

    move v8, v5

    goto :goto_0

    :cond_0
    iget v8, v1, LUX0;->J:F

    iget-object v9, v1, LIm;->j:[Landroidx/media3/common/Format;

    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, [Landroidx/media3/common/Format;

    invoke-virtual {v1, v8, v9}, LUX0;->M(F[Landroidx/media3/common/Format;)F

    move-result v8

    :goto_0
    iget v9, v1, LUX0;->t:F

    cmpg-float v9, v8, v9

    if-gtz v9, :cond_1

    goto :goto_1

    :cond_1
    move v5, v8

    :goto_1
    invoke-virtual {v1, v3}, LUX0;->e0(Landroidx/media3/common/Format;)V

    invoke-virtual {v1}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v8

    invoke-interface {v8}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v8

    move-object/from16 v10, p2

    invoke-virtual {v1, v0, v3, v10, v5}, LUX0;->P(LNX0;Landroidx/media3/common/Format;Landroid/media/MediaCrypto;F)LHX0;

    move-result-object v10

    const/16 v11, 0x1f

    if-lt v4, v11, :cond_2

    iget-object v11, v1, LIm;->f:Lup1;

    invoke-static {v11}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Lup1;

    invoke-static {v10, v11}, LRX0;->a(LHX0;Lup1;)V

    :cond_2
    :try_start_0
    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    iget-object v2, v1, LUX0;->r:LIX0;

    invoke-interface {v2, v10}, LIX0;->d(LHX0;)LJX0;

    move-result-object v2

    iput-object v2, v1, LUX0;->K:LJX0;

    const/16 v10, 0x15

    if-lt v4, v10, :cond_3

    new-instance v11, LSX0;

    invoke-direct {v11, v1}, LSX0;-><init>(LUX0;)V

    invoke-static {v2, v11}, LQX0;->a(LJX0;LSX0;)Z

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    goto/16 :goto_c

    :cond_3
    :goto_2
    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    invoke-virtual {v1}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v2

    invoke-interface {v2}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v11

    invoke-virtual {v0, v3}, LNX0;->d(Landroidx/media3/common/Format;)Z

    move-result v2

    if-nez v2, :cond_4

    invoke-static {v3}, Landroidx/media3/common/Format;->toLogString(Landroidx/media3/common/Format;)Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2, v6}, [Ljava/lang/Object;

    move-result-object v2

    const-string v13, "Format exceeds selected codec\'s capabilities [%s, %s]"

    invoke-static {v13, v2}, Landroidx/media3/common/util/Util;->formatInvariant(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v13, "MediaCodecRenderer"

    invoke-static {v13, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    iput-object v0, v1, LUX0;->R:LNX0;

    iput v5, v1, LUX0;->O:F

    iput-object v3, v1, LUX0;->L:Landroidx/media3/common/Format;

    const/4 v2, 0x2

    const-string v3, "OMX.Exynos.avc.dec.secure"

    const/16 v5, 0x19

    if-gt v4, v5, :cond_6

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_6

    sget-object v15, Landroidx/media3/common/util/Util;->MODEL:Ljava/lang/String;

    const-string v13, "SM-T585"

    invoke-virtual {v15, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v13

    if-nez v13, :cond_5

    const-string v13, "SM-A510"

    invoke-virtual {v15, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v13

    if-nez v13, :cond_5

    const-string v13, "SM-A520"

    invoke-virtual {v15, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v13

    if-nez v13, :cond_5

    const-string v13, "SM-J700"

    invoke-virtual {v15, v13}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_6

    :cond_5
    move v13, v2

    goto :goto_3

    :cond_6
    const/16 v13, 0x18

    if-ge v4, v13, :cond_9

    const-string v13, "OMX.Nvidia.h264.decode"

    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_7

    const-string v13, "OMX.Nvidia.h264.decode.secure"

    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_9

    :cond_7
    sget-object v13, Landroidx/media3/common/util/Util;->DEVICE:Ljava/lang/String;

    const-string v15, "flounder"

    invoke-virtual {v15, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_8

    const-string v15, "flounder_lte"

    invoke-virtual {v15, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_8

    const-string v15, "grouper"

    invoke-virtual {v15, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v15

    if-nez v15, :cond_8

    const-string v15, "tilapia"

    invoke-virtual {v15, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_9

    :cond_8
    const/4 v13, 0x1

    goto :goto_3

    :cond_9
    const/4 v13, 0x0

    :goto_3
    iput v13, v1, LUX0;->S:I

    iget-object v13, v1, LUX0;->L:Landroidx/media3/common/Format;

    invoke-static {v13}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Landroidx/media3/common/Format;

    if-ge v4, v10, :cond_a

    iget-object v13, v13, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-interface {v13}, Ljava/util/List;->isEmpty()Z

    move-result v13

    if-eqz v13, :cond_a

    const-string v13, "OMX.MTK.VIDEO.DECODER.AVC"

    invoke-virtual {v13, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_a

    const/4 v13, 0x1

    goto :goto_4

    :cond_a
    const/4 v13, 0x0

    :goto_4
    iput-boolean v13, v1, LUX0;->T:Z

    const/16 v13, 0x13

    if-ne v4, v13, :cond_c

    sget-object v15, Landroidx/media3/common/util/Util;->MODEL:Ljava/lang/String;

    const/16 v16, 0x1

    const-string v14, "SM-G800"

    invoke-virtual {v15, v14}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_d

    const-string v14, "OMX.Exynos.avc.dec"

    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-nez v14, :cond_b

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_d

    :cond_b
    move/from16 v3, v16

    goto :goto_5

    :cond_c
    const/16 v16, 0x1

    :cond_d
    const/4 v3, 0x0

    :goto_5
    iput-boolean v3, v1, LUX0;->U:Z

    const/16 v3, 0x1d

    if-ne v4, v3, :cond_e

    const-string v14, "c2.android.aac.decoder"

    invoke-virtual {v14, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v14

    if-eqz v14, :cond_e

    move/from16 v14, v16

    goto :goto_6

    :cond_e
    const/4 v14, 0x0

    :goto_6
    iput-boolean v14, v1, LUX0;->V:Z

    if-gt v4, v7, :cond_f

    const-string v7, "OMX.google.vorbis.decoder"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_11

    :cond_f
    if-ne v4, v13, :cond_12

    sget-object v7, Landroidx/media3/common/util/Util;->DEVICE:Ljava/lang/String;

    const-string v13, "hb2000"

    invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_10

    const-string v13, "stvm8"

    invoke-virtual {v13, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_12

    :cond_10
    const-string v7, "OMX.amlogic.avc.decoder.awesome"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_11

    const-string v7, "OMX.amlogic.avc.decoder.awesome.secure"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_12

    :cond_11
    move/from16 v7, v16

    goto :goto_7

    :cond_12
    const/4 v7, 0x0

    :goto_7
    iput-boolean v7, v1, LUX0;->W:Z

    if-ne v4, v10, :cond_13

    const-string v7, "OMX.google.aac.decoder"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_13

    move/from16 v7, v16

    goto :goto_8

    :cond_13
    const/4 v7, 0x0

    :goto_8
    iput-boolean v7, v1, LUX0;->X:Z

    if-ge v4, v10, :cond_15

    const-string v7, "OMX.SEC.mp3.dec"

    invoke-virtual {v7, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_15

    const-string v7, "samsung"

    sget-object v10, Landroidx/media3/common/util/Util;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_15

    sget-object v7, Landroidx/media3/common/util/Util;->DEVICE:Ljava/lang/String;

    const-string v10, "baffin"

    invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_14

    const-string v10, "grand"

    invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_14

    const-string v10, "fortuna"

    invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_14

    const-string v10, "gprimelte"

    invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_14

    const-string v10, "j2y18lte"

    invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v10

    if-nez v10, :cond_14

    const-string v10, "ms01"

    invoke-virtual {v7, v10}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_15

    :cond_14
    move/from16 v7, v16

    goto :goto_9

    :cond_15
    const/4 v7, 0x0

    :goto_9
    iput-boolean v7, v1, LUX0;->Y:Z

    iget-object v7, v0, LNX0;->a:Ljava/lang/String;

    if-gt v4, v5, :cond_16

    const-string v5, "OMX.rk.video_decoder.avc"

    invoke-virtual {v5, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_19

    :cond_16
    if-gt v4, v3, :cond_17

    const-string v3, "OMX.broadcom.video_decoder.tunnel"

    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    const-string v3, "OMX.broadcom.video_decoder.tunnel.secure"

    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    const-string v3, "OMX.bcm.vdec.avc.tunnel"

    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    const-string v3, "OMX.bcm.vdec.avc.tunnel.secure"

    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    const-string v3, "OMX.bcm.vdec.hevc.tunnel"

    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    const-string v3, "OMX.bcm.vdec.hevc.tunnel.secure"

    invoke-virtual {v3, v7}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_19

    :cond_17
    const-string v3, "Amazon"

    sget-object v4, Landroidx/media3/common/util/Util;->MANUFACTURER:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_18

    const-string v3, "AFTS"

    sget-object v4, Landroidx/media3/common/util/Util;->MODEL:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_18

    iget-boolean v0, v0, LNX0;->f:Z

    if-eqz v0, :cond_18

    goto :goto_a

    :cond_18
    invoke-virtual {v1}, LUX0;->L()Z

    move-result v0

    if-eqz v0, :cond_1a

    :cond_19
    :goto_a
    move/from16 v13, v16

    goto :goto_b

    :cond_1a
    const/4 v13, 0x0

    :goto_b
    iput-boolean v13, v1, LUX0;->b0:Z

    iget-object v0, v1, LUX0;->K:LJX0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJX0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v0, v1, LIm;->h:I

    if-ne v0, v2, :cond_1b

    invoke-virtual {v1}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v0

    invoke-interface {v0}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v2

    const-wide/16 v4, 0x3e8

    add-long/2addr v2, v4

    iput-wide v2, v1, LUX0;->c0:J

    :cond_1b
    iget-object v0, v1, LUX0;->z0:LIM;

    iget v2, v0, LIM;->a:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v0, LIM;->a:I

    sub-long v4, v11, v8

    move-wide v2, v11

    invoke-virtual/range {v1 .. v6}, LUX0;->W(JJLjava/lang/String;)V

    return-void

    :goto_c
    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    throw v0
.end method

.method public final S(JJ)Z
    .locals 2

    cmp-long v0, p3, p1

    if-gez v0, :cond_1

    iget-object v0, p0, LUX0;->C:Landroidx/media3/common/Format;

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v1, "audio/opus"

    invoke-static {v0, v1}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sub-long/2addr p1, p3

    const-wide/32 p3, 0x13880

    cmp-long p1, p1, p3

    if-gtz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    return p1

    :cond_1
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public final T()V
    .locals 7

    iget-object v0, p0, LUX0;->K:LJX0;

    if-nez v0, :cond_a

    iget-boolean v0, p0, LUX0;->i0:Z

    if-nez v0, :cond_a

    iget-object v0, p0, LUX0;->B:Landroidx/media3/common/Format;

    if-nez v0, :cond_0

    goto/16 :goto_6

    :cond_0
    iget-object v1, p0, LUX0;->E:LoX;

    const/4 v2, 0x1

    if-nez v1, :cond_2

    invoke-virtual {p0, v0}, LUX0;->p0(Landroidx/media3/common/Format;)Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-virtual {p0}, LUX0;->D()V

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v1, "audio/mp4a-latm"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    iget-object v3, p0, LUX0;->x:Lnn;

    if-nez v1, :cond_1

    const-string v1, "audio/mpeg"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "audio/opus"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iput v2, v3, Lnn;->l:I

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    const/16 v0, 0x20

    iput v0, v3, Lnn;->l:I

    :goto_0
    iput-boolean v2, p0, LUX0;->i0:Z

    return-void

    :cond_2
    iget-object v1, p0, LUX0;->E:LoX;

    invoke-virtual {p0, v1}, LUX0;->m0(LoX;)V

    iget-object v1, p0, LUX0;->D:LoX;

    const/4 v3, 0x0

    if-eqz v1, :cond_7

    iget-object v1, p0, LUX0;->G:Landroid/media/MediaCrypto;

    if-nez v1, :cond_3

    move v1, v2

    goto :goto_1

    :cond_3
    move v1, v3

    :goto_1
    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v1, p0, LUX0;->D:LoX;

    invoke-interface {v1}, LoX;->c()LGH;

    move-result-object v4

    sget-boolean v5, LVd0;->c:Z

    if-eqz v5, :cond_5

    instance-of v5, v4, LVd0;

    if-eqz v5, :cond_5

    invoke-interface {v1}, LoX;->getState()I

    move-result v5

    if-eq v5, v2, :cond_4

    const/4 v6, 0x4

    if-eq v5, v6, :cond_5

    goto :goto_4

    :cond_4
    invoke-interface {v1}, LoX;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    iget-object v1, p0, LUX0;->B:Landroidx/media3/common/Format;

    iget v2, v0, Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;->a:I

    invoke-virtual {p0, v0, v1, v3, v2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0

    :cond_5
    if-nez v4, :cond_6

    invoke-interface {v1}, LoX;->getError()Landroidx/media3/exoplayer/drm/DrmSession$DrmSessionException;

    move-result-object v1

    if-eqz v1, :cond_9

    goto :goto_2

    :cond_6
    instance-of v1, v4, LVd0;

    if-eqz v1, :cond_7

    check-cast v4, LVd0;

    :try_start_0
    new-instance v1, Landroid/media/MediaCrypto;

    iget-object v5, v4, LVd0;->a:Ljava/util/UUID;

    iget-object v4, v4, LVd0;->b:[B

    invoke-direct {v1, v5, v4}, Landroid/media/MediaCrypto;-><init>(Ljava/util/UUID;[B)V

    iput-object v1, p0, LUX0;->G:Landroid/media/MediaCrypto;
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :catch_0
    move-exception v0

    iget-object v1, p0, LUX0;->B:Landroidx/media3/common/Format;

    const/16 v2, 0x1776

    invoke-virtual {p0, v0, v1, v3, v2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0

    :cond_7
    :goto_2
    :try_start_1
    iget-object v1, p0, LUX0;->D:LoX;

    if-eqz v1, :cond_8

    iget-object v4, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    invoke-interface {v1, v4}, LoX;->f(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    goto :goto_3

    :catch_1
    move-exception v1

    goto :goto_5

    :cond_8
    move v2, v3

    :goto_3
    iget-object v1, p0, LUX0;->G:Landroid/media/MediaCrypto;

    invoke-virtual {p0, v1, v2}, LUX0;->U(Landroid/media/MediaCrypto;Z)V
    :try_end_1
    .catch Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException; {:try_start_1 .. :try_end_1} :catch_1

    :cond_9
    :goto_4
    iget-object v0, p0, LUX0;->G:Landroid/media/MediaCrypto;

    if-eqz v0, :cond_a

    iget-object v1, p0, LUX0;->K:LJX0;

    if-nez v1, :cond_a

    invoke-virtual {v0}, Landroid/media/MediaCrypto;->release()V

    const/4 v0, 0x0

    iput-object v0, p0, LUX0;->G:Landroid/media/MediaCrypto;

    return-void

    :goto_5
    const/16 v2, 0xfa1

    invoke-virtual {p0, v1, v0, v3, v2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0

    :cond_a
    :goto_6
    return-void
.end method

.method public final U(Landroid/media/MediaCrypto;Z)V
    .locals 20

    move-object/from16 v1, p0

    move/from16 v6, p2

    iget-object v0, v1, LUX0;->B:Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v9, v0

    check-cast v9, Landroidx/media3/common/Format;

    iget-object v0, v1, LUX0;->P:Ljava/util/ArrayDeque;

    const/4 v10, 0x0

    if-nez v0, :cond_1

    :try_start_0
    invoke-virtual {v1, v6}, LUX0;->J(Z)Ljava/util/List;

    move-result-object v0

    new-instance v2, Ljava/util/ArrayDeque;

    invoke-direct {v2}, Ljava/util/ArrayDeque;-><init>()V

    iput-object v2, v1, LUX0;->P:Ljava/util/ArrayDeque;

    check-cast v0, Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    iget-object v2, v1, LUX0;->P:Ljava/util/ArrayDeque;

    const/4 v3, 0x0

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LNX0;

    invoke-virtual {v2, v0}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :catch_0
    move-exception v0

    goto :goto_1

    :cond_0
    :goto_0
    iput-object v10, v1, LUX0;->Q:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;
    :try_end_0
    .catch Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_2

    :goto_1
    new-instance v2, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    const v3, -0xc34e

    invoke-direct {v2, v9, v0, v6, v3}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;-><init>(Landroidx/media3/common/Format;Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;ZI)V

    throw v2

    :cond_1
    :goto_2
    iget-object v0, v1, LUX0;->P:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, v1, LUX0;->P:Ljava/util/ArrayDeque;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v11, v0

    check-cast v11, Ljava/util/ArrayDeque;

    :goto_3
    iget-object v0, v1, LUX0;->K:LJX0;

    if-nez v0, :cond_7

    invoke-virtual {v11}, Ljava/util/ArrayDeque;->peekFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LNX0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v7, v0

    check-cast v7, LNX0;

    invoke-virtual {v1, v7}, LUX0;->o0(LNX0;)Z

    move-result v0

    if-nez v0, :cond_2

    return-void

    :cond_2
    move-object/from16 v12, p1

    :try_start_1
    invoke-virtual {v1, v7, v12}, LUX0;->R(LNX0;Landroid/media/MediaCrypto;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception v0

    move-object v4, v0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Failed to initialize decoder: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "MediaCodecRenderer"

    invoke-static {v2, v0, v4}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    invoke-virtual {v11}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    new-instance v2, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v3, "Decoder init failed: "

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v7, LNX0;->a:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, ", "

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v5, v9, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v8, 0x15

    if-lt v0, v8, :cond_4

    instance-of v0, v4, Landroid/media/MediaCodec$CodecException;

    if-eqz v0, :cond_3

    move-object v0, v4

    check-cast v0, Landroid/media/MediaCodec$CodecException;

    invoke-virtual {v0}, Landroid/media/MediaCodec$CodecException;->getDiagnosticInfo()Ljava/lang/String;

    move-result-object v0

    goto :goto_4

    :cond_3
    move-object v0, v10

    :goto_4
    move-object v8, v0

    goto :goto_5

    :cond_4
    move-object v8, v10

    :goto_5
    invoke-direct/range {v2 .. v8}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ZLNX0;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, LUX0;->V(Ljava/lang/Exception;)V

    iget-object v0, v1, LUX0;->Q:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    if-nez v0, :cond_5

    iput-object v2, v1, LUX0;->Q:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    goto :goto_6

    :cond_5
    new-instance v13, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v15

    iget-object v2, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;->a:Ljava/lang/String;

    iget-boolean v3, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;->b:Z

    iget-object v4, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;->c:LNX0;

    iget-object v0, v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;->d:Ljava/lang/String;

    move-object/from16 v19, v0

    move-object/from16 v16, v2

    move/from16 v17, v3

    move-object/from16 v18, v4

    invoke-direct/range {v13 .. v19}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;ZLNX0;Ljava/lang/String;)V

    iput-object v13, v1, LUX0;->Q:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    :goto_6
    invoke-virtual {v11}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_6

    goto/16 :goto_3

    :cond_6
    iget-object v0, v1, LUX0;->Q:Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    throw v0

    :cond_7
    iput-object v10, v1, LUX0;->P:Ljava/util/ArrayDeque;

    return-void

    :cond_8
    new-instance v0, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;

    const v2, -0xc34f

    invoke-direct {v0, v9, v10, v6, v2}, Landroidx/media3/exoplayer/mediacodec/MediaCodecRenderer$DecoderInitializationException;-><init>(Landroidx/media3/common/Format;Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException;ZI)V

    throw v0
.end method

.method public abstract V(Ljava/lang/Exception;)V
.end method

.method public abstract W(JJLjava/lang/String;)V
.end method

.method public abstract X(Ljava/lang/String;)V
.end method

.method public Y(Lgz2;)LLM;
    .locals 12

    const/4 v0, 0x1

    iput-boolean v0, p0, LUX0;->w0:Z

    iget-object v1, p1, Lgz2;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/Format;

    iget-object v2, v1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const/4 v3, 0x0

    if-eqz v2, :cond_24

    const-string v4, "video/av01"

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v4, 0x0

    if-eqz v2, :cond_0

    iget-object v2, v1, Landroidx/media3/common/Format;->initializationData:Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v1

    :cond_0
    move-object v8, v1

    iget-object p1, p1, Lgz2;->b:Ljava/lang/Object;

    check-cast p1, LoX;

    iget-object v1, p0, LUX0;->E:LoX;

    if-ne v1, p1, :cond_1

    goto :goto_0

    :cond_1
    if-eqz p1, :cond_2

    invoke-interface {p1, v4}, LoX;->e(LrX;)V

    :cond_2
    if-eqz v1, :cond_3

    invoke-interface {v1, v4}, LoX;->d(LrX;)V

    :cond_3
    :goto_0
    iput-object p1, p0, LUX0;->E:LoX;

    iput-object v8, p0, LUX0;->B:Landroidx/media3/common/Format;

    iget-boolean p1, p0, LUX0;->i0:Z

    if-eqz p1, :cond_4

    iput-boolean v0, p0, LUX0;->k0:Z

    return-object v4

    :cond_4
    iget-object p1, p0, LUX0;->K:LJX0;

    if-nez p1, :cond_5

    iput-object v4, p0, LUX0;->P:Ljava/util/ArrayDeque;

    invoke-virtual {p0}, LUX0;->T()V

    return-object v4

    :cond_5
    iget-object v1, p0, LUX0;->R:LNX0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LNX0;

    iget-object v2, p0, LUX0;->L:Landroidx/media3/common/Format;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v7, v2

    check-cast v7, Landroidx/media3/common/Format;

    iget-object v2, p0, LUX0;->D:LoX;

    iget-object v4, p0, LUX0;->E:LoX;

    const/16 v5, 0x17

    const/4 v6, 0x3

    if-ne v2, v4, :cond_6

    goto/16 :goto_1

    :cond_6
    if-eqz v4, :cond_22

    if-nez v2, :cond_7

    goto/16 :goto_a

    :cond_7
    invoke-interface {v4}, LoX;->c()LGH;

    move-result-object v9

    if-nez v9, :cond_8

    goto/16 :goto_a

    :cond_8
    invoke-interface {v2}, LoX;->c()LGH;

    move-result-object v10

    if-eqz v10, :cond_22

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v11

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v10

    invoke-virtual {v11, v10}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_9

    goto/16 :goto_a

    :cond_9
    instance-of v9, v9, LVd0;

    if-nez v9, :cond_a

    goto :goto_1

    :cond_a
    invoke-interface {v4}, LoX;->a()Ljava/util/UUID;

    move-result-object v9

    invoke-interface {v2}, LoX;->a()Ljava/util/UUID;

    move-result-object v10

    invoke-virtual {v9, v10}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-nez v9, :cond_b

    goto/16 :goto_a

    :cond_b
    sget v9, Landroidx/media3/common/util/Util;->SDK_INT:I

    if-ge v9, v5, :cond_c

    goto/16 :goto_a

    :cond_c
    sget-object v9, Landroidx/media3/common/C;->PLAYREADY_UUID:Ljava/util/UUID;

    invoke-interface {v2}, LoX;->a()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v9, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_22

    invoke-interface {v4}, LoX;->a()Ljava/util/UUID;

    move-result-object v2

    invoke-virtual {v9, v2}, Ljava/util/UUID;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_d

    goto/16 :goto_a

    :cond_d
    iget-boolean v2, v1, LNX0;->f:Z

    if-nez v2, :cond_e

    iget-object v2, v8, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v4, v2}, LoX;->f(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_e

    goto/16 :goto_a

    :cond_e
    :goto_1
    iget-object v2, p0, LUX0;->E:LoX;

    iget-object v4, p0, LUX0;->D:LoX;

    if-eq v2, v4, :cond_f

    move v2, v0

    goto :goto_2

    :cond_f
    move v2, v3

    :goto_2
    if-eqz v2, :cond_11

    sget v4, Landroidx/media3/common/util/Util;->SDK_INT:I

    if-lt v4, v5, :cond_10

    goto :goto_3

    :cond_10
    move v4, v3

    goto :goto_4

    :cond_11
    :goto_3
    move v4, v0

    :goto_4
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-virtual {p0, v1, v7, v8}, LUX0;->B(LNX0;Landroidx/media3/common/Format;Landroidx/media3/common/Format;)LLM;

    move-result-object v4

    iget v5, v4, LLM;->d:I

    if-eqz v5, :cond_1d

    const/16 v9, 0x10

    const/4 v10, 0x2

    if-eq v5, v0, :cond_18

    if-eq v5, v10, :cond_14

    if-ne v5, v6, :cond_13

    invoke-virtual {p0, v8}, LUX0;->r0(Landroidx/media3/common/Format;)Z

    move-result v0

    if-nez v0, :cond_12

    :goto_5
    move v10, v9

    goto/16 :goto_9

    :cond_12
    iput-object v8, p0, LUX0;->L:Landroidx/media3/common/Format;

    if-eqz v2, :cond_1f

    invoke-virtual {p0}, LUX0;->E()Z

    move-result v0

    if-nez v0, :cond_1f

    goto/16 :goto_9

    :cond_13
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_14
    invoke-virtual {p0, v8}, LUX0;->r0(Landroidx/media3/common/Format;)Z

    move-result v11

    if-nez v11, :cond_15

    goto :goto_5

    :cond_15
    iput-boolean v0, p0, LUX0;->l0:Z

    iput v0, p0, LUX0;->m0:I

    iget v9, p0, LUX0;->S:I

    if-eq v9, v10, :cond_17

    if-ne v9, v0, :cond_16

    iget v9, v8, Landroidx/media3/common/Format;->width:I

    iget v11, v7, Landroidx/media3/common/Format;->width:I

    if-ne v9, v11, :cond_16

    iget v9, v8, Landroidx/media3/common/Format;->height:I

    iget v11, v7, Landroidx/media3/common/Format;->height:I

    if-ne v9, v11, :cond_16

    goto :goto_6

    :cond_16
    move v0, v3

    :cond_17
    :goto_6
    iput-boolean v0, p0, LUX0;->Z:Z

    iput-object v8, p0, LUX0;->L:Landroidx/media3/common/Format;

    if-eqz v2, :cond_1f

    invoke-virtual {p0}, LUX0;->E()Z

    move-result v0

    if-nez v0, :cond_1f

    goto :goto_9

    :cond_18
    invoke-virtual {p0, v8}, LUX0;->r0(Landroidx/media3/common/Format;)Z

    move-result v11

    if-nez v11, :cond_19

    goto :goto_5

    :cond_19
    iput-object v8, p0, LUX0;->L:Landroidx/media3/common/Format;

    if-eqz v2, :cond_1a

    invoke-virtual {p0}, LUX0;->E()Z

    move-result v0

    if-nez v0, :cond_1f

    goto :goto_9

    :cond_1a
    iget-boolean v2, p0, LUX0;->p0:Z

    if-eqz v2, :cond_1f

    iput v0, p0, LUX0;->n0:I

    iget-boolean v2, p0, LUX0;->U:Z

    if-nez v2, :cond_1c

    iget-boolean v2, p0, LUX0;->W:Z

    if-eqz v2, :cond_1b

    goto :goto_7

    :cond_1b
    iput v0, p0, LUX0;->o0:I

    goto :goto_8

    :cond_1c
    :goto_7
    iput v6, p0, LUX0;->o0:I

    goto :goto_9

    :cond_1d
    iget-boolean v2, p0, LUX0;->p0:Z

    if-eqz v2, :cond_1e

    iput v0, p0, LUX0;->n0:I

    iput v6, p0, LUX0;->o0:I

    goto :goto_8

    :cond_1e
    invoke-virtual {p0}, LUX0;->i0()V

    invoke-virtual {p0}, LUX0;->T()V

    :cond_1f
    :goto_8
    move v10, v3

    :goto_9
    if-eqz v5, :cond_21

    iget-object v0, p0, LUX0;->K:LJX0;

    if-ne v0, p1, :cond_20

    iget p1, p0, LUX0;->o0:I

    if-ne p1, v6, :cond_21

    :cond_20
    new-instance v5, LLM;

    iget-object v6, v1, LNX0;->a:Ljava/lang/String;

    const/4 v9, 0x0

    invoke-direct/range {v5 .. v10}, LLM;-><init>(Ljava/lang/String;Landroidx/media3/common/Format;Landroidx/media3/common/Format;II)V

    return-object v5

    :cond_21
    return-object v4

    :cond_22
    :goto_a
    iget-boolean p1, p0, LUX0;->p0:Z

    if-eqz p1, :cond_23

    iput v0, p0, LUX0;->n0:I

    iput v6, p0, LUX0;->o0:I

    goto :goto_b

    :cond_23
    invoke-virtual {p0}, LUX0;->i0()V

    invoke-virtual {p0}, LUX0;->T()V

    :goto_b
    new-instance v5, LLM;

    iget-object v6, v1, LNX0;->a:Ljava/lang/String;

    const/4 v9, 0x0

    const/16 v10, 0x80

    invoke-direct/range {v5 .. v10}, LLM;-><init>(Ljava/lang/String;Landroidx/media3/common/Format;Landroidx/media3/common/Format;II)V

    return-object v5

    :cond_24
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Sample MIME type is null."

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    const/16 v0, 0xfa5

    invoke-virtual {p0, p1, v1, v3, v0}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1
.end method

.method public abstract Z(Landroidx/media3/common/Format;Landroid/media/MediaFormat;)V
.end method

.method public a0()V
    .locals 0

    return-void
.end method

.method public b0(J)V
    .locals 3

    iput-wide p1, p0, LUX0;->B0:J

    :goto_0
    iget-object v0, p0, LUX0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LTX0;

    iget-wide v1, v1, LTX0;->a:J

    cmp-long v1, p1, v1

    if-ltz v1, :cond_0

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->poll()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTX0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LTX0;

    invoke-virtual {p0, v0}, LUX0;->n0(LTX0;)V

    invoke-virtual {p0}, LUX0;->c0()V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public abstract c0()V
.end method

.method public d0(LJM;)V
    .locals 0

    return-void
.end method

.method public final e(Landroidx/media3/common/Format;)I
    .locals 3

    :try_start_0
    iget-object v0, p0, LUX0;->s:LVX0;

    invoke-virtual {p0, v0, p1}, LUX0;->q0(LVX0;Landroidx/media3/common/Format;)I

    move-result p1
    :try_end_0
    .catch Landroidx/media3/exoplayer/mediacodec/MediaCodecUtil$DecoderQueryException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    move-exception v0

    const/16 v1, 0xfa2

    const/4 v2, 0x0

    invoke-virtual {p0, v0, p1, v2, v1}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1
.end method

.method public e0(Landroidx/media3/common/Format;)V
    .locals 0

    return-void
.end method

.method public final f(JJ)J
    .locals 0

    invoke-virtual {p0, p1, p2, p3, p4}, LUX0;->O(JJ)J

    move-result-wide p1

    return-wide p1
.end method

.method public final f0()V
    .locals 3

    iget v0, p0, LUX0;->o0:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v2, 0x2

    if-eq v0, v2, :cond_1

    const/4 v2, 0x3

    if-eq v0, v2, :cond_0

    iput-boolean v1, p0, LUX0;->v0:Z

    invoke-virtual {p0}, LUX0;->j0()V

    return-void

    :cond_0
    invoke-virtual {p0}, LUX0;->i0()V

    invoke-virtual {p0}, LUX0;->T()V

    return-void

    :cond_1
    invoke-virtual {p0}, LUX0;->H()V

    invoke-virtual {p0}, LUX0;->s0()V

    return-void

    :cond_2
    invoke-virtual {p0}, LUX0;->H()V

    return-void
.end method

.method public abstract g0(JJLJX0;Ljava/nio/ByteBuffer;IIIJZZLandroidx/media3/common/Format;)Z
.end method

.method public h(FF)V
    .locals 0

    iput p1, p0, LUX0;->I:F

    iput p2, p0, LUX0;->J:F

    iget-object p1, p0, LUX0;->L:Landroidx/media3/common/Format;

    invoke-virtual {p0, p1}, LUX0;->r0(Landroidx/media3/common/Format;)Z

    return-void
.end method

.method public final h0(I)Z
    .locals 5

    iget-object v0, p0, LIm;->c:Lgz2;

    invoke-virtual {v0}, Lgz2;->k()V

    iget-object v1, p0, LUX0;->u:LJM;

    invoke-virtual {v1}, LJM;->t()V

    const/4 v2, 0x4

    or-int/2addr p1, v2

    invoke-virtual {p0, v0, v1, p1}, LIm;->x(Lgz2;LJM;I)I

    move-result p1

    const/4 v3, -0x5

    const/4 v4, 0x1

    if-ne p1, v3, :cond_0

    invoke-virtual {p0, v0}, LUX0;->Y(Lgz2;)LLM;

    return v4

    :cond_0
    const/4 v0, -0x4

    if-ne p1, v0, :cond_1

    invoke-virtual {v1, v2}, LWi;->i(I)Z

    move-result p1

    if-eqz p1, :cond_1

    iput-boolean v4, p0, LUX0;->u0:Z

    invoke-virtual {p0}, LUX0;->f0()V

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public final i()I
    .locals 1

    const/16 v0, 0x8

    return v0
.end method

.method public final i0()V
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    iget-object v1, p0, LUX0;->K:LJX0;

    if-eqz v1, :cond_0

    invoke-interface {v1}, LJX0;->release()V

    iget-object v1, p0, LUX0;->z0:LIM;

    iget v2, v1, LIM;->b:I

    add-int/lit8 v2, v2, 0x1

    iput v2, v1, LIM;->b:I

    iget-object v1, p0, LUX0;->R:LNX0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LNX0;

    iget-object v1, v1, LNX0;->a:Ljava/lang/String;

    invoke-virtual {p0, v1}, LUX0;->X(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_3

    :cond_0
    :goto_0
    iput-object v0, p0, LUX0;->K:LJX0;

    :try_start_1
    iget-object v1, p0, LUX0;->G:Landroid/media/MediaCrypto;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/media/MediaCrypto;->release()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception v1

    goto :goto_2

    :cond_1
    :goto_1
    iput-object v0, p0, LUX0;->G:Landroid/media/MediaCrypto;

    invoke-virtual {p0, v0}, LUX0;->m0(LoX;)V

    invoke-virtual {p0}, LUX0;->l0()V

    return-void

    :goto_2
    iput-object v0, p0, LUX0;->G:Landroid/media/MediaCrypto;

    invoke-virtual {p0, v0}, LUX0;->m0(LoX;)V

    invoke-virtual {p0}, LUX0;->l0()V

    throw v1

    :goto_3
    iput-object v0, p0, LUX0;->K:LJX0;

    :try_start_2
    iget-object v2, p0, LUX0;->G:Landroid/media/MediaCrypto;

    if-eqz v2, :cond_2

    invoke-virtual {v2}, Landroid/media/MediaCrypto;->release()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    goto :goto_4

    :catchall_2
    move-exception v1

    goto :goto_5

    :cond_2
    :goto_4
    iput-object v0, p0, LUX0;->G:Landroid/media/MediaCrypto;

    invoke-virtual {p0, v0}, LUX0;->m0(LoX;)V

    invoke-virtual {p0}, LUX0;->l0()V

    throw v1

    :goto_5
    iput-object v0, p0, LUX0;->G:Landroid/media/MediaCrypto;

    invoke-virtual {p0, v0}, LUX0;->m0(LoX;)V

    invoke-virtual {p0}, LUX0;->l0()V

    throw v1
.end method

.method public isReady()Z
    .locals 7

    iget-object v0, p0, LUX0;->B:Landroidx/media3/common/Format;

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LIm;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    iget-boolean v0, p0, LIm;->n:Z

    goto :goto_0

    :cond_0
    iget-object v0, p0, LIm;->i:LoL1;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoL1;

    invoke-interface {v0}, LoL1;->isReady()Z

    move-result v0

    :goto_0
    const/4 v2, 0x1

    if-nez v0, :cond_2

    iget v0, p0, LUX0;->e0:I

    if-ltz v0, :cond_1

    move v0, v2

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    if-nez v0, :cond_2

    iget-wide v3, p0, LUX0;->c0:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v3, v5

    if-eqz v0, :cond_3

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v0

    invoke-interface {v0}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v3

    iget-wide v5, p0, LUX0;->c0:J

    cmp-long v0, v3, v5

    if-gez v0, :cond_3

    :cond_2
    return v2

    :cond_3
    return v1
.end method

.method public j(JJ)V
    .locals 11

    iget-boolean v0, p0, LUX0;->x0:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iput-boolean v1, p0, LUX0;->x0:Z

    invoke-virtual {p0}, LUX0;->f0()V

    :cond_0
    iget-object v0, p0, LUX0;->y0:Landroidx/media3/exoplayer/ExoPlaybackException;

    if-nez v0, :cond_12

    const/4 v0, 0x1

    :try_start_0
    iget-boolean v2, p0, LUX0;->v0:Z

    if-eqz v2, :cond_1

    invoke-virtual {p0}, LUX0;->j0()V

    return-void

    :catch_0
    move-exception p1

    goto/16 :goto_8

    :cond_1
    iget-object v2, p0, LUX0;->B:Landroidx/media3/common/Format;

    if-nez v2, :cond_2

    const/4 v2, 0x2

    invoke-virtual {p0, v2}, LUX0;->h0(I)Z

    move-result v2

    if-nez v2, :cond_2

    return-void

    :cond_2
    invoke-virtual {p0}, LUX0;->T()V

    iget-boolean v2, p0, LUX0;->i0:Z

    if-eqz v2, :cond_4

    const-string v2, "bypassRender"

    invoke-static {v2}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    :goto_0
    invoke-virtual {p0, p1, p2, p3, p4}, LUX0;->A(JJ)Z

    move-result v2

    if-eqz v2, :cond_3

    goto :goto_0

    :cond_3
    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    goto/16 :goto_7

    :cond_4
    iget-object v2, p0, LUX0;->K:LJX0;

    if-eqz v2, :cond_b

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v2

    invoke-interface {v2}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v2

    const-string v4, "drainAndFeed"

    invoke-static {v4}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    :goto_1
    invoke-virtual {p0, p1, p2, p3, p4}, LUX0;->F(JJ)Z

    move-result v4

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v4, :cond_7

    iget-wide v7, p0, LUX0;->H:J

    cmp-long v4, v7, v5

    if-eqz v4, :cond_6

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object v4

    invoke-interface {v4}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide v9

    sub-long/2addr v9, v2

    cmp-long v4, v9, v7

    if-gez v4, :cond_5

    goto :goto_2

    :cond_5
    move v4, v1

    goto :goto_3

    :cond_6
    :goto_2
    move v4, v0

    :goto_3
    if-eqz v4, :cond_7

    goto :goto_1

    :cond_7
    :goto_4
    invoke-virtual {p0}, LUX0;->G()Z

    move-result p1

    if-eqz p1, :cond_a

    iget-wide p1, p0, LUX0;->H:J

    cmp-long p3, p1, v5

    if-eqz p3, :cond_9

    invoke-virtual {p0}, LIm;->m()Landroidx/media3/common/util/Clock;

    move-result-object p3

    invoke-interface {p3}, Landroidx/media3/common/util/Clock;->elapsedRealtime()J

    move-result-wide p3

    sub-long/2addr p3, v2

    cmp-long p1, p3, p1

    if-gez p1, :cond_8

    goto :goto_5

    :cond_8
    move p1, v1

    goto :goto_6

    :cond_9
    :goto_5
    move p1, v0

    :goto_6
    if-eqz p1, :cond_a

    goto :goto_4

    :cond_a
    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V

    goto :goto_7

    :cond_b
    iget-object p3, p0, LUX0;->z0:LIM;

    iget p4, p3, LIM;->d:I

    iget-object v2, p0, LIm;->i:LoL1;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LoL1;

    iget-wide v3, p0, LIm;->k:J

    sub-long/2addr p1, v3

    invoke-interface {v2, p1, p2}, LoL1;->c(J)I

    move-result p1

    add-int/2addr p4, p1

    iput p4, p3, LIM;->d:I

    invoke-virtual {p0, v0}, LUX0;->h0(I)Z

    :goto_7
    iget-object p1, p0, LUX0;->z0:LIM;

    monitor-enter p1

    monitor-exit p1
    :try_end_0
    .catch Ljava/lang/IllegalStateException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :goto_8
    sget p2, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 p3, 0x15

    if-lt p2, p3, :cond_c

    instance-of p4, p1, Landroid/media/MediaCodec$CodecException;

    if-eqz p4, :cond_c

    goto :goto_9

    :cond_c
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p4

    array-length v2, p4

    if-lez v2, :cond_11

    aget-object p4, p4, v1

    invoke-virtual {p4}, Ljava/lang/StackTraceElement;->getClassName()Ljava/lang/String;

    move-result-object p4

    const-string v2, "android.media.MediaCodec"

    invoke-virtual {p4, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p4

    if-eqz p4, :cond_11

    :goto_9
    invoke-virtual {p0, p1}, LUX0;->V(Ljava/lang/Exception;)V

    if-lt p2, p3, :cond_e

    instance-of p2, p1, Landroid/media/MediaCodec$CodecException;

    if-eqz p2, :cond_d

    move-object p2, p1

    check-cast p2, Landroid/media/MediaCodec$CodecException;

    invoke-virtual {p2}, Landroid/media/MediaCodec$CodecException;->isRecoverable()Z

    move-result p2

    goto :goto_a

    :cond_d
    move p2, v1

    :goto_a
    if-eqz p2, :cond_e

    move v1, v0

    :cond_e
    if-eqz v1, :cond_f

    invoke-virtual {p0}, LUX0;->i0()V

    :cond_f
    iget-object p2, p0, LUX0;->R:LNX0;

    invoke-virtual {p0, p1, p2}, LUX0;->C(Ljava/lang/IllegalStateException;LNX0;)Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;

    move-result-object p1

    iget p2, p1, Landroidx/media3/exoplayer/mediacodec/MediaCodecDecoderException;->a:I

    const/16 p3, 0x44d

    if-ne p2, p3, :cond_10

    const/16 p2, 0xfa6

    goto :goto_b

    :cond_10
    const/16 p2, 0xfa3

    :goto_b
    iget-object p3, p0, LUX0;->B:Landroidx/media3/common/Format;

    invoke-virtual {p0, p1, p3, v1, p2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1

    :cond_11
    throw p1

    :cond_12
    const/4 p1, 0x0

    iput-object p1, p0, LUX0;->y0:Landroidx/media3/exoplayer/ExoPlaybackException;

    throw v0
.end method

.method public j0()V
    .locals 0

    return-void
.end method

.method public k0()V
    .locals 3

    const/4 v0, -0x1

    iput v0, p0, LUX0;->d0:I

    iget-object v1, p0, LUX0;->v:LJM;

    const/4 v2, 0x0

    iput-object v2, v1, LJM;->e:Ljava/nio/ByteBuffer;

    iput v0, p0, LUX0;->e0:I

    iput-object v2, p0, LUX0;->f0:Ljava/nio/ByteBuffer;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LUX0;->c0:J

    const/4 v2, 0x0

    iput-boolean v2, p0, LUX0;->q0:Z

    iput-boolean v2, p0, LUX0;->p0:Z

    iput-boolean v2, p0, LUX0;->Z:Z

    iput-boolean v2, p0, LUX0;->a0:Z

    iput-boolean v2, p0, LUX0;->g0:Z

    iput-boolean v2, p0, LUX0;->h0:Z

    iput-wide v0, p0, LUX0;->s0:J

    iput-wide v0, p0, LUX0;->t0:J

    iput-wide v0, p0, LUX0;->B0:J

    iput v2, p0, LUX0;->n0:I

    iput v2, p0, LUX0;->o0:I

    iget-boolean v0, p0, LUX0;->l0:Z

    iput v0, p0, LUX0;->m0:I

    return-void
.end method

.method public final l0()V
    .locals 2

    invoke-virtual {p0}, LUX0;->k0()V

    const/4 v0, 0x0

    iput-object v0, p0, LUX0;->y0:Landroidx/media3/exoplayer/ExoPlaybackException;

    iput-object v0, p0, LUX0;->P:Ljava/util/ArrayDeque;

    iput-object v0, p0, LUX0;->R:LNX0;

    iput-object v0, p0, LUX0;->L:Landroidx/media3/common/Format;

    iput-object v0, p0, LUX0;->M:Landroid/media/MediaFormat;

    const/4 v0, 0x0

    iput-boolean v0, p0, LUX0;->N:Z

    iput-boolean v0, p0, LUX0;->r0:Z

    const/high16 v1, -0x40800000    # -1.0f

    iput v1, p0, LUX0;->O:F

    iput v0, p0, LUX0;->S:I

    iput-boolean v0, p0, LUX0;->T:Z

    iput-boolean v0, p0, LUX0;->U:Z

    iput-boolean v0, p0, LUX0;->V:Z

    iput-boolean v0, p0, LUX0;->W:Z

    iput-boolean v0, p0, LUX0;->X:Z

    iput-boolean v0, p0, LUX0;->Y:Z

    iput-boolean v0, p0, LUX0;->b0:Z

    iput-boolean v0, p0, LUX0;->l0:Z

    iput v0, p0, LUX0;->m0:I

    return-void
.end method

.method public final m0(LoX;)V
    .locals 2

    iget-object v0, p0, LUX0;->D:LoX;

    if-ne v0, p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    if-eqz p1, :cond_1

    invoke-interface {p1, v1}, LoX;->e(LrX;)V

    :cond_1
    if-eqz v0, :cond_2

    invoke-interface {v0, v1}, LoX;->d(LrX;)V

    :cond_2
    :goto_0
    iput-object p1, p0, LUX0;->D:LoX;

    return-void
.end method

.method public final n0(LTX0;)V
    .locals 4

    iput-object p1, p0, LUX0;->A0:LTX0;

    iget-wide v0, p1, LTX0;->c:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, LUX0;->C0:Z

    invoke-virtual {p0}, LUX0;->a0()V

    :cond_0
    return-void
.end method

.method public o0(LNX0;)Z
    .locals 0

    const/4 p1, 0x1

    return p1
.end method

.method public p()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LUX0;->B:Landroidx/media3/common/Format;

    sget-object v0, LTX0;->e:LTX0;

    invoke-virtual {p0, v0}, LUX0;->n0(LTX0;)V

    iget-object v0, p0, LUX0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    invoke-virtual {p0}, LUX0;->I()Z

    return-void
.end method

.method public p0(Landroidx/media3/common/Format;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public abstract q0(LVX0;Landroidx/media3/common/Format;)I
.end method

.method public r(JZ)V
    .locals 0

    const/4 p1, 0x0

    iput-boolean p1, p0, LUX0;->u0:Z

    iput-boolean p1, p0, LUX0;->v0:Z

    iput-boolean p1, p0, LUX0;->x0:Z

    iget-boolean p2, p0, LUX0;->i0:Z

    if-eqz p2, :cond_0

    iget-object p2, p0, LUX0;->x:Lnn;

    invoke-virtual {p2}, Lnn;->t()V

    iget-object p2, p0, LUX0;->w:LJM;

    invoke-virtual {p2}, LJM;->t()V

    iput-boolean p1, p0, LUX0;->j0:Z

    iget-object p2, p0, LUX0;->A:LAd1;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object p3, Landroidx/media3/common/audio/AudioProcessor;->EMPTY_BUFFER:Ljava/nio/ByteBuffer;

    iput-object p3, p2, LAd1;->c:Ljava/lang/Object;

    iput p1, p2, LAd1;->b:I

    const/4 p1, 0x2

    iput p1, p2, LAd1;->a:I

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, LUX0;->I()Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LUX0;->T()V

    :cond_1
    :goto_0
    iget-object p1, p0, LUX0;->A0:LTX0;

    iget-object p1, p1, LTX0;->d:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {p1}, Landroidx/media3/common/util/TimedValueQueue;->size()I

    move-result p1

    if-lez p1, :cond_2

    const/4 p1, 0x1

    iput-boolean p1, p0, LUX0;->w0:Z

    :cond_2
    iget-object p1, p0, LUX0;->A0:LTX0;

    iget-object p1, p1, LTX0;->d:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {p1}, Landroidx/media3/common/util/TimedValueQueue;->clear()V

    iget-object p1, p0, LUX0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    return-void
.end method

.method public final r0(Landroidx/media3/common/Format;)Z
    .locals 5

    sget v0, Landroidx/media3/common/util/Util;->SDK_INT:I

    const/16 v1, 0x17

    const/4 v2, 0x1

    if-ge v0, v1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, LUX0;->K:LJX0;

    if-eqz v0, :cond_6

    iget v0, p0, LUX0;->o0:I

    const/4 v1, 0x3

    if-eq v0, v1, :cond_6

    iget v0, p0, LIm;->h:I

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    iget v0, p0, LUX0;->J:F

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/Format;

    iget-object p1, p0, LIm;->j:[Landroidx/media3/common/Format;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Landroidx/media3/common/Format;

    invoke-virtual {p0, v0, p1}, LUX0;->M(F[Landroidx/media3/common/Format;)F

    move-result p1

    iget v0, p0, LUX0;->O:F

    cmpl-float v3, v0, p1

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    const/high16 v3, -0x40800000    # -1.0f

    cmpl-float v4, p1, v3

    if-nez v4, :cond_4

    iget-boolean p1, p0, LUX0;->p0:Z

    if-eqz p1, :cond_3

    iput v2, p0, LUX0;->n0:I

    iput v1, p0, LUX0;->o0:I

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, LUX0;->i0()V

    invoke-virtual {p0}, LUX0;->T()V

    :goto_0
    const/4 p1, 0x0

    return p1

    :cond_4
    cmpl-float v0, v0, v3

    if-nez v0, :cond_5

    iget v0, p0, LUX0;->t:F

    cmpl-float v0, p1, v0

    if-lez v0, :cond_6

    :cond_5
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "operating-rate"

    invoke-virtual {v0, v1, p1}, Landroid/os/Bundle;->putFloat(Ljava/lang/String;F)V

    iget-object v1, p0, LUX0;->K:LJX0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LJX0;

    invoke-interface {v1, v0}, LJX0;->b(Landroid/os/Bundle;)V

    iput p1, p0, LUX0;->O:F

    :cond_6
    :goto_1
    return v2
.end method

.method public final s0()V
    .locals 4

    iget-object v0, p0, LUX0;->E:LoX;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LoX;

    invoke-interface {v0}, LoX;->c()LGH;

    move-result-object v0

    instance-of v1, v0, LVd0;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    :try_start_0
    iget-object v1, p0, LUX0;->G:Landroid/media/MediaCrypto;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/media/MediaCrypto;

    check-cast v0, LVd0;

    iget-object v0, v0, LVd0;->b:[B

    invoke-virtual {v1, v0}, Landroid/media/MediaCrypto;->setMediaDrmSession([B)V
    :try_end_0
    .catch Landroid/media/MediaCryptoException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    iget-object v1, p0, LUX0;->B:Landroidx/media3/common/Format;

    const/16 v3, 0x1776

    invoke-virtual {p0, v0, v1, v2, v3}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0

    :cond_0
    :goto_0
    iget-object v0, p0, LUX0;->E:LoX;

    invoke-virtual {p0, v0}, LUX0;->m0(LoX;)V

    iput v2, p0, LUX0;->n0:I

    iput v2, p0, LUX0;->o0:I

    return-void
.end method

.method public final t0(J)V
    .locals 1

    iget-object v0, p0, LUX0;->A0:LTX0;

    iget-object v0, v0, LTX0;->d:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {v0, p1, p2}, Landroidx/media3/common/util/TimedValueQueue;->pollFloor(J)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/Format;

    if-nez p1, :cond_0

    iget-boolean p2, p0, LUX0;->C0:Z

    if-eqz p2, :cond_0

    iget-object p2, p0, LUX0;->M:Landroid/media/MediaFormat;

    if-eqz p2, :cond_0

    iget-object p1, p0, LUX0;->A0:LTX0;

    iget-object p1, p1, LTX0;->d:Landroidx/media3/common/util/TimedValueQueue;

    invoke-virtual {p1}, Landroidx/media3/common/util/TimedValueQueue;->pollFirst()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/Format;

    :cond_0
    if-eqz p1, :cond_1

    iput-object p1, p0, LUX0;->C:Landroidx/media3/common/Format;

    goto :goto_0

    :cond_1
    iget-boolean p1, p0, LUX0;->N:Z

    if-eqz p1, :cond_2

    iget-object p1, p0, LUX0;->C:Landroidx/media3/common/Format;

    if-eqz p1, :cond_2

    :goto_0
    iget-object p1, p0, LUX0;->C:Landroidx/media3/common/Format;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroidx/media3/common/Format;

    iget-object p2, p0, LUX0;->M:Landroid/media/MediaFormat;

    invoke-virtual {p0, p1, p2}, LUX0;->Z(Landroidx/media3/common/Format;Landroid/media/MediaFormat;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, LUX0;->N:Z

    iput-boolean p1, p0, LUX0;->C0:Z

    :cond_2
    return-void
.end method

.method public final w([Landroidx/media3/common/Format;JJ)V
    .locals 12

    iget-object p1, p0, LUX0;->A0:LTX0;

    iget-wide v0, p1, LTX0;->c:J

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, v0, v2

    if-nez p1, :cond_0

    new-instance v4, LTX0;

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    move-wide v7, p2

    move-wide/from16 v9, p4

    invoke-direct/range {v4 .. v10}, LTX0;-><init>(JJJ)V

    invoke-virtual {p0, v4}, LUX0;->n0(LTX0;)V

    return-void

    :cond_0
    iget-object p1, p0, LUX0;->z:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-wide v0, p0, LUX0;->s0:J

    cmp-long v4, v0, v2

    if-eqz v4, :cond_1

    iget-wide v4, p0, LUX0;->B0:J

    cmp-long v6, v4, v2

    if-eqz v6, :cond_3

    cmp-long v0, v4, v0

    if-ltz v0, :cond_3

    :cond_1
    new-instance v5, LTX0;

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    move-wide v8, p2

    move-wide/from16 v10, p4

    invoke-direct/range {v5 .. v11}, LTX0;-><init>(JJJ)V

    invoke-virtual {p0, v5}, LUX0;->n0(LTX0;)V

    iget-object p1, p0, LUX0;->A0:LTX0;

    iget-wide p1, p1, LTX0;->c:J

    cmp-long p1, p1, v2

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LUX0;->c0()V

    :cond_2
    return-void

    :cond_3
    new-instance v5, LTX0;

    iget-wide v6, p0, LUX0;->s0:J

    move-wide v8, p2

    move-wide/from16 v10, p4

    invoke-direct/range {v5 .. v11}, LTX0;-><init>(JJJ)V

    invoke-virtual {p1, v5}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    return-void
.end method
