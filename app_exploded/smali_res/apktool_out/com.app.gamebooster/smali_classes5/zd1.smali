.class public final Lzd1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public a:Lr50;

.field public b:Lg12;

.field public c:Z


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, Lzd1;->a:Lr50;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v0, Lzd1;->b:Lg12;

    if-nez v2, :cond_1

    invoke-virtual/range {p0 .. p1}, Lzd1;->d(Lp50;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Lp50;->b()V

    goto :goto_0

    :cond_0
    const-string v1, "Failed to determine bitstream type"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_1
    :goto_0
    iget-boolean v2, v0, Lzd1;->c:Z

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-nez v2, :cond_2

    iget-object v2, v0, Lzd1;->a:Lr50;

    invoke-interface {v2, v3, v4}, Lr50;->n(II)LYc2;

    move-result-object v2

    iget-object v5, v0, Lzd1;->a:Lr50;

    invoke-interface {v5}, Lr50;->k()V

    iget-object v5, v0, Lzd1;->b:Lg12;

    iget-object v6, v0, Lzd1;->a:Lr50;

    iput-object v6, v5, Lg12;->c:Lr50;

    iput-object v2, v5, Lg12;->b:LYc2;

    invoke-virtual {v5, v4}, Lg12;->d(Z)V

    iput-boolean v4, v0, Lzd1;->c:Z

    :cond_2
    iget-object v8, v0, Lzd1;->b:Lg12;

    iget-object v2, v8, Lg12;->a:LBd1;

    iget-object v5, v8, Lg12;->b:LYc2;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v8, Lg12;->c:Lr50;

    invoke-static {v5}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget v5, v8, Lg12;->h:I

    const-wide/16 v6, -0x1

    const/4 v9, -0x1

    const/4 v10, 0x3

    const/4 v11, 0x2

    if-eqz v5, :cond_c

    if-eq v5, v4, :cond_b

    if-eq v5, v11, :cond_4

    if-ne v5, v10, :cond_3

    return v9

    :cond_3
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_4
    iget-object v5, v8, Lg12;->d:LDd1;

    invoke-static {v5}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v5, v8, Lg12;->d:LDd1;

    invoke-interface {v5, v1}, LDd1;->a(Lp50;)J

    move-result-wide v11

    const-wide/16 v13, 0x0

    cmp-long v5, v11, v13

    if-ltz v5, :cond_5

    move-object/from16 v5, p2

    iput-wide v11, v5, LE80;->a:J

    return v4

    :cond_5
    cmp-long v5, v11, v6

    if-gez v5, :cond_6

    const-wide/16 v15, 0x2

    add-long/2addr v11, v15

    neg-long v11, v11

    invoke-virtual {v8, v11, v12}, Lg12;->a(J)V

    :cond_6
    iget-boolean v5, v8, Lg12;->l:Z

    if-nez v5, :cond_7

    iget-object v5, v8, Lg12;->d:LDd1;

    invoke-interface {v5}, LDd1;->b()LVO1;

    move-result-object v5

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LVO1;

    iget-object v11, v8, Lg12;->c:Lr50;

    invoke-interface {v11, v5}, Lr50;->h(LVO1;)V

    iput-boolean v4, v8, Lg12;->l:Z

    :cond_7
    iget-wide v4, v8, Lg12;->k:J

    cmp-long v4, v4, v13

    if-gtz v4, :cond_9

    invoke-virtual {v2, v1}, LBd1;->b(Lp50;)Z

    move-result v1

    if-eqz v1, :cond_8

    goto :goto_1

    :cond_8
    iput v10, v8, Lg12;->h:I

    return v9

    :cond_9
    :goto_1
    iput-wide v13, v8, Lg12;->k:J

    iget-object v1, v2, LBd1;->b:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v8, v1}, Lg12;->b(Landroidx/media3/common/util/ParsableByteArray;)J

    move-result-wide v4

    cmp-long v2, v4, v13

    if-ltz v2, :cond_a

    iget-wide v9, v8, Lg12;->g:J

    add-long v11, v9, v4

    iget-wide v13, v8, Lg12;->e:J

    cmp-long v2, v11, v13

    if-ltz v2, :cond_a

    const-wide/32 v11, 0xf4240

    mul-long/2addr v9, v11

    iget v2, v8, Lg12;->i:I

    int-to-long v11, v2

    div-long v14, v9, v11

    iget-object v2, v8, Lg12;->b:LYc2;

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v9

    invoke-interface {v2, v1, v9, v3}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget-object v13, v8, Lg12;->b:LYc2;

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v17

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v16, 0x1

    invoke-interface/range {v13 .. v19}, LYc2;->a(JIIILXc2;)V

    iput-wide v6, v8, Lg12;->e:J

    :cond_a
    iget-wide v1, v8, Lg12;->g:J

    add-long/2addr v1, v4

    iput-wide v1, v8, Lg12;->g:J

    return v3

    :cond_b
    iget-wide v4, v8, Lg12;->f:J

    long-to-int v2, v4

    invoke-interface {v1, v2}, Lp50;->i(I)V

    iput v11, v8, Lg12;->h:I

    return v3

    :cond_c
    :goto_2
    invoke-virtual {v2, v1}, LBd1;->b(Lp50;)Z

    move-result v5

    iget-object v12, v2, LBd1;->b:Landroidx/media3/common/util/ParsableByteArray;

    if-nez v5, :cond_d

    iput v10, v8, Lg12;->h:I

    return v9

    :cond_d
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v13

    move-wide v15, v6

    iget-wide v6, v8, Lg12;->f:J

    sub-long/2addr v13, v6

    iput-wide v13, v8, Lg12;->k:J

    iget-object v5, v8, Lg12;->j:LHU1;

    invoke-virtual {v8, v12, v6, v7, v5}, Lg12;->c(Landroidx/media3/common/util/ParsableByteArray;JLHU1;)Z

    move-result v5

    if-eqz v5, :cond_e

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v5

    iput-wide v5, v8, Lg12;->f:J

    move-wide v6, v15

    goto :goto_2

    :cond_e
    iget-object v5, v8, Lg12;->j:LHU1;

    iget-object v5, v5, LHU1;->a:Ljava/lang/Object;

    check-cast v5, Landroidx/media3/common/Format;

    iget v6, v5, Landroidx/media3/common/Format;->sampleRate:I

    iput v6, v8, Lg12;->i:I

    iget-boolean v6, v8, Lg12;->m:Z

    if-nez v6, :cond_f

    iget-object v6, v8, Lg12;->b:LYc2;

    invoke-interface {v6, v5}, LYc2;->c(Landroidx/media3/common/Format;)V

    iput-boolean v4, v8, Lg12;->m:Z

    :cond_f
    iget-object v5, v8, Lg12;->j:LHU1;

    iget-object v5, v5, LHU1;->b:Ljava/lang/Object;

    check-cast v5, LF80;

    if-eqz v5, :cond_10

    iput-object v5, v8, Lg12;->d:LDd1;

    :goto_3
    move v2, v11

    move-object v1, v12

    goto :goto_5

    :cond_10
    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v5

    cmp-long v5, v5, v15

    if-nez v5, :cond_11

    new-instance v1, Lf12;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, v8, Lg12;->d:LDd1;

    goto :goto_3

    :cond_11
    iget-object v2, v2, LBd1;->a:LCd1;

    iget v5, v2, LCd1;->a:I

    and-int/lit8 v5, v5, 0x4

    if-eqz v5, :cond_12

    move/from16 v17, v4

    goto :goto_4

    :cond_12
    move/from16 v17, v3

    :goto_4
    new-instance v7, LkP;

    iget-wide v9, v8, Lg12;->f:J

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v4

    iget v1, v2, LCd1;->d:I

    iget v6, v2, LCd1;->e:I

    add-int/2addr v1, v6

    int-to-long v13, v1

    iget-wide v1, v2, LCd1;->b:J

    move-wide v15, v1

    move v2, v11

    move-object v1, v12

    move-wide v11, v4

    invoke-direct/range {v7 .. v17}, LkP;-><init>(Lg12;JJJJZ)V

    iput-object v7, v8, Lg12;->d:LDd1;

    :goto_5
    iput v2, v8, Lg12;->h:I

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    array-length v2, v2

    const v4, 0xfe01

    if-ne v2, v4, :cond_13

    return v3

    :cond_13
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-static {v2, v4}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v2

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v4

    invoke-virtual {v1, v2, v4}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    return v3
