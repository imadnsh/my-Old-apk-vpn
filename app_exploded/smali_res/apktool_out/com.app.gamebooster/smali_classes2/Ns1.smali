.class public abstract LNs1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:LRH;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    const/16 v0, 0xa

    int-to-float v0, v0

    sput v0, LNs1;->a:F

    sget-object v1, Le11;->a:Le11;

    sget-object v2, Lh3;->m:Lh3;

    invoke-static {v1, v2}, LC90;->S(Lh11;LHe0;)Lh11;

    move-result-object v1

    sget-object v2, LLj1;->t:LLj1;

    const/4 v3, 0x1

    invoke-static {v1, v3, v2}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v1, v2, v0, v3}, LH02;->J(Lh11;FFI)Lh11;

    sget v0, LOs1;->a:F

    sget v1, LOs1;->b:F

    const/4 v3, 0x2

    int-to-float v3, v3

    mul-float/2addr v0, v3

    sub-float/2addr v1, v0

    sput v1, LNs1;->b:F

    new-instance v0, LRH;

    const v1, 0x3e4ccccd    # 0.2f

    const v3, 0x3f4ccccd    # 0.8f

    const/high16 v4, 0x3f800000    # 1.0f

    invoke-direct {v0, v1, v2, v3, v4}, LRH;-><init>(FFFF)V

    new-instance v0, LRH;

    const v3, 0x3ecccccd    # 0.4f

    invoke-direct {v0, v3, v2, v4, v4}, LRH;-><init>(FFFF)V

    new-instance v0, LRH;

    const v5, 0x3f266666    # 0.65f

    invoke-direct {v0, v2, v2, v5, v4}, LRH;-><init>(FFFF)V

    new-instance v0, LRH;

    const v5, 0x3dcccccd    # 0.1f

    const v6, 0x3ee66666    # 0.45f

    invoke-direct {v0, v5, v2, v6, v4}, LRH;-><init>(FFFF)V

    new-instance v0, LRH;

    invoke-direct {v0, v3, v2, v1, v4}, LRH;-><init>(FFFF)V

    sput-object v0, LNs1;->c:LRH;

    return-void
.end method

