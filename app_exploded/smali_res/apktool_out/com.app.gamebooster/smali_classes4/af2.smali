.class public final Laf2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:I

.field public final b:I

.field public final c:I

.field public final d:Ljava/util/List;

.field public final e:Landroidx/media3/common/util/ParsableByteArray;

.field public final f:Landroid/util/SparseIntArray;

.field public final g:Lcf2;

.field public final h:LRP;

.field public final i:Landroid/util/SparseArray;

.field public final j:Landroid/util/SparseBooleanArray;

.field public final k:Landroid/util/SparseBooleanArray;

.field public final l:Lgv1;

.field public m:LC80;

.field public n:Lr50;

.field public o:I

.field public p:Z

.field public q:Z

.field public r:Z

.field public s:Ldf2;

.field public t:I

.field public u:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(IILRP;Landroidx/media3/common/util/TimestampAdjuster;LpQ;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {p5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p5

    check-cast p5, Lcf2;

    iput-object p5, p0, Laf2;->g:Lcf2;

    const v0, 0x1b8a0

    iput v0, p0, Laf2;->c:I

    iput p1, p0, Laf2;->a:I

    iput p2, p0, Laf2;->b:I

    iput-object p3, p0, Laf2;->h:LRP;

    const/4 p2, 0x1

    if-eq p1, p2, :cond_1

    const/4 p2, 0x2

    if-ne p1, p2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Laf2;->d:Ljava/util/List;

    invoke-virtual {p1, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    :goto_0
    invoke-static {p4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, Laf2;->d:Ljava/util/List;

    :goto_1
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/16 p2, 0x24b8

    new-array p2, p2, [B

    const/4 p3, 0x0

    invoke-direct {p1, p2, p3}, Landroidx/media3/common/util/ParsableByteArray;-><init>([BI)V

    iput-object p1, p0, Laf2;->e:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroid/util/SparseBooleanArray;

    invoke-direct {p1}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object p1, p0, Laf2;->j:Landroid/util/SparseBooleanArray;

    new-instance p2, Landroid/util/SparseBooleanArray;

    invoke-direct {p2}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object p2, p0, Laf2;->k:Landroid/util/SparseBooleanArray;

    new-instance p2, Landroid/util/SparseArray;

    invoke-direct {p2}, Landroid/util/SparseArray;-><init>()V

    iput-object p2, p0, Laf2;->i:Landroid/util/SparseArray;

    new-instance p4, Landroid/util/SparseIntArray;

    invoke-direct {p4}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p4, p0, Laf2;->f:Landroid/util/SparseIntArray;

    new-instance p4, Lgv1;

    const/4 v0, 0x1

    invoke-direct {p4, v0}, Lgv1;-><init>(I)V

    iput-object p4, p0, Laf2;->l:Lgv1;

    sget-object p4, Lr50;->W8:Lq50;

    iput-object p4, p0, Laf2;->n:Lr50;

    const/4 p4, -0x1

    iput p4, p0, Laf2;->u:I

    invoke-virtual {p1}, Landroid/util/SparseBooleanArray;->clear()V

    invoke-virtual {p2}, Landroid/util/SparseArray;->clear()V

    check-cast p5, LpQ;

    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result p4

    move p5, p3

    :goto_2
    if-ge p5, p4, :cond_2

    invoke-virtual {p1, p5}, Landroid/util/SparseArray;->keyAt(I)I

    move-result v0

    invoke-virtual {p1, p5}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldf2;

    invoke-virtual {p2, v0, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    add-int/lit8 p5, p5, 0x1

    goto :goto_2

    :cond_2
    new-instance p1, LJO1;

    new-instance p4, LPH1;

    invoke-direct {p4}, Ljava/lang/Object;-><init>()V

    iput-object p0, p4, LPH1;->b:Ljava/lang/Object;

    new-instance p5, Landroidx/media3/common/util/ParsableBitArray;

    const/4 v0, 0x4

    new-array v0, v0, [B

    invoke-direct {p5, v0}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    iput-object p5, p4, LPH1;->a:Ljava/lang/Object;

    invoke-direct {p1, p4}, LJO1;-><init>(LIO1;)V

    invoke-virtual {p2, p3, p1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    const/4 p1, 0x0

    iput-object p1, p0, Laf2;->s:Ldf2;

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v12

    const/4 v3, 0x1

    const/4 v4, 0x0

    iget v5, v0, Laf2;->a:I

    const/4 v6, 0x2

    if-ne v5, v6, :cond_0

    move/from16 v17, v3

    goto :goto_0

    :cond_0
    move/from16 v17, v4

    :goto_0
    iget-boolean v7, v0, Laf2;->p:Z

    const/16 v8, 0x47

    const-wide/16 v18, -0x1

    if-eqz v7, :cond_15

    cmp-long v7, v12, v18

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    iget-object v11, v0, Laf2;->l:Lgv1;

    if-eqz v7, :cond_10

    if-nez v17, :cond_10

    iget-boolean v7, v11, Lgv1;->c:Z

    if-nez v7, :cond_10

    iget v5, v0, Laf2;->u:I

    iget-object v6, v11, Lgv1;->a:Landroidx/media3/common/util/TimestampAdjuster;

    iget-object v7, v11, Lgv1;->b:Landroidx/media3/common/util/ParsableByteArray;

    if-gtz v5, :cond_1

    invoke-virtual {v11, v1}, Lgv1;->a(Lp50;)V

    return v4

    :cond_1
    iget-boolean v12, v11, Lgv1;->e:Z

    const v13, 0x1b8a0

    if-nez v12, :cond_8

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v14

    int-to-long v12, v13

    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v12

    long-to-int v6, v12

    int-to-long v12, v6

    sub-long/2addr v14, v12

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v12

    cmp-long v12, v12, v14

    if-eqz v12, :cond_2

    iput-wide v14, v2, LE80;->a:J

    return v3

    :cond_2
    invoke-virtual {v7, v6}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-interface {v1}, Lp50;->b()V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-interface {v1, v4, v2, v6}, Lp50;->d(I[BI)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    add-int/lit16 v6, v2, -0xbc

    :goto_1
    if-lt v6, v1, :cond_7

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    const/4 v13, -0x4

    move v14, v4

    :goto_2
    const/4 v15, 0x4

    if-gt v13, v15, :cond_6

    mul-int/lit16 v15, v13, 0xbc

    add-int/2addr v15, v6

    if-lt v15, v1, :cond_4

    if-ge v15, v2, :cond_4

    aget-byte v15, v12, v15

    if-eq v15, v8, :cond_3

    goto :goto_3

    :cond_3
    add-int/2addr v14, v3

    const/4 v15, 0x5

    if-ne v14, v15, :cond_5

    invoke-static {v7, v6, v5}, Lfk0;->g0(Landroidx/media3/common/util/ParsableByteArray;II)J

    move-result-wide v12

    cmp-long v14, v12, v9

    if-eqz v14, :cond_6

    move-wide v9, v12

    goto :goto_4

    :cond_4
    :goto_3
    move v14, v4

    :cond_5
    add-int/lit8 v13, v13, 0x1

    goto :goto_2

    :cond_6
    add-int/lit8 v6, v6, -0x1

    goto :goto_1

    :cond_7
    :goto_4
    iput-wide v9, v11, Lgv1;->g:J

    iput-boolean v3, v11, Lgv1;->e:Z

    return v4

    :cond_8
    iget-wide v14, v11, Lgv1;->g:J

    cmp-long v12, v14, v9

    if-nez v12, :cond_9

    invoke-virtual {v11, v1}, Lgv1;->a(Lp50;)V

    return v4

    :cond_9
    iget-boolean v12, v11, Lgv1;->d:Z

    if-nez v12, :cond_e

    int-to-long v12, v13

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v14

    invoke-static {v12, v13, v14, v15}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v12

    long-to-int v6, v12

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v12

    int-to-long v14, v4

    cmp-long v12, v12, v14

    if-eqz v12, :cond_a

    iput-wide v14, v2, LE80;->a:J

    return v3

    :cond_a
    invoke-virtual {v7, v6}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-interface {v1}, Lp50;->b()V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-interface {v1, v4, v2, v6}, Lp50;->d(I[BI)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    :goto_5
    if-ge v1, v2, :cond_d

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v6

    aget-byte v6, v6, v1

    if-eq v6, v8, :cond_b

    goto :goto_6

    :cond_b
    invoke-static {v7, v1, v5}, Lfk0;->g0(Landroidx/media3/common/util/ParsableByteArray;II)J

    move-result-wide v12

    cmp-long v6, v12, v9

    if-eqz v6, :cond_c

    move-wide v9, v12

    goto :goto_7

    :cond_c
    :goto_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_5

    :cond_d
    :goto_7
    iput-wide v9, v11, Lgv1;->f:J

    iput-boolean v3, v11, Lgv1;->d:Z

    return v4

    :cond_e
    iget-wide v2, v11, Lgv1;->f:J

    cmp-long v5, v2, v9

    if-nez v5, :cond_f

    invoke-virtual {v11, v1}, Lgv1;->a(Lp50;)V

    return v4

    :cond_f
    invoke-virtual {v6, v2, v3}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    move-result-wide v2

    iget-wide v7, v11, Lgv1;->g:J

    invoke-virtual {v6, v7, v8}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestampGreaterThanPreviousTimestamp(J)J

    move-result-wide v5

    sub-long/2addr v5, v2

    iput-wide v5, v11, Lgv1;->h:J

    invoke-virtual {v11, v1}, Lgv1;->a(Lp50;)V

    return v4

    :cond_10
    iget-boolean v7, v0, Laf2;->q:Z

    if-nez v7, :cond_12

    iput-boolean v3, v0, Laf2;->q:Z

    move v14, v6

    iget-wide v6, v11, Lgv1;->h:J

    cmp-long v9, v6, v9

    if-eqz v9, :cond_11

    move v9, v3

    new-instance v3, LC80;

    iget-object v10, v11, Lgv1;->a:Landroidx/media3/common/util/TimestampAdjuster;

    iget v11, v0, Laf2;->u:I

    move v15, v4

    new-instance v4, LeZ;

    const/16 v8, 0xd

    invoke-direct {v4, v8}, LeZ;-><init>(I)V

    move v8, v5

    new-instance v5, Laj;

    iget v9, v0, Laf2;->c:I

    invoke-direct {v5, v11, v10, v9}, Laj;-><init>(ILandroidx/media3/common/util/TimestampAdjuster;I)V

    const-wide/16 v9, 0x1

    add-long/2addr v9, v6

    move/from16 v21, v14

    move v11, v15

    const-wide/16 v14, 0xbc

    const/16 v22, 0x47

    const/16 v16, 0x3ac

    move/from16 v24, v8

    move-wide v8, v9

    move/from16 v23, v11

    const-wide/16 v10, 0x0

    move/from16 v1, v23

    move/from16 v25, v24

    const/16 v20, 0x1

    invoke-direct/range {v3 .. v16}, Lc1;-><init>(LOn;LQn;JJJJJI)V

    iput-object v3, v0, Laf2;->m:LC80;

    iget-object v4, v0, Laf2;->n:Lr50;

    iget-object v3, v3, Lc1;->c:Ljava/lang/Object;

    check-cast v3, LMn;

    invoke-interface {v4, v3}, Lr50;->h(LVO1;)V

    goto :goto_8

    :cond_11
    move/from16 v20, v3

    move v1, v4

    move/from16 v25, v5

    iget-object v3, v0, Laf2;->n:Lr50;

    new-instance v4, Lgl;

    invoke-direct {v4, v6, v7}, Lgl;-><init>(J)V

    invoke-interface {v3, v4}, Lr50;->h(LVO1;)V

    goto :goto_8

    :cond_12
    move/from16 v20, v3

    move v1, v4

    move/from16 v25, v5

    :goto_8
    iget-boolean v3, v0, Laf2;->r:Z

    if-eqz v3, :cond_13

    iput-boolean v1, v0, Laf2;->r:Z

    const-wide/16 v3, 0x0

    invoke-virtual {v0, v3, v4, v3, v4}, Laf2;->c(JJ)V

    invoke-interface/range {p1 .. p1}, Lp50;->getPosition()J

    move-result-wide v5

    cmp-long v5, v5, v3

    if-eqz v5, :cond_13

    iput-wide v3, v2, LE80;->a:J

    return v20

    :cond_13
    iget-object v3, v0, Laf2;->m:LC80;

    if-eqz v3, :cond_14

    iget-object v4, v3, Lc1;->e:Ljava/lang/Object;

    check-cast v4, LNn;

    if-eqz v4, :cond_14

    move-object/from16 v4, p1

    invoke-virtual {v3, v4, v2}, Lc1;->v(Lp50;LE80;)I

    move-result v1

    return v1

    :cond_14
    move-object/from16 v4, p1

    goto :goto_9

    :cond_15
    move/from16 v20, v4

    move-object v4, v1

    move/from16 v1, v20

    move/from16 v20, v3

    move/from16 v25, v5

    :goto_9
    iget-object v2, v0, Laf2;->e:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v5

    rsub-int v5, v5, 0x24b8

    const/16 v6, 0xbc

    if-ge v5, v6, :cond_17

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v5

    if-lez v5, :cond_16

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v7

    invoke-static {v3, v7, v3, v1, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_16
    invoke-virtual {v2, v3, v5}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    :cond_17
    :goto_a
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v5

    iget-object v7, v0, Laf2;->i:Landroid/util/SparseArray;

    if-ge v5, v6, :cond_1c

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    rsub-int v8, v5, 0x24b8

    invoke-interface {v4, v3, v5, v8}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result v8

    const/4 v9, -0x1

    if-ne v8, v9, :cond_1b

    move v4, v1

    :goto_b
    invoke-virtual {v7}, Landroid/util/SparseArray;->size()I

    move-result v1

    if-ge v4, v1, :cond_1a

    invoke-virtual {v7, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ldf2;

    instance-of v2, v1, LHn1;

    if-eqz v2, :cond_19

    check-cast v1, LHn1;

    iget v2, v1, LHn1;->c:I

    const/4 v3, 0x3

    if-ne v2, v3, :cond_19

    iget v2, v1, LHn1;->j:I

    if-ne v2, v9, :cond_19

    if-eqz v17, :cond_18

    iget-object v2, v1, LHn1;->a:LnZ;

    instance-of v2, v2, LZi0;

    if-nez v2, :cond_19

    :cond_18
    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v2}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    move/from16 v3, v20

    invoke-virtual {v1, v3, v2}, LHn1;->a(ILandroidx/media3/common/util/ParsableByteArray;)V

    :cond_19
    add-int/lit8 v4, v4, 0x1

    const/16 v20, 0x1

    goto :goto_b

    :cond_1a
    return v9

    :cond_1b
    add-int/2addr v5, v8

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    const/16 v20, 0x1

    goto :goto_a

    :cond_1c
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v4

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    move v6, v3

    :goto_c
    if-ge v6, v4, :cond_1d

    aget-byte v8, v5, v6

    const/16 v9, 0x47

    if-eq v8, v9, :cond_1d

    add-int/lit8 v6, v6, 0x1

    goto :goto_c

    :cond_1d
    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    add-int/lit16 v5, v6, 0xbc

    const/4 v8, 0x0

    if-le v5, v4, :cond_1f

    iget v4, v0, Laf2;->t:I

    sub-int/2addr v6, v3

    add-int/2addr v6, v4

    iput v6, v0, Laf2;->t:I

    move/from16 v3, v25

    const/4 v14, 0x2

    if-ne v3, v14, :cond_20

    const/16 v4, 0x178

    if-gt v6, v4, :cond_1e

    goto :goto_d

    :cond_1e
    const-string v1, "Cannot find sync byte. Most likely not a Transport Stream."

    invoke-static {v1, v8}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_1f
    move/from16 v3, v25

    const/4 v14, 0x2

    iput v1, v0, Laf2;->t:I

    :cond_20
    :goto_d
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v4

    if-le v5, v4, :cond_21

    return v1

    :cond_21
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    const/high16 v9, 0x800000

    and-int/2addr v9, v6

    if-eqz v9, :cond_22

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    return v1

    :cond_22
    const/high16 v9, 0x400000

    and-int/2addr v9, v6

    if-eqz v9, :cond_23

    const/4 v9, 0x1

    goto :goto_e

    :cond_23
    move v9, v1

    :goto_e
    const v10, 0x1fff00

    and-int/2addr v10, v6

    shr-int/lit8 v10, v10, 0x8

    and-int/lit8 v11, v6, 0x20

    if-eqz v11, :cond_24

    const/4 v11, 0x1

    goto :goto_f

    :cond_24
    move v11, v1

    :goto_f
    and-int/lit8 v15, v6, 0x10

    if-eqz v15, :cond_25

    invoke-virtual {v7, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v7

    move-object v8, v7

    check-cast v8, Ldf2;

    :cond_25
    if-nez v8, :cond_26

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    return v1

    :cond_26
    if-eq v3, v14, :cond_28

    and-int/lit8 v6, v6, 0xf

    add-int/lit8 v7, v6, -0x1

    iget-object v15, v0, Laf2;->f:Landroid/util/SparseIntArray;

    invoke-virtual {v15, v10, v7}, Landroid/util/SparseIntArray;->get(II)I

    move-result v7

    invoke-virtual {v15, v10, v6}, Landroid/util/SparseIntArray;->put(II)V

    if-ne v7, v6, :cond_27

    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    return v1

    :cond_27
    const/16 v20, 0x1

    add-int/lit8 v7, v7, 0x1

    and-int/lit8 v7, v7, 0xf

    if-eq v6, v7, :cond_28

    invoke-interface {v8}, Ldf2;->c()V

    :cond_28
    if-eqz v11, :cond_2a

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v6

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v7

    and-int/lit8 v7, v7, 0x40

    if-eqz v7, :cond_29

    move v7, v14

    goto :goto_10

    :cond_29
    move v7, v1

    :goto_10
    or-int/2addr v9, v7

    const/16 v20, 0x1

    add-int/lit8 v6, v6, -0x1

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_2a
    iget-boolean v6, v0, Laf2;->p:Z

    if-eq v3, v14, :cond_2b

    if-nez v6, :cond_2b

    iget-object v7, v0, Laf2;->k:Landroid/util/SparseBooleanArray;

    invoke-virtual {v7, v10, v1}, Landroid/util/SparseBooleanArray;->get(IZ)Z

    move-result v7

    if-nez v7, :cond_2c

    :cond_2b
    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    invoke-interface {v8, v9, v2}, Ldf2;->a(ILandroidx/media3/common/util/ParsableByteArray;)V

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    :cond_2c
    if-eq v3, v14, :cond_2d

    if-nez v6, :cond_2d

    iget-boolean v3, v0, Laf2;->p:Z

    if-eqz v3, :cond_2d

    cmp-long v3, v12, v18

    if-eqz v3, :cond_2d

    const/4 v3, 0x1

    iput-boolean v3, v0, Laf2;->r:Z

    :cond_2d
    invoke-virtual {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    return v1
.end method

.method public final b(Lp50;)Z
    .locals 6

    iget-object v0, p0, Laf2;->e:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    check-cast p1, LiO;

    const/4 v1, 0x0

    const/16 v2, 0x3ac

    invoke-virtual {p1, v0, v1, v2, v1}, LiO;->a([BIIZ)Z

    move v2, v1

    :goto_0
    const/16 v3, 0xbc

    if-ge v2, v3, :cond_2

    move v3, v1

    :goto_1
    const/4 v4, 0x5

    if-ge v3, v4, :cond_1

    mul-int/lit16 v4, v3, 0xbc

    add-int/2addr v4, v2

    aget-byte v4, v0, v4

    const/16 v5, 0x47

    if-eq v4, v5, :cond_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v2}, LiO;->i(I)V

    const/4 p1, 0x1

    return p1

    :cond_2
    return v1
.end method

.method public final c(JJ)V
    .locals 10

    iget p1, p0, Laf2;->a:I

    const/4 p2, 0x2

    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eq p1, p2, :cond_0

    move p1, v0

    goto :goto_0

    :cond_0
    move p1, v1

    :goto_0
    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object p1, p0, Laf2;->d:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p2

    move v2, v1

    :goto_1
    const-wide/16 v3, 0x0

    if-ge v2, p2, :cond_5

    invoke-interface {p1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {v5}, Landroidx/media3/common/util/TimestampAdjuster;->getTimestampOffsetUs()J

    move-result-wide v6

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v6, v6, v8

    if-nez v6, :cond_1

    move v6, v0

    goto :goto_2

    :cond_1
    move v6, v1

    :goto_2
    if-nez v6, :cond_3

    invoke-virtual {v5}, Landroidx/media3/common/util/TimestampAdjuster;->getFirstSampleTimestampUs()J

    move-result-wide v6

    cmp-long v8, v6, v8

    if-eqz v8, :cond_2

    cmp-long v3, v6, v3

    if-eqz v3, :cond_2

    cmp-long v3, v6, p3

    if-eqz v3, :cond_2

    move v6, v0

    goto :goto_3

    :cond_2
    move v6, v1

    :cond_3
    :goto_3
    if-eqz v6, :cond_4

    invoke-virtual {v5, p3, p4}, Landroidx/media3/common/util/TimestampAdjuster;->reset(J)V

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_5
    cmp-long p1, p3, v3

    if-eqz p1, :cond_6

    iget-object p1, p0, Laf2;->m:LC80;

    if-eqz p1, :cond_6

    invoke-virtual {p1, p3, p4}, Lc1;->C(J)V

    :cond_6
    iget-object p1, p0, Laf2;->e:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {p1, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    iget-object p1, p0, Laf2;->f:Landroid/util/SparseIntArray;

    invoke-virtual {p1}, Landroid/util/SparseIntArray;->clear()V

    move p1, v1

    :goto_4
    iget-object p2, p0, Laf2;->i:Landroid/util/SparseArray;

    invoke-virtual {p2}, Landroid/util/SparseArray;->size()I

    move-result p3

    if-ge p1, p3, :cond_7

    invoke-virtual {p2, p1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ldf2;

    invoke-interface {p2}, Ldf2;->c()V

    add-int/lit8 p1, p1, 0x1

    goto :goto_4

    :cond_7
    iput v1, p0, Laf2;->t:I

    return-void
.end method

.method public final l(Lr50;)V
    .locals 2

    iget v0, p0, Laf2;->b:I

    and-int/lit8 v0, v0, 0x1

    if-nez v0, :cond_0

    new-instance v0, LZ22;

    iget-object v1, p0, Laf2;->h:LRP;

    invoke-direct {v0, p1, v1}, LZ22;-><init>(Lr50;LRP;)V

    move-object p1, v0

    :cond_0
    iput-object p1, p0, Laf2;->n:Lr50;

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
