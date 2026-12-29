.class public final Lcom/adapty/ui/internal/utils/StackBlurWorker;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0008\n\u0002\u0008\u0006\n\u0002\u0010\u000b\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0004\n\u0002\u0010\u0015\n\u0002\u0008\u0008\u0008\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001d\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\n\u0010\u000bJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\r\u001a\u00020\u000c2\u0006\u0010\u000e\u001a\u00020\u0002\u00a2\u0006\u0004\u0008\u0010\u0010\u0011R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0003\u0010\u0012R\u0016\u0010\u0004\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0004\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\u0008\u0013\u0010\u0012R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0015\u0010\u0016R\u0016\u0010\u0017\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0017\u0010\u0016R\u0016\u0010\u0018\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0018\u0010\u0016R\u0016\u0010\u0019\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u0019\u0010\u0016R\u0016\u0010\u001a\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001a\u0010\u0016R\u0016\u0010\u001b\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\u0008\u001b\u0010\u0016\u00a8\u0006\u001c"
    }
    d2 = {
        "Lcom/adapty/ui/internal/utils/StackBlurWorker;",
        "",
        "",
        "maxW",
        "maxH",
        "<init>",
        "(II)V",
        "w",
        "h",
        "",
        "fits",
        "(II)Z",
        "Landroid/graphics/Bitmap;",
        "bitmap",
        "radius",
        "LTi2;",
        "blur",
        "(Landroid/graphics/Bitmap;I)V",
        "I",
        "maxWh",
        "",
        "pixels",
        "[I",
        "r",
        "g",
        "b",
        "a",
        "vmin",
        "adapty-ui_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x8,
        0x0
    }
    xi = 0x30
.end annotation


