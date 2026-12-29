.class public abstract LVi1;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:J


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const-wide v0, 0xb22a2a2aL

    invoke-static {v0, v1}, LyB2;->f(J)J

    move-result-wide v0

    sput-wide v0, LVi1;->a:J

    return-void
.end method

.method public static final a(Lh11;Lvj1;Lnj1;IFLjava/lang/String;FZLXB;II)V
    .locals 39

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v9, p6

    move/from16 v0, p9

    const-string v1, "state"

    invoke-static {v2, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v2, Lvj1;->e:Ljava/lang/String;

    move-object/from16 v11, p8

    check-cast v11, LfC;

    const v7, -0x280ef5bd

    invoke-virtual {v11, v7}, LfC;->a0(I)LfC;

    or-int/lit8 v7, v0, 0x6

    invoke-virtual {v11, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/16 v8, 0x20

    goto :goto_0

    :cond_0
    const/16 v8, 0x10

    :goto_0
    or-int/2addr v7, v8

    and-int/lit16 v8, v0, 0x180

    if-nez v8, :cond_2

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    invoke-virtual {v11, v8}, LfC;->d(I)Z

    move-result v8

    if-eqz v8, :cond_1

    const/16 v8, 0x100

    goto :goto_1

    :cond_1
    const/16 v8, 0x80

    :goto_1
    or-int/2addr v7, v8

    :cond_2
    invoke-virtual {v11, v4}, LfC;->d(I)Z

    move-result v8

    if-eqz v8, :cond_3

    const/16 v8, 0x800

    goto :goto_2

    :cond_3
    const/16 v8, 0x400

    :goto_2
    or-int/2addr v7, v8

    invoke-virtual {v11, v5}, LfC;->c(F)Z

    move-result v8

    if-eqz v8, :cond_4

    const/16 v8, 0x4000

    goto :goto_3

    :cond_4
    const/16 v8, 0x2000

    :goto_3
    or-int/2addr v7, v8

    invoke-virtual {v11, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_5

    const/high16 v8, 0x20000

    goto :goto_4

    :cond_5
    const/high16 v8, 0x10000

    :goto_4
    or-int/2addr v7, v8

    invoke-virtual {v11, v9}, LfC;->c(F)Z

    move-result v8

    if-eqz v8, :cond_6

    const/high16 v8, 0x100000

    goto :goto_5

    :cond_6
    const/high16 v8, 0x80000

    :goto_5
    or-int/2addr v7, v8

    move/from16 v8, p10

    and-int/lit16 v13, v8, 0x80

    if-eqz v13, :cond_7

    const/high16 v14, 0xc00000

    or-int/2addr v7, v14

    move/from16 v14, p7

    :goto_6
    move/from16 v20, v7

    goto :goto_8

    :cond_7
    move/from16 v14, p7

    invoke-virtual {v11, v14}, LfC;->g(Z)Z

    move-result v15

    if-eqz v15, :cond_8

    const/high16 v15, 0x800000

    goto :goto_7

    :cond_8
    const/high16 v15, 0x400000

    :goto_7
    or-int/2addr v7, v15

    goto :goto_6

    :goto_8
    const v7, 0x492493

    and-int v7, v20, v7

    const v15, 0x492492

    move/from16 v16, v13

    const/4 v13, 0x0

    if-eq v7, v15, :cond_9

    const/4 v7, 0x1

    goto :goto_9

    :cond_9
    move v7, v13

    :goto_9
    and-int/lit8 v15, v20, 0x1

    invoke-virtual {v11, v15, v7}, LfC;->O(IZ)Z

    move-result v7

    if-eqz v7, :cond_33

    if-eqz v16, :cond_a

    move/from16 v21, v13

    goto :goto_a

    :cond_a
    move/from16 v21, p7

    :goto_a
    sget-object v7, LP8;->b:LD02;

    invoke-virtual {v11, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/content/Context;

    invoke-static {v11}, Lbz0;->V(LXB;)LN30;

    move-result-object v15

    if-eqz v21, :cond_b

    const v16, 0x3e3851ec    # 0.18f

    add-float v16, v5, v16

    move/from16 v14, v16

    goto :goto_b

    :cond_b
    move v14, v5

    :goto_b
    const/4 v12, 0x0

    const/high16 v10, 0x3f800000    # 1.0f

    invoke-static {v14, v12, v10}, Lfk0;->q(FFF)F

    move-result v14

    const/16 v10, 0x6e

    const/4 v12, 0x0

    const/4 v0, 0x6

    invoke-static {v10, v13, v12, v0}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v5

    const-string v0, "pillBackgroundAlpha"

    const/16 v10, 0xc30

    invoke-static {v14, v5, v0, v11, v10}, LYb;->a(FLaY;Ljava/lang/String;LXB;I)Ld02;

    move-result-object v0

    if-eqz v21, :cond_c

    const v5, 0x3f75c28f    # 0.96f

    :goto_c
    const/4 v10, 0x6

    const/16 v14, 0x6e

    goto :goto_d

    :cond_c
    const/high16 v5, 0x3f800000    # 1.0f

    goto :goto_c

    :goto_d
    invoke-static {v14, v13, v12, v10}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v10

    const-string v12, "pillScale"

    const/16 v14, 0xc30

    invoke-static {v5, v10, v12, v11, v14}, LYb;->a(FLaY;Ljava/lang/String;LXB;I)Ld02;

    move-result-object v5

    sget-wide v13, Li30;->b:J

    invoke-interface {v0}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    invoke-static {v0, v13, v14}, Lzz;->b(FJ)J

    move-result-wide v12

    int-to-float v0, v4

    const/high16 v14, 0x41300000    # 11.0f

    div-float v14, v0, v14

    const/high16 v18, 0x3f000000    # 0.5f

    cmpg-float v19, v14, v18

    if-gez v19, :cond_d

    move/from16 v14, v18

    :cond_d
    const/high16 v18, 0x41a00000    # 20.0f

    move/from16 p0, v14

    mul-float v14, p0, v18

    const/high16 v18, 0x41f00000    # 30.0f

    mul-float v4, p0, v18

    const/high16 v18, 0x41400000    # 12.0f

    move-object/from16 v22, v1

    mul-float v1, p0, v18

    iget-object v15, v15, LN30;->f:LF92;

    move-object/from16 v18, v11

    const-wide v10, 0x100000000L

    invoke-static {v0, v10, v11}, LyB2;->Q(FJ)J

    move-result-wide v26

    const/16 v36, 0x0

    const v37, 0xfffffd

    const-wide/16 v24, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const-wide/16 v30, 0x0

    const/16 v32, 0x0

    const-wide/16 v33, 0x0

    const/16 v35, 0x0

    move-object/from16 v23, v15

    invoke-static/range {v23 .. v37}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v0

    const/16 v10, 0x24

    int-to-float v10, v10

    const/4 v11, 0x2

    const/4 v15, 0x0

    invoke-static {v10, v15, v11}, Landroidx/compose/foundation/layout/b;->b(FFI)Lh11;

    move-result-object v10

    invoke-static {v10, v4}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v10

    move-object/from16 v15, v18

    invoke-virtual {v15, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v18

    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    move-object/from16 v24, v0

    sget-object v0, LWB;->a:LZ81;

    if-nez v18, :cond_e

    if-ne v11, v0, :cond_f

    :cond_e
    new-instance v11, LjV0;

    const/16 v8, 0xc

    invoke-direct {v11, v5, v8}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v15, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    check-cast v11, Lkotlin/jvm/functions/Function1;

    invoke-static {v10, v11}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v5

    sget-object v8, Lr30;->g:LSJ1;

    invoke-static {v5, v12, v13, v8}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v5

    sget v8, Lv30;->d:F

    const/4 v10, 0x0

    const/4 v11, 0x2

    invoke-static {v5, v8, v10, v11}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v5

    sget-object v11, LyV0;->l:LCn;

    sget-object v12, LLh;->a:LV81;

    const/16 v13, 0x36

    invoke-static {v12, v11, v15, v13}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v11

    iget-wide v12, v15, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v15}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v15, v5}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    sget-object v18, LUB;->S8:LTB;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v10, LTB;->b:LQC;

    invoke-virtual {v15}, LfC;->c0()V

    move/from16 v25, v8

    iget-boolean v8, v15, LfC;->S:Z

    if-eqz v8, :cond_10

    invoke-virtual {v15, v10}, LfC;->k(Lte0;)V

    goto :goto_e

    :cond_10
    invoke-virtual {v15}, LfC;->m0()V

    :goto_e
    sget-object v8, LTB;->f:LAb;

    invoke-static {v15, v11, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->e:LAb;

    invoke-static {v15, v13, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    sget-object v10, LTB;->g:LAb;

    invoke-static {v15, v8, v10}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->h:Li3;

    invoke-static {v15, v8}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v8, LTB;->d:LAb;

    invoke-static {v15, v5, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v5, 0x51ec9226

    invoke-virtual {v15, v5}, LfC;->Y(I)V

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    const/high16 v26, 0x380000

    sget-object v8, Le11;->a:Le11;

    const/4 v11, 0x2

    if-eq v5, v11, :cond_19

    const/16 v10, 0x9

    if-eq v5, v10, :cond_15

    const v5, 0x52026c8e

    invoke-virtual {v15, v5}, LfC;->Y(I)V

    iget-object v5, v2, Lvj1;->a:Ljava/lang/Integer;

    if-nez v5, :cond_11

    const v5, 0x5202ee3e

    invoke-virtual {v15, v5}, LfC;->Y(I)V

    const/4 v10, 0x0

    invoke-virtual {v15, v10}, LfC;->p(Z)V

    move/from16 p7, v1

    move/from16 v1, p0

    move/from16 p0, p7

    move/from16 p7, v4

    move v5, v10

    move v4, v14

    move-object v11, v15

    const/high16 v2, 0x100000

    goto :goto_10

    :cond_11
    const/4 v10, 0x0

    const v11, 0x5202ee3f

    invoke-virtual {v15, v11}, LfC;->Y(I)V

    invoke-virtual {v5}, Ljava/lang/Number;->intValue()I

    move-result v5

    invoke-static {v5, v15, v10}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v5

    invoke-static {v8, v14}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v11

    and-int v12, v20, v26

    const/high16 v13, 0x100000

    if-ne v12, v13, :cond_12

    const/16 v19, 0x1

    goto :goto_f

    :cond_12
    move/from16 v19, v10

    :goto_f
    invoke-virtual {v15}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v19, :cond_13

    if-ne v12, v0, :cond_14

    :cond_13
    new-instance v12, Ll30;

    const/4 v10, 0x7

    invoke-direct {v12, v9, v10}, Ll30;-><init>(FI)V

    invoke-virtual {v15, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    check-cast v12, Lkotlin/jvm/functions/Function1;

    invoke-static {v11, v12}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v12

    const/16 v18, 0x38

    const/4 v10, 0x0

    const/16 v19, 0x78

    const/4 v11, 0x0

    move/from16 v16, v13

    const/4 v13, 0x0

    move/from16 v17, v14

    const/4 v14, 0x0

    move/from16 v23, v17

    move-object/from16 v17, v15

    const/4 v15, 0x0

    move/from16 v27, v16

    const/16 v16, 0x0

    move/from16 p7, v1

    move/from16 v1, p0

    move/from16 p0, p7

    move/from16 p7, v10

    move-object v10, v5

    move/from16 v5, p7

    move/from16 p7, v4

    move/from16 v4, v23

    move/from16 v2, v27

    invoke-static/range {v10 .. v19}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    move-object/from16 v11, v17

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    :goto_10
    invoke-virtual {v11, v5}, LfC;->p(Z)V

    move-object v15, v7

    move-object v13, v8

    move v14, v9

    move/from16 v38, v25

    goto/16 :goto_15

    :cond_15
    move v4, v14

    move-object v11, v15

    const/high16 v2, 0x100000

    const/4 v5, 0x0

    const v1, 0x51f9ed1b

    invoke-virtual {v11, v1}, LfC;->Y(I)V

    invoke-static {v8, v4}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v1

    and-int v4, v20, v26

    if-ne v4, v2, :cond_16

    const/4 v13, 0x1

    goto :goto_11

    :cond_16
    move v13, v5

    :goto_11
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v13, :cond_17

    if-ne v2, v0, :cond_18

    :cond_17
    new-instance v2, Ll30;

    const/4 v0, 0x6

    invoke-direct {v2, v9, v0}, Ll30;-><init>(FI)V

    invoke-virtual {v11, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_18
    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v2}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    const/4 v10, 0x0

    invoke-static {v0, v10, v5, v11, v5}, Lbz0;->b(Lh11;FILXB;I)V

    sget v0, Lv30;->c:F

    invoke-static {v8, v0}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {v11, v0}, LGz0;->q(LXB;Lh11;)V

    const v0, 0x7f130282

    invoke-virtual {v7, v0}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v7

    const-string v0, "getString(...)"

    invoke-static {v7, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    shr-int/lit8 v0, v20, 0xc

    and-int/lit16 v12, v0, 0x380

    const/4 v10, 0x0

    move-object v13, v8

    move-object/from16 v8, v24

    invoke-static/range {v7 .. v12}, LVi1;->b(Ljava/lang/String;LF92;FLh11;LXB;I)V

    move v14, v9

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    move v4, v14

    move-object/from16 v14, p1

    :goto_12
    const/4 v0, 0x1

    goto/16 :goto_1f

    :cond_19
    move/from16 p7, v1

    move/from16 v1, p0

    move/from16 p0, p7

    move/from16 p7, v4

    move-object v13, v8

    move v4, v14

    move-object v11, v15

    const/high16 v2, 0x100000

    const/4 v5, 0x0

    move v14, v9

    const v8, 0x51ebc522

    invoke-virtual {v11, v8}, LfC;->Y(I)V

    invoke-static {v13, v4}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v8

    and-int v9, v20, v26

    if-ne v9, v2, :cond_1a

    const/4 v9, 0x1

    goto :goto_13

    :cond_1a
    move v9, v5

    :goto_13
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_1b

    if-ne v10, v0, :cond_1c

    :cond_1b
    new-instance v10, Ll30;

    const/4 v9, 0x5

    invoke-direct {v10, v14, v9}, Ll30;-><init>(FI)V

    invoke-virtual {v11, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1c
    check-cast v10, Lkotlin/jvm/functions/Function1;

    invoke-static {v8, v10}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v8

    invoke-virtual {v11, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v11, v1}, LfC;->c(F)Z

    move-result v10

    or-int/2addr v9, v10

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_1d

    if-ne v10, v0, :cond_1e

    :cond_1d
    new-instance v10, LUi1;

    const/4 v9, 0x0

    invoke-direct {v10, v1, v9, v7}, LUi1;-><init>(FILjava/lang/Object;)V

    invoke-virtual {v11, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1e
    check-cast v10, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v11, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    const/high16 v12, 0x70000

    and-int v12, v20, v12

    const/high16 v15, 0x20000

    if-ne v12, v15, :cond_1f

    const/4 v12, 0x1

    goto :goto_14

    :cond_1f
    move v12, v5

    :goto_14
    or-int/2addr v9, v12

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-nez v9, :cond_20

    if-ne v12, v0, :cond_21

    :cond_20
    new-instance v12, Li40;

    const/4 v9, 0x2

    invoke-direct {v12, v7, v6, v9}, Li40;-><init>(Landroid/content/Context;Ljava/lang/String;I)V

    invoke-virtual {v11, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_21
    move-object v9, v12

    check-cast v9, Lkotlin/jvm/functions/Function1;

    move-object/from16 v17, v11

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object v15, v7

    move-object v7, v10

    move-object/from16 v10, v17

    move/from16 v38, v25

    invoke-static/range {v7 .. v12}, Lpe0;->b(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;II)V

    move-object v11, v10

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    :goto_15
    sget-object v7, Lnj1;->i:Lnj1;

    invoke-static {v7}, LUv2;->R(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v7

    invoke-interface {v7, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v7

    const v8, 0x51a5f67b

    if-nez v7, :cond_32

    const v7, 0x520a7fde

    invoke-virtual {v11, v7}, LfC;->Y(I)V

    const/high16 v7, 0x40000000    # 2.0f

    mul-float/2addr v7, v1

    invoke-static {v13, v7}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v7

    invoke-static {v11, v7}, LGz0;->q(LXB;Lh11;)V

    move-object/from16 v7, p1

    iget-object v9, v7, Lvj1;->c:Ljava/lang/String;

    if-nez v9, :cond_22

    const v9, 0x520b0ec1

    invoke-virtual {v11, v9}, LfC;->Y(I)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    move v9, v14

    move-object/from16 v8, v24

    move-object v14, v7

    goto :goto_16

    :cond_22
    const v10, 0x520b0ec2

    invoke-virtual {v11, v10}, LfC;->Y(I)V

    shr-int/lit8 v10, v20, 0xc

    and-int/lit16 v12, v10, 0x380

    const/4 v10, 0x0

    move v8, v14

    move-object v14, v7

    move-object v7, v9

    move v9, v8

    move-object/from16 v8, v24

    invoke-static/range {v7 .. v12}, LVi1;->b(Ljava/lang/String;LF92;FLh11;LXB;I)V

    sget v7, Lv30;->c:F

    invoke-static {v13, v7}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v7

    invoke-static {v11, v7}, LGz0;->q(LXB;Lh11;)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    :goto_16
    sget-object v7, Lnj1;->c:Lnj1;

    if-ne v3, v7, :cond_26

    const v7, 0x7f13013c

    invoke-virtual {v15, v7}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v7

    move-object/from16 v10, v22

    invoke-static {v10, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_27

    const v7, 0x52113329

    invoke-virtual {v11, v7}, LfC;->Y(I)V

    invoke-static {v13, v4}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v4

    and-int v7, v20, v26

    if-ne v7, v2, :cond_23

    const/4 v7, 0x1

    goto :goto_17

    :cond_23
    move v7, v5

    :goto_17
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v7, :cond_24

    if-ne v8, v0, :cond_25

    :cond_24
    new-instance v8, Ll30;

    const/16 v7, 0x8

    invoke-direct {v8, v9, v7}, Ll30;-><init>(FI)V

    invoke-virtual {v11, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_25
    check-cast v8, Lkotlin/jvm/functions/Function1;

    invoke-static {v4, v8}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v4

    const/4 v10, 0x0

    invoke-static {v4, v10, v5, v11, v5}, Lbz0;->b(Lh11;FILXB;I)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    move v4, v9

    :goto_18
    const v7, 0x51a5f67b

    goto :goto_1a

    :cond_26
    move-object/from16 v10, v22

    :cond_27
    sget-object v4, Lnj1;->b:Lnj1;

    if-eq v3, v4, :cond_29

    const v4, 0x4cf872a6    # 1.30258224E8f

    invoke-virtual {v11, v4}, LfC;->Y(I)V

    if-nez v10, :cond_28

    const v4, 0x521679d6

    invoke-virtual {v11, v4}, LfC;->Y(I)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    move v4, v9

    goto :goto_19

    :cond_28
    const v4, 0x521679d7

    invoke-virtual {v11, v4}, LfC;->Y(I)V

    shr-int/lit8 v4, v20, 0xc

    and-int/lit16 v12, v4, 0x380

    move-object/from16 v22, v10

    const/4 v10, 0x0

    move-object/from16 v7, v22

    invoke-static/range {v7 .. v12}, LVi1;->b(Ljava/lang/String;LF92;FLh11;LXB;I)V

    move v4, v9

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    :goto_19
    invoke-virtual {v11, v5}, LfC;->p(Z)V

    goto :goto_18

    :cond_29
    move v4, v9

    const v7, 0x51a5f67b

    invoke-virtual {v11, v7}, LfC;->Y(I)V

    invoke-virtual {v11, v5}, LfC;->p(Z)V

    :goto_1a
    sget-object v8, Lnj1;->a:Lnj1;

    if-ne v3, v8, :cond_31

    iget-object v8, v14, Lvj1;->f:Ljava/util/List;

    check-cast v8, Ljava/util/Collection;

    invoke-interface {v8}, Ljava/util/Collection;->isEmpty()Z

    move-result v8

    if-nez v8, :cond_31

    const v7, 0x521cb502

    invoke-virtual {v11, v7}, LfC;->Y(I)V

    move/from16 v7, v38

    invoke-static {v13, v7}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v7

    invoke-static {v11, v7}, LGz0;->q(LXB;Lh11;)V

    move/from16 v8, p0

    move/from16 v7, p7

    invoke-static {v13, v7, v8}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v7

    and-int v8, v20, v26

    if-ne v8, v2, :cond_2a

    const/4 v2, 0x1

    goto :goto_1b

    :cond_2a
    move v2, v5

    :goto_1b
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-nez v2, :cond_2b

    if-ne v8, v0, :cond_2c

    :cond_2b
    new-instance v8, Ll30;

    const/16 v2, 0x9

    invoke-direct {v8, v4, v2}, Ll30;-><init>(FI)V

    invoke-virtual {v11, v8}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2c
    check-cast v8, Lkotlin/jvm/functions/Function1;

    invoke-static {v7, v8}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v8

    invoke-virtual {v11, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    invoke-virtual {v11, v1}, LfC;->c(F)Z

    move-result v7

    or-int/2addr v2, v7

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v2, :cond_2d

    if-ne v7, v0, :cond_2e

    :cond_2d
    new-instance v7, LUi1;

    const/4 v2, 0x1

    invoke-direct {v7, v1, v2, v15}, LUi1;-><init>(FILjava/lang/Object;)V

    invoke-virtual {v11, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2e
    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v11, v14}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_2f

    if-ne v2, v0, :cond_30

    :cond_2f
    new-instance v2, LjV0;

    const/16 v0, 0xd

    invoke-direct {v2, v14, v0}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v11, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_30
    move-object v9, v2

    check-cast v9, Lkotlin/jvm/functions/Function1;

    move-object/from16 v17, v11

    const/4 v11, 0x0

    const/4 v12, 0x0

    move-object/from16 v10, v17

    invoke-static/range {v7 .. v12}, Lpe0;->b(Lkotlin/jvm/functions/Function1;Lh11;Lkotlin/jvm/functions/Function1;LXB;II)V

    move-object v11, v10

    :goto_1c
    invoke-virtual {v11, v5}, LfC;->p(Z)V

    goto :goto_1d

    :cond_31
    invoke-virtual {v11, v7}, LfC;->Y(I)V

    goto :goto_1c

    :goto_1d
    invoke-virtual {v11, v5}, LfC;->p(Z)V

    goto :goto_1e

    :cond_32
    move v7, v8

    move v4, v14

    move-object/from16 v14, p1

    invoke-virtual {v11, v7}, LfC;->Y(I)V

    goto :goto_1d

    :goto_1e
    invoke-virtual {v11, v5}, LfC;->p(Z)V

    goto/16 :goto_12

    :goto_1f
    invoke-virtual {v11, v0}, LfC;->p(Z)V

    move-object v1, v13

    move/from16 v8, v21

    goto :goto_20

    :cond_33
    move-object v14, v2

    move v4, v9

    invoke-virtual {v11}, LfC;->R()V

    move-object/from16 v1, p0

    move/from16 v8, p7

    :goto_20
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v11

    if-eqz v11, :cond_34

    new-instance v0, LTi1;

    move/from16 v5, p4

    move/from16 v9, p9

    move/from16 v10, p10

    move v7, v4

    move-object v2, v14

    move/from16 v4, p3

    invoke-direct/range {v0 .. v10}, LTi1;-><init>(Lh11;Lvj1;Lnj1;IFLjava/lang/String;FZII)V

    iput-object v0, v11, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_34
    return-void
.end method

.method public static final b(Ljava/lang/String;LF92;FLh11;LXB;I)V
    .locals 29

    move/from16 v3, p2

    move/from16 v5, p5

    move-object/from16 v0, p4

    check-cast v0, LfC;

    const v1, 0x1034ca52

    invoke-virtual {v0, v1}, LfC;->a0(I)LfC;

    and-int/lit8 v1, v5, 0x6

    move-object/from16 v6, p0

    if-nez v1, :cond_1

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x4

    goto :goto_0

    :cond_0
    const/4 v1, 0x2

    :goto_0
    or-int/2addr v1, v5

    goto :goto_1

    :cond_1
    move v1, v5

    :goto_1
    and-int/lit8 v2, v5, 0x30

    if-nez v2, :cond_3

    move-object/from16 v2, p1

    invoke-virtual {v0, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v1, v4

    goto :goto_3

    :cond_3
    move-object/from16 v2, p1

    :goto_3
    and-int/lit16 v4, v5, 0x180

    const/16 v7, 0x100

    if-nez v4, :cond_5

    invoke-virtual {v0, v3}, LfC;->c(F)Z

    move-result v4

    if-eqz v4, :cond_4

    move v4, v7

    goto :goto_4

    :cond_4
    const/16 v4, 0x80

    :goto_4
    or-int/2addr v1, v4

    :cond_5
    or-int/lit16 v1, v1, 0xc00

    and-int/lit16 v4, v1, 0x493

    const/16 v8, 0x492

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eq v4, v8, :cond_6

    move v4, v10

    goto :goto_5

    :cond_6
    move v4, v9

    :goto_5
    and-int/lit8 v8, v1, 0x1

    invoke-virtual {v0, v8, v4}, LfC;->O(IZ)Z

    move-result v4

    if-eqz v4, :cond_b

    and-int/lit16 v4, v1, 0x380

    if-ne v4, v7, :cond_7

    move v4, v10

    goto :goto_6

    :cond_7
    move v4, v9

    :goto_6
    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v4, :cond_8

    sget-object v4, LWB;->a:LZ81;

    if-ne v7, v4, :cond_9

    :cond_8
    new-instance v7, Ll30;

    const/4 v4, 0x4

    invoke-direct {v7, v3, v4}, Ll30;-><init>(FI)V

    invoke-virtual {v0, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v7, Lkotlin/jvm/functions/Function1;

    sget-object v4, Le11;->a:Le11;

    invoke-static {v4, v7}, LCg2;->W(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v7

    sget-object v8, LyV0;->b:LDn;

    invoke-static {v9, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v8

    iget-wide v11, v0, LfC;->T:J

    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v0, v7}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v7

    sget-object v12, LUB;->S8:LTB;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v13, v0, LfC;->S:Z

    if-eqz v13, :cond_a

    invoke-virtual {v0, v12}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_a
    invoke-virtual {v0}, LfC;->m0()V

    :goto_7
    sget-object v12, LTB;->f:LAb;

    invoke-static {v0, v8, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->e:LAb;

    invoke-static {v0, v11, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    sget-object v9, LTB;->g:LAb;

    invoke-static {v0, v8, v9}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->h:Li3;

    invoke-static {v0, v8}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v8, LTB;->d:LAb;

    invoke-static {v0, v7, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v11, LF12;

    const/4 v15, 0x0

    const/16 v16, 0x1e

    const/high16 v12, 0x40800000    # 4.0f

    const/4 v13, 0x0

    const/4 v14, 0x0

    invoke-direct/range {v11 .. v16}, LF12;-><init>(FFIII)V

    const/16 v20, 0x0

    const v21, 0xffbffe

    sget-wide v8, LVi1;->a:J

    move v7, v10

    move-object/from16 v16, v11

    const-wide/16 v10, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const-wide/16 v14, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x0

    move/from16 v28, v7

    move-object v7, v2

    move/from16 v2, v28

    invoke-static/range {v7 .. v21}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v23

    and-int/lit8 v25, v1, 0xe

    const/16 v26, 0xc30

    const v27, 0xd7fe

    const/4 v7, 0x0

    const-wide/16 v8, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    const/16 v21, 0x1

    const/16 v22, 0x0

    move-object/from16 v24, v0

    invoke-static/range {v6 .. v27}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    sget-wide v7, Li30;->g:J

    const/16 v19, 0x0

    const v20, 0xfffffe

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    move-object/from16 v6, p1

    invoke-static/range {v6 .. v20}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v23

    const/4 v7, 0x0

    const-wide/16 v8, 0x0

    const-wide/16 v10, 0x0

    const/16 v16, 0x0

    const-wide/16 v17, 0x0

    const/16 v19, 0x2

    const/16 v20, 0x0

    move-object/from16 v6, p0

    invoke-static/range {v6 .. v27}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    invoke-virtual {v0, v2}, LfC;->p(Z)V

    goto :goto_8

    :cond_b
    invoke-virtual {v0}, LfC;->R()V

    move-object/from16 v4, p3

    :goto_8
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_c

    new-instance v0, LSi1;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    invoke-direct/range {v0 .. v5}, LSi1;-><init>(Ljava/lang/String;LF92;FLh11;I)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_c
    return-void
.end method
