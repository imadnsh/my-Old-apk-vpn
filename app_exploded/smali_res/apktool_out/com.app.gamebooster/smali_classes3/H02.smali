.class public abstract LH02;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Z

.field public static final b:LwB;

.field public static final c:LwB;

.field public static final d:Ltb0;

.field public static final e:Ljava/lang/Object;


# direct methods
.method static synthetic constructor <clinit>()V
    .locals 19

    new-instance v0, LzB;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, LwB;

    const/4 v2, 0x0

    const v3, -0x5da563b0

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LH02;->b:LwB;

    new-instance v0, LZ8;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, LZ8;-><init>(I)V

    new-instance v1, LwB;

    const v3, -0x56bfabc5

    invoke-direct {v1, v0, v2, v3}, LwB;-><init>(Ljava/lang/Object;ZI)V

    sput-object v1, LH02;->c:LwB;

    new-instance v4, Ltb0;

    const/16 v17, -0x1

    const/16 v18, -0x1

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const-wide/16 v9, 0x0

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    const-wide/16 v15, 0x0

    invoke-direct/range {v4 .. v18}, Ltb0;-><init>(DDDDDDII)V

    sput-object v4, LH02;->d:Ltb0;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, LH02;->e:Ljava/lang/Object;

    return-void
.end method

.method public static final A(LaU0;)LaU0;
    .locals 2

    iget-object p0, p0, LaU0;->o:Lk91;

    iget-object p0, p0, Lk91;->o:Landroidx/compose/ui/node/LayoutNode;

    :goto_0
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    iget-object v0, v0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    goto :goto_1

    :cond_0
    move-object v0, v1

    :goto_1
    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v1, v0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    :cond_1
    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->w()Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    iget-object p0, p0, Landroidx/compose/ui/node/LayoutNode;->i:Landroidx/compose/ui/node/LayoutNode;

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-virtual {p0}, Landroidx/compose/ui/node/LayoutNode;->getOuterCoordinator$ui()Lk91;

    move-result-object p0

    invoke-virtual {p0}, Lk91;->S0()LaU0;

    move-result-object p0

    invoke-static {p0}, Lbz0;->n(Ljava/lang/Object;)V

    return-object p0
.end method

.method public static final B(Landroid/view/View;)LUY;
    .locals 9

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, Lbz0;->n(Ljava/lang/Object;)V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1e

    if-lt v2, v3, :cond_3

    invoke-virtual {v0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v2

    if-eqz v2, :cond_2

    invoke-static {}, Lwt2;->a()I

    move-result v3

    invoke-static {}, Lwt2;->C()I

    move-result v4

    or-int/2addr v3, v4

    invoke-static {}, Lwt2;->q()I

    move-result v4

    or-int/2addr v3, v4

    invoke-static {}, Lwt2;->u()I

    move-result v4

    or-int/2addr v3, v4

    invoke-static {v2, v3}, Lwt2;->d(Landroid/view/WindowInsets;I)Landroid/graphics/Insets;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_0

    :cond_1
    new-instance v3, LUY;

    invoke-static {v2}, LxD;->y(Landroid/graphics/Insets;)I

    move-result v4

    int-to-float v4, v4

    invoke-static {v2}, LxD;->B(Landroid/graphics/Insets;)I

    move-result v5

    int-to-float v5, v5

    invoke-static {v2}, LxD;->D(Landroid/graphics/Insets;)I

    move-result v6

    int-to-float v6, v6

    invoke-static {v2}, LxD;->a(Landroid/graphics/Insets;)I

    move-result v2

    int-to-float v2, v2

    invoke-direct {v3, v4, v5, v6, v2}, LUY;-><init>(FFFF)V

    goto :goto_1

    :cond_2
    :goto_0
    move-object v3, v1

    goto :goto_1

    :cond_3
    invoke-virtual {v0}, Landroid/view/View;->getRootWindowInsets()Landroid/view/WindowInsets;

    move-result-object v2

    if-nez v2, :cond_4

    goto :goto_0

    :cond_4
    new-instance v3, LUY;

    invoke-virtual {v2}, Landroid/view/WindowInsets;->getSystemWindowInsetTop()I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v2}, Landroid/view/WindowInsets;->getSystemWindowInsetRight()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v2}, Landroid/view/WindowInsets;->getSystemWindowInsetBottom()I

    move-result v6

    invoke-virtual {v2}, Landroid/view/WindowInsets;->getStableInsetBottom()I

    move-result v7

    invoke-static {v6, v7}, Ljava/lang/Math;->min(II)I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {v2}, Landroid/view/WindowInsets;->getSystemWindowInsetLeft()I

    move-result v2

    int-to-float v2, v2

    invoke-direct {v3, v4, v5, v6, v2}, LUY;-><init>(FFFF)V

    :goto_1
    if-nez v3, :cond_5

    :goto_2
    return-object v1

    :cond_5
    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v0, v0

    new-instance v2, Landroid/graphics/Rect;

    invoke-direct {v2}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p0, v2}, Landroid/view/View;->getGlobalVisibleRect(Landroid/graphics/Rect;)Z

    new-instance v4, LUY;

    iget v5, v3, LUY;->a:F

    iget v6, v2, Landroid/graphics/Rect;->top:I

    int-to-float v6, v6

    sub-float/2addr v5, v6

    const/4 v6, 0x0

    invoke-static {v5, v6}, Ljava/lang/Math;->max(FF)F

    move-result v5

    iget v7, v2, Landroid/graphics/Rect;->left:I

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v8

    add-int/2addr v8, v7

    int-to-float v7, v8

    sub-float/2addr v7, v1

    invoke-static {v7, v6}, Ljava/lang/Math;->min(FF)F

    move-result v1

    iget v7, v3, LUY;->b:F

    add-float/2addr v1, v7

    invoke-static {v1, v6}, Ljava/lang/Math;->max(FF)F

    move-result v1

    iget v7, v2, Landroid/graphics/Rect;->top:I

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p0

    add-int/2addr p0, v7

    int-to-float p0, p0

    sub-float/2addr p0, v0

    invoke-static {p0, v6}, Ljava/lang/Math;->min(FF)F

    move-result p0

    iget v0, v3, LUY;->c:F

    add-float/2addr p0, v0

    invoke-static {p0, v6}, Ljava/lang/Math;->max(FF)F

    move-result p0

    iget v0, v3, LUY;->d:F

    iget v2, v2, Landroid/graphics/Rect;->left:I

    int-to-float v2, v2

    sub-float/2addr v0, v2

    invoke-static {v0, v6}, Ljava/lang/Math;->max(FF)F

    move-result v0

    invoke-direct {v4, v5, v1, p0, v0}, LUY;-><init>(FFFF)V

    return-object v4
.end method

.method public static C(Landroid/widget/EditText;)Z
    .locals 0

    invoke-virtual {p0}, Landroid/widget/TextView;->getInputType()I

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final D(Lkm1;FF)Z
    .locals 5

    const v0, 0x3ba3d70a    # 0.005f

    sub-float v1, p1, v0

    sub-float v2, p2, v0

    add-float/2addr p1, v0

    add-float/2addr p2, v0

    invoke-static {}, Lka;->a()Lia;

    move-result-object v0

    sget-object v3, Ljm1;->a:Ljm1;

    invoke-static {v1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-static {v2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_0

    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-eqz v4, :cond_1

    :cond_0
    const-string v4, "Invalid rectangle, make sure no value is NaN"

    invoke-static {v4}, Lka;->c(Ljava/lang/String;)V

    :cond_1
    iget-object v4, v0, Lia;->b:Landroid/graphics/RectF;

    if-nez v4, :cond_2

    new-instance v4, Landroid/graphics/RectF;

    invoke-direct {v4}, Landroid/graphics/RectF;-><init>()V

    iput-object v4, v0, Lia;->b:Landroid/graphics/RectF;

    :cond_2
    iget-object v4, v0, Lia;->b:Landroid/graphics/RectF;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v4, v1, v2, p1, p2}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object p1, v0, Lia;->a:Landroid/graphics/Path;

    iget-object p2, v0, Lia;->b:Landroid/graphics/RectF;

    invoke-static {p2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3}, Lka;->b(Ljm1;)Landroid/graphics/Path$Direction;

    move-result-object v1

    invoke-virtual {p1, p2, v1}, Landroid/graphics/Path;->addRect(Landroid/graphics/RectF;Landroid/graphics/Path$Direction;)V

    invoke-static {}, Lka;->a()Lia;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p1, p0, v0, p2}, Lia;->f(Lkm1;Lkm1;I)Z

    iget-object p0, p1, Lia;->a:Landroid/graphics/Path;

    invoke-virtual {p0}, Landroid/graphics/Path;->isEmpty()Z

    move-result p0

    invoke-virtual {p1}, Lia;->g()V

    invoke-virtual {v0}, Lia;->g()V

    xor-int/2addr p0, p2

    return p0
.end method

