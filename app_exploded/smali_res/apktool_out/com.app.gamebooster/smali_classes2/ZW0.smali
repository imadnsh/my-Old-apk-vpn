.class public final LZW0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lo50;


# static fields
.field public static final e0:[B

.field public static final f0:[B

.field public static final g0:[B

.field public static final h0:[B

.field public static final i0:Ljava/util/UUID;

.field public static final j0:Ljava/util/Map;


# instance fields
.field public A:Z

.field public B:J

.field public C:J

.field public D:J

.field public E:Landroidx/media3/common/util/LongArray;

.field public F:Landroidx/media3/common/util/LongArray;

.field public G:Z

.field public H:Z

.field public I:I

.field public J:J

.field public K:J

.field public L:I

.field public M:I

.field public N:[I

.field public O:I

.field public P:I

.field public Q:I

.field public R:I

.field public S:Z

.field public T:J

.field public U:I

.field public V:I

.field public W:I

.field public X:Z

.field public Y:Z

.field public Z:Z

.field public final a:LdO;

.field public a0:I

.field public final b:LSl2;

.field public b0:B

.field public final c:Landroid/util/SparseArray;

.field public c0:Z

.field public final d:Z

.field public d0:Lr50;

.field public final e:Z

.field public final f:LRP;

.field public final g:Landroidx/media3/common/util/ParsableByteArray;

.field public final h:Landroidx/media3/common/util/ParsableByteArray;

.field public final i:Landroidx/media3/common/util/ParsableByteArray;

.field public final j:Landroidx/media3/common/util/ParsableByteArray;

.field public final k:Landroidx/media3/common/util/ParsableByteArray;

.field public final l:Landroidx/media3/common/util/ParsableByteArray;

.field public final m:Landroidx/media3/common/util/ParsableByteArray;

.field public final n:Landroidx/media3/common/util/ParsableByteArray;

.field public final o:Landroidx/media3/common/util/ParsableByteArray;

.field public final p:Landroidx/media3/common/util/ParsableByteArray;

.field public q:Ljava/nio/ByteBuffer;

.field public r:J

.field public s:J

.field public t:J

.field public u:J

.field public v:J

.field public w:LYW0;

.field public x:Z

.field public y:I

.field public z:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    const/16 v0, 0x20

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    sput-object v1, LZW0;->e0:[B

    const-string v1, "Format: Start, End, ReadOrder, Layer, Style, Name, MarginL, MarginR, MarginV, Effect, Text"

    invoke-static {v1}, Landroidx/media3/common/util/Util;->getUtf8Bytes(Ljava/lang/String;)[B

    move-result-object v1

    sput-object v1, LZW0;->f0:[B

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    sput-object v0, LZW0;->g0:[B

    const/16 v0, 0x26

    new-array v0, v0, [B

    fill-array-data v0, :array_2

    sput-object v0, LZW0;->h0:[B

    new-instance v0, Ljava/util/UUID;

    const-wide v1, 0x100000000001000L

    const-wide v3, -0x7fffff55ffc7648fL    # -3.607411173533E-312

    invoke-direct {v0, v1, v2, v3, v4}, Ljava/util/UUID;-><init>(JJ)V

    sput-object v0, LZW0;->i0:Ljava/util/UUID;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "htc_video_rotA-000"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, 0x5a

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "htc_video_rotA-090"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, 0xb4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "htc_video_rotA-180"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, 0x10e

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "htc_video_rotA-270"

    invoke-virtual {v0, v2, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableMap(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v0

    sput-object v0, LZW0;->j0:Ljava/util/Map;

    return-void

    nop

    :array_0
    .array-data 1
        0x31t
        0xat
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x30t
        0x30t
        0x20t
        0x2dt
        0x2dt
        0x3et
        0x20t
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x30t
        0x30t
        0xat
    .end array-data

    :array_1
    .array-data 1
        0x44t
        0x69t
        0x61t
        0x6ct
        0x6ft
        0x67t
        0x75t
        0x65t
        0x3at
        0x20t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2ct
    .end array-data

    :array_2
    .array-data 1
        0x57t
        0x45t
        0x42t
        0x56t
        0x54t
        0x54t
        0xat
        0xat
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2et
        0x30t
        0x30t
        0x30t
        0x20t
        0x2dt
        0x2dt
        0x3et
        0x20t
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x3at
        0x30t
        0x30t
        0x2et
        0x30t
        0x30t
        0x30t
        0xat
    .end array-data
.end method

.method public constructor <init>(ILRP;)V
    .locals 5

    new-instance v0, LdO;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LdO;-><init>(I)V

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v1, -0x1

    iput-wide v1, p0, LZW0;->s:J

    const-wide v3, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v3, p0, LZW0;->t:J

    iput-wide v3, p0, LZW0;->u:J

    iput-wide v3, p0, LZW0;->v:J

    iput-wide v1, p0, LZW0;->B:J

    iput-wide v1, p0, LZW0;->C:J

    iput-wide v3, p0, LZW0;->D:J

    iput-object v0, p0, LZW0;->a:LdO;

    new-instance v1, LT41;

    const/16 v2, 0x13

    invoke-direct {v1, p0, v2}, LT41;-><init>(Ljava/lang/Object;I)V

    iput-object v1, v0, LdO;->g:Ljava/lang/Object;

    iput-object p2, p0, LZW0;->f:LRP;

    and-int/lit8 p2, p1, 0x1

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-nez p2, :cond_0

    move p2, v1

    goto :goto_0

    :cond_0
    move p2, v0

    :goto_0
    iput-boolean p2, p0, LZW0;->d:Z

    and-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_1

    move v0, v1

    :cond_1
    iput-boolean v0, p0, LZW0;->e:Z

    new-instance p1, LSl2;

    invoke-direct {p1}, LSl2;-><init>()V

    iput-object p1, p0, LZW0;->b:LSl2;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, LZW0;->c:Landroid/util/SparseArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/4 p2, 0x4

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, LZW0;->i:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-static {p2}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    const/4 v2, -0x1

    invoke-virtual {v0, v2}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v0

    invoke-direct {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object p1, p0, LZW0;->j:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, LZW0;->k:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    sget-object v0, Lfk0;->h:[B

    invoke-direct {p1, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object p1, p0, LZW0;->g:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, LZW0;->h:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LZW0;->l:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LZW0;->m:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    const/16 p2, 0x8

    invoke-direct {p1, p2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object p1, p0, LZW0;->n:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LZW0;->o:Landroidx/media3/common/util/ParsableByteArray;

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, LZW0;->p:Landroidx/media3/common/util/ParsableByteArray;

    new-array p1, v1, [I

    iput-object p1, p0, LZW0;->N:[I

    return-void
.end method

.method public static h(JJLjava/lang/String;)[B
    .locals 7

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, p0, v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    const-wide v0, 0xd693a400L

    div-long v2, p0, v0

    long-to-int v2, v2

    int-to-long v3, v2

    mul-long/2addr v3, v0

    sub-long/2addr p0, v3

    const-wide/32 v0, 0x3938700

    div-long v3, p0, v0

    long-to-int v3, v3

    int-to-long v4, v3

    mul-long/2addr v4, v0

    sub-long/2addr p0, v4

    const-wide/32 v0, 0xf4240

    div-long v4, p0, v0

    long-to-int v4, v4

    int-to-long v5, v4

    mul-long/2addr v5, v0

    sub-long/2addr p0, v5

    div-long/2addr p0, p2

    long-to-int p0, p0

    sget-object p1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    filled-new-array {p2, p3, v0, p0}, [Ljava/lang/Object;

    move-result-object p0

    invoke-static {p1, p4, p0}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroidx/media3/common/util/Util;->getUtf8Bytes(Ljava/lang/String;)[B

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(Lp50;LE80;)I
    .locals 38

    move-object/from16 v0, p0

    const/4 v3, 0x0

    iput-boolean v3, v0, LZW0;->H:Z

    const/4 v5, 0x1

    :goto_0
    const/4 v6, -0x1

    if-eqz v5, :cond_b4

    iget-boolean v7, v0, LZW0;->H:Z

    if-nez v7, :cond_b4

    iget-object v7, v0, LZW0;->a:LdO;

    iget-object v5, v7, LdO;->f:Ljava/lang/Object;

    move-object v8, v5

    check-cast v8, LSl2;

    iget-object v5, v7, LdO;->e:Ljava/lang/Cloneable;

    move-object v9, v5

    check-cast v9, Ljava/util/ArrayDeque;

    iget-object v5, v7, LdO;->g:Ljava/lang/Object;

    check-cast v5, LT41;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    invoke-virtual {v9}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LcO;

    const-wide/16 v17, 0x0

    const-wide/16 v20, -0x1

    const v11, 0x1654ae6b

    const v15, 0x1549a966

    const/16 v10, 0x4dbb

    const/16 v13, 0xae

    const/16 v3, 0xa0

    const/16 v25, 0x8

    const/high16 v26, -0x40800000    # -1.0f

    const v14, 0x1c53bb6b

    if-eqz v5, :cond_85

    invoke-interface/range {p1 .. p1}, Lp50;->getPosition()J

    move-result-wide v27

    iget-wide v4, v5, LcO;->b:J

    cmp-long v4, v27, v4

    if-ltz v4, :cond_85

    iget-object v4, v7, LdO;->g:Ljava/lang/Object;

    check-cast v4, LT41;

    invoke-virtual {v9}, Ljava/util/ArrayDeque;->pop()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LcO;

    iget v5, v5, LcO;->a:I

    iget-object v4, v4, LT41;->b:Ljava/lang/Object;

    check-cast v4, LZW0;

    iget-object v7, v4, LZW0;->c:Landroid/util/SparseArray;

    iget-object v8, v4, LZW0;->d0:Lr50;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    const-string v8, "A_OPUS"

    if-eq v5, v3, :cond_7f

    const-string v3, "MatroskaExtractor"

    if-eq v5, v13, :cond_12

    if-eq v5, v10, :cond_10

    const/16 v6, 0x6240

    if-eq v5, v6, :cond_e

    const/16 v6, 0x6d80

    if-eq v5, v6, :cond_c

    const-wide v8, -0x7fffffffffffffffL    # -4.9E-324

    if-eq v5, v15, :cond_a

    if-eq v5, v11, :cond_8

    if-eq v5, v14, :cond_0

    goto/16 :goto_2f

    :cond_0
    iget-boolean v5, v4, LZW0;->x:Z

    if-nez v5, :cond_6

    iget-object v5, v4, LZW0;->d0:Lr50;

    iget-object v6, v4, LZW0;->E:Landroidx/media3/common/util/LongArray;

    iget-object v7, v4, LZW0;->F:Landroidx/media3/common/util/LongArray;

    iget-wide v10, v4, LZW0;->s:J

    cmp-long v10, v10, v20

    if-eqz v10, :cond_5

    iget-wide v10, v4, LZW0;->v:J

    cmp-long v8, v10, v8

    if-eqz v8, :cond_5

    if-eqz v6, :cond_5

    invoke-virtual {v6}, Landroidx/media3/common/util/LongArray;->size()I

    move-result v8

    if-eqz v8, :cond_5

    if-eqz v7, :cond_5

    invoke-virtual {v7}, Landroidx/media3/common/util/LongArray;->size()I

    move-result v8

    invoke-virtual {v6}, Landroidx/media3/common/util/LongArray;->size()I

    move-result v9

    if-eq v8, v9, :cond_1

    goto/16 :goto_5

    :cond_1
    invoke-virtual {v6}, Landroidx/media3/common/util/LongArray;->size()I

    move-result v8

    new-array v9, v8, [I

    new-array v10, v8, [J

    new-array v11, v8, [J

    new-array v13, v8, [J

    const/4 v14, 0x0

    :goto_2
    if-ge v14, v8, :cond_2

    invoke-virtual {v6, v14}, Landroidx/media3/common/util/LongArray;->get(I)J

    move-result-wide v15

    aput-wide v15, v13, v14

    move-object v15, v13

    iget-wide v12, v4, LZW0;->s:J

    invoke-virtual {v7, v14}, Landroidx/media3/common/util/LongArray;->get(I)J

    move-result-wide v22

    add-long v22, v22, v12

    aput-wide v22, v10, v14

    add-int/lit8 v14, v14, 0x1

    move-object v13, v15

    goto :goto_2

    :cond_2
    move-object v15, v13

    const/4 v6, 0x0

    :goto_3
    add-int/lit8 v7, v8, -0x1

    if-ge v6, v7, :cond_3

    add-int/lit8 v7, v6, 0x1

    aget-wide v12, v10, v7

    aget-wide v22, v10, v6

    sub-long v12, v12, v22

    long-to-int v12, v12

    aput v12, v9, v6

    aget-wide v12, v15, v7

    aget-wide v22, v15, v6

    sub-long v12, v12, v22

    aput-wide v12, v11, v6

    move v6, v7

    goto :goto_3

    :cond_3
    iget-wide v12, v4, LZW0;->s:J

    move-wide/from16 v22, v12

    iget-wide v12, v4, LZW0;->r:J

    add-long v12, v22, v12

    aget-wide v22, v10, v7

    sub-long v12, v12, v22

    long-to-int v6, v12

    aput v6, v9, v7

    iget-wide v12, v4, LZW0;->v:J

    aget-wide v22, v15, v7

    sub-long v12, v12, v22

    aput-wide v12, v11, v7

    cmp-long v6, v12, v17

    if-gtz v6, :cond_4

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v8, "Discarding last cue point with unexpected duration: "

    invoke-direct {v6, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v3, v6}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v9, v7}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v9

    invoke-static {v10, v7}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v10

    invoke-static {v11, v7}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v11

    invoke-static {v15, v7}, Ljava/util/Arrays;->copyOf([JI)[J

    move-result-object v13

    goto :goto_4

    :cond_4
    move-object v13, v15

    :goto_4
    new-instance v3, LAw;

    invoke-direct {v3, v9, v10, v11, v13}, LAw;-><init>([I[J[J[J)V

    goto :goto_6

    :cond_5
    :goto_5
    new-instance v3, Lgl;

    iget-wide v6, v4, LZW0;->v:J

    invoke-direct {v3, v6, v7}, Lgl;-><init>(J)V

    :goto_6
    invoke-interface {v5, v3}, Lr50;->h(LVO1;)V

    const/4 v3, 0x1

    iput-boolean v3, v4, LZW0;->x:Z

    :cond_6
    const/4 v3, 0x0

    iput-object v3, v4, LZW0;->E:Landroidx/media3/common/util/LongArray;

    iput-object v3, v4, LZW0;->F:Landroidx/media3/common/util/LongArray;

    :cond_7
    :goto_7
    const/4 v0, 0x0

    goto/16 :goto_32

    :cond_8
    const/4 v3, 0x0

    invoke-virtual {v7}, Landroid/util/SparseArray;->size()I

    move-result v5

    if-eqz v5, :cond_9

    iget-object v3, v4, LZW0;->d0:Lr50;

    invoke-interface {v3}, Lr50;->k()V

    goto :goto_7

    :cond_9
    const-string v1, "No valid tracks were found"

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_a
    iget-wide v5, v4, LZW0;->t:J

    cmp-long v3, v5, v8

    if-nez v3, :cond_b

    const-wide/32 v5, 0xf4240

    iput-wide v5, v4, LZW0;->t:J

    :cond_b
    iget-wide v5, v4, LZW0;->u:J

    cmp-long v3, v5, v8

    if-eqz v3, :cond_7

    invoke-virtual {v4, v5, v6}, LZW0;->m(J)J

    move-result-wide v5

    iput-wide v5, v4, LZW0;->v:J

    goto :goto_7

    :cond_c
    invoke-virtual {v4, v5}, LZW0;->f(I)V

    iget-object v3, v4, LZW0;->w:LYW0;

    iget-boolean v4, v3, LYW0;->h:Z

    if-eqz v4, :cond_7

    iget-object v3, v3, LYW0;->i:[B

    if-nez v3, :cond_d

    goto/16 :goto_2f

    :cond_d
    const-string v1, "Combining encryption and compression is not supported"

    const/4 v3, 0x0

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_e
    invoke-virtual {v4, v5}, LZW0;->f(I)V

    iget-object v3, v4, LZW0;->w:LYW0;

    iget-boolean v5, v3, LYW0;->h:Z

    if-eqz v5, :cond_7

    iget-object v5, v3, LYW0;->j:LXc2;

    if-eqz v5, :cond_f

    new-instance v5, Landroidx/media3/common/DrmInitData;

    new-instance v6, Landroidx/media3/common/DrmInitData$SchemeData;

    sget-object v7, Landroidx/media3/common/C;->UUID_NIL:Ljava/util/UUID;

    iget-object v4, v4, LZW0;->w:LYW0;

    iget-object v4, v4, LYW0;->j:LXc2;

    iget-object v4, v4, LXc2;->b:[B

    const-string v8, "video/webm"

    invoke-direct {v6, v7, v8, v4}, Landroidx/media3/common/DrmInitData$SchemeData;-><init>(Ljava/util/UUID;Ljava/lang/String;[B)V

    filled-new-array {v6}, [Landroidx/media3/common/DrmInitData$SchemeData;

    move-result-object v4

    invoke-direct {v5, v4}, Landroidx/media3/common/DrmInitData;-><init>([Landroidx/media3/common/DrmInitData$SchemeData;)V

    iput-object v5, v3, LYW0;->l:Landroidx/media3/common/DrmInitData;

    goto :goto_7

    :cond_f
    const-string v1, "Encrypted Track found but ContentEncKeyID was not found"

    const/4 v3, 0x0

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_10
    iget v3, v4, LZW0;->y:I

    if-eq v3, v6, :cond_11

    iget-wide v5, v4, LZW0;->z:J

    cmp-long v7, v5, v20

    if-eqz v7, :cond_11

    if-ne v3, v14, :cond_7

    iput-wide v5, v4, LZW0;->B:J

    goto/16 :goto_7

    :cond_11
    const-string v1, "Mandatory element SeekID or SeekPosition not found"

    const/4 v3, 0x0

    invoke-static {v1, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_12
    iget-object v5, v4, LZW0;->w:LYW0;

    invoke-static {v5}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LYW0;

    iget-object v9, v5, LYW0;->b:Ljava/lang/String;

    if-eqz v9, :cond_7e

    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    move-result v10

    const-string v11, "A_MPEG/L3"

    const-string v12, "A_MPEG/L2"

    const-string v13, "A_VORBIS"

    const-string v14, "A_TRUEHD"

    const-string v15, "A_MS/ACM"

    const-string v6, "V_MPEG4/ISO/SP"

    move/from16 v17, v10

    const-string v10, "V_MPEG4/ISO/AP"

    const/16 v30, 0x14

    sparse-switch v17, :sswitch_data_0

    :goto_8
    const/4 v2, -0x1

    goto/16 :goto_9

    :sswitch_0
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v17

    if-nez v17, :cond_13

    goto :goto_8

    :cond_13
    const/16 v2, 0x20

    goto/16 :goto_9

    :sswitch_1
    const-string v2, "A_FLAC"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_14

    goto :goto_8

    :cond_14
    const/16 v2, 0x1f

    goto/16 :goto_9

    :sswitch_2
    const-string v2, "A_EAC3"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_15

    goto :goto_8

    :cond_15
    const/16 v2, 0x1e

    goto/16 :goto_9

    :sswitch_3
    const-string v2, "V_MPEG2"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_16

    goto :goto_8

    :cond_16
    const/16 v2, 0x1d

    goto/16 :goto_9

    :sswitch_4
    const-string v2, "S_TEXT/UTF8"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_17

    goto :goto_8

    :cond_17
    const/16 v2, 0x1c

    goto/16 :goto_9

    :sswitch_5
    const-string v2, "S_TEXT/WEBVTT"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_18

    goto :goto_8

    :cond_18
    const/16 v2, 0x1b

    goto/16 :goto_9

    :sswitch_6
    const-string v2, "V_MPEGH/ISO/HEVC"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_19

    goto :goto_8

    :cond_19
    const/16 v2, 0x1a

    goto/16 :goto_9

    :sswitch_7
    const-string v2, "S_TEXT/ASS"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1a

    goto :goto_8

    :cond_1a
    const/16 v2, 0x19

    goto/16 :goto_9

    :sswitch_8
    const-string v2, "A_PCM/INT/LIT"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1b

    goto :goto_8

    :cond_1b
    const/16 v2, 0x18

    goto/16 :goto_9

    :sswitch_9
    const-string v2, "A_PCM/INT/BIG"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1c

    goto :goto_8

    :cond_1c
    const/16 v2, 0x17

    goto/16 :goto_9

    :sswitch_a
    const-string v2, "A_PCM/FLOAT/IEEE"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1d

    goto/16 :goto_8

    :cond_1d
    const/16 v2, 0x16

    goto/16 :goto_9

    :sswitch_b
    const-string v2, "A_DTS/EXPRESS"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1e

    goto/16 :goto_8

    :cond_1e
    const/16 v2, 0x15

    goto/16 :goto_9

    :sswitch_c
    const-string v2, "V_THEORA"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1f

    goto/16 :goto_8

    :cond_1f
    move/from16 v2, v30

    goto/16 :goto_9

    :sswitch_d
    const-string v2, "S_HDMV/PGS"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_20

    goto/16 :goto_8

    :cond_20
    const/16 v2, 0x13

    goto/16 :goto_9

    :sswitch_e
    const-string v2, "V_VP9"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_21

    goto/16 :goto_8

    :cond_21
    const/16 v2, 0x12

    goto/16 :goto_9

    :sswitch_f
    const-string v2, "V_VP8"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_22

    goto/16 :goto_8

    :cond_22
    const/16 v2, 0x11

    goto/16 :goto_9

    :sswitch_10
    const-string v2, "V_AV1"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_23

    goto/16 :goto_8

    :cond_23
    const/16 v2, 0x10

    goto/16 :goto_9

    :sswitch_11
    const-string v2, "A_DTS"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_24

    goto/16 :goto_8

    :cond_24
    const/16 v2, 0xf

    goto/16 :goto_9

    :sswitch_12
    const-string v2, "A_AC3"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_25

    goto/16 :goto_8

    :cond_25
    const/16 v2, 0xe

    goto/16 :goto_9

    :sswitch_13
    const-string v2, "A_AAC"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_26

    goto/16 :goto_8

    :cond_26
    const/16 v2, 0xd

    goto/16 :goto_9

    :sswitch_14
    const-string v2, "A_DTS/LOSSLESS"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_27

    goto/16 :goto_8

    :cond_27
    const/16 v2, 0xc

    goto/16 :goto_9

    :sswitch_15
    const-string v2, "S_VOBSUB"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_28

    goto/16 :goto_8

    :cond_28
    const/16 v2, 0xb

    goto/16 :goto_9

    :sswitch_16
    const-string v2, "V_MPEG4/ISO/AVC"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_29

    goto/16 :goto_8

    :cond_29
    const/16 v2, 0xa

    goto/16 :goto_9

    :sswitch_17
    const-string v2, "V_MPEG4/ISO/ASP"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2a

    goto/16 :goto_8

    :cond_2a
    const/16 v2, 0x9

    goto/16 :goto_9

    :sswitch_18
    const-string v2, "S_DVBSUB"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2b

    goto/16 :goto_8

    :cond_2b
    move/from16 v2, v25

    goto :goto_9

    :sswitch_19
    const-string v2, "V_MS/VFW/FOURCC"

    invoke-virtual {v9, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2c

    goto/16 :goto_8

    :cond_2c
    const/4 v2, 0x7

    goto :goto_9

    :sswitch_1a
    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2d

    goto/16 :goto_8

    :cond_2d
    const/4 v2, 0x6

    goto :goto_9

    :sswitch_1b
    invoke-virtual {v9, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2e

    goto/16 :goto_8

    :cond_2e
    const/4 v2, 0x5

    goto :goto_9

    :sswitch_1c
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_2f

    goto/16 :goto_8

    :cond_2f
    const/4 v2, 0x4

    goto :goto_9

    :sswitch_1d
    invoke-virtual {v9, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_30

    goto/16 :goto_8

    :cond_30
    const/4 v2, 0x3

    goto :goto_9

    :sswitch_1e
    invoke-virtual {v9, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_31

    goto/16 :goto_8

    :cond_31
    const/4 v2, 0x2

    goto :goto_9

    :sswitch_1f
    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_32

    goto/16 :goto_8

    :cond_32
    const/4 v2, 0x1

    goto :goto_9

    :sswitch_20
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_33

    goto/16 :goto_8

    :cond_33
    const/4 v2, 0x0

    :goto_9
    packed-switch v2, :pswitch_data_0

    :goto_a
    const/4 v3, 0x0

    goto/16 :goto_2e

    :pswitch_0
    iget-object v2, v4, LZW0;->d0:Lr50;

    iget v0, v5, LYW0;->c:I

    invoke-virtual {v9}, Ljava/lang/String;->hashCode()I

    move-result v33

    sparse-switch v33, :sswitch_data_1

    :goto_b
    const/4 v15, -0x1

    goto/16 :goto_c

    :sswitch_21
    invoke-virtual {v9, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_34

    goto :goto_b

    :cond_34
    const/16 v15, 0x20

    goto/16 :goto_c

    :sswitch_22
    const-string v6, "A_FLAC"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_35

    goto :goto_b

    :cond_35
    const/16 v15, 0x1f

    goto/16 :goto_c

    :sswitch_23
    const-string v6, "A_EAC3"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_36

    goto :goto_b

    :cond_36
    const/16 v15, 0x1e

    goto/16 :goto_c

    :sswitch_24
    const-string v6, "V_MPEG2"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_37

    goto :goto_b

    :cond_37
    const/16 v15, 0x1d

    goto/16 :goto_c

    :sswitch_25
    const-string v6, "S_TEXT/UTF8"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_38

    goto :goto_b

    :cond_38
    const/16 v15, 0x1c

    goto/16 :goto_c

    :sswitch_26
    const-string v6, "S_TEXT/WEBVTT"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_39

    goto :goto_b

    :cond_39
    const/16 v15, 0x1b

    goto/16 :goto_c

    :sswitch_27
    const-string v6, "V_MPEGH/ISO/HEVC"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3a

    goto :goto_b

    :cond_3a
    const/16 v15, 0x1a

    goto/16 :goto_c

    :sswitch_28
    const-string v6, "S_TEXT/ASS"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3b

    goto :goto_b

    :cond_3b
    const/16 v15, 0x19

    goto/16 :goto_c

    :sswitch_29
    const-string v6, "A_PCM/INT/LIT"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3c

    goto :goto_b

    :cond_3c
    const/16 v15, 0x18

    goto/16 :goto_c

    :sswitch_2a
    const-string v6, "A_PCM/INT/BIG"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3d

    goto :goto_b

    :cond_3d
    const/16 v15, 0x17

    goto/16 :goto_c

    :sswitch_2b
    const-string v6, "A_PCM/FLOAT/IEEE"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3e

    goto/16 :goto_b

    :cond_3e
    const/16 v15, 0x16

    goto/16 :goto_c

    :sswitch_2c
    const-string v6, "A_DTS/EXPRESS"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_3f

    goto/16 :goto_b

    :cond_3f
    const/16 v15, 0x15

    goto/16 :goto_c

    :sswitch_2d
    const-string v6, "V_THEORA"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_40

    goto/16 :goto_b

    :cond_40
    move/from16 v15, v30

    goto/16 :goto_c

    :sswitch_2e
    const-string v6, "S_HDMV/PGS"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_41

    goto/16 :goto_b

    :cond_41
    const/16 v15, 0x13

    goto/16 :goto_c

    :sswitch_2f
    const-string v6, "V_VP9"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_42

    goto/16 :goto_b

    :cond_42
    const/16 v15, 0x12

    goto/16 :goto_c

    :sswitch_30
    const-string v6, "V_VP8"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_43

    goto/16 :goto_b

    :cond_43
    const/16 v15, 0x11

    goto/16 :goto_c

    :sswitch_31
    const-string v6, "V_AV1"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_44

    goto/16 :goto_b

    :cond_44
    const/16 v15, 0x10

    goto/16 :goto_c

    :sswitch_32
    const-string v6, "A_DTS"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_45

    goto/16 :goto_b

    :cond_45
    const/16 v15, 0xf

    goto/16 :goto_c

    :sswitch_33
    const-string v6, "A_AC3"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_46

    goto/16 :goto_b

    :cond_46
    const/16 v15, 0xe

    goto/16 :goto_c

    :sswitch_34
    const-string v6, "A_AAC"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_47

    goto/16 :goto_b

    :cond_47
    const/16 v15, 0xd

    goto/16 :goto_c

    :sswitch_35
    const-string v6, "A_DTS/LOSSLESS"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_48

    goto/16 :goto_b

    :cond_48
    const/16 v15, 0xc

    goto/16 :goto_c

    :sswitch_36
    const-string v6, "S_VOBSUB"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_49

    goto/16 :goto_b

    :cond_49
    const/16 v15, 0xb

    goto/16 :goto_c

    :sswitch_37
    const-string v6, "V_MPEG4/ISO/AVC"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4a

    goto/16 :goto_b

    :cond_4a
    const/16 v15, 0xa

    goto/16 :goto_c

    :sswitch_38
    const-string v6, "V_MPEG4/ISO/ASP"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4b

    goto/16 :goto_b

    :cond_4b
    const/16 v15, 0x9

    goto/16 :goto_c

    :sswitch_39
    const-string v6, "S_DVBSUB"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4c

    goto/16 :goto_b

    :cond_4c
    move/from16 v15, v25

    goto :goto_c

    :sswitch_3a
    const-string v6, "V_MS/VFW/FOURCC"

    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4d

    goto/16 :goto_b

    :cond_4d
    const/4 v15, 0x7

    goto :goto_c

    :sswitch_3b
    invoke-virtual {v9, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4e

    goto/16 :goto_b

    :cond_4e
    const/4 v15, 0x6

    goto :goto_c

    :sswitch_3c
    invoke-virtual {v9, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_4f

    goto/16 :goto_b

    :cond_4f
    const/4 v15, 0x5

    goto :goto_c

    :sswitch_3d
    invoke-virtual {v9, v13}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_50

    goto/16 :goto_b

    :cond_50
    const/4 v15, 0x4

    goto :goto_c

    :sswitch_3e
    invoke-virtual {v9, v14}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_51

    goto/16 :goto_b

    :cond_51
    const/4 v15, 0x3

    goto :goto_c

    :sswitch_3f
    invoke-virtual {v9, v15}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_52

    goto/16 :goto_b

    :cond_52
    const/4 v15, 0x2

    goto :goto_c

    :sswitch_40
    invoke-virtual {v9, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_53

    goto/16 :goto_b

    :cond_53
    const/4 v15, 0x1

    goto :goto_c

    :sswitch_41
    invoke-virtual {v9, v10}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_54

    goto/16 :goto_b

    :cond_54
    const/4 v15, 0x0

    :goto_c
    const-string v8, "application/dvbsubs"

    const-string v10, "application/vobsub"

    const-string v11, "application/pgs"

    const-string v12, "video/x-unknown"

    const-string v13, "text/x-ssa"

    const-string v14, "text/vtt"

    const-string v6, "application/x-subrip"

    move/from16 v34, v15

    const-string v15, ". Setting mimeType to audio/x-unknown"

    const-string v35, "audio/raw"

    const-string v36, "audio/x-unknown"

    packed-switch v34, :pswitch_data_1

    const-string v0, "Unrecognized codec identifier."

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :pswitch_1
    new-instance v3, Ljava/util/ArrayList;

    const/4 v9, 0x3

    invoke-direct {v3, v9}, Ljava/util/ArrayList;-><init>(I)V

    iget-object v9, v5, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v5, v9}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v9

    invoke-virtual {v3, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static/range {v25 .. v25}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v9

    sget-object v12, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v9, v12}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v9

    move-object/from16 v34, v2

    iget-wide v1, v5, LYW0;->S:J

    invoke-virtual {v9, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static/range {v25 .. v25}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1, v12}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v1

    move-object v2, v7

    move-object/from16 v37, v8

    iget-wide v7, v5, LYW0;->T:J

    invoke-virtual {v1, v7, v8}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v12, "audio/opus"

    const/16 v1, 0x1680

    move v8, v1

    const/4 v1, -0x1

    const/4 v7, 0x0

    goto/16 :goto_22

    :pswitch_2
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    invoke-virtual {v5, v9}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v1

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    const-string v12, "audio/flac"

    :goto_d
    move-object v3, v1

    :goto_e
    const/4 v1, -0x1

    :goto_f
    const/4 v7, 0x0

    :goto_10
    const/4 v8, -0x1

    goto/16 :goto_22

    :pswitch_3
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "audio/eac3"

    :goto_11
    const/4 v1, -0x1

    :goto_12
    const/4 v3, 0x0

    goto :goto_f

    :pswitch_4
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "video/mpeg2"

    goto :goto_11

    :pswitch_5
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    move-object v12, v6

    goto :goto_11

    :pswitch_6
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    move-object v12, v14

    goto :goto_11

    :pswitch_7
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    new-instance v1, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v3, v5, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v5, v3}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v3

    invoke-direct {v1, v3}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    invoke-static {v1}, LZj0;->a(Landroidx/media3/common/util/ParsableByteArray;)LZj0;

    move-result-object v1

    iget-object v3, v1, LZj0;->a:Ljava/util/List;

    iget v7, v1, LZj0;->b:I

    iput v7, v5, LYW0;->Z:I

    iget-object v1, v1, LZj0;->j:Ljava/lang/String;

    const-string v12, "video/hevc"

    :goto_13
    move-object v7, v1

    :goto_14
    const/4 v1, -0x1

    goto :goto_10

    :pswitch_8
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    sget-object v1, LZW0;->f0:[B

    invoke-virtual {v5, v9}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v3

    invoke-static {v1, v3}, Lns0;->v(Ljava/lang/Object;Ljava/lang/Object;)LgG1;

    move-result-object v1

    move-object v3, v1

    move-object v12, v13

    goto :goto_e

    :pswitch_9
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    iget v1, v5, LYW0;->Q:I

    invoke-static {v1}, Landroidx/media3/common/util/Util;->getPcmEncoding(I)I

    move-result v1

    if-nez v1, :cond_55

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v7, "Unsupported little endian PCM bit depth: "

    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v7, v5, LYW0;->Q:I

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :goto_15
    move-object/from16 v12, v36

    goto :goto_11

    :cond_55
    :goto_16
    move-object/from16 v12, v35

    goto :goto_12

    :pswitch_a
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    iget v1, v5, LYW0;->Q:I

    move/from16 v7, v25

    if-ne v1, v7, :cond_56

    move-object/from16 v12, v35

    const/4 v1, 0x3

    goto/16 :goto_12

    :cond_56
    const/16 v7, 0x10

    if-ne v1, v7, :cond_57

    const/high16 v1, 0x10000000

    goto :goto_16

    :cond_57
    const/16 v7, 0x18

    if-ne v1, v7, :cond_58

    const/high16 v1, 0x50000000

    goto :goto_16

    :cond_58
    const/16 v7, 0x20

    if-ne v1, v7, :cond_59

    const/high16 v1, 0x60000000

    goto :goto_16

    :cond_59
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v7, "Unsupported big endian PCM bit depth: "

    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v7, v5, LYW0;->Q:I

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_15

    :pswitch_b
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    iget v1, v5, LYW0;->Q:I

    const/16 v7, 0x20

    if-ne v1, v7, :cond_5a

    move-object/from16 v12, v35

    const/4 v1, 0x4

    goto/16 :goto_12

    :cond_5a
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v7, "Unsupported floating point PCM bit depth: "

    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v7, v5, LYW0;->Q:I

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_15

    :pswitch_c
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    goto/16 :goto_11

    :pswitch_d
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    move-object v12, v11

    goto/16 :goto_11

    :pswitch_e
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "video/x-vnd.on2.vp9"

    goto/16 :goto_11

    :pswitch_f
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "video/x-vnd.on2.vp8"

    goto/16 :goto_11

    :pswitch_10
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "video/av01"

    goto/16 :goto_11

    :pswitch_11
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "audio/vnd.dts"

    goto/16 :goto_11

    :pswitch_12
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "audio/ac3"

    goto/16 :goto_11

    :pswitch_13
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    invoke-virtual {v5, v9}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v1

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    iget-object v3, v5, LYW0;->k:[B

    new-instance v7, Landroidx/media3/common/util/ParsableBitArray;

    invoke-direct {v7, v3}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    const/4 v3, 0x0

    invoke-static {v7, v3}, LLV1;->Q(Landroidx/media3/common/util/ParsableBitArray;Z)Lq;

    move-result-object v7

    iget v3, v7, Lq;->b:I

    iput v3, v5, LYW0;->R:I

    iget v3, v7, Lq;->c:I

    iput v3, v5, LYW0;->P:I

    iget-object v3, v7, Lq;->a:Ljava/lang/String;

    const-string v12, "audio/mp4a-latm"

    move-object v7, v3

    const/4 v8, -0x1

    :goto_17
    move-object v3, v1

    const/4 v1, -0x1

    goto/16 :goto_22

    :pswitch_14
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "audio/vnd.dts.hd"

    goto/16 :goto_11

    :pswitch_15
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    invoke-virtual {v5, v9}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v1

    invoke-static {v1}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v1

    move-object v3, v1

    move-object v12, v10

    goto/16 :goto_e

    :pswitch_16
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    new-instance v1, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v3, v5, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v5, v3}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v3

    invoke-direct {v1, v3}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    invoke-static {v1}, Ldl;->a(Landroidx/media3/common/util/ParsableByteArray;)Ldl;

    move-result-object v1

    iget-object v3, v1, Ldl;->a:Ljava/util/ArrayList;

    iget v7, v1, Ldl;->b:I

    iput v7, v5, LYW0;->Z:I

    iget-object v1, v1, Ldl;->l:Ljava/lang/String;

    const-string v12, "video/avc"

    goto/16 :goto_13

    :pswitch_17
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const/4 v15, 0x4

    new-array v1, v15, [B

    invoke-virtual {v5, v9}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v3

    const/4 v7, 0x0

    invoke-static {v3, v7, v1, v7, v15}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-static {v1}, Lns0;->u(Ljava/lang/Object;)LgG1;

    move-result-object v1

    move-object v3, v1

    move-object/from16 v12, v37

    goto/16 :goto_e

    :pswitch_18
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    new-instance v1, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v7, v5, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v5, v7}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v7

    invoke-direct {v1, v7}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    const/16 v7, 0x10

    :try_start_0
    invoke-virtual {v1, v7}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianUnsignedInt()J

    move-result-wide v7

    const-wide/32 v18, 0x58564944

    cmp-long v9, v7, v18

    if-nez v9, :cond_5b

    new-instance v1, Landroid/util/Pair;

    const-string v3, "video/divx"
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_1

    const/4 v7, 0x0

    :try_start_1
    invoke-direct {v1, v3, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_1 .. :try_end_1} :catch_0

    :goto_18
    const/4 v3, 0x0

    goto/16 :goto_1a

    :catch_0
    move-object v3, v7

    goto/16 :goto_1b

    :catch_1
    const/4 v3, 0x0

    goto/16 :goto_1b

    :cond_5b
    const-wide/32 v18, 0x33363248

    cmp-long v9, v7, v18

    if-nez v9, :cond_5c

    :try_start_2
    new-instance v1, Landroid/util/Pair;

    const-string v3, "video/3gpp"
    :try_end_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_1

    const/4 v7, 0x0

    :try_start_3
    invoke-direct {v1, v3, v7}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_18

    :cond_5c
    const-wide/32 v18, 0x31435657

    cmp-long v7, v7, v18

    if-nez v7, :cond_60

    :try_start_4
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v3

    add-int/lit8 v3, v3, 0x14

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    :goto_19
    array-length v7, v1

    const/4 v15, 0x4

    sub-int/2addr v7, v15

    if-ge v3, v7, :cond_5f

    aget-byte v7, v1, v3

    if-nez v7, :cond_5d

    add-int/lit8 v7, v3, 0x1

    aget-byte v7, v1, v7

    if-nez v7, :cond_5d

    add-int/lit8 v7, v3, 0x2

    aget-byte v7, v1, v7

    const/4 v8, 0x1

    if-ne v7, v8, :cond_5d

    add-int/lit8 v7, v3, 0x3

    aget-byte v7, v1, v7

    const/16 v8, 0xf

    if-ne v7, v8, :cond_5e

    array-length v7, v1

    invoke-static {v1, v3, v7}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v1

    new-instance v3, Landroid/util/Pair;

    const-string v7, "video/wvc1"

    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-direct {v3, v7, v1}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    move-object v1, v3

    goto :goto_18

    :cond_5d
    const/16 v8, 0xf

    :cond_5e
    add-int/lit8 v3, v3, 0x1

    goto :goto_19

    :cond_5f
    const-string v0, "Failed to find FourCC VC1 initialization data"
    :try_end_4
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_1

    const/4 v3, 0x0

    :try_start_5
    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0
    :try_end_5
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_5 .. :try_end_5} :catch_2

    :try_start_6
    throw v0
    :try_end_6
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_6 .. :try_end_6} :catch_1

    :cond_60
    const-string v1, "Unknown FourCC. Setting mimeType to video/x-unknown"

    invoke-static {v3, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, Landroid/util/Pair;

    const/4 v3, 0x0

    invoke-direct {v1, v12, v3}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    :goto_1a
    iget-object v7, v1, Landroid/util/Pair;->first:Ljava/lang/Object;

    move-object v12, v7

    check-cast v12, Ljava/lang/String;

    iget-object v1, v1, Landroid/util/Pair;->second:Ljava/lang/Object;

    move-object/from16 v27, v1

    check-cast v27, Ljava/util/List;

    move-object v7, v3

    move-object/from16 v3, v27

    goto/16 :goto_14

    :catch_2
    :goto_1b
    const-string v0, "Error parsing FourCC private data"

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :pswitch_19
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "audio/mpeg"

    :goto_1c
    const/4 v1, -0x1

    const/4 v3, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x1000

    goto/16 :goto_22

    :pswitch_1a
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    const-string v12, "audio/mpeg-L2"

    goto :goto_1c

    :pswitch_1b
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    invoke-virtual {v5, v9}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v1

    const-string v3, "Error parsing vorbis codec private"

    const/16 v24, 0x0

    :try_start_7
    aget-byte v7, v1, v24

    const/4 v8, 0x2

    if-ne v7, v8, :cond_66

    const/4 v7, 0x0

    const/4 v8, 0x1

    :goto_1d
    aget-byte v9, v1, v8

    const/16 v12, 0xff

    and-int/2addr v9, v12

    if-ne v9, v12, :cond_61

    add-int/lit16 v7, v7, 0xff

    add-int/lit8 v8, v8, 0x1

    goto :goto_1d

    :cond_61
    add-int/lit8 v8, v8, 0x1

    add-int/2addr v7, v9

    const/4 v9, 0x0

    :goto_1e
    aget-byte v15, v1, v8

    and-int/2addr v15, v12

    if-ne v15, v12, :cond_62

    add-int/lit16 v9, v9, 0xff

    add-int/lit8 v8, v8, 0x1

    goto :goto_1e

    :cond_62
    add-int/lit8 v8, v8, 0x1

    add-int/2addr v9, v15

    aget-byte v12, v1, v8

    const/4 v15, 0x1

    if-ne v12, v15, :cond_65

    new-array v12, v7, [B

    const/4 v15, 0x0

    invoke-static {v1, v8, v12, v15, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr v8, v7

    aget-byte v7, v1, v8

    const/4 v15, 0x3

    if-ne v7, v15, :cond_64

    add-int/2addr v8, v9

    aget-byte v7, v1, v8

    const/4 v9, 0x5

    if-ne v7, v9, :cond_63

    array-length v7, v1

    sub-int/2addr v7, v8

    new-array v7, v7, [B

    array-length v9, v1

    sub-int/2addr v9, v8

    const/4 v15, 0x0

    invoke-static {v1, v8, v7, v15, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    new-instance v1, Ljava/util/ArrayList;

    const/4 v8, 0x2

    invoke-direct {v1, v8}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
    :try_end_7
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_7 .. :try_end_7} :catch_3

    const-string v12, "audio/vorbis"

    const/16 v3, 0x2000

    move v8, v3

    const/4 v7, 0x0

    goto/16 :goto_17

    :catch_3
    const/4 v7, 0x0

    goto :goto_1f

    :cond_63
    const/4 v7, 0x0

    :try_start_8
    invoke-static {v3, v7}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_64
    const/4 v7, 0x0

    invoke-static {v3, v7}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_65
    const/4 v7, 0x0

    invoke-static {v3, v7}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_66
    const/4 v7, 0x0

    invoke-static {v3, v7}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0
    :try_end_8
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_8 .. :try_end_8} :catch_4

    :catch_4
    :goto_1f
    invoke-static {v3, v7}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :pswitch_1c
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    new-instance v1, LWe2;

    invoke-direct {v1}, LWe2;-><init>()V

    iput-object v1, v5, LYW0;->U:LWe2;

    const-string v12, "audio/true-hd"

    goto/16 :goto_11

    :pswitch_1d
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    new-instance v1, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v7, v5, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v5, v7}, LYW0;->a(Ljava/lang/String;)[B

    move-result-object v7

    invoke-direct {v1, v7}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    :try_start_9
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianUnsignedShort()I

    move-result v7

    const/4 v8, 0x1

    if-ne v7, v8, :cond_67

    goto :goto_20

    :cond_67
    const v8, 0xfffe

    if-ne v7, v8, :cond_68

    const/16 v7, 0x18

    invoke-virtual {v1, v7}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v7

    sget-object v9, LZW0;->i0:Ljava/util/UUID;

    invoke-virtual {v9}, Ljava/util/UUID;->getMostSignificantBits()J

    move-result-wide v17

    cmp-long v7, v7, v17

    if-nez v7, :cond_68

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v7

    invoke-virtual {v9}, Ljava/util/UUID;->getLeastSignificantBits()J

    move-result-wide v17
    :try_end_9
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_9 .. :try_end_9} :catch_5

    cmp-long v1, v7, v17

    if-nez v1, :cond_68

    :goto_20
    iget v1, v5, LYW0;->Q:I

    invoke-static {v1}, Landroidx/media3/common/util/Util;->getPcmEncoding(I)I

    move-result v1

    if-nez v1, :cond_55

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v7, "Unsupported PCM bit depth: "

    invoke-direct {v1, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v7, v5, LYW0;->Q:I

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_15

    :cond_68
    const-string v1, "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown"

    invoke-static {v3, v1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_15

    :catch_5
    const-string v0, "Error parsing MS/ACM codec private"

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :pswitch_1e
    move-object/from16 v34, v2

    move-object v2, v7

    move-object/from16 v37, v8

    iget-object v1, v5, LYW0;->k:[B

    if-nez v1, :cond_69

    const/4 v1, 0x0

    goto :goto_21

    :cond_69
    invoke-static {v1}, Ljava/util/Collections;->singletonList(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    :goto_21
    const-string v12, "video/mp4v-es"

    goto/16 :goto_d

    :goto_22
    iget-object v9, v5, LYW0;->O:[B

    if-eqz v9, :cond_6a

    new-instance v9, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v15, v5, LYW0;->O:[B

    invoke-direct {v9, v15}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    invoke-static {v9}, LpV;->a(Landroidx/media3/common/util/ParsableByteArray;)LpV;

    move-result-object v9

    if-eqz v9, :cond_6a

    iget-object v7, v9, LpV;->b:Ljava/lang/String;

    const-string v12, "video/dolby-vision"

    :cond_6a
    iget-boolean v9, v5, LYW0;->W:Z

    iget-boolean v15, v5, LYW0;->V:Z

    if-eqz v15, :cond_6b

    const/4 v15, 0x2

    goto :goto_23

    :cond_6b
    const/4 v15, 0x0

    :goto_23
    or-int/2addr v9, v15

    new-instance v15, Landroidx/media3/common/Format$Builder;

    invoke-direct {v15}, Landroidx/media3/common/Format$Builder;-><init>()V

    invoke-static {v12}, Landroidx/media3/common/MimeTypes;->isAudio(Ljava/lang/String;)Z

    move-result v17

    move-object/from16 v18, v2

    sget-object v2, LZW0;->j0:Ljava/util/Map;

    if-eqz v17, :cond_6c

    iget v6, v5, LYW0;->P:I

    invoke-virtual {v15, v6}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    iget v10, v5, LYW0;->R:I

    invoke-virtual {v6, v10}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v6

    invoke-virtual {v6, v1}, Landroidx/media3/common/Format$Builder;->setPcmEncoding(I)Landroidx/media3/common/Format$Builder;

    const/4 v11, 0x1

    goto/16 :goto_2d

    :cond_6c
    invoke-static {v12}, Landroidx/media3/common/MimeTypes;->isVideo(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_7a

    iget v1, v5, LYW0;->r:I

    if-nez v1, :cond_6f

    iget v1, v5, LYW0;->p:I

    const/4 v6, -0x1

    if-ne v1, v6, :cond_6d

    iget v1, v5, LYW0;->m:I

    :cond_6d
    iput v1, v5, LYW0;->p:I

    iget v1, v5, LYW0;->q:I

    if-ne v1, v6, :cond_6e

    iget v1, v5, LYW0;->n:I

    :cond_6e
    iput v1, v5, LYW0;->q:I

    goto :goto_24

    :cond_6f
    const/4 v6, -0x1

    :goto_24
    iget v1, v5, LYW0;->p:I

    if-eq v1, v6, :cond_70

    iget v10, v5, LYW0;->q:I

    if-eq v10, v6, :cond_70

    iget v6, v5, LYW0;->n:I

    mul-int/2addr v6, v1

    int-to-float v1, v6

    iget v6, v5, LYW0;->m:I

    mul-int/2addr v6, v10

    int-to-float v6, v6

    div-float/2addr v1, v6

    goto :goto_25

    :cond_70
    move/from16 v1, v26

    :goto_25
    iget-boolean v6, v5, LYW0;->y:Z

    if-eqz v6, :cond_73

    iget v6, v5, LYW0;->E:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->F:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->G:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->H:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->I:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->J:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->K:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->L:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->M:F

    cmpl-float v6, v6, v26

    if-eqz v6, :cond_72

    iget v6, v5, LYW0;->N:F

    cmpl-float v6, v6, v26

    if-nez v6, :cond_71

    goto/16 :goto_26

    :cond_71
    const/16 v6, 0x19

    new-array v6, v6, [B

    invoke-static {v6}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v10

    sget-object v11, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v10

    const/4 v11, 0x0

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->E:F

    const v13, 0x47435000    # 50000.0f

    mul-float/2addr v11, v13

    const/high16 v14, 0x3f000000    # 0.5f

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->F:F

    mul-float/2addr v11, v13

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->G:F

    mul-float/2addr v11, v13

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->H:F

    mul-float/2addr v11, v13

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->I:F

    mul-float/2addr v11, v13

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->J:F

    mul-float/2addr v11, v13

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->K:F

    mul-float/2addr v11, v13

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->L:F

    mul-float/2addr v11, v13

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->M:F

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->N:F

    add-float/2addr v11, v14

    float-to-int v11, v11

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->C:I

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget v11, v5, LYW0;->D:I

    int-to-short v11, v11

    invoke-virtual {v10, v11}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    goto :goto_27

    :cond_72
    :goto_26
    const/4 v6, 0x0

    :goto_27
    new-instance v10, Landroidx/media3/common/ColorInfo$Builder;

    invoke-direct {v10}, Landroidx/media3/common/ColorInfo$Builder;-><init>()V

    iget v11, v5, LYW0;->z:I

    invoke-virtual {v10, v11}, Landroidx/media3/common/ColorInfo$Builder;->setColorSpace(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v10

    iget v11, v5, LYW0;->B:I

    invoke-virtual {v10, v11}, Landroidx/media3/common/ColorInfo$Builder;->setColorRange(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v10

    iget v11, v5, LYW0;->A:I

    invoke-virtual {v10, v11}, Landroidx/media3/common/ColorInfo$Builder;->setColorTransfer(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v10

    invoke-virtual {v10, v6}, Landroidx/media3/common/ColorInfo$Builder;->setHdrStaticInfo([B)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v6

    iget v10, v5, LYW0;->o:I

    invoke-virtual {v6, v10}, Landroidx/media3/common/ColorInfo$Builder;->setLumaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v6

    iget v10, v5, LYW0;->o:I

    invoke-virtual {v6, v10}, Landroidx/media3/common/ColorInfo$Builder;->setChromaBitdepth(I)Landroidx/media3/common/ColorInfo$Builder;

    move-result-object v6

    invoke-virtual {v6}, Landroidx/media3/common/ColorInfo$Builder;->build()Landroidx/media3/common/ColorInfo;

    move-result-object v6

    goto :goto_28

    :cond_73
    const/4 v6, 0x0

    :goto_28
    iget-object v10, v5, LYW0;->a:Ljava/lang/String;

    if-eqz v10, :cond_74

    invoke-interface {v2, v10}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_74

    iget-object v10, v5, LYW0;->a:Ljava/lang/String;

    invoke-interface {v2, v10}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    move/from16 v28, v10

    goto :goto_29

    :cond_74
    const/16 v28, -0x1

    :goto_29
    iget v10, v5, LYW0;->s:I

    if-nez v10, :cond_79

    iget v10, v5, LYW0;->t:F

    const/4 v11, 0x0

    invoke-static {v10, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v10

    if-nez v10, :cond_79

    iget v10, v5, LYW0;->u:F

    invoke-static {v10, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v10

    if-nez v10, :cond_79

    iget v10, v5, LYW0;->v:F

    invoke-static {v10, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v10

    if-nez v10, :cond_75

    const/4 v10, 0x0

    goto :goto_2b

    :cond_75
    iget v10, v5, LYW0;->v:F

    const/high16 v11, 0x42b40000    # 90.0f

    invoke-static {v10, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v10

    if-nez v10, :cond_76

    const/16 v10, 0x5a

    goto :goto_2b

    :cond_76
    iget v10, v5, LYW0;->v:F

    const/high16 v11, -0x3ccc0000    # -180.0f

    invoke-static {v10, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v10

    if-eqz v10, :cond_78

    iget v10, v5, LYW0;->v:F

    const/high16 v11, 0x43340000    # 180.0f

    invoke-static {v10, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v10

    if-nez v10, :cond_77

    goto :goto_2a

    :cond_77
    iget v10, v5, LYW0;->v:F

    const/high16 v11, -0x3d4c0000    # -90.0f

    invoke-static {v10, v11}, Ljava/lang/Float;->compare(FF)I

    move-result v10

    if-nez v10, :cond_79

    const/16 v10, 0x10e

    goto :goto_2b

    :cond_78
    :goto_2a
    const/16 v10, 0xb4

    goto :goto_2b

    :cond_79
    move/from16 v10, v28

    :goto_2b
    iget v11, v5, LYW0;->m:I

    invoke-virtual {v15, v11}, Landroidx/media3/common/Format$Builder;->setWidth(I)Landroidx/media3/common/Format$Builder;

    move-result-object v11

    iget v13, v5, LYW0;->n:I

    invoke-virtual {v11, v13}, Landroidx/media3/common/Format$Builder;->setHeight(I)Landroidx/media3/common/Format$Builder;

    move-result-object v11

    invoke-virtual {v11, v1}, Landroidx/media3/common/Format$Builder;->setPixelWidthHeightRatio(F)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1, v10}, Landroidx/media3/common/Format$Builder;->setRotationDegrees(I)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    iget-object v10, v5, LYW0;->w:[B

    invoke-virtual {v1, v10}, Landroidx/media3/common/Format$Builder;->setProjectionData([B)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    iget v10, v5, LYW0;->x:I

    invoke-virtual {v1, v10}, Landroidx/media3/common/Format$Builder;->setStereoMode(I)Landroidx/media3/common/Format$Builder;

    move-result-object v1

    invoke-virtual {v1, v6}, Landroidx/media3/common/Format$Builder;->setColorInfo(Landroidx/media3/common/ColorInfo;)Landroidx/media3/common/Format$Builder;

    const/4 v11, 0x2

    goto :goto_2d

    :cond_7a
    invoke-virtual {v6, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7c

    invoke-virtual {v13, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7c

    invoke-virtual {v14, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7c

    invoke-virtual {v10, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7c

    invoke-virtual {v11, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7c

    move-object/from16 v1, v37

    invoke-virtual {v1, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_7b

    goto :goto_2c

    :cond_7b
    const-string v0, "Unexpected MIME type."

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_7c
    :goto_2c
    const/4 v11, 0x3

    :goto_2d
    iget-object v1, v5, LYW0;->a:Ljava/lang/String;

    if-eqz v1, :cond_7d

    invoke-interface {v2, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7d

    iget-object v1, v5, LYW0;->a:Ljava/lang/String;

    invoke-virtual {v15, v1}, Landroidx/media3/common/Format$Builder;->setLabel(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    :cond_7d
    invoke-virtual {v15, v0}, Landroidx/media3/common/Format$Builder;->setId(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0, v12}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0, v8}, Landroidx/media3/common/Format$Builder;->setMaxInputSize(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v1, v5, LYW0;->X:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0, v9}, Landroidx/media3/common/Format$Builder;->setSelectionFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0, v3}, Landroidx/media3/common/Format$Builder;->setInitializationData(Ljava/util/List;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0, v7}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v1, v5, LYW0;->l:Landroidx/media3/common/DrmInitData;

    invoke-virtual {v0, v1}, Landroidx/media3/common/Format$Builder;->setDrmInitData(Landroidx/media3/common/DrmInitData;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v0

    iget v1, v5, LYW0;->c:I

    move-object/from16 v2, v34

    invoke-interface {v2, v1, v11}, Lr50;->n(II)LYc2;

    move-result-object v1

    iput-object v1, v5, LYW0;->Y:LYc2;

    invoke-interface {v1, v0}, LYc2;->c(Landroidx/media3/common/Format;)V

    iget v0, v5, LYW0;->c:I

    move-object/from16 v2, v18

    invoke-virtual {v2, v0, v5}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto/16 :goto_a

    :goto_2e
    iput-object v3, v4, LZW0;->w:LYW0;

    goto/16 :goto_7

    :cond_7e
    const/4 v3, 0x0

    const-string v0, "CodecId is missing in TrackEntry element"

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_7f
    move-object v2, v7

    iget v0, v4, LZW0;->I:I

    const/4 v1, 0x2

    if-eq v0, v1, :cond_80

    :goto_2f
    goto/16 :goto_7

    :cond_80
    iget v0, v4, LZW0;->O:I

    invoke-virtual {v2, v0}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LYW0;

    iget-object v1, v0, LYW0;->Y:LYc2;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-wide v1, v4, LZW0;->T:J

    cmp-long v1, v1, v17

    if-lez v1, :cond_81

    iget-object v1, v0, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v8, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_81

    iget-object v1, v4, LZW0;->p:Landroidx/media3/common/util/ParsableByteArray;

    const/16 v25, 0x8

    invoke-static/range {v25 .. v25}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v2

    sget-object v3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v2, v3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v2

    iget-wide v5, v4, LZW0;->T:J

    invoke-virtual {v2, v5, v6}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;

    move-result-object v2

    invoke-virtual {v2}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    :cond_81
    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_30
    iget v3, v4, LZW0;->M:I

    if-ge v1, v3, :cond_82

    iget-object v3, v4, LZW0;->N:[I

    aget v3, v3, v1

    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_30

    :cond_82
    const/4 v1, 0x0

    :goto_31
    iget v3, v4, LZW0;->M:I

    if-ge v1, v3, :cond_84

    iget-wide v5, v4, LZW0;->J:J

    iget v3, v0, LYW0;->e:I

    mul-int/2addr v3, v1

    const/16 v7, 0x3e8

    div-int/2addr v3, v7

    int-to-long v7, v3

    add-long v32, v5, v7

    iget v3, v4, LZW0;->Q:I

    if-nez v1, :cond_83

    iget-boolean v5, v4, LZW0;->S:Z

    if-nez v5, :cond_83

    or-int/lit8 v3, v3, 0x1

    :cond_83
    move/from16 v34, v3

    iget-object v3, v4, LZW0;->N:[I

    aget v35, v3, v1

    sub-int v36, v2, v35

    move-object/from16 v31, v0

    move-object/from16 v30, v4

    invoke-virtual/range {v30 .. v36}, LZW0;->g(LYW0;JIII)V

    add-int/lit8 v1, v1, 0x1

    move/from16 v2, v36

    goto :goto_31

    :cond_84
    const/4 v0, 0x0

    iput v0, v4, LZW0;->I:I

    :goto_32
    move-object/from16 v1, p1

    move v15, v0

    :goto_33
    const/4 v5, 0x1

    goto/16 :goto_4a

    :cond_85
    const/4 v0, 0x0

    iget v1, v7, LdO;->b:I

    const v2, 0x1f43b675

    if-nez v1, :cond_8d

    move-object/from16 v1, p1

    const/4 v4, 0x4

    const/4 v5, 0x1

    invoke-virtual {v8, v1, v5, v0, v4}, LSl2;->h(Lp50;ZZI)J

    move-result-wide v30

    const-wide/16 v5, -0x2

    cmp-long v5, v30, v5

    if-nez v5, :cond_8b

    iget-object v5, v7, LdO;->d:Ljava/lang/Cloneable;

    check-cast v5, [B

    invoke-interface {v1}, Lp50;->b()V

    :goto_34
    invoke-interface {v1, v0, v5, v4}, Lp50;->d(I[BI)V

    aget-byte v4, v5, v0

    const/4 v0, 0x0

    :goto_35
    const/16 v6, 0x8

    if-ge v0, v6, :cond_87

    sget-object v6, LSl2;->d:[J

    aget-wide v30, v6, v0

    int-to-long v10, v4

    and-long v10, v30, v10

    cmp-long v10, v10, v17

    if-eqz v10, :cond_86

    add-int/lit8 v0, v0, 0x1

    :goto_36
    const/4 v4, -0x1

    goto :goto_37

    :cond_86
    add-int/lit8 v0, v0, 0x1

    const/16 v10, 0x4dbb

    const v11, 0x1654ae6b

    goto :goto_35

    :cond_87
    const/4 v0, -0x1

    goto :goto_36

    :goto_37
    if-eq v0, v4, :cond_8a

    const/4 v4, 0x4

    if-gt v0, v4, :cond_8a

    const/4 v11, 0x0

    invoke-static {v0, v5, v11}, LSl2;->a(I[BZ)J

    move-result-wide v12

    long-to-int v11, v12

    iget-object v12, v7, LdO;->g:Ljava/lang/Object;

    check-cast v12, LT41;

    iget-object v12, v12, LT41;->b:Ljava/lang/Object;

    if-eq v11, v15, :cond_89

    if-eq v11, v2, :cond_89

    if-eq v11, v14, :cond_89

    const v10, 0x1654ae6b

    if-ne v11, v10, :cond_88

    goto :goto_39

    :cond_88
    :goto_38
    const/4 v0, 0x1

    goto :goto_3b

    :cond_89
    :goto_39
    invoke-interface {v1, v0}, Lp50;->i(I)V

    int-to-long v10, v11

    :goto_3a
    const/4 v0, 0x1

    goto :goto_3c

    :cond_8a
    const v10, 0x1654ae6b

    goto :goto_38

    :goto_3b
    invoke-interface {v1, v0}, Lp50;->i(I)V

    move v11, v10

    const/4 v0, 0x0

    const/4 v4, 0x4

    const/16 v10, 0x4dbb

    const/16 v13, 0xae

    goto :goto_34

    :cond_8b
    move-wide/from16 v10, v30

    goto :goto_3a

    :goto_3c
    cmp-long v5, v10, v20

    if-nez v5, :cond_8c

    const/4 v5, 0x0

    const/4 v15, 0x0

    goto/16 :goto_4a

    :cond_8c
    long-to-int v5, v10

    iput v5, v7, LdO;->c:I

    iput v0, v7, LdO;->b:I

    goto :goto_3d

    :cond_8d
    move-object/from16 v1, p1

    const/4 v0, 0x1

    :goto_3d
    iget v5, v7, LdO;->b:I

    if-ne v5, v0, :cond_8e

    const/16 v5, 0x8

    const/4 v15, 0x0

    invoke-virtual {v8, v1, v15, v0, v5}, LSl2;->h(Lp50;ZZI)J

    move-result-wide v10

    iput-wide v10, v7, LdO;->a:J

    const/4 v0, 0x2

    iput v0, v7, LdO;->b:I

    :cond_8e
    iget-object v0, v7, LdO;->g:Ljava/lang/Object;

    check-cast v0, LT41;

    iget v5, v7, LdO;->c:I

    iget-object v10, v0, LT41;->b:Ljava/lang/Object;

    sparse-switch v5, :sswitch_data_2

    const/4 v10, 0x0

    goto :goto_3e

    :sswitch_42
    const/4 v10, 0x5

    goto :goto_3e

    :sswitch_43
    const/4 v10, 0x4

    goto :goto_3e

    :sswitch_44
    const/4 v10, 0x1

    goto :goto_3e

    :sswitch_45
    const/4 v10, 0x3

    goto :goto_3e

    :sswitch_46
    const/4 v10, 0x2

    :goto_3e
    if-eqz v10, :cond_b3

    const/4 v15, 0x1

    if-eq v10, v15, :cond_a2

    const-wide/16 v2, 0x8

    const/4 v8, 0x2

    if-eq v10, v8, :cond_a0

    const/4 v15, 0x3

    if-eq v10, v15, :cond_96

    const/4 v15, 0x4

    if-eq v10, v15, :cond_95

    const/4 v9, 0x5

    if-ne v10, v9, :cond_94

    iget-wide v8, v7, LdO;->a:J

    const-wide/16 v10, 0x4

    cmp-long v4, v8, v10

    if-eqz v4, :cond_90

    cmp-long v2, v8, v2

    if-nez v2, :cond_8f

    goto :goto_3f

    :cond_8f
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid float size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v7, LdO;->a:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_90
    :goto_3f
    long-to-int v2, v8

    invoke-virtual {v7, v1, v2}, LdO;->d(Lp50;I)J

    move-result-wide v3

    const/4 v15, 0x4

    if-ne v2, v15, :cond_91

    long-to-int v2, v3

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    float-to-double v2, v2

    goto :goto_40

    :cond_91
    invoke-static {v3, v4}, Ljava/lang/Double;->longBitsToDouble(J)D

    move-result-wide v2

    :goto_40
    iget-object v0, v0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LZW0;

    const/16 v4, 0xb5

    if-eq v5, v4, :cond_93

    const/16 v4, 0x4489

    if-eq v5, v4, :cond_92

    packed-switch v5, :pswitch_data_2

    packed-switch v5, :pswitch_data_3

    :goto_41
    const/4 v15, 0x0

    goto/16 :goto_42

    :pswitch_1f
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->v:F

    goto :goto_41

    :pswitch_20
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->u:F

    goto :goto_41

    :pswitch_21
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->t:F

    goto :goto_41

    :pswitch_22
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->N:F

    goto :goto_41

    :pswitch_23
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->M:F

    goto :goto_41

    :pswitch_24
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->L:F

    goto :goto_41

    :pswitch_25
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->K:F

    goto :goto_41

    :pswitch_26
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->J:F

    goto :goto_41

    :pswitch_27
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->I:F

    goto :goto_41

    :pswitch_28
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->H:F

    goto :goto_41

    :pswitch_29
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->G:F

    goto :goto_41

    :pswitch_2a
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->F:F

    goto :goto_41

    :pswitch_2b
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-float v2, v2

    iput v2, v0, LYW0;->E:F

    goto :goto_41

    :cond_92
    double-to-long v2, v2

    iput-wide v2, v0, LZW0;->u:J

    goto :goto_41

    :cond_93
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    double-to-int v2, v2

    iput v2, v0, LYW0;->R:I

    goto/16 :goto_41

    :goto_42
    iput v15, v7, LdO;->b:I

    goto/16 :goto_33

    :cond_94
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid element type "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_95
    iget-wide v2, v7, LdO;->a:J

    long-to-int v2, v2

    invoke-virtual {v0, v5, v2, v1}, LT41;->l(IILp50;)V

    const/4 v15, 0x0

    iput v15, v7, LdO;->b:I

    goto/16 :goto_33

    :cond_96
    const/4 v15, 0x0

    iget-wide v2, v7, LdO;->a:J

    const-wide/32 v8, 0x7fffffff

    cmp-long v4, v2, v8

    if-gtz v4, :cond_9f

    long-to-int v2, v2

    if-nez v2, :cond_97

    const-string v2, ""

    goto :goto_44

    :cond_97
    new-array v3, v2, [B

    invoke-interface {v1, v3, v15, v2}, Lp50;->readFully([BII)V

    :goto_43
    if-lez v2, :cond_98

    add-int/lit8 v4, v2, -0x1

    aget-byte v4, v3, v4

    if-nez v4, :cond_98

    add-int/lit8 v2, v2, -0x1

    goto :goto_43

    :cond_98
    new-instance v4, Ljava/lang/String;

    const/4 v15, 0x0

    invoke-direct {v4, v3, v15, v2}, Ljava/lang/String;-><init>([BII)V

    move-object v2, v4

    :goto_44
    iget-object v0, v0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LZW0;

    const/16 v3, 0x86

    if-eq v5, v3, :cond_9e

    const/16 v3, 0x4282

    if-eq v5, v3, :cond_9c

    const/16 v3, 0x536e

    if-eq v5, v3, :cond_9b

    const v3, 0x22b59c

    if-eq v5, v3, :cond_99

    goto :goto_45

    :cond_99
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    iput-object v2, v0, LYW0;->X:Ljava/lang/String;

    :cond_9a
    :goto_45
    const/4 v15, 0x0

    goto :goto_46

    :cond_9b
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    iput-object v2, v0, LYW0;->a:Ljava/lang/String;

    goto :goto_45

    :cond_9c
    const-string v0, "webm"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_9a

    const-string v0, "matroska"

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_9d

    goto :goto_45

    :cond_9d
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DocType "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " not supported"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_9e
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    iput-object v2, v0, LYW0;->b:Ljava/lang/String;

    goto :goto_45

    :goto_46
    iput v15, v7, LdO;->b:I

    goto/16 :goto_33

    :cond_9f
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "String element size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v7, LdO;->a:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_a0
    iget-wide v8, v7, LdO;->a:J

    cmp-long v2, v8, v2

    if-gtz v2, :cond_a1

    long-to-int v2, v8

    invoke-virtual {v7, v1, v2}, LdO;->d(Lp50;I)J

    move-result-wide v2

    invoke-virtual {v0, v5, v2, v3}, LT41;->s(IJ)V

    const/4 v15, 0x0

    iput v15, v7, LdO;->b:I

    goto/16 :goto_33

    :cond_a1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Invalid integer size: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, v7, LdO;->a:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_a2
    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v10

    iget-wide v12, v7, LdO;->a:J

    add-long/2addr v12, v10

    new-instance v0, LcO;

    iget v5, v7, LdO;->c:I

    invoke-direct {v0, v5, v12, v13}, LcO;-><init>(IJ)V

    invoke-virtual {v9, v0}, Ljava/util/ArrayDeque;->push(Ljava/lang/Object;)V

    iget-object v0, v7, LdO;->g:Ljava/lang/Object;

    check-cast v0, LT41;

    iget v5, v7, LdO;->c:I

    iget-wide v8, v7, LdO;->a:J

    iget-object v0, v0, LT41;->b:Ljava/lang/Object;

    check-cast v0, LZW0;

    iget-object v12, v0, LZW0;->d0:Lr50;

    invoke-static {v12}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    if-eq v5, v3, :cond_af

    const/16 v4, 0xae

    if-eq v5, v4, :cond_ae

    const/16 v3, 0xbb

    if-eq v5, v3, :cond_ad

    const/16 v6, 0x4dbb

    if-eq v5, v6, :cond_ac

    const/16 v3, 0x5035

    if-eq v5, v3, :cond_ab

    const/16 v3, 0x55d0

    if-eq v5, v3, :cond_aa

    const v3, 0x18538067

    if-eq v5, v3, :cond_a7

    if-eq v5, v14, :cond_a6

    if-eq v5, v2, :cond_a3

    goto :goto_47

    :cond_a3
    iget-boolean v2, v0, LZW0;->x:Z

    if-nez v2, :cond_a4

    iget-boolean v2, v0, LZW0;->d:Z

    if-eqz v2, :cond_a5

    iget-wide v2, v0, LZW0;->B:J

    cmp-long v2, v2, v20

    if-eqz v2, :cond_a5

    const/4 v15, 0x1

    iput-boolean v15, v0, LZW0;->A:Z

    :cond_a4
    :goto_47
    const/4 v15, 0x0

    goto/16 :goto_49

    :cond_a5
    const/4 v15, 0x1

    iget-object v2, v0, LZW0;->d0:Lr50;

    new-instance v3, Lgl;

    iget-wide v4, v0, LZW0;->v:J

    invoke-direct {v3, v4, v5}, Lgl;-><init>(J)V

    invoke-interface {v2, v3}, Lr50;->h(LVO1;)V

    iput-boolean v15, v0, LZW0;->x:Z

    goto :goto_47

    :cond_a6
    new-instance v2, Landroidx/media3/common/util/LongArray;

    invoke-direct {v2}, Landroidx/media3/common/util/LongArray;-><init>()V

    iput-object v2, v0, LZW0;->E:Landroidx/media3/common/util/LongArray;

    new-instance v2, Landroidx/media3/common/util/LongArray;

    invoke-direct {v2}, Landroidx/media3/common/util/LongArray;-><init>()V

    iput-object v2, v0, LZW0;->F:Landroidx/media3/common/util/LongArray;

    goto :goto_47

    :cond_a7
    iget-wide v2, v0, LZW0;->s:J

    cmp-long v4, v2, v20

    if-eqz v4, :cond_a9

    cmp-long v2, v2, v10

    if-nez v2, :cond_a8

    goto :goto_48

    :cond_a8
    const-string v0, "Multiple Segment elements not supported"

    const/4 v3, 0x0

    invoke-static {v0, v3}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v0

    throw v0

    :cond_a9
    :goto_48
    iput-wide v10, v0, LZW0;->s:J

    iput-wide v8, v0, LZW0;->r:J

    goto :goto_47

    :cond_aa
    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    const/4 v15, 0x1

    iput-boolean v15, v0, LYW0;->y:Z

    goto :goto_47

    :cond_ab
    const/4 v15, 0x1

    invoke-virtual {v0, v5}, LZW0;->f(I)V

    iget-object v0, v0, LZW0;->w:LYW0;

    iput-boolean v15, v0, LYW0;->h:Z

    goto :goto_47

    :cond_ac
    const/4 v4, -0x1

    iput v4, v0, LZW0;->y:I

    move-wide/from16 v2, v20

    iput-wide v2, v0, LZW0;->z:J

    goto :goto_47

    :cond_ad
    const/4 v15, 0x0

    iput-boolean v15, v0, LZW0;->G:Z

    goto :goto_49

    :cond_ae
    const/4 v4, -0x1

    const/4 v15, 0x0

    new-instance v2, LYW0;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput v4, v2, LYW0;->m:I

    iput v4, v2, LYW0;->n:I

    iput v4, v2, LYW0;->o:I

    iput v4, v2, LYW0;->p:I

    iput v4, v2, LYW0;->q:I

    iput v15, v2, LYW0;->r:I

    iput v4, v2, LYW0;->s:I

    const/4 v11, 0x0

    iput v11, v2, LYW0;->t:F

    iput v11, v2, LYW0;->u:F

    iput v11, v2, LYW0;->v:F

    const/4 v3, 0x0

    iput-object v3, v2, LYW0;->w:[B

    iput v4, v2, LYW0;->x:I

    iput-boolean v15, v2, LYW0;->y:Z

    iput v4, v2, LYW0;->z:I

    iput v4, v2, LYW0;->A:I

    iput v4, v2, LYW0;->B:I

    const/16 v3, 0x3e8

    iput v3, v2, LYW0;->C:I

    const/16 v3, 0xc8

    iput v3, v2, LYW0;->D:I

    move/from16 v3, v26

    iput v3, v2, LYW0;->E:F

    iput v3, v2, LYW0;->F:F

    iput v3, v2, LYW0;->G:F

    iput v3, v2, LYW0;->H:F

    iput v3, v2, LYW0;->I:F

    iput v3, v2, LYW0;->J:F

    iput v3, v2, LYW0;->K:F

    iput v3, v2, LYW0;->L:F

    iput v3, v2, LYW0;->M:F

    iput v3, v2, LYW0;->N:F

    const/4 v15, 0x1

    iput v15, v2, LYW0;->P:I

    const/4 v4, -0x1

    iput v4, v2, LYW0;->Q:I

    const/16 v3, 0x1f40

    iput v3, v2, LYW0;->R:I

    move-wide/from16 v3, v17

    iput-wide v3, v2, LYW0;->S:J

    iput-wide v3, v2, LYW0;->T:J

    iput-boolean v15, v2, LYW0;->W:Z

    const-string v3, "eng"

    iput-object v3, v2, LYW0;->X:Ljava/lang/String;

    iput-object v2, v0, LZW0;->w:LYW0;

    goto/16 :goto_47

    :cond_af
    move-wide/from16 v3, v17

    const/4 v15, 0x0

    iput-boolean v15, v0, LZW0;->S:Z

    iput-wide v3, v0, LZW0;->T:J

    :goto_49
    iput v15, v7, LdO;->b:I

    goto/16 :goto_33

    :goto_4a
    if-eqz v5, :cond_b1

    invoke-interface {v1}, Lp50;->getPosition()J

    move-result-wide v2

    move-object/from16 v0, p0

    iget-boolean v4, v0, LZW0;->A:Z

    if-eqz v4, :cond_b0

    iput-wide v2, v0, LZW0;->C:J

    iget-wide v1, v0, LZW0;->B:J

    move-object/from16 v3, p2

    iput-wide v1, v3, LE80;->a:J

    iput-boolean v15, v0, LZW0;->A:Z

    const/16 v29, 0x1

    return v29

    :cond_b0
    move-object/from16 v3, p2

    const/16 v29, 0x1

    iget-boolean v2, v0, LZW0;->x:Z

    if-eqz v2, :cond_b2

    iget-wide v6, v0, LZW0;->C:J

    const-wide/16 v8, -0x1

    cmp-long v2, v6, v8

    if-eqz v2, :cond_b2

    iput-wide v6, v3, LE80;->a:J

    iput-wide v8, v0, LZW0;->C:J

    return v29

    :cond_b1
    const/16 v29, 0x1

    move-object/from16 v0, p0

    move-object/from16 v3, p2

    :cond_b2
    const/4 v3, 0x0

    goto/16 :goto_0

    :cond_b3
    move-object/from16 v0, p0

    move-object/from16 v3, p2

    const/16 v29, 0x1

    iget-wide v4, v7, LdO;->a:J

    long-to-int v2, v4

    invoke-interface {v1, v2}, Lp50;->i(I)V

    const/4 v15, 0x0

    iput v15, v7, LdO;->b:I

    move v3, v15

    const/4 v6, -0x1

    goto/16 :goto_1

    :cond_b4
    if-nez v5, :cond_b7

    const/4 v3, 0x0

    :goto_4b
    iget-object v1, v0, LZW0;->c:Landroid/util/SparseArray;

    invoke-virtual {v1}, Landroid/util/SparseArray;->size()I

    move-result v2

    if-ge v3, v2, :cond_b6

    invoke-virtual {v1, v3}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LYW0;

    iget-object v2, v1, LYW0;->Y:LYc2;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, v1, LYW0;->U:LWe2;

    if-eqz v2, :cond_b5

    iget-object v4, v1, LYW0;->Y:LYc2;

    iget-object v1, v1, LYW0;->j:LXc2;

    invoke-virtual {v2, v4, v1}, LWe2;->a(LYc2;LXc2;)V

    :cond_b5
    add-int/lit8 v3, v3, 0x1

    goto :goto_4b

    :cond_b6
    const/16 v28, -0x1

    return v28

    :cond_b7
    const/16 v24, 0x0

    return v24

    :sswitch_data_0
    .sparse-switch
        -0x7ce7f5de -> :sswitch_20
        -0x7ce7f3b0 -> :sswitch_1f
        -0x76567dc0 -> :sswitch_1e
        -0x6a615338 -> :sswitch_1d
        -0x672350af -> :sswitch_1c
        -0x585f4fce -> :sswitch_1b
        -0x585f4fcd -> :sswitch_1a
        -0x51dc40b2 -> :sswitch_19
        -0x37a9c464 -> :sswitch_18
        -0x2016c535 -> :sswitch_17
        -0x2016c4e5 -> :sswitch_16
        -0x19552dbd -> :sswitch_15
        -0x1538b2ba -> :sswitch_14
        0x3c02325 -> :sswitch_13
        0x3c02353 -> :sswitch_12
        0x3c030c5 -> :sswitch_11
        0x4e81333 -> :sswitch_10
        0x4e86155 -> :sswitch_f
        0x4e86156 -> :sswitch_e
        0x5e8da3e -> :sswitch_d
        0x1a8350d6 -> :sswitch_c
        0x2056f406 -> :sswitch_b
        0x25e26ee2 -> :sswitch_a
        0x2b45174d -> :sswitch_9
        0x2b453ce4 -> :sswitch_8
        0x2c0618eb -> :sswitch_7
        0x32fdf009 -> :sswitch_6
        0x3e4ca2d8 -> :sswitch_5
        0x54c61e47 -> :sswitch_4
        0x6bd6c624 -> :sswitch_3
        0x7446132a -> :sswitch_2
        0x7446b0a6 -> :sswitch_1
        0x744ad97d -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
        :pswitch_0
    .end packed-switch

    :sswitch_data_1
    .sparse-switch
        -0x7ce7f5de -> :sswitch_41
        -0x7ce7f3b0 -> :sswitch_40
        -0x76567dc0 -> :sswitch_3f
        -0x6a615338 -> :sswitch_3e
        -0x672350af -> :sswitch_3d
        -0x585f4fce -> :sswitch_3c
        -0x585f4fcd -> :sswitch_3b
        -0x51dc40b2 -> :sswitch_3a
        -0x37a9c464 -> :sswitch_39
        -0x2016c535 -> :sswitch_38
        -0x2016c4e5 -> :sswitch_37
        -0x19552dbd -> :sswitch_36
        -0x1538b2ba -> :sswitch_35
        0x3c02325 -> :sswitch_34
        0x3c02353 -> :sswitch_33
        0x3c030c5 -> :sswitch_32
        0x4e81333 -> :sswitch_31
        0x4e86155 -> :sswitch_30
        0x4e86156 -> :sswitch_2f
        0x5e8da3e -> :sswitch_2e
        0x1a8350d6 -> :sswitch_2d
        0x2056f406 -> :sswitch_2c
        0x25e26ee2 -> :sswitch_2b
        0x2b45174d -> :sswitch_2a
        0x2b453ce4 -> :sswitch_29
        0x2c0618eb -> :sswitch_28
        0x32fdf009 -> :sswitch_27
        0x3e4ca2d8 -> :sswitch_26
        0x54c61e47 -> :sswitch_25
        0x6bd6c624 -> :sswitch_24
        0x7446132a -> :sswitch_23
        0x7446b0a6 -> :sswitch_22
        0x744ad97d -> :sswitch_21
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_1e
        :pswitch_1e
        :pswitch_1d
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_1e
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_11
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch

    :sswitch_data_2
    .sparse-switch
        0x83 -> :sswitch_46
        0x86 -> :sswitch_45
        0x88 -> :sswitch_46
        0x9b -> :sswitch_46
        0x9f -> :sswitch_46
        0xa0 -> :sswitch_44
        0xa1 -> :sswitch_43
        0xa3 -> :sswitch_43
        0xa5 -> :sswitch_43
        0xa6 -> :sswitch_44
        0xae -> :sswitch_44
        0xb0 -> :sswitch_46
        0xb3 -> :sswitch_46
        0xb5 -> :sswitch_42
        0xb7 -> :sswitch_44
        0xba -> :sswitch_46
        0xbb -> :sswitch_44
        0xd7 -> :sswitch_46
        0xe0 -> :sswitch_44
        0xe1 -> :sswitch_44
        0xe7 -> :sswitch_46
        0xee -> :sswitch_46
        0xf1 -> :sswitch_46
        0xfb -> :sswitch_46
        0x41e4 -> :sswitch_44
        0x41e7 -> :sswitch_46
        0x41ed -> :sswitch_43
        0x4254 -> :sswitch_46
        0x4255 -> :sswitch_43
        0x4282 -> :sswitch_45
        0x4285 -> :sswitch_46
        0x42f7 -> :sswitch_46
        0x4489 -> :sswitch_42
        0x47e1 -> :sswitch_46
        0x47e2 -> :sswitch_43
        0x47e7 -> :sswitch_44
        0x47e8 -> :sswitch_46
        0x4dbb -> :sswitch_44
        0x5031 -> :sswitch_46
        0x5032 -> :sswitch_46
        0x5034 -> :sswitch_44
        0x5035 -> :sswitch_44
        0x536e -> :sswitch_45
        0x53ab -> :sswitch_43
        0x53ac -> :sswitch_46
        0x53b8 -> :sswitch_46
        0x54b0 -> :sswitch_46
        0x54b2 -> :sswitch_46
        0x54ba -> :sswitch_46
        0x55aa -> :sswitch_46
        0x55b0 -> :sswitch_44
        0x55b2 -> :sswitch_46
        0x55b9 -> :sswitch_46
        0x55ba -> :sswitch_46
        0x55bb -> :sswitch_46
        0x55bc -> :sswitch_46
        0x55bd -> :sswitch_46
        0x55d0 -> :sswitch_44
        0x55d1 -> :sswitch_42
        0x55d2 -> :sswitch_42
        0x55d3 -> :sswitch_42
        0x55d4 -> :sswitch_42
        0x55d5 -> :sswitch_42
        0x55d6 -> :sswitch_42
        0x55d7 -> :sswitch_42
        0x55d8 -> :sswitch_42
        0x55d9 -> :sswitch_42
        0x55da -> :sswitch_42
        0x55ee -> :sswitch_46
        0x56aa -> :sswitch_46
        0x56bb -> :sswitch_46
        0x6240 -> :sswitch_44
        0x6264 -> :sswitch_46
        0x63a2 -> :sswitch_43
        0x6d80 -> :sswitch_44
        0x75a1 -> :sswitch_44
        0x75a2 -> :sswitch_46
        0x7670 -> :sswitch_44
        0x7671 -> :sswitch_46
        0x7672 -> :sswitch_43
        0x7673 -> :sswitch_42
        0x7674 -> :sswitch_42
        0x7675 -> :sswitch_42
        0x22b59c -> :sswitch_45
        0x23e383 -> :sswitch_46
        0x2ad7b1 -> :sswitch_46
        0x114d9b74 -> :sswitch_44
        0x1549a966 -> :sswitch_44
        0x1654ae6b -> :sswitch_44
        0x18538067 -> :sswitch_44
        0x1a45dfa3 -> :sswitch_44
        0x1c53bb6b -> :sswitch_44
        0x1f43b675 -> :sswitch_44
    .end sparse-switch

    :pswitch_data_2
    .packed-switch 0x55d1
        :pswitch_2b
        :pswitch_2a
        :pswitch_29
        :pswitch_28
        :pswitch_27
        :pswitch_26
        :pswitch_25
        :pswitch_24
        :pswitch_23
        :pswitch_22
    .end packed-switch

    :pswitch_data_3
    .packed-switch 0x7673
        :pswitch_21
        :pswitch_20
        :pswitch_1f
    .end packed-switch
.end method

.method public final b(Lp50;)Z
    .locals 16

    new-instance v0, Ldm;

    const/16 v1, 0x11

    invoke-direct {v0, v1}, Ldm;-><init>(I)V

    iget-object v1, v0, Ldm;->c:Ljava/lang/Object;

    check-cast v1, Landroidx/media3/common/util/ParsableByteArray;

    move-object/from16 v2, p1

    check-cast v2, LiO;

    iget-wide v3, v2, LiO;->c:J

    const-wide/16 v5, -0x1

    cmp-long v5, v3, v5

    const-wide/16 v6, 0x400

    if-eqz v5, :cond_1

    cmp-long v8, v3, v6

    if-lez v8, :cond_0

    goto :goto_0

    :cond_0
    move-wide v6, v3

    :cond_1
    :goto_0
    long-to-int v6, v6

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    const/4 v8, 0x0

    const/4 v9, 0x4

    invoke-virtual {v2, v7, v8, v9, v8}, LiO;->a([BIIZ)Z

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v10

    iput v9, v0, Ldm;->b:I

    :goto_1
    const-wide/32 v12, 0x1a45dfa3

    cmp-long v7, v10, v12

    const/4 v9, 0x1

    if-eqz v7, :cond_3

    iget v7, v0, Ldm;->b:I

    add-int/2addr v7, v9

    iput v7, v0, Ldm;->b:I

    if-ne v7, v6, :cond_2

    goto :goto_3

    :cond_2
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    invoke-virtual {v2, v7, v8, v9, v8}, LiO;->a([BIIZ)Z

    const/16 v7, 0x8

    shl-long v9, v10, v7

    const-wide/16 v11, -0x100

    and-long/2addr v9, v11

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v7

    aget-byte v7, v7, v8

    and-int/lit16 v7, v7, 0xff

    int-to-long v11, v7

    or-long v10, v9, v11

    goto :goto_1

    :cond_3
    invoke-virtual {v0, v2}, Ldm;->A(LiO;)J

    move-result-wide v6

    iget v1, v0, Ldm;->b:I

    int-to-long v10, v1

    const-wide/high16 v12, -0x8000000000000000L

    cmp-long v1, v6, v12

    if-eqz v1, :cond_8

    if-eqz v5, :cond_4

    add-long v14, v10, v6

    cmp-long v1, v14, v3

    if-ltz v1, :cond_4

    goto :goto_3

    :cond_4
    :goto_2
    iget v1, v0, Ldm;->b:I

    int-to-long v3, v1

    add-long v14, v10, v6

    cmp-long v1, v3, v14

    if-gez v1, :cond_7

    invoke-virtual {v0, v2}, Ldm;->A(LiO;)J

    move-result-wide v3

    cmp-long v1, v3, v12

    if-nez v1, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v0, v2}, Ldm;->A(LiO;)J

    move-result-wide v3

    const-wide/16 v14, 0x0

    cmp-long v1, v3, v14

    if-ltz v1, :cond_8

    const-wide/32 v14, 0x7fffffff

    cmp-long v5, v3, v14

    if-lez v5, :cond_6

    goto :goto_3

    :cond_6
    if-eqz v1, :cond_4

    long-to-int v1, v3

    invoke-virtual {v2, v1, v8}, LiO;->j(IZ)Z

    iget v3, v0, Ldm;->b:I

    add-int/2addr v3, v1

    iput v3, v0, Ldm;->b:I

    goto :goto_2

    :cond_7
    if-nez v1, :cond_8

    return v9

    :cond_8
    :goto_3
    return v8
.end method

.method public final c(JJ)V
    .locals 0

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, LZW0;->D:J

    const/4 p1, 0x0

    iput p1, p0, LZW0;->I:I

    iget-object p2, p0, LZW0;->a:LdO;

    iput p1, p2, LdO;->b:I

    iget-object p3, p2, LdO;->e:Ljava/lang/Cloneable;

    check-cast p3, Ljava/util/ArrayDeque;

    invoke-virtual {p3}, Ljava/util/ArrayDeque;->clear()V

    iget-object p2, p2, LdO;->f:Ljava/lang/Object;

    check-cast p2, LSl2;

    iput p1, p2, LSl2;->a:I

    iput p1, p2, LSl2;->b:I

    iget-object p2, p0, LZW0;->b:LSl2;

    iput p1, p2, LSl2;->a:I

    iput p1, p2, LSl2;->b:I

    invoke-virtual {p0}, LZW0;->k()V

    move p2, p1

    :goto_0
    iget-object p3, p0, LZW0;->c:Landroid/util/SparseArray;

    invoke-virtual {p3}, Landroid/util/SparseArray;->size()I

    move-result p4

    if-ge p2, p4, :cond_1

    invoke-virtual {p3, p2}, Landroid/util/SparseArray;->valueAt(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LYW0;

    iget-object p3, p3, LYW0;->U:LWe2;

    if-eqz p3, :cond_0

    iput-boolean p1, p3, LWe2;->b:Z

    iput p1, p3, LWe2;->c:I

    :cond_0
    add-int/lit8 p2, p2, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method

.method public final d(I)V
    .locals 2

    iget-object v0, p0, LZW0;->E:Landroidx/media3/common/util/LongArray;

    if-eqz v0, :cond_0

    iget-object v0, p0, LZW0;->F:Landroidx/media3/common/util/LongArray;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Element "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " must be in a Cues"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1
.end method

.method public final f(I)V
    .locals 2

    iget-object v0, p0, LZW0;->w:LYW0;

    if-eqz v0, :cond_0

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Element "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, " must be in a TrackEntry"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    invoke-static {p1, v0}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1
.end method

.method public final g(LYW0;JIII)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    iget-object v2, v1, LYW0;->U:LWe2;

    const/4 v9, 0x1

    if-eqz v2, :cond_0

    move-object v3, v2

    iget-object v2, v1, LYW0;->Y:LYc2;

    iget-object v8, v1, LYW0;->j:LXc2;

    move/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p6

    move-object v1, v3

    move-wide/from16 v3, p2

    invoke-virtual/range {v1 .. v8}, LWe2;->b(LYc2;JIIILXc2;)V

    goto/16 :goto_7

    :cond_0
    iget-object v2, v1, LYW0;->b:Ljava/lang/String;

    const-string v3, "S_TEXT/UTF8"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v4, 0x2

    const-string v5, "S_TEXT/WEBVTT"

    const-string v6, "S_TEXT/ASS"

    const/4 v7, 0x0

    if-nez v2, :cond_1

    iget-object v2, v1, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v6, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    iget-object v2, v1, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    :cond_1
    iget v2, v0, LZW0;->M:I

    const-string v8, "MatroskaExtractor"

    if-le v2, v9, :cond_2

    const-string v2, "Skipping subtitle sample in laced block."

    invoke-static {v8, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_2
    iget-wide v10, v0, LZW0;->K:J

    const-wide v12, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, v10, v12

    if-nez v2, :cond_4

    const-string v2, "Skipping subtitle sample with no duration."

    invoke-static {v8, v2}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_3
    :goto_0
    move/from16 v2, p5

    goto/16 :goto_5

    :cond_4
    iget-object v2, v1, LYW0;->b:Ljava/lang/String;

    iget-object v8, v0, LZW0;->m:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v13

    const/4 v14, -0x1

    sparse-switch v13, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_5

    goto :goto_1

    :cond_5
    move v14, v4

    goto :goto_1

    :sswitch_1
    invoke-virtual {v2, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_6

    goto :goto_1

    :cond_6
    move v14, v9

    goto :goto_1

    :sswitch_2
    invoke-virtual {v2, v6}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_7

    goto :goto_1

    :cond_7
    move v14, v7

    :goto_1
    const-wide/16 v2, 0x3e8

    packed-switch v14, :pswitch_data_0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-direct {v1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw v1

    :pswitch_0
    const-string v5, "%02d:%02d:%02d,%03d"

    invoke-static {v10, v11, v2, v3, v5}, LZW0;->h(JJLjava/lang/String;)[B

    move-result-object v2

    const/16 v3, 0x13

    goto :goto_2

    :pswitch_1
    const-string v5, "%02d:%02d:%02d.%03d"

    invoke-static {v10, v11, v2, v3, v5}, LZW0;->h(JJLjava/lang/String;)[B

    move-result-object v2

    const/16 v3, 0x19

    goto :goto_2

    :pswitch_2
    const-string v2, "%01d:%02d:%02d:%02d"

    const-wide/16 v5, 0x2710

    invoke-static {v10, v11, v5, v6, v2}, LZW0;->h(JJLjava/lang/String;)[B

    move-result-object v2

    const/16 v3, 0x15

    :goto_2
    array-length v5, v2

    invoke-static {v2, v7, v12, v3, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v2

    :goto_3
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v3

    if-ge v2, v3, :cond_9

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    aget-byte v3, v3, v2

    if-nez v3, :cond_8

    invoke-virtual {v8, v2}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    goto :goto_4

    :cond_8
    add-int/lit8 v2, v2, 0x1

    goto :goto_3

    :cond_9
    :goto_4
    iget-object v2, v1, LYW0;->Y:LYc2;

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v3

    invoke-interface {v2, v8, v3, v7}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    add-int v2, v2, p5

    :goto_5
    const/high16 v3, 0x10000000

    and-int v3, p4, v3

    if-eqz v3, :cond_b

    iget v3, v0, LZW0;->M:I

    iget-object v5, v0, LZW0;->p:Landroidx/media3/common/util/ParsableByteArray;

    if-le v3, v9, :cond_a

    invoke-virtual {v5, v7}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    goto :goto_6

    :cond_a
    invoke-virtual {v5}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v3

    iget-object v6, v1, LYW0;->Y:LYc2;

    invoke-interface {v6, v5, v3, v4}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    add-int/2addr v2, v3

    :cond_b
    :goto_6
    move v14, v2

    iget-object v10, v1, LYW0;->Y:LYc2;

    iget-object v1, v1, LYW0;->j:LXc2;

    move-wide/from16 v11, p2

    move/from16 v13, p4

    move/from16 v15, p6

    move-object/from16 v16, v1

    invoke-interface/range {v10 .. v16}, LYc2;->a(JIIILXc2;)V

    :goto_7
    iput-boolean v9, v0, LZW0;->H:Z

    return-void

    :sswitch_data_0
    .sparse-switch
        0x2c0618eb -> :sswitch_2
        0x3e4ca2d8 -> :sswitch_1
        0x54c61e47 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final j(Lp50;I)V
    .locals 4

    iget-object v0, p0, LZW0;->i:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v1

    if-lt v1, p2, :cond_0

    return-void

    :cond_0
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->capacity()I

    move-result v1

    if-ge v1, p2, :cond_1

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->capacity()I

    move-result v1

    mul-int/lit8 v1, v1, 0x2

    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    move-result v1

    invoke-virtual {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;->ensureCapacity(I)V

    :cond_1
    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v2

    invoke-virtual {v0}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v3

    sub-int v3, p2, v3

    invoke-interface {p1, v1, v2, v3}, Lp50;->readFully([BII)V

    invoke-virtual {v0, p2}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    return-void
.end method

.method public final k()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LZW0;->U:I

    iput v0, p0, LZW0;->V:I

    iput v0, p0, LZW0;->W:I

    iput-boolean v0, p0, LZW0;->X:Z

    iput-boolean v0, p0, LZW0;->Y:Z

    iput-boolean v0, p0, LZW0;->Z:Z

    iput v0, p0, LZW0;->a0:I

    iput-byte v0, p0, LZW0;->b0:B

    iput-boolean v0, p0, LZW0;->c0:Z

    iget-object v1, p0, LZW0;->l:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v1, v0}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    return-void
.end method

.method public final l(Lr50;)V
    .locals 2

    iput-object p1, p0, LZW0;->d0:Lr50;

    iget-boolean v0, p0, LZW0;->e:Z

    if-eqz v0, :cond_0

    new-instance v0, LZ22;

    iget-object v1, p0, LZW0;->f:LRP;

    invoke-direct {v0, p1, v1}, LZ22;-><init>(Lr50;LRP;)V

    move-object p1, v0

    :cond_0
    iput-object p1, p0, LZW0;->d0:Lr50;

    return-void
.end method

.method public final m(J)J
    .locals 6

    iget-wide v2, p0, LZW0;->t:J

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v2, v0

    if-eqz v0, :cond_0

    const-wide/16 v4, 0x3e8

    move-wide v0, p1

    invoke-static/range {v0 .. v5}, Landroidx/media3/common/util/Util;->scaleLargeTimestamp(JJJ)J

    move-result-wide p1

    return-wide p1

    :cond_0
    const-string p1, "Can\'t scale timecode prior to timecodeScale being set."

    const/4 p2, 0x0

    invoke-static {p1, p2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object p1

    throw p1
.end method

.method public final n(Lp50;LYW0;IZ)I
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move/from16 v3, p3

    const-string v4, "S_TEXT/UTF8"

    iget-object v5, v2, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    sget-object v2, LZW0;->e0:[B

    invoke-virtual {v0, v1, v2, v3}, LZW0;->o(Lp50;[BI)V

    iget v1, v0, LZW0;->V:I

    invoke-virtual {v0}, LZW0;->k()V

    return v1

    :cond_0
    const-string v4, "S_TEXT/ASS"

    iget-object v5, v2, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_1

    sget-object v2, LZW0;->g0:[B

    invoke-virtual {v0, v1, v2, v3}, LZW0;->o(Lp50;[BI)V

    iget v1, v0, LZW0;->V:I

    invoke-virtual {v0}, LZW0;->k()V

    return v1

    :cond_1
    const-string v4, "S_TEXT/WEBVTT"

    iget-object v5, v2, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    sget-object v2, LZW0;->h0:[B

    invoke-virtual {v0, v1, v2, v3}, LZW0;->o(Lp50;[BI)V

    iget v1, v0, LZW0;->V:I

    invoke-virtual {v0}, LZW0;->k()V

    return v1

    :cond_2
    iget-object v4, v2, LYW0;->Y:LYc2;

    iget-boolean v5, v0, LZW0;->X:Z

    iget-object v6, v0, LZW0;->l:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v7, 0x4

    const/4 v8, 0x2

    const/4 v9, 0x1

    const/4 v10, 0x0

    if-nez v5, :cond_13

    iget-boolean v5, v2, LYW0;->h:Z

    iget-object v11, v0, LZW0;->i:Landroidx/media3/common/util/ParsableByteArray;

    if-eqz v5, :cond_e

    iget v5, v0, LZW0;->Q:I

    const v12, -0x40000001    # -1.9999999f

    and-int/2addr v5, v12

    iput v5, v0, LZW0;->Q:I

    iget-boolean v5, v0, LZW0;->Y:Z

    const/16 v12, 0x80

    if-nez v5, :cond_4

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    invoke-interface {v1, v5, v10, v9}, Lp50;->readFully([BII)V

    iget v5, v0, LZW0;->U:I

    add-int/2addr v5, v9

    iput v5, v0, LZW0;->U:I

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    aget-byte v5, v5, v10

    and-int/2addr v5, v12

    if-eq v5, v12, :cond_3

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    aget-byte v5, v5, v10

    iput-byte v5, v0, LZW0;->b0:B

    iput-boolean v9, v0, LZW0;->Y:Z

    goto :goto_0

    :cond_3
    const-string v1, "Extension bit is set in signal byte"

    const/4 v2, 0x0

    invoke-static {v1, v2}, Landroidx/media3/common/ParserException;->createForMalformedContainer(Ljava/lang/String;Ljava/lang/Throwable;)Landroidx/media3/common/ParserException;

    move-result-object v1

    throw v1

    :cond_4
    :goto_0
    iget-byte v5, v0, LZW0;->b0:B

    and-int/lit8 v13, v5, 0x1

    if-ne v13, v9, :cond_f

    and-int/2addr v5, v8

    if-ne v5, v8, :cond_5

    move v5, v9

    goto :goto_1

    :cond_5
    move v5, v10

    :goto_1
    iget v13, v0, LZW0;->Q:I

    const/high16 v14, 0x40000000    # 2.0f

    or-int/2addr v13, v14

    iput v13, v0, LZW0;->Q:I

    iget-boolean v13, v0, LZW0;->c0:Z

    if-nez v13, :cond_7

    iget-object v13, v0, LZW0;->n:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v13}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v14

    const/16 v15, 0x8

    invoke-interface {v1, v14, v10, v15}, Lp50;->readFully([BII)V

    iget v14, v0, LZW0;->U:I

    add-int/2addr v14, v15

    iput v14, v0, LZW0;->U:I

    iput-boolean v9, v0, LZW0;->c0:Z

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v14

    if-eqz v5, :cond_6

    goto :goto_2

    :cond_6
    move v12, v10

    :goto_2
    or-int/2addr v12, v15

    int-to-byte v12, v12

    aput-byte v12, v14, v10

    invoke-virtual {v11, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-interface {v4, v11, v9, v9}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v12, v0, LZW0;->V:I

    add-int/2addr v12, v9

    iput v12, v0, LZW0;->V:I

    invoke-virtual {v13, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-interface {v4, v13, v15, v9}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v12, v0, LZW0;->V:I

    add-int/2addr v12, v15

    iput v12, v0, LZW0;->V:I

    :cond_7
    if-eqz v5, :cond_f

    iget-boolean v5, v0, LZW0;->Z:Z

    if-nez v5, :cond_8

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    invoke-interface {v1, v5, v10, v9}, Lp50;->readFully([BII)V

    iget v5, v0, LZW0;->U:I

    add-int/2addr v5, v9

    iput v5, v0, LZW0;->U:I

    invoke-virtual {v11, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v5

    iput v5, v0, LZW0;->a0:I

    iput-boolean v9, v0, LZW0;->Z:Z

    :cond_8
    iget v5, v0, LZW0;->a0:I

    mul-int/2addr v5, v7

    invoke-virtual {v11, v5}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    invoke-interface {v1, v12, v10, v5}, Lp50;->readFully([BII)V

    iget v12, v0, LZW0;->U:I

    add-int/2addr v12, v5

    iput v12, v0, LZW0;->U:I

    iget v5, v0, LZW0;->a0:I

    div-int/2addr v5, v8

    add-int/2addr v5, v9

    int-to-short v5, v5

    mul-int/lit8 v12, v5, 0x6

    add-int/2addr v12, v8

    iget-object v13, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    if-eqz v13, :cond_9

    invoke-virtual {v13}, Ljava/nio/Buffer;->capacity()I

    move-result v13

    if-ge v13, v12, :cond_a

    :cond_9
    invoke-static {v12}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v13

    iput-object v13, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    :cond_a
    iget-object v13, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    invoke-virtual {v13, v10}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    iget-object v13, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    invoke-virtual {v13, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    move v5, v10

    move v13, v5

    :goto_3
    iget v14, v0, LZW0;->a0:I

    if-ge v5, v14, :cond_c

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v14

    rem-int/lit8 v15, v5, 0x2

    if-nez v15, :cond_b

    iget-object v15, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    sub-int v13, v14, v13

    int-to-short v13, v13

    invoke-virtual {v15, v13}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    goto :goto_4

    :cond_b
    iget-object v15, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    sub-int v13, v14, v13

    invoke-virtual {v15, v13}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    :goto_4
    add-int/lit8 v5, v5, 0x1

    move v13, v14

    goto :goto_3

    :cond_c
    iget v5, v0, LZW0;->U:I

    sub-int v5, v3, v5

    sub-int/2addr v5, v13

    rem-int/2addr v14, v8

    if-ne v14, v9, :cond_d

    iget-object v13, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    invoke-virtual {v13, v5}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    goto :goto_5

    :cond_d
    iget-object v13, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    int-to-short v5, v5

    invoke-virtual {v13, v5}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;

    iget-object v5, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    invoke-virtual {v5, v10}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;

    :goto_5
    iget-object v5, v0, LZW0;->q:Ljava/nio/ByteBuffer;

    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v5

    iget-object v13, v0, LZW0;->o:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v13, v5, v12}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    invoke-interface {v4, v13, v12, v9}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v5, v0, LZW0;->V:I

    add-int/2addr v5, v12

    iput v5, v0, LZW0;->V:I

    goto :goto_6

    :cond_e
    iget-object v5, v2, LYW0;->i:[B

    if-eqz v5, :cond_f

    array-length v12, v5

    invoke-virtual {v6, v5, v12}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    :cond_f
    :goto_6
    const-string v5, "A_OPUS"

    iget-object v12, v2, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v5, v12}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_10

    move/from16 v5, p4

    goto :goto_7

    :cond_10
    iget v5, v2, LYW0;->f:I

    if-lez v5, :cond_11

    move v5, v9

    goto :goto_7

    :cond_11
    move v5, v10

    :goto_7
    if-eqz v5, :cond_12

    iget v5, v0, LZW0;->Q:I

    const/high16 v12, 0x10000000

    or-int/2addr v5, v12

    iput v5, v0, LZW0;->Q:I

    iget-object v5, v0, LZW0;->p:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v5, v10}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    add-int/2addr v5, v3

    iget v12, v0, LZW0;->U:I

    sub-int/2addr v5, v12

    invoke-virtual {v11, v7}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    shr-int/lit8 v13, v5, 0x18

    and-int/lit16 v13, v13, 0xff

    int-to-byte v13, v13

    aput-byte v13, v12, v10

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    shr-int/lit8 v13, v5, 0x10

    and-int/lit16 v13, v13, 0xff

    int-to-byte v13, v13

    aput-byte v13, v12, v9

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    shr-int/lit8 v13, v5, 0x8

    and-int/lit16 v13, v13, 0xff

    int-to-byte v13, v13

    aput-byte v13, v12, v8

    invoke-virtual {v11}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v12

    and-int/lit16 v5, v5, 0xff

    int-to-byte v5, v5

    const/4 v13, 0x3

    aput-byte v5, v12, v13

    invoke-interface {v4, v11, v7, v8}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v5, v0, LZW0;->V:I

    add-int/2addr v5, v7

    iput v5, v0, LZW0;->V:I

    :cond_12
    iput-boolean v9, v0, LZW0;->X:Z

    :cond_13
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v5

    add-int/2addr v5, v3

    const-string v3, "V_MPEG4/ISO/AVC"

    iget-object v11, v2, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_18

    const-string v3, "V_MPEGH/ISO/HEVC"

    iget-object v11, v2, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v3, v11}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_14

    goto :goto_b

    :cond_14
    iget-object v3, v2, LYW0;->U:LWe2;

    if-eqz v3, :cond_16

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v3

    if-nez v3, :cond_15

    goto :goto_8

    :cond_15
    move v9, v10

    :goto_8
    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v3, v2, LYW0;->U:LWe2;

    invoke-virtual {v3, v1}, LWe2;->c(Lp50;)V

    :cond_16
    :goto_9
    iget v3, v0, LZW0;->U:I

    if-ge v3, v5, :cond_1c

    sub-int v3, v5, v3

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v8

    if-lez v8, :cond_17

    invoke-static {v3, v8}, Ljava/lang/Math;->min(II)I

    move-result v3

    invoke-interface {v4, v6, v3, v10}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    goto :goto_a

    :cond_17
    invoke-interface {v4, v1, v3, v10}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result v3

    :goto_a
    iget v8, v0, LZW0;->U:I

    add-int/2addr v8, v3

    iput v8, v0, LZW0;->U:I

    iget v8, v0, LZW0;->V:I

    add-int/2addr v8, v3

    iput v8, v0, LZW0;->V:I

    goto :goto_9

    :cond_18
    :goto_b
    iget-object v3, v0, LZW0;->h:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v11

    aput-byte v10, v11, v10

    aput-byte v10, v11, v9

    aput-byte v10, v11, v8

    iget v8, v2, LYW0;->Z:I

    rsub-int/lit8 v9, v8, 0x4

    :goto_c
    iget v12, v0, LZW0;->U:I

    if-ge v12, v5, :cond_1c

    iget v12, v0, LZW0;->W:I

    if-nez v12, :cond_1a

    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v12

    invoke-static {v8, v12}, Ljava/lang/Math;->min(II)I

    move-result v12

    add-int v13, v9, v12

    sub-int v14, v8, v12

    invoke-interface {v1, v11, v13, v14}, Lp50;->readFully([BII)V

    if-lez v12, :cond_19

    invoke-virtual {v6, v11, v9, v12}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    :cond_19
    iget v12, v0, LZW0;->U:I

    add-int/2addr v12, v8

    iput v12, v0, LZW0;->U:I

    invoke-virtual {v3, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedIntToInt()I

    move-result v12

    iput v12, v0, LZW0;->W:I

    iget-object v12, v0, LZW0;->g:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v12, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-interface {v4, v12, v7, v10}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v12, v0, LZW0;->V:I

    add-int/2addr v12, v7

    iput v12, v0, LZW0;->V:I

    goto :goto_c

    :cond_1a
    invoke-virtual {v6}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v13

    if-lez v13, :cond_1b

    invoke-static {v12, v13}, Ljava/lang/Math;->min(II)I

    move-result v12

    invoke-interface {v4, v6, v12, v10}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    goto :goto_d

    :cond_1b
    invoke-interface {v4, v1, v12, v10}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result v12

    :goto_d
    iget v13, v0, LZW0;->U:I

    add-int/2addr v13, v12

    iput v13, v0, LZW0;->U:I

    iget v13, v0, LZW0;->V:I

    add-int/2addr v13, v12

    iput v13, v0, LZW0;->V:I

    iget v13, v0, LZW0;->W:I

    sub-int/2addr v13, v12

    iput v13, v0, LZW0;->W:I

    goto :goto_c

    :cond_1c
    const-string v1, "A_VORBIS"

    iget-object v2, v2, LYW0;->b:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1d

    iget-object v1, v0, LZW0;->j:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v1, v10}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-interface {v4, v1, v7, v10}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v1, v0, LZW0;->V:I

    add-int/2addr v1, v7

    iput v1, v0, LZW0;->V:I

    :cond_1d
    iget v1, v0, LZW0;->V:I

    invoke-virtual {v0}, LZW0;->k()V

    return v1
.end method

.method public final o(Lp50;[BI)V
    .locals 5

    array-length v0, p2

    add-int/2addr v0, p3

    iget-object v1, p0, LZW0;->m:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->capacity()I

    move-result v2

    const/4 v3, 0x0

    if-ge v2, v0, :cond_0

    add-int v2, v0, p3

    invoke-static {p2, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v2

    invoke-virtual {v1, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    array-length v4, p2

    invoke-static {p2, v3, v2, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    :goto_0
    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v2

    array-length p2, p2

    invoke-interface {p1, v2, p2, p3}, Lp50;->readFully([BII)V

    invoke-virtual {v1, v3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v1, v0}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    return-void
.end method

.method public final release()V
    .locals 0

    return-void
.end method
