.class public final LZi0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# static fields
.field public static final q:[D


# instance fields
.field public a:Ljava/lang/String;

.field public b:LYc2;

.field public final c:LLk2;

.field public final d:Landroidx/media3/common/util/ParsableByteArray;

.field public final e:LCO0;

.field public final f:[Z

.field public final g:LYi0;

.field public h:J

.field public i:Z

.field public j:Z

.field public k:J

.field public l:J

.field public m:J

.field public n:J

.field public o:Z

.field public p:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x8

    new-array v0, v0, [D

    fill-array-data v0, :array_0

    sput-object v0, LZi0;->q:[D

    return-void

    :array_0
    .array-data 8
        0x4037f9dcb5112287L    # 23.976023976023978
        0x4038000000000000L    # 24.0
        0x4039000000000000L    # 25.0
        0x403df853e2556b28L    # 29.97002997002997
        0x403e000000000000L    # 30.0
        0x4049000000000000L    # 50.0
        0x404df853e2556b28L    # 59.94005994005994
        0x404e000000000000L    # 60.0
    .end array-data
.end method

.method public constructor <init>(LLk2;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LZi0;->c:LLk2;

    const/4 v0, 0x4

    new-array v0, v0, [Z

    iput-object v0, p0, LZi0;->f:[Z

    new-instance v0, LYi0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const/16 v1, 0x80

    new-array v1, v1, [B

    iput-object v1, v0, LYi0;->d:[B

    iput-object v0, p0, LZi0;->g:LYi0;

    if-eqz p1, :cond_0

    new-instance p1, LCO0;

    const/16 v0, 0xb2

    invoke-direct {p1, v0}, LCO0;-><init>(I)V

    iput-object p1, p0, LZi0;->e:LCO0;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LZi0;->d:Landroidx/media3/common/util/ParsableByteArray;

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    iput-object p1, p0, LZi0;->e:LCO0;

    iput-object p1, p0, LZi0;->d:Landroidx/media3/common/util/ParsableByteArray;

    :goto_0
    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LZi0;->l:J

    iput-wide v0, p0, LZi0;->n:J

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 28

    move-object/from16 v0, p0

    iget-object v1, v0, LZi0;->b:LYc2;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    iget-wide v4, v0, LZi0;->h:J

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v6

    int-to-long v6, v6

    add-long/2addr v4, v6

    iput-wide v4, v0, LZi0;->h:J

    iget-object v4, v0, LZi0;->b:LYc2;

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v5

    const/4 v6, 0x0

    move-object/from16 v7, p1

    invoke-interface {v4, v7, v5, v6}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    :goto_0
    iget-object v4, v0, LZi0;->f:[Z

    invoke-static {v3, v1, v2, v4}, Lfk0;->H([BII[Z)I

    move-result v4

    iget-object v5, v0, LZi0;->g:LYi0;

    iget-object v8, v0, LZi0;->e:LCO0;

    if-ne v4, v2, :cond_2

    iget-boolean v4, v0, LZi0;->j:Z

    if-nez v4, :cond_0

    invoke-virtual {v5, v1, v3, v2}, LYi0;->a(I[BI)V

    :cond_0
    if-eqz v8, :cond_1

    invoke-virtual {v8, v1, v3, v2}, LCO0;->a(I[BI)V

    :cond_1
    return-void

    :cond_2
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v9

    add-int/lit8 v10, v4, 0x3

    aget-byte v9, v9, v10

    and-int/lit16 v9, v9, 0xff

    sub-int v11, v4, v1

    iget-boolean v12, v0, LZi0;->j:Z

    if-nez v12, :cond_d

    if-lez v11, :cond_3

    invoke-virtual {v5, v1, v3, v4}, LYi0;->a(I[BI)V

    :cond_3
    if-gez v11, :cond_4

    neg-int v12, v11

    goto :goto_1

    :cond_4
    move v12, v6

    :goto_1
    iget-boolean v15, v5, LYi0;->a:Z

    if-eqz v15, :cond_b

    iget v15, v5, LYi0;->b:I

    sub-int/2addr v15, v12

    iput v15, v5, LYi0;->b:I

    iget v12, v5, LYi0;->c:I

    if-nez v12, :cond_5

    const/16 v12, 0xb5

    if-ne v9, v12, :cond_5

    iput v15, v5, LYi0;->c:I

    move/from16 v20, v2

    goto/16 :goto_5

    :cond_5
    iput-boolean v6, v5, LYi0;->a:Z

    iget-object v12, v0, LZi0;->a:Ljava/lang/String;

    invoke-static {v12}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/String;

    iget-object v15, v5, LYi0;->d:[B

    iget v6, v5, LYi0;->b:I

    invoke-static {v15, v6}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v6

    const/4 v15, 0x4

    const/16 v16, 0x1

    aget-byte v14, v6, v15

    and-int/lit16 v14, v14, 0xff

    const/16 v17, 0x5

    move/from16 v18, v15

    aget-byte v15, v6, v17

    and-int/lit16 v13, v15, 0xff

    const/16 v19, 0x6

    move/from16 v20, v2

    aget-byte v2, v6, v19

    and-int/lit16 v2, v2, 0xff

    shl-int/lit8 v14, v14, 0x4

    shr-int/lit8 v13, v13, 0x4

    or-int/2addr v13, v14

    and-int/lit8 v14, v15, 0xf

    const/16 v15, 0x8

    shl-int/2addr v14, v15

    or-int/2addr v2, v14

    const/16 v19, 0x7

    aget-byte v14, v6, v19

    and-int/lit16 v14, v14, 0xf0

    shr-int/lit8 v14, v14, 0x4

    const/4 v15, 0x2

    if-eq v14, v15, :cond_8

    const/4 v15, 0x3

    if-eq v14, v15, :cond_7

    move/from16 v15, v18

    if-eq v14, v15, :cond_6

    const/high16 v14, 0x3f800000    # 1.0f

    goto :goto_3

    :cond_6
    mul-int/lit8 v14, v2, 0x79

    int-to-float v14, v14

    mul-int/lit8 v15, v13, 0x64

    :goto_2
    int-to-float v15, v15

    div-float/2addr v14, v15

    goto :goto_3

    :cond_7
    mul-int/lit8 v14, v2, 0x10

    int-to-float v14, v14

    mul-int/lit8 v15, v13, 0x9

    goto :goto_2

    :cond_8
    mul-int/lit8 v14, v2, 0x4

    int-to-float v14, v14

    mul-int/lit8 v15, v13, 0x3

    goto :goto_2

    :goto_3
    new-instance v15, Landroidx/media3/common/Format$Builder;

    invoke-direct {v15}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v15, v12}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v12

    const-string v15, "video/mpeg2"

    invoke-virtual {v12, v15}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v12

    invoke-virtual {v12, v13}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v12

    invoke-virtual {v12, v2}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2, v14}, Landroidx/media3/common/Format$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-static {v6}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v12

    invoke-virtual {v2, v12}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    aget-byte v12, v6, v19

    and-int/lit8 v12, v12, 0xf

    add-int/lit8 v12, v12, -0x1

    if-ltz v12, :cond_a

    const/16 v13, 0x8

    if-ge v12, v13, :cond_a

    sget-object v13, LZi0;->q:[D

    aget-wide v12, v13, v12

    iget v5, v5, LYi0;->c:I

    add-int/lit8 v5, v5, 0x9

    aget-byte v5, v6, v5

    and-int/lit8 v6, v5, 0x60

    shr-int/lit8 v6, v6, 0x5

    and-int/lit8 v5, v5, 0x1f

    if-eq v6, v5, :cond_9

    int-to-double v14, v6

    const-wide/high16 v17, 0x3ff0000000000000L    # 1.0

    add-double v14, v14, v17

    add-int/lit8 v5, v5, 0x1

    int-to-double v5, v5

    div-double/2addr v14, v5

    mul-double/2addr v12, v14

    :cond_9
    const-wide v5, 0x412e848000000000L    # 1000000.0

    div-double/2addr v5, v12

    double-to-long v5, v5

    goto :goto_4

    :cond_a
    const-wide/16 v5, 0x0

    :goto_4
    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v5

    invoke-static {v2, v5}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v2

    iget-object v5, v0, LZi0;->b:LYc2;

    iget-object v6, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v6, Landroidx/media3/common/Format;

    invoke-interface {v5, v6}, LYc2;->c(Landroidx/media3/common/Format;)V

    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Long;

    invoke-virtual {v2}, Ljava/lang/Long;->longValue()J

    move-result-wide v5

    iput-wide v5, v0, LZi0;->k:J

    move/from16 v2, v16

    iput-boolean v2, v0, LZi0;->j:Z

    goto :goto_6

    :cond_b
    move/from16 v20, v2

    const/4 v2, 0x1

    const/16 v6, 0xb3

    if-ne v9, v6, :cond_c

    iput-boolean v2, v5, LYi0;->a:Z

    :cond_c
    :goto_5
    sget-object v2, LYi0;->e:[B

    const/4 v6, 0x0

    const/4 v15, 0x3

    invoke-virtual {v5, v6, v2, v15}, LYi0;->a(I[BI)V

    goto :goto_6

    :cond_d
    move/from16 v20, v2

    :goto_6
    if-eqz v8, :cond_10

    if-lez v11, :cond_e

    invoke-virtual {v8, v1, v3, v4}, LCO0;->a(I[BI)V

    const/4 v6, 0x0

    goto :goto_7

    :cond_e
    neg-int v6, v11

    :goto_7
    invoke-virtual {v8, v6}, LCO0;->e(I)Z

    move-result v1

    if-eqz v1, :cond_f

    iget-object v1, v8, LCO0;->f:Ljava/lang/Object;

    check-cast v1, [B

    iget v2, v8, LCO0;->e:I

    invoke-static {v2, v1}, Lfk0;->u0(I[B)I

    move-result v1

    iget-object v2, v0, LZi0;->d:Landroidx/media3/common/util/ParsableByteArray;

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v6, v8, LCO0;->f:Ljava/lang/Object;

    check-cast v6, [B

    invoke-virtual {v5, v6, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    iget-object v1, v0, LZi0;->c:LLk2;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LLk2;

    iget-wide v5, v0, LZi0;->n:J

    invoke-virtual {v1, v5, v6, v2}, LLk2;->a(JLandroidx/media3/common/util/ParsableByteArray;)V

    :cond_f
    const/16 v1, 0xb2

    if-ne v9, v1, :cond_10

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    add-int/lit8 v2, v4, 0x2

    aget-byte v1, v1, v2

    const/4 v2, 0x1

    if-ne v1, v2, :cond_11

    invoke-virtual {v8, v9}, LCO0;->g(I)V

    goto :goto_8

    :cond_10
    const/4 v2, 0x1

    :cond_11
    :goto_8
    if-eqz v9, :cond_14

    const/16 v6, 0xb3

    if-ne v9, v6, :cond_12

    goto :goto_9

    :cond_12
    const/16 v1, 0xb8

    if-ne v9, v1, :cond_13

    iput-boolean v2, v0, LZi0;->o:Z

    :cond_13
    const/4 v6, 0x0

    goto/16 :goto_e

    :cond_14
    :goto_9
    sub-int v26, v20, v4

    iget-boolean v1, v0, LZi0;->p:Z

    const-wide v4, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v1, :cond_15

    iget-boolean v1, v0, LZi0;->j:Z

    if-eqz v1, :cond_15

    iget-wide v1, v0, LZi0;->n:J

    cmp-long v6, v1, v4

    if-eqz v6, :cond_15

    iget-boolean v6, v0, LZi0;->o:Z

    iget-wide v11, v0, LZi0;->h:J

    iget-wide v13, v0, LZi0;->m:J

    sub-long/2addr v11, v13

    long-to-int v8, v11

    sub-int v25, v8, v26

    iget-object v8, v0, LZi0;->b:LYc2;

    const/16 v27, 0x0

    move-wide/from16 v22, v1

    move/from16 v24, v6

    move-object/from16 v21, v8

    invoke-interface/range {v21 .. v27}, LYc2;->a(JIIILXc2;)V

    :cond_15
    move/from16 v2, v26

    iget-boolean v1, v0, LZi0;->i:Z

    if-eqz v1, :cond_17

    iget-boolean v1, v0, LZi0;->p:Z

    if-eqz v1, :cond_16

    goto :goto_a

    :cond_16
    const/4 v2, 0x1

    const/4 v6, 0x0

    goto :goto_c

    :cond_17
    :goto_a
    iget-wide v11, v0, LZi0;->h:J

    int-to-long v1, v2

    sub-long/2addr v11, v1

    iput-wide v11, v0, LZi0;->m:J

    iget-wide v1, v0, LZi0;->l:J

    cmp-long v6, v1, v4

    if-eqz v6, :cond_18

    goto :goto_b

    :cond_18
    iget-wide v1, v0, LZi0;->n:J

    cmp-long v6, v1, v4

    if-eqz v6, :cond_19

    iget-wide v11, v0, LZi0;->k:J

    add-long/2addr v1, v11

    goto :goto_b

    :cond_19
    move-wide v1, v4

    :goto_b
    iput-wide v1, v0, LZi0;->n:J

    const/4 v6, 0x0

    iput-boolean v6, v0, LZi0;->o:Z

    iput-wide v4, v0, LZi0;->l:J

    const/4 v2, 0x1

    iput-boolean v2, v0, LZi0;->i:Z

    :goto_c
    if-nez v9, :cond_1a

    move v14, v2

    goto :goto_d

    :cond_1a
    move v14, v6

    :goto_d
    iput-boolean v14, v0, LZi0;->p:Z

    :goto_e
    move v1, v10

    move/from16 v2, v20

    goto/16 :goto_0
.end method

.method public final c()V
    .locals 4

    iget-object v0, p0, LZi0;->f:[Z

    invoke-static {v0}, Lfk0;->k([Z)V

    iget-object v0, p0, LZi0;->g:LYi0;

    const/4 v1, 0x0

    iput-boolean v1, v0, LYi0;->a:Z

    iput v1, v0, LYi0;->b:I

    iput v1, v0, LYi0;->c:I

    iget-object v0, p0, LZi0;->e:LCO0;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LCO0;->f()V

    :cond_0
    const-wide/16 v2, 0x0

    iput-wide v2, p0, LZi0;->h:J

    iput-boolean v1, p0, LZi0;->i:Z

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LZi0;->l:J

    iput-wide v0, p0, LZi0;->n:J

    return-void
.end method

.method public final d(Z)V
    .locals 8

    iget-object v0, p0, LZi0;->b:LYc2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_0

    iget-boolean v4, p0, LZi0;->o:Z

    iget-wide v0, p0, LZi0;->h:J

    iget-wide v2, p0, LZi0;->m:J

    sub-long/2addr v0, v2

    long-to-int v5, v0

    iget-object v1, p0, LZi0;->b:LYc2;

    iget-wide v2, p0, LZi0;->n:J

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-interface/range {v1 .. v7}, LYc2;->a(JIIILXc2;)V

    :cond_0
    return-void
.end method

.method public final e(Lr50;LUL;)V
    .locals 2

    invoke-virtual {p2}, LUL;->b()V

    invoke-virtual {p2}, LUL;->c()V

    iget-object v0, p2, LUL;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, LZi0;->a:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget v0, p2, LUL;->c:I

    const/4 v1, 0x2

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object v0

    iput-object v0, p0, LZi0;->b:LYc2;

    iget-object v0, p0, LZi0;->c:LLk2;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, LLk2;->b(Lr50;LUL;)V

    :cond_0
    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, LZi0;->l:J

    return-void
.end method
