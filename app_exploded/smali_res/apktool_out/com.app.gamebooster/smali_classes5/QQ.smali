.class public final LQQ;
.super LyU1;
.source "SourceFile"

# interfaces
.implements LP22;


# instance fields
.field public final n:LX22;


# direct methods
.method public constructor <init>(LX22;)V
    .locals 5

    const/4 v0, 0x2

    new-array v1, v0, [LU22;

    new-array v0, v0, [Lav;

    invoke-direct {p0, v1, v0}, LyU1;-><init>([LJM;[LKM;)V

    iget v0, p0, LyU1;->g:I

    iget-object v1, p0, LyU1;->e:[LJM;

    array-length v2, v1

    const/4 v3, 0x0

    if-ne v0, v2, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    array-length v0, v1

    :goto_1
    if-ge v3, v0, :cond_1

    aget-object v2, v1, v3

    const/16 v4, 0x400

    invoke-virtual {v2, v4}, LJM;->v(I)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    iput-object p1, p0, LQQ;->n:LX22;

    return-void
.end method


# virtual methods
.method public final a(J)V
    .locals 0

    return-void
.end method

.method public final f()LJM;
    .locals 2

    new-instance v0, LU22;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LJM;-><init>(I)V

    return-object v0
.end method

.method public final g()LKM;
    .locals 1

    new-instance v0, Lav;

    invoke-direct {v0, p0}, Lav;-><init>(LQQ;)V

    return-object v0
.end method

.method public final h(Ljava/lang/Throwable;)Landroidx/media3/decoder/DecoderException;
    .locals 2

    new-instance v0, Landroidx/media3/extractor/text/SubtitleDecoderException;

    const-string v1, "Unexpected decode error"

    invoke-direct {v0, v1, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method public final i(LJM;LKM;Z)Landroidx/media3/decoder/DecoderException;
    .locals 7

    check-cast p1, LU22;

    check-cast p2, Lav;

    :try_start_0
    iget-object v0, p1, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    invoke-virtual {v0}, Ljava/nio/Buffer;->limit()I

    move-result v0

    iget-object v2, p0, LQQ;->n:LX22;

    if-eqz p3, :cond_0

    invoke-interface {v2}, LX22;->reset()V

    :cond_0
    const/4 p3, 0x0

    invoke-interface {v2, p3, v1, v0}, LX22;->f(I[BI)LO22;

    move-result-object v0

    iget-wide v1, p1, LJM;->g:J

    iget-wide v3, p1, LU22;->j:J

    iput-wide v1, p2, LKM;->c:J

    iput-object v0, p2, Lav;->e:LO22;

    const-wide v5, 0x7fffffffffffffffL

    cmp-long p1, v3, v5

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    move-wide v1, v3

    :goto_0
    iput-wide v1, p2, Lav;->f:J

    iput-boolean p3, p2, LKM;->d:Z
    :try_end_0
    .catch Landroidx/media3/extractor/text/SubtitleDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x0

    return-object p1

    :catch_0
    move-exception p1

    return-object p1
.end method
