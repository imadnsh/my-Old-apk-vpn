.class public final LTX;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# instance fields
.field public final a:Landroidx/media3/common/util/ParsableByteArray;

.field public final b:Ljava/util/concurrent/atomic/AtomicInteger;

.field public final c:Ljava/lang/String;

.field public final d:I

.field public e:Ljava/lang/String;

.field public f:LYc2;

.field public g:I

.field public h:I

.field public i:I

.field public j:J

.field public k:Landroidx/media3/common/Format;

.field public l:I

.field public m:I

.field public n:I

.field public o:I

.field public p:J


# direct methods
.method public constructor <init>(Ljava/lang/String;II)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    new-array p3, p3, [B

    invoke-direct {v0, p3}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object v0, p0, LTX;->a:Landroidx/media3/common/util/ParsableByteArray;

    const/4 p3, 0x0

    iput p3, p0, LTX;->g:I

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LTX;->p:J

    new-instance p3, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {p3}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    iput-object p3, p0, LTX;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 p3, -0x1

    iput p3, p0, LTX;->n:I

    iput p3, p0, LTX;->o:I

    iput-object p1, p0, LTX;->c:Ljava/lang/String;

    iput p2, p0, LTX;->d:I

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 37

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, LTX;->f:LYc2;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    :goto_0
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    if-lez v2, :cond_3b

    iget v2, v0, LTX;->g:I

    const/16 v7, 0x24

    const v13, 0x40411bf2

    const/4 v15, 0x5

    const/16 v6, 0x20

    const/4 v8, 0x0

    const-wide v19, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v12, 0x2

    const/4 v5, 0x3

    const/4 v3, 0x4

    const/4 v4, 0x1

    const/4 v14, 0x0

    const/16 v28, 0x8

    iget-object v10, v0, LTX;->a:Landroidx/media3/common/util/ParsableByteArray;

    packed-switch v2, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :pswitch_0
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    iget v5, v0, LTX;->l:I

    iget v6, v0, LTX;->h:I

    sub-int/2addr v5, v6

    invoke-static {v2, v5}, Ljava/lang/Math;->min(II)I

    move-result v2

    iget-object v5, v0, LTX;->f:LYc2;

    invoke-interface {v5, v1, v2, v14}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v5, v0, LTX;->h:I

    add-int/2addr v5, v2

    iput v5, v0, LTX;->h:I

    iget v2, v0, LTX;->l:I

    if-ne v5, v2, :cond_0

    iget-wide v5, v0, LTX;->p:J

    cmp-long v2, v5, v19

    if-eqz v2, :cond_1

    move v2, v4

    goto :goto_1

    :cond_1
    move v2, v14

    :goto_1
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v5, v0, LTX;->f:LYc2;

    iget-wide v6, v0, LTX;->p:J

    iget v2, v0, LTX;->m:I

    if-ne v2, v3, :cond_2

    move v8, v14

    goto :goto_2

    :cond_2
    move v8, v4

    :goto_2
    iget v9, v0, LTX;->l:I

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-interface/range {v5 .. v11}, LYc2;->a(JIIILXc2;)V

    iget-wide v2, v0, LTX;->p:J

    iget-wide v4, v0, LTX;->j:J

    add-long/2addr v2, v4

    iput-wide v2, v0, LTX;->p:J

    iput v14, v0, LTX;->g:I

    goto :goto_0

    :pswitch_1
    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    iget v3, v0, LTX;->o:I

    invoke-virtual {v0, v1, v2, v3}, LTX;->b(Landroidx/media3/common/util/ParsableByteArray;[BI)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-static {v2}, LUX;->a([B)Landroidx/media3/common/util/ParsableBitArray;

    move-result-object v3

    invoke-virtual {v3, v6}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v6

    if-ne v6, v13, :cond_3

    move v6, v4

    goto :goto_3

    :cond_3
    move v6, v14

    :goto_3
    sget-object v13, LUX;->e:[I

    invoke-static {v3, v13}, LUX;->b(Landroidx/media3/common/util/ParsableBitArray;[I)I

    move-result v13

    add-int/lit8 v15, v13, 0x1

    if-eqz v6, :cond_d

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v23

    if-eqz v23, :cond_c

    add-int/lit8 v11, v13, -0x1

    aget-byte v23, v2, v11

    shl-int/lit8 v23, v23, 0x8

    const v9, 0xffff

    and-int v23, v23, v9

    aget-byte v13, v2, v13

    and-int/lit16 v13, v13, 0xff

    or-int v13, v23, v13

    invoke-static {v2, v14, v11, v9}, Landroidx/media3/common/util/Util;->crc16([BIII)I

    move-result v2

    if-ne v13, v2, :cond_b

    invoke-virtual {v3, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    if-eqz v2, :cond_6

    if-eq v2, v4, :cond_5

    if-ne v2, v12, :cond_4

    const/16 v11, 0x180

    goto :goto_4

    :cond_4
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Unsupported base duration index in DTS UHD header: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v8}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_5
    const/16 v11, 0x1e0

    goto :goto_4

    :cond_6
    const/16 v11, 0x200

    :goto_4
    invoke-virtual {v3, v5}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    add-int/2addr v2, v4

    mul-int/2addr v2, v11

    invoke-virtual {v3, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    if-eqz v9, :cond_9

    if-eq v9, v4, :cond_8

    if-ne v9, v12, :cond_7

    const v8, 0xbb80

    goto :goto_5

    :cond_7
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported clock rate index in DTS UHD header: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v8}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_8
    const v8, 0xac44

    goto :goto_5

    :cond_9
    const/16 v8, 0x7d00

    :goto_5
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v9

    if-eqz v9, :cond_a

    invoke-virtual {v3, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_a
    invoke-virtual {v3, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    shl-int/2addr v4, v7

    mul-int v12, v8, v4

    move v11, v15

    int-to-long v14, v2

    const-wide/32 v23, 0xf4240

    int-to-long v7, v8

    move-wide/from16 v25, v7

    move-wide/from16 v21, v14

    invoke-static/range {v21 .. v26}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v7

    move-wide/from16 v26, v7

    move/from16 v24, v12

    goto :goto_6

    :cond_b
    const-string v1, "CRC check failed"

    invoke-static {v1, v8}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_c
    const-string v1, "Only supports full channel mask-based audio presentation"

    invoke-static {v1}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_d
    move v11, v15

    move-wide/from16 v26, v19

    const v24, -0x7fffffff

    :goto_6
    const/4 v2, 0x0

    const/4 v4, 0x0

    :goto_7
    if-ge v2, v6, :cond_e

    sget-object v7, LUX;->f:[I

    invoke-static {v3, v7}, LUX;->b(Landroidx/media3/common/util/ParsableBitArray;[I)I

    move-result v7

    add-int/2addr v4, v7

    add-int/lit8 v2, v2, 0x1

    goto :goto_7

    :cond_e
    iget-object v2, v0, LTX;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    if-eqz v6, :cond_f

    sget-object v6, LUX;->g:[I

    invoke-static {v3, v6}, LUX;->b(Landroidx/media3/common/util/ParsableBitArray;[I)I

    move-result v6

    invoke-virtual {v2, v6}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    :cond_f
    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result v2

    if-eqz v2, :cond_10

    sget-object v2, LUX;->h:[I

    invoke-static {v3, v2}, LUX;->b(Landroidx/media3/common/util/ParsableBitArray;[I)I

    move-result v2

    goto :goto_8

    :cond_10
    const/4 v2, 0x0

    :goto_8
    add-int/2addr v4, v2

    add-int v25, v4, v11

    new-instance v21, Lq;

    const-string v22, "audio/vnd.dts.uhd;profile=p2"

    const/16 v23, 0x2

    invoke-direct/range {v21 .. v27}, Lq;-><init>(Ljava/lang/String;IIIJ)V

    move-object/from16 v2, v21

    move/from16 v4, v25

    iget v3, v0, LTX;->m:I

    if-ne v3, v5, :cond_11

    invoke-virtual {v0, v2}, LTX;->g(Lq;)V

    :cond_11
    iput v4, v0, LTX;->l:I

    cmp-long v2, v26, v19

    if-nez v2, :cond_12

    const-wide/16 v5, 0x0

    goto :goto_9

    :cond_12
    move-wide/from16 v5, v26

    :goto_9
    iput-wide v5, v0, LTX;->j:J

    const/4 v9, 0x0

    invoke-virtual {v10, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v2, v0, LTX;->f:LYc2;

    iget v3, v0, LTX;->o:I

    invoke-interface {v2, v10, v3, v9}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    const/4 v2, 0x6

    iput v2, v0, LTX;->g:I

    goto/16 :goto_0

    :pswitch_2
    const/4 v2, 0x6

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    invoke-virtual {v0, v1, v3, v2}, LTX;->b(Landroidx/media3/common/util/ParsableByteArray;[BI)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-static {v2}, LUX;->a([B)Landroidx/media3/common/util/ParsableBitArray;

    move-result-object v2

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    sget-object v3, LUX;->i:[I

    invoke-static {v2, v3}, LUX;->b(Landroidx/media3/common/util/ParsableBitArray;[I)I

    move-result v2

    add-int/2addr v2, v4

    iput v2, v0, LTX;->o:I

    iget v3, v0, LTX;->h:I

    if-le v3, v2, :cond_13

    sub-int v2, v3, v2

    sub-int/2addr v3, v2

    iput v3, v0, LTX;->h:I

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    sub-int/2addr v3, v2

    invoke-virtual {v1, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :cond_13
    iput v15, v0, LTX;->g:I

    goto/16 :goto_0

    :pswitch_3
    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    iget v6, v0, LTX;->n:I

    invoke-virtual {v0, v1, v2, v6}, LTX;->b(Landroidx/media3/common/util/ParsableByteArray;[BI)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-static {v2}, LUX;->a([B)Landroidx/media3/common/util/ParsableBitArray;

    move-result-object v2

    const/16 v6, 0x28

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v6

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v11

    if-nez v11, :cond_14

    const/16 v11, 0x10

    move/from16 v13, v28

    goto :goto_a

    :cond_14
    const/16 v11, 0x14

    const/16 v13, 0xc

    :goto_a
    invoke-virtual {v2, v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    add-int/lit8 v34, v13, 0x1

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v13

    if-eqz v13, :cond_19

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v14

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v25

    add-int/lit8 v9, v25, 0x1

    const/16 v8, 0x200

    mul-int/2addr v9, v8

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v8

    if-eqz v8, :cond_15

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_15
    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    add-int/2addr v7, v4

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v5

    add-int/2addr v5, v4

    if-ne v7, v4, :cond_18

    if-ne v5, v4, :cond_18

    add-int/2addr v6, v4

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v5

    const/4 v7, 0x0

    :goto_b
    if-ge v7, v6, :cond_17

    shr-int v8, v5, v7

    and-int/2addr v8, v4

    if-ne v8, v4, :cond_16

    move/from16 v8, v28

    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_16
    add-int/lit8 v7, v7, 0x1

    const/16 v28, 0x8

    goto :goto_b

    :cond_17
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v5

    if-eqz v5, :cond_1a

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v5

    add-int/2addr v5, v4

    shl-int/2addr v5, v12

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v6

    add-int/2addr v6, v4

    const/4 v7, 0x0

    :goto_c
    if-ge v7, v6, :cond_1a

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_c

    :cond_18
    const-string v1, "Multiple audio presentations or assets not supported"

    invoke-static {v1}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_19
    const/4 v9, 0x0

    const/4 v14, -0x1

    :cond_1a
    invoke-virtual {v2, v11}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v5, 0xc

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    if-eqz v13, :cond_1e

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v5

    if-eqz v5, :cond_1b

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_1b
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v5

    if-eqz v5, :cond_1c

    const/16 v5, 0x18

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_1c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v5

    if-eqz v5, :cond_1d

    const/16 v5, 0xa

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v5

    add-int/2addr v5, v4

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBytes(I)V

    :cond_1d
    invoke-virtual {v2, v15}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    sget-object v5, LUX;->d:[I

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v3

    aget v3, v5, v3

    const/16 v8, 0x8

    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    add-int/lit8 v5, v2, 0x1

    move/from16 v33, v3

    move/from16 v32, v5

    goto :goto_d

    :cond_1e
    const/16 v32, -0x1

    const v33, -0x7fffffff

    :goto_d
    if-eqz v13, :cond_22

    if-eqz v14, :cond_21

    if-eq v14, v4, :cond_20

    if-ne v14, v12, :cond_1f

    const v8, 0xbb80

    goto :goto_e

    :cond_1f
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unsupported reference clock code in DTS HD header: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_20
    const v8, 0xac44

    goto :goto_e

    :cond_21
    const/16 v8, 0x7d00

    :goto_e
    int-to-long v2, v9

    const-wide/32 v4, 0xf4240

    int-to-long v6, v8

    invoke-static/range {v2 .. v7}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v2

    move-wide/from16 v35, v2

    goto :goto_f

    :cond_22
    move-wide/from16 v35, v19

    :goto_f
    new-instance v30, Lq;

    const-string v31, "audio/vnd.dts.hd;profile=lbr"

    invoke-direct/range {v30 .. v36}, Lq;-><init>(Ljava/lang/String;IIIJ)V

    move-object/from16 v2, v30

    move/from16 v13, v34

    invoke-virtual {v0, v2}, LTX;->g(Lq;)V

    iput v13, v0, LTX;->l:I

    cmp-long v2, v35, v19

    if-nez v2, :cond_23

    const-wide/16 v5, 0x0

    goto :goto_10

    :cond_23
    move-wide/from16 v5, v35

    :goto_10
    iput-wide v5, v0, LTX;->j:J

    const/4 v9, 0x0

    invoke-virtual {v10, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v2, v0, LTX;->f:LYc2;

    iget v3, v0, LTX;->n:I

    invoke-interface {v2, v10, v3, v9}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    const/4 v2, 0x6

    iput v2, v0, LTX;->g:I

    goto/16 :goto_0

    :pswitch_4
    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    const/4 v3, 0x7

    invoke-virtual {v0, v1, v2, v3}, LTX;->b(Landroidx/media3/common/util/ParsableByteArray;[BI)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-static {v2}, LUX;->a([B)Landroidx/media3/common/util/ParsableBitArray;

    move-result-object v2

    const/16 v3, 0x2a

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v3

    if-eqz v3, :cond_24

    const/16 v14, 0xc

    goto :goto_11

    :cond_24
    const/16 v14, 0x8

    :goto_11
    invoke-virtual {v2, v14}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    add-int/2addr v2, v4

    iput v2, v0, LTX;->n:I

    iput v5, v0, LTX;->g:I

    goto/16 :goto_0

    :pswitch_5
    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    const/16 v7, 0x12

    invoke-virtual {v0, v1, v2, v7}, LTX;->b(Landroidx/media3/common/util/ParsableByteArray;[BI)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    iget-object v8, v0, LTX;->k:Landroidx/media3/common/Format;

    const/16 v11, 0x3c

    if-nez v8, :cond_27

    iget-object v8, v0, LTX;->e:Ljava/lang/String;

    invoke-static {v2}, LUX;->a([B)Landroidx/media3/common/util/ParsableBitArray;

    move-result-object v13

    invoke-virtual {v13, v11}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v14, 0x6

    invoke-virtual {v13, v14}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v16

    sget-object v14, LUX;->a:[I

    aget v14, v14, v16

    invoke-virtual {v13, v3}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v16

    sget-object v17, LUX;->b:[I

    move/from16 v18, v6

    aget v6, v17, v16

    invoke-virtual {v13, v15}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    move/from16 v16, v11

    const/16 v11, 0x1d

    if-lt v9, v11, :cond_25

    const/4 v9, -0x1

    :goto_12
    const/16 v11, 0xa

    goto :goto_13

    :cond_25
    sget-object v11, LUX;->c:[I

    aget v9, v11, v9

    mul-int/lit16 v9, v9, 0x3e8

    div-int/2addr v9, v12

    goto :goto_12

    :goto_13
    invoke-virtual {v13, v11}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v13, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v11

    if-lez v11, :cond_26

    move v11, v4

    goto :goto_14

    :cond_26
    const/4 v11, 0x0

    :goto_14
    add-int/2addr v14, v11

    new-instance v11, Landroidx/media3/common/Format$Builder;

    invoke-direct {v11}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v11, v8}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v8

    const-string v11, "audio/vnd.dts"

    invoke-virtual {v8, v11}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v8

    invoke-virtual {v8, v9}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v8

    invoke-virtual {v8, v14}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v8

    invoke-virtual {v8, v6}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    const/4 v8, 0x0

    invoke-virtual {v6, v8}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    iget-object v8, v0, LTX;->c:Ljava/lang/String;

    invoke-virtual {v6, v8}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    iget v8, v0, LTX;->d:I

    invoke-virtual {v6, v8}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    invoke-virtual {v6}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v6

    iput-object v6, v0, LTX;->k:Landroidx/media3/common/Format;

    iget-object v8, v0, LTX;->f:LYc2;

    invoke-interface {v8, v6}, LYc2;->c(Landroidx/media3/common/Format;)V

    :goto_15
    const/4 v9, 0x0

    goto :goto_16

    :cond_27
    move/from16 v18, v6

    move/from16 v16, v11

    goto :goto_15

    :goto_16
    aget-byte v6, v2, v9

    const/16 v8, 0x1f

    const/4 v11, -0x2

    if-eq v6, v11, :cond_2a

    const/4 v13, -0x1

    if-eq v6, v13, :cond_29

    if-eq v6, v8, :cond_28

    aget-byte v13, v2, v15

    and-int/2addr v5, v13

    const/16 v27, 0xc

    shl-int/lit8 v5, v5, 0xc

    const/16 v29, 0x6

    aget-byte v13, v2, v29

    and-int/lit16 v13, v13, 0xff

    shl-int/2addr v13, v3

    or-int/2addr v5, v13

    const/16 v25, 0x7

    aget-byte v13, v2, v25

    :goto_17
    and-int/lit16 v13, v13, 0xf0

    shr-int/2addr v13, v3

    or-int/2addr v5, v13

    add-int/2addr v5, v4

    const/4 v13, 0x0

    goto :goto_19

    :cond_28
    const/16 v25, 0x7

    const/16 v29, 0x6

    aget-byte v13, v2, v29

    and-int/2addr v5, v13

    const/16 v27, 0xc

    shl-int/lit8 v5, v5, 0xc

    aget-byte v13, v2, v25

    and-int/lit16 v13, v13, 0xff

    shl-int/2addr v13, v3

    or-int/2addr v5, v13

    const/16 v28, 0x8

    aget-byte v13, v2, v28

    :goto_18
    and-int/lit8 v13, v13, 0x3c

    shr-int/2addr v13, v12

    or-int/2addr v5, v13

    add-int/2addr v5, v4

    move v13, v4

    goto :goto_19

    :cond_29
    const/16 v25, 0x7

    aget-byte v13, v2, v25

    and-int/2addr v5, v13

    const/16 v27, 0xc

    shl-int/lit8 v5, v5, 0xc

    const/16 v29, 0x6

    aget-byte v13, v2, v29

    and-int/lit16 v13, v13, 0xff

    shl-int/2addr v13, v3

    or-int/2addr v5, v13

    const/16 v13, 0x9

    aget-byte v13, v2, v13

    goto :goto_18

    :cond_2a
    aget-byte v13, v2, v3

    and-int/2addr v5, v13

    const/16 v27, 0xc

    shl-int/lit8 v5, v5, 0xc

    const/16 v25, 0x7

    aget-byte v13, v2, v25

    and-int/lit16 v13, v13, 0xff

    shl-int/2addr v13, v3

    or-int/2addr v5, v13

    const/16 v29, 0x6

    aget-byte v13, v2, v29

    goto :goto_17

    :goto_19
    if-eqz v13, :cond_2b

    mul-int/lit8 v5, v5, 0x10

    div-int/lit8 v5, v5, 0xe

    :cond_2b
    iput v5, v0, LTX;->l:I

    if-eq v6, v11, :cond_2e

    const/4 v13, -0x1

    if-eq v6, v13, :cond_2d

    if-eq v6, v8, :cond_2c

    aget-byte v3, v2, v3

    and-int/2addr v3, v4

    const/16 v29, 0x6

    shl-int/lit8 v3, v3, 0x6

    aget-byte v2, v2, v15

    and-int/lit16 v2, v2, 0xfc

    :goto_1a
    shr-int/2addr v2, v12

    or-int/2addr v2, v3

    goto :goto_1c

    :cond_2c
    const/16 v29, 0x6

    aget-byte v5, v2, v15

    const/16 v25, 0x7

    and-int/lit8 v5, v5, 0x7

    shl-int/lit8 v3, v5, 0x4

    aget-byte v2, v2, v29

    :goto_1b
    and-int/lit8 v2, v2, 0x3c

    goto :goto_1a

    :cond_2d
    const/16 v25, 0x7

    aget-byte v5, v2, v3

    and-int/lit8 v5, v5, 0x7

    shl-int/lit8 v3, v5, 0x4

    aget-byte v2, v2, v25

    goto :goto_1b

    :cond_2e
    aget-byte v5, v2, v15

    and-int/2addr v5, v4

    const/16 v29, 0x6

    shl-int/lit8 v5, v5, 0x6

    aget-byte v2, v2, v3

    and-int/lit16 v2, v2, 0xfc

    shr-int/2addr v2, v12

    or-int/2addr v2, v5

    :goto_1c
    add-int/2addr v2, v4

    mul-int/lit8 v2, v2, 0x20

    int-to-long v2, v2

    iget-object v4, v0, LTX;->k:Landroidx/media3/common/Format;

    iget v4, v4, Landroidx/media3/common/Format;->sampleRate:I

    invoke-static {v2, v3, v4}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v2

    invoke-static {v2, v3}, LUv2;->q(J)I

    move-result v2

    int-to-long v2, v2

    iput-wide v2, v0, LTX;->j:J

    const/4 v9, 0x0

    invoke-virtual {v10, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v2, v0, LTX;->f:LYc2;

    invoke-interface {v2, v10, v7, v9}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    const/4 v2, 0x6

    iput v2, v0, LTX;->g:I

    goto/16 :goto_0

    :goto_1d
    :pswitch_6
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    if-lez v2, :cond_0

    iget v2, v0, LTX;->i:I

    const/16 v28, 0x8

    shl-int/lit8 v2, v2, 0x8

    iput v2, v0, LTX;->i:I

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v6

    or-int/2addr v2, v6

    iput v2, v0, LTX;->i:I

    const v6, 0x7ffe8001

    if-eq v2, v6, :cond_36

    const v6, -0x180fe80

    if-eq v2, v6, :cond_36

    const v6, 0x1fffe800

    if-eq v2, v6, :cond_36

    const v6, -0xe0ff18

    if-ne v2, v6, :cond_2f

    goto :goto_21

    :cond_2f
    const v6, 0x64582025

    if-eq v2, v6, :cond_35

    const v6, 0x25205864

    if-ne v2, v6, :cond_30

    goto :goto_20

    :cond_30
    if-eq v2, v13, :cond_34

    const v6, -0xde4bec0

    if-ne v2, v6, :cond_31

    goto :goto_1f

    :cond_31
    const v6, 0x71c442e8

    if-eq v2, v6, :cond_33

    const v6, -0x17bd3b8f

    if-ne v2, v6, :cond_32

    goto :goto_1e

    :cond_32
    const/4 v2, 0x0

    goto :goto_22

    :cond_33
    :goto_1e
    move v2, v3

    goto :goto_22

    :cond_34
    :goto_1f
    move v2, v5

    goto :goto_22

    :cond_35
    :goto_20
    move v2, v12

    goto :goto_22

    :cond_36
    :goto_21
    move v2, v4

    :goto_22
    iput v2, v0, LTX;->m:I

    if-eqz v2, :cond_3a

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    iget v6, v0, LTX;->i:I

    shr-int/lit8 v7, v6, 0x18

    and-int/lit16 v7, v7, 0xff

    int-to-byte v7, v7

    const/4 v9, 0x0

    aput-byte v7, v2, v9

    shr-int/lit8 v7, v6, 0x10

    and-int/lit16 v7, v7, 0xff

    int-to-byte v7, v7

    aput-byte v7, v2, v4

    shr-int/lit8 v7, v6, 0x8

    and-int/lit16 v7, v7, 0xff

    int-to-byte v7, v7

    aput-byte v7, v2, v12

    and-int/lit16 v6, v6, 0xff

    int-to-byte v6, v6

    aput-byte v6, v2, v5

    iput v3, v0, LTX;->h:I

    const/4 v9, 0x0

    iput v9, v0, LTX;->i:I

    iget v2, v0, LTX;->m:I

    if-eq v2, v5, :cond_39

    if-ne v2, v3, :cond_37

    goto :goto_23

    :cond_37
    if-ne v2, v4, :cond_38

    iput v4, v0, LTX;->g:I

    goto/16 :goto_0

    :cond_38
    iput v12, v0, LTX;->g:I

    goto/16 :goto_0

    :cond_39
    :goto_23
    iput v3, v0, LTX;->g:I

    goto/16 :goto_0

    :cond_3a
    const/4 v9, 0x0

    goto/16 :goto_1d

    :cond_3b
    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Landroidx/media3/common/util/ParsableByteArray;[BI)Z
    .locals 2

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    iget v1, p0, LTX;->h:I

    sub-int v1, p3, v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget v1, p0, LTX;->h:I

    invoke-virtual {p1, p2, v1, v0}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget p1, p0, LTX;->h:I

    add-int/2addr p1, v0

    iput p1, p0, LTX;->h:I

    if-ne p1, p3, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final c()V
    .locals 3

    const/4 v0, 0x0

    iput v0, p0, LTX;->g:I

    iput v0, p0, LTX;->h:I

    iput v0, p0, LTX;->i:I

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, LTX;->p:J

    iget-object v1, p0, LTX;->b:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {v1, v0}, Ljava/util/concurrent/atomic/AtomicInteger;->set(I)V

    return-void
.end method

.method public final d(Z)V
    .locals 0

    return-void
.end method

.method public final e(Lr50;LUL;)V
    .locals 1

    invoke-virtual {p2}, LUL;->b()V

    invoke-virtual {p2}, LUL;->c()V

    iget-object v0, p2, LUL;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, LTX;->e:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget p2, p2, LUL;->c:I

    const/4 v0, 0x1

    invoke-interface {p1, p2, v0}, Lr50;->n(II)LYc2;

    move-result-object p1

    iput-object p1, p0, LTX;->f:LYc2;

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, LTX;->p:J

    return-void
.end method

.method public final g(Lq;)V
    .locals 4

    iget v0, p1, Lq;->b:I

    iget-object v1, p1, Lq;->a:Ljava/lang/String;

    iget p1, p1, Lq;->c:I

    const v2, -0x7fffffff

    if-eq v0, v2, :cond_3

    const/4 v2, -0x1

    if-ne p1, v2, :cond_0

    goto :goto_1

    :cond_0
    iget-object v2, p0, LTX;->k:Landroidx/media3/common/Format;

    if-eqz v2, :cond_1

    iget v3, v2, Landroidx/media3/common/Format;->channelCount:I

    if-ne p1, v3, :cond_1

    iget v3, v2, Landroidx/media3/common/Format;->sampleRate:I

    if-ne v0, v3, :cond_1

    iget-object v2, v2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v1, v2}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_3

    :cond_1
    iget-object v2, p0, LTX;->k:Landroidx/media3/common/Format;

    if-nez v2, :cond_2

    new-instance v2, Landroidx/media3/common/Format$Builder;

    invoke-direct {v2}, Landroidx/media3/common/Format$Builder;-><init>()V

    goto :goto_0

    :cond_2
    invoke-virtual {v2}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v2

    :goto_0
    iget-object v3, p0, LTX;->e:Ljava/lang/String;

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2, v1}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    iget-object v0, p0, LTX;->c:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    iget v0, p0, LTX;->d:I

    invoke-virtual {p1, v0}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p1

    iput-object p1, p0, LTX;->k:Landroidx/media3/common/Format;

    iget-object v0, p0, LTX;->f:LYc2;

    invoke-interface {v0, p1}, LYc2;->c(Landroidx/media3/common/Format;)V

    :cond_3
    :goto_1
    return-void
.end method
