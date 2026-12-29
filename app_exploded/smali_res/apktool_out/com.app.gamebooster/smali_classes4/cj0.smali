.class public final Lcj0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# static fields
.field public static final l:[F


# instance fields
.field public final a:LLk2;

.field public final b:Landroidx/media3/common/util/ParsableByteArray;

.field public final c:[Z

.field public final d:Laj0;

.field public final e:LCO0;

.field public f:Lbj0;

.field public g:J

.field public h:Ljava/lang/String;

.field public i:LYc2;

.field public j:Z

.field public k:J


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x7

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    sput-object v0, Lcj0;->l:[F

    return-void

    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f8ba2e9
        0x3f68ba2f
        0x3fba2e8c
        0x3f9b26ca
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public constructor <init>(LLk2;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcj0;->a:LLk2;

    const/4 p1, 0x4

    new-array p1, p1, [Z

    iput-object p1, p0, Lcj0;->c:[Z

    new-instance p1, Laj0;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x80

    new-array v0, v0, [B

    iput-object v0, p1, Laj0;->e:Ljava/lang/Object;

    iput-object p1, p0, Lcj0;->d:Laj0;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lcj0;->k:J

    new-instance p1, LCO0;

    const/16 v0, 0xb2

    invoke-direct {p1, v0}, LCO0;-><init>(I)V

    iput-object p1, p0, Lcj0;->e:LCO0;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, Lcj0;->b:Landroidx/media3/common/util/ParsableByteArray;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 18

    move-object/from16 v0, p0

    iget-object v1, v0, Lcj0;->f:Lbj0;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lcj0;->i:LYc2;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    iget-wide v4, v0, Lcj0;->g:J

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v6

    int-to-long v6, v6

    add-long/2addr v4, v6

    iput-wide v4, v0, Lcj0;->g:J

    iget-object v4, v0, Lcj0;->i:LYc2;

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v5

    const/4 v6, 0x0

    move-object/from16 v7, p1

    invoke-interface {v4, v7, v5, v6}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    :goto_0
    iget-object v4, v0, Lcj0;->c:[Z

    invoke-static {v3, v1, v2, v4}, Lfk0;->H([BII[Z)I

    move-result v4

    iget-object v5, v0, Lcj0;->d:Laj0;

    iget-object v8, v0, Lcj0;->e:LCO0;

    if-ne v4, v2, :cond_2

    iget-boolean v4, v0, Lcj0;->j:Z

    if-nez v4, :cond_0

    invoke-virtual {v5, v1, v3, v2}, Laj0;->b(I[BI)V

    :cond_0
    iget-object v4, v0, Lcj0;->f:Lbj0;

    invoke-virtual {v4, v1, v3, v2}, Lbj0;->a(I[BI)V

    if-eqz v8, :cond_1

    invoke-virtual {v8, v1, v3, v2}, LCO0;->a(I[BI)V

    :cond_1
    return-void

    :cond_2
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v9

    add-int/lit8 v10, v4, 0x3

    aget-byte v9, v9, v10

    and-int/lit16 v11, v9, 0xff

    sub-int v12, v4, v1

    iget-boolean v13, v0, Lcj0;->j:Z

    if-nez v13, :cond_19

    if-lez v12, :cond_3

    invoke-virtual {v5, v1, v3, v4}, Laj0;->b(I[BI)V

    :cond_3
    if-gez v12, :cond_4

    neg-int v13, v12

    goto :goto_1

    :cond_4
    move v13, v6

    :goto_1
    iget v6, v5, Laj0;->a:I

    if-eqz v6, :cond_17

    const-string v14, "H263Reader"

    const-string v15, "Unexpected start code value"

    move/from16 v16, v2

    const/4 v2, 0x1

    if-eq v6, v2, :cond_15

    const/4 v2, 0x2

    if-eq v6, v2, :cond_13

    const/4 v2, 0x4

    const/4 v7, 0x3

    if-eq v6, v7, :cond_11

    if-ne v6, v2, :cond_10

    const/16 v6, 0xb3

    if-eq v11, v6, :cond_6

    const/16 v6, 0xb5

    if-ne v11, v6, :cond_5

    goto :goto_2

    :cond_5
    const/4 v6, 0x0

    goto/16 :goto_7

    :cond_6
    :goto_2
    iget v6, v5, Laj0;->c:I

    sub-int/2addr v6, v13

    iput v6, v5, Laj0;->c:I

    const/4 v6, 0x0

    iput-boolean v6, v5, Laj0;->b:Z

    iget-object v6, v0, Lcj0;->i:LYc2;

    iget v7, v5, Laj0;->d:I

    iget-object v9, v0, Lcj0;->h:Ljava/lang/String;

    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/String;

    iget-object v13, v5, Laj0;->e:Ljava/lang/Object;

    check-cast v13, [B

    iget v5, v5, Laj0;->c:I

    invoke-static {v13, v5}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v5

    new-instance v13, Landroidx/media3/common/util/ParsableBitArray;

    invoke-direct {v13, v5}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    invoke-virtual {v13, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBytes(I)V

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBytes(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    const/16 v7, 0x8

    invoke-virtual {v13, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v15

    if-eqz v15, :cond_7

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v15, 0x3

    invoke-virtual {v13, v15}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_7
    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    const-string v15, "Invalid aspect ratio"

    move-object/from16 v17, v5

    const/16 v5, 0xf

    if-ne v2, v5, :cond_9

    invoke-virtual {v13, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    invoke-virtual {v13, v7}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v7

    if-nez v7, :cond_8

    invoke-static {v14, v15}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    :cond_8
    int-to-float v2, v2

    int-to-float v7, v7

    div-float v15, v2, v7

    goto :goto_4

    :cond_9
    const/4 v7, 0x7

    if-ge v2, v7, :cond_a

    sget-object v7, Lcj0;->l:[F

    aget v15, v7, v2

    goto :goto_4

    :cond_a
    invoke-static {v14, v15}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :goto_3
    const/high16 v15, 0x3f800000    # 1.0f

    :goto_4
    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v2

    if-eqz v2, :cond_b

    const/4 v2, 0x2

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v2, 0x1

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v2

    if-eqz v2, :cond_b

    invoke-virtual {v13, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    invoke-virtual {v13, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    invoke-virtual {v13, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    const/4 v7, 0x3

    invoke-virtual {v13, v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v2, 0xb

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    invoke-virtual {v13, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    :cond_b
    const/4 v2, 0x2

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    if-eqz v2, :cond_c

    const-string v2, "Unhandled video object layer shape"

    invoke-static {v14, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_c
    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    const/16 v2, 0x10

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v5

    if-eqz v5, :cond_f

    if-nez v2, :cond_d

    const-string v2, "Invalid vop_increment_time_resolution"

    invoke-static {v14, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_6

    :cond_d
    add-int/lit8 v2, v2, -0x1

    const/4 v5, 0x0

    :goto_5
    if-lez v2, :cond_e

    add-int/lit8 v5, v5, 0x1

    shr-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_e
    invoke-virtual {v13, v5}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_f
    :goto_6
    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    const/16 v2, 0xd

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v5

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    invoke-virtual {v13, v2}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v2

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    new-instance v7, Landroidx/media3/common/Format$Builder;

    invoke-direct {v7}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v7, v9}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v7

    const-string v9, "video/mp4v-es"

    invoke-virtual {v7, v9}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v7

    invoke-virtual {v7, v5}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v2}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2, v15}, Landroidx/media3/common/Format$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-static/range {v17 .. v17}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v5

    invoke-virtual {v2, v5}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    invoke-interface {v6, v2}, LYc2;->c(Landroidx/media3/common/Format;)V

    const/4 v2, 0x1

    iput-boolean v2, v0, Lcj0;->j:Z

    goto :goto_8

    :cond_10
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_11
    and-int/lit16 v6, v9, 0xf0

    const/16 v7, 0x20

    if-eq v6, v7, :cond_12

    invoke-static {v14, v15}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v6, 0x0

    iput-boolean v6, v5, Laj0;->b:Z

    iput v6, v5, Laj0;->c:I

    iput v6, v5, Laj0;->a:I

    goto :goto_7

    :cond_12
    const/4 v6, 0x0

    iget v7, v5, Laj0;->c:I

    iput v7, v5, Laj0;->d:I

    iput v2, v5, Laj0;->a:I

    goto :goto_7

    :cond_13
    const/4 v6, 0x0

    const/16 v2, 0x1f

    if-le v11, v2, :cond_14

    invoke-static {v14, v15}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    iput-boolean v6, v5, Laj0;->b:Z

    iput v6, v5, Laj0;->c:I

    iput v6, v5, Laj0;->a:I

    goto :goto_7

    :cond_14
    const/4 v7, 0x3

    iput v7, v5, Laj0;->a:I

    goto :goto_7

    :cond_15
    const/16 v2, 0xb5

    const/4 v6, 0x0

    if-eq v11, v2, :cond_16

    invoke-static {v14, v15}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    iput-boolean v6, v5, Laj0;->b:Z

    iput v6, v5, Laj0;->c:I

    iput v6, v5, Laj0;->a:I

    goto :goto_7

    :cond_16
    const/4 v2, 0x2

    iput v2, v5, Laj0;->a:I

    goto :goto_7

    :cond_17
    move/from16 v16, v2

    const/4 v6, 0x0

    const/16 v2, 0xb0

    if-ne v11, v2, :cond_18

    const/4 v2, 0x1

    iput v2, v5, Laj0;->a:I

    iput-boolean v2, v5, Laj0;->b:Z

    :cond_18
    :goto_7
    sget-object v2, Laj0;->f:[B

    const/4 v7, 0x3

    invoke-virtual {v5, v6, v2, v7}, Laj0;->b(I[BI)V

    goto :goto_8

    :cond_19
    move/from16 v16, v2

    :goto_8
    iget-object v2, v0, Lcj0;->f:Lbj0;

    invoke-virtual {v2, v1, v3, v4}, Lbj0;->a(I[BI)V

    if-eqz v8, :cond_1c

    if-lez v12, :cond_1a

    invoke-virtual {v8, v1, v3, v4}, LCO0;->a(I[BI)V

    const/4 v1, 0x0

    goto :goto_9

    :cond_1a
    neg-int v1, v12

    :goto_9
    invoke-virtual {v8, v1}, LCO0;->e(I)Z

    move-result v1

    if-eqz v1, :cond_1b

    iget-object v1, v8, LCO0;->f:Ljava/lang/Object;

    check-cast v1, [B

    iget v2, v8, LCO0;->e:I

    invoke-static {v2, v1}, Lfk0;->u0(I[B)I

    move-result v1

    iget-object v2, v0, Lcj0;->b:Landroidx/media3/common/util/ParsableByteArray;

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v6, v8, LCO0;->f:Ljava/lang/Object;

    check-cast v6, [B

    invoke-virtual {v5, v6, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    iget-object v1, v0, Lcj0;->a:LLk2;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LLk2;

    iget-wide v5, v0, Lcj0;->k:J

    invoke-virtual {v1, v5, v6, v2}, LLk2;->a(JLandroidx/media3/common/util/ParsableByteArray;)V

    :cond_1b
    const/16 v1, 0xb2

    if-ne v11, v1, :cond_1c

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    add-int/lit8 v2, v4, 0x2

    aget-byte v1, v1, v2

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1d

    invoke-virtual {v8, v11}, LCO0;->g(I)V

    goto :goto_a

    :cond_1c
    const/4 v2, 0x1

    :cond_1d
    :goto_a
    sub-int v1, v16, v4

    iget-wide v4, v0, Lcj0;->g:J

    int-to-long v6, v1

    sub-long/2addr v4, v6

    iget-object v6, v0, Lcj0;->f:Lbj0;

    iget-boolean v7, v0, Lcj0;->j:Z

    invoke-virtual {v6, v1, v4, v5, v7}, Lbj0;->b(IJZ)V

    iget-object v1, v0, Lcj0;->f:Lbj0;

    iget-wide v4, v0, Lcj0;->k:J

    iput v11, v1, Lbj0;->e:I

    const/4 v6, 0x0

    iput-boolean v6, v1, Lbj0;->d:Z

    const/16 v6, 0xb6

    if-eq v11, v6, :cond_1f

    const/16 v7, 0xb3

    if-ne v11, v7, :cond_1e

    goto :goto_b

    :cond_1e
    const/4 v7, 0x0

    goto :goto_c

    :cond_1f
    :goto_b
    move v7, v2

    :goto_c
    iput-boolean v7, v1, Lbj0;->b:Z

    if-ne v11, v6, :cond_20

    move v15, v2

    goto :goto_d

    :cond_20
    const/4 v15, 0x0

    :goto_d
    iput-boolean v15, v1, Lbj0;->c:Z

    const/4 v6, 0x0

    iput v6, v1, Lbj0;->f:I

    iput-wide v4, v1, Lbj0;->h:J

    move-object/from16 v7, p1

    move v1, v10

    move/from16 v2, v16

    goto/16 :goto_0
.end method

.method public final c()V
    .locals 2

    iget-object v0, p0, Lcj0;->c:[Z

    invoke-static {v0}, Lfk0;->k([Z)V

    iget-object v0, p0, Lcj0;->d:Laj0;

    const/4 v1, 0x0

    iput-boolean v1, v0, Laj0;->b:Z

    iput v1, v0, Laj0;->c:I

    iput v1, v0, Laj0;->a:I

    iget-object v0, p0, Lcj0;->f:Lbj0;

    if-eqz v0, :cond_0

    iput-boolean v1, v0, Lbj0;->b:Z

    iput-boolean v1, v0, Lbj0;->c:Z

    iput-boolean v1, v0, Lbj0;->d:Z

    const/4 v1, -0x1

    iput v1, v0, Lbj0;->e:I

    :cond_0
    iget-object v0, p0, Lcj0;->e:LCO0;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LCO0;->f()V

    :cond_1
    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lcj0;->g:J

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lcj0;->k:J

    return-void
.end method

.method public final d(Z)V
    .locals 4

    iget-object v0, p0, Lcj0;->f:Lbj0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcj0;->f:Lbj0;

    iget-wide v0, p0, Lcj0;->g:J

    iget-boolean v2, p0, Lcj0;->j:Z

    const/4 v3, 0x0

    invoke-virtual {p1, v3, v0, v1, v2}, Lbj0;->b(IJZ)V

    iget-object p1, p0, Lcj0;->f:Lbj0;

    iput-boolean v3, p1, Lbj0;->b:Z

    iput-boolean v3, p1, Lbj0;->c:Z

    iput-boolean v3, p1, Lbj0;->d:Z

    const/4 v0, -0x1

    iput v0, p1, Lbj0;->e:I

    :cond_0
    return-void
.end method

.method public final e(Lr50;LUL;)V
    .locals 2

    invoke-virtual {p2}, LUL;->b()V

    invoke-virtual {p2}, LUL;->c()V

    iget-object v0, p2, LUL;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lcj0;->h:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget v0, p2, LUL;->c:I

    const/4 v1, 0x2

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object v0

    iput-object v0, p0, Lcj0;->i:LYc2;

    new-instance v1, Lbj0;

    invoke-direct {v1, v0}, Lbj0;-><init>(LYc2;)V

    iput-object v1, p0, Lcj0;->f:Lbj0;

    iget-object v0, p0, Lcj0;->a:LLk2;

    invoke-virtual {v0, p1, p2}, LLk2;->b(Lr50;LUL;)V

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, Lcj0;->k:J

    return-void
.end method
