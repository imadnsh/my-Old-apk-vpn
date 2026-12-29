.class public final LII0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# instance fields
.field public final a:Ljava/lang/String;

.field public final b:I

.field public final c:Landroidx/media3/common/util/ParsableByteArray;

.field public final d:Landroidx/media3/common/util/ParsableBitArray;

.field public e:LYc2;

.field public f:Ljava/lang/String;

.field public g:Landroidx/media3/common/Format;

.field public h:I

.field public i:I

.field public j:I

.field public k:I

.field public l:J

.field public m:Z

.field public n:I

.field public o:I

.field public p:I

.field public q:Z

.field public r:J

.field public s:I

.field public t:J

.field public u:I

.field public v:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LII0;->a:Ljava/lang/String;

    iput p2, p0, LII0;->b:I

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/16 p2, 0x400

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, LII0;->c:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p2, Landroidx/media3/common/util/ParsableBitArray;

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object p1

    invoke-direct {p2, p1}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    iput-object p2, p0, LII0;->d:Landroidx/media3/common/util/ParsableBitArray;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, LII0;->l:J

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 19

    move-object/from16 v0, p0

    iget-object v1, v0, LII0;->e:LYc2;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    :goto_0
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v1

    if-lez v1, :cond_1e

    iget v1, v0, LII0;->h:I

    const/16 v2, 0x56

    const/4 v3, 0x1

    if-eqz v1, :cond_1d

    const/4 v4, 0x2

    const/4 v5, 0x0

    if-eq v1, v3, :cond_1b

    const/16 v2, 0x8

    iget-object v6, v0, LII0;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v7, 0x3

    iget-object v8, v0, LII0;->d:Landroidx/media3/common/util/ParsableBitArray;

    if-eq v1, v4, :cond_19

    if-ne v1, v7, :cond_18

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v1

    iget v9, v0, LII0;->j:I

    iget v10, v0, LII0;->i:I

    sub-int/2addr v9, v10

    invoke-static {v1, v9}, Ljava/lang/Math;->min(II)I

    move-result v1

    iget-object v9, v8, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    iget v10, v0, LII0;->i:I

    move-object/from16 v11, p1

    invoke-virtual {v11, v9, v10, v1}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget v9, v0, LII0;->i:I

    add-int/2addr v9, v1

    iput v9, v0, LII0;->i:I

    iget v1, v0, LII0;->j:I

    if-ne v9, v1, :cond_0

    invoke-virtual {v8, v5}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v1

    if-nez v1, :cond_f

    iput-boolean v3, v0, LII0;->m:Z

    invoke-virtual {v8, v3}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v1

    if-ne v1, v3, :cond_1

    invoke-virtual {v8, v3}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    goto :goto_1

    :cond_1
    move v10, v5

    :goto_1
    iput v10, v0, LII0;->n:I

    if-nez v10, :cond_e

    if-ne v1, v3, :cond_2

    invoke-virtual {v8, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    add-int/2addr v10, v3

    mul-int/2addr v10, v2

    invoke-virtual {v8, v10}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    :cond_2
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v10

    if-eqz v10, :cond_d

    const/4 v10, 0x6

    invoke-virtual {v8, v10}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v12

    iput v12, v0, LII0;->o:I

    const/4 v12, 0x4

    invoke-virtual {v8, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    invoke-virtual {v8, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v14

    if-nez v13, :cond_c

    if-nez v14, :cond_c

    if-nez v1, :cond_3

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->getPosition()I

    move-result v13

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->bitsLeft()I

    move-result v14

    invoke-static {v8, v3}, LLV1;->Q(Landroidx/media3/common/util/ParsableBitArray;Z)Lq;

    move-result-object v15

    iget-object v9, v15, Lq;->a:Ljava/lang/String;

    iput-object v9, v0, LII0;->v:Ljava/lang/String;

    iget v9, v15, Lq;->b:I

    iput v9, v0, LII0;->s:I

    iget v9, v15, Lq;->c:I

    iput v9, v0, LII0;->u:I

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->bitsLeft()I

    move-result v9

    sub-int/2addr v14, v9

    invoke-virtual {v8, v13}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    add-int/lit8 v9, v14, 0x7

    div-int/2addr v9, v2

    new-array v9, v9, [B

    invoke-virtual {v8, v9, v5, v14}, Landroidx/media3/common/util/ParsableBitArray;->readBits([BII)V

    new-instance v13, Landroidx/media3/common/Format$Builder;

    invoke-direct {v13}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v14, v0, LII0;->f:Ljava/lang/String;

    invoke-virtual {v13, v14}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v13

    const-string v14, "audio/mp4a-latm"

    invoke-virtual {v13, v14}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v13

    iget-object v14, v0, LII0;->v:Ljava/lang/String;

    invoke-virtual {v13, v14}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v13

    iget v14, v0, LII0;->u:I

    invoke-virtual {v13, v14}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v13

    iget v14, v0, LII0;->s:I

    invoke-virtual {v13, v14}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v13

    invoke-static {v9}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v9

    invoke-virtual {v13, v9}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v9

    iget-object v13, v0, LII0;->a:Ljava/lang/String;

    invoke-virtual {v9, v13}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v9

    iget v13, v0, LII0;->b:I

    invoke-virtual {v9, v13}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v9

    invoke-virtual {v9}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v9

    iget-object v13, v0, LII0;->g:Landroidx/media3/common/Format;

    invoke-virtual {v9, v13}, Landroidx/media3/common/Format;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-nez v13, :cond_4

    iput-object v9, v0, LII0;->g:Landroidx/media3/common/Format;

    iget v13, v9, Landroidx/media3/common/Format;->sampleRate:I

    int-to-long v13, v13

    const-wide/32 v17, 0x3d090000

    div-long v13, v17, v13

    iput-wide v13, v0, LII0;->t:J

    iget-object v13, v0, LII0;->e:LYc2;

    invoke-interface {v13, v9}, LYc2;->c(Landroidx/media3/common/Format;)V

    goto :goto_2

    :cond_3
    invoke-virtual {v8, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    add-int/2addr v9, v3

    mul-int/2addr v9, v2

    invoke-virtual {v8, v9}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    int-to-long v13, v9

    long-to-int v9, v13

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->bitsLeft()I

    move-result v13

    invoke-static {v8, v3}, LLV1;->Q(Landroidx/media3/common/util/ParsableBitArray;Z)Lq;

    move-result-object v14

    iget-object v15, v14, Lq;->a:Ljava/lang/String;

    iput-object v15, v0, LII0;->v:Ljava/lang/String;

    iget v15, v14, Lq;->b:I

    iput v15, v0, LII0;->s:I

    iget v14, v14, Lq;->c:I

    iput v14, v0, LII0;->u:I

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->bitsLeft()I

    move-result v14

    sub-int/2addr v13, v14

    sub-int/2addr v9, v13

    invoke-virtual {v8, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_4
    :goto_2
    invoke-virtual {v8, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    iput v9, v0, LII0;->p:I

    if-eqz v9, :cond_9

    if-eq v9, v3, :cond_8

    if-eq v9, v7, :cond_7

    if-eq v9, v12, :cond_7

    const/4 v7, 0x5

    if-eq v9, v7, :cond_7

    if-eq v9, v10, :cond_6

    const/4 v7, 0x7

    if-ne v9, v7, :cond_5

    goto :goto_3

    :cond_5
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_6
    :goto_3
    invoke-virtual {v8, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_4

    :cond_7
    invoke-virtual {v8, v10}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_4

    :cond_8
    const/16 v7, 0x9

    invoke-virtual {v8, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_4

    :cond_9
    invoke-virtual {v8, v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :goto_4
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    iput-boolean v7, v0, LII0;->q:Z

    const-wide/16 v9, 0x0

    iput-wide v9, v0, LII0;->r:J

    if-eqz v7, :cond_b

    if-ne v1, v3, :cond_a

    invoke-virtual {v8, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v1

    add-int/2addr v1, v3

    mul-int/2addr v1, v2

    invoke-virtual {v8, v1}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v1

    int-to-long v9, v1

    iput-wide v9, v0, LII0;->r:J

    goto :goto_5

    :cond_a
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v1

    iget-wide v9, v0, LII0;->r:J

    shl-long/2addr v9, v2

    invoke-virtual {v8, v2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v4

    int-to-long v12, v4

    add-long/2addr v9, v12

    iput-wide v9, v0, LII0;->r:J

    if-nez v1, :cond_a

    :cond_b
    :goto_5
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v1

    if-eqz v1, :cond_10

    invoke-virtual {v8, v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_6

    :cond_c
    const/4 v1, 0x0

    invoke-static {v1, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_d
    const/4 v1, 0x0

    invoke-static {v1, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_e
    const/4 v1, 0x0

    invoke-static {v1, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_f
    iget-boolean v1, v0, LII0;->m:Z

    if-nez v1, :cond_10

    goto :goto_a

    :cond_10
    :goto_6
    iget v1, v0, LII0;->n:I

    if-nez v1, :cond_17

    iget v1, v0, LII0;->o:I

    if-nez v1, :cond_16

    iget v1, v0, LII0;->p:I

    if-nez v1, :cond_15

    move v1, v5

    :goto_7
    invoke-virtual {v8, v2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v4

    add-int/2addr v1, v4

    const/16 v7, 0xff

    if-eq v4, v7, :cond_14

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableBitArray;->getPosition()I

    move-result v2

    and-int/lit8 v4, v2, 0x7

    if-nez v4, :cond_11

    shr-int/lit8 v2, v2, 0x3

    invoke-virtual {v6, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_8

    :cond_11
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    mul-int/lit8 v4, v1, 0x8

    invoke-virtual {v8, v2, v5, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits([BII)V

    invoke-virtual {v6, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :goto_8
    iget-object v2, v0, LII0;->e:LYc2;

    invoke-interface {v2, v6, v1, v5}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget-wide v6, v0, LII0;->l:J

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v6, v9

    if-eqz v2, :cond_12

    goto :goto_9

    :cond_12
    move v3, v5

    :goto_9
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v12, v0, LII0;->e:LYc2;

    iget-wide v13, v0, LII0;->l:J

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/4 v15, 0x1

    move/from16 v16, v1

    invoke-interface/range {v12 .. v18}, LYc2;->a(JIIILXc2;)V

    iget-wide v1, v0, LII0;->l:J

    iget-wide v3, v0, LII0;->t:J

    add-long/2addr v1, v3

    iput-wide v1, v0, LII0;->l:J

    iget-boolean v1, v0, LII0;->q:Z

    if-eqz v1, :cond_13

    iget-wide v1, v0, LII0;->r:J

    long-to-int v1, v1

    invoke-virtual {v8, v1}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_13
    :goto_a
    iput v5, v0, LII0;->h:I

    goto/16 :goto_0

    :cond_14
    move/from16 v16, v1

    goto :goto_7

    :cond_15
    const/4 v1, 0x0

    invoke-static {v1, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_16
    const/4 v1, 0x0

    invoke-static {v1, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_17
    const/4 v1, 0x0

    invoke-static {v1, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_18
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_19
    move-object/from16 v11, p1

    iget v1, v0, LII0;->k:I

    and-int/lit16 v1, v1, -0xe1

    shl-int/2addr v1, v2

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v2

    or-int/2addr v1, v2

    iput v1, v0, LII0;->j:I

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    array-length v2, v2

    if-le v1, v2, :cond_1a

    iget v1, v0, LII0;->j:I

    invoke-virtual {v6, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    invoke-virtual {v8, v1}, Landroidx/media3/common/util/ParsableBitArray;->reset([B)V

    :cond_1a
    iput v5, v0, LII0;->i:I

    iput v7, v0, LII0;->h:I

    goto/16 :goto_0

    :cond_1b
    move-object/from16 v11, p1

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v1

    and-int/lit16 v3, v1, 0xe0

    const/16 v6, 0xe0

    if-ne v3, v6, :cond_1c

    iput v1, v0, LII0;->k:I

    iput v4, v0, LII0;->h:I

    goto/16 :goto_0

    :cond_1c
    if-eq v1, v2, :cond_0

    iput v5, v0, LII0;->h:I

    goto/16 :goto_0

    :cond_1d
    move-object/from16 v11, p1

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v1

    if-ne v1, v2, :cond_0

    iput v3, v0, LII0;->h:I

    goto/16 :goto_0

    :cond_1e
    return-void
.end method

.method public final c()V
    .locals 3

    const/4 v0, 0x0

    iput v0, p0, LII0;->h:I

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, LII0;->l:J

    iput-boolean v0, p0, LII0;->m:Z

    return-void
.end method

.method public final d(Z)V
    .locals 0

    return-void
.end method

.method public final e(Lr50;LUL;)V
    .locals 2

    invoke-virtual {p2}, LUL;->b()V

    invoke-virtual {p2}, LUL;->c()V

    iget v0, p2, LUL;->c:I

    const/4 v1, 0x1

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object p1

    iput-object p1, p0, LII0;->e:LYc2;

    invoke-virtual {p2}, LUL;->c()V

    iget-object p1, p2, LUL;->e:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, LII0;->f:Ljava/lang/String;

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, LII0;->l:J

    return-void
.end method
