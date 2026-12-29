.class public final LkZ0;
.super Ljava/io/OutputStream;
.source "SourceFile"


# instance fields
.field public final a:LhZ0;

.field public b:LAN;

.field public c:I


# direct methods
.method public constructor <init>(LhZ0;I)V
    .locals 1

    invoke-direct {p0}, Ljava/io/OutputStream;-><init>()V

    if-lez p2, :cond_0

    iput-object p1, p0, LkZ0;->a:LhZ0;

    const/4 v0, 0x0

    iput v0, p0, LkZ0;->c:I

    invoke-virtual {p1, p2}, LBm;->get(I)Ljava/lang/Object;

    move-result-object p2

    sget-object v0, LAN;->f:LY81;

    invoke-static {p2, p1, v0}, LAN;->G(Ljava/lang/Object;LYH1;LXy;)LAN;

    move-result-object p1

    iput-object p1, p0, LkZ0;->b:LAN;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Check failed."

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public final c()V
    .locals 1

    :try_start_0
    invoke-super {p0}, Ljava/io/OutputStream;->close()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-static {v0}, LZI;->N(Ljava/lang/Throwable;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public final close()V
    .locals 1

    iget-object v0, p0, LkZ0;->b:LAN;

    invoke-static {v0}, LAN;->h(LAN;)V

    const/4 v0, 0x0

    iput-object v0, p0, LkZ0;->b:LAN;

    const/4 v0, -0x1

    iput v0, p0, LkZ0;->c:I

    invoke-virtual {p0}, LkZ0;->c()V

    return-void
.end method

.method public final e()LjZ0;
    .locals 3

    iget-object v0, p0, LkZ0;->b:LAN;

    invoke-static {v0}, LAN;->C(LAN;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, LjZ0;

    iget-object v1, p0, LkZ0;->b:LAN;

    if-eqz v1, :cond_0

    iget v2, p0, LkZ0;->c:I

    invoke-direct {v0, v2, v1}, LjZ0;-><init>(ILAN;)V

    return-object v0

    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Required value was null."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    new-instance v0, Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream$InvalidStreamException;

    invoke-direct {v0}, Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream$InvalidStreamException;-><init>()V

    throw v0
.end method

.method public final write(I)V
    .locals 2

    int-to-byte p1, p1

    const/4 v0, 0x1

    .line 1
    new-array v0, v0, [B

    const/4 v1, 0x0

    aput-byte p1, v0, v1

    .line 2
    invoke-virtual {p0, v0}, Ljava/io/OutputStream;->write([B)V

    return-void
.end method

.method public final write([BII)V
    .locals 5

    const-string v0, "buffer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    if-ltz p2, :cond_6

    if-ltz p3, :cond_6

    add-int v0, p2, p3

    .line 3
    array-length v1, p1

    if-gt v0, v1, :cond_6

    .line 4
    iget-object v0, p0, LkZ0;->b:LAN;

    invoke-static {v0}, LAN;->C(LAN;)Z

    move-result v0

    if-eqz v0, :cond_5

    .line 5
    iget v0, p0, LkZ0;->c:I

    add-int/2addr v0, p3

    .line 6
    iget-object v1, p0, LkZ0;->b:LAN;

    invoke-static {v1}, LAN;->C(LAN;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 7
    iget-object v1, p0, LkZ0;->b:LAN;

    const-string v2, "Required value was null."

    if-eqz v1, :cond_3

    .line 8
    invoke-virtual {v1}, LAN;->p()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LgZ0;

    invoke-interface {v1}, LgZ0;->getSize()I

    move-result v1

    if-gt v0, v1, :cond_0

    goto :goto_0

    .line 9
    :cond_0
    iget-object v1, p0, LkZ0;->a:LhZ0;

    invoke-virtual {v1, v0}, LBm;->get(I)Ljava/lang/Object;

    move-result-object v0

    const-string v3, "get(...)"

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v0, LgZ0;

    .line 10
    iget-object v3, p0, LkZ0;->b:LAN;

    if-eqz v3, :cond_2

    .line 11
    invoke-virtual {v3}, LAN;->p()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LgZ0;

    iget v4, p0, LkZ0;->c:I

    invoke-interface {v3, v0, v4}, LgZ0;->i(LgZ0;I)V

    .line 12
    iget-object v3, p0, LkZ0;->b:LAN;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, LAN;->close()V

    .line 13
    sget-object v3, LAN;->f:LY81;

    invoke-static {v0, v1, v3}, LAN;->G(Ljava/lang/Object;LYH1;LXy;)LAN;

    move-result-object v0

    .line 14
    iput-object v0, p0, LkZ0;->b:LAN;

    .line 15
    :goto_0
    iget-object v0, p0, LkZ0;->b:LAN;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LAN;->p()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LgZ0;

    iget v1, p0, LkZ0;->c:I

    invoke-interface {v0, v1, p1, p2, p3}, LgZ0;->e(I[BII)I

    .line 16
    iget p1, p0, LkZ0;->c:I

    add-int/2addr p1, p3

    iput p1, p0, LkZ0;->c:I

    return-void

    .line 17
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 18
    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 19
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 20
    :cond_4
    new-instance p1, Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream$InvalidStreamException;

    invoke-direct {p1}, Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream$InvalidStreamException;-><init>()V

    throw p1

    .line 21
    :cond_5
    new-instance p1, Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream$InvalidStreamException;

    invoke-direct {p1}, Lcom/facebook/imagepipeline/memory/MemoryPooledByteBufferOutputStream$InvalidStreamException;-><init>()V

    throw p1

    .line 22
    :cond_6
    new-instance v0, Ljava/lang/ArrayIndexOutOfBoundsException;

    .line 23
    array-length p1, p1

    const-string v1, "; regionStart="

    const-string v2, "; regionLength="

    .line 24
    const-string v3, "length="

    invoke-static {p1, v3, p2, v1, v2}, LGD0;->o(ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    .line 25
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 26
    invoke-direct {v0, p1}, Ljava/lang/ArrayIndexOutOfBoundsException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
