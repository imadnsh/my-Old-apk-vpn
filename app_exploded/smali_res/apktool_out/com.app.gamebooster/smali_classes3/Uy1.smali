.class public abstract LUy1;
.super LYJ0;
.source "SourceFile"


# instance fields
.field public final A:LU62;

.field public B:Z

.field public C:I

.field public D:Z

.field public E:I

.field public F:Lty1;

.field public G:Luy1;

.field public H:I

.field public I:I

.field public J:I

.field public K:I

.field public L:F

.field public M:F

.field public N:F

.field public O:I

.field public P:Z

.field public Q:Z

.field public R:Z

.field public S:Z

.field public T:F

.field public U:I

.field public V:I

.field public W:Ljava/lang/String;

.field public X:Ljava/lang/String;

.field public Y:Z

.field public Z:Ljava/util/HashMap;

.field public final z:LLC1;


# direct methods
.method public constructor <init>(LLC1;)V
    .locals 6

    invoke-direct {p0}, LYJ0;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LUy1;->B:Z

    iput-boolean v0, p0, LUy1;->D:Z

    const/4 v1, 0x0

    iput-object v1, p0, LUy1;->F:Lty1;

    iput-object v1, p0, LUy1;->G:Luy1;

    const/4 v2, -0x1

    iput v2, p0, LUy1;->H:I

    iput v0, p0, LUy1;->I:I

    const/4 v3, 0x1

    iput v3, p0, LUy1;->J:I

    iput v0, p0, LUy1;->K:I

    const/4 v4, 0x0

    iput v4, p0, LUy1;->L:F

    iput v4, p0, LUy1;->M:F

    iput v4, p0, LUy1;->N:F

    const/high16 v5, 0x55000000

    iput v5, p0, LUy1;->O:I

    iput-boolean v0, p0, LUy1;->P:Z

    iput-boolean v0, p0, LUy1;->Q:Z

    iput-boolean v3, p0, LUy1;->R:Z

    iput-boolean v0, p0, LUy1;->S:Z

    iput v4, p0, LUy1;->T:F

    iput v2, p0, LUy1;->U:I

    iput v2, p0, LUy1;->V:I

    iput-object v1, p0, LUy1;->W:Ljava/lang/String;

    iput-object v1, p0, LUy1;->X:Ljava/lang/String;

    iput-boolean v0, p0, LUy1;->Y:Z

    new-instance v0, LU62;

    invoke-direct {v0}, LU62;-><init>()V

    iput-object v0, p0, LUy1;->A:LU62;

    iput-object p1, p0, LUy1;->z:LLC1;

    return-void
.end method

