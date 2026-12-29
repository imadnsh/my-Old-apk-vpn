.class public abstract LJc2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:[F

.field public static final b:Landroid/graphics/PointF;

.field public static final c:[F

.field public static final d:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/4 v0, 0x2

    new-array v1, v0, [F

    sput-object v1, LJc2;->a:[F

    new-instance v1, Landroid/graphics/PointF;

    invoke-direct {v1}, Landroid/graphics/PointF;-><init>()V

    sput-object v1, LJc2;->b:Landroid/graphics/PointF;

    new-array v0, v0, [F

    sput-object v0, LJc2;->c:[F

    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    sput-object v0, LJc2;->d:Landroid/graphics/Matrix;

    return-void
.end method

.method public static final a(FFLandroid/view/ViewGroup;[F)I
    .locals 3

    const-string v0, "viewGroup"

    invoke-static {p2, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v0

    const/4 v1, 0x0

    aput p0, p3, v1

    const/4 p0, 0x1

    aput p1, p3, p0

    const/4 p1, 0x0

    invoke-static {p2, p1, p3}, LJc2;->c(Landroid/view/View;Ljava/util/List;[F)Landroid/view/View;

    move-result-object p2

    if-eqz p2, :cond_3

    :goto_0
    if-eqz p2, :cond_1

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result v2

    if-gtz v2, :cond_1

    invoke-virtual {p2}, Landroid/view/View;->getParent()Landroid/view/ViewParent;

    move-result-object p2

    instance-of v2, p2, Landroid/view/View;

    if-eqz v2, :cond_0

    check-cast p2, Landroid/view/View;

    goto :goto_0

    :cond_0
    move-object p2, p1

    goto :goto_0

    :cond_1
    if-eqz p2, :cond_3

    aget p1, p3, v1

    aget p0, p3, p0

    instance-of p3, p2, Lcz1;

    if-eqz p3, :cond_2

    check-cast p2, Lcz1;

    invoke-interface {p2, p1, p0}, Lcz1;->reactTagForTouch(FF)I

    move-result p0

    return p0

    :cond_2
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p0

    return p0

    :cond_3
    return v0
.end method

.method public static b([FLandroid/view/View;Ljava/util/EnumSet;Ljava/util/List;)Landroid/view/View;
    .locals 11

    sget-object v0, LHc2;->b:LHc2;

    invoke-virtual {p2, v0}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_8

    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_8

    aget v0, p0, v2

    aget v4, p0, v3

    invoke-static {p1, v0, v4}, LJc2;->d(Landroid/view/View;FF)Z

    move-result v0

    if-nez v0, :cond_3

    instance-of v0, p1, LlB1;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result v4

    invoke-static {v4}, Lbp2;->a(I)I

    move-result v4

    const/4 v5, 0x2

    if-ne v4, v5, :cond_1

    aget v4, p0, v2

    aget v5, p0, v3

    if-nez v0, :cond_0

    goto/16 :goto_3

    :cond_0
    move-object v0, p1

    check-cast v0, LlB1;

    invoke-interface {v0}, LlB1;->getOverflowInset()Landroid/graphics/Rect;

    move-result-object v0

    iget v6, v0, Landroid/graphics/Rect;->left:I

    int-to-float v6, v6

    cmpl-float v6, v4, v6

    if-ltz v6, :cond_9

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v6

    iget v7, v0, Landroid/graphics/Rect;->right:I

    sub-int/2addr v6, v7

    int-to-float v6, v6

    cmpg-float v4, v4, v6

    if-gez v4, :cond_9

    iget v4, v0, Landroid/graphics/Rect;->top:I

    int-to-float v4, v4

    cmpl-float v4, v5, v4

    if-ltz v4, :cond_9

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v4

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    sub-int/2addr v4, v0

    int-to-float v0, v4

    cmpg-float v0, v5, v0

    if-gez v0, :cond_9

    :cond_1
    move-object v0, p1

    check-cast v0, LlB1;

    invoke-interface {v0}, LlB1;->getOverflow()Ljava/lang/String;

    move-result-object v0

    const-string v4, "hidden"

    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_9

    const-string v4, "scroll"

    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto/16 :goto_3

    :cond_2
    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getClipChildren()Z

    move-result v0

    if-eqz v0, :cond_3

    goto/16 :goto_3

    :cond_3
    move-object v0, p1

    check-cast v0, Landroid/view/ViewGroup;

    invoke-virtual {v0}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v4

    instance-of v5, p1, LcD1;

    if-eqz v5, :cond_4

    move-object v5, p1

    check-cast v5, LcD1;

    goto :goto_0

    :cond_4
    move-object v5, v1

    :goto_0
    sub-int/2addr v4, v3

    :goto_1
    const/4 v6, -0x1

    if-ge v6, v4, :cond_8

    if-eqz v5, :cond_5

    invoke-interface {v5, v4}, LcD1;->getZIndexMappedChildIndex(I)I

    move-result v6

    goto :goto_2

    :cond_5
    move v6, v4

    :goto_2
    invoke-virtual {v0, v6}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v6

    aget v7, p0, v2

    aget v8, p0, v3

    invoke-static {v6}, Lbz0;->n(Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/view/View;->getScrollX()I

    move-result v9

    int-to-float v9, v9

    add-float/2addr v7, v9

    invoke-virtual {v6}, Landroid/view/View;->getLeft()I

    move-result v9

    int-to-float v9, v9

    sub-float/2addr v7, v9

    invoke-virtual {v0}, Landroid/view/View;->getScrollY()I

    move-result v9

    int-to-float v9, v9

    add-float/2addr v8, v9

    invoke-virtual {v6}, Landroid/view/View;->getTop()I

    move-result v9

    int-to-float v9, v9

    sub-float/2addr v8, v9

    invoke-virtual {v6}, Landroid/view/View;->getMatrix()Landroid/graphics/Matrix;

    move-result-object v9

    invoke-virtual {v9}, Landroid/graphics/Matrix;->isIdentity()Z

    move-result v10

    if-nez v10, :cond_6

    sget-object v10, LJc2;->c:[F

    aput v7, v10, v2

    aput v8, v10, v3

    sget-object v7, LJc2;->d:Landroid/graphics/Matrix;

    invoke-virtual {v9, v7}, Landroid/graphics/Matrix;->invert(Landroid/graphics/Matrix;)Z

    invoke-virtual {v7, v10}, Landroid/graphics/Matrix;->mapPoints([F)V

    aget v7, v10, v2

    aget v8, v10, v3

    :cond_6
    sget-object v9, LJc2;->b:Landroid/graphics/PointF;

    invoke-virtual {v9, v7, v8}, Landroid/graphics/PointF;->set(FF)V

    aget v7, p0, v2

    aget v8, p0, v3

    iget v10, v9, Landroid/graphics/PointF;->x:F

    aput v10, p0, v2

    iget v9, v9, Landroid/graphics/PointF;->y:F

    aput v9, p0, v3

    invoke-static {v6, p3, p0}, LJc2;->c(Landroid/view/View;Ljava/util/List;[F)Landroid/view/View;

    move-result-object v6

    if-eqz v6, :cond_7

    return-object v6

    :cond_7
    aput v7, p0, v2

    aput v8, p0, v3

    add-int/lit8 v4, v4, -0x1

    goto :goto_1

    :cond_8
    sget-object p3, LHc2;->a:LHc2;

    invoke-virtual {p2, p3}, Ljava/util/AbstractCollection;->contains(Ljava/lang/Object;)Z

    move-result p2

    if-eqz p2, :cond_9

    aget p2, p0, v2

    aget p0, p0, v3

    invoke-static {p1, p2, p0}, LJc2;->d(Landroid/view/View;FF)Z

    move-result p0

    if-eqz p0, :cond_9

    return-object p1

    :cond_9
    :goto_3
    return-object v1
.end method

.method public static c(Landroid/view/View;Ljava/util/List;[F)Landroid/view/View;
    .locals 6

    instance-of v0, p0, LuB1;

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, LuB1;

    invoke-interface {v0}, LuB1;->getPointerEvents()LOp1;

    move-result-object v0

    goto :goto_0

    :cond_0
    sget-object v0, LOp1;->e:LOp1;

    :goto_0
    invoke-virtual {p0}, Landroid/view/View;->isEnabled()Z

    move-result v1

    const/4 v2, 0x2

    if-nez v1, :cond_3

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eq v1, v2, :cond_2

    const/4 v3, 0x3

    if-eq v1, v3, :cond_1

    goto :goto_1

    :cond_1
    sget-object v0, LOp1;->c:LOp1;

    goto :goto_1

    :cond_2
    sget-object v0, LOp1;->b:LOp1;

    :cond_3
    :goto_1
    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    if-eqz v1, :cond_d

    const-string v3, "of(...)"

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eq v1, v5, :cond_9

    if-eq v1, v2, :cond_7

    sget-object v1, LOp1;->e:LOp1;

    if-eq v0, v1, :cond_4

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Unknown pointer event type: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "ReactNative"

    invoke-static {v1, v0}, Lv50;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    instance-of v0, p0, Ldz1;

    if-eqz v0, :cond_5

    aget v0, p2, v4

    aget v1, p2, v5

    invoke-static {p0, v0, v1}, LJc2;->d(Landroid/view/View;FF)Z

    move-result v0

    if-eqz v0, :cond_5

    move-object v0, p0

    check-cast v0, Ldz1;

    aget v1, p2, v4

    aget v2, p2, v5

    invoke-interface {v0, v1, v2}, Ldz1;->interceptsTouchEvent(FF)Z

    move-result v0

    if-eqz v0, :cond_5

    if-eqz p1, :cond_c

    new-instance p2, LIc2;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-direct {p2, v0, p0}, LIc2;-><init>(ILandroid/view/View;)V

    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object p0

    :cond_5
    sget-object v0, LHc2;->a:LHc2;

    sget-object v1, LHc2;->b:LHc2;

    invoke-static {v0, v1}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p0, v0, p1}, LJc2;->b([FLandroid/view/View;Ljava/util/EnumSet;Ljava/util/List;)Landroid/view/View;

    move-result-object p2

    if-eqz p2, :cond_6

    if-eqz p1, :cond_6

    new-instance v0, LIc2;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-direct {v0, v1, p0}, LIc2;-><init>(ILandroid/view/View;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_6
    return-object p2

    :cond_7
    sget-object v0, LHc2;->a:LHc2;

    invoke-static {v0}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p0, v0, p1}, LJc2;->b([FLandroid/view/View;Ljava/util/EnumSet;Ljava/util/List;)Landroid/view/View;

    move-result-object p2

    if-eqz p2, :cond_8

    if-eqz p1, :cond_8

    new-instance v0, LIc2;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-direct {v0, v1, p0}, LIc2;-><init>(ILandroid/view/View;)V

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_8
    return-object p2

    :cond_9
    sget-object v0, LHc2;->b:LHc2;

    invoke-static {v0}, Ljava/util/EnumSet;->of(Ljava/lang/Enum;)Ljava/util/EnumSet;

    move-result-object v0

    invoke-static {v0, v3}, Lbz0;->p(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {p2, p0, v0, p1}, LJc2;->b([FLandroid/view/View;Ljava/util/EnumSet;Ljava/util/List;)Landroid/view/View;

    move-result-object v0

    if-eqz v0, :cond_b

    if-eqz p1, :cond_a

    new-instance p2, LIc2;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v1

    invoke-direct {p2, v1, p0}, LIc2;-><init>(ILandroid/view/View;)V

    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_a
    return-object v0

    :cond_b
    instance-of v0, p0, Lcz1;

    if-eqz v0, :cond_d

    aget v0, p2, v4

    aget v1, p2, v5

    invoke-static {p0, v0, v1}, LJc2;->d(Landroid/view/View;FF)Z

    move-result v0

    if-eqz v0, :cond_d

    move-object v0, p0

    check-cast v0, Lcz1;

    aget v1, p2, v4

    aget p2, p2, v5

    invoke-interface {v0, v1, p2}, Lcz1;->reactTagForTouch(FF)I

    move-result p2

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    if-eq p2, v0, :cond_d

    if-eqz p1, :cond_c

    new-instance p2, LIc2;

    invoke-virtual {p0}, Landroid/view/View;->getId()I

    move-result v0

    invoke-direct {p2, v0, p0}, LIc2;-><init>(ILandroid/view/View;)V

    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_c
    return-object p0

    :cond_d
    const/4 p0, 0x0

    return-object p0
.end method

.method public static d(Landroid/view/View;FF)Z
    .locals 3

    instance-of v0, p0, Lzz1;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    move-object v0, p0

    check-cast v0, Lzz1;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_1

    invoke-interface {v0}, Lzz1;->getHitSlopRect()Landroid/graphics/Rect;

    move-result-object v1

    :cond_1
    if-eqz v1, :cond_2

    iget v0, v1, Landroid/graphics/Rect;->left:I

    neg-int v0, v0

    int-to-float v0, v0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    iget v2, v1, Landroid/graphics/Rect;->right:I

    add-int/2addr v0, v2

    int-to-float v0, v0

    cmpg-float p1, p1, v0

    if-gez p1, :cond_3

    iget p1, v1, Landroid/graphics/Rect;->top:I

    neg-int p1, p1

    int-to-float p1, p1

    cmpl-float p1, p2, p1

    if-ltz p1, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p0

    iget p1, v1, Landroid/graphics/Rect;->bottom:I

    add-int/2addr p0, p1

    int-to-float p0, p0

    cmpg-float p0, p2, p0

    if-gez p0, :cond_3

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    cmpl-float v1, p1, v0

    if-ltz v1, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    cmpg-float p1, p1, v1

    if-gez p1, :cond_3

    cmpl-float p1, p2, v0

    if-ltz p1, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p0

    int-to-float p0, p0

    cmpg-float p0, p2, p0

    if-gez p0, :cond_3

    :goto_1
    const/4 p0, 0x1

    return p0

    :cond_3
    const/4 p0, 0x0

    return p0
.end method
