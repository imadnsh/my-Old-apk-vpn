.class public final LDA1;
.super Landroid/view/ViewOutlineProvider;
.source "SourceFile"


# instance fields
.field public final synthetic a:I

.field public final synthetic b:F

.field public final synthetic c:F

.field public final synthetic d:F

.field public final synthetic e:F


# direct methods
.method public synthetic constructor <init>(FFFFI)V
    .locals 0

    iput p5, p0, LDA1;->a:I

    iput p1, p0, LDA1;->b:F

    iput p2, p0, LDA1;->c:F

    iput p3, p0, LDA1;->d:F

    iput p4, p0, LDA1;->e:F

    invoke-direct {p0}, Landroid/view/ViewOutlineProvider;-><init>()V

    return-void
.end method


# virtual methods
.method public final getOutline(Landroid/view/View;Landroid/graphics/Outline;)V
    .locals 26

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    iget v3, v0, LDA1;->a:I

    const/16 v4, 0x1e

    const/4 v8, 0x4

    const/4 v9, 0x3

    const/4 v10, 0x2

    const/4 v11, 0x1

    const/4 v12, 0x0

    const/16 v13, 0x8

    iget v14, v0, LDA1;->e:F

    iget v15, v0, LDA1;->d:F

    const/16 v16, 0x7

    iget v5, v0, LDA1;->c:F

    const/16 v17, 0x6

    iget v6, v0, LDA1;->b:F

    const/16 v18, 0x5

    const-string v7, "view"

    packed-switch v3, :pswitch_data_0

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v19, Landroid/graphics/Path;

    invoke-direct/range {v19 .. v19}, Landroid/graphics/Path;-><init>()V

    new-array v3, v13, [F

    aput v6, v3, v12

    aput v6, v3, v11

    aput v5, v3, v10

    aput v5, v3, v9

    aput v15, v3, v8

    aput v15, v3, v18

    aput v14, v3, v17

    aput v14, v3, v16

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v1, v1

    sget-object v25, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    const/16 v20, 0x0

    const/16 v21, 0x0

    move/from16 v23, v1

    move-object/from16 v24, v3

    move/from16 v22, v5

    invoke-virtual/range {v19 .. v25}, Landroid/graphics/Path;->addRoundRect(FFFF[FLandroid/graphics/Path$Direction;)V

    move-object/from16 v1, v19

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v3, v4, :cond_0

    if-eqz v2, :cond_1

    invoke-static {v2, v1}, LS2;->p(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    goto :goto_0

    :cond_0
    if-eqz v2, :cond_1

    invoke-virtual {v2, v1}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    :cond_1
    :goto_0
    return-void

    :pswitch_0
    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move v3, v5

    new-instance v5, Landroid/graphics/Path;

    invoke-direct {v5}, Landroid/graphics/Path;-><init>()V

    move/from16 v19, v10

    new-array v10, v13, [F

    aput v6, v10, v12

    aput v6, v10, v11

    aput v3, v10, v19

    aput v3, v10, v9

    aput v15, v10, v8

    aput v15, v10, v18

    aput v14, v10, v17

    aput v14, v10, v16

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v3

    int-to-float v8, v3

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v9, v1

    sget-object v11, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    const/4 v6, 0x0

    const/4 v7, 0x0

    invoke-virtual/range {v5 .. v11}, Landroid/graphics/Path;->addRoundRect(FFFF[FLandroid/graphics/Path$Direction;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v1, v4, :cond_2

    if-eqz v2, :cond_3

    invoke-static {v2, v5}, LS2;->p(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    goto :goto_1

    :cond_2
    if-eqz v2, :cond_3

    invoke-virtual {v2, v5}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    :cond_3
    :goto_1
    return-void

    :pswitch_1
    move v3, v5

    move/from16 v19, v10

    invoke-static {v1, v7}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move v5, v6

    new-instance v6, Landroid/graphics/Path;

    invoke-direct {v6}, Landroid/graphics/Path;-><init>()V

    new-array v7, v13, [F

    aput v5, v7, v12

    aput v5, v7, v11

    aput v3, v7, v19

    aput v3, v7, v9

    aput v15, v7, v8

    aput v15, v7, v18

    aput v14, v7, v17

    aput v14, v7, v16

    invoke-virtual {v1}, Landroid/view/View;->getWidth()I

    move-result v3

    int-to-float v9, v3

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    int-to-float v10, v1

    sget-object v12, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    move-object v11, v7

    const/4 v7, 0x0

    const/4 v8, 0x0

    invoke-virtual/range {v6 .. v12}, Landroid/graphics/Path;->addRoundRect(FFFF[FLandroid/graphics/Path$Direction;)V

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v1, v4, :cond_4

    if-eqz v2, :cond_5

    invoke-static {v2, v6}, LS2;->p(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    goto :goto_2

    :cond_4
    if-eqz v2, :cond_5

    invoke-virtual {v2, v6}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    :cond_5
    :goto_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
