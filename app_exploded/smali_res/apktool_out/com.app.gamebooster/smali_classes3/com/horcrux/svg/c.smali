.class public final Lcom/horcrux/svg/c;
.super Lcom/horcrux/svg/RenderableView;
.source "SourceFile"


# instance fields
.field public a:LCK1;

.field public b:LCK1;

.field public c:LCK1;

.field public d:LCK1;


# virtual methods
.method public final getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 20

    move-object/from16 v0, p0

    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iget-object v2, v0, Lcom/horcrux/svg/c;->a:LCK1;

    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v2

    iget-object v4, v0, Lcom/horcrux/svg/c;->b:LCK1;

    invoke-virtual {v0, v4}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v4

    iget-object v6, v0, Lcom/horcrux/svg/c;->c:LCK1;

    invoke-virtual {v0, v6}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v6

    iget-object v8, v0, Lcom/horcrux/svg/c;->d:LCK1;

    invoke-virtual {v0, v8}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v8

    new-instance v10, Landroid/graphics/RectF;

    sub-double v11, v2, v6

    double-to-float v13, v11

    sub-double v14, v4, v8

    move-wide/from16 p1, v6

    double-to-float v6, v14

    move-wide/from16 v16, v8

    add-double v7, v2, p1

    double-to-float v9, v7

    move-wide/from16 p1, v11

    add-double v11, v4, v16

    move-wide/from16 v16, v4

    double-to-float v4, v11

    invoke-direct {v10, v13, v6, v9, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    sget-object v4, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v1, v10, v4}, Landroid/graphics/Path;->addOval(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    iput-object v4, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v5, Lom1;

    new-instance v6, LHp1;

    invoke-direct {v6, v2, v3, v14, v15}, LHp1;-><init>(DD)V

    filled-new-array {v6}, [LHp1;

    move-result-object v6

    const/4 v9, 0x3

    invoke-direct {v5, v9, v6}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v5, Lom1;

    new-instance v6, LHp1;

    invoke-direct {v6, v2, v3, v14, v15}, LHp1;-><init>(DD)V

    new-instance v9, LHp1;

    move-wide/from16 v18, v14

    move-wide/from16 v13, v16

    invoke-direct {v9, v7, v8, v13, v14}, LHp1;-><init>(DD)V

    filled-new-array {v6, v9}, [LHp1;

    move-result-object v6

    const/4 v9, 0x4

    invoke-direct {v5, v9, v6}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v5, Lom1;

    new-instance v6, LHp1;

    invoke-direct {v6, v7, v8, v13, v14}, LHp1;-><init>(DD)V

    new-instance v7, LHp1;

    invoke-direct {v7, v2, v3, v11, v12}, LHp1;-><init>(DD)V

    filled-new-array {v6, v7}, [LHp1;

    move-result-object v6

    invoke-direct {v5, v9, v6}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v5, Lom1;

    new-instance v6, LHp1;

    invoke-direct {v6, v2, v3, v11, v12}, LHp1;-><init>(DD)V

    new-instance v7, LHp1;

    move-wide/from16 v10, p1

    invoke-direct {v7, v10, v11, v13, v14}, LHp1;-><init>(DD)V

    filled-new-array {v6, v7}, [LHp1;

    move-result-object v6

    invoke-direct {v5, v9, v6}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v5, Lom1;

    new-instance v6, LHp1;

    invoke-direct {v6, v10, v11, v13, v14}, LHp1;-><init>(DD)V

    new-instance v7, LHp1;

    move-wide/from16 v10, v18

    invoke-direct {v7, v2, v3, v10, v11}, LHp1;-><init>(DD)V

    filled-new-array {v6, v7}, [LHp1;

    move-result-object v2

    invoke-direct {v5, v9, v2}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v1
.end method
