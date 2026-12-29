.class public abstract Luq0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lh11;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, Le11;->a:Le11;

    sget v1, Lsq0;->a:F

    invoke-static {v0, v1}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    sput-object v0, Luq0;->a:Lh11;

    return-void
.end method

.method public static final a(LTr0;Ljava/lang/String;Lh11;JLXB;II)V
    .locals 7

    move-object v5, p5

    check-cast v5, LfC;

    const p5, -0x79033cc

    invoke-virtual {v5, p5}, LfC;->a0(I)LfC;

    invoke-virtual {v5, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result p5

    if-eqz p5, :cond_0

    const/4 p5, 0x4

    goto :goto_0

    :cond_0
    const/4 p5, 0x2

    :goto_0
    or-int/2addr p5, p6

    invoke-virtual {v5, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x20

    goto :goto_1

    :cond_1
    const/16 v0, 0x10

    :goto_1
    or-int/2addr p5, v0

    and-int/lit8 v0, p7, 0x4

    if-eqz v0, :cond_2

    or-int/lit16 p5, p5, 0x180

    goto :goto_3

    :cond_2
    invoke-virtual {v5, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x100

    goto :goto_2

    :cond_3
    const/16 v1, 0x80

    :goto_2
    or-int/2addr p5, v1

    :goto_3
    or-int/lit16 p5, p5, 0x400

    and-int/lit16 v1, p5, 0x493

    const/16 v2, 0x492

    if-ne v1, v2, :cond_5

    invoke-virtual {v5}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_4

    :cond_4
    invoke-virtual {v5}, LfC;->R()V

    move-wide p4, p3

    move-object p3, p2

    move-object p2, p1

    goto :goto_8

    :cond_5
    :goto_4
    invoke-virtual {v5}, LfC;->T()V

    and-int/lit8 v1, p6, 0x1

    if-eqz v1, :cond_7

    invoke-virtual {v5}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_6

    goto :goto_6

    :cond_6
    invoke-virtual {v5}, LfC;->R()V

    :goto_5
    and-int/lit16 p5, p5, -0x1c01

    move-object v2, p2

    move-wide v3, p3

    goto :goto_7

    :cond_7
    :goto_6
    if-eqz v0, :cond_8

    sget-object p2, Le11;->a:Le11;

    :cond_8
    sget-object p3, LIE;->a:LYC;

    invoke-virtual {v5, p3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Lzz;

    iget-wide p3, p3, Lzz;->a:J

    goto :goto_5

    :goto_7
    invoke-virtual {v5}, LfC;->q()V

    invoke-static {p0, v5}, LFB1;->y0(LTr0;LXB;)Landroidx/compose/ui/graphics/vector/VectorPainter;

    move-result-object v0

    and-int/lit8 p2, p5, 0x70

    const/16 p3, 0x8

    or-int/2addr p2, p3

    and-int/lit16 p3, p5, 0x380

    or-int v6, p2, p3

    move-object v1, p1

    invoke-static/range {v0 .. v6}, Luq0;->b(Lhl1;Ljava/lang/String;Lh11;JLXB;I)V

    move-object p2, v1

    move-object p3, v2

    move-wide p4, v3

    :goto_8
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object v0

    if-eqz v0, :cond_9

    move-object p1, p0

    new-instance p0, Ltq0;

    invoke-direct/range {p0 .. p7}, Ltq0;-><init>(LTr0;Ljava/lang/String;Lh11;JII)V

    iput-object p0, v0, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_9
    return-void
.end method

.method public static final b(Lhl1;Ljava/lang/String;Lh11;JLXB;I)V
    .locals 16

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-wide/from16 v4, p3

    move/from16 v6, p6

    move-object/from16 v0, p5

    check-cast v0, LfC;

    const v1, -0x7faffaf9

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v6, 0x6

    if-nez v1, :cond_1

    move-object/from16 v1, p0

    invoke-virtual {v0, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_0

    const/4 v7, 0x4

    goto :goto_0

    :cond_0
    const/4 v7, 0x2

    :goto_0
    or-int/2addr v7, v6

    goto :goto_1

    :cond_1
    move-object/from16 v1, p0

    move v7, v6

    :goto_1
    and-int/lit8 v8, v6, 0x30

    const/16 v9, 0x20

    if-nez v8, :cond_3

    invoke-virtual {v0, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    move v8, v9

    goto :goto_2

    :cond_2
    const/16 v8, 0x10

    :goto_2
    or-int/2addr v7, v8

    :cond_3
    and-int/lit16 v8, v6, 0x180

    if-nez v8, :cond_5

    invoke-virtual {v0, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x100

    goto :goto_3

    :cond_4
    const/16 v8, 0x80

    :goto_3
    or-int/2addr v7, v8

    :cond_5
    and-int/lit16 v8, v6, 0xc00

    const/16 v10, 0x800

    if-nez v8, :cond_7

    invoke-virtual {v0, v4, v5}, LfC;->e(J)Z

    move-result v8

    if-eqz v8, :cond_6

    move v8, v10

    goto :goto_4

    :cond_6
    const/16 v8, 0x400

    :goto_4
    or-int/2addr v7, v8

    :cond_7
    and-int/lit16 v8, v7, 0x493

    const/16 v11, 0x492

    if-ne v8, v11, :cond_9

    invoke-virtual {v0}, LfC;->A()Z

    move-result v8

    if-nez v8, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {v0}, LfC;->R()V

    goto/16 :goto_c

    :cond_9
    :goto_5
    invoke-virtual {v0}, LfC;->T()V

    and-int/lit8 v8, v6, 0x1

    if-eqz v8, :cond_b

    invoke-virtual {v0}, LfC;->y()Z

    move-result v8

    if-eqz v8, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {v0}, LfC;->R()V

    :cond_b
    :goto_6
    invoke-virtual {v0}, LfC;->q()V

    and-int/lit16 v8, v7, 0x1c00

    xor-int/lit16 v8, v8, 0xc00

    const/4 v11, 0x1

    if-le v8, v10, :cond_c

    invoke-virtual {v0, v4, v5}, LfC;->e(J)Z

    move-result v8

    if-nez v8, :cond_d

    :cond_c
    and-int/lit16 v8, v7, 0xc00

    if-ne v8, v10, :cond_e

    :cond_d
    move v8, v11

    goto :goto_7

    :cond_e
    const/4 v8, 0x0

    :goto_7
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    sget-object v12, LWB;->a:LZ81;

    if-nez v8, :cond_f

    if-ne v10, v12, :cond_11

    :cond_f
    sget-wide v14, Lzz;->g:J

    invoke-static {v4, v5, v14, v15}, Lzz;->c(JJ)Z

    move-result v8

    if-eqz v8, :cond_10

    const/4 v8, 0x0

    :goto_8
    move-object v10, v8

    goto :goto_9

    :cond_10
    new-instance v8, LPo;

    const/4 v10, 0x5

    invoke-direct {v8, v4, v5, v10}, LPo;-><init>(JI)V

    goto :goto_8

    :goto_9
    invoke-virtual {v0, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v10, LDz;

    const v8, -0x7fd87200

    invoke-virtual {v0, v8}, LfC;->Y(I)V

    sget-object v8, Le11;->a:Le11;

    if-eqz v2, :cond_15

    and-int/lit8 v7, v7, 0x70

    if-ne v7, v9, :cond_12

    goto :goto_a

    :cond_12
    const/4 v11, 0x0

    :goto_a
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v11, :cond_13

    if-ne v7, v12, :cond_14

    :cond_13
    new-instance v7, La7;

    const/4 v9, 0x6

    invoke-direct {v7, v2, v9}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v0, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    check-cast v7, Lkotlin/jvm/functions/Function1;

    const/4 v9, 0x0

    invoke-static {v8, v9, v7}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v7

    move-object v14, v7

    goto :goto_b

    :cond_15
    const/4 v9, 0x0

    move-object v14, v8

    :goto_b
    invoke-virtual {v0, v9}, LfC;->p(Z)V

    invoke-virtual {v1}, Lhl1;->d()J

    move-result-wide v11

    const-wide v1, 0x7fc000007fc00000L    # 2.247117487993712E307

    invoke-static {v11, v12, v1, v2}, LoV1;->a(JJ)Z

    move-result v1

    if-nez v1, :cond_16

    invoke-virtual/range {p0 .. p0}, Lhl1;->d()J

    move-result-wide v1

    invoke-static {v1, v2}, LoV1;->d(J)F

    move-result v7

    invoke-static {v7}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v7

    if-eqz v7, :cond_17

    invoke-static {v1, v2}, LoV1;->b(J)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->isInfinite(F)Z

    move-result v1

    if-eqz v1, :cond_17

    :cond_16
    sget-object v8, Luq0;->a:Lh11;

    :cond_17
    invoke-interface {v3, v8}, Lh11;->then(Lh11;)Lh11;

    move-result-object v7

    const/4 v11, 0x0

    const/16 v13, 0x16

    const/4 v9, 0x0

    move-object v12, v10

    sget-object v10, LaF;->b:LwN;

    move-object/from16 v8, p0

    invoke-static/range {v7 .. v13}, Landroidx/compose/ui/draw/a;->a(Lh11;Lhl1;Lp7;LcF;FLDz;I)Lh11;

    move-result-object v1

    invoke-interface {v1, v14}, Lh11;->then(Lh11;)Lh11;

    move-result-object v1

    const/4 v9, 0x0

    invoke-static {v1, v0, v9}, Lbq;->a(Lh11;LXB;I)V

    :goto_c
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_18

    new-instance v0, Ltq0;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v6}, Ltq0;-><init>(Lhl1;Ljava/lang/String;Lh11;JI)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_18
    return-void
.end method