.end method

.method public final b(Lp50;)Z
    .locals 0

    :try_start_0
    invoke-virtual {p0, p1}, Lzd1;->d(Lp50;)Z

    move-result p1
    :try_end_0
    .catch Landroidx/media3/common/ParserException; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    const/4 p1, 0x0

    return p1
.end method

.method public final c(JJ)V
    .locals 6

    iget-object v0, p0, Lzd1;->b:Lg12;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lg12;->a:LBd1;

    iget-object v2, v1, LBd1;->a:LCd1;

    const/4 v3, 0x0

    iput v3, v2, LCd1;->a:I

    const-wide/16 v4, 0x0

    iput-wide v4, v2, LCd1;->b:J

    iput v3, v2, LCd1;->c:I

    iput v3, v2, LCd1;->d:I

    iput v3, v2, LCd1;->e:I

    iget-object v2, v1, LBd1;->b:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    const/4 v2, -0x1

    iput v2, v1, LBd1;->c:I

    iput-boolean v3, v1, LBd1;->e:Z

    cmp-long p1, p1, v4

    if-nez p1, :cond_0

    iget-boolean p1, v0, Lg12;->l:Z

    xor-int/lit8 p1, p1, 0x1

    invoke-virtual {v0, p1}, Lg12;->d(Z)V

    return-void

    :cond_0
    iget p1, v0, Lg12;->h:I

    if-eqz p1, :cond_1

    iget p1, v0, Lg12;->i:I

    int-to-long p1, p1

    mul-long/2addr p1, p3

    const-wide/32 p3, 0xf4240

    div-long/2addr p1, p3

    iput-wide p1, v0, Lg12;->e:J

    iget-object p1, v0, Lg12;->d:LDd1;

    invoke-static {p1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LDd1;

    iget-wide p2, v0, Lg12;->e:J

    invoke-interface {p1, p2, p3}, LDd1;->c(J)V

    const/4 p1, 0x2

    iput p1, v0, Lg12;->h:I

    :cond_1
    return-void
.end method

.method public final d(Lp50;)Z
    .locals 8

    new-instance v0, LCd1;

    invoke-direct {v0}, LCd1;-><init>()V

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, LCd1;->a(Lp50;Z)Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_3

    iget v2, v0, LCd1;->a:I

    const/4 v4, 0x2

    and-int/2addr v2, v4

    if-eq v2, v4, :cond_0

    goto :goto_2

    :cond_0
    iget v0, v0, LCd1;->e:I

    const/16 v2, 0x8

    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I

    move-result v0

    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v2, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-interface {p1, v3, v4, v0}, Lp50;->d(I[BI)V

    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result p1

    const/4 v0, 0x5

    if-lt p1, v0, :cond_1

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result p1

    const/16 v0, 0x7f

    if-ne p1, v0, :cond_1

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v4

    const-wide/32 v6, 0x464c4143

    cmp-long p1, v4, v6

    if-nez p1, :cond_1

    new-instance p1, LG80;

    invoke-direct {p1}, Lg12;-><init>()V

    iput-object p1, p0, Lzd1;->b:Lg12;

    return v1

    :cond_1
    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :try_start_0
    invoke-static {v1, v2, v1}, LUp2;->c(ILandroidx/media3/common/util/ParsableByteArray;Z)Z

    move-result p1
    :try_end_0
    .catch Landroidx/media3/common/ParserException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move p1, v3

    :goto_0
    if-eqz p1, :cond_2

    new-instance p1, LTp2;

    invoke-direct {p1}, Lg12;-><init>()V

    iput-object p1, p0, Lzd1;->b:Lg12;

    goto :goto_1

    :cond_2
    invoke-virtual {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    sget-object p1, LCg1;->o:[B

    invoke-static {v2, p1}, LCg1;->e(Landroidx/media3/common/util/ParsableByteArray;[B)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, LCg1;

    invoke-direct {p1}, Lg12;-><init>()V

    iput-object p1, p0, Lzd1;->b:Lg12;

    :goto_1
    return v1

    :cond_3
    :goto_2
    return v3
.end method

.method public final l(Lr50;)V
    .locals 0

    iput-object p1, p0, Lzd1;->a:Lr50;

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
