.class public abstract LCV1;
.super LTC1;
.source "SourceFile"


# instance fields
.field public a:Landroid/view/View;

.field public b:Z


# virtual methods
.method public final dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 2

    invoke-virtual {p0}, LTC1;->getPointerEvents()LOp1;

    move-result-object v0

    sget-object v1, LOp1;->a:Lxh1;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v0}, Lxh1;->a(LOp1;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-super {p0, p1}, Landroid/view/View;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result p1

    return p1
.end method

.method public final i(Z)V
    .locals 3

    iget-object v0, p0, LCV1;->a:Landroid/view/View;

    invoke-virtual {p0, v0}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    if-eqz p1, :cond_0

    new-instance p1, LFV1;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p1, v0}, Landroid/view/SurfaceView;-><init>(Landroid/content/Context;)V

    iput-object p0, p1, LFV1;->a:LCV1;

    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0, p1}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    goto :goto_0

    :cond_0
    new-instance p1, LGV1;

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    invoke-direct {p1, v0, p0}, LGV1;-><init>(Landroid/content/Context;LCV1;)V

    :goto_0
    iput-object p1, p0, LCV1;->a:Landroid/view/View;

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result p1

    if-gtz p1, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result p1

    if-lez p1, :cond_1

    goto :goto_1

    :cond_1
    return-void

    :cond_2
    :goto_1
    iget-object p1, p0, LCV1;->a:Landroid/view/View;

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    const/4 v2, 0x0

    invoke-virtual {p1, v2, v2, v0, v1}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 1

    invoke-super/range {p0 .. p5}, LTC1;->onLayout(ZIIII)V

    move-object p1, p0

    iget-object v0, p1, LCV1;->a:Landroid/view/View;

    sub-int/2addr p4, p2

    sub-int/2addr p5, p3

    const/4 p2, 0x0

    invoke-virtual {v0, p2, p2, p4, p5}, Landroid/view/View;->layout(IIII)V

    return-void
.end method

.method public abstract registerView(I)V
.end method

.method public abstract setDebugMode(Z)V
.end method

.method public setHighBitDepth(Z)V
    .locals 1

    iget-boolean v0, p0, LCV1;->b:Z

    if-ne v0, p1, :cond_0

    goto :goto_0

    :cond_0
    iput-boolean p1, p0, LCV1;->b:Z

    iget-object p1, p0, LCV1;->a:Landroid/view/View;

    instance-of p1, p1, LFV1;

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, LCV1;->i(Z)V

    :cond_1
    :goto_0
    return-void
.end method

.method public setOpaque(Z)V
    .locals 1

    if-eqz p1, :cond_0

    iget-object v0, p0, LCV1;->a:Landroid/view/View;

    instance-of v0, v0, LGV1;

    if-eqz v0, :cond_0

    const/4 p1, 0x1

    invoke-virtual {p0, p1}, LCV1;->i(Z)V

    return-void

    :cond_0
    if-nez p1, :cond_1

    iget-object p1, p0, LCV1;->a:Landroid/view/View;

    instance-of p1, p1, LFV1;

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    invoke-virtual {p0, p1}, LCV1;->i(Z)V

    :cond_1
    return-void
.end method

.method public abstract surfaceDestroyed()V
.end method

.method public abstract unregisterView()V
.end method