.method public static final a(Lh11;JFJILXB;I)V
    .locals 26

    move-wide/from16 v9, p1

    const/high16 v0, 0x43910000    # 290.0f

    invoke-static {v0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    move-object/from16 v3, p7

    check-cast v3, LfC;

    const v4, -0x6e80f9f

    invoke-virtual {v3, v4}, LfC;->a0(I)LfC;

    invoke-virtual {v3, v9, v10}, LfC;->e(J)Z

    move-result v4

    if-eqz v4, :cond_0

    const/16 v4, 0x20

    goto :goto_0

    :cond_0
    const/16 v4, 0x10

    :goto_0
    or-int v4, p8, v4

    or-int/lit16 v4, v4, 0x6580

    and-int/lit16 v6, v4, 0x2493

    const/16 v7, 0x2492

    if-ne v6, v7, :cond_2

    invoke-virtual {v3}, LfC;->A()Z

    move-result v6

    if-nez v6, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, LfC;->R()V

    move-object/from16 v13, p0

    move/from16 v4, p3

    move-wide/from16 v5, p4

    move/from16 v7, p6

    move-object v11, v3

    goto/16 :goto_7

    :cond_2
    :goto_1
    invoke-virtual {v3}, LfC;->T()V

    and-int/lit8 v6, p8, 0x1

    if-eqz v6, :cond_4

    invoke-virtual {v3}, LfC;->y()Z

    move-result v6

    if-eqz v6, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v3}, LfC;->R()V

    and-int/lit16 v4, v4, -0x1c01

    move/from16 v8, p3

    move-wide/from16 v6, p4

    move/from16 v14, p6

    goto :goto_3

    :cond_4
    :goto_2
    sget v6, LKs1;->a:F

    sget-wide v7, Lzz;->f:J

    and-int/lit16 v4, v4, -0x1c01

    sget v11, LKs1;->b:I

    move-wide/from16 v24, v7

    move v8, v6

    move-wide/from16 v6, v24

    move v14, v11

    :goto_3
    invoke-virtual {v3}, LfC;->q()V

    sget-object v11, LTC;->h:LD02;

    invoke-virtual {v3, v11}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LcR;

    new-instance v12, LF12;

    invoke-interface {v11, v8}, LcR;->f0(F)F

    move-result v11

    const/4 v15, 0x0

    const/16 v16, 0x1a

    const/4 v13, 0x0

    move-object/from16 v24, v12

    move v12, v11

    move-object/from16 v11, v24

    invoke-direct/range {v11 .. v16}, LF12;-><init>(FFIII)V

    move/from16 v19, v14

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    sget-object v13, LWB;->a:LZ81;

    if-ne v12, v13, :cond_5

    new-instance v12, Lgv0;

    invoke-direct {v12}, Lgv0;-><init>()V

    invoke-virtual {v3, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_5
    check-cast v12, Lgv0;

    const/4 v14, 0x0

    invoke-virtual {v12, v3, v14}, Lgv0;->a(LXB;I)V

    move-object v15, v11

    move-object v11, v12

    invoke-static {v14}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    const/16 v16, 0x5

    invoke-static/range {v16 .. v16}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v16

    sget-object v17, Lsh0;->c:Lnf2;

    sget-object v5, LPY;->b:LHT;

    const/16 v0, 0x1a04

    move-object/from16 v18, v3

    const/4 v3, 0x2

    invoke-static {v0, v14, v5, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v0

    invoke-static {v0}, LK8;->Q(LaY;)Lcv0;

    move-result-object v0

    move/from16 v20, v14

    move-object/from16 v14, v17

    const v17, 0x81b8

    move-object/from16 v21, v13

    move-object/from16 v13, v16

    move-object/from16 v16, v18

    const/16 v18, 0x10

    move-object/from16 v22, v15

    move-object/from16 v23, v21

    move-object v15, v0

    move/from16 v0, v20

    invoke-static/range {v11 .. v18}, LGz0;->x(Lgv0;Ljava/lang/Number;Ljava/lang/Number;Lnf2;Lcv0;LXB;II)Ldv0;

    move-result-object v12

    move-object v13, v11

    move-object/from16 v11, v16

    const/16 v14, 0x534

    invoke-static {v14, v0, v5, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v3

    invoke-static {v3}, LK8;->Q(LaY;)Lcv0;

    move-result-object v3

    const/high16 v5, 0x438f0000    # 286.0f

    invoke-static {v13, v5, v3, v11}, LGz0;->w(Lgv0;FLcv0;LXB;)Ldv0;

    move-result-object v3

    new-instance v5, LWG0;

    new-instance v15, Ldm;

    const/16 v0, 0x9

    invoke-direct {v15, v0}, Ldm;-><init>(I)V

    iput v14, v15, Ldm;->b:I

    const/4 v0, 0x0

    invoke-virtual {v15, v2, v0}, Ldm;->q(Ljava/lang/Float;I)LVG0;

    move-result-object v14

    sget-object v0, LNs1;->c:LRH;

    iput-object v0, v14, LVG0;->b:LNY;

    const/16 v14, 0x29a

    invoke-virtual {v15, v1, v14}, Ldm;->q(Ljava/lang/Float;I)LVG0;

    invoke-direct {v5, v15}, LWG0;-><init>(Ldm;)V

    invoke-static {v5}, LK8;->Q(LaY;)Lcv0;

    move-result-object v5

    const/high16 v15, 0x43910000    # 290.0f

    invoke-static {v13, v15, v5, v11}, LGz0;->w(Lgv0;FLcv0;LXB;)Ldv0;

    move-result-object v5

    new-instance v15, LWG0;

    new-instance v14, Ldm;

    move/from16 p5, v4

    const/16 v4, 0x9

    invoke-direct {v14, v4}, Ldm;-><init>(I)V

    const/16 v4, 0x534

    iput v4, v14, Ldm;->b:I

    const/16 v4, 0x29a

    invoke-virtual {v14, v2, v4}, Ldm;->q(Ljava/lang/Float;I)LVG0;

    move-result-object v2

    iput-object v0, v2, LVG0;->b:LNY;

    iget v0, v14, Ldm;->b:I

    invoke-virtual {v14, v1, v0}, Ldm;->q(Ljava/lang/Float;I)LVG0;

    invoke-direct {v15, v14}, LWG0;-><init>(Ldm;)V

    invoke-static {v15}, LK8;->Q(LaY;)Lcv0;

    move-result-object v0

    const/high16 v15, 0x43910000    # 290.0f

    invoke-static {v13, v15, v0, v11}, LGz0;->w(Lgv0;FLcv0;LXB;)Ldv0;

    move-result-object v0

    new-instance v1, LSB0;

    const/16 v2, 0x16

    invoke-direct {v1, v2}, LSB0;-><init>(I)V

    const/4 v14, 0x1

    move-object/from16 v13, p0

    invoke-static {v13, v14, v1}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    sget v2, LNs1;->b:F

    invoke-static {v1, v2}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v15

    invoke-virtual {v11, v6, v7}, LfC;->e(J)Z

    move-result v1

    move-object/from16 v2, v22

    invoke-virtual {v11, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    invoke-virtual {v11, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    invoke-virtual {v11, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    invoke-virtual {v11, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    invoke-virtual {v11, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    or-int/2addr v1, v4

    and-int/lit8 v4, p5, 0x70

    xor-int/lit8 v4, v4, 0x30

    const/16 v14, 0x20

    if-le v4, v14, :cond_6

    invoke-virtual {v11, v9, v10}, LfC;->e(J)Z

    move-result v4

    if-nez v4, :cond_7

    :cond_6
    and-int/lit8 v4, p5, 0x30

    if-ne v4, v14, :cond_8

    :cond_7
    const/4 v14, 0x1

    goto :goto_4

    :cond_8
    const/4 v14, 0x0

    :goto_4
    or-int/2addr v1, v14

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_9

    move-object/from16 v1, v23

    if-ne v4, v1, :cond_a

    :cond_9
    move-object/from16 v22, v2

    move-wide v1, v6

    move-object v6, v0

    goto :goto_5

    :cond_a
    move-wide v1, v6

    const/4 v12, 0x0

    goto :goto_6

    :goto_5
    new-instance v0, LLs1;

    move-object v7, v3

    move-object v4, v12

    move-object/from16 v3, v22

    const/4 v12, 0x0

    invoke-direct/range {v0 .. v10}, LLs1;-><init>(JLF12;Ldv0;Ldv0;Ldv0;Ldv0;FJ)V

    invoke-virtual {v11, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v4, v0

    :goto_6
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-static {v4, v15, v11, v12}, LYI;->a(Lkotlin/jvm/functions/Function1;Lh11;LXB;I)V

    move-wide v5, v1

    move v4, v8

    move/from16 v7, v19

    :goto_7
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v9

    if-eqz v9, :cond_b

    new-instance v0, LMs1;

    move-wide/from16 v2, p1

    move/from16 v8, p8

    move-object v1, v13

    invoke-direct/range {v0 .. v8}, LMs1;-><init>(Lh11;JFJII)V

    iput-object v0, v9, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_b
    return-void
.end method

.method public static final b(LIW;FFJLF12;)V
    .locals 11

    move-object/from16 v10, p5

    iget v0, v10, LF12;->a:F

    const/4 v1, 0x2

    int-to-float v1, v1

    div-float/2addr v0, v1

    invoke-interface {p0}, LIW;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, LoV1;->d(J)F

    move-result v2

    mul-float/2addr v1, v0

    sub-float/2addr v2, v1

    invoke-static {v0, v0}, Lrh0;->d(FF)J

    move-result-wide v6

    invoke-static {v2, v2}, LyB2;->i(FF)J

    move-result-wide v8

    const/4 v5, 0x0

    move-object v0, p0

    move v3, p1

    move v4, p2

    move-wide v1, p3

    invoke-interface/range {v0 .. v10}, LIW;->s(JFFZJJLJW;)V

    return-void
.end method
