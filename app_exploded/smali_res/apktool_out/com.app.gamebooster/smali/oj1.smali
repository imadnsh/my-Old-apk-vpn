.class public final synthetic Loj1;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Lcom/app/gamebooster/features/overlay/OverlayService;


# direct methods
.method public synthetic constructor <init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V
    .locals 0

    iput p2, p0, Loj1;->a:I

    iput-object p1, p0, Loj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    move-object/from16 v0, p0

    iget v1, v0, Loj1;->a:I

    const/4 v2, 0x4

    const/4 v3, 0x6

    iget-object v4, v0, Loj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    sget-object v5, LWB;->a:LZ81;

    sget-object v6, LTi2;->a:LTi2;

    const/4 v7, 0x1

    const/4 v8, 0x2

    const/4 v9, 0x0

    packed-switch v1, :pswitch_data_0

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    sget v3, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v8, :cond_0

    move v3, v7

    goto :goto_0

    :cond_0
    move v3, v9

    :goto_0
    and-int/2addr v2, v7

    check-cast v1, LfC;

    invoke-virtual {v1, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_e

    iget-object v12, v0, Loj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    invoke-virtual {v12}, Lcom/app/gamebooster/features/overlay/OverlayService;->e()Ljj1;

    move-result-object v2

    iget-object v3, v12, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v4, v12, Lcom/app/gamebooster/features/overlay/OverlayService;->p:Ljava/lang/String;

    iget-object v7, v3, Lgz2;->c:Ljava/lang/Object;

    check-cast v7, LuD1;

    iget-object v7, v7, LuD1;->a:Lg02;

    invoke-virtual {v7}, Lg02;->getValue()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LXi1;

    iget-object v7, v7, LXi1;->l:Ljava/lang/String;

    invoke-virtual {v1, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_1

    if-ne v11, v5, :cond_2

    :cond_1
    new-instance v10, Lp8;

    const/16 v16, 0x0

    const/16 v17, 0x9

    const/4 v11, 0x0

    const-class v13, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v14, "showIdleOverlay"

    const-string v15, "showIdleOverlay()V"

    invoke-direct/range {v10 .. v17}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    move-object v11, v10

    :cond_2
    check-cast v11, LtE0;

    move-object/from16 v18, v11

    check-cast v18, Lte0;

    invoke-virtual {v1, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_3

    if-ne v11, v5, :cond_4

    :cond_3
    new-instance v10, Lp8;

    const/16 v16, 0x0

    const/16 v17, 0xa

    const/4 v11, 0x0

    const-class v13, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v14, "hideOverlay"

    const-string v15, "hideOverlay()V"

    invoke-direct/range {v10 .. v17}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    move-object v11, v10

    :cond_4
    check-cast v11, LtE0;

    move-object/from16 v19, v11

    check-cast v19, Lte0;

    invoke-virtual {v1, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_5

    if-ne v11, v5, :cond_6

    :cond_5
    new-instance v10, Lp8;

    const/16 v16, 0x0

    const/16 v17, 0xb

    const/4 v11, 0x0

    const-class v13, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v14, "openApp"

    const-string v15, "openApp()V"

    invoke-direct/range {v10 .. v17}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    move-object v11, v10

    :cond_6
    check-cast v11, LtE0;

    move-object/from16 v16, v11

    check-cast v16, Lte0;

    invoke-virtual {v1, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_7

    if-ne v11, v5, :cond_8

    :cond_7
    new-instance v11, Loj1;

    invoke-direct {v11, v12, v9}, Loj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_8
    move-object/from16 v17, v11

    check-cast v17, Lkotlin/jvm/functions/Function2;

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-ne v10, v5, :cond_9

    new-instance v10, LR71;

    invoke-direct {v10, v8}, LR71;-><init>(I)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_9
    check-cast v10, Lte0;

    invoke-virtual {v1, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v8, :cond_a

    if-ne v11, v5, :cond_b

    :cond_a
    new-instance v11, Lpj1;

    invoke-direct {v11, v12, v9}, Lpj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_b
    check-cast v11, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1, v12}, LfC;->h(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v13

    if-nez v8, :cond_c

    if-ne v13, v5, :cond_d

    :cond_c
    new-instance v13, Lqj1;

    invoke-direct {v13, v12, v9}, Lqj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v13}, LfC;->j0(Ljava/lang/Object;)V

    :cond_d
    move-object/from16 v20, v13

    check-cast v20, Lte0;

    const/high16 v22, 0x6000000

    move-object/from16 v21, v1

    move-object v12, v4

    move-object v13, v7

    move-object/from16 v14, v18

    move-object/from16 v15, v19

    move-object/from16 v18, v10

    move-object/from16 v19, v11

    move-object v10, v2

    move-object v11, v3

    invoke-static/range {v10 .. v22}, Ls81;->d(Ljj1;Lgz2;Ljava/lang/String;Ljava/lang/String;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function2;Lte0;Lkotlin/jvm/functions/Function1;Lte0;LXB;I)V

    goto :goto_1

    :cond_e
    move-object/from16 v21, v1

    invoke-virtual/range {v21 .. v21}, LfC;->R()V

    :goto_1
    return-object v6

    :pswitch_0
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v10, p2

    check-cast v10, Ljava/lang/Integer;

    invoke-virtual {v10}, Ljava/lang/Integer;->intValue()I

    move-result v10

    sget v11, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    and-int/lit8 v11, v10, 0x3

    if-eq v11, v8, :cond_f

    move v11, v7

    goto :goto_2

    :cond_f
    move v11, v9

    :goto_2
    and-int/2addr v10, v7

    check-cast v1, LfC;

    invoke-virtual {v1, v10, v11}, LfC;->O(IZ)Z

    move-result v10

    if-eqz v10, :cond_15

    iget-object v10, v4, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v10, v10, Lgz2;->c:Ljava/lang/Object;

    check-cast v10, LuD1;

    invoke-static {v10, v1}, Lje0;->n(Le02;LXB;)LV31;

    move-result-object v10

    invoke-interface {v10}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LXi1;

    iget-boolean v12, v10, LXi1;->c:Z

    sget v10, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v11, 0x1f

    if-lt v10, v11, :cond_12

    const v7, -0x430c0264

    invoke-virtual {v1, v7}, LfC;->Y(I)V

    invoke-virtual {v1, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v1, v12}, LfC;->g(Z)Z

    move-result v10

    or-int/2addr v7, v10

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v7, :cond_10

    if-ne v10, v5, :cond_11

    :cond_10
    new-instance v10, Lrj1;

    invoke-direct {v10, v4, v12, v9}, Lrj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;ZI)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_11
    check-cast v10, Lte0;

    invoke-static {v10, v1}, LGz0;->p(Lte0;LXB;)V

    invoke-virtual {v1, v9}, LfC;->p(Z)V

    goto :goto_3

    :cond_12
    const v10, -0x42f973a4

    invoke-virtual {v1, v10}, LfC;->Y(I)V

    invoke-virtual {v1, v4}, LfC;->h(Ljava/lang/Object;)Z

    move-result v10

    invoke-virtual {v1, v12}, LfC;->g(Z)Z

    move-result v11

    or-int/2addr v10, v11

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v11

    if-nez v10, :cond_13

    if-ne v11, v5, :cond_14

    :cond_13
    new-instance v11, Lrj1;

    invoke-direct {v11, v4, v12, v7}, Lrj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;ZI)V

    invoke-virtual {v1, v11}, LfC;->j0(Ljava/lang/Object;)V

    :cond_14
    check-cast v11, Lte0;

    invoke-static {v11, v1}, LGz0;->p(Lte0;LXB;)V

    invoke-virtual {v1, v9}, LfC;->p(Z)V

    :goto_3
    const/16 v5, 0xc8

    const/4 v7, 0x0

    invoke-static {v5, v9, v7, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v10

    invoke-static {v10, v8}, Lj10;->d(Llf2;I)Lo10;

    move-result-object v14

    invoke-static {v5, v9, v7, v3}, LK8;->A0(IILNY;I)Llf2;

    move-result-object v3

    invoke-static {v3, v8}, Lj10;->e(Llf2;I)LP30;

    move-result-object v15

    new-instance v3, LyG;

    invoke-direct {v3, v4, v2}, LyG;-><init>(Ljava/lang/Object;I)V

    const v2, -0x66b5c9c4

    invoke-static {v2, v3, v1}, LFB1;->x0(ILGe0;LXB;)LwB;

    move-result-object v17

    const v19, 0x30d80

    const/16 v20, 0x12

    const/4 v13, 0x0

    const/16 v16, 0x0

    move-object/from16 v18, v1

    invoke-static/range {v12 .. v20}, Lsh0;->c(ZLh11;Lo10;LP30;Ljava/lang/String;LwB;LXB;II)V

    goto :goto_4

    :cond_15
    move-object/from16 v18, v1

    invoke-virtual/range {v18 .. v18}, LfC;->R()V

    :goto_4
    return-object v6

    :pswitch_1
    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v2, p2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    sget v3, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    and-int/lit8 v3, v2, 0x3

    if-eq v3, v8, :cond_16

    move v3, v7

    goto :goto_5

    :cond_16
    move v3, v9

    :goto_5
    and-int/2addr v2, v7

    check-cast v1, LfC;

    invoke-virtual {v1, v2, v3}, LfC;->O(IZ)Z

    move-result v2

    if-eqz v2, :cond_18

    iget-object v2, v4, Lcom/app/gamebooster/features/overlay/OverlayService;->j:Lg02;

    invoke-static {v2, v1}, Lje0;->n(Le02;LXB;)LV31;

    move-result-object v2

    invoke-interface {v2}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Le40;

    if-nez v2, :cond_17

    const v2, -0x7fbad872

    invoke-virtual {v1, v2}, LfC;->Y(I)V

    invoke-virtual {v1, v9}, LfC;->p(Z)V

    goto :goto_6

    :cond_17
    const v3, -0x7fbad871

    invoke-virtual {v1, v3}, LfC;->Y(I)V

    sget-object v10, Landroidx/compose/foundation/layout/b;->c:Landroidx/compose/foundation/layout/FillElement;

    iget v11, v2, Le40;->a:F

    iget-object v12, v2, Le40;->b:Ljava/lang/String;

    iget-object v13, v2, Le40;->c:Ljava/lang/String;

    iget-object v14, v2, Le40;->d:Ljava/lang/String;

    iget-object v15, v2, Le40;->e:Ljava/lang/String;

    iget-object v3, v2, Le40;->f:Ljava/lang/String;

    iget-boolean v4, v2, Le40;->g:Z

    iget-wide v7, v2, Le40;->h:J

    iget v5, v2, Le40;->i:I

    iget-object v9, v2, Le40;->j:Ljava/lang/String;

    move-object/from16 v25, v1

    iget-object v1, v2, Le40;->k:Lte0;

    move-object/from16 v22, v1

    iget-object v1, v2, Le40;->l:Lte0;

    iget-object v2, v2, Le40;->m:Lte0;

    const/16 v26, 0x6

    move-object/from16 v23, v1

    move-object/from16 v24, v2

    move-object/from16 v16, v3

    move/from16 v17, v4

    move/from16 v20, v5

    move-wide/from16 v18, v7

    move-object/from16 v21, v9

    invoke-static/range {v10 .. v26}, Lsh0;->f(Lh11;FLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;Lte0;Lte0;Lte0;LXB;I)V

    move-object/from16 v1, v25

    const/4 v4, 0x0

    invoke-virtual {v1, v4}, LfC;->p(Z)V

    goto :goto_6

    :cond_18
    invoke-virtual {v1}, LfC;->R()V

    :goto_6
    return-object v6

    :pswitch_2
    move v4, v9

    move-object/from16 v1, p1

    check-cast v1, LXB;

    move-object/from16 v9, p2

    check-cast v9, Ljava/lang/Integer;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    sget v10, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    and-int/lit8 v10, v9, 0x3

    if-eq v10, v8, :cond_19

    move v4, v7

    :cond_19
    and-int/2addr v9, v7

    check-cast v1, LfC;

    invoke-virtual {v1, v9, v4}, LfC;->O(IZ)Z

    move-result v4

    if-eqz v4, :cond_35

    iget-object v11, v0, Loj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    iget-object v4, v11, Lcom/app/gamebooster/features/overlay/OverlayService;->m:Lgz2;

    iget-object v4, v4, Lgz2;->c:Ljava/lang/Object;

    check-cast v4, LuD1;

    invoke-static {v4, v1}, Lje0;->n(Le02;LXB;)LV31;

    move-result-object v4

    invoke-interface {v4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v9

    move-object/from16 v17, v9

    check-cast v17, LXi1;

    invoke-virtual {v11}, Lcom/app/gamebooster/features/overlay/OverlayService;->e()Ljj1;

    move-result-object v18

    invoke-virtual {v11}, Lcom/app/gamebooster/features/overlay/OverlayService;->k()I

    move-result v19

    invoke-interface {v4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LXi1;

    iget v4, v4, LXi1;->f:I

    const/high16 v9, 0x41300000    # 11.0f

    int-to-float v4, v4

    mul-float/2addr v4, v9

    const/high16 v9, 0x42c80000    # 100.0f

    div-float/2addr v4, v9

    invoke-static {v4}, Lfk0;->l0(F)I

    move-result v4

    if-ge v4, v3, :cond_1a

    goto :goto_7

    :cond_1a
    move v3, v4

    :goto_7
    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v4

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v9

    if-nez v4, :cond_1b

    if-ne v9, v5, :cond_1c

    :cond_1b
    new-instance v9, LGg;

    const/4 v15, 0x0

    const/16 v16, 0x4

    const/4 v10, 0x2

    const-class v12, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v13, "handleDrag"

    const-string v14, "handleDrag(FF)V"

    invoke-direct/range {v9 .. v16}, LGg;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v9}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1c
    check-cast v9, LtE0;

    move-object v4, v9

    check-cast v4, Lkotlin/jvm/functions/Function2;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_1d

    if-ne v10, v5, :cond_1e

    :cond_1d
    new-instance v9, Lp8;

    const/4 v15, 0x0

    const/16 v16, 0xf

    const/4 v10, 0x0

    const-class v12, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v13, "handleOverlayClick"

    const-string v14, "handleOverlayClick()V"

    invoke-direct/range {v9 .. v16}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v10, v9

    :cond_1e
    check-cast v10, LtE0;

    move-object/from16 v20, v10

    check-cast v20, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_1f

    if-ne v10, v5, :cond_20

    :cond_1f
    new-instance v9, Lp8;

    const/4 v15, 0x0

    const/16 v16, 0x10

    const/4 v10, 0x0

    const-class v12, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v13, "handlePillLongClick"

    const-string v14, "handlePillLongClick()V"

    invoke-direct/range {v9 .. v16}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v10, v9

    :cond_20
    check-cast v10, LtE0;

    move-object/from16 v21, v10

    check-cast v21, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_21

    if-ne v10, v5, :cond_22

    :cond_21
    new-instance v10, Lqj1;

    invoke-direct {v10, v11, v8}, Lqj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_22
    move-object/from16 v22, v10

    check-cast v22, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_23

    if-ne v10, v5, :cond_24

    :cond_23
    new-instance v10, Lqj1;

    const/4 v9, 0x3

    invoke-direct {v10, v11, v9}, Lqj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_24
    move-object/from16 v23, v10

    check-cast v23, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_25

    if-ne v10, v5, :cond_26

    :cond_25
    new-instance v10, Lqj1;

    invoke-direct {v10, v11, v2}, Lqj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_26
    move-object v2, v10

    check-cast v2, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_27

    if-ne v10, v5, :cond_28

    :cond_27
    new-instance v9, Lp8;

    const/4 v15, 0x0

    const/16 v16, 0x11

    const/4 v10, 0x0

    const-class v12, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v13, "showExpandedOverlay"

    const-string v14, "showExpandedOverlay()V"

    invoke-direct/range {v9 .. v16}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v10, v9

    :cond_28
    check-cast v10, LtE0;

    move-object/from16 v24, v10

    check-cast v24, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_29

    if-ne v10, v5, :cond_2a

    :cond_29
    new-instance v10, Lpj1;

    invoke-direct {v10, v11, v7}, Lpj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2a
    move-object v7, v10

    check-cast v7, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_2b

    if-ne v10, v5, :cond_2c

    :cond_2b
    new-instance v10, Lpj1;

    invoke-direct {v10, v11, v8}, Lpj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2c
    move-object v8, v10

    check-cast v8, Lkotlin/jvm/functions/Function1;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_2d

    if-ne v10, v5, :cond_2e

    :cond_2d
    new-instance v10, Lqj1;

    const/4 v9, 0x5

    invoke-direct {v10, v11, v9}, Lqj1;-><init>(Lcom/app/gamebooster/features/overlay/OverlayService;I)V

    invoke-virtual {v1, v10}, LfC;->j0(Ljava/lang/Object;)V

    :cond_2e
    move-object/from16 v25, v10

    check-cast v25, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_2f

    if-ne v10, v5, :cond_30

    :cond_2f
    new-instance v9, Lp8;

    const/4 v15, 0x0

    const/16 v16, 0xc

    const/4 v10, 0x0

    const-class v12, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v13, "handlePillLongClick"

    const-string v14, "handlePillLongClick()V"

    invoke-direct/range {v9 .. v16}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v10, v9

    :cond_30
    check-cast v10, LtE0;

    move-object/from16 v26, v10

    check-cast v26, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_31

    if-ne v10, v5, :cond_32

    :cond_31
    new-instance v9, Lp8;

    const/4 v15, 0x0

    const/16 v16, 0xd

    const/4 v10, 0x0

    const-class v12, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v13, "handlePillClick"

    const-string v14, "handlePillClick()V"

    invoke-direct/range {v9 .. v16}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v10, v9

    :cond_32
    check-cast v10, LtE0;

    move-object/from16 v27, v10

    check-cast v27, Lte0;

    invoke-virtual {v1, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v9

    invoke-virtual {v1}, LfC;->L()Ljava/lang/Object;

    move-result-object v10

    if-nez v9, :cond_33

    if-ne v10, v5, :cond_34

    :cond_33
    new-instance v9, Lp8;

    const/4 v15, 0x0

    const/16 v16, 0xe

    const/4 v10, 0x0

    const-class v12, Lcom/app/gamebooster/features/overlay/OverlayService;

    const-string v13, "refreshOverlayLayout"

    const-string v14, "refreshOverlayLayout()V"

    invoke-direct/range {v9 .. v16}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-virtual {v1, v9}, LfC;->j0(Ljava/lang/Object;)V

    move-object v10, v9

    :cond_34
    check-cast v10, LtE0;

    check-cast v10, Lte0;

    const/16 v29, 0x0

    move-object/from16 v11, v17

    move-object/from16 v17, v21

    move-object/from16 v21, v24

    move-object/from16 v24, v25

    move-object/from16 v25, v26

    move-object/from16 v26, v27

    move-object/from16 v27, v10

    const/4 v10, 0x0

    move-object/from16 v28, v1

    move v14, v3

    move-object v15, v4

    move-object/from16 v12, v18

    move/from16 v13, v19

    move-object/from16 v16, v20

    move-object/from16 v18, v22

    move-object/from16 v19, v23

    move-object/from16 v20, v2

    move-object/from16 v22, v7

    move-object/from16 v23, v8

    invoke-static/range {v10 .. v29}, LFB1;->J(Lh11;LXi1;Ljj1;IILkotlin/jvm/functions/Function2;Lte0;Lte0;Lte0;Lte0;Lte0;Lte0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lte0;Lte0;Lte0;Lte0;LXB;I)V

    goto :goto_8

    :cond_35
    move-object/from16 v28, v1

    invoke-virtual/range {v28 .. v28}, LfC;->R()V

    :goto_8
    return-object v6

    :pswitch_3
    move-object/from16 v8, p1

    check-cast v8, Lte0;

    move-object/from16 v12, p2

    check-cast v12, Lkotlin/jvm/functions/Function1;

    sget v1, Lcom/app/gamebooster/features/overlay/OverlayService;->t:I

    const-string v1, "onSuccess"

    invoke-static {v8, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "onError"

    invoke-static {v12, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    sget v1, Lcom/app/gamebooster/SoftrouterService;->j:I

    iget-object v9, v0, Loj1;->b:Lcom/app/gamebooster/features/overlay/OverlayService;

    invoke-static {v9}, Lsh0;->X(Landroid/content/Context;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v10

    new-instance v7, Lr6;

    invoke-direct/range {v7 .. v12}, Lr6;-><init>(Lte0;Lcom/app/gamebooster/features/overlay/OverlayService;JLkotlin/jvm/functions/Function1;)V

    iget-object v1, v9, Lcom/app/gamebooster/features/overlay/OverlayService;->q:Landroid/os/Handler;

    invoke-virtual {v1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-object v6

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
