.class public final LD80;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:[B

.field public final b:Landroidx/media3/common/util/ParsableByteArray;

.field public final c:Z

.field public final d:LE80;

.field public e:Lr50;

.field public f:LYc2;

.field public g:I

.field public h:Landroidx/media3/common/Metadata;

.field public i:LH80;

.field public j:I

.field public k:I

.field public l:LC80;

.field public m:I

.field public n:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x2a

    new-array v0, v0, [B

    iput-object v0, p0, LD80;->a:[B

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    const v1, 0x8000

    new-array v1, v1, [B

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Landroidx/media3/common/util/ParsableByteArray;-><init>([BI)V

    iput-object v0, p0, LD80;->b:Landroidx/media3/common/util/ParsableByteArray;

    iput-boolean v2, p0, LD80;->c:Z

    new-instance v0, LE80;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LD80;->d:LE80;

    iput v2, p0, LD80;->g:I

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 31

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget v2, v0, LD80;->g:I

    const/4 v3, 0x0

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-eqz v2, :cond_28

    iget-object v6, v0, LD80;->a:[B

    const/4 v7, 0x2

    if-eq v2, v4, :cond_27

    const/4 v8, 0x4

    const/4 v9, 0x3

    if-eq v2, v7, :cond_25

    const/4 v10, 0x7

    const/4 v11, 0x6

    if-eq v2, v9, :cond_1c

    const-wide/16 v12, 0x0

    const-wide/16 v14, -0x1

    const/4 v6, 0x5

    if-eq v2, v8, :cond_16

    if-ne v2, v6, :cond_15

    iget-object v2, v0, LD80;->f:LYc2;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, LD80;->i:LH80;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, LD80;->l:LC80;

    if-eqz v2, :cond_0

    iget-object v6, v2, Lc1;->e:Ljava/lang/Object;

    check-cast v6, LNn;

    if-eqz v6, :cond_0

    move-object/from16 v6, p2

    invoke-virtual {v2, v1, v6}, Lc1;->v(Lp50;LE80;)I

    move-result v1

    return v1

    :cond_0
    iget-wide v8, v0, LD80;->n:J

    cmp-long v2, v8, v14

    const/4 v6, -0x1

    if-nez v2, :cond_7

    iget-object v2, v0, LD80;->i:LH80;

    invoke-interface {v1}, Lp50;->b()V

    invoke-interface {v1, v4}, Lp50;->f(I)V

    new-array v8, v4, [B

    invoke-interface {v1, v5, v8, v4}, Lp50;->d(I[BI)V

    aget-byte v8, v8, v5

    and-int/2addr v8, v4

    if-ne v8, v4, :cond_1

    move v8, v4

    goto :goto_0

    :cond_1
    move v8, v5

    :goto_0
    invoke-interface {v1, v7}, Lp50;->f(I)V

    if-eqz v8, :cond_2

    goto :goto_1

    :cond_2
    move v10, v11

    :goto_1
    new-instance v7, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v7, v10}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v9

    move v11, v5

    :goto_2
    if-ge v11, v10, :cond_4

    sub-int v14, v10, v11

    invoke-interface {v1, v11, v9, v14}, Lp50;->g(I[BI)I

    move-result v14

    if-ne v14, v6, :cond_3

    goto :goto_3

    :cond_3
    add-int/2addr v11, v14

    goto :goto_2

    :cond_4
    :goto_3
    invoke-virtual {v7, v11}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    invoke-interface {v1}, Lp50;->b()V

    :try_start_0
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUtf8EncodedLong()J

    move-result-wide v6
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v8, :cond_5

    :goto_4
    move-wide v12, v6

    goto :goto_5

    :cond_5
    iget v1, v2, LH80;->b:I

    int-to-long v1, v1

    mul-long/2addr v6, v1

    goto :goto_4

    :catch_0
    move v4, v5

    :goto_5
    if-eqz v4, :cond_6

    iput-wide v12, v0, LD80;->n:J

    goto/16 :goto_d

    :cond_6
    invoke-static {v3, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_7
    iget-object v2, v0, LD80;->b:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v3

    const v7, 0x8000

    if-ge v3, v7, :cond_a

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v8

    sub-int/2addr v7, v3

    invoke-interface {v1, v8, v3, v7}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result v1

    if-ne v1, v6, :cond_8

    goto :goto_6

    :cond_8
    move v4, v5

    :goto_6
    if-nez v4, :cond_9

    add-int/2addr v3, v1

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    goto :goto_7

    :cond_9
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v1

    if-nez v1, :cond_b

    invoke-virtual {v0}, LD80;->d()V

    return v6

    :cond_a
    move v4, v5

    :cond_b
    :goto_7
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    iget v3, v0, LD80;->m:I

    iget v6, v0, LD80;->j:I

    if-ge v3, v6, :cond_c

    sub-int/2addr v6, v3

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v3

    invoke-static {v6, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_c
    iget-object v3, v0, LD80;->i:LH80;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    :goto_8
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v6

    const/16 v7, 0x10

    sub-int/2addr v6, v7

    iget-object v8, v0, LD80;->d:LE80;

    if-gt v3, v6, :cond_e

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v6, v0, LD80;->i:LH80;

    iget v9, v0, LD80;->k:I

    invoke-static {v2, v6, v9, v8}, Lbv2;->l(Landroidx/media3/common/util/ParsableByteArray;LH80;ILE80;)Z

    move-result v6

    if-eqz v6, :cond_d

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-wide v3, v8, LE80;->a:J

    goto :goto_c

    :cond_d
    add-int/lit8 v3, v3, 0x1

    goto :goto_8

    :cond_e
    if-eqz v4, :cond_12

    :goto_9
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v4

    iget v6, v0, LD80;->j:I

    sub-int/2addr v4, v6

    if-gt v3, v4, :cond_11

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :try_start_1
    iget-object v4, v0, LD80;->i:LH80;

    iget v6, v0, LD80;->k:I

    invoke-static {v2, v4, v6, v8}, Lbv2;->l(Landroidx/media3/common/util/ParsableByteArray;LH80;ILE80;)Z

    move-result v4
    :try_end_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_a

    :catch_1
    move v4, v5

    :goto_a
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v6

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v9

    if-le v6, v9, :cond_f

    move v4, v5

    :cond_f
    if-eqz v4, :cond_10

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-wide v3, v8, LE80;->a:J

    goto :goto_c

    :cond_10
    add-int/lit8 v3, v3, 0x1

    goto :goto_9

    :cond_11
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v3

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_b

    :cond_12
    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :goto_b
    move-wide v3, v14

    :goto_c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v6

    sub-int/2addr v6, v1

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v1, v0, LD80;->f:LYc2;

    invoke-interface {v1, v2, v6, v5}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v1, v0, LD80;->m:I

    add-int/2addr v1, v6

    iput v1, v0, LD80;->m:I

    cmp-long v1, v3, v14

    if-eqz v1, :cond_13

    invoke-virtual {v0}, LD80;->d()V

    iput v5, v0, LD80;->m:I

    iput-wide v3, v0, LD80;->n:J

    :cond_13
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v1

    if-ge v1, v7, :cond_14

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v1

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v4

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v6

    invoke-static {v3, v4, v6, v5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    :cond_14
    :goto_d
    return v5

    :cond_15
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_16
    invoke-interface {v1}, Lp50;->b()V

    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v2, v7}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-interface {v1, v5, v4, v7}, Lp50;->d(I[BI)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v2

    shr-int/lit8 v4, v2, 0x2

    const/16 v7, 0x3ffe

    if-ne v4, v7, :cond_1b

    invoke-interface {v1}, Lp50;->b()V

    iput v2, v0, LD80;->k:I

    iget-object v2, v0, LD80;->e:Lr50;

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr50;

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v3

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v25

    iget-object v1, v0, LD80;->i:LH80;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, LD80;->i:LH80;

    iget-object v7, v1, LH80;->k:LQz0;

    if-eqz v7, :cond_17

    new-instance v7, Lgl;

    const/4 v8, 0x1

    invoke-direct {v7, v1, v3, v4, v8}, Lgl;-><init>(Ljava/lang/Object;JI)V

    move/from16 v30, v5

    goto/16 :goto_11

    :cond_17
    cmp-long v7, v25, v14

    if-eqz v7, :cond_1a

    iget-wide v7, v1, LH80;->j:J

    cmp-long v7, v7, v12

    if-lez v7, :cond_1a

    new-instance v16, LC80;

    iget v7, v0, LD80;->k:I

    iget v8, v1, LH80;->c:I

    new-instance v9, Lm;

    const/16 v10, 0x19

    invoke-direct {v9, v1, v10}, Lm;-><init>(Ljava/lang/Object;I)V

    new-instance v10, LH9;

    invoke-direct {v10, v1, v7}, LH9;-><init>(LH80;I)V

    invoke-virtual {v1}, LH80;->b()J

    move-result-wide v19

    iget-wide v12, v1, LH80;->j:J

    iget v7, v1, LH80;->d:I

    if-lez v7, :cond_18

    int-to-long v14, v7

    move/from16 v30, v5

    int-to-long v5, v8

    add-long/2addr v14, v5

    const-wide/16 v5, 0x2

    div-long/2addr v14, v5

    const-wide/16 v5, 0x1

    add-long/2addr v14, v5

    :goto_e
    move-wide/from16 v27, v14

    goto :goto_10

    :cond_18
    move/from16 v30, v5

    iget v5, v1, LH80;->a:I

    iget v6, v1, LH80;->b:I

    if-ne v5, v6, :cond_19

    if-lez v5, :cond_19

    int-to-long v5, v5

    goto :goto_f

    :cond_19
    const-wide/16 v5, 0x1000

    :goto_f
    iget v7, v1, LH80;->g:I

    int-to-long v14, v7

    mul-long/2addr v5, v14

    iget v1, v1, LH80;->h:I

    int-to-long v14, v1

    mul-long/2addr v5, v14

    const-wide/16 v14, 0x8

    div-long/2addr v5, v14

    const-wide/16 v14, 0x40

    add-long/2addr v14, v5

    goto :goto_e

    :goto_10
    invoke-static {v11, v8}, Ljava/lang/Math;->max(II)I

    move-result v29

    move-wide/from16 v23, v3

    move-object/from16 v17, v9

    move-object/from16 v18, v10

    move-wide/from16 v21, v12

    invoke-direct/range {v16 .. v29}, Lc1;-><init>(LOn;LQn;JJJJJI)V

    move-object/from16 v1, v16

    iput-object v1, v0, LD80;->l:LC80;

    iget-object v1, v1, Lc1;->c:Ljava/lang/Object;

    move-object v7, v1

    check-cast v7, LMn;

    goto :goto_11

    :cond_1a
    move/from16 v30, v5

    new-instance v7, Lgl;

    invoke-virtual {v1}, LH80;->b()J

    move-result-wide v3

    invoke-direct {v7, v3, v4}, Lgl;-><init>(J)V

    :goto_11
    invoke-interface {v2, v7}, Lr50;->h(LVO1;)V

    const/4 v1, 0x5

    iput v1, v0, LD80;->g:I

    return v30

    :cond_1b
    invoke-interface {v1}, Lp50;->b()V

    const-string v1, "First frame does not start with sync code."

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_1c
    move/from16 v30, v5

    iget-object v2, v0, LD80;->i:LH80;

    move/from16 v3, v30

    :goto_12
    if-nez v3, :cond_24

    invoke-interface {v1}, Lp50;->b()V

    new-instance v3, Landroidx/media3/common/util/ParsableBitArray;

    new-array v4, v8, [B

    invoke-direct {v3, v4}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    iget-object v4, v3, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    move/from16 v5, v30

    invoke-interface {v1, v5, v4, v8}, Lp50;->d(I[BI)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v4

    invoke-virtual {v3, v10}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    const/16 v12, 0x18

    invoke-virtual {v3, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v3

    add-int/2addr v3, v8

    if-nez v7, :cond_1d

    const/16 v2, 0x26

    new-array v3, v2, [B

    invoke-interface {v1, v3, v5, v2}, Lp50;->readFully([BII)V

    new-instance v2, LH80;

    invoke-direct {v2, v3, v8}, LH80;-><init>([BI)V

    goto/16 :goto_18

    :cond_1d
    if-eqz v2, :cond_23

    iget-object v12, v2, LH80;->l:Landroidx/media3/common/Metadata;

    if-ne v7, v9, :cond_1e

    new-instance v7, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v7, v3}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    invoke-interface {v1, v12, v5, v3}, Lp50;->readFully([BII)V

    invoke-static {v7}, LUv2;->b0(Landroidx/media3/common/util/ParsableByteArray;)LQz0;

    move-result-object v23

    new-instance v13, LH80;

    iget v14, v2, LH80;->a:I

    iget v15, v2, LH80;->b:I

    iget v3, v2, LH80;->c:I

    iget v5, v2, LH80;->d:I

    iget v7, v2, LH80;->e:I

    iget v12, v2, LH80;->g:I

    iget v10, v2, LH80;->h:I

    move/from16 v20, v10

    iget-wide v9, v2, LH80;->j:J

    iget-object v2, v2, LH80;->l:Landroidx/media3/common/Metadata;

    move-object/from16 v24, v2

    move/from16 v16, v3

    move/from16 v17, v5

    move/from16 v18, v7

    move-wide/from16 v21, v9

    move/from16 v19, v12

    invoke-direct/range {v13 .. v24}, LH80;-><init>(IIIIIIIJLQz0;Landroidx/media3/common/Metadata;)V

    move-object v2, v13

    goto/16 :goto_18

    :cond_1e
    if-ne v7, v8, :cond_20

    new-instance v5, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v5, v3}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    const/4 v9, 0x0

    invoke-interface {v1, v7, v9, v3}, Lp50;->readFully([BII)V

    invoke-virtual {v5, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {v5, v9, v9}, LUp2;->b(Landroidx/media3/common/util/ParsableByteArray;ZZ)LGU1;

    move-result-object v3

    iget-object v3, v3, LGU1;->a:Ljava/lang/Object;

    check-cast v3, [Ljava/lang/String;

    invoke-static {v3}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-static {v3}, LUp2;->a(Ljava/util/List;)Landroidx/media3/common/Metadata;

    move-result-object v3

    if-nez v12, :cond_1f

    :goto_13
    move-object/from16 v23, v3

    goto :goto_14

    :cond_1f
    invoke-virtual {v12, v3}, Landroidx/media3/common/Metadata;->copyWithAppendedEntriesFrom(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v3

    goto :goto_13

    :goto_14
    new-instance v12, LH80;

    iget v13, v2, LH80;->a:I

    iget v14, v2, LH80;->b:I

    iget v15, v2, LH80;->c:I

    iget v3, v2, LH80;->d:I

    iget v5, v2, LH80;->e:I

    iget v7, v2, LH80;->g:I

    iget v9, v2, LH80;->h:I

    move/from16 v19, v9

    iget-wide v8, v2, LH80;->j:J

    iget-object v2, v2, LH80;->k:LQz0;

    move-object/from16 v22, v2

    move/from16 v16, v3

    move/from16 v17, v5

    move/from16 v18, v7

    move-wide/from16 v20, v8

    invoke-direct/range {v12 .. v23}, LH80;-><init>(IIIIIIIJLQz0;Landroidx/media3/common/Metadata;)V

    :goto_15
    move-object v2, v12

    goto :goto_18

    :cond_20
    if-ne v7, v11, :cond_22

    new-instance v5, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v5, v3}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    const/4 v9, 0x0

    invoke-interface {v1, v7, v9, v3}, Lp50;->readFully([BII)V

    const/4 v10, 0x4

    invoke-virtual {v5, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {v5}, LLn1;->a(Landroidx/media3/common/util/ParsableByteArray;)LLn1;

    move-result-object v3

    invoke-static {v3}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v3

    new-instance v5, Landroidx/media3/common/Metadata;

    invoke-direct {v5, v3}, Landroidx/media3/common/Metadata;-><init>(Ljava/util/List;)V

    if-nez v12, :cond_21

    :goto_16
    move-object/from16 v23, v5

    goto :goto_17

    :cond_21
    invoke-virtual {v12, v5}, Landroidx/media3/common/Metadata;->copyWithAppendedEntriesFrom(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v5

    goto :goto_16

    :goto_17
    new-instance v12, LH80;

    iget v13, v2, LH80;->a:I

    iget v14, v2, LH80;->b:I

    iget v15, v2, LH80;->c:I

    iget v3, v2, LH80;->d:I

    iget v5, v2, LH80;->e:I

    iget v7, v2, LH80;->g:I

    iget v8, v2, LH80;->h:I

    iget-wide v10, v2, LH80;->j:J

    iget-object v2, v2, LH80;->k:LQz0;

    move-object/from16 v22, v2

    move/from16 v16, v3

    move/from16 v17, v5

    move/from16 v18, v7

    move/from16 v19, v8

    move-wide/from16 v20, v10

    invoke-direct/range {v12 .. v23}, LH80;-><init>(IIIIIIIJLQz0;Landroidx/media3/common/Metadata;)V

    goto :goto_15

    :cond_22
    invoke-interface {v1, v3}, Lp50;->i(I)V

    :goto_18
    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LH80;

    iput-object v3, v0, LD80;->i:LH80;

    move v3, v4

    const/4 v8, 0x4

    const/4 v9, 0x3

    const/4 v10, 0x7

    const/4 v11, 0x6

    const/16 v30, 0x0

    goto/16 :goto_12

    :cond_23
    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v1

    :cond_24
    iget-object v1, v0, LD80;->i:LH80;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, LD80;->i:LH80;

    iget v1, v1, LH80;->c:I

    const/4 v9, 0x6

    invoke-static {v1, v9}, Ljava/lang/Math;->max(II)I

    move-result v1

    iput v1, v0, LD80;->j:I

    iget-object v1, v0, LD80;->f:LYc2;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LYc2;

    iget-object v2, v0, LD80;->i:LH80;

    iget-object v3, v0, LD80;->h:Landroidx/media3/common/Metadata;

    invoke-virtual {v2, v6, v3}, LH80;->c([BLandroidx/media3/common/Metadata;)Landroidx/media3/common/Format;

    move-result-object v2

    invoke-interface {v1, v2}, LYc2;->c(Landroidx/media3/common/Format;)V

    const/4 v10, 0x4

    iput v10, v0, LD80;->g:I

    const/4 v9, 0x0

    return v9

    :cond_25
    move v9, v5

    move v10, v8

    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v2, v10}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-interface {v1, v4, v9, v10}, Lp50;->readFully([BII)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v1

    const-wide/32 v4, 0x664c6143

    cmp-long v1, v1, v4

    if-nez v1, :cond_26

    const/4 v1, 0x3

    iput v1, v0, LD80;->g:I

    return v9

    :cond_26
    const-string v1, "Failed to read FLAC stream marker."

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_27
    move v9, v5

    array-length v2, v6

    invoke-interface {v1, v9, v6, v2}, Lp50;->d(I[BI)V

    invoke-interface {v1}, Lp50;->b()V

    iput v7, v0, LD80;->g:I

    return v9

    :cond_28
    invoke-interface {v1}, Lp50;->b()V

    invoke-interface {v1}, Lp50;->e()J

    move-result-wide v5

    iget-boolean v2, v0, LD80;->c:Z

    if-nez v2, :cond_29

    move-object v2, v3

    goto :goto_19

    :cond_29
    sget-object v2, LBq0;->b:LHT;

    :goto_19
    new-instance v7, Lsr2;

    const/16 v8, 0x11

    invoke-direct {v7, v8}, Lsr2;-><init>(I)V

    invoke-virtual {v7, v1, v2}, Lsr2;->S(Lp50;Lzq0;)Landroidx/media3/common/Metadata;

    move-result-object v2

    if-eqz v2, :cond_2b

    invoke-virtual {v2}, Landroidx/media3/common/Metadata;->length()I

    move-result v7

    if-nez v7, :cond_2a

    goto :goto_1a

    :cond_2a
    move-object v3, v2

    :cond_2b
    :goto_1a
    invoke-interface {v1}, Lp50;->e()J

    move-result-wide v7

    sub-long/2addr v7, v5

    long-to-int v2, v7

    invoke-interface {v1, v2}, Lp50;->i(I)V

    iput-object v3, v0, LD80;->h:Landroidx/media3/common/Metadata;

    iput v4, v0, LD80;->g:I

    const/16 v30, 0x0

    return v30
.end method

.method public final b(Lp50;)Z
    .locals 6

    new-instance v0, Lsr2;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, Lsr2;-><init>(I)V

    sget-object v1, LBq0;->b:LHT;

    invoke-virtual {v0, p1, v1}, Lsr2;->S(Lp50;Lzq0;)Landroidx/media3/common/Metadata;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroidx/media3/common/Metadata;->length()I

    move-result v0

    :cond_0
    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    check-cast p1, LiO;

    const/4 v3, 0x0

    invoke-virtual {p1, v2, v3, v1, v3}, LiO;->a([BIIZ)Z

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v0

    const-wide/32 v4, 0x664c6143

    cmp-long p1, v0, v4

    if-nez p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    return v3
.end method

.method public final c(JJ)V
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long p1, p1, v0

    const/4 p2, 0x0

    if-nez p1, :cond_0

    iput p2, p0, LD80;->g:I

    goto :goto_0

    :cond_0
    iget-object p1, p0, LD80;->l:LC80;

    if-eqz p1, :cond_1

    invoke-virtual {p1, p3, p4}, Lc1;->C(J)V

    :cond_1
    :goto_0
    cmp-long p1, p3, v0

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    const-wide/16 v0, -0x1

    :goto_1
    iput-wide v0, p0, LD80;->n:J

    iput p2, p0, LD80;->m:I

    iget-object p1, p0, LD80;->b:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    return-void
.end method

.method public final d()V
    .locals 11

    iget-wide v0, p0, LD80;->n:J

    const-wide/32 v2, 0xf4240

    mul-long/2addr v0, v2

    iget-object v2, p0, LD80;->i:LH80;

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LH80;

    iget v2, v2, LH80;->e:I

    int-to-long v2, v2

    div-long v5, v0, v2

    iget-object v0, p0, LD80;->f:LYc2;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v4, v0

    check-cast v4, LYc2;

    iget v8, p0, LD80;->m:I

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x1

    invoke-interface/range {v4 .. v10}, LYc2;->a(JIIILXc2;)V

    return-void
.end method

.method public final l(Lr50;)V
    .locals 2

    iput-object p1, p0, LD80;->e:Lr50;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object v0

    iput-object v0, p0, LD80;->f:LYc2;

    invoke-interface {p1}, Lr50;->k()V

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
