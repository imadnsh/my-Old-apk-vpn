.class public abstract LG32;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Llm1;->p:Llm1;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, LG32;->a:LYC;

    return-void
.end method

.method public static final a(Lh11;LAS1;JFLwB;LXB;I)V
    .locals 10

    move-object/from16 v0, p6

    invoke-static {p2, p3, v0}, LMz;->a(JLXB;)J

    move-result-wide v1

    const/4 v5, 0x0

    int-to-float v6, v5

    move-object v8, v0

    check-cast v8, LfC;

    sget-object v0, LG32;->a:LYC;

    invoke-virtual {v8, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LGV;

    iget v5, v5, LGV;->a:F

    add-float/2addr v5, p4

    sget-object v7, LIE;->a:LYC;

    new-instance v9, Lzz;

    invoke-direct {v9, v1, v2}, Lzz;-><init>(J)V

    invoke-virtual {v7, v9}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    new-instance v2, LGV;

    invoke-direct {v2, v5}, LGV;-><init>(F)V

    invoke-virtual {v0, v2}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v0

    filled-new-array {v1, v0}, [Lfv1;

    move-result-object v9

    new-instance v0, LD32;

    move-object v1, p0

    move-object v2, p1

    move-wide v3, p2

    move-object v7, p5

    invoke-direct/range {v0 .. v7}, LD32;-><init>(Lh11;LAS1;JFFLwB;)V

    const v1, -0x43a11cd

    invoke-static {v1, v0, v8}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v0

    const/16 v1, 0x38

    invoke-static {v9, v0, v8, v1}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method

.method public static final b(ZLte0;Lh11;ZLAS1;JJLFp;LwB;LXB;II)V
    .locals 15

    move-object/from16 v0, p11

    move/from16 v1, p13

    and-int/lit8 v2, v1, 0x8

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    move v11, v2

    goto :goto_0

    :cond_0
    move/from16 v11, p3

    :goto_0
    and-int/lit8 v2, v1, 0x40

    move-wide/from16 v6, p5

    if-eqz v2, :cond_1

    invoke-static {v6, v7, v0}, LMz;->a(JLXB;)J

    move-result-wide v2

    goto :goto_1

    :cond_1
    move-wide/from16 v2, p7

    :goto_1
    const/4 v4, 0x0

    int-to-float v5, v4

    int-to-float v13, v4

    and-int/lit16 v1, v1, 0x200

    if-eqz v1, :cond_2

    const/4 v1, 0x0

    move-object v9, v1

    goto :goto_2

    :cond_2
    move-object/from16 v9, p9

    :goto_2
    check-cast v0, LfC;

    sget-object v1, LG32;->a:LYC;

    invoke-virtual {v0, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LGV;

    iget v4, v4, LGV;->a:F

    add-float v8, v4, v5

    sget-object v4, LIE;->a:LYC;

    new-instance v5, Lzz;

    invoke-direct {v5, v2, v3}, Lzz;-><init>(J)V

    invoke-virtual {v4, v5}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v2

    new-instance v3, LGV;

    invoke-direct {v3, v8}, LGV;-><init>(F)V

    invoke-virtual {v1, v3}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    filled-new-array {v2, v1}, [Lfv1;

    move-result-object v1

    new-instance v3, LF32;

    move v10, p0

    move-object/from16 v12, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p4

    move-object/from16 v14, p10

    invoke-direct/range {v3 .. v14}, LF32;-><init>(Lh11;LAS1;JFLFp;ZZLte0;FLwB;)V

    const p0, -0x45699780

    invoke-static {p0, v3, v0}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object p0

    const/16 v2, 0x38

    invoke-static {v1, p0, v0, v2}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    return-void
.end method

.method public static final c(Lh11;LAS1;JLFp;F)Lh11;
    .locals 10

    const/4 v0, 0x0

    cmpl-float v0, p5, v0

    move v1, v0

    sget-object v0, Le11;->a:Le11;

    if-lez v1, :cond_0

    const-wide/16 v6, 0x0

    const v9, 0x1e7df

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x0

    move-object v8, p1

    move v4, p5

    invoke-static/range {v0 .. v9}, LCg2;->X(Lh11;FFFFFJLAS1;I)Lh11;

    move-result-object v1

    goto :goto_0

    :cond_0
    move-object v1, v0

    :goto_0
    invoke-interface {p0, v1}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    if-eqz p4, :cond_1

    iget v2, p4, LFp;->a:F

    iget-object v3, p4, LFp;->b:LAX1;

    invoke-static {v0, v2, v3, p1}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v0

    :cond_1
    invoke-interface {v1, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    invoke-static {v0, p2, p3, p1}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v0

    invoke-static {v0, p1}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v0

    return-object v0
.end method

.method public static final d(JFLXB;)J
    .locals 4

    sget-object v0, LMz;->a:LD02;

    check-cast p3, LfC;

    invoke-virtual {p3, v0}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LKz;

    sget-object v1, LMz;->b:LD02;

    invoke-virtual {p3, v1}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/Boolean;

    invoke-virtual {p3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p3

    iget-wide v1, v0, LKz;->p:J

    invoke-static {p0, p1, v1, v2}, Lzz;->c(JJ)Z

    move-result v3

    if-eqz v3, :cond_1

    if-eqz p3, :cond_1

    const/4 p0, 0x0

    int-to-float p0, p0

    invoke-static {p2, p0}, LGV;->b(FF)Z

    move-result p0

    if-eqz p0, :cond_0

    return-wide v1

    :cond_0
    const/4 p0, 0x1

    int-to-float p0, p0

    add-float/2addr p2, p0

    float-to-double p0, p2

    invoke-static {p0, p1}, Ljava/lang/Math;->log(D)D

    move-result-wide p0

    double-to-float p0, p0

    const/high16 p1, 0x40900000    # 4.5f

    mul-float/2addr p0, p1

    const/high16 p1, 0x40000000    # 2.0f

    add-float/2addr p0, p1

    const/high16 p1, 0x42c80000    # 100.0f

    div-float/2addr p0, p1

    iget-wide p1, v0, LKz;->t:J

    invoke-static {p0, p1, p2}, Lzz;->b(FJ)J

    move-result-wide p0

    invoke-static {p0, p1, v1, v2}, LyB2;->m(JJ)J

    move-result-wide p0

    :cond_1
    return-wide p0
.end method
