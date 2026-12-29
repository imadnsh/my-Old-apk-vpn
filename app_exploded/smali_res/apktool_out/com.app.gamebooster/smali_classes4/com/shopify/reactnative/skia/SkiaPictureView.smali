.class public Lcom/shopify/reactnative/skia/SkiaPictureView;
.super LCV1;
.source "SourceFile"


# instance fields
.field public final c:Landroid/graphics/Paint;

.field public d:Z

.field private mHybridData:Lcom/facebook/jni/HybridData;
    .annotation build Lcom/facebook/jni/annotations/DoNotStrip;
    .end annotation
.end field


# direct methods
.method public constructor <init>(LS92;)V
    .locals 2

    invoke-direct {p0, p1}, LTC1;-><init>(Landroid/content/Context;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LCV1;->b:Z

    new-instance v1, LGV1;

    invoke-direct {v1, p1, p0}, LGV1;-><init>(Landroid/content/Context;LCV1;)V

    iput-object v1, p0, LCV1;->a:Landroid/view/View;

    invoke-virtual {p0, v1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, Lcom/shopify/reactnative/skia/SkiaPictureView;->c:Landroid/graphics/Paint;

    iput-boolean v0, p0, Lcom/shopify/reactnative/skia/SkiaPictureView;->d:Z

    const-class v0, Lcom/shopify/reactnative/skia/RNSkiaModule;

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object p1

    check-cast p1, Lcom/shopify/reactnative/skia/RNSkiaModule;

    invoke-virtual {p1}, Lcom/shopify/reactnative/skia/RNSkiaModule;->getSkiaManager()Lcom/shopify/reactnative/skia/SkiaManager;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/shopify/reactnative/skia/SkiaPictureView;->initHybrid(Lcom/shopify/reactnative/skia/SkiaManager;)Lcom/facebook/jni/HybridData;

    move-result-object p1

    iput-object p1, p0, Lcom/shopify/reactnative/skia/SkiaPictureView;->mHybridData:Lcom/facebook/jni/HybridData;

    return-void
.end method

.method private native initHybrid(Lcom/shopify/reactnative/skia/SkiaManager;)Lcom/facebook/jni/HybridData;
.end method


# virtual methods
.method public final finalize()V
    .locals 1

    invoke-super {p0}, Ljava/lang/Object;->finalize()V

    iget-object v0, p0, Lcom/shopify/reactnative/skia/SkiaPictureView;->mHybridData:Lcom/facebook/jni/HybridData;

    invoke-virtual {v0}, Lcom/facebook/jni/HybridData;->resetNative()V

    return-void
.end method

.method public native getBitmap(II)[I
.end method

.method public final onDraw(Landroid/graphics/Canvas;)V
    .locals 5

    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-boolean v0, p0, Lcom/shopify/reactnative/skia/SkiaPictureView;->d:Z

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v1

    if-lez v0, :cond_1

    if-lez v1, :cond_1

    invoke-virtual {p0, v0, v1}, Lcom/shopify/reactnative/skia/SkiaPictureView;->getBitmap(II)[I

    move-result-object v2

    if-eqz v2, :cond_1

    array-length v3, v2

    mul-int v4, v0, v1

    if-ne v3, v4, :cond_1

    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v2, v0, v1, v3}, Landroid/graphics/Bitmap;->createBitmap([IIILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    const/4 v1, 0x1

    iget-object v2, p0, Lcom/shopify/reactnative/skia/SkiaPictureView;->c:Landroid/graphics/Paint;

    invoke-virtual {v2, v1}, Landroid/graphics/Paint;->setFilterBitmap(Z)V

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1, v1, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    :cond_1
    :goto_0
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

    invoke-virtual {p0, v0, v0}, Lcom/shopify/reactnative/skia/SkiaPictureView;->setMeasuredDimension(II)V

    return-void

    :cond_0
    invoke-super {p0, p1, p2}, LCV1;->onMeasure(II)V

    return-void
.end method

.method public native registerView(I)V
.end method

.method public setAndroidWarmup(Z)V
    .locals 0

    iput-boolean p1, p0, Lcom/shopify/reactnative/skia/SkiaPictureView;->d:Z

    xor-int/lit8 p1, p1, 0x1

    invoke-virtual {p0, p1}, Landroid/view/View;->setWillNotDraw(Z)V

    return-void
.end method

.method public native setBgColor(I)V
.end method

.method public native setDebugMode(Z)V
.end method

.method public native surfaceAvailable(Ljava/lang/Object;IIZZ)V
.end method

.method public native surfaceDestroyed()V
.end method

.method public native surfaceSizeChanged(Ljava/lang/Object;IIZZ)V
.end method

.method public native unregisterView()V
.end method
