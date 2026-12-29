.class public final synthetic Lp40;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:I

.field public final synthetic c:Ljava/util/ArrayList;

.field public final synthetic d:LXi1;

.field public final synthetic e:Lkotlin/jvm/functions/Function1;


# direct methods
.method public synthetic constructor <init>(IILjava/util/ArrayList;LXi1;Lkotlin/jvm/functions/Function1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lp40;->a:I

    iput p2, p0, Lp40;->b:I

    iput-object p3, p0, Lp40;->c:Ljava/util/ArrayList;

    iput-object p4, p0, Lp40;->d:LXi1;

    iput-object p5, p0, Lp40;->e:Lkotlin/jvm/functions/Function1;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 22

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, LQc;

    move-object/from16 v8, p2

    check-cast v8, LXB;

    move-object/from16 v2, p3

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v2, "$this$AnimatedVisibility"

    invoke-static {v1, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/high16 v1, 0x3f800000    # 1.0f

    sget-object v2, Le11;->a:Le11;

    invoke-static {v2, v1}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v9

    sget v13, Lv30;->d:F

    const/4 v14, 0x7

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    invoke-static/range {v9 .. v14}, LH02;->L(Lh11;FFFFI)Lh11;

    move-result-object v1

    invoke-static {v13}, LLh;->g(F)LJh;

    move-result-object v2

    sget-object v3, LyV0;->n:LBn;

    const/4 v11, 0x6

    invoke-static {v2, v3, v8, v11}, LYz;->a(LKh;Ll7;LXB;I)LaA;

    move-result-object v2

    move-object v12, v8

    check-cast v12, LfC;

    iget-wide v3, v12, LfC;->T:J

    invoke-static {v3, v4}, Ljava/lang/Long;->hashCode(J)I

    move-result v3

    invoke-virtual {v12}, LfC;->l()Lsn1;

    move-result-object v4

    invoke-static {v8, v1}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v1

    sget-object v5, LUB;->S8:LTB;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v5, LTB;->b:LQC;

    invoke-virtual {v12}, LfC;->c0()V

    iget-boolean v6, v12, LfC;->S:Z

    if-eqz v6, :cond_0

    invoke-virtual {v12, v5}, LfC;->k(Lte0;)V

    goto :goto_0

    :cond_0
    invoke-virtual {v12}, LfC;->m0()V

    :goto_0
    sget-object v5, LTB;->f:LAb;

    invoke-static {v8, v2, v5}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->e:LAb;

    invoke-static {v8, v4, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    sget-object v3, LTB;->g:LAb;

    invoke-static {v8, v2, v3}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v2, LTB;->h:Li3;

    invoke-static {v8, v2}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v2, LTB;->d:LAb;

    invoke-static {v8, v1, v2}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    iget v1, v0, Lp40;->a:I

    iget v2, v0, Lp40;->b:I

    const/4 v13, 0x0

    const/4 v14, 0x1

    if-ge v1, v2, :cond_1

    move v1, v14

    goto :goto_1

    :cond_1
    move v1, v13

    :goto_1
    const v2, 0x3c7eb192

    invoke-virtual {v12, v2}, LfC;->Y(I)V

    iget-object v2, v0, Lp40;->c:Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v21

    :goto_2
    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_e

    invoke-interface/range {v21 .. v21}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lnj1;

    iget-object v4, v0, Lp40;->d:LXi1;

    iget-object v5, v4, LXi1;->j:Ljava/util/List;

    invoke-interface {v5, v3}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_3

    if-eqz v1, :cond_2

    goto :goto_3

    :cond_2
    move v6, v13

    goto :goto_4

    :cond_3
    :goto_3
    move v6, v14

    :goto_4
    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v7

    if-eq v7, v14, :cond_9

    const/4 v9, 0x2

    if-eq v7, v9, :cond_8

    const/4 v9, 0x4

    if-eq v7, v9, :cond_7

    const/4 v9, 0x5

    if-eq v7, v9, :cond_6

    if-eq v7, v11, :cond_5

    const/16 v9, 0x8

    if-eq v7, v9, :cond_4

    const v7, -0x3dd5d8

    invoke-virtual {v12, v7}, LfC;->Y(I)V

    invoke-virtual {v12, v13}, LfC;->p(Z)V

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v7

    goto :goto_5

    :cond_4
    const v7, -0x3ddbfc

    invoke-virtual {v12, v7}, LfC;->Y(I)V

    const v7, 0x7f130057

    invoke-static {v12, v7}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v12, v13}, LfC;->p(Z)V

    goto :goto_5

    :cond_5
    const v7, -0x3de58f

    invoke-virtual {v12, v7}, LfC;->Y(I)V

    const v7, 0x7f130221

    invoke-static {v12, v7}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v12, v13}, LfC;->p(Z)V

    goto :goto_5

    :cond_6
    const v7, -0x3defa7

    invoke-virtual {v12, v7}, LfC;->Y(I)V

    const v7, 0x7f13022b

    invoke-static {v12, v7}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v12, v13}, LfC;->p(Z)V

    goto :goto_5

    :cond_7
    const v7, -0x3df9cf

    invoke-virtual {v12, v7}, LfC;->Y(I)V

    const v7, 0x7f130228

    invoke-static {v12, v7}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v12, v13}, LfC;->p(Z)V

    goto :goto_5

    :cond_8
    const v7, -0x3e0ed9

    invoke-virtual {v12, v7}, LfC;->Y(I)V

    const v7, 0x7f13012e

    invoke-static {v12, v7}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v12, v13}, LfC;->p(Z)V

    goto :goto_5

    :cond_9
    const v7, -0x3e04df

    invoke-virtual {v12, v7}, LfC;->Y(I)V

    const v7, 0x7f130215

    invoke-static {v12, v7}, LUv2;->l0(LXB;I)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v12, v13}, LfC;->p(Z)V

    :goto_5
    if-nez v5, :cond_b

    if-eqz v1, :cond_a

    goto :goto_6

    :cond_a
    move v9, v13

    goto :goto_7

    :cond_b
    :goto_6
    move v9, v14

    :goto_7
    invoke-virtual {v12, v6}, LfC;->g(Z)Z

    move-result v10

    invoke-virtual {v12, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v10, v15

    invoke-virtual {v12, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v15

    or-int/2addr v10, v15

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v15

    invoke-virtual {v12, v15}, LfC;->d(I)Z

    move-result v15

    or-int/2addr v10, v15

    iget-object v15, v0, Lp40;->e:Lkotlin/jvm/functions/Function1;

    invoke-virtual {v12, v15}, LfC;->f(Ljava/lang/Object;)Z

    move-result v16

    or-int v10, v10, v16

    invoke-virtual {v12}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_c

    sget-object v10, LWB;->a:LZ81;

    if-ne v11, v10, :cond_d

    :cond_c
    move-object/from16 v20, v15

    goto :goto_8

    :cond_d
    move-object/from16 v18, v2

    goto :goto_9

    :goto_8
    new-instance v15, LcG;

    move-object/from16 v18, v2

    move-object/from16 v19, v3

    move-object/from16 v17, v4

    move/from16 v16, v6

    invoke-direct/range {v15 .. v20}, LcG;-><init>(ZLXi1;Ljava/util/ArrayList;Lnj1;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {v12, v15}, LfC;->j0(Ljava/lang/Object;)V

    move-object v11, v15

    :goto_9
    check-cast v11, Lkotlin/jvm/functions/Function1;

    move v6, v9

    const/4 v9, 0x0

    const/4 v10, 0x5

    const/4 v2, 0x0

    const/4 v4, 0x0

    move-object v3, v7

    move-object v7, v11

    invoke-static/range {v2 .. v10}, Lrh0;->c(Lh11;Ljava/lang/String;Ljava/lang/String;ZZLkotlin/jvm/functions/Function1;LXB;II)V

    move-object/from16 v2, v18

    const/4 v11, 0x6

    goto/16 :goto_2

    :cond_e
    invoke-virtual {v12, v13}, LfC;->p(Z)V

    invoke-virtual {v12, v14}, LfC;->p(Z)V

    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
