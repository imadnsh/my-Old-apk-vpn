.class public abstract Lvb2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:F

.field public static final b:F

.field public static final c:F

.field public static final d:F

.field public static final e:F

.field public static final f:F

.field public static final g:F

.field public static final h:Lo31;

.field public static final i:Lo31;

.field public static final j:Lo31;

.field public static final k:F


# direct methods
.method static constructor <clinit>()V
    .locals 6

    const/16 v0, 0x65

    int-to-float v0, v0

    sput v0, Lvb2;->a:F

    const/16 v0, 0x45

    int-to-float v0, v0

    sput v0, Lvb2;->b:F

    const/16 v0, 0x24

    int-to-float v0, v0

    sput v0, Lvb2;->c:F

    const/16 v0, 0x18

    int-to-float v0, v0

    sput v0, Lvb2;->d:F

    sput v0, Lvb2;->e:F

    const/16 v0, 0x4a

    int-to-float v0, v0

    sput v0, Lvb2;->f:F

    const/16 v0, 0x30

    int-to-float v0, v0

    sput v0, Lvb2;->g:F

    const/16 v0, 0xc

    new-array v1, v0, [I

    fill-array-data v1, :array_0

    invoke-static {v1}, Lux0;->a([I)Lo31;

    move-result-object v1

    sput-object v1, Lvb2;->h:Lo31;

    new-array v1, v0, [I

    fill-array-data v1, :array_1

    invoke-static {v1}, Lux0;->a([I)Lo31;

    move-result-object v1

    sput-object v1, Lvb2;->i:Lo31;

    new-instance v2, Lo31;

    iget v3, v1, Lo31;->b:I

    invoke-direct {v2, v3}, Lo31;-><init>(I)V

    iget-object v3, v1, Lo31;->a:[I

    iget v1, v1, Lo31;->b:I

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v1, :cond_0

    aget v5, v3, v4

    rem-int/2addr v5, v0

    add-int/2addr v5, v0

    invoke-virtual {v2, v5}, Lo31;->a(I)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    sput-object v2, Lvb2;->j:Lo31;

    int-to-float v0, v0

    sput v0, Lvb2;->k:F

    return-void

    :array_0
    .array-data 4
        0x0
        0x5
        0xa
        0xf
        0x14
        0x19
        0x1e
        0x23
        0x28
        0x2d
        0x32
        0x37
    .end array-data

    :array_1
    .array-data 4
        0xc
        0x1
        0x2
        0x3
        0x4
        0x5
        0x6
        0x7
        0x8
        0x9
        0xa
        0xb
    .end array-data
.end method

.method public static final a(Lxb2;LXa2;LXB;I)V
    .locals 3

    check-cast p2, LfC;

    const v0, -0x37b44575

    invoke-virtual {p2, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p3, 0x6

    if-nez v0, :cond_2

    and-int/lit8 v0, p3, 0x8

    if-nez v0, :cond_0

    invoke-virtual {p2, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    goto :goto_0

    :cond_0
    invoke-virtual {p2, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    :goto_0
    if-eqz v0, :cond_1

    const/4 v0, 0x4

    goto :goto_1

    :cond_1
    const/4 v0, 0x2

    :goto_1
    or-int/2addr v0, p3

    goto :goto_2

    :cond_2
    move v0, p3

    :goto_2
    and-int/lit8 v1, p3, 0x30

    if-nez v1, :cond_4

    invoke-virtual {p2, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/16 v1, 0x20

    goto :goto_3

    :cond_3
    const/16 v1, 0x10

    :goto_3
    or-int/2addr v0, v1

    :cond_4
    and-int/lit8 v0, v0, 0x13

    const/16 v1, 0x12

    if-ne v0, v1, :cond_6

    invoke-virtual {p2}, LfC;->A()Z

    move-result v0

    if-nez v0, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {p2}, LfC;->R()V

    goto :goto_5

    :cond_6
    :goto_4
    sget-object v0, LV82;->a:LYC;

    sget v1, LAb2;->r:I

    invoke-static {p2, v1}, Lsh2;->a(LXB;I)LF92;

    move-result-object v1

    invoke-virtual {v0, v1}, LYC;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v0

    sget-object v1, LTC;->n:LD02;

    sget-object v2, LbJ0;->a:LbJ0;

    invoke-virtual {v1, v2}, LD02;->a(Ljava/lang/Object;)Lfv1;

    move-result-object v1

    filled-new-array {v0, v1}, [Lfv1;

    move-result-object v0

    new-instance v1, Lb7;

    const/16 v2, 0xa

    invoke-direct {v1, v2, p0, p1}, Lb7;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    const v2, -0x1c7c60b5

    invoke-static {v2, v1, p2}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v1

    const/16 v2, 0x38

    invoke-static {v0, v1, p2, v2}, LGz0;->c([Lfv1;Lkotlin/jvm/functions/Function2;LXB;I)V

    :goto_5
    invoke-virtual {p2}, LfC;->r()LND1;

    move-result-object p2

    if-eqz p2, :cond_7

    new-instance v0, Lbb2;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, p3, v1}, Lbb2;-><init>(Lxb2;LXa2;II)V

    iput-object v0, p2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_7
    return-void
.end method

.method public static final b(LF7;LXa2;ZLXB;I)V
    .locals 7

    move-object v5, p3

    check-cast v5, LfC;

    const p3, -0x45bf2dec

    invoke-virtual {v5, p3}, LfC;->a0(I)LfC;

    and-int/lit8 p3, p4, 0x6

    if-nez p3, :cond_1

    invoke-virtual {v5, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_0

    const/4 p3, 0x4

    goto :goto_0

    :cond_0
    const/4 p3, 0x2

    :goto_0
    or-int/2addr p3, p4

    goto :goto_1

    :cond_1
    move p3, p4

    :goto_1
    and-int/lit8 v0, p4, 0x30

    if-nez v0, :cond_3

    invoke-virtual {v5, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const/16 v0, 0x20

    goto :goto_2

    :cond_2
    const/16 v0, 0x10

    :goto_2
    or-int/2addr p3, v0

    :cond_3
    and-int/lit16 v0, p4, 0x180

    if-nez v0, :cond_5

    invoke-virtual {v5, p2}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_4

    const/16 v0, 0x100

    goto :goto_3

    :cond_4
    const/16 v0, 0x80

    :goto_3
    or-int/2addr p3, v0

    :cond_5
    and-int/lit16 p3, p3, 0x93

    const/16 v0, 0x92

    if-ne p3, v0, :cond_7

    invoke-virtual {v5}, LfC;->A()Z

    move-result p3

    if-nez p3, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {v5}, LfC;->R()V

    goto :goto_7

    :cond_7
    :goto_4
    sget-object p3, LTJ1;->a:LSJ1;

    iget-wide v0, p1, LXa2;->a:J

    sget-object v2, Le11;->a:Le11;

    invoke-static {v2, v0, v1, p3}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object p3

    new-instance v0, LDy;

    iget-object v1, p0, LF7;->a:Lxb2;

    invoke-interface {v1}, Lxb2;->c()I

    move-result v1

    invoke-direct {v0, p0, p2, v1}, LDy;-><init>(LF7;ZI)V

    invoke-interface {p3, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p3

    sget v0, LAb2;->a:F

    invoke-static {p3, v0}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object p3

    new-instance v0, Le3;

    const/16 v1, 0x16

    invoke-direct {v0, v1, p0, p1}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-static {p3, v0}, Luh0;->t(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    iget-object p3, p0, LF7;->a:Lxb2;

    invoke-interface {p3}, Lxb2;->c()I

    move-result p3

    const/4 v0, 0x1

    if-ne p3, v0, :cond_8

    sget-object p3, Lvb2;->h:Lo31;

    :goto_5
    move-object v0, p3

    goto :goto_6

    :cond_8
    sget-object p3, Lvb2;->i:Lo31;

    goto :goto_5

    :goto_6
    const/16 p3, 0xc8

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x6

    invoke-static {p3, v2, v3, v4}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v2

    new-instance p3, Lfb2;

    invoke-direct {p3, p1, p0, p2}, Lfb2;-><init>(LXa2;LF7;Z)V

    const v3, -0x3cea9528

    invoke-static {v3, p3, v5}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v4

    const/16 v6, 0x6180

    const/4 v3, 0x0

    invoke-static/range {v0 .. v6}, LC90;->c(Ljava/lang/Object;Lh11;Llf2;Ljava/lang/String;LwB;LXB;I)V

    :goto_7
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_9

    new-instance v0, Lgb2;

    invoke-direct {v0, p0, p1, p2, p4}, Lgb2;-><init>(LF7;LXa2;ZI)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_9
    return-void
.end method

.method public static final c(Lxb2;LXa2;LXB;I)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move-object/from16 v3, p2

    check-cast v3, LfC;

    const v4, 0x2d089e69

    invoke-virtual {v3, v4}, LfC;->a0(I)LfC;

    and-int/lit8 v4, v2, 0x6

    if-nez v4, :cond_2

    and-int/lit8 v4, v2, 0x8

    if-nez v4, :cond_0

    invoke-virtual {v3, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    :goto_0
    if-eqz v4, :cond_1

    const/4 v4, 0x4

    goto :goto_1

    :cond_1
    const/4 v4, 0x2

    :goto_1
    or-int/2addr v4, v2

    goto :goto_2

    :cond_2
    move v4, v2

    :goto_2
    and-int/lit8 v5, v2, 0x30

    if-nez v5, :cond_4

    invoke-virtual {v3, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/16 v5, 0x20

    goto :goto_3

    :cond_3
    const/16 v5, 0x10

    :goto_3
    or-int/2addr v4, v5

    :cond_4
    and-int/lit8 v5, v4, 0x13

    const/16 v6, 0x12

    if-ne v5, v6, :cond_6

    invoke-virtual {v3}, LfC;->A()Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {v3}, LfC;->R()V

    goto/16 :goto_8

    :cond_6
    :goto_4
    sget-object v5, LLh;->d:LHh;

    sget-object v6, LyV0;->n:LBn;

    const/4 v7, 0x6

    invoke-static {v5, v6, v3, v7}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v5

    iget-wide v8, v3, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v8

    sget-object v9, Le11;->a:Le11;

    invoke-static {v3, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v11, v3, LfC;->S:Z

    if-eqz v11, :cond_7

    invoke-virtual {v3, v15}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_7
    invoke-virtual {v3}, LfC;->m0()V

    :goto_5
    sget-object v11, LTB;->f:LAb;

    invoke-static {v3, v5, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->e:LAb;

    invoke-static {v3, v8, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->g:LAb;

    iget-boolean v12, v3, LfC;->S:Z

    if-nez v12, :cond_8

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_9

    :cond_8
    invoke-static {v6, v3, v6, v8}, LLz;->s(ILfC;ILAb;)V

    :cond_9
    sget-object v6, LTB;->d:LAb;

    invoke-static {v3, v10, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    and-int/lit8 v10, v4, 0x7e

    invoke-static {v0, v1, v3, v10}, Lvb2;->a(Lxb2;LXa2;LXB;I)V

    const v10, 0x36d091dc

    invoke-virtual {v3, v10}, LfC;->Y(I)V

    invoke-interface {v0}, Lxb2;->g()Z

    move-result v10

    const/4 v12, 0x1

    const/4 v13, 0x0

    if-nez v10, :cond_d

    move v10, v13

    const/4 v13, 0x0

    const/16 v14, 0xd

    move/from16 v16, v10

    const/4 v10, 0x0

    move-object/from16 v17, v11

    sget v11, Lvb2;->k:F

    move/from16 v18, v12

    const/4 v12, 0x0

    move/from16 p2, v16

    move/from16 v16, v4

    move/from16 v4, p2

    move/from16 p2, v7

    move-object/from16 v7, v17

    invoke-static/range {v9 .. v14}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v10

    sget-object v11, LyV0;->b:LDn;

    invoke-static {v4, v11}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    iget-wide v12, v3, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v3, v10}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v14, v3, LfC;->S:Z

    if-eqz v14, :cond_a

    invoke-virtual {v3, v15}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_a
    invoke-virtual {v3}, LfC;->m0()V

    :goto_6
    invoke-static {v3, v11, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3, v13, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v5, v3, LfC;->S:Z

    if-nez v5, :cond_b

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c

    :cond_b
    invoke-static {v12, v3, v12, v8}, LLz;->s(ILfC;ILAb;)V

    :cond_c
    invoke-static {v3, v10, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget v5, LAb2;->f:F

    sget v6, LAb2;->e:F

    invoke-static {v9, v5, v6}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v5

    shl-int/lit8 v6, v16, 0x3

    and-int/lit8 v7, v6, 0x70

    or-int/lit8 v7, v7, 0x6

    and-int/lit16 v6, v6, 0x380

    or-int/2addr v6, v7

    invoke-static {v5, v0, v1, v3, v6}, Lvb2;->d(Lh11;Lxb2;LXa2;LXB;I)V

    const/4 v5, 0x1

    invoke-virtual {v3, v5}, LfC;->p(Z)V

    goto :goto_7

    :cond_d
    move v5, v12

    move v4, v13

    :goto_7
    invoke-virtual {v3, v4}, LfC;->p(Z)V

    invoke-virtual {v3, v5}, LfC;->p(Z)V

    :goto_8
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v4, Lbb2;

    const/4 v5, 0x1

    invoke-direct {v4, v0, v1, v2, v5}, Lbb2;-><init>(Lxb2;LXa2;II)V

    iput-object v4, v3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_e
    return-void
.end method

.method public static final d(Lh11;Lxb2;LXa2;LXB;I)V
    .locals 16

    move-object/from16 v1, p1

    move/from16 v8, p4

    move-object/from16 v6, p3

    check-cast v6, LfC;

    const v0, 0x4b2ca0b7    # 1.1313335E7f

    invoke-virtual {v6, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v8, 0x6

    if-nez v0, :cond_1

    move-object/from16 v0, p0

    invoke-virtual {v6, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v8

    goto :goto_1

    :cond_1
    move-object/from16 v0, p0

    move v2, v8

    :goto_1
    and-int/lit8 v3, v8, 0x30

    if-nez v3, :cond_4

    and-int/lit8 v3, v8, 0x40

    if-nez v3, :cond_2

    invoke-virtual {v6, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    goto :goto_2

    :cond_2
    invoke-virtual {v6, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v3

    :goto_2
    if-eqz v3, :cond_3

    const/16 v3, 0x20

    goto :goto_3

    :cond_3
    const/16 v3, 0x10

    :goto_3
    or-int/2addr v2, v3

    :cond_4
    and-int/lit16 v3, v8, 0x180

    if-nez v3, :cond_6

    move-object/from16 v3, p2

    invoke-virtual {v6, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    const/16 v4, 0x100

    goto :goto_4

    :cond_5
    const/16 v4, 0x80

    :goto_4
    or-int/2addr v2, v4

    goto :goto_5

    :cond_6
    move-object/from16 v3, p2

    :goto_5
    and-int/lit16 v4, v2, 0x93

    const/16 v5, 0x92

    if-ne v4, v5, :cond_8

    invoke-virtual {v6}, LfC;->A()Z

    move-result v4

    if-nez v4, :cond_7

    goto :goto_6

    :cond_7
    invoke-virtual {v6}, LfC;->R()V

    goto :goto_7

    :cond_8
    :goto_6
    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    sget-object v5, LWB;->a:LZ81;

    if-ne v4, v5, :cond_9

    sget-object v4, Li9;->k:Li9;

    invoke-virtual {v6, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v4, LnX0;

    sget v5, LAb2;->l:I

    invoke-static {v6, v5}, LgT1;->a(LXB;I)LAS1;

    move-result-object v5

    const-string v7, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape"

    invoke-static {v5, v7}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v9, v5

    check-cast v9, LSJ1;

    const-wide/16 v10, 0x0

    double-to-float v5, v10

    new-instance v11, LHV;

    invoke-direct {v11, v5}, LHV;-><init>(F)V

    new-instance v12, LHV;

    invoke-direct {v12, v5}, LHV;-><init>(F)V

    const/4 v13, 0x0

    const/16 v14, 0x9

    const/4 v10, 0x0

    invoke-static/range {v9 .. v14}, LSJ1;->a(LSJ1;LHV;LHV;LHV;LHV;I)LSJ1;

    move-result-object v7

    new-instance v10, LHV;

    invoke-direct {v10, v5}, LHV;-><init>(F)V

    new-instance v13, LHV;

    invoke-direct {v13, v5}, LHV;-><init>(F)V

    const/4 v14, 0x6

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v9 .. v14}, LSJ1;->a(LSJ1;LHV;LHV;LHV;LHV;I)LSJ1;

    move-result-object v5

    and-int/lit8 v9, v2, 0xe

    or-int/lit16 v9, v9, 0xc00

    and-int/lit8 v10, v2, 0x70

    or-int/2addr v9, v10

    and-int/lit16 v2, v2, 0x380

    or-int/2addr v2, v9

    move-object v15, v7

    move v7, v2

    move-object v2, v3

    move-object v3, v4

    move-object v4, v15

    invoke-static/range {v0 .. v7}, Lvb2;->f(Lh11;Lxb2;LXa2;LnX0;LSJ1;LSJ1;LXB;I)V

    :goto_7
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_a

    new-instance v0, Lmb2;

    const/4 v5, 0x0

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move v4, v8

    invoke-direct/range {v0 .. v5}, Lmb2;-><init>(Lh11;Lxb2;LXa2;II)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static final e(LF7;Lh11;LXa2;ZLXB;I)V
    .locals 8

    check-cast p4, LfC;

    const v0, 0x555f4751

    invoke-virtual {p4, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p5, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    goto :goto_1

    :cond_1
    move v0, p5

    :goto_1
    and-int/lit8 v1, p5, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p5, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p4, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, p5, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {p4, p3}, LfC;->g(Z)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v0, 0x493

    const/16 v2, 0x492

    if-ne v1, v2, :cond_9

    invoke-virtual {p4}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {p4}, LfC;->R()V

    move-object v2, p1

    goto/16 :goto_8

    :cond_9
    :goto_5
    invoke-virtual {p4}, LfC;->T()V

    and-int/lit8 v1, p5, 0x1

    if-eqz v1, :cond_b

    invoke-virtual {p4}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {p4}, LfC;->R()V

    :cond_b
    :goto_6
    invoke-virtual {p4}, LfC;->q()V

    sget v6, Lvb2;->d:F

    const/4 v7, 0x7

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v2, p1

    invoke-static/range {v2 .. v7}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object p1

    sget-object v1, LyV0;->l:LCn;

    sget-object v3, LLh;->a:LV81;

    const/16 v4, 0x30

    invoke-static {v3, v1, p4, v4}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v1

    iget-wide v3, p4, LfC;->T:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {p4}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p4, p1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object p1

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {p4}, LfC;->c0()V

    iget-boolean v6, p4, LfC;->S:Z

    if-eqz v6, :cond_c

    invoke-virtual {p4, v5}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_c
    invoke-virtual {p4}, LfC;->m0()V

    :goto_7
    sget-object v5, LTB;->f:LAb;

    invoke-static {p4, v1, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {p4, v4, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->g:LAb;

    iget-boolean v4, p4, LfC;->S:Z

    if-nez v4, :cond_d

    invoke-virtual {p4}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_e

    :cond_d
    invoke-static {v3, p4, v3, v1}, LLz;->s(ILfC;ILAb;)V

    :cond_e
    sget-object v1, LTB;->d:LAb;

    invoke-static {p4, p1, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    and-int/lit8 p1, v0, 0xe

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v1, v0, 0x70

    or-int/2addr p1, v1

    invoke-static {p0, p2, p4, p1}, Lvb2;->c(Lxb2;LXa2;LXB;I)V

    sget-object v1, Le11;->a:Le11;

    sget v3, Lvb2;->c:F

    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v1

    invoke-static {p4, v1}, LGz0;->q(LXB;Lh11;)V

    and-int/lit16 v0, v0, 0x380

    or-int/2addr p1, v0

    invoke-static {p0, p2, p3, p4, p1}, Lvb2;->b(LF7;LXa2;ZLXB;I)V

    const/4 p1, 0x1

    invoke-virtual {p4, p1}, LfC;->p(Z)V

    :goto_8
    invoke-virtual {p4}, LfC;->r()LND1;

    move-result-object p1

    if-eqz p1, :cond_f

    new-instance v1, Lob2;

    const/4 v7, 0x0

    move-object v4, p2

    move v5, p3

    move v6, p5

    move-object v3, v2

    move-object v2, p0

    invoke-direct/range {v1 .. v7}, Lob2;-><init>(LF7;Lh11;LXa2;ZII)V

    iput-object v1, p1, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_f
    return-void
.end method

.method public static final f(Lh11;Lxb2;LXa2;LnX0;LSJ1;LSJ1;LXB;I)V
    .locals 17

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object/from16 v6, p2

    move-object/from16 v0, p3

    move/from16 v10, p7

    move-object/from16 v8, p6

    check-cast v8, LfC;

    const v3, 0x51e9446d

    invoke-virtual {v8, v3}, LfC;->a0(I)LfC;

    and-int/lit8 v3, v10, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v8, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v10

    goto :goto_1

    :cond_1
    move v3, v10

    :goto_1
    and-int/lit8 v4, v10, 0x30

    if-nez v4, :cond_4

    and-int/lit8 v4, v10, 0x40

    if-nez v4, :cond_2

    invoke-virtual {v8, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_2

    :cond_2
    invoke-virtual {v8, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    :goto_2
    if-eqz v4, :cond_3

    const/16 v4, 0x20

    goto :goto_3

    :cond_3
    const/16 v4, 0x10

    :goto_3
    or-int/2addr v3, v4

    :cond_4
    and-int/lit16 v4, v10, 0x180

    if-nez v4, :cond_6

    invoke-virtual {v8, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_5

    const/16 v4, 0x100

    goto :goto_4

    :cond_5
    const/16 v4, 0x80

    :goto_4
    or-int/2addr v3, v4

    :cond_6
    and-int/lit16 v4, v10, 0xc00

    if-nez v4, :cond_8

    invoke-virtual {v8, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_7

    const/16 v4, 0x800

    goto :goto_5

    :cond_7
    const/16 v4, 0x400

    :goto_5
    or-int/2addr v3, v4

    :cond_8
    and-int/lit16 v4, v10, 0x6000

    if-nez v4, :cond_a

    move-object/from16 v4, p4

    invoke-virtual {v8, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_9

    const/16 v5, 0x4000

    goto :goto_6

    :cond_9
    const/16 v5, 0x2000

    :goto_6
    or-int/2addr v3, v5

    goto :goto_7

    :cond_a
    move-object/from16 v4, p4

    :goto_7
    const/high16 v5, 0x30000

    and-int/2addr v5, v10

    move-object/from16 v12, p5

    if-nez v5, :cond_c

    invoke-virtual {v8, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_b

    const/high16 v5, 0x20000

    goto :goto_8

    :cond_b
    const/high16 v5, 0x10000

    :goto_8
    or-int/2addr v3, v5

    :cond_c
    move v13, v3

    const v3, 0x12493

    and-int/2addr v3, v13

    const v5, 0x12492

    if-ne v3, v5, :cond_e

    invoke-virtual {v8}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_d

    goto :goto_9

    :cond_d
    invoke-virtual {v8}, LfC;->R()V

    goto/16 :goto_f

    :cond_e
    :goto_9
    sget v3, LAb2;->g:F

    iget-wide v14, v6, LXa2;->d:J

    new-instance v5, LAX1;

    invoke-direct {v5, v14, v15}, LAX1;-><init>(J)V

    sget v7, LAb2;->l:I

    invoke-static {v8, v7}, LgT1;->a(LXB;I)LAS1;

    move-result-object v7

    const-string v9, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape"

    invoke-static {v7, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, LSJ1;

    const v9, 0x7f130185

    invoke-static {v8, v9}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v14

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    sget-object v11, LWB;->a:LZ81;

    if-nez v14, :cond_f

    if-ne v15, v11, :cond_10

    :cond_f
    new-instance v15, La7;

    const/16 v14, 0xa

    invoke-direct {v15, v9, v14}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v8, v15}, LfC;->j0(Ljava/lang/Object;)V

    :cond_10
    check-cast v15, Lkotlin/jvm/functions/Function1;

    const/4 v14, 0x0

    invoke-static {v1, v14, v15}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v9

    new-instance v15, LNL1;

    const/16 v1, 0xe

    invoke-direct {v15, v1}, LNL1;-><init>(I)V

    invoke-static {v9, v14, v15}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    invoke-static {v1, v3, v5, v7}, LZI;->i(Lh11;FLRq;LAS1;)Lh11;

    move-result-object v1

    iget-wide v14, v8, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {v8}, LfC;->l()Lsn1;

    move-result-object v5

    invoke-static {v8, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {v8}, LfC;->c0()V

    iget-boolean v9, v8, LfC;->S:Z

    if-eqz v9, :cond_11

    invoke-virtual {v8, v7}, LfC;->k(Lte0;)V

    goto :goto_a

    :cond_11
    invoke-virtual {v8}, LfC;->m0()V

    :goto_a
    sget-object v7, LTB;->f:LAb;

    invoke-static {v8, v0, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->e:LAb;

    invoke-static {v8, v5, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->g:LAb;

    iget-boolean v7, v8, LfC;->S:Z

    if-nez v7, :cond_12

    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v7, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v7

    if-nez v7, :cond_13

    :cond_12
    invoke-static {v3, v8, v3, v5}, LLz;->s(ILfC;ILAb;)V

    :cond_13
    sget-object v3, LTB;->d:LAb;

    invoke-static {v8, v1, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-interface {v2}, Lxb2;->i()Z

    move-result v1

    const/4 v14, 0x1

    xor-int/lit8 v3, v1, 0x1

    and-int/lit8 v1, v13, 0x70

    const/16 v5, 0x20

    if-eq v1, v5, :cond_15

    and-int/lit8 v5, v13, 0x40

    if-eqz v5, :cond_14

    invoke-virtual {v8, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_14

    goto :goto_b

    :cond_14
    const/4 v5, 0x0

    goto :goto_c

    :cond_15
    :goto_b
    move v5, v14

    :goto_c
    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    if-nez v5, :cond_16

    if-ne v7, v11, :cond_17

    :cond_16
    new-instance v7, Lpb2;

    const/4 v5, 0x0

    invoke-direct {v7, v5, v2}, Lpb2;-><init>(ILxb2;)V

    invoke-virtual {v8, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_17
    move-object v5, v7

    check-cast v5, Lte0;

    sget-object v7, LDB;->a:LwB;

    shr-int/lit8 v9, v13, 0x9

    and-int/lit8 v9, v9, 0x70

    or-int/lit16 v9, v9, 0x6000

    shl-int/lit8 v15, v13, 0x3

    and-int/lit16 v15, v15, 0x1c00

    or-int/2addr v9, v15

    invoke-static/range {v3 .. v9}, Lvb2;->h(ZLSJ1;Lte0;LXa2;LwB;LXB;I)V

    sget-object v3, Le11;->a:Le11;

    const-string v4, "Spacer"

    invoke-static {v3, v4}, LHP;->E(Lh11;Ljava/lang/Object;)Lh11;

    move-result-object v3

    new-instance v4, Lew2;

    const/high16 v5, 0x40000000    # 2.0f

    invoke-direct {v4, v5}, Lew2;-><init>(F)V

    invoke-interface {v3, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    sget-object v4, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-interface {v3, v4}, Lh11;->then(Lh11;)Lh11;

    move-result-object v3

    iget-wide v4, v6, LXa2;->d:J

    sget-object v7, LeM;->d:Lcl0;

    invoke-static {v3, v4, v5, v7}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v3

    invoke-static {v8, v3}, LGz0;->q(LXB;Lh11;)V

    invoke-interface {v2}, Lxb2;->i()Z

    move-result v3

    const/16 v5, 0x20

    if-eq v1, v5, :cond_19

    and-int/lit8 v1, v13, 0x40

    if-eqz v1, :cond_18

    invoke-virtual {v8, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_18

    goto :goto_d

    :cond_18
    const/16 v16, 0x0

    goto :goto_e

    :cond_19
    :goto_d
    move/from16 v16, v14

    :goto_e
    invoke-virtual {v8}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v16, :cond_1a

    if-ne v1, v11, :cond_1b

    :cond_1a
    new-instance v1, Lpb2;

    const/4 v4, 0x1

    invoke-direct {v1, v4, v2}, Lpb2;-><init>(ILxb2;)V

    invoke-virtual {v8, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1b
    move-object v5, v1

    check-cast v5, Lte0;

    sget-object v7, LDB;->b:LwB;

    shr-int/lit8 v1, v13, 0xc

    and-int/lit8 v1, v1, 0x70

    or-int/lit16 v1, v1, 0x6000

    or-int v9, v1, v15

    move-object v4, v12

    invoke-static/range {v3 .. v9}, Lvb2;->h(ZLSJ1;Lte0;LXa2;LwB;LXB;I)V

    invoke-virtual {v8, v14}, LfC;->p(Z)V

    :goto_f
    invoke-virtual {v8}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_1c

    new-instance v0, LPc;

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move v7, v10

    invoke-direct/range {v0 .. v7}, LPc;-><init>(Lh11;Lxb2;LXa2;LnX0;LSJ1;LSJ1;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_1c
    return-void
.end method

.method public static final g(Lxb2;Lh11;LXa2;ILXB;I)V
    .locals 16

    move-object/from16 v1, p0

    move-object/from16 v6, p4

    check-cast v6, LfC;

    const v0, -0x24e98fb4

    invoke-virtual {v6, v0}, LfC;->a0(I)LfC;

    invoke-virtual {v6, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    const/4 v2, 0x4

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int v0, p5, v0

    or-int/lit16 v0, v0, 0x4b0

    and-int/lit16 v3, v0, 0x493

    const/16 v4, 0x492

    if-ne v3, v4, :cond_2

    invoke-virtual {v6}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v6}, LfC;->R()V

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    goto/16 :goto_8

    :cond_2
    :goto_1
    invoke-virtual {v6}, LfC;->T()V

    and-int/lit8 v3, p5, 0x1

    const/4 v8, 0x0

    const/4 v4, 0x1

    if-eqz v3, :cond_4

    invoke-virtual {v6}, LfC;->y()Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v6}, LfC;->R()V

    and-int/lit16 v0, v0, -0x1f81

    move-object/from16 v3, p1

    move/from16 v9, p3

    move v5, v0

    move-object/from16 v0, p2

    goto :goto_4

    :cond_4
    :goto_2
    invoke-static {v6}, LHP;->n(LXB;)LXa2;

    move-result-object v3

    sget-object v5, LP8;->a:LYC;

    invoke-virtual {v6, v5}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/content/res/Configuration;

    iget v7, v5, Landroid/content/res/Configuration;->screenHeightDp:I

    iget v5, v5, Landroid/content/res/Configuration;->screenWidthDp:I

    if-ge v7, v5, :cond_5

    move v5, v8

    goto :goto_3

    :cond_5
    move v5, v4

    :goto_3
    and-int/lit16 v0, v0, -0x1f81

    sget-object v7, Le11;->a:Le11;

    move v9, v5

    move v5, v0

    move-object v0, v3

    move-object v3, v7

    :goto_4
    invoke-virtual {v6}, LfC;->q()V

    sget-object v7, LP8;->b:LD02;

    invoke-virtual {v6, v7}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Landroid/content/Context;

    const-string v10, "accessibility"

    invoke-virtual {v7, v10}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    const-string v10, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"

    invoke-static {v7, v10}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v6, v4}, LfC;->g(Z)Z

    move-result v10

    invoke-virtual {v6, v4}, LfC;->g(Z)Z

    move-result v11

    or-int/2addr v10, v11

    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    sget-object v12, LWB;->a:LZ81;

    if-nez v10, :cond_6

    if-ne v11, v12, :cond_7

    :cond_6
    new-instance v11, LFP0;

    invoke-direct {v11}, LFP0;-><init>()V

    invoke-virtual {v6, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_7
    check-cast v11, LFP0;

    sget-object v10, LAQ0;->a:Ldv1;

    invoke-virtual {v6, v10}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LXN0;

    invoke-virtual {v6, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    invoke-virtual {v6, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v14

    or-int/2addr v13, v14

    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v13, :cond_8

    if-ne v14, v12, :cond_9

    :cond_8
    new-instance v14, Le3;

    const/4 v13, 0x0

    invoke-direct {v14, v13, v11, v7}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v6, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v14, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v6, v11}, LfC;->f(Ljava/lang/Object;)Z

    move-result v13

    invoke-virtual {v6, v7}, LfC;->h(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v13, v15

    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    if-nez v13, :cond_a

    if-ne v15, v12, :cond_b

    :cond_a
    new-instance v15, Lf3;

    const/4 v13, 0x0

    invoke-direct {v15, v13, v11, v7}, Lf3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v6, v15}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v15, Lte0;

    invoke-static {v10, v14, v15, v6, v8}, LyB2;->h(LXN0;Lkotlin/jvm/functions/Function1;Lte0;LXB;I)V

    and-int/lit8 v5, v5, 0xe

    if-eq v5, v2, :cond_d

    invoke-virtual {v6, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_c

    goto :goto_5

    :cond_c
    move v2, v8

    goto :goto_6

    :cond_d
    :goto_5
    move v2, v4

    :goto_6
    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    if-nez v2, :cond_e

    if-ne v5, v12, :cond_f

    :cond_e
    new-instance v5, LF7;

    invoke-direct {v5, v1}, LF7;-><init>(Lxb2;)V

    invoke-virtual {v6, v5}, LfC;->j0(Ljava/lang/Object;)V

    :cond_f
    move-object v2, v5

    check-cast v2, LF7;

    if-ne v9, v4, :cond_10

    const v5, -0x1419cdde

    invoke-virtual {v6, v5}, LfC;->Y(I)V

    invoke-virtual {v11}, LFP0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    xor-int/2addr v5, v4

    const/16 v7, 0x30

    move-object v4, v0

    invoke-static/range {v2 .. v7}, Lvb2;->k(LF7;Lh11;LXa2;ZLXB;I)V

    invoke-virtual {v6, v8}, LfC;->p(Z)V

    goto :goto_7

    :cond_10
    const v5, -0x1416c6a0

    invoke-virtual {v6, v5}, LfC;->Y(I)V

    invoke-virtual {v11}, LFP0;->getValue()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Boolean;

    invoke-virtual {v5}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v5

    xor-int/2addr v5, v4

    const/16 v7, 0x30

    move-object v4, v0

    invoke-static/range {v2 .. v7}, Lvb2;->e(LF7;Lh11;LXa2;ZLXB;I)V

    invoke-virtual {v6, v8}, LfC;->p(Z)V

    :goto_7
    move-object v2, v3

    move-object v3, v4

    move v4, v9

    :goto_8
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_11

    new-instance v0, Lmb2;

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Lmb2;-><init>(Lxb2;Lh11;LXa2;II)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_11
    return-void
.end method

.method public static final h(ZLSJ1;Lte0;LXa2;LwB;LXB;I)V
    .locals 17

    move/from16 v1, p0

    move-object/from16 v4, p3

    move/from16 v6, p6

    move-object/from16 v11, p5

    check-cast v11, LfC;

    const v0, -0x737a8062

    invoke-virtual {v11, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v6, 0x6

    const/4 v2, 0x4

    if-nez v0, :cond_1

    invoke-virtual {v11, v1}, LfC;->g(Z)Z

    move-result v0

    if-eqz v0, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v6

    goto :goto_1

    :cond_1
    move v0, v6

    :goto_1
    and-int/lit8 v3, v6, 0x30

    if-nez v3, :cond_3

    move-object/from16 v3, p1

    invoke-virtual {v11, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x20

    goto :goto_2

    :cond_2
    const/16 v5, 0x10

    :goto_2
    or-int/2addr v0, v5

    goto :goto_3

    :cond_3
    move-object/from16 v3, p1

    :goto_3
    and-int/lit16 v5, v6, 0x180

    if-nez v5, :cond_5

    move-object/from16 v5, p2

    invoke-virtual {v11, v5}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_4

    const/16 v7, 0x100

    goto :goto_4

    :cond_4
    const/16 v7, 0x80

    :goto_4
    or-int/2addr v0, v7

    goto :goto_5

    :cond_5
    move-object/from16 v5, p2

    :goto_5
    and-int/lit16 v7, v6, 0xc00

    if-nez v7, :cond_7

    invoke-virtual {v11, v4}, LfC;->f(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_6

    const/16 v7, 0x800

    goto :goto_6

    :cond_6
    const/16 v7, 0x400

    :goto_6
    or-int/2addr v0, v7

    :cond_7
    and-int/lit16 v7, v6, 0x6000

    move-object/from16 v13, p4

    if-nez v7, :cond_9

    invoke-virtual {v11, v13}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_8

    const/16 v7, 0x4000

    goto :goto_7

    :cond_8
    const/16 v7, 0x2000

    :goto_7
    or-int/2addr v0, v7

    :cond_9
    and-int/lit16 v7, v0, 0x2493

    const/16 v8, 0x2492

    if-ne v7, v8, :cond_b

    invoke-virtual {v11}, LfC;->A()Z

    move-result v7

    if-nez v7, :cond_a

    goto :goto_8

    :cond_a
    invoke-virtual {v11}, LfC;->R()V

    goto/16 :goto_e

    :cond_b
    :goto_8
    if-eqz v1, :cond_c

    iget-wide v7, v4, LXa2;->i:J

    :goto_9
    move-wide v9, v7

    goto :goto_a

    :cond_c
    iget-wide v7, v4, LXa2;->j:J

    goto :goto_9

    :goto_a
    if-eqz v1, :cond_d

    iget-wide v7, v4, LXa2;->g:J

    goto :goto_b

    :cond_d
    iget-wide v7, v4, LXa2;->h:J

    :goto_b
    if-eqz v1, :cond_e

    const/4 v12, 0x0

    goto :goto_c

    :cond_e
    const/high16 v12, 0x3f800000    # 1.0f

    :goto_c
    new-instance v14, Lew2;

    invoke-direct {v14, v12}, Lew2;-><init>(F)V

    sget-object v12, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    invoke-interface {v14, v12}, Lh11;->then(Lh11;)Lh11;

    move-result-object v12

    and-int/lit8 v14, v0, 0xe

    const/4 v15, 0x0

    if-ne v14, v2, :cond_f

    const/4 v2, 0x1

    goto :goto_d

    :cond_f
    move v2, v15

    :goto_d
    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-nez v2, :cond_10

    sget-object v2, LWB;->a:LZ81;

    if-ne v14, v2, :cond_11

    :cond_10
    new-instance v14, Lrb2;

    invoke-direct {v14, v1}, Lrb2;-><init>(Z)V

    invoke-virtual {v11, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v14, Lkotlin/jvm/functions/Function1;

    invoke-static {v12, v15, v14}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v2

    int-to-float v12, v15

    new-instance v14, Ltk1;

    invoke-direct {v14, v12, v12, v12, v12}, Ltk1;-><init>(FFFF)V

    const/16 v12, 0xc

    invoke-static/range {v7 .. v12}, LLr;->b(JJLXB;I)LKr;

    move-result-object v7

    shr-int/lit8 v8, v0, 0x6

    and-int/lit8 v8, v8, 0xe

    const/high16 v9, 0xc00000

    or-int/2addr v8, v9

    shl-int/lit8 v9, v0, 0x6

    and-int/lit16 v9, v9, 0x1c00

    or-int/2addr v8, v9

    shl-int/lit8 v0, v0, 0xf

    const/high16 v9, 0x70000000

    and-int/2addr v0, v9

    or-int v15, v8, v0

    const/16 v16, 0x164

    const/4 v9, 0x0

    move-object v8, v2

    move-object v10, v3

    move-object v12, v14

    move-object v14, v11

    move-object v11, v7

    move-object v7, v5

    invoke-static/range {v7 .. v16}, LU51;->f(Lte0;Lh11;ZLAS1;LKr;Lrk1;LHe0;LXB;II)V

    move-object v11, v14

    :goto_e
    invoke-virtual {v11}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_12

    new-instance v0, Lsb2;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    invoke-direct/range {v0 .. v6}, Lsb2;-><init>(ZLSJ1;Lte0;LXa2;LwB;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_12
    return-void
.end method

.method public static final i(Lxb2;LXa2;LXB;I)V
    .locals 19

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move/from16 v2, p3

    move-object/from16 v3, p2

    check-cast v3, LfC;

    const v4, 0x7a77dc3b

    invoke-virtual {v3, v4}, LfC;->a0(I)LfC;

    and-int/lit8 v4, v2, 0x6

    if-nez v4, :cond_2

    and-int/lit8 v4, v2, 0x8

    if-nez v4, :cond_0

    invoke-virtual {v3, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    goto :goto_0

    :cond_0
    invoke-virtual {v3, v0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    :goto_0
    if-eqz v4, :cond_1

    const/4 v4, 0x4

    goto :goto_1

    :cond_1
    const/4 v4, 0x2

    :goto_1
    or-int/2addr v4, v2

    goto :goto_2

    :cond_2
    move v4, v2

    :goto_2
    and-int/lit8 v5, v2, 0x30

    if-nez v5, :cond_4

    invoke-virtual {v3, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/16 v5, 0x20

    goto :goto_3

    :cond_3
    const/16 v5, 0x10

    :goto_3
    or-int/2addr v4, v5

    :cond_4
    and-int/lit8 v5, v4, 0x13

    const/16 v6, 0x12

    if-ne v5, v6, :cond_6

    invoke-virtual {v3}, LfC;->A()Z

    move-result v5

    if-nez v5, :cond_5

    goto :goto_4

    :cond_5
    invoke-virtual {v3}, LfC;->R()V

    goto/16 :goto_8

    :cond_6
    :goto_4
    sget-object v5, LLh;->d:LHh;

    sget-object v6, LyV0;->k:LCn;

    const/4 v7, 0x6

    invoke-static {v5, v6, v3, v7}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v5

    iget-wide v8, v3, LfC;->T:J

    invoke-static {v8, v9}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v8

    sget-object v9, Le11;->a:Le11;

    invoke-static {v3, v9}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    sget-object v11, LUB;->S8:LTB;

    invoke-virtual {v11}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v15, LTB;->b:LQC;

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v11, v3, LfC;->S:Z

    if-eqz v11, :cond_7

    invoke-virtual {v3, v15}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_7
    invoke-virtual {v3}, LfC;->m0()V

    :goto_5
    sget-object v11, LTB;->f:LAb;

    invoke-static {v3, v5, v11}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v5, LTB;->e:LAb;

    invoke-static {v3, v8, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->g:LAb;

    iget-boolean v12, v3, LfC;->S:Z

    if-nez v12, :cond_8

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v13

    invoke-static {v12, v13}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v12

    if-nez v12, :cond_9

    :cond_8
    invoke-static {v6, v3, v6, v8}, LLz;->s(ILfC;ILAb;)V

    :cond_9
    sget-object v6, LTB;->d:LAb;

    invoke-static {v3, v10, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    and-int/lit8 v10, v4, 0x7e

    invoke-static {v0, v1, v3, v10}, Lvb2;->a(Lxb2;LXa2;LXB;I)V

    const v10, -0x2a49e1d6

    invoke-virtual {v3, v10}, LfC;->Y(I)V

    invoke-interface {v0}, Lxb2;->g()Z

    move-result v10

    const/4 v12, 0x1

    const/4 v13, 0x0

    if-nez v10, :cond_d

    move v10, v13

    const/4 v13, 0x0

    const/16 v14, 0xe

    move/from16 v16, v10

    sget v10, Lvb2;->k:F

    move-object/from16 v17, v11

    const/4 v11, 0x0

    move/from16 v18, v12

    const/4 v12, 0x0

    move/from16 p2, v16

    move/from16 v16, v4

    move/from16 v4, p2

    move/from16 p2, v7

    move-object/from16 v7, v17

    invoke-static/range {v9 .. v14}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v10

    sget-object v11, LyV0;->b:LDn;

    invoke-static {v4, v11}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v11

    iget-wide v12, v3, LfC;->T:J

    invoke-static {v12, v13}, Ljava/lang/Long;->hashCode(J)I

    move-result v12

    invoke-virtual {v3}, LfC;->l()Lsn1;

    move-result-object v13

    invoke-static {v3, v10}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v10

    invoke-virtual {v3}, LfC;->c0()V

    iget-boolean v14, v3, LfC;->S:Z

    if-eqz v14, :cond_a

    invoke-virtual {v3, v15}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_a
    invoke-virtual {v3}, LfC;->m0()V

    :goto_6
    invoke-static {v3, v11, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3, v13, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget-boolean v5, v3, LfC;->S:Z

    if-nez v5, :cond_b

    invoke-virtual {v3}, LfC;->L()Ljava/lang/Object;

    move-result-object v5

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v5, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_c

    :cond_b
    invoke-static {v12, v3, v12, v8}, LLz;->s(ILfC;ILAb;)V

    :cond_c
    invoke-static {v3, v10, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget v5, LAb2;->i:F

    sget v6, LAb2;->h:F

    invoke-static {v9, v5, v6}, Landroidx/compose/foundation/layout/b;->m(Lh11;FF)Lh11;

    move-result-object v5

    shl-int/lit8 v6, v16, 0x3

    and-int/lit8 v7, v6, 0x70

    or-int/lit8 v7, v7, 0x6

    and-int/lit16 v6, v6, 0x380

    or-int/2addr v6, v7

    invoke-static {v5, v0, v1, v3, v6}, Lvb2;->j(Lh11;Lxb2;LXa2;LXB;I)V

    const/4 v5, 0x1

    invoke-virtual {v3, v5}, LfC;->p(Z)V

    goto :goto_7

    :cond_d
    move v5, v12

    move v4, v13

    :goto_7
    invoke-virtual {v3, v4}, LfC;->p(Z)V

    invoke-virtual {v3, v5}, LfC;->p(Z)V

    :goto_8
    invoke-virtual {v3}, LfC;->r()LND1;

    move-result-object v3

    if-eqz v3, :cond_e

    new-instance v4, Lbb2;

    const/4 v5, 0x2

    invoke-direct {v4, v0, v1, v2, v5}, Lbb2;-><init>(Lxb2;LXa2;II)V

    iput-object v4, v3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_e
    return-void
.end method

.method public static final j(Lh11;Lxb2;LXa2;LXB;I)V
    .locals 15

    move-object/from16 v1, p1

    move/from16 v8, p4

    move-object/from16 v6, p3

    check-cast v6, LfC;

    const v0, -0x712f30db

    invoke-virtual {v6, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, v8, 0x6

    if-nez v0, :cond_1

    invoke-virtual {v6, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, v8

    goto :goto_1

    :cond_1
    move v0, v8

    :goto_1
    and-int/lit8 v2, v8, 0x30

    if-nez v2, :cond_4

    and-int/lit8 v2, v8, 0x40

    if-nez v2, :cond_2

    invoke-virtual {v6, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    goto :goto_2

    :cond_2
    invoke-virtual {v6, v1}, LfC;->h(Ljava/lang/Object;)Z

    move-result v2

    :goto_2
    if-eqz v2, :cond_3

    const/16 v2, 0x20

    goto :goto_3

    :cond_3
    const/16 v2, 0x10

    :goto_3
    or-int/2addr v0, v2

    :cond_4
    and-int/lit16 v2, v8, 0x180

    if-nez v2, :cond_6

    move-object/from16 v2, p2

    invoke-virtual {v6, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_5

    const/16 v3, 0x100

    goto :goto_4

    :cond_5
    const/16 v3, 0x80

    :goto_4
    or-int/2addr v0, v3

    goto :goto_5

    :cond_6
    move-object/from16 v2, p2

    :goto_5
    and-int/lit16 v3, v0, 0x93

    const/16 v4, 0x92

    if-ne v3, v4, :cond_8

    invoke-virtual {v6}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_7

    goto :goto_6

    :cond_7
    invoke-virtual {v6}, LfC;->R()V

    goto :goto_7

    :cond_8
    :goto_6
    invoke-virtual {v6}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    sget-object v4, LWB;->a:LZ81;

    if-ne v3, v4, :cond_9

    sget-object v3, Li9;->l:Li9;

    invoke-virtual {v6, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v3, LnX0;

    sget v4, LAb2;->l:I

    invoke-static {v6, v4}, LgT1;->a(LXB;I)LAS1;

    move-result-object v4

    const-string v5, "null cannot be cast to non-null type androidx.compose.foundation.shape.CornerBasedShape"

    invoke-static {v4, v5}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v9, v4

    check-cast v9, LSJ1;

    invoke-static {v9}, LgT1;->b(LSJ1;)LSJ1;

    move-result-object v4

    const-wide/16 v10, 0x0

    double-to-float v5, v10

    new-instance v10, LHV;

    invoke-direct {v10, v5}, LHV;-><init>(F)V

    new-instance v11, LHV;

    invoke-direct {v11, v5}, LHV;-><init>(F)V

    const/4 v13, 0x0

    const/16 v14, 0xc

    const/4 v12, 0x0

    invoke-static/range {v9 .. v14}, LSJ1;->a(LSJ1;LHV;LHV;LHV;LHV;I)LSJ1;

    move-result-object v5

    and-int/lit8 v7, v0, 0xe

    or-int/lit16 v7, v7, 0xc00

    and-int/lit8 v9, v0, 0x70

    or-int/2addr v7, v9

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v7, v0

    move-object v0, p0

    invoke-static/range {v0 .. v7}, Lvb2;->f(Lh11;Lxb2;LXa2;LnX0;LSJ1;LSJ1;LXB;I)V

    :goto_7
    invoke-virtual {v6}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_a

    new-instance v0, Lmb2;

    const/4 v5, 0x2

    move-object v1, p0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move v4, v8

    invoke-direct/range {v0 .. v5}, Lmb2;-><init>(Lh11;Lxb2;LXa2;II)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_a
    return-void
.end method

.method public static final k(LF7;Lh11;LXa2;ZLXB;I)V
    .locals 7

    check-cast p4, LfC;

    const v0, 0x4a7b40bf    # 4116527.8f

    invoke-virtual {p4, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p5, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p4, p0}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p5

    goto :goto_1

    :cond_1
    move v0, p5

    :goto_1
    and-int/lit8 v1, p5, 0x30

    if-nez v1, :cond_3

    invoke-virtual {p4, p1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x20

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p5, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p4, p2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, p5, 0xc00

    if-nez v1, :cond_7

    invoke-virtual {p4, p3}, LfC;->g(Z)Z

    move-result v1

    if-eqz v1, :cond_6

    const/16 v1, 0x800

    goto :goto_4

    :cond_6
    const/16 v1, 0x400

    :goto_4
    or-int/2addr v0, v1

    :cond_7
    and-int/lit16 v1, v0, 0x493

    const/16 v2, 0x492

    if-ne v1, v2, :cond_9

    invoke-virtual {p4}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_8

    goto :goto_5

    :cond_8
    invoke-virtual {p4}, LfC;->R()V

    goto/16 :goto_8

    :cond_9
    :goto_5
    invoke-virtual {p4}, LfC;->T()V

    and-int/lit8 v1, p5, 0x1

    if-eqz v1, :cond_b

    invoke-virtual {p4}, LfC;->y()Z

    move-result v1

    if-eqz v1, :cond_a

    goto :goto_6

    :cond_a
    invoke-virtual {p4}, LfC;->R()V

    :cond_b
    :goto_6
    invoke-virtual {p4}, LfC;->q()V

    sget-object v1, LLj1;->F:LLj1;

    const/4 v2, 0x0

    invoke-static {p1, v2, v1}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v1

    sget-object v2, LyV0;->o:LBn;

    sget-object v3, LLh;->c:LW81;

    const/16 v4, 0x30

    invoke-static {v3, v2, p4, v4}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v2

    iget-wide v3, p4, LfC;->T:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {p4}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p4, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {p4}, LfC;->c0()V

    iget-boolean v6, p4, LfC;->S:Z

    if-eqz v6, :cond_c

    invoke-virtual {p4, v5}, LfC;->k(Lte0;)V

    goto :goto_7

    :cond_c
    invoke-virtual {p4}, LfC;->m0()V

    :goto_7
    sget-object v5, LTB;->f:LAb;

    invoke-static {p4, v2, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {p4, v4, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->g:LAb;

    iget-boolean v4, p4, LfC;->S:Z

    if-nez v4, :cond_d

    invoke-virtual {p4}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-static {v4, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_e

    :cond_d
    invoke-static {v3, p4, v3, v2}, LLz;->s(ILfC;ILAb;)V

    :cond_e
    sget-object v2, LTB;->d:LAb;

    invoke-static {p4, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    and-int/lit8 v1, v0, 0xe

    shr-int/lit8 v0, v0, 0x3

    and-int/lit8 v2, v0, 0x70

    or-int/2addr v1, v2

    invoke-static {p0, p2, p4, v1}, Lvb2;->i(Lxb2;LXa2;LXB;I)V

    sget v2, Lvb2;->c:F

    sget-object v3, Le11;->a:Le11;

    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v2

    invoke-static {p4, v2}, LGz0;->q(LXB;Lh11;)V

    and-int/lit16 v0, v0, 0x380

    or-int/2addr v0, v1

    invoke-static {p0, p2, p3, p4, v0}, Lvb2;->b(LF7;LXa2;ZLXB;I)V

    sget v0, Lvb2;->d:F

    invoke-static {v3, v0}, Landroidx/compose/foundation/layout/b;->e(Lh11;F)Lh11;

    move-result-object v0

    invoke-static {p4, v0}, LGz0;->q(LXB;Lh11;)V

    const/4 v0, 0x1

    invoke-virtual {p4, v0}, LfC;->p(Z)V

    :goto_8
    invoke-virtual {p4}, LfC;->r()LND1;

    move-result-object p4

    if-eqz p4, :cond_f

    new-instance v0, Lob2;

    const/4 v6, 0x1

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move v4, p3

    move v5, p5

    invoke-direct/range {v0 .. v6}, Lob2;-><init>(LF7;Lh11;LXa2;ZII)V

    iput-object v0, p4, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_f
    return-void
.end method

.method public static final l(Lh11;FLwB;LXB;I)V
    .locals 8

    check-cast p3, LfC;

    const v0, 0x5c474950

    invoke-virtual {p3, v0}, LfC;->a0(I)LfC;

    and-int/lit8 v0, p4, 0x6

    if-nez v0, :cond_1

    invoke-virtual {p3, p0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    goto :goto_1

    :cond_1
    move v0, p4

    :goto_1
    and-int/lit8 v1, p4, 0x30

    const/16 v2, 0x20

    if-nez v1, :cond_3

    invoke-virtual {p3, p1}, LfC;->c(F)Z

    move-result v1

    if-eqz v1, :cond_2

    move v1, v2

    goto :goto_2

    :cond_2
    const/16 v1, 0x10

    :goto_2
    or-int/2addr v0, v1

    :cond_3
    and-int/lit16 v1, p4, 0x180

    if-nez v1, :cond_5

    invoke-virtual {p3, p2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/16 v1, 0x100

    goto :goto_3

    :cond_4
    const/16 v1, 0x80

    :goto_3
    or-int/2addr v0, v1

    :cond_5
    and-int/lit16 v1, v0, 0x93

    const/16 v3, 0x92

    if-ne v1, v3, :cond_7

    invoke-virtual {p3}, LfC;->A()Z

    move-result v1

    if-nez v1, :cond_6

    goto :goto_4

    :cond_6
    invoke-virtual {p3}, LfC;->R()V

    goto/16 :goto_7

    :cond_7
    :goto_4
    and-int/lit8 v1, v0, 0x70

    const/4 v3, 0x1

    if-ne v1, v2, :cond_8

    move v1, v3

    goto :goto_5

    :cond_8
    const/4 v1, 0x0

    :goto_5
    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v1, :cond_9

    sget-object v1, LWB;->a:LZ81;

    if-ne v2, v1, :cond_a

    :cond_9
    new-instance v2, LZa2;

    invoke-direct {v2, p1}, LZa2;-><init>(F)V

    invoke-virtual {p3, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    check-cast v2, LnX0;

    shr-int/lit8 v1, v0, 0x6

    and-int/lit8 v1, v1, 0xe

    shl-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v0, v1

    iget-wide v4, p3, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v1

    invoke-virtual {p3}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {p3, p0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v5

    sget-object v6, LUB;->S8:LTB;

    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v6, LTB;->b:LQC;

    shl-int/lit8 v0, v0, 0x6

    and-int/lit16 v0, v0, 0x380

    or-int/lit8 v0, v0, 0x6

    invoke-virtual {p3}, LfC;->c0()V

    iget-boolean v7, p3, LfC;->S:Z

    if-eqz v7, :cond_b

    invoke-virtual {p3, v6}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_b
    invoke-virtual {p3}, LfC;->m0()V

    :goto_6
    sget-object v6, LTB;->f:LAb;

    invoke-static {p3, v2, v6}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {p3, v4, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->g:LAb;

    iget-boolean v4, p3, LfC;->S:Z

    if-nez v4, :cond_c

    invoke-virtual {p3}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-static {v4, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_d

    :cond_c
    invoke-static {v1, p3, v1, v2}, LLz;->s(ILfC;ILAb;)V

    :cond_d
    sget-object v1, LTB;->d:LAb;

    invoke-static {p3, v5, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    shr-int/lit8 v0, v0, 0x6

    and-int/lit8 v0, v0, 0xe

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p2, p3, v0}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p3, v3}, LfC;->p(Z)V

    :goto_7
    invoke-virtual {p3}, LfC;->r()LND1;

    move-result-object p3

    if-eqz p3, :cond_e

    new-instance v0, Lab2;

    invoke-direct {v0, p0, p1, p2, p4}, Lab2;-><init>(Lh11;FLwB;I)V

    iput-object v0, p3, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_e
    return-void
.end method

.method public static final m(Lh11;LF7;IZLXB;I)V
    .locals 33

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v0, p2

    move/from16 v10, p5

    move-object/from16 v11, p4

    check-cast v11, LfC;

    const v3, -0xc53485f

    invoke-virtual {v11, v3}, LfC;->a0(I)LfC;

    and-int/lit8 v3, v10, 0x6

    if-nez v3, :cond_1

    invoke-virtual {v11, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int/2addr v3, v10

    goto :goto_1

    :cond_1
    move v3, v10

    :goto_1
    and-int/lit8 v4, v10, 0x30

    if-nez v4, :cond_3

    invoke-virtual {v11, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_2

    const/16 v4, 0x20

    goto :goto_2

    :cond_2
    const/16 v4, 0x10

    :goto_2
    or-int/2addr v3, v4

    :cond_3
    and-int/lit16 v4, v10, 0x180

    if-nez v4, :cond_5

    invoke-virtual {v11, v0}, LfC;->d(I)Z

    move-result v4

    if-eqz v4, :cond_4

    const/16 v4, 0x100

    goto :goto_3

    :cond_4
    const/16 v4, 0x80

    :goto_3
    or-int/2addr v3, v4

    :cond_5
    and-int/lit16 v4, v10, 0xc00

    if-nez v4, :cond_7

    move/from16 v4, p3

    invoke-virtual {v11, v4}, LfC;->g(Z)Z

    move-result v6

    if-eqz v6, :cond_6

    const/16 v6, 0x800

    goto :goto_4

    :cond_6
    const/16 v6, 0x400

    :goto_4
    or-int/2addr v3, v6

    goto :goto_5

    :cond_7
    move/from16 v4, p3

    :goto_5
    and-int/lit16 v6, v3, 0x493

    const/16 v7, 0x492

    if-ne v6, v7, :cond_9

    invoke-virtual {v11}, LfC;->A()Z

    move-result v6

    if-nez v6, :cond_8

    goto :goto_6

    :cond_8
    invoke-virtual {v11}, LfC;->R()V

    move-object v1, v11

    goto/16 :goto_a

    :cond_9
    :goto_6
    sget v6, LAb2;->a:F

    const/4 v12, 0x1

    invoke-static {v11, v12}, Lsh2;->a(LXB;I)LF92;

    move-result-object v28

    sget-object v6, LTC;->h:LD02;

    invoke-virtual {v11, v6}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LcR;

    sget v7, Lvb2;->f:F

    invoke-interface {v6, v7}, LcR;->f0(F)F

    move-result v6

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v7

    const-wide/16 v8, 0x0

    sget-object v13, LWB;->a:LZ81;

    if-ne v7, v13, :cond_a

    new-instance v7, Lsd1;

    invoke-direct {v7, v8, v9}, Lsd1;-><init>(J)V

    invoke-static {v7}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v7

    invoke-virtual {v11, v7}, LfC;->j0(Ljava/lang/Object;)V

    :cond_a
    check-cast v7, LV31;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v14

    if-ne v14, v13, :cond_b

    new-instance v14, Lyx0;

    invoke-direct {v14, v8, v9}, Lyx0;-><init>(J)V

    invoke-static {v14}, Lje0;->I(Ljava/lang/Object;)LOl1;

    move-result-object v14

    invoke-virtual {v11, v14}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    move-object v9, v14

    check-cast v9, LV31;

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v8

    if-ne v8, v13, :cond_c

    invoke-static {v11}, LGz0;->H(LXB;)LSG;

    move-result-object v8

    new-instance v14, LUC;

    invoke-direct {v14, v8}, LUC;-><init>(LSG;)V

    invoke-virtual {v11, v14}, LfC;->j0(Ljava/lang/Object;)V

    move-object v8, v14

    :cond_c
    check-cast v8, LUC;

    iget-object v8, v8, LUC;->a:LSG;

    iget-object v14, v2, LF7;->a:Lxb2;

    invoke-interface {v14}, Lxb2;->c()I

    move-result v15

    invoke-interface {v14}, Lxb2;->g()Z

    move-result v5

    invoke-static {v15, v5, v0, v11}, Lvb2;->s(IZILXB;)Ljava/lang/String;

    move-result-object v15

    const/4 v5, 0x7

    invoke-static {v0, v5}, Lft;->a(II)Ljava/lang/String;

    move-result-object v10

    invoke-interface {v14}, Lxb2;->c()I

    move-result v5

    if-ne v5, v12, :cond_d

    invoke-interface {v14}, Lxb2;->f()I

    move-result v5

    const/4 v14, 0x7

    invoke-static {v5, v14}, Lft;->a(II)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    goto :goto_7

    :cond_d
    const/4 v5, 0x7

    invoke-interface {v14}, Lxb2;->h()I

    move-result v14

    invoke-static {v14, v5}, Lft;->a(II)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    :goto_7
    sget-object v14, LyV0;->f:LDn;

    sget-object v16, LTx0;->a:LD02;

    sget-object v12, Lx01;->a:Lx01;

    invoke-interface {v1, v12}, Lh11;->then(Lh11;)Lh11;

    move-result-object v12

    sget v0, Lvb2;->g:F

    invoke-static {v12, v0}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v0

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v12

    if-ne v12, v13, :cond_e

    new-instance v12, Le3;

    const/16 v1, 0x15

    invoke-direct {v12, v1, v9, v7}, Le3;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v11, v12}, LfC;->j0(Ljava/lang/Object;)V

    :cond_e
    check-cast v12, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v12}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v12, 0x1

    invoke-static {v0, v12, v1}, LIK1;->b0(Lh11;ZLs31;)Lh11;

    move-result-object v0

    invoke-virtual {v11, v8}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v11, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v12

    or-int/2addr v1, v12

    invoke-virtual {v11, v6}, LfC;->c(F)Z

    move-result v12

    or-int/2addr v1, v12

    and-int/lit16 v3, v3, 0x1c00

    const/16 v12, 0x800

    if-ne v3, v12, :cond_f

    const/4 v12, 0x1

    goto :goto_8

    :cond_f
    const/4 v12, 0x0

    :goto_8
    or-int/2addr v1, v12

    invoke-virtual {v11, v5}, LfC;->g(Z)Z

    move-result v3

    or-int/2addr v1, v3

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v1, :cond_10

    if-ne v3, v13, :cond_11

    :cond_10
    new-instance v2, Ljb2;

    move-object v3, v7

    move v7, v4

    move-object v4, v8

    move-object v8, v3

    move v3, v5

    move-object/from16 v5, p1

    invoke-direct/range {v2 .. v9}, Ljb2;-><init>(ZLSG;LF7;FZLV31;LV31;)V

    invoke-virtual {v11, v2}, LfC;->j0(Ljava/lang/Object;)V

    move-object v3, v2

    :cond_11
    check-cast v3, Lkotlin/jvm/functions/Function1;

    const/4 v12, 0x1

    invoke-static {v0, v12, v3}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1, v14}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v1

    iget-wide v2, v11, LfC;->T:J

    invoke-static {v2, v3}, Ljava/lang/Long;->hashCode(J)I

    move-result v2

    invoke-virtual {v11}, LfC;->l()Lsn1;

    move-result-object v3

    invoke-static {v11, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    sget-object v4, LUB;->S8:LTB;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v4, LTB;->b:LQC;

    invoke-virtual {v11}, LfC;->c0()V

    iget-boolean v5, v11, LfC;->S:Z

    if-eqz v5, :cond_12

    invoke-virtual {v11, v4}, LfC;->k(Lte0;)V

    goto :goto_9

    :cond_12
    invoke-virtual {v11}, LfC;->m0()V

    :goto_9
    sget-object v4, LTB;->f:LAb;

    invoke-static {v11, v1, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->e:LAb;

    invoke-static {v11, v3, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v1, LTB;->g:LAb;

    iget-boolean v3, v11, LfC;->S:Z

    if-nez v3, :cond_13

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-static {v3, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_14

    :cond_13
    invoke-static {v2, v11, v2, v1}, LLz;->s(ILfC;ILAb;)V

    :cond_14
    sget-object v1, LTB;->d:LAb;

    invoke-static {v11, v0, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-virtual {v11, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v0

    invoke-virtual {v11}, LfC;->L()Ljava/lang/Object;

    move-result-object v1

    if-nez v0, :cond_15

    if-ne v1, v13, :cond_16

    :cond_15
    new-instance v1, La7;

    const/16 v0, 0x9

    invoke-direct {v1, v15, v0}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v11, v1}, LfC;->j0(Ljava/lang/Object;)V

    :cond_16
    check-cast v1, Lkotlin/jvm/functions/Function1;

    sget-object v0, Le11;->a:Le11;

    invoke-static {v0, v1}, LNP1;->b(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    const/16 v31, 0x0

    const v32, 0xfffc

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    const-wide/16 v18, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v30, 0x0

    move/from16 v29, v12

    move-object v12, v0

    move/from16 v0, v29

    move-object/from16 v29, v11

    move-object v11, v10

    invoke-static/range {v11 .. v32}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v1, v29

    invoke-virtual {v1, v0}, LfC;->p(Z)V

    :goto_a
    invoke-virtual {v1}, LfC;->r()LND1;

    move-result-object v6

    if-eqz v6, :cond_17

    new-instance v0, Lkb2;

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move/from16 v5, p5

    invoke-direct/range {v0 .. v5}, Lkb2;-><init>(Lh11;LF7;IZI)V

    iput-object v0, v6, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_17
    return-void
.end method

.method public static final n(Lh11;LXB;I)V
    .locals 25

    move-object/from16 v0, p0

    move/from16 v1, p2

    move-object/from16 v2, p1

    check-cast v2, LfC;

    const v3, 0x7d35befe

    invoke-virtual {v2, v3}, LfC;->a0(I)LfC;

    and-int/lit8 v3, v1, 0x6

    const/4 v4, 0x2

    if-nez v3, :cond_1

    invoke-virtual {v2, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    move v3, v4

    :goto_0
    or-int/2addr v3, v1

    goto :goto_1

    :cond_1
    move v3, v1

    :goto_1
    and-int/lit8 v3, v3, 0x3

    if-ne v3, v4, :cond_3

    invoke-virtual {v2}, LfC;->A()Z

    move-result v3

    if-nez v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, LfC;->R()V

    goto/16 :goto_4

    :cond_3
    :goto_2
    sget-object v3, LV82;->a:LYC;

    invoke-virtual {v2, v3}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object v3

    move-object v4, v3

    check-cast v4, LF92;

    new-instance v3, LrO0;

    sget v5, LoO0;->b:F

    const/16 v6, 0x11

    const/4 v7, 0x0

    invoke-direct {v3, v5, v6, v7}, LrO0;-><init>(FII)V

    const v18, 0xef7fff

    const-wide/16 v5, 0x0

    move v9, v7

    const-wide/16 v7, 0x0

    move v10, v9

    const/4 v9, 0x0

    move v11, v10

    const/4 v10, 0x0

    move v13, v11

    const-wide/16 v11, 0x0

    move v14, v13

    const/4 v13, 0x0

    move/from16 v16, v14

    const-wide/16 v14, 0x0

    move/from16 v17, v16

    const/16 v16, 0x0

    move/from16 v24, v17

    move-object/from16 v17, v3

    move/from16 v3, v24

    invoke-static/range {v4 .. v18}, LF92;->a(LF92;JJLoc0;LIb0;JLF12;JLVo1;LrO0;I)LF92;

    move-result-object v19

    sget-object v4, LLj1;->E:LLj1;

    invoke-static {v0, v4}, LNP1;->b(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v4

    sget-object v5, LyV0;->f:LDn;

    invoke-static {v3, v5}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v3

    iget-wide v5, v2, LfC;->T:J

    invoke-static {v5, v6}, Ljava/lang/Long;->hashCode(J)I

    move-result v5

    invoke-virtual {v2}, LfC;->l()Lsn1;

    move-result-object v6

    invoke-static {v2, v4}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v4

    sget-object v7, LUB;->S8:LTB;

    invoke-virtual {v7}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LTB;->b:LQC;

    invoke-virtual {v2}, LfC;->c0()V

    iget-boolean v8, v2, LfC;->S:Z

    if-eqz v8, :cond_4

    invoke-virtual {v2, v7}, LfC;->k(Lte0;)V

    goto :goto_3

    :cond_4
    invoke-virtual {v2}, LfC;->m0()V

    :goto_3
    sget-object v7, LTB;->f:LAb;

    invoke-static {v2, v3, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->e:LAb;

    invoke-static {v2, v6, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v3, LTB;->g:LAb;

    iget-boolean v6, v2, LfC;->S:Z

    if-nez v6, :cond_5

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v6

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v7

    invoke-static {v6, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_6

    :cond_5
    invoke-static {v5, v2, v5, v3}, LLz;->s(ILfC;ILAb;)V

    :cond_6
    sget-object v3, LTB;->d:LAb;

    invoke-static {v2, v4, v3}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget v3, LKa2;->a:I

    invoke-static {v2, v3}, LMz;->c(LXB;I)J

    move-result-wide v4

    const/16 v22, 0x0

    const v23, 0xfffa

    move-object/from16 v20, v2

    const-string v2, ":"

    const/4 v3, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const-wide/16 v13, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v21, 0x6

    invoke-static/range {v2 .. v23}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v2, v20

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, LfC;->p(Z)V

    :goto_4
    invoke-virtual {v2}, LfC;->r()LND1;

    move-result-object v2

    if-eqz v2, :cond_7

    new-instance v3, Llb2;

    invoke-direct {v3, v0, v1}, Llb2;-><init>(Lh11;I)V

    iput-object v3, v2, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_7
    return-void
.end method

.method public static final o(Lh11;ILxb2;ILXa2;LXB;I)V
    .locals 23

    move-object/from16 v1, p0

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v0, p4

    move/from16 v8, p6

    move-object/from16 v9, p5

    check-cast v9, LfC;

    const v2, -0x446df151

    invoke-virtual {v9, v2}, LfC;->a0(I)LfC;

    and-int/lit8 v2, v8, 0x6

    if-nez v2, :cond_1

    invoke-virtual {v9, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    goto :goto_0

    :cond_0
    const/4 v2, 0x2

    :goto_0
    or-int/2addr v2, v8

    goto :goto_1

    :cond_1
    move v2, v8

    :goto_1
    and-int/lit8 v5, v8, 0x30

    if-nez v5, :cond_3

    move/from16 v5, p1

    invoke-virtual {v9, v5}, LfC;->d(I)Z

    move-result v6

    if-eqz v6, :cond_2

    const/16 v6, 0x20

    goto :goto_2

    :cond_2
    const/16 v6, 0x10

    :goto_2
    or-int/2addr v2, v6

    goto :goto_3

    :cond_3
    move/from16 v5, p1

    :goto_3
    and-int/lit16 v6, v8, 0x180

    if-nez v6, :cond_6

    and-int/lit16 v6, v8, 0x200

    if-nez v6, :cond_4

    invoke-virtual {v9, v3}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    goto :goto_4

    :cond_4
    invoke-virtual {v9, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v6

    :goto_4
    if-eqz v6, :cond_5

    const/16 v6, 0x100

    goto :goto_5

    :cond_5
    const/16 v6, 0x80

    :goto_5
    or-int/2addr v2, v6

    :cond_6
    and-int/lit16 v6, v8, 0xc00

    if-nez v6, :cond_8

    invoke-virtual {v9, v4}, LfC;->d(I)Z

    move-result v6

    if-eqz v6, :cond_7

    const/16 v6, 0x800

    goto :goto_6

    :cond_7
    const/16 v6, 0x400

    :goto_6
    or-int/2addr v2, v6

    :cond_8
    and-int/lit16 v6, v8, 0x6000

    if-nez v6, :cond_a

    invoke-virtual {v9, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_9

    const/16 v6, 0x4000

    goto :goto_7

    :cond_9
    const/16 v6, 0x2000

    :goto_7
    or-int/2addr v2, v6

    :cond_a
    and-int/lit16 v6, v2, 0x2493

    const/16 v11, 0x2492

    if-ne v6, v11, :cond_c

    invoke-virtual {v9}, LfC;->A()Z

    move-result v6

    if-nez v6, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual {v9}, LfC;->R()V

    move-object/from16 v20, v9

    goto/16 :goto_11

    :cond_c
    :goto_8
    invoke-interface {v3}, Lxb2;->c()I

    move-result v6

    if-ne v6, v4, :cond_d

    const/4 v13, 0x1

    goto :goto_9

    :cond_d
    const/4 v13, 0x0

    :goto_9
    if-nez v4, :cond_e

    const/4 v6, 0x1

    goto :goto_a

    :cond_e
    const/4 v6, 0x0

    :goto_a
    if-eqz v6, :cond_f

    const v6, 0x7f13017e

    goto :goto_b

    :cond_f
    const v6, 0x7f130182

    :goto_b
    invoke-static {v9, v6}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object v6

    if-eqz v13, :cond_10

    iget-wide v14, v0, LXa2;->k:J

    goto :goto_c

    :cond_10
    iget-wide v14, v0, LXa2;->l:J

    :goto_c
    if-eqz v13, :cond_11

    iget-wide v7, v0, LXa2;->m:J

    goto :goto_d

    :cond_11
    iget-wide v7, v0, LXa2;->n:J

    :goto_d
    invoke-virtual {v9, v6}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    sget-object v10, LWB;->a:LZ81;

    if-nez v16, :cond_12

    if-ne v11, v10, :cond_13

    :cond_12
    new-instance v11, La7;

    const/16 v12, 0xb

    invoke-direct {v11, v6, v12}, La7;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v9, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_13
    check-cast v11, Lkotlin/jvm/functions/Function1;

    const/4 v6, 0x1

    invoke-static {v1, v6, v11}, LNP1;->c(Lh11;ZLkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v11

    sget v12, LAb2;->q:I

    invoke-static {v9, v12}, LgT1;->a(LXB;I)LAS1;

    move-result-object v12

    and-int/lit16 v6, v2, 0x1c00

    const/16 v0, 0x800

    if-ne v6, v0, :cond_14

    const/4 v0, 0x1

    goto :goto_e

    :cond_14
    const/4 v0, 0x0

    :goto_e
    and-int/lit16 v6, v2, 0x380

    move/from16 v18, v0

    const/16 v0, 0x100

    if-eq v6, v0, :cond_16

    and-int/lit16 v0, v2, 0x200

    if-eqz v0, :cond_15

    invoke-virtual {v9, v3}, LfC;->h(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_15

    goto :goto_f

    :cond_15
    const/16 v16, 0x0

    goto :goto_10

    :cond_16
    :goto_f
    const/16 v16, 0x1

    :goto_10
    or-int v0, v18, v16

    invoke-virtual {v9}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-nez v0, :cond_17

    if-ne v2, v10, :cond_18

    :cond_17
    new-instance v2, LFL;

    invoke-direct {v2, v4, v3}, LFL;-><init>(ILxb2;)V

    invoke-virtual {v9, v2}, LfC;->j0(Ljava/lang/Object;)V

    :cond_18
    move-object v10, v2

    check-cast v10, Lte0;

    new-instance v2, Lqb2;

    move v6, v4

    move-object v4, v3

    move v3, v6

    move-wide v6, v7

    invoke-direct/range {v2 .. v7}, Lqb2;-><init>(ILxb2;IJ)V

    const v0, -0x580d8aa7

    invoke-static {v0, v2, v9}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v19

    const/16 v21, 0x0

    const/16 v22, 0x7c8

    move-object/from16 v20, v9

    move v9, v13

    move-object v13, v12

    const/4 v12, 0x0

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    invoke-static/range {v9 .. v22}, LG32;->b(ZLte0;Lh11;ZLAS1;JJLFp;LwB;LXB;II)V

    :goto_11
    invoke-virtual/range {v20 .. v20}, LfC;->r()LND1;

    move-result-object v7

    if-eqz v7, :cond_19

    new-instance v0, Lor0;

    move/from16 v2, p1

    move-object/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p6

    invoke-direct/range {v0 .. v6}, Lor0;-><init>(Lh11;ILxb2;ILXa2;I)V

    iput-object v0, v7, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_19
    return-void
.end method

.method public static final p(LF7;FFFZJLAF;)Ljava/lang/Object;
    .locals 12

    move-object/from16 v1, p7

    instance-of v2, v1, Ltb2;

    if-eqz v2, :cond_0

    move-object v2, v1

    check-cast v2, Ltb2;

    iget v3, v2, Ltb2;->i:I

    const/high16 v4, -0x80000000

    and-int v5, v3, v4

    if-eqz v5, :cond_0

    sub-int/2addr v3, v4

    iput v3, v2, Ltb2;->i:I

    :goto_0
    move-object v6, v2

    goto :goto_1

    :cond_0
    new-instance v2, Ltb2;

    invoke-direct {v2, v1}, LAF;-><init>(LyF;)V

    goto :goto_0

    :goto_1
    iget-object v1, v6, Ltb2;->h:Ljava/lang/Object;

    sget-object v7, LTG;->a:LTG;

    iget v2, v6, Ltb2;->i:I

    sget-object v8, LTi2;->a:LTi2;

    const/4 v9, 0x2

    const/4 v10, 0x1

    if-eqz v2, :cond_3

    if-eq v2, v10, :cond_2

    if-ne v2, v9, :cond_1

    iget-boolean v0, v6, Ltb2;->g:Z

    iget-object v2, v6, Ltb2;->f:LF7;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    goto/16 :goto_7

    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_2
    iget-boolean v0, v6, Ltb2;->g:Z

    iget-object v2, v6, Ltb2;->f:LF7;

    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    move v1, v0

    move-object v0, v2

    goto/16 :goto_5

    :cond_3
    invoke-static {v1}, Luh0;->S(Ljava/lang/Object;)V

    const-wide v1, 0xffffffffL

    and-long v1, p5, v1

    long-to-int v1, v1

    int-to-float v1, v1

    sub-float v1, p2, v1

    const/16 v2, 0x20

    shr-long v2, p5, v2

    long-to-int v2, v2

    int-to-float v2, v2

    sub-float v2, p1, v2

    float-to-double v3, v1

    float-to-double v1, v2

    invoke-static {v3, v4, v1, v2}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v1

    double-to-float v1, v1

    const v2, 0x3fc90fdb

    sub-float/2addr v1, v2

    const/4 v2, 0x0

    cmpg-float v2, v1, v2

    if-gez v2, :cond_4

    const v2, 0x40c90fdb

    add-float/2addr v1, v2

    :cond_4
    iget-object v2, p0, LF7;->a:Lxb2;

    invoke-interface {v2}, Lxb2;->c()I

    move-result v2

    if-ne v2, v10, :cond_5

    const v2, 0x3dd67750

    div-float/2addr v1, v2

    const/high16 v3, 0x40a00000    # 5.0f

    div-float/2addr v1, v3

    float-to-double v4, v1

    invoke-static {v4, v5}, Ljava/lang/Math;->rint(D)D

    move-result-wide v4

    double-to-float v1, v4

    mul-float/2addr v1, v3

    :goto_2
    mul-float/2addr v1, v2

    move-object v0, p0

    move v2, p2

    move v3, p3

    move-wide/from16 v4, p5

    move v11, v1

    move v1, p1

    goto :goto_3

    :cond_5
    const v2, 0x3f060a92

    div-float/2addr v1, v2

    float-to-double v3, v1

    invoke-static {v3, v4}, Ljava/lang/Math;->rint(D)D

    move-result-wide v3

    double-to-float v1, v3

    goto :goto_2

    :goto_3
    invoke-static/range {v0 .. v5}, Lvb2;->r(Lxb2;FFFJ)V

    iput-object p0, v6, Ltb2;->f:LF7;

    move/from16 v1, p4

    iput-boolean v1, v6, Ltb2;->g:Z

    iput v10, v6, Ltb2;->i:I

    iget-object v2, p0, LF7;->e:Lg41;

    sget-object v3, LZ31;->b:LZ31;

    new-instance v4, LE7;

    const/4 v5, 0x0

    invoke-direct {v4, p0, v11, v10, v5}, LE7;-><init>(LF7;FZLyF;)V

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v11, Ld41;

    invoke-direct {v11, v3, v2, v4, v5}, Ld41;-><init>(LZ31;Lg41;Lkotlin/jvm/functions/Function1;LyF;)V

    invoke-static {v11, v6}, LZI;->m(Lkotlin/jvm/functions/Function2;LyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v7, :cond_6

    goto :goto_4

    :cond_6
    move-object v2, v8

    :goto_4
    if-ne v2, v7, :cond_7

    goto :goto_6

    :cond_7
    move-object v0, p0

    :goto_5
    iget-object v2, v0, LF7;->a:Lxb2;

    invoke-interface {v2}, Lxb2;->c()I

    move-result v2

    if-nez v2, :cond_9

    if-eqz v1, :cond_9

    iput-object v0, v6, Ltb2;->f:LF7;

    iput-boolean v1, v6, Ltb2;->g:Z

    iput v9, v6, Ltb2;->i:I

    const-wide/16 v2, 0x64

    invoke-static {v2, v3, v6}, LFB1;->Y(JLyF;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v7, :cond_8

    :goto_6
    return-object v7

    :cond_8
    move-object v2, v0

    move v0, v1

    :goto_7
    move v1, v0

    move-object v0, v2

    :cond_9
    if-eqz v1, :cond_a

    invoke-virtual {v0, v10}, LF7;->b(I)V

    :cond_a
    return-object v8
.end method

.method public static final q(LF7;)J
    .locals 6

    sget v0, LAb2;->c:F

    const/4 v1, 0x2

    int-to-float v1, v1

    div-float/2addr v0, v1

    iget-object v2, p0, LF7;->a:Lxb2;

    invoke-interface {v2}, Lxb2;->g()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Lxb2;->i()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Lxb2;->c()I

    move-result v2

    if-nez v2, :cond_0

    sget v2, Lvb2;->b:F

    goto :goto_0

    :cond_0
    sget v2, Lvb2;->a:F

    :goto_0
    sub-float/2addr v2, v0

    add-float/2addr v2, v0

    iget-object v0, p0, LF7;->d:LMb;

    invoke-virtual {v0}, LMb;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Number;

    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    move-result v0

    float-to-double v3, v0

    invoke-static {v3, v4}, Ljava/lang/Math;->cos(D)D

    move-result-wide v3

    double-to-float v0, v3

    mul-float/2addr v0, v2

    sget v3, LAb2;->a:F

    div-float/2addr v3, v1

    add-float/2addr v0, v3

    iget-object p0, p0, LF7;->d:LMb;

    invoke-virtual {p0}, LMb;->d()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result p0

    float-to-double v4, p0

    invoke-static {v4, v5}, Ljava/lang/Math;->sin(D)D

    move-result-wide v4

    double-to-float p0, v4

    mul-float/2addr v2, p0

    add-float/2addr v2, v3

    invoke-static {v0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v0, p0

    invoke-static {v2}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long v2, p0

    const/16 p0, 0x20

    shl-long/2addr v0, p0

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    or-long/2addr v0, v2

    return-wide v0
.end method

.method public static final r(Lxb2;FFFJ)V
    .locals 3

    invoke-interface {p0}, Lxb2;->c()I

    move-result v0

    if-nez v0, :cond_1

    invoke-interface {p0}, Lxb2;->g()Z

    move-result v0

    if-eqz v0, :cond_1

    const/16 v0, 0x20

    shr-long v0, p4, v0

    long-to-int v0, v0

    const-wide v1, 0xffffffffL

    and-long/2addr p4, v1

    long-to-int p4, p4

    int-to-float p5, v0

    sub-float/2addr p5, p1

    int-to-float p1, p4

    sub-float/2addr p1, p2

    float-to-double p4, p5

    float-to-double p1, p1

    invoke-static {p4, p5, p1, p2}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide p1

    double-to-float p1, p1

    cmpg-float p1, p1, p3

    if-gez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    invoke-interface {p0, p1}, Lxb2;->a(Z)V

    :cond_1
    return-void
.end method

.method public static final s(IZILXB;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    if-ne p0, v0, :cond_0

    const p0, 0x7f130183

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    const p0, 0x7f13017d

    goto :goto_0

    :cond_1
    const p0, 0x7f13017f

    :goto_0
    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {p3, p0}, LK8;->N(LXB;I)Ljava/lang/String;

    move-result-object p0

    sget-object p2, LP8;->a:LYC;

    check-cast p3, LfC;

    invoke-virtual {p3, p2}, LfC;->j(Ldv1;)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Landroid/content/res/Configuration;

    invoke-virtual {p2}, Landroid/content/res/Configuration;->getLocales()Landroid/os/LocaleList;

    move-result-object p2

    new-instance p3, LLQ0;

    const/4 p3, 0x0

    invoke-virtual {p2, p3}, Landroid/os/LocaleList;->get(I)Ljava/util/Locale;

    move-result-object p2

    if-nez p2, :cond_2

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object p2

    :cond_2
    invoke-static {p1, v0}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    array-length p3, p1

    invoke-static {p1, p3}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object p1

    invoke-static {p2, p0, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static final t(IILfC;)Lzb2;
    .locals 7

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/Object;

    sget-object v0, Lyb2;->j:Lyb2;

    sget-object v2, LLj1;->G:LLj1;

    move-object v3, v2

    new-instance v2, LPH1;

    invoke-direct {v2, v0, v3}, LPH1;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {p2, p0}, LfC;->d(I)Z

    move-result v0

    invoke-virtual {p2, p1}, LfC;->d(I)Z

    move-result v3

    or-int/2addr v0, v3

    invoke-virtual {p2}, LfC;->L()Ljava/lang/Object;

    move-result-object v3

    if-nez v0, :cond_0

    sget-object v0, LWB;->a:LZ81;

    if-ne v3, v0, :cond_1

    :cond_0
    new-instance v3, Lub2;

    invoke-direct {v3, p0, p1}, Lub2;-><init>(II)V

    invoke-virtual {p2, v3}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1
    check-cast v3, Lte0;

    const/4 v5, 0x0

    const/4 v6, 0x4

    move-object v4, p2

    invoke-static/range {v1 .. v6}, LC90;->X([Ljava/lang/Object;LKL1;Lte0;LXB;II)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lzb2;

    return-object p0
.end method
