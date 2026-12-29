.class public final LG80;
.super Lg12;
.source "SourceFile"


# instance fields
.field public n:LH80;

.field public o:LF80;


# virtual methods
.method public final b(Landroidx/media3/common/util/ParsableByteArray;)J
    .locals 4

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    const/4 v1, 0x0

    aget-byte v0, v0, v1

    const/4 v2, -0x1

    if-ne v0, v2, :cond_2

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    const/4 v2, 0x2

    aget-byte v0, v0, v2

    and-int/lit16 v0, v0, 0xff

    const/4 v2, 0x4

    shr-int/2addr v0, v2

    const/4 v3, 0x6

    if-eq v0, v3, :cond_0

    const/4 v3, 0x7

    if-ne v0, v3, :cond_1

    :cond_0
    invoke-virtual {p1, v2}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUtf8EncodedLong()J

    :cond_1
    invoke-static {v0, p1}, Lbv2;->I(ILandroidx/media3/common/util/ParsableByteArray;)I

    move-result v0

    invoke-virtual {p1, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    int-to-long v0, v0

    return-wide v0

    :cond_2
    const-wide/16 v0, -0x1

    return-wide v0
.end method

.method public final c(Landroidx/media3/common/util/ParsableByteArray;JLHU1;)Z
    .locals 20

    move-object/from16 v0, p0

    move-object/from16 v1, p4

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    iget-object v3, v0, LG80;->n:LH80;

    const/4 v4, 0x1

    if-nez v3, :cond_0

    new-instance v3, LH80;

    const/16 v5, 0x11

    invoke-direct {v3, v2, v5}, LH80;-><init>([BI)V

    iput-object v3, v0, LG80;->n:LH80;

    const/16 v5, 0x9

    invoke-virtual/range {p1 .. p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v6

    invoke-static {v2, v5, v6}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v2

    const/4 v5, 0x0

    invoke-virtual {v3, v2, v5}, LH80;->c([BLandroidx/media3/common/Metadata;)Landroidx/media3/common/Format;

    move-result-object v2

    iput-object v2, v1, LHU1;->a:Ljava/lang/Object;

    return v4

    :cond_0
    const/4 v5, 0x0

    aget-byte v2, v2, v5

    and-int/lit8 v6, v2, 0x7f

    const/4 v7, 0x3

    if-ne v6, v7, :cond_1

    invoke-static/range {p1 .. p1}, LUv2;->b0(Landroidx/media3/common/util/ParsableByteArray;)LQz0;

    move-result-object v18

    new-instance v8, LH80;

    iget v9, v3, LH80;->a:I

    iget v10, v3, LH80;->b:I

    iget v11, v3, LH80;->c:I

    iget v12, v3, LH80;->d:I

    iget v13, v3, LH80;->e:I

    iget v14, v3, LH80;->g:I

    iget v15, v3, LH80;->h:I

    iget-wide v1, v3, LH80;->j:J

    iget-object v3, v3, LH80;->l:Landroidx/media3/common/Metadata;

    move-wide/from16 v16, v1

    move-object/from16 v19, v3

    invoke-direct/range {v8 .. v19}, LH80;-><init>(IIIIIIIJLQz0;Landroidx/media3/common/Metadata;)V

    move-object/from16 v1, v18

    iput-object v8, v0, LG80;->n:LH80;

    new-instance v2, LF80;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v8, v2, LF80;->a:LH80;

    iput-object v1, v2, LF80;->b:LQz0;

    const-wide/16 v5, -0x1

    iput-wide v5, v2, LF80;->c:J

    iput-wide v5, v2, LF80;->d:J

    iput-object v2, v0, LG80;->o:LF80;

    return v4

    :cond_1
    const/4 v3, -0x1

    if-ne v2, v3, :cond_3

    iget-object v2, v0, LG80;->o:LF80;

    if-eqz v2, :cond_2

    move-wide/from16 v3, p2

    iput-wide v3, v2, LF80;->c:J

    iput-object v2, v1, LHU1;->b:Ljava/lang/Object;

    :cond_2
    iget-object v1, v1, LHU1;->a:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    return v5

    :cond_3
    return v4
.end method

.method public final d(Z)V
    .locals 0

    invoke-super {p0, p1}, Lg12;->d(Z)V

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    iput-object p1, p0, LG80;->n:LH80;

    iput-object p1, p0, LG80;->o:LF80;

    :cond_0
    return-void
.end method
