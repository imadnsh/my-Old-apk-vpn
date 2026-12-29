.class public final Ll01;
.super LIm;
.source "SourceFile"

# interfaces
.implements Landroid/os/Handler$Callback;


# instance fields
.field public A:J

.field public final r:Le01;

.field public final s:Lk01;

.field public final t:Landroid/os/Handler;

.field public final u:Lh01;

.field public v:LEU1;

.field public w:Z

.field public x:Z

.field public y:J

.field public z:Landroidx/media3/common/Metadata;


# direct methods
.method public constructor <init>(Lk01;Landroid/os/Looper;)V
    .locals 1

    const/4 v0, 0x5

    invoke-direct {p0, v0}, LIm;-><init>(I)V

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lk01;

    iput-object p1, p0, Ll01;->s:Lk01;

    if-nez p2, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    invoke-static {p2, p0}, Landroidx/media3/common/util/Util;->createHandler(Landroid/os/Looper;Landroid/os/Handler$Callback;)Landroid/os/Handler;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Ll01;->t:Landroid/os/Handler;

    sget-object p1, Le01;->a:Le01;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Le01;

    iput-object p1, p0, Ll01;->r:Le01;

    new-instance p1, Lh01;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, LJM;-><init>(I)V

    iput-object p1, p0, Ll01;->u:Lh01;

    const-wide p1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide p1, p0, Ll01;->A:J

    return-void
.end method


