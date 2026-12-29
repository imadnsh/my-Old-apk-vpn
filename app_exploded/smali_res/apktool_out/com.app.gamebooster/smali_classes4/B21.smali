.class public final LB21;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LnZ;


# instance fields
.field public final a:Landroidx/media3/common/util/ParsableByteArray;

.field public final b:LC21;

.field public final c:Ljava/lang/String;

.field public final d:I

.field public e:LYc2;

.field public f:Ljava/lang/String;

.field public g:I

.field public h:I

.field public i:Z

.field public j:Z

.field public k:J

.field public l:I

.field public m:J


# direct methods
.method public constructor <init>(Ljava/lang/String;I)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LB21;->g:I

    new-instance v1, Landroidx/media3/common/util/ParsableByteArray;

    const/4 v2, 0x4

    invoke-direct {v1, v2}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    iput-object v1, p0, LB21;->a:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    const/4 v2, -0x1

    aput-byte v2, v1, v0

    new-instance v0, LC21;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LB21;->b:LC21;

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LB21;->m:J

    iput-object p1, p0, LB21;->c:Ljava/lang/String;

    iput p2, p0, LB21;->d:I

    return-void
.end method


# virtual methods
.method public final a(Landroidx/media3/common/util/ParsableByteArray;)V
    .locals 12

    iget-object v0, p0, LB21;->e:LYc2;

    invoke-static {v0}, Landroidx/media3/common/util/Assertions;->checkStateNotNull(Ljava/lang/Object;)Ljava/lang/Object;

    :goto_0
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    if-lez v0, :cond_c

    iget v0, p0, LB21;->g:I

    iget-object v1, p0, LB21;->a:Landroidx/media3/common/util/ParsableByteArray;

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v0, :cond_7

    if-eq v0, v4, :cond_3

    if-ne v0, v3, :cond_2

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    iget v1, p0, LB21;->l:I

    iget v3, p0, LB21;->h:I

    sub-int/2addr v1, v3

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    iget-object v1, p0, LB21;->e:LYc2;

    invoke-interface {v1, p1, v0, v2}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iget v1, p0, LB21;->h:I

    add-int/2addr v1, v0

    iput v1, p0, LB21;->h:I

    iget v0, p0, LB21;->l:I

    if-ge v1, v0, :cond_0

    goto :goto_0

    :cond_0
    iget-wide v0, p0, LB21;->m:J

    const-wide v5, -0x7fffffffffffffffL    # -4.9E-324

    cmp-long v0, v0, v5

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    move v4, v2

    :goto_1
    invoke-static {v4}, Landroidx/media3/common/util/Assertions;->checkState(Z)V

    iget-object v5, p0, LB21;->e:LYc2;

    iget-wide v6, p0, LB21;->m:J

    iget v9, p0, LB21;->l:I

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v8, 0x1

    invoke-interface/range {v5 .. v11}, LYc2;->a(JIIILXc2;)V

    iget-wide v0, p0, LB21;->m:J

    iget-wide v3, p0, LB21;->k:J

    add-long/2addr v0, v3

    iput-wide v0, p0, LB21;->m:J

    iput v2, p0, LB21;->h:I

    iput v2, p0, LB21;->g:I

    goto :goto_0

    :cond_2
    new-instance p1, Ljava/lang/IllegalStateException;

    invoke-direct {p1}, Ljava/lang/IllegalStateException;-><init>()V

    throw p1

    :cond_3
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v0

    iget v5, p0, LB21;->h:I

    const/4 v6, 0x4

    rsub-int/lit8 v5, v5, 0x4

    invoke-static {v0, v5}, Ljava/lang/Math;->min(II)I

    move-result v0

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v5

    iget v7, p0, LB21;->h:I

    invoke-virtual {p1, v5, v7, v0}, Landroidx/media3/common/util/ParsableByteArray;->readBytes([BII)V

    iget v5, p0, LB21;->h:I

    add-int/2addr v5, v0

    iput v5, p0, LB21;->h:I

    if-ge v5, v6, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v0

    iget-object v5, p0, LB21;->b:LC21;

    invoke-virtual {v5, v0}, LC21;->a(I)Z

    move-result v0

    if-nez v0, :cond_5

    iput v2, p0, LB21;->h:I

    iput v4, p0, LB21;->g:I

    goto/16 :goto_0

    :cond_5
    iget v0, v5, LC21;->b:I

    iput v0, p0, LB21;->l:I

    iget-boolean v0, p0, LB21;->i:Z

    if-nez v0, :cond_6

    iget v0, v5, LC21;->f:I

    int-to-long v7, v0

    const-wide/32 v9, 0xf4240

    mul-long/2addr v7, v9

    iget v0, v5, LC21;->c:I

    int-to-long v9, v0

    div-long/2addr v7, v9

    iput-wide v7, p0, LB21;->k:J

    new-instance v0, Landroidx/media3/common/Format$Builder;

    invoke-direct {v0}, Landroidx/media3/common/Format$Builder;-><init>()V

    iget-object v7, p0, LB21;->f:Ljava/lang/String;

    invoke-virtual {v0, v7}, Landroidx/media3/common/Format$Builder;->setId(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v7, v5, LC21;->g:Ljava/io/Serializable;

    check-cast v7, Ljava/lang/String;

    invoke-virtual {v0, v7}, Landroidx/media3/common/Format$Builder;->setSampleMimeType(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    const/16 v7, 0x1000

    invoke-virtual {v0, v7}, Landroidx/media3/common/Format$Builder;->setMaxInputSize(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget v7, v5, LC21;->d:I

    invoke-virtual {v0, v7}, Landroidx/media3/common/Format$Builder;->setChannelCount(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget v5, v5, LC21;->c:I

    invoke-virtual {v0, v5}, Landroidx/media3/common/Format$Builder;->setSampleRate(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget-object v5, p0, LB21;->c:Ljava/lang/String;

    invoke-virtual {v0, v5}, Landroidx/media3/common/Format$Builder;->setLanguage(Ljava/lang/String;)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    iget v5, p0, LB21;->d:I

    invoke-virtual {v0, v5}, Landroidx/media3/common/Format$Builder;->setRoleFlags(I)Landroidx/media3/common/Format$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/media3/common/Format$Builder;->build()Landroidx/media3/common/Format;

    move-result-object v0

    iget-object v5, p0, LB21;->e:LYc2;

    invoke-interface {v5, v0}, LYc2;->c(Landroidx/media3/common/Format;)V

    iput-boolean v4, p0, LB21;->i:Z

    :cond_6
    invoke-virtual {v1, v2}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iget-object v0, p0, LB21;->e:LYc2;

    invoke-interface {v0, v1, v6, v2}, LYc2;->b(Landroidx/media3/common/util/ParsableByteArray;II)V

    iput v3, p0, LB21;->g:I

    goto/16 :goto_0

    :cond_7
    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v0

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->getPosition()I

    move-result v5

    invoke-virtual {p1}, Landroidx/media3/common/util/ParsableByteArray;->limit()I

    move-result v6

    :goto_2
    if-ge v5, v6, :cond_b

    aget-byte v7, v0, v5

    and-int/lit16 v8, v7, 0xff

    const/16 v9, 0xff

    if-ne v8, v9, :cond_8

    move v8, v4

    goto :goto_3

    :cond_8
    move v8, v2

    :goto_3
    iget-boolean v9, p0, LB21;->j:Z

    if-eqz v9, :cond_9

    and-int/lit16 v7, v7, 0xe0

    const/16 v9, 0xe0

    if-ne v7, v9, :cond_9

    move v7, v4

    goto :goto_4

    :cond_9
    move v7, v2

    :goto_4
    iput-boolean v8, p0, LB21;->j:Z

    if-eqz v7, :cond_a

    add-int/lit8 v6, v5, 0x1

    invoke-virtual {p1, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    iput-boolean v2, p0, LB21;->j:Z

    invoke-virtual {v1}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v1

    aget-byte v0, v0, v5

    aput-byte v0, v1, v4

    iput v3, p0, LB21;->h:I

    iput v4, p0, LB21;->g:I

    goto/16 :goto_0

    :cond_a
    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_b
    invoke-virtual {p1, v6}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    goto/16 :goto_0

    :cond_c
    return-void
.end method

.method public final c()V
    .locals 2

    const/4 v0, 0x0

    iput v0, p0, LB21;->g:I

    iput v0, p0, LB21;->h:I

    iput-boolean v0, p0, LB21;->j:Z

    const-wide v0, -0x7fffffffffffffffL    # -4.9E-324

    iput-wide v0, p0, LB21;->m:J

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

    iput-object v0, p0, LB21;->f:Ljava/lang/String;

    invoke-virtual {p2}, LUL;->c()V

    iget p2, p2, LUL;->c:I

    const/4 v0, 0x1

    invoke-interface {p1, p2, v0}, Lr50;->n(II)LYc2;

    move-result-object p1

    iput-object p1, p0, LB21;->e:LYc2;

    return-void
.end method

.method public final f(IJ)V
    .locals 0

    iput-wide p2, p0, LB21;->m:J

    return-void
.end method
