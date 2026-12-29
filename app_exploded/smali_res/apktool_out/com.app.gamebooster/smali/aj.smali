.class public final Laj;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIo;
.implements LQn;


# instance fields
.field public final synthetic a:I

.field public b:I

.field public c:I

.field public d:Ljava/lang/Object;

.field public e:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>()V
    .locals 1

    .line 1
    const/4 v0, 0x4

    iput v0, p0, Laj;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, Laj;->a:I

    .line 58
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 59
    new-array p1, p1, [LRc2;

    iput-object p1, p0, Laj;->d:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 60
    iput p1, p0, Laj;->c:I

    return-void
.end method

.method public constructor <init>(II[F[F)V
    .locals 6

    const/4 v0, 0x5

    iput v0, p0, Laj;->a:I

    .line 34
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 35
    iput p1, p0, Laj;->b:I

    .line 36
    array-length p1, p3

    int-to-long v0, p1

    const-wide/16 v2, 0x2

    mul-long/2addr v0, v2

    array-length p1, p4

    int-to-long v2, p1

    const-wide/16 v4, 0x3

    mul-long/2addr v2, v4

    cmp-long p1, v0, v2

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    .line 37
    iput-object p3, p0, Laj;->d:Ljava/lang/Object;

    .line 38
    iput-object p4, p0, Laj;->e:Ljava/lang/Object;

    .line 39
    iput p2, p0, Laj;->c:I

    return-void
.end method

.method public constructor <init>(ILZ81;)V
    .locals 2

    const/4 v0, 0x3

    iput v0, p0, Laj;->a:I

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, LQz0;

    const/4 v1, 0x6

    .line 4
    invoke-direct {v0, v1}, LQz0;-><init>(I)V

    .line 5
    iput-object v0, p0, Laj;->d:Ljava/lang/Object;

    .line 6
    iput p1, p0, Laj;->b:I

    .line 7
    iput-object p2, p0, Laj;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(ILandroidx/media3/common/util/TimestampAdjuster;I)V
    .locals 1

    const/16 v0, 0x8

    iput v0, p0, Laj;->a:I

    .line 24
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 25
    iput p1, p0, Laj;->b:I

    .line 26
    iput-object p2, p0, Laj;->d:Ljava/lang/Object;

    .line 27
    iput p3, p0, Laj;->c:I

    .line 28
    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, Laj;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(ILjava/lang/String;ILjava/lang/String;)V
    .locals 1

    const/4 v0, 0x7

    iput v0, p0, Laj;->a:I

    .line 19
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 20
    iput p1, p0, Laj;->b:I

    .line 21
    iput-object p2, p0, Laj;->d:Ljava/lang/Object;

    .line 22
    iput p3, p0, Laj;->c:I

    .line 23
    iput-object p4, p0, Laj;->e:Ljava/lang/Object;

    return-void
.end method

.method public constructor <init>(LQ00;LpI1;)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, Laj;->a:I

    .line 50
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 51
    new-instance v0, Landroid/util/SparseArray;

    invoke-direct {v0}, Landroid/util/SparseArray;-><init>()V

    iput-object v0, p0, Laj;->d:Ljava/lang/Object;

    .line 52
    iput-object p1, p0, Laj;->e:Ljava/lang/Object;

    .line 53
    iget-object p1, p2, LpI1;->c:Ljava/lang/Object;

    check-cast p1, Landroid/content/res/TypedArray;

    const/16 p2, 0x1c

    const/4 v0, 0x0

    .line 54
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p2

    .line 55
    iput p2, p0, Laj;->b:I

    const/16 p2, 0x35

    .line 56
    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getResourceId(II)I

    move-result p1

    .line 57
    iput p1, p0, Laj;->c:I

    return-void
.end method

.method public constructor <init>(Laj;)V
    .locals 2

    const/4 v0, 0x6

    iput v0, p0, Laj;->a:I

    .line 40
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 41
    iget-object v0, p1, Laj;->d:Ljava/lang/Object;

    check-cast v0, [F

    .line 42
    array-length v1, v0

    div-int/lit8 v1, v1, 0x3

    .line 43
    iput v1, p0, Laj;->b:I

    .line 44
    invoke-static {v0}, Landroidx/media3/common/util/GlUtil;->createBuffer([F)Ljava/nio/FloatBuffer;

    move-result-object v0

    iput-object v0, p0, Laj;->d:Ljava/lang/Object;

    .line 45
    iget-object v0, p1, Laj;->e:Ljava/lang/Object;

    check-cast v0, [F

    invoke-static {v0}, Landroidx/media3/common/util/GlUtil;->createBuffer([F)Ljava/nio/FloatBuffer;

    move-result-object v0

    iput-object v0, p0, Laj;->e:Ljava/lang/Object;

    .line 46
    iget p1, p1, Laj;->c:I

    const/4 v0, 0x1

    if-eq p1, v0, :cond_1

    const/4 v0, 0x2

    if-eq p1, v0, :cond_0

    const/4 p1, 0x4

    .line 47
    iput p1, p0, Laj;->c:I

    goto :goto_0

    :cond_0
    const/4 p1, 0x6

    .line 48
    iput p1, p0, Laj;->c:I

    goto :goto_0

    :cond_1
    const/4 p1, 0x5

    .line 49
    iput p1, p0, Laj;->c:I

    :goto_0
    return-void
.end method

.method public constructor <init>(Ljava/io/OutputStream;[B)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, Laj;->a:I

    .line 29
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 30
    iput-object p1, p0, Laj;->e:Ljava/lang/Object;

    .line 31
    iput-object p2, p0, Laj;->d:Ljava/lang/Object;

    const/4 p1, 0x0

    .line 32
    iput p1, p0, Laj;->c:I

    .line 33
    array-length p1, p2

    iput p1, p0, Laj;->b:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/CharSequence;ILjava/util/Locale;)V
    .locals 2

    const/16 v0, 0x9

    iput v0, p0, Laj;->a:I

    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Laj;->d:Ljava/lang/Object;

    .line 9
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-ltz v0, :cond_0

    goto :goto_0

    .line 10
    :cond_0
    const-string v0, "input start index is outside the CharSequence"

    .line 11
    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_0
    if-ltz p2, :cond_1

    .line 12
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    if-gt p2, v0, :cond_1

    goto :goto_1

    .line 13
    :cond_1
    const-string v0, "input end index is outside the CharSequence"

    .line 14
    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    .line 15
    :goto_1
    invoke-static {p3}, Ljava/text/BreakIterator;->getWordInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    move-result-object p3

    iput-object p3, p0, Laj;->e:Ljava/lang/Object;

    const/16 v0, -0x32

    const/4 v1, 0x0

    .line 16
    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    iput v0, p0, Laj;->b:I

    .line 17
    invoke-interface {p1}, Ljava/lang/CharSequence;->length()I

    move-result v0

    add-int/lit8 v1, p2, 0x32

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iput v0, p0, Laj;->c:I

    .line 18
    new-instance v0, Lbw;

    invoke-direct {v0, p2, p1}, Lbw;-><init>(ILjava/lang/CharSequence;)V

    invoke-virtual {p3, v0}, Ljava/text/BreakIterator;->setText(Ljava/text/CharacterIterator;)V

    return-void
.end method

.method public static e(II)I
    .locals 0

    invoke-static {p0}, Laj;->l(I)I

    move-result p0

    invoke-static {p1}, Laj;->g(I)I

    move-result p1

    add-int/2addr p1, p0

    return p1
.end method

.method public static f(II)I
    .locals 0

    invoke-static {p0}, Laj;->l(I)I

    move-result p0

    invoke-static {p1}, Laj;->g(I)I

    move-result p1

    add-int/2addr p1, p0

    return p1
.end method

.method public static g(I)I
    .locals 0

    if-ltz p0, :cond_0

    invoke-static {p0}, Laj;->j(I)I

    move-result p0

    return p0

    :cond_0
    const/16 p0, 0xa

    return p0
.end method

.method public static h(ILD1;)I
    .locals 0

    invoke-static {p0}, Laj;->l(I)I

    move-result p0

    invoke-static {p1}, Laj;->i(LD1;)I

    move-result p1

    add-int/2addr p1, p0

    return p1
.end method

.method public static i(LD1;)I
    .locals 1

    invoke-virtual {p0}, LD1;->a()I

    move-result p0

    invoke-static {p0}, Laj;->j(I)I

    move-result v0

    add-int/2addr v0, p0

    return v0
.end method

.method public static j(I)I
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

.method public static k(J)I
    .locals 4

    const-wide/16 v0, -0x80

    and-long/2addr v0, p0

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const-wide/16 v0, -0x4000

    and-long/2addr v0, p0

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    const/4 p0, 0x2

    return p0

    :cond_1
    const-wide/32 v0, -0x200000

    and-long/2addr v0, p0

    cmp-long v0, v0, v2

    if-nez v0, :cond_2

    const/4 p0, 0x3

    return p0

    :cond_2
    const-wide/32 v0, -0x10000000

    and-long/2addr v0, p0

    cmp-long v0, v0, v2

    if-nez v0, :cond_3

    const/4 p0, 0x4

    return p0

    :cond_3
    const-wide v0, -0x800000000L

    and-long/2addr v0, p0

    cmp-long v0, v0, v2

    if-nez v0, :cond_4

    const/4 p0, 0x5

    return p0

    :cond_4
    const-wide v0, -0x40000000000L

    and-long/2addr v0, p0

    cmp-long v0, v0, v2

    if-nez v0, :cond_5

    const/4 p0, 0x6

    return p0

    :cond_5
    const-wide/high16 v0, -0x2000000000000L

    and-long/2addr v0, p0

    cmp-long v0, v0, v2

    if-nez v0, :cond_6

    const/4 p0, 0x7

    return p0

    :cond_6
    const-wide/high16 v0, -0x100000000000000L

    and-long/2addr v0, p0

    cmp-long v0, v0, v2

    if-nez v0, :cond_7

    const/16 p0, 0x8

    return p0

    :cond_7
    const-wide/high16 v0, -0x8000000000000000L

    and-long/2addr p0, v0

    cmp-long p0, p0, v2

    if-nez p0, :cond_8

    const/16 p0, 0x9

    return p0

    :cond_8
    const/16 p0, 0xa

    return p0
.end method

.method public static l(I)I
    .locals 0

    shl-int/lit8 p0, p0, 0x3

    invoke-static {p0}, Laj;->j(I)I

    move-result p0

    return p0
.end method

.method public static u(Ljava/io/OutputStream;I)Laj;
    .locals 1

    new-instance v0, Laj;

    new-array p1, p1, [B

    invoke-direct {v0, p0, p1}, Laj;-><init>(Ljava/io/OutputStream;[B)V

    return-object v0
.end method


# virtual methods
.method public A(II)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Laj;->L(II)V

    invoke-virtual {p0, p2}, Laj;->B(I)V

    return-void
.end method

.method public B(I)V
    .locals 2

    if-ltz p1, :cond_0

    invoke-virtual {p0, p1}, Laj;->J(I)V

    return-void

    :cond_0
    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, Laj;->K(J)V

    return-void
.end method

.method public C(ILD1;)V
    .locals 1

    const/4 v0, 0x2

    invoke-virtual {p0, p1, v0}, Laj;->L(II)V

    invoke-virtual {p0, p2}, Laj;->D(LD1;)V

    return-void
.end method

.method public D(LD1;)V
    .locals 1

    invoke-virtual {p1}, LD1;->a()I

    move-result v0

    invoke-virtual {p0, v0}, Laj;->J(I)V

    invoke-virtual {p1, p0}, LD1;->d(Laj;)V

    return-void
.end method

.method public E(I)V
    .locals 3

    int-to-byte p1, p1

    iget v0, p0, Laj;->c:I

    iget v1, p0, Laj;->b:I

    if-ne v0, v1, :cond_0

    invoke-virtual {p0}, Laj;->x()V

    :cond_0
    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, [B

    iget v1, p0, Laj;->c:I

    add-int/lit8 v2, v1, 0x1

    iput v2, p0, Laj;->c:I

    aput-byte p1, v0, v1

    return-void
.end method

.method public F(Lvs;)V
    .locals 6

    invoke-virtual {p1}, Lvs;->size()I

    move-result v0

    iget-object v1, p0, Laj;->d:Ljava/lang/Object;

    check-cast v1, [B

    iget v2, p0, Laj;->b:I

    iget v3, p0, Laj;->c:I

    sub-int v4, v2, v3

    const/4 v5, 0x0

    if-lt v4, v0, :cond_0

    invoke-virtual {p1, v5, v1, v3, v0}, Lvs;->d(I[BII)V

    iget p1, p0, Laj;->c:I

    add-int/2addr p1, v0

    iput p1, p0, Laj;->c:I

    return-void

    :cond_0
    invoke-virtual {p1, v5, v1, v3, v4}, Lvs;->d(I[BII)V

    sub-int/2addr v0, v4

    iput v2, p0, Laj;->c:I

    invoke-virtual {p0}, Laj;->x()V

    if-gt v0, v2, :cond_1

    invoke-virtual {p1, v4, v1, v5, v0}, Lvs;->d(I[BII)V

    iput v0, p0, Laj;->c:I

    goto :goto_0

    :cond_1
    iget-object v1, p0, Laj;->e:Ljava/lang/Object;

    check-cast v1, Ljava/io/OutputStream;

    if-ltz v4, :cond_5

    if-ltz v0, :cond_4

    add-int v2, v4, v0

    invoke-virtual {p1}, Lvs;->size()I

    move-result v3

    if-gt v2, v3, :cond_3

    if-lez v0, :cond_2

    invoke-virtual {p1, v1, v4, v0}, Lvs;->t(Ljava/io/OutputStream;II)V

    :cond_2
    :goto_0
    return-void

    :cond_3
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x27

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "Source end offset exceeded: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    new-instance v1, Ljava/lang/StringBuilder;

    const/16 v2, 0x17

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v2, "Length < 0: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IndexOutOfBoundsException;

    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0x1e

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "Source offset < 0: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public G([B)V
    .locals 6

    array-length v0, p1

    iget-object v1, p0, Laj;->d:Ljava/lang/Object;

    check-cast v1, [B

    iget v2, p0, Laj;->b:I

    iget v3, p0, Laj;->c:I

    sub-int v4, v2, v3

    const/4 v5, 0x0

    if-lt v4, v0, :cond_0

    invoke-static {p1, v5, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, p0, Laj;->c:I

    add-int/2addr p1, v0

    iput p1, p0, Laj;->c:I

    return-void

    :cond_0
    invoke-static {p1, v5, v1, v3, v4}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    sub-int/2addr v0, v4

    iput v2, p0, Laj;->c:I

    invoke-virtual {p0}, Laj;->x()V

    if-gt v0, v2, :cond_1

    invoke-static {p1, v4, v1, v5, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput v0, p0, Laj;->c:I

    goto :goto_0

    :cond_1
    iget-object v1, p0, Laj;->e:Ljava/lang/Object;

    check-cast v1, Ljava/io/OutputStream;

    invoke-virtual {v1, p1, v4, v0}, Ljava/io/OutputStream;->write([BII)V

    :goto_0
    return-void
.end method

.method public H(I)V
    .locals 1

    and-int/lit16 v0, p1, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    shr-int/lit8 v0, p1, 0x8

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    shr-int/lit8 v0, p1, 0x10

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    shr-int/lit8 p1, p1, 0x18

    and-int/lit16 p1, p1, 0xff

    invoke-virtual {p0, p1}, Laj;->E(I)V

    return-void
.end method

.method public I(J)V
    .locals 2

    long-to-int v0, p1

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    const/16 v0, 0x8

    shr-long v0, p1, v0

    long-to-int v0, v0

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    const/16 v0, 0x10

    shr-long v0, p1, v0

    long-to-int v0, v0

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    const/16 v0, 0x18

    shr-long v0, p1, v0

    long-to-int v0, v0

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    const/16 v0, 0x20

    shr-long v0, p1, v0

    long-to-int v0, v0

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    const/16 v0, 0x28

    shr-long v0, p1, v0

    long-to-int v0, v0

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    const/16 v0, 0x30

    shr-long v0, p1, v0

    long-to-int v0, v0

    and-int/lit16 v0, v0, 0xff

    invoke-virtual {p0, v0}, Laj;->E(I)V

    const/16 v0, 0x38

    shr-long/2addr p1, v0

    long-to-int p1, p1

    and-int/lit16 p1, p1, 0xff

    invoke-virtual {p0, p1}, Laj;->E(I)V

    return-void
.end method

.method public J(I)V
    .locals 1

    :goto_0
    and-int/lit8 v0, p1, -0x80

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Laj;->E(I)V

    return-void

    :cond_0
    and-int/lit8 v0, p1, 0x7f

    or-int/lit16 v0, v0, 0x80

    invoke-virtual {p0, v0}, Laj;->E(I)V

    ushr-int/lit8 p1, p1, 0x7

    goto :goto_0
.end method

.method public K(J)V
    .locals 4

    :goto_0
    const-wide/16 v0, -0x80

    and-long/2addr v0, p1

    const-wide/16 v2, 0x0

    cmp-long v0, v0, v2

    if-nez v0, :cond_0

    long-to-int p1, p1

    invoke-virtual {p0, p1}, Laj;->E(I)V

    return-void

    :cond_0
    long-to-int v0, p1

    and-int/lit8 v0, v0, 0x7f

    or-int/lit16 v0, v0, 0x80

    invoke-virtual {p0, v0}, Laj;->E(I)V

    const/4 v0, 0x7

    ushr-long/2addr p1, v0

    goto :goto_0
.end method

.method public L(II)V
    .locals 0

    shl-int/lit8 p1, p1, 0x3

    or-int/2addr p1, p2

    invoke-virtual {p0, p1}, Laj;->J(I)V

    return-void
.end method

.method public a(Ljava/lang/Object;)V
    .locals 6

    check-cast p1, Landroid/graphics/Bitmap;

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, LQz0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v0, "bitmap"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LNo;->d(Landroid/graphics/Bitmap;)I

    move-result v0

    iget v1, p0, Laj;->b:I

    if-gt v0, v1, :cond_4

    iget-object v1, p0, Laj;->e:Ljava/lang/Object;

    check-cast v1, Loq1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, Laj;->d:Ljava/lang/Object;

    check-cast v1, LQz0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "bitmap"

    invoke-static {p1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p1}, LQz0;->v(Landroid/graphics/Bitmap;)Z

    move-result v2

    if-eqz v2, :cond_3

    monitor-enter v1

    :try_start_0
    iget-object v2, v1, LQz0;->a:Ljava/lang/Object;

    check-cast v2, Ljava/util/HashSet;

    invoke-virtual {v2, p1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    move-result v2

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v2, :cond_3

    iget-object v1, v1, LQz0;->b:Ljava/lang/Object;

    check-cast v1, LHS;

    invoke-static {p1}, LNo;->d(Landroid/graphics/Bitmap;)I

    move-result v2

    monitor-enter v1

    :try_start_1
    iget-object v3, v1, LHS;->a:Ljava/lang/Object;

    check-cast v3, Landroid/util/SparseArray;

    invoke-virtual {v3, v2}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LVq;

    if-nez v3, :cond_0

    new-instance v3, LVq;

    new-instance v4, Ljava/util/LinkedList;

    invoke-direct {v4}, Ljava/util/LinkedList;-><init>()V

    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    const/4 v5, 0x0

    iput-object v5, v3, LVq;->a:LVq;

    iput v2, v3, LVq;->b:I

    iput-object v4, v3, LVq;->c:Ljava/util/LinkedList;

    iput-object v5, v3, LVq;->d:LVq;

    iget-object v4, v1, LHS;->a:Ljava/lang/Object;

    check-cast v4, Landroid/util/SparseArray;

    invoke-virtual {v4, v2, v3}, Landroid/util/SparseArray;->put(ILjava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    iget-object v2, v3, LVq;->c:Ljava/util/LinkedList;

    invoke-virtual {v2, p1}, Ljava/util/LinkedList;->addLast(Ljava/lang/Object;)V

    iget-object p1, v1, LHS;->b:Ljava/lang/Object;

    check-cast p1, LVq;

    if-ne p1, v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1, v3}, LHS;->O(LVq;)V

    iget-object p1, v1, LHS;->b:Ljava/lang/Object;

    check-cast p1, LVq;

    if-nez p1, :cond_2

    iput-object v3, v1, LHS;->b:Ljava/lang/Object;

    iput-object v3, v1, LHS;->c:Ljava/lang/Object;

    goto :goto_1

    :cond_2
    iput-object p1, v3, LVq;->d:LVq;

    iput-object v3, p1, LVq;->a:LVq;

    iput-object v3, v1, LHS;->b:Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_1
    monitor-exit v1

    goto :goto_3

    :goto_2
    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw p1

    :catchall_1
    move-exception p1

    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw p1

    :cond_3
    :goto_3
    monitor-enter p0

    :try_start_4
    iget p1, p0, Laj;->c:I

    add-int/2addr p1, v0

    iput p1, p0, Laj;->c:I

    monitor-exit p0

    return-void

    :catchall_2
    move-exception p1

    monitor-exit p0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    throw p1

    :cond_4
    return-void
.end method

.method public b(Lp50;J)LPn;
    .locals 18

    move-object/from16 v0, p0

    invoke-interface/range {p1 .. p1}, Lp50;->getPosition()J

    move-result-wide v5

    iget v1, v0, Laj;->c:I

    int-to-long v1, v1

    invoke-interface/range {p1 .. p1}, Lp50;->getLength()J

    move-result-wide v3

    sub-long/2addr v3, v5

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->min(JJ)J

    move-result-wide v1

    long-to-int v1, v1

    iget-object v2, v0, Laj;->e:Ljava/lang/Object;

    check-cast v2, Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v2, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    const/4 v4, 0x0

    move-object/from16 v7, p1

    invoke-interface {v7, v4, v3, v1}, Lp50;->d(I[BI)V

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v1

    const-wide/16 v3, -0x1

    move-wide v9, v3

    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    :goto_0
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v11

    const/16 v12, 0xbc

    if-lt v11, v12, :cond_7

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v11

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v12

    :goto_1
    if-ge v12, v1, :cond_0

    aget-byte v15, v11, v12

    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    const/16 v7, 0x47

    if-eq v15, v7, :cond_1

    add-int/lit8 v12, v12, 0x1

    goto :goto_1

    :cond_0
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    :cond_1
    add-int/lit16 v7, v12, 0xbc

    if-le v7, v1, :cond_2

    goto :goto_2

    :cond_2
    iget v3, v0, Laj;->b:I

    invoke-static {v2, v12, v3}, Lfk0;->g0(Landroidx/media3/common/util/ParsableByteArray;II)J

    move-result-wide v3

    cmp-long v8, v3, v16

    if-eqz v8, :cond_6

    iget-object v8, v0, Laj;->d:Ljava/lang/Object;

    check-cast v8, Landroidx/media3/common/util/TimestampAdjuster;

    invoke-virtual {v8, v3, v4}, Landroidx/media3/common/util/TimestampAdjuster;->adjustTsTimestamp(J)J

    move-result-wide v3

    cmp-long v8, v3, p2

    if-lez v8, :cond_4

    cmp-long v1, v13, v16

    if-nez v1, :cond_3

    new-instance v1, LPn;

    const/4 v2, -0x1

    invoke-direct/range {v1 .. v6}, LPn;-><init>(IJJ)V

    return-object v1

    :cond_3
    add-long v15, v5, v9

    new-instance v11, LPn;

    const/4 v12, 0x0

    const-wide v13, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v11 .. v16}, LPn;-><init>(IJJ)V

    return-object v11

    :cond_4
    const-wide/32 v8, 0x186a0

    add-long/2addr v8, v3

    cmp-long v8, v8, p2

    if-lez v8, :cond_5

    int-to-long v1, v12

    add-long v11, v5, v1

    new-instance v7, LPn;

    const/4 v8, 0x0

    const-wide v9, -0x7fffffffffffffffL    # -4.9E-324

    invoke-direct/range {v7 .. v12}, LPn;-><init>(IJJ)V

    return-object v7

    :cond_5
    int-to-long v8, v12

    move-wide v13, v3

    move-wide v9, v8

    :cond_6
    invoke-virtual {v2, v7}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    int-to-long v3, v7

    goto :goto_0

    :cond_7
    const-wide v16, -0x7fffffffffffffffL    # -4.9E-324

    :goto_2
    cmp-long v1, v13, v16

    if-eqz v1, :cond_8

    add-long v15, v5, v3

    new-instance v11, LPn;

    const/4 v12, -0x2

    invoke-direct/range {v11 .. v16}, LPn;-><init>(IJJ)V

    return-object v11

    :cond_8
    sget-object v1, LPn;->d:LPn;

    return-object v1
.end method

.method public c(I)V
    .locals 5

    iget v0, p0, Laj;->b:I

    iget v1, p0, Laj;->c:I

    const/4 v2, 0x0

    if-gt p1, v1, :cond_0

    if-gt v0, p1, :cond_0

    const/4 v2, 0x1

    :cond_0
    if-nez v2, :cond_1

    const-string v2, ". Valid range is ["

    const-string v3, " , "

    const-string v4, "Invalid offset: "

    invoke-static {p1, v4, v0, v2, v3}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v0, 0x5d

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ltw0;->a(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public d()V
    .locals 2

    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/util/ParsableByteArray;

    sget-object v1, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    invoke-virtual {v0, v1}, Landroidx/media3/common/util/ParsableByteArray;->reset([B)V

    return-void
.end method

.method public get(I)Ljava/lang/Object;
    .locals 2

    monitor-enter p0

    :try_start_0
    iget v0, p0, Laj;->c:I

    if-lez v0, :cond_2

    monitor-enter p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_0
    :try_start_1
    iget v0, p0, Laj;->c:I

    if-lez v0, :cond_1

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, LQz0;

    invoke-virtual {v0}, LQz0;->B()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    iget-object v1, p0, Laj;->d:Ljava/lang/Object;

    check-cast v1, LQz0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LNo;->d(Landroid/graphics/Bitmap;)I

    move-result v0

    iget v1, p0, Laj;->c:I

    sub-int/2addr v1, v0

    iput v1, p0, Laj;->c:I

    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, Loq1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_2

    :cond_1
    :goto_1
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_3

    :goto_2
    :try_start_3
    monitor-exit p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p1

    :cond_2
    :goto_3
    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, LQz0;

    invoke-virtual {v0, p1}, LQz0;->k(I)Landroid/graphics/Bitmap;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object p1, p0, Laj;->d:Ljava/lang/Object;

    check-cast p1, LQz0;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, LNo;->d(Landroid/graphics/Bitmap;)I

    move-result p1

    iget v1, p0, Laj;->c:I

    sub-int/2addr v1, p1

    iput v1, p0, Laj;->c:I

    iget-object p1, p0, Laj;->e:Ljava/lang/Object;

    check-cast p1, Loq1;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    monitor-exit p0

    return-object v0

    :catchall_1
    move-exception p1

    goto :goto_4

    :cond_3
    :try_start_5
    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, Loq1;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, Landroid/graphics/Bitmap$Config;->ALPHA_8:Landroid/graphics/Bitmap$Config;

    const/4 v1, 0x1

    invoke-static {v1, p1, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    monitor-exit p0

    return-object p1

    :goto_4
    :try_start_6
    monitor-exit p0
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    throw p1
.end method

.method public m()V
    .locals 1

    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, Ljava/io/OutputStream;

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Laj;->x()V

    :cond_0
    return-void
.end method

.method public n()I
    .locals 4

    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, LOw;

    if-nez v0, :cond_0

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    return v0

    :cond_0
    iget-object v1, p0, Laj;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    iget v2, p0, Laj;->c:I

    iget v3, p0, Laj;->b:I

    sub-int/2addr v2, v3

    sub-int/2addr v1, v2

    iget v2, v0, LOw;->b:I

    invoke-virtual {v0}, LOw;->d()I

    move-result v0

    sub-int/2addr v2, v0

    add-int/2addr v2, v1

    return v2
.end method

.method public o(I)Z
    .locals 4

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    iget v1, p0, Laj;->b:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iget v3, p0, Laj;->c:I

    if-gt p1, v3, :cond_2

    if-gt v1, p1, :cond_2

    invoke-static {v0, p1}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->isLetterOrDigit(I)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    sub-int/2addr p1, v2

    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->isSurrogate(C)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, LOZ;->d()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {}, LOZ;->a()LOZ;

    move-result-object v1

    invoke-virtual {v1}, LOZ;->c()I

    move-result v3

    if-ne v3, v2, :cond_2

    invoke-virtual {v1, p1, v0}, LOZ;->b(ILjava/lang/CharSequence;)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_2

    :goto_0
    return v2

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public p(I)Z
    .locals 2

    iget v0, p0, Laj;->b:I

    add-int/lit8 v0, v0, 0x1

    iget v1, p0, Laj;->c:I

    if-gt p1, v1, :cond_0

    if-gt v0, p1, :cond_0

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0, p1}, Ljava/lang/Character;->codePointBefore(Ljava/lang/CharSequence;I)I

    move-result p1

    invoke-static {p1}, LGu2;->c(I)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public q(I)Z
    .locals 2

    invoke-virtual {p0, p1}, Laj;->c(I)V

    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, Ljava/text/BreakIterator;

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->isBoundary(I)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0, p1}, Laj;->s(I)Z

    move-result v0

    if-eqz v0, :cond_0

    add-int/lit8 v0, p1, -0x1

    invoke-virtual {p0, v0}, Laj;->s(I)Z

    move-result v0

    if-eqz v0, :cond_0

    add-int/lit8 v0, p1, 0x1

    invoke-virtual {p0, v0}, Laj;->s(I)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_0
    const/4 v0, 0x1

    if-lez p1, :cond_1

    iget-object v1, p0, Laj;->d:Ljava/lang/Object;

    check-cast v1, Ljava/lang/CharSequence;

    invoke-interface {v1}, Ljava/lang/CharSequence;->length()I

    move-result v1

    sub-int/2addr v1, v0

    if-ge p1, v1, :cond_1

    invoke-virtual {p0, p1}, Laj;->r(I)Z

    move-result v1

    if-nez v1, :cond_2

    add-int/2addr p1, v0

    invoke-virtual {p0, p1}, Laj;->r(I)Z

    move-result p1

    if-nez p1, :cond_2

    :cond_1
    return v0

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public r(I)Z
    .locals 5

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    add-int/lit8 v1, p1, -0x1

    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    invoke-static {v2}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    move-result-object v2

    sget-object v3, Ljava/lang/Character$UnicodeBlock;->HIRAGANA:Ljava/lang/Character$UnicodeBlock;

    invoke-static {v2, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v2

    invoke-static {v2}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    move-result-object v2

    sget-object v4, Ljava/lang/Character$UnicodeBlock;->KATAKANA:Ljava/lang/Character$UnicodeBlock;

    invoke-static {v2, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_1

    :cond_0
    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result p1

    invoke-static {p1}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    move-result-object p1

    invoke-static {p1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-interface {v0, v1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result p1

    invoke-static {p1}, Ljava/lang/Character$UnicodeBlock;->of(C)Ljava/lang/Character$UnicodeBlock;

    move-result-object p1

    sget-object v0, Ljava/lang/Character$UnicodeBlock;->KATAKANA:Ljava/lang/Character$UnicodeBlock;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_1
    const/4 p1, 0x1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public s(I)Z
    .locals 4

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    iget v1, p0, Laj;->b:I

    iget v2, p0, Laj;->c:I

    if-ge p1, v2, :cond_2

    if-gt v1, p1, :cond_2

    invoke-static {v0, p1}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->isLetterOrDigit(I)Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {v0, p1}, Ljava/lang/CharSequence;->charAt(I)C

    move-result v1

    invoke-static {v1}, Ljava/lang/Character;->isSurrogate(C)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-static {}, LOZ;->d()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {}, LOZ;->a()LOZ;

    move-result-object v1

    invoke-virtual {v1}, LOZ;->c()I

    move-result v3

    if-ne v3, v2, :cond_2

    invoke-virtual {v1, p1, v0}, LOZ;->b(ILjava/lang/CharSequence;)I

    move-result p1

    const/4 v0, -0x1

    if-eq p1, v0, :cond_2

    :goto_0
    return v2

    :cond_2
    const/4 p1, 0x0

    return p1
.end method

.method public t(I)Z
    .locals 2

    iget v0, p0, Laj;->b:I

    iget v1, p0, Laj;->c:I

    if-ge p1, v1, :cond_0

    if-gt v0, p1, :cond_0

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/CharSequence;

    invoke-static {v0, p1}, Ljava/lang/Character;->codePointAt(Ljava/lang/CharSequence;I)I

    move-result p1

    invoke-static {p1}, LGu2;->c(I)Z

    move-result p1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    iget v0, p0, Laj;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, LOw;

    if-nez v0, :cond_0

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    goto :goto_0

    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, Laj;->d:Ljava/lang/Object;

    check-cast v2, Ljava/lang/String;

    iget v3, p0, Laj;->b:I

    const/4 v4, 0x0

    invoke-virtual {v1, v2, v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    iget-object v2, v0, LOw;->e:Ljava/lang/Object;

    check-cast v2, [C

    iget v3, v0, LOw;->c:I

    invoke-virtual {v1, v2, v4, v3}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    iget-object v2, v0, LOw;->e:Ljava/lang/Object;

    check-cast v2, [C

    iget v3, v0, LOw;->d:I

    iget v0, v0, LOw;->b:I

    sub-int/2addr v0, v3

    invoke-virtual {v1, v2, v3, v0}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    iget-object v0, p0, Laj;->d:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iget v2, p0, Laj;->c:I

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    invoke-virtual {v1, v0, v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x4
        :pswitch_0
    .end packed-switch
.end method

.method public v(I)I
    .locals 1

    invoke-virtual {p0, p1}, Laj;->c(I)V

    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, Ljava/text/BreakIterator;

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->following(I)I

    move-result p1

    add-int/lit8 v0, p1, -0x1

    invoke-virtual {p0, v0}, Laj;->s(I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Laj;->s(I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Laj;->r(I)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Laj;->v(I)I

    move-result p1

    :cond_0
    return p1
.end method

.method public w(I)I
    .locals 1

    invoke-virtual {p0, p1}, Laj;->c(I)V

    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, Ljava/text/BreakIterator;

    invoke-virtual {v0, p1}, Ljava/text/BreakIterator;->preceding(I)I

    move-result p1

    invoke-virtual {p0, p1}, Laj;->s(I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Laj;->o(I)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1}, Laj;->r(I)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Laj;->w(I)I

    move-result p1

    :cond_0
    return p1
.end method

.method public x()V
    .locals 4

    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, Ljava/io/OutputStream;

    if-eqz v0, :cond_0

    iget-object v1, p0, Laj;->d:Ljava/lang/Object;

    check-cast v1, [B

    iget v2, p0, Laj;->c:I

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v3, v2}, Ljava/io/OutputStream;->write([BII)V

    iput v3, p0, Laj;->c:I

    return-void

    :cond_0
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream$OutOfSpaceException;

    invoke-direct {v0}, Lkotlin/reflect/jvm/internal/impl/protobuf/CodedOutputStream$OutOfSpaceException;-><init>()V

    throw v0
.end method

.method public y(IILjava/lang/String;)V
    .locals 8

    if-gt p1, p2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "start index must be less than or equal to end index: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " > "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_0
    if-ltz p1, :cond_1

    goto :goto_1

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "start must be non-negative, but was "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ltw0;->a(Ljava/lang/String;)V

    :goto_1
    iget-object v0, p0, Laj;->e:Ljava/lang/Object;

    check-cast v0, LOw;

    const/4 v1, 0x0

    if-nez v0, :cond_2

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v0

    add-int/lit16 v0, v0, 0x80

    const/16 v2, 0xff

    invoke-static {v2, v0}, Ljava/lang/Math;->max(II)I

    move-result v0

    new-array v2, v0, [C

    const/16 v3, 0x40

    invoke-static {p1, v3}, Ljava/lang/Math;->min(II)I

    move-result v4

    iget-object v5, p0, Laj;->d:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    sub-int/2addr v5, p2

    invoke-static {v5, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget-object v5, p0, Laj;->d:Ljava/lang/Object;

    check-cast v5, Ljava/lang/String;

    sub-int v6, p1, v4

    const-string v7, "null cannot be cast to non-null type java.lang.String"

    invoke-static {v5, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v5, v6, p1, v2, v1}, Ljava/lang/String;->getChars(II[CI)V

    iget-object p1, p0, Laj;->d:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    sub-int v5, v0, v3

    add-int/2addr v3, p2

    invoke-static {p1, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, p2, v3, v2, v5}, Ljava/lang/String;->getChars(II[CI)V

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p1

    invoke-virtual {p3, v1, p1, v2, v4}, Ljava/lang/String;->getChars(II[CI)V

    new-instance p1, LOw;

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p2

    add-int/2addr p2, v4

    const/4 p3, 0x1

    invoke-direct {p1, p3}, LOw;-><init>(I)V

    iput v0, p1, LOw;->b:I

    iput-object v2, p1, LOw;->e:Ljava/lang/Object;

    iput p2, p1, LOw;->c:I

    iput v5, p1, LOw;->d:I

    iput-object p1, p0, Laj;->e:Ljava/lang/Object;

    iput v6, p0, Laj;->b:I

    iput v3, p0, Laj;->c:I

    return-void

    :cond_2
    iget v2, p0, Laj;->b:I

    sub-int v3, p1, v2

    sub-int v2, p2, v2

    if-ltz v3, :cond_8

    iget v4, v0, LOw;->b:I

    invoke-virtual {v0}, LOw;->d()I

    move-result v5

    sub-int/2addr v4, v5

    if-le v2, v4, :cond_3

    goto/16 :goto_5

    :cond_3
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p1

    sub-int p2, v2, v3

    sub-int/2addr p1, p2

    invoke-virtual {v0}, LOw;->d()I

    move-result p2

    if-gt p1, p2, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v0}, LOw;->d()I

    move-result p2

    sub-int/2addr p1, p2

    iget p2, v0, LOw;->b:I

    :goto_2
    mul-int/lit8 p2, p2, 0x2

    iget v4, v0, LOw;->b:I

    sub-int v4, p2, v4

    if-ge v4, p1, :cond_5

    goto :goto_2

    :cond_5
    new-array p1, p2, [C

    iget-object v4, v0, LOw;->e:Ljava/lang/Object;

    check-cast v4, [C

    iget v5, v0, LOw;->c:I

    invoke-static {v4, p1, v1, v1, v5}, Lli;->h0([C[CIII)V

    iget v4, v0, LOw;->b:I

    iget v5, v0, LOw;->d:I

    sub-int/2addr v4, v5

    sub-int v6, p2, v4

    iget-object v7, v0, LOw;->e:Ljava/lang/Object;

    check-cast v7, [C

    add-int/2addr v4, v5

    invoke-static {v7, p1, v6, v5, v4}, Lli;->h0([C[CIII)V

    iput-object p1, v0, LOw;->e:Ljava/lang/Object;

    iput p2, v0, LOw;->b:I

    iput v6, v0, LOw;->d:I

    :goto_3
    iget p1, v0, LOw;->c:I

    if-ge v3, p1, :cond_6

    if-gt v2, p1, :cond_6

    sub-int p2, p1, v2

    iget-object v4, v0, LOw;->e:Ljava/lang/Object;

    check-cast v4, [C

    iget v5, v0, LOw;->d:I

    sub-int/2addr v5, p2

    invoke-static {v4, v4, v5, v2, p1}, Lli;->h0([C[CIII)V

    iput v3, v0, LOw;->c:I

    iget p1, v0, LOw;->d:I

    sub-int/2addr p1, p2

    iput p1, v0, LOw;->d:I

    goto :goto_4

    :cond_6
    if-ge v3, p1, :cond_7

    if-lt v2, p1, :cond_7

    invoke-virtual {v0}, LOw;->d()I

    move-result p1

    add-int/2addr p1, v2

    iput p1, v0, LOw;->d:I

    iput v3, v0, LOw;->c:I

    goto :goto_4

    :cond_7
    invoke-virtual {v0}, LOw;->d()I

    move-result p1

    add-int/2addr p1, v3

    invoke-virtual {v0}, LOw;->d()I

    move-result p2

    add-int/2addr p2, v2

    iget v2, v0, LOw;->d:I

    sub-int v3, p1, v2

    iget-object v4, v0, LOw;->e:Ljava/lang/Object;

    check-cast v4, [C

    iget v5, v0, LOw;->c:I

    invoke-static {v4, v4, v5, v2, p1}, Lli;->h0([C[CIII)V

    iget p1, v0, LOw;->c:I

    add-int/2addr p1, v3

    iput p1, v0, LOw;->c:I

    iput p2, v0, LOw;->d:I

    :goto_4
    iget-object p1, v0, LOw;->e:Ljava/lang/Object;

    check-cast p1, [C

    iget p2, v0, LOw;->c:I

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result v2

    invoke-virtual {p3, v1, v2, p1, p2}, Ljava/lang/String;->getChars(II[CI)V

    iget p1, v0, LOw;->c:I

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p2

    add-int/2addr p2, p1

    iput p2, v0, LOw;->c:I

    return-void

    :cond_8
    :goto_5
    invoke-virtual {p0}, Laj;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Laj;->d:Ljava/lang/Object;

    const/4 v0, 0x0

    iput-object v0, p0, Laj;->e:Ljava/lang/Object;

    const/4 v0, -0x1

    iput v0, p0, Laj;->b:I

    iput v0, p0, Laj;->c:I

    invoke-virtual {p0, p1, p2, p3}, Laj;->y(IILjava/lang/String;)V

    return-void
.end method

.method public z(II)V
    .locals 1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Laj;->L(II)V

    invoke-virtual {p0, p2}, Laj;->B(I)V

    return-void
.end method