.method public static I(LUy1;Landroid/text/SpannableStringBuilder;Ljava/util/ArrayList;LU62;ZLjava/util/Map;I)V
    .locals 28

    move-object/from16 v0, p0

    move-object/from16 v2, p1

    move-object/from16 v8, p3

    move/from16 v9, p6

    if-eqz v8, :cond_6

    iget-object v1, v0, LUy1;->A:LU62;

    const-string v3, "child"

    invoke-static {v1, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v3, LU62;

    invoke-direct {v3}, LU62;-><init>()V

    iget-boolean v4, v8, LU62;->a:Z

    iput-boolean v4, v3, LU62;->a:Z

    iget v4, v1, LU62;->b:F

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_0

    iget v4, v1, LU62;->b:F

    goto :goto_0

    :cond_0
    iget v4, v8, LU62;->b:F

    :goto_0
    iput v4, v3, LU62;->b:F

    iget v4, v1, LU62;->c:F

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_1

    iget v4, v1, LU62;->c:F

    goto :goto_1

    :cond_1
    iget v4, v8, LU62;->c:F

    :goto_1
    iput v4, v3, LU62;->c:F

    iget v4, v1, LU62;->d:F

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_2

    iget v4, v1, LU62;->d:F

    goto :goto_2

    :cond_2
    iget v4, v8, LU62;->d:F

    :goto_2
    iput v4, v3, LU62;->d:F

    iget v4, v1, LU62;->g:F

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_3

    iget v4, v1, LU62;->g:F

    goto :goto_3

    :cond_3
    iget v4, v8, LU62;->g:F

    :goto_3
    invoke-virtual {v3, v4}, LU62;->e(F)V

    iget v4, v1, LU62;->e:F

    invoke-static {v4}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_4

    iget v4, v1, LU62;->e:F

    goto :goto_4

    :cond_4
    iget v4, v8, LU62;->e:F

    :goto_4
    iput v4, v3, LU62;->e:F

    iget-object v1, v1, LU62;->f:LJ92;

    sget-object v4, LJ92;->f:LJ92;

    if-eq v1, v4, :cond_5

    goto :goto_5

    :cond_5
    iget-object v1, v8, LU62;->f:LJ92;

    :goto_5
    iput-object v1, v3, LU62;->f:LJ92;

    :goto_6
    move-object v4, v3

    goto :goto_7

    :cond_6
    iget-object v3, v0, LUy1;->A:LU62;

    goto :goto_6

    :goto_7
    invoke-virtual {v0}, LfC1;->m()I

    move-result v10

    const/4 v12, 0x0

    :goto_8
    if-ge v12, v10, :cond_f

    invoke-virtual {v0, v12}, LfC1;->l(I)LfC1;

    move-result-object v13

    instance-of v1, v13, LzB1;

    if-eqz v1, :cond_8

    move-object v1, v13

    check-cast v1, LzB1;

    iget-object v1, v1, LzB1;->y:Ljava/lang/String;

    if-eqz v1, :cond_7

    iget-object v3, v4, LU62;->f:LJ92;

    sget-object v5, LJ92;->a:Lf91;

    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1, v3}, Lf91;->e(Ljava/lang/String;LJ92;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_7
    move-object/from16 v3, p2

    :goto_9
    move-object/from16 v26, v4

    move/from16 v25, v12

    :goto_a
    const/4 v1, 0x0

    goto/16 :goto_d

    :cond_8
    instance-of v1, v13, LUy1;

    if-eqz v1, :cond_9

    move-object v1, v13

    check-cast v1, LUy1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v7

    move-object/from16 v3, p2

    move/from16 v5, p4

    move-object/from16 v6, p5

    invoke-static/range {v1 .. v7}, LUy1;->I(LUy1;Landroid/text/SpannableStringBuilder;Ljava/util/ArrayList;LU62;ZLjava/util/Map;I)V

    goto :goto_9

    :cond_9
    move-object/from16 v3, p2

    instance-of v1, v13, LvC1;

    const-string v5, "0"

    if-eqz v1, :cond_a

    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    new-instance v1, LfS1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v5

    add-int/lit8 v5, v5, -0x1

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v6

    move-object v7, v13

    check-cast v7, LvC1;

    check-cast v7, Lke0;

    iget-object v14, v7, LfC1;->d:LS92;

    invoke-static {v14}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v14}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v16

    iget v14, v7, Lke0;->D:F

    float-to-double v14, v14

    invoke-static {v14, v15}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v14

    double-to-int v14, v14

    iget v15, v7, Lke0;->F:F

    move/from16 v25, v12

    float-to-double v11, v15

    invoke-static {v11, v12}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v11

    double-to-int v11, v11

    new-instance v15, Lle0;

    invoke-static/range {v16 .. v16}, Lbz0;->n(Ljava/lang/Object;)V

    iget v12, v7, Lke0;->G:I

    move-object/from16 v26, v4

    iget-object v4, v7, Lke0;->B:Landroid/net/Uri;

    move-object/from16 v20, v4

    iget-object v4, v7, Lke0;->C:Lcom/facebook/react/bridge/ReadableMap;

    move-object/from16 v21, v4

    iget-object v4, v7, Lke0;->z:Lz0;

    move-object/from16 v22, v4

    iget-object v4, v7, Lke0;->A:Ljava/lang/Object;

    iget-object v7, v7, Lke0;->E:Ljava/lang/String;

    move-object/from16 v23, v4

    move-object/from16 v24, v7

    move/from16 v17, v11

    move/from16 v19, v12

    move/from16 v18, v14

    invoke-direct/range {v15 .. v24}, Lle0;-><init>(Landroid/content/res/Resources;IIILandroid/net/Uri;Lcom/facebook/react/bridge/ReadableMap;Lz0;Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1, v5, v6, v15}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_a
    move-object/from16 v26, v4

    move/from16 v25, v12

    if-eqz p4, :cond_e

    iget v1, v13, LfC1;->a:I

    iget-object v4, v13, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    iget-wide v6, v4, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v6, v7}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleGetWidthJNI(J)J

    move-result-wide v6

    invoke-static {v6, v7}, Lcom/facebook/yoga/YogaNodeJNIBase;->k(J)Lcom/facebook/yoga/YogaValue;

    move-result-object v6

    iget-wide v11, v4, Lcom/facebook/yoga/YogaNodeJNIBase;->f:J

    invoke-static {v11, v12}, Lcom/facebook/yoga/YogaNative;->jni_YGNodeStyleGetHeightJNI(J)J

    move-result-wide v11

    invoke-static {v11, v12}, Lcom/facebook/yoga/YogaNodeJNIBase;->k(J)Lcom/facebook/yoga/YogaValue;

    move-result-object v7

    iget v11, v6, Lcom/facebook/yoga/YogaValue;->b:I

    const/4 v12, 0x2

    if-ne v11, v12, :cond_c

    iget v11, v7, Lcom/facebook/yoga/YogaValue;->b:I

    if-eq v11, v12, :cond_b

    goto :goto_b

    :cond_b
    iget v4, v6, Lcom/facebook/yoga/YogaValue;->a:F

    iget v6, v7, Lcom/facebook/yoga/YogaValue;->a:F

    goto :goto_c

    :cond_c
    :goto_b
    const/high16 v6, 0x7fc00000    # Float.NaN

    invoke-virtual {v13, v6, v6}, LfC1;->j(FF)V

    invoke-virtual {v4}, Lcom/facebook/yoga/YogaNodeJNIBase;->d()F

    move-result v6

    invoke-virtual {v4}, Lcom/facebook/yoga/YogaNodeJNIBase;->b()F

    move-result v4

    move/from16 v27, v6

    move v6, v4

    move/from16 v4, v27

    :goto_c
    invoke-virtual {v2, v5}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    new-instance v5, LfS1;

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v7

    add-int/lit8 v7, v7, -0x1

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v11

    new-instance v12, LI82;

    float-to-int v4, v4

    float-to-int v6, v6

    invoke-direct {v12, v1, v4, v6}, LI82;-><init>(III)V

    invoke-direct {v5, v7, v11, v12}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-static/range {p5 .. p5}, LR81;->m(Ljava/lang/Object;)V

    move-object/from16 v4, p5

    check-cast v4, Ljava/util/Map;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-interface {v4, v1, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto/16 :goto_a

    :goto_d
    iput-boolean v1, v13, LfC1;->f:Z

    invoke-virtual {v13}, LfC1;->r()Z

    move-result v4

    if-eqz v4, :cond_d

    iget-object v4, v13, LfC1;->u:Lcom/facebook/yoga/YogaNodeJNIBase;

    if-eqz v4, :cond_d

    invoke-virtual {v4}, Lcom/facebook/yoga/YogaNodeJNIBase;->h()V

    :cond_d
    add-int/lit8 v12, v25, 0x1

    move-object/from16 v4, v26

    goto/16 :goto_8

    :cond_e
    new-instance v0, Lcom/facebook/react/uimanager/IllegalViewOperationException;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unexpected view type nested under a <Text> or <TextInput> node: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/react/uimanager/IllegalViewOperationException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_f
    move-object/from16 v3, p2

    move-object/from16 v26, v4

    invoke-virtual {v2}, Landroid/text/SpannableStringBuilder;->length()I

    move-result v1

    if-lt v1, v9, :cond_20

    iget-boolean v2, v0, LUy1;->B:Z

    if-eqz v2, :cond_10

    new-instance v2, LfS1;

    new-instance v4, Lyz1;

    iget v5, v0, LUy1;->C:I

    invoke-direct {v4, v5}, Landroid/text/style/ForegroundColorSpan;-><init>(I)V

    invoke-direct {v2, v9, v1, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_10
    iget-boolean v2, v0, LUy1;->D:Z

    if-eqz v2, :cond_11

    new-instance v2, LfS1;

    new-instance v4, LTy1;

    iget v5, v0, LUy1;->E:I

    invoke-direct {v4, v5}, Landroid/text/style/BackgroundColorSpan;-><init>(I)V

    invoke-direct {v2, v9, v1, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_11
    iget-object v2, v0, LUy1;->G:Luy1;

    if-eqz v2, :cond_12

    sget-object v4, Luy1;->a:Luy1;

    if-ne v2, v4, :cond_13

    goto :goto_e

    :cond_12
    iget-object v2, v0, LUy1;->F:Lty1;

    sget-object v4, Lty1;->d:Lty1;

    if-ne v2, v4, :cond_13

    :goto_e
    new-instance v2, LfS1;

    new-instance v4, LZy1;

    iget v5, v0, LfC1;->a:I

    invoke-direct {v4, v5}, LZy1;-><init>(I)V

    invoke-direct {v2, v9, v1, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_13
    invoke-virtual/range {v26 .. v26}, LU62;->b()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_15

    if-eqz v8, :cond_14

    invoke-virtual {v8}, LU62;->b()F

    move-result v4

    cmpl-float v4, v4, v2

    if-eqz v4, :cond_15

    :cond_14
    new-instance v4, LfS1;

    new-instance v5, LtI;

    invoke-direct {v5, v2}, LtI;-><init>(F)V

    invoke-direct {v4, v9, v1, v5}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_15
    invoke-virtual/range {v26 .. v26}, LU62;->a()I

    move-result v2

    if-eqz v8, :cond_16

    invoke-virtual {v8}, LU62;->a()I

    move-result v4

    if-eq v4, v2, :cond_17

    :cond_16
    new-instance v4, LfS1;

    new-instance v5, Lqy1;

    invoke-direct {v5, v2}, Landroid/text/style/AbsoluteSizeSpan;-><init>(I)V

    invoke-direct {v4, v9, v1, v5}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_17
    iget v2, v0, LUy1;->U:I

    const/4 v4, -0x1

    if-ne v2, v4, :cond_18

    iget v2, v0, LUy1;->V:I

    if-ne v2, v4, :cond_18

    iget-object v2, v0, LUy1;->W:Ljava/lang/String;

    if-eqz v2, :cond_19

    :cond_18
    new-instance v2, LfS1;

    new-instance v10, LxI;

    iget v11, v0, LUy1;->U:I

    iget v12, v0, LUy1;->V:I

    iget-object v13, v0, LUy1;->X:Ljava/lang/String;

    iget-object v14, v0, LUy1;->W:Ljava/lang/String;

    iget-object v4, v0, LfC1;->d:LS92;

    invoke-static {v4}, LR81;->m(Ljava/lang/Object;)V

    invoke-virtual {v4}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v15

    invoke-direct/range {v10 .. v15}, LxI;-><init>(IILjava/lang/String;Ljava/lang/String;Landroid/content/res/AssetManager;)V

    invoke-direct {v2, v9, v1, v10}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_19
    iget-boolean v2, v0, LUy1;->P:Z

    if-eqz v2, :cond_1a

    new-instance v2, LfS1;

    new-instance v4, LMC1;

    invoke-direct {v4}, Landroid/text/style/UnderlineSpan;-><init>()V

    invoke-direct {v2, v9, v1, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1a
    iget-boolean v2, v0, LUy1;->Q:Z

    if-eqz v2, :cond_1b

    new-instance v2, LfS1;

    new-instance v4, LhC1;

    invoke-direct {v4}, Landroid/text/style/StrikethroughSpan;-><init>()V

    invoke-direct {v2, v9, v1, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1b
    iget v2, v0, LUy1;->L:F

    const/4 v4, 0x0

    cmpl-float v2, v2, v4

    if-nez v2, :cond_1c

    iget v2, v0, LUy1;->M:F

    cmpl-float v2, v2, v4

    if-nez v2, :cond_1c

    iget v2, v0, LUy1;->N:F

    cmpl-float v2, v2, v4

    if-eqz v2, :cond_1d

    :cond_1c
    iget v2, v0, LUy1;->O:I

    invoke-static {v2}, Landroid/graphics/Color;->alpha(I)I

    move-result v2

    if-eqz v2, :cond_1d

    new-instance v2, LfS1;

    new-instance v4, LxS1;

    iget v5, v0, LUy1;->L:F

    iget v6, v0, LUy1;->M:F

    iget v7, v0, LUy1;->N:F

    iget v10, v0, LUy1;->O:I

    invoke-direct {v4, v5, v6, v7, v10}, LxS1;-><init>(FFFI)V

    invoke-direct {v2, v9, v1, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1d
    invoke-virtual/range {v26 .. v26}, LU62;->c()F

    move-result v2

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_1f

    if-eqz v8, :cond_1e

    invoke-virtual {v8}, LU62;->c()F

    move-result v4

    cmpl-float v4, v4, v2

    if-eqz v4, :cond_1f

    :cond_1e
    new-instance v4, LfS1;

    new-instance v5, LuI;

    invoke-direct {v5, v2}, LuI;-><init>(F)V

    invoke-direct {v4, v9, v1, v5}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1f
    new-instance v2, LfS1;

    new-instance v4, LsC1;

    iget v0, v0, LfC1;->a:I

    invoke-direct {v4, v0}, LsC1;-><init>(I)V

    invoke-direct {v2, v9, v1, v4}, LfS1;-><init>(IILgC1;)V

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_20
    return-void
.end method


# virtual methods
.method public final J(LUy1;Ljava/lang/String;ZLO61;)Landroid/text/SpannableStringBuilder;
    .locals 11

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p3, :cond_1

    if-eqz p4, :cond_0

    goto :goto_0

    :cond_0
    move v2, v0

    goto :goto_1

    :cond_1
    :goto_0
    move v2, v1

    :goto_1
    const-string v3, "nativeViewHierarchyOptimizer is required when inline views are supported"

    invoke-static {v2, v3}, LR81;->l(ZLjava/lang/String;)V

    new-instance v5, Landroid/text/SpannableStringBuilder;

    invoke-direct {v5}, Landroid/text/SpannableStringBuilder;-><init>()V

    new-instance v6, Ljava/util/ArrayList;

    invoke-direct {v6}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    if-eqz p3, :cond_2

    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    move-object v9, v3

    goto :goto_2

    :cond_2
    move-object v9, v2

    :goto_2
    if-eqz p2, :cond_3

    iget-object v3, p1, LUy1;->A:LU62;

    iget-object v3, v3, LU62;->f:LJ92;

    sget-object v4, LJ92;->a:Lf91;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2, v3}, Lf91;->e(Ljava/lang/String;LJ92;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v5, p2}, Landroid/text/SpannableStringBuilder;->append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder;

    :cond_3
    const/4 v7, 0x0

    const/4 v10, 0x0

    move-object v4, p1

    move v8, p3

    invoke-static/range {v4 .. v10}, LUy1;->I(LUy1;Landroid/text/SpannableStringBuilder;Ljava/util/ArrayList;LU62;ZLjava/util/Map;I)V

    iput-boolean v0, v4, LUy1;->Y:Z

    iput-object v9, v4, LUy1;->Z:Ljava/util/HashMap;

    const/high16 p1, 0x7fc00000    # Float.NaN

    :goto_3
    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-ge v0, p2, :cond_9

    invoke-virtual {v6}, Ljava/util/ArrayList;->size()I

    move-result p2

    sub-int/2addr p2, v0

    sub-int/2addr p2, v1

    invoke-virtual {v6, p2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LfS1;

    iget-object p3, p2, LfS1;->c:LgC1;

    instance-of v3, p3, LH82;

    if-nez v3, :cond_4

    instance-of v7, p3, LI82;

    if-eqz v7, :cond_8

    :cond_4
    if-eqz v3, :cond_5

    check-cast p3, LH82;

    check-cast p3, Lle0;

    iget p3, p3, Lle0;->j:I

    iput-boolean v1, v4, LUy1;->Y:Z

    goto :goto_4

    :cond_5
    check-cast p3, LI82;

    iget v3, p3, LI82;->c:I

    invoke-static {v9}, LR81;->m(Ljava/lang/Object;)V

    iget p3, p3, LI82;->a:I

    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p3

    invoke-interface {v9, p3}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LeC1;

    invoke-static {p3}, LR81;->m(Ljava/lang/Object;)V

    invoke-static {p4}, LR81;->m(Ljava/lang/Object;)V

    move-object v7, p3

    check-cast v7, LfC1;

    iget-boolean v8, v7, LfC1;->j:Z

    if-eqz v8, :cond_6

    invoke-virtual {p4, p3, v2}, LO61;->h(LeC1;LiC1;)V

    :cond_6
    iput-object v4, v7, LfC1;->i:LUy1;

    move p3, v3

    :goto_4
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v3

    if-nez v3, :cond_7

    int-to-float v3, p3

    cmpl-float v3, v3, p1

    if-lez v3, :cond_8

    :cond_7
    int-to-float p1, p3

    :cond_8
    invoke-virtual {p2, v5, v0}, LfS1;->a(Landroid/text/SpannableStringBuilder;I)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_9
    iget-object p2, v4, LUy1;->A:LU62;

    iput p1, p2, LU62;->e:F

    iget-object p1, p0, LUy1;->z:LLC1;

    if-eqz p1, :cond_a

    invoke-interface {p1, v5}, LLC1;->onPostProcessSpannable(Landroid/text/Spannable;)V

    :cond_a
    return-object v5
.end method

.method public setAccessibilityRole(Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "accessibilityRole"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Lty1;->a(Ljava/lang/String;)Lty1;

    move-result-object p1

    iput-object p1, p0, LUy1;->F:Lty1;

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setAdjustFontSizeToFit(Z)V
    .locals 1
    .annotation runtime LwB1;
        name = "adjustsFontSizeToFit"
    .end annotation

    iget-boolean v0, p0, LUy1;->S:Z

    if-eq p1, v0, :cond_0

    iput-boolean p1, p0, LUy1;->S:Z

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setAllowFontScaling(Z)V
    .locals 2
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "allowFontScaling"
    .end annotation

    iget-object v0, p0, LUy1;->A:LU62;

    iget-boolean v1, v0, LU62;->a:Z

    if-eq p1, v1, :cond_0

    iput-boolean p1, v0, LU62;->a:Z

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setBackgroundColor(Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "backgroundColor"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_1

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LUy1;->D:Z

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LUy1;->E:I

    :cond_0
    invoke-virtual {p0}, LfC1;->t()V

    :cond_1
    return-void
.end method

.method public setColor(Ljava/lang/Integer;)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        name = "color"
    .end annotation

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    iput-boolean v0, p0, LUy1;->B:Z

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    iput p1, p0, LUy1;->C:I

    :cond_0
    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setFontFamily(Ljava/lang/String;)V
    .locals 0
    .annotation runtime LwB1;
        name = "fontFamily"
    .end annotation

    iput-object p1, p0, LUy1;->W:Ljava/lang/String;

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setFontSize(F)V
    .locals 1
    .annotation runtime LwB1;
        defaultFloat = NaNf
        name = "fontSize"
    .end annotation

    iget-object v0, p0, LUy1;->A:LU62;

    iput p1, v0, LU62;->b:F

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setFontStyle(Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "fontStyle"
    .end annotation

    invoke-static {p1}, LFB1;->p0(Ljava/lang/String;)I

    move-result p1

    iget v0, p0, LUy1;->U:I

    if-eq p1, v0, :cond_0

    iput p1, p0, LUy1;->U:I

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setFontVariant(Lcom/facebook/react/bridge/ReadableArray;)V
    .locals 1
    .annotation runtime LwB1;
        name = "fontVariant"
    .end annotation

    invoke-static {p1}, LFB1;->q0(Lcom/facebook/react/bridge/ReadableArray;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LUy1;->X:Ljava/lang/String;

    invoke-static {p1, v0}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    iput-object p1, p0, LUy1;->X:Ljava/lang/String;

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setFontWeight(Ljava/lang/String;)V
    .locals 1
    .annotation runtime LwB1;
        name = "fontWeight"
    .end annotation

    invoke-static {p1}, LFB1;->r0(Ljava/lang/String;)I

    move-result p1

    iget v0, p0, LUy1;->V:I

    if-eq p1, v0, :cond_0

    iput p1, p0, LUy1;->V:I

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setIncludeFontPadding(Z)V
    .locals 0
    .annotation runtime LwB1;
        defaultBoolean = true
        name = "includeFontPadding"
    .end annotation

    iput-boolean p1, p0, LUy1;->R:Z

    return-void
.end method

.method public setLetterSpacing(F)V
    .locals 1
    .annotation runtime LwB1;
        defaultFloat = 0.0f
        name = "letterSpacing"
    .end annotation

    iget-object v0, p0, LUy1;->A:LU62;

    iput p1, v0, LU62;->d:F

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setLineHeight(F)V
    .locals 1
    .annotation runtime LwB1;
        defaultFloat = NaNf
        name = "lineHeight"
    .end annotation

    iget-object v0, p0, LUy1;->A:LU62;

    iput p1, v0, LU62;->c:F

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setMaxFontSizeMultiplier(F)V
    .locals 2
    .annotation runtime LwB1;
        defaultFloat = NaNf
        name = "maxFontSizeMultiplier"
    .end annotation

    iget-object v0, p0, LUy1;->A:LU62;

    iget v1, v0, LU62;->g:F

    cmpl-float v1, p1, v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1}, LU62;->e(F)V

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setMinimumFontScale(F)V
    .locals 1
    .annotation runtime LwB1;
        name = "minimumFontScale"
    .end annotation

    iget v0, p0, LUy1;->T:F

    cmpl-float v0, p1, v0

    if-eqz v0, :cond_0

    iput p1, p0, LUy1;->T:F

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setNumberOfLines(I)V
    .locals 0
    .annotation runtime LwB1;
        defaultInt = -0x1
        name = "numberOfLines"
    .end annotation

    if-nez p1, :cond_0

    const/4 p1, -0x1

    :cond_0
    iput p1, p0, LUy1;->H:I

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setRole(Ljava/lang/String;)V
    .locals 5
    .annotation runtime LwB1;
        name = "role"
    .end annotation

    invoke-virtual {p0}, LfC1;->e()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-static {}, Luy1;->values()[Luy1;

    move-result-object v0

    array-length v1, v0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    invoke-virtual {v3}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_1

    :cond_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_1
    iput-object v3, p0, LUy1;->G:Luy1;

    invoke-virtual {p0}, LfC1;->t()V

    :cond_2
    return-void
.end method

.method public setTextAlign(Ljava/lang/String;)V
    .locals 4
    .annotation runtime LwB1;
        name = "textAlign"
    .end annotation

    const-string v0, "justify"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x3

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    iput v2, p0, LUy1;->K:I

    iput v1, p0, LUy1;->I:I

    goto :goto_1

    :cond_0
    const/4 v0, 0x0

    iput v0, p0, LUy1;->K:I

    if-eqz p1, :cond_5

    const-string v3, "auto"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_1

    goto :goto_0

    :cond_1
    const-string v3, "left"

    invoke-virtual {v3, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_2

    iput v1, p0, LUy1;->I:I

    goto :goto_1

    :cond_2
    const-string v1, "right"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    const/4 p1, 0x5

    iput p1, p0, LUy1;->I:I

    goto :goto_1

    :cond_3
    const-string v1, "center"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    iput v2, p0, LUy1;->I:I

    goto :goto_1

    :cond_4
    const-string v1, "Invalid textAlign: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    iput v0, p0, LUy1;->I:I

    goto :goto_1

    :cond_5
    :goto_0
    iput v0, p0, LUy1;->I:I

    :goto_1
    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setTextBreakStrategy(Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "textBreakStrategy"
    .end annotation

    const/4 v0, 0x1

    if-eqz p1, :cond_3

    const-string v1, "highQuality"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "simple"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/4 p1, 0x0

    iput p1, p0, LUy1;->J:I

    goto :goto_1

    :cond_1
    const-string v1, "balanced"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 p1, 0x2

    iput p1, p0, LUy1;->J:I

    goto :goto_1

    :cond_2
    const-string v1, "Invalid textBreakStrategy: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    iput v0, p0, LUy1;->J:I

    goto :goto_1

    :cond_3
    :goto_0
    iput v0, p0, LUy1;->J:I

    :goto_1
    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setTextDecorationLine(Ljava/lang/String;)V
    .locals 5
    .annotation runtime LwB1;
        name = "textDecorationLine"
    .end annotation

    const/4 v0, 0x0

    iput-boolean v0, p0, LUy1;->P:Z

    iput-boolean v0, p0, LUy1;->Q:Z

    if-eqz p1, :cond_2

    const-string v1, " "

    invoke-virtual {p1, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p1

    array-length v1, p1

    :goto_0
    if-ge v0, v1, :cond_2

    aget-object v2, p1, v0

    const-string v3, "underline"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x1

    if-eqz v3, :cond_0

    iput-boolean v4, p0, LUy1;->P:Z

    goto :goto_1

    :cond_0
    const-string v3, "line-through"

    invoke-virtual {v3, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    iput-boolean v4, p0, LUy1;->Q:Z

    :cond_1
    :goto_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setTextShadowColor(I)V
    .locals 1
    .annotation runtime LwB1;
        customType = "Color"
        defaultInt = 0x55000000
        name = "textShadowColor"
    .end annotation

    iget v0, p0, LUy1;->O:I

    if-eq p1, v0, :cond_0

    iput p1, p0, LUy1;->O:I

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setTextShadowOffset(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 2
    .annotation runtime LwB1;
        name = "textShadowOffset"
    .end annotation

    const/4 v0, 0x0

    iput v0, p0, LUy1;->L:F

    iput v0, p0, LUy1;->M:F

    if-eqz p1, :cond_1

    const-string v0, "width"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float v0, v0

    invoke-static {v0}, Lth0;->X(F)F

    move-result v0

    iput v0, p0, LUy1;->L:F

    :cond_0
    const-string v0, "height"

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->isNull(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v0

    double-to-float p1, v0

    invoke-static {p1}, Lth0;->X(F)F

    move-result p1

    iput p1, p0, LUy1;->M:F

    :cond_1
    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method

.method public setTextShadowRadius(F)V
    .locals 1
    .annotation runtime LwB1;
        defaultInt = 0x1
        name = "textShadowRadius"
    .end annotation

    iget v0, p0, LUy1;->N:F

    cmpl-float v0, p1, v0

    if-eqz v0, :cond_0

    iput p1, p0, LUy1;->N:F

    invoke-virtual {p0}, LfC1;->t()V

    :cond_0
    return-void
.end method

.method public setTextTransform(Ljava/lang/String;)V
    .locals 2
    .annotation runtime LwB1;
        name = "textTransform"
    .end annotation

    sget-object v0, LJ92;->f:LJ92;

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const-string v1, "none"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object v0, LJ92;->b:LJ92;

    goto :goto_0

    :cond_1
    const-string v1, "uppercase"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v0, LJ92;->c:LJ92;

    goto :goto_0

    :cond_2
    const-string v1, "lowercase"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    sget-object v0, LJ92;->d:LJ92;

    goto :goto_0

    :cond_3
    const-string v1, "capitalize"

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    sget-object v0, LJ92;->e:LJ92;

    goto :goto_0

    :cond_4
    const-string v1, "Invalid textTransform: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "ReactNative"

    invoke-static {v1, p1}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    iget-object p1, p0, LUy1;->A:LU62;

    iput-object v0, p1, LU62;->f:LJ92;

    invoke-virtual {p0}, LfC1;->t()V

    return-void
.end method
