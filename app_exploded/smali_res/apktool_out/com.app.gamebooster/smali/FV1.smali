.class public final LFV1;
.super Landroid/view/SurfaceView;
.source "SourceFile"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;


# instance fields
.field public a:LCV1;


# virtual methods
.method public final onDetachedFromWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/SurfaceView;->onDetachedFromWindow()V

    iget-object v0, p0, LFV1;->a:LCV1;

    invoke-virtual {v0}, LCV1;->surfaceDestroyed()V

    return-void
.end method

.method public final surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 6

    iget-object p2, p0, LFV1;->a:LCV1;

    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v1

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v3

    move-object v0, p2

    check-cast v0, Lcom/shopify/reactnative/skia/SkiaPictureView;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "onSurfaceTextureSizeChanged "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, "/"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "SkiaView"

    invoke-static {p2, p1}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v4, 0x1

    iget-boolean v5, v0, LCV1;->b:Z

    invoke-virtual/range {v0 .. v5}, Lcom/shopify/reactnative/skia/SkiaPictureView;->surfaceSizeChanged(Ljava/lang/Object;IIZZ)V

    return-void
.end method

.method public final surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 7

    iget-object v0, p0, LFV1;->a:LCV1;

    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v2

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v3

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v4

    move-object v1, v0

    check-cast v1, Lcom/shopify/reactnative/skia/SkiaPictureView;

    const/4 v5, 0x1

    iget-boolean v6, v1, LCV1;->b:Z

    invoke-virtual/range {v1 .. v6}, Lcom/shopify/reactnative/skia/SkiaPictureView;->surfaceAvailable(Ljava/lang/Object;IIZZ)V

    return-void
.end method

.method public final surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 0

    iget-object p1, p0, LFV1;->a:LCV1;

    invoke-virtual {p1}, LCV1;->surfaceDestroyed()V

    return-void
.end method
