.class public final LjC;
.super Landroid/graphics/drawable/LayerDrawable;
.source "SourceFile"


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Landroid/graphics/drawable/Drawable;

.field public final c:Ljava/util/List;

.field public final d:LAs;

.field public final e:Lvl;

.field public final f:Lxp;

.field public final g:Landroid/graphics/drawable/Drawable;

.field public final h:Ljava/util/List;

.field public final i:Lwh1;

.field public j:Lsr2;

.field public k:LEp;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/graphics/drawable/Drawable;Ljava/util/List;LAs;Lvl;Lxp;Landroid/graphics/drawable/Drawable;Ljava/util/List;Lwh1;Lsr2;LEp;)V
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "outerShadows"

    invoke-static {p3, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "innerShadows"

    invoke-static {p8, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p2, :cond_0

    invoke-virtual {v0, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    invoke-static {p3}, Ltz;->G0(Ljava/util/List;)LqW0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    if-eqz p4, :cond_1

    invoke-virtual {v0, p4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    if-eqz p5, :cond_2

    invoke-virtual {v0, p5}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_2
    if-eqz p6, :cond_3

    invoke-virtual {v0, p6}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_3
    if-eqz p7, :cond_4

    invoke-virtual {v0, p7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_4
    invoke-static {p8}, Ltz;->G0(Ljava/util/List;)LqW0;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    if-eqz p9, :cond_5

    invoke-virtual {v0, p9}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_5
    const/4 v1, 0x0

    new-array v1, v1, [Landroid/graphics/drawable/Drawable;

    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroid/graphics/drawable/Drawable;

    invoke-direct {p0, v0}, Landroid/graphics/drawable/LayerDrawable;-><init>([Landroid/graphics/drawable/Drawable;)V

    iput-object p1, p0, LjC;->a:Landroid/content/Context;

    iput-object p2, p0, LjC;->b:Landroid/graphics/drawable/Drawable;

    iput-object p3, p0, LjC;->c:Ljava/util/List;

    iput-object p4, p0, LjC;->d:LAs;

    iput-object p5, p0, LjC;->e:Lvl;

    iput-object p6, p0, LjC;->f:Lxp;

    iput-object p7, p0, LjC;->g:Landroid/graphics/drawable/Drawable;

    iput-object p8, p0, LjC;->h:Ljava/util/List;

    iput-object p9, p0, LjC;->i:Lwh1;

    iput-object p10, p0, LjC;->j:Lsr2;

    iput-object p11, p0, LjC;->k:LEp;

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, Landroid/graphics/drawable/LayerDrawable;->setPaddingMode(I)V

    return-void
.end method


# virtual methods
.method public final getOutline(Landroid/graphics/Outline;)V
    .locals 14

    const-string v0, "outline"

    invoke-static {p1, v0}, Lbz0;->q(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LjC;->k:LEp;

    if-eqz v0, :cond_c

    invoke-virtual {v0}, LEp;->c()Z

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_c

    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iget-object v2, p0, LjC;->k:LEp;

    const/4 v3, 0x0

    iget-object v4, p0, LjC;->a:Landroid/content/Context;

    if-eqz v2, :cond_0

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v5

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v6

    invoke-virtual {v6}, Landroid/graphics/Rect;->width()I

    move-result v6

    int-to-float v6, v6

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v7

    invoke-virtual {v7}, Landroid/graphics/Rect;->height()I

    move-result v7

    int-to-float v7, v7

    invoke-virtual {v2, v5, v4, v6, v7}, LEp;->d(ILandroid/content/Context;FF)LXC;

    move-result-object v2

    goto :goto_0

    :cond_0
    move-object v2, v3

    :goto_0
    iget-object v5, p0, LjC;->j:Lsr2;

    if-eqz v5, :cond_1

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getLayoutDirection()I

    move-result v3

    invoke-virtual {v5, v3, v4}, Lsr2;->V(ILandroid/content/Context;)Landroid/graphics/RectF;

    move-result-object v3

    :cond_1
    if-eqz v2, :cond_a

    iget-object v4, v2, LXC;->c:LAG;

    iget-object v5, v2, LXC;->d:LAG;

    iget-object v6, v2, LXC;->b:LAG;

    iget-object v2, v2, LXC;->a:LAG;

    new-instance v7, Landroid/graphics/RectF;

    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v8

    invoke-direct {v7, v8}, Landroid/graphics/RectF;-><init>(Landroid/graphics/Rect;)V

    iget v8, v2, LAG;->a:F

    const/4 v9, 0x0

    if-eqz v3, :cond_2

    iget v10, v3, Landroid/graphics/RectF;->left:F

    goto :goto_1

    :cond_2
    move v10, v9

    :goto_1
    add-float/2addr v8, v10

    invoke-static {v8}, Lth0;->X(F)F

    move-result v8

    iget v2, v2, LAG;->b:F

    if-eqz v3, :cond_3

    iget v10, v3, Landroid/graphics/RectF;->top:F

    goto :goto_2

    :cond_3
    move v10, v9

    :goto_2
    add-float/2addr v2, v10

    invoke-static {v2}, Lth0;->X(F)F

    move-result v2

    iget v10, v6, LAG;->a:F

    if-eqz v3, :cond_4

    iget v11, v3, Landroid/graphics/RectF;->right:F

    goto :goto_3

    :cond_4
    move v11, v9

    :goto_3
    add-float/2addr v10, v11

    invoke-static {v10}, Lth0;->X(F)F

    move-result v10

    iget v6, v6, LAG;->b:F

    if-eqz v3, :cond_5

    iget v11, v3, Landroid/graphics/RectF;->top:F

    goto :goto_4

    :cond_5
    move v11, v9

    :goto_4
    add-float/2addr v6, v11

    invoke-static {v6}, Lth0;->X(F)F

    move-result v6

    iget v11, v5, LAG;->a:F

    if-eqz v3, :cond_6

    iget v12, v3, Landroid/graphics/RectF;->right:F

    goto :goto_5

    :cond_6
    move v12, v9

    :goto_5
    add-float/2addr v11, v12

    invoke-static {v11}, Lth0;->X(F)F

    move-result v11

    iget v5, v5, LAG;->b:F

    if-eqz v3, :cond_7

    iget v12, v3, Landroid/graphics/RectF;->bottom:F

    goto :goto_6

    :cond_7
    move v12, v9

    :goto_6
    add-float/2addr v5, v12

    invoke-static {v5}, Lth0;->X(F)F

    move-result v5

    iget v12, v4, LAG;->a:F

    if-eqz v3, :cond_8

    iget v13, v3, Landroid/graphics/RectF;->left:F

    goto :goto_7

    :cond_8
    move v13, v9

    :goto_7
    add-float/2addr v12, v13

    invoke-static {v12}, Lth0;->X(F)F

    move-result v12

    iget v4, v4, LAG;->b:F

    if-eqz v3, :cond_9

    iget v9, v3, Landroid/graphics/RectF;->bottom:F

    :cond_9
    add-float/2addr v4, v9

    invoke-static {v4}, Lth0;->X(F)F

    move-result v3

    const/16 v4, 0x8

    new-array v4, v4, [F

    const/4 v9, 0x0

    aput v8, v4, v9

    aput v2, v4, v1

    const/4 v1, 0x2

    aput v10, v4, v1

    const/4 v1, 0x3

    aput v6, v4, v1

    const/4 v1, 0x4

    aput v11, v4, v1

    const/4 v1, 0x5

    aput v5, v4, v1

    const/4 v1, 0x6

    aput v12, v4, v1

    const/4 v1, 0x7

    aput v3, v4, v1

    sget-object v1, Landroid/graphics/Path$Direction;->CW:Landroid/graphics/Path$Direction;

    invoke-virtual {v0, v7, v4, v1}, Landroid/graphics/Path;->addRoundRect(Landroid/graphics/RectF;[FLandroid/graphics/Path$Direction;)V

    :cond_a
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1e

    if-lt v1, v2, :cond_b

    invoke-static {p1, v0}, LS2;->p(Landroid/graphics/Outline;Landroid/graphics/Path;)V

    return-void

    :cond_b
    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setConvexPath(Landroid/graphics/Path;)V

    return-void

    :cond_c
    invoke-virtual {p0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/graphics/Outline;->setRect(Landroid/graphics/Rect;)V

    return-void
.end method
