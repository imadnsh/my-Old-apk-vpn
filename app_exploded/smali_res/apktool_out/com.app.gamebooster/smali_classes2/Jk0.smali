.class public final LJk0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LYc2;


# static fields
.field public static final f:Landroidx/media3/common/Format;

.field public static final g:Landroidx/media3/common/Format;


# instance fields
.field public final a:LYc2;

.field public final b:Landroidx/media3/common/Format;

.field public c:Landroidx/media3/common/Format;

.field public d:[B

.field public e:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Landroidx/media3/common/Format$Builder;

    invoke-direct {v0}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v1, "application/id3"

    invoke-virtual {v0, v1}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v0

    sput-object v0, LJk0;->f:Landroidx/media3/common/Format;

    new-instance v0, Landroidx/media3/common/Format$Builder;

    invoke-direct {v0}, Landroidx/media3/common/Format$Builder;-><init>()V

    const-string v1, "application/x-emsg"

    invoke-virtual {v0, v1}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v0

    sput-object v0, LJk0;->g:Landroidx/media3/common/Format;

    return-void
.end method

.method public constructor <init>(LYc2;I)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LJk0;->a:LYc2;

    const/4 p1, 0x1

    if-eq p2, p1, :cond_1

    const/4 p1, 0x3

    if-ne p2, p1, :cond_0

    sget-object p1, LJk0;->g:Landroidx/media3/common/Format;

    iput-object p1, p0, LJk0;->b:Landroidx/media3/common/Format;

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Unknown metadataType: "

    invoke-static {p2, v0}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    sget-object p1, LJk0;->f:Landroidx/media3/common/Format;

    iput-object p1, p0, LJk0;->b:Landroidx/media3/common/Format;

    :goto_0
    const/4 p1, 0x0

    new-array p2, p1, [B

    iput-object p2, p0, LJk0;->d:[B

    iput p1, p0, LJk0;->e:I

    return-void
.end method


# virtual methods
.method public final a(JIIILXc2;)V
    .locals 12

    move/from16 v0, p5

    iget-object v1, p0, LJk0;->c:Landroidx/media3/common/Format;

    invoke-static {v1}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    iget v1, p0, LJk0;->e:I

    sub-int/2addr v1, v0

    sub-int v2, v1, p4

    iget-object v3, p0, LJk0;->d:[B

    invoke-static {v3, v2, v1}, Ljava/util/Arrays;->copyOfRange([BII)[B

    move-result-object v2

    new-instance v3, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v3, v2}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iget-object v2, p0, LJk0;->d:[B

    const/4 v4, 0x0

    invoke-static {v2, v1, v2, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput v0, p0, LJk0;->e:I

    iget-object v0, p0, LJk0;->c:Landroidx/media3/common/Format;

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    iget-object v1, p0, LJk0;->b:Landroidx/media3/common/Format;

    iget-object v2, v1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v0, v2}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, LJk0;->c:Landroidx/media3/common/Format;

    iget-object v0, v0, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    const-string v2, "application/x-emsg"

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v2, "HlsSampleStreamWrapper"

    if-eqz v0, :cond_2

    invoke-static {v3}, Lz20;->c(Landroidx/media3/common/util/ParsableByteArray;)Ly20;

    move-result-object v0

    invoke-virtual {v0}, Ly20;->getWrappedMetadataFormat()Landroidx/media3/common/Format;

    move-result-object v3

    if-eqz v3, :cond_1

    iget-object v5, v1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    iget-object v3, v3, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-static {v5, v3}, Landroidx/media3/common/util/Util;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    new-instance v3, Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v0}, Ly20;->getWrappedMetadataBytes()[B

    move-result-object v0

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    invoke-direct {v3, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    :goto_0
    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v9

    iget-object v5, p0, LJk0;->a:LYc2;

    invoke-interface {v5, v3, v9, v4}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    const/4 v10, 0x0

    move-wide v6, p1

    move v8, p3

    move-object/from16 v11, p6

    invoke-interface/range {v5 .. v11}, LYc2;->a(JIIILXc2;)V

    return-void

    :cond_1
    iget-object p1, v1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v0}, Ly20;->getWrappedMetadataFormat()Landroidx/media3/common/Format;

    move-result-object p2

    new-instance p3, Ljava/lang/StringBuilder;

    const-string v0, "Ignoring EMSG. Expected it to contain wrapped "

    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " but actual wrapped format: "

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_2
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Ignoring sample for unsupported format: "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p2, p0, LJk0;->c:Landroidx/media3/common/Format;

    iget-object p2, p2, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Landroidx/media3/common/util/Log;->w(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final b(Landroidx/media3/common/util/ParsableByteArray;II)V
    .locals 2

    iget p3, p0, LJk0;->e:I

    add-int/2addr p3, p2

    iget-object v0, p0, LJk0;->d:[B

    array-length v1, v0

    if-ge v1, p3, :cond_0

    div-int/lit8 v1, p3, 0x2

    add-int/2addr v1, p3

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object p3

    iput-object p3, p0, LJk0;->d:[B

    :cond_0
    iget-object p3, p0, LJk0;->d:[B

    iget v0, p0, LJk0;->e:I

    invoke-virtual {p1, p3, v0, p2}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget p1, p0, LJk0;->e:I

    add-int/2addr p1, p2

    iput p1, p0, LJk0;->e:I

    return-void
.end method

.method public final c(Landroidx/media3/common/Format;)V
    .locals 1

    iput-object p1, p0, LJk0;->c:Landroidx/media3/common/Format;

    iget-object p1, p0, LJk0;->a:LYc2;

    iget-object v0, p0, LJk0;->b:Landroidx/media3/common/Format;

    invoke-interface {p1, v0}, LYc2;->c(Landroidx/media3/common/Format;)V

    return-void
.end method

.method public final d(Landroidx/media3/common/DataReader;IZ)I
    .locals 3

    iget v0, p0, LJk0;->e:I

    add-int/2addr v0, p2

    iget-object v1, p0, LJk0;->d:[B

    array-length v2, v1

    if-ge v2, v0, :cond_0

    div-int/lit8 v2, v0, 0x2

    add-int/2addr v2, v0

    invoke-static {v1, v2}, Ljava/util/Arrays;->copyOf([BI)[B

    move-result-object v0

    iput-object v0, p0, LJk0;->d:[B

    :cond_0
    iget-object v0, p0, LJk0;->d:[B

    iget v1, p0, LJk0;->e:I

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
    iget p2, p0, LJk0;->e:I

    add-int/2addr p2, p1

    iput p2, p0, LJk0;->e:I

    return p1
.end method
