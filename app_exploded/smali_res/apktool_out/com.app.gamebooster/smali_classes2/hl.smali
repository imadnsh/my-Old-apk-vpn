.class public final Lhl;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:Landroidx/media3/common/util/ParsableByteArray;

.field public final b:Lw2;

.field public final c:Z

.field public final d:LRP;

.field public e:I

.field public f:Lr50;

.field public g:Lil;

.field public h:J

.field public i:[LBw;

.field public j:J

.field public k:LBw;

.field public l:I

.field public m:J

.field public n:J

.field public o:I

.field public p:Z


# direct methods
.method public constructor <init>(ILRP;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lhl;->d:LRP;

    const/4 p2, 0x1

    and-int/2addr p1, p2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    move p2, v0

    :goto_0
    iput-boolean p2, p0, Lhl;->c:Z

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/16 p2, 0xc

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, Lhl;->a:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Lw2;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lhl;->b:Lw2;

    new-instance p1, Lq50;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Lq50;-><init>(I)V

    iput-object p1, p0, Lhl;->f:Lr50;

    new-array p1, v0, [LBw;

    iput-object p1, p0, Lhl;->i:[LBw;

    const-wide/16 p1, -0x1

    iput-wide p1, p0, Lhl;->m:J

    iput-wide p1, p0, Lhl;->n:J

    const/4 p1, -0x1

    iput p1, p0, Lhl;->l:I

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Lhl;->h:J

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-wide v2, v0, Lhl;->j:J

    const-wide/16 v4, -0x1

    cmp-long v2, v2, v4

    const/4 v3, 0x1

    const/4 v6, 0x0

    if-eqz v2, :cond_2

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v7

    iget-wide v9, v0, Lhl;->j:J

    cmp-long v2, v9, v7

    if-ltz v2, :cond_0

    const-wide/32 v11, 0x40000

    add-long/2addr v11, v7

    cmp-long v2, v9, v11

    if-lez v2, :cond_1

    :cond_0
    move-object/from16 v2, p2

    goto :goto_0

    :cond_1
    sub-long/2addr v9, v7

    long-to-int v2, v9

    invoke-interface {v1, v2}, Lp50;->i(I)V

    goto :goto_1

    :goto_0
    iput-wide v9, v2, LE80;->a:J

    move v2, v3

    goto :goto_2

    :cond_2
    :goto_1
    move v2, v6

    :goto_2
    iput-wide v4, v0, Lhl;->j:J

    if-eqz v2, :cond_3

    return v3

    :cond_3
    iget v2, v0, Lhl;->e:I

    const v7, 0x6c726468

    const/4 v9, 0x6

    const/16 v11, 0x10

    const v12, 0x69766f6d

    const v14, 0x5453494c

    const/16 v15, 0x8

    const-wide/16 v16, 0x8

    move-wide/from16 v18, v4

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/16 p2, 0x3

    iget-object v10, v0, Lhl;->b:Lw2;

    const/16 v20, 0x2

    iget-object v13, v0, Lhl;->a:Landroidx/media3/common/util/ParsableByteArray;

    packed-switch v2, :pswitch_data_0

    new-instance v1, Ljava/lang/AssertionError;

    invoke-direct {v1}, Ljava/lang/AssertionError;-><init>()V

    throw v1

    :pswitch_0
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v7

    iget-wide v9, v0, Lhl;->n:J

    cmp-long v2, v7, v9

    if-ltz v2, :cond_4

    const/4 v1, -0x1

    return v1

    :cond_4
    iget-object v2, v0, Lhl;->k:LBw;

    if-eqz v2, :cond_a

    iget v5, v2, LBw;->g:I

    iget-object v7, v2, LBw;->a:LYc2;

    invoke-interface {v7, v1, v5, v6}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result v1

    sub-int/2addr v5, v1

    iput v5, v2, LBw;->g:I

    if-nez v5, :cond_5

    move v1, v3

    goto :goto_3

    :cond_5
    move v1, v6

    :goto_3
    if-eqz v1, :cond_8

    iget v5, v2, LBw;->f:I

    if-lez v5, :cond_7

    iget-object v7, v2, LBw;->a:LYc2;

    iget v5, v2, LBw;->h:I

    iget-wide v8, v2, LBw;->d:J

    int-to-long v10, v5

    mul-long/2addr v8, v10

    iget v10, v2, LBw;->e:I

    int-to-long v10, v10

    div-long/2addr v8, v10

    iget-object v10, v2, LBw;->l:[I

    invoke-static {v10, v5}, Ljava/util/Arrays;->binarySearch([II)I

    move-result v5

    if-ltz v5, :cond_6

    move v10, v3

    goto :goto_4

    :cond_6
    move v10, v6

    :goto_4
    iget v11, v2, LBw;->f:I

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-interface/range {v7 .. v13}, LYc2;->a(JIIILXc2;)V

    :cond_7
    iget v5, v2, LBw;->h:I

    add-int/2addr v5, v3

    iput v5, v2, LBw;->h:I

    :cond_8
    if-eqz v1, :cond_9

    iput-object v4, v0, Lhl;->k:LBw;

    :cond_9
    return v6

    :cond_a
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v7

    const-wide/16 v9, 0x1

    and-long/2addr v7, v9

    cmp-long v2, v7, v9

    if-nez v2, :cond_b

    invoke-interface {v1, v3}, Lp50;->i(I)V

    :cond_b
    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-interface {v1, v6, v2, v5}, Lp50;->d(I[BI)V

    invoke-virtual {v13, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v2

    if-ne v2, v14, :cond_d

    invoke-virtual {v13, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v2

    if-ne v2, v12, :cond_c

    move v15, v5

    :cond_c
    invoke-interface {v1, v15}, Lp50;->i(I)V

    invoke-interface {v1}, Lp50;->b()V

    return v6

    :cond_d
    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v3

    const v5, 0x4b4e554a    # 1.352225E7f

    if-ne v2, v5, :cond_e

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v1

    int-to-long v3, v3

    add-long/2addr v1, v3

    add-long v1, v1, v16

    iput-wide v1, v0, Lhl;->j:J

    return v6

    :cond_e
    invoke-interface {v1, v15}, Lp50;->i(I)V

    invoke-interface {v1}, Lp50;->b()V

    iget-object v5, v0, Lhl;->i:[LBw;

    array-length v7, v5

    move v8, v6

    :goto_5
    if-ge v8, v7, :cond_11

    aget-object v9, v5, v8

    iget v10, v9, LBw;->b:I

    if-eq v10, v2, :cond_10

    iget v10, v9, LBw;->c:I

    if-ne v10, v2, :cond_f

    goto :goto_6

    :cond_f
    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    :cond_10
    :goto_6
    move-object v4, v9

    :cond_11
    if-nez v4, :cond_12

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v1

    int-to-long v3, v3

    add-long/2addr v1, v3

    iput-wide v1, v0, Lhl;->j:J

    return v6

    :cond_12
    iput v3, v4, LBw;->f:I

    iput v3, v4, LBw;->g:I

    iput-object v4, v0, Lhl;->k:LBw;

    return v6

    :pswitch_1
    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    iget v5, v0, Lhl;->o:I

    invoke-direct {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    iget v7, v0, Lhl;->o:I

    invoke-interface {v1, v5, v6, v7}, Lp50;->readFully([BII)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v1

    const-wide/16 v7, 0x0

    if-ge v1, v11, :cond_13

    goto :goto_8

    :cond_13
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    invoke-virtual {v2, v15}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v5

    int-to-long v12, v5

    iget-wide v14, v0, Lhl;->m:J

    cmp-long v5, v12, v14

    if-lez v5, :cond_14

    goto :goto_7

    :cond_14
    add-long v7, v14, v16

    :goto_7
    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :goto_8
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v1

    if-lt v1, v11, :cond_1b

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v1

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v5

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v10

    int-to-long v12, v10

    add-long/2addr v12, v7

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    iget-object v10, v0, Lhl;->i:[LBw;

    array-length v14, v10

    move v15, v6

    :goto_9
    if-ge v15, v14, :cond_16

    aget-object v4, v10, v15

    move/from16 v21, v6

    iget v6, v4, LBw;->b:I

    if-eq v6, v1, :cond_17

    iget v6, v4, LBw;->c:I

    if-ne v6, v1, :cond_15

    goto :goto_a

    :cond_15
    add-int/lit8 v15, v15, 0x1

    move/from16 v6, v21

    const/4 v4, 0x0

    goto :goto_9

    :cond_16
    move/from16 v21, v6

    const/4 v4, 0x0

    :cond_17
    :goto_a
    if-nez v4, :cond_18

    :goto_b
    move/from16 v6, v21

    const/4 v4, 0x0

    goto :goto_8

    :cond_18
    and-int/lit8 v1, v5, 0x10

    if-ne v1, v11, :cond_1a

    iget v1, v4, LBw;->j:I

    iget-object v5, v4, LBw;->l:[I

    array-length v5, v5

    if-ne v1, v5, :cond_19

    iget-object v1, v4, LBw;->k:[J

    array-length v5, v1

    mul-int/lit8 v5, v5, 0x3

    div-int/lit8 v5, v5, 0x2

    invoke-static {v1, v5}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v1

    iput-object v1, v4, LBw;->k:[J

    iget-object v1, v4, LBw;->l:[I

    array-length v5, v1

    mul-int/lit8 v5, v5, 0x3

    div-int/lit8 v5, v5, 0x2

    invoke-static {v1, v5}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v1

    iput-object v1, v4, LBw;->l:[I

    :cond_19
    iget-object v1, v4, LBw;->k:[J

    iget v5, v4, LBw;->j:I

    aput-wide v12, v1, v5

    iget-object v1, v4, LBw;->l:[I

    iget v6, v4, LBw;->i:I

    aput v6, v1, v5

    add-int/2addr v5, v3

    iput v5, v4, LBw;->j:I

    :cond_1a
    iget v1, v4, LBw;->i:I

    add-int/2addr v1, v3

    iput v1, v4, LBw;->i:I

    goto :goto_b

    :cond_1b
    move/from16 v21, v6

    iget-object v1, v0, Lhl;->i:[LBw;

    array-length v2, v1

    move/from16 v4, v21

    :goto_c
    if-ge v4, v2, :cond_1c

    aget-object v5, v1, v4

    iget-object v6, v5, LBw;->k:[J

    iget v7, v5, LBw;->j:I

    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v6

    iput-object v6, v5, LBw;->k:[J

    iget-object v6, v5, LBw;->l:[I

    iget v7, v5, LBw;->j:I

    invoke-static {v6, v7}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v6

    iput-object v6, v5, LBw;->l:[I

    add-int/lit8 v4, v4, 0x1

    goto :goto_c

    :cond_1c
    iput-boolean v3, v0, Lhl;->p:Z

    iget-object v1, v0, Lhl;->f:Lr50;

    new-instance v2, Lgl;

    iget-wide v3, v0, Lhl;->h:J

    const/4 v5, 0x0

    invoke-direct {v2, v0, v3, v4, v5}, Lgl;-><init>(Ljava/lang/Object;JI)V

    invoke-interface {v1, v2}, Lr50;->h(LVO1;)V

    iput v9, v0, Lhl;->e:I

    iget-wide v1, v0, Lhl;->m:J

    iput-wide v1, v0, Lhl;->j:J

    return v21

    :pswitch_2
    move/from16 v21, v6

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    move/from16 v4, v21

    invoke-interface {v1, v2, v4, v15}, Lp50;->readFully([BII)V

    invoke-virtual {v13, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v2

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v3

    const v5, 0x31786469

    if-ne v2, v5, :cond_1d

    const/4 v1, 0x5

    iput v1, v0, Lhl;->e:I

    iput v3, v0, Lhl;->o:I

    return v4

    :cond_1d
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v1

    int-to-long v5, v3

    add-long/2addr v1, v5

    iput-wide v1, v0, Lhl;->j:J

    return v4

    :pswitch_3
    move v4, v6

    iget-wide v6, v0, Lhl;->m:J

    cmp-long v2, v6, v18

    if-eqz v2, :cond_1e

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v6

    iget-wide v8, v0, Lhl;->m:J

    cmp-long v6, v6, v8

    if-eqz v6, :cond_1e

    iput-wide v8, v0, Lhl;->j:J

    return v4

    :cond_1e
    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v6

    invoke-interface {v1, v4, v6, v5}, Lp50;->d(I[BI)V

    invoke-interface {v1}, Lp50;->b()V

    invoke-virtual {v13, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v6

    iput v6, v10, Lw2;->a:I

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v6

    iput v6, v10, Lw2;->b:I

    iput v4, v10, Lw2;->c:I

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v6

    iget v7, v10, Lw2;->a:I

    const v8, 0x46464952

    if-ne v7, v8, :cond_1f

    invoke-interface {v1, v5}, Lp50;->i(I)V

    return v4

    :cond_1f
    if-ne v7, v14, :cond_20

    if-eq v6, v12, :cond_21

    :cond_20
    const/4 v4, 0x0

    goto :goto_d

    :cond_21
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v4

    iput-wide v4, v0, Lhl;->m:J

    iget v6, v10, Lw2;->b:I

    int-to-long v6, v6

    add-long/2addr v4, v6

    add-long v4, v4, v16

    iput-wide v4, v0, Lhl;->n:J

    iget-boolean v4, v0, Lhl;->p:Z

    if-nez v4, :cond_23

    iget-object v4, v0, Lhl;->g:Lil;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lil;

    iget v4, v4, Lil;->b:I

    and-int/2addr v4, v11

    if-ne v4, v11, :cond_22

    const/4 v2, 0x4

    iput v2, v0, Lhl;->e:I

    iget-wide v1, v0, Lhl;->n:J

    iput-wide v1, v0, Lhl;->j:J

    const/16 v21, 0x0

    return v21

    :cond_22
    iget-object v2, v0, Lhl;->f:Lr50;

    new-instance v4, Lgl;

    iget-wide v5, v0, Lhl;->h:J

    invoke-direct {v4, v5, v6}, Lgl;-><init>(J)V

    invoke-interface {v2, v4}, Lr50;->h(LVO1;)V

    iput-boolean v3, v0, Lhl;->p:Z

    :cond_23
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v1

    const-wide/16 v3, 0xc

    add-long/2addr v1, v3

    iput-wide v1, v0, Lhl;->j:J

    const/4 v15, 0x6

    iput v15, v0, Lhl;->e:I

    const/4 v4, 0x0

    return v4

    :goto_d
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v1

    iget v3, v10, Lw2;->b:I

    int-to-long v5, v3

    add-long/2addr v1, v5

    add-long v1, v1, v16

    iput-wide v1, v0, Lhl;->j:J

    return v4

    :pswitch_4
    move v4, v6

    iget v5, v0, Lhl;->l:I

    const/4 v2, 0x4

    sub-int/2addr v5, v2

    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v2, v5}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v6

    invoke-interface {v1, v6, v4, v5}, Lp50;->readFully([BII)V

    invoke-static {v7, v2}, LYO0;->b(ILandroidx/media3/common/util/ParsableByteArray;)LYO0;

    move-result-object v1

    iget v2, v1, LYO0;->b:I

    if-ne v2, v7, :cond_2e

    const-class v2, Lil;

    invoke-virtual {v1, v2}, LYO0;->a(Ljava/lang/Class;)Lfl;

    move-result-object v2

    check-cast v2, Lil;

    if-eqz v2, :cond_2d

    iput-object v2, v0, Lhl;->g:Lil;

    iget v4, v2, Lil;->c:I

    int-to-long v4, v4

    iget v2, v2, Lil;->a:I

    int-to-long v6, v2

    mul-long/2addr v4, v6

    iput-wide v4, v0, Lhl;->h:J

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget-object v1, v1, LYO0;->a:Lns0;

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, Lns0;->s(I)Ljs0;

    move-result-object v1

    const/4 v6, 0x0

    :goto_e
    invoke-virtual {v1}, Ljs0;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2c

    invoke-virtual {v1}, Ljs0;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lfl;

    invoke-interface {v4}, Lfl;->getType()I

    move-result v5

    const v7, 0x6c727473

    if-ne v5, v7, :cond_2b

    check-cast v4, LYO0;

    add-int/lit8 v12, v6, 0x1

    const-class v5, Ljl;

    invoke-virtual {v4, v5}, LYO0;->a(Ljava/lang/Class;)Lfl;

    move-result-object v5

    check-cast v5, Ljl;

    const-class v7, Lb12;

    invoke-virtual {v4, v7}, LYO0;->a(Ljava/lang/Class;)Lfl;

    move-result-object v7

    check-cast v7, Lb12;

    const-string v8, "AviExtractor"

    if-nez v5, :cond_25

    const-string v4, "Missing Stream Header"

    invoke-static {v8, v4}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_24
    :goto_f
    const/4 v5, 0x0

    goto :goto_10

    :cond_25
    if-nez v7, :cond_26

    const-string v4, "Missing Stream Format"

    invoke-static {v8, v4}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_f

    :cond_26
    iget v8, v5, Ljl;->d:I

    int-to-long v13, v8

    iget v8, v5, Ljl;->b:I

    int-to-long v8, v8

    const-wide/32 v10, 0xf4240

    mul-long v15, v8, v10

    iget v8, v5, Ljl;->c:I

    int-to-long v8, v8

    move-wide/from16 v17, v8

    invoke-static/range {v13 .. v18}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v8

    iget-object v7, v7, Lb12;->a:Landroidx/media3/common/Format;

    invoke-virtual {v7}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v10

    invoke-virtual {v10, v6}, Landroidx/media3/common/Format$Builder;->setId(I)Landroidx/media3/common/Format$Builder;

    iget v11, v5, Ljl;->e:I

    if-eqz v11, :cond_27

    invoke-virtual {v10, v11}, Landroidx/media3/common/Format$Builder;->setMaxInputSize(I)Landroidx/media3/common/Format$Builder;

    :cond_27
    const-class v11, Le12;

    invoke-virtual {v4, v11}, LYO0;->a(Ljava/lang/Class;)Lfl;

    move-result-object v4

    check-cast v4, Le12;

    if-eqz v4, :cond_28

    iget-object v4, v4, Le12;->a:Ljava/lang/String;

    invoke-virtual {v10, v4}, Landroidx/media3/common/Format$Builder;->setLabel(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    :cond_28
    iget-object v4, v7, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v4}, Landroidx/media3/common/MimeTypes;->getTrackType(Ljava/lang/String;)I

    move-result v7

    if-eq v7, v3, :cond_29

    move/from16 v4, v20

    if-ne v7, v4, :cond_24

    :cond_29
    iget-object v4, v0, Lhl;->f:Lr50;

    invoke-interface {v4, v6, v7}, Lr50;->n(II)LYc2;

    move-result-object v11

    invoke-virtual {v10}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v4

    invoke-interface {v11, v4}, LYc2;->c(Landroidx/media3/common/Format;)V

    new-instance v4, LBw;

    iget v10, v5, Ljl;->d:I

    move-object v5, v4

    invoke-direct/range {v5 .. v11}, LBw;-><init>(IIJILYc2;)V

    iput-wide v8, v0, Lhl;->h:J

    :goto_10
    if-eqz v5, :cond_2a

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2a
    move v6, v12

    :cond_2b
    const/16 v20, 0x2

    goto/16 :goto_e

    :cond_2c
    const/4 v4, 0x0

    new-array v1, v4, [LBw;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [LBw;

    iput-object v1, v0, Lhl;->i:[LBw;

    iget-object v1, v0, Lhl;->f:Lr50;

    invoke-interface {v1}, Lr50;->k()V

    move/from16 v1, p2

    iput v1, v0, Lhl;->e:I

    return v4

    :cond_2d
    const-string v1, "AviHeader not found"

    const/4 v3, 0x0

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_2e
    const/4 v3, 0x0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "Unexpected header list type "

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :pswitch_5
    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    const/4 v4, 0x0

    invoke-interface {v1, v2, v4, v5}, Lp50;->readFully([BII)V

    invoke-virtual {v13, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v10}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v1

    iput v1, v10, Lw2;->a:I

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v1

    iput v1, v10, Lw2;->b:I

    iput v4, v10, Lw2;->c:I

    iget v1, v10, Lw2;->a:I

    if-ne v1, v14, :cond_30

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v1

    iput v1, v10, Lw2;->c:I

    if-ne v1, v7, :cond_2f

    iget v1, v10, Lw2;->b:I

    iput v1, v0, Lhl;->l:I

    const/4 v1, 0x2

    iput v1, v0, Lhl;->e:I

    return v4

    :cond_2f
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "hdrl expected, found: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v10, Lw2;->c:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_30
    const/4 v2, 0x0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "LIST expected, found: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v3, v10, Lw2;->a:I

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :pswitch_6
    move-object v2, v4

    invoke-virtual/range {p0 .. p1}, Lhl;->b(Lp50;)Z

    move-result v4

    if-eqz v4, :cond_31

    invoke-interface {v1, v5}, Lp50;->i(I)V

    iput v3, v0, Lhl;->e:I

    const/16 v21, 0x0

    return v21

    :cond_31
    const-string v1, "AVI Header List not found"

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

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

.method public final b(Lp50;)Z
    .locals 4

    iget-object v0, p0, Lhl;->a:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    const/16 v2, 0xc

    const/4 v3, 0x0

    invoke-interface {p1, v3, v1, v2}, Lp50;->d(I[BI)V

    invoke-virtual {v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result p1

    const v1, 0x46464952

    if-eq p1, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x4

    invoke-virtual {v0, p1}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result p1

    const v0, 0x20495641

    if-ne p1, v0, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    :goto_0
    return v3
.end method

.method public final c(JJ)V
    .locals 5

    const-wide/16 p3, -0x1

    iput-wide p3, p0, Lhl;->j:J

    const/4 p3, 0x0

    iput-object p3, p0, Lhl;->k:LBw;

    iget-object p3, p0, Lhl;->i:[LBw;

    array-length p4, p3

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-ge v1, p4, :cond_1

    aget-object v2, p3, v1

    iget v3, v2, LBw;->j:I

    if-nez v3, :cond_0

    iput v0, v2, LBw;->h:I

    goto :goto_1

    :cond_0
    iget-object v3, v2, LBw;->k:[J

    const/4 v4, 0x1

    invoke-static {v3, p1, p2, v4, v4}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result v3

    iget-object v4, v2, LBw;->l:[I

    aget v3, v4, v3

    iput v3, v2, LBw;->h:I

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    const-wide/16 p3, 0x0

    cmp-long p1, p1, p3

    if-nez p1, :cond_3

    iget-object p1, p0, Lhl;->i:[LBw;

    array-length p1, p1

    if-nez p1, :cond_2

    iput v0, p0, Lhl;->e:I

    return-void

    :cond_2
    const/4 p1, 0x3

    iput p1, p0, Lhl;->e:I

    return-void

    :cond_3
    const/4 p1, 0x6

    iput p1, p0, Lhl;->e:I

    return-void
.end method

.method public final l(Lr50;)V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Lhl;->e:I

    iget-boolean v0, p0, Lhl;->c:Z

    if-eqz v0, :cond_0

    new-instance v0, LZ22;

    iget-object v1, p0, Lhl;->d:LRP;

    invoke-direct {v0, p1, v1}, LZ22;-><init>(Lr50;LRP;)V

    move-object p1, v0

    :cond_0
    iput-object p1, p0, Lhl;->f:Lr50;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lhl;->j:J

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
