.class public final synthetic Loi1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHe0;


# instance fields
.field public final synthetic a:Z

.field public final synthetic b:F

.field public final synthetic c:Lzz;

.field public final synthetic d:Lo10;

.field public final synthetic e:LP30;

.field public final synthetic f:Z

.field public final synthetic g:Lte0;

.field public final synthetic h:Lte0;

.field public final synthetic i:Lkotlin/jvm/functions/Function2;

.field public final synthetic j:Ljj1;

.field public final synthetic k:Ljava/util/ArrayList;

.field public final synthetic l:Z

.field public final synthetic m:I

.field public final synthetic n:F

.field public final synthetic o:LXi1;

.field public final synthetic p:Lte0;

.field public final synthetic q:Lte0;


# direct methods
.method public synthetic constructor <init>(ZFLzz;Lo10;LP30;ZLte0;Lte0;Lkotlin/jvm/functions/Function2;Ljj1;Ljava/util/ArrayList;ZIFLXi1;Lte0;Lte0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, Loi1;->a:Z

    iput p2, p0, Loi1;->b:F

    iput-object p3, p0, Loi1;->c:Lzz;

    iput-object p4, p0, Loi1;->d:Lo10;

    iput-object p5, p0, Loi1;->e:LP30;

    iput-boolean p6, p0, Loi1;->f:Z

    iput-object p7, p0, Loi1;->g:Lte0;

    iput-object p8, p0, Loi1;->h:Lte0;

    iput-object p9, p0, Loi1;->i:Lkotlin/jvm/functions/Function2;

    iput-object p10, p0, Loi1;->j:Ljj1;

    iput-object p11, p0, Loi1;->k:Ljava/util/ArrayList;

    iput-boolean p12, p0, Loi1;->l:Z

    iput p13, p0, Loi1;->m:I

    iput p14, p0, Loi1;->n:F

    iput-object p15, p0, Loi1;->o:LXi1;

    move-object/from16 p1, p16

    iput-object p1, p0, Loi1;->p:Lte0;

    move-object/from16 p1, p17

    iput-object p1, p0, Loi1;->q:Lte0;

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    check-cast v1, Ljq;

    move-object/from16 v2, p2

    check-cast v2, LXB;

    move-object/from16 v3, p3

    check-cast v3, Ljava/lang/Integer;

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    const-string v4, "$this$BoxWithConstraints"

    invoke-static {v1, v4}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    and-int/lit8 v4, v3, 0x6

    const/4 v5, 0x2

    if-nez v4, :cond_1

    move-object v4, v2

    check-cast v4, LfC;

    invoke-virtual {v4, v1}, LfC;->f(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    const/4 v4, 0x4

    goto :goto_0

    :cond_0
    move v4, v5

    :goto_0
    or-int/2addr v3, v4

    :cond_1
    and-int/lit8 v4, v3, 0x13

    const/16 v6, 0x12

    const/4 v7, 0x0

    const/4 v8, 0x1

    if-eq v4, v6, :cond_2

    move v4, v8

    goto :goto_1

    :cond_2
    move v4, v7

    :goto_1
    and-int/2addr v3, v8

    move-object v15, v2

    check-cast v15, LfC;

    invoke-virtual {v15, v3, v4}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_a

    iget-boolean v9, v0, Loi1;->a:Z

    iget v2, v0, Loi1;->b:F

    iget-object v3, v0, Loi1;->c:Lzz;

    const/4 v4, 0x3

    if-eqz v9, :cond_4

    if-eqz v3, :cond_3

    const/16 v6, 0x17

    int-to-float v6, v6

    goto :goto_2

    :cond_3
    int-to-float v6, v4

    :goto_2
    add-float/2addr v6, v2

    goto :goto_3

    :cond_4
    int-to-float v6, v7

    :goto_3
    check-cast v1, Lkq;

    invoke-virtual {v1}, Lkq;->b()F

    move-result v1

    sub-float/2addr v1, v6

    new-instance v6, LGV;

    invoke-direct {v6, v1}, LGV;-><init>(F)V

    const/16 v1, 0x78

    int-to-float v1, v1

    invoke-static {v1, v6}, LGD0;->e(FLGV;)Ljava/lang/Comparable;

    move-result-object v1

    check-cast v1, LGV;

    iget v1, v1, LGV;->a:F

    sget-object v6, LyV0;->l:LCn;

    int-to-float v4, v4

    invoke-static {v4}, LLh;->g(F)LJh;

    move-result-object v4

    const/16 v10, 0x36

    invoke-static {v4, v6, v15, v10}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v4

    iget-wide v10, v15, LfC;->T:J

    invoke-static {v10, v11}, Ljava/lang/Long;->hashCode(J)I

    move-result v6

    invoke-virtual {v15}, LfC;->l()Lsn1;

    move-result-object v10

    sget-object v11, Le11;->a:Le11;

    invoke-static {v15, v11}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v11

    sget-object v12, LUB;->S8:LTB;

    invoke-virtual {v12}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v12, LTB;->b:LQC;

    invoke-virtual {v15}, LfC;->c0()V

    iget-boolean v13, v15, LfC;->S:Z

    if-eqz v13, :cond_5

    invoke-virtual {v15, v12}, LfC;->k(Lte0;)V

    goto :goto_4

    :cond_5
    invoke-virtual {v15}, LfC;->m0()V

    :goto_4
    sget-object v12, LTB;->f:LAb;

    invoke-static {v15, v4, v12}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->e:LAb;

    invoke-static {v15, v10, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    sget-object v6, LTB;->g:LAb;

    invoke-static {v15, v4, v6}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v4, LTB;->h:Li3;

    invoke-static {v15, v4}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v4, LTB;->d:LAb;

    invoke-static {v15, v11, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    new-instance v16, Lli1;

    const/16 v22, 0x0

    iget-object v4, v0, Loi1;->g:Lte0;

    iget-object v6, v0, Loi1;->h:Lte0;

    iget-object v10, v0, Loi1;->i:Lkotlin/jvm/functions/Function2;

    move/from16 v17, v2

    move-object/from16 v21, v3

    move-object/from16 v18, v4

    move-object/from16 v19, v6

    move-object/from16 v20, v10

    invoke-direct/range {v16 .. v22}, Lli1;-><init>(FLte0;Lte0;Lkotlin/jvm/functions/Function2;Lzz;I)V

    move-object/from16 v2, v16

    const v3, -0x3e49d960

    invoke-static {v3, v2, v15}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v14

    const/4 v10, 0x0

    iget-object v11, v0, Loi1;->d:Lo10;

    iget-object v12, v0, Loi1;->e:LP30;

    const/4 v13, 0x0

    const v16, 0x180006

    invoke-static/range {v9 .. v16}, Lsh0;->b(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;I)V

    move/from16 v2, v16

    sget-object v3, LPY;->a:LRH;

    const/16 v4, 0x64

    invoke-static {v4, v7, v3, v5}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v6

    const/16 v9, 0xc

    invoke-static {v6, v9}, Lj10;->a(Llf2;I)Lo10;

    move-result-object v6

    invoke-virtual {v11, v6}, Lo10;->a(Lo10;)Lo10;

    move-result-object v11

    invoke-static {v4, v7, v3, v5}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v3

    sget-object v4, LyV0;->p:LBn;

    sget-object v5, LyV0;->n:LBn;

    const/16 v6, 0xc

    const/4 v7, 0x1

    and-int/2addr v6, v7

    if-eqz v6, :cond_6

    int-to-long v13, v7

    const/16 v3, 0x20

    shl-long v16, v13, v3

    const-wide v18, 0xffffffffL

    and-long v13, v13, v18

    or-long v13, v16, v13

    new-instance v3, LGx0;

    invoke-direct {v3, v13, v14}, LGx0;-><init>(J)V

    const/high16 v6, 0x43c80000    # 400.0f

    invoke-static {v6, v7, v3}, LK8;->x0(FILjava/lang/Object;)LMY1;

    move-result-object v3

    :cond_6
    and-int/lit8 v6, v9, 0x2

    if-eqz v6, :cond_7

    move-object v6, v4

    goto :goto_5

    :cond_7
    move-object v6, v5

    :goto_5
    invoke-static {v6, v5}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_8

    sget-object v4, LyV0;->e:LDn;

    goto :goto_6

    :cond_8
    invoke-static {v6, v4}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_9

    sget-object v4, LyV0;->g:LDn;

    goto :goto_6

    :cond_9
    sget-object v4, LyV0;->f:LDn;

    :goto_6
    new-instance v5, LLj1;

    const/16 v6, 0x1d

    invoke-direct {v5, v7, v6}, LLj1;-><init>(II)V

    invoke-static {v4, v3, v5}, Lj10;->f(Lp7;Lf80;Lkotlin/jvm/functions/Function1;)LP30;

    move-result-object v3

    invoke-virtual {v12, v3}, LP30;->a(LP30;)LP30;

    move-result-object v12

    new-instance v16, Lmi1;

    iget-object v3, v0, Loi1;->j:Ljj1;

    iget-object v4, v0, Loi1;->k:Ljava/util/ArrayList;

    iget-boolean v5, v0, Loi1;->l:Z

    iget v6, v0, Loi1;->m:I

    iget v7, v0, Loi1;->n:F

    iget-object v9, v0, Loi1;->o:LXi1;

    iget-object v10, v0, Loi1;->p:Lte0;

    iget-object v13, v0, Loi1;->q:Lte0;

    move/from16 v17, v1

    move-object/from16 v18, v3

    move-object/from16 v19, v4

    move/from16 v21, v6

    move/from16 v22, v7

    move-object/from16 v23, v9

    move-object/from16 v24, v10

    move-object/from16 v26, v13

    move-object/from16 v25, v20

    move/from16 v20, v5

    invoke-direct/range {v16 .. v26}, Lmi1;-><init>(FLjj1;Ljava/util/ArrayList;ZIFLXi1;Lte0;Lkotlin/jvm/functions/Function2;Lte0;)V

    move-object/from16 v1, v16

    const v3, 0x22928049

    invoke-static {v3, v1, v15}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v14

    iget-boolean v9, v0, Loi1;->f:Z

    const/4 v10, 0x0

    const/4 v13, 0x0

    move/from16 v16, v2

    invoke-static/range {v9 .. v16}, Lsh0;->b(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;I)V

    invoke-virtual {v15, v8}, LfC;->p(Z)V

    goto :goto_7

    :cond_a
    invoke-virtual {v15}, LfC;->R()V

    :goto_7
    sget-object v1, LTi2;->a:LTi2;

    return-object v1
.end method
