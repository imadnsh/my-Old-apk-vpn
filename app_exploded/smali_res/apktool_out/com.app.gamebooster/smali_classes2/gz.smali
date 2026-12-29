.class public final Lgz;
.super LY51;
.source "SourceFile"


# static fields
.field public static final p:Ljava/util/logging/Logger;

.field public static final q:Z


# instance fields
.field public k:LK71;

.field public final l:[B

.field public final m:I

.field public n:I

.field public final o:LHi2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-class v0, Lgz;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v0

    sput-object v0, Lgz;->p:Ljava/util/logging/Logger;

    sget-boolean v0, Ldk2;->e:Z

    sput-boolean v0, Lgz;->q:Z

    return-void
.end method

.method public constructor <init>(LHi2;I)V
    .locals 1

    const/16 v0, 0x8

    invoke-direct {p0, v0}, LY51;-><init>(I)V

    if-ltz p2, :cond_0

    const/16 v0, 0x14

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    new-array v0, p2, [B

    iput-object v0, p0, Lgz;->l:[B

    iput p2, p0, Lgz;->m:I

    iput-object p1, p0, Lgz;->o:LHi2;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "bufferSize must be >= 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static e0(ILqs;)I
    .locals 0

    invoke-static {p0}, Lgz;->l0(I)I

    move-result p0

    invoke-static {p1}, Lgz;->f0(Lqs;)I

    move-result p1

    add-int/2addr p1, p0

    return p1
.end method

.method public static f0(Lqs;)I
    .locals 1

    invoke-virtual {p0}, Lqs;->size()I

    move-result p0

    invoke-static {p0}, Lgz;->m0(I)I

    move-result v0

    add-int/2addr v0, p0

    return v0
.end method

.method public static g0(I)I
    .locals 0

    invoke-static {p0}, Lgz;->l0(I)I

    move-result p0

    add-int/lit8 p0, p0, 0x4

    return p0
.end method

.method public static h0(I)I
    .locals 0

    invoke-static {p0}, Lgz;->l0(I)I

    move-result p0

    add-int/lit8 p0, p0, 0x8

    return p0
.end method

.method public static i0(ILandroidx/glance/appwidget/protobuf/a;LnM1;)I
    .locals 0

    invoke-static {p0}, Lgz;->l0(I)I

    move-result p0

    mul-int/lit8 p0, p0, 0x2

    invoke-virtual {p1, p2}, Landroidx/glance/appwidget/protobuf/a;->a(LnM1;)I

    move-result p1

    add-int/2addr p1, p0

    return p1
.end method

.method public static j0(I)I
    .locals 0

    if-ltz p0, :cond_0

    invoke-static {p0}, Lgz;->m0(I)I

    move-result p0

    return p0

    :cond_0
    const/16 p0, 0xa

    return p0
.end method

.method public static k0(Ljava/lang/String;)I
    .locals 1

    :try_start_0
    invoke-static {p0}, LYk2;->b(Ljava/lang/String;)I

    move-result p0
    :try_end_0
    .catch LVk2; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    sget-object v0, Lmy0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p0

    array-length p0, p0

    :goto_0
    invoke-static {p0}, Lgz;->m0(I)I

    move-result v0

    add-int/2addr v0, p0

    return v0
.end method

.method public static l0(I)I
    .locals 0

    shl-int/lit8 p0, p0, 0x3

    invoke-static {p0}, Lgz;->m0(I)I

    move-result p0

    return p0
.end method

.method public static m0(I)I
    .locals 1

    and-int/lit8 v0, p0, -0x80

    if-nez v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    and-int/lit16 v0, p0, -0x4000

    if-nez v0, :cond_1

    const/4 p0, 0x2

    return p0

    :cond_1
    const/high16 v0, -0x200000

    and-int/2addr v0, p0

    if-nez v0, :cond_2

    const/4 p0, 0x3

    return p0

    :cond_2
    const/high16 v0, -0x10000000

    and-int/2addr p0, v0

    if-nez p0, :cond_3

    const/4 p0, 0x4

    return p0

    :cond_3
    const/4 p0, 0x5

    return p0
.end method

.method public static n0(J)I
    .locals 6

    const-wide/16 v0, -0x80

    and-long/2addr v0, p0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    :cond_0
    cmp-long v0, p0, v2

    if-gez v0, :cond_1

    const/16 p0, 0xa

    return p0

    :cond_1
    const-wide v4, -0x800000000L

    and-long/2addr v4, p0

    cmp-long v0, v4, v2

    if-eqz v0, :cond_2

    const/16 v0, 0x1c

    ushr-long/2addr p0, v0

    const/4 v0, 0x6

    goto :goto_0

    :cond_2
    const/4 v0, 0x2

    :goto_0
    const-wide/32 v4, -0x200000

    and-long/2addr v4, p0

    cmp-long v4, v4, v2

    if-eqz v4, :cond_3

    add-int/lit8 v0, v0, 0x2

    const/16 v4, 0xe

    ushr-long/2addr p0, v4

    :cond_3
    const-wide/16 v4, -0x4000

    and-long/2addr p0, v4

    cmp-long p0, p0, v2

    if-eqz p0, :cond_4

    add-int/2addr v0, v1

    :cond_4
    return v0
.end method


# virtual methods
.method public final A0(ILjava/lang/String;)V
    .locals 5

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Lgz;->B0(II)V

    :try_start_0
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    mul-int/lit8 p1, p1, 0x3

    invoke-static {p1}, Lgz;->m0(I)I

    move-result v0
    :try_end_0
    .catch LVk2; {:try_start_0 .. :try_end_0} :catch_0

    add-int v1, v0, p1

    iget v2, p0, Lgz;->m:I

    if-le v1, v2, :cond_0

    :try_start_1
    new-array v0, p1, [B

    sget-object v1, LYk2;->a:Lth0;

    const/4 v2, 0x0

    invoke-virtual {v1, p2, v0, v2, p1}, Lth0;->q(Ljava/lang/String;[BII)I

    move-result p1

    invoke-virtual {p0, p1}, Lgz;->D0(I)V

    invoke-virtual {p0, v0, v2, p1}, Lgz;->q0([BII)V

    return-void

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_0
    iget p1, p0, Lgz;->n:I

    sub-int p1, v2, p1

    if-le v1, p1, :cond_1

    invoke-virtual {p0}, Lgz;->o0()V

    :cond_1
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    invoke-static {p1}, Lgz;->m0(I)I

    move-result p1

    iget v1, p0, Lgz;->n:I
    :try_end_1
    .catch LVk2; {:try_start_1 .. :try_end_1} :catch_0

    iget-object v3, p0, Lgz;->l:[B

    if-ne p1, v0, :cond_2

    add-int v0, v1, p1

    :try_start_2
    iput v0, p0, Lgz;->n:I

    sub-int/2addr v2, v0

    sget-object v4, LYk2;->a:Lth0;

    invoke-virtual {v4, p2, v3, v0, v2}, Lth0;->q(Ljava/lang/String;[BII)I

    move-result v0

    iput v1, p0, Lgz;->n:I

    sub-int v2, v0, v1

    sub-int/2addr v2, p1

    invoke-virtual {p0, v2}, Lgz;->c0(I)V

    iput v0, p0, Lgz;->n:I

    return-void

    :catch_1
    move-exception p1

    goto :goto_0

    :catch_2
    move-exception p1

    goto :goto_1

    :cond_2
    invoke-static {p2}, LYk2;->b(Ljava/lang/String;)I

    move-result p1

    invoke-virtual {p0, p1}, Lgz;->c0(I)V

    iget v0, p0, Lgz;->n:I

    sget-object v2, LYk2;->a:Lth0;

    invoke-virtual {v2, p2, v3, v0, p1}, Lth0;->q(Ljava/lang/String;[BII)I

    move-result p1

    iput p1, p0, Lgz;->n:I
    :try_end_2
    .catch LVk2; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_1

    return-void

    :goto_0
    :try_start_3
    new-instance v0, Landroidx/glance/appwidget/protobuf/CodedOutputStream$OutOfSpaceException;

    invoke-direct {v0, p1}, Landroidx/glance/appwidget/protobuf/CodedOutputStream$OutOfSpaceException;-><init>(Ljava/lang/IndexOutOfBoundsException;)V

    throw v0

    :goto_1
    iput v1, p0, Lgz;->n:I

    throw p1
    :try_end_3
    .catch LVk2; {:try_start_3 .. :try_end_3} :catch_0

    :goto_2
    sget-object v0, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    const-string v1, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"

    sget-object v2, Lgz;->p:Ljava/util/logging/Logger;

    invoke-virtual {v2, v0, v1, p1}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object p1, Lmy0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p2, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    :try_start_4
    array-length p2, p1

    invoke-virtual {p0, p2}, Lgz;->D0(I)V

    array-length p2, p1

    const/4 v0, 0x0

    invoke-virtual {p0, v0, p1, p2}, LY51;->Y(I[BI)V
    :try_end_4
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_3

    return-void

    :catch_3
    move-exception p1

    new-instance p2, Landroidx/glance/appwidget/protobuf/CodedOutputStream$OutOfSpaceException;

    invoke-direct {p2, p1}, Landroidx/glance/appwidget/protobuf/CodedOutputStream$OutOfSpaceException;-><init>(Ljava/lang/IndexOutOfBoundsException;)V

    throw p2
.end method

.method public final B0(II)V
    .locals 0

    shl-int/lit8 p1, p1, 0x3

    or-int/2addr p1, p2

    invoke-virtual {p0, p1}, Lgz;->D0(I)V

    return-void
.end method

.method public final C0(II)V
    .locals 1

    const/16 v0, 0x14

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lgz;->b0(II)V

    invoke-virtual {p0, p2}, Lgz;->c0(I)V

    return-void
.end method

.method public final D0(I)V
    .locals 1

    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    invoke-virtual {p0, p1}, Lgz;->c0(I)V

    return-void
.end method

.method public final E0(IJ)V
    .locals 1

    const/16 v0, 0x14

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lgz;->b0(II)V

    invoke-virtual {p0, p2, p3}, Lgz;->d0(J)V

    return-void
.end method

.method public final F0(J)V
    .locals 1

    const/16 v0, 0xa

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    invoke-virtual {p0, p1, p2}, Lgz;->d0(J)V

    return-void
.end method

.method public final Y(I[BI)V
    .locals 0

    invoke-virtual {p0, p2, p1, p3}, Lgz;->q0([BII)V

    return-void
.end method

.method public final Z(I)V
    .locals 5

    iget v0, p0, Lgz;->n:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lgz;->n:I

    and-int/lit16 v2, p1, 0xff

    int-to-byte v2, v2

    iget-object v3, p0, Lgz;->l:[B

    aput-byte v2, v3, v0

    add-int/lit8 v2, v0, 0x2

    iput v2, p0, Lgz;->n:I

    shr-int/lit8 v4, p1, 0x8

    and-int/lit16 v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v3, v1

    add-int/lit8 v1, v0, 0x3

    iput v1, p0, Lgz;->n:I

    shr-int/lit8 v4, p1, 0x10

    and-int/lit16 v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v3, v2

    add-int/lit8 v0, v0, 0x4

    iput v0, p0, Lgz;->n:I

    shr-int/lit8 p1, p1, 0x18

    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    aput-byte p1, v3, v1

    return-void
.end method

.method public final a0(J)V
    .locals 9

    iget v0, p0, Lgz;->n:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lgz;->n:I

    const-wide/16 v2, 0xff

    and-long v4, p1, v2

    long-to-int v4, v4

    int-to-byte v4, v4

    iget-object v5, p0, Lgz;->l:[B

    aput-byte v4, v5, v0

    add-int/lit8 v4, v0, 0x2

    iput v4, p0, Lgz;->n:I

    const/16 v6, 0x8

    shr-long v7, p1, v6

    and-long/2addr v7, v2

    long-to-int v7, v7

    int-to-byte v7, v7

    aput-byte v7, v5, v1

    add-int/lit8 v1, v0, 0x3

    iput v1, p0, Lgz;->n:I

    const/16 v7, 0x10

    shr-long v7, p1, v7

    and-long/2addr v7, v2

    long-to-int v7, v7

    int-to-byte v7, v7

    aput-byte v7, v5, v4

    add-int/lit8 v4, v0, 0x4

    iput v4, p0, Lgz;->n:I

    const/16 v7, 0x18

    shr-long v7, p1, v7

    and-long/2addr v2, v7

    long-to-int v2, v2

    int-to-byte v2, v2

    aput-byte v2, v5, v1

    add-int/lit8 v1, v0, 0x5

    iput v1, p0, Lgz;->n:I

    const/16 v2, 0x20

    shr-long v2, p1, v2

    long-to-int v2, v2

    and-int/lit16 v2, v2, 0xff

    int-to-byte v2, v2

    aput-byte v2, v5, v4

    add-int/lit8 v2, v0, 0x6

    iput v2, p0, Lgz;->n:I

    const/16 v3, 0x28

    shr-long v3, p1, v3

    long-to-int v3, v3

    and-int/lit16 v3, v3, 0xff

    int-to-byte v3, v3

    aput-byte v3, v5, v1

    add-int/lit8 v1, v0, 0x7

    iput v1, p0, Lgz;->n:I

    const/16 v3, 0x30

    shr-long v3, p1, v3

    long-to-int v3, v3

    and-int/lit16 v3, v3, 0xff

    int-to-byte v3, v3

    aput-byte v3, v5, v2

    add-int/2addr v0, v6

    iput v0, p0, Lgz;->n:I

    const/16 v0, 0x38

    shr-long/2addr p1, v0

    long-to-int p1, p1

    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    aput-byte p1, v5, v1

    return-void
.end method

.method public final b0(II)V
    .locals 0

    shl-int/lit8 p1, p1, 0x3

    or-int/2addr p1, p2

    invoke-virtual {p0, p1}, Lgz;->c0(I)V

    return-void
.end method

.method public final c0(I)V
    .locals 4

    sget-boolean v0, Lgz;->q:Z

    iget-object v1, p0, Lgz;->l:[B

    if-eqz v0, :cond_1

    :goto_0
    and-int/lit8 v0, p1, -0x80

    if-nez v0, :cond_0

    iget v0, p0, Lgz;->n:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lgz;->n:I

    int-to-long v2, v0

    int-to-byte p1, p1

    invoke-static {v1, v2, v3, p1}, Ldk2;->k([BJB)V

    return-void

    :cond_0
    iget v0, p0, Lgz;->n:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lgz;->n:I

    int-to-long v2, v0

    and-int/lit8 v0, p1, 0x7f

    or-int/lit16 v0, v0, 0x80

    int-to-byte v0, v0

    invoke-static {v1, v2, v3, v0}, Ldk2;->k([BJB)V

    ushr-int/lit8 p1, p1, 0x7

    goto :goto_0

    :cond_1
    :goto_1
    and-int/lit8 v0, p1, -0x80

    if-nez v0, :cond_2

    iget v0, p0, Lgz;->n:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lgz;->n:I

    int-to-byte p1, p1

    aput-byte p1, v1, v0

    return-void

    :cond_2
    iget v0, p0, Lgz;->n:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Lgz;->n:I

    and-int/lit8 v2, p1, 0x7f

    or-int/lit16 v2, v2, 0x80

    int-to-byte v2, v2

    aput-byte v2, v1, v0

    ushr-int/lit8 p1, p1, 0x7

    goto :goto_1
.end method

.method public final d0(J)V
    .locals 9

    sget-boolean v0, Lgz;->q:Z

    const/4 v1, 0x7

    const-wide/16 v2, 0x0

    const-wide/16 v4, -0x80

    iget-object v6, p0, Lgz;->l:[B

    if-eqz v0, :cond_1

    :goto_0
    and-long v7, p1, v4

    cmp-long v0, v7, v2

    if-nez v0, :cond_0

    iget v0, p0, Lgz;->n:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lgz;->n:I

    int-to-long v0, v0

    long-to-int p1, p1

    int-to-byte p1, p1

    invoke-static {v6, v0, v1, p1}, Ldk2;->k([BJB)V

    return-void

    :cond_0
    iget v0, p0, Lgz;->n:I

    add-int/lit8 v7, v0, 0x1

    iput v7, p0, Lgz;->n:I

    int-to-long v7, v0

    long-to-int v0, p1

    and-int/lit8 v0, v0, 0x7f

    or-int/lit16 v0, v0, 0x80

    int-to-byte v0, v0

    invoke-static {v6, v7, v8, v0}, Ldk2;->k([BJB)V

    ushr-long/2addr p1, v1

    goto :goto_0

    :cond_1
    :goto_1
    and-long v7, p1, v4

    cmp-long v0, v7, v2

    if-nez v0, :cond_2

    iget v0, p0, Lgz;->n:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Lgz;->n:I

    long-to-int p1, p1

    int-to-byte p1, p1

    aput-byte p1, v6, v0

    return-void

    :cond_2
    iget v0, p0, Lgz;->n:I

    add-int/lit8 v7, v0, 0x1

    iput v7, p0, Lgz;->n:I

    long-to-int v7, p1

    and-int/lit8 v7, v7, 0x7f

    or-int/lit16 v7, v7, 0x80

    int-to-byte v7, v7

    aput-byte v7, v6, v0

    ushr-long/2addr p1, v1

    goto :goto_1
.end method

.method public final o0()V
    .locals 4

    iget v0, p0, Lgz;->n:I

    iget-object v1, p0, Lgz;->o:LHi2;

    iget-object v2, p0, Lgz;->l:[B

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3, v0}, LHi2;->write([BII)V

    iput v3, p0, Lgz;->n:I

    return-void
.end method

.method public final p0(I)V
    .locals 2

    iget v0, p0, Lgz;->m:I

    iget v1, p0, Lgz;->n:I

    sub-int/2addr v0, v1

    if-ge v0, p1, :cond_0

    invoke-virtual {p0}, Lgz;->o0()V

    :cond_0
    return-void
.end method

.method public final q0([BII)V
    .locals 4

    iget v0, p0, Lgz;->n:I

    iget v1, p0, Lgz;->m:I

    sub-int v2, v1, v0

    iget-object v3, p0, Lgz;->l:[B

    if-lt v2, p3, :cond_0

    invoke-static {p1, p2, v3, v0, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, p0, Lgz;->n:I

    add-int/2addr p1, p3

    iput p1, p0, Lgz;->n:I

    return-void

    :cond_0
    invoke-static {p1, p2, v3, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr p2, v2

    sub-int/2addr p3, v2

    iput v1, p0, Lgz;->n:I

    invoke-virtual {p0}, Lgz;->o0()V

    if-gt p3, v1, :cond_1

    const/4 v0, 0x0

    invoke-static {p1, p2, v3, v0, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput p3, p0, Lgz;->n:I

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lgz;->o:LHi2;

    invoke-virtual {v0, p1, p2, p3}, LHi2;->write([BII)V

    :goto_0
    return-void
.end method

.method public final r0(IZ)V
    .locals 1

    const/16 v0, 0xb

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lgz;->b0(II)V

    int-to-byte p1, p2

    iget p2, p0, Lgz;->n:I

    add-int/lit8 v0, p2, 0x1

    iput v0, p0, Lgz;->n:I

    iget-object v0, p0, Lgz;->l:[B

    aput-byte p1, v0, p2

    return-void
.end method

.method public final s0(ILqs;)V
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Lgz;->B0(II)V

    invoke-virtual {p2}, Lqs;->size()I

    move-result p1

    invoke-virtual {p0, p1}, Lgz;->D0(I)V

    iget-object p1, p2, Lqs;->b:[B

    invoke-virtual {p2}, Lqs;->f()I

    move-result v0

    invoke-virtual {p2}, Lqs;->size()I

    move-result p2

    invoke-virtual {p0, v0, p1, p2}, Lgz;->Y(I[BI)V

    return-void
.end method

.method public final t0(II)V
    .locals 1

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    const/4 v0, 0x5

    invoke-virtual {p0, p1, v0}, Lgz;->b0(II)V

    invoke-virtual {p0, p2}, Lgz;->Z(I)V

    return-void
.end method

.method public final u0(I)V
    .locals 1

    const/4 v0, 0x4

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    invoke-virtual {p0, p1}, Lgz;->Z(I)V

    return-void
.end method

.method public final v0(IJ)V
    .locals 1

    const/16 v0, 0x12

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Lgz;->b0(II)V

    invoke-virtual {p0, p2, p3}, Lgz;->a0(J)V

    return-void
.end method

.method public final w0(J)V
    .locals 1

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    invoke-virtual {p0, p1, p2}, Lgz;->a0(J)V

    return-void
.end method

.method public final x0(II)V
    .locals 1

    const/16 v0, 0x14

    invoke-virtual {p0, v0}, Lgz;->p0(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lgz;->b0(II)V

    if-ltz p2, :cond_0

    invoke-virtual {p0, p2}, Lgz;->c0(I)V

    return-void

    :cond_0
    int-to-long p1, p2

    invoke-virtual {p0, p1, p2}, Lgz;->d0(J)V

    return-void
.end method

.method public final y0(I)V
    .locals 2

    if-ltz p1, :cond_0

    invoke-virtual {p0, p1}, Lgz;->D0(I)V

    return-void

    :cond_0
    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Lgz;->F0(J)V

    return-void
.end method

.method public final z0(ILandroidx/glance/appwidget/protobuf/a;LnM1;)V
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Lgz;->B0(II)V

    invoke-virtual {p2, p3}, Landroidx/glance/appwidget/protobuf/a;->a(LnM1;)I

    move-result p1

    invoke-virtual {p0, p1}, Lgz;->D0(I)V

    iget-object p1, p0, Lgz;->k:LK71;

    invoke-interface {p3, p2, p1}, LnM1;->h(Ljava/lang/Object;LK71;)V

    return-void
.end method
