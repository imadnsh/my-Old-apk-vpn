.class public final LEa0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:Landroidx/media3/common/util/ParsableByteArray;

.field public final b:Landroidx/media3/common/util/ParsableByteArray;

.field public final c:Landroidx/media3/common/util/ParsableByteArray;

.field public final d:Landroidx/media3/common/util/ParsableByteArray;

.field public final e:LpN1;

.field public f:Lr50;

.field public g:I

.field public h:Z

.field public i:J

.field public j:I

.field public k:I

.field public l:I

.field public m:J

.field public n:Z

.field public o:LYj;

.field public p:Lhn2;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object v0, p0, LEa0;->a:Landroidx/media3/common/util/ParsableByteArray;

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v1, 0x9

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object v0, p0, LEa0;->b:Landroidx/media3/common/util/ParsableByteArray;

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v1, 0xb

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object v0, p0, LEa0;->c:Landroidx/media3/common/util/ParsableByteArray;

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object v0, p0, LEa0;->d:Landroidx/media3/common/util/ParsableByteArray;

    new-instance v0, LpN1;

    new-instance v1, LeU;

    invoke-direct {v1}, LeU;-><init>()V

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, LA;-><init>(Ljava/lang/Object;I)V

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, v0, LpN1;->c:J

    const/4 v1, 0x0

    new-array v2, v1, [J

    iput-object v2, v0, LpN1;->d:[J

    new-array v1, v1, [J

    iput-object v1, v0, LpN1;->e:[J

    iput-object v0, p0, LEa0;->e:LpN1;

    const/4 v0, 0x1

    iput v0, p0, LEa0;->g:I

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, LEa0;->f:Lr50;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    :goto_0
    iget v2, v0, LEa0;->g:I

    const/16 v3, 0x9

    const/16 v4, 0x8

    const/4 v5, 0x2

    const/4 v6, 0x4

    const/4 v7, 0x1

    if-eq v2, v7, :cond_29

    const/4 v9, 0x3

    if-eq v2, v5, :cond_28

    if-eq v2, v9, :cond_26

    if-ne v2, v6, :cond_25

    iget-boolean v2, v0, LEa0;->h:Z

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    iget-object v13, v0, LEa0;->e:LpN1;

    if-eqz v2, :cond_1

    iget-wide v14, v0, LEa0;->i:J

    iget-wide v11, v0, LEa0;->m:J

    add-long/2addr v14, v11

    :goto_1
    move-wide/from16 v17, v14

    goto :goto_2

    :cond_1
    iget-wide v11, v13, LpN1;->c:J

    cmp-long v2, v11, v9

    if-nez v2, :cond_2

    const-wide/16 v17, 0x0

    goto :goto_2

    :cond_2
    iget-wide v14, v0, LEa0;->m:J

    goto :goto_1

    :goto_2
    iget v2, v0, LEa0;->k:I

    if-ne v2, v4, :cond_e

    iget-object v4, v0, LEa0;->o:LYj;

    if-eqz v4, :cond_e

    iget-boolean v2, v0, LEa0;->n:Z

    if-nez v2, :cond_3

    iget-object v2, v0, LEa0;->f:Lr50;

    new-instance v3, Lgl;

    invoke-direct {v3, v9, v10}, Lgl;-><init>(J)V

    invoke-interface {v2, v3}, Lr50;->h(LVO1;)V

    iput-boolean v7, v0, LEa0;->n:Z

    :cond_3
    iget-object v2, v0, LEa0;->o:LYj;

    invoke-virtual/range {p0 .. p1}, LEa0;->d(Lp50;)Landroidx/media3/common/util/ParsableByteArray;

    move-result-object v3

    iget-object v4, v2, LA;->b:Ljava/lang/Object;

    check-cast v4, LYc2;

    iget-boolean v11, v2, LYj;->c:Z

    const/4 v12, 0x1

    if-nez v11, :cond_9

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v11

    shr-int/lit8 v14, v11, 0x4

    and-int/lit8 v14, v14, 0xf

    iput v14, v2, LYj;->e:I

    const/4 v15, 0x2

    if-ne v14, v15, :cond_4

    shr-int/lit8 v11, v11, 0x2

    and-int/lit8 v11, v11, 0x3

    sget-object v14, LYj;->f:[I

    aget v11, v14, v11

    new-instance v14, Landroidx/media3/common/Format$Builder;

    invoke-direct {v14}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v15, "audio/mpeg"

    invoke-virtual {v14, v15}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v14

    invoke-virtual {v14, v12}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v14

    invoke-virtual {v14, v11}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v11

    invoke-virtual {v11}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v11

    invoke-interface {v4, v11}, LYc2;->c(Landroidx/media3/common/Format;)V

    iput-boolean v12, v2, LYj;->d:Z

    goto :goto_5

    :cond_4
    const/4 v11, 0x7

    if-eq v14, v11, :cond_7

    const/16 v15, 0x8

    if-ne v14, v15, :cond_5

    goto :goto_3

    :cond_5
    const/16 v4, 0xa

    if-ne v14, v4, :cond_6

    goto :goto_5

    :cond_6
    new-instance v1, Landroidx/media3/extractor/flv/TagPayloadReader$UnsupportedFormatException;

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Audio format not supported: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v2, LYj;->e:I

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/media3/extractor/flv/TagPayloadReader$UnsupportedFormatException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_7
    :goto_3
    if-ne v14, v11, :cond_8

    const-string v11, "audio/g711-alaw"

    goto :goto_4

    :cond_8
    const-string v11, "audio/g711-mlaw"

    :goto_4
    new-instance v14, Landroidx/media3/common/Format$Builder;

    invoke-direct {v14}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v14, v11}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v11

    invoke-virtual {v11, v12}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v11

    const/16 v14, 0x1f40

    invoke-virtual {v11, v14}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v11

    invoke-virtual {v11}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v11

    invoke-interface {v4, v11}, LYc2;->c(Landroidx/media3/common/Format;)V

    iput-boolean v12, v2, LYj;->d:Z

    :goto_5
    iput-boolean v12, v2, LYj;->c:Z

    goto :goto_6

    :cond_9
    invoke-virtual {v3, v12}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :goto_6
    iget-object v4, v2, LA;->b:Ljava/lang/Object;

    check-cast v4, LYc2;

    iget v11, v2, LYj;->e:I

    const/4 v12, 0x2

    const/4 v14, 0x1

    const/4 v15, 0x0

    if-ne v11, v12, :cond_a

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v11

    invoke-interface {v4, v3, v11, v15}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget-object v2, v2, LA;->b:Ljava/lang/Object;

    move-object/from16 v16, v2

    check-cast v16, LYc2;

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v19, 0x1

    move/from16 v20, v11

    invoke-interface/range {v16 .. v22}, LYc2;->a(JIIILXc2;)V

    const/16 p2, 0x0

    goto :goto_7

    :cond_a
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v11

    if-nez v11, :cond_c

    iget-boolean v12, v2, LYj;->d:Z

    if-nez v12, :cond_c

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v11

    new-array v12, v11, [B

    invoke-virtual {v3, v12, v15, v11}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    new-instance v3, Landroidx/media3/common/util/ParsableBitArray;

    invoke-direct {v3, v12}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    invoke-static {v3, v15}, LLV1;->Q(Landroidx/media3/common/util/ParsableBitArray;Z)Lq;

    move-result-object v3

    new-instance v11, Landroidx/media3/common/Format$Builder;

    invoke-direct {v11}, Landroidx/media3/common/Format$Builder;-><init>()V

    const/16 p2, 0x0

    const-string v8, "audio/mp4a-latm"

    invoke-virtual {v11, v8}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v8

    iget-object v11, v3, Lq;->a:Ljava/lang/String;

    invoke-virtual {v8, v11}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v8

    iget v11, v3, Lq;->c:I

    invoke-virtual {v8, v11}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v8

    iget v3, v3, Lq;->b:I

    invoke-virtual {v8, v3}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-static {v12}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v8

    invoke-virtual {v3, v8}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v3

    invoke-interface {v4, v3}, LYc2;->c(Landroidx/media3/common/Format;)V

    iput-boolean v14, v2, LYj;->d:Z

    :cond_b
    move v14, v15

    goto :goto_7

    :cond_c
    const/16 p2, 0x0

    iget v8, v2, LYj;->e:I

    const/16 v12, 0xa

    if-ne v8, v12, :cond_d

    if-ne v11, v14, :cond_b

    :cond_d
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    invoke-interface {v4, v3, v8, v15}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget-object v2, v2, LA;->b:Ljava/lang/Object;

    move-object/from16 v16, v2

    check-cast v16, LYc2;

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v19, 0x1

    move/from16 v20, v8

    invoke-interface/range {v16 .. v22}, LYc2;->a(JIIILXc2;)V

    :goto_7
    move v2, v7

    move-wide/from16 v16, v9

    goto/16 :goto_11

    :cond_e
    const/16 p2, 0x0

    if-ne v2, v3, :cond_19

    iget-object v3, v0, LEa0;->p:Lhn2;

    if-eqz v3, :cond_19

    iget-boolean v2, v0, LEa0;->n:Z

    if-nez v2, :cond_f

    iget-object v2, v0, LEa0;->f:Lr50;

    new-instance v3, Lgl;

    invoke-direct {v3, v9, v10}, Lgl;-><init>(J)V

    invoke-interface {v2, v3}, Lr50;->h(LVO1;)V

    iput-boolean v7, v0, LEa0;->n:Z

    :cond_f
    iget-object v2, v0, LEa0;->p:Lhn2;

    invoke-virtual/range {p0 .. p1}, LEa0;->d(Lp50;)Landroidx/media3/common/util/ParsableByteArray;

    move-result-object v3

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v4

    shr-int/lit8 v8, v4, 0x4

    and-int/lit8 v8, v8, 0xf

    and-int/lit8 v4, v4, 0xf

    const/4 v11, 0x7

    if-ne v4, v11, :cond_18

    iput v8, v2, Lhn2;->h:I

    const/4 v4, 0x5

    if-eq v8, v4, :cond_10

    const/4 v4, 0x1

    goto :goto_8

    :cond_10
    const/4 v4, 0x0

    :goto_8
    if-eqz v4, :cond_16

    iget-object v4, v2, Lhn2;->c:Landroidx/media3/common/util/ParsableByteArray;

    iget-object v8, v2, LA;->b:Ljava/lang/Object;

    check-cast v8, LYc2;

    iget-object v11, v2, Lhn2;->d:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v12

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt24()I

    move-result v14

    int-to-long v14, v14

    const-wide/16 v19, 0x3e8

    mul-long v14, v14, v19

    add-long v20, v14, v17

    const/4 v14, 0x1

    const/4 v15, 0x0

    move-wide/from16 v16, v9

    if-nez v12, :cond_12

    iget-boolean v9, v2, Lhn2;->f:Z

    if-nez v9, :cond_12

    new-instance v4, Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v9

    new-array v9, v9, [B

    invoke-direct {v4, v9}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v9

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v10

    invoke-virtual {v3, v9, v15, v10}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-static {v4}, Ldl;->a(Landroidx/media3/common/util/ParsableByteArray;)Ldl;

    move-result-object v3

    iget v4, v3, Ldl;->b:I

    iput v4, v2, Lhn2;->e:I

    new-instance v4, Landroidx/media3/common/Format$Builder;

    invoke-direct {v4}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v9, "video/avc"

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v9, v3, Ldl;->l:Ljava/lang/String;

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v9, v3, Ldl;->c:I

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v9, v3, Ldl;->d:I

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget v9, v3, Ldl;->k:F

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    iget-object v3, v3, Ldl;->a:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v3

    invoke-interface {v8, v3}, LYc2;->c(Landroidx/media3/common/Format;)V

    iput-boolean v14, v2, Lhn2;->f:Z

    :cond_11
    :goto_9
    move v14, v15

    goto :goto_c

    :cond_12
    if-ne v12, v14, :cond_11

    iget-boolean v9, v2, Lhn2;->f:Z

    if-eqz v9, :cond_11

    iget v9, v2, Lhn2;->h:I

    if-ne v9, v14, :cond_13

    move/from16 v22, v14

    goto :goto_a

    :cond_13
    move/from16 v22, v15

    :goto_a
    iget-boolean v9, v2, Lhn2;->g:Z

    if-nez v9, :cond_14

    if-nez v22, :cond_14

    goto :goto_9

    :cond_14
    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v9

    aput-byte v15, v9, v15

    aput-byte v15, v9, v14

    const/4 v10, 0x2

    aput-byte v15, v9, v10

    iget v9, v2, Lhn2;->e:I

    const/4 v10, 0x4

    rsub-int/lit8 v9, v9, 0x4

    move/from16 v23, v15

    :goto_b
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v12

    if-lez v12, :cond_15

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    iget v5, v2, Lhn2;->e:I

    invoke-virtual {v3, v12, v9, v5}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-virtual {v11, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v5

    invoke-virtual {v4, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-interface {v8, v4, v10, v15}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    add-int/lit8 v23, v23, 0x4

    invoke-interface {v8, v3, v5, v15}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    add-int v23, v23, v5

    const/4 v5, 0x2

    goto :goto_b

    :cond_15
    iget-object v3, v2, LA;->b:Ljava/lang/Object;

    move-object/from16 v19, v3

    check-cast v19, LYc2;

    const/16 v24, 0x0

    const/16 v25, 0x0

    invoke-interface/range {v19 .. v25}, LYc2;->a(JIIILXc2;)V

    iput-boolean v14, v2, Lhn2;->g:Z

    :goto_c
    if-eqz v14, :cond_17

    move v2, v7

    goto :goto_d

    :cond_16
    move-wide/from16 v16, v9

    :cond_17
    move/from16 v2, p2

    :goto_d
    move v14, v2

    :goto_e
    move v2, v7

    goto/16 :goto_11

    :cond_18
    new-instance v1, Landroidx/media3/extractor/flv/TagPayloadReader$UnsupportedFormatException;

    const-string v2, "Video format not supported: "

    invoke-static {v4, v2}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Landroidx/media3/extractor/flv/TagPayloadReader$UnsupportedFormatException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_19
    move-wide/from16 v16, v9

    const/16 v3, 0x12

    if-ne v2, v3, :cond_22

    iget-boolean v2, v0, LEa0;->n:Z

    if-nez v2, :cond_22

    invoke-virtual/range {p0 .. p1}, LEa0;->d(Lp50;)Landroidx/media3/common/util/ParsableByteArray;

    move-result-object v2

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    const/4 v4, 0x2

    if-eq v3, v4, :cond_1a

    goto/16 :goto_10

    :cond_1a
    invoke-static {v2}, LpN1;->H0(Landroidx/media3/common/util/ParsableByteArray;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "onMetaData"

    invoke-virtual {v4, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1b

    goto/16 :goto_10

    :cond_1b
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v3

    if-nez v3, :cond_1c

    goto/16 :goto_10

    :cond_1c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    const/16 v4, 0x8

    if-eq v3, v4, :cond_1d

    goto/16 :goto_10

    :cond_1d
    invoke-static {v2}, LpN1;->G0(Landroidx/media3/common/util/ParsableByteArray;)Ljava/util/HashMap;

    move-result-object v2

    const-string v3, "duration"

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    instance-of v4, v3, Ljava/lang/Double;

    const-wide v8, 0x412e848000000000L    # 1000000.0

    if-eqz v4, :cond_1e

    check-cast v3, Ljava/lang/Double;

    invoke-virtual {v3}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v3

    const-wide/16 v10, 0x0

    cmpl-double v5, v3, v10

    if-lez v5, :cond_1e

    mul-double/2addr v3, v8

    double-to-long v3, v3

    iput-wide v3, v13, LpN1;->c:J

    :cond_1e
    const-string v3, "keyframes"

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Ljava/util/Map;

    if-eqz v3, :cond_20

    check-cast v2, Ljava/util/Map;

    const-string v3, "filepositions"

    invoke-interface {v2, v3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "times"

    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    instance-of v4, v3, Ljava/util/List;

    if-eqz v4, :cond_20

    instance-of v4, v2, Ljava/util/List;

    if-eqz v4, :cond_20

    check-cast v3, Ljava/util/List;

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    new-array v5, v4, [J

    iput-object v5, v13, LpN1;->d:[J

    new-array v5, v4, [J

    iput-object v5, v13, LpN1;->e:[J

    const/4 v5, 0x0

    move v10, v5

    :goto_f
    if-ge v10, v4, :cond_20

    invoke-interface {v3, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    invoke-interface {v2, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v12

    instance-of v14, v12, Ljava/lang/Double;

    if-eqz v14, :cond_1f

    instance-of v14, v11, Ljava/lang/Double;

    if-eqz v14, :cond_1f

    iget-object v14, v13, LpN1;->d:[J

    check-cast v12, Ljava/lang/Double;

    invoke-virtual {v12}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v19

    move-wide/from16 v21, v8

    mul-double v8, v19, v21

    double-to-long v8, v8

    aput-wide v8, v14, v10

    iget-object v8, v13, LpN1;->e:[J

    check-cast v11, Ljava/lang/Double;

    invoke-virtual {v11}, Ljava/lang/Double;->longValue()J

    move-result-wide v11

    aput-wide v11, v8, v10

    add-int/lit8 v10, v10, 0x1

    move-wide/from16 v8, v21

    goto :goto_f

    :cond_1f
    new-array v2, v5, [J

    iput-object v2, v13, LpN1;->d:[J

    new-array v2, v5, [J

    iput-object v2, v13, LpN1;->e:[J

    :cond_20
    :goto_10
    iget-wide v2, v13, LpN1;->c:J

    cmp-long v4, v2, v16

    if-eqz v4, :cond_21

    iget-object v4, v0, LEa0;->f:Lr50;

    new-instance v5, LDu0;

    iget-object v8, v13, LpN1;->e:[J

    iget-object v9, v13, LpN1;->d:[J

    invoke-direct {v5, v8, v9, v2, v3}, LDu0;-><init>([J[JJ)V

    invoke-interface {v4, v5}, Lr50;->h(LVO1;)V

    iput-boolean v7, v0, LEa0;->n:Z

    :cond_21
    move/from16 v14, p2

    goto/16 :goto_e

    :cond_22
    iget v2, v0, LEa0;->l:I

    invoke-interface {v1, v2}, Lp50;->i(I)V

    move/from16 v2, p2

    move v14, v2

    :goto_11
    iget-boolean v3, v0, LEa0;->h:Z

    if-nez v3, :cond_24

    if-eqz v14, :cond_24

    iput-boolean v7, v0, LEa0;->h:Z

    iget-wide v3, v13, LpN1;->c:J

    cmp-long v3, v3, v16

    if-nez v3, :cond_23

    iget-wide v3, v0, LEa0;->m:J

    neg-long v11, v3

    goto :goto_12

    :cond_23
    const-wide/16 v11, 0x0

    :goto_12
    iput-wide v11, v0, LEa0;->i:J

    :cond_24
    iput v6, v0, LEa0;->j:I

    const/4 v3, 0x2

    iput v3, v0, LEa0;->g:I

    if-eqz v2, :cond_0

    return p2

    :cond_25
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_26
    const/16 p2, 0x0

    iget-object v2, v0, LEa0;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    const/16 v4, 0xb

    move/from16 v5, p2

    invoke-interface {v1, v3, v5, v4, v7}, Lp50;->c([BIIZ)Z

    move-result v3

    if-nez v3, :cond_27

    goto :goto_13

    :cond_27
    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    iput v3, v0, LEa0;->k:I

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v3

    iput v3, v0, LEa0;->l:I

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v3

    int-to-long v3, v3

    iput-wide v3, v0, LEa0;->m:J

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    shl-int/lit8 v3, v3, 0x18

    int-to-long v3, v3

    iget-wide v7, v0, LEa0;->m:J

    or-long/2addr v3, v7

    const-wide/16 v7, 0x3e8

    mul-long/2addr v3, v7

    iput-wide v3, v0, LEa0;->m:J

    invoke-virtual {v2, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    iput v6, v0, LEa0;->g:I

    goto/16 :goto_0

    :cond_28
    iget v2, v0, LEa0;->j:I

    invoke-interface {v1, v2}, Lp50;->i(I)V

    const/4 v5, 0x0

    iput v5, v0, LEa0;->j:I

    iput v9, v0, LEa0;->g:I

    goto/16 :goto_0

    :cond_29
    const/4 v5, 0x0

    iget-object v2, v0, LEa0;->b:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v8

    invoke-interface {v1, v8, v5, v3, v7}, Lp50;->c([BIIZ)Z

    move-result v8

    if-nez v8, :cond_2a

    :goto_13
    const/4 v1, -0x1

    return v1

    :cond_2a
    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v6

    and-int/lit8 v8, v6, 0x4

    if-eqz v8, :cond_2b

    move v8, v7

    goto :goto_14

    :cond_2b
    move v8, v5

    :goto_14
    and-int/lit8 v6, v6, 0x1

    if-eqz v6, :cond_2c

    move v5, v7

    :cond_2c
    if-eqz v8, :cond_2d

    iget-object v6, v0, LEa0;->o:LYj;

    if-nez v6, :cond_2d

    new-instance v6, LYj;

    iget-object v8, v0, LEa0;->f:Lr50;

    invoke-interface {v8, v4, v7}, Lr50;->n(II)LYc2;

    move-result-object v4

    const/16 v7, 0x8

    invoke-direct {v6, v4, v7}, LA;-><init>(Ljava/lang/Object;I)V

    iput-object v6, v0, LEa0;->o:LYj;

    :cond_2d
    if-eqz v5, :cond_2e

    iget-object v4, v0, LEa0;->p:Lhn2;

    if-nez v4, :cond_2e

    new-instance v4, Lhn2;

    iget-object v5, v0, LEa0;->f:Lr50;

    const/4 v6, 0x2

    invoke-interface {v5, v3, v6}, Lr50;->n(II)LYc2;

    move-result-object v3

    invoke-direct {v4, v3}, Lhn2;-><init>(LYc2;)V

    iput-object v4, v0, LEa0;->p:Lhn2;

    :cond_2e
    iget-object v3, v0, LEa0;->f:Lr50;

    invoke-interface {v3}, Lr50;->k()V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    add-int/lit8 v2, v2, -0x5

    iput v2, v0, LEa0;->j:I

    const/4 v3, 0x2

    iput v3, v0, LEa0;->g:I

    goto/16 :goto_0
.end method

.method public final b(Lp50;)Z
    .locals 4

    iget-object v0, p0, LEa0;->a:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    check-cast p1, LiO;

    const/4 v2, 0x0

    const/4 v3, 0x3

    invoke-virtual {p1, v1, v2, v3, v2}, LiO;->a([BIIZ)Z

    invoke-virtual {v0, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v1

    const v3, 0x464c56

    if-eq v1, v3, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    const/4 v3, 0x2

    invoke-virtual {p1, v1, v2, v3, v2}, LiO;->a([BIIZ)Z

    invoke-virtual {v0, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v1

    and-int/lit16 v1, v1, 0xfa

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    const/4 v3, 0x4

    invoke-virtual {p1, v1, v2, v3, v2}, LiO;->a([BIIZ)Z

    invoke-virtual {v0, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v1

    iput v2, p1, LiO;->f:I

    invoke-virtual {p1, v1, v2}, LiO;->j(IZ)Z

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    invoke-virtual {p1, v1, v2, v3, v2}, LiO;->a([BIIZ)Z

    invoke-virtual {v0, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    :goto_0
    return v2
.end method

.method public final c(JJ)V
    .locals 0

    const-wide/16 p3, 0x0

    cmp-long p1, p1, p3

    const/4 p2, 0x0

    if-nez p1, :cond_0

    const/4 p1, 0x1

    iput p1, p0, LEa0;->g:I

    iput-boolean p2, p0, LEa0;->h:Z

    goto :goto_0

    :cond_0
    const/4 p1, 0x3

    iput p1, p0, LEa0;->g:I

    :goto_0
    iput p2, p0, LEa0;->j:I

    return-void
.end method

.method public final d(Lp50;)Landroidx/media3/common/util/ParsableByteArray;
    .locals 4

    iget v0, p0, LEa0;->l:I

    iget-object v1, p0, LEa0;->d:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->capacity()I

    move-result v2

    const/4 v3, 0x0

    if-le v0, v2, :cond_0

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->capacity()I

    move-result v0

    mul-int/lit8 v0, v0, 0x2

    iget v2, p0, LEa0;->l:I

    invoke-static {v0, v2}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-array v0, v0, [B

    invoke-virtual {v1, v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :goto_0
    iget v0, p0, LEa0;->l:I

    invoke-virtual {v1, v0}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    iget v2, p0, LEa0;->l:I

    invoke-interface {p1, v0, v3, v2}, Lp50;->readFully([BII)V

    return-object v1
.end method

.method public final l(Lr50;)V
    .locals 0

    iput-object p1, p0, LEa0;->f:Lr50;

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
