.class public final LTp2;
.super Lg12;
.source "SourceFile"


# instance fields
.field public n:LSp2;

.field public o:I

.field public p:Z

.field public q:LC21;

.field public r:LGU1;


# virtual methods
.method public final a(J)V
    .locals 2

    iput-wide p1, p0, Lg12;->g:J

    const-wide/16 v0, 0x0

    cmp-long p1, p1, v0

    const/4 p2, 0x0

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    move p1, p2

    :goto_0
    iput-boolean p1, p0, LTp2;->p:Z

    iget-object p1, p0, LTp2;->q:LC21;

    if-eqz p1, :cond_1

    iget p2, p1, LC21;->e:I

    :cond_1
    iput p2, p0, LTp2;->o:I

    return-void
.end method

.method public final b(Landroidx/media3/common/util/ParsableByteArray;)J
    .locals 12

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    const/4 v1, 0x0

    aget-byte v0, v0, v1

    const/4 v2, 0x1

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_0

    const-wide/16 v0, -0x1

    return-wide v0

    :cond_0
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    aget-byte v0, v0, v1

    iget-object v3, p0, LTp2;->n:LSp2;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LSp2;

    iget v4, v3, LSp2;->e:I

    iget-object v5, v3, LSp2;->a:LC21;

    shr-int/2addr v0, v2

    const/16 v6, 0xff

    const/16 v7, 0x8

    rsub-int/lit8 v4, v4, 0x8

    ushr-int v4, v6, v4

    and-int/2addr v0, v4

    iget-object v3, v3, LSp2;->d:[LCU1;

    aget-object v0, v3, v0

    iget-boolean v0, v0, LCU1;->a:Z

    if-nez v0, :cond_1

    iget v0, v5, LC21;->e:I

    goto :goto_0

    :cond_1
    iget v0, v5, LC21;->f:I

    :goto_0
    iget-boolean v3, p0, LTp2;->p:Z

    if-eqz v3, :cond_2

    iget v1, p0, LTp2;->o:I

    add-int/2addr v1, v0

    div-int/lit8 v1, v1, 0x4

    :cond_2
    int-to-long v3, v1

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->capacity()I

    move-result v1

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    add-int/lit8 v5, v5, 0x4

    if-ge v1, v5, :cond_3

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    add-int/lit8 v5, v5, 0x4

    invoke-static {v1, v5}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v1

    invoke-virtual {p1, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    goto :goto_1

    :cond_3
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v1

    add-int/lit8 v1, v1, 0x4

    invoke-virtual {p1, v1}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    :goto_1
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    add-int/lit8 v5, v5, -0x4

    const-wide/16 v8, 0xff

    and-long v10, v3, v8

    long-to-int v6, v10

    int-to-byte v6, v6

    aput-byte v6, v1, v5

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    add-int/lit8 v5, v5, -0x3

    ushr-long v6, v3, v7

    and-long/2addr v6, v8

    long-to-int v6, v6

    int-to-byte v6, v6

    aput-byte v6, v1, v5

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    add-int/lit8 v5, v5, -0x2

    const/16 v6, 0x10

    ushr-long v6, v3, v6

    and-long/2addr v6, v8

    long-to-int v6, v6

    int-to-byte v6, v6

    aput-byte v6, v1, v5

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result p1

    sub-int/2addr p1, v2

    const/16 v5, 0x18

    ushr-long v5, v3, v5

    and-long/2addr v5, v8

    long-to-int v5, v5

    int-to-byte v5, v5

    aput-byte v5, v1, p1

    iput-boolean v2, p0, LTp2;->p:Z

    iput v0, p0, LTp2;->o:I

    return-wide v3
.end method

.method public final c(Landroidx/media3/common/util/ParsableByteArray;JLHU1;)Z
    .locals 23

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p4

    iget-object v3, v0, LTp2;->n:LSp2;

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    iget-object v1, v2, LHU1;->a:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    return v4

    :cond_0
    iget-object v6, v0, LTp2;->q:LC21;

    const/4 v3, 0x1

    const/4 v5, 0x4

    const/4 v7, -0x1

    if-nez v6, :cond_3

    invoke-static {v3, v1, v4}, LUp2;->c(ILandroidx/media3/common/util/ParsableByteArray;Z)Z

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianUnsignedIntToInt()I

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v4

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianUnsignedIntToInt()I

    move-result v6

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v9

    if-gtz v9, :cond_1

    move v9, v7

    :cond_1
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v10

    if-gtz v10, :cond_2

    goto :goto_0

    :cond_2
    move v7, v10

    :goto_0
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v10

    and-int/lit8 v11, v10, 0xf

    int-to-double v11, v11

    const-wide/high16 v13, 0x4000000000000000L    # 2.0

    invoke-static {v13, v14, v11, v12}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v11

    double-to-int v11, v11

    and-int/lit16 v10, v10, 0xf0

    shr-int/lit8 v5, v10, 0x4

    move v10, v9

    int-to-double v8, v5

    invoke-static {v13, v14, v8, v9}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v8

    double-to-int v5, v8

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v8

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v1

    invoke-static {v8, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v1

    new-instance v8, LC21;

    invoke-direct {v8}, Ljava/lang/Object;-><init>()V

    iput v4, v8, LC21;->a:I

    iput v6, v8, LC21;->b:I

    iput v10, v8, LC21;->c:I

    iput v7, v8, LC21;->d:I

    iput v11, v8, LC21;->e:I

    iput v5, v8, LC21;->f:I

    iput-object v1, v8, LC21;->g:Ljava/io/Serializable;

    iput-object v8, v0, LTp2;->q:LC21;

    :goto_1
    const/4 v8, 0x0

    goto/16 :goto_21

    :cond_3
    move v8, v7

    iget-object v7, v0, LTp2;->r:LGU1;

    if-nez v7, :cond_4

    invoke-static {v1, v3, v3}, LUp2;->b(Landroidx/media3/common/util/ParsableByteArray;ZZ)LGU1;

    move-result-object v1

    iput-object v1, v0, LTp2;->r:LGU1;

    goto :goto_1

    :cond_4
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v9

    new-array v9, v9, [B

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v10

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v11

    invoke-static {v10, v4, v9, v4, v11}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v10, v6, LC21;->a:I

    const/4 v11, 0x5

    invoke-static {v11, v1, v4}, LUp2;->c(ILandroidx/media3/common/util/ParsableByteArray;Z)Z

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v12

    add-int/2addr v12, v3

    new-instance v13, LXu;

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v14

    invoke-direct {v13, v14}, LXu;-><init>([B)V

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    const/16 v14, 0x8

    mul-int/2addr v1, v14

    invoke-virtual {v13, v1}, LXu;->j(I)V

    move v1, v4

    :goto_2
    const/16 v15, 0x18

    const/4 v4, 0x2

    const/16 v8, 0x10

    if-ge v1, v12, :cond_10

    move/from16 p1, v14

    invoke-virtual {v13, v15}, LXu;->e(I)I

    move-result v14

    const v3, 0x564342

    if-ne v14, v3, :cond_f

    invoke-virtual {v13, v8}, LXu;->e(I)I

    move-result v3

    invoke-virtual {v13, v15}, LXu;->e(I)I

    move-result v8

    invoke-virtual {v13}, LXu;->d()Z

    move-result v14

    if-nez v14, :cond_7

    invoke-virtual {v13}, LXu;->d()Z

    move-result v14

    const/4 v15, 0x0

    :goto_3
    if-ge v15, v8, :cond_9

    if-eqz v14, :cond_5

    invoke-virtual {v13}, LXu;->d()Z

    move-result v18

    if-eqz v18, :cond_6

    invoke-virtual {v13, v11}, LXu;->j(I)V

    goto :goto_4

    :cond_5
    invoke-virtual {v13, v11}, LXu;->j(I)V

    :cond_6
    :goto_4
    add-int/lit8 v15, v15, 0x1

    goto :goto_3

    :cond_7
    invoke-virtual {v13, v11}, LXu;->j(I)V

    const/4 v14, 0x0

    :goto_5
    if-ge v14, v8, :cond_9

    sub-int v15, v8, v14

    const/4 v11, 0x0

    :goto_6
    if-lez v15, :cond_8

    add-int/lit8 v11, v11, 0x1

    ushr-int/lit8 v15, v15, 0x1

    goto :goto_6

    :cond_8
    invoke-virtual {v13, v11}, LXu;->e(I)I

    move-result v11

    add-int/2addr v14, v11

    const/4 v11, 0x5

    goto :goto_5

    :cond_9
    invoke-virtual {v13, v5}, LXu;->e(I)I

    move-result v11

    if-gt v11, v4, :cond_e

    const/4 v14, 0x1

    if-eq v11, v14, :cond_b

    if-ne v11, v4, :cond_a

    goto :goto_7

    :cond_a
    move-object/from16 v19, v6

    goto :goto_9

    :cond_b
    :goto_7
    const/16 v4, 0x20

    invoke-virtual {v13, v4}, LXu;->j(I)V

    invoke-virtual {v13, v4}, LXu;->j(I)V

    invoke-virtual {v13, v5}, LXu;->e(I)I

    move-result v4

    add-int/2addr v4, v14

    invoke-virtual {v13, v14}, LXu;->j(I)V

    if-ne v11, v14, :cond_d

    if-eqz v3, :cond_c

    int-to-long v14, v8

    move-object/from16 v19, v6

    int-to-long v5, v3

    long-to-double v14, v14

    const-wide/high16 v20, 0x3ff0000000000000L    # 1.0

    long-to-double v5, v5

    div-double v5, v20, v5

    invoke-static {v14, v15, v5, v6}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Math;->floor(D)D

    move-result-wide v5

    double-to-long v5, v5

    goto :goto_8

    :cond_c
    move-object/from16 v19, v6

    const-wide/16 v5, 0x0

    goto :goto_8

    :cond_d
    move-object/from16 v19, v6

    int-to-long v5, v8

    int-to-long v14, v3

    mul-long/2addr v5, v14

    :goto_8
    int-to-long v3, v4

    mul-long/2addr v5, v3

    long-to-int v3, v5

    invoke-virtual {v13, v3}, LXu;->j(I)V

    :goto_9
    add-int/lit8 v1, v1, 0x1

    move/from16 v14, p1

    move-object/from16 v6, v19

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x4

    const/4 v8, -0x1

    const/4 v11, 0x5

    goto/16 :goto_2

    :cond_e
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "lookup type greater than 2 not decodable: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_f
    const/4 v2, 0x0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "expected code book to start with [0x56, 0x43, 0x42] at "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v3, v13, LXu;->d:I

    mul-int/lit8 v3, v3, 0x8

    iget v4, v13, LXu;->e:I

    add-int/2addr v3, v4

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_10
    move-object/from16 v19, v6

    move/from16 p1, v14

    const/4 v1, 0x6

    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v3

    const/16 v17, 0x1

    add-int/lit8 v3, v3, 0x1

    const/4 v5, 0x0

    :goto_a
    if-ge v5, v3, :cond_12

    invoke-virtual {v13, v8}, LXu;->e(I)I

    move-result v6

    if-nez v6, :cond_11

    add-int/lit8 v5, v5, 0x1

    goto :goto_a

    :cond_11
    const-string v1, "placeholder of time domain transforms not zeroed out"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_12
    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v3

    const/4 v14, 0x1

    add-int/2addr v3, v14

    const/4 v5, 0x0

    :goto_b
    const/4 v6, 0x3

    if-ge v5, v3, :cond_1c

    invoke-virtual {v13, v8}, LXu;->e(I)I

    move-result v11

    if-eqz v11, :cond_1a

    if-ne v11, v14, :cond_19

    const/4 v12, 0x5

    invoke-virtual {v13, v12}, LXu;->e(I)I

    move-result v11

    new-array v12, v11, [I

    const/4 v14, 0x0

    const/4 v15, -0x1

    :goto_c
    if-ge v14, v11, :cond_14

    const/4 v1, 0x4

    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v8

    aput v8, v12, v14

    if-le v8, v15, :cond_13

    move v15, v8

    :cond_13
    add-int/lit8 v14, v14, 0x1

    const/4 v1, 0x6

    const/16 v8, 0x10

    goto :goto_c

    :cond_14
    add-int/lit8 v15, v15, 0x1

    new-array v1, v15, [I

    const/4 v8, 0x0

    :goto_d
    if-ge v8, v15, :cond_17

    invoke-virtual {v13, v6}, LXu;->e(I)I

    move-result v14

    const/16 v17, 0x1

    add-int/lit8 v14, v14, 0x1

    aput v14, v1, v8

    invoke-virtual {v13, v4}, LXu;->e(I)I

    move-result v14

    move/from16 v6, p1

    if-lez v14, :cond_15

    invoke-virtual {v13, v6}, LXu;->j(I)V

    :cond_15
    move-object/from16 v22, v1

    const/4 v4, 0x0

    :goto_e
    shl-int v1, v17, v14

    if-ge v4, v1, :cond_16

    invoke-virtual {v13, v6}, LXu;->j(I)V

    add-int/lit8 v4, v4, 0x1

    const/16 v6, 0x8

    const/16 v17, 0x1

    goto :goto_e

    :cond_16
    add-int/lit8 v8, v8, 0x1

    move-object/from16 v1, v22

    const/16 p1, 0x8

    const/4 v4, 0x2

    const/4 v6, 0x3

    goto :goto_d

    :cond_17
    move-object/from16 v22, v1

    move v1, v4

    invoke-virtual {v13, v1}, LXu;->j(I)V

    const/4 v1, 0x4

    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v4

    const/4 v1, 0x0

    const/4 v6, 0x0

    const/4 v8, 0x0

    :goto_f
    if-ge v1, v11, :cond_1b

    aget v14, v12, v1

    aget v14, v22, v14

    add-int/2addr v6, v14

    :goto_10
    if-ge v8, v6, :cond_18

    invoke-virtual {v13, v4}, LXu;->j(I)V

    add-int/lit8 v8, v8, 0x1

    goto :goto_10

    :cond_18
    add-int/lit8 v1, v1, 0x1

    goto :goto_f

    :cond_19
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "floor type greater than 1 not decodable: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v11}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_1a
    move/from16 v6, p1

    invoke-virtual {v13, v6}, LXu;->j(I)V

    const/16 v1, 0x10

    invoke-virtual {v13, v1}, LXu;->j(I)V

    invoke-virtual {v13, v1}, LXu;->j(I)V

    const/4 v1, 0x6

    invoke-virtual {v13, v1}, LXu;->j(I)V

    invoke-virtual {v13, v6}, LXu;->j(I)V

    const/4 v1, 0x4

    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v4

    const/16 v17, 0x1

    add-int/lit8 v4, v4, 0x1

    const/4 v1, 0x0

    :goto_11
    if-ge v1, v4, :cond_1b

    invoke-virtual {v13, v6}, LXu;->j(I)V

    add-int/lit8 v1, v1, 0x1

    const/16 v6, 0x8

    goto :goto_11

    :cond_1b
    add-int/lit8 v5, v5, 0x1

    const/16 p1, 0x8

    const/4 v1, 0x6

    const/4 v4, 0x2

    const/16 v8, 0x10

    const/4 v14, 0x1

    const/16 v15, 0x18

    goto/16 :goto_b

    :cond_1c
    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v3

    const/16 v17, 0x1

    add-int/lit8 v3, v3, 0x1

    const/4 v4, 0x0

    :goto_12
    if-ge v4, v3, :cond_23

    const/16 v5, 0x10

    invoke-virtual {v13, v5}, LXu;->e(I)I

    move-result v6

    const/4 v5, 0x2

    if-gt v6, v5, :cond_22

    const/16 v5, 0x18

    invoke-virtual {v13, v5}, LXu;->j(I)V

    invoke-virtual {v13, v5}, LXu;->j(I)V

    invoke-virtual {v13, v5}, LXu;->j(I)V

    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v6

    add-int/lit8 v6, v6, 0x1

    const/16 v1, 0x8

    invoke-virtual {v13, v1}, LXu;->j(I)V

    new-array v8, v6, [I

    const/4 v11, 0x0

    :goto_13
    if-ge v11, v6, :cond_1e

    const/4 v12, 0x3

    invoke-virtual {v13, v12}, LXu;->e(I)I

    move-result v14

    invoke-virtual {v13}, LXu;->d()Z

    move-result v15

    if-eqz v15, :cond_1d

    const/4 v15, 0x5

    invoke-virtual {v13, v15}, LXu;->e(I)I

    move-result v16

    goto :goto_14

    :cond_1d
    const/4 v15, 0x5

    const/16 v16, 0x0

    :goto_14
    mul-int/lit8 v16, v16, 0x8

    add-int v16, v16, v14

    aput v16, v8, v11

    add-int/lit8 v11, v11, 0x1

    goto :goto_13

    :cond_1e
    const/4 v12, 0x3

    const/4 v15, 0x5

    const/4 v11, 0x0

    :goto_15
    if-ge v11, v6, :cond_21

    const/4 v14, 0x0

    :goto_16
    if-ge v14, v1, :cond_20

    aget v16, v8, v11

    const/16 v17, 0x1

    shl-int v18, v17, v14

    and-int v16, v16, v18

    if-eqz v16, :cond_1f

    invoke-virtual {v13, v1}, LXu;->j(I)V

    :cond_1f
    add-int/lit8 v14, v14, 0x1

    const/16 v1, 0x8

    goto :goto_16

    :cond_20
    add-int/lit8 v11, v11, 0x1

    const/16 v1, 0x8

    goto :goto_15

    :cond_21
    add-int/lit8 v4, v4, 0x1

    const/4 v1, 0x6

    const/16 v17, 0x1

    goto :goto_12

    :cond_22
    const-string v1, "residueType greater than 2 is not decodable"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_23
    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v3

    const/16 v17, 0x1

    add-int/lit8 v3, v3, 0x1

    const/4 v1, 0x0

    :goto_17
    if-ge v1, v3, :cond_2c

    const/16 v5, 0x10

    invoke-virtual {v13, v5}, LXu;->e(I)I

    move-result v4

    if-eqz v4, :cond_24

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "mapping type other than 0 not supported: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v5, "VorbisUtil"

    invoke-static {v5, v4}, Landroidx/media3/common/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v5, 0x2

    const/4 v8, 0x4

    goto/16 :goto_1e

    :cond_24
    invoke-virtual {v13}, LXu;->d()Z

    move-result v4

    if-eqz v4, :cond_25

    const/4 v4, 0x4

    invoke-virtual {v13, v4}, LXu;->e(I)I

    move-result v5

    const/16 v17, 0x1

    add-int/lit8 v4, v5, 0x1

    goto :goto_18

    :cond_25
    const/16 v17, 0x1

    move/from16 v4, v17

    :goto_18
    invoke-virtual {v13}, LXu;->d()Z

    move-result v5

    if-eqz v5, :cond_28

    const/16 v6, 0x8

    invoke-virtual {v13, v6}, LXu;->e(I)I

    move-result v5

    add-int/lit8 v5, v5, 0x1

    const/4 v6, 0x0

    :goto_19
    if-ge v6, v5, :cond_28

    add-int/lit8 v8, v10, -0x1

    move v11, v8

    const/4 v12, 0x0

    :goto_1a
    if-lez v11, :cond_26

    add-int/lit8 v12, v12, 0x1

    ushr-int/lit8 v11, v11, 0x1

    goto :goto_1a

    :cond_26
    invoke-virtual {v13, v12}, LXu;->j(I)V

    const/4 v11, 0x0

    :goto_1b
    if-lez v8, :cond_27

    add-int/lit8 v11, v11, 0x1

    ushr-int/lit8 v8, v8, 0x1

    goto :goto_1b

    :cond_27
    invoke-virtual {v13, v11}, LXu;->j(I)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_19

    :cond_28
    const/4 v5, 0x2

    invoke-virtual {v13, v5}, LXu;->e(I)I

    move-result v6

    if-nez v6, :cond_2b

    const/4 v14, 0x1

    if-le v4, v14, :cond_29

    const/4 v6, 0x0

    :goto_1c
    if-ge v6, v10, :cond_29

    const/4 v8, 0x4

    invoke-virtual {v13, v8}, LXu;->j(I)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_1c

    :cond_29
    const/4 v8, 0x4

    const/4 v6, 0x0

    :goto_1d
    if-ge v6, v4, :cond_2a

    const/16 v11, 0x8

    invoke-virtual {v13, v11}, LXu;->j(I)V

    invoke-virtual {v13, v11}, LXu;->j(I)V

    invoke-virtual {v13, v11}, LXu;->j(I)V

    add-int/lit8 v6, v6, 0x1

    goto :goto_1d

    :cond_2a
    :goto_1e
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_17

    :cond_2b
    const-string v1, "to reserved bits must be zero after mapping coupling steps"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_2c
    const/4 v1, 0x6

    invoke-virtual {v13, v1}, LXu;->e(I)I

    move-result v1

    add-int/lit8 v3, v1, 0x1

    move-object v8, v9

    new-array v9, v3, [LCU1;

    const/4 v4, 0x0

    :goto_1f
    if-ge v4, v3, :cond_2d

    invoke-virtual {v13}, LXu;->d()Z

    move-result v5

    const/16 v6, 0x10

    invoke-virtual {v13, v6}, LXu;->e(I)I

    invoke-virtual {v13, v6}, LXu;->e(I)I

    const/16 v11, 0x8

    invoke-virtual {v13, v11}, LXu;->e(I)I

    new-instance v10, LCU1;

    invoke-direct {v10, v5}, LCU1;-><init>(Z)V

    aput-object v10, v9, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_1f

    :cond_2d
    invoke-virtual {v13}, LXu;->d()Z

    move-result v3

    if-eqz v3, :cond_30

    const/4 v10, 0x0

    :goto_20
    if-lez v1, :cond_2e

    add-int/lit8 v10, v10, 0x1

    ushr-int/lit8 v1, v1, 0x1

    goto :goto_20

    :cond_2e
    new-instance v5, LSp2;

    move-object/from16 v6, v19

    invoke-direct/range {v5 .. v10}, LSp2;-><init>(LC21;LGU1;[B[LCU1;I)V

    move-object v8, v5

    :goto_21
    iput-object v8, v0, LTp2;->n:LSp2;

    if-nez v8, :cond_2f

    const/16 v17, 0x1

    return v17

    :cond_2f
    iget-object v1, v8, LSp2;->a:LC21;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iget-object v4, v1, LC21;->g:Ljava/io/Serializable;

    check-cast v4, [B

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v8, LSp2;->c:[B

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v8, LSp2;->b:LGU1;

    iget-object v4, v4, LGU1;->a:Ljava/lang/Object;

    check-cast v4, [Ljava/lang/String;

    invoke-static {v4}, Lns0;->r([Ljava/lang/Object;)LgG1;

    move-result-object v4

    invoke-static {v4}, LUp2;->a(Ljava/util/List;)Landroidx/media3/common/Metadata;

    move-result-object v4

    new-instance v5, Landroidx/media3/common/Format$Builder;

    invoke-direct {v5}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v6, "audio/vorbis"

    invoke-virtual {v5, v6}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    iget v6, v1, LC21;->d:I

    invoke-virtual {v5, v6}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    iget v6, v1, LC21;->c:I

    invoke-virtual {v5, v6}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    iget v6, v1, LC21;->a:I

    invoke-virtual {v5, v6}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    iget v1, v1, LC21;->b:I

    invoke-virtual {v5, v1}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1, v3}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v1

    iput-object v1, v2, LHU1;->a:Ljava/lang/Object;

    const/16 v17, 0x1

    return v17

    :cond_30
    const-string v1, "framing bit after modes not set as expected"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1
.end method

.method public final d(Z)V
    .locals 0

    invoke-super {p0, p1}, Lg12;->d(Z)V

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, LTp2;->n:LSp2;

    iput-object p1, p0, LTp2;->q:LC21;

    iput-object p1, p0, LTp2;->r:LGU1;

    :cond_0
    const/4 p1, 0x0

    iput p1, p0, LTp2;->o:I

    iput-boolean p1, p0, LTp2;->p:Z

    return-void
.end method
