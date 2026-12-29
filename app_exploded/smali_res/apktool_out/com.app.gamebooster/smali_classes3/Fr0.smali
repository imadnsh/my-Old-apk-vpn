.class public final LFr0;
.super LIm;
.source "SourceFile"


# instance fields
.field public A:I

.field public B:Landroidx/media3/common/Format;

.field public C:Lxo;

.field public D:LJM;

.field public E:Landroidx/media3/exoplayer/image/ImageOutput;

.field public F:Landroid/graphics/Bitmap;

.field public G:Z

.field public H:LEr0;

.field public I:LEr0;

.field public J:I

.field public final r:Lbr0;

.field public final s:LJM;

.field public final t:Ljava/util/ArrayDeque;

.field public u:Z

.field public v:Z

.field public w:LDr0;

.field public x:J

.field public y:J

.field public z:I


# direct methods
.method public constructor <init>(Lbr0;)V
    .locals 3

    const/4 v0, 0x4

    invoke-direct {p0, v0}, LIm;-><init>(I)V

    iput-object p1, p0, LFr0;->r:Lbr0;

    sget-object p1, Landroidx/media3/exoplayer/image/ImageOutput;->a:Lwr0;

    iput-object p1, p0, LFr0;->E:Landroidx/media3/exoplayer/image/ImageOutput;

    new-instance p1, LJM;

    const/4 v0, 0x0

    invoke-direct {p1, v0}, LJM;-><init>(I)V

    iput-object p1, p0, LFr0;->s:LJM;

    sget-object p1, LDr0;->c:LDr0;

    iput-object p1, p0, LFr0;->w:LDr0;

    new-instance p1, Ljava/util/ArrayDeque;

    invoke-direct {p1}, Ljava/util/ArrayDeque;-><init>()V

    iput-object p1, p0, LFr0;->t:Ljava/util/ArrayDeque;

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, LFr0;->y:J

    iput-wide v1, p0, LFr0;->x:J

    iput v0, p0, LFr0;->z:I

    const/4 p1, 0x1

    iput p1, p0, LFr0;->A:I

    return-void
.end method


