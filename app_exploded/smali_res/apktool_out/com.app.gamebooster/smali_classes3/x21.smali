.class public final Lx21;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;
.implements LVO1;


# instance fields
.field public A:Lc21;

.field public final a:LRP;

.field public final b:I

.field public final c:Landroidx/media3/common/util/ParsableByteArray;

.field public final d:Landroidx/media3/common/util/ParsableByteArray;

.field public final e:Landroidx/media3/common/util/ParsableByteArray;

.field public final f:Landroidx/media3/common/util/ParsableByteArray;

.field public final g:Ljava/util/ArrayDeque;

.field public final h:LbP1;

.field public final i:Ljava/util/ArrayList;

.field public j:LgG1;

.field public k:I

.field public l:I

.field public m:J

.field public n:I

.field public o:Landroidx/media3/common/util/ParsableByteArray;

.field public p:I

.field public q:I

.field public r:I

.field public s:I

.field public t:Z

.field public u:Lr50;

.field public v:[Lw21;

.field public w:[[J

.field public x:I

.field public y:J

.field public z:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(ILRP;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lx21;->a:LRP;

    iput p1, p0, Lx21;->b:I

    sget-object p2, Lns0;->b:Ljs0;

    sget-object p2, LgG1;->e:LgG1;

    iput-object p2, p0, Lx21;->j:LgG1;

    const/4 p2, 0x4

    and-int/2addr p1, p2

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 p1, 0x3

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    iput p1, p0, Lx21;->k:I

    new-instance p1, LbP1;

    invoke-direct {p1}, LbP1;-><init>()V

    iput-object p1, p0, Lx21;->h:LbP1;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lx21;->i:Ljava/util/ArrayList;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v1, 0x10

    invoke-direct {p1, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, Lx21;->f:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, Lx21;->g:Ljava/util/ArrayDeque;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    sget-object v1, Lfk0;->h:[B

    invoke-direct {p1, v1}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object p1, p0, Lx21;->c:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, Lx21;->d:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, Lx21;->e:Landroidx/media3/common/util/ParsableByteArray;

    const/4 p1, -0x1

    iput p1, p0, Lx21;->p:I

    sget-object p1, Lr50;->W8:Lq50;

    iput-object p1, p0, Lx21;->u:Lr50;

    new-array p1, v0, [Lw21;

    iput-object p1, p0, Lx21;->v:[Lw21;

    return-void
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 37

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    move-object/from16 v2, p2

    :cond_0
    :goto_0
    iget v3, v1, Lx21;->k:I

    const v4, 0x66747970

    iget-object v5, v1, Lx21;->g:Ljava/util/ArrayDeque;

    iget-object v7, v1, Lx21;->e:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v10, 0x0

    const/4 v14, 0x4

    const/4 v15, 0x0

    const-wide/16 v16, -0x1

    const/4 v8, 0x2

    const/4 v9, 0x1

    if-eqz v3, :cond_3e

    const-wide/32 v18, 0x40000

    if-eq v3, v9, :cond_30

    if-eq v3, v8, :cond_18

    const/4 v7, 0x3

    if-ne v3, v7, :cond_17

    iget-object v3, v1, Lx21;->h:LbP1;

    const-wide/16 v20, 0x8

    iget-object v4, v3, LbP1;->a:Ljava/util/ArrayList;

    iget v5, v3, LbP1;->b:I

    if-eqz v5, :cond_14

    if-eq v5, v9, :cond_12

    const/16 v6, 0xb01

    const/16 v11, 0xb00

    const/16 v9, 0x890

    if-eq v5, v8, :cond_d

    if-ne v5, v7, :cond_c

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v16

    invoke-interface {v0}, Lp50;->getLength()J

    move-result-wide v18

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v20

    sub-long v18, v18, v20

    iget v3, v3, LbP1;->c:I

    int-to-long v7, v3

    sub-long v7, v18, v7

    long-to-int v3, v7

    new-instance v7, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v7, v3}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v8

    invoke-interface {v0, v8, v15, v3}, Lp50;->readFully([BII)V

    move v0, v15

    :goto_1
    invoke-virtual {v4}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v0, v3, :cond_b

    invoke-virtual {v4, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LaP1;

    iget-wide v12, v3, LaP1;->a:J

    sub-long v12, v12, v16

    long-to-int v12, v12

    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v7, v14}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v12

    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v13}, Ljava/lang/String;->hashCode()I

    move-result v19

    sparse-switch v19, :sswitch_data_0

    :goto_2
    const/4 v5, -0x1

    goto :goto_3

    :sswitch_0
    const-string v5, "Super_SlowMotion_BGM"

    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_1

    goto :goto_2

    :cond_1
    move v5, v14

    goto :goto_3

    :sswitch_1
    const-string v5, "Super_SlowMotion_Deflickering_On"

    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    goto :goto_2

    :cond_2
    const/4 v5, 0x3

    goto :goto_3

    :sswitch_2
    const-string v5, "Super_SlowMotion_Data"

    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    goto :goto_2

    :cond_3
    const/4 v5, 0x2

    goto :goto_3

    :sswitch_3
    const-string v5, "Super_SlowMotion_Edit_Data"

    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_4

    goto :goto_2

    :cond_4
    const/4 v5, 0x1

    goto :goto_3

    :sswitch_4
    const-string v5, "SlowMotion_Data"

    invoke-virtual {v13, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_2

    :cond_5
    move v5, v15

    :goto_3
    packed-switch v5, :pswitch_data_0

    const-string v0, "Invalid SEF name"

    invoke-static {v0, v10}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :pswitch_0
    move v5, v6

    goto :goto_4

    :pswitch_1
    const/16 v5, 0xb04

    goto :goto_4

    :pswitch_2
    move v5, v11

    goto :goto_4

    :pswitch_3
    const/16 v5, 0xb03

    goto :goto_4

    :pswitch_4
    move v5, v9

    :goto_4
    iget v3, v3, LaP1;->b:I

    add-int/lit8 v12, v12, 0x8

    sub-int/2addr v3, v12

    if-eq v5, v9, :cond_7

    if-eq v5, v11, :cond_a

    if-eq v5, v6, :cond_a

    const/16 v3, 0xb03

    if-eq v5, v3, :cond_a

    const/16 v8, 0xb04

    if-ne v5, v8, :cond_6

    goto/16 :goto_6

    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_7
    new-instance v12, Ljava/util/ArrayList;

    invoke-direct {v12}, Ljava/util/ArrayList;-><init>()V

    invoke-virtual {v7, v3}, Landroidx/media3/common/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    move-result-object v3

    sget-object v5, LbP1;->e:LSp;

    invoke-virtual {v5, v3}, LSp;->b(Ljava/lang/CharSequence;)Ljava/util/List;

    move-result-object v3

    move v13, v15

    :goto_5
    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v5

    if-ge v13, v5, :cond_9

    sget-object v5, LbP1;->d:LSp;

    invoke-interface {v3, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v20

    move-object/from16 v8, v20

    check-cast v8, Ljava/lang/CharSequence;

    invoke-virtual {v5, v8}, LSp;->b(Ljava/lang/CharSequence;)Ljava/util/List;

    move-result-object v8

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v5

    const/4 v14, 0x3

    if-ne v5, v14, :cond_8

    :try_start_0
    invoke-interface {v8, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Ljava/lang/String;

    invoke-static {v14}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v28

    const/4 v14, 0x1

    invoke-interface {v8, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v19

    check-cast v19, Ljava/lang/String;

    invoke-static/range {v19 .. v19}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v30

    const/4 v14, 0x2

    invoke-interface {v8, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-static {v8}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v8

    const/16 v25, 0x1

    add-int/lit8 v8, v8, -0x1

    shl-int v32, v25, v8

    new-instance v27, LkW1;

    invoke-direct/range {v27 .. v32}, LkW1;-><init>(JJI)V

    move-object/from16 v8, v27

    invoke-virtual {v12, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v13, v13, 0x1

    const/4 v14, 0x4

    goto :goto_5

    :catch_0
    move-exception v0

    invoke-static {v10, v0}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_8
    invoke-static {v10, v10}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_9
    new-instance v3, LlW1;

    invoke-direct {v3, v12}, LlW1;-><init>(Ljava/util/ArrayList;)V

    iget-object v8, v1, Lx21;->i:Ljava/util/ArrayList;

    invoke-virtual {v8, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_a
    :goto_6
    add-int/lit8 v0, v0, 0x1

    const/4 v14, 0x4

    goto/16 :goto_1

    :cond_b
    const-wide/16 v12, 0x0

    iput-wide v12, v2, LE80;->a:J

    :goto_7
    const/4 v14, 0x1

    goto/16 :goto_c

    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_d
    invoke-interface {v0}, Lp50;->getLength()J

    move-result-wide v7

    iget v10, v3, LbP1;->c:I

    add-int/lit8 v10, v10, -0x14

    new-instance v12, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v12, v10}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v12}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v13

    invoke-interface {v0, v13, v15, v10}, Lp50;->readFully([BII)V

    move v0, v15

    :goto_8
    div-int/lit8 v13, v10, 0xc

    if-ge v0, v13, :cond_10

    const/4 v14, 0x2

    invoke-virtual {v12, v14}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v12}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianShort()S

    move-result v13

    if-eq v13, v9, :cond_e

    if-eq v13, v11, :cond_e

    if-eq v13, v6, :cond_e

    const/16 v14, 0xb03

    const/16 v5, 0xb04

    if-eq v13, v14, :cond_f

    if-eq v13, v5, :cond_f

    const/16 v13, 0x8

    invoke-virtual {v12, v13}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    move/from16 v18, v10

    goto :goto_9

    :cond_e
    const/16 v5, 0xb04

    const/16 v14, 0xb03

    :cond_f
    iget v13, v3, LbP1;->c:I

    int-to-long v5, v13

    sub-long v5, v7, v5

    invoke-virtual {v12}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v13

    move/from16 v18, v10

    int-to-long v9, v13

    sub-long/2addr v5, v9

    invoke-virtual {v12}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v9

    new-instance v10, LaP1;

    invoke-direct {v10, v5, v6, v9}, LaP1;-><init>(JI)V

    invoke-virtual {v4, v10}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_9
    add-int/lit8 v0, v0, 0x1

    move/from16 v10, v18

    const/16 v6, 0xb01

    const/16 v9, 0x890

    goto :goto_8

    :cond_10
    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_11

    const-wide/16 v12, 0x0

    iput-wide v12, v2, LE80;->a:J

    goto :goto_7

    :cond_11
    const/4 v5, 0x3

    iput v5, v3, LbP1;->b:I

    invoke-virtual {v4, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LaP1;

    iget-wide v3, v0, LaP1;->a:J

    iput-wide v3, v2, LE80;->a:J

    goto :goto_7

    :cond_12
    new-instance v4, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v13, 0x8

    invoke-direct {v4, v13}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    invoke-interface {v0, v5, v15, v13}, Lp50;->readFully([BII)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v5

    add-int/2addr v5, v13

    iput v5, v3, LbP1;->c:I

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    const v5, 0x53454654

    if-eq v4, v5, :cond_13

    const-wide/16 v12, 0x0

    iput-wide v12, v2, LE80;->a:J

    goto/16 :goto_7

    :cond_13
    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v4

    iget v0, v3, LbP1;->c:I

    add-int/lit8 v0, v0, -0xc

    int-to-long v6, v0

    sub-long/2addr v4, v6

    iput-wide v4, v2, LE80;->a:J

    const/4 v14, 0x2

    iput v14, v3, LbP1;->b:I

    goto/16 :goto_7

    :cond_14
    invoke-interface {v0}, Lp50;->getLength()J

    move-result-wide v4

    cmp-long v0, v4, v16

    if-eqz v0, :cond_16

    cmp-long v0, v4, v20

    if-gez v0, :cond_15

    goto :goto_a

    :cond_15
    sub-long v4, v4, v20

    goto :goto_b

    :cond_16
    :goto_a
    const-wide/16 v4, 0x0

    :goto_b
    iput-wide v4, v2, LE80;->a:J

    const/4 v14, 0x1

    iput v14, v3, LbP1;->b:I

    :goto_c
    iget-wide v2, v2, LE80;->a:J

    const-wide/16 v23, 0x0

    cmp-long v0, v2, v23

    if-nez v0, :cond_3d

    iput v15, v1, Lx21;->k:I

    iput v15, v1, Lx21;->n:I

    return v14

    :cond_17
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_18
    const-wide/16 v20, 0x8

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v3

    iget v5, v1, Lx21;->p:I

    const/4 v6, -0x1

    if-ne v5, v6, :cond_23

    move v13, v15

    const/4 v8, -0x1

    const/4 v9, -0x1

    const/4 v11, 0x1

    const/4 v12, 0x1

    const-wide v16, 0x7fffffffffffffffL

    const-wide v27, 0x7fffffffffffffffL

    const-wide v29, 0x7fffffffffffffffL

    :goto_d
    iget-object v14, v1, Lx21;->v:[Lw21;

    const-wide v31, 0x7fffffffffffffffL

    array-length v5, v14

    if-ge v13, v5, :cond_20

    aget-object v5, v14, v13

    iget v6, v5, Lw21;->e:I

    iget-object v5, v5, Lw21;->b:Lad2;

    iget v14, v5, Lad2;->b:I

    if-ne v6, v14, :cond_19

    goto :goto_10

    :cond_19
    iget-object v5, v5, Lad2;->c:[J

    aget-wide v33, v5, v6

    iget-object v5, v1, Lx21;->w:[[J

    invoke-static {v5}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [[J

    aget-object v5, v5, v13

    aget-wide v35, v5, v6

    sub-long v33, v33, v3

    const-wide/16 v23, 0x0

    cmp-long v5, v33, v23

    if-ltz v5, :cond_1b

    cmp-long v5, v33, v18

    if-ltz v5, :cond_1a

    goto :goto_e

    :cond_1a
    move v5, v15

    goto :goto_f

    :cond_1b
    :goto_e
    const/4 v5, 0x1

    :goto_f
    if-nez v5, :cond_1c

    if-nez v12, :cond_1d

    :cond_1c
    if-ne v5, v12, :cond_1e

    cmp-long v6, v33, v29

    if-gez v6, :cond_1e

    :cond_1d
    move v12, v5

    move v9, v13

    move-wide/from16 v29, v33

    move-wide/from16 v27, v35

    :cond_1e
    cmp-long v6, v35, v16

    if-gez v6, :cond_1f

    move v11, v5

    move v8, v13

    move-wide/from16 v16, v35

    :cond_1f
    :goto_10
    add-int/lit8 v13, v13, 0x1

    goto :goto_d

    :cond_20
    cmp-long v5, v16, v31

    if-eqz v5, :cond_21

    if-eqz v11, :cond_21

    const-wide/32 v5, 0xa00000

    add-long v16, v16, v5

    cmp-long v5, v27, v16

    if-gez v5, :cond_22

    :cond_21
    move v8, v9

    :cond_22
    iput v8, v1, Lx21;->p:I

    const/4 v6, -0x1

    if-ne v8, v6, :cond_23

    move/from16 v22, v6

    goto/16 :goto_1c

    :cond_23
    iget-object v5, v1, Lx21;->v:[Lw21;

    iget v6, v1, Lx21;->p:I

    aget-object v5, v5, v6

    iget-object v6, v5, Lw21;->c:LYc2;

    iget-object v8, v5, Lw21;->a:LPc2;

    iget-object v9, v5, Lw21;->b:Lad2;

    iget v11, v5, Lw21;->e:I

    iget-object v12, v9, Lad2;->c:[J

    aget-wide v13, v12, v11

    iget-object v12, v9, Lad2;->d:[I

    aget v12, v12, v11

    iget-object v10, v5, Lw21;->d:LWe2;

    sub-long v3, v13, v3

    move/from16 v36, v15

    iget v15, v1, Lx21;->q:I

    move-wide/from16 v16, v3

    int-to-long v3, v15

    add-long v3, v16, v3

    const-wide/16 v23, 0x0

    cmp-long v15, v3, v23

    if-ltz v15, :cond_24

    cmp-long v15, v3, v18

    if-ltz v15, :cond_25

    :cond_24
    const/16 v25, 0x1

    goto/16 :goto_15

    :cond_25
    iget v2, v8, LPc2;->g:I

    iget v13, v8, LPc2;->j:I

    const/4 v14, 0x1

    if-ne v2, v14, :cond_26

    add-long v3, v3, v20

    add-int/lit8 v12, v12, -0x8

    :cond_26
    long-to-int v2, v3

    invoke-interface {v0, v2}, Lp50;->i(I)V

    if-eqz v13, :cond_2a

    iget-object v2, v1, Lx21;->d:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    aput-byte v36, v3, v36

    const/16 v25, 0x1

    aput-byte v36, v3, v25

    const/16 v26, 0x2

    aput-byte v36, v3, v26

    rsub-int/lit8 v4, v13, 0x4

    :goto_11
    iget v7, v1, Lx21;->r:I

    if-ge v7, v12, :cond_29

    iget v7, v1, Lx21;->s:I

    if-nez v7, :cond_28

    invoke-interface {v0, v3, v4, v13}, Lp50;->readFully([BII)V

    iget v7, v1, Lx21;->q:I

    add-int/2addr v7, v13

    iput v7, v1, Lx21;->q:I

    move/from16 v8, v36

    invoke-virtual {v2, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v7

    if-ltz v7, :cond_27

    iput v7, v1, Lx21;->s:I

    iget-object v7, v1, Lx21;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v7, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/4 v14, 0x4

    invoke-interface {v6, v7, v14, v8}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v7, v1, Lx21;->r:I

    add-int/2addr v7, v14

    iput v7, v1, Lx21;->r:I

    add-int/2addr v12, v4

    move/from16 v36, v8

    goto :goto_11

    :cond_27
    const-string v0, "Invalid NAL length"

    const/4 v2, 0x0

    invoke-static {v0, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_28
    move/from16 v8, v36

    invoke-interface {v6, v0, v7, v8}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result v7

    iget v8, v1, Lx21;->q:I

    add-int/2addr v8, v7

    iput v8, v1, Lx21;->q:I

    iget v8, v1, Lx21;->r:I

    add-int/2addr v8, v7

    iput v8, v1, Lx21;->r:I

    iget v8, v1, Lx21;->s:I

    sub-int/2addr v8, v7

    iput v8, v1, Lx21;->s:I

    const/16 v36, 0x0

    goto :goto_11

    :cond_29
    move/from16 v31, v12

    goto :goto_13

    :cond_2a
    iget-object v2, v8, LPc2;->f:Landroidx/media3/common/Format;

    iget-object v2, v2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v3, "audio/ac4"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2c

    iget v2, v1, Lx21;->r:I

    if-nez v2, :cond_2b

    invoke-static {v12, v7}, Lx2;->a(ILandroidx/media3/common/util/ParsableByteArray;)V

    const/4 v2, 0x7

    const/4 v8, 0x0

    invoke-interface {v6, v7, v2, v8}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v3, v1, Lx21;->r:I

    add-int/2addr v3, v2

    iput v3, v1, Lx21;->r:I

    :cond_2b
    add-int/lit8 v12, v12, 0x7

    goto :goto_12

    :cond_2c
    if-eqz v10, :cond_2d

    invoke-virtual {v10, v0}, LWe2;->c(Lp50;)V

    :cond_2d
    :goto_12
    iget v2, v1, Lx21;->r:I

    if-ge v2, v12, :cond_29

    sub-int v2, v12, v2

    const/4 v8, 0x0

    invoke-interface {v6, v0, v2, v8}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result v2

    iget v3, v1, Lx21;->q:I

    add-int/2addr v3, v2

    iput v3, v1, Lx21;->q:I

    iget v3, v1, Lx21;->r:I

    add-int/2addr v3, v2

    iput v3, v1, Lx21;->r:I

    iget v3, v1, Lx21;->s:I

    sub-int/2addr v3, v2

    iput v3, v1, Lx21;->s:I

    goto :goto_12

    :goto_13
    iget-object v0, v9, Lad2;->f:[J

    aget-wide v28, v0, v11

    iget-object v0, v9, Lad2;->g:[I

    aget v30, v0, v11

    if-eqz v10, :cond_2e

    const/16 v33, 0x0

    const/16 v34, 0x0

    move-object/from16 v27, v10

    move/from16 v32, v31

    move/from16 v31, v30

    move-wide/from16 v29, v28

    move-object/from16 v28, v6

    invoke-virtual/range {v27 .. v34}, LWe2;->b(LYc2;JIIILXc2;)V

    move-object/from16 v2, v27

    move-object/from16 v0, v28

    const/16 v25, 0x1

    add-int/lit8 v11, v11, 0x1

    iget v3, v9, Lad2;->b:I

    if-ne v11, v3, :cond_2f

    const/4 v3, 0x0

    invoke-virtual {v2, v0, v3}, LWe2;->a(LYc2;LXc2;)V

    goto :goto_14

    :cond_2e
    move-object v0, v6

    const/16 v25, 0x1

    const/16 v32, 0x0

    const/16 v33, 0x0

    move-object/from16 v27, v0

    invoke-interface/range {v27 .. v33}, LYc2;->a(JIIILXc2;)V

    :cond_2f
    :goto_14
    iget v0, v5, Lw21;->e:I

    add-int/lit8 v0, v0, 0x1

    iput v0, v5, Lw21;->e:I

    const/4 v6, -0x1

    iput v6, v1, Lx21;->p:I

    const/4 v8, 0x0

    iput v8, v1, Lx21;->q:I

    iput v8, v1, Lx21;->r:I

    iput v8, v1, Lx21;->s:I

    return v8

    :goto_15
    iput-wide v13, v2, LE80;->a:J

    return v25

    :cond_30
    iget-wide v6, v1, Lx21;->m:J

    iget v3, v1, Lx21;->n:I

    int-to-long v8, v3

    sub-long/2addr v6, v8

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v8

    add-long/2addr v8, v6

    iget-object v3, v1, Lx21;->o:Landroidx/media3/common/util/ParsableByteArray;

    if-eqz v3, :cond_39

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v10

    iget v11, v1, Lx21;->n:I

    long-to-int v6, v6

    invoke-interface {v0, v10, v11, v6}, Lp50;->readFully([BII)V

    iget v6, v1, Lx21;->l:I

    if-ne v6, v4, :cond_38

    const/4 v14, 0x1

    iput-boolean v14, v1, Lx21;->t:Z

    const/16 v13, 0x8

    invoke-virtual {v3, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    const v5, 0x71742020

    const v6, 0x68656963

    if-eq v4, v6, :cond_32

    if-eq v4, v5, :cond_31

    const/4 v4, 0x0

    goto :goto_16

    :cond_31
    const/4 v4, 0x1

    goto :goto_16

    :cond_32
    const/4 v4, 0x2

    :goto_16
    if-eqz v4, :cond_33

    goto :goto_18

    :cond_33
    const/4 v14, 0x4

    invoke-virtual {v3, v14}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_34
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v4

    if-lez v4, :cond_37

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    if-eq v4, v6, :cond_36

    if-eq v4, v5, :cond_35

    const/4 v4, 0x0

    goto :goto_17

    :cond_35
    const/4 v4, 0x1

    goto :goto_17

    :cond_36
    const/4 v4, 0x2

    :goto_17
    if-eqz v4, :cond_34

    goto :goto_18

    :cond_37
    const/4 v4, 0x0

    :goto_18
    iput v4, v1, Lx21;->z:I

    goto :goto_19

    :cond_38
    invoke-virtual {v5}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_3b

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUi;

    new-instance v5, LVi;

    iget v6, v1, Lx21;->l:I

    invoke-direct {v5, v6, v3}, LVi;-><init>(ILandroidx/media3/common/util/ParsableByteArray;)V

    iget-object v3, v4, LUi;->d:Ljava/util/ArrayList;

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_19

    :cond_39
    iget-boolean v3, v1, Lx21;->t:Z

    if-nez v3, :cond_3a

    iget v3, v1, Lx21;->l:I

    const v4, 0x6d646174

    if-ne v3, v4, :cond_3a

    const/4 v14, 0x1

    iput v14, v1, Lx21;->z:I

    :cond_3a
    cmp-long v3, v6, v18

    if-gez v3, :cond_3c

    long-to-int v3, v6

    invoke-interface {v0, v3}, Lp50;->i(I)V

    :cond_3b
    :goto_19
    const/4 v15, 0x0

    goto :goto_1a

    :cond_3c
    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v3

    add-long/2addr v3, v6

    iput-wide v3, v2, LE80;->a:J

    const/4 v15, 0x1

    :goto_1a
    invoke-virtual {v1, v8, v9}, Lx21;->m(J)V

    if-eqz v15, :cond_0

    iget v3, v1, Lx21;->k:I

    const/4 v14, 0x2

    if-eq v3, v14, :cond_0

    const/4 v14, 0x1

    :cond_3d
    return v14

    :cond_3e
    move v14, v9

    iget v3, v1, Lx21;->n:I

    iget-object v6, v1, Lx21;->f:Landroidx/media3/common/util/ParsableByteArray;

    if-nez v3, :cond_42

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    const/4 v8, 0x0

    const/16 v13, 0x8

    invoke-interface {v0, v3, v8, v13, v14}, Lp50;->c([BIIZ)Z

    move-result v3

    if-nez v3, :cond_41

    iget v0, v1, Lx21;->z:I

    const/4 v14, 0x2

    if-ne v0, v14, :cond_40

    iget v0, v1, Lx21;->b:I

    and-int/2addr v0, v14

    if-eqz v0, :cond_40

    iget-object v0, v1, Lx21;->u:Lr50;

    const/4 v14, 0x4

    invoke-interface {v0, v8, v14}, Lr50;->n(II)LYc2;

    move-result-object v0

    iget-object v2, v1, Lx21;->A:Lc21;

    if-nez v2, :cond_3f

    const/4 v10, 0x0

    goto :goto_1b

    :cond_3f
    new-instance v10, Landroidx/media3/common/Metadata;

    iget-object v2, v1, Lx21;->A:Lc21;

    const/4 v14, 0x1

    new-array v3, v14, [Landroidx/media3/common/Metadata$Entry;

    aput-object v2, v3, v8

    invoke-direct {v10, v3}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    :goto_1b
    new-instance v2, Landroidx/media3/common/Format$Builder;

    invoke-direct {v2}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v2, v10}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    invoke-interface {v0, v2}, LYc2;->c(Landroidx/media3/common/Format;)V

    iget-object v0, v1, Lx21;->u:Lr50;

    invoke-interface {v0}, Lr50;->k()V

    iget-object v0, v1, Lx21;->u:Lr50;

    new-instance v2, Lgl;

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct {v2, v3, v4}, Lgl;-><init>(J)V

    invoke-interface {v0, v2}, Lr50;->h(LVO1;)V

    const/16 v22, -0x1

    return v22

    :cond_40
    const/16 v22, -0x1

    :goto_1c
    return v22

    :cond_41
    const/16 v13, 0x8

    iput v13, v1, Lx21;->n:I

    const/4 v8, 0x0

    invoke-virtual {v6, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v8

    iput-wide v8, v1, Lx21;->m:J

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    iput v3, v1, Lx21;->l:I

    :cond_42
    iget-wide v8, v1, Lx21;->m:J

    const-wide/16 v10, 0x1

    cmp-long v3, v8, v10

    if-nez v3, :cond_43

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    const/16 v13, 0x8

    invoke-interface {v0, v3, v13, v13}, Lp50;->readFully([BII)V

    iget v3, v1, Lx21;->n:I

    add-int/2addr v3, v13

    iput v3, v1, Lx21;->n:I

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v8

    iput-wide v8, v1, Lx21;->m:J

    goto :goto_1d

    :cond_43
    const-wide/16 v23, 0x0

    cmp-long v3, v8, v23

    if-nez v3, :cond_45

    invoke-interface {v0}, Lp50;->getLength()J

    move-result-wide v8

    cmp-long v3, v8, v16

    if-nez v3, :cond_44

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LUi;

    if-eqz v3, :cond_44

    iget-wide v8, v3, LUi;->c:J

    :cond_44
    cmp-long v3, v8, v16

    if-eqz v3, :cond_45

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v10

    sub-long/2addr v8, v10

    iget v3, v1, Lx21;->n:I

    int-to-long v10, v3

    add-long/2addr v8, v10

    iput-wide v8, v1, Lx21;->m:J

    :cond_45
    :goto_1d
    iget-wide v8, v1, Lx21;->m:J

    iget v3, v1, Lx21;->n:I

    int-to-long v10, v3

    cmp-long v8, v8, v10

    if-ltz v8, :cond_50

    iget v8, v1, Lx21;->l:I

    const v9, 0x6d6f6f76

    const v10, 0x68646c72    # 4.3148E24f

    const v11, 0x6d657461

    if-eq v8, v9, :cond_4c

    const v9, 0x7472616b

    if-eq v8, v9, :cond_4c

    const v9, 0x6d646961

    if-eq v8, v9, :cond_4c

    const v9, 0x6d696e66

    if-eq v8, v9, :cond_4c

    const v9, 0x7374626c

    if-eq v8, v9, :cond_4c

    const v9, 0x65647473

    if-eq v8, v9, :cond_4c

    if-ne v8, v11, :cond_46

    goto/16 :goto_21

    :cond_46
    const v5, 0x6d646864

    if-eq v8, v5, :cond_47

    const v5, 0x6d766864

    if-eq v8, v5, :cond_47

    if-eq v8, v10, :cond_47

    const v5, 0x73747364

    if-eq v8, v5, :cond_47

    const v5, 0x73747473

    if-eq v8, v5, :cond_47

    const v5, 0x73747373

    if-eq v8, v5, :cond_47

    const v5, 0x63747473

    if-eq v8, v5, :cond_47

    const v5, 0x656c7374

    if-eq v8, v5, :cond_47

    const v5, 0x73747363

    if-eq v8, v5, :cond_47

    const v5, 0x7374737a

    if-eq v8, v5, :cond_47

    const v5, 0x73747a32

    if-eq v8, v5, :cond_47

    const v5, 0x7374636f

    if-eq v8, v5, :cond_47

    const v5, 0x636f3634

    if-eq v8, v5, :cond_47

    const v5, 0x746b6864

    if-eq v8, v5, :cond_47

    if-eq v8, v4, :cond_47

    const v4, 0x75647461

    if-eq v8, v4, :cond_47

    const v4, 0x6b657973

    if-eq v8, v4, :cond_47

    const v4, 0x696c7374

    if-ne v8, v4, :cond_48

    :cond_47
    const/16 v13, 0x8

    goto :goto_1e

    :cond_48
    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v3

    iget v5, v1, Lx21;->n:I

    int-to-long v5, v5

    sub-long v10, v3, v5

    iget v3, v1, Lx21;->l:I

    const v4, 0x6d707664

    if-ne v3, v4, :cond_49

    new-instance v7, Lc21;

    add-long v14, v10, v5

    iget-wide v3, v1, Lx21;->m:J

    sub-long v16, v3, v5

    const-wide/16 v8, 0x0

    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v7 .. v17}, Lc21;-><init>(JJJJJ)V

    iput-object v7, v1, Lx21;->A:Lc21;

    :cond_49
    const/4 v3, 0x0

    iput-object v3, v1, Lx21;->o:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v14, 0x1

    iput v14, v1, Lx21;->k:I

    goto/16 :goto_0

    :goto_1e
    if-ne v3, v13, :cond_4a

    const/4 v14, 0x1

    goto :goto_1f

    :cond_4a
    const/4 v14, 0x0

    :goto_1f
    invoke-static {v14}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide v3, v1, Lx21;->m:J

    const-wide/32 v7, 0x7fffffff

    cmp-long v3, v3, v7

    if-gtz v3, :cond_4b

    const/4 v14, 0x1

    goto :goto_20

    :cond_4b
    const/4 v14, 0x0

    :goto_20
    invoke-static {v14}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    new-instance v3, Landroidx/media3/common/util/ParsableByteArray;

    iget-wide v4, v1, Lx21;->m:J

    long-to-int v4, v4

    invoke-direct {v3, v4}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    const/4 v8, 0x0

    const/16 v13, 0x8

    invoke-static {v4, v8, v5, v8, v13}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v3, v1, Lx21;->o:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v14, 0x1

    iput v14, v1, Lx21;->k:I

    goto/16 :goto_0

    :cond_4c
    :goto_21
    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v3

    iget-wide v8, v1, Lx21;->m:J

    add-long/2addr v3, v8

    iget v6, v1, Lx21;->n:I

    int-to-long v12, v6

    sub-long/2addr v3, v12

    cmp-long v6, v8, v12

    if-eqz v6, :cond_4e

    iget v6, v1, Lx21;->l:I

    if-ne v6, v11, :cond_4e

    const/16 v13, 0x8

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v6

    const/4 v8, 0x0

    invoke-interface {v0, v8, v6, v13}, Lp50;->d(I[BI)V

    sget-object v6, Lcj;->a:[B

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v6

    const/4 v14, 0x4

    invoke-virtual {v7, v14}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v8

    if-eq v8, v10, :cond_4d

    add-int/lit8 v6, v6, 0x4

    :cond_4d
    invoke-virtual {v7, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v6

    invoke-interface {v0, v6}, Lp50;->i(I)V

    invoke-interface {v0}, Lp50;->b()V

    :cond_4e
    new-instance v6, LUi;

    iget v7, v1, Lx21;->l:I

    invoke-direct {v6, v7, v3, v4}, LUi;-><init>(IJ)V

    invoke-virtual {v5, v6}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    iget-wide v5, v1, Lx21;->m:J

    iget v7, v1, Lx21;->n:I

    int-to-long v7, v7

    cmp-long v5, v5, v7

    if-nez v5, :cond_4f

    invoke-virtual {v1, v3, v4}, Lx21;->m(J)V

    goto/16 :goto_0

    :cond_4f
    const/4 v8, 0x0

    iput v8, v1, Lx21;->k:I

    iput v8, v1, Lx21;->n:I

    goto/16 :goto_0

    :cond_50
    const-string v0, "Atom size less than header length (unsupported)."

    invoke-static {v0}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6604662e -> :sswitch_4
        -0x4f6659e5 -> :sswitch_3
        -0x4a96a712 -> :sswitch_2
        -0x3182f331 -> :sswitch_1
        0x68f2d704 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Lp50;)Z
    .locals 3

    iget v0, p0, Lx21;->b:I

    and-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    move v0, v2

    :goto_0
    invoke-static {p1, v2, v0}, LIK1;->x0(Lp50;ZZ)LoX1;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-static {p1}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v0

    goto :goto_1

    :cond_1
    sget-object v0, Lns0;->b:Ljs0;

    sget-object v0, LgG1;->e:LgG1;

    :goto_1
    iput-object v0, p0, Lx21;->j:LgG1;

    if-nez p1, :cond_2

    return v1

    :cond_2
    return v2
.end method

.method public final c(JJ)V
    .locals 8

    iget-object v0, p0, Lx21;->g:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    const/4 v0, 0x0

    iput v0, p0, Lx21;->n:I

    const/4 v1, -0x1

    iput v1, p0, Lx21;->p:I

    iput v0, p0, Lx21;->q:I

    iput v0, p0, Lx21;->r:I

    iput v0, p0, Lx21;->s:I

    const-wide/16 v2, 0x0

    cmp-long p1, p1, v2

    if-nez p1, :cond_1

    iget p1, p0, Lx21;->k:I

    const/4 p2, 0x3

    if-eq p1, p2, :cond_0

    iput v0, p0, Lx21;->k:I

    iput v0, p0, Lx21;->n:I

    return-void

    :cond_0
    iget-object p1, p0, Lx21;->h:LbP1;

    iget-object p2, p1, LbP1;->a:Ljava/util/ArrayList;

    invoke-virtual {p2}, Ljava/util/ArrayList;->clear()V

    iput v0, p1, LbP1;->b:I

    iget-object p1, p0, Lx21;->i:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    return-void

    :cond_1
    iget-object p1, p0, Lx21;->v:[Lw21;

    array-length p2, p1

    move v2, v0

    :goto_0
    if-ge v2, p2, :cond_6

    aget-object v3, p1, v2

    iget-object v4, v3, Lw21;->b:Lad2;

    iget-object v5, v4, Lad2;->f:[J

    const/4 v6, 0x1

    invoke-static {v5, p3, p4, v6, v0}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result v5

    :goto_1
    if-ltz v5, :cond_3

    iget-object v7, v4, Lad2;->g:[I

    aget v7, v7, v5

    and-int/2addr v7, v6

    if-eqz v7, :cond_2

    goto :goto_2

    :cond_2
    add-int/lit8 v5, v5, -0x1

    goto :goto_1

    :cond_3
    move v5, v1

    :goto_2
    if-ne v5, v1, :cond_4

    invoke-virtual {v4, p3, p4}, Lad2;->a(J)I

    move-result v5

    :cond_4
    iput v5, v3, Lw21;->e:I

    iget-object v3, v3, Lw21;->d:LWe2;

    if-eqz v3, :cond_5

    iput-boolean v0, v3, LWe2;->b:Z

    iput v0, v3, LWe2;->c:I

    :cond_5
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_6
    return-void
.end method

.method public final d(J)LUO1;
    .locals 21

    move-object/from16 v0, p0

    move-wide/from16 v1, p1

    iget-object v3, v0, Lx21;->v:[Lw21;

    array-length v4, v3

    sget-object v5, LXO1;->c:LXO1;

    if-nez v4, :cond_0

    new-instance v1, LUO1;

    invoke-direct {v1, v5, v5}, LUO1;-><init>(LXO1;LXO1;)V

    return-object v1

    :cond_0
    iget v4, v0, Lx21;->x:I

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v10, -0x1

    const-wide/16 v11, -0x1

    if-eq v4, v10, :cond_6

    aget-object v3, v3, v4

    iget-object v3, v3, Lw21;->b:Lad2;

    iget-object v4, v3, Lad2;->f:[J

    invoke-static {v4, v1, v2, v7, v6}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result v13

    :goto_0
    if-ltz v13, :cond_2

    iget-object v14, v3, Lad2;->g:[I

    aget v14, v14, v13

    and-int/2addr v14, v7

    if-eqz v14, :cond_1

    goto :goto_1

    :cond_1
    add-int/lit8 v13, v13, -0x1

    goto :goto_0

    :cond_2
    move v13, v10

    :goto_1
    if-ne v13, v10, :cond_3

    invoke-virtual {v3, v1, v2}, Lad2;->a(J)I

    move-result v13

    :cond_3
    iget-object v14, v3, Lad2;->c:[J

    if-ne v13, v10, :cond_4

    new-instance v1, LUO1;

    invoke-direct {v1, v5, v5}, LUO1;-><init>(LXO1;LXO1;)V

    return-object v1

    :cond_4
    aget-wide v15, v4, v13

    aget-wide v17, v14, v13

    cmp-long v5, v15, v1

    if-gez v5, :cond_5

    iget v5, v3, Lad2;->b:I

    sub-int/2addr v5, v7

    if-ge v13, v5, :cond_5

    invoke-virtual {v3, v1, v2}, Lad2;->a(J)I

    move-result v1

    if-eq v1, v10, :cond_5

    if-eq v1, v13, :cond_5

    aget-wide v2, v4, v1

    aget-wide v11, v14, v1

    goto :goto_2

    :cond_5
    const-wide v2, -0x7fffffffffffffffL    # -4.9E-324

    :goto_2
    move-wide v3, v2

    move-wide v1, v15

    goto :goto_3

    :cond_6
    const-wide v17, 0x7fffffffffffffffL

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    :goto_3
    move v5, v6

    move-wide/from16 v13, v17

    :goto_4
    iget-object v15, v0, Lx21;->v:[Lw21;

    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    array-length v8, v15

    if-ge v5, v8, :cond_11

    iget v8, v0, Lx21;->x:I

    if-eq v5, v8, :cond_10

    aget-object v8, v15, v5

    iget-object v8, v8, Lw21;->b:Lad2;

    iget-object v9, v8, Lad2;->c:[J

    iget-object v15, v8, Lad2;->g:[I

    iget-object v10, v8, Lad2;->f:[J

    invoke-static {v10, v1, v2, v7, v6}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result v19

    :goto_5
    if-ltz v19, :cond_8

    aget v20, v15, v19

    and-int/lit8 v20, v20, 0x1

    if-eqz v20, :cond_7

    move/from16 v6, v19

    :goto_6
    const/4 v7, -0x1

    goto :goto_7

    :cond_7
    add-int/lit8 v19, v19, -0x1

    goto :goto_5

    :cond_8
    const/4 v6, -0x1

    goto :goto_6

    :goto_7
    if-ne v6, v7, :cond_9

    invoke-virtual {v8, v1, v2}, Lad2;->a(J)I

    move-result v6

    :cond_9
    if-ne v6, v7, :cond_a

    goto :goto_8

    :cond_a
    aget-wide v6, v9, v6

    invoke-static {v6, v7, v13, v14}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v13

    :goto_8
    cmp-long v6, v3, v16

    if-eqz v6, :cond_f

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-static {v10, v3, v4, v7, v6}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result v10

    :goto_9
    if-ltz v10, :cond_c

    aget v19, v15, v10

    and-int/lit8 v19, v19, 0x1

    if-eqz v19, :cond_b

    :goto_a
    const/4 v15, -0x1

    goto :goto_b

    :cond_b
    add-int/lit8 v10, v10, -0x1

    goto :goto_9

    :cond_c
    const/4 v10, -0x1

    goto :goto_a

    :goto_b
    if-ne v10, v15, :cond_d

    invoke-virtual {v8, v3, v4}, Lad2;->a(J)I

    move-result v10

    :cond_d
    if-ne v10, v15, :cond_e

    goto :goto_c

    :cond_e
    aget-wide v8, v9, v10

    invoke-static {v8, v9, v11, v12}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v11

    goto :goto_c

    :cond_f
    const/4 v6, 0x0

    const/4 v7, 0x1

    const/4 v15, -0x1

    goto :goto_c

    :cond_10
    move v15, v10

    :goto_c
    add-int/lit8 v5, v5, 0x1

    move v10, v15

    goto :goto_4

    :cond_11
    new-instance v5, LXO1;

    invoke-direct {v5, v1, v2, v13, v14}, LXO1;-><init>(JJ)V

    cmp-long v1, v3, v16

    if-nez v1, :cond_12

    new-instance v1, LUO1;

    invoke-direct {v1, v5, v5}, LUO1;-><init>(LXO1;LXO1;)V

    return-object v1

    :cond_12
    new-instance v1, LXO1;

    invoke-direct {v1, v3, v4, v11, v12}, LXO1;-><init>(JJ)V

    new-instance v2, LUO1;

    invoke-direct {v2, v5, v1}, LUO1;-><init>(LXO1;LXO1;)V

    return-object v2
.end method

.method public final g()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final i()Ljava/util/List;
    .locals 1

    iget-object v0, p0, Lx21;->j:LgG1;

    return-object v0
.end method

.method public final k()J
    .locals 2

    iget-wide v0, p0, Lx21;->y:J

    return-wide v0
.end method

.method public final l(Lr50;)V
    .locals 2

    iget v0, p0, Lx21;->b:I

    and-int/lit8 v0, v0, 0x10

    if-nez v0, :cond_0

    new-instance v0, LZ22;

    iget-object v1, p0, Lx21;->a:LRP;

    invoke-direct {v0, p1, v1}, LZ22;-><init>(Lr50;LRP;)V

    move-object p1, v0

    :cond_0
    iput-object p1, p0, Lx21;->u:Lr50;

    return-void
.end method

.method public final m(J)V
    .locals 33

    move-object/from16 v1, p0

    :cond_0
    :goto_0
    iget-object v0, v1, Lx21;->g:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v2

    const/4 v3, 0x0

    if-nez v2, :cond_5f

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LUi;

    iget-wide v5, v2, LUi;->c:J

    cmp-long v2, v5, p1

    if-nez v2, :cond_5f

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    move-result-object v2

    move-object v5, v2

    check-cast v5, LUi;

    iget v2, v5, LWi;->b:I

    const v6, 0x6d6f6f76

    if-ne v2, v6, :cond_5e

    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iget v6, v1, Lx21;->z:I

    const/4 v13, 0x1

    if-ne v6, v13, :cond_1

    move v11, v13

    goto :goto_1

    :cond_1
    move v11, v3

    :goto_1
    new-instance v6, Lxf0;

    invoke-direct {v6}, Lxf0;-><init>()V

    const v7, 0x75647461

    invoke-virtual {v5, v7}, LUi;->u(I)LVi;

    move-result-object v7

    const v8, 0x68646c72    # 4.3148E24f

    const/4 v10, 0x4

    const v15, 0x696c7374

    const v4, 0x6d657461

    const/16 v9, 0x8

    if-eqz v7, :cond_3e

    sget-object v18, Lcj;->a:[B

    iget-object v7, v7, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    new-instance v12, Landroidx/media3/common/Metadata;

    move/from16 v19, v13

    new-array v13, v3, [Landroidx/media3/common/Metadata$Entry;

    invoke-direct {v12, v13}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    :goto_2
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v13

    if-lt v13, v9, :cond_3d

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v13

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v20

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    if-ne v3, v4, :cond_2d

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    add-int v3, v13, v20

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v22

    invoke-virtual {v7, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    if-eq v4, v8, :cond_2

    add-int/lit8 v22, v22, 0x4

    :cond_2
    move/from16 v4, v22

    invoke-virtual {v7, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    :goto_3
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v4

    if-ge v4, v3, :cond_2c

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v4

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v22

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v8

    if-ne v8, v15, :cond_2b

    invoke-virtual {v7, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    add-int v4, v4, v22

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    :goto_4
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v8

    if-ge v8, v4, :cond_29

    const-string v8, "Skipped unknown metadata entry: "

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v22

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v25

    add-int v15, v25, v22

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v9

    shr-int/lit8 v10, v9, 0x18

    and-int/lit16 v10, v10, 0xff

    const/16 v14, 0xa9

    move-object/from16 v29, v0

    const-string v0, "MetadataUtil"

    move/from16 v22, v4

    const-string v4, "TCON"

    if-eq v10, v14, :cond_1b

    const/16 v14, 0xfd

    if-ne v10, v14, :cond_3

    goto/16 :goto_b

    :cond_3
    const v10, 0x676e7265

    if-ne v9, v10, :cond_5

    :try_start_0
    invoke-static {v7}, Ln01;->d(Landroidx/media3/common/util/ParsableByteArray;)I

    move-result v8

    add-int/lit8 v8, v8, -0x1

    invoke-static {v8}, LEq0;->a(I)Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_4

    new-instance v0, LG82;

    invoke-static {v8}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v8

    const/4 v14, 0x0

    invoke-direct {v0, v4, v14, v8}, LG82;-><init>(Ljava/lang/String;Ljava/lang/String;LgG1;)V

    goto :goto_5

    :cond_4
    const/4 v14, 0x0

    const-string v4, "Failed to parse standard genre code"

    invoke-static {v0, v4}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object v0, v14

    :goto_5
    invoke-virtual {v7, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_e

    :cond_5
    const/4 v14, 0x0

    const v4, 0x6469736b

    if-ne v9, v4, :cond_6

    :try_start_1
    const-string v0, "TPOS"

    invoke-static {v9, v7, v0}, Ln01;->c(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto :goto_5

    :catchall_0
    move-exception v0

    goto/16 :goto_f

    :cond_6
    const v4, 0x74726b6e

    if-ne v9, v4, :cond_7

    const-string v0, "TRCK"

    invoke-static {v9, v7, v0}, Ln01;->c(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto :goto_5

    :cond_7
    const v4, 0x746d706f

    if-ne v9, v4, :cond_8

    const-string v0, "TBPM"

    move/from16 v4, v19

    const/4 v8, 0x0

    invoke-static {v9, v0, v7, v4, v8}, Ln01;->e(ILjava/lang/String;Landroidx/media3/common/util/ParsableByteArray;ZZ)LCq0;

    move-result-object v0

    goto :goto_5

    :cond_8
    const v4, 0x6370696c

    if-ne v9, v4, :cond_9

    const-string v0, "TCMP"

    const/4 v4, 0x1

    invoke-static {v9, v0, v7, v4, v4}, Ln01;->e(ILjava/lang/String;Landroidx/media3/common/util/ParsableByteArray;ZZ)LCq0;

    move-result-object v0

    goto :goto_5

    :cond_9
    const v4, 0x636f7672

    if-ne v9, v4, :cond_a

    invoke-static {v7}, Ln01;->b(Landroidx/media3/common/util/ParsableByteArray;)LGe;

    move-result-object v0

    goto :goto_5

    :cond_a
    const v4, 0x61415254

    if-ne v9, v4, :cond_b

    const-string v0, "TPE2"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto :goto_5

    :cond_b
    const v4, 0x736f6e6d

    if-ne v9, v4, :cond_c

    const-string v0, "TSOT"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto :goto_5

    :cond_c
    const v4, 0x736f616c

    if-ne v9, v4, :cond_d

    const-string v0, "TSOA"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto :goto_5

    :cond_d
    const v4, 0x736f6172

    if-ne v9, v4, :cond_e

    const-string v0, "TSOP"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto :goto_5

    :cond_e
    const v4, 0x736f6161

    if-ne v9, v4, :cond_f

    const-string v0, "TSO2"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_f
    const v4, 0x736f636f

    if-ne v9, v4, :cond_10

    const-string v0, "TSOC"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_10
    const v4, 0x72746e67

    if-ne v9, v4, :cond_11

    const-string v0, "ITUNESADVISORY"

    const/4 v8, 0x0

    invoke-static {v9, v0, v7, v8, v8}, Ln01;->e(ILjava/lang/String;Landroidx/media3/common/util/ParsableByteArray;ZZ)LCq0;

    move-result-object v0

    goto/16 :goto_5

    :cond_11
    const v4, 0x70676170

    if-ne v9, v4, :cond_12

    const-string v0, "ITUNESGAPLESS"

    const/4 v4, 0x1

    const/4 v8, 0x0

    invoke-static {v9, v0, v7, v8, v4}, Ln01;->e(ILjava/lang/String;Landroidx/media3/common/util/ParsableByteArray;ZZ)LCq0;

    move-result-object v0

    goto/16 :goto_5

    :cond_12
    const v4, 0x736f736e

    if-ne v9, v4, :cond_13

    const-string v0, "TVSHOWSORT"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_13
    const v4, 0x74767368

    if-ne v9, v4, :cond_14

    const-string v0, "TVSHOW"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_14
    const v4, 0x2d2d2d2d

    if-ne v9, v4, :cond_25

    move-object v8, v14

    move-object v9, v8

    const/4 v0, -0x1

    const/4 v4, -0x1

    :goto_6
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v10

    if-ge v10, v15, :cond_18

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v10

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v28

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v14

    move/from16 v30, v4

    const/4 v4, 0x4

    invoke-virtual {v7, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const v4, 0x6d65616e

    if-ne v14, v4, :cond_15

    add-int/lit8 v4, v28, -0xc

    invoke-virtual {v7, v4}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString(I)Ljava/lang/String;

    move-result-object v8

    :goto_7
    move/from16 v4, v30

    goto :goto_9

    :cond_15
    const v4, 0x6e616d65

    if-ne v14, v4, :cond_16

    add-int/lit8 v4, v28, -0xc

    invoke-virtual {v7, v4}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString(I)Ljava/lang/String;

    move-result-object v9

    goto :goto_7

    :cond_16
    const v4, 0x64617461

    if-ne v14, v4, :cond_17

    move v0, v10

    move/from16 v4, v28

    goto :goto_8

    :cond_17
    move/from16 v4, v30

    :goto_8
    add-int/lit8 v10, v28, -0xc

    invoke-virtual {v7, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :goto_9
    const/4 v14, 0x0

    goto :goto_6

    :cond_18
    move/from16 v30, v4

    if-eqz v8, :cond_1a

    if-eqz v9, :cond_1a

    const/4 v4, -0x1

    if-ne v0, v4, :cond_19

    goto :goto_a

    :cond_19
    invoke-virtual {v7, v0}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/16 v0, 0x10

    invoke-virtual {v7, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    add-int/lit8 v4, v30, -0x10

    invoke-virtual {v7, v4}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString(I)Ljava/lang/String;

    move-result-object v0

    new-instance v4, Lry0;

    invoke-direct {v4, v8, v9, v0}, Lry0;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    move-object v0, v4

    goto/16 :goto_5

    :cond_1a
    :goto_a
    const/4 v0, 0x0

    goto/16 :goto_5

    :cond_1b
    :goto_b
    const v10, 0xffffff

    and-int/2addr v10, v9

    const v14, 0x636d74

    if-ne v10, v14, :cond_1c

    invoke-static {v9, v7}, Ln01;->a(ILandroidx/media3/common/util/ParsableByteArray;)LAA;

    move-result-object v0

    goto/16 :goto_5

    :cond_1c
    const v14, 0x6e616d

    if-eq v10, v14, :cond_27

    const v14, 0x74726b

    if-ne v10, v14, :cond_1d

    goto/16 :goto_d

    :cond_1d
    const v14, 0x636f6d

    if-eq v10, v14, :cond_26

    const v14, 0x777274

    if-ne v10, v14, :cond_1e

    goto/16 :goto_c

    :cond_1e
    const v14, 0x646179

    if-ne v10, v14, :cond_1f

    const-string v0, "TDRC"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_1f
    const v14, 0x415254

    if-ne v10, v14, :cond_20

    const-string v0, "TPE1"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_20
    const v14, 0x746f6f

    if-ne v10, v14, :cond_21

    const-string v0, "TSSE"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_21
    const v14, 0x616c62

    if-ne v10, v14, :cond_22

    const-string v0, "TALB"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_22
    const v14, 0x6c7972

    if-ne v10, v14, :cond_23

    const-string v0, "USLT"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_23
    const v14, 0x67656e

    if-ne v10, v14, :cond_24

    invoke-static {v9, v7, v4}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_24
    const v4, 0x677270

    if-ne v10, v4, :cond_25

    const-string v0, "TIT1"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_25
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v9}, LWi;->h(I)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v4, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v0, v4}, Landroidx/media3/common/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {v7, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/4 v0, 0x0

    goto :goto_e

    :cond_26
    :goto_c
    :try_start_2
    const-string v0, "TCOM"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0

    goto/16 :goto_5

    :cond_27
    :goto_d
    const-string v0, "TIT2"

    invoke-static {v9, v7, v0}, Ln01;->f(ILandroidx/media3/common/util/ParsableByteArray;Ljava/lang/String;)LG82;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto/16 :goto_5

    :goto_e
    if-eqz v0, :cond_28

    invoke-virtual {v3, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_28
    move/from16 v4, v22

    move-object/from16 v0, v29

    const/16 v9, 0x8

    const/4 v10, 0x4

    const v15, 0x696c7374

    const/16 v19, 0x1

    goto/16 :goto_4

    :goto_f
    invoke-virtual {v7, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    throw v0

    :cond_29
    move-object/from16 v29, v0

    invoke-virtual {v3}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_2a

    :goto_10
    const/4 v0, 0x0

    goto :goto_11

    :cond_2a
    new-instance v0, Landroidx/media3/common/Metadata;

    invoke-direct {v0, v3}, Landroidx/media3/common/Metadata;-><init>(Ljava/util/List;)V

    goto :goto_11

    :cond_2b
    move-object/from16 v29, v0

    add-int v4, v4, v22

    invoke-virtual {v7, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const v8, 0x68646c72    # 4.3148E24f

    const/16 v9, 0x8

    const/4 v10, 0x4

    const v15, 0x696c7374

    const/16 v19, 0x1

    goto/16 :goto_3

    :cond_2c
    move-object/from16 v29, v0

    goto :goto_10

    :goto_11
    invoke-virtual {v12, v0}, Landroidx/media3/common/Metadata;->copyWithAppendedEntriesFrom(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v0

    :goto_12
    move-object v12, v0

    goto/16 :goto_1b

    :cond_2d
    move-object/from16 v29, v0

    const v0, 0x736d7461

    if-ne v3, v0, :cond_3b

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    add-int v0, v13, v20

    const/16 v3, 0xc

    invoke-virtual {v7, v3}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :goto_13
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    if-ge v3, v0, :cond_2e

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v8

    const v9, 0x73617574

    if-ne v8, v9, :cond_3a

    const/16 v8, 0x10

    if-ge v4, v8, :cond_2f

    :cond_2e
    :goto_14
    const/4 v3, 0x0

    goto/16 :goto_19

    :cond_2f
    const/4 v4, 0x4

    invoke-virtual {v7, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/4 v3, -0x1

    const/4 v4, 0x0

    const/4 v8, 0x0

    :goto_15
    const/4 v9, 0x2

    if-ge v4, v9, :cond_32

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v9

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v10

    if-nez v9, :cond_30

    move v3, v10

    goto :goto_16

    :cond_30
    const/4 v14, 0x1

    if-ne v9, v14, :cond_31

    move v8, v10

    :cond_31
    :goto_16
    add-int/lit8 v4, v4, 0x1

    goto :goto_15

    :cond_32
    const v4, -0x7fffffff

    const/16 v9, 0xc

    if-ne v3, v9, :cond_33

    const/16 v0, 0xf0

    goto :goto_18

    :cond_33
    const/16 v9, 0xd

    if-ne v3, v9, :cond_34

    const/16 v0, 0x78

    goto :goto_18

    :cond_34
    const/16 v9, 0x15

    if-eq v3, v9, :cond_36

    :cond_35
    :goto_17
    move v0, v4

    goto :goto_18

    :cond_36
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v3

    const/16 v9, 0x8

    if-lt v3, v9, :cond_35

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    add-int/2addr v3, v9

    if-le v3, v0, :cond_37

    goto :goto_17

    :cond_37
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v0

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    const/16 v9, 0xc

    if-lt v0, v9, :cond_35

    const v0, 0x73726672

    if-eq v3, v0, :cond_38

    goto :goto_17

    :cond_38
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedFixedPoint1616()I

    move-result v0

    :goto_18
    if-ne v0, v4, :cond_39

    goto :goto_14

    :cond_39
    new-instance v3, Landroidx/media3/common/Metadata;

    new-instance v4, LAW1;

    int-to-float v0, v0

    invoke-direct {v4, v0, v8}, LAW1;-><init>(FI)V

    const/4 v14, 0x1

    new-array v0, v14, [Landroidx/media3/common/Metadata$Entry;

    const/16 v21, 0x0

    aput-object v4, v0, v21

    invoke-direct {v3, v0}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    goto :goto_19

    :cond_3a
    add-int/2addr v3, v4

    invoke-virtual {v7, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_13

    :goto_19
    invoke-virtual {v12, v3}, Landroidx/media3/common/Metadata;->copyWithAppendedEntriesFrom(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v0

    goto/16 :goto_12

    :cond_3b
    const v0, -0x56878686

    if-ne v3, v0, :cond_3c

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v0

    const/4 v9, 0x2

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v7, v0}, Landroidx/media3/common/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    move-result-object v0

    const/16 v3, 0x2b

    invoke-virtual {v0, v3}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v3

    const/16 v4, 0x2d

    invoke-virtual {v0, v4}, Ljava/lang/String;->lastIndexOf(I)I

    move-result v4

    invoke-static {v3, v4}, Ljava/lang/Math;->max(II)I

    move-result v3

    const/4 v8, 0x0

    :try_start_3
    invoke-virtual {v0, v8, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v4

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v8

    const/4 v14, 0x1

    sub-int/2addr v8, v14

    invoke-virtual {v0, v3, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Float;->parseFloat(Ljava/lang/String;)F

    move-result v0

    new-instance v3, Landroidx/media3/common/Metadata;

    new-instance v8, Ly21;

    invoke-direct {v8, v4, v0}, Ly21;-><init>(FF)V

    new-array v0, v14, [Landroidx/media3/common/Metadata$Entry;

    const/16 v21, 0x0

    aput-object v8, v0, v21

    invoke-direct {v3, v0}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V
    :try_end_3
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_3 .. :try_end_3} :catch_0
    .catch Ljava/lang/NumberFormatException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_1a

    :catch_0
    const/4 v3, 0x0

    :goto_1a
    invoke-virtual {v12, v3}, Landroidx/media3/common/Metadata;->copyWithAppendedEntriesFrom(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v0

    goto/16 :goto_12

    :cond_3c
    :goto_1b
    add-int v13, v13, v20

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    move-object/from16 v0, v29

    const/4 v3, 0x0

    const v4, 0x6d657461

    const v8, 0x68646c72    # 4.3148E24f

    const/16 v9, 0x8

    const/4 v10, 0x4

    const v15, 0x696c7374

    const/16 v19, 0x1

    goto/16 :goto_2

    :cond_3d
    move-object/from16 v29, v0

    invoke-virtual {v6, v12}, Lxf0;->b(Landroidx/media3/common/Metadata;)V

    move-object v0, v12

    const v3, 0x6d657461

    goto :goto_1c

    :cond_3e
    move-object/from16 v29, v0

    move v3, v4

    const/4 v0, 0x0

    :goto_1c
    invoke-virtual {v5, v3}, LUi;->t(I)LUi;

    move-result-object v3

    if-eqz v3, :cond_47

    sget-object v4, Lcj;->a:[B

    const v4, 0x68646c72    # 4.3148E24f

    invoke-virtual {v3, v4}, LUi;->u(I)LVi;

    move-result-object v4

    const v7, 0x6b657973

    invoke-virtual {v3, v7}, LUi;->u(I)LVi;

    move-result-object v7

    const v8, 0x696c7374

    invoke-virtual {v3, v8}, LUi;->u(I)LVi;

    move-result-object v3

    if-eqz v4, :cond_47

    if-eqz v7, :cond_47

    if-eqz v3, :cond_47

    iget-object v4, v4, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v8, 0x10

    invoke-virtual {v4, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    const v8, 0x6d647461

    if-eq v4, v8, :cond_3f

    goto/16 :goto_22

    :cond_3f
    iget-object v4, v7, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v9, 0xc

    invoke-virtual {v4, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v7

    new-array v8, v7, [Ljava/lang/String;

    const/4 v9, 0x0

    :goto_1d
    if-ge v9, v7, :cond_40

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v10

    const/4 v12, 0x4

    invoke-virtual {v4, v12}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/16 v13, 0x8

    sub-int/2addr v10, v13

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    move-result-object v10

    aput-object v10, v8, v9

    add-int/lit8 v9, v9, 0x1

    goto :goto_1d

    :cond_40
    const/16 v13, 0x8

    iget-object v3, v3, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v3, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    :goto_1e
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v9

    if-le v9, v13, :cond_45

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v9

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v10

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v12

    const/16 v19, 0x1

    add-int/lit8 v12, v12, -0x1

    if-ltz v12, :cond_43

    if-ge v12, v7, :cond_43

    aget-object v12, v8, v12

    add-int v14, v9, v10

    :goto_1f
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v15

    if-ge v15, v14, :cond_42

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v16

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v13

    move-object/from16 v17, v6

    const v6, 0x64617461

    if-ne v13, v6, :cond_41

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v13

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v14

    add-int/lit8 v15, v16, -0x10

    new-array v6, v15, [B

    move/from16 v20, v7

    const/4 v7, 0x0

    invoke-virtual {v3, v6, v7, v15}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    new-instance v7, LgX0;

    invoke-direct {v7, v12, v6, v14, v13}, LgX0;-><init>(Ljava/lang/String;[BII)V

    goto :goto_20

    :cond_41
    move/from16 v20, v7

    add-int v15, v15, v16

    invoke-virtual {v3, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    move-object/from16 v6, v17

    const/16 v13, 0x8

    goto :goto_1f

    :cond_42
    move-object/from16 v17, v6

    move/from16 v20, v7

    const/4 v7, 0x0

    :goto_20
    if-eqz v7, :cond_44

    invoke-virtual {v4, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_21

    :cond_43
    move-object/from16 v17, v6

    move/from16 v20, v7

    const-string v6, "AtomParsers"

    const-string v7, "Skipped metadata with unknown key index: "

    invoke-static {v12, v7, v6}, LGD0;->q(ILjava/lang/String;Ljava/lang/String;)V

    :cond_44
    :goto_21
    add-int/2addr v9, v10

    invoke-virtual {v3, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    move-object/from16 v6, v17

    move/from16 v7, v20

    const/16 v13, 0x8

    goto :goto_1e

    :cond_45
    move-object/from16 v17, v6

    invoke-virtual {v4}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v3

    if-eqz v3, :cond_46

    goto :goto_23

    :cond_46
    new-instance v3, Landroidx/media3/common/Metadata;

    invoke-direct {v3, v4}, Landroidx/media3/common/Metadata;-><init>(Ljava/util/List;)V

    goto :goto_24

    :cond_47
    :goto_22
    move-object/from16 v17, v6

    :goto_23
    const/4 v3, 0x0

    :goto_24
    new-instance v4, Landroidx/media3/common/Metadata;

    const v6, 0x6d766864

    invoke-virtual {v5, v6}, LUi;->u(I)LVi;

    move-result-object v6

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LVi;

    iget-object v6, v6, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-static {v6}, Lcj;->c(Landroidx/media3/common/util/ParsableByteArray;)Lz21;

    move-result-object v6

    const/4 v14, 0x1

    new-array v7, v14, [Landroidx/media3/common/Metadata$Entry;

    const/16 v21, 0x0

    aput-object v6, v7, v21

    invoke-direct {v4, v7}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    iget v13, v1, Lx21;->b:I

    and-int/lit8 v6, v13, 0x1

    if-eqz v6, :cond_48

    const/4 v10, 0x1

    goto :goto_25

    :cond_48
    const/4 v10, 0x0

    :goto_25
    new-instance v12, LJr;

    const/16 v6, 0x12

    invoke-direct {v12, v6}, LJr;-><init>(I)V

    const-wide v7, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v9, 0x0

    move-object/from16 v6, v17

    invoke-static/range {v5 .. v12}, Lcj;->f(LUi;Lxf0;JLandroidx/media3/common/DrmInitData;ZZLDe0;)Ljava/util/ArrayList;

    move-result-object v5

    const/4 v9, -0x1

    const/4 v10, 0x0

    const/4 v11, 0x0

    const-wide v14, -0x7fffffffffffffffL    # -4.9E-324

    :goto_26
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v12

    const-wide/16 v16, 0x0

    if-ge v10, v12, :cond_58

    invoke-virtual {v5, v10}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Lad2;

    const-wide v22, -0x7fffffffffffffffL    # -4.9E-324

    iget v7, v12, Lad2;->b:I

    iget v8, v12, Lad2;->e:I

    if-nez v7, :cond_49

    move-object/from16 v20, v0

    move-object v0, v2

    move-object/from16 v24, v4

    move-object/from16 v25, v5

    move/from16 v27, v10

    move/from16 v28, v11

    const/4 v4, -0x1

    move-object v11, v3

    goto/16 :goto_2f

    :cond_49
    iget-object v7, v12, Lad2;->a:LPc2;

    move-object/from16 v18, v2

    move-object/from16 v20, v3

    iget-wide v2, v7, LPc2;->e:J

    move-wide/from16 v24, v2

    iget-object v2, v7, LPc2;->f:Landroidx/media3/common/Format;

    iget v3, v7, LPc2;->b:I

    cmp-long v26, v24, v22

    if-eqz v26, :cond_4a

    move-wide/from16 v31, v24

    move-object/from16 v24, v4

    move-object/from16 v25, v5

    move-wide/from16 v4, v31

    goto :goto_27

    :cond_4a
    move-object/from16 v24, v4

    move-object/from16 v25, v5

    iget-wide v4, v12, Lad2;->h:J

    :goto_27
    invoke-static {v14, v15, v4, v5}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v14

    move/from16 v26, v8

    new-instance v8, Lw21;

    move/from16 v27, v10

    iget-object v10, v1, Lx21;->u:Lr50;

    add-int/lit8 v28, v11, 0x1

    invoke-interface {v10, v11, v3}, Lr50;->n(II)LYc2;

    move-result-object v10

    invoke-direct {v8, v7, v12, v10}, Lw21;-><init>(LPc2;Lad2;LYc2;)V

    const-string v7, "audio/true-hd"

    iget-object v10, v2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v7, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4b

    mul-int/lit8 v7, v26, 0x10

    goto :goto_28

    :cond_4b
    add-int/lit8 v7, v26, 0x1e

    :goto_28
    invoke-virtual {v2}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v10

    invoke-virtual {v10, v7}, Landroidx/media3/common/Format$Builder;->setMaxInputSize(I)Landroidx/media3/common/Format$Builder;

    const/4 v7, 0x2

    if-ne v3, v7, :cond_4e

    and-int/lit8 v7, v13, 0x8

    if-eqz v7, :cond_4d

    iget v2, v2, Landroidx/media3/common/Format;->roleFlags:I

    const/4 v7, -0x1

    if-ne v9, v7, :cond_4c

    const/4 v7, 0x1

    goto :goto_29

    :cond_4c
    const/4 v7, 0x2

    :goto_29
    or-int/2addr v2, v7

    invoke-virtual {v10, v2}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    :cond_4d
    cmp-long v2, v4, v16

    if-lez v2, :cond_4e

    iget v2, v12, Lad2;->b:I

    if-lez v2, :cond_4e

    int-to-float v2, v2

    long-to-float v4, v4

    const v5, 0x49742400    # 1000000.0f

    div-float/2addr v4, v5

    div-float/2addr v2, v4

    invoke-virtual {v10, v2}, Landroidx/media3/common/Format$Builder;->setFrameRate(F)Landroidx/media3/common/Format$Builder;

    :cond_4e
    const/4 v4, 0x1

    if-ne v3, v4, :cond_4f

    iget v2, v6, Lxf0;->a:I

    const/4 v4, -0x1

    if-eq v2, v4, :cond_4f

    iget v5, v6, Lxf0;->b:I

    if-eq v5, v4, :cond_4f

    invoke-virtual {v10, v2}, Landroidx/media3/common/Format$Builder;->setEncoderDelay(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    iget v4, v6, Lxf0;->b:I

    invoke-virtual {v2, v4}, Landroidx/media3/common/Format$Builder;->setEncoderPadding(I)Landroidx/media3/common/Format$Builder;

    :cond_4f
    iget-object v2, v1, Lx21;->i:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_50

    const/4 v4, 0x0

    :goto_2a
    move-object/from16 v2, v24

    goto :goto_2b

    :cond_50
    new-instance v4, Landroidx/media3/common/Metadata;

    invoke-direct {v4, v2}, Landroidx/media3/common/Metadata;-><init>(Ljava/util/List;)V

    goto :goto_2a

    :goto_2b
    filled-new-array {v4, v0, v2}, [Landroidx/media3/common/Metadata;

    move-result-object v4

    new-instance v5, Landroidx/media3/common/Metadata;

    const/4 v7, 0x0

    new-array v11, v7, [Landroidx/media3/common/Metadata$Entry;

    invoke-direct {v5, v11}, Landroidx/media3/common/Metadata;-><init>([Landroidx/media3/common/Metadata$Entry;)V

    if-eqz v20, :cond_54

    const/4 v7, 0x0

    :goto_2c
    invoke-virtual/range {v20 .. v20}, Landroidx/media3/common/Metadata;->length()I

    move-result v11

    if-ge v7, v11, :cond_54

    move-object/from16 v11, v20

    invoke-virtual {v11, v7}, Landroidx/media3/common/Metadata;->get(I)Landroidx/media3/common/Metadata$Entry;

    move-result-object v12

    move-object/from16 v20, v0

    instance-of v0, v12, LgX0;

    if-eqz v0, :cond_53

    check-cast v12, LgX0;

    iget-object v0, v12, LgX0;->a:Ljava/lang/String;

    move-object/from16 v24, v2

    const-string v2, "com.android.capture.fps"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_52

    const/4 v0, 0x2

    if-ne v3, v0, :cond_51

    const/4 v0, 0x1

    new-array v2, v0, [Landroidx/media3/common/Metadata$Entry;

    const/16 v21, 0x0

    aput-object v12, v2, v21

    invoke-virtual {v5, v2}, Landroidx/media3/common/Metadata;->copyWithAppendedEntries([Landroidx/media3/common/Metadata$Entry;)Landroidx/media3/common/Metadata;

    move-result-object v2

    move-object v5, v2

    goto :goto_2d

    :cond_51
    const/16 v21, 0x0

    goto :goto_2d

    :cond_52
    const/4 v0, 0x1

    const/16 v21, 0x0

    new-array v2, v0, [Landroidx/media3/common/Metadata$Entry;

    aput-object v12, v2, v21

    invoke-virtual {v5, v2}, Landroidx/media3/common/Metadata;->copyWithAppendedEntries([Landroidx/media3/common/Metadata$Entry;)Landroidx/media3/common/Metadata;

    move-result-object v0

    move-object v5, v0

    goto :goto_2d

    :cond_53
    move-object/from16 v24, v2

    :goto_2d
    add-int/lit8 v7, v7, 0x1

    move-object/from16 v0, v20

    move-object/from16 v2, v24

    move-object/from16 v20, v11

    goto :goto_2c

    :cond_54
    move-object/from16 v24, v2

    move-object/from16 v11, v20

    move-object/from16 v20, v0

    const/4 v0, 0x0

    :goto_2e
    const/4 v2, 0x3

    if-ge v0, v2, :cond_55

    aget-object v2, v4, v0

    invoke-virtual {v5, v2}, Landroidx/media3/common/Metadata;->copyWithAppendedEntriesFrom(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Metadata;

    move-result-object v5

    add-int/lit8 v0, v0, 0x1

    goto :goto_2e

    :cond_55
    invoke-virtual {v5}, Landroidx/media3/common/Metadata;->length()I

    move-result v0

    if-lez v0, :cond_56

    invoke-virtual {v10, v5}, Landroidx/media3/common/Format$Builder;->setMetadata(Landroidx/media3/common/Metadata;)Landroidx/media3/common/Format$Builder;

    :cond_56
    iget-object v0, v8, Lw21;->c:LYc2;

    invoke-virtual {v10}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    invoke-interface {v0, v2}, LYc2;->c(Landroidx/media3/common/Format;)V

    const/4 v0, 0x2

    const/4 v4, -0x1

    if-ne v3, v0, :cond_57

    if-ne v9, v4, :cond_57

    invoke-virtual/range {v18 .. v18}, Ljava/util/ArrayList;->size()I

    move-result v9

    :cond_57
    move-object/from16 v0, v18

    invoke-virtual {v0, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_2f
    add-int/lit8 v10, v27, 0x1

    move-object v2, v0

    move-object v3, v11

    move-object/from16 v0, v20

    move-object/from16 v4, v24

    move-object/from16 v5, v25

    move/from16 v11, v28

    goto/16 :goto_26

    :cond_58
    move-object v0, v2

    const/4 v4, -0x1

    iput v9, v1, Lx21;->x:I

    iput-wide v14, v1, Lx21;->y:J

    const/4 v8, 0x0

    new-array v2, v8, [Lw21;

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lw21;

    iput-object v0, v1, Lx21;->v:[Lw21;

    array-length v2, v0

    new-array v2, v2, [[J

    array-length v3, v0

    new-array v3, v3, [I

    array-length v5, v0

    new-array v5, v5, [J

    array-length v6, v0

    new-array v6, v6, [Z

    const/4 v8, 0x0

    :goto_30
    array-length v7, v0

    if-ge v8, v7, :cond_59

    aget-object v7, v0, v8

    iget-object v7, v7, Lw21;->b:Lad2;

    iget v7, v7, Lad2;->b:I

    new-array v7, v7, [J

    aput-object v7, v2, v8

    aget-object v7, v0, v8

    iget-object v7, v7, Lw21;->b:Lad2;

    iget-object v7, v7, Lad2;->f:[J

    const/16 v21, 0x0

    aget-wide v9, v7, v21

    aput-wide v9, v5, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_30

    :cond_59
    const/4 v8, 0x0

    :goto_31
    array-length v7, v0

    if-ge v8, v7, :cond_5d

    const-wide v9, 0x7fffffffffffffffL

    move v7, v4

    move-wide v10, v9

    const/4 v9, 0x0

    :goto_32
    array-length v12, v0

    if-ge v9, v12, :cond_5b

    aget-boolean v12, v6, v9

    if-nez v12, :cond_5a

    aget-wide v12, v5, v9

    cmp-long v14, v12, v10

    if-gtz v14, :cond_5a

    move v7, v9

    move-wide v10, v12

    :cond_5a
    add-int/lit8 v9, v9, 0x1

    goto :goto_32

    :cond_5b
    aget v9, v3, v7

    aget-object v10, v2, v7

    aput-wide v16, v10, v9

    aget-object v11, v0, v7

    iget-object v11, v11, Lw21;->b:Lad2;

    iget-object v12, v11, Lad2;->d:[I

    aget v12, v12, v9

    int-to-long v12, v12

    add-long v16, v16, v12

    const/16 v19, 0x1

    add-int/lit8 v9, v9, 0x1

    aput v9, v3, v7

    array-length v10, v10

    if-ge v9, v10, :cond_5c

    iget-object v10, v11, Lad2;->f:[J

    aget-wide v9, v10, v9

    aput-wide v9, v5, v7

    goto :goto_31

    :cond_5c
    aput-boolean v19, v6, v7

    add-int/lit8 v8, v8, 0x1

    goto :goto_31

    :cond_5d
    iput-object v2, v1, Lx21;->w:[[J

    iget-object v0, v1, Lx21;->u:Lr50;

    invoke-interface {v0}, Lr50;->k()V

    iget-object v0, v1, Lx21;->u:Lr50;

    invoke-interface {v0, v1}, Lr50;->h(LVO1;)V

    invoke-virtual/range {v29 .. v29}, Ljava/util/ArrayDeque;->clear()V

    const/4 v0, 0x2

    iput v0, v1, Lx21;->k:I

    goto/16 :goto_0

    :cond_5e
    move-object/from16 v29, v0

    invoke-virtual/range {v29 .. v29}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual/range {v29 .. v29}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LUi;

    iget-object v0, v0, LUi;->e:Ljava/util/ArrayList;

    invoke-virtual {v0, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_5f
    iget v0, v1, Lx21;->k:I

    const/4 v9, 0x2

    if-eq v0, v9, :cond_60

    const/4 v8, 0x0

    iput v8, v1, Lx21;->k:I

    iput v8, v1, Lx21;->n:I

    :cond_60
    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
