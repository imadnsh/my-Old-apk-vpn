.class public final Ljg1;
.super LQF0;
.source "SourceFile"


# instance fields
.field public f:[LS80;

.field public g:I

.field public h:[I

.field public i:I

.field public j:[Ljava/lang/Object;

.field public k:I


# direct methods
.method public constructor <init>()V
    .locals 2

    const/16 v0, 0x15

    invoke-direct {p0, v0}, LQF0;-><init>(I)V

    const/16 v0, 0x10

    new-array v1, v0, [LS80;

    iput-object v1, p0, Ljg1;->f:[LS80;

    new-array v1, v0, [I

    iput-object v1, p0, Ljg1;->h:[I

    new-array v0, v0, [Ljava/lang/Object;

    iput-object v0, p0, Ljg1;->j:[Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final W()V
    .locals 4

    const/4 v0, 0x0

    iput v0, p0, Ljg1;->g:I

    iput v0, p0, Ljg1;->i:I

    iget-object v1, p0, Ljg1;->j:[Ljava/lang/Object;

    const/4 v2, 0x0

    iget v3, p0, Ljg1;->k:I

    invoke-static {v0, v3, v2, v1}, Lli;->q0(IILjava/lang/Object;[Ljava/lang/Object;)V

    iput v0, p0, Ljg1;->k:I

    return-void
.end method

.method public final X(Lyh;LjW1;LuG1;LTf1;)V
    .locals 8

    invoke-virtual {p0}, Ljg1;->Z()Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance v2, LOw;

    const/4 v0, 0x2

    invoke-direct {v2, p0, v0}, LOw;-><init>(Ljava/lang/Object;I)V

    iget-object v0, v2, LOw;->e:Ljava/lang/Object;

    check-cast v0, Ljg1;

    :goto_0
    iget-object v1, v0, Ljg1;->f:[LS80;

    iget v3, v2, LOw;->b:I

    aget-object v1, v1, v3

    invoke-virtual {v1, v2}, LS80;->e(LOw;)LP7;

    move-result-object v7

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    :try_start_0
    invoke-virtual/range {v1 .. v6}, LS80;->c(LOw;Lyh;LjW1;LuG1;LTf1;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    iget p1, v2, LOw;->b:I

    iget p2, v0, Ljg1;->g:I

    if-lt p1, p2, :cond_0

    goto :goto_2

    :cond_0
    iget-object p3, v0, Ljg1;->f:[LS80;

    aget-object p3, p3, p1

    iget p4, v2, LOw;->c:I

    iget v1, p3, LS80;->b:I

    add-int/2addr p4, v1

    iput p4, v2, LOw;->c:I

    iget p4, v2, LOw;->d:I

    iget p3, p3, LS80;->c:I

    add-int/2addr p4, p3

    iput p4, v2, LOw;->d:I

    add-int/lit8 p1, p1, 0x1

    iput p1, v2, LOw;->b:I

    if-ge p1, p2, :cond_2

    move-object p1, v3

    move-object p2, v4

    move-object p3, v5

    move-object p4, v6

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p1, v0

    if-nez v6, :cond_1

    goto :goto_1

    :cond_1
    new-instance p2, Lrl;

    const/4 p3, 0x6

    invoke-direct {p2, v7, v4, v6, p3}, Lrl;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-static {p1, p2}, Lth0;->a0(Ljava/lang/Throwable;Lte0;)Z

    :goto_1
    throw p1

    :cond_2
    :goto_2
    invoke-virtual {p0}, Ljg1;->W()V

    return-void
.end method

.method public final Y()Z
    .locals 1

    iget v0, p0, Ljg1;->g:I

    if-nez v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final Z()Z
    .locals 1

    iget v0, p0, Ljg1;->g:I

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public final a0(LS80;)V
    .locals 7

    iget v0, p0, Ljg1;->g:I

    iget-object v1, p0, Ljg1;->f:[LS80;

    array-length v2, v1

    const/16 v3, 0x400

    const/4 v4, 0x0

    if-ne v0, v2, :cond_1

    if-le v0, v3, :cond_0

    move v2, v3

    goto :goto_0

    :cond_0
    move v2, v0

    :goto_0
    add-int/2addr v2, v0

    new-array v2, v2, [LS80;

    invoke-static {v1, v4, v2, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v2, p0, Ljg1;->f:[LS80;

    :cond_1
    iget v0, p0, Ljg1;->i:I

    iget v1, p1, LS80;->b:I

    iget v2, p1, LS80;->c:I

    add-int/2addr v0, v1

    iget-object v1, p0, Ljg1;->h:[I

    array-length v5, v1

    if-le v0, v5, :cond_4

    if-le v5, v3, :cond_2

    move v6, v3

    goto :goto_1

    :cond_2
    move v6, v5

    :goto_1
    add-int/2addr v6, v5

    if-ge v6, v0, :cond_3

    goto :goto_2

    :cond_3
    move v0, v6

    :goto_2
    new-array v0, v0, [I

    invoke-static {v4, v4, v5, v1, v0}, Lli;->g0(III[I[I)V

    iput-object v0, p0, Ljg1;->h:[I

    :cond_4
    iget v0, p0, Ljg1;->k:I

    add-int/2addr v0, v2

    iget-object v1, p0, Ljg1;->j:[Ljava/lang/Object;

    array-length v5, v1

    if-le v0, v5, :cond_7

    if-le v5, v3, :cond_5

    goto :goto_3

    :cond_5
    move v3, v5

    :goto_3
    add-int/2addr v3, v5

    if-ge v3, v0, :cond_6

    goto :goto_4

    :cond_6
    move v0, v3

    :goto_4
    new-array v0, v0, [Ljava/lang/Object;

    invoke-static {v1, v4, v0, v4, v5}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object v0, p0, Ljg1;->j:[Ljava/lang/Object;

    :cond_7
    iget-object v0, p0, Ljg1;->f:[LS80;

    iget v1, p0, Ljg1;->g:I

    add-int/lit8 v3, v1, 0x1

    iput v3, p0, Ljg1;->g:I

    aput-object p1, v0, v1

    iget v0, p0, Ljg1;->i:I

    iget p1, p1, LS80;->b:I

    add-int/2addr v0, p1

    iput v0, p0, Ljg1;->i:I

    iget p1, p0, Ljg1;->k:I

    add-int/2addr p1, v2

    iput p1, p0, Ljg1;->k:I

    return-void
.end method
