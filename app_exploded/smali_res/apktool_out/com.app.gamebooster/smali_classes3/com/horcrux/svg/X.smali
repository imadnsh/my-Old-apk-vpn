.class public final Lcom/horcrux/svg/X;
.super Lcom/horcrux/svg/g;
.source "SourceFile"


# instance fields
.field public f:F

.field public g:F

.field public h:F

.field public i:F

.field public j:Ljava/lang/String;

.field public k:I


# virtual methods
.method public final draw(Landroid/graphics/Canvas;Landroid/graphics/Paint;F)V
    .locals 0

    invoke-virtual {p0}, Lcom/horcrux/svg/g;->saveDefinition()V

    return-void
.end method

.method public final q(Landroid/graphics/Canvas;Landroid/graphics/Paint;FFF)V
    .locals 7

    iget-object v0, p0, Lcom/horcrux/svg/X;->j:Ljava/lang/String;

    if-eqz v0, :cond_0

    new-instance v0, Landroid/graphics/RectF;

    iget v1, p0, Lcom/horcrux/svg/X;->f:F

    iget v2, p0, Lcom/horcrux/svg/VirtualView;->mScale:F

    mul-float v3, v1, v2

    iget v4, p0, Lcom/horcrux/svg/X;->g:F

    mul-float v5, v4, v2

    iget v6, p0, Lcom/horcrux/svg/X;->h:F

    add-float/2addr v1, v6

    mul-float/2addr v1, v2

    iget v6, p0, Lcom/horcrux/svg/X;->i:F

    add-float/2addr v4, v6

    mul-float/2addr v4, v2

    invoke-direct {v0, v3, v5, v1, v4}, Landroid/graphics/RectF;-><init>(FFFF)V

    new-instance v1, Landroid/graphics/RectF;

    const/4 v2, 0x0

    invoke-direct {v1, v2, v2, p4, p5}, Landroid/graphics/RectF;-><init>(FFFF)V

    iget-object p4, p0, Lcom/horcrux/svg/X;->j:Ljava/lang/String;

    iget p5, p0, Lcom/horcrux/svg/X;->k:I

    invoke-static {v0, v1, p4, p5}, LCg2;->V(Landroid/graphics/RectF;Landroid/graphics/RectF;Ljava/lang/String;I)Landroid/graphics/Matrix;

    move-result-object p4

    invoke-virtual {p1, p4}, Landroid/graphics/Canvas;->concat(Landroid/graphics/Matrix;)V

    invoke-super {p0, p1, p2, p3}, Lcom/horcrux/svg/g;->draw(Landroid/graphics/Canvas;Landroid/graphics/Paint;F)V

    :cond_0
    return-void
.end method
