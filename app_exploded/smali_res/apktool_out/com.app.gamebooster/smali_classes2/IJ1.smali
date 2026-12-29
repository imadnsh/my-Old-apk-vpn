.class public final LIJ1;
.super Lvs;
.source "SourceFile"


# static fields
.field public static final h:[I


# instance fields
.field public final b:I

.field public final c:Lvs;

.field public final d:Lvs;

.field public final e:I

.field public final f:I

.field public g:I


# direct methods
.method static constructor <clinit>()V
    .locals 5

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    const/4 v1, 0x1

    move v2, v1

    :goto_0
    if-lez v1, :cond_0

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/2addr v2, v1

    move v4, v2

    move v2, v1

    move v1, v4

    goto :goto_0

    :cond_0
    const v1, 0x7fffffff

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    new-array v1, v1, [I

    sput-object v1, LIJ1;->h:[I

    const/4 v1, 0x0

    :goto_1
    sget-object v2, LIJ1;->h:[I

    array-length v3, v2

    if-ge v1, v3, :cond_1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    aput v3, v2, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public constructor <init>(Lvs;Lvs;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LIJ1;->g:I

    iput-object p1, p0, LIJ1;->c:Lvs;

    iput-object p2, p0, LIJ1;->d:Lvs;

    invoke-virtual {p1}, Lvs;->size()I

    move-result v0

    iput v0, p0, LIJ1;->e:I

    invoke-virtual {p2}, Lvs;->size()I

    move-result v1

    add-int/2addr v1, v0

    iput v1, p0, LIJ1;->b:I

    invoke-virtual {p1}, Lvs;->j()I

    move-result p1

    invoke-virtual {p2}, Lvs;->j()I

    move-result p2

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LIJ1;->f:I

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 12

    if-ne p1, p0, :cond_0

    goto :goto_3

    :cond_0
    instance-of v0, p1, Lvs;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    goto :goto_2

    :cond_1
    check-cast p1, Lvs;

    invoke-virtual {p1}, Lvs;->size()I

    move-result v0

    iget v2, p0, LIJ1;->b:I

    if-eq v2, v0, :cond_2

    goto :goto_2

    :cond_2
    if-nez v2, :cond_3

    goto :goto_3

    :cond_3
    iget v0, p0, LIJ1;->g:I

    if-eqz v0, :cond_4

    invoke-virtual {p1}, Lvs;->q()I

    move-result v0

    if-eqz v0, :cond_4

    iget v3, p0, LIJ1;->g:I

    if-eq v3, v0, :cond_4

    goto :goto_2

    :cond_4
    new-instance v0, LGJ1;

    invoke-direct {v0, p0}, LGJ1;-><init>(Lvs;)V

    invoke-virtual {v0}, LGJ1;->a()LOP0;

    move-result-object v3

    new-instance v4, LGJ1;

    invoke-direct {v4, p1}, LGJ1;-><init>(Lvs;)V

    invoke-virtual {v4}, LGJ1;->a()LOP0;

    move-result-object p1

    move v5, v1

    move v6, v5

    move v7, v6

    :goto_0
    iget-object v8, v3, LOP0;->b:[B

    array-length v8, v8

    sub-int/2addr v8, v5

    iget-object v9, p1, LOP0;->b:[B

    array-length v9, v9

    sub-int/2addr v9, v6

    invoke-static {v8, v9}, Ljava/lang/Math;->min(II)I

    move-result v10

    if-nez v5, :cond_5

    invoke-virtual {v3, p1, v6, v10}, LOP0;->u(LOP0;II)Z

    move-result v11

    goto :goto_1

    :cond_5
    invoke-virtual {p1, v3, v5, v10}, LOP0;->u(LOP0;II)Z

    move-result v11

    :goto_1
    if-nez v11, :cond_6

    :goto_2
    return v1

    :cond_6
    add-int/2addr v7, v10

    if-lt v7, v2, :cond_8

    if-ne v7, v2, :cond_7

    :goto_3
    const/4 p1, 0x1

    return p1

    :cond_7
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_8
    if-ne v10, v8, :cond_9

    invoke-virtual {v0}, LGJ1;->a()LOP0;

    move-result-object v3

    move v5, v1

    goto :goto_4

    :cond_9
    add-int/2addr v5, v10

    :goto_4
    if-ne v10, v9, :cond_a

    invoke-virtual {v4}, LGJ1;->a()LOP0;

    move-result-object p1

    move v6, v1

    goto :goto_0

    :cond_a
    add-int/2addr v6, v10

    goto :goto_0
.end method

.method public final f(I[BII)V
    .locals 3

    add-int v0, p1, p4

    iget-object v1, p0, LIJ1;->c:Lvs;

    iget v2, p0, LIJ1;->e:I

    if-gt v0, v2, :cond_0

    invoke-virtual {v1, p1, p2, p3, p4}, Lvs;->f(I[BII)V

    return-void

    :cond_0
    iget-object v0, p0, LIJ1;->d:Lvs;

    if-lt p1, v2, :cond_1

    sub-int/2addr p1, v2

    invoke-virtual {v0, p1, p2, p3, p4}, Lvs;->f(I[BII)V

    return-void

    :cond_1
    sub-int/2addr v2, p1

    invoke-virtual {v1, p1, p2, p3, v2}, Lvs;->f(I[BII)V

    add-int/2addr p3, v2

    sub-int/2addr p4, v2

    const/4 p1, 0x0

    invoke-virtual {v0, p1, p2, p3, p4}, Lvs;->f(I[BII)V

    return-void
.end method

.method public final hashCode()I
    .locals 2

    iget v0, p0, LIJ1;->g:I

    if-nez v0, :cond_1

    iget v0, p0, LIJ1;->b:I

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1, v0}, LIJ1;->n(III)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    :cond_0
    iput v0, p0, LIJ1;->g:I

    :cond_1
    return v0
.end method

.method public final iterator()Ljava/util/Iterator;
    .locals 1

    new-instance v0, LHJ1;

    invoke-direct {v0, p0}, LHJ1;-><init>(LIJ1;)V

    return-object v0
.end method

.method public final j()I
    .locals 1

    iget v0, p0, LIJ1;->f:I

    return v0
.end method

.method public final k()Z
    .locals 2

    sget-object v0, LIJ1;->h:[I

    iget v1, p0, LIJ1;->f:I

    aget v0, v0, v1

    iget v1, p0, LIJ1;->b:I

    if-lt v1, v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final l()Z
    .locals 4

    iget v0, p0, LIJ1;->e:I

    iget-object v1, p0, LIJ1;->c:Lvs;

    const/4 v2, 0x0

    invoke-virtual {v1, v2, v2, v0}, Lvs;->o(III)I

    move-result v0

    iget-object v1, p0, LIJ1;->d:Lvs;

    invoke-virtual {v1}, Lvs;->size()I

    move-result v3

    invoke-virtual {v1, v0, v2, v3}, Lvs;->o(III)I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    return v2
.end method

.method public final n(III)I
    .locals 3

    add-int v0, p2, p3

    iget-object v1, p0, LIJ1;->c:Lvs;

    iget v2, p0, LIJ1;->e:I

    if-gt v0, v2, :cond_0

    invoke-virtual {v1, p1, p2, p3}, Lvs;->n(III)I

    move-result p1

    return p1

    :cond_0
    iget-object v0, p0, LIJ1;->d:Lvs;

    if-lt p2, v2, :cond_1

    sub-int/2addr p2, v2

    invoke-virtual {v0, p1, p2, p3}, Lvs;->n(III)I

    move-result p1

    return p1

    :cond_1
    sub-int/2addr v2, p2

    invoke-virtual {v1, p1, p2, v2}, Lvs;->n(III)I

    move-result p1

    const/4 p2, 0x0

    sub-int/2addr p3, v2

    invoke-virtual {v0, p1, p2, p3}, Lvs;->n(III)I

    move-result p1

    return p1
.end method

.method public final o(III)I
    .locals 3

    add-int v0, p2, p3

    iget-object v1, p0, LIJ1;->c:Lvs;

    iget v2, p0, LIJ1;->e:I

    if-gt v0, v2, :cond_0

    invoke-virtual {v1, p1, p2, p3}, Lvs;->o(III)I

    move-result p1

    return p1

    :cond_0
    iget-object v0, p0, LIJ1;->d:Lvs;

    if-lt p2, v2, :cond_1

    sub-int/2addr p2, v2

    invoke-virtual {v0, p1, p2, p3}, Lvs;->o(III)I

    move-result p1

    return p1

    :cond_1
    sub-int/2addr v2, p2

    invoke-virtual {v1, p1, p2, v2}, Lvs;->o(III)I

    move-result p1

    const/4 p2, 0x0

    sub-int/2addr p3, v2

    invoke-virtual {v0, p1, p2, p3}, Lvs;->o(III)I

    move-result p1

    return p1
.end method

.method public final q()I
    .locals 1

    iget v0, p0, LIJ1;->g:I

    return v0
.end method

.method public final r()Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/String;

    iget v1, p0, LIJ1;->b:I

    if-nez v1, :cond_0

    sget-object v1, Loy0;->a:[B

    goto :goto_0

    :cond_0
    new-array v2, v1, [B

    const/4 v3, 0x0

    invoke-virtual {p0, v3, v2, v3, v1}, LIJ1;->f(I[BII)V

    move-object v1, v2

    :goto_0
    const-string v2, "UTF-8"

    invoke-direct {v0, v1, v2}, Ljava/lang/String;-><init>([BLjava/lang/String;)V

    return-object v0
.end method

.method public final size()I
    .locals 1

    iget v0, p0, LIJ1;->b:I

    return v0
.end method

.method public final t(Ljava/io/OutputStream;II)V
    .locals 3

    add-int v0, p2, p3

    iget-object v1, p0, LIJ1;->c:Lvs;

    iget v2, p0, LIJ1;->e:I

    if-gt v0, v2, :cond_0

    invoke-virtual {v1, p1, p2, p3}, Lvs;->t(Ljava/io/OutputStream;II)V

    return-void

    :cond_0
    iget-object v0, p0, LIJ1;->d:Lvs;

    if-lt p2, v2, :cond_1

    sub-int/2addr p2, v2

    invoke-virtual {v0, p1, p2, p3}, Lvs;->t(Ljava/io/OutputStream;II)V

    return-void

    :cond_1
    sub-int/2addr v2, p2

    invoke-virtual {v1, p1, p2, v2}, Lvs;->t(Ljava/io/OutputStream;II)V

    const/4 p2, 0x0

    sub-int/2addr p3, v2

    invoke-virtual {v0, p1, p2, p3}, Lvs;->t(Ljava/io/OutputStream;II)V

    return-void
.end method
