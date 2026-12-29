.class public abstract Lp42;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:LNW1;

.field public static final g:Llf2;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    sget v0, Lq42;->b:F

    sput v0, Lp42;->a:F

    sget v1, Lq42;->g:F

    sput v1, Lp42;->b:F

    sget v1, Lq42;->f:F

    sput v1, Lp42;->c:F

    sget v1, Lq42;->d:F

    sput v1, Lp42;->d:F

    sub-float/2addr v1, v0

    const/4 v0, 0x2

    int-to-float v0, v0

    div-float/2addr v1, v0

    sput v1, Lp42;->e:F

    new-instance v0, LNW1;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lp42;->f:LNW1;

    new-instance v0, Llf2;

    const/4 v1, 0x0

    const/4 v2, 0x6

    const/16 v3, 0x64

    invoke-direct {v0, v3, v1, v2}, Llf2;-><init>(ILNY;I)V

    sput-object v0, Lp42;->g:Llf2;

    return-void
.end method

.method public static final a(ZLkotlin/jvm/functions/Function1;Lh11;ZLk42;LXB;I)V
    .locals 16

    move-object/from16 v2, p1

    move-object/from16 v6, p2

    move/from16 v7, p6

    move-object/from16 v14, p5

    check-cast v14, LfC;

    const v0, 0x5e33f474

    invoke-virtual {v14, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v7, 0x6

    const/4 v8, 0x2

    move/from16 v1, p0

    if-nez v0, :cond_1

    invoke-virtual {v14, v1}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v8

    :goto_0
    or-int/2addr v0, v7

    goto :goto_1

    :cond_1
    move v0, v7

    :goto_1
    and-int/lit8 v3, v7, 0x30

    if-nez v3, :cond_3

    invoke-virtual {v14, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    const/16 v3, 0x20

    goto :goto_2

    :cond_2
    const/16 v3, 0x10

    :goto_2
    or-int/2addr v0, v3

    :cond_3
    and-int/lit16 v3, v7, 0x180

    if-nez v3, :cond_5

    invoke-virtual {v14, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_4

    const/16 v3, 0x100

    goto :goto_3

    :cond_4
    const/16 v3, 0x80

    :goto_3
    or-int/2addr v0, v3

    :cond_5
    or-int/lit16 v0, v0, 0xc00

    and-int/lit16 v3, v7, 0x6000

    move/from16 v10, p3

    if-nez v3, :cond_7

    invoke-virtual {v14, v10}, LfC;->g(Z)Z

    move-result v3

    if-eqz v3, :cond_6

    const/16 v3, 0x4000

    goto :goto_4

    :cond_6
    const/16 v3, 0x2000

    :goto_4
    or-int/2addr v0, v3

    :cond_7
    const/high16 v3, 0x30000

    and-int/2addr v3, v7

    move-object/from16 v11, p4

    if-nez v3, :cond_9

    invoke-virtual {v14, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_8

    const/high16 v3, 0x20000

    goto :goto_5

    :cond_8
    const/high16 v3, 0x10000

    :goto_5
    or-int/2addr v0, v3

    :cond_9
    const/high16 v3, 0x180000

    or-int v9, v0, v3

    const v0, 0x92493

    and-int/2addr v0, v9

    const v3, 0x92492

    if-ne v0, v3, :cond_b

    invoke-virtual {v14}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {v14}, LfC;->R()V

    goto/16 :goto_9

    :cond_b
    :goto_6
    invoke-virtual {v14}, LfC;->T()V

    and-int/lit8 v0, v7, 0x1

    if-eqz v0, :cond_d

    invoke-virtual {v14}, LfC;->y()Z

    move-result v0

    if-eqz v0, :cond_c

    goto :goto_7

    :cond_c
    invoke-virtual {v14}, LfC;->R()V

    :cond_d
    :goto_7
    invoke-virtual {v14}, LfC;->q()V

    const v0, 0x2eb3c1f3

    invoke-virtual {v14, v0}, LfC;->Y(I)V

    invoke-virtual {v14}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    sget-object v3, LWB;->a:LZ81;

    if-ne v0, v3, :cond_e

    invoke-static {v14}, Lvk;->d(LfC;)Lt31;

    move-result-object v0

    :cond_e
    move-object v12, v0

    check-cast v12, Ls31;

    const/4 v0, 0x0

    invoke-virtual {v14, v0}, LfC;->p(Z)V

    if-eqz v2, :cond_f

    sget-object v0, LTx0;->a:LD02;

    sget-object v0, Lx01;->a:Lx01;

    new-instance v4, LqJ1;

    invoke-direct {v4, v8}, LqJ1;-><init>(I)V

    move-object v5, v2

    move v3, v10

    move-object v2, v12

    invoke-static/range {v0 .. v5}, Lje0;->Z(Lh11;ZLs31;ZLqJ1;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    goto :goto_8

    :cond_f
    sget-object v0, Le11;->a:Le11;

    :goto_8
    invoke-interface {v6, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object v0

    invoke-static {v0, v8}, Landroidx/compose/foundation/layout/b;->t(Lh11;I)Lh11;

    move-result-object v0

    sget v1, Lp42;->c:F

    sget v2, Lp42;->d:F

    invoke-static {v0, v1, v2}, Landroidx/compose/foundation/layout/b;->i(Lh11;FF)Lh11;

    move-result-object v8

    sget v0, Lq42;->a:F

    const/4 v0, 0x5

    invoke-static {v14, v0}, LgT1;->a(LXB;I)LAS1;

    move-result-object v13

    shl-int/lit8 v0, v9, 0x3

    and-int/lit8 v1, v0, 0x70

    shr-int/lit8 v2, v9, 0x6

    and-int/lit16 v3, v2, 0x380

    or-int/2addr v1, v3

    and-int/lit16 v2, v2, 0x1c00

    or-int/2addr v1, v2

    const v2, 0xe000

    and-int/2addr v0, v2

    or-int v15, v1, v0

    move/from16 v9, p0

    move/from16 v10, p3

    invoke-static/range {v8 .. v15}, Lp42;->b(Lh11;ZZLk42;LSx0;LAS1;LXB;I)V

    :goto_9
    invoke-virtual {v14}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_10

    new-instance v0, Ln42;

    move/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object v3, v6

    move v6, v7

    invoke-direct/range {v0 .. v6}, Ln42;-><init>(ZLkotlin/jvm/functions/Function1;Lh11;ZLk42;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_10
    return-void
.end method

.method public static final b(Lh11;ZZLk42;LSx0;LAS1;LXB;I)V
    .locals 16

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    move-object/from16 v0, p6

    check-cast v0, LfC;

    const v8, -0x5f0405ca

    invoke-virtual {v0, v8}, LfC;->a0(I)LfC;

    and-int/lit8 v8, v7, 0x6

    if-nez v8, :cond_1

    invoke-virtual {v0, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_0

    const/4 v8, 0x4

    goto :goto_0

    :cond_0
    const/4 v8, 0x2

    :goto_0
    or-int/2addr v8, v7

    goto :goto_1

    :cond_1
    move v8, v7

    :goto_1
    and-int/lit8 v11, v7, 0x30

    if-nez v11, :cond_3

    invoke-virtual {v0, v2}, LfC;->g(Z)Z

    move-result v11

    if-eqz v11, :cond_2

    const/16 v11, 0x20

    goto :goto_2

    :cond_2
    const/16 v11, 0x10

    :goto_2
    or-int/2addr v8, v11

    :cond_3
    and-int/lit16 v11, v7, 0x180

    if-nez v11, :cond_5

    invoke-virtual {v0, v3}, LfC;->g(Z)Z

    move-result v11

    if-eqz v11, :cond_4

    const/16 v11, 0x100

    goto :goto_3

    :cond_4
    const/16 v11, 0x80

    :goto_3
    or-int/2addr v8, v11

    :cond_5
    and-int/lit16 v11, v7, 0xc00

    if-nez v11, :cond_7

    invoke-virtual {v0, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_6

    const/16 v11, 0x800

    goto :goto_4

    :cond_6
    const/16 v11, 0x400

    :goto_4
    or-int/2addr v8, v11

    :cond_7
    and-int/lit16 v11, v7, 0x6000

    if-nez v11, :cond_9

    const/4 v11, 0x0

    invoke-virtual {v0, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_8

    const/16 v11, 0x4000

    goto :goto_5

    :cond_8
    const/16 v11, 0x2000

    :goto_5
    or-int/2addr v8, v11

    :cond_9
    const/high16 v11, 0x30000

    and-int/2addr v11, v7

    if-nez v11, :cond_b

    invoke-virtual {v0, v5}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_a

    const/high16 v11, 0x20000

    goto :goto_6

    :cond_a
    const/high16 v11, 0x10000

    :goto_6
    or-int/2addr v8, v11

    :cond_b
    const/high16 v11, 0x180000

    and-int/2addr v11, v7

    if-nez v11, :cond_d

    invoke-virtual {v0, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v11

    if-eqz v11, :cond_c

    const/high16 v11, 0x100000

    goto :goto_7

    :cond_c
    const/high16 v11, 0x80000

    :goto_7
    or-int/2addr v8, v11

    :cond_d
    const v11, 0x92493

    and-int/2addr v8, v11

    const v11, 0x92492

    if-ne v8, v11, :cond_f

    invoke-virtual {v0}, LfC;->A()Z

    move-result v8

    if-nez v8, :cond_e

    goto :goto_8

    :cond_e
    invoke-virtual {v0}, LfC;->R()V

    goto/16 :goto_e

    :cond_f
    :goto_8
    if-eqz v3, :cond_11

    if-eqz v2, :cond_10

    iget-wide v11, v4, Lk42;->b:J

    goto :goto_9

    :cond_10
    iget-wide v11, v4, Lk42;->f:J

    goto :goto_9

    :cond_11
    if-eqz v2, :cond_12

    iget-wide v11, v4, Lk42;->j:J

    goto :goto_9

    :cond_12
    iget-wide v11, v4, Lk42;->n:J

    :goto_9
    if-eqz v3, :cond_14

    if-eqz v2, :cond_13

    iget-wide v13, v4, Lk42;->a:J

    goto :goto_a

    :cond_13
    iget-wide v13, v4, Lk42;->e:J

    goto :goto_a

    :cond_14
    if-eqz v2, :cond_15

    iget-wide v13, v4, Lk42;->i:J

    goto :goto_a

    :cond_15
    iget-wide v13, v4, Lk42;->m:J

    :goto_a
    sget v8, Lq42;->a:F

    const/4 v8, 0x5

    invoke-static {v0, v8}, LgT1;->a(LXB;I)LAS1;

    move-result-object v8

    sget v15, Lq42;->e:F

    if-eqz v3, :cond_17

    if-eqz v2, :cond_16

    iget-wide v9, v4, Lk42;->c:J

    goto :goto_b

    :cond_16
    iget-wide v9, v4, Lk42;->g:J

    goto :goto_b

    :cond_17
    if-eqz v2, :cond_18

    iget-wide v9, v4, Lk42;->k:J

    goto :goto_b

    :cond_18
    iget-wide v9, v4, Lk42;->o:J

    :goto_b
    invoke-static {v1, v15, v9, v10, v8}, LZI;->h(Lh11;FJLAS1;)Lh11;

    move-result-object v9

    invoke-static {v9, v11, v12, v8}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v8

    sget-object v9, LyV0;->b:LDn;

    const/4 v10, 0x0

    invoke-static {v10, v9}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v9

    iget-wide v11, v0, LfC;->T:J

    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v12

    invoke-static {v0, v8}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v8

    sget-object v15, LUB;->S8:LTB;

    invoke-virtual {v15}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v10, v0, LfC;->S:Z

    if-eqz v10, :cond_19

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_c

    :cond_19
    invoke-virtual {v0}, LfC;->m0()V

    :goto_c
    sget-object v10, LTB;->f:LAb;

    invoke-static {v0, v9, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LTB;->e:LAb;

    invoke-static {v0, v12, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v12, LTB;->g:LAb;

    iget-boolean v1, v0, LfC;->S:Z

    if-nez v1, :cond_1a

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-static {v1, v3}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    :cond_1a
    invoke-static {v11, v0, v11, v12}, LLz;->s(ILfC;ILAb;)V

    :cond_1b
    sget-object v1, LTB;->d:LAb;

    invoke-static {v0, v8, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTA1;->b:LTA1;

    sget-object v8, LyV0;->e:LDn;

    invoke-virtual {v3, v8}, LTA1;->e(Lp7;)Lh11;

    move-result-object v3

    new-instance v8, Lua2;

    invoke-direct {v8, v5, v2}, Lua2;-><init>(LSx0;Z)V

    invoke-interface {v3, v8}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    sget v8, Lq42;->c:F

    const/4 v11, 0x2

    int-to-float v11, v11

    div-float/2addr v8, v11

    const/16 v11, 0x36

    const/4 v2, 0x4

    invoke-static {v8, v0, v11, v2}, LjJ1;->a(FLXB;II)LHu0;

    move-result-object v2

    invoke-static {v3, v5, v2}, LJu0;->a(Lh11;LSx0;LHu0;)Lh11;

    move-result-object v2

    invoke-static {v2, v13, v14, v6}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v2

    sget-object v3, LyV0;->f:LDn;

    const/4 v8, 0x0

    invoke-static {v8, v3}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    iget-wide v13, v0, LfC;->T:J

    invoke-static {v13, v14}, Ljava/lang/Long;->hashCode(J)I

    move-result v8

    invoke-virtual {v0}, LfC;->l()Lsn1;

    move-result-object v11

    invoke-static {v0, v2}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v2

    invoke-virtual {v0}, LfC;->c0()V

    iget-boolean v13, v0, LfC;->S:Z

    if-eqz v13, :cond_1c

    invoke-virtual {v0, v15}, LfC;->k(Lte0;)V

    goto :goto_d

    :cond_1c
    invoke-virtual {v0}, LfC;->m0()V

    :goto_d
    invoke-static {v0, v3, v10}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v11, v9}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v3, v0, LfC;->S:Z

    if-nez v3, :cond_1d

    invoke-virtual {v0}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v3, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1e

    :cond_1d
    invoke-static {v8, v0, v8, v12}, LLz;->s(ILfC;ILAb;)V

    :cond_1e
    invoke-static {v0, v2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v1, 0x4558f502

    invoke-virtual {v0, v1}, LfC;->Y(I)V

    const/4 v8, 0x0

    invoke-virtual {v0, v8}, LfC;->p(Z)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LfC;->p(Z)V

    invoke-virtual {v0, v1}, LfC;->p(Z)V

    :goto_e
    invoke-virtual {v0}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_1f

    new-instance v0, Lo42;

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    invoke-direct/range {v0 .. v7}, Lo42;-><init>(Lh11;ZZLk42;LSx0;LAS1;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1f
    return-void
.end method
