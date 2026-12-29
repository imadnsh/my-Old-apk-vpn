.class public final LHn1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ldf2;


# instance fields
.field public final a:LnZ;

.field public final b:Landroidx/media3/common/util/ParsableBitArray;

.field public c:I

.field public d:I

.field public e:Landroidx/media3/common/util/TimestampAdjuster;

.field public f:Z

.field public g:Z

.field public h:Z

.field public i:I

.field public j:I

.field public k:Z

.field public l:J


# direct methods
.method public constructor <init>(LnZ;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LHn1;->a:LnZ;

    new-instance p1, Landroidx/media3/common/util/ParsableBitArray;

    const/16 v0, 0xa

    new-array v0, v0, [B

    invoke-direct {p1, v0}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    iput-object p1, p0, LHn1;->b:Landroidx/media3/common/util/ParsableBitArray;

    const/4 p1, 0x0

    iput p1, p0, LHn1;->c:I

    return-void
.end method


# virtual methods
.method public final a(ILandroidx/media3/common/util/ParsableByteArray;)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    iget-object v2, v0, LHn1;->e:Landroidx/media3/common/util/TimestampAdjuster;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    and-int/lit8 v2, p1, 0x1

    const-string v3, "PesReader"

    iget-object v4, v0, LHn1;->a:LnZ;

    const/4 v5, -0x1

    const/4 v6, 0x3

    const/4 v7, 0x2

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-eqz v2, :cond_5

    iget v2, v0, LHn1;->c:I

    if-eqz v2, :cond_4

    if-eq v2, v9, :cond_4

    if-eq v2, v7, :cond_3

    if-ne v2, v6, :cond_2

    iget v2, v0, LHn1;->j:I

    if-eq v2, v5, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v10, "Unexpected start indicator: expected "

    invoke-direct {v2, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v10, v0, LHn1;->j:I

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v10, " more bytes"

    invoke-virtual {v2, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    if-nez v2, :cond_1

    move v2, v9

    goto :goto_0

    :cond_1
    move v2, v8

    :goto_0
    invoke-interface {v4, v2}, LnZ;->d(Z)V

    goto :goto_1

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_3
    const-string v2, "Unexpected start indicator reading extended header"

    invoke-static {v3, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    :goto_1
    iput v9, v0, LHn1;->c:I

    iput v8, v0, LHn1;->d:I

    :cond_5
    move/from16 v2, p1

    :goto_2
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v10

    if-lez v10, :cond_14

    iget v10, v0, LHn1;->c:I

    if-eqz v10, :cond_13

    iget-object v11, v0, LHn1;->b:Landroidx/media3/common/util/ParsableBitArray;

    if-eq v10, v9, :cond_e

    if-eq v10, v7, :cond_a

    if-ne v10, v6, :cond_9

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v10

    iget v11, v0, LHn1;->j:I

    if-ne v11, v5, :cond_6

    move v11, v8

    goto :goto_3

    :cond_6
    sub-int v11, v10, v11

    :goto_3
    if-lez v11, :cond_7

    sub-int/2addr v10, v11

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v11

    add-int/2addr v11, v10

    invoke-virtual {v1, v11}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    :cond_7
    invoke-interface {v4, v1}, LnZ;->a(Landroidx/media3/common/util/ParsableByteArray;)V

    iget v11, v0, LHn1;->j:I

    if-eq v11, v5, :cond_8

    sub-int/2addr v11, v10

    iput v11, v0, LHn1;->j:I

    if-nez v11, :cond_8

    invoke-interface {v4, v8}, LnZ;->d(Z)V

    iput v9, v0, LHn1;->c:I

    iput v8, v0, LHn1;->d:I

    :cond_8
    move v10, v7

    move v7, v8

    goto/16 :goto_7

    :cond_9
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_a
    const/16 v10, 0xa

    iget v12, v0, LHn1;->i:I

    invoke-static {v10, v12}, Ljava/lang/Math;->min(II)I

    move-result v10

    iget-object v12, v11, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-virtual {v0, v1, v12, v10}, LHn1;->d(Landroidx/media3/common/util/ParsableByteArray;[BI)Z

    move-result v10

    if-eqz v10, :cond_8

    const/4 v10, 0x0

    iget v12, v0, LHn1;->i:I

    invoke-virtual {v0, v1, v10, v12}, LHn1;->d(Landroidx/media3/common/util/ParsableByteArray;[BI)Z

    move-result v10

    if-eqz v10, :cond_8

    invoke-virtual {v11, v8}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v12, v0, LHn1;->l:J

    iget-boolean v10, v0, LHn1;->f:Z

    const/4 v12, 0x4

    if-eqz v10, :cond_c

    invoke-virtual {v11, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v11, v6}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    int-to-long v13, v10

    const/16 v10, 0x1e

    shl-long/2addr v13, v10

    invoke-virtual {v11, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v15, 0xf

    invoke-virtual {v11, v15}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v16

    move/from16 p1, v10

    shl-int/lit8 v10, v16, 0xf

    int-to-long v7, v10

    or-long/2addr v7, v13

    invoke-virtual {v11, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v11, v15}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    int-to-long v13, v10

    or-long/2addr v7, v13

    invoke-virtual {v11, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    iget-boolean v10, v0, LHn1;->h:Z

    if-nez v10, :cond_b

    iget-boolean v10, v0, LHn1;->g:Z

    if-eqz v10, :cond_b

    invoke-virtual {v11, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v11, v6}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    int-to-long v13, v10

    shl-long v13, v13, p1

    invoke-virtual {v11, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v11, v15}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    shl-int/2addr v10, v15

    move-wide/from16 v17, v13

    int-to-long v12, v10

    or-long v12, v17, v12

    invoke-virtual {v11, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v11, v15}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    int-to-long v14, v10

    or-long/2addr v12, v14

    invoke-virtual {v11, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    iget-object v10, v0, LHn1;->e:Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {v10, v12, v13}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    iput-boolean v9, v0, LHn1;->h:Z

    :cond_b
    iget-object v10, v0, LHn1;->e:Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {v10, v7, v8}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    move-result-wide v7

    iput-wide v7, v0, LHn1;->l:J

    :cond_c
    iget-boolean v7, v0, LHn1;->k:Z

    if-eqz v7, :cond_d

    const/4 v12, 0x4

    goto :goto_4

    :cond_d
    const/4 v12, 0x0

    :goto_4
    or-int/2addr v2, v12

    iget-wide v7, v0, LHn1;->l:J

    invoke-interface {v4, v2, v7, v8}, LnZ;->f(IJ)V

    iput v6, v0, LHn1;->c:I

    const/4 v7, 0x0

    iput v7, v0, LHn1;->d:I

    move v8, v7

    const/4 v7, 0x2

    goto/16 :goto_2

    :cond_e
    move v7, v8

    iget-object v8, v11, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    const/16 v10, 0x9

    invoke-virtual {v0, v1, v8, v10}, LHn1;->d(Landroidx/media3/common/util/ParsableByteArray;[BI)Z

    move-result v8

    if-eqz v8, :cond_12

    invoke-virtual {v11, v7}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    const/16 v7, 0x18

    invoke-virtual {v11, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    if-eq v7, v9, :cond_f

    const-string v8, "Unexpected start code prefix: "

    invoke-static {v7, v8, v3}, LGD0;->q(ILjava/lang/String;Ljava/lang/String;)V

    iput v5, v0, LHn1;->j:I

    const/4 v7, 0x0

    const/4 v10, 0x2

    goto :goto_6

    :cond_f
    const/16 v7, 0x8

    invoke-virtual {v11, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v8, 0x10

    invoke-virtual {v11, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v8

    const/4 v10, 0x5

    invoke-virtual {v11, v10}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v10

    iput-boolean v10, v0, LHn1;->k:Z

    const/4 v10, 0x2

    invoke-virtual {v11, v10}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    iput-boolean v12, v0, LHn1;->f:Z

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    iput-boolean v12, v0, LHn1;->g:Z

    const/4 v12, 0x6

    invoke-virtual {v11, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v11, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    iput v7, v0, LHn1;->i:I

    if-nez v8, :cond_10

    iput v5, v0, LHn1;->j:I

    goto :goto_5

    :cond_10
    add-int/lit8 v8, v8, -0x3

    sub-int/2addr v8, v7

    iput v8, v0, LHn1;->j:I

    if-gez v8, :cond_11

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Found negative packet payload size: "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v8, v0, LHn1;->j:I

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v3, v7}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    iput v5, v0, LHn1;->j:I

    :cond_11
    :goto_5
    move v7, v10

    :goto_6
    iput v7, v0, LHn1;->c:I

    const/4 v7, 0x0

    iput v7, v0, LHn1;->d:I

    goto :goto_7

    :cond_12
    const/4 v10, 0x2

    goto :goto_7

    :cond_13
    move v10, v7

    move v7, v8

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    invoke-virtual {v1, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :goto_7
    move v8, v7

    move v7, v10

    goto/16 :goto_2

    :cond_14
    return-void
.end method

.method public final b(Landroidx/media3/common/util/TimestampAdjuster;Lr50;LUL;)V
    .locals 0

    iput-object p1, p0, LHn1;->e:Landroidx/media3/common/util/TimestampAdjuster;

    iget-object p1, p0, LHn1;->a:LnZ;

    invoke-interface {p1, p2, p3}, LnZ;->e(Lr50;LUL;)V

    return-void
.end method

.method public final c()V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LHn1;->c:I

    iput v0, p0, LHn1;->d:I

    iput-boolean v0, p0, LHn1;->h:Z

    iget-object v0, p0, LHn1;->a:LnZ;

    invoke-interface {v0}, LnZ;->c()V

    return-void
.end method

.method public final d(Landroidx/media3/common/util/ParsableByteArray;[BI)Z
    .locals 3

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    iget v1, p0, LHn1;->d:I

    sub-int v1, p3, v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    const/4 v1, 0x1

    if-gtz v0, :cond_0

    return v1

    :cond_0
    if-nez p2, :cond_1

    invoke-virtual {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    goto :goto_0

    :cond_1
    iget v2, p0, LHn1;->d:I

    invoke-virtual {p1, p2, v2, v0}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    :goto_0
    iget p1, p0, LHn1;->d:I

    add-int/2addr p1, v0

    iput p1, p0, LHn1;->d:I

    if-ne p1, p3, :cond_2

    return v1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method
