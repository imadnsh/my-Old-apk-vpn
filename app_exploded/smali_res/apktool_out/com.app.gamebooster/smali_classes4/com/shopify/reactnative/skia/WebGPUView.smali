.class public Lcom/shopify/reactnative/skia/WebGPUView;
.super LTC1;
.source "SourceFile"


# instance fields
.field public a:I

.field public b:Z

.field public c:Landroid/view/View;


# direct methods
.method private native onSurfaceChanged(Landroid/view/Surface;IFF)V
    .annotation build LkV;
    .end annotation
.end method

.method private native onSurfaceCreate(Landroid/view/Surface;IFF)V
    .annotation build LkV;
    .end annotation
.end method

.method private native onViewDestroyed(I)V
    .annotation build LkV;
    .end annotation
.end method

.method private native switchToOffscreenSurface(I)V
    .annotation build LkV;
    .end annotation
.end method


# virtual methods
.method public final destroy()V
    .locals 1

    iget v0, p0, Lcom/shopify/reactnative/skia/WebGPUView;->a:I

    invoke-direct {p0, v0}, Lcom/shopify/reactnative/skia/WebGPUView;->onViewDestroyed(I)V

    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1
    .param p1, "me"    # Landroid/view/MotionEvent;

    const-string v0, "com.shopify"

    invoke-static {v0, p0, p1}, Lcom/safedk/android/analytics/brandsafety/DetectTouchUtils;->viewOnTouch(Ljava/lang/String;Landroid/view/View;Landroid/view/MotionEvent;)V

    invoke-super {p0, p1}, LTC1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    return v0
.end method

.method public final i(Landroid/view/Surface;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v2, v0

    iget v0, p0, Lcom/shopify/reactnative/skia/WebGPUView;->a:I

    invoke-direct {p0, p1, v0, v1, v2}, Lcom/shopify/reactnative/skia/WebGPUView;->onSurfaceChanged(Landroid/view/Surface;IFF)V

    return-void
.end method

.method public final k(Landroid/view/Surface;)V
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v1, v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v2, v0

    iget v0, p0, Lcom/shopify/reactnative/skia/WebGPUView;->a:I

    invoke-direct {p0, p1, v0, v1, v2}, Lcom/shopify/reactnative/skia/WebGPUView;->onSurfaceCreate(Landroid/view/Surface;IFF)V

    return-void
.end method

.method public final l()V
    .locals 1

    iget v0, p0, Lcom/shopify/reactnative/skia/WebGPUView;->a:I

    invoke-direct {p0, v0}, Lcom/shopify/reactnative/skia/WebGPUView;->switchToOffscreenSurface(I)V

    return-void
.end method

.method public final onLayout(ZIIII)V
    .locals 0

    invoke-super/range {p0 .. p5}, LTC1;->onLayout(ZIIII)V

    move-object p1, p0

    iget-object p2, p1, Lcom/shopify/reactnative/skia/WebGPUView;->c:Landroid/view/View;

    if-eqz p2, :cond_0

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredWidth()I

    move-result p3

    invoke-virtual {p0}, Landroid/view/View;->getMeasuredHeight()I

    move-result p4

    const/4 p5, 0x0

    invoke-virtual {p2, p5, p5, p3, p4}, Landroid/view/View;->layout(IIII)V

    :cond_0
    return-void
.end method

.method protected onMeasure(II)V
    .locals 1
    .param p1, "widthMeasureSpec"    # I
    .param p2, "heightMeasureSpec"    # I

    const-string v0, "com.shopify"

    const/4 v0, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    invoke-virtual {p0, v0, v0}, Lcom/shopify/reactnative/skia/WebGPUView;->setMeasuredDimension(II)V

    return-void

    :cond_0
    invoke-super {p0, p1, p2}, LTC1;->onMeasure(II)V

    return-void
.end method

.method public setContextId(I)V
    .locals 0

    iput p1, p0, Lcom/shopify/reactnative/skia/WebGPUView;->a:I

    return-void
.end method

.method public setTransparent(Z)V
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    iget-boolean v1, p0, Lcom/shopify/reactnative/skia/WebGPUView;->b:Z

    if-ne p1, v1, :cond_1

    iget-object v1, p0, Lcom/shopify/reactnative/skia/WebGPUView;->c:Landroid/view/View;

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    return-void

    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/shopify/reactnative/skia/WebGPUView;->c:Landroid/view/View;

    if-eqz v1, :cond_2

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->removeView(Landroid/view/View;)V

    :cond_2
    iput-boolean p1, p0, Lcom/shopify/reactnative/skia/WebGPUView;->b:Z

    if-eqz p1, :cond_3

    new-instance p1, Lqr2;

    invoke-direct {p1, v0}, Landroid/view/TextureView;-><init>(Landroid/content/Context;)V

    iput-object p0, p1, Lqr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/TextureView;->setOpaque(Z)V

    invoke-virtual {p1, p1}, Landroid/view/TextureView;->setSurfaceTextureListener(Landroid/view/TextureView$SurfaceTextureListener;)V

    iput-object p1, p0, Lcom/shopify/reactnative/skia/WebGPUView;->c:Landroid/view/View;

    goto :goto_1

    :cond_3
    new-instance p1, Lpr2;

    invoke-direct {p1, v0}, Landroid/view/SurfaceView;-><init>(Landroid/content/Context;)V

    iput-object p0, p1, Lpr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0, p1}, Landroid/view/SurfaceHolder;->addCallback(Landroid/view/SurfaceHolder$Callback;)V

    iput-object p1, p0, Lcom/shopify/reactnative/skia/WebGPUView;->c:Landroid/view/View;

    :goto_1
    iget-object p1, p0, Lcom/shopify/reactnative/skia/WebGPUView;->c:Landroid/view/View;

    invoke-virtual {p0, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method
