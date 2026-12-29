.class public final Lvu;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LIW;


# instance fields
.field public final a:Luu;

.field public final b:LHS;

.field public c:Laa;

.field public d:Laa;


# direct methods
.method public constructor <init>()V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Luu;

    sget-object v1, Lth0;->b:LdR;

    sget-object v2, LbJ0;->a:LbJ0;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v1, v0, Luu;->a:LcR;

    iput-object v2, v0, Luu;->b:LbJ0;

    sget-object v1, Ln00;->a:Ln00;

    iput-object v1, v0, Luu;->c:Ltu;

    const-wide/16 v1, 0x0

    iput-wide v1, v0, Luu;->d:J

    iput-object v0, p0, Lvu;->a:Luu;

    new-instance v0, LHS;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object p0, v0, LHS;->c:Ljava/lang/Object;

    new-instance v1, LQ71;

    invoke-direct {v1, v0}, LQ71;-><init>(Ljava/lang/Object;)V

    iput-object v1, v0, LHS;->a:Ljava/lang/Object;

    iput-object v0, p0, Lvu;->b:LHS;

    return-void
.end method

.method public static a(Lvu;JLJW;FI)Lfl1;
    .locals 2

    invoke-virtual {p0, p3}, Lvu;->j(LJW;)Lfl1;

    move-result-object p0

    const/high16 p3, 0x3f800000    # 1.0f

    cmpg-float p3, p4, p3

    if-nez p3, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, Lzz;->d(J)F

    move-result p3

    mul-float/2addr p3, p4

    invoke-static {p3, p1, p2}, Lzz;->b(FJ)J

    move-result-wide p1

    :goto_0
    move-object p3, p0

    check-cast p3, Laa;

    iget-object p4, p3, Laa;->b:Ljava/lang/Object;

    check-cast p4, Landroid/graphics/Paint;

    invoke-virtual {p4}, Landroid/graphics/Paint;->getColor()I

    move-result p4

    invoke-static {p4}, LyB2;->e(I)J

    move-result-wide v0

    invoke-static {v0, v1, p1, p2}, Lzz;->c(JJ)Z

    move-result p4

    if-nez p4, :cond_1

    invoke-virtual {p3, p1, p2}, Laa;->g(J)V

    :cond_1
    iget-object p1, p3, Laa;->c:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Shader;

    const/4 p2, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {p3, p2}, Laa;->j(Landroid/graphics/Shader;)V

    :cond_2
    iget-object p1, p3, Laa;->d:Ljava/lang/Object;

    check-cast p1, LDz;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    invoke-virtual {p3, p2}, Laa;->h(LDz;)V

    :cond_3
    iget p1, p3, Laa;->a:I

    if-ne p1, p5, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {p3, p5}, Laa;->f(I)V

    :goto_1
    iget-object p1, p3, Laa;->b:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Paint;

    invoke-virtual {p1}, Landroid/graphics/Paint;->isFilterBitmap()Z

    move-result p1

    const/4 p2, 0x1

    if-ne p1, p2, :cond_5

    return-object p0

    :cond_5
    invoke-virtual {p3, p2}, Laa;->i(I)V

    return-object p0
.end method


# virtual methods
.method public final H(LRq;FJLJW;)V
    .locals 8

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    const/4 v7, 0x1

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x0

    const/4 v6, 0x3

    move-object v1, p0

    move-object v2, p1

    move-object v3, p5

    invoke-virtual/range {v1 .. v7}, Lvu;->c(LRq;LJW;FLDz;II)Lfl1;

    move-result-object p1

    invoke-interface {v0, p3, p4, p1, p2}, Ltu;->i(JLfl1;F)V

    return-void
.end method

