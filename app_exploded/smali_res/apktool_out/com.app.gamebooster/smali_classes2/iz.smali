.class public final Liz;
.super Ls81;
.source "SourceFile"


# static fields
.field public static final n:Ljava/util/logging/Logger;

.field public static final o:Z


# instance fields
.field public i:LxZ1;

.field public final j:[B

.field public final k:I

.field public l:I

.field public final m:LHi2;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const-class v0, Liz;

    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/logging/Logger;->getLogger(Ljava/lang/String;)Ljava/util/logging/Logger;

    move-result-object v0

    sput-object v0, Liz;->n:Ljava/util/logging/Logger;

    sget-boolean v0, Lfk2;->e:Z

    sput-boolean v0, Liz;->o:Z

    return-void
.end method

.method public constructor <init>(LHi2;I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-ltz p2, :cond_0

    const/16 v0, 0x14

    invoke-static {p2, v0}, Ljava/lang/Math;->max(II)I

    move-result p2

    new-array v0, p2, [B

    iput-object v0, p0, Liz;->j:[B

    iput p2, p0, Liz;->k:I

    iput-object p1, p0, Liz;->m:LHi2;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "bufferSize must be >= 0"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static A0(I)I
    .locals 2

    const/16 v0, 0x160

    const/16 v1, 0x9

    invoke-static {p0, v1, v0}, Lvk;->a(III)I

    move-result p0

    ushr-int/lit8 p0, p0, 0x6

    return p0
.end method

.method public static B0(J)I
    .locals 2

    const/16 v0, 0x280

    const/16 v1, 0x9

    invoke-static {v1, v0, p0, p1}, Lvk;->b(IIJ)I

    move-result p0

    ushr-int/lit8 p0, p0, 0x6

    return p0
.end method

.method public static w0(ILss;)I
    .locals 0

    invoke-static {p0}, Liz;->z0(I)I

    move-result p0

    invoke-static {p1}, Liz;->x0(Lss;)I

    move-result p1

    add-int/2addr p1, p0

    return p1
.end method

.method public static x0(Lss;)I
    .locals 1

    invoke-virtual {p0}, Lss;->size()I

    move-result p0

    invoke-static {p0}, Liz;->A0(I)I

    move-result v0

    add-int/2addr v0, p0

    return v0
.end method

.method public static y0(Ljava/lang/String;)I
    .locals 1

    :try_start_0
    invoke-static {p0}, Lal2;->a(Ljava/lang/String;)I

    move-result p0
    :try_end_0
    .catch LXk2; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    sget-object v0, Lpy0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p0, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p0

    array-length p0, p0

    :goto_0
    invoke-static {p0}, Liz;->A0(I)I

    move-result v0

    add-int/2addr v0, p0

    return v0
.end method

.method public static z0(I)I
    .locals 0

    shl-int/lit8 p0, p0, 0x3

    invoke-static {p0}, Liz;->A0(I)I

    move-result p0

    return p0
.end method


# virtual methods
.method public final C0()V
    .locals 4

    iget v0, p0, Liz;->l:I

    iget-object v1, p0, Liz;->m:LHi2;

    iget-object v2, p0, Liz;->j:[B

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3, v0}, LHi2;->write([BII)V

    iput v3, p0, Liz;->l:I

    return-void
.end method

.method public final D0(I)V
    .locals 2

    iget v0, p0, Liz;->k:I

    iget v1, p0, Liz;->l:I

    sub-int/2addr v0, v1

    if-ge v0, p1, :cond_0

    invoke-virtual {p0}, Liz;->C0()V

    :cond_0
    return-void
.end method

.method public final E0(B)V
    .locals 2

    iget v0, p0, Liz;->l:I

    iget v1, p0, Liz;->k:I

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Liz;->C0()V

    :cond_0
    iget v0, p0, Liz;->l:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Liz;->l:I

    iget-object v1, p0, Liz;->j:[B

    aput-byte p1, v1, v0

    return-void
.end method

.method public final F0([BII)V
    .locals 4

    iget v0, p0, Liz;->l:I

    iget v1, p0, Liz;->k:I

    sub-int v2, v1, v0

    iget-object v3, p0, Liz;->j:[B

    if-lt v2, p3, :cond_0

    invoke-static {p1, p2, v3, v0, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, p0, Liz;->l:I

    add-int/2addr p1, p3

    iput p1, p0, Liz;->l:I

    return-void

    :cond_0
    invoke-static {p1, p2, v3, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr p2, v2

    sub-int/2addr p3, v2

    iput v1, p0, Liz;->l:I

    invoke-virtual {p0}, Liz;->C0()V

    if-gt p3, v1, :cond_1

    const/4 v0, 0x0

    invoke-static {p1, p2, v3, v0, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput p3, p0, Liz;->l:I

    goto :goto_0

    :cond_1
    iget-object v0, p0, Liz;->m:LHi2;

    invoke-virtual {v0, p1, p2, p3}, LHi2;->write([BII)V

    :goto_0
    return-void
.end method

.method public final G0(IZ)V
    .locals 1

    const/16 v0, 0xb

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Liz;->t0(II)V

    int-to-byte p1, p2

    iget p2, p0, Liz;->l:I

    add-int/lit8 v0, p2, 0x1

    iput v0, p0, Liz;->l:I

    iget-object v0, p0, Liz;->j:[B

    aput-byte p1, v0, p2

    return-void
.end method

.method public final H0(ILss;)V
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Liz;->S0(II)V

    invoke-virtual {p0, p2}, Liz;->I0(Lss;)V

    return-void
.end method

.method public final I0(Lss;)V
    .locals 2

    invoke-virtual {p1}, Lss;->size()I

    move-result v0

    invoke-virtual {p0, v0}, Liz;->U0(I)V

    iget-object v0, p1, Lss;->b:[B

    invoke-virtual {p1}, Lss;->j()I

    move-result v1

    invoke-virtual {p1}, Lss;->size()I

    move-result p1

    invoke-virtual {p0, v1, v0, p1}, Ls81;->p0(I[BI)V

    return-void
.end method

.method public final J0(II)V
    .locals 1

    const/16 v0, 0xe

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    const/4 v0, 0x5

    invoke-virtual {p0, p1, v0}, Liz;->t0(II)V

    invoke-virtual {p0, p2}, Liz;->r0(I)V

    return-void
.end method

.method public final K0(I)V
    .locals 1

    const/4 v0, 0x4

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    invoke-virtual {p0, p1}, Liz;->r0(I)V

    return-void
.end method

.method public final L0(IJ)V
    .locals 1

    const/16 v0, 0x12

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, Liz;->t0(II)V

    invoke-virtual {p0, p2, p3}, Liz;->s0(J)V

    return-void
.end method

.method public final M0(J)V
    .locals 1

    const/16 v0, 0x8

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    invoke-virtual {p0, p1, p2}, Liz;->s0(J)V

    return-void
.end method

.method public final N0(II)V
    .locals 1

    const/16 v0, 0x14

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Liz;->t0(II)V

    if-ltz p2, :cond_0

    invoke-virtual {p0, p2}, Liz;->u0(I)V

    return-void

    :cond_0
    int-to-long p1, p2

    invoke-virtual {p0, p1, p2}, Liz;->v0(J)V

    return-void
.end method

.method public final O0(I)V
    .locals 2

    if-ltz p1, :cond_0

    invoke-virtual {p0, p1}, Liz;->U0(I)V

    return-void

    :cond_0
    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Liz;->W0(J)V

    return-void
.end method

.method public final P0(ILandroidx/datastore/preferences/protobuf/a;LpM1;)V
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Liz;->S0(II)V

    invoke-virtual {p2, p3}, Landroidx/datastore/preferences/protobuf/a;->a(LpM1;)I

    move-result p1

    invoke-virtual {p0, p1}, Liz;->U0(I)V

    iget-object p1, p0, Liz;->i:LxZ1;

    invoke-interface {p3, p2, p1}, LpM1;->g(Ljava/lang/Object;LxZ1;)V

    return-void
.end method

.method public final Q0(ILjava/lang/String;)V
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Liz;->S0(II)V

    invoke-virtual {p0, p2}, Liz;->R0(Ljava/lang/String;)V

    return-void
.end method

.method public final R0(Ljava/lang/String;)V
    .locals 6

    :try_start_0
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    mul-int/lit8 v0, v0, 0x3

    invoke-static {v0}, Liz;->A0(I)I

    move-result v1
    :try_end_0
    .catch LXk2; {:try_start_0 .. :try_end_0} :catch_0

    add-int v2, v1, v0

    iget v3, p0, Liz;->k:I

    if-le v2, v3, :cond_0

    :try_start_1
    new-array v1, v0, [B

    sget-object v2, Lal2;->a:Luh0;

    const/4 v3, 0x0

    invoke-virtual {v2, p1, v1, v3, v0}, Luh0;->u(Ljava/lang/String;[BII)I

    move-result v0

    invoke-virtual {p0, v0}, Liz;->U0(I)V

    invoke-virtual {p0, v1, v3, v0}, Liz;->F0([BII)V

    return-void

    :catch_0
    move-exception v0

    goto :goto_3

    :cond_0
    iget v0, p0, Liz;->l:I

    sub-int v0, v3, v0

    if-le v2, v0, :cond_1

    invoke-virtual {p0}, Liz;->C0()V

    :cond_1
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    invoke-static {v0}, Liz;->A0(I)I

    move-result v0

    iget v2, p0, Liz;->l:I
    :try_end_1
    .catch LXk2; {:try_start_1 .. :try_end_1} :catch_0

    iget-object v4, p0, Liz;->j:[B

    if-ne v0, v1, :cond_2

    add-int v1, v2, v0

    :try_start_2
    iput v1, p0, Liz;->l:I

    sub-int/2addr v3, v1

    sget-object v5, Lal2;->a:Luh0;

    invoke-virtual {v5, p1, v4, v1, v3}, Luh0;->u(Ljava/lang/String;[BII)I

    move-result v1

    iput v2, p0, Liz;->l:I

    sub-int v3, v1, v2

    sub-int/2addr v3, v0

    invoke-virtual {p0, v3}, Liz;->u0(I)V

    iput v1, p0, Liz;->l:I

    goto :goto_0

    :catch_1
    move-exception v0

    goto :goto_1

    :catch_2
    move-exception v0

    goto :goto_2

    :cond_2
    invoke-static {p1}, Lal2;->a(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {p0, v0}, Liz;->u0(I)V

    iget v1, p0, Liz;->l:I

    sget-object v3, Lal2;->a:Luh0;

    invoke-virtual {v3, p1, v4, v1, v0}, Luh0;->u(Ljava/lang/String;[BII)I

    move-result v0

    iput v0, p0, Liz;->l:I
    :try_end_2
    .catch LXk2; {:try_start_2 .. :try_end_2} :catch_2
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_2 .. :try_end_2} :catch_1

    :goto_0
    return-void

    :goto_1
    :try_start_3
    new-instance v1, Landroidx/datastore/preferences/protobuf/CodedOutputStream$OutOfSpaceException;

    invoke-direct {v1, v0}, Landroidx/datastore/preferences/protobuf/CodedOutputStream$OutOfSpaceException;-><init>(Ljava/lang/IndexOutOfBoundsException;)V

    throw v1

    :goto_2
    iput v2, p0, Liz;->l:I

    throw v0
    :try_end_3
    .catch LXk2; {:try_start_3 .. :try_end_3} :catch_0

    :goto_3
    sget-object v1, Ljava/util/logging/Level;->WARNING:Ljava/util/logging/Level;

    const-string v2, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!"

    sget-object v3, Liz;->n:Ljava/util/logging/Logger;

    invoke-virtual {v3, v1, v2, v0}, Ljava/util/logging/Logger;->log(Ljava/util/logging/Level;Ljava/lang/String;Ljava/lang/Throwable;)V

    sget-object v0, Lpy0;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p1, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p1

    :try_start_4
    array-length v0, p1

    invoke-virtual {p0, v0}, Liz;->U0(I)V

    array-length v0, p1

    const/4 v1, 0x0

    invoke-virtual {p0, v1, p1, v0}, Ls81;->p0(I[BI)V
    :try_end_4
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_3

    return-void

    :catch_3
    move-exception p1

    new-instance v0, Landroidx/datastore/preferences/protobuf/CodedOutputStream$OutOfSpaceException;

    invoke-direct {v0, p1}, Landroidx/datastore/preferences/protobuf/CodedOutputStream$OutOfSpaceException;-><init>(Ljava/lang/IndexOutOfBoundsException;)V

    throw v0
.end method

.method public final S0(II)V
    .locals 0

    shl-int/lit8 p1, p1, 0x3

    or-int/2addr p1, p2

    invoke-virtual {p0, p1}, Liz;->U0(I)V

    return-void
.end method

.method public final T0(II)V
    .locals 1

    const/16 v0, 0x14

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Liz;->t0(II)V

    invoke-virtual {p0, p2}, Liz;->u0(I)V

    return-void
.end method

.method public final U0(I)V
    .locals 1

    const/4 v0, 0x5

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    invoke-virtual {p0, p1}, Liz;->u0(I)V

    return-void
.end method

.method public final V0(IJ)V
    .locals 1

    const/16 v0, 0x14

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Liz;->t0(II)V

    invoke-virtual {p0, p2, p3}, Liz;->v0(J)V

    return-void
.end method

.method public final W0(J)V
    .locals 1

    const/16 v0, 0xa

    invoke-virtual {p0, v0}, Liz;->D0(I)V

    invoke-virtual {p0, p1, p2}, Liz;->v0(J)V

    return-void
.end method

.method public final p0(I[BI)V
    .locals 0

    invoke-virtual {p0, p2, p1, p3}, Liz;->F0([BII)V

    return-void
.end method

.method public final r0(I)V
    .locals 5

    iget v0, p0, Liz;->l:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Liz;->l:I

    and-int/lit16 v2, p1, 0xff

    int-to-byte v2, v2

    iget-object v3, p0, Liz;->j:[B

    aput-byte v2, v3, v0

    add-int/lit8 v2, v0, 0x2

    iput v2, p0, Liz;->l:I

    shr-int/lit8 v4, p1, 0x8

    and-int/lit16 v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v3, v1

    add-int/lit8 v1, v0, 0x3

    iput v1, p0, Liz;->l:I

    shr-int/lit8 v4, p1, 0x10

    and-int/lit16 v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v3, v2

    add-int/lit8 v0, v0, 0x4

    iput v0, p0, Liz;->l:I

    shr-int/lit8 p1, p1, 0x18

    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    aput-byte p1, v3, v1

    return-void
.end method

.method public final s0(J)V
    .locals 9

    iget v0, p0, Liz;->l:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Liz;->l:I

    const-wide/16 v2, 0xff

    and-long v4, p1, v2

    long-to-int v4, v4

    int-to-byte v4, v4

    iget-object v5, p0, Liz;->j:[B

    aput-byte v4, v5, v0

    add-int/lit8 v4, v0, 0x2

    iput v4, p0, Liz;->l:I

    const/16 v6, 0x8

    shr-long v7, p1, v6

    and-long/2addr v7, v2

    long-to-int v7, v7

    int-to-byte v7, v7

    aput-byte v7, v5, v1

    add-int/lit8 v1, v0, 0x3

    iput v1, p0, Liz;->l:I

    const/16 v7, 0x10

    shr-long v7, p1, v7

    and-long/2addr v7, v2

    long-to-int v7, v7

    int-to-byte v7, v7

    aput-byte v7, v5, v4

    add-int/lit8 v4, v0, 0x4

    iput v4, p0, Liz;->l:I

    const/16 v7, 0x18

    shr-long v7, p1, v7

    and-long/2addr v2, v7

    long-to-int v2, v2

    int-to-byte v2, v2

    aput-byte v2, v5, v1

    add-int/lit8 v1, v0, 0x5

    iput v1, p0, Liz;->l:I

    const/16 v2, 0x20

    shr-long v2, p1, v2

    long-to-int v2, v2

    and-int/lit16 v2, v2, 0xff

    int-to-byte v2, v2

    aput-byte v2, v5, v4

    add-int/lit8 v2, v0, 0x6

    iput v2, p0, Liz;->l:I

    const/16 v3, 0x28

    shr-long v3, p1, v3

    long-to-int v3, v3

    and-int/lit16 v3, v3, 0xff

    int-to-byte v3, v3

    aput-byte v3, v5, v1

    add-int/lit8 v1, v0, 0x7

    iput v1, p0, Liz;->l:I

    const/16 v3, 0x30

    shr-long v3, p1, v3

    long-to-int v3, v3

    and-int/lit16 v3, v3, 0xff

    int-to-byte v3, v3

    aput-byte v3, v5, v2

    add-int/2addr v0, v6

    iput v0, p0, Liz;->l:I

    const/16 v0, 0x38

    shr-long/2addr p1, v0

    long-to-int p1, p1

    and-int/lit16 p1, p1, 0xff

    int-to-byte p1, p1

    aput-byte p1, v5, v1

    return-void
.end method

.method public final t0(II)V
    .locals 0

    shl-int/lit8 p1, p1, 0x3

    or-int/2addr p1, p2

    invoke-virtual {p0, p1}, Liz;->u0(I)V

    return-void
.end method

.method public final u0(I)V
    .locals 4

    sget-boolean v0, Liz;->o:Z

    iget-object v1, p0, Liz;->j:[B

    if-eqz v0, :cond_1

    :goto_0
    and-int/lit8 v0, p1, -0x80

    if-nez v0, :cond_0

    iget v0, p0, Liz;->l:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Liz;->l:I

    int-to-long v2, v0

    int-to-byte p1, p1

    invoke-static {v1, v2, v3, p1}, Lfk2;->j([BJB)V

    return-void

    :cond_0
    iget v0, p0, Liz;->l:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Liz;->l:I

    int-to-long v2, v0

    or-int/lit16 v0, p1, 0x80

    and-int/lit16 v0, v0, 0xff

    int-to-byte v0, v0

    invoke-static {v1, v2, v3, v0}, Lfk2;->j([BJB)V

    ushr-int/lit8 p1, p1, 0x7

    goto :goto_0

    :cond_1
    :goto_1
    and-int/lit8 v0, p1, -0x80

    if-nez v0, :cond_2

    iget v0, p0, Liz;->l:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Liz;->l:I

    int-to-byte p1, p1

    aput-byte p1, v1, v0

    return-void

    :cond_2
    iget v0, p0, Liz;->l:I

    add-int/lit8 v2, v0, 0x1

    iput v2, p0, Liz;->l:I

    or-int/lit16 v2, p1, 0x80

    and-int/lit16 v2, v2, 0xff

    int-to-byte v2, v2

    aput-byte v2, v1, v0

    ushr-int/lit8 p1, p1, 0x7

    goto :goto_1
.end method

.method public final v0(J)V
    .locals 9

    sget-boolean v0, Liz;->o:Z

    const/4 v1, 0x7

    const-wide/16 v2, 0x0

    const-wide/16 v4, -0x80

    iget-object v6, p0, Liz;->j:[B

    if-eqz v0, :cond_1

    :goto_0
    and-long v7, p1, v4

    cmp-long v0, v7, v2

    if-nez v0, :cond_0

    iget v0, p0, Liz;->l:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Liz;->l:I

    int-to-long v0, v0

    long-to-int p1, p1

    int-to-byte p1, p1

    invoke-static {v6, v0, v1, p1}, Lfk2;->j([BJB)V

    return-void

    :cond_0
    iget v0, p0, Liz;->l:I

    add-int/lit8 v7, v0, 0x1

    iput v7, p0, Liz;->l:I

    int-to-long v7, v0

    long-to-int v0, p1

    or-int/lit16 v0, v0, 0x80

    and-int/lit16 v0, v0, 0xff

    int-to-byte v0, v0

    invoke-static {v6, v7, v8, v0}, Lfk2;->j([BJB)V

    ushr-long/2addr p1, v1

    goto :goto_0

    :cond_1
    :goto_1
    and-long v7, p1, v4

    cmp-long v0, v7, v2

    if-nez v0, :cond_2

    iget v0, p0, Liz;->l:I

    add-int/lit8 v1, v0, 0x1

    iput v1, p0, Liz;->l:I

    long-to-int p1, p1

    int-to-byte p1, p1

    aput-byte p1, v6, v0

    return-void

    :cond_2
    iget v0, p0, Liz;->l:I

    add-int/lit8 v7, v0, 0x1

    iput v7, p0, Liz;->l:I

    long-to-int v7, p1

    or-int/lit16 v7, v7, 0x80

    and-int/lit16 v7, v7, 0xff

    int-to-byte v7, v7

    aput-byte v7, v6, v0

    ushr-long/2addr p1, v1

    goto :goto_1
.end method