# instance fields
.field private a:[I

.field private b:[I

.field private g:[I

.field private maxH:I

.field private maxW:I

.field private final maxWh:I

.field private pixels:[I

.field private r:[I

.field private vmin:[I


# direct methods
.method public constructor <init>(II)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->maxW:I

    iput p2, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->maxH:I

    mul-int v0, p1, p2

    iput v0, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->maxWh:I

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->r:[I

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->g:[I

    new-array v1, v0, [I

    iput-object v1, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->b:[I

    new-array v0, v0, [I

    iput-object v0, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->a:[I

    invoke-static {p1, p2}, Ljava/lang/Math;->max(II)I

    move-result p1

    new-array p1, p1, [I

    iput-object p1, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->vmin:[I

    return-void
.end method


# virtual methods
.method public final blur(Landroid/graphics/Bitmap;I)V
    .locals 38

    move-object/from16 v0, p0

    move/from16 v1, p2

    const-string v2, "bitmap"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v2, 0x1

    if-ge v1, v2, :cond_0

    return-void

    :cond_0
    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v6

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v10

    iget-object v4, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v5, 0x0

    move v9, v6

    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->getPixels([IIIIIII)V

    add-int/lit8 v3, v6, -0x1

    add-int/lit8 v4, v10, -0x1

    mul-int v5, v6, v10

    move v8, v7

    :goto_0
    const/16 v9, 0xff

    if-ge v8, v5, :cond_3

    iget-object v11, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    aget v12, v11, v8

    ushr-int/lit8 v13, v12, 0x18

    and-int/2addr v13, v9

    if-nez v13, :cond_1

    aput v7, v11, v8

    goto :goto_1

    :cond_1
    if-ge v13, v9, :cond_2

    shr-int/lit8 v14, v12, 0x10

    and-int/2addr v14, v9

    mul-int/2addr v14, v13

    div-int/2addr v14, v9

    shr-int/lit8 v15, v12, 0x8

    and-int/2addr v15, v9

    mul-int/2addr v15, v13

    div-int/2addr v15, v9

    and-int/lit16 v12, v12, 0xff

    mul-int/2addr v12, v13

    div-int/2addr v12, v9

    shl-int/lit8 v9, v13, 0x18

    shl-int/lit8 v13, v14, 0x10

    or-int/2addr v9, v13

    shl-int/lit8 v13, v15, 0x8

    or-int/2addr v9, v13

    or-int/2addr v9, v12

    aput v9, v11, v8

    :cond_2
    :goto_1
    add-int/lit8 v8, v8, 0x1

    goto :goto_0

    :cond_3
    add-int v8, v1, v1

    add-int/lit8 v11, v8, 0x1

    const/4 v12, 0x2

    add-int/2addr v8, v12

    shr-int/2addr v8, v2

    mul-int/2addr v8, v8

    mul-int/lit16 v13, v8, 0x100

    new-array v14, v13, [I

    move v15, v7

    :goto_2
    if-ge v15, v13, :cond_4

    div-int v16, v15, v8

    aput v16, v14, v15

    add-int/lit8 v15, v15, 0x1

    goto :goto_2

    :cond_4
    new-array v8, v11, [[I

    move v13, v7

    :goto_3
    if-ge v13, v11, :cond_5

    const/4 v15, 0x4

    new-array v15, v15, [I

    aput-object v15, v8, v13

    add-int/lit8 v13, v13, 0x1

    goto :goto_3

    :cond_5
    add-int/lit8 v13, v1, 0x1

    move v15, v7

    move/from16 v16, v15

    move/from16 v17, v16

    :goto_4
    const/16 v18, 0x3

    if-ge v15, v10, :cond_b

    move/from16 v19, v2

    neg-int v2, v1

    if-gt v2, v1, :cond_7

    move/from16 v20, v7

    move/from16 v21, v20

    move/from16 v22, v21

    move/from16 v23, v22

    move/from16 v24, v23

    move/from16 v25, v24

    move/from16 v26, v25

    move/from16 v27, v26

    move/from16 v28, v27

    move/from16 v29, v28

    move/from16 v30, v29

    move/from16 v31, v30

    move/from16 v32, v12

    :goto_5
    iget-object v12, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    invoke-static {v2, v7}, Ljava/lang/Math;->max(II)I

    move-result v9

    invoke-static {v3, v9}, Ljava/lang/Math;->min(II)I

    move-result v9

    add-int v9, v9, v16

    aget v9, v12, v9

    add-int v12, v2, v1

    aget-object v12, v8, v12

    move/from16 v33, v7

    shr-int/lit8 v7, v9, 0x10

    move-object/from16 v34, v8

    const/16 v8, 0xff

    and-int/2addr v7, v8

    aput v7, v12, v33

    shr-int/lit8 v7, v9, 0x8

    and-int/2addr v7, v8

    aput v7, v12, v19

    and-int/lit16 v7, v9, 0xff

    aput v7, v12, v32

    ushr-int/lit8 v7, v9, 0x18

    and-int/2addr v7, v8

    aput v7, v12, v18

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v7

    sub-int v7, v13, v7

    aget v8, v12, v33

    mul-int v9, v8, v7

    add-int v20, v9, v20

    aget v9, v12, v19

    mul-int v35, v9, v7

    add-int v21, v35, v21

    aget v35, v12, v32

    mul-int v36, v35, v7

    add-int v22, v36, v22

    aget v12, v12, v18

    mul-int/2addr v7, v12

    add-int v23, v7, v23

    if-lez v2, :cond_6

    add-int v28, v28, v8

    add-int v29, v29, v9

    add-int v30, v30, v35

    add-int v31, v31, v12

    goto :goto_6

    :cond_6
    add-int v24, v24, v8

    add-int v25, v25, v9

    add-int v26, v26, v35

    add-int v27, v27, v12

    :goto_6
    if-eq v2, v1, :cond_8

    add-int/lit8 v2, v2, 0x1

    move/from16 v7, v33

    move-object/from16 v8, v34

    const/16 v9, 0xff

    goto :goto_5

    :cond_7
    move/from16 v33, v7

    move-object/from16 v34, v8

    move/from16 v32, v12

    move/from16 v20, v33

    move/from16 v21, v20

    move/from16 v22, v21

    move/from16 v23, v22

    move/from16 v24, v23

    move/from16 v25, v24

    move/from16 v26, v25

    move/from16 v27, v26

    move/from16 v28, v27

    move/from16 v29, v28

    move/from16 v30, v29

    move/from16 v31, v30

    :cond_8
    move v7, v1

    move/from16 v2, v33

    :goto_7
    if-ge v2, v6, :cond_a

    iget-object v8, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->r:[I

    aget v9, v14, v20

    aput v9, v8, v16

    iget-object v8, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->g:[I

    aget v9, v14, v21

    aput v9, v8, v16

    iget-object v8, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->b:[I

    aget v9, v14, v22

    aput v9, v8, v16

    iget-object v8, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->a:[I

    aget v9, v14, v23

    aput v9, v8, v16

    sub-int v20, v20, v24

    sub-int v21, v21, v25

    sub-int v22, v22, v26

    sub-int v23, v23, v27

    sub-int v8, v7, v1

    add-int/2addr v8, v11

    rem-int/2addr v8, v11

    aget-object v8, v34, v8

    aget v9, v8, v33

    sub-int v24, v24, v9

    aget v9, v8, v19

    sub-int v25, v25, v9

    aget v9, v8, v32

    sub-int v26, v26, v9

    aget v9, v8, v18

    sub-int v27, v27, v9

    if-nez v15, :cond_9

    iget-object v9, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->vmin:[I

    add-int v12, v2, v1

    add-int/lit8 v12, v12, 0x1

    invoke-static {v12, v3}, Ljava/lang/Math;->min(II)I

    move-result v12

    aput v12, v9, v2

    :cond_9
    iget-object v9, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    iget-object v12, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->vmin:[I

    aget v12, v12, v2

    add-int v12, v17, v12

    aget v9, v9, v12

    shr-int/lit8 v12, v9, 0x10

    move/from16 v35, v2

    const/16 v2, 0xff

    and-int/2addr v12, v2

    aput v12, v8, v33

    move/from16 v36, v3

    shr-int/lit8 v3, v9, 0x8

    and-int/2addr v3, v2

    aput v3, v8, v19

    and-int/lit16 v2, v9, 0xff

    aput v2, v8, v32

    ushr-int/lit8 v9, v9, 0x18

    move/from16 v37, v2

    const/16 v2, 0xff

    and-int/2addr v9, v2

    aput v9, v8, v18

    add-int v28, v28, v12

    add-int v29, v29, v3

    add-int v30, v30, v37

    add-int v31, v31, v9

    add-int v20, v20, v28

    add-int v21, v21, v29

    add-int v22, v22, v30

    add-int v23, v23, v31

    add-int/lit8 v7, v7, 0x1

    rem-int/2addr v7, v11

    rem-int v2, v7, v11

    aget-object v2, v34, v2

    aget v3, v2, v33

    add-int v24, v24, v3

    aget v8, v2, v19

    add-int v25, v25, v8

    aget v9, v2, v32

    add-int v26, v26, v9

    aget v2, v2, v18

    add-int v27, v27, v2

    sub-int v28, v28, v3

    sub-int v29, v29, v8

    sub-int v30, v30, v9

    sub-int v31, v31, v2

    add-int/lit8 v16, v16, 0x1

    add-int/lit8 v2, v35, 0x1

    move/from16 v3, v36

    goto/16 :goto_7

    :cond_a
    move/from16 v36, v3

    add-int v17, v17, v6

    add-int/lit8 v15, v15, 0x1

    move/from16 v2, v19

    move/from16 v12, v32

    move/from16 v7, v33

    move-object/from16 v8, v34

    const/16 v9, 0xff

    goto/16 :goto_4

    :cond_b
    move/from16 v19, v2

    move/from16 v33, v7

    move-object/from16 v34, v8

    move/from16 v32, v12

    move/from16 v2, v33

    :goto_8
    if-ge v2, v6, :cond_12

    neg-int v3, v1

    mul-int v7, v3, v6

    move/from16 v26, v2

    if-gt v3, v1, :cond_e

    move/from16 v2, v33

    move v8, v2

    move v9, v8

    move v12, v9

    move v15, v12

    move/from16 v16, v15

    move/from16 v17, v16

    move/from16 v20, v17

    move/from16 v21, v20

    move/from16 v22, v21

    move/from16 v23, v22

    move/from16 v24, v23

    move/from16 v25, v24

    :goto_9
    invoke-static {v2, v7}, Ljava/lang/Math;->max(II)I

    move-result v27

    add-int v27, v27, v26

    add-int v28, v3, v1

    aget-object v28, v34, v28

    move/from16 v33, v2

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->r:[I

    aget v2, v2, v27

    aput v2, v28, v33

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->g:[I

    aget v2, v2, v27

    aput v2, v28, v19

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->b:[I

    aget v2, v2, v27

    aput v2, v28, v32

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->a:[I

    aget v2, v2, v27

    aput v2, v28, v18

    invoke-static {v3}, Ljava/lang/Math;->abs(I)I

    move-result v2

    sub-int v2, v13, v2

    move/from16 v29, v2

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->r:[I

    aget v2, v2, v27

    mul-int v2, v2, v29

    add-int/2addr v8, v2

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->g:[I

    aget v2, v2, v27

    mul-int v2, v2, v29

    add-int/2addr v9, v2

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->b:[I

    aget v2, v2, v27

    mul-int v2, v2, v29

    add-int/2addr v12, v2

    iget-object v2, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->a:[I

    aget v2, v2, v27

    mul-int v2, v2, v29

    add-int/2addr v15, v2

    if-lez v3, :cond_c

    const/16 v33, 0x0

    aget v2, v28, v33

    add-int v22, v22, v2

    aget v2, v28, v19

    add-int v23, v23, v2

    aget v2, v28, v32

    add-int v24, v24, v2

    aget v2, v28, v18

    add-int v25, v25, v2

    goto :goto_a

    :cond_c
    const/16 v33, 0x0

    aget v2, v28, v33

    add-int v16, v16, v2

    aget v2, v28, v19

    add-int v17, v17, v2

    aget v2, v28, v32

    add-int v20, v20, v2

    aget v2, v28, v18

    add-int v21, v21, v2

    :goto_a
    if-ge v3, v4, :cond_d

    add-int/2addr v7, v6

    :cond_d
    if-eq v3, v1, :cond_f

    add-int/lit8 v3, v3, 0x1

    const/4 v2, 0x0

    goto :goto_9

    :cond_e
    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v12, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v22, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    :cond_f
    move v7, v1

    move/from16 v3, v26

    const/4 v2, 0x0

    :goto_b
    if-ge v2, v10, :cond_11

    iget-object v1, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    aget v27, v14, v15

    shl-int/lit8 v27, v27, 0x18

    aget v28, v14, v8

    shl-int/lit8 v28, v28, 0x10

    or-int v27, v27, v28

    aget v28, v14, v9

    shl-int/lit8 v28, v28, 0x8

    or-int v27, v27, v28

    aget v28, v14, v12

    or-int v27, v27, v28

    aput v27, v1, v3

    sub-int v8, v8, v16

    sub-int v9, v9, v17

    sub-int v12, v12, v20

    sub-int v15, v15, v21

    sub-int v1, v7, p2

    add-int/2addr v1, v11

    rem-int/2addr v1, v11

    aget-object v1, v34, v1

    const/16 v33, 0x0

    aget v27, v1, v33

    sub-int v16, v16, v27

    aget v27, v1, v19

    sub-int v17, v17, v27

    aget v27, v1, v32

    sub-int v20, v20, v27

    aget v27, v1, v18

    sub-int v21, v21, v27

    move-object/from16 v27, v1

    if-nez v26, :cond_10

    iget-object v1, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->vmin:[I

    move-object/from16 v28, v1

    add-int v1, v2, v13

    invoke-static {v1, v4}, Ljava/lang/Math;->min(II)I

    move-result v1

    mul-int/2addr v1, v6

    aput v1, v28, v2

    :cond_10
    iget-object v1, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->vmin:[I

    aget v1, v1, v2

    add-int v1, v26, v1

    move/from16 v28, v1

    iget-object v1, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->r:[I

    aget v1, v1, v28

    const/16 v33, 0x0

    aput v1, v27, v33

    move/from16 v29, v1

    iget-object v1, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->g:[I

    aget v1, v1, v28

    aput v1, v27, v19

    move/from16 v30, v1

    iget-object v1, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->b:[I

    aget v1, v1, v28

    aput v1, v27, v32

    move/from16 v31, v1

    iget-object v1, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->a:[I

    aget v1, v1, v28

    aput v1, v27, v18

    add-int v22, v22, v29

    add-int v23, v23, v30

    add-int v24, v24, v31

    add-int v25, v25, v1

    add-int v8, v8, v22

    add-int v9, v9, v23

    add-int v12, v12, v24

    add-int v15, v15, v25

    add-int/lit8 v7, v7, 0x1

    rem-int/2addr v7, v11

    aget-object v1, v34, v7

    const/16 v33, 0x0

    aget v27, v1, v33

    add-int v16, v16, v27

    aget v28, v1, v19

    add-int v17, v17, v28

    aget v29, v1, v32

    add-int v20, v20, v29

    aget v1, v1, v18

    add-int v21, v21, v1

    sub-int v22, v22, v27

    sub-int v23, v23, v28

    sub-int v24, v24, v29

    sub-int v25, v25, v1

    add-int/2addr v3, v6

    add-int/lit8 v2, v2, 0x1

    move/from16 v1, p2

    goto/16 :goto_b

    :cond_11
    add-int/lit8 v2, v26, 0x1

    move/from16 v1, p2

    const/16 v33, 0x0

    goto/16 :goto_8

    :cond_12
    const/4 v2, 0x0

    :goto_c
    if-ge v2, v5, :cond_15

    iget-object v1, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    aget v3, v1, v2

    ushr-int/lit8 v4, v3, 0x18

    const/16 v8, 0xff

    and-int/2addr v4, v8

    if-nez v4, :cond_13

    const/16 v33, 0x0

    aput v33, v1, v2

    goto :goto_d

    :cond_13
    const/16 v33, 0x0

    if-ge v4, v8, :cond_14

    shr-int/lit8 v1, v3, 0x10

    and-int/2addr v1, v8

    mul-int/2addr v1, v8

    div-int/2addr v1, v4

    invoke-static {v8, v1}, Ljava/lang/Math;->min(II)I

    move-result v1

    shr-int/lit8 v7, v3, 0x8

    and-int/2addr v7, v8

    mul-int/2addr v7, v8

    div-int/2addr v7, v4

    invoke-static {v8, v7}, Ljava/lang/Math;->min(II)I

    move-result v7

    and-int/lit16 v3, v3, 0xff

    mul-int/2addr v3, v8

    div-int/2addr v3, v4

    invoke-static {v8, v3}, Ljava/lang/Math;->min(II)I

    move-result v3

    iget-object v9, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    shl-int/lit8 v4, v4, 0x18

    shl-int/lit8 v1, v1, 0x10

    or-int/2addr v1, v4

    shl-int/lit8 v4, v7, 0x8

    or-int/2addr v1, v4

    or-int/2addr v1, v3

    aput v1, v9, v2

    :cond_14
    :goto_d
    add-int/lit8 v2, v2, 0x1

    goto :goto_c

    :cond_15
    iget-object v4, v0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->pixels:[I

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v5, 0x0

    move v9, v6

    move-object/from16 v3, p1

    invoke-virtual/range {v3 .. v10}, Landroid/graphics/Bitmap;->setPixels([IIIIIII)V

    return-void
.end method

.method public final fits(II)Z
    .locals 1

    iget v0, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->maxW:I

    if-gt p1, v0, :cond_0

    iget v0, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->maxH:I

    if-gt p2, v0, :cond_0

    mul-int/2addr p1, p2

    iget p2, p0, Lcom/adapty/ui/internal/utils/StackBlurWorker;->maxWh:I

    if-gt p1, p2, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method
