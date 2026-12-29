.class public final LVt;
.super LIm;
.source "SourceFile"


# instance fields
.field public final r:LJM;

.field public final s:Landroidx/media3/common/util/ParsableByteArray;

.field public t:J

.field public u:LUt;

.field public v:J


# direct methods
.method public constructor <init>()V
    .locals 2

    const/4 v0, 0x6

    invoke-direct {p0, v0}, LIm;-><init>(I)V

    new-instance v0, LJM;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LJM;-><init>(I)V

    iput-object v0, p0, LVt;->r:LJM;

    new-instance v0, Landroidx/media3/common/util/ParsableByteArray;

    invoke-direct {v0}, Landroidx/media3/common/util/ParsableByteArray;-><init>()V

    iput-object v0, p0, LVt;->s:Landroidx/media3/common/util/ParsableByteArray;

    return-void
.end method


# virtual methods
.method public final e(Landroidx/media3/common/Format;)I
    .locals 1

    const-string v0, "application/x-camera-motion"

    iget-object p1, p1, Landroidx/media3/common/Format;->sampleMimeType:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    const/4 p1, 0x4

    invoke-static {p1, v0, v0, v0}, LUG1;->c(IIII)I

    move-result p1

    return p1

    :cond_0
    invoke-static {v0, v0, v0, v0}, LUG1;->c(IIII)I

    move-result p1

    return p1
.end method

.method public final getName()Ljava/lang/String;
    .locals 1

    const-string v0, "CameraMotionRenderer"

    return-object v0
.end method

.method public final handleMessage(ILjava/lang/Object;)V
    .locals 1

    const/16 v0, 0x8

    if-ne p1, v0, :cond_0

    check-cast p2, LUt;

    iput-object p2, p0, LVt;->u:LUt;

    :cond_0
    return-void
.end method

.method public final isReady()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method

.method public final j(JJ)V
    .locals 5

    :cond_0
    :goto_0
    invoke-virtual {p0}, LIm;->o()Z

    move-result p3

    if-nez p3, :cond_7

    iget-wide p3, p0, LVt;->v:J

    const-wide/32 v0, 0x186a0

    add-long/2addr v0, p1

    cmp-long p3, p3, v0

    if-gez p3, :cond_7

    iget-object p3, p0, LVt;->r:LJM;

    invoke-virtual {p3}, LJM;->t()V

    iget-object p4, p0, LIm;->c:Lgz2;

    invoke-virtual {p4}, Lgz2;->k()V

    const/4 v0, 0x0

    invoke-virtual {p0, p4, p3, v0}, LIm;->x(Lgz2;LJM;I)I

    move-result p4

    const/4 v1, -0x4

    if-ne p4, v1, :cond_7

    const/4 p4, 0x4

    invoke-virtual {p3, p4}, LWi;->i(I)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_4

    :cond_1
    iget-wide v1, p3, LJM;->g:J

    iput-wide v1, p0, LVt;->v:J

    iget-wide v3, p0, LIm;->l:J

    cmp-long v1, v1, v3

    if-gez v1, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    move v1, v0

    :goto_1
    iget-object v2, p0, LVt;->u:LUt;

    if-eqz v2, :cond_0

    if-eqz v1, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p3}, LJM;->w()V

    iget-object p3, p3, LJM;->e:Ljava/nio/ByteBuffer;

    invoke-static {p3}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/nio/ByteBuffer;

    invoke-virtual {p3}, Ljava/nio/Buffer;->remaining()I

    move-result v1

    const/16 v2, 0x10

    if-eq v1, v2, :cond_4

    const/4 p3, 0x0

    goto :goto_3

    :cond_4
    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    invoke-virtual {p3}, Ljava/nio/Buffer;->limit()I

    move-result v2

    iget-object v3, p0, LVt;->s:Landroidx/media3/common/util/ParsableByteArray;

    invoke-virtual {v3, v1, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset([BI)V

    invoke-virtual {p3}, Ljava/nio/ByteBuffer;->arrayOffset()I

    move-result p3

    add-int/2addr p3, p4

    invoke-virtual {v3, p3}, Landroidx/media3/common/util/ParsableByteArray;->setPosition(I)V

    const/4 p3, 0x3

    new-array p4, p3, [F

    :goto_2
    if-ge v0, p3, :cond_5

    invoke-virtual {v3}, Landroidx/media3/common/util/ParsableByteArray;->readLittleEndianInt()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    aput v1, p4, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_5
    move-object p3, p4

    :goto_3
    if-nez p3, :cond_6

    goto :goto_0

    :cond_6
    iget-object p4, p0, LVt;->u:LUt;

    invoke-static {p4}, Landroidx/media3/common/util/Util;->castNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, LUt;

    iget-wide v0, p0, LVt;->v:J

    iget-wide v2, p0, LVt;->t:J

    sub-long/2addr v0, v2

    invoke-interface {p4, v0, v1, p3}, LUt;->onCameraMotion(J[F)V

    goto/16 :goto_0

    :cond_7
    :goto_4
    return-void
.end method

.method public final p()V
    .locals 1

    iget-object v0, p0, LVt;->u:LUt;

    if-eqz v0, :cond_0

    invoke-interface {v0}, LUt;->onCameraMotionReset()V

    :cond_0
    return-void
.end method

.method public final r(JZ)V
    .locals 0

    const-wide/high16 p1, -0x8000000000000000L

    iput-wide p1, p0, LVt;->v:J

    iget-object p1, p0, LVt;->u:LUt;

    if-eqz p1, :cond_0

    invoke-interface {p1}, LUt;->onCameraMotionReset()V

    :cond_0
    return-void
.end method

.method public final w([Landroidx/media3/common/Format;JJ)V
    .locals 0

    iput-wide p4, p0, LVt;->t:J

    return-void
.end method
