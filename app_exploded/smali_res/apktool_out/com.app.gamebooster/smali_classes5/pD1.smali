.class public LpD1;
.super Lc1;
.source "SourceFile"


# instance fields
.field public final f:LK71;

.field public final g:[C

.field public h:I

.field public final i:LNh;


# direct methods
.method public constructor <init>(LK71;[C)V
    .locals 0

    invoke-direct {p0}, Lc1;-><init>()V

    iput-object p1, p0, LpD1;->f:LK71;

    iput-object p2, p0, LpD1;->g:[C

    const/16 p1, 0x80

    iput p1, p0, LpD1;->h:I

    new-instance p1, LNh;

    invoke-direct {p1, p2}, LNh;-><init>([C)V

    iput-object p1, p0, LpD1;->i:LNh;

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LpD1;->H(I)V

    return-void
.end method


# virtual methods
.method public final A(I)I
    .locals 2

    iget-object v0, p0, LpD1;->i:LNh;

    iget v1, v0, LNh;->b:I

    if-ge p1, v1, :cond_0

    return p1

    :cond_0
    iput p1, p0, Lc1;->b:I

    invoke-virtual {p0}, LpD1;->n()V

    iget p1, p0, Lc1;->b:I

    if-nez p1, :cond_2

    invoke-interface {v0}, Ljava/lang/CharSequence;->length()I

    move-result p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    return p1

    :cond_2
    :goto_0
    const/4 p1, -0x1

    return p1
.end method

.method public D()I
    .locals 3

    iget v0, p0, Lc1;->b:I

    :goto_0
    invoke-virtual {p0, v0}, LpD1;->A(I)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    iget-object v1, p0, LpD1;->i:LNh;

    iget-object v1, v1, LNh;->a:[C

    aget-char v1, v1, v0

    const/16 v2, 0x20

    if-eq v1, v2, :cond_0

    const/16 v2, 0xa

    if-eq v1, v2, :cond_0

    const/16 v2, 0xd

    if-eq v1, v2, :cond_0

    const/16 v2, 0x9

    if-ne v1, v2, :cond_1

    :cond_0
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    iput v0, p0, Lc1;->b:I

    return v0
.end method

.method public final E(II)Ljava/lang/String;
    .locals 2

    iget-object v0, p0, LpD1;->i:LNh;

    iget-object v1, v0, LNh;->a:[C

    iget v0, v0, LNh;->b:I

    invoke-static {p2, v0}, Ljava/lang/Math;->min(II)I

    move-result p2

    invoke-static {v1, p1, p2}, LE12;->i0([CII)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public final H(I)V
    .locals 6

    iget-object v0, p0, LpD1;->i:LNh;

    iget-object v1, v0, LNh;->a:[C

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    iget v3, p0, Lc1;->b:I

    add-int v4, v3, p1

    invoke-static {v1, v1, v2, v3, v4}, Lli;->h0([C[CIII)V

    :cond_0
    iget v3, v0, LNh;->b:I

    :goto_0
    if-eq p1, v3, :cond_2

    sub-int v4, v3, p1

    iget-object v5, p0, LpD1;->f:LK71;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v5, v5, LK71;->b:Ljava/lang/Object;

    check-cast v5, Lew;

    invoke-virtual {v5, v1, p1, v4}, Lew;->a([CII)I

    move-result v4

    const/4 v5, -0x1

    if-ne v4, v5, :cond_1

    iget-object v1, v0, LNh;->a:[C

    array-length v1, v1

    invoke-static {v1, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, v0, LNh;->b:I

    iput v5, p0, LpD1;->h:I

    goto :goto_1

    :cond_1
    add-int/2addr p1, v4

    goto :goto_0

    :cond_2
    :goto_1
    iput v2, p0, Lc1;->b:I

    return-void
.end method

.method public final I()V
    .locals 4

    sget-object v0, LVv;->c:LVv;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "array"

    iget-object v2, p0, LpD1;->g:[C

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v1, v2

    const/16 v3, 0x4000

    if-ne v1, v3, :cond_0

    invoke-virtual {v0, v2}, LXr;->a([C)V

    return-void

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Inconsistent internal invariant: unexpected array size "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length v1, v2

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final b(II)V
    .locals 2

    iget-object v0, p0, Lc1;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/StringBuilder;

    iget-object v1, p0, LpD1;->i:LNh;

    iget-object v1, v1, LNh;->a:[C

    sub-int/2addr p2, p1

    invoke-virtual {v0, v1, p1, p2}, Ljava/lang/StringBuilder;->append([CII)Ljava/lang/StringBuilder;

    return-void
.end method

.method public c()Z
    .locals 3

    invoke-virtual {p0}, LpD1;->n()V

    iget v0, p0, Lc1;->b:I

    :goto_0
    invoke-virtual {p0, v0}, LpD1;->A(I)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_2

    iget-object v1, p0, LpD1;->i:LNh;

    iget-object v1, v1, LNh;->a:[C

    aget-char v1, v1, v0

    const/16 v2, 0x20

    if-eq v1, v2, :cond_1

    const/16 v2, 0xa

    if-eq v1, v2, :cond_1

    const/16 v2, 0xd

    if-eq v1, v2, :cond_1

    const/16 v2, 0x9

    if-ne v1, v2, :cond_0

    goto :goto_1

    :cond_0
    iput v0, p0, Lc1;->b:I

    invoke-static {v1}, Lc1;->w(C)Z

    move-result v0

    return v0

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    iput v0, p0, Lc1;->b:I

    const/4 v0, 0x0

    return v0
.end method

.method public final e()Ljava/lang/String;
    .locals 8

    const/16 v0, 0x22

    invoke-virtual {p0, v0}, LpD1;->h(C)V

    iget v1, p0, Lc1;->b:I

    iget-object v2, p0, LpD1;->i:LNh;

    iget v3, v2, LNh;->b:I

    iget-object v4, v2, LNh;->a:[C

    move v5, v1

    :goto_0
    const/4 v6, -0x1

    if-ge v5, v3, :cond_1

    aget-char v7, v4, v5

    if-ne v7, v0, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    move v5, v6

    :goto_1
    if-ne v5, v6, :cond_3

    invoke-virtual {p0, v1}, LpD1;->A(I)I

    move-result v0

    if-eq v0, v6, :cond_2

    iget v1, p0, Lc1;->b:I

    invoke-virtual {p0, v2, v1, v0}, Lc1;->k(Ljava/lang/CharSequence;II)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_2
    const/4 v0, 0x1

    invoke-static {p0, v0}, Lc1;->s(Lc1;B)V

    const/4 v0, 0x0

    throw v0

    :cond_3
    move v0, v1

    :goto_2
    if-ge v0, v5, :cond_5

    aget-char v3, v4, v0

    const/16 v6, 0x5c

    if-ne v3, v6, :cond_4

    iget v1, p0, Lc1;->b:I

    invoke-virtual {p0, v2, v1, v0}, Lc1;->k(Ljava/lang/CharSequence;II)Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_5
    add-int/lit8 v0, v5, 0x1

    iput v0, p0, Lc1;->b:I

    iget v0, v2, LNh;->b:I

    invoke-static {v5, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-static {v4, v1, v0}, LE12;->i0([CII)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public f()B
    .locals 3

    invoke-virtual {p0}, LpD1;->n()V

    iget v0, p0, Lc1;->b:I

    :goto_0
    invoke-virtual {p0, v0}, LpD1;->A(I)I

    move-result v0

    const/4 v1, -0x1

    if-eq v0, v1, :cond_1

    add-int/lit8 v1, v0, 0x1

    iget-object v2, p0, LpD1;->i:LNh;

    iget-object v2, v2, LNh;->a:[C

    aget-char v0, v2, v0

    invoke-static {v0}, LCg2;->r(C)B

    move-result v0

    const/4 v2, 0x3

    if-eq v0, v2, :cond_0

    iput v1, p0, Lc1;->b:I

    return v0

    :cond_0
    move v0, v1

    goto :goto_0

    :cond_1
    iput v0, p0, Lc1;->b:I

    const/16 v0, 0xa

    return v0
.end method

.method public h(C)V
    .locals 4

    invoke-virtual {p0}, LpD1;->n()V

    iget v0, p0, Lc1;->b:I

    :goto_0
    invoke-virtual {p0, v0}, LpD1;->A(I)I

    move-result v0

    const/4 v1, -0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_3

    add-int/lit8 v1, v0, 0x1

    iget-object v3, p0, LpD1;->i:LNh;

    iget-object v3, v3, LNh;->a:[C

    aget-char v0, v3, v0

    const/16 v3, 0x20

    if-eq v0, v3, :cond_2

    const/16 v3, 0xa

    if-eq v0, v3, :cond_2

    const/16 v3, 0xd

    if-eq v0, v3, :cond_2

    const/16 v3, 0x9

    if-ne v0, v3, :cond_0

    goto :goto_1

    :cond_0
    iput v1, p0, Lc1;->b:I

    if-ne v0, p1, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0, p1}, Lc1;->G(C)V

    throw v2

    :cond_2
    :goto_1
    move v0, v1

    goto :goto_0

    :cond_3
    iput v0, p0, Lc1;->b:I

    invoke-virtual {p0, p1}, Lc1;->G(C)V

    throw v2
.end method

.method public final n()V
    .locals 2

    iget v0, p0, Lc1;->b:I

    iget-object v1, p0, LpD1;->i:LNh;

    iget v1, v1, LNh;->b:I

    sub-int/2addr v1, v0

    iget v0, p0, LpD1;->h:I

    if-le v1, v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0, v1}, LpD1;->H(I)V

    return-void
.end method

.method public final u()Ljava/lang/CharSequence;
    .locals 1

    iget-object v0, p0, LpD1;->i:LNh;

    return-object v0
.end method

.method public final x(Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    const-string v0, "keyToMatch"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method
