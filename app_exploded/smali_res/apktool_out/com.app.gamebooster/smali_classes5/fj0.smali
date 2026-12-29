.class public final Lfj0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# instance fields
.field public final a:LeP1;

.field public final b:Z

.field public final c:Z

.field public final d:LCO0;

.field public final e:LCO0;

.field public final f:LCO0;

.field public g:J

.field public final h:[Z

.field public i:Ljava/lang/String;

.field public j:LYc2;

.field public k:Lej0;

.field public l:Z

.field public m:J

.field public n:Z

.field public final o:Landroidx/media3/common/util/ParsableByteArray;


# direct methods
.method public constructor <init>(LeP1;ZZ)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lfj0;->a:LeP1;

    iput-boolean p2, p0, Lfj0;->b:Z

    iput-boolean p3, p0, Lfj0;->c:Z

    const/4 p1, 0x3

    new-array p1, p1, [Z

    iput-object p1, p0, Lfj0;->h:[Z

    new-instance p1, LCO0;

    const/4 p2, 0x7

    invoke-direct {p1, p2}, LCO0;-><init>(I)V

    iput-object p1, p0, Lfj0;->d:LCO0;

    new-instance p1, LCO0;

    const/16 p2, 0x8

    invoke-direct {p1, p2}, LCO0;-><init>(I)V

    iput-object p1, p0, Lfj0;->e:LCO0;

    new-instance p1, LCO0;

    const/4 p2, 0x6

    invoke-direct {p1, p2}, LCO0;-><init>(I)V

    iput-object p1, p0, Lfj0;->f:LCO0;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Lfj0;->m:J

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, Lfj0;->o:Landroidx/media3/common/util/ParsableByteArray;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 29

    move-object/from16 v0, p0

    iget-object v1, v0, Lfj0;->j:LYc2;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, v0, Lfj0;->k:Lej0;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    iget-wide v4, v0, Lfj0;->g:J

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v6

    int-to-long v6, v6

    add-long/2addr v4, v6

    iput-wide v4, v0, Lfj0;->g:J

    iget-object v4, v0, Lfj0;->j:LYc2;

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v5

    const/4 v6, 0x0

    move-object/from16 v7, p1

    invoke-interface {v4, v7, v5, v6}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    :goto_0
    iget-object v4, v0, Lfj0;->h:[Z

    invoke-static {v3, v1, v2, v4}, Lfk0;->H([BII[Z)I

    move-result v4

    if-ne v4, v2, :cond_0

    invoke-virtual {v0, v1, v3, v2}, Lfj0;->b(I[BI)V

    return-void

    :cond_0
    add-int/lit8 v5, v4, 0x3

    aget-byte v7, v3, v5

    and-int/lit8 v7, v7, 0x1f

    sub-int v8, v4, v1

    if-lez v8, :cond_1

    invoke-virtual {v0, v1, v3, v4}, Lfj0;->b(I[BI)V

    :cond_1
    sub-int v1, v2, v4

    iget-wide v9, v0, Lfj0;->g:J

    int-to-long v11, v1

    sub-long/2addr v9, v11

    if-gez v8, :cond_2

    neg-int v4, v8

    goto :goto_1

    :cond_2
    move v4, v6

    :goto_1
    iget-wide v11, v0, Lfj0;->m:J

    iget-boolean v8, v0, Lfj0;->l:Z

    iget-object v14, v0, Lfj0;->d:LCO0;

    iget-object v15, v0, Lfj0;->e:LCO0;

    if-eqz v8, :cond_4

    iget-object v8, v0, Lfj0;->k:Lej0;

    iget-boolean v8, v8, Lej0;->c:Z

    if-eqz v8, :cond_3

    goto :goto_2

    :cond_3
    move/from16 v16, v1

    move/from16 v17, v2

    move-object/from16 v18, v3

    move/from16 v19, v5

    move-wide/from16 v20, v9

    goto/16 :goto_3

    :cond_4
    :goto_2
    invoke-virtual {v14, v4}, LCO0;->e(I)Z

    invoke-virtual {v15, v4}, LCO0;->e(I)Z

    iget-boolean v8, v0, Lfj0;->l:Z

    if-nez v8, :cond_5

    iget-boolean v8, v14, LCO0;->d:Z

    if-eqz v8, :cond_3

    iget-boolean v8, v15, LCO0;->d:Z

    if-eqz v8, :cond_3

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    iget-object v13, v14, LCO0;->f:Ljava/lang/Object;

    check-cast v13, [B

    iget v6, v14, LCO0;->e:I

    invoke-static {v13, v6}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v6

    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v6, v15, LCO0;->f:Ljava/lang/Object;

    check-cast v6, [B

    iget v13, v15, LCO0;->e:I

    invoke-static {v6, v13}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v6

    invoke-virtual {v8, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v6, v14, LCO0;->f:Ljava/lang/Object;

    check-cast v6, [B

    iget v13, v14, LCO0;->e:I

    move/from16 v16, v1

    const/4 v1, 0x3

    invoke-static {v1, v6, v13}, Lfk0;->e0(I[BI)Ln41;

    move-result-object v1

    iget-object v6, v15, LCO0;->f:Ljava/lang/Object;

    check-cast v6, [B

    iget v13, v15, LCO0;->e:I

    move/from16 v17, v2

    new-instance v2, LXu;

    move-object/from16 v18, v3

    const/4 v3, 0x4

    invoke-direct {v2, v6, v3, v13}, LXu;-><init>([BII)V

    invoke-virtual {v2}, LXu;->f()I

    move-result v3

    invoke-virtual {v2}, LXu;->f()I

    move-result v6

    invoke-virtual {v2}, LXu;->i()V

    invoke-virtual {v2}, LXu;->d()Z

    move-result v2

    new-instance v13, Lm41;

    invoke-direct {v13, v3, v6, v2}, Lm41;-><init>(IIZ)V

    iget v2, v1, Ln41;->a:I

    iget v6, v1, Ln41;->b:I

    move/from16 v19, v5

    iget v5, v1, Ln41;->c:I

    invoke-static {v2, v6, v5}, Landroidx/media3/common/util/CodecSpecificDataUtil;->buildAvcCodecString(III)Ljava/lang/String;

    move-result-object v2

    iget-object v5, v0, Lfj0;->j:LYc2;

    new-instance v6, Landroidx/media3/common/Format$Builder;

    invoke-direct {v6}, Landroidx/media3/common/Format$Builder;-><init>()V

    move-wide/from16 v20, v9

    iget-object v9, v0, Lfj0;->i:Ljava/lang/String;

    invoke-virtual {v6, v9}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    const-string v9, "video/avc"

    invoke-virtual {v6, v9}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    invoke-virtual {v6, v2}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v6, v1, Ln41;->e:I

    invoke-virtual {v2, v6}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v6, v1, Ln41;->f:I

    invoke-virtual {v2, v6}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    new-instance v6, Landroidx/media3/common/ColorInfo$Builder;

    invoke-direct {v6}, Landroidx/media3/common/ColorInfo$Builder;-><init>()V

    iget v9, v1, Ln41;->p:I

    invoke-virtual {v6, v9}, Landroidx/media3/common/ColorInfo$Builder;->setColorSpace(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v6

    iget v9, v1, Ln41;->q:I

    invoke-virtual {v6, v9}, Landroidx/media3/common/ColorInfo$Builder;->setColorRange(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v6

    iget v9, v1, Ln41;->r:I

    invoke-virtual {v6, v9}, Landroidx/media3/common/ColorInfo$Builder;->setColorTransfer(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v6

    iget v9, v1, Ln41;->h:I

    add-int/lit8 v9, v9, 0x8

    invoke-virtual {v6, v9}, Landroidx/media3/common/ColorInfo$Builder;->setLumaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v6

    iget v9, v1, Ln41;->i:I

    add-int/lit8 v9, v9, 0x8

    invoke-virtual {v6, v9}, Landroidx/media3/common/ColorInfo$Builder;->setChromaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v6

    invoke-virtual {v6}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v6

    invoke-virtual {v2, v6}, Landroidx/media3/common/Format$Builder;->setColorInfo(Landroidx/media3/common/ColorInfo;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v6, v1, Ln41;->g:F

    invoke-virtual {v2, v6}, Landroidx/media3/common/Format$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2, v8}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v6, v1, Ln41;->s:I

    invoke-virtual {v2, v6}, Landroidx/media3/common/Format$Builder;->setMaxNumReorderSamples(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    invoke-interface {v5, v2}, LYc2;->c(Landroidx/media3/common/Format;)V

    const/4 v2, 0x1

    iput-boolean v2, v0, Lfj0;->l:Z

    iget-object v2, v0, Lfj0;->k:Lej0;

    iget-object v2, v2, Lej0;->d:Landroid/util/SparseArray;

    iget v5, v1, Ln41;->d:I

    invoke-virtual {v2, v5, v1}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    iget-object v1, v0, Lfj0;->k:Lej0;

    iget-object v1, v1, Lej0;->e:Landroid/util/SparseArray;

    invoke-virtual {v1, v3, v13}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    invoke-virtual {v14}, LCO0;->f()V

    invoke-virtual {v15}, LCO0;->f()V

    goto :goto_3

    :cond_5
    move/from16 v16, v1

    move/from16 v17, v2

    move-object/from16 v18, v3

    move/from16 v19, v5

    move-wide/from16 v20, v9

    iget-boolean v1, v14, LCO0;->d:Z

    if-eqz v1, :cond_6

    iget-object v1, v14, LCO0;->f:Ljava/lang/Object;

    check-cast v1, [B

    iget v2, v14, LCO0;->e:I

    const/4 v3, 0x3

    invoke-static {v3, v1, v2}, Lfk0;->e0(I[BI)Ln41;

    move-result-object v1

    iget-object v2, v0, Lfj0;->k:Lej0;

    iget-object v2, v2, Lej0;->d:Landroid/util/SparseArray;

    iget v3, v1, Ln41;->d:I

    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    invoke-virtual {v14}, LCO0;->f()V

    goto :goto_3

    :cond_6
    iget-boolean v1, v15, LCO0;->d:Z

    if-eqz v1, :cond_7

    iget-object v1, v15, LCO0;->f:Ljava/lang/Object;

    check-cast v1, [B

    iget v2, v15, LCO0;->e:I

    new-instance v3, LXu;

    const/4 v5, 0x4

    invoke-direct {v3, v1, v5, v2}, LXu;-><init>([BII)V

    invoke-virtual {v3}, LXu;->f()I

    move-result v1

    invoke-virtual {v3}, LXu;->f()I

    move-result v2

    invoke-virtual {v3}, LXu;->i()V

    invoke-virtual {v3}, LXu;->d()Z

    move-result v3

    new-instance v5, Lm41;

    invoke-direct {v5, v1, v2, v3}, Lm41;-><init>(IIZ)V

    iget-object v2, v0, Lfj0;->k:Lej0;

    iget-object v2, v2, Lej0;->e:Landroid/util/SparseArray;

    invoke-virtual {v2, v1, v5}, Landroid/util/SparseArray;->append(ILjava/lang/Object;)V

    invoke-virtual {v15}, LCO0;->f()V

    :cond_7
    :goto_3
    iget-object v1, v0, Lfj0;->f:LCO0;

    invoke-virtual {v1, v4}, LCO0;->e(I)Z

    move-result v2

    if-eqz v2, :cond_8

    iget-object v2, v1, LCO0;->f:Ljava/lang/Object;

    check-cast v2, [B

    iget v3, v1, LCO0;->e:I

    invoke-static {v3, v2}, Lfk0;->u0(I[B)I

    move-result v2

    iget-object v3, v1, LCO0;->f:Ljava/lang/Object;

    check-cast v3, [B

    iget-object v4, v0, Lfj0;->o:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v4, v3, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    const/4 v3, 0x4

    invoke-virtual {v4, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v2, v0, Lfj0;->a:LeP1;

    iget-object v2, v2, LeP1;->b:[LYc2;

    invoke-static {v11, v12, v4, v2}, Lpe0;->h(JLandroidx/media3/common/util/ParsableByteArray;[LYc2;)V

    :cond_8
    iget-object v2, v0, Lfj0;->k:Lej0;

    iget-boolean v3, v0, Lfj0;->l:Z

    iget v4, v2, Lej0;->i:I

    const/16 v5, 0x9

    if-eq v4, v5, :cond_10

    iget-boolean v4, v2, Lej0;->c:Z

    if-eqz v4, :cond_f

    iget-object v4, v2, Lej0;->n:Ldj0;

    iget-object v5, v2, Lej0;->m:Ldj0;

    iget-boolean v6, v4, Ldj0;->a:Z

    if-nez v6, :cond_9

    goto/16 :goto_4

    :cond_9
    iget-boolean v6, v5, Ldj0;->a:Z

    if-nez v6, :cond_a

    goto/16 :goto_5

    :cond_a
    iget-object v6, v4, Ldj0;->c:Ln41;

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ln41;

    iget-object v8, v5, Ldj0;->c:Ln41;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ln41;

    iget v9, v4, Ldj0;->f:I

    iget v10, v5, Ldj0;->f:I

    if-ne v9, v10, :cond_10

    iget v9, v4, Ldj0;->g:I

    iget v10, v5, Ldj0;->g:I

    if-ne v9, v10, :cond_10

    iget-boolean v9, v4, Ldj0;->h:Z

    iget-boolean v10, v5, Ldj0;->h:Z

    if-ne v9, v10, :cond_10

    iget-boolean v9, v4, Ldj0;->i:Z

    if-eqz v9, :cond_b

    iget-boolean v9, v5, Ldj0;->i:Z

    if-eqz v9, :cond_b

    iget-boolean v9, v4, Ldj0;->j:Z

    iget-boolean v10, v5, Ldj0;->j:Z

    if-ne v9, v10, :cond_10

    :cond_b
    iget v9, v4, Ldj0;->d:I

    iget v10, v5, Ldj0;->d:I

    if-eq v9, v10, :cond_c

    if-eqz v9, :cond_10

    if-eqz v10, :cond_10

    :cond_c
    iget v6, v6, Ln41;->m:I

    if-nez v6, :cond_d

    iget v9, v8, Ln41;->m:I

    if-nez v9, :cond_d

    iget v9, v4, Ldj0;->m:I

    iget v10, v5, Ldj0;->m:I

    if-ne v9, v10, :cond_10

    iget v9, v4, Ldj0;->n:I

    iget v10, v5, Ldj0;->n:I

    if-ne v9, v10, :cond_10

    :cond_d
    const/4 v9, 0x1

    if-ne v6, v9, :cond_e

    iget v6, v8, Ln41;->m:I

    if-ne v6, v9, :cond_e

    iget v6, v4, Ldj0;->o:I

    iget v8, v5, Ldj0;->o:I

    if-ne v6, v8, :cond_10

    iget v6, v4, Ldj0;->p:I

    iget v8, v5, Ldj0;->p:I

    if-ne v6, v8, :cond_10

    :cond_e
    iget-boolean v6, v4, Ldj0;->k:Z

    iget-boolean v8, v5, Ldj0;->k:Z

    if-ne v6, v8, :cond_10

    if-eqz v6, :cond_f

    iget v4, v4, Ldj0;->l:I

    iget v5, v5, Ldj0;->l:I

    if-eq v4, v5, :cond_f

    goto :goto_5

    :cond_f
    :goto_4
    const/4 v3, 0x0

    goto :goto_7

    :cond_10
    :goto_5
    if-eqz v3, :cond_12

    iget-boolean v3, v2, Lej0;->o:Z

    if-eqz v3, :cond_12

    iget-wide v3, v2, Lej0;->j:J

    sub-long v9, v20, v3

    long-to-int v5, v9

    add-int v27, v16, v5

    iget-wide v5, v2, Lej0;->q:J

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v8, v5, v8

    if-nez v8, :cond_11

    goto :goto_6

    :cond_11
    iget-boolean v8, v2, Lej0;->r:Z

    iget-wide v9, v2, Lej0;->p:J

    sub-long/2addr v3, v9

    long-to-int v3, v3

    iget-object v4, v2, Lej0;->a:LYc2;

    const/16 v28, 0x0

    move/from16 v26, v3

    move-object/from16 v22, v4

    move-wide/from16 v23, v5

    move/from16 v25, v8

    invoke-interface/range {v22 .. v28}, LYc2;->a(JIIILXc2;)V

    :cond_12
    :goto_6
    iget-wide v3, v2, Lej0;->j:J

    iput-wide v3, v2, Lej0;->p:J

    iget-wide v3, v2, Lej0;->l:J

    iput-wide v3, v2, Lej0;->q:J

    const/4 v3, 0x0

    iput-boolean v3, v2, Lej0;->r:Z

    const/4 v9, 0x1

    iput-boolean v9, v2, Lej0;->o:Z

    :goto_7
    invoke-virtual {v2}, Lej0;->a()V

    iget-boolean v2, v2, Lej0;->r:Z

    if-eqz v2, :cond_13

    iput-boolean v3, v0, Lfj0;->n:Z

    :cond_13
    iget-wide v2, v0, Lfj0;->m:J

    iget-boolean v4, v0, Lfj0;->l:Z

    if-eqz v4, :cond_14

    iget-object v4, v0, Lfj0;->k:Lej0;

    iget-boolean v4, v4, Lej0;->c:Z

    if-eqz v4, :cond_15

    :cond_14
    invoke-virtual {v14, v7}, LCO0;->g(I)V

    invoke-virtual {v15, v7}, LCO0;->g(I)V

    :cond_15
    invoke-virtual {v1, v7}, LCO0;->g(I)V

    iget-object v1, v0, Lfj0;->k:Lej0;

    iget-boolean v4, v0, Lfj0;->n:Z

    iput v7, v1, Lej0;->i:I

    iput-wide v2, v1, Lej0;->l:J

    move-wide/from16 v9, v20

    iput-wide v9, v1, Lej0;->j:J

    iput-boolean v4, v1, Lej0;->s:Z

    iget-boolean v2, v1, Lej0;->b:Z

    const/4 v9, 0x1

    if-eqz v2, :cond_16

    if-eq v7, v9, :cond_18

    :cond_16
    iget-boolean v2, v1, Lej0;->c:Z

    if-eqz v2, :cond_17

    const/4 v2, 0x5

    if-eq v7, v2, :cond_18

    if-eq v7, v9, :cond_18

    const/4 v2, 0x2

    if-ne v7, v2, :cond_17

    goto :goto_8

    :cond_17
    const/4 v3, 0x0

    goto :goto_9

    :cond_18
    :goto_8
    iget-object v2, v1, Lej0;->m:Ldj0;

    iget-object v3, v1, Lej0;->n:Ldj0;

    iput-object v3, v1, Lej0;->m:Ldj0;

    iput-object v2, v1, Lej0;->n:Ldj0;

    const/4 v3, 0x0

    iput-boolean v3, v2, Ldj0;->b:Z

    iput-boolean v3, v2, Ldj0;->a:Z

    iput v3, v1, Lej0;->h:I

    const/4 v9, 0x1

    iput-boolean v9, v1, Lej0;->k:Z

    :goto_9
    move v6, v3

    move/from16 v2, v17

    move-object/from16 v3, v18

    move/from16 v1, v19

    goto/16 :goto_0
.end method

.method public final b(I[BI)V
    .locals 16

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    iget-boolean v4, v0, Lfj0;->l:Z

    if-eqz v4, :cond_0

    iget-object v4, v0, Lfj0;->k:Lej0;

    iget-boolean v4, v4, Lej0;->c:Z

    if-eqz v4, :cond_1

    :cond_0
    iget-object v4, v0, Lfj0;->d:LCO0;

    invoke-virtual {v4, v1, v2, v3}, LCO0;->a(I[BI)V

    iget-object v4, v0, Lfj0;->e:LCO0;

    invoke-virtual {v4, v1, v2, v3}, LCO0;->a(I[BI)V

    :cond_1
    iget-object v4, v0, Lfj0;->f:LCO0;

    invoke-virtual {v4, v1, v2, v3}, LCO0;->a(I[BI)V

    iget-object v4, v0, Lfj0;->k:Lej0;

    iget-object v5, v4, Lej0;->e:Landroid/util/SparseArray;

    iget-object v6, v4, Lej0;->f:LXu;

    iget-boolean v7, v4, Lej0;->k:Z

    if-nez v7, :cond_2

    goto/16 :goto_6

    :cond_2
    sub-int/2addr v3, v1

    iget-object v7, v4, Lej0;->g:[B

    array-length v8, v7

    iget v9, v4, Lej0;->h:I

    add-int/2addr v9, v3

    const/4 v10, 0x2

    if-ge v8, v9, :cond_3

    mul-int/2addr v9, v10

    invoke-static {v7, v9}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v7

    iput-object v7, v4, Lej0;->g:[B

    :cond_3
    iget-object v7, v4, Lej0;->g:[B

    iget v8, v4, Lej0;->h:I

    invoke-static {v2, v1, v7, v8, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v1, v4, Lej0;->h:I

    add-int/2addr v1, v3

    iput v1, v4, Lej0;->h:I

    iget-object v2, v4, Lej0;->g:[B

    iput-object v2, v6, LXu;->b:[B

    const/4 v2, 0x0

    iput v2, v6, LXu;->d:I

    iput v1, v6, LXu;->c:I

    iput v2, v6, LXu;->e:I

    invoke-virtual {v6}, LXu;->a()V

    const/16 v1, 0x8

    invoke-virtual {v6, v1}, LXu;->b(I)Z

    move-result v1

    if-nez v1, :cond_4

    goto/16 :goto_6

    :cond_4
    invoke-virtual {v6}, LXu;->i()V

    invoke-virtual {v6, v10}, LXu;->e(I)I

    move-result v1

    const/4 v3, 0x5

    invoke-virtual {v6, v3}, LXu;->j(I)V

    invoke-virtual {v6}, LXu;->c()Z

    move-result v7

    if-nez v7, :cond_5

    goto/16 :goto_6

    :cond_5
    invoke-virtual {v6}, LXu;->f()I

    invoke-virtual {v6}, LXu;->c()Z

    move-result v7

    if-nez v7, :cond_6

    goto/16 :goto_6

    :cond_6
    invoke-virtual {v6}, LXu;->f()I

    move-result v7

    iget-boolean v8, v4, Lej0;->c:Z

    const/4 v9, 0x1

    if-nez v8, :cond_7

    iput-boolean v2, v4, Lej0;->k:Z

    iget-object v1, v4, Lej0;->n:Ldj0;

    iput v7, v1, Ldj0;->e:I

    iput-boolean v9, v1, Ldj0;->b:Z

    return-void

    :cond_7
    invoke-virtual {v6}, LXu;->c()Z

    move-result v8

    if-nez v8, :cond_8

    goto/16 :goto_6

    :cond_8
    invoke-virtual {v6}, LXu;->f()I

    move-result v8

    invoke-virtual {v5, v8}, Landroid/util/SparseArray;->indexOfKey(I)I

    move-result v11

    if-gez v11, :cond_9

    iput-boolean v2, v4, Lej0;->k:Z

    return-void

    :cond_9
    invoke-virtual {v5, v8}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lm41;

    iget-object v11, v4, Lej0;->d:Landroid/util/SparseArray;

    iget v12, v5, Lm41;->a:I

    iget-boolean v5, v5, Lm41;->b:Z

    invoke-virtual {v11, v12}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ln41;

    iget-boolean v12, v11, Ln41;->j:Z

    iget v13, v11, Ln41;->n:I

    iget v14, v11, Ln41;->l:I

    if-eqz v12, :cond_b

    invoke-virtual {v6, v10}, LXu;->b(I)Z

    move-result v12

    if-nez v12, :cond_a

    goto/16 :goto_6

    :cond_a
    invoke-virtual {v6, v10}, LXu;->j(I)V

    :cond_b
    invoke-virtual {v6, v14}, LXu;->b(I)Z

    move-result v10

    if-nez v10, :cond_c

    goto/16 :goto_6

    :cond_c
    invoke-virtual {v6, v14}, LXu;->e(I)I

    move-result v10

    iget-boolean v12, v11, Ln41;->k:Z

    if-nez v12, :cond_10

    invoke-virtual {v6, v9}, LXu;->b(I)Z

    move-result v12

    if-nez v12, :cond_d

    goto/16 :goto_6

    :cond_d
    invoke-virtual {v6}, LXu;->d()Z

    move-result v12

    if-eqz v12, :cond_f

    invoke-virtual {v6, v9}, LXu;->b(I)Z

    move-result v14

    if-nez v14, :cond_e

    goto/16 :goto_6

    :cond_e
    invoke-virtual {v6}, LXu;->d()Z

    move-result v14

    move v15, v9

    goto :goto_1

    :cond_f
    move v14, v2

    :goto_0
    move v15, v14

    goto :goto_1

    :cond_10
    move v12, v2

    move v14, v12

    goto :goto_0

    :goto_1
    iget v2, v4, Lej0;->i:I

    if-ne v2, v3, :cond_11

    move v2, v9

    goto :goto_2

    :cond_11
    const/4 v2, 0x0

    :goto_2
    if-eqz v2, :cond_13

    invoke-virtual {v6}, LXu;->c()Z

    move-result v3

    if-nez v3, :cond_12

    goto :goto_6

    :cond_12
    invoke-virtual {v6}, LXu;->f()I

    move-result v3

    goto :goto_3

    :cond_13
    const/4 v3, 0x0

    :goto_3
    iget v9, v11, Ln41;->m:I

    if-nez v9, :cond_17

    invoke-virtual {v6, v13}, LXu;->b(I)Z

    move-result v9

    if-nez v9, :cond_14

    goto :goto_6

    :cond_14
    invoke-virtual {v6, v13}, LXu;->e(I)I

    move-result v9

    if-eqz v5, :cond_16

    if-nez v12, :cond_16

    invoke-virtual {v6}, LXu;->c()Z

    move-result v5

    if-nez v5, :cond_15

    goto :goto_6

    :cond_15
    invoke-virtual {v6}, LXu;->g()I

    move-result v5

    :goto_4
    const/4 v6, 0x0

    :goto_5
    const/4 v13, 0x0

    goto :goto_8

    :cond_16
    const/4 v5, 0x0

    goto :goto_4

    :cond_17
    const/4 v13, 0x1

    if-ne v9, v13, :cond_1b

    iget-boolean v9, v11, Ln41;->o:Z

    if-nez v9, :cond_1b

    invoke-virtual {v6}, LXu;->c()Z

    move-result v9

    if-nez v9, :cond_18

    goto :goto_6

    :cond_18
    invoke-virtual {v6}, LXu;->g()I

    move-result v9

    if-eqz v5, :cond_1a

    if-nez v12, :cond_1a

    invoke-virtual {v6}, LXu;->c()Z

    move-result v5

    if-nez v5, :cond_19

    :goto_6
    return-void

    :cond_19
    invoke-virtual {v6}, LXu;->g()I

    move-result v5

    move v6, v5

    move v13, v9

    const/4 v5, 0x0

    :goto_7
    const/4 v9, 0x0

    goto :goto_8

    :cond_1a
    move v13, v9

    const/4 v5, 0x0

    const/4 v6, 0x0

    goto :goto_7

    :cond_1b
    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v9, 0x0

    goto :goto_5

    :goto_8
    iget-object v0, v4, Lej0;->n:Ldj0;

    iput-object v11, v0, Ldj0;->c:Ln41;

    iput v1, v0, Ldj0;->d:I

    iput v7, v0, Ldj0;->e:I

    iput v10, v0, Ldj0;->f:I

    iput v8, v0, Ldj0;->g:I

    iput-boolean v12, v0, Ldj0;->h:Z

    iput-boolean v15, v0, Ldj0;->i:Z

    iput-boolean v14, v0, Ldj0;->j:Z

    iput-boolean v2, v0, Ldj0;->k:Z

    iput v3, v0, Ldj0;->l:I

    iput v9, v0, Ldj0;->m:I

    iput v5, v0, Ldj0;->n:I

    iput v13, v0, Ldj0;->o:I

    iput v6, v0, Ldj0;->p:I

    const/4 v13, 0x1

    iput-boolean v13, v0, Ldj0;->a:Z

    iput-boolean v13, v0, Ldj0;->b:Z

    const/4 v0, 0x0

    iput-boolean v0, v4, Lej0;->k:Z

    return-void
.end method

.method public final c()V
    .locals 3

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lfj0;->g:J

    const/4 v0, 0x0

    iput-boolean v0, p0, Lfj0;->n:Z

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, Lfj0;->m:J

    iget-object v1, p0, Lfj0;->h:[Z

    invoke-static {v1}, Lfk0;->k([Z)V

    iget-object v1, p0, Lfj0;->d:LCO0;

    invoke-virtual {v1}, LCO0;->f()V

    iget-object v1, p0, Lfj0;->e:LCO0;

    invoke-virtual {v1}, LCO0;->f()V

    iget-object v1, p0, Lfj0;->f:LCO0;

    invoke-virtual {v1}, LCO0;->f()V

    iget-object v1, p0, Lfj0;->k:Lej0;

    if-eqz v1, :cond_0

    iput-boolean v0, v1, Lej0;->k:Z

    iput-boolean v0, v1, Lej0;->o:Z

    iget-object v1, v1, Lej0;->n:Ldj0;

    iput-boolean v0, v1, Ldj0;->b:Z

    iput-boolean v0, v1, Ldj0;->a:Z

    :cond_0
    return-void
.end method

.method public final d(Z)V
    .locals 10

    iget-object v0, p0, Lfj0;->j:LYc2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lfj0;->k:Lej0;

    invoke-static {v0}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_1

    iget-object p1, p0, Lfj0;->k:Lej0;

    iget-wide v0, p0, Lfj0;->g:J

    invoke-virtual {p1}, Lej0;->a()V

    iput-wide v0, p1, Lej0;->j:J

    iget-wide v3, p1, Lej0;->q:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v3, v5

    const/4 v7, 0x0

    if-nez v2, :cond_0

    goto :goto_0

    :cond_0
    iget-boolean v5, p1, Lej0;->r:Z

    iget-wide v8, p1, Lej0;->p:J

    sub-long/2addr v0, v8

    long-to-int v6, v0

    iget-object v2, p1, Lej0;->a:LYc2;

    const/4 v8, 0x0

    invoke-interface/range {v2 .. v8}, LYc2;->a(JIIILXc2;)V

    :goto_0
    iput-boolean v7, p1, Lej0;->o:Z

    :cond_1
    return-void
.end method

.method public final e(Lr50;LUL;)V
    .locals 4

    invoke-virtual {p2}, LUL;->b()V

    invoke-virtual {p2}, LUL;->c()V

    iget-object v0, p2, LUL;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lfj0;->i:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget v0, p2, LUL;->c:I

    const/4 v1, 0x2

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object v0

    iput-object v0, p0, Lfj0;->j:LYc2;

    new-instance v1, Lej0;

    iget-boolean v2, p0, Lfj0;->b:Z

    iget-boolean v3, p0, Lfj0;->c:Z

    invoke-direct {v1, v0, v2, v3}, Lej0;-><init>(LYc2;ZZ)V

    iput-object v1, p0, Lfj0;->k:Lej0;

    iget-object v0, p0, Lfj0;->a:LeP1;

    invoke-virtual {v0, p1, p2}, LeP1;->a(Lr50;LUL;)V

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, Lfj0;->m:J

    iget-boolean p2, p0, Lfj0;->n:Z

    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    or-int/2addr p1, p2

    iput-boolean p1, p0, Lfj0;->n:Z

    return-void
.end method
