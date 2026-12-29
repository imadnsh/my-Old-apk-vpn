.class public final Lrk0;
.super LEX0;
.source "SourceFile"


# static fields
.field public static final L:Ljava/util/concurrent/atomic/AtomicInteger;


# instance fields
.field public final A:Z

.field public final B:Z

.field public C:Lsc;

.field public D:LLk0;

.field public E:I

.field public F:Z

.field public volatile G:Z

.field public H:Z

.field public I:Lns0;

.field public J:Z

.field public K:Z

.field public final k:I

.field public final l:I

.field public final m:Landroid/net/Uri;

.field public final n:Z

.field public final o:I

.field public final p:LOJ;

.field public final q:LSJ;

.field public final r:Lsc;

.field public final s:Z

.field public final t:Z

.field public final u:Landroidx/media3/common/util/TimestampAdjuster;

.field public final v:Lqk0;

.field public final w:Ljava/util/List;

.field public final x:Landroidx/media3/common/DrmInitData;

.field public final y:LBq0;

.field public final z:Landroidx/media3/common/util/ParsableByteArray;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>()V

    sput-object v0, Lrk0;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method

.method public constructor <init>(Lqk0;LOJ;LSJ;Landroidx/media3/common/Format;ZLOJ;LSJ;ZLandroid/net/Uri;Ljava/util/List;ILjava/lang/Object;JJJIZIZZLandroidx/media3/common/util/TimestampAdjuster;Landroidx/media3/common/DrmInitData;Lsc;LBq0;Landroidx/media3/common/util/ParsableByteArray;ZLup1;)V
    .locals 13

    move-object/from16 v0, p7

    move-object v1, p0

    move-object v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move/from16 v5, p11

    move-object/from16 v6, p12

    move-wide/from16 v7, p13

    move-wide/from16 v9, p15

    move-wide/from16 v11, p17

    invoke-direct/range {v1 .. v12}, LEX0;-><init>(LOJ;LSJ;Landroidx/media3/common/Format;ILjava/lang/Object;JJJ)V

    move/from16 p2, p5

    iput-boolean p2, p0, Lrk0;->A:Z

    move/from16 p2, p19

    iput p2, p0, Lrk0;->o:I

    move/from16 p2, p20

    iput-boolean p2, p0, Lrk0;->K:Z

    move/from16 p2, p21

    iput p2, p0, Lrk0;->l:I

    iput-object v0, p0, Lrk0;->q:LSJ;

    move-object/from16 p2, p6

    iput-object p2, p0, Lrk0;->p:LOJ;

    if-eqz v0, :cond_0

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    iput-boolean p2, p0, Lrk0;->F:Z

    move/from16 p2, p8

    iput-boolean p2, p0, Lrk0;->B:Z

    move-object/from16 p2, p9

    iput-object p2, p0, Lrk0;->m:Landroid/net/Uri;

    move/from16 p2, p23

    iput-boolean p2, p0, Lrk0;->s:Z

    move-object/from16 p2, p24

    iput-object p2, p0, Lrk0;->u:Landroidx/media3/common/util/TimestampAdjuster;

    move/from16 p2, p22

    iput-boolean p2, p0, Lrk0;->t:Z

    iput-object p1, p0, Lrk0;->v:Lqk0;

    move-object/from16 p1, p10

    iput-object p1, p0, Lrk0;->w:Ljava/util/List;

    move-object/from16 p1, p25

    iput-object p1, p0, Lrk0;->x:Landroidx/media3/common/DrmInitData;

    move-object/from16 p1, p26

    iput-object p1, p0, Lrk0;->r:Lsc;

    move-object/from16 p1, p27

    iput-object p1, p0, Lrk0;->y:LBq0;

    move-object/from16 p1, p28

    iput-object p1, p0, Lrk0;->z:Landroidx/media3/common/util/ParsableByteArray;

    move/from16 p1, p29

    iput-boolean p1, p0, Lrk0;->n:Z

    sget-object p1, Lns0;->b:Ljs0;

    sget-object p1, LgG1;->e:LgG1;

    iput-object p1, p0, Lrk0;->I:Lns0;

    sget-object p1, Lrk0;->L:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->getAndIncrement()I

    move-result p1

    iput p1, p0, Lrk0;->k:I

    return-void
.end method

