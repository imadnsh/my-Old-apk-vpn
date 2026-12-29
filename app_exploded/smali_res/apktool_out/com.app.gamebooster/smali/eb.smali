.class public final Leb;
.super Landroid/text/TextPaint;
.source "SourceFile"


# instance fields
.field public a:Laa;

.field public b:Lv72;

.field public c:I

.field public d:LsS1;

.field public e:Lzz;

.field public f:LRq;

.field public g:LrR;

.field public h:LoV1;

.field public i:LJW;


# virtual methods
.method public final a()Lfl1;
    .locals 1

    iget-object v0, p0, Leb;->a:Laa;

    if-eqz v0, :cond_0

    return-object v0

    :cond_0
    new-instance v0, Laa;

    invoke-direct {v0, p0}, Laa;-><init>(Landroid/graphics/Paint;)V

    iput-object v0, p0, Leb;->a:Laa;

    return-object v0
.end method

.method public final b(I)V
    .locals 1

    iget v0, p0, Leb;->c:I

    if-ne p1, v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p0}, Leb;->a()Lfl1;

    move-result-object v0

    check-cast v0, Laa;

    invoke-virtual {v0, p1}, Laa;->f(I)V

    iput p1, p0, Leb;->c:I

    return-void
.end method

.method public final c(LRq;JF)V
    .locals 5

    const/4 v0, 0x0

    if-nez p1, :cond_0

    iput-object v0, p0, Leb;->g:LrR;

    iput-object v0, p0, Leb;->f:LRq;

    iput-object v0, p0, Leb;->h:LoV1;

    invoke-virtual {p0, v0}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    return-void

    :cond_0
    instance-of v1, p1, LAX1;

    if-eqz v1, :cond_1

    check-cast p1, LAX1;

    iget-wide p1, p1, LAX1;->a:J

    invoke-static {p4, p1, p2}, LQF0;->M(FJ)J

    move-result-wide p1

    invoke-virtual {p0, p1, p2}, Leb;->d(J)V

    return-void

    :cond_1
    instance-of v1, p1, LqS1;

    if-eqz v1, :cond_7

    iget-object v1, p0, Leb;->f:LRq;

    invoke-static {v1, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    iget-object v1, p0, Leb;->h:LoV1;

    if-nez v1, :cond_2

    move v1, v2

    goto :goto_0

    :cond_2
    iget-wide v3, v1, LoV1;->a:J

    invoke-static {v3, v4, p2, p3}, LoV1;->a(JJ)Z

    move-result v1

    :goto_0
    if-nez v1, :cond_5

    :cond_3
    const-wide v3, 0x7fc000007fc00000L    # 2.247117487993712E307

    cmp-long v1, p2, v3

    if-eqz v1, :cond_4

    const/4 v2, 0x1

    :cond_4
    if-eqz v2, :cond_5

    iput-object p1, p0, Leb;->f:LRq;

    new-instance v1, LoV1;

    invoke-direct {v1, p2, p3}, LoV1;-><init>(J)V

    iput-object v1, p0, Leb;->h:LoV1;

    new-instance v1, Ldb;

    invoke-direct {v1, p1, p2, p3}, Ldb;-><init>(LRq;J)V

    invoke-static {v1}, Lje0;->t(Lte0;)LrR;

    move-result-object p1

    iput-object p1, p0, Leb;->g:LrR;

    :cond_5
    invoke-virtual {p0}, Leb;->a()Lfl1;

    move-result-object p1

    iget-object p2, p0, Leb;->g:LrR;

    if-eqz p2, :cond_6

    invoke-virtual {p2}, LrR;->getValue()Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/graphics/Shader;

    goto :goto_1

    :cond_6
    move-object p2, v0

    :goto_1
    check-cast p1, Laa;

    invoke-virtual {p1, p2}, Laa;->j(Landroid/graphics/Shader;)V

    iput-object v0, p0, Leb;->e:Lzz;

    invoke-static {p0, p4}, LUv2;->k0(Landroid/text/TextPaint;F)V

    return-void

    :cond_7
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final d(J)V
    .locals 4

    iget-object v0, p0, Leb;->e:Lzz;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move v0, v1

    goto :goto_0

    :cond_0
    iget-wide v2, v0, Lzz;->a:J

    invoke-static {v2, v3, p1, p2}, Lzz;->c(JJ)Z

    move-result v0

    :goto_0
    if-nez v0, :cond_2

    const-wide/16 v2, 0x10

    cmp-long v0, p1, v2

    if-eqz v0, :cond_1

    const/4 v1, 0x1

    :cond_1
    if-eqz v1, :cond_2

    new-instance v0, Lzz;

    invoke-direct {v0, p1, p2}, Lzz;-><init>(J)V

    iput-object v0, p0, Leb;->e:Lzz;

    invoke-static {p1, p2}, LyB2;->a0(J)I

    move-result p1

    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setColor(I)V

    const/4 p1, 0x0

    iput-object p1, p0, Leb;->g:LrR;

    iput-object p1, p0, Leb;->f:LRq;

    iput-object p1, p0, Leb;->h:LoV1;

    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setShader(Landroid/graphics/Shader;)Landroid/graphics/Shader;

    :cond_2
    return-void
.end method

.method public final e(LJW;)V
    .locals 2

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Leb;->i:LJW;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iput-object p1, p0, Leb;->i:LJW;

    sget-object v0, LG70;->a:LG70;

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object p1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    return-void

    :cond_1
    instance-of v0, p1, LF12;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Leb;->a()Lfl1;

    move-result-object v0

    const/4 v1, 0x1

    check-cast v0, Laa;

    invoke-virtual {v0, v1}, Laa;->n(I)V

    invoke-virtual {p0}, Leb;->a()Lfl1;

    move-result-object v0

    check-cast p1, LF12;

    iget v1, p1, LF12;->a:F

    check-cast v0, Laa;

    invoke-virtual {v0, v1}, Laa;->m(F)V

    invoke-virtual {p0}, Leb;->a()Lfl1;

    move-result-object v0

    iget v1, p1, LF12;->b:F

    check-cast v0, Laa;

    iget-object v0, v0, Laa;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    invoke-virtual {p0}, Leb;->a()Lfl1;

    move-result-object v0

    iget v1, p1, LF12;->d:I

    check-cast v0, Laa;

    invoke-virtual {v0, v1}, Laa;->l(I)V

    invoke-virtual {p0}, Leb;->a()Lfl1;

    move-result-object v0

    iget p1, p1, LF12;->c:I

    check-cast v0, Laa;

    invoke-virtual {v0, p1}, Laa;->k(I)V

    invoke-virtual {p0}, Leb;->a()Lfl1;

    move-result-object p1

    check-cast p1, Laa;

    iget-object p1, p1, Laa;->b:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Paint;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    return-void

    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    :cond_3
    :goto_0
    return-void
.end method

.method public final f(LsS1;)V
    .locals 5

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Leb;->d:LsS1;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iput-object p1, p0, Leb;->d:LsS1;

    sget-object v0, LsS1;->d:LsS1;

    invoke-virtual {p1, v0}, LsS1;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, Landroid/graphics/Paint;->clearShadowLayer()V

    return-void

    :cond_1
    iget-object p1, p0, Leb;->d:LsS1;

    iget v0, p1, LsS1;->c:F

    const/4 v1, 0x0

    cmpg-float v1, v0, v1

    if-nez v1, :cond_2

    const/4 v0, 0x1

    :cond_2
    iget-wide v1, p1, LsS1;->b:J

    const/16 p1, 0x20

    shr-long/2addr v1, p1

    long-to-int p1, v1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    iget-object v1, p0, Leb;->d:LsS1;

    iget-wide v1, v1, LsS1;->b:J

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    iget-object v2, p0, Leb;->d:LsS1;

    iget-wide v2, v2, LsS1;->a:J

    invoke-static {v2, v3}, LyB2;->a0(J)I

    move-result v2

    invoke-virtual {p0, v0, p1, v1, v2}, Landroid/graphics/Paint;->setShadowLayer(FFFI)V

    :cond_3
    :goto_0
    return-void
.end method

.method public final g(Lv72;)V
    .locals 3

    if-nez p1, :cond_0

    goto :goto_1

    :cond_0
    iget-object v0, p0, Leb;->b:Lv72;

    invoke-static {v0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    iput-object p1, p0, Leb;->b:Lv72;

    iget p1, p1, Lv72;->a:I

    or-int/lit8 v0, p1, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-ne v0, p1, :cond_1

    move p1, v2

    goto :goto_0

    :cond_1
    move p1, v1

    :goto_0
    invoke-virtual {p0, p1}, Landroid/graphics/Paint;->setUnderlineText(Z)V

    iget-object p1, p0, Leb;->b:Lv72;

    iget p1, p1, Lv72;->a:I

    or-int/lit8 v0, p1, 0x2

    if-ne v0, p1, :cond_2

    move v1, v2

    :cond_2
    invoke-virtual {p0, v1}, Landroid/graphics/Paint;->setStrikeThruText(Z)V

    :cond_3
    :goto_1
    return-void
.end method
