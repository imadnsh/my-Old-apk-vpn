.class public Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;
.super Ljava/lang/Object;
.source "SourceFile"


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static getBorderRadii(Landroid/view/View;)Lcom/swmansion/reanimated/ReactNativeUtils$BorderRadii;
    .locals 7

    new-instance v0, Lcom/swmansion/reanimated/ReactNativeUtils$BorderRadii;

    sget-object v1, LDp;->a:LDp;

    const/4 v2, 0x0

    invoke-static {p0, v1, v2}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;LDp;F)F

    move-result v1

    sget-object v2, LDp;->b:LDp;

    const/high16 v3, 0x7fc00000    # Float.NaN

    invoke-static {p0, v2, v3}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;LDp;F)F

    move-result v2

    sget-object v4, LDp;->c:LDp;

    invoke-static {p0, v4, v3}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;LDp;F)F

    move-result v4

    sget-object v5, LDp;->e:LDp;

    invoke-static {p0, v5, v3}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;LDp;F)F

    move-result v5

    sget-object v6, LDp;->d:LDp;

    invoke-static {p0, v6, v3}, Lcom/swmansion/reanimated/BorderRadiiDrawableUtils;->getRadiusForCorner(Landroid/view/View;LDp;F)F

    move-result p0

    move v3, v4

    move v4, v5

    move v5, p0

    invoke-direct/range {v0 .. v5}, Lcom/swmansion/reanimated/ReactNativeUtils$BorderRadii;-><init>(FFFFF)V

    return-object v0
.end method

.method private static getRadiusForCorner(Landroid/view/View;LDp;F)F
    .locals 3

    const-string v0, "view"

    invoke-static {p0, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "corner"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {}, LZI;->u()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v2, v0, LjC;

    if-eqz v2, :cond_0

    check-cast v0, LjC;

    goto :goto_0

    :cond_0
    move-object v0, v1

    :goto_0
    if-eqz v0, :cond_4

    iget-object v0, v0, LjC;->k:LEp;

    if-eqz v0, :cond_4

    invoke-virtual {v0, p1}, LEp;->b(LDp;)LhN0;

    move-result-object v1

    goto :goto_3

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v2, v0, LjC;

    if-eqz v2, :cond_2

    check-cast v0, LjC;

    goto :goto_1

    :cond_2
    move-object v0, v1

    :goto_1
    if-eqz v0, :cond_3

    iget-object v0, v0, LjC;->d:LAs;

    goto :goto_2

    :cond_3
    move-object v0, v1

    :goto_2
    if-eqz v0, :cond_4

    iget-object v0, v0, LAs;->y:LEp;

    if-eqz v0, :cond_4

    invoke-virtual {v0, p1}, LEp;->b(LDp;)LhN0;

    move-result-object v1

    :cond_4
    :goto_3
    if-nez v1, :cond_5

    return p2

    :cond_5
    invoke-virtual {p0}, Landroid/view/View;->getBackground()Landroid/graphics/drawable/Drawable;

    move-result-object p0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object p0

    invoke-virtual {p0}, Landroid/graphics/Rect;->width()I

    move-result p0

    int-to-float p0, p0

    invoke-virtual {v1, p0}, LhN0;->a(F)F

    move-result p0

    return p0
.end method
