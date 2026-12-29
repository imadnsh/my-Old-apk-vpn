.class public final LCK0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LGg2;
.implements LIO1;


# instance fields
.field public a:I

.field public b:Ljava/lang/Object;

.field public final c:Ljava/lang/Object;

.field public final d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method public constructor <init>(LJK;LWi;Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    const-string v0, "configuration"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 20
    iget v0, p2, LWi;->b:I

    .line 21
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 22
    iput v0, p0, LCK0;->a:I

    .line 23
    iput-object p1, p0, LCK0;->b:Ljava/lang/Object;

    .line 24
    iput-object p2, p0, LCK0;->c:Ljava/lang/Object;

    .line 25
    iput-object p3, p0, LCK0;->d:Ljava/lang/Object;

    .line 26
    iput-object p4, p0, LCK0;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LTs;LnM;LQA0;I)V
    .locals 1

    const-string v0, "c"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "typeParameterOwner"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 8
    iput-object p1, p0, LCK0;->b:Ljava/lang/Object;

    .line 9
    iput-object p2, p0, LCK0;->c:Ljava/lang/Object;

    .line 10
    iput p4, p0, LCK0;->a:I

    .line 11
    invoke-interface {p3}, LQA0;->getTypeParameters()Ljava/util/ArrayList;

    move-result-object p1

    .line 12
    new-instance p2, Ljava/util/LinkedHashMap;

    invoke-direct {p2}, Ljava/util/LinkedHashMap;-><init>()V

    .line 13
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 p3, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p4

    if-eqz p4, :cond_0

    add-int/lit8 p4, p3, 0x1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    .line 14
    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {p2, v0, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move p3, p4

    goto :goto_0

    .line 15
    :cond_0
    iput-object p2, p0, LCK0;->d:Ljava/lang/Object;

    .line 16
    iget-object p1, p0, LCK0;->b:Ljava/lang/Object;

    check-cast p1, LTs;

    .line 17
    iget-object p1, p1, LTs;->b:Ljava/lang/Object;

    check-cast p1, LsA0;

    .line 18
    iget-object p1, p1, LsA0;->a:LV02;

    .line 19
    new-instance p2, LH;

    const/16 p3, 0x14

    invoke-direct {p2, p0, p3}, LH;-><init>(Ljava/lang/Object;I)V

    check-cast p1, LyR0;

    invoke-virtual {p1, p2}, LyR0;->c(Lkotlin/jvm/functions/Function1;)LwR0;

    move-result-object p1

    iput-object p1, p0, LCK0;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(Laf2;I)V
    .locals 1

    .line 27
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCK0;->e:Ljava/lang/Object;

    .line 28
    new-instance p1, Landroidx/media3/common/util/ParsableBitArray;

    const/4 v0, 0x5

    new-array v0, v0, [B

    invoke-direct {p1, v0}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    iput-object p1, p0, LCK0;->b:Ljava/lang/Object;

    .line 29
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LCK0;->c:Ljava/lang/Object;

    .line 30
    new-instance p1, Landroid/util/SparseIntArray;

    invoke-direct {p1}, Landroid/util/SparseIntArray;-><init>()V

    iput-object p1, p0, LCK0;->d:Ljava/lang/Object;

    .line 31
    iput p2, p0, LCK0;->a:I

    return-void
.end method

.method public constructor <init>(LoK0;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LCK0;->b:Ljava/lang/Object;

    .line 2
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    new-instance v0, LyV0;

    const/4 v1, 0x0

    .line 3
    invoke-direct {v0, v1, v1}, LyV0;-><init>(II)V

    .line 4
    invoke-virtual {p1, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iput-object p1, p0, LCK0;->c:Ljava/lang/Object;

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LCK0;->d:Ljava/lang/Object;

    .line 6
    sget-object p1, Ls00;->a:Ls00;

    iput-object p1, p0, LCK0;->e:Ljava/lang/Object;

    return-void
.end method

.method public static c(Ljava/lang/String;)V
    .locals 7

    const-string v0, ":memory:"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    const/4 v1, 0x1

    sub-int/2addr v0, v1

    const/4 v2, 0x0

    move v3, v2

    move v4, v3

    :goto_0
    if-gt v3, v0, :cond_5

    if-nez v4, :cond_0

    move v5, v3

    goto :goto_1

    :cond_0
    move v5, v0

    :goto_1
    invoke-virtual {p0, v5}, Ljava/lang/String;->charAt(I)C

    move-result v5

    const/16 v6, 0x20

    invoke-static {v5, v6}, Lbz0;->u(II)I

    move-result v5

    if-gtz v5, :cond_1

    move v5, v1

    goto :goto_2

    :cond_1
    move v5, v2

    :goto_2
    if-nez v4, :cond_3

    if-nez v5, :cond_2

    move v4, v1

    goto :goto_0

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_3
    if-nez v5, :cond_4

    goto :goto_3

    :cond_4
    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_5
    :goto_3
    add-int/2addr v0, v1

    invoke-virtual {p0, v3, v0}, Ljava/lang/String;->subSequence(II)Ljava/lang/CharSequence;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_6

    goto :goto_4

    :cond_6
    const-string v0, "deleting the database file: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "SupportSQLite"

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_0
    new-instance v0, Ljava/io/File;

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Landroid/database/sqlite/SQLiteDatabase;->deleteDatabase(Ljava/io/File;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p0

    const-string v0, "delete failed: "

    invoke-static {v1, v0, p0}, Lio/sentry/android/core/S;->A(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_7
    :goto_4
    return-void
.end method


# virtual methods
.method public a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 37

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v0, LCK0;->c:Ljava/lang/Object;

    check-cast v2, Landroid/util/SparseArray;

    iget-object v3, v0, LCK0;->d:Ljava/lang/Object;

    check-cast v3, Landroid/util/SparseIntArray;

    iget-object v4, v0, LCK0;->b:Ljava/lang/Object;

    check-cast v4, Landroidx/media3/common/util/ParsableBitArray;

    iget-object v5, v0, LCK0;->e:Ljava/lang/Object;

    check-cast v5, Laf2;

    iget-object v6, v5, Laf2;->i:Landroid/util/SparseArray;

    iget-object v7, v5, Laf2;->j:Landroid/util/SparseBooleanArray;

    iget-object v8, v5, Laf2;->g:Lcf2;

    iget-object v9, v5, Laf2;->d:Ljava/util/List;

    iget v10, v5, Laf2;->a:I

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v11

    const/4 v12, 0x2

    if-eq v11, v12, :cond_0

    goto/16 :goto_14

    :cond_0
    const/4 v11, 0x0

    const/4 v13, 0x1

    if-eq v10, v13, :cond_2

    if-eq v10, v12, :cond_2

    iget v14, v5, Laf2;->o:I

    if-ne v14, v13, :cond_1

    goto :goto_0

    :cond_1
    new-instance v14, Landroidx/media3/common/util/TimestampAdjuster;

    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {v15}, Landroidx/media3/common/util/TimestampAdjuster;->getFirstSampleTimestampUs()J

    move-result-wide v12

    invoke-direct {v14, v12, v13}, Landroidx/media3/common/util/TimestampAdjuster;-><init>(J)V

    invoke-interface {v9, v14}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_2
    :goto_0
    invoke-interface {v9, v11}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    move-object v14, v9

    check-cast v14, Landroidx/media3/common/util/TimestampAdjuster;

    :goto_1
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v9

    and-int/lit16 v9, v9, 0x80

    if-nez v9, :cond_3

    goto/16 :goto_14

    :cond_3
    const/4 v9, 0x1

    invoke-virtual {v1, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v9

    const/4 v12, 0x3

    invoke-virtual {v1, v12}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/4 v13, 0x2

    invoke-virtual {v1, v4, v13}, Landroidx/media3/common/util/ParsableByteArray;->readBytes(Landroidx/media3/common/util/ParsableBitArray;I)V

    invoke-virtual {v4, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v15, 0xd

    invoke-virtual {v4, v15}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v11

    iput v11, v5, Laf2;->u:I

    invoke-virtual {v1, v4, v13}, Landroidx/media3/common/util/ParsableByteArray;->readBytes(Landroidx/media3/common/util/ParsableBitArray;I)V

    const/4 v11, 0x4

    invoke-virtual {v4, v11}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v11, 0xc

    invoke-virtual {v4, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v15

    invoke-virtual {v1, v15}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/16 v15, 0x2000

    const/16 v11, 0x15

    if-ne v10, v13, :cond_4

    iget-object v13, v5, Laf2;->s:Ldf2;

    if-nez v13, :cond_4

    new-instance v18, Laa;

    const/16 v22, 0x0

    sget-object v23, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    const/16 v19, 0x15

    const/16 v20, 0x0

    const/16 v21, 0x0

    invoke-direct/range {v18 .. v23}, Laa;-><init>(ILjava/lang/String;ILjava/util/ArrayList;[B)V

    move-object/from16 v13, v18

    move-object v12, v8

    check-cast v12, LpQ;

    invoke-virtual {v12, v11, v13}, LpQ;->a(ILaa;)Ldf2;

    move-result-object v12

    iput-object v12, v5, Laf2;->s:Ldf2;

    if-eqz v12, :cond_4

    iget-object v13, v5, Laf2;->n:Lr50;

    move-object/from16 v19, v8

    new-instance v8, LUL;

    invoke-direct {v8, v9, v11, v15}, LUL;-><init>(III)V

    invoke-interface {v12, v14, v13, v8}, Ldf2;->b(Landroidx/media3/common/util/TimestampAdjuster;Lr50;LUL;)V

    goto :goto_2

    :cond_4
    move-object/from16 v19, v8

    :goto_2
    invoke-virtual {v2}, Landroid/util/SparseArray;->clear()V

    invoke-virtual {v3}, Landroid/util/SparseIntArray;->clear()V

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    :goto_3
    if-lez v8, :cond_1d

    const/4 v12, 0x5

    invoke-virtual {v1, v4, v12}, Landroidx/media3/common/util/ParsableByteArray;->readBytes(Landroidx/media3/common/util/ParsableBitArray;I)V

    const/16 v13, 0x8

    invoke-virtual {v4, v13}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    const/4 v15, 0x3

    invoke-virtual {v4, v15}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v15, 0xd

    invoke-virtual {v4, v15}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v11

    const/4 v15, 0x4

    invoke-virtual {v4, v15}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/16 v15, 0xc

    invoke-virtual {v4, v15}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v17

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v15

    add-int v12, v15, v17

    const/16 v24, -0x1

    const/16 v25, 0x0

    move/from16 v27, v24

    move-object/from16 v28, v25

    move-object/from16 v30, v28

    const/16 v29, 0x0

    move-object/from16 v24, v4

    :goto_4
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v4

    if-ge v4, v12, :cond_15

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v4

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v25

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v26

    move/from16 v32, v8

    add-int v8, v26, v25

    if-le v8, v12, :cond_5

    :goto_5
    move-object/from16 v16, v6

    move-object/from16 v34, v14

    const/4 v8, 0x4

    goto/16 :goto_b

    :cond_5
    const/16 v25, 0xac

    const/16 v26, 0x87

    const/16 v31, 0x81

    const/4 v0, 0x5

    if-ne v4, v0, :cond_a

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v33

    const-wide/32 v35, 0x41432d33

    cmp-long v0, v33, v35

    if-nez v0, :cond_6

    move/from16 v27, v31

    goto :goto_7

    :cond_6
    const-wide/32 v35, 0x45414333

    cmp-long v0, v33, v35

    if-nez v0, :cond_7

    move/from16 v27, v26

    goto :goto_7

    :cond_7
    const-wide/32 v35, 0x41432d34

    cmp-long v0, v33, v35

    if-nez v0, :cond_8

    :goto_6
    move/from16 v27, v25

    goto :goto_7

    :cond_8
    const-wide/32 v25, 0x48455643

    cmp-long v0, v33, v25

    if-nez v0, :cond_9

    const/16 v27, 0x24

    :cond_9
    :goto_7
    move-object/from16 v16, v6

    move/from16 v18, v8

    move-object/from16 v34, v14

    :goto_8
    const/4 v8, 0x4

    goto/16 :goto_a

    :cond_a
    const/16 v0, 0x6a

    if-ne v4, v0, :cond_b

    move-object/from16 v16, v6

    move/from16 v18, v8

    move-object/from16 v34, v14

    move/from16 v27, v31

    goto :goto_8

    :cond_b
    const/16 v0, 0x7a

    if-ne v4, v0, :cond_c

    move-object/from16 v16, v6

    move/from16 v18, v8

    move-object/from16 v34, v14

    move/from16 v27, v26

    goto :goto_8

    :cond_c
    const/16 v0, 0x7f

    if-ne v4, v0, :cond_f

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    const/16 v4, 0x15

    if-ne v0, v4, :cond_d

    goto :goto_6

    :cond_d
    const/16 v4, 0xe

    if-ne v0, v4, :cond_e

    const/16 v27, 0x88

    goto :goto_7

    :cond_e
    const/16 v4, 0x21

    if-ne v0, v4, :cond_9

    const/16 v27, 0x8b

    goto :goto_7

    :cond_f
    const/16 v0, 0x7b

    if-ne v4, v0, :cond_10

    const/16 v0, 0x8a

    move/from16 v27, v0

    goto :goto_7

    :cond_10
    const/16 v0, 0xa

    if-ne v4, v0, :cond_11

    const/4 v0, 0x3

    invoke-virtual {v1, v0}, Landroidx/media3/common/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v29

    move-object/from16 v28, v4

    goto :goto_7

    :cond_11
    const/16 v0, 0x59

    if-ne v4, v0, :cond_13

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    :goto_9
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v0

    if-ge v0, v8, :cond_12

    const/4 v0, 0x3

    invoke-virtual {v1, v0}, Landroidx/media3/common/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    move-result-object v18

    invoke-virtual/range {v18 .. v18}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-object/from16 v16, v6

    move/from16 v18, v8

    const/4 v8, 0x4

    new-array v6, v8, [B

    move-object/from16 v34, v14

    const/4 v14, 0x0

    invoke-virtual {v1, v6, v14, v8}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    new-instance v14, Lbf2;

    invoke-direct {v14, v0, v6}, Lbf2;-><init>(Ljava/lang/String;[B)V

    invoke-virtual {v4, v14}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object/from16 v6, v16

    move/from16 v8, v18

    move-object/from16 v14, v34

    goto :goto_9

    :cond_12
    move-object/from16 v16, v6

    move/from16 v18, v8

    move-object/from16 v34, v14

    const/4 v8, 0x4

    move-object/from16 v30, v4

    const/16 v27, 0x59

    goto :goto_a

    :cond_13
    move-object/from16 v16, v6

    move/from16 v18, v8

    move-object/from16 v34, v14

    const/4 v8, 0x4

    const/16 v0, 0x6f

    if-ne v4, v0, :cond_14

    const/16 v0, 0x101

    move/from16 v27, v0

    :cond_14
    :goto_a
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v0

    sub-int v0, v18, v0

    invoke-virtual {v1, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    move-object/from16 v0, p0

    move-object/from16 v6, v16

    move/from16 v8, v32

    move-object/from16 v14, v34

    goto/16 :goto_4

    :cond_15
    move/from16 v32, v8

    goto/16 :goto_5

    :goto_b
    invoke-virtual {v1, v12}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    new-instance v26, Laa;

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    invoke-static {v0, v15, v12}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v31

    invoke-direct/range {v26 .. v31}, Laa;-><init>(ILjava/lang/String;ILjava/util/ArrayList;[B)V

    move-object/from16 v0, v26

    const/4 v4, 0x6

    if-eq v13, v4, :cond_16

    const/4 v4, 0x5

    if-ne v13, v4, :cond_17

    :cond_16
    move/from16 v13, v27

    :cond_17
    add-int/lit8 v17, v17, 0x5

    sub-int v4, v32, v17

    const/4 v6, 0x2

    if-ne v10, v6, :cond_18

    move v12, v13

    goto :goto_c

    :cond_18
    move v12, v11

    :goto_c
    invoke-virtual {v7, v12}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v14

    if-eqz v14, :cond_19

    const/16 v14, 0x15

    goto :goto_e

    :cond_19
    const/16 v14, 0x15

    if-ne v10, v6, :cond_1a

    if-ne v13, v14, :cond_1a

    iget-object v0, v5, Laf2;->s:Ldf2;

    goto :goto_d

    :cond_1a
    move-object/from16 v15, v19

    check-cast v15, LpQ;

    invoke-virtual {v15, v13, v0}, LpQ;->a(ILaa;)Ldf2;

    move-result-object v0

    :goto_d
    if-ne v10, v6, :cond_1b

    const/16 v6, 0x2000

    invoke-virtual {v3, v12, v6}, Landroid/util/SparseIntArray;->get(II)I

    move-result v13

    if-ge v11, v13, :cond_1c

    :cond_1b
    invoke-virtual {v3, v12, v11}, Landroid/util/SparseIntArray;->put(II)V

    invoke-virtual {v2, v12, v0}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    :cond_1c
    :goto_e
    move-object/from16 v0, p0

    move v8, v4

    move v11, v14

    move-object/from16 v6, v16

    move-object/from16 v4, v24

    move-object/from16 v14, v34

    const/16 v15, 0x2000

    goto/16 :goto_3

    :cond_1d
    move-object/from16 v16, v6

    move-object/from16 v34, v14

    invoke-virtual {v3}, Landroid/util/SparseIntArray;->size()I

    move-result v0

    const/4 v14, 0x0

    :goto_f
    if-ge v14, v0, :cond_20

    invoke-virtual {v3, v14}, Landroid/util/SparseIntArray;->keyAt(I)I

    move-result v1

    invoke-virtual {v3, v14}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v4

    const/4 v6, 0x1

    invoke-virtual {v7, v1, v6}, Landroid/util/SparseBooleanArray;->put(IZ)V

    iget-object v8, v5, Laf2;->k:Landroid/util/SparseBooleanArray;

    invoke-virtual {v8, v4, v6}, Landroid/util/SparseBooleanArray;->put(IZ)V

    invoke-virtual {v2, v14}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ldf2;

    if-eqz v6, :cond_1f

    iget-object v8, v5, Laf2;->s:Ldf2;

    if-eq v6, v8, :cond_1e

    iget-object v8, v5, Laf2;->n:Lr50;

    new-instance v11, LUL;

    const/16 v12, 0x2000

    invoke-direct {v11, v9, v1, v12}, LUL;-><init>(III)V

    move-object/from16 v1, v34

    invoke-interface {v6, v1, v8, v11}, Ldf2;->b(Landroidx/media3/common/util/TimestampAdjuster;Lr50;LUL;)V

    :goto_10
    move-object/from16 v8, v16

    goto :goto_11

    :cond_1e
    move-object/from16 v1, v34

    const/16 v12, 0x2000

    goto :goto_10

    :goto_11
    invoke-virtual {v8, v4, v6}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_12

    :cond_1f
    move-object/from16 v8, v16

    move-object/from16 v1, v34

    const/16 v12, 0x2000

    :goto_12
    add-int/lit8 v14, v14, 0x1

    move-object/from16 v34, v1

    move-object/from16 v16, v8

    goto :goto_f

    :cond_20
    move-object/from16 v8, v16

    const/4 v6, 0x2

    if-ne v10, v6, :cond_22

    iget-boolean v0, v5, Laf2;->p:Z

    if-nez v0, :cond_21

    iget-object v0, v5, Laf2;->n:Lr50;

    invoke-interface {v0}, Lr50;->k()V

    const/4 v14, 0x0

    iput v14, v5, Laf2;->o:I

    const/4 v6, 0x1

    iput-boolean v6, v5, Laf2;->p:Z

    return-void

    :cond_21
    move-object/from16 v0, p0

    goto :goto_14

    :cond_22
    move-object/from16 v0, p0

    const/4 v6, 0x1

    const/4 v14, 0x0

    iget v1, v0, LCK0;->a:I

    invoke-virtual {v8, v1}, Landroid/util/SparseArray;->remove(I)V

    if-ne v10, v6, :cond_23

    move v11, v14

    goto :goto_13

    :cond_23
    iget v1, v5, Laf2;->o:I

    add-int/lit8 v11, v1, -0x1

    :goto_13
    iput v11, v5, Laf2;->o:I

    if-nez v11, :cond_24

    iget-object v1, v5, Laf2;->n:Lr50;

    invoke-interface {v1}, Lr50;->k()V

    iput-boolean v6, v5, Laf2;->p:Z

    :cond_24
    :goto_14
    return-void
.end method

.method public b(Landroidx/media3/common/util/TimestampAdjuster;Lr50;LUL;)V
    .locals 0

    return-void
.end method

.method public d(I)Lqc0;
    .locals 7

    iget v0, p0, LCK0;->a:I

    mul-int/2addr p1, v0

    new-instance v1, Lqc0;

    invoke-virtual {p0}, LCK0;->f()I

    move-result v2

    sub-int/2addr v2, p1

    if-le v0, v2, :cond_0

    move v0, v2

    :cond_0
    const/4 v2, 0x0

    if-gez v0, :cond_1

    move v0, v2

    :cond_1
    iget-object v3, p0, LCK0;->e:Ljava/lang/Object;

    invoke-interface {v3}, Ljava/util/List;->size()I

    move-result v3

    if-ne v0, v3, :cond_2

    iget-object v0, p0, LCK0;->e:Ljava/lang/Object;

    goto :goto_1

    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3, v0}, Ljava/util/ArrayList;-><init>(I)V

    :goto_0
    if-ge v2, v0, :cond_3

    const/4 v4, 0x1

    int-to-long v4, v4

    new-instance v6, LGi0;

    invoke-direct {v6, v4, v5}, LGi0;-><init>(J)V

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    iput-object v3, p0, LCK0;->e:Ljava/lang/Object;

    move-object v0, v3

    :goto_1
    invoke-direct {v1, p1, v0}, Lqc0;-><init>(ILjava/util/List;)V

    return-object v1
.end method

.method public e(I)I
    .locals 1

    invoke-virtual {p0}, LCK0;->f()I

    move-result v0

    if-gtz v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-virtual {p0}, LCK0;->f()I

    move-result v0

    if-ge p1, v0, :cond_1

    goto :goto_0

    :cond_1
    const-string v0, "ItemIndex > total count"

    invoke-static {v0}, Lvw0;->a(Ljava/lang/String;)V

    :goto_0
    iget v0, p0, LCK0;->a:I

    div-int/2addr p1, v0

    return p1
.end method

.method public f()I
    .locals 1

    iget-object v0, p0, LCK0;->b:Ljava/lang/Object;

    check-cast v0, LoK0;

    iget-object v0, v0, LoK0;->g:LH9;

    iget v0, v0, LH9;->b:I

    return v0
.end method

.method public g(Lce0;)V
    .locals 0

    return-void
.end method

.method public h(LBF1;)LEg2;
    .locals 1

    const-string v0, "javaTypeParameter"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LCK0;->e:Ljava/lang/Object;

    check-cast v0, LwR0;

    invoke-virtual {v0, p1}, LwR0;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LpL0;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    iget-object v0, p0, LCK0;->b:Ljava/lang/Object;

    check-cast v0, LTs;

    iget-object v0, v0, LTs;->c:Ljava/lang/Object;

    check-cast v0, LGg2;

    invoke-interface {v0, p1}, LGg2;->h(LBF1;)LEg2;

    move-result-object p1

    return-object p1
.end method

.method public i(Lce0;)V
    .locals 4

    iget-object v0, p0, LCK0;->c:Ljava/lang/Object;

    check-cast v0, LWi;

    const-string v1, "SELECT count(*) FROM sqlite_master WHERE name != \'android_metadata\'"

    invoke-virtual {p1, v1}, Lce0;->V(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v1

    :try_start_0
    invoke-interface {v1}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    invoke-interface {v1, v3}, Landroid/database/Cursor;->getInt(I)I

    move-result v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v2, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/io/Closeable;->close()V

    invoke-virtual {v0, p1}, LWi;->f(Lce0;)V

    if-nez v3, :cond_2

    invoke-virtual {v0, p1}, LWi;->r(Lce0;)LvJ1;

    move-result-object v1

    iget-boolean v2, v1, LvJ1;->a:Z

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Pre-packaged database has an invalid schema: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, LvJ1;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    :goto_1
    invoke-virtual {p0, p1}, LCK0;->m(Lce0;)V

    invoke-virtual {v0, p1}, LWi;->o(Lce0;)V

    return-void

    :goto_2
    :try_start_1
    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v0

    invoke-static {v1, p1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public j(Lce0;)V
    .locals 6

    iget-object v0, p0, LCK0;->c:Ljava/lang/Object;

    check-cast v0, LWi;

    iget-object v1, p0, LCK0;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    const-string v2, "SELECT 1 FROM sqlite_master WHERE type = \'table\' AND name=\'room_master_table\'"

    invoke-virtual {p1, v2}, Lce0;->V(Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v2

    :try_start_0
    invoke-interface {v2}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v3

    const/4 v4, 0x0

    if-eqz v3, :cond_0

    invoke-interface {v2, v4}, Landroid/database/Cursor;->getInt(I)I

    move-result v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v3, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_4

    :cond_0
    move v3, v4

    :goto_0
    invoke-interface {v2}, Ljava/io/Closeable;->close()V

    const/4 v2, 0x0

    if-eqz v3, :cond_3

    new-instance v3, LHU1;

    const-string v5, "SELECT identity_hash FROM room_master_table WHERE id = 42 LIMIT 1"

    invoke-direct {v3, v5}, LHU1;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v3}, Lce0;->l(Lz32;)Landroid/database/Cursor;

    move-result-object v3

    :try_start_1
    invoke-interface {v3}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v3, v4}, Landroid/database/Cursor;->getString(I)Ljava/lang/String;

    move-result-object v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    goto :goto_2

    :cond_1
    move-object v4, v2

    :goto_1
    invoke-interface {v3}, Ljava/io/Closeable;->close()V

    invoke-virtual {v1, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_4

    iget-object v3, p0, LCK0;->e:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    goto :goto_3

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Room cannot verify the data integrity. Looks like you\'ve changed schema but forgot to update the version number. You can simply fix this by increasing the version number. Expected identity hash: "

    const-string v2, ", found: "

    invoke-static {v0, v1, v2, v4}, LMm1;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_2
    :try_start_2
    throw p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :catchall_2
    move-exception v0

    invoke-static {v3, p1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    :cond_3
    invoke-virtual {v0, p1}, LWi;->r(Lce0;)LvJ1;

    move-result-object v1

    iget-boolean v3, v1, LvJ1;->a:Z

    if-eqz v3, :cond_5

    invoke-virtual {p0, p1}, LCK0;->m(Lce0;)V

    :cond_4
    :goto_3
    invoke-virtual {v0, p1}, LWi;->p(Lce0;)V

    iput-object v2, p0, LCK0;->b:Ljava/lang/Object;

    return-void

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "Pre-packaged database has an invalid schema: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, v1, LvJ1;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :goto_4
    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    :catchall_3
    move-exception v0

    invoke-static {v2, p1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0
.end method

.method public k(Lce0;II)V
    .locals 12

    iget-object v0, p0, LCK0;->c:Ljava/lang/Object;

    check-cast v0, LWi;

    iget-object v1, p0, LCK0;->b:Ljava/lang/Object;

    check-cast v1, LJK;

    if-eqz v1, :cond_c

    iget-object v1, v1, LJK;->d:LK71;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-ne p2, p3, :cond_0

    sget-object v1, Ls00;->a:Ls00;

    goto/16 :goto_6

    :cond_0
    const/4 v2, 0x0

    const/4 v3, 0x1

    if-le p3, p2, :cond_1

    move v4, v3

    goto :goto_0

    :cond_1
    move v4, v2

    :goto_0
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    move v6, p2

    :cond_2
    if-eqz v4, :cond_3

    if-ge v6, p3, :cond_9

    goto :goto_1

    :cond_3
    if-le v6, p3, :cond_9

    :goto_1
    iget-object v7, v1, LK71;->b:Ljava/lang/Object;

    check-cast v7, Ljava/util/LinkedHashMap;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/util/TreeMap;

    if-nez v7, :cond_4

    goto :goto_5

    :cond_4
    if-eqz v4, :cond_5

    invoke-virtual {v7}, Ljava/util/TreeMap;->descendingKeySet()Ljava/util/NavigableSet;

    move-result-object v8

    goto :goto_2

    :cond_5
    invoke-virtual {v7}, Ljava/util/TreeMap;->keySet()Ljava/util/Set;

    move-result-object v8

    :goto_2
    invoke-interface {v8}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v8

    :cond_6
    invoke-interface {v8}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-eqz v9, :cond_8

    invoke-interface {v8}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Integer;

    const-string v10, "targetVersion"

    if-eqz v4, :cond_7

    add-int/lit8 v11, v6, 0x1

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v10

    if-gt v11, v10, :cond_6

    if-gt v10, p3, :cond_6

    goto :goto_3

    :cond_7
    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v10

    if-gt p3, v10, :cond_6

    if-ge v10, v6, :cond_6

    :goto_3
    invoke-virtual {v7, v9}, Ljava/util/TreeMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v6

    move v7, v3

    goto :goto_4

    :cond_8
    move v7, v2

    :goto_4
    if-nez v7, :cond_2

    :goto_5
    const/4 v1, 0x0

    goto :goto_6

    :cond_9
    move-object v1, v5

    :goto_6
    if-eqz v1, :cond_c

    invoke-virtual {v0, p1}, LWi;->q(Lce0;)V

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_7
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_a

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lp01;

    invoke-virtual {p3, p1}, Lp01;->a(Lce0;)V

    goto :goto_7

    :cond_a
    invoke-virtual {v0, p1}, LWi;->r(Lce0;)LvJ1;

    move-result-object p2

    iget-boolean p3, p2, LvJ1;->a:Z

    if-eqz p3, :cond_b

    invoke-virtual {p0, p1}, LCK0;->m(Lce0;)V

    return-void

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Migration didn\'t properly handle: "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p2, p2, LvJ1;->b:Ljava/lang/String;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_c
    iget-object v1, p0, LCK0;->b:Ljava/lang/Object;

    check-cast v1, LJK;

    if-eqz v1, :cond_10

    if-le p2, p3, :cond_d

    iget-boolean v2, v1, LJK;->l:Z

    if-eqz v2, :cond_d

    goto :goto_8

    :cond_d
    iget-boolean v2, v1, LJK;->k:Z

    if-eqz v2, :cond_f

    iget-object v1, v1, LJK;->m:Ljava/util/Set;

    if-eqz v1, :cond_e

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    :cond_e
    const/4 v1, 0x1

    goto :goto_9

    :cond_f
    :goto_8
    const/4 v1, 0x0

    :goto_9
    if-nez v1, :cond_10

    invoke-virtual {v0, p1}, LWi;->g(Lce0;)V

    invoke-virtual {v0, p1}, LWi;->f(Lce0;)V

    return-void

    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, " to "

    const-string v1, " was required but not found. Please provide the necessary Migration path via RoomDatabase.Builder.addMigration(Migration ...) or allow for destructive migrations via one of the RoomDatabase.Builder.fallbackToDestructiveMigration* methods."

    const-string v2, "A migration from "

    invoke-static {p2, v2, p3, v0, v1}, LGD0;->g(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public l(I)I
    .locals 2

    iget-object v0, p0, LCK0;->b:Ljava/lang/Object;

    check-cast v0, LoK0;

    iget-object v0, v0, LoK0;->g:LH9;

    invoke-virtual {v0, p1}, LH9;->h(I)LPy0;

    move-result-object v0

    iget v1, v0, LPy0;->a:I

    sub-int/2addr p1, v1

    iget-object v0, v0, LPy0;->c:LxL0;

    check-cast v0, LnK0;

    iget-object v0, v0, LnK0;->a:Lkotlin/jvm/functions/Function2;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    sget-object v1, LBK0;->a:LBK0;

    invoke-interface {v0, v1, p1}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LGi0;

    iget-wide v0, p1, LGi0;->a:J

    long-to-int p1, v0

    return p1
.end method

.method public m(Lce0;)V
    .locals 3

    const-string v0, "CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)"

    invoke-virtual {p1, v0}, Lce0;->m(Ljava/lang/String;)V

    iget-object v0, p0, LCK0;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \'"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "\')"

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lce0;->m(Ljava/lang/String;)V

    return-void
.end method
