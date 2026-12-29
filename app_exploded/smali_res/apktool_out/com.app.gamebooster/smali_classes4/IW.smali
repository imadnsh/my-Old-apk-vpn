.class public interface abstract LIW;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LcR;


# direct methods
.method public static B(LwJ0;LRq;JJJLJW;I)V
    .locals 10

    and-int/lit8 v0, p9, 0x2

    if-eqz v0, :cond_0

    const-wide/16 p2, 0x0

    :cond_0
    move-wide v2, p2

    and-int/lit8 p2, p9, 0x4

    if-eqz p2, :cond_1

    iget-object p2, p0, LwJ0;->a:Lvu;

    invoke-interface {p2}, LIW;->b()J

    move-result-wide p2

    invoke-static {p2, p3, v2, v3}, LIW;->b0(JJ)J

    move-result-wide p2

    move-wide v4, p2

    goto :goto_0

    :cond_1
    move-wide v4, p4

    :goto_0
    and-int/lit8 p2, p9, 0x20

    if-eqz p2, :cond_2

    sget-object p2, LG70;->a:LG70;

    move-object v9, p2

    goto :goto_1

    :cond_2
    move-object/from16 v9, p8

    :goto_1
    const/high16 v8, 0x3f800000    # 1.0f

    move-object v0, p0

    move-object v1, p1

    move-wide/from16 v6, p6

    invoke-virtual/range {v0 .. v9}, LwJ0;->j(LRq;JJJFLJW;)V

    return-void
.end method

