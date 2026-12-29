.class public abstract Lya;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LYC;

.field public static final b:LYC;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    sget-object v0, LQ4;->r:LQ4;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lya;->a:LYC;

    sget-object v0, LQ4;->q:LQ4;

    new-instance v1, LYC;

    invoke-direct {v1, v0}, LYC;-><init>(Lte0;)V

    sput-object v1, Lya;->b:LYC;

    return-void
.end method

.method public static final a(Lzq1;Lte0;LAq1;LwB;LXB;II)V
    .locals 25

    move-object/from16 v1, p0

    move-object/from16 v9, p3

    move/from16 v10, p5

    move-object/from16 v5, p4

    check-cast v5, LfC;

    const v0, -0x699ff8ef

    invoke-virtual {v5, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v10, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v5, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v10

    goto :goto_1

    :cond_1
    move v0, v10

    :goto_1
    and-int/lit8 v2, p6, 0x2

    if-eqz v2, :cond_3

    or-int/lit8 v0, v0, 0x30

    :cond_2
    move-object/from16 v3, p1

    goto :goto_3

    :cond_3
    and-int/lit8 v3, v10, 0x30

    if-nez v3, :cond_2

    move-object/from16 v3, p1

    invoke-virtual {v5, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x20

    goto :goto_2

    :cond_4
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v0, v4

    :goto_3
    and-int/lit16 v4, v10, 0x180

    move-object/from16 v8, p2

    if-nez v4, :cond_6

    invoke-virtual {v5, v8}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    const/16 v4, 0x100

    goto :goto_4

    :cond_5
    const/16 v4, 0x80

    :goto_4
    or-int/2addr v0, v4

    :cond_6
    and-int/lit16 v4, v10, 0xc00

    if-nez v4, :cond_8

    invoke-virtual {v5, v9}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    const/16 v4, 0x800

    goto :goto_5

    :cond_7
    const/16 v4, 0x400

    :goto_5
    or-int/2addr v0, v4

    :cond_8
    move v14, v0

    and-int/lit16 v0, v14, 0x493

    const/16 v4, 0x492

    const/4 v15, 0x1

    const/4 v6, 0x0

    if-eq v0, v4, :cond_9

    move v0, v15

    goto :goto_6

    :cond_9
    move v0, v6

    :goto_6
    and-int/lit8 v4, v14, 0x1

    invoke-virtual {v5, v4, v0}, LfC;->O(IZ)Z

    move-result v0

    if-eqz v0, :cond_1f

    const/4 v0, 0x0

    if-eqz v2, :cond_a

    move-object/from16 v16, v0

    goto :goto_7

    :cond_a
    move-object/from16 v16, v3

    :goto_7
    sget-object v2, LP8;->f:LD02;

    invoke-virtual {v5, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v17, v2

    check-cast v17, Landroid/view/View;

    sget-object v2, LTC;->h:LD02;

    invoke-virtual {v5, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v18, v2

    check-cast v18, LcR;

    sget-object v2, Lya;->a:LYC;

    invoke-virtual {v5, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v19, v2

    check-cast v19, Ljava/lang/String;

    sget-object v2, LTC;->n:LD02;

    invoke-virtual {v5, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    move-object/from16 v20, v2

    check-cast v20, LbJ0;

    invoke-static {v5}, Lrh0;->L(LXB;)LdC;

    move-result-object v2

    invoke-static {v9, v5}, Lje0;->N(Ljava/lang/Object;LXB;)LV31;

    move-result-object v3

    new-array v4, v6, [Ljava/lang/Object;

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    sget-object v11, LWB;->a:LZ81;

    if-ne v7, v11, :cond_b

    sget-object v7, LQ4;->s:LQ4;

    invoke-virtual {v5, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v7, Lte0;

    invoke-static {v4, v6}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v4

    move-object/from16 v21, v3

    sget-object v3, Lsh0;->a:LPH1;

    move/from16 v22, v6

    const/16 v6, 0xd80

    move-object/from16 v23, v2

    move-object v2, v4

    move-object v4, v7

    const/4 v7, 0x0

    move-object/from16 v12, v21

    move-object/from16 v13, v23

    invoke-static/range {v2 .. v7}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object v2

    move-object v3, v5

    move-object v7, v2

    check-cast v7, Ljava/util/UUID;

    sget-object v2, Lya;->b:LYC;

    invoke-virtual {v3, v2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Boolean;

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-ne v4, v11, :cond_c

    move-object v5, v0

    new-instance v0, Lxq1;

    move-object v4, v8

    move v8, v2

    move-object v2, v4

    move-object v6, v1

    move-object/from16 v24, v3

    move-object/from16 v1, v16

    move-object/from16 v4, v17

    move-object/from16 v5, v18

    move-object/from16 v3, v19

    invoke-direct/range {v0 .. v8}, Lxq1;-><init>(Lte0;LAq1;Ljava/lang/String;Landroid/view/View;LcR;Lzq1;Ljava/util/UUID;Z)V

    move-object v1, v6

    new-instance v2, Lxa;

    const/4 v4, 0x1

    invoke-direct {v2, v0, v12, v4}, Lxa;-><init>(Lxq1;LV31;I)V

    new-instance v4, LwB;

    const v5, -0x11bbdae4

    invoke-direct {v4, v2, v15, v5}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-virtual {v0, v13, v4}, Lxq1;->e(LFC;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v5, v24

    invoke-virtual {v5, v0}, LfC;->j0(Ljava/lang/Object;)V

    move-object v4, v0

    goto :goto_8

    :cond_c
    move-object v5, v3

    move-object/from16 v3, v19

    :goto_8
    check-cast v4, Lxq1;

    invoke-virtual {v5, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    and-int/lit8 v2, v14, 0x70

    const/16 v6, 0x20

    if-ne v2, v6, :cond_d

    move v6, v15

    goto :goto_9

    :cond_d
    move/from16 v6, v22

    :goto_9
    or-int/2addr v0, v6

    and-int/lit16 v6, v14, 0x380

    const/16 v7, 0x100

    if-ne v6, v7, :cond_e

    move v7, v15

    goto :goto_a

    :cond_e
    move/from16 v7, v22

    :goto_a
    or-int/2addr v0, v7

    invoke-virtual {v5, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    or-int/2addr v0, v7

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    invoke-virtual {v5, v7}, LfC;->d(I)Z

    move-result v7

    or-int/2addr v0, v7

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v0, :cond_f

    if-ne v7, v11, :cond_10

    :cond_f
    move v0, v14

    goto :goto_b

    :cond_10
    move v0, v15

    move-object/from16 v19, v20

    move-object v15, v4

    move-object v4, v3

    move v3, v14

    goto :goto_c

    :goto_b
    new-instance v14, Lqa;

    move-object/from16 v19, v20

    const/16 v20, 0x0

    move-object/from16 v17, p2

    move-object/from16 v18, v3

    move v3, v0

    move v0, v15

    move-object v15, v4

    invoke-direct/range {v14 .. v20}, Lqa;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    move-object/from16 v4, v18

    invoke-virtual {v5, v14}, LfC;->j0(Ljava/lang/Object;)V

    move-object v7, v14

    :goto_c
    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-static {v15, v7, v5}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {v5, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    const/16 v8, 0x20

    if-ne v2, v8, :cond_11

    move v2, v0

    goto :goto_d

    :cond_11
    move/from16 v2, v22

    :goto_d
    or-int/2addr v2, v7

    const/16 v7, 0x100

    if-ne v6, v7, :cond_12

    move v6, v0

    goto :goto_e

    :cond_12
    move/from16 v6, v22

    :goto_e
    or-int/2addr v2, v6

    invoke-virtual {v5, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    or-int/2addr v2, v6

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    invoke-virtual {v5, v6}, LfC;->d(I)Z

    move-result v6

    or-int/2addr v2, v6

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v2, :cond_14

    if-ne v6, v11, :cond_13

    goto :goto_f

    :cond_13
    move-object/from16 v2, v19

    goto :goto_10

    :cond_14
    :goto_f
    new-instance v14, Lra;

    move-object/from16 v17, p2

    move-object/from16 v18, v4

    invoke-direct/range {v14 .. v19}, Lra;-><init>(Lxq1;Lte0;LAq1;Ljava/lang/String;LbJ0;)V

    move-object/from16 v2, v19

    invoke-virtual {v5, v14}, LfC;->j0(Ljava/lang/Object;)V

    move-object v6, v14

    :goto_10
    check-cast v6, Lte0;

    invoke-static {v6, v5}, LGz0;->p(Lte0;LXB;)V

    invoke-virtual {v5, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    and-int/lit8 v3, v3, 0xe

    const/4 v6, 0x4

    if-ne v3, v6, :cond_15

    move/from16 v22, v0

    :cond_15
    or-int v3, v4, v22

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_16

    if-ne v4, v11, :cond_17

    :cond_16
    new-instance v4, Le3;

    const/4 v3, 0x5

    invoke-direct {v4, v3, v15, v1}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v5, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_17
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v4, v5}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    invoke-virtual {v5, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_18

    if-ne v4, v11, :cond_19

    :cond_18
    new-instance v4, Lta;

    const/4 v3, 0x0

    invoke-direct {v4, v15, v3}, Lta;-><init>(Lxq1;LyF;)V

    invoke-virtual {v5, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_19
    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-static {v5, v15, v4}, LGz0;->h(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v5, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_1a

    if-ne v4, v11, :cond_1b

    :cond_1a
    new-instance v4, Lua;

    const/4 v3, 0x0

    invoke-direct {v4, v15, v3}, Lua;-><init>(Lxq1;I)V

    invoke-virtual {v5, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1b
    check-cast v4, Lkotlin/jvm/functions/Function1;

    sget-object v3, Le11;->a:Le11;

    invoke-static {v3, v4}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v3

    invoke-virtual {v5, v15}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v2}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    invoke-virtual {v5, v6}, LfC;->d(I)Z

    move-result v6

    or-int/2addr v4, v6

    invoke-virtual {v5}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    if-nez v4, :cond_1c

    if-ne v6, v11, :cond_1d

    :cond_1c
    new-instance v6, Lva;

    const/4 v4, 0x0

    invoke-direct {v6, v4, v15, v2}, Lva;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v5, v6}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1d
    check-cast v6, LnX0;

    iget-wide v7, v5, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v5}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {v5, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {v5}, LfC;->c0()V

    iget-boolean v8, v5, LfC;->S:Z

    if-eqz v8, :cond_1e

    invoke-virtual {v5, v7}, LfC;->k(Lte0;)V

    goto :goto_11

    :cond_1e
    invoke-virtual {v5}, LfC;->m0()V

    :goto_11
    sget-object v7, LTB;->f:LAb;

    invoke-static {v5, v6, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v6, LTB;->e:LAb;

    invoke-static {v5, v4, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v4, LTB;->g:LAb;

    invoke-static {v5, v2, v4}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {v5, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v2, LTB;->d:LAb;

    invoke-static {v5, v3, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v5, v0}, LfC;->p(Z)V

    move-object/from16 v2, v16

    goto :goto_12

    :cond_1f
    invoke-virtual {v5}, LfC;->R()V

    move-object v2, v3

    :goto_12
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_20

    new-instance v0, Lwa;

    move-object/from16 v3, p2

    move/from16 v6, p6

    move-object v4, v9

    move v5, v10

    invoke-direct/range {v0 .. v6}, Lwa;-><init>(Lzq1;Lte0;LAq1;LwB;II)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_20
    return-void
.end method

.method public static final b(Landroid/view/View;)Z
    .locals 1

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object p0

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p0

    instance-of v0, p0, Landroid/view/WindowManager$LayoutParams;

    if-eqz v0, :cond_0

    check-cast p0, Landroid/view/WindowManager$LayoutParams;

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    const/4 v0, 0x0

    if-eqz p0, :cond_1

    iget p0, p0, Landroid/view/WindowManager$LayoutParams;->flags:I

    and-int/lit16 p0, p0, 0x2000

    if-eqz p0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    return v0
.end method
