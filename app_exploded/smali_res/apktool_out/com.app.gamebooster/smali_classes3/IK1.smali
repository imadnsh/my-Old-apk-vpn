.class public abstract LIK1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LI00;
.implements LlC;


# static fields
.field public static final a:LwB;

.field public static final b:LwB;

.field public static final c:[Z

.field public static final d:[I

.field public static e:LTr0;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 4

    new-instance v0, LEg;

    const/16 v1, 0x14

    invoke-direct {v0, v1}, LEg;-><init>(I)V

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, 0x38ea4dba

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LIK1;->a:LwB;

    new-instance v0, LEg;

    const/16 v1, 0x15

    invoke-direct {v0, v1}, LEg;-><init>(I)V

    new-instance v1, LwB;

    const v3, 0x72535ae8

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LIK1;->b:LwB;

    const/4 v0, 0x3

    new-array v0, v0, [Z

    sput-object v0, LIK1;->c:[Z

    const/16 v0, 0x1d

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LIK1;->d:[I

    return-void

    :array_0
    .array-data 4
        0x69736f6d
        0x69736f32
        0x69736f33
        0x69736f34
        0x69736f35
        0x69736f36
        0x69736f39
        0x61766331
        0x68766331
        0x68657631
        0x61763031
        0x6d703431
        0x6d703432
        0x33673261
        0x33673262
        0x33677236
        0x33677336
        0x33676536
        0x33676736
        0x4d345620    # 1.89096448E8f
        0x4d344120    # 1.89010432E8f
        0x66347620
        0x6b646469
        0x4d345650
        0x71742020
        0x4d534e56    # 2.215704E8f
        0x64627931
        0x69736d6c
        0x70696666
    .end array-data
.end method

.method public static final G(LN30;Ljava/lang/String;ILte0;LXB;I)V
    .locals 29

    move-object/from16 v1, p0

    move/from16 v3, p2

    move/from16 v5, p5

    move-object/from16 v11, p4

    check-cast v11, LfC;

    const v0, -0x59d929a3

    invoke-virtual {v11, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v5, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v11, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v5

    goto :goto_1

    :cond_1
    move v0, v5

    :goto_1
    and-int/lit8 v2, v5, 0x30

    if-nez v2, :cond_3

    move-object/from16 v2, p1

    invoke-virtual {v11, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v0, v4

    goto :goto_3

    :cond_3
    move-object/from16 v2, p1

    :goto_3
    and-int/lit16 v4, v5, 0x180

    if-nez v4, :cond_5

    invoke-virtual {v11, v3}, LfC;->d(I)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_4

    :cond_4
    const/16 v4, 0x80

    :goto_4
    or-int/2addr v0, v4

    :cond_5
    and-int/lit16 v4, v5, 0xc00

    if-nez v4, :cond_7

    move-object/from16 v4, p3

    invoke-virtual {v11, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x800

    goto :goto_5

    :cond_6
    const/16 v6, 0x400

    :goto_5
    or-int/2addr v0, v6

    goto :goto_6

    :cond_7
    move-object/from16 v4, p3

    :goto_6
    and-int/lit16 v6, v0, 0x493

    const/16 v7, 0x492

    const/4 v8, 0x1

    if-eq v6, v7, :cond_8

    move v6, v8

    goto :goto_7

    :cond_8
    const/4 v6, 0x0

    :goto_7
    and-int/lit8 v7, v0, 0x1

    invoke-virtual {v11, v7, v6}, LfC;->O(IZ)Z

    move-result v6

    if-eqz v6, :cond_b

    const/high16 v6, 0x3f800000    # 1.0f

    sget-object v7, Le11;->a:Le11;

    invoke-static {v7, v6}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v12

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    sget-object v9, LWB;->a:LZ81;

    if-ne v6, v9, :cond_9

    invoke-static {v11}, Lvk;->d(LfC;)Lt31;

    move-result-object v6

    :cond_9
    move-object v13, v6

    check-cast v13, Ls31;

    const/16 v16, 0x0

    const/16 v18, 0x1c

    const/4 v14, 0x0

    const/4 v15, 0x0

    move-object/from16 v17, v4

    invoke-static/range {v12 .. v18}, Ls81;->p(Lh11;Ls31;LHu0;ZLqJ1;Lte0;I)Lh11;

    move-result-object v4

    sget v6, Lv30;->e:F

    sget v9, Lv30;->c:F

    invoke-static {v4, v6, v9}, LH02;->I(Lh11;FF)Lh11;

    move-result-object v4

    sget-object v6, LLh;->f:LHh;

    sget-object v9, LyV0;->l:LCn;

    const/16 v10, 0x36

    invoke-static {v6, v9, v11, v10}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v6

    iget-wide v9, v11, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v10

    invoke-static {v11, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    sget-object v12, LUB;->S8:LTB;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, LTB;->b:LQC;

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v13, v11, LfC;->S:Z

    if-eqz v13, :cond_a

    invoke-virtual {v11, v12}, LfC;->k(Lte0;)V

    goto :goto_8

    :cond_a
    invoke-virtual {v11}, LfC;->m0()V

    :goto_8
    sget-object v12, LTB;->f:LAb;

    invoke-static {v11, v6, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v6, LTB;->e:LAb;

    invoke-static {v11, v10, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    sget-object v9, LTB;->g:LAb;

    invoke-static {v11, v6, v9}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v6, LTB;->h:Li3;

    invoke-static {v11, v6}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v6, LTB;->d:LAb;

    invoke-static {v11, v4, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LO30;->c:LO30;

    invoke-static {v1, v4}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v23

    sget-wide v9, Li30;->g:J

    shr-int/lit8 v4, v0, 0x3

    and-int/lit8 v4, v4, 0xe

    or-int/lit16 v4, v4, 0x180

    const/16 v26, 0x0

    const v27, 0xfffa

    move-object v6, v7

    const/4 v7, 0x0

    move v12, v8

    move-wide v8, v9

    move-object/from16 v24, v11

    const-wide/16 v10, 0x0

    move v13, v12

    const/4 v12, 0x0

    move v15, v13

    const-wide/16 v13, 0x0

    move/from16 v16, v15

    const/4 v15, 0x0

    move/from16 v17, v16

    const/16 v16, 0x0

    move/from16 v19, v17

    const-wide/16 v17, 0x0

    move/from16 v20, v19

    const/16 v19, 0x0

    move/from16 v21, v20

    const/16 v20, 0x0

    move/from16 v22, v21

    const/16 v21, 0x0

    move/from16 v25, v22

    const/16 v22, 0x0

    move-object/from16 v28, v6

    move-object v6, v2

    move/from16 v2, v25

    move/from16 v25, v4

    move-object/from16 v4, v28

    invoke-static/range {v6 .. v27}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v11, v24

    sget v6, Lv30;->f:F

    invoke-static {v4, v6}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v4

    const/high16 v6, 0x3f000000    # 0.5f

    invoke-static {v4, v6}, Lsh0;->n(Lh11;F)Lh11;

    move-result-object v4

    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v3, v11, v0}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v6

    const/16 v12, 0xdb8

    move-wide v9, v8

    move-object v8, v4

    invoke-static/range {v6 .. v12}, Luq0;->b(Lhl1;Ljava/lang/String;Lh11;JLXB;I)V

    invoke-virtual {v11, v2}, LfC;->p(Z)V

    goto :goto_9

    :cond_b
    invoke-virtual {v11}, LfC;->R()V

    :goto_9
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_c

    new-instance v0, Liq;

    move-object/from16 v2, p1

    move-object/from16 v4, p3

    invoke-direct/range {v0 .. v5}, Liq;-><init>(LN30;Ljava/lang/String;ILte0;I)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_c
    return-void
.end method

.method public static final H(Lte0;Lte0;Lte0;Lte0;ZLXB;I)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v6, p1

    move-object/from16 v7, p2

    move-object/from16 v8, p3

    move/from16 v9, p4

    const-string v0, "onExpandClick"

    invoke-static {v1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onOpacityClick"

    invoke-static {v6, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onLockClick"

    invoke-static {v7, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onConfigClick"

    invoke-static {v8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v4, p5

    check-cast v4, LfC;

    const v0, -0x2a4b9278

    invoke-virtual {v4, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v4, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p6, v0

    invoke-virtual {v4, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    const/16 v2, 0x20

    goto :goto_1

    :cond_1
    const/16 v2, 0x10

    :goto_1
    or-int/2addr v0, v2

    invoke-virtual {v4, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    const/16 v2, 0x100

    goto :goto_2

    :cond_2
    const/16 v2, 0x80

    :goto_2
    or-int/2addr v0, v2

    invoke-virtual {v4, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0x800

    goto :goto_3

    :cond_3
    const/16 v2, 0x400

    :goto_3
    or-int/2addr v0, v2

    invoke-virtual {v4, v9}, LfC;->g(Z)Z

    move-result v2

    if-eqz v2, :cond_4

    const/16 v2, 0x4000

    goto :goto_4

    :cond_4
    const/16 v2, 0x2000

    :goto_4
    or-int v10, v0, v2

    and-int/lit16 v0, v10, 0x2493

    const/16 v2, 0x2492

    const/4 v12, 0x0

    if-eq v0, v2, :cond_5

    const/4 v0, 0x1

    goto :goto_5

    :cond_5
    move v0, v12

    :goto_5
    and-int/lit8 v2, v10, 0x1

    invoke-virtual {v4, v2, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_a

    invoke-static {v4}, Lbz0;->V(LXB;)LN30;

    move-result-object v0

    const/16 v2, 0xb2

    int-to-float v2, v2

    sget-object v3, Le11;->a:Le11;

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v2

    const/16 v5, 0x90

    int-to-float v5, v5

    invoke-static {v2, v5}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v2

    sget-wide v13, Li30;->b:J

    const/high16 v5, 0x3f000000    # 0.5f

    invoke-static {v5, v13, v14}, Lzz;->b(FJ)J

    move-result-wide v13

    sget-object v5, Lr30;->e:LSJ1;

    invoke-static {v2, v13, v14, v5}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v2

    sget v5, Lv30;->a:F

    sget v13, Lv30;->c:F

    invoke-static {v2, v5, v13, v5, v13}, LH02;->K(Lh11;FFFF)Lh11;

    move-result-object v2

    sget-object v5, LyV0;->b:LDn;

    invoke-static {v12, v5}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v5

    iget-wide v13, v4, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v13

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v14

    invoke-static {v4, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v11, v4, LfC;->S:Z

    if-eqz v11, :cond_6

    invoke-virtual {v4, v15}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_6
    invoke-virtual {v4}, LfC;->m0()V

    :goto_6
    sget-object v11, LTB;->f:LAb;

    invoke-static {v4, v5, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->e:LAb;

    invoke-static {v4, v14, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v13}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    sget-object v14, LTB;->g:LAb;

    invoke-static {v4, v13, v14}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v13, LTB;->h:Li3;

    invoke-static {v4, v13}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v12, LTB;->d:LAb;

    invoke-static {v4, v2, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/high16 v2, 0x3f800000    # 1.0f

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/b;->c(Lh11;F)Lh11;

    move-result-object v2

    sget-object v3, LLh;->e:LHh;

    move-object/from16 v16, v0

    sget-object v0, LyV0;->n:LBn;

    const/4 v1, 0x6

    invoke-static {v3, v0, v4, v1}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v0

    iget-wide v6, v4, LfC;->T:J

    invoke-static {v6, v7}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {v4}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {v4, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    invoke-virtual {v4}, LfC;->c0()V

    iget-boolean v6, v4, LfC;->S:Z

    if-eqz v6, :cond_7

    invoke-virtual {v4, v15}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_7
    invoke-virtual {v4}, LfC;->m0()V

    :goto_7
    invoke-static {v4, v0, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4, v3, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v1, v4, v14, v4, v13}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v4, v2, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v0, 0x7f130231

    invoke-static {v4, v0}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v1

    shl-int/lit8 v0, v10, 0x9

    and-int/lit16 v5, v0, 0x1c00

    const v2, 0x7f080189

    move-object/from16 v3, p0

    move-object/from16 v0, v16

    invoke-static/range {v0 .. v5}, LIK1;->G(LN30;Ljava/lang/String;ILte0;LXB;I)V

    const v1, 0x7f130230

    invoke-static {v4, v1}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v1

    shl-int/lit8 v2, v10, 0x6

    and-int/lit16 v5, v2, 0x1c00

    const v2, 0x7f0801a3

    move-object/from16 v3, p1

    invoke-static/range {v0 .. v5}, LIK1;->G(LN30;Ljava/lang/String;ILte0;LXB;I)V

    if-eqz v9, :cond_8

    const v1, 0x40fbcbb4

    invoke-virtual {v4, v1}, LfC;->Y(I)V

    const v1, 0x7f130236

    invoke-static {v4, v1}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    goto :goto_8

    :cond_8
    const/4 v2, 0x0

    const v1, 0x40fd5e76

    invoke-virtual {v4, v1}, LfC;->Y(I)V

    const v1, 0x7f130232

    invoke-static {v4, v1}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v2}, LfC;->p(Z)V

    :goto_8
    if-eqz v9, :cond_9

    const v2, 0x7f0801ac

    goto :goto_9

    :cond_9
    const v2, 0x7f080192

    :goto_9
    shl-int/lit8 v3, v10, 0x3

    and-int/lit16 v5, v3, 0x1c00

    move-object/from16 v3, p2

    invoke-static/range {v0 .. v5}, LIK1;->G(LN30;Ljava/lang/String;ILte0;LXB;I)V

    const v1, 0x7f130234

    invoke-static {v4, v1}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v1

    const v2, 0x7f080173

    and-int/lit16 v5, v10, 0x1c00

    move-object v3, v8

    invoke-static/range {v0 .. v5}, LIK1;->G(LN30;Ljava/lang/String;ILte0;LXB;I)V

    const/4 v0, 0x1

    invoke-virtual {v4, v0}, LfC;->p(Z)V

    invoke-virtual {v4, v0}, LfC;->p(Z)V

    goto :goto_a

    :cond_a
    invoke-virtual {v4}, LfC;->R()V

    :goto_a
    invoke-virtual {v4}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_b

    new-instance v0, Lh40;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move/from16 v6, p6

    move v5, v9

    invoke-direct/range {v0 .. v6}, Lh40;-><init>(Lte0;Lte0;Lte0;Lte0;ZI)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_b
    return-void
.end method

.method public static final I(LEL0;Ljava/lang/Object;ILjava/lang/Object;LXB;I)V
    .locals 6

    check-cast p4, LfC;

    const v0, 0x55d242fd

    invoke-virtual {p4, v0}, LfC;->a0(I)LfC;

    invoke-virtual {p4, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    invoke-virtual {p4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    invoke-virtual {p4, p2}, LfC;->d(I)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x100

    goto :goto_2

    :cond_2
    const/16 v1, 0x80

    :goto_2
    or-int/2addr v0, v1

    invoke-virtual {p4, p3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x800

    goto :goto_3

    :cond_3
    const/16 v1, 0x400

    :goto_3
    or-int/2addr v0, v1

    and-int/lit16 v1, v0, 0x493

    const/16 v2, 0x492

    const/4 v3, 0x1

    if-eq v1, v2, :cond_4

    move v1, v3

    goto :goto_4

    :cond_4
    const/4 v1, 0x0

    :goto_4
    and-int/2addr v0, v3

    invoke-virtual {p4, v0, v1}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_5

    move-object v0, p1

    check-cast v0, LqL1;

    new-instance v1, Lyd;

    const/4 v2, 0x7

    invoke-direct {v1, p0, p2, p3, v2}, Lyd;-><init>(Ljava/lang/Object;ILjava/lang/Object;I)V

    const v2, 0x3a785bde

    invoke-static {v2, v1, p4}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    const/16 v2, 0x30

    invoke-interface {v0, p3, v1, p4, v2}, LqL1;->b(Ljava/lang/Object;LwB;LXB;I)V

    goto :goto_5

    :cond_5
    invoke-virtual {p4}, LfC;->R()V

    :goto_5
    invoke-virtual {p4}, LfC;->r()LND1;

    move-result-object p4

    if-eqz p4, :cond_6

    new-instance v0, LKa;

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move-object v4, p3

    move v5, p5

    invoke-direct/range {v0 .. v5}, LKa;-><init>(LEL0;Ljava/lang/Object;ILjava/lang/Object;I)V

    iput-object v0, p4, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_6
    return-void
.end method

.method public static final J(FF)J
    .locals 4

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {p1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    const/16 v2, 0x20

    shl-long/2addr v0, v2

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static final K(LX31;Lg11;)V
    .locals 2

    invoke-static {p1}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/compose/ui/node/LayoutNode;->B()LX31;

    move-result-object p1

    iget v0, p1, LX31;->c:I

    add-int/lit8 v0, v0, -0x1

    iget-object p1, p1, LX31;->a:[Ljava/lang/Object;

    array-length v1, p1

    if-ge v0, v1, :cond_0

    :goto_0
    if-ltz v0, :cond_0

    aget-object v1, p1, v0

    check-cast v1, Landroidx/compose/ui/node/LayoutNode;

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->g:Ljava/lang/Object;

    check-cast v1, Lg11;

    invoke-virtual {p0, v1}, LX31;->b(Ljava/lang/Object;)V

    add-int/lit8 v0, v0, -0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final L(Ljava/lang/reflect/Method;)Ljava/lang/String;
    .locals 8

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getParameterTypes()[Ljava/lang/Class;

    move-result-object v2

    const-string v1, "getParameterTypes(...)"

    invoke-static {v2, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v6, LOF1;->g:LOF1;

    const/16 v7, 0x18

    const-string v3, ""

    const-string v4, "("

    const-string v5, ")"

    invoke-static/range {v2 .. v7}, Lli;->F0([Ljava/lang/Object;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/reflect/Method;->getReturnType()Ljava/lang/Class;

    move-result-object p0

    const-string v1, "getReturnType(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LcF1;->b(Ljava/lang/Class;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final M(LX31;)Lg11;
    .locals 1

    if-eqz p0, :cond_1

    iget v0, p0, LX31;->c:I

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    add-int/lit8 v0, v0, -0x1

    invoke-virtual {p0, v0}, LX31;->l(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lg11;

    return-object p0

    :cond_1
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static synthetic N(Lmn0;LQ01;)V
    .locals 1

    const-string v0, "NORMAL"

    check-cast p0, Lc11;

    invoke-virtual {p0, p1, v0}, Lc11;->a(LQ01;Ljava/lang/String;)V

    return-void
.end method

.method public static O(LUf1;LSf1;)V
    .locals 6

    const-string v0, "NORMAL"

    const-string v1, "model"

    invoke-static {p1, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lc11;->d:Ljava/util/ArrayList;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lc11;->d:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LQ01;

    invoke-virtual {v4}, LQ01;->getId()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, LQ01;->getId()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_0
    check-cast v3, LQ01;

    if-eqz v3, :cond_2

    invoke-virtual {p0, v3, v0}, Lc11;->l(LQ01;Ljava/lang/String;)V

    :cond_2
    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {p0, p1, v0, v2}, Lc11;->b(LQ01;Ljava/lang/String;Ljava/lang/Integer;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-void

    :goto_1
    monitor-exit v1

    throw p0
.end method

.method public static final P(Lg11;)LnJ0;
    .locals 2

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v0

    and-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_3

    instance-of v0, p0, LnJ0;

    if-eqz v0, :cond_0

    check-cast p0, LnJ0;

    return-object p0

    :cond_0
    instance-of v0, p0, LLQ;

    if-eqz v0, :cond_3

    check-cast p0, LLQ;

    iget-object p0, p0, LLQ;->b:Lg11;

    :goto_0
    if-eqz p0, :cond_3

    instance-of v0, p0, LnJ0;

    if-eqz v0, :cond_1

    check-cast p0, LnJ0;

    return-object p0

    :cond_1
    instance-of v0, p0, LLQ;

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Lg11;->getKindSet$ui()I

    move-result v0

    and-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_2

    check-cast p0, LLQ;

    iget-object p0, p0, LLQ;->b:Lg11;

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Lg11;->getChild$ui()Lg11;

    move-result-object p0

    goto :goto_0

    :cond_3
    return-object v1
.end method

.method public static final R(Landroid/content/Context;Landroid/net/Uri;LAF;)Ljava/lang/Object;
    .locals 5

    instance-of v0, p2, Lgy;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Lgy;

    iget v1, v0, Lgy;->g:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Lgy;->g:I

    goto :goto_0

    :cond_0
    new-instance v0, Lgy;

    invoke-direct {v0, p2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p2, v0, Lgy;->f:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Lgy;->g:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    invoke-static {p2}, Luh0;->S(Ljava/lang/Object;)V

    sget-object p2, LJU;->a:LAP;

    sget-object p2, LIO;->b:LIO;

    new-instance v2, LV9;

    const/4 v4, 0x6

    invoke-direct {v2, v4, p0, p1}, LV9;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    iput v3, v0, Lgy;->g:I

    new-instance p0, LEy0;

    const/4 p1, 0x0

    invoke-direct {p0, v2, p1}, LEy0;-><init>(Lte0;LyF;)V

    invoke-static {p2, p0, v0}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    :goto_1
    const-string p0, "runInterruptible(...)"

    invoke-static {p2, p0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p2
.end method

.method public static S(LnE;LGO0;LmE;)V
    .locals 11

    const/4 v0, -0x1

    iput v0, p2, LmE;->o:I

    iget-object v1, p2, LmE;->M:LRD;

    iget-object v2, p2, LmE;->p0:[I

    iget-object v3, p2, LmE;->L:LRD;

    iget-object v4, p2, LmE;->J:LRD;

    iget-object v5, p2, LmE;->K:LRD;

    iget-object v6, p2, LmE;->I:LRD;

    iput v0, p2, LmE;->p:I

    iget-object v0, p0, LmE;->p0:[I

    const/4 v7, 0x0

    aget v0, v0, v7

    const/4 v8, 0x2

    const/4 v9, 0x4

    if-eq v0, v8, :cond_0

    aget v0, v2, v7

    if-ne v0, v9, :cond_0

    iget v0, v6, LRD;->g:I

    invoke-virtual {p0}, LmE;->q()I

    move-result v7

    iget v10, v5, LRD;->g:I

    sub-int/2addr v7, v10

    invoke-virtual {p1, v6}, LGO0;->k(Ljava/lang/Object;)LCX1;

    move-result-object v10

    iput-object v10, v6, LRD;->i:LCX1;

    invoke-virtual {p1, v5}, LGO0;->k(Ljava/lang/Object;)LCX1;

    move-result-object v10

    iput-object v10, v5, LRD;->i:LCX1;

    iget-object v6, v6, LRD;->i:LCX1;

    invoke-virtual {p1, v6, v0}, LGO0;->d(LCX1;I)V

    iget-object v5, v5, LRD;->i:LCX1;

    invoke-virtual {p1, v5, v7}, LGO0;->d(LCX1;I)V

    iput v8, p2, LmE;->o:I

    iput v0, p2, LmE;->Y:I

    sub-int/2addr v7, v0

    iput v7, p2, LmE;->U:I

    iget v0, p2, LmE;->b0:I

    if-ge v7, v0, :cond_0

    iput v0, p2, LmE;->U:I

    :cond_0
    iget-object v0, p0, LmE;->p0:[I

    const/4 v5, 0x1

    aget v0, v0, v5

    if-eq v0, v8, :cond_3

    aget v0, v2, v5

    if-ne v0, v9, :cond_3

    iget v0, v4, LRD;->g:I

    invoke-virtual {p0}, LmE;->k()I

    move-result p0

    iget v2, v3, LRD;->g:I

    sub-int/2addr p0, v2

    invoke-virtual {p1, v4}, LGO0;->k(Ljava/lang/Object;)LCX1;

    move-result-object v2

    iput-object v2, v4, LRD;->i:LCX1;

    invoke-virtual {p1, v3}, LGO0;->k(Ljava/lang/Object;)LCX1;

    move-result-object v2

    iput-object v2, v3, LRD;->i:LCX1;

    iget-object v2, v4, LRD;->i:LCX1;

    invoke-virtual {p1, v2, v0}, LGO0;->d(LCX1;I)V

    iget-object v2, v3, LRD;->i:LCX1;

    invoke-virtual {p1, v2, p0}, LGO0;->d(LCX1;I)V

    iget v2, p2, LmE;->a0:I

    if-gtz v2, :cond_1

    iget v2, p2, LmE;->g0:I

    const/16 v3, 0x8

    if-ne v2, v3, :cond_2

    :cond_1
    invoke-virtual {p1, v1}, LGO0;->k(Ljava/lang/Object;)LCX1;

    move-result-object v2

    iput-object v2, v1, LRD;->i:LCX1;

    iget v1, p2, LmE;->a0:I

    add-int/2addr v1, v0

    invoke-virtual {p1, v2, v1}, LGO0;->d(LCX1;I)V

    :cond_2
    iput v8, p2, LmE;->p:I

    iput v0, p2, LmE;->Z:I

    sub-int/2addr p0, v0

    iput p0, p2, LmE;->V:I

    iget p1, p2, LmE;->c0:I

    if-ge p0, p1, :cond_3

    iput p1, p2, LmE;->V:I

    :cond_3
    return-void
.end method

.method public static final T(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;Ljava/io/File;LAF;)Ljava/lang/Object;
    .locals 19

    move-object/from16 v1, p1

    move-object/from16 v0, p2

    move-object/from16 v2, p3

    const-string v3, ""

    instance-of v4, v2, Lhy;

    if-eqz v4, :cond_0

    move-object v4, v2

    check-cast v4, Lhy;

    iget v5, v4, Lhy;->k:I

    const/high16 v6, -0x80000000

    and-int v7, v5, v6

    if-eqz v7, :cond_0

    sub-int/2addr v5, v6

    iput v5, v4, Lhy;->k:I

    goto :goto_0

    :cond_0
    new-instance v4, Lhy;

    invoke-direct {v4, v2}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object v2, v4, Lhy;->j:Ljava/lang/Object;

    sget-object v5, LTG;->a:LTG;

    iget v6, v4, Lhy;->k:I

    sget-object v7, Lp00;->a:Lp00;

    const/4 v8, 0x3

    const-string v9, "substring(...)"

    const/4 v10, 0x0

    const/4 v11, 0x2

    const/4 v12, 0x1

    if-eqz v6, :cond_4

    if-eq v6, v12, :cond_3

    if-eq v6, v11, :cond_2

    if-ne v6, v8, :cond_1

    iget-object v0, v4, Lhy;->h:Ljava/lang/Object;

    move-object v1, v0

    check-cast v1, Ljava/io/Closeable;

    iget-object v0, v4, Lhy;->g:Ljava/lang/Object;

    check-cast v0, Ljava/io/File;

    iget-object v3, v4, Lhy;->f:Landroid/content/Context;

    :try_start_0
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v13, 0x0

    goto/16 :goto_b

    :catchall_0
    move-exception v0

    move-object v8, v1

    :goto_1
    move-object v1, v0

    goto/16 :goto_e

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-object v0, v4, Lhy;->i:Ljava/io/File;

    iget-object v1, v4, Lhy;->h:Ljava/lang/Object;

    check-cast v1, Lexpo/modules/clipboard/ImageFormat;

    iget-object v3, v4, Lhy;->g:Ljava/lang/Object;

    check-cast v3, Landroid/graphics/Bitmap;

    iget-object v6, v4, Lhy;->f:Landroid/content/Context;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_9

    :cond_3
    iget-object v0, v4, Lhy;->i:Ljava/io/File;

    iget-object v1, v4, Lhy;->h:Ljava/lang/Object;

    check-cast v1, Lexpo/modules/clipboard/ImageFormat;

    iget-object v3, v4, Lhy;->g:Ljava/lang/Object;

    check-cast v3, Landroid/graphics/Bitmap;

    iget-object v6, v4, Lhy;->f:Landroid/content/Context;

    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    move-object/from16 v18, v6

    move-object v6, v0

    move-object/from16 v0, v18

    goto/16 :goto_8

    :cond_4
    invoke-static {v2}, Luh0;->S(Ljava/lang/Object;)V

    const-string v2, "base64Image"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :try_start_1
    invoke-static {v1, v10}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v2

    array-length v6, v2

    invoke-static {v2, v10, v6}, Landroid/graphics/BitmapFactory;->decodeByteArray([BII)Landroid/graphics/Bitmap;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_1

    if-eqz v2, :cond_16

    const/16 v6, 0x8

    invoke-virtual {v1, v10, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "iVBORw0K"

    invoke-static {v1, v6, v10}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_5

    sget-object v1, Lexpo/modules/clipboard/ImageFormat;->PNG:Lexpo/modules/clipboard/ImageFormat;

    goto :goto_2

    :cond_5
    const-string v6, "/9j/"

    invoke-static {v1, v6, v10}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_6

    sget-object v1, Lexpo/modules/clipboard/ImageFormat;->JPG:Lexpo/modules/clipboard/ImageFormat;

    goto :goto_2

    :cond_6
    sget-object v1, Lexpo/modules/clipboard/ImageFormat;->JPG:Lexpo/modules/clipboard/ImageFormat;

    :goto_2
    const-string v6, "clipboardCacheDir"

    invoke-static {v0, v6}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v6

    if-eqz v6, :cond_b

    invoke-virtual {v0}, Ljava/io/File;->isDirectory()Z

    move-result v6

    if-eqz v6, :cond_b

    invoke-virtual {v0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v6

    if-eqz v6, :cond_b

    array-length v14, v6

    move v15, v10

    :goto_3
    if-ge v15, v14, :cond_b

    aget-object v8, v6, v15

    invoke-virtual {v8}, Ljava/io/File;->isDirectory()Z

    move-result v16

    if-eqz v16, :cond_9

    sget-object v13, LC70;->b:LC70;

    new-instance v11, LB70;

    invoke-direct {v11, v10, v8, v13}, LB70;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    new-instance v8, Lz70;

    invoke-direct {v8, v11}, Lz70;-><init>(LB70;)V

    :goto_4
    move v11, v12

    :goto_5
    invoke-virtual {v8}, Lb1;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_a

    invoke-virtual {v8}, Lb1;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/io/File;

    invoke-virtual {v13}, Ljava/io/File;->delete()Z

    move-result v17

    if-nez v17, :cond_7

    invoke-virtual {v13}, Ljava/io/File;->exists()Z

    move-result v13

    if-nez v13, :cond_8

    :cond_7
    if-eqz v11, :cond_8

    goto :goto_4

    :cond_8
    move v11, v10

    goto :goto_5

    :cond_9
    invoke-virtual {v8}, Ljava/io/File;->delete()Z

    :cond_a
    add-int/lit8 v15, v15, 0x1

    const/4 v8, 0x3

    const/4 v11, 0x2

    goto :goto_3

    :cond_b
    const/16 v6, 0x10

    new-array v6, v6, [B

    new-instance v8, Ljava/security/SecureRandom;

    invoke-direct {v8}, Ljava/security/SecureRandom;-><init>()V

    invoke-virtual {v8, v6}, Ljava/security/SecureRandom;->nextBytes([B)V

    new-instance v8, LEb;

    const/16 v11, 0xa

    invoke-direct {v8, v11}, LEb;-><init>(I)V

    const/16 v11, 0x1e

    invoke-static {v6, v3, v8, v11}, Lli;->E0([BLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v6

    const-string v8, "copied_image"

    invoke-static {v8, v6}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const-string v8, "SHA-256"

    invoke-static {v8}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v8

    sget-object v13, Lfw;->a:Ljava/nio/charset/Charset;

    invoke-virtual {v6, v13}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v6

    const-string v13, "getBytes(...)"

    invoke-static {v6, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v8, v6}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object v6

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    new-instance v8, LEb;

    const/16 v13, 0xb

    invoke-direct {v8, v13}, LEb;-><init>(I)V

    invoke-static {v6, v3, v8, v11}, Lli;->E0([BLjava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    move-result-object v3

    sget-object v6, Lfy;->a:[I

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    aget v6, v6, v8

    if-eq v6, v12, :cond_d

    const/4 v8, 0x2

    if-ne v6, v8, :cond_c

    const-string v6, ".jpeg"

    :goto_6
    invoke-static {v3, v6}, LLz;->j(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    goto :goto_7

    :cond_c
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_d
    const-string v6, ".png"

    goto :goto_6

    :goto_7
    new-instance v6, Ljava/io/File;

    invoke-direct {v6, v0, v3}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    move-object/from16 v0, p0

    iput-object v0, v4, Lhy;->f:Landroid/content/Context;

    iput-object v2, v4, Lhy;->g:Ljava/lang/Object;

    iput-object v1, v4, Lhy;->h:Ljava/lang/Object;

    iput-object v6, v4, Lhy;->i:Ljava/io/File;

    iput v12, v4, Lhy;->k:I

    sget-object v3, LJU;->a:LAP;

    sget-object v3, LIO;->b:LIO;

    new-instance v8, Ley;

    invoke-direct {v8, v6, v12}, Ley;-><init>(Ljava/io/File;I)V

    new-instance v11, LEy0;

    const/4 v13, 0x0

    invoke-direct {v11, v8, v13}, LEy0;-><init>(Lte0;LyF;)V

    invoke-static {v3, v11, v4}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v3

    if-ne v3, v5, :cond_e

    goto :goto_a

    :cond_e
    move-object v3, v2

    :goto_8
    new-instance v2, Ley;

    invoke-direct {v2, v6, v10}, Ley;-><init>(Ljava/io/File;I)V

    iput-object v0, v4, Lhy;->f:Landroid/content/Context;

    iput-object v3, v4, Lhy;->g:Ljava/lang/Object;

    iput-object v1, v4, Lhy;->h:Ljava/lang/Object;

    iput-object v6, v4, Lhy;->i:Ljava/io/File;

    const/4 v8, 0x2

    iput v8, v4, Lhy;->k:I

    new-instance v8, LEy0;

    const/4 v13, 0x0

    invoke-direct {v8, v2, v13}, LEy0;-><init>(Lte0;LyF;)V

    invoke-static {v7, v8, v4}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v5, :cond_f

    goto :goto_a

    :cond_f
    move-object/from16 v18, v6

    move-object v6, v0

    move-object/from16 v0, v18

    :goto_9
    check-cast v2, Ljava/io/FileOutputStream;

    new-instance v8, Ljava/io/BufferedOutputStream;

    invoke-direct {v8, v2}, Ljava/io/BufferedOutputStream;-><init>(Ljava/io/OutputStream;)V

    :try_start_2
    invoke-virtual {v1}, Lexpo/modules/clipboard/ImageFormat;->getCompressFormat()Landroid/graphics/Bitmap$CompressFormat;

    move-result-object v1

    const/16 v2, 0x64

    invoke-virtual {v3, v1, v2, v8}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    new-instance v1, LV7;

    const/16 v2, 0x17

    invoke-direct {v1, v8, v2}, LV7;-><init>(Ljava/lang/Object;I)V

    iput-object v6, v4, Lhy;->f:Landroid/content/Context;

    iput-object v0, v4, Lhy;->g:Ljava/lang/Object;

    iput-object v8, v4, Lhy;->h:Ljava/lang/Object;

    const/4 v13, 0x0

    iput-object v13, v4, Lhy;->i:Ljava/io/File;

    const/4 v2, 0x3

    iput v2, v4, Lhy;->k:I

    new-instance v2, LEy0;

    invoke-direct {v2, v1, v13}, LEy0;-><init>(Lte0;LyF;)V

    invoke-static {v7, v2, v4}, Lth0;->c0(LHG;Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-ne v1, v5, :cond_10

    :goto_a
    return-object v5

    :cond_10
    move-object v3, v6

    move-object v1, v8

    :goto_b
    invoke-static {v1, v13}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    sget-object v1, Lexpo/modules/clipboard/ClipboardFileProvider;->c:Ljava/io/File;

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object v1

    iget-object v1, v1, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ".ClipboardFileProvider"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "authority"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "file"

    invoke-static {v0, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, v1}, LFB1;->j0(Landroid/content/Context;Ljava/lang/String;)Lcy;

    move-result-object v1

    :try_start_3
    invoke-virtual {v0}, Ljava/io/File;->getCanonicalPath()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_0

    iget-object v0, v1, Lcy;->b:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_11
    :goto_c
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_13

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    const-string v5, "next(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/util/Map$Entry;

    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/io/File;

    invoke-virtual {v5}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2, v5, v10}, LE12;->v0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_11

    if-eqz v13, :cond_12

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/io/File;

    invoke-virtual {v6}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    if-le v5, v6, :cond_11

    :cond_12
    move-object v13, v4

    goto :goto_c

    :cond_13
    if-eqz v13, :cond_15

    invoke-interface {v13}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/File;

    invoke-virtual {v0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    const-string v4, "/"

    invoke-static {v0, v4, v10}, LE12;->k0(Ljava/lang/String;Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_14

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {v2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_d

    :cond_14
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    add-int/2addr v0, v12

    invoke-virtual {v2, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    :goto_d
    invoke-interface {v13}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Landroid/net/Uri;->encode(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v4}, Landroid/net/Uri;->encode(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v4, v0}, Lvk;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    new-instance v2, Landroid/net/Uri$Builder;

    invoke-direct {v2}, Landroid/net/Uri$Builder;-><init>()V

    const-string v4, "content"

    invoke-virtual {v2, v4}, Landroid/net/Uri$Builder;->scheme(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v2

    iget-object v1, v1, Lcy;->a:Ljava/lang/String;

    invoke-virtual {v2, v1}, Landroid/net/Uri$Builder;->authority(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/net/Uri$Builder;->encodedPath(Ljava/lang/String;)Landroid/net/Uri$Builder;

    move-result-object v0

    invoke-virtual {v0}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {v3}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    const-string v2, "image"

    invoke-static {v1, v2, v0}, Landroid/content/ClipData;->newUri(Landroid/content/ContentResolver;Ljava/lang/CharSequence;Landroid/net/Uri;)Landroid/content/ClipData;

    move-result-object v0

    const-string v1, "newUri(...)"

    invoke-static {v0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_15
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Failed to find configured root that contains "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :catch_0
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Failed to resolve canonical path for "

    invoke-static {v0, v2}, LxM;->d(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :catchall_1
    move-exception v0

    goto/16 :goto_1

    :goto_e
    :try_start_4
    throw v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    invoke-static {v8, v1}, LGa2;->q(Ljava/io/Closeable;Ljava/lang/Throwable;)V

    throw v0

    :cond_16
    :try_start_5
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v2, "Failed to convert base64 into Bitmap"

    invoke-direct {v0, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_5
    .catch Ljava/lang/RuntimeException; {:try_start_5 .. :try_end_5} :catch_1

    :catch_1
    move-exception v0

    new-instance v2, Lexpo/modules/clipboard/InvalidImageException;

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v4

    const/16 v5, 0x20

    invoke-static {v4, v5}, Ljava/lang/Math;->min(II)I

    move-result v4

    invoke-virtual {v1, v10, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v4

    invoke-static {v4, v9}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-le v1, v5, :cond_17

    const-string v3, "..."

    :cond_17
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "Invalid base64 image: "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public static final U(Ljava/lang/AutoCloseable;Ljava/lang/Throwable;)V
    .locals 4

    if-eqz p0, :cond_9

    if-nez p1, :cond_8

    instance-of p1, p0, Ljava/lang/AutoCloseable;

    if-eqz p1, :cond_0

    check-cast p0, Ljava/lang/AutoCloseable;

    invoke-interface {p0}, Ljava/lang/AutoCloseable;->close()V

    goto :goto_1

    :cond_0
    instance-of p1, p0, Ljava/util/concurrent/ExecutorService;

    if-eqz p1, :cond_4

    check-cast p0, Ljava/util/concurrent/ExecutorService;

    invoke-static {}, Ljava/util/concurrent/ForkJoinPool;->commonPool()Ljava/util/concurrent/ForkJoinPool;

    move-result-object p1

    if-ne p0, p1, :cond_1

    goto :goto_1

    :cond_1
    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->isTerminated()Z

    move-result p1

    if-nez p1, :cond_9

    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdown()V

    const/4 v0, 0x0

    :cond_2
    :goto_0
    if-nez p1, :cond_3

    :try_start_0
    sget-object v1, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v2, 0x1

    invoke-interface {p0, v2, v3, v1}, Ljava/util/concurrent/ExecutorService;->awaitTermination(JLjava/util/concurrent/TimeUnit;)Z

    move-result p1
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    if-nez v0, :cond_2

    invoke-interface {p0}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    const/4 v0, 0x1

    goto :goto_0

    :cond_3
    if-eqz v0, :cond_9

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    goto :goto_1

    :cond_4
    instance-of p1, p0, Landroid/content/res/TypedArray;

    if-eqz p1, :cond_5

    check-cast p0, Landroid/content/res/TypedArray;

    invoke-virtual {p0}, Landroid/content/res/TypedArray;->recycle()V

    goto :goto_1

    :cond_5
    instance-of p1, p0, Landroid/media/MediaMetadataRetriever;

    if-eqz p1, :cond_6

    check-cast p0, Landroid/media/MediaMetadataRetriever;

    invoke-virtual {p0}, Landroid/media/MediaMetadataRetriever;->release()V

    goto :goto_1

    :cond_6
    instance-of p1, p0, Landroid/media/MediaDrm;

    if-eqz p1, :cond_7

    check-cast p0, Landroid/media/MediaDrm;

    invoke-virtual {p0}, Landroid/media/MediaDrm;->release()V

    goto :goto_1

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0

    :cond_8
    :try_start_1
    check-cast p0, Ljava/lang/AutoCloseable;

    invoke-static {p0}, Lt92;->q(Ljava/lang/AutoCloseable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    invoke-static {p1, p0}, LC90;->h(Ljava/lang/Throwable;Ljava/lang/Throwable;)V

    :cond_9
    :goto_1
    return-void
.end method

.method public static V(Ljava/io/File;)Z
    .locals 4

    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget-object v3, v0, v2

    invoke-static {v3}, LIK1;->V(Ljava/io/File;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    move-result p0

    return p0
.end method

.method public static final W(LS21;Ltu;LRq;FLsS1;Lv72;LJW;)V
    .locals 10

    iget-object p0, p0, LS21;->h:Ljava/util/ArrayList;

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_0

    invoke-virtual {p0, v1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lml1;

    iget-object v3, v2, Lml1;->a:Lda;

    move-object v4, p1

    move-object v5, p2

    move v6, p3

    move-object v7, p4

    move-object v8, p5

    move-object/from16 v9, p6

    invoke-virtual/range {v3 .. v9}, Lda;->g(Ltu;LRq;FLsS1;Lv72;LJW;)V

    iget-object v2, v2, Lml1;->a:Lda;

    invoke-virtual {v2}, Lda;->b()F

    move-result v2

    const/4 v3, 0x0

    invoke-interface {p1, v3, v2}, Ltu;->f(FF)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static final X(II)Z
    .locals 0

    and-int/2addr p0, p1

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static a0(Lss;)Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lss;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    :goto_0
    invoke-virtual {p0}, Lss;->size()I

    move-result v2

    if-ge v1, v2, :cond_4

    invoke-virtual {p0, v1}, Lss;->a(I)B

    move-result v2

    const/16 v3, 0x22

    if-eq v2, v3, :cond_3

    const/16 v3, 0x27

    if-eq v2, v3, :cond_2

    const/16 v3, 0x5c

    if-eq v2, v3, :cond_1

    packed-switch v2, :pswitch_data_0

    const/16 v4, 0x20

    if-lt v2, v4, :cond_0

    const/16 v4, 0x7e

    if-gt v2, v4, :cond_0

    int-to-char v2, v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_0
    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    ushr-int/lit8 v3, v2, 0x6

    and-int/lit8 v3, v3, 0x3

    add-int/lit8 v3, v3, 0x30

    int-to-char v3, v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    ushr-int/lit8 v3, v2, 0x3

    and-int/lit8 v3, v3, 0x7

    add-int/lit8 v3, v3, 0x30

    int-to-char v3, v3

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    and-int/lit8 v2, v2, 0x7

    add-int/lit8 v2, v2, 0x30

    int-to-char v2, v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_0
    const-string v2, "\\r"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_1
    const-string v2, "\\f"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_2
    const-string v2, "\\v"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_3
    const-string v2, "\\n"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_4
    const-string v2, "\\t"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_5
    const-string v2, "\\b"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :pswitch_6
    const-string v2, "\\a"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    const-string v2, "\\\\"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_2
    const-string v2, "\\\'"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_3
    const-string v2, "\\\""

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :goto_1
    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_0

    :cond_4
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :pswitch_data_0
    .packed-switch 0x7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public static final b0(Lh11;ZLs31;)Lh11;
    .locals 0

    if-eqz p1, :cond_0

    new-instance p1, Lnb0;

    invoke-direct {p1, p2}, Lnb0;-><init>(Ls31;)V

    goto :goto_0

    :cond_0
    sget-object p1, Le11;->a:Le11;

    :goto_0
    invoke-interface {p0, p1}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final c0(Lq41;I)Ljava/lang/String;
    .locals 1

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, Lq41;->r(I)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, p1}, Lq41;->o(I)Z

    move-result p0

    if-eqz p0, :cond_0

    const-string p0, "."

    invoke-static {p0, v0}, Lvk;->m(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    return-object v0
.end method

.method public static final d0(Landroid/content/Context;)Landroid/graphics/Point;
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_0

    const-class v1, Landroid/view/WindowManager;

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/view/WindowManager;

    invoke-static {p0}, LS2;->k(Landroid/view/WindowManager;)Landroid/view/WindowMetrics;

    move-result-object p0

    const-string v1, "getCurrentWindowMetrics(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, LpA2;->d(Landroid/view/WindowMetrics;)Landroid/graphics/Rect;

    move-result-object p0

    const-string v1, "getBounds(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    move-result v1

    iput v1, v0, Landroid/graphics/Point;->x:I

    invoke-virtual {p0}, Landroid/graphics/Rect;->height()I

    move-result p0

    iput p0, v0, Landroid/graphics/Point;->y:I

    return-object v0

    :cond_0
    const-string v1, "window"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    const-string v1, "null cannot be cast to non-null type android.view.WindowManager"

    invoke-static {p0, v1}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Landroid/view/WindowManager;

    invoke-interface {p0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p0

    const-string v1, "getDefaultDisplay(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Landroid/view/Display;->getRealSize(Landroid/graphics/Point;)V

    return-object v0
.end method

.method public static final e0(LHG;)LN11;
    .locals 1

    sget-object v0, LV81;->i:LV81;

    invoke-interface {p0, v0}, LHG;->get(LGG;)LFG;

    move-result-object p0

    check-cast p0, LN11;

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext."

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static f0(LOw2;Landroid/database/sqlite/SQLiteDatabase;)Lce0;
    .locals 2

    const-string v0, "refHolder"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LOw2;->a:Ljava/lang/Object;

    check-cast v0, Lce0;

    if-eqz v0, :cond_1

    iget-object v1, v0, Lce0;->a:Landroid/database/sqlite/SQLiteDatabase;

    invoke-virtual {v1, p1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    return-object v0

    :cond_1
    :goto_0
    new-instance v0, Lce0;

    invoke-direct {v0, p1}, Lce0;-><init>(Landroid/database/sqlite/SQLiteDatabase;)V

    iput-object v0, p0, LOw2;->a:Ljava/lang/Object;

    return-object v0
.end method

.method public static g0(J)I
    .locals 2

    const/16 v0, 0x20

    ushr-long v0, p0, v0

    xor-long/2addr p0, v0

    long-to-int p0, p0

    return p0
.end method

.method public static final h0(Lcom/facebook/react/bridge/ReactApplicationContext;Landroid/net/Uri;Lexpo/modules/clipboard/GetImageOptions;LAF;)Ljava/lang/Object;
    .locals 6

    instance-of v0, p3, Liy;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Liy;

    iget v1, v0, Liy;->j:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Liy;->j:I

    goto :goto_0

    :cond_0
    new-instance v0, Liy;

    invoke-direct {v0, p3}, LAF;-><init>(LyF;)V

    :goto_0
    iget-object p3, v0, Liy;->i:Ljava/lang/Object;

    sget-object v1, LTG;->a:LTG;

    iget v2, v0, Liy;->j:I

    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v4, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p0, v0, Liy;->h:Ljava/io/ByteArrayOutputStream;

    iget-object p1, v0, Liy;->g:Lexpo/modules/clipboard/ImageFormat;

    iget-object p2, v0, Liy;->f:Ljava/lang/Object;

    check-cast p2, Landroid/graphics/Bitmap;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_3

    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string p1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    iget-object p0, v0, Liy;->f:Ljava/lang/Object;

    move-object p2, p0

    check-cast p2, Lexpo/modules/clipboard/GetImageOptions;

    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    goto :goto_1

    :cond_3
    invoke-static {p3}, Luh0;->S(Ljava/lang/Object;)V

    iput-object p2, v0, Liy;->f:Ljava/lang/Object;

    iput v4, v0, Liy;->j:I

    invoke-static {p0, p1, v0}, LIK1;->R(Landroid/content/Context;Landroid/net/Uri;LAF;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    goto :goto_2

    :cond_4
    :goto_1
    move-object p0, p3

    check-cast p0, Landroid/graphics/Bitmap;

    invoke-virtual {p2}, Lexpo/modules/clipboard/GetImageOptions;->getImageFormat()Lexpo/modules/clipboard/ImageFormat;

    move-result-object p1

    invoke-virtual {p2}, Lexpo/modules/clipboard/GetImageOptions;->getJpegQuality()D

    move-result-wide p2

    const/16 v2, 0x64

    int-to-double v4, v2

    mul-double/2addr p2, v4

    double-to-int p2, p2

    new-instance p3, Ljava/io/ByteArrayOutputStream;

    invoke-direct {p3}, Ljava/io/ByteArrayOutputStream;-><init>()V

    invoke-virtual {p1}, Lexpo/modules/clipboard/ImageFormat;->getCompressFormat()Landroid/graphics/Bitmap$CompressFormat;

    move-result-object v2

    invoke-virtual {p0, v2, p2, p3}, Landroid/graphics/Bitmap;->compress(Landroid/graphics/Bitmap$CompressFormat;ILjava/io/OutputStream;)Z

    iput-object p0, v0, Liy;->f:Ljava/lang/Object;

    iput-object p1, v0, Liy;->g:Lexpo/modules/clipboard/ImageFormat;

    iput-object p3, v0, Liy;->h:Ljava/io/ByteArrayOutputStream;

    iput v3, v0, Liy;->j:I

    invoke-static {v0}, Lap2;->c(LAF;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    :goto_2
    return-object v1

    :cond_5
    move-object p2, p0

    move-object p0, p3

    :goto_3
    invoke-virtual {p0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    const/4 p3, 0x0

    invoke-static {p0, p3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object p0

    new-instance p3, Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lexpo/modules/clipboard/ImageFormat;->getMimeType()Ljava/lang/String;

    move-result-object p1

    const-string v0, "data:"

    const-string v1, ";base64,"

    invoke-static {v0, p1, v1}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p3, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance p0, LLr0;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p3, "toString(...)"

    invoke-static {p1, p3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getWidth()I

    move-result p3

    invoke-virtual {p2}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p2

    invoke-direct {p0, p1, p3, p2}, LLr0;-><init>(Ljava/lang/String;II)V

    return-object p0
.end method

.method public static i0(IZ)Z
    .locals 3

    ushr-int/lit8 v0, p0, 0x8

    const v1, 0x336770

    const/4 v2, 0x1

    if-ne v0, v1, :cond_0

    return v2

    :cond_0
    const v0, 0x68656963

    if-ne p0, v0, :cond_1

    if-eqz p1, :cond_1

    return v2

    :cond_1
    const/4 p1, 0x0

    move v0, p1

    :goto_0
    const/16 v1, 0x1d

    if-ge v0, v1, :cond_3

    sget-object v1, LIK1;->d:[I

    aget v1, v1, v0

    if-ne v1, p0, :cond_2

    return v2

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_3
    return p1
.end method

.method public static final j0(Landroid/content/Context;)Z
    .locals 3

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1d

    const/4 v2, 0x0

    if-lt v0, v1, :cond_1

    const-string v0, "uimode"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    instance-of v0, p0, Landroid/app/UiModeManager;

    if-eqz v0, :cond_0

    check-cast p0, Landroid/app/UiModeManager;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_1

    invoke-virtual {p0}, Landroid/app/UiModeManager;->getNightMode()I

    move-result p0

    const/4 v0, 0x2

    if-ne p0, v0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    return v2
.end method

.method public static final k0(Landroid/view/ViewStructure;Landroidx/compose/ui/node/LayoutNode;Landroid/view/autofill/AutofillId;Ljava/lang/String;LkE1;)V
    .locals 39

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    sget-object v2, LUP1;->a:LXP1;

    sget-object v2, LJP1;->a:LXP1;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v2

    const/4 v8, 0x2

    const/16 v11, 0x8

    if-eqz v2, :cond_15

    iget-object v2, v2, LKP1;->a:LO31;

    if-eqz v2, :cond_15

    iget-object v15, v2, LO31;->b:[Ljava/lang/Object;

    const-wide/16 v16, 0x80

    iget-object v3, v2, LO31;->c:[Ljava/lang/Object;

    iget-object v2, v2, LO31;->a:[J

    array-length v4, v2

    sub-int/2addr v4, v8

    move/from16 v31, v8

    if-ltz v4, :cond_13

    const/4 v5, 0x0

    const/4 v6, 0x0

    const-wide/16 v18, 0xff

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x1

    const/16 v29, 0x0

    const/16 v30, 0x7

    :goto_0
    aget-wide v7, v2, v5

    const-wide v32, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    not-long v9, v7

    shl-long v9, v9, v30

    and-long/2addr v9, v7

    and-long v9, v9, v32

    cmp-long v9, v9, v32

    if-eqz v9, :cond_12

    sub-int v9, v5, v4

    not-int v9, v9

    ushr-int/lit8 v9, v9, 0x1f

    rsub-int/lit8 v9, v9, 0x8

    const/4 v10, 0x0

    :goto_1
    if-ge v10, v9, :cond_11

    and-long v34, v7, v18

    cmp-long v34, v34, v16

    if-gez v34, :cond_f

    shl-int/lit8 v34, v5, 0x3

    add-int v34, v34, v10

    aget-object v35, v15, v34

    aget-object v12, v3, v34

    move-object/from16 v13, v35

    check-cast v13, LXP1;

    move/from16 v35, v11

    sget-object v11, LUP1;->r:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_0

    const-string v6, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentDataType"

    invoke-static {v12, v6}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v6, v12

    check-cast v6, LT8;

    goto/16 :goto_2

    :cond_0
    sget-object v11, LUP1;->a:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1

    const-string v11, "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"

    invoke-static {v12, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Ljava/util/List;

    invoke-static {v12}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Ljava/lang/String;

    if-eqz v11, :cond_10

    invoke-virtual {v0, v11}, Landroid/view/ViewStructure;->setContentDescription(Ljava/lang/CharSequence;)V

    goto/16 :goto_2

    :cond_1
    sget-object v11, LUP1;->q:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_2

    const-string v11, "null cannot be cast to non-null type androidx.compose.ui.autofill.ContentType"

    invoke-static {v12, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v24, v12

    check-cast v24, LiF;

    goto/16 :goto_2

    :cond_2
    sget-object v11, LUP1;->s:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_3

    const-string v11, "null cannot be cast to non-null type androidx.compose.ui.autofill.AndroidFillableData"

    invoke-static {v12, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v23, v12

    check-cast v23, Ly9;

    goto/16 :goto_2

    :cond_3
    sget-object v11, LUP1;->F:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_4

    const-string v11, "null cannot be cast to non-null type androidx.compose.ui.text.AnnotatedString"

    invoke-static {v12, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v22, v12

    check-cast v22, Lwd;

    goto/16 :goto_2

    :cond_4
    sget-object v11, LUP1;->k:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    const-string v14, "null cannot be cast to non-null type kotlin.Boolean"

    if-eqz v11, :cond_5

    invoke-static {v12, v14}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v11

    invoke-virtual {v0, v11}, Landroid/view/ViewStructure;->setFocused(Z)V

    goto/16 :goto_2

    :cond_5
    sget-object v11, LUP1;->O:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_6

    const-string v11, "null cannot be cast to non-null type kotlin.Int"

    invoke-static {v12, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v29, v12

    check-cast v29, Ljava/lang/Integer;

    goto/16 :goto_2

    :cond_6
    sget-object v11, LUP1;->K:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_7

    const/16 v27, 0x1

    goto/16 :goto_2

    :cond_7
    sget-object v11, LUP1;->n:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_8

    invoke-static {v12, v14}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v28

    goto/16 :goto_2

    :cond_8
    sget-object v11, LUP1;->y:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_9

    const-string v11, "null cannot be cast to non-null type androidx.compose.ui.semantics.Role"

    invoke-static {v12, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v26, v12

    check-cast v26, LqJ1;

    goto :goto_2

    :cond_9
    sget-object v11, LUP1;->I:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_a

    invoke-static {v12, v14}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v25, v12

    check-cast v25, Ljava/lang/Boolean;

    goto :goto_2

    :cond_a
    sget-object v11, LUP1;->J:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_b

    const-string v11, "null cannot be cast to non-null type androidx.compose.ui.state.ToggleableState"

    invoke-static {v12, v11}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v21, v12

    check-cast v21, Lkc2;

    goto :goto_2

    :cond_b
    sget-object v11, LJP1;->b:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_c

    const/4 v11, 0x1

    invoke-virtual {v0, v11}, Landroid/view/ViewStructure;->setClickable(Z)V

    goto :goto_2

    :cond_c
    const/4 v11, 0x1

    sget-object v12, LJP1;->c:LXP1;

    invoke-static {v13, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_d

    invoke-virtual {v0, v11}, Landroid/view/ViewStructure;->setLongClickable(Z)V

    goto :goto_2

    :cond_d
    sget-object v12, LJP1;->w:LXP1;

    invoke-static {v13, v12}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_e

    invoke-virtual {v0, v11}, Landroid/view/ViewStructure;->setFocusable(Z)V

    goto :goto_2

    :cond_e
    sget-object v11, LJP1;->k:LXP1;

    invoke-static {v13, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_10

    const/16 v20, 0x1

    goto :goto_2

    :cond_f
    move/from16 v35, v11

    :cond_10
    :goto_2
    shr-long v7, v7, v35

    add-int/lit8 v10, v10, 0x1

    move/from16 v11, v35

    goto/16 :goto_1

    :cond_11
    move v7, v11

    if-ne v9, v7, :cond_14

    :cond_12
    if-eq v5, v4, :cond_14

    add-int/lit8 v5, v5, 0x1

    const/16 v11, 0x8

    goto/16 :goto_0

    :cond_13
    const-wide/16 v18, 0xff

    const/16 v30, 0x7

    const-wide v32, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    const/4 v6, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x1

    const/16 v29, 0x0

    :cond_14
    move-object/from16 v2, v21

    move-object/from16 v3, v22

    move-object/from16 v4, v23

    move-object/from16 v5, v26

    move/from16 v11, v28

    goto :goto_3

    :cond_15
    move/from16 v31, v8

    const-wide/16 v16, 0x80

    const-wide/16 v18, 0xff

    const/16 v30, 0x7

    const-wide v32, -0x7f7f7f7f7f7f7f80L    # -2.937446524422997E-306

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v11, 0x1

    const/16 v20, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v27, 0x0

    const/16 v29, 0x0

    :goto_3
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v7

    if-eqz v7, :cond_19

    iget-boolean v8, v7, LKP1;->c:Z

    if-eqz v8, :cond_19

    iget-boolean v8, v7, LKP1;->d:Z

    if-eqz v8, :cond_16

    goto :goto_5

    :cond_16
    invoke-virtual {v7}, LKP1;->b()LKP1;

    move-result-object v7

    new-instance v8, LE31;

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildrenInfo()Ljava/util/List;

    move-result-object v9

    invoke-interface {v9}, Ljava/util/List;->size()I

    move-result v9

    invoke-direct {v8, v9}, LE31;-><init>(I)V

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildrenInfo()Ljava/util/List;

    move-result-object v9

    invoke-virtual {v8, v9}, LE31;->c(Ljava/util/List;)V

    :cond_17
    :goto_4
    invoke-virtual {v8}, LE31;->i()Z

    move-result v9

    if-eqz v9, :cond_19

    iget v9, v8, LE31;->b:I

    const/16 v36, 0x1

    add-int/lit8 v9, v9, -0x1

    invoke-virtual {v8, v9}, LE31;->k(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v9}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v10

    if-eqz v10, :cond_17

    iget-boolean v12, v10, LKP1;->c:Z

    if-eqz v12, :cond_18

    goto :goto_4

    :cond_18
    invoke-virtual {v7, v10}, LKP1;->f(LKP1;)V

    iget-boolean v10, v10, LKP1;->d:Z

    if-nez v10, :cond_17

    invoke-virtual {v9}, Landroidx/compose/ui/node/LayoutNode;->getChildrenInfo()Ljava/util/List;

    move-result-object v9

    invoke-virtual {v8, v9}, LE31;->c(Ljava/util/List;)V

    goto :goto_4

    :cond_19
    :goto_5
    if-eqz v7, :cond_1f

    iget-object v7, v7, LKP1;->a:LO31;

    if-eqz v7, :cond_1f

    iget-object v8, v7, LO31;->b:[Ljava/lang/Object;

    iget-object v9, v7, LO31;->c:[Ljava/lang/Object;

    iget-object v7, v7, LO31;->a:[J

    array-length v10, v7

    add-int/lit8 v10, v10, -0x2

    if-ltz v10, :cond_1f

    const/4 v12, 0x0

    const/4 v13, 0x0

    :goto_6
    aget-wide v14, v7, v12

    move-object/from16 v22, v7

    move-object/from16 v21, v8

    not-long v7, v14

    shl-long v7, v7, v30

    and-long/2addr v7, v14

    and-long v7, v7, v32

    cmp-long v7, v7, v32

    if-eqz v7, :cond_1e

    sub-int v7, v12, v10

    not-int v7, v7

    ushr-int/lit8 v7, v7, 0x1f

    const/16 v35, 0x8

    rsub-int/lit8 v7, v7, 0x8

    const/4 v8, 0x0

    :goto_7
    if-ge v8, v7, :cond_1d

    and-long v37, v14, v18

    cmp-long v23, v37, v16

    if-gez v23, :cond_1c

    shl-int/lit8 v23, v12, 0x3

    add-int v23, v23, v8

    aget-object v26, v21, v23

    move/from16 v28, v8

    aget-object v8, v9, v23

    move-object/from16 v23, v9

    move-object/from16 v9, v26

    check-cast v9, LXP1;

    move/from16 v26, v11

    sget-object v11, LUP1;->i:LXP1;

    invoke-static {v9, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_1a

    const/4 v11, 0x0

    invoke-virtual {v0, v11}, Landroid/view/ViewStructure;->setEnabled(Z)V

    goto :goto_8

    :cond_1a
    sget-object v11, LUP1;->B:LXP1;

    invoke-static {v9, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_1b

    const-string v9, "null cannot be cast to non-null type kotlin.collections.List<androidx.compose.ui.text.AnnotatedString>"

    invoke-static {v8, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v13, v8

    check-cast v13, Ljava/util/List;

    :cond_1b
    :goto_8
    const/16 v8, 0x8

    goto :goto_9

    :cond_1c
    move/from16 v28, v8

    move-object/from16 v23, v9

    move/from16 v26, v11

    goto :goto_8

    :goto_9
    shr-long/2addr v14, v8

    add-int/lit8 v9, v28, 0x1

    move v8, v9

    move-object/from16 v9, v23

    move/from16 v11, v26

    goto :goto_7

    :cond_1d
    move-object/from16 v23, v9

    move/from16 v26, v11

    const/16 v8, 0x8

    if-ne v7, v8, :cond_20

    goto :goto_a

    :cond_1e
    move-object/from16 v23, v9

    move/from16 v26, v11

    const/16 v8, 0x8

    :goto_a
    if-eq v12, v10, :cond_20

    add-int/lit8 v12, v12, 0x1

    move-object/from16 v8, v21

    move-object/from16 v7, v22

    move-object/from16 v9, v23

    move/from16 v11, v26

    goto :goto_6

    :cond_1f
    move/from16 v26, v11

    const/4 v13, 0x0

    :cond_20
    iget v7, v1, Landroidx/compose/ui/node/LayoutNode;->b:I

    invoke-static {v7}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v8

    if-nez v8, :cond_21

    const/4 v7, 0x0

    :cond_21
    if-eqz v7, :cond_22

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    :goto_b
    move-object/from16 v8, p2

    goto :goto_c

    :cond_22
    const/4 v7, -0x1

    goto :goto_b

    :goto_c
    invoke-virtual {v0, v8, v7}, Landroid/view/ViewStructure;->setAutofillId(Landroid/view/autofill/AutofillId;I)V

    move-object/from16 v8, p3

    const/4 v9, 0x0

    invoke-virtual {v0, v7, v8, v9, v9}, Landroid/view/ViewStructure;->setId(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v6, :cond_23

    iget v6, v6, LT8;->a:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    goto :goto_d

    :cond_23
    if-eqz v20, :cond_24

    const/16 v36, 0x1

    invoke-static/range {v36 .. v36}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    goto :goto_d

    :cond_24
    if-eqz v2, :cond_25

    invoke-static/range {v31 .. v31}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    goto :goto_d

    :cond_25
    move-object v12, v9

    :goto_d
    if-eqz v12, :cond_26

    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    move-result v6

    invoke-virtual {v0, v6}, Landroid/view/ViewStructure;->setAutofillType(I)V

    :cond_26
    if-eqz v3, :cond_27

    iget-object v3, v3, Lwd;->b:Ljava/lang/String;

    invoke-static {v3}, Landroid/view/autofill/AutofillValue;->forText(Ljava/lang/CharSequence;)Landroid/view/autofill/AutofillValue;

    move-result-object v3

    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setAutofillValue(Landroid/view/autofill/AutofillValue;)V

    :cond_27
    if-eqz v4, :cond_28

    iget-object v3, v4, Ly9;->a:Landroid/view/autofill/AutofillValue;

    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setAutofillValue(Landroid/view/autofill/AutofillValue;)V

    :cond_28
    if-eqz v24, :cond_29

    invoke-static/range {v24 .. v24}, Ls81;->C(LiF;)[Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_29

    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setAutofillHints([Ljava/lang/String;)V

    :cond_29
    move-object/from16 v3, p4

    iget-object v3, v3, LkE1;->a:LH9;

    iget v4, v1, Landroidx/compose/ui/node/LayoutNode;->b:I

    new-instance v6, Lbe0;

    const/4 v11, 0x1

    invoke-direct {v6, v0, v11}, Lbe0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v3, v4, v6}, LH9;->y(ILIe0;)V

    if-eqz v25, :cond_2a

    invoke-virtual/range {v25 .. v25}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setSelected(Z)V

    :cond_2a
    const/4 v3, 0x4

    if-eqz v2, :cond_2c

    invoke-virtual {v0, v11}, Landroid/view/ViewStructure;->setCheckable(Z)V

    sget-object v4, Lkc2;->a:Lkc2;

    if-ne v2, v4, :cond_2b

    const/4 v2, 0x1

    goto :goto_e

    :cond_2b
    const/4 v2, 0x0

    :goto_e
    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setChecked(Z)V

    goto :goto_10

    :cond_2c
    if-eqz v25, :cond_2f

    if-nez v5, :cond_2e

    :cond_2d
    const/4 v11, 0x1

    goto :goto_f

    :cond_2e
    iget v2, v5, LqJ1;->a:I

    if-ne v2, v3, :cond_2d

    goto :goto_10

    :goto_f
    invoke-virtual {v0, v11}, Landroid/view/ViewStructure;->setCheckable(Z)V

    invoke-virtual/range {v25 .. v25}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v0, v2}, Landroid/view/ViewStructure;->setChecked(Z)V

    :cond_2f
    :goto_10
    sget-object v2, LiF;->a:LgF;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LgF;->c:LU8;

    invoke-static {v2}, Ls81;->C(LiF;)[Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lli;->v0([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    if-eqz v24, :cond_31

    invoke-static/range {v24 .. v24}, Ls81;->C(LiF;)[Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_31

    invoke-static {v4, v2}, Lli;->d0([Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    const/4 v11, 0x1

    if-ne v2, v11, :cond_30

    move v2, v11

    goto :goto_12

    :cond_30
    :goto_11
    const/4 v2, 0x0

    goto :goto_12

    :cond_31
    const/4 v11, 0x1

    goto :goto_11

    :goto_12
    if-nez v27, :cond_33

    if-eqz v2, :cond_32

    goto :goto_13

    :cond_32
    const/4 v2, 0x0

    goto :goto_14

    :cond_33
    :goto_13
    move v2, v11

    :goto_14
    if-nez v2, :cond_35

    if-eqz v26, :cond_34

    goto :goto_15

    :cond_34
    const/4 v14, 0x0

    goto :goto_16

    :cond_35
    :goto_15
    move v14, v11

    :goto_16
    invoke-virtual {v0, v14}, Landroid/view/ViewStructure;->setDataIsSensitive(Z)V

    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object v4

    invoke-virtual {v4}, Lk91;->c1()Z

    move-result v4

    if-eqz v4, :cond_36

    goto :goto_17

    :cond_36
    const/4 v3, 0x0

    :goto_17
    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setVisibility(I)V

    if-eqz v13, :cond_38

    move-object v3, v13

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const-string v4, ""

    const/4 v6, 0x0

    :goto_18
    if-ge v6, v3, :cond_37

    invoke-interface {v13, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lwd;

    invoke-static {v4}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    iget-object v7, v7, Lwd;->b:Ljava/lang/String;

    const/16 v8, 0xa

    invoke-static {v4, v7, v8}, LGD0;->m(Ljava/lang/StringBuilder;Ljava/lang/String;C)Ljava/lang/String;

    move-result-object v4

    add-int/lit8 v6, v6, 0x1

    goto :goto_18

    :cond_37
    invoke-virtual {v0, v4}, Landroid/view/ViewStructure;->setText(Ljava/lang/CharSequence;)V

    const-string v3, "android.widget.TextView"

    invoke-virtual {v0, v3}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    :cond_38
    invoke-virtual {v1}, Landroidx/compose/ui/node/LayoutNode;->getChildrenInfo()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_39

    if-eqz v5, :cond_39

    iget v1, v5, LqJ1;->a:I

    invoke-static {v1}, Laz0;->I(I)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_39

    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    :cond_39
    if-eqz v20, :cond_3b

    const-string v1, "android.widget.EditText"

    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setClassName(Ljava/lang/String;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v1, v3, :cond_3a

    if-eqz v29, :cond_3a

    invoke-virtual/range {v29 .. v29}, Ljava/lang/Number;->intValue()I

    move-result v1

    invoke-static {v0, v1}, LP2;->p(Landroid/view/ViewStructure;I)V

    :cond_3a
    if-eqz v2, :cond_3b

    const/16 v1, 0x81

    invoke-virtual {v0, v1}, Landroid/view/ViewStructure;->setInputType(I)V

    :cond_3b
    return-void
.end method

.method public static final l0(LRt1;Lq41;)LcH0;
    .locals 5

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "strings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget v0, p0, LRt1;->c:I

    invoke-static {p1, v0}, LIK1;->c0(Lq41;I)Ljava/lang/String;

    move-result-object v0

    iget-object p0, p0, LRt1;->d:Ljava/util/List;

    const-string v1, "getArgumentList(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_0
    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LPt1;

    iget-object v3, v2, LPt1;->d:LOt1;

    const-string v4, "getValue(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v3, p1}, LIK1;->m0(LOt1;Lq41;)LwH0;

    move-result-object v3

    if-eqz v3, :cond_1

    iget v2, v2, LPt1;->c:I

    invoke-interface {p1, v2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v2

    new-instance v4, Lkotlin/Pair;

    invoke-direct {v4, v2, v3}, Lkotlin/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    const/4 v4, 0x0

    :goto_1
    if-eqz v4, :cond_0

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    invoke-static {v1}, LfW0;->t0(Ljava/util/ArrayList;)Ljava/util/Map;

    move-result-object p0

    new-instance p1, LcH0;

    invoke-direct {p1, v0, p0}, LcH0;-><init>(Ljava/lang/String;Ljava/util/Map;)V

    return-object p1
.end method

.method public static final m0(LOt1;Lq41;)LwH0;
    .locals 6

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "strings"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v0, LT80;->P:LQ80;

    iget v1, p0, LOt1;->m:I

    invoke-virtual {v0, v1}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, -0x1

    if-eqz v0, :cond_5

    iget-object p1, p0, LOt1;->c:LNt1;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    sget-object v0, LiD1;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget v2, v0, p1

    :goto_0
    if-eq v2, v1, :cond_4

    const/4 p1, 0x2

    if-eq v2, p1, :cond_3

    const/4 p1, 0x3

    if-eq v2, p1, :cond_2

    const/4 p1, 0x4

    if-ne v2, p1, :cond_1

    new-instance p1, LuH0;

    iget-wide v0, p0, LOt1;->d:J

    invoke-direct {p1, v0, v1}, LuH0;-><init>(J)V

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Cannot read value of unsigned type: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p0, p0, LOt1;->c:LNt1;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, LtH0;

    iget-wide v0, p0, LOt1;->d:J

    long-to-int p0, v0

    invoke-direct {p1, p0}, LtH0;-><init>(I)V

    return-object p1

    :cond_3
    new-instance p1, LvH0;

    iget-wide v0, p0, LOt1;->d:J

    long-to-int p0, v0

    int-to-short p0, p0

    invoke-direct {p1, p0}, LvH0;-><init>(S)V

    return-object p1

    :cond_4
    new-instance p1, LsH0;

    iget-wide v0, p0, LOt1;->d:J

    long-to-int p0, v0

    int-to-byte p0, p0

    invoke-direct {p1, p0}, LsH0;-><init>(B)V

    return-object p1

    :cond_5
    iget-object v0, p0, LOt1;->c:LNt1;

    if-nez v0, :cond_6

    goto :goto_1

    :cond_6
    sget-object v2, LiD1;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v2, v2, v0

    :goto_1
    packed-switch v2, :pswitch_data_0

    :pswitch_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :pswitch_1
    iget-object p0, p0, LOt1;->k:Ljava/util/List;

    const-string v0, "getArrayElementList(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_7
    :goto_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_8

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LOt1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1, p1}, LIK1;->m0(LOt1;Lq41;)LwH0;

    move-result-object v1

    if-eqz v1, :cond_7

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_8
    new-instance p0, LfH0;

    invoke-direct {p0, v0}, LfH0;-><init>(Ljava/util/ArrayList;)V

    return-object p0

    :pswitch_2
    new-instance v0, LdH0;

    iget-object p0, p0, LOt1;->j:LRt1;

    const-string v1, "getAnnotation(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, p1}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object p0

    invoke-direct {v0, p0}, LdH0;-><init>(LcH0;)V

    return-object v0

    :pswitch_3
    new-instance v0, LkH0;

    iget v1, p0, LOt1;->h:I

    invoke-static {p1, v1}, LIK1;->c0(Lq41;I)Ljava/lang/String;

    move-result-object v1

    iget p0, p0, LOt1;->i:I

    invoke-interface {p1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, v1, p0}, LkH0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    :pswitch_4
    iget v0, p0, LOt1;->h:I

    invoke-static {p1, v0}, LIK1;->c0(Lq41;I)Ljava/lang/String;

    move-result-object p1

    iget p0, p0, LOt1;->l:I

    if-nez p0, :cond_9

    new-instance p0, LnH0;

    invoke-direct {p0, p1}, LnH0;-><init>(Ljava/lang/String;)V

    return-object p0

    :cond_9
    new-instance v0, LeH0;

    invoke-direct {v0, p1, p0}, LeH0;-><init>(Ljava/lang/String;I)V

    return-object v0

    :pswitch_5
    new-instance v0, LrH0;

    iget p0, p0, LOt1;->g:I

    invoke-interface {p1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, LrH0;-><init>(Ljava/lang/String;)V

    return-object v0

    :pswitch_6
    new-instance p1, LgH0;

    iget-wide v2, p0, LOt1;->d:J

    const-wide/16 v4, 0x0

    cmp-long p0, v2, v4

    if-eqz p0, :cond_a

    goto :goto_3

    :cond_a
    const/4 v1, 0x0

    :goto_3
    invoke-direct {p1, v1}, LgH0;-><init>(Z)V

    return-object p1

    :pswitch_7
    new-instance p1, LjH0;

    iget-wide v0, p0, LOt1;->f:D

    invoke-direct {p1, v0, v1}, LjH0;-><init>(D)V

    return-object p1

    :pswitch_8
    new-instance p1, LlH0;

    iget p0, p0, LOt1;->e:F

    invoke-direct {p1, p0}, LlH0;-><init>(F)V

    return-object p1

    :pswitch_9
    new-instance p1, LiH0;

    iget-wide v0, p0, LOt1;->d:J

    long-to-int p0, v0

    int-to-char p0, p0

    invoke-direct {p1, p0}, LiH0;-><init>(C)V

    return-object p1

    :pswitch_a
    new-instance p1, LpH0;

    iget-wide v0, p0, LOt1;->d:J

    invoke-direct {p1, v0, v1}, LpH0;-><init>(J)V

    return-object p1

    :pswitch_b
    new-instance p1, LmH0;

    iget-wide v0, p0, LOt1;->d:J

    long-to-int p0, v0

    invoke-direct {p1, p0}, LmH0;-><init>(I)V

    return-object p1

    :pswitch_c
    new-instance p1, LqH0;

    iget-wide v0, p0, LOt1;->d:J

    long-to-int p0, v0

    int-to-short p0, p0

    invoke-direct {p1, p0}, LqH0;-><init>(S)V

    return-object p1

    :pswitch_d
    new-instance p1, LhH0;

    iget-wide v0, p0, LOt1;->d:J

    long-to-int p0, v0

    int-to-byte p0, p0

    invoke-direct {p1, p0}, LhH0;-><init>(B)V

    return-object p1

    :pswitch_e
    const/4 p0, 0x0

    return-object p0

    :pswitch_data_0
    .packed-switch -0x1
        :pswitch_e
        :pswitch_0
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method

.method public static final n0(Ljava/io/InputStream;IZ)I
    .locals 4

    const/4 v0, 0x0

    move v1, v0

    :goto_0
    if-ge v0, p1, :cond_2

    invoke-virtual {p0}, Ljava/io/InputStream;->read()I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_1

    if-eqz p2, :cond_0

    and-int/lit16 v2, v2, 0xff

    mul-int/lit8 v3, v0, 0x8

    shl-int/2addr v2, v3

    :goto_1
    or-int/2addr v1, v2

    goto :goto_2

    :cond_0
    shl-int/lit8 v1, v1, 0x8

    and-int/lit16 v2, v2, 0xff

    goto :goto_1

    :goto_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/io/IOException;

    const-string p1, "no more bytes"

    invoke-direct {p0, p1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    return v1
.end method

.method public static synthetic o0(Lmn0;Ljava/lang/String;)V
    .locals 1

    const-string v0, "NORMAL"

    check-cast p0, Lc11;

    invoke-virtual {p0, p1, v0}, Lc11;->k(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static final p0(LJQ;)V
    .locals 4

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    iget-boolean v0, p0, Landroidx/compose/ui/node/LayoutNode;->u:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object v0

    check-cast v0, Landroidx/compose/ui/platform/AndroidComposeView;

    iget-object v0, v0, Landroidx/compose/ui/platform/AndroidComposeView;->L:La8;

    if-eqz v0, :cond_1

    iget-object v1, v0, La8;->d:LkE1;

    iget-object v1, v1, LkE1;->a:LH9;

    iget v2, p0, Landroidx/compose/ui/node/LayoutNode;->b:I

    new-instance v3, LZ7;

    invoke-direct {v3, v0, p0}, LZ7;-><init>(La8;Landroidx/compose/ui/node/LayoutNode;)V

    invoke-virtual {v1, v2, v3}, LH9;->y(ILIe0;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public static final q0(LJQ;I)Lk91;
    .locals 2

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lk91;->U0()Lg11;

    move-result-object v1

    if-eq v1, p0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {p1}, Lm91;->h(I)Z

    move-result p0

    if-eqz p0, :cond_1

    iget-object p0, v0, Lk91;->p:Lk91;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p0

    :cond_1
    :goto_0
    return-object v0
.end method

.method public static final r0(LJQ;)Lk91;
    .locals 1

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Cannot get LayoutCoordinates, Modifier.Node is not attached."

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x2

    invoke-static {p0, v0}, LIK1;->q0(LJQ;I)Lk91;

    move-result-object p0

    invoke-virtual {p0}, Lk91;->k()Z

    move-result v0

    if-nez v0, :cond_1

    const-string v0, "LayoutCoordinates is not attached."

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_1
    return-object p0
.end method

.method public static final s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;
    .locals 0

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object p0

    invoke-virtual {p0}, Lg11;->getCoordinator$ui()Lk91;

    move-result-object p0

    if-eqz p0, :cond_0

    iget-object p0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    return-object p0

    :cond_0
    const-string p0, "Cannot obtain node coordinator. Is the Modifier.Node attached?"

    invoke-static {p0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p0

    throw p0
.end method

.method public static final t0(LJQ;)LJj1;
    .locals 0

    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->o:LJj1;

    if-eqz p0, :cond_0

    return-object p0

    :cond_0
    const-string p0, "This node does not have an owner."

    invoke-static {p0}, LLz;->q(Ljava/lang/String;)Lkotlin/KotlinNothingValueException;

    move-result-object p0

    throw p0
.end method

.method public static final u0(LiE1;)LCx0;
    .locals 4

    new-instance v0, LCx0;

    iget v1, p0, LiE1;->a:F

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    iget v2, p0, LiE1;->b:F

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    iget v3, p0, LiE1;->c:F

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    iget p0, p0, LiE1;->d:F

    invoke-static {p0}, Ljava/lang/Math;->round(F)I

    move-result p0

    invoke-direct {v0, v1, v2, v3, p0}, LCx0;-><init>(IIII)V

    return-object v0
.end method

.method public static final v0(Ljava/util/Set;Ljava/lang/Enum;Ljava/lang/Enum;Ljava/lang/Enum;Z)Ljava/lang/Object;
    .locals 1

    if-eqz p4, :cond_4

    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p4

    const/4 v0, 0x0

    if-eqz p4, :cond_0

    move-object p0, p1

    goto :goto_0

    :cond_0
    invoke-interface {p0, p2}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_1

    move-object p0, p2

    goto :goto_0

    :cond_1
    move-object p0, v0

    :goto_0
    invoke-static {p0, p1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-static {p3, p2}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    return-object v0

    :cond_2
    if-nez p3, :cond_3

    return-object p0

    :cond_3
    return-object p3

    :cond_4
    if-eqz p3, :cond_5

    invoke-static {p0, p3}, LlS1;->u0(Ljava/util/Set;Ljava/lang/Object;)Ljava/util/LinkedHashSet;

    move-result-object p0

    invoke-static {p0}, Ltz;->y1(Ljava/lang/Iterable;)Ljava/util/Set;

    move-result-object p0

    :cond_5
    check-cast p0, Ljava/lang/Iterable;

    invoke-static {p0}, Ltz;->k1(Ljava/lang/Iterable;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public static w0(Lh11;FLAS1;)Lh11;
    .locals 10

    const/4 v0, 0x0

    int-to-float v1, v0

    invoke-static {p1, v1}, LGV;->a(FF)I

    move-result v1

    if-lez v1, :cond_0

    const/4 v1, 0x1

    move v5, v1

    goto :goto_0

    :cond_0
    move v5, v0

    :goto_0
    sget-wide v6, Lwi0;->a:J

    int-to-float v0, v0

    invoke-static {p1, v0}, LGV;->a(FF)I

    move-result v0

    if-gtz v0, :cond_2

    if-eqz v5, :cond_1

    goto :goto_1

    :cond_1
    return-object p0

    :cond_2
    :goto_1
    new-instance v2, LtS1;

    move-wide v8, v6

    move v3, p1

    move-object v4, p2

    invoke-direct/range {v2 .. v9}, LtS1;-><init>(FLAS1;ZJJ)V

    invoke-interface {p0, v2}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static x0(Lp50;ZZ)LoX1;
    .locals 25

    move-object/from16 v0, p0

    move/from16 v1, p2

    invoke-interface {v0}, Lp50;->getLength()J

    move-result-wide v2

    const-wide/16 v4, -0x1

    cmp-long v6, v2, v4

    const-wide/16 v7, 0x1000

    if-eqz v6, :cond_1

    cmp-long v9, v2, v7

    if-lez v9, :cond_0

    goto :goto_0

    :cond_0
    move-wide v7, v2

    :cond_1
    :goto_0
    long-to-int v7, v7

    new-instance v8, Landroidx/media3/common/util/ParsableByteArray;

    const/16 v9, 0x40

    invoke-direct {v8, v9}, Landroidx/media3/common/util/ParsableByteArray;-><init>(I)V

    const/4 v9, 0x0

    move v10, v9

    move v11, v10

    :goto_1
    if-ge v10, v7, :cond_2

    const/16 v13, 0x8

    invoke-virtual {v8, v13}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v14

    const/4 v15, 0x1

    invoke-interface {v0, v14, v9, v13, v15}, Lp50;->a([BIIZ)Z

    move-result v14

    if-nez v14, :cond_3

    :cond_2
    move v4, v9

    const/16 v22, 0x0

    goto/16 :goto_8

    :cond_3
    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readUnsignedInt()J

    move-result-wide v16

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v14

    const-wide/16 v18, 0x1

    cmp-long v18, v16, v18

    if-nez v18, :cond_4

    move-wide/from16 v18, v4

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v4

    invoke-interface {v0, v13, v4, v13}, Lp50;->d(I[BI)V

    const/16 v4, 0x10

    invoke-virtual {v8, v4}, Landroidx/media3/common/util/ParsableByteArray;->setLimit(I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readLong()J

    move-result-wide v16

    move/from16 v21, v10

    :goto_2
    move-wide/from16 v9, v16

    const/4 v5, 0x0

    goto :goto_4

    :cond_4
    move-wide/from16 v18, v4

    const-wide/16 v4, 0x0

    cmp-long v4, v16, v4

    if-nez v4, :cond_5

    invoke-interface {v0}, Lp50;->getLength()J

    move-result-wide v4

    cmp-long v20, v4, v18

    if-eqz v20, :cond_5

    invoke-interface {v0}, Lp50;->e()J

    move-result-wide v16

    sub-long v4, v4, v16

    move/from16 v21, v10

    int-to-long v9, v13

    add-long v16, v4, v9

    :goto_3
    move v4, v13

    goto :goto_2

    :cond_5
    move/from16 v21, v10

    goto :goto_3

    :goto_4
    int-to-long v12, v4

    cmp-long v17, v9, v12

    move-object/from16 v22, v5

    const/16 v5, 0xc

    if-gez v17, :cond_6

    new-instance v0, LX81;

    invoke-direct {v0, v5}, LX81;-><init>(I)V

    return-object v0

    :cond_6
    add-int v4, v21, v4

    const v15, 0x6d6f6f76

    if-ne v14, v15, :cond_8

    long-to-int v5, v9

    add-int/2addr v7, v5

    if-eqz v6, :cond_7

    int-to-long v9, v7

    cmp-long v5, v9, v2

    if-lez v5, :cond_7

    long-to-int v7, v2

    :cond_7
    move v10, v4

    move-wide/from16 v4, v18

    const/4 v9, 0x0

    goto/16 :goto_1

    :cond_8
    const v15, 0x6d6f6f66

    if-eq v14, v15, :cond_15

    const v15, 0x6d766578

    if-ne v14, v15, :cond_9

    goto/16 :goto_7

    :cond_9
    const v15, 0x6d646174

    if-ne v14, v15, :cond_a

    const/4 v11, 0x1

    :cond_a
    move v15, v6

    int-to-long v5, v4

    add-long/2addr v5, v9

    sub-long/2addr v5, v12

    move-wide/from16 v23, v2

    int-to-long v2, v7

    cmp-long v2, v5, v2

    if-ltz v2, :cond_b

    const/4 v9, 0x0

    goto/16 :goto_9

    :cond_b
    sub-long/2addr v9, v12

    long-to-int v2, v9

    add-int v10, v4, v2

    const v3, 0x66747970

    if-ne v14, v3, :cond_13

    const/16 v3, 0x8

    if-ge v2, v3, :cond_c

    new-instance v0, LX81;

    const/16 v1, 0xc

    invoke-direct {v0, v1}, LX81;-><init>(I)V

    return-object v0

    :cond_c
    invoke-virtual {v8, v2}, Landroidx/media3/common/util/ParsableByteArray;->reset(I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->getData()[B

    move-result-object v3

    const/4 v4, 0x0

    invoke-interface {v0, v4, v3, v2}, Lp50;->d(I[BI)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v2

    invoke-static {v2, v1}, LIK1;->i0(IZ)Z

    move-result v2

    if-eqz v2, :cond_d

    const/4 v11, 0x1

    :cond_d
    const/4 v2, 0x4

    invoke-virtual {v8, v2}, Landroidx/media3/common/util/ParsableByteArray;->skipBytes(I)V

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->bytesLeft()I

    move-result v3

    div-int/2addr v3, v2

    if-nez v11, :cond_f

    if-lez v3, :cond_f

    new-array v12, v3, [I

    move v2, v4

    :goto_5
    if-ge v2, v3, :cond_10

    invoke-virtual {v8}, Landroidx/media3/common/util/ParsableByteArray;->readInt()I

    move-result v5

    aput v5, v12, v2

    invoke-static {v5, v1}, LIK1;->i0(IZ)Z

    move-result v5

    if-eqz v5, :cond_e

    const/4 v11, 0x1

    goto :goto_6

    :cond_e
    add-int/lit8 v2, v2, 0x1

    goto :goto_5

    :cond_f
    move-object/from16 v12, v22

    :cond_10
    :goto_6
    if-nez v11, :cond_14

    new-instance v0, Lf91;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    if-eqz v12, :cond_12

    sget v1, Lhs0;->c:I

    array-length v1, v12

    if-nez v1, :cond_11

    return-object v0

    :cond_11
    new-instance v1, Lhs0;

    array-length v2, v12

    invoke-static {v12, v2}, Ljava/util/Arrays;->copyOf([II)[I

    move-result-object v2

    invoke-direct {v1, v2}, Lhs0;-><init>([I)V

    return-object v0

    :cond_12
    sget v1, Lhs0;->c:I

    return-object v0

    :cond_13
    const/4 v4, 0x0

    if-eqz v2, :cond_14

    invoke-interface {v0, v2}, Lp50;->f(I)V

    :cond_14
    move v9, v4

    move v6, v15

    move-wide/from16 v4, v18

    move-wide/from16 v2, v23

    goto/16 :goto_1

    :cond_15
    :goto_7
    const/4 v9, 0x1

    goto :goto_9

    :goto_8
    move v9, v4

    :goto_9
    if-nez v11, :cond_16

    sget-object v0, LZ81;->i:LZ81;

    return-object v0

    :cond_16
    move/from16 v0, p1

    if-eq v0, v9, :cond_18

    if-eqz v9, :cond_17

    sget-object v0, LU81;->f:LU81;

    return-object v0

    :cond_17
    sget-object v0, LU81;->g:LU81;

    return-object v0

    :cond_18
    return-object v22
.end method

.method public static y0(I[BI)J
    .locals 6

    const-wide/16 v0, 0x0

    :goto_0
    if-ge p0, p2, :cond_0

    const/16 v2, 0x8

    shl-long/2addr v0, v2

    aget-byte v2, p1, p0

    int-to-long v2, v2

    const-wide/16 v4, 0xff

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    add-int/lit8 p0, p0, 0x1

    goto :goto_0

    :cond_0
    return-wide v0
.end method

.method public static z0(Ljava/io/File;Lu70;)V
    .locals 5

    invoke-interface {p1, p0}, Lu70;->h(Ljava/io/File;)V

    invoke-virtual {p0}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {v3}, Ljava/io/File;->isDirectory()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-static {v3, p1}, LIK1;->z0(Ljava/io/File;Lu70;)V

    goto :goto_1

    :cond_0
    invoke-interface {p1, v3}, Lu70;->f(Ljava/io/File;)V

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    invoke-interface {p1, p0}, Lu70;->d(Ljava/io/File;)V

    return-void
.end method


# virtual methods
.method public A(C)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public B(IILAQ1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p3, p1}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p2}, LIK1;->D(I)V

    return-void
.end method

.method public C(LOr1;IC)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3}, LIK1;->A(C)V

    return-void
.end method

.method public D(I)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public E(Ljava/lang/String;)V
    .locals 1

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public F(LAQ1;IF)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3}, LIK1;->z(F)V

    return-void
.end method

.method public abstract Q()Ljava/lang/String;
.end method

.method public Y(LAQ1;I)V
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public Z(Ljava/lang/Object;)V
    .locals 3

    const-string v0, "value"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lkotlinx/serialization/SerializationException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Non-serializable "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    sget-object v2, LIF1;->a:LJF1;

    invoke-virtual {v2, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " is not supported by "

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {v2, p1}, LJF1;->b(Ljava/lang/Class;)LXD0;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " encoder"

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public b(LAQ1;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public c(LAQ1;)LlC;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public e(LAQ1;)Z
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x1

    return p1
.end method

.method public f(D)V
    .locals 0

    invoke-static {p1, p2}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public g(LAQ1;IJ)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3, p4}, LIK1;->r(J)V

    return-void
.end method

.method public h(B)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public i(LAQ1;)LI00;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p0
.end method

.method public j(LAQ1;IZ)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3}, LIK1;->x(Z)V

    return-void
.end method

.method public k(LAQ1;ILyF0;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serializer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3, p4}, LIK1;->v(LyF0;Ljava/lang/Object;)V

    return-void
.end method

.method public l(LAQ1;ID)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3, p4}, LIK1;->f(D)V

    return-void
.end method

.method public m(LOr1;IB)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3}, LIK1;->h(B)V

    return-void
.end method

.method public n(LAQ1;I)V
    .locals 1

    const-string v0, "enumDescriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public o(LOr1;IS)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3}, LIK1;->w(S)V

    return-void
.end method

.method public p(LAQ1;ILjava/lang/String;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "value"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p0, p3}, LIK1;->E(Ljava/lang/String;)V

    return-void
.end method

.method public q(LAQ1;ILyF0;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "serializer"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-static {p0, p3, p4}, LyB2;->q(LI00;LyF0;Ljava/lang/Object;)V

    return-void
.end method

.method public r(J)V
    .locals 0

    invoke-static {p1, p2}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public s(LOr1;I)LI00;
    .locals 1

    const-string v0, "descriptor"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0, p1, p2}, LIK1;->Y(LAQ1;I)V

    invoke-virtual {p1, p2}, LiP0;->h(I)LAQ1;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->i(LAQ1;)LI00;

    move-result-object p1

    return-object p1
.end method

.method public t(LAQ1;I)LlC;
    .locals 0

    const-string p2, "descriptor"

    invoke-static {p1, p2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0, p1}, LI00;->c(LAQ1;)LlC;

    move-result-object p1

    return-object p1
.end method

.method public u()V
    .locals 2

    new-instance v0, Lkotlinx/serialization/SerializationException;

    const-string v1, "\'null\' is not supported by default"

    invoke-direct {v0, v1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public v(LyF0;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "serializer"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p1, p0, p2}, LyF0;->serialize(LI00;Ljava/lang/Object;)V

    return-void
.end method

.method public w(S)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public x(Z)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method

.method public z(F)V
    .locals 0

    invoke-static {p1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p1

    invoke-virtual {p0, p1}, LIK1;->Z(Ljava/lang/Object;)V

    return-void
.end method
