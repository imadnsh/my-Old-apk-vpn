.class public final synthetic Lhq;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic a:I

.field public final synthetic b:Ljava/lang/Object;

.field public final synthetic c:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(ILjava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput p1, p0, Lhq;->a:I

    iput-object p2, p0, Lhq;->c:Ljava/lang/Object;

    iput-object p3, p0, Lhq;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 3
    iput p4, p0, Lhq;->a:I

    iput-object p1, p0, Lhq;->c:Ljava/lang/Object;

    iput-object p2, p0, Lhq;->b:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LwB;Ljava/lang/Object;I)V
    .locals 0

    .line 2
    iput p3, p0, Lhq;->a:I

    iput-object p1, p0, Lhq;->b:Ljava/lang/Object;

    iput-object p2, p0, Lhq;->c:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    iget v2, v0, Lhq;->a:I

    sget-object v3, LWB;->a:LZ81;

    const/4 v4, 0x7

    const/16 v5, 0x31

    const/4 v7, 0x2

    const/4 v9, 0x1

    sget-object v10, LTi2;->a:LTi2;

    iget-object v11, v0, Lhq;->b:Ljava/lang/Object;

    iget-object v12, v0, Lhq;->c:Ljava/lang/Object;

    packed-switch v2, :pswitch_data_0

    check-cast v12, Lq82;

    check-cast v11, LSG;

    move-object/from16 v13, p1

    check-cast v13, LZ62;

    move-object v14, v1

    check-cast v14, Landroid/content/Context;

    invoke-virtual {v12}, Lq82;->j()Z

    move-result v15

    invoke-virtual {v12}, Lq82;->m()Lwd;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    iget-object v1, v1, Lwd;->b:Ljava/lang/String;

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    iget-object v3, v12, Lq82;->w:Lv92;

    if-eqz v3, :cond_1

    iget-wide v3, v3, Lv92;->a:J

    iget-object v5, v12, Lq82;->b:Lvd1;

    const/16 v7, 0x20

    shr-long v6, v3, v7

    long-to-int v6, v6

    invoke-interface {v5, v6}, Lvd1;->N(I)I

    move-result v6

    const-wide v17, 0xffffffffL

    and-long v3, v3, v17

    long-to-int v3, v3

    invoke-interface {v5, v3}, Lvd1;->N(I)I

    move-result v3

    invoke-static {v6, v3}, Lbv2;->g(II)J

    move-result-wide v3

    new-instance v5, Lv92;

    invoke-direct {v5, v3, v4}, Lv92;-><init>(J)V

    goto :goto_1

    :cond_1
    move-object v5, v2

    :goto_1
    iget-object v3, v12, Lq82;->j:LNo1;

    new-instance v4, LIb;

    const/16 v6, 0xe

    invoke-direct {v4, v12, v11, v14, v6}, LIb;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    sget-object v6, LPo1;->a:LD02;

    sget v6, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v7, 0x1c

    if-lt v6, v7, :cond_2

    if-eqz v1, :cond_2

    if-eqz v5, :cond_2

    if-eqz v3, :cond_2

    instance-of v6, v3, LNo1;

    if-nez v6, :cond_3

    :cond_2
    move-object/from16 v16, v1

    goto/16 :goto_7

    :cond_3
    iget-wide v6, v5, Lv92;->a:J

    iget-object v9, v3, LNo1;->h:Ljava/lang/Object;

    iget-object v11, v3, LNo1;->e:Lj41;

    invoke-virtual {v11}, Lj41;->f()Z

    move-result v12

    if-nez v12, :cond_4

    move-object v12, v9

    goto :goto_3

    :cond_4
    iget-object v3, v3, LNo1;->g:LOl1;

    invoke-virtual {v3}, LOl1;->getValue()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LY62;

    move-object v12, v9

    if-eqz v3, :cond_5

    iget-wide v8, v3, LY62;->b:J

    invoke-static {v6, v7, v8, v9}, Lv92;->b(JJ)Z

    move-result v6

    if-eqz v6, :cond_5

    iget-object v6, v3, LY62;->a:Ljava/lang/CharSequence;

    invoke-static {v1, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    iget-object v3, v3, LY62;->c:Landroid/view/textclassifier/TextClassification;

    goto :goto_2

    :cond_5
    move-object v3, v2

    :goto_2
    invoke-virtual {v11, v2}, Lj41;->g(Ljava/lang/Object;)V

    move-object v2, v3

    :goto_3
    if-nez v2, :cond_6

    invoke-virtual {v4, v13}, LIb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_6

    :cond_6
    invoke-static {v2}, Li72;->o(Landroid/view/textclassifier/TextClassification;)Ljava/util/List;

    move-result-object v3

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_7

    new-instance v3, Lr72;

    const/4 v6, 0x0

    invoke-direct {v3, v12, v2, v6}, Lr72;-><init>(Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    iget-object v6, v13, LZ62;->a:LE31;

    invoke-virtual {v6, v3}, LE31;->a(Ljava/lang/Object;)V

    goto :goto_4

    :cond_7
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getIcon()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    if-nez v3, :cond_8

    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getLabel()Ljava/lang/CharSequence;

    move-result-object v3

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_a

    :cond_8
    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getIntent()Landroid/content/Intent;

    move-result-object v3

    if-nez v3, :cond_9

    invoke-virtual {v2}, Landroid/view/textclassifier/TextClassification;->getOnClickListener()Landroid/view/View$OnClickListener;

    move-result-object v3

    if-eqz v3, :cond_a

    :cond_9
    new-instance v3, Lr72;

    const/4 v6, -0x1

    invoke-direct {v3, v12, v2, v6}, Lr72;-><init>(Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    iget-object v6, v13, LZ62;->a:LE31;

    invoke-virtual {v6, v3}, LE31;->a(Ljava/lang/Object;)V

    :cond_a
    :goto_4
    invoke-virtual {v4, v13}, LIb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {v2}, Li72;->o(Landroid/view/textclassifier/TextClassification;)Ljava/util/List;

    move-result-object v3

    move-object v4, v3

    check-cast v4, Ljava/util/Collection;

    invoke-interface {v4}, Ljava/util/Collection;->size()I

    move-result v4

    const/4 v8, 0x0

    :goto_5
    if-ge v8, v4, :cond_c

    invoke-interface {v3, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/app/RemoteAction;

    if-lez v8, :cond_b

    new-instance v6, Lr72;

    invoke-direct {v6, v12, v2, v8}, Lr72;-><init>(Ljava/lang/Object;Landroid/view/textclassifier/TextClassification;I)V

    iget-object v7, v13, LZ62;->a:LE31;

    invoke-virtual {v7, v6}, LE31;->a(Ljava/lang/Object;)V

    :cond_b
    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    :cond_c
    :goto_6
    iget-wide v2, v5, Lv92;->a:J

    move-object/from16 v16, v1

    move-wide/from16 v17, v2

    invoke-static/range {v13 .. v18}, LK8;->o(LZ62;Landroid/content/Context;ZLjava/lang/String;J)V

    goto :goto_8

    :goto_7
    invoke-virtual {v4, v13}, LIb;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v16, :cond_d

    if-eqz v5, :cond_d

    iget-wide v1, v5, Lv92;->a:J

    move-wide/from16 v17, v1

    invoke-static/range {v13 .. v18}, LK8;->o(LZ62;Landroid/content/Context;ZLjava/lang/String;J)V

    :cond_d
    :goto_8
    return-object v10

    :pswitch_0
    check-cast v12, LY81;

    check-cast v11, Landroid/graphics/drawable/Drawable;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, LCg2;->r0(I)I

    move-result v1

    invoke-virtual {v12, v11, v2, v1}, LY81;->c(Landroid/graphics/drawable/Drawable;LXB;I)V

    return-object v10

    :pswitch_1
    check-cast v12, Lh11;

    check-cast v11, LwB;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v5}, LCg2;->r0(I)I

    move-result v1

    invoke-static {v12, v11, v2, v1}, Lqh2;->e(Lh11;LwB;LXB;I)V

    return-object v10

    :pswitch_2
    check-cast v12, LVE1;

    check-cast v11, LFN1;

    move-object/from16 v2, p1

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    iget v1, v12, LVE1;->a:F

    sub-float/2addr v2, v1

    invoke-interface {v11, v2}, LFN1;->a(F)F

    move-result v2

    add-float/2addr v2, v1

    iput v2, v12, LVE1;->a:F

    return-object v10

    :pswitch_3
    check-cast v12, LVE1;

    check-cast v11, LrM0;

    move-object/from16 v2, p1

    check-cast v2, Ljava/lang/Float;

    invoke-virtual {v2}, Ljava/lang/Float;->floatValue()F

    move-result v2

    check-cast v1, Ljava/lang/Float;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget v1, v12, LVE1;->a:F

    sub-float/2addr v2, v1

    iget-object v1, v11, LrM0;->b:LFN1;

    invoke-interface {v1, v2}, LFN1;->a(F)F

    move-result v1

    iget v2, v12, LVE1;->a:F

    add-float/2addr v2, v1

    iput v2, v12, LVE1;->a:F

    return-object v10

    :pswitch_4
    check-cast v12, LXN0;

    check-cast v11, Lkotlin/jvm/functions/Function1;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, LCg2;->r0(I)I

    move-result v1

    invoke-static {v12, v11, v2, v1}, LHP;->e(LXN0;Lkotlin/jvm/functions/Function1;LXB;I)V

    return-object v10

    :pswitch_5
    check-cast v11, LwB;

    check-cast v12, LCM0;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    and-int/lit8 v3, v1, 0x3

    if-eq v3, v7, :cond_e

    move v3, v9

    goto :goto_9

    :cond_e
    const/4 v3, 0x0

    :goto_9
    and-int/2addr v1, v9

    check-cast v2, LfC;

    invoke-virtual {v2, v1, v3}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_f

    const/16 v17, 0x0

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v11, v12, v2, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :cond_f
    invoke-virtual {v2}, LfC;->R()V

    :goto_a
    return-object v10

    :pswitch_6
    check-cast v12, LDL0;

    check-cast v11, LGL0;

    move-object/from16 v2, p1

    check-cast v2, LZ12;

    check-cast v1, LqE;

    new-instance v3, LHL0;

    invoke-direct {v3, v12, v2}, LHL0;-><init>(LDL0;LZ12;)V

    iget-wide v1, v1, LqE;->a:J

    invoke-interface {v11, v3, v1, v2}, LGL0;->a(LHL0;J)LoX0;

    move-result-object v1

    return-object v1

    :pswitch_7
    check-cast v12, LDL0;

    check-cast v11, LCL0;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    and-int/lit8 v4, v1, 0x3

    if-eq v4, v7, :cond_10

    move v4, v9

    goto :goto_b

    :cond_10
    const/4 v4, 0x0

    :goto_b
    and-int/2addr v1, v9

    check-cast v2, LfC;

    invoke-virtual {v2, v1, v4}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_17

    iget-object v1, v12, LDL0;->b:Lab;

    invoke-virtual {v1}, Lab;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEL0;

    iget v4, v11, LCL0;->c:I

    iget-object v5, v11, LCL0;->a:Ljava/lang/Object;

    invoke-interface {v1}, LEL0;->a()I

    move-result v6

    if-ge v4, v6, :cond_12

    invoke-interface {v1, v4}, LEL0;->e(I)Ljava/lang/Object;

    move-result-object v6

    invoke-virtual {v6, v5}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-nez v6, :cond_11

    goto :goto_c

    :cond_11
    const/4 v6, -0x1

    goto :goto_d

    :cond_12
    :goto_c
    invoke-interface {v1, v5}, LEL0;->d(Ljava/lang/Object;)I

    move-result v4

    const/4 v6, -0x1

    if-eq v4, v6, :cond_13

    iput v4, v11, LCL0;->c:I

    :cond_13
    :goto_d
    if-eq v4, v6, :cond_14

    const v6, -0x6339ef97

    invoke-virtual {v2, v6}, LfC;->Y(I)V

    iget-object v6, v12, LDL0;->a:LqL1;

    iget-object v7, v11, LCL0;->a:Ljava/lang/Object;

    const/16 v23, 0x0

    move-object/from16 v18, v1

    move-object/from16 v22, v2

    move/from16 v20, v4

    move-object/from16 v19, v6

    move-object/from16 v21, v7

    invoke-static/range {v18 .. v23}, LIK1;->I(LEL0;Ljava/lang/Object;ILjava/lang/Object;LXB;I)V

    const/4 v6, 0x0

    :goto_e
    invoke-virtual {v2, v6}, LfC;->p(Z)V

    goto :goto_f

    :cond_14
    const/4 v6, 0x0

    const v1, -0x63716822

    invoke-virtual {v2, v1}, LfC;->Y(I)V

    goto :goto_e

    :goto_f
    invoke-virtual {v2, v11}, LfC;->h(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_15

    if-ne v4, v3, :cond_16

    :cond_15
    new-instance v4, Lk0;

    const/16 v1, 0x17

    invoke-direct {v4, v11, v1}, Lk0;-><init>(Ljava/lang/Object;I)V

    invoke-virtual {v2, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_16
    check-cast v4, Lkotlin/jvm/functions/Function1;

    invoke-static {v5, v4, v2}, LGz0;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;LXB;)V

    goto :goto_10

    :cond_17
    invoke-virtual {v2}, LfC;->R()V

    :goto_10
    return-object v10

    :pswitch_8
    check-cast v12, Lh11;

    check-cast v11, Ljj1;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, LCg2;->r0(I)I

    move-result v1

    invoke-static {v12, v11, v2, v1}, LGz0;->g(Lh11;Ljj1;LXB;I)V

    return-object v10

    :pswitch_9
    check-cast v12, Lc72;

    check-cast v11, Lq72;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    and-int/lit8 v4, v1, 0x3

    if-eq v4, v7, :cond_18

    move v4, v9

    goto :goto_11

    :cond_18
    const/4 v4, 0x0

    :goto_11
    and-int/2addr v1, v9

    check-cast v2, LfC;

    invoke-virtual {v2, v1, v4}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_1b

    invoke-virtual {v2, v12}, LfC;->f(Ljava/lang/Object;)Z

    move-result v1

    invoke-virtual {v2}, LfC;->L()Ljava/lang/Object;

    move-result-object v4

    if-nez v1, :cond_19

    if-ne v4, v3, :cond_1a

    :cond_19
    new-instance v18, Lp8;

    const/16 v24, 0x0

    const/16 v25, 0x3

    const/16 v19, 0x0

    const-class v21, Lc72;

    const-string v22, "data"

    const-string v23, "data()Landroidx/compose/foundation/text/contextmenu/data/TextContextMenuData;"

    move-object/from16 v20, v12

    invoke-direct/range {v18 .. v25}, Lp8;-><init>(ILjava/lang/Object;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/String;II)V

    invoke-static/range {v18 .. v18}, Lje0;->t(Lte0;)LrR;

    move-result-object v4

    invoke-virtual {v2, v4}, LfC;->j0(Ljava/lang/Object;)V

    :cond_1a
    check-cast v4, Ld02;

    invoke-interface {v4}, Ld02;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lb72;

    const/4 v6, 0x0

    invoke-static {v11, v1, v2, v6}, LWP;->a(Lq72;Lb72;LXB;I)V

    goto :goto_12

    :cond_1b
    invoke-virtual {v2}, LfC;->R()V

    :goto_12
    return-object v10

    :pswitch_a
    check-cast v12, Lq72;

    check-cast v11, Lb72;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LCg2;->r0(I)I

    move-result v1

    invoke-static {v12, v11, v2, v1}, LWP;->a(Lq72;Lb72;LXB;I)V

    return-object v10

    :pswitch_b
    check-cast v12, LJs2;

    check-cast v11, LAh0;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LCg2;->r0(I)I

    move-result v1

    invoke-static {v12, v11, v2, v1}, LrJ;->e(LJs2;LAh0;LXB;I)V

    return-object v10

    :pswitch_c
    check-cast v12, LoF;

    check-cast v11, LnF;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v9}, LCg2;->r0(I)I

    move-result v1

    invoke-virtual {v12, v11, v2, v1}, LoF;->a(LnF;LXB;I)V

    return-object v10

    :pswitch_d
    check-cast v12, LuG1;

    check-cast v11, LjW1;

    move-object/from16 v2, p1

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    instance-of v3, v1, LHB;

    if-eqz v3, :cond_1c

    check-cast v1, LHB;

    iget-object v2, v12, LuG1;->f:LX31;

    invoke-virtual {v2, v1}, LX31;->b(Ljava/lang/Object;)V

    goto :goto_13

    :cond_1c
    instance-of v3, v1, LCI1;

    if-nez v3, :cond_1e

    instance-of v3, v1, LwG1;

    if-eqz v3, :cond_1d

    invoke-static {v11, v2, v1}, Lgw2;->Q(LjW1;ILjava/lang/Object;)V

    check-cast v1, LwG1;

    invoke-virtual {v12, v1}, LuG1;->e(LwG1;)V

    goto :goto_13

    :cond_1d
    instance-of v3, v1, LND1;

    if-eqz v3, :cond_1e

    invoke-static {v11, v2, v1}, Lgw2;->Q(LjW1;ILjava/lang/Object;)V

    check-cast v1, LND1;

    invoke-virtual {v1}, LND1;->d()V

    :cond_1e
    :goto_13
    return-object v10

    :pswitch_e
    check-cast v11, LwB;

    check-cast v12, Lkq;

    move-object/from16 v2, p1

    check-cast v2, LXB;

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    and-int/lit8 v3, v1, 0x3

    if-eq v3, v7, :cond_1f

    move v6, v9

    goto :goto_14

    :cond_1f
    const/4 v6, 0x0

    :goto_14
    and-int/2addr v1, v9

    check-cast v2, LfC;

    invoke-virtual {v2, v1, v6}, LfC;->O(IZ)Z

    move-result v1

    if-eqz v1, :cond_20

    const/16 v17, 0x0

    invoke-static/range {v17 .. v17}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v11, v12, v2, v1}, LwB;->invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_15

    :cond_20
    invoke-virtual {v2}, LfC;->R()V

    :goto_15
    return-object v10

    :pswitch_f
    check-cast v12, LnX0;

    check-cast v11, LwB;

    move-object/from16 v2, p1

    check-cast v2, LZ12;

    check-cast v1, LqE;

    new-instance v3, Lkq;

    iget-wide v4, v1, LqE;->a:J

    invoke-direct {v3, v2, v4, v5}, Lkq;-><init>(LZ12;J)V

    new-instance v4, Lhq;

    invoke-direct {v4, v11, v3, v9}, Lhq;-><init>(LwB;Ljava/lang/Object;I)V

    new-instance v3, LwB;

    const v5, -0x19bf96da

    invoke-direct {v3, v4, v9, v5}, LwB;-><init>(Ljava/lang/Object;ZI)V

    invoke-interface {v2, v10, v3}, LZ12;->e(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/util/List;

    move-result-object v3

    iget-wide v4, v1, LqE;->a:J

    invoke-interface {v12, v2, v3, v4, v5}, LnX0;->measure-3p2s80s(LpX0;Ljava/util/List;J)LoX0;

    move-result-object v1

    return-object v1

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_f
        :pswitch_e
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
        :pswitch_0
    .end packed-switch
.end method
