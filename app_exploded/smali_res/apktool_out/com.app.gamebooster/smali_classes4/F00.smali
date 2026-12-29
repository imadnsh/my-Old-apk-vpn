.class public final LF00;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/io/Closeable;


# instance fields
.field public final a:LAN;

.field public b:Ler0;

.field public c:I

.field public d:I

.field public e:I

.field public f:I

.field public g:I

.field public h:I

.field public i:Lxs;

.field public j:Landroid/graphics/ColorSpace;

.field public k:Ljava/lang/String;


# direct methods
.method public constructor <init>(LAN;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ler0;->c:Ler0;

    iput-object v0, p0, LF00;->b:Ler0;

    const/4 v0, -0x1

    iput v0, p0, LF00;->c:I

    const/4 v1, 0x0

    iput v1, p0, LF00;->d:I

    iput v0, p0, LF00;->e:I

    iput v0, p0, LF00;->f:I

    const/4 v1, 0x1

    iput v1, p0, LF00;->g:I

    iput v0, p0, LF00;->h:I

    invoke-static {p1}, LAN;->C(LAN;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, LAN;->c()LAN;

    move-result-object p1

    iput-object p1, p0, LF00;->a:LAN;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public static C(LF00;)Z
    .locals 1

    iget v0, p0, LF00;->c:I

    if-ltz v0, :cond_0

    iget v0, p0, LF00;->e:I

    if-ltz v0, :cond_0

    iget p0, p0, LF00;->f:I

    if-ltz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static G(LF00;)Z
    .locals 0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, LF00;->D()Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static c(LF00;)LF00;
    .locals 2

    const/4 v0, 0x0

    if-eqz p0, :cond_2

    iget-object v1, p0, LF00;->a:LAN;

    invoke-static {v1}, LAN;->g(LAN;)LAN;

    move-result-object v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    new-instance v0, LF00;

    invoke-direct {v0, v1}, LF00;-><init>(LAN;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_0
    invoke-static {v1}, LAN;->h(LAN;)V

    if-eqz v0, :cond_1

    invoke-virtual {v0, p0}, LF00;->g(LF00;)V

    :cond_1
    return-object v0

    :catchall_0
    move-exception p0

    invoke-virtual {v1}, LAN;->close()V

    throw p0

    :cond_2
    return-object v0
.end method

.method public static e(LF00;)V
    .locals 0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, LF00;->close()V

    :cond_0
    return-void
.end method


# virtual methods
.method public final A()V
    .locals 13

    invoke-virtual {p0}, LF00;->i()Ljava/io/InputStream;

    move-result-object v0

    sget-object v1, Lfr0;->d:Ljava/lang/Object;

    const-string v1, "is"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    :try_start_0
    invoke-static {v0}, LYI;->n(Ljava/io/InputStream;)Ler0;

    move-result-object v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_8

    iput-object v0, p0, LF00;->b:Ler0;

    sget-object v2, LDO;->a:Ler0;

    const-string v2, "imageFormat"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v2, LDO;->f:Ler0;

    const/16 v3, 0xff

    const/16 v4, 0x8

    const/4 v5, 0x4

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eq v0, v2, :cond_4

    sget-object v2, LDO;->g:Ler0;

    if-eq v0, v2, :cond_4

    sget-object v2, LDO;->h:Ler0;

    if-eq v0, v2, :cond_4

    sget-object v2, LDO;->i:Ler0;

    if-ne v0, v2, :cond_0

    goto :goto_2

    :cond_0
    sget-object v2, LDO;->j:Ler0;

    if-ne v0, v2, :cond_1

    goto :goto_2

    :cond_1
    :try_start_1
    invoke-virtual {p0}, LF00;->i()Ljava/io/InputStream;

    move-result-object v1

    invoke-static {v1}, LNo;->a(Ljava/io/InputStream;)LQz0;

    move-result-object v2

    iget-object v8, v2, LQz0;->a:Ljava/lang/Object;

    check-cast v8, Landroid/graphics/ColorSpace;

    iput-object v8, p0, LF00;->j:Landroid/graphics/ColorSpace;

    iget-object v8, v2, LQz0;->b:Ljava/lang/Object;

    check-cast v8, Lkotlin/Pair;

    if-eqz v8, :cond_2

    iget-object v9, v8, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    iput v9, p0, LF00;->e:I

    iget-object v8, v8, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v8, Ljava/lang/Integer;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    iput v8, p0, LF00;->f:I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :cond_2
    :goto_0
    :try_start_2
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    :catch_0
    iget-object v1, v2, LQz0;->b:Ljava/lang/Object;

    check-cast v1, Lkotlin/Pair;

    goto/16 :goto_7

    :goto_1
    if-eqz v1, :cond_3

    :try_start_3
    invoke-virtual {v1}, Ljava/io/InputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_1

    :catch_1
    :cond_3
    throw v0

    :cond_4
    :goto_2
    invoke-virtual {p0}, LF00;->i()Ljava/io/InputStream;

    move-result-object v2

    if-nez v2, :cond_5

    goto/16 :goto_7

    :cond_5
    new-array v8, v5, [B

    :try_start_4
    move-object v9, v2

    check-cast v9, Lrq1;

    invoke-virtual {v9, v8, v6, v5}, Lrq1;->read([BII)I

    const-string v9, "RIFF"

    invoke-static {v9, v8}, Lqs2;->f(Ljava/lang/String;[B)Z

    move-result v9
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-nez v9, :cond_7

    :cond_6
    :goto_3
    :try_start_5
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_2

    goto/16 :goto_6

    :catch_2
    move-exception v2

    invoke-virtual {v2}, Ljava/lang/Throwable;->printStackTrace()V

    goto/16 :goto_6

    :cond_7
    :try_start_6
    invoke-static {v2}, Lqs2;->h(Ljava/io/InputStream;)V

    move-object v9, v2

    check-cast v9, Lrq1;

    invoke-virtual {v9, v8, v6, v5}, Lrq1;->read([BII)I

    const-string v9, "WEBP"

    invoke-static {v9, v8}, Lqs2;->f(Ljava/lang/String;[B)Z

    move-result v9

    if-nez v9, :cond_8

    goto :goto_3

    :cond_8
    move-object v9, v2

    check-cast v9, Lrq1;

    invoke-virtual {v9, v8, v6, v5}, Lrq1;->read([BII)I

    invoke-static {v8}, Lqs2;->g([B)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8}, Ljava/lang/String;->hashCode()I

    move-result v9

    const v10, 0x284b22

    if-eq v9, v10, :cond_d

    const v10, 0x284b4e

    if-eq v9, v10, :cond_b

    const v10, 0x284b5a

    if-eq v9, v10, :cond_9

    goto :goto_3

    :cond_9
    const-string v9, "VP8X"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_a

    goto :goto_3

    :cond_a
    const-wide/16 v8, 0x8

    invoke-virtual {v2, v8, v9}, Ljava/io/InputStream;->skip(J)J

    new-instance v8, Lkotlin/Pair;

    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    move-result v9

    and-int/2addr v9, v3

    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    move-result v10

    and-int/2addr v10, v3

    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    move-result v11

    and-int/2addr v11, v3

    shl-int/lit8 v11, v11, 0x10

    shl-int/2addr v10, v4

    or-int/2addr v10, v11

    or-int/2addr v9, v10

    add-int/2addr v9, v7

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    move-result v10

    and-int/2addr v10, v3

    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    move-result v11

    and-int/2addr v11, v3

    invoke-virtual {v2}, Ljava/io/InputStream;->read()I

    move-result v12

    and-int/2addr v12, v3

    shl-int/lit8 v12, v12, 0x10

    shl-int/2addr v11, v4

    or-int/2addr v11, v12

    or-int/2addr v10, v11

    add-int/2addr v10, v7

    invoke-static {v10}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-direct {v8, v9, v10}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_3

    :goto_4
    move-object v1, v8

    goto :goto_6

    :catch_3
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    goto :goto_4

    :catchall_1
    move-exception v0

    goto/16 :goto_13

    :catch_4
    move-exception v8

    goto :goto_5

    :cond_b
    :try_start_8
    const-string v9, "VP8L"

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_c

    goto/16 :goto_3

    :cond_c
    invoke-static {v2}, Lqs2;->j(Ljava/io/InputStream;)Lkotlin/Pair;

    move-result-object v1

    goto/16 :goto_3

    :cond_d
    const-string v9, "VP8 "

    invoke-virtual {v8, v9}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-static {v2}, Lqs2;->i(Ljava/io/InputStream;)Lkotlin/Pair;

    move-result-object v1
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_4
    .catchall {:try_start_8 .. :try_end_8} :catchall_1

    goto/16 :goto_3

    :goto_5
    :try_start_9
    invoke-virtual {v8}, Ljava/lang/Throwable;->printStackTrace()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    goto/16 :goto_3

    :goto_6
    if-eqz v1, :cond_e

    iget-object v2, v1, Lkotlin/Pair;->a:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iput v2, p0, LF00;->e:I

    iget-object v2, v1, Lkotlin/Pair;->b:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    iput v2, p0, LF00;->f:I

    :cond_e
    :goto_7
    sget-object v2, LDO;->a:Ler0;

    const/4 v8, 0x3

    const/4 v9, -0x1

    if-ne v0, v2, :cond_21

    iget v2, p0, LF00;->c:I

    if-ne v2, v9, :cond_21

    if-eqz v1, :cond_25

    invoke-virtual {p0}, LF00;->i()Ljava/io/InputStream;

    move-result-object v0

    const-string v1, "inputStream"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_f
    :goto_8
    :try_start_a
    invoke-static {v0, v7, v6}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v1

    const/4 v2, 0x2

    if-ne v1, v3, :cond_12

    move v1, v3

    :goto_9
    if-ne v1, v3, :cond_10

    invoke-static {v0, v7, v6}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v1

    goto :goto_9

    :cond_10
    const/16 v9, 0xe1

    if-ne v1, v9, :cond_11

    invoke-static {v0, v2, v6}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v1

    add-int/lit8 v3, v1, -0x2

    const/4 v9, 0x6

    if-le v3, v9, :cond_12

    invoke-static {v0, v5, v6}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v3

    invoke-static {v0, v2, v6}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v9

    sub-int/2addr v1, v4

    const v10, 0x45786966

    if-ne v3, v10, :cond_12

    if-nez v9, :cond_12

    goto :goto_a

    :cond_11
    if-eq v1, v7, :cond_f

    const/16 v9, 0xd8

    if-eq v1, v9, :cond_f

    const/16 v9, 0xd9

    if-eq v1, v9, :cond_12

    const/16 v9, 0xda

    if-eq v1, v9, :cond_12

    invoke-static {v0, v2, v6}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v1

    sub-int/2addr v1, v2

    int-to-long v1, v1

    invoke-virtual {v0, v1, v2}, Ljava/io/InputStream;->skip(J)J

    goto :goto_8

    :cond_12
    move v1, v6

    :goto_a
    if-nez v1, :cond_13

    goto/16 :goto_10

    :cond_13
    const-class v3, LGa2;

    if-gt v1, v4, :cond_14

    :goto_b
    move v1, v6

    move v9, v1

    move v10, v9

    goto :goto_d

    :cond_14
    invoke-static {v0, v5, v6}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v9

    const v10, 0x49492a00    # 823968.0f

    if-eq v9, v10, :cond_15

    const v11, 0x4d4d002a    # 2.14958752E8f

    if-eq v9, v11, :cond_15

    const-string v1, "Invalid TIFF header"

    invoke-static {v3, v1}, Lv50;->e(Ljava/lang/Class;Ljava/lang/String;)V

    goto :goto_b

    :cond_15
    if-ne v9, v10, :cond_16

    move v9, v7

    goto :goto_c

    :cond_16
    move v9, v6

    :goto_c
    invoke-static {v0, v5, v9}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v10

    add-int/lit8 v1, v1, -0x8

    if-lt v10, v4, :cond_17

    add-int/lit8 v11, v10, -0x8

    if-le v11, v1, :cond_18

    :cond_17
    const-string v1, "Invalid offset"

    invoke-static {v3, v1}, Lv50;->e(Ljava/lang/Class;Ljava/lang/String;)V

    move v1, v6

    :cond_18
    :goto_d
    sub-int/2addr v10, v4

    if-eqz v1, :cond_20

    if-le v10, v1, :cond_19

    goto :goto_10

    :cond_19
    int-to-long v3, v10

    invoke-virtual {v0, v3, v4}, Ljava/io/InputStream;->skip(J)J

    sub-int/2addr v1, v10

    const/16 v3, 0xe

    if-ge v1, v3, :cond_1b

    :cond_1a
    move v10, v6

    goto :goto_f

    :cond_1b
    invoke-static {v0, v2, v9}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v3

    add-int/lit8 v1, v1, -0x2

    :goto_e
    add-int/lit8 v4, v3, -0x1

    if-lez v3, :cond_1a

    const/16 v3, 0xc

    if-lt v1, v3, :cond_1a

    invoke-static {v0, v2, v9}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v3

    add-int/lit8 v10, v1, -0x2

    const/16 v11, 0x112

    if-ne v3, v11, :cond_1c

    goto :goto_f

    :cond_1c
    const-wide/16 v10, 0xa

    invoke-virtual {v0, v10, v11}, Ljava/io/InputStream;->skip(J)J

    add-int/lit8 v1, v1, -0xc

    move v3, v4

    goto :goto_e

    :goto_f
    const/16 v1, 0xa

    if-ge v10, v1, :cond_1d

    goto :goto_10

    :cond_1d
    invoke-static {v0, v2, v9}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v1

    if-eq v1, v8, :cond_1e

    goto :goto_10

    :cond_1e
    invoke-static {v0, v5, v9}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v1

    if-eq v1, v7, :cond_1f

    goto :goto_10

    :cond_1f
    invoke-static {v0, v2, v9}, LIK1;->n0(Ljava/io/InputStream;IZ)I

    move-result v6
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_5

    :catch_5
    :cond_20
    :goto_10
    iput v6, p0, LF00;->d:I

    invoke-static {v6}, Lsh0;->C(I)I

    move-result v0

    iput v0, p0, LF00;->c:I

    goto :goto_12

    :cond_21
    sget-object v1, LDO;->k:Ler0;

    if-ne v0, v1, :cond_24

    iget v0, p0, LF00;->c:I

    if-ne v0, v9, :cond_24

    invoke-virtual {p0}, LF00;->i()Ljava/io/InputStream;

    move-result-object v0

    const-string v1, "HeifExifUtil"

    if-nez v0, :cond_22

    const-string v0, "Trying to read Heif Exif from null inputStream -> ignoring"

    invoke-static {v1, v0}, Lv50;->b(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_11

    :cond_22
    :try_start_b
    new-instance v2, Ld30;

    invoke-direct {v2, v0}, Ld30;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {v2}, Ld30;->c()I

    move-result v6
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_6

    goto :goto_11

    :catch_6
    move-exception v0

    sget-object v2, Lv50;->a:LW81;

    invoke-virtual {v2, v8}, LW81;->m(I)Z

    move-result v2

    if-eqz v2, :cond_23

    const-string v2, "Failed reading Heif Exif orientation -> ignoring"

    invoke-static {v1, v8, v2, v0}, LW81;->o(Ljava/lang/String;ILjava/lang/String;Ljava/lang/Throwable;)V

    :cond_23
    :goto_11
    iput v6, p0, LF00;->d:I

    invoke-static {v6}, Lsh0;->C(I)I

    move-result v0

    iput v0, p0, LF00;->c:I

    goto :goto_12

    :cond_24
    iget v0, p0, LF00;->c:I

    if-ne v0, v9, :cond_25

    iput v6, p0, LF00;->c:I

    :cond_25
    :goto_12
    return-void

    :goto_13
    :try_start_c
    invoke-virtual {v2}, Ljava/io/InputStream;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_7

    goto :goto_14

    :catch_7
    move-exception v1

    invoke-virtual {v1}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_14
    throw v0

    :catch_8
    move-exception v0

    invoke-static {v0}, LZI;->N(Ljava/lang/Throwable;)V

    throw v1
.end method

.method public final declared-synchronized D()Z
    .locals 1

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, LF00;->a:LAN;

    invoke-static {v0}, LAN;->C(LAN;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return v0

    :catchall_0
    move-exception v0

    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final H()V
    .locals 1

    iget v0, p0, LF00;->e:I

    if-ltz v0, :cond_1

    iget v0, p0, LF00;->f:I

    if-gez v0, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    invoke-virtual {p0}, LF00;->A()V

    return-void
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, LF00;->a:LAN;

    invoke-static {v0}, LAN;->h(LAN;)V

    return-void
.end method

.method public final g(LF00;)V
    .locals 1

    invoke-virtual {p1}, LF00;->H()V

    iget-object v0, p1, LF00;->b:Ler0;

    iput-object v0, p0, LF00;->b:Ler0;

    invoke-virtual {p1}, LF00;->H()V

    iget v0, p1, LF00;->e:I

    iput v0, p0, LF00;->e:I

    invoke-virtual {p1}, LF00;->H()V

    iget v0, p1, LF00;->f:I

    iput v0, p0, LF00;->f:I

    invoke-virtual {p1}, LF00;->H()V

    iget v0, p1, LF00;->c:I

    iput v0, p0, LF00;->c:I

    invoke-virtual {p1}, LF00;->H()V

    iget v0, p1, LF00;->d:I

    iput v0, p0, LF00;->d:I

    iget v0, p1, LF00;->g:I

    iput v0, p0, LF00;->g:I

    invoke-virtual {p1}, LF00;->p()I

    move-result v0

    iput v0, p0, LF00;->h:I

    iget-object v0, p1, LF00;->i:Lxs;

    iput-object v0, p0, LF00;->i:Lxs;

    invoke-virtual {p1}, LF00;->H()V

    iget-object p1, p1, LF00;->j:Landroid/graphics/ColorSpace;

    iput-object p1, p0, LF00;->j:Landroid/graphics/ColorSpace;

    return-void
.end method

.method public final h()Ljava/lang/String;
    .locals 6

    iget-object v0, p0, LF00;->a:LAN;

    invoke-static {v0}, LAN;->g(LAN;)LAN;

    move-result-object v0

    if-nez v0, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    invoke-virtual {p0}, LF00;->p()I

    move-result v1

    const/16 v2, 0xa

    invoke-static {v1, v2}, Ljava/lang/Math;->min(II)I

    move-result v1

    new-array v2, v1, [B

    :try_start_0
    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LjZ0;

    const/4 v4, 0x0

    invoke-virtual {v3, v4, v2, v4, v1}, LjZ0;->i(I[BII)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LAN;->close()V

    new-instance v0, Ljava/lang/StringBuilder;

    mul-int/lit8 v3, v1, 0x2

    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(I)V

    :goto_0
    if-ge v4, v1, :cond_1

    aget-byte v3, v2, v4

    invoke-static {v3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v3

    filled-new-array {v3}, [Ljava/lang/Object;

    move-result-object v3

    const-string v5, "%02X"

    invoke-static {v5, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, LAN;->close()V

    throw v1
.end method

.method public final i()Ljava/io/InputStream;
    .locals 3

    iget-object v0, p0, LF00;->a:LAN;

    invoke-static {v0}, LAN;->g(LAN;)LAN;

    move-result-object v0

    if-eqz v0, :cond_0

    :try_start_0
    new-instance v1, Lrq1;

    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LjZ0;

    invoke-direct {v1, v2}, Lrq1;-><init>(LjZ0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v0}, LAN;->close()V

    return-object v1

    :catchall_0
    move-exception v1

    invoke-virtual {v0}, LAN;->close()V

    throw v1

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final p()I
    .locals 1

    iget-object v0, p0, LF00;->a:LAN;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LjZ0;

    invoke-virtual {v0}, LjZ0;->p()I

    move-result v0

    return v0

    :cond_0
    iget v0, p0, LF00;->h:I

    return v0
.end method