.method public static final E(FFFFJ)Z
    .locals 2

    sub-float/2addr p0, p2

    sub-float/2addr p1, p3

    const/16 p2, 0x20

    shr-long p2, p4, p2

    long-to-int p2, p2

    invoke-static {p2}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p2

    const-wide v0, 0xffffffffL

    and-long p3, p4, v0

    long-to-int p3, p3

    invoke-static {p3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result p3

    mul-float/2addr p0, p0

    mul-float/2addr p2, p2

    div-float/2addr p0, p2

    mul-float/2addr p1, p1

    mul-float/2addr p3, p3

    div-float/2addr p1, p3

    add-float/2addr p1, p0

    const/high16 p0, 0x3f800000    # 1.0f

    cmpg-float p0, p1, p0

    if-gtz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public static F(Ljava/io/File;)V
    .locals 3

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    new-instance v0, Lcom/facebook/common/file/FileUtils$CreateDirectoryException;

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Lcom/facebook/common/file/FileUtils$FileDeleteException;

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v0

    :cond_2
    :goto_0
    invoke-virtual {p0}, Ljava/io/File;->mkdirs()Z

    move-result v0

    if-nez v0, :cond_4

    invoke-virtual {p0}, Ljava/io/File;->isDirectory()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    new-instance v0, Lcom/facebook/common/file/FileUtils$CreateDirectoryException;

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_4
    :goto_1
    return-void
.end method

.method public static final G(Lh11;Lrk1;)Lh11;
    .locals 3

    new-instance v0, Lsk1;

    new-instance v1, LjV0;

    const/16 v2, 0xe

    invoke-direct {v1, p1, v2}, LjV0;-><init>(Ljava/lang/Object;I)V

    invoke-direct {v0, p1, v1}, Lsk1;-><init>(Lrk1;LjV0;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final H(Lh11;F)Lh11;
    .locals 6

    new-instance v0, Lmk1;

    new-instance v5, Ll30;

    const/16 v1, 0xa

    invoke-direct {v5, p1, v1}, Ll30;-><init>(FI)V

    move v2, p1

    move v3, p1

    move v4, p1

    move v1, p1

    invoke-direct/range {v0 .. v5}, Lmk1;-><init>(FFFFLkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final I(Lh11;FF)Lh11;
    .locals 6

    new-instance v0, Lmk1;

    new-instance v5, Lok1;

    invoke-direct {v5, p1, p2}, Lok1;-><init>(FF)V

    move v3, p1

    move v4, p2

    move v1, p1

    move v2, p2

    invoke-direct/range {v0 .. v5}, Lmk1;-><init>(FFFFLkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static J(Lh11;FFI)Lh11;
    .locals 2

    and-int/lit8 v0, p3, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    int-to-float p1, v1

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    int-to-float p2, v1

    :cond_1
    invoke-static {p0, p1, p2}, LH02;->I(Lh11;FF)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final K(Lh11;FFFF)Lh11;
    .locals 6

    new-instance v0, Lmk1;

    new-instance v5, Lnk1;

    invoke-direct {v5, p1, p2, p3, p4}, Lnk1;-><init>(FFFF)V

    move v1, p1

    move v2, p2

    move v3, p3

    move v4, p4

    invoke-direct/range {v0 .. v5}, Lmk1;-><init>(FFFFLkotlin/jvm/functions/Function1;)V

    invoke-interface {p0, v0}, Lh11;->then(Lh11;)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static L(Lh11;FFFFI)Lh11;
    .locals 2

    and-int/lit8 v0, p5, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    int-to-float p1, v1

    :cond_0
    and-int/lit8 v0, p5, 0x2

    if-eqz v0, :cond_1

    int-to-float p2, v1

    :cond_1
    and-int/lit8 v0, p5, 0x4

    if-eqz v0, :cond_2

    int-to-float p3, v1

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    int-to-float p4, v1

    :cond_3
    invoke-static {p0, p1, p2, p3, p4}, LH02;->K(Lh11;FFFF)Lh11;

    move-result-object p0

    return-object p0
.end method

.method public static final M([F[FI[F)V
    .locals 16

    move/from16 v0, p2

    if-nez v0, :cond_0

    const-string v1, "At least one point must be provided"

    invoke-static {v1}, Lsw0;->a(Ljava/lang/String;)V

    :cond_0
    const/4 v1, 0x2

    if-lt v1, v0, :cond_1

    add-int/lit8 v1, v0, -0x1

    :cond_1
    add-int/lit8 v2, v1, 0x1

    new-array v3, v2, [[F

    const/4 v4, 0x0

    move v5, v4

    :goto_0
    if-ge v5, v2, :cond_2

    new-array v6, v0, [F

    aput-object v6, v3, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_2
    move v5, v4

    :goto_1
    const/high16 v6, 0x3f800000    # 1.0f

    if-ge v5, v0, :cond_4

    aget-object v7, v3, v4

    aput v6, v7, v5

    const/4 v6, 0x1

    :goto_2
    if-ge v6, v2, :cond_3

    add-int/lit8 v7, v6, -0x1

    aget-object v7, v3, v7

    aget v7, v7, v5

    aget v8, p0, v5

    mul-float/2addr v7, v8

    aget-object v8, v3, v6

    aput v7, v8, v5

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_3
    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_4
    new-array v5, v2, [[F

    move v7, v4

    :goto_3
    if-ge v7, v2, :cond_5

    new-array v8, v0, [F

    aput-object v8, v5, v7

    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_5
    new-array v7, v2, [[F

    move v8, v4

    :goto_4
    if-ge v8, v2, :cond_6

    new-array v9, v2, [F

    aput-object v9, v7, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_4

    :cond_6
    move v8, v4

    :goto_5
    if-ge v8, v2, :cond_d

    aget-object v9, v5, v8

    aget-object v10, v3, v8

    const-string v11, "<this>"

    invoke-static {v10, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "destination"

    invoke-static {v9, v11}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v10, v4, v9, v4, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move v10, v4

    :goto_6
    if-ge v10, v8, :cond_8

    aget-object v11, v5, v10

    invoke-static {v9, v11}, LH02;->t([F[F)F

    move-result v12

    move v13, v4

    :goto_7
    if-ge v13, v0, :cond_7

    aget v14, v9, v13

    aget v15, v11, v13

    mul-float/2addr v15, v12

    sub-float/2addr v14, v15

    aput v14, v9, v13

    add-int/lit8 v13, v13, 0x1

    goto :goto_7

    :cond_7
    add-int/lit8 v10, v10, 0x1

    goto :goto_6

    :cond_8
    invoke-static {v9, v9}, LH02;->t([F[F)F

    move-result v10

    float-to-double v10, v10

    invoke-static {v10, v11}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v10

    double-to-float v10, v10

    const v11, 0x358637bd    # 1.0E-6f

    cmpg-float v12, v10, v11

    if-gez v12, :cond_9

    move v10, v11

    :cond_9
    div-float v10, v6, v10

    move v11, v4

    :goto_8
    if-ge v11, v0, :cond_a

    aget v12, v9, v11

    mul-float/2addr v12, v10

    aput v12, v9, v11

    add-int/lit8 v11, v11, 0x1

    goto :goto_8

    :cond_a
    aget-object v10, v7, v8

    move v11, v4

    :goto_9
    if-ge v11, v2, :cond_c

    if-ge v11, v8, :cond_b

    const/4 v12, 0x0

    goto :goto_a

    :cond_b
    aget-object v12, v3, v11

    invoke-static {v9, v12}, LH02;->t([F[F)F

    move-result v12

    :goto_a
    aput v12, v10, v11

    add-int/lit8 v11, v11, 0x1

    goto :goto_9

    :cond_c
    add-int/lit8 v8, v8, 0x1

    goto :goto_5

    :cond_d
    move v0, v1

    :goto_b
    const/4 v2, -0x1

    if-ge v2, v0, :cond_f

    aget-object v2, v5, v0

    move-object/from16 v3, p1

    invoke-static {v2, v3}, LH02;->t([F[F)F

    move-result v2

    aget-object v4, v7, v0

    add-int/lit8 v6, v0, 0x1

    if-gt v6, v1, :cond_e

    move v8, v1

    :goto_c
    aget v9, v4, v8

    aget v10, p3, v8

    mul-float/2addr v9, v10

    sub-float/2addr v2, v9

    if-eq v8, v6, :cond_e

    add-int/lit8 v8, v8, -0x1

    goto :goto_c

    :cond_e
    aget v4, v4, v0

    div-float/2addr v2, v4

    aput v2, p3, v0

    add-int/lit8 v0, v0, -0x1

    goto :goto_b

    :cond_f
    return-void
.end method

.method public static N(Landroid/text/Spannable;Landroid/widget/TextView;)V
    .locals 6

    const-string v0, "spannable"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {p0}, Ljava/lang/CharSequence;->length()I

    move-result v0

    const-class v1, LH82;

    const/4 v2, 0x0

    invoke-interface {p0, v2, v0, v1}, Landroid/text/Spanned;->getSpans(IILjava/lang/Class;)[Ljava/lang/Object;

    move-result-object p0

    const-string v0, "getSpans(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    array-length v0, p0

    :goto_0
    if-ge v2, v0, :cond_0

    aget-object v1, p0, v2

    check-cast v1, LH82;

    move-object v3, v1

    check-cast v3, Lle0;

    iget-object v3, v3, Lle0;->k:LYe;

    iget-object v4, v3, LYe;->c:Ljava/lang/Object;

    check-cast v4, LaX;

    sget-object v5, LZW;->o:LZW;

    invoke-virtual {v4, v5}, LaX;->a(LZW;)V

    const/4 v4, 0x1

    iput-boolean v4, v3, LYe;->e:Z

    invoke-virtual {v3}, LYe;->d()V

    check-cast v1, Lle0;

    iput-object p1, v1, Lle0;->g:Landroid/widget/TextView;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static Q(Ljava/io/File;)I
    .locals 3

    const/4 v0, 0x0

    :try_start_0
    new-instance v1, Ljava/io/BufferedReader;

    new-instance v2, Lio/sentry/instrumentation/file/f;

    invoke-direct {v2, p0}, Lio/sentry/instrumentation/file/f;-><init>(Ljava/io/File;)V

    invoke-direct {v1, v2}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v1}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object p0

    const-string v0, "readLine(...)"

    invoke-static {p0, v0}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0}, Lx12;->n1(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-virtual {v1}, Ljava/io/BufferedReader;->close()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_4

    goto :goto_2

    :catchall_0
    move-exception p0

    move-object v0, v1

    goto :goto_0

    :catch_0
    move-object v0, v1

    goto :goto_1

    :catchall_1
    move-exception p0

    :goto_0
    if-eqz v0, :cond_0

    :try_start_3
    invoke-virtual {v0}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    :catch_1
    :cond_0
    throw p0

    :catch_2
    :goto_1
    if-eqz v0, :cond_1

    :try_start_4
    invoke-virtual {v0}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_3

    :catch_3
    :cond_1
    const/4 p0, 0x0

    :catch_4
    :goto_2
    return p0
.end method

.method public static final R(ILOk;)LyQ;
    .locals 20

    move-object/from16 v0, p1

    new-instance v1, LyQ;

    const/4 v2, 0x3

    const/4 v3, 0x0

    invoke-direct {v1, v2, v3}, LyQ;-><init>(IZ)V

    iget-object v2, v0, LOk;->a:Ljava/lang/Object;

    check-cast v2, Lq41;

    iget-object v0, v0, LOk;->c:Ljava/lang/Object;

    check-cast v0, LBm2;

    const-string v3, "nameResolver"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, v0, LBm2;->a:Ljava/util/List;

    move/from16 v3, p0

    invoke-static {v3, v0}, Ltz;->T0(ILjava/util/List;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LOu1;

    sget-object v3, LAm2;->d:LAm2;

    const/4 v4, 0x1

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x0

    if-nez v0, :cond_0

    move-object v14, v7

    goto/16 :goto_7

    :cond_0
    iget v8, v0, LOu1;->b:I

    and-int/2addr v8, v4

    if-ne v8, v4, :cond_1

    iget v8, v0, LOu1;->c:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    goto :goto_0

    :cond_1
    move-object v8, v7

    :goto_0
    iget v9, v0, LOu1;->b:I

    and-int/2addr v9, v6

    if-ne v9, v6, :cond_2

    iget v9, v0, LOu1;->d:I

    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    goto :goto_1

    :cond_2
    move-object v9, v7

    :goto_1
    const/16 v10, 0x10

    const/16 v11, 0x8

    if-eqz v9, :cond_3

    new-instance v8, LAm2;

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v12

    and-int/lit16 v12, v12, 0xff

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v13

    shr-int/2addr v13, v11

    and-int/lit16 v13, v13, 0xff

    invoke-virtual {v9}, Ljava/lang/Integer;->intValue()I

    move-result v9

    shr-int/2addr v9, v10

    and-int/lit16 v9, v9, 0xff

    invoke-direct {v8, v12, v13, v9}, LAm2;-><init>(III)V

    move-object v15, v8

    goto :goto_2

    :cond_3
    if-eqz v8, :cond_4

    new-instance v9, LAm2;

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v12

    and-int/lit8 v12, v12, 0x7

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v13

    shr-int/2addr v13, v5

    and-int/lit8 v13, v13, 0xf

    invoke-virtual {v8}, Ljava/lang/Integer;->intValue()I

    move-result v8

    shr-int/lit8 v8, v8, 0x7

    and-int/lit8 v8, v8, 0x7f

    invoke-direct {v9, v12, v13, v8}, LAm2;-><init>(III)V

    move-object v15, v9

    goto :goto_2

    :cond_4
    move-object v15, v3

    :goto_2
    iget-object v8, v0, LOu1;->e:LMu1;

    invoke-static {v8}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    if-eqz v8, :cond_7

    if-eq v8, v4, :cond_6

    if-ne v8, v6, :cond_5

    sget-object v8, LnR;->c:LnR;

    :goto_3
    move-object/from16 v17, v8

    goto :goto_4

    :cond_5
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_6
    sget-object v8, LnR;->b:LnR;

    goto :goto_3

    :cond_7
    sget-object v8, LnR;->a:LnR;

    goto :goto_3

    :goto_4
    iget v8, v0, LOu1;->b:I

    and-int/2addr v8, v11

    if-ne v8, v11, :cond_8

    iget v8, v0, LOu1;->f:I

    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v8

    move-object/from16 v18, v8

    goto :goto_5

    :cond_8
    move-object/from16 v18, v7

    :goto_5
    iget v8, v0, LOu1;->b:I

    and-int/2addr v8, v10

    if-ne v8, v10, :cond_9

    iget v8, v0, LOu1;->g:I

    invoke-interface {v2, v8}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v2

    move-object/from16 v19, v2

    goto :goto_6

    :cond_9
    move-object/from16 v19, v7

    :goto_6
    new-instance v14, LsN;

    iget-object v0, v0, LOu1;->h:LNu1;

    const-string v2, "getVersionKind(...)"

    invoke-static {v0, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v16, v0

    invoke-direct/range {v14 .. v19}, LsN;-><init>(LAm2;LNu1;LnR;Ljava/lang/Integer;Ljava/lang/String;)V

    :goto_7
    if-eqz v14, :cond_19

    if-eqz v14, :cond_a

    iget-object v0, v14, LsN;->c:Ljava/lang/Object;

    check-cast v0, LNu1;

    goto :goto_8

    :cond_a
    move-object v0, v7

    :goto_8
    const/4 v2, -0x1

    if-nez v0, :cond_b

    move v0, v2

    goto :goto_9

    :cond_b
    sget-object v8, LrD1;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v8, v0

    :goto_9
    if-eq v0, v2, :cond_f

    if-eq v0, v4, :cond_e

    if-eq v0, v6, :cond_d

    if-ne v0, v5, :cond_c

    sget-object v0, LaI0;->c:LaI0;

    goto :goto_a

    :cond_c
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_d
    sget-object v0, LaI0;->b:LaI0;

    goto :goto_a

    :cond_e
    sget-object v0, LaI0;->a:LaI0;

    goto :goto_a

    :cond_f
    sget-object v0, LaI0;->d:LaI0;

    :goto_a
    if-eqz v14, :cond_10

    iget-object v8, v14, LsN;->d:Ljava/lang/Object;

    check-cast v8, LnR;

    goto :goto_b

    :cond_10
    move-object v8, v7

    :goto_b
    if-nez v8, :cond_11

    move v8, v2

    goto :goto_c

    :cond_11
    sget-object v9, LrD1;->b:[I

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    aget v8, v9, v8

    :goto_c
    if-eq v8, v2, :cond_15

    if-eq v8, v4, :cond_14

    if-eq v8, v6, :cond_13

    if-ne v8, v5, :cond_12

    goto :goto_d

    :cond_12
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    :cond_13
    sget-object v2, LZH0;->b:LZH0;

    goto :goto_e

    :cond_14
    sget-object v2, LZH0;->a:LZH0;

    goto :goto_e

    :cond_15
    :goto_d
    sget-object v2, LZH0;->c:LZH0;

    :goto_e
    iput-object v0, v1, LyQ;->b:Ljava/lang/Object;

    iput-object v2, v1, LyQ;->c:Ljava/lang/Object;

    if-eqz v14, :cond_16

    iget-object v0, v14, LsN;->e:Ljava/lang/Object;

    check-cast v0, Ljava/lang/Integer;

    goto :goto_f

    :cond_16
    move-object v0, v7

    :goto_f
    iput-object v0, v1, LyQ;->d:Ljava/lang/Object;

    if-eqz v14, :cond_17

    iget-object v0, v14, LsN;->f:Ljava/lang/Object;

    move-object v7, v0

    check-cast v7, Ljava/lang/String;

    :cond_17
    iput-object v7, v1, LyQ;->e:Ljava/lang/Object;

    if-eqz v14, :cond_18

    iget-object v0, v14, LsN;->b:Ljava/lang/Object;

    move-object v3, v0

    check-cast v3, LAm2;

    :cond_18
    iget v0, v3, LAm2;->a:I

    iget v2, v3, LAm2;->b:I

    iget v3, v3, LAm2;->c:I

    new-instance v4, LYH0;

    invoke-direct {v4, v0, v2, v3}, LYH0;-><init>(III)V

    iput-object v4, v1, LyQ;->f:Ljava/lang/Object;

    return-object v1

    :cond_19
    new-instance v0, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;

    const-string v1, "No VersionRequirement with the given id in the table"

    invoke-direct {v0, v1}, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static S(Ljava/util/concurrent/Executor;LCa0;)Ljava/util/concurrent/Executor;
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LWT;->a:LWT;

    if-ne p0, v0, :cond_0

    return-object p0

    :cond_0
    new-instance v0, LS11;

    invoke-direct {v0, p0, p1}, LS11;-><init>(Ljava/util/concurrent/Executor;LCa0;)V

    return-object v0
.end method

.method public static T(Ljava/io/File;Ljava/io/File;)V
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    invoke-virtual {p0, p1}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_3

    invoke-virtual {p0}, Ljava/io/File;->getParentFile()Ljava/io/File;

    move-result-object v0

    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Ljava/io/FileNotFoundException;

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_0

    :cond_2
    new-instance v0, Lcom/facebook/common/file/FileUtils$ParentDirNotFoundException;

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/FileNotFoundException;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    new-instance v0, Lcom/facebook/common/file/FileUtils$FileDeleteException;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    :goto_0
    new-instance v1, Lcom/facebook/common/file/FileUtils$RenameException;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Unknown error renaming "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, " to "

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/Throwable;->initCause(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    throw v1
.end method

.method public static final U(LJQ;)Landroid/view/View;
    .locals 1

    invoke-interface {p0}, LJQ;->getNode()Lg11;

    move-result-object v0

    invoke-virtual {v0}, Lg11;->isAttached()Z

    move-result v0

    if-nez v0, :cond_0

    const-string v0, "Cannot get View because the Modifier node is not currently attached."

    invoke-static {v0}, Lsw0;->b(Ljava/lang/String;)V

    :cond_0
    invoke-static {p0}, LIK1;->s0(LJQ;)Landroidx/compose/ui/node/LayoutNode;

    move-result-object p0

    invoke-static {p0}, LxJ0;->a(Landroidx/compose/ui/node/LayoutNode;)LJj1;

    move-result-object p0

    check-cast p0, Landroid/view/View;

    return-object p0
.end method

.method public static V(Lqq1;J)V
    .locals 5

    const-wide/16 v0, 0x0

    cmp-long v2, p1, v0

    if-ltz v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_3

    :goto_1
    cmp-long v2, p1, v0

    if-lez v2, :cond_2

    invoke-virtual {p0, p1, p2}, Lqq1;->skip(J)J

    move-result-wide v2

    cmp-long v4, v2, v0

    if-lez v4, :cond_1

    :goto_2
    sub-long/2addr p1, v2

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Lqq1;->read()I

    move-result v2

    const/4 v3, -0x1

    if-eq v2, v3, :cond_2

    const-wide/16 v2, 0x1

    goto :goto_2

    :cond_2
    return-void

    :cond_3
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static final W(Lwd;)LYx;
    .locals 21

    move-object/from16 v0, p0

    new-instance v1, LYx;

    iget-object v2, v0, Lwd;->c:Ljava/util/ArrayList;

    sget-object v3, Ls00;->a:Ls00;

    if-nez v2, :cond_0

    move-object v4, v3

    goto :goto_0

    :cond_0
    move-object v4, v2

    :goto_0
    iget-object v0, v0, Lwd;->b:Ljava/lang/String;

    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-eqz v4, :cond_1

    goto/16 :goto_5

    :cond_1
    new-instance v4, Landroid/text/SpannableString;

    invoke-direct {v4, v0}, Landroid/text/SpannableString;-><init>(Ljava/lang/CharSequence;)V

    new-instance v0, LwM;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v5

    iput-object v5, v0, LwM;->a:Landroid/os/Parcel;

    if-nez v2, :cond_2

    move-object v2, v3

    :cond_2
    move-object v3, v2

    check-cast v3, Ljava/util/Collection;

    invoke-interface {v3}, Ljava/util/Collection;->size()I

    move-result v3

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v3, :cond_15

    invoke-interface {v2, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Lvd;

    iget-object v8, v7, Lvd;->a:Ljava/lang/Object;

    check-cast v8, LPX1;

    iget v9, v7, Lvd;->b:I

    iget v7, v7, Lvd;->c:I

    iget-object v10, v0, LwM;->a:Landroid/os/Parcel;

    invoke-virtual {v10}, Landroid/os/Parcel;->recycle()V

    invoke-static {}, Landroid/os/Parcel;->obtain()Landroid/os/Parcel;

    move-result-object v10

    iput-object v10, v0, LwM;->a:Landroid/os/Parcel;

    iget-object v10, v8, LPX1;->a:LD82;

    iget-wide v11, v8, LPX1;->l:J

    iget-wide v13, v8, LPX1;->h:J

    move v15, v6

    iget-wide v5, v8, LPX1;->b:J

    move-object/from16 v16, v2

    move/from16 v17, v3

    invoke-interface {v10}, LD82;->b()J

    move-result-wide v2

    move/from16 v18, v9

    sget-wide v9, Lzz;->g:J

    invoke-static {v2, v3, v9, v10}, Lzz;->c(JJ)Z

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_3

    invoke-virtual {v0, v3}, LwM;->c(B)V

    iget-object v2, v8, LPX1;->a:LD82;

    move-object/from16 v19, v4

    invoke-interface {v2}, LD82;->b()J

    move-result-wide v3

    iget-object v2, v0, LwM;->a:Landroid/os/Parcel;

    invoke-virtual {v2, v3, v4}, Landroid/os/Parcel;->writeLong(J)V

    goto :goto_2

    :cond_3
    move-object/from16 v19, v4

    :goto_2
    sget-wide v2, LM92;->c:J

    invoke-static {v5, v6, v2, v3}, LM92;->a(JJ)Z

    move-result v4

    move/from16 v20, v4

    const/4 v4, 0x2

    if-nez v20, :cond_4

    invoke-virtual {v0, v4}, LwM;->c(B)V

    invoke-virtual {v0, v5, v6}, LwM;->e(J)V

    :cond_4
    iget-object v5, v8, LPX1;->c:Loc0;

    const/4 v6, 0x3

    if-eqz v5, :cond_5

    invoke-virtual {v0, v6}, LwM;->c(B)V

    iget v5, v5, Loc0;->a:I

    iget-object v6, v0, LwM;->a:Landroid/os/Parcel;

    invoke-virtual {v6, v5}, Landroid/os/Parcel;->writeInt(I)V

    :cond_5
    iget-object v5, v8, LPX1;->d:Lhc0;

    if-eqz v5, :cond_8

    iget v5, v5, Lhc0;->a:I

    const/4 v6, 0x4

    invoke-virtual {v0, v6}, LwM;->c(B)V

    if-nez v5, :cond_7

    :cond_6
    const/4 v6, 0x0

    goto :goto_3

    :cond_7
    const/4 v6, 0x1

    if-ne v5, v6, :cond_6

    const/4 v6, 0x1

    :goto_3
    invoke-virtual {v0, v6}, LwM;->c(B)V

    :cond_8
    iget-object v5, v8, LPX1;->e:Lic0;

    if-eqz v5, :cond_d

    iget v5, v5, Lic0;->a:I

    const/4 v6, 0x5

    invoke-virtual {v0, v6}, LwM;->c(B)V

    if-nez v5, :cond_a

    :cond_9
    const/4 v4, 0x0

    goto :goto_4

    :cond_a
    const v6, 0xffff

    if-ne v5, v6, :cond_b

    const/4 v4, 0x1

    goto :goto_4

    :cond_b
    const/4 v6, 0x1

    if-ne v5, v6, :cond_c

    goto :goto_4

    :cond_c
    if-ne v5, v4, :cond_9

    const/4 v4, 0x3

    :goto_4
    invoke-virtual {v0, v4}, LwM;->c(B)V

    :cond_d
    iget-object v4, v8, LPX1;->g:Ljava/lang/String;

    if-eqz v4, :cond_e

    const/4 v5, 0x6

    invoke-virtual {v0, v5}, LwM;->c(B)V

    iget-object v5, v0, LwM;->a:Landroid/os/Parcel;

    invoke-virtual {v5, v4}, Landroid/os/Parcel;->writeString(Ljava/lang/String;)V

    :cond_e
    invoke-static {v13, v14, v2, v3}, LM92;->a(JJ)Z

    move-result v2

    if-nez v2, :cond_f

    const/4 v2, 0x7

    invoke-virtual {v0, v2}, LwM;->c(B)V

    invoke-virtual {v0, v13, v14}, LwM;->e(J)V

    :cond_f
    iget-object v2, v8, LPX1;->i:LUm;

    if-eqz v2, :cond_10

    iget v2, v2, LUm;->a:F

    const/16 v3, 0x8

    invoke-virtual {v0, v3}, LwM;->c(B)V

    invoke-virtual {v0, v2}, LwM;->d(F)V

    :cond_10
    iget-object v2, v8, LPX1;->j:LE82;

    if-eqz v2, :cond_11

    const/16 v3, 0x9

    invoke-virtual {v0, v3}, LwM;->c(B)V

    iget v3, v2, LE82;->a:F

    invoke-virtual {v0, v3}, LwM;->d(F)V

    iget v2, v2, LE82;->b:F

    invoke-virtual {v0, v2}, LwM;->d(F)V

    :cond_11
    invoke-static {v11, v12, v9, v10}, Lzz;->c(JJ)Z

    move-result v2

    if-nez v2, :cond_12

    const/16 v2, 0xa

    invoke-virtual {v0, v2}, LwM;->c(B)V

    iget-object v2, v0, LwM;->a:Landroid/os/Parcel;

    invoke-virtual {v2, v11, v12}, Landroid/os/Parcel;->writeLong(J)V

    :cond_12
    iget-object v2, v8, LPX1;->m:Lv72;

    if-eqz v2, :cond_13

    const/16 v3, 0xb

    invoke-virtual {v0, v3}, LwM;->c(B)V

    iget v2, v2, Lv72;->a:I

    iget-object v3, v0, LwM;->a:Landroid/os/Parcel;

    invoke-virtual {v3, v2}, Landroid/os/Parcel;->writeInt(I)V

    :cond_13
    iget-object v2, v8, LPX1;->n:LsS1;

    if-eqz v2, :cond_14

    const/16 v3, 0xc

    invoke-virtual {v0, v3}, LwM;->c(B)V

    iget-wide v3, v2, LsS1;->a:J

    iget-object v5, v0, LwM;->a:Landroid/os/Parcel;

    invoke-virtual {v5, v3, v4}, Landroid/os/Parcel;->writeLong(J)V

    iget-wide v3, v2, LsS1;->b:J

    const/16 v5, 0x20

    shr-long v5, v3, v5

    long-to-int v5, v5

    invoke-static {v5}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v5

    invoke-virtual {v0, v5}, LwM;->d(F)V

    const-wide v5, 0xffffffffL

    and-long/2addr v3, v5

    long-to-int v3, v3

    invoke-static {v3}, Ljava/lang/Float;->intBitsToFloat(I)F

    move-result v3

    invoke-virtual {v0, v3}, LwM;->d(F)V

    iget v2, v2, LsS1;->c:F

    invoke-virtual {v0, v2}, LwM;->d(F)V

    :cond_14
    new-instance v2, Landroid/text/Annotation;

    iget-object v3, v0, LwM;->a:Landroid/os/Parcel;

    invoke-virtual {v3}, Landroid/os/Parcel;->marshall()[B

    move-result-object v3

    const/4 v4, 0x0

    invoke-static {v3, v4}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v3

    const-string v5, "androidx.compose.text.SpanStyle"

    invoke-direct {v2, v5, v3}, Landroid/text/Annotation;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v3, 0x21

    move/from16 v6, v18

    move-object/from16 v5, v19

    invoke-virtual {v5, v2, v6, v7, v3}, Landroid/text/SpannableString;->setSpan(Ljava/lang/Object;III)V

    add-int/lit8 v6, v15, 0x1

    move-object v4, v5

    move-object/from16 v2, v16

    move/from16 v3, v17

    goto/16 :goto_1

    :cond_15
    move-object v5, v4

    move-object v0, v5

    :goto_5
    const-string v2, "plain text"

    invoke-static {v2, v0}, Landroid/content/ClipData;->newPlainText(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Landroid/content/ClipData;

    move-result-object v0

    invoke-direct {v1, v0}, LYx;-><init>(Landroid/content/ClipData;)V

    return-object v1
.end method

.method public static final X(Liu1;LOk;)LFH0;
    .locals 5

    new-instance v0, LFH0;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, LFH0;-><init>(I)V

    iget v1, p0, Liu1;->c:I

    iget v1, p0, Liu1;->b:I

    const/4 v2, 0x4

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_2

    iget-object v1, p0, Liu1;->e:Lhu1;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_2

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    goto :goto_0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_2
    :goto_0
    iget-object v1, p1, LOk;->b:Ljava/lang/Object;

    check-cast v1, LQU1;

    iget v2, p0, Liu1;->b:I

    and-int/lit8 v3, v2, 0x8

    const/16 v4, 0x8

    if-ne v3, v4, :cond_3

    iget-object v1, p0, Liu1;->f:LCu1;

    goto :goto_1

    :cond_3
    const/16 v3, 0x10

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_4

    iget v2, p0, Liu1;->g:I

    invoke-virtual {v1, v2}, LQU1;->d(I)LCu1;

    move-result-object v1

    goto :goto_1

    :cond_4
    const/4 v1, 0x0

    :goto_1
    if-eqz v1, :cond_5

    invoke-static {v1, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    :cond_5
    iget-object v1, p0, Liu1;->h:Ljava/util/List;

    const-string v2, "getAndArgumentList(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Liu1;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2, p1}, LH02;->X(Liu1;LOk;)LFH0;

    move-result-object v2

    iget-object v3, v0, LFH0;->a:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_6
    iget-object p0, p0, Liu1;->i:Ljava/util/List;

    const-string v1, "getOrArgumentList(...)"

    invoke-static {p0, v1}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p0, Ljava/lang/Iterable;

    invoke-interface {p0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_3
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Liu1;

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v1, p1}, LH02;->X(Liu1;LOk;)LFH0;

    move-result-object v1

    iget-object v2, v0, LFH0;->b:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_7
    return-object v0
.end method

.method public static final Y(Lsu1;LOk;)LOH0;
    .locals 11

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LOH0;

    iget v1, p0, Lsu1;->d:I

    iget v2, p0, Lsu1;->f:I

    iget-object v3, p1, LOk;->a:Ljava/lang/Object;

    check-cast v3, Lq41;

    invoke-interface {v3, v2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v2

    iget v3, p0, Lsu1;->c:I

    const/16 v4, 0x100

    and-int/2addr v3, v4

    if-ne v3, v4, :cond_0

    iget v3, p0, Lsu1;->q:I

    goto :goto_0

    :cond_0
    iget v3, p0, Lsu1;->d:I

    invoke-static {v3}, LH02;->y(I)I

    move-result v3

    :goto_0
    iget v4, p0, Lsu1;->c:I

    const/16 v5, 0x200

    and-int/2addr v4, v5

    if-ne v4, v5, :cond_1

    iget v4, p0, Lsu1;->r:I

    goto :goto_1

    :cond_1
    iget v4, p0, Lsu1;->d:I

    invoke-static {v4}, LH02;->y(I)I

    move-result v4

    :goto_1
    invoke-direct {v0, v1, v3, v4, v2}, LOH0;-><init>(IIILjava/lang/String;)V

    iget-object v1, p0, Lsu1;->i:Ljava/util/List;

    const-string v2, "getTypeParameterList(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1, v1}, LOk;->g(Ljava/util/List;)LOk;

    move-result-object p1

    iget-object v1, p1, LOk;->b:Ljava/lang/Object;

    check-cast v1, LQU1;

    iget-object v3, p0, Lsu1;->i:Ljava/util/List;

    invoke-static {v3, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Iterable;

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_2

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LHu1;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v3, p1}, LH02;->a0(LHu1;LOk;)LQz0;

    move-result-object v3

    iget-object v4, v0, LOH0;->d:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_2
    invoke-static {p0, v1}, Lpe0;->M(Lsu1;LQU1;)LCu1;

    move-result-object v2

    if-eqz v2, :cond_3

    invoke-static {v2, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    :cond_3
    invoke-static {p0, v1}, Lpe0;->l(Lsu1;LQU1;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LCu1;

    invoke-static {v3, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v3

    iget-object v4, v0, LOH0;->f:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_4
    iget v2, p0, Lsu1;->c:I

    const/16 v3, 0x80

    and-int/2addr v2, v3

    if-ne v2, v3, :cond_5

    iget-object v2, p0, Lsu1;->p:LKu1;

    const-string v3, "getSetterValueParameter(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v2, p1}, LH02;->b0(LKu1;LOk;)LWH0;

    :cond_5
    invoke-static {p0, v1}, Lpe0;->T(Lsu1;LQU1;)LCu1;

    move-result-object v2

    invoke-static {v2, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    iget-object v2, p0, Lsu1;->s:Ljava/util/List;

    const-string v3, "getVersionRequirementList(...)"

    invoke-static {v2, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_4
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Integer;

    invoke-static {v3}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    invoke-static {v3, p1}, LH02;->R(ILOk;)LyQ;

    move-result-object v3

    iget-object v4, v0, LOH0;->g:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_4

    :cond_6
    iget-object v2, p1, LOk;->g:Ljava/lang/Object;

    check-cast v2, Ljava/util/List;

    check-cast v2, Ljava/lang/Iterable;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_7
    :goto_5
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_16

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lg01;

    check-cast v3, LjD0;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v3, p1, LOk;->a:Ljava/lang/Object;

    check-cast v3, Lq41;

    sget-object v4, LoD0;->a:LKH0;

    const-string v5, "type"

    invoke-static {v4, v5}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v5, v0, LOH0;->k:Ljava/util/ArrayList;

    invoke-static {v5, v4}, LY51;->Q(Ljava/util/Collection;LKH0;)LJH0;

    move-result-object v4

    check-cast v4, LQH0;

    check-cast v4, LoD0;

    iget-object v4, p0, Lsu1;->u:Ljava/util/List;

    const-string v5, "getAnnotationList(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_6
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_8

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRt1;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v5, v3}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v5

    iget-object v6, v0, LOH0;->h:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_6

    :cond_8
    iget-object v4, p0, Lsu1;->v:Ljava/util/List;

    const-string v5, "getGetterAnnotationList(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Iterable;

    iget-object v5, v0, LOH0;->b:LPH0;

    iget-object v5, v5, LPH0;->b:Ljava/util/ArrayList;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_7
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_9

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRt1;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6, v3}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_7

    :cond_9
    iget-object v4, v0, LOH0;->c:LPH0;

    if-eqz v4, :cond_a

    iget-object v5, p0, Lsu1;->w:Ljava/util/List;

    const-string v6, "getSetterAnnotationList(...)"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v5, Ljava/lang/Iterable;

    iget-object v4, v4, LPH0;->b:Ljava/util/ArrayList;

    invoke-interface {v5}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_8
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_a

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LRt1;

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v6, v3}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_8

    :cond_a
    iget-object v4, p0, Lsu1;->x:Ljava/util/List;

    const-string v5, "getExtensionReceiverAnnotationList(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_b

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRt1;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v5, v3}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v5

    iget-object v6, v0, LOH0;->e:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    :cond_b
    iget-object v4, p0, Lsu1;->y:Ljava/util/List;

    const-string v5, "getBackingFieldAnnotationList(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_a
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_c

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRt1;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v5, v3}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v5

    iget-object v6, v0, LOH0;->i:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_a

    :cond_c
    iget-object v4, p0, Lsu1;->z:Ljava/util/List;

    const-string v5, "getDelegateFieldAnnotationList(...)"

    invoke-static {v4, v5}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v4, Ljava/lang/Iterable;

    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_b
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_d

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LRt1;

    invoke-static {v5}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v5, v3}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v5

    iget-object v6, v0, LOH0;->j:Ljava/util/ArrayList;

    invoke-virtual {v6, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_b

    :cond_d
    sget-object v4, LFD0;->a:LX40;

    const/4 v4, 0x1

    invoke-static {p0, v3, v1, v4}, LFD0;->b(Lsu1;Lq41;LQU1;Z)LhD0;

    move-result-object v4

    sget-object v5, LED0;->d:LRf0;

    const-string v6, "propertySignature"

    invoke-static {v5, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p0, v5}, LC90;->L(LOf0;LRf0;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, LyD0;

    const/4 v6, 0x0

    if-eqz v5, :cond_e

    invoke-virtual {v5}, LyD0;->g()Z

    move-result v7

    if-eqz v7, :cond_e

    iget-object v7, v5, LyD0;->e:LwD0;

    goto :goto_c

    :cond_e
    move-object v7, v6

    :goto_c
    if-eqz v5, :cond_f

    iget v8, v5, LyD0;->b:I

    const/16 v9, 0x8

    and-int/2addr v8, v9

    if-ne v8, v9, :cond_f

    iget-object v8, v5, LyD0;->f:LwD0;

    goto :goto_d

    :cond_f
    move-object v8, v6

    :goto_d
    sget-object v9, LED0;->e:LRf0;

    invoke-virtual {p0, v9}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object v9

    const-string v10, "getExtension(...)"

    invoke-static {v9, v10}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v9, Ljava/lang/Number;

    invoke-virtual {v9}, Ljava/lang/Number;->intValue()I

    if-eqz v4, :cond_10

    iget-object v9, v4, LhD0;->f:Ljava/lang/String;

    iget-object v4, v4, LhD0;->g:Ljava/lang/String;

    const-string v10, "name"

    invoke-static {v9, v10}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v9, "descriptor"

    invoke-static {v4, v9}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    :cond_10
    if-eqz v7, :cond_11

    iget v4, v7, LwD0;->c:I

    invoke-interface {v3, v4}, Lq41;->getString(I)Ljava/lang/String;

    iget v4, v7, LwD0;->d:I

    invoke-interface {v3, v4}, Lq41;->getString(I)Ljava/lang/String;

    :cond_11
    if-eqz v8, :cond_12

    iget v4, v8, LwD0;->c:I

    invoke-interface {v3, v4}, Lq41;->getString(I)Ljava/lang/String;

    iget v4, v8, LwD0;->d:I

    invoke-interface {v3, v4}, Lq41;->getString(I)Ljava/lang/String;

    :cond_12
    if-eqz v5, :cond_13

    iget v4, v5, LyD0;->b:I

    const/4 v7, 0x2

    and-int/2addr v4, v7

    if-ne v4, v7, :cond_13

    iget-object v4, v5, LyD0;->d:LwD0;

    goto :goto_e

    :cond_13
    move-object v4, v6

    :goto_e
    if-eqz v4, :cond_14

    iget v7, v4, LwD0;->c:I

    invoke-interface {v3, v7}, Lq41;->getString(I)Ljava/lang/String;

    iget v4, v4, LwD0;->d:I

    invoke-interface {v3, v4}, Lq41;->getString(I)Ljava/lang/String;

    :cond_14
    if-eqz v5, :cond_15

    iget v4, v5, LyD0;->b:I

    const/16 v7, 0x10

    and-int/2addr v4, v7

    if-ne v4, v7, :cond_15

    iget-object v6, v5, LyD0;->g:LwD0;

    :cond_15
    if-eqz v6, :cond_7

    iget v4, v6, LwD0;->c:I

    invoke-interface {v3, v4}, Lq41;->getString(I)Ljava/lang/String;

    iget v4, v6, LwD0;->d:I

    invoke-interface {v3, v4}, Lq41;->getString(I)Ljava/lang/String;

    goto/16 :goto_5

    :cond_16
    return-object v0
.end method

.method public static final Z(LCu1;LOk;)LRH0;
    .locals 9

    iget-object v0, p1, LOk;->b:Ljava/lang/Object;

    check-cast v0, LQU1;

    iget-object v1, p1, LOk;->a:Ljava/lang/Object;

    check-cast v1, Lq41;

    new-instance v2, LRH0;

    iget-boolean v3, p0, LCu1;->e:Z

    iget v4, p0, LCu1;->q:I

    const/4 v5, 0x1

    shl-int/2addr v4, v5

    add-int/2addr v3, v4

    invoke-direct {v2, v3}, LRH0;-><init>(I)V

    invoke-virtual {p0}, LCu1;->n()Z

    move-result v3

    if-eqz v3, :cond_0

    new-instance v3, LzH0;

    iget v4, p0, LCu1;->i:I

    invoke-static {v1, v4}, LIK1;->c0(Lq41;I)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, LzH0;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    iget v3, p0, LCu1;->c:I

    and-int/lit16 v4, v3, 0x80

    const/16 v6, 0x80

    if-ne v4, v6, :cond_1

    new-instance v3, LAH0;

    iget v4, p0, LCu1;->l:I

    invoke-static {v1, v4}, LIK1;->c0(Lq41;I)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v3, v4}, LAH0;-><init>(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    and-int/lit8 v4, v3, 0x20

    const/16 v6, 0x20

    if-ne v4, v6, :cond_2

    new-instance v3, LBH0;

    iget v4, p0, LCu1;->j:I

    invoke-direct {v3, v4}, LBH0;-><init>(I)V

    goto :goto_0

    :cond_2
    const/16 v4, 0x40

    and-int/2addr v3, v4

    if-ne v3, v4, :cond_12

    iget v3, p0, LCu1;->k:I

    invoke-virtual {p1, v3}, LOk;->d(I)Ljava/lang/Integer;

    move-result-object v3

    if-eqz v3, :cond_11

    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    new-instance v4, LBH0;

    invoke-direct {v4, v3}, LBH0;-><init>(I)V

    move-object v3, v4

    :goto_0
    iput-object v3, v2, LRH0;->b:LeM;

    iget-object v3, p0, LCu1;->d:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    const/4 v6, 0x2

    const/4 v7, 0x0

    if-eqz v4, :cond_a

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LAu1;

    iget-object v8, v4, LAu1;->c:Lzu1;

    if-eqz v8, :cond_9

    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    move-result v8

    if-eqz v8, :cond_6

    if-eq v8, v5, :cond_5

    if-eq v8, v6, :cond_4

    const/4 v6, 0x3

    if-ne v8, v6, :cond_3

    goto :goto_2

    :cond_3
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_4
    sget-object v7, LXH0;->a:LXH0;

    goto :goto_2

    :cond_5
    sget-object v7, LXH0;->c:LXH0;

    goto :goto_2

    :cond_6
    sget-object v7, LXH0;->b:LXH0;

    :goto_2
    iget-object v6, v2, LRH0;->c:Ljava/util/ArrayList;

    if-eqz v7, :cond_8

    invoke-static {v4, v0}, Lpe0;->Y(LAu1;LQU1;)LCu1;

    move-result-object v4

    if-eqz v4, :cond_7

    new-instance v8, LVH0;

    invoke-static {v4, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v4

    invoke-direct {v8, v7, v4}, LVH0;-><init>(LXH0;LRH0;)V

    invoke-virtual {v6, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_7
    new-instance p0, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;

    const-string p1, "No type argument for non-STAR projection in Type"

    invoke-direct {p0, p1}, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_8
    sget-object v4, LVH0;->c:LVH0;

    invoke-virtual {v6, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_a
    invoke-static {p0, v0}, Lpe0;->d(LCu1;LQU1;)LCu1;

    move-result-object v3

    if-eqz v3, :cond_b

    invoke-static {v3, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v3

    goto :goto_3

    :cond_b
    move-object v3, v7

    :goto_3
    iput-object v3, v2, LRH0;->d:LRH0;

    invoke-static {p0, v0}, Lpe0;->J(LCu1;LQU1;)LCu1;

    move-result-object v3

    if-eqz v3, :cond_c

    invoke-static {v3, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v3

    goto :goto_4

    :cond_c
    move-object v3, v7

    :goto_4
    iput-object v3, v2, LRH0;->e:LRH0;

    invoke-static {p0, v0}, Lpe0;->x(LCu1;LQU1;)LCu1;

    move-result-object v0

    if-eqz v0, :cond_e

    invoke-static {v0, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v0

    new-instance v3, LLH0;

    iget v4, p0, LCu1;->c:I

    and-int/2addr v4, v6

    if-ne v4, v6, :cond_d

    iget v4, p0, LCu1;->f:I

    invoke-interface {v1, v4}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v7

    :cond_d
    invoke-direct {v3}, Ljava/lang/Object;-><init>()V

    iput-object v0, v3, LLH0;->a:LRH0;

    iput-object v7, v3, LLH0;->b:Ljava/lang/String;

    move-object v7, v3

    :cond_e
    iput-object v7, v2, LRH0;->f:LLH0;

    iget-object p1, p1, LOk;->g:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_f
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_10

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lg01;

    check-cast v0, LjD0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v0, LLD0;->c:LKH0;

    const-string v3, "type"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v2, LRH0;->g:Ljava/util/ArrayList;

    invoke-static {v3, v0}, LY51;->Q(Ljava/util/Collection;LKH0;)LJH0;

    move-result-object v0

    check-cast v0, LTH0;

    check-cast v0, LLD0;

    sget-object v3, LED0;->g:LRf0;

    invoke-virtual {p0, v3}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object v3

    const-string v4, "getExtension(...)"

    invoke-static {v3, v4}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v3, Ljava/lang/Boolean;

    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    iput-boolean v3, v0, LLD0;->a:Z

    sget-object v3, LED0;->f:LRf0;

    invoke-virtual {p0, v3}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_5
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_f

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LRt1;

    iget-object v5, v0, LLD0;->b:Ljava/util/ArrayList;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v4, v1}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_5

    :cond_10
    return-object v2

    :cond_11
    new-instance p1, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;

    iget p0, p0, LCu1;->k:I

    invoke-interface {v1, p0}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object p0

    const-string v0, "No type parameter id for "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_12
    new-instance p0, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;

    const-string p1, "No classifier (class, type alias or type parameter) recorded for Type"

    invoke-direct {p0, p1}, Lkotlin/reflect/jvm/internal/impl/km/InconsistentKotlinMetadataException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static final a(Ljava/lang/String;IIILkotlin/jvm/functions/Function1;Lte0;LXB;I)V
    .locals 30

    move-object/from16 v0, p0

    move/from16 v1, p1

    move-object/from16 v2, p4

    move-object/from16 v6, p5

    const-string v3, "title"

    invoke-static {v0, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onValueChange"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v3, "onBackClick"

    invoke-static {v6, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    move-object/from16 v9, p6

    check-cast v9, LfC;

    const v3, 0x111290bd

    invoke-virtual {v9, v3}, LfC;->a0(I)LfC;

    invoke-virtual {v9, v0}, LfC;->f(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x4

    goto :goto_0

    :cond_0
    const/4 v3, 0x2

    :goto_0
    or-int v3, p7, v3

    invoke-virtual {v9, v1}, LfC;->d(I)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v5, 0x20

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v3, v5

    invoke-virtual {v9, v2}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x4000

    goto :goto_2

    :cond_2
    const/16 v5, 0x2000

    :goto_2
    or-int/2addr v3, v5

    invoke-virtual {v9, v6}, LfC;->h(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_3

    const/high16 v5, 0x20000

    goto :goto_3

    :cond_3
    const/high16 v5, 0x10000

    :goto_3
    or-int v22, v3, v5

    const v3, 0x12493

    and-int v3, v22, v3

    const v5, 0x12492

    const/4 v7, 0x0

    if-eq v3, v5, :cond_4

    const/4 v3, 0x1

    goto :goto_4

    :cond_4
    move v3, v7

    :goto_4
    and-int/lit8 v5, v22, 0x1

    invoke-virtual {v9, v5, v3}, LfC;->O(IZ)Z

    move-result v3

    if-eqz v3, :cond_8

    const/16 v3, 0x102

    int-to-float v3, v3

    sget-object v5, Le11;->a:Le11;

    invoke-static {v5, v3}, Landroidx/compose/foundation/layout/b;->p(Lh11;F)Lh11;

    move-result-object v3

    sget-object v8, LyV0;->b:LDn;

    invoke-static {v7, v8}, Lbq;->d(ZLp7;)LnX0;

    move-result-object v8

    iget-wide v11, v9, LfC;->T:J

    invoke-static {v11, v12}, Ljava/lang/Long;->hashCode(J)I

    move-result v11

    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v12

    invoke-static {v9, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    sget-object v13, LUB;->S8:LTB;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v13, LTB;->b:LQC;

    invoke-virtual {v9}, LfC;->c0()V

    iget-boolean v14, v9, LfC;->S:Z

    if-eqz v14, :cond_5

    invoke-virtual {v9, v13}, LfC;->k(Lte0;)V

    goto :goto_5

    :cond_5
    invoke-virtual {v9}, LfC;->m0()V

    :goto_5
    sget-object v14, LTB;->f:LAb;

    invoke-static {v9, v8, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-object v8, LTB;->e:LAb;

    invoke-static {v9, v12, v8}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v11}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    sget-object v12, LTB;->g:LAb;

    invoke-static {v9, v11, v12}, LC90;->P(LXB;Ljava/lang/Integer;Lkotlin/jvm/functions/Function2;)V

    sget-object v11, LTB;->h:Li3;

    invoke-static {v9, v11}, LC90;->V(LXB;Lkotlin/jvm/functions/Function1;)V

    sget-object v15, LTB;->d:LAb;

    invoke-static {v9, v3, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    const/high16 v3, 0x3f800000    # 1.0f

    invoke-static {v5, v3}, Landroidx/compose/foundation/layout/b;->d(Lh11;F)Lh11;

    move-result-object v10

    const-wide v16, 0x801f1f1fL

    move-object/from16 v19, v8

    invoke-static/range {v16 .. v17}, LyB2;->f(J)J

    move-result-wide v7

    const/16 v3, 0xc

    int-to-float v4, v3

    move/from16 v20, v3

    invoke-static {v4}, LTJ1;->a(F)LSJ1;

    move-result-object v3

    invoke-static {v10, v7, v8, v3}, LGz0;->z(Lh11;JLAS1;)Lh11;

    move-result-object v3

    const/4 v7, 0x0

    const/4 v8, 0x2

    invoke-static {v3, v4, v7, v8}, LH02;->J(Lh11;FFI)Lh11;

    move-result-object v3

    sget-object v7, LyV0;->l:LCn;

    invoke-static {v4}, LLh;->g(F)LJh;

    move-result-object v4

    const/16 v8, 0x36

    invoke-static {v4, v7, v9, v8}, LiK1;->a(LIh;Ln7;LXB;I)LjK1;

    move-result-object v4

    iget-wide v7, v9, LfC;->T:J

    invoke-static {v7, v8}, Ljava/lang/Long;->hashCode(J)I

    move-result v7

    invoke-virtual {v9}, LfC;->l()Lsn1;

    move-result-object v8

    invoke-static {v9, v3}, Luh0;->E(LXB;Lh11;)Lh11;

    move-result-object v3

    invoke-virtual {v9}, LfC;->c0()V

    iget-boolean v10, v9, LfC;->S:Z

    if-eqz v10, :cond_6

    invoke-virtual {v9, v13}, LfC;->k(Lte0;)V

    goto :goto_6

    :cond_6
    invoke-virtual {v9}, LfC;->m0()V

    :goto_6
    invoke-static {v9, v4, v14}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    move-object/from16 v4, v19

    invoke-static {v9, v8, v4}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    invoke-static {v7, v9, v12, v9, v11}, Lvk;->r(ILfC;LAb;LfC;Li3;)V

    invoke-static {v9, v3, v15}, LC90;->Z(LXB;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    sget-wide v10, Lzz;->c:J

    const-string v12, "Ubuntu-Regular"

    const/4 v3, 0x0

    invoke-static {v12, v3}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v3

    const-string v13, "create(...)"

    invoke-static {v3, v13}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v4, LK71;

    const/4 v7, 0x4

    invoke-direct {v4, v3, v7}, LK71;-><init>(Ljava/lang/Object;I)V

    new-instance v14, LbQ0;

    invoke-direct {v14, v4}, LbQ0;-><init>(LK71;)V

    invoke-static/range {v20 .. v20}, LyB2;->E(I)J

    move-result-wide v17

    const/4 v6, 0x0

    const/16 v8, 0xf

    const/4 v4, 0x0

    move-object v3, v5

    const/4 v5, 0x0

    move-object/from16 v7, p5

    const/high16 v16, 0x3f800000    # 1.0f

    invoke-static/range {v3 .. v8}, Ls81;->r(Lh11;ZLjava/lang/String;LqJ1;Lte0;I)Lh11;

    move-result-object v3

    and-int/lit8 v4, v22, 0xe

    or-int/lit16 v4, v4, 0xd80

    const/16 v20, 0x0

    const v21, 0x1ffb0

    const-wide/16 v7, 0x0

    move-object v5, v9

    const/4 v9, 0x0

    move-object v1, v3

    move-wide v2, v10

    const/4 v10, 0x0

    move-object v6, v12

    const-wide/16 v11, 0x0

    move-object v15, v13

    const/4 v13, 0x0

    move-object/from16 v19, v6

    move-object v6, v14

    const/4 v14, 0x0

    move-object/from16 v23, v15

    const/4 v15, 0x0

    move/from16 v24, v16

    const/16 v16, 0x0

    move-object/from16 v25, v19

    move/from16 v19, v4

    move-wide/from16 v28, v17

    move-object/from16 v18, v5

    move-wide/from16 v4, v28

    const/16 v17, 0x0

    move-object/from16 v26, v23

    move-object/from16 v27, v25

    invoke-static/range {v0 .. v21}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-wide v7, v2

    const/high16 v0, 0x3f800000    # 1.0f

    float-to-double v1, v0

    const-wide/16 v3, 0x0

    cmpl-double v1, v1, v3

    if-lez v1, :cond_7

    goto :goto_7

    :cond_7
    const-string v1, "invalid weight; must be greater than zero"

    invoke-static {v1}, Lqw0;->a(Ljava/lang/String;)V

    :goto_7
    new-instance v4, LeK0;

    const/4 v9, 0x1

    invoke-direct {v4, v0, v9}, LeK0;-><init>(FZ)V

    shr-int/lit8 v0, v22, 0x3

    const/16 v10, 0xe

    and-int/2addr v0, v10

    shr-int/lit8 v1, v22, 0x9

    and-int/lit8 v1, v1, 0x70

    or-int/2addr v0, v1

    or-int/lit16 v6, v0, 0xd80

    move/from16 v0, p1

    move/from16 v2, p2

    move/from16 v3, p3

    move-object/from16 v1, p4

    move-object/from16 v5, v18

    invoke-static/range {v0 .. v6}, Luh0;->b(ILkotlin/jvm/functions/Function1;IILh11;LXB;I)V

    const-string v1, "%"

    invoke-static {v0, v1}, Lvk;->i(ILjava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object/from16 v6, v27

    invoke-static {v6, v9}, Landroid/graphics/Typeface;->create(Ljava/lang/String;I)Landroid/graphics/Typeface;

    move-result-object v1

    move-object/from16 v15, v26

    invoke-static {v1, v15}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v2, LK71;

    const/4 v3, 0x4

    invoke-direct {v2, v1, v3}, LK71;-><init>(Ljava/lang/Object;I)V

    move v1, v10

    new-instance v10, LbQ0;

    invoke-direct {v10, v2}, LbQ0;-><init>(LK71;)V

    invoke-static {v1}, LyB2;->E(I)J

    move-result-wide v1

    const/16 v24, 0x0

    const v25, 0x1ffb2

    const/4 v5, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const-wide/16 v15, 0x0

    const/16 v17, 0x0

    move-object/from16 v22, v18

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const/16 v21, 0x0

    const/16 v23, 0xd80

    move-wide v6, v7

    move-wide/from16 v28, v1

    move v1, v9

    move-wide/from16 v8, v28

    invoke-static/range {v4 .. v25}, LV82;->b(Ljava/lang/String;Lh11;JJLIb0;JLv72;LJ62;JIZIILF92;LXB;III)V

    move-object/from16 v5, v22

    invoke-virtual {v5, v1}, LfC;->p(Z)V

    invoke-virtual {v5, v1}, LfC;->p(Z)V

    goto :goto_8

    :cond_8
    move v0, v1

    move-object v5, v9

    invoke-virtual {v5}, LfC;->R()V

    :goto_8
    invoke-virtual {v5}, LfC;->r()LND1;

    move-result-object v8

    if-eqz v8, :cond_9

    new-instance v0, LWi1;

    move-object/from16 v1, p0

    move/from16 v2, p1

    move/from16 v3, p2

    move/from16 v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v0 .. v7}, LWi1;-><init>(Ljava/lang/String;IIILkotlin/jvm/functions/Function1;Lte0;I)V

    iput-object v0, v8, LND1;->d:Lkotlin/jvm/functions/Function2;

    :cond_9
    return-void
.end method

.method public static final a0(LHu1;LOk;)LQz0;
    .locals 6

    iget-object v0, p1, LOk;->a:Ljava/lang/Object;

    check-cast v0, Lq41;

    iget-object v1, p0, LHu1;->g:LGu1;

    if-eqz v1, :cond_7

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_2

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    sget-object v1, LXH0;->a:LXH0;

    goto :goto_0

    :cond_0
    new-instance p0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p0

    :cond_1
    sget-object v1, LXH0;->c:LXH0;

    goto :goto_0

    :cond_2
    sget-object v1, LXH0;->b:LXH0;

    :goto_0
    new-instance v1, LQz0;

    iget-boolean v2, p0, LHu1;->f:Z

    iget v2, p0, LHu1;->e:I

    invoke-interface {v0, v2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "name"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Ljava/util/ArrayList;

    const/4 v3, 0x1

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v2, v1, LQz0;->a:Ljava/lang/Object;

    sget-object v2, Lg01;->a:Lf01;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lf01;->a()Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lg01;

    check-cast v4, LjD0;

    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, LMD0;

    invoke-direct {v4}, LMD0;-><init>()V

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    iput-object v3, v1, LQz0;->b:Ljava/lang/Object;

    iget-object v2, p1, LOk;->b:Ljava/lang/Object;

    check-cast v2, LQU1;

    invoke-static {p0, v2}, Lpe0;->e0(LHu1;LQU1;)Ljava/util/List;

    move-result-object v2

    check-cast v2, Ljava/lang/Iterable;

    iget-object v3, v1, LQz0;->a:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_2
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LCu1;

    invoke-static {v4, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_2

    :cond_4
    iget-object p1, p1, LOk;->g:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_5
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lg01;

    check-cast v2, LjD0;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v2, LMD0;->b:LKH0;

    const-string v3, "type"

    invoke-static {v2, v3}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v3, v1, LQz0;->b:Ljava/lang/Object;

    check-cast v3, Ljava/util/ArrayList;

    invoke-static {v3, v2}, LY51;->Q(Ljava/util/Collection;LKH0;)LJH0;

    move-result-object v2

    check-cast v2, LUH0;

    check-cast v2, LMD0;

    sget-object v3, LED0;->h:LRf0;

    invoke-virtual {p0, v3}, LOf0;->i(LRf0;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_3
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LRt1;

    iget-object v5, v2, LMD0;->a:Ljava/util/ArrayList;

    invoke-static {v4}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v4, v0}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_3

    :cond_6
    return-object v1

    :cond_7
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Required value was null."

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static b(FI)Ltk1;
    .locals 2

    const/4 v0, 0x0

    int-to-float v1, v0

    and-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_0

    int-to-float p0, v0

    :cond_0
    new-instance p1, Ltk1;

    invoke-direct {p1, v1, p0, v1, p0}, Ltk1;-><init>(FFFF)V

    return-object p1
.end method

.method public static final b0(LKu1;LOk;)LWH0;
    .locals 5

    new-instance v0, LWH0;

    iget v1, p0, LKu1;->d:I

    iget v2, p0, LKu1;->e:I

    iget-object v3, p1, LOk;->a:Ljava/lang/Object;

    check-cast v3, Lq41;

    invoke-interface {v3, v2}, Lq41;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v1, v2}, LWH0;-><init>(ILjava/lang/String;)V

    iget-object v1, p1, LOk;->b:Ljava/lang/Object;

    check-cast v1, LQU1;

    invoke-static {p0, v1}, Lpe0;->Z(LKu1;LQU1;)LCu1;

    move-result-object v2

    invoke-static {v2, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    invoke-static {p0, v1}, Lpe0;->j0(LKu1;LQU1;)LCu1;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {v1, p1}, LH02;->Z(LCu1;LOk;)LRH0;

    :cond_0
    iget v1, p0, LKu1;->c:I

    const/16 v2, 0x40

    and-int/2addr v1, v2

    if-ne v1, v2, :cond_1

    iget-object v1, p0, LKu1;->k:LOt1;

    const-string v2, "getAnnotationParameterDefaultValue(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1, v3}, LIK1;->m0(LOt1;Lq41;)LwH0;

    :cond_1
    iget-object p1, p1, LOk;->g:Ljava/lang/Object;

    check-cast p1, Ljava/util/List;

    check-cast p1, Ljava/lang/Iterable;

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_2
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lg01;

    check-cast v1, LjD0;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v1, p0, LKu1;->j:Ljava/util/List;

    const-string v2, "getAnnotationList(...)"

    invoke-static {v1, v2}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast v1, Ljava/lang/Iterable;

    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LRt1;

    invoke-static {v2}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-static {v2, v3}, LIK1;->l0(LRt1;Lq41;)LcH0;

    move-result-object v2

    iget-object v4, v0, LWH0;->b:Ljava/util/ArrayList;

    invoke-virtual {v4, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    return-object v0
.end method

.method public static final c(FFFF)Ltk1;
    .locals 1

    new-instance v0, Ltk1;

    invoke-direct {v0, p0, p1, p2, p3}, Ltk1;-><init>(FFFF)V

    return-object v0
.end method

.method public static final c0(J)J
    .locals 6

    const/16 v0, 0x20

    shr-long v1, p0, v0

    long-to-int v1, v1

    int-to-float v1, v1

    const-wide v2, 0xffffffffL

    and-long/2addr p0, v2

    long-to-int p0, p0

    int-to-float p0, p0

    invoke-static {v1}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p1

    int-to-long v4, p1

    invoke-static {p0}, Ljava/lang/Float;->floatToRawIntBits(F)I

    move-result p0

    int-to-long p0, p0

    shl-long v0, v4, v0

    and-long/2addr p0, v2

    or-long/2addr p0, v0

    return-wide p0
.end method

.method public static d(FFFFI)Ltk1;
    .locals 2

    and-int/lit8 v0, p4, 0x1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    int-to-float p0, v1

    :cond_0
    and-int/lit8 v0, p4, 0x2

    if-eqz v0, :cond_1

    int-to-float p1, v1

    :cond_1
    and-int/lit8 v0, p4, 0x4

    if-eqz v0, :cond_2

    int-to-float p2, v1

    :cond_2
    and-int/lit8 p4, p4, 0x8

    if-eqz p4, :cond_3

    int-to-float p3, v1

    :cond_3
    new-instance p4, Ltk1;

    invoke-direct {p4, p0, p1, p2, p3}, Ltk1;-><init>(FFFF)V

    return-object p4
.end method

.method public static final e()Laa;
    .locals 3

    new-instance v0, Laa;

    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x7

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    invoke-direct {v0, v1}, Laa;-><init>(Landroid/graphics/Paint;)V

    return-object v0
.end method

.method public static final f(LCY1;LUp1;J)V
    .locals 17

    move-object/from16 v0, p1

    move-object/from16 v1, p0

    move-wide/from16 v2, p2

    iget-object v1, v1, LCY1;->a:Ljava/lang/Object;

    check-cast v1, LtQ;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v4, v1, LtQ;->c:Ljava/lang/Object;

    check-cast v4, Lwm2;

    iget-object v5, v1, LtQ;->b:Ljava/lang/Object;

    check-cast v5, Lwm2;

    invoke-static {v0}, LpY0;->g(LUp1;)Z

    move-result v6

    iget-wide v7, v0, LUp1;->b:J

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    if-eqz v6, :cond_0

    iget-object v6, v5, Lwm2;->d:[LGJ;

    invoke-static {v6, v11}, Lli;->t0([Ljava/lang/Object;LpV;)V

    iput v12, v5, Lwm2;->e:I

    iget-object v6, v4, Lwm2;->d:[LGJ;

    invoke-static {v6, v11}, Lli;->t0([Ljava/lang/Object;LpV;)V

    iput v12, v4, Lwm2;->e:I

    iput-wide v9, v1, LtQ;->a:J

    :cond_0
    invoke-static {v0}, LpY0;->i(LUp1;)Z

    move-result v6

    if-nez v6, :cond_3

    iget-object v6, v0, LUp1;->k:Ljava/util/ArrayList;

    if-nez v6, :cond_1

    sget-object v6, Ls00;->a:Ls00;

    :cond_1
    move-object v13, v6

    check-cast v13, Ljava/util/Collection;

    invoke-interface {v13}, Ljava/util/Collection;->size()I

    move-result v13

    move v14, v12

    :goto_0
    if-ge v14, v13, :cond_2

    invoke-interface {v6, v14}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Lgk0;

    iget-wide v9, v15, Lgk0;->a:J

    move/from16 v16, v13

    iget-wide v12, v15, Lgk0;->c:J

    invoke-static {v12, v13, v2, v3}, Lsd1;->g(JJ)J

    move-result-wide v12

    invoke-virtual {v1, v9, v10, v12, v13}, LtQ;->a(JJ)V

    add-int/lit8 v14, v14, 0x1

    move/from16 v13, v16

    const-wide/16 v9, 0x0

    const/4 v12, 0x0

    goto :goto_0

    :cond_2
    iget-wide v9, v0, LUp1;->l:J

    invoke-static {v9, v10, v2, v3}, Lsd1;->g(JJ)J

    move-result-wide v2

    invoke-virtual {v1, v7, v8, v2, v3}, LtQ;->a(JJ)V

    :cond_3
    invoke-static {v0}, LpY0;->i(LUp1;)Z

    move-result v0

    if-eqz v0, :cond_4

    iget-wide v2, v1, LtQ;->a:J

    sub-long v2, v7, v2

    const-wide/16 v9, 0x28

    cmp-long v0, v2, v9

    if-lez v0, :cond_4

    iget-object v0, v5, Lwm2;->d:[LGJ;

    invoke-static {v0, v11}, Lli;->t0([Ljava/lang/Object;LpV;)V

    const/4 v0, 0x0

    iput v0, v5, Lwm2;->e:I

    iget-object v2, v4, Lwm2;->d:[LGJ;

    invoke-static {v2, v11}, Lli;->t0([Ljava/lang/Object;LpV;)V

    iput v0, v4, Lwm2;->e:I

    const-wide/16 v2, 0x0

    iput-wide v2, v1, LtQ;->a:J

    :cond_4
    iput-wide v7, v1, LtQ;->a:J

    return-void
.end method

.method public static final g(IIIZ)I
    .locals 2

    const/4 v0, 0x0

    if-lt p1, p2, :cond_1

    if-eqz p3, :cond_0

    return v0

    :cond_0
    sub-int/2addr p2, p1

    return p2

    :cond_1
    if-nez p3, :cond_2

    if-gt p1, p0, :cond_4

    goto :goto_0

    :cond_2
    sub-int v1, p2, p1

    if-le v1, p0, :cond_4

    :goto_0
    if-eqz p3, :cond_3

    goto :goto_2

    :cond_3
    sub-int/2addr p0, p1

    return p0

    :cond_4
    if-eqz p3, :cond_5

    if-gt p1, p0, :cond_7

    goto :goto_1

    :cond_5
    sub-int v1, p2, p1

    if-le v1, p0, :cond_7

    :goto_1
    if-nez p3, :cond_6

    :goto_2
    return p0

    :cond_6
    sub-int/2addr p0, p1

    return p0

    :cond_7
    if-nez p3, :cond_8

    return v0

    :cond_8
    sub-int/2addr p2, p1

    return p2
.end method

.method public static h(Lfh0;LCa;)Lfh0;
    .locals 1

    new-instance v0, LFl;

    invoke-direct {v0, p1}, LFl;-><init>(LCa;)V

    invoke-interface {p0, v0}, Lfh0;->b(Lfh0;)Lfh0;

    move-result-object p0

    return-object p0
.end method

.method public static final i(Lrk1;LbJ0;)F
    .locals 1

    sget-object v0, LbJ0;->a:LbJ0;

    if-ne p1, v0, :cond_0

    check-cast p0, Ltk1;

    invoke-virtual {p0, p1}, Ltk1;->b(LbJ0;)F

    move-result p0

    return p0

    :cond_0
    check-cast p0, Ltk1;

    invoke-virtual {p0, p1}, Ltk1;->a(LbJ0;)F

    move-result p0

    return p0
.end method

.method public static final j(Lrk1;LbJ0;)F
    .locals 1

    sget-object v0, LbJ0;->a:LbJ0;

    if-ne p1, v0, :cond_0

    check-cast p0, Ltk1;

    invoke-virtual {p0, p1}, Ltk1;->a(LbJ0;)F

    move-result p0

    return p0

    :cond_0
    check-cast p0, Ltk1;

    invoke-virtual {p0, p1}, Ltk1;->b(LbJ0;)F

    move-result p0

    return p0
.end method

.method public static n(ZLjava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static o(Ljava/lang/Object;)V
    .locals 1

    const-string v0, "Argument must not be null"

    invoke-static {p0, v0}, LH02;->p(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public static p(Ljava/lang/Object;Ljava/lang/String;)V
    .locals 0

    if-eqz p0, :cond_0

    return-void

    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static q(LSe0;Z)LZe0;
    .locals 17

    move-object/from16 v0, p0

    const-string v1, "functionClass"

    invoke-static {v0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, v0, LSe0;->k:Ljava/util/List;

    new-instance v2, LZe0;

    const/4 v3, 0x0

    const/4 v14, 0x1

    move/from16 v4, p1

    invoke-direct {v2, v0, v3, v14, v4}, LZe0;-><init>(LlM;LZe0;IZ)V

    invoke-virtual {v0}, LO;->s0()LhK0;

    move-result-object v0

    move-object v3, v1

    check-cast v3, Ljava/lang/Iterable;

    new-instance v4, Ljava/util/ArrayList;

    invoke-direct {v4}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    move-object v6, v5

    check-cast v6, LEg2;

    invoke-interface {v6}, LEg2;->s()LRl2;

    move-result-object v6

    sget-object v7, LRl2;->d:LRl2;

    if-ne v6, v7, :cond_0

    invoke-virtual {v4, v5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {v4}, Ltz;->z1(Ljava/lang/Iterable;)Lni;

    move-result-object v3

    new-instance v15, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v3, v4}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v15, v4}, Ljava/util/ArrayList;-><init>(I)V

    invoke-virtual {v3}, Lni;->iterator()Ljava/util/Iterator;

    move-result-object v16

    :goto_1
    move-object/from16 v3, v16

    check-cast v3, LFX;

    iget-object v4, v3, LFX;->b:Ljava/util/Iterator;

    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    invoke-virtual {v3}, LFX;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LGu0;

    iget v5, v3, LGu0;->a:I

    iget-object v3, v3, LGu0;->b:Ljava/lang/Object;

    check-cast v3, LEg2;

    invoke-interface {v3}, LlM;->getName()Lo41;

    move-result-object v4

    invoke-virtual {v4}, Lo41;->b()Ljava/lang/String;

    move-result-object v4

    const-string v6, "asString(...)"

    invoke-static {v4, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "T"

    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_1

    const-string v4, "instance"

    :goto_2
    move-object v6, v3

    move-object v3, v2

    goto :goto_3

    :cond_1
    const-string v6, "E"

    invoke-virtual {v4, v6}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_2

    const-string v4, "receiver"

    goto :goto_2

    :cond_2
    sget-object v6, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    invoke-virtual {v4, v6}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v4

    const-string v6, "toLowerCase(...)"

    invoke-static {v4, v6}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    goto :goto_2

    :goto_3
    new-instance v2, LMl2;

    move-object v7, v6

    sget-object v6, LW81;->c:LTd;

    invoke-static {v4}, Lo41;->e(Ljava/lang/String;)Lo41;

    move-result-object v4

    invoke-interface {v7}, Lzx;->h()LKU1;

    move-result-object v8

    const-string v7, "getDefaultType(...)"

    invoke-static {v8, v7}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v12, 0x0

    sget-object v13, LIX1;->j9:Ltd1;

    move-object v7, v4

    const/4 v4, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    invoke-direct/range {v2 .. v13}, LMl2;-><init>(Lkt;LMl2;ILUd;Lo41;LtI0;ZZZLtI0;LIX1;)V

    invoke-virtual {v15, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-object v2, v3

    goto :goto_1

    :cond_3
    move-object v3, v2

    invoke-static {v1}, Ltz;->Z0(Ljava/util/List;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LEg2;

    invoke-interface {v1}, Lzx;->h()LKU1;

    move-result-object v8

    sget-object v9, LN01;->e:LN01;

    sget-object v10, LKR;->e:LJR;

    const/4 v3, 0x0

    sget-object v5, Ls00;->a:Ls00;

    move-object v6, v5

    move-object v4, v0

    move-object v7, v15

    invoke-virtual/range {v2 .. v10}, LAU1;->U0(LhK0;LhK0;Ljava/util/List;Ljava/util/List;Ljava/util/List;LtI0;LN01;LJR;)LAU1;

    move-object v3, v2

    iput-boolean v14, v3, LYe0;->x:Z

    return-object v3
.end method

.method public static r(Ljava/lang/String;Ljava/util/Collection;)LaZ0;
    .locals 3

    const-string v0, "message"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "types"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    check-cast p1, Ljava/lang/Iterable;

    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Luz;->t0(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LtI0;

    invoke-virtual {v1}, LtI0;->y()LaZ0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    invoke-static {v0}, LyB2;->M(Ljava/util/ArrayList;)LxW1;

    move-result-object p1

    iget v0, p1, LxW1;->a:I

    const/4 v1, 0x1

    if-eqz v0, :cond_2

    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    new-instance v0, Lhv;

    new-array v2, v2, [LaZ0;

    invoke-virtual {p1, v2}, LxW1;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    check-cast v2, [LaZ0;

    invoke-direct {v0, p0, v2}, Lhv;-><init>(Ljava/lang/String;[LaZ0;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1, v2}, LxW1;->get(I)Ljava/lang/Object;

    move-result-object p0

    move-object v0, p0

    check-cast v0, LaZ0;

    goto :goto_1

    :cond_2
    sget-object v0, LZY0;->b:LZY0;

    :goto_1
    iget p0, p1, LxW1;->a:I

    if-gt p0, v1, :cond_3

    return-object v0

    :cond_3
    new-instance p0, LDM0;

    invoke-direct {p0, v0}, LDM0;-><init>(LaZ0;)V

    return-object p0
.end method

.method public static s(Ljava/lang/Class;)Lno2;
    .locals 4

    const-string v0, "Cannot create an instance of "

    const-string v1, "modelClass"

    invoke-static {p0, v1}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0, v1}, Ljava/lang/Class;->getDeclaredConstructor([Ljava/lang/Class;)Ljava/lang/reflect/Constructor;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_2

    invoke-virtual {v2}, Ljava/lang/reflect/Constructor;->getModifiers()I

    move-result v3

    invoke-static {v3}, Ljava/lang/reflect/Modifier;->isPublic(I)Z

    move-result v3

    if-eqz v3, :cond_0

    :try_start_1
    invoke-virtual {v2, v1}, Ljava/lang/reflect/Constructor;->newInstance([Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    invoke-static {v1}, Lbz0;->n(Ljava/lang/Object;)V

    check-cast v1, Lno2;
    :try_end_1
    .catch Ljava/lang/InstantiationException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    return-object v1

    :catch_0
    move-exception v1

    goto :goto_0

    :catch_1
    move-exception v1

    goto :goto_1

    :goto_0
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-static {p0, v0}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    :goto_1
    new-instance v2, Ljava/lang/RuntimeException;

    invoke-static {p0, v0}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2

    :cond_0
    new-instance v1, Ljava/lang/RuntimeException;

    invoke-static {p0, v0}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v1, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v1

    :catch_2
    move-exception v1

    new-instance v2, Ljava/lang/RuntimeException;

    invoke-static {p0, v0}, LMm1;->p(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-direct {v2, p0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v2
.end method

.method public static final t([F[F)F
    .locals 5

    array-length v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_0

    aget v3, p0, v2

    aget v4, p1, v2

    mul-float/2addr v3, v4

    add-float/2addr v1, v3

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    return v1
.end method

.method public static synthetic u(LYn0;LSf1;)V
    .locals 1

    const/4 v0, 0x0

    check-cast p0, LVf1;

    invoke-virtual {p0, p1, v0}, LVf1;->e(LSf1;Z)V

    return-void
.end method

.method public static declared-synchronized v()V
    .locals 2

    const-class v0, LH02;

    monitor-enter v0

    :try_start_0
    sget-boolean v1, LH02;->a:Z

    if-nez v1, :cond_0

    const-string v1, "static-webp"

    invoke-static {v1}, La61;->o0(Ljava/lang/String;)Z

    const/4 v1, 0x1

    sput-boolean v1, LH02;->a:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v1

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v0

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

.method public static final w(LEL0;Ljava/lang/Object;I)I
    .locals 1

    if-eqz p1, :cond_2

    invoke-interface {p0}, LEL0;->a()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-interface {p0}, LEL0;->a()I

    move-result v0

    if-ge p2, v0, :cond_1

    invoke-interface {p0, p2}, LEL0;->e(I)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-interface {p0, p1}, LEL0;->d(Ljava/lang/Object;)I

    move-result p0

    const/4 p1, -0x1

    if-eq p0, p1, :cond_2

    return p0

    :cond_2
    :goto_0
    return p2
.end method

.method public static final x(J)J
    .locals 5

    const/16 v0, 0x21

    shr-long v1, p0, v0

    const/16 v3, 0x20

    shl-long/2addr v1, v3

    shl-long/2addr p0, v3

    shr-long/2addr p0, v0

    const-wide v3, 0xffffffffL

    and-long/2addr p0, v3

    or-long/2addr p0, v1

    return-wide p0
.end method

.method public static final y(I)I
    .locals 3

    sget-object v0, LT80;->c:LQ80;

    invoke-virtual {v0, p0}, LQ80;->f(I)Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    sget-object v1, LT80;->d:LR80;

    invoke-virtual {v1, p0}, LR80;->d(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LQu1;

    sget-object v2, LT80;->e:LR80;

    invoke-virtual {v2, p0}, LR80;->d(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lmu1;

    invoke-static {v0, v1, p0}, LT80;->b(ZLQu1;Lmu1;)I

    move-result p0

    return p0
.end method

.method public static final z(Landroid/view/ViewGroup;Landroid/view/View;)LhE1;
    .locals 3

    invoke-virtual {p1}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    new-instance v0, Landroid/graphics/Rect;

    invoke-direct {v0}, Landroid/graphics/Rect;-><init>()V

    invoke-virtual {p1, v0}, Landroid/view/View;->getDrawingRect(Landroid/graphics/Rect;)V

    :try_start_0
    invoke-virtual {p0, p1, v0}, Landroid/view/ViewGroup;->offsetDescendantRectToMyCoords(Landroid/view/View;Landroid/graphics/Rect;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    new-instance p0, LhE1;

    iget v1, v0, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v0, v0

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result p1

    int-to-float p1, p1

    invoke-direct {p0, v1, v0, v2, p1}, LhE1;-><init>(FFFF)V

    return-object p0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    return-object v1
.end method


# virtual methods
.method public abstract O(LY0;LY0;)V
.end method

.method public abstract P(LY0;Ljava/lang/Thread;)V
.end method

.method public abstract k(La1;LJ0;LJ0;)Z
.end method

.method public abstract l(La1;Ljava/lang/Object;Ljava/lang/Object;)Z
.end method

.method public abstract m(La1;LY0;LY0;)Z
.end method
