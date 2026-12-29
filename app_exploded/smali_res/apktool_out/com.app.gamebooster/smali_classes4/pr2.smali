.class public final Lpr2;
.super Landroid/view/SurfaceView;
.source "SourceFile"

# interfaces
.implements Landroid/view/SurfaceHolder$Callback;


# instance fields
.field public a:Lcom/shopify/reactnative/skia/WebGPUView;


# virtual methods
.method public final onDetachedFromWindow()V
    .locals 1

    invoke-super {p0}, Landroid/view/SurfaceView;->onDetachedFromWindow()V

    iget-object v0, p0, Lpr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-virtual {v0}, Lcom/shopify/reactnative/skia/WebGPUView;->l()V

    return-void
.end method

.method public final surfaceChanged(Landroid/view/SurfaceHolder;III)V
    .locals 0

    iget-object p2, p0, Lpr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/shopify/reactnative/skia/WebGPUView;->i(Landroid/view/Surface;)V

    return-void
.end method

.method public final surfaceCreated(Landroid/view/SurfaceHolder;)V
    .locals 1

    iget-object v0, p0, Lpr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-interface {p1}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/shopify/reactnative/skia/WebGPUView;->k(Landroid/view/Surface;)V

    return-void
.end method

.method public final surfaceDestroyed(Landroid/view/SurfaceHolder;)V
    .locals 0

    iget-object p1, p0, Lpr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-virtual {p1}, Lcom/shopify/reactnative/skia/WebGPUView;->l()V

    return-void
.end method
