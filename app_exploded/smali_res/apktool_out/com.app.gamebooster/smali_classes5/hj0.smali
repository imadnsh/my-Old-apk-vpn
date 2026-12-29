.class public final Lhj0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# instance fields
.field public final a:LeP1;

.field public b:Ljava/lang/String;

.field public c:LYc2;

.field public d:Lgj0;

.field public e:Z

.field public final f:[Z

.field public final g:LCO0;

.field public final h:LCO0;

.field public final i:LCO0;

.field public final j:LCO0;

.field public final k:LCO0;

.field public l:J

.field public m:J

.field public final n:Landroidx/media3/common/util/ParsableByteArray;


# direct methods
.method public constructor <init>(LeP1;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhj0;->a:LeP1;

    const/4 p1, 0x3

    new-array p1, p1, [Z

    iput-object p1, p0, Lhj0;->f:[Z

    new-instance p1, LCO0;

    const/16 v0, 0x20

    invoke-direct {p1, v0}, LCO0;-><init>(I)V

    iput-object p1, p0, Lhj0;->g:LCO0;

    new-instance p1, LCO0;

    const/16 v0, 0x21

    invoke-direct {p1, v0}, LCO0;-><init>(I)V

    iput-object p1, p0, Lhj0;->h:LCO0;

    new-instance p1, LCO0;

    const/16 v0, 0x22

    invoke-direct {p1, v0}, LCO0;-><init>(I)V

    iput-object p1, p0, Lhj0;->i:LCO0;

    new-instance p1, LCO0;

    const/16 v0, 0x27

    invoke-direct {p1, v0}, LCO0;-><init>(I)V

    iput-object p1, p0, Lhj0;->j:LCO0;

    new-instance p1, LCO0;

    const/16 v0, 0x28

    invoke-direct {p1, v0}, LCO0;-><init>(I)V

    iput-object p1, p0, Lhj0;->k:LCO0;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lhj0;->m:J

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, Lhj0;->n:Landroidx/media3/common/util/ParsableByteArray;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 29

    move-object/from16 v0, p0

    iget-object v1, v0, Lhj0;->c:LYc2;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lhj0;->d:Lgj0;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v1

    if-lez v1, :cond_17

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    iget-wide v4, v0, Lhj0;->l:J

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v6

    int-to-long v6, v6

    add-long/2addr v4, v6

    iput-wide v4, v0, Lhj0;->l:J

    iget-object v4, v0, Lhj0;->c:LYc2;

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v5

    const/4 v6, 0x0

    move-object/from16 v7, p1

    invoke-interface {v4, v7, v5, v6}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    :goto_0
    if-ge v1, v2, :cond_0

    iget-object v4, v0, Lhj0;->f:[Z

    invoke-static {v3, v1, v2, v4}, Lfk0;->H([BII[Z)I

    move-result v4

    if-ne v4, v2, :cond_1

    invoke-virtual {v0, v1, v3, v2}, Lhj0;->b(I[BI)V

    return-void

    :cond_1
    add-int/lit8 v5, v4, 0x3

    aget-byte v8, v3, v5

    and-int/lit8 v8, v8, 0x7e

    const/4 v9, 0x1

    shr-int/2addr v8, v9

    sub-int v10, v4, v1

    if-lez v10, :cond_2

    invoke-virtual {v0, v1, v3, v4}, Lhj0;->b(I[BI)V

    :cond_2
    sub-int v1, v2, v4

    iget-wide v11, v0, Lhj0;->l:J

    int-to-long v13, v1

    sub-long/2addr v11, v13

    if-gez v10, :cond_3

    neg-int v4, v10

    goto :goto_1

    :cond_3
    move v4, v6

    :goto_1
    iget-wide v13, v0, Lhj0;->m:J

    iget-object v10, v0, Lhj0;->a:LeP1;

    iget-object v10, v10, LeP1;->b:[LYc2;

    iget-object v15, v0, Lhj0;->d:Lgj0;

    iget-boolean v9, v0, Lhj0;->e:Z

    iget-boolean v6, v15, Lgj0;->j:Z

    if-eqz v6, :cond_5

    iget-boolean v6, v15, Lgj0;->g:Z

    if-eqz v6, :cond_5

    iget-boolean v6, v15, Lgj0;->c:Z

    iput-boolean v6, v15, Lgj0;->m:Z

    const/4 v6, 0x0

    iput-boolean v6, v15, Lgj0;->j:Z

    :cond_4
    move v6, v2

    move-object v9, v3

    goto :goto_3

    :cond_5
    iget-boolean v6, v15, Lgj0;->h:Z

    if-nez v6, :cond_6

    iget-boolean v6, v15, Lgj0;->g:Z

    if-eqz v6, :cond_4

    :cond_6
    if-eqz v9, :cond_7

    iget-boolean v6, v15, Lgj0;->i:Z

    if-eqz v6, :cond_7

    move v6, v2

    move-object v9, v3

    iget-wide v2, v15, Lgj0;->b:J

    sub-long v2, v11, v2

    long-to-int v2, v2

    add-int/2addr v2, v1

    invoke-virtual {v15, v2}, Lgj0;->a(I)V

    goto :goto_2

    :cond_7
    move v6, v2

    move-object v9, v3

    :goto_2
    iget-wide v2, v15, Lgj0;->b:J

    iput-wide v2, v15, Lgj0;->k:J

    iget-wide v2, v15, Lgj0;->e:J

    iput-wide v2, v15, Lgj0;->l:J

    iget-boolean v2, v15, Lgj0;->c:Z

    iput-boolean v2, v15, Lgj0;->m:Z

    const/4 v2, 0x1

    iput-boolean v2, v15, Lgj0;->i:Z

    :goto_3
    iget-boolean v2, v0, Lhj0;->e:Z

    iget-object v3, v0, Lhj0;->g:LCO0;

    iget-object v15, v0, Lhj0;->h:LCO0;

    move/from16 v16, v2

    iget-object v2, v0, Lhj0;->i:LCO0;

    if-nez v16, :cond_9

    invoke-virtual {v3, v4}, LCO0;->e(I)Z

    invoke-virtual {v15, v4}, LCO0;->e(I)Z

    invoke-virtual {v2, v4}, LCO0;->e(I)Z

    move/from16 v16, v5

    iget-boolean v5, v3, LCO0;->d:Z

    if-eqz v5, :cond_8

    iget-boolean v5, v15, LCO0;->d:Z

    if-eqz v5, :cond_8

    iget-boolean v5, v2, LCO0;->d:Z

    if-eqz v5, :cond_8

    iget-object v5, v0, Lhj0;->c:LYc2;

    move/from16 v17, v6

    iget-object v6, v0, Lhj0;->b:Ljava/lang/String;

    iget v7, v3, LCO0;->e:I

    move-object/from16 v18, v9

    iget v9, v15, LCO0;->e:I

    add-int/2addr v9, v7

    move/from16 v19, v9

    iget v9, v2, LCO0;->e:I

    add-int v9, v19, v9

    new-array v9, v9, [B

    move/from16 v19, v1

    iget-object v1, v3, LCO0;->f:Ljava/lang/Object;

    check-cast v1, [B

    move/from16 v20, v8

    const/4 v8, 0x0

    invoke-static {v1, v8, v9, v8, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, v15, LCO0;->f:Ljava/lang/Object;

    check-cast v1, [B

    iget v7, v3, LCO0;->e:I

    move-wide/from16 v21, v11

    iget v11, v15, LCO0;->e:I

    invoke-static {v1, v8, v9, v7, v11}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, v2, LCO0;->f:Ljava/lang/Object;

    check-cast v1, [B

    iget v7, v3, LCO0;->e:I

    iget v11, v15, LCO0;->e:I

    add-int/2addr v7, v11

    iget v11, v2, LCO0;->e:I

    invoke-static {v1, v8, v9, v7, v11}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget-object v1, v15, LCO0;->f:Ljava/lang/Object;

    check-cast v1, [B

    iget v7, v15, LCO0;->e:I

    const/4 v8, 0x3

    invoke-static {v8, v1, v7}, Lfk0;->d0(I[BI)Ll41;

    move-result-object v1

    iget v7, v1, Ll41;->a:I

    iget-boolean v8, v1, Ll41;->b:Z

    iget v11, v1, Ll41;->c:I

    iget v12, v1, Ll41;->d:I

    move/from16 v23, v7

    iget-object v7, v1, Ll41;->g:[I

    move-object/from16 v27, v7

    iget v7, v1, Ll41;->h:I

    move/from16 v28, v7

    move/from16 v24, v8

    move/from16 v25, v11

    move/from16 v26, v12

    invoke-static/range {v23 .. v28}, Landroidx/media3/common/util/CodecSpecificDataUtil;->buildHevcCodecString(IZII[II)Ljava/lang/String;

    move-result-object v7

    new-instance v8, Landroidx/media3/common/Format$Builder;

    invoke-direct {v8}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v8, v6}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    const-string v8, "video/hevc"

    invoke-virtual {v6, v8}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    invoke-virtual {v6, v7}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    iget v7, v1, Ll41;->i:I

    invoke-virtual {v6, v7}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    iget v7, v1, Ll41;->j:I

    invoke-virtual {v6, v7}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    new-instance v7, Landroidx/media3/common/ColorInfo$Builder;

    invoke-direct {v7}, Landroidx/media3/common/ColorInfo$Builder;-><init>()V

    iget v8, v1, Ll41;->m:I

    invoke-virtual {v7, v8}, Landroidx/media3/common/ColorInfo$Builder;->setColorSpace(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v7

    iget v8, v1, Ll41;->n:I

    invoke-virtual {v7, v8}, Landroidx/media3/common/ColorInfo$Builder;->setColorRange(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v7

    iget v8, v1, Ll41;->o:I

    invoke-virtual {v7, v8}, Landroidx/media3/common/ColorInfo$Builder;->setColorTransfer(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v7

    iget v8, v1, Ll41;->e:I

    add-int/lit8 v8, v8, 0x8

    invoke-virtual {v7, v8}, Landroidx/media3/common/ColorInfo$Builder;->setLumaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v7

    iget v8, v1, Ll41;->f:I

    add-int/lit8 v8, v8, 0x8

    invoke-virtual {v7, v8}, Landroidx/media3/common/ColorInfo$Builder;->setChromaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v7

    invoke-virtual {v7}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v7

    invoke-virtual {v6, v7}, Landroidx/media3/common/Format$Builder;->setColorInfo(Landroidx/media3/common/ColorInfo;)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    iget v7, v1, Ll41;->k:F

    invoke-virtual {v6, v7}, Landroidx/media3/common/Format$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    iget v1, v1, Ll41;->l:I

    invoke-virtual {v6, v1}, Landroidx/media3/common/Format$Builder;->setMaxNumReorderSamples(I)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-static {v9}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v6

    invoke-virtual {v1, v6}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v1

    invoke-interface {v5, v1}, LYc2;->c(Landroidx/media3/common/Format;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, Lhj0;->e:Z

    goto :goto_5

    :cond_8
    move/from16 v19, v1

    :goto_4
    move/from16 v17, v6

    move/from16 v20, v8

    move-object/from16 v18, v9

    move-wide/from16 v21, v11

    goto :goto_5

    :cond_9
    move/from16 v19, v1

    move/from16 v16, v5

    goto :goto_4

    :goto_5
    iget-object v1, v0, Lhj0;->j:LCO0;

    invoke-virtual {v1, v4}, LCO0;->e(I)Z

    move-result v5

    const/4 v6, 0x5

    iget-object v7, v0, Lhj0;->n:Landroidx/media3/common/util/ParsableByteArray;

    if-eqz v5, :cond_a

    iget-object v5, v1, LCO0;->f:Ljava/lang/Object;

    check-cast v5, [B

    iget v8, v1, LCO0;->e:I

    invoke-static {v8, v5}, Lfk0;->u0(I[B)I

    move-result v5

    iget-object v8, v1, LCO0;->f:Ljava/lang/Object;

    check-cast v8, [B

    invoke-virtual {v7, v8, v5}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    invoke-virtual {v7, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {v13, v14, v7, v10}, Lpe0;->h(JLandroidx/media3/common/util/ParsableByteArray;[LYc2;)V

    :cond_a
    iget-object v5, v0, Lhj0;->k:LCO0;

    invoke-virtual {v5, v4}, LCO0;->e(I)Z

    move-result v4

    if-eqz v4, :cond_b

    iget-object v4, v5, LCO0;->f:Ljava/lang/Object;

    check-cast v4, [B

    iget v8, v5, LCO0;->e:I

    invoke-static {v8, v4}, Lfk0;->u0(I[B)I

    move-result v4

    iget-object v8, v5, LCO0;->f:Ljava/lang/Object;

    check-cast v8, [B

    invoke-virtual {v7, v8, v4}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    invoke-virtual {v7, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {v13, v14, v7, v10}, Lpe0;->h(JLandroidx/media3/common/util/ParsableByteArray;[LYc2;)V

    :cond_b
    iget-wide v6, v0, Lhj0;->m:J

    iget-object v4, v0, Lhj0;->d:Lgj0;

    iget-boolean v8, v0, Lhj0;->e:Z

    const/4 v9, 0x0

    iput-boolean v9, v4, Lgj0;->g:Z

    iput-boolean v9, v4, Lgj0;->h:Z

    iput-wide v6, v4, Lgj0;->e:J

    iput v9, v4, Lgj0;->d:I

    move-wide/from16 v11, v21

    iput-wide v11, v4, Lgj0;->b:J

    const/16 v6, 0x20

    move/from16 v7, v20

    if-lt v7, v6, :cond_c

    const/16 v9, 0x28

    if-ne v7, v9, :cond_d

    :cond_c
    const/4 v8, 0x0

    goto :goto_7

    :cond_d
    iget-boolean v9, v4, Lgj0;->i:Z

    if-eqz v9, :cond_f

    iget-boolean v9, v4, Lgj0;->j:Z

    if-nez v9, :cond_f

    if-eqz v8, :cond_e

    move/from16 v8, v19

    invoke-virtual {v4, v8}, Lgj0;->a(I)V

    :cond_e
    const/4 v8, 0x0

    iput-boolean v8, v4, Lgj0;->i:Z

    goto :goto_6

    :cond_f
    const/4 v8, 0x0

    :goto_6
    if-gt v6, v7, :cond_10

    const/16 v6, 0x23

    if-le v7, v6, :cond_11

    :cond_10
    const/16 v6, 0x27

    if-ne v7, v6, :cond_12

    :cond_11
    iget-boolean v6, v4, Lgj0;->j:Z

    const/4 v9, 0x1

    xor-int/2addr v6, v9

    iput-boolean v6, v4, Lgj0;->h:Z

    iput-boolean v9, v4, Lgj0;->j:Z

    goto :goto_8

    :cond_12
    :goto_7
    const/4 v9, 0x1

    :goto_8
    const/16 v6, 0x10

    if-lt v7, v6, :cond_13

    const/16 v6, 0x15

    if-gt v7, v6, :cond_13

    move v6, v9

    goto :goto_9

    :cond_13
    move v6, v8

    :goto_9
    iput-boolean v6, v4, Lgj0;->c:Z

    if-nez v6, :cond_15

    const/16 v6, 0x9

    if-gt v7, v6, :cond_14

    goto :goto_a

    :cond_14
    move v9, v8

    :cond_15
    :goto_a
    iput-boolean v9, v4, Lgj0;->f:Z

    iget-boolean v4, v0, Lhj0;->e:Z

    if-nez v4, :cond_16

    invoke-virtual {v3, v7}, LCO0;->g(I)V

    invoke-virtual {v15, v7}, LCO0;->g(I)V

    invoke-virtual {v2, v7}, LCO0;->g(I)V

    :cond_16
    invoke-virtual {v1, v7}, LCO0;->g(I)V

    invoke-virtual {v5, v7}, LCO0;->g(I)V

    move-object/from16 v7, p1

    move v6, v8

    move/from16 v1, v16

    move/from16 v2, v17

    move-object/from16 v3, v18

    goto/16 :goto_0

    :cond_17
    return-void
.end method

.method public final b(I[BI)V
    .locals 3

    iget-object v0, p0, Lhj0;->d:Lgj0;

    iget-boolean v1, v0, Lgj0;->f:Z

    if-eqz v1, :cond_2

    add-int/lit8 v1, p1, 0x2

    iget v2, v0, Lgj0;->d:I

    sub-int/2addr v1, v2

    if-ge v1, p3, :cond_1

    aget-byte v1, p2, v1

    and-int/lit16 v1, v1, 0x80

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    iput-boolean v1, v0, Lgj0;->g:Z

    iput-boolean v2, v0, Lgj0;->f:Z

    goto :goto_1

    :cond_1
    sub-int v1, p3, p1

    add-int/2addr v1, v2

    iput v1, v0, Lgj0;->d:I

    :cond_2
    :goto_1
    iget-boolean v0, p0, Lhj0;->e:Z

    if-nez v0, :cond_3

    iget-object v0, p0, Lhj0;->g:LCO0;

    invoke-virtual {v0, p1, p2, p3}, LCO0;->a(I[BI)V

    iget-object v0, p0, Lhj0;->h:LCO0;

    invoke-virtual {v0, p1, p2, p3}, LCO0;->a(I[BI)V

    iget-object v0, p0, Lhj0;->i:LCO0;

    invoke-virtual {v0, p1, p2, p3}, LCO0;->a(I[BI)V

    :cond_3
    iget-object v0, p0, Lhj0;->j:LCO0;

    invoke-virtual {v0, p1, p2, p3}, LCO0;->a(I[BI)V

    iget-object v0, p0, Lhj0;->k:LCO0;

    invoke-virtual {v0, p1, p2, p3}, LCO0;->a(I[BI)V

    return-void
.end method

.method public final c()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lhj0;->l:J

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lhj0;->m:J

    iget-object v0, p0, Lhj0;->f:[Z

    invoke-static {v0}, Lfk0;->k([Z)V

    iget-object v0, p0, Lhj0;->g:LCO0;

    invoke-virtual {v0}, LCO0;->f()V

    iget-object v0, p0, Lhj0;->h:LCO0;

    invoke-virtual {v0}, LCO0;->f()V

    iget-object v0, p0, Lhj0;->i:LCO0;

    invoke-virtual {v0}, LCO0;->f()V

    iget-object v0, p0, Lhj0;->j:LCO0;

    invoke-virtual {v0}, LCO0;->f()V

    iget-object v0, p0, Lhj0;->k:LCO0;

    invoke-virtual {v0}, LCO0;->f()V

    iget-object v0, p0, Lhj0;->d:Lgj0;

    if-eqz v0, :cond_0

    const/4 v1, 0x0

    iput-boolean v1, v0, Lgj0;->f:Z

    iput-boolean v1, v0, Lgj0;->g:Z

    iput-boolean v1, v0, Lgj0;->h:Z

    iput-boolean v1, v0, Lgj0;->i:Z

    iput-boolean v1, v0, Lgj0;->j:Z

    :cond_0
    return-void
.end method

.method public final d(Z)V
    .locals 4

    iget-object v0, p0, Lhj0;->c:LYc2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lhj0;->d:Lgj0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_0

    iget-object p1, p0, Lhj0;->d:Lgj0;

    iget-wide v0, p0, Lhj0;->l:J

    iget-boolean v2, p1, Lgj0;->c:Z

    iput-boolean v2, p1, Lgj0;->m:Z

    iget-wide v2, p1, Lgj0;->b:J

    sub-long v2, v0, v2

    long-to-int v2, v2

    invoke-virtual {p1, v2}, Lgj0;->a(I)V

    iget-wide v2, p1, Lgj0;->b:J

    iput-wide v2, p1, Lgj0;->k:J

    iput-wide v0, p1, Lgj0;->b:J

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lgj0;->a(I)V

    iput-boolean v0, p1, Lgj0;->i:Z

    :cond_0
    return-void
.end method

.method public final e(Lr50;LUL;)V
    .locals 2

    invoke-virtual {p2}, LUL;->b()V

    invoke-virtual {p2}, LUL;->c()V

    iget-object v0, p2, LUL;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lhj0;->b:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget v0, p2, LUL;->c:I

    const/4 v1, 0x2

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object v0

    iput-object v0, p0, Lhj0;->c:LYc2;

    new-instance v1, Lgj0;

    invoke-direct {v1, v0}, Lgj0;-><init>(LYc2;)V

    iput-object v1, p0, Lhj0;->d:Lgj0;

    iget-object v0, p0, Lhj0;->a:LeP1;

    invoke-virtual {v0, p1, p2}, LeP1;->a(Lr50;LUL;)V

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, Lhj0;->m:J

    return-void
.end method
