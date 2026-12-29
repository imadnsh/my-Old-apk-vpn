.class public final Lcom/horcrux/svg/p;
.super Lcom/horcrux/svg/RenderableView;
.source "SourceFile"


# instance fields
.field public a:LCK1;

.field public b:LCK1;

.field public c:LCK1;

.field public d:LCK1;

.field public e:LCK1;

.field public f:LCK1;


# virtual methods
.method public final getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 19

    move-object/from16 v0, p0

    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iget-object v2, v0, Lcom/horcrux/svg/p;->a:LCK1;

    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v9

    iget-object v2, v0, Lcom/horcrux/svg/p;->b:LCK1;

    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v11

    iget-object v2, v0, Lcom/horcrux/svg/p;->c:LCK1;

    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v13

    iget-object v2, v0, Lcom/horcrux/svg/p;->d:LCK1;

    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v15

    iget-object v2, v0, Lcom/horcrux/svg/p;->e:LCK1;

    if-nez v2, :cond_1

    iget-object v3, v0, Lcom/horcrux/svg/p;->f:LCK1;

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_0
    double-to-float v2, v9

    double-to-float v3, v11

    add-double v4, v9, v13

    double-to-float v4, v4

    add-double v5, v11, v15

    double-to-float v5, v5

    sget-object v6, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Path;->addRect(FFFFLandroid/graphics/Path$Direction;)V

    invoke-virtual {v1}, Landroid/graphics/Path;->close()V

    goto :goto_3

    :cond_1
    :goto_0
    if-nez v2, :cond_2

    iget-object v2, v0, Lcom/horcrux/svg/p;->f:LCK1;

    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v2

    :goto_1
    move-wide v4, v2

    goto :goto_2

    :cond_2
    iget-object v3, v0, Lcom/horcrux/svg/p;->f:LCK1;

    if-nez v3, :cond_3

    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v2

    goto :goto_1

    :cond_3
    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v2

    iget-object v4, v0, Lcom/horcrux/svg/p;->f:LCK1;

    invoke-virtual {v0, v4}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v4

    :goto_2
    const-wide/high16 v6, 0x4000000000000000L    # 2.0

    div-double v17, v13, v6

    cmpl-double v8, v2, v17

    if-lez v8, :cond_4

    move-wide/from16 v2, v17

    :cond_4
    div-double v6, v15, v6

    cmpl-double v8, v4, v6

    if-lez v8, :cond_5

    move-wide v4, v6

    :cond_5
    double-to-float v6, v9

    double-to-float v7, v11

    move v8, v6

    move/from16 v17, v7

    add-double v6, v9, v13

    double-to-float v6, v6

    move/from16 v18, v6

    add-double v6, v11, v15

    double-to-float v6, v6

    double-to-float v2, v2

    double-to-float v7, v4

    move v5, v6

    move v6, v2

    move v2, v8

    sget-object v8, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    move/from16 v3, v17

    move/from16 v4, v18

    invoke-virtual/range {v1 .. v8}, Landroid/graphics/Path;->addRoundRect(FFFFFFLandroid/graphics/Path$Direction;)V

    :goto_3
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v3, Lom1;

    new-instance v4, LHp1;

    invoke-direct {v4, v9, v10, v11, v12}, LHp1;-><init>(DD)V

    filled-new-array {v4}, [LHp1;

    move-result-object v4

    const/4 v5, 0x3

    invoke-direct {v3, v5, v4}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v3, Lom1;

    new-instance v4, LHp1;

    add-double/2addr v13, v9

    invoke-direct {v4, v13, v14, v11, v12}, LHp1;-><init>(DD)V

    filled-new-array {v4}, [LHp1;

    move-result-object v4

    const/4 v5, 0x4

    invoke-direct {v3, v5, v4}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v3, Lom1;

    new-instance v4, LHp1;

    add-double v6, v11, v15

    invoke-direct {v4, v13, v14, v6, v7}, LHp1;-><init>(DD)V

    filled-new-array {v4}, [LHp1;

    move-result-object v4

    invoke-direct {v3, v5, v4}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v3, Lom1;

    new-instance v4, LHp1;

    invoke-direct {v4, v9, v10, v6, v7}, LHp1;-><init>(DD)V

    filled-new-array {v4}, [LHp1;

    move-result-object v4

    invoke-direct {v3, v5, v4}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v2, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v3, Lom1;

    new-instance v4, LHp1;

    invoke-direct {v4, v9, v10, v11, v12}, LHp1;-><init>(DD)V

    filled-new-array {v4}, [LHp1;

    move-result-object v4

    invoke-direct {v3, v5, v4}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v1
.end method
