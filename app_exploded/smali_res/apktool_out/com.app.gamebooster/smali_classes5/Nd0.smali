.class public final LNd0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# static fields
.field public static final I:[B

.field public static final J:Landroidx/media3/common/Format;


# instance fields
.field public A:I

.field public B:I

.field public C:I

.field public D:Z

.field public E:Lr50;

.field public F:[LYc2;

.field public G:[LYc2;

.field public H:Z

.field public final a:LRP;

.field public final b:I

.field public final c:Ljava/util/List;

.field public final d:Landroid/util/SparseArray;

.field public final e:Landroidx/media3/common/util/ParsableByteArray;

.field public final f:Landroidx/media3/common/util/ParsableByteArray;

.field public final g:Landroidx/media3/common/util/ParsableByteArray;

.field public final h:[B

.field public final i:Landroidx/media3/common/util/ParsableByteArray;

.field public final j:Landroidx/media3/common/util/TimestampAdjuster;

.field public final k:LQz0;

.field public final l:Landroidx/media3/common/util/ParsableByteArray;

.field public final m:Ljava/util/ArrayDeque;

.field public final n:Ljava/util/ArrayDeque;

.field public o:LgG1;

.field public p:I

.field public q:I

.field public r:J

.field public s:I

.field public t:Landroidx/media3/common/util/ParsableByteArray;

.field public u:J

.field public v:I

.field public w:J

.field public x:J

.field public y:J

.field public z:LMd0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x10

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, LNd0;->I:[B

    new-instance v0, Landroidx/media3/common/Format$Builder;

    invoke-direct {v0}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v1, "application/x-emsg"

    invoke-virtual {v0, v1}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v0

    sput-object v0, LNd0;->J:Landroidx/media3/common/Format;

    return-void

    nop

    :array_0
    .array-data 1
        -0x5et
        0x39t
        0x4ft
        0x52t
        0x5at
        -0x65t
        0x4ft
        0x14t
        -0x5et
        0x44t
        0x6ct
        0x42t
        0x7ct
        0x64t
        -0x73t
        -0xct
    .end array-data
.end method

.method public constructor <init>(ILRP;)V
    .locals 2

    .line 1
    sget-object v0, Lns0;->b:Ljs0;

    .line 2
    sget-object v0, LgG1;->e:LgG1;

    const/4 v1, 0x0

    .line 3
    invoke-direct {p0, p2, p1, v1, v0}, LNd0;-><init>(LRP;ILandroidx/media3/common/util/TimestampAdjuster;Ljava/util/List;)V

    return-void
.end method

.method public constructor <init>(LRP;ILandroidx/media3/common/util/TimestampAdjuster;Ljava/util/List;)V
    .locals 0

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LNd0;->a:LRP;

    .line 6
    iput p2, p0, LNd0;->b:I

    .line 7
    iput-object p3, p0, LNd0;->j:Landroidx/media3/common/util/TimestampAdjuster;

    .line 8
    invoke-static {p4}, Ljava/util/Collections;->unmodifiableList(Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LNd0;->c:Ljava/util/List;

    .line 9
    new-instance p1, LQz0;

    const/16 p2, 0xd

    invoke-direct {p1, p2}, LQz0;-><init>(I)V

    iput-object p1, p0, LNd0;->k:LQz0;

    .line 10
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/16 p2, 0x10

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, LNd0;->l:Landroidx/media3/common/util/ParsableByteArray;

    .line 11
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    sget-object p3, Lfk0;->h:[B

    invoke-direct {p1, p3}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object p1, p0, LNd0;->e:Landroidx/media3/common/util/ParsableByteArray;

    .line 12
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/4 p3, 0x5

    invoke-direct {p1, p3}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, LNd0;->f:Landroidx/media3/common/util/ParsableByteArray;

    .line 13
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LNd0;->g:Landroidx/media3/common/util/ParsableByteArray;

    .line 14
    new-array p1, p2, [B

    iput-object p1, p0, LNd0;->h:[B

    .line 15
    new-instance p2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p2, p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object p2, p0, LNd0;->i:Landroidx/media3/common/util/ParsableByteArray;

    .line 16
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LNd0;->m:Ljava/util/ArrayDeque;

    .line 17
    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LNd0;->n:Ljava/util/ArrayDeque;

    .line 18
    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LNd0;->d:Landroid/util/SparseArray;

    .line 19
    sget-object p1, Lns0;->b:Ljs0;

    .line 20
    sget-object p1, LgG1;->e:LgG1;

    .line 21
    iput-object p1, p0, LNd0;->o:LgG1;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    .line 22
    iput-wide p1, p0, LNd0;->x:J

    .line 23
    iput-wide p1, p0, LNd0;->w:J

    .line 24
    iput-wide p1, p0, LNd0;->y:J

    .line 25
    sget-object p1, Lr50;->W8:Lq50;

    iput-object p1, p0, LNd0;->E:Lr50;

    const/4 p1, 0x0

    .line 26
    new-array p2, p1, [LYc2;

    iput-object p2, p0, LNd0;->F:[LYc2;

    .line 27
    new-array p1, p1, [LYc2;

    iput-object p1, p0, LNd0;->G:[LYc2;

    return-void
.end method

.method public static d(Ljava/util/List;)Landroidx/media3/common/DrmInitData;
    .locals 8

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    move-object v3, v1

    :goto_0
    if-ge v2, v0, :cond_4

    invoke-interface {p0, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LVi;

    iget v5, v4, LWi;->b:I

    const v6, 0x70737368    # 3.013775E29f

    if-ne v5, v6, :cond_3

    if-nez v3, :cond_0

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    :cond_0
    iget-object v4, v4, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-static {v4}, Lsh0;->R([B)LH9;

    move-result-object v5

    if-nez v5, :cond_1

    move-object v5, v1

    goto :goto_1

    :cond_1
    iget-object v5, v5, LH9;->c:Ljava/lang/Object;

    check-cast v5, Ljava/util/UUID;

    :goto_1
    if-nez v5, :cond_2

    const-string v4, "FragmentedMp4Extractor"

    const-string v5, "Skipped pssh atom (failed to extract uuid)"

    invoke-static {v4, v5}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_2
    new-instance v6, Landroidx/media3/common/DrmInitData$SchemeData;

    const-string v7, "video/mp4"

    invoke-direct {v6, v5, v7, v4}, Landroidx/media3/common/DrmInitData$SchemeData;-><init>(Ljava/util/UUID;Ljava/lang/String;[B)V

    invoke-virtual {v3, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    :goto_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_4
    if-nez v3, :cond_5

    return-object v1

    :cond_5
    new-instance p0, Landroidx/media3/common/DrmInitData;

    invoke-direct {p0, v3}, Landroidx/media3/common/DrmInitData;-><init>(Ljava/util/List;)V

    return-object p0
.end method

.method public static f(Landroidx/media3/common/util/ParsableByteArray;ILSc2;)V
    .locals 5

    add-int/lit8 p1, p1, 0x8

    invoke-virtual {p0, p1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result p1

    and-int/lit8 v0, p1, 0x1

    if-nez v0, :cond_3

    and-int/lit8 p1, p1, 0x2

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_0

    move p1, v1

    goto :goto_0

    :cond_0
    move p1, v0

    :goto_0
    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v2

    if-nez v2, :cond_1

    iget-object p0, p2, LSc2;->l:[Z

    iget p1, p2, LSc2;->e:I

    invoke-static {p0, v0, p1, v0}, Ljava/util/Arrays;->fill([ZIIZ)V

    return-void

    :cond_1
    iget v3, p2, LSc2;->e:I

    iget-object v4, p2, LSc2;->n:Landroidx/media3/common/util/ParsableByteArray;

    if-ne v2, v3, :cond_2

    iget-object v3, p2, LSc2;->l:[Z

    invoke-static {v3, v0, v2, p1}, Ljava/util/Arrays;->fill([ZIIZ)V

    invoke-virtual {p0}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result p1

    invoke-virtual {v4, p1}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    iput-boolean v1, p2, LSc2;->k:Z

    iput-boolean v1, p2, LSc2;->o:Z

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object p1

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v1

    invoke-virtual {p0, p1, v0, v1}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    invoke-virtual {v4, v0}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iput-boolean v0, p2, LSc2;->o:Z

    return-void

    :cond_2
    const-string p0, "Senc sample count "

    const-string p1, " is different from fragment sample count"

    invoke-static {v2, p0, p1}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    iget p1, p2, LSc2;->e:I

    invoke-virtual {p0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const/4 p1, 0x0

    invoke-static {p0, p1}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0

    :cond_3
    const-string p0, "Overriding TrackEncryptionBox parameters is unsupported."

    invoke-static {p0}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 32

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    :goto_0
    iget v2, v1, LNd0;->p:I

    const v3, 0x656d7367

    const v4, 0x73696478

    iget-object v5, v1, LNd0;->m:Ljava/util/ArrayDeque;

    iget-object v6, v1, LNd0;->d:Landroid/util/SparseArray;

    const/4 v8, 0x0

    const/4 v9, 0x2

    const/4 v10, 0x0

    const/4 v11, 0x1

    if-eqz v2, :cond_3e

    iget-object v12, v1, LNd0;->n:Ljava/util/ArrayDeque;

    const-string v13, "FragmentedMp4Extractor"

    iget-object v15, v1, LNd0;->j:Landroidx/media3/common/util/TimestampAdjuster;

    if-eq v2, v11, :cond_2c

    const-wide v3, 0x7fffffffffffffffL

    if-eq v2, v9, :cond_27

    iget-object v2, v1, LNd0;->z:LMd0;

    if-nez v2, :cond_9

    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    move-result v2

    move-wide/from16 v16, v3

    move-object v3, v8

    move v4, v10

    :goto_1
    if-ge v4, v2, :cond_4

    invoke-virtual {v6, v4}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v18

    move/from16 p2, v9

    move-object/from16 v9, v18

    check-cast v9, LMd0;

    iget-boolean v14, v9, LMd0;->l:Z

    const/16 v19, 0x8

    iget-object v7, v9, LMd0;->b:LSc2;

    if-nez v14, :cond_0

    iget v11, v9, LMd0;->f:I

    iget-object v5, v9, LMd0;->d:Lad2;

    iget v5, v5, Lad2;->b:I

    if-eq v11, v5, :cond_3

    :cond_0
    if-eqz v14, :cond_1

    iget v5, v9, LMd0;->h:I

    iget v11, v7, LSc2;->d:I

    if-ne v5, v11, :cond_1

    goto :goto_3

    :cond_1
    if-nez v14, :cond_2

    iget-object v5, v9, LMd0;->d:Lad2;

    iget-object v5, v5, Lad2;->c:[J

    iget v7, v9, LMd0;->f:I

    aget-wide v22, v5, v7

    goto :goto_2

    :cond_2
    iget-object v5, v7, LSc2;->f:[J

    iget v7, v9, LMd0;->h:I

    aget-wide v22, v5, v7

    :goto_2
    cmp-long v5, v22, v16

    if-gez v5, :cond_3

    move-object v3, v9

    move-wide/from16 v16, v22

    :cond_3
    :goto_3
    add-int/lit8 v4, v4, 0x1

    move/from16 v9, p2

    const/4 v11, 0x1

    goto :goto_1

    :cond_4
    move/from16 p2, v9

    const/16 v19, 0x8

    if-nez v3, :cond_6

    iget-wide v2, v1, LNd0;->u:J

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v4

    sub-long/2addr v2, v4

    long-to-int v2, v2

    if-ltz v2, :cond_5

    invoke-interface {v0, v2}, Lp50;->i(I)V

    iput v10, v1, LNd0;->p:I

    iput v10, v1, LNd0;->s:I

    goto/16 :goto_0

    :cond_5
    const-string v0, "Offset to end of mdat was negative."

    invoke-static {v0, v8}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_6
    iget-boolean v2, v3, LMd0;->l:Z

    if-nez v2, :cond_7

    iget-object v2, v3, LMd0;->d:Lad2;

    iget-object v2, v2, Lad2;->c:[J

    iget v4, v3, LMd0;->f:I

    aget-wide v4, v2, v4

    goto :goto_4

    :cond_7
    iget-object v2, v3, LMd0;->b:LSc2;

    iget-object v2, v2, LSc2;->f:[J

    iget v4, v3, LMd0;->h:I

    aget-wide v4, v2, v4

    :goto_4
    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v6

    sub-long/2addr v4, v6

    long-to-int v2, v4

    if-gez v2, :cond_8

    const-string v2, "Ignoring negative offset to sample data."

    invoke-static {v13, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    move v2, v10

    :cond_8
    invoke-interface {v0, v2}, Lp50;->i(I)V

    iput-object v3, v1, LNd0;->z:LMd0;

    move-object v2, v3

    goto :goto_5

    :cond_9
    move/from16 p2, v9

    const/16 v19, 0x8

    :goto_5
    iget-object v3, v2, LMd0;->b:LSc2;

    iget v4, v1, LNd0;->p:I

    const/4 v5, 0x6

    const/4 v6, 0x3

    if-ne v4, v6, :cond_12

    iget-boolean v4, v2, LMd0;->l:Z

    if-nez v4, :cond_a

    iget-object v4, v2, LMd0;->d:Lad2;

    iget-object v4, v4, Lad2;->d:[I

    iget v6, v2, LMd0;->f:I

    aget v4, v4, v6

    goto :goto_6

    :cond_a
    iget-object v4, v3, LSc2;->h:[I

    iget v6, v2, LMd0;->f:I

    aget v4, v4, v6

    :goto_6
    iput v4, v1, LNd0;->A:I

    iget v6, v2, LMd0;->f:I

    iget v7, v2, LMd0;->i:I

    if-ge v6, v7, :cond_f

    invoke-interface {v0, v4}, Lp50;->i(I)V

    invoke-virtual {v2}, LMd0;->a()LRc2;

    move-result-object v0

    if-nez v0, :cond_b

    goto :goto_7

    :cond_b
    iget-object v4, v3, LSc2;->n:Landroidx/media3/common/util/ParsableByteArray;

    iget v0, v0, LRc2;->d:I

    if-eqz v0, :cond_c

    invoke-virtual {v4, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_c
    iget v0, v2, LMd0;->f:I

    iget-boolean v6, v3, LSc2;->k:Z

    if-eqz v6, :cond_d

    iget-object v3, v3, LSc2;->l:[Z

    aget-boolean v0, v3, v0

    if-eqz v0, :cond_d

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v0

    mul-int/2addr v0, v5

    invoke-virtual {v4, v0}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_d
    :goto_7
    invoke-virtual {v2}, LMd0;->b()Z

    move-result v0

    if-nez v0, :cond_e

    iput-object v8, v1, LNd0;->z:LMd0;

    :cond_e
    const/4 v6, 0x3

    iput v6, v1, LNd0;->p:I

    return v10

    :cond_f
    iget-object v6, v2, LMd0;->d:Lad2;

    iget-object v6, v6, Lad2;->a:LPc2;

    iget v6, v6, LPc2;->g:I

    const/4 v7, 0x1

    if-ne v6, v7, :cond_10

    add-int/lit8 v4, v4, -0x8

    iput v4, v1, LNd0;->A:I

    move/from16 v4, v19

    invoke-interface {v0, v4}, Lp50;->i(I)V

    :cond_10
    iget-object v4, v2, LMd0;->d:Lad2;

    iget-object v4, v4, Lad2;->a:LPc2;

    iget-object v4, v4, LPc2;->f:Landroidx/media3/common/Format;

    iget-object v4, v4, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v6, "audio/ac4"

    invoke-virtual {v6, v4}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_11

    iget v4, v1, LNd0;->A:I

    const/4 v6, 0x7

    invoke-virtual {v2, v4, v6}, LMd0;->c(II)I

    move-result v4

    iput v4, v1, LNd0;->B:I

    iget v4, v1, LNd0;->A:I

    iget-object v7, v1, LNd0;->i:Landroidx/media3/common/util/ParsableByteArray;

    invoke-static {v4, v7}, Lx2;->a(ILandroidx/media3/common/util/ParsableByteArray;)V

    iget-object v4, v2, LMd0;->a:LYc2;

    invoke-interface {v4, v7, v6, v10}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v4, v1, LNd0;->B:I

    add-int/2addr v4, v6

    iput v4, v1, LNd0;->B:I

    goto :goto_8

    :cond_11
    iget v4, v1, LNd0;->A:I

    invoke-virtual {v2, v4, v10}, LMd0;->c(II)I

    move-result v4

    iput v4, v1, LNd0;->B:I

    :goto_8
    iget v4, v1, LNd0;->A:I

    iget v6, v1, LNd0;->B:I

    add-int/2addr v4, v6

    iput v4, v1, LNd0;->A:I

    const/4 v4, 0x4

    iput v4, v1, LNd0;->p:I

    iput v10, v1, LNd0;->C:I

    :cond_12
    iget-object v4, v2, LMd0;->d:Lad2;

    iget-object v6, v4, Lad2;->a:LPc2;

    iget-object v7, v2, LMd0;->a:LYc2;

    iget-boolean v9, v2, LMd0;->l:Z

    if-nez v9, :cond_13

    iget-object v4, v4, Lad2;->f:[J

    iget v9, v2, LMd0;->f:I

    aget-wide v13, v4, v9

    goto :goto_9

    :cond_13
    iget v4, v2, LMd0;->f:I

    iget-object v9, v3, LSc2;->i:[J

    aget-wide v13, v9, v4

    :goto_9
    if-eqz v15, :cond_14

    invoke-virtual {v15, v13, v14}, Landroidx/media3/common/util/TimestampAdjuster;->adjustSampleTimestamp(J)J

    move-result-wide v13

    :cond_14
    iget v4, v6, LPc2;->j:I

    iget-object v9, v6, LPc2;->f:Landroidx/media3/common/Format;

    if-eqz v4, :cond_1c

    iget-object v4, v1, LNd0;->f:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v11

    aput-byte v10, v11, v10

    const/16 v20, 0x1

    aput-byte v10, v11, v20

    aput-byte v10, v11, p2

    iget v6, v6, LPc2;->j:I

    add-int/lit8 v8, v6, 0x1

    const/16 v18, 0x4

    rsub-int/lit8 v6, v6, 0x4

    :goto_a
    iget v5, v1, LNd0;->B:I

    iget v10, v1, LNd0;->A:I

    if-ge v5, v10, :cond_1d

    iget v5, v1, LNd0;->C:I

    const-string v10, "video/hevc"

    if-nez v5, :cond_1a

    invoke-interface {v0, v11, v6, v8}, Lp50;->readFully([BII)V

    const/4 v5, 0x0

    invoke-virtual {v4, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    move/from16 p2, v6

    const/4 v6, 0x1

    if-lt v5, v6, :cond_19

    add-int/lit8 v5, v5, -0x1

    iput v5, v1, LNd0;->C:I

    iget-object v5, v1, LNd0;->e:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v6, 0x0

    invoke-virtual {v5, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    move/from16 v19, v8

    const/4 v8, 0x4

    invoke-interface {v7, v5, v8, v6}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    const/4 v5, 0x1

    invoke-interface {v7, v4, v5, v6}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget-object v5, v1, LNd0;->G:[LYc2;

    array-length v5, v5

    if-lez v5, :cond_17

    iget-object v5, v9, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    aget-byte v6, v11, v8

    const-string v8, "video/avc"

    invoke-virtual {v8, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_15

    and-int/lit8 v8, v6, 0x1f

    move-object/from16 v22, v4

    const/4 v4, 0x6

    if-eq v8, v4, :cond_16

    goto :goto_b

    :cond_15
    move-object/from16 v22, v4

    const/4 v4, 0x6

    :goto_b
    invoke-virtual {v10, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_18

    and-int/lit8 v5, v6, 0x7e

    const/16 v20, 0x1

    shr-int/lit8 v5, v5, 0x1

    const/16 v6, 0x27

    if-ne v5, v6, :cond_18

    :cond_16
    const/4 v5, 0x1

    goto :goto_c

    :cond_17
    move-object/from16 v22, v4

    const/4 v4, 0x6

    :cond_18
    const/4 v5, 0x0

    :goto_c
    iput-boolean v5, v1, LNd0;->D:Z

    iget v5, v1, LNd0;->B:I

    add-int/lit8 v5, v5, 0x5

    iput v5, v1, LNd0;->B:I

    iget v5, v1, LNd0;->A:I

    add-int v5, v5, p2

    iput v5, v1, LNd0;->A:I

    :goto_d
    move/from16 v6, p2

    move/from16 v8, v19

    move-object/from16 v4, v22

    const/4 v10, 0x0

    goto :goto_a

    :cond_19
    const-string v0, "Invalid NAL length"

    const/4 v2, 0x0

    invoke-static {v0, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_1a
    move-object/from16 v22, v4

    move/from16 p2, v6

    move/from16 v19, v8

    const/4 v4, 0x6

    iget-boolean v6, v1, LNd0;->D:Z

    if-eqz v6, :cond_1b

    iget-object v6, v1, LNd0;->g:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v6, v5}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    iget v8, v1, LNd0;->C:I

    const/4 v4, 0x0

    invoke-interface {v0, v5, v4, v8}, Lp50;->readFully([BII)V

    iget v5, v1, LNd0;->C:I

    invoke-interface {v7, v6, v5, v4}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v4, v1, LNd0;->C:I

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v8

    invoke-static {v8, v5}, Lfk0;->u0(I[B)I

    move-result v5

    iget-object v8, v9, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v10, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v6, v8}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v6, v5}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    iget-object v5, v1, LNd0;->G:[LYc2;

    invoke-static {v13, v14, v6, v5}, Lpe0;->h(JLandroidx/media3/common/util/ParsableByteArray;[LYc2;)V

    goto :goto_e

    :cond_1b
    const/4 v4, 0x0

    invoke-interface {v7, v0, v5, v4}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result v5

    move v4, v5

    :goto_e
    iget v5, v1, LNd0;->B:I

    add-int/2addr v5, v4

    iput v5, v1, LNd0;->B:I

    iget v5, v1, LNd0;->C:I

    sub-int/2addr v5, v4

    iput v5, v1, LNd0;->C:I

    goto :goto_d

    :cond_1c
    :goto_f
    iget v4, v1, LNd0;->B:I

    iget v5, v1, LNd0;->A:I

    if-ge v4, v5, :cond_1d

    sub-int/2addr v5, v4

    const/4 v4, 0x0

    invoke-interface {v7, v0, v5, v4}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result v5

    iget v4, v1, LNd0;->B:I

    add-int/2addr v4, v5

    iput v4, v1, LNd0;->B:I

    goto :goto_f

    :cond_1d
    iget-boolean v0, v2, LMd0;->l:Z

    if-nez v0, :cond_1e

    iget-object v0, v2, LMd0;->d:Lad2;

    iget-object v0, v0, Lad2;->g:[I

    iget v3, v2, LMd0;->f:I

    aget v11, v0, v3

    goto :goto_10

    :cond_1e
    iget-object v0, v3, LSc2;->j:[Z

    iget v3, v2, LMd0;->f:I

    aget-boolean v0, v0, v3

    if-eqz v0, :cond_1f

    const/4 v11, 0x1

    goto :goto_10

    :cond_1f
    const/4 v11, 0x0

    :goto_10
    invoke-virtual {v2}, LMd0;->a()LRc2;

    move-result-object v0

    if-eqz v0, :cond_20

    const/high16 v0, 0x40000000    # 2.0f

    or-int/2addr v11, v0

    :cond_20
    move/from16 v25, v11

    invoke-virtual {v2}, LMd0;->a()LRc2;

    move-result-object v0

    if-eqz v0, :cond_21

    iget-object v0, v0, LRc2;->c:LXc2;

    move-object/from16 v28, v0

    goto :goto_11

    :cond_21
    const/16 v28, 0x0

    :goto_11
    iget v0, v1, LNd0;->A:I

    const/16 v27, 0x0

    move/from16 v26, v0

    move-object/from16 v22, v7

    move-wide/from16 v23, v13

    invoke-interface/range {v22 .. v28}, LYc2;->a(JIIILXc2;)V

    :cond_22
    invoke-virtual {v12}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_25

    invoke-virtual {v12}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LLd0;

    iget v3, v1, LNd0;->v:I

    iget v4, v0, LLd0;->c:I

    sub-int/2addr v3, v4

    iput v3, v1, LNd0;->v:I

    iget-wide v3, v0, LLd0;->a:J

    iget-boolean v5, v0, LLd0;->b:Z

    if-eqz v5, :cond_23

    add-long v3, v3, v23

    :cond_23
    if-eqz v15, :cond_24

    invoke-virtual {v15, v3, v4}, Landroidx/media3/common/util/TimestampAdjuster;->adjustSampleTimestamp(J)J

    move-result-wide v3

    :cond_24
    move-wide v6, v3

    iget-object v3, v1, LNd0;->F:[LYc2;

    array-length v4, v3

    const/4 v13, 0x0

    :goto_12
    if-ge v13, v4, :cond_22

    aget-object v5, v3, v13

    iget v9, v0, LLd0;->c:I

    iget v10, v1, LNd0;->v:I

    const/4 v11, 0x0

    const/4 v8, 0x1

    invoke-interface/range {v5 .. v11}, LYc2;->a(JIIILXc2;)V

    add-int/lit8 v13, v13, 0x1

    goto :goto_12

    :cond_25
    invoke-virtual {v2}, LMd0;->b()Z

    move-result v0

    if-nez v0, :cond_26

    const/4 v2, 0x0

    iput-object v2, v1, LNd0;->z:LMd0;

    :cond_26
    const/4 v6, 0x3

    iput v6, v1, LNd0;->p:I

    const/16 v29, 0x0

    return v29

    :cond_27
    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    move-result v2

    const/4 v5, 0x0

    const/4 v7, 0x0

    :goto_13
    if-ge v7, v2, :cond_29

    invoke-virtual {v6, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LMd0;

    iget-object v8, v8, LMd0;->b:LSc2;

    iget-boolean v9, v8, LSc2;->o:Z

    if-eqz v9, :cond_28

    iget-wide v8, v8, LSc2;->c:J

    cmp-long v10, v8, v3

    if-gez v10, :cond_28

    invoke-virtual {v6, v7}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LMd0;

    move-object v5, v3

    move-wide v3, v8

    :cond_28
    add-int/lit8 v7, v7, 0x1

    goto :goto_13

    :cond_29
    if-nez v5, :cond_2a

    const/4 v6, 0x3

    iput v6, v1, LNd0;->p:I

    goto/16 :goto_0

    :cond_2a
    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v6

    sub-long/2addr v3, v6

    long-to-int v2, v3

    if-ltz v2, :cond_2b

    invoke-interface {v0, v2}, Lp50;->i(I)V

    iget-object v2, v5, LMd0;->b:LSc2;

    iget-object v3, v2, LSc2;->n:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    const/4 v6, 0x0

    invoke-interface {v0, v4, v6, v5}, Lp50;->readFully([BII)V

    invoke-virtual {v3, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iput-boolean v6, v2, LSc2;->o:Z

    goto/16 :goto_0

    :cond_2b
    const-string v0, "Offset to encryption data was negative."

    const/4 v2, 0x0

    invoke-static {v0, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_2c
    move/from16 p2, v9

    iget-wide v6, v1, LNd0;->r:J

    long-to-int v2, v6

    iget v6, v1, LNd0;->s:I

    sub-int/2addr v2, v6

    iget-object v6, v1, LNd0;->t:Landroidx/media3/common/util/ParsableByteArray;

    if-eqz v6, :cond_3d

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    const/16 v8, 0x8

    invoke-interface {v0, v7, v8, v2}, Lp50;->readFully([BII)V

    new-instance v2, LVi;

    iget v7, v1, LNd0;->q:I

    invoke-direct {v2, v7, v6}, LVi;-><init>(ILandroidx/media3/common/util/ParsableByteArray;)V

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v8

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_2d

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LUi;

    iget-object v3, v3, LUi;->d:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_1c

    :cond_2d
    if-ne v7, v4, :cond_31

    const/16 v4, 0x8

    invoke-virtual {v6, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    invoke-static {v2}, LWi;->s(I)I

    move-result v2

    const/4 v4, 0x4

    invoke-virtual {v6, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v14

    if-nez v2, :cond_2e

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v2

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v4

    :goto_14
    add-long/2addr v4, v8

    move-wide v10, v2

    goto :goto_15

    :cond_2e
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v2

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v4

    goto :goto_14

    :goto_15
    const-wide/32 v12, 0xf4240

    invoke-static/range {v10 .. v15}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v2

    move/from16 v7, p2

    invoke-virtual {v6, v7}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedShort()I

    move-result v7

    new-array v8, v7, [I

    new-array v9, v7, [J

    new-array v12, v7, [J

    new-array v13, v7, [J

    move-wide/from16 v23, v2

    move-wide/from16 v21, v10

    const/4 v10, 0x0

    :goto_16
    if-ge v10, v7, :cond_30

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v11

    const/high16 v17, -0x80000000

    and-int v17, v11, v17

    if-nez v17, :cond_2f

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v25

    const v17, 0x7fffffff

    and-int v11, v11, v17

    aput v11, v8, v10

    aput-wide v4, v9, v10

    aput-wide v23, v13, v10

    add-long v21, v21, v25

    move-object v11, v12

    move-object/from16 v17, v13

    const-wide/32 v12, 0xf4240

    move-wide/from16 v23, v2

    move/from16 v29, v10

    move-object v2, v11

    move-object/from16 v3, v17

    move-wide/from16 v10, v21

    invoke-static/range {v10 .. v15}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v12

    aget-wide v21, v3, v29

    sub-long v21, v12, v21

    aput-wide v21, v2, v29

    move-wide/from16 v21, v4

    const/4 v4, 0x4

    invoke-virtual {v6, v4}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    aget v5, v8, v29

    int-to-long v4, v5

    add-long v4, v21, v4

    add-int/lit8 v17, v29, 0x1

    move-wide/from16 v21, v10

    move/from16 v10, v17

    move-wide/from16 v30, v12

    move-object v12, v2

    move-object v13, v3

    move-wide/from16 v2, v23

    move-wide/from16 v23, v30

    goto :goto_16

    :cond_2f
    const-string v0, "Unhandled indirect reference"

    const/4 v2, 0x0

    invoke-static {v0, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_30
    move-wide/from16 v23, v2

    move-object v2, v12

    move-object v3, v13

    invoke-static/range {v23 .. v24}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    new-instance v5, LAw;

    invoke-direct {v5, v8, v9, v2, v3}, LAw;-><init>([I[J[J[J)V

    invoke-static {v4, v5}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v2

    iget-object v3, v2, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Long;

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    iput-wide v3, v1, LNd0;->y:J

    iget-object v3, v1, LNd0;->E:Lr50;

    iget-object v2, v2, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v2, LVO1;

    invoke-interface {v3, v2}, Lr50;->h(LVO1;)V

    const/4 v5, 0x1

    iput-boolean v5, v1, LNd0;->H:Z

    goto/16 :goto_1c

    :cond_31
    if-ne v7, v3, :cond_3c

    iget-object v2, v1, LNd0;->F:[LYc2;

    array-length v2, v2

    if-nez v2, :cond_32

    goto/16 :goto_1c

    :cond_32
    const/16 v4, 0x8

    invoke-virtual {v6, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    invoke-static {v2}, LWi;->s(I)I

    move-result v2

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    if-eqz v2, :cond_34

    const/4 v5, 0x1

    if-eq v2, v5, :cond_33

    const-string v3, "Skipping unsupported emsg version: "

    invoke-static {v2, v3, v13}, LGD0;->q(ILjava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_1c

    :cond_33
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v25

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v21

    const-wide/32 v23, 0xf4240

    invoke-static/range {v21 .. v26}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v7

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v21

    const-wide/16 v23, 0x3e8

    invoke-static/range {v21 .. v26}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v9

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v13

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    move-wide/from16 v16, v3

    move-wide v3, v13

    move-wide v13, v9

    move-wide/from16 v9, v16

    goto :goto_18

    :cond_34
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readNullTerminatedString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v25

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v21

    const-wide/32 v23, 0xf4240

    invoke-static/range {v21 .. v26}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v7

    iget-wide v9, v1, LNd0;->y:J

    cmp-long v11, v9, v3

    if-eqz v11, :cond_35

    add-long/2addr v9, v7

    goto :goto_17

    :cond_35
    move-wide v9, v3

    :goto_17
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v21

    const-wide/16 v23, 0x3e8

    invoke-static/range {v21 .. v26}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v13

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v16

    move-wide/from16 v30, v16

    move-wide/from16 v16, v3

    move-wide/from16 v3, v30

    move-wide/from16 v30, v9

    move-wide v9, v7

    move-wide/from16 v7, v30

    :goto_18
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v11

    new-array v11, v11, [B

    move-object/from16 p2, v5

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v5

    const/4 v0, 0x0

    invoke-virtual {v6, v11, v0, v5}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    new-instance v0, Ly20;

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v5, v1, LNd0;->k:LQz0;

    iget-object v6, v5, LQz0;->b:Ljava/lang/Object;

    check-cast v6, Ljava/io/DataOutputStream;

    iget-object v5, v5, LQz0;->a:Ljava/lang/Object;

    check-cast v5, Ljava/io/ByteArrayOutputStream;

    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->reset()V

    :try_start_0
    invoke-virtual {v6, v2}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-virtual {v6, v2}, Ljava/io/DataOutputStream;->writeByte(I)V

    if-eqz p2, :cond_36

    move-object/from16 v2, p2

    goto :goto_19

    :cond_36
    const-string v18, ""

    move-object/from16 v2, v18

    :goto_19
    invoke-virtual {v6, v2}, Ljava/io/DataOutputStream;->writeBytes(Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-virtual {v6, v2}, Ljava/io/DataOutputStream;->writeByte(I)V

    invoke-virtual {v6, v13, v14}, Ljava/io/DataOutputStream;->writeLong(J)V

    invoke-virtual {v6, v3, v4}, Ljava/io/DataOutputStream;->writeLong(J)V

    invoke-virtual {v6, v11}, Ljava/io/OutputStream;->write([B)V

    invoke-virtual {v6}, Ljava/io/DataOutputStream;->flush()V

    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    invoke-direct {v0, v2}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v2

    iget-object v3, v1, LNd0;->F:[LYc2;

    array-length v4, v3

    const/4 v5, 0x0

    :goto_1a
    if-ge v5, v4, :cond_37

    aget-object v6, v3, v5

    const/4 v11, 0x0

    invoke-virtual {v0, v11}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-interface {v6, v0, v2, v11}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    add-int/lit8 v5, v5, 0x1

    goto :goto_1a

    :cond_37
    cmp-long v0, v7, v16

    if-nez v0, :cond_38

    new-instance v0, LLd0;

    const/4 v5, 0x1

    invoke-direct {v0, v9, v10, v5, v2}, LLd0;-><init>(JZI)V

    invoke-virtual {v12, v0}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    iget v0, v1, LNd0;->v:I

    add-int/2addr v0, v2

    iput v0, v1, LNd0;->v:I

    goto :goto_1c

    :cond_38
    invoke-virtual {v12}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_39

    new-instance v0, LLd0;

    const/4 v4, 0x0

    invoke-direct {v0, v7, v8, v4, v2}, LLd0;-><init>(JZI)V

    invoke-virtual {v12, v0}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    iget v0, v1, LNd0;->v:I

    add-int/2addr v0, v2

    iput v0, v1, LNd0;->v:I

    goto :goto_1c

    :cond_39
    const/4 v4, 0x0

    if-eqz v15, :cond_3a

    invoke-virtual {v15}, Landroidx/media3/common/util/TimestampAdjuster;->isInitialized()Z

    move-result v0

    if-nez v0, :cond_3a

    new-instance v0, LLd0;

    invoke-direct {v0, v7, v8, v4, v2}, LLd0;-><init>(JZI)V

    invoke-virtual {v12, v0}, Ljava/util/ArrayDeque;->addLast(Ljava/lang/Object;)V

    iget v0, v1, LNd0;->v:I

    add-int/2addr v0, v2

    iput v0, v1, LNd0;->v:I

    goto :goto_1c

    :cond_3a
    if-eqz v15, :cond_3b

    invoke-virtual {v15, v7, v8}, Landroidx/media3/common/util/TimestampAdjuster;->adjustSampleTimestamp(J)J

    move-result-wide v7

    :cond_3b
    move-wide/from16 v22, v7

    iget-object v0, v1, LNd0;->F:[LYc2;

    array-length v3, v0

    const/4 v10, 0x0

    :goto_1b
    if-ge v10, v3, :cond_3c

    aget-object v21, v0, v10

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v24, 0x1

    move/from16 v25, v2

    invoke-interface/range {v21 .. v27}, LYc2;->a(JIIILXc2;)V

    add-int/lit8 v10, v10, 0x1

    goto :goto_1b

    :catch_0
    move-exception v0

    new-instance v2, Ljava/lang/RuntimeException;

    invoke-direct {v2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v2

    :cond_3c
    :goto_1c
    move-object/from16 v0, p1

    goto :goto_1d

    :cond_3d
    invoke-interface {v0, v2}, Lp50;->i(I)V

    :goto_1d
    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, LNd0;->g(J)V

    goto/16 :goto_0

    :cond_3e
    iget v2, v1, LNd0;->s:I

    iget-object v7, v1, LNd0;->l:Landroidx/media3/common/util/ParsableByteArray;

    if-nez v2, :cond_40

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    const/16 v8, 0x8

    const/4 v9, 0x1

    const/4 v11, 0x0

    invoke-interface {v0, v2, v11, v8, v9}, Lp50;->c([BIIZ)Z

    move-result v2

    if-nez v2, :cond_3f

    const/4 v0, -0x1

    return v0

    :cond_3f
    iput v8, v1, LNd0;->s:I

    invoke-virtual {v7, v11}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v8

    iput-wide v8, v1, LNd0;->r:J

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    iput v2, v1, LNd0;->q:I

    :cond_40
    iget-wide v8, v1, LNd0;->r:J

    const-wide/16 v10, 0x1

    cmp-long v2, v8, v10

    if-nez v2, :cond_41

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    const/16 v8, 0x8

    invoke-interface {v0, v2, v8, v8}, Lp50;->readFully([BII)V

    iget v2, v1, LNd0;->s:I

    add-int/2addr v2, v8

    iput v2, v1, LNd0;->s:I

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v8

    iput-wide v8, v1, LNd0;->r:J

    goto :goto_1e

    :cond_41
    const-wide/16 v10, 0x0

    cmp-long v2, v8, v10

    if-nez v2, :cond_43

    invoke-interface {v0}, Lp50;->getLength()J

    move-result-wide v8

    const-wide/16 v10, -0x1

    cmp-long v2, v8, v10

    if-nez v2, :cond_42

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_42

    invoke-virtual {v5}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LUi;

    iget-wide v8, v2, LUi;->c:J

    :cond_42
    cmp-long v2, v8, v10

    if-eqz v2, :cond_43

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v10

    sub-long/2addr v8, v10

    iget v2, v1, LNd0;->s:I

    int-to-long v10, v2

    add-long/2addr v8, v10

    iput-wide v8, v1, LNd0;->r:J

    :cond_43
    :goto_1e
    iget-wide v8, v1, LNd0;->r:J

    iget v2, v1, LNd0;->s:I

    int-to-long v10, v2

    cmp-long v2, v8, v10

    if-ltz v2, :cond_50

    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v8

    iget v2, v1, LNd0;->s:I

    int-to-long v10, v2

    sub-long/2addr v8, v10

    iget v2, v1, LNd0;->q:I

    const v10, 0x6d646174

    const v11, 0x6d6f6f66

    if-eq v2, v11, :cond_44

    if-ne v2, v10, :cond_45

    :cond_44
    iget-boolean v2, v1, LNd0;->H:Z

    if-nez v2, :cond_45

    iget-object v2, v1, LNd0;->E:Lr50;

    new-instance v12, Lgl;

    iget-wide v13, v1, LNd0;->x:J

    invoke-direct {v12, v13, v14, v8, v9}, Lgl;-><init>(JJ)V

    invoke-interface {v2, v12}, Lr50;->h(LVO1;)V

    const/4 v2, 0x1

    iput-boolean v2, v1, LNd0;->H:Z

    :cond_45
    iget v2, v1, LNd0;->q:I

    if-ne v2, v11, :cond_46

    invoke-virtual {v6}, Landroid/util/SparseArray;->size()I

    move-result v2

    const/4 v12, 0x0

    :goto_1f
    if-ge v12, v2, :cond_46

    invoke-virtual {v6, v12}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, LMd0;

    iget-object v13, v13, LMd0;->b:LSc2;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iput-wide v8, v13, LSc2;->c:J

    iput-wide v8, v13, LSc2;->b:J

    add-int/lit8 v12, v12, 0x1

    goto :goto_1f

    :cond_46
    iget v2, v1, LNd0;->q:I

    if-ne v2, v10, :cond_47

    const/4 v6, 0x0

    iput-object v6, v1, LNd0;->z:LMd0;

    iget-wide v2, v1, LNd0;->r:J

    add-long/2addr v8, v2

    iput-wide v8, v1, LNd0;->u:J

    const/4 v7, 0x2

    iput v7, v1, LNd0;->p:I

    goto/16 :goto_0

    :cond_47
    const v6, 0x6d6f6f76

    if-eq v2, v6, :cond_4e

    const v6, 0x7472616b

    if-eq v2, v6, :cond_4e

    const v6, 0x6d646961

    if-eq v2, v6, :cond_4e

    const v6, 0x6d696e66

    if-eq v2, v6, :cond_4e

    const v6, 0x7374626c

    if-eq v2, v6, :cond_4e

    if-eq v2, v11, :cond_4e

    const v6, 0x74726166

    if-eq v2, v6, :cond_4e

    const v6, 0x6d766578

    if-eq v2, v6, :cond_4e

    const v6, 0x65647473

    if-ne v2, v6, :cond_48

    goto/16 :goto_21

    :cond_48
    const v5, 0x68646c72    # 4.3148E24f

    const-wide/32 v8, 0x7fffffff

    if-eq v2, v5, :cond_4b

    const v5, 0x6d646864

    if-eq v2, v5, :cond_4b

    const v5, 0x6d766864

    if-eq v2, v5, :cond_4b

    if-eq v2, v4, :cond_4b

    const v4, 0x73747364

    if-eq v2, v4, :cond_4b

    const v4, 0x73747473

    if-eq v2, v4, :cond_4b

    const v4, 0x63747473

    if-eq v2, v4, :cond_4b

    const v4, 0x73747363

    if-eq v2, v4, :cond_4b

    const v4, 0x7374737a

    if-eq v2, v4, :cond_4b

    const v4, 0x73747a32

    if-eq v2, v4, :cond_4b

    const v4, 0x7374636f

    if-eq v2, v4, :cond_4b

    const v4, 0x636f3634

    if-eq v2, v4, :cond_4b

    const v4, 0x73747373

    if-eq v2, v4, :cond_4b

    const v4, 0x74666474

    if-eq v2, v4, :cond_4b

    const v4, 0x74666864

    if-eq v2, v4, :cond_4b

    const v4, 0x746b6864

    if-eq v2, v4, :cond_4b

    const v4, 0x74726578

    if-eq v2, v4, :cond_4b

    const v4, 0x7472756e

    if-eq v2, v4, :cond_4b

    const v4, 0x70737368    # 3.013775E29f

    if-eq v2, v4, :cond_4b

    const v4, 0x7361697a

    if-eq v2, v4, :cond_4b

    const v4, 0x7361696f

    if-eq v2, v4, :cond_4b

    const v4, 0x73656e63

    if-eq v2, v4, :cond_4b

    const v4, 0x75756964

    if-eq v2, v4, :cond_4b

    const v4, 0x73626770

    if-eq v2, v4, :cond_4b

    const v4, 0x73677064

    if-eq v2, v4, :cond_4b

    const v4, 0x656c7374

    if-eq v2, v4, :cond_4b

    const v4, 0x6d656864

    if-eq v2, v4, :cond_4b

    if-ne v2, v3, :cond_49

    goto :goto_20

    :cond_49
    iget-wide v2, v1, LNd0;->r:J

    cmp-long v2, v2, v8

    if-gtz v2, :cond_4a

    const/4 v2, 0x0

    iput-object v2, v1, LNd0;->t:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v5, 0x1

    iput v5, v1, LNd0;->p:I

    goto/16 :goto_0

    :cond_4a
    const-string v0, "Skipping atom with length > 2147483647 (unsupported)."

    invoke-static {v0}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_4b
    :goto_20
    iget v2, v1, LNd0;->s:I

    const/16 v4, 0x8

    if-ne v2, v4, :cond_4d

    iget-wide v2, v1, LNd0;->r:J

    cmp-long v2, v2, v8

    if-gtz v2, :cond_4c

    new-instance v2, Landroidx/media3/common/util/ParsableByteArray;

    iget-wide v5, v1, LNd0;->r:J

    long-to-int v3, v5

    invoke-direct {v2, v3}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    invoke-virtual {v7}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    const/4 v6, 0x0

    invoke-static {v3, v6, v5, v6, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v2, v1, LNd0;->t:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v5, 0x1

    iput v5, v1, LNd0;->p:I

    goto/16 :goto_0

    :cond_4c
    const-string v0, "Leaf atom with length > 2147483647 (unsupported)."

    invoke-static {v0}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_4d
    const-string v0, "Leaf atom defines extended atom size (unsupported)."

    invoke-static {v0}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_4e
    :goto_21
    invoke-interface {v0}, Lp50;->getPosition()J

    move-result-wide v2

    iget-wide v6, v1, LNd0;->r:J

    add-long/2addr v2, v6

    const-wide/16 v6, 0x8

    sub-long/2addr v2, v6

    new-instance v4, LUi;

    iget v6, v1, LNd0;->q:I

    invoke-direct {v4, v6, v2, v3}, LUi;-><init>(IJ)V

    invoke-virtual {v5, v4}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    iget-wide v4, v1, LNd0;->r:J

    iget v6, v1, LNd0;->s:I

    int-to-long v6, v6

    cmp-long v4, v4, v6

    if-nez v4, :cond_4f

    invoke-virtual {v1, v2, v3}, LNd0;->g(J)V

    goto/16 :goto_0

    :cond_4f
    const/4 v4, 0x0

    iput v4, v1, LNd0;->p:I

    iput v4, v1, LNd0;->s:I

    goto/16 :goto_0

    :cond_50
    const-string v0, "Atom size less than header length (unsupported)."

    invoke-static {v0}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0
.end method

.method public final b(Lp50;)Z
    .locals 3

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-static {p1, v0, v1}, LIK1;->x0(Lp50;ZZ)LoX1;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-static {p1}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v2

    goto :goto_0

    :cond_0
    sget-object v2, Lns0;->b:Ljs0;

    sget-object v2, LgG1;->e:LgG1;

    :goto_0
    iput-object v2, p0, LNd0;->o:LgG1;

    if-nez p1, :cond_1

    return v0

    :cond_1
    return v1
.end method

.method public final c(JJ)V
    .locals 3

    iget-object p1, p0, LNd0;->d:Landroid/util/SparseArray;

    invoke-virtual {p1}, Landroid/util/SparseArray;->size()I

    move-result p2

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-ge v1, p2, :cond_0

    invoke-virtual {p1, v1}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMd0;

    invoke-virtual {v2}, LMd0;->d()V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    iget-object p1, p0, LNd0;->n:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    iput v0, p0, LNd0;->v:I

    iput-wide p3, p0, LNd0;->w:J

    iget-object p1, p0, LNd0;->m:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    iput v0, p0, LNd0;->p:I

    iput v0, p0, LNd0;->s:I

    return-void
.end method

.method public final g(J)V
    .locals 50

    move-object/from16 v0, p0

    :cond_0
    :goto_0
    iget-object v1, v0, LNd0;->m:Ljava/util/ArrayDeque;

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_57

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LUi;

    iget-wide v4, v2, LUi;->c:J

    cmp-long v2, v4, p1

    if-nez v2, :cond_57

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    move-result-object v2

    move-object v4, v2

    check-cast v4, LUi;

    iget v2, v4, LWi;->b:I

    iget-object v5, v4, LUi;->e:Ljava/util/ArrayList;

    iget-object v6, v4, LUi;->d:Ljava/util/ArrayList;

    const v7, 0x6d6f6f76

    const/4 v12, 0x1

    iget v8, v0, LNd0;->b:I

    const/16 v10, 0xc

    iget-object v15, v0, LNd0;->d:Landroid/util/SparseArray;

    if-ne v2, v7, :cond_b

    const-string v1, "Unexpected moov box."

    invoke-static {v12, v1}, Landroidx/media3/common/util/Assertions;->checkState(ZLjava/lang/Object;)V

    move v7, v8

    invoke-static {v6}, LNd0;->d(Ljava/util/List;)Landroidx/media3/common/DrmInitData;

    move-result-object v8

    const v1, 0x6d766578

    invoke-virtual {v4, v1}, LUi;->t(I)LUi;

    move-result-object v1

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUi;

    new-instance v2, Landroid/util/SparseArray;

    invoke-direct {v2}, Landroid/util/SparseArray;-><init>()V

    iget-object v5, v1, LUi;->d:Ljava/util/ArrayList;

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v5

    const/4 v6, 0x0

    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    :goto_1
    if-ge v6, v5, :cond_4

    iget-object v11, v1, LUi;->d:Ljava/util/ArrayList;

    invoke-virtual {v11, v6}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LVi;

    iget v3, v11, LWi;->b:I

    iget-object v11, v11, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    move/from16 v17, v12

    const v12, 0x74726578

    if-ne v3, v12, :cond_1

    invoke-virtual {v11, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v12

    add-int/lit8 v12, v12, -0x1

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v10

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v9

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v11

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    move-object/from16 v18, v1

    new-instance v1, LzP;

    invoke-direct {v1, v12, v10, v9, v11}, LzP;-><init>(IIII)V

    invoke-static {v3, v1}, Landroid/util/Pair;->create(Ljava/lang/Object;Ljava/lang/Object;)Landroid/util/Pair;

    move-result-object v1

    iget-object v3, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    check-cast v1, LzP;

    invoke-virtual {v2, v3, v1}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_3

    :cond_1
    move-object/from16 v18, v1

    const v1, 0x6d656864

    if-ne v3, v1, :cond_3

    const/16 v1, 0x8

    invoke-virtual {v11, v1}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v1

    invoke-static {v1}, LWi;->s(I)I

    move-result v1

    if-nez v1, :cond_2

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v9

    goto :goto_2

    :cond_2
    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v9

    :goto_2
    move-wide v13, v9

    :cond_3
    :goto_3
    add-int/lit8 v6, v6, 0x1

    move/from16 v12, v17

    move-object/from16 v1, v18

    const/16 v10, 0xc

    goto :goto_1

    :cond_4
    move/from16 v17, v12

    new-instance v5, Lxf0;

    invoke-direct {v5}, Lxf0;-><init>()V

    and-int/lit8 v1, v7, 0x10

    if-eqz v1, :cond_5

    move/from16 v9, v17

    goto :goto_4

    :cond_5
    const/4 v9, 0x0

    :goto_4
    new-instance v11, LU30;

    const/4 v1, 0x2

    invoke-direct {v11, v0, v1}, LU30;-><init>(Ljava/lang/Object;I)V

    const/4 v10, 0x0

    move-wide v6, v13

    invoke-static/range {v4 .. v11}, Lcj;->f(LUi;Lxf0;JLandroidx/media3/common/DrmInitData;ZZLDe0;)Ljava/util/ArrayList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v3

    invoke-virtual {v15}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-nez v4, :cond_8

    const/4 v4, 0x0

    :goto_5
    if-ge v4, v3, :cond_7

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lad2;

    iget-object v6, v5, Lad2;->a:LPc2;

    new-instance v7, LMd0;

    iget-object v8, v0, LNd0;->E:Lr50;

    iget v9, v6, LPc2;->b:I

    iget v10, v6, LPc2;->a:I

    invoke-interface {v8, v4, v9}, Lr50;->n(II)LYc2;

    move-result-object v8

    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    move-result v9

    move/from16 v11, v17

    if-ne v9, v11, :cond_6

    const/4 v9, 0x0

    invoke-virtual {v2, v9}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LzP;

    goto :goto_6

    :cond_6
    invoke-virtual {v2, v10}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LzP;

    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    move-object v11, v9

    check-cast v11, LzP;

    :goto_6
    invoke-direct {v7, v8, v5, v11}, LMd0;-><init>(LYc2;Lad2;LzP;)V

    invoke-virtual {v15, v10, v7}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    iget-wide v7, v0, LNd0;->x:J

    iget-wide v5, v6, LPc2;->e:J

    invoke-static {v7, v8, v5, v6}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v5

    iput-wide v5, v0, LNd0;->x:J

    add-int/lit8 v4, v4, 0x1

    const/16 v17, 0x1

    goto :goto_5

    :cond_7
    iget-object v1, v0, LNd0;->E:Lr50;

    invoke-interface {v1}, Lr50;->k()V

    goto/16 :goto_0

    :cond_8
    invoke-virtual {v15}, Landroid/util/SparseArray;->size()I

    move-result v4

    if-ne v4, v3, :cond_9

    const/4 v4, 0x1

    goto :goto_7

    :cond_9
    const/4 v4, 0x0

    :goto_7
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    const/4 v4, 0x0

    :goto_8
    if-ge v4, v3, :cond_0

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lad2;

    iget-object v6, v5, Lad2;->a:LPc2;

    iget v7, v6, LPc2;->a:I

    invoke-virtual {v15, v7}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LMd0;

    iget v6, v6, LPc2;->a:I

    invoke-virtual {v2}, Landroid/util/SparseArray;->size()I

    move-result v8

    const/4 v11, 0x1

    if-ne v8, v11, :cond_a

    const/4 v9, 0x0

    invoke-virtual {v2, v9}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LzP;

    goto :goto_9

    :cond_a
    invoke-virtual {v2, v6}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LzP;

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LzP;

    :goto_9
    iput-object v5, v7, LMd0;->d:Lad2;

    iput-object v6, v7, LMd0;->e:LzP;

    iget-object v6, v7, LMd0;->a:LYc2;

    iget-object v5, v5, Lad2;->a:LPc2;

    iget-object v5, v5, LPc2;->f:Landroidx/media3/common/Format;

    invoke-interface {v6, v5}, LYc2;->c(Landroidx/media3/common/Format;)V

    invoke-virtual {v7}, LMd0;->d()V

    add-int/lit8 v4, v4, 0x1

    goto :goto_8

    :cond_b
    move v7, v8

    const v3, 0x6d6f6f66

    if-ne v2, v3, :cond_56

    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v9, 0x0

    :goto_a
    if-ge v9, v1, :cond_50

    invoke-virtual {v5, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LUi;

    iget v4, v3, LWi;->b:I

    const v8, 0x74726166

    if-ne v4, v8, :cond_4f

    const v4, 0x74666864

    invoke-virtual {v3, v4}, LUi;->u(I)LVi;

    move-result-object v4

    iget-object v8, v3, LUi;->d:Ljava/util/ArrayList;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LVi;

    iget-object v4, v4, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v10, 0x8

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v10

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v11

    invoke-virtual {v15, v11}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LMd0;

    if-nez v11, :cond_c

    move/from16 v21, v1

    const/4 v11, 0x0

    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_10

    :cond_c
    iget-object v12, v11, LMd0;->b:LSc2;

    and-int/lit8 v18, v10, 0x1

    if-eqz v18, :cond_d

    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v13

    iput-wide v13, v12, LSc2;->b:J

    iput-wide v13, v12, LSc2;->c:J

    goto :goto_b

    :cond_d
    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    :goto_b
    iget-object v13, v11, LMd0;->e:LzP;

    and-int/lit8 v14, v10, 0x2

    if-eqz v14, :cond_e

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v14

    const/16 v17, 0x1

    add-int/lit8 v14, v14, -0x1

    goto :goto_c

    :cond_e
    iget v14, v13, LzP;->a:I

    :goto_c
    and-int/lit8 v20, v10, 0x8

    if-eqz v20, :cond_f

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v20

    move/from16 v2, v20

    goto :goto_d

    :cond_f
    iget v2, v13, LzP;->b:I

    :goto_d
    and-int/lit8 v21, v10, 0x10

    if-eqz v21, :cond_10

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v21

    move/from16 v49, v21

    move/from16 v21, v1

    move/from16 v1, v49

    goto :goto_e

    :cond_10
    move/from16 v21, v1

    iget v1, v13, LzP;->c:I

    :goto_e
    and-int/lit8 v10, v10, 0x20

    if-eqz v10, :cond_11

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v4

    goto :goto_f

    :cond_11
    iget v4, v13, LzP;->d:I

    :goto_f
    new-instance v10, LzP;

    invoke-direct {v10, v14, v2, v1, v4}, LzP;-><init>(IIII)V

    iput-object v10, v12, LSc2;->a:LzP;

    :goto_10
    if-nez v11, :cond_13

    move-object/from16 v29, v5

    move-object/from16 v30, v6

    move/from16 v45, v9

    const/4 v11, 0x1

    const/16 v13, 0xc

    :cond_12
    const/16 v10, 0x8

    goto/16 :goto_37

    :cond_13
    iget-object v1, v11, LMd0;->b:LSc2;

    iget-wide v12, v1, LSc2;->p:J

    iget-boolean v2, v1, LSc2;->q:Z

    invoke-virtual {v11}, LMd0;->d()V

    const/4 v4, 0x1

    iput-boolean v4, v11, LMd0;->l:Z

    const v10, 0x74666474

    invoke-virtual {v3, v10}, LUi;->u(I)LVi;

    move-result-object v10

    if-eqz v10, :cond_15

    and-int/lit8 v14, v7, 0x2

    if-nez v14, :cond_15

    iget-object v2, v10, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v10, 0x8

    invoke-virtual {v2, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v10

    invoke-static {v10}, LWi;->s(I)I

    move-result v10

    if-ne v10, v4, :cond_14

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v12

    goto :goto_11

    :cond_14
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v12

    :goto_11
    iput-wide v12, v1, LSc2;->p:J

    iput-boolean v4, v1, LSc2;->q:Z

    goto :goto_12

    :cond_15
    iput-wide v12, v1, LSc2;->p:J

    iput-boolean v2, v1, LSc2;->q:Z

    :goto_12
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v4, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    :goto_13
    const v13, 0x7472756e

    if-ge v4, v2, :cond_17

    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, LVi;

    move/from16 v22, v4

    iget v4, v14, LWi;->b:I

    if-ne v4, v13, :cond_16

    iget-object v4, v14, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v13, 0xc

    invoke-virtual {v4, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v4

    if-lez v4, :cond_16

    add-int/2addr v12, v4

    add-int/lit8 v10, v10, 0x1

    :cond_16
    add-int/lit8 v4, v22, 0x1

    goto :goto_13

    :cond_17
    const/4 v4, 0x0

    iput v4, v11, LMd0;->h:I

    iput v4, v11, LMd0;->g:I

    iput v4, v11, LMd0;->f:I

    iput v10, v1, LSc2;->d:I

    iput v12, v1, LSc2;->e:I

    iget-object v4, v1, LSc2;->g:[I

    array-length v4, v4

    if-ge v4, v10, :cond_18

    new-array v4, v10, [J

    iput-object v4, v1, LSc2;->f:[J

    new-array v4, v10, [I

    iput-object v4, v1, LSc2;->g:[I

    :cond_18
    iget-object v4, v1, LSc2;->h:[I

    array-length v4, v4

    if-ge v4, v12, :cond_19

    mul-int/lit8 v12, v12, 0x7d

    div-int/lit8 v12, v12, 0x64

    new-array v4, v12, [I

    iput-object v4, v1, LSc2;->h:[I

    new-array v4, v12, [J

    iput-object v4, v1, LSc2;->i:[J

    new-array v4, v12, [Z

    iput-object v4, v1, LSc2;->j:[Z

    new-array v4, v12, [Z

    iput-object v4, v1, LSc2;->l:[Z

    :cond_19
    const/4 v4, 0x0

    const/4 v10, 0x0

    const/4 v12, 0x0

    :goto_14
    const-wide/16 v22, 0x0

    const/16 v24, 0x10

    if-ge v4, v2, :cond_31

    invoke-virtual {v8, v4}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v25

    move-object/from16 v14, v25

    check-cast v14, LVi;

    move/from16 v25, v2

    iget v2, v14, LWi;->b:I

    if-ne v2, v13, :cond_30

    add-int/lit8 v2, v10, 0x1

    iget-object v14, v14, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v13, 0x8

    invoke-virtual {v14, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v13

    move/from16 v27, v2

    iget-object v2, v11, LMd0;->d:Lad2;

    iget-object v2, v2, Lad2;->a:LPc2;

    move/from16 v28, v4

    iget-object v4, v1, LSc2;->a:LzP;

    invoke-static {v4}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LzP;

    move-object/from16 v29, v5

    iget-object v5, v1, LSc2;->g:[I

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v30

    aput v30, v5, v10

    iget-object v5, v1, LSc2;->f:[J

    move-object/from16 v31, v5

    move-object/from16 v30, v6

    iget-wide v5, v1, LSc2;->b:J

    aput-wide v5, v31, v10

    and-int/lit8 v32, v13, 0x1

    if-eqz v32, :cond_1a

    move-wide/from16 v32, v5

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    int-to-long v5, v5

    add-long v5, v32, v5

    aput-wide v5, v31, v10

    :cond_1a
    and-int/lit8 v5, v13, 0x4

    if-eqz v5, :cond_1b

    const/4 v5, 0x1

    goto :goto_15

    :cond_1b
    const/4 v5, 0x0

    :goto_15
    iget v6, v4, LzP;->d:I

    if-eqz v5, :cond_1c

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    :cond_1c
    move/from16 v31, v5

    and-int/lit16 v5, v13, 0x100

    if-eqz v5, :cond_1d

    const/4 v5, 0x1

    goto :goto_16

    :cond_1d
    const/4 v5, 0x0

    :goto_16
    move/from16 v32, v5

    and-int/lit16 v5, v13, 0x200

    if-eqz v5, :cond_1e

    const/4 v5, 0x1

    goto :goto_17

    :cond_1e
    const/4 v5, 0x0

    :goto_17
    move/from16 v33, v5

    and-int/lit16 v5, v13, 0x400

    if-eqz v5, :cond_1f

    const/4 v5, 0x1

    goto :goto_18

    :cond_1f
    const/4 v5, 0x0

    :goto_18
    and-int/lit16 v13, v13, 0x800

    if-eqz v13, :cond_20

    const/4 v13, 0x1

    :goto_19
    move/from16 v34, v5

    goto :goto_1a

    :cond_20
    const/4 v13, 0x0

    goto :goto_19

    :goto_1a
    iget-object v5, v2, LPc2;->h:[J

    move/from16 v35, v6

    iget-object v6, v2, LPc2;->i:[J

    if-eqz v5, :cond_23

    move-object/from16 v36, v6

    array-length v6, v5

    move-object/from16 v37, v5

    const/4 v5, 0x1

    if-ne v6, v5, :cond_23

    if-nez v36, :cond_21

    goto :goto_1c

    :cond_21
    const/16 v16, 0x0

    aget-wide v5, v37, v16

    cmp-long v37, v5, v22

    if-nez v37, :cond_22

    goto :goto_1b

    :cond_22
    aget-wide v37, v36, v16

    add-long v39, v5, v37

    const-wide/32 v41, 0xf4240

    iget-wide v5, v2, LPc2;->d:J

    move-wide/from16 v43, v5

    invoke-static/range {v39 .. v44}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v5

    move-wide/from16 v37, v5

    iget-wide v5, v2, LPc2;->e:J

    cmp-long v5, v37, v5

    if-ltz v5, :cond_23

    :goto_1b
    invoke-static/range {v36 .. v36}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, [J

    aget-wide v22, v5, v16

    :cond_23
    :goto_1c
    iget-object v5, v1, LSc2;->h:[I

    iget-object v6, v1, LSc2;->i:[J

    move-object/from16 v36, v5

    iget-object v5, v1, LSc2;->j:[Z

    move-object/from16 v37, v5

    iget v5, v2, LPc2;->b:I

    move-object/from16 v38, v6

    const/4 v6, 0x2

    if-ne v5, v6, :cond_24

    and-int/lit8 v5, v7, 0x1

    if-eqz v5, :cond_24

    const/4 v5, 0x1

    goto :goto_1d

    :cond_24
    const/4 v5, 0x0

    :goto_1d
    iget-object v6, v1, LSc2;->g:[I

    aget v6, v6, v10

    add-int/2addr v6, v12

    move/from16 v45, v9

    iget-wide v9, v2, LPc2;->c:J

    move-wide/from16 v43, v9

    iget-wide v9, v1, LSc2;->p:J

    :goto_1e
    if-ge v12, v6, :cond_2f

    if-eqz v32, :cond_25

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    :goto_1f
    move/from16 v26, v5

    goto :goto_20

    :cond_25
    iget v2, v4, LzP;->b:I

    goto :goto_1f

    :goto_20
    const-string v5, "Unexpected negative value: "

    if-ltz v2, :cond_2e

    if-eqz v33, :cond_26

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v39

    move/from16 v46, v6

    move/from16 v6, v39

    goto :goto_21

    :cond_26
    move/from16 v46, v6

    iget v6, v4, LzP;->c:I

    :goto_21
    if-ltz v6, :cond_2d

    if-eqz v34, :cond_27

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    goto :goto_22

    :cond_27
    if-nez v12, :cond_28

    if-eqz v31, :cond_28

    move/from16 v5, v35

    goto :goto_22

    :cond_28
    iget v5, v4, LzP;->d:I

    :goto_22
    if-eqz v13, :cond_29

    invoke-virtual {v14}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v39

    move-object/from16 v47, v4

    move/from16 v4, v39

    :goto_23
    move/from16 v48, v5

    goto :goto_24

    :cond_29
    move-object/from16 v47, v4

    const/4 v4, 0x0

    goto :goto_23

    :goto_24
    int-to-long v4, v4

    add-long/2addr v4, v9

    sub-long v39, v4, v22

    const-wide/32 v41, 0xf4240

    invoke-static/range {v39 .. v44}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide v4

    aput-wide v4, v38, v12

    move-wide/from16 v39, v4

    iget-boolean v4, v1, LSc2;->q:Z

    if-nez v4, :cond_2a

    iget-object v4, v11, LMd0;->d:Lad2;

    iget-wide v4, v4, Lad2;->h:J

    add-long v4, v39, v4

    aput-wide v4, v38, v12

    :cond_2a
    aput v6, v36, v12

    shr-int/lit8 v4, v48, 0x10

    const/16 v17, 0x1

    and-int/lit8 v4, v4, 0x1

    if-nez v4, :cond_2c

    if-eqz v26, :cond_2b

    if-nez v12, :cond_2c

    :cond_2b
    const/4 v4, 0x1

    goto :goto_25

    :cond_2c
    const/4 v4, 0x0

    :goto_25
    aput-boolean v4, v37, v12

    int-to-long v4, v2

    add-long/2addr v9, v4

    add-int/lit8 v12, v12, 0x1

    move/from16 v5, v26

    move/from16 v6, v46

    move-object/from16 v4, v47

    goto :goto_1e

    :cond_2d
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_2e
    const/4 v3, 0x0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_2f
    move/from16 v46, v6

    iput-wide v9, v1, LSc2;->p:J

    move/from16 v10, v27

    move/from16 v12, v46

    goto :goto_26

    :cond_30
    move/from16 v28, v4

    move-object/from16 v29, v5

    move-object/from16 v30, v6

    move/from16 v45, v9

    :goto_26
    add-int/lit8 v4, v28, 0x1

    move/from16 v2, v25

    move-object/from16 v5, v29

    move-object/from16 v6, v30

    move/from16 v9, v45

    const v13, 0x7472756e

    goto/16 :goto_14

    :cond_31
    move-object/from16 v29, v5

    move-object/from16 v30, v6

    move/from16 v45, v9

    iget-object v2, v11, LMd0;->d:Lad2;

    iget-object v2, v2, Lad2;->a:LPc2;

    iget-object v4, v1, LSc2;->a:LzP;

    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LzP;

    iget v4, v4, LzP;->a:I

    iget-object v2, v2, LPc2;->k:[LRc2;

    aget-object v2, v2, v4

    const v4, 0x7361697a

    invoke-virtual {v3, v4}, LUi;->u(I)LVi;

    move-result-object v4

    if-eqz v4, :cond_38

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRc2;

    iget-object v4, v4, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    iget v5, v5, LRc2;->d:I

    const/16 v10, 0x8

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    const/4 v11, 0x1

    and-int/2addr v6, v11

    if-ne v6, v11, :cond_32

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_32
    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v6

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v9

    iget v10, v1, LSc2;->e:I

    if-gt v9, v10, :cond_37

    if-nez v6, :cond_35

    iget-object v6, v1, LSc2;->l:[Z

    const/4 v10, 0x0

    const/4 v11, 0x0

    :goto_27
    if-ge v10, v9, :cond_34

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v12

    add-int/2addr v11, v12

    if-le v12, v5, :cond_33

    const/4 v12, 0x1

    goto :goto_28

    :cond_33
    const/4 v12, 0x0

    :goto_28
    aput-boolean v12, v6, v10

    add-int/lit8 v10, v10, 0x1

    goto :goto_27

    :cond_34
    const/4 v6, 0x0

    goto :goto_2a

    :cond_35
    if-le v6, v5, :cond_36

    const/4 v4, 0x1

    goto :goto_29

    :cond_36
    const/4 v4, 0x0

    :goto_29
    mul-int v11, v6, v9

    iget-object v5, v1, LSc2;->l:[Z

    const/4 v6, 0x0

    invoke-static {v5, v6, v9, v4}, Ljava/util/Arrays;->fill([ZIIZ)V

    :goto_2a
    iget-object v4, v1, LSc2;->l:[Z

    iget v5, v1, LSc2;->e:I

    invoke-static {v4, v9, v5, v6}, Ljava/util/Arrays;->fill([ZIIZ)V

    if-lez v11, :cond_38

    iget-object v4, v1, LSc2;->n:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v4, v11}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    const/4 v11, 0x1

    iput-boolean v11, v1, LSc2;->k:Z

    iput-boolean v11, v1, LSc2;->o:Z

    goto :goto_2b

    :cond_37
    const-string v2, "Saiz sample count "

    const-string v3, " is greater than fragment sample count"

    invoke-static {v9, v2, v3}, LMm1;->u(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget v1, v1, LSc2;->e:I

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x0

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_38
    :goto_2b
    const v4, 0x7361696f

    invoke-virtual {v3, v4}, LUi;->u(I)LVi;

    move-result-object v4

    if-eqz v4, :cond_3b

    iget-object v4, v4, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v10, 0x8

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    and-int/lit8 v6, v5, 0x1

    const/4 v11, 0x1

    if-ne v6, v11, :cond_39

    invoke-virtual {v4, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_39
    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v6

    if-ne v6, v11, :cond_3c

    invoke-static {v5}, LWi;->s(I)I

    move-result v5

    iget-wide v9, v1, LSc2;->c:J

    if-nez v5, :cond_3a

    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v4

    goto :goto_2c

    :cond_3a
    invoke-virtual {v4}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedLongToLong()J

    move-result-wide v4

    :goto_2c
    add-long/2addr v9, v4

    iput-wide v9, v1, LSc2;->c:J

    :cond_3b
    const/4 v4, 0x0

    goto :goto_2d

    :cond_3c
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unexpected saio entry count: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v4, 0x0

    invoke-static {v1, v4}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :goto_2d
    const v5, 0x73656e63

    invoke-virtual {v3, v5}, LUi;->u(I)LVi;

    move-result-object v3

    if-eqz v3, :cond_3d

    iget-object v3, v3, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v9, 0x0

    invoke-static {v3, v9, v1}, LNd0;->f(Landroidx/media3/common/util/ParsableByteArray;ILSc2;)V

    :cond_3d
    if-eqz v2, :cond_3e

    iget-object v3, v2, LRc2;->b:Ljava/lang/String;

    move-object/from16 v33, v3

    goto :goto_2e

    :cond_3e
    move-object/from16 v33, v4

    :goto_2e
    move-object v2, v4

    move-object v3, v2

    const/4 v5, 0x0

    :goto_2f
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v6

    if-ge v5, v6, :cond_41

    invoke-virtual {v8, v5}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LVi;

    iget-object v9, v6, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    iget v6, v6, LWi;->b:I

    const v10, 0x73626770

    const v11, 0x73656967

    if-ne v6, v10, :cond_3f

    const/16 v13, 0xc

    invoke-virtual {v9, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v9}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    if-ne v6, v11, :cond_40

    move-object v3, v9

    goto :goto_30

    :cond_3f
    const/16 v13, 0xc

    const v10, 0x73677064

    if-ne v6, v10, :cond_40

    invoke-virtual {v9, v13}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v9}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v6

    if-ne v6, v11, :cond_40

    move-object v2, v9

    :cond_40
    :goto_30
    add-int/lit8 v5, v5, 0x1

    goto :goto_2f

    :cond_41
    const/16 v13, 0xc

    if-eqz v3, :cond_42

    if-nez v2, :cond_43

    :cond_42
    :goto_31
    const/4 v11, 0x1

    goto/16 :goto_34

    :cond_43
    const/16 v10, 0x8

    invoke-virtual {v3, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    invoke-static {v5}, LWi;->s(I)I

    move-result v5

    const/4 v6, 0x4

    invoke-virtual {v3, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    const/4 v11, 0x1

    if-ne v5, v11, :cond_44

    invoke-virtual {v3, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_44
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    if-ne v3, v11, :cond_4c

    invoke-virtual {v2, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v3

    invoke-static {v3}, LWi;->s(I)I

    move-result v3

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    if-ne v3, v11, :cond_46

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v9

    cmp-long v3, v9, v22

    if-eqz v3, :cond_45

    goto :goto_32

    :cond_45
    const-string v1, "Variable length description in sgpd found (unsupported)"

    invoke-static {v1}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_46
    const/4 v5, 0x2

    if-lt v3, v5, :cond_47

    invoke-virtual {v2, v6}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    :cond_47
    :goto_32
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v9

    const-wide/16 v11, 0x1

    cmp-long v3, v9, v11

    if-nez v3, :cond_4b

    const/4 v11, 0x1

    invoke-virtual {v2, v11}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    and-int/lit16 v5, v3, 0xf0

    shr-int/lit8 v36, v5, 0x4

    and-int/lit8 v37, v3, 0xf

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    if-ne v3, v11, :cond_48

    const/16 v32, 0x1

    goto :goto_33

    :cond_48
    const/16 v32, 0x0

    :goto_33
    if-nez v32, :cond_49

    goto :goto_31

    :cond_49
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v34

    move/from16 v3, v24

    new-array v5, v3, [B

    const/4 v9, 0x0

    invoke-virtual {v2, v5, v9, v3}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    if-nez v34, :cond_4a

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v3

    new-array v4, v3, [B

    invoke-virtual {v2, v4, v9, v3}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    :cond_4a
    move-object/from16 v38, v4

    const/4 v11, 0x1

    iput-boolean v11, v1, LSc2;->k:Z

    new-instance v31, LRc2;

    move-object/from16 v35, v5

    invoke-direct/range {v31 .. v38}, LRc2;-><init>(ZLjava/lang/String;I[BII[B)V

    move-object/from16 v2, v31

    iput-object v2, v1, LSc2;->m:LRc2;

    goto :goto_34

    :cond_4b
    const-string v1, "Entry count in sgpd != 1 (unsupported)."

    invoke-static {v1}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_4c
    const-string v1, "Entry count in sbgp != 1 (unsupported)."

    invoke-static {v1}, Landroidx/media3/common/ParserException;->createForUnsupportedContainerFeature(Ljava/lang/String;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :goto_34
    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v9, 0x0

    :goto_35
    if-ge v9, v2, :cond_12

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LVi;

    iget v4, v3, LWi;->b:I

    const v5, 0x75756964

    if-ne v4, v5, :cond_4e

    iget-object v3, v3, LVi;->c:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v10, 0x8

    invoke-virtual {v3, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v4, v0, LNd0;->h:[B

    const/16 v5, 0x10

    const/4 v6, 0x0

    invoke-virtual {v3, v4, v6, v5}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    sget-object v6, LNd0;->I:[B

    invoke-static {v4, v6}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v4

    if-nez v4, :cond_4d

    goto :goto_36

    :cond_4d
    invoke-static {v3, v5, v1}, LNd0;->f(Landroidx/media3/common/util/ParsableByteArray;ILSc2;)V

    goto :goto_36

    :cond_4e
    const/16 v5, 0x10

    const/16 v10, 0x8

    :goto_36
    add-int/lit8 v9, v9, 0x1

    goto :goto_35

    :cond_4f
    move/from16 v21, v1

    move-object/from16 v29, v5

    move-object/from16 v30, v6

    move/from16 v45, v9

    const/16 v10, 0x8

    const/4 v11, 0x1

    const/16 v13, 0xc

    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    :goto_37
    add-int/lit8 v9, v45, 0x1

    move/from16 v1, v21

    move-object/from16 v5, v29

    move-object/from16 v6, v30

    goto/16 :goto_a

    :cond_50
    move-object/from16 v30, v6

    const/4 v4, 0x0

    const-wide v18, -0x7fffffffffffffffL    # -4.9E-324

    invoke-static/range {v30 .. v30}, LNd0;->d(Ljava/util/List;)Landroidx/media3/common/DrmInitData;

    move-result-object v1

    if-eqz v1, :cond_52

    invoke-virtual {v15}, Landroid/util/SparseArray;->size()I

    move-result v2

    const/4 v9, 0x0

    :goto_38
    if-ge v9, v2, :cond_52

    invoke-virtual {v15, v9}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LMd0;

    iget-object v5, v3, LMd0;->d:Lad2;

    iget-object v5, v5, Lad2;->a:LPc2;

    iget-object v6, v3, LMd0;->b:LSc2;

    iget-object v6, v6, LSc2;->a:LzP;

    invoke-static {v6}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LzP;

    iget v6, v6, LzP;->a:I

    iget-object v5, v5, LPc2;->k:[LRc2;

    aget-object v5, v5, v6

    if-eqz v5, :cond_51

    iget-object v5, v5, LRc2;->b:Ljava/lang/String;

    goto :goto_39

    :cond_51
    move-object v5, v4

    :goto_39
    invoke-virtual {v1, v5}, Landroidx/media3/common/DrmInitData;->copyWithSchemeType(Ljava/lang/String;)Landroidx/media3/common/DrmInitData;

    move-result-object v5

    iget-object v6, v3, LMd0;->d:Lad2;

    iget-object v6, v6, Lad2;->a:LPc2;

    iget-object v6, v6, LPc2;->f:Landroidx/media3/common/Format;

    invoke-virtual {v6}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v6

    invoke-virtual {v6, v5}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v5

    iget-object v3, v3, LMd0;->a:LYc2;

    invoke-interface {v3, v5}, LYc2;->c(Landroidx/media3/common/Format;)V

    add-int/lit8 v9, v9, 0x1

    goto :goto_38

    :cond_52
    iget-wide v1, v0, LNd0;->w:J

    cmp-long v1, v1, v18

    if-eqz v1, :cond_0

    invoke-virtual {v15}, Landroid/util/SparseArray;->size()I

    move-result v1

    const/4 v3, 0x0

    :goto_3a
    if-ge v3, v1, :cond_55

    invoke-virtual {v15, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LMd0;

    iget-wide v4, v0, LNd0;->w:J

    iget v6, v2, LMd0;->f:I

    :goto_3b
    iget-object v7, v2, LMd0;->b:LSc2;

    iget v8, v7, LSc2;->e:I

    if-ge v6, v8, :cond_54

    iget-object v8, v7, LSc2;->i:[J

    aget-wide v9, v8, v6

    cmp-long v8, v9, v4

    if-gtz v8, :cond_54

    iget-object v7, v7, LSc2;->j:[Z

    aget-boolean v7, v7, v6

    if-eqz v7, :cond_53

    iput v6, v2, LMd0;->i:I

    :cond_53
    add-int/lit8 v6, v6, 0x1

    goto :goto_3b

    :cond_54
    add-int/lit8 v3, v3, 0x1

    goto :goto_3a

    :cond_55
    move-wide/from16 v2, v18

    iput-wide v2, v0, LNd0;->w:J

    goto/16 :goto_0

    :cond_56
    invoke-virtual {v1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_0

    invoke-virtual {v1}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUi;

    iget-object v1, v1, LUi;->e:Ljava/util/ArrayList;

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto/16 :goto_0

    :cond_57
    const/4 v9, 0x0

    iput v9, v0, LNd0;->p:I

    iput v9, v0, LNd0;->s:I

    return-void
.end method

.method public final i()Ljava/util/List;
    .locals 1

    iget-object v0, p0, LNd0;->o:LgG1;

    return-object v0
.end method

.method public final l(Lr50;)V
    .locals 6

    iget v0, p0, LNd0;->b:I

    and-int/lit8 v1, v0, 0x20

    if-nez v1, :cond_0

    new-instance v1, LZ22;

    iget-object v2, p0, LNd0;->a:LRP;

    invoke-direct {v1, p1, v2}, LZ22;-><init>(Lr50;LRP;)V

    move-object p1, v1

    :cond_0
    iput-object p1, p0, LNd0;->E:Lr50;

    const/4 v1, 0x0

    iput v1, p0, LNd0;->p:I

    iput v1, p0, LNd0;->s:I

    const/4 v2, 0x2

    new-array v2, v2, [LYc2;

    iput-object v2, p0, LNd0;->F:[LYc2;

    and-int/lit8 v0, v0, 0x4

    const/16 v3, 0x64

    if-eqz v0, :cond_1

    const/4 v0, 0x5

    invoke-interface {p1, v3, v0}, Lr50;->n(II)LYc2;

    move-result-object p1

    aput-object p1, v2, v1

    const/4 p1, 0x1

    const/16 v3, 0x65

    goto :goto_0

    :cond_1
    move p1, v1

    :goto_0
    iget-object v0, p0, LNd0;->F:[LYc2;

    invoke-static {v0, p1}, Landroidx/media3/common/util/Util;->nullSafeArrayCopy([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [LYc2;

    iput-object p1, p0, LNd0;->F:[LYc2;

    array-length v0, p1

    move v2, v1

    :goto_1
    if-ge v2, v0, :cond_2

    aget-object v4, p1, v2

    sget-object v5, LNd0;->J:Landroidx/media3/common/Format;

    invoke-interface {v4, v5}, LYc2;->c(Landroidx/media3/common/Format;)V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    iget-object p1, p0, LNd0;->c:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    new-array v0, v0, [LYc2;

    iput-object v0, p0, LNd0;->G:[LYc2;

    :goto_2
    iget-object v0, p0, LNd0;->G:[LYc2;

    array-length v0, v0

    if-ge v1, v0, :cond_3

    iget-object v0, p0, LNd0;->E:Lr50;

    add-int/lit8 v2, v3, 0x1

    const/4 v4, 0x3

    invoke-interface {v0, v3, v4}, Lr50;->n(II)LYc2;

    move-result-object v0

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroidx/media3/common/Format;

    invoke-interface {v0, v3}, LYc2;->c(Landroidx/media3/common/Format;)V

    iget-object v3, p0, LNd0;->G:[LYc2;

    aput-object v0, v3, v1

    add-int/lit8 v1, v1, 0x1

    move v3, v2

    goto :goto_2

    :cond_3
    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
