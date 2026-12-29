.class public final Lxo;
.super LyU1;
.source "SourceFile"


# instance fields
.field public final n:LPs;


# direct methods
.method public constructor <init>(LPs;)V
    .locals 2

    const/4 v0, 0x1

    new-array v1, v0, [LJM;

    new-array v0, v0, [Lwo;

    invoke-direct {p0, v1, v0}, LyU1;-><init>([LJM;[LKM;)V

    iput-object p1, p0, Lxo;->n:LPs;

    return-void
.end method


# virtual methods
.method public final f()LJM;
    .locals 2

    new-instance v0, LJM;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LJM;-><init>(I)V

    return-object v0
.end method

.method public final g()LKM;
    .locals 1

    new-instance v0, Lwo;

    invoke-direct {v0, p0}, Lwo;-><init>(Lxo;)V

    return-object v0
.end method

.method public final h(Ljava/lang/Throwable;)Landroidx/media3/decoder/DecoderException;
    .locals 2

    new-instance v0, Landroidx/media3/exoplayer/image/ImageDecoderException;

    const-string v1, "Unexpected decode error"

    invoke-direct {v0, v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public final i(LJM;LKM;Z)Landroidx/media3/decoder/DecoderException;
    .locals 2

    check-cast p2, Lwo;

    :try_start_0
    iget-object p3, p1, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {p3}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/nio/ByteBuffer;

    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->hasArray()Z

    move-result v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget-object v0, p0, Lxo;->n:LPs;

    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    invoke-virtual {p3}, Ljava/nio/Buffer;->remaining()I

    move-result p3

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p3, v1}, LPs;->d(I[B)Landroid/graphics/Bitmap;

    move-result-object p3

    iput-object p3, p2, Lwo;->e:Landroid/graphics/Bitmap;

    iget-wide v0, p1, LJM;->g:J

    iput-wide v0, p2, LKM;->c:J
    :try_end_0
    .catch Landroidx/media3/exoplayer/image/ImageDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x0

    return-object p1

    :catch_0
    move-exception p1

    return-object p1
.end method
