.class public final LqB0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# instance fields
.field public final a:Landroidx/media3/common/util/ParsableByteArray;

.field public b:Lr50;

.field public c:I

.field public d:I

.field public e:I

.field public f:J

.field public g:Lc21;

.field public h:Lp50;

.field public i:LOZ1;

.field public j:Lx21;


# direct methods
.method public constructor <init>()V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object v0, p0, LqB0;->a:Landroidx/media3/common/util/ParsableByteArray;

    const-wide/16 v0, -0x1

    iput-wide v0, p0, LqB0;->f:J

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget v3, v0, LqB0;->c:I

    const-wide/16 v4, -0x1

    iget-object v6, v0, LqB0;->a:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v7, 0x4

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-eqz v3, :cond_17

    if-eq v3, v9, :cond_16

    if-eq v3, v8, :cond_a

    const/4 v4, 0x5

    if-eq v3, v7, :cond_5

    if-eq v3, v4, :cond_1

    const/4 v1, 0x6

    if-ne v3, v1, :cond_0

    const/4 v1, -0x1

    return v1

    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    invoke-direct {v1}, Ljava/lang/IllegalStateException;-><init>()V

    throw v1

    :cond_1
    iget-object v3, v0, LqB0;->i:LOZ1;

    if-eqz v3, :cond_2

    iget-object v3, v0, LqB0;->h:Lp50;

    if-eq v1, v3, :cond_3

    :cond_2
    iput-object v1, v0, LqB0;->h:Lp50;

    new-instance v3, LOZ1;

    iget-wide v4, v0, LqB0;->f:J

    invoke-direct {v3, v1, v4, v5}, LOZ1;-><init>(Lp50;J)V

    iput-object v3, v0, LqB0;->i:LOZ1;

    :cond_3
    iget-object v1, v0, LqB0;->j:Lx21;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lx21;

    iget-object v3, v0, LqB0;->i:LOZ1;

    invoke-virtual {v1, v3, v2}, Lx21;->a(Lp50;LE80;)I

    move-result v1

    if-ne v1, v9, :cond_4

    iget-wide v3, v2, LE80;->a:J

    iget-wide v5, v0, LqB0;->f:J

    add-long/2addr v3, v5

    iput-wide v3, v2, LE80;->a:J

    :cond_4
    return v1

    :cond_5
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v11

    iget-wide v13, v0, LqB0;->f:J

    cmp-long v3, v11, v13

    if-eqz v3, :cond_6

    iput-wide v13, v2, LE80;->a:J

    return v9

    :cond_6
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-interface {v1, v2, v10, v9, v9}, Lp50;->a([BIIZ)Z

    move-result v2

    if-nez v2, :cond_7

    invoke-virtual {v0}, LqB0;->d()V

    return v10

    :cond_7
    invoke-interface {v1}, Lp50;->b()V

    iget-object v2, v0, LqB0;->j:Lx21;

    if-nez v2, :cond_8

    new-instance v2, Lx21;

    sget-object v3, LRP;->b:LRP;

    const/16 v5, 0x8

    invoke-direct {v2, v5, v3}, Lx21;-><init>(ILRP;)V

    iput-object v2, v0, LqB0;->j:Lx21;

    :cond_8
    new-instance v2, LOZ1;

    iget-wide v5, v0, LqB0;->f:J

    invoke-direct {v2, v1, v5, v6}, LOZ1;-><init>(Lp50;J)V

    iput-object v2, v0, LqB0;->i:LOZ1;

    iget-object v1, v0, LqB0;->j:Lx21;

    invoke-virtual {v1, v2}, Lx21;->b(Lp50;)Z

    move-result v1

    if-eqz v1, :cond_9

    iget-object v1, v0, LqB0;->j:Lx21;

    new-instance v2, LQZ1;

    iget-wide v5, v0, LqB0;->f:J

    iget-object v3, v0, LqB0;->b:Lr50;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lr50;

    invoke-direct {v2, v5, v6, v3}, LQZ1;-><init>(JLr50;)V

    invoke-virtual {v1, v2}, Lx21;->l(Lr50;)V

    iget-object v1, v0, LqB0;->g:Lc21;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lc21;

    iget-object v2, v0, LqB0;->b:Lr50;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lr50;

    const/16 v3, 0x400

    invoke-interface {v2, v3, v7}, Lr50;->n(II)LYc2;

    move-result-object v2

    new-instance v3, Landroidx/media3/common/Format$Builder;

    invoke-direct {v3}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v5, "image/jpeg"

    invoke-virtual {v3, v5}, Landroidx/media3/common/Format$Builder;->setContainerMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    new-instance v5, Landroidx/media3/common/Metadata;

    new-array v6, v9, [Landroidx/media3/common/Metadata$Entry;

    aput-object v1, v6, v10

    invoke-direct {v5, v6}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    invoke-virtual {v3, v5}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v1

    invoke-interface {v2, v1}, LYc2;->c(Landroidx/media3/common/Format;)V

    iput v4, v0, LqB0;->c:I

    return v10

    :cond_9
    invoke-virtual {v0}, LqB0;->d()V

    return v10

    :cond_a
    iget v2, v0, LqB0;->d:I

    const v3, 0xffe1

    if-ne v2, v3, :cond_14

    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    iget v3, v0, LqB0;->e:I

    invoke-direct {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    iget v6, v0, LqB0;->e:I

    invoke-interface {v1, v3, v10, v6}, Lp50;->readFully([BII)V

    iget-object v3, v0, LqB0;->g:Lc21;

    if-nez v3, :cond_15

    const-string v3, "http://ns.adobe.com/xap/1.0/"

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v3, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_15

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_15

    invoke-interface {v1}, Lp50;->getLength()J

    move-result-wide v6

    cmp-long v1, v6, v4

    if-nez v1, :cond_c

    :cond_b
    :goto_0
    const/4 v3, 0x0

    goto/16 :goto_5

    :cond_c
    :try_start_0
    invoke-static {v2}, LU51;->C(Ljava/lang/String;)Lrw;

    move-result-object v1
    :try_end_0
    .catch Lorg/xmlpull/v1/XmlPullParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Landroidx/media3/common/ParserException; {:try_start_0 .. :try_end_0} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    const-string v1, "MotionPhotoXmpParser"

    const-string v2, "Ignoring unexpected XMP metadata"

    invoke-static {v1, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_d

    goto :goto_0

    :cond_d
    iget-object v2, v1, Lrw;->c:Ljava/lang/Object;

    check-cast v2, LgG1;

    iget v11, v2, LgG1;->d:I

    if-ge v11, v8, :cond_e

    goto :goto_0

    :cond_e
    sub-int/2addr v11, v9

    move-wide v13, v4

    move-wide v15, v13

    move-wide/from16 v19, v15

    move-wide/from16 v21, v19

    move v8, v10

    :goto_2
    if-ltz v11, :cond_12

    invoke-virtual {v2, v11}, LgG1;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lb21;

    const-string v12, "video/mp4"

    iget-object v3, v9, Lb21;->a:Ljava/lang/String;

    invoke-virtual {v12, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    or-int/2addr v3, v8

    if-nez v11, :cond_f

    iget-wide v8, v9, Lb21;->c:J

    sub-long/2addr v6, v8

    const-wide/16 v8, 0x0

    :goto_3
    move-wide/from16 v23, v8

    move-wide v8, v6

    move-wide/from16 v6, v23

    goto :goto_4

    :cond_f
    iget-wide v8, v9, Lb21;->b:J

    sub-long v8, v6, v8

    goto :goto_3

    :goto_4
    if-eqz v3, :cond_10

    cmp-long v12, v6, v8

    if-eqz v12, :cond_10

    sub-long v21, v8, v6

    move-wide/from16 v19, v6

    move v3, v10

    :cond_10
    if-nez v11, :cond_11

    move-wide v13, v6

    move-wide v15, v8

    :cond_11
    add-int/lit8 v11, v11, -0x1

    move v8, v3

    goto :goto_2

    :cond_12
    cmp-long v2, v19, v4

    if-eqz v2, :cond_b

    cmp-long v2, v21, v4

    if-eqz v2, :cond_b

    cmp-long v2, v13, v4

    if-eqz v2, :cond_b

    cmp-long v2, v15, v4

    if-nez v2, :cond_13

    goto :goto_0

    :cond_13
    new-instance v12, Lc21;

    iget-wide v1, v1, Lrw;->b:J

    move-wide/from16 v17, v1

    invoke-direct/range {v12 .. v22}, Lc21;-><init>(JJJJJ)V

    move-object v3, v12

    :goto_5
    iput-object v3, v0, LqB0;->g:Lc21;

    if-eqz v3, :cond_15

    iget-wide v1, v3, Lc21;->d:J

    iput-wide v1, v0, LqB0;->f:J

    goto :goto_6

    :cond_14
    iget v2, v0, LqB0;->e:I

    invoke-interface {v1, v2}, Lp50;->i(I)V

    :cond_15
    :goto_6
    iput v10, v0, LqB0;->c:I

    return v10

    :cond_16
    invoke-virtual {v6, v8}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-interface {v1, v2, v10, v8}, Lp50;->readFully([BII)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v1

    sub-int/2addr v1, v8

    iput v1, v0, LqB0;->e:I

    iput v8, v0, LqB0;->c:I

    return v10

    :cond_17
    invoke-virtual {v6, v8}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    invoke-interface {v1, v2, v10, v8}, Lp50;->readFully([BII)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v1

    iput v1, v0, LqB0;->d:I

    const v2, 0xffda

    if-ne v1, v2, :cond_19

    iget-wide v1, v0, LqB0;->f:J

    cmp-long v1, v1, v4

    if-eqz v1, :cond_18

    iput v7, v0, LqB0;->c:I

    return v10

    :cond_18
    invoke-virtual {v0}, LqB0;->d()V

    return v10

    :cond_19
    const v2, 0xffd0

    if-lt v1, v2, :cond_1a

    const v2, 0xffd9

    if-le v1, v2, :cond_1b

    :cond_1a
    const v2, 0xff01

    if-eq v1, v2, :cond_1b

    iput v9, v0, LqB0;->c:I

    :cond_1b
    return v10
.end method

.method public final b(Lp50;)Z
    .locals 7

    check-cast p1, LiO;

    invoke-virtual {p0, p1}, LqB0;->f(LiO;)I

    move-result v0

    const v1, 0xffd8

    const/4 v2, 0x0

    if-eq v0, v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1}, LqB0;->f(LiO;)I

    move-result v0

    iput v0, p0, LqB0;->d:I

    const v1, 0xffe0

    const/4 v3, 0x2

    iget-object v4, p0, LqB0;->a:Landroidx/media3/common/util/ParsableByteArray;

    if-ne v0, v1, :cond_1

    invoke-virtual {v4, v3}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    invoke-virtual {p1, v0, v2, v3, v2}, LiO;->a([BIIZ)Z

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v0

    sub-int/2addr v0, v3

    invoke-virtual {p1, v0, v2}, LiO;->j(IZ)Z

    invoke-virtual {p0, p1}, LqB0;->f(LiO;)I

    move-result v0

    iput v0, p0, LqB0;->d:I

    :cond_1
    iget v0, p0, LqB0;->d:I

    const v1, 0xffe1

    if-eq v0, v1, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {p1, v3, v2}, LiO;->j(IZ)Z

    const/4 v0, 0x6

    invoke-virtual {v4, v0}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    invoke-virtual {p1, v1, v2, v0, v2}, LiO;->a([BIIZ)Z

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v0

    const-wide/32 v5, 0x45786966    # 5.758429993E-315

    cmp-long p1, v0, v5

    if-nez p1, :cond_3

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result p1

    if-nez p1, :cond_3

    const/4 p1, 0x1

    return p1

    :cond_3
    :goto_0
    return v2
.end method

.method public final c(JJ)V
    .locals 2

    const-wide/16 v0, 0x0

    cmp-long v0, p1, v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    iput p1, p0, LqB0;->c:I

    const/4 p1, 0x0

    iput-object p1, p0, LqB0;->j:Lx21;

    return-void

    :cond_0
    iget v0, p0, LqB0;->c:I

    const/4 v1, 0x5

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LqB0;->j:Lx21;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lx21;

    invoke-virtual {v0, p1, p2, p3, p4}, Lx21;->c(JJ)V

    :cond_1
    return-void
.end method

.method public final d()V
    .locals 4

    iget-object v0, p0, LqB0;->b:Lr50;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lr50;

    invoke-interface {v0}, Lr50;->k()V

    iget-object v0, p0, LqB0;->b:Lr50;

    new-instance v1, Lgl;

    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct {v1, v2, v3}, Lgl;-><init>(J)V

    invoke-interface {v0, v1}, Lr50;->h(LVO1;)V

    const/4 v0, 0x6

    iput v0, p0, LqB0;->c:I

    return-void
.end method

.method public final f(LiO;)I
    .locals 4

    iget-object v0, p0, LqB0;->a:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    const/4 v3, 0x0

    invoke-virtual {p1, v2, v3, v1, v3}, LiO;->a([BIIZ)Z

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result p1

    return p1
.end method

.method public final l(Lr50;)V
    .locals 0

    iput-object p1, p0, LqB0;->b:Lr50;

    return-void
.end method

.method public final release()V
    .locals 1

    iget-object v0, p0, LqB0;->j:Lx21;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_0
    return-void
.end method
