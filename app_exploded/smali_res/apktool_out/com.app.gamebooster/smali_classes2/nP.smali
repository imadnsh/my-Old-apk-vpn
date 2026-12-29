.class public final LnP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ls71;


# instance fields
.field public final a:LXk1;


# direct methods
.method public constructor <init>(LXk1;)V
    .locals 1

    sget-object v0, LFg1;->a:LFg1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LnP;->a:LXk1;

    return-void
.end method


# virtual methods
.method public final F(IJJ)J
    .locals 0

    const/4 p2, 0x2

    if-ne p1, p2, :cond_1

    sget-object p1, LFg1;->a:LFg1;

    const/16 p1, 0x20

    shr-long p1, p4, p1

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    const/4 p2, 0x0

    cmpg-float p1, p1, p2

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Ljava/util/concurrent/CancellationException;

    const-string p2, "Scroll cancelled"

    invoke-direct {p1, p2}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    const-wide/16 p1, 0x0

    return-wide p1
.end method

.method public final P(JJLyF;)Ljava/lang/Object;
    .locals 0

    sget-object p1, LFg1;->a:LFg1;

    sget-object p1, LFg1;->a:LFg1;

    const/4 p1, 0x0

    const/4 p2, 0x1

    invoke-static {p3, p4, p1, p1, p2}, Ltm2;->a(JFFI)J

    move-result-wide p1

    new-instance p3, Ltm2;

    invoke-direct {p3, p1, p2}, Ltm2;-><init>(J)V

    return-object p3
.end method

.method public final v(IJ)J
    .locals 8

    sget-object v0, LFg1;->a:LFg1;

    const/4 v0, 0x1

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LnP;->a:LXk1;

    iget-object v0, p1, LXk1;->d:LjG0;

    iget-object v1, p1, LXk1;->d:LjG0;

    iget-object v0, v0, LjG0;->d:Ljava/lang/Object;

    check-cast v0, LKl1;

    invoke-virtual {v0}, LKl1;->h()F

    move-result v0

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    float-to-double v2, v0

    const-wide v4, 0x3eb0c6f7a0b5ed8dL    # 1.0E-6

    cmpl-double v0, v2, v4

    if-lez v0, :cond_1

    const/16 v0, 0x20

    shr-long v2, p2, v0

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    const/4 v4, 0x0

    cmpl-float v3, v3, v4

    if-lez v3, :cond_1

    iget-object v3, v1, LjG0;->d:Ljava/lang/Object;

    check-cast v3, LKl1;

    invoke-virtual {v3}, LKl1;->h()F

    move-result v3

    invoke-virtual {p1}, LXk1;->n()I

    move-result v5

    int-to-float v5, v5

    mul-float/2addr v3, v5

    invoke-virtual {p1}, LXk1;->l()LKk1;

    move-result-object v5

    iget v5, v5, LKk1;->b:I

    invoke-virtual {p1}, LXk1;->l()LKk1;

    move-result-object v6

    iget v6, v6, LKk1;->c:I

    add-int/2addr v5, v6

    int-to-float v5, v5

    iget-object v6, v1, LjG0;->d:Ljava/lang/Object;

    check-cast v6, LKl1;

    invoke-virtual {v6}, LKl1;->h()F

    move-result v6

    invoke-static {v6}, Ljava/lang/Math;->signum(F)F

    move-result v6

    neg-float v6, v6

    mul-float/2addr v5, v6

    add-float/2addr v5, v3

    iget-object v1, v1, LjG0;->d:Ljava/lang/Object;

    check-cast v1, LKl1;

    invoke-virtual {v1}, LKl1;->h()F

    move-result v1

    cmpl-float v1, v1, v4

    if-lez v1, :cond_0

    move v7, v5

    move v5, v3

    move v3, v7

    :cond_0
    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    invoke-static {v1, v3, v5}, Lfk0;->q(FFF)F

    move-result v1

    neg-float v1, v1

    iget-object p1, p1, LXk1;->k:LFP;

    invoke-virtual {p1, v1}, LFP;->e(F)F

    move-result p1

    neg-float p1, p1

    sget-object v1, LFg1;->a:LFg1;

    const-wide v1, 0xffffffffL

    and-long/2addr p2, v1

    long-to-int p2, p2

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v3, p1

    invoke-static {p2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    shl-long/2addr v3, v0

    and-long/2addr p1, v1

    or-long/2addr p1, v3

    return-wide p1

    :cond_1
    const-wide/16 p1, 0x0

    return-wide p1
.end method