.method public static b0(JJ)J
    .locals 6

    const/16 v0, 0x20

    shr-long v1, p0, v0

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    shr-long v2, p2, v0

    long-to-int v2, v2

    invoke-static {v2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v2

    sub-float/2addr v1, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    long-to-int p0, p0

    invoke-static {p0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p0

    and-long p1, p2, v2

    long-to-int p1, p1

    invoke-static {p1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p1

    sub-float/2addr p0, p1

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long p1, p1

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v4, p0

    shl-long p0, p1, v0

    and-long p2, v4, v2

    or-long/2addr p0, p2

    return-wide p0
.end method

.method public static synthetic c0(LIW;Lkm1;LRq;FLJW;I)V
    .locals 6

    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_0

    const/high16 p3, 0x3f800000    # 1.0f

    :cond_0
    move v3, p3

    and-int/lit8 p3, p5, 0x8

    if-eqz p3, :cond_1

    sget-object p4, LG70;->a:LG70;

    :cond_1
    move-object v4, p4

    and-int/lit8 p3, p5, 0x20

    if-eqz p3, :cond_2

    const/4 p3, 0x3

    :goto_0
    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v5, p3

    goto :goto_1

    :cond_2
    const/4 p3, 0x0

    goto :goto_0

    :goto_1
    invoke-interface/range {v0 .. v5}, LIW;->a0(Lkm1;LRq;FLJW;I)V

    return-void
.end method

.method public static d(LIW;LXq0;JJFLDz;II)V
    .locals 13

    move/from16 v0, p9

    and-int/lit8 v1, v0, 0x10

    if-eqz v1, :cond_0

    move-wide v8, p2

    goto :goto_0

    :cond_0
    move-wide/from16 v8, p4

    :goto_0
    and-int/lit8 v1, v0, 0x20

    if-eqz v1, :cond_1

    const/high16 v1, 0x3f800000    # 1.0f

    move v10, v1

    goto :goto_1

    :cond_1
    move/from16 v10, p6

    :goto_1
    and-int/lit16 v0, v0, 0x200

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    move v12, v0

    goto :goto_2

    :cond_2
    move/from16 v12, p8

    :goto_2
    const-wide/16 v4, 0x0

    move-object v2, p0

    move-object v3, p1

    move-wide v6, p2

    move-object/from16 v11, p7

    invoke-interface/range {v2 .. v12}, LIW;->Z(LXq0;JJJFLDz;I)V

    return-void
.end method

.method public static synthetic g(LIW;JFJII)V
    .locals 7

    and-int/lit8 v0, p7, 0x2

    if-eqz v0, :cond_0

    invoke-interface {p0}, LIW;->b()J

    move-result-wide v0

    invoke-static {v0, v1}, LoV1;->c(J)F

    move-result p3

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p3, v0

    :cond_0
    move v1, p3

    and-int/lit8 p3, p7, 0x4

    if-eqz p3, :cond_1

    invoke-interface {p0}, LIW;->k0()J

    move-result-wide p4

    :cond_1
    move-wide v5, p4

    and-int/lit8 p3, p7, 0x40

    if-eqz p3, :cond_2

    const/4 p6, 0x3

    :cond_2
    move-object v0, p0

    move-wide v3, p1

    move v2, p6

    invoke-interface/range {v0 .. v6}, LIW;->S(FIJJ)V

    return-void
.end method

.method public static synthetic l(LIW;JJI)V
    .locals 10

    and-int/lit8 v0, p5, 0x4

    const-wide/16 v4, 0x0

    if-eqz v0, :cond_0

    invoke-interface {p0}, LIW;->b()J

    move-result-wide p3

    invoke-static {p3, p4, v4, v5}, LIW;->b0(JJ)J

    move-result-wide p3

    :cond_0
    move-wide v6, p3

    and-int/lit8 p3, p5, 0x40

    if-eqz p3, :cond_1

    const/4 p3, 0x3

    :goto_0
    move v9, p3

    goto :goto_1

    :cond_1
    const/4 p3, 0x0

    goto :goto_0

    :goto_1
    const/high16 v8, 0x3f800000    # 1.0f

    move-object v1, p0

    move-wide v2, p1

    invoke-interface/range {v1 .. v9}, LIW;->p0(JJJFI)V

    return-void
.end method

.method public static o0(LKE;LRq;JJFLJW;I)V
    .locals 8

    and-int/lit8 v0, p8, 0x2

    if-eqz v0, :cond_0

    const-wide/16 p2, 0x0

    :cond_0
    move-wide v2, p2

    and-int/lit8 p2, p8, 0x4

    if-eqz p2, :cond_1

    move-object p2, p0

    check-cast p2, LwJ0;

    iget-object p2, p2, LwJ0;->a:Lvu;

    invoke-interface {p2}, LIW;->b()J

    move-result-wide p2

    invoke-static {p2, p3, v2, v3}, LIW;->b0(JJ)J

    move-result-wide p4

    :cond_1
    move-wide v4, p4

    and-int/lit8 p2, p8, 0x8

    if-eqz p2, :cond_2

    const/high16 p2, 0x3f800000    # 1.0f

    move v6, p2

    goto :goto_0

    :cond_2
    move v6, p6

    :goto_0
    and-int/lit8 p2, p8, 0x10

    if-eqz p2, :cond_3

    sget-object p2, LG70;->a:LG70;

    move-object v7, p2

    goto :goto_1

    :cond_3
    move-object v7, p7

    :goto_1
    move-object v0, p0

    check-cast v0, LwJ0;

    move-object v1, p1

    invoke-virtual/range {v0 .. v7}, LwJ0;->f(LRq;JJFLJW;)V

    return-void
.end method


# virtual methods
.method public abstract H(LRq;FJLJW;)V
.end method

.method public abstract S(FIJJ)V
.end method

.method public abstract U(LRq;FFJJLJW;)V
.end method

.method public abstract Z(LXq0;JJJFLDz;I)V
.end method

.method public abstract a0(Lkm1;LRq;FLJW;I)V
.end method

.method public b()J
    .locals 2

    invoke-interface {p0}, LIW;->h0()LHS;

    move-result-object v0

    invoke-virtual {v0}, LHS;->G()J

    move-result-wide v0

    return-wide v0
.end method

.method public abstract e0(JJJJ)V
.end method

.method public abstract getLayoutDirection()LbJ0;
.end method

.method public abstract h0()LHS;
.end method

.method public k0()J
    .locals 2

    invoke-interface {p0}, LIW;->h0()LHS;

    move-result-object v0

    invoke-virtual {v0}, LHS;->G()J

    move-result-wide v0

    invoke-static {v0, v1}, LyB2;->u(J)J

    move-result-wide v0

    return-wide v0
.end method

.method public abstract p(JJJFI)V
.end method

.method public abstract p0(JJJFI)V
.end method

.method public abstract r(Lkm1;JLJW;)V
.end method

.method public abstract s(JFFZJJLJW;)V
.end method
