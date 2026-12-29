.class public final Lv21;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:J

.field public final b:Landroidx/media3/common/util/ParsableByteArray;

.field public final c:LC21;

.field public final d:Lxf0;

.field public final e:Lsr2;

.field public final f:LeU;

.field public g:Lr50;

.field public h:LYc2;

.field public i:LYc2;

.field public j:I

.field public k:Landroidx/media3/common/Metadata;

.field public l:J

.field public m:J

.field public n:J

.field public o:I

.field public p:LZO1;

.field public q:Z

.field public r:Z

.field public s:J


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(I)V
    .locals 2

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    .line 1
    invoke-direct {p0, v0, v1}, Lv21;-><init>(J)V

    return-void
.end method

.method public constructor <init>(J)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-wide p1, p0, Lv21;->a:J

    .line 4
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/16 p2, 0xa

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, Lv21;->b:Landroidx/media3/common/util/ParsableByteArray;

    .line 5
    new-instance p1, LC21;

    .line 6
    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    .line 7
    iput-object p1, p0, Lv21;->c:LC21;

    .line 8
    new-instance p1, Lxf0;

    invoke-direct {p1}, Lxf0;-><init>()V

    iput-object p1, p0, Lv21;->d:Lxf0;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 9
    iput-wide p1, p0, Lv21;->l:J

    .line 10
    new-instance p1, Lsr2;

    const/16 p2, 0x11

    invoke-direct {p1, p2}, Lsr2;-><init>(I)V

    iput-object p1, p0, Lv21;->e:Lsr2;

    .line 11
    new-instance p1, LeU;

    invoke-direct {p1}, LeU;-><init>()V

    iput-object p1, p0, Lv21;->f:LeU;

    .line 12
    iput-object p1, p0, Lv21;->i:LYc2;

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 57

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lv21;->h:LYc2;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, Lv21;->g:Lr50;

    invoke-static {v2}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget v2, v0, Lv21;->j:I

    const/4 v6, 0x0

    iget-object v7, v0, Lv21;->c:LC21;

    if-nez v2, :cond_0

    :try_start_0
    invoke-virtual {v0, v1, v6}, Lv21;->f(Lp50;Z)Z
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 v6, -0x1

    const/4 v13, -0x1

    const-wide/32 v16, 0xf4240

    goto/16 :goto_2a

    :cond_0
    :goto_0
    iget-object v2, v0, Lv21;->p:LZO1;

    iget-object v8, v0, Lv21;->b:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v9, 0x1

    if-nez v2, :cond_30

    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    iget v14, v7, LC21;->b:I

    invoke-direct {v2, v14}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v14

    iget v15, v7, LC21;->b:I

    invoke-interface {v1, v6, v14, v15}, Lp50;->d(I[BI)V

    iget v14, v7, LC21;->a:I

    and-int/2addr v14, v9

    const/16 v15, 0x24

    const-wide/32 v16, 0xf4240

    const/16 v3, 0x15

    if-eqz v14, :cond_2

    iget v4, v7, LC21;->d:I

    if-eq v4, v9, :cond_1

    move v4, v15

    goto :goto_2

    :cond_1
    :goto_1
    move v4, v3

    goto :goto_2

    :cond_2
    iget v4, v7, LC21;->d:I

    if-eq v4, v9, :cond_3

    goto :goto_1

    :cond_3
    const/16 v4, 0xd

    :goto_2
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v14

    const-wide/16 v18, 0x0

    add-int/lit8 v12, v4, 0x4

    const v13, 0x496e666f

    move/from16 p2, v6

    const v6, 0x56425249

    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    const v10, 0x58696e67

    if-lt v14, v12, :cond_4

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    if-eq v4, v10, :cond_6

    if-ne v4, v13, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v4

    const/16 v11, 0x28

    if-lt v4, v11, :cond_5

    invoke-virtual {v2, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    if-ne v4, v6, :cond_5

    move v4, v6

    goto :goto_3

    :cond_5
    move/from16 v4, p2

    :cond_6
    :goto_3
    iget-object v12, v0, Lv21;->d:Lxf0;

    const-wide/16 v22, -0x1

    if-eq v4, v13, :cond_7

    if-eq v4, v6, :cond_8

    if-eq v4, v10, :cond_7

    invoke-interface {v1}, Lp50;->b()V

    move-object/from16 v33, v12

    const/16 v34, 0x0

    goto/16 :goto_1c

    :cond_7
    move-object/from16 v33, v12

    goto/16 :goto_c

    :cond_8
    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v3

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v24

    const/16 v6, 0xa

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    if-gtz v6, :cond_9

    move-object/from16 v33, v12

    :goto_4
    const/16 v34, 0x0

    goto/16 :goto_a

    :cond_9
    iget v10, v7, LC21;->c:I

    int-to-long v5, v6

    const/16 v15, 0x7d00

    if-lt v10, v15, :cond_a

    const/16 v15, 0x480

    :goto_5
    move-object/from16 v33, v12

    goto :goto_6

    :cond_a
    const/16 v15, 0x240

    goto :goto_5

    :goto_6
    int-to-long v11, v15

    mul-long v28, v11, v16

    int-to-long v10, v10

    move-wide/from16 v26, v5

    move-wide/from16 v30, v10

    invoke-static/range {v26 .. v31}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v37

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v5

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v6

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v10

    const/4 v11, 0x2

    invoke-virtual {v2, v11}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    iget v12, v7, LC21;->b:I

    int-to-long v13, v12

    add-long v13, v24, v13

    new-array v12, v5, [J

    new-array v15, v5, [J

    move-wide/from16 v55, v24

    move/from16 v25, v10

    move-wide/from16 v9, v55

    move/from16 v11, p2

    :goto_7
    if-ge v11, v5, :cond_f

    int-to-long v0, v11

    mul-long v0, v0, v37

    move-wide/from16 v29, v0

    int-to-long v0, v5

    div-long v0, v29, v0

    aput-wide v0, v12, v11

    invoke-static {v9, v10, v13, v14}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v0

    aput-wide v0, v15, v11

    move/from16 v0, v25

    const/4 v1, 0x1

    if-eq v0, v1, :cond_e

    const/4 v1, 0x2

    if-eq v0, v1, :cond_d

    const/4 v1, 0x3

    if-eq v0, v1, :cond_c

    const/4 v1, 0x4

    if-eq v0, v1, :cond_b

    goto :goto_4

    :cond_b
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v25

    :goto_8
    move/from16 v1, v25

    move/from16 v25, v0

    goto :goto_9

    :cond_c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v25

    goto :goto_8

    :cond_d
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v25

    goto :goto_8

    :cond_e
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v25

    goto :goto_8

    :goto_9
    int-to-long v0, v1

    move-wide/from16 v29, v0

    int-to-long v0, v6

    mul-long v0, v0, v29

    add-long/2addr v9, v0

    add-int/lit8 v11, v11, 0x1

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    goto :goto_7

    :cond_f
    cmp-long v0, v3, v22

    if-eqz v0, :cond_10

    cmp-long v0, v3, v9

    if-eqz v0, :cond_10

    const-string v0, "VBRI data size mismatch: "

    const-string v1, ", "

    invoke-static {v3, v4, v0, v1}, LMm1;->v(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "VbriSeeker"

    invoke-static {v1, v0}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_10
    new-instance v34, LTl2;

    iget v0, v7, LC21;->e:I

    move/from16 v41, v0

    move-wide/from16 v39, v9

    move-object/from16 v35, v12

    move-object/from16 v36, v15

    invoke-direct/range {v34 .. v41}, LTl2;-><init>([J[JJJI)V

    :goto_a
    iget v0, v7, LC21;->b:I

    move-object/from16 v1, p1

    invoke-interface {v1, v0}, Lp50;->i(I)V

    :goto_b
    move-object/from16 v0, p0

    goto/16 :goto_1c

    :goto_c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v0

    and-int/lit8 v5, v0, 0x1

    if-eqz v5, :cond_11

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v13

    goto :goto_d

    :cond_11
    const/4 v13, -0x1

    :goto_d
    and-int/lit8 v5, v0, 0x2

    if-eqz v5, :cond_12

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v5

    move-wide/from16 v41, v5

    goto :goto_e

    :cond_12
    move-wide/from16 v41, v22

    :goto_e
    and-int/lit8 v5, v0, 0x4

    const/4 v15, 0x4

    if-ne v5, v15, :cond_14

    const/16 v5, 0x64

    new-array v6, v5, [J

    move/from16 v9, p2

    :goto_f
    if-ge v9, v5, :cond_13

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v11

    int-to-long v11, v11

    aput-wide v11, v6, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_f

    :cond_13
    move-object/from16 v43, v6

    goto :goto_10

    :cond_14
    const/16 v43, 0x0

    :goto_10
    and-int/lit8 v0, v0, 0x8

    if-eqz v0, :cond_15

    const/4 v15, 0x4

    invoke-virtual {v2, v15}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_15
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    const/16 v5, 0x18

    if-lt v0, v5, :cond_16

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v0

    const v2, 0xfff000

    and-int/2addr v2, v0

    shr-int/lit8 v2, v2, 0xc

    and-int/lit16 v0, v0, 0xfff

    goto :goto_11

    :cond_16
    const/4 v0, -0x1

    const/4 v2, -0x1

    :goto_11
    int-to-long v5, v13

    iget v3, v7, LC21;->b:I

    iget v9, v7, LC21;->c:I

    iget v11, v7, LC21;->e:I

    iget v12, v7, LC21;->f:I

    move-object/from16 v14, v33

    iget v13, v14, Lxf0;->a:I

    const/4 v15, -0x1

    if-eq v13, v15, :cond_17

    iget v13, v14, Lxf0;->b:I

    if-eq v13, v15, :cond_17

    goto :goto_12

    :cond_17
    if-eq v2, v15, :cond_18

    if-eq v0, v15, :cond_18

    iput v2, v14, Lxf0;->a:I

    iput v0, v14, Lxf0;->b:I

    :cond_18
    :goto_12
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v45

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v25

    cmp-long v0, v25, v22

    if-eqz v0, :cond_1a

    cmp-long v0, v41, v22

    if-eqz v0, :cond_1a

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v25

    move-object/from16 v33, v14

    add-long v13, v45, v41

    cmp-long v0, v25, v13

    if-eqz v0, :cond_19

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Data size mismatch between stream ("

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move/from16 v40, v11

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v10

    invoke-virtual {v0, v10, v11}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v10, ") and Xing frame ("

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v13, v14}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v10, "), using Xing value."

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v10, "Mp3Extractor"

    invoke-static {v10, v0}, Landroidx/media3/common/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_13

    :cond_19
    move/from16 v40, v11

    goto :goto_13

    :cond_1a
    move/from16 v40, v11

    move-object/from16 v33, v14

    :goto_13
    iget v0, v7, LC21;->b:I

    invoke-interface {v1, v0}, Lp50;->i(I)V

    const-wide/16 v10, 0x1

    const v2, 0x58696e67

    if-ne v4, v2, :cond_21

    cmp-long v0, v5, v22

    if-eqz v0, :cond_1c

    cmp-long v0, v5, v18

    if-nez v0, :cond_1b

    goto :goto_14

    :cond_1b
    int-to-long v12, v12

    mul-long/2addr v5, v12

    sub-long/2addr v5, v10

    invoke-static {v5, v6, v9}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v4

    move-wide/from16 v48, v4

    goto :goto_15

    :cond_1c
    :goto_14
    move-wide/from16 v48, v20

    :goto_15
    cmp-long v0, v48, v20

    if-nez v0, :cond_1e

    :cond_1d
    :goto_16
    const/16 v34, 0x0

    goto/16 :goto_b

    :cond_1e
    cmp-long v0, v41, v22

    if-eqz v0, :cond_1f

    if-nez v43, :cond_20

    :cond_1f
    move/from16 v47, v3

    goto :goto_17

    :cond_20
    new-instance v34, LSv2;

    move/from16 v37, v3

    move-wide/from16 v35, v45

    move-wide/from16 v38, v48

    invoke-direct/range {v34 .. v43}, LSv2;-><init>(JIJIJ[J)V

    goto/16 :goto_b

    :goto_17
    new-instance v44, LSv2;

    const-wide/16 v51, -0x1

    const/16 v53, 0x0

    move/from16 v50, v40

    invoke-direct/range {v44 .. v53}, LSv2;-><init>(JIJIJ[J)V

    move-object/from16 v0, p0

    move-object/from16 v34, v44

    goto :goto_1c

    :cond_21
    move v0, v3

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v2

    cmp-long v4, v5, v22

    if-eqz v4, :cond_23

    cmp-long v4, v5, v18

    if-nez v4, :cond_22

    goto :goto_18

    :cond_22
    int-to-long v12, v12

    mul-long/2addr v12, v5

    sub-long/2addr v12, v10

    invoke-static {v12, v13, v9}, Landroidx/media3/common/util/Util;->sampleCountToDurationUs(JI)J

    move-result-wide v9

    move-wide/from16 v38, v9

    goto :goto_19

    :cond_23
    :goto_18
    move-wide/from16 v38, v20

    :goto_19
    cmp-long v4, v38, v20

    if-nez v4, :cond_24

    goto :goto_16

    :cond_24
    cmp-long v4, v41, v22

    if-eqz v4, :cond_25

    add-long v2, v45, v41

    int-to-long v9, v0

    sub-long v41, v41, v9

    :goto_1a
    move-wide/from16 v48, v2

    move-wide/from16 v34, v41

    goto :goto_1b

    :cond_25
    cmp-long v4, v2, v22

    if-eqz v4, :cond_1d

    sub-long v9, v2, v45

    int-to-long v11, v0

    sub-long v41, v9, v11

    goto :goto_1a

    :goto_1b
    sget-object v40, Ljava/math/RoundingMode;->HALF_UP:Ljava/math/RoundingMode;

    const-wide/32 v36, 0x7a1200

    invoke-static/range {v34 .. v40}, Landroidx/media3/common/util/Util;->scaleLargeValue(JJJLjava/math/RoundingMode;)J

    move-result-wide v2

    move-wide/from16 v9, v34

    move-object/from16 v4, v40

    invoke-static {v2, v3}, LUv2;->q(J)I

    move-result v50

    invoke-static {v9, v10, v5, v6, v4}, LR81;->v(JJLjava/math/RoundingMode;)J

    move-result-wide v2

    invoke-static {v2, v3}, LUv2;->q(J)I

    move-result v51

    new-instance v47, LHD;

    int-to-long v2, v0

    add-long v52, v45, v2

    const/16 v54, 0x0

    invoke-direct/range {v47 .. v54}, LHD;-><init>(JIIJZ)V

    move-object/from16 v0, p0

    move-object/from16 v34, v47

    :goto_1c
    iget-object v2, v0, Lv21;->k:Landroidx/media3/common/Metadata;

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v3

    if-eqz v2, :cond_2a

    invoke-virtual {v2}, Landroidx/media3/common/Metadata;->length()I

    move-result v5

    move/from16 v6, p2

    :goto_1d
    if-ge v6, v5, :cond_2a

    invoke-virtual {v2, v6}, Landroidx/media3/common/Metadata;->get(I)Landroidx/media3/common/Metadata$Entry;

    move-result-object v9

    instance-of v10, v9, LE01;

    if-eqz v10, :cond_29

    check-cast v9, LE01;

    if-eqz v2, :cond_27

    invoke-virtual {v2}, Landroidx/media3/common/Metadata;->length()I

    move-result v5

    const/4 v6, 0x0

    move v10, v6

    :goto_1e
    if-ge v10, v5, :cond_27

    invoke-virtual {v2, v10}, Landroidx/media3/common/Metadata;->get(I)Landroidx/media3/common/Metadata$Entry;

    move-result-object v11

    instance-of v12, v11, LG82;

    if-eqz v12, :cond_26

    check-cast v11, LG82;

    iget-object v12, v11, LCq0;->a:Ljava/lang/String;

    const-string v13, "TLEN"

    invoke-virtual {v12, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_26

    iget-object v2, v11, LG82;->c:Lns0;

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v5

    invoke-static {v5, v6}, Landroidx/media3/common/util/Util;->msToUs(J)J

    move-result-wide v5

    goto :goto_1f

    :cond_26
    add-int/lit8 v10, v10, 0x1

    goto :goto_1e

    :cond_27
    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    :goto_1f
    iget-object v2, v9, LE01;->e:[I

    array-length v2, v2

    add-int/lit8 v10, v2, 0x1

    new-array v11, v10, [J

    new-array v10, v10, [J

    aput-wide v3, v11, p2

    aput-wide v18, v10, p2

    move-wide v12, v3

    move-wide/from16 v22, v18

    const/4 v3, 0x1

    :goto_20
    if-gt v3, v2, :cond_28

    iget v4, v9, LE01;->c:I

    iget-object v14, v9, LE01;->e:[I

    add-int/lit8 v25, v3, -0x1

    aget v14, v14, v25

    add-int/2addr v4, v14

    move v14, v2

    move/from16 v26, v3

    int-to-long v2, v4

    add-long/2addr v12, v2

    iget v2, v9, LE01;->d:I

    iget-object v3, v9, LE01;->f:[I

    aget v3, v3, v25

    add-int/2addr v2, v3

    int-to-long v2, v2

    add-long v22, v22, v2

    aput-wide v12, v11, v26

    aput-wide v22, v10, v26

    add-int/lit8 v3, v26, 0x1

    move v2, v14

    goto :goto_20

    :cond_28
    new-instance v2, LF01;

    invoke-direct {v2, v11, v10, v5, v6}, LF01;-><init>([J[JJ)V

    goto :goto_21

    :cond_29
    add-int/lit8 v6, v6, 0x1

    goto :goto_1d

    :cond_2a
    const/4 v2, 0x0

    :goto_21
    iget-boolean v3, v0, Lv21;->q:Z

    if-eqz v3, :cond_2b

    new-instance v2, LYO1;

    move-wide/from16 v3, v20

    invoke-direct {v2, v3, v4}, Lgl;-><init>(J)V

    goto :goto_23

    :cond_2b
    if-eqz v2, :cond_2c

    move-object v11, v2

    goto :goto_22

    :cond_2c
    if-eqz v34, :cond_2d

    move-object/from16 v11, v34

    goto :goto_22

    :cond_2d
    const/4 v11, 0x0

    :goto_22
    if-eqz v11, :cond_2e

    invoke-interface {v11}, LVO1;->g()Z

    move-object v2, v11

    goto :goto_23

    :cond_2e
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    move/from16 v3, p2

    const/4 v4, 0x4

    invoke-interface {v1, v3, v2, v4}, Lp50;->d(I[BI)V

    invoke-virtual {v8, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    invoke-virtual {v7, v2}, LC21;->a(I)Z

    new-instance v25, LHD;

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v26

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v30

    iget v2, v7, LC21;->e:I

    iget v3, v7, LC21;->b:I

    const/16 v32, 0x0

    move/from16 v28, v2

    move/from16 v29, v3

    invoke-direct/range {v25 .. v32}, LHD;-><init>(JIIJZ)V

    move-object/from16 v2, v25

    :goto_23
    iput-object v2, v0, Lv21;->p:LZO1;

    iget-object v3, v0, Lv21;->g:Lr50;

    invoke-interface {v3, v2}, Lr50;->h(LVO1;)V

    new-instance v2, Landroidx/media3/common/Format$Builder;

    invoke-direct {v2}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v3, v7, LC21;->g:Ljava/io/Serializable;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    const/16 v3, 0x1000

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setMaxInputSize(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v3, v7, LC21;->d:I

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v3, v7, LC21;->c:I

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move-object/from16 v14, v33

    iget v3, v14, Lxf0;->a:I

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setEncoderDelay(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v3, v14, Lxf0;->b:I

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setEncoderPadding(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget-object v3, v0, Lv21;->k:Landroidx/media3/common/Metadata;

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget-object v3, v0, Lv21;->p:LZO1;

    invoke-interface {v3}, LZO1;->j()I

    move-result v3

    const v4, -0x7fffffff

    if-eq v3, v4, :cond_2f

    iget-object v3, v0, Lv21;->p:LZO1;

    invoke-interface {v3}, LZO1;->j()I

    move-result v3

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    :cond_2f
    iget-object v3, v0, Lv21;->i:LYc2;

    invoke-virtual {v2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    invoke-interface {v3, v2}, LYc2;->c(Landroidx/media3/common/Format;)V

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v2

    iput-wide v2, v0, Lv21;->n:J

    goto :goto_24

    :cond_30
    const-wide/32 v16, 0xf4240

    const-wide/16 v18, 0x0

    iget-wide v2, v0, Lv21;->n:J

    cmp-long v2, v2, v18

    if-eqz v2, :cond_31

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v2

    iget-wide v4, v0, Lv21;->n:J

    cmp-long v6, v2, v4

    if-gez v6, :cond_31

    sub-long/2addr v4, v2

    long-to-int v2, v4

    invoke-interface {v1, v2}, Lp50;->i(I)V

    :cond_31
    :goto_24
    iget v2, v0, Lv21;->o:I

    if-nez v2, :cond_35

    invoke-interface {v1}, Lp50;->b()V

    invoke-virtual/range {p0 .. p1}, Lv21;->d(Lp50;)Z

    move-result v2

    if-eqz v2, :cond_32

    goto/16 :goto_29

    :cond_32
    const/4 v3, 0x0

    invoke-virtual {v8, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    iget v3, v0, Lv21;->j:I

    int-to-long v3, v3

    const v5, -0x1f400

    and-int/2addr v5, v2

    int-to-long v5, v5

    const-wide/32 v8, -0x1f400

    and-long/2addr v3, v8

    cmp-long v3, v5, v3

    if-nez v3, :cond_37

    invoke-static {v2}, LGz0;->O(I)I

    move-result v3

    const/4 v13, -0x1

    if-ne v3, v13, :cond_33

    const/4 v2, 0x1

    const/4 v3, 0x0

    goto :goto_25

    :cond_33
    invoke-virtual {v7, v2}, LC21;->a(I)Z

    iget-wide v2, v0, Lv21;->l:J

    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v2, v20

    if-nez v2, :cond_34

    iget-object v2, v0, Lv21;->p:LZO1;

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v3

    invoke-interface {v2, v3, v4}, LZO1;->h(J)J

    move-result-wide v2

    iput-wide v2, v0, Lv21;->l:J

    iget-wide v2, v0, Lv21;->a:J

    cmp-long v4, v2, v20

    if-eqz v4, :cond_34

    iget-object v4, v0, Lv21;->p:LZO1;

    move-wide/from16 v5, v18

    invoke-interface {v4, v5, v6}, LZO1;->h(J)J

    move-result-wide v4

    iget-wide v8, v0, Lv21;->l:J

    sub-long/2addr v2, v4

    add-long/2addr v2, v8

    iput-wide v2, v0, Lv21;->l:J

    :cond_34
    iget v2, v7, LC21;->b:I

    iput v2, v0, Lv21;->o:I

    iget-object v2, v0, Lv21;->p:LZO1;

    instance-of v3, v2, LEu0;

    if-eqz v3, :cond_35

    check-cast v2, LEu0;

    iget-wide v3, v0, Lv21;->m:J

    iget v5, v7, LC21;->f:I

    int-to-long v5, v5

    add-long/2addr v3, v5

    iget-wide v5, v0, Lv21;->l:J

    mul-long v3, v3, v16

    iget v8, v7, LC21;->c:I

    int-to-long v8, v8

    div-long/2addr v3, v8

    add-long/2addr v3, v5

    invoke-interface {v1}, Lp50;->getPosition()J

    invoke-virtual {v2, v3, v4}, LEu0;->a(J)Z

    move-result v3

    if-eqz v3, :cond_36

    iget-boolean v3, v0, Lv21;->r:Z

    if-eqz v3, :cond_35

    iget-wide v3, v0, Lv21;->s:J

    invoke-virtual {v2, v3, v4}, LEu0;->a(J)Z

    move-result v2

    if-eqz v2, :cond_35

    const/4 v3, 0x0

    iput-boolean v3, v0, Lv21;->r:Z

    iget-object v2, v0, Lv21;->h:LYc2;

    iput-object v2, v0, Lv21;->i:LYc2;

    :cond_35
    const/4 v2, 0x1

    goto :goto_28

    :cond_36
    const/4 v1, 0x0

    throw v1

    :cond_37
    const/4 v3, 0x0

    const/4 v2, 0x1

    :goto_25
    invoke-interface {v1, v2}, Lp50;->i(I)V

    iput v3, v0, Lv21;->j:I

    :goto_26
    const/4 v6, 0x0

    :goto_27
    const/4 v13, -0x1

    goto :goto_2a

    :goto_28
    iget-object v3, v0, Lv21;->i:LYc2;

    iget v4, v0, Lv21;->o:I

    invoke-interface {v3, v1, v4, v2}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result v1

    const/4 v13, -0x1

    if-ne v1, v13, :cond_38

    :goto_29
    const/4 v6, -0x1

    goto :goto_27

    :cond_38
    iget v2, v0, Lv21;->o:I

    sub-int/2addr v2, v1

    iput v2, v0, Lv21;->o:I

    if-lez v2, :cond_39

    goto :goto_26

    :cond_39
    iget-object v1, v0, Lv21;->i:LYc2;

    iget-wide v2, v0, Lv21;->m:J

    iget-wide v4, v0, Lv21;->l:J

    mul-long v2, v2, v16

    iget v6, v7, LC21;->c:I

    int-to-long v8, v6

    div-long/2addr v2, v8

    add-long v19, v2, v4

    iget v2, v7, LC21;->b:I

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v21, 0x1

    move-object/from16 v18, v1

    move/from16 v22, v2

    invoke-interface/range {v18 .. v24}, LYc2;->a(JIIILXc2;)V

    iget-wide v1, v0, Lv21;->m:J

    iget v3, v7, LC21;->f:I

    int-to-long v3, v3

    add-long/2addr v1, v3

    iput-wide v1, v0, Lv21;->m:J

    const/4 v3, 0x0

    iput v3, v0, Lv21;->o:I

    move v6, v3

    goto :goto_27

    :goto_2a
    if-ne v6, v13, :cond_3a

    iget-object v1, v0, Lv21;->p:LZO1;

    instance-of v2, v1, LEu0;

    if-eqz v2, :cond_3a

    iget-wide v2, v0, Lv21;->m:J

    iget-wide v4, v0, Lv21;->l:J

    mul-long v2, v2, v16

    iget v7, v7, LC21;->c:I

    int-to-long v7, v7

    div-long/2addr v2, v7

    add-long/2addr v2, v4

    invoke-interface {v1}, LVO1;->k()J

    move-result-wide v4

    cmp-long v1, v4, v2

    if-eqz v1, :cond_3a

    iget-object v1, v0, Lv21;->p:LZO1;

    move-object v2, v1

    check-cast v2, LEu0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v2, v0, Lv21;->g:Lr50;

    invoke-interface {v2, v1}, Lr50;->h(LVO1;)V

    :cond_3a
    return v6
.end method

.method public final b(Lp50;)Z
    .locals 1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lv21;->f(Lp50;Z)Z

    move-result p1

    return p1
.end method

.method public final c(JJ)V
    .locals 2

    const/4 p1, 0x0

    iput p1, p0, Lv21;->j:I

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lv21;->l:J

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lv21;->m:J

    iput p1, p0, Lv21;->o:I

    iput-wide p3, p0, Lv21;->s:J

    iget-object p1, p0, Lv21;->p:LZO1;

    instance-of p2, p1, LEu0;

    if-eqz p2, :cond_0

    check-cast p1, LEu0;

    invoke-virtual {p1, p3, p4}, LEu0;->a(J)Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    iput-boolean p1, p0, Lv21;->r:Z

    iget-object p1, p0, Lv21;->f:LeU;

    iput-object p1, p0, Lv21;->i:LYc2;

    :cond_0
    return-void
.end method

.method public final d(Lp50;)Z
    .locals 8

    iget-object v0, p0, Lv21;->p:LZO1;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-interface {v0}, LZO1;->f()J

    move-result-wide v2

    const-wide/16 v4, -0x1

    cmp-long v0, v2, v4

    if-eqz v0, :cond_0

    invoke-interface {p1}, Lp50;->e()J

    move-result-wide v4

    const-wide/16 v6, 0x4

    sub-long/2addr v2, v6

    cmp-long v0, v4, v2

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    iget-object v0, p0, Lv21;->b:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    const/4 v2, 0x0

    const/4 v3, 0x4

    invoke-interface {p1, v0, v2, v3, v1}, Lp50;->a([BIIZ)Z

    move-result p1
    :try_end_0
    .catch Ljava/io/EOFException; {:try_start_0 .. :try_end_0} :catch_0

    xor-int/2addr p1, v1

    return p1

    :catch_0
    :goto_0
    return v1
.end method

.method public final f(Lp50;Z)Z
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    if-eqz p2, :cond_0

    const v2, 0x8000

    goto :goto_0

    :cond_0
    const/high16 v2, 0x20000

    :goto_0
    invoke-interface {v1}, Lp50;->b()V

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long v3, v3, v5

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-nez v3, :cond_3

    iget-object v3, v0, Lv21;->e:Lsr2;

    invoke-virtual {v3, v1, v4}, Lsr2;->S(Lp50;Lzq0;)Landroidx/media3/common/Metadata;

    move-result-object v3

    iput-object v3, v0, Lv21;->k:Landroidx/media3/common/Metadata;

    if-eqz v3, :cond_1

    iget-object v6, v0, Lv21;->d:Lxf0;

    invoke-virtual {v6, v3}, Lxf0;->b(Landroidx/media3/common/Metadata;)V

    :cond_1
    invoke-interface {v1}, Lp50;->e()J

    move-result-wide v6

    long-to-int v3, v6

    if-nez p2, :cond_2

    invoke-interface {v1, v3}, Lp50;->i(I)V

    :cond_2
    move v6, v5

    :goto_1
    move v7, v6

    move v8, v7

    goto :goto_2

    :cond_3
    move v3, v5

    move v6, v3

    goto :goto_1

    :goto_2
    invoke-virtual/range {p0 .. p1}, Lv21;->d(Lp50;)Z

    move-result v9

    const/4 v10, 0x1

    if-eqz v9, :cond_5

    if-lez v7, :cond_4

    goto :goto_4

    :cond_4
    new-instance v1, Ljava/io/EOFException;

    invoke-direct {v1}, Ljava/io/EOFException;-><init>()V

    throw v1

    :cond_5
    iget-object v9, v0, Lv21;->b:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v9, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v9}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v9

    if-eqz v6, :cond_6

    int-to-long v11, v6

    const v13, -0x1f400

    and-int/2addr v13, v9

    int-to-long v13, v13

    const-wide/32 v15, -0x1f400

    and-long/2addr v11, v15

    cmp-long v11, v13, v11

    if-nez v11, :cond_7

    :cond_6
    invoke-static {v9}, LGz0;->O(I)I

    move-result v11

    const/4 v12, -0x1

    if-ne v11, v12, :cond_b

    :cond_7
    add-int/lit8 v6, v8, 0x1

    if-ne v8, v2, :cond_9

    if-eqz p2, :cond_8

    return v5

    :cond_8
    const-string v1, "Searched too many bytes."

    invoke-static {v1, v4}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_9
    if-eqz p2, :cond_a

    invoke-interface {v1}, Lp50;->b()V

    add-int v7, v3, v6

    invoke-interface {v1, v7}, Lp50;->f(I)V

    goto :goto_3

    :cond_a
    invoke-interface {v1, v10}, Lp50;->i(I)V

    :goto_3
    move v7, v5

    move v8, v6

    move v6, v7

    goto :goto_2

    :cond_b
    add-int/lit8 v7, v7, 0x1

    if-ne v7, v10, :cond_c

    iget-object v6, v0, Lv21;->c:LC21;

    invoke-virtual {v6, v9}, LC21;->a(I)Z

    move v6, v9

    goto :goto_6

    :cond_c
    const/4 v9, 0x4

    if-ne v7, v9, :cond_e

    :goto_4
    if-eqz p2, :cond_d

    add-int/2addr v3, v8

    invoke-interface {v1, v3}, Lp50;->i(I)V

    goto :goto_5

    :cond_d
    invoke-interface {v1}, Lp50;->b()V

    :goto_5
    iput v6, v0, Lv21;->j:I

    return v10

    :cond_e
    :goto_6
    add-int/lit8 v11, v11, -0x4

    invoke-interface {v1, v11}, Lp50;->f(I)V

    goto :goto_2
.end method

.method public final l(Lr50;)V
    .locals 2

    iput-object p1, p0, Lv21;->g:Lr50;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-interface {p1, v0, v1}, Lr50;->n(II)LYc2;

    move-result-object p1

    iput-object p1, p0, Lv21;->h:LYc2;

    iput-object p1, p0, Lv21;->i:LYc2;

    iget-object p1, p0, Lv21;->g:Lr50;

    invoke-interface {p1}, Lr50;->k()V

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