.method public final S(FIJJ)V
    .locals 7

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    sget-object v4, LG70;->a:LG70;

    const/high16 v5, 0x3f800000    # 1.0f

    move-object v1, p0

    move v6, p2

    move-wide v2, p3

    invoke-static/range {v1 .. v6}, Lvu;->a(Lvu;JLJW;FI)Lfl1;

    move-result-object p2

    invoke-interface {v0, p5, p6, p2, p1}, Ltu;->i(JLfl1;F)V

    return-void
.end method

.method public final U(LRq;FFJJLJW;)V
    .locals 12

    iget-object v1, p0, Lvu;->a:Luu;

    iget-object v7, v1, Luu;->c:Ltu;

    const/16 v1, 0x20

    shr-long v2, p4, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    const-wide v3, 0xffffffffL

    and-long v5, p4, v3

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v9

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    shr-long v10, p6, v1

    long-to-int v1, v10

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    add-float v10, v1, v2

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    and-long v2, p6, v3

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    add-float v11, v2, v1

    const/4 v6, 0x1

    const/high16 v3, 0x3f800000    # 1.0f

    const/4 v4, 0x0

    const/4 v5, 0x3

    move-object v0, p0

    move-object v1, p1

    move-object/from16 v2, p8

    invoke-virtual/range {v0 .. v6}, Lvu;->c(LRq;LJW;FLDz;II)Lfl1;

    move-result-object v1

    move v4, v9

    const/4 v9, 0x1

    move-object v2, v7

    move v3, v8

    move v5, v10

    move v6, v11

    move v7, p2

    move v8, p3

    move-object v10, v1

    invoke-interface/range {v2 .. v10}, Ltu;->d(FFFFFFZLfl1;)V

    return-void
.end method

.method public final Z(LXq0;JJJFLDz;I)V
    .locals 10

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v1, v0, Luu;->c:Ltu;

    const/4 v3, 0x0

    sget-object v4, LG70;->a:LG70;

    const/4 v7, 0x3

    move-object v2, p0

    move/from16 v5, p8

    move-object/from16 v6, p9

    move/from16 v8, p10

    invoke-virtual/range {v2 .. v8}, Lvu;->c(LRq;LJW;FLDz;II)Lfl1;

    move-result-object v9

    move-object v2, p1

    move-wide v3, p2

    move-wide v5, p4

    move-wide/from16 v7, p6

    invoke-interface/range {v1 .. v9}, Ltu;->c(LXq0;JJJLfl1;)V

    return-void
.end method

.method public final a0(Lkm1;LRq;FLJW;I)V
    .locals 8

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    const/4 v7, 0x1

    const/4 v5, 0x0

    move-object v1, p0

    move-object v2, p2

    move v4, p3

    move-object v3, p4

    move v6, p5

    invoke-virtual/range {v1 .. v7}, Lvu;->c(LRq;LJW;FLDz;II)Lfl1;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ltu;->m(Lkm1;Lfl1;)V

    return-void
.end method

