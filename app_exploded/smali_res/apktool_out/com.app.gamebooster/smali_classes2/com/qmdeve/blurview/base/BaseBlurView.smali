.class public abstract Lcom/qmdeve/blurview/base/BaseBlurView;
.super Landroid/view/View;
.source "SourceFile"


# static fields
.field private static final TAG:Ljava/lang/String; = "BaseBlurView"


# instance fields
.field protected mBitmapToBlur:Landroid/graphics/Bitmap;

.field protected final mBlur:Lcom/qmdeve/blurview/Blur;

.field protected mBlurRadius:F

.field public mBlurredBitmap:Landroid/graphics/Bitmap;

.field protected mBlurringCanvas:Landroid/graphics/Canvas;

.field public mBottomLeftCornerRadius:F

.field public mBottomRightCornerRadius:F

.field public final mClipRect:Landroid/graphics/RectF;

.field private final mConfiguredSurfaceViews:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Landroid/view/SurfaceView;",
            ">;"
        }
    .end annotation
.end field

.field public mCornerRadius:F

.field public mDecorView:Landroid/view/View;

.field public mDifferentRoot:Z

.field protected mDirty:Z

.field protected mDownsampleFactor:F

.field private mFirstDraw:Z

.field private mForceRedraw:Z

.field public final mG3Path:Landroid/graphics/Path;

.field private final mHandler:Landroid/os/Handler;

.field private mIsPixelCopyPending:Z

.field protected mIsRendering:Z

.field protected mOverlayColor:I

.field protected final mPaint:Landroid/graphics/Paint;

.field private final mPendingPixelCopies:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/view/SurfaceView;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private mPixelCopyHandler:Landroid/os/Handler;

.field private mPixelCopyThread:Landroid/os/HandlerThread;

.field private mPixelCopyTraceCookie:I

.field public final mRectDst:Landroid/graphics/Rect;

.field public final mRectSrc:Landroid/graphics/Rect;

.field private final mSurfaceViewBitmaps:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/view/SurfaceView;",
            "Landroid/graphics/Bitmap;",
            ">;"
        }
    .end annotation
.end field

.field private mSurfaceViewWarningLogged:Z

.field public mTopLeftCornerRadius:F

.field public mTopRightCornerRadius:F

.field private mUsePixelCopyFallback:Z

