.class public final Lx8;
.super LO5;
.source "SourceFile"


# instance fields
.field public final synthetic e:I

.field public final synthetic f:LC2;


# direct methods
.method public synthetic constructor <init>(LC2;I)V
    .locals 0

    iput p2, p0, Lx8;->e:I

    iput-object p1, p0, Lx8;->f:LC2;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LO5;-><init>(I)V

    return-void
.end method


# virtual methods
.method public j(ILY2;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    iget v0, p0, Lx8;->e:I

    packed-switch v0, :pswitch_data_0

    return-void

    :pswitch_0
    iget-object v0, p0, Lx8;->f:LC2;

    check-cast v0, LC8;

    invoke-virtual {v0, p1, p2, p3, p4}, LC8;->j(ILY2;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final m(I)LY2;
    .locals 45

    move-object/from16 v0, p0

    move/from16 v1, p1

    iget v2, v0, Lx8;->e:I

    packed-switch v2, :pswitch_data_0

    iget-object v2, v0, Lx8;->f:LC2;

    check-cast v2, Lu40;

    invoke-virtual {v2, v1}, Lu40;->q(I)LY2;

    move-result-object v1

    iget-object v1, v1, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    invoke-static {v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->obtain(Landroid/view/accessibility/AccessibilityNodeInfo;)Landroid/view/accessibility/AccessibilityNodeInfo;

    move-result-object v1

    new-instance v2, LY2;

    invoke-direct {v2, v1}, LY2;-><init>(Landroid/view/accessibility/AccessibilityNodeInfo;)V

    return-object v2

    :pswitch_0
    iget-object v2, v0, Lx8;->f:LC2;

    check-cast v2, LC8;

    iget-object v3, v2, LC8;->g:Landroid/view/accessibility/AccessibilityManager;

    iget-object v4, v2, LC8;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v4}, Landroidx/compose/ui/platform/AndroidComposeView;->getViewTreeOwners()Lm8;

    move-result-object v5

    if-eqz v5, :cond_0

    iget-object v5, v5, Lm8;->a:LXN0;

    invoke-interface {v5}, LXN0;->getLifecycle()LHN0;

    move-result-object v5

    if-eqz v5, :cond_0

    check-cast v5, LZN0;

    iget-object v5, v5, LZN0;->d:LFN0;

    goto :goto_0

    :cond_0
    const/4 v5, 0x0

    :goto_0
    sget-object v7, LFN0;->a:LFN0;

    if-ne v5, v7, :cond_2

    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-static {}, LY2;->i()LY2;

    move-result-object v6

    goto :goto_1

    :cond_1
    const/4 v6, 0x0

    :goto_1
    move-object v8, v6

    move v6, v1

    move-object v1, v8

    move-object v8, v2

    goto/16 :goto_58

    :cond_2
    invoke-virtual {v2}, LC8;->s()Lwx0;

    move-result-object v5

    invoke-virtual {v5, v1}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LSP1;

    if-nez v5, :cond_3

    invoke-virtual {v3}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v3

    if-nez v3, :cond_1

    invoke-static {}, LY2;->i()LY2;

    move-result-object v6

    goto :goto_1

    :cond_3
    iget-object v7, v5, LSP1;->a:LQP1;

    invoke-virtual {v7}, LQP1;->k()LKP1;

    move-result-object v8

    iget-object v9, v7, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    sget-object v10, LUP1;->n:LXP1;

    iget-object v8, v8, LKP1;->a:LO31;

    invoke-virtual {v8, v10}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v8

    if-nez v8, :cond_4

    const/4 v8, 0x0

    :cond_4
    sget-object v10, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v8, v10}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    const/16 v10, 0x22

    if-eqz v8, :cond_6

    sget v12, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v12, v10, :cond_5

    invoke-static {v3}, LD2;->h(Landroid/view/accessibility/AccessibilityManager;)Z

    move-result v12

    goto :goto_2

    :cond_5
    const/4 v12, 0x1

    :goto_2
    if-nez v12, :cond_6

    move v6, v1

    move-object v8, v2

    const/4 v1, 0x0

    goto/16 :goto_58

    :cond_6
    invoke-static {}, LY2;->i()LY2;

    move-result-object v12

    iget-object v13, v12, LY2;->a:Landroid/view/accessibility/AccessibilityNodeInfo;

    sget v14, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v14, v10, :cond_7

    invoke-static {v13, v8}, LD2;->j(Landroid/view/accessibility/AccessibilityNodeInfo;Z)V

    goto :goto_3

    :cond_7
    const/16 v15, 0x40

    invoke-virtual {v12, v15, v8}, LY2;->j(IZ)V

    :goto_3
    const/4 v8, -0x1

    if-ne v1, v8, :cond_9

    invoke-virtual {v4}, Landroid/view/View;->getParentForAccessibility()Landroid/view/ViewParent;

    move-result-object v15

    instance-of v6, v15, Landroid/view/View;

    if-eqz v6, :cond_8

    check-cast v15, Landroid/view/View;

    goto :goto_4

    :cond_8
    const/4 v15, 0x0

    :goto_4
    iput v8, v12, LY2;->b:I

    invoke-virtual {v13, v15}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;)V

    goto :goto_6

    :cond_9
    invoke-virtual {v7}, LQP1;->l()LQP1;

    move-result-object v6

    if-eqz v6, :cond_a

    iget v6, v6, LQP1;->g:I

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    goto :goto_5

    :cond_a
    const/4 v6, 0x0

    :goto_5
    if-eqz v6, :cond_ac

    invoke-virtual {v6}, Ljava/lang/Number;->intValue()I

    move-result v6

    invoke-virtual {v4}, Landroidx/compose/ui/platform/AndroidComposeView;->getSemanticsOwner()LTP1;

    move-result-object v15

    invoke-virtual {v15}, LTP1;->a()LQP1;

    move-result-object v15

    iget v15, v15, LQP1;->g:I

    if-ne v6, v15, :cond_b

    move v6, v8

    :cond_b
    iput v6, v12, LY2;->b:I

    invoke-virtual {v13, v4, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setParent(Landroid/view/View;I)V

    :goto_6
    iput v1, v12, LY2;->c:I

    invoke-virtual {v13, v4, v1}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSource(Landroid/view/View;I)V

    invoke-virtual {v2, v5}, LC8;->k(LSP1;)Landroid/graphics/Rect;

    move-result-object v5

    invoke-virtual {v12, v5}, LY2;->l(Landroid/graphics/Rect;)V

    sget-object v5, LC8;->O:Lo31;

    iget-object v6, v2, LC8;->K:Ln31;

    iget-object v15, v2, LC8;->t:LWX1;

    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v11

    const-string v8, "android.view.View"

    invoke-virtual {v12, v8}, LY2;->n(Ljava/lang/CharSequence;)V

    iget-object v8, v7, LQP1;->d:LKP1;

    iget-object v10, v8, LKP1;->a:LO31;

    sget-object v0, LUP1;->F:LXP1;

    invoke-virtual {v10, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_c

    const-string v0, "android.widget.EditText"

    invoke-virtual {v12, v0}, LY2;->n(Ljava/lang/CharSequence;)V

    :cond_c
    sget-object v0, LUP1;->B:LXP1;

    invoke-virtual {v10, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_d

    const-string v0, "android.widget.TextView"

    invoke-virtual {v12, v0}, LY2;->n(Ljava/lang/CharSequence;)V

    :cond_d
    sget-object v0, LUP1;->y:LXP1;

    invoke-virtual {v10, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_e

    const/4 v0, 0x0

    :cond_e
    check-cast v0, LqJ1;

    move-object/from16 v17, v3

    if-eqz v0, :cond_14

    iget v3, v0, LqJ1;->a:I

    move-object/from16 v19, v15

    iget-boolean v15, v7, LQP1;->e:Z

    if-nez v15, :cond_10

    const/4 v15, 0x4

    invoke-static {v15, v7}, LQP1;->j(ILQP1;)Ljava/util/List;

    move-result-object v18

    invoke-interface/range {v18 .. v18}, Ljava/util/List;->isEmpty()Z

    move-result v18

    if-eqz v18, :cond_f

    goto :goto_8

    :cond_f
    :goto_7
    move-object/from16 v20, v5

    goto :goto_9

    :cond_10
    const/4 v15, 0x4

    :goto_8
    if-ne v3, v15, :cond_11

    const v3, 0x7f130274

    invoke-virtual {v11, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v12, v3}, LY2;->t(Ljava/lang/String;)V

    goto :goto_7

    :cond_11
    const/4 v15, 0x2

    if-ne v3, v15, :cond_12

    const v3, 0x7f130273

    invoke-virtual {v11, v3}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v12, v3}, LY2;->t(Ljava/lang/String;)V

    goto :goto_7

    :cond_12
    invoke-static {v3}, Laz0;->I(I)Ljava/lang/String;

    move-result-object v15

    move-object/from16 v20, v5

    const/4 v5, 0x5

    if-ne v3, v5, :cond_13

    invoke-virtual {v7}, LQP1;->o()Z

    move-result v3

    if-nez v3, :cond_13

    iget-boolean v3, v8, LKP1;->c:Z

    if-eqz v3, :cond_15

    :cond_13
    invoke-virtual {v12, v15}, LY2;->n(Ljava/lang/CharSequence;)V

    goto :goto_9

    :cond_14
    move-object/from16 v20, v5

    move-object/from16 v19, v15

    :cond_15
    :goto_9
    invoke-virtual {v4}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v13, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPackageName(Ljava/lang/CharSequence;)V

    invoke-static {v7}, LQF0;->L(LQP1;)Z

    move-result v3

    invoke-virtual {v13, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setImportantForAccessibility(Z)V

    const/16 v3, 0x22

    if-lt v14, v3, :cond_16

    invoke-static/range {v17 .. v17}, LD2;->h(Landroid/view/accessibility/AccessibilityManager;)Z

    move-result v3

    :goto_a
    const/4 v15, 0x4

    goto :goto_b

    :cond_16
    const/4 v3, 0x1

    goto :goto_a

    :goto_b
    invoke-static {v15, v7}, LQP1;->j(ILQP1;)Ljava/util/List;

    move-result-object v5

    move-object v14, v5

    check-cast v14, Ljava/util/Collection;

    invoke-interface {v14}, Ljava/util/Collection;->size()I

    move-result v14

    move/from16 v17, v3

    const/4 v3, 0x0

    const/4 v15, 0x0

    :goto_c
    if-ge v15, v14, :cond_1e

    invoke-interface {v5, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v21

    move-object/from16 v22, v5

    move-object/from16 v5, v21

    check-cast v5, LQP1;

    move/from16 v21, v14

    invoke-virtual {v2}, LC8;->s()Lwx0;

    move-result-object v14

    move/from16 v23, v15

    iget v15, v5, LQP1;->g:I

    invoke-virtual {v14, v15}, Lwx0;->a(I)Z

    move-result v14

    if-eqz v14, :cond_1d

    invoke-virtual {v4}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v14

    invoke-virtual {v14}, LDb;->getLayoutNodeToHolder()Ljava/util/HashMap;

    move-result-object v14

    iget-object v5, v5, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    invoke-virtual {v14, v5}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lyb;

    const/4 v14, -0x1

    if-ne v15, v14, :cond_17

    goto :goto_f

    :cond_17
    if-eqz v5, :cond_18

    invoke-virtual {v13, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;)V

    goto :goto_e

    :cond_18
    invoke-virtual {v2}, LC8;->s()Lwx0;

    move-result-object v5

    invoke-virtual {v5, v15}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LSP1;

    if-eqz v5, :cond_1a

    iget-object v5, v5, LSP1;->a:LQP1;

    if-eqz v5, :cond_1a

    invoke-virtual {v5}, LQP1;->k()LKP1;

    move-result-object v5

    sget-object v14, LUP1;->n:LXP1;

    iget-object v5, v5, LKP1;->a:LO31;

    invoke-virtual {v5, v14}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_19

    const/4 v5, 0x0

    :cond_19
    sget-object v14, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5, v14}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    goto :goto_d

    :cond_1a
    const/4 v5, 0x0

    :goto_d
    if-nez v17, :cond_1b

    if-nez v5, :cond_1c

    :cond_1b
    invoke-virtual {v13, v4, v15}, Landroid/view/accessibility/AccessibilityNodeInfo;->addChild(Landroid/view/View;I)V

    :cond_1c
    :goto_e
    invoke-virtual {v6, v15, v3}, Ln31;->f(II)V

    add-int/lit8 v3, v3, 0x1

    :cond_1d
    :goto_f
    add-int/lit8 v15, v23, 0x1

    move/from16 v14, v21

    move-object/from16 v5, v22

    goto :goto_c

    :cond_1e
    iget v3, v2, LC8;->l:I

    if-ne v1, v3, :cond_1f

    const/4 v3, 0x1

    invoke-virtual {v13, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    sget-object v3, LT2;->j:LT2;

    invoke-virtual {v12, v3}, LY2;->b(LT2;)V

    goto :goto_10

    :cond_1f
    const/4 v3, 0x0

    invoke-virtual {v13, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAccessibilityFocused(Z)V

    sget-object v3, LT2;->i:LT2;

    invoke-virtual {v12, v3}, LY2;->b(LT2;)V

    :goto_10
    invoke-static {v7}, LQF0;->C(LQP1;)Lwd;

    move-result-object v3

    if-eqz v3, :cond_3a

    invoke-virtual {v4}, Landroidx/compose/ui/platform/AndroidComposeView;->getFontFamilyResolver()LHb0;

    invoke-virtual {v4}, Landroidx/compose/ui/platform/AndroidComposeView;->getDensity()LcR;

    move-result-object v24

    iget-object v5, v2, LC8;->G:LpI1;

    new-instance v14, Landroid/text/SpannableString;

    iget-object v15, v3, Lwd;->b:Ljava/lang/String;

    move-object/from16 v17, v4

    iget-object v4, v3, Lwd;->a:Ljava/util/List;

    invoke-direct {v14, v15}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    move-object/from16 v27, v15

    iget-object v15, v3, Lwd;->c:Ljava/util/ArrayList;

    move-object/from16 v28, v9

    if-eqz v15, :cond_2b

    invoke-interface {v15}, Ljava/util/Collection;->size()I

    move-result v9

    move-object/from16 v29, v2

    const/4 v2, 0x0

    :goto_11
    if-ge v2, v9, :cond_2a

    invoke-interface {v15, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v21

    move/from16 v30, v2

    move-object/from16 v2, v21

    check-cast v2, Lvd;

    move/from16 v31, v9

    iget-object v9, v2, Lvd;->a:Ljava/lang/Object;

    check-cast v9, LPX1;

    move-object/from16 v32, v15

    iget v15, v2, Lvd;->b:I

    iget v2, v2, Lvd;->c:I

    move-object/from16 v33, v6

    iget-object v6, v9, LPX1;->a:LD82;

    move-object/from16 v34, v0

    invoke-interface {v6}, LD82;->b()J

    move-result-wide v0

    move-object/from16 v35, v7

    iget-wide v6, v9, LPX1;->b:J

    move-wide/from16 v22, v6

    iget-object v6, v9, LPX1;->c:Loc0;

    iget-object v7, v9, LPX1;->d:Lhc0;

    move-object/from16 v36, v6

    iget-object v6, v9, LPX1;->j:LE82;

    move-object/from16 v37, v8

    iget-object v8, v9, LPX1;->k:LJQ0;

    move-object/from16 v39, v10

    move-object/from16 v38, v11

    iget-wide v10, v9, LPX1;->l:J

    move-wide/from16 v40, v10

    iget-object v10, v9, LPX1;->m:Lv72;

    iget-object v9, v9, LPX1;->a:LD82;

    move-object/from16 v42, v12

    invoke-interface {v9}, LD82;->b()J

    move-result-wide v11

    invoke-static {v0, v1, v11, v12}, Lzz;->c(JJ)Z

    move-result v11

    const-wide/16 v43, 0x10

    if-eqz v11, :cond_20

    goto :goto_12

    :cond_20
    cmp-long v9, v0, v43

    if-eqz v9, :cond_21

    new-instance v9, LSz;

    invoke-direct {v9, v0, v1}, LSz;-><init>(J)V

    goto :goto_12

    :cond_21
    sget-object v0, LC82;->a:LC82;

    move-object v9, v0

    :goto_12
    invoke-interface {v9}, LD82;->b()J

    move-result-wide v0

    invoke-static {v14, v0, v1, v15, v2}, LQF0;->R(Landroid/text/Spannable;JII)V

    move/from16 v26, v2

    move-object/from16 v21, v14

    move/from16 v25, v15

    invoke-static/range {v21 .. v26}, LQF0;->S(Landroid/text/Spannable;JLcR;II)V

    move-object/from16 v0, v21

    move/from16 v1, v25

    if-nez v36, :cond_23

    if-eqz v7, :cond_22

    goto :goto_13

    :cond_22
    const/16 v7, 0x21

    goto :goto_16

    :cond_23
    :goto_13
    if-nez v36, :cond_24

    sget-object v9, Loc0;->e:Loc0;

    goto :goto_14

    :cond_24
    move-object/from16 v9, v36

    :goto_14
    if-eqz v7, :cond_25

    iget v7, v7, Lhc0;->a:I

    goto :goto_15

    :cond_25
    const/4 v7, 0x0

    :goto_15
    new-instance v11, Landroid/text/style/StyleSpan;

    invoke-static {v9, v7}, La61;->I(Loc0;I)I

    move-result v7

    invoke-direct {v11, v7}, Landroid/text/style/StyleSpan;-><init>(I)V

    const/16 v7, 0x21

    invoke-virtual {v0, v11, v1, v2, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :goto_16
    if-eqz v10, :cond_27

    iget v9, v10, Lv72;->a:I

    or-int/lit8 v10, v9, 0x1

    if-ne v10, v9, :cond_26

    new-instance v10, Landroid/text/style/UnderlineSpan;

    invoke-direct {v10}, Landroid/text/style/UnderlineSpan;-><init>()V

    invoke-virtual {v0, v10, v1, v2, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_26
    or-int/lit8 v10, v9, 0x2

    if-ne v10, v9, :cond_27

    new-instance v9, Landroid/text/style/StrikethroughSpan;

    invoke-direct {v9}, Landroid/text/style/StrikethroughSpan;-><init>()V

    invoke-virtual {v0, v9, v1, v2, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_27
    if-eqz v6, :cond_28

    new-instance v9, Landroid/text/style/ScaleXSpan;

    iget v6, v6, LE82;->a:F

    invoke-direct {v9, v6}, Landroid/text/style/ScaleXSpan;-><init>(F)V

    invoke-virtual {v0, v9, v1, v2, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_28
    invoke-static {v0, v8, v1, v2}, LQF0;->T(Landroid/text/Spannable;LJQ0;II)V

    cmp-long v6, v40, v43

    if-eqz v6, :cond_29

    new-instance v6, Landroid/text/style/BackgroundColorSpan;

    invoke-static/range {v40 .. v41}, LyB2;->a0(J)I

    move-result v8

    invoke-direct {v6, v8}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    invoke-virtual {v0, v6, v1, v2, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    :cond_29
    add-int/lit8 v2, v30, 0x1

    move/from16 v1, p1

    move-object v14, v0

    move/from16 v9, v31

    move-object/from16 v15, v32

    move-object/from16 v6, v33

    move-object/from16 v0, v34

    move-object/from16 v7, v35

    move-object/from16 v8, v37

    move-object/from16 v11, v38

    move-object/from16 v10, v39

    move-object/from16 v12, v42

    goto/16 :goto_11

    :cond_2a
    :goto_17
    move-object/from16 v34, v0

    move-object/from16 v33, v6

    move-object/from16 v35, v7

    move-object/from16 v37, v8

    move-object/from16 v39, v10

    move-object/from16 v38, v11

    move-object/from16 v42, v12

    move-object v0, v14

    goto :goto_18

    :cond_2b
    move-object/from16 v29, v2

    goto :goto_17

    :goto_18
    invoke-virtual/range {v27 .. v27}, Ljava/lang/String;->length()I

    move-result v1

    sget-object v2, Ls00;->a:Ls00;

    if-eqz v4, :cond_2d

    new-instance v6, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v7

    invoke-direct {v6, v7}, Ljava/util/ArrayList;-><init>(I)V

    move-object v7, v4

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v8, 0x0

    :goto_19
    if-ge v8, v7, :cond_2e

    invoke-interface {v4, v8}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    move-object v10, v9

    check-cast v10, Lvd;

    iget-object v11, v10, Lvd;->a:Ljava/lang/Object;

    instance-of v11, v11, Lzm2;

    if-eqz v11, :cond_2c

    iget v11, v10, Lvd;->b:I

    iget v10, v10, Lvd;->c:I

    const/4 v12, 0x0

    invoke-static {v12, v1, v11, v10}, Lxd;->b(IIII)Z

    move-result v10

    if-eqz v10, :cond_2c

    invoke-virtual {v6, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2c
    add-int/lit8 v8, v8, 0x1

    goto :goto_19

    :cond_2d
    move-object v6, v2

    :cond_2e
    move-object v1, v6

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v7, 0x0

    :goto_1a
    if-ge v7, v1, :cond_30

    invoke-interface {v6, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Lvd;

    iget-object v9, v8, Lvd;->a:Ljava/lang/Object;

    check-cast v9, Lzm2;

    iget v10, v8, Lvd;->b:I

    iget v8, v8, Lvd;->c:I

    instance-of v11, v9, Lzm2;

    if-eqz v11, :cond_2f

    new-instance v11, Landroid/text/style/TtsSpan$VerbatimBuilder;

    iget-object v9, v9, Lzm2;->a:Ljava/lang/String;

    invoke-direct {v11, v9}, Landroid/text/style/TtsSpan$VerbatimBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11}, Landroid/text/style/TtsSpan$Builder;->build()Landroid/text/style/TtsSpan;

    move-result-object v9

    const/16 v11, 0x21

    invoke-virtual {v0, v9, v10, v8, v11}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    add-int/lit8 v7, v7, 0x1

    goto :goto_1a

    :cond_2f
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_30
    invoke-virtual/range {v27 .. v27}, Ljava/lang/String;->length()I

    move-result v1

    if-eqz v4, :cond_32

    new-instance v2, Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/util/List;->size()I

    move-result v6

    invoke-direct {v2, v6}, Ljava/util/ArrayList;-><init>(I)V

    move-object v6, v4

    check-cast v6, Ljava/util/Collection;

    invoke-interface {v6}, Ljava/util/Collection;->size()I

    move-result v6

    const/4 v7, 0x0

    :goto_1b
    if-ge v7, v6, :cond_32

    invoke-interface {v4, v7}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    move-object v9, v8

    check-cast v9, Lvd;

    iget-object v10, v9, Lvd;->a:Ljava/lang/Object;

    instance-of v10, v10, LDk2;

    if-eqz v10, :cond_31

    iget v10, v9, Lvd;->b:I

    iget v9, v9, Lvd;->c:I

    const/4 v12, 0x0

    invoke-static {v12, v1, v10, v9}, Lxd;->b(IIII)Z

    move-result v9

    if-eqz v9, :cond_31

    invoke-virtual {v2, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_31
    add-int/lit8 v7, v7, 0x1

    goto :goto_1b

    :cond_32
    move-object v1, v2

    check-cast v1, Ljava/util/Collection;

    invoke-interface {v1}, Ljava/util/Collection;->size()I

    move-result v1

    const/4 v4, 0x0

    :goto_1c
    if-ge v4, v1, :cond_34

    invoke-interface {v2, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lvd;

    iget-object v7, v6, Lvd;->a:Ljava/lang/Object;

    check-cast v7, LDk2;

    iget v8, v6, Lvd;->b:I

    iget v6, v6, Lvd;->c:I

    iget-object v9, v5, LpI1;->b:Ljava/lang/Object;

    check-cast v9, Ljava/util/WeakHashMap;

    invoke-virtual {v9, v7}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_33

    new-instance v10, Landroid/text/style/URLSpan;

    iget-object v11, v7, LDk2;->a:Ljava/lang/String;

    invoke-direct {v10, v11}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v7, v10}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_33
    check-cast v10, Landroid/text/style/URLSpan;

    const/16 v7, 0x21

    invoke-virtual {v0, v10, v8, v6, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_1c

    :cond_34
    invoke-virtual/range {v27 .. v27}, Ljava/lang/String;->length()I

    move-result v1

    invoke-virtual {v3, v1}, Lwd;->a(I)Ljava/util/List;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_1d
    if-ge v3, v2, :cond_39

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvd;

    iget v6, v4, Lvd;->b:I

    iget-object v7, v4, Lvd;->a:Ljava/lang/Object;

    iget v8, v4, Lvd;->c:I

    if-eq v6, v8, :cond_38

    move-object v9, v7

    check-cast v9, LLO0;

    instance-of v10, v9, LKO0;

    if-eqz v10, :cond_36

    check-cast v9, LKO0;

    invoke-virtual {v9}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Lvd;

    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url"

    invoke-static {v7, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v7, LKO0;

    invoke-direct {v4, v7, v6, v8}, Lvd;-><init>(Ljava/lang/Object;II)V

    iget-object v9, v5, LpI1;->c:Ljava/lang/Object;

    check-cast v9, Ljava/util/WeakHashMap;

    invoke-virtual {v9, v4}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_35

    new-instance v10, Landroid/text/style/URLSpan;

    iget-object v7, v7, LKO0;->a:Ljava/lang/String;

    invoke-direct {v10, v7}, Landroid/text/style/URLSpan;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9, v4, v10}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_35
    check-cast v10, Landroid/text/style/URLSpan;

    const/16 v7, 0x21

    invoke-virtual {v0, v10, v6, v8, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    goto :goto_1e

    :cond_36
    iget-object v7, v5, LpI1;->d:Ljava/lang/Object;

    check-cast v7, Ljava/util/WeakHashMap;

    invoke-virtual {v7, v4}, Ljava/util/WeakHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_37

    new-instance v10, LFB;

    invoke-direct {v10, v9}, LFB;-><init>(LLO0;)V

    invoke-virtual {v7, v4, v10}, Ljava/util/WeakHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_37
    check-cast v10, Landroid/text/style/ClickableSpan;

    const/16 v7, 0x21

    invoke-virtual {v0, v10, v6, v8, v7}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    goto :goto_1e

    :cond_38
    const/16 v7, 0x21

    :goto_1e
    add-int/lit8 v3, v3, 0x1

    goto :goto_1d

    :cond_39
    invoke-static {v0}, LC8;->P(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object v0

    check-cast v0, Landroid/text/SpannableString;

    move-object/from16 v1, v42

    goto :goto_1f

    :cond_3a
    move-object/from16 v34, v0

    move-object/from16 v29, v2

    move-object/from16 v17, v4

    move-object/from16 v33, v6

    move-object/from16 v35, v7

    move-object/from16 v37, v8

    move-object/from16 v28, v9

    move-object/from16 v39, v10

    move-object/from16 v38, v11

    move-object v1, v12

    const/4 v0, 0x0

    :goto_1f
    invoke-virtual {v1, v0}, LY2;->v(Ljava/lang/CharSequence;)V

    sget-object v0, LUP1;->L:LXP1;

    move-object/from16 v2, v39

    invoke-virtual {v2, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_3c

    const/4 v3, 0x1

    invoke-virtual {v13, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setContentInvalid(Z)V

    invoke-virtual {v2, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_3b

    const/4 v0, 0x0

    :cond_3b
    check-cast v0, Ljava/lang/CharSequence;

    invoke-virtual {v13, v0}, Landroid/view/accessibility/AccessibilityNodeInfo;->setError(Ljava/lang/CharSequence;)V

    :cond_3c
    move-object/from16 v0, v35

    move-object/from16 v3, v38

    invoke-static {v0, v3}, LQF0;->B(LQP1;Landroid/content/res/Resources;)Ljava/lang/String;

    move-result-object v4

    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1e

    if-lt v5, v6, :cond_3d

    invoke-static {v13, v4}, LU2;->j(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/CharSequence;)V

    goto :goto_20

    :cond_3d
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object v5

    const-string v6, "androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY"

    invoke-virtual {v5, v6, v4}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    :goto_20
    invoke-static {v0}, LQF0;->A(LQP1;)Z

    move-result v4

    invoke-virtual {v1, v4}, LY2;->m(Z)V

    sget-object v4, LUP1;->J:LXP1;

    invoke-virtual {v2, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_3e

    const/4 v4, 0x0

    :cond_3e
    check-cast v4, Lkc2;

    if-eqz v4, :cond_40

    sget-object v5, Lkc2;->a:Lkc2;

    if-ne v4, v5, :cond_3f

    const/4 v5, 0x1

    invoke-virtual {v13, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    goto :goto_21

    :cond_3f
    sget-object v5, Lkc2;->b:Lkc2;

    if-ne v4, v5, :cond_40

    const/4 v12, 0x0

    invoke-virtual {v13, v12}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    :cond_40
    :goto_21
    sget-object v4, LUP1;->I:LXP1;

    invoke-virtual {v2, v4}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_41

    const/4 v4, 0x0

    :cond_41
    check-cast v4, Ljava/lang/Boolean;

    if-eqz v4, :cond_44

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    if-nez v34, :cond_42

    move-object/from16 v5, v34

    const/4 v15, 0x4

    goto :goto_22

    :cond_42
    move-object/from16 v5, v34

    iget v6, v5, LqJ1;->a:I

    const/4 v15, 0x4

    if-ne v6, v15, :cond_43

    invoke-virtual {v13, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setSelected(Z)V

    goto :goto_23

    :cond_43
    :goto_22
    invoke-virtual {v13, v4}, Landroid/view/accessibility/AccessibilityNodeInfo;->setChecked(Z)V

    :goto_23
    move-object/from16 v4, v37

    goto :goto_24

    :cond_44
    move-object/from16 v5, v34

    const/4 v15, 0x4

    goto :goto_23

    :goto_24
    iget-boolean v6, v4, LKP1;->c:Z

    if-eqz v6, :cond_45

    invoke-static {v15, v0}, LQP1;->j(ILQP1;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v6}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-eqz v6, :cond_48

    :cond_45
    sget-object v6, LUP1;->a:LXP1;

    invoke-virtual {v2, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_46

    const/4 v6, 0x0

    :cond_46
    check-cast v6, Ljava/util/List;

    if-eqz v6, :cond_47

    invoke-static {v6}, Ltz;->S0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    goto :goto_25

    :cond_47
    const/4 v6, 0x0

    :goto_25
    invoke-virtual {v1, v6}, LY2;->r(Ljava/lang/CharSequence;)V

    :cond_48
    sget-object v6, LUP1;->z:LXP1;

    invoke-virtual {v2, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_49

    const/4 v6, 0x0

    :cond_49
    check-cast v6, Ljava/lang/String;

    if-eqz v6, :cond_4c

    move-object v7, v0

    :goto_26
    if-eqz v7, :cond_4b

    iget-object v8, v7, LQP1;->d:LKP1;

    sget-object v9, LVP1;->a:LXP1;

    iget-object v10, v8, LKP1;->a:LO31;

    invoke-virtual {v10, v9}, LO31;->c(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_4a

    invoke-virtual {v8, v9}, LKP1;->d(LXP1;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/Boolean;

    invoke-virtual {v7}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v7

    goto :goto_27

    :cond_4a
    invoke-virtual {v7}, LQP1;->l()LQP1;

    move-result-object v7

    goto :goto_26

    :cond_4b
    const/4 v7, 0x0

    :goto_27
    if-eqz v7, :cond_4c

    invoke-virtual {v13, v6}, Landroid/view/accessibility/AccessibilityNodeInfo;->setViewIdResourceName(Ljava/lang/String;)V

    :cond_4c
    sget-object v6, LUP1;->h:LXP1;

    invoke-virtual {v2, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    if-nez v6, :cond_4d

    const/4 v6, 0x0

    :cond_4d
    check-cast v6, LTi2;

    if-eqz v6, :cond_4e

    const/4 v6, 0x1

    invoke-virtual {v1, v6}, LY2;->s(Z)V

    :cond_4e
    move/from16 v6, p1

    const/4 v14, -0x1

    if-eq v6, v14, :cond_50

    iget v7, v0, LQP1;->g:I

    move-object/from16 v8, v33

    invoke-virtual {v8, v7}, Ln31;->d(I)I

    move-result v7

    if-eq v7, v14, :cond_4f

    invoke-virtual {v13, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setDrawingOrder(I)V

    goto :goto_28

    :cond_4f
    const-string v7, "AccessibilityDelegate"

    const-string v8, "Drawing order is not available, was AccessibilityNodeInfo requested for a child node before its parent?"

    invoke-static {v7, v8}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_50
    :goto_28
    sget-object v7, LUP1;->K:LXP1;

    invoke-virtual {v2, v7}, LO31;->c(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v13, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setPassword(Z)V

    sget-object v7, LUP1;->N:LXP1;

    invoke-virtual {v2, v7}, LO31;->c(Ljava/lang/Object;)Z

    move-result v7

    invoke-virtual {v13, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEditable(Z)V

    sget-object v7, LUP1;->O:LXP1;

    invoke-virtual {v2, v7}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    if-nez v7, :cond_51

    const/4 v7, 0x0

    :cond_51
    check-cast v7, Ljava/lang/Integer;

    if-eqz v7, :cond_52

    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v7

    goto :goto_29

    :cond_52
    const/4 v7, -0x1

    :goto_29
    invoke-virtual {v13, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMaxTextLength(I)V

    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v7

    invoke-virtual {v13, v7}, Landroid/view/accessibility/AccessibilityNodeInfo;->setEnabled(Z)V

    sget-object v7, LUP1;->k:LXP1;

    invoke-virtual {v2, v7}, LO31;->c(Ljava/lang/Object;)Z

    move-result v8

    invoke-virtual {v13, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocusable(Z)V

    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocusable()Z

    move-result v8

    if-eqz v8, :cond_54

    invoke-virtual {v4, v7}, LKP1;->d(LXP1;)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/Boolean;

    invoke-virtual {v8}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v8

    invoke-virtual {v13, v8}, Landroid/view/accessibility/AccessibilityNodeInfo;->setFocused(Z)V

    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocused()Z

    move-result v8

    if-eqz v8, :cond_53

    const/4 v15, 0x2

    invoke-virtual {v1, v15}, LY2;->a(I)V

    move-object/from16 v8, v29

    iput v6, v8, LC8;->m:I

    :goto_2a
    const/4 v9, 0x1

    goto :goto_2b

    :cond_53
    move-object/from16 v8, v29

    const/4 v9, 0x1

    invoke-virtual {v1, v9}, LY2;->a(I)V

    goto :goto_2b

    :cond_54
    move-object/from16 v8, v29

    goto :goto_2a

    :goto_2b
    invoke-static {v0}, LQF0;->K(LQP1;)Z

    move-result v10

    xor-int/2addr v10, v9

    invoke-virtual {v13, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->setVisibleToUser(Z)V

    sget-object v10, LUP1;->j:LXP1;

    invoke-static {v4, v10}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, LUP0;

    if-eqz v10, :cond_55

    invoke-virtual {v13, v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLiveRegion(I)V

    :cond_55
    const/4 v12, 0x0

    invoke-virtual {v1, v12}, LY2;->o(Z)V

    sget-object v9, LJP1;->b:LXP1;

    invoke-static {v4, v9}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Lz2;

    if-eqz v9, :cond_5e

    sget-object v10, LUP1;->I:LXP1;

    invoke-static {v4, v10}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v10

    sget-object v11, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v10, v11}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v5, :cond_57

    :cond_56
    const/4 v11, 0x0

    goto :goto_2c

    :cond_57
    iget v11, v5, LqJ1;->a:I

    const/4 v15, 0x4

    if-ne v11, v15, :cond_56

    const/4 v11, 0x1

    :goto_2c
    if-nez v11, :cond_5b

    if-nez v5, :cond_59

    :cond_58
    const/4 v5, 0x0

    goto :goto_2d

    :cond_59
    iget v5, v5, LqJ1;->a:I

    const/4 v11, 0x3

    if-ne v5, v11, :cond_58

    const/4 v5, 0x1

    :goto_2d
    if-eqz v5, :cond_5a

    goto :goto_2e

    :cond_5a
    const/4 v5, 0x0

    goto :goto_2f

    :cond_5b
    :goto_2e
    const/4 v5, 0x1

    :goto_2f
    if-eqz v5, :cond_5d

    if-eqz v5, :cond_5c

    if-nez v10, :cond_5c

    goto :goto_30

    :cond_5c
    const/4 v5, 0x0

    goto :goto_31

    :cond_5d
    :goto_30
    const/4 v5, 0x1

    :goto_31
    invoke-virtual {v1, v5}, LY2;->o(Z)V

    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v5

    if-eqz v5, :cond_5e

    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->isClickable()Z

    move-result v5

    if-eqz v5, :cond_5e

    new-instance v5, LT2;

    const/16 v10, 0x10

    iget-object v9, v9, Lz2;->a:Ljava/lang/String;

    invoke-direct {v5, v10, v9}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v5}, LY2;->b(LT2;)V

    :cond_5e
    const/4 v12, 0x0

    invoke-virtual {v13, v12}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLongClickable(Z)V

    sget-object v5, LJP1;->c:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz2;

    if-eqz v5, :cond_5f

    const/4 v9, 0x1

    invoke-virtual {v13, v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->setLongClickable(Z)V

    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v9

    if-eqz v9, :cond_5f

    new-instance v9, LT2;

    const/16 v10, 0x20

    iget-object v5, v5, Lz2;->a:Ljava/lang/String;

    invoke-direct {v9, v10, v5}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v9}, LY2;->b(LT2;)V

    :cond_5f
    sget-object v5, LJP1;->q:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz2;

    if-eqz v5, :cond_60

    new-instance v9, LT2;

    const/16 v10, 0x4000

    iget-object v5, v5, Lz2;->a:Ljava/lang/String;

    invoke-direct {v9, v10, v5}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v9}, LY2;->b(LT2;)V

    :cond_60
    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v5

    if-eqz v5, :cond_65

    sget-object v5, LJP1;->k:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz2;

    if-eqz v5, :cond_61

    new-instance v9, LT2;

    const/high16 v10, 0x200000

    iget-object v5, v5, Lz2;->a:Ljava/lang/String;

    invoke-direct {v9, v10, v5}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v9}, LY2;->b(LT2;)V

    :cond_61
    sget-object v5, LJP1;->p:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz2;

    if-eqz v5, :cond_62

    new-instance v9, LT2;

    const v10, 0x1020054

    iget-object v5, v5, Lz2;->a:Ljava/lang/String;

    invoke-direct {v9, v10, v5}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v9}, LY2;->b(LT2;)V

    :cond_62
    sget-object v5, LJP1;->r:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz2;

    if-eqz v5, :cond_63

    new-instance v9, LT2;

    const/high16 v10, 0x10000

    iget-object v5, v5, Lz2;->a:Ljava/lang/String;

    invoke-direct {v9, v10, v5}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v9}, LY2;->b(LT2;)V

    :cond_63
    sget-object v5, LJP1;->s:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz2;

    if-eqz v5, :cond_65

    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->isFocused()Z

    move-result v9

    if-eqz v9, :cond_65

    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/platform/AndroidComposeView;->getClipboardManager()Lh8;

    move-result-object v9

    iget-object v9, v9, Lh8;->a:Landroid/content/ClipboardManager;

    invoke-virtual {v9}, Landroid/content/ClipboardManager;->getPrimaryClipDescription()Landroid/content/ClipDescription;

    move-result-object v9

    if-eqz v9, :cond_64

    const-string v10, "text/*"

    invoke-virtual {v9, v10}, Landroid/content/ClipDescription;->hasMimeType(Ljava/lang/String;)Z

    move-result v9

    goto :goto_32

    :cond_64
    const/4 v9, 0x0

    :goto_32
    if-eqz v9, :cond_65

    new-instance v9, LT2;

    const v10, 0x8000

    iget-object v5, v5, Lz2;->a:Ljava/lang/String;

    invoke-direct {v9, v10, v5}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v9}, LY2;->b(LT2;)V

    :cond_65
    invoke-static {v0}, LC8;->t(LQP1;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_67

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_66

    goto :goto_33

    :cond_66
    const/4 v5, 0x0

    goto :goto_34

    :cond_67
    :goto_33
    const/4 v5, 0x1

    :goto_34
    if-nez v5, :cond_72

    invoke-virtual {v8, v0}, LC8;->r(LQP1;)I

    move-result v5

    invoke-virtual {v8, v0}, LC8;->q(LQP1;)I

    move-result v9

    invoke-virtual {v13, v5, v9}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTextSelection(II)V

    sget-object v5, LJP1;->j:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz2;

    new-instance v9, LT2;

    if-eqz v5, :cond_68

    iget-object v5, v5, Lz2;->a:Ljava/lang/String;

    goto :goto_35

    :cond_68
    const/4 v5, 0x0

    :goto_35
    const/high16 v10, 0x20000

    invoke-direct {v9, v10, v5}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v9}, LY2;->b(LT2;)V

    const/16 v5, 0x100

    invoke-virtual {v1, v5}, LY2;->a(I)V

    const/16 v5, 0x200

    invoke-virtual {v1, v5}, LY2;->a(I)V

    const/16 v5, 0xb

    invoke-virtual {v13, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMovementGranularities(I)V

    sget-object v5, LUP1;->a:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/util/List;

    check-cast v5, Ljava/util/Collection;

    if-eqz v5, :cond_6a

    invoke-interface {v5}, Ljava/util/Collection;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_69

    goto :goto_36

    :cond_69
    const/4 v5, 0x0

    goto :goto_37

    :cond_6a
    :goto_36
    const/4 v5, 0x1

    :goto_37
    if-eqz v5, :cond_72

    sget-object v5, LJP1;->a:LXP1;

    invoke-virtual {v2, v5}, LO31;->c(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_72

    sget-object v5, LUP1;->F:LXP1;

    invoke-virtual {v2, v5}, LO31;->c(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_6b

    invoke-static {v4, v7}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    sget-object v9, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5, v9}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6b

    goto :goto_3c

    :cond_6b
    invoke-virtual/range {v28 .. v28}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    :goto_38
    if-eqz v5, :cond_6e

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v9

    if-eqz v9, :cond_6c

    iget-boolean v10, v9, LKP1;->c:Z

    const/4 v11, 0x1

    if-ne v10, v11, :cond_6c

    sget-object v10, LUP1;->F:LXP1;

    iget-object v9, v9, LKP1;->a:LO31;

    invoke-virtual {v9, v10}, LO31;->c(Ljava/lang/Object;)Z

    move-result v9

    if-eqz v9, :cond_6c

    const/4 v9, 0x1

    goto :goto_39

    :cond_6c
    const/4 v9, 0x0

    :goto_39
    if-eqz v9, :cond_6d

    goto :goto_3a

    :cond_6d
    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v5

    goto :goto_38

    :cond_6e
    const/4 v5, 0x0

    :goto_3a
    if-eqz v5, :cond_71

    invoke-virtual {v5}, Landroidx/compose/ui/node/LayoutNode;->y()LKP1;

    move-result-object v5

    if-eqz v5, :cond_70

    iget-object v5, v5, LKP1;->a:LO31;

    invoke-virtual {v5, v7}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_6f

    const/4 v5, 0x0

    :cond_6f
    sget-object v7, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v5, v7}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    goto :goto_3b

    :cond_70
    const/4 v5, 0x0

    :goto_3b
    if-nez v5, :cond_71

    :goto_3c
    const/4 v5, 0x1

    goto :goto_3d

    :cond_71
    const/4 v5, 0x0

    :goto_3d
    if-nez v5, :cond_72

    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->getMovementGranularities()I

    move-result v5

    or-int/lit8 v5, v5, 0x14

    invoke-virtual {v13, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setMovementGranularities(I)V

    :cond_72
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    const-string v7, "androidx.compose.ui.semantics.id"

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v1}, LY2;->h()Ljava/lang/CharSequence;

    move-result-object v7

    if-eqz v7, :cond_74

    invoke-interface {v7}, Ljava/lang/CharSequence;->length()I

    move-result v7

    if-nez v7, :cond_73

    goto :goto_3e

    :cond_73
    const/4 v7, 0x0

    goto :goto_3f

    :cond_74
    :goto_3e
    const/4 v7, 0x1

    :goto_3f
    if-nez v7, :cond_75

    sget-object v7, LJP1;->a:LXP1;

    invoke-virtual {v2, v7}, LO31;->c(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_75

    const-string v7, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_75
    sget-object v7, LUP1;->z:LXP1;

    invoke-virtual {v2, v7}, LO31;->c(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_76

    const-string v7, "androidx.compose.ui.semantics.testTag"

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_76
    sget-object v7, LUP1;->P:LXP1;

    invoke-virtual {v2, v7}, LO31;->c(Ljava/lang/Object;)Z

    move-result v7

    if-eqz v7, :cond_77

    const-string v7, "androidx.compose.ui.semantics.shapeType"

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v7, "androidx.compose.ui.semantics.shapeRect"

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v7, "androidx.compose.ui.semantics.shapeCorners"

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    const-string v7, "androidx.compose.ui.semantics.shapeRegion"

    invoke-virtual {v5, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_77
    invoke-virtual {v13, v5}, Landroid/view/accessibility/AccessibilityNodeInfo;->setAvailableExtraData(Ljava/util/List;)V

    sget-object v5, LUP1;->c:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LIs1;

    if-eqz v4, :cond_7c

    iget-object v5, v4, LIs1;->b:Lbz;

    iget v7, v4, LIs1;->a:F

    sget-object v9, LJP1;->i:LXP1;

    invoke-virtual {v2, v9}, LO31;->c(Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_78

    const-string v10, "android.widget.SeekBar"

    invoke-virtual {v1, v10}, LY2;->n(Ljava/lang/CharSequence;)V

    goto :goto_40

    :cond_78
    const-string v10, "android.widget.ProgressBar"

    invoke-virtual {v1, v10}, LY2;->n(Ljava/lang/CharSequence;)V

    :goto_40
    sget-object v10, LIs1;->d:LIs1;

    if-eq v4, v10, :cond_79

    iget v10, v5, Lbz;->a:F

    iget v11, v5, Lbz;->b:F

    const/4 v12, 0x1

    invoke-static {v12, v10, v11, v7}, Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;->obtain(IFFF)Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;

    move-result-object v10

    invoke-virtual {v13, v10}, Landroid/view/accessibility/AccessibilityNodeInfo;->setRangeInfo(Landroid/view/accessibility/AccessibilityNodeInfo$RangeInfo;)V

    :cond_79
    invoke-virtual {v2, v9}, LO31;->c(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_7c

    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v2

    if-eqz v2, :cond_7c

    invoke-virtual {v5}, Lbz;->a()Ljava/lang/Comparable;

    move-result-object v2

    check-cast v2, Ljava/lang/Number;

    invoke-virtual {v2}, Ljava/lang/Number;->floatValue()F

    move-result v2

    invoke-virtual {v5}, Lbz;->b()Ljava/lang/Comparable;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    invoke-static {v2, v9}, Lfk0;->l(FF)F

    move-result v2

    cmpg-float v2, v7, v2

    if-gez v2, :cond_7a

    sget-object v2, LT2;->k:LT2;

    invoke-virtual {v1, v2}, LY2;->b(LT2;)V

    :cond_7a
    iget v2, v4, LIs1;->a:F

    invoke-virtual {v5}, Lbz;->b()Ljava/lang/Comparable;

    move-result-object v4

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->floatValue()F

    move-result v4

    invoke-virtual {v5}, Lbz;->a()Ljava/lang/Comparable;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    cmpl-float v7, v4, v5

    if-lez v7, :cond_7b

    move v4, v5

    :cond_7b
    cmpl-float v2, v2, v4

    if-lez v2, :cond_7c

    sget-object v2, LT2;->l:LT2;

    invoke-virtual {v1, v2}, LY2;->b(LT2;)V

    :cond_7c
    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v4

    if-eqz v4, :cond_7e

    iget-object v4, v0, LQP1;->d:LKP1;

    sget-object v5, LJP1;->i:LXP1;

    iget-object v4, v4, LKP1;->a:LO31;

    invoke-virtual {v4, v5}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-nez v4, :cond_7d

    const/4 v4, 0x0

    :cond_7d
    check-cast v4, Lz2;

    if-eqz v4, :cond_7e

    new-instance v5, LT2;

    const v7, 0x102003d

    iget-object v4, v4, Lz2;->a:Ljava/lang/String;

    invoke-direct {v5, v7, v4}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v5}, LY2;->b(LT2;)V

    :cond_7e
    invoke-static {v1, v0}, Lqh2;->o0(LY2;LQP1;)V

    invoke-static {v1, v0}, Lqh2;->p0(LY2;LQP1;)V

    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v4

    sget-object v5, LUP1;->u:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LqN1;

    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v5

    sget-object v7, LJP1;->d:LXP1;

    invoke-static {v5, v7}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lz2;

    const/4 v7, 0x0

    if-eqz v4, :cond_8a

    if-eqz v5, :cond_8a

    invoke-virtual {v0}, LQP1;->k()LKP1;

    move-result-object v9

    sget-object v10, LUP1;->f:LXP1;

    iget-object v9, v9, LKP1;->a:LO31;

    invoke-virtual {v9, v10}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-nez v9, :cond_7f

    const/4 v9, 0x0

    :cond_7f
    if-nez v9, :cond_82

    invoke-virtual {v0}, LQP1;->k()LKP1;

    move-result-object v9

    sget-object v10, LUP1;->e:LXP1;

    iget-object v9, v9, LKP1;->a:LO31;

    invoke-virtual {v9, v10}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v9

    if-nez v9, :cond_80

    const/4 v9, 0x0

    :cond_80
    if-eqz v9, :cond_81

    goto :goto_41

    :cond_81
    const/4 v9, 0x0

    goto :goto_42

    :cond_82
    :goto_41
    const/4 v9, 0x1

    :goto_42
    if-nez v9, :cond_83

    const-string v9, "android.widget.HorizontalScrollView"

    invoke-virtual {v1, v9}, LY2;->n(Ljava/lang/CharSequence;)V

    :cond_83
    iget-object v9, v4, LqN1;->b:Lte0;

    invoke-interface {v9}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->floatValue()F

    move-result v9

    cmpl-float v9, v9, v7

    if-lez v9, :cond_84

    const/4 v9, 0x1

    invoke-virtual {v1, v9}, LY2;->u(Z)V

    :cond_84
    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v9

    if-eqz v9, :cond_8a

    invoke-static {v4}, LC8;->z(LqN1;)Z

    move-result v9

    if-eqz v9, :cond_87

    sget-object v9, LT2;->k:LT2;

    invoke-virtual {v1, v9}, LY2;->b(LT2;)V

    move-object/from16 v9, v28

    iget-object v10, v9, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    sget-object v11, LbJ0;->b:LbJ0;

    if-ne v10, v11, :cond_85

    const/4 v10, 0x1

    goto :goto_43

    :cond_85
    const/4 v10, 0x0

    :goto_43
    if-nez v10, :cond_86

    sget-object v10, LT2;->s:LT2;

    goto :goto_44

    :cond_86
    sget-object v10, LT2;->q:LT2;

    :goto_44
    invoke-virtual {v1, v10}, LY2;->b(LT2;)V

    goto :goto_45

    :cond_87
    move-object/from16 v9, v28

    :goto_45
    invoke-static {v4}, LC8;->y(LqN1;)Z

    move-result v4

    if-eqz v4, :cond_8a

    sget-object v4, LT2;->l:LT2;

    invoke-virtual {v1, v4}, LY2;->b(LT2;)V

    iget-object v4, v9, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    sget-object v9, LbJ0;->b:LbJ0;

    if-ne v4, v9, :cond_88

    const/4 v4, 0x1

    goto :goto_46

    :cond_88
    const/4 v4, 0x0

    :goto_46
    if-nez v4, :cond_89

    sget-object v4, LT2;->q:LT2;

    goto :goto_47

    :cond_89
    sget-object v4, LT2;->s:LT2;

    :goto_47
    invoke-virtual {v1, v4}, LY2;->b(LT2;)V

    :cond_8a
    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v4

    sget-object v9, LUP1;->v:LXP1;

    invoke-static {v4, v9}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LqN1;

    if-eqz v4, :cond_92

    if-eqz v5, :cond_92

    invoke-virtual {v0}, LQP1;->k()LKP1;

    move-result-object v5

    sget-object v9, LUP1;->f:LXP1;

    iget-object v5, v5, LKP1;->a:LO31;

    invoke-virtual {v5, v9}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_8b

    const/4 v5, 0x0

    :cond_8b
    if-nez v5, :cond_8e

    invoke-virtual {v0}, LQP1;->k()LKP1;

    move-result-object v5

    sget-object v9, LUP1;->e:LXP1;

    iget-object v5, v5, LKP1;->a:LO31;

    invoke-virtual {v5, v9}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_8c

    const/4 v5, 0x0

    :cond_8c
    if-eqz v5, :cond_8d

    goto :goto_48

    :cond_8d
    const/4 v5, 0x0

    goto :goto_49

    :cond_8e
    :goto_48
    const/4 v5, 0x1

    :goto_49
    if-nez v5, :cond_8f

    const-string v5, "android.widget.ScrollView"

    invoke-virtual {v1, v5}, LY2;->n(Ljava/lang/CharSequence;)V

    :cond_8f
    iget-object v5, v4, LqN1;->b:Lte0;

    invoke-interface {v5}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/Number;

    invoke-virtual {v5}, Ljava/lang/Number;->floatValue()F

    move-result v5

    cmpl-float v5, v5, v7

    if-lez v5, :cond_90

    const/4 v9, 0x1

    invoke-virtual {v1, v9}, LY2;->u(Z)V

    :cond_90
    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v5

    if-eqz v5, :cond_92

    invoke-static {v4}, LC8;->z(LqN1;)Z

    move-result v5

    if-eqz v5, :cond_91

    sget-object v5, LT2;->k:LT2;

    invoke-virtual {v1, v5}, LY2;->b(LT2;)V

    sget-object v5, LT2;->r:LT2;

    invoke-virtual {v1, v5}, LY2;->b(LT2;)V

    :cond_91
    invoke-static {v4}, LC8;->y(LqN1;)Z

    move-result v4

    if-eqz v4, :cond_92

    sget-object v4, LT2;->l:LT2;

    invoke-virtual {v1, v4}, LY2;->b(LT2;)V

    sget-object v4, LT2;->p:LT2;

    invoke-virtual {v1, v4}, LY2;->b(LT2;)V

    :cond_92
    const/16 v4, 0x1d

    if-lt v2, v4, :cond_93

    invoke-static {v1, v0}, LGz0;->v(LY2;LQP1;)V

    :cond_93
    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v4

    sget-object v5, LUP1;->d:LXP1;

    invoke-static {v4, v5}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/CharSequence;

    const/16 v5, 0x1c

    if-lt v2, v5, :cond_94

    invoke-static {v13, v4}, LP2;->r(Landroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/CharSequence;)V

    goto :goto_4a

    :cond_94
    invoke-virtual {v13}, Landroid/view/accessibility/AccessibilityNodeInfo;->getExtras()Landroid/os/Bundle;

    move-result-object v2

    const-string v7, "androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY"

    invoke-virtual {v2, v7, v4}, Landroid/os/Bundle;->putCharSequence(Ljava/lang/String;Ljava/lang/CharSequence;)V

    :goto_4a
    invoke-static {v0}, LQF0;->d(LQP1;)Z

    move-result v2

    if-eqz v2, :cond_a4

    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v2

    sget-object v4, LJP1;->t:LXP1;

    invoke-static {v2, v4}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lz2;

    if-eqz v2, :cond_95

    new-instance v4, LT2;

    const/high16 v7, 0x40000

    iget-object v2, v2, Lz2;->a:Ljava/lang/String;

    invoke-direct {v4, v7, v2}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v4}, LY2;->b(LT2;)V

    :cond_95
    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v2

    sget-object v4, LJP1;->u:LXP1;

    invoke-static {v2, v4}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lz2;

    if-eqz v2, :cond_96

    new-instance v4, LT2;

    const/high16 v7, 0x80000

    iget-object v2, v2, Lz2;->a:Ljava/lang/String;

    invoke-direct {v4, v7, v2}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v4}, LY2;->b(LT2;)V

    :cond_96
    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v2

    sget-object v4, LJP1;->v:LXP1;

    invoke-static {v2, v4}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lz2;

    if-eqz v2, :cond_97

    new-instance v4, LT2;

    const/high16 v7, 0x100000

    iget-object v2, v2, Lz2;->a:Ljava/lang/String;

    invoke-direct {v4, v7, v2}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v4}, LY2;->b(LT2;)V

    :cond_97
    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v2

    sget-object v4, LJP1;->x:LXP1;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v7, LJP1;->x:LXP1;

    iget-object v2, v2, LKP1;->a:LO31;

    invoke-virtual {v2, v7}, LO31;->c(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_a4

    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v2

    invoke-virtual {v2, v4}, LKP1;->d(LXP1;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/util/List;

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v4

    move-object/from16 v7, v20

    iget v9, v7, Lo31;->b:I

    if-ge v4, v9, :cond_a3

    new-instance v4, LWX1;

    const/4 v12, 0x0

    invoke-direct {v4, v12}, LWX1;-><init>(I)V

    invoke-static {}, LSc1;->a()LA31;

    move-result-object v9

    move-object/from16 v10, v19

    iget-object v11, v10, LWX1;->a:[I

    iget v14, v10, LWX1;->c:I

    invoke-static {v14, v6, v11}, LYI;->c(II[I)I

    move-result v11

    if-ltz v11, :cond_98

    const/4 v11, 0x1

    goto :goto_4b

    :cond_98
    move v11, v12

    :goto_4b
    if-eqz v11, :cond_a1

    invoke-virtual {v10, v6}, LWX1;->c(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LA31;

    new-instance v14, Lo31;

    invoke-direct {v14}, Lo31;-><init>()V

    iget-object v15, v7, Lo31;->a:[I

    iget v7, v7, Lo31;->b:I

    :goto_4c
    if-ge v12, v7, :cond_99

    aget v5, v15, v12

    invoke-virtual {v14, v5}, Lo31;->a(I)V

    add-int/lit8 v12, v12, 0x1

    const/16 v5, 0x1c

    goto :goto_4c

    :cond_99
    new-instance v5, Ljava/util/ArrayList;

    invoke-direct {v5}, Ljava/util/ArrayList;-><init>()V

    move-object v7, v2

    check-cast v7, Ljava/util/Collection;

    invoke-interface {v7}, Ljava/util/Collection;->size()I

    move-result v7

    const/4 v12, 0x0

    :goto_4d
    if-ge v12, v7, :cond_a0

    invoke-interface {v2, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LgI;

    invoke-static {v11}, Lbz0;->n(Ljava/lang/Object;)V

    move/from16 v18, v7

    invoke-virtual {v15}, LgI;->a()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v11, v7}, LA31;->d(Ljava/lang/Object;)I

    move-result v7

    if-ltz v7, :cond_9a

    const/4 v7, 0x1

    goto :goto_4e

    :cond_9a
    const/4 v7, 0x0

    :goto_4e
    if-eqz v7, :cond_9f

    invoke-virtual {v15}, LgI;->a()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v11, v7}, LA31;->d(Ljava/lang/Object;)I

    move-result v19

    if-ltz v19, :cond_9e

    iget-object v7, v11, LA31;->c:[I

    aget v7, v7, v19

    move-object/from16 v19, v11

    invoke-virtual {v15}, LgI;->a()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v4, v7, v11}, LWX1;->d(ILjava/lang/Object;)V

    invoke-virtual {v15}, LgI;->a()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v9, v7, v11}, LA31;->g(ILjava/lang/Object;)V

    iget-object v11, v14, Lo31;->a:[I

    move-object/from16 v20, v11

    iget v11, v14, Lo31;->b:I

    const/16 v21, 0x0

    move/from16 v22, v12

    move/from16 v12, v21

    :goto_4f
    if-ge v12, v11, :cond_9c

    move/from16 v21, v11

    aget v11, v20, v12

    if-ne v7, v11, :cond_9b

    goto :goto_50

    :cond_9b
    add-int/lit8 v12, v12, 0x1

    move/from16 v11, v21

    goto :goto_4f

    :cond_9c
    const/4 v12, -0x1

    :goto_50
    if-ltz v12, :cond_9d

    invoke-virtual {v14, v12}, Lo31;->e(I)V

    :cond_9d
    new-instance v11, LT2;

    invoke-virtual {v15}, LgI;->a()Ljava/lang/String;

    move-result-object v12

    invoke-direct {v11, v7, v12}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v11}, LY2;->b(LT2;)V

    goto :goto_51

    :cond_9e
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "There is no key "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, " in the map"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LFB1;->H0(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0

    :cond_9f
    move-object/from16 v19, v11

    move/from16 v22, v12

    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_51
    add-int/lit8 v12, v22, 0x1

    move/from16 v7, v18

    move-object/from16 v11, v19

    goto/16 :goto_4d

    :cond_a0
    invoke-virtual {v5}, Ljava/util/ArrayList;->size()I

    move-result v2

    const/4 v15, 0x0

    :goto_52
    if-ge v15, v2, :cond_a2

    invoke-virtual {v5, v15}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, LgI;

    invoke-virtual {v14, v15}, Lo31;->c(I)I

    move-result v11

    invoke-virtual {v7}, LgI;->a()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v4, v11, v12}, LWX1;->d(ILjava/lang/Object;)V

    invoke-virtual {v7}, LgI;->a()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v9, v11, v12}, LA31;->g(ILjava/lang/Object;)V

    new-instance v12, LT2;

    invoke-virtual {v7}, LgI;->a()Ljava/lang/String;

    move-result-object v7

    invoke-direct {v12, v11, v7}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v12}, LY2;->b(LT2;)V

    add-int/lit8 v15, v15, 0x1

    goto :goto_52

    :cond_a1
    move-object v5, v2

    check-cast v5, Ljava/util/Collection;

    invoke-interface {v5}, Ljava/util/Collection;->size()I

    move-result v5

    const/4 v15, 0x0

    :goto_53
    if-ge v15, v5, :cond_a2

    invoke-interface {v2, v15}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, LgI;

    invoke-virtual {v7, v15}, Lo31;->c(I)I

    move-result v12

    invoke-virtual {v11}, LgI;->a()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v4, v12, v14}, LWX1;->d(ILjava/lang/Object;)V

    invoke-virtual {v11}, LgI;->a()Ljava/lang/String;

    move-result-object v14

    invoke-virtual {v9, v12, v14}, LA31;->g(ILjava/lang/Object;)V

    new-instance v14, LT2;

    invoke-virtual {v11}, LgI;->a()Ljava/lang/String;

    move-result-object v11

    invoke-direct {v14, v12, v11}, LT2;-><init>(ILjava/lang/String;)V

    invoke-virtual {v1, v14}, LY2;->b(LT2;)V

    add-int/lit8 v15, v15, 0x1

    goto :goto_53

    :cond_a2
    iget-object v2, v8, LC8;->s:LWX1;

    invoke-virtual {v2, v6, v4}, LWX1;->d(ILjava/lang/Object;)V

    invoke-virtual {v10, v6, v9}, LWX1;->d(ILjava/lang/Object;)V

    goto :goto_54

    :cond_a3
    new-instance v0, Ljava/lang/IllegalStateException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Can\'t have more than "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, v7, Lo31;->b:I

    const-string v3, " custom actions for one widget"

    invoke-static {v2, v3, v1}, LLz;->g(ILjava/lang/String;Ljava/lang/StringBuilder;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_a4
    :goto_54
    invoke-static {v0, v3}, LQF0;->g(LQP1;Landroid/content/res/Resources;)Z

    move-result v2

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v4, 0x1c

    if-lt v3, v4, :cond_a5

    invoke-static {v13, v2}, LP2;->t(Landroid/view/accessibility/AccessibilityNodeInfo;Z)V

    goto :goto_55

    :cond_a5
    const/4 v9, 0x1

    invoke-virtual {v1, v9, v2}, LY2;->j(IZ)V

    :goto_55
    iget-object v2, v8, LC8;->C:Ln31;

    invoke-virtual {v2, v6}, Ln31;->d(I)I

    move-result v2

    const/4 v14, -0x1

    if-eq v2, v14, :cond_a7

    invoke-virtual/range {v17 .. v17}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v3

    invoke-static {v3, v2}, Laz0;->H(LDb;I)Lyb;

    move-result-object v3

    if-eqz v3, :cond_a6

    invoke-virtual {v13, v3}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalBefore(Landroid/view/View;)V

    move-object/from16 v3, v17

    goto :goto_56

    :cond_a6
    move-object/from16 v3, v17

    invoke-virtual {v13, v3, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalBefore(Landroid/view/View;I)V

    :goto_56
    iget-object v2, v8, LC8;->E:Ljava/lang/String;

    const/4 v4, 0x0

    invoke-virtual {v8, v6, v1, v2, v4}, LC8;->j(ILY2;Ljava/lang/String;Landroid/os/Bundle;)V

    goto :goto_57

    :cond_a7
    move-object/from16 v3, v17

    const/4 v4, 0x0

    :goto_57
    iget-object v2, v8, LC8;->D:Ln31;

    invoke-virtual {v2, v6}, Ln31;->d(I)I

    move-result v2

    const/4 v14, -0x1

    if-eq v2, v14, :cond_a8

    invoke-virtual {v3}, Landroidx/compose/ui/platform/AndroidComposeView;->getAndroidViewsHandler$ui()LDb;

    move-result-object v3

    invoke-static {v3, v2}, Laz0;->H(LDb;I)Lyb;

    move-result-object v2

    if-eqz v2, :cond_a8

    invoke-virtual {v13, v2}, Landroid/view/accessibility/AccessibilityNodeInfo;->setTraversalAfter(Landroid/view/View;)V

    iget-object v2, v8, LC8;->F:Ljava/lang/String;

    invoke-virtual {v8, v6, v1, v2, v4}, LC8;->j(ILY2;Ljava/lang/String;Landroid/os/Bundle;)V

    :cond_a8
    invoke-virtual {v0}, LQP1;->m()LKP1;

    move-result-object v0

    sget-object v2, LVP1;->b:LXP1;

    invoke-static {v0, v2}, Lth0;->z(LKP1;LXP1;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    if-eqz v0, :cond_a9

    invoke-virtual {v1, v0}, LY2;->n(Ljava/lang/CharSequence;)V

    :cond_a9
    :goto_58
    iget-boolean v0, v8, LC8;->p:Z

    if-eqz v0, :cond_ab

    iget v0, v8, LC8;->l:I

    if-ne v6, v0, :cond_aa

    iput-object v1, v8, LC8;->n:LY2;

    :cond_aa
    iget v0, v8, LC8;->m:I

    if-ne v6, v0, :cond_ab

    iput-object v1, v8, LC8;->o:LY2;

    :cond_ab
    return-object v1

    :cond_ac
    move v6, v1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "semanticsNode "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, " has null parent"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsw0;->c(Ljava/lang/String;)Ljava/lang/Void;

    new-instance v0, Lkotlin/KotlinNothingValueException;

    invoke-direct {v0}, Lkotlin/KotlinNothingValueException;-><init>()V

    throw v0

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final n(I)LY2;
    .locals 2

    iget v0, p0, Lx8;->e:I

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, Lx8;->f:LC2;

    check-cast v0, Lu40;

    const/4 v1, 0x2

    if-ne p1, v1, :cond_0

    iget p1, v0, Lu40;->k:I

    goto :goto_0

    :cond_0
    iget p1, v0, Lu40;->l:I

    :goto_0
    const/high16 v0, -0x80000000

    if-ne p1, v0, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p1}, Lx8;->m(I)LY2;

    move-result-object p1

    :goto_1
    return-object p1

    :pswitch_0
    iget-object v0, p0, Lx8;->f:LC2;

    check-cast v0, LC8;

    const/4 v1, 0x1

    if-eq p1, v1, :cond_3

    const/4 v1, 0x2

    if-ne p1, v1, :cond_2

    iget p1, v0, LC8;->l:I

    invoke-virtual {p0, p1}, Lx8;->m(I)LY2;

    move-result-object p1

    goto :goto_2

    :cond_2
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v1, "Unknown focus type: "

    invoke-static {p1, v1}, LMm1;->l(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_3
    iget p1, v0, LC8;->m:I

    const/high16 v0, -0x80000000

    if-ne p1, v0, :cond_4

    const/4 p1, 0x0

    goto :goto_2

    :cond_4
    invoke-virtual {p0, p1}, Lx8;->m(I)LY2;

    move-result-object p1

    :goto_2
    return-object p1

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method

.method public final q(IILandroid/os/Bundle;)Z
    .locals 20

    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move-object/from16 v3, p3

    iget v4, v0, Lx8;->e:I

    packed-switch v4, :pswitch_data_0

    iget-object v4, v0, Lx8;->f:LC2;

    check-cast v4, Lu40;

    iget-object v5, v4, Lu40;->i:Landroid/view/View;

    const/4 v6, -0x1

    if-eq v1, v6, :cond_7

    const/4 v3, 0x1

    if-eq v2, v3, :cond_6

    const/4 v6, 0x2

    if-eq v2, v6, :cond_5

    const/16 v6, 0x40

    const/4 v7, 0x0

    const/high16 v8, 0x10000

    const/high16 v9, -0x80000000

    if-eq v2, v6, :cond_2

    const/16 v6, 0x80

    if-eq v2, v6, :cond_0

    invoke-virtual {v4, v1, v2}, Lu40;->s(II)Z

    move-result v3

    goto :goto_1

    :cond_0
    iget v2, v4, Lu40;->k:I

    if-ne v2, v1, :cond_1

    iput v9, v4, Lu40;->k:I

    invoke-virtual {v5}, Landroid/view/View;->invalidate()V

    invoke-virtual {v4, v1, v8}, Lu40;->x(II)V

    goto :goto_1

    :cond_1
    :goto_0
    move v3, v7

    goto :goto_1

    :cond_2
    iget-object v2, v4, Lu40;->h:Landroid/view/accessibility/AccessibilityManager;

    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v6

    if-eqz v6, :cond_1

    invoke-virtual {v2}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    iget v2, v4, Lu40;->k:I

    if-eq v2, v1, :cond_1

    if-eq v2, v9, :cond_4

    iput v9, v4, Lu40;->k:I

    invoke-virtual {v5}, Landroid/view/View;->invalidate()V

    invoke-virtual {v4, v2, v8}, Lu40;->x(II)V

    :cond_4
    iput v1, v4, Lu40;->k:I

    invoke-virtual {v5}, Landroid/view/View;->invalidate()V

    const v2, 0x8000

    invoke-virtual {v4, v1, v2}, Lu40;->x(II)V

    goto :goto_1

    :cond_5
    invoke-virtual {v4, v1}, Lu40;->j(I)Z

    move-result v3

    goto :goto_1

    :cond_6
    invoke-virtual {v4, v1}, Lu40;->w(I)Z

    move-result v3

    goto :goto_1

    :cond_7
    invoke-virtual {v5, v2, v3}, Landroid/view/View;->performAccessibilityAction(ILandroid/os/Bundle;)Z

    move-result v3

    :goto_1
    return v3

    :pswitch_0
    iget-object v4, v0, Lx8;->f:LC2;

    check-cast v4, LC8;

    iget-object v5, v4, LC8;->g:Landroid/view/accessibility/AccessibilityManager;

    const/4 v6, 0x0

    invoke-static {v6}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v7

    iget-object v8, v4, LC8;->d:Landroidx/compose/ui/platform/AndroidComposeView;

    invoke-virtual {v4}, LC8;->s()Lwx0;

    move-result-object v9

    invoke-virtual {v9, v1}, Lwx0;->b(I)Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LSP1;

    if-eqz v9, :cond_8

    iget-object v12, v9, LSP1;->a:LQP1;

    if-nez v12, :cond_9

    :cond_8
    :goto_2
    const/16 v18, 0x0

    goto/16 :goto_4d

    :cond_9
    iget-object v9, v12, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    iget v11, v12, LQP1;->g:I

    iget-object v13, v12, LQP1;->d:LKP1;

    iget-object v14, v13, LKP1;->a:LO31;

    sget-object v15, LUP1;->n:LXP1;

    invoke-virtual {v14, v15}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v15

    move/from16 v16, v6

    if-nez v15, :cond_a

    const/4 v15, 0x0

    :cond_a
    sget-object v6, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v15, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v15

    if-eqz v15, :cond_c

    sget v15, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v10, 0x22

    if-lt v15, v10, :cond_b

    invoke-static {v5}, LD2;->h(Landroid/view/accessibility/AccessibilityManager;)Z

    move-result v10

    goto :goto_3

    :cond_b
    const/4 v10, 0x1

    :goto_3
    if-nez v10, :cond_c

    goto :goto_2

    :cond_c
    const/16 v10, 0x40

    const/high16 v15, -0x80000000

    if-eq v2, v10, :cond_92

    const/16 v5, 0x80

    if-eq v2, v5, :cond_90

    const/16 v10, 0x200

    const/16 v5, 0x100

    const/4 v15, -0x1

    if-eq v2, v5, :cond_72

    if-eq v2, v10, :cond_72

    const/16 v5, 0x4000

    if-eq v2, v5, :cond_70

    const/high16 v5, 0x20000

    if-eq v2, v5, :cond_6c

    invoke-static {v12}, LQF0;->d(LQP1;)Z

    move-result v5

    if-nez v5, :cond_d

    goto :goto_2

    :cond_d
    const/4 v5, 0x1

    if-eq v2, v5, :cond_69

    const/4 v5, 0x2

    if-eq v2, v5, :cond_67

    sparse-switch v2, :sswitch_data_0

    packed-switch v2, :pswitch_data_1

    packed-switch v2, :pswitch_data_2

    iget-object v3, v4, LC8;->s:LWX1;

    invoke-virtual {v3, v1}, LWX1;->c(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LWX1;

    if-eqz v1, :cond_8

    invoke-virtual {v1, v2}, LWX1;->c(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/CharSequence;

    if-nez v1, :cond_e

    goto :goto_2

    :cond_e
    sget-object v2, LJP1;->x:LXP1;

    invoke-virtual {v14, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_f

    const/4 v6, 0x0

    goto :goto_4

    :cond_f
    move-object v6, v2

    :goto_4
    check-cast v6, Ljava/util/List;

    if-nez v6, :cond_10

    goto/16 :goto_2

    :cond_10
    move-object v2, v6

    check-cast v2, Ljava/util/Collection;

    invoke-interface {v2}, Ljava/util/Collection;->size()I

    move-result v2

    const/4 v3, 0x0

    :goto_5
    if-ge v3, v2, :cond_8

    invoke-interface {v6, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LgI;

    iget-object v5, v4, LgI;->a:Ljava/lang/String;

    invoke-static {v5, v1}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_11

    iget-object v1, v4, LgI;->b:LEI0;

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :cond_11
    add-int/lit8 v3, v3, 0x1

    goto :goto_5

    :pswitch_1
    sget-object v1, LJP1;->B:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_12

    const/4 v6, 0x0

    goto :goto_6

    :cond_12
    move-object v6, v1

    :goto_6
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :pswitch_2
    sget-object v1, LJP1;->z:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_13

    const/4 v6, 0x0

    goto :goto_7

    :cond_13
    move-object v6, v1

    :goto_7
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :pswitch_3
    sget-object v1, LJP1;->A:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_14

    const/4 v6, 0x0

    goto :goto_8

    :cond_14
    move-object v6, v1

    :goto_8
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :pswitch_4
    sget-object v1, LJP1;->y:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_15

    const/4 v6, 0x0

    goto :goto_9

    :cond_15
    move-object v6, v1

    :goto_9
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_0
    sget-object v1, LJP1;->p:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_16

    const/4 v6, 0x0

    goto :goto_a

    :cond_16
    move-object v6, v1

    :goto_a
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_1
    if-eqz v3, :cond_8

    const-string v1, "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_17

    goto/16 :goto_2

    :cond_17
    sget-object v2, LJP1;->i:LXP1;

    invoke-virtual {v14, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_18

    const/4 v6, 0x0

    goto :goto_b

    :cond_18
    move-object v6, v2

    :goto_b
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v2, v6, Lz2;->b:LGe0;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_8

    invoke-virtual {v3, v1}, Landroid/os/Bundle;->getFloat(Ljava/lang/String;)F

    move-result v1

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_2
    invoke-virtual {v12}, LQP1;->l()LQP1;

    move-result-object v1

    if-eqz v1, :cond_1a

    iget-object v2, v1, LQP1;->d:LKP1;

    sget-object v3, LJP1;->d:LXP1;

    iget-object v2, v2, LKP1;->a:LO31;

    invoke-virtual {v2, v3}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_19

    const/4 v2, 0x0

    :cond_19
    check-cast v2, Lz2;

    goto :goto_c

    :cond_1a
    const/4 v2, 0x0

    :goto_c
    if-eqz v1, :cond_1d

    if-eqz v2, :cond_1b

    goto :goto_d

    :cond_1b
    invoke-virtual {v1}, LQP1;->l()LQP1;

    move-result-object v1

    if-eqz v1, :cond_1a

    iget-object v2, v1, LQP1;->d:LKP1;

    sget-object v3, LJP1;->d:LXP1;

    iget-object v2, v2, LKP1;->a:LO31;

    invoke-virtual {v2, v3}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_1c

    const/4 v2, 0x0

    :cond_1c
    check-cast v2, Lz2;

    goto :goto_c

    :cond_1d
    :goto_d
    if-nez v1, :cond_1e

    invoke-virtual {v12}, LQP1;->g()LiE1;

    move-result-object v1

    new-instance v2, Landroid/graphics/Rect;

    iget v3, v1, LiE1;->a:F

    float-to-double v3, v3

    invoke-static {v3, v4}, Ljava/lang/Math;->floor(D)D

    move-result-wide v3

    double-to-float v3, v3

    float-to-int v3, v3

    iget v4, v1, LiE1;->b:F

    float-to-double v4, v4

    invoke-static {v4, v5}, Ljava/lang/Math;->floor(D)D

    move-result-wide v4

    double-to-float v4, v4

    float-to-int v4, v4

    iget v5, v1, LiE1;->c:F

    float-to-double v5, v5

    invoke-static {v5, v6}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v5

    double-to-float v5, v5

    invoke-static {v5}, Lfk0;->l0(F)I

    move-result v5

    iget v1, v1, LiE1;->d:F

    float-to-double v6, v1

    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v6

    double-to-float v1, v6

    invoke-static {v1}, Lfk0;->l0(F)I

    move-result v1

    invoke-direct {v2, v3, v4, v5, v1}, Landroid/graphics/Rect;-><init>(IIII)V

    invoke-virtual {v8, v2}, Landroid/view/View;->requestRectangleOnScreen(Landroid/graphics/Rect;)Z

    move-result v10

    goto/16 :goto_4e

    :cond_1e
    iget-object v3, v1, LQP1;->d:LKP1;

    iget-object v3, v3, LKP1;->a:LO31;

    iget-object v1, v1, LQP1;->c:Landroidx/compose/ui/node/LayoutNode;

    iget-object v4, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v4, v4, LqN;->d:Ljava/lang/Object;

    check-cast v4, LCw0;

    invoke-static {v4}, Lth0;->i(LYI0;)LiE1;

    move-result-object v4

    iget-object v1, v1, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->d:Ljava/lang/Object;

    check-cast v1, LCw0;

    invoke-virtual {v1}, Lk91;->T()LYI0;

    move-result-object v1

    const-wide/16 v5, 0x0

    if-eqz v1, :cond_1f

    check-cast v1, Lk91;

    invoke-virtual {v1, v5, v6}, Lk91;->W(J)J

    move-result-wide v7

    goto :goto_e

    :cond_1f
    move-wide v7, v5

    :goto_e
    invoke-virtual {v4, v7, v8}, LiE1;->i(J)LiE1;

    move-result-object v1

    invoke-virtual {v12}, LQP1;->d()Lk91;

    move-result-object v4

    if-eqz v4, :cond_21

    invoke-virtual {v4}, Lk91;->k()Z

    move-result v7

    if-eqz v7, :cond_20

    goto :goto_f

    :cond_20
    const/4 v4, 0x0

    :goto_f
    if-eqz v4, :cond_21

    invoke-virtual {v4, v5, v6}, Lk91;->W(J)J

    move-result-wide v7

    goto :goto_10

    :cond_21
    move-wide v7, v5

    :goto_10
    invoke-virtual {v12}, LQP1;->d()Lk91;

    move-result-object v4

    if-eqz v4, :cond_22

    iget-wide v5, v4, Leo1;->c:J

    :cond_22
    invoke-static {v5, v6}, LH02;->c0(J)J

    move-result-wide v4

    invoke-static {v7, v8, v4, v5}, LUv2;->g(JJ)LiE1;

    move-result-object v4

    sget-object v5, LUP1;->u:LXP1;

    invoke-virtual {v3, v5}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    if-nez v5, :cond_23

    const/4 v5, 0x0

    :cond_23
    check-cast v5, LqN1;

    sget-object v6, LUP1;->v:LXP1;

    invoke-virtual {v3, v6}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    if-nez v3, :cond_24

    const/4 v6, 0x0

    goto :goto_11

    :cond_24
    move-object v6, v3

    :goto_11
    check-cast v6, LqN1;

    iget v3, v4, LiE1;->a:F

    iget v7, v1, LiE1;->a:F

    sub-float/2addr v3, v7

    iget v7, v4, LiE1;->c:F

    iget v8, v1, LiE1;->c:F

    sub-float/2addr v7, v8

    invoke-static {v3}, Ljava/lang/Math;->signum(F)F

    move-result v8

    invoke-static {v7}, Ljava/lang/Math;->signum(F)F

    move-result v10

    cmpg-float v8, v8, v10

    if-nez v8, :cond_26

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v8

    invoke-static {v7}, Ljava/lang/Math;->abs(F)F

    move-result v10

    cmpg-float v8, v8, v10

    if-gez v8, :cond_25

    goto :goto_12

    :cond_25
    move v3, v7

    goto :goto_12

    :cond_26
    move/from16 v3, v16

    :goto_12
    if-eqz v5, :cond_27

    iget-boolean v5, v5, LqN1;->c:Z

    const/4 v7, 0x1

    if-ne v5, v7, :cond_27

    neg-float v3, v3

    :cond_27
    iget-object v5, v9, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    sget-object v7, LbJ0;->b:LbJ0;

    if-ne v5, v7, :cond_28

    const/4 v5, 0x1

    goto :goto_13

    :cond_28
    const/4 v5, 0x0

    :goto_13
    if-eqz v5, :cond_29

    neg-float v3, v3

    :cond_29
    iget v5, v4, LiE1;->b:F

    iget v7, v1, LiE1;->b:F

    sub-float/2addr v5, v7

    iget v4, v4, LiE1;->d:F

    iget v1, v1, LiE1;->d:F

    sub-float/2addr v4, v1

    invoke-static {v5}, Ljava/lang/Math;->signum(F)F

    move-result v1

    invoke-static {v4}, Ljava/lang/Math;->signum(F)F

    move-result v7

    cmpg-float v1, v1, v7

    if-nez v1, :cond_2a

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v1

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v7

    cmpg-float v1, v1, v7

    if-gez v1, :cond_2b

    move v4, v5

    goto :goto_14

    :cond_2a
    move/from16 v4, v16

    :cond_2b
    :goto_14
    if-eqz v6, :cond_2c

    iget-boolean v1, v6, LqN1;->c:Z

    const/4 v5, 0x1

    if-ne v1, v5, :cond_2c

    neg-float v4, v4

    :cond_2c
    if-eqz v2, :cond_8

    iget-object v1, v2, Lz2;->b:LGe0;

    check-cast v1, Lkotlin/jvm/functions/Function2;

    if-eqz v1, :cond_8

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v2

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    invoke-interface {v1, v2, v3}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    const/4 v5, 0x1

    if-ne v1, v5, :cond_8

    :goto_15
    const/4 v10, 0x1

    goto/16 :goto_4e

    :sswitch_3
    if-eqz v3, :cond_2d

    const-string v1, "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_16

    :cond_2d
    const/4 v1, 0x0

    :goto_16
    sget-object v2, LJP1;->k:LXP1;

    invoke-virtual {v14, v2}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    if-nez v2, :cond_2e

    const/4 v6, 0x0

    goto :goto_17

    :cond_2e
    move-object v6, v2

    :goto_17
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v2, v6, Lz2;->b:LGe0;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_8

    new-instance v3, Lwd;

    if-nez v1, :cond_2f

    const-string v1, ""

    :cond_2f
    invoke-direct {v3, v1}, Lwd;-><init>(Ljava/lang/String;)V

    invoke-interface {v2, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_4
    sget-object v1, LJP1;->v:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_30

    const/4 v6, 0x0

    goto :goto_18

    :cond_30
    move-object v6, v1

    :goto_18
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_5
    sget-object v1, LJP1;->u:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_31

    const/4 v6, 0x0

    goto :goto_19

    :cond_31
    move-object v6, v1

    :goto_19
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_6
    sget-object v1, LJP1;->t:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_32

    const/4 v6, 0x0

    goto :goto_1a

    :cond_32
    move-object v6, v1

    :goto_1a
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_7
    sget-object v1, LJP1;->r:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_33

    const/4 v6, 0x0

    goto :goto_1b

    :cond_33
    move-object v6, v1

    :goto_1b
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_8
    sget-object v1, LJP1;->s:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_34

    const/4 v6, 0x0

    goto :goto_1c

    :cond_34
    move-object v6, v1

    :goto_1c
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v1, v6, Lz2;->b:LGe0;

    check-cast v1, Lte0;

    if-eqz v1, :cond_8

    invoke-interface {v1}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :pswitch_5
    :sswitch_9
    const/16 v1, 0x1000

    if-ne v2, v1, :cond_35

    const/4 v1, 0x1

    goto :goto_1d

    :cond_35
    const/4 v1, 0x0

    :goto_1d
    const/16 v3, 0x2000

    if-ne v2, v3, :cond_36

    const/4 v3, 0x1

    goto :goto_1e

    :cond_36
    const/4 v3, 0x0

    :goto_1e
    const v4, 0x1020039

    if-ne v2, v4, :cond_37

    const/4 v4, 0x1

    goto :goto_1f

    :cond_37
    const/4 v4, 0x0

    :goto_1f
    const v5, 0x102003b

    if-ne v2, v5, :cond_38

    const/4 v5, 0x1

    goto :goto_20

    :cond_38
    const/4 v5, 0x0

    :goto_20
    const v6, 0x1020038

    if-ne v2, v6, :cond_39

    const/4 v6, 0x1

    goto :goto_21

    :cond_39
    const/4 v6, 0x0

    :goto_21
    const v8, 0x102003a

    if-ne v2, v8, :cond_3a

    const/4 v2, 0x1

    goto :goto_22

    :cond_3a
    const/4 v2, 0x0

    :goto_22
    if-nez v4, :cond_3c

    if-nez v5, :cond_3c

    if-nez v1, :cond_3c

    if-eqz v3, :cond_3b

    goto :goto_23

    :cond_3b
    const/4 v8, 0x0

    goto :goto_24

    :cond_3c
    :goto_23
    const/4 v8, 0x1

    :goto_24
    if-nez v6, :cond_3e

    if-nez v2, :cond_3e

    if-nez v1, :cond_3e

    if-eqz v3, :cond_3d

    goto :goto_25

    :cond_3d
    const/4 v2, 0x0

    goto :goto_26

    :cond_3e
    :goto_25
    const/4 v2, 0x1

    :goto_26
    if-nez v1, :cond_3f

    if-eqz v3, :cond_46

    :cond_3f
    sget-object v1, LUP1;->c:LXP1;

    invoke-virtual {v14, v1}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    if-nez v1, :cond_40

    const/4 v1, 0x0

    :cond_40
    check-cast v1, LIs1;

    sget-object v10, LJP1;->i:LXP1;

    invoke-virtual {v14, v10}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    if-nez v10, :cond_41

    const/4 v10, 0x0

    :cond_41
    check-cast v10, Lz2;

    if-eqz v1, :cond_46

    iget-object v11, v1, LIs1;->b:Lbz;

    if-eqz v10, :cond_46

    iget v2, v11, Lbz;->b:F

    iget v4, v11, Lbz;->a:F

    cmpg-float v5, v2, v4

    if-gez v5, :cond_42

    move v5, v4

    goto :goto_27

    :cond_42
    move v5, v2

    :goto_27
    cmpl-float v6, v4, v2

    if-lez v6, :cond_43

    goto :goto_28

    :cond_43
    move v2, v4

    :goto_28
    iget v4, v1, LIs1;->c:I

    if-lez v4, :cond_44

    sub-float/2addr v5, v2

    const/16 v19, 0x1

    add-int/lit8 v4, v4, 0x1

    int-to-float v2, v4

    :goto_29
    div-float/2addr v5, v2

    goto :goto_2a

    :cond_44
    sub-float/2addr v5, v2

    const/16 v2, 0x14

    int-to-float v2, v2

    goto :goto_29

    :goto_2a
    if-eqz v3, :cond_45

    neg-float v5, v5

    :cond_45
    iget-object v2, v10, Lz2;->b:LGe0;

    check-cast v2, Lkotlin/jvm/functions/Function1;

    if-eqz v2, :cond_8

    iget v1, v1, LIs1;->a:F

    add-float/2addr v1, v5

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v1

    invoke-interface {v2, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :cond_46
    iget-object v1, v9, Landroidx/compose/ui/node/LayoutNode;->G:LqN;

    iget-object v1, v1, LqN;->d:Ljava/lang/Object;

    check-cast v1, LCw0;

    invoke-static {v1}, Lth0;->i(LYI0;)LiE1;

    move-result-object v1

    invoke-virtual {v1}, LiE1;->c()J

    move-result-wide v10

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    sget-object v12, LJP1;->C:LXP1;

    invoke-virtual {v14, v12}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    if-nez v12, :cond_47

    const/4 v12, 0x0

    :cond_47
    check-cast v12, Lz2;

    if-eqz v12, :cond_48

    iget-object v12, v12, Lz2;->b:LGe0;

    check-cast v12, Lkotlin/jvm/functions/Function1;

    if-eqz v12, :cond_48

    invoke-interface {v12, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Ljava/lang/Boolean;

    invoke-virtual {v12}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v12

    if-eqz v12, :cond_48

    const/4 v12, 0x0

    invoke-virtual {v1, v12}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Float;

    goto :goto_2b

    :cond_48
    const/4 v1, 0x0

    :goto_2b
    sget-object v12, LJP1;->d:LXP1;

    invoke-virtual {v14, v12}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v12

    if-nez v12, :cond_49

    const/4 v12, 0x0

    :cond_49
    check-cast v12, Lz2;

    if-nez v12, :cond_4a

    goto/16 :goto_2

    :cond_4a
    iget-object v12, v12, Lz2;->b:LGe0;

    sget-object v13, LUP1;->u:LXP1;

    invoke-virtual {v14, v13}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    if-nez v13, :cond_4b

    const/4 v13, 0x0

    :cond_4b
    check-cast v13, LqN1;

    if-eqz v13, :cond_58

    if-eqz v8, :cond_58

    if-eqz v1, :cond_4c

    invoke-virtual {v1}, Ljava/lang/Float;->floatValue()F

    move-result v8

    move-object/from16 p1, v1

    goto :goto_2c

    :cond_4c
    const/16 v8, 0x20

    move-object/from16 p1, v1

    shr-long v0, v10, v8

    long-to-int v0, v0

    invoke-static {v0}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v8

    :goto_2c
    if-nez v4, :cond_4d

    if-eqz v3, :cond_4e

    :cond_4d
    neg-float v8, v8

    :cond_4e
    iget-boolean v0, v13, LqN1;->c:Z

    if-eqz v0, :cond_4f

    neg-float v8, v8

    :cond_4f
    iget-object v0, v9, Landroidx/compose/ui/node/LayoutNode;->A:LbJ0;

    sget-object v1, LbJ0;->b:LbJ0;

    if-ne v0, v1, :cond_50

    const/16 v19, 0x1

    goto :goto_2d

    :cond_50
    const/16 v19, 0x0

    :goto_2d
    if-eqz v19, :cond_52

    if-nez v4, :cond_51

    if-eqz v5, :cond_52

    :cond_51
    neg-float v8, v8

    :cond_52
    invoke-static {v13, v8}, LC8;->x(LqN1;F)Z

    move-result v0

    if-eqz v0, :cond_59

    sget-object v0, LJP1;->z:LXP1;

    invoke-virtual {v14, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_54

    sget-object v1, LJP1;->B:LXP1;

    invoke-virtual {v14, v1}, LO31;->c(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_53

    goto :goto_2e

    :cond_53
    check-cast v12, Lkotlin/jvm/functions/Function2;

    if-eqz v12, :cond_8

    invoke-static {v8}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {v12, v0, v7}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :cond_54
    :goto_2e
    cmpl-float v1, v8, v16

    if-lez v1, :cond_56

    sget-object v0, LJP1;->B:LXP1;

    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_55

    const/4 v6, 0x0

    goto :goto_2f

    :cond_55
    move-object v6, v0

    :goto_2f
    check-cast v6, Lz2;

    goto :goto_31

    :cond_56
    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_57

    const/4 v6, 0x0

    goto :goto_30

    :cond_57
    move-object v6, v0

    :goto_30
    check-cast v6, Lz2;

    :goto_31
    if-eqz v6, :cond_8

    iget-object v0, v6, Lz2;->b:LGe0;

    check-cast v0, Lte0;

    if-eqz v0, :cond_8

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :cond_58
    move-object/from16 p1, v1

    :cond_59
    sget-object v0, LUP1;->v:LXP1;

    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_5a

    const/4 v0, 0x0

    :cond_5a
    check-cast v0, LqN1;

    if-eqz v0, :cond_8

    if-eqz v2, :cond_8

    if-eqz p1, :cond_5b

    invoke-virtual/range {p1 .. p1}, Ljava/lang/Float;->floatValue()F

    move-result v1

    goto :goto_32

    :cond_5b
    const-wide v1, 0xffffffffL

    and-long/2addr v1, v10

    long-to-int v1, v1

    invoke-static {v1}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v1

    :goto_32
    if-nez v6, :cond_5c

    if-eqz v3, :cond_5d

    :cond_5c
    neg-float v1, v1

    :cond_5d
    iget-boolean v2, v0, LqN1;->c:Z

    if-eqz v2, :cond_5e

    neg-float v1, v1

    :cond_5e
    invoke-static {v0, v1}, LC8;->x(LqN1;F)Z

    move-result v0

    if-eqz v0, :cond_8

    sget-object v0, LJP1;->y:LXP1;

    invoke-virtual {v14, v0}, LO31;->c(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_60

    sget-object v2, LJP1;->A:LXP1;

    invoke-virtual {v14, v2}, LO31;->c(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_5f

    goto :goto_33

    :cond_5f
    check-cast v12, Lkotlin/jvm/functions/Function2;

    if-eqz v12, :cond_8

    invoke-static {v1}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v0

    invoke-interface {v12, v7, v0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :cond_60
    :goto_33
    cmpl-float v1, v1, v16

    if-lez v1, :cond_62

    sget-object v0, LJP1;->A:LXP1;

    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_61

    const/4 v6, 0x0

    goto :goto_34

    :cond_61
    move-object v6, v0

    :goto_34
    check-cast v6, Lz2;

    goto :goto_36

    :cond_62
    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_63

    const/4 v6, 0x0

    goto :goto_35

    :cond_63
    move-object v6, v0

    :goto_35
    check-cast v6, Lz2;

    :goto_36
    if-eqz v6, :cond_8

    iget-object v0, v6, Lz2;->b:LGe0;

    check-cast v0, Lte0;

    if-eqz v0, :cond_8

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_a
    sget-object v0, LJP1;->c:LXP1;

    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_64

    const/4 v6, 0x0

    goto :goto_37

    :cond_64
    move-object v6, v0

    :goto_37
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v0, v6, Lz2;->b:LGe0;

    check-cast v0, Lte0;

    if-eqz v0, :cond_8

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :sswitch_b
    sget-object v0, LJP1;->b:LXP1;

    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_65

    const/4 v0, 0x0

    :cond_65
    check-cast v0, Lz2;

    if-eqz v0, :cond_66

    iget-object v0, v0, Lz2;->b:LGe0;

    check-cast v0, Lte0;

    if-eqz v0, :cond_66

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    move-object/from16 v17, v0

    :goto_38
    const/16 v0, 0xc

    const/4 v2, 0x0

    const/4 v5, 0x1

    goto :goto_39

    :cond_66
    const/16 v17, 0x0

    goto :goto_38

    :goto_39
    invoke-static {v4, v1, v5, v2, v0}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    if-eqz v17, :cond_8

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :cond_67
    sget-object v0, LUP1;->k:LXP1;

    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_68

    const/4 v0, 0x0

    :cond_68
    invoke-static {v0, v6}, Lbz0;->k(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_8

    invoke-virtual {v8}, Landroidx/compose/ui/platform/AndroidComposeView;->getFocusOwner()LTa0;

    move-result-object v0

    check-cast v0, LVa0;

    const/16 v1, 0x8

    const/4 v5, 0x1

    const/4 v12, 0x0

    invoke-virtual {v0, v1, v12, v5}, LVa0;->b(IZZ)Z

    goto/16 :goto_15

    :cond_69
    invoke-virtual {v8}, Landroid/view/View;->isInTouchMode()Z

    move-result v0

    if-eqz v0, :cond_6a

    invoke-virtual {v8}, Landroid/view/View;->requestFocusFromTouch()Z

    :cond_6a
    sget-object v0, LJP1;->w:LXP1;

    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_6b

    const/4 v6, 0x0

    goto :goto_3a

    :cond_6b
    move-object v6, v0

    :goto_3a
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v0, v6, Lz2;->b:LGe0;

    check-cast v0, Lte0;

    if-eqz v0, :cond_8

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :cond_6c
    if-eqz v3, :cond_6d

    const-string v0, "ACTION_ARGUMENT_SELECTION_START_INT"

    invoke-virtual {v3, v0, v15}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    goto :goto_3b

    :cond_6d
    move v0, v15

    :goto_3b
    if-eqz v3, :cond_6e

    const-string v1, "ACTION_ARGUMENT_SELECTION_END_INT"

    invoke-virtual {v3, v1, v15}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v15

    :cond_6e
    const/4 v1, 0x0

    invoke-virtual {v4, v12, v0, v15, v1}, LC8;->K(LQP1;IIZ)Z

    move-result v0

    if-eqz v0, :cond_6f

    invoke-virtual {v4, v11}, LC8;->A(I)I

    move-result v2

    const/16 v3, 0xc

    const/4 v5, 0x0

    invoke-static {v4, v2, v1, v5, v3}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    :cond_6f
    move v10, v0

    goto/16 :goto_4e

    :cond_70
    sget-object v0, LJP1;->q:LXP1;

    invoke-virtual {v14, v0}, LO31;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_71

    const/4 v6, 0x0

    goto :goto_3c

    :cond_71
    move-object v6, v0

    :goto_3c
    check-cast v6, Lz2;

    if-eqz v6, :cond_8

    iget-object v0, v6, Lz2;->b:LGe0;

    check-cast v0, Lte0;

    if-eqz v0, :cond_8

    invoke-interface {v0}, Lte0;->invoke()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v10

    goto/16 :goto_4e

    :cond_72
    if-eqz v3, :cond_8

    const-string v0, "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"

    invoke-virtual {v3, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v0

    const-string v1, "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"

    invoke-virtual {v3, v1}, Landroid/os/BaseBundle;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    if-ne v2, v5, :cond_73

    const/4 v2, 0x1

    goto :goto_3d

    :cond_73
    const/4 v2, 0x0

    :goto_3d
    iget-object v3, v4, LC8;->v:Ljava/lang/Integer;

    if-nez v3, :cond_74

    goto :goto_3e

    :cond_74
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    if-eq v11, v3, :cond_75

    :goto_3e
    iput v15, v4, LC8;->u:I

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    iput-object v3, v4, LC8;->v:Ljava/lang/Integer;

    :cond_75
    invoke-static {v12}, LC8;->t(LQP1;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_8

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v6

    if-nez v6, :cond_76

    goto/16 :goto_2

    :cond_76
    invoke-static {v12}, LC8;->t(LQP1;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_78

    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v7

    if-nez v7, :cond_77

    goto :goto_3f

    :cond_77
    const/4 v7, 0x1

    if-eq v0, v7, :cond_83

    const/4 v7, 0x2

    if-eq v0, v7, :cond_81

    const/4 v7, 0x4

    if-eq v0, v7, :cond_7b

    const/16 v8, 0x8

    if-eq v0, v8, :cond_79

    const/16 v8, 0x10

    if-eq v0, v8, :cond_7b

    :cond_78
    :goto_3f
    const/4 v6, 0x0

    goto/16 :goto_41

    :cond_79
    sget-object v7, LN2;->c:LN2;

    if-nez v7, :cond_7a

    new-instance v7, LN2;

    invoke-direct {v7}, LJ2;-><init>()V

    sput-object v7, LN2;->c:LN2;

    :cond_7a
    sget-object v7, LN2;->c:LN2;

    const-string v8, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator"

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v6, v7, LJ2;->a:Ljava/lang/Object;

    :goto_40
    move-object v6, v7

    goto/16 :goto_41

    :cond_7b
    sget-object v8, LJP1;->a:LXP1;

    invoke-virtual {v14, v8}, LO31;->c(Ljava/lang/Object;)Z

    move-result v8

    if-nez v8, :cond_7c

    goto :goto_3f

    :cond_7c
    invoke-static {v13}, Laz0;->q(LKP1;)Le92;

    move-result-object v8

    if-nez v8, :cond_7d

    goto :goto_3f

    :cond_7d
    if-ne v0, v7, :cond_7f

    sget-object v7, LL2;->d:LL2;

    if-nez v7, :cond_7e

    new-instance v7, LL2;

    invoke-direct {v7}, LJ2;-><init>()V

    sput-object v7, LL2;->d:LL2;

    :cond_7e
    sget-object v7, LL2;->d:LL2;

    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator"

    invoke-static {v7, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v6, v7, LJ2;->a:Ljava/lang/Object;

    iput-object v8, v7, LL2;->c:Le92;

    goto :goto_40

    :cond_7f
    sget-object v7, LM2;->e:LM2;

    if-nez v7, :cond_80

    new-instance v7, LM2;

    invoke-direct {v7}, LJ2;-><init>()V

    new-instance v9, Landroid/graphics/Rect;

    invoke-direct {v9}, Landroid/graphics/Rect;-><init>()V

    sput-object v7, LM2;->e:LM2;

    :cond_80
    sget-object v7, LM2;->e:LM2;

    const-string v9, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator"

    invoke-static {v7, v9}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object v6, v7, LJ2;->a:Ljava/lang/Object;

    iput-object v8, v7, LM2;->c:Le92;

    iput-object v12, v7, LM2;->d:LQP1;

    goto :goto_40

    :cond_81
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v7

    iget-object v7, v7, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    sget-object v8, LK2;->f:LK2;

    if-nez v8, :cond_82

    new-instance v8, LK2;

    const/4 v9, 0x1

    invoke-direct {v8, v9}, LK2;-><init>(I)V

    invoke-static {v7}, Ljava/text/BreakIterator;->getWordInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    move-result-object v7

    iput-object v7, v8, LK2;->d:Ljava/text/BreakIterator;

    sput-object v8, LK2;->f:LK2;

    :cond_82
    sget-object v7, LK2;->f:LK2;

    const-string v8, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator"

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v6}, LK2;->m(Ljava/lang/String;)V

    goto :goto_40

    :cond_83
    invoke-virtual {v8}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v7

    invoke-virtual {v7}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v7

    iget-object v7, v7, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    sget-object v8, LK2;->e:LK2;

    if-nez v8, :cond_84

    new-instance v8, LK2;

    const/4 v9, 0x0

    invoke-direct {v8, v9}, LK2;-><init>(I)V

    invoke-static {v7}, Ljava/text/BreakIterator;->getCharacterInstance(Ljava/util/Locale;)Ljava/text/BreakIterator;

    move-result-object v7

    iput-object v7, v8, LK2;->d:Ljava/text/BreakIterator;

    sput-object v8, LK2;->e:LK2;

    :cond_84
    sget-object v7, LK2;->e:LK2;

    const-string v8, "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator"

    invoke-static {v7, v8}, Lbz0;->o(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v7, v6}, LK2;->m(Ljava/lang/String;)V

    goto/16 :goto_40

    :goto_41
    if-nez v6, :cond_85

    goto/16 :goto_2

    :cond_85
    invoke-virtual {v4, v12}, LC8;->q(LQP1;)I

    move-result v7

    if-ne v7, v15, :cond_87

    if-eqz v2, :cond_86

    const/4 v3, 0x0

    goto :goto_42

    :cond_86
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    :goto_42
    move v7, v3

    :cond_87
    if-eqz v2, :cond_88

    invoke-virtual {v6, v7}, LJ2;->e(I)[I

    move-result-object v3

    goto :goto_43

    :cond_88
    invoke-virtual {v6, v7}, LJ2;->k(I)[I

    move-result-object v3

    :goto_43
    if-nez v3, :cond_89

    goto/16 :goto_2

    :cond_89
    const/16 v18, 0x0

    aget v6, v3, v18

    const/16 v19, 0x1

    aget v16, v3, v19

    if-eqz v1, :cond_8d

    sget-object v1, LUP1;->a:LXP1;

    invoke-virtual {v14, v1}, LO31;->c(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8d

    sget-object v1, LUP1;->F:LXP1;

    invoke-virtual {v14, v1}, LO31;->c(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_8d

    invoke-virtual {v4, v12}, LC8;->r(LQP1;)I

    move-result v1

    if-ne v1, v15, :cond_8b

    if-eqz v2, :cond_8a

    move v1, v6

    goto :goto_44

    :cond_8a
    move/from16 v1, v16

    :cond_8b
    :goto_44
    if-eqz v2, :cond_8c

    move/from16 v3, v16

    goto :goto_46

    :cond_8c
    move v3, v6

    goto :goto_46

    :cond_8d
    if-eqz v2, :cond_8e

    move/from16 v1, v16

    goto :goto_45

    :cond_8e
    move v1, v6

    :goto_45
    move v3, v1

    :goto_46
    if-eqz v2, :cond_8f

    move v13, v5

    goto :goto_47

    :cond_8f
    move v13, v10

    :goto_47
    new-instance v11, Ly8;

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v17

    move v14, v0

    move v15, v6

    invoke-direct/range {v11 .. v18}, Ly8;-><init>(LQP1;IIIIJ)V

    iput-object v11, v4, LC8;->z:Ly8;

    const/4 v7, 0x1

    invoke-virtual {v4, v12, v1, v3, v7}, LC8;->K(LQP1;IIZ)Z

    :goto_48
    move v10, v7

    goto :goto_4e

    :cond_90
    const/4 v7, 0x1

    const/16 v18, 0x0

    iget v0, v4, LC8;->l:I

    if-ne v0, v1, :cond_91

    move v5, v7

    goto :goto_49

    :cond_91
    move/from16 v5, v18

    :goto_49
    if-eqz v5, :cond_97

    iput v15, v4, LC8;->l:I

    const/4 v2, 0x0

    iput-object v2, v4, LC8;->n:LY2;

    invoke-virtual {v8}, Landroid/view/View;->invalidate()V

    const/high16 v0, 0x10000

    const/16 v3, 0xc

    invoke-static {v4, v1, v0, v2, v3}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    goto :goto_48

    :cond_92
    const/4 v7, 0x1

    const/16 v18, 0x0

    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityManager;->isEnabled()Z

    move-result v0

    if-eqz v0, :cond_93

    invoke-virtual {v5}, Landroid/view/accessibility/AccessibilityManager;->isTouchExplorationEnabled()Z

    move-result v0

    if-eqz v0, :cond_93

    move v5, v7

    goto :goto_4a

    :cond_93
    move/from16 v5, v18

    :goto_4a
    if-nez v5, :cond_94

    goto :goto_4d

    :cond_94
    iget v0, v4, LC8;->l:I

    if-ne v0, v1, :cond_95

    move v5, v7

    goto :goto_4b

    :cond_95
    move/from16 v5, v18

    :goto_4b
    if-nez v5, :cond_97

    if-eq v0, v15, :cond_96

    const/high16 v2, 0x10000

    const/16 v3, 0xc

    const/4 v5, 0x0

    invoke-static {v4, v0, v2, v5, v3}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    goto :goto_4c

    :cond_96
    const/16 v3, 0xc

    const/4 v5, 0x0

    :goto_4c
    iput v1, v4, LC8;->l:I

    invoke-virtual {v8}, Landroid/view/View;->invalidate()V

    const v0, 0x8000

    invoke-static {v4, v1, v0, v5, v3}, LC8;->E(LC8;IILjava/lang/Integer;I)V

    goto :goto_48

    :cond_97
    :goto_4d
    move/from16 v10, v18

    :goto_4e
    return v10

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        0x10 -> :sswitch_b
        0x20 -> :sswitch_a
        0x1000 -> :sswitch_9
        0x2000 -> :sswitch_9
        0x8000 -> :sswitch_8
        0x10000 -> :sswitch_7
        0x40000 -> :sswitch_6
        0x80000 -> :sswitch_5
        0x100000 -> :sswitch_4
        0x200000 -> :sswitch_3
        0x1020036 -> :sswitch_2
        0x102003d -> :sswitch_1
        0x1020054 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x1020038
        :pswitch_5
        :pswitch_5
        :pswitch_5
        :pswitch_5
    .end packed-switch

    :pswitch_data_2
    .packed-switch 0x1020046
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
    .end packed-switch
.end method
