.class public abstract Lcj;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-string v0, "OpusHead"

    invoke-static {v0}, Landroidx/media3/common/util/Util;->getUtf8Bytes(Ljava/lang/String;)[B

    move-result-object v0

    sput-object v0, Lcj;->a:[B

    return-void
.end method

.method public static a(ILandroidx/media3/common/util/ParsableByteArray;)LYi;
    .locals 10

    add-int/lit8 p0, p0, 0xc

    invoke-virtual {p1, p0}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/4 p0, 0x1

    invoke-virtual {p1, p0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {p1}, Lcj;->b(Landroidx/media3/common/util/ParsableByteArray;)I

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v1

    and-int/lit16 v2, v1, 0x80

    if-eqz v2, :cond_0

    invoke-virtual {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_0
    and-int/lit8 v2, v1, 0x40

    if-eqz v2, :cond_1

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v2

    invoke-virtual {p1, v2}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_1
    and-int/lit8 v1, v1, 0x20

    if-eqz v1, :cond_2

    invoke-virtual {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_2
    invoke-virtual {p1, p0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {p1}, Lcj;->b(Landroidx/media3/common/util/ParsableByteArray;)I

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    invoke-static {v0}, Landroidx/media3/common/MimeTypes;->getMimeTypeFromMp4ObjectType(I)Ljava/lang/String;

    move-result-object v2

    const-string v0, "audio/mpeg"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    const-string v0, "audio/vnd.dts"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    const-string v0, "audio/vnd.dts.hd"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    const/4 v0, 0x4

    invoke-virtual {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v0

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v3

    invoke-virtual {p1, p0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {p1}, Lcj;->b(Landroidx/media3/common/util/ParsableByteArray;)I

    move-result p0

    move-wide v4, v3

    new-array v3, p0, [B

    const/4 v6, 0x0

    invoke-virtual {p1, v3, v6, p0}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    move-wide p0, v0

    new-instance v1, LYi;

    const-wide/16 v6, 0x0

    cmp-long v0, v4, v6

    const-wide/16 v8, -0x1

    if-lez v0, :cond_4

    goto :goto_0

    :cond_4
    move-wide v4, v8

    :goto_0
    cmp-long v0, p0, v6

    if-lez v0, :cond_5

    move-wide v6, p0

    goto :goto_1

    :cond_5
    move-wide v6, v8

    :goto_1
    invoke-direct/range {v1 .. v7}, LYi;-><init>(Ljava/lang/String;[BJJ)V

    return-object v1

    :cond_6
    :goto_2
    new-instance v1, LYi;

    const-wide/16 v4, -0x1

    const-wide/16 v6, -0x1

    const/4 v3, 0x0

    invoke-direct/range {v1 .. v7}, LYi;-><init>(Ljava/lang/String;[BJJ)V

    return-object v1
.end method

.method public static b(Landroidx/media3/common/util/ParsableByteArray;)I
    .locals 3

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    and-int/lit8 v1, v0, 0x7f

    :goto_0
    const/16 v2, 0x80

    and-int/2addr v0, v2

    if-ne v0, v2, :cond_0

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    shl-int/lit8 v1, v1, 0x7

    and-int/lit8 v2, v0, 0x7f

    or-int/2addr v1, v2

    goto :goto_0

    :cond_0
    return v1
.end method

.method public static c(Landroidx/media3/common/util/ParsableByteArray;)Lz21;
    .locals 11

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v0

    invoke-static {v0}, LWi;->s(I)I

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v0

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v2

    :goto_0
    move-wide v5, v0

    move-wide v7, v2

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v0

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v2

    goto :goto_0

    :goto_1
    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v9

    new-instance v4, Lz21;

    invoke-direct/range {v4 .. v10}, Lz21;-><init>(JJJ)V

    return-object v4
.end method

.method public static d(Landroidx/media3/common/util/ParsableByteArray;II)Landroid/util/Pair;
    .locals 17

    move-object/from16 v0, p0

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v1

    :goto_0
    sub-int v2, v1, p1

    move/from16 v4, p2

    if-ge v2, v4, :cond_10

    invoke-virtual {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-lez v2, :cond_0

    move v7, v6

    goto :goto_1

    :cond_0
    move v7, v5

    :goto_1
    const-string v8, "childAtomSize must be positive"

    invoke-static {v8, v7}, La61;->v(Ljava/lang/String;Z)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v7

    const v8, 0x73696e66

    if-ne v7, v8, :cond_f

    add-int/lit8 v7, v1, 0x8

    const/4 v8, -0x1

    move v12, v5

    move v9, v8

    const/4 v10, 0x0

    const/4 v11, 0x0

    :goto_2
    sub-int v13, v7, v1

    const/4 v14, 0x4

    if-ge v13, v2, :cond_4

    invoke-virtual {v0, v7}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v13

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v15

    const/16 v16, 0x0

    const v3, 0x66726d61

    if-ne v15, v3, :cond_1

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    goto :goto_3

    :cond_1
    const v3, 0x7363686d

    if-ne v15, v3, :cond_2

    invoke-virtual {v0, v14}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0, v14}, Landroidx/media3/common/util/ParsableByteArray;->readString(I)Ljava/lang/String;

    move-result-object v11

    goto :goto_3

    :cond_2
    const v3, 0x73636869

    if-ne v15, v3, :cond_3

    move v9, v7

    move v12, v13

    :cond_3
    :goto_3
    add-int/2addr v7, v13

    goto :goto_2

    :cond_4
    const/16 v16, 0x0

    const-string v3, "cenc"

    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "cbc1"

    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "cens"

    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_6

    const-string v3, "cbcs"

    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    goto :goto_4

    :cond_5
    move-object/from16 v3, v16

    goto/16 :goto_b

    :cond_6
    :goto_4
    if-eqz v10, :cond_7

    move v3, v6

    goto :goto_5

    :cond_7
    move v3, v5

    :goto_5
    const-string v7, "frma atom is mandatory"

    invoke-static {v7, v3}, La61;->v(Ljava/lang/String;Z)V

    if-eq v9, v8, :cond_8

    move v3, v6

    goto :goto_6

    :cond_8
    move v3, v5

    :goto_6
    const-string v7, "schi atom is mandatory"

    invoke-static {v7, v3}, La61;->v(Ljava/lang/String;Z)V

    add-int/lit8 v3, v9, 0x8

    :goto_7
    sub-int v7, v3, v9

    if-ge v7, v12, :cond_d

    invoke-virtual {v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v7

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v8

    const v13, 0x74656e63

    if-ne v8, v13, :cond_c

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    invoke-static {v3}, LWi;->s(I)I

    move-result v3

    invoke-virtual {v0, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    if-nez v3, :cond_9

    invoke-virtual {v0, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    move v14, v5

    move v15, v14

    goto :goto_8

    :cond_9
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    and-int/lit16 v7, v3, 0xf0

    shr-int/2addr v7, v14

    and-int/lit8 v3, v3, 0xf

    move v15, v3

    move v14, v7

    :goto_8
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    if-ne v3, v6, :cond_a

    move-object v3, v10

    move v10, v6

    goto :goto_9

    :cond_a
    move-object v3, v10

    move v10, v5

    :goto_9
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v12

    const/16 v7, 0x10

    new-array v13, v7, [B

    invoke-virtual {v0, v13, v5, v7}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    if-eqz v10, :cond_b

    if-nez v12, :cond_b

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v7

    new-array v8, v7, [B

    invoke-virtual {v0, v8, v5, v7}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    move-object/from16 v16, v8

    :cond_b
    new-instance v9, LRc2;

    move-object v8, v3

    invoke-direct/range {v9 .. v16}, LRc2;-><init>(ZLjava/lang/String;I[BII[B)V

    move-object v3, v9

    goto :goto_a

    :cond_c
    move-object v8, v10

    add-int/2addr v3, v7

    goto :goto_7

    :cond_d
    move-object v8, v10

    move-object/from16 v3, v16

    :goto_a
    if-eqz v3, :cond_e

    move v5, v6

    :cond_e
    const-string v6, "tenc atom is mandatory"

    invoke-static {v6, v5}, La61;->v(Ljava/lang/String;Z)V

    invoke-static {v3}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LRc2;

    invoke-static {v8, v3}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v3

    :goto_b
    if-eqz v3, :cond_f

    return-object v3

    :cond_f
    add-int/2addr v1, v2

    goto/16 :goto_0

    :cond_10
    const/16 v16, 0x0

    return-object v16
.end method

.method public static e(Landroidx/media3/common/util/ParsableByteArray;IILjava/lang/String;Landroidx/media3/common/DrmInitData;Z)Laj;
    .locals 59

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    const/16 v4, 0xc

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    new-instance v6, Laj;

    invoke-direct {v6, v5}, Laj;-><init>(I)V

    const/4 v8, 0x0

    :goto_0
    if-ge v8, v5, :cond_ae

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v9

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v10

    if-lez v10, :cond_0

    const/4 v12, 0x1

    goto :goto_1

    :cond_0
    const/4 v12, 0x0

    :goto_1
    const-string v13, "childAtomSize must be positive"

    invoke-static {v13, v12}, La61;->v(Ljava/lang/String;Z)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v12

    const v14, 0x61766331

    const v15, 0x48323633

    const v11, 0x6d317620

    const v7, 0x656e6376

    if-eq v12, v14, :cond_1

    const v14, 0x61766333

    if-eq v12, v14, :cond_1

    if-eq v12, v7, :cond_1

    if-eq v12, v11, :cond_1

    const v14, 0x6d703476

    if-eq v12, v14, :cond_1

    const v14, 0x68766331

    if-eq v12, v14, :cond_1

    const v14, 0x68657631

    if-eq v12, v14, :cond_1

    const v14, 0x73323633

    if-eq v12, v14, :cond_1

    if-eq v12, v15, :cond_1

    const v14, 0x76703038

    if-eq v12, v14, :cond_1

    const v14, 0x76703039

    if-eq v12, v14, :cond_1

    const v14, 0x61763031

    if-eq v12, v14, :cond_1

    const v14, 0x64766176

    if-eq v12, v14, :cond_1

    const v14, 0x64766131

    if-eq v12, v14, :cond_1

    const v14, 0x64766865

    if-eq v12, v14, :cond_1

    const v14, 0x64766831

    if-ne v12, v14, :cond_2

    :cond_1
    move/from16 v52, v5

    move/from16 v51, v8

    move/from16 v23, v9

    move/from16 v25, v10

    move-object v8, v13

    goto/16 :goto_37

    :cond_2
    const v7, 0x6d703461

    const v11, 0x61632d34

    const v14, 0x65632d33

    const v15, 0x61632d33

    const v4, 0x656e6361

    if-eq v12, v7, :cond_d

    if-eq v12, v4, :cond_d

    if-eq v12, v15, :cond_d

    if-eq v12, v14, :cond_d

    if-eq v12, v11, :cond_d

    const v7, 0x6d6c7061

    if-eq v12, v7, :cond_d

    const v7, 0x64747363

    if-eq v12, v7, :cond_d

    const v7, 0x64747365

    if-eq v12, v7, :cond_d

    const v7, 0x64747368

    if-eq v12, v7, :cond_d

    const v7, 0x6474736c

    if-eq v12, v7, :cond_d

    const v7, 0x64747378

    if-eq v12, v7, :cond_d

    const v7, 0x73616d72

    if-eq v12, v7, :cond_d

    const v7, 0x73617762

    if-eq v12, v7, :cond_d

    const v7, 0x6c70636d

    if-eq v12, v7, :cond_d

    const v7, 0x736f7774

    if-eq v12, v7, :cond_d

    const v7, 0x74776f73

    if-eq v12, v7, :cond_d

    const v7, 0x2e6d7032

    if-eq v12, v7, :cond_d

    const v7, 0x2e6d7033

    if-eq v12, v7, :cond_d

    const v7, 0x6d686131

    if-eq v12, v7, :cond_d

    const v7, 0x6d686d31

    if-eq v12, v7, :cond_d

    const v7, 0x616c6163

    if-eq v12, v7, :cond_d

    const v7, 0x616c6177

    if-eq v12, v7, :cond_d

    const v7, 0x756c6177

    if-eq v12, v7, :cond_d

    const v7, 0x4f707573

    if-eq v12, v7, :cond_d

    const v7, 0x664c6143

    if-ne v12, v7, :cond_3

    goto/16 :goto_6

    :cond_3
    const v4, 0x63363038

    const v7, 0x73747070

    const v11, 0x77767474

    const v13, 0x74783367

    const v14, 0x54544d4c

    if-eq v12, v14, :cond_7

    if-eq v12, v13, :cond_7

    if-eq v12, v11, :cond_7

    if-eq v12, v7, :cond_7

    if-ne v12, v4, :cond_4

    goto :goto_3

    :cond_4
    const v4, 0x6d657474

    if-ne v12, v4, :cond_6

    add-int/lit8 v7, v9, 0x10

    invoke-virtual {v0, v7}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    if-ne v12, v4, :cond_5

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_5

    new-instance v7, Landroidx/media3/common/Format$Builder;

    invoke-direct {v7}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v7, v1}, Landroidx/media3/common/Format$Builder;->setId(I)Landroidx/media3/common/Format$Builder;

    move-result-object v7

    invoke-virtual {v7, v4}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v4

    iput-object v4, v6, Laj;->e:Ljava/lang/Object;

    :cond_5
    :goto_2
    move/from16 v3, p2

    move/from16 v52, v5

    move-object v4, v6

    move/from16 v51, v8

    move/from16 v25, v9

    move/from16 v34, v10

    goto/16 :goto_68

    :cond_6
    const v4, 0x63616d6d

    if-ne v12, v4, :cond_5

    new-instance v4, Landroidx/media3/common/Format$Builder;

    invoke-direct {v4}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v4, v1}, Landroidx/media3/common/Format$Builder;->setId(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    const-string v7, "application/x-camera-motion"

    invoke-virtual {v4, v7}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v4

    iput-object v4, v6, Laj;->e:Ljava/lang/Object;

    goto :goto_2

    :cond_7
    :goto_3
    add-int/lit8 v15, v9, 0x10

    invoke-virtual {v0, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const-string v15, "application/ttml+xml"

    const-wide v16, 0x7fffffffffffffffL

    if-ne v12, v14, :cond_8

    :goto_4
    move-wide/from16 v11, v16

    const/4 v4, 0x0

    goto :goto_5

    :cond_8
    if-ne v12, v13, :cond_9

    add-int/lit8 v4, v10, -0x10

    new-array v7, v4, [B

    const/4 v11, 0x0

    invoke-virtual {v0, v7, v11, v4}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-static {v7}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v4

    const-string v15, "application/x-quicktime-tx3g"

    move-wide/from16 v11, v16

    goto :goto_5

    :cond_9
    if-ne v12, v11, :cond_a

    const-string v15, "application/x-mp4-vtt"

    goto :goto_4

    :cond_a
    if-ne v12, v7, :cond_b

    const-wide/16 v16, 0x0

    goto :goto_4

    :cond_b
    if-ne v12, v4, :cond_c

    const/4 v4, 0x1

    iput v4, v6, Laj;->c:I

    const-string v15, "application/x-mp4-cea-608"

    goto :goto_4

    :goto_5
    new-instance v7, Landroidx/media3/common/Format$Builder;

    invoke-direct {v7}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v7, v1}, Landroidx/media3/common/Format$Builder;->setId(I)Landroidx/media3/common/Format$Builder;

    move-result-object v7

    invoke-virtual {v7, v15}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v7

    invoke-virtual {v7, v2}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v7

    invoke-virtual {v7, v11, v12}, Landroidx/media3/common/Format$Builder;->setSubsampleOffsetUs(J)Landroidx/media3/common/Format$Builder;

    move-result-object v7

    invoke-virtual {v7, v4}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v4

    iput-object v4, v6, Laj;->e:Ljava/lang/Object;

    goto :goto_2

    :cond_c
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_d
    :goto_6
    add-int/lit8 v7, v9, 0x10

    invoke-virtual {v0, v7}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/16 v7, 0x8

    if-eqz p5, :cond_e

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v39

    const/4 v11, 0x6

    invoke-virtual {v0, v11}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    move/from16 v11, v39

    goto :goto_7

    :cond_e
    invoke-virtual {v0, v7}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/4 v11, 0x0

    :goto_7
    const/high16 v39, 0x10000000

    const/4 v15, 0x4

    const/4 v4, 0x2

    if-eqz v11, :cond_f

    const/4 v14, 0x1

    if-ne v11, v14, :cond_10

    :cond_f
    move v14, v5

    move/from16 v47, v15

    goto/16 :goto_b

    :cond_10
    if-ne v11, v4, :cond_1b

    const/16 v11, 0x10

    invoke-virtual {v0, v11}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readDouble()D

    move-result-wide v46

    move v14, v5

    invoke-static/range {v46 .. v47}, Ljava/lang/Math;->round(D)J

    move-result-wide v4

    long-to-int v4, v4

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v5

    invoke-virtual {v0, v15}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v11

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v46

    and-int/lit8 v47, v46, 0x1

    if-eqz v47, :cond_11

    const/16 v47, 0x1

    goto :goto_8

    :cond_11
    const/16 v47, 0x0

    :goto_8
    and-int/lit8 v46, v46, 0x2

    if-eqz v46, :cond_12

    const/16 v46, 0x1

    goto :goto_9

    :cond_12
    const/16 v46, 0x0

    :goto_9
    if-nez v47, :cond_19

    if-ne v11, v7, :cond_13

    move/from16 v47, v15

    const/4 v11, 0x3

    goto :goto_a

    :cond_13
    move/from16 v47, v15

    const/16 v15, 0x10

    if-ne v11, v15, :cond_15

    if-eqz v46, :cond_14

    move/from16 v11, v39

    goto :goto_a

    :cond_14
    const/4 v11, 0x2

    goto :goto_a

    :cond_15
    const/16 v15, 0x18

    if-ne v11, v15, :cond_17

    if-eqz v46, :cond_16

    const/high16 v11, 0x50000000

    goto :goto_a

    :cond_16
    const/16 v11, 0x15

    goto :goto_a

    :cond_17
    const/16 v15, 0x20

    if-ne v11, v15, :cond_1a

    if-eqz v46, :cond_18

    const/high16 v11, 0x60000000

    goto :goto_a

    :cond_18
    const/16 v11, 0x16

    goto :goto_a

    :cond_19
    move/from16 v47, v15

    const/16 v15, 0x20

    if-ne v11, v15, :cond_1a

    move/from16 v11, v47

    goto :goto_a

    :cond_1a
    const/4 v11, -0x1

    :goto_a
    invoke-virtual {v0, v7}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/4 v15, 0x0

    goto :goto_c

    :cond_1b
    move/from16 v52, v5

    move/from16 v51, v8

    move/from16 v23, v9

    move/from16 v25, v10

    goto/16 :goto_36

    :goto_b
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v5

    const/4 v4, 0x6

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedFixedPoint1616()I

    move-result v4

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v15

    add-int/lit8 v15, v15, -0x4

    invoke-virtual {v0, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v15

    const/4 v7, 0x1

    if-ne v11, v7, :cond_1c

    const/16 v11, 0x10

    invoke-virtual {v0, v11}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_1c
    const/4 v11, -0x1

    :goto_c
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v7

    move/from16 v22, v4

    const v4, 0x656e6361

    if-ne v12, v4, :cond_1f

    invoke-static {v0, v9, v10}, Lcj;->d(Landroidx/media3/common/util/ParsableByteArray;II)Landroid/util/Pair;

    move-result-object v4

    if-eqz v4, :cond_1e

    iget-object v12, v4, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v12, Ljava/lang/Integer;

    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v12

    if-nez v3, :cond_1d

    move/from16 v44, v5

    const/16 v49, 0x0

    goto :goto_d

    :cond_1d
    move/from16 v44, v5

    iget-object v5, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v5, LRc2;

    iget-object v5, v5, LRc2;->b:Ljava/lang/String;

    invoke-virtual {v3, v5}, Landroidx/media3/common/DrmInitData;->copyWithSchemeType(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    move-result-object v5

    move-object/from16 v49, v5

    :goto_d
    iget-object v5, v6, Laj;->d:Ljava/lang/Object;

    check-cast v5, [LRc2;

    iget-object v4, v4, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v4, LRc2;

    aput-object v4, v5, v8

    move-object/from16 v5, v49

    goto :goto_e

    :cond_1e
    move/from16 v44, v5

    move-object v5, v3

    :goto_e
    invoke-virtual {v0, v7}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_f

    :cond_1f
    move/from16 v44, v5

    move-object v5, v3

    :goto_f
    const-string v4, "audio/mhm1"

    move/from16 v49, v7

    const-string v7, "audio/ac4"

    const-string v50, "audio/eac3"

    move/from16 v51, v8

    const-string v8, "audio/ac3"

    move/from16 v52, v14

    const v14, 0x61632d33

    if-ne v12, v14, :cond_20

    move-object v12, v8

    goto/16 :goto_13

    :cond_20
    const v14, 0x65632d33

    if-ne v12, v14, :cond_21

    move-object/from16 v12, v50

    goto/16 :goto_13

    :cond_21
    const v14, 0x61632d34

    if-ne v12, v14, :cond_22

    move-object v12, v7

    goto/16 :goto_13

    :cond_22
    const v14, 0x64747363

    if-ne v12, v14, :cond_23

    const-string v12, "audio/vnd.dts"

    goto/16 :goto_13

    :cond_23
    const v14, 0x64747368

    if-eq v12, v14, :cond_37

    const v14, 0x6474736c

    if-ne v12, v14, :cond_24

    goto/16 :goto_12

    :cond_24
    const v14, 0x64747365

    if-ne v12, v14, :cond_25

    const-string v12, "audio/vnd.dts.hd;profile=lbr"

    goto/16 :goto_13

    :cond_25
    const v14, 0x64747378

    if-ne v12, v14, :cond_26

    const-string v12, "audio/vnd.dts.uhd;profile=p2"

    goto/16 :goto_13

    :cond_26
    const v14, 0x73616d72

    if-ne v12, v14, :cond_27

    const-string v12, "audio/3gpp"

    goto/16 :goto_13

    :cond_27
    const v14, 0x73617762

    if-ne v12, v14, :cond_28

    const-string v12, "audio/amr-wb"

    goto/16 :goto_13

    :cond_28
    const-string v14, "audio/raw"

    move-object/from16 v34, v14

    const v14, 0x736f7774

    if-ne v12, v14, :cond_29

    :goto_10
    move-object/from16 v12, v34

    const/4 v11, 0x2

    goto/16 :goto_13

    :cond_29
    const v14, 0x74776f73

    if-ne v12, v14, :cond_2a

    move-object/from16 v12, v34

    move/from16 v11, v39

    goto/16 :goto_13

    :cond_2a
    const v14, 0x6c70636d

    if-ne v12, v14, :cond_2c

    const/4 v14, -0x1

    if-ne v11, v14, :cond_2b

    goto :goto_10

    :cond_2b
    move-object/from16 v12, v34

    goto :goto_13

    :cond_2c
    const v14, 0x2e6d7032

    if-eq v12, v14, :cond_36

    const v14, 0x2e6d7033

    if-ne v12, v14, :cond_2d

    goto :goto_11

    :cond_2d
    const v14, 0x6d686131

    if-ne v12, v14, :cond_2e

    const-string v12, "audio/mha1"

    goto :goto_13

    :cond_2e
    const v14, 0x6d686d31

    if-ne v12, v14, :cond_2f

    move-object v12, v4

    goto :goto_13

    :cond_2f
    const v14, 0x616c6163

    if-ne v12, v14, :cond_30

    const-string v12, "audio/alac"

    goto :goto_13

    :cond_30
    const v14, 0x616c6177

    if-ne v12, v14, :cond_31

    const-string v12, "audio/g711-alaw"

    goto :goto_13

    :cond_31
    const v14, 0x756c6177

    if-ne v12, v14, :cond_32

    const-string v12, "audio/g711-mlaw"

    goto :goto_13

    :cond_32
    const v14, 0x4f707573

    if-ne v12, v14, :cond_33

    const-string v12, "audio/opus"

    goto :goto_13

    :cond_33
    const v14, 0x664c6143

    if-ne v12, v14, :cond_34

    const-string v12, "audio/flac"

    goto :goto_13

    :cond_34
    const v14, 0x6d6c7061

    if-ne v12, v14, :cond_35

    const-string v12, "audio/true-hd"

    goto :goto_13

    :cond_35
    const/4 v12, 0x0

    goto :goto_13

    :cond_36
    :goto_11
    const-string v12, "audio/mpeg"

    goto :goto_13

    :cond_37
    :goto_12
    const-string v12, "audio/vnd.dts.hd"

    :goto_13
    move/from16 v23, v9

    move/from16 v20, v11

    move-object v9, v12

    move/from16 v24, v22

    move/from16 v14, v44

    move/from16 v3, v49

    const/4 v11, 0x0

    const/16 v22, 0x0

    const/16 v53, 0x0

    :goto_14
    sub-int v12, v3, v23

    if-ge v12, v10, :cond_5d

    invoke-virtual {v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v12

    move/from16 v25, v10

    if-lez v12, :cond_38

    const/4 v10, 0x1

    goto :goto_15

    :cond_38
    const/4 v10, 0x0

    :goto_15
    invoke-static {v13, v10}, La61;->v(Ljava/lang/String;Z)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v10

    move-object/from16 v27, v13

    const v13, 0x6d686143

    if-ne v10, v13, :cond_3b

    add-int/lit8 v10, v3, 0x8

    invoke-virtual {v0, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/4 v10, 0x1

    invoke-virtual {v0, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v13

    invoke-virtual {v0, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-static {v9, v4}, Ljava/util/Objects;->equals(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_39

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    const-string v13, "mhm1.%02X"

    invoke-static {v13, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    goto :goto_16

    :cond_39
    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    filled-new-array {v10}, [Ljava/lang/Object;

    move-result-object v10

    const-string v13, "mha1.%02X"

    invoke-static {v13, v10}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v10

    :goto_16
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v13

    move-object/from16 v28, v4

    new-array v4, v13, [B

    move-object/from16 v22, v10

    const/4 v10, 0x0

    invoke-virtual {v0, v4, v10, v13}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    if-nez v11, :cond_3a

    invoke-static {v4}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v4

    goto :goto_17

    :cond_3a
    invoke-interface {v11, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, [B

    invoke-static {v4, v11}, Lns0;->v(Ljava/lang/Object;Ljava/lang/Object;)LgG1;

    move-result-object v4

    :goto_17
    move/from16 v32, v3

    move-object v11, v4

    :goto_18
    move-object/from16 v31, v7

    move-object/from16 v29, v8

    move-object/from16 v8, v27

    const/16 v43, 0x3

    const/16 v45, 0x20

    const/16 v48, 0x2

    move/from16 v27, v12

    goto/16 :goto_35

    :cond_3b
    move-object/from16 v28, v4

    const v4, 0x6d686150

    if-ne v10, v4, :cond_3e

    add-int/lit8 v4, v3, 0x8

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v4

    if-lez v4, :cond_3d

    new-array v10, v4, [B

    const/4 v13, 0x0

    invoke-virtual {v0, v10, v13, v4}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    if-nez v11, :cond_3c

    invoke-static {v10}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v11

    goto :goto_19

    :cond_3c
    invoke-interface {v11, v13}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [B

    invoke-static {v4, v10}, Lns0;->v(Ljava/lang/Object;Ljava/lang/Object;)LgG1;

    move-result-object v11

    :cond_3d
    :goto_19
    move/from16 v32, v3

    goto :goto_18

    :cond_3e
    const v4, 0x65736473

    if-eq v10, v4, :cond_3f

    if-eqz p5, :cond_40

    const v4, 0x77617665

    if-ne v10, v4, :cond_40

    const v4, 0x65736473

    :cond_3f
    move/from16 v32, v3

    move-object/from16 v29, v8

    move-object/from16 v30, v11

    move/from16 v31, v12

    move/from16 v11, v24

    move/from16 v8, v47

    const v3, 0x616c6163

    const/16 v43, 0x3

    const/16 v45, 0x20

    const/16 v48, 0x2

    goto/16 :goto_26

    :cond_40
    const v4, 0x64616333

    sget-object v13, Lt2;->b:[I

    if-ne v10, v4, :cond_42

    add-int/lit8 v4, v3, 0x8

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v4

    new-instance v10, Landroidx/media3/common/util/ParsableBitArray;

    invoke-direct {v10}, Landroidx/media3/common/util/ParsableBitArray;-><init>()V

    invoke-virtual {v10, v0}, Landroidx/media3/common/util/ParsableBitArray;->reset(Landroidx/media3/common/util/ParsableByteArray;)V

    move-object/from16 v29, v13

    const/4 v13, 0x2

    invoke-virtual {v10, v13}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v30

    aget v13, v29, v30

    move-object/from16 v30, v11

    const/16 v11, 0x8

    invoke-virtual {v10, v11}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    sget-object v29, Lt2;->d:[I

    const/4 v11, 0x3

    invoke-virtual {v10, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v31

    aget v11, v29, v31

    move/from16 v29, v11

    const/4 v11, 0x1

    invoke-virtual {v10, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v31

    if-eqz v31, :cond_41

    add-int/lit8 v11, v29, 0x1

    :goto_1a
    move/from16 v31, v12

    const/4 v12, 0x5

    goto :goto_1b

    :cond_41
    move/from16 v11, v29

    goto :goto_1a

    :goto_1b
    invoke-virtual {v10, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v29

    sget-object v12, Lt2;->e:[I

    aget v12, v12, v29

    mul-int/lit16 v12, v12, 0x3e8

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableBitArray;->byteAlign()V

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableBitArray;->getBytePosition()I

    move-result v10

    invoke-virtual {v0, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    new-instance v10, Landroidx/media3/common/Format$Builder;

    invoke-direct {v10}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v10, v4}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v11}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v13}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v12}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v12}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v4

    iput-object v4, v6, Laj;->e:Ljava/lang/Object;

    move/from16 v32, v3

    move-object/from16 v29, v8

    move/from16 v11, v24

    move/from16 v8, v47

    const v3, 0x616c6163

    :goto_1c
    const/16 v43, 0x3

    const/16 v45, 0x20

    :goto_1d
    const/16 v48, 0x2

    goto/16 :goto_25

    :cond_42
    move-object/from16 v30, v11

    move/from16 v31, v12

    move-object/from16 v29, v13

    const v4, 0x64656333

    if-ne v10, v4, :cond_47

    add-int/lit8 v4, v3, 0x8

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v4

    new-instance v10, Landroidx/media3/common/util/ParsableBitArray;

    invoke-direct {v10}, Landroidx/media3/common/util/ParsableBitArray;-><init>()V

    invoke-virtual {v10, v0}, Landroidx/media3/common/util/ParsableBitArray;->reset(Landroidx/media3/common/util/ParsableByteArray;)V

    const/16 v11, 0xd

    invoke-virtual {v10, v11}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v11

    mul-int/lit16 v11, v11, 0x3e8

    const/4 v12, 0x3

    invoke-virtual {v10, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v13, 0x2

    invoke-virtual {v10, v13}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v32

    aget v13, v29, v32

    const/16 v12, 0xa

    invoke-virtual {v10, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    sget-object v12, Lt2;->d:[I

    move-object/from16 v29, v8

    const/4 v8, 0x3

    invoke-virtual {v10, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v32

    aget v12, v12, v32

    const/4 v8, 0x1

    invoke-virtual {v10, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v18

    if-eqz v18, :cond_43

    add-int/lit8 v12, v12, 0x1

    :cond_43
    const/4 v8, 0x3

    invoke-virtual {v10, v8}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    move/from16 v8, v47

    invoke-virtual {v10, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v32

    const/4 v8, 0x1

    invoke-virtual {v10, v8}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    move/from16 v18, v12

    if-lez v32, :cond_45

    const/4 v12, 0x6

    invoke-virtual {v10, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v10, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v12

    if-eqz v12, :cond_44

    add-int/lit8 v12, v18, 0x2

    goto :goto_1e

    :cond_44
    move/from16 v12, v18

    :goto_1e
    invoke-virtual {v10, v8}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_45
    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableBitArray;->bitsLeft()I

    move-result v8

    move/from16 v32, v3

    const/4 v3, 0x7

    if-le v8, v3, :cond_46

    invoke-virtual {v10, v3}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    const/4 v8, 0x1

    invoke-virtual {v10, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v3

    if-eqz v3, :cond_46

    const-string v3, "audio/eac3-joc"

    goto :goto_1f

    :cond_46
    move-object/from16 v3, v50

    :goto_1f
    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableBitArray;->byteAlign()V

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableBitArray;->getBytePosition()I

    move-result v8

    invoke-virtual {v0, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    new-instance v8, Landroidx/media3/common/Format$Builder;

    invoke-direct {v8}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v8, v4}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v3}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v12}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v13}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v5}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v11}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v3

    iput-object v3, v6, Laj;->e:Ljava/lang/Object;

    move/from16 v11, v24

    const v3, 0x616c6163

    const/4 v8, 0x4

    goto/16 :goto_1c

    :cond_47
    move/from16 v32, v3

    move-object/from16 v29, v8

    const v3, 0x64616334

    if-ne v10, v3, :cond_49

    add-int/lit8 v3, v32, 0x8

    invoke-virtual {v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v3

    const/4 v8, 0x1

    invoke-virtual {v0, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v4

    const/16 v45, 0x20

    and-int/lit8 v4, v4, 0x20

    const/16 v21, 0x5

    shr-int/lit8 v4, v4, 0x5

    if-ne v4, v8, :cond_48

    const v4, 0xbb80

    goto :goto_20

    :cond_48
    const v4, 0xac44

    :goto_20
    new-instance v8, Landroidx/media3/common/Format$Builder;

    invoke-direct {v8}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v8, v3}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v7}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    const/4 v13, 0x2

    invoke-virtual {v3, v13}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v4}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v5}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v3

    iput-object v3, v6, Laj;->e:Ljava/lang/Object;

    move/from16 v11, v24

    const v3, 0x616c6163

    const/4 v8, 0x4

    const/16 v43, 0x3

    goto/16 :goto_1d

    :cond_49
    const/16 v45, 0x20

    const v3, 0x646d6c70

    if-ne v10, v3, :cond_4b

    if-lez v15, :cond_4a

    move/from16 v24, v15

    move-object/from16 v8, v27

    move-object/from16 v11, v30

    move/from16 v27, v31

    const/4 v14, 0x2

    :goto_21
    const/16 v43, 0x3

    const/16 v48, 0x2

    :goto_22
    move-object/from16 v31, v7

    goto/16 :goto_35

    :cond_4a
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid sample rate for Dolby TrueHD MLP stream: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_4b
    const v3, 0x64647473

    if-eq v10, v3, :cond_4c

    const v3, 0x75647473

    if-ne v10, v3, :cond_4d

    :cond_4c
    const v3, 0x616c6163

    const/4 v8, 0x4

    const/16 v43, 0x3

    const/16 v48, 0x2

    goto/16 :goto_24

    :cond_4d
    const v3, 0x644f7073

    if-ne v10, v3, :cond_4e

    add-int/lit8 v12, v31, -0x8

    sget-object v3, Lcj;->a:[B

    array-length v4, v3

    add-int/2addr v4, v12

    invoke-static {v3, v4}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v4

    add-int/lit8 v8, v32, 0x8

    invoke-virtual {v0, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    array-length v3, v3

    invoke-virtual {v0, v4, v3, v12}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-static {v4}, LpY0;->e([B)Ljava/util/ArrayList;

    move-result-object v3

    move-object v11, v3

    move-object/from16 v8, v27

    move/from16 v27, v31

    goto :goto_21

    :cond_4e
    const v3, 0x64664c61

    if-ne v10, v3, :cond_4f

    add-int/lit8 v12, v31, -0xc

    add-int/lit8 v3, v31, -0x8

    new-array v3, v3, [B

    const/16 v4, 0x66

    const/16 v19, 0x0

    aput-byte v4, v3, v19

    const/16 v4, 0x4c

    const/16 v18, 0x1

    aput-byte v4, v3, v18

    const/16 v4, 0x61

    const/16 v48, 0x2

    aput-byte v4, v3, v48

    const/16 v4, 0x43

    const/16 v43, 0x3

    aput-byte v4, v3, v43

    add-int/lit8 v4, v32, 0xc

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/4 v8, 0x4

    invoke-virtual {v0, v3, v8, v12}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-static {v3}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v3

    move-object v11, v3

    move-object/from16 v8, v27

    :goto_23
    move/from16 v27, v31

    goto/16 :goto_22

    :cond_4f
    const v3, 0x616c6163

    const/4 v8, 0x4

    const/16 v43, 0x3

    const/16 v48, 0x2

    if-ne v10, v3, :cond_50

    add-int/lit8 v12, v31, -0xc

    new-array v4, v12, [B

    add-int/lit8 v10, v32, 0xc

    invoke-virtual {v0, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/4 v10, 0x0

    invoke-virtual {v0, v4, v10, v12}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-static {v4}, Landroidx/media3/common/util/CodecSpecificDataUtil;->parseAlacAudioSpecificConfig([B)Landroid/util/Pair;

    move-result-object v10

    iget-object v11, v10, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v11, Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    iget-object v10, v10, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    invoke-static {v4}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v4

    move v14, v10

    move/from16 v24, v11

    move-object/from16 v8, v27

    move/from16 v27, v31

    move-object v11, v4

    goto/16 :goto_22

    :cond_50
    move/from16 v11, v24

    goto :goto_25

    :goto_24
    new-instance v4, Landroidx/media3/common/Format$Builder;

    invoke-direct {v4}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v4, v1}, Landroidx/media3/common/Format$Builder;->setId(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v9}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v14}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    move/from16 v11, v24

    invoke-virtual {v4, v11}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v5}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4, v2}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v4

    iput-object v4, v6, Laj;->e:Ljava/lang/Object;

    :goto_25
    move/from16 v24, v11

    move-object/from16 v8, v27

    move-object/from16 v11, v30

    goto :goto_23

    :goto_26
    if-ne v10, v4, :cond_51

    move-object/from16 v8, v27

    move/from16 v13, v31

    move/from16 v3, v32

    move v10, v3

    :goto_27
    const/4 v4, -0x1

    goto :goto_2e

    :cond_51
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v4

    move/from16 v10, v32

    if-lt v4, v10, :cond_52

    const/4 v12, 0x1

    :goto_28
    const/4 v13, 0x0

    goto :goto_29

    :cond_52
    const/4 v12, 0x0

    goto :goto_28

    :goto_29
    invoke-static {v13, v12}, La61;->v(Ljava/lang/String;Z)V

    :goto_2a
    sub-int v12, v4, v10

    move/from16 v13, v31

    if-ge v12, v13, :cond_55

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v12

    if-lez v12, :cond_53

    const/4 v3, 0x1

    :goto_2b
    move-object/from16 v8, v27

    goto :goto_2c

    :cond_53
    const/4 v3, 0x0

    goto :goto_2b

    :goto_2c
    invoke-static {v8, v3}, La61;->v(Ljava/lang/String;Z)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    move/from16 v24, v4

    const v4, 0x65736473

    if-ne v3, v4, :cond_54

    goto :goto_2d

    :cond_54
    add-int v4, v24, v12

    move-object/from16 v27, v8

    move/from16 v31, v13

    const v3, 0x616c6163

    const/4 v8, 0x4

    goto :goto_2a

    :cond_55
    move-object/from16 v8, v27

    const/16 v24, -0x1

    :goto_2d
    move/from16 v3, v24

    goto :goto_27

    :goto_2e
    if-eq v3, v4, :cond_5c

    invoke-static {v3, v0}, Lcj;->a(ILandroidx/media3/common/util/ParsableByteArray;)LYi;

    move-result-object v3

    iget-object v9, v3, LYi;->c:Ljava/lang/Object;

    check-cast v9, Ljava/lang/String;

    iget-object v12, v3, LYi;->d:Ljava/lang/Object;

    check-cast v12, [B

    if-eqz v12, :cond_5b

    const-string v4, "audio/vorbis"

    invoke-virtual {v4, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_59

    new-instance v4, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v4, v12}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    move-object/from16 v24, v3

    const/4 v3, 0x1

    invoke-virtual {v4, v3}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/4 v3, 0x0

    :goto_2f
    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v27

    move-object/from16 v31, v7

    const/16 v7, 0xff

    move/from16 v32, v10

    if-lez v27, :cond_56

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->peekUnsignedByte()I

    move-result v10

    if-ne v10, v7, :cond_56

    add-int/lit16 v3, v3, 0xff

    const/4 v10, 0x1

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    move-object/from16 v7, v31

    move/from16 v10, v32

    goto :goto_2f

    :cond_56
    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v10

    add-int/2addr v10, v3

    const/4 v3, 0x0

    :goto_30
    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v27

    if-lez v27, :cond_57

    move/from16 v27, v13

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->peekUnsignedByte()I

    move-result v13

    if-ne v13, v7, :cond_58

    add-int/lit16 v3, v3, 0xff

    const/4 v13, 0x1

    invoke-virtual {v4, v13}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    move/from16 v13, v27

    goto :goto_30

    :cond_57
    move/from16 v27, v13

    :cond_58
    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v7

    add-int/2addr v7, v3

    new-array v3, v10, [B

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v4

    const/4 v13, 0x0

    invoke-static {v12, v4, v3, v13, v10}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v4, v10

    add-int/2addr v4, v7

    array-length v7, v12

    sub-int/2addr v7, v4

    new-array v10, v7, [B

    invoke-static {v12, v4, v10, v13, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v3, v10}, Lns0;->v(Ljava/lang/Object;Ljava/lang/Object;)LgG1;

    move-result-object v3

    move-object/from16 v30, v3

    :goto_31
    move v12, v11

    move-object/from16 v11, v22

    :goto_32
    move-object/from16 v53, v24

    goto :goto_34

    :cond_59
    move-object/from16 v24, v3

    move-object/from16 v31, v7

    move/from16 v32, v10

    move/from16 v27, v13

    const/4 v13, 0x0

    const-string v3, "audio/mp4a-latm"

    invoke-virtual {v3, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5a

    new-instance v3, Landroidx/media3/common/util/ParsableBitArray;

    invoke-direct {v3, v12}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    invoke-static {v3, v13}, LLV1;->Q(Landroidx/media3/common/util/ParsableBitArray;Z)Lq;

    move-result-object v3

    iget v4, v3, Lq;->b:I

    iget v14, v3, Lq;->c:I

    iget-object v11, v3, Lq;->a:Ljava/lang/String;

    goto :goto_33

    :cond_5a
    move v4, v11

    move-object/from16 v11, v22

    :goto_33
    invoke-static {v12}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v3

    move-object/from16 v30, v3

    move v12, v4

    goto :goto_32

    :cond_5b
    move-object/from16 v24, v3

    move-object/from16 v31, v7

    move/from16 v32, v10

    move/from16 v27, v13

    goto :goto_31

    :cond_5c
    move-object/from16 v31, v7

    move/from16 v32, v10

    move/from16 v27, v13

    move v12, v11

    move-object/from16 v11, v22

    :goto_34
    move-object/from16 v22, v11

    move/from16 v24, v12

    move-object/from16 v11, v30

    :goto_35
    add-int v3, v32, v27

    move-object v13, v8

    move/from16 v10, v25

    move-object/from16 v4, v28

    move-object/from16 v8, v29

    move-object/from16 v7, v31

    const/16 v47, 0x4

    goto/16 :goto_14

    :cond_5d
    move/from16 v25, v10

    move-object/from16 v30, v11

    move/from16 v11, v24

    iget-object v3, v6, Laj;->e:Ljava/lang/Object;

    check-cast v3, Landroidx/media3/common/Format;

    if-nez v3, :cond_5f

    if-eqz v9, :cond_5f

    new-instance v3, Landroidx/media3/common/Format$Builder;

    invoke-direct {v3}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v3, v1}, Landroidx/media3/common/Format$Builder;->setId(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v9}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    move-object/from16 v4, v22

    invoke-virtual {v3, v4}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v14}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v11}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    move/from16 v11, v20

    invoke-virtual {v3, v11}, Landroidx/media3/common/Format$Builder;->setPcmEncoding(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    move-object/from16 v11, v30

    invoke-virtual {v3, v11}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v5}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    move-object/from16 v4, v53

    if-eqz v4, :cond_5e

    iget-wide v7, v4, LYi;->a:J

    invoke-static {v7, v8}, LUv2;->i0(J)I

    move-result v5

    invoke-virtual {v3, v5}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    iget-wide v7, v4, LYi;->b:J

    invoke-static {v7, v8}, LUv2;->i0(J)I

    move-result v4

    invoke-virtual {v5, v4}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    :cond_5e
    invoke-virtual {v3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v3

    iput-object v3, v6, Laj;->e:Ljava/lang/Object;

    :cond_5f
    :goto_36
    move/from16 v3, p2

    move-object v4, v6

    move/from16 v34, v25

    move/from16 v25, v23

    goto/16 :goto_68

    :goto_37
    add-int/lit8 v9, v23, 0x10

    invoke-virtual {v0, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/16 v3, 0x10

    invoke-virtual {v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v3

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v4

    const/16 v5, 0x32

    invoke-virtual {v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v5

    if-ne v12, v7, :cond_62

    move/from16 v7, v23

    move/from16 v9, v25

    invoke-static {v0, v7, v9}, Lcj;->d(Landroidx/media3/common/util/ParsableByteArray;II)Landroid/util/Pair;

    move-result-object v10

    if-eqz v10, :cond_61

    iget-object v12, v10, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v12, Ljava/lang/Integer;

    invoke-virtual {v12}, Ljava/lang/Integer;->intValue()I

    move-result v12

    if-nez p4, :cond_60

    move-object/from16 v14, p4

    const/4 v13, 0x0

    goto :goto_38

    :cond_60
    iget-object v13, v10, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v13, LRc2;

    iget-object v13, v13, LRc2;->b:Ljava/lang/String;

    move-object/from16 v14, p4

    invoke-virtual {v14, v13}, Landroidx/media3/common/DrmInitData;->copyWithSchemeType(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    move-result-object v13

    :goto_38
    iget-object v15, v6, Laj;->d:Ljava/lang/Object;

    check-cast v15, [LRc2;

    iget-object v10, v10, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v10, LRc2;

    aput-object v10, v15, v51

    goto :goto_39

    :cond_61
    move-object/from16 v14, p4

    move-object v13, v14

    :goto_39
    invoke-virtual {v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto :goto_3a

    :cond_62
    move-object/from16 v14, p4

    move/from16 v7, v23

    move/from16 v9, v25

    move-object v13, v14

    :goto_3a
    const-string v10, "video/3gpp"

    if-ne v12, v11, :cond_63

    const-string v11, "video/mpeg"

    goto :goto_3b

    :cond_63
    const v11, 0x48323633

    if-ne v12, v11, :cond_64

    move-object v11, v10

    goto :goto_3b

    :cond_64
    const/4 v11, 0x0

    :goto_3b
    const/high16 v22, 0x3f800000    # 1.0f

    move v15, v5

    move/from16 v25, v7

    move-object/from16 v27, v10

    move-object v2, v11

    move-object/from16 v28, v13

    move/from16 v10, v22

    const/4 v7, -0x1

    const/4 v11, 0x0

    const/4 v13, -0x1

    const/4 v14, -0x1

    const/16 v22, 0x0

    const/16 v26, 0x0

    const/16 v29, -0x1

    const/16 v30, 0x0

    const/16 v54, 0x0

    const/16 v55, 0x0

    const/16 v56, -0x1

    const/16 v57, 0x8

    const/16 v58, 0x8

    :goto_3c
    const/16 v24, 0x8

    sub-int v5, v15, v25

    if-ge v5, v9, :cond_aa

    invoke-virtual {v0, v15}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v5

    move/from16 v31, v15

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v15

    if-nez v15, :cond_65

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v32

    move/from16 v33, v7

    sub-int v7, v32, v25

    if-ne v7, v9, :cond_66

    :goto_3d
    move/from16 v38, v3

    move/from16 v37, v4

    move-object/from16 v19, v6

    move/from16 v34, v9

    move/from16 v36, v10

    move-object/from16 v43, v11

    move v8, v13

    const/4 v13, 0x0

    goto/16 :goto_67

    :cond_65
    move/from16 v33, v7

    :cond_66
    if-lez v15, :cond_67

    const/4 v7, 0x1

    goto :goto_3e

    :cond_67
    const/4 v7, 0x0

    :goto_3e
    invoke-static {v8, v7}, La61;->v(Ljava/lang/String;Z)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v7

    move-object/from16 v32, v8

    const v8, 0x61766343

    if-ne v7, v8, :cond_6a

    if-nez v2, :cond_68

    const/4 v2, 0x1

    :goto_3f
    const/4 v13, 0x0

    goto :goto_40

    :cond_68
    const/4 v2, 0x0

    goto :goto_3f

    :goto_40
    invoke-static {v13, v2}, La61;->v(Ljava/lang/String;Z)V

    add-int/lit8 v5, v5, 0x8

    invoke-virtual {v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-static {v0}, Ldl;->a(Landroidx/media3/common/util/ParsableByteArray;)Ldl;

    move-result-object v2

    iget-object v5, v2, Ldl;->a:Ljava/util/ArrayList;

    iget v7, v2, Ldl;->b:I

    iput v7, v6, Laj;->b:I

    if-nez v26, :cond_69

    iget v10, v2, Ldl;->k:F

    :cond_69
    iget-object v7, v2, Ldl;->l:Ljava/lang/String;

    iget v14, v2, Ldl;->j:I

    iget v13, v2, Ldl;->g:I

    iget v8, v2, Ldl;->h:I

    iget v11, v2, Ldl;->i:I

    move-object/from16 v29, v5

    iget v5, v2, Ldl;->e:I

    iget v2, v2, Ldl;->f:I

    const-string v30, "video/avc"

    :goto_41
    move/from16 v58, v2

    move/from16 v38, v3

    move/from16 v37, v4

    move/from16 v57, v5

    move-object/from16 v19, v6

    move/from16 v56, v8

    move/from16 v34, v9

    move/from16 v36, v10

    move/from16 v35, v12

    move v8, v13

    move-object/from16 v2, v30

    const/4 v3, -0x1

    const v4, 0x65736473

    const/4 v10, 0x1

    const/4 v13, 0x0

    const/16 v17, 0x6

    move-object/from16 v30, v29

    move/from16 v29, v14

    move v14, v11

    move-object v11, v7

    :goto_42
    move/from16 v7, v33

    goto/16 :goto_66

    :cond_6a
    const v8, 0x68766343

    if-ne v7, v8, :cond_6d

    if-nez v2, :cond_6b

    const/4 v2, 0x1

    :goto_43
    const/4 v13, 0x0

    goto :goto_44

    :cond_6b
    const/4 v2, 0x0

    goto :goto_43

    :goto_44
    invoke-static {v13, v2}, La61;->v(Ljava/lang/String;Z)V

    add-int/lit8 v5, v5, 0x8

    invoke-virtual {v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-static {v0}, LZj0;->a(Landroidx/media3/common/util/ParsableByteArray;)LZj0;

    move-result-object v2

    iget-object v5, v2, LZj0;->a:Ljava/util/List;

    iget v7, v2, LZj0;->b:I

    iput v7, v6, Laj;->b:I

    if-nez v26, :cond_6c

    iget v10, v2, LZj0;->h:F

    :cond_6c
    iget v14, v2, LZj0;->i:I

    iget-object v7, v2, LZj0;->j:Ljava/lang/String;

    iget v13, v2, LZj0;->e:I

    iget v8, v2, LZj0;->f:I

    iget v11, v2, LZj0;->g:I

    move-object/from16 v29, v5

    iget v5, v2, LZj0;->c:I

    iget v2, v2, LZj0;->d:I

    const-string v30, "video/hevc"

    goto :goto_41

    :cond_6d
    const v8, 0x64766343

    if-eq v7, v8, :cond_6e

    const v8, 0x64767643

    if-ne v7, v8, :cond_6f

    :cond_6e
    move/from16 v38, v3

    move/from16 v37, v4

    move-object/from16 v19, v6

    move/from16 v34, v9

    move/from16 v36, v10

    move-object/from16 v43, v11

    move/from16 v35, v12

    move v8, v13

    const/4 v3, -0x1

    const v4, 0x65736473

    const/4 v10, 0x1

    const/4 v13, 0x0

    const/16 v17, 0x6

    goto/16 :goto_65

    :cond_6f
    const v8, 0x76706343

    move/from16 v34, v9

    const/4 v9, 0x2

    if-ne v7, v8, :cond_74

    if-nez v2, :cond_70

    const/4 v2, 0x1

    :goto_45
    const/4 v13, 0x0

    goto :goto_46

    :cond_70
    const/4 v2, 0x0

    goto :goto_45

    :goto_46
    invoke-static {v13, v2}, La61;->v(Ljava/lang/String;Z)V

    const v8, 0x76703038

    if-ne v12, v8, :cond_71

    const-string v2, "video/x-vnd.on2.vp8"

    goto :goto_47

    :cond_71
    const-string v2, "video/x-vnd.on2.vp9"

    :goto_47
    add-int/lit8 v5, v5, 0xc

    invoke-virtual {v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v5

    shr-int/lit8 v57, v5, 0x4

    const/16 v18, 0x1

    and-int/lit8 v5, v5, 0x1

    if-eqz v5, :cond_72

    const/4 v5, 0x1

    goto :goto_48

    :cond_72
    const/4 v5, 0x0

    :goto_48
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v7

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v13

    invoke-static {v7}, Landroidx/media3/common/ColorInfo;->isoColorPrimariesToColorSpace(I)I

    move-result v7

    if-eqz v5, :cond_73

    const/4 v9, 0x1

    :cond_73
    invoke-static {v13}, Landroidx/media3/common/ColorInfo;->isoTransferCharacteristicsToColorTransfer(I)I

    move-result v14

    move/from16 v38, v3

    move/from16 v37, v4

    move-object/from16 v19, v6

    move v8, v7

    move/from16 v56, v9

    move/from16 v36, v10

    move/from16 v35, v12

    move/from16 v7, v33

    move/from16 v58, v57

    :goto_49
    const/4 v3, -0x1

    const v4, 0x65736473

    const/4 v10, 0x1

    const/4 v13, 0x0

    const/16 v17, 0x6

    goto/16 :goto_66

    :cond_74
    const v8, 0x61763143

    const-string v9, "AtomParsers"

    move/from16 v35, v12

    const/4 v12, 0x3

    if-ne v7, v8, :cond_8f

    add-int/lit8 v2, v15, -0x8

    new-array v7, v2, [B

    const/4 v8, 0x0

    invoke-virtual {v0, v7, v8, v2}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-static {v7}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v2

    add-int/lit8 v5, v5, 0x8

    invoke-virtual {v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    new-instance v5, Landroidx/media3/common/ColorInfo$Builder;

    invoke-direct {v5}, Landroidx/media3/common/ColorInfo$Builder;-><init>()V

    new-instance v7, Landroidx/media3/common/util/ParsableBitArray;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v13

    invoke-direct {v7, v13}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v13

    mul-int/lit8 v13, v13, 0x8

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    const/4 v13, 0x1

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBytes(I)V

    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    const/4 v14, 0x6

    invoke-virtual {v7, v14}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v17

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v19

    const/16 v30, 0xa

    const/4 v8, 0x2

    if-ne v13, v8, :cond_78

    if-eqz v17, :cond_77

    if-eqz v19, :cond_75

    const/16 v8, 0xc

    goto :goto_4a

    :cond_75
    move/from16 v8, v30

    :goto_4a
    invoke-virtual {v5, v8}, Landroidx/media3/common/ColorInfo$Builder;->setLumaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    if-eqz v19, :cond_76

    const/16 v8, 0xc

    goto :goto_4b

    :cond_76
    move/from16 v8, v30

    :goto_4b
    invoke-virtual {v5, v8}, Landroidx/media3/common/ColorInfo$Builder;->setChromaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    goto :goto_4e

    :cond_77
    const/4 v8, 0x2

    :cond_78
    if-gt v13, v8, :cond_7b

    if-eqz v17, :cond_79

    move/from16 v8, v30

    goto :goto_4c

    :cond_79
    move/from16 v8, v24

    :goto_4c
    invoke-virtual {v5, v8}, Landroidx/media3/common/ColorInfo$Builder;->setLumaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    if-eqz v17, :cond_7a

    move/from16 v8, v30

    goto :goto_4d

    :cond_7a
    move/from16 v8, v24

    :goto_4d
    invoke-virtual {v5, v8}, Landroidx/media3/common/ColorInfo$Builder;->setChromaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    :cond_7b
    :goto_4e
    const/16 v8, 0xd

    invoke-virtual {v7, v8}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    const/4 v13, 0x4

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v14

    const/4 v8, 0x1

    if-eq v14, v8, :cond_7c

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Unsupported obu_type: "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v9, v7}, Landroidx/media3/common/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v5

    goto/16 :goto_56

    :cond_7c
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v8

    if-eqz v8, :cond_7d

    const-string v7, "Unsupported obu_extension_flag"

    invoke-static {v9, v7}, Landroidx/media3/common/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v5

    goto/16 :goto_56

    :cond_7d
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v8

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    if-eqz v8, :cond_7e

    move/from16 v8, v24

    invoke-virtual {v7, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v14

    const/16 v8, 0x7f

    if-le v14, v8, :cond_7e

    const-string v7, "Excessive obu_size"

    invoke-static {v9, v7}, Landroidx/media3/common/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v5

    goto/16 :goto_56

    :cond_7e
    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v8

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v14

    if-eqz v14, :cond_7f

    const-string v7, "Unsupported reduced_still_picture_header"

    invoke-static {v9, v7}, Landroidx/media3/common/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v5

    goto/16 :goto_56

    :cond_7f
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v14

    if-eqz v14, :cond_80

    const-string v7, "Unsupported timing_info_present_flag"

    invoke-static {v9, v7}, Landroidx/media3/common/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v5

    goto/16 :goto_56

    :cond_80
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v14

    if-eqz v14, :cond_81

    const-string v7, "Unsupported initial_display_delay_present_flag"

    invoke-static {v9, v7}, Landroidx/media3/common/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v5}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v5

    goto/16 :goto_56

    :cond_81
    const/4 v9, 0x5

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v14

    const/4 v12, 0x0

    :goto_4f
    if-gt v12, v14, :cond_83

    const/16 v13, 0xc

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    const/4 v9, 0x7

    if-le v13, v9, :cond_82

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    :cond_82
    add-int/lit8 v12, v12, 0x1

    const/4 v9, 0x5

    goto :goto_4f

    :cond_83
    const/4 v9, 0x4

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v12

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    const/16 v18, 0x1

    add-int/lit8 v12, v12, 0x1

    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    add-int/lit8 v9, v9, 0x1

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v9

    if-eqz v9, :cond_84

    const/4 v9, 0x7

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_50

    :cond_84
    const/4 v9, 0x7

    :goto_50
    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v9

    if-eqz v9, :cond_85

    const/4 v12, 0x2

    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_85
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    if-eqz v12, :cond_86

    const/4 v12, 0x2

    const/4 v13, 0x1

    goto :goto_51

    :cond_86
    const/4 v13, 0x1

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v12

    :goto_51
    if-lez v12, :cond_87

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v12

    if-nez v12, :cond_87

    invoke-virtual {v7, v13}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    :cond_87
    if-eqz v9, :cond_88

    const/4 v9, 0x3

    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    goto :goto_52

    :cond_88
    const/4 v9, 0x3

    :goto_52
    invoke-virtual {v7, v9}, Landroidx/media3/common/util/ParsableBitArray;->skipBits(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v9

    const/4 v12, 0x2

    if-ne v8, v12, :cond_89

    if-eqz v9, :cond_89

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->skipBit()V

    :cond_89
    const/4 v13, 0x1

    if-eq v8, v13, :cond_8a

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v8

    if-eqz v8, :cond_8a

    const/4 v8, 0x1

    goto :goto_53

    :cond_8a
    const/4 v8, 0x0

    :goto_53
    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableBitArray;->readBit()Z

    move-result v9

    if-eqz v9, :cond_8e

    const/16 v12, 0x8

    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v9

    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v13

    invoke-virtual {v7, v12}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v14

    if-nez v8, :cond_8b

    const/4 v8, 0x1

    if-ne v9, v8, :cond_8c

    const/16 v12, 0xd

    if-ne v13, v12, :cond_8c

    if-nez v14, :cond_8c

    move v7, v8

    goto :goto_54

    :cond_8b
    const/4 v8, 0x1

    :cond_8c
    invoke-virtual {v7, v8}, Landroidx/media3/common/util/ParsableBitArray;->readBits(I)I

    move-result v18

    move/from16 v7, v18

    :goto_54
    invoke-static {v9}, Landroidx/media3/common/ColorInfo;->isoColorPrimariesToColorSpace(I)I

    move-result v9

    invoke-virtual {v5, v9}, Landroidx/media3/common/ColorInfo$Builder;->setColorSpace(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v9

    if-ne v7, v8, :cond_8d

    const/4 v7, 0x1

    goto :goto_55

    :cond_8d
    const/4 v7, 0x2

    :goto_55
    invoke-virtual {v9, v7}, Landroidx/media3/common/ColorInfo$Builder;->setColorRange(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v7

    invoke-static {v13}, Landroidx/media3/common/ColorInfo;->isoTransferCharacteristicsToColorTransfer(I)I

    move-result v8

    invoke-virtual {v7, v8}, Landroidx/media3/common/ColorInfo$Builder;->setColorTransfer(I)Landroidx/media3/common/ColorInfo$Builder;

    :cond_8e
    invoke-virtual {v5}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v5

    :goto_56
    iget v7, v5, Landroidx/media3/common/ColorInfo;->lumaBitdepth:I

    iget v8, v5, Landroidx/media3/common/ColorInfo;->chromaBitdepth:I

    iget v13, v5, Landroidx/media3/common/ColorInfo;->colorSpace:I

    iget v9, v5, Landroidx/media3/common/ColorInfo;->colorRange:I

    iget v14, v5, Landroidx/media3/common/ColorInfo;->colorTransfer:I

    const-string v5, "video/av01"

    move-object/from16 v30, v2

    move/from16 v38, v3

    move/from16 v37, v4

    move-object v2, v5

    move-object/from16 v19, v6

    move/from16 v57, v7

    move/from16 v58, v8

    move/from16 v56, v9

    move/from16 v36, v10

    move v8, v13

    move/from16 v7, v33

    goto/16 :goto_49

    :cond_8f
    move v8, v13

    const/4 v12, 0x5

    const/16 v17, 0x6

    const v13, 0x636c6c69

    if-ne v7, v13, :cond_91

    if-nez v22, :cond_90

    const/16 v5, 0x19

    invoke-static {v5}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v5

    sget-object v7, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v22

    :cond_90
    move-object/from16 v5, v22

    const/16 v7, 0x15

    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v7

    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v7

    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move/from16 v38, v3

    move/from16 v37, v4

    move-object/from16 v22, v5

    move-object/from16 v19, v6

    move/from16 v36, v10

    move/from16 v7, v33

    :goto_57
    const/4 v3, -0x1

    const v4, 0x65736473

    const/4 v10, 0x1

    const/4 v13, 0x0

    goto/16 :goto_66

    :cond_91
    const v13, 0x6d646376

    if-ne v7, v13, :cond_93

    if-nez v22, :cond_92

    const/16 v5, 0x19

    invoke-static {v5}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v5

    sget-object v7, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v22

    :cond_92
    move-object/from16 v5, v22

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v7

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v9

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v13

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v12

    move-object/from16 v19, v6

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v6

    move/from16 v36, v10

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v10

    move/from16 v37, v4

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v4

    move/from16 v38, v3

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v3

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v39

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v41

    move-object/from16 v43, v11

    const/4 v11, 0x1

    invoke-virtual {v5, v11}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v10}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v7}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v9}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v13}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v12}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v4}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    const-wide/16 v3, 0x2710

    div-long v6, v39, v3

    long-to-int v6, v6

    int-to-short v6, v6

    invoke-virtual {v5, v6}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    div-long v3, v41, v3

    long-to-int v3, v3

    int-to-short v3, v3

    invoke-virtual {v5, v3}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move-object/from16 v22, v5

    move/from16 v7, v33

    move-object/from16 v11, v43

    goto/16 :goto_57

    :cond_93
    move/from16 v38, v3

    move/from16 v37, v4

    move-object/from16 v19, v6

    move/from16 v36, v10

    move-object/from16 v43, v11

    const v3, 0x64323633

    if-ne v7, v3, :cond_95

    if-nez v2, :cond_94

    const/4 v11, 0x1

    :goto_58
    const/4 v13, 0x0

    goto :goto_59

    :cond_94
    const/4 v11, 0x0

    goto :goto_58

    :goto_59
    invoke-static {v13, v11}, La61;->v(Ljava/lang/String;Z)V

    move-object/from16 v2, v27

    move/from16 v7, v33

    move-object/from16 v11, v43

    const/4 v3, -0x1

    const v4, 0x65736473

    :goto_5a
    const/4 v10, 0x1

    goto/16 :goto_66

    :cond_95
    const v4, 0x65736473

    const/4 v13, 0x0

    if-ne v7, v4, :cond_98

    if-nez v2, :cond_96

    const/4 v11, 0x1

    goto :goto_5b

    :cond_96
    const/4 v11, 0x0

    :goto_5b
    invoke-static {v13, v11}, La61;->v(Ljava/lang/String;Z)V

    invoke-static {v5, v0}, Lcj;->a(ILandroidx/media3/common/util/ParsableByteArray;)LYi;

    move-result-object v2

    iget-object v3, v2, LYi;->c:Ljava/lang/Object;

    check-cast v3, Ljava/lang/String;

    iget-object v5, v2, LYi;->d:Ljava/lang/Object;

    check-cast v5, [B

    if-eqz v5, :cond_97

    invoke-static {v5}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v5

    goto :goto_5c

    :cond_97
    move-object/from16 v5, v30

    :goto_5c
    move-object/from16 v55, v2

    move-object v2, v3

    move-object/from16 v30, v5

    :goto_5d
    move/from16 v7, v33

    move-object/from16 v11, v43

    const/4 v3, -0x1

    goto :goto_5a

    :cond_98
    const v3, 0x70617370

    if-ne v7, v3, :cond_99

    add-int/lit8 v5, v5, 0x8

    invoke-virtual {v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v3

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v5

    int-to-float v3, v3

    int-to-float v5, v5

    div-float/2addr v3, v5

    move/from16 v36, v3

    move/from16 v7, v33

    move-object/from16 v11, v43

    const/4 v3, -0x1

    const/4 v10, 0x1

    const/16 v26, 0x1

    goto/16 :goto_66

    :cond_99
    const v3, 0x73763364

    if-ne v7, v3, :cond_9c

    add-int/lit8 v3, v5, 0x8

    :goto_5e
    sub-int v6, v3, v5

    if-ge v6, v15, :cond_9b

    invoke-virtual {v0, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v7

    const v9, 0x70726f6a

    if-ne v7, v9, :cond_9a

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    add-int/2addr v6, v3

    invoke-static {v5, v3, v6}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v3

    goto :goto_5f

    :cond_9a
    add-int/2addr v3, v6

    goto :goto_5e

    :cond_9b
    move-object v3, v13

    :goto_5f
    move-object/from16 v54, v3

    goto :goto_5d

    :cond_9c
    const v3, 0x73743364

    if-ne v7, v3, :cond_a2

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    const/4 v9, 0x3

    invoke-virtual {v0, v9}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    if-nez v3, :cond_a1

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    if-eqz v3, :cond_a0

    const/4 v10, 0x1

    if-eq v3, v10, :cond_9f

    const/4 v12, 0x2

    if-eq v3, v12, :cond_9e

    if-eq v3, v9, :cond_9d

    goto :goto_60

    :cond_9d
    move v11, v9

    goto :goto_61

    :cond_9e
    const/4 v11, 0x2

    goto :goto_61

    :cond_9f
    move v11, v10

    goto :goto_61

    :cond_a0
    const/4 v10, 0x1

    const/4 v11, 0x0

    goto :goto_61

    :cond_a1
    const/4 v10, 0x1

    :goto_60
    move/from16 v11, v33

    :goto_61
    move v7, v11

    move-object/from16 v11, v43

    const/4 v3, -0x1

    goto/16 :goto_66

    :cond_a2
    const/4 v10, 0x1

    const v3, 0x636f6c72

    if-ne v7, v3, :cond_a8

    const/4 v3, -0x1

    if-ne v8, v3, :cond_a7

    if-ne v14, v3, :cond_a7

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    const v6, 0x6e636c78

    if-eq v5, v6, :cond_a4

    const v6, 0x6e636c63

    if-ne v5, v6, :cond_a3

    goto :goto_62

    :cond_a3
    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "Unsupported color type: "

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v5}, LWi;->h(I)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v9, v5}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_64

    :cond_a4
    :goto_62
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v5

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v6

    const/4 v12, 0x2

    invoke-virtual {v0, v12}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/16 v7, 0x13

    if-ne v15, v7, :cond_a5

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v7

    and-int/lit16 v7, v7, 0x80

    if-eqz v7, :cond_a5

    move v11, v10

    goto :goto_63

    :cond_a5
    const/4 v11, 0x0

    :goto_63
    invoke-static {v5}, Landroidx/media3/common/ColorInfo;->isoColorPrimariesToColorSpace(I)I

    move-result v5

    if-eqz v11, :cond_a6

    move v12, v10

    :cond_a6
    invoke-static {v6}, Landroidx/media3/common/ColorInfo;->isoTransferCharacteristicsToColorTransfer(I)I

    move-result v14

    move v8, v5

    move/from16 v56, v12

    :cond_a7
    :goto_64
    move/from16 v7, v33

    move-object/from16 v11, v43

    goto :goto_66

    :cond_a8
    const/4 v3, -0x1

    goto :goto_64

    :goto_65
    invoke-static {v0}, LpV;->a(Landroidx/media3/common/util/ParsableByteArray;)LpV;

    move-result-object v5

    if-eqz v5, :cond_a9

    iget-object v11, v5, LpV;->b:Ljava/lang/String;

    const-string v2, "video/dolby-vision"

    goto/16 :goto_42

    :cond_a9
    move-object/from16 v11, v43

    goto/16 :goto_42

    :goto_66
    add-int v15, v31, v15

    move v13, v8

    move-object/from16 v6, v19

    move-object/from16 v8, v32

    move/from16 v9, v34

    move/from16 v12, v35

    move/from16 v10, v36

    move/from16 v4, v37

    move/from16 v3, v38

    goto/16 :goto_3c

    :cond_aa
    move/from16 v33, v7

    goto/16 :goto_3d

    :goto_67
    if-nez v2, :cond_ab

    move/from16 v3, p2

    move-object/from16 v4, v19

    goto/16 :goto_68

    :cond_ab
    new-instance v3, Landroidx/media3/common/Format$Builder;

    invoke-direct {v3}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-virtual {v3, v1}, Landroidx/media3/common/Format$Builder;->setId(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3, v2}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move-object/from16 v11, v43

    invoke-virtual {v2, v11}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move/from16 v3, v38

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move/from16 v3, v37

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move/from16 v3, v36

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move/from16 v3, p2

    invoke-virtual {v2, v3}, Landroidx/media3/common/Format$Builder;->setRotationDegrees(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move-object/from16 v4, v54

    invoke-virtual {v2, v4}, Landroidx/media3/common/Format$Builder;->setProjectionData([B)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move/from16 v7, v33

    invoke-virtual {v2, v7}, Landroidx/media3/common/Format$Builder;->setStereoMode(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move-object/from16 v4, v30

    invoke-virtual {v2, v4}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move/from16 v4, v29

    invoke-virtual {v2, v4}, Landroidx/media3/common/Format$Builder;->setMaxNumReorderSamples(I)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move-object/from16 v4, v28

    invoke-virtual {v2, v4}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    new-instance v4, Landroidx/media3/common/ColorInfo$Builder;

    invoke-direct {v4}, Landroidx/media3/common/ColorInfo$Builder;-><init>()V

    invoke-virtual {v4, v8}, Landroidx/media3/common/ColorInfo$Builder;->setColorSpace(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v4

    move/from16 v5, v56

    invoke-virtual {v4, v5}, Landroidx/media3/common/ColorInfo$Builder;->setColorRange(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v4

    invoke-virtual {v4, v14}, Landroidx/media3/common/ColorInfo$Builder;->setColorTransfer(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v4

    if-eqz v22, :cond_ac

    invoke-virtual/range {v22 .. v22}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v5

    move-object v13, v5

    :cond_ac
    invoke-virtual {v4, v13}, Landroidx/media3/common/ColorInfo$Builder;->setHdrStaticInfo([B)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v4

    move/from16 v15, v57

    invoke-virtual {v4, v15}, Landroidx/media3/common/ColorInfo$Builder;->setLumaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v4

    move/from16 v15, v58

    invoke-virtual {v4, v15}, Landroidx/media3/common/ColorInfo$Builder;->setChromaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v4

    invoke-virtual {v2, v4}, Landroidx/media3/common/Format$Builder;->setColorInfo(Landroidx/media3/common/ColorInfo;)Landroidx/media3/common/Format$Builder;

    move-result-object v2

    move-object/from16 v4, v55

    if-eqz v4, :cond_ad

    iget-wide v5, v4, LYi;->a:J

    invoke-static {v5, v6}, LUv2;->i0(J)I

    move-result v5

    invoke-virtual {v2, v5}, Landroidx/media3/common/Format$Builder;->setAverageBitrate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    iget-wide v6, v4, LYi;->b:J

    invoke-static {v6, v7}, LUv2;->i0(J)I

    move-result v4

    invoke-virtual {v5, v4}, Landroidx/media3/common/Format$Builder;->setPeakBitrate(I)Landroidx/media3/common/Format$Builder;

    :cond_ad
    invoke-virtual {v2}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v2

    move-object/from16 v4, v19

    iput-object v2, v4, Laj;->e:Ljava/lang/Object;

    :goto_68
    add-int v9, v25, v34

    invoke-virtual {v0, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    add-int/lit8 v8, v51, 0x1

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    move-object v6, v4

    move/from16 v5, v52

    const/16 v4, 0xc

    goto/16 :goto_0

    :cond_ae
    move-object v4, v6

    return-object v4
.end method

.method public static f(LUi;Lxf0;JLandroidx/media3/common/DrmInitData;ZZLDe0;)Ljava/util/ArrayList;
    .locals 53

    move-object/from16 v0, p0

    iget-object v2, v0, LUi;->e:Ljava/util/ArrayList;

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    const/4 v5, 0x0

    :goto_0
    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v5, v6, :cond_5a

    invoke-virtual {v2, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LUi;

    iget v7, v6, LWi;->b:I

    const v8, 0x7472616b

    if-eq v7, v8, :cond_0

    move-object/from16 v42, v2

    :goto_1
    move-object v0, v3

    move/from16 v22, v5

    goto/16 :goto_42

    :cond_0
    const v7, 0x6d766864

    invoke-virtual {v0, v7}, LUi;->u(I)LVi;

    move-result-object v7

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LVi;

    const v8, 0x6d646961

    invoke-virtual {v6, v8}, LUi;->t(I)LUi;

    move-result-object v9

    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LUi;

    const v10, 0x68646c72    # 4.3148E24f

    invoke-virtual {v9, v10}, LUi;->u(I)LVi;

    move-result-object v10

    invoke-static {v10}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LVi;

    iget-object v10, v10, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v11, 0x10

    invoke-virtual {v10, v11}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v10}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v10

    const v12, 0x736f756e

    const/4 v13, -0x1

    if-ne v10, v12, :cond_1

    const/4 v10, 0x1

    goto :goto_3

    :cond_1
    const v12, 0x76696465

    if-ne v10, v12, :cond_2

    const/4 v10, 0x2

    goto :goto_3

    :cond_2
    const v12, 0x74657874

    if-eq v10, v12, :cond_5

    const v12, 0x7362746c

    if-eq v10, v12, :cond_5

    const v12, 0x73756274

    if-eq v10, v12, :cond_5

    const v12, 0x636c6370

    if-ne v10, v12, :cond_3

    goto :goto_2

    :cond_3
    const v12, 0x6d657461

    if-ne v10, v12, :cond_4

    const/4 v10, 0x5

    goto :goto_3

    :cond_4
    move v10, v13

    goto :goto_3

    :cond_5
    :goto_2
    const/4 v10, 0x3

    :goto_3
    const-string v12, ""

    const-wide/16 v35, 0x0

    const/4 v15, 0x4

    if-ne v10, v13, :cond_6

    move-object/from16 v0, p7

    move-object/from16 v42, v2

    :goto_4
    const/4 v14, 0x0

    goto/16 :goto_17

    :cond_6
    const v14, 0x746b6864

    invoke-virtual {v6, v14}, LUi;->u(I)LVi;

    move-result-object v14

    invoke-static {v14}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LVi;

    iget-object v14, v14, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v4, 0x8

    invoke-virtual {v14, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v16

    invoke-static/range {v16 .. v16}, LWi;->s(I)I

    move-result v16

    if-nez v16, :cond_7

    goto :goto_5

    :cond_7
    move v4, v11

    :goto_5
    invoke-virtual {v14, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v19

    invoke-virtual {v14, v15}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v4

    if-nez v16, :cond_8

    move v8, v15

    goto :goto_6

    :cond_8
    const/16 v8, 0x8

    :goto_6
    const/4 v15, 0x0

    :goto_7
    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    if-ge v15, v8, :cond_c

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v18

    add-int v22, v4, v15

    aget-byte v11, v18, v22

    if-eq v11, v13, :cond_b

    if-nez v16, :cond_9

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v15

    goto :goto_8

    :cond_9
    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v15

    :goto_8
    cmp-long v4, v15, v35

    if-nez v4, :cond_a

    :goto_9
    move-wide/from16 v15, v20

    :cond_a
    const/16 v4, 0x10

    goto :goto_a

    :cond_b
    add-int/lit8 v15, v15, 0x1

    const/16 v11, 0x10

    goto :goto_7

    :cond_c
    invoke-virtual {v14, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    goto :goto_9

    :goto_a
    invoke-virtual {v14, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v8

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v11

    const/4 v4, 0x4

    invoke-virtual {v14, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v14

    const/high16 v13, 0x10000

    if-nez v8, :cond_d

    if-ne v11, v13, :cond_d

    const/high16 v13, -0x10000

    if-ne v4, v13, :cond_e

    if-nez v14, :cond_e

    const/16 v4, 0x5a

    :goto_b
    move-wide/from16 v13, v20

    move/from16 v20, v4

    goto :goto_c

    :cond_d
    const/high16 v13, -0x10000

    :cond_e
    if-nez v8, :cond_10

    if-ne v11, v13, :cond_10

    const/high16 v13, 0x10000

    if-ne v4, v13, :cond_f

    if-nez v14, :cond_f

    const/16 v4, 0x10e

    goto :goto_b

    :cond_f
    const/high16 v13, -0x10000

    :cond_10
    if-ne v8, v13, :cond_11

    if-nez v11, :cond_11

    if-nez v4, :cond_11

    if-ne v14, v13, :cond_11

    const/16 v4, 0xb4

    goto :goto_b

    :cond_11
    move-wide/from16 v13, v20

    const/16 v20, 0x0

    :goto_c
    cmp-long v4, p2, v13

    if-nez v4, :cond_12

    move-wide/from16 v24, v15

    goto :goto_d

    :cond_12
    move-wide/from16 v24, p2

    :goto_d
    iget-object v4, v7, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-static {v4}, Lcj;->c(Landroidx/media3/common/util/ParsableByteArray;)Lz21;

    move-result-object v4

    iget-wide v7, v4, Lz21;->c:J

    cmp-long v4, v24, v13

    if-nez v4, :cond_13

    move-wide/from16 v28, v7

    :goto_e
    const v4, 0x6d696e66

    goto :goto_f

    :cond_13
    const-wide/32 v26, 0xf4240

    move-wide/from16 v28, v7

    invoke-static/range {v24 .. v29}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v7

    move-wide v13, v7

    goto :goto_e

    :goto_f
    invoke-virtual {v9, v4}, LUi;->t(I)LUi;

    move-result-object v7

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUi;

    const v7, 0x7374626c

    invoke-virtual {v4, v7}, LUi;->t(I)LUi;

    move-result-object v4

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUi;

    const v7, 0x6d646864

    invoke-virtual {v9, v7}, LUi;->u(I)LVi;

    move-result-object v7

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LVi;

    iget-object v7, v7, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v8, 0x8

    invoke-virtual {v7, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v8

    invoke-static {v8}, LWi;->s(I)I

    move-result v8

    if-nez v8, :cond_14

    const/16 v11, 0x8

    goto :goto_10

    :cond_14
    const/16 v11, 0x10

    :goto_10
    invoke-virtual {v7, v11}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v15

    if-nez v8, :cond_15

    const/4 v8, 0x4

    goto :goto_11

    :cond_15
    const/16 v8, 0x8

    :goto_11
    invoke-virtual {v7, v8}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    shr-int/lit8 v9, v7, 0xa

    and-int/lit8 v9, v9, 0x1f

    add-int/lit8 v9, v9, 0x60

    int-to-char v9, v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    shr-int/lit8 v9, v7, 0x5

    and-int/lit8 v9, v9, 0x1f

    add-int/lit8 v9, v9, 0x60

    int-to-char v9, v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 v7, v7, 0x1f

    add-int/lit8 v7, v7, 0x60

    int-to-char v7, v7

    invoke-virtual {v8, v7}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static/range {v15 .. v16}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v8

    invoke-static {v8, v7}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v7

    const v8, 0x73747364

    invoke-virtual {v4, v8}, LUi;->u(I)LVi;

    move-result-object v4

    if-eqz v4, :cond_59

    iget-object v4, v4, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    iget-object v8, v7, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object/from16 v21, v8

    check-cast v21, Ljava/lang/String;

    move-object/from16 v22, p4

    move/from16 v23, p6

    move-object/from16 v18, v4

    invoke-static/range {v18 .. v23}, Lcj;->e(Landroidx/media3/common/util/ParsableByteArray;IILjava/lang/String;Landroidx/media3/common/DrmInitData;Z)Laj;

    move-result-object v4

    if-nez p5, :cond_1b

    const v8, 0x65647473

    invoke-virtual {v6, v8}, LUi;->t(I)LUi;

    move-result-object v8

    if-eqz v8, :cond_1b

    const v9, 0x656c7374

    invoke-virtual {v8, v9}, LUi;->u(I)LVi;

    move-result-object v8

    if-nez v8, :cond_16

    move-object/from16 v42, v2

    move/from16 v18, v10

    const/4 v0, 0x0

    goto :goto_15

    :cond_16
    iget-object v8, v8, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v9, 0x8

    invoke-virtual {v8, v9}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v9

    invoke-static {v9}, LWi;->s(I)I

    move-result v9

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v11

    new-array v15, v11, [J

    new-array v0, v11, [J

    move-object/from16 v42, v2

    const/4 v2, 0x0

    :goto_12
    if-ge v2, v11, :cond_1a

    move/from16 v16, v2

    const/4 v2, 0x1

    if-ne v9, v2, :cond_17

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v17

    goto :goto_13

    :cond_17
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v17

    :goto_13
    aput-wide v17, v15, v16

    if-ne v9, v2, :cond_18

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v17

    move-wide/from16 v51, v17

    move/from16 v17, v9

    move/from16 v18, v10

    move-wide/from16 v9, v51

    goto :goto_14

    :cond_18
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    move/from16 v17, v9

    move/from16 v18, v10

    int-to-long v9, v2

    :goto_14
    aput-wide v9, v0, v16

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readShort()S

    move-result v2

    const/4 v9, 0x1

    if-ne v2, v9, :cond_19

    const/4 v2, 0x2

    invoke-virtual {v8, v2}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    add-int/lit8 v2, v16, 0x1

    move/from16 v9, v17

    move/from16 v10, v18

    goto :goto_12

    :cond_19
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unsupported media rate."

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1a
    move/from16 v18, v10

    invoke-static {v15, v0}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v0

    :goto_15
    if-eqz v0, :cond_1c

    iget-object v2, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v2, [J

    iget-object v0, v0, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v0, [J

    move-object/from16 v30, v0

    goto :goto_16

    :cond_1b
    move-object/from16 v42, v2

    move/from16 v18, v10

    :cond_1c
    const/4 v2, 0x0

    const/16 v30, 0x0

    :goto_16
    iget-object v0, v4, Laj;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/Format;

    if-nez v0, :cond_1d

    move-object/from16 v0, p7

    goto/16 :goto_4

    :cond_1d
    new-instance v16, LPc2;

    iget-object v0, v7, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Long;

    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    iget-object v0, v4, Laj;->e:Ljava/lang/Object;

    move-object/from16 v25, v0

    check-cast v25, Landroidx/media3/common/Format;

    iget v0, v4, Laj;->c:I

    iget-object v9, v4, Laj;->d:Ljava/lang/Object;

    move-object/from16 v27, v9

    check-cast v27, [LRc2;

    iget v4, v4, Laj;->b:I

    move/from16 v26, v0

    move-wide/from16 v23, v13

    move/from16 v17, v19

    move-wide/from16 v21, v28

    move-object/from16 v29, v2

    move/from16 v28, v4

    move-wide/from16 v19, v7

    invoke-direct/range {v16 .. v30}, LPc2;-><init>(IIJJJLandroidx/media3/common/Format;I[LRc2;I[J[J)V

    move-object/from16 v0, p7

    move-object/from16 v14, v16

    :goto_17
    invoke-interface {v0, v14}, LDe0;->apply(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    move-object v14, v2

    check-cast v14, LPc2;

    if-nez v14, :cond_1e

    goto/16 :goto_1

    :cond_1e
    iget-object v2, v14, LPc2;->f:Landroidx/media3/common/Format;

    const v4, 0x6d646961

    invoke-virtual {v6, v4}, LUi;->t(I)LUi;

    move-result-object v4

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUi;

    const v6, 0x6d696e66

    invoke-virtual {v4, v6}, LUi;->t(I)LUi;

    move-result-object v4

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUi;

    const v7, 0x7374626c

    invoke-virtual {v4, v7}, LUi;->t(I)LUi;

    move-result-object v4

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LUi;

    const v6, 0x7374737a

    invoke-virtual {v4, v6}, LUi;->u(I)LVi;

    move-result-object v6

    if-eqz v6, :cond_22

    new-instance v7, LAd1;

    invoke-direct {v7}, Ljava/lang/Object;-><init>()V

    iget-object v6, v6, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    iput-object v6, v7, LAd1;->c:Ljava/lang/Object;

    const/16 v8, 0xc

    invoke-virtual {v6, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v8

    const-string v9, "audio/raw"

    iget-object v10, v2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_20

    iget v9, v2, Landroidx/media3/common/Format;->pcmEncoding:I

    iget v10, v2, Landroidx/media3/common/Format;->channelCount:I

    invoke-static {v9, v10}, Landroidx/media3/common/util/Util;->getPcmFrameSize(II)I

    move-result v9

    if-eqz v8, :cond_1f

    rem-int v10, v8, v9

    if-eqz v10, :cond_20

    :cond_1f
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v11, "Audio sample size mismatch. stsd sample size: "

    invoke-direct {v10, v11}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v11, ", stsz sample size: "

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    const-string v10, "AtomParsers"

    invoke-static {v10, v8}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    move v8, v9

    :cond_20
    if-nez v8, :cond_21

    const/4 v8, -0x1

    :cond_21
    iput v8, v7, LAd1;->a:I

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v6

    iput v6, v7, LAd1;->b:I

    goto :goto_18

    :cond_22
    const v6, 0x73747a32

    invoke-virtual {v4, v6}, LUi;->u(I)LVi;

    move-result-object v6

    if-eqz v6, :cond_58

    new-instance v7, Lbj;

    invoke-direct {v7, v6}, Lbj;-><init>(LVi;)V

    :goto_18
    invoke-interface {v7}, LZi;->s()I

    move-result v6

    if-nez v6, :cond_23

    new-instance v13, Lad2;

    const/4 v2, 0x0

    new-array v15, v2, [J

    new-array v4, v2, [I

    new-array v6, v2, [J

    new-array v7, v2, [I

    const-wide/16 v20, 0x0

    const/16 v17, 0x0

    move-object/from16 v16, v4

    move-object/from16 v18, v6

    move-object/from16 v19, v7

    invoke-direct/range {v13 .. v21}, Lad2;-><init>(LPc2;[J[II[J[IJ)V

    move-object v0, v3

    move/from16 v22, v5

    goto/16 :goto_41

    :cond_23
    const v8, 0x7374636f

    invoke-virtual {v4, v8}, LUi;->u(I)LVi;

    move-result-object v8

    if-nez v8, :cond_24

    const v8, 0x636f3634

    invoke-virtual {v4, v8}, LUi;->u(I)LVi;

    move-result-object v8

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LVi;

    const/4 v9, 0x1

    goto :goto_19

    :cond_24
    const/4 v9, 0x0

    :goto_19
    iget-object v8, v8, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const v10, 0x73747363

    invoke-virtual {v4, v10}, LUi;->u(I)LVi;

    move-result-object v10

    invoke-static {v10}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LVi;

    iget-object v10, v10, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const v11, 0x73747473

    invoke-virtual {v4, v11}, LUi;->u(I)LVi;

    move-result-object v11

    invoke-static {v11}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LVi;

    iget-object v11, v11, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const v13, 0x73747373

    invoke-virtual {v4, v13}, LUi;->u(I)LVi;

    move-result-object v13

    if-eqz v13, :cond_25

    iget-object v13, v13, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    goto :goto_1a

    :cond_25
    const/4 v13, 0x0

    :goto_1a
    const v15, 0x63747473

    invoke-virtual {v4, v15}, LUi;->u(I)LVi;

    move-result-object v4

    if-eqz v4, :cond_26

    iget-object v4, v4, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    goto :goto_1b

    :cond_26
    const/4 v4, 0x0

    :goto_1b
    new-instance v15, LXi;

    invoke-direct {v15, v10, v8, v9}, LXi;-><init>(Landroidx/media3/common/util/ParsableByteArray;Landroidx/media3/common/util/ParsableByteArray;Z)V

    const/16 v8, 0xc

    invoke-virtual {v11, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v9

    const/16 v34, 0x1

    add-int/lit8 v9, v9, -0x1

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v10

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v0

    if-eqz v4, :cond_27

    invoke-virtual {v4, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v16

    goto :goto_1c

    :cond_27
    const/16 v16, 0x0

    :goto_1c
    if-eqz v13, :cond_29

    invoke-virtual {v13, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v8

    if-lez v8, :cond_28

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v17

    const/16 v34, 0x1

    add-int/lit8 v17, v17, -0x1

    move-object/from16 v18, v4

    goto :goto_1e

    :cond_28
    move-object/from16 v18, v4

    const/4 v13, 0x0

    :goto_1d
    const/16 v17, -0x1

    goto :goto_1e

    :cond_29
    move-object/from16 v18, v4

    const/4 v8, 0x0

    goto :goto_1d

    :goto_1e
    invoke-interface {v7}, LZi;->p()I

    move-result v4

    move-object/from16 v19, v7

    move/from16 v20, v8

    iget-wide v7, v14, LPc2;->c:J

    move/from16 v22, v5

    iget v5, v14, LPc2;->b:I

    move/from16 v21, v9

    iget-object v9, v14, LPc2;->i:[J

    move-object/from16 v23, v9

    iget-object v9, v14, LPc2;->h:[J

    move/from16 v24, v10

    iget-object v10, v2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    move-object/from16 v25, v11

    const/4 v11, -0x1

    if-eq v4, v11, :cond_2f

    const-string v11, "audio/raw"

    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_2a

    const-string v11, "audio/g711-mlaw"

    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v11

    if-nez v11, :cond_2a

    const-string v11, "audio/g711-alaw"

    invoke-virtual {v11, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2f

    :cond_2a
    if-nez v21, :cond_2f

    if-nez v16, :cond_2f

    if-nez v20, :cond_2f

    iget v10, v15, LXi;->a:I

    new-array v11, v10, [J

    new-array v12, v10, [I

    :goto_1f
    invoke-virtual {v15}, LXi;->a()Z

    move-result v13

    if-eqz v13, :cond_2b

    iget v13, v15, LXi;->b:I

    move-object/from16 v16, v11

    move-object/from16 v17, v12

    iget-wide v11, v15, LXi;->d:J

    aput-wide v11, v16, v13

    iget v11, v15, LXi;->c:I

    aput v11, v17, v13

    move-object/from16 v11, v16

    move-object/from16 v12, v17

    goto :goto_1f

    :cond_2b
    move-object/from16 v16, v11

    move-object/from16 v17, v12

    int-to-long v11, v0

    const/16 v0, 0x2000

    div-int/2addr v0, v4

    const/4 v13, 0x0

    const/4 v15, 0x0

    :goto_20
    if-ge v13, v10, :cond_2c

    move/from16 v26, v4

    aget v4, v17, v13

    invoke-static {v4, v0}, Landroidx/media3/common/util/Util;->ceilDivide(II)I

    move-result v4

    add-int/2addr v15, v4

    add-int/lit8 v13, v13, 0x1

    move/from16 v4, v26

    goto :goto_20

    :cond_2c
    move/from16 v26, v4

    new-array v4, v15, [J

    new-array v13, v15, [I

    move-object/from16 v18, v4

    new-array v4, v15, [J

    new-array v15, v15, [I

    move-object/from16 v19, v4

    move-wide/from16 v20, v11

    const/4 v4, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/16 v24, 0x0

    :goto_21
    if-ge v4, v10, :cond_2e

    aget v25, v17, v4

    aget-wide v27, v16, v4

    move/from16 v51, v25

    move/from16 v25, v4

    move/from16 v4, v51

    :goto_22
    if-lez v4, :cond_2d

    invoke-static {v0, v4}, Ljava/lang/Math;->min(II)I

    move-result v29

    aput-wide v27, v18, v24

    move/from16 v30, v0

    mul-int v0, v26, v29

    aput v0, v13, v24

    invoke-static {v12, v0}, Ljava/lang/Math;->max(II)I

    move-result v12

    move/from16 v32, v12

    move-object v0, v13

    int-to-long v12, v11

    mul-long v12, v12, v20

    aput-wide v12, v19, v24

    const/16 v34, 0x1

    aput v34, v15, v24

    aget v12, v0, v24

    int-to-long v12, v12

    add-long v27, v27, v12

    add-int v11, v11, v29

    sub-int v4, v4, v29

    add-int/lit8 v24, v24, 0x1

    move-object v13, v0

    move/from16 v0, v30

    move/from16 v12, v32

    goto :goto_22

    :cond_2d
    move/from16 v30, v0

    move-object v0, v13

    add-int/lit8 v4, v25, 0x1

    move/from16 v0, v30

    goto :goto_21

    :cond_2e
    move-object v0, v13

    int-to-long v10, v11

    mul-long v10, v10, v20

    move-object/from16 v16, v0

    move-object/from16 v20, v2

    move-object/from16 v24, v3

    move/from16 v21, v5

    move-wide/from16 v29, v7

    move-object/from16 v28, v9

    move-wide v7, v10

    move/from16 v17, v12

    move-object/from16 v4, v19

    move-object/from16 v19, v15

    move-object/from16 v15, v18

    goto/16 :goto_2f

    :cond_2f
    new-array v4, v6, [J

    new-array v10, v6, [I

    new-array v11, v6, [J

    move/from16 v26, v0

    new-array v0, v6, [I

    move/from16 v1, v20

    move-object/from16 v20, v2

    move/from16 v2, v17

    move/from16 v17, v16

    move-object/from16 v16, v13

    move v13, v1

    move-wide/from16 v29, v7

    move-object/from16 v28, v9

    move-object/from16 v27, v12

    move/from16 v1, v24

    move/from16 v12, v26

    move-wide/from16 v37, v35

    move-wide/from16 v43, v37

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v26, 0x0

    const/16 v32, 0x0

    move-object/from16 v24, v3

    move/from16 v3, v21

    move/from16 v21, v5

    const/4 v5, 0x0

    :goto_23
    const-string v7, "AtomParsers"

    if-ge v5, v6, :cond_39

    const/16 v39, 0x1

    :goto_24
    if-nez v26, :cond_30

    invoke-virtual {v15}, LXi;->a()Z

    move-result v39

    if-eqz v39, :cond_30

    move/from16 v45, v13

    move-object/from16 v41, v14

    iget-wide v13, v15, LXi;->d:J

    move/from16 v46, v6

    iget v6, v15, LXi;->c:I

    move/from16 v26, v6

    move-wide/from16 v43, v13

    move-object/from16 v14, v41

    move/from16 v13, v45

    move/from16 v6, v46

    goto :goto_24

    :cond_30
    move/from16 v46, v6

    move/from16 v45, v13

    move-object/from16 v41, v14

    if-nez v39, :cond_31

    const-string v2, "Unexpected end of chunk data"

    invoke-static {v7, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v4, v5}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v2

    invoke-static {v10, v5}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v4

    invoke-static {v11, v5}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v6

    invoke-static {v0, v5}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v0

    move-object v13, v4

    move-object v11, v6

    move-object v4, v2

    move v6, v5

    :goto_25
    move-object v15, v0

    move/from16 v0, v26

    goto/16 :goto_29

    :cond_31
    if-eqz v18, :cond_33

    move/from16 v7, v32

    :goto_26
    if-nez v7, :cond_32

    if-lez v17, :cond_32

    invoke-virtual/range {v18 .. v18}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v7

    invoke-virtual/range {v18 .. v18}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v9

    add-int/lit8 v17, v17, -0x1

    goto :goto_26

    :cond_32
    add-int/lit8 v7, v7, -0x1

    move/from16 v32, v7

    :cond_33
    aput-wide v43, v4, v5

    invoke-interface/range {v19 .. v19}, LZi;->j()I

    move-result v6

    aput v6, v10, v5

    if-le v6, v8, :cond_34

    move v8, v6

    :cond_34
    int-to-long v6, v9

    add-long v6, v37, v6

    aput-wide v6, v11, v5

    if-nez v16, :cond_35

    const/4 v6, 0x1

    goto :goto_27

    :cond_35
    const/4 v6, 0x0

    :goto_27
    aput v6, v0, v5

    if-ne v5, v2, :cond_36

    const/16 v34, 0x1

    aput v34, v0, v5

    add-int/lit8 v13, v45, -0x1

    if-lez v13, :cond_37

    invoke-static/range {v16 .. v16}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v2

    add-int/lit8 v2, v2, -0x1

    goto :goto_28

    :cond_36
    move/from16 v13, v45

    :cond_37
    :goto_28
    int-to-long v6, v12

    add-long v37, v37, v6

    add-int/lit8 v1, v1, -0x1

    if-nez v1, :cond_38

    if-lez v3, :cond_38

    invoke-virtual/range {v25 .. v25}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v1

    invoke-virtual/range {v25 .. v25}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    add-int/lit8 v3, v3, -0x1

    move v12, v6

    :cond_38
    aget v6, v10, v5

    int-to-long v6, v6

    add-long v43, v43, v6

    add-int/lit8 v26, v26, -0x1

    add-int/lit8 v5, v5, 0x1

    move-object/from16 v14, v41

    move/from16 v6, v46

    goto/16 :goto_23

    :cond_39
    move/from16 v46, v6

    move/from16 v45, v13

    move-object/from16 v41, v14

    move-object v13, v10

    goto :goto_25

    :goto_29
    int-to-long v9, v9

    add-long v9, v37, v9

    if-eqz v18, :cond_3b

    :goto_2a
    if-lez v17, :cond_3b

    invoke-virtual/range {v18 .. v18}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v2

    if-eqz v2, :cond_3a

    const/4 v2, 0x0

    goto :goto_2b

    :cond_3a
    invoke-virtual/range {v18 .. v18}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    add-int/lit8 v17, v17, -0x1

    goto :goto_2a

    :cond_3b
    const/4 v2, 0x1

    :goto_2b
    if-nez v45, :cond_3d

    if-nez v1, :cond_3d

    if-nez v0, :cond_3d

    if-nez v3, :cond_3d

    if-nez v32, :cond_3d

    if-nez v2, :cond_3c

    goto :goto_2c

    :cond_3c
    move-object/from16 v17, v4

    move/from16 v18, v6

    move-object/from16 v14, v41

    goto :goto_2e

    :cond_3d
    :goto_2c
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v12, "Inconsistent stbl box for track "

    invoke-direct {v5, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    move-object/from16 v14, v41

    iget v12, v14, LPc2;->a:I

    move/from16 v16, v2

    const-string v2, ": remainingSynchronizationSamples "

    move-object/from16 v17, v4

    const-string v4, ", remainingSamplesAtTimestampDelta "

    move/from16 v18, v6

    move/from16 v6, v45

    invoke-static {v12, v6, v2, v4, v5}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v2, ", remainingSamplesInChunk "

    const-string v4, ", remainingTimestampDeltaChanges "

    invoke-static {v1, v0, v2, v4, v5}, LLz;->r(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, ", remainingSamplesAtTimestampOffset "

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v0, v32

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    if-nez v16, :cond_3e

    const-string v12, ", ctts invalid"

    goto :goto_2d

    :cond_3e
    move-object/from16 v12, v27

    :goto_2d
    invoke-virtual {v5, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v7, v0}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :goto_2e
    move-object v4, v11

    move-object/from16 v16, v13

    move-object/from16 v19, v15

    move-object/from16 v15, v17

    move/from16 v6, v18

    move/from16 v17, v8

    move-wide v7, v9

    :goto_2f
    const-wide/32 v9, 0xf4240

    iget-wide v11, v14, LPc2;->c:J

    invoke-static/range {v7 .. v12}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v0

    const-wide/32 v2, 0xf4240

    if-nez v28, :cond_3f

    move-wide/from16 v9, v29

    invoke-static {v4, v2, v3, v9, v10}, Landroidx/media3/common/util/Util;->scaleLargeTimestampsInPlace([JJJ)V

    new-instance v13, Lad2;

    move-wide/from16 v20, v0

    move-object/from16 v18, v4

    invoke-direct/range {v13 .. v21}, Lad2;-><init>(LPc2;[J[II[J[IJ)V

    :goto_30
    move-object/from16 v0, v24

    goto/16 :goto_41

    :cond_3f
    move-object v11, v4

    move-object/from16 v0, v28

    move-wide/from16 v9, v29

    array-length v1, v0

    const/4 v4, 0x1

    if-ne v1, v4, :cond_44

    move/from16 v1, v21

    if-ne v1, v4, :cond_43

    array-length v4, v11

    const/4 v5, 0x2

    if-lt v4, v5, :cond_43

    invoke-static/range {v23 .. v23}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [J

    const/4 v5, 0x0

    aget-wide v12, v4, v5

    aget-wide v25, v0, v5

    iget-wide v2, v14, LPc2;->c:J

    move v4, v6

    iget-wide v5, v14, LPc2;->d:J

    move-wide/from16 v27, v2

    move-wide/from16 v29, v5

    invoke-static/range {v25 .. v30}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v2

    add-long/2addr v2, v12

    array-length v5, v11

    const/16 v34, 0x1

    add-int/lit8 v5, v5, -0x1

    move-wide/from16 v25, v2

    const/4 v2, 0x0

    const/4 v6, 0x4

    invoke-static {v6, v2, v5}, Landroidx/media3/common/util/Util;->constrainValue(III)I

    move-result v3

    move/from16 v40, v6

    array-length v6, v11

    add-int/lit8 v6, v6, -0x4

    invoke-static {v6, v2, v5}, Landroidx/media3/common/util/Util;->constrainValue(III)I

    move-result v5

    aget-wide v27, v11, v2

    cmp-long v2, v27, v12

    if-gtz v2, :cond_40

    aget-wide v2, v11, v3

    cmp-long v2, v12, v2

    if-gez v2, :cond_40

    aget-wide v2, v11, v5

    cmp-long v2, v2, v25

    if-gez v2, :cond_40

    cmp-long v2, v25, v7

    if-gtz v2, :cond_40

    const/4 v2, 0x1

    goto :goto_31

    :cond_40
    const/4 v2, 0x0

    :goto_31
    if-eqz v2, :cond_41

    sub-long v43, v7, v25

    sub-long v45, v12, v27

    move-object/from16 v2, v20

    iget v3, v2, Landroidx/media3/common/Format;->sampleRate:I

    int-to-long v5, v3

    iget-wide v12, v14, LPc2;->c:J

    move-wide/from16 v47, v5

    move-wide/from16 v49, v12

    invoke-static/range {v45 .. v50}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v5

    iget v2, v2, Landroidx/media3/common/Format;->sampleRate:I

    int-to-long v2, v2

    iget-wide v12, v14, LPc2;->c:J

    move-wide/from16 v45, v2

    move-wide/from16 v47, v12

    invoke-static/range {v43 .. v48}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v2

    cmp-long v12, v5, v35

    if-nez v12, :cond_42

    cmp-long v12, v2, v35

    if-eqz v12, :cond_41

    goto :goto_32

    :cond_41
    move-object/from16 v5, p1

    goto :goto_33

    :cond_42
    :goto_32
    const-wide/32 v12, 0x7fffffff

    cmp-long v18, v5, v12

    if-gtz v18, :cond_41

    cmp-long v12, v2, v12

    if-gtz v12, :cond_41

    long-to-int v1, v5

    move-object/from16 v5, p1

    iput v1, v5, Lxf0;->a:I

    long-to-int v1, v2

    iput v1, v5, Lxf0;->b:I

    const-wide/32 v1, 0xf4240

    invoke-static {v11, v1, v2, v9, v10}, Landroidx/media3/common/util/Util;->scaleLargeTimestampsInPlace([JJJ)V

    const/16 v31, 0x0

    aget-wide v25, v0, v31

    const-wide/32 v27, 0xf4240

    iget-wide v0, v14, LPc2;->d:J

    move-wide/from16 v29, v0

    invoke-static/range {v25 .. v30}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v20

    new-instance v13, Lad2;

    move-object/from16 v18, v11

    invoke-direct/range {v13 .. v21}, Lad2;-><init>(LPc2;[J[II[J[IJ)V

    goto/16 :goto_30

    :cond_43
    move-object/from16 v5, p1

    move v4, v6

    goto :goto_33

    :cond_44
    move-object/from16 v5, p1

    move v4, v6

    move/from16 v1, v21

    :goto_33
    array-length v2, v0

    const/4 v9, 0x1

    if-ne v2, v9, :cond_47

    const/16 v31, 0x0

    aget-wide v2, v0, v31

    cmp-long v2, v2, v35

    if-nez v2, :cond_46

    invoke-static/range {v23 .. v23}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [J

    aget-wide v1, v0, v31

    const/4 v0, 0x0

    :goto_34
    array-length v3, v11

    if-ge v0, v3, :cond_45

    aget-wide v3, v11, v0

    sub-long v25, v3, v1

    const-wide/32 v27, 0xf4240

    iget-wide v3, v14, LPc2;->c:J

    move-wide/from16 v29, v3

    invoke-static/range {v25 .. v30}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v3

    aput-wide v3, v11, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_34

    :cond_45
    sub-long v25, v7, v1

    const-wide/32 v27, 0xf4240

    iget-wide v0, v14, LPc2;->c:J

    move-wide/from16 v29, v0

    invoke-static/range {v25 .. v30}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v20

    new-instance v13, Lad2;

    move-object/from16 v18, v11

    invoke-direct/range {v13 .. v21}, Lad2;-><init>(LPc2;[J[II[J[IJ)V

    goto/16 :goto_30

    :cond_46
    const/4 v9, 0x1

    :cond_47
    move-object/from16 v13, v16

    move-object/from16 v2, v19

    if-ne v1, v9, :cond_48

    const/4 v3, 0x1

    goto :goto_35

    :cond_48
    const/4 v3, 0x0

    :goto_35
    array-length v6, v0

    new-array v6, v6, [I

    array-length v7, v0

    new-array v7, v7, [I

    invoke-static/range {v23 .. v23}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, [J

    move/from16 v16, v4

    const/4 v4, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    :goto_36
    array-length v5, v0

    if-ge v9, v5, :cond_4c

    move-object/from16 v18, v6

    aget-wide v5, v8, v9

    const-wide/16 v19, -0x1

    cmp-long v19, v5, v19

    if-eqz v19, :cond_4b

    aget-wide v25, v0, v9

    move-object/from16 v19, v7

    move-object/from16 v20, v8

    iget-wide v7, v14, LPc2;->c:J

    move-wide/from16 v27, v7

    iget-wide v7, v14, LPc2;->d:J

    move-wide/from16 v29, v7

    invoke-static/range {v25 .. v30}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v7

    move-wide/from16 v25, v7

    const/4 v7, 0x1

    invoke-static {v11, v5, v6, v7, v7}, Landroidx/media3/common/util/Util;->binarySearchFloor([JJZZ)I

    move-result v8

    aput v8, v18, v9

    add-long v5, v5, v25

    const/4 v8, 0x0

    invoke-static {v11, v5, v6, v3, v8}, Landroidx/media3/common/util/Util;->binarySearchCeil([JJZZ)I

    move-result v5

    aput v5, v19, v9

    :goto_37
    aget v5, v18, v9

    aget v6, v19, v9

    if-ge v5, v6, :cond_49

    aget v21, v2, v5

    and-int/lit8 v21, v21, 0x1

    if-nez v21, :cond_49

    add-int/lit8 v5, v5, 0x1

    aput v5, v18, v9

    const/4 v7, 0x1

    goto :goto_37

    :cond_49
    sub-int v7, v6, v5

    add-int/2addr v7, v12

    if-eq v4, v5, :cond_4a

    const/4 v4, 0x1

    goto :goto_38

    :cond_4a
    move v4, v8

    :goto_38
    or-int/2addr v4, v10

    move v10, v4

    move v4, v6

    move v12, v7

    goto :goto_39

    :cond_4b
    move-object/from16 v19, v7

    move-object/from16 v20, v8

    const/4 v8, 0x0

    :goto_39
    add-int/lit8 v9, v9, 0x1

    move-object/from16 v6, v18

    move-object/from16 v7, v19

    move-object/from16 v8, v20

    goto :goto_36

    :cond_4c
    move-object/from16 v18, v6

    move-object/from16 v19, v7

    move/from16 v4, v16

    const/4 v8, 0x0

    if-eq v12, v4, :cond_4d

    const/4 v3, 0x1

    goto :goto_3a

    :cond_4d
    move v3, v8

    :goto_3a
    or-int/2addr v3, v10

    if-eqz v3, :cond_4e

    new-array v4, v12, [J

    goto :goto_3b

    :cond_4e
    move-object v4, v15

    :goto_3b
    if-eqz v3, :cond_4f

    new-array v5, v12, [I

    goto :goto_3c

    :cond_4f
    move-object v5, v13

    :goto_3c
    if-eqz v3, :cond_50

    move/from16 v17, v8

    :cond_50
    if-eqz v3, :cond_51

    new-array v6, v12, [I

    goto :goto_3d

    :cond_51
    move-object v6, v2

    :goto_3d
    new-array v7, v12, [J

    move v9, v8

    move v10, v9

    move-wide/from16 v25, v35

    :goto_3e
    array-length v12, v0

    if-ge v9, v12, :cond_57

    aget-wide v20, v23, v9

    aget v12, v18, v9

    aget v8, v19, v9

    move-object/from16 v16, v0

    if-eqz v3, :cond_52

    sub-int v0, v8, v12

    invoke-static {v15, v12, v4, v10, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v13, v12, v5, v10, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v2, v12, v6, v10, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_52
    move/from16 v0, v17

    :goto_3f
    if-ge v12, v8, :cond_56

    const-wide/32 v27, 0xf4240

    move-object/from16 v32, v2

    move/from16 v33, v3

    iget-wide v2, v14, LPc2;->d:J

    move-wide/from16 v29, v2

    invoke-static/range {v25 .. v30}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v2

    aget-wide v27, v11, v12

    sub-long v43, v27, v20

    const-wide/32 v45, 0xf4240

    move-wide/from16 v27, v2

    iget-wide v2, v14, LPc2;->c:J

    move-wide/from16 v47, v2

    invoke-static/range {v43 .. v48}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v2

    move-object/from16 v37, v4

    const/4 v4, 0x1

    if-eq v1, v4, :cond_53

    move/from16 v17, v4

    goto :goto_40

    :cond_53
    const/16 v17, 0x0

    :goto_40
    move-object/from16 v34, v5

    move-wide/from16 v4, v35

    if-eqz v17, :cond_54

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    :cond_54
    add-long v2, v27, v2

    aput-wide v2, v7, v10

    if-eqz v33, :cond_55

    aget v2, v34, v10

    if-le v2, v0, :cond_55

    aget v0, v13, v12

    :cond_55
    add-int/lit8 v10, v10, 0x1

    add-int/lit8 v12, v12, 0x1

    move-wide/from16 v35, v4

    move-object/from16 v2, v32

    move/from16 v3, v33

    move-object/from16 v5, v34

    move-object/from16 v4, v37

    goto :goto_3f

    :cond_56
    move-object/from16 v32, v2

    move/from16 v33, v3

    move-object/from16 v37, v4

    move-object/from16 v34, v5

    move-wide/from16 v4, v35

    aget-wide v2, v16, v9

    add-long v25, v25, v2

    add-int/lit8 v9, v9, 0x1

    move/from16 v17, v0

    move-object/from16 v0, v16

    move-object/from16 v2, v32

    move/from16 v3, v33

    move-object/from16 v5, v34

    move-object/from16 v4, v37

    const/4 v8, 0x0

    goto/16 :goto_3e

    :cond_57
    move-object/from16 v37, v4

    move-object/from16 v34, v5

    const-wide/32 v27, 0xf4240

    iget-wide v0, v14, LPc2;->d:J

    move-wide/from16 v29, v0

    invoke-static/range {v25 .. v30}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v20

    new-instance v13, Lad2;

    move-object/from16 v19, v6

    move-object/from16 v18, v7

    move-object/from16 v16, v34

    move-object/from16 v15, v37

    invoke-direct/range {v13 .. v21}, Lad2;-><init>(LPc2;[J[II[J[IJ)V

    goto/16 :goto_30

    :goto_41
    invoke-virtual {v0, v13}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_42
    add-int/lit8 v5, v22, 0x1

    move-object v3, v0

    move-object/from16 v2, v42

    move-object/from16 v0, p0

    goto/16 :goto_0

    :cond_58
    const-string v0, "Track has no sample table size information"

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_59
    const/4 v1, 0x0

    const-string v0, "Malformed sample table (stbl) missing sample description (stsd)"

    invoke-static {v0, v1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_5a
    move-object v0, v3

    return-object v0
.end method
