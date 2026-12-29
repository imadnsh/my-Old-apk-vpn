.class public final Lrw;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public b:J

.field public c:Ljava/lang/Object;


# direct methods
.method public constructor <init>(I)V
    .locals 2

    iput p1, p0, Lrw;->a:I

    packed-switch p1, :pswitch_data_0

    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    .line 7
    iput-wide v0, p0, Lrw;->b:J

    return-void

    .line 8
    :pswitch_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_0
    .end packed-switch
.end method

.method public constructor <init>(JLFg1;)V
    .locals 1

    const/4 v0, 0x4

    iput v0, p0, Lrw;->a:I

    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    iput-object p3, p0, Lrw;->c:Ljava/lang/Object;

    .line 11
    iput-wide p1, p0, Lrw;->b:J

    return-void
.end method

.method public constructor <init>(JLgG1;)V
    .locals 1

    const/4 v0, 0x3

    iput v0, p0, Lrw;->a:I

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-wide p1, p0, Lrw;->b:J

    .line 5
    iput-object p3, p0, Lrw;->c:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LFg1;)V
    .locals 2

    const/4 v0, 0x4

    iput v0, p0, Lrw;->a:I

    const-wide/16 v0, 0x0

    .line 12
    invoke-direct {p0, v0, v1, p1}, Lrw;-><init>(JLFg1;)V

    return-void
.end method

.method public constructor <init>(LTc;)V
    .locals 2

    const/4 v0, 0x2

    iput v0, p0, Lrw;->a:I

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lrw;->c:Ljava/lang/Object;

    const-wide/16 v0, -0x1

    .line 2
    iput-wide v0, p0, Lrw;->b:J

    return-void
.end method


