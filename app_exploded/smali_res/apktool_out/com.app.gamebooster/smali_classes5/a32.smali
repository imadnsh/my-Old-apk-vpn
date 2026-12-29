.class public final La32;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYc2;


# instance fields
.field public final a:LYc2;

.field public final b:LRP;

.field public final c:Landroidx/media3/common/util/ParsableByteArray;

.field public d:I

.field public e:I

.field public f:[B

.field public g:LX22;

.field public h:Landroidx/media3/common/Format;


# direct methods
.method public constructor <init>(LYc2;LRP;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La32;->a:LYc2;

    iput-object p2, p0, La32;->b:LRP;

    const/4 p1, 0x0

    iput p1, p0, La32;->d:I

    iput p1, p0, La32;->e:I

    sget-object p1, Landroidx/media3/common/util/Util;->EMPTY_BYTE_ARRAY:[B

    iput-object p1, p0, La32;->f:[B

    new-instance p1, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {p1}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object p1, p0, La32;->c:Landroidx/media3/common/util/ParsableByteArray;

    return-void
.end method


# virtual methods
.method public final a(JIIILXc2;)V
    .locals 8

    iget-object v0, p0, La32;->g:LX22;

    if-nez v0, :cond_0

    iget-object v1, p0, La32;->a:LYc2;

    move-wide v2, p1

    move v4, p3

    move v5, p4

    move v6, p5

    move-object v7, p6

    invoke-interface/range {v1 .. v7}, LYc2;->a(JIIILXc2;)V

    return-void

    :cond_0
    move-wide v2, p1

    move v4, p3

    move v6, p5

    move-object v7, p6

    const/4 v0, 0x0

    if-nez v7, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    move p1, v0

    :goto_0
    const-string p2, "DRM on subtitles is not supported"

    invoke-static {p1, p2}, Landroidx/media3/common/util/Assertions;->checkArgument(ZLjava/lang/Object;)V

    iget p1, p0, La32;->e:I

    sub-int/2addr p1, v6

    sub-int p3, p1, p4

    iget-object p1, p0, La32;->g:LX22;

    iget-object p2, p0, La32;->f:[B

    new-instance p6, LUM;

    invoke-direct {p6, p0, v2, v3, v4}, LUM;-><init>(La32;JI)V

    sget-object p5, LW22;->c:LW22;

    invoke-interface/range {p1 .. p6}, LX22;->r([BIILW22;Landroidx/media3/common/util/Consumer;)V

    add-int/2addr p3, p4

    iput p3, p0, La32;->d:I

    iget p1, p0, La32;->e:I

    if-ne p3, p1, :cond_2

    iput v0, p0, La32;->d:I

    iput v0, p0, La32;->e:I

    :cond_2
    return-void
.end method

.method public final b(Landroidx/media3/common/util/ParsableByteArray;II)V
    .locals 1

    iget-object v0, p0, La32;->g:LX22;

    if-nez v0, :cond_0

    iget-object v0, p0, La32;->a:LYc2;

    invoke-interface {v0, p1, p2, p3}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    return-void

    :cond_0
    invoke-virtual {p0, p2}, La32;->e(I)V

    iget-object p3, p0, La32;->f:[B

    iget v0, p0, La32;->e:I

    invoke-virtual {p1, p3, v0, p2}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget p1, p0, La32;->e:I

    add-int/2addr p1, p2

    iput p1, p0, La32;->e:I

    return-void
.end method

.method public final c(Landroidx/media3/common/Format;)V
    .locals 5

    iget-object v0, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v0, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v0}, Landroidx/media3/common/MimeTypes;->getTrackType(Ljava/lang/String;)I

    move-result v0

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkArgument(Z)V

    iget-object v0, p0, La32;->h:Landroidx/media3/common/Format;

    invoke-virtual {p1, v0}, Landroidx/media3/common/Format;->equals(Ljava/lang/Object;)Z

    move-result v0

    iget-object v1, p0, La32;->b:LRP;

    if-nez v0, :cond_2

    iput-object p1, p0, La32;->h:Landroidx/media3/common/Format;

    invoke-virtual {v1, p1}, LRP;->c(Landroidx/media3/common/Format;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {v1, p1}, LRP;->a(Landroidx/media3/common/Format;)LX22;

    move-result-object v0

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    iput-object v0, p0, La32;->g:LX22;

    :cond_2
    iget-object v0, p0, La32;->g:LX22;

    iget-object v2, p0, La32;->a:LYc2;

    if-nez v0, :cond_3

    invoke-interface {v2, p1}, LYc2;->c(Landroidx/media3/common/Format;)V

    return-void

    :cond_3
    invoke-virtual {p1}, Landroidx/media3/common/Format;->buildUpon()Landroidx/media3/common/Format$Builder;

    move-result-object v0

    const-string v3, "application/x-media3-cues"

    invoke-virtual {v0, v3}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v3, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v0, v3}, Landroidx/media3/common/Format$Builder;->setCodecs(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    const-wide v3, 0x7fffffffffffffffL

    invoke-virtual {v0, v3, v4}, Landroidx/media3/common/Format$Builder;->setSubsampleOffsetUs(J)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v1, p1}, LRP;->b(Landroidx/media3/common/Format;)I

    move-result p1

    invoke-virtual {v0, p1}, Landroidx/media3/common/Format$Builder;->setCueReplacementBehavior(I)Landroidx/media3/common/Format$Builder;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object p1

    invoke-interface {v2, p1}, LYc2;->c(Landroidx/media3/common/Format;)V

    return-void
.end method

.method public final d(Landroidx/media3/common/DataReader;IZ)I
    .locals 2

    iget-object v0, p0, La32;->g:LX22;

    if-nez v0, :cond_0

    iget-object v0, p0, La32;->a:LYc2;

    invoke-interface {v0, p1, p2, p3}, LYc2;->d(Landroidx/media3/common/DataReader;IZ)I

    move-result p1

    return p1

    :cond_0
    invoke-virtual {p0, p2}, La32;->e(I)V

    iget-object v0, p0, La32;->f:[B

    iget v1, p0, La32;->e:I

    invoke-interface {p1, v0, v1, p2}, Landroidx/media3/common/DataReader;->read([BII)I

    move-result p1

    const/4 p2, -0x1

    if-ne p1, p2, :cond_2

    if-eqz p3, :cond_1

    return p2

    :cond_1
    new-instance p1, Ljava/io/EOFException;

    invoke-direct {p1}, Ljava/io/EOFException;-><init>()V

    throw p1

    :cond_2
    iget p2, p0, La32;->e:I

    add-int/2addr p2, p1

    iput p2, p0, La32;->e:I

    return p1
.end method

.method public final e(I)V
    .locals 4

    iget-object v0, p0, La32;->f:[B

    array-length v0, v0

    iget v1, p0, La32;->e:I

    sub-int/2addr v0, v1

    if-lt v0, p1, :cond_0

    return-void

    :cond_0
    iget v0, p0, La32;->d:I

    sub-int/2addr v1, v0

    mul-int/lit8 v0, v1, 0x2

    add-int/2addr p1, v1

    invoke-static {v0, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    iget-object v0, p0, La32;->f:[B

    array-length v2, v0

    if-gt p1, v2, :cond_1

    move-object p1, v0

    goto :goto_0

    :cond_1
    new-array p1, p1, [B

    :goto_0
    iget v2, p0, La32;->d:I

    const/4 v3, 0x0

    invoke-static {v0, v2, p1, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput v3, p0, La32;->d:I

    iput v1, p0, La32;->e:I

    iput-object p1, p0, La32;->f:[B

    return-void
.end method
