.class public final LT50;
.super LK70;
.source "SourceFile"


# instance fields
.field public c:Ljava/lang/String;

.field public d:LN70;

.field public e:Lcom/facebook/react/bridge/ReadableArray;


# virtual methods
.method public final i(Ljava/util/HashMap;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 24

    move-object/from16 v0, p0

    iget-object v1, v0, LT50;->c:Ljava/lang/String;

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    invoke-static {v2, v3, v1}, LK70;->k(Ljava/util/HashMap;Landroid/graphics/Bitmap;Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v1

    new-instance v2, Landroid/graphics/ColorMatrix;

    invoke-direct {v2}, Landroid/graphics/ColorMatrix;-><init>()V

    iget-object v3, v0, LT50;->d:LN70;

    invoke-virtual {v3}, Ljava/lang/Enum;->ordinal()I

    move-result v3

    const/4 v4, 0x4

    const/16 v5, 0x14

    const/4 v6, 0x0

    const/4 v7, 0x1

    if-eqz v3, :cond_5

    if-eq v3, v7, :cond_3

    const/4 v8, 0x3

    const/4 v9, 0x2

    if-eq v3, v9, :cond_1

    if-eq v3, v8, :cond_0

    goto/16 :goto_3

    :cond_0
    new-array v3, v5, [F

    fill-array-data v3, :array_0

    invoke-virtual {v2, v3}, Landroid/graphics/ColorMatrix;->set([F)V

    goto/16 :goto_3

    :cond_1
    iget-object v3, v0, LT50;->e:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v3}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v3

    if-eq v3, v7, :cond_2

    goto/16 :goto_0

    :cond_2
    iget-object v3, v0, LT50;->e:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v3, v6}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v10

    double-to-float v3, v10

    float-to-double v10, v3

    const-wide v12, 0x400921fb54442d18L    # Math.PI

    mul-double/2addr v10, v12

    const-wide v12, 0x4066800000000000L    # 180.0

    div-double/2addr v10, v12

    invoke-static {v10, v11}, Ljava/lang/Math;->cos(D)D

    move-result-wide v12

    double-to-float v3, v12

    invoke-static {v10, v11}, Ljava/lang/Math;->sin(D)D

    move-result-wide v10

    double-to-float v10, v10

    const v11, 0x3f4978d5    # 0.787f

    mul-float v12, v3, v11

    const v13, 0x3e5a1cac    # 0.213f

    add-float/2addr v12, v13

    mul-float v14, v10, v13

    sub-float/2addr v12, v14

    const v14, 0x3f370a3d    # 0.715f

    mul-float v15, v3, v14

    sub-float v15, v14, v15

    mul-float v16, v10, v14

    sub-float v17, v15, v16

    const v18, 0x3d9374bc    # 0.072f

    mul-float v19, v3, v18

    sub-float v19, v18, v19

    const v20, 0x3f6d9168    # 0.928f

    mul-float v21, v10, v20

    add-float v21, v21, v19

    mul-float v22, v3, v13

    sub-float v13, v13, v22

    const v22, 0x3e126e98    # 0.143f

    mul-float v22, v22, v10

    add-float v22, v22, v13

    const v23, 0x3e91eb85    # 0.285f

    mul-float v23, v23, v3

    add-float v23, v23, v14

    const v14, 0x3e0f5c29    # 0.14f

    mul-float/2addr v14, v10

    add-float v14, v14, v23

    const v23, 0x3e90e560    # 0.283f

    mul-float v23, v23, v10

    sub-float v19, v19, v23

    mul-float/2addr v11, v10

    sub-float/2addr v13, v11

    add-float v15, v15, v16

    mul-float v3, v3, v20

    add-float v3, v3, v18

    mul-float v10, v10, v18

    add-float/2addr v10, v3

    new-array v3, v5, [F

    aput v12, v3, v6

    aput v17, v3, v7

    aput v21, v3, v9

    const/4 v5, 0x0

    aput v5, v3, v8

    aput v5, v3, v4

    const/4 v4, 0x5

    aput v22, v3, v4

    const/4 v4, 0x6

    aput v14, v3, v4

    const/4 v4, 0x7

    aput v19, v3, v4

    const/16 v4, 0x8

    aput v5, v3, v4

    const/16 v4, 0x9

    aput v5, v3, v4

    const/16 v4, 0xa

    aput v13, v3, v4

    const/16 v4, 0xb

    aput v15, v3, v4

    const/16 v4, 0xc

    aput v10, v3, v4

    const/16 v4, 0xd

    aput v5, v3, v4

    const/16 v4, 0xe

    aput v5, v3, v4

    const/16 v4, 0xf

    aput v5, v3, v4

    const/16 v4, 0x10

    aput v5, v3, v4

    const/16 v4, 0x11

    aput v5, v3, v4

    const/high16 v4, 0x3f800000    # 1.0f

    const/16 v6, 0x12

    aput v4, v3, v6

    const/16 v4, 0x13

    aput v5, v3, v4

    invoke-virtual {v2, v3}, Landroid/graphics/ColorMatrix;->set([F)V

    goto :goto_3

    :cond_3
    iget-object v3, v0, LT50;->e:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v3}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v3

    if-eq v3, v7, :cond_4

    goto :goto_0

    :cond_4
    iget-object v3, v0, LT50;->e:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v3, v6}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v3

    double-to-float v3, v3

    invoke-virtual {v2, v3}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    goto :goto_3

    :cond_5
    iget-object v3, v0, LT50;->e:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v3}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v3

    if-ge v3, v5, :cond_6

    :goto_0
    return-object v1

    :cond_6
    iget-object v3, v0, LT50;->e:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v3}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v3

    new-array v3, v3, [F

    :goto_1
    iget-object v5, v0, LT50;->e:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v5}, Lcom/facebook/react/bridge/ReadableArray;->size()I

    move-result v5

    if-ge v6, v5, :cond_8

    iget-object v5, v0, LT50;->e:Lcom/facebook/react/bridge/ReadableArray;

    invoke-interface {v5, v6}, Lcom/facebook/react/bridge/ReadableArray;->getDouble(I)D

    move-result-wide v8

    double-to-float v5, v8

    rem-int/lit8 v8, v6, 0x5

    if-ne v8, v4, :cond_7

    const/16 v8, 0xff

    goto :goto_2

    :cond_7
    move v8, v7

    :goto_2
    int-to-float v8, v8

    mul-float/2addr v5, v8

    aput v5, v3, v6

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_8
    invoke-virtual {v2, v3}, Landroid/graphics/ColorMatrix;->set([F)V

    :goto_3
    invoke-static {v2, v1}, Lcom/horcrux/svg/FilterUtils;->getBitmapWithColorMatrix(Landroid/graphics/ColorMatrix;Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v1

    return-object v1

    :array_0
    .array-data 4
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x0
        0x3e59999a    # 0.2125f
        0x3f372474    # 0.7154f
        0x3d93a92a    # 0.0721f
        0x0
        0x0
    .end array-data
.end method
