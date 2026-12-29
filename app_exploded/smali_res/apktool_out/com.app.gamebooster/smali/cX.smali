.class public abstract LcX;
.super Landroid/widget/ImageView;
.source "SourceFile"


# static fields
.field public static g:Z


# instance fields
.field public final a:Lti;

.field public b:F

.field public c:LYe;

.field public d:Z

.field public e:Z

.field public f:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    invoke-direct {p0, p1}, Landroid/widget/ImageView;-><init>(Landroid/content/Context;)V

    new-instance v0, Lti;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, LcX;->a:Lti;

    const/4 v0, 0x0

    iput v0, p0, LcX;->b:F

    const/4 v0, 0x0

    iput-boolean v0, p0, LcX;->d:Z

    iput-boolean v0, p0, LcX;->e:Z

    const/4 v0, 0x0

    iput-object v0, p0, LcX;->f:Ljava/lang/Object;

    invoke-virtual {p0, p1}, LcX;->a(Landroid/content/Context;)V

    return-void
.end method

.method public static setGlobalLegacyVisibilityHandlingEnabled(Z)V
    .locals 0

    sput-boolean p0, LcX;->g:Z

    return-void
.end method


# virtual methods
.method public final a(Landroid/content/Context;)V
    .locals 3

    :try_start_0
    invoke-static {}, Lpe0;->F()V

    iget-boolean v0, p0, LcX;->d:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    invoke-static {}, Lpe0;->F()V

    return-void

    :cond_0
    const/4 v0, 0x1

    :try_start_1
    iput-boolean v0, p0, LcX;->d:Z

    new-instance v1, LYe;

    const/4 v2, 0x0

    invoke-direct {v1, v2}, LYe;-><init>(LZf0;)V

    iput-object v1, p0, LcX;->c:LYe;

    invoke-virtual {p0}, Landroid/widget/ImageView;->getImageTintList()Landroid/content/res/ColorStateList;

    move-result-object v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_1

    invoke-static {}, Lpe0;->F()V

    return-void

    :cond_1
    :try_start_2
    invoke-virtual {v1}, Landroid/content/res/ColorStateList;->getDefaultColor()I

    move-result v1

    invoke-virtual {p0, v1}, Landroid/widget/ImageView;->setColorFilter(I)V

    sget-boolean v1, LcX;->g:Z

    if-eqz v1, :cond_2

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationInfo()Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    iget p1, p1, Landroid/content/pm/ApplicationInfo;->targetSdkVersion:I

    const/16 v1, 0x18

    if-lt p1, v1, :cond_2

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, LcX;->e:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    invoke-static {}, Lpe0;->F()V

    return-void

    :goto_1
    invoke-static {}, Lpe0;->F()V

    throw p1
.end method

.method public final b()V
    .locals 3

    iget-boolean v0, p0, LcX;->e:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->getVisibility()I

    move-result v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    move v1, v2

    :goto_0
    invoke-virtual {v0, v1, v2}, Landroid/graphics/drawable/Drawable;->setVisible(ZZ)Z

    :cond_1
    return-void
.end method

.method public getAspectRatio()F
    .locals 1

    iget v0, p0, LcX;->b:F

    return v0
.end method

.method public getController()LYW;
    .locals 1

    iget-object v0, p0, LcX;->c:LYe;

    iget-object v0, v0, LYe;->b:Ljava/lang/Object;

    check-cast v0, LYW;

    return-object v0
.end method

.method public getExtraData()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LcX;->f:Ljava/lang/Object;

    return-object v0
.end method

.method public getHierarchy()LbX;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "LbX;"
        }
    .end annotation

    iget-object v0, p0, LcX;->c:LYe;

    iget-object v0, v0, LYe;->g:Ljava/lang/Object;

    check-cast v0, LbX;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0
.end method

.method public getTopLevelDrawable()Landroid/graphics/drawable/Drawable;
    .locals 1

    iget-object v0, p0, LcX;->c:LYe;

    iget-object v0, v0, LYe;->g:Ljava/lang/Object;

    check-cast v0, LbX;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    :cond_0
    check-cast v0, LZf0;

    iget-object v0, v0, LZf0;->d:LyJ1;

    return-object v0
.end method

