.class public final Lcom/horcrux/svg/Y;
.super Lcom/horcrux/svg/Z;
.source "SourceFile"


# instance fields
.field public q:Landroid/graphics/Path;

.field public r:Ljava/lang/String;

.field public s:Lp92;

.field public final t:Ljava/util/ArrayList;

.field public final u:Ljava/util/ArrayList;

.field public final v:Landroid/content/res/AssetManager;


# direct methods
.method public constructor <init>(LS92;)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/horcrux/svg/Z;-><init>(Lcom/facebook/react/bridge/ReactContext;)V

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/horcrux/svg/Y;->t:Ljava/util/ArrayList;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/horcrux/svg/Y;->u:Ljava/util/ArrayList;

    iget-object p1, p0, Lcom/horcrux/svg/VirtualView;->mContext:Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    iput-object p1, p0, Lcom/horcrux/svg/Y;->v:Landroid/content/res/AssetManager;

    return-void
.end method


# virtual methods
.method public final clearCache()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/horcrux/svg/Y;->q:Landroid/graphics/Path;

    invoke-super {p0}, Lcom/horcrux/svg/Z;->clearCache()V

    return-void
.end method

.method public final draw(Landroid/graphics/Canvas;Landroid/graphics/Paint;F)V
    .locals 5

    iget-object v0, p0, Lcom/horcrux/svg/Y;->r:Ljava/lang/String;

    if-eqz v0, :cond_4

    iget-object v0, p0, Lcom/horcrux/svg/Z;->f:LCK1;

    if-eqz v0, :cond_2

    iget-wide v0, v0, LCK1;->a:D

    const-wide/16 v2, 0x0

    cmpl-double v0, v0, v2

    if-eqz v0, :cond_2

    iget v0, p0, Lcom/horcrux/svg/RenderableView;->fillOpacity:F

    mul-float/2addr v0, p3

    invoke-virtual {p0, p2, v0}, Lcom/horcrux/svg/RenderableView;->setupFillPaint(Landroid/graphics/Paint;F)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/Y;->v(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    :cond_0
    iget v0, p0, Lcom/horcrux/svg/RenderableView;->strokeOpacity:F

    mul-float/2addr p3, v0

    invoke-virtual {p0, p2, p3}, Lcom/horcrux/svg/RenderableView;->setupStrokePaint(Landroid/graphics/Paint;F)Z

    move-result p3

    if-eqz p3, :cond_1

    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/Y;->v(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    :cond_1
    return-void

    :cond_2
    iget-object v0, p0, Lcom/horcrux/svg/Y;->t:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-lez v1, :cond_3

    invoke-virtual {p0}, Lcom/horcrux/svg/g;->m()LPh0;

    move-result-object v2

    iget-object v2, v2, LPh0;->r:LGb0;

    invoke-virtual {p0, p2, v2}, Lcom/horcrux/svg/Y;->u(Landroid/graphics/Paint;LGb0;)V

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_3

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    iget-object v4, p0, Lcom/horcrux/svg/Y;->u:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Landroid/graphics/Matrix;

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-virtual {p1, v4}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    const/4 v4, 0x0

    invoke-virtual {p1, v3, v4, v4, p2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    invoke-virtual {p0, p1, p2, p3}, Lcom/horcrux/svg/g;->k(Landroid/graphics/Canvas;Landroid/graphics/Paint;F)V

    return-void

    :cond_4
    invoke-virtual {p0, p1, p2}, Lcom/horcrux/svg/VirtualView;->clip(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V

    invoke-virtual {p0, p1, p2, p3}, Lcom/horcrux/svg/g;->i(Landroid/graphics/Canvas;Landroid/graphics/Paint;F)V

    return-void
.end method

.method public final getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 78

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget-object v3, v0, Lcom/horcrux/svg/Y;->q:Landroid/graphics/Path;

    if-eqz v3, :cond_0

    return-object v3

    :cond_0
    iget-object v3, v0, Lcom/horcrux/svg/Y;->r:Ljava/lang/String;

    if-nez v3, :cond_1

    invoke-virtual/range {p0 .. p2}, Lcom/horcrux/svg/Z;->q(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;

    move-result-object v1

    iput-object v1, v0, Lcom/horcrux/svg/Y;->q:Landroid/graphics/Path;

    return-object v1

    :cond_1
    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    :goto_0
    if-eqz v3, :cond_4

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v4

    const-class v5, Lp92;

    if-ne v4, v5, :cond_2

    check-cast v3, Lp92;

    iput-object v3, v0, Lcom/horcrux/svg/Y;->s:Lp92;

    goto :goto_1

    :cond_2
    instance-of v4, v3, Lcom/horcrux/svg/Z;

    if-nez v4, :cond_3

    goto :goto_1

    :cond_3
    invoke-interface {v3}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    goto :goto_0

    :cond_4
    :goto_1
    invoke-virtual {v0}, Lcom/horcrux/svg/Z;->o()V

    iget-object v3, v0, Lcom/horcrux/svg/Y;->r:Ljava/lang/String;

    const/4 v4, -0x1

    const/4 v9, 0x0

    const/4 v10, 0x1

    if-eqz v3, :cond_b

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_5

    goto :goto_5

    :cond_5
    new-instance v5, Ljava/text/Bidi;

    const/4 v6, -0x2

    invoke-direct {v5, v3, v6}, Ljava/text/Bidi;-><init>(Ljava/lang/String;I)V

    invoke-virtual {v5}, Ljava/text/Bidi;->isLeftToRight()Z

    move-result v6

    if-eqz v6, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {v5}, Ljava/text/Bidi;->getRunCount()I

    move-result v6

    new-array v7, v6, [B

    new-array v8, v6, [Ljava/lang/Integer;

    move v11, v9

    :goto_2
    if-ge v11, v6, :cond_7

    invoke-virtual {v5, v11}, Ljava/text/Bidi;->getRunLevel(I)I

    move-result v12

    int-to-byte v12, v12

    aput-byte v12, v7, v11

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    aput-object v12, v8, v11

    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    :cond_7
    invoke-static {v7, v9, v8, v9, v6}, Ljava/text/Bidi;->reorderVisually([BI[Ljava/lang/Object;II)V

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11}, Ljava/lang/StringBuilder;-><init>()V

    move v12, v9

    :goto_3
    if-ge v12, v6, :cond_a

    aget-object v13, v8, v12

    invoke-virtual {v13}, Ljava/lang/Integer;->intValue()I

    move-result v13

    invoke-virtual {v5, v13}, Ljava/text/Bidi;->getRunStart(I)I

    move-result v14

    invoke-virtual {v5, v13}, Ljava/text/Bidi;->getRunLimit(I)I

    move-result v15

    aget-byte v13, v7, v13

    and-int/2addr v13, v10

    if-eqz v13, :cond_8

    :goto_4
    add-int/2addr v15, v4

    if-lt v15, v14, :cond_9

    invoke-virtual {v3, v15}, Ljava/lang/String;->charAt(I)C

    move-result v13

    invoke-virtual {v11, v13}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    goto :goto_4

    :cond_8
    invoke-virtual {v11, v3, v14, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/CharSequence;II)Ljava/lang/StringBuilder;

    :cond_9
    add-int/lit8 v12, v12, 0x1

    goto :goto_3

    :cond_a
    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    :cond_b
    :goto_5
    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v11

    new-instance v12, Landroid/graphics/Path;

    invoke-direct {v12}, Landroid/graphics/Path;-><init>()V

    iget-object v13, v0, Lcom/horcrux/svg/Y;->t:Ljava/util/ArrayList;

    invoke-virtual {v13}, Ljava/util/ArrayList;->clear()V

    iget-object v14, v0, Lcom/horcrux/svg/Y;->u:Ljava/util/ArrayList;

    invoke-virtual {v14}, Ljava/util/ArrayList;->clear()V

    if-nez v11, :cond_c

    :goto_6
    move-object v3, v12

    goto/16 :goto_34

    :cond_c
    iget-object v5, v0, Lcom/horcrux/svg/Y;->s:Lp92;

    if-eqz v5, :cond_d

    move v15, v10

    goto :goto_7

    :cond_d
    move v15, v9

    :goto_7
    const/4 v5, 0x0

    const-wide/16 v16, 0x0

    if-eqz v15, :cond_10

    new-instance v6, Landroid/graphics/PathMeasure;

    iget-object v7, v0, Lcom/horcrux/svg/Y;->s:Lp92;

    invoke-virtual {v7}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object v8

    iget-object v7, v7, Lp92;->q:Ljava/lang/String;

    invoke-virtual {v8, v7}, Lcom/horcrux/svg/SvgView;->getDefinedTemplate(Ljava/lang/String;)Lcom/horcrux/svg/VirtualView;

    move-result-object v7

    instance-of v8, v7, Lcom/horcrux/svg/RenderableView;

    if-nez v8, :cond_e

    goto :goto_8

    :cond_e
    check-cast v7, Lcom/horcrux/svg/RenderableView;

    invoke-virtual {v7, v1, v2}, Lcom/horcrux/svg/RenderableView;->getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;

    move-result-object v5

    :goto_8
    invoke-direct {v6, v5, v9}, Landroid/graphics/PathMeasure;-><init>(Landroid/graphics/Path;Z)V

    invoke-virtual {v6}, Landroid/graphics/PathMeasure;->getLength()F

    move-result v5

    float-to-double v7, v5

    invoke-virtual {v6}, Landroid/graphics/PathMeasure;->isClosed()Z

    move-result v5

    cmpl-double v18, v7, v16

    if-nez v18, :cond_f

    goto :goto_6

    :cond_f
    move-wide/from16 v19, v7

    goto :goto_9

    :cond_10
    move-object v6, v5

    move v5, v9

    move-wide/from16 v19, v16

    :goto_9
    invoke-virtual {v0}, Lcom/horcrux/svg/g;->m()LPh0;

    move-result-object v7

    iget-object v8, v7, LPh0;->r:LGb0;

    iget v4, v7, LPh0;->M:F

    invoke-virtual {v0, v2, v8}, Lcom/horcrux/svg/Y;->u(Landroid/graphics/Paint;LGb0;)V

    iget-object v9, v8, LGb0;->g:Ljava/lang/String;

    new-instance v10, Ljava/util/ArrayList;

    invoke-direct {v10}, Ljava/util/ArrayList;-><init>()V

    move/from16 v28, v15

    const/16 v15, 0x100

    move-object/from16 v29, v12

    new-array v12, v15, [[I

    new-instance v15, Landroid/graphics/Path;

    invoke-direct {v15}, Landroid/graphics/Path;-><init>()V

    invoke-virtual {v10, v15}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-array v15, v11, [Z

    invoke-virtual {v3}, Ljava/lang/String;->toCharArray()[C

    move-result-object v30

    move-object/from16 v31, v14

    move-object/from16 v32, v15

    iget-wide v14, v8, LGb0;->l:D

    move-wide/from16 v33, v14

    iget-wide v14, v8, LGb0;->m:D

    move-wide/from16 v35, v14

    iget-wide v14, v8, LGb0;->n:D

    move-object/from16 v37, v12

    iget-boolean v12, v8, LGb0;->o:Z

    cmpl-double v18, v14, v16

    move/from16 v38, v5

    if-nez v18, :cond_11

    iget v5, v8, LGb0;->i:I

    move/from16 v39, v12

    const/4 v12, 0x1

    if-ne v5, v12, :cond_12

    new-instance v5, Ljava/lang/StringBuilder;

    const-string v12, "\'rlig\', \'liga\', \'clig\', \'calt\', \'locl\', \'ccmp\', \'mark\', \'mkmk\',\'kern\', \'hlig\', \'cala\', "

    invoke-direct {v5, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    goto :goto_a

    :cond_11
    move/from16 v39, v12

    :cond_12
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v12, "\'rlig\', \'liga\', \'clig\', \'calt\', \'locl\', \'ccmp\', \'mark\', \'mkmk\',\'kern\', \'liga\' 0, \'clig\' 0, \'dlig\' 0, \'hlig\' 0, \'cala\' 0, "

    invoke-direct {v5, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    :goto_a
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v9, "\'wght\' "

    invoke-direct {v5, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v9, v8, LGb0;->f:I

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    iget-object v9, v8, LGb0;->h:Ljava/lang/String;

    invoke-virtual {v5, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v5}, Landroid/graphics/Paint;->setFontVariationSettings(Ljava/lang/String;)Z

    iget-object v5, v8, LGb0;->d:Lcom/facebook/react/bridge/ReadableMap;

    new-array v9, v11, [F

    invoke-virtual {v2, v3, v9}, Landroid/graphics/Paint;->getTextWidths(Ljava/lang/String;[F)I

    iget v3, v8, LGb0;->j:I

    invoke-virtual {v0}, Lcom/horcrux/svg/g;->m()LPh0;

    move-result-object v8

    iget-object v8, v8, LPh0;->a:Ljava/util/ArrayList;

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v12

    invoke-virtual {v8}, Ljava/util/ArrayList;->size()I

    move-result v18

    move-object/from16 v40, v9

    const/4 v9, 0x1

    add-int/lit8 v18, v18, -0x1

    move-wide/from16 v41, v14

    move/from16 v9, v18

    move-object v14, v0

    :goto_b
    if-ltz v9, :cond_14

    instance-of v15, v12, Lcom/horcrux/svg/Z;

    if-eqz v15, :cond_14

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, LGb0;

    iget v15, v15, LGb0;->j:I

    move-object/from16 v18, v8

    const/4 v8, 0x1

    if-eq v15, v8, :cond_14

    iget-object v8, v14, Lcom/horcrux/svg/Z;->k:Ljava/util/ArrayList;

    if-eqz v8, :cond_13

    goto :goto_c

    :cond_13
    move-object v14, v12

    check-cast v14, Lcom/horcrux/svg/Z;

    invoke-virtual {v14}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v12

    add-int/lit8 v9, v9, -0x1

    move-object/from16 v8, v18

    goto :goto_b

    :cond_14
    :goto_c
    invoke-virtual {v14, v2}, Lcom/horcrux/svg/Z;->r(Landroid/graphics/Paint;)D

    move-result-wide v8

    invoke-static {v3}, LLz;->A(I)I

    move-result v12

    const/4 v14, 0x2

    const-wide/high16 v43, 0x4000000000000000L    # 2.0

    const/4 v15, 0x1

    if-eq v12, v15, :cond_16

    if-eq v12, v14, :cond_15

    move-object/from16 v52, v13

    move-wide/from16 v14, v16

    goto :goto_e

    :cond_15
    neg-double v14, v8

    :goto_d
    move-object/from16 v52, v13

    goto :goto_e

    :cond_16
    neg-double v14, v8

    div-double v14, v14, v43

    goto :goto_d

    :goto_e
    iget-wide v12, v7, LPh0;->q:D

    move-wide/from16 v53, v8

    if-eqz v28, :cond_1b

    iget-object v8, v0, Lcom/horcrux/svg/Y;->s:Lp92;

    iget v9, v8, Lp92;->s:I

    move-wide/from16 v23, v12

    const/4 v12, 0x1

    if-ne v9, v12, :cond_17

    const/4 v9, 0x1

    goto :goto_f

    :cond_17
    const/4 v9, 0x0

    :goto_f
    iget v12, v8, Lp92;->r:I

    const/4 v13, 0x2

    if-ne v12, v13, :cond_18

    const/16 v45, -0x1

    goto :goto_10

    :cond_18
    const/16 v45, 0x1

    :goto_10
    iget-object v8, v8, Lp92;->t:LCK1;

    iget v12, v0, Lcom/horcrux/svg/VirtualView;->mScale:F

    move-wide/from16 v46, v14

    float-to-double v13, v12

    move-object/from16 v18, v8

    move-wide/from16 v21, v13

    invoke-static/range {v18 .. v24}, LeM;->F(LCK1;DDD)D

    move-result-wide v13

    move-wide/from16 v21, v13

    move-wide/from16 v12, v19

    add-double v18, v46, v21

    move v14, v9

    if-eqz v38, :cond_1a

    div-double v8, v12, v43

    const/4 v15, 0x2

    if-ne v3, v15, :cond_19

    neg-double v8, v8

    goto :goto_11

    :cond_19
    move-wide/from16 v8, v16

    :goto_11
    add-double v8, v21, v8

    add-double v20, v8, v12

    move-wide/from16 v55, v20

    move-wide/from16 v20, v18

    move-wide/from16 v18, v8

    move v9, v14

    move/from16 v14, v45

    goto :goto_12

    :cond_1a
    move-wide/from16 v55, v12

    move-wide/from16 v20, v18

    move/from16 v14, v45

    move-wide/from16 v18, v16

    goto :goto_12

    :cond_1b
    move-wide/from16 v23, v12

    move-wide/from16 v46, v14

    move-wide/from16 v12, v19

    move-wide/from16 v55, v12

    move-wide/from16 v18, v16

    move-wide/from16 v20, v46

    const/4 v9, 0x0

    const/4 v14, 0x1

    :goto_12
    iget-object v3, v0, Lcom/horcrux/svg/Z;->g:LCK1;

    const-wide/high16 v57, 0x3ff0000000000000L    # 1.0

    if-eqz v3, :cond_1e

    invoke-virtual {v1}, Landroid/graphics/Canvas;->getWidth()I

    move-result v8

    move/from16 v22, v9

    int-to-double v8, v8

    iget v15, v0, Lcom/horcrux/svg/VirtualView;->mScale:F

    move-wide/from16 v46, v8

    float-to-double v8, v15

    move-object/from16 v45, v3

    move-wide/from16 v48, v8

    move-wide/from16 v50, v23

    invoke-static/range {v45 .. v51}, LeM;->F(LCK1;DDD)D

    move-result-wide v8

    cmpg-double v3, v8, v16

    if-ltz v3, :cond_1d

    iget v3, v0, Lcom/horcrux/svg/Z;->i:I

    invoke-static {v3}, LLz;->A(I)I

    move-result v3

    const/4 v15, 0x1

    if-eq v3, v15, :cond_1c

    sub-double v8, v8, v53

    add-int/lit8 v3, v11, -0x1

    move-wide/from16 v45, v8

    int-to-double v8, v3

    div-double v8, v45, v8

    add-double v8, v8, v41

    move-wide/from16 v41, v8

    goto :goto_13

    :cond_1c
    div-double v57, v8, v53

    goto :goto_13

    :cond_1d
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "Negative textLength value"

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_1e
    move/from16 v22, v9

    :goto_13
    int-to-double v8, v14

    move-wide/from16 v53, v8

    move-object v15, v10

    mul-double v9, v57, v53

    invoke-virtual {v2}, Landroid/graphics/Paint;->getFontMetrics()Landroid/graphics/Paint$FontMetrics;

    move-result-object v3

    iget v8, v3, Landroid/graphics/Paint$FontMetrics;->descent:F

    move/from16 v59, v14

    move-object/from16 v60, v15

    float-to-double v14, v8

    iget v8, v3, Landroid/graphics/Paint$FontMetrics;->leading:F

    move-wide/from16 v61, v9

    float-to-double v9, v8

    add-double/2addr v9, v14

    move/from16 v45, v8

    iget v8, v3, Landroid/graphics/Paint$FontMetrics;->ascent:F

    neg-float v8, v8

    add-float v8, v8, v45

    move-wide/from16 v45, v9

    float-to-double v8, v8

    iget v3, v3, Landroid/graphics/Paint$FontMetrics;->top:F

    neg-float v3, v3

    move-wide/from16 v47, v8

    float-to-double v8, v3

    add-double v49, v8, v45

    iget-object v3, v0, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;

    if-nez v3, :cond_20

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    :goto_14
    if-eqz v3, :cond_20

    instance-of v10, v3, Lcom/horcrux/svg/Z;

    if-eqz v10, :cond_1f

    move-object v10, v3

    check-cast v10, Lcom/horcrux/svg/Z;

    iget-object v10, v10, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;

    if-eqz v10, :cond_1f

    iput-object v10, v0, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;

    goto :goto_15

    :cond_1f
    invoke-interface {v3}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    goto :goto_14

    :cond_20
    iget-object v10, v0, Lcom/horcrux/svg/Z;->h:Ljava/lang/String;

    :goto_15
    iget-object v3, v0, Lcom/horcrux/svg/Z;->j:Lr92;

    if-nez v3, :cond_22

    invoke-virtual {v0}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    :goto_16
    if-eqz v3, :cond_22

    move-wide/from16 v63, v8

    instance-of v8, v3, Lcom/horcrux/svg/Z;

    if-eqz v8, :cond_21

    move-object v8, v3

    check-cast v8, Lcom/horcrux/svg/Z;

    iget-object v8, v8, Lcom/horcrux/svg/Z;->j:Lr92;

    if-eqz v8, :cond_21

    iput-object v8, v0, Lcom/horcrux/svg/Z;->j:Lr92;

    goto :goto_17

    :cond_21
    invoke-interface {v3}, Landroid/view/ViewParent;->getParent()Landroid/view/ViewParent;

    move-result-object v3

    move-wide/from16 v8, v63

    goto :goto_16

    :cond_22
    move-wide/from16 v63, v8

    iget-object v3, v0, Lcom/horcrux/svg/Z;->j:Lr92;

    if-nez v3, :cond_23

    sget-object v3, Lr92;->b:Lr92;

    iput-object v3, v0, Lcom/horcrux/svg/Z;->j:Lr92;

    :cond_23
    iget-object v8, v0, Lcom/horcrux/svg/Z;->j:Lr92;

    :goto_17
    if-eqz v8, :cond_24

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    packed-switch v3, :pswitch_data_0

    :pswitch_0
    move-wide/from16 v14, v16

    :goto_18
    const/16 v26, 0x0

    goto :goto_1b

    :pswitch_1
    const-wide v14, 0x3fe999999999999aL    # 0.8

    :goto_19
    mul-double v14, v14, v47

    goto :goto_18

    :pswitch_2
    move-wide/from16 v14, v63

    goto :goto_18

    :pswitch_3
    div-double v14, v49, v43

    goto :goto_18

    :pswitch_4
    move-wide/from16 v14, v45

    goto :goto_18

    :pswitch_5
    move-wide/from16 v14, v47

    goto :goto_18

    :pswitch_6
    const-wide/high16 v14, 0x3fe0000000000000L    # 0.5

    goto :goto_19

    :pswitch_7
    sub-double v14, v47, v14

    :goto_1a
    div-double v14, v14, v43

    goto :goto_18

    :pswitch_8
    new-instance v3, Landroid/graphics/Rect;

    invoke-direct {v3}, Landroid/graphics/Rect;-><init>()V

    const-string v9, "x"

    const/4 v14, 0x0

    const/4 v15, 0x1

    invoke-virtual {v2, v9, v14, v15, v3}, Landroid/graphics/Paint;->getTextBounds(Ljava/lang/String;IILandroid/graphics/Rect;)V

    invoke-virtual {v3}, Landroid/graphics/Rect;->height()I

    move-result v3

    int-to-double v14, v3

    goto :goto_1a

    :pswitch_9
    const/16 v26, 0x0

    neg-double v14, v14

    goto :goto_1b

    :cond_24
    const/16 v26, 0x0

    move-wide/from16 v14, v16

    :goto_1b
    if-eqz v10, :cond_28

    invoke-virtual {v10}, Ljava/lang/String;->isEmpty()Z

    move-result v3

    if-nez v3, :cond_28

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    const/16 v8, 0x8

    if-eq v3, v8, :cond_28

    const/16 v8, 0xa

    if-eq v3, v8, :cond_28

    invoke-virtual {v10}, Ljava/lang/String;->hashCode()I

    move-result v3

    sparse-switch v3, :sswitch_data_0

    :goto_1c
    const/16 v25, -0x1

    goto :goto_1d

    :sswitch_0
    const-string v3, "super"

    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_25

    goto :goto_1c

    :cond_25
    const/16 v25, 0x2

    goto :goto_1d

    :sswitch_1
    const-string v3, "sub"

    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_26

    goto :goto_1c

    :cond_26
    const/16 v25, 0x1

    goto :goto_1d

    :sswitch_2
    const-string v3, "baseline"

    invoke-virtual {v10, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_27

    goto :goto_1c

    :cond_27
    move/from16 v25, v26

    :goto_1d
    const-string v3, "os2"

    const-string v8, "unitsPerEm"

    const-string v9, "tables"

    packed-switch v25, :pswitch_data_1

    iget v3, v0, Lcom/horcrux/svg/VirtualView;->mScale:F

    float-to-double v8, v3

    mul-double v45, v8, v23

    move-wide/from16 v47, v8

    move-object/from16 v51, v10

    move-wide/from16 v49, v23

    invoke-static/range {v45 .. v51}, LeM;->E(DDDLjava/lang/String;)D

    move-result-wide v8

    sub-double/2addr v14, v8

    goto/16 :goto_1e

    :pswitch_a
    if-eqz v5, :cond_28

    invoke-interface {v5, v9}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_28

    invoke-interface {v5, v8}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_28

    invoke-interface {v5, v8}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v8

    invoke-interface {v5, v9}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v5

    invoke-interface {v5, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_28

    invoke-interface {v5, v3}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v3

    const-string v5, "ySuperscriptYOffset"

    invoke-interface {v3, v5}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_28

    invoke-interface {v3, v5}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v9

    iget v3, v0, Lcom/horcrux/svg/VirtualView;->mScale:F

    move-wide/from16 v45, v9

    float-to-double v9, v3

    mul-double v9, v9, v23

    mul-double v9, v9, v45

    move-wide/from16 v23, v9

    int-to-double v8, v8

    div-double v9, v23, v8

    sub-double/2addr v14, v9

    goto :goto_1e

    :pswitch_b
    if-eqz v5, :cond_28

    invoke-interface {v5, v9}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_28

    invoke-interface {v5, v8}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_28

    invoke-interface {v5, v8}, Lcom/facebook/react/bridge/ReadableMap;->getInt(Ljava/lang/String;)I

    move-result v8

    invoke-interface {v5, v9}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v5

    invoke-interface {v5, v3}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_28

    invoke-interface {v5, v3}, Lcom/facebook/react/bridge/ReadableMap;->getMap(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v3

    const-string v5, "ySubscriptYOffset"

    invoke-interface {v3, v5}, Lcom/facebook/react/bridge/ReadableMap;->hasKey(Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_28

    invoke-interface {v3, v5}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v9

    iget v3, v0, Lcom/horcrux/svg/VirtualView;->mScale:F

    move-wide/from16 v45, v9

    float-to-double v9, v3

    mul-double v9, v9, v23

    mul-double v9, v9, v45

    move-wide/from16 v23, v9

    int-to-double v8, v8

    div-double v9, v23, v8

    add-double/2addr v14, v9

    :cond_28
    :goto_1e
    :pswitch_c
    new-instance v9, Landroid/graphics/Matrix;

    invoke-direct {v9}, Landroid/graphics/Matrix;-><init>()V

    new-instance v10, Landroid/graphics/Matrix;

    invoke-direct {v10}, Landroid/graphics/Matrix;-><init>()V

    new-instance v3, Landroid/graphics/Matrix;

    invoke-direct {v3}, Landroid/graphics/Matrix;-><init>()V

    const/16 v5, 0x9

    new-array v8, v5, [F

    new-array v5, v5, [F

    move-wide/from16 v23, v14

    move/from16 v14, v26

    :goto_1f
    if-ge v14, v11, :cond_3f

    aget-char v15, v30, v14

    invoke-static {v15}, Ljava/lang/String;->valueOf(C)Ljava/lang/String;

    move-result-object v25

    aget-boolean v45, v32, v14

    move/from16 v46, v14

    if-eqz v45, :cond_29

    const-string v25, ""

    move/from16 v50, v11

    move-object/from16 v11, v25

    move/from16 v25, v26

    const/16 v49, 0x0

    goto :goto_22

    :cond_29
    move/from16 v47, v26

    move/from16 v27, v46

    const/16 v49, 0x0

    :goto_20
    const/16 v48, 0x1

    add-int/lit8 v14, v27, 0x1

    if-ge v14, v11, :cond_2a

    aget v27, v40, v14

    cmpl-float v27, v27, v49

    if-lez v27, :cond_2b

    :cond_2a
    move/from16 v50, v11

    goto :goto_21

    :cond_2b
    move/from16 v50, v11

    invoke-static/range {v25 .. v25}, Lvk;->p(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v11

    move/from16 v51, v14

    aget-char v14, v30, v51

    invoke-virtual {v11, v14}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v25

    aput-boolean v48, v32, v51

    move/from16 v11, v50

    move/from16 v27, v51

    const/16 v47, 0x1

    goto :goto_20

    :goto_21
    move-object/from16 v11, v25

    move/from16 v25, v47

    :goto_22
    invoke-virtual {v2, v11}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result v14

    float-to-double v0, v14

    mul-double v0, v0, v57

    if-nez v39, :cond_2c

    aget v14, v40, v46

    move-wide/from16 v47, v0

    float-to-double v0, v14

    mul-double v0, v0, v57

    sub-double v0, v0, v47

    move-wide/from16 v33, v0

    goto :goto_23

    :cond_2c
    move-wide/from16 v47, v0

    :goto_23
    const/16 v0, 0x20

    if-ne v15, v0, :cond_2d

    const/4 v0, 0x1

    goto :goto_24

    :cond_2d
    move/from16 v0, v26

    :goto_24
    if-eqz v0, :cond_2e

    move-wide/from16 v63, v35

    goto :goto_25

    :cond_2e
    move-wide/from16 v63, v16

    :goto_25
    add-double v63, v63, v41

    add-double v63, v63, v47

    if-eqz v45, :cond_2f

    move v14, v0

    move-wide/from16 v0, v16

    goto :goto_26

    :cond_2f
    add-double v65, v33, v63

    move v14, v0

    move-wide/from16 v0, v65

    :goto_26
    invoke-virtual {v7, v0, v1}, LPh0;->c(D)D

    move-result-wide v0

    move-wide/from16 v65, v0

    invoke-virtual {v7}, LPh0;->d()D

    move-result-wide v0

    iget-object v2, v7, LPh0;->i:Ljava/util/ArrayList;

    move-object/from16 v51, v11

    iget v11, v7, LPh0;->D:I

    invoke-static {v11, v2}, LPh0;->b(ILjava/util/ArrayList;)V

    iget v2, v7, LPh0;->I:I

    const/16 v27, 0x1

    add-int/lit8 v2, v2, 0x1

    iget-object v11, v7, LPh0;->y:[LCK1;

    move/from16 v67, v14

    array-length v14, v11

    if-ge v2, v14, :cond_30

    iput v2, v7, LPh0;->I:I

    aget-object v68, v11, v2

    iget v2, v7, LPh0;->N:F

    move v11, v15

    float-to-double v14, v2

    move-wide/from16 v69, v14

    float-to-double v14, v4

    move-wide/from16 v71, v14

    iget-wide v14, v7, LPh0;->q:D

    move-wide/from16 v73, v14

    invoke-static/range {v68 .. v74}, LeM;->F(LCK1;DDD)D

    move-result-wide v14

    move-wide/from16 v68, v14

    iget-wide v14, v7, LPh0;->u:D

    add-double v14, v14, v68

    iput-wide v14, v7, LPh0;->u:D

    goto :goto_27

    :cond_30
    move v11, v15

    :goto_27
    iget-wide v14, v7, LPh0;->u:D

    iget-object v2, v7, LPh0;->j:Ljava/util/ArrayList;

    move/from16 v68, v11

    iget v11, v7, LPh0;->E:I

    invoke-static {v11, v2}, LPh0;->b(ILjava/util/ArrayList;)V

    iget v2, v7, LPh0;->J:I

    const/16 v27, 0x1

    add-int/lit8 v2, v2, 0x1

    iget-object v11, v7, LPh0;->z:[LCK1;

    move-wide/from16 v69, v14

    array-length v14, v11

    if-ge v2, v14, :cond_31

    iput v2, v7, LPh0;->J:I

    aget-object v71, v11, v2

    iget v2, v7, LPh0;->O:F

    float-to-double v14, v2

    move-wide/from16 v72, v14

    float-to-double v14, v4

    move-wide/from16 v74, v14

    iget-wide v14, v7, LPh0;->q:D

    move-wide/from16 v76, v14

    invoke-static/range {v71 .. v77}, LeM;->F(LCK1;DDD)D

    move-result-wide v14

    move-wide/from16 v71, v14

    iget-wide v14, v7, LPh0;->v:D

    add-double v14, v14, v71

    iput-wide v14, v7, LPh0;->v:D

    :cond_31
    iget-wide v14, v7, LPh0;->v:D

    iget-object v2, v7, LPh0;->k:Ljava/util/ArrayList;

    iget v11, v7, LPh0;->F:I

    invoke-static {v11, v2}, LPh0;->b(ILjava/util/ArrayList;)V

    iget v2, v7, LPh0;->K:I

    const/16 v27, 0x1

    add-int/lit8 v2, v2, 0x1

    iget-object v11, v7, LPh0;->A:[D

    array-length v11, v11

    add-int/lit8 v11, v11, -0x1

    invoke-static {v2, v11}, Ljava/lang/Math;->min(II)I

    move-result v2

    iput v2, v7, LPh0;->K:I

    iget-object v11, v7, LPh0;->A:[D

    move-wide/from16 v71, v14

    aget-wide v14, v11, v2

    if-nez v45, :cond_32

    if-eqz v67, :cond_33

    :cond_32
    move-object/from16 v0, p1

    move-object/from16 v2, p2

    move-object v11, v3

    move/from16 v45, v4

    move-object/from16 v25, v5

    move-object v14, v6

    move-object/from16 v65, v7

    move-object v15, v8

    move-object/from16 v3, v29

    move-object/from16 v1, v31

    move-object/from16 v6, v52

    move-object/from16 v5, v60

    const/16 v4, 0x100

    const/16 v38, 0x2

    goto/16 :goto_33

    :cond_33
    mul-double v63, v63, v53

    mul-double v47, v47, v53

    add-double v65, v65, v69

    mul-double v65, v65, v53

    add-double v65, v65, v20

    move-wide/from16 v69, v14

    sub-double v14, v65, v63

    if-eqz v28, :cond_39

    move-wide/from16 v63, v0

    add-double v0, v14, v47

    move v2, v4

    move-object v11, v5

    div-double v4, v47, v43

    move-wide/from16 v47, v4

    add-double v4, v14, v47

    cmpl-double v45, v4, v55

    if-lez v45, :cond_34

    :goto_28
    move-object/from16 v0, p1

    move/from16 v45, v2

    move-object v14, v6

    move-object/from16 v65, v7

    move-object v15, v8

    move-object/from16 v25, v11

    move-object/from16 v1, v31

    move-object/from16 v6, v52

    move-object/from16 v5, v60

    const/16 v4, 0x100

    const/16 v38, 0x2

    move-object/from16 v2, p2

    move-object v11, v3

    :goto_29
    move-object/from16 v3, v29

    goto/16 :goto_33

    :cond_34
    cmpg-double v45, v4, v18

    if-gez v45, :cond_35

    goto :goto_28

    :cond_35
    move/from16 v45, v2

    const/4 v2, 0x3

    if-eqz v22, :cond_36

    double-to-float v0, v4

    invoke-virtual {v6, v0, v10, v2}, Landroid/graphics/PathMeasure;->getMatrix(FLandroid/graphics/Matrix;I)Z

    move-object/from16 v65, v7

    const/16 v38, 0x2

    :goto_2a
    move-wide/from16 v0, v47

    goto :goto_2d

    :cond_36
    cmpg-double v65, v14, v16

    if-gez v65, :cond_37

    move-object/from16 v65, v7

    move/from16 v7, v49

    invoke-virtual {v6, v7, v9, v2}, Landroid/graphics/PathMeasure;->getMatrix(FLandroid/graphics/Matrix;I)Z

    double-to-float v14, v14

    invoke-virtual {v9, v14, v7}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    const/4 v15, 0x1

    goto :goto_2b

    :cond_37
    move-object/from16 v65, v7

    double-to-float v7, v14

    const/4 v15, 0x1

    invoke-virtual {v6, v7, v9, v15}, Landroid/graphics/PathMeasure;->getMatrix(FLandroid/graphics/Matrix;I)Z

    :goto_2b
    double-to-float v4, v4

    invoke-virtual {v6, v4, v10, v15}, Landroid/graphics/PathMeasure;->getMatrix(FLandroid/graphics/Matrix;I)Z

    cmpl-double v4, v0, v12

    if-lez v4, :cond_38

    double-to-float v4, v12

    invoke-virtual {v6, v4, v3, v2}, Landroid/graphics/PathMeasure;->getMatrix(FLandroid/graphics/Matrix;I)Z

    sub-double/2addr v0, v12

    double-to-float v0, v0

    const/4 v7, 0x0

    invoke-virtual {v3, v0, v7}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    goto :goto_2c

    :cond_38
    double-to-float v0, v0

    invoke-virtual {v6, v0, v3, v15}, Landroid/graphics/PathMeasure;->getMatrix(FLandroid/graphics/Matrix;I)Z

    :goto_2c
    invoke-virtual {v9, v8}, Landroid/graphics/Matrix;->getValues([F)V

    invoke-virtual {v3, v11}, Landroid/graphics/Matrix;->getValues([F)V

    const/16 v38, 0x2

    aget v0, v8, v38

    float-to-double v0, v0

    const/4 v2, 0x5

    aget v4, v8, v2

    float-to-double v4, v4

    aget v7, v11, v38

    float-to-double v14, v7

    aget v2, v11, v2

    move-wide/from16 v66, v0

    float-to-double v0, v2

    sub-double v14, v14, v66

    sub-double/2addr v0, v4

    invoke-static {v0, v1, v14, v15}, Ljava/lang/Math;->atan2(DD)D

    move-result-wide v0

    const-wide v4, 0x404ca5dc1a63c1f8L    # 57.29577951308232

    mul-double/2addr v0, v4

    mul-double v0, v0, v53

    double-to-float v0, v0

    invoke-virtual {v10, v0}, Landroid/graphics/Matrix;->preRotate(F)Z

    goto :goto_2a

    :goto_2d
    neg-double v0, v0

    double-to-float v0, v0

    add-double v14, v71, v23

    double-to-float v1, v14

    invoke-virtual {v10, v0, v1}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    move-wide/from16 v0, v61

    double-to-float v2, v0

    move/from16 v4, v59

    int-to-float v5, v4

    invoke-virtual {v10, v2, v5}, Landroid/graphics/Matrix;->preScale(FF)Z

    move-wide/from16 v14, v63

    double-to-float v2, v14

    const/4 v7, 0x0

    invoke-virtual {v10, v7, v2}, Landroid/graphics/Matrix;->postTranslate(FF)Z

    :goto_2e
    move-wide/from16 v14, v69

    goto :goto_2f

    :cond_39
    move-wide/from16 v63, v0

    move/from16 v45, v4

    move-object v11, v5

    move-object/from16 v65, v7

    move/from16 v4, v59

    move-wide/from16 v0, v61

    const/16 v38, 0x2

    double-to-float v2, v14

    add-double v14, v63, v71

    add-double v14, v14, v23

    double-to-float v5, v14

    invoke-virtual {v10, v2, v5}, Landroid/graphics/Matrix;->setTranslate(FF)V

    goto :goto_2e

    :goto_2f
    double-to-float v2, v14

    invoke-virtual {v10, v2}, Landroid/graphics/Matrix;->preRotate(F)Z

    if-eqz v25, :cond_3a

    move-object v2, v8

    new-instance v8, Landroid/graphics/Path;

    invoke-direct {v8}, Landroid/graphics/Path;-><init>()V

    invoke-virtual/range {v51 .. v51}, Ljava/lang/String;->length()I

    move-result v5

    move-object v7, v6

    const/4 v6, 0x0

    move-object v14, v7

    const/4 v7, 0x0

    move/from16 v59, v4

    const/4 v4, 0x0

    move-object v15, v2

    move-object/from16 v25, v11

    move-object/from16 v2, p2

    move-object v11, v3

    move-object/from16 v3, v51

    invoke-virtual/range {v2 .. v8}, Landroid/graphics/Paint;->getTextPath(Ljava/lang/String;IIFFLandroid/graphics/Path;)V

    move-wide/from16 v61, v0

    move-object/from16 v5, v60

    const/16 v4, 0x100

    goto/16 :goto_32

    :cond_3a
    move/from16 v59, v4

    move-object v14, v6

    move-object v15, v8

    move-object/from16 v25, v11

    move-object v11, v3

    move-object/from16 v3, v51

    shr-int/lit8 v47, v68, 0x8

    aget-object v2, v37, v47

    if-nez v2, :cond_3b

    move/from16 v2, v26

    move/from16 v4, v68

    goto :goto_30

    :cond_3b
    move/from16 v4, v68

    and-int/lit16 v5, v4, 0xff

    aget v2, v2, v5

    :goto_30
    if-eqz v2, :cond_3c

    move-object/from16 v5, v60

    invoke-virtual {v5, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/graphics/Path;

    move-wide/from16 v61, v0

    move-object v8, v2

    const/16 v4, 0x100

    move-object/from16 v2, p2

    goto :goto_31

    :cond_3c
    move-object/from16 v5, v60

    new-instance v8, Landroid/graphics/Path;

    invoke-direct {v8}, Landroid/graphics/Path;-><init>()V

    const/4 v6, 0x0

    const/4 v7, 0x0

    move/from16 v68, v4

    const/4 v4, 0x0

    const/4 v5, 0x1

    move-object/from16 v2, p2

    move-wide/from16 v61, v0

    move-object/from16 v48, v60

    move/from16 v0, v68

    invoke-virtual/range {v2 .. v8}, Landroid/graphics/Paint;->getTextPath(Ljava/lang/String;IIFFLandroid/graphics/Path;)V

    aget-object v1, v37, v47

    const/16 v4, 0x100

    if-nez v1, :cond_3d

    new-array v1, v4, [I

    aput-object v1, v37, v47

    :cond_3d
    and-int/lit16 v0, v0, 0xff

    invoke-virtual/range {v48 .. v48}, Ljava/util/ArrayList;->size()I

    move-result v5

    aput v5, v1, v0

    move-object/from16 v5, v48

    invoke-virtual {v5, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_31
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    invoke-virtual {v0, v8}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;)V

    move-object v8, v0

    :goto_32
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    const/4 v1, 0x1

    invoke-virtual {v8, v0, v1}, Landroid/graphics/Path;->computeBounds(Landroid/graphics/RectF;Z)V

    invoke-virtual {v0}, Landroid/graphics/RectF;->width()F

    move-result v0

    const/4 v7, 0x0

    cmpl-float v0, v0, v7

    if-nez v0, :cond_3e

    invoke-virtual/range {p1 .. p1}, Landroid/graphics/Canvas;->save()I

    move-object/from16 v0, p1

    invoke-virtual {v0, v10}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    move-object/from16 v6, v52

    invoke-virtual {v6, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    new-instance v8, Landroid/graphics/Matrix;

    invoke-direct {v8, v10}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    move-object/from16 v1, v31

    invoke-virtual {v1, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v0, v3, v7, v7, v2}, Landroid/graphics/Canvas;->drawText(Ljava/lang/String;FFLandroid/graphics/Paint;)V

    invoke-virtual {v0}, Landroid/graphics/Canvas;->restore()V

    goto/16 :goto_29

    :cond_3e
    move-object/from16 v0, p1

    move-object/from16 v1, v31

    move-object/from16 v6, v52

    invoke-virtual {v8, v10}, Landroid/graphics/Path;->transform(Landroid/graphics/Matrix;)V

    move-object/from16 v3, v29

    invoke-virtual {v3, v8}, Landroid/graphics/Path;->addPath(Landroid/graphics/Path;)V

    :goto_33
    add-int/lit8 v7, v46, 0x1

    move-object/from16 v31, v1

    move-object/from16 v29, v3

    move-object/from16 v60, v5

    move-object/from16 v52, v6

    move-object v3, v11

    move-object v6, v14

    move-object v8, v15

    move-object/from16 v5, v25

    move/from16 v4, v45

    move/from16 v11, v50

    move-object v1, v0

    move v14, v7

    move-object/from16 v7, v65

    move-object/from16 v0, p0

    goto/16 :goto_1f

    :cond_3f
    move-object/from16 v3, v29

    move-object/from16 v0, p0

    :goto_34
    iput-object v3, v0, Lcom/horcrux/svg/Y;->q:Landroid/graphics/Path;

    invoke-virtual {v0}, Lcom/horcrux/svg/g;->n()V

    iget-object v1, v0, Lcom/horcrux/svg/Y;->q:Landroid/graphics/Path;

    return-object v1

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_9
        :pswitch_0
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_5
        :pswitch_9
        :pswitch_5
        :pswitch_9
        :pswitch_1
    .end packed-switch

    :sswitch_data_0
    .sparse-switch
        -0x669119bb -> :sswitch_2
        0x1be40 -> :sswitch_1
        0x68b6f7b -> :sswitch_0
    .end sparse-switch

    :pswitch_data_1
    .packed-switch 0x0
        :pswitch_c
        :pswitch_b
        :pswitch_a
    .end packed-switch
.end method

.method public final hitTest([F)I
    .locals 3

    iget-object v0, p0, Lcom/horcrux/svg/Y;->r:Ljava/lang/String;

    if-nez v0, :cond_0

    invoke-super {p0, p1}, Lcom/horcrux/svg/g;->hitTest([F)I

    move-result p1

    return p1

    :cond_0
    iget-object v0, p0, Lcom/horcrux/svg/VirtualView;->mPath:Landroid/graphics/Path;

    const/4 v1, -0x1

    if-eqz v0, :cond_5

    iget-boolean v0, p0, Lcom/horcrux/svg/VirtualView;->mInvertible:Z

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x2

    new-array v0, v0, [F

    iget-object v2, p0, Lcom/horcrux/svg/VirtualView;->mInvMatrix:Landroid/graphics/Matrix;

    invoke-virtual {v2, v0, p1}, Landroid/graphics/Matrix;->mapPoints([F[F)V

    const/4 p1, 0x0

    aget p1, v0, p1

    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result p1

    const/4 v2, 0x1

    aget v0, v0, v2

    invoke-static {v0}, Ljava/lang/Math;->round(F)I

    move-result v0

    invoke-virtual {p0}, Lcom/horcrux/svg/RenderableView;->initBounds()V

    iget-object v2, p0, Lcom/horcrux/svg/VirtualView;->mRegion:Landroid/graphics/Region;

    if-eqz v2, :cond_2

    invoke-virtual {v2, p1, v0}, Landroid/graphics/Region;->contains(II)Z

    move-result v2

    if-nez v2, :cond_3

    :cond_2
    iget-object v2, p0, Lcom/horcrux/svg/VirtualView;->mStrokeRegion:Landroid/graphics/Region;

    if-eqz v2, :cond_5

    invoke-virtual {v2, p1, v0}, Landroid/graphics/Region;->contains(II)Z

    move-result v2

    if-nez v2, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {p0}, Lcom/horcrux/svg/VirtualView;->getClipPath()Landroid/graphics/Path;

    move-result-object v2

    if-eqz v2, :cond_4

    iget-object v2, p0, Lcom/horcrux/svg/VirtualView;->mClipRegion:Landroid/graphics/Region;

    invoke-virtual {v2, p1, v0}, Landroid/graphics/Region;->contains(II)Z

    move-result p1

    if-nez p1, :cond_4

    return v1

    :cond_4
    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result p1

    return p1

    :cond_5
    :goto_0
    return v1
.end method

.method public final invalidate()V
    .locals 1

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/horcrux/svg/Y;->q:Landroid/graphics/Path;

    invoke-super {p0}, Lcom/horcrux/svg/Z;->invalidate()V

    return-void
.end method

.method public final r(Landroid/graphics/Paint;)D
    .locals 5

    iget-wide v0, p0, Lcom/horcrux/svg/Z;->p:D

    invoke-static {v0, v1}, Ljava/lang/Double;->isNaN(D)Z

    move-result v0

    if-nez v0, :cond_0

    iget-wide v0, p0, Lcom/horcrux/svg/Z;->p:D

    return-wide v0

    :cond_0
    iget-object v0, p0, Lcom/horcrux/svg/Y;->r:Ljava/lang/String;

    const-wide/16 v1, 0x0

    if-nez v0, :cond_3

    const/4 v0, 0x0

    :goto_0
    invoke-virtual {p0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v3

    if-ge v0, v3, :cond_2

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    instance-of v4, v3, Lcom/horcrux/svg/Z;

    if-eqz v4, :cond_1

    check-cast v3, Lcom/horcrux/svg/Z;

    invoke-virtual {v3, p1}, Lcom/horcrux/svg/Z;->r(Landroid/graphics/Paint;)D

    move-result-wide v3

    add-double/2addr v3, v1

    move-wide v1, v3

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    :cond_2
    iput-wide v1, p0, Lcom/horcrux/svg/Z;->p:D

    return-wide v1

    :cond_3
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_4

    iput-wide v1, p0, Lcom/horcrux/svg/Z;->p:D

    return-wide v1

    :cond_4
    invoke-virtual {p0}, Lcom/horcrux/svg/g;->m()LPh0;

    move-result-object v1

    iget-object v1, v1, LPh0;->r:LGb0;

    invoke-virtual {p0, p1, v1}, Lcom/horcrux/svg/Y;->u(Landroid/graphics/Paint;LGb0;)V

    invoke-virtual {p0, p1, v1}, Lcom/horcrux/svg/Y;->t(Landroid/graphics/Paint;LGb0;)V

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->measureText(Ljava/lang/String;)F

    move-result p1

    float-to-double v0, p1

    iput-wide v0, p0, Lcom/horcrux/svg/Z;->p:D

    return-wide v0
.end method

.method public final t(Landroid/graphics/Paint;LGb0;)V
    .locals 7

    iget-wide v0, p2, LGb0;->n:D

    iget-object v2, p2, LGb0;->g:Ljava/lang/String;

    iget-wide v3, p2, LGb0;->a:D

    iget v5, p0, Lcom/horcrux/svg/VirtualView;->mScale:F

    float-to-double v5, v5

    mul-double/2addr v3, v5

    div-double v3, v0, v3

    double-to-float v3, v3

    invoke-virtual {p1, v3}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    const-wide/16 v3, 0x0

    cmpl-double v0, v0, v3

    if-nez v0, :cond_0

    iget v0, p2, LGb0;->i:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\'rlig\', \'liga\', \'clig\', \'calt\', \'locl\', \'ccmp\', \'mark\', \'mkmk\',\'kern\', \'hlig\', \'cala\', "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\'rlig\', \'liga\', \'clig\', \'calt\', \'locl\', \'ccmp\', \'mark\', \'mkmk\',\'kern\', \'liga\' 0, \'clig\' 0, \'dlig\' 0, \'hlig\' 0, \'cala\' 0, "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setFontFeatureSettings(Ljava/lang/String;)V

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "\'wght\' "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p2, LGb0;->f:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    iget-object p2, p2, LGb0;->h:Ljava/lang/String;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setFontVariationSettings(Ljava/lang/String;)Z

    return-void
.end method

.method public final u(Landroid/graphics/Paint;LGb0;)V
    .locals 11

    iget-object v0, p2, LGb0;->e:Ls92;

    iget-object v1, p2, LGb0;->h:Ljava/lang/String;

    sget-object v2, Ls92;->c:Ls92;

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v0, v2, :cond_1

    iget v0, p2, LGb0;->f:I

    const/16 v2, 0x226

    if-lt v0, v2, :cond_0

    goto :goto_0

    :cond_0
    move v0, v3

    goto :goto_1

    :cond_1
    :goto_0
    move v0, v4

    :goto_1
    iget v2, p2, LGb0;->c:I

    const/4 v5, 0x2

    if-ne v2, v5, :cond_2

    move v2, v4

    goto :goto_2

    :cond_2
    move v2, v3

    :goto_2
    if-eqz v0, :cond_3

    if-eqz v2, :cond_3

    const/4 v3, 0x3

    goto :goto_3

    :cond_3
    if-eqz v0, :cond_4

    move v3, v4

    goto :goto_3

    :cond_4
    if-eqz v2, :cond_5

    move v3, v5

    :cond_5
    :goto_3
    iget v0, p2, LGb0;->f:I

    iget-object v5, p2, LGb0;->b:Ljava/lang/String;

    iget-object v6, p0, Lcom/horcrux/svg/Y;->v:Landroid/content/res/AssetManager;

    if-eqz v5, :cond_6

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v7

    if-lez v7, :cond_6

    const-string v7, ".otf"

    const-string v8, "fonts/"

    invoke-static {v8, v5, v7}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const-string v9, ".ttf"

    invoke-static {v8, v5, v9}, Lvk;->n(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    new-instance v9, Landroid/graphics/Typeface$Builder;

    invoke-direct {v9, v6, v7}, Landroid/graphics/Typeface$Builder;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;)V

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v10, "\'wght\' "

    invoke-direct {v7, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v9, v7}, Landroid/graphics/Typeface$Builder;->setFontVariationSettings(Ljava/lang/String;)Landroid/graphics/Typeface$Builder;

    invoke-virtual {v9, v0}, Landroid/graphics/Typeface$Builder;->setWeight(I)Landroid/graphics/Typeface$Builder;

    invoke-virtual {v9, v2}, Landroid/graphics/Typeface$Builder;->setItalic(Z)Landroid/graphics/Typeface$Builder;

    invoke-virtual {v9}, Landroid/graphics/Typeface$Builder;->build()Landroid/graphics/Typeface;

    move-result-object v7

    if-nez v7, :cond_7

    new-instance v7, Landroid/graphics/Typeface$Builder;

    invoke-direct {v7, v6, v8}, Landroid/graphics/Typeface$Builder;-><init>(Landroid/content/res/AssetManager;Ljava/lang/String;)V

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v8, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v7, v1}, Landroid/graphics/Typeface$Builder;->setFontVariationSettings(Ljava/lang/String;)Landroid/graphics/Typeface$Builder;

    invoke-virtual {v7, v0}, Landroid/graphics/Typeface$Builder;->setWeight(I)Landroid/graphics/Typeface$Builder;

    invoke-virtual {v7, v2}, Landroid/graphics/Typeface$Builder;->setItalic(Z)Landroid/graphics/Typeface$Builder;

    invoke-virtual {v7}, Landroid/graphics/Typeface$Builder;->build()Landroid/graphics/Typeface;

    move-result-object v7

    goto :goto_4

    :cond_6
    const/4 v7, 0x0

    :cond_7
    :goto_4
    if-nez v7, :cond_9

    :try_start_0
    sget-object v1, LxZ1;->d:LxZ1;

    if-nez v1, :cond_8

    new-instance v1, LxZ1;

    sget-object v8, Lxz1;->e:Lxz1;

    const/16 v9, 0x19

    invoke-direct {v1, v8, v9}, LxZ1;-><init>(Ljava/lang/Object;I)V

    sput-object v1, LxZ1;->d:LxZ1;

    :cond_8
    const-string v8, "fontFamilyName"

    invoke-static {v5, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v8, "assetManager"

    invoke-static {v6, v8}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v1, LxZ1;->b:Ljava/lang/Object;

    check-cast v1, Lxz1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v8, Lwz1;

    const/4 v9, -0x1

    invoke-direct {v8, v3, v9}, Lwz1;-><init>(II)V

    invoke-virtual {v1, v5, v8, v6}, Lxz1;->a(Ljava/lang/String;Lwz1;Landroid/content/res/AssetManager;)Landroid/graphics/Typeface;

    move-result-object v7
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_9
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1c

    if-lt v1, v3, :cond_a

    invoke-static {v7, v0, v2}, LFo1;->d(Landroid/graphics/Typeface;IZ)Landroid/graphics/Typeface;

    move-result-object v7

    :cond_a
    invoke-virtual {p1, v4}, Landroid/graphics/Paint;->setLinearText(Z)V

    invoke-virtual {p1, v4}, Landroid/graphics/Paint;->setSubpixelText(Z)V

    invoke-virtual {p1, v7}, Landroid/graphics/Paint;->setTypeface(Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    iget-wide v0, p2, LGb0;->a:D

    iget p2, p0, Lcom/horcrux/svg/VirtualView;->mScale:F

    float-to-double v2, p2

    mul-double/2addr v0, v2

    double-to-float p2, v0

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setTextSize(F)V

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setLetterSpacing(F)V

    return-void
.end method

.method public final v(Landroid/graphics/Canvas;Landroid/graphics/Paint;)V
    .locals 11

    invoke-virtual {p0}, Lcom/horcrux/svg/g;->m()LPh0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/horcrux/svg/Z;->o()V

    iget-object v1, v0, LPh0;->r:LGb0;

    new-instance v2, Landroid/text/TextPaint;

    invoke-direct {v2, p2}, Landroid/text/TextPaint;-><init>(Landroid/graphics/Paint;)V

    invoke-virtual {p0, v2, v1}, Lcom/horcrux/svg/Y;->u(Landroid/graphics/Paint;LGb0;)V

    invoke-virtual {p0, v2, v1}, Lcom/horcrux/svg/Y;->t(Landroid/graphics/Paint;LGb0;)V

    iget-wide v8, v0, LPh0;->q:D

    iget p2, v1, LGb0;->j:I

    invoke-static {p2}, LLz;->A(I)I

    move-result p2

    const/4 v1, 0x1

    if-eq p2, v1, :cond_1

    const/4 v3, 0x2

    if-eq p2, v3, :cond_0

    sget-object p2, Landroid/text/Layout$Alignment;->ALIGN_NORMAL:Landroid/text/Layout$Alignment;

    goto :goto_0

    :cond_0
    sget-object p2, Landroid/text/Layout$Alignment;->ALIGN_OPPOSITE:Landroid/text/Layout$Alignment;

    goto :goto_0

    :cond_1
    sget-object p2, Landroid/text/Layout$Alignment;->ALIGN_CENTER:Landroid/text/Layout$Alignment;

    :goto_0
    new-instance v10, Landroid/text/SpannableString;

    iget-object v3, p0, Lcom/horcrux/svg/Y;->r:Ljava/lang/String;

    invoke-direct {v10, v3}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    iget-object v3, p0, Lcom/horcrux/svg/Z;->f:LCK1;

    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    move-result v4

    int-to-double v4, v4

    iget v6, p0, Lcom/horcrux/svg/VirtualView;->mScale:F

    float-to-double v6, v6

    invoke-static/range {v3 .. v9}, LeM;->F(LCK1;DDD)D

    move-result-wide v3

    double-to-int v3, v3

    invoke-virtual {v10}, Landroid/text/SpannableString;->length()I

    move-result v4

    const/4 v5, 0x0

    invoke-static {v10, v5, v4, v2, v3}, Landroid/text/StaticLayout$Builder;->obtain(Ljava/lang/CharSequence;IILandroid/text/TextPaint;I)Landroid/text/StaticLayout$Builder;

    move-result-object v2

    invoke-virtual {v2, p2}, Landroid/text/StaticLayout$Builder;->setAlignment(Landroid/text/Layout$Alignment;)Landroid/text/StaticLayout$Builder;

    move-result-object p2

    const/4 v2, 0x0

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-virtual {p2, v2, v3}, Landroid/text/StaticLayout$Builder;->setLineSpacing(FF)Landroid/text/StaticLayout$Builder;

    move-result-object p2

    invoke-virtual {p2, v1}, Landroid/text/StaticLayout$Builder;->setIncludePad(Z)Landroid/text/StaticLayout$Builder;

    move-result-object p2

    invoke-virtual {p2, v1}, Landroid/text/StaticLayout$Builder;->setBreakStrategy(I)Landroid/text/StaticLayout$Builder;

    move-result-object p2

    invoke-virtual {p2, v1}, Landroid/text/StaticLayout$Builder;->setHyphenationFrequency(I)Landroid/text/StaticLayout$Builder;

    move-result-object p2

    invoke-virtual {p2}, Landroid/text/StaticLayout$Builder;->build()Landroid/text/StaticLayout;

    move-result-object p2

    invoke-virtual {p2, v5}, Landroid/text/Layout;->getLineAscent(I)I

    move-result v1

    const-wide/16 v2, 0x0

    invoke-virtual {v0, v2, v3}, LPh0;->c(D)D

    move-result-wide v2

    double-to-float v2, v2

    invoke-virtual {v0}, LPh0;->d()D

    move-result-wide v3

    int-to-double v0, v1

    add-double/2addr v3, v0

    double-to-float v0, v3

    invoke-virtual {p0}, Lcom/horcrux/svg/g;->n()V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    invoke-virtual {p1, v2, v0}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {p2, p1}, Landroid/text/Layout;->draw(Landroid/graphics/Canvas;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    return-void
.end method
