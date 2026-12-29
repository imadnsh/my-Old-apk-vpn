.class public final Liv1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:Landroidx/media3/common/util/TimestampAdjuster;

.field public final b:Landroid/util/SparseArray;

.field public final c:Landroidx/media3/common/util/ParsableByteArray;

.field public final d:Lgv1;

.field public e:Z

.field public f:Z

.field public g:Z

.field public h:J

.field public i:LC80;

.field public j:Lr50;

.field public k:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    new-instance v0, Landroidx/media3/common/util/TimestampAdjuster;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/media3/common/util/TimestampAdjuster;-><init>(J)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Liv1;->a:Landroidx/media3/common/util/TimestampAdjuster;

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v1, 0x1000

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object v0, p0, Liv1;->c:Landroidx/media3/common/util/ParsableByteArray;

    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Liv1;->b:Landroid/util/SparseArray;

    new-instance v0, Lgv1;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lgv1;-><init>(I)V

    iput-object v0, p0, Liv1;->d:Lgv1;

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v0, Liv1;->j:Lr50;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v13

    const-wide/16 v18, -0x1

    cmp-long v3, v13, v18

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    const/16 v7, 0x1ba

    iget-object v8, v0, Liv1;->d:Lgv1;

    const/4 v9, 0x4

    const/4 v10, 0x1

    const/4 v11, 0x0

    if-eqz v3, :cond_a

    iget-boolean v12, v8, Lgv1;->c:Z

    iget-object v15, v8, Lgv1;->b:Landroidx/media3/common/util/ParsableByteArray;

    if-nez v12, :cond_a

    iget-object v3, v8, Lgv1;->a:Landroidx/media3/common/util/TimestampAdjuster;

    iget-boolean v12, v8, Lgv1;->e:Z

    const-wide/16 v13, 0x4e20

    if-nez v12, :cond_3

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v3

    invoke-static {v13, v14, v3, v4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v12

    long-to-int v12, v12

    int-to-long v13, v12

    sub-long/2addr v3, v13

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v13

    cmp-long v13, v13, v3

    if-eqz v13, :cond_0

    iput-wide v3, v2, LE80;->a:J

    return v10

    :cond_0
    invoke-virtual {v15, v12}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-interface {v1}, Lp50;->b()V

    invoke-virtual {v15}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-interface {v1, v11, v2, v12}, Lp50;->d(I[BI)V

    invoke-virtual {v15}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual {v15}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    sub-int/2addr v2, v9

    :goto_0
    if-lt v2, v1, :cond_2

    invoke-virtual {v15}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    invoke-static {v2, v3}, Lgv1;->b(I[B)I

    move-result v3

    if-ne v3, v7, :cond_1

    add-int/lit8 v3, v2, 0x4

    invoke-virtual {v15, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-static {v15}, Lgv1;->c(Landroidx/media3/common/util/ParsableByteArray;)J

    move-result-wide v3

    cmp-long v9, v3, v5

    if-eqz v9, :cond_1

    move-wide v5, v3

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, -0x1

    goto :goto_0

    :cond_2
    :goto_1
    iput-wide v5, v8, Lgv1;->g:J

    iput-boolean v10, v8, Lgv1;->e:Z

    return v11

    :cond_3
    move-wide/from16 v16, v5

    const/4 v12, 0x3

    iget-wide v4, v8, Lgv1;->g:J

    cmp-long v4, v4, v16

    if-nez v4, :cond_4

    sget-object v2, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    invoke-virtual {v15, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    iput-boolean v10, v8, Lgv1;->c:Z

    invoke-interface {v1}, Lp50;->b()V

    return v11

    :cond_4
    iget-boolean v4, v8, Lgv1;->d:Z

    if-nez v4, :cond_8

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v3

    invoke-static {v13, v14, v3, v4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v3

    long-to-int v3, v3

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v4

    int-to-long v13, v11

    cmp-long v4, v4, v13

    if-eqz v4, :cond_5

    iput-wide v13, v2, LE80;->a:J

    return v10

    :cond_5
    invoke-virtual {v15, v3}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-interface {v1}, Lp50;->b()V

    invoke-virtual {v15}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-interface {v1, v11, v2, v3}, Lp50;->d(I[BI)V

    invoke-virtual {v15}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual {v15}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    :goto_2
    add-int/lit8 v3, v2, -0x3

    if-ge v1, v3, :cond_7

    invoke-virtual {v15}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    invoke-static {v1, v3}, Lgv1;->b(I[B)I

    move-result v3

    if-ne v3, v7, :cond_6

    add-int/lit8 v3, v1, 0x4

    invoke-virtual {v15, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-static {v15}, Lgv1;->c(Landroidx/media3/common/util/ParsableByteArray;)J

    move-result-wide v3

    cmp-long v5, v3, v16

    if-eqz v5, :cond_6

    move-wide v5, v3

    goto :goto_3

    :cond_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_7
    move-wide/from16 v5, v16

    :goto_3
    iput-wide v5, v8, Lgv1;->f:J

    iput-boolean v10, v8, Lgv1;->d:Z

    return v11

    :cond_8
    iget-wide v4, v8, Lgv1;->f:J

    cmp-long v2, v4, v16

    if-nez v2, :cond_9

    sget-object v2, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    invoke-virtual {v15, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    iput-boolean v10, v8, Lgv1;->c:Z

    invoke-interface {v1}, Lp50;->b()V

    return v11

    :cond_9
    invoke-virtual {v3, v4, v5}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    move-result-wide v4

    iget-wide v6, v8, Lgv1;->g:J

    invoke-virtual {v3, v6, v7}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestampGreaterThanPreviousTimestamp(J)J

    move-result-wide v2

    sub-long/2addr v2, v4

    iput-wide v2, v8, Lgv1;->h:J

    sget-object v2, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    invoke-virtual {v15, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    iput-boolean v10, v8, Lgv1;->c:Z

    invoke-interface {v1}, Lp50;->b()V

    return v11

    :cond_a
    move-wide/from16 v16, v5

    const/4 v12, 0x3

    iget-boolean v4, v0, Liv1;->k:Z

    if-nez v4, :cond_c

    iput-boolean v10, v0, Liv1;->k:Z

    iget-wide v4, v8, Lgv1;->h:J

    cmp-long v6, v4, v16

    if-eqz v6, :cond_b

    move-wide v5, v4

    new-instance v4, LC80;

    iget-object v8, v8, Lgv1;->a:Landroidx/media3/common/util/TimestampAdjuster;

    move-wide v15, v5

    new-instance v5, LeZ;

    const/16 v6, 0xd

    invoke-direct {v5, v6}, LeZ;-><init>(I)V

    new-instance v6, LHw0;

    invoke-direct {v6, v8}, LHw0;-><init>(Landroidx/media3/common/util/TimestampAdjuster;)V

    const-wide/16 v20, 0x1

    add-long v20, v15, v20

    move/from16 v17, v7

    move-wide v7, v15

    const-wide/16 v15, 0xbc

    move/from16 v22, v17

    const/16 v17, 0x3e8

    move/from16 v24, v11

    move/from16 v23, v12

    const-wide/16 v11, 0x0

    move/from16 v25, v3

    move v3, v9

    move-wide/from16 v9, v20

    invoke-direct/range {v4 .. v17}, Lc1;-><init>(LOn;LQn;JJJJJI)V

    iput-object v4, v0, Liv1;->i:LC80;

    iget-object v5, v0, Liv1;->j:Lr50;

    iget-object v4, v4, Lc1;->c:Ljava/lang/Object;

    check-cast v4, LMn;

    invoke-interface {v5, v4}, Lr50;->h(LVO1;)V

    goto :goto_4

    :cond_b
    move/from16 v25, v3

    move-wide v7, v4

    move v3, v9

    iget-object v4, v0, Liv1;->j:Lr50;

    new-instance v5, Lgl;

    invoke-direct {v5, v7, v8}, Lgl;-><init>(J)V

    invoke-interface {v4, v5}, Lr50;->h(LVO1;)V

    goto :goto_4

    :cond_c
    move/from16 v25, v3

    move v3, v9

    :goto_4
    iget-object v4, v0, Liv1;->i:LC80;

    if-eqz v4, :cond_d

    iget-object v5, v4, Lc1;->e:Ljava/lang/Object;

    check-cast v5, LNn;

    if-eqz v5, :cond_d

    invoke-virtual {v4, v1, v2}, Lc1;->v(Lp50;LE80;)I

    move-result v1

    return v1

    :cond_d
    invoke-interface {v1}, Lp50;->b()V

    if-eqz v25, :cond_e

    invoke-interface {v1}, Lp50;->e()J

    move-result-wide v4

    sub-long/2addr v13, v4

    goto :goto_5

    :cond_e
    move-wide/from16 v13, v18

    :goto_5
    cmp-long v2, v13, v18

    if-eqz v2, :cond_f

    const-wide/16 v4, 0x4

    cmp-long v2, v13, v4

    if-gez v2, :cond_f

    goto :goto_6

    :cond_f
    iget-object v2, v0, Liv1;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    const/4 v5, 0x1

    const/4 v6, 0x0

    invoke-interface {v1, v4, v6, v3, v5}, Lp50;->a([BIIZ)Z

    move-result v4

    if-nez v4, :cond_10

    goto :goto_6

    :cond_10
    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    const/16 v7, 0x1b9

    if-ne v4, v7, :cond_11

    :goto_6
    const/4 v1, -0x1

    return v1

    :cond_11
    const/16 v7, 0x1ba

    if-ne v4, v7, :cond_12

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    const/16 v4, 0xa

    invoke-interface {v1, v6, v3, v4}, Lp50;->d(I[BI)V

    const/16 v3, 0x9

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v2

    and-int/lit8 v2, v2, 0x7

    add-int/lit8 v2, v2, 0xe

    invoke-interface {v1, v2}, Lp50;->i(I)V

    return v6

    :cond_12
    const/16 v7, 0x1bb

    const/4 v8, 0x2

    const/4 v9, 0x6

    if-ne v4, v7, :cond_13

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    invoke-interface {v1, v6, v3, v8}, Lp50;->d(I[BI)V

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v2

    add-int/2addr v2, v9

    invoke-interface {v1, v2}, Lp50;->i(I)V

    return v6

    :cond_13
    and-int/lit16 v7, v4, -0x100

    const/16 v10, 0x8

    shr-int/2addr v7, v10

    if-eq v7, v5, :cond_14

    invoke-interface {v1, v5}, Lp50;->i(I)V

    return v6

    :cond_14
    and-int/lit16 v7, v4, 0xff

    iget-object v11, v0, Liv1;->b:Landroid/util/SparseArray;

    invoke-virtual {v11, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lhv1;

    iget-boolean v13, v0, Liv1;->e:Z

    if-nez v13, :cond_1a

    if-nez v12, :cond_18

    const/16 v13, 0xbd

    if-ne v7, v13, :cond_15

    new-instance v4, Ls2;

    invoke-direct {v4}, Ls2;-><init>()V

    iput-boolean v5, v0, Liv1;->f:Z

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v13

    iput-wide v13, v0, Liv1;->h:J

    goto :goto_7

    :cond_15
    and-int/lit16 v13, v4, 0xe0

    const/16 v14, 0xc0

    const/4 v15, 0x0

    if-ne v13, v14, :cond_16

    new-instance v4, LB21;

    invoke-direct {v4, v15, v6}, LB21;-><init>(Ljava/lang/String;I)V

    iput-boolean v5, v0, Liv1;->f:Z

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v13

    iput-wide v13, v0, Liv1;->h:J

    goto :goto_7

    :cond_16
    and-int/lit16 v4, v4, 0xf0

    const/16 v13, 0xe0

    if-ne v4, v13, :cond_17

    new-instance v4, LZi0;

    invoke-direct {v4, v15}, LZi0;-><init>(LLk2;)V

    iput-boolean v5, v0, Liv1;->g:Z

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v13

    iput-wide v13, v0, Liv1;->h:J

    goto :goto_7

    :cond_17
    move-object v4, v15

    :goto_7
    if-eqz v4, :cond_18

    new-instance v12, LUL;

    const/16 v13, 0x100

    invoke-direct {v12, v7, v13}, LUL;-><init>(II)V

    iget-object v13, v0, Liv1;->j:Lr50;

    invoke-interface {v4, v13, v12}, LnZ;->e(Lr50;LUL;)V

    new-instance v12, Lhv1;

    iget-object v13, v0, Liv1;->a:Landroidx/media3/common/util/TimestampAdjuster;

    invoke-direct {v12, v4, v13}, Lhv1;-><init>(LnZ;Landroidx/media3/common/util/TimestampAdjuster;)V

    invoke-virtual {v11, v7, v12}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_18
    iget-boolean v4, v0, Liv1;->f:Z

    if-eqz v4, :cond_19

    iget-boolean v4, v0, Liv1;->g:Z

    if-eqz v4, :cond_19

    iget-wide v13, v0, Liv1;->h:J

    const-wide/16 v15, 0x2000

    add-long/2addr v13, v15

    goto :goto_8

    :cond_19
    const-wide/32 v13, 0x100000

    :goto_8
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v15

    cmp-long v4, v15, v13

    if-lez v4, :cond_1a

    iput-boolean v5, v0, Liv1;->e:Z

    iget-object v4, v0, Liv1;->j:Lr50;

    invoke-interface {v4}, Lr50;->k()V

    :cond_1a
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-interface {v1, v6, v4, v8}, Lp50;->d(I[BI)V

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v4

    add-int/2addr v4, v9

    if-nez v12, :cond_1b

    invoke-interface {v1, v4}, Lp50;->i(I)V

    return v6

    :cond_1b
    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    invoke-interface {v1, v7, v6, v4}, Lp50;->readFully([BII)V

    invoke-virtual {v2, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v1, v12, Lhv1;->a:LnZ;

    iget-object v4, v12, Lhv1;->c:Landroidx/media3/common/util/ParsableBitArray;

    iget-object v7, v4, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    const/4 v8, 0x3

    invoke-virtual {v2, v7, v6, v8}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-virtual {v4, v6}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    iput-boolean v7, v12, Lhv1;->d:Z

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    iput-boolean v7, v12, Lhv1;->e:Z

    invoke-virtual {v4, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    iget-object v8, v4, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-virtual {v2, v8, v6, v7}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-virtual {v4, v6}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    iget-object v7, v12, Lhv1;->b:Landroidx/media3/common/util/TimestampAdjuster;

    const-wide/16 v8, 0x0

    iput-wide v8, v12, Lhv1;->g:J

    iget-boolean v8, v12, Lhv1;->d:Z

    if-eqz v8, :cond_1d

    invoke-virtual {v4, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v8, 0x3

    invoke-virtual {v4, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    int-to-long v8, v9

    const/16 v10, 0x1e

    shl-long/2addr v8, v10

    invoke-virtual {v4, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v11, 0xf

    invoke-virtual {v4, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    shl-int/2addr v13, v11

    int-to-long v13, v13

    or-long/2addr v8, v13

    invoke-virtual {v4, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v4, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    int-to-long v13, v13

    or-long/2addr v8, v13

    invoke-virtual {v4, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    iget-boolean v13, v12, Lhv1;->f:Z

    if-nez v13, :cond_1c

    iget-boolean v13, v12, Lhv1;->e:Z

    if-eqz v13, :cond_1c

    invoke-virtual {v4, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v13, 0x3

    invoke-virtual {v4, v13}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    int-to-long v13, v13

    shl-long/2addr v13, v10

    invoke-virtual {v4, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v4, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    shl-int/2addr v10, v11

    move-object v15, v7

    int-to-long v6, v10

    or-long/2addr v6, v13

    invoke-virtual {v4, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v4, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    int-to-long v10, v10

    or-long/2addr v6, v10

    invoke-virtual {v4, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v15, v6, v7}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    iput-boolean v5, v12, Lhv1;->f:Z

    goto :goto_9

    :cond_1c
    move-object v15, v7

    :goto_9
    invoke-virtual {v15, v8, v9}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    move-result-wide v4

    iput-wide v4, v12, Lhv1;->g:J

    :cond_1d
    iget-wide v4, v12, Lhv1;->g:J

    invoke-interface {v1, v3, v4, v5}, LnZ;->f(IJ)V

    invoke-interface {v1, v2}, LnZ;->a(Landroidx/media3/common/util/ParsableByteArray;)V

    const/4 v6, 0x0

    invoke-interface {v1, v6}, LnZ;->d(Z)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->capacity()I

    move-result v1

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    return v6
.end method

.method public final b(Lp50;)Z
    .locals 9

    const/16 v0, 0xe

    new-array v1, v0, [B

    check-cast p1, LiO;

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2, v0, v2}, LiO;->a([BIIZ)Z

    aget-byte v0, v1, v2

    and-int/lit16 v0, v0, 0xff

    shl-int/lit8 v0, v0, 0x18

    const/4 v3, 0x1

    aget-byte v4, v1, v3

    and-int/lit16 v4, v4, 0xff

    shl-int/lit8 v4, v4, 0x10

    or-int/2addr v0, v4

    const/4 v4, 0x2

    aget-byte v5, v1, v4

    and-int/lit16 v5, v5, 0xff

    const/16 v6, 0x8

    shl-int/2addr v5, v6

    or-int/2addr v0, v5

    const/4 v5, 0x3

    aget-byte v7, v1, v5

    and-int/lit16 v7, v7, 0xff

    or-int/2addr v0, v7

    const/16 v7, 0x1ba

    if-eq v7, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x4

    aget-byte v7, v1, v0

    and-int/lit16 v7, v7, 0xc4

    const/16 v8, 0x44

    if-eq v7, v8, :cond_1

    goto :goto_0

    :cond_1
    const/4 v7, 0x6

    aget-byte v7, v1, v7

    and-int/2addr v7, v0

    if-eq v7, v0, :cond_2

    goto :goto_0

    :cond_2
    aget-byte v7, v1, v6

    and-int/2addr v7, v0

    if-eq v7, v0, :cond_3

    goto :goto_0

    :cond_3
    const/16 v0, 0x9

    aget-byte v0, v1, v0

    and-int/2addr v0, v3

    if-eq v0, v3, :cond_4

    goto :goto_0

    :cond_4
    const/16 v0, 0xc

    aget-byte v0, v1, v0

    and-int/2addr v0, v5

    if-eq v0, v5, :cond_5

    goto :goto_0

    :cond_5
    const/16 v0, 0xd

    aget-byte v0, v1, v0

    and-int/lit8 v0, v0, 0x7

    invoke-virtual {p1, v0, v2}, LiO;->j(IZ)Z

    invoke-virtual {p1, v1, v2, v5, v2}, LiO;->a([BIIZ)Z

    aget-byte p1, v1, v2

    and-int/lit16 p1, p1, 0xff

    shl-int/lit8 p1, p1, 0x10

    aget-byte v0, v1, v3

    and-int/lit16 v0, v0, 0xff

    shl-int/2addr v0, v6

    or-int/2addr p1, v0

    aget-byte v0, v1, v4

    and-int/lit16 v0, v0, 0xff

    or-int/2addr p1, v0

    if-ne v3, p1, :cond_6

    return v3

    :cond_6
    :goto_0
    return v2
.end method

.method public final c(JJ)V
    .locals 6

    iget-object p1, p0, Liv1;->a:Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {p1}, Landroidx/media3/common/util/TimestampAdjuster;->getTimestampOffsetUs()J

    move-result-wide v0

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p2, v0, v2

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-nez p2, :cond_0

    move p2, v0

    goto :goto_0

    :cond_0
    move p2, v1

    :goto_0
    if-nez p2, :cond_2

    invoke-virtual {p1}, Landroidx/media3/common/util/TimestampAdjuster;->getFirstSampleTimestampUs()J

    move-result-wide v4

    cmp-long p2, v4, v2

    if-eqz p2, :cond_1

    const-wide/16 v2, 0x0

    cmp-long p2, v4, v2

    if-eqz p2, :cond_1

    cmp-long p2, v4, p3

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    move p2, v0

    :cond_2
    if-eqz p2, :cond_3

    invoke-virtual {p1, p3, p4}, Landroidx/media3/common/util/TimestampAdjuster;->reset(J)V

    :cond_3
    iget-object p1, p0, Liv1;->i:LC80;

    if-eqz p1, :cond_4

    invoke-virtual {p1, p3, p4}, Lc1;->C(J)V

    :cond_4
    move p1, v1

    :goto_2
    iget-object p2, p0, Liv1;->b:Landroid/util/SparseArray;

    invoke-virtual {p2}, Landroid/util/SparseArray;->size()I

    move-result p3

    if-ge p1, p3, :cond_5

    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Lhv1;

    iput-boolean v1, p2, Lhv1;->f:Z

    iget-object p2, p2, Lhv1;->a:LnZ;

    invoke-interface {p2}, LnZ;->c()V

    add-int/lit8 p1, p1, 0x1

    goto :goto_2

    :cond_5
    return-void
.end method

.method public final l(Lr50;)V
    .locals 0

    iput-object p1, p0, Liv1;->j:Lr50;

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
