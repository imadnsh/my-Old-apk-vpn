.class public final Lv2;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# instance fields
.field public final a:Landroidx/media3/common/util/ParsableBitArray;

.field public final b:Landroidx/media3/common/util/ParsableByteArray;

.field public final c:Ljava/lang/String;

.field public final d:I

.field public e:Ljava/lang/String;

.field public f:LYc2;

.field public g:I

.field public h:I

.field public i:Z

.field public j:Z

.field public k:J

.field public l:Landroidx/media3/common/Format;

.field public m:I

.field public n:J


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Landroidx/media3/common/util/ParsableBitArray;

    const/16 v1, 0x10

    new-array v1, v1, [B

    invoke-direct {v0, v1}, Landroidx/media3/common/util/ParsableBitArray;-><init>([B)V

    iput-object v0, p0, Lv2;->a:Landroidx/media3/common/util/ParsableBitArray;

    new-instance v1, Landroidx/media3/common/util/ParsableByteArray;

    iget-object v0, v0, Landroidx/media3/common/util/ParsableBitArray;->data:[B

    invoke-direct {v1, v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>([B)V

    iput-object v1, p0, Lv2;->b:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v0, 0x0

    iput v0, p0, Lv2;->g:I

    iput v0, p0, Lv2;->h:I

    iput-boolean v0, p0, Lv2;->i:Z

    iput-boolean v0, p0, Lv2;->j:Z

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lv2;->n:J

    iput-object p1, p0, Lv2;->c:Ljava/lang/String;

    iput p2, p0, Lv2;->d:I

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 12

    iget-object v0, p0, Lv2;->f:LYc2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    if-lez v0, :cond_d

    iget v0, p0, Lv2;->g:I

    const/4 v1, 0x2

    iget-object v2, p0, Lv2;->b:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v0, :cond_6

    if-eq v0, v3, :cond_3

    if-eq v0, v1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    iget v1, p0, Lv2;->m:I

    iget v2, p0, Lv2;->h:I

    sub-int/2addr v1, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget-object v1, p0, Lv2;->f:LYc2;

    invoke-interface {v1, p1, v0, v4}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v1, p0, Lv2;->h:I

    add-int/2addr v1, v0

    iput v1, p0, Lv2;->h:I

    iget v0, p0, Lv2;->m:I

    if-ne v1, v0, :cond_0

    iget-wide v0, p0, Lv2;->n:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v5

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    move v3, v4

    :goto_1
    invoke-static {v3}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v5, p0, Lv2;->f:LYc2;

    iget-wide v6, p0, Lv2;->n:J

    iget v9, p0, Lv2;->m:I

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v8, 0x1

    invoke-interface/range {v5 .. v11}, LYc2;->a(JIIILXc2;)V

    iget-wide v0, p0, Lv2;->n:J

    iget-wide v2, p0, Lv2;->k:J

    add-long/2addr v0, v2

    iput-wide v0, p0, Lv2;->n:J

    iput v4, p0, Lv2;->g:I

    goto :goto_0

    :cond_3
    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v3

    iget v5, p0, Lv2;->h:I

    const/16 v6, 0x10

    rsub-int/lit8 v5, v5, 0x10

    invoke-static {v3, v5}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget v5, p0, Lv2;->h:I

    invoke-virtual {p1, v0, v5, v3}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget v0, p0, Lv2;->h:I

    add-int/2addr v0, v3

    iput v0, p0, Lv2;->h:I

    if-ne v0, v6, :cond_0

    iget-object v0, p0, Lv2;->a:Landroidx/media3/common/util/ParsableBitArray;

    invoke-virtual {v0, v4}, Landroidx/media3/common/util/ParsableBitArray;->setPosition(I)V

    invoke-static {v0}, Lx2;->b(Landroidx/media3/common/util/ParsableBitArray;)Lw2;

    move-result-object v0

    iget v3, v0, Lw2;->a:I

    iget-object v5, p0, Lv2;->l:Landroidx/media3/common/Format;

    const-string v7, "audio/ac4"

    if-eqz v5, :cond_4

    iget v8, v5, Landroidx/media3/common/Format;->channelCount:I

    if-ne v1, v8, :cond_4

    iget v8, v5, Landroidx/media3/common/Format;->sampleRate:I

    if-ne v3, v8, :cond_4

    iget-object v5, v5, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v7, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_5

    :cond_4
    new-instance v5, Landroidx/media3/common/Format$Builder;

    invoke-direct {v5}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v8, p0, Lv2;->e:Ljava/lang/String;

    invoke-virtual {v5, v8}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v7}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v1}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v5

    invoke-virtual {v5, v3}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    iget-object v5, p0, Lv2;->c:Ljava/lang/String;

    invoke-virtual {v3, v5}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    iget v5, p0, Lv2;->d:I

    invoke-virtual {v3, v5}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v3

    invoke-virtual {v3}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v3

    iput-object v3, p0, Lv2;->l:Landroidx/media3/common/Format;

    iget-object v5, p0, Lv2;->f:LYc2;

    invoke-interface {v5, v3}, LYc2;->c(Landroidx/media3/common/Format;)V

    :cond_5
    iget v3, v0, Lw2;->b:I

    iput v3, p0, Lv2;->m:I

    iget v0, v0, Lw2;->c:I

    int-to-long v7, v0

    const-wide/32 v9, 0xf4240

    mul-long/2addr v7, v9

    iget-object v0, p0, Lv2;->l:Landroidx/media3/common/Format;

    iget v0, v0, Landroidx/media3/common/Format;->sampleRate:I

    int-to-long v9, v0

    div-long/2addr v7, v9

    iput-wide v7, p0, Lv2;->k:J

    invoke-virtual {v2, v4}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v0, p0, Lv2;->f:LYc2;

    invoke-interface {v0, v2, v6, v4}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iput v1, p0, Lv2;->g:I

    goto/16 :goto_0

    :cond_6
    :goto_2
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    if-lez v0, :cond_0

    iget-boolean v0, p0, Lv2;->i:Z

    const/16 v5, 0xac

    if-nez v0, :cond_8

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    if-ne v0, v5, :cond_7

    move v0, v3

    goto :goto_3

    :cond_7
    move v0, v4

    :goto_3
    iput-boolean v0, p0, Lv2;->i:Z

    goto :goto_2

    :cond_8
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedByte()I

    move-result v0

    if-ne v0, v5, :cond_9

    move v5, v3

    goto :goto_4

    :cond_9
    move v5, v4

    :goto_4
    iput-boolean v5, p0, Lv2;->i:Z

    const/16 v5, 0x40

    const/16 v6, 0x41

    if-eq v0, v5, :cond_a

    if-ne v0, v6, :cond_6

    :cond_a
    if-ne v0, v6, :cond_b

    move v0, v3

    goto :goto_5

    :cond_b
    move v0, v4

    :goto_5
    iput-boolean v0, p0, Lv2;->j:Z

    iput v3, p0, Lv2;->g:I

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    const/16 v7, -0x54

    aput-byte v7, v0, v4

    invoke-virtual {v2}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    iget-boolean v2, p0, Lv2;->j:Z

    if-eqz v2, :cond_c

    move v5, v6

    :cond_c
    int-to-byte v2, v5

    aput-byte v2, v0, v3

    iput v1, p0, Lv2;->h:I

    goto/16 :goto_0

    :cond_d
    return-void
.end method

.method public final c()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, Lv2;->g:I

    iput v0, p0, Lv2;->h:I

    iput-boolean v0, p0, Lv2;->i:Z

    iput-boolean v0, p0, Lv2;->j:Z

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, Lv2;->n:J

    return-void
.end method

.method public final d(Z)V
    .locals 0

    return-void
.end method

.method public final e(Lr50;LUL;)V
    .locals 1

    invoke-virtual {p2}, LUL;->b()V

    invoke-virtual {p2}, LUL;->c()V

    iget-object v0, p2, LUL;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lv2;->e:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget p2, p2, LUL;->c:I

    const/4 v0, 0x1

    invoke-interface {p1, p2, v0}, Lr50;->n(II)LYc2;

    move-result-object p1

    iput-object p1, p0, Lv2;->f:LYc2;

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, Lv2;->n:J

    return-void
.end method