.field public final preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 3

    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    iput v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDownsampleFactor:F

    const/4 v0, 0x1

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDirty:Z

    new-instance v1, Landroid/graphics/Paint;

    const/4 v2, 0x2

    invoke-direct {v1, v2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPaint:Landroid/graphics/Paint;

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mRectSrc:Landroid/graphics/Rect;

    new-instance v1, Landroid/graphics/Rect;

    invoke-direct {v1}, Landroid/graphics/Rect;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mRectDst:Landroid/graphics/Rect;

    new-instance v1, Landroid/graphics/RectF;

    invoke-direct {v1}, Landroid/graphics/RectF;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mClipRect:Landroid/graphics/RectF;

    new-instance v1, Landroid/graphics/Path;

    invoke-direct {v1}, Landroid/graphics/Path;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mG3Path:Landroid/graphics/Path;

    new-instance v1, Ljava/util/WeakHashMap;

    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mSurfaceViewBitmaps:Ljava/util/Map;

    new-instance v1, Ljava/util/WeakHashMap;

    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPendingPixelCopies:Ljava/util/Map;

    new-instance v1, Ljava/util/WeakHashMap;

    invoke-direct {v1}, Ljava/util/WeakHashMap;-><init>()V

    invoke-static {v1}, Ljava/util/Collections;->newSetFromMap(Ljava/util/Map;)Ljava/util/Set;

    move-result-object v1

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mConfiguredSurfaceViews:Ljava/util/Set;

    new-instance v1, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v2

    invoke-direct {v1, v2}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mHandler:Landroid/os/Handler;

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mFirstDraw:Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mSurfaceViewWarningLogged:Z

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mUsePixelCopyFallback:Z

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsPixelCopyPending:Z

    iput v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyTraceCookie:I

    new-instance v0, Lhm;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lhm;-><init>(Ljava/lang/Object;I)V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    new-instance v0, Lcom/qmdeve/blurview/BlurNative;

    invoke-direct {v0}, Lcom/qmdeve/blurview/BlurNative;-><init>()V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlur:Lcom/qmdeve/blurview/Blur;

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->initPixelCopyThread()V

    invoke-virtual {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurView;->initAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public static synthetic a(Lcom/qmdeve/blurview/base/BaseBlurView;II)V
    .locals 0

    invoke-direct {p0, p1, p2}, Lcom/qmdeve/blurview/base/BaseBlurView;->lambda$performPixelCopyBlur$3(II)V

    return-void
.end method

.method public static synthetic b(ILandroid/graphics/Bitmap;Landroid/view/SurfaceView;Lcom/qmdeve/blurview/base/BaseBlurView;)V
    .locals 0

    invoke-direct {p3, p2, p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->lambda$drawLiveViews$0(Landroid/view/SurfaceView;ILandroid/graphics/Bitmap;)V

    return-void
.end method

.method public static synthetic c(Lcom/qmdeve/blurview/base/BaseBlurView;I)V
    .locals 0

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->lambda$performPixelCopyBlur$2(I)V

    return-void
.end method

.method public static synthetic d(Lcom/qmdeve/blurview/base/BaseBlurView;)Z
    .locals 0

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->lambda$new$4()Z

    move-result p0

    return p0
.end method

.method private disableHardwareBitmapsInView(Landroid/view/View;)V
    .locals 6

    const-string v0, "BaseBlurView"

    if-eqz p1, :cond_1

    :try_start_0
    instance-of v1, p1, Landroid/widget/ImageView;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move-object v1, p1

    check-cast v1, Landroid/widget/ImageView;

    invoke-virtual {v1}, Landroid/widget/ImageView;->getDrawable()Landroid/graphics/drawable/Drawable;

    move-result-object v3

    instance-of v4, v3, Landroid/graphics/drawable/BitmapDrawable;

    if-eqz v4, :cond_0

    check-cast v3, Landroid/graphics/drawable/BitmapDrawable;

    invoke-virtual {v3}, Landroid/graphics/drawable/BitmapDrawable;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v3}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v4

    sget-object v5, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-ne v4, v5, :cond_0

    const-string v4, "Converting hardware bitmap in ImageView to software"

    invoke-static {v0, v4}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-virtual {v3, v4, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object v3

    if-eqz v3, :cond_0

    invoke-virtual {v1, v3}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    goto :goto_0

    :catch_0
    move-exception p1

    goto :goto_2

    :cond_0
    :goto_0
    instance-of v1, p1, Landroid/view/ViewGroup;

    if-eqz v1, :cond_1

    check-cast p1, Landroid/view/ViewGroup;

    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v1

    :goto_1
    if-ge v2, v1, :cond_1

    invoke-virtual {p1, v2}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v3

    invoke-direct {p0, v3}, Lcom/qmdeve/blurview/base/BaseBlurView;->disableHardwareBitmapsInView(Landroid/view/View;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :goto_2
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Error disabling hardware bitmaps: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return-void
.end method

.method private drawLiveViews(Landroid/view/View;Landroid/graphics/Canvas;)V
    .locals 9

    instance-of v0, p1, Landroid/view/TextureView;

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v0, :cond_0

    check-cast p1, Landroid/view/TextureView;

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {p1}, Landroid/view/TextureView;->isAvailable()Z

    move-result v0

    if-eqz v0, :cond_7

    new-array v0, v3, [I

    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    invoke-virtual {v6, v0}, Landroid/view/View;->getLocationOnScreen([I)V

    new-array v3, v3, [I

    invoke-virtual {p1, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v6, v3, v4

    aget v4, v0, v4

    sub-int/2addr v6, v4

    aget v3, v3, v5

    aget v0, v0, v5

    sub-int/2addr v3, v0

    invoke-virtual {p1}, Landroid/view/TextureView;->getBitmap()Landroid/graphics/Bitmap;

    move-result-object p1

    if-eqz p1, :cond_7

    invoke-direct {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->ensureSoftwareBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-virtual {p2}, Landroid/graphics/Canvas;->save()I

    int-to-float v0, v6

    int-to-float v3, v3

    invoke-virtual {p2, v0, v3}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {p2, p1, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    invoke-virtual {p2}, Landroid/graphics/Canvas;->restore()V

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    return-void

    :cond_0
    instance-of v0, p1, Landroid/view/SurfaceView;

    if-eqz v0, :cond_6

    check-cast p1, Landroid/view/SurfaceView;

    invoke-virtual {p1}, Landroid/view/View;->getVisibility()I

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mConfiguredSurfaceViews:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v0

    const-string v6, "BaseBlurView"

    if-nez v0, :cond_1

    :try_start_0
    invoke-virtual {p1, v5}, Landroid/view/SurfaceView;->setZOrderMediaOverlay(Z)V

    const-string v0, "Automatically configured SurfaceView with setZOrderMediaOverlay(true) for proper blur rendering"

    invoke-static {v6, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mConfiguredSurfaceViews:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "Failed to auto-configure SurfaceView: "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v6, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mSurfaceViewWarningLogged:Z

    if-nez v0, :cond_2

    const-string v0, "SurfaceView detected and automatically configured for blur. Note: There may be a slight lag (1-2 frames) due to asynchronous PixelCopy."

    invoke-static {v6, v0}, Landroid/util/Log;->i(Ljava/lang/String;Ljava/lang/String;)I

    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mSurfaceViewWarningLogged:Z

    :cond_2
    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mSurfaceViewBitmaps:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/graphics/Bitmap;

    if-eqz v0, :cond_3

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->isRecycled()Z

    move-result v7

    if-nez v7, :cond_3

    new-array v7, v3, [I

    iget-object v8, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    invoke-virtual {v8, v7}, Landroid/view/View;->getLocationOnScreen([I)V

    new-array v3, v3, [I

    invoke-virtual {p1, v3}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v8, v3, v4

    aget v4, v7, v4

    sub-int/2addr v8, v4

    aget v3, v3, v5

    aget v4, v7, v5

    sub-int/2addr v3, v4

    invoke-virtual {p2}, Landroid/graphics/Canvas;->save()I

    int-to-float v4, v8

    int-to-float v3, v3

    invoke-virtual {p2, v4, v3}, Landroid/graphics/Canvas;->translate(FF)V

    invoke-virtual {p2, v0, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    invoke-virtual {p2}, Landroid/graphics/Canvas;->restore()V

    :cond_3
    sget-object p2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPendingPixelCopies:Ljava/util/Map;

    invoke-interface {v0, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/Boolean;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_7

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    if-lez v0, :cond_7

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v0

    if-lez v0, :cond_7

    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/view/SurfaceView;->getHolder()Landroid/view/SurfaceHolder;

    move-result-object v0

    invoke-interface {v0}, Landroid/view/SurfaceHolder;->getSurface()Landroid/view/Surface;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Surface;->isValid()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-virtual {p1}, Landroid/view/View;->getWidth()I

    move-result v0

    invoke-virtual {p1}, Landroid/view/View;->getHeight()I

    move-result v1

    sget-object v2, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPendingPixelCopies:Ljava/util/Map;

    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_1
    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyHandler:Landroid/os/Handler;

    if-eqz p2, :cond_4

    goto :goto_1

    :cond_4
    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mHandler:Landroid/os/Handler;

    :goto_1
    new-instance v1, Lgm;

    invoke-direct {v1, p0, p1, v0}, Lgm;-><init>(Lcom/qmdeve/blurview/base/BaseBlurView;Landroid/view/SurfaceView;Landroid/graphics/Bitmap;)V

    invoke-static {p1, v0, v1, p2}, Landroid/view/PixelCopy;->request(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_3

    :catch_1
    move-exception p2

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "PixelCopy request failed: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ". Make sure surfaceView.setZOrderMediaOverlay(true) is called."

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {v6, p2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPendingPixelCopies:Ljava/util/Map;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {p2, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    goto :goto_3

    :cond_5
    const-wide/16 p1, 0x64

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->postInvalidateDelayed(J)V

    goto :goto_3

    :cond_6
    instance-of v0, p1, Landroid/view/ViewGroup;

    if-eqz v0, :cond_7

    check-cast p1, Landroid/view/ViewGroup;

    :goto_2
    invoke-virtual {p1}, Landroid/view/ViewGroup;->getChildCount()I

    move-result v0

    if-ge v4, v0, :cond_7

    invoke-virtual {p1, v4}, Landroid/view/ViewGroup;->getChildAt(I)Landroid/view/View;

    move-result-object v0

    invoke-direct {p0, v0, p2}, Lcom/qmdeve/blurview/base/BaseBlurView;->drawLiveViews(Landroid/view/View;Landroid/graphics/Canvas;)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_2

    :cond_7
    :goto_3
    return-void
.end method

.method public static synthetic e(ILandroid/graphics/Bitmap;Landroid/view/SurfaceView;Lcom/qmdeve/blurview/base/BaseBlurView;)V
    .locals 0

    invoke-direct {p3, p2, p1, p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->lambda$drawLiveViews$1(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;I)V

    return-void
.end method

.method private ensureSoftwareBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;
    .locals 4

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    :cond_0
    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getConfig()Landroid/graphics/Bitmap$Config;

    move-result-object v0

    sget-object v1, Landroid/graphics/Bitmap$Config;->HARDWARE:Landroid/graphics/Bitmap$Config;

    if-ne v0, v1, :cond_1

    const-string v0, "Converting hardware bitmap to software bitmap for blur processing"

    const-string v1, "BaseBlurView"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_0
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception v0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Failed to convert hardware bitmap: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return-object p1
.end method

.method private getActivityWindow()Landroid/view/Window;
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    const/4 v2, 0x4

    if-ge v1, v2, :cond_0

    instance-of v2, v0, Landroid/app/Activity;

    if-nez v2, :cond_0

    instance-of v2, v0, Landroid/content/ContextWrapper;

    if-eqz v2, :cond_0

    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method private hasCornerRadius()Z
    .locals 2

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopLeftCornerRadius:F

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopRightCornerRadius:F

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomLeftCornerRadius:F

    cmpl-float v0, v0, v1

    if-gtz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomRightCornerRadius:F

    cmpl-float v0, v0, v1

    if-lez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return v0

    :cond_1
    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method private initPixelCopyThread()V
    .locals 2

    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "BlurViewPixelCopy"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyThread:Landroid/os/HandlerThread;

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    new-instance v0, Landroid/os/Handler;

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyThread:Landroid/os/HandlerThread;

    invoke-virtual {v1}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyHandler:Landroid/os/Handler;

    return-void
.end method

.method private synthetic lambda$drawLiveViews$0(Landroid/view/SurfaceView;ILandroid/graphics/Bitmap;)V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPendingPixelCopies:Ljava/util/Map;

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v0, p1, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-nez p2, :cond_1

    iget-object p2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mSurfaceViewBitmaps:Ljava/util/Map;

    invoke-interface {p2, p1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/graphics/Bitmap;

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    :cond_0
    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    return-void

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v0, "PixelCopy failed. Result: "

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "BaseBlurView"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    const/4 p1, 0x3

    if-eq p2, p1, :cond_2

    const/4 p1, 0x1

    if-eq p2, p1, :cond_2

    const/4 p1, 0x2

    if-ne p2, p1, :cond_3

    :cond_2
    const-wide/16 p1, 0x64

    invoke-virtual {p0, p1, p2}, Landroid/view/View;->postInvalidateDelayed(J)V

    :cond_3
    invoke-virtual {p3}, Landroid/graphics/Bitmap;->recycle()V

    return-void
.end method

.method private synthetic lambda$drawLiveViews$1(Landroid/view/SurfaceView;Landroid/graphics/Bitmap;I)V
    .locals 7

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mHandler:Landroid/os/Handler;

    new-instance v1, Lf;

    const/4 v3, 0x2

    move-object v4, p0

    move-object v5, p1

    move-object v6, p2

    move v2, p3

    invoke-direct/range {v1 .. v6}, Lf;-><init>(IILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private synthetic lambda$new$4()Z
    .locals 2

    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_0

    return v1

    :cond_0
    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->performBlurSync()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p0}, Landroid/view/View;->postInvalidateOnAnimation()V

    :cond_1
    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    return v1
.end method

.method private lambda$performPixelCopyBlur$2(I)V
    .locals 2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsPixelCopyPending:Z

    if-nez p1, :cond_0

    const-string p1, "BlurView.pixelCopyBlur"

    invoke-static {p1}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_0
    move-exception p1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "PixelCopy fallback failed: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "BaseBlurView"

    invoke-static {v0, p1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method private synthetic lambda$performPixelCopyBlur$3(II)V
    .locals 2

    const-string v0, "BlurView.pixelCopyAsync"

    invoke-static {v0, p1}, Lth0;->r(Ljava/lang/String;I)V

    iget-object p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mHandler:Landroid/os/Handler;

    new-instance v0, LAe;

    const/4 v1, 0x3

    invoke-direct {v0, p0, p2, v1}, LAe;-><init>(Ljava/lang/Object;II)V

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private performBlurSync()Z
    .locals 14

    const-string v0, "BaseBlurView"

    const-string v1, "error: "

    const-string v2, "Retry after hardware bitmap conversion failed: "

    const-string v3, "View hierarchy changed during blur operation: "

    invoke-virtual {p0}, Landroid/view/View;->isShown()Z

    move-result v4

    const/4 v5, 0x0

    if-eqz v4, :cond_d

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    if-nez v4, :cond_0

    goto/16 :goto_d

    :cond_0
    const-string v4, "BlurView.performBlurSync"

    invoke-static {v4}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->prepare()Z

    move-result v6
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v6, :cond_1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :cond_1
    :try_start_1
    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    const/4 v7, 0x1

    if-eq v6, v4, :cond_2

    move v4, v7

    goto :goto_0

    :cond_2
    move v4, v5

    :goto_0
    iget-boolean v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mUsePixelCopyFallback:Z

    if-eqz v6, :cond_5

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->performPixelCopyBlur()V

    if-nez v4, :cond_3

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDifferentRoot:Z

    if-nez v0, :cond_3

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v0, :cond_4

    goto :goto_1

    :catchall_0
    move-exception v0

    goto/16 :goto_c

    :cond_3
    :goto_1
    move v5, v7

    :cond_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :cond_5
    const/4 v6, 0x2

    :try_start_2
    new-array v8, v6, [I

    new-array v6, v6, [I

    iget-object v9, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    invoke-virtual {v9, v8}, Landroid/view/View;->getLocationOnScreen([I)V

    invoke-virtual {p0, v6}, Landroid/view/View;->getLocationOnScreen([I)V

    aget v9, v6, v5

    aget v10, v8, v5

    sub-int/2addr v9, v10

    aget v6, v6, v7

    aget v8, v8, v7

    sub-int/2addr v6, v8

    iget-object v8, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-virtual {v8, v5}, Landroid/graphics/Bitmap;->eraseColor(I)V

    iget-object v8, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v8}, Landroid/graphics/Canvas;->save()I

    move-result v8

    iput-boolean v7, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsRendering:Z

    sput-boolean v7, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v10, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-virtual {v10}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v10

    int-to-float v10, v10

    const/high16 v11, 0x3f800000    # 1.0f

    mul-float/2addr v10, v11

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v12

    int-to-float v12, v12

    div-float/2addr v10, v12

    iget-object v12, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-virtual {v12}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v12

    int-to-float v12, v12

    mul-float/2addr v12, v11

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v11

    int-to-float v11, v11

    div-float/2addr v12, v11

    iget-object v11, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v11, v10, v12}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v11, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    neg-int v9, v9

    int-to-float v9, v9

    neg-int v6, v6

    int-to-float v6, v6

    invoke-virtual {v11, v9, v6}, Landroid/graphics/Canvas;->translate(FF)V

    const-string v11, "BlurView.captureDecorView"

    invoke-static {v11}, Lth0;->h(Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    iget-object v11, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    iget-object v13, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v11, v13}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_4
    .catch Ljava/lang/IllegalArgumentException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/IndexOutOfBoundsException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :goto_2
    :try_start_5
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    goto/16 :goto_6

    :catchall_1
    move-exception v2

    goto/16 :goto_a

    :catchall_2
    move-exception v2

    goto/16 :goto_9

    :catch_0
    move-exception v2

    goto :goto_3

    :catch_1
    move-exception v3

    goto :goto_5

    :goto_3
    :try_start_6
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    iput-boolean v7, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mUsePixelCopyFallback:Z

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->performPixelCopyBlur()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :try_start_7
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :try_start_8
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsRendering:Z

    sput-boolean v5, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :try_start_9
    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz v2, :cond_6

    if-ltz v8, :cond_6

    invoke-virtual {v2, v8}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_2
    .catchall {:try_start_9 .. :try_end_9} :catchall_0

    goto :goto_4

    :catch_2
    move-exception v2

    :try_start_a
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    :cond_6
    :goto_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :goto_5
    :try_start_b
    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v11

    if-eqz v11, :cond_b

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v11

    const-string v13, "Software rendering doesn\'t support hardware bitmaps"

    invoke-virtual {v11, v13}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v11

    if-eqz v11, :cond_b

    const-string v3, "Hardware bitmap detected during draw, converting and retrying"

    invoke-static {v0, v3}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    invoke-static {v3}, Lcom/qmdeve/blurview/util/Utils;->disableHardwareBitmapsInView(Landroid/view/View;)V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    :try_start_c
    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3, v8}, Landroid/graphics/Canvas;->restoreToCount(I)V

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3}, Landroid/graphics/Canvas;->save()I

    move-result v8

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3, v10, v12}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3, v9, v6}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-virtual {v3, v6}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_4
    .catchall {:try_start_c .. :try_end_c} :catchall_2

    goto/16 :goto_2

    :goto_6
    :try_start_d
    const-string v2, "BlurView.compositeSpecialViews"

    invoke-static {v2}, Lth0;->h(Ljava/lang/String;)V
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_1

    :try_start_e
    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-direct {p0, v2, v3}, Lcom/qmdeve/blurview/base/BaseBlurView;->drawLiveViews(Landroid/view/View;Landroid/graphics/Canvas;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_4

    :try_start_f
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_1

    :try_start_10
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsRendering:Z

    sput-boolean v5, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_0

    :try_start_11
    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz v2, :cond_7

    if-ltz v8, :cond_7

    invoke-virtual {v2, v8}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_3
    .catchall {:try_start_11 .. :try_end_11} :catchall_0

    goto :goto_7

    :catch_3
    move-exception v2

    :try_start_12
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_7
    :goto_7
    const-string v0, "BlurView.blur"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_0

    :try_start_13
    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p0, v0, v1}, Lcom/qmdeve/blurview/base/BaseBlurView;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    :try_end_13
    .catchall {:try_start_13 .. :try_end_13} :catchall_3

    :try_start_14
    invoke-static {}, Landroid/os/Trace;->endSection()V

    if-nez v4, :cond_8

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDifferentRoot:Z

    if-nez v0, :cond_8

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_0

    if-eqz v0, :cond_9

    :cond_8
    move v5, v7

    :cond_9
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :catchall_3
    move-exception v0

    :try_start_15
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
    :try_end_15
    .catchall {:try_start_15 .. :try_end_15} :catchall_0

    :catchall_4
    move-exception v2

    :try_start_16
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v2
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_1

    :catch_4
    move-exception v3

    :try_start_17
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ". Switching to PixelCopy fallback."

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    iput-boolean v7, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mUsePixelCopyFallback:Z

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->performPixelCopyBlur()V
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_2

    :try_start_18
    invoke-static {}, Landroid/os/Trace;->endSection()V
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_1

    :try_start_19
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsRendering:Z

    sput-boolean v5, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_0

    :try_start_1a
    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz v2, :cond_a

    if-ltz v8, :cond_a

    invoke-virtual {v2, v8}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_1a
    .catch Ljava/lang/Exception; {:try_start_1a .. :try_end_1a} :catch_5
    .catchall {:try_start_1a .. :try_end_1a} :catchall_0

    goto :goto_8

    :catch_5
    move-exception v2

    :try_start_1b
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_0

    :cond_a
    :goto_8
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :cond_b
    :try_start_1c
    throw v3
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_2

    :goto_9
    :try_start_1d
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v2
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    :goto_a
    :try_start_1e
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsRendering:Z

    sput-boolean v5, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_0

    :try_start_1f
    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    if-eqz v3, :cond_c

    if-ltz v8, :cond_c

    invoke-virtual {v3, v8}, Landroid/graphics/Canvas;->restoreToCount(I)V
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_6
    .catchall {:try_start_1f .. :try_end_1f} :catchall_0

    goto :goto_b

    :catch_6
    move-exception v3

    :try_start_20
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->z(Ljava/lang/String;Ljava/lang/String;)I

    :cond_c
    :goto_b
    throw v2
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_0

    :goto_c
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_d
    :goto_d
    return v5
.end method

.method private performPixelCopyBlur()V
    .locals 11

    const-string v0, "BlurView.pixelCopyAsync"

    const-string v1, "PixelCopy fallback exception: "

    iget-boolean v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsPixelCopyPending:Z

    if-nez v2, :cond_2

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->getActivityWindow()Landroid/view/Window;

    move-result-object v2

    if-nez v2, :cond_0

    goto :goto_3

    :cond_0
    const-string v3, "BlurView.pixelCopyRequest"

    invoke-static {v3}, Lth0;->h(Ljava/lang/String;)V

    const/4 v3, 0x2

    :try_start_0
    new-array v3, v3, [I

    invoke-virtual {p0, v3}, Landroid/view/View;->getLocationInWindow([I)V

    new-instance v4, Landroid/graphics/Rect;

    const/4 v5, 0x0

    aget v6, v3, v5

    const/4 v7, 0x1

    aget v8, v3, v7

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v9

    add-int/2addr v9, v6

    aget v3, v3, v7

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v10

    add-int/2addr v3, v10

    invoke-direct {v4, v6, v8, v9, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    iput-boolean v7, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsPixelCopyPending:Z

    iget v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyTraceCookie:I

    add-int/2addr v3, v7

    iput v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyTraceCookie:I

    invoke-static {v0, v3}, Lth0;->g(Ljava/lang/String;I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyHandler:Landroid/os/Handler;

    if-eqz v6, :cond_1

    goto :goto_0

    :cond_1
    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mHandler:Landroid/os/Handler;

    :goto_0
    iget-object v7, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    new-instance v8, Lfm;

    const/4 v9, 0x0

    invoke-direct {v8, p0, v3, v9}, Lfm;-><init>(Ljava/lang/Object;II)V

    invoke-static {v2, v4, v7, v8, v6}, Landroid/view/PixelCopy;->request(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V
    :try_end_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :catch_0
    move-exception v2

    :try_start_2
    iput-boolean v5, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsPixelCopyPending:Z

    invoke-static {v0, v3}, Lth0;->r(Ljava/lang/String;I)V

    const-string v0, "BaseBlurView"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0

    :cond_2
    :goto_3
    return-void
.end method

.method private updatePath(Landroid/graphics/RectF;)V
    .locals 6

    iget v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopLeftCornerRadius:F

    iget v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopRightCornerRadius:F

    iget v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomLeftCornerRadius:F

    iget v4, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomRightCornerRadius:F

    iget-object v5, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mG3Path:Landroid/graphics/Path;

    move-object v0, p1

    invoke-static/range {v0 .. v5}, Lcom/qmdeve/blurview/util/Utils;->roundedRectPath(Landroid/graphics/RectF;FFFFLandroid/graphics/Path;)V

    return-void
.end method


# virtual methods
.method public blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    .locals 3

    :try_start_0
    invoke-static {p1}, Lcom/qmdeve/blurview/util/Utils;->ensureSoftwareBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v0

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlur:Lcom/qmdeve/blurview/Blur;

    invoke-interface {v1, v0, p2}, Lcom/qmdeve/blurview/Blur;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Software rendering doesn\'t support hardware bitmaps"

    invoke-virtual {v1, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    const-string v1, "BaseBlurView"

    const-string v2, "Hardware bitmap error detected, converting and retrying"

    invoke-static {v1, v2}, Lio/sentry/android/core/S;->h(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v1, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    const/4 v2, 0x0

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object p1

    invoke-virtual {p2, v1, v2}, Landroid/graphics/Bitmap;->copy(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;

    move-result-object p2

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlur:Lcom/qmdeve/blurview/Blur;

    invoke-interface {v0, p1, p2}, Lcom/qmdeve/blurview/Blur;->blur(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "Failed to convert hardware bitmaps for blur processing"

    invoke-direct {p1, p2, v0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p1

    :cond_1
    throw v0
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 1

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsRendering:Z

    if-nez v0, :cond_2

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mFirstDraw:Z

    if-nez v0, :cond_0

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    if-eqz v0, :cond_1

    :cond_0
    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->performBlurSync()Z

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mFirstDraw:Z

    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    :cond_1
    invoke-super {p0, p1}, Landroid/view/View;->draw(Landroid/graphics/Canvas;)V

    :cond_2
    return-void
.end method

.method public drawBlurredBitmap(Landroid/graphics/Canvas;)V
    .locals 5

    sget-boolean v0, Lcom/qmdeve/blurview/util/Utils;->sIsGlobalCapturing:Z

    if-eqz v0, :cond_0

    iget-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mIsRendering:Z

    if-nez v0, :cond_0

    return-void

    :cond_0
    const-string v0, "BlurView.drawResult"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mRectDst:Landroid/graphics/Rect;

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v3, v1, v2}, Landroid/graphics/Rect;->set(IIII)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->hasCornerRadius()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mClipRect:Landroid/graphics/RectF;

    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mRectDst:Landroid/graphics/Rect;

    invoke-virtual {v1, v2}, Landroid/graphics/RectF;->set(Landroid/graphics/Rect;)V

    const-string v1, "BlurView.drawResult.clipPath"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :try_start_1
    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mClipRect:Landroid/graphics/RectF;

    invoke-direct {p0, v1}, Lcom/qmdeve/blurview/base/BaseBlurView;->updatePath(Landroid/graphics/RectF;)V

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mG3Path:Landroid/graphics/Path;

    invoke-virtual {p1, v1}, Landroid/graphics/Canvas;->clipPath(Landroid/graphics/Path;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_3

    :catchall_1
    move-exception p1

    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :cond_1
    :goto_0
    const-string v1, "BlurView.drawResult.bitmap"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    if-eqz v1, :cond_2

    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mRectSrc:Landroid/graphics/Rect;

    invoke-virtual {v1}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v1

    iget-object v4, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {v4}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v4

    invoke-virtual {v2, v3, v3, v1, v4}, Landroid/graphics/Rect;->set(IIII)V

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mRectSrc:Landroid/graphics/Rect;

    iget-object v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mRectDst:Landroid/graphics/Rect;

    const/4 v4, 0x0

    invoke-virtual {p1, v1, v2, v3, v4}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_1

    :catchall_2
    move-exception p1

    goto :goto_2

    :cond_2
    :goto_1
    :try_start_4
    invoke-static {}, Landroid/os/Trace;->endSection()V

    const-string v1, "BlurView.drawResult.overlay"

    invoke-static {v1}, Lth0;->h(Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPaint:Landroid/graphics/Paint;

    iget v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mOverlayColor:I

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mRectDst:Landroid/graphics/Rect;

    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawRect(Landroid/graphics/Rect;Landroid/graphics/Paint;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    :try_start_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :cond_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return-void

    :catchall_3
    move-exception p1

    :try_start_7
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    :goto_3
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw p1
.end method

.method public drawPreviewBackground(Landroid/graphics/Canvas;)V
    .locals 7

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v6, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {v6, v0}, Landroid/graphics/Paint;-><init>(I)V

    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mOverlayColor:I

    invoke-virtual {v6, v0}, Landroid/graphics/Paint;->setColor(I)V

    invoke-direct {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->hasCornerRadius()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mClipRect:Landroid/graphics/RectF;

    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    int-to-float v1, v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    int-to-float v2, v2

    const/4 v3, 0x0

    invoke-virtual {v0, v3, v3, v1, v2}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mClipRect:Landroid/graphics/RectF;

    invoke-direct {p0, v0}, Lcom/qmdeve/blurview/base/BaseBlurView;->updatePath(Landroid/graphics/RectF;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mG3Path:Landroid/graphics/Path;

    invoke-virtual {p1, v0, v6}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    return-void

    :cond_1
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v0

    int-to-float v4, v0

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v0

    int-to-float v5, v0

    const/4 v2, 0x0

    const/4 v3, 0x0

    move-object v1, p1

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public getActivityDecorView()Landroid/view/View;
    .locals 3

    invoke-virtual {p0}, Landroid/view/View;->getContext()Landroid/content/Context;

    move-result-object v0

    const/4 v1, 0x0

    :goto_0
    const/4 v2, 0x4

    if-ge v1, v2, :cond_0

    instance-of v2, v0, Landroid/app/Activity;

    if-nez v2, :cond_0

    instance-of v2, v0, Landroid/content/ContextWrapper;

    if-eqz v2, :cond_0

    check-cast v0, Landroid/content/ContextWrapper;

    invoke-virtual {v0}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v0

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    instance-of v1, v0, Landroid/app/Activity;

    if-eqz v1, :cond_1

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public getBlurRounds()I
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlur:Lcom/qmdeve/blurview/Blur;

    instance-of v1, v0, Lcom/qmdeve/blurview/BlurNative;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/qmdeve/blurview/BlurNative;

    invoke-virtual {v0}, Lcom/qmdeve/blurview/BlurNative;->getBlurRounds()I

    move-result v0

    return v0

    :cond_0
    const/4 v0, -0x1

    return v0
.end method

.method public getBlurredBitmap()Landroid/graphics/Bitmap;
    .locals 1

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    return-object v0
.end method

.method public getBottomLeftCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomLeftCornerRadius:F

    return v0
.end method

.method public getBottomRightCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomRightCornerRadius:F

    return v0
.end method

.method public getCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mCornerRadius:F

    return v0
.end method

.method public getOverlayColor()I
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mOverlayColor:I

    return v0
.end method

.method public getTopLeftCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopLeftCornerRadius:F

    return v0
.end method

.method public getTopRightCornerRadius()F
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopRightCornerRadius:F

    return v0
.end method

.method public initAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 0

    return-void
.end method

.method public isInEditMode()Z
    .locals 1

    invoke-super {p0}, Landroid/view/View;->isInEditMode()Z

    move-result v0

    return v0
.end method

.method public onAttachedToWindow()V
    .locals 3

    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->getActivityDecorView()Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->addOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v0

    invoke-virtual {p0}, Landroid/view/View;->getRootView()Landroid/view/View;

    move-result-object v1

    const/4 v2, 0x1

    if-eq v0, v1, :cond_0

    move v0, v2

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDifferentRoot:Z

    iput-boolean v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mFirstDraw:Z

    iput-boolean v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    :cond_1
    return-void
.end method

.method public onDetachedFromWindow()V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->preDrawListener:Landroid/view/ViewTreeObserver$OnPreDrawListener;

    invoke-virtual {v0, v1}, Landroid/view/ViewTreeObserver;->removeOnPreDrawListener(Landroid/view/ViewTreeObserver$OnPreDrawListener;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDecorView:Landroid/view/View;

    :cond_0
    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->release()V

    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 0

    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0, p1}, Lcom/qmdeve/blurview/base/BaseBlurView;->drawBlurredBitmap(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public prepare()Z
    .locals 8

    const-string v0, "BlurView.prepare"

    invoke-static {v0}, Lth0;->h(Ljava/lang/String;)V

    :try_start_0
    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurRadius:F

    const/4 v1, 0x0

    cmpg-float v2, v0, v1

    const/4 v3, 0x0

    if-gtz v2, :cond_0

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->release()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v3

    :catchall_0
    move-exception v0

    goto/16 :goto_2

    :cond_0
    :try_start_1
    iget v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDownsampleFactor:F

    cmpl-float v4, v2, v1

    if-lez v4, :cond_1

    move v4, v2

    goto :goto_0

    :cond_1
    const v4, 0x402147ae    # 2.52f

    :goto_0
    div-float/2addr v0, v4

    cmpg-float v1, v2, v1

    if-gtz v1, :cond_2

    const/high16 v1, 0x41c80000    # 25.0f

    cmpl-float v2, v0, v1

    if-lez v2, :cond_2

    div-float/2addr v0, v1

    mul-float/2addr v4, v0

    move v0, v1

    :cond_2
    invoke-virtual {p0}, Landroid/view/View;->getWidth()I

    move-result v1

    invoke-virtual {p0}, Landroid/view/View;->getHeight()I

    move-result v2

    if-eqz v1, :cond_7

    if-nez v2, :cond_3

    goto :goto_1

    :cond_3
    int-to-float v1, v1

    div-float/2addr v1, v4

    invoke-static {v1}, Ljava/lang/Math;->round(F)I

    move-result v1

    const/4 v5, 0x1

    invoke-static {v5, v1}, Ljava/lang/Math;->max(II)I

    move-result v1

    int-to-float v2, v2

    div-float/2addr v2, v4

    invoke-static {v2}, Ljava/lang/Math;->round(F)I

    move-result v2

    invoke-static {v5, v2}, Ljava/lang/Math;->max(II)I

    move-result v2

    iget-boolean v4, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDirty:Z

    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    if-eqz v6, :cond_4

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v6

    if-ne v6, v1, :cond_4

    iget-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {v6}, Landroid/graphics/Bitmap;->getHeight()I

    move-result v6

    if-eq v6, v2, :cond_5

    :cond_4
    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->releaseBitmap()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v1, v2, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v6

    iput-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    new-instance v6, Landroid/graphics/Canvas;

    iget-object v7, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-direct {v6, v7}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iput-object v6, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    invoke-static {v1, v2, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-static {v1}, Lcom/qmdeve/blurview/util/Utils;->ensureSoftwareBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    invoke-static {v1}, Lcom/qmdeve/blurview/util/Utils;->ensureSoftwareBitmap(Landroid/graphics/Bitmap;)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;
    :try_end_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    move v4, v5

    :cond_5
    if-eqz v4, :cond_6

    :try_start_3
    iget-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlur:Lcom/qmdeve/blurview/Blur;

    iget-object v2, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    invoke-interface {v1, v2, v0}, Lcom/qmdeve/blurview/Blur;->prepare(Landroid/graphics/Bitmap;F)Z

    move-result v0

    if-eqz v0, :cond_6

    iput-boolean v3, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDirty:Z
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_6
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v5

    :catch_0
    :try_start_4
    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->release()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v3

    :cond_7
    :goto_1
    invoke-static {}, Landroid/os/Trace;->endSection()V

    return v3

    :goto_2
    invoke-static {}, Landroid/os/Trace;->endSection()V

    throw v0
.end method

.method public release()V
    .locals 1

    invoke-virtual {p0}, Lcom/qmdeve/blurview/base/BaseBlurView;->releaseBitmap()V

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlur:Lcom/qmdeve/blurview/Blur;

    invoke-interface {v0}, Lcom/qmdeve/blurview/Blur;->release()V

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyThread:Landroid/os/HandlerThread;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/os/HandlerThread;->quitSafely()Z

    const/4 v0, 0x0

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyThread:Landroid/os/HandlerThread;

    iput-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mPixelCopyHandler:Landroid/os/Handler;

    :cond_0
    return-void
.end method

.method public releaseBitmap()V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBitmapToBlur:Landroid/graphics/Bitmap;

    :cond_0
    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurredBitmap:Landroid/graphics/Bitmap;

    :cond_1
    iput-object v1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurringCanvas:Landroid/graphics/Canvas;

    return-void
.end method

.method public setBlurRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlurRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDirty:Z

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setBlurRounds(I)V
    .locals 2

    iget-object v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBlur:Lcom/qmdeve/blurview/Blur;

    instance-of v1, v0, Lcom/qmdeve/blurview/BlurNative;

    if-eqz v1, :cond_0

    check-cast v0, Lcom/qmdeve/blurview/BlurNative;

    invoke-virtual {v0, p1}, Lcom/qmdeve/blurview/BlurNative;->setBlurRounds(I)V

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDirty:Z

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setBottomLeftCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomLeftCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomLeftCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setBottomRightCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomRightCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomRightCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setCornerRadius(F)V
    .locals 1

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mCornerRadius:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopLeftCornerRadius:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopRightCornerRadius:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomLeftCornerRadius:F

    cmpl-float v0, v0, p1

    if-nez v0, :cond_0

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomRightCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_1

    :cond_0
    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mCornerRadius:F

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopLeftCornerRadius:F

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopRightCornerRadius:F

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomLeftCornerRadius:F

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mBottomRightCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_1
    return-void
.end method

.method public setDownsampleFactor(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDownsampleFactor:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDownsampleFactor:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mDirty:Z

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setOverlayColor(I)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mOverlayColor:I

    if-eq v0, p1, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mOverlayColor:I

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTopLeftCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopLeftCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopLeftCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method

.method public setTopRightCornerRadius(F)V
    .locals 1

    iget v0, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopRightCornerRadius:F

    cmpl-float v0, v0, p1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-ltz v0, :cond_0

    iput p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mTopRightCornerRadius:F

    const/4 p1, 0x1

    iput-boolean p1, p0, Lcom/qmdeve/blurview/base/BaseBlurView;->mForceRedraw:Z

    invoke-virtual {p0}, Landroid/view/View;->invalidate()V

    :cond_0
    return-void
.end method
