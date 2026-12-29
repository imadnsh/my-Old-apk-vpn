.class public final LB6;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# static fields
.field public static final w:[B


# instance fields
.field public final a:Z

.field public final b:Landroidx/media3/common/util/ParsableBitArray;

.field public final c:Landroidx/media3/common/util/ParsableByteArray;

.field public final d:Ljava/lang/String;

.field public final e:I

.field public f:Ljava/lang/String;

.field public g:LYc2;

.field public h:LYc2;

.field public i:I

.field public j:I

.field public k:I

.field public l:Z

.field public m:Z

.field public n:I

.field public o:I

.field public p:I

.field public q:Z

.field public r:J

.field public s:I

.field public t:J

.field public u:LYc2;

.field public v:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x3

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, LB6;->w:[B

    return-void

    nop

    :array_0
    .array-data 1
        0x49t
        0x44t
        0x33t
    .end array-data
.end method

.method public constructor <init>(ILjava/lang/String;Z)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/media3/common/util/ParsableBitArray;

    const/4 v1, 0x7

    new-array v1, v1, [B

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    iput-object v0, p0, LB6;->b:Landroidx/media3/common/util/ParsableBitArray;

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    sget-object v1, LB6;->w:[B

    const/16 v2, 0xa

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v1

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object v0, p0, LB6;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v0, 0x0

    iput v0, p0, LB6;->i:I

    iput v0, p0, LB6;->j:I

    const/16 v0, 0x100

    iput v0, p0, LB6;->k:I

    const/4 v0, -0x1

    iput v0, p0, LB6;->n:I

    iput v0, p0, LB6;->o:I

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LB6;->r:J

    iput-wide v0, p0, LB6;->t:J

    iput-boolean p3, p0, LB6;->a:Z

    iput-object p2, p0, LB6;->d:Ljava/lang/String;

    iput p1, p0, LB6;->e:I

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, LB6;->g:LYc2;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, LB6;->u:LYc2;

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, LB6;->h:LYc2;

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    :goto_0
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    if-lez v2, :cond_27

    iget v2, v0, LB6;->i:I

    const/16 v3, 0x100

    const/4 v4, -0x1

    const/16 v5, 0xd

    iget-object v6, v0, LB6;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v7, 0x7

    const/4 v8, 0x3

    iget-object v9, v0, LB6;->b:Landroidx/media3/common/util/ParsableBitArray;

    const/4 v10, 0x4

    const/4 v11, 0x2

    const/4 v12, 0x0

    const/4 v13, 0x1

    if-eqz v2, :cond_d

    if-eq v2, v13, :cond_9

    const/16 v4, 0xa

    if-eq v2, v11, :cond_8

    if-eq v2, v8, :cond_3

    if-ne v2, v10, :cond_2

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    iget v4, v0, LB6;->s:I

    iget v5, v0, LB6;->j:I

    sub-int/2addr v4, v5

    invoke-static {v2, v4}, Ljava/lang/Math;->min(II)I

    move-result v2

    iget-object v4, v0, LB6;->u:LYc2;

    invoke-interface {v4, v1, v2, v12}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v4, v0, LB6;->j:I

    add-int/2addr v4, v2

    iput v4, v0, LB6;->j:I

    iget v2, v0, LB6;->s:I

    if-ne v4, v2, :cond_0

    iget-wide v4, v0, LB6;->t:J

    const-wide v6, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v4, v6

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    move v13, v12

    :goto_1
    invoke-static {v13}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v4, v0, LB6;->u:LYc2;

    iget-wide v5, v0, LB6;->t:J

    iget v8, v0, LB6;->s:I

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v7, 0x1

    invoke-interface/range {v4 .. v10}, LYc2;->a(JIIILXc2;)V

    iget-wide v4, v0, LB6;->t:J

    iget-wide v6, v0, LB6;->v:J

    add-long/2addr v4, v6

    iput-wide v4, v0, LB6;->t:J

    iput v12, v0, LB6;->i:I

    iput v12, v0, LB6;->j:I

    iput v3, v0, LB6;->k:I

    goto :goto_0

    :cond_2
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_3
    iget-boolean v2, v0, LB6;->l:Z

    const/4 v3, 0x5

    if-eqz v2, :cond_4

    move v2, v7

    goto :goto_2

    :cond_4
    move v2, v3

    :goto_2
    iget-object v6, v9, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v14

    iget v15, v0, LB6;->j:I

    sub-int v15, v2, v15

    invoke-static {v14, v15}, Ljava/lang/Math;->min(II)I

    move-result v14

    iget v15, v0, LB6;->j:I

    invoke-virtual {v1, v6, v15, v14}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget v6, v0, LB6;->j:I

    add-int/2addr v6, v14

    iput v6, v0, LB6;->j:I

    if-ne v6, v2, :cond_0

    invoke-virtual {v9, v12}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    iget-boolean v2, v0, LB6;->q:Z

    if-nez v2, :cond_6

    invoke-virtual {v9, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    add-int/2addr v2, v13

    if-eq v2, v11, :cond_5

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "Detected audio object type: "

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ", but assuming AAC LC."

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v4, "AdtsReader"

    invoke-static {v4, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    move v2, v11

    :cond_5
    invoke-virtual {v9, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v9, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v3

    iget v4, v0, LB6;->o:I

    shl-int/2addr v2, v8

    and-int/lit16 v2, v2, 0xf8

    shr-int/lit8 v6, v4, 0x1

    and-int/2addr v6, v7

    or-int/2addr v2, v6

    int-to-byte v2, v2

    shl-int/2addr v4, v7

    and-int/lit16 v4, v4, 0x80

    shl-int/2addr v3, v8

    and-int/lit8 v3, v3, 0x78

    or-int/2addr v3, v4

    int-to-byte v3, v3

    new-array v4, v11, [B

    aput-byte v2, v4, v12

    aput-byte v3, v4, v13

    new-instance v2, Landroidx/media3/common/util/ParsableBitArray;

    invoke-direct {v2, v4}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    invoke-static {v2, v12}, LLV1;->Q(Landroidx/media3/common/util/ParsableBitArray;Z)Lq;

    move-result-object v2

    new-instance v3, Landroidx/media3/common/Format$Builder;

    invoke-direct {v3}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v6, v0, LB6;->f:Ljava/lang/String;

    invoke-virtual {v3, v6}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    const-string v6, "audio/mp4a-latm"

    invoke-virtual {v3, v6}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    iget-object v6, v2, Lq;->a:Ljava/lang/String;

    invoke-virtual {v3, v6}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    iget v6, v2, Lq;->c:I

    invoke-virtual {v3, v6}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    iget v2, v2, Lq;->b:I

    invoke-virtual {v3, v2}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget-object v3, v0, LB6;->d:Ljava/lang/String;

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v3, v0, LB6;->e:I

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    iget v3, v2, Landroidx/media3/common/Format;->sampleRate:I

    int-to-long v3, v3

    const-wide/32 v6, 0x3d090000

    div-long/2addr v6, v3

    iput-wide v6, v0, LB6;->r:J

    iget-object v3, v0, LB6;->g:LYc2;

    invoke-interface {v3, v2}, LYc2;->c(Landroidx/media3/common/Format;)V

    iput-boolean v13, v0, LB6;->q:Z

    goto :goto_3

    :cond_6
    invoke-virtual {v9, v4}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :goto_3
    invoke-virtual {v9, v10}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v9, v5}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    add-int/lit8 v3, v2, -0x7

    iget-boolean v4, v0, LB6;->l:Z

    if-eqz v4, :cond_7

    add-int/lit8 v3, v2, -0x9

    :cond_7
    iget-object v2, v0, LB6;->g:LYc2;

    iget-wide v4, v0, LB6;->r:J

    iput v10, v0, LB6;->i:I

    iput v12, v0, LB6;->j:I

    iput-object v2, v0, LB6;->u:LYc2;

    iput-wide v4, v0, LB6;->v:J

    iput v3, v0, LB6;->s:I

    goto/16 :goto_0

    :cond_8
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v3

    iget v5, v0, LB6;->j:I

    rsub-int/lit8 v5, v5, 0xa

    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget v5, v0, LB6;->j:I

    invoke-virtual {v1, v2, v5, v3}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget v2, v0, LB6;->j:I

    add-int/2addr v2, v3

    iput v2, v0, LB6;->j:I

    if-ne v2, v4, :cond_0

    iget-object v2, v0, LB6;->h:LYc2;

    invoke-interface {v2, v6, v4, v12}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    const/4 v2, 0x6

    invoke-virtual {v6, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v2, v0, LB6;->h:LYc2;

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readSynchSafeInt()I

    move-result v3

    add-int/2addr v3, v4

    iput v10, v0, LB6;->i:I

    iput v4, v0, LB6;->j:I

    iput-object v2, v0, LB6;->u:LYc2;

    const-wide/16 v4, 0x0

    iput-wide v4, v0, LB6;->v:J

    iput v3, v0, LB6;->s:I

    goto/16 :goto_0

    :cond_9
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    if-nez v2, :cond_a

    goto/16 :goto_0

    :cond_a
    iget-object v2, v9, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v6

    aget-byte v5, v5, v6

    aput-byte v5, v2, v12

    invoke-virtual {v9, v11}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    invoke-virtual {v9, v10}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    iget v5, v0, LB6;->o:I

    if-eq v5, v4, :cond_b

    if-eq v2, v5, :cond_b

    iput-boolean v12, v0, LB6;->m:Z

    iput v12, v0, LB6;->i:I

    iput v12, v0, LB6;->j:I

    iput v3, v0, LB6;->k:I

    goto/16 :goto_0

    :cond_b
    iget-boolean v3, v0, LB6;->m:Z

    if-nez v3, :cond_c

    iput-boolean v13, v0, LB6;->m:Z

    iget v3, v0, LB6;->p:I

    iput v3, v0, LB6;->n:I

    iput v2, v0, LB6;->o:I

    :cond_c
    iput v8, v0, LB6;->i:I

    iput v12, v0, LB6;->j:I

    goto/16 :goto_0

    :cond_d
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v14

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v15

    :goto_4
    if-ge v14, v15, :cond_26

    add-int/lit8 v3, v14, 0x1

    move/from16 v16, v8

    aget-byte v8, v2, v14

    and-int/lit16 v7, v8, 0xff

    iget v5, v0, LB6;->k:I

    const/16 v11, 0x200

    if-ne v5, v11, :cond_20

    int-to-byte v5, v7

    and-int/lit16 v5, v5, 0xff

    const v18, 0xff00

    or-int v5, v18, v5

    const v19, 0xfff6

    and-int v5, v5, v19

    const v11, 0xfff0

    if-ne v5, v11, :cond_20

    iget-boolean v5, v0, LB6;->m:Z

    if-nez v5, :cond_1d

    add-int/lit8 v5, v14, -0x1

    invoke-virtual {v1, v14}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v11, v9, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v4

    if-ge v4, v13, :cond_e

    :goto_5
    const/4 v11, -0x1

    goto/16 :goto_7

    :cond_e
    invoke-virtual {v1, v11, v12, v13}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-virtual {v9, v10}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    invoke-virtual {v9, v13}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v4

    iget v11, v0, LB6;->n:I

    const/4 v10, -0x1

    if-eq v11, v10, :cond_f

    if-eq v4, v11, :cond_f

    move v11, v10

    goto/16 :goto_7

    :cond_f
    iget v11, v0, LB6;->o:I

    if-eq v11, v10, :cond_12

    iget-object v10, v9, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v11

    if-ge v11, v13, :cond_10

    goto/16 :goto_8

    :cond_10
    invoke-virtual {v1, v10, v12, v13}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    const/4 v10, 0x2

    invoke-virtual {v9, v10}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    const/4 v10, 0x4

    invoke-virtual {v9, v10}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v11

    iget v13, v0, LB6;->o:I

    if-eq v11, v13, :cond_11

    goto :goto_5

    :cond_11
    invoke-virtual {v1, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_6

    :cond_12
    const/4 v10, 0x4

    :goto_6
    iget-object v11, v9, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v13

    if-ge v13, v10, :cond_13

    goto :goto_8

    :cond_13
    invoke-virtual {v1, v11, v12, v10}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    const/16 v11, 0xe

    invoke-virtual {v9, v11}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    const/16 v11, 0xd

    invoke-virtual {v9, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    const/4 v10, 0x7

    if-ge v13, v10, :cond_14

    goto :goto_5

    :cond_14
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v17

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v10

    add-int/2addr v5, v13

    if-lt v5, v10, :cond_15

    goto :goto_8

    :cond_15
    aget-byte v13, v17, v5

    const/4 v11, -0x1

    if-ne v13, v11, :cond_17

    add-int/lit8 v5, v5, 0x1

    if-ne v5, v10, :cond_16

    goto :goto_8

    :cond_16
    aget-byte v5, v17, v5

    and-int/lit16 v10, v5, 0xff

    or-int v10, v18, v10

    and-int v10, v10, v19

    const v13, 0xfff0

    if-ne v10, v13, :cond_1c

    and-int/lit8 v5, v5, 0x8

    shr-int/lit8 v5, v5, 0x3

    if-ne v5, v4, :cond_1c

    goto :goto_8

    :cond_17
    const/16 v4, 0x49

    if-eq v13, v4, :cond_18

    goto :goto_7

    :cond_18
    add-int/lit8 v4, v5, 0x1

    if-ne v4, v10, :cond_19

    goto :goto_8

    :cond_19
    aget-byte v4, v17, v4

    const/16 v13, 0x44

    if-eq v4, v13, :cond_1a

    goto :goto_7

    :cond_1a
    add-int/lit8 v5, v5, 0x2

    if-ne v5, v10, :cond_1b

    goto :goto_8

    :cond_1b
    aget-byte v4, v17, v5

    const/16 v5, 0x33

    if-ne v4, v5, :cond_1c

    goto :goto_8

    :cond_1c
    :goto_7
    const/4 v4, 0x1

    goto :goto_b

    :cond_1d
    :goto_8
    and-int/lit8 v2, v8, 0x8

    shr-int/lit8 v2, v2, 0x3

    iput v2, v0, LB6;->p:I

    and-int/lit8 v2, v8, 0x1

    if-nez v2, :cond_1e

    const/4 v2, 0x1

    goto :goto_9

    :cond_1e
    move v2, v12

    :goto_9
    iput-boolean v2, v0, LB6;->l:Z

    iget-boolean v2, v0, LB6;->m:Z

    if-nez v2, :cond_1f

    const/4 v4, 0x1

    iput v4, v0, LB6;->i:I

    iput v12, v0, LB6;->j:I

    goto :goto_a

    :cond_1f
    move/from16 v2, v16

    iput v2, v0, LB6;->i:I

    iput v12, v0, LB6;->j:I

    :goto_a
    invoke-virtual {v1, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_0

    :cond_20
    move v11, v4

    move v4, v13

    :goto_b
    iget v5, v0, LB6;->k:I

    or-int/2addr v7, v5

    const/16 v8, 0x149

    if-eq v7, v8, :cond_25

    const/16 v8, 0x1ff

    if-eq v7, v8, :cond_24

    const/16 v8, 0x344

    if-eq v7, v8, :cond_23

    const/16 v8, 0x433

    if-eq v7, v8, :cond_22

    const/16 v7, 0x100

    if-eq v5, v7, :cond_21

    iput v7, v0, LB6;->k:I

    const/4 v5, 0x3

    const/4 v10, 0x2

    goto :goto_d

    :cond_21
    const/4 v5, 0x3

    const/4 v10, 0x2

    goto :goto_c

    :cond_22
    const/4 v10, 0x2

    iput v10, v0, LB6;->i:I

    const/4 v5, 0x3

    iput v5, v0, LB6;->j:I

    iput v12, v0, LB6;->s:I

    invoke-virtual {v6, v12}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v1, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_0

    :cond_23
    const/4 v5, 0x3

    const/16 v7, 0x100

    const/4 v10, 0x2

    const/16 v8, 0x400

    iput v8, v0, LB6;->k:I

    goto :goto_c

    :cond_24
    const/4 v5, 0x3

    const/16 v7, 0x100

    const/16 v8, 0x200

    const/4 v10, 0x2

    iput v8, v0, LB6;->k:I

    goto :goto_c

    :cond_25
    const/4 v5, 0x3

    const/16 v7, 0x100

    const/4 v10, 0x2

    const/16 v8, 0x300

    iput v8, v0, LB6;->k:I

    :goto_c
    move v14, v3

    :goto_d
    move v13, v4

    move v8, v5

    move v3, v7

    move v4, v11

    const/16 v5, 0xd

    const/4 v7, 0x7

    move v11, v10

    const/4 v10, 0x4

    goto/16 :goto_4

    :cond_26
    invoke-virtual {v1, v14}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_0

    :cond_27
    return-void
.end method

.method public final c()V
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LB6;->t:J

    const/4 v0, 0x0

    iput-boolean v0, p0, LB6;->m:Z

    iput v0, p0, LB6;->i:I

    iput v0, p0, LB6;->j:I

    const/16 v0, 0x100

    iput v0, p0, LB6;->k:I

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

    iget-object v0, p2, LUL;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, LB6;->f:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget v0, p2, LUL;->c:I

    const/4 v1, 0x1

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object v0

    iput-object v0, p0, LB6;->g:LYc2;

    iput-object v0, p0, LB6;->u:LYc2;

    iget-boolean v0, p0, LB6;->a:Z

    if-eqz v0, :cond_0

    invoke-virtual {p2}, LUL;->b()V

    invoke-virtual {p2}, LUL;->c()V

    iget v0, p2, LUL;->c:I

    const/4 v1, 0x5

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object p1

    iput-object p1, p0, LB6;->h:LYc2;

    new-instance v0, Landroidx/media3/common/Format$Builder;

    invoke-direct {v0}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {p2}, LUL;->c()V

    iget-object p2, p2, LUL;->e:Ljava/lang/Object;

    check-cast p2, Ljava/lang/String;

    invoke-virtual {v0, p2}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    const-string v0, "application/id3"

    invoke-virtual {p2, v0}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object p2

    invoke-virtual {p2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p2

    invoke-interface {p1, p2}, LYc2;->c(Landroidx/media3/common/Format;)V

    return-void

    :cond_0
    new-instance p1, LeU;

    invoke-direct {p1}, LeU;-><init>()V

    iput-object p1, p0, LB6;->h:LYc2;

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, LB6;->t:J

    return-void
.end method
