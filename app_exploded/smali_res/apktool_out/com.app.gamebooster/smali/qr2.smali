.class public final Lqr2;
.super Landroid/view/TextureView;
.source "SourceFile"

# interfaces
.implements Landroid/view/TextureView$SurfaceTextureListener;


# instance fields
.field public a:Lcom/shopify/reactnative/skia/WebGPUView;

.field public b:Landroid/view/Surface;


# virtual methods
.method public final onSurfaceTextureAvailable(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    new-instance p2, Landroid/view/Surface;

    invoke-direct {p2, p1}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    iput-object p2, p0, Lqr2;->b:Landroid/view/Surface;

    iget-object p1, p0, Lqr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-virtual {p1, p2}, Lcom/shopify/reactnative/skia/WebGPUView;->k(Landroid/view/Surface;)V

    return-void
.end method

.method public final onSurfaceTextureDestroyed(Landroid/graphics/SurfaceTexture;)Z
    .locals 0

    iget-object p1, p0, Lqr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    invoke-virtual {p1}, Lcom/shopify/reactnative/skia/WebGPUView;->l()V

    iget-object p1, p0, Lqr2;->b:Landroid/view/Surface;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/view/Surface;->release()V

    const/4 p1, 0x0

    iput-object p1, p0, Lqr2;->b:Landroid/view/Surface;

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public final onSurfaceTextureSizeChanged(Landroid/graphics/SurfaceTexture;II)V
    .locals 0

    iget-object p1, p0, Lqr2;->a:Lcom/shopify/reactnative/skia/WebGPUView;

    iget-object p2, p0, Lqr2;->b:Landroid/view/Surface;

    invoke-virtual {p1, p2}, Lcom/shopify/reactnative/skia/WebGPUView;->i(Landroid/view/Surface;)V

    return-void
.end method

.method public final onSurfaceTextureUpdated(Landroid/graphics/SurfaceTexture;)V
    .locals 0

    return-void
.end method