.method public final onAttachedToWindow()V
    .locals 3

    invoke-super {p0}, Landroid/widget/ImageView;->onAttachedToWindow()V

    invoke-virtual {p0}, LcX;->b()V

    iget-object v0, p0, LcX;->c:LYe;

    iget-object v1, v0, LYe;->c:Ljava/lang/Object;

    check-cast v1, LaX;

    sget-object v2, LZW;->o:LZW;

    invoke-virtual {v1, v2}, LaX;->a(LZW;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, LYe;->e:Z

    invoke-virtual {v0}, LYe;->d()V

    return-void
.end method

.method public final onDetachedFromWindow()V
    .locals 3

    invoke-super {p0}, Landroid/widget/ImageView;->onDetachedFromWindow()V

    invoke-virtual {p0}, LcX;->b()V

    iget-object v0, p0, LcX;->c:LYe;

    iget-object v1, v0, LYe;->c:Ljava/lang/Object;

    check-cast v1, LaX;

    sget-object v2, LZW;->p:LZW;

    invoke-virtual {v1, v2}, LaX;->a(LZW;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LYe;->e:Z

    invoke-virtual {v0}, LYe;->d()V

    return-void
.end method

.method public final onFinishTemporaryDetach()V
    .locals 3

    invoke-super {p0}, Landroid/view/View;->onFinishTemporaryDetach()V

    invoke-virtual {p0}, LcX;->b()V

    iget-object v0, p0, LcX;->c:LYe;

    iget-object v1, v0, LYe;->c:Ljava/lang/Object;

    check-cast v1, LaX;

    sget-object v2, LZW;->o:LZW;

    invoke-virtual {v1, v2}, LaX;->a(LZW;)V

    const/4 v1, 0x1

    iput-boolean v1, v0, LYe;->e:Z

    invoke-virtual {v0}, LYe;->d()V

    return-void
.end method

.method public final onMeasure(II)V
    .locals 6

    iget-object v0, p0, LcX;->a:Lti;

    iput p1, v0, Lti;->a:I

    iput p2, v0, Lti;->b:I

    iget p1, p0, LcX;->b:F

    invoke-virtual {p0}, Landroid/view/View;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object p2

    invoke-virtual {p0}, Landroid/view/View;->getPaddingLeft()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingRight()I

    move-result v2

    add-int/2addr v2, v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingTop()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getPaddingBottom()I

    move-result v3

    add-int/2addr v3, v1

    const/4 v1, 0x0

    cmpg-float v1, p1, v1

    if-lez v1, :cond_4

    if-nez p2, :cond_0

    goto :goto_1

    :cond_0
    iget v1, p2, Landroid/view/ViewGroup$LayoutParams;->height:I

    const/high16 v4, 0x40000000    # 2.0f

    if-eqz v1, :cond_3

    const/4 v5, -0x2

    if-ne v1, v5, :cond_1

    goto :goto_0

    :cond_1
    iget p2, p2, Landroid/view/ViewGroup$LayoutParams;->width:I

    if-eqz p2, :cond_2

    if-ne p2, v5, :cond_4

    :cond_2
    iget p2, v0, Lti;->b:I

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    sub-int/2addr p2, v3

    int-to-float p2, p2

    mul-float/2addr p2, p1

    int-to-float p1, v2

    add-float/2addr p2, p1

    float-to-int p1, p2

    iget p2, v0, Lti;->a:I

    invoke-static {p1, p2}, Landroid/view/View;->resolveSize(II)I

    move-result p1

    invoke-static {p1, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    iput p1, v0, Lti;->a:I

    goto :goto_1

    :cond_3
    :goto_0
    iget p2, v0, Lti;->a:I

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result p2

    sub-int/2addr p2, v2

    int-to-float p2, p2

    div-float/2addr p2, p1

    int-to-float p1, v3

    add-float/2addr p2, p1

    float-to-int p1, p2

    iget p2, v0, Lti;->b:I

    invoke-static {p1, p2}, Landroid/view/View;->resolveSize(II)I

    move-result p1

    invoke-static {p1, v4}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result p1

    iput p1, v0, Lti;->b:I

    :cond_4
    :goto_1
    iget p1, v0, Lti;->a:I

    iget p2, v0, Lti;->b:I

    invoke-super {p0, p1, p2}, Landroid/widget/ImageView;->onMeasure(II)V

    return-void
.end method

.method public final onStartTemporaryDetach()V
    .locals 3

    invoke-super {p0}, Landroid/view/View;->onStartTemporaryDetach()V

    invoke-virtual {p0}, LcX;->b()V

    iget-object v0, p0, LcX;->c:LYe;

    iget-object v1, v0, LYe;->c:Ljava/lang/Object;

    check-cast v1, LaX;

    sget-object v2, LZW;->p:LZW;

    invoke-virtual {v1, v2}, LaX;->a(LZW;)V

    const/4 v1, 0x0

    iput-boolean v1, v0, LYe;->e:Z

    invoke-virtual {v0}, LYe;->d()V

    return-void
.end method

.method public final onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 4

    iget-object v0, p0, LcX;->c:LYe;

    invoke-virtual {v0}, LYe;->f()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, v0, LYe;->b:Ljava/lang/Object;

    check-cast v0, LYW;

    check-cast v0, Lw0;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    sget-object v1, Lw0;->s:Ljava/lang/Class;

    const/4 v2, 0x2

    sget-object v3, Lv50;->a:LW81;

    invoke-virtual {v3, v2}, LW81;->m(I)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    iget-object v0, v0, Lw0;->h:Ljava/lang/String;

    const-string v3, "controller %x %s: onTouchEvent %s"

    invoke-static {v1, v3, v2, v0, p1}, Lv50;->n(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    :cond_1
    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final onVisibilityChanged(Landroid/view/View;I)V
    .locals 0

    invoke-super {p0, p1, p2}, Landroid/view/View;->onVisibilityChanged(Landroid/view/View;I)V

    invoke-virtual {p0}, LcX;->b()V

    return-void
.end method

.method public setAspectRatio(F)V
    .locals 1

    iget v0, p0, LcX;->b:F

    cmpl-float v0, p1, v0

    if-nez v0, :cond_0

    return-void

    :cond_0
    iput p1, p0, LcX;->b:F

    invoke-virtual {p0}, Landroid/view/View;->requestLayout()V

    return-void
.end method

.method public setController(LYW;)V
    .locals 1

    iget-object v0, p0, LcX;->c:LYe;

    invoke-virtual {v0, p1}, LYe;->i(LYW;)V

    iget-object p1, p0, LcX;->c:LYe;

    iget-object p1, p1, LYe;->g:Ljava/lang/Object;

    check-cast p1, LbX;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    check-cast p1, LZf0;

    iget-object p1, p1, LZf0;->d:LyJ1;

    :goto_0
    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setExtraData(Ljava/lang/Object;)V
    .locals 0

    iput-object p1, p0, LcX;->f:Ljava/lang/Object;

    return-void
.end method

.method public setHierarchy(LbX;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LbX;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, LcX;->c:LYe;

    invoke-virtual {v0, p1}, LYe;->j(LbX;)V

    iget-object p1, p0, LcX;->c:LYe;

    iget-object p1, p1, LYe;->g:Ljava/lang/Object;

    check-cast p1, LbX;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    check-cast p1, LZf0;

    iget-object p1, p1, LZf0;->d:LyJ1;

    :goto_0
    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setImageBitmap(Landroid/graphics/Bitmap;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0}, LcX;->a(Landroid/content/Context;)V

    iget-object v0, p0, LcX;->c:LYe;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LYe;->i(LYW;)V

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    return-void
.end method

.method public setImageDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0}, LcX;->a(Landroid/content/Context;)V

    iget-object v0, p0, LcX;->c:LYe;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LYe;->i(LYW;)V

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setImageResource(I)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0}, LcX;->a(Landroid/content/Context;)V

    iget-object v0, p0, LcX;->c:LYe;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LYe;->i(LYW;)V

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method public setImageURI(Landroid/net/Uri;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {p0, v0}, LcX;->a(Landroid/content/Context;)V

    iget-object v0, p0, LcX;->c:LYe;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LYe;->i(LYW;)V

    invoke-super {p0, p1}, Landroid/widget/ImageView;->setImageURI(Landroid/net/Uri;)V

    return-void
.end method

.method public setLegacyVisibilityHandlingEnabled(Z)V
    .locals 0

    iput-boolean p1, p0, LcX;->e:Z

    return-void
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    invoke-static {p0}, LC90;->j0(Ljava/lang/Object;)LjU;

    move-result-object v0

    iget-object v1, p0, LcX;->c:LYe;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, LYe;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const-string v1, "<no holder set>"

    :goto_0
    const-string v2, "holder"

    invoke-virtual {v0, v1, v2}, LjU;->f(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LjU;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