.method public static c(Ljava/lang/String;)[B
    .locals 4

    invoke-static {p0}, Ls81;->n0(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "0x"

    invoke-virtual {v0, v1}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x2

    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    :cond_0
    new-instance v0, Ljava/math/BigInteger;

    const/16 v1, 0x10

    invoke-direct {v0, p0, v1}, Ljava/math/BigInteger;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0}, Ljava/math/BigInteger;->toByteArray()[B

    move-result-object p0

    new-array v0, v1, [B

    array-length v2, p0

    if-le v2, v1, :cond_1

    array-length v2, p0

    sub-int/2addr v2, v1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    array-length v3, p0

    sub-int/2addr v1, v3

    add-int/2addr v1, v2

    array-length v3, p0

    sub-int/2addr v3, v2

    invoke-static {p0, v2, v0, v1, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method


# virtual methods
.method public final a()V
    .locals 1

    const/4 v0, 0x1

    iput-boolean v0, p0, Lrk0;->G:Z

    return-void
.end method

.method public final b(LOJ;LSJ;ZZ)V
    .locals 7

    const/4 v0, 0x0

    if-eqz p3, :cond_1

    iget p3, p0, Lrk0;->E:I

    if-eqz p3, :cond_0

    const/4 v0, 0x1

    :cond_0
    move-object p3, p2

    goto :goto_1

    :cond_1
    iget p3, p0, Lrk0;->E:I

    int-to-long v1, p3

    iget-wide v3, p2, LSJ;->g:J

    const-wide/16 v5, -0x1

    cmp-long p3, v3, v5

    if-nez p3, :cond_2

    goto :goto_0

    :cond_2
    sub-long v5, v3, v1

    :goto_0
    invoke-virtual {p2, v1, v2, v5, v6}, LSJ;->b(JJ)LSJ;

    move-result-object p3

    :goto_1
    :try_start_0
    invoke-virtual {p0, p1, p3, p4}, Lrk0;->e(LOJ;LSJ;Z)LiO;

    move-result-object p3

    if-eqz v0, :cond_3

    iget p4, p0, Lrk0;->E:I

    invoke-virtual {p3, p4}, LiO;->i(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p2

    goto :goto_7

    :cond_3
    :goto_2
    :try_start_1
    iget-boolean p4, p0, Lrk0;->G:Z

    if-nez p4, :cond_4

    iget-object p4, p0, Lrk0;->C:Lsc;

    iget-object p4, p4, Lsc;->b:Ljava/lang/Object;

    check-cast p4, Lo50;

    sget-object v0, Lsc;->f:LE80;

    invoke-interface {p4, p3, v0}, Lo50;->a(Lp50;LE80;)I

    move-result p4
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez p4, :cond_4

    goto :goto_2

    :catchall_1
    move-exception p4

    goto :goto_6

    :catch_0
    move-exception p4

    goto :goto_4

    :cond_4
    :try_start_2
    iget-wide p3, p3, LiO;->d:J

    iget-wide v0, p2, LSJ;->f:J

    :goto_3
    sub-long/2addr p3, v0

    long-to-int p2, p3

    iput p2, p0, Lrk0;->E:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_5

    :goto_4
    :try_start_3
    iget-object v0, p0, Lzw;->d:Landroidx/media3/common/Format;

    iget v0, v0, Landroidx/media3/common/Format;->roleFlags:I

    and-int/lit16 v0, v0, 0x4000

    if-eqz v0, :cond_5

    iget-object p4, p0, Lrk0;->C:Lsc;

    iget-object p4, p4, Lsc;->b:Ljava/lang/Object;

    check-cast p4, Lo50;

    const-wide/16 v0, 0x0

    invoke-interface {p4, v0, v1, v0, v1}, Lo50;->c(JJ)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    iget-wide p3, p3, LiO;->d:J

    iget-wide v0, p2, LSJ;->f:J
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_3

    :goto_5
    invoke-static {p1}, LQF0;->s(LOJ;)V

    return-void

    :cond_5
    :try_start_5
    throw p4
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :goto_6
    :try_start_6
    iget-wide v0, p3, LiO;->d:J

    iget-wide p2, p2, LSJ;->f:J

    sub-long/2addr v0, p2

    long-to-int p2, v0

    iput p2, p0, Lrk0;->E:I

    throw p4
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_7
    invoke-static {p1}, LQF0;->s(LOJ;)V

    throw p2
.end method

.method public final d(I)I
    .locals 1

    iget-boolean v0, p0, Lrk0;->n:Z

    xor-int/lit8 v0, v0, 0x1

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v0, p0, Lrk0;->I:Lns0;

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->size()I

    move-result v0

    if-lt p1, v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    iget-object v0, p0, Lrk0;->I:Lns0;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    return p1
.end method

.method public final e(LOJ;LSJ;Z)LiO;
    .locals 30

    move-object/from16 v1, p0

    move-object/from16 v0, p2

    invoke-interface/range {p1 .. p2}, LOJ;->open(LSJ;)J

    move-result-wide v6

    if-eqz p3, :cond_0

    :try_start_0
    iget-object v8, v1, Lrk0;->u:Landroidx/media3/common/util/TimestampAdjuster;

    iget-boolean v9, v1, Lrk0;->s:Z

    iget-wide v10, v1, Lzw;->g:J

    const-wide/16 v12, 0x0

    invoke-virtual/range {v8 .. v13}, Landroidx/media3/common/util/TimestampAdjuster;->sharedInitializeOrWait(ZJJ)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/util/concurrent/TimeoutException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    new-instance v2, Ljava/io/IOException;

    invoke-direct {v2, v0}, Ljava/io/IOException;-><init>(Ljava/lang/Throwable;)V

    throw v2

    :catch_1
    new-instance v0, Ljava/io/InterruptedIOException;

    invoke-direct {v0}, Ljava/io/InterruptedIOException;-><init>()V

    throw v0

    :cond_0
    :goto_0
    new-instance v2, LiO;

    iget-wide v4, v0, LSJ;->f:J

    move-object/from16 v3, p1

    invoke-direct/range {v2 .. v7}, LiO;-><init>(Landroidx/media3/common/DataReader;JJ)V

    iget-object v3, v1, Lrk0;->C:Lsc;

    const/4 v4, 0x1

    const/4 v5, 0x0

    if-nez v3, :cond_2d

    iget-object v3, v1, Lrk0;->z:Landroidx/media3/common/util/ParsableByteArray;

    iput v5, v2, LiO;->f:I

    const/16 v8, 0x8

    const/16 v9, 0xa

    :try_start_1
    invoke-virtual {v3, v9}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v10

    invoke-virtual {v2, v10, v5, v9, v5}, LiO;->a([BIIZ)Z
    :try_end_1
    .catch Ljava/io/EOFException; {:try_start_1 .. :try_end_1} :catch_2

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt24()I

    move-result v10

    const v11, 0x494433

    if-eq v10, v11, :cond_2

    :catch_2
    :cond_1
    :goto_1
    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    goto :goto_3

    :cond_2
    const/4 v10, 0x3

    invoke-virtual {v3, v10}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readSynchSafeInt()I

    move-result v10

    add-int/lit8 v11, v10, 0xa

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->capacity()I

    move-result v12

    if-le v11, v12, :cond_3

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    invoke-virtual {v3, v11}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v11

    invoke-static {v12, v5, v11, v5, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :cond_3
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v11

    invoke-virtual {v2, v11, v9, v10, v5}, LiO;->a([BIIZ)Z

    iget-object v9, v1, Lrk0;->y:LBq0;

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v11

    invoke-virtual {v9, v10, v11}, LBq0;->c(I[B)Landroidx/media3/common/Metadata;

    move-result-object v9

    if-nez v9, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v9}, Landroidx/media3/common/Metadata;->length()I

    move-result v10

    move v11, v5

    :goto_2
    if-ge v11, v10, :cond_1

    invoke-virtual {v9, v11}, Landroidx/media3/common/Metadata;->get(I)Landroidx/media3/common/Metadata$Entry;

    move-result-object v12

    instance-of v13, v12, Lfs1;

    if-eqz v13, :cond_5

    check-cast v12, Lfs1;

    const-string v13, "com.apple.streaming.transportStreamTimestamp"

    iget-object v14, v12, Lfs1;->b:Ljava/lang/String;

    invoke-virtual {v13, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v13

    if-eqz v13, :cond_5

    iget-object v9, v12, Lfs1;->c:[B

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v10

    invoke-static {v9, v5, v10, v5, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-virtual {v3, v5}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v3, v8}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v9

    const-wide v11, 0x1ffffffffL

    and-long/2addr v9, v11

    goto :goto_3

    :cond_5
    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    :goto_3
    iput v5, v2, LiO;->f:I

    iget-object v3, v1, Lrk0;->r:Lsc;

    if-eqz v3, :cond_e

    iget-object v0, v3, Lsc;->b:Ljava/lang/Object;

    check-cast v0, Lo50;

    invoke-interface {v0}, Lo50;->e()Lo50;

    move-result-object v8

    instance-of v13, v8, Laf2;

    if-nez v13, :cond_7

    instance-of v8, v8, LNd0;

    if-eqz v8, :cond_6

    goto :goto_4

    :cond_6
    move v8, v5

    goto :goto_5

    :cond_7
    :goto_4
    move v8, v4

    :goto_5
    xor-int/2addr v8, v4

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-interface {v0}, Lo50;->e()Lo50;

    move-result-object v8

    if-ne v8, v0, :cond_8

    move v8, v4

    goto :goto_6

    :cond_8
    move v8, v5

    :goto_6
    new-instance v13, Ljava/lang/StringBuilder;

    const-string v14, "Can\'t recreate wrapped extractors. Outer type: "

    invoke-direct {v13, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v14

    invoke-virtual {v13, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v13

    invoke-static {v8, v13}, Landroidx/media3/common/util/Assertions;->checkState(ZLjava/lang/Object;)V

    instance-of v8, v0, LAs2;

    if-eqz v8, :cond_9

    new-instance v0, LAs2;

    iget-object v8, v3, Lsc;->c:Ljava/lang/Object;

    check-cast v8, Landroidx/media3/common/Format;

    iget-object v8, v8, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    iget-object v13, v3, Lsc;->d:Ljava/lang/Object;

    check-cast v13, Landroidx/media3/common/util/TimestampAdjuster;

    iget-object v14, v3, Lsc;->e:Ljava/lang/Object;

    check-cast v14, LRP;

    iget-boolean v15, v3, Lsc;->a:Z

    invoke-direct {v0, v8, v13, v14, v15}, LAs2;-><init>(Ljava/lang/String;Landroidx/media3/common/util/TimestampAdjuster;LRP;Z)V

    :goto_7
    move-object v14, v0

    goto :goto_8

    :cond_9
    instance-of v8, v0, LA6;

    if-eqz v8, :cond_a

    new-instance v0, LA6;

    invoke-direct {v0, v5}, LA6;-><init>(I)V

    goto :goto_7

    :cond_a
    instance-of v8, v0, Lr2;

    if-eqz v8, :cond_b

    new-instance v0, Lr2;

    invoke-direct {v0}, Lr2;-><init>()V

    goto :goto_7

    :cond_b
    instance-of v8, v0, Lu2;

    if-eqz v8, :cond_c

    new-instance v0, Lu2;

    invoke-direct {v0}, Lu2;-><init>()V

    goto :goto_7

    :cond_c
    instance-of v8, v0, Lv21;

    if-eqz v8, :cond_d

    new-instance v0, Lv21;

    invoke-direct {v0, v5}, Lv21;-><init>(I)V

    goto :goto_7

    :goto_8
    new-instance v13, Lsc;

    iget-object v0, v3, Lsc;->c:Ljava/lang/Object;

    move-object v15, v0

    check-cast v15, Landroidx/media3/common/Format;

    iget-object v0, v3, Lsc;->d:Ljava/lang/Object;

    move-object/from16 v16, v0

    check-cast v16, Landroidx/media3/common/util/TimestampAdjuster;

    iget-object v0, v3, Lsc;->e:Ljava/lang/Object;

    move-object/from16 v17, v0

    check-cast v17, LRP;

    iget-boolean v0, v3, Lsc;->a:Z

    move/from16 v18, v0

    invoke-direct/range {v13 .. v18}, Lsc;-><init>(Lo50;Landroidx/media3/common/Format;Landroidx/media3/common/util/TimestampAdjuster;LRP;Z)V

    move/from16 v28, v4

    move v7, v5

    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    goto/16 :goto_18

    :cond_d
    new-instance v2, Ljava/lang/IllegalStateException;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    const-string v3, "Unexpected extractor type for recreation: "

    invoke-virtual {v3, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v2, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v2

    :cond_e
    iget-object v0, v0, LSJ;->a:Landroid/net/Uri;

    invoke-interface/range {p1 .. p1}, LOJ;->getResponseHeaders()Ljava/util/Map;

    move-result-object v3

    iget-object v13, v1, Lrk0;->v:Lqk0;

    check-cast v13, LuO;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v14, v1, Lzw;->d:Landroidx/media3/common/Format;

    iget-object v15, v14, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v15}, Landroidx/media3/common/FileTypes;->inferFileTypeFromMimeType(Ljava/lang/String;)I

    move-result v15

    invoke-static {v3}, Landroidx/media3/common/FileTypes;->inferFileTypeFromResponseHeaders(Ljava/util/Map;)I

    move-result v3

    invoke-static {v0}, Landroidx/media3/common/FileTypes;->inferFileTypeFromUri(Landroid/net/Uri;)I

    move-result v0

    const-wide v20, -0x7fffffffffffffffL    # -4.9E-324

    new-instance v6, Ljava/util/ArrayList;

    const/4 v7, 0x7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    invoke-static {v15, v6}, LuO;->a(ILjava/util/ArrayList;)V

    invoke-static {v3, v6}, LuO;->a(ILjava/util/ArrayList;)V

    invoke-static {v0, v6}, LuO;->a(ILjava/util/ArrayList;)V

    move v11, v5

    :goto_9
    if-ge v11, v7, :cond_f

    sget-object v12, LuO;->d:[I

    aget v12, v12, v11

    invoke-static {v12, v6}, LuO;->a(ILjava/util/ArrayList;)V

    add-int/lit8 v11, v11, 0x1

    goto :goto_9

    :cond_f
    iput v5, v2, LiO;->f:I

    move v12, v5

    const/16 v16, 0x0

    :goto_a
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result v11

    iget-object v5, v1, Lrk0;->u:Landroidx/media3/common/util/TimestampAdjuster;

    if-ge v12, v11, :cond_25

    invoke-virtual {v6, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/Integer;

    invoke-virtual {v11}, Ljava/lang/Integer;->intValue()I

    move-result v11

    const/16 v8, 0xb

    if-eqz v11, :cond_21

    if-eq v11, v4, :cond_20

    move/from16 v28, v4

    const/4 v4, 0x2

    if-eq v11, v4, :cond_1f

    if-eq v11, v7, :cond_1e

    iget-object v4, v1, Lrk0;->w:Ljava/util/List;

    sget-object v18, LRP;->b:LRP;

    const/16 v7, 0x8

    if-eq v11, v7, :cond_17

    if-eq v11, v8, :cond_11

    const/16 v4, 0xd

    if-eq v11, v4, :cond_10

    move-object/from16 v29, v6

    const/4 v4, 0x0

    goto/16 :goto_14

    :cond_10
    new-instance v4, LAs2;

    iget-object v7, v14, Landroidx/media3/common/Format;->language:Ljava/lang/String;

    iget-object v8, v13, LuO;->b:LRP;

    move-object/from16 v29, v6

    iget-boolean v6, v13, LuO;->c:Z

    invoke-direct {v4, v7, v5, v8, v6}, LAs2;-><init>(Ljava/lang/String;Landroidx/media3/common/util/TimestampAdjuster;LRP;Z)V

    goto/16 :goto_14

    :cond_11
    move-object/from16 v29, v6

    iget-object v6, v13, LuO;->b:LRP;

    iget-boolean v7, v13, LuO;->c:Z

    if-eqz v4, :cond_12

    const/16 v8, 0x30

    :goto_b
    move-object/from16 v26, v5

    goto :goto_c

    :cond_12
    new-instance v4, Landroidx/media3/common/Format$Builder;

    invoke-direct {v4}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v8, "application/cea-608"

    invoke-virtual {v4, v8}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v4

    invoke-virtual {v4}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v4

    invoke-static {v4}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const/16 v8, 0x10

    goto :goto_b

    :goto_c
    iget-object v5, v14, Landroidx/media3/common/Format;->codecs:Ljava/lang/String;

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v22

    if-nez v22, :cond_14

    move-object/from16 v22, v6

    const-string v6, "audio/mp4a-latm"

    invoke-static {v5, v6}, Landroidx/media3/common/MimeTypes;->containsCodecsCorrespondingToMimeType(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v6

    if-nez v6, :cond_13

    or-int/lit8 v8, v8, 0x2

    :cond_13
    const-string v6, "video/avc"

    invoke-static {v5, v6}, Landroidx/media3/common/MimeTypes;->containsCodecsCorrespondingToMimeType(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-nez v5, :cond_15

    or-int/lit8 v8, v8, 0x4

    goto :goto_d

    :cond_14
    move-object/from16 v22, v6

    :cond_15
    :goto_d
    if-nez v7, :cond_16

    move-object/from16 v25, v18

    goto :goto_e

    :cond_16
    move-object/from16 v25, v22

    :goto_e
    xor-int/lit8 v24, v7, 0x1

    new-instance v22, Laf2;

    new-instance v5, LpQ;

    invoke-direct {v5, v8, v4}, LpQ;-><init>(ILjava/util/List;)V

    const/16 v23, 0x2

    move-object/from16 v27, v5

    invoke-direct/range {v22 .. v27}, Laf2;-><init>(IILRP;Landroidx/media3/common/util/TimestampAdjuster;LpQ;)V

    move-object/from16 v5, v26

    move-object/from16 v4, v22

    goto/16 :goto_14

    :cond_17
    move-object/from16 v29, v6

    iget-object v6, v13, LuO;->b:LRP;

    iget-boolean v7, v13, LuO;->c:Z

    iget-object v8, v14, Landroidx/media3/common/Format;->metadata:Landroidx/media3/common/Metadata;

    if-nez v8, :cond_19

    move-object/from16 v22, v4

    move-object/from16 v23, v6

    :cond_18
    const/4 v4, 0x0

    goto :goto_10

    :cond_19
    move-object/from16 v22, v4

    move-object/from16 v23, v6

    const/4 v4, 0x0

    :goto_f
    invoke-virtual {v8}, Landroidx/media3/common/Metadata;->length()I

    move-result v6

    if-ge v4, v6, :cond_18

    invoke-virtual {v8, v4}, Landroidx/media3/common/Metadata;->get(I)Landroidx/media3/common/Metadata$Entry;

    move-result-object v6

    move/from16 v24, v4

    instance-of v4, v6, LNk0;

    if-eqz v4, :cond_1a

    check-cast v6, LNk0;

    iget-object v4, v6, LNk0;->c:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    xor-int/lit8 v4, v4, 0x1

    goto :goto_10

    :cond_1a
    add-int/lit8 v4, v24, 0x1

    goto :goto_f

    :goto_10
    if-eqz v4, :cond_1b

    const/4 v4, 0x4

    goto :goto_11

    :cond_1b
    const/4 v4, 0x0

    :goto_11
    if-nez v7, :cond_1c

    or-int/lit8 v4, v4, 0x20

    move-object/from16 v6, v18

    goto :goto_12

    :cond_1c
    move-object/from16 v6, v23

    :goto_12
    new-instance v7, LNd0;

    if-eqz v22, :cond_1d

    move-object/from16 v8, v22

    goto :goto_13

    :cond_1d
    sget-object v8, Lns0;->b:Ljs0;

    sget-object v8, LgG1;->e:LgG1;

    :goto_13
    invoke-direct {v7, v6, v4, v5, v8}, LNd0;-><init>(LRP;ILandroidx/media3/common/util/TimestampAdjuster;Ljava/util/List;)V

    move-object v4, v7

    goto :goto_14

    :cond_1e
    move-object/from16 v29, v6

    new-instance v4, Lv21;

    const-wide/16 v6, 0x0

    invoke-direct {v4, v6, v7}, Lv21;-><init>(J)V

    goto :goto_14

    :cond_1f
    move-object/from16 v29, v6

    new-instance v4, LA6;

    const/4 v6, 0x0

    invoke-direct {v4, v6}, LA6;-><init>(I)V

    goto :goto_14

    :cond_20
    move/from16 v28, v4

    move-object/from16 v29, v6

    new-instance v4, Lu2;

    invoke-direct {v4}, Lu2;-><init>()V

    goto :goto_14

    :cond_21
    move/from16 v28, v4

    move-object/from16 v29, v6

    new-instance v4, Lr2;

    invoke-direct {v4}, Lr2;-><init>()V

    :goto_14
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lo50;

    :try_start_2
    invoke-interface {v4, v2}, Lo50;->b(Lp50;)Z

    move-result v6
    :try_end_2
    .catch Ljava/io/EOFException; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const/4 v7, 0x0

    iput v7, v2, LiO;->f:I

    goto :goto_15

    :catchall_0
    move-exception v0

    const/4 v7, 0x0

    iput v7, v2, LiO;->f:I

    throw v0

    :catch_3
    const/4 v7, 0x0

    iput v7, v2, LiO;->f:I

    move v6, v7

    :goto_15
    if-eqz v6, :cond_22

    move-object/from16 v16, v14

    new-instance v14, Lsc;

    iget-object v0, v13, LuO;->b:LRP;

    iget-boolean v3, v13, LuO;->c:Z

    move-object/from16 v18, v0

    move/from16 v19, v3

    move-object v15, v4

    move-object/from16 v17, v5

    invoke-direct/range {v14 .. v19}, Lsc;-><init>(Lo50;Landroidx/media3/common/Format;Landroidx/media3/common/util/TimestampAdjuster;LRP;Z)V

    :goto_16
    move-object v13, v14

    goto :goto_18

    :cond_22
    move-object/from16 v6, v16

    move-object/from16 v16, v14

    if-nez v6, :cond_23

    if-eq v11, v15, :cond_24

    if-eq v11, v3, :cond_24

    if-eq v11, v0, :cond_24

    const/16 v5, 0xb

    if-ne v11, v5, :cond_23

    goto :goto_17

    :cond_23
    move-object v4, v6

    :cond_24
    :goto_17
    add-int/lit8 v12, v12, 0x1

    move v5, v7

    move-object/from16 v14, v16

    move-object/from16 v6, v29

    const/4 v7, 0x7

    const/16 v8, 0x8

    move-object/from16 v16, v4

    move/from16 v4, v28

    goto/16 :goto_a

    :cond_25
    move/from16 v28, v4

    move-object/from16 v26, v5

    move-object/from16 v6, v16

    const/4 v7, 0x0

    move-object/from16 v16, v14

    new-instance v14, Lsc;

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v15, v0

    check-cast v15, Lo50;

    iget-object v0, v13, LuO;->b:LRP;

    iget-boolean v3, v13, LuO;->c:Z

    move-object/from16 v18, v0

    move/from16 v19, v3

    move-object/from16 v17, v26

    invoke-direct/range {v14 .. v19}, Lsc;-><init>(Lo50;Landroidx/media3/common/Format;Landroidx/media3/common/util/TimestampAdjuster;LRP;Z)V

    goto :goto_16

    :goto_18
    iput-object v13, v1, Lrk0;->C:Lsc;

    iget-object v0, v13, Lsc;->b:Ljava/lang/Object;

    check-cast v0, Lo50;

    invoke-interface {v0}, Lo50;->e()Lo50;

    move-result-object v0

    instance-of v3, v0, LA6;

    if-nez v3, :cond_27

    instance-of v3, v0, Lr2;

    if-nez v3, :cond_27

    instance-of v3, v0, Lu2;

    if-nez v3, :cond_27

    instance-of v0, v0, Lv21;

    if-eqz v0, :cond_26

    goto :goto_19

    :cond_26
    move v0, v7

    goto :goto_1a

    :cond_27
    :goto_19
    move/from16 v0, v28

    :goto_1a
    if-eqz v0, :cond_2a

    iget-object v0, v1, Lrk0;->D:LLk0;

    cmp-long v3, v9, v20

    if-eqz v3, :cond_28

    iget-object v3, v1, Lrk0;->u:Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {v3, v9, v10}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    move-result-wide v3

    goto :goto_1b

    :cond_28
    iget-wide v3, v1, Lzw;->g:J

    :goto_1b
    iget-wide v5, v0, LLk0;->V:J

    cmp-long v5, v5, v3

    if-eqz v5, :cond_2c

    iput-wide v3, v0, LLk0;->V:J

    iget-object v0, v0, LLk0;->v:[LKk0;

    array-length v5, v0

    move v6, v7

    :goto_1c
    if-ge v6, v5, :cond_2c

    aget-object v8, v0, v6

    iget-wide v9, v8, LnL1;->F:J

    cmp-long v9, v9, v3

    if-eqz v9, :cond_29

    iput-wide v3, v8, LnL1;->F:J

    move/from16 v9, v28

    iput-boolean v9, v8, LnL1;->z:Z

    :cond_29
    add-int/lit8 v6, v6, 0x1

    const/16 v28, 0x1

    goto :goto_1c

    :cond_2a
    iget-object v0, v1, Lrk0;->D:LLk0;

    iget-wide v3, v0, LLk0;->V:J

    const-wide/16 v5, 0x0

    cmp-long v3, v3, v5

    if-eqz v3, :cond_2c

    iput-wide v5, v0, LLk0;->V:J

    iget-object v0, v0, LLk0;->v:[LKk0;

    array-length v3, v0

    move v4, v7

    :goto_1d
    if-ge v4, v3, :cond_2c

    aget-object v8, v0, v4

    iget-wide v9, v8, LnL1;->F:J

    cmp-long v9, v9, v5

    if-eqz v9, :cond_2b

    iput-wide v5, v8, LnL1;->F:J

    const/4 v9, 0x1

    iput-boolean v9, v8, LnL1;->z:Z

    :cond_2b
    add-int/lit8 v4, v4, 0x1

    goto :goto_1d

    :cond_2c
    iget-object v0, v1, Lrk0;->D:LLk0;

    iget-object v0, v0, LLk0;->x:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->clear()V

    iget-object v0, v1, Lrk0;->C:Lsc;

    iget-object v3, v1, Lrk0;->D:LLk0;

    iget-object v0, v0, Lsc;->b:Ljava/lang/Object;

    check-cast v0, Lo50;

    invoke-interface {v0, v3}, Lo50;->l(Lr50;)V

    goto :goto_1e

    :cond_2d
    move v7, v5

    :goto_1e
    iget-object v0, v1, Lrk0;->D:LLk0;

    iget-object v3, v0, LLk0;->W:Landroidx/media3/common/DrmInitData;

    iget-object v4, v1, Lrk0;->x:Landroidx/media3/common/DrmInitData;

    invoke-static {v3, v4}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2f

    iput-object v4, v0, LLk0;->W:Landroidx/media3/common/DrmInitData;

    move v5, v7

    :goto_1f
    iget-object v3, v0, LLk0;->v:[LKk0;

    array-length v6, v3

    if-ge v5, v6, :cond_2f

    iget-object v6, v0, LLk0;->O:[Z

    aget-boolean v6, v6, v5

    if-eqz v6, :cond_2e

    aget-object v3, v3, v5

    iput-object v4, v3, LKk0;->I:Landroidx/media3/common/DrmInitData;

    const/4 v9, 0x1

    iput-boolean v9, v3, LnL1;->z:Z

    goto :goto_20

    :cond_2e
    const/4 v9, 0x1

    :goto_20
    add-int/lit8 v5, v5, 0x1

    goto :goto_1f

    :cond_2f
    return-object v2
.end method

.method public final load()V
    .locals 4

    iget-object v0, p0, Lrk0;->D:LLk0;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, Lrk0;->C:Lsc;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget-object v0, p0, Lrk0;->r:Lsc;

    if-eqz v0, :cond_1

    iget-object v0, v0, Lsc;->b:Ljava/lang/Object;

    check-cast v0, Lo50;

    invoke-interface {v0}, Lo50;->e()Lo50;

    move-result-object v0

    instance-of v2, v0, Laf2;

    if-nez v2, :cond_0

    instance-of v0, v0, LNd0;

    if-eqz v0, :cond_1

    :cond_0
    iget-object v0, p0, Lrk0;->r:Lsc;

    iput-object v0, p0, Lrk0;->C:Lsc;

    iput-boolean v1, p0, Lrk0;->F:Z

    :cond_1
    iget-object v0, p0, Lrk0;->q:LSJ;

    iget-object v2, p0, Lrk0;->p:LOJ;

    iget-boolean v3, p0, Lrk0;->F:Z

    if-nez v3, :cond_2

    goto :goto_0

    :cond_2
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-boolean v3, p0, Lrk0;->B:Z

    invoke-virtual {p0, v2, v0, v3, v1}, Lrk0;->b(LOJ;LSJ;ZZ)V

    iput v1, p0, Lrk0;->E:I

    iput-boolean v1, p0, Lrk0;->F:Z

    :goto_0
    iget-boolean v0, p0, Lrk0;->G:Z

    if-nez v0, :cond_4

    iget-boolean v0, p0, Lrk0;->t:Z

    const/4 v1, 0x1

    if-nez v0, :cond_3

    iget-object v0, p0, Lzw;->i:LI02;

    iget-object v2, p0, Lzw;->b:LSJ;

    iget-boolean v3, p0, Lrk0;->A:Z

    invoke-virtual {p0, v0, v2, v3, v1}, Lrk0;->b(LOJ;LSJ;ZZ)V

    :cond_3
    iget-boolean v0, p0, Lrk0;->G:Z

    xor-int/2addr v0, v1

    iput-boolean v0, p0, Lrk0;->H:Z

    :cond_4
    return-void
.end method