# virtual methods
.method public a(JJF)J
    .locals 5

    invoke-static {p1, p2, p3, p4}, Lsd1;->f(JJ)J

    move-result-wide p1

    iget-wide p3, p0, Lrw;->b:J

    invoke-static {p3, p4, p1, p2}, Lsd1;->g(JJ)J

    move-result-wide p1

    iput-wide p1, p0, Lrw;->b:J

    iget-object p3, p0, Lrw;->c:Ljava/lang/Object;

    check-cast p3, LFg1;

    if-nez p3, :cond_0

    invoke-static {p1, p2}, Lsd1;->c(J)F

    move-result p1

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p1, p2}, Lrw;->h(J)F

    move-result p1

    invoke-static {p1}, Ljava/lang/Math;->abs(F)F

    move-result p1

    :goto_0
    cmpl-float p1, p1, p5

    if-ltz p1, :cond_4

    iget-object p1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast p1, LFg1;

    const-wide p2, 0xffffffffL

    const/16 p4, 0x20

    if-nez p1, :cond_1

    iget-wide v0, p0, Lrw;->b:J

    invoke-static {v0, v1}, Lsd1;->c(J)F

    move-result p1

    shr-long v2, v0, p4

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    div-float/2addr v2, p1

    and-long/2addr v0, p2

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v0

    div-float/2addr v0, p1

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v1, p1

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v3, p1

    shl-long v0, v1, p4

    and-long p1, v3, p2

    or-long/2addr p1, v0

    invoke-static {p5, p1, p2}, Lsd1;->h(FJ)J

    move-result-wide p1

    iget-wide p3, p0, Lrw;->b:J

    invoke-static {p3, p4, p1, p2}, Lsd1;->f(JJ)J

    move-result-wide p1

    return-wide p1

    :cond_1
    iget-wide v0, p0, Lrw;->b:J

    invoke-virtual {p0, v0, v1}, Lrw;->h(J)F

    move-result p1

    iget-wide v0, p0, Lrw;->b:J

    invoke-virtual {p0, v0, v1}, Lrw;->h(J)F

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->signum(F)F

    move-result v0

    mul-float/2addr v0, p5

    sub-float/2addr p1, v0

    iget-wide v0, p0, Lrw;->b:J

    iget-object p5, p0, Lrw;->c:Ljava/lang/Object;

    check-cast p5, LFg1;

    sget-object v2, LFg1;->b:LFg1;

    if-ne p5, v2, :cond_2

    and-long/2addr v0, p2

    :goto_1
    long-to-int p5, v0

    invoke-static {p5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p5

    goto :goto_2

    :cond_2
    shr-long/2addr v0, p4

    goto :goto_1

    :goto_2
    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, LFg1;

    if-ne v0, v2, :cond_3

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v0, p1

    invoke-static {p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v2, p1

    shl-long p4, v0, p4

    and-long p1, v2, p2

    or-long/2addr p1, p4

    return-wide p1

    :cond_3
    invoke-static {p5}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p5

    int-to-long v0, p5

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v2, p1

    shl-long p4, v0, p4

    and-long p1, v2, p2

    or-long/2addr p1, p4

    return-wide p1

    :cond_4
    const-wide p1, 0x7fc000007fc00000L    # 2.247117487993712E307

    return-wide p1
.end method

.method public b(I)V
    .locals 4

    const/16 v0, 0x40

    if-lt p1, v0, :cond_1

    iget-object v1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v1, Lrw;

    if-eqz v1, :cond_0

    sub-int/2addr p1, v0

    invoke-virtual {v1, p1}, Lrw;->b(I)V

    :cond_0
    return-void

    :cond_1
    iget-wide v0, p0, Lrw;->b:J

    const-wide/16 v2, 0x1

    shl-long/2addr v2, p1

    not-long v2, v2

    and-long/2addr v0, v2

    iput-wide v0, p0, Lrw;->b:J

    return-void
.end method

.method public c(I)I
    .locals 6

    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, Lrw;

    const/16 v1, 0x40

    const-wide/16 v2, 0x1

    if-nez v0, :cond_1

    if-lt p1, v1, :cond_0

    iget-wide v0, p0, Lrw;->b:J

    invoke-static {v0, v1}, Ljava/lang/Long;->bitCount(J)I

    move-result p1

    return p1

    :cond_0
    iget-wide v0, p0, Lrw;->b:J

    shl-long v4, v2, p1

    sub-long/2addr v4, v2

    and-long/2addr v0, v4

    invoke-static {v0, v1}, Ljava/lang/Long;->bitCount(J)I

    move-result p1

    return p1

    :cond_1
    if-ge p1, v1, :cond_2

    iget-wide v0, p0, Lrw;->b:J

    shl-long v4, v2, p1

    sub-long/2addr v4, v2

    and-long/2addr v0, v4

    invoke-static {v0, v1}, Ljava/lang/Long;->bitCount(J)I

    move-result p1

    return p1

    :cond_2
    sub-int/2addr p1, v1

    invoke-virtual {v0, p1}, Lrw;->c(I)I

    move-result p1

    iget-wide v0, p0, Lrw;->b:J

    invoke-static {v0, v1}, Ljava/lang/Long;->bitCount(J)I

    move-result v0

    add-int/2addr v0, p1

    return v0
.end method

.method public d()V
    .locals 2

    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, Lrw;

    if-nez v0, :cond_0

    new-instance v0, Lrw;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lrw;-><init>(I)V

    iput-object v0, p0, Lrw;->c:Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method public e(I)Z
    .locals 4

    const/16 v0, 0x40

    if-lt p1, v0, :cond_0

    invoke-virtual {p0}, Lrw;->d()V

    iget-object v1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v1, Lrw;

    sub-int/2addr p1, v0

    invoke-virtual {v1, p1}, Lrw;->e(I)Z

    move-result p1

    return p1

    :cond_0
    iget-wide v0, p0, Lrw;->b:J

    const-wide/16 v2, 0x1

    shl-long/2addr v2, p1

    and-long/2addr v0, v2

    const-wide/16 v2, 0x0

    cmp-long p1, v0, v2

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public f()J
    .locals 7

    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, LTc;

    iget-wide v1, p0, Lrw;->b:J

    const-wide/16 v3, -0x1

    cmp-long v3, v1, v3

    if-eqz v3, :cond_0

    return-wide v1

    :cond_0
    const-wide/16 v1, 0x0

    iput-wide v1, p0, Lrw;->b:J

    invoke-virtual {v0}, LTc;->a()I

    move-result v1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    iget-wide v3, p0, Lrw;->b:J

    invoke-virtual {v0, v2}, LTc;->b(I)I

    move-result v5

    int-to-long v5, v5

    add-long/2addr v3, v5

    iput-wide v3, p0, Lrw;->b:J

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    iget-wide v0, p0, Lrw;->b:J

    return-wide v0
.end method

.method public g(IZ)V
    .locals 9

    const/16 v0, 0x40

    if-lt p1, v0, :cond_0

    invoke-virtual {p0}, Lrw;->d()V

    iget-object v1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v1, Lrw;

    sub-int/2addr p1, v0

    invoke-virtual {v1, p1, p2}, Lrw;->g(IZ)V

    return-void

    :cond_0
    iget-wide v0, p0, Lrw;->b:J

    const-wide/high16 v2, -0x8000000000000000L

    and-long/2addr v2, v0

    const-wide/16 v4, 0x0

    cmp-long v2, v2, v4

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_1

    move v2, v4

    goto :goto_0

    :cond_1
    move v2, v3

    :goto_0
    const-wide/16 v5, 0x1

    shl-long v7, v5, p1

    sub-long/2addr v7, v5

    and-long v5, v0, v7

    not-long v7, v7

    and-long/2addr v0, v7

    shl-long/2addr v0, v4

    or-long/2addr v0, v5

    iput-wide v0, p0, Lrw;->b:J

    if-eqz p2, :cond_2

    invoke-virtual {p0, p1}, Lrw;->k(I)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0, p1}, Lrw;->b(I)V

    :goto_1
    if-nez v2, :cond_4

    iget-object p1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast p1, Lrw;

    if-eqz p1, :cond_3

    goto :goto_2

    :cond_3
    return-void

    :cond_4
    :goto_2
    invoke-virtual {p0}, Lrw;->d()V

    iget-object p1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast p1, Lrw;

    invoke-virtual {p1, v3, v2}, Lrw;->g(IZ)V

    return-void
.end method

.method public h(J)F
    .locals 2

    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, LFg1;

    sget-object v1, LFg1;->b:LFg1;

    if-ne v0, v1, :cond_0

    const/16 v0, 0x20

    shr-long/2addr p1, v0

    :goto_0
    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    return p1

    :cond_0
    const-wide v0, 0xffffffffL

    and-long/2addr p1, v0

    goto :goto_0
.end method

.method public i(I)Z
    .locals 10

    const/16 v0, 0x40

    if-lt p1, v0, :cond_0

    invoke-virtual {p0}, Lrw;->d()V

    iget-object v1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v1, Lrw;

    sub-int/2addr p1, v0

    invoke-virtual {v1, p1}, Lrw;->i(I)Z

    move-result p1

    return p1

    :cond_0
    const-wide/16 v0, 0x1

    shl-long v2, v0, p1

    iget-wide v4, p0, Lrw;->b:J

    and-long v6, v4, v2

    const-wide/16 v8, 0x0

    cmp-long p1, v6, v8

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-eqz p1, :cond_1

    move p1, v6

    goto :goto_0

    :cond_1
    move p1, v7

    :goto_0
    not-long v8, v2

    and-long/2addr v4, v8

    iput-wide v4, p0, Lrw;->b:J

    sub-long/2addr v2, v0

    and-long v0, v4, v2

    not-long v2, v2

    and-long/2addr v2, v4

    invoke-static {v2, v3, v6}, Ljava/lang/Long;->rotateRight(JI)J

    move-result-wide v2

    or-long/2addr v0, v2

    iput-wide v0, p0, Lrw;->b:J

    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, Lrw;

    if-eqz v0, :cond_3

    invoke-virtual {v0, v7}, Lrw;->e(I)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x3f

    invoke-virtual {p0, v0}, Lrw;->k(I)V

    :cond_2
    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, Lrw;

    invoke-virtual {v0, v7}, Lrw;->i(I)Z

    :cond_3
    return p1
.end method

.method public j()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lrw;->b:J

    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, Lrw;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lrw;->j()V

    :cond_0
    return-void
.end method

.method public k(I)V
    .locals 4

    const/16 v0, 0x40

    if-lt p1, v0, :cond_0

    invoke-virtual {p0}, Lrw;->d()V

    iget-object v1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v1, Lrw;

    sub-int/2addr p1, v0

    invoke-virtual {v1, p1}, Lrw;->k(I)V

    return-void

    :cond_0
    iget-wide v0, p0, Lrw;->b:J

    const-wide/16 v2, 0x1

    shl-long/2addr v2, p1

    or-long/2addr v0, v2

    iput-wide v0, p0, Lrw;->b:J

    return-void
.end method

.method public l(Ljava/lang/Exception;)V
    .locals 4

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iget-object v2, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v2, Ljava/lang/Exception;

    if-nez v2, :cond_0

    iput-object p1, p0, Lrw;->c:Ljava/lang/Object;

    const-wide/16 v2, 0x64

    add-long/2addr v2, v0

    iput-wide v2, p0, Lrw;->b:J

    :cond_0
    iget-wide v2, p0, Lrw;->b:J

    cmp-long v0, v0, v2

    if-ltz v0, :cond_2

    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Exception;

    if-eq v0, p1, :cond_1

    invoke-virtual {v0, p1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :cond_1
    iget-object p1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Exception;

    const/4 v0, 0x0

    iput-object v0, p0, Lrw;->c:Ljava/lang/Object;

    throw p1

    :cond_2
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    iget v0, p0, Lrw;->a:I

    packed-switch v0, :pswitch_data_0

    invoke-super {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :pswitch_0
    iget-object v0, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v0, Lrw;

    if-nez v0, :cond_0

    iget-wide v0, p0, Lrw;->b:J

    invoke-static {v0, v1}, Ljava/lang/Long;->toBinaryString(J)Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lrw;->c:Ljava/lang/Object;

    check-cast v1, Lrw;

    invoke-virtual {v1}, Lrw;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "xx"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lrw;->b:J

    invoke-static {v1, v2}, Ljava/lang/Long;->toBinaryString(J)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_0
    return-object v0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
