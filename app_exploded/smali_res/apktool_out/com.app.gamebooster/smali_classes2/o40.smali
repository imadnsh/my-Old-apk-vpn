.class public final synthetic Lo40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:LXi1;

.field public final synthetic c:Lkotlin/jvm/functions/Function1;

.field public final synthetic d:Ljava/lang/Object;

.field public final synthetic e:Ljava/lang/Object;

.field public final synthetic f:Ljava/lang/Object;

.field public final synthetic g:Ljava/lang/Object;

.field public final synthetic h:Ljava/lang/Object;

.field public final synthetic i:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(LXi1;Lte0;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;Lte0;Lkotlin/jvm/functions/Function1;)V
    .locals 1

    .line 1
    const/4 v0, 0x1

    iput v0, p0, Lo40;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo40;->b:LXi1;

    iput-object p2, p0, Lo40;->d:Ljava/lang/Object;

    iput-object p3, p0, Lo40;->e:Ljava/lang/Object;

    iput-object p4, p0, Lo40;->f:Ljava/lang/Object;

    iput-object p5, p0, Lo40;->g:Ljava/lang/Object;

    iput-object p6, p0, Lo40;->c:Lkotlin/jvm/functions/Function1;

    iput-object p7, p0, Lo40;->h:Ljava/lang/Object;

    iput-object p8, p0, Lo40;->i:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Ljava/lang/String;LXi1;Lkotlin/jvm/functions/Function1;LN30;LV31;LV31;LV31;)V
    .locals 1

    .line 2
    const/4 v0, 0x0

    iput v0, p0, Lo40;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lo40;->d:Ljava/lang/Object;

    iput-object p2, p0, Lo40;->e:Ljava/lang/Object;

    iput-object p3, p0, Lo40;->b:LXi1;

    iput-object p4, p0, Lo40;->c:Lkotlin/jvm/functions/Function1;

    iput-object p5, p0, Lo40;->f:Ljava/lang/Object;

    iput-object p6, p0, Lo40;->g:Ljava/lang/Object;

    iput-object p7, p0, Lo40;->h:Ljava/lang/Object;

    iput-object p8, p0, Lo40;->i:Ljava/lang/Object;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 47

    move-object/from16 v0, p0

    iget v1, v0, Lo40;->a:I

    sget-object v2, LTi2;->a:LTi2;

    const/16 v5, 0x64

    const v6, 0x7f130233

    const-string v7, "$this$AnimatedVisibility"

    iget-object v8, v0, Lo40;->i:Ljava/lang/Object;

    iget-object v9, v0, Lo40;->h:Ljava/lang/Object;

    iget-object v10, v0, Lo40;->g:Ljava/lang/Object;

    iget-object v11, v0, Lo40;->f:Ljava/lang/Object;

    iget-object v12, v0, Lo40;->e:Ljava/lang/Object;

    iget-object v13, v0, Lo40;->d:Ljava/lang/Object;

    iget-object v14, v0, Lo40;->b:LXi1;

    const/4 v15, 0x2

    const/4 v3, 0x1

    const/4 v4, 0x0

    packed-switch v1, :pswitch_data_0

    move-object/from16 v18, v13

    check-cast v18, Lte0;

    move-object/from16 v19, v12

    check-cast v19, Lte0;

    move-object/from16 v20, v11

    check-cast v20, Lte0;

    move-object/from16 v21, v10

    check-cast v21, Lte0;

    move-object/from16 v27, v9

    check-cast v27, Lte0;

    move-object/from16 v26, v8

    check-cast v26, Lkotlin/jvm/functions/Function1;

    move-object/from16 v1, p1

    check-cast v1, LQc;

    move-object/from16 v8, p2

    check-cast v8, LXB;

    move-object/from16 v9, p3

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v14, LXi1;->a:LYi1;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v15, :cond_0

    check-cast v8, LfC;

    const v1, -0x5b52a918

    invoke-virtual {v8, v1}, LfC;->Y(I)V

    invoke-static {v8, v6}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v22

    iget v1, v14, LXi1;->e:I

    invoke-static {v1, v4, v5}, Lfk0;->r(III)I

    move-result v23

    const/16 v25, 0x64

    const/16 v29, 0xd80

    const/16 v24, 0x0

    move-object/from16 v28, v8

    invoke-static/range {v22 .. v29}, LH02;->a(Ljava/lang/String;IIILkotlin/jvm/functions/Function1;Lte0;LXB;I)V

    invoke-virtual {v8, v4}, LfC;->p(Z)V

    goto :goto_0

    :cond_0
    check-cast v8, LfC;

    const v1, -0x5b53146f

    invoke-virtual {v8, v1}, LfC;->Y(I)V

    invoke-virtual {v8, v4}, LfC;->p(Z)V

    new-instance v1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v1

    :cond_1
    check-cast v8, LfC;

    const v1, -0x5b52dfbf

    invoke-virtual {v8, v1}, LfC;->Y(I)V

    const v1, 0x7f130235

    invoke-static {v8, v1}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v22

    iget v1, v14, LXi1;->f:I

    const/16 v3, 0xc8

    const/16 v5, 0x50

    invoke-static {v1, v5, v3}, Lfk0;->r(III)I

    move-result v23

    const/16 v25, 0xc8

    const/16 v29, 0xd80

    const/16 v24, 0x50

    iget-object v1, v0, Lo40;->c:Lkotlin/jvm/functions/Function1;

    move-object/from16 v26, v1

    move-object/from16 v28, v8

    invoke-static/range {v22 .. v29}, LH02;->a(Ljava/lang/String;IIILkotlin/jvm/functions/Function1;Lte0;LXB;I)V

    invoke-virtual {v8, v4}, LfC;->p(Z)V

    goto :goto_0

    :cond_2
    check-cast v8, LfC;

    const v1, -0x5b530e9c

    invoke-virtual {v8, v1}, LfC;->Y(I)V

    iget-boolean v1, v14, LXi1;->d:Z

    const/16 v24, 0x0

    move/from16 v22, v1

    move-object/from16 v23, v8

    invoke-static/range {v18 .. v24}, LIK1;->H(Lte0;Lte0;Lte0;Lte0;ZLXB;I)V

    invoke-virtual {v8, v4}, LfC;->p(Z)V

    :goto_0
    return-object v2

    :pswitch_0
    move-object/from16 v18, v13

    check-cast v18, Ljava/lang/String;

    move-object/from16 v19, v12

    check-cast v19, Ljava/lang/String;

    check-cast v11, LN30;

    check-cast v10, LV31;

    check-cast v9, LV31;

    check-cast v8, LV31;

    move-object/from16 v1, p1

    check-cast v1, LQc;

    move-object/from16 v12, p2

    check-cast v12, LXB;

    move-object/from16 v13, p3

    check-cast v13, Ljava/lang/Integer;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget-object v1, LLh;->a:LV81;

    sget v1, Lv30;->d:F

    invoke-static {v1}, LLh;->g(F)LJh;

    move-result-object v7

    sget-object v13, LyV0;->n:LBn;

    const/4 v15, 0x6

    invoke-static {v7, v13, v12, v15}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v7

    move-object v13, v12

    check-cast v13, LfC;

    iget-wide v4, v13, LfC;->T:J

    invoke-static {v4, v5}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v5

    sget-object v15, Le11;->a:Le11;

    invoke-static {v12, v15}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v6

    sget-object v20, LUB;->S8:LTB;

    invoke-virtual/range {v20 .. v20}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v3, LTB;->b:LQC;

    invoke-virtual {v13}, LfC;->c0()V

    move/from16 p2, v1

    iget-boolean v1, v13, LfC;->S:Z

    if-eqz v1, :cond_3

    invoke-virtual {v13, v3}, LfC;->k(Lte0;)V

    goto :goto_1

    :cond_3
    invoke-virtual {v13}, LfC;->m0()V

    :goto_1
    sget-object v1, LTB;->f:LAb;

    invoke-static {v12, v7, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v7, LTB;->e:LAb;

    invoke-static {v12, v5, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v5, LTB;->g:LAb;

    invoke-static {v12, v4, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->h:Li3;

    invoke-static {v12, v4}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v44, v2

    sget-object v2, LTB;->d:LAb;

    invoke-static {v12, v6, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget v6, v14, LXi1;->e:I

    move/from16 v20, v6

    iget v6, v14, LXi1;->f:I

    move/from16 v21, v6

    iget-object v6, v14, LXi1;->o:LJg1;

    const/16 v24, 0x0

    move-object/from16 v22, v6

    move-object/from16 v23, v12

    invoke-static/range {v18 .. v24}, Lr40;->f(Ljava/lang/String;Ljava/lang/String;IILJg1;LXB;I)V

    move-object/from16 v6, v23

    invoke-static/range {p2 .. p2}, LLh;->g(F)LJh;

    move-result-object v12

    move-object/from16 v18, v8

    sget-object v8, LyV0;->l:LCn;

    move-object/from16 v19, v9

    const/16 v9, 0x36

    invoke-static {v12, v8, v6, v9}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v12

    move-object/from16 v45, v10

    iget-wide v9, v13, LfC;->T:J

    invoke-static {v9, v10}, Ljava/lang/Long;->hashCode(J)I

    move-result v9

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v10

    move/from16 p3, v9

    invoke-static {v6, v15}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v9

    invoke-virtual {v13}, LfC;->c0()V

    move-object/from16 v46, v15

    iget-boolean v15, v13, LfC;->S:Z

    if-eqz v15, :cond_4

    invoke-virtual {v13, v3}, LfC;->k(Lte0;)V

    goto :goto_2

    :cond_4
    invoke-virtual {v13}, LfC;->m0()V

    :goto_2
    invoke-static {v6, v12, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6, v10, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static/range {p3 .. p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v10

    invoke-static {v6, v10, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6, v4}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    invoke-static {v6, v9, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v9, LO30;->b:LO30;

    invoke-static {v11, v9}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v37

    sget-wide v22, Li30;->f:J

    const/16 v40, 0x0

    const v41, 0xfffa

    const-string/jumbo v20, "\u261d\ud83e\udd13"

    const/16 v21, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v39, 0x186

    move-object/from16 v38, v6

    invoke-static/range {v20 .. v41}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    const v9, 0x7f13020d

    invoke-static {v6, v9}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v20

    sget-object v9, LO30;->c:LO30;

    invoke-static {v11, v9}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v37

    const/high16 v9, 0x3f800000    # 1.0f

    move-object v12, v11

    float-to-double v10, v9

    const-wide/16 v24, 0x0

    cmpl-double v10, v10, v24

    if-lez v10, :cond_5

    goto :goto_3

    :cond_5
    const-string v10, "invalid weight; must be greater than zero"

    invoke-static {v10}, Lqw0;->a(Ljava/lang/String;)V

    :goto_3
    new-instance v10, LeK0;

    const/4 v11, 0x1

    invoke-direct {v10, v9, v11}, LeK0;-><init>(FZ)V

    const/16 v40, 0x0

    const v41, 0xfff8

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v39, 0x180

    move-object/from16 v38, v6

    move-object/from16 v21, v10

    invoke-static/range {v20 .. v41}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    const/4 v11, 0x1

    invoke-virtual {v13, v11}, LfC;->p(Z)V

    sget v22, Lv30;->e:F

    const/16 v24, 0x0

    const/16 v25, 0xd

    const/16 v21, 0x0

    const/16 v23, 0x0

    move-object/from16 v20, v46

    invoke-static/range {v20 .. v25}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v10

    move/from16 v11, v22

    const v15, 0x7f130233

    invoke-static {v6, v15}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v21

    iget v15, v14, LXi1;->e:I

    iget-object v9, v0, Lo40;->c:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v13, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v20

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    move-object/from16 v23, v6

    sget-object v6, LWB;->a:LZ81;

    if-nez v20, :cond_7

    if-ne v0, v6, :cond_6

    goto :goto_4

    :cond_6
    move-object/from16 v20, v10

    const/4 v10, 0x1

    goto :goto_5

    :cond_7
    :goto_4
    new-instance v0, Ln40;

    move-object/from16 v20, v10

    const/4 v10, 0x1

    invoke-direct {v0, v9, v10}, Ln40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v13, v0}, LfC;->j0(Ljava/lang/Object;)V

    :goto_5
    check-cast v0, Lkotlin/jvm/functions/Function1;

    move-object/from16 v22, v0

    new-instance v0, LBx0;

    move/from16 v27, v11

    move/from16 v24, v15

    const/16 v11, 0x64

    const/4 v15, 0x0

    invoke-direct {v0, v15, v11, v10}, Lzx0;-><init>(III)V

    const/16 v26, 0x6

    move-object/from16 v25, v23

    move-object/from16 v23, v22

    move/from16 v22, v24

    move-object/from16 v24, v0

    invoke-static/range {v20 .. v26}, Lr40;->g(Lh11;Ljava/lang/String;ILkotlin/jvm/functions/Function1;LBx0;LXB;I)V

    move-object/from16 v0, v25

    const/16 v24, 0x0

    const/16 v25, 0xd

    const/16 v21, 0x0

    const/16 v23, 0x0

    move/from16 v22, v27

    move-object/from16 v20, v46

    invoke-static/range {v20 .. v25}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v10

    move-object/from16 v15, v20

    move/from16 v11, v22

    move-object/from16 v20, v10

    const v10, 0x7f13021a

    invoke-static {v0, v10}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v21

    iget v10, v14, LXi1;->f:I

    invoke-virtual {v13, v9}, LfC;->f(Ljava/lang/Object;)Z

    move-result v22

    move-object/from16 v23, v0

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v0

    if-nez v22, :cond_9

    if-ne v0, v6, :cond_8

    goto :goto_6

    :cond_8
    move/from16 v22, v10

    goto :goto_7

    :cond_9
    :goto_6
    new-instance v0, Ln40;

    move/from16 v22, v10

    const/4 v10, 0x2

    invoke-direct {v0, v9, v10}, Ln40;-><init>(Lkotlin/jvm/functions/Function1;I)V

    invoke-virtual {v13, v0}, LfC;->j0(Ljava/lang/Object;)V

    :goto_7
    check-cast v0, Lkotlin/jvm/functions/Function1;

    new-instance v10, LBx0;

    move-object/from16 v24, v0

    move/from16 v27, v11

    move-object/from16 v16, v12

    const/16 v0, 0xc8

    const/16 v11, 0x50

    const/4 v12, 0x1

    invoke-direct {v10, v11, v0, v12}, Lzx0;-><init>(III)V

    const/16 v26, 0x6

    move-object/from16 v25, v23

    move-object/from16 v23, v24

    move-object/from16 v24, v10

    invoke-static/range {v20 .. v26}, Lr40;->g(Lh11;Ljava/lang/String;ILkotlin/jvm/functions/Function1;LBx0;LXB;I)V

    move-object/from16 v0, v25

    iget-object v10, v14, LXi1;->o:LJg1;

    invoke-virtual {v10}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    if-eqz v10, :cond_c

    if-eq v10, v12, :cond_b

    const/4 v11, 0x2

    if-ne v10, v11, :cond_a

    const v10, -0x5785c548

    invoke-virtual {v13, v10}, LfC;->Y(I)V

    const v10, 0x7f130217

    invoke-static {v0, v10}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v10

    const/4 v11, 0x0

    invoke-virtual {v13, v11}, LfC;->p(Z)V

    :goto_8
    const/high16 v12, 0x3f800000    # 1.0f

    goto :goto_9

    :cond_a
    const/4 v11, 0x0

    const v0, -0x5785d312

    invoke-virtual {v13, v0}, LfC;->Y(I)V

    invoke-virtual {v13, v11}, LfC;->p(Z)V

    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_b
    const/4 v11, 0x0

    const v10, -0x57859e60

    invoke-virtual {v13, v10}, LfC;->Y(I)V

    const v10, 0x7f13021e

    invoke-static {v0, v10}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v13, v11}, LfC;->p(Z)V

    goto :goto_8

    :cond_c
    const/4 v11, 0x0

    const v10, -0x5785b242

    invoke-virtual {v13, v10}, LfC;->Y(I)V

    const v10, 0x7f13021f

    invoke-static {v0, v10}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v13, v11}, LfC;->p(Z)V

    goto :goto_8

    :goto_9
    invoke-static {v15, v12}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v20

    const/16 v24, 0x0

    const/16 v25, 0xd

    const/16 v21, 0x0

    const/16 v23, 0x0

    move/from16 v22, v27

    invoke-static/range {v20 .. v25}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v12

    move-object/from16 v17, v10

    move/from16 v11, v22

    sget-object v10, LLh;->f:LHh;

    move-object/from16 v42, v9

    move-object/from16 v46, v15

    const/16 v15, 0x36

    invoke-static {v10, v8, v0, v15}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v9

    move-object/from16 v43, v14

    iget-wide v14, v13, LfC;->T:J

    invoke-static {v14, v15}, Ljava/lang/Long;->hashCode(J)I

    move-result v14

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v15

    invoke-static {v0, v12}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v12

    invoke-virtual {v13}, LfC;->c0()V

    move/from16 v20, v14

    iget-boolean v14, v13, LfC;->S:Z

    if-eqz v14, :cond_d

    invoke-virtual {v13, v3}, LfC;->k(Lte0;)V

    goto :goto_a

    :cond_d
    invoke-virtual {v13}, LfC;->m0()V

    :goto_a
    invoke-static {v0, v9, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v15, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static/range {v20 .. v20}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    invoke-static {v0, v9, v5}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v0, v4}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    invoke-static {v0, v12, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const v9, 0x7f130216

    invoke-static {v0, v9}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v9

    sget-object v12, LO30;->e:LO30;

    move-object/from16 v14, v16

    invoke-static {v14, v12}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v37

    sget-wide v15, Li30;->g:J

    move-object/from16 v38, v0

    const/4 v0, 0x2

    int-to-float v0, v0

    const/16 v24, 0x0

    const/16 v25, 0xd

    const/16 v21, 0x0

    const/16 v23, 0x0

    move/from16 v22, v0

    move-object/from16 v20, v46

    invoke-static/range {v20 .. v25}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v21

    move-object/from16 v0, v20

    const/16 v40, 0x0

    const v41, 0xfff8

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x0

    const/16 v36, 0x0

    const/16 v39, 0x1b0

    move-object/from16 v20, v9

    move-wide/from16 v22, v15

    invoke-static/range {v20 .. v41}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v9, v38

    const/16 v15, 0x7f

    int-to-float v15, v15

    invoke-static {v0, v15}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v15

    move-object/from16 v16, v15

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v15

    if-ne v15, v6, :cond_e

    new-instance v15, Lg40;

    move-object/from16 v46, v0

    move-object/from16 p1, v12

    move-object/from16 v12, v19

    move-object/from16 v0, v45

    move-object/from16 v19, v14

    const/4 v14, 0x0

    invoke-direct {v15, v0, v12, v14}, Lg40;-><init>(LV31;LV31;I)V

    move-object/from16 v0, v16

    invoke-virtual {v13, v15}, LfC;->j0(Ljava/lang/Object;)V

    goto :goto_b

    :cond_e
    move-object/from16 v46, v0

    move-object/from16 p1, v12

    move-object/from16 v19, v14

    move-object/from16 v0, v16

    :goto_b
    check-cast v15, Lkotlin/jvm/functions/Function1;

    invoke-static {v0, v15}, LR81;->N(Lh11;Lkotlin/jvm/functions/Function1;)Lh11;

    move-result-object v0

    sget-object v12, Lr30;->d:LSJ1;

    invoke-static {v0, v12}, LR81;->s(Lh11;LAS1;)Lh11;

    move-result-object v0

    sget-wide v14, Li30;->c:J

    move-object/from16 v20, v2

    const/high16 v2, 0x3e800000    # 0.25f

    move-object/from16 v24, v4

    move-object/from16 v21, v5

    invoke-static {v2, v14, v15}, Lzz;->b(FJ)J

    move-result-wide v4

    sget-object v2, LeM;->d:Lcl0;

    invoke-static {v0, v4, v5, v2}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v0

    const/4 v2, 0x1

    int-to-float v4, v2

    const/high16 v2, 0x3f000000    # 0.5f

    invoke-static {v2, v14, v15}, Lzz;->b(FJ)J

    move-result-wide v14

    invoke-static {v0, v4, v14, v15, v12}, LZI;->h(Lh11;FJLAS1;)Lh11;

    move-result-object v25

    new-instance v0, LqJ1;

    const/4 v15, 0x0

    invoke-direct {v0, v15}, LqJ1;-><init>(I)V

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v6, :cond_f

    new-instance v2, Lab;

    const/4 v4, 0x4

    move-object/from16 v5, v18

    invoke-direct {v2, v5, v4}, Lab;-><init>(LV31;I)V

    invoke-virtual {v13, v2}, LfC;->j0(Ljava/lang/Object;)V

    goto :goto_c

    :cond_f
    move-object/from16 v5, v18

    :goto_c
    move-object/from16 v29, v2

    check-cast v29, Lte0;

    const/16 v30, 0xb

    const/16 v26, 0x0

    const/16 v27, 0x0

    move-object/from16 v28, v0

    invoke-static/range {v25 .. v30}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v0

    const/16 v2, 0x9

    int-to-float v2, v2

    invoke-static {v0, v11, v2}, LH02;->I(Lh11;FF)Lh11;

    move-result-object v0

    const/16 v2, 0x36

    invoke-static {v10, v8, v9, v2}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v2

    iget-wide v10, v13, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v4

    invoke-virtual {v13}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v9, v0}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v0

    invoke-virtual {v13}, LfC;->c0()V

    iget-boolean v10, v13, LfC;->S:Z

    if-eqz v10, :cond_10

    invoke-virtual {v13, v3}, LfC;->k(Lte0;)V

    goto :goto_d

    :cond_10
    invoke-virtual {v13}, LfC;->m0()V

    :goto_d
    invoke-static {v9, v2, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v9, v8, v7}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    move-object/from16 v2, v21

    invoke-static {v9, v1, v2}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v1, v24

    invoke-static {v9, v1}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    move-object/from16 v1, v20

    invoke-static {v9, v0, v1}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v0, p1

    move-object/from16 v12, v19

    invoke-static {v12, v0}, Lbz0;->D(LN30;LO30;)LF92;

    move-result-object v37

    const/16 v40, 0xc00

    const v41, 0xdffa

    const/16 v21, 0x0

    const-wide/16 v24, 0x0

    const/16 v26, 0x0

    const-wide/16 v27, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const-wide/16 v31, 0x0

    const/16 v33, 0x0

    const/16 v34, 0x0

    const/16 v35, 0x1

    const/16 v36, 0x0

    const/16 v39, 0x180

    move-object/from16 v38, v9

    move-object/from16 v20, v17

    invoke-static/range {v20 .. v41}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-wide/from16 v1, v22

    move-object/from16 v0, v38

    const v3, 0x7f080187

    const/4 v15, 0x0

    invoke-static {v3, v0, v15}, LYI;->F(ILXB;I)Lhl1;

    move-result-object v20

    const v3, 0x7f1300b4

    invoke-static {v0, v3}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v21

    const/16 v3, 0x12

    int-to-float v3, v3

    move-object/from16 v15, v46

    invoke-static {v15, v3}, Landroidx/compose/foundation/layout/b;->l(Lh11;F)Lh11;

    move-result-object v3

    invoke-interface {v5}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-eqz v4, :cond_11

    const/high16 v4, 0x43340000    # 180.0f

    goto :goto_e

    :cond_11
    const/4 v4, 0x0

    :goto_e
    invoke-static {v3, v4}, LpY0;->E(Lh11;F)Lh11;

    move-result-object v22

    new-instance v3, LPo;

    const/4 v4, 0x5

    invoke-direct {v3, v1, v2, v4}, LPo;-><init>(JI)V

    const v28, 0x180008

    const/16 v29, 0x38

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    move-object/from16 v27, v0

    move-object/from16 v26, v3

    invoke-static/range {v20 .. v29}, LC90;->d(Lhl1;Ljava/lang/String;Lh11;Lp7;LcF;FLDz;LXB;II)V

    move-object/from16 v38, v27

    const/4 v11, 0x1

    invoke-virtual {v13, v11}, LfC;->p(Z)V

    invoke-virtual {v13, v11}, LfC;->p(Z)V

    new-instance v0, Lew2;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-direct {v0, v1}, Lew2;-><init>(F)V

    invoke-interface {v5}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v21

    move-object/from16 v1, v43

    iget-object v1, v1, LXi1;->o:LJg1;

    move-object/from16 v2, v42

    invoke-virtual {v13, v2}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    invoke-virtual {v13}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v3, :cond_12

    if-ne v4, v6, :cond_13

    :cond_12
    new-instance v4, LS;

    const/16 v3, 0x8

    invoke-direct {v4, v3, v2, v5}, LS;-><init>(ILjava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v13, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_13
    move-object/from16 v24, v4

    check-cast v24, Lkotlin/jvm/functions/Function1;

    const/16 v26, 0x6

    move-object/from16 v20, v0

    move-object/from16 v23, v1

    move-object/from16 v22, v12

    move-object/from16 v25, v38

    invoke-static/range {v20 .. v26}, Lr40;->c(Lh11;ZLN30;LJg1;Lkotlin/jvm/functions/Function1;LXB;I)V

    const/4 v11, 0x1

    invoke-virtual {v13, v11}, LfC;->p(Z)V

    return-object v44

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
