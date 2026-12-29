.class public final Ls2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# instance fields
.field public final a:Landroidx/media3/common/util/ParsableBitArray;

.field public final b:Landroidx/media3/common/util/ParsableByteArray;

.field public final c:Ljava/lang/String;

.field public final d:I

.field public e:Ljava/lang/String;

.field public f:LYc2;

.field public g:I

.field public h:I

.field public i:Z

.field public j:J

.field public k:Landroidx/media3/common/Format;

.field public l:I

.field public m:J


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x0

    const/4 v1, 0x0

    .line 1
    invoke-direct {p0, v0, v1}, Ls2;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;I)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Landroidx/media3/common/util/ParsableBitArray;

    const/16 v1, 0x80

    new-array v1, v1, [B

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    iput-object v0, p0, Ls2;->a:Landroidx/media3/common/util/ParsableBitArray;

    .line 4
    new-instance v1, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v0, v0, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-direct {v1, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object v1, p0, Ls2;->b:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v0, 0x0

    .line 5
    iput v0, p0, Ls2;->g:I

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 6
    iput-wide v0, p0, Ls2;->m:J

    .line 7
    iput-object p1, p0, Ls2;->c:Ljava/lang/String;

    .line 8
    iput p2, p0, Ls2;->d:I

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Ls2;->f:LYc2;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    :goto_0
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    if-lez v2, :cond_3e

    iget v2, v0, Ls2;->g:I

    const/16 v3, 0xb

    const/4 v4, 0x2

    iget-object v5, v0, Ls2;->b:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz v2, :cond_39

    if-eq v2, v6, :cond_3

    if-eq v2, v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    iget v3, v0, Ls2;->l:I

    iget v4, v0, Ls2;->h:I

    sub-int/2addr v3, v4

    invoke-static {v2, v3}, Ljava/lang/Math;->min(II)I

    move-result v2

    iget-object v3, v0, Ls2;->f:LYc2;

    invoke-interface {v3, v1, v2, v7}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v3, v0, Ls2;->h:I

    add-int/2addr v3, v2

    iput v3, v0, Ls2;->h:I

    iget v2, v0, Ls2;->l:I

    if-ne v3, v2, :cond_0

    iget-wide v2, v0, Ls2;->m:J

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v2, v4

    if-eqz v2, :cond_2

    goto :goto_1

    :cond_2
    move v6, v7

    :goto_1
    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v8, v0, Ls2;->f:LYc2;

    iget-wide v9, v0, Ls2;->m:J

    iget v12, v0, Ls2;->l:I

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v11, 0x1

    invoke-interface/range {v8 .. v14}, LYc2;->a(JIIILXc2;)V

    iget-wide v2, v0, Ls2;->m:J

    iget-wide v4, v0, Ls2;->j:J

    add-long/2addr v2, v4

    iput-wide v2, v0, Ls2;->m:J

    iput v7, v0, Ls2;->g:I

    goto :goto_0

    :cond_3
    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    iget v9, v0, Ls2;->h:I

    const/16 v10, 0x80

    rsub-int v9, v9, 0x80

    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    move-result v8

    iget v9, v0, Ls2;->h:I

    invoke-virtual {v1, v2, v9, v8}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget v2, v0, Ls2;->h:I

    add-int/2addr v2, v8

    iput v2, v0, Ls2;->h:I

    if-ne v2, v10, :cond_0

    iget-object v2, v0, Ls2;->a:Landroidx/media3/common/util/ParsableBitArray;

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->getPosition()I

    move-result v8

    const/16 v9, 0x28

    invoke-virtual {v2, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v9, 0x5

    invoke-virtual {v2, v9}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v11

    const/16 v12, 0xa

    if-le v11, v12, :cond_4

    move v11, v6

    goto :goto_2

    :cond_4
    move v11, v7

    :goto_2
    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    const-string v8, "audio/ac3"

    sget-object v13, Lt2;->d:[I

    sget-object v14, Lt2;->b:[I

    const/16 v15, 0x8

    const/4 v7, 0x3

    if-eqz v11, :cond_30

    const/16 v11, 0x10

    invoke-virtual {v2, v11}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v10

    if-eqz v10, :cond_7

    if-eq v10, v6, :cond_6

    if-eq v10, v4, :cond_5

    const/4 v10, -0x1

    goto :goto_3

    :cond_5
    move v10, v4

    goto :goto_3

    :cond_6
    move v10, v6

    goto :goto_3

    :cond_7
    const/4 v10, 0x0

    :goto_3
    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v3

    add-int/2addr v3, v6

    mul-int/2addr v3, v4

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v11

    if-ne v11, v7, :cond_8

    sget-object v14, Lt2;->c:[I

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v16

    aget v14, v14, v16

    move/from16 v19, v7

    const/4 v4, 0x6

    goto :goto_4

    :cond_8
    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v16

    sget-object v18, Lt2;->a:[I

    aget v18, v18, v16

    aget v14, v14, v11

    move/from16 v19, v16

    move/from16 v4, v18

    :goto_4
    mul-int/lit16 v6, v4, 0x100

    mul-int v16, v3, v14

    mul-int/lit8 v20, v4, 0x20

    div-int v16, v16, v20

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v21

    aget v13, v13, v9

    add-int v13, v13, v21

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    if-eqz v12, :cond_9

    invoke-virtual {v2, v15}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_9
    if-nez v9, :cond_a

    const/4 v12, 0x5

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    if-eqz v12, :cond_a

    invoke-virtual {v2, v15}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_a
    const/4 v12, 0x1

    if-ne v10, v12, :cond_b

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    if-eqz v12, :cond_b

    const/16 v12, 0x10

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_b
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    if-eqz v12, :cond_24

    const/4 v12, 0x2

    if-le v9, v12, :cond_c

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_c
    and-int/lit8 v18, v9, 0x1

    if-eqz v18, :cond_d

    if-le v9, v12, :cond_d

    const/4 v12, 0x6

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_5

    :cond_d
    const/4 v12, 0x6

    :goto_5
    and-int/lit8 v17, v9, 0x4

    if-eqz v17, :cond_e

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_e
    if-eqz v21, :cond_f

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    if-eqz v12, :cond_f

    const/4 v12, 0x5

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_f
    if-nez v10, :cond_24

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    if-eqz v12, :cond_10

    const/4 v12, 0x6

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_6

    :cond_10
    const/4 v12, 0x6

    :goto_6
    if-nez v9, :cond_11

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v17

    if-eqz v17, :cond_11

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_11
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v17

    if-eqz v17, :cond_12

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_12
    const/4 v12, 0x2

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v15

    const/4 v7, 0x1

    if-ne v15, v7, :cond_13

    const/4 v7, 0x5

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    move v15, v12

    goto/16 :goto_a

    :cond_13
    const/4 v7, 0x5

    if-ne v15, v12, :cond_15

    const/16 v12, 0xc

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_14
    const/4 v15, 0x2

    goto/16 :goto_a

    :cond_15
    const/4 v12, 0x3

    if-ne v15, v12, :cond_14

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v12

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_1e

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    if-eqz v7, :cond_16

    const/4 v7, 0x4

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_7

    :cond_16
    const/4 v7, 0x4

    :goto_7
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_17

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_17
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_18

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_18
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_19

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_19
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_1a

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_1a
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_1b

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_1b
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_1c

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_1c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_1e

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_1d

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_1d
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_1e

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_1e
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    if-eqz v7, :cond_1f

    const/4 v7, 0x5

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    if-eqz v7, :cond_1f

    const/4 v7, 0x7

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    if-eqz v7, :cond_1f

    const/16 v7, 0x8

    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :goto_8
    const/4 v15, 0x2

    goto :goto_9

    :cond_1f
    const/16 v7, 0x8

    goto :goto_8

    :goto_9
    add-int/2addr v12, v15

    mul-int/2addr v12, v7

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->byteAlign()V

    :goto_a
    if-ge v9, v15, :cond_21

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    const/16 v12, 0xe

    if-eqz v7, :cond_20

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_20
    if-nez v9, :cond_21

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    if-eqz v7, :cond_21

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_21
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v7

    if-eqz v7, :cond_24

    move/from16 v7, v19

    if-nez v7, :cond_22

    const/4 v12, 0x5

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_c

    :cond_22
    const/4 v15, 0x0

    :goto_b
    const/4 v12, 0x5

    if-ge v15, v4, :cond_25

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v19

    if-eqz v19, :cond_23

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_23
    add-int/lit8 v15, v15, 0x1

    goto :goto_b

    :cond_24
    move/from16 v7, v19

    :cond_25
    :goto_c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v4

    if-eqz v4, :cond_2a

    const/4 v12, 0x5

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v12, 0x2

    if-ne v9, v12, :cond_26

    const/4 v4, 0x4

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_26
    const/4 v4, 0x6

    if-lt v9, v4, :cond_27

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_27
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v4

    if-eqz v4, :cond_28

    const/16 v4, 0x8

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_d

    :cond_28
    const/16 v4, 0x8

    :goto_d
    if-nez v9, :cond_29

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v9

    if-eqz v9, :cond_29

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_29
    const/4 v12, 0x3

    if-ge v11, v12, :cond_2b

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    goto :goto_e

    :cond_2a
    const/4 v12, 0x3

    :cond_2b
    :goto_e
    if-nez v10, :cond_2c

    if-eq v7, v12, :cond_2c

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    :cond_2c
    const/4 v15, 0x2

    if-ne v10, v15, :cond_2e

    if-eq v7, v12, :cond_2d

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v4

    if-eqz v4, :cond_2e

    :cond_2d
    const/4 v12, 0x6

    goto :goto_f

    :cond_2e
    const/4 v12, 0x6

    goto :goto_10

    :goto_f
    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :goto_10
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v4

    if-eqz v4, :cond_2f

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v4

    const/4 v7, 0x1

    if-ne v4, v7, :cond_2f

    const/16 v4, 0x8

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    if-ne v2, v7, :cond_2f

    const-string v2, "audio/eac3-joc"

    goto :goto_11

    :cond_2f
    const-string v2, "audio/eac3"

    :goto_11
    move/from16 v7, v16

    goto :goto_16

    :cond_30
    const/16 v3, 0x20

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v12, 0x2

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v3

    const/4 v12, 0x3

    if-ne v3, v12, :cond_31

    const/4 v4, 0x0

    :goto_12
    const/4 v12, 0x6

    goto :goto_13

    :cond_31
    move-object v4, v8

    goto :goto_12

    :goto_13
    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v6

    div-int/lit8 v7, v6, 0x2

    sget-object v9, Lt2;->e:[I

    aget v7, v9, v7

    mul-int/lit16 v7, v7, 0x3e8

    invoke-static {v3, v6}, Lt2;->a(II)I

    move-result v6

    const/16 v9, 0x8

    invoke-virtual {v2, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v12, 0x3

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    and-int/lit8 v10, v9, 0x1

    if-eqz v10, :cond_32

    const/4 v12, 0x1

    if-eq v9, v12, :cond_32

    const/4 v12, 0x2

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_14

    :cond_32
    const/4 v12, 0x2

    :goto_14
    and-int/lit8 v10, v9, 0x4

    if-eqz v10, :cond_33

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_33
    if-ne v9, v12, :cond_34

    invoke-virtual {v2, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_34
    const/4 v12, 0x3

    if-ge v3, v12, :cond_35

    aget v15, v14, v3

    goto :goto_15

    :cond_35
    const/4 v15, -0x1

    :goto_15
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v2

    aget v3, v13, v9

    add-int v13, v3, v2

    const/16 v2, 0x600

    move v3, v6

    move v14, v15

    move v6, v2

    move-object v2, v4

    :goto_16
    iget-object v4, v0, Ls2;->k:Landroidx/media3/common/Format;

    if-eqz v4, :cond_36

    iget v9, v4, Landroidx/media3/common/Format;->channelCount:I

    if-ne v13, v9, :cond_36

    iget v9, v4, Landroidx/media3/common/Format;->sampleRate:I

    if-ne v14, v9, :cond_36

    iget-object v4, v4, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v2, v4}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_38

    :cond_36
    new-instance v4, Landroidx/media3/common/Format$Builder;

    invoke-direct {v4}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v9, v0, Ls2;->e:Ljava/lang/String;

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v13}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v14}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v9, v0, Ls2;->c:Ljava/lang/String;

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v9, v0, Ls2;->d:I

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v7}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v8, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_37

    invoke-virtual {v4, v7}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    :cond_37
    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    iput-object v2, v0, Ls2;->k:Landroidx/media3/common/Format;

    iget-object v4, v0, Ls2;->f:LYc2;

    invoke-interface {v4, v2}, LYc2;->c(Landroidx/media3/common/Format;)V

    :cond_38
    iput v3, v0, Ls2;->l:I

    const-wide/32 v2, 0xf4240

    int-to-long v6, v6

    mul-long/2addr v6, v2

    iget-object v2, v0, Ls2;->k:Landroidx/media3/common/Format;

    iget v2, v2, Landroidx/media3/common/Format;->sampleRate:I

    int-to-long v2, v2

    div-long/2addr v6, v2

    iput-wide v6, v0, Ls2;->j:J

    const/4 v2, 0x0

    invoke-virtual {v5, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v3, v0, Ls2;->f:LYc2;

    const/16 v4, 0x80

    invoke-interface {v3, v5, v4, v2}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    const/4 v12, 0x2

    iput v12, v0, Ls2;->g:I

    goto/16 :goto_0

    :cond_39
    :goto_17
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    if-lez v2, :cond_0

    iget-boolean v2, v0, Ls2;->i:Z

    if-nez v2, :cond_3b

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v2

    if-ne v2, v3, :cond_3a

    const/4 v12, 0x1

    goto :goto_18

    :cond_3a
    const/4 v12, 0x0

    :goto_18
    iput-boolean v12, v0, Ls2;->i:Z

    goto :goto_17

    :cond_3b
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v2

    const/16 v4, 0x77

    if-ne v2, v4, :cond_3c

    const/4 v12, 0x0

    iput-boolean v12, v0, Ls2;->i:Z

    const/4 v7, 0x1

    iput v7, v0, Ls2;->g:I

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    aput-byte v3, v2, v12

    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    aput-byte v4, v2, v7

    const/4 v15, 0x2

    iput v15, v0, Ls2;->h:I

    goto/16 :goto_0

    :cond_3c
    const/4 v7, 0x1

    const/4 v12, 0x0

    const/4 v15, 0x2

    if-ne v2, v3, :cond_3d

    move v2, v7

    goto :goto_19

    :cond_3d
    move v2, v12

    :goto_19
    iput-boolean v2, v0, Ls2;->i:Z

    goto :goto_17

    :cond_3e
    return-void
.end method

.method public final c()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Ls2;->g:I

    iput v0, p0, Ls2;->h:I

    iput-boolean v0, p0, Ls2;->i:Z

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Ls2;->m:J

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

    iput-object v0, p0, Ls2;->e:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget p2, p2, LUL;->c:I

    const/4 v0, 0x1

    invoke-interface {p1, p2, v0}, Lr50;->n(II)LYc2;

    move-result-object p1

    iput-object p1, p0, Ls2;->f:LYc2;

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, Ls2;->m:J

    return-void
.end method