# virtual methods
.method public final A(J)Z
    .locals 12

    iget-object v0, p0, LFr0;->F:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v2, p0, LFr0;->H:LEr0;

    if-nez v2, :cond_0

    goto/16 :goto_8

    :cond_0
    iget v2, p0, LFr0;->A:I

    const/4 v3, 0x2

    if-nez v2, :cond_1

    iget v2, p0, LIm;->h:I

    if-eq v2, v3, :cond_1

    goto/16 :goto_8

    :cond_1
    iget-object v2, p0, LFr0;->t:Ljava/util/ArrayDeque;

    const/4 v4, 0x3

    const/4 v5, 0x1

    if-nez v0, :cond_5

    iget-object v0, p0, LFr0;->C:Lxo;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LFr0;->C:Lxo;

    invoke-virtual {v0}, LyU1;->k()LKM;

    move-result-object v0

    check-cast v0, Lwo;

    if-nez v0, :cond_2

    goto/16 :goto_8

    :cond_2
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lwo;

    const/4 v7, 0x4

    invoke-virtual {v6, v7}, LWi;->i(I)Z

    move-result v6

    if-eqz v6, :cond_4

    iget p1, p0, LFr0;->z:I

    if-ne p1, v4, :cond_3

    invoke-virtual {p0}, LFr0;->D()V

    iget-object p1, p0, LFr0;->B:Landroidx/media3/common/Format;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p0}, LFr0;->C()V

    return v1

    :cond_3
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lwo;

    invoke-virtual {p1}, Lwo;->u()V

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_14

    iput-boolean v5, p0, LFr0;->v:Z

    return v1

    :cond_4
    iget-object v6, v0, Lwo;->e:Landroid/graphics/Bitmap;

    const-string v7, "Non-EOS buffer came back from the decoder without bitmap."

    invoke-static {v6, v7}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v6, v0, Lwo;->e:Landroid/graphics/Bitmap;

    iput-object v6, p0, LFr0;->F:Landroid/graphics/Bitmap;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lwo;

    invoke-virtual {v0}, Lwo;->u()V

    :cond_5
    iget-boolean v0, p0, LFr0;->G:Z

    if-eqz v0, :cond_14

    iget-object v0, p0, LFr0;->F:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_14

    iget-object v0, p0, LFr0;->H:LEr0;

    if-eqz v0, :cond_14

    iget-object v0, p0, LFr0;->B:Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LFr0;->B:Landroidx/media3/common/Format;

    iget v6, v0, Landroidx/media3/common/Format;->tileCountHorizontal:I

    if-ne v6, v5, :cond_6

    iget v7, v0, Landroidx/media3/common/Format;->tileCountVertical:I

    if-eq v7, v5, :cond_7

    :cond_6
    const/4 v7, -0x1

    if-eq v6, v7, :cond_7

    iget v0, v0, Landroidx/media3/common/Format;->tileCountVertical:I

    if-eq v0, v7, :cond_7

    move v0, v5

    goto :goto_0

    :cond_7
    move v0, v1

    :goto_0
    iget-object v6, p0, LFr0;->H:LEr0;

    iget-object v7, v6, LEr0;->c:Landroid/graphics/Bitmap;

    if-eqz v7, :cond_8

    goto :goto_2

    :cond_8
    if-eqz v0, :cond_9

    iget v7, v6, LEr0;->a:I

    iget-object v8, p0, LFr0;->F:Landroid/graphics/Bitmap;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v8, p0, LFr0;->F:Landroid/graphics/Bitmap;

    invoke-virtual {v8}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v8

    iget-object v9, p0, LFr0;->B:Landroidx/media3/common/Format;

    invoke-static {v9}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroidx/media3/common/Format;

    iget v9, v9, Landroidx/media3/common/Format;->tileCountHorizontal:I

    div-int/2addr v8, v9

    iget-object v9, p0, LFr0;->F:Landroid/graphics/Bitmap;

    invoke-virtual {v9}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v9

    iget-object v10, p0, LFr0;->B:Landroidx/media3/common/Format;

    invoke-static {v10}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Landroidx/media3/common/Format;

    iget v10, v10, Landroidx/media3/common/Format;->tileCountVertical:I

    div-int/2addr v9, v10

    iget-object v10, p0, LFr0;->B:Landroidx/media3/common/Format;

    iget v10, v10, Landroidx/media3/common/Format;->tileCountHorizontal:I

    rem-int v11, v7, v10

    mul-int/2addr v11, v8

    div-int/2addr v7, v10

    mul-int/2addr v7, v9

    iget-object v10, p0, LFr0;->F:Landroid/graphics/Bitmap;

    invoke-static {v10, v11, v7, v8, v9}, Landroid/graphics/Bitmap;->createBitmap(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;

    move-result-object v7

    goto :goto_1

    :cond_9
    iget-object v7, p0, LFr0;->F:Landroid/graphics/Bitmap;

    invoke-static {v7}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/graphics/Bitmap;

    :goto_1
    iput-object v7, v6, LEr0;->c:Landroid/graphics/Bitmap;

    :goto_2
    iget-object v6, p0, LFr0;->H:LEr0;

    iget-object v6, v6, LEr0;->c:Landroid/graphics/Bitmap;

    invoke-static {v6}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/graphics/Bitmap;

    iget-object v7, p0, LFr0;->H:LEr0;

    iget-wide v7, v7, LEr0;->b:J

    sub-long p1, v7, p1

    iget v9, p0, LIm;->h:I

    if-ne v9, v3, :cond_a

    move v3, v5

    goto :goto_3

    :cond_a
    move v3, v1

    :goto_3
    iget v9, p0, LFr0;->A:I

    if-eqz v9, :cond_d

    if-eq v9, v5, :cond_c

    if-ne v9, v4, :cond_b

    move v3, v1

    goto :goto_4

    :cond_b
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_c
    move v3, v5

    :cond_d
    :goto_4
    if-nez v3, :cond_f

    const-wide/16 v9, 0x7530

    cmp-long p1, p1, v9

    if-gez p1, :cond_e

    goto :goto_5

    :cond_e
    move p1, v1

    goto :goto_6

    :cond_f
    :goto_5
    iget-object p1, p0, LFr0;->E:Landroidx/media3/exoplayer/image/ImageOutput;

    iget-object p2, p0, LFr0;->w:LDr0;

    iget-wide v9, p2, LDr0;->b:J

    sub-long/2addr v7, v9

    invoke-interface {p1, v7, v8, v6}, Landroidx/media3/exoplayer/image/ImageOutput;->onImageAvailable(JLandroid/graphics/Bitmap;)V

    move p1, v5

    :goto_6
    if-nez p1, :cond_10

    goto :goto_8

    :cond_10
    iget-object p1, p0, LFr0;->H:LEr0;

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LEr0;

    iget-wide p1, p1, LEr0;->b:J

    iput-wide p1, p0, LFr0;->x:J

    :goto_7
    invoke-virtual {v2}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_11

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->peek()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDr0;

    iget-wide v6, v1, LDr0;->a:J

    cmp-long v1, p1, v6

    if-ltz v1, :cond_11

    invoke-virtual {v2}, Ljava/util/ArrayDeque;->removeFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LDr0;

    iput-object v1, p0, LFr0;->w:LDr0;

    goto :goto_7

    :cond_11
    iput v4, p0, LFr0;->A:I

    const/4 p1, 0x0

    if-eqz v0, :cond_12

    iget-object p2, p0, LFr0;->H:LEr0;

    invoke-static {p2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LEr0;

    iget p2, p2, LEr0;->a:I

    iget-object v0, p0, LFr0;->B:Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Format;

    iget v0, v0, Landroidx/media3/common/Format;->tileCountVertical:I

    iget-object v1, p0, LFr0;->B:Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroidx/media3/common/Format;

    iget v1, v1, Landroidx/media3/common/Format;->tileCountHorizontal:I

    mul-int/2addr v0, v1

    sub-int/2addr v0, v5

    if-ne p2, v0, :cond_13

    :cond_12
    iput-object p1, p0, LFr0;->F:Landroid/graphics/Bitmap;

    :cond_13
    iget-object p2, p0, LFr0;->I:LEr0;

    iput-object p2, p0, LFr0;->H:LEr0;

    iput-object p1, p0, LFr0;->I:LEr0;

    return v5

    :cond_14
    :goto_8
    return v1
.end method

.method public final B(J)Z
    .locals 14

    iget-boolean v0, p0, LFr0;->G:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, p0, LFr0;->H:LEr0;

    if-eqz v0, :cond_0

    goto/16 :goto_a

    :cond_0
    iget-object v0, p0, LIm;->c:Lgz2;

    invoke-virtual {v0}, Lgz2;->k()V

    iget-object v2, p0, LFr0;->C:Lxo;

    if-eqz v2, :cond_14

    iget v3, p0, LFr0;->z:I

    const/4 v4, 0x3

    if-eq v3, v4, :cond_14

    iget-boolean v3, p0, LFr0;->u:Z

    if-eqz v3, :cond_1

    goto/16 :goto_a

    :cond_1
    iget-object v3, p0, LFr0;->D:LJM;

    if-nez v3, :cond_2

    invoke-virtual {v2}, LyU1;->e()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJM;

    iput-object v2, p0, LFr0;->D:LJM;

    if-nez v2, :cond_2

    goto/16 :goto_a

    :cond_2
    iget v2, p0, LFr0;->z:I

    const/4 v3, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x4

    if-ne v2, v3, :cond_3

    iget-object v0, p0, LFr0;->D:LJM;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p0, LFr0;->D:LJM;

    iput v6, v0, LWi;->b:I

    iget-object v0, p0, LFr0;->C:Lxo;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lxo;

    iget-object v2, p0, LFr0;->D:LJM;

    invoke-virtual {v0, v2}, LyU1;->l(LJM;)V

    iput-object v5, p0, LFr0;->D:LJM;

    iput v4, p0, LFr0;->z:I

    return v1

    :cond_3
    iget-object v2, p0, LFr0;->D:LJM;

    invoke-virtual {p0, v0, v2, v1}, LIm;->x(Lgz2;LJM;I)I

    move-result v2

    const/4 v4, -0x5

    const/4 v7, 0x1

    if-eq v2, v4, :cond_13

    const/4 v0, -0x4

    if-eq v2, v0, :cond_5

    const/4 v0, -0x3

    if-ne v2, v0, :cond_4

    goto/16 :goto_a

    :cond_4
    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0}, Ljava/lang/IllegalStateException;-><init>()V

    throw v0

    :cond_5
    iget-object v0, p0, LFr0;->D:LJM;

    invoke-virtual {v0}, LJM;->w()V

    iget-object v0, p0, LFr0;->D:LJM;

    iget-object v0, v0, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/nio/ByteBuffer;

    invoke-virtual {v0}, Ljava/nio/Buffer;->remaining()I

    move-result v0

    if-gtz v0, :cond_7

    iget-object v0, p0, LFr0;->D:LJM;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJM;

    invoke-virtual {v0, v6}, LWi;->i(I)Z

    move-result v0

    if-eqz v0, :cond_6

    goto :goto_0

    :cond_6
    move v0, v1

    goto :goto_1

    :cond_7
    :goto_0
    move v0, v7

    :goto_1
    if-eqz v0, :cond_8

    iget-object v2, p0, LFr0;->C:Lxo;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lxo;

    iget-object v3, p0, LFr0;->D:LJM;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LJM;

    invoke-virtual {v2, v3}, LyU1;->l(LJM;)V

    iput v1, p0, LFr0;->J:I

    :cond_8
    iget-object v2, p0, LFr0;->D:LJM;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJM;

    invoke-virtual {v2, v6}, LWi;->i(I)Z

    move-result v3

    if-eqz v3, :cond_9

    iput-boolean v7, p0, LFr0;->G:Z

    goto/16 :goto_8

    :cond_9
    new-instance v3, LEr0;

    iget v4, p0, LFr0;->J:I

    iget-wide v8, v2, LJM;->g:J

    invoke-direct {v3, v4, v8, v9}, LEr0;-><init>(IJ)V

    iput-object v3, p0, LFr0;->I:LEr0;

    add-int/2addr v4, v7

    iput v4, p0, LFr0;->J:I

    iget-boolean v2, p0, LFr0;->G:Z

    if-nez v2, :cond_10

    const-wide/16 v10, 0x7530

    sub-long v12, v8, v10

    cmp-long v2, v12, p1

    if-gtz v2, :cond_a

    add-long/2addr v10, v8

    cmp-long v2, p1, v10

    if-gtz v2, :cond_a

    move v2, v7

    goto :goto_2

    :cond_a
    move v2, v1

    :goto_2
    iget-object v4, p0, LFr0;->H:LEr0;

    if-eqz v4, :cond_b

    iget-wide v10, v4, LEr0;->b:J

    cmp-long v4, v10, p1

    if-gtz v4, :cond_b

    cmp-long v4, p1, v8

    if-gez v4, :cond_b

    move v4, v7

    goto :goto_3

    :cond_b
    move v4, v1

    :goto_3
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LEr0;

    iget-object v8, p0, LFr0;->B:Landroidx/media3/common/Format;

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/media3/common/Format;

    iget v8, v8, Landroidx/media3/common/Format;->tileCountHorizontal:I

    const/4 v9, -0x1

    if-eq v8, v9, :cond_d

    iget-object v8, p0, LFr0;->B:Landroidx/media3/common/Format;

    iget v10, v8, Landroidx/media3/common/Format;->tileCountVertical:I

    if-eq v10, v9, :cond_d

    iget v3, v3, LEr0;->a:I

    invoke-static {v8}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroidx/media3/common/Format;

    iget v8, v8, Landroidx/media3/common/Format;->tileCountVertical:I

    iget-object v9, p0, LFr0;->B:Landroidx/media3/common/Format;

    iget v9, v9, Landroidx/media3/common/Format;->tileCountHorizontal:I

    mul-int/2addr v8, v9

    sub-int/2addr v8, v7

    if-ne v3, v8, :cond_c

    goto :goto_4

    :cond_c
    move v3, v1

    goto :goto_5

    :cond_d
    :goto_4
    move v3, v7

    :goto_5
    if-nez v2, :cond_f

    if-nez v4, :cond_f

    if-eqz v3, :cond_e

    goto :goto_6

    :cond_e
    move v3, v1

    goto :goto_7

    :cond_f
    :goto_6
    move v3, v7

    :goto_7
    iput-boolean v3, p0, LFr0;->G:Z

    if-eqz v4, :cond_10

    if-nez v2, :cond_10

    goto :goto_8

    :cond_10
    iget-object v2, p0, LFr0;->I:LEr0;

    iput-object v2, p0, LFr0;->H:LEr0;

    iput-object v5, p0, LFr0;->I:LEr0;

    :goto_8
    iget-object v2, p0, LFr0;->D:LJM;

    invoke-static {v2}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LJM;

    invoke-virtual {v2, v6}, LWi;->i(I)Z

    move-result v2

    if-eqz v2, :cond_11

    iput-boolean v7, p0, LFr0;->u:Z

    iput-object v5, p0, LFr0;->D:LJM;

    return v1

    :cond_11
    iget-wide v1, p0, LFr0;->y:J

    iget-object v3, p0, LFr0;->D:LJM;

    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LJM;

    iget-wide v3, v3, LJM;->g:J

    invoke-static {v1, v2, v3, v4}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v1

    iput-wide v1, p0, LFr0;->y:J

    if-eqz v0, :cond_12

    iput-object v5, p0, LFr0;->D:LJM;

    goto :goto_9

    :cond_12
    iget-object v0, p0, LFr0;->D:LJM;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LJM;

    invoke-virtual {v0}, LJM;->t()V

    :goto_9
    iget-boolean v0, p0, LFr0;->G:Z

    xor-int/2addr v0, v7

    return v0

    :cond_13
    iget-object v0, v0, Lgz2;->c:Ljava/lang/Object;

    check-cast v0, Landroidx/media3/common/Format;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroidx/media3/common/Format;

    iput-object v0, p0, LFr0;->B:Landroidx/media3/common/Format;

    iput v3, p0, LFr0;->z:I

    return v7

    :cond_14
    :goto_a
    return v1
.end method

.method public final C()V
    .locals 4

    iget-object v0, p0, LFr0;->B:Landroidx/media3/common/Format;

    iget-object v1, p0, LFr0;->r:Lbr0;

    check-cast v1, LQ71;

    invoke-virtual {v1, v0}, LQ71;->C(Landroidx/media3/common/Format;)I

    move-result v0

    const/4 v2, 0x4

    const/4 v3, 0x0

    invoke-static {v2, v3, v3, v3}, LUG1;->c(IIII)I

    move-result v2

    if-eq v0, v2, :cond_1

    const/4 v2, 0x3

    invoke-static {v2, v3, v3, v3}, LUG1;->c(IIII)I

    move-result v2

    if-ne v0, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Landroidx/media3/exoplayer/image/ImageDecoderException;

    const-string v1, "Provided decoder factory can\'t create decoder for format."

    invoke-direct {v0, v1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LFr0;->B:Landroidx/media3/common/Format;

    const/16 v2, 0xfa5

    invoke-virtual {p0, v0, v1, v3, v2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object v0

    throw v0

    :cond_1
    :goto_0
    iget-object v0, p0, LFr0;->C:Lxo;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, LyU1;->release()V

    :cond_2
    new-instance v0, Lxo;

    iget-object v1, v1, LQ71;->a:Ljava/lang/Object;

    check-cast v1, LPs;

    invoke-direct {v0, v1}, Lxo;-><init>(LPs;)V

    iput-object v0, p0, LFr0;->C:Lxo;

    return-void
.end method

.method public final D()V
    .locals 3

    const/4 v0, 0x0

    iput-object v0, p0, LFr0;->D:LJM;

    const/4 v1, 0x0

    iput v1, p0, LFr0;->z:I

    const-wide v1, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v1, p0, LFr0;->y:J

    iget-object v1, p0, LFr0;->C:Lxo;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LyU1;->release()V

    iput-object v0, p0, LFr0;->C:Lxo;

    :cond_0
    return-void
.end method

.method public final e(Landroidx/media3/common/Format;)I
    .locals 1

    iget-object v0, p0, LFr0;->r:Lbr0;

    check-cast v0, LQ71;

    invoke-virtual {v0, p1}, LQ71;->C(Landroidx/media3/common/Format;)I

    move-result p1

    return p1
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    const-string v0, "ImageRenderer"

    return-object v0
.end method

.method public final handleMessage(ILjava/lang/Object;)V
    .locals 1

    const/16 v0, 0xf

    if-eq p1, v0, :cond_0

    return-void

    :cond_0
    instance-of p1, p2, Landroidx/media3/exoplayer/image/ImageOutput;

    if-eqz p1, :cond_1

    check-cast p2, Landroidx/media3/exoplayer/image/ImageOutput;

    goto :goto_0

    :cond_1
    const/4 p2, 0x0

    :goto_0
    if-nez p2, :cond_2

    sget-object p2, Landroidx/media3/exoplayer/image/ImageOutput;->a:Lwr0;

    :cond_2
    iput-object p2, p0, LFr0;->E:Landroidx/media3/exoplayer/image/ImageOutput;

    return-void
.end method

.method public final isEnded()Z
    .locals 1

    iget-boolean v0, p0, LFr0;->v:Z

    return v0
.end method

.method public final isReady()Z
    .locals 2

    iget v0, p0, LFr0;->A:I

    const/4 v1, 0x3

    if-eq v0, v1, :cond_1

    if-nez v0, :cond_0

    iget-boolean v0, p0, LFr0;->G:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method public final j(JJ)V
    .locals 2

    iget-boolean p3, p0, LFr0;->v:Z

    if-eqz p3, :cond_0

    goto :goto_0

    :cond_0
    iget-object p3, p0, LFr0;->B:Landroidx/media3/common/Format;

    if-nez p3, :cond_3

    iget-object p3, p0, LIm;->c:Lgz2;

    invoke-virtual {p3}, Lgz2;->k()V

    iget-object p4, p0, LFr0;->s:LJM;

    invoke-virtual {p4}, LJM;->t()V

    const/4 v0, 0x2

    invoke-virtual {p0, p3, p4, v0}, LIm;->x(Lgz2;LJM;I)I

    move-result v0

    const/4 v1, -0x5

    if-ne v0, v1, :cond_1

    iget-object p3, p3, Lgz2;->c:Ljava/lang/Object;

    check-cast p3, Landroidx/media3/common/Format;

    invoke-static {p3}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Landroidx/media3/common/Format;

    iput-object p3, p0, LFr0;->B:Landroidx/media3/common/Format;

    invoke-virtual {p0}, LFr0;->C()V

    goto :goto_1

    :cond_1
    const/4 p1, -0x4

    if-ne v0, p1, :cond_2

    const/4 p1, 0x4

    invoke-virtual {p4, p1}, LWi;->i(I)Z

    move-result p1

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LFr0;->u:Z

    iput-boolean p1, p0, LFr0;->v:Z

    :cond_2
    :goto_0
    return-void

    :cond_3
    :goto_1
    :try_start_0
    const-string p3, "drainAndFeedDecoder"

    invoke-static {p3}, Landroidx/media3/common/util/TraceUtil;->beginSection(Ljava/lang/String;)V

    :goto_2
    invoke-virtual {p0, p1, p2}, LFr0;->A(J)Z

    move-result p3

    if-eqz p3, :cond_4

    goto :goto_2

    :cond_4
    :goto_3
    invoke-virtual {p0, p1, p2}, LFr0;->B(J)Z

    move-result p3

    if-eqz p3, :cond_5

    goto :goto_3

    :cond_5
    invoke-static {}, Landroidx/media3/common/util/TraceUtil;->endSection()V
    :try_end_0
    .catch Landroidx/media3/exoplayer/image/ImageDecoderException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const/16 p2, 0xfa3

    const/4 p3, 0x0

    const/4 p4, 0x0

    invoke-virtual {p0, p1, p4, p3, p2}, LIm;->l(Ljava/lang/Exception;Landroidx/media3/common/Format;ZI)Landroidx/media3/exoplayer/ExoPlaybackException;

    move-result-object p1

    throw p1
.end method

.method public final p()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, LFr0;->B:Landroidx/media3/common/Format;

    sget-object v0, LDr0;->c:LDr0;

    iput-object v0, p0, LFr0;->w:LDr0;

    iget-object v0, p0, LFr0;->t:Ljava/util/ArrayDeque;

    invoke-virtual {v0}, Ljava/util/ArrayDeque;->clear()V

    invoke-virtual {p0}, LFr0;->D()V

    iget-object v0, p0, LFr0;->E:Landroidx/media3/exoplayer/image/ImageOutput;

    invoke-interface {v0}, Landroidx/media3/exoplayer/image/ImageOutput;->a()V

    return-void
.end method

.method public final q(ZZ)V
    .locals 0

    iput p2, p0, LFr0;->A:I

    return-void
.end method

.method public final r(JZ)V
    .locals 0

    const/4 p1, 0x1

    iget p2, p0, LFr0;->A:I

    invoke-static {p2, p1}, Ljava/lang/Math;->min(II)I

    move-result p1

    iput p1, p0, LFr0;->A:I

    const/4 p1, 0x0

    iput-boolean p1, p0, LFr0;->v:Z

    iput-boolean p1, p0, LFr0;->u:Z

    const/4 p2, 0x0

    iput-object p2, p0, LFr0;->F:Landroid/graphics/Bitmap;

    iput-object p2, p0, LFr0;->H:LEr0;

    iput-object p2, p0, LFr0;->I:LEr0;

    iput-boolean p1, p0, LFr0;->G:Z

    iput-object p2, p0, LFr0;->D:LJM;

    iget-object p1, p0, LFr0;->C:Lxo;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, LyU1;->flush()V

    :cond_0
    iget-object p1, p0, LFr0;->t:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->clear()V

    return-void
.end method

.method public final s()V
    .locals 0

    invoke-virtual {p0}, LFr0;->D()V

    return-void
.end method

.method public final t()V
    .locals 2

    invoke-virtual {p0}, LFr0;->D()V

    const/4 v0, 0x1

    iget v1, p0, LFr0;->A:I

    invoke-static {v1, v0}, Ljava/lang/Math;->min(II)I

    move-result v0

    iput v0, p0, LFr0;->A:I

    return-void
.end method

.method public final w([Landroidx/media3/common/Format;JJ)V
    .locals 5

    iget-object p1, p0, LFr0;->w:LDr0;

    iget-wide p1, p1, LDr0;->b:J

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long p1, p1, v0

    if-eqz p1, :cond_1

    iget-object p1, p0, LFr0;->t:Ljava/util/ArrayDeque;

    invoke-virtual {p1}, Ljava/util/ArrayDeque;->isEmpty()Z

    move-result p2

    if-eqz p2, :cond_0

    iget-wide p2, p0, LFr0;->y:J

    cmp-long v2, p2, v0

    if-eqz v2, :cond_1

    iget-wide v2, p0, LFr0;->x:J

    cmp-long v4, v2, v0

    if-eqz v4, :cond_0

    cmp-long p2, v2, p2

    if-ltz p2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p2, LDr0;

    iget-wide v0, p0, LFr0;->y:J

    invoke-direct {p2, v0, v1, p4, p5}, LDr0;-><init>(JJ)V

    invoke-virtual {p1, p2}, Ljava/util/ArrayDeque;->add(Ljava/lang/Object;)Z

    return-void

    :cond_1
    :goto_0
    new-instance p1, LDr0;

    invoke-direct {p1, v0, v1, p4, p5}, LDr0;-><init>(JJ)V

    iput-object p1, p0, LFr0;->w:LDr0;

    return-void
.end method
