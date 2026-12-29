.class public final LXu;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:[B

.field public c:I

.field public d:I

.field public e:I


# direct methods
.method public constructor <init>(II)V
    .locals 1

    const/4 v0, 0x0

    iput v0, p0, LXu;->a:I

    .line 10
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 11
    iput p1, p0, LXu;->c:I

    .line 12
    iput p2, p0, LXu;->d:I

    mul-int/lit8 p2, p2, 0x2

    add-int/lit8 p2, p2, -0x1

    .line 13
    new-array p1, p2, [B

    iput-object p1, p0, LXu;->b:[B

    const/4 p1, 0x0

    .line 14
    iput p1, p0, LXu;->e:I

    return-void
.end method

.method public constructor <init>([B)V
    .locals 1

    const/4 v0, 0x2

    iput v0, p0, LXu;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, LXu;->b:[B

    .line 3
    array-length p1, p1

    iput p1, p0, LXu;->c:I

    return-void
.end method

.method public constructor <init>([BII)V
    .locals 1

    const/4 v0, 0x1

    iput v0, p0, LXu;->a:I

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    iput-object p1, p0, LXu;->b:[B

    .line 6
    iput p2, p0, LXu;->d:I

    .line 7
    iput p3, p0, LXu;->c:I

    const/4 p1, 0x0

    .line 8
    iput p1, p0, LXu;->e:I

    .line 9
    invoke-virtual {p0}, LXu;->a()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    iget v0, p0, LXu;->d:I

    if-ltz v0, :cond_1

    iget v1, p0, LXu;->c:I

    if-lt v0, v1, :cond_0

    if-ne v0, v1, :cond_1

    iget v0, p0, LXu;->e:I

    if-nez v0, :cond_1

    :cond_0
    const/4 v0, 0x1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    return-void
.end method

.method public b(I)Z
    .locals 4

    iget v0, p0, LXu;->d:I

    div-int/lit8 v1, p1, 0x8

    add-int v2, v0, v1

    iget v3, p0, LXu;->e:I

    add-int/2addr v3, p1

    mul-int/lit8 v1, v1, 0x8

    sub-int/2addr v3, v1

    const/4 p1, 0x7

    if-le v3, p1, :cond_0

    add-int/lit8 v2, v2, 0x1

    add-int/lit8 v3, v3, -0x8

    :cond_0
    const/4 p1, 0x1

    :cond_1
    :goto_0
    add-int/2addr v0, p1

    if-gt v0, v2, :cond_2

    iget v1, p0, LXu;->c:I

    if-ge v2, v1, :cond_2

    invoke-virtual {p0, v0}, LXu;->h(I)Z

    move-result v1

    if-eqz v1, :cond_1

    add-int/lit8 v2, v2, 0x1

    add-int/lit8 v0, v0, 0x2

    goto :goto_0

    :cond_2
    iget v0, p0, LXu;->c:I

    if-lt v2, v0, :cond_4

    if-ne v2, v0, :cond_3

    if-nez v3, :cond_3

    goto :goto_1

    :cond_3
    const/4 p1, 0x0

    :cond_4
    :goto_1
    return p1
.end method

.method public c()Z
    .locals 7

    iget v0, p0, LXu;->d:I

    iget v1, p0, LXu;->e:I

    const/4 v2, 0x0

    move v3, v2

    :goto_0
    iget v4, p0, LXu;->d:I

    iget v5, p0, LXu;->c:I

    if-ge v4, v5, :cond_0

    invoke-virtual {p0}, LXu;->d()Z

    move-result v4

    if-nez v4, :cond_0

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iget v4, p0, LXu;->d:I

    iget v5, p0, LXu;->c:I

    const/4 v6, 0x1

    if-ne v4, v5, :cond_1

    move v4, v6

    goto :goto_1

    :cond_1
    move v4, v2

    :goto_1
    iput v0, p0, LXu;->d:I

    iput v1, p0, LXu;->e:I

    if-nez v4, :cond_2

    mul-int/lit8 v3, v3, 0x2

    add-int/2addr v3, v6

    invoke-virtual {p0, v3}, LXu;->b(I)Z

    move-result v0

    if-eqz v0, :cond_2

    return v6

    :cond_2
    return v2
.end method

.method public d()Z
    .locals 3

    iget v0, p0, LXu;->a:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LXu;->b:[B

    iget v1, p0, LXu;->d:I

    aget-byte v0, v0, v1

    and-int/lit16 v0, v0, 0xff

    iget v1, p0, LXu;->e:I

    shr-int/2addr v0, v1

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0, v1}, LXu;->j(I)V

    return v0

    :pswitch_0
    iget-object v0, p0, LXu;->b:[B

    iget v1, p0, LXu;->d:I

    aget-byte v0, v0, v1

    const/16 v1, 0x80

    iget v2, p0, LXu;->e:I

    shr-int/2addr v1, v2

    and-int/2addr v0, v1

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    invoke-virtual {p0}, LXu;->i()V

    return v0

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public e(I)I
    .locals 9

    iget v0, p0, LXu;->a:I

    packed-switch v0, :pswitch_data_0

    iget v0, p0, LXu;->d:I

    iget v1, p0, LXu;->e:I

    rsub-int/lit8 v1, v1, 0x8

    invoke-static {p1, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    iget-object v2, p0, LXu;->b:[B

    add-int/lit8 v3, v0, 0x1

    aget-byte v0, v2, v0

    const/16 v4, 0xff

    and-int/2addr v0, v4

    iget v5, p0, LXu;->e:I

    shr-int/2addr v0, v5

    rsub-int/lit8 v5, v1, 0x8

    shr-int v5, v4, v5

    and-int/2addr v0, v5

    :goto_0
    if-ge v1, p1, :cond_0

    add-int/lit8 v5, v3, 0x1

    aget-byte v3, v2, v3

    and-int/2addr v3, v4

    shl-int/2addr v3, v1

    or-int/2addr v0, v3

    add-int/lit8 v1, v1, 0x8

    move v3, v5

    goto :goto_0

    :cond_0
    rsub-int/lit8 v1, p1, 0x20

    const/4 v2, -0x1

    ushr-int v1, v2, v1

    and-int/2addr v0, v1

    invoke-virtual {p0, p1}, LXu;->j(I)V

    return v0

    :pswitch_0
    iget v0, p0, LXu;->e:I

    add-int/2addr v0, p1

    iput v0, p0, LXu;->e:I

    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget v2, p0, LXu;->e:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    const/16 v5, 0x8

    if-le v2, v5, :cond_2

    add-int/lit8 v2, v2, -0x8

    iput v2, p0, LXu;->e:I

    iget-object v5, p0, LXu;->b:[B

    iget v6, p0, LXu;->d:I

    aget-byte v5, v5, v6

    and-int/lit16 v5, v5, 0xff

    shl-int v2, v5, v2

    or-int/2addr v1, v2

    add-int/lit8 v2, v6, 0x1

    invoke-virtual {p0, v2}, LXu;->h(I)Z

    move-result v2

    if-eqz v2, :cond_1

    goto :goto_2

    :cond_1
    move v3, v4

    :goto_2
    add-int/2addr v6, v3

    iput v6, p0, LXu;->d:I

    goto :goto_1

    :cond_2
    iget-object v6, p0, LXu;->b:[B

    iget v7, p0, LXu;->d:I

    aget-byte v6, v6, v7

    and-int/lit16 v6, v6, 0xff

    rsub-int/lit8 v8, v2, 0x8

    shr-int/2addr v6, v8

    or-int/2addr v1, v6

    rsub-int/lit8 p1, p1, 0x20

    const/4 v6, -0x1

    ushr-int p1, v6, p1

    and-int/2addr p1, v1

    if-ne v2, v5, :cond_4

    iput v0, p0, LXu;->e:I

    add-int/lit8 v0, v7, 0x1

    invoke-virtual {p0, v0}, LXu;->h(I)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_3

    :cond_3
    move v3, v4

    :goto_3
    add-int/2addr v7, v3

    iput v7, p0, LXu;->d:I

    :cond_4
    invoke-virtual {p0}, LXu;->a()V

    return p1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public f()I
    .locals 4

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    invoke-virtual {p0}, LXu;->d()Z

    move-result v2

    if-nez v2, :cond_0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x1

    shl-int v3, v2, v1

    sub-int/2addr v3, v2

    if-lez v1, :cond_1

    invoke-virtual {p0, v1}, LXu;->e(I)I

    move-result v0

    :cond_1
    add-int/2addr v3, v0

    return v3
.end method

.method public g()I
    .locals 3

    invoke-virtual {p0}, LXu;->f()I

    move-result v0

    rem-int/lit8 v1, v0, 0x2

    const/4 v2, 0x1

    if-nez v1, :cond_0

    const/4 v1, -0x1

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    add-int/2addr v0, v2

    div-int/lit8 v0, v0, 0x2

    mul-int/2addr v0, v1

    return v0
.end method

.method public h(I)Z
    .locals 3

    const/4 v0, 0x2

    if-gt v0, p1, :cond_0

    iget v0, p0, LXu;->c:I

    if-ge p1, v0, :cond_0

    iget-object v0, p0, LXu;->b:[B

    aget-byte v1, v0, p1

    const/4 v2, 0x3

    if-ne v1, v2, :cond_0

    add-int/lit8 v1, p1, -0x2

    aget-byte v1, v0, v1

    if-nez v1, :cond_0

    const/4 v1, 0x1

    sub-int/2addr p1, v1

    aget-byte p1, v0, p1

    if-nez p1, :cond_0

    return v1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public i()V
    .locals 3

    iget v0, p0, LXu;->e:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, LXu;->e:I

    const/16 v2, 0x8

    if-ne v0, v2, :cond_1

    const/4 v0, 0x0

    iput v0, p0, LXu;->e:I

    iget v0, p0, LXu;->d:I

    add-int/lit8 v2, v0, 0x1

    invoke-virtual {p0, v2}, LXu;->h(I)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v1, 0x2

    :cond_0
    add-int/2addr v0, v1

    iput v0, p0, LXu;->d:I

    :cond_1
    invoke-virtual {p0}, LXu;->a()V

    return-void
.end method

.method public j(I)V
    .locals 4

    iget v0, p0, LXu;->a:I

    packed-switch v0, :pswitch_data_0

    div-int/lit8 v0, p1, 0x8

    iget v1, p0, LXu;->d:I

    add-int/2addr v1, v0

    iput v1, p0, LXu;->d:I

    iget v2, p0, LXu;->e:I

    mul-int/lit8 v0, v0, 0x8

    sub-int/2addr p1, v0

    add-int/2addr p1, v2

    iput p1, p0, LXu;->e:I

    const/4 v0, 0x7

    const/4 v2, 0x1

    if-le p1, v0, :cond_0

    add-int/2addr v1, v2

    iput v1, p0, LXu;->d:I

    add-int/lit8 p1, p1, -0x8

    iput p1, p0, LXu;->e:I

    :cond_0
    iget p1, p0, LXu;->d:I

    if-ltz p1, :cond_1

    iget v0, p0, LXu;->c:I

    if-lt p1, v0, :cond_2

    if-ne p1, v0, :cond_1

    iget p1, p0, LXu;->e:I

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :cond_2
    :goto_0
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    return-void

    :pswitch_0
    iget v0, p0, LXu;->d:I

    div-int/lit8 v1, p1, 0x8

    add-int v2, v0, v1

    iput v2, p0, LXu;->d:I

    iget v3, p0, LXu;->e:I

    mul-int/lit8 v1, v1, 0x8

    sub-int/2addr p1, v1

    add-int/2addr p1, v3

    iput p1, p0, LXu;->e:I

    const/4 v1, 0x7

    if-le p1, v1, :cond_3

    add-int/lit8 v2, v2, 0x1

    iput v2, p0, LXu;->d:I

    add-int/lit8 p1, p1, -0x8

    iput p1, p0, LXu;->e:I

    :cond_3
    :goto_1
    add-int/lit8 v0, v0, 0x1

    iget p1, p0, LXu;->d:I

    if-gt v0, p1, :cond_4

    invoke-virtual {p0, v0}, LXu;->h(I)Z

    move-result p1

    if-eqz p1, :cond_3

    iget p1, p0, LXu;->d:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LXu;->d:I

    add-int/lit8 v0, v0, 0x2

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, LXu;->a()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method
