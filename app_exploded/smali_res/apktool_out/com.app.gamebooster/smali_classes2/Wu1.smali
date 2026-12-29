.class public final LWu1;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LWu1$a;
    }
.end annotation


# instance fields
.field public a:[B

.field public b:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, LWu1$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LWu1$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x40

    new-array v0, v0, [B

    iput-object v0, p0, LWu1;->a:[B

    return-void
.end method


# virtual methods
.method public final a(I)V
    .locals 3

    iget v0, p0, LWu1;->b:I

    add-int/2addr v0, p1

    iget-object v1, p0, LWu1;->a:[B

    array-length v2, v1

    if-gt v0, v2, :cond_0

    return-void

    :cond_0
    array-length v0, v1

    :goto_0
    mul-int/lit8 v0, v0, 0x2

    iget v1, p0, LWu1;->b:I

    add-int/2addr v1, p1

    if-ge v0, v1, :cond_1

    goto :goto_0

    :cond_1
    iget-object p1, p0, LWu1;->a:[B

    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object p1

    const-string v0, "copyOf(...)"

    invoke-static {p1, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, LWu1;->a:[B

    return-void
.end method

.method public final b()[B
    .locals 2

    iget-object v0, p0, LWu1;->a:[B

    iget v1, p0, LWu1;->b:I

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v0

    const-string v1, "copyOf(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final c(IJ)V
    .locals 5

    shl-int/lit8 p1, p1, 0x3

    or-int/lit8 p1, p1, 0x1

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, LWu1;->f(J)V

    const/16 p1, 0x8

    invoke-virtual {p0, p1}, LWu1;->a(I)V

    const/4 v0, 0x0

    :goto_0
    if-ge v0, p1, :cond_0

    iget-object v1, p0, LWu1;->a:[B

    iget v2, p0, LWu1;->b:I

    add-int/lit8 v3, v2, 0x1

    iput v3, p0, LWu1;->b:I

    const-wide/16 v3, 0xff

    and-long/2addr v3, p2

    long-to-int v3, v3

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    ushr-long/2addr p2, p1

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final d(I[B)V
    .locals 6

    shl-int/lit8 p1, p1, 0x3

    or-int/lit8 p1, p1, 0x2

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, LWu1;->f(J)V

    array-length p1, p2

    int-to-long v0, p1

    invoke-virtual {p0, v0, v1}, LWu1;->f(J)V

    array-length p1, p2

    invoke-virtual {p0, p1}, LWu1;->a(I)V

    iget-object v1, p0, LWu1;->a:[B

    iget v2, p0, LWu1;->b:I

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v3, 0x0

    move-object v0, p2

    invoke-static/range {v0 .. v5}, Lli;->l0([B[BIIII)V

    iget p1, p0, LWu1;->b:I

    array-length p2, v0

    add-int/2addr p1, p2

    iput p1, p0, LWu1;->b:I

    return-void
.end method

.method public final e(ILjava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, Lfw;->a:Ljava/nio/charset/Charset;

    invoke-virtual {p2, v0}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object p2

    const-string v0, "getBytes(...)"

    invoke-static {p2, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LWu1;->d(I[B)V

    return-void
.end method

.method public final f(J)V
    .locals 4

    const/16 v0, 0xa

    invoke-virtual {p0, v0}, LWu1;->a(I)V

    :goto_0
    const-wide/16 v0, 0x7f

    and-long/2addr v0, p1

    long-to-int v0, v0

    const/4 v1, 0x7

    ushr-long/2addr p1, v1

    const-wide/16 v1, 0x0

    cmp-long v1, p1, v1

    if-eqz v1, :cond_0

    iget-object v1, p0, LWu1;->a:[B

    iget v2, p0, LWu1;->b:I

    add-int/lit8 v3, v2, 0x1

    iput v3, p0, LWu1;->b:I

    or-int/lit16 v0, v0, 0x80

    int-to-byte v0, v0

    aput-byte v0, v1, v2

    goto :goto_0

    :cond_0
    iget-object p1, p0, LWu1;->a:[B

    iget p2, p0, LWu1;->b:I

    add-int/lit8 v1, p2, 0x1

    iput v1, p0, LWu1;->b:I

    int-to-byte v0, v0

    aput-byte v0, p1, p2

    return-void
.end method
