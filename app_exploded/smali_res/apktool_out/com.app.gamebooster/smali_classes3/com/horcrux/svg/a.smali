.class public final Lcom/horcrux/svg/a;
.super Lcom/horcrux/svg/RenderableView;
.source "SourceFile"


# instance fields
.field public a:LCK1;

.field public b:LCK1;

.field public c:LCK1;


# virtual methods
.method public final getPath(Landroid/graphics/Canvas;Landroid/graphics/Paint;)Landroid/graphics/Path;
    .locals 16

    move-object/from16 v0, p0

    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iget-object v2, v0, Lcom/horcrux/svg/a;->a:LCK1;

    invoke-virtual {v0, v2}, Lcom/horcrux/svg/VirtualView;->relativeOnWidth(LCK1;)D

    move-result-wide v2

    iget-object v4, v0, Lcom/horcrux/svg/a;->b:LCK1;

    invoke-virtual {v0, v4}, Lcom/horcrux/svg/VirtualView;->relativeOnHeight(LCK1;)D

    move-result-wide v4

    iget-object v6, v0, Lcom/horcrux/svg/a;->c:LCK1;

    invoke-virtual {v0, v6}, Lcom/horcrux/svg/VirtualView;->relativeOnOther(LCK1;)D

    move-result-wide v6

    double-to-float v8, v2

    double-to-float v9, v4

    double-to-float v10, v6

    sget-object v11, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v1, v8, v9, v10, v11}, Landroid/graphics/Path;->addCircle(FFFLandroid/graphics/Path$Direction;)V

    new-instance v8, Ljava/util/ArrayList;

    invoke-direct {v8}, Ljava/util/ArrayList;-><init>()V

    iput-object v8, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v9, Lom1;

    new-instance v10, LHp1;

    sub-double v11, v4, v6

    invoke-direct {v10, v2, v3, v11, v12}, LHp1;-><init>(DD)V

    filled-new-array {v10}, [LHp1;

    move-result-object v10

    const/4 v13, 0x3

    invoke-direct {v9, v13, v10}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v8, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v9, Lom1;

    new-instance v10, LHp1;

    invoke-direct {v10, v2, v3, v11, v12}, LHp1;-><init>(DD)V

    new-instance v13, LHp1;

    add-double v14, v2, v6

    invoke-direct {v13, v14, v15, v4, v5}, LHp1;-><init>(DD)V

    filled-new-array {v10, v13}, [LHp1;

    move-result-object v10

    const/4 v13, 0x4

    invoke-direct {v9, v13, v10}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v8, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v9, Lom1;

    new-instance v10, LHp1;

    invoke-direct {v10, v14, v15, v4, v5}, LHp1;-><init>(DD)V

    new-instance v14, LHp1;

    move-wide/from16 p1, v6

    add-double v6, v4, p1

    invoke-direct {v14, v2, v3, v6, v7}, LHp1;-><init>(DD)V

    filled-new-array {v10, v14}, [LHp1;

    move-result-object v10

    invoke-direct {v9, v13, v10}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v8, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v9, Lom1;

    new-instance v10, LHp1;

    invoke-direct {v10, v2, v3, v6, v7}, LHp1;-><init>(DD)V

    new-instance v6, LHp1;

    sub-double v14, v2, p1

    invoke-direct {v6, v14, v15, v4, v5}, LHp1;-><init>(DD)V

    filled-new-array {v10, v6}, [LHp1;

    move-result-object v6

    invoke-direct {v9, v13, v6}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v8, v9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v6, v0, Lcom/horcrux/svg/VirtualView;->elements:Ljava/util/ArrayList;

    new-instance v7, Lom1;

    new-instance v8, LHp1;

    invoke-direct {v8, v14, v15, v4, v5}, LHp1;-><init>(DD)V

    new-instance v4, LHp1;

    invoke-direct {v4, v2, v3, v11, v12}, LHp1;-><init>(DD)V

    filled-new-array {v8, v4}, [LHp1;

    move-result-object v2

    invoke-direct {v7, v13, v2}, Lom1;-><init>(I[LHp1;)V

    invoke-virtual {v6, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-object v1
.end method
