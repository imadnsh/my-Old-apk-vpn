.class public final Le30;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lhr0;


# virtual methods
.method public final a(Ljava/io/InputStream;LtK0;)I
    .locals 0

    new-instance p2, Ld30;

    invoke-direct {p2, p1}, Ld30;-><init>(Ljava/io/InputStream;)V

    invoke-virtual {p2}, Ld30;->c()I

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, -0x1

    :cond_0
    return p1
.end method

.method public final b(Ljava/io/InputStream;LtK0;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final c(Ljava/nio/ByteBuffer;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;
    .locals 0

    sget-object p1, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->UNKNOWN:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    return-object p1
.end method

.method public final d(Ljava/io/InputStream;)Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;
    .locals 0

    sget-object p1, Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;->UNKNOWN:Lcom/bumptech/glide/load/ImageHeaderParser$ImageType;

    return-object p1
.end method

.method public final e(Ljava/nio/ByteBuffer;LtK0;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method

.method public final f(Ljava/nio/ByteBuffer;LtK0;)I
    .locals 1

    sget-object v0, Lgs;->a:Ljava/util/concurrent/atomic/AtomicReference;

    new-instance v0, Lfs;

    invoke-direct {v0, p1}, Lfs;-><init>(Ljava/nio/ByteBuffer;)V

    invoke-virtual {p0, v0, p2}, Le30;->a(Ljava/io/InputStream;LtK0;)I

    move-result p1

    return p1
.end method