.method public final c(LRq;LJW;FLDz;II)Lfl1;
    .locals 4

    invoke-virtual {p0, p2}, Lvu;->j(LJW;)Lfl1;

    move-result-object p2

    if-eqz p1, :cond_0

    invoke-interface {p0}, LIW;->b()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1, p2, p3}, LRq;->applyTo-Pq9zytI(JLfl1;F)V

    goto :goto_0

    :cond_0
    move-object p1, p2

    check-cast p1, Laa;

    iget-object v0, p1, Laa;->c:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Shader;

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Laa;->j(Landroid/graphics/Shader;)V

    :cond_1
    iget-object v0, p1, Laa;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getColor()I

    move-result v0

    invoke-static {v0}, LyB2;->e(I)J

    move-result-wide v0

    sget-wide v2, Lzz;->b:J

    invoke-static {v0, v1, v2, v3}, Lzz;->c(JJ)Z

    move-result v0

    if-nez v0, :cond_2

    invoke-virtual {p1, v2, v3}, Laa;->g(J)V

    :cond_2
    iget-object v0, p1, Laa;->b:Ljava/lang/Object;

    check-cast v0, Landroid/graphics/Paint;

    invoke-virtual {v0}, Landroid/graphics/Paint;->getAlpha()I

    move-result v0

    int-to-float v0, v0

    const/high16 v1, 0x437f0000    # 255.0f

    div-float/2addr v0, v1

    cmpg-float v0, v0, p3

    if-nez v0, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p1, p3}, Laa;->e(F)V

    :goto_0
    move-object p1, p2

    check-cast p1, Laa;

    iget-object p3, p1, Laa;->d:Ljava/lang/Object;

    check-cast p3, LDz;

    invoke-static {p3, p4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-nez p3, :cond_4

    invoke-virtual {p1, p4}, Laa;->h(LDz;)V

    :cond_4
    iget p3, p1, Laa;->a:I

    if-ne p3, p5, :cond_5

    goto :goto_1

    :cond_5
    invoke-virtual {p1, p5}, Laa;->f(I)V

    :goto_1
    iget-object p3, p1, Laa;->b:Ljava/lang/Object;

    check-cast p3, Landroid/graphics/Paint;

    invoke-virtual {p3}, Landroid/graphics/Paint;->isFilterBitmap()Z

    move-result p3

    if-ne p3, p6, :cond_6

    return-object p2

    :cond_6
    invoke-virtual {p1, p6}, Laa;->i(I)V

    return-object p2
.end method

.method public final d0()F
    .locals 1

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->a:LcR;

    invoke-interface {v0}, LcR;->d0()F

    move-result v0

    return v0
.end method

.method public final e0(JJJJ)V
    .locals 11

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    const/16 v1, 0x20

    shr-long v2, p3, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    const-wide v4, 0xffffffffL

    and-long v6, p3, v4

    long-to-int v6, v6

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    shr-long v8, p5, v1

    long-to-int v8, v8

    invoke-static {v8}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    add-float/2addr v8, v2

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    and-long v9, p5, v4

    long-to-int v6, v9

    invoke-static {v6}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v6

    add-float/2addr v6, v2

    shr-long v1, p7, v1

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    and-long v4, p7, v4

    long-to-int v2, v4

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    sget-object v4, LG70;->a:LG70;

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v9, 0x3

    move-object p3, p0

    move-wide p4, p1

    move-object/from16 p6, v4

    move/from16 p7, v5

    move/from16 p8, v9

    invoke-static/range {p3 .. p8}, Lvu;->a(Lvu;JLJW;FI)Lfl1;

    move-result-object p1

    move-object/from16 p8, p1

    move-object p1, v0

    move/from16 p6, v1

    move/from16 p7, v2

    move p2, v3

    move/from16 p5, v6

    move p3, v7

    move p4, v8

    invoke-interface/range {p1 .. p8}, Ltu;->l(FFFFFFLfl1;)V

    return-void
.end method

.method public final f(LXq0;LPo;)V
    .locals 8

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    const/4 v2, 0x0

    const/4 v7, 0x1

    sget-object v3, LG70;->a:LG70;

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v6, 0x3

    move-object v1, p0

    move-object v5, p2

    invoke-virtual/range {v1 .. v7}, Lvu;->c(LRq;LJW;FLDz;II)Lfl1;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ltu;->g(LXq0;Lfl1;)V

    return-void
.end method

.method public final getDensity()F
    .locals 1

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->a:LcR;

    invoke-interface {v0}, LcR;->getDensity()F

    move-result v0

    return v0
.end method

.method public final getLayoutDirection()LbJ0;
    .locals 1

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->b:LbJ0;

    return-object v0
.end method

.method public final h0()LHS;
    .locals 1

    iget-object v0, p0, Lvu;->b:LHS;

    return-object v0
.end method

.method public final j(LJW;)Lfl1;
    .locals 4

    sget-object v0, LG70;->a:LG70;

    invoke-static {p1, v0}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object p1, p0, Lvu;->c:Laa;

    if-nez p1, :cond_0

    invoke-static {}, LH02;->e()Laa;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Laa;->n(I)V

    iput-object p1, p0, Lvu;->c:Laa;

    :cond_0
    return-object p1

    :cond_1
    instance-of v0, p1, LF12;

    if-eqz v0, :cond_7

    iget-object v0, p0, Lvu;->d:Laa;

    if-nez v0, :cond_2

    invoke-static {}, LH02;->e()Laa;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Laa;->n(I)V

    iput-object v0, p0, Lvu;->d:Laa;

    :cond_2
    iget-object v1, v0, Laa;->b:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Paint;

    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result v2

    check-cast p1, LF12;

    iget v3, p1, LF12;->a:F

    cmpg-float v2, v2, v3

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v0, v3}, Laa;->m(F)V

    :goto_0
    invoke-virtual {v0}, Laa;->c()I

    move-result v2

    iget v3, p1, LF12;->c:I

    if-ne v2, v3, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {v0, v3}, Laa;->k(I)V

    :goto_1
    invoke-virtual {v1}, Landroid/graphics/Paint;->getStrokeMiter()F

    move-result v1

    iget v2, p1, LF12;->b:F

    cmpg-float v1, v1, v2

    if-nez v1, :cond_5

    goto :goto_2

    :cond_5
    iget-object v1, v0, Laa;->b:Ljava/lang/Object;

    check-cast v1, Landroid/graphics/Paint;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    :goto_2
    invoke-virtual {v0}, Laa;->d()I

    move-result v1

    iget p1, p1, LF12;->d:I

    if-ne v1, p1, :cond_6

    return-object v0

    :cond_6
    invoke-virtual {v0, p1}, Laa;->l(I)V

    return-object v0

    :cond_7
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public final p(JJJFI)V
    .locals 6

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    iget-object v1, p0, Lvu;->d:Laa;

    const/4 v2, 0x1

    if-nez v1, :cond_0

    invoke-static {}, LH02;->e()Laa;

    move-result-object v1

    invoke-virtual {v1, v2}, Laa;->n(I)V

    iput-object v1, p0, Lvu;->d:Laa;

    :cond_0
    iget-object v3, v1, Laa;->b:Ljava/lang/Object;

    check-cast v3, Landroid/graphics/Paint;

    invoke-virtual {v3}, Landroid/graphics/Paint;->getColor()I

    move-result v4

    invoke-static {v4}, LyB2;->e(I)J

    move-result-wide v4

    invoke-static {v4, v5, p1, p2}, Lzz;->c(JJ)Z

    move-result v4

    if-nez v4, :cond_1

    invoke-virtual {v1, p1, p2}, Laa;->g(J)V

    :cond_1
    iget-object p1, v1, Laa;->c:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Shader;

    const/4 p2, 0x0

    if-eqz p1, :cond_2

    invoke-virtual {v1, p2}, Laa;->j(Landroid/graphics/Shader;)V

    :cond_2
    iget-object p1, v1, Laa;->d:Ljava/lang/Object;

    check-cast p1, LDz;

    invoke-static {p1, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    invoke-virtual {v1, p2}, Laa;->h(LDz;)V

    :cond_3
    iget p1, v1, Laa;->a:I

    if-ne p1, p8, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {v1, p8}, Laa;->f(I)V

    :goto_0
    invoke-virtual {v3}, Landroid/graphics/Paint;->getStrokeWidth()F

    move-result p1

    cmpg-float p1, p1, p7

    if-nez p1, :cond_5

    goto :goto_1

    :cond_5
    invoke-virtual {v1, p7}, Laa;->m(F)V

    :goto_1
    invoke-virtual {v3}, Landroid/graphics/Paint;->getStrokeMiter()F

    move-result p1

    const/high16 p2, 0x40800000    # 4.0f

    cmpg-float p1, p1, p2

    if-nez p1, :cond_6

    goto :goto_2

    :cond_6
    iget-object p1, v1, Laa;->b:Ljava/lang/Object;

    check-cast p1, Landroid/graphics/Paint;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStrokeMiter(F)V

    :goto_2
    invoke-virtual {v1}, Laa;->c()I

    move-result p1

    const/4 p2, 0x0

    if-nez p1, :cond_7

    goto :goto_3

    :cond_7
    invoke-virtual {v1, p2}, Laa;->k(I)V

    :goto_3
    invoke-virtual {v1}, Laa;->d()I

    move-result p1

    if-nez p1, :cond_8

    goto :goto_4

    :cond_8
    invoke-virtual {v1, p2}, Laa;->l(I)V

    :goto_4
    invoke-virtual {v3}, Landroid/graphics/Paint;->isFilterBitmap()Z

    move-result p1

    if-ne p1, v2, :cond_9

    :goto_5
    move-wide p2, p3

    move-wide p4, p5

    move-object p1, v0

    move-object p6, v1

    goto :goto_6

    :cond_9
    invoke-virtual {v1, v2}, Laa;->i(I)V

    goto :goto_5

    :goto_6
    invoke-interface/range {p1 .. p6}, Ltu;->k(JJLfl1;)V

    return-void
.end method

.method public final p0(JJJFI)V
    .locals 10

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    const/16 v1, 0x20

    shr-long v2, p3, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    const-wide v4, 0xffffffffL

    and-long/2addr p3, v4

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p4

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    shr-long v6, p5, v1

    long-to-int v1, v6

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    add-float/2addr v1, v2

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    and-long/2addr v4, p5

    long-to-int v2, v4

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    add-float/2addr v2, p3

    sget-object v7, LG70;->a:LG70;

    move-object v4, p0

    move-wide v5, p1

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-static/range {v4 .. v9}, Lvu;->a(Lvu;JLJW;FI)Lfl1;

    move-result-object p1

    move-object/from16 p6, p1

    move p3, p4

    move-object p1, v0

    move p4, v1

    move p5, v2

    move p2, v3

    invoke-interface/range {p1 .. p6}, Ltu;->t(FFFFLfl1;)V

    return-void
.end method

.method public final r(Lkm1;JLJW;)V
    .locals 7

    iget-object v0, p0, Lvu;->a:Luu;

    iget-object v0, v0, Luu;->c:Ltu;

    const/high16 v5, 0x3f800000    # 1.0f

    const/4 v6, 0x3

    move-object v1, p0

    move-wide v2, p2

    move-object v4, p4

    invoke-static/range {v1 .. v6}, Lvu;->a(Lvu;JLJW;FI)Lfl1;

    move-result-object p2

    invoke-interface {v0, p1, p2}, Ltu;->m(Lkm1;Lfl1;)V

    return-void
.end method

.method public final s(JFFZJJLJW;)V
    .locals 11

    iget-object v1, p0, Lvu;->a:Luu;

    iget-object v6, v1, Luu;->c:Ltu;

    const/16 v1, 0x20

    shr-long v2, p6, v1

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v7

    const-wide v3, 0xffffffffL

    and-long v8, p6, v3

    long-to-int v5, v8

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    shr-long v9, p8, v1

    long-to-int v1, v9

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    add-float v9, v1, v2

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    and-long v2, p8, v3

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    add-float v10, v2, v1

    const/high16 v4, 0x3f800000    # 1.0f

    const/4 v5, 0x3

    move-object v0, p0

    move-wide v1, p1

    move-object/from16 v3, p10

    invoke-static/range {v0 .. v5}, Lvu;->a(Lvu;JLJW;FI)Lfl1;

    move-result-object v1

    move-object v2, v6

    move v3, v7

    move v4, v8

    move v5, v9

    move v6, v10

    move v7, p3

    move v8, p4

    move/from16 v9, p5

    move-object v10, v1

    invoke-interface/range {v2 .. v10}, Ltu;->d(FFFFFFZLfl1;)V

    return-void
.end method
