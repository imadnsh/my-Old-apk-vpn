.class public final LYU1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LoL1;


# instance fields
.field public a:I

.field public b:Z

.field public final synthetic c:LaV1;


# direct methods
.method public constructor <init>(LaV1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LYU1;->c:LaV1;

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 3

    iget-object v0, p0, LYU1;->c:LaV1;

    iget-boolean v1, v0, LaV1;->k:Z

    if-nez v1, :cond_2

    iget-object v0, v0, LaV1;->i:LHS;

    iget-object v1, v0, LHS;->c:Ljava/lang/Object;

    check-cast v1, Ljava/io/IOException;

    if-nez v1, :cond_1

    iget-object v0, v0, LHS;->b:Ljava/lang/Object;

    check-cast v0, LdQ0;

    if-eqz v0, :cond_2

    iget v1, v0, LdQ0;->a:I

    iget-object v2, v0, LdQ0;->e:Ljava/io/IOException;

    if-eqz v2, :cond_2

    iget v0, v0, LdQ0;->f:I

    if-gt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    throw v2

    :cond_1
    throw v1

    :cond_2
    :goto_0
    return-void
.end method

.method public final b(Lgz2;LJM;I)I
    .locals 9

    invoke-virtual {p0}, LYU1;->d()V

    iget-object v0, p0, LYU1;->c:LaV1;

    iget-boolean v1, v0, LaV1;->l:Z

    const/4 v2, 0x2

    if-eqz v1, :cond_0

    iget-object v3, v0, LaV1;->m:[B

    if-nez v3, :cond_0

    iput v2, p0, LYU1;->a:I

    :cond_0
    iget v3, p0, LYU1;->a:I

    const/4 v4, -0x4

    if-ne v3, v2, :cond_1

    const/4 p1, 0x4

    invoke-virtual {p2, p1}, LWi;->e(I)V

    return v4

    :cond_1
    and-int/lit8 v5, p3, 0x2

    const/4 v6, 0x1

    if-nez v5, :cond_6

    if-nez v3, :cond_2

    goto :goto_0

    :cond_2
    if-nez v1, :cond_3

    const/4 p1, -0x3

    return p1

    :cond_3
    iget-object p1, v0, LaV1;->m:[B

    invoke-static {p1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p2, v6}, LWi;->e(I)V

    const-wide/16 v7, 0x0

    iput-wide v7, p2, LJM;->g:J

    and-int/lit8 p1, p3, 0x4

    if-nez p1, :cond_4

    iget p1, v0, LaV1;->n:I

    invoke-virtual {p2, p1}, LJM;->v(I)V

    iget-object p1, p2, LJM;->e:Ljava/nio/ByteBuffer;

    iget-object p2, v0, LaV1;->m:[B

    const/4 v1, 0x0

    iget v0, v0, LaV1;->n:I

    invoke-virtual {p1, p2, v1, v0}, Ljava/nio/ByteBuffer;->put([BII)Ljava/nio/ByteBuffer;

    :cond_4
    and-int/lit8 p1, p3, 0x1

    if-nez p1, :cond_5

    iput v2, p0, LYU1;->a:I

    :cond_5
    return v4

    :cond_6
    :goto_0
    iget-object p2, v0, LaV1;->j:Landroidx/media3/common/Format;

    iput-object p2, p1, Lgz2;->c:Ljava/lang/Object;

    iput v6, p0, LYU1;->a:I

    const/4 p1, -0x5

    return p1
.end method

.method public final c(J)I
    .locals 2

    invoke-virtual {p0}, LYU1;->d()V

    const-wide/16 v0, 0x0

    cmp-long p1, p1, v0

    if-lez p1, :cond_0

    iget p1, p0, LYU1;->a:I

    const/4 p2, 0x2

    if-eq p1, p2, :cond_0

    iput p2, p0, LYU1;->a:I

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final d()V
    .locals 13

    iget-boolean v0, p0, LYU1;->b:Z

    if-nez v0, :cond_0

    iget-object v0, p0, LYU1;->c:LaV1;

    iget-object v1, v0, LaV1;->e:LwY0;

    iget-object v2, v0, LaV1;->j:Landroidx/media3/common/Format;

    iget-object v2, v2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v2}, Landroidx/media3/common/MimeTypes;->getTrackType(Ljava/lang/String;)I

    move-result v5

    iget-object v6, v0, LaV1;->j:Landroidx/media3/common/Format;

    new-instance v3, LhY0;

    const-wide/16 v7, 0x0

    invoke-static {v7, v8}, Landroidx/media3/common/util/Util;->usToMs(J)J

    move-result-wide v9

    const-wide v11, -0x7fffffffffffffffL    # -4.9E-324

    const/4 v4, 0x1

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-direct/range {v3 .. v12}, LhY0;-><init>(IILandroidx/media3/common/Format;ILjava/lang/Object;JJ)V

    invoke-virtual {v1, v3}, LwY0;->a(LhY0;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LYU1;->b:Z

    :cond_0
    return-void
.end method

.method public final isReady()Z
    .locals 1

    iget-object v0, p0, LYU1;->c:LaV1;

    iget-boolean v0, v0, LaV1;->l:Z

    return v0
.end method