# virtual methods
.method public final A(Landroidx/media3/common/Metadata;Ljava/util/ArrayList;)V
    .locals 5

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/Metadata;->length()I

    move-result v1

    if-ge v0, v1, :cond_2

    invoke-virtual {p1, v0}, Landroidx/media3/common/Metadata;->get(I)Landroidx/media3/common/Metadata$Entry;

    move-result-object v1

    invoke-interface {v1}, Landroidx/media3/common/Metadata$Entry;->getWrappedMetadataFormat()Landroidx/media3/common/Format;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-object v2, p0, Ll01;->r:Le01;

    invoke-virtual {v2, v1}, Le01;->b(Landroidx/media3/common/Format;)Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-virtual {v2, v1}, Le01;->a(Landroidx/media3/common/Format;)LEU1;

    move-result-object v1

    invoke-virtual {p1, v0}, Landroidx/media3/common/Metadata;->get(I)Landroidx/media3/common/Metadata$Entry;

    move-result-object v2

    invoke-interface {v2}, Landroidx/media3/common/Metadata$Entry;->getWrappedMetadataBytes()[B

    move-result-object v2

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [B

    iget-object v3, p0, Ll01;->u:Lh01;

    invoke-virtual {v3}, LJM;->t()V

    array-length v4, v2

    invoke-virtual {v3, v4}, LJM;->v(I)V

    iget-object v4, v3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v4}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/nio/ByteBuffer;

    invoke-virtual {v4, v2}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;

    invoke-virtual {v3}, LJM;->w()V

    invoke-virtual {v1, v3}, LEU1;->a(Lh01;)Landroidx/media3/common/Metadata;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {p0, v1, p2}, Ll01;->A(Landroidx/media3/common/Metadata;Ljava/util/ArrayList;)V

    goto :goto_1

    :cond_0
    invoke-virtual {p1, v0}, Landroidx/media3/common/Metadata;->get(I)Landroidx/media3/common/Metadata$Entry;

    move-result-object v1

    invoke-virtual {p2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    return-void
.end method

.method public final B(J)J
    .locals 7

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v2, p1, v0

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_0

    move v2, v4

    goto :goto_0

    :cond_0
    move v2, v3

    :goto_0
    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide v5, p0, Ll01;->A:J

    cmp-long v0, v5, v0

    if-eqz v0, :cond_1

    move v3, v4

    :cond_1
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-wide v0, p0, Ll01;->A:J

    sub-long/2addr p1, v0

    return-wide p1
.end method

.method public final e(Landroidx/media3/common/Format;)I
    .locals 2

    iget-object v0, p0, Ll01;->r:Le01;

    invoke-virtual {v0, p1}, Le01;->b(Landroidx/media3/common/Format;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget p1, p1, Landroidx/media3/common/Format;->cryptoType:I

    if-nez p1, :cond_0

    const/4 p1, 0x4

    goto :goto_0

    :cond_0
    const/4 p1, 0x2

    :goto_0
    invoke-static {p1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_1
    invoke-static {v1, v1, v1, v1}, LUG1;->c(IIII)I

    move-result p1

    return p1
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    const-string v0, "MetadataRenderer"

    return-object v0
.end method

.method public final handleMessage(Landroid/os/Message;)Z
    .locals 2

    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, Landroidx/media3/common/Metadata;

    iget-object v0, p0, Ll01;->s:Lk01;

    invoke-interface {v0, p1}, Lk01;->onMetadata(Landroidx/media3/common/Metadata;)V

    return v1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1
.end method

.method public final isEnded()Z
    .locals 1

    iget-boolean v0, p0, Ll01;->x:Z

    return v0
.end method

.method public final isReady()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final j(JJ)V
    .locals 5

    const/4 p3, 0x1

    move p4, p3

    :cond_0
    :goto_0
    if-eqz p4, :cond_6

    iget-boolean p4, p0, Ll01;->w:Z

    const/4 v0, 0x0

    if-nez p4, :cond_3

    iget-object p4, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    if-nez p4, :cond_3

    iget-object p4, p0, Ll01;->u:Lh01;

    invoke-virtual {p4}, LJM;->t()V

    iget-object v1, p0, LIm;->c:Lgz2;

    invoke-virtual {v1}, Lgz2;->k()V

    invoke-virtual {p0, v1, p4, v0}, LIm;->x(Lgz2;LJM;I)I

    move-result v2

    const/4 v3, -0x4

    if-ne v2, v3, :cond_2

    const/4 v1, 0x4

    invoke-virtual {p4, v1}, LWi;->i(I)Z

    move-result v1

    if-eqz v1, :cond_1

    iput-boolean p3, p0, Ll01;->w:Z

    goto :goto_1

    :cond_1
    iget-wide v1, p4, LJM;->g:J

    iget-wide v3, p0, LIm;->l:J

    cmp-long v1, v1, v3

    if-ltz v1, :cond_3

    iget-wide v1, p0, Ll01;->y:J

    iput-wide v1, p4, Lh01;->j:J

    invoke-virtual {p4}, LJM;->w()V

    iget-object v1, p0, Ll01;->v:LEU1;

    invoke-static {v1}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEU1;

    invoke-virtual {v1, p4}, LEU1;->a(Lh01;)Landroidx/media3/common/Metadata;

    move-result-object v1

    if-eqz v1, :cond_3

    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v1}, Landroidx/media3/common/Metadata;->length()I

    move-result v3

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {p0, v1, v2}, Ll01;->A(Landroidx/media3/common/Metadata;Ljava/util/ArrayList;)V

    invoke-virtual {v2}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    new-instance v1, Landroidx/media3/common/Metadata;

    iget-wide v3, p4, LJM;->g:J

    invoke-virtual {p0, v3, v4}, Ll01;->B(J)J

    move-result-wide v3

    invoke-direct {v1, v3, v4, v2}, Landroidx/media3/common/Metadata;-><init>(JLjava/util/List;)V

    iput-object v1, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    goto :goto_1

    :cond_2
    const/4 p4, -0x5

    if-ne v2, p4, :cond_3

    iget-object p4, v1, Lgz2;->c:Ljava/lang/Object;

    check-cast p4, Landroidx/media3/common/Format;

    invoke-static {p4}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, Landroidx/media3/common/Format;

    iget-wide v1, p4, Landroidx/media3/common/Format;->subsampleOffsetUs:J

    iput-wide v1, p0, Ll01;->y:J

    :cond_3
    :goto_1
    iget-object p4, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    if-eqz p4, :cond_5

    iget-wide v1, p4, Landroidx/media3/common/Metadata;->presentationTimeUs:J

    invoke-virtual {p0, p1, p2}, Ll01;->B(J)J

    move-result-wide v3

    cmp-long p4, v1, v3

    if-gtz p4, :cond_5

    iget-object p4, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    iget-object v0, p0, Ll01;->t:Landroid/os/Handler;

    if-eqz v0, :cond_4

    invoke-virtual {v0, p3, p4}, Landroid/os/Handler;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p4

    invoke-virtual {p4}, Landroid/os/Message;->sendToTarget()V

    goto :goto_2

    :cond_4
    iget-object v0, p0, Ll01;->s:Lk01;

    invoke-interface {v0, p4}, Lk01;->onMetadata(Landroidx/media3/common/Metadata;)V

    :goto_2
    const/4 p4, 0x0

    iput-object p4, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    move p4, p3

    goto :goto_3

    :cond_5
    move p4, v0

    :goto_3
    iget-boolean v0, p0, Ll01;->w:Z

    if-eqz v0, :cond_0

    iget-object v0, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    if-nez v0, :cond_0

    iput-boolean p3, p0, Ll01;->x:Z

    goto/16 :goto_0

    :cond_6
    return-void
.end method

.method public final p()V
    .locals 2

    const/4 v0, 0x0

    iput-object v0, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    iput-object v0, p0, Ll01;->v:LEU1;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Ll01;->A:J

    return-void
.end method

.method public final r(JZ)V
    .locals 0

    const/4 p1, 0x0

    iput-object p1, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    const/4 p1, 0x0

    iput-boolean p1, p0, Ll01;->w:Z

    iput-boolean p1, p0, Ll01;->x:Z

    return-void
.end method

.method public final w([Landroidx/media3/common/Format;JJ)V
    .locals 2

    const/4 p2, 0x0

    aget-object p1, p1, p2

    iget-object p2, p0, Ll01;->r:Le01;

    invoke-virtual {p2, p1}, Le01;->a(Landroidx/media3/common/Format;)LEU1;

    move-result-object p1

    iput-object p1, p0, Ll01;->v:LEU1;

    iget-object p1, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    if-eqz p1, :cond_0

    iget-wide p2, p1, Landroidx/media3/common/Metadata;->presentationTimeUs:J

    iget-wide v0, p0, Ll01;->A:J

    add-long/2addr p2, v0

    sub-long/2addr p2, p4

    invoke-virtual {p1, p2, p3}, Landroidx/media3/common/Metadata;->copyWithPresentationTimeUs(J)Landroidx/media3/common/Metadata;

    move-result-object p1

    iput-object p1, p0, Ll01;->z:Landroidx/media3/common/Metadata;

    :cond_0
    iput-wide p4, p0, Ll01;->A:J

    return-void
.end method
